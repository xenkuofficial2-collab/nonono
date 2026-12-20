package defpackage;

/* loaded from: classes.dex */
public class KnM3GT extends wSDr76aBL implements zTKH9M {
    public final Skjdi LyrUgTu;

    public KnM3GT(Skjdi skjdi, URTwCe9Pt uRTwCe9Pt) {
        super(uRTwCe9Pt, true);
        this.LyrUgTu = skjdi;
    }

    @Override // defpackage.zTKH9M
    public final zTKH9M getCallerFrame() {
        Skjdi skjdi = this.LyrUgTu;
        if (skjdi instanceof zTKH9M) {
            return (zTKH9M) skjdi;
        }
        return null;
    }

    @Override // defpackage.GrnGlHY1B
    public void kYyJL6z(Object obj) {
        EffectDef_ahYTF0COw.A05T2PMh(EffectDef_ahYTF0COw.HyZdy(this.LyrUgTu), EffectDef_kpF3wsvz.tGbU5au(obj));
    }

    @Override // defpackage.GrnGlHY1B
    public void u7AVZt5(Object obj) {
        this.LyrUgTu.resumeWith(EffectDef_kpF3wsvz.tGbU5au(obj));
    }

    @Override // defpackage.GrnGlHY1B
    public final boolean w1oFEcp8() {
        return true;
    }
}
