package com.google.mediapipe.tasks.vision.imageclassifier;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.google.mediapipe.framework.AndroidPacketGetter;
import com.google.mediapipe.framework.MediaPipeException;
import com.google.mediapipe.framework.Packet;
import com.google.mediapipe.framework.PacketGetter;
import com.google.mediapipe.framework.ProtoUtil;
import com.google.mediapipe.framework.image.BitmapImageBuilder;
import com.google.mediapipe.framework.image.MPImage;
import com.google.mediapipe.proto.CalculatorOptionsProto;
import com.google.mediapipe.tasks.components.containers.ClassificationResult;
import com.google.mediapipe.tasks.components.containers.proto.ClassificationsProto;
import com.google.mediapipe.tasks.components.processors.proto.ClassifierOptionsProto;
import com.google.mediapipe.tasks.core.BaseOptions;
import com.google.mediapipe.tasks.core.ErrorListener;
import com.google.mediapipe.tasks.core.OutputHandler;
import com.google.mediapipe.tasks.core.TaskInfo;
import com.google.mediapipe.tasks.core.TaskOptions;
import com.google.mediapipe.tasks.core.TaskRunner;
import com.google.mediapipe.tasks.core.proto.BaseOptionsProto;
import com.google.mediapipe.tasks.vision.core.BaseVisionTaskApi;
import com.google.mediapipe.tasks.vision.core.ImageProcessingOptions;
import com.google.mediapipe.tasks.vision.core.RunningMode;
import com.google.mediapipe.tasks.vision.imageclassifier.AutoValue_ImageClassifier_ImageClassifierOptions;
import com.google.mediapipe.tasks.vision.imageclassifier.proto.ImageClassifierGraphOptionsProto;
import com.google.protobuf.V1u4irID;
import defpackage.LQq9BhA;
import defpackage.hLre3N;
import defpackage.oNxkw;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes2.dex */
public final class ImageClassifier extends BaseVisionTaskApi {
    private static final int CLASSIFICATIONS_OUT_STREAM_INDEX = 0;
    private static final String IMAGE_IN_STREAM_NAME = "image_in";
    private static final int IMAGE_OUT_STREAM_INDEX = 1;
    private static final String NORM_RECT_IN_STREAM_NAME = "norm_rect_in";
    private static final String TAG = "ImageClassifier";
    private static final String TASK_GRAPH_NAME = "mediapipe.tasks.vision.image_classifier.ImageClassifierGraph";
    private static final List<String> INPUT_STREAMS = Collections.unmodifiableList(Arrays.asList("IMAGE:image_in", "NORM_RECT:norm_rect_in"));
    private static final List<String> OUTPUT_STREAMS = Collections.unmodifiableList(Arrays.asList("CLASSIFICATIONS:classifications_out", "IMAGE:image_out"));

    public static abstract class ImageClassifierOptions extends TaskOptions {

        public static abstract class Builder {
            public abstract ImageClassifierOptions autoBuild();

            public final ImageClassifierOptions build() {
                ImageClassifierOptions autoBuild = autoBuild();
                if (autoBuild.runningMode() == RunningMode.LIVE_STREAM) {
                    if (!autoBuild.resultListener().isPresent()) {
                        hLre3N.wZgCypW("The image classifier is in the live stream mode, a user-defined result listener must be provided in the ImageClassifierOptions.");
                        return null;
                    }
                } else if (autoBuild.resultListener().isPresent()) {
                    hLre3N.wZgCypW("The image classifier is in the image or video mode, a user-defined result listener shouldn't be provided in ImageClassifierOptions.");
                    return null;
                }
                if (autoBuild.maxResults().isPresent() && autoBuild.maxResults().get().intValue() <= 0) {
                    hLre3N.wZgCypW("If specified, maxResults must be > 0.");
                    return null;
                }
                if (autoBuild.categoryAllowlist().isEmpty() || autoBuild.categoryDenylist().isEmpty()) {
                    return autoBuild;
                }
                hLre3N.wZgCypW("Category allowlist and denylist are mutually exclusive.");
                return null;
            }

            public abstract Builder setBaseOptions(BaseOptions baseOptions);

            public abstract Builder setCategoryAllowlist(List<String> list);

            public abstract Builder setCategoryDenylist(List<String> list);

            public abstract Builder setDisplayNamesLocale(String str);

            public abstract Builder setErrorListener(ErrorListener errorListener);

            public abstract Builder setMaxResults(Integer num);

            public abstract Builder setResultListener(OutputHandler.ResultListener<ImageClassifierResult, MPImage> resultListener);

            public abstract Builder setRunningMode(RunningMode runningMode);

            public abstract Builder setScoreThreshold(Float f);
        }

        public static Builder builder() {
            Builder runningMode = new AutoValue_ImageClassifier_ImageClassifierOptions.Builder().setRunningMode(RunningMode.IMAGE);
            List<String> list = Collections.EMPTY_LIST;
            return runningMode.setCategoryAllowlist(list).setCategoryDenylist(list);
        }

        public abstract BaseOptions baseOptions();

        public abstract List<String> categoryAllowlist();

        public abstract List<String> categoryDenylist();

        @Override // com.google.mediapipe.tasks.core.TaskOptions
        public CalculatorOptionsProto.CalculatorOptions convertToCalculatorOptionsProto() {
            BaseOptionsProto.BaseOptions.Builder newBuilder = BaseOptionsProto.BaseOptions.newBuilder();
            newBuilder.setUseStreamMode(runningMode() != RunningMode.IMAGE);
            newBuilder.mergeFrom((V1u4irID) convertBaseOptionsToProto(baseOptions()));
            ClassifierOptionsProto.ClassifierOptions.Builder newBuilder2 = ClassifierOptionsProto.ClassifierOptions.newBuilder();
            Optional<String> displayNamesLocale = displayNamesLocale();
            Objects.requireNonNull(newBuilder2);
            displayNamesLocale.ifPresent(new oNxkw(newBuilder2, 0));
            maxResults().ifPresent(new oNxkw(newBuilder2, 1));
            scoreThreshold().ifPresent(new oNxkw(newBuilder2, 2));
            if (!categoryAllowlist().isEmpty()) {
                newBuilder2.addAllCategoryAllowlist(categoryAllowlist());
            }
            if (!categoryDenylist().isEmpty()) {
                newBuilder2.addAllCategoryDenylist(categoryDenylist());
            }
            return (CalculatorOptionsProto.CalculatorOptions) ((CalculatorOptionsProto.CalculatorOptions.Builder) CalculatorOptionsProto.CalculatorOptions.newBuilder().setExtension(ImageClassifierGraphOptionsProto.ImageClassifierGraphOptions.ext, (ImageClassifierGraphOptionsProto.ImageClassifierGraphOptions) ImageClassifierGraphOptionsProto.ImageClassifierGraphOptions.newBuilder().setBaseOptions(newBuilder).setClassifierOptions(newBuilder2).build())).build();
        }

        public abstract Optional<String> displayNamesLocale();

        public abstract Optional<ErrorListener> errorListener();

        public abstract Optional<Integer> maxResults();

        public abstract Optional<OutputHandler.ResultListener<ImageClassifierResult, MPImage>> resultListener();

        public abstract RunningMode runningMode();

        public abstract Optional<Float> scoreThreshold();
    }

    static {
        System.loadLibrary("mediapipe_tasks_jni");
        ProtoUtil.registerTypeName(ClassificationsProto.ClassificationResult.class, "mediapipe.tasks.components.containers.proto.ClassificationResult");
    }

    private ImageClassifier(TaskRunner taskRunner, RunningMode runningMode) {
        super(taskRunner, runningMode, IMAGE_IN_STREAM_NAME, NORM_RECT_IN_STREAM_NAME);
    }

    public static ImageClassifier createFromBuffer(Context context, ByteBuffer byteBuffer) {
        return createFromOptions(context, ImageClassifierOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetBuffer(byteBuffer).build()).build());
    }

    public static ImageClassifier createFromFile(Context context, File file) {
        ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
        try {
            ImageClassifier createFromOptions = createFromOptions(context, ImageClassifierOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetFileDescriptor(Integer.valueOf(open.getFd())).build()).build());
            open.close();
            return createFromOptions;
        } catch (Throwable th) {
            if (open != null) {
                try {
                    open.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static ImageClassifier createFromOptions(Context context, final ImageClassifierOptions imageClassifierOptions) {
        OutputHandler outputHandler = new OutputHandler();
        outputHandler.setOutputPacketConverter(new OutputHandler.OutputPacketConverter<ImageClassifierResult, MPImage>() { // from class: com.google.mediapipe.tasks.vision.imageclassifier.ImageClassifier.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public MPImage convertToTaskInput(List<Packet> list) {
                return new BitmapImageBuilder(AndroidPacketGetter.getBitmap(list.get(1))).build();
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            /* renamed from: convertToTaskResult, reason: avoid collision after fix types in other method */
            public ImageClassifierResult convertToTaskResult2(List<Packet> list) {
                try {
                    return ImageClassifierResult.create(ClassificationResult.createFromProto((ClassificationsProto.ClassificationResult) PacketGetter.getProto(list.get(0), ClassificationsProto.ClassificationResult.getDefaultInstance())), BaseVisionTaskApi.generateResultTimestampMs(ImageClassifierOptions.this.runningMode(), list.get(0)));
                } catch (IOException e) {
                    throw new MediaPipeException(MediaPipeException.StatusCode.INTERNAL.ordinal(), e.getMessage());
                }
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public /* bridge */ /* synthetic */ MPImage convertToTaskInput(List list) {
                return convertToTaskInput((List<Packet>) list);
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public /* bridge */ /* synthetic */ ImageClassifierResult convertToTaskResult(List list) {
                return convertToTaskResult2((List<Packet>) list);
            }
        });
        imageClassifierOptions.resultListener().ifPresent(new LQq9BhA(outputHandler, 0));
        imageClassifierOptions.errorListener().ifPresent(new LQq9BhA(outputHandler, 1));
        return new ImageClassifier(TaskRunner.create(context, TaskInfo.builder().setTaskName(TAG).setTaskRunningModeName(imageClassifierOptions.runningMode().name()).setTaskGraphName(TASK_GRAPH_NAME).setInputStreams(INPUT_STREAMS).setOutputStreams(OUTPUT_STREAMS).setTaskOptions(imageClassifierOptions).setEnableFlowLimiting(imageClassifierOptions.runningMode() == RunningMode.LIVE_STREAM).build(), outputHandler), imageClassifierOptions.runningMode());
    }

    public ImageClassifierResult classify(MPImage mPImage) {
        return classify(mPImage, ImageProcessingOptions.builder().build());
    }

    public void classifyAsync(MPImage mPImage, long j) {
        classifyAsync(mPImage, ImageProcessingOptions.builder().build(), j);
    }

    public ImageClassifierResult classifyForVideo(MPImage mPImage, long j) {
        return classifyForVideo(mPImage, ImageProcessingOptions.builder().build(), j);
    }

    public void classifyAsync(MPImage mPImage, ImageProcessingOptions imageProcessingOptions, long j) {
        sendLiveStreamData(mPImage, imageProcessingOptions, j);
    }

    public ImageClassifierResult classify(MPImage mPImage, ImageProcessingOptions imageProcessingOptions) {
        return (ImageClassifierResult) processImageData(mPImage, imageProcessingOptions);
    }

    public ImageClassifierResult classifyForVideo(MPImage mPImage, ImageProcessingOptions imageProcessingOptions, long j) {
        return (ImageClassifierResult) processVideoData(mPImage, imageProcessingOptions, j);
    }

    public static ImageClassifier createFromFile(Context context, String str) {
        return createFromOptions(context, ImageClassifierOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetPath(str).build()).build());
    }
}
