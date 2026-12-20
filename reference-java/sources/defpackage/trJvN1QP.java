package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class trJvN1QP {
    public int AAWjF6fH;
    public final int[] ADIKda;
    public final boolean HFMOOd6dn = false;
    public int QVd7WzeM;
    public final bf7HG UgSSdblux;
    public final long ezDzCv6;
    public final int f6rOkeW;
    public final Rn7KVJ l844Z;
    public final int pCMOplmOO;
    public final Object ul9uLJUM;
    public final List whjgU;

    public trJvN1QP(int i, int i2, List list, long j, Object obj, Rn7KVJ rn7KVJ, bf7HG bf7hg) {
        this.f6rOkeW = i;
        this.whjgU = list;
        this.ezDzCv6 = j;
        this.ul9uLJUM = obj;
        this.l844Z = rn7KVJ;
        this.UgSSdblux = bf7hg;
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            uOT3x3828 uot3x3828 = (uOT3x3828) list.get(i4);
            i3 = Math.max(i3, !this.HFMOOd6dn ? uot3x3828.AAWjF6fH : uot3x3828.ADIKda);
        }
        this.pCMOplmOO = i3;
        this.ADIKda = new int[this.whjgU.size() * 2];
        this.QVd7WzeM = Integer.MIN_VALUE;
    }

    public final void f6rOkeW(int i) {
        this.AAWjF6fH += i;
        int[] iArr = this.ADIKda;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            boolean Ads_z = this.HFMOOd6dn;
            if ((Ads_z && i2 % 2 == 1) || (!Ads_z && i2 % 2 == 0)) {
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    public final void whjgU(int i, int i2, int i3) {
        int i4;
        this.AAWjF6fH = i;
        boolean Ads_z = this.HFMOOd6dn;
        this.QVd7WzeM = Ads_z ? i3 : i2;
        List list = this.whjgU;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            uOT3x3828 uot3x3828 = (uOT3x3828) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.ADIKda;
            if (Ads_z) {
                float f = (i2 - uot3x3828.ADIKda) / 2.0f;
                bf7HG bf7hg = this.UgSSdblux;
                bf7HG bf7hg2 = bf7HG.ADIKda;
                float f2 = TimelineKeyframeEngine.ezDzCv6;
                if (bf7hg != bf7hg2) {
                    f2 = TimelineKeyframeEngine.ezDzCv6 * (-1.0f);
                }
                iArr[i6] = Math.round((1.0f + f2) * f);
                iArr[i6 + 1] = i;
                i4 = uot3x3828.AAWjF6fH;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                Rn7KVJ rn7KVJ = this.l844Z;
                if (rn7KVJ == null) {
                    DpV6Uo.whjgU("null verticalAlignment");
                    Analytics_xd5R7wH.AAWjF6fH();
                    return;
                } else {
                    iArr[i7] = rn7KVJ.f6rOkeW(uot3x3828.AAWjF6fH, i3);
                    i4 = uot3x3828.ADIKda;
                }
            }
            i += i4;
        }
    }
}
