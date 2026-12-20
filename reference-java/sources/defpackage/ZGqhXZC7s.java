package defpackage;

/* loaded from: classes2.dex */
public final class ZGqhXZC7s implements A0HM74MYr {
    public int ADIKda;
    public int HFMOOd6dn;
    public wxsYeFdA7 ezDzCv6;
    public yuAHD l844Z;
    public long pCMOplmOO;
    public MLInfer_zvu5c ul9uLJUM;
    public eDfWaj whjgU;
    public final xi0 f6rOkeW = new xi0(16);
    public long AAWjF6fH = -1;
    public int UgSSdblux = 0;

    @Override // defpackage.A0HM74MYr
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        while (true) {
            int i = this.UgSSdblux;
            if (i == 0) {
                int i2 = this.ADIKda;
                xi0 xi0Var = this.f6rOkeW;
                if (i2 == 0) {
                    if (!wxsyefda7.u7AVZt5(xi0Var.f6rOkeW, 0, 8, true)) {
                        eDfWaj edfwaj = this.whjgU;
                        edfwaj.getClass();
                        edfwaj.UhKhm3qDn();
                        this.whjgU.EdgpIq(new jv67WtL(-9223372036854775807L, 0L));
                        this.UgSSdblux = 4;
                        return -1;
                    }
                    this.ADIKda = 8;
                    xi0Var.JDp16(0);
                    this.pCMOplmOO = xi0Var.vnhhF08tq();
                    this.HFMOOd6dn = xi0Var.whjgU();
                }
                long j = this.pCMOplmOO;
                if (j == 1) {
                    wxsyefda7.O6GpiiET(xi0Var.f6rOkeW, 8, 8);
                    this.ADIKda += 8;
                    j = xi0Var.AAWjF6fH();
                    this.pCMOplmOO = j;
                }
                if (this.HFMOOd6dn == 1836086884) {
                    long K9OlLG = wxsyefda7.K9OlLG();
                    this.AAWjF6fH = K9OlLG;
                    long j2 = this.ADIKda;
                    tSzwzO tszwzo = new tSzwzO(0L, K9OlLG - j2, -9223372036854775807L, K9OlLG, j - j2);
                    eDfWaj edfwaj2 = this.whjgU;
                    edfwaj2.getClass();
                    Y9v3dfF5 l844Z = edfwaj2.l844Z(1024, 4);
                    f32 f32Var = new f32();
                    f32Var.ul9uLJUM("image/heic");
                    f32Var.QVd7WzeM = new KQeVqO(tszwzo);
                    l844Z.l844Z(new i42(f32Var));
                    this.UgSSdblux = 2;
                } else {
                    this.UgSSdblux = 1;
                }
            } else if (i == 1) {
                wxsyefda7.v1apS((int) (this.pCMOplmOO - this.ADIKda));
                this.ADIKda = 0;
                this.UgSSdblux = 0;
            } else {
                if (i != 2) {
                    if (i != 3) {
                        return -1;
                    }
                    if (this.ul9uLJUM == null || wxsyefda7 != this.ezDzCv6) {
                        this.ezDzCv6 = wxsyefda7;
                        this.ul9uLJUM = new MLInfer_zvu5c(wxsyefda7, this.AAWjF6fH);
                    }
                    yuAHD yuahd = this.l844Z;
                    yuahd.getClass();
                    int HFMOOd6dn = yuahd.HFMOOd6dn(this.ul9uLJUM, bds4du);
                    if (HFMOOd6dn == 1) {
                        bds4du.ADIKda += this.AAWjF6fH;
                    }
                    return HFMOOd6dn;
                }
                if (this.l844Z == null) {
                    this.l844Z = new yuAHD(RqQtPn.HFMOOd6dn, 8);
                }
                MLInfer_zvu5c zvu5cVar = new MLInfer_zvu5c(wxsyefda7, this.AAWjF6fH);
                this.ul9uLJUM = zvu5cVar;
                if (this.l844Z.l844Z(zvu5cVar)) {
                    yuAHD yuahd2 = this.l844Z;
                    long j3 = this.AAWjF6fH;
                    eDfWaj edfwaj3 = this.whjgU;
                    edfwaj3.getClass();
                    yuahd2.UgSSdblux(new MLInfer_zvu5c(j3, edfwaj3));
                    this.UgSSdblux = 3;
                } else {
                    eDfWaj edfwaj4 = this.whjgU;
                    edfwaj4.getClass();
                    edfwaj4.UhKhm3qDn();
                    this.whjgU.EdgpIq(new jv67WtL(-9223372036854775807L, 0L));
                    this.UgSSdblux = 4;
                }
            }
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.whjgU = edfwaj;
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
        if (this.l844Z != null) {
            this.l844Z = null;
        }
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        return PoseTrack_qaKvrPKX.rDKpR1(wxsyefda7, true);
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        if (j != 0) {
            if (this.UgSSdblux == 3) {
                yuAHD yuahd = this.l844Z;
                yuahd.getClass();
                yuahd.pCMOplmOO(j, j2);
                return;
            }
            return;
        }
        this.UgSSdblux = 0;
        this.ADIKda = 0;
        this.AAWjF6fH = -1L;
        if (this.l844Z != null) {
            this.l844Z = null;
        }
    }
}
