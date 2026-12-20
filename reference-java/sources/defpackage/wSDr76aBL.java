package defpackage;

/* loaded from: classes.dex */
public abstract class wSDr76aBL extends GrnGlHY1B implements Skjdi, umLoksz {
    public final URTwCe9Pt yzolvGg;

    public wSDr76aBL(URTwCe9Pt uRTwCe9Pt, boolean Ads_z) {
        super(Ads_z);
        udFZ2CUi((lbPc7RGt0) uRTwCe9Pt.O6GpiiET(Graphics_k91.VqSO4Lt));
        this.yzolvGg = uRTwCe9Pt.rGxYDgGQl(this);
    }

    @Override // defpackage.GrnGlHY1B
    public final void Je7HgT(Object obj) {
        if (!(obj instanceof XVygzJb0X)) {
            WfEYtijf(obj);
        } else {
            XVygzJb0X xVygzJb0X = (XVygzJb0X) obj;
            M2b6zB(xVygzJb0X.f6rOkeW, XVygzJb0X.whjgU.get(xVygzJb0X) != 0);
        }
    }

    public void M2b6zB(Throwable th, boolean Ads_z) {
    }

    public void WfEYtijf(Object obj) {
    }

    @Override // defpackage.Skjdi
    public final URTwCe9Pt getContext() {
        return this.yzolvGg;
    }

    public final void nATouEU(Pi26iq7t pi26iq7t, wSDr76aBL wsdr76abl, HZG6iE9 hZG6iE9) {
        Object invoke;
        int ordinal = pi26iq7t.ordinal();
        RHta768t rHta768t = RHta768t.f6rOkeW;
        if (ordinal == 0) {
            try {
                EffectDef_ahYTF0COw.A05T2PMh(EffectDef_ahYTF0COw.HyZdy(EffectDef_ahYTF0COw.efpUr(wsdr76abl, this, hZG6iE9)), rHta768t);
                return;
            } finally {
                resumeWith(new DataModel_QTFpCLH(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                hZG6iE9.getClass();
                EffectDef_ahYTF0COw.HyZdy(EffectDef_ahYTF0COw.efpUr(wsdr76abl, this, hZG6iE9)).resumeWith(rHta768t);
                return;
            }
            if (ordinal != 3) {
                Analytics_hLre3N.ADIKda();
                return;
            }
            try {
                URTwCe9Pt uRTwCe9Pt = this.yzolvGg;
                Object tGbU5au = EffectDef_dw.tGbU5au(uRTwCe9Pt, null);
                try {
                    if (hZG6iE9 instanceof NiMjmtpSR) {
                        GLRender_Nah0nt.QVd7WzeM(2, hZG6iE9);
                        invoke = hZG6iE9.invoke(wsdr76abl, this);
                    } else {
                        invoke = EffectDef_ahYTF0COw.nRQYckxJL(hZG6iE9, wsdr76abl, this);
                    }
                    EffectDef_dw.nRQYckxJL(uRTwCe9Pt, tGbU5au);
                    if (invoke != cHVQD.ADIKda) {
                        resumeWith(invoke);
                    }
                } catch (Throwable th) {
                    EffectDef_dw.nRQYckxJL(uRTwCe9Pt, tGbU5au);
                    throw th;
                }
            } catch (Throwable th2) {
            }
        }
    }

    @Override // defpackage.Skjdi
    public final void resumeWith(Object obj) {
        Throwable f6rOkeW = DataModel_YFwOZ.f6rOkeW(obj);
        if (f6rOkeW != null) {
            obj = new XVygzJb0X(f6rOkeW, false);
        }
        Object EdgpIq = EdgpIq(obj);
        if (EdgpIq == EffectDef_ts0.l844Z) {
            return;
        }
        u7AVZt5(EdgpIq);
    }

    @Override // defpackage.GrnGlHY1B
    public final void vnhhF08tq(FVZOGnye fVZOGnye) {
        Timeline_vOY1MgJ.efpUr(this.yzolvGg, fVZOGnye);
    }

    @Override // defpackage.GrnGlHY1B
    public final String wDcZsq() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.umLoksz
    public final URTwCe9Pt wZgCypW() {
        return this.yzolvGg;
    }
}
