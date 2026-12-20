package defpackage;

/* loaded from: classes2.dex */
public final class oNc4GoLjc extends Dt3zE4z {
    public final Rg8nw K9OlLG;

    public oNc4GoLjc(Rg8nw rg8nw) {
        this.K9OlLG = rg8nw;
    }

    @Override // defpackage.Dt3zE4z
    public final boolean VqSO4Lt() {
        return false;
    }

    @Override // defpackage.Dt3zE4z
    public final void qLct9R1Ik(Throwable th) {
        Object DeqBrqJkz = K9OlLG().DeqBrqJkz();
        boolean Ads_z = DeqBrqJkz instanceof XVygzJb0X;
        Rg8nw rg8nw = this.K9OlLG;
        if (Ads_z) {
            rg8nw.resumeWith(UI_s6jImW7A.QVd7WzeM(((XVygzJb0X) DeqBrqJkz).f6rOkeW));
        } else {
            rg8nw.resumeWith(EffectDef_ts0.JYycKj(DeqBrqJkz));
        }
    }
}
