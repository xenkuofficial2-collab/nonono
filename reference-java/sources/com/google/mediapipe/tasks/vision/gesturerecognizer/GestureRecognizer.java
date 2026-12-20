package com.google.mediapipe.tasks.vision.gesturerecognizer;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.google.mediapipe.formats.proto.ClassificationProto;
import com.google.mediapipe.formats.proto.LandmarkProto;
import com.google.mediapipe.framework.AndroidPacketGetter;
import com.google.mediapipe.framework.Packet;
import com.google.mediapipe.framework.PacketGetter;
import com.google.mediapipe.framework.image.BitmapImageBuilder;
import com.google.mediapipe.framework.image.MPImage;
import com.google.mediapipe.proto.CalculatorOptionsProto;
import com.google.mediapipe.tasks.components.processors.ClassifierOptions;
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
import com.google.mediapipe.tasks.vision.gesturerecognizer.AutoValue_GestureRecognizer_GestureRecognizerOptions;
import com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureClassifierGraphOptionsProto;
import com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto;
import com.google.mediapipe.tasks.vision.gesturerecognizer.proto.HandGestureRecognizerGraphOptionsProto;
import com.google.mediapipe.tasks.vision.handdetector.proto.HandDetectorGraphOptionsProto;
import com.google.mediapipe.tasks.vision.handlandmarker.proto.HandLandmarkerGraphOptionsProto;
import com.google.mediapipe.tasks.vision.handlandmarker.proto.HandLandmarksDetectorGraphOptionsProto;
import com.google.protobuf.V1u4irID;
import defpackage.LQq9BhA;
import defpackage.PaLixp;
import defpackage.hLre3N;
import defpackage.v3uGIHuIy;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class GestureRecognizer extends BaseVisionTaskApi {
    private static final int HANDEDNESS_OUT_STREAM_INDEX = 2;
    private static final int HAND_GESTURES_OUT_STREAM_INDEX = 3;
    private static final String IMAGE_IN_STREAM_NAME = "image_in";
    private static final int IMAGE_OUT_STREAM_INDEX = 4;
    private static final int LANDMARKS_OUT_STREAM_INDEX = 0;
    private static final String NORM_RECT_IN_STREAM_NAME = "norm_rect_in";
    private static final String TAG = "GestureRecognizer";
    private static final String TASK_GRAPH_NAME = "mediapipe.tasks.vision.gesture_recognizer.GestureRecognizerGraph";
    private static final int WORLD_LANDMARKS_OUT_STREAM_INDEX = 1;
    private static final List<String> INPUT_STREAMS = Collections.unmodifiableList(Arrays.asList("IMAGE:image_in", "NORM_RECT:norm_rect_in"));
    private static final List<String> OUTPUT_STREAMS = Collections.unmodifiableList(Arrays.asList("LANDMARKS:hand_landmarks", "WORLD_LANDMARKS:world_hand_landmarks", "HANDEDNESS:handedness", "HAND_GESTURES:hand_gestures", "IMAGE:image_out"));

    public static abstract class GestureRecognizerOptions extends TaskOptions {

        public static abstract class Builder {
            public abstract GestureRecognizerOptions autoBuild();

            public final GestureRecognizerOptions build() {
                GestureRecognizerOptions autoBuild = autoBuild();
                if (autoBuild.runningMode() == RunningMode.LIVE_STREAM) {
                    if (!autoBuild.resultListener().isPresent()) {
                        hLre3N.wZgCypW("The gesture recognizer is in the live stream mode, a user-defined result listener must be provided in GestureRecognizerOptions.");
                        return null;
                    }
                } else if (autoBuild.resultListener().isPresent()) {
                    hLre3N.wZgCypW("The gesture recognizer is in the image or the video mode, a user-defined result listener shouldn't be provided in GestureRecognizerOptions.");
                    return null;
                }
                return autoBuild;
            }

            public abstract Builder setBaseOptions(BaseOptions baseOptions);

            public abstract Builder setCannedGesturesClassifierOptions(ClassifierOptions classifierOptions);

            public abstract Builder setCustomGesturesClassifierOptions(ClassifierOptions classifierOptions);

            public abstract Builder setErrorListener(ErrorListener errorListener);

            public abstract Builder setMinHandDetectionConfidence(Float f);

            public abstract Builder setMinHandPresenceConfidence(Float f);

            public abstract Builder setMinTrackingConfidence(Float f);

            public abstract Builder setNumHands(Integer num);

            public abstract Builder setResultListener(OutputHandler.ResultListener<GestureRecognizerResult, MPImage> resultListener);

            public abstract Builder setRunningMode(RunningMode runningMode);
        }

        public static Builder builder() {
            Builder numHands = new AutoValue_GestureRecognizer_GestureRecognizerOptions.Builder().setRunningMode(RunningMode.IMAGE).setNumHands(1);
            Float valueOf = Float.valueOf(0.5f);
            return numHands.setMinHandDetectionConfidence(valueOf).setMinHandPresenceConfidence(valueOf).setMinTrackingConfidence(valueOf);
        }

        public abstract BaseOptions baseOptions();

        public abstract Optional<ClassifierOptions> cannedGesturesClassifierOptions();

        @Override // com.google.mediapipe.tasks.core.TaskOptions
        public CalculatorOptionsProto.CalculatorOptions convertToCalculatorOptionsProto() {
            final int i = 0;
            final int i2 = 1;
            GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptions.Builder baseOptions = GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptions.newBuilder().setBaseOptions((BaseOptionsProto.BaseOptions) ((BaseOptionsProto.BaseOptions.Builder) BaseOptionsProto.BaseOptions.newBuilder().setUseStreamMode(runningMode() != RunningMode.IMAGE).mergeFrom((V1u4irID) convertBaseOptionsToProto(baseOptions()))).build());
            HandDetectorGraphOptionsProto.HandDetectorGraphOptions.Builder newBuilder = HandDetectorGraphOptionsProto.HandDetectorGraphOptions.newBuilder();
            Optional<Integer> numHands = numHands();
            Objects.requireNonNull(newBuilder);
            numHands.ifPresent(new v3uGIHuIy(newBuilder, 0));
            minHandDetectionConfidence().ifPresent(new v3uGIHuIy(newBuilder, 1));
            HandLandmarksDetectorGraphOptionsProto.HandLandmarksDetectorGraphOptions.Builder newBuilder2 = HandLandmarksDetectorGraphOptionsProto.HandLandmarksDetectorGraphOptions.newBuilder();
            Optional<Float> minHandPresenceConfidence = minHandPresenceConfidence();
            Objects.requireNonNull(newBuilder2);
            minHandPresenceConfidence.ifPresent(new PaLixp(newBuilder2, 2));
            HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.Builder newBuilder3 = HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.newBuilder();
            Optional<Float> minTrackingConfidence = minTrackingConfidence();
            Objects.requireNonNull(newBuilder3);
            minTrackingConfidence.ifPresent(new PaLixp(newBuilder3, 3));
            newBuilder3.setHandDetectorGraphOptions((HandDetectorGraphOptionsProto.HandDetectorGraphOptions) newBuilder.build()).setHandLandmarksDetectorGraphOptions((HandLandmarksDetectorGraphOptionsProto.HandLandmarksDetectorGraphOptions) newBuilder2.build());
            final HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions.Builder newBuilder4 = HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions.newBuilder();
            cannedGesturesClassifierOptions().ifPresent(new Consumer() { // from class: oYImaU0Bw
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    int i3 = i;
                    HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions.Builder builder = newBuilder4;
                    ClassifierOptions classifierOptions = (ClassifierOptions) obj;
                    switch (i3) {
                        case 0:
                            builder.setCannedGestureClassifierGraphOptions((GestureClassifierGraphOptionsProto.GestureClassifierGraphOptions) GestureClassifierGraphOptionsProto.GestureClassifierGraphOptions.newBuilder().setClassifierOptions(classifierOptions.convertToProto()).build());
                            break;
                        default:
                            builder.setCustomGestureClassifierGraphOptions((GestureClassifierGraphOptionsProto.GestureClassifierGraphOptions) GestureClassifierGraphOptionsProto.GestureClassifierGraphOptions.newBuilder().setClassifierOptions(classifierOptions.convertToProto()).build());
                            break;
                    }
                }
            });
            customGesturesClassifierOptions().ifPresent(new Consumer() { // from class: oYImaU0Bw
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    int i3 = i2;
                    HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions.Builder builder = newBuilder4;
                    ClassifierOptions classifierOptions = (ClassifierOptions) obj;
                    switch (i3) {
                        case 0:
                            builder.setCannedGestureClassifierGraphOptions((GestureClassifierGraphOptionsProto.GestureClassifierGraphOptions) GestureClassifierGraphOptionsProto.GestureClassifierGraphOptions.newBuilder().setClassifierOptions(classifierOptions.convertToProto()).build());
                            break;
                        default:
                            builder.setCustomGestureClassifierGraphOptions((GestureClassifierGraphOptionsProto.GestureClassifierGraphOptions) GestureClassifierGraphOptionsProto.GestureClassifierGraphOptions.newBuilder().setClassifierOptions(classifierOptions.convertToProto()).build());
                            break;
                    }
                }
            });
            baseOptions.setHandLandmarkerGraphOptions((HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions) newBuilder3.build()).setHandGestureRecognizerGraphOptions((HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions) newBuilder4.build());
            return (CalculatorOptionsProto.CalculatorOptions) ((CalculatorOptionsProto.CalculatorOptions.Builder) CalculatorOptionsProto.CalculatorOptions.newBuilder().setExtension(GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptions.ext, (GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptions) baseOptions.build())).build();
        }

        public abstract Optional<ClassifierOptions> customGesturesClassifierOptions();

        public abstract Optional<ErrorListener> errorListener();

        public abstract Optional<Float> minHandDetectionConfidence();

        public abstract Optional<Float> minHandPresenceConfidence();

        public abstract Optional<Float> minTrackingConfidence();

        public abstract Optional<Integer> numHands();

        public abstract Optional<OutputHandler.ResultListener<GestureRecognizerResult, MPImage>> resultListener();

        public abstract RunningMode runningMode();
    }

    static {
        System.loadLibrary("mediapipe_tasks_jni");
    }

    private GestureRecognizer(TaskRunner taskRunner, RunningMode runningMode) {
        super(taskRunner, runningMode, IMAGE_IN_STREAM_NAME, NORM_RECT_IN_STREAM_NAME);
    }

    public static GestureRecognizer createFromBuffer(Context context, ByteBuffer byteBuffer) {
        return createFromOptions(context, GestureRecognizerOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetBuffer(byteBuffer).build()).build());
    }

    public static GestureRecognizer createFromFile(Context context, File file) {
        ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
        try {
            GestureRecognizer createFromOptions = createFromOptions(context, GestureRecognizerOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetFileDescriptor(Integer.valueOf(open.getFd())).build()).build());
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

    public static GestureRecognizer createFromOptions(Context context, final GestureRecognizerOptions gestureRecognizerOptions) {
        OutputHandler outputHandler = new OutputHandler();
        outputHandler.setOutputPacketConverter(new OutputHandler.OutputPacketConverter<GestureRecognizerResult, MPImage>() { // from class: com.google.mediapipe.tasks.vision.gesturerecognizer.GestureRecognizer.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public MPImage convertToTaskInput(List<Packet> list) {
                return new BitmapImageBuilder(AndroidPacketGetter.getBitmap(list.get(4))).build();
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            /* renamed from: convertToTaskResult, reason: avoid collision after fix types in other method */
            public GestureRecognizerResult convertToTaskResult2(List<Packet> list) {
                return list.get(3).isEmpty() ? GestureRecognizerResult.create(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), BaseVisionTaskApi.generateResultTimestampMs(GestureRecognizerOptions.this.runningMode(), list.get(3))) : GestureRecognizerResult.create(PacketGetter.getProtoVector(list.get(0), LandmarkProto.NormalizedLandmarkList.parser()), PacketGetter.getProtoVector(list.get(1), LandmarkProto.LandmarkList.parser()), PacketGetter.getProtoVector(list.get(2), ClassificationProto.ClassificationList.parser()), PacketGetter.getProtoVector(list.get(3), ClassificationProto.ClassificationList.parser()), BaseVisionTaskApi.generateResultTimestampMs(GestureRecognizerOptions.this.runningMode(), list.get(3)));
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public /* bridge */ /* synthetic */ MPImage convertToTaskInput(List list) {
                return convertToTaskInput((List<Packet>) list);
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public /* bridge */ /* synthetic */ GestureRecognizerResult convertToTaskResult(List list) {
                return convertToTaskResult2((List<Packet>) list);
            }
        });
        gestureRecognizerOptions.resultListener().ifPresent(new LQq9BhA(outputHandler, 0));
        gestureRecognizerOptions.errorListener().ifPresent(new LQq9BhA(outputHandler, 1));
        return new GestureRecognizer(TaskRunner.create(context, TaskInfo.builder().setTaskName(TAG).setTaskRunningModeName(gestureRecognizerOptions.runningMode().name()).setTaskGraphName(TASK_GRAPH_NAME).setInputStreams(INPUT_STREAMS).setOutputStreams(OUTPUT_STREAMS).setTaskOptions(gestureRecognizerOptions).setEnableFlowLimiting(gestureRecognizerOptions.runningMode() == RunningMode.LIVE_STREAM).build(), outputHandler), gestureRecognizerOptions.runningMode());
    }

    private static void validateImageProcessingOptions(ImageProcessingOptions imageProcessingOptions) {
        if (imageProcessingOptions.regionOfInterest().isPresent()) {
            hLre3N.wZgCypW("GestureRecognizer doesn't support region-of-interest.");
        }
    }

    public GestureRecognizerResult recognize(MPImage mPImage) {
        return recognize(mPImage, ImageProcessingOptions.builder().build());
    }

    public void recognizeAsync(MPImage mPImage, long j) {
        recognizeAsync(mPImage, ImageProcessingOptions.builder().build(), j);
    }

    public GestureRecognizerResult recognizeForVideo(MPImage mPImage, long j) {
        return recognizeForVideo(mPImage, ImageProcessingOptions.builder().build(), j);
    }

    public void recognizeAsync(MPImage mPImage, ImageProcessingOptions imageProcessingOptions, long j) {
        validateImageProcessingOptions(imageProcessingOptions);
        sendLiveStreamData(mPImage, imageProcessingOptions, j);
    }

    public GestureRecognizerResult recognize(MPImage mPImage, ImageProcessingOptions imageProcessingOptions) {
        validateImageProcessingOptions(imageProcessingOptions);
        return (GestureRecognizerResult) processImageData(mPImage, imageProcessingOptions);
    }

    public GestureRecognizerResult recognizeForVideo(MPImage mPImage, ImageProcessingOptions imageProcessingOptions, long j) {
        validateImageProcessingOptions(imageProcessingOptions);
        return (GestureRecognizerResult) processVideoData(mPImage, imageProcessingOptions, j);
    }

    public static GestureRecognizer createFromFile(Context context, String str) {
        return createFromOptions(context, GestureRecognizerOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetPath(str).build()).build());
    }
}
