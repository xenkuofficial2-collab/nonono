package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class zFsOBfI extends odUIEEg {
    public boolean K9OlLG;
    public UI_ktUO5n5xH LyrUgTu;
    public ok2etWaeM VqSO4Lt;
    public UI_kt qLct9R1Ik;
    public int wZgCypW;

    @Override // defpackage.odUIEEg
    public final boolean ezDzCv6(xi0 xi0Var, long j, MediaCodec_y40 y40Var) {
        UI_ktUO5n5xH ktuo5n5xh;
        int i;
        ok2etWaeM ok2etwaem;
        long j2;
        if (this.LyrUgTu != null) {
            ((i42) y40Var.AAWjF6fH).getClass();
            return false;
        }
        ok2etWaeM ok2etwaem2 = this.VqSO4Lt;
        int i2 = 4;
        if (ok2etwaem2 == null) {
            PoseTrack_HQZUzW.IexGxNR(1, xi0Var, false);
            xi0Var.ADIKda();
            int BeCsUfuE = xi0Var.BeCsUfuE();
            int ADIKda = xi0Var.ADIKda();
            int ezDzCv6 = xi0Var.ezDzCv6();
            if (ezDzCv6 <= 0) {
                ezDzCv6 = -1;
            }
            int ezDzCv62 = xi0Var.ezDzCv6();
            int i3 = ezDzCv62 <= 0 ? -1 : ezDzCv62;
            xi0Var.ezDzCv6();
            int BeCsUfuE2 = xi0Var.BeCsUfuE();
            int pow = (int) Math.pow(2.0d, BeCsUfuE2 & 15);
            int pow2 = (int) Math.pow(2.0d, (BeCsUfuE2 & 240) >> 4);
            xi0Var.BeCsUfuE();
            byte[] copyOf = Arrays.copyOf(xi0Var.f6rOkeW, xi0Var.ezDzCv6);
            ok2etWaeM ok2etwaem3 = new ok2etWaeM();
            ok2etwaem3.f6rOkeW = BeCsUfuE;
            ok2etwaem3.whjgU = ADIKda;
            ok2etwaem3.ezDzCv6 = ezDzCv6;
            ok2etwaem3.ul9uLJUM = i3;
            ok2etwaem3.l844Z = pow;
            ok2etwaem3.UgSSdblux = pow2;
            ok2etwaem3.HFMOOd6dn = copyOf;
            this.VqSO4Lt = ok2etwaem3;
        } else {
            UI_kt ktVar = this.qLct9R1Ik;
            if (ktVar == null) {
                this.qLct9R1Ik = PoseTrack_HQZUzW.Nz1TwXGk(xi0Var, true, true);
            } else {
                int i4 = xi0Var.ezDzCv6;
                byte[] bArr = new byte[i4];
                System.arraycopy(xi0Var.f6rOkeW, 0, bArr, 0, i4);
                int i5 = ok2etwaem2.f6rOkeW;
                int i6 = 5;
                PoseTrack_HQZUzW.IexGxNR(5, xi0Var, false);
                int BeCsUfuE3 = xi0Var.BeCsUfuE() + 1;
                ZsGXTw2sM zsGXTw2sM = new ZsGXTw2sM(xi0Var.f6rOkeW);
                int i7 = 8;
                zsGXTw2sM.hRCPsn(xi0Var.whjgU * 8);
                int Ads_i8 = 0;
                while (true) {
                    int UI_i9 = 2;
                    int i10 = i7;
                    int i11 = 16;
                    if (Ads_i8 >= BeCsUfuE3) {
                        ok2etWaeM ok2etwaem4 = ok2etwaem2;
                        int i12 = 6;
                        int KGq6Kc274 = zsGXTw2sM.KGq6Kc274(6) + 1;
                        for (int i13 = 0; i13 < KGq6Kc274; i13++) {
                            if (zsGXTw2sM.KGq6Kc274(16) != 0) {
                                throw y.f6rOkeW(null, "placeholder Ads_of time domain transforms not zeroed out");
                            }
                        }
                        int i14 = 1;
                        int KGq6Kc2742 = zsGXTw2sM.KGq6Kc274(6) + 1;
                        int i15 = 0;
                        while (true) {
                            int i16 = 3;
                            if (i15 < KGq6Kc2742) {
                                int KGq6Kc2743 = zsGXTw2sM.KGq6Kc274(i11);
                                if (KGq6Kc2743 == 0) {
                                    int i17 = i10;
                                    zsGXTw2sM.hRCPsn(i17);
                                    zsGXTw2sM.hRCPsn(16);
                                    zsGXTw2sM.hRCPsn(16);
                                    zsGXTw2sM.hRCPsn(6);
                                    zsGXTw2sM.hRCPsn(i17);
                                    int KGq6Kc2744 = zsGXTw2sM.KGq6Kc274(4) + 1;
                                    int i18 = 0;
                                    while (i18 < KGq6Kc2744) {
                                        zsGXTw2sM.hRCPsn(i17);
                                        i18++;
                                        i17 = 8;
                                    }
                                } else {
                                    if (KGq6Kc2743 != i14) {
                                        StringBuilder sb = new StringBuilder(np0.ezDzCv6(KGq6Kc2743, 41));
                                        sb.append("floor type greater than 1 not decodable: ");
                                        sb.append(KGq6Kc2743);
                                        throw y.f6rOkeW(null, sb.toString());
                                    }
                                    int KGq6Kc2745 = zsGXTw2sM.KGq6Kc274(i6);
                                    int[] iArr = new int[KGq6Kc2745];
                                    int i19 = -1;
                                    for (int i20 = 0; i20 < KGq6Kc2745; i20++) {
                                        int KGq6Kc2746 = zsGXTw2sM.KGq6Kc274(4);
                                        iArr[i20] = KGq6Kc2746;
                                        if (KGq6Kc2746 > i19) {
                                            i19 = KGq6Kc2746;
                                        }
                                    }
                                    int DataModel_i21 = i19 + 1;
                                    int[] iArr2 = new int[DataModel_i21];
                                    int i22 = 0;
                                    while (i22 < DataModel_i21) {
                                        iArr2[i22] = zsGXTw2sM.KGq6Kc274(i16) + 1;
                                        int KGq6Kc2747 = zsGXTw2sM.KGq6Kc274(UI_i9);
                                        if (KGq6Kc2747 > 0) {
                                            i = i10;
                                            zsGXTw2sM.hRCPsn(i);
                                        } else {
                                            i = i10;
                                        }
                                        int[] iArr3 = iArr2;
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << KGq6Kc2747); i24 = 1) {
                                            zsGXTw2sM.hRCPsn(i);
                                            i23++;
                                            i = 8;
                                        }
                                        i22++;
                                        iArr2 = iArr3;
                                        i10 = 8;
                                        UI_i9 = 2;
                                        i16 = 3;
                                    }
                                    int[] iArr4 = iArr2;
                                    zsGXTw2sM.hRCPsn(UI_i9);
                                    int KGq6Kc2748 = zsGXTw2sM.KGq6Kc274(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < KGq6Kc2745; i27++) {
                                        i25 += iArr4[iArr[i27]];
                                        while (i26 < i25) {
                                            zsGXTw2sM.hRCPsn(KGq6Kc2748);
                                            i26++;
                                        }
                                    }
                                }
                                i15++;
                                i10 = 8;
                                i12 = 6;
                                UI_i9 = 2;
                                i14 = 1;
                                i6 = 5;
                                i11 = 16;
                            } else {
                                int KGq6Kc2749 = zsGXTw2sM.KGq6Kc274(i12) + 1;
                                int i28 = 0;
                                while (i28 < KGq6Kc2749) {
                                    if (zsGXTw2sM.KGq6Kc274(16) > 2) {
                                        throw y.f6rOkeW(null, "residueType greater than 2 Net_is not decodable");
                                    }
                                    zsGXTw2sM.hRCPsn(24);
                                    zsGXTw2sM.hRCPsn(24);
                                    zsGXTw2sM.hRCPsn(24);
                                    int KGq6Kc27410 = zsGXTw2sM.KGq6Kc274(i12) + 1;
                                    int i29 = 8;
                                    zsGXTw2sM.hRCPsn(8);
                                    int[] iArr5 = new int[KGq6Kc27410];
                                    for (int i30 = 0; i30 < KGq6Kc27410; i30++) {
                                        iArr5[i30] = ((zsGXTw2sM.NrZbcH() ? zsGXTw2sM.KGq6Kc274(5) : 0) * 8) + zsGXTw2sM.KGq6Kc274(3);
                                    }
                                    int i31 = 0;
                                    while (i31 < KGq6Kc27410) {
                                        int i32 = 0;
                                        while (i32 < i29) {
                                            if ((iArr5[i31] & (1 << i32)) != 0) {
                                                zsGXTw2sM.hRCPsn(i29);
                                            }
                                            i32++;
                                            i29 = 8;
                                        }
                                        i31++;
                                        i29 = 8;
                                    }
                                    i28++;
                                    i12 = 6;
                                }
                                int KGq6Kc27411 = zsGXTw2sM.KGq6Kc274(i12) + 1;
                                for (int i33 = 0; i33 < KGq6Kc27411; i33++) {
                                    int KGq6Kc27412 = zsGXTw2sM.KGq6Kc274(16);
                                    if (KGq6Kc27412 != 0) {
                                        StringBuilder sb2 = new StringBuilder(np0.ezDzCv6(KGq6Kc27412, 41));
                                        sb2.append("mapping type other than 0 not supported: ");
                                        sb2.append(KGq6Kc27412);
                                        EffectDef_ZbzY8.A05T2PMh(sb2.toString());
                                    } else {
                                        int KGq6Kc27413 = zsGXTw2sM.NrZbcH() ? zsGXTw2sM.KGq6Kc274(4) + 1 : 1;
                                        if (zsGXTw2sM.NrZbcH()) {
                                            int KGq6Kc27414 = zsGXTw2sM.KGq6Kc274(8) + 1;
                                            for (int i34 = 0; i34 < KGq6Kc27414; i34++) {
                                                int i35 = i5 - 1;
                                                zsGXTw2sM.hRCPsn(PoseTrack_HQZUzW.lfEweIeJ(i35));
                                                zsGXTw2sM.hRCPsn(PoseTrack_HQZUzW.lfEweIeJ(i35));
                                            }
                                        }
                                        if (zsGXTw2sM.KGq6Kc274(2) != 0) {
                                            throw y.f6rOkeW(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (KGq6Kc27413 > 1) {
                                            for (int i36 = 0; i36 < i5; i36++) {
                                                zsGXTw2sM.hRCPsn(4);
                                            }
                                        }
                                        for (int i37 = 0; i37 < KGq6Kc27413; i37++) {
                                            zsGXTw2sM.hRCPsn(8);
                                            zsGXTw2sM.hRCPsn(8);
                                            zsGXTw2sM.hRCPsn(8);
                                        }
                                    }
                                }
                                int KGq6Kc27415 = zsGXTw2sM.KGq6Kc274(6) + 1;
                                pR1mssnZ[] pr1mssnzArr = new pR1mssnZ[KGq6Kc27415];
                                for (int i38 = 0; i38 < KGq6Kc27415; i38++) {
                                    boolean NrZbcH = zsGXTw2sM.NrZbcH();
                                    zsGXTw2sM.KGq6Kc274(16);
                                    zsGXTw2sM.KGq6Kc274(16);
                                    zsGXTw2sM.KGq6Kc274(8);
                                    pr1mssnzArr[i38] = new pR1mssnZ(6, NrZbcH);
                                }
                                if (!zsGXTw2sM.NrZbcH()) {
                                    throw y.f6rOkeW(null, "framing bit after modes not set as expected");
                                }
                                ktuo5n5xh = new UI_ktUO5n5xH(ok2etwaem4, ktVar, bArr, pr1mssnzArr, 11);
                            }
                        }
                    } else {
                        if (zsGXTw2sM.KGq6Kc274(24) != 5653314) {
                            int i39 = (zsGXTw2sM.QVd7WzeM * 8) + zsGXTw2sM.ETXmI;
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i39).length() + 55);
                            sb3.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb3.append(i39);
                            throw y.f6rOkeW(null, sb3.toString());
                        }
                        int KGq6Kc27416 = zsGXTw2sM.KGq6Kc274(16);
                        int KGq6Kc27417 = zsGXTw2sM.KGq6Kc274(24);
                        if (zsGXTw2sM.NrZbcH()) {
                            zsGXTw2sM.hRCPsn(5);
                            for (int i40 = 0; i40 < KGq6Kc27417; i40 += zsGXTw2sM.KGq6Kc274(PoseTrack_HQZUzW.lfEweIeJ(KGq6Kc27417 - i40))) {
                            }
                        } else {
                            boolean NrZbcH2 = zsGXTw2sM.NrZbcH();
                            for (int i41 = 0; i41 < KGq6Kc27417; i41++) {
                                if (!NrZbcH2) {
                                    zsGXTw2sM.hRCPsn(5);
                                } else if (zsGXTw2sM.NrZbcH()) {
                                    zsGXTw2sM.hRCPsn(5);
                                }
                            }
                        }
                        int KGq6Kc27418 = zsGXTw2sM.KGq6Kc274(i2);
                        if (KGq6Kc27418 > 2) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(KGq6Kc27418).length() + 42);
                            sb4.append("lookup type greater than 2 not decodable: ");
                            sb4.append(KGq6Kc27418);
                            throw y.f6rOkeW(null, sb4.toString());
                        }
                        if (KGq6Kc27418 == 1) {
                            UI_i9 = KGq6Kc27418;
                        } else if (KGq6Kc27418 != 2) {
                            ok2etwaem = ok2etwaem2;
                            Ads_i8++;
                            i7 = i10;
                            ok2etwaem2 = ok2etwaem;
                            i2 = 4;
                        }
                        zsGXTw2sM.hRCPsn(32);
                        zsGXTw2sM.hRCPsn(32);
                        int KGq6Kc27419 = zsGXTw2sM.KGq6Kc274(i2) + 1;
                        zsGXTw2sM.hRCPsn(1);
                        if (UI_i9 != 1) {
                            ok2etwaem = ok2etwaem2;
                            j2 = KGq6Kc27417 * KGq6Kc27416;
                        } else if (KGq6Kc27416 != 0) {
                            ok2etwaem = ok2etwaem2;
                            j2 = (long) Math.floor(Math.pow(KGq6Kc27417, 1.0d / KGq6Kc27416));
                        } else {
                            ok2etwaem = ok2etwaem2;
                            j2 = 0;
                        }
                        zsGXTw2sM.hRCPsn((int) (j2 * KGq6Kc27419));
                        Ads_i8++;
                        i7 = i10;
                        ok2etwaem2 = ok2etwaem;
                        i2 = 4;
                    }
                }
            }
        }
        ktuo5n5xh = null;
        this.LyrUgTu = ktuo5n5xh;
        if (ktuo5n5xh == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        ok2etWaeM ok2etwaem5 = (ok2etWaeM) ktuo5n5xh.AAWjF6fH;
        arrayList.add((byte[]) ok2etwaem5.HFMOOd6dn);
        arrayList.add((byte[]) ktuo5n5xh.ETXmI);
        KQeVqO f6rOkeW = OsEvye.f6rOkeW(h41.v1apS((String[]) ((UI_kt) ktuo5n5xh.QVd7WzeM).AAWjF6fH));
        f32 f32Var = new f32();
        f32Var.ul9uLJUM("audio/ogg");
        f32Var.l844Z("audio/vorbis");
        f32Var.pCMOplmOO = ok2etwaem5.ul9uLJUM;
        f32Var.ADIKda = ok2etwaem5.ezDzCv6;
        f32Var.lfEweIeJ = ok2etwaem5.f6rOkeW;
        f32Var.Nz1TwXGk = ok2etwaem5.whjgU;
        f32Var.VqSO4Lt = arrayList;
        f32Var.QVd7WzeM = f6rOkeW;
        y40Var.AAWjF6fH = new i42(f32Var);
        return true;
    }

    @Override // defpackage.odUIEEg
    public final void f6rOkeW(boolean Ads_z) {
        super.f6rOkeW(Ads_z);
        if (Ads_z) {
            this.LyrUgTu = null;
            this.VqSO4Lt = null;
            this.qLct9R1Ik = null;
        }
        this.wZgCypW = 0;
        this.K9OlLG = false;
    }

    @Override // defpackage.odUIEEg
    public final void ul9uLJUM(long j) {
        this.HFMOOd6dn = j;
        this.K9OlLG = j != 0;
        ok2etWaeM ok2etwaem = this.VqSO4Lt;
        this.wZgCypW = ok2etwaem != null ? ok2etwaem.l844Z : 0;
    }

    @Override // defpackage.odUIEEg
    public final long whjgU(xi0 xi0Var) {
        if ((xi0Var.f6rOkeW[0] & 1) == 1) {
            return -1L;
        }
        UI_ktUO5n5xH ktuo5n5xh = this.LyrUgTu;
        ktuo5n5xh.getClass();
        byte Ads_b = xi0Var.f6rOkeW[0];
        ok2etWaeM ok2etwaem = (ok2etWaeM) ktuo5n5xh.AAWjF6fH;
        pR1mssnZ[] pr1mssnzArr = (pR1mssnZ[]) ktuo5n5xh.yzolvGg;
        int i = pr1mssnzArr[(Ads_b >> 1) & (255 >>> (8 - PoseTrack_HQZUzW.lfEweIeJ(pr1mssnzArr.length + (-1))))].AAWjF6fH ? ok2etwaem.UgSSdblux : ok2etwaem.l844Z;
        int i2 = this.K9OlLG ? (this.wZgCypW + i) / 4 : 0;
        byte[] bArr = xi0Var.f6rOkeW;
        int length = bArr.length;
        int i3 = xi0Var.ezDzCv6 + 4;
        if (length < i3) {
            byte[] copyOf = Arrays.copyOf(bArr, i3);
            xi0Var.nccOKIk2y(copyOf.length, copyOf);
        } else {
            xi0Var.YjE2wtb2(i3);
        }
        long j = i2;
        byte[] bArr2 = xi0Var.f6rOkeW;
        int i4 = xi0Var.ezDzCv6;
        bArr2[i4 - 4] = (byte) (j & 255);
        bArr2[i4 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i4 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i4 - 1] = (byte) ((j >>> 24) & 255);
        this.K9OlLG = true;
        this.wZgCypW = i;
        return j;
    }
}
