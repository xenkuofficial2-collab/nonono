package com.google.mediapipe.tasks.audio.audioclassifier.proto;

import com.google.mediapipe.proto.CalculatorOptionsProto;
import com.google.mediapipe.tasks.components.processors.proto.ClassifierOptionsProto;
import com.google.mediapipe.tasks.core.proto.BaseOptionsProto;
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
public final class AudioClassifierGraphOptionsProto {

    /* renamed from: com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto$1, reason: invalid class name */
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

    public interface AudioClassifierGraphOptionsOrBuilder extends ocRHAsFW {
        BaseOptionsProto.BaseOptions getBaseOptions();

        ClassifierOptionsProto.ClassifierOptions getClassifierOptions();

        double getDefaultInputAudioSampleRate();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        boolean hasBaseOptions();

        boolean hasClassifierOptions();

        boolean hasDefaultInputAudioSampleRate();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private AudioClassifierGraphOptionsProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
        mKhzAcm.f6rOkeW(AudioClassifierGraphOptions.ext);
    }

    public static final class AudioClassifierGraphOptions extends V1u4irID implements AudioClassifierGraphOptionsOrBuilder {
        public static final int BASE_OPTIONS_FIELD_NUMBER = 1;
        public static final int CLASSIFIER_OPTIONS_FIELD_NUMBER = 2;
        public static final int DEFAULT_INPUT_AUDIO_SAMPLE_RATE_FIELD_NUMBER = 3;
        private static final AudioClassifierGraphOptions DEFAULT_INSTANCE;
        public static final int EXT_FIELD_NUMBER = 451755788;
        private static volatile JXUfVj PARSER;
        public static final c6VIEU ext;
        private BaseOptionsProto.BaseOptions baseOptions_;
        private int bitField0_;
        private ClassifierOptionsProto.ClassifierOptions classifierOptions_;
        private double defaultInputAudioSampleRate_;

        static {
            AudioClassifierGraphOptions audioClassifierGraphOptions = new AudioClassifierGraphOptions();
            DEFAULT_INSTANCE = audioClassifierGraphOptions;
            V1u4irID.registerDefaultInstance(AudioClassifierGraphOptions.class, audioClassifierGraphOptions);
            ext = V1u4irID.newSingularGeneratedExtension(CalculatorOptionsProto.CalculatorOptions.getDefaultInstance(), getDefaultInstance(), getDefaultInstance(), null, EXT_FIELD_NUMBER, Hbh8MYh.wZgCypW, AudioClassifierGraphOptions.class);
        }

        private AudioClassifierGraphOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearBaseOptions() {
            this.baseOptions_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClassifierOptions() {
            this.classifierOptions_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDefaultInputAudioSampleRate() {
            this.bitField0_ &= -5;
            this.defaultInputAudioSampleRate_ = 0.0d;
        }

        public static AudioClassifierGraphOptions getDefaultInstance() {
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
        public void mergeClassifierOptions(ClassifierOptionsProto.ClassifierOptions classifierOptions) {
            classifierOptions.getClass();
            ClassifierOptionsProto.ClassifierOptions classifierOptions2 = this.classifierOptions_;
            if (classifierOptions2 == null || classifierOptions2 == ClassifierOptionsProto.ClassifierOptions.getDefaultInstance()) {
                this.classifierOptions_ = classifierOptions;
            } else {
                this.classifierOptions_ = (ClassifierOptionsProto.ClassifierOptions) ((ClassifierOptionsProto.ClassifierOptions.Builder) ClassifierOptionsProto.ClassifierOptions.newBuilder(this.classifierOptions_).mergeFrom((V1u4irID) classifierOptions)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static AudioClassifierGraphOptions parseDelimitedFrom(InputStream inputStream) {
            return (AudioClassifierGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AudioClassifierGraphOptions parseFrom(ByteBuffer byteBuffer) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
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
        public void setClassifierOptions(ClassifierOptionsProto.ClassifierOptions classifierOptions) {
            classifierOptions.getClass();
            this.classifierOptions_ = classifierOptions;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDefaultInputAudioSampleRate(double d) {
            this.bitField0_ |= 4;
            this.defaultInputAudioSampleRate_ = d;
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003က\u0002", new Object[]{"bitField0_", "baseOptions_", "classifierOptions_", "defaultInputAudioSampleRate_"});
                case 3:
                    return new AudioClassifierGraphOptions();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (AudioClassifierGraphOptions.class) {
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

        @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
        public BaseOptionsProto.BaseOptions getBaseOptions() {
            BaseOptionsProto.BaseOptions baseOptions = this.baseOptions_;
            return baseOptions == null ? BaseOptionsProto.BaseOptions.getDefaultInstance() : baseOptions;
        }

        @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
        public ClassifierOptionsProto.ClassifierOptions getClassifierOptions() {
            ClassifierOptionsProto.ClassifierOptions classifierOptions = this.classifierOptions_;
            return classifierOptions == null ? ClassifierOptionsProto.ClassifierOptions.getDefaultInstance() : classifierOptions;
        }

        @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
        public double getDefaultInputAudioSampleRate() {
            return this.defaultInputAudioSampleRate_;
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
        public boolean hasBaseOptions() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
        public boolean hasClassifierOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
        public boolean hasDefaultInputAudioSampleRate() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy newBuilderForType() {
            return newBuilderForType();
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.fYtANAXOh
        public /* bridge */ /* synthetic */ iCCvwEy toBuilder() {
            return toBuilder();
        }

        public static final class Builder extends G07r1S implements AudioClassifierGraphOptionsOrBuilder {
            private Builder() {
                super(AudioClassifierGraphOptions.DEFAULT_INSTANCE);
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
                ((AudioClassifierGraphOptions) this.instance).clearBaseOptions();
                return this;
            }

            public Builder clearClassifierOptions() {
                copyOnWrite();
                ((AudioClassifierGraphOptions) this.instance).clearClassifierOptions();
                return this;
            }

            public Builder clearDefaultInputAudioSampleRate() {
                copyOnWrite();
                ((AudioClassifierGraphOptions) this.instance).clearDefaultInputAudioSampleRate();
                return this;
            }

            @Override // defpackage.G07r1S
            /* renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo1clone() {
                return super.mo1clone();
            }

            @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
            public BaseOptionsProto.BaseOptions getBaseOptions() {
                return ((AudioClassifierGraphOptions) this.instance).getBaseOptions();
            }

            @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
            public ClassifierOptionsProto.ClassifierOptions getClassifierOptions() {
                return ((AudioClassifierGraphOptions) this.instance).getClassifierOptions();
            }

            @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
            public double getDefaultInputAudioSampleRate() {
                return ((AudioClassifierGraphOptions) this.instance).getDefaultInputAudioSampleRate();
            }

            @Override // defpackage.G07r1S, defpackage.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
            public boolean hasBaseOptions() {
                return ((AudioClassifierGraphOptions) this.instance).hasBaseOptions();
            }

            @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
            public boolean hasClassifierOptions() {
                return ((AudioClassifierGraphOptions) this.instance).hasClassifierOptions();
            }

            @Override // com.google.mediapipe.tasks.audio.audioclassifier.proto.AudioClassifierGraphOptionsProto.AudioClassifierGraphOptionsOrBuilder
            public boolean hasDefaultInputAudioSampleRate() {
                return ((AudioClassifierGraphOptions) this.instance).hasDefaultInputAudioSampleRate();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            public Builder mergeBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
                copyOnWrite();
                ((AudioClassifierGraphOptions) this.instance).mergeBaseOptions(baseOptions);
                return this;
            }

            public Builder mergeClassifierOptions(ClassifierOptionsProto.ClassifierOptions classifierOptions) {
                copyOnWrite();
                ((AudioClassifierGraphOptions) this.instance).mergeClassifierOptions(classifierOptions);
                return this;
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setBaseOptions(BaseOptionsProto.BaseOptions.Builder builder) {
                copyOnWrite();
                ((AudioClassifierGraphOptions) this.instance).setBaseOptions((BaseOptionsProto.BaseOptions) builder.build());
                return this;
            }

            public Builder setClassifierOptions(ClassifierOptionsProto.ClassifierOptions.Builder builder) {
                copyOnWrite();
                ((AudioClassifierGraphOptions) this.instance).setClassifierOptions((ClassifierOptionsProto.ClassifierOptions) builder.build());
                return this;
            }

            public Builder setDefaultInputAudioSampleRate(double d) {
                copyOnWrite();
                ((AudioClassifierGraphOptions) this.instance).setDefaultInputAudioSampleRate(d);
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
            public /* bridge */ /* synthetic */ iCCvwEy m154mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m155mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setBaseOptions(BaseOptionsProto.BaseOptions baseOptions) {
                copyOnWrite();
                ((AudioClassifierGraphOptions) this.instance).setBaseOptions(baseOptions);
                return this;
            }

            public Builder setClassifierOptions(ClassifierOptionsProto.ClassifierOptions classifierOptions) {
                copyOnWrite();
                ((AudioClassifierGraphOptions) this.instance).setClassifierOptions(classifierOptions);
                return this;
            }
        }

        public static Builder newBuilder(AudioClassifierGraphOptions audioClassifierGraphOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(audioClassifierGraphOptions);
        }

        public static AudioClassifierGraphOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (AudioClassifierGraphOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static AudioClassifierGraphOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static AudioClassifierGraphOptions parseFrom(OHcOk oHcOk) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static AudioClassifierGraphOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static AudioClassifierGraphOptions parseFrom(byte[] bArr) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static AudioClassifierGraphOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static AudioClassifierGraphOptions parseFrom(InputStream inputStream) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static AudioClassifierGraphOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static AudioClassifierGraphOptions parseFrom(KZyfnzK kZyfnzK) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static AudioClassifierGraphOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (AudioClassifierGraphOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
