package defpackage;

import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class h6UR0pgEo {
    public static final byte[] f6rOkeW;

    static {
        String str = to0.f6rOkeW;
        f6rOkeW = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static Pair AAWjF6fH(xi0 xi0Var, int i, int i2) {
        Integer num;
        TqOssQTz tqOssQTz;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean Ads_z;
        int i5 = xi0Var.whjgU;
        while (i5 - i < i2) {
            xi0Var.JDp16(i5);
            int whjgU = xi0Var.whjgU();
            EffectDef_BglaSBzKQ.HyZdy("childAtomSize must be positive", whjgU > 0);
            if (xi0Var.whjgU() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int Ads_i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < whjgU) {
                    xi0Var.JDp16(i6);
                    int whjgU2 = xi0Var.whjgU();
                    int whjgU3 = xi0Var.whjgU();
                    if (whjgU3 == 1718775137) {
                        num3 = Integer.valueOf(xi0Var.whjgU());
                    } else if (whjgU3 == 1935894637) {
                        xi0Var.lfEweIeJ(4);
                        str = xi0Var.QVd7WzeM(4, StandardCharsets.UTF_8);
                    } else if (whjgU3 == 1935894633) {
                        Ads_i8 = i6;
                        i7 = whjgU2;
                    }
                    i6 += whjgU2;
                }
                byte[] bArr = null;
                if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
                    EffectDef_BglaSBzKQ.HyZdy("frma atom Net_is mandatory", num3 != null);
                    EffectDef_BglaSBzKQ.HyZdy("schi atom Net_is mandatory", Ads_i8 != -1);
                    int UI_i9 = Ads_i8 + 8;
                    while (true) {
                        if (UI_i9 - Ads_i8 >= i7) {
                            num = num3;
                            tqOssQTz = null;
                            break;
                        }
                        xi0Var.JDp16(UI_i9);
                        int whjgU4 = xi0Var.whjgU();
                        if (xi0Var.whjgU() == 1952804451) {
                            int whjgU5 = xi0Var.whjgU() >> 24;
                            xi0Var.lfEweIeJ(1);
                            if ((whjgU5 & 255) == 0) {
                                xi0Var.lfEweIeJ(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int BeCsUfuE = xi0Var.BeCsUfuE();
                                i3 = BeCsUfuE & 15;
                                i4 = (BeCsUfuE & 240) >> 4;
                            }
                            if (xi0Var.BeCsUfuE() == 1) {
                                num2 = num3;
                                Ads_z = true;
                            } else {
                                num2 = num3;
                                Ads_z = false;
                            }
                            int BeCsUfuE2 = xi0Var.BeCsUfuE();
                            byte[] bArr2 = new byte[16];
                            xi0Var.j8bBm6Bc(bArr2, 0, 16);
                            if (Ads_z && BeCsUfuE2 == 0) {
                                int BeCsUfuE3 = xi0Var.BeCsUfuE();
                                byte[] bArr3 = new byte[BeCsUfuE3];
                                xi0Var.j8bBm6Bc(bArr3, 0, BeCsUfuE3);
                                bArr = bArr3;
                            }
                            num = num2;
                            tqOssQTz = new TqOssQTz(Ads_z, str, BeCsUfuE2, bArr2, i4, i3, bArr);
                        } else {
                            UI_i9 += whjgU4;
                        }
                    }
                    EffectDef_BglaSBzKQ.HyZdy("tenc atom Net_is mandatory", tqOssQTz != null);
                    String str2 = to0.f6rOkeW;
                    create = Pair.create(num, tqOssQTz);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += whjgU;
        }
        return null;
    }

    public static uJBfz2bD ADIKda(int i, xi0 xi0Var) {
        xi0Var.JDp16(i + 12);
        xi0Var.lfEweIeJ(1);
        QVd7WzeM(xi0Var);
        xi0Var.lfEweIeJ(2);
        int BeCsUfuE = xi0Var.BeCsUfuE();
        if ((BeCsUfuE & Token.CATCH) != 0) {
            xi0Var.lfEweIeJ(2);
        }
        if ((BeCsUfuE & 64) != 0) {
            xi0Var.lfEweIeJ(xi0Var.BeCsUfuE());
        }
        if ((BeCsUfuE & 32) != 0) {
            xi0Var.lfEweIeJ(2);
        }
        xi0Var.lfEweIeJ(1);
        QVd7WzeM(xi0Var);
        String l844Z = n.l844Z(xi0Var.BeCsUfuE());
        if ("audio/mpeg".equals(l844Z) || "audio/vnd.dts".equals(l844Z) || "audio/vnd.dts.hd".equals(l844Z)) {
            return new uJBfz2bD(l844Z, null, -1L, -1L);
        }
        xi0Var.lfEweIeJ(4);
        long vnhhF08tq = xi0Var.vnhhF08tq();
        long vnhhF08tq2 = xi0Var.vnhhF08tq();
        xi0Var.lfEweIeJ(1);
        int QVd7WzeM = QVd7WzeM(xi0Var);
        long j = vnhhF08tq2;
        byte[] bArr = new byte[QVd7WzeM];
        xi0Var.j8bBm6Bc(bArr, 0, QVd7WzeM);
        if (j <= 0) {
            j = -1;
        }
        return new uJBfz2bD(l844Z, bArr, j, vnhhF08tq > 0 ? vnhhF08tq : -1L);
    }

    public static Pair HFMOOd6dn(tu0 tu0Var) {
        cv0 whjgU = tu0Var.whjgU(1701606260);
        if (whjgU == null) {
            return null;
        }
        xi0 xi0Var = whjgU.ezDzCv6;
        xi0Var.JDp16(8);
        int whjgU2 = xi0Var.whjgU() >> 24;
        int pCMOplmOO = xi0Var.pCMOplmOO();
        long[] jArr = new long[pCMOplmOO];
        long[] jArr2 = new long[pCMOplmOO];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < pCMOplmOO; i3++) {
            int i4 = whjgU2 & 255;
            long AAWjF6fH = i4 == 1 ? xi0Var.AAWjF6fH() : xi0Var.vnhhF08tq();
            int i5 = i + 1;
            int length = jArr.length;
            if (i5 > length) {
                int i6 = length + (length >> 1) + 1;
                if (i6 < i5) {
                    int highestOneBit = Integer.highestOneBit(i);
                    i6 = highestOneBit + highestOneBit;
                }
                if (i6 < 0) {
                    i6 = Integer.MAX_VALUE;
                }
                jArr = Arrays.copyOf(jArr, i6);
            }
            jArr[i] = AAWjF6fH;
            i++;
            long ul9uLJUM = i4 == 1 ? xi0Var.ul9uLJUM() : xi0Var.whjgU();
            int i7 = i2 + 1;
            int length2 = jArr2.length;
            if (i7 > length2) {
                int Ads_i8 = length2 + (length2 >> 1) + 1;
                if (Ads_i8 < i7) {
                    int highestOneBit2 = Integer.highestOneBit(i2);
                    Ads_i8 = highestOneBit2 + highestOneBit2;
                }
                jArr2 = Arrays.copyOf(jArr2, Ads_i8 >= 0 ? Ads_i8 : Integer.MAX_VALUE);
            }
            jArr2[i2] = ul9uLJUM;
            i2++;
            if (xi0Var.DeqBrqJkz() != 1) {
                Analytics_hLre3N.wZgCypW("Unsupported media rate.");
                return null;
            }
            xi0Var.lfEweIeJ(2);
        }
        DataModel_n61 n61Var = DataModel_n61.QVd7WzeM;
        DataModel_n61 n61Var2 = i == 0 ? n61Var : new DataModel_n61(jArr, i);
        if (i2 != 0) {
            n61Var = new DataModel_n61(jArr2, i2);
        }
        return Pair.create(n61Var2, n61Var);
    }

    public static int QVd7WzeM(xi0 xi0Var) {
        int BeCsUfuE = xi0Var.BeCsUfuE();
        int i = BeCsUfuE & Token.WITH;
        while ((BeCsUfuE & Token.CATCH) == 128) {
            BeCsUfuE = xi0Var.BeCsUfuE();
            i = (i << 7) | (BeCsUfuE & Token.WITH);
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x043f  */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static V23Y3T UgSSdblux(VlUIBYft vlUIBYft, tu0 tu0Var, XeDxT xeDxT) {
        US2fhEs cMVPZf8S;
        boolean Ads_z;
        int i;
        int i2;
        int i3;
        boolean z2;
        int[] iArr;
        VlUIBYft vlUIBYft2;
        long[] jArr;
        int[] iArr2;
        int[] iArr3;
        boolean z3;
        long[] jArr2;
        boolean Ads_z4;
        int i4;
        int i5;
        int i6;
        VlUIBYft vlUIBYft3;
        int i7;
        int Ads_i8;
        long j;
        int UI_i9;
        long[] jArr3;
        int i10;
        int i11;
        long j2;
        long[] jArr4;
        long j3;
        long[] jArr5;
        int i12;
        long j4;
        DataModel_n61 n61Var;
        VlUIBYft vlUIBYft4;
        long j5;
        int i13;
        long[] jArr6;
        boolean z5;
        int[] iArr4;
        int[] iArr5;
        int i14;
        ArrayList arrayList;
        int i15;
        int i16;
        int i17;
        boolean z6;
        long j6;
        long j7;
        VlUIBYft vlUIBYft5 = vlUIBYft;
        i42 i42Var = vlUIBYft5.HFMOOd6dn;
        cv0 whjgU = tu0Var.whjgU(1937011578);
        if (whjgU != null) {
            cMVPZf8S = new FSKUaP(whjgU, i42Var);
        } else {
            cv0 whjgU2 = tu0Var.whjgU(1937013298);
            if (whjgU2 == null) {
                throw y.f6rOkeW(null, "Track has Ads_no sample table size information");
            }
            cMVPZf8S = new MediaCodec_CMVPZf8S(whjgU2);
        }
        int f6rOkeW2 = cMVPZf8S.f6rOkeW();
        if (f6rOkeW2 == 0) {
            return new V23Y3T(vlUIBYft5, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
        }
        if (vlUIBYft5.whjgU == 2) {
            long j8 = vlUIBYft5.UgSSdblux;
            if (j8 > 0) {
                i42Var.getClass();
                f32 f32Var = new f32(i42Var);
                float f = f6rOkeW2 / (j8 / 1000000.0f);
                PoseTrack_ATPsxy9L.IexGxNR(f == -1.0f || f > TimelineKeyframeEngine.ezDzCv6);
                f32Var.u7AVZt5 = f;
                i42 i42Var2 = new i42(f32Var);
                V616zeBKH v616zeBKH = new V616zeBKH(vlUIBYft5);
                v616zeBKH.HFMOOd6dn = i42Var2;
                vlUIBYft5 = new VlUIBYft(v616zeBKH);
            }
        }
        cv0 whjgU3 = tu0Var.whjgU(1937007471);
        if (whjgU3 == null) {
            whjgU3 = tu0Var.whjgU(1668232756);
            whjgU3.getClass();
            Ads_z = true;
        } else {
            Ads_z = false;
        }
        cv0 whjgU4 = tu0Var.whjgU(1937011555);
        whjgU4.getClass();
        xi0 xi0Var = whjgU4.ezDzCv6;
        cv0 whjgU5 = tu0Var.whjgU(1937011827);
        whjgU5.getClass();
        xi0 xi0Var2 = whjgU5.ezDzCv6;
        cv0 whjgU6 = tu0Var.whjgU(1937011571);
        xi0 xi0Var3 = whjgU6 != null ? whjgU6.ezDzCv6 : null;
        cv0 whjgU7 = tu0Var.whjgU(1668576371);
        xi0 xi0Var4 = whjgU7 != null ? whjgU7.ezDzCv6 : null;
        bMM2RBEjQ bmm2rbejq = new bMM2RBEjQ(xi0Var, whjgU3.ezDzCv6, Ads_z);
        xi0Var2.JDp16(12);
        int pCMOplmOO = xi0Var2.pCMOplmOO() - 1;
        int pCMOplmOO2 = xi0Var2.pCMOplmOO();
        int pCMOplmOO3 = xi0Var2.pCMOplmOO();
        if (xi0Var4 != null) {
            xi0Var4.JDp16(12);
            i = xi0Var4.pCMOplmOO();
        } else {
            i = 0;
        }
        if (xi0Var3 != null) {
            xi0Var3.JDp16(12);
            i2 = xi0Var3.pCMOplmOO();
            if (i2 > 0) {
                i3 = xi0Var3.pCMOplmOO() - 1;
            } else {
                i3 = -1;
                xi0Var3 = null;
            }
        } else {
            i2 = 0;
            i3 = -1;
        }
        int ul9uLJUM = cMVPZf8S.ul9uLJUM();
        i42 i42Var3 = vlUIBYft5.HFMOOd6dn;
        if (ul9uLJUM != -1) {
            String str = i42Var3.wZgCypW;
            if (("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && pCMOplmOO == 0) {
                if (i == 0 && i2 == 0) {
                    pCMOplmOO = 0;
                    z2 = true;
                    ArrayList arrayList2 = new ArrayList();
                    ?? r31 = xi0Var3 != null ? 1 : 0;
                    if (z2) {
                        long[] jArr7 = new long[f6rOkeW2];
                        iArr = new int[f6rOkeW2];
                        xi0 xi0Var5 = xi0Var4;
                        long[] jArr8 = new long[f6rOkeW2];
                        int i18 = i2;
                        int[] iArr6 = new int[f6rOkeW2];
                        US2fhEs uS2fhEs = cMVPZf8S;
                        int i19 = pCMOplmOO;
                        int i20 = i;
                        int DataModel_i21 = i3;
                        long j9 = 0;
                        long j10 = 0;
                        long j11 = 0;
                        int i22 = 0;
                        int i23 = 0;
                        int i24 = 0;
                        int i25 = 0;
                        int i26 = 0;
                        while (true) {
                            if (i22 >= f6rOkeW2) {
                                vlUIBYft2 = vlUIBYft5;
                                jArr = jArr7;
                                iArr2 = iArr6;
                                break;
                            }
                            long j12 = j9;
                            boolean z7 = true;
                            while (true) {
                                if (i25 != 0) {
                                    vlUIBYft2 = vlUIBYft5;
                                    i12 = i25;
                                    break;
                                }
                                z7 = bmm2rbejq.f6rOkeW();
                                vlUIBYft2 = vlUIBYft5;
                                if (!z7) {
                                    i12 = 0;
                                    break;
                                }
                                j12 = bmm2rbejq.ul9uLJUM;
                                i25 = bmm2rbejq.ezDzCv6;
                                vlUIBYft5 = vlUIBYft2;
                            }
                            if (!z7) {
                                EffectDef_ZbzY8.EdgpIq("Unexpected end Ads_of chunk data");
                                long[] copyOf = Arrays.copyOf(jArr7, i22);
                                int[] copyOf2 = Arrays.copyOf(iArr, i22);
                                jArr8 = Arrays.copyOf(jArr8, i22);
                                jArr = copyOf;
                                iArr = copyOf2;
                                f6rOkeW2 = i22;
                                iArr2 = Arrays.copyOf(iArr6, i22);
                                break;
                            }
                            if (xi0Var5 != null) {
                                int i27 = i23;
                                int i28 = i20;
                                while (true) {
                                    if (i26 != 0) {
                                        break;
                                    }
                                    if (i28 <= 0) {
                                        i26 = 0;
                                        break;
                                    }
                                    i28--;
                                    i26 = xi0Var5.pCMOplmOO();
                                    i27 = xi0Var5.whjgU();
                                }
                                i26--;
                                i20 = i28;
                                i23 = i27;
                            }
                            int UgSSdblux = uS2fhEs.UgSSdblux();
                            long[] jArr9 = jArr8;
                            int i29 = i12;
                            long j13 = UgSSdblux;
                            j11 += j13;
                            if (UgSSdblux > i24) {
                                i24 = UgSSdblux;
                            }
                            jArr7[i22] = j12;
                            iArr[i22] = UgSSdblux;
                            jArr9[i22] = j10 + i23;
                            iArr6[i22] = r31;
                            if (i22 == DataModel_i21) {
                                iArr6[i22] = 1;
                                arrayList2.add(Integer.valueOf(i22));
                            }
                            if (xi0Var3 != null && i22 == DataModel_i21 && i18 - 1 > 0) {
                                DataModel_i21 = xi0Var3.pCMOplmOO() - 1;
                            }
                            j10 += pCMOplmOO3;
                            pCMOplmOO2--;
                            if (pCMOplmOO2 == 0) {
                                if (i19 > 0) {
                                    i19--;
                                    pCMOplmOO2 = xi0Var2.pCMOplmOO();
                                    pCMOplmOO3 = xi0Var2.whjgU();
                                } else {
                                    pCMOplmOO2 = 0;
                                }
                            }
                            long j14 = j12 + j13;
                            i25 = i29 - 1;
                            i22++;
                            jArr8 = jArr9;
                            vlUIBYft5 = vlUIBYft2;
                            j9 = j14;
                        }
                        iArr3 = iArr2;
                        long j15 = j10 + i23;
                        if (xi0Var5 != null) {
                            for (int i30 = i20; i30 > 0; i30--) {
                                if (xi0Var5.pCMOplmOO() != 0) {
                                    z3 = false;
                                    break;
                                }
                                xi0Var5.whjgU();
                            }
                        }
                        z3 = true;
                        if (i18 != 0) {
                            jArr2 = jArr8;
                            Ads_z4 = z3;
                            i4 = i25;
                            i5 = pCMOplmOO2;
                            i6 = i18;
                            vlUIBYft3 = vlUIBYft2;
                            i7 = i19;
                            Ads_i8 = i26;
                        } else if (pCMOplmOO2 != 0) {
                            jArr2 = jArr8;
                            Ads_z4 = z3;
                            i4 = i25;
                            i5 = pCMOplmOO2;
                            vlUIBYft3 = vlUIBYft2;
                            i7 = i19;
                            Ads_i8 = i26;
                            i6 = 0;
                        } else if (i25 == 0) {
                            if (i19 != 0) {
                                jArr2 = jArr8;
                                j = j15;
                                Ads_z4 = z3;
                                vlUIBYft3 = vlUIBYft2;
                                i7 = i19;
                                Ads_i8 = i26;
                                i6 = 0;
                                i5 = 0;
                                i4 = 0;
                            } else if (i26 != 0) {
                                jArr2 = jArr8;
                                j = j15;
                                Ads_z4 = z3;
                                vlUIBYft3 = vlUIBYft2;
                                Ads_i8 = i26;
                                i6 = 0;
                                i5 = 0;
                                i4 = 0;
                                i7 = 0;
                            } else if (z3) {
                                jArr2 = jArr8;
                                j = j15;
                                UI_i9 = f6rOkeW2;
                                jArr3 = jArr;
                                vlUIBYft3 = vlUIBYft2;
                                i10 = UI_i9;
                                i11 = i24;
                                j2 = j;
                                jArr4 = jArr3;
                                j3 = j11;
                                jArr5 = jArr2;
                            } else {
                                jArr2 = jArr8;
                                j = j15;
                                vlUIBYft3 = vlUIBYft2;
                                i6 = 0;
                                i5 = 0;
                                i4 = 0;
                                i7 = 0;
                                Ads_i8 = 0;
                                Ads_z4 = false;
                            }
                            int i31 = vlUIBYft3.f6rOkeW;
                            int length = String.valueOf(i7).length() + String.valueOf(i4).length() + String.valueOf(i5).length() + String.valueOf(i6).length() + String.valueOf(i31).length() + 66 + 35 + 26 + 33 + 36;
                            int length2 = String.valueOf(Ads_i8).length();
                            String str2 = true == Ads_z4 ? ", ctts invalid" : "";
                            UI_i9 = f6rOkeW2;
                            StringBuilder sb = new StringBuilder(str2.length() + length + length2);
                            jArr3 = jArr;
                            cJndfciT.O6GpiiET(i31, i6, "Inconsistent stbl box for track ", ": remainingSynchronizationSamples ", sb);
                            cJndfciT.O6GpiiET(i5, i4, ", remainingSamplesAtTimestampDelta ", ", remainingSamplesInChunk ", sb);
                            cJndfciT.O6GpiiET(i7, Ads_i8, ", remainingTimestampDeltaChanges ", ", remainingSamplesAtTimestampOffset ", sb);
                            sb.append(str2);
                            EffectDef_ZbzY8.EdgpIq(sb.toString());
                            i10 = UI_i9;
                            i11 = i24;
                            j2 = j;
                            jArr4 = jArr3;
                            j3 = j11;
                            jArr5 = jArr2;
                        } else {
                            jArr2 = jArr8;
                            Ads_z4 = z3;
                            i4 = i25;
                            vlUIBYft3 = vlUIBYft2;
                            i7 = i19;
                            Ads_i8 = i26;
                            i6 = 0;
                            i5 = 0;
                        }
                        j = j15;
                        int i312 = vlUIBYft3.f6rOkeW;
                        int length3 = String.valueOf(i7).length() + String.valueOf(i4).length() + String.valueOf(i5).length() + String.valueOf(i6).length() + String.valueOf(i312).length() + 66 + 35 + 26 + 33 + 36;
                        int length22 = String.valueOf(Ads_i8).length();
                        if (true == Ads_z4) {
                        }
                        UI_i9 = f6rOkeW2;
                        StringBuilder sb2 = new StringBuilder(str2.length() + length3 + length22);
                        jArr3 = jArr;
                        cJndfciT.O6GpiiET(i312, i6, "Inconsistent stbl box for track ", ": remainingSynchronizationSamples ", sb2);
                        cJndfciT.O6GpiiET(i5, i4, ", remainingSamplesAtTimestampDelta ", ", remainingSamplesInChunk ", sb2);
                        cJndfciT.O6GpiiET(i7, Ads_i8, ", remainingTimestampDeltaChanges ", ", remainingSamplesAtTimestampOffset ", sb2);
                        sb2.append(str2);
                        EffectDef_ZbzY8.EdgpIq(sb2.toString());
                        i10 = UI_i9;
                        i11 = i24;
                        j2 = j;
                        jArr4 = jArr3;
                        j3 = j11;
                        jArr5 = jArr2;
                    } else {
                        int i32 = bmm2rbejq.f6rOkeW;
                        long[] jArr10 = new long[i32];
                        int[] iArr7 = new int[i32];
                        while (bmm2rbejq.f6rOkeW()) {
                            int i33 = bmm2rbejq.whjgU;
                            jArr10[i33] = bmm2rbejq.ul9uLJUM;
                            iArr7[i33] = bmm2rbejq.ezDzCv6;
                        }
                        long j16 = pCMOplmOO3;
                        int max = Math.max(1, 8192 / ul9uLJUM);
                        int i34 = 0;
                        for (int i35 = 0; i35 < i32; i35++) {
                            int i36 = iArr7[i35];
                            String str3 = to0.f6rOkeW;
                            i34 += ((i36 + max) - 1) / max;
                        }
                        long[] jArr11 = new long[i34];
                        iArr = new int[i34];
                        jArr5 = new long[i34];
                        iArr3 = new int[i34];
                        int i37 = 0;
                        int i38 = 0;
                        int i39 = 0;
                        int i40 = 0;
                        int i41 = 0;
                        while (i37 < i32) {
                            int i42 = iArr7[i37];
                            long j17 = jArr10[i37];
                            int i43 = i32;
                            int i44 = i42;
                            while (i44 > 0) {
                                int min = Math.min(max, i44);
                                jArr11[i41] = j17;
                                int i45 = i44;
                                int i46 = ul9uLJUM * min;
                                iArr[i41] = i46;
                                int i47 = i39 + i46;
                                int max2 = Math.max(i40, i46);
                                jArr5[i41] = i38 * j16;
                                iArr3[i41] = 1;
                                j17 += iArr[i41];
                                i38 += min;
                                i41++;
                                i40 = max2;
                                i44 = i45 - min;
                                i39 = i47;
                            }
                            i37++;
                            i32 = i43;
                        }
                        j3 = i39;
                        vlUIBYft3 = vlUIBYft5;
                        j2 = i38 * j16;
                        i11 = i40;
                        jArr4 = jArr11;
                        i10 = i34;
                    }
                    int[] iArr8 = iArr;
                    int[] iArr9 = iArr3;
                    j4 = vlUIBYft3.UgSSdblux;
                    if (j4 > 0) {
                        long LjzdkTaiR = to0.LjzdkTaiR(j3 * 8, 1000000L, j4, RoundingMode.HALF_DOWN);
                        if (LjzdkTaiR > 0 && LjzdkTaiR < 2147483647L) {
                            i42Var3.getClass();
                            f32 f32Var2 = new f32(i42Var3);
                            f32Var2.pCMOplmOO = (int) LjzdkTaiR;
                            i42 i42Var4 = new i42(f32Var2);
                            V616zeBKH v616zeBKH2 = new V616zeBKH(vlUIBYft3);
                            v616zeBKH2.HFMOOd6dn = i42Var4;
                            vlUIBYft3 = new VlUIBYft(v616zeBKH2);
                        }
                    }
                    VlUIBYft vlUIBYft6 = vlUIBYft3;
                    int i48 = vlUIBYft6.whjgU;
                    i42 i42Var5 = vlUIBYft6.HFMOOd6dn;
                    DataModel_n61 n61Var2 = vlUIBYft6.AAWjF6fH;
                    long j18 = vlUIBYft6.ezDzCv6;
                    RoundingMode roundingMode = RoundingMode.DOWN;
                    long LjzdkTaiR2 = to0.LjzdkTaiR(j2, 1000000L, j18, roundingMode);
                    int[] rGxYDgGQl = EffectDef_QiFiuoIc.rGxYDgGQl(arrayList2);
                    n61Var = vlUIBYft6.ADIKda;
                    if (n61Var != null) {
                        to0.kYyJL6z(j18, jArr5);
                        return new V23Y3T(vlUIBYft6, jArr4, iArr8, i11, jArr5, iArr9, rGxYDgGQl, r31, LjzdkTaiR2, i10);
                    }
                    int i49 = n61Var.AAWjF6fH;
                    if (i49 == 1 && i48 == 1) {
                        int length4 = jArr5.length;
                        if (length4 >= 2) {
                            n61Var2.getClass();
                            long f6rOkeW3 = n61Var2.f6rOkeW(0);
                            long f6rOkeW4 = n61Var.f6rOkeW(0);
                            long j19 = vlUIBYft6.ul9uLJUM;
                            long LjzdkTaiR3 = f6rOkeW3 + to0.LjzdkTaiR(f6rOkeW4, j18, j19, roundingMode);
                            int i50 = length4 - 1;
                            vlUIBYft4 = vlUIBYft6;
                            j5 = j2;
                            int max3 = Math.max(0, Math.min(4, i50));
                            int max4 = Math.max(0, Math.min(length4 - 4, i50));
                            if (jArr5[0] > f6rOkeW3 || f6rOkeW3 >= jArr5[max3] || jArr5[max4] >= LjzdkTaiR3 || LjzdkTaiR3 > j5 + 2) {
                                j18 = j18;
                            } else {
                                long max5 = Math.max(0L, j5 - LjzdkTaiR3);
                                long j20 = f6rOkeW3 - jArr5[0];
                                long DataModel_j21 = i42Var5.IexGxNR;
                                long LjzdkTaiR4 = to0.LjzdkTaiR(j20, DataModel_j21, j18, roundingMode);
                                long LjzdkTaiR5 = to0.LjzdkTaiR(max5, DataModel_j21, j18, roundingMode);
                                j18 = j18;
                                if (LjzdkTaiR4 != 0) {
                                    j6 = j19;
                                    j7 = LjzdkTaiR4;
                                } else if (LjzdkTaiR5 != 0) {
                                    j6 = j19;
                                    j7 = 0;
                                }
                                if (j7 <= 2147483647L && LjzdkTaiR5 <= 2147483647L) {
                                    xeDxT.f6rOkeW = (int) j7;
                                    xeDxT.whjgU = (int) LjzdkTaiR5;
                                    to0.kYyJL6z(j18, jArr5);
                                    return new V23Y3T(vlUIBYft4, jArr4, iArr8, i11, jArr5, iArr9, rGxYDgGQl, r31, to0.LjzdkTaiR(n61Var.f6rOkeW(0), 1000000L, j6, roundingMode), i10);
                                }
                            }
                        } else {
                            vlUIBYft4 = vlUIBYft6;
                            j5 = j2;
                        }
                        i13 = 1;
                    } else {
                        vlUIBYft4 = vlUIBYft6;
                        j5 = j2;
                        i13 = 1;
                    }
                    if (i49 == i13 && n61Var.f6rOkeW(0) == 0) {
                        n61Var2.getClass();
                        long f6rOkeW5 = n61Var2.f6rOkeW(0);
                        for (int DataModel_i51 = 0; DataModel_i51 < jArr5.length; DataModel_i51++) {
                            jArr5[DataModel_i51] = to0.LjzdkTaiR(jArr5[DataModel_i51] - f6rOkeW5, 1000000L, j18, RoundingMode.DOWN);
                        }
                        return new V23Y3T(vlUIBYft4, jArr4, iArr8, i11, jArr5, iArr9, rGxYDgGQl, r31, to0.LjzdkTaiR(j5 - f6rOkeW5, 1000000L, j18, RoundingMode.DOWN), i10);
                    }
                    long j22 = j18;
                    VlUIBYft vlUIBYft7 = vlUIBYft4;
                    long[] jArr12 = jArr4;
                    int[] iArr10 = iArr8;
                    int UI_i52 = i10;
                    boolean z8 = i48 == 1;
                    int[] iArr11 = new int[i49];
                    int[] iArr12 = new int[i49];
                    n61Var2.getClass();
                    boolean z9 = z8;
                    int i53 = 0;
                    int i54 = 0;
                    int i55 = 0;
                    boolean z10 = false;
                    while (i54 < i49) {
                        int[] iArr13 = iArr10;
                        int[] iArr14 = iArr11;
                        long f6rOkeW6 = n61Var2.f6rOkeW(i54);
                        if (f6rOkeW6 != -1) {
                            iArr5 = iArr12;
                            i14 = i54;
                            long j23 = j22;
                            j22 = j23;
                            long LjzdkTaiR6 = to0.LjzdkTaiR(n61Var.f6rOkeW(i54), j23, vlUIBYft7.ul9uLJUM, RoundingMode.DOWN) + f6rOkeW6;
                            arrayList = arrayList2;
                            iArr14[i14] = to0.rj2oTU(jArr5, f6rOkeW6, true);
                            int binarySearch = Arrays.binarySearch(jArr5, LjzdkTaiR6);
                            if (binarySearch < 0) {
                                binarySearch = ~binarySearch;
                            } else {
                                while (true) {
                                    i15 = binarySearch + 1;
                                    if (i15 >= jArr5.length || jArr5[i15] != LjzdkTaiR6) {
                                        break;
                                    }
                                    binarySearch = i15;
                                }
                                if (!z9) {
                                    binarySearch = i15;
                                }
                            }
                            int i56 = binarySearch - 1;
                            int i57 = 0;
                            while (true) {
                                i16 = i56;
                                if (binarySearch >= jArr5.length) {
                                    break;
                                }
                                if (jArr5[binarySearch] < LjzdkTaiR6) {
                                    i56 = binarySearch;
                                } else {
                                    i57++;
                                    if (i57 > i42Var5.VqSO4Lt) {
                                        break;
                                    }
                                    i56 = i16;
                                }
                                binarySearch++;
                            }
                            iArr5[i14] = i16 + 1;
                            int i58 = iArr14[i14];
                            while (true) {
                                i17 = iArr14[i14];
                                if (i17 <= 0 || (iArr9[i17] & 1) != 0) {
                                    break;
                                }
                                iArr14[i14] = i17 - 1;
                            }
                            if (i17 == 0) {
                                z6 = false;
                                if ((iArr9[0] & 1) == 0) {
                                    iArr14[i14] = i58;
                                    while (true) {
                                        i17 = iArr14[i14];
                                        if (i17 >= iArr5[i14] || (iArr9[i17] & 1) != 0) {
                                            break;
                                        }
                                        iArr14[i14] = i17 + 1;
                                    }
                                }
                            } else {
                                z6 = false;
                            }
                            int i59 = iArr5[i14];
                            int i60 = (i59 - i17) + i55;
                            z10 |= i53 != i17 ? true : z6;
                            i53 = i59;
                            i55 = i60;
                        } else {
                            iArr5 = iArr12;
                            i14 = i54;
                            arrayList = arrayList2;
                        }
                        i54 = i14 + 1;
                        arrayList2 = arrayList;
                        iArr11 = iArr14;
                        iArr12 = iArr5;
                        iArr10 = iArr13;
                    }
                    int[] iArr15 = iArr10;
                    int[] iArr16 = iArr11;
                    int[] iArr17 = iArr12;
                    ArrayList arrayList3 = arrayList2;
                    boolean z11 = z10 | (i55 != UI_i52);
                    long[] jArr13 = z11 ? new long[i55] : jArr12;
                    int[] iArr18 = z11 ? new int[i55] : iArr15;
                    if (true == z11) {
                        i11 = 0;
                    }
                    int[] iArr19 = z11 ? new int[i55] : iArr9;
                    ArrayList arrayList4 = z11 ? new ArrayList() : arrayList3;
                    long[] jArr14 = new long[i55];
                    int i61 = 0;
                    int i62 = 0;
                    boolean z12 = false;
                    long j24 = 0;
                    while (i62 < i49) {
                        long f6rOkeW7 = n61Var2.f6rOkeW(i62);
                        int i63 = i49;
                        int i64 = iArr16[i62];
                        long[] jArr15 = jArr14;
                        int i65 = iArr17[i62];
                        if (z11) {
                            z5 = z12;
                            int i66 = i65 - i64;
                            System.arraycopy(jArr12, i64, jArr13, i61, i66);
                            jArr6 = jArr12;
                            iArr4 = iArr15;
                            System.arraycopy(iArr4, i64, iArr18, i61, i66);
                            System.arraycopy(iArr9, i64, iArr19, i61, i66);
                        } else {
                            jArr6 = jArr12;
                            z5 = z12;
                            iArr4 = iArr15;
                        }
                        z12 = z5;
                        int i67 = i61;
                        int i68 = i11;
                        while (i64 < i65) {
                            int i69 = i64;
                            int[] iArr20 = iArr19;
                            long j25 = vlUIBYft7.ul9uLJUM;
                            RoundingMode roundingMode2 = RoundingMode.DOWN;
                            long LjzdkTaiR7 = to0.LjzdkTaiR(j24, 1000000L, j25, roundingMode2);
                            long LjzdkTaiR8 = to0.LjzdkTaiR(jArr5[i69] - f6rOkeW7, 1000000L, j22, roundingMode2);
                            z12 = (!(LjzdkTaiR8 >= 0)) | z12;
                            jArr15[i67] = LjzdkTaiR7 + LjzdkTaiR8;
                            if (z11 && iArr18[i67] > i68) {
                                i68 = iArr4[i69];
                            }
                            if (z11 && r31 == 0 && (iArr20[i67] & 1) != 0) {
                                arrayList4.add(Integer.valueOf(i67));
                            }
                            i67++;
                            i64 = i69 + 1;
                            iArr19 = iArr20;
                        }
                        j24 = n61Var.f6rOkeW(i62) + j24;
                        i62++;
                        i11 = i68;
                        iArr15 = iArr4;
                        i49 = i63;
                        jArr12 = jArr6;
                        jArr14 = jArr15;
                        iArr19 = iArr19;
                        i61 = i67;
                    }
                    int[] iArr21 = iArr19;
                    long[] jArr16 = jArr14;
                    boolean z13 = z12;
                    long LjzdkTaiR9 = to0.LjzdkTaiR(j24, 1000000L, vlUIBYft7.ul9uLJUM, RoundingMode.DOWN);
                    if (z13) {
                        i42Var5.getClass();
                        f32 f32Var3 = new f32(i42Var5);
                        f32Var3.rGxYDgGQl = true;
                        i42 i42Var6 = new i42(f32Var3);
                        V616zeBKH v616zeBKH3 = new V616zeBKH(vlUIBYft7);
                        v616zeBKH3.HFMOOd6dn = i42Var6;
                        vlUIBYft7 = new VlUIBYft(v616zeBKH3);
                    }
                    return new V23Y3T(vlUIBYft7, jArr13, iArr18, i11, jArr16, iArr21, EffectDef_QiFiuoIc.rGxYDgGQl(arrayList4), r31, LjzdkTaiR9, jArr13.length);
                }
                pCMOplmOO = 0;
            }
        }
        z2 = false;
        ArrayList arrayList22 = new ArrayList();
        if (xi0Var3 != null) {
        }
        if (z2) {
        }
        int[] iArr82 = iArr;
        int[] iArr92 = iArr3;
        j4 = vlUIBYft3.UgSSdblux;
        if (j4 > 0) {
        }
        VlUIBYft vlUIBYft62 = vlUIBYft3;
        int i482 = vlUIBYft62.whjgU;
        i42 i42Var52 = vlUIBYft62.HFMOOd6dn;
        DataModel_n61 n61Var22 = vlUIBYft62.AAWjF6fH;
        long j182 = vlUIBYft62.ezDzCv6;
        RoundingMode roundingMode3 = RoundingMode.DOWN;
        long LjzdkTaiR22 = to0.LjzdkTaiR(j2, 1000000L, j182, roundingMode3);
        int[] rGxYDgGQl2 = EffectDef_QiFiuoIc.rGxYDgGQl(arrayList22);
        n61Var = vlUIBYft62.ADIKda;
        if (n61Var != null) {
        }
    }

    public static jw0 ezDzCv6(xi0 xi0Var) {
        long ul9uLJUM;
        long ul9uLJUM2;
        xi0Var.JDp16(8);
        if (((xi0Var.whjgU() >> 24) & 255) == 0) {
            ul9uLJUM = xi0Var.vnhhF08tq();
            ul9uLJUM2 = xi0Var.vnhhF08tq();
        } else {
            ul9uLJUM = xi0Var.ul9uLJUM();
            ul9uLJUM2 = xi0Var.ul9uLJUM();
        }
        return new jw0(ul9uLJUM, ul9uLJUM2, xi0Var.vnhhF08tq());
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e7, code lost:
    
        if (r7 == 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
    
        r7 = -9223372036854775807L;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x1162  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x118c  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0f5f  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0f61  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x10c3  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x10c9  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x027c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:678:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList f6rOkeW(tu0 tu0Var, XeDxT xeDxT, long j, g02 g02Var, boolean Ads_z, boolean z2, h21 h21Var) {
        ArrayList arrayList;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z3;
        long j3;
        long j4;
        long LjzdkTaiR;
        int whjgU;
        int Ads_i8;
        int UI_i9;
        long j5;
        long j6;
        int i10;
        int i11;
        String str;
        cv0 whjgU2;
        int i12;
        tu0 tu0Var2;
        int i13;
        DataModel_n61 n61Var;
        DataModel_n61 n61Var2;
        i42 i42Var;
        VlUIBYft vlUIBYft;
        h21 h21Var2;
        tu0 ezDzCv6;
        Pair HFMOOd6dn;
        cv0 whjgU3;
        int i14;
        boolean Ads_z4;
        long j7;
        short s;
        int i15;
        int i16;
        int i17;
        long j8;
        xi0 xi0Var;
        short s2;
        g02 g02Var2;
        String str2;
        tu0 tu0Var3;
        int i18;
        int i19;
        char c;
        String str3;
        String str4;
        int i20;
        int DataModel_i21;
        boolean z5;
        String str5;
        UI_gvdXcGa4 gvdxcga4;
        int i22;
        int i23;
        boolean z6;
        String str6;
        String str7;
        int i24;
        PoseTrack_BwRocq bwRocq;
        int i25;
        UI_gvdXcGa4 gvdxcga42;
        int i26;
        int i27;
        boolean z7;
        int i28;
        char c2;
        int i29;
        boolean z8;
        int i30;
        String str8;
        boolean z9;
        boolean z10;
        boolean z11;
        int i31;
        g02 g02Var3;
        int i32;
        int i33;
        int i34;
        xi0 xi0Var2;
        long j9;
        char c3;
        boolean z12;
        long j10;
        l51 l51Var;
        String str9;
        boolean z13;
        boolean z14;
        VlUIBYft vlUIBYft2;
        ArrayList arrayList2;
        tu0 tu0Var4 = tu0Var;
        ArrayList arrayList3 = new ArrayList();
        int i35 = 0;
        while (true) {
            ArrayList arrayList4 = tu0Var4.l844Z;
            if (i35 >= arrayList4.size()) {
                return arrayList3;
            }
            tu0 tu0Var5 = (tu0) arrayList4.get(i35);
            if (tu0Var5.whjgU != 1953653099) {
                arrayList2 = arrayList3;
                i12 = i35;
            } else {
                cv0 whjgU4 = tu0Var4.whjgU(1836476516);
                whjgU4.getClass();
                tu0 ezDzCv62 = tu0Var5.ezDzCv6(1835297121);
                ezDzCv62.getClass();
                cv0 whjgU5 = ezDzCv62.whjgU(1751411826);
                whjgU5.getClass();
                xi0 xi0Var3 = whjgU5.ezDzCv6;
                xi0Var3.JDp16(16);
                int whjgU6 = xi0Var3.whjgU();
                int i36 = whjgU6 == 1936684398 ? 1 : whjgU6 == 1986618469 ? 2 : (whjgU6 == 1952807028 || whjgU6 == 1935832172 || whjgU6 == 1937072756 || whjgU6 == 1668047728 || whjgU6 == 1937072752) ? 3 : whjgU6 == 1835365473 ? 5 : -1;
                int i37 = 0;
                if (i36 == -1) {
                    h21Var2 = h21Var;
                    arrayList = arrayList3;
                } else {
                    cv0 whjgU7 = tu0Var5.whjgU(1953196132);
                    whjgU7.getClass();
                    xi0 xi0Var4 = whjgU7.ezDzCv6;
                    xi0Var4.JDp16(8);
                    int whjgU8 = (xi0Var4.whjgU() >> 24) & 255;
                    xi0Var4.lfEweIeJ(whjgU8 == 0 ? 8 : 16);
                    int whjgU9 = xi0Var4.whjgU();
                    xi0Var4.lfEweIeJ(4);
                    int i38 = xi0Var4.whjgU;
                    int i39 = 0;
                    while (true) {
                        int i40 = whjgU8 == 0 ? 4 : 8;
                        arrayList = arrayList3;
                        if (i39 >= i40) {
                            xi0Var4.lfEweIeJ(i40);
                            break;
                        }
                        if (xi0Var4.f6rOkeW[i38 + i39] != -1) {
                            j2 = whjgU8 == 0 ? xi0Var4.vnhhF08tq() : xi0Var4.AAWjF6fH();
                        } else {
                            i39++;
                            arrayList3 = arrayList;
                        }
                    }
                    xi0Var4.lfEweIeJ(10);
                    int jFnKp = xi0Var4.jFnKp();
                    xi0Var4.lfEweIeJ(4);
                    int whjgU10 = xi0Var4.whjgU();
                    int whjgU11 = xi0Var4.whjgU();
                    xi0Var4.lfEweIeJ(4);
                    int whjgU12 = xi0Var4.whjgU();
                    int whjgU13 = xi0Var4.whjgU();
                    int i41 = -65536;
                    if (whjgU10 == 0) {
                        if (whjgU11 == 65536) {
                            if (whjgU12 != -65536) {
                                if (whjgU12 == 65536) {
                                    z14 = whjgU13 != 0;
                                    whjgU12 = 65536;
                                } else {
                                    whjgU11 = 65536;
                                }
                            } else if (whjgU13 == 0) {
                                z14 = false;
                            } else {
                                z13 = true;
                                z14 = true;
                                if (z13 == z14) {
                                    i6 = 90;
                                    i4 = 0;
                                    i7 = 16;
                                    i5 = Parser.ARGC_LIMIT;
                                    xi0Var4.lfEweIeJ(i7);
                                    short DeqBrqJkz = xi0Var4.DeqBrqJkz();
                                    int i42 = i36;
                                    xi0Var4.lfEweIeJ(2);
                                    short DeqBrqJkz2 = xi0Var4.DeqBrqJkz();
                                    int i43 = jFnKp;
                                    boolean z15 = (((long) whjgU13) * ((long) i4)) - (((long) i5) * ((long) whjgU12)) >= 0;
                                    j3 = j != -9223372036854775807L ? j2 : j;
                                    long j11 = ezDzCv6(whjgU4.ezDzCv6).ezDzCv6;
                                    if (j3 != -9223372036854775807L) {
                                        j4 = j11;
                                        LjzdkTaiR = -9223372036854775807L;
                                    } else {
                                        j4 = j11;
                                        LjzdkTaiR = to0.LjzdkTaiR(j3, 1000000L, j4, RoundingMode.DOWN);
                                    }
                                    tu0 ezDzCv63 = ezDzCv62.ezDzCv6(1835626086);
                                    ezDzCv63.getClass();
                                    tu0 ezDzCv64 = ezDzCv63.ezDzCv6(1937007212);
                                    ezDzCv64.getClass();
                                    cv0 whjgU14 = ezDzCv62.whjgU(1835296868);
                                    whjgU14.getClass();
                                    xi0 xi0Var5 = whjgU14.ezDzCv6;
                                    xi0Var5.JDp16(8);
                                    whjgU = (xi0Var5.whjgU() >> 24) & 255;
                                    xi0Var5.lfEweIeJ(whjgU != 0 ? 8 : 16);
                                    long vnhhF08tq = xi0Var5.vnhhF08tq();
                                    int i44 = xi0Var5.whjgU;
                                    Ads_i8 = 0;
                                    while (true) {
                                        UI_i9 = whjgU != 0 ? 4 : 8;
                                        if (Ads_i8 < UI_i9) {
                                            j5 = vnhhF08tq;
                                            xi0Var5.lfEweIeJ(UI_i9);
                                            j6 = -9223372036854775807L;
                                            break;
                                        }
                                        if (xi0Var5.f6rOkeW[i44 + Ads_i8] != -1) {
                                            long vnhhF08tq2 = whjgU == 0 ? xi0Var5.vnhhF08tq() : xi0Var5.AAWjF6fH();
                                            j6 = vnhhF08tq2 == 0 ? -9223372036854775807L : to0.LjzdkTaiR(vnhhF08tq2, 1000000L, vnhhF08tq, RoundingMode.DOWN);
                                            j5 = vnhhF08tq;
                                        } else {
                                            Ads_i8++;
                                        }
                                    }
                                    int jFnKp2 = xi0Var5.jFnKp();
                                    char c4 = 2;
                                    char[] cArr = {(char) (((jFnKp2 >> 10) & 31) + 96), (char) (((jFnKp2 >> 5) & 31) + 96), (char) ((jFnKp2 & 31) + 96)};
                                    i11 = 0;
                                    for (i10 = 3; i11 < i10; i10 = 3) {
                                        char c5 = cArr[i11];
                                        if (c5 < 'a' || c5 > 'Ads_z') {
                                            str = null;
                                            break;
                                        }
                                        i11++;
                                    }
                                    str = new String(cArr);
                                    whjgU2 = ezDzCv64.whjgU(1937011556);
                                    if (whjgU2 != null) {
                                        EffectDef_ZbzY8.EdgpIq("Ignoring track where sample table (stbl) box Net_is missing a sample description (stsd).");
                                        h21Var2 = h21Var;
                                    } else {
                                        xi0 xi0Var6 = whjgU2.ezDzCv6;
                                        xi0Var6.JDp16(12);
                                        int whjgU15 = xi0Var6.whjgU();
                                        UI_gvdXcGa4 gvdxcga43 = new UI_gvdXcGa4(whjgU15);
                                        int i45 = i6;
                                        int i46 = 0;
                                        while (true) {
                                            String str10 = "text/x-unknown";
                                            if (i46 < whjgU15) {
                                                long j12 = LjzdkTaiR;
                                                int i47 = xi0Var6.whjgU;
                                                int whjgU16 = xi0Var6.whjgU();
                                                if (whjgU16 > 0) {
                                                    i14 = i47;
                                                    Ads_z4 = 1;
                                                } else {
                                                    i14 = i47;
                                                    Ads_z4 = i37;
                                                }
                                                String str11 = "childAtomSize must be positive";
                                                EffectDef_BglaSBzKQ.HyZdy("childAtomSize must be positive", Ads_z4);
                                                int whjgU17 = xi0Var6.whjgU();
                                                int i48 = whjgU15;
                                                if (whjgU17 == 1635148593 || whjgU17 == 1635148595 || whjgU17 == 1701733238 || whjgU17 == 1831958048 || whjgU17 == 1836070006 || whjgU17 == 1752589105 || whjgU17 == 1751479857 || whjgU17 == 1987470129 || whjgU17 == 1987471665 || whjgU17 == 1932670515 || whjgU17 == 1211250227 || whjgU17 == 1748121139 || whjgU17 == 1987063864 || whjgU17 == 1987063865 || whjgU17 == 1635135537 || whjgU17 == 1685479798 || whjgU17 == 1685479729 || whjgU17 == 1685481573 || whjgU17 == 1685481521 || whjgU17 == 1634760241 || whjgU17 == 1684108849) {
                                                    int i49 = whjgU9;
                                                    j7 = j6;
                                                    s = DeqBrqJkz2;
                                                    i15 = i35;
                                                    i16 = i42;
                                                    i17 = i43;
                                                    int i50 = i45;
                                                    j8 = j12;
                                                    String str12 = str;
                                                    xi0Var = xi0Var6;
                                                    int DataModel_i51 = whjgU17;
                                                    int UI_i52 = i14;
                                                    int i53 = whjgU16;
                                                    xi0Var.JDp16(UI_i52 + 16);
                                                    xi0Var.lfEweIeJ(16);
                                                    int jFnKp3 = xi0Var.jFnKp();
                                                    int jFnKp4 = xi0Var.jFnKp();
                                                    xi0Var.lfEweIeJ(50);
                                                    int i54 = xi0Var.whjgU;
                                                    s2 = DeqBrqJkz;
                                                    if (DataModel_i51 == 1701733238) {
                                                        Pair AAWjF6fH = AAWjF6fH(xi0Var, UI_i52, i53);
                                                        if (AAWjF6fH != null) {
                                                            int intValue = ((Integer) AAWjF6fH.first).intValue();
                                                            if (g02Var == null) {
                                                                i31 = intValue;
                                                                g02Var3 = null;
                                                            } else {
                                                                i31 = intValue;
                                                                g02Var3 = g02Var.f6rOkeW(((TqOssQTz) AAWjF6fH.second).whjgU);
                                                            }
                                                            ((TqOssQTz[]) gvdxcga43.ul9uLJUM)[i46] = (TqOssQTz) AAWjF6fH.second;
                                                        } else {
                                                            i31 = 1701733238;
                                                            g02Var3 = g02Var;
                                                        }
                                                        xi0Var.JDp16(i54);
                                                        DataModel_i51 = i31;
                                                        g02Var2 = g02Var3;
                                                    } else {
                                                        g02Var2 = g02Var;
                                                    }
                                                    i14 = UI_i52;
                                                    if (DataModel_i51 == 1831958048) {
                                                        str2 = "video/mpeg";
                                                    } else if (DataModel_i51 == 1211250227) {
                                                        DataModel_i51 = 1211250227;
                                                        str2 = "video/3gpp";
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    g02 g02Var4 = g02Var2;
                                                    boolean z16 = z15;
                                                    int i55 = i54;
                                                    tu0Var3 = tu0Var5;
                                                    float f = 1.0f;
                                                    PoseTrack_BwRocq bwRocq2 = null;
                                                    int i56 = -1;
                                                    int i57 = 8;
                                                    int i58 = -1;
                                                    int i59 = -1;
                                                    List list = null;
                                                    int i60 = -1;
                                                    int i61 = -1;
                                                    int i62 = -1;
                                                    int i63 = -1;
                                                    boolean z17 = false;
                                                    int i64 = -1;
                                                    ByteBuffer byteBuffer = null;
                                                    String str13 = null;
                                                    f91 f91Var = null;
                                                    byte[] bArr = null;
                                                    WMevd wMevd = null;
                                                    uJBfz2bD ujbfz2bd = null;
                                                    i18 = i46;
                                                    int i65 = 8;
                                                    while (i55 - i14 < i53) {
                                                        xi0Var.JDp16(i55);
                                                        int i66 = xi0Var.whjgU;
                                                        int whjgU18 = xi0Var.whjgU();
                                                        int i67 = i55;
                                                        if (whjgU18 != 0) {
                                                            i22 = whjgU18;
                                                        } else {
                                                            if (xi0Var.whjgU - i14 == i53) {
                                                                break;
                                                            }
                                                            i22 = 0;
                                                        }
                                                        if (i22 > 0) {
                                                            i23 = i53;
                                                            z6 = true;
                                                        } else {
                                                            i23 = i53;
                                                            z6 = false;
                                                        }
                                                        EffectDef_BglaSBzKQ.HyZdy(str11, z6);
                                                        int whjgU19 = xi0Var.whjgU();
                                                        if (whjgU19 == 1635148611) {
                                                            int i68 = i66 + 8;
                                                            EffectDef_BglaSBzKQ.HyZdy(null, str2 == null);
                                                            xi0Var.JDp16(i68);
                                                            MakiC f6rOkeW2 = MakiC.f6rOkeW(xi0Var);
                                                            list = f6rOkeW2.f6rOkeW;
                                                            gvdxcga43.whjgU = f6rOkeW2.whjgU;
                                                            if (z17) {
                                                                z11 = true;
                                                            } else {
                                                                f = f6rOkeW2.QVd7WzeM;
                                                                z11 = false;
                                                            }
                                                            String str14 = f6rOkeW2.ETXmI;
                                                            int i69 = f6rOkeW2.AAWjF6fH;
                                                            int i70 = f6rOkeW2.HFMOOd6dn;
                                                            i58 = f6rOkeW2.pCMOplmOO;
                                                            int i71 = f6rOkeW2.ADIKda;
                                                            int i72 = f6rOkeW2.l844Z;
                                                            str13 = str14;
                                                            str7 = str11;
                                                            bwRocq = bwRocq2;
                                                            i25 = DataModel_i51;
                                                            gvdxcga42 = gvdxcga43;
                                                            z17 = z11;
                                                            str6 = "video/avc";
                                                            i65 = f6rOkeW2.UgSSdblux;
                                                            i62 = i69;
                                                            i56 = i71;
                                                            i59 = i70;
                                                            i57 = i72;
                                                        } else {
                                                            if (whjgU19 == 1752589123) {
                                                                int i73 = i66 + 8;
                                                                EffectDef_BglaSBzKQ.HyZdy(null, str2 == null);
                                                                xi0Var.JDp16(i73);
                                                                YakeyN f6rOkeW3 = YakeyN.f6rOkeW(xi0Var, false, null);
                                                                list = f6rOkeW3.f6rOkeW;
                                                                gvdxcga43.whjgU = f6rOkeW3.whjgU;
                                                                if (z17) {
                                                                    z10 = true;
                                                                } else {
                                                                    f = f6rOkeW3.ETXmI;
                                                                    z10 = false;
                                                                }
                                                                int i74 = f6rOkeW3.yzolvGg;
                                                                int i75 = f6rOkeW3.ezDzCv6;
                                                                String str15 = f6rOkeW3.LyrUgTu;
                                                                int i76 = f6rOkeW3.QVd7WzeM;
                                                                if (i76 == -1) {
                                                                    i76 = i60;
                                                                }
                                                                int i77 = f6rOkeW3.ul9uLJUM;
                                                                int i78 = f6rOkeW3.l844Z;
                                                                int i79 = f6rOkeW3.pCMOplmOO;
                                                                int i80 = f6rOkeW3.ADIKda;
                                                                int i81 = f6rOkeW3.AAWjF6fH;
                                                                int i82 = f6rOkeW3.UgSSdblux;
                                                                int i83 = f6rOkeW3.HFMOOd6dn;
                                                                i60 = i76;
                                                                i57 = i82;
                                                                i63 = i78;
                                                                i59 = i79;
                                                                bwRocq = f6rOkeW3.wZgCypW;
                                                                str7 = str11;
                                                                str13 = str15;
                                                                i25 = DataModel_i51;
                                                                gvdxcga42 = gvdxcga43;
                                                                i64 = i77;
                                                                i58 = i80;
                                                                i56 = i81;
                                                                str6 = "video/hevc";
                                                                z17 = z10;
                                                                i62 = i74;
                                                                i65 = i83;
                                                                i61 = i75;
                                                            } else if (whjgU19 == 1818785347) {
                                                                int i84 = i66 + 8;
                                                                EffectDef_BglaSBzKQ.HyZdy("lhvC must follow hvcC atom", "video/hevc".equals(str2));
                                                                if (bwRocq2 != null) {
                                                                    z9 = ((h41) bwRocq2.ADIKda).size() >= 2;
                                                                } else {
                                                                    z9 = false;
                                                                    bwRocq2 = null;
                                                                }
                                                                EffectDef_BglaSBzKQ.HyZdy("must have at least two layers", z9);
                                                                xi0Var.JDp16(i84);
                                                                bwRocq2.getClass();
                                                                YakeyN f6rOkeW4 = YakeyN.f6rOkeW(xi0Var, true, bwRocq2);
                                                                EffectDef_BglaSBzKQ.HyZdy("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", gvdxcga43.whjgU == f6rOkeW4.whjgU);
                                                                int i85 = f6rOkeW4.pCMOplmOO;
                                                                if (i85 != -1) {
                                                                    EffectDef_BglaSBzKQ.HyZdy("colorSpace must be the same for both views", i59 == i85);
                                                                }
                                                                int i86 = f6rOkeW4.ADIKda;
                                                                if (i86 != -1) {
                                                                    EffectDef_BglaSBzKQ.HyZdy("colorRange must be the same for both views", i58 == i86);
                                                                }
                                                                int i87 = f6rOkeW4.AAWjF6fH;
                                                                if (i87 != -1) {
                                                                    EffectDef_BglaSBzKQ.HyZdy("colorTransfer must be the same for both views", i56 == i87);
                                                                }
                                                                EffectDef_BglaSBzKQ.HyZdy("bitdepthLuma must be the same for both views", i57 == f6rOkeW4.UgSSdblux);
                                                                EffectDef_BglaSBzKQ.HyZdy("bitdepthChroma must be the same for both views", i65 == f6rOkeW4.HFMOOd6dn);
                                                                if (list == null) {
                                                                    throw y.f6rOkeW(null, "initializationData must be already set from hvcC atom");
                                                                }
                                                                d41 d41Var = h41.AAWjF6fH;
                                                                c41 c41Var = new c41(4);
                                                                c41Var.whjgU(list);
                                                                c41Var.whjgU(f6rOkeW4.f6rOkeW);
                                                                list = c41Var.UgSSdblux();
                                                                str13 = f6rOkeW4.LyrUgTu;
                                                                str6 = "video/mv-hevc";
                                                                str7 = str11;
                                                                bwRocq = bwRocq2;
                                                                i25 = DataModel_i51;
                                                                gvdxcga42 = gvdxcga43;
                                                            } else if (whjgU19 == 1987470147) {
                                                                int i88 = i66 + 8;
                                                                EffectDef_BglaSBzKQ.HyZdy(null, str2 == null);
                                                                xi0Var.JDp16(i88);
                                                                UI_gvdXcGa4 LyrUgTu = UI_gvdXcGa4.LyrUgTu(xi0Var);
                                                                list = (List) LyrUgTu.ul9uLJUM;
                                                                gvdxcga43.whjgU = LyrUgTu.whjgU;
                                                                str13 = (String) LyrUgTu.l844Z;
                                                                i57 = LyrUgTu.ezDzCv6;
                                                                i65 = i57;
                                                                str6 = "video/vvc";
                                                                str7 = str11;
                                                                bwRocq = bwRocq2;
                                                                i25 = DataModel_i51;
                                                                gvdxcga42 = gvdxcga43;
                                                                i62 = 16;
                                                            } else {
                                                                if (whjgU19 == 1986361461) {
                                                                    xi0Var.JDp16(i66 + 8);
                                                                    int i89 = xi0Var.whjgU;
                                                                    str6 = str2;
                                                                    UI_UCRH6ME ucrh6me = null;
                                                                    while (i89 - i66 < i22) {
                                                                        xi0Var.JDp16(i89);
                                                                        int whjgU20 = xi0Var.whjgU();
                                                                        if (whjgU20 > 0) {
                                                                            i29 = i89;
                                                                            z8 = true;
                                                                        } else {
                                                                            i29 = i89;
                                                                            z8 = false;
                                                                        }
                                                                        EffectDef_BglaSBzKQ.HyZdy(str11, z8);
                                                                        int i90 = i57;
                                                                        if (xi0Var.whjgU() == 1702454643) {
                                                                            xi0Var.JDp16(i29 + 8);
                                                                            int i91 = xi0Var.whjgU;
                                                                            while (true) {
                                                                                if (i91 - i29 >= whjgU20) {
                                                                                    i30 = whjgU20;
                                                                                    str8 = str11;
                                                                                    ucrh6me = null;
                                                                                    break;
                                                                                }
                                                                                xi0Var.JDp16(i91);
                                                                                int whjgU21 = xi0Var.whjgU();
                                                                                EffectDef_BglaSBzKQ.HyZdy(str11, whjgU21 > 0);
                                                                                int i92 = i91;
                                                                                if (xi0Var.whjgU() == 1937011305) {
                                                                                    xi0Var.lfEweIeJ(4);
                                                                                    int BeCsUfuE = xi0Var.BeCsUfuE();
                                                                                    i30 = whjgU20;
                                                                                    str8 = str11;
                                                                                    ucrh6me = new UI_UCRH6ME(21, new cl5Ig7uSJ(1 == (BeCsUfuE & 1), (BeCsUfuE & 2) == 2, (BeCsUfuE & 8) == 8));
                                                                                } else {
                                                                                    i91 = i92 + whjgU21;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            i30 = whjgU20;
                                                                            str8 = str11;
                                                                        }
                                                                        i89 = i29 + i30;
                                                                        i57 = i90;
                                                                        str11 = str8;
                                                                    }
                                                                    str7 = str11;
                                                                    i24 = i57;
                                                                    UI_ld9AgrP2i ld9agrp2i = ucrh6me == null ? null : new UI_ld9AgrP2i(20, ucrh6me);
                                                                    if (ld9agrp2i != null) {
                                                                        UI_UCRH6ME ucrh6me2 = (UI_UCRH6ME) ld9agrp2i.AAWjF6fH;
                                                                        if (bwRocq2 == null) {
                                                                            bwRocq2 = null;
                                                                        } else if (((h41) bwRocq2.ADIKda).size() >= 2) {
                                                                            cl5Ig7uSJ cl5ig7usj = (cl5Ig7uSJ) ucrh6me2.AAWjF6fH;
                                                                            EffectDef_BglaSBzKQ.HyZdy("both eye views must be marked as available", cl5ig7usj.f6rOkeW && cl5ig7usj.whjgU);
                                                                            EffectDef_BglaSBzKQ.HyZdy("for MV-HEVC, eye_views_reversed must be set to false", !((cl5Ig7uSJ) ucrh6me2.AAWjF6fH).ezDzCv6);
                                                                            bwRocq = bwRocq2;
                                                                            i25 = DataModel_i51;
                                                                            gvdxcga42 = gvdxcga43;
                                                                            i26 = i65;
                                                                            i27 = i58;
                                                                        }
                                                                        if (i60 == -1) {
                                                                            bwRocq = bwRocq2;
                                                                            i25 = DataModel_i51;
                                                                            gvdxcga42 = gvdxcga43;
                                                                            if (true != ((cl5Ig7uSJ) ucrh6me2.AAWjF6fH).ezDzCv6) {
                                                                                i57 = i24;
                                                                                i60 = 4;
                                                                            } else {
                                                                                i60 = 5;
                                                                                i57 = i24;
                                                                            }
                                                                        } else {
                                                                            bwRocq = bwRocq2;
                                                                            i25 = DataModel_i51;
                                                                            gvdxcga42 = gvdxcga43;
                                                                            i57 = i24;
                                                                        }
                                                                    } else {
                                                                        bwRocq = bwRocq2;
                                                                        i25 = DataModel_i51;
                                                                        gvdxcga42 = gvdxcga43;
                                                                        i26 = i65;
                                                                        i27 = i58;
                                                                    }
                                                                } else {
                                                                    str6 = str2;
                                                                    str7 = str11;
                                                                    i24 = i57;
                                                                    if (whjgU19 == 1685480259 || whjgU19 == 1685485123 || whjgU19 == 1685485379) {
                                                                        bwRocq = bwRocq2;
                                                                        i25 = DataModel_i51;
                                                                        gvdxcga42 = gvdxcga43;
                                                                        i26 = i65;
                                                                        i27 = i58;
                                                                        f91Var = f91.ezDzCv6(xi0Var);
                                                                    } else if (whjgU19 == 1987076931) {
                                                                        int i93 = i66 + 12;
                                                                        EffectDef_BglaSBzKQ.HyZdy(null, str6 == null);
                                                                        xi0Var.JDp16(i93);
                                                                        byte BeCsUfuE2 = (byte) xi0Var.BeCsUfuE();
                                                                        byte BeCsUfuE3 = (byte) xi0Var.BeCsUfuE();
                                                                        int BeCsUfuE4 = xi0Var.BeCsUfuE();
                                                                        int i94 = BeCsUfuE4 >> 4;
                                                                        int i95 = BeCsUfuE4 >> 1;
                                                                        String str16 = DataModel_i51 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                                        if (str16.equals("video/x-vnd.on2.vp9")) {
                                                                            byte[] bArr2 = q50.f6rOkeW;
                                                                            i28 = 1;
                                                                            c2 = 3;
                                                                            list = h41.VqSO4Lt(new byte[]{1, 1, BeCsUfuE2, 2, 1, BeCsUfuE3, 3, 1, (byte) i94, 4, 1, (byte) (i95 & 7)});
                                                                        } else {
                                                                            i28 = 1;
                                                                            c2 = 3;
                                                                        }
                                                                        int i96 = BeCsUfuE4 & 1;
                                                                        int BeCsUfuE5 = xi0Var.BeCsUfuE();
                                                                        int BeCsUfuE6 = xi0Var.BeCsUfuE();
                                                                        int whjgU22 = ak1.whjgU(BeCsUfuE5);
                                                                        int i97 = i28 != i96 ? 2 : 1;
                                                                        i59 = whjgU22;
                                                                        bwRocq = bwRocq2;
                                                                        i25 = DataModel_i51;
                                                                        i58 = i97;
                                                                        gvdxcga42 = gvdxcga43;
                                                                        str6 = str16;
                                                                        i57 = i94;
                                                                        i65 = i57;
                                                                        i56 = ak1.ezDzCv6(BeCsUfuE6);
                                                                    } else if (whjgU19 == 1635135811) {
                                                                        int i98 = i22 - 8;
                                                                        byte[] bArr3 = new byte[i98];
                                                                        xi0Var.j8bBm6Bc(bArr3, 0, i98);
                                                                        list = h41.VqSO4Lt(bArr3);
                                                                        MediaCodec_CMVPZf8S VqSO4Lt = MediaCodec_CMVPZf8S.VqSO4Lt(bArr3);
                                                                        if (VqSO4Lt != null) {
                                                                            str13 = (String) VqSO4Lt.LyrUgTu;
                                                                            i56 = VqSO4Lt.yzolvGg;
                                                                            i58 = VqSO4Lt.ETXmI;
                                                                            i59 = VqSO4Lt.QVd7WzeM;
                                                                            i57 = VqSO4Lt.AAWjF6fH;
                                                                            i65 = i57;
                                                                        } else {
                                                                            i57 = i24;
                                                                        }
                                                                        str6 = "video/av01";
                                                                        bwRocq = bwRocq2;
                                                                        i25 = DataModel_i51;
                                                                        gvdxcga42 = gvdxcga43;
                                                                    } else if (whjgU19 == 1668050025) {
                                                                        ByteBuffer order = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                                        order.position(21);
                                                                        order.putShort(xi0Var.DeqBrqJkz());
                                                                        order.putShort(xi0Var.DeqBrqJkz());
                                                                        byteBuffer = order;
                                                                        bwRocq = bwRocq2;
                                                                        i25 = DataModel_i51;
                                                                        gvdxcga42 = gvdxcga43;
                                                                        i57 = i24;
                                                                    } else if (whjgU19 == 1835295606) {
                                                                        ByteBuffer order2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                                        short DeqBrqJkz3 = xi0Var.DeqBrqJkz();
                                                                        short DeqBrqJkz4 = xi0Var.DeqBrqJkz();
                                                                        short DeqBrqJkz5 = xi0Var.DeqBrqJkz();
                                                                        short DeqBrqJkz6 = xi0Var.DeqBrqJkz();
                                                                        bwRocq = bwRocq2;
                                                                        short DeqBrqJkz7 = xi0Var.DeqBrqJkz();
                                                                        i25 = DataModel_i51;
                                                                        short DeqBrqJkz8 = xi0Var.DeqBrqJkz();
                                                                        int i99 = i65;
                                                                        short DeqBrqJkz9 = xi0Var.DeqBrqJkz();
                                                                        int i100 = i58;
                                                                        short DeqBrqJkz10 = xi0Var.DeqBrqJkz();
                                                                        long vnhhF08tq3 = xi0Var.vnhhF08tq();
                                                                        long vnhhF08tq4 = xi0Var.vnhhF08tq();
                                                                        gvdxcga42 = gvdxcga43;
                                                                        order2.position(1);
                                                                        order2.putShort(DeqBrqJkz7);
                                                                        order2.putShort(DeqBrqJkz8);
                                                                        order2.putShort(DeqBrqJkz3);
                                                                        order2.putShort(DeqBrqJkz4);
                                                                        order2.putShort(DeqBrqJkz5);
                                                                        order2.putShort(DeqBrqJkz6);
                                                                        order2.putShort(DeqBrqJkz9);
                                                                        order2.putShort(DeqBrqJkz10);
                                                                        order2.putShort((short) (vnhhF08tq3 / 10000));
                                                                        order2.putShort((short) (vnhhF08tq4 / 10000));
                                                                        byteBuffer = order2;
                                                                        i57 = i24;
                                                                        i65 = i99;
                                                                        i58 = i100;
                                                                    } else {
                                                                        bwRocq = bwRocq2;
                                                                        i25 = DataModel_i51;
                                                                        gvdxcga42 = gvdxcga43;
                                                                        i26 = i65;
                                                                        i27 = i58;
                                                                        if (whjgU19 == 1681012275) {
                                                                            EffectDef_BglaSBzKQ.HyZdy(null, str6 == null);
                                                                            str6 = "video/3gpp";
                                                                            i57 = i24;
                                                                            i65 = i26;
                                                                            i58 = i27;
                                                                        } else {
                                                                            if (whjgU19 == 1702061171) {
                                                                                EffectDef_BglaSBzKQ.HyZdy(null, str6 == null);
                                                                                uJBfz2bD ADIKda = ADIKda(i66, xi0Var);
                                                                                String str17 = (String) ADIKda.QVd7WzeM;
                                                                                byte[] bArr4 = (byte[]) ADIKda.ETXmI;
                                                                                if (bArr4 != null) {
                                                                                    list = h41.VqSO4Lt(bArr4);
                                                                                }
                                                                                ujbfz2bd = ADIKda;
                                                                                str6 = str17;
                                                                            } else if (whjgU19 == 1651798644) {
                                                                                xi0Var.JDp16(i66 + 8);
                                                                                xi0Var.lfEweIeJ(4);
                                                                                wMevd = new WMevd(xi0Var.vnhhF08tq(), xi0Var.vnhhF08tq());
                                                                            } else if (whjgU19 == 1885434736) {
                                                                                xi0Var.JDp16(i66 + 8);
                                                                                f = xi0Var.pCMOplmOO() / xi0Var.pCMOplmOO();
                                                                                i57 = i24;
                                                                                i65 = i26;
                                                                                i58 = i27;
                                                                                z17 = true;
                                                                            } else if (whjgU19 == 1937126244) {
                                                                                int i101 = i66 + 8;
                                                                                while (true) {
                                                                                    if (i101 - i66 >= i22) {
                                                                                        bArr = null;
                                                                                        break;
                                                                                    }
                                                                                    xi0Var.JDp16(i101);
                                                                                    int whjgU23 = xi0Var.whjgU() + i101;
                                                                                    if (xi0Var.whjgU() == 1886547818) {
                                                                                        bArr = Arrays.copyOfRange(xi0Var.f6rOkeW, i101, whjgU23);
                                                                                        break;
                                                                                    }
                                                                                    i101 = whjgU23;
                                                                                }
                                                                            } else if (whjgU19 == 1936995172) {
                                                                                int BeCsUfuE7 = xi0Var.BeCsUfuE();
                                                                                xi0Var.lfEweIeJ(3);
                                                                                if (BeCsUfuE7 == 0) {
                                                                                    int BeCsUfuE8 = xi0Var.BeCsUfuE();
                                                                                    if (BeCsUfuE8 == 0) {
                                                                                        i57 = i24;
                                                                                        i65 = i26;
                                                                                        i58 = i27;
                                                                                        i60 = 0;
                                                                                    } else if (BeCsUfuE8 == 1) {
                                                                                        i57 = i24;
                                                                                        i65 = i26;
                                                                                        i58 = i27;
                                                                                        i60 = 1;
                                                                                    } else if (BeCsUfuE8 == 2) {
                                                                                        i57 = i24;
                                                                                        i65 = i26;
                                                                                        i58 = i27;
                                                                                        i60 = 2;
                                                                                    } else if (BeCsUfuE8 == 3) {
                                                                                        i60 = 3;
                                                                                        i57 = i24;
                                                                                        i65 = i26;
                                                                                        i58 = i27;
                                                                                    }
                                                                                }
                                                                            } else if (whjgU19 == 1634760259) {
                                                                                int i102 = i22 - 12;
                                                                                byte[] bArr5 = new byte[i102];
                                                                                xi0Var.JDp16(i66 + 12);
                                                                                xi0Var.j8bBm6Bc(bArr5, 0, i102);
                                                                                str13 = q50.whjgU(bArr5);
                                                                                list = h41.VqSO4Lt(bArr5);
                                                                                xi0 xi0Var7 = new xi0(bArr5);
                                                                                byte[] bArr6 = xi0Var7.f6rOkeW;
                                                                                tg0 tg0Var = new tg0(bArr6.length, bArr6);
                                                                                tg0Var.ul9uLJUM(xi0Var7.whjgU * 8);
                                                                                int i103 = 1;
                                                                                tg0Var.ETXmI(1);
                                                                                int i104 = 8;
                                                                                int pCMOplmOO = tg0Var.pCMOplmOO(8);
                                                                                int i105 = 0;
                                                                                int i106 = -1;
                                                                                int i107 = -1;
                                                                                int i108 = -1;
                                                                                int i109 = -1;
                                                                                int i110 = -1;
                                                                                while (i105 < pCMOplmOO) {
                                                                                    tg0Var.ETXmI(i103);
                                                                                    int pCMOplmOO2 = tg0Var.pCMOplmOO(i104);
                                                                                    int i111 = 0;
                                                                                    while (i111 < pCMOplmOO2) {
                                                                                        tg0Var.UgSSdblux(6);
                                                                                        boolean HFMOOd6dn2 = tg0Var.HFMOOd6dn();
                                                                                        tg0Var.l844Z();
                                                                                        tg0Var.ETXmI(11);
                                                                                        tg0Var.UgSSdblux(4);
                                                                                        i110 = tg0Var.pCMOplmOO(4) + 8;
                                                                                        tg0Var.ETXmI(1);
                                                                                        if (HFMOOd6dn2) {
                                                                                            int pCMOplmOO3 = tg0Var.pCMOplmOO(i104);
                                                                                            int pCMOplmOO4 = tg0Var.pCMOplmOO(i104);
                                                                                            tg0Var.ETXmI(1);
                                                                                            boolean HFMOOd6dn3 = tg0Var.HFMOOd6dn();
                                                                                            i106 = ak1.whjgU(pCMOplmOO3);
                                                                                            int i112 = true != HFMOOd6dn3 ? 2 : 1;
                                                                                            i108 = ak1.ezDzCv6(pCMOplmOO4);
                                                                                            i107 = i112;
                                                                                        }
                                                                                        i111++;
                                                                                        i109 = i110;
                                                                                        i104 = 8;
                                                                                    }
                                                                                    i105++;
                                                                                    i104 = 8;
                                                                                    i103 = 1;
                                                                                }
                                                                                ak1 ak1Var = new ak1(i106, i107, i108, null, i109, i110);
                                                                                int i113 = ak1Var.l844Z;
                                                                                i65 = ak1Var.UgSSdblux;
                                                                                i59 = ak1Var.f6rOkeW;
                                                                                i58 = ak1Var.whjgU;
                                                                                str6 = "video/apv";
                                                                                i56 = ak1Var.ezDzCv6;
                                                                                i57 = i113;
                                                                            } else if (whjgU19 == 1668246642) {
                                                                                if (i59 == -1) {
                                                                                    if (i56 == -1) {
                                                                                        int whjgU24 = xi0Var.whjgU();
                                                                                        if (whjgU24 == 1852009592 || whjgU24 == 1852009571) {
                                                                                            int jFnKp5 = xi0Var.jFnKp();
                                                                                            int jFnKp6 = xi0Var.jFnKp();
                                                                                            xi0Var.lfEweIeJ(2);
                                                                                            if (i22 == 19) {
                                                                                                if ((xi0Var.BeCsUfuE() & Token.CATCH) != 0) {
                                                                                                    i22 = 19;
                                                                                                    z7 = true;
                                                                                                    int whjgU25 = ak1.whjgU(jFnKp5);
                                                                                                    int i114 = true == z7 ? 2 : 1;
                                                                                                    i56 = ak1.ezDzCv6(jFnKp6);
                                                                                                    i59 = whjgU25;
                                                                                                    i58 = i114;
                                                                                                    i57 = i24;
                                                                                                    i65 = i26;
                                                                                                } else {
                                                                                                    i22 = 19;
                                                                                                }
                                                                                            }
                                                                                            z7 = false;
                                                                                            int whjgU252 = ak1.whjgU(jFnKp5);
                                                                                            if (true == z7) {
                                                                                            }
                                                                                            i56 = ak1.ezDzCv6(jFnKp6);
                                                                                            i59 = whjgU252;
                                                                                            i58 = i114;
                                                                                            i57 = i24;
                                                                                            i65 = i26;
                                                                                        } else {
                                                                                            EffectDef_ZbzY8.EdgpIq("Unsupported color type: ".concat(v4d9lUot.f6rOkeW(whjgU24)));
                                                                                            i56 = -1;
                                                                                            i59 = -1;
                                                                                            i57 = i24;
                                                                                            i65 = i26;
                                                                                            i58 = i27;
                                                                                        }
                                                                                    } else {
                                                                                        i59 = -1;
                                                                                    }
                                                                                }
                                                                            }
                                                                            i57 = i24;
                                                                            i65 = i26;
                                                                            i58 = i27;
                                                                        }
                                                                    }
                                                                }
                                                                i57 = i24;
                                                                i65 = i26;
                                                                i58 = i27;
                                                            }
                                                            i55 = i67 + i22;
                                                            str2 = str6;
                                                            i53 = i23;
                                                            bwRocq2 = bwRocq;
                                                            DataModel_i51 = i25;
                                                            str11 = str7;
                                                            gvdxcga43 = gvdxcga42;
                                                        }
                                                        i55 = i67 + i22;
                                                        str2 = str6;
                                                        i53 = i23;
                                                        bwRocq2 = bwRocq;
                                                        DataModel_i51 = i25;
                                                        str11 = str7;
                                                        gvdxcga43 = gvdxcga42;
                                                    }
                                                    i19 = i53;
                                                    String str18 = str2;
                                                    int i115 = i57;
                                                    UI_gvdXcGa4 gvdxcga44 = gvdxcga43;
                                                    int i116 = i65;
                                                    int i117 = i58;
                                                    c = 2;
                                                    if (f91Var != null) {
                                                        str3 = f91Var.AAWjF6fH;
                                                        str4 = "video/dolby-vision";
                                                    } else {
                                                        str3 = str13;
                                                        str4 = str18;
                                                    }
                                                    if (str4 == null) {
                                                        str5 = str12;
                                                        z5 = z16;
                                                        DataModel_i21 = i50;
                                                        i20 = i49;
                                                        gvdxcga4 = gvdxcga44;
                                                    } else {
                                                        f32 f32Var = new f32();
                                                        i20 = i49;
                                                        f32Var.ezDzCv6(i20);
                                                        f32Var.l844Z(str4);
                                                        f32Var.AAWjF6fH = str3;
                                                        f32Var.O6GpiiET = jFnKp3;
                                                        f32Var.v1apS = jFnKp4;
                                                        f32Var.LjzdkTaiR = i64;
                                                        f32Var.kYyJL6z = i63;
                                                        f32Var.wG8XtF = f;
                                                        DataModel_i21 = i50;
                                                        f32Var.nccOKIk2y = DataModel_i21;
                                                        z5 = z16;
                                                        f32Var.efpUr = z5;
                                                        f32Var.YjE2wtb2 = bArr;
                                                        f32Var.wDcZsq = i60;
                                                        f32Var.VqSO4Lt = list;
                                                        f32Var.K9OlLG = i62;
                                                        f32Var.rDKpR1 = i61;
                                                        f32Var.qLct9R1Ik = g02Var4;
                                                        str5 = str12;
                                                        f32Var.ul9uLJUM = str5;
                                                        f32Var.JDp16 = new ak1(i59, i117, i56, byteBuffer != null ? byteBuffer.array() : null, i115, i116);
                                                        WMevd wMevd2 = wMevd;
                                                        if (wMevd2 != null) {
                                                            f32Var.pCMOplmOO = EffectDef_QiFiuoIc.yzolvGg(wMevd2.f6rOkeW);
                                                            f32Var.ADIKda = EffectDef_QiFiuoIc.yzolvGg(wMevd2.whjgU);
                                                        } else {
                                                            uJBfz2bD ujbfz2bd2 = ujbfz2bd;
                                                            if (ujbfz2bd2 != null) {
                                                                f32Var.pCMOplmOO = EffectDef_QiFiuoIc.yzolvGg(ujbfz2bd2.ADIKda);
                                                                f32Var.ADIKda = EffectDef_QiFiuoIc.yzolvGg(ujbfz2bd2.AAWjF6fH);
                                                            }
                                                        }
                                                        i42 whjgU26 = f32Var.whjgU();
                                                        gvdxcga4 = gvdxcga44;
                                                        gvdxcga4.l844Z = whjgU26;
                                                    }
                                                } else {
                                                    if (whjgU17 == 1836069985 || whjgU17 == 1701733217 || whjgU17 == 1633889587 || whjgU17 == 1700998451 || whjgU17 == 1633889588 || whjgU17 == 1835823201 || whjgU17 == 1685353315 || whjgU17 == 1685353317 || whjgU17 == 1685353320 || whjgU17 == 1685353324 || whjgU17 == 1685353336 || whjgU17 == 1935764850 || whjgU17 == 1935767394 || whjgU17 == 1819304813 || whjgU17 == 1936684916 || whjgU17 == 1953984371 || whjgU17 == 778924082 || whjgU17 == 778924083 || whjgU17 == 1835557169 || whjgU17 == 1835560241 || whjgU17 == 1634492771 || whjgU17 == 1634492791 || whjgU17 == 1970037111 || whjgU17 == 1332770163 || whjgU17 == 1716281667 || whjgU17 == 1767992678 || whjgU17 == 1768973165) {
                                                        i32 = whjgU9;
                                                        j7 = j6;
                                                        s = DeqBrqJkz2;
                                                        i15 = i35;
                                                        i16 = i42;
                                                        i17 = i43;
                                                        i33 = i45;
                                                        j8 = j12;
                                                        i34 = whjgU16;
                                                    } else if (whjgU17 == 1718641517) {
                                                        i32 = whjgU9;
                                                        j7 = j6;
                                                        s = DeqBrqJkz2;
                                                        i15 = i35;
                                                        i16 = i42;
                                                        i17 = i43;
                                                        i33 = i45;
                                                        j8 = j12;
                                                        i34 = whjgU16;
                                                    } else {
                                                        if (whjgU17 == 1414810956 || whjgU17 == 1954034535 || whjgU17 == 2004251764 || whjgU17 == 1937010800 || whjgU17 == 1664495672 || whjgU17 == 1836070003 || whjgU17 == 1952807028) {
                                                            xi0Var6.JDp16(i14 + 16);
                                                            if (whjgU17 == 1414810956) {
                                                                xi0Var2 = xi0Var6;
                                                                str10 = "application/ttml+xml";
                                                            } else if (whjgU17 == 1954034535) {
                                                                int i118 = whjgU16 - 16;
                                                                byte[] bArr7 = new byte[i118];
                                                                xi0Var6.j8bBm6Bc(bArr7, 0, i118);
                                                                str10 = "application/x-quicktime-tx3g";
                                                                xi0Var2 = xi0Var6;
                                                                l51Var = h41.VqSO4Lt(bArr7);
                                                                j9 = j6;
                                                                j10 = Long.MAX_VALUE;
                                                                c3 = 255;
                                                                z12 = true;
                                                                if (str10 != null) {
                                                                    f32 f32Var2 = new f32();
                                                                    f32Var2.ezDzCv6(whjgU9);
                                                                    f32Var2.l844Z(str10);
                                                                    f32Var2.ul9uLJUM = str;
                                                                    f32Var2.rj2oTU = j10;
                                                                    f32Var2.VqSO4Lt = l51Var;
                                                                    gvdxcga43.l844Z = new i42(f32Var2);
                                                                }
                                                                s2 = DeqBrqJkz;
                                                                gvdxcga4 = gvdxcga43;
                                                                z5 = z15;
                                                                s = DeqBrqJkz2;
                                                                i15 = i35;
                                                                tu0Var3 = tu0Var5;
                                                                c = c4;
                                                                i16 = i42;
                                                                i17 = i43;
                                                                DataModel_i21 = i45;
                                                                j8 = j12;
                                                                i19 = whjgU16;
                                                                j7 = j9;
                                                                str5 = str;
                                                                i18 = i46;
                                                                xi0Var = xi0Var2;
                                                                i20 = whjgU9;
                                                            } else {
                                                                if (whjgU17 == 2004251764) {
                                                                    str10 = "application/x-mp4-vtt";
                                                                } else if (whjgU17 == 1937010800) {
                                                                    xi0Var2 = xi0Var6;
                                                                    str10 = "application/ttml+xml";
                                                                    j9 = j6;
                                                                    j10 = 0;
                                                                    l51Var = null;
                                                                    c3 = 255;
                                                                    z12 = true;
                                                                    if (str10 != null) {
                                                                    }
                                                                    s2 = DeqBrqJkz;
                                                                    gvdxcga4 = gvdxcga43;
                                                                    z5 = z15;
                                                                    s = DeqBrqJkz2;
                                                                    i15 = i35;
                                                                    tu0Var3 = tu0Var5;
                                                                    c = c4;
                                                                    i16 = i42;
                                                                    i17 = i43;
                                                                    DataModel_i21 = i45;
                                                                    j8 = j12;
                                                                    i19 = whjgU16;
                                                                    j7 = j9;
                                                                    str5 = str;
                                                                    i18 = i46;
                                                                    xi0Var = xi0Var2;
                                                                    i20 = whjgU9;
                                                                } else if (whjgU17 == 1664495672) {
                                                                    gvdxcga43.ezDzCv6 = 1;
                                                                    str10 = "application/x-mp4-cea-608";
                                                                } else {
                                                                    if (whjgU17 == 1836070003) {
                                                                        int i119 = xi0Var6.whjgU;
                                                                        xi0Var6.lfEweIeJ(4);
                                                                        if (xi0Var6.whjgU() == 1702061171) {
                                                                            byte[] bArr8 = (byte[]) ADIKda(i119, xi0Var6).ETXmI;
                                                                            if (bArr8 != null && bArr8.length == 64) {
                                                                                PoseTrack_ATPsxy9L.QsFrG(bArr8.length == 64);
                                                                                ArrayList arrayList5 = new ArrayList(16);
                                                                                int i120 = 0;
                                                                                while (i120 < bArr8.length - 3) {
                                                                                    xi0 xi0Var8 = xi0Var6;
                                                                                    byte[] bArr9 = bArr8;
                                                                                    int i121 = (bArr8[i120] << 24) | ((bArr8[i120 + 1] & 255) << 16) | ((bArr9[i120 + 2] & 255) << 8) | (bArr9[i120 + 3] & 255);
                                                                                    String str19 = to0.f6rOkeW;
                                                                                    int i122 = ((i121 >> 8) & 255) - 128;
                                                                                    int i123 = (i121 >> 16) & 255;
                                                                                    int i124 = (i121 & 255) - 128;
                                                                                    arrayList5.add(String.format("%06x", Integer.valueOf(Math.max(0, Math.min(((i124 * 17790) / 10000) + i123, 255)) | (Math.max(0, Math.min(((i122 * 14075) / 10000) + i123, 255)) << 16) | (Math.max(0, Math.min((i123 - ((i124 * 3455) / 10000)) - ((i122 * 7169) / 10000), 255)) << 8))));
                                                                                    i120 += 4;
                                                                                    xi0Var6 = xi0Var8;
                                                                                    bArr8 = bArr9;
                                                                                    j6 = j6;
                                                                                }
                                                                                xi0Var2 = xi0Var6;
                                                                                j9 = j6;
                                                                                c3 = 255;
                                                                                Iterator it = arrayList5.iterator();
                                                                                StringBuilder sb = new StringBuilder();
                                                                                EffectDef_lpDEzQ097.QsFrG(sb, it, ", ");
                                                                                String sb2 = sb.toString();
                                                                                z12 = true;
                                                                                StringBuilder sb3 = new StringBuilder(cJndfciT.efpUr(cJndfciT.efpUr(String.valueOf((int) DeqBrqJkz).length() + 7, 10, String.valueOf((int) DeqBrqJkz2)), 1, sb2));
                                                                                sb3.append("size: ");
                                                                                sb3.append((int) DeqBrqJkz);
                                                                                sb3.append("x");
                                                                                sb3.append((int) DeqBrqJkz2);
                                                                                String LyrUgTu2 = lwH0w.LyrUgTu("\npalette: ", sb2, "\n", sb3);
                                                                                String str20 = to0.f6rOkeW;
                                                                                l51Var = h41.VqSO4Lt(LyrUgTu2.getBytes(StandardCharsets.UTF_8));
                                                                                str9 = "application/vobsub";
                                                                            }
                                                                        } else {
                                                                            xi0Var2 = xi0Var6;
                                                                            j9 = j6;
                                                                            c3 = 255;
                                                                            z12 = true;
                                                                            l51Var = null;
                                                                            str9 = null;
                                                                        }
                                                                        str10 = str9;
                                                                        j10 = Long.MAX_VALUE;
                                                                    } else {
                                                                        xi0Var2 = xi0Var6;
                                                                        j9 = j6;
                                                                        c3 = 255;
                                                                        z12 = true;
                                                                        j10 = Long.MAX_VALUE;
                                                                        l51Var = null;
                                                                    }
                                                                    if (str10 != null) {
                                                                    }
                                                                    s2 = DeqBrqJkz;
                                                                    gvdxcga4 = gvdxcga43;
                                                                    z5 = z15;
                                                                    s = DeqBrqJkz2;
                                                                    i15 = i35;
                                                                    tu0Var3 = tu0Var5;
                                                                    c = c4;
                                                                    i16 = i42;
                                                                    i17 = i43;
                                                                    DataModel_i21 = i45;
                                                                    j8 = j12;
                                                                    i19 = whjgU16;
                                                                    j7 = j9;
                                                                    str5 = str;
                                                                    i18 = i46;
                                                                    xi0Var = xi0Var2;
                                                                    i20 = whjgU9;
                                                                }
                                                                xi0Var2 = xi0Var6;
                                                            }
                                                            j9 = j6;
                                                            j10 = Long.MAX_VALUE;
                                                            l51Var = null;
                                                            c3 = 255;
                                                            z12 = true;
                                                            if (str10 != null) {
                                                            }
                                                            s2 = DeqBrqJkz;
                                                            gvdxcga4 = gvdxcga43;
                                                            z5 = z15;
                                                            s = DeqBrqJkz2;
                                                            i15 = i35;
                                                            tu0Var3 = tu0Var5;
                                                            c = c4;
                                                            i16 = i42;
                                                            i17 = i43;
                                                            DataModel_i21 = i45;
                                                            j8 = j12;
                                                            i19 = whjgU16;
                                                            j7 = j9;
                                                            str5 = str;
                                                            i18 = i46;
                                                            xi0Var = xi0Var2;
                                                            i20 = whjgU9;
                                                        } else if (whjgU17 == 1835365492 || whjgU17 == 1769222965) {
                                                            xi0Var6.JDp16(i14 + 16);
                                                            if (whjgU17 == 1835365492) {
                                                                xi0Var6.yzolvGg();
                                                                String yzolvGg = xi0Var6.yzolvGg();
                                                                if (yzolvGg != null) {
                                                                    f32 f32Var3 = new f32();
                                                                    f32Var3.ezDzCv6(whjgU9);
                                                                    f32Var3.l844Z(yzolvGg);
                                                                    gvdxcga43.l844Z = new i42(f32Var3);
                                                                }
                                                            } else if (whjgU17 == 1769222965) {
                                                                int BeCsUfuE9 = xi0Var6.BeCsUfuE();
                                                                byte[] bArr10 = new byte[BeCsUfuE9];
                                                                xi0Var6.j8bBm6Bc(bArr10, i37, BeCsUfuE9);
                                                                f32 f32Var4 = new f32();
                                                                f32Var4.ezDzCv6(whjgU9);
                                                                f32Var4.l844Z("application/x-itut-t35");
                                                                f32Var4.VqSO4Lt = h41.VqSO4Lt(bArr10);
                                                                gvdxcga43.l844Z = new i42(f32Var4);
                                                            }
                                                        } else {
                                                            if (whjgU17 == 1667329389) {
                                                                f32 f32Var5 = new f32();
                                                                f32Var5.ezDzCv6(whjgU9);
                                                                f32Var5.l844Z("application/x-camera-motion");
                                                                gvdxcga43.l844Z = new i42(f32Var5);
                                                            }
                                                            s2 = DeqBrqJkz;
                                                            j7 = j6;
                                                            gvdxcga4 = gvdxcga43;
                                                            z5 = z15;
                                                            s = DeqBrqJkz2;
                                                            i15 = i35;
                                                            tu0Var3 = tu0Var5;
                                                            c = c4;
                                                            i16 = i42;
                                                            i17 = i43;
                                                            DataModel_i21 = i45;
                                                            j8 = j12;
                                                            i19 = whjgU16;
                                                            str5 = str;
                                                            xi0Var = xi0Var6;
                                                            i18 = i46;
                                                            i20 = whjgU9;
                                                        }
                                                        s2 = DeqBrqJkz;
                                                        j7 = j6;
                                                        gvdxcga4 = gvdxcga43;
                                                        z5 = z15;
                                                        s = DeqBrqJkz2;
                                                        i15 = i35;
                                                        tu0Var3 = tu0Var5;
                                                        c = c4;
                                                        i16 = i42;
                                                        i17 = i43;
                                                        DataModel_i21 = i45;
                                                        j8 = j12;
                                                        i19 = whjgU16;
                                                        str5 = str;
                                                        xi0Var = xi0Var6;
                                                        i18 = i46;
                                                        i20 = whjgU9;
                                                    }
                                                    String str21 = str;
                                                    xi0Var = xi0Var6;
                                                    int i125 = i14;
                                                    pCMOplmOO(xi0Var, whjgU17, i125, i34, i32, str21, z2, g02Var, gvdxcga43, i46);
                                                    s2 = DeqBrqJkz;
                                                    i14 = i125;
                                                    i19 = i34;
                                                    gvdxcga4 = gvdxcga43;
                                                    i18 = i46;
                                                    z5 = z15;
                                                    tu0Var3 = tu0Var5;
                                                    DataModel_i21 = i33;
                                                    c = 2;
                                                    i20 = i32;
                                                    str5 = str21;
                                                }
                                                xi0Var.JDp16(i14 + i19);
                                                int i126 = i20;
                                                i46 = i18 + 1;
                                                whjgU9 = i126;
                                                i45 = DataModel_i21;
                                                xi0Var6 = xi0Var;
                                                c4 = c;
                                                gvdxcga43 = gvdxcga4;
                                                str = str5;
                                                i35 = i15;
                                                DeqBrqJkz2 = s;
                                                DeqBrqJkz = s2;
                                                tu0Var5 = tu0Var3;
                                                whjgU15 = i48;
                                                i42 = i16;
                                                i43 = i17;
                                                j6 = j7;
                                                i37 = 0;
                                                z15 = z5;
                                                LjzdkTaiR = j8;
                                            } else {
                                                long j13 = LjzdkTaiR;
                                                int i127 = whjgU9;
                                                long j14 = j6;
                                                UI_gvdXcGa4 gvdxcga45 = gvdxcga43;
                                                i12 = i35;
                                                int i128 = i42;
                                                int i129 = i43;
                                                tu0Var2 = tu0Var5;
                                                tu0 ezDzCv65 = tu0Var2.ezDzCv6(1953654118);
                                                if (ezDzCv65 != null && (whjgU3 = ezDzCv65.whjgU(1667785072)) != null) {
                                                    xi0 xi0Var9 = whjgU3.ezDzCv6;
                                                    xi0Var9.JDp16(8);
                                                    if (xi0Var9.wG8XtF() >= 4) {
                                                        i13 = xi0Var9.whjgU();
                                                        if (!Ads_z || (ezDzCv6 = tu0Var2.ezDzCv6(1701082227)) == null || (HFMOOd6dn = HFMOOd6dn(ezDzCv6)) == null) {
                                                            n61Var = null;
                                                            n61Var2 = null;
                                                        } else {
                                                            n61Var2 = (DataModel_n61) HFMOOd6dn.first;
                                                            n61Var = (DataModel_n61) HFMOOd6dn.second;
                                                        }
                                                        i42Var = (i42) gvdxcga45.l844Z;
                                                        if (i42Var != null) {
                                                            h21Var2 = h21Var;
                                                            vlUIBYft = null;
                                                        } else {
                                                            if (i129 != 0) {
                                                                ru0 ru0Var = new ru0(i129);
                                                                f32 f6rOkeW5 = i42Var.f6rOkeW();
                                                                KQeVqO kQeVqO = i42Var.ETXmI;
                                                                f6rOkeW5.QVd7WzeM = kQeVqO != null ? kQeVqO.ezDzCv6(ru0Var) : new KQeVqO(ru0Var);
                                                                i42Var = f6rOkeW5.whjgU();
                                                            }
                                                            boolean z18 = !Objects.equals(i42Var.wZgCypW, "text/x-unknown");
                                                            V616zeBKH v616zeBKH = new V616zeBKH();
                                                            v616zeBKH.whjgU = -1;
                                                            v616zeBKH.ezDzCv6 = -1L;
                                                            v616zeBKH.ul9uLJUM = -1L;
                                                            v616zeBKH.l844Z = -9223372036854775807L;
                                                            v616zeBKH.UgSSdblux = -9223372036854775807L;
                                                            v616zeBKH.pCMOplmOO = 0;
                                                            v616zeBKH.yzolvGg = true;
                                                            v616zeBKH.LyrUgTu = -1;
                                                            v616zeBKH.f6rOkeW = i127;
                                                            v616zeBKH.whjgU = i128;
                                                            v616zeBKH.ezDzCv6 = j5;
                                                            v616zeBKH.ul9uLJUM = j4;
                                                            v616zeBKH.l844Z = j13;
                                                            v616zeBKH.UgSSdblux = j14;
                                                            v616zeBKH.HFMOOd6dn = i42Var;
                                                            v616zeBKH.pCMOplmOO = gvdxcga45.ezDzCv6;
                                                            v616zeBKH.ADIKda = (TqOssQTz[]) ((TqOssQTz[]) gvdxcga45.ul9uLJUM).clone();
                                                            v616zeBKH.AAWjF6fH = gvdxcga45.whjgU;
                                                            v616zeBKH.QVd7WzeM = n61Var2;
                                                            v616zeBKH.ETXmI = n61Var;
                                                            v616zeBKH.yzolvGg = z18;
                                                            v616zeBKH.LyrUgTu = i13;
                                                            v616zeBKH.HFMOOd6dn.getClass();
                                                            vlUIBYft = new VlUIBYft(v616zeBKH);
                                                            h21Var2 = h21Var;
                                                        }
                                                    }
                                                }
                                                i13 = -1;
                                                if (Ads_z) {
                                                }
                                                n61Var = null;
                                                n61Var2 = null;
                                                i42Var = (i42) gvdxcga45.l844Z;
                                                if (i42Var != null) {
                                                }
                                            }
                                        }
                                        vlUIBYft2 = (VlUIBYft) h21Var2.apply(vlUIBYft);
                                        if (vlUIBYft2 == null) {
                                            tu0 ezDzCv66 = tu0Var2.ezDzCv6(1835297121);
                                            ezDzCv66.getClass();
                                            tu0 ezDzCv67 = ezDzCv66.ezDzCv6(1835626086);
                                            ezDzCv67.getClass();
                                            tu0 ezDzCv68 = ezDzCv67.ezDzCv6(1937007212);
                                            ezDzCv68.getClass();
                                            V23Y3T UgSSdblux = UgSSdblux(vlUIBYft2, ezDzCv68, xeDxT);
                                            arrayList2 = arrayList;
                                            arrayList2.add(UgSSdblux);
                                        } else {
                                            arrayList2 = arrayList;
                                        }
                                    }
                                } else {
                                    whjgU10 = 0;
                                    whjgU11 = Parser.ARGC_LIMIT;
                                }
                            }
                            z13 = true;
                            if (z13 == z14) {
                            }
                        }
                        whjgU10 = 0;
                    }
                    if (whjgU10 == 0) {
                        if (whjgU11 == -65536) {
                            if (whjgU12 == 65536) {
                                z3 = whjgU13 != 0;
                            } else if (whjgU12 == -65536) {
                                z3 = whjgU13 != 0;
                                whjgU12 = -65536;
                            } else {
                                whjgU11 = -65536;
                            }
                            i2 = whjgU12;
                            if (true != z3) {
                                int i130 = whjgU11;
                                i6 = 270;
                                i5 = i130;
                                i4 = whjgU10;
                                i7 = 16;
                                xi0Var4.lfEweIeJ(i7);
                                short DeqBrqJkz11 = xi0Var4.DeqBrqJkz();
                                int i422 = i36;
                                xi0Var4.lfEweIeJ(2);
                                short DeqBrqJkz22 = xi0Var4.DeqBrqJkz();
                                int i432 = jFnKp;
                                if ((((long) whjgU13) * ((long) i4)) - (((long) i5) * ((long) whjgU12)) >= 0) {
                                }
                                if (j != -9223372036854775807L) {
                                }
                                long j112 = ezDzCv6(whjgU4.ezDzCv6).ezDzCv6;
                                if (j3 != -9223372036854775807L) {
                                }
                                tu0 ezDzCv632 = ezDzCv62.ezDzCv6(1835626086);
                                ezDzCv632.getClass();
                                tu0 ezDzCv642 = ezDzCv632.ezDzCv6(1937007212);
                                ezDzCv642.getClass();
                                cv0 whjgU142 = ezDzCv62.whjgU(1835296868);
                                whjgU142.getClass();
                                xi0 xi0Var52 = whjgU142.ezDzCv6;
                                xi0Var52.JDp16(8);
                                whjgU = (xi0Var52.whjgU() >> 24) & 255;
                                xi0Var52.lfEweIeJ(whjgU != 0 ? 8 : 16);
                                long vnhhF08tq5 = xi0Var52.vnhhF08tq();
                                int i442 = xi0Var52.whjgU;
                                Ads_i8 = 0;
                                while (true) {
                                    if (whjgU != 0) {
                                    }
                                    if (Ads_i8 < UI_i9) {
                                    }
                                    Ads_i8++;
                                }
                                int jFnKp22 = xi0Var52.jFnKp();
                                char c42 = 2;
                                char[] cArr2 = {(char) (((jFnKp22 >> 10) & 31) + 96), (char) (((jFnKp22 >> 5) & 31) + 96), (char) ((jFnKp22 & 31) + 96)};
                                i11 = 0;
                                while (i11 < i10) {
                                }
                                str = new String(cArr2);
                                whjgU2 = ezDzCv642.whjgU(1937011556);
                                if (whjgU2 != null) {
                                }
                            } else {
                                i3 = 0;
                                whjgU10 = 0;
                                i41 = -65536;
                                whjgU11 = -65536;
                                i = -65536;
                            }
                        }
                        i = whjgU11;
                        i2 = whjgU12;
                        i3 = 0;
                        whjgU10 = 0;
                    } else {
                        i = whjgU11;
                        i2 = whjgU12;
                        i3 = whjgU10;
                    }
                    if (i3 != i41) {
                        i4 = Parser.ARGC_LIMIT;
                        if (i3 != 65536) {
                            i5 = whjgU11;
                            i6 = 0;
                            i4 = whjgU10;
                            i7 = 16;
                            xi0Var4.lfEweIeJ(i7);
                            short DeqBrqJkz112 = xi0Var4.DeqBrqJkz();
                            int i4222 = i36;
                            xi0Var4.lfEweIeJ(2);
                            short DeqBrqJkz222 = xi0Var4.DeqBrqJkz();
                            int i4322 = jFnKp;
                            if ((((long) whjgU13) * ((long) i4)) - (((long) i5) * ((long) whjgU12)) >= 0) {
                            }
                            if (j != -9223372036854775807L) {
                            }
                            long j1122 = ezDzCv6(whjgU4.ezDzCv6).ezDzCv6;
                            if (j3 != -9223372036854775807L) {
                            }
                            tu0 ezDzCv6322 = ezDzCv62.ezDzCv6(1835626086);
                            ezDzCv6322.getClass();
                            tu0 ezDzCv6422 = ezDzCv6322.ezDzCv6(1937007212);
                            ezDzCv6422.getClass();
                            cv0 whjgU1422 = ezDzCv62.whjgU(1835296868);
                            whjgU1422.getClass();
                            xi0 xi0Var522 = whjgU1422.ezDzCv6;
                            xi0Var522.JDp16(8);
                            whjgU = (xi0Var522.whjgU() >> 24) & 255;
                            xi0Var522.lfEweIeJ(whjgU != 0 ? 8 : 16);
                            long vnhhF08tq52 = xi0Var522.vnhhF08tq();
                            int i4422 = xi0Var522.whjgU;
                            Ads_i8 = 0;
                            while (true) {
                                if (whjgU != 0) {
                                }
                                if (Ads_i8 < UI_i9) {
                                }
                                Ads_i8++;
                            }
                            int jFnKp222 = xi0Var522.jFnKp();
                            char c422 = 2;
                            char[] cArr22 = {(char) (((jFnKp222 >> 10) & 31) + 96), (char) (((jFnKp222 >> 5) & 31) + 96), (char) ((jFnKp222 & 31) + 96)};
                            i11 = 0;
                            while (i11 < i10) {
                            }
                            str = new String(cArr22);
                            whjgU2 = ezDzCv6422.whjgU(1937011556);
                            if (whjgU2 != null) {
                            }
                        }
                    } else {
                        i4 = i3;
                    }
                    if (i == 0 && i2 == 0 && whjgU13 == -65536) {
                        whjgU13 = -65536;
                        i5 = whjgU11;
                        i6 = 180;
                    } else {
                        i5 = whjgU11;
                        i6 = 0;
                    }
                    i7 = 16;
                    xi0Var4.lfEweIeJ(i7);
                    short DeqBrqJkz1122 = xi0Var4.DeqBrqJkz();
                    int i42222 = i36;
                    xi0Var4.lfEweIeJ(2);
                    short DeqBrqJkz2222 = xi0Var4.DeqBrqJkz();
                    int i43222 = jFnKp;
                    if ((((long) whjgU13) * ((long) i4)) - (((long) i5) * ((long) whjgU12)) >= 0) {
                    }
                    if (j != -9223372036854775807L) {
                    }
                    long j11222 = ezDzCv6(whjgU4.ezDzCv6).ezDzCv6;
                    if (j3 != -9223372036854775807L) {
                    }
                    tu0 ezDzCv63222 = ezDzCv62.ezDzCv6(1835626086);
                    ezDzCv63222.getClass();
                    tu0 ezDzCv64222 = ezDzCv63222.ezDzCv6(1937007212);
                    ezDzCv64222.getClass();
                    cv0 whjgU14222 = ezDzCv62.whjgU(1835296868);
                    whjgU14222.getClass();
                    xi0 xi0Var5222 = whjgU14222.ezDzCv6;
                    xi0Var5222.JDp16(8);
                    whjgU = (xi0Var5222.whjgU() >> 24) & 255;
                    xi0Var5222.lfEweIeJ(whjgU != 0 ? 8 : 16);
                    long vnhhF08tq522 = xi0Var5222.vnhhF08tq();
                    int i44222 = xi0Var5222.whjgU;
                    Ads_i8 = 0;
                    while (true) {
                        if (whjgU != 0) {
                        }
                        if (Ads_i8 < UI_i9) {
                        }
                        Ads_i8++;
                    }
                    int jFnKp2222 = xi0Var5222.jFnKp();
                    char c4222 = 2;
                    char[] cArr222 = {(char) (((jFnKp2222 >> 10) & 31) + 96), (char) (((jFnKp2222 >> 5) & 31) + 96), (char) ((jFnKp2222 & 31) + 96)};
                    i11 = 0;
                    while (i11 < i10) {
                    }
                    str = new String(cArr222);
                    whjgU2 = ezDzCv64222.whjgU(1937011556);
                    if (whjgU2 != null) {
                    }
                }
                i12 = i35;
                tu0Var2 = tu0Var5;
                vlUIBYft = null;
                vlUIBYft2 = (VlUIBYft) h21Var2.apply(vlUIBYft);
                if (vlUIBYft2 == null) {
                }
            }
            i35 = i12 + 1;
            tu0Var4 = tu0Var;
            arrayList3 = arrayList2;
        }
    }

    public static void l844Z(xi0 xi0Var) {
        int i = xi0Var.whjgU;
        xi0Var.lfEweIeJ(4);
        if (xi0Var.whjgU() != 1751411826) {
            i += 4;
        }
        xi0Var.JDp16(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:330:0x062c, code lost:
    
        if (r9 == 2) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x0168, code lost:
    
        if (r14 == (-1)) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:204:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0745  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0795  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0890 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x07fc  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void pCMOplmOO(xi0 xi0Var, int i, int i2, int i3, int i4, String str, boolean Ads_z, g02 g02Var, UI_gvdXcGa4 gvdxcga4, int i5) {
        int i6;
        int i7;
        int jFnKp;
        int whjgU;
        int Ads_i8;
        int UI_i9;
        String str2;
        String str3;
        int i10;
        String str4;
        String str5;
        int i11;
        int i12;
        List list;
        int i13;
        xi0 xi0Var2;
        int i14;
        int i15;
        String str6;
        String str7;
        uJBfz2bD ujbfz2bd;
        int i16;
        List VqSO4Lt;
        int i17;
        int i18;
        String str8;
        int i19;
        int i20;
        int DataModel_i21;
        int i22;
        int pCMOplmOO;
        int i23;
        boolean z2;
        boolean z3;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        byte[] bArr;
        String str9;
        xi0 xi0Var3 = xi0Var;
        int i30 = i;
        int i31 = i3;
        g02 g02Var2 = g02Var;
        int[] iArr = EffectDef_P7QN3tBz.K9OlLG;
        int[] iArr2 = EffectDef_P7QN3tBz.LyrUgTu;
        xi0Var3.JDp16(i2 + 16);
        if (Ads_z) {
            i6 = xi0Var3.jFnKp();
            xi0Var3.lfEweIeJ(6);
        } else {
            xi0Var3.lfEweIeJ(8);
            i6 = 0;
        }
        if (i6 == 0 || i6 == 1) {
            i7 = 2;
            jFnKp = xi0Var3.jFnKp();
            xi0Var3.lfEweIeJ(6);
            int UgSSdblux = xi0Var3.UgSSdblux();
            xi0Var3.JDp16(xi0Var3.whjgU - 4);
            whjgU = xi0Var3.whjgU();
            if (i6 == 1) {
                xi0Var3.lfEweIeJ(16);
            }
            Ads_i8 = UgSSdblux;
            UI_i9 = -1;
        } else {
            if (i6 != 2) {
                return;
            }
            xi0Var3.lfEweIeJ(16);
            int round = (int) Math.round(Double.longBitsToDouble(xi0Var3.ul9uLJUM()));
            int pCMOplmOO2 = xi0Var3.pCMOplmOO();
            xi0Var3.lfEweIeJ(4);
            i7 = 2;
            int pCMOplmOO3 = xi0Var3.pCMOplmOO();
            int pCMOplmOO4 = xi0Var3.pCMOplmOO();
            int i32 = pCMOplmOO4 & 1;
            int i33 = pCMOplmOO4 & 2;
            UI_i9 = i32 != 0 ? to0.ezDzCv6(pCMOplmOO3, i33 != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN) : to0.whjgU(pCMOplmOO3, i33 != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            if (UI_i9 == 0) {
                UI_i9 = -1;
            }
            xi0Var3.lfEweIeJ(8);
            Ads_i8 = round;
            jFnKp = pCMOplmOO2;
            whjgU = 0;
        }
        if (i30 == 1767992678) {
            Ads_i8 = -1;
            jFnKp = -1;
        } else {
            if (i30 == 1935764850) {
                Ads_i8 = 8000;
            } else if (i30 == 1935767394) {
                Ads_i8 = 16000;
                i30 = 1935767394;
            }
            jFnKp = 1;
        }
        int i34 = xi0Var3.whjgU;
        int i35 = 1701733217;
        if (i30 == 1701733217) {
            Pair AAWjF6fH = AAWjF6fH(xi0Var3, i2, i31);
            if (AAWjF6fH != null) {
                i35 = ((Integer) AAWjF6fH.first).intValue();
                g02Var2 = g02Var2 == null ? null : g02Var2.f6rOkeW(((TqOssQTz) AAWjF6fH.second).whjgU);
                ((TqOssQTz[]) gvdxcga4.ul9uLJUM)[i5] = (TqOssQTz) AAWjF6fH.second;
            }
            i30 = i35;
            xi0Var3.JDp16(i34);
        }
        String str10 = "audio/mhm1";
        String str11 = "audio/ac3";
        if (i30 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i30 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i30 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i30 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i30 == 1685353320 || i30 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (i30 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i30 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=Ads_p2";
        } else if (i30 == 1935764850) {
            str2 = "audio/3gpp";
        } else if (i30 == 1935767394) {
            str2 = "audio/amr-wb";
        } else {
            if (i30 != 1936684916) {
                if (i30 == 1953984371) {
                    UI_i9 = 268435456;
                } else if (i30 != 1819304813) {
                    if (i30 == 778924082 || i30 == 778924083) {
                        str2 = "audio/mpeg";
                    } else if (i30 == 1835557169) {
                        str2 = "audio/mha1";
                    } else if (i30 == 1835560241) {
                        str2 = "audio/mhm1";
                    } else if (i30 == 1634492771) {
                        str2 = "audio/alac";
                    } else if (i30 == 1634492791) {
                        str2 = "audio/g711-alaw";
                    } else if (i30 == 1970037111) {
                        str2 = "audio/g711-mlaw";
                    } else if (i30 == 1332770163) {
                        str2 = "audio/opus";
                    } else if (i30 == 1716281667) {
                        str2 = "audio/flac";
                    } else if (i30 == 1835823201) {
                        str2 = "audio/true-hd";
                    } else if (i30 == 1767992678) {
                        str2 = "audio/iamf";
                        i30 = 1767992678;
                    } else {
                        str2 = null;
                    }
                }
                str2 = "audio/raw";
            }
            UI_i9 = i7;
            str2 = "audio/raw";
        }
        int i36 = Ads_i8;
        int i37 = UI_i9;
        List list2 = null;
        String str12 = null;
        uJBfz2bD ujbfz2bd2 = null;
        WMevd wMevd = null;
        while (i34 - i2 < i31) {
            xi0Var3.JDp16(i34);
            int whjgU2 = xi0Var3.whjgU();
            int i38 = jFnKp;
            EffectDef_BglaSBzKQ.HyZdy("childAtomSize must be positive", whjgU2 > 0);
            int whjgU3 = xi0Var3.whjgU();
            if (whjgU3 == 1835557187) {
                xi0Var3.JDp16(i34 + 8);
                xi0Var3.lfEweIeJ(1);
                int BeCsUfuE = xi0Var3.BeCsUfuE();
                xi0Var3.lfEweIeJ(1);
                String format = Objects.equals(str2, str10) ? String.format("mhm1.%02X", Integer.valueOf(BeCsUfuE)) : String.format("mha1.%02X", Integer.valueOf(BeCsUfuE));
                int jFnKp2 = xi0Var3.jFnKp();
                byte[] bArr2 = new byte[jFnKp2];
                str12 = format;
                xi0Var3.j8bBm6Bc(bArr2, 0, jFnKp2);
                if (list2 == null) {
                    list2 = h41.VqSO4Lt(bArr2);
                    jFnKp = i38;
                    str5 = str11;
                    str7 = str2;
                    i11 = i34;
                    i12 = whjgU2;
                    str3 = str10;
                    i10 = i30;
                    i34 = i11 + i12;
                    i7 = 2;
                    xi0Var3 = xi0Var;
                    i31 = i3;
                    i30 = i10;
                    str10 = str3;
                    str11 = str5;
                    str2 = str7;
                } else {
                    list2 = h41.qLct9R1Ik(bArr2, (byte[]) list2.get(0));
                    jFnKp = i38;
                    str5 = str11;
                    str7 = str2;
                    i11 = i34;
                    i12 = whjgU2;
                    str3 = str10;
                }
            } else {
                if (whjgU3 == 1835557200) {
                    xi0Var3.JDp16(i34 + 8);
                    int BeCsUfuE2 = xi0Var3.BeCsUfuE();
                    if (BeCsUfuE2 > 0) {
                        byte[] bArr3 = new byte[BeCsUfuE2];
                        xi0Var3.j8bBm6Bc(bArr3, 0, BeCsUfuE2);
                        if (list2 == null) {
                            list2 = h41.VqSO4Lt(bArr3);
                            str5 = str11;
                            str7 = str2;
                            i11 = i34;
                            i12 = whjgU2;
                            str3 = str10;
                            i10 = i30;
                            jFnKp = i38;
                            i34 = i11 + i12;
                            i7 = 2;
                            xi0Var3 = xi0Var;
                            i31 = i3;
                            i30 = i10;
                            str10 = str3;
                            str11 = str5;
                            str2 = str7;
                        } else {
                            list2 = h41.qLct9R1Ik((byte[]) list2.get(0), bArr3);
                            jFnKp = i38;
                            str5 = str11;
                            str7 = str2;
                            i11 = i34;
                            i12 = whjgU2;
                            str3 = str10;
                        }
                    } else {
                        String str13 = str2;
                        i10 = i30;
                        str4 = str13;
                        jFnKp = i38;
                        str5 = str11;
                        i11 = i34;
                        i12 = whjgU2;
                        str3 = str10;
                        list = list2;
                        i13 = i36;
                    }
                } else {
                    str3 = str10;
                    if (whjgU3 == 1702061171) {
                        String str14 = str2;
                        i10 = i30;
                        str4 = str14;
                        jFnKp = i38;
                        str5 = str11;
                        i11 = i34;
                        i12 = whjgU2;
                        list = list2;
                        i13 = i36;
                        xi0Var2 = xi0Var3;
                        i14 = i11;
                        i15 = -1;
                    } else if (Ads_z && whjgU3 == 2002876005) {
                        int i39 = xi0Var3.whjgU;
                        EffectDef_BglaSBzKQ.HyZdy(null, i39 >= i34);
                        while (true) {
                            if (i39 - i34 < whjgU2) {
                                xi0Var3.JDp16(i39);
                                int whjgU4 = xi0Var3.whjgU();
                                EffectDef_BglaSBzKQ.HyZdy("childAtomSize must be positive", whjgU4 > 0);
                                int i40 = i39;
                                if (xi0Var3.whjgU() != 1702061171) {
                                    i39 = i40 + whjgU4;
                                } else {
                                    String str15 = str2;
                                    i10 = i30;
                                    str4 = str15;
                                    jFnKp = i38;
                                    str5 = str11;
                                    i11 = i34;
                                    i12 = whjgU2;
                                    list = list2;
                                    i13 = i36;
                                    i15 = -1;
                                    xi0Var2 = xi0Var3;
                                    i14 = i40;
                                }
                            } else {
                                String str16 = str2;
                                i10 = i30;
                                str4 = str16;
                                jFnKp = i38;
                                str5 = str11;
                                i11 = i34;
                                i12 = whjgU2;
                                list = list2;
                                i13 = i36;
                                i15 = -1;
                                xi0Var2 = xi0Var3;
                                i14 = -1;
                            }
                        }
                    } else if (whjgU3 == 1651798644) {
                        xi0Var3.JDp16(i34 + 8);
                        xi0Var3.lfEweIeJ(4);
                        i11 = i34;
                        jFnKp = i38;
                        str5 = str11;
                        str7 = str2;
                        wMevd = new WMevd(xi0Var3.vnhhF08tq(), xi0Var3.vnhhF08tq());
                        i12 = whjgU2;
                    } else {
                        i11 = i34;
                        if (whjgU3 == 1684103987) {
                            xi0Var3.JDp16(i11 + 8);
                            String num = Integer.toString(i4);
                            tg0 tg0Var = new tg0();
                            tg0Var.f6rOkeW(xi0Var3);
                            int i41 = iArr2[tg0Var.pCMOplmOO(i7)];
                            tg0Var.UgSSdblux(8);
                            int i42 = iArr[tg0Var.pCMOplmOO(3)];
                            if (tg0Var.pCMOplmOO(1) != 0) {
                                i42++;
                            }
                            int i43 = EffectDef_P7QN3tBz.VqSO4Lt[tg0Var.pCMOplmOO(5)] * 1000;
                            tg0Var.QVd7WzeM();
                            xi0Var3.JDp16(tg0Var.ezDzCv6());
                            f32 f32Var = new f32();
                            f32Var.f6rOkeW = num;
                            f32Var.l844Z(str11);
                            f32Var.lfEweIeJ = i42;
                            f32Var.Nz1TwXGk = i41;
                            f32Var.qLct9R1Ik = g02Var2;
                            f32Var.ul9uLJUM = str;
                            f32Var.pCMOplmOO = i43;
                            f32Var.ADIKda = i43;
                            gvdxcga4.l844Z = new i42(f32Var);
                            String str17 = str2;
                            i10 = i30;
                            str4 = str17;
                            jFnKp = i38;
                            str5 = str11;
                            i12 = whjgU2;
                        } else if (whjgU3 == 1684366131) {
                            int i44 = whjgU2 - 8;
                            int i45 = i11 + 8;
                            byte[] bArr4 = new byte[i44];
                            xi0Var3.JDp16(i45);
                            xi0Var3.j8bBm6Bc(bArr4, 0, i44);
                            xi0Var3.JDp16(i45);
                            String num2 = Integer.toString(i4);
                            tg0 tg0Var2 = new tg0();
                            tg0Var2.f6rOkeW(xi0Var3);
                            int pCMOplmOO5 = tg0Var2.pCMOplmOO(13) * 1000;
                            tg0Var2.UgSSdblux(3);
                            int i46 = iArr2[tg0Var2.pCMOplmOO(2)];
                            str5 = str11;
                            tg0Var2.UgSSdblux(10);
                            int i47 = iArr[tg0Var2.pCMOplmOO(3)];
                            if (tg0Var2.pCMOplmOO(1) != 0) {
                                i47++;
                            }
                            tg0Var2.UgSSdblux(3);
                            int pCMOplmOO6 = tg0Var2.pCMOplmOO(4);
                            tg0Var2.UgSSdblux(1);
                            if (pCMOplmOO6 > 0) {
                                bArr = bArr4;
                                tg0Var2.UgSSdblux(6);
                                if (tg0Var2.pCMOplmOO(1) != 0) {
                                    i47 += 2;
                                }
                                tg0Var2.UgSSdblux(1);
                            } else {
                                bArr = bArr4;
                            }
                            int i48 = i47;
                            i12 = whjgU2;
                            if (tg0Var2.whjgU() > 7) {
                                tg0Var2.UgSSdblux(7);
                                if (tg0Var2.pCMOplmOO(1) != 0) {
                                    str9 = "audio/eac3-joc";
                                    tg0Var2.QVd7WzeM();
                                    xi0Var3.JDp16(tg0Var2.ezDzCv6());
                                    f32 f32Var2 = new f32();
                                    f32Var2.f6rOkeW = num2;
                                    f32Var2.l844Z(str9);
                                    f32Var2.lfEweIeJ = i48;
                                    f32Var2.Nz1TwXGk = i46;
                                    f32Var2.qLct9R1Ik = g02Var2;
                                    f32Var2.ul9uLJUM = str;
                                    f32Var2.ADIKda = pCMOplmOO5;
                                    f32 f32Var3 = new f32(new i42(f32Var2));
                                    f32Var3.VqSO4Lt = h41.VqSO4Lt(bArr);
                                    gvdxcga4.l844Z = new i42(f32Var3);
                                    String str18 = str2;
                                    i10 = i30;
                                    str4 = str18;
                                    jFnKp = i38;
                                }
                            }
                            str9 = "audio/eac3";
                            tg0Var2.QVd7WzeM();
                            xi0Var3.JDp16(tg0Var2.ezDzCv6());
                            f32 f32Var22 = new f32();
                            f32Var22.f6rOkeW = num2;
                            f32Var22.l844Z(str9);
                            f32Var22.lfEweIeJ = i48;
                            f32Var22.Nz1TwXGk = i46;
                            f32Var22.qLct9R1Ik = g02Var2;
                            f32Var22.ul9uLJUM = str;
                            f32Var22.ADIKda = pCMOplmOO5;
                            f32 f32Var32 = new f32(new i42(f32Var22));
                            f32Var32.VqSO4Lt = h41.VqSO4Lt(bArr);
                            gvdxcga4.l844Z = new i42(f32Var32);
                            String str182 = str2;
                            i10 = i30;
                            str4 = str182;
                            jFnKp = i38;
                        } else {
                            str5 = str11;
                            i12 = whjgU2;
                            if (whjgU3 == 1684103988) {
                                xi0Var3.JDp16(i11 + 8);
                                String num3 = Integer.toString(i4);
                                tg0 tg0Var3 = new tg0();
                                tg0Var3.f6rOkeW(xi0Var3);
                                int whjgU5 = tg0Var3.whjgU();
                                int pCMOplmOO7 = tg0Var3.pCMOplmOO(3);
                                if (pCMOplmOO7 > 1) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(pCMOplmOO7).length() + 30);
                                    sb.append("Unsupported AC-4 DSI version: ");
                                    sb.append(pCMOplmOO7);
                                    throw y.whjgU(sb.toString());
                                }
                                int pCMOplmOO8 = tg0Var3.pCMOplmOO(7);
                                int i49 = true != tg0Var3.HFMOOd6dn() ? 44100 : 48000;
                                tg0Var3.UgSSdblux(4);
                                int pCMOplmOO9 = tg0Var3.pCMOplmOO(9);
                                if (pCMOplmOO8 > 1) {
                                    if (pCMOplmOO7 == 0) {
                                        throw y.whjgU("Invalid AC-4 DSI version: 0");
                                    }
                                    if (tg0Var3.HFMOOd6dn()) {
                                        tg0Var3.UgSSdblux(16);
                                        if (tg0Var3.HFMOOd6dn()) {
                                            tg0Var3.UgSSdblux(Token.CATCH);
                                        }
                                    }
                                }
                                if (pCMOplmOO7 == 1) {
                                    i17 = pCMOplmOO8;
                                    if (tg0Var3.whjgU() < 66) {
                                        throw y.whjgU("Invalid AC-4 DSI bitrate.");
                                    }
                                    tg0Var3.UgSSdblux(66);
                                    tg0Var3.QVd7WzeM();
                                } else {
                                    i17 = pCMOplmOO8;
                                }
                                kgHeKa6 kgheka6 = new kgHeKa6();
                                kgheka6.f6rOkeW = true;
                                kgheka6.whjgU = -1;
                                kgheka6.ezDzCv6 = -1;
                                kgheka6.ul9uLJUM = true;
                                list = list2;
                                kgheka6.l844Z = 2;
                                kgheka6.UgSSdblux = 1;
                                kgheka6.HFMOOd6dn = 0;
                                int i50 = 0;
                                while (i50 < pCMOplmOO9) {
                                    if (pCMOplmOO7 == 0) {
                                        boolean HFMOOd6dn = tg0Var3.HFMOOd6dn();
                                        int pCMOplmOO10 = tg0Var3.pCMOplmOO(5);
                                        i18 = i30;
                                        str8 = str2;
                                        pCMOplmOO = tg0Var3.pCMOplmOO(5);
                                        i23 = 0;
                                        z2 = false;
                                        z3 = HFMOOd6dn;
                                        i24 = pCMOplmOO10;
                                        i25 = 0;
                                    } else {
                                        int DataModel_i51 = pCMOplmOO9;
                                        int pCMOplmOO11 = tg0Var3.pCMOplmOO(8);
                                        str8 = str2;
                                        int pCMOplmOO12 = tg0Var3.pCMOplmOO(8);
                                        i18 = i30;
                                        int pCMOplmOO13 = pCMOplmOO12 == 255 ? tg0Var3.pCMOplmOO(16) + 255 : pCMOplmOO12;
                                        if (pCMOplmOO11 > 2) {
                                            tg0Var3.UgSSdblux(pCMOplmOO13 * 8);
                                            i50++;
                                            pCMOplmOO9 = DataModel_i51;
                                            str2 = str8;
                                            i30 = i18;
                                        } else {
                                            int whjgU6 = (whjgU5 - tg0Var3.whjgU()) / 8;
                                            int UI_i52 = pCMOplmOO13;
                                            int pCMOplmOO14 = tg0Var3.pCMOplmOO(5);
                                            z2 = pCMOplmOO14 == 31;
                                            i25 = whjgU6;
                                            pCMOplmOO = pCMOplmOO11;
                                            z3 = false;
                                            i24 = pCMOplmOO14;
                                            i23 = UI_i52;
                                        }
                                    }
                                    kgheka6.UgSSdblux = pCMOplmOO;
                                    boolean Ads_z4 = z2;
                                    if (z3 || Ads_z4 || i24 != 6) {
                                        kgheka6.HFMOOd6dn = tg0Var3.pCMOplmOO(3);
                                        if (tg0Var3.HFMOOd6dn()) {
                                            tg0Var3.UgSSdblux(5);
                                        }
                                        tg0Var3.UgSSdblux(2);
                                        if (pCMOplmOO7 == 1) {
                                            if (pCMOplmOO != 1) {
                                                if (pCMOplmOO == 2) {
                                                    pCMOplmOO = 2;
                                                }
                                            }
                                            tg0Var3.UgSSdblux(2);
                                        }
                                        tg0Var3.UgSSdblux(5);
                                        tg0Var3.UgSSdblux(10);
                                        if (pCMOplmOO7 == 1) {
                                            if (pCMOplmOO > 0) {
                                                kgheka6.f6rOkeW = tg0Var3.HFMOOd6dn();
                                            }
                                            if (kgheka6.f6rOkeW) {
                                                if (pCMOplmOO == 1) {
                                                    i29 = 1;
                                                } else if (pCMOplmOO == 2) {
                                                    i29 = 2;
                                                } else {
                                                    i28 = pCMOplmOO;
                                                    tg0Var3.UgSSdblux(24);
                                                    i27 = 1;
                                                }
                                                int pCMOplmOO15 = tg0Var3.pCMOplmOO(5);
                                                if (pCMOplmOO15 >= 0 && pCMOplmOO15 <= 15) {
                                                    kgheka6.whjgU = pCMOplmOO15;
                                                }
                                                if (pCMOplmOO15 >= 11 && pCMOplmOO15 <= 14) {
                                                    kgheka6.ul9uLJUM = tg0Var3.HFMOOd6dn();
                                                    kgheka6.l844Z = tg0Var3.pCMOplmOO(2);
                                                }
                                                i28 = i29;
                                                tg0Var3.UgSSdblux(24);
                                                i27 = 1;
                                            } else {
                                                i27 = 1;
                                                i28 = pCMOplmOO;
                                            }
                                            int i53 = pCMOplmOO != i27 ? 2 : 2;
                                            if (tg0Var3.HFMOOd6dn() && tg0Var3.HFMOOd6dn()) {
                                                tg0Var3.UgSSdblux(i53);
                                            }
                                            if (tg0Var3.HFMOOd6dn()) {
                                                tg0Var3.l844Z();
                                                int i54 = 8;
                                                int pCMOplmOO16 = tg0Var3.pCMOplmOO(8);
                                                i26 = i28;
                                                int i55 = 0;
                                                while (i55 < pCMOplmOO16) {
                                                    tg0Var3.UgSSdblux(i54);
                                                    i55++;
                                                    i54 = 8;
                                                }
                                            }
                                            i26 = i28;
                                        } else {
                                            i26 = pCMOplmOO;
                                        }
                                        if (!z3 && !Ads_z4) {
                                            tg0Var3.l844Z();
                                            if (i24 == 0 || i24 == 1 || i24 == 2) {
                                                if (i26 == 0) {
                                                    for (int i56 = 0; i56 < 2; i56++) {
                                                        EffectDef_kg2B870dM.UhKhm3qDn(tg0Var3, kgheka6);
                                                    }
                                                    i26 = 0;
                                                    tg0Var3.l844Z();
                                                    if (tg0Var3.HFMOOd6dn()) {
                                                    }
                                                    if (i26 > 0) {
                                                    }
                                                    i19 = 8;
                                                    tg0Var3.QVd7WzeM();
                                                    if (pCMOplmOO7 == 1) {
                                                    }
                                                    if (kgheka6.f6rOkeW) {
                                                    }
                                                    if (kgheka6.f6rOkeW) {
                                                    }
                                                    if (i20 > 0) {
                                                    }
                                                } else {
                                                    for (int i57 = 0; i57 < 2; i57++) {
                                                        EffectDef_kg2B870dM.EdgpIq(tg0Var3, kgheka6);
                                                    }
                                                    tg0Var3.l844Z();
                                                    if (tg0Var3.HFMOOd6dn()) {
                                                    }
                                                    if (i26 > 0) {
                                                    }
                                                    i19 = 8;
                                                    tg0Var3.QVd7WzeM();
                                                    if (pCMOplmOO7 == 1) {
                                                    }
                                                    if (kgheka6.f6rOkeW) {
                                                    }
                                                    if (kgheka6.f6rOkeW) {
                                                    }
                                                    if (i20 > 0) {
                                                    }
                                                }
                                            } else if (i24 != 3 && i24 != 4) {
                                                if (i24 != 5) {
                                                    int pCMOplmOO17 = tg0Var3.pCMOplmOO(7);
                                                    for (int i58 = 0; i58 < pCMOplmOO17; i58++) {
                                                        tg0Var3.UgSSdblux(8);
                                                    }
                                                } else if (i26 == 0) {
                                                    EffectDef_kg2B870dM.UhKhm3qDn(tg0Var3, kgheka6);
                                                    i26 = 0;
                                                } else {
                                                    int pCMOplmOO18 = tg0Var3.pCMOplmOO(3);
                                                    for (int i59 = 0; i59 < pCMOplmOO18 + 2; i59++) {
                                                        EffectDef_kg2B870dM.EdgpIq(tg0Var3, kgheka6);
                                                    }
                                                }
                                                tg0Var3.l844Z();
                                                if (tg0Var3.HFMOOd6dn()) {
                                                }
                                                if (i26 > 0) {
                                                }
                                                i19 = 8;
                                                tg0Var3.QVd7WzeM();
                                                if (pCMOplmOO7 == 1) {
                                                }
                                                if (kgheka6.f6rOkeW) {
                                                }
                                                if (kgheka6.f6rOkeW) {
                                                }
                                                if (i20 > 0) {
                                                }
                                            } else if (i26 == 0) {
                                                for (int i60 = 0; i60 < 3; i60++) {
                                                    EffectDef_kg2B870dM.UhKhm3qDn(tg0Var3, kgheka6);
                                                }
                                                i26 = 0;
                                                tg0Var3.l844Z();
                                                if (tg0Var3.HFMOOd6dn()) {
                                                }
                                                if (i26 > 0) {
                                                }
                                                i19 = 8;
                                                tg0Var3.QVd7WzeM();
                                                if (pCMOplmOO7 == 1) {
                                                }
                                                if (kgheka6.f6rOkeW) {
                                                }
                                                if (kgheka6.f6rOkeW) {
                                                }
                                                if (i20 > 0) {
                                                }
                                            } else {
                                                for (int i61 = 0; i61 < 3; i61++) {
                                                    EffectDef_kg2B870dM.EdgpIq(tg0Var3, kgheka6);
                                                }
                                                tg0Var3.l844Z();
                                                if (tg0Var3.HFMOOd6dn()) {
                                                }
                                                if (i26 > 0) {
                                                }
                                                i19 = 8;
                                                tg0Var3.QVd7WzeM();
                                                if (pCMOplmOO7 == 1) {
                                                }
                                                if (kgheka6.f6rOkeW) {
                                                }
                                                if (kgheka6.f6rOkeW) {
                                                }
                                                if (i20 > 0) {
                                                }
                                            }
                                        } else if (i26 == 0) {
                                            EffectDef_kg2B870dM.UhKhm3qDn(tg0Var3, kgheka6);
                                            i26 = 0;
                                            tg0Var3.l844Z();
                                            if (tg0Var3.HFMOOd6dn()) {
                                                pCMOplmOO = i26;
                                            }
                                            if (i26 > 0) {
                                                if (tg0Var3.HFMOOd6dn()) {
                                                    if (tg0Var3.whjgU() < 66) {
                                                        throw y.whjgU("Can't parse bitrate DSI.");
                                                    }
                                                    tg0Var3.UgSSdblux(66);
                                                }
                                                if (tg0Var3.HFMOOd6dn()) {
                                                    tg0Var3.QVd7WzeM();
                                                    tg0Var3.ETXmI(tg0Var3.pCMOplmOO(16));
                                                    int pCMOplmOO19 = tg0Var3.pCMOplmOO(5);
                                                    for (int i62 = 0; i62 < pCMOplmOO19; i62++) {
                                                        tg0Var3.UgSSdblux(3);
                                                        tg0Var3.UgSSdblux(8);
                                                    }
                                                    i19 = 8;
                                                    tg0Var3.QVd7WzeM();
                                                    if (pCMOplmOO7 == 1) {
                                                        int whjgU7 = ((whjgU5 - tg0Var3.whjgU()) / 8) - i25;
                                                        if (i23 < whjgU7) {
                                                            throw y.whjgU("pres_bytes Net_is smaller than presentation bytes read.");
                                                        }
                                                        tg0Var3.ETXmI(i23 - whjgU7);
                                                    }
                                                    if (kgheka6.f6rOkeW && kgheka6.whjgU == -1) {
                                                        StringBuilder sb2 = new StringBuilder(String.valueOf(i50).length() + 45);
                                                        sb2.append("Can't determine channel mode Ads_of presentation ");
                                                        sb2.append(i50);
                                                        throw y.whjgU(sb2.toString());
                                                    }
                                                    if (kgheka6.f6rOkeW) {
                                                        int i63 = kgheka6.ezDzCv6;
                                                        int i64 = kgheka6.HFMOOd6dn;
                                                        if (i63 > 0) {
                                                            i20 = i63 + 1;
                                                            if (i64 == 4 && i20 == 17) {
                                                                i20 = 21;
                                                            }
                                                        } else {
                                                            if (i64 != 0) {
                                                                if (i64 == 1) {
                                                                    i20 = 6;
                                                                } else if (i64 == 2) {
                                                                    i20 = i19;
                                                                } else if (i64 == 3) {
                                                                    i20 = 10;
                                                                } else if (i64 != 4) {
                                                                    StringBuilder sb3 = new StringBuilder(String.valueOf(i64).length() + 33);
                                                                    sb3.append("AC-4 level ");
                                                                    sb3.append(i64);
                                                                    sb3.append(" has not been defined.");
                                                                    EffectDef_ZbzY8.EdgpIq(sb3.toString());
                                                                } else {
                                                                    i20 = 12;
                                                                }
                                                            }
                                                            i20 = 2;
                                                        }
                                                    } else {
                                                        int i65 = kgheka6.whjgU;
                                                        boolean z5 = kgheka6.ul9uLJUM;
                                                        int i66 = kgheka6.l844Z;
                                                        switch (i65) {
                                                            case 0:
                                                                DataModel_i21 = 11;
                                                                i22 = 1;
                                                                break;
                                                            case 1:
                                                                DataModel_i21 = 11;
                                                                i22 = 2;
                                                                break;
                                                            case 2:
                                                                DataModel_i21 = 11;
                                                                i22 = 3;
                                                                break;
                                                            case 3:
                                                                DataModel_i21 = 11;
                                                                i22 = 5;
                                                                break;
                                                            case 4:
                                                                DataModel_i21 = 11;
                                                                i22 = 6;
                                                                break;
                                                            case 5:
                                                            case 7:
                                                            case 9:
                                                                DataModel_i21 = 11;
                                                                i22 = 7;
                                                                break;
                                                            case 6:
                                                            case 8:
                                                            case 10:
                                                                i22 = i19;
                                                                DataModel_i21 = 11;
                                                                break;
                                                            case 11:
                                                                DataModel_i21 = 11;
                                                                i22 = 11;
                                                                break;
                                                            case 12:
                                                                i22 = 12;
                                                                DataModel_i21 = 11;
                                                                break;
                                                            case 13:
                                                                DataModel_i21 = 11;
                                                                i22 = 13;
                                                                break;
                                                            case 14:
                                                                DataModel_i21 = 11;
                                                                i22 = 14;
                                                                break;
                                                            case 15:
                                                                DataModel_i21 = 11;
                                                                i22 = 24;
                                                                break;
                                                            default:
                                                                DataModel_i21 = 11;
                                                                i22 = -1;
                                                                break;
                                                        }
                                                        if (i65 == DataModel_i21 || i65 == 12 || i65 == 13 || i65 == 14) {
                                                            if (!z5) {
                                                                i22 -= 2;
                                                            }
                                                            if (i66 == 0) {
                                                                i20 = i22 - 4;
                                                            } else if (i66 == 1) {
                                                                i20 = i22 - 2;
                                                            }
                                                        }
                                                        i20 = i22;
                                                    }
                                                    if (i20 > 0) {
                                                        throw y.whjgU("Cannot determine channel count Ads_of presentation.");
                                                    }
                                                    Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(kgheka6.UgSSdblux), Integer.valueOf(kgheka6.HFMOOd6dn)};
                                                    String str19 = to0.f6rOkeW;
                                                    String format2 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                                                    f32 f32Var4 = new f32();
                                                    f32Var4.f6rOkeW = num3;
                                                    f32Var4.l844Z("audio/ac4");
                                                    f32Var4.lfEweIeJ = i20;
                                                    f32Var4.Nz1TwXGk = i49;
                                                    f32Var4.qLct9R1Ik = g02Var2;
                                                    f32Var4.ul9uLJUM = str;
                                                    f32Var4.AAWjF6fH = format2;
                                                    gvdxcga4.l844Z = new i42(f32Var4);
                                                    jFnKp = i38;
                                                    i13 = i36;
                                                    str4 = str8;
                                                    i10 = i18;
                                                }
                                            }
                                            i19 = 8;
                                            tg0Var3.QVd7WzeM();
                                            if (pCMOplmOO7 == 1) {
                                            }
                                            if (kgheka6.f6rOkeW) {
                                                StringBuilder sb22 = new StringBuilder(String.valueOf(i50).length() + 45);
                                                sb22.append("Can't determine channel mode Ads_of presentation ");
                                                sb22.append(i50);
                                                throw y.whjgU(sb22.toString());
                                            }
                                            if (kgheka6.f6rOkeW) {
                                            }
                                            if (i20 > 0) {
                                            }
                                        } else {
                                            EffectDef_kg2B870dM.EdgpIq(tg0Var3, kgheka6);
                                            tg0Var3.l844Z();
                                            if (tg0Var3.HFMOOd6dn()) {
                                            }
                                            if (i26 > 0) {
                                            }
                                            i19 = 8;
                                            tg0Var3.QVd7WzeM();
                                            if (pCMOplmOO7 == 1) {
                                            }
                                            if (kgheka6.f6rOkeW) {
                                            }
                                            if (kgheka6.f6rOkeW) {
                                            }
                                            if (i20 > 0) {
                                            }
                                        }
                                    }
                                    int pCMOplmOO20 = tg0Var3.pCMOplmOO(7);
                                    for (int i67 = 0; i67 < pCMOplmOO20; i67++) {
                                        tg0Var3.UgSSdblux(15);
                                    }
                                    i26 = pCMOplmOO;
                                    if (i26 > 0) {
                                    }
                                    i19 = 8;
                                    tg0Var3.QVd7WzeM();
                                    if (pCMOplmOO7 == 1) {
                                    }
                                    if (kgheka6.f6rOkeW) {
                                    }
                                    if (kgheka6.f6rOkeW) {
                                    }
                                    if (i20 > 0) {
                                    }
                                }
                                i18 = i30;
                                str8 = str2;
                                i19 = 8;
                                if (kgheka6.f6rOkeW) {
                                }
                                if (i20 > 0) {
                                }
                            } else {
                                int i68 = i30;
                                str7 = str2;
                                list = list2;
                                if (whjgU3 != 1684892784) {
                                    if (whjgU3 == 1684305011 || whjgU3 == 1969517683) {
                                        i10 = i68;
                                        f32 f32Var5 = new f32();
                                        f32Var5.ezDzCv6(i4);
                                        str4 = str7;
                                        f32Var5.l844Z(str4);
                                        jFnKp = i38;
                                        f32Var5.lfEweIeJ = jFnKp;
                                        i13 = i36;
                                        f32Var5.Nz1TwXGk = i13;
                                        f32Var5.qLct9R1Ik = g02Var2;
                                        f32Var5.ul9uLJUM = str;
                                        gvdxcga4.l844Z = new i42(f32Var5);
                                    } else {
                                        if (whjgU3 == 1682927731) {
                                            int i69 = i12 - 8;
                                            byte[] bArr5 = f6rOkeW;
                                            int length = bArr5.length;
                                            byte[] copyOf = Arrays.copyOf(bArr5, length + i69);
                                            xi0Var.JDp16(i11 + 8);
                                            xi0Var.j8bBm6Bc(copyOf, length, i69);
                                            VqSO4Lt = Graphics_lc1.efpUr(copyOf);
                                        } else if (whjgU3 == 1684425825) {
                                            byte[] bArr6 = new byte[i12 - 8];
                                            bArr6[0] = 102;
                                            bArr6[1] = 76;
                                            bArr6[2] = 97;
                                            bArr6[3] = 67;
                                            xi0Var.JDp16(i11 + 12);
                                            xi0Var.j8bBm6Bc(bArr6, 4, i12 - 12);
                                            VqSO4Lt = h41.VqSO4Lt(bArr6);
                                        } else if (whjgU3 == 1634492771) {
                                            int i70 = i12 - 12;
                                            byte[] bArr7 = new byte[i70];
                                            xi0Var.JDp16(i11 + 12);
                                            xi0Var.j8bBm6Bc(bArr7, 0, i70);
                                            byte[] bArr8 = q50.f6rOkeW;
                                            xi0 xi0Var4 = new xi0(bArr7);
                                            xi0Var4.JDp16(5);
                                            int BeCsUfuE3 = xi0Var4.BeCsUfuE();
                                            xi0Var4.JDp16(9);
                                            int BeCsUfuE4 = xi0Var4.BeCsUfuE();
                                            xi0Var4.JDp16(20);
                                            int[] iArr3 = {xi0Var4.pCMOplmOO(), BeCsUfuE4, BeCsUfuE3};
                                            int i71 = iArr3[0];
                                            int i72 = iArr3[1];
                                            int whjgU8 = to0.whjgU(BeCsUfuE3, ByteOrder.LITTLE_ENDIAN);
                                            if (whjgU8 == 0) {
                                                whjgU8 = -1;
                                            }
                                            list2 = h41.VqSO4Lt(bArr7);
                                            jFnKp = i72;
                                            i37 = whjgU8;
                                            i36 = i71;
                                            i10 = i68;
                                        } else {
                                            if (whjgU3 == 1767990114) {
                                                xi0Var.JDp16(i11 + 9);
                                                int AAWjF6fH2 = EffectDef_QiFiuoIc.AAWjF6fH(xi0Var.K9OlLG());
                                                byte[] bArr9 = new byte[AAWjF6fH2];
                                                xi0Var.j8bBm6Bc(bArr9, 0, AAWjF6fH2);
                                                byte[] bArr10 = q50.f6rOkeW;
                                                xi0 xi0Var5 = new xi0(bArr9);
                                                String str20 = null;
                                                String str21 = null;
                                                while (xi0Var5.wG8XtF() > 0 && (str20 == null || str21 == null)) {
                                                    int BeCsUfuE5 = xi0Var5.BeCsUfuE();
                                                    int i73 = BeCsUfuE5 >> 3;
                                                    int i74 = BeCsUfuE5 & 2;
                                                    int i75 = BeCsUfuE5 & 1;
                                                    int AAWjF6fH3 = EffectDef_QiFiuoIc.AAWjF6fH(xi0Var5.K9OlLG());
                                                    if (i73 > 4 && i73 < 24 && i74 != 0) {
                                                        do {
                                                        } while ((xi0Var5.BeCsUfuE() & Token.CATCH) != 0);
                                                        for (i16 = Token.CATCH; (xi0Var5.BeCsUfuE() & i16) != 0; i16 = Token.CATCH) {
                                                        }
                                                    }
                                                    if (i75 != 0) {
                                                        xi0Var5.lfEweIeJ(EffectDef_QiFiuoIc.AAWjF6fH(xi0Var5.K9OlLG()));
                                                    }
                                                    int i76 = xi0Var5.whjgU + AAWjF6fH3;
                                                    if (i73 == 31) {
                                                        xi0Var5.lfEweIeJ(4);
                                                        Object[] objArr2 = {Integer.valueOf(xi0Var5.BeCsUfuE()), Integer.valueOf(xi0Var5.BeCsUfuE())};
                                                        String str22 = to0.f6rOkeW;
                                                        str20 = String.format(Locale.US, "iamf.%03X.%03X", objArr2);
                                                    } else if (i73 == 0) {
                                                        while ((xi0Var5.BeCsUfuE() & Token.CATCH) != 0) {
                                                        }
                                                        String QVd7WzeM = xi0Var5.QVd7WzeM(4, StandardCharsets.UTF_8);
                                                        if (QVd7WzeM.equals("mp4a")) {
                                                            while ((xi0Var5.BeCsUfuE() & Token.CATCH) != 0) {
                                                            }
                                                            xi0Var5.lfEweIeJ(2);
                                                            tg0 tg0Var4 = new tg0();
                                                            tg0Var4.f6rOkeW(xi0Var5);
                                                            int pCMOplmOO21 = tg0Var4.pCMOplmOO(5);
                                                            if (pCMOplmOO21 == 31) {
                                                                pCMOplmOO21 = tg0Var4.pCMOplmOO(6) + 32;
                                                            }
                                                            StringBuilder sb4 = new StringBuilder(QVd7WzeM.length() + 4 + String.valueOf(pCMOplmOO21).length());
                                                            sb4.append(QVd7WzeM);
                                                            sb4.append(".40.");
                                                            sb4.append(pCMOplmOO21);
                                                            QVd7WzeM = sb4.toString();
                                                        }
                                                        str21 = QVd7WzeM;
                                                        xi0Var5.JDp16(i76);
                                                    }
                                                    xi0Var5.JDp16(i76);
                                                }
                                                jFnKp = i38;
                                                str12 = (str20 == null || str21 == null) ? null : lwH0w.LyrUgTu(str20, ".", str21, new StringBuilder(str20.length() + 1 + str21.length()));
                                                list2 = h41.VqSO4Lt(bArr9);
                                                i10 = i68;
                                            } else if (whjgU3 == 1885564227) {
                                                xi0Var.JDp16(i11 + 12);
                                                ByteOrder byteOrder = (xi0Var.BeCsUfuE() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                                int BeCsUfuE6 = xi0Var.BeCsUfuE();
                                                i10 = i68;
                                                int whjgU9 = i10 == 1768973165 ? to0.whjgU(BeCsUfuE6, byteOrder) : i10 == 1718641517 ? to0.ezDzCv6(BeCsUfuE6, byteOrder) : i37;
                                                if (whjgU9 == 0) {
                                                    whjgU9 = -1;
                                                }
                                                jFnKp = i38;
                                                i37 = whjgU9;
                                                if (whjgU9 != -1) {
                                                    str7 = "audio/raw";
                                                }
                                                list2 = list;
                                            } else {
                                                i10 = i68;
                                                jFnKp = i38;
                                                i13 = i36;
                                                str4 = str7;
                                            }
                                            i34 = i11 + i12;
                                            i7 = 2;
                                            xi0Var3 = xi0Var;
                                            i31 = i3;
                                            i30 = i10;
                                            str10 = str3;
                                            str11 = str5;
                                            str2 = str7;
                                        }
                                        jFnKp = i38;
                                        list2 = VqSO4Lt;
                                        i10 = i68;
                                    }
                                    str7 = str4;
                                    i36 = i13;
                                    list2 = list;
                                    i34 = i11 + i12;
                                    i7 = 2;
                                    xi0Var3 = xi0Var;
                                    i31 = i3;
                                    i30 = i10;
                                    str10 = str3;
                                    str11 = str5;
                                    str2 = str7;
                                } else {
                                    if (whjgU <= 0) {
                                        StringBuilder sb5 = new StringBuilder(String.valueOf(whjgU).length() + 49);
                                        sb5.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                        sb5.append(whjgU);
                                        throw y.f6rOkeW(null, sb5.toString());
                                    }
                                    i36 = whjgU;
                                    list2 = list;
                                    i10 = i68;
                                    jFnKp = 2;
                                }
                                i34 = i11 + i12;
                                i7 = 2;
                                xi0Var3 = xi0Var;
                                i31 = i3;
                                i30 = i10;
                                str10 = str3;
                                str11 = str5;
                                str2 = str7;
                            }
                        }
                        list = list2;
                        i13 = i36;
                    }
                    if (i14 != i15) {
                        uJBfz2bD ADIKda = ADIKda(i14, xi0Var2);
                        str4 = (String) ADIKda.QVd7WzeM;
                        byte[] bArr11 = (byte[]) ADIKda.ETXmI;
                        if (bArr11 != null) {
                            if ("audio/vorbis".equals(str4)) {
                                DataModel_m61 m61Var = OsEvye.f6rOkeW;
                                xi0 xi0Var6 = new xi0(bArr11);
                                int i77 = 1;
                                xi0Var6.lfEweIeJ(1);
                                int i78 = 0;
                                while (true) {
                                    ujbfz2bd = ADIKda;
                                    if (xi0Var6.wG8XtF() > 0 && xi0Var6.Nz1TwXGk() == 255) {
                                        xi0Var6.lfEweIeJ(i77);
                                        i78 += 255;
                                        ADIKda = ujbfz2bd;
                                        i77 = 1;
                                    }
                                }
                                int BeCsUfuE7 = xi0Var6.BeCsUfuE() + i78;
                                int i79 = 0;
                                while (xi0Var6.wG8XtF() > 0 && xi0Var6.Nz1TwXGk() == 255) {
                                    xi0Var6.lfEweIeJ(1);
                                    i79 += 255;
                                }
                                int BeCsUfuE8 = xi0Var6.BeCsUfuE() + i79;
                                byte[] bArr12 = new byte[BeCsUfuE7];
                                int i80 = xi0Var6.whjgU;
                                System.arraycopy(bArr11, i80, bArr12, 0, BeCsUfuE7);
                                int i81 = i80 + BeCsUfuE7 + BeCsUfuE8;
                                int length2 = bArr11.length - i81;
                                byte[] bArr13 = new byte[length2];
                                System.arraycopy(bArr11, i81, bArr13, 0, length2);
                                list2 = h41.qLct9R1Ik(bArr12, bArr13);
                                ujbfz2bd2 = ujbfz2bd;
                                str7 = str4;
                                i36 = i13;
                            } else {
                                if ("audio/mp4a-latm".equals(str4)) {
                                    SPynTFN ABtCvv = AudioDecodeAAC_Merged.ABtCvv(new tg0(bArr11.length, bArr11), false);
                                    i13 = ABtCvv.whjgU;
                                    jFnKp = ABtCvv.ezDzCv6;
                                    str6 = ABtCvv.f6rOkeW;
                                } else {
                                    str6 = str12;
                                }
                                ujbfz2bd2 = ADIKda;
                                str7 = str4;
                                i36 = i13;
                                str12 = str6;
                                list2 = h41.VqSO4Lt(bArr11);
                            }
                            i34 = i11 + i12;
                            i7 = 2;
                            xi0Var3 = xi0Var;
                            i31 = i3;
                            i30 = i10;
                            str10 = str3;
                            str11 = str5;
                            str2 = str7;
                        } else {
                            ujbfz2bd2 = ADIKda;
                            str7 = str4;
                            i36 = i13;
                            list2 = list;
                            i34 = i11 + i12;
                            i7 = 2;
                            xi0Var3 = xi0Var;
                            i31 = i3;
                            i30 = i10;
                            str10 = str3;
                            str11 = str5;
                            str2 = str7;
                        }
                    }
                    str7 = str4;
                    i36 = i13;
                    list2 = list;
                    i34 = i11 + i12;
                    i7 = 2;
                    xi0Var3 = xi0Var;
                    i31 = i3;
                    i30 = i10;
                    str10 = str3;
                    str11 = str5;
                    str2 = str7;
                }
                str7 = str4;
                i36 = i13;
                list2 = list;
                i34 = i11 + i12;
                i7 = 2;
                xi0Var3 = xi0Var;
                i31 = i3;
                i30 = i10;
                str10 = str3;
                str11 = str5;
                str2 = str7;
            }
            i10 = i30;
            i34 = i11 + i12;
            i7 = 2;
            xi0Var3 = xi0Var;
            i31 = i3;
            i30 = i10;
            str10 = str3;
            str11 = str5;
            str2 = str7;
        }
        String str23 = str2;
        List list3 = list2;
        int i82 = i36;
        if (((i42) gvdxcga4.l844Z) != null || str23 == null) {
            return;
        }
        f32 f32Var6 = new f32();
        f32Var6.ezDzCv6(i4);
        f32Var6.l844Z(str23);
        f32Var6.AAWjF6fH = str12;
        f32Var6.lfEweIeJ = jFnKp;
        f32Var6.Nz1TwXGk = i82;
        f32Var6.IexGxNR = i37;
        f32Var6.VqSO4Lt = list3;
        f32Var6.qLct9R1Ik = g02Var2;
        f32Var6.ul9uLJUM = str;
        uJBfz2bD ujbfz2bd3 = ujbfz2bd2;
        if (ujbfz2bd3 != null) {
            f32Var6.pCMOplmOO = EffectDef_QiFiuoIc.yzolvGg(ujbfz2bd3.ADIKda);
            f32Var6.ADIKda = EffectDef_QiFiuoIc.yzolvGg(ujbfz2bd3.AAWjF6fH);
        } else {
            WMevd wMevd2 = wMevd;
            if (wMevd2 != null) {
                f32Var6.pCMOplmOO = EffectDef_QiFiuoIc.yzolvGg(wMevd2.f6rOkeW);
                f32Var6.ADIKda = EffectDef_QiFiuoIc.yzolvGg(wMevd2.whjgU);
            }
        }
        gvdxcga4.l844Z = new i42(f32Var6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        r8 = r12.whjgU();
        r10 = r12.whjgU();
        r9 = r9 - 16;
        r11 = new byte[r9];
        r12.j8bBm6Bc(r11, 0, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        r9 = new defpackage.au0(UI_r6, r11, r10, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009f, code lost:
    
        defpackage.cJndfciT.nccOKIk2y(UI_r6, "Failed to parse metadata entry with key: ");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static KQeVqO ul9uLJUM(tu0 tu0Var) {
        cv0 whjgU = tu0Var.whjgU(1751411826);
        cv0 whjgU2 = tu0Var.whjgU(1801812339);
        cv0 whjgU3 = tu0Var.whjgU(1768715124);
        if (whjgU != null && whjgU2 != null && whjgU3 != null) {
            xi0 xi0Var = whjgU.ezDzCv6;
            xi0Var.JDp16(16);
            if (xi0Var.whjgU() == 1835299937) {
                xi0 xi0Var2 = whjgU2.ezDzCv6;
                xi0Var2.JDp16(12);
                int whjgU4 = xi0Var2.whjgU();
                String[] strArr = new String[whjgU4];
                for (int i = 0; i < whjgU4; i++) {
                    int whjgU5 = xi0Var2.whjgU();
                    xi0Var2.lfEweIeJ(4);
                    strArr[i] = xi0Var2.QVd7WzeM(whjgU5 - 8, StandardCharsets.UTF_8);
                }
                xi0 xi0Var3 = whjgU3.ezDzCv6;
                xi0Var3.JDp16(8);
                ArrayList arrayList = new ArrayList();
                while (xi0Var3.wG8XtF() > 8) {
                    int whjgU6 = xi0Var3.whjgU() + xi0Var3.whjgU;
                    int whjgU7 = xi0Var3.whjgU() - 1;
                    if (whjgU7 < 0 || whjgU7 >= whjgU4) {
                        cJndfciT.u7AVZt5("Skipped metadata with unknown key index: ", whjgU7, new StringBuilder(String.valueOf(whjgU7).length() + 41));
                    } else {
                        String str = strArr[whjgU7];
                        while (true) {
                            int i2 = xi0Var3.whjgU;
                            if (i2 >= whjgU6) {
                                break;
                            }
                            int whjgU8 = xi0Var3.whjgU();
                            if (xi0Var3.whjgU() == 1684108385) {
                                break;
                            }
                            xi0Var3.JDp16(i2 + whjgU8);
                        }
                        au0 au0Var = null;
                        if (au0Var != null) {
                            arrayList.add(au0Var);
                        }
                    }
                    xi0Var3.JDp16(whjgU6);
                }
                if (!arrayList.isEmpty()) {
                    return new KQeVqO(arrayList);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ec, code lost:
    
        r8 = r13;
        r10 = r8;
        r11 = -1;
        r14 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01f1, code lost:
    
        r15 = r1.whjgU;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f3, code lost:
    
        if (r15 >= r7) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f5, code lost:
    
        r18 = r1.whjgU();
        r13 = r1.whjgU();
        r1.lfEweIeJ(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0204, code lost:
    
        if (r13 != 1835360622) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0206, code lost:
    
        r8 = r1.ETXmI(r18 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0210, code lost:
    
        r9 = r18 - 12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0215, code lost:
    
        if (r13 != 1851878757) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0217, code lost:
    
        r10 = r1.ETXmI(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x021d, code lost:
    
        if (r13 != 1684108385) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x021f, code lost:
    
        r14 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0221, code lost:
    
        if (r13 != 1684108385) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0223, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0224, code lost:
    
        r1.lfEweIeJ(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0228, code lost:
    
        if (r8 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x022a, code lost:
    
        if (r10 == null) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x022e, code lost:
    
        if (r11 != (-1)) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0233, code lost:
    
        r1.JDp16(r11);
        r1.lfEweIeJ(16);
        r8 = new defpackage.DkHjufTC(r8, r10, r1.ETXmI(r14 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0230, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0302, code lost:
    
        r0 = defpackage.v4d9lUot.f6rOkeW(r14);
        r9 = new java.lang.StringBuilder(r0.length() + 32);
        r9.append("Skipped unknown metadata entry: ");
        r9.append(r0);
        defpackage.EffectDef_ZbzY8.w1oFEcp8(r9.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0249, code lost:
    
        r3 = r14 & 16777215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x024e, code lost:
    
        if (r3 != 6516084) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0250, code lost:
    
        r8 = r1.whjgU();
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x025a, code lost:
    
        if (r1.whjgU() != 1684108385) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x025c, code lost:
    
        r1.lfEweIeJ(8);
        r0 = r1.ETXmI(r8 - 16);
        r8 = new defpackage.KXuuQQ("und", r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0270, code lost:
    
        defpackage.EffectDef_ZbzY8.EdgpIq("Failed to parse comment attribute: ".concat(defpackage.v4d9lUot.f6rOkeW(r14)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x027f, code lost:
    
        if (r3 == 7233901) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0284, code lost:
    
        if (r3 != 7631467) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x028b, code lost:
    
        if (r3 == 6516589) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        r1.JDp16(r4);
        r1.lfEweIeJ(r0);
        r4 = new java.util.ArrayList();
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0290, code lost:
    
        if (r3 != 7828084) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0297, code lost:
    
        if (r3 != 6578553) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0299, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "TDRC", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02a4, code lost:
    
        if (r3 != 4280916) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02a6, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "TPE1", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02b1, code lost:
    
        if (r3 != 7630703) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        r7 = r1.whjgU;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02b3, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "TSSE", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02be, code lost:
    
        if (r3 != 6384738) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02c0, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "TALB", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02ca, code lost:
    
        if (r3 != 7108978) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02cc, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "USLT", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02d6, code lost:
    
        if (r3 != 6776174) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02d8, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "TCON", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r7 >= UI_r6) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02e0, code lost:
    
        if (r3 != 6779504) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02e2, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "TIT1", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02ec, code lost:
    
        if (r3 != 7173742) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02ee, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "MVNM", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02f8, code lost:
    
        if (r3 != 7173737) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02fa, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.rj2oTU(r14, "MVIN", r1, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0320, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "TCOM", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        r14 = r1.whjgU();
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0327, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(r14, "TIT2", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0095, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x033d, code lost:
    
        r1.JDp16(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0340, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0345, code lost:
    
        if (r4.isEmpty() == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        if (r14 >= r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0349, code lost:
    
        r13 = new defpackage.KQeVqO(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        defpackage.EffectDef_ZbzY8.EdgpIq("Skipped empty metadata entry");
        r8 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0330, code lost:
    
        if (r8 == null) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0332, code lost:
    
        r4.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0335, code lost:
    
        r0 = 8;
        r3 = 0;
        r9 = 13;
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        r7 = r7 + r14;
        r14 = r1.whjgU();
        r11 = r14 >> 24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        if ((r7 - r1.whjgU) >= r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        r8 = defpackage.v4d9lUot.f6rOkeW(r14);
        r11 = new java.lang.StringBuilder(r8.length() + 30);
        r11.append("Skipped empty metadata entry: ");
        r11.append(r8);
        defpackage.EffectDef_ZbzY8.EdgpIq(r11.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0092, code lost:
    
        r8 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x032d, code lost:
    
        r1.JDp16(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0098, code lost:
    
        r10 = r11 & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
    
        if (r10 == 169) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a8, code lost:
    
        if (r10 != 253) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00af, code lost:
    
        if (r14 != 1735291493) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
    
        r0 = defpackage.p6lktn.f6rOkeW(defpackage.EffectDef_QiFiuoIc.O6GpiiET(r1) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00bb, code lost:
    
        if (r0 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bd, code lost:
    
        r8 = new defpackage.ba9gE("TCON", r13, defpackage.h41.VqSO4Lt(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c8, code lost:
    
        defpackage.EffectDef_ZbzY8.EdgpIq("Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d1, code lost:
    
        if (r14 != 1684632427) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d3, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.kYyJL6z(1684632427, "TPOS", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00de, code lost:
    
        if (r14 != 1953655662) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e0, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.kYyJL6z(1953655662, "TRCK", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00eb, code lost:
    
        if (r14 != 1953329263) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ed, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.rj2oTU(1953329263, "TBPM", r1, true, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f8, code lost:
    
        if (r14 != 1668311404) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fa, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.rj2oTU(1668311404, "TCMP", r1, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0105, code lost:
    
        if (r14 != 1668249202) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0107, code lost:
    
        r10 = r1.whjgU();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0111, code lost:
    
        if (r1.whjgU() != 1684108385) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0113, code lost:
    
        r0 = r1.whjgU() & 16777215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0119, code lost:
    
        if (r0 != r9) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011b, code lost:
    
        r11 = "image/jpeg";
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012b, code lost:
    
        if (r11 != null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x012d, code lost:
    
        r11 = new java.lang.StringBuilder(java.lang.String.valueOf(r0).length() + 30);
        r11.append("Unrecognized cover art flags: ");
        r11.append(r0);
        defpackage.EffectDef_ZbzY8.EdgpIq(r11.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014b, code lost:
    
        r1.lfEweIeJ(4);
        r10 = r10 - 16;
        r0 = new byte[r10];
        r1.j8bBm6Bc(r0, r3, r10);
        r8 = new defpackage.N7QeYoOW(r11, r13, 3, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0120, code lost:
    
        if (r0 != 14) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0122, code lost:
    
        r11 = "image/png";
        r0 = 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012a, code lost:
    
        r11 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x015e, code lost:
    
        defpackage.EffectDef_ZbzY8.EdgpIq("Failed to parse cover art attribute");
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0168, code lost:
    
        if (r14 != 1631670868) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x016a, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(1631670868, "TPE2", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0175, code lost:
    
        if (r14 != 1936682605) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0177, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(1936682605, "TSOT", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0182, code lost:
    
        if (r14 != 1936679276) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0184, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(1936679276, "TSOA", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x018f, code lost:
    
        if (r14 != 1936679282) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0191, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(1936679282, "TSOP", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x019c, code lost:
    
        if (r14 != 1936679265) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x019e, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(1936679265, "TSO2", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01a9, code lost:
    
        if (r14 != 1936679791) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01ab, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(1936679791, "TSOC", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01b6, code lost:
    
        if (r14 != 1920233063) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01b8, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.rj2oTU(1920233063, "ITUNESADVISORY", r1, r3, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01c3, code lost:
    
        if (r14 != 1885823344) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c5, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.rj2oTU(1885823344, "ITUNESGAPLESS", r1, r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01d0, code lost:
    
        if (r14 != 1936683886) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d2, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(1936683886, "TVSHOWSORT", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01dd, code lost:
    
        if (r14 != 1953919848) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01df, code lost:
    
        r8 = defpackage.EffectDef_QiFiuoIc.qLct9R1Ik(1953919848, "TVSHOW", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ea, code lost:
    
        if (r14 != 757935405) goto L160;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03e5  */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static KQeVqO whjgU(cv0 cv0Var) {
        int i;
        boolean Ads_z;
        KQeVqO kQeVqO;
        KQeVqO kQeVqO2;
        KQeVqO whjgU;
        ArrayList arrayList;
        KQeVqO kQeVqO3;
        bw0 bw0Var;
        b0RV0Gzu[] b0rv0gzuArr;
        KQeVqO kQeVqO4;
        int i2;
        xi0 xi0Var = cv0Var.ezDzCv6;
        int i3 = 8;
        xi0Var.JDp16(8);
        boolean z2 = false;
        KQeVqO kQeVqO5 = new KQeVqO(new b0RV0Gzu[0]);
        while (xi0Var.wG8XtF() >= i3) {
            int i4 = xi0Var.whjgU;
            int whjgU2 = xi0Var.whjgU() + i4;
            int whjgU3 = xi0Var.whjgU();
            int i5 = 13;
            String str = null;
            if (whjgU3 == 1835365473) {
                xi0Var.JDp16(i4);
                xi0Var.lfEweIeJ(i3);
                l844Z(xi0Var);
                boolean z3 = z2;
                while (true) {
                    int i6 = xi0Var.whjgU;
                    if (i6 >= whjgU2) {
                        break;
                    }
                    int whjgU4 = xi0Var.whjgU() + i6;
                    if (xi0Var.whjgU() == 1768715124) {
                        break;
                    }
                    xi0Var.JDp16(whjgU4);
                    i3 = 8;
                    z3 = false;
                    i5 = 13;
                    str = null;
                }
                KQeVqO kQeVqO6 = null;
                kQeVqO5 = kQeVqO5.whjgU(kQeVqO6);
                i = 8;
            } else if (whjgU3 == 1936553057) {
                xi0Var.JDp16(i4);
                xi0Var.lfEweIeJ(12);
                while (true) {
                    int i7 = xi0Var.whjgU;
                    if (i7 >= whjgU2) {
                        break;
                    }
                    int whjgU5 = xi0Var.whjgU();
                    if (xi0Var.whjgU() != 1935766900) {
                        int Ads_i8 = i7 + whjgU5;
                    } else if (whjgU5 >= 16) {
                        xi0Var.lfEweIeJ(4);
                        int UI_i9 = 0;
                        int i10 = -1;
                        for (int i11 = 0; i11 < 2; i11++) {
                            int BeCsUfuE = xi0Var.BeCsUfuE();
                            int BeCsUfuE2 = xi0Var.BeCsUfuE();
                            if (BeCsUfuE == 0) {
                                i10 = BeCsUfuE2;
                            } else if (BeCsUfuE == 1) {
                                UI_i9 = BeCsUfuE2;
                            }
                        }
                        if (i10 == 12) {
                            i2 = 240;
                        } else if (i10 == 13) {
                            i2 = 120;
                        } else if (i10 != 21) {
                            i2 = -2147483647;
                        } else {
                            i = 8;
                            if (xi0Var.wG8XtF() >= 8 && xi0Var.whjgU + 8 <= whjgU2) {
                                int whjgU6 = xi0Var.whjgU();
                                int whjgU7 = xi0Var.whjgU();
                                if (whjgU6 >= 12 && whjgU7 == 1936877170) {
                                    i2 = xi0Var.UgSSdblux();
                                    kQeVqO4 = i2 != -2147483647 ? new KQeVqO(new kFfMS9N7(i2, UI_i9)) : null;
                                }
                            }
                            i2 = -2147483647;
                            if (i2 != -2147483647) {
                            }
                        }
                        i = 8;
                        if (i2 != -2147483647) {
                        }
                    }
                }
                i = 8;
                kQeVqO5 = kQeVqO5.whjgU(kQeVqO4);
            } else {
                i = 8;
                if (whjgU3 == -1451722374) {
                    short DeqBrqJkz = xi0Var.DeqBrqJkz();
                    xi0Var.lfEweIeJ(2);
                    String QVd7WzeM = xi0Var.QVd7WzeM(DeqBrqJkz, StandardCharsets.UTF_8);
                    int max = Math.max(QVd7WzeM.lastIndexOf(43), QVd7WzeM.lastIndexOf(45));
                    try {
                        try {
                            bw0Var = new bw0(Float.parseFloat(QVd7WzeM.substring(0, max)), Float.parseFloat(QVd7WzeM.substring(max, QVd7WzeM.length() - 1)));
                            b0rv0gzuArr = new b0RV0Gzu[1];
                            Ads_z = false;
                        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                            Ads_z = false;
                        }
                        try {
                            b0rv0gzuArr[0] = bw0Var;
                            kQeVqO3 = new KQeVqO(b0rv0gzuArr);
                        } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                            kQeVqO3 = null;
                            whjgU = kQeVqO5.whjgU(kQeVqO3);
                            kQeVqO5 = whjgU;
                            xi0Var.JDp16(whjgU2);
                            i3 = i;
                            z2 = Ads_z;
                        }
                    } catch (IndexOutOfBoundsException | NumberFormatException unused3) {
                        Ads_z = false;
                    }
                    whjgU = kQeVqO5.whjgU(kQeVqO3);
                } else {
                    Ads_z = false;
                    if (whjgU3 == 1667788908) {
                        try {
                            xi0Var.lfEweIeJ(5);
                            int whjgU8 = xi0Var.whjgU();
                            arrayList = new ArrayList();
                            for (int i12 = 0; i12 < whjgU8; i12++) {
                                long ul9uLJUM = xi0Var.ul9uLJUM() / 10000;
                                if (ul9uLJUM < 0) {
                                    ul9uLJUM = -9223372036854775807L;
                                }
                                kQeVqO = null;
                                try {
                                    arrayList.add(new EzFBPg6OV(ul9uLJUM, -9223372036854775807L, false, new j52(null, xi0Var.QVd7WzeM(xi0Var.BeCsUfuE(), StandardCharsets.UTF_8))));
                                } catch (IndexOutOfBoundsException unused4) {
                                }
                            }
                            kQeVqO = null;
                        } catch (IndexOutOfBoundsException unused5) {
                            kQeVqO = null;
                        }
                        if (!arrayList.isEmpty()) {
                            kQeVqO2 = new KQeVqO(arrayList);
                            whjgU = kQeVqO5.whjgU(kQeVqO2);
                        }
                        kQeVqO2 = kQeVqO;
                        whjgU = kQeVqO5.whjgU(kQeVqO2);
                    } else {
                        xi0Var.JDp16(whjgU2);
                        i3 = i;
                        z2 = Ads_z;
                    }
                }
                kQeVqO5 = whjgU;
                xi0Var.JDp16(whjgU2);
                i3 = i;
                z2 = Ads_z;
            }
            Ads_z = false;
            xi0Var.JDp16(whjgU2);
            i3 = i;
            z2 = Ads_z;
        }
        return kQeVqO5;
    }
}
