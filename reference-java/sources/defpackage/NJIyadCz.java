package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class NJIyadCz implements prLbgvk {
    public final WorkMgr_w0 ezDzCv6;
    public final PoseTrack_SJR6O0 f6rOkeW;
    public final P5zpAoD whjgU;

    public NJIyadCz(PoseTrack_SJR6O0 sjr6o0, P5zpAoD p5zpAoD, WorkMgr_w0 w0Var) {
        this.f6rOkeW = sjr6o0;
        this.whjgU = p5zpAoD;
        this.ezDzCv6 = w0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NJIyadCz)) {
            return false;
        }
        return EffectDef_kpF3wsvz.efpUr(this.whjgU, ((NJIyadCz) obj).whjgU);
    }

    @Override // defpackage.prLbgvk
    public final Object ezDzCv6(int i) {
        Object qLct9R1Ik = this.ezDzCv6.qLct9R1Ik(i);
        return qLct9R1Ik == null ? this.whjgU.efpUr(i) : qLct9R1Ik;
    }

    @Override // defpackage.prLbgvk
    public final int f6rOkeW() {
        return this.whjgU.nccOKIk2y().AAWjF6fH;
    }

    public final int hashCode() {
        return this.whjgU.hashCode();
    }

    @Override // defpackage.prLbgvk
    public final int l844Z(Object obj) {
        return this.ezDzCv6.VqSO4Lt(obj);
    }

    @Override // defpackage.prLbgvk
    public final Object ul9uLJUM(int i) {
        return this.whjgU.LjzdkTaiR(i);
    }

    @Override // defpackage.prLbgvk
    public final void whjgU(int i, Object obj, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        int i3;
        Object obj2;
        PoseTrack_A9wpCYS a9wpCYS2;
        a9wpCYS.tGbU5au(1493551140);
        int i4 = (a9wpCYS.l844Z(i) ? 4 : 2) | i2 | (a9wpCYS.ADIKda(obj) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(this) ? 256 : Token.CATCH);
        int i5 = 0;
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & Token.DOTDOT) != 146)) {
            a9wpCYS2 = a9wpCYS;
            EffectDef_ts0.ETXmI(obj, i, this.f6rOkeW.VqSO4Lt, EffectDef_ahYTF0COw.ABtCvv(726189336, new H8qCgv9Ub(this, i, i5), a9wpCYS), a9wpCYS2, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & Token.DOT));
            obj2 = obj;
            i3 = i;
        } else {
            i3 = i;
            obj2 = obj;
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(this, i3, obj2, i2, 10);
        }
    }
}
