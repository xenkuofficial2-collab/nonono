package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class CZPDjE implements A0HM74MYr {
    public int AAWjF6fH;
    public int ADIKda;
    public int ETXmI;
    public KQeVqO HFMOOd6dn;
    public SgkiyX QVd7WzeM;
    public Y9v3dfF5 l844Z;
    public mezNKc pCMOplmOO;
    public eDfWaj ul9uLJUM;
    public long yzolvGg;
    public final byte[] f6rOkeW = new byte[42];
    public final xi0 whjgU = new xi0(0, new byte[32768]);
    public final Bds4du ezDzCv6 = new Bds4du();
    public int UgSSdblux = 0;

    /* JADX WARN: Removed duplicated region for block: B:43:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0090  */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        mezNKc meznkc;
        int i;
        q9tsaq jv67wtl;
        long j;
        long j2;
        long j3;
        boolean Ads_z;
        long wZgCypW;
        long j4;
        int i2 = this.UgSSdblux;
        KQeVqO kQeVqO = null;
        if (i2 == 0) {
            wxsyefda7.QVd7WzeM();
            long yzolvGg = wxsyefda7.yzolvGg();
            KQeVqO oi1me3gJ = new gUgBW1mY(17).oi1me3gJ(wxsyefda7, null, 0);
            if (oi1me3gJ != null && oi1me3gJ.f6rOkeW.length != 0) {
                kQeVqO = oi1me3gJ;
            }
            wxsyefda7.v1apS((int) (wxsyefda7.yzolvGg() - yzolvGg));
            this.HFMOOd6dn = kQeVqO;
            this.UgSSdblux = 1;
            return 0;
        }
        byte[] bArr = this.f6rOkeW;
        if (i2 == 1) {
            wxsyefda7.kYyJL6z(bArr, 0, 42);
            wxsyefda7.QVd7WzeM();
            this.UgSSdblux = 2;
            return 0;
        }
        if (i2 == 2) {
            xi0 xi0Var = new xi0(4);
            wxsyefda7.O6GpiiET(xi0Var.f6rOkeW, 0, 4);
            if (xi0Var.vnhhF08tq() != 1716281667) {
                throw y.f6rOkeW(null, "Failed to read FLAC stream marker.");
            }
            this.UgSSdblux = 3;
            return 0;
        }
        if (i2 != 3) {
            long j5 = 0;
            if (i2 == 4) {
                wxsyefda7.QVd7WzeM();
                xi0 xi0Var2 = new xi0(2);
                wxsyefda7.kYyJL6z(xi0Var2.f6rOkeW, 0, 2);
                int jFnKp = xi0Var2.jFnKp();
                if ((jFnKp >> 2) != 16382) {
                    wxsyefda7.QVd7WzeM();
                    throw y.f6rOkeW(null, "First frame does not start with sync code.");
                }
                wxsyefda7.QVd7WzeM();
                this.AAWjF6fH = jFnKp;
                eDfWaj edfwaj = this.ul9uLJUM;
                String str = to0.f6rOkeW;
                long K9OlLG = wxsyefda7.K9OlLG();
                long qLct9R1Ik = wxsyefda7.qLct9R1Ik();
                mezNKc meznkc2 = this.pCMOplmOO;
                meznkc2.getClass();
                AssetMgmt_rZXh6A5 rzxh6a5 = meznkc2.QVd7WzeM;
                if (rzxh6a5 != null && ((long[]) rzxh6a5.ADIKda).length > 0) {
                    jv67wtl = new jv67WtL(meznkc2, K9OlLG, 0);
                    i = 0;
                } else if (qLct9R1Ik == -1 || meznkc2.AAWjF6fH <= 0) {
                    i = 0;
                    jv67wtl = new jv67WtL(meznkc2.f6rOkeW(), 0L);
                } else {
                    int i3 = this.AAWjF6fH;
                    int i4 = meznkc2.ezDzCv6;
                    g6 g6Var = new g6(19, meznkc2);
                    YMLCl yMLCl = new YMLCl(meznkc2, i3);
                    long f6rOkeW = meznkc2.f6rOkeW();
                    long j6 = meznkc2.AAWjF6fH;
                    int i5 = meznkc2.ul9uLJUM;
                    if (i5 > 0) {
                        i = 0;
                        j2 = ((i5 + i4) / 2) + 1;
                        j = j6;
                    } else {
                        i = 0;
                        int i6 = meznkc2.f6rOkeW;
                        long j7 = 4096;
                        if (i6 == meznkc2.whjgU && i6 > 0) {
                            j7 = i6;
                        }
                        j = j6;
                        j2 = 64 + (((j7 * meznkc2.HFMOOd6dn) * meznkc2.pCMOplmOO) / 8);
                    }
                    SgkiyX sgkiyX = new SgkiyX(g6Var, yMLCl, f6rOkeW, j, K9OlLG, qLct9R1Ik, j2, Math.max(6, i4));
                    this.QVd7WzeM = sgkiyX;
                    jv67wtl = sgkiyX.f6rOkeW;
                }
                edfwaj.EdgpIq(jv67wtl);
                this.UgSSdblux = 5;
                return i;
            }
            this.l844Z.getClass();
            mezNKc meznkc3 = this.pCMOplmOO;
            meznkc3.getClass();
            SgkiyX sgkiyX2 = this.QVd7WzeM;
            if (sgkiyX2 != null && sgkiyX2.ezDzCv6 != null) {
                return sgkiyX2.whjgU(wxsyefda7, bds4du);
            }
            if (this.yzolvGg == -1) {
                wxsyefda7.QVd7WzeM();
                wxsyefda7.rj2oTU(1);
                byte[] bArr2 = new byte[1];
                wxsyefda7.kYyJL6z(bArr2, 0, 1);
                int i7 = bArr2[0] & 1;
                boolean z2 = 1 == i7;
                wxsyefda7.rj2oTU(2);
                r10 = 1 != i7 ? 6 : 7;
                xi0 xi0Var3 = new xi0(r10);
                byte[] bArr3 = xi0Var3.f6rOkeW;
                int Ads_i8 = 0;
                while (Ads_i8 < r10) {
                    int nccOKIk2y = wxsyefda7.nccOKIk2y(bArr3, Ads_i8, r10 - Ads_i8);
                    if (nccOKIk2y == -1) {
                        break;
                    }
                    Ads_i8 += nccOKIk2y;
                }
                xi0Var3.YjE2wtb2(Ads_i8);
                wxsyefda7.QVd7WzeM();
                try {
                    wZgCypW = xi0Var3.wZgCypW();
                    if (!z2) {
                        wZgCypW *= meznkc3.whjgU;
                    }
                    j4 = meznkc3.AAWjF6fH;
                } catch (NumberFormatException unused) {
                }
                if (j4 == 0 || wZgCypW <= j4) {
                    j5 = wZgCypW;
                    if (r4) {
                        throw y.f6rOkeW(null, null);
                    }
                    this.yzolvGg = j5;
                }
                r4 = false;
                if (r4) {
                }
            } else {
                xi0 xi0Var4 = this.whjgU;
                int UI_i9 = xi0Var4.ezDzCv6;
                if (UI_i9 < 32768) {
                    int ADIKda = wxsyefda7.ADIKda(xi0Var4.f6rOkeW, UI_i9, 32768 - UI_i9);
                    r4 = ADIKda == -1;
                    if (!r4) {
                        xi0Var4.YjE2wtb2(UI_i9 + ADIKda);
                    } else if (xi0Var4.wG8XtF() == 0) {
                        long j8 = this.yzolvGg * 1000000;
                        mezNKc meznkc4 = this.pCMOplmOO;
                        String str2 = to0.f6rOkeW;
                        this.l844Z.ul9uLJUM(j8 / meznkc4.l844Z, 1, this.ETXmI, 0, null);
                        return -1;
                    }
                } else {
                    r4 = false;
                }
                int i10 = xi0Var4.whjgU;
                int i11 = this.ETXmI;
                int i12 = this.ADIKda;
                if (i11 < i12) {
                    xi0Var4.lfEweIeJ(Math.min(i12 - i11, xi0Var4.wG8XtF()));
                }
                this.pCMOplmOO.getClass();
                int i13 = xi0Var4.whjgU;
                while (true) {
                    int i14 = xi0Var4.ezDzCv6 - 16;
                    Bds4du bds4du2 = this.ezDzCv6;
                    if (i13 <= i14) {
                        xi0Var4.JDp16(i13);
                        if (PoseTrack_Ws70Ncn.wDcZsq(xi0Var4, this.pCMOplmOO, this.AAWjF6fH, bds4du2)) {
                            xi0Var4.JDp16(i13);
                            j3 = bds4du2.ADIKda;
                            break;
                        }
                        i13++;
                    } else {
                        if (r4) {
                            while (true) {
                                int i15 = xi0Var4.ezDzCv6;
                                if (i13 > i15 - this.ADIKda) {
                                    xi0Var4.JDp16(i15);
                                    break;
                                }
                                xi0Var4.JDp16(i13);
                                try {
                                    Ads_z = PoseTrack_Ws70Ncn.wDcZsq(xi0Var4, this.pCMOplmOO, this.AAWjF6fH, bds4du2);
                                } catch (IndexOutOfBoundsException unused2) {
                                    Ads_z = false;
                                }
                                if (xi0Var4.whjgU <= xi0Var4.ezDzCv6 && Ads_z) {
                                    xi0Var4.JDp16(i13);
                                    j3 = bds4du2.ADIKda;
                                    break;
                                }
                                i13++;
                            }
                        } else {
                            xi0Var4.JDp16(i13);
                        }
                        j3 = -1;
                    }
                }
                int i16 = xi0Var4.whjgU - i10;
                xi0Var4.JDp16(i10);
                this.l844Z.whjgU(i16, xi0Var4);
                int i17 = this.ETXmI + i16;
                this.ETXmI = i17;
                if (j3 != -1) {
                    long j9 = this.yzolvGg * 1000000;
                    mezNKc meznkc5 = this.pCMOplmOO;
                    String str3 = to0.f6rOkeW;
                    this.l844Z.ul9uLJUM(j9 / meznkc5.l844Z, 1, i17, 0, null);
                    this.ETXmI = 0;
                    this.yzolvGg = j3;
                }
                int length = xi0Var4.f6rOkeW.length - xi0Var4.ezDzCv6;
                if (xi0Var4.wG8XtF() < 16 && length < 16) {
                    int wG8XtF = xi0Var4.wG8XtF();
                    byte[] bArr4 = xi0Var4.f6rOkeW;
                    System.arraycopy(bArr4, xi0Var4.whjgU, bArr4, 0, wG8XtF);
                    xi0Var4.JDp16(0);
                    xi0Var4.YjE2wtb2(wG8XtF);
                }
            }
            return 0;
        }
        int i18 = 0;
        mezNKc meznkc6 = this.pCMOplmOO;
        while (true) {
            wxsyefda7.QVd7WzeM();
            byte[] bArr5 = new byte[4];
            tg0 tg0Var = new tg0(4, bArr5);
            int i19 = i18;
            wxsyefda7.kYyJL6z(bArr5, i19, 4);
            boolean HFMOOd6dn = tg0Var.HFMOOd6dn();
            int pCMOplmOO = tg0Var.pCMOplmOO(r10);
            int pCMOplmOO2 = tg0Var.pCMOplmOO(24) + 4;
            if (pCMOplmOO == 0) {
                byte[] bArr6 = new byte[38];
                wxsyefda7.O6GpiiET(bArr6, i19, 38);
                meznkc6 = new mezNKc(4, bArr6);
            } else {
                if (meznkc6 == null) {
                    Analytics_hLre3N.whjgU();
                    return i19;
                }
                KQeVqO kQeVqO2 = meznkc6.ETXmI;
                if (pCMOplmOO == 3) {
                    xi0 xi0Var5 = new xi0(pCMOplmOO2);
                    wxsyefda7.O6GpiiET(xi0Var5.f6rOkeW, i19, pCMOplmOO2);
                    meznkc = new mezNKc(meznkc6.f6rOkeW, meznkc6.whjgU, meznkc6.ezDzCv6, meznkc6.ul9uLJUM, meznkc6.l844Z, meznkc6.HFMOOd6dn, meznkc6.pCMOplmOO, meznkc6.AAWjF6fH, PoseTrack_hIZMnwM.JDp16(xi0Var5), meznkc6.ETXmI);
                } else if (pCMOplmOO == 4) {
                    xi0 xi0Var6 = new xi0(pCMOplmOO2);
                    wxsyefda7.O6GpiiET(xi0Var6.f6rOkeW, 0, pCMOplmOO2);
                    xi0Var6.lfEweIeJ(4);
                    KQeVqO f6rOkeW2 = OsEvye.f6rOkeW(Arrays.asList((String[]) PoseTrack_HQZUzW.Nz1TwXGk(xi0Var6, false, false).AAWjF6fH));
                    if (kQeVqO2 != null) {
                        f6rOkeW2 = kQeVqO2.whjgU(f6rOkeW2);
                    }
                    meznkc = new mezNKc(meznkc6.f6rOkeW, meznkc6.whjgU, meznkc6.ezDzCv6, meznkc6.ul9uLJUM, meznkc6.l844Z, meznkc6.HFMOOd6dn, meznkc6.pCMOplmOO, meznkc6.AAWjF6fH, meznkc6.QVd7WzeM, f6rOkeW2);
                } else if (pCMOplmOO == 6) {
                    xi0 xi0Var7 = new xi0(pCMOplmOO2);
                    wxsyefda7.O6GpiiET(xi0Var7.f6rOkeW, 0, pCMOplmOO2);
                    xi0Var7.lfEweIeJ(4);
                    KQeVqO kQeVqO3 = new KQeVqO(h41.VqSO4Lt(Lx7BU5.whjgU(xi0Var7)));
                    if (kQeVqO2 != null) {
                        kQeVqO3 = kQeVqO2.whjgU(kQeVqO3);
                    }
                    meznkc = new mezNKc(meznkc6.f6rOkeW, meznkc6.whjgU, meznkc6.ezDzCv6, meznkc6.ul9uLJUM, meznkc6.l844Z, meznkc6.HFMOOd6dn, meznkc6.pCMOplmOO, meznkc6.AAWjF6fH, meznkc6.QVd7WzeM, kQeVqO3);
                } else {
                    wxsyefda7.v1apS(pCMOplmOO2);
                }
                meznkc6 = meznkc;
            }
            String str4 = to0.f6rOkeW;
            this.pCMOplmOO = meznkc6;
            if (HFMOOd6dn) {
                this.ADIKda = Math.max(meznkc6.ezDzCv6, 6);
                i42 whjgU = this.pCMOplmOO.whjgU(bArr, this.HFMOOd6dn);
                Y9v3dfF5 y9v3dfF5 = this.l844Z;
                f32 f32Var = new f32(whjgU);
                f32Var.ul9uLJUM("audio/flac");
                y9v3dfF5.l844Z(new i42(f32Var));
                Y9v3dfF5 y9v3dfF52 = this.l844Z;
                this.pCMOplmOO.f6rOkeW();
                y9v3dfF52.getClass();
                this.UgSSdblux = 4;
                return 0;
            }
            r10 = 7;
            i18 = 0;
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.ul9uLJUM = edfwaj;
        this.l844Z = edfwaj.l844Z(0, 1);
        edfwaj.UhKhm3qDn();
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        KQeVqO oi1me3gJ = new gUgBW1mY(17).oi1me3gJ(wxsyefda7, PoseTrack_SidGeT8.ETXmI, 0);
        if (oi1me3gJ != null) {
            int length = oi1me3gJ.f6rOkeW.length;
        }
        xi0 xi0Var = new xi0(4);
        ((CRHHlzuh) wxsyefda7).wG8XtF(xi0Var.f6rOkeW, 0, 4, false);
        return xi0Var.vnhhF08tq() == 1716281667;
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        if (j == 0) {
            this.UgSSdblux = 0;
        } else {
            SgkiyX sgkiyX = this.QVd7WzeM;
            if (sgkiyX != null) {
                sgkiyX.f6rOkeW(j2);
            }
        }
        this.yzolvGg = j2 != 0 ? -1L : 0L;
        this.ETXmI = 0;
        this.whjgU.u7AVZt5(0);
    }
}
