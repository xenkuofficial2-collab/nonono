package defpackage;

/* loaded from: classes.dex */
public final class BF4hSPBF extends KnM3GT {
    private volatile boolean threadLocalIsSet;
    public final ThreadLocal wZgCypW;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BF4hSPBF(Skjdi skjdi, URTwCe9Pt uRTwCe9Pt) {
        super(skjdi, uRTwCe9Pt.O6GpiiET(r0) == null ? uRTwCe9Pt.rGxYDgGQl(r0) : uRTwCe9Pt);
        Wn9LiN wn9LiN = Wn9LiN.QVd7WzeM;
        this.wZgCypW = new ThreadLocal();
        if (skjdi.getContext().O6GpiiET(DepthMeshTextureRenderer.nccOKIk2y) instanceof FNuV1kd) {
            return;
        }
        Object tGbU5au = EffectDef_dw.tGbU5au(uRTwCe9Pt, null);
        EffectDef_dw.nRQYckxJL(uRTwCe9Pt, tGbU5au);
        JYycKj(uRTwCe9Pt, tGbU5au);
    }

    public final void JYycKj(URTwCe9Pt uRTwCe9Pt, Object obj) {
        this.threadLocalIsSet = true;
        this.wZgCypW.set(new DataModel_yluye(uRTwCe9Pt, obj));
    }

    public final boolean OR3ZV9Ue() {
        boolean Ads_z = this.threadLocalIsSet && this.wZgCypW.get() == null;
        this.wZgCypW.remove();
        return !Ads_z;
    }

    @Override // defpackage.KnM3GT, defpackage.GrnGlHY1B
    public final void u7AVZt5(Object obj) {
        if (this.threadLocalIsSet) {
            DataModel_yluye yluyeVar = (DataModel_yluye) this.wZgCypW.get();
            if (yluyeVar != null) {
                EffectDef_dw.nRQYckxJL((URTwCe9Pt) yluyeVar.ADIKda, yluyeVar.AAWjF6fH);
            }
            this.wZgCypW.remove();
        }
        Object tGbU5au = EffectDef_kpF3wsvz.tGbU5au(obj);
        Skjdi skjdi = this.LyrUgTu;
        URTwCe9Pt context = skjdi.getContext();
        Object tGbU5au2 = EffectDef_dw.tGbU5au(context, null);
        BF4hSPBF nxY6Wnl = tGbU5au2 != EffectDef_dw.yzolvGg ? EffectDef_kg2B870dM.nxY6Wnl(skjdi, context, tGbU5au2) : null;
        try {
            this.LyrUgTu.resumeWith(tGbU5au);
            if (nxY6Wnl == null || nxY6Wnl.OR3ZV9Ue()) {
                EffectDef_dw.nRQYckxJL(context, tGbU5au2);
            }
        } catch (Throwable th) {
            if (nxY6Wnl == null || nxY6Wnl.OR3ZV9Ue()) {
                EffectDef_dw.nRQYckxJL(context, tGbU5au2);
            }
            throw th;
        }
    }
}
