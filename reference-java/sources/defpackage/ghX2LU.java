package defpackage;

/* loaded from: classes.dex */
public final class ghX2LU extends wbwxu {
    public final /* synthetic */ oPOnE K9OlLG;

    public ghX2LU(oPOnE opone) {
        this.K9OlLG = opone;
    }

    @Override // defpackage.wbwxu
    public final String ADIKda() {
        zf7veNueC zf7venuec = (zf7veNueC) this.K9OlLG.ADIKda.get();
        if (zf7venuec == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + zf7venuec.f6rOkeW + "]";
    }
}
