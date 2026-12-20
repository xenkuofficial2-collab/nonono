package defpackage;

import java.util.Arrays;
import java.util.Collections;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class ur9DsFD implements SEyNH {
    public static final byte[] kYyJL6z = {73, 68, 51};
    public Y9v3dfF5 ADIKda;
    public String HFMOOd6dn;
    public long LjzdkTaiR;
    public boolean LyrUgTu;
    public final String UgSSdblux;
    public int VqSO4Lt;
    public final boolean f6rOkeW;
    public final int l844Z;
    public Y9v3dfF5 pCMOplmOO;
    public boolean qLct9R1Ik;
    public int rGxYDgGQl;
    public final String ul9uLJUM;
    public Y9v3dfF5 v1apS;
    public boolean yzolvGg;
    public final tg0 whjgU = new tg0(7, new byte[7]);
    public final xi0 ezDzCv6 = new xi0(Arrays.copyOf(kYyJL6z, 10));
    public int wZgCypW = -1;
    public int K9OlLG = -1;
    public long rj2oTU = -9223372036854775807L;
    public long O6GpiiET = -9223372036854775807L;
    public int AAWjF6fH = 0;
    public int QVd7WzeM = 0;
    public int ETXmI = 256;

    public ur9DsFD(int i, String str, String str2, boolean Ads_z) {
        this.f6rOkeW = Ads_z;
        this.ul9uLJUM = str;
        this.l844Z = i;
        this.UgSSdblux = str2;
    }

    @Override // defpackage.SEyNH
    public final void f6rOkeW() {
        this.O6GpiiET = -9223372036854775807L;
        this.LyrUgTu = false;
        this.AAWjF6fH = 0;
        this.QVd7WzeM = 0;
        this.ETXmI = 256;
    }

    @Override // defpackage.SEyNH
    public final void l844Z(eDfWaj edfwaj, SkK71T skK71T) {
        skK71T.f6rOkeW();
        skK71T.whjgU();
        this.HFMOOd6dn = (String) skK71T.l844Z;
        skK71T.whjgU();
        Y9v3dfF5 l844Z = edfwaj.l844Z(skK71T.ezDzCv6, 1);
        this.pCMOplmOO = l844Z;
        this.v1apS = l844Z;
        if (!this.f6rOkeW) {
            this.ADIKda = new pq0Rv();
            return;
        }
        skK71T.f6rOkeW();
        skK71T.whjgU();
        Y9v3dfF5 l844Z2 = edfwaj.l844Z(skK71T.ezDzCv6, 5);
        this.ADIKda = l844Z2;
        f32 f32Var = new f32();
        skK71T.whjgU();
        f32Var.f6rOkeW = (String) skK71T.l844Z;
        f32Var.ul9uLJUM(this.UgSSdblux);
        f32Var.l844Z("application/id3");
        l844Z2.l844Z(new i42(f32Var));
    }

    @Override // defpackage.SEyNH
    public final void ul9uLJUM(int i, long j) {
        this.O6GpiiET = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x021f, code lost:
    
        r19 = r13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0313 A[SYNTHETIC] */
    @Override // defpackage.SEyNH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(xi0 xi0Var) {
        int i;
        int i2;
        byte Ads_b;
        char c;
        int i3;
        int i4;
        char c2;
        int i5;
        char c3;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        this.pCMOplmOO.getClass();
        String str = to0.f6rOkeW;
        while (xi0Var.wG8XtF() > 0) {
            int i10 = this.AAWjF6fH;
            xi0 xi0Var2 = this.ezDzCv6;
            tg0 tg0Var = this.whjgU;
            char c4 = 65535;
            int i11 = 4;
            int i12 = 3;
            int i13 = 0;
            int i14 = 1;
            if (i10 == 0) {
                byte[] bArr = xi0Var.f6rOkeW;
                int i15 = xi0Var.whjgU;
                int i16 = xi0Var.ezDzCv6;
                while (true) {
                    if (i15 >= i16) {
                        xi0Var.JDp16(i15);
                        break;
                    }
                    i = i15 + 1;
                    i2 = i12;
                    Ads_b = bArr[i15];
                    int i17 = Ads_b & 255;
                    if (this.ETXmI != 512 || (((((byte) i17) & 255 ? 1 : 0) | 65280 ? 1 : 0) & 65526) != 65520) {
                        c = c4;
                    } else {
                        if (this.LyrUgTu) {
                            break;
                        }
                        int i18 = i15 - 1;
                        xi0Var.JDp16(i15);
                        byte[] bArr2 = tg0Var.f6rOkeW;
                        if (xi0Var.wG8XtF() < i14) {
                            i3 = i14;
                        } else {
                            xi0Var.j8bBm6Bc(bArr2, i13, i14);
                            tg0Var.ul9uLJUM(i11);
                            int pCMOplmOO = tg0Var.pCMOplmOO(i14);
                            int i19 = this.wZgCypW;
                            if (i19 == -1 || pCMOplmOO == i19) {
                                if (this.K9OlLG != -1) {
                                    byte[] bArr3 = tg0Var.f6rOkeW;
                                    if (xi0Var.wG8XtF() < i14) {
                                        break;
                                    }
                                    xi0Var.j8bBm6Bc(bArr3, i13, i14);
                                    tg0Var.ul9uLJUM(2);
                                    UI_i9 = 4;
                                    Ads_i8 = i14;
                                    if (tg0Var.pCMOplmOO(4) == this.K9OlLG) {
                                        xi0Var.JDp16(i);
                                    } else {
                                        i3 = Ads_i8;
                                    }
                                } else {
                                    Ads_i8 = i14;
                                    UI_i9 = 4;
                                }
                                byte[] bArr4 = tg0Var.f6rOkeW;
                                if (xi0Var.wG8XtF() < UI_i9) {
                                    break;
                                }
                                xi0Var.j8bBm6Bc(bArr4, i13, UI_i9);
                                tg0Var.ul9uLJUM(14);
                                int pCMOplmOO2 = tg0Var.pCMOplmOO(13);
                                if (pCMOplmOO2 >= 7) {
                                    byte[] bArr5 = xi0Var.f6rOkeW;
                                    int i20 = xi0Var.ezDzCv6;
                                    int DataModel_i21 = i18 + pCMOplmOO2;
                                    if (DataModel_i21 >= i20) {
                                        break;
                                    }
                                    byte b2 = bArr5[DataModel_i21];
                                    c = 65535;
                                    if (b2 != -1) {
                                        if (b2 == 73) {
                                            int i22 = DataModel_i21 + 1;
                                            if (i22 == i20) {
                                                break;
                                            }
                                            if (bArr5[i22] == 68) {
                                                int i23 = DataModel_i21 + 2;
                                                if (i23 == i20) {
                                                    break;
                                                } else if (bArr5[i23] == 51) {
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        int i24 = DataModel_i21 + 1;
                                        if (i24 == i20) {
                                            break;
                                        }
                                        byte b3 = bArr5[i24];
                                        if ((((b3 & 255 ? 1 : 0) | 65280 ? 1 : 0) & 65526) == 65520 && ((b3 & 8) >> 3) == pCMOplmOO) {
                                            break;
                                        }
                                    }
                                } else {
                                    c = 65535;
                                }
                                i3 = Ads_i8;
                                int i25 = this.ETXmI;
                                i4 = i17 | i25;
                                if (i4 == 329) {
                                    c2 = 256;
                                    i5 = 3;
                                    c3 = 2;
                                    i6 = 0;
                                    i7 = 768;
                                } else if (i4 == 511) {
                                    c2 = 256;
                                    i5 = 3;
                                    c3 = 2;
                                    i6 = 0;
                                    i7 = 512;
                                } else if (i4 == 836) {
                                    c2 = 256;
                                    i5 = 3;
                                    c3 = 2;
                                    i6 = 0;
                                    i7 = 1024;
                                } else {
                                    if (i4 == 1075) {
                                        this.AAWjF6fH = 2;
                                        this.QVd7WzeM = 3;
                                        this.rGxYDgGQl = 0;
                                        xi0Var2.JDp16(0);
                                        xi0Var.JDp16(i);
                                        break;
                                    }
                                    c2 = 256;
                                    if (i25 != 256) {
                                        this.ETXmI = 256;
                                        i14 = i3;
                                        c4 = c;
                                        i11 = 4;
                                        i12 = 3;
                                        i13 = 0;
                                    } else {
                                        i5 = 3;
                                        c3 = 2;
                                        i6 = 0;
                                        int i26 = i6;
                                        i12 = i5;
                                        c4 = c;
                                        i13 = i26;
                                        i15 = i;
                                        i14 = i3;
                                        i11 = 4;
                                    }
                                }
                                this.ETXmI = i7;
                                int i262 = i6;
                                i12 = i5;
                                c4 = c;
                                i13 = i262;
                                i15 = i;
                                i14 = i3;
                                i11 = 4;
                            } else {
                                c = 65535;
                            }
                        }
                        c = 65535;
                        int i252 = this.ETXmI;
                        i4 = i17 | i252;
                        if (i4 == 329) {
                        }
                        this.ETXmI = i7;
                        int i2622 = i6;
                        i12 = i5;
                        c4 = c;
                        i13 = i2622;
                        i15 = i;
                        i14 = i3;
                        i11 = 4;
                    }
                    i3 = i14;
                    int i2522 = this.ETXmI;
                    i4 = i17 | i2522;
                    if (i4 == 329) {
                    }
                    this.ETXmI = i7;
                    int i26222 = i6;
                    i12 = i5;
                    c4 = c;
                    i13 = i26222;
                    i15 = i;
                    i14 = i3;
                    i11 = 4;
                }
                this.VqSO4Lt = (Ads_b & 8) >> 3;
                int i27 = Ads_i8;
                this.yzolvGg = i27 != ((Ads_b & 1) ^ 1) ? 0 : i27;
                if (this.LyrUgTu) {
                    this.AAWjF6fH = i2;
                    this.QVd7WzeM = 0;
                } else {
                    this.AAWjF6fH = i27;
                    this.QVd7WzeM = 0;
                }
                xi0Var.JDp16(i);
            } else if (i10 != 1) {
                if (i10 == 2) {
                    byte[] bArr6 = xi0Var2.f6rOkeW;
                    int min = Math.min(xi0Var.wG8XtF(), 10 - this.QVd7WzeM);
                    xi0Var.j8bBm6Bc(bArr6, this.QVd7WzeM, min);
                    int i28 = this.QVd7WzeM + min;
                    this.QVd7WzeM = i28;
                    if (i28 == 10) {
                        this.ADIKda.whjgU(10, xi0Var2);
                        xi0Var2.JDp16(6);
                        Y9v3dfF5 y9v3dfF5 = this.ADIKda;
                        int HFMOOd6dn = xi0Var2.HFMOOd6dn() + 10;
                        this.AAWjF6fH = 4;
                        this.QVd7WzeM = 10;
                        this.v1apS = y9v3dfF5;
                        this.LjzdkTaiR = 0L;
                        this.rGxYDgGQl = HFMOOd6dn;
                    }
                } else if (i10 != 3) {
                    int min2 = Math.min(xi0Var.wG8XtF(), this.rGxYDgGQl - this.QVd7WzeM);
                    this.v1apS.whjgU(min2, xi0Var);
                    int i29 = this.QVd7WzeM + min2;
                    this.QVd7WzeM = i29;
                    if (i29 == this.rGxYDgGQl) {
                        PoseTrack_ATPsxy9L.QsFrG(this.O6GpiiET != -9223372036854775807L);
                        this.v1apS.ul9uLJUM(this.O6GpiiET, 1, this.rGxYDgGQl, 0, null);
                        this.O6GpiiET += this.LjzdkTaiR;
                        this.AAWjF6fH = 0;
                        this.QVd7WzeM = 0;
                        this.ETXmI = 256;
                    }
                } else {
                    int i30 = true != this.yzolvGg ? 5 : 7;
                    byte[] bArr7 = tg0Var.f6rOkeW;
                    int min3 = Math.min(xi0Var.wG8XtF(), i30 - this.QVd7WzeM);
                    xi0Var.j8bBm6Bc(bArr7, this.QVd7WzeM, min3);
                    int i31 = this.QVd7WzeM + min3;
                    this.QVd7WzeM = i31;
                    if (i31 == i30) {
                        tg0Var.ul9uLJUM(0);
                        if (this.qLct9R1Ik) {
                            tg0Var.UgSSdblux(10);
                        } else {
                            int pCMOplmOO3 = tg0Var.pCMOplmOO(2) + 1;
                            if (pCMOplmOO3 != 2) {
                                StringBuilder sb = new StringBuilder(String.valueOf(pCMOplmOO3).length() + 50);
                                sb.append("Detected audio object type: ");
                                sb.append(pCMOplmOO3);
                                sb.append(", but assuming AAC LC.");
                                EffectDef_ZbzY8.EdgpIq(sb.toString());
                            }
                            tg0Var.UgSSdblux(5);
                            int pCMOplmOO4 = tg0Var.pCMOplmOO(3);
                            int i32 = this.K9OlLG;
                            byte[] bArr8 = {(byte) (((i32 >> 1) & 7) | 16), (byte) (((pCMOplmOO4 << 3) & 120) | ((i32 << 7) & Token.CATCH))};
                            SPynTFN ABtCvv = AudioDecodeAAC_Merged.ABtCvv(new tg0(2, bArr8), false);
                            f32 f32Var = new f32();
                            f32Var.f6rOkeW = this.HFMOOd6dn;
                            f32Var.ul9uLJUM(this.UgSSdblux);
                            f32Var.l844Z("audio/mp4a-latm");
                            f32Var.AAWjF6fH = ABtCvv.f6rOkeW;
                            f32Var.lfEweIeJ = ABtCvv.ezDzCv6;
                            f32Var.Nz1TwXGk = ABtCvv.whjgU;
                            f32Var.VqSO4Lt = Collections.singletonList(bArr8);
                            f32Var.ul9uLJUM = this.ul9uLJUM;
                            f32Var.UgSSdblux = this.l844Z;
                            i42 i42Var = new i42(f32Var);
                            this.rj2oTU = 1024000000 / i42Var.IexGxNR;
                            this.pCMOplmOO.l844Z(i42Var);
                            this.qLct9R1Ik = true;
                        }
                        tg0Var.UgSSdblux(4);
                        int pCMOplmOO5 = tg0Var.pCMOplmOO(13);
                        int i33 = pCMOplmOO5 - 7;
                        if (this.yzolvGg) {
                            i33 = pCMOplmOO5 - 9;
                        }
                        Y9v3dfF5 y9v3dfF52 = this.pCMOplmOO;
                        long j = this.rj2oTU;
                        this.AAWjF6fH = 4;
                        this.QVd7WzeM = 0;
                        this.v1apS = y9v3dfF52;
                        this.LjzdkTaiR = j;
                        this.rGxYDgGQl = i33;
                    }
                }
            } else if (xi0Var.wG8XtF() != 0) {
                tg0Var.f6rOkeW[0] = xi0Var.f6rOkeW[xi0Var.whjgU];
                tg0Var.ul9uLJUM(2);
                int pCMOplmOO6 = tg0Var.pCMOplmOO(4);
                int i34 = this.K9OlLG;
                if (i34 == -1 || pCMOplmOO6 == i34) {
                    if (!this.LyrUgTu) {
                        this.LyrUgTu = true;
                        this.wZgCypW = this.VqSO4Lt;
                        this.K9OlLG = pCMOplmOO6;
                    }
                    this.AAWjF6fH = 3;
                    this.QVd7WzeM = 0;
                } else {
                    this.LyrUgTu = false;
                    this.AAWjF6fH = 0;
                    this.QVd7WzeM = 0;
                    this.ETXmI = 256;
                }
            }
        }
    }
}
