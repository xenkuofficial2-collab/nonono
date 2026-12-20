package com.google.mediapipe.calculator.proto;

import com.google.mediapipe.proto.CalculatorOptionsProto;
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
public final class FlowLimiterCalculatorProto {

    /* renamed from: com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto$1, reason: invalid class name */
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

    public interface FlowLimiterCalculatorOptionsOrBuilder extends ocRHAsFW {
        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        long getInFlightTimeout();

        int getMaxInFlight();

        int getMaxInQueue();

        boolean hasInFlightTimeout();

        boolean hasMaxInFlight();

        boolean hasMaxInQueue();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private FlowLimiterCalculatorProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
        mKhzAcm.f6rOkeW(FlowLimiterCalculatorOptions.ext);
    }

    public static final class FlowLimiterCalculatorOptions extends V1u4irID implements FlowLimiterCalculatorOptionsOrBuilder {
        private static final FlowLimiterCalculatorOptions DEFAULT_INSTANCE;
        public static final int EXT_FIELD_NUMBER = 326963320;
        public static final int IN_FLIGHT_TIMEOUT_FIELD_NUMBER = 3;
        public static final int MAX_IN_FLIGHT_FIELD_NUMBER = 1;
        public static final int MAX_IN_QUEUE_FIELD_NUMBER = 2;
        private static volatile JXUfVj PARSER;
        public static final c6VIEU ext;
        private int bitField0_;
        private long inFlightTimeout_;
        private int maxInFlight_ = 1;
        private int maxInQueue_;

        static {
            FlowLimiterCalculatorOptions flowLimiterCalculatorOptions = new FlowLimiterCalculatorOptions();
            DEFAULT_INSTANCE = flowLimiterCalculatorOptions;
            V1u4irID.registerDefaultInstance(FlowLimiterCalculatorOptions.class, flowLimiterCalculatorOptions);
            ext = V1u4irID.newSingularGeneratedExtension(CalculatorOptionsProto.CalculatorOptions.getDefaultInstance(), getDefaultInstance(), getDefaultInstance(), null, EXT_FIELD_NUMBER, Hbh8MYh.wZgCypW, FlowLimiterCalculatorOptions.class);
        }

        private FlowLimiterCalculatorOptions() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInFlightTimeout() {
            this.bitField0_ &= -5;
            this.inFlightTimeout_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxInFlight() {
            this.bitField0_ &= -2;
            this.maxInFlight_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMaxInQueue() {
            this.bitField0_ &= -3;
            this.maxInQueue_ = 0;
        }

        public static FlowLimiterCalculatorOptions getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static FlowLimiterCalculatorOptions parseDelimitedFrom(InputStream inputStream) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FlowLimiterCalculatorOptions parseFrom(ByteBuffer byteBuffer) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInFlightTimeout(long j) {
            this.bitField0_ |= 4;
            this.inFlightTimeout_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxInFlight(int i) {
            this.bitField0_ |= 1;
            this.maxInFlight_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMaxInQueue(int i) {
            this.bitField0_ |= 2;
            this.maxInQueue_ = i;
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဂ\u0002", new Object[]{"bitField0_", "maxInFlight_", "maxInQueue_", "inFlightTimeout_"});
                case 3:
                    return new FlowLimiterCalculatorOptions();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (FlowLimiterCalculatorOptions.class) {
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

        @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
        public long getInFlightTimeout() {
            return this.inFlightTimeout_;
        }

        @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
        public int getMaxInFlight() {
            return this.maxInFlight_;
        }

        @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
        public int getMaxInQueue() {
            return this.maxInQueue_;
        }

        @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
        public boolean hasInFlightTimeout() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
        public boolean hasMaxInFlight() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
        public boolean hasMaxInQueue() {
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

        public static final class Builder extends G07r1S implements FlowLimiterCalculatorOptionsOrBuilder {
            private Builder() {
                super(FlowLimiterCalculatorOptions.DEFAULT_INSTANCE);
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

            public Builder clearInFlightTimeout() {
                copyOnWrite();
                ((FlowLimiterCalculatorOptions) this.instance).clearInFlightTimeout();
                return this;
            }

            public Builder clearMaxInFlight() {
                copyOnWrite();
                ((FlowLimiterCalculatorOptions) this.instance).clearMaxInFlight();
                return this;
            }

            public Builder clearMaxInQueue() {
                copyOnWrite();
                ((FlowLimiterCalculatorOptions) this.instance).clearMaxInQueue();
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

            @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
            public long getInFlightTimeout() {
                return ((FlowLimiterCalculatorOptions) this.instance).getInFlightTimeout();
            }

            @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
            public int getMaxInFlight() {
                return ((FlowLimiterCalculatorOptions) this.instance).getMaxInFlight();
            }

            @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
            public int getMaxInQueue() {
                return ((FlowLimiterCalculatorOptions) this.instance).getMaxInQueue();
            }

            @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
            public boolean hasInFlightTimeout() {
                return ((FlowLimiterCalculatorOptions) this.instance).hasInFlightTimeout();
            }

            @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
            public boolean hasMaxInFlight() {
                return ((FlowLimiterCalculatorOptions) this.instance).hasMaxInFlight();
            }

            @Override // com.google.mediapipe.calculator.proto.FlowLimiterCalculatorProto.FlowLimiterCalculatorOptionsOrBuilder
            public boolean hasMaxInQueue() {
                return ((FlowLimiterCalculatorOptions) this.instance).hasMaxInQueue();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setInFlightTimeout(long j) {
                copyOnWrite();
                ((FlowLimiterCalculatorOptions) this.instance).setInFlightTimeout(j);
                return this;
            }

            public Builder setMaxInFlight(int i) {
                copyOnWrite();
                ((FlowLimiterCalculatorOptions) this.instance).setMaxInFlight(i);
                return this;
            }

            public Builder setMaxInQueue(int i) {
                copyOnWrite();
                ((FlowLimiterCalculatorOptions) this.instance).setMaxInQueue(i);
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
            public /* bridge */ /* synthetic */ iCCvwEy m26mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m27mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(FlowLimiterCalculatorOptions flowLimiterCalculatorOptions) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(flowLimiterCalculatorOptions);
        }

        public static FlowLimiterCalculatorOptions parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static FlowLimiterCalculatorOptions parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static FlowLimiterCalculatorOptions parseFrom(OHcOk oHcOk) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static FlowLimiterCalculatorOptions parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static FlowLimiterCalculatorOptions parseFrom(byte[] bArr) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FlowLimiterCalculatorOptions parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static FlowLimiterCalculatorOptions parseFrom(InputStream inputStream) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FlowLimiterCalculatorOptions parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static FlowLimiterCalculatorOptions parseFrom(KZyfnzK kZyfnzK) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static FlowLimiterCalculatorOptions parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (FlowLimiterCalculatorOptions) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
