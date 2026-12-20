package com.google.mediapipe.tasks.vision.gesturerecognizer.proto;

import com.google.mediapipe.proto.CalculatorOptionsProto;
import com.google.mediapipe.tasks.core.proto.BaseOptionsProto;
import com.google.mediapipe.tasks.vision.gesturerecognizer.proto.HandGestureRecognizerGraphOptionsProto;
import com.google.mediapipe.tasks.vision.handlandmarker.proto.HandLandmarkerGraphOptionsProto;
import com.google.protobuf.V1u4irID;
import defpackage.G07r1S;
import defpackage.Hbh8MYh;
import defpackage.JXUfVj;
import defpackage.K6SP5uRv;
import defpackage.KZyfnzK;
import defpackage.MKhzAcm;
import defpackage.OHcOk;
import defpackage.Pya3MTG;
import defpackage.c6VIEU;
import defpackage.fYtANAXOh;
import defpackage.iCCvwEy;
import defpackage.mm4JTE;
import defpackage.ocRHAsFW;
import defpackage.u4mgNn;
import defpackage.xd5R7wH;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class GestureRecognizerGraphOptionsProto {

    /* renamed from: com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[mm4JTE.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public interface GestureRecognizerGraphOptionsOrBuilder extends ocRHAsFW {
        BaseOptionsProto.BaseOptions getBaseOptions();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions getHandGestureRecognizerGraphOptions();

        HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions getHandLandmarkerGraphOptions();

        boolean hasBaseOptions();

        boolean hasHandGestureRecognizerGraphOptions();

        boolean hasHandLandmarkerGraphOptions();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private GestureRecognizerGraphOptionsProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
        mKhzAcm.f6rOkeW(GestureRecognizerGraphOptions.ext);
    }

    public static final class GestureRecognizerGraphOptions extends V1u4irID implements GestureRecognizerGraphOptionsOrBuilder {
        public static final int BASE_OPTIONS_FIELD_NUMBER = 1;
        private static final GestureRecognizerGraphOptions DEFAULT_INSTANCE;
        public static final int EXT_FIELD_NUMBER = 479097054;
        public static final int HAND_GESTURE_RECOGNIZER_GRAPH_OPTIONS_FIELD_NUMBER = 3;
        public static final int HAND_LANDMARKER_GRAPH_OPTIONS_FIELD_NUMBER = 2;
        private static volatile JXUfVj PARSER;
        public static final c6VIEU ext;
        private BaseOptionsProto.BaseOptions baseOptions_;
        private int bitField0_;
        private HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions handGestureRecognizerGraphOptions_;
        private HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions handLandmarkerGraphOptions_;

        static {
            GestureRecognizerGraphOptions gestureRecognizerGraphOptions = new GestureRecognizerGraphOptions();
            DEFAULT_INSTANCE = gestureRecognizerGraphOptions;
            V1u4irID.registerDefaultInstance(GestureRecognizerGraphOptions.class, gestureRecognizerGraphOptions);
            ext = V1u4irID.newSingularGeneratedExtension(CalculatorOptionsProto.CalculatorOptions.getDefaultInstance(), getDefaultInstance(), getDefaultInstance(), null, EXT_FIELD_NUMBER, Hbh8MYh.wZgCypW, GestureRecognizerGraphOptions.class);
        }

        private GestureRecognizerGraphOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBaseOptions() {
            this.baseOptions_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHandGestureRecognizerGraphOptions() {
            this.handGestureRecognizerGraphOptions_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHandLandmarkerGraphOptions() {
            this.handLandmarkerGraphOptions_ = null;
            this.bitField0_ &= -3;
        }

        public static GestureRecognizerGraphOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
            baseOptions.getClass();
            BaseOptionsProto.BaseOptions baseOptions2 = this.baseOptions_;
            if (baseOptions2 == null || baseOptions2 == BaseOptionsProto.BaseOptions.getDefaultInstance()) {
                this.baseOptions_ = baseOptions;
            } else {
                this.baseOptions_ = (BaseOptionsProto.BaseOptions) ((BaseOptionsProto.BaseOptions.Builder) BaseOptionsProto.BaseOptions.newBuilder(this.baseOptions_).mergeFrom((V1u4irID) baseOptions)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHandGestureRecognizerGraphOptions(HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions handGestureRecognizerGraphOptions) {
            handGestureRecognizerGraphOptions.getClass();
            HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions handGestureRecognizerGraphOptions2 = this.handGestureRecognizerGraphOptions_;
            if (handGestureRecognizerGraphOptions2 == null || handGestureRecognizerGraphOptions2 == HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions.getDefaultInstance()) {
                this.handGestureRecognizerGraphOptions_ = handGestureRecognizerGraphOptions;
            } else {
                this.handGestureRecognizerGraphOptions_ = (HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions) ((HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions.Builder) HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions.newBuilder(this.handGestureRecognizerGraphOptions_).mergeFrom((V1u4irID) handGestureRecognizerGraphOptions)).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeHandLandmarkerGraphOptions(HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions handLandmarkerGraphOptions) {
            handLandmarkerGraphOptions.getClass();
            HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions handLandmarkerGraphOptions2 = this.handLandmarkerGraphOptions_;
            if (handLandmarkerGraphOptions2 == null || handLandmarkerGraphOptions2 == HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.getDefaultInstance()) {
                this.handLandmarkerGraphOptions_ = handLandmarkerGraphOptions;
            } else {
                this.handLandmarkerGraphOptions_ = (HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions) ((HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.Builder) HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.newBuilder(this.handLandmarkerGraphOptions_).mergeFrom((V1u4irID) handLandmarkerGraphOptions)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static GestureRecognizerGraphOptions parseDelimitedFrom(InputStream inputStream) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GestureRecognizerGraphOptions parseFrom(ByteBuffer byteBuffer) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
            baseOptions.getClass();
            this.baseOptions_ = baseOptions;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHandGestureRecognizerGraphOptions(HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions handGestureRecognizerGraphOptions) {
            handGestureRecognizerGraphOptions.getClass();
            this.handGestureRecognizerGraphOptions_ = handGestureRecognizerGraphOptions;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHandLandmarkerGraphOptions(HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions handLandmarkerGraphOptions) {
            handLandmarkerGraphOptions.getClass();
            this.handLandmarkerGraphOptions_ = handLandmarkerGraphOptions;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj jXUfVj;
            int ordinal = mm4jte.ordinal();
            AnonymousClass1 anonymousClass1 = null;
            switch (ordinal) {
                case 0:
                    return (byte) 1;
                case 1:
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"bitField0_", "baseOptions_", "handLandmarkerGraphOptions_", "handGestureRecognizerGraphOptions_"});
                case 3:
                    return new GestureRecognizerGraphOptions();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (GestureRecognizerGraphOptions.class) {
                        try {
                            jXUfVj = PARSER;
                            if (jXUfVj == null) {
                                jXUfVj = new u4mgNn(DEFAULT_INSTANCE);
                                PARSER = jXUfVj;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return jXUfVj;
                default:
                    xd5R7wH.whjgU();
                    return null;
            }
        }

        @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
        public BaseOptionsProto.BaseOptions getBaseOptions() {
            BaseOptionsProto.BaseOptions baseOptions = this.baseOptions_;
            return baseOptions == null ? BaseOptionsProto.BaseOptions.getDefaultInstance() : baseOptions;
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
        public HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions getHandGestureRecognizerGraphOptions() {
            HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions handGestureRecognizerGraphOptions = this.handGestureRecognizerGraphOptions_;
            return handGestureRecognizerGraphOptions == null ? HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions.getDefaultInstance() : handGestureRecognizerGraphOptions;
        }

        @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
        public HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions getHandLandmarkerGraphOptions() {
            HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions handLandmarkerGraphOptions = this.handLandmarkerGraphOptions_;
            return handLandmarkerGraphOptions == null ? HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.getDefaultInstance() : handLandmarkerGraphOptions;
        }

        @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
        public boolean hasBaseOptions() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
        public boolean hasHandGestureRecognizerGraphOptions() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
        public boolean hasHandLandmarkerGraphOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy newBuilderForType() {
            return newBuilderForType();
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy toBuilder() {
            return toBuilder();
        }

        public static final class Builder extends G07r1S implements GestureRecognizerGraphOptionsOrBuilder {
            private Builder() {
                super(GestureRecognizerGraphOptions.DEFAULT_INSTANCE);
            }

            @Override // defpackage.G07r1S, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ fYtANAXOh build() {
                return build();
            }

            @Override // defpackage.G07r1S, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ fYtANAXOh buildPartial() {
                return super.buildPartial();
            }

            public /* bridge */ /* synthetic */ iCCvwEy clear() {
                return clear();
            }

            public Builder clearBaseOptions() {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).clearBaseOptions();
                return this;
            }

            public Builder clearHandGestureRecognizerGraphOptions() {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).clearHandGestureRecognizerGraphOptions();
                return this;
            }

            public Builder clearHandLandmarkerGraphOptions() {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).clearHandLandmarkerGraphOptions();
                return this;
            }

            @Override // defpackage.G07r1S
            /* renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo1clone() {
                return super.mo1clone();
            }

            @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
            public BaseOptionsProto.BaseOptions getBaseOptions() {
                return ((GestureRecognizerGraphOptions) this.instance).getBaseOptions();
            }

            @Override // defpackage.G07r1S, defpackage.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
            public HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions getHandGestureRecognizerGraphOptions() {
                return ((GestureRecognizerGraphOptions) this.instance).getHandGestureRecognizerGraphOptions();
            }

            @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
            public HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions getHandLandmarkerGraphOptions() {
                return ((GestureRecognizerGraphOptions) this.instance).getHandLandmarkerGraphOptions();
            }

            @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
            public boolean hasBaseOptions() {
                return ((GestureRecognizerGraphOptions) this.instance).hasBaseOptions();
            }

            @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
            public boolean hasHandGestureRecognizerGraphOptions() {
                return ((GestureRecognizerGraphOptions) this.instance).hasHandGestureRecognizerGraphOptions();
            }

            @Override // com.google.mediapipe.tasks.vision.gesturerecognizer.proto.GestureRecognizerGraphOptionsProto.GestureRecognizerGraphOptionsOrBuilder
            public boolean hasHandLandmarkerGraphOptions() {
                return ((GestureRecognizerGraphOptions) this.instance).hasHandLandmarkerGraphOptions();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            public Builder mergeBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).mergeBaseOptions(baseOptions);
                return this;
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeHandGestureRecognizerGraphOptions(HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions handGestureRecognizerGraphOptions) {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).mergeHandGestureRecognizerGraphOptions(handGestureRecognizerGraphOptions);
                return this;
            }

            public Builder mergeHandLandmarkerGraphOptions(HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions handLandmarkerGraphOptions) {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).mergeHandLandmarkerGraphOptions(handLandmarkerGraphOptions);
                return this;
            }

            public Builder setBaseOptions(BaseOptionsProto.BaseOptions.Builder builder) {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).setBaseOptions((BaseOptionsProto.BaseOptions) builder.build());
                return this;
            }

            public Builder setHandGestureRecognizerGraphOptions(HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions.Builder builder) {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).setHandGestureRecognizerGraphOptions((HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions) builder.build());
                return this;
            }

            public Builder setHandLandmarkerGraphOptions(HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions.Builder builder) {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).setHandLandmarkerGraphOptions((HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions) builder.build());
                return this;
            }

            @Override // defpackage.G07r1S
            /* renamed from: clone */
            public /* bridge */ /* synthetic */ iCCvwEy mo1clone() {
                return super.mo1clone();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            @Override // defpackage.G07r1S
            /* renamed from: clone */
            public /* bridge */ /* synthetic */ Object mo1clone() {
                return super.mo1clone();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(OHcOk oHcOk) {
                return super.mergeFrom(oHcOk);
            }

            public /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            @Override // defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
                return super.mergeFrom(oHcOk, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(KZyfnzK kZyfnzK) {
                return super.mergeFrom(kZyfnzK);
            }

            @Override // defpackage.G07r1S, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            @Override // defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(fYtANAXOh fytanaxoh) {
                return super.mergeFrom(fytanaxoh);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(InputStream inputStream) {
                return super.mergeFrom(inputStream);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
                return super.mergeFrom(inputStream, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr) {
                return super.mergeFrom(bArr);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m210mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m211mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).setBaseOptions(baseOptions);
                return this;
            }

            public Builder setHandGestureRecognizerGraphOptions(HandGestureRecognizerGraphOptionsProto.HandGestureRecognizerGraphOptions handGestureRecognizerGraphOptions) {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).setHandGestureRecognizerGraphOptions(handGestureRecognizerGraphOptions);
                return this;
            }

            public Builder setHandLandmarkerGraphOptions(HandLandmarkerGraphOptionsProto.HandLandmarkerGraphOptions handLandmarkerGraphOptions) {
                copyOnWrite();
                ((GestureRecognizerGraphOptions) this.instance).setHandLandmarkerGraphOptions(handLandmarkerGraphOptions);
                return this;
            }
        }

        public static Builder newBuilder(GestureRecognizerGraphOptions gestureRecognizerGraphOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(gestureRecognizerGraphOptions);
        }

        public static GestureRecognizerGraphOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static GestureRecognizerGraphOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static GestureRecognizerGraphOptions parseFrom(OHcOk oHcOk) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static GestureRecognizerGraphOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static GestureRecognizerGraphOptions parseFrom(byte[] bArr) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GestureRecognizerGraphOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static GestureRecognizerGraphOptions parseFrom(InputStream inputStream) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GestureRecognizerGraphOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static GestureRecognizerGraphOptions parseFrom(KZyfnzK kZyfnzK) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static GestureRecognizerGraphOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (GestureRecognizerGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
