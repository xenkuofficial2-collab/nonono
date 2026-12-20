package defpackage;

import java.util.Set;

/* loaded from: classes2.dex */
public final class t0GZeF extends TMPE42aQ7 {
    public final EffectDef_merbN6e ezDzCv6;
    public final int l844Z;
    public final int[] ul9uLJUM;
    public final nWkrPF whjgU = nWkrPF.vnhhF08tq;

    public t0GZeF(EffectDef_merbN6e merbn6e) {
        this.ezDzCv6 = merbn6e;
        int VIhQS3 = merbn6e.VIhQS3();
        if (!(VIhQS3 <= 28)) {
            Analytics_hLre3N.wZgCypW("metadata size too large");
            throw null;
        }
        int[] iArr = new int[VIhQS3];
        this.ul9uLJUM = iArr;
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (i < VIhQS3) {
            N1Z5V l844Z = l844Z(i);
            long j2 = l844Z.ul9uLJUM | j;
            if (j2 == j) {
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        i3 = -1;
                        break;
                    } else if (l844Z == l844Z(iArr[i3] & 31)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 != -1) {
                    iArr[i3] = l844Z.ezDzCv6 ? iArr[i3] | (1 << (i + 4)) : i;
                    i++;
                    j = j2;
                }
            }
            iArr[i2] = i;
            i2++;
            i++;
            j = j2;
        }
        this.l844Z = i2;
    }

    public final Object UgSSdblux(int i) {
        nWkrPF nwkrpf = this.whjgU;
        nwkrpf.getClass();
        if (i >= 0) {
            return this.ezDzCv6.j8bBm6Bc(i);
        }
        nwkrpf.j8bBm6Bc(i);
        throw null;
    }

    @Override // defpackage.TMPE42aQ7
    public final Set ezDzCv6() {
        return new MT3WmX8(1, this);
    }

    @Override // defpackage.TMPE42aQ7
    public final Object f6rOkeW(N1Z5V n1z5v) {
        int[] iArr;
        if (n1z5v.ezDzCv6) {
            Analytics_hLre3N.wZgCypW("key must be single valued");
            return null;
        }
        int i = 0;
        while (true) {
            iArr = this.ul9uLJUM;
            if (i >= this.l844Z) {
                i = -1;
                break;
            }
            if (n1z5v == l844Z(iArr[i] & 31)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        return n1z5v.whjgU.cast(UgSSdblux(iArr[i]));
    }

    public final N1Z5V l844Z(int i) {
        nWkrPF nwkrpf = this.whjgU;
        nwkrpf.getClass();
        if (i >= 0) {
            return this.ezDzCv6.JDp16(i);
        }
        nwkrpf.JDp16(i);
        throw null;
    }

    @Override // defpackage.TMPE42aQ7
    public final void ul9uLJUM(PoseTrack_BwRocq bwRocq, pEvXpIS1 pevxpis1) {
        for (int i = 0; i < this.l844Z; i++) {
            int i2 = this.ul9uLJUM[i];
            N1Z5V l844Z = l844Z(i2 & 31);
            if (l844Z.ezDzCv6) {
                bwRocq.pCMOplmOO(l844Z, new o2OLk0(this, l844Z, i2), pevxpis1);
            } else {
                bwRocq.HFMOOd6dn(l844Z, l844Z.whjgU.cast(UgSSdblux(i2)), pevxpis1);
            }
        }
    }

    @Override // defpackage.TMPE42aQ7
    public final int whjgU() {
        return this.l844Z;
    }
}
