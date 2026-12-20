package defpackage;

import com.google.protobuf.V1u4irID;

/* loaded from: classes2.dex */
public final class u4mgNn implements JXUfVj {
    public static final MKhzAcm whjgU = MKhzAcm.ezDzCv6();
    public final V1u4irID f6rOkeW;

    public u4mgNn(V1u4irID v1u4irID) {
        this.f6rOkeW = v1u4irID;
    }

    public final V1u4irID f6rOkeW(byte[] bArr, MKhzAcm mKhzAcm) {
        V1u4irID ul9uLJUM;
        ul9uLJUM = V1u4irID.ul9uLJUM(this.f6rOkeW, bArr, 0, bArr.length, mKhzAcm);
        if (ul9uLJUM == null || ul9uLJUM.isInitialized()) {
            return ul9uLJUM;
        }
        throw new Fjel5(ul9uLJUM.newUninitializedMessageException().getMessage());
    }
}
