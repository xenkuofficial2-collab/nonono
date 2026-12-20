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
public final class StatusHandlerProto {

    /* renamed from: com.google.mediapipe.proto.StatusHandlerProto$1, reason: invalid class name */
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

    public interface StatusHandlerConfigOrBuilder extends ocRHAsFW {
        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        String getExternalInput(int i);

        OHcOk getExternalInputBytes(int i);

        int getExternalInputCount();

        List<String> getExternalInputList();

        String getInputSidePacket(int i);

        OHcOk getInputSidePacketBytes(int i);

        int getInputSidePacketCount();

        List<String> getInputSidePacketList();

        MediaPipeOptionsProto.MediaPipeOptions getOptions();

        String getStatusHandler();

        OHcOk getStatusHandlerBytes();

        boolean hasOptions();

        boolean hasStatusHandler();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private StatusHandlerProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class StatusHandlerConfig extends V1u4irID implements StatusHandlerConfigOrBuilder {
        private static final StatusHandlerConfig DEFAULT_INSTANCE;
        public static final int EXTERNAL_INPUT_FIELD_NUMBER = 1002;
        public static final int INPUT_SIDE_PACKET_FIELD_NUMBER = 2;
        public static final int OPTIONS_FIELD_NUMBER = 3;
        private static volatile JXUfVj PARSER = null;
        public static final int STATUS_HANDLER_FIELD_NUMBER = 1;
        private int bitField0_;
        private MediaPipeOptionsProto.MediaPipeOptions options_;
        private byte memoizedIsInitialized = 2;
        private String statusHandler_ = "";
        private ySi0j inputSidePacket_ = V1u4irID.emptyProtobufList();
        private ySi0j externalInput_ = V1u4irID.emptyProtobufList();

        static {
            StatusHandlerConfig statusHandlerConfig = new StatusHandlerConfig();
            DEFAULT_INSTANCE = statusHandlerConfig;
            V1u4irID.registerDefaultInstance(StatusHandlerConfig.class, statusHandlerConfig);
        }

        private StatusHandlerConfig() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllExternalInput(Iterable<String> iterable) {
            ensureExternalInputIsMutable();
            K6SP5uRv.addAll(iterable, this.externalInput_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllInputSidePacket(Iterable<String> iterable) {
            ensureInputSidePacketIsMutable();
            K6SP5uRv.addAll(iterable, this.inputSidePacket_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExternalInput(String str) {
            str.getClass();
            ensureExternalInputIsMutable();
            this.externalInput_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addExternalInputBytes(OHcOk oHcOk) {
            ensureExternalInputIsMutable();
            this.externalInput_.add(oHcOk.rGxYDgGQl());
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
        public void clearExternalInput() {
            this.externalInput_ = V1u4irID.emptyProtobufList();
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
        public void clearStatusHandler() {
            this.bitField0_ &= -2;
            this.statusHandler_ = getDefaultInstance().getStatusHandler();
        }

        private void ensureExternalInputIsMutable() {
            ySi0j ysi0j = this.externalInput_;
            if (((bJD8g) ysi0j).ADIKda) {
                return;
            }
            this.externalInput_ = V1u4irID.mutableCopy(ysi0j);
        }

        private void ensureInputSidePacketIsMutable() {
            ySi0j ysi0j = this.inputSidePacket_;
            if (((bJD8g) ysi0j).ADIKda) {
                return;
            }
            this.inputSidePacket_ = V1u4irID.mutableCopy(ysi0j);
        }

        public static StatusHandlerConfig getDefaultInstance() {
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

        public static StatusHandlerConfig parseDelimitedFrom(InputStream inputStream) {
            return (StatusHandlerConfig) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StatusHandlerConfig parseFrom(ByteBuffer byteBuffer) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExternalInput(int i, String str) {
            str.getClass();
            ensureExternalInputIsMutable();
            this.externalInput_.set(i, str);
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
        public void setStatusHandler(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.statusHandler_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatusHandlerBytes(OHcOk oHcOk) {
            this.statusHandler_ = oHcOk.rGxYDgGQl();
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001Ϫ\u0004\u0000\u0002\u0001\u0001ဈ\u0000\u0002\u001a\u0003ᐉ\u0001Ϫ\u001a", new Object[]{"bitField0_", "statusHandler_", "inputSidePacket_", "options_", "externalInput_"});
                case 3:
                    return new StatusHandlerConfig();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (StatusHandlerConfig.class) {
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

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public String getExternalInput(int i) {
            return (String) this.externalInput_.get(i);
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public OHcOk getExternalInputBytes(int i) {
            return OHcOk.ETXmI((String) this.externalInput_.get(i));
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public int getExternalInputCount() {
            return this.externalInput_.size();
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public List<String> getExternalInputList() {
            return this.externalInput_;
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public String getInputSidePacket(int i) {
            return (String) this.inputSidePacket_.get(i);
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public OHcOk getInputSidePacketBytes(int i) {
            return OHcOk.ETXmI((String) this.inputSidePacket_.get(i));
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public int getInputSidePacketCount() {
            return this.inputSidePacket_.size();
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public List<String> getInputSidePacketList() {
            return this.inputSidePacket_;
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public MediaPipeOptionsProto.MediaPipeOptions getOptions() {
            MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions = this.options_;
            return mediaPipeOptions == null ? MediaPipeOptionsProto.MediaPipeOptions.getDefaultInstance() : mediaPipeOptions;
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public String getStatusHandler() {
            return this.statusHandler_;
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public OHcOk getStatusHandlerBytes() {
            return OHcOk.ETXmI(this.statusHandler_);
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public boolean hasOptions() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
        public boolean hasStatusHandler() {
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

        public static final class Builder extends G07r1S implements StatusHandlerConfigOrBuilder {
            private Builder() {
                super(StatusHandlerConfig.DEFAULT_INSTANCE);
            }

            public Builder addAllExternalInput(Iterable<String> iterable) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).addAllExternalInput(iterable);
                return this;
            }

            public Builder addAllInputSidePacket(Iterable<String> iterable) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).addAllInputSidePacket(iterable);
                return this;
            }

            public Builder addExternalInput(String str) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).addExternalInput(str);
                return this;
            }

            public Builder addExternalInputBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).addExternalInputBytes(oHcOk);
                return this;
            }

            public Builder addInputSidePacket(String str) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).addInputSidePacket(str);
                return this;
            }

            public Builder addInputSidePacketBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).addInputSidePacketBytes(oHcOk);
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

            public Builder clearExternalInput() {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).clearExternalInput();
                return this;
            }

            public Builder clearInputSidePacket() {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).clearInputSidePacket();
                return this;
            }

            public Builder clearOptions() {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).clearOptions();
                return this;
            }

            public Builder clearStatusHandler() {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).clearStatusHandler();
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

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public String getExternalInput(int i) {
                return ((StatusHandlerConfig) this.instance).getExternalInput(i);
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public OHcOk getExternalInputBytes(int i) {
                return ((StatusHandlerConfig) this.instance).getExternalInputBytes(i);
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public int getExternalInputCount() {
                return ((StatusHandlerConfig) this.instance).getExternalInputCount();
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public List<String> getExternalInputList() {
                return Collections.unmodifiableList(((StatusHandlerConfig) this.instance).getExternalInputList());
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public String getInputSidePacket(int i) {
                return ((StatusHandlerConfig) this.instance).getInputSidePacket(i);
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public OHcOk getInputSidePacketBytes(int i) {
                return ((StatusHandlerConfig) this.instance).getInputSidePacketBytes(i);
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public int getInputSidePacketCount() {
                return ((StatusHandlerConfig) this.instance).getInputSidePacketCount();
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public List<String> getInputSidePacketList() {
                return Collections.unmodifiableList(((StatusHandlerConfig) this.instance).getInputSidePacketList());
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public MediaPipeOptionsProto.MediaPipeOptions getOptions() {
                return ((StatusHandlerConfig) this.instance).getOptions();
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public String getStatusHandler() {
                return ((StatusHandlerConfig) this.instance).getStatusHandler();
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public OHcOk getStatusHandlerBytes() {
                return ((StatusHandlerConfig) this.instance).getStatusHandlerBytes();
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public boolean hasOptions() {
                return ((StatusHandlerConfig) this.instance).hasOptions();
            }

            @Override // com.google.mediapipe.proto.StatusHandlerProto.StatusHandlerConfigOrBuilder
            public boolean hasStatusHandler() {
                return ((StatusHandlerConfig) this.instance).hasStatusHandler();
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
                ((StatusHandlerConfig) this.instance).mergeOptions(mediaPipeOptions);
                return this;
            }

            public Builder setExternalInput(int i, String str) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).setExternalInput(i, str);
                return this;
            }

            public Builder setInputSidePacket(int i, String str) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).setInputSidePacket(i, str);
                return this;
            }

            public Builder setOptions(MediaPipeOptionsProto.MediaPipeOptions.Builder builder) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).setOptions((MediaPipeOptionsProto.MediaPipeOptions) builder.build());
                return this;
            }

            public Builder setStatusHandler(String str) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).setStatusHandler(str);
                return this;
            }

            public Builder setStatusHandlerBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).setStatusHandlerBytes(oHcOk);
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
            public /* bridge */ /* synthetic */ iCCvwEy m144mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m145mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setOptions(MediaPipeOptionsProto.MediaPipeOptions mediaPipeOptions) {
                copyOnWrite();
                ((StatusHandlerConfig) this.instance).setOptions(mediaPipeOptions);
                return this;
            }
        }

        public static Builder newBuilder(StatusHandlerConfig statusHandlerConfig) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(statusHandlerConfig);
        }

        public static StatusHandlerConfig parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (StatusHandlerConfig) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static StatusHandlerConfig parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static StatusHandlerConfig parseFrom(OHcOk oHcOk) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static StatusHandlerConfig parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static StatusHandlerConfig parseFrom(byte[] bArr) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static StatusHandlerConfig parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static StatusHandlerConfig parseFrom(InputStream inputStream) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StatusHandlerConfig parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static StatusHandlerConfig parseFrom(KZyfnzK kZyfnzK) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static StatusHandlerConfig parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (StatusHandlerConfig) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
