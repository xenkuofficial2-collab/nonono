package defpackage;

/* loaded from: classes.dex */
public final class e4ZQQxy implements fMBjbmk {
    public final dLG4I f6rOkeW;
    public q5Ppg whjgU;

    public e4ZQQxy(dLG4I dlg4i) {
        this.f6rOkeW = dlg4i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e4ZQQxy) && ((e4ZQQxy) obj).f6rOkeW == this.f6rOkeW;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    @Override // defpackage.fMBjbmk
    public final void ul9uLJUM(vjDYg7 vjdyg7) {
        q5Ppg q5ppg = (q5Ppg) vjdyg7.whjgU(EffectDef_vg0.UgSSdblux);
        if (EffectDef_kpF3wsvz.efpUr(q5ppg, this.whjgU)) {
            return;
        }
        this.whjgU = q5ppg;
        this.f6rOkeW.invoke(q5ppg);
    }
}
