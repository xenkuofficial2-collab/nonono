package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class YakeyN {
    public final int AAWjF6fH;
    public final int ADIKda;
    public final float ETXmI;
    public final int HFMOOd6dn;
    public final String LyrUgTu;
    public final int QVd7WzeM;
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final List f6rOkeW;
    public final int l844Z;
    public final int pCMOplmOO;
    public final int ul9uLJUM;
    public final PoseTrack_BwRocq wZgCypW;
    public final int whjgU;
    public final int yzolvGg;

    public YakeyN(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int Ads_i8, int UI_i9, int i10, float f, int i11, String str, PoseTrack_BwRocq bwRocq) {
        this.f6rOkeW = list;
        this.whjgU = i;
        this.ezDzCv6 = i2;
        this.ul9uLJUM = i3;
        this.l844Z = i4;
        this.UgSSdblux = i5;
        this.HFMOOd6dn = i6;
        this.pCMOplmOO = i7;
        this.ADIKda = Ads_i8;
        this.AAWjF6fH = UI_i9;
        this.QVd7WzeM = i10;
        this.ETXmI = f;
        this.yzolvGg = i11;
        this.LyrUgTu = str;
        this.wZgCypW = bwRocq;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static YakeyN f6rOkeW(xi0 xi0Var, boolean Ads_z, PoseTrack_BwRocq bwRocq) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        char c;
        yvIgG yvigg;
        int i3;
        int i4;
        int i5;
        int i6 = 4;
        boolean Ads_z4 = true;
        if (Ads_z) {
            try {
                xi0Var.lfEweIeJ(4);
            } catch (ArrayIndexOutOfBoundsException e) {
                e = e;
                z3 = true;
                throw y.f6rOkeW(e, "Error parsing".concat(z3 != Ads_z ? "HEVC config" : "L-HEVC config"));
            }
        } else {
            try {
                xi0Var.lfEweIeJ(21);
            } catch (ArrayIndexOutOfBoundsException e2) {
                e = e2;
                z2 = Ads_z4;
                z3 = z2;
                throw y.f6rOkeW(e, "Error parsing".concat(z3 != Ads_z ? "HEVC config" : "L-HEVC config"));
            }
        }
        int BeCsUfuE = xi0Var.BeCsUfuE() & 3;
        int BeCsUfuE2 = xi0Var.BeCsUfuE();
        int i7 = xi0Var.whjgU;
        int Ads_i8 = 0;
        int UI_i9 = 0;
        for (int i10 = 0; i10 < BeCsUfuE2; i10++) {
            xi0Var.lfEweIeJ(1);
            int jFnKp = xi0Var.jFnKp();
            for (int i11 = 0; i11 < jFnKp; i11++) {
                int jFnKp2 = xi0Var.jFnKp();
                UI_i9 += jFnKp2 + 4;
                xi0Var.lfEweIeJ(jFnKp2);
            }
        }
        xi0Var.JDp16(i7);
        byte[] bArr = new byte[UI_i9];
        PoseTrack_BwRocq bwRocq2 = bwRocq;
        int i12 = 0;
        float f = 1.0f;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        int i18 = -1;
        int i19 = -1;
        int i20 = -1;
        int DataModel_i21 = -1;
        int i22 = -1;
        String str = null;
        int i23 = 0;
        while (i23 < BeCsUfuE2) {
            int BeCsUfuE3 = xi0Var.BeCsUfuE() & 63;
            int jFnKp3 = xi0Var.jFnKp();
            z2 = Ads_z4;
            int i24 = Ads_i8;
            PoseTrack_BwRocq bwRocq3 = bwRocq2;
            while (i24 < jFnKp3) {
                try {
                    int jFnKp4 = xi0Var.jFnKp();
                    int i25 = i24;
                    System.arraycopy(Timeline_vOY1MgJ.wZgCypW, Ads_i8, bArr, i12, i6);
                    int i26 = i12 + 4;
                    System.arraycopy(xi0Var.f6rOkeW, xi0Var.whjgU, bArr, i26, jFnKp4);
                    int i27 = 32;
                    if (BeCsUfuE3 != 32) {
                        i27 = BeCsUfuE3;
                    } else if (i25 == 0) {
                        bwRocq3 = Timeline_vOY1MgJ.OR3ZV9Ue(bArr, i26, i26 + jFnKp4);
                        i2 = i26;
                        i = BeCsUfuE;
                        i4 = 0;
                        i3 = 0;
                        c = '?';
                        i12 = i2 + jFnKp4;
                        xi0Var.lfEweIeJ(jFnKp4);
                        i24 = i4 + 1;
                        i6 = 4;
                        Ads_i8 = i3;
                        BeCsUfuE = i;
                    }
                    i = BeCsUfuE;
                    if (i27 != 33) {
                        i2 = i26;
                        int i28 = 8;
                        if (i27 == 39 && i25 == 0) {
                            int i29 = i12 + 6;
                            int i30 = (i2 + jFnKp4) - 1;
                            while (true) {
                                byte Ads_b = bArr[i30];
                                if (Ads_b != 0) {
                                    if (Ads_b != 0) {
                                        if (i30 > i29) {
                                            MediaCodec_CMVPZf8S cMVPZf8S = new MediaCodec_CMVPZf8S(bArr, i29, i30 + 1);
                                            while (cMVPZf8S.O6GpiiET(16)) {
                                                int i31 = i28;
                                                int LjzdkTaiR = cMVPZf8S.LjzdkTaiR(i31);
                                                int i32 = 0;
                                                while (LjzdkTaiR == 255) {
                                                    i32 += 255;
                                                    LjzdkTaiR = cMVPZf8S.LjzdkTaiR(i31);
                                                }
                                                int i33 = i32 + LjzdkTaiR;
                                                int LjzdkTaiR2 = cMVPZf8S.LjzdkTaiR(i31);
                                                int i34 = 0;
                                                while (LjzdkTaiR2 == 255) {
                                                    i34 += 255;
                                                    LjzdkTaiR2 = cMVPZf8S.LjzdkTaiR(8);
                                                }
                                                int i35 = i34 + LjzdkTaiR2;
                                                if (i35 == 0) {
                                                    break;
                                                }
                                                if (cMVPZf8S.O6GpiiET(i35)) {
                                                    if (i33 == 176) {
                                                        int u7AVZt5 = cMVPZf8S.u7AVZt5();
                                                        boolean v1apS = cMVPZf8S.v1apS();
                                                        int u7AVZt52 = v1apS ? cMVPZf8S.u7AVZt5() : 0;
                                                        int u7AVZt53 = cMVPZf8S.u7AVZt5();
                                                        int i36 = -1;
                                                        int i37 = 0;
                                                        while (i37 <= u7AVZt53) {
                                                            int u7AVZt54 = cMVPZf8S.u7AVZt5();
                                                            cMVPZf8S.u7AVZt5();
                                                            int i38 = i37;
                                                            int LjzdkTaiR3 = cMVPZf8S.LjzdkTaiR(6);
                                                            if (LjzdkTaiR3 == 63) {
                                                                c = '?';
                                                            } else {
                                                                cMVPZf8S.LjzdkTaiR(LjzdkTaiR3 == 0 ? Math.max(0, u7AVZt5 - 30) : Math.max(0, (LjzdkTaiR3 + u7AVZt5) - 31));
                                                                if (v1apS) {
                                                                    int LjzdkTaiR4 = cMVPZf8S.LjzdkTaiR(6);
                                                                    if (LjzdkTaiR4 == 63) {
                                                                        c = '?';
                                                                    } else {
                                                                        cMVPZf8S.LjzdkTaiR(LjzdkTaiR4 == 0 ? Math.max(0, u7AVZt52 - 30) : Math.max(0, (LjzdkTaiR4 + u7AVZt52) - 31));
                                                                    }
                                                                }
                                                                if (cMVPZf8S.v1apS()) {
                                                                    cMVPZf8S.rGxYDgGQl(10);
                                                                }
                                                                i37 = i38 + 1;
                                                                i36 = u7AVZt54;
                                                            }
                                                            yvigg = null;
                                                            break;
                                                        }
                                                        c = '?';
                                                        yvigg = new yvIgG(i36, 8);
                                                    } else {
                                                        cMVPZf8S.rGxYDgGQl(i35 * 8);
                                                        i28 = 8;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c = '?';
                                    yvigg = null;
                                    break;
                                } else {
                                    if (i30 <= i29) {
                                        break;
                                    }
                                    i30--;
                                }
                            }
                            yvigg = null;
                            c = '?';
                            if (yvigg == null || bwRocq3 == null) {
                                i3 = 0;
                            } else {
                                i3 = 0;
                                if (yvigg.AAWjF6fH == ((zw0) ((h41) bwRocq3.ADIKda).get(0)).whjgU) {
                                    i4 = i25;
                                    DataModel_i21 = 4;
                                    i12 = i2 + jFnKp4;
                                    xi0Var.lfEweIeJ(jFnKp4);
                                    i24 = i4 + 1;
                                    i6 = 4;
                                    Ads_i8 = i3;
                                    BeCsUfuE = i;
                                } else {
                                    DataModel_i21 = 5;
                                }
                            }
                            i4 = i25;
                            i12 = i2 + jFnKp4;
                            xi0Var.lfEweIeJ(jFnKp4);
                            i24 = i4 + 1;
                            i6 = 4;
                            Ads_i8 = i3;
                            BeCsUfuE = i;
                        }
                    } else if (i25 == 0) {
                        tz0 JYycKj = Timeline_vOY1MgJ.JYycKj(bArr, i26, i26 + jFnKp4, bwRocq3);
                        int i39 = JYycKj.f6rOkeW + 1;
                        int i40 = JYycKj.HFMOOd6dn;
                        int i41 = JYycKj.pCMOplmOO;
                        int i42 = JYycKj.ezDzCv6 + 8;
                        i2 = i26;
                        int i43 = JYycKj.ul9uLJUM + 8;
                        int i44 = JYycKj.QVd7WzeM;
                        int i45 = JYycKj.ETXmI;
                        int i46 = JYycKj.yzolvGg;
                        float f2 = JYycKj.ADIKda;
                        int i47 = JYycKj.AAWjF6fH;
                        xx0 xx0Var = JYycKj.whjgU;
                        if (xx0Var != null) {
                            i5 = i47;
                            str = q50.f6rOkeW(xx0Var.f6rOkeW, xx0Var.whjgU, xx0Var.ezDzCv6, xx0Var.ul9uLJUM, xx0Var.l844Z, xx0Var.UgSSdblux);
                        } else {
                            i5 = i47;
                        }
                        i20 = i46;
                        f = f2;
                        i22 = i5;
                        i4 = i25;
                        i17 = i43;
                        i18 = i44;
                        i19 = i45;
                        i16 = i42;
                        i14 = i40;
                        i15 = i41;
                        i3 = 0;
                        i13 = i39;
                        c = '?';
                        i12 = i2 + jFnKp4;
                        xi0Var.lfEweIeJ(jFnKp4);
                        i24 = i4 + 1;
                        i6 = 4;
                        Ads_i8 = i3;
                        BeCsUfuE = i;
                    } else {
                        i2 = i26;
                    }
                    i3 = 0;
                    c = '?';
                    i4 = i25;
                    i12 = i2 + jFnKp4;
                    xi0Var.lfEweIeJ(jFnKp4);
                    i24 = i4 + 1;
                    i6 = 4;
                    Ads_i8 = i3;
                    BeCsUfuE = i;
                } catch (ArrayIndexOutOfBoundsException e3) {
                    e = e3;
                    z3 = z2;
                    throw y.f6rOkeW(e, "Error parsing".concat(z3 != Ads_z ? "HEVC config" : "L-HEVC config"));
                }
            }
            i23++;
            bwRocq2 = bwRocq3;
            Ads_z4 = z2;
            BeCsUfuE = BeCsUfuE;
            i6 = 4;
        }
        z2 = Ads_z4;
        return new YakeyN(UI_i9 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), BeCsUfuE + 1, i13, i14, i15, i16, i17, i18, i19, i20, DataModel_i21, f, i22, str, bwRocq2);
    }
}
