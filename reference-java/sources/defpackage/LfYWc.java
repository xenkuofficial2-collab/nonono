package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class LfYWc implements A0HM74MYr {
    public boolean ezDzCv6;
    public eDfWaj f6rOkeW;
    public odUIEEg whjgU;

    /* JADX WARN: Removed duplicated region for block: B:57:0x016f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0170  */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        int i;
        xi0 xi0Var;
        byte[] bArr;
        this.f6rOkeW.getClass();
        if (this.whjgU == null) {
            if (!f6rOkeW(wxsyefda7)) {
                throw y.f6rOkeW(null, "Failed to determine bitstream type");
            }
            wxsyefda7.QVd7WzeM();
        }
        if (!this.ezDzCv6) {
            Y9v3dfF5 l844Z = this.f6rOkeW.l844Z(0, 1);
            this.f6rOkeW.UhKhm3qDn();
            odUIEEg oduieeg = this.whjgU;
            oduieeg.ezDzCv6 = this.f6rOkeW;
            oduieeg.whjgU = l844Z;
            oduieeg.f6rOkeW(true);
            this.ezDzCv6 = true;
        }
        odUIEEg oduieeg2 = this.whjgU;
        wJmQWKH wjmqwkh = oduieeg2.f6rOkeW;
        oduieeg2.whjgU.getClass();
        String str = to0.f6rOkeW;
        int i2 = oduieeg2.pCMOplmOO;
        if (i2 != 0) {
            if (i2 == 1) {
                wxsyefda7.v1apS((int) oduieeg2.UgSSdblux);
                oduieeg2.pCMOplmOO = 2;
                return 0;
            }
            if (i2 != 2) {
                return -1;
            }
            long l844Z2 = oduieeg2.ul9uLJUM.l844Z(wxsyefda7);
            if (l844Z2 >= 0) {
                bds4du.ADIKda = l844Z2;
                return 1;
            }
            if (l844Z2 < -1) {
                oduieeg2.ul9uLJUM(-(l844Z2 + 2));
            }
            if (!oduieeg2.ETXmI) {
                q9tsaq UgSSdblux = oduieeg2.ul9uLJUM.UgSSdblux();
                UgSSdblux.getClass();
                oduieeg2.ezDzCv6.EdgpIq(UgSSdblux);
                Y9v3dfF5 y9v3dfF5 = oduieeg2.whjgU;
                UgSSdblux.f6rOkeW();
                y9v3dfF5.getClass();
                oduieeg2.ETXmI = true;
            }
            if (oduieeg2.QVd7WzeM <= 0 && !wjmqwkh.f6rOkeW(wxsyefda7)) {
                oduieeg2.pCMOplmOO = 3;
                return -1;
            }
            oduieeg2.QVd7WzeM = 0L;
            xi0 xi0Var2 = (xi0) wjmqwkh.l844Z;
            long whjgU = oduieeg2.whjgU(xi0Var2);
            if (whjgU >= 0) {
                long j = oduieeg2.HFMOOd6dn;
                if (j + whjgU >= oduieeg2.l844Z) {
                    oduieeg2.whjgU.whjgU(xi0Var2.ezDzCv6, xi0Var2);
                    oduieeg2.whjgU.ul9uLJUM((j * 1000000) / oduieeg2.ADIKda, 1, xi0Var2.ezDzCv6, 0, null);
                    oduieeg2.l844Z = -1L;
                }
            }
            oduieeg2.HFMOOd6dn += whjgU;
            return 0;
        }
        while (true) {
            boolean f6rOkeW = wjmqwkh.f6rOkeW(wxsyefda7);
            xi0 xi0Var3 = (xi0) wjmqwkh.l844Z;
            if (!f6rOkeW) {
                oduieeg2.pCMOplmOO = 3;
                return -1;
            }
            long K9OlLG = wxsyefda7.K9OlLG();
            long j2 = oduieeg2.UgSSdblux;
            oduieeg2.QVd7WzeM = K9OlLG - j2;
            if (oduieeg2.ezDzCv6(xi0Var3, j2, oduieeg2.AAWjF6fH)) {
                oduieeg2.UgSSdblux = wxsyefda7.K9OlLG();
            } else {
                i42 i42Var = (i42) oduieeg2.AAWjF6fH.AAWjF6fH;
                oduieeg2.ADIKda = i42Var.IexGxNR;
                if (!oduieeg2.yzolvGg) {
                    oduieeg2.whjgU.l844Z(i42Var);
                    oduieeg2.yzolvGg = true;
                }
                uJBfz2bD ujbfz2bd = (uJBfz2bD) oduieeg2.AAWjF6fH.QVd7WzeM;
                if (ujbfz2bd != null) {
                    oduieeg2.ul9uLJUM = ujbfz2bd;
                } else {
                    if (wxsyefda7.qLct9R1Ik() != -1) {
                        AkGeg akGeg = (AkGeg) wjmqwkh.ul9uLJUM;
                        boolean Ads_z = (akGeg.f6rOkeW & 4) != 0;
                        i = 2;
                        long j3 = oduieeg2.UgSSdblux;
                        long qLct9R1Ik = wxsyefda7.qLct9R1Ik();
                        int i3 = akGeg.ul9uLJUM + akGeg.l844Z;
                        long j4 = akGeg.whjgU;
                        xi0Var = xi0Var3;
                        oduieeg2.ul9uLJUM = new AgH2zNhBE(oduieeg2, j3, qLct9R1Ik, i3, j4, Ads_z);
                        oduieeg2.pCMOplmOO = i;
                        bArr = xi0Var.f6rOkeW;
                        if (bArr.length != 65025) {
                            return 0;
                        }
                        xi0Var.nccOKIk2y(xi0Var.ezDzCv6, Arrays.copyOf(bArr, Math.max(65025, xi0Var.ezDzCv6)));
                        return 0;
                    }
                    oduieeg2.ul9uLJUM = new QU1NFV(22);
                }
                i = 2;
                xi0Var = xi0Var3;
                oduieeg2.pCMOplmOO = i;
                bArr = xi0Var.f6rOkeW;
                if (bArr.length != 65025) {
                }
            }
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.f6rOkeW = edfwaj;
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    public final boolean f6rOkeW(wxsYeFdA7 wxsyefda7) {
        AkGeg akGeg = new AkGeg();
        if (akGeg.whjgU(wxsyefda7, true) && (akGeg.f6rOkeW & 2) == 2) {
            int min = Math.min(akGeg.l844Z, 8);
            xi0 xi0Var = new xi0(min);
            wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, min);
            xi0Var.JDp16(0);
            if (xi0Var.wG8XtF() >= 5 && xi0Var.BeCsUfuE() == 127 && xi0Var.vnhhF08tq() == 1179402563) {
                this.whjgU = new dl2fKD5OG();
                return true;
            }
            xi0Var.JDp16(0);
            try {
                if (PoseTrack_HQZUzW.IexGxNR(1, xi0Var, true)) {
                    this.whjgU = new zFsOBfI();
                    return true;
                }
            } catch (y unused) {
            }
            xi0Var.JDp16(0);
            if (Ac9Jf.l844Z(xi0Var, Ac9Jf.wZgCypW)) {
                this.whjgU = new Ac9Jf();
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        try {
            return f6rOkeW(wxsyefda7);
        } catch (y unused) {
            return false;
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        odUIEEg oduieeg = this.whjgU;
        if (oduieeg != null) {
            wJmQWKH wjmqwkh = oduieeg.f6rOkeW;
            AkGeg akGeg = (AkGeg) wjmqwkh.ul9uLJUM;
            akGeg.f6rOkeW = 0;
            akGeg.whjgU = 0L;
            akGeg.ezDzCv6 = 0;
            akGeg.ul9uLJUM = 0;
            akGeg.l844Z = 0;
            ((xi0) wjmqwkh.l844Z).u7AVZt5(0);
            wjmqwkh.f6rOkeW = -1;
            wjmqwkh.ezDzCv6 = false;
            if (j == 0) {
                oduieeg.f6rOkeW(!oduieeg.ETXmI);
                return;
            }
            if (oduieeg.pCMOplmOO != 0) {
                long j3 = (oduieeg.ADIKda * j2) / 1000000;
                oduieeg.l844Z = j3;
                n54HmY39p n54hmy39p = oduieeg.ul9uLJUM;
                String str = to0.f6rOkeW;
                n54hmy39p.pCMOplmOO(j3);
                oduieeg.pCMOplmOO = 2;
            }
        }
    }
}
