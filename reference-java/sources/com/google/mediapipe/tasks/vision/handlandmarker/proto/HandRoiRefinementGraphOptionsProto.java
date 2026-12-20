package com.google.mediapipe.tasks.vision.handlandmarker.proto;

import com.google.mediapipe.tasks.core.proto.BaseOptionsProto;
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
public final class HandRoiRefinementGraphOptionsProto {

    /* renamed from: com.google.mediapipe.tasks.vision.handlandmarker.proto.HandRoiRefinementGraphOptionsProto$1, reason: invalid class name */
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

    public interface HandRoiRefinementGraphOptionsOrBuilder extends ocRHAsFW {
        BaseOptionsProto.BaseOptions getBaseOptions();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        boolean hasBaseOptions();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private HandRoiRefinementGraphOptionsProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class HandRoiRefinementGraphOptions extends V1u4irID implements HandRoiRefinementGraphOptionsOrBuilder {
        public static final int BASE_OPTIONS_FIELD_NUMBER = 1;
        private static final HandRoiRefinementGraphOptions DEFAULT_INSTANCE;
        private static volatile JXUfVj PARSER;
        private BaseOptionsProto.BaseOptions baseOptions_;
        private int bitField0_;

        static {
            HandRoiRefinementGraphOptions handRoiRefinementGraphOptions = new HandRoiRefinementGraphOptions();
            DEFAULT_INSTANCE = handRoiRefinementGraphOptions;
            V1u4irID.registerDefaultInstance(HandRoiRefinementGraphOptions.class, handRoiRefinementGraphOptions);
        }

        private HandRoiRefinementGraphOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBaseOptions() {
            this.baseOptions_ = null;
            this.bitField0_ &= -2;
        }

        public static HandRoiRefinementGraphOptions getDefaultInstance() {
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

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static HandRoiRefinementGraphOptions parseDelimitedFrom(InputStream inputStream) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HandRoiRefinementGraphOptions parseFrom(ByteBuffer byteBuffer) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "baseOptions_"});
                case 3:
                    return new HandRoiRefinementGraphOptions();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (HandRoiRefinementGraphOptions.class) {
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

        @Override // com.google.mediapipe.tasks.vision.handlandmarker.proto.HandRoiRefinementGraphOptionsProto.HandRoiRefinementGraphOptionsOrBuilder
        public BaseOptionsProto.BaseOptions getBaseOptions() {
            BaseOptionsProto.BaseOptions baseOptions = this.baseOptions_;
            return baseOptions == null ? BaseOptionsProto.BaseOptions.getDefaultInstance() : baseOptions;
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.tasks.vision.handlandmarker.proto.HandRoiRefinementGraphOptionsProto.HandRoiRefinementGraphOptionsOrBuilder
        public boolean hasBaseOptions() {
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

        public static final class Builder extends G07r1S implements HandRoiRefinementGraphOptionsOrBuilder {
            private Builder() {
                super(HandRoiRefinementGraphOptions.DEFAULT_INSTANCE);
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
                ((HandRoiRefinementGraphOptions) this.instance).clearBaseOptions();
                return this;
            }

            @Override // defpackage.G07r1S
            /* renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo1clone() {
                return super.mo1clone();
            }

            @Override // com.google.mediapipe.tasks.vision.handlandmarker.proto.HandRoiRefinementGraphOptionsProto.HandRoiRefinementGraphOptionsOrBuilder
            public BaseOptionsProto.BaseOptions getBaseOptions() {
                return ((HandRoiRefinementGraphOptions) this.instance).getBaseOptions();
            }

            @Override // defpackage.G07r1S, defpackage.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.tasks.vision.handlandmarker.proto.HandRoiRefinementGraphOptionsProto.HandRoiRefinementGraphOptionsOrBuilder
            public boolean hasBaseOptions() {
                return ((HandRoiRefinementGraphOptions) this.instance).hasBaseOptions();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            public Builder mergeBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
                copyOnWrite();
                ((HandRoiRefinementGraphOptions) this.instance).mergeBaseOptions(baseOptions);
                return this;
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setBaseOptions(BaseOptionsProto.BaseOptions.Builder builder) {
                copyOnWrite();
                ((HandRoiRefinementGraphOptions) this.instance).setBaseOptions((BaseOptionsProto.BaseOptions) builder.build());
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
            public /* bridge */ /* synthetic */ iCCvwEy m220mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m221mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
                copyOnWrite();
                ((HandRoiRefinementGraphOptions) this.instance).setBaseOptions(baseOptions);
                return this;
            }
        }

        public static Builder newBuilder(HandRoiRefinementGraphOptions handRoiRefinementGraphOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(handRoiRefinementGraphOptions);
        }

        public static HandRoiRefinementGraphOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static HandRoiRefinementGraphOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static HandRoiRefinementGraphOptions parseFrom(OHcOk oHcOk) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static HandRoiRefinementGraphOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static HandRoiRefinementGraphOptions parseFrom(byte[] bArr) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HandRoiRefinementGraphOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static HandRoiRefinementGraphOptions parseFrom(InputStream inputStream) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HandRoiRefinementGraphOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static HandRoiRefinementGraphOptions parseFrom(KZyfnzK kZyfnzK) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static HandRoiRefinementGraphOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (HandRoiRefinementGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
