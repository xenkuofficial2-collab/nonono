package defpackage;

/* loaded from: classes2.dex */
public final class EQvrkhdUE implements A0HM74MYr {
    public boolean ezDzCv6;
    public final FvKYDp f6rOkeW = new FvKYDp(null, 0, "audio/ac3", 0);
    public final xi0 whjgU = new xi0(2786);

    @Override // defpackage.A0HM74MYr
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        xi0 xi0Var = this.whjgU;
        int ADIKda = wxsyefda7.ADIKda(xi0Var.f6rOkeW, 0, 2786);
        if (ADIKda == -1) {
            return -1;
        }
        xi0Var.JDp16(0);
        xi0Var.YjE2wtb2(ADIKda);
        boolean Ads_z = this.ezDzCv6;
        FvKYDp fvKYDp = this.f6rOkeW;
        if (!Ads_z) {
            fvKYDp.wZgCypW = 0L;
            this.ezDzCv6 = true;
        }
        fvKYDp.whjgU(xi0Var);
        return 0;
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.f6rOkeW.l844Z(edfwaj, new SkK71T(Integer.MIN_VALUE, 0, 1));
        edfwaj.UhKhm3qDn();
        edfwaj.EdgpIq(new jv67WtL(-9223372036854775807L, 0L));
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        CRHHlzuh cRHHlzuh;
        int udFZ2CUi;
        xi0 xi0Var = new xi0(10);
        int i = 0;
        while (true) {
            cRHHlzuh = (CRHHlzuh) wxsyefda7;
            cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 0, 10, false);
            xi0Var.JDp16(0);
            if (xi0Var.nxY6Wnl() != 4801587) {
                break;
            }
            xi0Var.lfEweIeJ(3);
            int HFMOOd6dn = xi0Var.HFMOOd6dn();
            i += HFMOOd6dn + 10;
            cRHHlzuh.f6rOkeW(HFMOOd6dn, false);
        }
        cRHHlzuh.LyrUgTu = 0;
        cRHHlzuh.f6rOkeW(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 0, 6, false);
            xi0Var.JDp16(0);
            if (xi0Var.jFnKp() != 2935) {
                cRHHlzuh.LyrUgTu = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                cRHHlzuh.f6rOkeW(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = xi0Var.f6rOkeW;
                if (bArr.length < 6) {
                    udFZ2CUi = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    int i4 = (((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1;
                    udFZ2CUi = i4 + i4;
                } else {
                    byte Ads_b = bArr[4];
                    udFZ2CUi = EffectDef_P7QN3tBz.udFZ2CUi((Ads_b & 192) >> 6, Ads_b & 63);
                }
                if (udFZ2CUi == -1) {
                    break;
                }
                cRHHlzuh.f6rOkeW(udFZ2CUi - 6, false);
            }
        }
        return false;
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        this.ezDzCv6 = false;
        this.f6rOkeW.f6rOkeW();
    }
}
