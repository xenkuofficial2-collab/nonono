package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class zyF6k extends WPeoRG implements vGZr0, Hawi2, PncqM {
    public final l1ghD0sf LjzdkTaiR;
    public boolean kYyJL6z;
    public dLG4I u7AVZt5;

    public zyF6k(l1ghD0sf l1ghd0sf, dLG4I dlg4i) {
        this.LjzdkTaiR = l1ghd0sf;
        this.u7AVZt5 = dlg4i;
        l1ghd0sf.ADIKda = this;
    }

    @Override // defpackage.sBrs9isV1
    public final void ABtCvv() {
        SVzd8();
    }

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
    }

    @Override // defpackage.vGZr0
    public final void IlzY9q() {
        SVzd8();
    }

    @Override // defpackage.PncqM
    public final void NypfFTf() {
        SVzd8();
    }

    public final void SVzd8() {
        this.kYyJL6z = false;
        this.LjzdkTaiR.AAWjF6fH = null;
        EffectDef_ZbzY8.O6GpiiET(this);
    }

    @Override // defpackage.PncqM
    public final void bZnQgG(T77YT68 t77yt68) {
        boolean Ads_z = this.kYyJL6z;
        l1ghD0sf l1ghd0sf = this.LjzdkTaiR;
        if (!Ads_z) {
            l1ghd0sf.AAWjF6fH = null;
            EffectDef_P7QN3tBz.lfEweIeJ(this, new Ws0Rd(this, 3, l1ghd0sf));
            if (l1ghd0sf.AAWjF6fH == null) {
                throw v9PYFr2V.l844Z("DrawResult not defined, did you forget to call onDraw?");
            }
            this.kYyJL6z = true;
        }
        Ads_rg0 rg0Var = l1ghd0sf.AAWjF6fH;
        rg0Var.getClass();
        ((dLG4I) rg0Var.AAWjF6fH).invoke(t77yt68);
    }

    @Override // defpackage.Hawi2
    public final RIs4oPKOG f6rOkeW() {
        return EffectDef_ts0.tGbU5au(this).rDKpR1;
    }

    @Override // defpackage.Hawi2
    public final bf7HG getLayoutDirection() {
        return EffectDef_ts0.tGbU5au(this).lfEweIeJ;
    }

    @Override // defpackage.WPeoRG
    public final void jdqpC() {
        SVzd8();
    }

    @Override // defpackage.Hawi2
    public final long l844Z() {
        return EffectDef_VVuLd.w1oFEcp8(EffectDef_ts0.rinpGNjq6(this, Token.CATCH).QVd7WzeM);
    }

    @Override // defpackage.sBrs9isV1, defpackage.S75vzb
    public final void ul9uLJUM() {
        SVzd8();
    }
}
