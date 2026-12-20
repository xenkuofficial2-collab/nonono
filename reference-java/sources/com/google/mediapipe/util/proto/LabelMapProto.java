package com.google.mediapipe.util.proto;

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
public final class LabelMapProto {

    /* renamed from: com.google.mediapipe.util.proto.LabelMapProto$1, reason: invalid class name */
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

    public interface LabelMapItemOrBuilder extends ocRHAsFW {
        String getChildName(int i);

        OHcOk getChildNameBytes(int i);

        int getChildNameCount();

        List<String> getChildNameList();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ fYtANAXOh getDefaultInstanceForType();

        String getDisplayName();

        OHcOk getDisplayNameBytes();

        String getName();

        OHcOk getNameBytes();

        boolean hasDisplayName();

        boolean hasName();

        @Override // defpackage.ocRHAsFW
        /* synthetic */ boolean isInitialized();
    }

    private LabelMapProto() {
    }

    public static void registerAllExtensions(MKhzAcm mKhzAcm) {
    }

    public static final class LabelMapItem extends V1u4irID implements LabelMapItemOrBuilder {
        public static final int CHILD_NAME_FIELD_NUMBER = 3;
        private static final LabelMapItem DEFAULT_INSTANCE;
        public static final int DISPLAY_NAME_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        private static volatile JXUfVj PARSER;
        private int bitField0_;
        private String name_ = "";
        private String displayName_ = "";
        private ySi0j childName_ = V1u4irID.emptyProtobufList();

        static {
            LabelMapItem labelMapItem = new LabelMapItem();
            DEFAULT_INSTANCE = labelMapItem;
            V1u4irID.registerDefaultInstance(LabelMapItem.class, labelMapItem);
        }

        private LabelMapItem() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllChildName(Iterable<String> iterable) {
            ensureChildNameIsMutable();
            K6SP5uRv.addAll(iterable, this.childName_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addChildName(String str) {
            str.getClass();
            ensureChildNameIsMutable();
            this.childName_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addChildNameBytes(OHcOk oHcOk) {
            ensureChildNameIsMutable();
            this.childName_.add(oHcOk.rGxYDgGQl());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChildName() {
            this.childName_ = V1u4irID.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDisplayName() {
            this.bitField0_ &= -3;
            this.displayName_ = getDefaultInstance().getDisplayName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -2;
            this.name_ = getDefaultInstance().getName();
        }

        private void ensureChildNameIsMutable() {
            ySi0j ysi0j = this.childName_;
            if (((bJD8g) ysi0j).ADIKda) {
                return;
            }
            this.childName_ = V1u4irID.mutableCopy(ysi0j);
        }

        public static LabelMapItem getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static LabelMapItem parseDelimitedFrom(InputStream inputStream) {
            return (LabelMapItem) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LabelMapItem parseFrom(ByteBuffer byteBuffer) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static JXUfVj parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChildName(int i, String str) {
            str.getClass();
            ensureChildNameIsMutable();
            this.childName_.set(i, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDisplayName(String str) {
            str.getClass();
            this.bitField0_ |= 2;
            this.displayName_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDisplayNameBytes(OHcOk oHcOk) {
            this.displayName_ = oHcOk.rGxYDgGQl();
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.bitField0_ |= 1;
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(OHcOk oHcOk) {
            this.name_ = oHcOk.rGxYDgGQl();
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
                    return V1u4irID.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a", new Object[]{"bitField0_", "name_", "displayName_", "childName_"});
                case 3:
                    return new LabelMapItem();
                case 4:
                    return new Builder(anonymousClass1);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    JXUfVj jXUfVj2 = PARSER;
                    if (jXUfVj2 != null) {
                        return jXUfVj2;
                    }
                    synchronized (LabelMapItem.class) {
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

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public String getChildName(int i) {
            return (String) this.childName_.get(i);
        }

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public OHcOk getChildNameBytes(int i) {
            return OHcOk.ETXmI((String) this.childName_.get(i));
        }

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public int getChildNameCount() {
            return this.childName_.size();
        }

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public List<String> getChildNameList() {
            return this.childName_;
        }

        @Override // com.google.protobuf.V1u4irID, defpackage.ocRHAsFW
        public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
            return getDefaultInstanceForType();
        }

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public String getDisplayName() {
            return this.displayName_;
        }

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public OHcOk getDisplayNameBytes() {
            return OHcOk.ETXmI(this.displayName_);
        }

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public String getName() {
            return this.name_;
        }

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public OHcOk getNameBytes() {
            return OHcOk.ETXmI(this.name_);
        }

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public boolean hasDisplayName() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
        public boolean hasName() {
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

        public static final class Builder extends G07r1S implements LabelMapItemOrBuilder {
            private Builder() {
                super(LabelMapItem.DEFAULT_INSTANCE);
            }

            public Builder addAllChildName(Iterable<String> iterable) {
                copyOnWrite();
                ((LabelMapItem) this.instance).addAllChildName(iterable);
                return this;
            }

            public Builder addChildName(String str) {
                copyOnWrite();
                ((LabelMapItem) this.instance).addChildName(str);
                return this;
            }

            public Builder addChildNameBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((LabelMapItem) this.instance).addChildNameBytes(oHcOk);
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

            public Builder clearChildName() {
                copyOnWrite();
                ((LabelMapItem) this.instance).clearChildName();
                return this;
            }

            public Builder clearDisplayName() {
                copyOnWrite();
                ((LabelMapItem) this.instance).clearDisplayName();
                return this;
            }

            public Builder clearName() {
                copyOnWrite();
                ((LabelMapItem) this.instance).clearName();
                return this;
            }

            @Override // defpackage.G07r1S
            /* renamed from: clone */
            public /* bridge */ /* synthetic */ Pya3MTG mo1clone() {
                return super.mo1clone();
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public String getChildName(int i) {
                return ((LabelMapItem) this.instance).getChildName(i);
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public OHcOk getChildNameBytes(int i) {
                return ((LabelMapItem) this.instance).getChildNameBytes(i);
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public int getChildNameCount() {
                return ((LabelMapItem) this.instance).getChildNameCount();
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public List<String> getChildNameList() {
                return Collections.unmodifiableList(((LabelMapItem) this.instance).getChildNameList());
            }

            @Override // defpackage.G07r1S, defpackage.ocRHAsFW
            public /* bridge */ /* synthetic */ fYtANAXOh getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public String getDisplayName() {
                return ((LabelMapItem) this.instance).getDisplayName();
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public OHcOk getDisplayNameBytes() {
                return ((LabelMapItem) this.instance).getDisplayNameBytes();
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public String getName() {
                return ((LabelMapItem) this.instance).getName();
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public OHcOk getNameBytes() {
                return ((LabelMapItem) this.instance).getNameBytes();
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public boolean hasDisplayName() {
                return ((LabelMapItem) this.instance).hasDisplayName();
            }

            @Override // com.google.mediapipe.util.proto.LabelMapProto.LabelMapItemOrBuilder
            public boolean hasName() {
                return ((LabelMapItem) this.instance).hasName();
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG
            public /* bridge */ /* synthetic */ Pya3MTG internalMergeFrom(K6SP5uRv k6SP5uRv) {
                return super.internalMergeFrom((V1u4irID) k6SP5uRv);
            }

            @Override // defpackage.G07r1S, defpackage.Pya3MTG, defpackage.iCCvwEy
            public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
                return super.mergeFrom(kZyfnzK, mKhzAcm);
            }

            public Builder setChildName(int i, String str) {
                copyOnWrite();
                ((LabelMapItem) this.instance).setChildName(i, str);
                return this;
            }

            public Builder setDisplayName(String str) {
                copyOnWrite();
                ((LabelMapItem) this.instance).setDisplayName(str);
                return this;
            }

            public Builder setDisplayNameBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((LabelMapItem) this.instance).setDisplayNameBytes(oHcOk);
                return this;
            }

            public Builder setName(String str) {
                copyOnWrite();
                ((LabelMapItem) this.instance).setName(str);
                return this;
            }

            public Builder setNameBytes(OHcOk oHcOk) {
                copyOnWrite();
                ((LabelMapItem) this.instance).setNameBytes(oHcOk);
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
            public /* bridge */ /* synthetic */ iCCvwEy m262mergeFrom(byte[] bArr, int i, int i2) {
                return super.mergeFrom(bArr, i, i2);
            }

            /* renamed from: mergeFrom, reason: collision with other method in class */
            public /* bridge */ /* synthetic */ iCCvwEy m263mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, i, i2, mKhzAcm);
            }

            public /* bridge */ /* synthetic */ iCCvwEy mergeFrom(byte[] bArr, MKhzAcm mKhzAcm) {
                return super.mergeFrom(bArr, mKhzAcm);
            }
        }

        public static Builder newBuilder(LabelMapItem labelMapItem) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(labelMapItem);
        }

        public static LabelMapItem parseDelimitedFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (LabelMapItem) V1u4irID.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static LabelMapItem parseFrom(ByteBuffer byteBuffer, MKhzAcm mKhzAcm) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, byteBuffer, mKhzAcm);
        }

        public static LabelMapItem parseFrom(OHcOk oHcOk) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk);
        }

        public static LabelMapItem parseFrom(OHcOk oHcOk, MKhzAcm mKhzAcm) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, oHcOk, mKhzAcm);
        }

        public static LabelMapItem parseFrom(byte[] bArr) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static LabelMapItem parseFrom(byte[] bArr, MKhzAcm mKhzAcm) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, bArr, mKhzAcm);
        }

        public static LabelMapItem parseFrom(InputStream inputStream) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static LabelMapItem parseFrom(InputStream inputStream, MKhzAcm mKhzAcm) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, inputStream, mKhzAcm);
        }

        public static LabelMapItem parseFrom(KZyfnzK kZyfnzK) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK);
        }

        public static LabelMapItem parseFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
            return (LabelMapItem) V1u4irID.parseFrom(DEFAULT_INSTANCE, kZyfnzK, mKhzAcm);
        }
    }
}
