package com.google.mediapipe.tasks.components.processors.proto;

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
public final class EmbedderOptionsProto {

    /* renamed from: com.google.mediapipe.tasks.components.processors.proto.EmbedderOptionsProto$1, reason: invalid class name */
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

    public interface EmbedderOptionsOrBuilder extends ocRHAsFW {
        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        boolean getL2Normalize();

        boolean getQuantize();

        boolean hasL2Normalize();

        boolean hasQuantize();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private EmbedderOptionsProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class EmbedderOptions extends V1u4irID implements EmbedderOptionsOrBuilder {
        private static final EmbedderOptions DEFAULT_INSTANCE;
        public static final int L2_NORMALIZE_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER = null;
        public static final int QUANTIZE_FIELD_NUMBER = 2;
        private int bitField0_;
        private boolean l2Normalize_;
        private boolean quantize_;

        static {
            EmbedderOptions embedderOptions = new EmbedderOptions();
            DEFAULT_INSTANCE = embedderOptions;
            V1u4irID.registerDefaultInstance(EmbedderOptions.class, embedderOptions);
        }

        private EmbedderOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearL2Normalize() {
            this.bitField0_ &= -2;
            this.l2Normalize_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQuantize() {
            this.bitField0_ &= -3;
            this.quantize_ = false;
        }

        public static EmbedderOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static EmbedderOptions parseDelimitedFrom(InputStream inputStream) {
            return (EmbedderOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static EmbedderOptions parseFrom(ByteBuffer byteBuffer) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setL2Normalize(boolean z) {
            this.bitField0_ |= 1;
            this.l2Normalize_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setQuantize(boolean z) {
            this.bitField0_ |= 2;
            this.quantize_ = z;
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"bitField0_", "l2Normalize_", "quantize_"});
                case 3:
                    return new EmbedderOptions();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (EmbedderOptions.class) {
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

        @Override // com.google.mediapipe.tasks.components.processors.proto.EmbedderOptionsProto.EmbedderOptionsOrBuilder
        public boolean getL2Normalize() {
            return this.l2Normalize_;
        }

        @Override // com.google.mediapipe.tasks.components.processors.proto.EmbedderOptionsProto.EmbedderOptionsOrBuilder
        public boolean getQuantize() {
            return this.quantize_;
        }

        @Override // com.google.mediapipe.tasks.components.processors.proto.EmbedderOptionsProto.EmbedderOptionsOrBuilder
        public boolean hasL2Normalize() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.tasks.components.processors.proto.EmbedderOptionsProto.EmbedderOptionsOrBuilder
        public boolean hasQuantize() {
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

        public static final class Builder extends G07r1S implements EmbedderOptionsOrBuilder {
            private Builder() {
                super(EmbedderOptions.DEFAULT_INSTANCE);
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

            public Builder clearL2Normalize() {
                copyOnWrite();
                ((EmbedderOptions) this.instance).clearL2Normalize();
                return this;
            }

            public Builder clearQuantize() {
                copyOnWrite();
                ((EmbedderOptions) this.instance).clearQuantize();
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

            @Override // com.google.mediapipe.tasks.components.processors.proto.EmbedderOptionsProto.EmbedderOptionsOrBuilder
            public boolean getL2Normalize() {
                return ((EmbedderOptions) this.instance).getL2Normalize();
            }

            @Override // com.google.mediapipe.tasks.components.processors.proto.EmbedderOptionsProto.EmbedderOptionsOrBuilder
            public boolean getQuantize() {
                return ((EmbedderOptions) this.instance).getQuantize();
            }

            @Override // com.google.mediapipe.tasks.components.processors.proto.EmbedderOptionsProto.EmbedderOptionsOrBuilder
            public boolean hasL2Normalize() {
                return ((EmbedderOptions) this.instance).hasL2Normalize();
            }

            @Override // com.google.mediapipe.tasks.components.processors.proto.EmbedderOptionsProto.EmbedderOptionsOrBuilder
            public boolean hasQuantize() {
                return ((EmbedderOptions) this.instance).hasQuantize();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setL2Normalize(boolean z) {
                copyOnWrite();
                ((EmbedderOptions) this.instance).setL2Normalize(z);
                return this;
            }

            public Builder setQuantize(boolean z) {
                copyOnWrite();
                ((EmbedderOptions) this.instance).setQuantize(z);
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
            public /* bridge */ /* synthetic */ iCCvwEy m174mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m175mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(EmbedderOptions embedderOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(embedderOptions);
        }

        public static EmbedderOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (EmbedderOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static EmbedderOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static EmbedderOptions parseFrom(OHcOk oHcOk) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static EmbedderOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static EmbedderOptions parseFrom(byte[] bArr) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static EmbedderOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static EmbedderOptions parseFrom(InputStream inputStream) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static EmbedderOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static EmbedderOptions parseFrom(KZyfnzK kZyfnzK) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static EmbedderOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (EmbedderOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
