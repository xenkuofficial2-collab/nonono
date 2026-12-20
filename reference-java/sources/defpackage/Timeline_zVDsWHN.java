package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class Timeline_zVDsWHN implements A0HM74MYr {
    public int AAWjF6fH;
    public long ADIKda;
    public int ETXmI;
    public int HFMOOd6dn;
    public LljzwZMi K9OlLG;
    public boolean LyrUgTu;
    public int QVd7WzeM;
    public eDfWaj UgSSdblux;
    public final AsrAa l844Z;
    public boolean pCMOplmOO;
    public jpGofWn wZgCypW;
    public long yzolvGg;
    public final xi0 f6rOkeW = new xi0(4);
    public final xi0 whjgU = new xi0(9);
    public final xi0 ezDzCv6 = new xi0(11);
    public final xi0 ul9uLJUM = new xi0();

    public Timeline_zVDsWHN() {
        AsrAa asrAa = new AsrAa(new pq0Rv());
        asrAa.AAWjF6fH = -9223372036854775807L;
        asrAa.QVd7WzeM = new long[0];
        asrAa.ETXmI = new long[0];
        this.l844Z = asrAa;
        this.HFMOOd6dn = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x039e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0009 A[SYNTHETIC] */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        int i;
        long j;
        long j2;
        boolean Ads_z;
        boolean z2;
        int i2;
        boolean z3;
        this.UgSSdblux.getClass();
        while (true) {
            int i3 = this.HFMOOd6dn;
            if (i3 == 1) {
                xi0 xi0Var = this.whjgU;
                if (!wxsyefda7.u7AVZt5(xi0Var.f6rOkeW, 0, 9, true)) {
                    return -1;
                }
                xi0Var.JDp16(0);
                xi0Var.lfEweIeJ(4);
                int BeCsUfuE = xi0Var.BeCsUfuE();
                int i4 = BeCsUfuE & 4;
                int i5 = BeCsUfuE & 1;
                if (i4 != 0 && this.wZgCypW == null) {
                    this.wZgCypW = new jpGofWn(this.UgSSdblux.l844Z(8, 1));
                }
                if (i5 != 0 && this.K9OlLG == null) {
                    this.K9OlLG = new LljzwZMi(this.UgSSdblux.l844Z(9, 2));
                }
                this.UgSSdblux.UhKhm3qDn();
                this.AAWjF6fH = xi0Var.whjgU() - 5;
                this.HFMOOd6dn = 2;
            } else if (i3 == 2) {
                wxsyefda7.v1apS(this.AAWjF6fH);
                this.AAWjF6fH = 0;
                this.HFMOOd6dn = 3;
            } else if (i3 == 3) {
                xi0 xi0Var2 = this.ezDzCv6;
                if (!wxsyefda7.u7AVZt5(xi0Var2.f6rOkeW, 0, 11, true)) {
                    return -1;
                }
                xi0Var2.JDp16(0);
                this.QVd7WzeM = xi0Var2.BeCsUfuE();
                this.ETXmI = xi0Var2.nxY6Wnl();
                this.yzolvGg = xi0Var2.nxY6Wnl();
                this.yzolvGg = (this.yzolvGg | (xi0Var2.BeCsUfuE() << 24)) * 1000;
                xi0Var2.lfEweIeJ(3);
                this.HFMOOd6dn = 4;
            } else {
                if (i3 != 4) {
                    Analytics_xd5R7wH.ADIKda();
                    return 0;
                }
                boolean Ads_z4 = this.pCMOplmOO;
                AsrAa asrAa = this.l844Z;
                if (Ads_z4) {
                    i = 4;
                    j = this.ADIKda + this.yzolvGg;
                } else {
                    i = 4;
                    j = asrAa.AAWjF6fH == -9223372036854775807L ? 0L : this.yzolvGg;
                }
                long j3 = j;
                int i6 = this.QVd7WzeM;
                if (i6 == 8) {
                    if (this.wZgCypW != null) {
                        if (!this.LyrUgTu) {
                            this.UgSSdblux.EdgpIq(new jv67WtL(-9223372036854775807L, 0L));
                            this.LyrUgTu = true;
                        }
                        jpGofWn jpgofwn = this.wZgCypW;
                        xi0 f6rOkeW = f6rOkeW(wxsyefda7);
                        Y9v3dfF5 y9v3dfF5 = (Y9v3dfF5) jpgofwn.ADIKda;
                        if (jpgofwn.AAWjF6fH) {
                            f6rOkeW.lfEweIeJ(1);
                        } else {
                            int BeCsUfuE2 = f6rOkeW.BeCsUfuE();
                            int i7 = BeCsUfuE2 >> 4;
                            jpgofwn.ETXmI = i7;
                            if (i7 == 2) {
                                int Ads_i8 = jpGofWn.yzolvGg[(BeCsUfuE2 >> 2) & 3];
                                f32 f32Var = new f32();
                                f32Var.ul9uLJUM("video/x-flv");
                                f32Var.l844Z("audio/mpeg");
                                f32Var.lfEweIeJ = 1;
                                f32Var.Nz1TwXGk = Ads_i8;
                                y9v3dfF5.l844Z(new i42(f32Var));
                                jpgofwn.QVd7WzeM = true;
                            } else if (i7 == 7 || i7 == 8) {
                                f32 f32Var2 = new f32();
                                f32Var2.ul9uLJUM("video/x-flv");
                                f32Var2.l844Z(i7 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw");
                                f32Var2.lfEweIeJ = 1;
                                f32Var2.Nz1TwXGk = 8000;
                                y9v3dfF5.l844Z(new i42(f32Var2));
                                jpgofwn.QVd7WzeM = true;
                            } else if (i7 != 10) {
                                throw new rt2lW0M(H6OWkXZ5h.wZgCypW("Audio format not supported: ", i7, new StringBuilder(String.valueOf(i7).length() + 28)));
                            }
                            jpgofwn.AAWjF6fH = true;
                        }
                        Y9v3dfF5 y9v3dfF52 = (Y9v3dfF5) jpgofwn.ADIKda;
                        if (jpgofwn.ETXmI == 2) {
                            int wG8XtF = f6rOkeW.wG8XtF();
                            y9v3dfF52.whjgU(wG8XtF, f6rOkeW);
                            y9v3dfF52.ul9uLJUM(j3, 1, wG8XtF, 0, null);
                        } else {
                            int BeCsUfuE3 = f6rOkeW.BeCsUfuE();
                            if (BeCsUfuE3 == 0 && !jpgofwn.QVd7WzeM) {
                                int wG8XtF2 = f6rOkeW.wG8XtF();
                                byte[] bArr = new byte[wG8XtF2];
                                f6rOkeW.j8bBm6Bc(bArr, 0, wG8XtF2);
                                SPynTFN ABtCvv = AudioDecodeAAC_Merged.ABtCvv(new tg0(wG8XtF2, bArr), false);
                                f32 f32Var3 = new f32();
                                f32Var3.ul9uLJUM("video/x-flv");
                                f32Var3.l844Z("audio/mp4a-latm");
                                f32Var3.AAWjF6fH = ABtCvv.f6rOkeW;
                                f32Var3.lfEweIeJ = ABtCvv.ezDzCv6;
                                f32Var3.Nz1TwXGk = ABtCvv.whjgU;
                                f32Var3.VqSO4Lt = Collections.singletonList(bArr);
                                y9v3dfF52.l844Z(new i42(f32Var3));
                                jpgofwn.QVd7WzeM = true;
                            } else if (jpgofwn.ETXmI != 10 || BeCsUfuE3 == 1) {
                                int wG8XtF3 = f6rOkeW.wG8XtF();
                                y9v3dfF52.whjgU(wG8XtF3, f6rOkeW);
                                y9v3dfF52.ul9uLJUM(j3, 1, wG8XtF3, 0, null);
                            }
                            z2 = false;
                            Ads_z = true;
                            j2 = -9223372036854775807L;
                            if (!this.pCMOplmOO && z2) {
                                this.pCMOplmOO = true;
                                this.ADIKda = asrAa.AAWjF6fH != j2 ? -this.yzolvGg : 0L;
                            }
                            this.AAWjF6fH = 4;
                            this.HFMOOd6dn = 2;
                            if (Ads_z) {
                                return 0;
                            }
                        }
                        z2 = true;
                        Ads_z = true;
                        j2 = -9223372036854775807L;
                        if (!this.pCMOplmOO) {
                            this.pCMOplmOO = true;
                            this.ADIKda = asrAa.AAWjF6fH != j2 ? -this.yzolvGg : 0L;
                        }
                        this.AAWjF6fH = 4;
                        this.HFMOOd6dn = 2;
                        if (Ads_z) {
                        }
                    } else {
                        i6 = 8;
                    }
                }
                if (i6 != 9) {
                    j2 = -9223372036854775807L;
                    if (i6 == 18 && !this.LyrUgTu) {
                        xi0 f6rOkeW2 = f6rOkeW(wxsyefda7);
                        asrAa.getClass();
                        if (f6rOkeW2.BeCsUfuE() == 2 && "onMetaData".equals(AsrAa.zPZt4ZDH(f6rOkeW2)) && f6rOkeW2.wG8XtF() != 0 && f6rOkeW2.BeCsUfuE() == 8) {
                            HashMap A18VK = AsrAa.A18VK(f6rOkeW2);
                            Object obj = A18VK.get("duration");
                            if (obj instanceof Double) {
                                double doubleValue = ((Double) obj).doubleValue();
                                if (doubleValue > 0.0d) {
                                    asrAa.AAWjF6fH = (long) (doubleValue * 1000000.0d);
                                }
                            }
                            Object obj2 = A18VK.get("keyframes");
                            if (obj2 instanceof Map) {
                                Map map = (Map) obj2;
                                Object obj3 = map.get("filepositions");
                                Object obj4 = map.get("times");
                                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                    List list = (List) obj3;
                                    List list2 = (List) obj4;
                                    int size = list2.size();
                                    asrAa.QVd7WzeM = new long[size];
                                    asrAa.ETXmI = new long[size];
                                    int UI_i9 = 0;
                                    while (UI_i9 < size) {
                                        Object obj5 = list.get(UI_i9);
                                        Object obj6 = list2.get(UI_i9);
                                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                            asrAa.QVd7WzeM = new long[0];
                                            asrAa.ETXmI = new long[0];
                                            break;
                                        }
                                        asrAa.QVd7WzeM[UI_i9] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                        asrAa.ETXmI[UI_i9] = ((Double) obj5).longValue();
                                        UI_i9++;
                                        list2 = list2;
                                    }
                                }
                            }
                        }
                        long j4 = asrAa.AAWjF6fH;
                        if (j4 != -9223372036854775807L) {
                            this.UgSSdblux.EdgpIq(new LTjjDyT(j4, asrAa.ETXmI, asrAa.QVd7WzeM));
                            this.LyrUgTu = true;
                        }
                        Ads_z = true;
                        z2 = false;
                        if (!this.pCMOplmOO) {
                        }
                        this.AAWjF6fH = 4;
                        this.HFMOOd6dn = 2;
                        if (Ads_z) {
                        }
                    }
                    wxsyefda7.v1apS(this.ETXmI);
                    z2 = false;
                    Ads_z = false;
                    if (!this.pCMOplmOO) {
                    }
                    this.AAWjF6fH = 4;
                    this.HFMOOd6dn = 2;
                    if (Ads_z) {
                    }
                } else if (this.K9OlLG != null) {
                    if (!this.LyrUgTu) {
                        this.UgSSdblux.EdgpIq(new jv67WtL(-9223372036854775807L, 0L));
                        this.LyrUgTu = true;
                    }
                    LljzwZMi lljzwZMi = this.K9OlLG;
                    xi0 f6rOkeW3 = f6rOkeW(wxsyefda7);
                    lljzwZMi.getClass();
                    int BeCsUfuE4 = f6rOkeW3.BeCsUfuE();
                    int i10 = BeCsUfuE4 >> 4;
                    int i11 = BeCsUfuE4 & 15;
                    if (i11 != 7) {
                        throw new rt2lW0M(H6OWkXZ5h.wZgCypW("Video format not supported: ", i11, new StringBuilder(String.valueOf(i11).length() + 28)));
                    }
                    lljzwZMi.wZgCypW = i10;
                    if (i10 != 5) {
                        Y9v3dfF5 y9v3dfF53 = (Y9v3dfF5) lljzwZMi.ADIKda;
                        int BeCsUfuE5 = f6rOkeW3.BeCsUfuE();
                        f6rOkeW3.v1apS(3, xUr1Qlpx.yzolvGg);
                        byte[] bArr2 = f6rOkeW3.f6rOkeW;
                        int i12 = f6rOkeW3.whjgU;
                        int i13 = i12 + 1;
                        f6rOkeW3.whjgU = i13;
                        j2 = -9223372036854775807L;
                        int i14 = bArr2[i12] & 255;
                        int i15 = i12 + 2;
                        f6rOkeW3.whjgU = i15;
                        int i16 = bArr2[i13] & 255;
                        f6rOkeW3.whjgU = i12 + 3;
                        long j5 = (bArr2[i15] & 255) | (i16 << 8) | ((i14 << 24) >> 8);
                        if (BeCsUfuE5 == 0) {
                            if (!lljzwZMi.yzolvGg) {
                                byte[] bArr3 = new byte[f6rOkeW3.wG8XtF()];
                                xi0 xi0Var3 = new xi0(bArr3);
                                f6rOkeW3.j8bBm6Bc(bArr3, 0, f6rOkeW3.wG8XtF());
                                MakiC f6rOkeW4 = MakiC.f6rOkeW(xi0Var3);
                                lljzwZMi.ETXmI = f6rOkeW4.whjgU;
                                f32 f32Var4 = new f32();
                                f32Var4.ul9uLJUM("video/x-flv");
                                f32Var4.l844Z("video/avc");
                                f32Var4.AAWjF6fH = f6rOkeW4.ETXmI;
                                f32Var4.O6GpiiET = f6rOkeW4.ezDzCv6;
                                f32Var4.v1apS = f6rOkeW4.ul9uLJUM;
                                f32Var4.wG8XtF = f6rOkeW4.QVd7WzeM;
                                f32Var4.VqSO4Lt = f6rOkeW4.f6rOkeW;
                                y9v3dfF53.l844Z(new i42(f32Var4));
                                lljzwZMi.yzolvGg = true;
                            }
                        } else if (BeCsUfuE5 == 1 && lljzwZMi.yzolvGg) {
                            int i17 = lljzwZMi.wZgCypW == 1 ? 1 : 0;
                            if (lljzwZMi.LyrUgTu) {
                                i2 = i17;
                            } else if (i17 != 0) {
                                i2 = 1;
                            }
                            xi0 xi0Var4 = lljzwZMi.QVd7WzeM;
                            byte[] bArr4 = xi0Var4.f6rOkeW;
                            int i18 = 0;
                            bArr4[0] = 0;
                            bArr4[1] = 0;
                            bArr4[2] = 0;
                            int i19 = 4 - lljzwZMi.ETXmI;
                            int i20 = 0;
                            while (f6rOkeW3.wG8XtF() > 0) {
                                f6rOkeW3.j8bBm6Bc(xi0Var4.f6rOkeW, i19, lljzwZMi.ETXmI);
                                xi0Var4.JDp16(i18);
                                xi0 xi0Var5 = lljzwZMi.AAWjF6fH;
                                int pCMOplmOO = xi0Var4.pCMOplmOO();
                                xi0Var5.JDp16(i18);
                                y9v3dfF53.whjgU(i, xi0Var5);
                                y9v3dfF53.whjgU(pCMOplmOO, f6rOkeW3);
                                i20 = i20 + 4 + pCMOplmOO;
                                i = 4;
                                i18 = 0;
                            }
                            ((Y9v3dfF5) lljzwZMi.ADIKda).ul9uLJUM((j5 * 1000) + j3, i2, i20, 0, null);
                            lljzwZMi.LyrUgTu = true;
                            z3 = true;
                            if (z3) {
                                z2 = true;
                                Ads_z = true;
                                if (!this.pCMOplmOO) {
                                }
                                this.AAWjF6fH = 4;
                                this.HFMOOd6dn = 2;
                                if (Ads_z) {
                                }
                            }
                        }
                        z3 = false;
                        if (z3) {
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                    z2 = false;
                    Ads_z = true;
                    if (!this.pCMOplmOO) {
                    }
                    this.AAWjF6fH = 4;
                    this.HFMOOd6dn = 2;
                    if (Ads_z) {
                    }
                } else {
                    j2 = -9223372036854775807L;
                    wxsyefda7.v1apS(this.ETXmI);
                    z2 = false;
                    Ads_z = false;
                    if (!this.pCMOplmOO) {
                    }
                    this.AAWjF6fH = 4;
                    this.HFMOOd6dn = 2;
                    if (Ads_z) {
                    }
                }
            }
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.UgSSdblux = edfwaj;
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    public final xi0 f6rOkeW(wxsYeFdA7 wxsyefda7) {
        int i = this.ETXmI;
        xi0 xi0Var = this.ul9uLJUM;
        byte[] bArr = xi0Var.f6rOkeW;
        if (i > bArr.length) {
            int length = bArr.length;
            xi0Var.nccOKIk2y(0, new byte[Math.max(length + length, i)]);
        } else {
            xi0Var.JDp16(0);
        }
        xi0Var.YjE2wtb2(this.ETXmI);
        wxsyefda7.O6GpiiET(xi0Var.f6rOkeW, 0, this.ETXmI);
        return xi0Var;
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        xi0 xi0Var = this.f6rOkeW;
        CRHHlzuh cRHHlzuh = (CRHHlzuh) wxsyefda7;
        cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 0, 3, false);
        xi0Var.JDp16(0);
        if (xi0Var.nxY6Wnl() == 4607062) {
            cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 0, 2, false);
            xi0Var.JDp16(0);
            if ((xi0Var.jFnKp() & 250) == 0) {
                cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 0, 4, false);
                xi0Var.JDp16(0);
                int whjgU = xi0Var.whjgU();
                cRHHlzuh.LyrUgTu = 0;
                cRHHlzuh.f6rOkeW(whjgU, false);
                cRHHlzuh.wG8XtF(xi0Var.f6rOkeW, 0, 4, false);
                xi0Var.JDp16(0);
                if (xi0Var.whjgU() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        if (j == 0) {
            this.HFMOOd6dn = 1;
            this.pCMOplmOO = false;
        } else {
            this.HFMOOd6dn = 3;
        }
        this.AAWjF6fH = 0;
    }
}
