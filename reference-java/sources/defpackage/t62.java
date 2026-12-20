package defpackage;

import android.util.SparseArray;
import java.Ads_io.EOFException;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class t62 implements Y9v3dfF5 {
    public long[] AAWjF6fH;
    public long[] ADIKda;
    public int[] ETXmI;
    public yc0 HFMOOd6dn;
    public boolean JDp16;
    public int K9OlLG;
    public int LjzdkTaiR;
    public tBANy[] LyrUgTu;
    public long O6GpiiET;
    public int[] QVd7WzeM;
    public i42 UgSSdblux;
    public int VqSO4Lt;
    public boolean YjE2wtb2;
    public boolean efpUr;
    public final WorkMgr_w0 ezDzCv6;
    public final MediaCodec_rgehlSVK f6rOkeW;
    public int kYyJL6z;
    public p62 l844Z;
    public int lfEweIeJ;
    public boolean nccOKIk2y;
    public int pCMOplmOO;
    public int qLct9R1Ik;
    public long rDKpR1;
    public long rGxYDgGQl;
    public long rj2oTU;
    public boolean u7AVZt5;
    public final Model3D_ts1 ul9uLJUM;
    public long v1apS;
    public boolean wDcZsq;
    public i42 wG8XtF;
    public int wZgCypW;
    public final Graphics_dVNAZ1rfE whjgU;
    public long[] yzolvGg;

    public t62(mbcmDHmU mbcmdhmu, Model3D_ts1 ts1Var, WorkMgr_kKz4q kkz4q) {
        this.ul9uLJUM = ts1Var;
        MediaCodec_rgehlSVK rgehlsvk = new MediaCodec_rgehlSVK();
        rgehlsvk.whjgU = mbcmdhmu;
        rgehlsvk.ezDzCv6 = new xi0(32);
        uJBfz2bD ujbfz2bd = new uJBfz2bD(0L);
        rgehlsvk.ul9uLJUM = ujbfz2bd;
        rgehlsvk.l844Z = ujbfz2bd;
        rgehlsvk.UgSSdblux = ujbfz2bd;
        this.f6rOkeW = rgehlsvk;
        this.whjgU = new Graphics_dVNAZ1rfE(5);
        this.pCMOplmOO = 1000;
        this.ADIKda = new long[1000];
        this.AAWjF6fH = new long[1000];
        this.yzolvGg = new long[1000];
        this.ETXmI = new int[1000];
        this.QVd7WzeM = new int[1000];
        this.LyrUgTu = new tBANy[1000];
        this.ezDzCv6 = new WorkMgr_w0(26, (byte) 0);
        this.rj2oTU = Long.MIN_VALUE;
        this.O6GpiiET = Long.MIN_VALUE;
        this.v1apS = Long.MIN_VALUE;
        this.efpUr = true;
        this.nccOKIk2y = true;
        this.YjE2wtb2 = true;
        this.rGxYDgGQl = Long.MIN_VALUE;
        this.LjzdkTaiR = -1;
        this.kYyJL6z = -1;
    }

    public final int AAWjF6fH(int i, long j, int i2, boolean Ads_z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.yzolvGg[i];
            if (j2 > j) {
                break;
            }
            if (!Ads_z || (this.ETXmI[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.pCMOplmOO) {
                i = 0;
            }
        }
        return i3;
    }

    public final void ADIKda(i42 i42Var, ax1 ax1Var) {
        i42 i42Var2 = this.UgSSdblux;
        g02 g02Var = i42Var2 == null ? null : i42Var2.rj2oTU;
        this.UgSSdblux = i42Var;
        g02 g02Var2 = i42Var.rj2oTU;
        this.ul9uLJUM.getClass();
        int i = g02Var2 != null ? 1 : 0;
        f32 f32Var = new f32(i42Var);
        f32Var.nxY6Wnl = i;
        ax1Var.ADIKda = new i42(f32Var);
        ax1Var.AAWjF6fH = this.HFMOOd6dn;
        if (i42Var2 == null || !Objects.equals(g02Var, g02Var2)) {
            yc0 yc0Var = g02Var2 != null ? new yc0(15, new e42(new h42())) : null;
            this.HFMOOd6dn = yc0Var;
            ax1Var.AAWjF6fH = yc0Var;
        }
    }

    public final int ETXmI(int i) {
        int i2 = this.VqSO4Lt + i;
        int i3 = this.pCMOplmOO;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized boolean K9OlLG(long j, boolean Ads_z) {
        Throwable th;
        t62 t62Var;
        t62 t62Var2;
        long j2;
        int AAWjF6fH;
        try {
            try {
                synchronized (this) {
                    try {
                        this.qLct9R1Ik = 0;
                        MediaCodec_rgehlSVK rgehlsvk = this.f6rOkeW;
                        rgehlsvk.l844Z = (uJBfz2bD) rgehlsvk.ul9uLJUM;
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            t62Var = this;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        t62Var = this;
                        while (true) {
                            try {
                                try {
                                    throw th;
                                } catch (Throwable th4) {
                                    th = th4;
                                    th = th;
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                t62Var = this;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        try {
            int ETXmI = ETXmI(0);
            long j3 = this.rGxYDgGQl;
            long j4 = this.v1apS;
            if (j3 != Long.MIN_VALUE) {
                try {
                    j4 = Math.min(j4, j3);
                } catch (Throwable th8) {
                    th = th8;
                    t62Var = this;
                    throw th;
                }
            }
            int i = this.qLct9R1Ik;
            int i2 = this.wZgCypW;
            if ((i != i2) && j >= this.yzolvGg[ETXmI]) {
                if (j > j4) {
                    if (Ads_z) {
                        Ads_z = true;
                    }
                }
                if (this.YjE2wtb2) {
                    AAWjF6fH = i2 - i;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= AAWjF6fH) {
                            t62Var2 = this;
                            j2 = j;
                            if (!Ads_z) {
                                AAWjF6fH = -1;
                            }
                        } else {
                            if (this.yzolvGg[ETXmI] >= j) {
                                t62Var2 = this;
                                j2 = j;
                                AAWjF6fH = i3;
                                break;
                            }
                            ETXmI++;
                            if (ETXmI == this.pCMOplmOO) {
                                ETXmI = 0;
                            }
                            i3++;
                        }
                    }
                } else {
                    t62Var2 = this;
                    j2 = j;
                    AAWjF6fH = t62Var2.AAWjF6fH(ETXmI, j2, i2 - i, true);
                }
                if (AAWjF6fH == -1) {
                    return false;
                }
                t62Var2.rj2oTU = j2;
                t62Var2.qLct9R1Ik += AAWjF6fH;
                return true;
            }
            t62Var2 = this;
            return false;
        } catch (Throwable th9) {
            th = th9;
            t62Var = this;
            th = th;
            throw th;
        }
    }

    public final synchronized i42 LyrUgTu() {
        if (this.efpUr) {
            return null;
        }
        return this.wG8XtF;
    }

    public final long QVd7WzeM(int i) {
        long j = this.O6GpiiET;
        int i2 = 0;
        long j2 = Long.MIN_VALUE;
        if (i != 0) {
            int ETXmI = ETXmI(i - 1);
            for (int i3 = 0; i3 < i; i3++) {
                j2 = Math.max(j2, this.yzolvGg[ETXmI]);
                if ((this.ETXmI[ETXmI] & 1) != 0) {
                    break;
                }
                ETXmI--;
                if (ETXmI == -1) {
                    ETXmI = this.pCMOplmOO - 1;
                }
            }
        }
        this.O6GpiiET = Math.max(j, j2);
        this.wZgCypW -= i;
        int i4 = this.K9OlLG + i;
        this.K9OlLG = i4;
        int i5 = this.VqSO4Lt + i;
        this.VqSO4Lt = i5;
        int i6 = this.pCMOplmOO;
        if (i5 >= i6) {
            this.VqSO4Lt = i5 - i6;
        }
        int i7 = this.qLct9R1Ik - i;
        this.qLct9R1Ik = i7;
        if (i7 < 0) {
            this.qLct9R1Ik = 0;
        }
        while (true) {
            WorkMgr_w0 w0Var = this.ezDzCv6;
            SparseArray sparseArray = (SparseArray) w0Var.QVd7WzeM;
            if (i2 >= sparseArray.size() - 1) {
                break;
            }
            int Ads_i8 = i2 + 1;
            if (i4 < sparseArray.keyAt(Ads_i8)) {
                break;
            }
            ((iz1) w0Var.ETXmI).mo305wZgCypW(sparseArray.valueAt(i2));
            sparseArray.removeAt(i2);
            int UI_i9 = w0Var.AAWjF6fH;
            if (UI_i9 > 0) {
                w0Var.AAWjF6fH = UI_i9 - 1;
            }
            i2 = Ads_i8;
        }
        if (this.wZgCypW != 0) {
            return this.AAWjF6fH[this.VqSO4Lt];
        }
        int i10 = this.VqSO4Lt;
        if (i10 == 0) {
            i10 = this.pCMOplmOO;
        }
        return this.AAWjF6fH[i10 - 1] + this.QVd7WzeM[r12];
    }

    @Override // defpackage.Y9v3dfF5
    public final void UgSSdblux(xi0 xi0Var, int i, int i2) {
        while (true) {
            MediaCodec_rgehlSVK rgehlsvk = this.f6rOkeW;
            if (i <= 0) {
                rgehlsvk.getClass();
                return;
            }
            int ezDzCv6 = rgehlsvk.ezDzCv6(i);
            uJBfz2bD ujbfz2bd = (uJBfz2bD) rgehlsvk.UgSSdblux;
            uvAWn uvawn = (uvAWn) ujbfz2bd.QVd7WzeM;
            byte[] bArr = uvawn.f6rOkeW;
            long j = rgehlsvk.f6rOkeW - ujbfz2bd.ADIKda;
            uvawn.getClass();
            xi0Var.j8bBm6Bc(bArr, (int) j, ezDzCv6);
            i -= ezDzCv6;
            long j2 = rgehlsvk.f6rOkeW + ezDzCv6;
            rgehlsvk.f6rOkeW = j2;
            uJBfz2bD ujbfz2bd2 = (uJBfz2bD) rgehlsvk.UgSSdblux;
            if (j2 == ujbfz2bd2.AAWjF6fH) {
                rgehlsvk.UgSSdblux = (uJBfz2bD) ujbfz2bd2.ETXmI;
            }
        }
    }

    @Override // defpackage.Y9v3dfF5
    public final int ezDzCv6(qs1 qs1Var, int i, boolean Ads_z) {
        MediaCodec_rgehlSVK rgehlsvk = this.f6rOkeW;
        int ezDzCv6 = rgehlsvk.ezDzCv6(i);
        uJBfz2bD ujbfz2bd = (uJBfz2bD) rgehlsvk.UgSSdblux;
        uvAWn uvawn = (uvAWn) ujbfz2bd.QVd7WzeM;
        byte[] bArr = uvawn.f6rOkeW;
        long j = rgehlsvk.f6rOkeW - ujbfz2bd.ADIKda;
        uvawn.getClass();
        int ADIKda = qs1Var.ADIKda(bArr, (int) j, ezDzCv6);
        if (ADIKda == -1) {
            if (Ads_z) {
                return -1;
            }
            throw new EOFException();
        }
        long j2 = rgehlsvk.f6rOkeW + ADIKda;
        rgehlsvk.f6rOkeW = j2;
        uJBfz2bD ujbfz2bd2 = (uJBfz2bD) rgehlsvk.UgSSdblux;
        if (j2 == ujbfz2bd2.AAWjF6fH) {
            rgehlsvk.UgSSdblux = (uJBfz2bD) ujbfz2bd2.ETXmI;
        }
        return ADIKda;
    }

    public final void f6rOkeW() {
        long QVd7WzeM;
        MediaCodec_rgehlSVK rgehlsvk = this.f6rOkeW;
        synchronized (this) {
            int i = this.wZgCypW;
            QVd7WzeM = i == 0 ? -1L : QVd7WzeM(i);
        }
        rgehlsvk.whjgU(QVd7WzeM);
    }

    @Override // defpackage.Y9v3dfF5
    public final void l844Z(i42 i42Var) {
        boolean Ads_z;
        synchronized (this) {
            Ads_z = false;
            try {
                this.efpUr = false;
                if (!Objects.equals(i42Var, this.wG8XtF)) {
                    WorkMgr_w0 w0Var = this.ezDzCv6;
                    if (!(((SparseArray) w0Var.QVd7WzeM).size() == 0)) {
                        if (((s62) ((SparseArray) w0Var.QVd7WzeM).valueAt(r2.size() - 1)).f6rOkeW.equals(i42Var)) {
                            this.wG8XtF = ((s62) ((SparseArray) w0Var.QVd7WzeM).valueAt(UI_r6.size() - 1)).f6rOkeW;
                            boolean z2 = this.YjE2wtb2;
                            i42 i42Var2 = this.wG8XtF;
                            String str = i42Var2.wZgCypW;
                            this.YjE2wtb2 = z2 & (n.UgSSdblux(str) != 1 && n.ul9uLJUM(str, i42Var2.QVd7WzeM));
                            this.wDcZsq = false;
                            Ads_z = true;
                        }
                    }
                    this.wG8XtF = i42Var;
                    boolean z22 = this.YjE2wtb2;
                    i42 i42Var22 = this.wG8XtF;
                    String str2 = i42Var22.wZgCypW;
                    this.YjE2wtb2 = z22 & (n.UgSSdblux(str2) != 1 && n.ul9uLJUM(str2, i42Var22.QVd7WzeM));
                    this.wDcZsq = false;
                    Ads_z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        p62 p62Var = this.l844Z;
        if (p62Var == null || !Ads_z) {
            return;
        }
        p62Var.LjzdkTaiR.post(p62Var.O6GpiiET);
    }

    public final void pCMOplmOO(int i, int i2) {
        uJBfz2bD ujbfz2bd;
        if (i2 == 0) {
            MediaCodec_rgehlSVK rgehlsvk = this.f6rOkeW;
            long j = rgehlsvk.f6rOkeW;
            long j2 = j - i;
            mbcmDHmU mbcmdhmu = (mbcmDHmU) rgehlsvk.whjgU;
            PoseTrack_ATPsxy9L.IexGxNR(j2 <= j);
            rgehlsvk.f6rOkeW = j2;
            if (j2 != 0) {
                uJBfz2bD ujbfz2bd2 = (uJBfz2bD) rgehlsvk.ul9uLJUM;
                if (j2 != ujbfz2bd2.ADIKda) {
                    while (true) {
                        long j3 = rgehlsvk.f6rOkeW;
                        long j4 = ujbfz2bd2.AAWjF6fH;
                        ujbfz2bd = (uJBfz2bD) ujbfz2bd2.ETXmI;
                        if (j3 <= j4) {
                            break;
                        } else {
                            ujbfz2bd2 = ujbfz2bd;
                        }
                    }
                    ujbfz2bd.getClass();
                    if (((uvAWn) ujbfz2bd.QVd7WzeM) != null) {
                        mbcmdhmu.LyrUgTu(ujbfz2bd);
                        ujbfz2bd.QVd7WzeM = null;
                        ujbfz2bd.ETXmI = null;
                    }
                    uJBfz2bD ujbfz2bd3 = new uJBfz2bD(ujbfz2bd2.AAWjF6fH);
                    ujbfz2bd2.ETXmI = ujbfz2bd3;
                    if (rgehlsvk.f6rOkeW == ujbfz2bd2.AAWjF6fH) {
                        ujbfz2bd2 = ujbfz2bd3;
                    }
                    rgehlsvk.UgSSdblux = ujbfz2bd2;
                    if (((uJBfz2bD) rgehlsvk.l844Z) == ujbfz2bd) {
                        rgehlsvk.l844Z = ujbfz2bd3;
                        return;
                    }
                    return;
                }
            }
            uJBfz2bD ujbfz2bd4 = (uJBfz2bD) rgehlsvk.ul9uLJUM;
            if (((uvAWn) ujbfz2bd4.QVd7WzeM) != null) {
                mbcmdhmu.LyrUgTu(ujbfz2bd4);
                ujbfz2bd4.QVd7WzeM = null;
                ujbfz2bd4.ETXmI = null;
            }
            uJBfz2bD ujbfz2bd5 = new uJBfz2bD(rgehlsvk.f6rOkeW);
            rgehlsvk.ul9uLJUM = ujbfz2bd5;
            rgehlsvk.l844Z = ujbfz2bd5;
            rgehlsvk.UgSSdblux = ujbfz2bd5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0132, code lost:
    
        if (((defpackage.s62) ((android.util.SparseArray) r0.QVd7WzeM).valueAt(r2.size() - 1)).f6rOkeW.equals(r18.wG8XtF) == false) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.Y9v3dfF5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM(long j, int i, int i2, int i3, tBANy tbany) {
        int i4;
        int i5;
        if (this.JDp16) {
            if (Math.abs(j - this.rDKpR1) <= 1000) {
                int i6 = this.lfEweIeJ;
                if (i6 > 1) {
                    this.lfEweIeJ = i6 - 1;
                } else {
                    this.JDp16 = false;
                }
                pCMOplmOO(i2, i3);
                return;
            }
            if ((i & 1) == 0 || j <= this.v1apS + 1000) {
                pCMOplmOO(i2, i3);
                return;
            }
            this.JDp16 = false;
        }
        int i7 = i & 1;
        if (this.nccOKIk2y) {
            if (i7 == 0) {
                pCMOplmOO(i2, i3);
                return;
            }
            this.nccOKIk2y = false;
        }
        if (this.YjE2wtb2) {
            if (j < this.rj2oTU) {
                pCMOplmOO(i2, i3);
                return;
            }
            if (i7 == 0) {
                if (!this.wDcZsq) {
                    EffectDef_ZbzY8.EdgpIq("Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.wG8XtF)));
                    this.wDcZsq = true;
                }
                i4 = i | 1;
                long j2 = (this.f6rOkeW.f6rOkeW - i2) - i3;
                synchronized (this) {
                    try {
                        int Ads_i8 = this.wZgCypW;
                        if (Ads_i8 > 0) {
                            int ETXmI = ETXmI(Ads_i8 - 1);
                            PoseTrack_ATPsxy9L.IexGxNR(this.AAWjF6fH[ETXmI] + ((long) this.QVd7WzeM[ETXmI]) <= j2);
                        }
                        int UI_i9 = 536870912 & i4;
                        this.u7AVZt5 = UI_i9 != 0;
                        this.v1apS = Math.max(this.v1apS, j);
                        int i10 = this.K9OlLG;
                        int i11 = this.wZgCypW;
                        int i12 = i10 + i11;
                        long j3 = this.rGxYDgGQl;
                        if (j3 != Long.MIN_VALUE && this.LjzdkTaiR == -1) {
                            if (j >= j3) {
                                int i13 = this.kYyJL6z;
                                if (i13 == -1) {
                                    this.kYyJL6z = i12;
                                    i13 = i12;
                                }
                                int i14 = (i12 - i13) + 1;
                                int i15 = i4 & 1;
                                i42 i42Var = this.wG8XtF;
                                int i16 = 16;
                                if (i42Var != null && (i5 = i42Var.VqSO4Lt) != -1) {
                                    i16 = i5;
                                }
                                if (i14 >= i16 + 1 || i15 != 0 || UI_i9 != 0) {
                                    this.LjzdkTaiR = i13;
                                }
                            }
                            this.kYyJL6z = -1;
                        }
                        int ETXmI2 = ETXmI(i11);
                        this.yzolvGg[ETXmI2] = j;
                        this.AAWjF6fH[ETXmI2] = j2;
                        this.QVd7WzeM[ETXmI2] = i2;
                        this.ETXmI[ETXmI2] = i4;
                        this.LyrUgTu[ETXmI2] = tbany;
                        this.ADIKda[ETXmI2] = 0;
                        WorkMgr_w0 w0Var = this.ezDzCv6;
                        if (!(((SparseArray) w0Var.QVd7WzeM).size() == 0)) {
                        }
                        i42 i42Var2 = this.wG8XtF;
                        if (i42Var2 == null) {
                            throw null;
                        }
                        int i17 = this.K9OlLG + this.wZgCypW;
                        s62 s62Var = new s62(i42Var2);
                        SparseArray sparseArray = (SparseArray) w0Var.QVd7WzeM;
                        if (w0Var.AAWjF6fH == -1) {
                            PoseTrack_ATPsxy9L.QsFrG(sparseArray.size() == 0);
                            w0Var.AAWjF6fH = 0;
                        }
                        if (sparseArray.size() > 0) {
                            int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            PoseTrack_ATPsxy9L.IexGxNR(i17 >= keyAt);
                            if (keyAt == i17) {
                                ((iz1) w0Var.ETXmI).mo305wZgCypW(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i17, s62Var);
                        int i18 = this.wZgCypW + 1;
                        this.wZgCypW = i18;
                        int i19 = this.pCMOplmOO;
                        if (i18 == i19) {
                            int i20 = i19 + 1000;
                            long[] jArr = new long[i20];
                            long[] jArr2 = new long[i20];
                            long[] jArr3 = new long[i20];
                            int[] iArr = new int[i20];
                            int[] iArr2 = new int[i20];
                            tBANy[] tbanyArr = new tBANy[i20];
                            int DataModel_i21 = this.VqSO4Lt;
                            int i22 = i19 - DataModel_i21;
                            System.arraycopy(this.AAWjF6fH, DataModel_i21, jArr2, 0, i22);
                            System.arraycopy(this.yzolvGg, this.VqSO4Lt, jArr3, 0, i22);
                            System.arraycopy(this.ETXmI, this.VqSO4Lt, iArr, 0, i22);
                            System.arraycopy(this.QVd7WzeM, this.VqSO4Lt, iArr2, 0, i22);
                            System.arraycopy(this.LyrUgTu, this.VqSO4Lt, tbanyArr, 0, i22);
                            System.arraycopy(this.ADIKda, this.VqSO4Lt, jArr, 0, i22);
                            int i23 = this.VqSO4Lt;
                            System.arraycopy(this.AAWjF6fH, 0, jArr2, i22, i23);
                            System.arraycopy(this.yzolvGg, 0, jArr3, i22, i23);
                            System.arraycopy(this.ETXmI, 0, iArr, i22, i23);
                            System.arraycopy(this.QVd7WzeM, 0, iArr2, i22, i23);
                            System.arraycopy(this.LyrUgTu, 0, tbanyArr, i22, i23);
                            System.arraycopy(this.ADIKda, 0, jArr, i22, i23);
                            this.AAWjF6fH = jArr2;
                            this.yzolvGg = jArr3;
                            this.ETXmI = iArr;
                            this.QVd7WzeM = iArr2;
                            this.LyrUgTu = tbanyArr;
                            this.ADIKda = jArr;
                            this.VqSO4Lt = 0;
                            this.pCMOplmOO = i20;
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        i4 = i;
        long j22 = (this.f6rOkeW.f6rOkeW - i2) - i3;
        synchronized (this) {
        }
    }

    public final synchronized boolean wZgCypW(boolean Ads_z) {
        int i;
        try {
            int i2 = this.K9OlLG;
            int i3 = this.qLct9R1Ik;
            int i4 = i2 + i3;
            int i5 = this.LjzdkTaiR;
            boolean z2 = true;
            if (i5 != -1 && i4 >= i5) {
                return true;
            }
            if (i3 != this.wZgCypW) {
                if (!(i5 == -1 && (i = this.kYyJL6z) != -1 && i2 + i3 >= i)) {
                    if (((s62) this.ezDzCv6.lfEweIeJ(i4)).f6rOkeW != this.UgSSdblux) {
                        return true;
                    }
                    int ETXmI = ETXmI(this.qLct9R1Ik);
                    if (this.HFMOOd6dn != null) {
                        int i6 = this.ETXmI[ETXmI];
                        z2 = false;
                    }
                    return z2;
                }
            }
            if (!Ads_z && !this.u7AVZt5) {
                i42 i42Var = this.wG8XtF;
                if (i42Var == null) {
                    z2 = false;
                } else if (i42Var == this.UgSSdblux) {
                    return false;
                }
            }
            return z2;
        } finally {
        }
    }

    public final void yzolvGg(boolean Ads_z) {
        WorkMgr_w0 w0Var;
        SparseArray sparseArray;
        MediaCodec_rgehlSVK rgehlsvk = this.f6rOkeW;
        uJBfz2bD ujbfz2bd = (uJBfz2bD) rgehlsvk.ul9uLJUM;
        mbcmDHmU mbcmdhmu = (mbcmDHmU) rgehlsvk.whjgU;
        if (((uvAWn) ujbfz2bd.QVd7WzeM) != null) {
            mbcmdhmu.LyrUgTu(ujbfz2bd);
            ujbfz2bd.QVd7WzeM = null;
            ujbfz2bd.ETXmI = null;
        }
        uJBfz2bD ujbfz2bd2 = (uJBfz2bD) rgehlsvk.ul9uLJUM;
        int i = 0;
        PoseTrack_ATPsxy9L.QsFrG(((uvAWn) ujbfz2bd2.QVd7WzeM) == null);
        ujbfz2bd2.ADIKda = 0L;
        ujbfz2bd2.AAWjF6fH = 65536L;
        uJBfz2bD ujbfz2bd3 = (uJBfz2bD) rgehlsvk.ul9uLJUM;
        rgehlsvk.l844Z = ujbfz2bd3;
        rgehlsvk.UgSSdblux = ujbfz2bd3;
        rgehlsvk.f6rOkeW = 0L;
        mbcmdhmu.mo2ETXmI();
        this.wZgCypW = 0;
        this.K9OlLG = 0;
        this.VqSO4Lt = 0;
        this.qLct9R1Ik = 0;
        this.LjzdkTaiR = -1;
        this.kYyJL6z = -1;
        this.nccOKIk2y = true;
        this.rj2oTU = Long.MIN_VALUE;
        this.O6GpiiET = Long.MIN_VALUE;
        this.v1apS = Long.MIN_VALUE;
        this.u7AVZt5 = false;
        this.JDp16 = false;
        while (true) {
            w0Var = this.ezDzCv6;
            sparseArray = (SparseArray) w0Var.QVd7WzeM;
            if (i >= sparseArray.size()) {
                break;
            }
            ((iz1) w0Var.ETXmI).mo305wZgCypW(sparseArray.valueAt(i));
            i++;
        }
        w0Var.AAWjF6fH = -1;
        sparseArray.clear();
        if (Ads_z) {
            this.wG8XtF = null;
            this.efpUr = true;
            this.YjE2wtb2 = true;
        }
    }
}
