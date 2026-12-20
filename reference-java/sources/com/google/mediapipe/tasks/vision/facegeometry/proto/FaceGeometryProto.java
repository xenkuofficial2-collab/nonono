package com.google.mediapipe.tasks.vision.facegeometry.proto;

import com.google.mediapipe.formats.proto.MatrixDataProto;
import com.google.mediapipe.tasks.vision.facegeometry.proto.Mesh3DProto;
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
public final class FaceGeometryProto {

    /* renamed from: com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryProto$1, reason: invalid class name */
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

    public interface FaceGeometryOrBuilder extends ocRHAsFW {
        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        Mesh3DProto.Mesh3d getMesh();

        MatrixDataProto.MatrixData getPoseTransformMatrix();

        boolean hasMesh();

        boolean hasPoseTransformMatrix();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private FaceGeometryProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class FaceGeometry extends V1u4irID implements FaceGeometryOrBuilder {
        private static final FaceGeometry DEFAULT_INSTANCE;
        public static final int MESH_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER = null;
        public static final int POSE_TRANSFORM_MATRIX_FIELD_NUMBER = 2;
        private int bitField0_;
        private Mesh3DProto.Mesh3d mesh_;
        private MatrixDataProto.MatrixData poseTransformMatrix_;

        static {
            FaceGeometry faceGeometry = new FaceGeometry();
            DEFAULT_INSTANCE = faceGeometry;
            V1u4irID.registerDefaultInstance(FaceGeometry.class, faceGeometry);
        }

        private FaceGeometry() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMesh() {
            this.mesh_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPoseTransformMatrix() {
            this.poseTransformMatrix_ = null;
            this.bitField0_ &= -3;
        }

        public static FaceGeometry getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeMesh(Mesh3DProto.Mesh3d mesh3d) {
            mesh3d.getClass();
            Mesh3DProto.Mesh3d mesh3d2 = this.mesh_;
            if (mesh3d2 == null || mesh3d2 == Mesh3DProto.Mesh3d.getDefaultInstance()) {
                this.mesh_ = mesh3d;
            } else {
                this.mesh_ = (Mesh3DProto.Mesh3d) ((Mesh3DProto.Mesh3d.Builder) Mesh3DProto.Mesh3d.newBuilder(this.mesh_).mergeFrom((V1u4irID) mesh3d)).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergePoseTransformMatrix(MatrixDataProto.MatrixData matrixData) {
            matrixData.getClass();
            MatrixDataProto.MatrixData matrixData2 = this.poseTransformMatrix_;
            if (matrixData2 == null || matrixData2 == MatrixDataProto.MatrixData.getDefaultInstance()) {
                this.poseTransformMatrix_ = matrixData;
            } else {
                this.poseTransformMatrix_ = (MatrixDataProto.MatrixData) ((MatrixDataProto.MatrixData.Builder) MatrixDataProto.MatrixData.newBuilder(this.poseTransformMatrix_).mergeFrom((V1u4irID) matrixData)).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static FaceGeometry parseDelimitedFrom(InputStream inputStream) {
            return (FaceGeometry) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FaceGeometry parseFrom(ByteBuffer byteBuffer) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMesh(Mesh3DProto.Mesh3d mesh3d) {
            mesh3d.getClass();
            this.mesh_ = mesh3d;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPoseTransformMatrix(MatrixDataProto.MatrixData matrixData) {
            matrixData.getClass();
            this.poseTransformMatrix_ = matrixData;
            this.bitField0_ |= 2;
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "mesh_", "poseTransformMatrix_"});
                case 3:
                    return new FaceGeometry();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (FaceGeometry.class) {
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

        @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryProto.FaceGeometryOrBuilder
        public Mesh3DProto.Mesh3d getMesh() {
            Mesh3DProto.Mesh3d mesh3d = this.mesh_;
            return mesh3d == null ? Mesh3DProto.Mesh3d.getDefaultInstance() : mesh3d;
        }

        @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryProto.FaceGeometryOrBuilder
        public MatrixDataProto.MatrixData getPoseTransformMatrix() {
            MatrixDataProto.MatrixData matrixData = this.poseTransformMatrix_;
            return matrixData == null ? MatrixDataProto.MatrixData.getDefaultInstance() : matrixData;
        }

        @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryProto.FaceGeometryOrBuilder
        public boolean hasMesh() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryProto.FaceGeometryOrBuilder
        public boolean hasPoseTransformMatrix() {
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

        public static final class Builder extends G07r1S implements FaceGeometryOrBuilder {
            private Builder() {
                super(FaceGeometry.DEFAULT_INSTANCE);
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

            public Builder clearMesh() {
                copyOnWrite();
                ((FaceGeometry) this.instance).clearMesh();
                return this;
            }

            public Builder clearPoseTransformMatrix() {
                copyOnWrite();
                ((FaceGeometry) this.instance).clearPoseTransformMatrix();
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

            @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryProto.FaceGeometryOrBuilder
            public Mesh3DProto.Mesh3d getMesh() {
                return ((FaceGeometry) this.instance).getMesh();
            }

            @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryProto.FaceGeometryOrBuilder
            public MatrixDataProto.MatrixData getPoseTransformMatrix() {
                return ((FaceGeometry) this.instance).getPoseTransformMatrix();
            }

            @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryProto.FaceGeometryOrBuilder
            public boolean hasMesh() {
                return ((FaceGeometry) this.instance).hasMesh();
            }

            @Override // com.google.mediapipe.tasks.vision.facegeometry.proto.FaceGeometryProto.FaceGeometryOrBuilder
            public boolean hasPoseTransformMatrix() {
                return ((FaceGeometry) this.instance).hasPoseTransformMatrix();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder mergeMesh(Mesh3DProto.Mesh3d mesh3d) {
                copyOnWrite();
                ((FaceGeometry) this.instance).mergeMesh(mesh3d);
                return this;
            }

            public Builder mergePoseTransformMatrix(MatrixDataProto.MatrixData matrixData) {
                copyOnWrite();
                ((FaceGeometry) this.instance).mergePoseTransformMatrix(matrixData);
                return this;
            }

            public Builder setMesh(Mesh3DProto.Mesh3d.Builder builder) {
                copyOnWrite();
                ((FaceGeometry) this.instance).setMesh((Mesh3DProto.Mesh3d) builder.build());
                return this;
            }

            public Builder setPoseTransformMatrix(MatrixDataProto.MatrixData.Builder builder) {
                copyOnWrite();
                ((FaceGeometry) this.instance).setPoseTransformMatrix((MatrixDataProto.MatrixData) builder.build());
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
            public /* bridge */ /* synthetic */ iCCvwEy m196mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m197mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }

            public Builder setMesh(Mesh3DProto.Mesh3d mesh3d) {
                copyOnWrite();
                ((FaceGeometry) this.instance).setMesh(mesh3d);
                return this;
            }

            public Builder setPoseTransformMatrix(MatrixDataProto.MatrixData matrixData) {
                copyOnWrite();
                ((FaceGeometry) this.instance).setPoseTransformMatrix(matrixData);
                return this;
            }
        }

        public static Builder newBuilder(FaceGeometry faceGeometry) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(faceGeometry);
        }

        public static FaceGeometry parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (FaceGeometry) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static FaceGeometry parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static FaceGeometry parseFrom(OHcOk oHcOk) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static FaceGeometry parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static FaceGeometry parseFrom(byte[] bArr) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FaceGeometry parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static FaceGeometry parseFrom(InputStream inputStream) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FaceGeometry parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static FaceGeometry parseFrom(KZyfnzK kZyfnzK) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static FaceGeometry parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (FaceGeometry) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
