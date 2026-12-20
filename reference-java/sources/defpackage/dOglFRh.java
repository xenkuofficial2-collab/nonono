package defpackage;

/* loaded from: classes.dex */
public final class dOglFRh implements umLoksz, CunGhg {
    public static final Wn9LiN ETXmI = new Wn9LiN(0);
    public final dOglFRh AAWjF6fH = this;
    public final URTwCe9Pt ADIKda;
    public volatile URTwCe9Pt QVd7WzeM;

    public dOglFRh(URTwCe9Pt uRTwCe9Pt) {
        this.ADIKda = uRTwCe9Pt;
    }

    public final void f6rOkeW() {
        synchronized (this.AAWjF6fH) {
            try {
                URTwCe9Pt uRTwCe9Pt = this.QVd7WzeM;
                if (uRTwCe9Pt == null) {
                    this.QVd7WzeM = ETXmI;
                } else {
                    EffectDef_gFtJR2g0.v1apS(uRTwCe9Pt, new iuAS2(0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.CunGhg
    public final void l844Z() {
        f6rOkeW();
    }

    @Override // defpackage.CunGhg
    public final void pCMOplmOO() {
    }

    @Override // defpackage.CunGhg
    public final void ul9uLJUM() {
        f6rOkeW();
    }

    @Override // defpackage.umLoksz
    public final URTwCe9Pt wZgCypW() {
        URTwCe9Pt uRTwCe9Pt;
        URTwCe9Pt uRTwCe9Pt2 = this.QVd7WzeM;
        if (uRTwCe9Pt2 == null || uRTwCe9Pt2 == ETXmI) {
            WIsvMq74b wIsvMq74b = (WIsvMq74b) this.ADIKda.O6GpiiET(WIsvMq74b.AAWjF6fH);
            URTwCe9Pt sxjg2ppy = wIsvMq74b != null ? new sxjG2Ppy(wIsvMq74b, this) : eNIMli.ADIKda;
            synchronized (this.AAWjF6fH) {
                try {
                    URTwCe9Pt uRTwCe9Pt3 = this.QVd7WzeM;
                    if (uRTwCe9Pt3 == null) {
                        URTwCe9Pt uRTwCe9Pt4 = this.ADIKda;
                        uRTwCe9Pt = uRTwCe9Pt4.rGxYDgGQl(new ZArS6CTfJ((lbPc7RGt0) uRTwCe9Pt4.O6GpiiET(Graphics_k91.VqSO4Lt))).rGxYDgGQl(eNIMli.ADIKda).rGxYDgGQl(sxjg2ppy);
                    } else if (uRTwCe9Pt3 == ETXmI) {
                        URTwCe9Pt uRTwCe9Pt5 = this.ADIKda;
                        ZArS6CTfJ zArS6CTfJ = new ZArS6CTfJ((lbPc7RGt0) uRTwCe9Pt5.O6GpiiET(Graphics_k91.VqSO4Lt));
                        zArS6CTfJ.nccOKIk2y(new iuAS2(0));
                        uRTwCe9Pt = uRTwCe9Pt5.rGxYDgGQl(zArS6CTfJ).rGxYDgGQl(eNIMli.ADIKda).rGxYDgGQl(sxjg2ppy);
                    } else {
                        uRTwCe9Pt = uRTwCe9Pt3;
                    }
                    this.QVd7WzeM = uRTwCe9Pt;
                } catch (Throwable th) {
                    throw th;
                }
            }
            uRTwCe9Pt2 = uRTwCe9Pt;
        }
        uRTwCe9Pt2.getClass();
        return uRTwCe9Pt2;
    }
}
