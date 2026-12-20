package com.google.mediapipe.proto;

import com.google.mediapipe.proto.MediaPipeOptionsProto;
import com.google.protobuf.V1u4irID;
import defpackage.G07r1S;
import defpackage.JXUfVj;
import defpackage.K6SP5uRv;
import defpackage.KZyfnzK;
import defpackage.MKhzAcm;
import defpackage.OHcOk;
import defpackage.Pya3MTG;
import defpackage.bJD8g;
import defpackage.fYtANAXOh;
import defpackage.iCCvwEy;
import defpackage.mm4JTE;
import defpackage.ocRHAsFW;
import defpackage.u4mgNn;
import defpackage.xd5R7wH;
import defpackage.ySi0j;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class StreamHandlerProto {

    /* renamed from: com.google.mediapipe.proto.StreamHandlerProto$1, reason: invalid class name */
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

    public interface InputStreamHandlerConfigOrBuilder extends ocRHAsFW {
        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        String getInputStreamHandler();

        OHcOk getInputStreamHandlerBytes();

        MediaPipeOptionsProto.MediaPipeOptions getOptions();

        boolean hasInputStreamHandler();

        boolean hasOptions();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface OutputStreamHandlerConfigOrBuilder extends ocRHAsFW {
        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        String getInputSidePacket(int i);

        OHcOk getInputSidePacketBytes(int i);

        int getInputSidePacketCount();

        List<String> getInputSidePacketList();

        MediaPipeOptionsProto.MediaPipeOptions getOptions();

        String getOutputStreamHandler();

        OHcOk getOutputStreamHandlerBytes();

        boolean hasOptions();

        boolean hasOutputStreamHandler();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private StreamHandlerProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class InputStreamHandlerConfig extends V1u4irID implements InputStreamHandlerConfigOrBuilder {
        private static final InputStreamHandlerConfig DEFAULT_INSTANCE;
        public static final int INPUT_STREAM_HANDLER_FIELD_NUMBER = 1;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile JXUfVj PARSER;
        private int bitField0_;
        private MediaPipeOptionsProto.MediaPipeOptions options_;
        private byte memoizedIsInitialized = 2;
        private String inputStreamHandler_ = "DefaultInputStreamHandler";

        static {
            InputStreamHandlerConfig inputStreamHandlerConfig = new InputStreamHandlerConfig();
            DEFAULT_INSTANCE = inputStreamHandlerConfig;
            V1u4irID.registerDefaultInstance(InputStreamHandlerConfig.class, inputStreamHandlerConfig);
        }

        private InputStreamHandlerConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInputStreamHandler() {
            this.bitField0_ &= -2;
            this.inputStreamHandler_ = getDefaultInstance().getInputStreamHandler();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        public static InputStreamHandlerConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOptions(MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions) {
            mediaPipeOptions.getClass();
            MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions2 = this.options_;
            if (mediaPipeOptions2 == null || mediaPipeOptions2 == MediaPipeOptionsProto.MediaPipeOptions.getDefaultInstance()) {
                this.options_ = mediaPipeOptions;
            } else {
                this.options_ = (MediaPipeOptionsProto.MediaPipeOptions) ((MediaPipeOptionsProto.MediaPipeOptions.Builder) MediaPipeOptionsProto.MediaPipeOptions.newBuilder(this.options_).mergeFrom((V1u4irID) mediaPipeOptions)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static InputStreamHandlerConfig parseDelimitedFrom(InputStream inputStream) {
            return (InputStreamHandlerConfig) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static InputStreamHandlerConfig parseFrom(ByteBuffer byteBuffer) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInputStreamHandler(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.inputStreamHandler_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInputStreamHandlerBytes(OHcOk oHcOk) {
            this.inputStreamHandler_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions) {
            mediaPipeOptions.getClass();
            this.options_ = mediaPipeOptions;
            this.bitField0_ |= 2;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj jXUfVj;
            AnonymousClass1 anonymousClass1 = null;
            switch (mm4jte.ordinal()) {
                case 0:
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 1:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0003ᐉ\u0001", new Object[]{"bitField0_", "inputStreamHandler_", "options_"});
                case 3:
                    return new InputStreamHandlerConfig();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (InputStreamHandlerConfig.class) {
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

        @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
        public String getInputStreamHandler() {
            return this.inputStreamHandler_;
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
        public OHcOk getInputStreamHandlerBytes() {
            return OHcOk.ETXmI(this.inputStreamHandler_);
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
        public MediaPipeOptionsProto.MediaPipeOptions getOptions() {
            MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions = this.options_;
            return mediaPipeOptions == null ? MediaPipeOptionsProto.MediaPipeOptions.getDefaultInstance() : mediaPipeOptions;
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
        public boolean hasInputStreamHandler() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
        public boolean hasOptions() {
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

        public static final class Builder extends G07r1S implements InputStreamHandlerConfigOrBuilder {
            private Builder() {
                super(InputStreamHandlerConfig.DEFAULT_INSTANCE);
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

            public Builder clearInputStreamHandler() {
                copyOnWrite();
                ((InputStreamHandlerConfig) this.instance).clearInputStreamHandler();
                return this;
            }

            public Builder clearOptions() {
                copyOnWrite();
                ((InputStreamHandlerConfig) this.instance).clearOptions();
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

            @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
            public String getInputStreamHandler() {
                return ((InputStreamHandlerConfig) this.instance).getInputStreamHandler();
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
            public OHcOk getInputStreamHandlerBytes() {
                return ((InputStreamHandlerConfig) this.instance).getInputStreamHandlerBytes();
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
            public MediaPipeOptionsProto.MediaPipeOptions getOptions() {
                return ((InputStreamHandlerConfig) this.instance).getOptions();
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
            public boolean hasInputStreamHandler() {
                return ((InputStreamHandlerConfig) this.instance).hasInputStreamHandler();
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.InputStreamHandlerConfigOrBuilder
            public boolean hasOptions() {
                return ((InputStreamHandlerConfig) this.instance).hasOptions();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeOptions(MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions) {
                copyOnWrite();
                ((InputStreamHandlerConfig) this.instance).mergeOptions(mediaPipeOptions);
                return this;
            }

            public Builder setInputStreamHandler(String str) {
                copyOnWrite();
                ((InputStreamHandlerConfig) this.instance).setInputStreamHandler(str);
                return this;
            }

            public Builder setInputStreamHandlerBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((InputStreamHandlerConfig) this.instance).setInputStreamHandlerBytes(oHcOk);
                return this;
            }

            public Builder setOptions(MediaPipeOptionsProto.MediaPipeOptions.Builder builder) {
                copyOnWrite();
                ((InputStreamHandlerConfig) this.instance).setOptions((MediaPipeOptionsProto.MediaPipeOptions) builder.build());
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
            public /* bridge */ /* synthetic */ iCCvwEy m146mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m147mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setOptions(MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions) {
                copyOnWrite();
                ((InputStreamHandlerConfig) this.instance).setOptions(mediaPipeOptions);
                return this;
            }
        }

        public static Builder newBuilder(InputStreamHandlerConfig inputStreamHandlerConfig) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(inputStreamHandlerConfig);
        }

        public static InputStreamHandlerConfig parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (InputStreamHandlerConfig) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static InputStreamHandlerConfig parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static InputStreamHandlerConfig parseFrom(OHcOk oHcOk) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static InputStreamHandlerConfig parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static InputStreamHandlerConfig parseFrom(byte[] bArr) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static InputStreamHandlerConfig parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static InputStreamHandlerConfig parseFrom(InputStream inputStream) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static InputStreamHandlerConfig parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static InputStreamHandlerConfig parseFrom(KZyfnzK kZyfnzK) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static InputStreamHandlerConfig parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (InputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class OutputStreamHandlerConfig extends V1u4irID implements OutputStreamHandlerConfigOrBuilder {
        private static final OutputStreamHandlerConfig DEFAULT_INSTANCE;
        public static final int INPUT_SIDE_PACKET_FIELD_NUMBER = 2;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        public static final int OUTPUT_STREAM_HANDLER_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER;
        private int bitField0_;
        private MediaPipeOptionsProto.MediaPipeOptions options_;
        private byte memoizedIsInitialized = 2;
        private String outputStreamHandler_ = "InOrderOutputStreamHandler";
        private ySi0j inputSidePacket_ = V1u4irID.emptyProtobufList();

        static {
            OutputStreamHandlerConfig outputStreamHandlerConfig = new OutputStreamHandlerConfig();
            DEFAULT_INSTANCE = outputStreamHandlerConfig;
            V1u4irID.registerDefaultInstance(OutputStreamHandlerConfig.class, outputStreamHandlerConfig);
        }

        private OutputStreamHandlerConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllInputSidePacket(Iterable<String> iterable) {
            ensureInputSidePacketIsMutable();
            K6SP5uRv.addAll(iterable, this.inputSidePacket_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addInputSidePacket(String str) {
            str.getClass();
            ensureInputSidePacketIsMutable();
            this.inputSidePacket_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addInputSidePacketBytes(OHcOk oHcOk) {
            ensureInputSidePacketIsMutable();
            this.inputSidePacket_.add(oHcOk.rGxYDgGQl());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInputSidePacket() {
            this.inputSidePacket_ = V1u4irID.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.options_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOutputStreamHandler() {
            this.bitField0_ &= -2;
            this.outputStreamHandler_ = getDefaultInstance().getOutputStreamHandler();
        }

        private void ensureInputSidePacketIsMutable() {
            ySi0j ysi0j = this.inputSidePacket_;
            if (((bJD8g) ysi0j).ADIKda) {
                return;
            }
            this.inputSidePacket_ = V1u4irID.mutableCopy(ysi0j);
        }

        public static OutputStreamHandlerConfig getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeOptions(MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions) {
            mediaPipeOptions.getClass();
            MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions2 = this.options_;
            if (mediaPipeOptions2 == null || mediaPipeOptions2 == MediaPipeOptionsProto.MediaPipeOptions.getDefaultInstance()) {
                this.options_ = mediaPipeOptions;
            } else {
                this.options_ = (MediaPipeOptionsProto.MediaPipeOptions) ((MediaPipeOptionsProto.MediaPipeOptions.Builder) MediaPipeOptionsProto.MediaPipeOptions.newBuilder(this.options_).mergeFrom((V1u4irID) mediaPipeOptions)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static OutputStreamHandlerConfig parseDelimitedFrom(InputStream inputStream) {
            return (OutputStreamHandlerConfig) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OutputStreamHandlerConfig parseFrom(ByteBuffer byteBuffer) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInputSidePacket(int i, String str) {
            str.getClass();
            ensureInputSidePacketIsMutable();
            this.inputSidePacket_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOptions(MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions) {
            mediaPipeOptions.getClass();
            this.options_ = mediaPipeOptions;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutputStreamHandler(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.outputStreamHandler_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOutputStreamHandlerBytes(OHcOk oHcOk) {
            this.outputStreamHandler_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.V1u4irID
        public final Object dynamicMethod(mm4JTE mm4jte, Object obj, Object obj2) {
            JXUfVj jXUfVj;
            AnonymousClass1 anonymousClass1 = null;
            switch (mm4jte.ordinal()) {
                case 0:
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 1:
                    this.memoizedIsInitialized = (byte) (obj == null ? 0 : 1);
                    return null;
                case 2:
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001ဈ\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"bitField0_", "outputStreamHandler_", "inputSidePacket_", "options_"});
                case 3:
                    return new OutputStreamHandlerConfig();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (OutputStreamHandlerConfig.class) {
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

        @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
        public String getInputSidePacket(int i) {
            return (String) this.inputSidePacket_.get(i);
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
        public OHcOk getInputSidePacketBytes(int i) {
            return OHcOk.ETXmI((String) this.inputSidePacket_.get(i));
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
        public int getInputSidePacketCount() {
            return this.inputSidePacket_.size();
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
        public List<String> getInputSidePacketList() {
            return this.inputSidePacket_;
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
        public MediaPipeOptionsProto.MediaPipeOptions getOptions() {
            MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions = this.options_;
            return mediaPipeOptions == null ? MediaPipeOptionsProto.MediaPipeOptions.getDefaultInstance() : mediaPipeOptions;
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
        public String getOutputStreamHandler() {
            return this.outputStreamHandler_;
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
        public OHcOk getOutputStreamHandlerBytes() {
            return OHcOk.ETXmI(this.outputStreamHandler_);
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
        public boolean hasOutputStreamHandler() {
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

        public static final class Builder extends G07r1S implements OutputStreamHandlerConfigOrBuilder {
            private Builder() {
                super(OutputStreamHandlerConfig.DEFAULT_INSTANCE);
            }

            public Builder addAllInputSidePacket(Iterable<String> iterable) {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).addAllInputSidePacket(iterable);
                return this;
            }

            public Builder addInputSidePacket(String str) {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).addInputSidePacket(str);
                return this;
            }

            public Builder addInputSidePacketBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).addInputSidePacketBytes(oHcOk);
                return this;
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

            public Builder clearInputSidePacket() {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).clearInputSidePacket();
                return this;
            }

            public Builder clearOptions() {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).clearOptions();
                return this;
            }

            public Builder clearOutputStreamHandler() {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).clearOutputStreamHandler();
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

            @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
            public String getInputSidePacket(int i) {
                return ((OutputStreamHandlerConfig) this.instance).getInputSidePacket(i);
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
            public OHcOk getInputSidePacketBytes(int i) {
                return ((OutputStreamHandlerConfig) this.instance).getInputSidePacketBytes(i);
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
            public int getInputSidePacketCount() {
                return ((OutputStreamHandlerConfig) this.instance).getInputSidePacketCount();
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
            public List<String> getInputSidePacketList() {
                return Collections.unmodifiableList(((OutputStreamHandlerConfig) this.instance).getInputSidePacketList());
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
            public MediaPipeOptionsProto.MediaPipeOptions getOptions() {
                return ((OutputStreamHandlerConfig) this.instance).getOptions();
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
            public String getOutputStreamHandler() {
                return ((OutputStreamHandlerConfig) this.instance).getOutputStreamHandler();
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
            public OHcOk getOutputStreamHandlerBytes() {
                return ((OutputStreamHandlerConfig) this.instance).getOutputStreamHandlerBytes();
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
            public boolean hasOptions() {
                return ((OutputStreamHandlerConfig) this.instance).hasOptions();
            }

            @Override // com.google.mediapipe.proto.StreamHandlerProto.OutputStreamHandlerConfigOrBuilder
            public boolean hasOutputStreamHandler() {
                return ((OutputStreamHandlerConfig) this.instance).hasOutputStreamHandler();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeOptions(MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions) {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).mergeOptions(mediaPipeOptions);
                return this;
            }

            public Builder setInputSidePacket(int i, String str) {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).setInputSidePacket(i, str);
                return this;
            }

            public Builder setOptions(MediaPipeOptionsProto.MediaPipeOptions.Builder builder) {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).setOptions((MediaPipeOptionsProto.MediaPipeOptions) builder.build());
                return this;
            }

            public Builder setOutputStreamHandler(String str) {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).setOutputStreamHandler(str);
                return this;
            }

            public Builder setOutputStreamHandlerBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).setOutputStreamHandlerBytes(oHcOk);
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
            public /* bridge */ /* synthetic */ iCCvwEy m148mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m149mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setOptions(MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions) {
                copyOnWrite();
                ((OutputStreamHandlerConfig) this.instance).setOptions(mediaPipeOptions);
                return this;
            }
        }

        public static Builder newBuilder(OutputStreamHandlerConfig outputStreamHandlerConfig) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(outputStreamHandlerConfig);
        }

        public static OutputStreamHandlerConfig parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (OutputStreamHandlerConfig) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static OutputStreamHandlerConfig parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static OutputStreamHandlerConfig parseFrom(OHcOk oHcOk) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static OutputStreamHandlerConfig parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static OutputStreamHandlerConfig parseFrom(byte[] bArr) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OutputStreamHandlerConfig parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static OutputStreamHandlerConfig parseFrom(InputStream inputStream) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OutputStreamHandlerConfig parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static OutputStreamHandlerConfig parseFrom(KZyfnzK kZyfnzK) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static OutputStreamHandlerConfig parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (OutputStreamHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
