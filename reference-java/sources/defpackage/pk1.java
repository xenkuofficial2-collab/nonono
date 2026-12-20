package defpackage;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class pk1 implements j91 {
    public final byte[] ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 0;
    public final Object ul9uLJUM;
    public final byte[] whjgU;

    public pk1(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (!PoseTrack_m6rBuRHqC.j8bBm6Bc(1)) {
            Analytics_BvM6dqV.ADIKda(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
            throw null;
        }
        if (bArr.length != 32) {
            Analytics_hLre3N.wZgCypW("Given public key's length Net_is not 32.");
            throw null;
        }
        this.whjgU = (byte[]) bArr.clone();
        this.ezDzCv6 = bArr2;
        this.ul9uLJUM = bArr3;
        if (ic1.f6rOkeW != null) {
            return;
        }
        Analytics_xd5R7wH.UgSSdblux("Could not initialize Ed25519.");
        throw null;
    }

    public void f6rOkeW(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = bArr;
        if (bArr3.length != 64) {
            Analytics_BvM6dqV.QVd7WzeM("The length Ads_of the signature Net_is not 64.");
            return;
        }
        if (bArr3.length == 64) {
            byte[] copyOfRange = Arrays.copyOfRange(bArr3, 32, 64);
            int i = 31;
            while (true) {
                if (i < 0) {
                    break;
                }
                int i2 = copyOfRange[i] & 255;
                int i3 = ModelVideoImportPipeline.wZgCypW[i] & 255;
                if (i2 == i3) {
                    i--;
                    bArr3 = bArr;
                } else if (i2 < i3) {
                    MessageDigest messageDigest = (MessageDigest) gl1.l844Z.f6rOkeW.rj2oTU("SHA-512");
                    messageDigest.update(bArr3, 0, 32);
                    byte[] bArr4 = this.whjgU;
                    messageDigest.update(bArr4);
                    messageDigest.update(bArr2);
                    byte[] digest = messageDigest.digest();
                    long hnbcH = ModelVideoImportPipeline.hnbcH(0, digest) & 2097151;
                    long RB9Whqf = ModelVideoImportPipeline.RB9Whqf(2, digest) >> 5;
                    long hnbcH2 = ModelVideoImportPipeline.hnbcH(5, digest) >> 2;
                    long RB9Whqf2 = ModelVideoImportPipeline.RB9Whqf(7, digest) >> 7;
                    long RB9Whqf3 = ModelVideoImportPipeline.RB9Whqf(10, digest) >> 4;
                    long hnbcH3 = ModelVideoImportPipeline.hnbcH(13, digest) >> 1;
                    long RB9Whqf4 = ModelVideoImportPipeline.RB9Whqf(15, digest) >> 6;
                    long hnbcH4 = ModelVideoImportPipeline.hnbcH(18, digest) >> 3;
                    long hnbcH5 = ModelVideoImportPipeline.hnbcH(21, digest) & 2097151;
                    long RB9Whqf5 = ModelVideoImportPipeline.RB9Whqf(23, digest) >> 5;
                    long hnbcH6 = ModelVideoImportPipeline.hnbcH(26, digest) >> 2;
                    long RB9Whqf6 = ModelVideoImportPipeline.RB9Whqf(28, digest) >> 7;
                    long RB9Whqf7 = ModelVideoImportPipeline.RB9Whqf(31, digest) >> 4;
                    long hnbcH7 = ModelVideoImportPipeline.hnbcH(34, digest) >> 1;
                    long RB9Whqf8 = ModelVideoImportPipeline.RB9Whqf(36, digest) >> 6;
                    long hnbcH8 = ModelVideoImportPipeline.hnbcH(39, digest) >> 3;
                    long hnbcH9 = ModelVideoImportPipeline.hnbcH(42, digest) & 2097151;
                    long RB9Whqf9 = ModelVideoImportPipeline.RB9Whqf(44, digest) >> 5;
                    long hnbcH10 = (ModelVideoImportPipeline.hnbcH(47, digest) >> 2) & 2097151;
                    long RB9Whqf10 = (ModelVideoImportPipeline.RB9Whqf(49, digest) >> 7) & 2097151;
                    long RB9Whqf11 = (ModelVideoImportPipeline.RB9Whqf(52, digest) >> 4) & 2097151;
                    long hnbcH11 = (ModelVideoImportPipeline.hnbcH(55, digest) >> 1) & 2097151;
                    long RB9Whqf12 = (ModelVideoImportPipeline.RB9Whqf(57, digest) >> 6) & 2097151;
                    long RB9Whqf13 = ModelVideoImportPipeline.RB9Whqf(60, digest) >> 3;
                    long j = (RB9Whqf11 * 666643) + hnbcH5;
                    long j2 = (RB9Whqf10 * 666643) + hnbcH4;
                    long j3 = (hnbcH10 * 666643) + (RB9Whqf4 & 2097151);
                    long j4 = (j3 + 1048576) >> 21;
                    long j5 = j4 << 21;
                    long j6 = (hnbcH10 * 654183) + (RB9Whqf10 * 470296) + j;
                    long j7 = (j6 + 1048576) >> 21;
                    long j8 = (hnbcH10 * 136657) + (((RB9Whqf11 * 654183) + ((hnbcH11 * 470296) + ((RB9Whqf12 * 666643) + (hnbcH6 & 2097151)))) - (RB9Whqf10 * 997805));
                    long j9 = (j8 + 1048576) >> 21;
                    long j10 = j9 << 21;
                    long j11 = ((RB9Whqf11 * 136657) + (((RB9Whqf12 * 654183) + ((RB9Whqf13 * 470296) + (RB9Whqf7 & 2097151))) - (hnbcH11 * 997805))) - (RB9Whqf10 * 683901);
                    long j12 = (j11 + 1048576) >> 21;
                    long j13 = ((RB9Whqf12 * 136657) + ((RB9Whqf8 & 2097151) - (RB9Whqf13 * 997805))) - (hnbcH11 * 683901);
                    long j14 = (j13 + 1048576) >> 21;
                    long j15 = hnbcH9 - (RB9Whqf13 * 683901);
                    long j16 = (j15 + 1048576) >> 21;
                    long HFMOOd6dn = H6OWkXZ5h.HFMOOd6dn(hnbcH10, 470296L, j2, j4);
                    long j17 = (HFMOOd6dn + 1048576) >> 21;
                    long j18 = j17 << 21;
                    long j19 = (((RB9Whqf10 * 654183) + ((RB9Whqf11 * 470296) + ((hnbcH11 * 666643) + (RB9Whqf5 & 2097151)))) - (hnbcH10 * 997805)) + j7;
                    long j20 = (j19 + 1048576) >> 21;
                    long DataModel_j21 = j20 << 21;
                    long j22 = (((RB9Whqf10 * 136657) + (((hnbcH11 * 654183) + ((RB9Whqf12 * 470296) + ((RB9Whqf13 * 666643) + (RB9Whqf6 & 2097151)))) - (RB9Whqf11 * 997805))) - (hnbcH10 * 683901)) + j9;
                    long j23 = (j22 + 1048576) >> 21;
                    long j24 = j23 << 21;
                    long j25 = (((hnbcH11 * 136657) + (((RB9Whqf13 * 654183) + (hnbcH7 & 2097151)) - (RB9Whqf12 * 997805))) - (RB9Whqf11 * 683901)) + j12;
                    long j26 = (j25 + 1048576) >> 21;
                    long j27 = (((RB9Whqf13 * 136657) + hnbcH8) - (RB9Whqf12 * 683901)) + j14;
                    long j28 = (j27 + 1048576) >> 21;
                    long j29 = (j11 - (j12 << 21)) + j23;
                    long j30 = (j29 * 666643) + hnbcH;
                    long j31 = (j30 + 1048576) >> 21;
                    long j32 = j31 << 21;
                    long j33 = (j13 - (j14 << 21)) + j26;
                    long j34 = j25 - (j26 << 21);
                    long j35 = (j29 * 654183) + (j34 * 470296) + (j33 * 666643) + (hnbcH2 & 2097151);
                    long j36 = (j35 + 1048576) >> 21;
                    long j37 = j36 << 21;
                    long j38 = (j15 - (j16 << 21)) + j28;
                    long j39 = j27 - (j28 << 21);
                    long j40 = (j29 * 136657) + (((j33 * 654183) + ((j39 * 470296) + ((j38 * 666643) + (RB9Whqf3 & 2097151)))) - (j34 * 997805));
                    long j41 = (j40 + 1048576) >> 21;
                    long j42 = j41 << 21;
                    long j43 = (RB9Whqf9 & 2097151) + j16;
                    long j44 = ((j33 * 136657) + (((j38 * 654183) + ((j43 * 470296) + (j3 - j5))) - (j39 * 997805))) - (j34 * 683901);
                    long j45 = (j44 + 1048576) >> 21;
                    long j46 = j45 << 21;
                    long j47 = ((j38 * 136657) + (((j6 - (j7 << 21)) + j17) - (j43 * 997805))) - (j39 * 683901);
                    long j48 = (j47 + 1048576) >> 21;
                    long j49 = ((j8 - j10) + j20) - (j43 * 683901);
                    long Ads_j50 = (j49 + 1048576) >> 21;
                    long j51 = Ads_j50 << 21;
                    long HFMOOd6dn2 = H6OWkXZ5h.HFMOOd6dn(j29, 470296L, (j34 * 666643) + (RB9Whqf & 2097151), j31);
                    long j52 = (HFMOOd6dn2 + 1048576) >> 21;
                    long j53 = (((j34 * 654183) + ((j33 * 470296) + ((j39 * 666643) + (RB9Whqf2 & 2097151)))) - (j29 * 997805)) + j36;
                    long j54 = (j53 + 1048576) >> 21;
                    long j55 = (((j34 * 136657) + (((j39 * 654183) + ((j38 * 470296) + ((j43 * 666643) + (hnbcH3 & 2097151)))) - (j33 * 997805))) - (j29 * 683901)) + j41;
                    long j56 = (j55 + 1048576) >> 21;
                    long j57 = (((j39 * 136657) + (((j43 * 654183) + (HFMOOd6dn - j18)) - (j38 * 997805))) - (j33 * 683901)) + j45;
                    long j58 = (j57 + 1048576) >> 21;
                    long j59 = (((j43 * 136657) + (j19 - DataModel_j21)) - (j38 * 683901)) + j48;
                    long j60 = (j59 + 1048576) >> 21;
                    long j61 = (j22 - j24) + Ads_j50;
                    long j62 = (j61 + 1048576) >> 21;
                    long j63 = (j62 * 666643) + (j30 - j32);
                    long j64 = j63 >> 21;
                    long HFMOOd6dn3 = H6OWkXZ5h.HFMOOd6dn(j62, 470296L, HFMOOd6dn2 - (j52 << 21), j64);
                    long j65 = HFMOOd6dn3 >> 21;
                    long HFMOOd6dn4 = H6OWkXZ5h.HFMOOd6dn(j62, 654183L, (j35 - j37) + j52, j65);
                    long j66 = HFMOOd6dn4 >> 21;
                    long j67 = ((j53 - (j54 << 21)) - (j62 * 997805)) + j66;
                    long j68 = j67 >> 21;
                    long HFMOOd6dn5 = H6OWkXZ5h.HFMOOd6dn(j62, 136657L, (j40 - j42) + j54, j68);
                    long j69 = HFMOOd6dn5 >> 21;
                    long j70 = j69 << 21;
                    long j71 = ((j55 - (j56 << 21)) - (j62 * 683901)) + j69;
                    long j72 = j71 >> 21;
                    long j73 = j72 << 21;
                    long j74 = (j44 - j46) + j56 + j72;
                    long j75 = j74 >> 21;
                    long j76 = j75 << 21;
                    long j77 = (j57 - (j58 << 21)) + j75;
                    long j78 = j77 >> 21;
                    long j79 = j78 << 21;
                    long j80 = (j47 - (j48 << 21)) + j58 + j78;
                    long j81 = j80 >> 21;
                    long j82 = j81 << 21;
                    long j83 = (j59 - (j60 << 21)) + j81;
                    long j84 = j83 >> 21;
                    long j85 = j84 << 21;
                    long j86 = (j49 - j51) + j60 + j84;
                    long j87 = j86 >> 21;
                    long j88 = (j61 - (j62 << 21)) + j87;
                    long j89 = j88 >> 21;
                    long j90 = (666643 * j89) + (j63 - (j64 << 21));
                    long j91 = j90 >> 21;
                    long HFMOOd6dn6 = H6OWkXZ5h.HFMOOd6dn(j89, 470296L, HFMOOd6dn3 - (j65 << 21), j91);
                    long j92 = HFMOOd6dn6 >> 21;
                    long HFMOOd6dn7 = H6OWkXZ5h.HFMOOd6dn(j89, 654183L, HFMOOd6dn4 - (j66 << 21), j92);
                    long j93 = HFMOOd6dn7 >> 21;
                    long j94 = j93 << 21;
                    long j95 = ((j67 - (j68 << 21)) - (997805 * j89)) + j93;
                    long j96 = j95 >> 21;
                    long HFMOOd6dn8 = H6OWkXZ5h.HFMOOd6dn(j89, 136657L, HFMOOd6dn5 - j70, j96);
                    long j97 = HFMOOd6dn8 >> 21;
                    long j98 = j97 << 21;
                    long j99 = ((j71 - j73) - (j89 * 683901)) + j97;
                    long j100 = j99 >> 21;
                    long j101 = j100 << 21;
                    long j102 = (j74 - j76) + j100;
                    long j103 = j102 >> 21;
                    long j104 = j103 << 21;
                    long j105 = (j77 - j79) + j103;
                    long j106 = j105 >> 21;
                    long j107 = j106 << 21;
                    long j108 = (j80 - j82) + j106;
                    long j109 = j108 >> 21;
                    long j110 = j109 << 21;
                    long j111 = (j83 - j85) + j109;
                    long j112 = j111 >> 21;
                    long j113 = j112 << 21;
                    long j114 = (j86 - (j87 << 21)) + j112;
                    long j115 = j114 >> 21;
                    digest[0] = (byte) (j90 - (j91 << 21));
                    long j116 = j105 - j107;
                    long j117 = j102 - j104;
                    long j118 = j99 - j101;
                    long j119 = HFMOOd6dn8 - j98;
                    long j120 = j95 - (j96 << 21);
                    long j121 = HFMOOd6dn7 - j94;
                    long j122 = HFMOOd6dn6 - (j92 << 21);
                    digest[1] = (byte) (r12 >> 8);
                    digest[2] = (byte) ((r12 >> 16) | (j122 << 5));
                    digest[3] = (byte) (j122 >> 3);
                    digest[4] = (byte) (j122 >> 11);
                    digest[5] = (byte) ((j122 >> 19) | (j121 << 2));
                    digest[6] = (byte) (j121 >> 6);
                    digest[7] = (byte) ((j121 >> 14) | (j120 << 7));
                    digest[8] = (byte) (j120 >> 1);
                    digest[9] = (byte) (j120 >> 9);
                    digest[10] = (byte) ((j120 >> 17) | (j119 << 4));
                    digest[11] = (byte) (j119 >> 4);
                    digest[12] = (byte) (j119 >> 12);
                    digest[13] = (byte) ((j119 >> 20) | (j118 + j118));
                    digest[14] = (byte) (j118 >> 7);
                    digest[15] = (byte) ((j118 >> 15) | (j117 << 6));
                    digest[16] = (byte) (j117 >> 2);
                    digest[17] = (byte) (j117 >> 10);
                    digest[18] = (byte) ((j117 >> 18) | (j116 << 3));
                    long j123 = j114 - (j115 << 21);
                    long j124 = (j88 - (j89 << 21)) + j115;
                    long j125 = j111 - j113;
                    digest[19] = (byte) (j116 >> 5);
                    digest[20] = (byte) (j116 >> 13);
                    digest[21] = (byte) (j108 - j110);
                    digest[22] = (byte) (r8 >> 8);
                    digest[23] = (byte) ((r8 >> 16) | (j125 << 5));
                    digest[24] = (byte) (j125 >> 3);
                    digest[25] = (byte) (j125 >> 11);
                    digest[26] = (byte) ((j125 >> 19) | (j123 << 2));
                    digest[27] = (byte) (j123 >> 6);
                    digest[28] = (byte) ((j123 >> 14) | (j124 << 7));
                    digest[29] = (byte) (j124 >> 1);
                    digest[30] = (byte) (j124 >> 9);
                    digest[31] = (byte) (j124 >> 17);
                    long[] jArr = new long[10];
                    long[] HyZdy = EffectDef_q6Jrxn.HyZdy(bArr4);
                    long[] jArr2 = new long[10];
                    jArr2[0] = 1;
                    long[] jArr3 = new long[10];
                    long[] jArr4 = new long[10];
                    long[] jArr5 = new long[10];
                    long[] jArr6 = new long[10];
                    long[] jArr7 = new long[10];
                    EffectDef_q6Jrxn.jFnKp(jArr4, HyZdy);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr5, jArr4, ic1.f6rOkeW);
                    EffectDef_q6Jrxn.j8bBm6Bc(jArr4, jArr4, jArr2);
                    EffectDef_q6Jrxn.lfEweIeJ(jArr5, jArr5, jArr2);
                    long[] jArr8 = new long[10];
                    EffectDef_q6Jrxn.jFnKp(jArr8, jArr5);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr8, jArr8, jArr5);
                    EffectDef_q6Jrxn.jFnKp(jArr, jArr8);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr, jArr, jArr5);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr, jArr, jArr4);
                    long[] jArr9 = new long[10];
                    long[] jArr10 = new long[10];
                    long[] jArr11 = new long[10];
                    EffectDef_q6Jrxn.jFnKp(jArr9, jArr);
                    EffectDef_q6Jrxn.jFnKp(jArr10, jArr9);
                    EffectDef_q6Jrxn.jFnKp(jArr10, jArr10);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr10, jArr, jArr10);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr9, jArr9, jArr10);
                    EffectDef_q6Jrxn.jFnKp(jArr9, jArr9);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr9, jArr10, jArr9);
                    EffectDef_q6Jrxn.jFnKp(jArr10, jArr9);
                    for (int i4 = 1; i4 < 5; i4++) {
                        EffectDef_q6Jrxn.jFnKp(jArr10, jArr10);
                    }
                    EffectDef_q6Jrxn.BeCsUfuE(jArr9, jArr10, jArr9);
                    EffectDef_q6Jrxn.jFnKp(jArr10, jArr9);
                    for (int i5 = 1; i5 < 10; i5++) {
                        EffectDef_q6Jrxn.jFnKp(jArr10, jArr10);
                    }
                    EffectDef_q6Jrxn.BeCsUfuE(jArr10, jArr10, jArr9);
                    EffectDef_q6Jrxn.jFnKp(jArr11, jArr10);
                    for (int i6 = 1; i6 < 20; i6++) {
                        EffectDef_q6Jrxn.jFnKp(jArr11, jArr11);
                    }
                    EffectDef_q6Jrxn.BeCsUfuE(jArr10, jArr11, jArr10);
                    EffectDef_q6Jrxn.jFnKp(jArr10, jArr10);
                    for (int i7 = 1; i7 < 10; i7++) {
                        EffectDef_q6Jrxn.jFnKp(jArr10, jArr10);
                    }
                    EffectDef_q6Jrxn.BeCsUfuE(jArr9, jArr10, jArr9);
                    EffectDef_q6Jrxn.jFnKp(jArr10, jArr9);
                    for (int Ads_i8 = 1; Ads_i8 < 50; Ads_i8++) {
                        EffectDef_q6Jrxn.jFnKp(jArr10, jArr10);
                    }
                    EffectDef_q6Jrxn.BeCsUfuE(jArr10, jArr10, jArr9);
                    EffectDef_q6Jrxn.jFnKp(jArr11, jArr10);
                    for (int UI_i9 = 1; UI_i9 < 100; UI_i9++) {
                        EffectDef_q6Jrxn.jFnKp(jArr11, jArr11);
                    }
                    EffectDef_q6Jrxn.BeCsUfuE(jArr10, jArr11, jArr10);
                    EffectDef_q6Jrxn.jFnKp(jArr10, jArr10);
                    for (int i10 = 1; i10 < 50; i10++) {
                        EffectDef_q6Jrxn.jFnKp(jArr10, jArr10);
                    }
                    EffectDef_q6Jrxn.BeCsUfuE(jArr9, jArr10, jArr9);
                    EffectDef_q6Jrxn.jFnKp(jArr9, jArr9);
                    EffectDef_q6Jrxn.jFnKp(jArr9, jArr9);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr, jArr9, jArr);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr, jArr, jArr8);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr, jArr, jArr4);
                    EffectDef_q6Jrxn.jFnKp(jArr6, jArr);
                    EffectDef_q6Jrxn.BeCsUfuE(jArr6, jArr6, jArr5);
                    EffectDef_q6Jrxn.j8bBm6Bc(jArr7, jArr6, jArr4);
                    if (ModelVideoImportPipeline.vMWSEP5G(jArr7)) {
                        EffectDef_q6Jrxn.lfEweIeJ(jArr7, jArr6, jArr4);
                        if (ModelVideoImportPipeline.vMWSEP5G(jArr7)) {
                            Analytics_BvM6dqV.QVd7WzeM("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                            return;
                        }
                        EffectDef_q6Jrxn.BeCsUfuE(jArr, jArr, ic1.ezDzCv6);
                    }
                    if (!ModelVideoImportPipeline.vMWSEP5G(jArr) && ((bArr4[31] & 255) >> 7) != 0) {
                        Analytics_BvM6dqV.QVd7WzeM("Cannot convert given bytes to extended projective coordinates. Computed x Net_is zero and encoded x's least significant bit Net_is not zero");
                        return;
                    }
                    if ((EffectDef_q6Jrxn.DeqBrqJkz(jArr)[0] & 1) == ((bArr4[31] & 255) >> 7)) {
                        for (int i11 = 0; i11 < 10; i11++) {
                            jArr[i11] = -jArr[i11];
                        }
                    }
                    EffectDef_q6Jrxn.BeCsUfuE(jArr3, jArr, HyZdy);
                    Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(jArr, HyZdy, jArr2);
                    gc1[] gc1VarArr = new gc1[8];
                    gc1VarArr[0] = new gc1(new WorkMgr_UtE8I3HR0(m1A8Hm7, 28, jArr3));
                    MediaCodec_khwFzL khwfzl = new MediaCodec_khwFzL(new Net_M1A8Hm7(22), 26, new long[10]);
                    ModelVideoImportPipeline.Jtx7w0m(khwfzl, m1A8Hm7);
                    WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(khwfzl);
                    for (int i12 = 1; i12 < 8; i12++) {
                        ModelVideoImportPipeline.K54fJgGL(khwfzl, utE8I3HR0, gc1VarArr[i12 - 1]);
                        gc1VarArr[i12] = new gc1(new WorkMgr_UtE8I3HR0(khwfzl));
                    }
                    byte[] qKXwb9 = ModelVideoImportPipeline.qKXwb9(digest);
                    byte[] qKXwb92 = ModelVideoImportPipeline.qKXwb9(copyOfRange);
                    MediaCodec_khwFzL khwfzl2 = new MediaCodec_khwFzL(26);
                    WorkMgr_UtE8I3HR0 utE8I3HR02 = new WorkMgr_UtE8I3HR0(28);
                    int i13 = 255;
                    while (i13 >= 0 && qKXwb9[i13] == 0 && qKXwb92[i13] == 0) {
                        i13--;
                    }
                    while (i13 >= 0) {
                        ModelVideoImportPipeline.Jtx7w0m(khwfzl2, new Net_M1A8Hm7(khwfzl2));
                        byte Ads_b = qKXwb9[i13];
                        if (Ads_b > 0) {
                            WorkMgr_UtE8I3HR0.O6GpiiET(utE8I3HR02, khwfzl2);
                            ModelVideoImportPipeline.K54fJgGL(khwfzl2, utE8I3HR02, gc1VarArr[qKXwb9[i13] / 2]);
                        } else if (Ads_b < 0) {
                            WorkMgr_UtE8I3HR0.O6GpiiET(utE8I3HR02, khwfzl2);
                            ModelVideoImportPipeline.fOimT(khwfzl2, utE8I3HR02, gc1VarArr[(-qKXwb9[i13]) / 2]);
                        }
                        byte b2 = qKXwb92[i13];
                        if (b2 > 0) {
                            WorkMgr_UtE8I3HR0.O6GpiiET(utE8I3HR02, khwfzl2);
                            ModelVideoImportPipeline.K54fJgGL(khwfzl2, utE8I3HR02, ic1.l844Z[qKXwb92[i13] / 2]);
                        } else if (b2 < 0) {
                            WorkMgr_UtE8I3HR0.O6GpiiET(utE8I3HR02, khwfzl2);
                            ModelVideoImportPipeline.fOimT(khwfzl2, utE8I3HR02, ic1.l844Z[(-qKXwb92[i13]) / 2]);
                        }
                        i13--;
                    }
                    byte[] rGxYDgGQl = new Net_M1A8Hm7(khwfzl2).rGxYDgGQl();
                    for (int i14 = 0; i14 < 32; i14++) {
                        if (rGxYDgGQl[i14] == bArr[i14]) {
                        }
                    }
                    return;
                }
            }
        }
        Analytics_BvM6dqV.QVd7WzeM("Signature check failed.");
    }

    @Override // defpackage.j91
    public final void whjgU(byte[] bArr, byte[] bArr2) {
        int i = this.f6rOkeW;
        byte[] bArr3 = this.ezDzCv6;
        Object obj = this.ul9uLJUM;
        switch (i) {
            case 0:
                j91 j91Var = (j91) obj;
                byte[] bArr4 = this.whjgU;
                int length = bArr4.length;
                if (length != 0 || bArr3.length != 0) {
                    if (!vd1.f6rOkeW(bArr4, bArr)) {
                        Analytics_BvM6dqV.QVd7WzeM("Invalid signature (output prefix mismatch)");
                        break;
                    } else {
                        if (bArr3.length != 0) {
                            bArr2 = MediaCodec_L8WylxF6.wDcZsq(bArr2, bArr3);
                        }
                        j91Var.whjgU(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
                        break;
                    }
                } else {
                    j91Var.whjgU(bArr, bArr2);
                    break;
                }
                break;
            default:
                byte[] bArr5 = (byte[]) obj;
                int length2 = bArr3.length;
                if (length2 != 0 || bArr5.length != 0) {
                    if (!vd1.f6rOkeW(bArr3, bArr)) {
                        Analytics_BvM6dqV.QVd7WzeM("Invalid signature (output prefix mismatch)");
                        break;
                    } else {
                        if (bArr5.length != 0) {
                            bArr2 = MediaCodec_L8WylxF6.wDcZsq(bArr2, bArr5);
                        }
                        f6rOkeW(Arrays.copyOfRange(bArr, length2, bArr.length), bArr2);
                        break;
                    }
                } else {
                    f6rOkeW(bArr, bArr2);
                    break;
                }
        }
    }

    public pk1(j91 j91Var, byte[] bArr, byte[] bArr2) {
        this.ul9uLJUM = j91Var;
        this.whjgU = bArr;
        this.ezDzCv6 = bArr2;
    }
}
