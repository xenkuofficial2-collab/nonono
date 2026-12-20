package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class yQaKd implements prLbgvk {
    public final WorkMgr_w0 ezDzCv6;
    public final LZbDahwo4 f6rOkeW;
    public final EffectDef_lr whjgU;

    public yQaKd(LZbDahwo4 lZbDahwo4, uKTTbYy ukttbyy, WorkMgr_w0 w0Var) {
        this.f6rOkeW = lZbDahwo4;
        this.whjgU = ukttbyy;
        this.ezDzCv6 = w0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yQaKd)) {
            return false;
        }
        return EffectDef_kpF3wsvz.efpUr(this.whjgU, ((yQaKd) obj).whjgU);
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
    public final void whjgU(int i, Object obj, PoseTrack_A9wpCYS a9wpCYS, int i2) {
        a9wpCYS.tGbU5au(-1201380429);
        int i3 = 2;
        int i4 = (a9wpCYS.l844Z(i) ? 4 : 2) | i2 | (a9wpCYS.ADIKda(obj) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(this) ? 256 : Token.CATCH);
        if (a9wpCYS.EdgpIq(i4 & 1, (i4 & Token.DOTDOT) != 146)) {
            EffectDef_ts0.ETXmI(obj, i, this.f6rOkeW.efpUr, EffectDef_ahYTF0COw.ABtCvv(1142237095, new H8qCgv9Ub(this, i, i3), a9wpCYS), a9wpCYS, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & Token.DOT));
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_VmFU5i(this, i, obj, i2, 13);
        }
    }
}
