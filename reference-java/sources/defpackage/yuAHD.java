package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class yuAHD implements A0HM74MYr {
    public static final /* synthetic */ int lfEweIeJ = 0;
    public final ArrayList AAWjF6fH;
    public final ArrayList ADIKda;
    public l51 ETXmI;
    public final ArrayDeque HFMOOd6dn;
    public long[][] JDp16;
    public int K9OlLG;
    public boolean LjzdkTaiR;
    public int LyrUgTu;
    public int O6GpiiET;
    public final ArrayList QVd7WzeM;
    public final xi0 UgSSdblux;
    public xi0 VqSO4Lt;
    public eDfWaj YjE2wtb2;
    public int efpUr;
    public final xi0 ezDzCv6;
    public final RqQtPn f6rOkeW;
    public boolean kYyJL6z;
    public final xi0 l844Z;
    public int nccOKIk2y;
    public final p9zlMfD pCMOplmOO;
    public int qLct9R1Ik;
    public int rDKpR1;
    public int rGxYDgGQl;
    public int rj2oTU;
    public boolean u7AVZt5;
    public final xi0 ul9uLJUM;
    public boolean v1apS;
    public f8MnZ[] wDcZsq;
    public long wG8XtF;
    public long wZgCypW;
    public final int whjgU;
    public int yzolvGg;

    public yuAHD(RqQtPn rqQtPn, int i) {
        this.f6rOkeW = rqQtPn;
        this.whjgU = i;
        d41 d41Var = h41.AAWjF6fH;
        this.ETXmI = l51.yzolvGg;
        this.yzolvGg = 0;
        this.pCMOplmOO = new p9zlMfD();
        this.ADIKda = new ArrayList();
        this.UgSSdblux = new xi0(16);
        this.HFMOOd6dn = new ArrayDeque();
        this.ezDzCv6 = new xi0(Timeline_vOY1MgJ.wZgCypW);
        this.ul9uLJUM = new xi0(6);
        this.l844Z = new xi0();
        this.qLct9R1Ik = -1;
        this.YjE2wtb2 = eDfWaj.UgSSdblux;
        this.wDcZsq = new f8MnZ[0];
        this.AAWjF6fH = new ArrayList();
        this.QVd7WzeM = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x069f, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x072c, code lost:
    
        throw defpackage.y.whjgU("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x069f A[EDGE_INSN: B:154:0x069f->B:155:0x069f BREAK  A[LOOP:0: B:2:0x0006->B:55:0x0006], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x068c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x03e6  */
    @Override // defpackage.A0HM74MYr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int HFMOOd6dn(wxsYeFdA7 wxsyefda7, Bds4du bds4du) {
        long j;
        int i;
        char c;
        int i2;
        int i3;
        boolean Ads_z;
        boolean z2;
        int i4;
        char c2;
        boolean z3;
        boolean Ads_z4;
        int i5;
        while (true) {
            int i6 = this.yzolvGg;
            ArrayDeque arrayDeque = this.HFMOOd6dn;
            xi0 xi0Var = this.l844Z;
            boolean z5 = true;
            if (i6 != 0) {
                int i7 = 4;
                if (i6 == 1) {
                    long j2 = this.wZgCypW - this.K9OlLG;
                    long K9OlLG = wxsyefda7.K9OlLG() + j2;
                    xi0 xi0Var2 = this.VqSO4Lt;
                    if (xi0Var2 == null) {
                        if (!this.LjzdkTaiR && this.LyrUgTu == 1835295092) {
                            this.rDKpR1 = 1;
                        }
                        if (j2 >= 262144) {
                            bds4du.ADIKda = wxsyefda7.K9OlLG() + j2;
                            Ads_z4 = true;
                            f6rOkeW(K9OlLG);
                            i4 = 1;
                            if (!this.kYyJL6z) {
                                this.u7AVZt5 = true;
                                bds4du.ADIKda = 0L;
                                this.kYyJL6z = false;
                            } else if (!Ads_z4) {
                                continue;
                            }
                            if (this.yzolvGg == 2) {
                                break;
                            }
                        } else {
                            wxsyefda7.v1apS((int) j2);
                        }
                    } else {
                        wxsyefda7.O6GpiiET(xi0Var2.f6rOkeW, this.K9OlLG, (int) j2);
                        if (this.LyrUgTu == 1718909296) {
                            this.LjzdkTaiR = true;
                            xi0Var2.JDp16(8);
                            if (xi0Var2.whjgU() != 1903435808) {
                                xi0Var2.lfEweIeJ(4);
                                while (xi0Var2.wG8XtF() > 0) {
                                    if (xi0Var2.whjgU() != 1903435808) {
                                    }
                                }
                                i5 = 0;
                                this.rDKpR1 = i5;
                            }
                            i5 = 1;
                            this.rDKpR1 = i5;
                        } else if (!arrayDeque.isEmpty()) {
                            ((tu0) arrayDeque.peek()).ul9uLJUM.add(new cv0(this.LyrUgTu, xi0Var2));
                        }
                    }
                    Ads_z4 = false;
                    f6rOkeW(K9OlLG);
                    i4 = 1;
                    if (!this.kYyJL6z) {
                    }
                    if (this.yzolvGg == 2) {
                    }
                } else {
                    if (i6 == 2) {
                        long K9OlLG2 = wxsyefda7.K9OlLG();
                        int Ads_i8 = this.qLct9R1Ik;
                        if (Ads_i8 == -1) {
                            boolean z6 = true;
                            boolean z7 = true;
                            int UI_i9 = -1;
                            long j3 = Long.MAX_VALUE;
                            int i10 = -1;
                            int i11 = -1;
                            int i12 = 0;
                            long j4 = Long.MAX_VALUE;
                            long j5 = Long.MAX_VALUE;
                            long j6 = Long.MAX_VALUE;
                            long j7 = Long.MAX_VALUE;
                            while (true) {
                                f8MnZ[] f8mnzArr = this.wDcZsq;
                                Ads_z = z6;
                                if (i12 >= f8mnzArr.length) {
                                    break;
                                }
                                f8MnZ f8mnz = f8mnzArr[i12];
                                int i13 = f8mnz.HFMOOd6dn;
                                boolean z8 = z7;
                                V23Y3T v23y3t = f8mnz.whjgU;
                                long j8 = K9OlLG2;
                                if (i13 == v23y3t.whjgU) {
                                    z6 = Ads_z;
                                    z7 = z8;
                                } else {
                                    int i14 = i10;
                                    int i15 = i11;
                                    long j9 = v23y3t.UgSSdblux[i13];
                                    if (f8mnz.l844Z) {
                                        j3 = Math.min(j3, j9);
                                    } else if (f8mnz.UgSSdblux && j9 < j5) {
                                        j5 = j9;
                                        UI_i9 = i12;
                                    }
                                    long j10 = v23y3t.ezDzCv6[i13];
                                    long[][] jArr = this.JDp16;
                                    jArr.getClass();
                                    long j11 = jArr[i12][i13];
                                    long j12 = j10 - j8;
                                    z6 = j12 < 0 || j12 >= 262144;
                                    if (z6) {
                                        z2 = z8;
                                    } else {
                                        if (!z8) {
                                            z2 = false;
                                        }
                                        z2 = z6;
                                        j6 = j11;
                                        j7 = j12;
                                        i11 = i12;
                                        if (j11 < j4) {
                                            j4 = j11;
                                            z7 = z2;
                                            i10 = i12;
                                        } else {
                                            z7 = z2;
                                            i10 = i14;
                                            z6 = Ads_z;
                                        }
                                    }
                                    if (z6 != z2 || j12 >= j7) {
                                        i11 = i15;
                                        if (j11 < j4) {
                                        }
                                    }
                                    z2 = z6;
                                    j6 = j11;
                                    j7 = j12;
                                    i11 = i12;
                                    if (j11 < j4) {
                                    }
                                }
                                i12++;
                                K9OlLG2 = j8;
                            }
                            j = K9OlLG2;
                            Ads_i8 = (j3 == Long.MAX_VALUE || UI_i9 == -1 || j5 > j3) ? (j4 == Long.MAX_VALUE || !Ads_z || j6 < j4 + 10485760) ? i11 : i10 : UI_i9;
                            this.qLct9R1Ik = Ads_i8;
                            if (Ads_i8 == -1) {
                                return -1;
                            }
                        } else {
                            j = K9OlLG2;
                        }
                        f8MnZ f8mnz2 = this.wDcZsq[Ads_i8];
                        Y9v3dfF5 y9v3dfF5 = f8mnz2.ezDzCv6;
                        int i16 = f8mnz2.HFMOOd6dn;
                        V23Y3T v23y3t2 = f8mnz2.whjgU;
                        long j13 = v23y3t2.ezDzCv6[i16] + this.wG8XtF;
                        int[] iArr = v23y3t2.ul9uLJUM;
                        int i17 = iArr[i16];
                        lof8n lof8nVar = f8mnz2.ul9uLJUM;
                        long j14 = (j13 - j) + this.rj2oTU;
                        if (j14 < 0 || j14 >= 262144) {
                            bds4du.ADIKda = j13;
                            return 1;
                        }
                        VlUIBYft vlUIBYft = f8mnz2.f6rOkeW;
                        if (vlUIBYft.pCMOplmOO == 1) {
                            j14 += 8;
                            i = i17 - 8;
                        } else {
                            i = i17;
                        }
                        wxsyefda7.v1apS((int) j14);
                        i42 i42Var = vlUIBYft.HFMOOd6dn;
                        String str = i42Var.wZgCypW;
                        boolean equals = Objects.equals(str, "video/avc");
                        int i18 = this.whjgU;
                        if (!equals ? !Objects.equals(str, "video/hevc") ? Objects.equals(str, "video/apv") : (i18 & Token.CATCH) != 0 : (i18 & 32) != 0) {
                            c = 1;
                        } else {
                            c = 1;
                            this.v1apS = true;
                        }
                        int i19 = vlUIBYft.QVd7WzeM;
                        if (i19 == 0) {
                            i42 i42Var2 = f8mnz2.pCMOplmOO;
                            if ("audio/ac4".equals(str)) {
                                if (this.rGxYDgGQl == 0) {
                                    EffectDef_kg2B870dM.w1oFEcp8(i, xi0Var);
                                    y9v3dfF5.whjgU(7, xi0Var);
                                    this.rGxYDgGQl += 7;
                                }
                                i += 7;
                            } else if (i42Var2 != null && Objects.equals(str, "audio/mpeg")) {
                                xi0Var.u7AVZt5(4);
                                wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, 4);
                                wxsyefda7.QVd7WzeM();
                                ok2etWaeM ok2etwaem = new ok2etWaeM();
                                if (ok2etwaem.f6rOkeW(xi0Var.whjgU()) && !Objects.equals(i42Var2.wZgCypW, (String) ok2etwaem.HFMOOd6dn)) {
                                    f32 f32Var = new f32(i42Var2);
                                    String str2 = (String) ok2etwaem.HFMOOd6dn;
                                    str2.getClass();
                                    f32Var.l844Z(str2);
                                    i42Var2 = new i42(f32Var);
                                }
                                y9v3dfF5.l844Z(i42Var2);
                                f8mnz2.pCMOplmOO = null;
                            } else if (i42Var2 != null && EffectDef_AzTh91e.M2b6zB(str)) {
                                y9v3dfF5.l844Z(EffectDef_AzTh91e.JYycKj(wxsyefda7, i, i42Var2));
                                f8mnz2.pCMOplmOO = null;
                            } else if (lof8nVar != null) {
                                lof8nVar.f6rOkeW(wxsyefda7);
                            }
                            while (true) {
                                int i20 = this.rGxYDgGQl;
                                if (i20 >= i) {
                                    break;
                                }
                                int HFMOOd6dn = y9v3dfF5.HFMOOd6dn(wxsyefda7, i - i20, false);
                                this.rj2oTU += HFMOOd6dn;
                                this.rGxYDgGQl += HFMOOd6dn;
                                this.O6GpiiET -= HFMOOd6dn;
                            }
                        } else {
                            xi0 xi0Var3 = this.ul9uLJUM;
                            byte[] bArr = xi0Var3.f6rOkeW;
                            bArr[0] = 0;
                            bArr[c] = 0;
                            bArr[2] = 0;
                            int DataModel_i21 = 4 - i19;
                            i += DataModel_i21;
                            while (this.rGxYDgGQl < i) {
                                int i22 = this.O6GpiiET;
                                if (i22 == 0) {
                                    if (this.v1apS || Timeline_vOY1MgJ.M2b6zB(i42Var) + i19 > iArr[i16] - this.rj2oTU) {
                                        i2 = i19;
                                        i3 = 0;
                                    } else {
                                        i3 = Timeline_vOY1MgJ.M2b6zB(i42Var);
                                        i2 = i19 + i3;
                                    }
                                    wxsyefda7.O6GpiiET(bArr, DataModel_i21, i2);
                                    this.rj2oTU += i2;
                                    xi0Var3.JDp16(0);
                                    int whjgU = xi0Var3.whjgU();
                                    if (whjgU < 0) {
                                        throw y.f6rOkeW(null, "Invalid NAL length");
                                    }
                                    this.O6GpiiET = whjgU - i3;
                                    xi0 xi0Var4 = this.ezDzCv6;
                                    xi0Var4.JDp16(0);
                                    y9v3dfF5.whjgU(4, xi0Var4);
                                    this.rGxYDgGQl += 4;
                                    if (i3 > 0) {
                                        y9v3dfF5.whjgU(i3, xi0Var3);
                                        this.rGxYDgGQl += i3;
                                        if (Timeline_vOY1MgJ.WfEYtijf(bArr, i3, i42Var)) {
                                            this.v1apS = true;
                                        }
                                    }
                                } else {
                                    int HFMOOd6dn2 = y9v3dfF5.HFMOOd6dn(wxsyefda7, i22, false);
                                    this.rj2oTU += HFMOOd6dn2;
                                    this.rGxYDgGQl += HFMOOd6dn2;
                                    this.O6GpiiET -= HFMOOd6dn2;
                                }
                            }
                        }
                        int i23 = i;
                        long j15 = v23y3t2.UgSSdblux[i16];
                        int i24 = v23y3t2.HFMOOd6dn[i16];
                        if (!this.v1apS) {
                            i24 |= 67108864;
                        }
                        int i25 = i24;
                        if (lof8nVar != null) {
                            lof8nVar.whjgU(y9v3dfF5, j15, i25, i23, 0, null);
                            if (i16 + 1 == v23y3t2.whjgU) {
                                lof8nVar.ezDzCv6(y9v3dfF5, null);
                            }
                        } else {
                            y9v3dfF5.ul9uLJUM(j15, i25, i23, 0, null);
                        }
                        f8mnz2.HFMOOd6dn++;
                        this.qLct9R1Ik = -1;
                        this.rj2oTU = 0;
                        this.rGxYDgGQl = 0;
                        this.O6GpiiET = 0;
                        this.v1apS = false;
                        return 0;
                    }
                    if (i6 != 3) {
                        int i26 = this.nccOKIk2y;
                        ArrayList arrayList = this.AAWjF6fH;
                        V23Y3T v23y3t3 = (V23Y3T) arrayList.get(i26);
                        int i27 = this.efpUr;
                        int i28 = v23y3t3.whjgU;
                        ArrayList arrayList2 = this.QVd7WzeM;
                        if (i27 < i28) {
                            long j16 = v23y3t3.ezDzCv6[i27];
                            if (wxsyefda7.K9OlLG() != j16) {
                                bds4du.ADIKda = j16;
                                return 1;
                            }
                            int i29 = v23y3t3.ul9uLJUM[this.efpUr];
                            xi0Var.u7AVZt5(i29);
                            wxsyefda7.O6GpiiET(xi0Var.f6rOkeW, 0, i29);
                            String QVd7WzeM = xi0Var.QVd7WzeM(Math.min(xi0Var.jFnKp(), xi0Var.wG8XtF()), StandardCharsets.UTF_8);
                            long[] jArr2 = v23y3t3.UgSSdblux;
                            long rGxYDgGQl = to0.rGxYDgGQl(jArr2[this.efpUr]);
                            int i30 = this.efpUr + 1;
                            arrayList2.add(new EzFBPg6OV(rGxYDgGQl, i30 < i28 ? to0.rGxYDgGQl(jArr2[i30]) : to0.rGxYDgGQl(v23y3t3.ADIKda), false, new j52(null, QVd7WzeM)));
                            this.efpUr++;
                            return 0;
                        }
                        f8MnZ[] f8mnzArr2 = this.wDcZsq;
                        int length = f8mnzArr2.length;
                        int i31 = 0;
                        while (i31 < length) {
                            f8MnZ f8mnz3 = f8mnzArr2[i31];
                            if (f8mnz3.f6rOkeW.ETXmI == v23y3t3.f6rOkeW.f6rOkeW) {
                                i42 i42Var3 = f8mnz3.pCMOplmOO;
                                i42Var3.getClass();
                                KQeVqO kQeVqO = i42Var3.ETXmI;
                                ArrayList arrayList3 = new ArrayList();
                                z3 = z5;
                                if (kQeVqO != null) {
                                    arrayList3.addAll(kQeVqO.f6rOkeW(b0RV0Gzu.class, bqn5pB.ETXmI));
                                }
                                arrayList3.addAll(arrayList2);
                                f32 f32Var2 = new f32(i42Var3);
                                f32Var2.QVd7WzeM = new KQeVqO(arrayList3);
                                i42 i42Var4 = new i42(f32Var2);
                                String str3 = i42Var4.wZgCypW;
                                if (Objects.equals(str3, "audio/mpeg") || EffectDef_AzTh91e.M2b6zB(str3)) {
                                    f8mnz3.pCMOplmOO = i42Var4;
                                } else {
                                    f8mnz3.ezDzCv6.l844Z(i42Var4);
                                    f8mnz3.pCMOplmOO = null;
                                }
                            } else {
                                z3 = z5;
                            }
                            i31++;
                            z5 = z3;
                        }
                        this.nccOKIk2y++;
                        this.efpUr = 0;
                        arrayList2.clear();
                        if (this.nccOKIk2y != arrayList.size()) {
                            return 0;
                        }
                        this.yzolvGg = 2;
                        return 0;
                    }
                    p9zlMfD p9zlmfd = this.pCMOplmOO;
                    ArrayList arrayList4 = p9zlmfd.f6rOkeW;
                    int i32 = p9zlmfd.whjgU;
                    if (i32 != 0) {
                        if (i32 != 1) {
                            short s = 2192;
                            short s2 = 2816;
                            int i33 = 8;
                            char c3 = 2820;
                            short s3 = 2817;
                            if (i32 != 2) {
                                long K9OlLG3 = wxsyefda7.K9OlLG();
                                int qLct9R1Ik = (int) ((wxsyefda7.qLct9R1Ik() - wxsyefda7.K9OlLG()) - p9zlmfd.ezDzCv6);
                                xi0 xi0Var5 = new xi0(qLct9R1Ik);
                                wxsyefda7.O6GpiiET(xi0Var5.f6rOkeW, 0, qLct9R1Ik);
                                int i34 = 0;
                                while (i34 < arrayList4.size()) {
                                    Axv5OP62R axv5OP62R = (Axv5OP62R) arrayList4.get(i34);
                                    xi0Var5.JDp16((int) (axv5OP62R.f6rOkeW - K9OlLG3));
                                    xi0Var5.lfEweIeJ(i7);
                                    int ezDzCv6 = xi0Var5.ezDzCv6();
                                    Charset charset = StandardCharsets.UTF_8;
                                    String QVd7WzeM2 = xi0Var5.QVd7WzeM(ezDzCv6, charset);
                                    switch (QVd7WzeM2.hashCode()) {
                                        case -1711564334:
                                            if (!QVd7WzeM2.equals("SlowMotion_Data")) {
                                                throw y.f6rOkeW(null, "Invalid SEF name");
                                            }
                                            c2 = 2192;
                                            int i35 = axv5OP62R.whjgU - (ezDzCv6 + 8);
                                            if (c2 == 2192) {
                                                ArrayList arrayList5 = new ArrayList();
                                                List VqSO4Lt = p9zlMfD.l844Z.VqSO4Lt(xi0Var5.QVd7WzeM(i35, charset));
                                                for (int i36 = 0; i36 < VqSO4Lt.size(); i36++) {
                                                    List VqSO4Lt2 = p9zlMfD.ul9uLJUM.VqSO4Lt((CharSequence) VqSO4Lt.get(i36));
                                                    if (VqSO4Lt2.size() != 3) {
                                                        throw y.f6rOkeW(null, null);
                                                    }
                                                    try {
                                                        arrayList5.add(new wLCFGW4(Long.parseLong((String) VqSO4Lt2.get(0)), Long.parseLong((String) VqSO4Lt2.get(1)), 1 << (Integer.parseInt((String) VqSO4Lt2.get(2)) - 1)));
                                                    } catch (NumberFormatException e) {
                                                        throw y.f6rOkeW(e, null);
                                                    }
                                                }
                                                this.ADIKda.add(new lls9TD(arrayList5));
                                            } else if (c2 != 2816 && c2 != 2817 && c2 != 2819 && c2 != c3) {
                                                Analytics_xd5R7wH.ADIKda();
                                                return 0;
                                            }
                                            i34++;
                                            i7 = 4;
                                            c3 = 2820;
                                            break;
                                        case -1332107749:
                                            if (!QVd7WzeM2.equals("Super_SlowMotion_Edit_Data")) {
                                                throw y.f6rOkeW(null, "Invalid SEF name");
                                            }
                                            c2 = 2819;
                                            int i352 = axv5OP62R.whjgU - (ezDzCv6 + 8);
                                            if (c2 == 2192) {
                                            }
                                            i34++;
                                            i7 = 4;
                                            c3 = 2820;
                                            break;
                                        case -1251387154:
                                            if (!QVd7WzeM2.equals("Super_SlowMotion_Data")) {
                                                throw y.f6rOkeW(null, "Invalid SEF name");
                                            }
                                            c2 = 2816;
                                            int i3522 = axv5OP62R.whjgU - (ezDzCv6 + 8);
                                            if (c2 == 2192) {
                                            }
                                            i34++;
                                            i7 = 4;
                                            c3 = 2820;
                                            break;
                                        case -830665521:
                                            if (!QVd7WzeM2.equals("Super_SlowMotion_Deflickering_On")) {
                                                throw y.f6rOkeW(null, "Invalid SEF name");
                                            }
                                            c2 = c3;
                                            int i35222 = axv5OP62R.whjgU - (ezDzCv6 + 8);
                                            if (c2 == 2192) {
                                            }
                                            i34++;
                                            i7 = 4;
                                            c3 = 2820;
                                            break;
                                        case 1760745220:
                                            if (!QVd7WzeM2.equals("Super_SlowMotion_BGM")) {
                                                throw y.f6rOkeW(null, "Invalid SEF name");
                                            }
                                            c2 = 2817;
                                            int i352222 = axv5OP62R.whjgU - (ezDzCv6 + 8);
                                            if (c2 == 2192) {
                                            }
                                            i34++;
                                            i7 = 4;
                                            c3 = 2820;
                                            break;
                                        default:
                                            throw y.f6rOkeW(null, "Invalid SEF name");
                                    }
                                }
                                bds4du.ADIKda = 0L;
                            } else {
                                long qLct9R1Ik2 = wxsyefda7.qLct9R1Ik();
                                int i37 = p9zlmfd.ezDzCv6 - 20;
                                xi0 xi0Var6 = new xi0(i37);
                                wxsyefda7.O6GpiiET(xi0Var6.f6rOkeW, 0, i37);
                                int i38 = 0;
                                while (i38 < i37 / 12) {
                                    xi0Var6.lfEweIeJ(2);
                                    xi0Var6.v1apS(2, xUr1Qlpx.yzolvGg);
                                    byte[] bArr2 = xi0Var6.f6rOkeW;
                                    int i39 = xi0Var6.whjgU;
                                    int i40 = i39 + 1;
                                    xi0Var6.whjgU = i40;
                                    int i41 = bArr2[i39] & 255;
                                    xi0Var6.whjgU = i39 + 2;
                                    short EffectDef_s4 = (short) (((bArr2[i40] & 255) << 8) | i41);
                                    if (EffectDef_s4 != s && EffectDef_s4 != s2 && EffectDef_s4 != s3) {
                                        if (EffectDef_s4 != 2819 && EffectDef_s4 != 2820) {
                                            xi0Var6.lfEweIeJ(i33);
                                            i38++;
                                            s = 2192;
                                            s3 = 2817;
                                            s2 = 2816;
                                            i33 = 8;
                                        }
                                    }
                                    arrayList4.add(new Axv5OP62R((qLct9R1Ik2 - p9zlmfd.ezDzCv6) - xi0Var6.ezDzCv6(), xi0Var6.ezDzCv6()));
                                    i38++;
                                    s = 2192;
                                    s3 = 2817;
                                    s2 = 2816;
                                    i33 = 8;
                                }
                                if (arrayList4.isEmpty()) {
                                    bds4du.ADIKda = 0L;
                                } else {
                                    p9zlmfd.whjgU = 3;
                                    bds4du.ADIKda = ((Axv5OP62R) arrayList4.get(0)).f6rOkeW;
                                }
                            }
                        } else {
                            xi0 xi0Var7 = new xi0(8);
                            wxsyefda7.O6GpiiET(xi0Var7.f6rOkeW, 0, 8);
                            p9zlmfd.ezDzCv6 = xi0Var7.ezDzCv6() + 8;
                            if (xi0Var7.whjgU() != 1397048916) {
                                bds4du.ADIKda = 0L;
                            } else {
                                bds4du.ADIKda = wxsyefda7.K9OlLG() - (p9zlmfd.ezDzCv6 - 12);
                                p9zlmfd.whjgU = 2;
                            }
                        }
                        i4 = 1;
                    } else {
                        long qLct9R1Ik3 = wxsyefda7.qLct9R1Ik();
                        bds4du.ADIKda = (qLct9R1Ik3 == -1 || qLct9R1Ik3 < 8) ? 0L : qLct9R1Ik3 - 8;
                        i4 = 1;
                        p9zlmfd.whjgU = 1;
                    }
                    if (bds4du.ADIKda == 0) {
                        this.yzolvGg = 0;
                        this.K9OlLG = 0;
                        return i4;
                    }
                }
            } else {
                int i42 = this.K9OlLG;
                xi0 xi0Var8 = this.UgSSdblux;
                if (i42 == 0) {
                    if (!wxsyefda7.u7AVZt5(xi0Var8.f6rOkeW, 0, 8, true)) {
                        return -1;
                    }
                    this.K9OlLG = 8;
                    xi0Var8.JDp16(0);
                    this.wZgCypW = xi0Var8.vnhhF08tq();
                    this.LyrUgTu = xi0Var8.whjgU();
                }
                long j17 = this.wZgCypW;
                if (j17 == 1) {
                    wxsyefda7.O6GpiiET(xi0Var8.f6rOkeW, 8, 8);
                    this.K9OlLG += 8;
                    this.wZgCypW = xi0Var8.AAWjF6fH();
                } else if (j17 == 0) {
                    long qLct9R1Ik4 = wxsyefda7.qLct9R1Ik();
                    if (qLct9R1Ik4 == -1) {
                        tu0 tu0Var = (tu0) arrayDeque.peek();
                        qLct9R1Ik4 = tu0Var != null ? tu0Var.ezDzCv6 : -1L;
                    }
                    if (qLct9R1Ik4 != -1) {
                        this.wZgCypW = (qLct9R1Ik4 - wxsyefda7.K9OlLG()) + this.K9OlLG;
                    }
                }
                long j18 = this.wZgCypW;
                int i43 = this.K9OlLG;
                long j19 = i43;
                if (j18 < j19) {
                    if (this.LyrUgTu != 1718773093 || i43 != 8) {
                        break;
                    }
                    this.wZgCypW = j19;
                    i43 = 8;
                }
                int i44 = this.LyrUgTu;
                if (i44 == 1836019574 || i44 == 1953653099 || i44 == 1835297121 || i44 == 1835626086 || i44 == 1937007212 || i44 == 1701082227 || i44 == 1835365473 || i44 == 1635284069 || i44 == 1953654118) {
                    long K9OlLG4 = wxsyefda7.K9OlLG();
                    long j20 = this.wZgCypW;
                    long DataModel_j21 = K9OlLG4 + j20;
                    long j22 = this.K9OlLG;
                    if (j20 != j22 && this.LyrUgTu == 1835365473) {
                        xi0Var.u7AVZt5(8);
                        wxsyefda7.kYyJL6z(xi0Var.f6rOkeW, 0, 8);
                        h6UR0pgEo.l844Z(xi0Var);
                        wxsyefda7.v1apS(xi0Var.whjgU);
                        wxsyefda7.QVd7WzeM();
                    }
                    long j23 = DataModel_j21 - j22;
                    arrayDeque.push(new tu0(this.LyrUgTu, j23));
                    if (this.wZgCypW == this.K9OlLG) {
                        f6rOkeW(j23);
                    } else {
                        this.yzolvGg = 0;
                        this.K9OlLG = 0;
                    }
                } else {
                    if (i44 == 1835296868 || i44 == 1836476516 || i44 == 1751411826 || i44 == 1937011556 || i44 == 1937011827 || i44 == 1937011571 || i44 == 1668576371 || i44 == 1701606260 || i44 == 1937011555 || i44 == 1937011578 || i44 == 1937013298 || i44 == 1937007471 || i44 == 1668232756 || i44 == 1953196132 || i44 == 1718909296 || i44 == 1969517665 || i44 == 1801812339 || i44 == 1768715124 || i44 == 1667785072) {
                        PoseTrack_ATPsxy9L.QsFrG(i43 == 8);
                        PoseTrack_ATPsxy9L.QsFrG(this.wZgCypW <= 2147483647L);
                        xi0 xi0Var9 = new xi0((int) this.wZgCypW);
                        System.arraycopy(xi0Var8.f6rOkeW, 0, xi0Var9.f6rOkeW, 0, 8);
                        this.VqSO4Lt = xi0Var9;
                    } else {
                        this.VqSO4Lt = null;
                    }
                    this.yzolvGg = 1;
                }
            }
        }
    }

    @Override // defpackage.A0HM74MYr
    public final void UgSSdblux(eDfWaj edfwaj) {
        if ((this.whjgU & 16) == 0) {
            edfwaj = new dFMsijD(edfwaj, this.f6rOkeW);
        }
        this.YjE2wtb2 = edfwaj;
    }

    @Override // defpackage.A0HM74MYr
    public final void ezDzCv6() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        if (((defpackage.au0) r13).f6rOkeW.equals("auxiliary.tracks.interleaved") != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00aa, code lost:
    
        if (((defpackage.au0) r13).f6rOkeW.equals("auxiliary.tracks.map") != false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x039e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0328  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(long j) {
        long j2;
        ArrayList arrayList;
        KQeVqO kQeVqO;
        KQeVqO kQeVqO2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        int i2;
        ArrayList arrayList4;
        int i3;
        long j3;
        int i4;
        KQeVqO kQeVqO3;
        KQeVqO kQeVqO4;
        String str;
        i42 i42Var;
        VlUIBYft vlUIBYft;
        boolean Ads_z;
        int i5;
        ArrayList arrayList5;
        boolean z2;
        f8MnZ f8mnz;
        int i6;
        ArrayList arrayList6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        b0RV0Gzu b0rv0gzu;
        b0RV0Gzu b0rv0gzu2;
        while (true) {
            ArrayDeque arrayDeque = this.HFMOOd6dn;
            if (arrayDeque.isEmpty() || ((tu0) arrayDeque.peek()).ezDzCv6 != j) {
                break;
            }
            tu0 tu0Var = (tu0) arrayDeque.pop();
            if (tu0Var.whjgU == 1836019574) {
                tu0 ezDzCv6 = tu0Var.ezDzCv6(1835365473);
                ArrayList arrayList7 = new ArrayList();
                int i11 = 3;
                if (ezDzCv6 != null) {
                    kQeVqO = h6UR0pgEo.ul9uLJUM(ezDzCv6);
                    if (this.u7AVZt5) {
                        kQeVqO.getClass();
                        b0RV0Gzu[] b0rv0gzuArr = kQeVqO.f6rOkeW;
                        int length = b0rv0gzuArr.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= length) {
                                j2 = 0;
                                b0rv0gzu = null;
                                break;
                            }
                            b0RV0Gzu b0rv0gzu3 = b0rv0gzuArr[i12];
                            j2 = 0;
                            if (au0.class.isAssignableFrom(b0rv0gzu3.getClass())) {
                                b0rv0gzu = (b0RV0Gzu) au0.class.cast(b0rv0gzu3);
                            }
                            b0rv0gzu = null;
                            if (b0rv0gzu != null) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                        au0 au0Var = (au0) b0rv0gzu;
                        if (au0Var != null && au0Var.whjgU[0] == 0) {
                            this.wG8XtF = j2 + 16;
                        }
                        int length2 = b0rv0gzuArr.length;
                        int i13 = 0;
                        while (true) {
                            if (i13 >= length2) {
                                b0rv0gzu2 = null;
                                break;
                            }
                            b0RV0Gzu b0rv0gzu4 = b0rv0gzuArr[i13];
                            if (au0.class.isAssignableFrom(b0rv0gzu4.getClass())) {
                                b0rv0gzu2 = (b0RV0Gzu) au0.class.cast(b0rv0gzu4);
                            }
                            b0rv0gzu2 = null;
                            if (b0rv0gzu2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        au0 au0Var2 = (au0) b0rv0gzu2;
                        au0Var2.getClass();
                        ArrayList whjgU = au0Var2.whjgU();
                        ArrayList arrayList8 = new ArrayList(whjgU.size());
                        for (int i14 = 0; i14 < whjgU.size(); i14++) {
                            int intValue = ((Integer) whjgU.get(i14)).intValue();
                            arrayList8.add(Integer.valueOf(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1));
                        }
                        arrayList = arrayList8;
                    } else {
                        j2 = 0;
                        arrayList = arrayList7;
                    }
                } else {
                    j2 = 0;
                    arrayList = arrayList7;
                    kQeVqO = null;
                }
                ArrayList arrayList9 = new ArrayList();
                int i15 = this.rDKpR1;
                XeDxT xeDxT = new XeDxT();
                cv0 whjgU2 = tu0Var.whjgU(1969517665);
                if (whjgU2 != null) {
                    kQeVqO2 = h6UR0pgEo.whjgU(whjgU2);
                    xeDxT.f6rOkeW(kQeVqO2);
                } else {
                    kQeVqO2 = null;
                }
                cv0 whjgU3 = tu0Var.whjgU(1836476516);
                whjgU3.getClass();
                boolean z3 = 1 == i15;
                KQeVqO kQeVqO5 = kQeVqO2;
                KQeVqO kQeVqO6 = new KQeVqO(h6UR0pgEo.ezDzCv6(whjgU3.ezDzCv6));
                ArrayList f6rOkeW = h6UR0pgEo.f6rOkeW(tu0Var, xeDxT, -9223372036854775807L, null, false, z3, new xUr1Qlpx(i11));
                if (this.u7AVZt5) {
                    boolean Ads_z4 = arrayList.size() == f6rOkeW.size();
                    Locale locale = Locale.US;
                    PoseTrack_ATPsxy9L.rinpGNjq6(lwH0w.yzolvGg("The number Ads_of auxiliary track types from metadata (", ") Net_is not same as the number Ads_of auxiliary tracks (", arrayList.size(), ")", f6rOkeW.size()), Ads_z4);
                }
                ArrayList arrayList10 = new ArrayList();
                int size = f6rOkeW.size();
                int i16 = 0;
                while (i16 < size) {
                    Object obj = f6rOkeW.get(i16);
                    i16++;
                    int i17 = ((V23Y3T) obj).f6rOkeW.ETXmI;
                    if (i17 != -1) {
                        Integer valueOf = Integer.valueOf(i17);
                        if (!arrayList10.contains(valueOf)) {
                            arrayList10.add(valueOf);
                        }
                    }
                }
                ArrayList arrayList11 = this.AAWjF6fH;
                arrayList11.clear();
                int size2 = f6rOkeW.size();
                int i18 = 0;
                while (i18 < size2) {
                    Object obj2 = f6rOkeW.get(i18);
                    i18++;
                    V23Y3T v23y3t = (V23Y3T) obj2;
                    if (arrayList10.contains(Integer.valueOf(v23y3t.f6rOkeW.f6rOkeW))) {
                        arrayList11.add(v23y3t);
                    }
                }
                String u7AVZt5 = EffectDef_sZJ9jWcP.u7AVZt5(f6rOkeW);
                int i19 = -1;
                int i20 = 0;
                int DataModel_i21 = 0;
                long j4 = -9223372036854775807L;
                while (i20 < f6rOkeW.size()) {
                    V23Y3T v23y3t2 = (V23Y3T) f6rOkeW.get(i20);
                    int i22 = v23y3t2.whjgU;
                    ArrayDeque arrayDeque2 = arrayDeque;
                    long[] jArr = v23y3t2.UgSSdblux;
                    int[] iArr = v23y3t2.pCMOplmOO;
                    if (i22 == 0) {
                        arrayList2 = f6rOkeW;
                        arrayList3 = arrayList9;
                    } else {
                        arrayList2 = f6rOkeW;
                        VlUIBYft vlUIBYft2 = v23y3t2.f6rOkeW;
                        arrayList3 = arrayList9;
                        if (vlUIBYft2.yzolvGg) {
                            ArrayList arrayList12 = arrayList11;
                            eDfWaj edfwaj = this.YjE2wtb2;
                            int i23 = DataModel_i21 + 1;
                            String str2 = u7AVZt5;
                            int i24 = vlUIBYft2.whjgU;
                            Y9v3dfF5 l844Z = edfwaj.l844Z(DataModel_i21, i24);
                            f8MnZ f8mnz2 = new f8MnZ(vlUIBYft2, v23y3t2, l844Z);
                            long j5 = vlUIBYft2.l844Z;
                            if (j5 == -9223372036854775807L) {
                                j5 = v23y3t2.ADIKda;
                            }
                            l844Z.getClass();
                            long max = Math.max(j4, j5);
                            i42 i42Var2 = vlUIBYft2.HFMOOd6dn;
                            String str3 = i42Var2.wZgCypW;
                            boolean equals = "audio/true-hd".equals(str3);
                            int i25 = v23y3t2.l844Z;
                            int i26 = equals ? i25 * 16 : i25 + 30;
                            f32 f32Var = new f32(i42Var2);
                            f32Var.wZgCypW = i26;
                            if (i24 == 2) {
                                int i27 = i42Var2.UgSSdblux;
                                if ((this.whjgU & 8) != 0) {
                                    i = i19;
                                    i27 |= i == -1 ? 1 : 2;
                                } else {
                                    i = i19;
                                }
                                int i28 = i27;
                                if (this.u7AVZt5) {
                                    f32Var.HFMOOd6dn = ((Integer) arrayList.get(i20)).intValue();
                                    i10 = i28 | 32768;
                                } else {
                                    i10 = i28;
                                }
                                f32Var.UgSSdblux = i10;
                                i24 = 2;
                            } else {
                                i = i19;
                            }
                            if (n.whjgU(str3)) {
                                i2 = i20;
                                if (jArr.length > 0) {
                                    boolean z5 = v23y3t2.AAWjF6fH;
                                    int min = Math.min(!z5 ? iArr.length : i22, 20);
                                    PoseTrack_ATPsxy9L.QsFrG(j5 != -9223372036854775807L);
                                    i3 = i;
                                    long min2 = Math.min(j5, 10000000L);
                                    arrayList4 = arrayList;
                                    int i29 = 0;
                                    int i30 = 0;
                                    int i31 = -1;
                                    while (i29 < min) {
                                        int i32 = z5 ? i29 : iArr[i29];
                                        long j6 = jArr[i32];
                                        if (j6 > min2) {
                                            break;
                                        }
                                        if (j6 >= j2) {
                                            UI_i9 = min;
                                            int i33 = v23y3t2.ul9uLJUM[i32];
                                            if (i33 > i30) {
                                                i30 = i33;
                                                i31 = i32;
                                            }
                                        } else {
                                            UI_i9 = min;
                                        }
                                        i29++;
                                        min = UI_i9;
                                    }
                                    if (i31 != -1) {
                                        j3 = jArr[i31];
                                        if (j3 != -9223372036854775807L) {
                                            DZeSLU5 dZeSLU5 = new DZeSLU5(j3);
                                            i4 = 1;
                                            kQeVqO3 = new KQeVqO(dZeSLU5);
                                        } else {
                                            i4 = 1;
                                            kQeVqO3 = null;
                                        }
                                        if (i24 == i4 && (i7 = xeDxT.f6rOkeW) != -1 && (Ads_i8 = xeDxT.whjgU) != -1) {
                                            f32Var.BeCsUfuE = i7;
                                            f32Var.jFnKp = Ads_i8;
                                        }
                                        KQeVqO kQeVqO7 = i42Var2.ETXmI;
                                        ArrayList arrayList13 = this.ADIKda;
                                        KQeVqO kQeVqO8 = arrayList13.isEmpty() ? null : new KQeVqO(arrayList13);
                                        kQeVqO4 = kQeVqO6;
                                        EffectDef_QiFiuoIc.QVd7WzeM(i24, kQeVqO, f32Var, kQeVqO7, kQeVqO8, kQeVqO5, kQeVqO4, kQeVqO3);
                                        str = str2;
                                        f32Var.ul9uLJUM(str);
                                        i42Var = new i42(f32Var);
                                        if (!Objects.equals(str3, "audio/mpeg") || EffectDef_AzTh91e.M2b6zB(str3)) {
                                            vlUIBYft = vlUIBYft2;
                                            Ads_z = true;
                                        } else {
                                            Ads_z = false;
                                            vlUIBYft = vlUIBYft2;
                                        }
                                        i5 = vlUIBYft.ETXmI;
                                        if (i5 != -1) {
                                            int size3 = arrayList12.size();
                                            int i34 = 0;
                                            while (i34 < size3) {
                                                arrayList5 = arrayList12;
                                                Object obj3 = arrayList5.get(i34);
                                                i34++;
                                                if (((V23Y3T) obj3).f6rOkeW.f6rOkeW == i5) {
                                                    z2 = true;
                                                    break;
                                                }
                                                arrayList12 = arrayList5;
                                            }
                                        }
                                        arrayList5 = arrayList12;
                                        z2 = false;
                                        if (!Ads_z || z2) {
                                            f8mnz = f8mnz2;
                                            f8mnz.pCMOplmOO = i42Var;
                                        } else {
                                            l844Z.l844Z(i42Var);
                                            f8mnz = f8mnz2;
                                        }
                                        if (i24 == 2) {
                                            i6 = i3;
                                            if (i6 == -1) {
                                                i6 = arrayList3.size();
                                            }
                                        } else {
                                            i6 = i3;
                                        }
                                        arrayList6 = arrayList3;
                                        arrayList6.add(f8mnz);
                                        DataModel_i21 = i23;
                                        j4 = max;
                                        int i35 = i2 + 1;
                                        u7AVZt5 = str;
                                        kQeVqO6 = kQeVqO4;
                                        arrayList11 = arrayList5;
                                        i19 = i6;
                                        arrayDeque = arrayDeque2;
                                        arrayList = arrayList4;
                                        arrayList9 = arrayList6;
                                        i20 = i35;
                                        f6rOkeW = arrayList2;
                                    }
                                    j3 = -9223372036854775807L;
                                    if (j3 != -9223372036854775807L) {
                                    }
                                    if (i24 == i4) {
                                        f32Var.BeCsUfuE = i7;
                                        f32Var.jFnKp = Ads_i8;
                                    }
                                    KQeVqO kQeVqO72 = i42Var2.ETXmI;
                                    ArrayList arrayList132 = this.ADIKda;
                                    if (arrayList132.isEmpty()) {
                                    }
                                    kQeVqO4 = kQeVqO6;
                                    EffectDef_QiFiuoIc.QVd7WzeM(i24, kQeVqO, f32Var, kQeVqO72, kQeVqO8, kQeVqO5, kQeVqO4, kQeVqO3);
                                    str = str2;
                                    f32Var.ul9uLJUM(str);
                                    i42Var = new i42(f32Var);
                                    if (Objects.equals(str3, "audio/mpeg")) {
                                    }
                                    vlUIBYft = vlUIBYft2;
                                    Ads_z = true;
                                    i5 = vlUIBYft.ETXmI;
                                    if (i5 != -1) {
                                    }
                                    arrayList5 = arrayList12;
                                    z2 = false;
                                    if (Ads_z) {
                                    }
                                    f8mnz = f8mnz2;
                                    f8mnz.pCMOplmOO = i42Var;
                                    if (i24 == 2) {
                                    }
                                    arrayList6 = arrayList3;
                                    arrayList6.add(f8mnz);
                                    DataModel_i21 = i23;
                                    j4 = max;
                                    int i352 = i2 + 1;
                                    u7AVZt5 = str;
                                    kQeVqO6 = kQeVqO4;
                                    arrayList11 = arrayList5;
                                    i19 = i6;
                                    arrayDeque = arrayDeque2;
                                    arrayList = arrayList4;
                                    arrayList9 = arrayList6;
                                    i20 = i352;
                                    f6rOkeW = arrayList2;
                                }
                            } else {
                                i2 = i20;
                            }
                            arrayList4 = arrayList;
                            i3 = i;
                            j3 = -9223372036854775807L;
                            if (j3 != -9223372036854775807L) {
                            }
                            if (i24 == i4) {
                            }
                            KQeVqO kQeVqO722 = i42Var2.ETXmI;
                            ArrayList arrayList1322 = this.ADIKda;
                            if (arrayList1322.isEmpty()) {
                            }
                            kQeVqO4 = kQeVqO6;
                            EffectDef_QiFiuoIc.QVd7WzeM(i24, kQeVqO, f32Var, kQeVqO722, kQeVqO8, kQeVqO5, kQeVqO4, kQeVqO3);
                            str = str2;
                            f32Var.ul9uLJUM(str);
                            i42Var = new i42(f32Var);
                            if (Objects.equals(str3, "audio/mpeg")) {
                            }
                            vlUIBYft = vlUIBYft2;
                            Ads_z = true;
                            i5 = vlUIBYft.ETXmI;
                            if (i5 != -1) {
                            }
                            arrayList5 = arrayList12;
                            z2 = false;
                            if (Ads_z) {
                            }
                            f8mnz = f8mnz2;
                            f8mnz.pCMOplmOO = i42Var;
                            if (i24 == 2) {
                            }
                            arrayList6 = arrayList3;
                            arrayList6.add(f8mnz);
                            DataModel_i21 = i23;
                            j4 = max;
                            int i3522 = i2 + 1;
                            u7AVZt5 = str;
                            kQeVqO6 = kQeVqO4;
                            arrayList11 = arrayList5;
                            i19 = i6;
                            arrayDeque = arrayDeque2;
                            arrayList = arrayList4;
                            arrayList9 = arrayList6;
                            i20 = i3522;
                            f6rOkeW = arrayList2;
                        }
                    }
                    str = u7AVZt5;
                    arrayList4 = arrayList;
                    i6 = i19;
                    arrayList6 = arrayList3;
                    i2 = i20;
                    arrayList5 = arrayList11;
                    kQeVqO4 = kQeVqO6;
                    int i35222 = i2 + 1;
                    u7AVZt5 = str;
                    kQeVqO6 = kQeVqO4;
                    arrayList11 = arrayList5;
                    i19 = i6;
                    arrayDeque = arrayDeque2;
                    arrayList = arrayList4;
                    arrayList9 = arrayList6;
                    i20 = i35222;
                    f6rOkeW = arrayList2;
                }
                ArrayDeque arrayDeque3 = arrayDeque;
                ArrayList arrayList14 = arrayList11;
                ArrayList arrayList15 = arrayList9;
                int i36 = i19;
                int i37 = -1;
                f8MnZ[] f8mnzArr = (f8MnZ[]) arrayList15.toArray(new f8MnZ[0]);
                this.wDcZsq = f8mnzArr;
                int length3 = f8mnzArr.length;
                long[][] jArr2 = new long[length3][];
                int[] iArr2 = new int[length3];
                long[] jArr3 = new long[length3];
                boolean[] zArr = new boolean[length3];
                for (int i38 = 0; i38 < f8mnzArr.length; i38++) {
                    jArr2[i38] = new long[f8mnzArr[i38].whjgU.whjgU];
                    jArr3[i38] = f8mnzArr[i38].whjgU.UgSSdblux[0];
                }
                int i39 = 0;
                while (i39 < f8mnzArr.length) {
                    long j7 = Long.MAX_VALUE;
                    int i40 = i37;
                    for (int i41 = 0; i41 < f8mnzArr.length; i41++) {
                        if (!zArr[i41]) {
                            long j8 = jArr3[i41];
                            if (j8 <= j7) {
                                i40 = i41;
                                j7 = j8;
                            }
                        }
                    }
                    int i42 = iArr2[i40];
                    long[] jArr4 = jArr2[i40];
                    jArr4[i42] = j2;
                    V23Y3T v23y3t3 = f8mnzArr[i40].whjgU;
                    f8MnZ[] f8mnzArr2 = f8mnzArr;
                    boolean[] zArr2 = zArr;
                    j2 += v23y3t3.ul9uLJUM[i42];
                    int i43 = i42 + 1;
                    iArr2[i40] = i43;
                    if (i43 < jArr4.length) {
                        jArr3[i40] = v23y3t3.UgSSdblux[i43];
                    } else {
                        zArr2[i40] = true;
                        i39++;
                    }
                    f8mnzArr = f8mnzArr2;
                    zArr = zArr2;
                    i37 = -1;
                }
                this.JDp16 = jArr2;
                this.YjE2wtb2.UhKhm3qDn();
                this.YjE2wtb2.EdgpIq(new aUnD7T4(j4, this.wDcZsq, i36));
                arrayDeque3.clear();
                if (!this.kYyJL6z) {
                    this.yzolvGg = true != arrayList14.isEmpty() ? 4 : 2;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((tu0) arrayDeque.peek()).l844Z.add(tu0Var);
            }
        }
        int i44 = this.yzolvGg;
        if (i44 == 4 || i44 == 2) {
            return;
        }
        this.yzolvGg = 0;
        this.K9OlLG = 0;
    }

    @Override // defpackage.A0HM74MYr
    public final boolean l844Z(wxsYeFdA7 wxsyefda7) {
        l51 l51Var;
        aPoUV194k fOimT = EffectDef_kpF3wsvz.fOimT(wxsyefda7, false);
        if (fOimT != null) {
            l51Var = h41.VqSO4Lt(fOimT);
        } else {
            d41 d41Var = h41.AAWjF6fH;
            l51Var = l51.yzolvGg;
        }
        this.ETXmI = l51Var;
        return fOimT == null;
    }

    @Override // defpackage.A0HM74MYr
    public final void pCMOplmOO(long j, long j2) {
        this.HFMOOd6dn.clear();
        this.K9OlLG = 0;
        this.qLct9R1Ik = -1;
        this.rj2oTU = 0;
        this.rGxYDgGQl = 0;
        this.O6GpiiET = 0;
        this.v1apS = false;
        this.nccOKIk2y = 0;
        this.efpUr = 0;
        this.AAWjF6fH.clear();
        this.QVd7WzeM.clear();
        if (j == 0) {
            if (this.yzolvGg != 3) {
                this.yzolvGg = 0;
                this.K9OlLG = 0;
                return;
            } else {
                p9zlMfD p9zlmfd = this.pCMOplmOO;
                p9zlmfd.f6rOkeW.clear();
                p9zlmfd.whjgU = 0;
                this.ADIKda.clear();
                return;
            }
        }
        for (f8MnZ f8mnz : this.wDcZsq) {
            V23Y3T v23y3t = f8mnz.whjgU;
            int f6rOkeW = v23y3t.f6rOkeW(j2);
            if (f6rOkeW == -1) {
                f6rOkeW = v23y3t.whjgU(j2);
            }
            f8mnz.HFMOOd6dn = f6rOkeW;
            lof8n lof8nVar = f8mnz.ul9uLJUM;
            if (lof8nVar != null) {
                lof8nVar.whjgU = false;
                lof8nVar.ezDzCv6 = 0;
            }
        }
    }

    @Override // defpackage.A0HM74MYr
    public final /* synthetic */ List ul9uLJUM() {
        return this.ETXmI;
    }

    public yuAHD() {
        this(RqQtPn.HFMOOd6dn, 16);
    }
}
