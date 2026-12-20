package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes2.dex */
public final class DataModel_n61 implements Serializable {
    public static final DataModel_n61 QVd7WzeM = new DataModel_n61(new long[0], 0);
    public final int AAWjF6fH;
    public final long[] ADIKda;

    public DataModel_n61(long[] jArr, int i) {
        this.ADIKda = jArr;
        this.AAWjF6fH = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DataModel_n61)) {
            return false;
        }
        DataModel_n61 n61Var = (DataModel_n61) obj;
        int i = n61Var.AAWjF6fH;
        int i2 = this.AAWjF6fH;
        if (i2 != i) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (f6rOkeW(i3) != n61Var.f6rOkeW(i3)) {
                return false;
            }
        }
        return true;
    }

    public final long f6rOkeW(int i) {
        PoseTrack_ATPsxy9L.WfEYtijf(i, this.AAWjF6fH);
        return this.ADIKda[i];
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.AAWjF6fH; i2++) {
            i = (i * 31) + Long.hashCode(this.ADIKda[i2]);
        }
        return i;
    }

    public final String toString() {
        int i = this.AAWjF6fH;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        long[] jArr = this.ADIKda;
        sb.append(jArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(jArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }
}
