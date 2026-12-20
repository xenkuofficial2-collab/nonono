package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class je {
    public final boolean ezDzCv6;
    public final int f6rOkeW;
    public final boolean[] l844Z;
    public final int[] ul9uLJUM;
    public final b9 whjgU;

    static {
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public je(b9 b9Var, boolean Ads_z, int[] iArr, boolean[] zArr) {
        int i = b9Var.f6rOkeW;
        this.f6rOkeW = i;
        PoseTrack_ATPsxy9L.IexGxNR(i == iArr.length && i == zArr.length);
        this.whjgU = b9Var;
        this.ezDzCv6 = Ads_z && i > 1;
        this.ul9uLJUM = (int[]) iArr.clone();
        this.l844Z = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && je.class == obj.getClass()) {
            je jeVar = (je) obj;
            if (this.ezDzCv6 == jeVar.ezDzCv6 && this.whjgU.equals(jeVar.whjgU) && Arrays.equals(this.ul9uLJUM, jeVar.ul9uLJUM) && Arrays.equals(this.l844Z, jeVar.l844Z)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.l844Z) + ((Arrays.hashCode(this.ul9uLJUM) + (((this.whjgU.hashCode() * 31) + (this.ezDzCv6 ? 1 : 0)) * 31)) * 31);
    }
}
