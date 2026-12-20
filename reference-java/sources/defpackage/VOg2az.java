package defpackage;

/* loaded from: classes.dex */
public final class VOg2az {
    public static VOg2az pCMOplmOO;
    public final DCw78 ezDzCv6;
    public final bf7HG f6rOkeW;
    public final k9aSAXlAz l844Z;
    public final Cx6aSDZpW ul9uLJUM;
    public final k9aSAXlAz whjgU;
    public float UgSSdblux = Float.NaN;
    public float HFMOOd6dn = Float.NaN;

    public VOg2az(bf7HG bf7hg, k9aSAXlAz k9asaxlaz, DCw78 dCw78, Cx6aSDZpW cx6aSDZpW) {
        this.f6rOkeW = bf7hg;
        this.whjgU = k9asaxlaz;
        this.ezDzCv6 = dCw78;
        this.ul9uLJUM = cx6aSDZpW;
        this.l844Z = PoseTrack_RG1xsfDXV.K9OlLG(k9asaxlaz, bf7hg);
    }

    public final long f6rOkeW(int i, long j) {
        int ADIKda;
        float f = this.HFMOOd6dn;
        float f2 = this.UgSSdblux;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = KhcrX9Ww.f6rOkeW;
            long whjgU = WbezOwy.whjgU(0, 0, 0, 15);
            k9aSAXlAz k9asaxlaz = this.l844Z;
            DCw78 dCw78 = this.ezDzCv6;
            float whjgU2 = Timeline_lw0.pCMOplmOO(str, k9asaxlaz, whjgU, dCw78, this.ul9uLJUM, 1, 96).whjgU();
            float whjgU3 = Timeline_lw0.pCMOplmOO(KhcrX9Ww.whjgU, this.l844Z, WbezOwy.whjgU(0, 0, 0, 15), dCw78, this.ul9uLJUM, 2, 96).whjgU() - whjgU2;
            this.HFMOOd6dn = whjgU2;
            this.UgSSdblux = whjgU3;
            f2 = whjgU3;
            f = whjgU2;
        }
        if (i != 1) {
            int round = Math.round((f2 * (i - 1)) + f);
            ADIKda = round >= 0 ? round : 0;
            int HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
            if (ADIKda > HFMOOd6dn) {
                ADIKda = HFMOOd6dn;
            }
        } else {
            ADIKda = uj7tU9.ADIKda(j);
        }
        return WbezOwy.f6rOkeW(uj7tU9.AAWjF6fH(j), uj7tU9.pCMOplmOO(j), ADIKda, uj7tU9.HFMOOd6dn(j));
    }
}
