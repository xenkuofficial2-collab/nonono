package com.google.mediapipe.tasks.vision.holisticlandmarker;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.google.mediapipe.formats.proto.ClassificationProto;
import com.google.mediapipe.formats.proto.LandmarkProto;
import com.google.mediapipe.framework.AndroidPacketGetter;
import com.google.mediapipe.framework.MediaPipeException;
import com.google.mediapipe.framework.Packet;
import com.google.mediapipe.framework.PacketGetter;
import com.google.mediapipe.framework.image.BitmapImageBuilder;
import com.google.mediapipe.framework.image.ByteBufferImageBuilder;
import com.google.mediapipe.framework.image.MPImage;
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
import com.google.mediapipe.tasks.vision.facedetector.proto.FaceDetectorGraphOptionsProto;
import com.google.mediapipe.tasks.vision.facelandmarker.proto.FaceLandmarksDetectorGraphOptionsProto;
import com.google.mediapipe.tasks.vision.handlandmarker.proto.HandLandmarksDetectorGraphOptionsProto;
import com.google.mediapipe.tasks.vision.holisticlandmarker.AutoValue_HolisticLandmarker_HolisticLandmarkerOptions;
import com.google.mediapipe.tasks.vision.holisticlandmarker.proto.HolisticLandmarkerGraphOptionsProto;
import com.google.mediapipe.tasks.vision.posedetector.proto.PoseDetectorGraphOptionsProto;
import com.google.mediapipe.tasks.vision.poselandmarker.proto.PoseLandmarksDetectorGraphOptionsProto;
import com.google.protobuf.Any;
import com.google.protobuf.V1u4irID;
import defpackage.LQq9BhA;
import defpackage.Oh1kh;
import defpackage.PaLixp;
import defpackage.grbZuTFxR;
import defpackage.hLre3N;
import defpackage.xLSTLKMaP;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes2.dex */
public final class HolisticLandmarker extends BaseVisionTaskApi {
    private static final boolean DEFAULT_OUTPUT_FACE_BLENDSHAPES = false;
    private static final boolean DEFAULT_OUTPUT_SEGMENTATION_MASKS = false;
    private static final float DEFAULT_PRESENCE_THRESHOLD = 0.5f;
    private static final float DEFAULT_SUPPRESION_THRESHOLD = 0.3f;
    private static final String FACE_BLENDSHAPES_STREAM = "extra_blendshapes";
    private static final int FACE_LANDMARKS_OUT_STREAM_INDEX = 0;
    private static final String FACE_LANDMARKS_STREAM = "face_landmarks";
    private static final String IMAGE_IN_STREAM_NAME = "image_in";
    private static final int IMAGE_OUT_STREAM_INDEX = 7;
    private static final String IMAGE_OUT_STREAM_NAME = "image_out";
    private static final List<String> INPUT_STREAMS = Collections.unmodifiableList(Arrays.asList("IMAGE:image_in"));
    private static final int LEFT_HAND_LANDMARKS_OUT_STREAM_INDEX = 3;
    private static final String LEFT_HAND_LANDMARKS_STREAM = "left_hand_landmarks";
    private static final int LEFT_HAND_WORLD_LANDMARKS_OUT_STREAM_INDEX = 4;
    private static final String LEFT_HAND_WORLD_LANDMARKS_STREAM = "left_hand_world_landmarks";
    private static final int POSE_LANDMARKS_OUT_STREAM_INDEX = 1;
    private static final String POSE_LANDMARKS_STREAM = "pose_landmarks";
    private static final String POSE_SEGMENTATION_MASK_STREAM = "pose_segmentation_mask";
    private static final int POSE_WORLD_LANDMARKS_OUT_STREAM_INDEX = 2;
    private static final String POSE_WORLD_LANDMARKS_STREAM = "pose_world_landmarks";
    private static final int RIGHT_HAND_LANDMARKS_OUT_STREAM_INDEX = 5;
    private static final String RIGHT_HAND_LANDMARKS_STREAM = "right_hand_landmarks";
    private static final int RIGHT_HAND_WORLD_LANDMARKS_OUT_STREAM_INDEX = 6;
    private static final String RIGHT_HAND_WORLD_LANDMARKS_STREAM = "right_hand_world_landmarks";
    private static final String TAG = "HolisticLandmarker";
    private static final String TASK_GRAPH_NAME = "mediapipe.tasks.vision.holistic_landmarker.HolisticLandmarkerGraph";

    public static abstract class HolisticLandmarkerOptions extends TaskOptions {

        public static abstract class Builder {
            public abstract HolisticLandmarkerOptions autoBuild();

            public final HolisticLandmarkerOptions build() {
                HolisticLandmarkerOptions autoBuild = autoBuild();
                if (autoBuild.runningMode() == RunningMode.LIVE_STREAM) {
                    if (!autoBuild.resultListener().isPresent()) {
                        hLre3N.wZgCypW("The holistic landmarker is in the live stream mode, a user-defined result listener must be provided in HolisticLandmarkerOptions.");
                        return null;
                    }
                } else if (autoBuild.resultListener().isPresent()) {
                    hLre3N.wZgCypW("The holistic landmarker is in the image or the video mode, a user-defined result listener shouldn't be provided in HolisticLandmarkerOptions.");
                    return null;
                }
                return autoBuild;
            }

            public abstract Builder setBaseOptions(BaseOptions baseOptions);

            public abstract Builder setErrorListener(ErrorListener errorListener);

            public abstract Builder setMinFaceDetectionConfidence(Float f);

            public abstract Builder setMinFacePresenceConfidence(Float f);

            public abstract Builder setMinFaceSuppressionThreshold(Float f);

            public abstract Builder setMinHandLandmarksConfidence(Float f);

            public abstract Builder setMinPoseDetectionConfidence(Float f);

            public abstract Builder setMinPosePresenceConfidence(Float f);

            public abstract Builder setMinPoseSuppressionThreshold(Float f);

            public abstract Builder setOutputFaceBlendshapes(boolean z);

            public abstract Builder setOutputPoseSegmentationMasks(boolean z);

            public abstract Builder setResultListener(OutputHandler.ResultListener<HolisticLandmarkerResult, MPImage> resultListener);

            public abstract Builder setRunningMode(RunningMode runningMode);
        }

        public static Builder builder() {
            Builder runningMode = new AutoValue_HolisticLandmarker_HolisticLandmarkerOptions.Builder().setRunningMode(RunningMode.IMAGE);
            Float valueOf = Float.valueOf(HolisticLandmarker.DEFAULT_PRESENCE_THRESHOLD);
            Builder minFaceDetectionConfidence = runningMode.setMinFaceDetectionConfidence(valueOf);
            Float valueOf2 = Float.valueOf(HolisticLandmarker.DEFAULT_SUPPRESION_THRESHOLD);
            return minFaceDetectionConfidence.setMinFaceSuppressionThreshold(valueOf2).setMinFacePresenceConfidence(valueOf).setMinPoseDetectionConfidence(valueOf).setMinPoseSuppressionThreshold(valueOf2).setMinPosePresenceConfidence(valueOf).setMinHandLandmarksConfidence(valueOf).setOutputFaceBlendshapes(false).setOutputPoseSegmentationMasks(false);
        }

        public abstract BaseOptions baseOptions();

        @Override // com.google.mediapipe.tasks.core.TaskOptions
        public Any convertToAnyProto() {
            int i = 0;
            HolisticLandmarkerGraphOptionsProto.HolisticLandmarkerGraphOptions.Builder baseOptions = HolisticLandmarkerGraphOptionsProto.HolisticLandmarkerGraphOptions.newBuilder().setBaseOptions((BaseOptionsProto.BaseOptions) ((BaseOptionsProto.BaseOptions.Builder) BaseOptionsProto.BaseOptions.newBuilder().setUseStreamMode(runningMode() != RunningMode.IMAGE).mergeFrom((V1u4irID) convertBaseOptionsToProto(baseOptions()))).build());
            HandLandmarksDetectorGraphOptionsProto.HandLandmarksDetectorGraphOptions.Builder newBuilder = HandLandmarksDetectorGraphOptionsProto.HandLandmarksDetectorGraphOptions.newBuilder();
            FaceDetectorGraphOptionsProto.FaceDetectorGraphOptions.Builder newBuilder2 = FaceDetectorGraphOptionsProto.FaceDetectorGraphOptions.newBuilder();
            FaceLandmarksDetectorGraphOptionsProto.FaceLandmarksDetectorGraphOptions.Builder newBuilder3 = FaceLandmarksDetectorGraphOptionsProto.FaceLandmarksDetectorGraphOptions.newBuilder();
            PoseDetectorGraphOptionsProto.PoseDetectorGraphOptions.Builder newBuilder4 = PoseDetectorGraphOptionsProto.PoseDetectorGraphOptions.newBuilder();
            PoseLandmarksDetectorGraphOptionsProto.PoseLandmarksDetectorGraphOptions.Builder newBuilder5 = PoseLandmarksDetectorGraphOptionsProto.PoseLandmarksDetectorGraphOptions.newBuilder();
            Optional<Float> minHandLandmarksConfidence = minHandLandmarksConfidence();
            Objects.requireNonNull(newBuilder);
            minHandLandmarksConfidence.ifPresent(new PaLixp(newBuilder, 2));
            Optional<Float> minPoseDetectionConfidence = minPoseDetectionConfidence();
            Objects.requireNonNull(newBuilder4);
            minPoseDetectionConfidence.ifPresent(new xLSTLKMaP(newBuilder4, 0));
            minPoseSuppressionThreshold().ifPresent(new xLSTLKMaP(newBuilder4, 1));
            Optional<Float> minPosePresenceConfidence = minPosePresenceConfidence();
            Objects.requireNonNull(newBuilder5);
            minPosePresenceConfidence.ifPresent(new PaLixp(newBuilder5, 4));
            Optional<Float> minFaceDetectionConfidence = minFaceDetectionConfidence();
            Objects.requireNonNull(newBuilder2);
            minFaceDetectionConfidence.ifPresent(new grbZuTFxR(newBuilder2, 1));
            minFaceSuppressionThreshold().ifPresent(new grbZuTFxR(newBuilder2, 2));
            Optional<Float> minFacePresenceConfidence = minFacePresenceConfidence();
            Objects.requireNonNull(newBuilder3);
            minFacePresenceConfidence.ifPresent(new PaLixp(newBuilder3, i));
            baseOptions.setHandLandmarksDetectorGraphOptions((HandLandmarksDetectorGraphOptionsProto.HandLandmarksDetectorGraphOptions) newBuilder.build()).setFaceDetectorGraphOptions((FaceDetectorGraphOptionsProto.FaceDetectorGraphOptions) newBuilder2.build()).setFaceLandmarksDetectorGraphOptions((FaceLandmarksDetectorGraphOptionsProto.FaceLandmarksDetectorGraphOptions) newBuilder3.build()).setPoseDetectorGraphOptions((PoseDetectorGraphOptionsProto.PoseDetectorGraphOptions) newBuilder4.build()).setPoseLandmarksDetectorGraphOptions((PoseLandmarksDetectorGraphOptionsProto.PoseLandmarksDetectorGraphOptions) newBuilder5.build());
            Oh1kh HFMOOd6dn = Any.HFMOOd6dn();
            HFMOOd6dn.whjgU();
            HFMOOd6dn.ezDzCv6(((HolisticLandmarkerGraphOptionsProto.HolisticLandmarkerGraphOptions) baseOptions.build()).toByteString());
            return HFMOOd6dn.build();
        }

        public abstract Optional<ErrorListener> errorListener();

        public abstract Optional<Float> minFaceDetectionConfidence();

        public abstract Optional<Float> minFacePresenceConfidence();

        public abstract Optional<Float> minFaceSuppressionThreshold();

        public abstract Optional<Float> minHandLandmarksConfidence();

        public abstract Optional<Float> minPoseDetectionConfidence();

        public abstract Optional<Float> minPosePresenceConfidence();

        public abstract Optional<Float> minPoseSuppressionThreshold();

        public abstract boolean outputFaceBlendshapes();

        public abstract boolean outputPoseSegmentationMasks();

        public abstract Optional<OutputHandler.ResultListener<HolisticLandmarkerResult, MPImage>> resultListener();

        public abstract RunningMode runningMode();
    }

    static {
        System.loadLibrary("mediapipe_tasks_jni");
    }

    private HolisticLandmarker(TaskRunner taskRunner, RunningMode runningMode) {
        super(taskRunner, runningMode, IMAGE_IN_STREAM_NAME, "");
    }

    public static HolisticLandmarker createFromBuffer(Context context, ByteBuffer byteBuffer) {
        return createFromOptions(context, HolisticLandmarkerOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetBuffer(byteBuffer).build()).build());
    }

    public static HolisticLandmarker createFromFile(Context context, File file) {
        ParcelFileDescriptor open = ParcelFileDescriptor.open(file, 268435456);
        try {
            HolisticLandmarker createFromOptions = createFromOptions(context, HolisticLandmarkerOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetFileDescriptor(Integer.valueOf(open.getFd())).build()).build());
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

    public static HolisticLandmarker createFromOptions(Context context, final HolisticLandmarkerOptions holisticLandmarkerOptions) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("FACE_LANDMARKS:face_landmarks");
        arrayList.add("POSE_LANDMARKS:pose_landmarks");
        arrayList.add("POSE_WORLD_LANDMARKS:pose_world_landmarks");
        arrayList.add("LEFT_HAND_LANDMARKS:left_hand_landmarks");
        arrayList.add("LEFT_HAND_WORLD_LANDMARKS:left_hand_world_landmarks");
        arrayList.add("RIGHT_HAND_LANDMARKS:right_hand_landmarks");
        arrayList.add("RIGHT_HAND_WORLD_LANDMARKS:right_hand_world_landmarks");
        arrayList.add("IMAGE:image_out");
        final int[] iArr = {-1};
        if (holisticLandmarkerOptions.outputFaceBlendshapes()) {
            arrayList.add("FACE_BLENDSHAPES:extra_blendshapes");
            iArr[0] = arrayList.size() - 1;
        }
        final int[] iArr2 = {-1};
        if (holisticLandmarkerOptions.outputPoseSegmentationMasks()) {
            arrayList.add("POSE_SEGMENTATION_MASK:pose_segmentation_mask");
            iArr2[0] = arrayList.size() - 1;
        }
        OutputHandler outputHandler = new OutputHandler();
        outputHandler.setOutputPacketConverter(new OutputHandler.OutputPacketConverter<HolisticLandmarkerResult, MPImage>() { // from class: com.google.mediapipe.tasks.vision.holisticlandmarker.HolisticLandmarker.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public MPImage convertToTaskInput(List<Packet> list) {
                return new BitmapImageBuilder(AndroidPacketGetter.getBitmap(list.get(7))).build();
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            /* renamed from: convertToTaskResult, reason: avoid collision after fix types in other method */
            public HolisticLandmarkerResult convertToTaskResult2(List<Packet> list) {
                return HolisticLandmarkerResult.create(HolisticLandmarker.getNormalizedLandmarkList(list.get(0)), HolisticLandmarkerOptions.this.outputFaceBlendshapes() ? Optional.of((ClassificationProto.ClassificationList) PacketGetter.getProto(list.get(iArr[0]), ClassificationProto.ClassificationList.parser())) : Optional.empty(), HolisticLandmarker.getNormalizedLandmarkList(list.get(1)), HolisticLandmarker.getLandmarkList(list.get(2)), HolisticLandmarkerOptions.this.outputPoseSegmentationMasks() ? Optional.of(HolisticLandmarker.getSegmentationMask(list, iArr2[0])) : Optional.empty(), HolisticLandmarker.getNormalizedLandmarkList(list.get(3)), HolisticLandmarker.getLandmarkList(list.get(4)), HolisticLandmarker.getNormalizedLandmarkList(list.get(5)), HolisticLandmarker.getLandmarkList(list.get(6)), BaseVisionTaskApi.generateResultTimestampMs(HolisticLandmarkerOptions.this.runningMode(), list.get(0)));
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public /* bridge */ /* synthetic */ MPImage convertToTaskInput(List list) {
                return convertToTaskInput((List<Packet>) list);
            }

            @Override // com.google.mediapipe.tasks.core.OutputHandler.OutputPacketConverter
            public /* bridge */ /* synthetic */ HolisticLandmarkerResult convertToTaskResult(List list) {
                return convertToTaskResult2((List<Packet>) list);
            }
        });
        holisticLandmarkerOptions.resultListener().ifPresent(new LQq9BhA(outputHandler, 0));
        holisticLandmarkerOptions.errorListener().ifPresent(new LQq9BhA(outputHandler, 1));
        return new HolisticLandmarker(TaskRunner.create(context, TaskInfo.builder().setTaskName(TAG).setTaskRunningModeName(holisticLandmarkerOptions.runningMode().name()).setTaskGraphName(TASK_GRAPH_NAME).setInputStreams(INPUT_STREAMS).setOutputStreams(arrayList).setTaskOptions(holisticLandmarkerOptions).setEnableFlowLimiting(holisticLandmarkerOptions.runningMode() == RunningMode.LIVE_STREAM).build(), outputHandler), holisticLandmarkerOptions.runningMode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LandmarkProto.LandmarkList getLandmarkList(Packet packet) {
        return packet.isEmpty() ? LandmarkProto.LandmarkList.getDefaultInstance() : (LandmarkProto.LandmarkList) PacketGetter.getProto(packet, LandmarkProto.LandmarkList.parser());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LandmarkProto.NormalizedLandmarkList getNormalizedLandmarkList(Packet packet) {
        return packet.isEmpty() ? LandmarkProto.NormalizedLandmarkList.getDefaultInstance() : (LandmarkProto.NormalizedLandmarkList) PacketGetter.getProto(packet, LandmarkProto.NormalizedLandmarkList.parser());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MPImage getSegmentationMask(List<Packet> list, int i) {
        int imageWidth = PacketGetter.getImageWidth(list.get(i));
        int imageHeight = PacketGetter.getImageHeight(list.get(i));
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(imageWidth * imageHeight * 4);
        if (PacketGetter.getImageData(list.get(i), allocateDirect)) {
            return new ByteBufferImageBuilder(allocateDirect, imageWidth, imageHeight, 10).build();
        }
        throw new MediaPipeException(MediaPipeException.StatusCode.INTERNAL.ordinal(), "There was an error getting the sefmentation mask.");
    }

    private static void validateImageProcessingOptions(ImageProcessingOptions imageProcessingOptions) {
        if (imageProcessingOptions.regionOfInterest().isPresent()) {
            hLre3N.wZgCypW("HolisticLandmarker doesn't support region-of-interest.");
        }
    }

    public HolisticLandmarkerResult detect(MPImage mPImage) {
        return detect(mPImage, ImageProcessingOptions.builder().build());
    }

    public void detectAsync(MPImage mPImage, long j) {
        detectAsync(mPImage, ImageProcessingOptions.builder().build(), j);
    }

    public HolisticLandmarkerResult detectForVideo(MPImage mPImage, long j) {
        return detectForVideo(mPImage, ImageProcessingOptions.builder().build(), j);
    }

    public void detectAsync(MPImage mPImage, ImageProcessingOptions imageProcessingOptions, long j) {
        validateImageProcessingOptions(imageProcessingOptions);
        sendLiveStreamData(mPImage, imageProcessingOptions, j);
    }

    public HolisticLandmarkerResult detect(MPImage mPImage, ImageProcessingOptions imageProcessingOptions) {
        validateImageProcessingOptions(imageProcessingOptions);
        return (HolisticLandmarkerResult) processImageData(mPImage, imageProcessingOptions);
    }

    public HolisticLandmarkerResult detectForVideo(MPImage mPImage, ImageProcessingOptions imageProcessingOptions, long j) {
        validateImageProcessingOptions(imageProcessingOptions);
        return (HolisticLandmarkerResult) processVideoData(mPImage, imageProcessingOptions, j);
    }

    public static HolisticLandmarker createFromFile(Context context, String str) {
        return createFromOptions(context, HolisticLandmarkerOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetPath(str).build()).build());
    }
}
