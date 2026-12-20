package defpackage;

import android.graphics.Bitmap;
import com.google.mediapipe.framework.image.BitmapImageBuilder;
import com.google.mediapipe.framework.image.MPImage;
import com.google.mediapipe.tasks.components.containers.NormalizedKeypoint;
import com.google.mediapipe.tasks.vision.interactivesegmenter.InteractiveSegmenter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class Graphics_uIY5Upc {
    public e6dch HFMOOd6dn;
    public Long ezDzCv6;
    public final YZf6FGvH f6rOkeW;
    public Long ul9uLJUM;
    public String whjgU;
    public final LinkedHashMap l844Z = new LinkedHashMap();
    public final LinkedHashMap UgSSdblux = new LinkedHashMap();

    public Graphics_uIY5Upc(YZf6FGvH yZf6FGvH) {
        this.f6rOkeW = yZf6FGvH;
    }

    public static XaeDjnlqw ezDzCv6(XaeDjnlqw xaeDjnlqw) {
        int i = xaeDjnlqw.f6rOkeW;
        int i2 = xaeDjnlqw.whjgU;
        int i3 = 1;
        int min = Math.min(640, (Math.max(i, i2) + 1) / 2);
        int i4 = xaeDjnlqw.f6rOkeW;
        int max = Math.max(i4, i2);
        if (max > min) {
            float f = min / max;
            float f2 = i4;
            int JYycKj = ModelVideoImportPipeline.JYycKj(f2 * f);
            if (JYycKj < 1) {
                JYycKj = 1;
            }
            float f3 = i2;
            int JYycKj2 = ModelVideoImportPipeline.JYycKj(f * f3);
            if (JYycKj2 < 1) {
                JYycKj2 = 1;
            }
            int[] iArr = xaeDjnlqw.ezDzCv6;
            if (JYycKj != i4 || JYycKj2 != i2) {
                int[] iArr2 = new int[JYycKj * JYycKj2];
                char c = 255;
                if (i4 == JYycKj * 2 && i2 == JYycKj2 * 2) {
                    int i5 = 0;
                    while (i5 < JYycKj2) {
                        int i6 = 0;
                        while (i6 < JYycKj) {
                            int i7 = (i6 * 2) + (i5 * 2 * i4);
                            int Ads_i8 = iArr[i7];
                            int UI_i9 = iArr[i7 + 1];
                            int i10 = i7 + i4;
                            int i11 = iArr[i10];
                            int i12 = iArr[i10 + i3];
                            iArr2[(i5 * JYycKj) + i6] = ((((((Ads_i8 & 255) + (UI_i9 & 255)) + (i11 & 255)) + (i12 & 255)) + 2) / 4) | ((((((((Ads_i8 >> 16) & 255) + ((UI_i9 >> 16) & 255)) + ((i11 >> 16) & 255)) + ((i12 >> 16) & 255)) + 2) / 4) << 16) | ((((((((Ads_i8 >> 8) & 255) + ((UI_i9 >> 8) & 255)) + ((i11 >> 8) & 255)) + ((i12 >> 8) & 255)) + 2) / 4) << 8);
                            i6++;
                            i3 = 1;
                        }
                        i5++;
                        i3 = 1;
                    }
                    return new XaeDjnlqw(iArr2, JYycKj, JYycKj2);
                }
                float f4 = f2 / JYycKj;
                float f5 = f3 / JYycKj2;
                float f6 = 1.0f;
                float UI_f7 = 1.0f / (f4 * f5);
                int i13 = 0;
                while (i13 < JYycKj2) {
                    int i14 = 0;
                    while (i14 < JYycKj) {
                        float f8 = i14 * f4;
                        int i15 = i14 + 1;
                        float Ads_f9 = f6;
                        float f10 = i15 * f4;
                        float f11 = i13 * f5;
                        float f12 = (i13 + 1) * f5;
                        float f13 = UI_f7;
                        int i16 = (int) f11;
                        float f14 = f5;
                        int[] iArr3 = iArr;
                        int ceil = (int) Math.ceil(f12);
                        if (ceil > i2) {
                            ceil = i2;
                        }
                        float f15 = TimelineKeyframeEngine.ezDzCv6;
                        float f16 = 0.0f;
                        float f17 = 0.0f;
                        while (i16 < ceil) {
                            int i17 = i2;
                            float f18 = i16;
                            int i18 = i16;
                            float min2 = Math.min(f12, f18 + Ads_f9) - Math.max(f11, f18);
                            int i19 = (int) f8;
                            int ceil2 = (int) Math.ceil(f10);
                            if (ceil2 > i4) {
                                ceil2 = i4;
                            }
                            int i20 = i19;
                            while (i20 < ceil2) {
                                int DataModel_i21 = ceil2;
                                float f19 = i20;
                                int i22 = i20;
                                float min3 = (Math.min(f10, f19 + Ads_f9) - Math.max(f8, f19)) * min2;
                                int i23 = iArr3[(i18 * i4) + i22];
                                f15 += ((i23 >> 16) & 255) * min3;
                                f16 = (((i23 >> 8) & 255) * min3) + f16;
                                f17 = ((i23 & 255) * min3) + f17;
                                i20 = i22 + 1;
                                ceil2 = DataModel_i21;
                                i4 = i4;
                            }
                            i16 = i18 + 1;
                            i2 = i17;
                        }
                        iArr2[(i13 * JYycKj) + i14] = (EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(f15 * f13), 0, 255) << 16) | (EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(f16 * f13), 0, 255) << 8) | EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(f17 * f13), 0, 255);
                        f6 = Ads_f9;
                        c = 255;
                        i14 = i15;
                        UI_f7 = f13;
                        iArr = iArr3;
                        f5 = f14;
                        i2 = i2;
                        i4 = i4;
                    }
                    i13++;
                    f5 = f5;
                    i4 = i4;
                }
                return new XaeDjnlqw(iArr2, JYycKj, JYycKj2);
            }
        }
        return xaeDjnlqw;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00ed -> B:10:0x00f2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(Graphics_uIY5Upc uiy5upc, MpAp3zo mpAp3zo, long j, boolean Ads_z, ZoQjxgQI zoQjxgQI) {
        qMtvE qmtve;
        int i;
        long j2;
        boolean z2;
        qMtvE qmtve2;
        MpAp3zo mpAp3zo2;
        long j3;
        long j4;
        DataModel_EyVXRY eyVXRY;
        DataModel_EyVXRY eyVXRY2;
        LinkedHashMap linkedHashMap;
        long j5;
        qMtvE qmtve3;
        DataModel_EyVXRY eyVXRY3;
        boolean z3;
        Object l844Z;
        cHVQD chvqd;
        LinkedHashMap linkedHashMap2 = uiy5upc.UgSSdblux;
        if (zoQjxgQI instanceof qMtvE) {
            qmtve = (qMtvE) zoQjxgQI;
            int i2 = qmtve.rj2oTU;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qmtve.rj2oTU = i2 - Integer.MIN_VALUE;
                Object obj = qmtve.VqSO4Lt;
                i = qmtve.rj2oTU;
                if (i == 0) {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j6 = qmtve.wZgCypW;
                    long j7 = qmtve.LyrUgTu;
                    boolean Ads_z4 = qmtve.K9OlLG;
                    long j8 = qmtve.yzolvGg;
                    DataModel_TXEfk3 tXEfk3 = qmtve.ETXmI;
                    DataModel_EyVXRY eyVXRY4 = qmtve.QVd7WzeM;
                    DataModel_EyVXRY eyVXRY5 = qmtve.AAWjF6fH;
                    MpAp3zo mpAp3zo3 = qmtve.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    z3 = Ads_z4;
                    linkedHashMap = linkedHashMap2;
                    DataModel_TXEfk3 tXEfk32 = tXEfk3;
                    qmtve3 = qmtve;
                    j5 = j8;
                    eyVXRY = eyVXRY4;
                    eyVXRY3 = eyVXRY5;
                    mpAp3zo2 = mpAp3zo3;
                    if (!tXEfk32.ADIKda) {
                        throw new PTAhI();
                    }
                    if (eyVXRY3.ADIKda == null) {
                        long j9 = mpAp3zo2.ul9uLJUM;
                        if (j6 != j9) {
                            j4 = Math.min(j7 * 2, j5 - j9);
                            j3 = j5;
                            eyVXRY2 = eyVXRY3;
                            linkedHashMap2 = linkedHashMap;
                            z2 = z3;
                            qmtve2 = qmtve3;
                            long max = Math.max(mpAp3zo2.ul9uLJUM, j3 - j4);
                            DataModel_EyVXRY eyVXRY6 = new DataModel_EyVXRY();
                            DataModel_TXEfk3 tXEfk33 = new DataModel_TXEfk3();
                            String str = mpAp3zo2.f6rOkeW;
                            linkedHashMap = linkedHashMap2;
                            long j10 = mpAp3zo2.l844Z;
                            xEkD7CmO xekd7cmo = new xEkD7CmO(uiy5upc, mpAp3zo2, j3, eyVXRY6, eyVXRY2, tXEfk33, eyVXRY, null);
                            DataModel_EyVXRY eyVXRY7 = eyVXRY2;
                            MpAp3zo mpAp3zo4 = mpAp3zo2;
                            long j11 = j3;
                            DataModel_EyVXRY eyVXRY8 = eyVXRY;
                            qmtve2.ADIKda = mpAp3zo4;
                            qmtve2.AAWjF6fH = eyVXRY7;
                            qmtve2.QVd7WzeM = eyVXRY8;
                            qmtve2.ETXmI = tXEfk33;
                            qmtve2.yzolvGg = j11;
                            boolean z5 = z2;
                            qmtve2.K9OlLG = z5;
                            qmtve2.LyrUgTu = j4;
                            qmtve2.wZgCypW = max;
                            qmtve2.rj2oTU = 1;
                            j5 = j11;
                            qmtve3 = qmtve2;
                            eyVXRY3 = eyVXRY7;
                            z3 = z5;
                            l844Z = uiy5upc.l844Z(str, max, j10, xekd7cmo, qmtve3);
                            chvqd = cHVQD.ADIKda;
                            if (l844Z != chvqd) {
                                return chvqd;
                            }
                            j6 = max;
                            tXEfk32 = tXEfk33;
                            eyVXRY = eyVXRY8;
                            mpAp3zo2 = mpAp3zo4;
                            j7 = j4;
                            if (!tXEfk32.ADIKda) {
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap3 = linkedHashMap;
                    linkedHashMap3.put(new Long(j5), new DataModel_yluye(eyVXRY3.ADIKda, eyVXRY.ADIKda));
                    while (linkedHashMap3.size() > 8) {
                        Set keySet = linkedHashMap3.keySet();
                        keySet.getClass();
                        linkedHashMap3.remove(BVWVeKmIb.vMWSEP5G(keySet));
                    }
                    return z3 ? (Long) eyVXRY3.ADIKda : (Long) eyVXRY.ADIKda;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (EffectDef_kpF3wsvz.efpUr(uiy5upc.whjgU, mpAp3zo.f6rOkeW)) {
                    j2 = j;
                    DataModel_yluye yluyeVar = (DataModel_yluye) linkedHashMap2.get(new Long(j2));
                    if (yluyeVar != null) {
                        return Ads_z ? (Long) yluyeVar.ADIKda : (Long) yluyeVar.AAWjF6fH;
                    }
                } else {
                    j2 = j;
                }
                DataModel_EyVXRY eyVXRY9 = new DataModel_EyVXRY();
                z2 = Ads_z;
                qmtve2 = qmtve;
                mpAp3zo2 = mpAp3zo;
                j3 = j2;
                j4 = 200000;
                eyVXRY = new DataModel_EyVXRY();
                eyVXRY2 = eyVXRY9;
                long max2 = Math.max(mpAp3zo2.ul9uLJUM, j3 - j4);
                DataModel_EyVXRY eyVXRY62 = new DataModel_EyVXRY();
                DataModel_TXEfk3 tXEfk332 = new DataModel_TXEfk3();
                String str2 = mpAp3zo2.f6rOkeW;
                linkedHashMap = linkedHashMap2;
                long j102 = mpAp3zo2.l844Z;
                xEkD7CmO xekd7cmo2 = new xEkD7CmO(uiy5upc, mpAp3zo2, j3, eyVXRY62, eyVXRY2, tXEfk332, eyVXRY, null);
                DataModel_EyVXRY eyVXRY72 = eyVXRY2;
                MpAp3zo mpAp3zo42 = mpAp3zo2;
                long j112 = j3;
                DataModel_EyVXRY eyVXRY82 = eyVXRY;
                qmtve2.ADIKda = mpAp3zo42;
                qmtve2.AAWjF6fH = eyVXRY72;
                qmtve2.QVd7WzeM = eyVXRY82;
                qmtve2.ETXmI = tXEfk332;
                qmtve2.yzolvGg = j112;
                boolean z52 = z2;
                qmtve2.K9OlLG = z52;
                qmtve2.LyrUgTu = j4;
                qmtve2.wZgCypW = max2;
                qmtve2.rj2oTU = 1;
                j5 = j112;
                qmtve3 = qmtve2;
                eyVXRY3 = eyVXRY72;
                z3 = z52;
                l844Z = uiy5upc.l844Z(str2, max2, j102, xekd7cmo2, qmtve3);
                chvqd = cHVQD.ADIKda;
                if (l844Z != chvqd) {
                }
            }
        }
        qmtve = new qMtvE(uiy5upc, zoQjxgQI);
        Object obj2 = qmtve.VqSO4Lt;
        i = qmtve.rj2oTU;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object whjgU(Graphics_uIY5Upc uiy5upc, MpAp3zo mpAp3zo, ePIJk3pl epijk3pl, long j, ZoQjxgQI zoQjxgQI) {
        uhzrq1CS uhzrq1cs;
        int i;
        byte[] f6rOkeW;
        byte[] bArr;
        if (zoQjxgQI instanceof uhzrq1CS) {
            uhzrq1cs = (uhzrq1CS) zoQjxgQI;
            int i2 = uhzrq1cs.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uhzrq1cs.yzolvGg = i2 - Integer.MIN_VALUE;
                Object obj = uhzrq1cs.QVd7WzeM;
                i = uhzrq1cs.yzolvGg;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (epijk3pl != null && epijk3pl.ezDzCv6(j) >= 0) {
                        uhzrq1cs.ADIKda = epijk3pl;
                        uhzrq1cs.AAWjF6fH = j;
                        uhzrq1cs.yzolvGg = 1;
                        obj = uiy5upc.UgSSdblux(mpAp3zo, j, uhzrq1cs);
                        Object obj2 = cHVQD.ADIKda;
                        if (obj == obj2) {
                            return obj2;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = uhzrq1cs.AAWjF6fH;
                epijk3pl = uhzrq1cs.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                XaeDjnlqw xaeDjnlqw = (XaeDjnlqw) obj;
                XaeDjnlqw ezDzCv6 = ezDzCv6(xaeDjnlqw);
                int ezDzCv62 = epijk3pl.ezDzCv6(j);
                int i3 = epijk3pl.whjgU;
                f6rOkeW = epijk3pl.f6rOkeW(ezDzCv62, null);
                if (f6rOkeW != null) {
                    int i4 = epijk3pl.f6rOkeW;
                    int i5 = xaeDjnlqw.f6rOkeW;
                    if (i4 == i5 && i3 == xaeDjnlqw.whjgU) {
                        bArr = f6rOkeW;
                    } else {
                        int i6 = xaeDjnlqw.whjgU;
                        bArr = new byte[i5 * i6];
                        EffectDef_b7ZaW2Sr.QVd7WzeM(f6rOkeW, i4, epijk3pl.whjgU, bArr, i5, i6);
                    }
                    float[] UgSSdblux = EffectDef_AzTh91e.UgSSdblux(f6rOkeW, epijk3pl.f6rOkeW, i3, ezDzCv6.f6rOkeW, ezDzCv6.whjgU);
                    byjmRN byjmrn = VIVzxCgmI.f6rOkeW;
                    QaVInR qaVInR = (QaVInR) ezDzCv6.ul9uLJUM.getValue();
                    qaVInR.getClass();
                    return new vAoclda6(ezDzCv6, UgSSdblux, bArr, new gUgBW1mY(qaVInR.f6rOkeW()));
                }
                return null;
            }
        }
        uhzrq1cs = new uhzrq1CS(uiy5upc, zoQjxgQI);
        Object obj3 = uhzrq1cs.QVd7WzeM;
        i = uhzrq1cs.yzolvGg;
        if (i != 0) {
        }
        XaeDjnlqw xaeDjnlqw2 = (XaeDjnlqw) obj3;
        XaeDjnlqw ezDzCv63 = ezDzCv6(xaeDjnlqw2);
        int ezDzCv622 = epijk3pl.ezDzCv6(j);
        int i32 = epijk3pl.whjgU;
        f6rOkeW = epijk3pl.f6rOkeW(ezDzCv622, null);
        if (f6rOkeW != null) {
        }
        return null;
    }

    public final void HFMOOd6dn(String str, XaeDjnlqw xaeDjnlqw, long j) {
        boolean efpUr = EffectDef_kpF3wsvz.efpUr(this.whjgU, str);
        LinkedHashMap linkedHashMap = this.l844Z;
        if (!efpUr) {
            linkedHashMap.clear();
            this.UgSSdblux.clear();
            this.whjgU = str;
            this.ezDzCv6 = null;
            this.ul9uLJUM = null;
        }
        linkedHashMap.remove(Long.valueOf(j));
        linkedHashMap.put(Long.valueOf(j), xaeDjnlqw);
        while (linkedHashMap.size() > 3) {
            Set keySet = linkedHashMap.keySet();
            keySet.getClass();
            linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object UgSSdblux(MpAp3zo mpAp3zo, long j, ZoQjxgQI zoQjxgQI) {
        jLzI1Hx jlzi1hx;
        int i;
        DataModel_EyVXRY eyVXRY;
        XaeDjnlqw xaeDjnlqw;
        if (zoQjxgQI instanceof jLzI1Hx) {
            jlzi1hx = (jLzI1Hx) zoQjxgQI;
            int i2 = jlzi1hx.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jlzi1hx.ETXmI = i2 - Integer.MIN_VALUE;
                jLzI1Hx jlzi1hx2 = jlzi1hx;
                Object obj = jlzi1hx2.AAWjF6fH;
                i = jlzi1hx2.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (EffectDef_kpF3wsvz.efpUr(this.whjgU, mpAp3zo.f6rOkeW)) {
                        XaeDjnlqw xaeDjnlqw2 = (XaeDjnlqw) this.l844Z.get(new Long(j));
                        if (xaeDjnlqw2 != null) {
                            return xaeDjnlqw2;
                        }
                    }
                    DataModel_EyVXRY eyVXRY2 = new DataModel_EyVXRY();
                    String str = mpAp3zo.f6rOkeW;
                    GDlMcAC pc0w88 = new PC0W88(j, this, mpAp3zo, eyVXRY2, (Skjdi) null);
                    jlzi1hx2.ADIKda = eyVXRY2;
                    jlzi1hx2.ETXmI = 1;
                    Object l844Z = l844Z(str, j, j, pc0w88, jlzi1hx2);
                    Object obj2 = cHVQD.ADIKda;
                    if (l844Z == obj2) {
                        return obj2;
                    }
                    eyVXRY = eyVXRY2;
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    eyVXRY = jlzi1hx2.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                xaeDjnlqw = (XaeDjnlqw) eyVXRY.ADIKda;
                if (xaeDjnlqw == null) {
                    return xaeDjnlqw;
                }
                throw new PTAhI();
            }
        }
        jlzi1hx = new jLzI1Hx(this, zoQjxgQI);
        jLzI1Hx jlzi1hx22 = jlzi1hx;
        Object obj3 = jlzi1hx22.AAWjF6fH;
        i = jlzi1hx22.ETXmI;
        if (i != 0) {
        }
        xaeDjnlqw = (XaeDjnlqw) eyVXRY.ADIKda;
        if (xaeDjnlqw == null) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|8|(1:(1:11)(2:20|21))(4:22|23|24|(1:26))|12|(2:14|15)(2:17|18)))|28|6|7|8|(0)(0)|12|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l844Z(String str, long j, long j2, GDlMcAC gDlMcAC, ZoQjxgQI zoQjxgQI) {
        qmxdPMc3 qmxdpmc3;
        int i;
        boolean Ads_z;
        if (zoQjxgQI instanceof qmxdPMc3) {
            qmxdpmc3 = (qmxdPMc3) zoQjxgQI;
            int i2 = qmxdpmc3.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qmxdpmc3.QVd7WzeM = i2 - Integer.MIN_VALUE;
                qmxdPMc3 qmxdpmc32 = qmxdpmc3;
                Object obj = qmxdpmc32.ADIKda;
                i = qmxdpmc32.QVd7WzeM;
                Ads_z = true;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    qmxdpmc32.QVd7WzeM = 1;
                    obj = Graphics_k91.nccOKIk2y.kYyJL6z(str, j, j2, new YhfZh(1280), gDlMcAC, qmxdpmc32);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Ads_z = ((Boolean) obj).booleanValue();
                if (Ads_z) {
                    throw new PTAhI();
                }
                return RHta768t.f6rOkeW;
            }
        }
        qmxdpmc3 = new qmxdPMc3(this, zoQjxgQI);
        qmxdPMc3 qmxdpmc322 = qmxdpmc3;
        Object obj2 = qmxdpmc322.ADIKda;
        i = qmxdpmc322.QVd7WzeM;
        Ads_z = true;
        if (i != 0) {
        }
        Ads_z = ((Boolean) obj2).booleanValue();
        if (Ads_z) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:258:0x0941, code lost:
    
        if (r2 == null) goto L409;
     */
    /* JADX WARN: Removed duplicated region for block: B:237:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0915 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0b6c  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0b94  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0bb4  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0bbf  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0bc1  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0bb7  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0b7d  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0982  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0960  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0858  */
    /* JADX WARN: Type inference failed for: r0v106, types: [float[], java.Ads_io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final DataModel_yluye ul9uLJUM(MpAp3zo mpAp3zo, EXaioM eXaioM, XaeDjnlqw xaeDjnlqw, long j, vAoclda6 vaoclda6, float[] fArr) {
        int i;
        int i2;
        float f;
        ArrayList arrayList;
        byte[] bArr;
        float f2;
        gUgBW1mY gugbw1my;
        Graphics_Hew5naon hew5naon;
        float[] fArr2;
        HxsXtpw4 hxsXtpw4;
        float[] fArr3;
        float[] fArr4;
        Graphics_uIY5Upc uiy5upc;
        int i3;
        int i4;
        int i5;
        float f3;
        float[] fArr5;
        Bitmap bitmap;
        float[] fArr6;
        Object qTFpCLH;
        float f4;
        byte[] bArr2;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        float f5;
        e6dch e6dchVar;
        float[] fArr7;
        float[] fArr8;
        byte[] bArr3;
        int length;
        int i10;
        int i11;
        int[] iArr;
        int[] iArr2;
        float floatValue;
        float floatValue2;
        gUgBW1mY gugbw1my2;
        gUgBW1mY gugbw1my3;
        float[] fArr9;
        float[] fArr10;
        XaeDjnlqw ezDzCv6 = ezDzCv6(xaeDjnlqw);
        int i12 = ezDzCv6.whjgU;
        int i13 = ezDzCv6.f6rOkeW;
        int[] iArr3 = ezDzCv6.ezDzCv6;
        int i14 = ezDzCv6.f6rOkeW;
        int i15 = ezDzCv6.whjgU;
        ArrayList UgSSdblux = eXaioM.UgSSdblux(j);
        byte[] O6GpiiET = PoseTrack_hIZMnwM.O6GpiiET(UgSSdblux, mpAp3zo, i14, i15);
        float f6 = mpAp3zo.ezDzCv6;
        float UI_f7 = mpAp3zo.whjgU;
        byjmRN byjmrn = VIVzxCgmI.f6rOkeW;
        QaVInR qaVInR = (QaVInR) ezDzCv6.ul9uLJUM.getValue();
        qaVInR.getClass();
        gUgBW1mY gugbw1my4 = new gUgBW1mY(qaVInR.f6rOkeW());
        float f8 = 1.0f;
        if (vaoclda6 != null) {
            gUgBW1mY gugbw1my5 = vaoclda6.ul9uLJUM;
            float[] fArr11 = vaoclda6.whjgU;
            int i16 = i14;
            int i17 = i15;
            int i18 = -1;
            int i19 = -1;
            int i20 = 0;
            while (i20 < i15) {
                gUgBW1mY gugbw1my6 = gugbw1my5;
                float Ads_f9 = UI_f7;
                float f10 = f6;
                int DataModel_i21 = i18;
                int i22 = i16;
                int i23 = i17;
                int i24 = i19;
                for (int i25 = 0; i25 < i14; i25++) {
                    if (fArr11[(i20 * i14) + i25] > 0.02f) {
                        if (i25 < i22) {
                            i22 = i25;
                        }
                        if (i25 > DataModel_i21) {
                            DataModel_i21 = i25;
                        }
                        if (i20 < i23) {
                            i23 = i20;
                        }
                        if (i20 > i24) {
                            i24 = i20;
                        }
                    }
                }
                i20++;
                i18 = DataModel_i21;
                i16 = i22;
                i17 = i23;
                i19 = i24;
                gugbw1my5 = gugbw1my6;
                UI_f7 = Ads_f9;
                f6 = f10;
            }
            gUgBW1mY gugbw1my7 = gugbw1my5;
            f = UI_f7;
            f2 = f6;
            if (i18 < 0) {
                iArr = null;
            } else {
                int max = Math.max(i14, i15) / 8;
                if (max < 32) {
                    max = 32;
                }
                int i26 = i16 - max;
                if (i26 < 0) {
                    i26 = 0;
                }
                int i27 = i17 - max;
                if (i27 < 0) {
                    i27 = 0;
                }
                int i28 = i18 + max;
                int i29 = i14 - 1;
                if (i28 > i29) {
                    i28 = i29;
                }
                int i30 = i19 + max;
                int i31 = i15 - 1;
                if (i30 > i31) {
                    i30 = i31;
                }
                iArr = new int[]{i26, i27, i28, i30};
            }
            int i32 = (i14 + 1) / 2;
            int i33 = (i15 + 1) / 2;
            if (iArr != null) {
                iArr2 = new int[4];
                for (int i34 = 0; i34 < 4; i34++) {
                    iArr2[i34] = iArr[i34] / 2;
                }
            } else {
                iArr2 = null;
            }
            int i35 = ((i32 + 3) / 4) + 1;
            int i36 = ((i33 + 3) / 4) + 1;
            int i37 = i35 * i36;
            int[] iArr4 = iArr2;
            float[] fArr12 = new float[i37];
            float[] fArr13 = new float[i37];
            boolean[] zArr = new boolean[i37];
            bArr = O6GpiiET;
            float[] fArr14 = new float[i37];
            i = i12;
            i2 = i13;
            h3kLAdYFg h3kladyfg = new h3kLAdYFg(VIVzxCgmI.f6rOkeW);
            float[] fArr15 = new float[2];
            float[] fArr16 = new float[2];
            int i38 = 0;
            while (i38 < i36) {
                float[] fArr17 = fArr16;
                int i39 = 0;
                while (i39 < i35) {
                    int i40 = i39;
                    int i41 = i40 * 4;
                    int i42 = i38;
                    int i43 = i32 - 1;
                    if (i41 > i43) {
                        i41 = i43;
                    }
                    float f11 = i41;
                    int i44 = i42 * 4;
                    int i45 = i33 - 1;
                    if (i44 > i45) {
                        i44 = i45;
                    }
                    float f12 = i44;
                    if (iArr4 == null || (f11 >= iArr4[0] && f12 >= iArr4[1] && f11 <= iArr4[2] && f12 <= iArr4[3])) {
                        gugbw1my2 = gugbw1my7;
                        float[] fArr18 = fArr15;
                        if (h3kladyfg.ul9uLJUM(gugbw1my4, gugbw1my2, f11, f12, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, fArr15)) {
                            float f13 = fArr18[0];
                            float f14 = fArr18[1];
                            gUgBW1mY gugbw1my8 = gugbw1my4;
                            fArr9 = fArr17;
                            boolean ul9uLJUM = h3kladyfg.ul9uLJUM(gugbw1my2, gugbw1my8, f13, f14, f11 - f13, f12 - f14, fArr9);
                            gugbw1my3 = gugbw1my8;
                            gugbw1my2 = gugbw1my2;
                            if (ul9uLJUM) {
                                float f15 = fArr9[0] - f11;
                                float f16 = fArr9[1] - f12;
                                float f17 = (f16 * f16) + (f15 * f15);
                                if (f17 <= 1.44f) {
                                    int i46 = (i42 * i35) + i40;
                                    fArr12[i46] = fArr18[0] - f11;
                                    fArr13[i46] = fArr18[1] - f12;
                                    zArr[i46] = true;
                                    float f18 = f8 - (f17 / 1.44f);
                                    fArr10 = fArr18;
                                    fArr14[i46] = EffectDef_p54LN8d.j8bBm6Bc(f18, TimelineKeyframeEngine.ezDzCv6, f8);
                                }
                            }
                        } else {
                            gugbw1my3 = gugbw1my4;
                            fArr9 = fArr17;
                        }
                        fArr10 = fArr18;
                    } else {
                        gugbw1my3 = gugbw1my4;
                        gugbw1my2 = gugbw1my7;
                        fArr10 = fArr15;
                        fArr9 = fArr17;
                    }
                    i39 = i40 + 1;
                    gugbw1my7 = gugbw1my2;
                    fArr17 = fArr9;
                    i38 = i42;
                    f8 = 1.0f;
                    fArr15 = fArr10;
                    gugbw1my4 = gugbw1my3;
                }
                i38++;
                fArr16 = fArr17;
                f8 = 1.0f;
                fArr15 = fArr15;
                gugbw1my4 = gugbw1my4;
            }
            gugbw1my = gugbw1my4;
            arrayList = UgSSdblux;
            yLL1s yll1s = new yLL1s(0, i37 - 1, 1);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = yll1s.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                Object next = vga4y9fVar.next();
                if (zArr[((Number) next).intValue()]) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
            int i47 = 0;
            for (int size = arrayList2.size(); i47 < size; size = size) {
                Object obj = arrayList2.get(i47);
                i47++;
                arrayList3.add(Float.valueOf(fArr12[((Number) obj).intValue()]));
            }
            if (arrayList3.isEmpty()) {
                floatValue = TimelineKeyframeEngine.ezDzCv6;
            } else {
                List kpJ6UDC = BVWVeKmIb.kpJ6UDC(arrayList3);
                floatValue = ((Number) kpJ6UDC.get(kpJ6UDC.size() / 2)).floatValue();
            }
            float f19 = floatValue;
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
            int i48 = 0;
            for (int size2 = arrayList2.size(); i48 < size2; size2 = size2) {
                Object obj2 = arrayList2.get(i48);
                i48++;
                arrayList4.add(Float.valueOf(fArr13[((Number) obj2).intValue()]));
            }
            if (arrayList4.isEmpty()) {
                floatValue2 = TimelineKeyframeEngine.ezDzCv6;
            } else {
                List kpJ6UDC2 = BVWVeKmIb.kpJ6UDC(arrayList4);
                floatValue2 = ((Number) kpJ6UDC2.get(kpJ6UDC2.size() / 2)).floatValue();
            }
            boolean[] copyOf = Arrays.copyOf(zArr, i37);
            int i49 = 0;
            while (i49 < 6) {
                boolean[] copyOf2 = Arrays.copyOf(copyOf, copyOf.length);
                for (int i50 = 0; i50 < i36; i50++) {
                    int DataModel_i51 = 0;
                    while (DataModel_i51 < i35) {
                        int UI_i52 = (i50 * i35) + DataModel_i51;
                        float f20 = floatValue2;
                        int i53 = i49;
                        boolean[] zArr2 = copyOf2;
                        if (!copyOf[UI_i52]) {
                            int i54 = -1;
                            int i55 = 0;
                            float f21 = TimelineKeyframeEngine.ezDzCv6;
                            float f22 = TimelineKeyframeEngine.ezDzCv6;
                            while (true) {
                                if (i54 >= 2) {
                                    break;
                                }
                                int i56 = i55;
                                int i57 = -1;
                                for (int i58 = 2; i57 < i58; i58 = 2) {
                                    int i59 = DataModel_i51 + i57;
                                    int i60 = i57;
                                    int i61 = i50 + i54;
                                    if (i59 >= 0 && i61 >= 0 && i59 < i35 && i61 < i36) {
                                        int i62 = (i61 * i35) + i59;
                                        if (copyOf[i62]) {
                                            f21 += fArr12[i62];
                                            f22 += fArr13[i62];
                                            i56++;
                                        }
                                    }
                                    i57 = i60 + 1;
                                }
                                i54++;
                                i55 = i56;
                            }
                            if (i55 > 0) {
                                float f23 = i55;
                                fArr12[UI_i52] = f21 / f23;
                                fArr13[UI_i52] = f22 / f23;
                                zArr2[UI_i52] = true;
                            }
                        }
                        DataModel_i51++;
                        floatValue2 = f20;
                        i49 = i53;
                        copyOf2 = zArr2;
                    }
                }
                i49++;
                copyOf = copyOf2;
            }
            float f24 = floatValue2;
            int length2 = copyOf.length;
            for (int i63 = 0; i63 < length2; i63++) {
                if (!copyOf[i63]) {
                    fArr12[i63] = f19;
                    fArr13[i63] = f24;
                }
            }
            int i64 = i32 * i33;
            float[] fArr19 = new float[i64];
            float[] fArr20 = new float[i64];
            float[] fArr21 = new float[i64];
            for (int i65 = 0; i65 < i33; i65++) {
                int i66 = 0;
                while (i66 < i32) {
                    int i67 = (i65 * i32) + i66;
                    float f25 = i66 / 4.0f;
                    int i68 = i66;
                    float f26 = i65 / 4.0f;
                    fArr19[i67] = Timeline_lEaEuxc.K9OlLG(fArr12, i35, i36, f25, f26);
                    fArr20[i67] = Timeline_lEaEuxc.K9OlLG(fArr13, i35, i36, f25, f26);
                    fArr21[i67] = Timeline_lEaEuxc.K9OlLG(fArr14, i35, i36, f25, f26);
                    i66 = i68 + 1;
                }
            }
            int i69 = i14 * i15;
            float[] fArr22 = new float[i69];
            float[] fArr23 = new float[i69];
            ?? r0 = new float[i69];
            for (int i70 = 0; i70 < i15; i70++) {
                for (int i71 = 0; i71 < i14; i71++) {
                    int i72 = (i70 * i14) + i71;
                    float f27 = ((i71 + 0.5f) / 2.0f) - 0.5f;
                    float f28 = ((i70 + 0.5f) / 2.0f) - 0.5f;
                    fArr22[i72] = Timeline_lEaEuxc.K9OlLG(fArr19, i32, i33, f27, f28) * 2.0f;
                    fArr23[i72] = Timeline_lEaEuxc.K9OlLG(fArr20, i32, i33, f27, f28) * 2.0f;
                    r0[i72] = Timeline_lEaEuxc.K9OlLG(fArr21, i32, i33, f27, f28);
                }
            }
            hew5naon = new Graphics_Hew5naon();
            hew5naon.ADIKda = i14;
            hew5naon.AAWjF6fH = i15;
            hew5naon.QVd7WzeM = fArr22;
            hew5naon.ETXmI = fArr23;
            hew5naon.yzolvGg = r0;
        } else {
            i = i12;
            i2 = i13;
            f = UI_f7;
            arrayList = UgSSdblux;
            bArr = O6GpiiET;
            f2 = f6;
            gugbw1my = gugbw1my4;
            hew5naon = null;
        }
        if (hew5naon != null) {
            float[] fArr24 = (float[]) hew5naon.ETXmI;
            float[] fArr25 = (float[]) hew5naon.QVd7WzeM;
            for (int i73 = 0; i73 < i15; i73++) {
                for (int i74 = 0; i74 < i14; i74++) {
                    int i75 = (i73 * i14) + i74;
                    float abs = Math.abs(fArr24[i75]) + Math.abs(fArr25[i75]);
                    int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) (i74 + fArr25[i75] + 0.5f), 0, i14 - 1);
                    int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) (i73 + fArr24[i75] + 0.5f), 0, i15 - 1);
                    int[] iArr5 = e6dch.l844Z;
                    int i76 = iArr3[i75];
                    vaoclda6.getClass();
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(1.0f - (PoseTrack_SidGeT8.pCMOplmOO(i76, vaoclda6.f6rOkeW.ezDzCv6[(Nz1TwXGk2 * i14) + Nz1TwXGk]) / 0.04f), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    float[] fArr26 = (float[]) hew5naon.yzolvGg;
                    float f29 = fArr26[i75] * j8bBm6Bc;
                    fArr26[i75] = f29;
                    if (abs <= 1.0f) {
                        fArr26[i75] = Math.max(f29, j8bBm6Bc * j8bBm6Bc);
                    }
                }
            }
        }
        if (hew5naon != null) {
            vaoclda6.getClass();
            float[] fArr27 = vaoclda6.whjgU;
            int i77 = hew5naon.ADIKda;
            int i78 = hew5naon.AAWjF6fH;
            float[] fArr28 = new float[i77 * i78];
            for (int i79 = 0; i79 < i78; i79++) {
                for (int i80 = 0; i80 < i77; i80++) {
                    int i81 = (i79 * i77) + i80;
                    fArr28[i81] = Timeline_lEaEuxc.K9OlLG(fArr27, i14, i15, i80 + ((float[]) hew5naon.QVd7WzeM)[i81], i79 + ((float[]) hew5naon.ETXmI)[i81]);
                }
            }
            fArr2 = fArr28;
        } else {
            fArr2 = fArr;
        }
        if (vaoclda6 != null) {
            XaeDjnlqw xaeDjnlqw2 = vaoclda6.f6rOkeW;
            int i82 = i14 * i15;
            boolean[] zArr3 = new boolean[i82];
            for (int i83 = 0; i83 < i82; i83++) {
                zArr3[i83] = vaoclda6.whjgU[i83] >= 0.5f;
            }
            HxsXtpw4 hxsXtpw42 = new HxsXtpw4();
            int i84 = xaeDjnlqw2.f6rOkeW * xaeDjnlqw2.whjgU;
            for (int i85 = 0; i85 < i84; i85 += 2) {
                hxsXtpw42.f6rOkeW(1.0f, xaeDjnlqw2.ezDzCv6[i85], zArr3[i85]);
            }
            hxsXtpw4 = hxsXtpw42;
        } else {
            hxsXtpw4 = null;
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList.size();
        int i86 = 0;
        while (i86 < size3) {
            ArrayList arrayList6 = arrayList;
            Object obj3 = arrayList6.get(i86);
            i86++;
            if (((uheUD) obj3).whjgU) {
                arrayList5.add(obj3);
            }
            arrayList = arrayList6;
        }
        ArrayList arrayList7 = arrayList;
        if (arrayList5.isEmpty()) {
            if (fArr2 != null) {
                e6dch e6dchVar2 = new e6dch(i14, i15);
                int i87 = i14 * i15;
                byte[] bArr4 = new byte[i87];
                for (int i88 = 0; i88 < i87; i88++) {
                    bArr4[i88] = fArr2[i88] < 0.5f ? (byte) 1 : (byte) 0;
                }
                int i89 = e6dchVar2.ezDzCv6;
                float[] fArr29 = new float[i89];
                for (int i90 = 0; i90 < i89; i90++) {
                    fArr29[i90] = bArr4[i90] == 1 ? TimelineKeyframeEngine.ezDzCv6 : 1.0E9f;
                }
                e6dchVar2.ezDzCv6(fArr29);
                int i91 = i14;
                int i92 = i15;
                int i93 = -1;
                int i94 = -1;
                for (int i95 = 0; i95 < i15; i95++) {
                    for (int i96 = 0; i96 < i14; i96++) {
                        if (fArr2[(i95 * i14) + i96] >= 0.5f) {
                            if (i96 < i91) {
                                i91 = i96;
                            }
                            if (i96 > i93) {
                                i93 = i96;
                            }
                            if (i95 < i92) {
                                i92 = i95;
                            }
                            if (i95 > i94) {
                                i94 = i95;
                            }
                        }
                    }
                }
                if (i93 < 0) {
                    fArr3 = new float[0];
                } else {
                    ArrayList arrayList8 = new ArrayList();
                    int i97 = 3;
                    int i98 = 0;
                    while (i98 < i97) {
                        int i99 = 0;
                        while (i99 < i97) {
                            int i100 = (i93 - i91) + 1;
                            int ezDzCv62 = x81uH1X.ezDzCv6(i100, i99, i97, i91);
                            i99++;
                            int ezDzCv63 = x81uH1X.ezDzCv6(i100, i99, i97, i91);
                            int i101 = i93;
                            int i102 = (i94 - i92) + 1;
                            int ezDzCv64 = x81uH1X.ezDzCv6(i102, i98, i97, i92);
                            int i103 = (((i98 + 1) * i102) / 3) + i92;
                            float f30 = 3.0f;
                            int i104 = i91;
                            int i105 = ezDzCv64;
                            int i106 = -1;
                            int i107 = -1;
                            while (i105 < i103) {
                                int i108 = i103;
                                for (int i109 = ezDzCv62; i109 < ezDzCv63; i109++) {
                                    float f31 = fArr29[(i105 * i14) + i109];
                                    if (f31 > f30) {
                                        i106 = i109;
                                        i107 = i105;
                                        f30 = f31;
                                    }
                                }
                                i105++;
                                i103 = i108;
                            }
                            if (i106 >= 0) {
                                arrayList8.add(new DataModel_ghIqyIBc(Float.valueOf(f30), Integer.valueOf(i106), Integer.valueOf(i107)));
                            }
                            i91 = i104;
                            i93 = i101;
                            i97 = 3;
                        }
                        i98++;
                        i97 = 3;
                    }
                    int size4 = BVWVeKmIb.tDwmhV29(BVWVeKmIb.pKfbhz1(arrayList8, new sYPHYbc(13)), 8).size() * 2;
                    fArr4 = new float[size4];
                    for (int i110 = 0; i110 < size4; i110++) {
                        fArr4[i110] = ((Number) (i110 % 2 == 0 ? ((DataModel_ghIqyIBc) r0.get(i110 / 2)).AAWjF6fH : ((DataModel_ghIqyIBc) r0.get(i110 / 2)).QVd7WzeM)).intValue();
                    }
                }
            } else {
                fArr3 = new float[0];
            }
            fArr4 = fArr3;
        } else {
            float f32 = i14 / f;
            float f33 = i15 / f2;
            ArrayList arrayList9 = new ArrayList();
            float sqrt = ((float) Math.sqrt((i15 * i15) + (i14 * i14))) / 40.0f;
            int size5 = arrayList5.size();
            int i111 = 0;
            while (i111 < size5) {
                Object obj4 = arrayList5.get(i111);
                i111++;
                uheUD uheud = (uheUD) obj4;
                float[] fArr30 = uheud.ul9uLJUM;
                float[] fArr31 = uheud.l844Z;
                int min = Math.min(fArr30.length, fArr31.length);
                float f34 = Float.NaN;
                ArrayList arrayList10 = arrayList5;
                float f35 = Float.NaN;
                while (i11 < min) {
                    int i112 = i11;
                    float f36 = uheud.ul9uLJUM[i112] * f32;
                    float f37 = fArr31[i112] * f33;
                    if (!Float.isNaN(f34)) {
                        float f38 = f36 - f34;
                        float f39 = f37 - f35;
                        i11 = (f39 * f39) + (f38 * f38) < sqrt * sqrt ? i112 + 1 : 0;
                    }
                    arrayList9.add(Float.valueOf(f36));
                    arrayList9.add(Float.valueOf(f37));
                    f34 = f36;
                    f35 = f37;
                }
                arrayList5 = arrayList10;
            }
            fArr3 = BVWVeKmIb.yAWRFT8N(arrayList9);
            int length3 = fArr3.length / 2;
            if (length3 > 32) {
                float[] fArr32 = new float[64];
                for (int i113 = 0; i113 < 64; i113++) {
                    fArr32[i113] = fArr3[(i113 % 2) + ((((i113 / 2) * length3) / 32) * 2)];
                }
                fArr4 = fArr32;
            }
            fArr4 = fArr3;
        }
        if (fArr4.length == 0) {
            i5 = 0;
            f3 = 0.35f;
            uiy5upc = this;
            fArr5 = null;
            i3 = i;
            i4 = i2;
        } else {
            uiy5upc = this;
            YZf6FGvH yZf6FGvH = uiy5upc.f6rOkeW;
            if (yZf6FGvH != null) {
                MLInfer_mFRjVOUR mfrjvour = (MLInfer_mFRjVOUR) yZf6FGvH;
                int length4 = fArr4.length / 2;
                if (length4 == 0) {
                    fArr6 = null;
                    i3 = i;
                    i4 = i2;
                    i5 = 0;
                    f3 = 0.35f;
                } else {
                    int i114 = i2 * i;
                    int[] iArr6 = new int[i114];
                    for (int i115 = 0; i115 < i114; i115++) {
                        iArr6[i115] = (-16777216) | iArr3[i115];
                    }
                    i3 = i;
                    i4 = i2;
                    Bitmap createBitmap = Bitmap.createBitmap(iArr6, i4, i3, Bitmap.Config.ARGB_8888);
                    createBitmap.getClass();
                    MPImage build = new BitmapImageBuilder(createBitmap).build();
                    try {
                        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, length4);
                        try {
                            ArrayList arrayList11 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
                            for (Iterator it2 = rinpGNjq6.iterator(); ((vga4y9f) it2).QVd7WzeM; it2 = it2) {
                                try {
                                    int nextInt = ((vga4y9f) it2).nextInt() * 2;
                                    f3 = 0.35f;
                                    bitmap = createBitmap;
                                    try {
                                        arrayList11.add(NormalizedKeypoint.create(EffectDef_p54LN8d.j8bBm6Bc(fArr4[nextInt] / i4, TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(fArr4[nextInt + 1] / i3, TimelineKeyframeEngine.ezDzCv6, 1.0f)));
                                        createBitmap = bitmap;
                                    } catch (Throwable unused) {
                                        i5 = 0;
                                        build.close();
                                        bitmap.recycle();
                                        fArr6 = null;
                                        if (fArr6 != null) {
                                        }
                                        fArr5 = null;
                                        if (fArr5 == null) {
                                        }
                                        if (fArr5 != null) {
                                            length = fArr5.length;
                                            while (i10 < length) {
                                            }
                                        }
                                        e6dchVar = uiy5upc.HFMOOd6dn;
                                        if (e6dchVar != null) {
                                        }
                                        e6dchVar = new e6dch(i14, i15);
                                        uiy5upc.HFMOOd6dn = e6dchVar;
                                        e6dch e6dchVar3 = e6dchVar;
                                        float f40 = arrayList7.isEmpty() ? 1.3f : 0.7f;
                                        float f41 = eXaioM.ezDzCv6;
                                        if (arrayList7.isEmpty()) {
                                        }
                                        ArrayList arrayList12 = arrayList7;
                                        bArr3 = bArr2;
                                        int i116 = i14;
                                        GLRender_lv1 HFMOOd6dn = e6dchVar3.HFMOOd6dn(new UJelvtPo(ezDzCv6, bArr3, fArr2, f40, fArr7, f4, hxsXtpw4, f41, fArr8, hew5naon != null ? (float[]) hew5naon.yzolvGg : null));
                                        float[] fArr33 = (float[]) HFMOOd6dn.AAWjF6fH;
                                        if (bArr3 != null) {
                                        }
                                        byte[] ADIKda = e6dchVar3.ADIKda(ezDzCv6, xaeDjnlqw, (boolean[]) HFMOOd6dn.QVd7WzeM, fArr33, eXaioM.ezDzCv6, arrayList12.isEmpty() ? vaoclda6 != null ? vaoclda6.ezDzCv6 : null : null, hew5naon, eXaioM.ul9uLJUM, bArr3, (PoseTrack_BwRocq) HFMOOd6dn.ETXmI);
                                        TLjlLQ tLjlLQ = new TLjlLQ(xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, j, Timeline_t78RT.O6GpiiET(ADIKda));
                                        vAoclda6 vaoclda62 = new vAoclda6(ezDzCv6, EffectDef_AzTh91e.UgSSdblux(ADIKda, xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, i116, i15), ADIKda, gugbw1my);
                                        uiy5upc.HFMOOd6dn(mpAp3zo.f6rOkeW, xaeDjnlqw, j);
                                        return new DataModel_yluye(tLjlLQ, vaoclda62);
                                    }
                                } catch (Throwable unused2) {
                                    bitmap = createBitmap;
                                    f3 = 0.35f;
                                    i5 = 0;
                                    build.close();
                                    bitmap.recycle();
                                    fArr6 = null;
                                    if (fArr6 != null) {
                                    }
                                    fArr5 = null;
                                    if (fArr5 == null) {
                                    }
                                    if (fArr5 != null) {
                                    }
                                    e6dchVar = uiy5upc.HFMOOd6dn;
                                    if (e6dchVar != null) {
                                    }
                                    e6dchVar = new e6dch(i14, i15);
                                    uiy5upc.HFMOOd6dn = e6dchVar;
                                    e6dch e6dchVar32 = e6dchVar;
                                    float f402 = arrayList7.isEmpty() ? 1.3f : 0.7f;
                                    float f412 = eXaioM.ezDzCv6;
                                    if (arrayList7.isEmpty()) {
                                    }
                                    ArrayList arrayList122 = arrayList7;
                                    bArr3 = bArr2;
                                    int i1162 = i14;
                                    GLRender_lv1 HFMOOd6dn2 = e6dchVar32.HFMOOd6dn(new UJelvtPo(ezDzCv6, bArr3, fArr2, f402, fArr7, f4, hxsXtpw4, f412, fArr8, hew5naon != null ? (float[]) hew5naon.yzolvGg : null));
                                    float[] fArr332 = (float[]) HFMOOd6dn2.AAWjF6fH;
                                    if (bArr3 != null) {
                                    }
                                    byte[] ADIKda2 = e6dchVar32.ADIKda(ezDzCv6, xaeDjnlqw, (boolean[]) HFMOOd6dn2.QVd7WzeM, fArr332, eXaioM.ezDzCv6, arrayList122.isEmpty() ? vaoclda6 != null ? vaoclda6.ezDzCv6 : null : null, hew5naon, eXaioM.ul9uLJUM, bArr3, (PoseTrack_BwRocq) HFMOOd6dn2.ETXmI);
                                    TLjlLQ tLjlLQ2 = new TLjlLQ(xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, j, Timeline_t78RT.O6GpiiET(ADIKda2));
                                    vAoclda6 vaoclda622 = new vAoclda6(ezDzCv6, EffectDef_AzTh91e.UgSSdblux(ADIKda2, xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, i1162, i15), ADIKda2, gugbw1my);
                                    uiy5upc.HFMOOd6dn(mpAp3zo.f6rOkeW, xaeDjnlqw, j);
                                    return new DataModel_yluye(tLjlLQ2, vaoclda622);
                                }
                            }
                            bitmap = createBitmap;
                            f3 = 0.35f;
                            if (arrayList11.size() == 1) {
                                fArr6 = null;
                            } else {
                                try {
                                    build.getClass();
                                    InteractiveSegmenter.RegionOfInterest create = InteractiveSegmenter.RegionOfInterest.create(arrayList11);
                                    create.getClass();
                                    qTFpCLH = mfrjvour.f6rOkeW(build, create, i4, i3);
                                } catch (Throwable th) {
                                    qTFpCLH = new DataModel_QTFpCLH(th);
                                }
                                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                    qTFpCLH = null;
                                }
                                fArr6 = (float[]) qTFpCLH;
                            }
                            if (fArr6 == null) {
                                float[] fArr34 = null;
                                for (NormalizedKeypoint normalizedKeypoint : BVWVeKmIb.tDwmhV29(arrayList11, 4)) {
                                    build.getClass();
                                    InteractiveSegmenter.RegionOfInterest create2 = InteractiveSegmenter.RegionOfInterest.create(normalizedKeypoint);
                                    create2.getClass();
                                    float[] f6rOkeW = mfrjvour.f6rOkeW(build, create2, i4, i3);
                                    if (f6rOkeW != null) {
                                        if (fArr34 == null) {
                                            fArr34 = f6rOkeW;
                                        } else {
                                            int length5 = fArr34.length;
                                            for (int i117 = 0; i117 < length5; i117++) {
                                                float f42 = f6rOkeW[i117];
                                                if (f42 > fArr34[i117]) {
                                                    fArr34[i117] = f42;
                                                }
                                            }
                                        }
                                    }
                                }
                                if (fArr34 == null) {
                                    build.close();
                                    bitmap.recycle();
                                    fArr6 = null;
                                    i5 = 0;
                                } else {
                                    fArr6 = fArr34;
                                }
                            }
                            int length6 = fArr4.length / 2;
                            int i118 = 0;
                            float f43 = TimelineKeyframeEngine.ezDzCv6;
                            while (i118 < length6) {
                                int i119 = i118 * 2;
                                float[] fArr35 = fArr4;
                                int i120 = i118;
                                i5 = 0;
                                try {
                                    f43 += fArr6[(EffectDef_p54LN8d.Nz1TwXGk((int) fArr35[i119 + 1], 0, i3 - 1) * i4) + EffectDef_p54LN8d.Nz1TwXGk((int) fArr4[i119], 0, i4 - 1)];
                                    i118 = i120 + 1;
                                    fArr4 = fArr35;
                                } catch (Throwable unused3) {
                                    build.close();
                                    bitmap.recycle();
                                    fArr6 = null;
                                    if (fArr6 != null) {
                                    }
                                    fArr5 = null;
                                    if (fArr5 == null) {
                                    }
                                    if (fArr5 != null) {
                                    }
                                    e6dchVar = uiy5upc.HFMOOd6dn;
                                    if (e6dchVar != null) {
                                    }
                                    e6dchVar = new e6dch(i14, i15);
                                    uiy5upc.HFMOOd6dn = e6dchVar;
                                    e6dch e6dchVar322 = e6dchVar;
                                    float f4022 = arrayList7.isEmpty() ? 1.3f : 0.7f;
                                    float f4122 = eXaioM.ezDzCv6;
                                    if (arrayList7.isEmpty()) {
                                    }
                                    ArrayList arrayList1222 = arrayList7;
                                    bArr3 = bArr2;
                                    int i11622 = i14;
                                    GLRender_lv1 HFMOOd6dn22 = e6dchVar322.HFMOOd6dn(new UJelvtPo(ezDzCv6, bArr3, fArr2, f4022, fArr7, f4, hxsXtpw4, f4122, fArr8, hew5naon != null ? (float[]) hew5naon.yzolvGg : null));
                                    float[] fArr3322 = (float[]) HFMOOd6dn22.AAWjF6fH;
                                    if (bArr3 != null) {
                                    }
                                    byte[] ADIKda22 = e6dchVar322.ADIKda(ezDzCv6, xaeDjnlqw, (boolean[]) HFMOOd6dn22.QVd7WzeM, fArr3322, eXaioM.ezDzCv6, arrayList1222.isEmpty() ? vaoclda6 != null ? vaoclda6.ezDzCv6 : null : null, hew5naon, eXaioM.ul9uLJUM, bArr3, (PoseTrack_BwRocq) HFMOOd6dn22.ETXmI);
                                    TLjlLQ tLjlLQ22 = new TLjlLQ(xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, j, Timeline_t78RT.O6GpiiET(ADIKda22));
                                    vAoclda6 vaoclda6222 = new vAoclda6(ezDzCv6, EffectDef_AzTh91e.UgSSdblux(ADIKda22, xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, i11622, i15), ADIKda22, gugbw1my);
                                    uiy5upc.HFMOOd6dn(mpAp3zo.f6rOkeW, xaeDjnlqw, j);
                                    return new DataModel_yluye(tLjlLQ22, vaoclda6222);
                                }
                            }
                            i5 = 0;
                            if (f43 / length6 < 0.35f) {
                                int length7 = fArr6.length;
                                for (int i121 = 0; i121 < length7; i121++) {
                                    fArr6[i121] = 1.0f - fArr6[i121];
                                }
                            }
                            build.close();
                            bitmap.recycle();
                        } catch (Throwable unused4) {
                            bitmap = createBitmap;
                            i5 = 0;
                            f3 = 0.35f;
                            build.close();
                            bitmap.recycle();
                            fArr6 = null;
                            if (fArr6 != null) {
                            }
                            fArr5 = null;
                            if (fArr5 == null) {
                            }
                            if (fArr5 != null) {
                            }
                            e6dchVar = uiy5upc.HFMOOd6dn;
                            if (e6dchVar != null) {
                            }
                            e6dchVar = new e6dch(i14, i15);
                            uiy5upc.HFMOOd6dn = e6dchVar;
                            e6dch e6dchVar3222 = e6dchVar;
                            float f40222 = arrayList7.isEmpty() ? 1.3f : 0.7f;
                            float f41222 = eXaioM.ezDzCv6;
                            if (arrayList7.isEmpty()) {
                            }
                            ArrayList arrayList12222 = arrayList7;
                            bArr3 = bArr2;
                            int i116222 = i14;
                            GLRender_lv1 HFMOOd6dn222 = e6dchVar3222.HFMOOd6dn(new UJelvtPo(ezDzCv6, bArr3, fArr2, f40222, fArr7, f4, hxsXtpw4, f41222, fArr8, hew5naon != null ? (float[]) hew5naon.yzolvGg : null));
                            float[] fArr33222 = (float[]) HFMOOd6dn222.AAWjF6fH;
                            if (bArr3 != null) {
                            }
                            byte[] ADIKda222 = e6dchVar3222.ADIKda(ezDzCv6, xaeDjnlqw, (boolean[]) HFMOOd6dn222.QVd7WzeM, fArr33222, eXaioM.ezDzCv6, arrayList12222.isEmpty() ? vaoclda6 != null ? vaoclda6.ezDzCv6 : null : null, hew5naon, eXaioM.ul9uLJUM, bArr3, (PoseTrack_BwRocq) HFMOOd6dn222.ETXmI);
                            TLjlLQ tLjlLQ222 = new TLjlLQ(xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, j, Timeline_t78RT.O6GpiiET(ADIKda222));
                            vAoclda6 vaoclda62222 = new vAoclda6(ezDzCv6, EffectDef_AzTh91e.UgSSdblux(ADIKda222, xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, i116222, i15), ADIKda222, gugbw1my);
                            uiy5upc.HFMOOd6dn(mpAp3zo.f6rOkeW, xaeDjnlqw, j);
                            return new DataModel_yluye(tLjlLQ222, vaoclda62222);
                        }
                    } catch (Throwable unused5) {
                        bitmap = createBitmap;
                        i5 = 0;
                    }
                }
                if (fArr6 != null) {
                    fArr5 = Arrays.copyOf(fArr6, fArr6.length);
                }
            } else {
                i3 = i;
                i4 = i2;
                i5 = 0;
                f3 = 0.35f;
            }
            fArr5 = null;
        }
        if (fArr5 == null) {
            bArr2 = bArr;
            f4 = TimelineKeyframeEngine.ezDzCv6;
            f5 = 0.1f;
        } else {
            if (fArr2 != null) {
                int length8 = fArr5.length;
                int i122 = i5;
                int i123 = i122;
                int i124 = i123;
                while (i122 < length8) {
                    int i125 = fArr5[i122] >= 0.5f ? 1 : i5;
                    int i126 = fArr2[i122] >= 0.5f ? 1 : i5;
                    if (i125 != 0 && i126 != 0) {
                        i124++;
                    }
                    if (i125 != 0 || i126 != 0) {
                        i123++;
                    }
                    i122++;
                }
                if ((i123 == 0 ? 1.0f : i124 / i123) < f3) {
                    f4 = 0.3f;
                    bArr2 = bArr;
                    if (bArr == null) {
                        int length9 = bArr2.length;
                        int i127 = i5;
                        int i128 = i127;
                        int i129 = i128;
                        int i130 = i129;
                        int i131 = i130;
                        while (i127 < length9) {
                            byte Ads_b = bArr2[i127];
                            if (Ads_b == 2) {
                                i128++;
                                if (fArr5[i127] >= 0.5f) {
                                    i129++;
                                }
                            }
                            if (Ads_b == 1) {
                                i130++;
                                if (fArr5[i127] < 0.5f) {
                                    i131++;
                                }
                            }
                            i127++;
                        }
                        i6 = i128;
                        i7 = i129;
                        Ads_i8 = i130;
                        UI_i9 = i131;
                    } else {
                        i6 = i5;
                        i7 = i6;
                        Ads_i8 = i7;
                        UI_i9 = Ads_i8;
                    }
                    f5 = 0.1f;
                    if ((i6 > 0 && i7 / i6 > 0.3f) || (Ads_i8 > 0 && UI_i9 / Ads_i8 > 0.1f)) {
                        f4 = Math.min(f4, 0.15f);
                    }
                }
            }
            f4 = 1.0f;
            bArr2 = bArr;
            if (bArr == null) {
            }
            f5 = 0.1f;
            if (i6 > 0) {
                f4 = Math.min(f4, 0.15f);
            }
            f4 = Math.min(f4, 0.15f);
        }
        if (fArr5 != null && fArr2 != null) {
            length = fArr5.length;
            for (i10 = i5; i10 < length; i10++) {
                float f44 = fArr2[i10];
                if (f44 < 0.5f) {
                    float f45 = fArr5[i10];
                    if (f45 > 0.5f) {
                        fArr5[i10] = ((f45 - 0.5f) * f44 * f44) + 0.5f;
                    }
                }
            }
        }
        e6dchVar = uiy5upc.HFMOOd6dn;
        if (e6dchVar != null) {
            if (e6dchVar.f6rOkeW != i14 || e6dchVar.whjgU != i15) {
                e6dchVar = null;
            }
        }
        e6dchVar = new e6dch(i14, i15);
        uiy5upc.HFMOOd6dn = e6dchVar;
        e6dch e6dchVar32222 = e6dchVar;
        float f402222 = arrayList7.isEmpty() ? 1.3f : 0.7f;
        float f412222 = eXaioM.ezDzCv6;
        if (arrayList7.isEmpty()) {
            fArr7 = fArr5;
            fArr8 = null;
        } else {
            int i132 = i4 * i3;
            fArr7 = fArr5;
            float[] fArr36 = new float[i132];
            float f46 = i4 / f;
            float f47 = i3 / f2;
            int size6 = arrayList7.size();
            int i133 = 0;
            while (i133 < size6) {
                Object obj5 = arrayList7.get(i133);
                int i134 = i133 + 1;
                int i135 = size6;
                uheUD uheud2 = (uheUD) obj5;
                float f48 = f412222;
                byte[] O6GpiiET2 = PoseTrack_hIZMnwM.O6GpiiET(Timeline_xc1.LjzdkTaiR(uheud2), mpAp3zo, i4, i3);
                if (O6GpiiET2 == null) {
                    i133 = i134;
                    size6 = i135;
                    f412222 = f48;
                } else {
                    ArrayList arrayList13 = arrayList7;
                    float f49 = f4;
                    float[] fArr37 = new float[512];
                    int length10 = O6GpiiET2.length;
                    int i136 = 0;
                    for (int i137 = 0; i137 < length10; i137++) {
                        if (O6GpiiET2[i137] != 0) {
                            int i138 = iArr3[i137];
                            int i139 = (((i138 >> 21) & 7) << 6) | (((i138 >> 13) & 7) << 3) | ((i138 >> 5) & 7);
                            fArr37[i139] = fArr37[i139] + 1.0f;
                            i136++;
                        }
                    }
                    if (i136 != 0) {
                        Float NrZbcH = vgE25n5N.NrZbcH(fArr37);
                        NrZbcH.getClass();
                        float floatValue3 = NrZbcH.floatValue();
                        float f50 = floatValue3 < 1.0f ? 1.0f : floatValue3;
                        float[] fArr38 = new float[512];
                        int i140 = 0;
                        for (int i141 = 512; i140 < i141; i141 = 512) {
                            int i142 = i140 >> 6;
                            int i143 = (i140 >> 3) & 7;
                            int i144 = i140 & 7;
                            int i145 = i140;
                            float[] fArr39 = fArr37;
                            int i146 = -1;
                            float f51 = TimelineKeyframeEngine.ezDzCv6;
                            while (true) {
                                int i147 = 2;
                                if (i146 < 2) {
                                    int i148 = i146;
                                    int i149 = -1;
                                    while (i149 < i147) {
                                        int i150 = i149;
                                        int i151 = -1;
                                        while (i151 < i147) {
                                            int i152 = i142 + i148;
                                            int i153 = i151;
                                            int i154 = i143 + i150;
                                            byte[] bArr5 = bArr2;
                                            int i155 = i144 + i153;
                                            int i156 = i14;
                                            if (i152 >= 0 && i152 < 8 && i154 >= 0 && i154 < 8 && i155 >= 0 && i155 < 8) {
                                                f51 = Math.max(f51, (fArr39[((i154 << 3) | (i152 << 6)) | i155] / f50) * ((float) Math.exp(((i153 * i153) + (i150 * i150) + (i148 * i148)) * (-1.5f))));
                                            }
                                            i151 = i153 + 1;
                                            bArr2 = bArr5;
                                            i14 = i156;
                                            i147 = 2;
                                        }
                                        i149 = i150 + 1;
                                        i147 = 2;
                                    }
                                    i146 = i148 + 1;
                                }
                            }
                            fArr38[i145] = (float) Math.sqrt(f51);
                            i140 = i145 + 1;
                            fArr37 = fArr39;
                            bArr2 = bArr2;
                        }
                        byte[] bArr6 = bArr2;
                        int i157 = i14;
                        float f52 = ((f46 + f47) * uheud2.ezDzCv6) / 2.0f;
                        if (f52 < 1.0f) {
                            f52 = 1.0f;
                        }
                        float f53 = 2.5f * f52;
                        e6dch e6dchVar4 = new e6dch(i4, i3);
                        int i158 = e6dchVar4.ezDzCv6;
                        float[] fArr40 = new float[i158];
                        float f54 = f52;
                        for (int i159 = 0; i159 < i158; i159++) {
                            fArr40[i159] = O6GpiiET2[i159] != 0 ? TimelineKeyframeEngine.ezDzCv6 : 1.0E9f;
                        }
                        e6dchVar4.ezDzCv6(fArr40);
                        float f55 = uheud2.whjgU ? 1.0f : -1.0f;
                        for (int i160 = 0; i160 < i132; i160++) {
                            float f56 = fArr40[i160];
                            float f57 = f53 - f54;
                            if (f56 <= f57) {
                                float f58 = 1.0f - (f56 / f57);
                                if (f58 < TimelineKeyframeEngine.ezDzCv6) {
                                    f58 = 0.0f;
                                }
                                float f59 = 9.0f * f55 * f58;
                                int i161 = iArr3[i160];
                                float f60 = f59 * fArr38[(((i161 >> 21) & 7) << 6) | (((i161 >> 13) & 7) << 3) | ((i161 >> 5) & 7)];
                                if (Math.abs(f60) > f5) {
                                    fArr36[i160] = f60;
                                }
                            }
                        }
                        i133 = i134;
                        size6 = i135;
                        f412222 = f48;
                        f4 = f49;
                        arrayList7 = arrayList13;
                        bArr2 = bArr6;
                        i14 = i157;
                    } else {
                        i133 = i134;
                        size6 = i135;
                        f412222 = f48;
                        f4 = f49;
                        arrayList7 = arrayList13;
                    }
                }
            }
            fArr8 = fArr36;
        }
        ArrayList arrayList122222 = arrayList7;
        bArr3 = bArr2;
        int i1162222 = i14;
        GLRender_lv1 HFMOOd6dn2222 = e6dchVar32222.HFMOOd6dn(new UJelvtPo(ezDzCv6, bArr3, fArr2, f402222, fArr7, f4, hxsXtpw4, f412222, fArr8, hew5naon != null ? (float[]) hew5naon.yzolvGg : null));
        float[] fArr332222 = (float[]) HFMOOd6dn2222.AAWjF6fH;
        if (bArr3 != null) {
            int length11 = bArr3.length;
            for (int i162 = 0; i162 < length11; i162++) {
                byte b2 = bArr3[i162];
                if (b2 != 0) {
                    fArr332222[i162] = b2 == 1 ? 1.0f : 0.0f;
                }
            }
        }
        byte[] ADIKda2222 = e6dchVar32222.ADIKda(ezDzCv6, xaeDjnlqw, (boolean[]) HFMOOd6dn2222.QVd7WzeM, fArr332222, eXaioM.ezDzCv6, arrayList122222.isEmpty() ? vaoclda6 != null ? vaoclda6.ezDzCv6 : null : null, hew5naon, eXaioM.ul9uLJUM, bArr3, (PoseTrack_BwRocq) HFMOOd6dn2222.ETXmI);
        TLjlLQ tLjlLQ2222 = new TLjlLQ(xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, j, Timeline_t78RT.O6GpiiET(ADIKda2222));
        vAoclda6 vaoclda622222 = new vAoclda6(ezDzCv6, EffectDef_AzTh91e.UgSSdblux(ADIKda2222, xaeDjnlqw.f6rOkeW, xaeDjnlqw.whjgU, i1162222, i15), ADIKda2222, gugbw1my);
        uiy5upc.HFMOOd6dn(mpAp3zo.f6rOkeW, xaeDjnlqw, j);
        return new DataModel_yluye(tLjlLQ2222, vaoclda622222);
    }
}
