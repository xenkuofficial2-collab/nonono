package defpackage;

/* loaded from: classes.dex */
public final class joGhloL extends GLRender_Nah0nt {
    public final wdpiQb LyrUgTu;
    public final DataModel_V5wTnZ wZgCypW = EffectDef_lpDEzQ097.Nz1TwXGk(null);

    public joGhloL(wdpiQb wdpiqb) {
        this.LyrUgTu = wdpiqb;
    }

    @Override // defpackage.GLRender_Nah0nt
    public final Object JDp16(wdpiQb wdpiqb) {
        if (wdpiqb != this.LyrUgTu) {
            C7CkTP.whjgU("Check failed.");
        }
        Object value = this.wZgCypW.getValue();
        if (value == null) {
            return null;
        }
        return value;
    }

    @Override // defpackage.GLRender_Nah0nt
    public final boolean v1apS(wdpiQb wdpiqb) {
        return wdpiqb == this.LyrUgTu;
    }
}
