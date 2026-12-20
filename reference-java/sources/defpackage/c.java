package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class c implements SEyNH {
    public int AAWjF6fH;
    public int ADIKda;
    public long ETXmI;
    public i42 HFMOOd6dn;
    public int K9OlLG;
    public int LyrUgTu;
    public int O6GpiiET;
    public int QVd7WzeM;
    public String UgSSdblux;
    public boolean VqSO4Lt;
    public final xi0 ezDzCv6;
    public final String f6rOkeW;
    public Y9v3dfF5 l844Z;
    public int pCMOplmOO;
    public long qLct9R1Ik;
    public long rGxYDgGQl;
    public int rj2oTU;
    public final tg0 ul9uLJUM;
    public String v1apS;
    public int wZgCypW;
    public final int whjgU;
    public boolean yzolvGg;

    public c(String str, int i) {
        this.f6rOkeW = str;
        this.whjgU = i;
        xi0 xi0Var = new xi0(1024);
        this.ezDzCv6 = xi0Var;
        byte[] bArr = xi0Var.f6rOkeW;
        this.ul9uLJUM = new tg0(bArr.length, bArr);
        this.ETXmI = -9223372036854775807L;
    }

    @Override // defpackage.SEyNH
    public final void f6rOkeW() {
        this.pCMOplmOO = 0;
        this.ETXmI = -9223372036854775807L;
        this.yzolvGg = false;
    }

    @Override // defpackage.SEyNH
    public final void l844Z(eDfWaj edfwaj, SkK71T skK71T) {
        skK71T.f6rOkeW();
        skK71T.whjgU();
        this.l844Z = edfwaj.l844Z(skK71T.ezDzCv6, 1);
        skK71T.whjgU();
        this.UgSSdblux = (String) skK71T.l844Z;
    }

    @Override // defpackage.SEyNH
    public final void ul9uLJUM(int i, long j) {
        this.ETXmI = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0199, code lost:
    
        if (r23.yzolvGg == false) goto L68;
     */
    @Override // defpackage.SEyNH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(xi0 xi0Var) {
        int pCMOplmOO;
        int i;
        int i2;
        boolean HFMOOd6dn;
        int i3;
        this.l844Z.getClass();
        while (xi0Var.wG8XtF() > 0) {
            int i4 = this.pCMOplmOO;
            if (i4 != 0) {
                int i5 = 2;
                if (i4 != 1) {
                    tg0 tg0Var = this.ul9uLJUM;
                    xi0 xi0Var2 = this.ezDzCv6;
                    if (i4 != 2) {
                        int min = Math.min(xi0Var.wG8XtF(), this.AAWjF6fH - this.ADIKda);
                        xi0Var.j8bBm6Bc(tg0Var.f6rOkeW, this.ADIKda, min);
                        int i6 = this.ADIKda + min;
                        this.ADIKda = i6;
                        if (i6 == this.AAWjF6fH) {
                            tg0Var.ul9uLJUM(0);
                            if (!tg0Var.HFMOOd6dn()) {
                                this.yzolvGg = true;
                                int pCMOplmOO2 = tg0Var.pCMOplmOO(1);
                                if (pCMOplmOO2 == 1) {
                                    i2 = tg0Var.pCMOplmOO(1);
                                    i = 1;
                                } else {
                                    i = pCMOplmOO2;
                                    i2 = 0;
                                }
                                this.LyrUgTu = i2;
                                if (i2 != 0) {
                                    throw y.f6rOkeW(null, null);
                                }
                                if (i == 1) {
                                    tg0Var.pCMOplmOO((tg0Var.pCMOplmOO(2) + 1) * 8);
                                    i = 1;
                                }
                                if (!tg0Var.HFMOOd6dn()) {
                                    throw y.f6rOkeW(null, null);
                                }
                                this.wZgCypW = tg0Var.pCMOplmOO(6);
                                int pCMOplmOO3 = tg0Var.pCMOplmOO(4);
                                int pCMOplmOO4 = tg0Var.pCMOplmOO(3);
                                if (pCMOplmOO3 != 0 || pCMOplmOO4 != 0) {
                                    throw y.f6rOkeW(null, null);
                                }
                                if (i == 0) {
                                    int i7 = (tg0Var.whjgU * 8) + tg0Var.ezDzCv6;
                                    int whjgU = tg0Var.whjgU();
                                    SPynTFN ABtCvv = AudioDecodeAAC_Merged.ABtCvv(tg0Var, true);
                                    this.v1apS = ABtCvv.f6rOkeW;
                                    this.rj2oTU = ABtCvv.whjgU;
                                    this.O6GpiiET = ABtCvv.ezDzCv6;
                                    int whjgU2 = whjgU - tg0Var.whjgU();
                                    tg0Var.ul9uLJUM(i7);
                                    byte[] bArr = new byte[(whjgU2 + 7) / 8];
                                    tg0Var.AAWjF6fH(whjgU2, bArr);
                                    f32 f32Var = new f32();
                                    f32Var.f6rOkeW = this.UgSSdblux;
                                    f32Var.ul9uLJUM("video/mp2t");
                                    f32Var.l844Z("audio/mp4a-latm");
                                    f32Var.AAWjF6fH = this.v1apS;
                                    f32Var.lfEweIeJ = this.O6GpiiET;
                                    f32Var.Nz1TwXGk = this.rj2oTU;
                                    f32Var.VqSO4Lt = Collections.singletonList(bArr);
                                    f32Var.ul9uLJUM = this.f6rOkeW;
                                    f32Var.UgSSdblux = this.whjgU;
                                    i42 i42Var = new i42(f32Var);
                                    if (!i42Var.equals(this.HFMOOd6dn)) {
                                        this.HFMOOd6dn = i42Var;
                                        this.rGxYDgGQl = 1024000000 / i42Var.IexGxNR;
                                        this.l844Z.l844Z(i42Var);
                                    }
                                } else {
                                    int whjgU3 = tg0Var.whjgU();
                                    SPynTFN ABtCvv2 = AudioDecodeAAC_Merged.ABtCvv(tg0Var, true);
                                    this.v1apS = ABtCvv2.f6rOkeW;
                                    this.rj2oTU = ABtCvv2.whjgU;
                                    this.O6GpiiET = ABtCvv2.ezDzCv6;
                                    tg0Var.UgSSdblux(tg0Var.pCMOplmOO((tg0Var.pCMOplmOO(2) + 1) * 8) - (whjgU3 - tg0Var.whjgU()));
                                }
                                int pCMOplmOO5 = tg0Var.pCMOplmOO(3);
                                this.K9OlLG = pCMOplmOO5;
                                if (pCMOplmOO5 == 0) {
                                    tg0Var.UgSSdblux(8);
                                } else if (pCMOplmOO5 == 1) {
                                    tg0Var.UgSSdblux(9);
                                } else if (pCMOplmOO5 == 3 || pCMOplmOO5 == 4 || pCMOplmOO5 == 5) {
                                    tg0Var.UgSSdblux(6);
                                } else {
                                    if (pCMOplmOO5 != 6 && pCMOplmOO5 != 7) {
                                        Analytics_xd5R7wH.ADIKda();
                                        return;
                                    }
                                    tg0Var.UgSSdblux(1);
                                }
                                boolean HFMOOd6dn2 = tg0Var.HFMOOd6dn();
                                this.VqSO4Lt = HFMOOd6dn2;
                                this.qLct9R1Ik = 0L;
                                if (HFMOOd6dn2) {
                                    if (i != 1) {
                                        do {
                                            HFMOOd6dn = tg0Var.HFMOOd6dn();
                                            this.qLct9R1Ik = (this.qLct9R1Ik << 8) + tg0Var.pCMOplmOO(8);
                                        } while (HFMOOd6dn);
                                    } else {
                                        this.qLct9R1Ik = tg0Var.pCMOplmOO((tg0Var.pCMOplmOO(2) + 1) * 8);
                                    }
                                }
                                if (tg0Var.HFMOOd6dn()) {
                                    tg0Var.UgSSdblux(8);
                                }
                            }
                            if (this.LyrUgTu != 0) {
                                throw y.f6rOkeW(null, null);
                            }
                            if (this.wZgCypW != 0) {
                                throw y.f6rOkeW(null, null);
                            }
                            if (this.K9OlLG != 0) {
                                throw y.f6rOkeW(null, null);
                            }
                            int Ads_i8 = 0;
                            do {
                                pCMOplmOO = tg0Var.pCMOplmOO(8);
                                Ads_i8 += pCMOplmOO;
                            } while (pCMOplmOO == 255);
                            int UI_i9 = (tg0Var.whjgU * 8) + tg0Var.ezDzCv6;
                            if ((UI_i9 & 7) == 0) {
                                xi0Var2.JDp16(UI_i9 >> 3);
                            } else {
                                tg0Var.AAWjF6fH(Ads_i8 * 8, xi0Var2.f6rOkeW);
                                xi0Var2.JDp16(0);
                            }
                            this.l844Z.whjgU(Ads_i8, xi0Var2);
                            PoseTrack_ATPsxy9L.QsFrG(this.ETXmI != -9223372036854775807L);
                            this.l844Z.ul9uLJUM(this.ETXmI, 1, Ads_i8, 0, null);
                            this.ETXmI += this.rGxYDgGQl;
                            if (this.VqSO4Lt) {
                                tg0Var.UgSSdblux((int) this.qLct9R1Ik);
                            }
                            this.pCMOplmOO = 0;
                        } else {
                            continue;
                        }
                    } else {
                        int BeCsUfuE = ((this.QVd7WzeM & (-225)) << 8) | xi0Var.BeCsUfuE();
                        this.AAWjF6fH = BeCsUfuE;
                        if (BeCsUfuE > xi0Var2.f6rOkeW.length) {
                            xi0Var2.u7AVZt5(BeCsUfuE);
                            byte[] bArr2 = xi0Var2.f6rOkeW;
                            int length = bArr2.length;
                            tg0Var.f6rOkeW = bArr2;
                            i3 = 0;
                            tg0Var.whjgU = 0;
                            tg0Var.ezDzCv6 = 0;
                            tg0Var.ul9uLJUM = length;
                        } else {
                            i3 = 0;
                        }
                        this.ADIKda = i3;
                        this.pCMOplmOO = 3;
                    }
                } else {
                    int BeCsUfuE2 = xi0Var.BeCsUfuE();
                    if ((BeCsUfuE2 & 224) == 224) {
                        this.QVd7WzeM = BeCsUfuE2;
                    } else if (BeCsUfuE2 != 86) {
                        i5 = 0;
                    }
                    this.pCMOplmOO = i5;
                }
            } else if (xi0Var.BeCsUfuE() == 86) {
                this.pCMOplmOO = 1;
            }
        }
    }
}
