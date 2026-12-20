package defpackage;

/* loaded from: classes.dex */
public final class y62iNt implements xxxBs8 {
    public final xxxBs8 f6rOkeW;
    public final xxxBs8 whjgU;

    public y62iNt(xxxBs8 xxxbs8, xxxBs8 xxxbs82) {
        this.f6rOkeW = xxxbs8;
        this.whjgU = xxxbs82;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y62iNt)) {
            return false;
        }
        y62iNt y62int = (y62iNt) obj;
        return this.f6rOkeW.equals(y62int.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, y62int.whjgU);
    }

    @Override // defpackage.xxxBs8
    public final Object f6rOkeW(HZG6iE9 hZG6iE9, Object obj) {
        return this.whjgU.f6rOkeW(hZG6iE9, this.f6rOkeW.f6rOkeW(hZG6iE9, obj));
    }

    public final int hashCode() {
        return (this.whjgU.hashCode() * 31) + this.f6rOkeW.hashCode();
    }

    public final String toString() {
        return lwH0w.K9OlLG(new StringBuilder("["), (String) f6rOkeW(PoseTrack_B4nhmkOZi.rj2oTU, ""), ']');
    }

    @Override // defpackage.xxxBs8
    public final boolean whjgU(dLG4I dlg4i) {
        return this.f6rOkeW.whjgU(dlg4i) && this.whjgU.whjgU(dlg4i);
    }
}
