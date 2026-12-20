package defpackage;

import android.view.KeyEvent;

/* loaded from: classes.dex */
public final class MEYFHGx implements dLG4I {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ boolean ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ float LyrUgTu;
    public final /* synthetic */ XDGk235gC QVd7WzeM;
    public final /* synthetic */ OeH2scV0n wZgCypW;
    public final /* synthetic */ boolean yzolvGg;

    public MEYFHGx(boolean Ads_z, dLG4I dlg4i, XDGk235gC xDGk235gC, int i, boolean z2, float f, OeH2scV0n oeH2scV0n) {
        this.ADIKda = Ads_z;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = xDGk235gC;
        this.ETXmI = i;
        this.yzolvGg = z2;
        this.LyrUgTu = f;
        this.wZgCypW = oeH2scV0n;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        dLG4I dlg4i;
        KeyEvent keyEvent = ((rT3Jgt) obj).f6rOkeW;
        if (this.ADIKda && (dlg4i = this.AAWjF6fH) != null) {
            int jFnKp = EffectDef_ahYTF0COw.jFnKp(keyEvent);
            boolean Ads_z = false;
            if (jFnKp != 2) {
                if (jFnKp == 1) {
                    long HFMOOd6dn = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
                    if (Mq05oTB05.f6rOkeW(HFMOOd6dn, Mq05oTB05.ul9uLJUM) || Mq05oTB05.f6rOkeW(HFMOOd6dn, Mq05oTB05.l844Z) || Mq05oTB05.f6rOkeW(HFMOOd6dn, Mq05oTB05.HFMOOd6dn) || Mq05oTB05.f6rOkeW(HFMOOd6dn, Mq05oTB05.UgSSdblux) || Mq05oTB05.f6rOkeW(HFMOOd6dn, Mq05oTB05.yzolvGg) || Mq05oTB05.f6rOkeW(HFMOOd6dn, Mq05oTB05.LyrUgTu) || Mq05oTB05.f6rOkeW(HFMOOd6dn, Mq05oTB05.wZgCypW) || Mq05oTB05.f6rOkeW(HFMOOd6dn, Mq05oTB05.K9OlLG)) {
                        OeH2scV0n oeH2scV0n = this.wZgCypW;
                        if (oeH2scV0n != null) {
                            oeH2scV0n.f6rOkeW();
                        }
                        Ads_z = true;
                    }
                }
                return Boolean.valueOf(Ads_z);
            }
            XDGk235gC xDGk235gC = this.QVd7WzeM;
            float abs = Math.abs(((Number) xDGk235gC.pCMOplmOO()).floatValue() - ((Number) xDGk235gC.UgSSdblux()).floatValue());
            int i = this.ETXmI;
            float f = abs / (i > 0 ? i + 1 : 100);
            int i2 = this.yzolvGg ? -1 : 1;
            long HFMOOd6dn2 = EffectDef_lr.HFMOOd6dn(keyEvent.getKeyCode());
            boolean f6rOkeW = Mq05oTB05.f6rOkeW(HFMOOd6dn2, Mq05oTB05.ul9uLJUM);
            float f2 = this.LyrUgTu;
            if (f6rOkeW) {
                dlg4i.invoke(EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf((i2 * f) + f2), xDGk235gC));
            } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, Mq05oTB05.l844Z)) {
                dlg4i.invoke(EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf(f2 - (i2 * f)), xDGk235gC));
            } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, Mq05oTB05.HFMOOd6dn)) {
                dlg4i.invoke(EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf((i2 * f) + f2), xDGk235gC));
            } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, Mq05oTB05.UgSSdblux)) {
                dlg4i.invoke(EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf(f2 - (i2 * f)), xDGk235gC));
            } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, Mq05oTB05.yzolvGg)) {
                dlg4i.invoke(xDGk235gC.UgSSdblux());
            } else if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, Mq05oTB05.LyrUgTu)) {
                dlg4i.invoke(xDGk235gC.pCMOplmOO());
            } else {
                if (!Mq05oTB05.f6rOkeW(HFMOOd6dn2, Mq05oTB05.wZgCypW)) {
                    if (Mq05oTB05.f6rOkeW(HFMOOd6dn2, Mq05oTB05.K9OlLG)) {
                        dlg4i.invoke(EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf((EffectDef_p54LN8d.Nz1TwXGk(r5 / 10, 1, 10) * f) + f2), xDGk235gC));
                    }
                    return Boolean.valueOf(Ads_z);
                }
                dlg4i.invoke(EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf(f2 - (EffectDef_p54LN8d.Nz1TwXGk(r5 / 10, 1, 10) * f)), xDGk235gC));
            }
            Ads_z = true;
            return Boolean.valueOf(Ads_z);
        }
        return Boolean.FALSE;
    }
}
