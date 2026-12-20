package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class m implements A0HM74MYr {
    public SgkiyX AAWjF6fH;
    public final h ADIKda;
    public boolean ETXmI;
    public final SparseBooleanArray HFMOOd6dn;
    public boolean LyrUgTu;
    public eDfWaj QVd7WzeM;
    public final SparseArray UgSSdblux;
    public final SparseIntArray ezDzCv6;
    public final List f6rOkeW;
    public final Graphics_eUIIUBuip l844Z;
    public final SparseBooleanArray pCMOplmOO;
    public final GLRender_qv0 ul9uLJUM;
    public int wZgCypW;
    public final xi0 whjgU = new xi0(0, new byte[9400]);
    public boolean yzolvGg;

    public m(Graphics_eUIIUBuip euiiubuip, sn0 sn0Var, GLRender_qv0 qv0Var) {
        this.ul9uLJUM = qv0Var;
        this.l844Z = euiiubuip;
        this.f6rOkeW = Collections.singletonList(sn0Var);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.HFMOOd6dn = sparseBooleanArray;
        this.pCMOplmOO = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.UgSSdblux = sparseArray;
        this.ezDzCv6 = new SparseIntArray();
        this.ADIKda = new h(1);
        this.QVd7WzeM = eDfWaj.UgSSdblux;
        this.wZgCypW = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        int i = 0;
        while (true) {
            SparseArray sparseArray3 = this.UgSSdblux;
            if (i >= size) {
                sparseArray3.put(0, new l(new MediaCodec_khwFzL(this)));
                return;
            } else {
                sparseArray3.put(sparseArray2.keyAt(i), (p) sparseArray2.valueAt(i));
                i++;
            }
        }
    }

    @Override // defpackage.A0HM74MYr
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        wxsYeFdA7 wxsyefda72;
        int i;
        int i2;
        long j;
        long j2;
        long qLct9R1Ik = wxsyefda7.qLct9R1Ik();
        if (this.ETXmI) {
            long j3 = -9223372036854775807L;
            h hVar = this.ADIKda;
            if (qLct9R1Ik != -1 && !hVar.ezDzCv6) {
                int i3 = this.wZgCypW;
                xi0 xi0Var = hVar.whjgU;
                if (i3 <= 0) {
                    hVar.whjgU(wxsyefda7);
                    return 0;
                }
                if (hVar.l844Z) {
                    if (hVar.HFMOOd6dn == -9223372036854775807L) {
                        hVar.whjgU(wxsyefda7);
                        return 0;
                    }
                    if (hVar.ul9uLJUM) {
                        long j4 = hVar.UgSSdblux;
                        if (j4 == -9223372036854775807L) {
                            hVar.whjgU(wxsyefda7);
                            return 0;
                        }
                        sn0 sn0Var = hVar.f6rOkeW;
                        hVar.pCMOplmOO = sn0Var.ul9uLJUM(hVar.HFMOOd6dn) - sn0Var.ezDzCv6(j4);
                        hVar.whjgU(wxsyefda7);
                        return 0;
                    }
                    int min = (int) Math.min(112800L, wxsyefda7.qLct9R1Ik());
                    if (wxsyefda7.K9OlLG() != 0) {
                        bds4du.ADIKda = 0L;
                        return 1;
                    }
                    xi0Var.u7AVZt5(min);
                    wxsyefda7.QVd7WzeM();
                    wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, min);
                    int i4 = xi0Var.whjgU;
                    int i5 = xi0Var.ezDzCv6;
                    while (true) {
                        if (i4 >= i5) {
                            j2 = -9223372036854775807L;
                            break;
                        }
                        if (xi0Var.f6rOkeW[i4] == 71) {
                            j2 = EffectDef_FnJjO.u7AVZt5(xi0Var, i4, i3);
                            if (j2 != -9223372036854775807L) {
                                break;
                            }
                        }
                        i4++;
                    }
                    hVar.UgSSdblux = j2;
                    hVar.ul9uLJUM = true;
                    return 0;
                }
                long qLct9R1Ik2 = wxsyefda7.qLct9R1Ik();
                int min2 = (int) Math.min(112800L, qLct9R1Ik2);
                long j5 = qLct9R1Ik2 - min2;
                if (wxsyefda7.K9OlLG() != j5) {
                    bds4du.ADIKda = j5;
                    return 1;
                }
                xi0Var.u7AVZt5(min2);
                wxsyefda7.QVd7WzeM();
                wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, min2);
                int i6 = xi0Var.whjgU;
                int i7 = xi0Var.ezDzCv6;
                int Ads_i8 = i7 - 188;
                while (true) {
                    if (Ads_i8 < i6) {
                        break;
                    }
                    byte[] bArr = xi0Var.f6rOkeW;
                    int UI_i9 = -4;
                    int i10 = 0;
                    while (true) {
                        if (UI_i9 > 4) {
                            break;
                        }
                        int i11 = (UI_i9 * 188) + Ads_i8;
                        if (i11 < i6 || i11 >= i7 || bArr[i11] != 71) {
                            i10 = 0;
                        } else {
                            i10++;
                            if (i10 == 5) {
                                long u7AVZt5 = EffectDef_FnJjO.u7AVZt5(xi0Var, Ads_i8, i3);
                                if (u7AVZt5 != -9223372036854775807L) {
                                    j3 = u7AVZt5;
                                    break;
                                }
                            }
                        }
                        UI_i9++;
                    }
                    Ads_i8--;
                }
                hVar.HFMOOd6dn = j3;
                hVar.l844Z = true;
                return 0;
            }
            if (this.yzolvGg) {
                i = 1;
                j = 0;
            } else {
                this.yzolvGg = true;
                long j6 = hVar.pCMOplmOO;
                if (j6 != -9223372036854775807L) {
                    i = 1;
                    j = 0;
                    SgkiyX sgkiyX = new SgkiyX(new Graphics_gYOzq72AO(20), new WorkMgr_w0(this.wZgCypW, hVar.f6rOkeW), j6, j6 + 1, 0L, qLct9R1Ik, 188L, 940);
                    this.AAWjF6fH = sgkiyX;
                    this.QVd7WzeM.EdgpIq(sgkiyX.f6rOkeW);
                } else {
                    i = 1;
                    j = 0;
                    this.QVd7WzeM.EdgpIq(new jv67WtL(j6, 0L));
                }
            }
            if (this.LyrUgTu) {
                this.LyrUgTu = false;
                pCMOplmOO(j, j);
                if (wxsyefda7.K9OlLG() != j) {
                    bds4du.ADIKda = j;
                    return i;
                }
            }
            SgkiyX sgkiyX2 = this.AAWjF6fH;
            if (sgkiyX2 != null && sgkiyX2.ezDzCv6 != null) {
                return sgkiyX2.whjgU(wxsyefda7, bds4du);
            }
            wxsyefda72 = wxsyefda7;
        } else {
            wxsyefda72 = wxsyefda7;
            i = 1;
        }
        xi0 xi0Var2 = this.whjgU;
        byte[] bArr2 = xi0Var2.f6rOkeW;
        if (9400 - xi0Var2.whjgU < 188) {
            int wG8XtF = xi0Var2.wG8XtF();
            if (wG8XtF > 0) {
                System.arraycopy(bArr2, xi0Var2.whjgU, bArr2, 0, wG8XtF);
            }
            xi0Var2.nccOKIk2y(wG8XtF, bArr2);
        }
        while (true) {
            int wG8XtF2 = xi0Var2.wG8XtF();
            SparseArray sparseArray = this.UgSSdblux;
            if (wG8XtF2 >= 188) {
                int i12 = xi0Var2.whjgU;
                int i13 = xi0Var2.ezDzCv6;
                byte[] bArr3 = xi0Var2.f6rOkeW;
                while (i12 < i13 && bArr3[i12] != 71) {
                    i12++;
                }
                xi0Var2.JDp16(i12);
                int i14 = i12 + 188;
                int i15 = xi0Var2.ezDzCv6;
                if (i14 > i15) {
                    return 0;
                }
                int whjgU = xi0Var2.whjgU();
                if ((8388608 & whjgU) != 0) {
                    xi0Var2.JDp16(i14);
                    return 0;
                }
                int i16 = (4194304 & whjgU) != 0 ? 1 : 0;
                int i17 = whjgU & 32;
                int i18 = (whjgU >> 8) & 8191;
                p pVar = (whjgU & 16) != 0 ? (p) sparseArray.get(i18) : null;
                if (pVar == null) {
                    xi0Var2.JDp16(i14);
                    return 0;
                }
                int i19 = whjgU & 15;
                SparseIntArray sparseIntArray = this.ezDzCv6;
                int i20 = sparseIntArray.get(i18, i19 - 1);
                sparseIntArray.put(i18, i19);
                if (i20 == i19) {
                    xi0Var2.JDp16(i14);
                    return 0;
                }
                if (i19 != ((i20 + 1) & 15)) {
                    pVar.ul9uLJUM();
                }
                if (i17 != 0) {
                    int BeCsUfuE = xi0Var2.BeCsUfuE();
                    i16 |= (xi0Var2.BeCsUfuE() & 64) != 0 ? 2 : 0;
                    xi0Var2.lfEweIeJ(BeCsUfuE - 1);
                }
                boolean Ads_z = this.ETXmI;
                if (Ads_z || !this.pCMOplmOO.get(i18, false)) {
                    xi0Var2.YjE2wtb2(i14);
                    pVar.whjgU(i16, xi0Var2);
                    xi0Var2.YjE2wtb2(i15);
                }
                if (!Ads_z && this.ETXmI && qLct9R1Ik != -1) {
                    this.LyrUgTu = true;
                }
                xi0Var2.JDp16(i14);
                return 0;
            }
            int DataModel_i21 = xi0Var2.ezDzCv6;
            int ADIKda = wxsyefda72.ADIKda(bArr2, DataModel_i21, 9400 - DataModel_i21);
            if (ADIKda == -1) {
                int i22 = 0;
                while (i22 < sparseArray.size()) {
                    p pVar2 = (p) sparseArray.valueAt(i22);
                    if (pVar2 instanceof g) {
                        g gVar = (g) pVar2;
                        int i23 = gVar.ezDzCv6;
                        if (i23 != 3) {
                            i2 = i;
                            if (i23 != i2) {
                            }
                            gVar.whjgU(i2, new xi0());
                        } else if (gVar.AAWjF6fH == -1) {
                            i2 = i;
                            gVar.whjgU(i2, new xi0());
                        }
                    }
                    i22++;
                    i = 1;
                }
                return -1;
            }
            xi0Var2.YjE2wtb2(DataModel_i21 + ADIKda);
            i = 1;
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.QVd7WzeM = new dFMsijD(edfwaj, this.l844Z);
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        byte[] bArr = this.whjgU.f6rOkeW;
        CRHHlzuh cRHHlzuh = (CRHHlzuh) wxsyefda7;
        cRHHlzuh.wG8XtF(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * 188) + i] != 71) {
                    break;
                }
            }
            cRHHlzuh.LjzdkTaiR(i, false);
            return true;
        }
        return false;
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        SgkiyX sgkiyX;
        long j3;
        List list = this.f6rOkeW;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            sn0 sn0Var = (sn0) list.get(i2);
            synchronized (sn0Var) {
                j3 = sn0Var.whjgU;
            }
            if (j3 != -9223372036854775807L) {
                long f6rOkeW = sn0Var.f6rOkeW();
                if (f6rOkeW != -9223372036854775807L) {
                    if (f6rOkeW != 0) {
                        if (f6rOkeW == j2) {
                        }
                    }
                }
            }
            sn0Var.whjgU(j2);
        }
        if (j2 != 0 && (sgkiyX = this.AAWjF6fH) != null) {
            sgkiyX.f6rOkeW(j2);
        }
        this.whjgU.u7AVZt5(0);
        this.ezDzCv6.clear();
        while (true) {
            SparseArray sparseArray = this.UgSSdblux;
            if (i >= sparseArray.size()) {
                return;
            }
            ((p) sparseArray.valueAt(i)).ul9uLJUM();
            i++;
        }
    }
}
