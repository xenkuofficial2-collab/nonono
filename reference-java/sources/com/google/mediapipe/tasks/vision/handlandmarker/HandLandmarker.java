package com.google.mediapipe.tasks.vision.handlandmarker;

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
import com.google.mediapipe.tasks.components.containers.Connection;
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
import com.google.mediapipe.tasks.vision.handdetector.proto.HandDetectorGraphOptionsProto;
import com.google.mediapipe.tasks.vision.handlandmarker.AutoValue_HandLandmarker_HandLandmarkerOptions;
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
import java.util.Set;

/* loaded from: classes2.dex */
public final class HandLandmarker extends BaseVisionTaskApi {
    private static final int HANDEDNESS_OUT_STREAM_INDEX = 2;
    public static final Set<Connection> HAND_CONNECTIONS;
    public static final Set<Connection> HAND_INDEX_FINGER_CONNECTIONS;
    public static final Set<Connection> HAND_MIDDLE_FINGER_CONNECTIONS;
    public static final Set<Connection> HAND_PALM_CONNECTIONS;
    public static final Set<Connection> HAND_PINKY_FINGER_CONNECTIONS;
    public static final Set<Connection> HAND_RING_FINGER_CONNECTIONS;
    public static final Set<Connection> HAND_THUMB_CONNECTIONS;
    private static final String IMAGE_IN_STREAM_NAME = "image_in";
    private static final int IMAGE_OUT_STREAM_INDEX = 3;
    private static final int LANDMARKS_OUT_STREAM_INDEX = 0;
    private static final String NORM_RECT_IN_STREAM_NAME = "norm_rect_in";
    private static final String TAG = "HandLandmarker";
    private static final String TASK_GRAPH_NAME = "mediapipe.tasks.vision.hand_landmarker.HandLandmarkerGraph";
    private static final int WORLD_LANDMARKS_OUT_STREAM_INDEX = 1;
    private static final List<String> INPUT_STREAMS = Collections.unmodifiableList(Arrays.asList("IMAGE:image_in", "NORM_RECT:norm_rect_in"));
    private static final List<String> OUTPUT_STREAMS = Collections.unmodifiableList(Arrays.asList("LANDMARKS:hand_landmarks", "WORLD_LANDMARKS:world_hand_landmarks", "HANDEDNESS:handedness", "IMAGE:image_out"));

    public static abstract class HandLandmarkerOptions extends TaskOptions {

        public static abstract class Builder {
            public abstract HandLandmarkerOptions autoBuild();

            public final HandLandmarkerOptions build() {
                HandLandmarkerOptions autoBuild = autoBuild();
                if (autoBuild.runningMode() == RunningMode.LIVE_STREAM) {
                    if (!autoBuild.resultListener().isPresent()) {
                        hLre3N.wZgCypW("The hand landmarker is in the live stream mode, a user-defined result listener must be provided in HandLandmarkerOptions.");
                        return null;
                    }
                } else if (autoBuild.resultListener().isPresent()) {
                    hLre3N.wZgCypW("The hand landmarker is in the image or the video mode, a user-defined result listener shouldn't be provided in HandLandmarkerOptions.");
                    return null;
                }
                return autoBuild;
            }

            public abstract Builder setBaseOptions(BaseOptions baseOptions);

            public abstract Builder setErrorListener(ErrorListener errorListener);

            public abstract Builder setMinHandDetectionConfidence(Float f);

            public abstract Builder setMinHandPresenceConfidence(Float f);

            public abstract Builder setMinTrackingConfidence(Float f);

            public abstract Builder setNumHands(Integer num);

            public abstract Builder setResultListener(OutputHandler.ResultListener<HandLandmarkerResult, MPImage> resultListener);

            public abstract Builder setRunningMode(RunningMode runningMode);
        }

        public static Builder builder() {
            Builder numHands = new AutoValue_HandLandmarker_HandLandmarkerOptions.Builder().setRunningMode(RunningMode.IMAGE).setNumHands(1);
            Float valueOf = Float.valueOf(0.5f);
            return numHands.setMinHandDetectionConfidence(valueOf).setMinHandPresenceConfidence(valueOf).setMinTrackingConfidence(valueOf);
        }

        public abstract BaseOptions baseOptions();

        @Override // com.google.mediapipe.tasks.core.TaskOptions
        public CalculatorOptionsProto.CalculatorOptions convertToCalculatorOptionsProto() {
            HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.Builder baseOptions = HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.newBuilder().setBaseOptions((BaseOptionsProto.BaseOptions) ((BaseOptionsProto.BaseOptions.Builder) BaseOptionsProto.BaseOptions.newBuilder().setUseStreamMode(runningMode() != RunningMode.IMAGE).mergeFrom((V1u4irID) convertBaseOptionsToProto(baseOptions()))).build());
            HandDetectorGraphOptionsProto.HandDetectorGraphOptions.Builder newBuilder = HandDetectorGraphOptionsProto.HandDetectorGraphOptions.newBuilder();
            Optional<Integer> numHands = numHands();
            Objects.requireNonNull(newBuilder);
            numHands.ifPresent(new v3uGIHuIy(newBuilder, 0));
            minHandDetectionConfidence().ifPresent(new v3uGIHuIy(newBuilder, 1));
            HandLandmarksDetectorGraphOptionsProto.HandLandmarksDetectorGraphOptions.Builder newBuilder2 = HandLandmarksDetectorGraphOptionsProto.HandLandmarksDetectorGraphOptions.newBuilder();
            Optional<Float> minHandPresenceConfidence = minHandPresenceConfidence();
            Objects.requireNonNull(newBuilder2);
            minHandPresenceConfidence.ifPresent(new PaLixp(newBuilder2, 2));
            Optional<Float> minTrackingConfidence = minTrackingConfidence();
            Objects.requireNonNull(baseOptions);
            minTrackingConfidence.ifPresent(new PaLixp(baseOptions, 3));
            baseOptions.setHandDetectorGraphOptions((HandDetectorGraphOptionsProto.HandDetectorGraphOptions) newBuilder.build()).setHandLandmarksDetectorGraphOptions((HandLandmarksDetectorGraphOptionsProto.HandLandmarksDetectorGraphOptions) newBuilder2.build());
            return (CalculatorOptionsProto.CalculatorOptions) ((CalculatorOptionsProto.CalculatorOptions.Builder) CalculatorOptionsProto.CalculatorOptions.newBuilder().setExtension(HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.ext, (HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions) baseOptions.build())).build();
        }

        public abstract Optional<ErrorListener> errorListener();

        public abstract Optional<Float> minHandDetectionConfidence();

        public abstract Optional<Float> minHandPresenceConfidence();

        public abstract Optional<Float> minTrackingConfidence();

        public abstract Optional<Integer> numHands();

        public abstract Optional<OutputHandler.ResultListener<HandLandmarkerResult, MPImage>> resultListener();

        public abstract RunningMode runningMode();
    }

    static {
        System.loadLibrary("mediapipe_tasks_jni");
        HAND_PALM_CONNECTIONS = HandLandmarksConnections.HAND_PALM_CONNECTIONS;
        HAND_THUMB_CONNECTIONS = HandLandmarksConnections.HAND_THUMB_CONNECTIONS;
        HAND_INDEX_FINGER_CONNECTIONS = HandLandmarksConnections.HAND_INDEX_FINGER_CONNECTIONS;
        HAND_MIDDLE_FINGER_CONNECTIONS = HandLandmarksConnections.HAND_MIDDLE_FINGER_CONNECTIONS;
        HAND_RING_FINGER_CONNECTIONS = HandLandmarksConnections.HAND_RING_FINGER_CONNECTIONS;
        HAND_PINKY_FINGER_CONNECTIONS = HandLandmarksConnections.HAND_PINKY_FINGER_CONNECTIONS;
        HAND_CONNECTIONS = HandLandmarksConnections.HAND_CONNECTIONS;
    }

    private HandLandmarker(TaskRunner taskRunner, RunningMode runningMode) {
        super(taskRunner, runningMode, IMAGE_IN_STREAM_NAME, NORM_RECT_IN_STREAM_NAME);
    }

    public static HandLandmarker createFromBuffer(Context context, ByteBuffer byteBuffer) {
        return createFromOptions(context, HandLandmarkerOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetBuffer(byteBuffer).build()).build());
    }

    public static HandLandmarker createFromFile(Context context, File file) {
        ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
        try {
            HandLandmarker createFromOptions = createFromOptions(context, HandLandmarkerOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetFileDescriptor(Integer.valueOf(open.getFd())).build()).build());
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

    public static HandLandmarker createFromOptions(Context context, final HandLandmarkerOptions handLandmarkerOptions) {
        OutputHandler outputHandler = new OutputHandler();
        outputHandler.setOutputPacketConverter(new OutputHandler.OutputPacketConverter<HandLandmarkerResult, MPImage>() { // from class: com.google.mediapipe.tasks.vision.handlandmarker.HandLandmarker.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public MPImage convertToTaskInput(List<Packet> list) {
                return new BitmapImageBuilder(AndroidPacketGetter.getBitmap(list.get(3))).build();
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            /* renamed from: convertToTaskResult, reason: avoid collision after fix types in other method */
            public HandLandmarkerResult convertToTaskResult2(List<Packet> list) {
                return list.get(0).isEmpty() ? HandLandmarkerResult.create(new ArrayList(), new ArrayList(), new ArrayList(), BaseVisionTaskApi.generateResultTimestampMs(HandLandmarkerOptions.this.runningMode(), list.get(0))) : HandLandmarkerResult.create(PacketGetter.getProtoVector(list.get(0), LandmarkProto.NormalizedLandmarkList.parser()), PacketGetter.getProtoVector(list.get(1), LandmarkProto.LandmarkList.parser()), PacketGetter.getProtoVector(list.get(2), ClassificationProto.ClassificationList.parser()), BaseVisionTaskApi.generateResultTimestampMs(HandLandmarkerOptions.this.runningMode(), list.get(0)));
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public /* bridge */ /* synthetic */ MPImage convertToTaskInput(List list) {
                return convertToTaskInput((List<Packet>) list);
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public /* bridge */ /* synthetic */ HandLandmarkerResult convertToTaskResult(List list) {
                return convertToTaskResult2((List<Packet>) list);
            }
        });
        handLandmarkerOptions.resultListener().ifPresent(new LQq9BhA(outputHandler, 0));
        handLandmarkerOptions.errorListener().ifPresent(new LQq9BhA(outputHandler, 1));
        return new HandLandmarker(TaskRunner.create(context, TaskInfo.builder().setTaskName(TAG).setTaskRunningModeName(handLandmarkerOptions.runningMode().name()).setTaskGraphName(TASK_GRAPH_NAME).setInputStreams(INPUT_STREAMS).setOutputStreams(OUTPUT_STREAMS).setTaskOptions(handLandmarkerOptions).setEnableFlowLimiting(handLandmarkerOptions.runningMode() == RunningMode.LIVE_STREAM).build(), outputHandler), handLandmarkerOptions.runningMode());
    }

    private static void validateImageProcessingOptions(ImageProcessingOptions imageProcessingOptions) {
        if (imageProcessingOptions.regionOfInterest().isPresent()) {
            hLre3N.wZgCypW("HandLandmarker doesn't support region-of-interest.");
        }
    }

    public HandLandmarkerResult detect(MPImage mPImage) {
        return detect(mPImage, ImageProcessingOptions.builder().build());
    }

    public void detectAsync(MPImage mPImage, long j) {
        detectAsync(mPImage, ImageProcessingOptions.builder().build(), j);
    }

    public HandLandmarkerResult detectForVideo(MPImage mPImage, long j) {
        return detectForVideo(mPImage, ImageProcessingOptions.builder().build(), j);
    }

    public void detectAsync(MPImage mPImage, ImageProcessingOptions imageProcessingOptions, long j) {
        validateImageProcessingOptions(imageProcessingOptions);
        sendLiveStreamData(mPImage, imageProcessingOptions, j);
    }

    public HandLandmarkerResult detect(MPImage mPImage, ImageProcessingOptions imageProcessingOptions) {
        validateImageProcessingOptions(imageProcessingOptions);
        return (HandLandmarkerResult) processImageData(mPImage, imageProcessingOptions);
    }

    public HandLandmarkerResult detectForVideo(MPImage mPImage, ImageProcessingOptions imageProcessingOptions, long j) {
        validateImageProcessingOptions(imageProcessingOptions);
        return (HandLandmarkerResult) processVideoData(mPImage, imageProcessingOptions, j);
    }

    public static HandLandmarker createFromFile(Context context, String str) {
        return createFromOptions(context, HandLandmarkerOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetPath(str).build()).build());
    }
}
