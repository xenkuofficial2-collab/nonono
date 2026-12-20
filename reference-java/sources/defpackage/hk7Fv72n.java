package defpackage;

/* loaded from: classes2.dex */
public final class hk7Fv72n implements A0HM74MYr {
    public Y9v3dfF5 HFMOOd6dn;
    public eDfWaj UgSSdblux;
    public final String ezDzCv6;
    public final int f6rOkeW;
    public int l844Z;
    public int ul9uLJUM;
    public final int whjgU;

    public hk7Fv72n(int i, int i2, String str) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = str;
    }

    @Override // defpackage.A0HM74MYr
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        int i = this.l844Z;
        if (i != 1) {
            if (i == 2) {
                return -1;
            }
            Analytics_xd5R7wH.ADIKda();
            return 0;
        }
        Y9v3dfF5 y9v3dfF5 = this.HFMOOd6dn;
        y9v3dfF5.getClass();
        int HFMOOd6dn = y9v3dfF5.HFMOOd6dn(wxsyefda7, 1024, true);
        if (HFMOOd6dn != -1) {
            this.ul9uLJUM += HFMOOd6dn;
            return 0;
        }
        this.l844Z = 2;
        this.HFMOOd6dn.ul9uLJUM(0L, 1, this.ul9uLJUM, 0, null);
        this.ul9uLJUM = 0;
        return 0;
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.UgSSdblux = edfwaj;
        Y9v3dfF5 l844Z = edfwaj.l844Z(1024, 4);
        this.HFMOOd6dn = l844Z;
        f32 f32Var = new f32();
        String str = this.ezDzCv6;
        f32Var.ul9uLJUM(str);
        f32Var.l844Z(str);
        l844Z.l844Z(new i42(f32Var));
        this.UgSSdblux.UhKhm3qDn();
        this.UgSSdblux.EdgpIq(new eLvcnuFt());
        this.l844Z = 1;
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        int i = this.whjgU;
        int i2 = this.f6rOkeW;
        PoseTrack_ATPsxy9L.QsFrG((i2 == -1 || i == -1) ? false : true);
        xi0 xi0Var = new xi0(i);
        ((CRHHlzuh) wxsyefda7).wG8XtF(xi0Var.f6rOkeW, 0, i, false);
        return xi0Var.jFnKp() == i2;
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        if (j == 0 || this.l844Z == 1) {
            this.l844Z = 1;
            this.ul9uLJUM = 0;
        }
    }
}
