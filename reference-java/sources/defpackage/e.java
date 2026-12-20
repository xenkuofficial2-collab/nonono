package defpackage;

/* loaded from: classes2.dex */
public final class e implements SEyNH {
    public boolean ADIKda;
    public int ETXmI;
    public int LyrUgTu;
    public boolean O6GpiiET;
    public int QVd7WzeM;
    public Y9v3dfF5 UgSSdblux;
    public String l844Z;
    public int rj2oTU;
    public int wZgCypW;
    public int ul9uLJUM = 0;
    public final xi0 f6rOkeW = new xi0(2, new byte[15]);
    public final tg0 whjgU = new tg0();
    public final xi0 ezDzCv6 = new xi0();
    public final OdyDGa K9OlLG = new OdyDGa();
    public int VqSO4Lt = -2147483647;
    public int qLct9R1Ik = -1;
    public long rGxYDgGQl = -1;
    public boolean AAWjF6fH = true;
    public boolean yzolvGg = true;
    public double HFMOOd6dn = -9.223372036854776E18d;
    public double pCMOplmOO = -9.223372036854776E18d;

    @Override // defpackage.SEyNH
    public final void f6rOkeW() {
        this.ul9uLJUM = 0;
        this.ETXmI = 0;
        this.f6rOkeW.u7AVZt5(2);
        this.LyrUgTu = 0;
        this.wZgCypW = 0;
        this.VqSO4Lt = -2147483647;
        this.qLct9R1Ik = -1;
        this.rj2oTU = 0;
        this.rGxYDgGQl = -1L;
        this.O6GpiiET = false;
        this.ADIKda = false;
        this.yzolvGg = true;
        this.AAWjF6fH = true;
        this.HFMOOd6dn = -9.223372036854776E18d;
        this.pCMOplmOO = -9.223372036854776E18d;
    }

    @Override // defpackage.SEyNH
    public final void l844Z(eDfWaj edfwaj, SkK71T skK71T) {
        skK71T.f6rOkeW();
        skK71T.whjgU();
        this.l844Z = (String) skK71T.l844Z;
        skK71T.whjgU();
        this.UgSSdblux = edfwaj.l844Z(skK71T.ezDzCv6, 1);
    }

    @Override // defpackage.SEyNH
    public final void ul9uLJUM(int i, long j) {
        this.QVd7WzeM = i;
        if (!this.AAWjF6fH && (this.wZgCypW != 0 || !this.yzolvGg)) {
            this.ADIKda = true;
        }
        if (j != -9223372036854775807L) {
            double d = j;
            if (this.ADIKda) {
                this.pCMOplmOO = d;
            } else {
                this.HFMOOd6dn = d;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x04cc A[SYNTHETIC] */
    @Override // defpackage.SEyNH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void whjgU(xi0 xi0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        char c;
        byte[] bArr;
        long j;
        long j2;
        char c2;
        int i6;
        char c3;
        long j3;
        this.UgSSdblux.getClass();
        while (xi0Var.wG8XtF() > 0) {
            int i7 = this.ul9uLJUM;
            int Ads_i8 = 8;
            int UI_i9 = 1;
            if (i7 != 0) {
                OdyDGa odyDGa = this.K9OlLG;
                xi0 xi0Var2 = this.ezDzCv6;
                if (i7 != 1) {
                    int i10 = odyDGa.AAWjF6fH;
                    if (i10 == 1 || i10 == 17) {
                        int i11 = xi0Var.whjgU;
                        int min = Math.min(xi0Var.wG8XtF(), xi0Var2.wG8XtF());
                        xi0Var.j8bBm6Bc(xi0Var2.f6rOkeW, xi0Var2.whjgU, min);
                        xi0Var2.lfEweIeJ(min);
                        xi0Var.JDp16(i11);
                    }
                    int min2 = Math.min(xi0Var.wG8XtF(), odyDGa.ETXmI - this.LyrUgTu);
                    this.UgSSdblux.whjgU(min2, xi0Var);
                    int i12 = this.LyrUgTu + min2;
                    this.LyrUgTu = i12;
                    if (i12 != odyDGa.ETXmI) {
                        continue;
                    } else {
                        int i13 = odyDGa.AAWjF6fH;
                        if (i13 == 1) {
                            byte[] bArr2 = xi0Var2.f6rOkeW;
                            tg0 tg0Var = new tg0(bArr2.length, bArr2);
                            int pCMOplmOO = tg0Var.pCMOplmOO(8);
                            char c4 = 5;
                            int pCMOplmOO2 = tg0Var.pCMOplmOO(5);
                            if (pCMOplmOO2 != 31) {
                                switch (pCMOplmOO2) {
                                    case 0:
                                        i4 = 96000;
                                        break;
                                    case 1:
                                        i4 = 88200;
                                        break;
                                    case 2:
                                        i4 = 64000;
                                        break;
                                    case 3:
                                        i4 = 48000;
                                        break;
                                    case 4:
                                        i4 = 44100;
                                        break;
                                    case 5:
                                        i4 = 32000;
                                        break;
                                    case 6:
                                        i4 = 24000;
                                        break;
                                    case 7:
                                        i4 = 22050;
                                        break;
                                    case 8:
                                        i4 = 16000;
                                        break;
                                    case 9:
                                        i4 = 12000;
                                        break;
                                    case 10:
                                        i4 = 11025;
                                        break;
                                    case 11:
                                        i4 = 8000;
                                        break;
                                    case 12:
                                        i4 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        StringBuilder sb = new StringBuilder(String.valueOf(pCMOplmOO2).length() + 32);
                                        sb.append("Unsupported sampling rate index ");
                                        sb.append(pCMOplmOO2);
                                        throw y.whjgU(sb.toString());
                                    case 15:
                                        i4 = 57600;
                                        break;
                                    case 16:
                                        i4 = 51200;
                                        break;
                                    case 17:
                                        i4 = 40000;
                                        break;
                                    case 18:
                                        i4 = 38400;
                                        break;
                                    case 19:
                                        i4 = 34150;
                                        break;
                                    case 20:
                                        i4 = 28800;
                                        break;
                                    case 21:
                                        i4 = 25600;
                                        break;
                                    case 22:
                                        i4 = 20000;
                                        break;
                                    case 23:
                                        i4 = 19200;
                                        break;
                                    case 24:
                                        i4 = 17075;
                                        break;
                                    case 25:
                                        i4 = 14400;
                                        break;
                                    case 26:
                                        i4 = 12800;
                                        break;
                                    case 27:
                                        i4 = 9600;
                                        break;
                                }
                            } else {
                                i4 = tg0Var.pCMOplmOO(24);
                            }
                            int pCMOplmOO3 = tg0Var.pCMOplmOO(3);
                            int i14 = 4;
                            if (pCMOplmOO3 == 0) {
                                i5 = 768;
                            } else if (pCMOplmOO3 == 1) {
                                i5 = 1024;
                            } else if (pCMOplmOO3 == 2 || pCMOplmOO3 == 3) {
                                i5 = 2048;
                            } else {
                                if (pCMOplmOO3 != 4) {
                                    StringBuilder sb2 = new StringBuilder(np0.ezDzCv6(pCMOplmOO3, 36));
                                    sb2.append("Unsupported coreSbrFrameLengthIndex ");
                                    sb2.append(pCMOplmOO3);
                                    throw y.whjgU(sb2.toString());
                                }
                                i5 = 4096;
                            }
                            int i15 = i5;
                            if (pCMOplmOO3 == 0 || pCMOplmOO3 == 1) {
                                c = 0;
                            } else if (pCMOplmOO3 == 2) {
                                c = 2;
                            } else if (pCMOplmOO3 == 3) {
                                c = 3;
                            } else {
                                if (pCMOplmOO3 != 4) {
                                    StringBuilder sb3 = new StringBuilder(np0.ezDzCv6(pCMOplmOO3, 36));
                                    sb3.append("Unsupported coreSbrFrameLengthIndex ");
                                    sb3.append(pCMOplmOO3);
                                    throw y.whjgU(sb3.toString());
                                }
                                c = 1;
                            }
                            tg0Var.UgSSdblux(2);
                            EffectDef_z3JbSK.LjzdkTaiR(tg0Var);
                            int pCMOplmOO4 = tg0Var.pCMOplmOO(5);
                            int i16 = 0;
                            int i17 = 0;
                            while (true) {
                                int i18 = UI_i9;
                                int i19 = 16;
                                if (i16 < pCMOplmOO4 + 1) {
                                    int pCMOplmOO5 = tg0Var.pCMOplmOO(3);
                                    i17 = EffectDef_z3JbSK.u7AVZt5(tg0Var, 5, 8, 16) + 1 + i17;
                                    if ((pCMOplmOO5 == 0 || pCMOplmOO5 == 2) && tg0Var.HFMOOd6dn()) {
                                        EffectDef_z3JbSK.LjzdkTaiR(tg0Var);
                                    }
                                    i16++;
                                    UI_i9 = i18;
                                } else {
                                    int u7AVZt5 = EffectDef_z3JbSK.u7AVZt5(tg0Var, 4, 8, 16) + 1;
                                    tg0Var.l844Z();
                                    int i20 = 0;
                                    while (true) {
                                        double d = 2.0d;
                                        if (i20 < u7AVZt5) {
                                            int pCMOplmOO6 = tg0Var.pCMOplmOO(2);
                                            if (pCMOplmOO6 == 0) {
                                                c2 = c4;
                                                tg0Var.UgSSdblux(3);
                                                if (tg0Var.HFMOOd6dn()) {
                                                    tg0Var.UgSSdblux(13);
                                                }
                                                if (c > 0) {
                                                    EffectDef_z3JbSK.kYyJL6z(tg0Var);
                                                }
                                            } else if (pCMOplmOO6 != i18) {
                                                if (pCMOplmOO6 == 3) {
                                                    EffectDef_z3JbSK.u7AVZt5(tg0Var, i14, Ads_i8, i19);
                                                    int u7AVZt52 = EffectDef_z3JbSK.u7AVZt5(tg0Var, i14, Ads_i8, i19);
                                                    if (tg0Var.HFMOOd6dn()) {
                                                        EffectDef_z3JbSK.u7AVZt5(tg0Var, Ads_i8, i19, 0);
                                                    }
                                                    tg0Var.l844Z();
                                                    if (u7AVZt52 > 0) {
                                                        tg0Var.UgSSdblux(u7AVZt52 * 8);
                                                    }
                                                }
                                                c2 = 5;
                                            } else {
                                                tg0Var.UgSSdblux(3);
                                                boolean HFMOOd6dn = tg0Var.HFMOOd6dn();
                                                if (HFMOOd6dn) {
                                                    tg0Var.UgSSdblux(13);
                                                }
                                                if (HFMOOd6dn) {
                                                    tg0Var.l844Z();
                                                }
                                                if (c > 0) {
                                                    EffectDef_z3JbSK.kYyJL6z(tg0Var);
                                                    i6 = tg0Var.pCMOplmOO(2);
                                                    c3 = c;
                                                } else {
                                                    i6 = 0;
                                                    c3 = 0;
                                                }
                                                if (i6 > 0) {
                                                    tg0Var.UgSSdblux(6);
                                                    int pCMOplmOO7 = tg0Var.pCMOplmOO(2);
                                                    tg0Var.UgSSdblux(i14);
                                                    c2 = 5;
                                                    if (tg0Var.HFMOOd6dn()) {
                                                        tg0Var.UgSSdblux(5);
                                                    }
                                                    if (i6 == 2 || i6 == 3) {
                                                        tg0Var.UgSSdblux(6);
                                                    }
                                                    if (pCMOplmOO7 == 2) {
                                                        tg0Var.l844Z();
                                                    }
                                                } else {
                                                    c2 = 5;
                                                }
                                                int floor = ((int) Math.floor(Math.log(i17 - 1) / Math.log(2.0d))) + 1;
                                                int pCMOplmOO8 = tg0Var.pCMOplmOO(2);
                                                if (pCMOplmOO8 > 0 && tg0Var.HFMOOd6dn()) {
                                                    tg0Var.UgSSdblux(floor);
                                                }
                                                if (tg0Var.HFMOOd6dn()) {
                                                    tg0Var.UgSSdblux(floor);
                                                }
                                                if (c3 == 0 && pCMOplmOO8 == 0) {
                                                    tg0Var.l844Z();
                                                }
                                            }
                                            i20++;
                                            c4 = c2;
                                            Ads_i8 = 8;
                                            i19 = 16;
                                            i14 = 4;
                                            i18 = 1;
                                        } else {
                                            if (tg0Var.HFMOOd6dn()) {
                                                int DataModel_i21 = 8;
                                                int u7AVZt53 = EffectDef_z3JbSK.u7AVZt5(tg0Var, 2, 4, 8) + 1;
                                                int i22 = 0;
                                                bArr = null;
                                                while (i22 < u7AVZt53) {
                                                    int u7AVZt54 = EffectDef_z3JbSK.u7AVZt5(tg0Var, 4, DataModel_i21, 16);
                                                    int u7AVZt55 = EffectDef_z3JbSK.u7AVZt5(tg0Var, 4, DataModel_i21, 16);
                                                    if (u7AVZt54 == 7) {
                                                        int pCMOplmOO9 = tg0Var.pCMOplmOO(4) + 1;
                                                        tg0Var.UgSSdblux(4);
                                                        byte[] bArr3 = new byte[pCMOplmOO9];
                                                        for (int i23 = 0; i23 < pCMOplmOO9; i23++) {
                                                            bArr3[i23] = (byte) tg0Var.pCMOplmOO(DataModel_i21);
                                                        }
                                                        bArr = bArr3;
                                                    } else {
                                                        tg0Var.UgSSdblux(u7AVZt55 * DataModel_i21);
                                                    }
                                                    i22++;
                                                    DataModel_i21 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (i4) {
                                                case 14700:
                                                case 16000:
                                                    d = 3.0d;
                                                    this.VqSO4Lt = (int) (i4 * d);
                                                    this.qLct9R1Ik = (int) (i15 * d);
                                                    j = this.rGxYDgGQl;
                                                    j2 = odyDGa.QVd7WzeM;
                                                    if (j != j2) {
                                                        this.rGxYDgGQl = j2;
                                                        String concat = pCMOplmOO != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(pCMOplmOO))) : "mhm1";
                                                        l51 qLct9R1Ik = (bArr == null || bArr.length <= 0) ? null : h41.qLct9R1Ik(to0.whjgU, bArr);
                                                        f32 f32Var = new f32();
                                                        f32Var.f6rOkeW = this.l844Z;
                                                        f32Var.ul9uLJUM("video/mp2t");
                                                        f32Var.l844Z("audio/mhm1");
                                                        f32Var.Nz1TwXGk = this.VqSO4Lt;
                                                        f32Var.AAWjF6fH = concat;
                                                        f32Var.VqSO4Lt = qLct9R1Ik;
                                                        this.UgSSdblux.l844Z(new i42(f32Var));
                                                    }
                                                    i2 = 1;
                                                    this.O6GpiiET = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.VqSO4Lt = (int) (i4 * d);
                                                    this.qLct9R1Ik = (int) (i15 * d);
                                                    j = this.rGxYDgGQl;
                                                    j2 = odyDGa.QVd7WzeM;
                                                    if (j != j2) {
                                                    }
                                                    i2 = 1;
                                                    this.O6GpiiET = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d = 1.5d;
                                                    this.VqSO4Lt = (int) (i4 * d);
                                                    this.qLct9R1Ik = (int) (i15 * d);
                                                    j = this.rGxYDgGQl;
                                                    j2 = odyDGa.QVd7WzeM;
                                                    if (j != j2) {
                                                    }
                                                    i2 = 1;
                                                    this.O6GpiiET = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d = 1.0d;
                                                    this.VqSO4Lt = (int) (i4 * d);
                                                    this.qLct9R1Ik = (int) (i15 * d);
                                                    j = this.rGxYDgGQl;
                                                    j2 = odyDGa.QVd7WzeM;
                                                    if (j != j2) {
                                                    }
                                                    i2 = 1;
                                                    this.O6GpiiET = true;
                                                    break;
                                                default:
                                                    StringBuilder sb4 = new StringBuilder(String.valueOf(i4).length() + 26);
                                                    sb4.append("Unsupported sampling rate ");
                                                    sb4.append(i4);
                                                    throw y.whjgU(sb4.toString());
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i13 == 17) {
                                byte[] bArr4 = xi0Var2.f6rOkeW;
                                tg0 tg0Var2 = new tg0(bArr4.length, bArr4);
                                if (tg0Var2.HFMOOd6dn()) {
                                    tg0Var2.UgSSdblux(2);
                                    i3 = tg0Var2.pCMOplmOO(13);
                                } else {
                                    i3 = 0;
                                }
                                this.rj2oTU = i3;
                            } else if (i13 == 2) {
                                if (this.O6GpiiET) {
                                    this.AAWjF6fH = false;
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                int i24 = this.qLct9R1Ik - this.rj2oTU;
                                double d2 = this.VqSO4Lt;
                                long round = Math.round(this.HFMOOd6dn);
                                if (this.ADIKda) {
                                    this.ADIKda = false;
                                    this.HFMOOd6dn = this.pCMOplmOO;
                                } else {
                                    this.HFMOOd6dn += (i24 * 1000000.0d) / d2;
                                }
                                this.UgSSdblux.ul9uLJUM(round, i, this.wZgCypW, 0, null);
                                this.O6GpiiET = false;
                                this.rj2oTU = 0;
                                this.wZgCypW = 0;
                            }
                            i2 = 1;
                        }
                        this.ul9uLJUM = i2;
                    }
                } else {
                    int wG8XtF = xi0Var.wG8XtF();
                    xi0 xi0Var3 = this.f6rOkeW;
                    int min3 = Math.min(wG8XtF, xi0Var3.wG8XtF());
                    xi0Var.j8bBm6Bc(xi0Var3.f6rOkeW, xi0Var3.whjgU, min3);
                    xi0Var3.lfEweIeJ(min3);
                    if (xi0Var3.wG8XtF() == 0) {
                        int i25 = xi0Var3.ezDzCv6;
                        byte[] bArr5 = xi0Var3.f6rOkeW;
                        tg0 tg0Var3 = this.whjgU;
                        tg0Var3.f6rOkeW = bArr5;
                        tg0Var3.whjgU = 0;
                        tg0Var3.ezDzCv6 = 0;
                        tg0Var3.ul9uLJUM = i25;
                        tg0Var3.ezDzCv6();
                        int u7AVZt56 = EffectDef_z3JbSK.u7AVZt5(tg0Var3, 3, 8, 8);
                        odyDGa.AAWjF6fH = u7AVZt56;
                        if (u7AVZt56 != -1) {
                            PoseTrack_ATPsxy9L.IexGxNR(Math.max(Math.max(2, 8), 32) <= 63);
                            Math.addExact(Math.addExact(3L, 255L), 4294967296L);
                            if (tg0Var3.whjgU() >= 2) {
                                long ADIKda = tg0Var3.ADIKda(2);
                                if (ADIKda == 3) {
                                    if (tg0Var3.whjgU() >= 8) {
                                        long ADIKda2 = tg0Var3.ADIKda(8);
                                        long j4 = ADIKda2 + 3;
                                        if (ADIKda2 != 255) {
                                            ADIKda = j4;
                                        } else if (tg0Var3.whjgU() >= 32) {
                                            ADIKda = tg0Var3.ADIKda(32) + j4;
                                        }
                                    }
                                }
                                j3 = ADIKda;
                                odyDGa.QVd7WzeM = j3;
                                if (j3 != -1) {
                                    if (j3 > 16) {
                                        StringBuilder sb5 = new StringBuilder(String.valueOf(j3).length() + 49);
                                        sb5.append("Contains sub-stream with an invalid packet label ");
                                        sb5.append(j3);
                                        throw y.whjgU(sb5.toString());
                                    }
                                    if (j3 == 0) {
                                        int i26 = odyDGa.AAWjF6fH;
                                        if (i26 == 1) {
                                            throw y.f6rOkeW(null, "Mpegh3daConfig packet with invalid packet label 0");
                                        }
                                        if (i26 == 2) {
                                            throw y.f6rOkeW(null, "Mpegh3daFrame packet with invalid packet label 0");
                                        }
                                        if (i26 == 17) {
                                            throw y.f6rOkeW(null, "AudioTruncation packet with invalid packet label 0");
                                        }
                                    }
                                    int u7AVZt57 = EffectDef_z3JbSK.u7AVZt5(tg0Var3, 11, 24, 24);
                                    odyDGa.ETXmI = u7AVZt57;
                                    if (u7AVZt57 != -1) {
                                        this.LyrUgTu = 0;
                                        this.wZgCypW = u7AVZt57 + i25 + this.wZgCypW;
                                        xi0Var3.JDp16(0);
                                        this.UgSSdblux.whjgU(xi0Var3.ezDzCv6, xi0Var3);
                                        xi0Var3.u7AVZt5(2);
                                        xi0Var2.u7AVZt5(odyDGa.ETXmI);
                                        this.yzolvGg = true;
                                        this.ul9uLJUM = 2;
                                    }
                                }
                            }
                            j3 = -1;
                            odyDGa.QVd7WzeM = j3;
                            if (j3 != -1) {
                            }
                        }
                        int i27 = xi0Var3.ezDzCv6;
                        if (i27 < 15) {
                            xi0Var3.YjE2wtb2(i27 + 1);
                        }
                    }
                    this.yzolvGg = false;
                }
            } else {
                int i28 = this.QVd7WzeM;
                if ((i28 & 2) == 0) {
                    xi0Var.JDp16(xi0Var.ezDzCv6);
                } else {
                    if ((i28 & 4) == 0) {
                        while (xi0Var.wG8XtF() > 0) {
                            int i29 = this.ETXmI << 8;
                            this.ETXmI = i29;
                            int BeCsUfuE = i29 | xi0Var.BeCsUfuE();
                            this.ETXmI = BeCsUfuE;
                            if ((BeCsUfuE & 16777215) == 12583333) {
                                xi0Var.JDp16(xi0Var.whjgU - 3);
                                this.ETXmI = 0;
                            }
                        }
                    }
                    this.ul9uLJUM = 1;
                }
            }
        }
    }
}
