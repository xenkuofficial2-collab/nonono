package defpackage;

import java.math.RoundingMode;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class rSGnTOZg implements SEyNH {
    public int AAWjF6fH;
    public int ADIKda;
    public long ETXmI;
    public Y9v3dfF5 HFMOOd6dn;
    public int K9OlLG;
    public boolean LjzdkTaiR;
    public int LyrUgTu;
    public int QVd7WzeM;
    public String UgSSdblux;
    public final String ezDzCv6;
    public final xi0 f6rOkeW;
    public boolean rj2oTU;
    public final int ul9uLJUM;
    public boolean v1apS;
    public int wZgCypW;
    public i42 yzolvGg;
    public int pCMOplmOO = 0;
    public long rGxYDgGQl = -9223372036854775807L;
    public long O6GpiiET = -9223372036854775807L;
    public final AtomicInteger whjgU = new AtomicInteger();
    public int VqSO4Lt = -1;
    public int qLct9R1Ik = -1;
    public final String l844Z = "video/mp2t";

    public rSGnTOZg(String str, int i, int i2) {
        this.f6rOkeW = new xi0(new byte[i2]);
        this.ezDzCv6 = str;
        this.ul9uLJUM = i;
    }

    public final void HFMOOd6dn(int i) {
        byte[] bArr = this.f6rOkeW.f6rOkeW;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.ADIKda = 4;
    }

    public final boolean UgSSdblux(xi0 xi0Var, byte[] bArr, int i) {
        int min = Math.min(xi0Var.wG8XtF(), i - this.ADIKda);
        xi0Var.j8bBm6Bc(bArr, this.ADIKda, min);
        int i2 = this.ADIKda + min;
        this.ADIKda = i2;
        return i2 == i;
    }

    @Override // defpackage.SEyNH
    public final void f6rOkeW() {
        this.pCMOplmOO = 0;
        this.ADIKda = 0;
        this.QVd7WzeM = 0;
        this.AAWjF6fH = 0;
        this.wZgCypW = 0;
        this.rGxYDgGQl = -9223372036854775807L;
        this.O6GpiiET = -9223372036854775807L;
        this.whjgU.set(0);
        this.rj2oTU = false;
        this.LjzdkTaiR = this.v1apS;
    }

    @Override // defpackage.SEyNH
    public final void l844Z(eDfWaj edfwaj, SkK71T skK71T) {
        skK71T.f6rOkeW();
        skK71T.whjgU();
        this.UgSSdblux = (String) skK71T.l844Z;
        skK71T.whjgU();
        this.HFMOOd6dn = edfwaj.l844Z(skK71T.ezDzCv6, 1);
    }

    public final void pCMOplmOO(ELCb5OCzh eLCb5OCzh) {
        int i;
        int i2 = eLCb5OCzh.whjgU;
        if (i2 == -2147483647 || (i = eLCb5OCzh.ezDzCv6) == -1) {
            return;
        }
        String str = eLCb5OCzh.f6rOkeW;
        if (str == null) {
            i42 i42Var = this.yzolvGg;
            str = i42Var != null ? i42Var.wZgCypW : null;
        }
        i42 i42Var2 = this.yzolvGg;
        if (i42Var2 != null && !this.rj2oTU && i == i42Var2.j8bBm6Bc && i2 == i42Var2.IexGxNR && Objects.equals(str, i42Var2.wZgCypW)) {
            return;
        }
        i42 i42Var3 = this.yzolvGg;
        f32 f32Var = i42Var3 == null ? new f32() : new f32(i42Var3);
        f32Var.f6rOkeW = this.UgSSdblux;
        f32Var.ul9uLJUM(this.l844Z);
        f32Var.l844Z(str);
        f32Var.lfEweIeJ = i;
        f32Var.Nz1TwXGk = i2;
        f32Var.ul9uLJUM = this.ezDzCv6;
        f32Var.UgSSdblux = this.ul9uLJUM;
        i42 i42Var4 = new i42(f32Var);
        this.yzolvGg = i42Var4;
        this.HFMOOd6dn.l844Z(i42Var4);
        this.rj2oTU = false;
    }

    @Override // defpackage.SEyNH
    public final void ul9uLJUM(int i, long j) {
        if (j != -9223372036854775807L) {
            if (this.pCMOplmOO != 0) {
                this.O6GpiiET = j;
            } else {
                this.rGxYDgGQl = j;
                this.O6GpiiET = -9223372036854775807L;
            }
        }
    }

    @Override // defpackage.SEyNH
    public final void whjgU(xi0 xi0Var) {
        int i;
        char c;
        char c2;
        int i2;
        byte Ads_b;
        int i3;
        byte b2;
        int i4;
        long j;
        int i5;
        int i6;
        int i7;
        this.HFMOOd6dn.getClass();
        while (xi0Var.wG8XtF() > 0) {
            int Ads_i8 = this.pCMOplmOO;
            xi0 xi0Var2 = this.f6rOkeW;
            int UI_i9 = 2;
            switch (Ads_i8) {
                case 0:
                    while (true) {
                        if (xi0Var.wG8XtF() > 0) {
                            int i10 = this.QVd7WzeM << 8;
                            this.QVd7WzeM = i10;
                            int BeCsUfuE = i10 | xi0Var.BeCsUfuE();
                            this.QVd7WzeM = BeCsUfuE;
                            int WfEYtijf = EffectDef_AzTh91e.WfEYtijf(BeCsUfuE);
                            this.K9OlLG = WfEYtijf;
                            if (WfEYtijf != 0) {
                                HFMOOd6dn(this.QVd7WzeM);
                                this.QVd7WzeM = 0;
                                if (!this.LjzdkTaiR || this.K9OlLG != 2) {
                                    int i11 = this.K9OlLG;
                                    if (i11 == 1) {
                                        this.LjzdkTaiR = false;
                                        i = 1;
                                        i11 = 1;
                                    } else {
                                        i = i11;
                                    }
                                    if (i11 != 3 && i11 != 4) {
                                        if (i == 1) {
                                            this.pCMOplmOO = 1;
                                            break;
                                        } else {
                                            this.pCMOplmOO = 2;
                                            break;
                                        }
                                    } else {
                                        this.pCMOplmOO = 4;
                                        break;
                                    }
                                } else {
                                    this.ADIKda = 0;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 1:
                    if (!UgSSdblux(xi0Var, xi0Var2.f6rOkeW, 18)) {
                        break;
                    } else {
                        this.v1apS = true;
                        byte[] bArr = xi0Var2.f6rOkeW;
                        if (this.yzolvGg == null) {
                            String str = this.UgSSdblux;
                            tg0 IlzY9q = EffectDef_AzTh91e.IlzY9q(bArr);
                            IlzY9q.UgSSdblux(60);
                            int i12 = EffectDef_AzTh91e.LyrUgTu[IlzY9q.pCMOplmOO(6)];
                            int i13 = EffectDef_AzTh91e.wZgCypW[IlzY9q.pCMOplmOO(4)];
                            c2 = 7;
                            int pCMOplmOO = IlzY9q.pCMOplmOO(5);
                            c = 5;
                            int i14 = pCMOplmOO >= 29 ? -1 : (EffectDef_AzTh91e.K9OlLG[pCMOplmOO] * 1000) / 2;
                            IlzY9q.UgSSdblux(10);
                            int i15 = i12 + (IlzY9q.pCMOplmOO(2) > 0 ? 1 : 0);
                            f32 f32Var = new f32();
                            f32Var.f6rOkeW = str;
                            f32Var.ul9uLJUM("video/mp2t");
                            f32Var.l844Z("audio/vnd.dts");
                            f32Var.pCMOplmOO = i14;
                            f32Var.lfEweIeJ = i15;
                            f32Var.Nz1TwXGk = i13;
                            f32Var.qLct9R1Ik = null;
                            f32Var.ul9uLJUM = this.ezDzCv6;
                            f32Var.UgSSdblux = this.ul9uLJUM;
                            this.yzolvGg = new i42(f32Var);
                            this.rj2oTU = true;
                        } else {
                            c = 5;
                            c2 = 7;
                        }
                        this.LyrUgTu = EffectDef_AzTh91e.nATouEU(bArr);
                        byte b3 = bArr[0];
                        if (b3 != -2) {
                            if (b3 == -1) {
                                i2 = (bArr[4] & 7) << 4;
                                b2 = bArr[c2];
                            } else if (b3 != 31) {
                                i2 = (bArr[4] & 1) << 6;
                                Ads_b = bArr[c];
                            } else {
                                i2 = (bArr[c] & 7) << 4;
                                b2 = bArr[6];
                            }
                            i3 = b2 & 60;
                            this.ETXmI = EffectDef_QiFiuoIc.AAWjF6fH(to0.v1apS(this.yzolvGg.IexGxNR, (((i3 >> 2) | i2) + 1) * 32));
                            xi0Var2.JDp16(0);
                            this.HFMOOd6dn.whjgU(18, xi0Var2);
                            this.pCMOplmOO = 6;
                            break;
                        } else {
                            i2 = (bArr[c] & 1) << 6;
                            Ads_b = bArr[4];
                        }
                        i3 = Ads_b & 252;
                        this.ETXmI = EffectDef_QiFiuoIc.AAWjF6fH(to0.v1apS(this.yzolvGg.IexGxNR, (((i3 >> 2) | i2) + 1) * 32));
                        xi0Var2.JDp16(0);
                        this.HFMOOd6dn.whjgU(18, xi0Var2);
                        this.pCMOplmOO = 6;
                    }
                case 2:
                    if (UgSSdblux(xi0Var, xi0Var2.f6rOkeW, 7)) {
                        tg0 IlzY9q2 = EffectDef_AzTh91e.IlzY9q(xi0Var2.f6rOkeW);
                        IlzY9q2.UgSSdblux(42);
                        this.VqSO4Lt = IlzY9q2.pCMOplmOO(true != IlzY9q2.HFMOOd6dn() ? 8 : 12) + 1;
                        this.pCMOplmOO = 3;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (UgSSdblux(xi0Var, xi0Var2.f6rOkeW, this.VqSO4Lt)) {
                        ELCb5OCzh OR3ZV9Ue = EffectDef_AzTh91e.OR3ZV9Ue(xi0Var2.f6rOkeW);
                        pCMOplmOO(OR3ZV9Ue);
                        this.LyrUgTu = OR3ZV9Ue.ul9uLJUM;
                        long j2 = OR3ZV9Ue.l844Z;
                        if (j2 != -9223372036854775807L) {
                            this.ETXmI = j2;
                        }
                        xi0Var2.JDp16(0);
                        this.HFMOOd6dn.whjgU(this.VqSO4Lt, xi0Var2);
                        this.pCMOplmOO = 6;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (UgSSdblux(xi0Var, xi0Var2.f6rOkeW, 6)) {
                        tg0 IlzY9q3 = EffectDef_AzTh91e.IlzY9q(xi0Var2.f6rOkeW);
                        IlzY9q3.UgSSdblux(32);
                        int krCyMP = EffectDef_AzTh91e.krCyMP(IlzY9q3, EffectDef_AzTh91e.v1apS) + 1;
                        this.qLct9R1Ik = krCyMP;
                        int i16 = this.ADIKda;
                        if (i16 > krCyMP) {
                            int i17 = i16 - krCyMP;
                            this.ADIKda = i16 - i17;
                            xi0Var.JDp16(xi0Var.whjgU - i17);
                        }
                        this.pCMOplmOO = 5;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (UgSSdblux(xi0Var, xi0Var2.f6rOkeW, this.qLct9R1Ik)) {
                        byte[] bArr2 = xi0Var2.f6rOkeW;
                        tg0 IlzY9q4 = EffectDef_AzTh91e.IlzY9q(bArr2);
                        int pCMOplmOO2 = IlzY9q4.pCMOplmOO(32);
                        int krCyMP2 = EffectDef_AzTh91e.krCyMP(IlzY9q4, EffectDef_AzTh91e.qLct9R1Ik);
                        int i18 = krCyMP2 + 1;
                        char c3 = pCMOplmOO2 == 1078008818 ? (char) 1 : (char) 0;
                        if (c3 == 0) {
                            i4 = -2147483647;
                            j = -9223372036854775807L;
                        } else {
                            if (!IlzY9q4.HFMOOd6dn()) {
                                throw y.whjgU("Only supports full channel mask-based audio presentation");
                            }
                            int i19 = krCyMP2 - 1;
                            int i20 = bArr2[i19] << 8;
                            int DataModel_i21 = bArr2[krCyMP2] & 255;
                            String str2 = to0.f6rOkeW;
                            char c4 = 65535;
                            for (int i22 = 0; i22 < i19; i22++) {
                                int unsignedInt = Byte.toUnsignedInt(bArr2[i22]);
                                int[] iArr = to0.pCMOplmOO;
                                char c5 = (char) (iArr[((c4 >> '\f') ^ (unsignedInt >> 4)) & 255] ^ ((char) (c4 << 4)));
                                c4 = (char) (((char) (c5 << 4)) ^ iArr[((c5 >> '\f') ^ (unsignedInt & 15)) & 255]);
                            }
                            if ((((char) i20) | DataModel_i21) != c4) {
                                throw y.f6rOkeW(null, "CRC check failed");
                            }
                            int pCMOplmOO3 = IlzY9q4.pCMOplmOO(2);
                            if (pCMOplmOO3 == 0) {
                                i5 = 512;
                            } else if (pCMOplmOO3 == 1) {
                                i5 = 480;
                            } else {
                                if (pCMOplmOO3 != 2) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(pCMOplmOO3).length() + 51);
                                    sb.append("Unsupported base duration index in DTS UHD header: ");
                                    sb.append(pCMOplmOO3);
                                    throw y.f6rOkeW(null, sb.toString());
                                }
                                i5 = 384;
                            }
                            int pCMOplmOO4 = IlzY9q4.pCMOplmOO(3) + 1;
                            int pCMOplmOO5 = IlzY9q4.pCMOplmOO(2);
                            if (pCMOplmOO5 == 0) {
                                i6 = 32000;
                            } else if (pCMOplmOO5 == 1) {
                                i6 = 44100;
                            } else {
                                if (pCMOplmOO5 != 2) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(pCMOplmOO5).length() + 48);
                                    sb2.append("Unsupported clock rate index in DTS UHD header: ");
                                    sb2.append(pCMOplmOO5);
                                    throw y.f6rOkeW(null, sb2.toString());
                                }
                                i6 = 48000;
                            }
                            if (IlzY9q4.HFMOOd6dn()) {
                                IlzY9q4.UgSSdblux(36);
                            }
                            int i23 = i5 * pCMOplmOO4;
                            i4 = (1 << IlzY9q4.pCMOplmOO(2)) * i6;
                            j = to0.LjzdkTaiR(i23, 1000000L, i6, RoundingMode.DOWN);
                        }
                        int i24 = i4;
                        int i25 = 0;
                        for (char UI_c6 = 0; UI_c6 < c3; UI_c6 = 1) {
                            i25 += EffectDef_AzTh91e.krCyMP(IlzY9q4, EffectDef_AzTh91e.rj2oTU);
                        }
                        for (int i26 = 0; i26 <= 0; i26++) {
                            AtomicInteger atomicInteger = this.whjgU;
                            if (c3 != 0) {
                                atomicInteger.set(EffectDef_AzTh91e.krCyMP(IlzY9q4, EffectDef_AzTh91e.rGxYDgGQl));
                            }
                            i25 += atomicInteger.get() != 0 ? EffectDef_AzTh91e.krCyMP(IlzY9q4, EffectDef_AzTh91e.O6GpiiET) : 0;
                        }
                        int i27 = i18 + i25;
                        ELCb5OCzh eLCb5OCzh = new ELCb5OCzh(2, i24, i27, j, "audio/vnd.dts.uhd;profile=Ads_p2");
                        if (this.K9OlLG == 3) {
                            pCMOplmOO(eLCb5OCzh);
                        }
                        this.LyrUgTu = i27;
                        if (j == -9223372036854775807L) {
                            j = 0;
                        }
                        this.ETXmI = j;
                        xi0Var2.JDp16(0);
                        this.HFMOOd6dn.whjgU(this.qLct9R1Ik, xi0Var2);
                        this.pCMOplmOO = 6;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    int min = Math.min(xi0Var.wG8XtF(), this.LyrUgTu - this.ADIKda);
                    this.HFMOOd6dn.whjgU(min, xi0Var);
                    int i28 = this.ADIKda + min;
                    this.ADIKda = i28;
                    int i29 = this.LyrUgTu;
                    if (i28 != i29) {
                        break;
                    } else if (this.K9OlLG == 1) {
                        this.wZgCypW = i29;
                        this.ADIKda = 0;
                        this.AAWjF6fH = 0;
                        this.pCMOplmOO = 7;
                        break;
                    } else {
                        PoseTrack_ATPsxy9L.QsFrG(this.rGxYDgGQl != -9223372036854775807L);
                        int i30 = this.LyrUgTu;
                        int i31 = this.K9OlLG;
                        if (i31 == 2) {
                            i7 = this.wZgCypW;
                        } else {
                            UI_i9 = i31;
                            i7 = 0;
                        }
                        int i32 = i30 + i7;
                        long j3 = this.rGxYDgGQl;
                        this.HFMOOd6dn.ul9uLJUM(j3, UI_i9 == 4 ? 0 : 1, i32, 0, null);
                        this.rGxYDgGQl += this.ETXmI;
                        long j4 = this.O6GpiiET;
                        if (j4 != -9223372036854775807L) {
                            if (j4 != j3) {
                                this.rGxYDgGQl = j4;
                            }
                            this.O6GpiiET = -9223372036854775807L;
                        }
                        this.wZgCypW = 0;
                        this.pCMOplmOO = 0;
                        break;
                    }
                default:
                    while (xi0Var.wG8XtF() > 0 && this.ADIKda < 4) {
                        int i33 = this.AAWjF6fH << 8;
                        this.AAWjF6fH = i33;
                        this.AAWjF6fH = i33 | xi0Var.BeCsUfuE();
                        this.ADIKda++;
                    }
                    if (this.ADIKda != 4) {
                        break;
                    } else if (EffectDef_AzTh91e.WfEYtijf(this.AAWjF6fH) == 2) {
                        HFMOOd6dn(this.AAWjF6fH);
                        this.K9OlLG = 2;
                        this.AAWjF6fH = 0;
                        this.pCMOplmOO = 2;
                        break;
                    } else {
                        if (this.rj2oTU) {
                            Y9v3dfF5 y9v3dfF5 = this.HFMOOd6dn;
                            i42 i42Var = this.yzolvGg;
                            i42Var.getClass();
                            y9v3dfF5.l844Z(i42Var);
                            this.rj2oTU = false;
                        }
                        PoseTrack_ATPsxy9L.QsFrG(this.rGxYDgGQl != -9223372036854775807L);
                        long j5 = this.rGxYDgGQl;
                        this.HFMOOd6dn.ul9uLJUM(j5, 1, this.wZgCypW, 0, null);
                        this.rGxYDgGQl += this.ETXmI;
                        long j6 = this.O6GpiiET;
                        if (j6 != -9223372036854775807L) {
                            if (j6 != j5) {
                                this.rGxYDgGQl = j6;
                            }
                            this.O6GpiiET = -9223372036854775807L;
                        }
                        this.wZgCypW = 0;
                        int i34 = this.AAWjF6fH;
                        this.QVd7WzeM = i34;
                        this.AAWjF6fH = 0;
                        int WfEYtijf2 = EffectDef_AzTh91e.WfEYtijf(i34);
                        this.K9OlLG = WfEYtijf2;
                        if (WfEYtijf2 != 3 && WfEYtijf2 != 4) {
                            if (WfEYtijf2 == 1) {
                                HFMOOd6dn(i34);
                                this.QVd7WzeM = 0;
                                this.pCMOplmOO = 1;
                                break;
                            } else {
                                this.ADIKda = 0;
                                this.pCMOplmOO = 0;
                                break;
                            }
                        } else {
                            HFMOOd6dn(i34);
                            this.QVd7WzeM = 0;
                            this.pCMOplmOO = 4;
                            break;
                        }
                    }
            }
        }
    }

    @Override // defpackage.SEyNH
    public final void yzolvGg() {
        if (this.pCMOplmOO == 7) {
            Y9v3dfF5 y9v3dfF5 = this.HFMOOd6dn;
            y9v3dfF5.getClass();
            if (this.rj2oTU) {
                i42 i42Var = this.yzolvGg;
                i42Var.getClass();
                y9v3dfF5.l844Z(i42Var);
                this.rj2oTU = false;
            }
            long j = this.rGxYDgGQl;
            if (j != -9223372036854775807L) {
                this.HFMOOd6dn.ul9uLJUM(j, 1, this.wZgCypW, 0, null);
                this.rGxYDgGQl += this.ETXmI;
            }
            this.wZgCypW = 0;
            this.ADIKda = 0;
            this.QVd7WzeM = 0;
            this.AAWjF6fH = 0;
            this.pCMOplmOO = 0;
        }
    }
}
