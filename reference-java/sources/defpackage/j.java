package defpackage;

import android.util.SparseArray;

/* loaded from: classes2.dex */
public final class j implements A0HM74MYr {
    public eDfWaj AAWjF6fH;
    public SgkiyX ADIKda;
    public boolean HFMOOd6dn;
    public boolean QVd7WzeM;
    public boolean UgSSdblux;
    public boolean l844Z;
    public long pCMOplmOO;
    public final sn0 f6rOkeW = new sn0();
    public final xi0 ezDzCv6 = new xi0(4096);
    public final SparseArray whjgU = new SparseArray();
    public final h ul9uLJUM = new h(0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // defpackage.A0HM74MYr
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        ?? r4;
        int i;
        int i2;
        long j;
        SEyNH coeqdjuea;
        long j2;
        eDfWaj edfwaj = this.AAWjF6fH;
        edfwaj.getClass();
        long qLct9R1Ik = wxsyefda7.qLct9R1Ik();
        long j3 = -9223372036854775807L;
        h hVar = this.ul9uLJUM;
        if (qLct9R1Ik != -1) {
            boolean Ads_z = hVar.ezDzCv6;
            xi0 xi0Var = hVar.whjgU;
            if (!Ads_z) {
                if (!hVar.l844Z) {
                    long qLct9R1Ik2 = wxsyefda7.qLct9R1Ik();
                    int min = (int) Math.min(20000L, qLct9R1Ik2);
                    long j4 = qLct9R1Ik2 - min;
                    if (wxsyefda7.K9OlLG() != j4) {
                        bds4du.ADIKda = j4;
                        return 1;
                    }
                    xi0Var.u7AVZt5(min);
                    wxsyefda7.QVd7WzeM();
                    wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, min);
                    int i3 = xi0Var.whjgU;
                    int i4 = xi0Var.ezDzCv6 - 4;
                    while (true) {
                        if (i4 < i3) {
                            break;
                        }
                        if (h.ezDzCv6(i4, xi0Var.f6rOkeW) == 442) {
                            xi0Var.JDp16(i4 + 4);
                            long f6rOkeW = h.f6rOkeW(xi0Var);
                            if (f6rOkeW != -9223372036854775807L) {
                                j3 = f6rOkeW;
                                break;
                            }
                        }
                        i4--;
                    }
                    hVar.HFMOOd6dn = j3;
                    hVar.l844Z = true;
                    return 0;
                }
                if (hVar.HFMOOd6dn == -9223372036854775807L) {
                    byte[] bArr = to0.whjgU;
                    int length = bArr.length;
                    xi0Var.nccOKIk2y(0, bArr);
                    hVar.ezDzCv6 = true;
                    wxsyefda7.QVd7WzeM();
                    return 0;
                }
                if (hVar.ul9uLJUM) {
                    long j5 = hVar.UgSSdblux;
                    if (j5 == -9223372036854775807L) {
                        byte[] bArr2 = to0.whjgU;
                        int length2 = bArr2.length;
                        xi0Var.nccOKIk2y(0, bArr2);
                        hVar.ezDzCv6 = true;
                        wxsyefda7.QVd7WzeM();
                        return 0;
                    }
                    sn0 sn0Var = hVar.f6rOkeW;
                    hVar.pCMOplmOO = sn0Var.ul9uLJUM(hVar.HFMOOd6dn) - sn0Var.ezDzCv6(j5);
                    byte[] bArr3 = to0.whjgU;
                    int length3 = bArr3.length;
                    xi0Var.nccOKIk2y(0, bArr3);
                    hVar.ezDzCv6 = true;
                    wxsyefda7.QVd7WzeM();
                    return 0;
                }
                int min2 = (int) Math.min(20000L, wxsyefda7.qLct9R1Ik());
                if (wxsyefda7.K9OlLG() != 0) {
                    bds4du.ADIKda = 0L;
                    return 1;
                }
                xi0Var.u7AVZt5(min2);
                wxsyefda7.QVd7WzeM();
                wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, min2);
                int i5 = xi0Var.whjgU;
                int i6 = xi0Var.ezDzCv6;
                while (true) {
                    if (i5 >= i6 - 3) {
                        j2 = -9223372036854775807L;
                        break;
                    }
                    if (h.ezDzCv6(i5, xi0Var.f6rOkeW) == 442) {
                        xi0Var.JDp16(i5 + 4);
                        long f6rOkeW2 = h.f6rOkeW(xi0Var);
                        if (f6rOkeW2 != -9223372036854775807L) {
                            j2 = f6rOkeW2;
                            break;
                        }
                    }
                    i5++;
                }
                hVar.UgSSdblux = j2;
                hVar.ul9uLJUM = true;
                return 0;
            }
        }
        if (this.QVd7WzeM) {
            r4 = 1;
        } else {
            this.QVd7WzeM = true;
            long j6 = hVar.pCMOplmOO;
            if (j6 != -9223372036854775807L) {
                SgkiyX sgkiyX = new SgkiyX(new Graphics_gYOzq72AO(20), new WorkMgr_kKz4q(hVar.f6rOkeW), j6, j6 + 1, 0L, qLct9R1Ik, 188L, 1000);
                this.ADIKda = sgkiyX;
                this.AAWjF6fH.EdgpIq(sgkiyX.f6rOkeW);
                r4 = 1;
            } else {
                r4 = 1;
                edfwaj.EdgpIq(new jv67WtL(j6, 0L));
            }
        }
        SgkiyX sgkiyX2 = this.ADIKda;
        if (sgkiyX2 != null && sgkiyX2.ezDzCv6 != null) {
            return sgkiyX2.whjgU(wxsyefda7, bds4du);
        }
        wxsyefda7.QVd7WzeM();
        long yzolvGg = qLct9R1Ik != -1 ? qLct9R1Ik - wxsyefda7.yzolvGg() : -1L;
        if (yzolvGg != -1 && yzolvGg < 4) {
            f6rOkeW();
            return -1;
        }
        xi0 xi0Var2 = this.ezDzCv6;
        if (!wxsyefda7.wG8XtF(xi0Var2.f6rOkeW, 0, 4, r4)) {
            f6rOkeW();
            return -1;
        }
        xi0Var2.JDp16(0);
        int whjgU = xi0Var2.whjgU();
        if (whjgU == 441) {
            f6rOkeW();
            return -1;
        }
        if (whjgU == 442) {
            wxsyefda7.kYyJL6z(xi0Var2.f6rOkeW, 0, 10);
            xi0Var2.JDp16(9);
            wxsyefda7.v1apS((xi0Var2.BeCsUfuE() & 7) + 14);
            return 0;
        }
        if (whjgU == 443) {
            wxsyefda7.kYyJL6z(xi0Var2.f6rOkeW, 0, 2);
            xi0Var2.JDp16(0);
            wxsyefda7.v1apS(xi0Var2.jFnKp() + 6);
            return 0;
        }
        if ((whjgU >> 8) != r4) {
            wxsyefda7.v1apS(r4);
            return 0;
        }
        int i7 = whjgU & 255;
        SparseArray sparseArray = this.whjgU;
        i iVar = (i) sparseArray.get(i7);
        if (!this.l844Z) {
            if (iVar == null) {
                SEyNH sEyNH = null;
                if (i7 == 189) {
                    FvKYDp fvKYDp = new FvKYDp(null, 0, "video/mp2p", 0);
                    this.UgSSdblux = r4;
                    this.pCMOplmOO = wxsyefda7.K9OlLG();
                    sEyNH = fvKYDp;
                } else {
                    if ((whjgU & 224) == 192) {
                        coeqdjuea = new d(null, 0, "video/mp2p");
                        this.UgSSdblux = r4;
                        this.pCMOplmOO = wxsyefda7.K9OlLG();
                    } else if ((whjgU & 240) == 224) {
                        coeqdjuea = new cOeQdjuEa(null, "video/mp2p");
                        this.HFMOOd6dn = r4;
                        this.pCMOplmOO = wxsyefda7.K9OlLG();
                    }
                    sEyNH = coeqdjuea;
                }
                if (sEyNH != null) {
                    sEyNH.l844Z(this.AAWjF6fH, new SkK71T(Integer.MIN_VALUE, i7, 256));
                    iVar = new i(sEyNH, this.f6rOkeW, i7 == 189 ? r4 : false);
                    sparseArray.put(i7, iVar);
                }
            }
            long j7 = 1048576;
            if (this.UgSSdblux && this.HFMOOd6dn) {
                j7 = 8192 + this.pCMOplmOO;
            }
            if (wxsyefda7.K9OlLG() > j7) {
                this.l844Z = r4;
                this.AAWjF6fH.UhKhm3qDn();
            }
        }
        wxsyefda7.kYyJL6z(xi0Var2.f6rOkeW, 0, 2);
        xi0Var2.JDp16(0);
        int jFnKp = xi0Var2.jFnKp() + 6;
        if (iVar == null) {
            wxsyefda7.v1apS(jFnKp);
            return 0;
        }
        xi0Var2.u7AVZt5(jFnKp);
        wxsyefda7.O6GpiiET(xi0Var2.f6rOkeW, 0, jFnKp);
        xi0Var2.JDp16(6);
        sn0 sn0Var2 = iVar.whjgU;
        tg0 tg0Var = iVar.ezDzCv6;
        xi0Var2.j8bBm6Bc(tg0Var.f6rOkeW, 0, 3);
        tg0Var.ul9uLJUM(0);
        tg0Var.UgSSdblux(8);
        iVar.l844Z = tg0Var.HFMOOd6dn();
        iVar.UgSSdblux = tg0Var.HFMOOd6dn();
        tg0Var.UgSSdblux(6);
        xi0Var2.j8bBm6Bc(tg0Var.f6rOkeW, 0, tg0Var.pCMOplmOO(8));
        tg0Var.ul9uLJUM(0);
        iVar.pCMOplmOO = 0L;
        if (iVar.l844Z) {
            tg0Var.UgSSdblux(4);
            long pCMOplmOO = tg0Var.pCMOplmOO(3);
            tg0Var.UgSSdblux(r4);
            int pCMOplmOO2 = tg0Var.pCMOplmOO(15) << 15;
            tg0Var.UgSSdblux(r4);
            long pCMOplmOO3 = tg0Var.pCMOplmOO(15);
            tg0Var.UgSSdblux(r4);
            if (iVar.HFMOOd6dn || !iVar.UgSSdblux) {
                i = 0;
                j = pCMOplmOO3;
            } else {
                tg0Var.UgSSdblux(4);
                i = 0;
                j = pCMOplmOO3;
                tg0Var.UgSSdblux(r4);
                int pCMOplmOO4 = tg0Var.pCMOplmOO(15) << 15;
                tg0Var.UgSSdblux(r4);
                long pCMOplmOO5 = tg0Var.pCMOplmOO(15);
                tg0Var.UgSSdblux(r4);
                sn0Var2.ezDzCv6(pCMOplmOO4 | (tg0Var.pCMOplmOO(3) << 30) | pCMOplmOO5);
                iVar.HFMOOd6dn = r4;
            }
            iVar.pCMOplmOO = sn0Var2.ezDzCv6((pCMOplmOO << 30) | pCMOplmOO2 | j);
        } else {
            i = 0;
        }
        if (iVar.ul9uLJUM) {
            i2 = 4;
            if (xi0Var2.wG8XtF() >= 4) {
                int Nz1TwXGk = xi0Var2.Nz1TwXGk();
                if ((Nz1TwXGk >= 128 && Nz1TwXGk <= 143) || (Nz1TwXGk >= 160 && Nz1TwXGk <= 167)) {
                    i2 = 4;
                    xi0Var2.lfEweIeJ(4);
                }
            }
            SEyNH sEyNH2 = iVar.f6rOkeW;
            sEyNH2.ul9uLJUM(i2, iVar.pCMOplmOO);
            sEyNH2.whjgU(xi0Var2);
            sEyNH2.ezDzCv6();
            xi0Var2.YjE2wtb2(xi0Var2.f6rOkeW.length);
            return i;
        }
        i2 = 4;
        SEyNH sEyNH22 = iVar.f6rOkeW;
        sEyNH22.ul9uLJUM(i2, iVar.pCMOplmOO);
        sEyNH22.whjgU(xi0Var2);
        sEyNH22.ezDzCv6();
        xi0Var2.YjE2wtb2(xi0Var2.f6rOkeW.length);
        return i;
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        this.AAWjF6fH = edfwaj;
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    public final void f6rOkeW() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.whjgU;
            if (i >= sparseArray.size()) {
                return;
            }
            ((i) sparseArray.valueAt(i)).f6rOkeW.yzolvGg();
            i++;
        }
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        byte[] bArr = new byte[14];
        CRHHlzuh cRHHlzuh = (CRHHlzuh) wxsyefda7;
        cRHHlzuh.wG8XtF(bArr, 0, 14, false);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) == 442 && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            cRHHlzuh.f6rOkeW(bArr[13] & 7, false);
            cRHHlzuh.wG8XtF(bArr, 0, 3, false);
            if ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255)) == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        if (r0 != r7) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035 A[LOOP:0: B:18:0x002d->B:20:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[SYNTHETIC] */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pCMOplmOO(long j, long j2) {
        long j3;
        SgkiyX sgkiyX;
        int i;
        SparseArray sparseArray;
        sn0 sn0Var = this.f6rOkeW;
        synchronized (sn0Var) {
            j3 = sn0Var.whjgU;
        }
        if (j3 != -9223372036854775807L) {
            long f6rOkeW = sn0Var.f6rOkeW();
            if (f6rOkeW != -9223372036854775807L) {
                if (f6rOkeW != 0) {
                }
            }
            sgkiyX = this.ADIKda;
            if (sgkiyX != null) {
                sgkiyX.f6rOkeW(j2);
            }
            i = 0;
            while (true) {
                sparseArray = this.whjgU;
                if (i < sparseArray.size()) {
                    return;
                }
                i iVar = (i) sparseArray.valueAt(i);
                iVar.HFMOOd6dn = false;
                iVar.f6rOkeW.f6rOkeW();
                i++;
            }
        }
        sn0Var.whjgU(j2);
        sgkiyX = this.ADIKda;
        if (sgkiyX != null) {
        }
        i = 0;
        while (true) {
            sparseArray = this.whjgU;
            if (i < sparseArray.size()) {
            }
            i iVar2 = (i) sparseArray.valueAt(i);
            iVar2.HFMOOd6dn = false;
            iVar2.f6rOkeW.f6rOkeW();
            i++;
        }
    }
}
