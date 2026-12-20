package com.google.mediapipe.formats.proto;

import com.google.protobuf.V1u4irID;
import defpackage.G07r1S;
import defpackage.JXUfVj;
import defpackage.K6SP5uRv;
import defpackage.KZyfnzK;
import defpackage.MKhzAcm;
import defpackage.MPkTA3x;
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
public final class RectProto {

    /* renamed from: com.google.mediapipe.formats.proto.RectProto$1, reason: invalid class name */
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

    public interface NormalizedRectOrBuilder extends ocRHAsFW {
        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        float getHeight();

        long getRectId();

        float getRotation();

        float getWidth();

        float getXCenter();

        float getYCenter();

        boolean hasHeight();

        boolean hasRectId();

        boolean hasRotation();

        boolean hasWidth();

        boolean hasXCenter();

        boolean hasYCenter();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    public interface RectOrBuilder extends ocRHAsFW {
        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        int getHeight();

        long getRectId();

        float getRotation();

        int getWidth();

        int getXCenter();

        int getYCenter();

        boolean hasHeight();

        boolean hasRectId();

        boolean hasRotation();

        boolean hasWidth();

        boolean hasXCenter();

        boolean hasYCenter();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private RectProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class NormalizedRect extends V1u4irID implements NormalizedRectOrBuilder {
        private static final NormalizedRect DEFAULT_INSTANCE;
        public static final int HEIGHT_FIELD_NUMBER = 3;
        private static volatile JXUfVj PARSER = null;
        public static final int RECT_ID_FIELD_NUMBER = 6;
        public static final int ROTATION_FIELD_NUMBER = 5;
        public static final int WIDTH_FIELD_NUMBER = 4;
        public static final int X_CENTER_FIELD_NUMBER = 1;
        public static final int Y_CENTER_FIELD_NUMBER = 2;
        private int bitField0_;
        private float height_;
        private byte memoizedIsInitialized = 2;
        private long rectId_;
        private float rotation_;
        private float width_;
        private float xCenter_;
        private float yCenter_;

        static {
            NormalizedRect normalizedRect = new NormalizedRect();
            DEFAULT_INSTANCE = normalizedRect;
            V1u4irID.registerDefaultInstance(NormalizedRect.class, normalizedRect);
        }

        private NormalizedRect() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeight() {
            this.bitField0_ &= -5;
            this.height_ = MPkTA3x.ezDzCv6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRectId() {
            this.bitField0_ &= -33;
            this.rectId_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRotation() {
            this.bitField0_ &= -17;
            this.rotation_ = MPkTA3x.ezDzCv6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWidth() {
            this.bitField0_ &= -9;
            this.width_ = MPkTA3x.ezDzCv6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearXCenter() {
            this.bitField0_ &= -2;
            this.xCenter_ = MPkTA3x.ezDzCv6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearYCenter() {
            this.bitField0_ &= -3;
            this.yCenter_ = MPkTA3x.ezDzCv6;
        }

        public static NormalizedRect getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static NormalizedRect parseDelimitedFrom(InputStream inputStream) {
            return (NormalizedRect) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NormalizedRect parseFrom(ByteBuffer byteBuffer) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeight(float f) {
            this.bitField0_ |= 4;
            this.height_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRectId(long j) {
            this.bitField0_ |= 32;
            this.rectId_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRotation(float f) {
            this.bitField0_ |= 16;
            this.rotation_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidth(float f) {
            this.bitField0_ |= 8;
            this.width_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setXCenter(float f) {
            this.bitField0_ |= 1;
            this.xCenter_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setYCenter(float f) {
            this.bitField0_ |= 2;
            this.yCenter_ = f;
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0004\u0001ᔁ\u0000\u0002ᔁ\u0001\u0003ᔁ\u0002\u0004ᔁ\u0003\u0005ခ\u0004\u0006ဂ\u0005", new Object[]{"bitField0_", "xCenter_", "yCenter_", "height_", "width_", "rotation_", "rectId_"});
                case 3:
                    return new NormalizedRect();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (NormalizedRect.class) {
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

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public float getHeight() {
            return this.height_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public long getRectId() {
            return this.rectId_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public float getRotation() {
            return this.rotation_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public float getWidth() {
            return this.width_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public float getXCenter() {
            return this.xCenter_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public float getYCenter() {
            return this.yCenter_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public boolean hasHeight() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public boolean hasRectId() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public boolean hasRotation() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public boolean hasWidth() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public boolean hasXCenter() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
        public boolean hasYCenter() {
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

        public static final class Builder extends G07r1S implements NormalizedRectOrBuilder {
            private Builder() {
                super(NormalizedRect.DEFAULT_INSTANCE);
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

            public Builder clearHeight() {
                copyOnWrite();
                ((NormalizedRect) this.instance).clearHeight();
                return this;
            }

            public Builder clearRectId() {
                copyOnWrite();
                ((NormalizedRect) this.instance).clearRectId();
                return this;
            }

            public Builder clearRotation() {
                copyOnWrite();
                ((NormalizedRect) this.instance).clearRotation();
                return this;
            }

            public Builder clearWidth() {
                copyOnWrite();
                ((NormalizedRect) this.instance).clearWidth();
                return this;
            }

            public Builder clearXCenter() {
                copyOnWrite();
                ((NormalizedRect) this.instance).clearXCenter();
                return this;
            }

            public Builder clearYCenter() {
                copyOnWrite();
                ((NormalizedRect) this.instance).clearYCenter();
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

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public float getHeight() {
                return ((NormalizedRect) this.instance).getHeight();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public long getRectId() {
                return ((NormalizedRect) this.instance).getRectId();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public float getRotation() {
                return ((NormalizedRect) this.instance).getRotation();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public float getWidth() {
                return ((NormalizedRect) this.instance).getWidth();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public float getXCenter() {
                return ((NormalizedRect) this.instance).getXCenter();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public float getYCenter() {
                return ((NormalizedRect) this.instance).getYCenter();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public boolean hasHeight() {
                return ((NormalizedRect) this.instance).hasHeight();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public boolean hasRectId() {
                return ((NormalizedRect) this.instance).hasRectId();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public boolean hasRotation() {
                return ((NormalizedRect) this.instance).hasRotation();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public boolean hasWidth() {
                return ((NormalizedRect) this.instance).hasWidth();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public boolean hasXCenter() {
                return ((NormalizedRect) this.instance).hasXCenter();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.NormalizedRectOrBuilder
            public boolean hasYCenter() {
                return ((NormalizedRect) this.instance).hasYCenter();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setHeight(float f) {
                copyOnWrite();
                ((NormalizedRect) this.instance).setHeight(f);
                return this;
            }

            public Builder setRectId(long j) {
                copyOnWrite();
                ((NormalizedRect) this.instance).setRectId(j);
                return this;
            }

            public Builder setRotation(float f) {
                copyOnWrite();
                ((NormalizedRect) this.instance).setRotation(f);
                return this;
            }

            public Builder setWidth(float f) {
                copyOnWrite();
                ((NormalizedRect) this.instance).setWidth(f);
                return this;
            }

            public Builder setXCenter(float f) {
                copyOnWrite();
                ((NormalizedRect) this.instance).setXCenter(f);
                return this;
            }

            public Builder setYCenter(float f) {
                copyOnWrite();
                ((NormalizedRect) this.instance).setYCenter(f);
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
            public /* bridge */ /* synthetic */ iCCvwEy m90mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m91mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(NormalizedRect normalizedRect) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(normalizedRect);
        }

        public static NormalizedRect parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (NormalizedRect) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static NormalizedRect parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static NormalizedRect parseFrom(OHcOk oHcOk) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static NormalizedRect parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static NormalizedRect parseFrom(byte[] bArr) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static NormalizedRect parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static NormalizedRect parseFrom(InputStream inputStream) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static NormalizedRect parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static NormalizedRect parseFrom(KZyfnzK kZyfnzK) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static NormalizedRect parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (NormalizedRect) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }

    public static final class Rect extends V1u4irID implements RectOrBuilder {
        private static final Rect DEFAULT_INSTANCE;
        public static final int HEIGHT_FIELD_NUMBER = 3;
        private static volatile JXUfVj PARSER = null;
        public static final int RECT_ID_FIELD_NUMBER = 6;
        public static final int ROTATION_FIELD_NUMBER = 5;
        public static final int WIDTH_FIELD_NUMBER = 4;
        public static final int X_CENTER_FIELD_NUMBER = 1;
        public static final int Y_CENTER_FIELD_NUMBER = 2;
        private int bitField0_;
        private int height_;
        private byte memoizedIsInitialized = 2;
        private long rectId_;
        private float rotation_;
        private int width_;
        private int xCenter_;
        private int yCenter_;

        static {
            Rect rect = new Rect();
            DEFAULT_INSTANCE = rect;
            V1u4irID.registerDefaultInstance(Rect.class, rect);
        }

        private Rect() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHeight() {
            this.bitField0_ &= -5;
            this.height_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRectId() {
            this.bitField0_ &= -33;
            this.rectId_ = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRotation() {
            this.bitField0_ &= -17;
            this.rotation_ = MPkTA3x.ezDzCv6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearWidth() {
            this.bitField0_ &= -9;
            this.width_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearXCenter() {
            this.bitField0_ &= -2;
            this.xCenter_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearYCenter() {
            this.bitField0_ &= -3;
            this.yCenter_ = 0;
        }

        public static Rect getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static Rect parseDelimitedFrom(InputStream inputStream) {
            return (Rect) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rect parseFrom(ByteBuffer byteBuffer) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHeight(int i) {
            this.bitField0_ |= 4;
            this.height_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRectId(long j) {
            this.bitField0_ |= 32;
            this.rectId_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRotation(float f) {
            this.bitField0_ |= 16;
            this.rotation_ = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setWidth(int i) {
            this.bitField0_ |= 8;
            this.width_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setXCenter(int i) {
            this.bitField0_ |= 1;
            this.xCenter_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setYCenter(int i) {
            this.bitField0_ |= 2;
            this.yCenter_ = i;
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0004\u0001ᔄ\u0000\u0002ᔄ\u0001\u0003ᔄ\u0002\u0004ᔄ\u0003\u0005ခ\u0004\u0006ဂ\u0005", new Object[]{"bitField0_", "xCenter_", "yCenter_", "height_", "width_", "rotation_", "rectId_"});
                case 3:
                    return new Rect();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (Rect.class) {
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

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public int getHeight() {
            return this.height_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public long getRectId() {
            return this.rectId_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public float getRotation() {
            return this.rotation_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public int getWidth() {
            return this.width_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public int getXCenter() {
            return this.xCenter_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public int getYCenter() {
            return this.yCenter_;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public boolean hasHeight() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public boolean hasRectId() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public boolean hasRotation() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public boolean hasWidth() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public boolean hasXCenter() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
        public boolean hasYCenter() {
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

        public static final class Builder extends G07r1S implements RectOrBuilder {
            private Builder() {
                super(Rect.DEFAULT_INSTANCE);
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

            public Builder clearHeight() {
                copyOnWrite();
                ((Rect) this.instance).clearHeight();
                return this;
            }

            public Builder clearRectId() {
                copyOnWrite();
                ((Rect) this.instance).clearRectId();
                return this;
            }

            public Builder clearRotation() {
                copyOnWrite();
                ((Rect) this.instance).clearRotation();
                return this;
            }

            public Builder clearWidth() {
                copyOnWrite();
                ((Rect) this.instance).clearWidth();
                return this;
            }

            public Builder clearXCenter() {
                copyOnWrite();
                ((Rect) this.instance).clearXCenter();
                return this;
            }

            public Builder clearYCenter() {
                copyOnWrite();
                ((Rect) this.instance).clearYCenter();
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

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public int getHeight() {
                return ((Rect) this.instance).getHeight();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public long getRectId() {
                return ((Rect) this.instance).getRectId();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public float getRotation() {
                return ((Rect) this.instance).getRotation();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public int getWidth() {
                return ((Rect) this.instance).getWidth();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public int getXCenter() {
                return ((Rect) this.instance).getXCenter();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public int getYCenter() {
                return ((Rect) this.instance).getYCenter();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public boolean hasHeight() {
                return ((Rect) this.instance).hasHeight();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public boolean hasRectId() {
                return ((Rect) this.instance).hasRectId();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public boolean hasRotation() {
                return ((Rect) this.instance).hasRotation();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public boolean hasWidth() {
                return ((Rect) this.instance).hasWidth();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public boolean hasXCenter() {
                return ((Rect) this.instance).hasXCenter();
            }

            @Override // com.google.mediapipe.formats.proto.RectProto.RectOrBuilder
            public boolean hasYCenter() {
                return ((Rect) this.instance).hasYCenter();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setHeight(int i) {
                copyOnWrite();
                ((Rect) this.instance).setHeight(i);
                return this;
            }

            public Builder setRectId(long j) {
                copyOnWrite();
                ((Rect) this.instance).setRectId(j);
                return this;
            }

            public Builder setRotation(float f) {
                copyOnWrite();
                ((Rect) this.instance).setRotation(f);
                return this;
            }

            public Builder setWidth(int i) {
                copyOnWrite();
                ((Rect) this.instance).setWidth(i);
                return this;
            }

            public Builder setXCenter(int i) {
                copyOnWrite();
                ((Rect) this.instance).setXCenter(i);
                return this;
            }

            public Builder setYCenter(int i) {
                copyOnWrite();
                ((Rect) this.instance).setYCenter(i);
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
            public /* bridge */ /* synthetic */ iCCvwEy m92mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m93mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(Rect rect) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(rect);
        }

        public static Rect parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (Rect) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static Rect parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static Rect parseFrom(OHcOk oHcOk) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static Rect parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static Rect parseFrom(byte[] bArr) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Rect parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static Rect parseFrom(InputStream inputStream) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Rect parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static Rect parseFrom(KZyfnzK kZyfnzK) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static Rect parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (Rect) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
