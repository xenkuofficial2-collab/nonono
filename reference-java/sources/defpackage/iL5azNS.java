package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class iL5azNS implements CunGhg, t0Rqvn {
    public final HZG6iE9 AAWjF6fH;
    public final URTwCe9Pt ADIKda;
    public gmEdy1 ETXmI;
    public final AW1fgN QVd7WzeM;

    public iL5azNS(URTwCe9Pt uRTwCe9Pt, HZG6iE9 hZG6iE9) {
        this.ADIKda = uRTwCe9Pt;
        this.AAWjF6fH = hZG6iE9;
        this.QVd7WzeM = EffectDef_VVuLd.whjgU(uRTwCe9Pt.rGxYDgGQl(uRTwCe9Pt.O6GpiiET(WIsvMq74b.AAWjF6fH) != null ? this : eNIMli.ADIKda));
    }

    @Override // defpackage.URTwCe9Pt
    public final Object AAWjF6fH(HZG6iE9 hZG6iE9, Object obj) {
        return hZG6iE9.invoke(obj, this);
    }

    @Override // defpackage.t0Rqvn
    public final void HFMOOd6dn(URTwCe9Pt uRTwCe9Pt, Throwable th) {
        WIsvMq74b wIsvMq74b = (WIsvMq74b) uRTwCe9Pt.O6GpiiET(WIsvMq74b.AAWjF6fH);
        if (wIsvMq74b != null) {
            EffectDef_q6Jrxn.wDcZsq(th, new b70gUx(wIsvMq74b, 10, this));
        }
        t0Rqvn t0rqvn = (t0Rqvn) this.ADIKda.O6GpiiET(Timeline_t78RT.QVd7WzeM);
        if (t0rqvn == null) {
            throw th;
        }
        t0rqvn.HFMOOd6dn(uRTwCe9Pt, th);
    }

    @Override // defpackage.URTwCe9Pt
    public final qXZ6b O6GpiiET(uv2HvE uv2hve) {
        return EffectDef_P7QN3tBz.LjzdkTaiR(this, uv2hve);
    }

    @Override // defpackage.qXZ6b
    public final uv2HvE getKey() {
        return Timeline_t78RT.QVd7WzeM;
    }

    @Override // defpackage.CunGhg
    public final void l844Z() {
        gmEdy1 gmedy1 = this.ETXmI;
        if (gmedy1 != null) {
            gmedy1.wG8XtF(new iuAS2(1));
        }
        this.ETXmI = null;
    }

    @Override // defpackage.CunGhg
    public final void pCMOplmOO() {
        gmEdy1 gmedy1 = this.ETXmI;
        if (gmedy1 != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            gmedy1.f6rOkeW(cancellationException);
        }
        this.ETXmI = EffectDef_kpF3wsvz.udFZ2CUi(this.QVd7WzeM, null, null, this.AAWjF6fH, 3);
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt rGxYDgGQl(URTwCe9Pt uRTwCe9Pt) {
        return EffectDef_P7QN3tBz.IexGxNR(this, uRTwCe9Pt);
    }

    @Override // defpackage.CunGhg
    public final void ul9uLJUM() {
        gmEdy1 gmedy1 = this.ETXmI;
        if (gmedy1 != null) {
            gmedy1.wG8XtF(new iuAS2(1));
        }
        this.ETXmI = null;
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt yzolvGg(uv2HvE uv2hve) {
        return EffectDef_P7QN3tBz.wDcZsq(this, uv2hve);
    }
}
