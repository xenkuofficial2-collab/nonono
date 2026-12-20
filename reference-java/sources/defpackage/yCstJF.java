package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class yCstJF {
    public int AAWjF6fH;
    public int ADIKda;
    public int ETXmI;
    public int HFMOOd6dn;
    public final lPmhInb K9OlLG;
    public boolean LjzdkTaiR;
    public int LyrUgTu;
    public int O6GpiiET;
    public int QVd7WzeM;
    public Gd97N UgSSdblux;
    public final lPmhInb VqSO4Lt;
    public Object[] ezDzCv6;
    public final C5oBVE f6rOkeW;
    public qBgseOMd kYyJL6z;
    public HashMap l844Z;
    public int pCMOplmOO;
    public final lPmhInb qLct9R1Ik;
    public int rGxYDgGQl;
    public Gd97N rj2oTU;
    public ArrayList ul9uLJUM;
    public int v1apS;
    public int wZgCypW;
    public int[] whjgU;
    public int yzolvGg;

    public yCstJF(C5oBVE c5oBVE) {
        this.f6rOkeW = c5oBVE;
        int[] iArr = c5oBVE.ADIKda;
        this.whjgU = iArr;
        Object[] objArr = c5oBVE.QVd7WzeM;
        this.ezDzCv6 = objArr;
        this.ul9uLJUM = c5oBVE.VqSO4Lt;
        this.l844Z = c5oBVE.qLct9R1Ik;
        this.UgSSdblux = c5oBVE.rj2oTU;
        int i = c5oBVE.AAWjF6fH;
        this.HFMOOd6dn = i;
        this.pCMOplmOO = (iArr.length / 5) - i;
        int i2 = c5oBVE.ETXmI;
        this.QVd7WzeM = i2;
        this.ETXmI = objArr.length - i2;
        this.yzolvGg = i;
        this.K9OlLG = new lPmhInb(2, (byte) 0);
        this.VqSO4Lt = new lPmhInb(2, (byte) 0);
        this.qLct9R1Ik = new lPmhInb(2, (byte) 0);
        this.O6GpiiET = i;
        this.v1apS = -1;
    }

    public static int ADIKda(int i, int i2, int i3, int i4) {
        return i > i2 ? -(((i4 - i3) - i) + 1) : i;
    }

    public static void u7AVZt5(yCstJF ycstjf) {
        int i = ycstjf.v1apS;
        int qLct9R1Ik = ycstjf.qLct9R1Ik(i);
        int[] iArr = ycstjf.whjgU;
        int i2 = (qLct9R1Ik * 5) + 1;
        int i3 = iArr[i2];
        if ((i3 & 134217728) != 0) {
            return;
        }
        int i4 = (i3 & (-134217729)) | 134217728;
        iArr[i2] = i4;
        if ((67108864 & i4) != 0) {
            return;
        }
        ycstjf.w1oFEcp8(ycstjf.wDcZsq(i, iArr));
    }

    public final void AAWjF6fH() {
        V4v3QFHZ v4v3QFHZ;
        boolean Ads_z = this.LyrUgTu > 0;
        int i = this.rGxYDgGQl;
        int i2 = this.O6GpiiET;
        int i3 = this.v1apS;
        int qLct9R1Ik = qLct9R1Ik(i3);
        int i4 = this.wZgCypW;
        int i5 = i - i3;
        int i6 = qLct9R1Ik * 5;
        int i7 = i6 + 1;
        boolean z2 = (this.whjgU[i7] & 1073741824) != 0;
        lPmhInb lpmhinb = this.qLct9R1Ik;
        if (Ads_z) {
            Gd97N gd97N = this.rj2oTU;
            if (gd97N != null && (v4v3QFHZ = (V4v3QFHZ) gd97N.whjgU(i3)) != null) {
                Object[] objArr = v4v3QFHZ.f6rOkeW;
                int Ads_i8 = v4v3QFHZ.whjgU;
                for (int UI_i9 = 0; UI_i9 < Ads_i8; UI_i9++) {
                    JDp16(objArr[UI_i9]);
                }
            }
            int[] iArr = this.whjgU;
            iArr[i6 + 3] = i5;
            KP7JerG8.ezDzCv6(iArr, qLct9R1Ik, i4);
            int ezDzCv6 = lpmhinb.ezDzCv6();
            if (z2) {
                i4 = 1;
            }
            this.wZgCypW = ezDzCv6 + i4;
            int wDcZsq = wDcZsq(i3, this.whjgU);
            this.v1apS = wDcZsq;
            int K9OlLG = wDcZsq < 0 ? K9OlLG() : qLct9R1Ik(wDcZsq + 1);
            int HFMOOd6dn = K9OlLG >= 0 ? HFMOOd6dn(K9OlLG, this.whjgU) : 0;
            this.ADIKda = HFMOOd6dn;
            this.AAWjF6fH = HFMOOd6dn;
            return;
        }
        if (i != i2) {
            PoseTrack_ozfQRXd.ezDzCv6("Expected to be at the end Ads_of a group");
        }
        int[] iArr2 = this.whjgU;
        int i10 = i6 + 3;
        int i11 = iArr2[i10];
        int i12 = iArr2[i7] & 67108863;
        iArr2[i10] = i5;
        KP7JerG8.ezDzCv6(iArr2, qLct9R1Ik, i4);
        int ezDzCv62 = this.K9OlLG.ezDzCv6();
        this.O6GpiiET = (wZgCypW() - this.pCMOplmOO) - this.VqSO4Lt.ezDzCv6();
        this.v1apS = ezDzCv62;
        int wDcZsq2 = wDcZsq(i3, this.whjgU);
        int ezDzCv63 = lpmhinb.ezDzCv6();
        this.wZgCypW = ezDzCv63;
        if (wDcZsq2 == ezDzCv62) {
            this.wZgCypW = ezDzCv63 + (z2 ? 0 : i4 - i12);
            return;
        }
        int i13 = i5 - i11;
        int i14 = z2 ? 0 : i4 - i12;
        if (i13 != 0 || i14 != 0) {
            while (wDcZsq2 != 0 && wDcZsq2 != ezDzCv62 && (i14 != 0 || i13 != 0)) {
                int qLct9R1Ik2 = qLct9R1Ik(wDcZsq2);
                if (i13 != 0) {
                    int[] iArr3 = this.whjgU;
                    int i15 = (qLct9R1Ik2 * 5) + 3;
                    iArr3[i15] = iArr3[i15] + i13;
                }
                if (i14 != 0) {
                    int[] iArr4 = this.whjgU;
                    KP7JerG8.ezDzCv6(iArr4, qLct9R1Ik2, (iArr4[(qLct9R1Ik2 * 5) + 1] & 67108863) + i14);
                }
                int[] iArr5 = this.whjgU;
                if ((iArr5[(qLct9R1Ik2 * 5) + 1] & 1073741824) != 0) {
                    i14 = 0;
                }
                wDcZsq2 = wDcZsq(wDcZsq2, iArr5);
            }
        }
        this.wZgCypW += i14;
    }

    public final int BeCsUfuE() {
        int qLct9R1Ik = qLct9R1Ik(this.rGxYDgGQl);
        int i = this.rGxYDgGQl;
        int[] iArr = this.whjgU;
        int i2 = qLct9R1Ik * 5;
        int i3 = iArr[i2 + 3] + i;
        this.rGxYDgGQl = i3;
        this.ADIKda = HFMOOd6dn(qLct9R1Ik(i3), iArr);
        int i4 = this.whjgU[i2 + 1];
        if ((1073741824 & i4) != 0) {
            return 1;
        }
        return i4 & 67108863;
    }

    public final qQOP4G DeqBrqJkz(int i) {
        mZqYa7MrZ udFZ2CUi;
        HashMap hashMap = this.l844Z;
        if (hashMap == null || (udFZ2CUi = udFZ2CUi(i)) == null) {
            return null;
        }
        return (qQOP4G) hashMap.get(udFZ2CUi);
    }

    public final void ETXmI(int i) {
        boolean Ads_z = false;
        if (!(this.LyrUgTu <= 0)) {
            PoseTrack_ozfQRXd.ezDzCv6("Cannot call ensureStarted() while inserting");
        }
        int i2 = this.v1apS;
        if (i2 != i) {
            if (i >= i2 && i < this.O6GpiiET) {
                Ads_z = true;
            }
            if (!Ads_z) {
                PoseTrack_ozfQRXd.ezDzCv6("Started group at " + i + " must be a subgroup Ads_of the group at " + i2);
            }
            int i3 = this.rGxYDgGQl;
            int i4 = this.ADIKda;
            int i5 = this.AAWjF6fH;
            this.rGxYDgGQl = i;
            nxY6Wnl();
            this.rGxYDgGQl = i3;
            this.ADIKda = i4;
            this.AAWjF6fH = i5;
        }
    }

    public final int HFMOOd6dn(int i, int[] iArr) {
        if (i >= wZgCypW()) {
            return this.ezDzCv6.length - this.ETXmI;
        }
        int i2 = iArr[(i * 5) + 4];
        return i2 < 0 ? (this.ezDzCv6.length - this.ETXmI) + i2 + 1 : i2;
    }

    public final int HyZdy(int i, int[] iArr) {
        if (i >= wZgCypW()) {
            return this.ezDzCv6.length - this.ETXmI;
        }
        int whjgU = KP7JerG8.whjgU(i, iArr);
        return whjgU < 0 ? (this.ezDzCv6.length - this.ETXmI) + whjgU + 1 : whjgU;
    }

    public final Object IexGxNR(int i, int i2, Object obj) {
        int HyZdy = HyZdy(qLct9R1Ik(i), this.whjgU);
        int HFMOOd6dn = HFMOOd6dn(qLct9R1Ik(i + 1), this.whjgU);
        int i3 = HyZdy + i2;
        if (i3 < HyZdy || i3 >= HFMOOd6dn) {
            PoseTrack_ozfQRXd.ezDzCv6("Write to an invalid slot index " + i2 + " for group " + i);
        }
        int pCMOplmOO = pCMOplmOO(i3);
        Object[] objArr = this.ezDzCv6;
        Object obj2 = objArr[pCMOplmOO];
        objArr[pCMOplmOO] = obj;
        return obj2;
    }

    public final Object JDp16(Object obj) {
        if (this.LyrUgTu > 0) {
            LjzdkTaiR(1, this.v1apS);
        }
        Object[] objArr = this.ezDzCv6;
        int i = this.ADIKda;
        this.ADIKda = i + 1;
        Object obj2 = objArr[pCMOplmOO(i)];
        if (this.ADIKda > this.AAWjF6fH) {
            PoseTrack_ozfQRXd.ezDzCv6("Writing to an invalid slot");
        }
        this.ezDzCv6[pCMOplmOO(this.ADIKda - 1)] = obj;
        return obj2;
    }

    public final int K9OlLG() {
        return wZgCypW() - this.pCMOplmOO;
    }

    public final void LjzdkTaiR(int i, int i2) {
        if (i > 0) {
            wG8XtF(this.ADIKda, i2);
            int i3 = this.QVd7WzeM;
            int i4 = this.ETXmI;
            if (i4 < i) {
                Object[] objArr = this.ezDzCv6;
                int length = objArr.length;
                int i5 = length - i4;
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                Object[] objArr2 = new Object[max];
                for (int i6 = 0; i6 < max; i6++) {
                    objArr2[i6] = null;
                }
                int i7 = max - i5;
                int Ads_i8 = i4 + i3;
                System.arraycopy(objArr, 0, objArr2, 0, i3);
                System.arraycopy(objArr, Ads_i8, objArr2, i3 + i7, length - Ads_i8);
                this.ezDzCv6 = objArr2;
                i4 = i7;
            }
            int UI_i9 = this.AAWjF6fH;
            if (UI_i9 >= i3) {
                this.AAWjF6fH = UI_i9 + i;
            }
            this.QVd7WzeM = i3 + i;
            this.ETXmI = i4 - i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ec, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void LyrUgTu(int i, HZG6iE9 hZG6iE9) {
        int i2;
        int i3;
        mZqYa7MrZ mzqya7mrz;
        HZG6iE9 hZG6iE92 = hZG6iE9;
        int wDcZsq = wDcZsq(i, this.whjgU);
        int K9OlLG = K9OlLG();
        int rGxYDgGQl = rGxYDgGQl(i) + i;
        eQ19LYR eq19lyr = null;
        int i4 = i;
        qBgseOMd qbgseomd = null;
        loop0: while (i4 < rGxYDgGQl) {
            int i5 = i4 + 1;
            int UgSSdblux = UgSSdblux(i5);
            for (int UgSSdblux2 = UgSSdblux(i4); UgSSdblux2 < UgSSdblux; UgSSdblux2++) {
                Object obj = this.ezDzCv6[pCMOplmOO(UgSSdblux2)];
                if ((obj instanceof SAcSWdf) && (mzqya7mrz = ((SAcSWdf) obj).whjgU) != null && mzqya7mrz.f6rOkeW()) {
                    int ezDzCv6 = ezDzCv6(mzqya7mrz);
                    if (eq19lyr == null) {
                        int[] iArr = LIxaRrq7.f6rOkeW;
                        eq19lyr = new eQ19LYR();
                    }
                    if (qbgseomd == null) {
                        qbgseomd = new qBgseOMd();
                    }
                    eq19lyr.f6rOkeW(ezDzCv6);
                    qbgseomd.f6rOkeW(ezDzCv6);
                    qbgseomd.f6rOkeW(UgSSdblux2);
                } else {
                    hZG6iE92.invoke(Integer.valueOf(UgSSdblux2), obj);
                }
            }
            int wDcZsq2 = i5 < K9OlLG ? wDcZsq(i5, this.whjgU) : -1;
            if (wDcZsq2 != i4) {
                while (true) {
                    if (qbgseomd == null || eq19lyr == null || !eq19lyr.l844Z(i4)) {
                        i2 = K9OlLG;
                    } else {
                        int i6 = qbgseomd.whjgU;
                        int i7 = i6 / 2;
                        int Ads_i8 = 0;
                        int UI_i9 = 0;
                        while (Ads_i8 < i7) {
                            int i10 = Ads_i8 * 2;
                            int i11 = K9OlLG;
                            int ezDzCv62 = qbgseomd.ezDzCv6(i10);
                            if (ezDzCv62 == i4) {
                                int ezDzCv63 = qbgseomd.ezDzCv6(i10 + 1);
                                hZG6iE92.invoke(Integer.valueOf(ezDzCv63), this.ezDzCv6[pCMOplmOO(ezDzCv63)]);
                            } else if (i10 != UI_i9) {
                                int i12 = UI_i9 + 1;
                                qbgseomd.UgSSdblux(UI_i9, ezDzCv62);
                                UI_i9 += 2;
                                qbgseomd.UgSSdblux(i12, qbgseomd.ezDzCv6(i10 + 1));
                            } else {
                                UI_i9 += 2;
                            }
                            Ads_i8++;
                            hZG6iE92 = hZG6iE9;
                            K9OlLG = i11;
                        }
                        i2 = K9OlLG;
                        if (UI_i9 != i6) {
                            if (UI_i9 < 0 || UI_i9 > (i3 = qbgseomd.whjgU) || i6 < 0 || i6 > i3) {
                                break loop0;
                            }
                            if (i6 < UI_i9) {
                                Analytics_hLre3N.wZgCypW("The end index must be < start index");
                                return;
                            } else if (i6 != UI_i9) {
                                if (i6 < i3) {
                                    int[] iArr2 = qbgseomd.f6rOkeW;
                                    vgE25n5N.EdgpIq(UI_i9, i6, i3, iArr2, iArr2);
                                }
                                qbgseomd.whjgU -= i6 - UI_i9;
                            }
                        }
                    }
                    if (i4 != i && wDcZsq != wDcZsq2) {
                        i4 = wDcZsq;
                        K9OlLG = i2;
                        wDcZsq = wDcZsq(wDcZsq, this.whjgU);
                        hZG6iE92 = hZG6iE9;
                    }
                }
            } else {
                i2 = K9OlLG;
            }
            hZG6iE92 = hZG6iE9;
            wDcZsq = wDcZsq2;
            i4 = i5;
            K9OlLG = i2;
        }
    }

    public final void NypfFTf(Object obj) {
        int qLct9R1Ik = qLct9R1Ik(this.rGxYDgGQl);
        int i = (qLct9R1Ik * 5) + 1;
        if ((this.whjgU[i] & 268435456) == 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Updating the data Ads_of a group that was not created with a data slot");
        }
        Object[] objArr = this.ezDzCv6;
        int[] iArr = this.whjgU;
        objArr[pCMOplmOO(Integer.bitCount(iArr[i] >> 29) + HFMOOd6dn(qLct9R1Ik, iArr))] = obj;
    }

    public final void Nz1TwXGk(int i, int i2, int i3) {
        if (i2 > 0) {
            int i4 = this.ETXmI;
            int i5 = i + i2;
            wG8XtF(i5, i3);
            this.QVd7WzeM = i;
            this.ETXmI = i4 + i2;
            Arrays.fill(this.ezDzCv6, i, i5, (Object) null);
            int i6 = this.AAWjF6fH;
            if (i6 >= i) {
                this.AAWjF6fH = i6 - i2;
            }
        }
    }

    public final boolean O6GpiiET(int i, int i2) {
        int wZgCypW;
        int rGxYDgGQl;
        if (i2 == this.v1apS) {
            wZgCypW = this.O6GpiiET;
        } else {
            lPmhInb lpmhinb = this.K9OlLG;
            if (i2 > lpmhinb.f6rOkeW(0)) {
                rGxYDgGQl = rGxYDgGQl(i2);
            } else {
                int[] iArr = lpmhinb.whjgU;
                int min = Math.min(iArr.length, lpmhinb.ezDzCv6);
                int i3 = 0;
                while (true) {
                    if (i3 >= min) {
                        i3 = -1;
                        break;
                    }
                    if (iArr[i3] == i2) {
                        break;
                    }
                    i3++;
                }
                if (i3 < 0) {
                    rGxYDgGQl = rGxYDgGQl(i2);
                } else {
                    wZgCypW = (wZgCypW() - this.pCMOplmOO) - this.VqSO4Lt.whjgU[i3];
                }
            }
            wZgCypW = rGxYDgGQl + i2;
        }
        return i > i2 && i < wZgCypW;
    }

    public final void QVd7WzeM() {
        if (this.LyrUgTu <= 0) {
            brlA9J.whjgU("Unbalanced begin/end insert");
        }
        int i = this.LyrUgTu - 1;
        this.LyrUgTu = i;
        if (i == 0) {
            if (this.qLct9R1Ik.ezDzCv6 != this.K9OlLG.ezDzCv6) {
                PoseTrack_ozfQRXd.ezDzCv6("startGroup/endGroup mismatch while inserting");
            }
            this.O6GpiiET = (wZgCypW() - this.pCMOplmOO) - this.VqSO4Lt.ezDzCv6();
        }
    }

    public final int UgSSdblux(int i) {
        return HFMOOd6dn(qLct9R1Ik(i), this.whjgU);
    }

    public final void UhKhm3qDn(int i, Object obj) {
        int qLct9R1Ik = qLct9R1Ik(i);
        int[] iArr = this.whjgU;
        if (qLct9R1Ik >= iArr.length || (iArr[(qLct9R1Ik * 5) + 1] & 1073741824) == 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Updating the node Ads_of a group at " + i + " that was not created with as a node group");
        }
        this.ezDzCv6[pCMOplmOO(HFMOOd6dn(qLct9R1Ik, this.whjgU))] = obj;
    }

    public final Object VqSO4Lt(int i) {
        int qLct9R1Ik = qLct9R1Ik(i);
        int[] iArr = this.whjgU;
        int i2 = (qLct9R1Ik * 5) + 1;
        if ((iArr[i2] & 268435456) == 0) {
            return FIgRr.f6rOkeW;
        }
        return this.ezDzCv6[Integer.bitCount(iArr[i2] >> 29) + HFMOOd6dn(qLct9R1Ik, iArr)];
    }

    public final Object YjE2wtb2(int i) {
        int qLct9R1Ik = qLct9R1Ik(i);
        int[] iArr = this.whjgU;
        if ((iArr[(qLct9R1Ik * 5) + 1] & 1073741824) != 0) {
            return this.ezDzCv6[pCMOplmOO(HFMOOd6dn(qLct9R1Ik, iArr))];
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        r2 = r8.whjgU;
        r3 = r9 * 5;
        r4 = r0 * 5;
        r5 = r1 * 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
    
        if (r9 >= r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        defpackage.vgE25n5N.EdgpIq(r4 + r3, r3, r5, r2, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        defpackage.vgE25n5N.EdgpIq(r5, r5 + r4, r3 + r4, r2, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void efpUr(int i) {
        mZqYa7MrZ mzqya7mrz;
        int i2;
        mZqYa7MrZ mzqya7mrz2;
        int i3;
        int i4;
        int i5 = this.pCMOplmOO;
        int i6 = this.HFMOOd6dn;
        if (i6 != i) {
            if (!this.ul9uLJUM.isEmpty()) {
                int wZgCypW = wZgCypW() - this.pCMOplmOO;
                ArrayList arrayList = this.ul9uLJUM;
                if (i6 < i) {
                    for (int f6rOkeW = KP7JerG8.f6rOkeW(arrayList, i6, wZgCypW); f6rOkeW < this.ul9uLJUM.size() && (i3 = (mzqya7mrz2 = (mZqYa7MrZ) this.ul9uLJUM.get(f6rOkeW)).f6rOkeW) < 0 && (i4 = i3 + wZgCypW) < i; f6rOkeW++) {
                        mzqya7mrz2.f6rOkeW = i4;
                    }
                } else {
                    for (int f6rOkeW2 = KP7JerG8.f6rOkeW(arrayList, i, wZgCypW); f6rOkeW2 < this.ul9uLJUM.size() && (i2 = (mzqya7mrz = (mZqYa7MrZ) this.ul9uLJUM.get(f6rOkeW2)).f6rOkeW) >= 0; f6rOkeW2++) {
                        mzqya7mrz.f6rOkeW = -(wZgCypW - i2);
                    }
                }
            }
            if (i < i6) {
                i6 = i + i5;
            }
            int wZgCypW2 = wZgCypW();
            if (i6 >= wZgCypW2) {
                PoseTrack_ozfQRXd.ezDzCv6("Check failed");
            }
            while (i6 < wZgCypW2) {
                int i7 = (i6 * 5) + 2;
                int Ads_i8 = this.whjgU[i7];
                int K9OlLG = Ads_i8 > -2 ? Ads_i8 : (K9OlLG() + Ads_i8) - (-2);
                if (K9OlLG >= i) {
                    K9OlLG = -((K9OlLG() - K9OlLG) - (-2));
                }
                if (K9OlLG != Ads_i8) {
                    this.whjgU[i7] = K9OlLG;
                }
                i6++;
                if (i6 == i) {
                    i6 += i5;
                }
            }
        }
        this.HFMOOd6dn = i;
    }

    public final int ezDzCv6(mZqYa7MrZ mzqya7mrz) {
        int i = mzqya7mrz.f6rOkeW;
        return i < 0 ? K9OlLG() + i : i;
    }

    public final void f6rOkeW(int i) {
        if (i < 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Cannot seek backwards");
        }
        if (this.LyrUgTu > 0) {
            brlA9J.whjgU("Cannot call seek() while inserting");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.rGxYDgGQl + i;
        if (i2 < this.v1apS || i2 > this.O6GpiiET) {
            PoseTrack_ozfQRXd.ezDzCv6("Cannot seek outside the current group (" + this.v1apS + '-' + this.O6GpiiET + ')');
        }
        this.rGxYDgGQl = i2;
        int HFMOOd6dn = HFMOOd6dn(qLct9R1Ik(i2), this.whjgU);
        this.ADIKda = HFMOOd6dn;
        this.AAWjF6fH = HFMOOd6dn;
    }

    public final boolean j8bBm6Bc(int i, int i2) {
        if (i2 > 0) {
            ArrayList arrayList = this.ul9uLJUM;
            efpUr(i);
            if (!arrayList.isEmpty()) {
                HashMap hashMap = this.l844Z;
                int i3 = i + i2;
                int f6rOkeW = KP7JerG8.f6rOkeW(this.ul9uLJUM, i3, wZgCypW() - this.pCMOplmOO);
                if (f6rOkeW >= this.ul9uLJUM.size()) {
                    f6rOkeW--;
                }
                int i4 = f6rOkeW + 1;
                int i5 = 0;
                while (f6rOkeW >= 0) {
                    mZqYa7MrZ mzqya7mrz = (mZqYa7MrZ) this.ul9uLJUM.get(f6rOkeW);
                    int ezDzCv6 = ezDzCv6(mzqya7mrz);
                    if (ezDzCv6 < i) {
                        break;
                    }
                    if (ezDzCv6 < i3) {
                        mzqya7mrz.f6rOkeW = Integer.MIN_VALUE;
                        if (hashMap != null) {
                        }
                        if (i5 == 0) {
                            i5 = f6rOkeW + 1;
                        }
                        i4 = f6rOkeW;
                    }
                    f6rOkeW--;
                }
                r0 = i4 < i5;
                if (r0) {
                    this.ul9uLJUM.subList(i4, i5).clear();
                }
            }
            this.HFMOOd6dn = i;
            this.pCMOplmOO += i2;
            int i6 = this.yzolvGg;
            if (i6 > i) {
                this.yzolvGg = Math.max(i, i6 - i2);
            }
            int i7 = this.O6GpiiET;
            if (i7 >= this.HFMOOd6dn) {
                this.O6GpiiET = i7 - i2;
            }
            int Ads_i8 = this.v1apS;
            if (Ads_i8 >= 0 && (this.whjgU[(qLct9R1Ik(Ads_i8) * 5) + 1] & 67108864) != 0) {
                w1oFEcp8(Ads_i8);
            }
        }
        return r0;
    }

    public final void jFnKp() {
        int i = this.O6GpiiET;
        this.rGxYDgGQl = i;
        this.ADIKda = HFMOOd6dn(qLct9R1Ik(i), this.whjgU);
    }

    public final boolean kYyJL6z(int i) {
        return (this.whjgU[(qLct9R1Ik(i) * 5) + 1] & 1073741824) != 0;
    }

    public final void l844Z(boolean Ads_z) {
        this.LjzdkTaiR = true;
        if (Ads_z && this.K9OlLG.ezDzCv6 == 0) {
            efpUr(K9OlLG());
            wG8XtF(this.ezDzCv6.length - this.ETXmI, this.HFMOOd6dn);
            int i = this.QVd7WzeM;
            Arrays.fill(this.ezDzCv6, i, this.ETXmI + i, (Object) null);
            rDKpR1();
        }
        int[] iArr = this.whjgU;
        int i2 = this.HFMOOd6dn;
        Object[] objArr = this.ezDzCv6;
        int i3 = this.QVd7WzeM;
        ArrayList arrayList = this.ul9uLJUM;
        HashMap hashMap = this.l844Z;
        Gd97N gd97N = this.UgSSdblux;
        C5oBVE c5oBVE = this.f6rOkeW;
        if (!c5oBVE.wZgCypW) {
            brlA9J.f6rOkeW("Unexpected writer close()");
        }
        c5oBVE.wZgCypW = false;
        c5oBVE.ADIKda = iArr;
        c5oBVE.AAWjF6fH = i2;
        c5oBVE.QVd7WzeM = objArr;
        c5oBVE.ETXmI = i3;
        c5oBVE.VqSO4Lt = arrayList;
        c5oBVE.qLct9R1Ik = hashMap;
        c5oBVE.rj2oTU = gd97N;
    }

    public final boolean lfEweIeJ() {
        if (this.LyrUgTu != 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Cannot remove group while inserting");
        }
        int i = this.rGxYDgGQl;
        int i2 = this.ADIKda;
        int HFMOOd6dn = HFMOOd6dn(qLct9R1Ik(i), this.whjgU);
        int BeCsUfuE = BeCsUfuE();
        DeqBrqJkz(this.v1apS);
        qBgseOMd qbgseomd = this.kYyJL6z;
        if (qbgseomd != null) {
            while (true) {
                int i3 = qbgseomd.whjgU;
                if (i3 == 0) {
                    break;
                }
                if (i3 == 0) {
                    MLInfer_w0AmcI.rGxYDgGQl("IntList Net_is empty.");
                    return false;
                }
                if (qbgseomd.f6rOkeW[0] < i) {
                    break;
                }
                EffectDef_r20.Je7HgT(qbgseomd);
            }
        }
        boolean j8bBm6Bc = j8bBm6Bc(i, this.rGxYDgGQl - i);
        Nz1TwXGk(HFMOOd6dn, this.ADIKda - HFMOOd6dn, i - 1);
        this.rGxYDgGQl = i;
        this.ADIKda = i2;
        this.wZgCypW -= BeCsUfuE;
        return j8bBm6Bc;
    }

    public final void nccOKIk2y(C5oBVE c5oBVE, int i) {
        if (this.LyrUgTu <= 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Check failed");
        }
        if (i == 0 && this.rGxYDgGQl == 0 && this.f6rOkeW.AAWjF6fH == 0) {
            int[] iArr = c5oBVE.ADIKda;
            int i2 = iArr[(i * 5) + 3];
            int i3 = c5oBVE.AAWjF6fH;
            if (i2 == i3) {
                int[] iArr2 = this.whjgU;
                Object[] objArr = this.ezDzCv6;
                ArrayList arrayList = this.ul9uLJUM;
                HashMap hashMap = this.l844Z;
                Gd97N gd97N = this.UgSSdblux;
                Object[] objArr2 = c5oBVE.QVd7WzeM;
                int i4 = c5oBVE.ETXmI;
                HashMap hashMap2 = c5oBVE.qLct9R1Ik;
                Gd97N gd97N2 = c5oBVE.rj2oTU;
                this.whjgU = iArr;
                this.ezDzCv6 = objArr2;
                this.ul9uLJUM = c5oBVE.VqSO4Lt;
                this.HFMOOd6dn = i3;
                this.pCMOplmOO = (iArr.length / 5) - i3;
                this.QVd7WzeM = i4;
                this.ETXmI = objArr2.length - i4;
                this.yzolvGg = i3;
                this.l844Z = hashMap2;
                this.UgSSdblux = gd97N2;
                c5oBVE.ADIKda = iArr2;
                c5oBVE.AAWjF6fH = 0;
                c5oBVE.QVd7WzeM = objArr;
                c5oBVE.ETXmI = 0;
                c5oBVE.VqSO4Lt = arrayList;
                c5oBVE.qLct9R1Ik = hashMap;
                c5oBVE.rj2oTU = gd97N;
                return;
            }
        }
        yCstJF ETXmI = c5oBVE.ETXmI();
        try {
            Graphics_ucfY3hUbt.u7AVZt5(ETXmI, i, this, true, true, false);
            ETXmI.l844Z(true);
        } catch (Throwable th) {
            ETXmI.l844Z(false);
            throw th;
        }
    }

    public final void nxY6Wnl() {
        if (this.LyrUgTu != 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Key must be supplied when inserting");
        }
        ss1 ss1Var = FIgRr.f6rOkeW;
        vnhhF08tq(ss1Var, ss1Var, false, 0);
    }

    public final int pCMOplmOO(int i) {
        return (this.ETXmI * (i < this.QVd7WzeM ? 0 : 1)) + i;
    }

    public final int qLct9R1Ik(int i) {
        return (this.pCMOplmOO * (i < this.HFMOOd6dn ? 0 : 1)) + i;
    }

    public final void rDKpR1() {
        int i;
        qBgseOMd qbgseomd = this.kYyJL6z;
        if (qbgseomd != null) {
            while (qbgseomd.whjgU != 0) {
                int Je7HgT = EffectDef_r20.Je7HgT(qbgseomd);
                int qLct9R1Ik = qLct9R1Ik(Je7HgT);
                int i2 = Je7HgT + 1;
                int rGxYDgGQl = rGxYDgGQl(Je7HgT) + Je7HgT;
                while (true) {
                    if (i2 >= rGxYDgGQl) {
                        i = 0;
                        break;
                    } else {
                        if ((this.whjgU[(qLct9R1Ik(i2) * 5) + 1] & 201326592) != 0) {
                            i = 1;
                            break;
                        }
                        i2 += rGxYDgGQl(i2);
                    }
                }
                int[] iArr = this.whjgU;
                int i3 = (qLct9R1Ik * 5) + 1;
                int i4 = iArr[i3];
                if (((67108864 & i4) != 0 ? 1 : 0) != i) {
                    iArr[i3] = (i << 26) | ((-67108865) & i4);
                    int wDcZsq = wDcZsq(Je7HgT, iArr);
                    if (wDcZsq >= 0) {
                        EffectDef_r20.LyrUgTu(qbgseomd, wDcZsq);
                    }
                }
            }
        }
    }

    public final int rGxYDgGQl(int i) {
        return this.whjgU[(qLct9R1Ik(i) * 5) + 3];
    }

    public final Object rj2oTU(int i) {
        int qLct9R1Ik = qLct9R1Ik(i);
        int[] iArr = this.whjgU;
        int i2 = qLct9R1Ik * 5;
        int i3 = iArr[i2 + 1];
        if ((536870912 & i3) == 0) {
            return null;
        }
        return this.ezDzCv6[Integer.bitCount(i3 >> 30) + iArr[i2 + 4]];
    }

    public final String toString() {
        return "SlotWriter(current = " + this.rGxYDgGQl + " end=" + this.O6GpiiET + " size = " + K9OlLG() + " gap=" + this.HFMOOd6dn + '-' + (this.HFMOOd6dn + this.pCMOplmOO) + ')';
    }

    public final mZqYa7MrZ udFZ2CUi(int i) {
        ArrayList arrayList;
        int ul9uLJUM;
        if (i < 0 || i >= K9OlLG() || (ul9uLJUM = KP7JerG8.ul9uLJUM((arrayList = this.ul9uLJUM), i, K9OlLG())) < 0) {
            return null;
        }
        return (mZqYa7MrZ) arrayList.get(ul9uLJUM);
    }

    public final void ul9uLJUM() {
        int i = this.LyrUgTu;
        this.LyrUgTu = i + 1;
        if (i == 0) {
            this.VqSO4Lt.ul9uLJUM((wZgCypW() - this.pCMOplmOO) - this.O6GpiiET);
        }
    }

    public final void v1apS(int i) {
        if (i > 0) {
            int i2 = this.rGxYDgGQl;
            efpUr(i2);
            int i3 = this.HFMOOd6dn;
            int i4 = this.pCMOplmOO;
            int[] iArr = this.whjgU;
            int length = iArr.length / 5;
            int i5 = length - i4;
            if (i4 < i) {
                int max = Math.max(Math.max(length * 2, i5 + i), 32);
                int[] iArr2 = new int[max * 5];
                int i6 = max - i5;
                vgE25n5N.EdgpIq(0, 0, i3 * 5, iArr, iArr2);
                vgE25n5N.EdgpIq((i3 + i6) * 5, (i4 + i3) * 5, length * 5, iArr, iArr2);
                this.whjgU = iArr2;
                i4 = i6;
            }
            int i7 = this.O6GpiiET;
            if (i7 >= i3) {
                this.O6GpiiET = i7 + i;
            }
            int Ads_i8 = i3 + i;
            this.HFMOOd6dn = Ads_i8;
            this.pCMOplmOO = i4 - i;
            int ADIKda = ADIKda(i5 > 0 ? UgSSdblux(i2 + i) : 0, this.yzolvGg >= i3 ? this.QVd7WzeM : 0, this.ETXmI, this.ezDzCv6.length);
            for (int UI_i9 = i3; UI_i9 < Ads_i8; UI_i9++) {
                this.whjgU[(UI_i9 * 5) + 4] = ADIKda;
            }
            int i10 = this.yzolvGg;
            if (i10 >= i3) {
                this.yzolvGg = i10 + i;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void vnhhF08tq(Object obj, Object obj2, boolean Ads_z, int i) {
        int i2;
        int i3 = this.v1apS;
        Object[] objArr = this.LyrUgTu > 0;
        this.qLct9R1Ik.ul9uLJUM(this.wZgCypW);
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (objArr == true) {
            int i4 = this.rGxYDgGQl;
            int HFMOOd6dn = HFMOOd6dn(qLct9R1Ik(i4), this.whjgU);
            v1apS(1);
            this.ADIKda = HFMOOd6dn;
            this.AAWjF6fH = HFMOOd6dn;
            int qLct9R1Ik = qLct9R1Ik(i4);
            int i5 = obj != ss1Var ? 1 : 0;
            int i6 = (Ads_z || obj2 == ss1Var) ? 0 : 1;
            int ADIKda = ADIKda(HFMOOd6dn, this.QVd7WzeM, this.ETXmI, this.ezDzCv6.length);
            if (ADIKda >= 0 && this.yzolvGg < i4) {
                ADIKda = -(((this.ezDzCv6.length - this.ETXmI) - ADIKda) + 1);
            }
            int[] iArr = this.whjgU;
            int i7 = this.v1apS;
            int Ads_i8 = qLct9R1Ik * 5;
            iArr[Ads_i8] = i;
            iArr[Ads_i8 + 1] = ((Ads_z ? 1 : 0) << 30) | (i5 << 29) | (i6 << 28);
            iArr[Ads_i8 + 2] = i7;
            iArr[Ads_i8 + 3] = 0;
            iArr[Ads_i8 + 4] = ADIKda;
            int UI_i9 = (Ads_z ? 1 : 0) + i5 + i6;
            if (UI_i9 > 0) {
                LjzdkTaiR(UI_i9, i4);
                Object[] objArr2 = this.ezDzCv6;
                int i10 = this.ADIKda;
                if (Ads_z) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                if (i5 != 0) {
                    objArr2[i10] = obj;
                    i10++;
                }
                if (i6 != 0) {
                    objArr2[i10] = obj2;
                    i10++;
                }
                this.ADIKda = i10;
            }
            this.wZgCypW = 0;
            i2 = i4 + 1;
            this.v1apS = i4;
            this.rGxYDgGQl = i2;
            if (i3 >= 0) {
                DeqBrqJkz(i3);
            }
        } else {
            this.K9OlLG.ul9uLJUM(i3);
            this.VqSO4Lt.ul9uLJUM((wZgCypW() - this.pCMOplmOO) - this.O6GpiiET);
            int i11 = this.rGxYDgGQl;
            int qLct9R1Ik2 = qLct9R1Ik(i11);
            if (!EffectDef_kpF3wsvz.efpUr(obj2, ss1Var)) {
                if (Ads_z) {
                    UhKhm3qDn(this.rGxYDgGQl, obj2);
                } else {
                    NypfFTf(obj2);
                }
            }
            this.ADIKda = HyZdy(qLct9R1Ik2, this.whjgU);
            this.AAWjF6fH = HFMOOd6dn(qLct9R1Ik(this.rGxYDgGQl + 1), this.whjgU);
            int[] iArr2 = this.whjgU;
            int i12 = qLct9R1Ik2 * 5;
            this.wZgCypW = iArr2[i12 + 1] & 67108863;
            this.v1apS = i11;
            this.rGxYDgGQl = i11 + 1;
            i2 = i11 + iArr2[i12 + 3];
        }
        this.O6GpiiET = i2;
    }

    public final void w1oFEcp8(int i) {
        if (i >= 0) {
            qBgseOMd qbgseomd = this.kYyJL6z;
            if (qbgseomd == null) {
                qbgseomd = new qBgseOMd();
                this.kYyJL6z = qbgseomd;
            }
            EffectDef_r20.LyrUgTu(qbgseomd, i);
        }
    }

    public final int wDcZsq(int i, int[] iArr) {
        int i2 = iArr[(qLct9R1Ik(i) * 5) + 2];
        return i2 > -2 ? i2 : (K9OlLG() + i2) - (-2);
    }

    public final void wG8XtF(int i, int i2) {
        int i3 = this.ETXmI;
        int i4 = this.QVd7WzeM;
        int i5 = this.yzolvGg;
        if (i4 != i) {
            Object[] objArr = this.ezDzCv6;
            if (i < i4) {
                System.arraycopy(objArr, i, objArr, i + i3, i4 - i);
            } else {
                int i6 = i4 + i3;
                System.arraycopy(objArr, i6, objArr, i4, (i + i3) - i6);
            }
        }
        int min = Math.min(i2 + 1, K9OlLG());
        if (i5 != min) {
            int length = this.ezDzCv6.length - i3;
            if (min < i5) {
                int qLct9R1Ik = qLct9R1Ik(min);
                int qLct9R1Ik2 = qLct9R1Ik(i5);
                int i7 = this.HFMOOd6dn;
                while (qLct9R1Ik < qLct9R1Ik2) {
                    int Ads_i8 = (qLct9R1Ik * 5) + 4;
                    int UI_i9 = this.whjgU[Ads_i8];
                    if (UI_i9 < 0) {
                        PoseTrack_ozfQRXd.ezDzCv6("Unexpected anchor value, expected a positive anchor");
                    }
                    this.whjgU[Ads_i8] = -((length - UI_i9) + 1);
                    qLct9R1Ik++;
                    if (qLct9R1Ik == i7) {
                        qLct9R1Ik += this.pCMOplmOO;
                    }
                }
            } else {
                int qLct9R1Ik3 = qLct9R1Ik(i5);
                int qLct9R1Ik4 = qLct9R1Ik(min);
                while (qLct9R1Ik3 < qLct9R1Ik4) {
                    int i10 = (qLct9R1Ik3 * 5) + 4;
                    int i11 = this.whjgU[i10];
                    if (i11 >= 0) {
                        PoseTrack_ozfQRXd.ezDzCv6("Unexpected anchor value, expected a negative anchor");
                    }
                    this.whjgU[i10] = i11 + length + 1;
                    qLct9R1Ik3++;
                    if (qLct9R1Ik3 == this.HFMOOd6dn) {
                        qLct9R1Ik3 += this.pCMOplmOO;
                    }
                }
            }
            this.yzolvGg = min;
        }
        this.QVd7WzeM = i;
    }

    public final int wZgCypW() {
        return this.whjgU.length / 5;
    }

    public final mZqYa7MrZ whjgU(int i) {
        ArrayList arrayList = this.ul9uLJUM;
        int ul9uLJUM = KP7JerG8.ul9uLJUM(arrayList, i, K9OlLG());
        if (ul9uLJUM >= 0) {
            return (mZqYa7MrZ) arrayList.get(ul9uLJUM);
        }
        if (i > this.HFMOOd6dn) {
            i = -(K9OlLG() - i);
        }
        mZqYa7MrZ mzqya7mrz = new mZqYa7MrZ(i);
        arrayList.add(-(ul9uLJUM + 1), mzqya7mrz);
        return mzqya7mrz;
    }

    public final void yzolvGg(int i, int i2, int i3) {
        if (i >= this.HFMOOd6dn) {
            i = -((K9OlLG() - i) + 2);
        }
        while (i3 < i2) {
            this.whjgU[(qLct9R1Ik(i3) * 5) + 2] = i;
            int i4 = this.whjgU[(qLct9R1Ik(i3) * 5) + 3] + i3;
            yzolvGg(i3, i4, i3 + 1);
            i3 = i4;
        }
    }
}
