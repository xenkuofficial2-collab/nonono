package defpackage;

/* loaded from: classes.dex */
public abstract class WlUJbpsK extends VXViUb9b7 {
    public final nioH8zx ETXmI;

    public WlUJbpsK(nioH8zx nioh8zx, URTwCe9Pt uRTwCe9Pt, int i, cLucnww clucnww) {
        super(uRTwCe9Pt, i, clucnww);
        this.ETXmI = nioh8zx;
    }

    public abstract Object UgSSdblux(YwNa7r ywNa7r, Skjdi skjdi);

    @Override // defpackage.VXViUb9b7
    public final Object ezDzCv6(j02jqM j02jqm, Skjdi skjdi) {
        Object UgSSdblux = UgSSdblux(new ugTlAJM(j02jqm), skjdi);
        return UgSSdblux == cHVQD.ADIKda ? UgSSdblux : RHta768t.f6rOkeW;
    }

    @Override // defpackage.VXViUb9b7, defpackage.nioH8zx
    public final Object f6rOkeW(YwNa7r ywNa7r, Skjdi skjdi) {
        int i = this.AAWjF6fH;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == -3) {
            URTwCe9Pt context = skjdi.getContext();
            Boolean bool = Boolean.FALSE;
            EffectDef_XjXER xjXER = new EffectDef_XjXER(16);
            URTwCe9Pt uRTwCe9Pt = this.ADIKda;
            URTwCe9Pt rGxYDgGQl = !((Boolean) uRTwCe9Pt.AAWjF6fH(xjXER, bool)).booleanValue() ? context.rGxYDgGQl(uRTwCe9Pt) : EffectDef_kg2B870dM.ETXmI(context, uRTwCe9Pt, false);
            if (EffectDef_kpF3wsvz.efpUr(rGxYDgGQl, context)) {
                Object UgSSdblux = UgSSdblux(ywNa7r, skjdi);
                if (UgSSdblux == chvqd) {
                    return UgSSdblux;
                }
            } else {
                DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.nccOKIk2y;
                if (EffectDef_kpF3wsvz.efpUr(rGxYDgGQl.O6GpiiET(mxOrvpb7), context.O6GpiiET(mxOrvpb7))) {
                    URTwCe9Pt context2 = skjdi.getContext();
                    if (!(ywNa7r instanceof ugTlAJM) && !(ywNa7r instanceof ihc8ZPH)) {
                        ywNa7r = new DHu6aAlt(ywNa7r, context2);
                    }
                    Object ABtCvv = EffectDef_VVuLd.ABtCvv(rGxYDgGQl, ywNa7r, EffectDef_dw.rinpGNjq6(rGxYDgGQl), new YxwFqnhGZ(this, null, 9), skjdi);
                    if (ABtCvv == chvqd) {
                        return ABtCvv;
                    }
                }
            }
            return RHta768t.f6rOkeW;
        }
        Object f6rOkeW = super.f6rOkeW(ywNa7r, skjdi);
        if (f6rOkeW == chvqd) {
            return f6rOkeW;
        }
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.VXViUb9b7
    public final String toString() {
        return this.ETXmI + " -> " + super.toString();
    }
}
