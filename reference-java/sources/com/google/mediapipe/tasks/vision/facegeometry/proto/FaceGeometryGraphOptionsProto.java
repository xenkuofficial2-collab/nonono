package com.google.mediapipe.tasks.vision.facegeometry.proto;

import com.google.mediapipe.proto.CalculatorOptionsProto;
import com.google.mediapipe.tasks.vision.facegeometry.calculators.proto.FaceGeometryPipelineCalculatorOptionsProto;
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
public final class FaceGeometryGraphOptionsProto {

    /* renamed from: com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryGraphOptionsProto$1, reason: invalid class name */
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

    public interface FaceGeometryGraphOptionsOrBuilder extends ocRHAsFW {
        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions getGeometryPipelineOptions();

        boolean hasGeometryPipelineOptions();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private FaceGeometryGraphOptionsProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
        mKhzAcm.f6rOkeW(FaceGeometryGraphOptions.ext);
    }

    public static final class FaceGeometryGraphOptions extends V1u4irID implements FaceGeometryGraphOptionsOrBuilder {
        private static final FaceGeometryGraphOptions DEFAULT_INSTANCE;
        public static final int EXT_FIELD_NUMBER = 515723506;
        public static final int GEOMETRY_PIPELINE_OPTIONS_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER;
        public static final c6VIEU ext;
        private int bitField0_;
        private FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions geometryPipelineOptions_;

        static {
            FaceGeometryGraphOptions faceGeometryGraphOptions = new FaceGeometryGraphOptions();
            DEFAULT_INSTANCE = faceGeometryGraphOptions;
            V1u4irID.registerDefaultInstance(FaceGeometryGraphOptions.class, faceGeometryGraphOptions);
            ext = V1u4irID.newSingularGeneratedExtension(CalculatorOptionsProto.CalculatorOptions.getDefaultInstance(), getDefaultInstance(), getDefaultInstance(), null, EXT_FIELD_NUMBER, Hbh8MYh.wZgCypW, FaceGeometryGraphOptions.class);
        }

        private FaceGeometryGraphOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearGeometryPipelineOptions() {
            this.geometryPipelineOptions_ = null;
            this.bitField0_ &= -2;
        }

        public static FaceGeometryGraphOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeGeometryPipelineOptions(FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions faceGeometryPipelineCalculatorOptions) {
            faceGeometryPipelineCalculatorOptions.getClass();
            FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions faceGeometryPipelineCalculatorOptions2 = this.geometryPipelineOptions_;
            if (faceGeometryPipelineCalculatorOptions2 == null || faceGeometryPipelineCalculatorOptions2 == FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions.getDefaultInstance()) {
                this.geometryPipelineOptions_ = faceGeometryPipelineCalculatorOptions;
            } else {
                this.geometryPipelineOptions_ = (FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions) ((FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions.Builder) FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions.newBuilder(this.geometryPipelineOptions_).mergeFrom((V1u4irID) faceGeometryPipelineCalculatorOptions)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static FaceGeometryGraphOptions parseDelimitedFrom(InputStream inputStream) {
            return (FaceGeometryGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FaceGeometryGraphOptions parseFrom(ByteBuffer byteBuffer) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGeometryPipelineOptions(FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions faceGeometryPipelineCalculatorOptions) {
            faceGeometryPipelineCalculatorOptions.getClass();
            this.geometryPipelineOptions_ = faceGeometryPipelineCalculatorOptions;
            this.bitField0_ |= 1;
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "geometryPipelineOptions_"});
                case 3:
                    return new FaceGeometryGraphOptions();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (FaceGeometryGraphOptions.class) {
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

        @Override // com.google.protobuf.V1u4irID, defpackage.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryGraphOptionsProto.FaceGeometryGraphOptionsOrBuilder
        public FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions getGeometryPipelineOptions() {
            FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions faceGeometryPipelineCalculatorOptions = this.geometryPipelineOptions_;
            return faceGeometryPipelineCalculatorOptions == null ? FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions.getDefaultInstance() : faceGeometryPipelineCalculatorOptions;
        }

        @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryGraphOptionsProto.FaceGeometryGraphOptionsOrBuilder
        public boolean hasGeometryPipelineOptions() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy newBuilderForType() {
            return newBuilderForType();
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy toBuilder() {
            return toBuilder();
        }

        public static final class Builder extends G07r1S implements FaceGeometryGraphOptionsOrBuilder {
            private Builder() {
                super(FaceGeometryGraphOptions.DEFAULT_INSTANCE);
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

            public Builder clearGeometryPipelineOptions() {
                copyOnWrite();
                ((FaceGeometryGraphOptions) this.instance).clearGeometryPipelineOptions();
                return this;
            }

            @Override // defpackage.G07r1S
            /* renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo1clone() {
                return super.mo1clone();
            }

            @Override // defpackage.G07r1S, defpackage.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryGraphOptionsProto.FaceGeometryGraphOptionsOrBuilder
            public FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions getGeometryPipelineOptions() {
                return ((FaceGeometryGraphOptions) this.instance).getGeometryPipelineOptions();
            }

            @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryGraphOptionsProto.FaceGeometryGraphOptionsOrBuilder
            public boolean hasGeometryPipelineOptions() {
                return ((FaceGeometryGraphOptions) this.instance).hasGeometryPipelineOptions();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeGeometryPipelineOptions(FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions faceGeometryPipelineCalculatorOptions) {
                copyOnWrite();
                ((FaceGeometryGraphOptions) this.instance).mergeGeometryPipelineOptions(faceGeometryPipelineCalculatorOptions);
                return this;
            }

            public Builder setGeometryPipelineOptions(FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions.Builder builder) {
                copyOnWrite();
                ((FaceGeometryGraphOptions) this.instance).setGeometryPipelineOptions((FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions) builder.build());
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
            public /* bridge */ /* synthetic */ iCCvwEy m194mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m195mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setGeometryPipelineOptions(FaceGeometryPipelineCalculatorOptionsProto.FaceGeometryPipelineCalculatorOptions faceGeometryPipelineCalculatorOptions) {
                copyOnWrite();
                ((FaceGeometryGraphOptions) this.instance).setGeometryPipelineOptions(faceGeometryPipelineCalculatorOptions);
                return this;
            }
        }

        public static Builder newBuilder(FaceGeometryGraphOptions faceGeometryGraphOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(faceGeometryGraphOptions);
        }

        public static FaceGeometryGraphOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (FaceGeometryGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static FaceGeometryGraphOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static FaceGeometryGraphOptions parseFrom(OHcOk oHcOk) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static FaceGeometryGraphOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static FaceGeometryGraphOptions parseFrom(byte[] bArr) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FaceGeometryGraphOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static FaceGeometryGraphOptions parseFrom(InputStream inputStream) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FaceGeometryGraphOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static FaceGeometryGraphOptions parseFrom(KZyfnzK kZyfnzK) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static FaceGeometryGraphOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (FaceGeometryGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
