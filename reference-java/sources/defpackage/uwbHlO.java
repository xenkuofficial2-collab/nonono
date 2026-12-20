package defpackage;

/* loaded from: classes.dex */
public final class uwbHlO {
    public final PoseTrack_FINwG00 f6rOkeW;
    public final PoseTrack_fPHcPXCO whjgU;

    public uwbHlO(PoseTrack_FINwG00 fINwG00, PoseTrack_fPHcPXCO fphcpxco) {
        this.f6rOkeW = fINwG00;
        this.whjgU = fphcpxco;
    }

    public final String toString() {
        PoseTrack_fPHcPXCO fphcpxco = this.whjgU;
        if (fphcpxco.yzolvGg.O6GpiiET(HaxeieR.AAWjF6fH) != null) {
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        StringBuilder sb = new StringBuilder("Request@");
        int hashCode = hashCode();
        EffectDef_ahYTF0COw.u7AVZt5(16);
        String num = Integer.toString(hashCode, 16);
        num.getClass();
        sb.append(num);
        sb.append("(currentBounds()=");
        sb.append(this.f6rOkeW.f6rOkeW());
        sb.append(", continuation=");
        sb.append(fphcpxco);
        sb.append(')');
        return sb.toString();
    }
}
