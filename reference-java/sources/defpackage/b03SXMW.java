package defpackage;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class b03SXMW implements A0HM74MYr {
    public long AAWjF6fH;
    public Idfup HFMOOd6dn;
    public boolean K9OlLG;
    public txDMM36d QVd7WzeM;
    public int l844Z;
    public final Graphics_eUIIUBuip ul9uLJUM;
    public int wZgCypW;
    public final boolean ezDzCv6 = true;
    public final xi0 f6rOkeW = new xi0(12);
    public final tmR69jjw0 whjgU = new tmR69jjw0(3);
    public eDfWaj UgSSdblux = new Graphics_gYOzq72AO(21);
    public txDMM36d[] ADIKda = new txDMM36d[0];
    public long yzolvGg = -1;
    public long LyrUgTu = -1;
    public int ETXmI = -1;
    public long pCMOplmOO = -9223372036854775807L;

    public b03SXMW(Graphics_eUIIUBuip euiiubuip) {
        this.ul9uLJUM = euiiubuip;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03c3  */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        boolean Ads_z;
        txDMM36d txdmm36d;
        int i;
        long j;
        int i2;
        int i3;
        txDMM36d txdmm36d2;
        long j2 = this.AAWjF6fH;
        if (j2 != -1) {
            long K9OlLG = wxsyefda7.K9OlLG();
            if (j2 < K9OlLG || j2 > 262144 + K9OlLG) {
                bds4du.ADIKda = j2;
                Ads_z = true;
                this.AAWjF6fH = -1L;
                if (!Ads_z) {
                    return 1;
                }
                int i4 = this.l844Z;
                txDMM36d txdmm36d3 = null;
                if (i4 == 0) {
                    if (!l844Z(wxsyefda7)) {
                        throw y.f6rOkeW(null, "AVI Header List not found");
                    }
                    wxsyefda7.v1apS(12);
                    this.l844Z = 1;
                    return 0;
                }
                tmR69jjw0 tmr69jjw0 = this.whjgU;
                xi0 xi0Var = this.f6rOkeW;
                int i5 = 2;
                if (i4 == 1) {
                    wxsyefda7.O6GpiiET(xi0Var.f6rOkeW, 0, 12);
                    xi0Var.JDp16(0);
                    tmr69jjw0.getClass();
                    tmr69jjw0.whjgU = xi0Var.ezDzCv6();
                    tmr69jjw0.ezDzCv6 = xi0Var.ezDzCv6();
                    int i6 = tmr69jjw0.whjgU;
                    if (i6 != 1414744396) {
                        StringBuilder sb = new StringBuilder(np0.ezDzCv6(i6, 22));
                        sb.append("LIST expected, found: ");
                        sb.append(i6);
                        throw y.f6rOkeW(null, sb.toString());
                    }
                    int ezDzCv6 = xi0Var.ezDzCv6();
                    if (ezDzCv6 == 1819436136) {
                        this.ETXmI = tmr69jjw0.ezDzCv6;
                        this.l844Z = 2;
                        return 0;
                    }
                    StringBuilder sb2 = new StringBuilder(np0.ezDzCv6(ezDzCv6, 22));
                    sb2.append("hdrl expected, found: ");
                    sb2.append(ezDzCv6);
                    throw y.f6rOkeW(null, sb2.toString());
                }
                if (i4 == 2) {
                    int i7 = this.ETXmI - 4;
                    xi0 xi0Var2 = new xi0(i7);
                    wxsyefda7.O6GpiiET(xi0Var2.f6rOkeW, 0, i7);
                    MJQaV whjgU = MJQaV.whjgU(1819436136, xi0Var2);
                    int Ads_i8 = whjgU.whjgU;
                    if (Ads_i8 != 1819436136) {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(Ads_i8).length() + 28);
                        sb3.append("Unexpected header list type ");
                        sb3.append(Ads_i8);
                        throw y.f6rOkeW(null, sb3.toString());
                    }
                    Idfup idfup = (Idfup) whjgU.ezDzCv6(Idfup.class);
                    if (idfup == null) {
                        throw y.f6rOkeW(null, "AviHeader not found");
                    }
                    this.HFMOOd6dn = idfup;
                    this.pCMOplmOO = idfup.ezDzCv6 * idfup.f6rOkeW;
                    ArrayList arrayList = new ArrayList();
                    h41 h41Var = whjgU.f6rOkeW;
                    int size = h41Var.size();
                    int UI_i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        amj2pv0 amj2pv0Var = (amj2pv0) h41Var.get(i10);
                        if (amj2pv0Var.f6rOkeW() == 1819440243) {
                            MJQaV mJQaV = (MJQaV) amj2pv0Var;
                            int i11 = UI_i9 + 1;
                            zhUiZE zhuize = (zhUiZE) mJQaV.ezDzCv6(zhUiZE.class);
                            Gf6pW gf6pW = (Gf6pW) mJQaV.ezDzCv6(Gf6pW.class);
                            if (zhuize == null) {
                                EffectDef_ZbzY8.EdgpIq("Missing Stream Header");
                            } else if (gf6pW == null) {
                                EffectDef_ZbzY8.EdgpIq("Missing Stream Format");
                            } else {
                                long LjzdkTaiR = to0.LjzdkTaiR(zhuize.ul9uLJUM, zhuize.whjgU * 1000000, zhuize.ezDzCv6, RoundingMode.DOWN);
                                i42 i42Var = gf6pW.f6rOkeW;
                                f32 f32Var = new f32(i42Var);
                                f32Var.ezDzCv6(UI_i9);
                                int i12 = zhuize.l844Z;
                                if (i12 != 0) {
                                    f32Var.wZgCypW = i12;
                                }
                                y9QAycK y9qayck = (y9QAycK) mJQaV.ezDzCv6(y9QAycK.class);
                                if (y9qayck != null) {
                                    f32Var.whjgU = y9qayck.f6rOkeW;
                                }
                                int UgSSdblux = n.UgSSdblux(i42Var.wZgCypW);
                                if (UgSSdblux != 1) {
                                    if (UgSSdblux == 2) {
                                        UgSSdblux = 2;
                                    }
                                }
                                Y9v3dfF5 l844Z = this.UgSSdblux.l844Z(UI_i9, UgSSdblux);
                                i42 i42Var2 = new i42(f32Var);
                                l844Z.l844Z(i42Var2);
                                this.pCMOplmOO = Math.max(this.pCMOplmOO, LjzdkTaiR);
                                txdmm36d = new txDMM36d(UI_i9, zhuize, l844Z, n.ul9uLJUM(i42Var2.wZgCypW, i42Var2.QVd7WzeM));
                                if (txdmm36d != null) {
                                    arrayList.add(txdmm36d);
                                }
                                UI_i9 = i11;
                            }
                            txdmm36d = null;
                            if (txdmm36d != null) {
                            }
                            UI_i9 = i11;
                        }
                    }
                    this.ADIKda = (txDMM36d[]) arrayList.toArray(new txDMM36d[0]);
                    this.UgSSdblux.UhKhm3qDn();
                    this.l844Z = 3;
                    return 0;
                }
                int i13 = 4;
                if (i4 == 3) {
                    long j3 = this.yzolvGg;
                    if (j3 != -1 && wxsyefda7.K9OlLG() != j3) {
                        this.AAWjF6fH = j3;
                        return 0;
                    }
                    wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, 12);
                    wxsyefda7.QVd7WzeM();
                    xi0Var.JDp16(0);
                    tmr69jjw0.getClass();
                    tmr69jjw0.whjgU = xi0Var.ezDzCv6();
                    tmr69jjw0.ezDzCv6 = xi0Var.ezDzCv6();
                    int ezDzCv62 = xi0Var.ezDzCv6();
                    int i14 = tmr69jjw0.whjgU;
                    if (i14 == 1179011410) {
                        wxsyefda7.v1apS(12);
                        return 0;
                    }
                    if (i14 != 1414744396 || ezDzCv62 != 1769369453) {
                        this.AAWjF6fH = wxsyefda7.K9OlLG() + tmr69jjw0.ezDzCv6 + 8;
                        return 0;
                    }
                    long K9OlLG2 = wxsyefda7.K9OlLG();
                    this.yzolvGg = K9OlLG2;
                    long j4 = K9OlLG2 + tmr69jjw0.ezDzCv6 + 8;
                    this.LyrUgTu = j4;
                    if (!this.K9OlLG) {
                        Idfup idfup2 = this.HFMOOd6dn;
                        idfup2.getClass();
                        if ((idfup2.whjgU & 16) == 16) {
                            this.l844Z = 4;
                            this.AAWjF6fH = j4;
                            return 0;
                        }
                        this.UgSSdblux.EdgpIq(new jv67WtL(this.pCMOplmOO, 0L));
                        this.K9OlLG = true;
                    }
                    this.AAWjF6fH = wxsyefda7.K9OlLG() + 12;
                    this.l844Z = 6;
                    return 0;
                }
                if (i4 == 4) {
                    wxsyefda7.O6GpiiET(xi0Var.f6rOkeW, 0, 8);
                    xi0Var.JDp16(0);
                    int ezDzCv63 = xi0Var.ezDzCv6();
                    int ezDzCv64 = xi0Var.ezDzCv6();
                    if (ezDzCv63 != 829973609) {
                        this.AAWjF6fH = wxsyefda7.K9OlLG() + ezDzCv64;
                        return 0;
                    }
                    this.l844Z = 5;
                    this.wZgCypW = ezDzCv64;
                    return 0;
                }
                if (i4 != 5) {
                    if (wxsyefda7.K9OlLG() >= this.LyrUgTu) {
                        return -1;
                    }
                    txDMM36d txdmm36d4 = this.QVd7WzeM;
                    if (txdmm36d4 != null) {
                        int i15 = txdmm36d4.ADIKda;
                        Y9v3dfF5 y9v3dfF5 = txdmm36d4.whjgU;
                        int HFMOOd6dn = i15 - y9v3dfF5.HFMOOd6dn(wxsyefda7, i15, false);
                        txdmm36d4.ADIKda = HFMOOd6dn;
                        boolean z2 = HFMOOd6dn == 0;
                        if (z2) {
                            if (txdmm36d4.pCMOplmOO > 0) {
                                int i16 = txdmm36d4.AAWjF6fH;
                                y9v3dfF5.ul9uLJUM((txdmm36d4.l844Z * i16) / txdmm36d4.HFMOOd6dn, (txdmm36d4.UgSSdblux || Arrays.binarySearch(txdmm36d4.wZgCypW, i16) >= 0) ? 1 : 0, txdmm36d4.pCMOplmOO, 0, null);
                            }
                            txdmm36d4.AAWjF6fH++;
                        }
                        if (!z2) {
                            return 0;
                        }
                        this.QVd7WzeM = null;
                        return 0;
                    }
                    if ((wxsyefda7.K9OlLG() & 1) == 1) {
                        wxsyefda7.v1apS(1);
                    }
                    wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, 12);
                    xi0Var.JDp16(0);
                    int ezDzCv65 = xi0Var.ezDzCv6();
                    if (ezDzCv65 == 1414744396) {
                        xi0Var.JDp16(8);
                        wxsyefda7.v1apS(xi0Var.ezDzCv6() != 1769369453 ? 8 : 12);
                        wxsyefda7.QVd7WzeM();
                        return 0;
                    }
                    int ezDzCv66 = xi0Var.ezDzCv6();
                    if (ezDzCv65 == 1263424842) {
                        this.AAWjF6fH = wxsyefda7.K9OlLG() + ezDzCv66 + 8;
                        return 0;
                    }
                    wxsyefda7.v1apS(8);
                    wxsyefda7.QVd7WzeM();
                    for (txDMM36d txdmm36d5 : this.ADIKda) {
                        if (txdmm36d5.ezDzCv6 == ezDzCv65 || txdmm36d5.ul9uLJUM == ezDzCv65) {
                            txdmm36d3 = txdmm36d5;
                            break;
                        }
                    }
                    if (txdmm36d3 == null) {
                        this.AAWjF6fH = wxsyefda7.K9OlLG() + ezDzCv66;
                        return 0;
                    }
                    txdmm36d3.pCMOplmOO = ezDzCv66;
                    txdmm36d3.ADIKda = ezDzCv66;
                    this.QVd7WzeM = txdmm36d3;
                    return 0;
                }
                xi0 xi0Var3 = new xi0(this.wZgCypW);
                wxsyefda7.O6GpiiET(xi0Var3.f6rOkeW, 0, this.wZgCypW);
                if (xi0Var3.wG8XtF() < 16) {
                    i = 0;
                    j = 0;
                } else {
                    int i17 = xi0Var3.whjgU;
                    xi0Var3.lfEweIeJ(8);
                    long ezDzCv67 = xi0Var3.ezDzCv6();
                    i = 0;
                    long j5 = this.yzolvGg;
                    j = ezDzCv67 > j5 ? 0L : j5 + 8;
                    xi0Var3.JDp16(i17);
                }
                while (xi0Var3.wG8XtF() >= 16) {
                    int ezDzCv68 = xi0Var3.ezDzCv6();
                    int ezDzCv69 = xi0Var3.ezDzCv6();
                    long ezDzCv610 = xi0Var3.ezDzCv6() + j;
                    xi0Var3.lfEweIeJ(i13);
                    txDMM36d[] txdmm36dArr = this.ADIKda;
                    int length = txdmm36dArr.length;
                    int i18 = i;
                    while (true) {
                        if (i18 >= length) {
                            i3 = i5;
                            txdmm36d2 = null;
                            break;
                        }
                        i3 = i5;
                        txdmm36d2 = txdmm36dArr[i18];
                        if (txdmm36d2.ezDzCv6 == ezDzCv68 || txdmm36d2.ul9uLJUM == ezDzCv68) {
                            break;
                        }
                        i18++;
                        i5 = i3;
                    }
                    if (txdmm36d2 != null) {
                        int i19 = (ezDzCv69 & 16) == 16 ? 1 : i;
                        if (txdmm36d2.yzolvGg == -1) {
                            txdmm36d2.yzolvGg = ezDzCv610;
                        }
                        if (i19 != 0 || txdmm36d2.UgSSdblux) {
                            if (txdmm36d2.ETXmI == txdmm36d2.wZgCypW.length) {
                                long[] jArr = txdmm36d2.LyrUgTu;
                                txdmm36d2.LyrUgTu = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = txdmm36d2.wZgCypW;
                                txdmm36d2.wZgCypW = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                            }
                            long[] jArr2 = txdmm36d2.LyrUgTu;
                            int i20 = txdmm36d2.ETXmI;
                            jArr2[i20] = ezDzCv610;
                            txdmm36d2.wZgCypW[i20] = txdmm36d2.QVd7WzeM;
                            txdmm36d2.ETXmI = i20 + 1;
                        }
                        txdmm36d2.QVd7WzeM++;
                    }
                    i5 = i3;
                    i13 = 4;
                }
                int DataModel_i21 = i5;
                txDMM36d[] txdmm36dArr2 = this.ADIKda;
                int length2 = txdmm36dArr2.length;
                for (int i22 = i; i22 < length2; i22++) {
                    txDMM36d txdmm36d6 = txdmm36dArr2[i22];
                    txdmm36d6.LyrUgTu = Arrays.copyOf(txdmm36d6.LyrUgTu, txdmm36d6.ETXmI);
                    txdmm36d6.wZgCypW = Arrays.copyOf(txdmm36d6.wZgCypW, txdmm36d6.ETXmI);
                    if (txdmm36d6.UgSSdblux && txdmm36d6.f6rOkeW.UgSSdblux != 0 && (i2 = txdmm36d6.ETXmI) > 0) {
                        txdmm36d6.HFMOOd6dn = i2;
                    }
                }
                this.K9OlLG = true;
                int length3 = this.ADIKda.length;
                eDfWaj edfwaj = this.UgSSdblux;
                long j6 = this.pCMOplmOO;
                if (length3 == 0) {
                    edfwaj.EdgpIq(new jv67WtL(j6, 0L));
                } else {
                    edfwaj.EdgpIq(new jv67WtL(this, j6, DataModel_i21));
                }
                this.l844Z = 6;
                this.AAWjF6fH = this.yzolvGg;
                return i;
            }
            wxsyefda7.v1apS((int) (j2 - K9OlLG));
        }
        Ads_z = false;
        this.AAWjF6fH = -1L;
        if (!Ads_z) {
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.l844Z = 0;
        if (this.ezDzCv6) {
            edfwaj = new dFMsijD(edfwaj, this.ul9uLJUM);
        }
        this.UgSSdblux = edfwaj;
        this.AAWjF6fH = -1L;
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        xi0 xi0Var = this.f6rOkeW;
        wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, 12);
        xi0Var.JDp16(0);
        if (xi0Var.ezDzCv6() != 1179011410) {
            return false;
        }
        xi0Var.lfEweIeJ(4);
        return xi0Var.ezDzCv6() == 541677121;
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        this.AAWjF6fH = -1L;
        this.QVd7WzeM = null;
        for (txDMM36d txdmm36d : this.ADIKda) {
            if (txdmm36d.ETXmI == 0) {
                txdmm36d.AAWjF6fH = 0;
            } else {
                txdmm36d.AAWjF6fH = txdmm36d.wZgCypW[to0.rj2oTU(txdmm36d.LyrUgTu, j, true)];
            }
        }
        if (j == 0) {
            this.l844Z = this.ADIKda.length != 0 ? 3 : 0;
        } else {
            this.l844Z = 6;
        }
    }
}
