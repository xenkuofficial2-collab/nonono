package com.google.mediapipe.formats.proto;

import com.google.protobuf.V1u4irID;
import defpackage.G07r1S;
import defpackage.GfFprWvyJ;
import defpackage.JXUfVj;
import defpackage.K6SP5uRv;
import defpackage.KKZpE3;
import defpackage.KZyfnzK;
import defpackage.MKhzAcm;
import defpackage.OHcOk;
import defpackage.Pya3MTG;
import defpackage.SSVn6U;
import defpackage.bJD8g;
import defpackage.fYtANAXOh;
import defpackage.iCCvwEy;
import defpackage.mm4JTE;
import defpackage.ocRHAsFW;
import defpackage.qV83AYDN7;
import defpackage.sBfYaYQtX;
import defpackage.u4mgNn;
import defpackage.xd5R7wH;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class MatrixDataProto {

    /* renamed from: com.google.mediapipe.formats.proto.MatrixDataProto$1, reason: invalid class name */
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

    public interface MatrixDataOrBuilder extends ocRHAsFW {
        int getCols();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        MatrixData.Layout getLayout();

        float getPackedData(int i);

        int getPackedDataCount();

        List<Float> getPackedDataList();

        int getRows();

        boolean hasCols();

        boolean hasLayout();

        boolean hasRows();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private MatrixDataProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class MatrixData extends V1u4irID implements MatrixDataOrBuilder {
        public static final int COLS_FIELD_NUMBER = 2;
        private static final MatrixData DEFAULT_INSTANCE;
        public static final int LAYOUT_FIELD_NUMBER = 4;
        public static final int PACKED_DATA_FIELD_NUMBER = 3;
        private static volatile JXUfVj PARSER = null;
        public static final int ROWS_FIELD_NUMBER = 1;
        private int bitField0_;
        private int cols_;
        private int layout_;
        private int packedDataMemoizedSerializedSize = -1;
        private SSVn6U packedData_ = V1u4irID.emptyFloatList();
        private int rows_;

        static {
            MatrixData matrixData = new MatrixData();
            DEFAULT_INSTANCE = matrixData;
            V1u4irID.registerDefaultInstance(MatrixData.class, matrixData);
        }

        private MatrixData() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPackedData(Iterable<? extends Float> iterable) {
            ensurePackedDataIsMutable();
            K6SP5uRv.addAll(iterable, this.packedData_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPackedData(float f) {
            ensurePackedDataIsMutable();
            ((qV83AYDN7) this.packedData_).UgSSdblux(f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCols() {
            this.bitField0_ &= -3;
            this.cols_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLayout() {
            this.bitField0_ &= -5;
            this.layout_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPackedData() {
            this.packedData_ = V1u4irID.emptyFloatList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRows() {
            this.bitField0_ &= -2;
            this.rows_ = 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void ensurePackedDataIsMutable() {
            SSVn6U sSVn6U = this.packedData_;
            if (((bJD8g) sSVn6U).ADIKda) {
                return;
            }
            this.packedData_ = V1u4irID.mutableCopy(sSVn6U);
        }

        public static MatrixData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static MatrixData parseDelimitedFrom(InputStream inputStream) {
            return (MatrixData) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MatrixData parseFrom(ByteBuffer byteBuffer) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCols(int i) {
            this.bitField0_ |= 2;
            this.cols_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLayout(Layout layout) {
            this.layout_ = layout.getNumber();
            this.bitField0_ |= 4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPackedData(int i, float f) {
            ensurePackedDataIsMutable();
            ((qV83AYDN7) this.packedData_).ETXmI(f, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRows(int i) {
            this.bitField0_ |= 1;
            this.rows_ = i;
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003$\u0004᠌\u0002", new Object[]{"bitField0_", "rows_", "cols_", "packedData_", "layout_", Layout.internalGetVerifier()});
                case 3:
                    return new MatrixData();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (MatrixData.class) {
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

        @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
        public int getCols() {
            return this.cols_;
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
        public Layout getLayout() {
            Layout forNumber = Layout.forNumber(this.layout_);
            return forNumber == null ? Layout.COLUMN_MAJOR : forNumber;
        }

        @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
        public float getPackedData(int i) {
            qV83AYDN7 qv83aydn7 = (qV83AYDN7) this.packedData_;
            qv83aydn7.pCMOplmOO(i);
            return qv83aydn7.AAWjF6fH[i];
        }

        @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
        public int getPackedDataCount() {
            return ((qV83AYDN7) this.packedData_).size();
        }

        @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
        public List<Float> getPackedDataList() {
            return this.packedData_;
        }

        @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
        public int getRows() {
            return this.rows_;
        }

        @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
        public boolean hasCols() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
        public boolean hasLayout() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
        public boolean hasRows() {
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

        public static final class Builder extends G07r1S implements MatrixDataOrBuilder {
            private Builder() {
                super(MatrixData.DEFAULT_INSTANCE);
            }

            public Builder addAllPackedData(Iterable<? extends Float> iterable) {
                copyOnWrite();
                ((MatrixData) this.instance).addAllPackedData(iterable);
                return this;
            }

            public Builder addPackedData(float f) {
                copyOnWrite();
                ((MatrixData) this.instance).addPackedData(f);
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

            public Builder clearCols() {
                copyOnWrite();
                ((MatrixData) this.instance).clearCols();
                return this;
            }

            public Builder clearLayout() {
                copyOnWrite();
                ((MatrixData) this.instance).clearLayout();
                return this;
            }

            public Builder clearPackedData() {
                copyOnWrite();
                ((MatrixData) this.instance).clearPackedData();
                return this;
            }

            public Builder clearRows() {
                copyOnWrite();
                ((MatrixData) this.instance).clearRows();
                return this;
            }

            @Override // defpackage.G07r1S
            /* renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo1clone() {
                return super.mo1clone();
            }

            @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
            public int getCols() {
                return ((MatrixData) this.instance).getCols();
            }

            @Override // defpackage.G07r1S, defpackage.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
            public Layout getLayout() {
                return ((MatrixData) this.instance).getLayout();
            }

            @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
            public float getPackedData(int i) {
                return ((MatrixData) this.instance).getPackedData(i);
            }

            @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
            public int getPackedDataCount() {
                return ((MatrixData) this.instance).getPackedDataCount();
            }

            @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
            public List<Float> getPackedDataList() {
                return Collections.unmodifiableList(((MatrixData) this.instance).getPackedDataList());
            }

            @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
            public int getRows() {
                return ((MatrixData) this.instance).getRows();
            }

            @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
            public boolean hasCols() {
                return ((MatrixData) this.instance).hasCols();
            }

            @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
            public boolean hasLayout() {
                return ((MatrixData) this.instance).hasLayout();
            }

            @Override // com.google.mediapipe.formats.proto.MatrixDataProto.MatrixDataOrBuilder
            public boolean hasRows() {
                return ((MatrixData) this.instance).hasRows();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setCols(int i) {
                copyOnWrite();
                ((MatrixData) this.instance).setCols(i);
                return this;
            }

            public Builder setLayout(Layout layout) {
                copyOnWrite();
                ((MatrixData) this.instance).setLayout(layout);
                return this;
            }

            public Builder setPackedData(int i, float f) {
                copyOnWrite();
                ((MatrixData) this.instance).setPackedData(i, f);
                return this;
            }

            public Builder setRows(int i) {
                copyOnWrite();
                ((MatrixData) this.instance).setRows(i);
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
            public /* bridge */ /* synthetic */ iCCvwEy m88mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m89mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public enum Layout implements sBfYaYQtX {
            COLUMN_MAJOR(0),
            ROW_MAJOR(1);

            public static final int COLUMN_MAJOR_VALUE = 0;
            public static final int ROW_MAJOR_VALUE = 1;
            private static final GfFprWvyJ internalValueMap = new GfFprWvyJ() { // from class: com.google.mediapipe.formats.proto.MatrixDataProto.MatrixData.Layout.1
                @Override // defpackage.GfFprWvyJ
                public Layout findValueByNumber(int i) {
                    return Layout.forNumber(i);
                }
            };
            private final int value;

            public static final class LayoutVerifier implements KKZpE3 {
                static final KKZpE3 INSTANCE = new LayoutVerifier();

                private LayoutVerifier() {
                }

                @Override // defpackage.KKZpE3
                public boolean isInRange(int i) {
                    return Layout.forNumber(i) != null;
                }
            }

            Layout(int i) {
                this.value = i;
            }

            public static Layout forNumber(int i) {
                if (i == 0) {
                    return COLUMN_MAJOR;
                }
                if (i != 1) {
                    return null;
                }
                return ROW_MAJOR;
            }

            public static GfFprWvyJ internalGetValueMap() {
                return internalValueMap;
            }

            public static KKZpE3 internalGetVerifier() {
                return LayoutVerifier.INSTANCE;
            }

            @Override // defpackage.sBfYaYQtX
            public final int getNumber() {
                return this.value;
            }

            @Deprecated
            public static Layout valueOf(int i) {
                return forNumber(i);
            }
        }

        public static Builder newBuilder(MatrixData matrixData) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(matrixData);
        }

        public static MatrixData parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (MatrixData) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static MatrixData parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static MatrixData parseFrom(OHcOk oHcOk) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static MatrixData parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static MatrixData parseFrom(byte[] bArr) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static MatrixData parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static MatrixData parseFrom(InputStream inputStream) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static MatrixData parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static MatrixData parseFrom(KZyfnzK kZyfnzK) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static MatrixData parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (MatrixData) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
