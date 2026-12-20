package com.google.mediapipe.tasks.core.proto;

import com.google.mediapipe.gpu.GpuOriginProto;
import com.google.mediapipe.tasks.core.proto.AccelerationProto;
import com.google.mediapipe.tasks.core.proto.ExternalFileProto;
import com.google.protobuf.V1u4irID;
import defpackage.G07r1S;
import defpackage.JXUfVj;
import defpackage.K6SP5uRv;
import defpackage.KZyfnzK;
import defpackage.MKhzAcm;
import defpackage.OHcOk;
import defpackage.Pya3MTG;
import defpackage.fYtANAXOh;
import defpackage.iCCvwEy;
import defpackage.mm4JTE;
import defpackage.ocRHAsFW;
import defpackage.u4mgNn;
import defpackage.xd5R7wH;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class BaseOptionsProto {

    /* renamed from: com.google.mediapipe.tasks.core.proto.BaseOptionsProto$1, reason: invalid class name */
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

    public interface BaseOptionsOrBuilder extends ocRHAsFW {
        AccelerationProto.Acceleration getAcceleration();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        GpuOriginProto.GpuOrigin.Mode getGpuOrigin();

        ExternalFileProto.ExternalFile getModelAsset();

        boolean getUseStreamMode();

        boolean hasAcceleration();

        boolean hasGpuOrigin();

        boolean hasModelAsset();

        boolean hasUseStreamMode();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private BaseOptionsProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class BaseOptions extends V1u4irID implements BaseOptionsOrBuilder {
        public static final int ACCELERATION_FIELD_NUMBER = 3;
        private static final BaseOptions DEFAULT_INSTANCE;
        public static final int GPU_ORIGIN_FIELD_NUMBER = 4;
        public static final int MODEL_ASSET_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER = null;
        public static final int USE_STREAM_MODE_FIELD_NUMBER = 2;
        private AccelerationProto.Acceleration acceleration_;
        private int bitField0_;
        private int gpuOrigin_ = 2;
        private ExternalFileProto.ExternalFile modelAsset_;
        private boolean useStreamMode_;

        static {
            BaseOptions baseOptions = new BaseOptions();
            DEFAULT_INSTANCE = baseOptions;
            V1u4irID.registerDefaultInstance(BaseOptions.class, baseOptions);
        }

        private BaseOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAcceleration() {
            this.acceleration_ = null;
            this.bitField0_ &= -5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGpuOrigin() {
            this.bitField0_ &= -9;
            this.gpuOrigin_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearModelAsset() {
            this.modelAsset_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUseStreamMode() {
            this.bitField0_ &= -3;
            this.useStreamMode_ = false;
        }

        public static BaseOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAcceleration(AccelerationProto.Acceleration acceleration) {
            acceleration.getClass();
            AccelerationProto.Acceleration acceleration2 = this.acceleration_;
            if (acceleration2 == null || acceleration2 == AccelerationProto.Acceleration.getDefaultInstance()) {
                this.acceleration_ = acceleration;
            } else {
                this.acceleration_ = (AccelerationProto.Acceleration) ((AccelerationProto.Acceleration.Builder) AccelerationProto.Acceleration.newBuilder(this.acceleration_).mergeFrom((V1u4irID) acceleration)).buildPartial();
            }
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeModelAsset(ExternalFileProto.ExternalFile externalFile) {
            externalFile.getClass();
            ExternalFileProto.ExternalFile externalFile2 = this.modelAsset_;
            if (externalFile2 == null || externalFile2 == ExternalFileProto.ExternalFile.getDefaultInstance()) {
                this.modelAsset_ = externalFile;
            } else {
                this.modelAsset_ = (ExternalFileProto.ExternalFile) ((ExternalFileProto.ExternalFile.Builder) ExternalFileProto.ExternalFile.newBuilder(this.modelAsset_).mergeFrom((V1u4irID) externalFile)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static BaseOptions parseDelimitedFrom(InputStream inputStream) {
            return (BaseOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BaseOptions parseFrom(ByteBuffer byteBuffer) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAcceleration(AccelerationProto.Acceleration acceleration) {
            acceleration.getClass();
            this.acceleration_ = acceleration;
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGpuOrigin(GpuOriginProto.GpuOrigin.Mode mode) {
            this.gpuOrigin_ = mode.getNumber();
            this.bitField0_ |= 8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModelAsset(ExternalFileProto.ExternalFile externalFile) {
            externalFile.getClass();
            this.modelAsset_ = externalFile;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUseStreamMode(boolean z) {
            this.bitField0_ |= 2;
            this.useStreamMode_ = z;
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003ဉ\u0002\u0004᠌\u0003", new Object[]{"bitField0_", "modelAsset_", "useStreamMode_", "acceleration_", "gpuOrigin_", GpuOriginProto.GpuOrigin.Mode.internalGetVerifier()});
                case 3:
                    return new BaseOptions();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (BaseOptions.class) {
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

        @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
        public AccelerationProto.Acceleration getAcceleration() {
            AccelerationProto.Acceleration acceleration = this.acceleration_;
            return acceleration == null ? AccelerationProto.Acceleration.getDefaultInstance() : acceleration;
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
        public GpuOriginProto.GpuOrigin.Mode getGpuOrigin() {
            GpuOriginProto.GpuOrigin.Mode forNumber = GpuOriginProto.GpuOrigin.Mode.forNumber(this.gpuOrigin_);
            return forNumber == null ? GpuOriginProto.GpuOrigin.Mode.TOP_LEFT : forNumber;
        }

        @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
        public ExternalFileProto.ExternalFile getModelAsset() {
            ExternalFileProto.ExternalFile externalFile = this.modelAsset_;
            return externalFile == null ? ExternalFileProto.ExternalFile.getDefaultInstance() : externalFile;
        }

        @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
        public boolean getUseStreamMode() {
            return this.useStreamMode_;
        }

        @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
        public boolean hasAcceleration() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
        public boolean hasGpuOrigin() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
        public boolean hasModelAsset() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
        public boolean hasUseStreamMode() {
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

        public static final class Builder extends G07r1S implements BaseOptionsOrBuilder {
            private Builder() {
                super(BaseOptions.DEFAULT_INSTANCE);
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

            public Builder clearAcceleration() {
                copyOnWrite();
                ((BaseOptions) this.instance).clearAcceleration();
                return this;
            }

            public Builder clearGpuOrigin() {
                copyOnWrite();
                ((BaseOptions) this.instance).clearGpuOrigin();
                return this;
            }

            public Builder clearModelAsset() {
                copyOnWrite();
                ((BaseOptions) this.instance).clearModelAsset();
                return this;
            }

            public Builder clearUseStreamMode() {
                copyOnWrite();
                ((BaseOptions) this.instance).clearUseStreamMode();
                return this;
            }

            @Override // defpackage.G07r1S
            /* renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo1clone() {
                return super.mo1clone();
            }

            @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
            public AccelerationProto.Acceleration getAcceleration() {
                return ((BaseOptions) this.instance).getAcceleration();
            }

            @Override // defpackage.G07r1S, defpackage.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
            public GpuOriginProto.GpuOrigin.Mode getGpuOrigin() {
                return ((BaseOptions) this.instance).getGpuOrigin();
            }

            @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
            public ExternalFileProto.ExternalFile getModelAsset() {
                return ((BaseOptions) this.instance).getModelAsset();
            }

            @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
            public boolean getUseStreamMode() {
                return ((BaseOptions) this.instance).getUseStreamMode();
            }

            @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
            public boolean hasAcceleration() {
                return ((BaseOptions) this.instance).hasAcceleration();
            }

            @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
            public boolean hasGpuOrigin() {
                return ((BaseOptions) this.instance).hasGpuOrigin();
            }

            @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
            public boolean hasModelAsset() {
                return ((BaseOptions) this.instance).hasModelAsset();
            }

            @Override // com.google.mediapipe.tasks.core.proto.BaseOptionsProto.BaseOptionsOrBuilder
            public boolean hasUseStreamMode() {
                return ((BaseOptions) this.instance).hasUseStreamMode();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            public Builder mergeAcceleration(AccelerationProto.Acceleration acceleration) {
                copyOnWrite();
                ((BaseOptions) this.instance).mergeAcceleration(acceleration);
                return this;
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeModelAsset(ExternalFileProto.ExternalFile externalFile) {
                copyOnWrite();
                ((BaseOptions) this.instance).mergeModelAsset(externalFile);
                return this;
            }

            public Builder setAcceleration(AccelerationProto.Acceleration.Builder builder) {
                copyOnWrite();
                ((BaseOptions) this.instance).setAcceleration((AccelerationProto.Acceleration) builder.build());
                return this;
            }

            public Builder setGpuOrigin(GpuOriginProto.GpuOrigin.Mode mode) {
                copyOnWrite();
                ((BaseOptions) this.instance).setGpuOrigin(mode);
                return this;
            }

            public Builder setModelAsset(ExternalFileProto.ExternalFile.Builder builder) {
                copyOnWrite();
                ((BaseOptions) this.instance).setModelAsset((ExternalFileProto.ExternalFile) builder.build());
                return this;
            }

            public Builder setUseStreamMode(boolean z) {
                copyOnWrite();
                ((BaseOptions) this.instance).setUseStreamMode(z);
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
            public /* bridge */ /* synthetic */ iCCvwEy m178mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m179mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setAcceleration(AccelerationProto.Acceleration acceleration) {
                copyOnWrite();
                ((BaseOptions) this.instance).setAcceleration(acceleration);
                return this;
            }

            public Builder setModelAsset(ExternalFileProto.ExternalFile externalFile) {
                copyOnWrite();
                ((BaseOptions) this.instance).setModelAsset(externalFile);
                return this;
            }
        }

        public static Builder newBuilder(BaseOptions baseOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(baseOptions);
        }

        public static BaseOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (BaseOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static BaseOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static BaseOptions parseFrom(OHcOk oHcOk) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static BaseOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static BaseOptions parseFrom(byte[] bArr) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static BaseOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static BaseOptions parseFrom(InputStream inputStream) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static BaseOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static BaseOptions parseFrom(KZyfnzK kZyfnzK) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static BaseOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (BaseOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
