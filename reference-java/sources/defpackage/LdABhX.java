package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class LdABhX {
    public final int HFMOOd6dn;
    public final int UgSSdblux;
    public final WorkMgr_kKz4q ezDzCv6;
    public final int f6rOkeW;
    public final int l844Z;
    public final List ul9uLJUM;
    public final PoseTrack_LHyLa1wa[] whjgU;

    public LdABhX(int i, PoseTrack_LHyLa1wa[] lHyLa1waArr, WorkMgr_kKz4q kkz4q, List list, int i2) {
        this.f6rOkeW = i;
        this.whjgU = lHyLa1waArr;
        this.ezDzCv6 = kkz4q;
        this.ul9uLJUM = list;
        this.l844Z = i2;
        int i3 = 0;
        for (PoseTrack_LHyLa1wa lHyLa1wa : lHyLa1waArr) {
            i3 = Math.max(i3, lHyLa1wa.QVd7WzeM);
        }
        this.UgSSdblux = i3;
        int i4 = i3 + this.l844Z;
        this.HFMOOd6dn = i4 >= 0 ? i4 : 0;
    }

    public final PoseTrack_LHyLa1wa[] f6rOkeW(int i, int i2, int i3) {
        PoseTrack_LHyLa1wa[] lHyLa1waArr = this.whjgU;
        int length = lHyLa1waArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            PoseTrack_LHyLa1wa lHyLa1wa = lHyLa1waArr[i4];
            int i7 = i5 + 1;
            int Ads_i8 = (int) ((ry6iyxaGG) this.ul9uLJUM.get(i5)).f6rOkeW;
            lHyLa1wa.QVd7WzeM(i, ((int[]) this.ezDzCv6.QVd7WzeM)[i6], i2, i3, this.f6rOkeW, i6);
            i6 += Ads_i8;
            i4++;
            i5 = i7;
        }
        return lHyLa1waArr;
    }
}
