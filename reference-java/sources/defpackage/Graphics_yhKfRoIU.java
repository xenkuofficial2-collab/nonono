package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.webkit.WebView;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public class Graphics_yhKfRoIU implements hFrXrc7c, l3RCqHWn, RujTb, MQJI7Wx {
    public static final MLInfer_w0AmcI LjzdkTaiR;
    public static final Graphics_yhKfRoIU rGxYDgGQl;
    public static final Graphics_yhKfRoIU rj2oTU;
    public static final MLInfer_w0AmcI v1apS;
    public final /* synthetic */ int ADIKda;
    public static final Graphics_yhKfRoIU AAWjF6fH = new Graphics_yhKfRoIU(1);
    public static final eSRj9Unh QVd7WzeM = new eSRj9Unh();
    public static final Graphics_yhKfRoIU ETXmI = new Graphics_yhKfRoIU(4);
    public static final Graphics_yhKfRoIU yzolvGg = new Graphics_yhKfRoIU(5);
    public static final float[] LyrUgTu = {1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
    public static final String[] wZgCypW = new String[0];
    public static final Graphics_yhKfRoIU K9OlLG = new Graphics_yhKfRoIU(8);
    public static final Graphics_yhKfRoIU VqSO4Lt = new Graphics_yhKfRoIU(12);
    public static final Graphics_yhKfRoIU qLct9R1Ik = new Graphics_yhKfRoIU(14);
    public static final D2CINDfAp O6GpiiET = new D2CINDfAp(1.0f, 1.0f);
    public static final MLInfer_w0AmcI kYyJL6z = new MLInfer_w0AmcI(18);
    public static final MLInfer_w0AmcI u7AVZt5 = new MLInfer_w0AmcI(19);
    public static final Graphics_yhKfRoIU nccOKIk2y = new Graphics_yhKfRoIU(22);
    public static final kwZbp0 efpUr = new kwZbp0();
    public static final Graphics_yhKfRoIU wG8XtF = new Graphics_yhKfRoIU(26);
    public static final Graphics_yhKfRoIU YjE2wtb2 = new Graphics_yhKfRoIU(27);
    public static final Graphics_yhKfRoIU wDcZsq = new Graphics_yhKfRoIU(28);
    public static final Graphics_yhKfRoIU JDp16 = new Graphics_yhKfRoIU(29);

    static {
        int i = 16;
        rj2oTU = new Graphics_yhKfRoIU(i);
        int i2 = 17;
        rGxYDgGQl = new Graphics_yhKfRoIU(i2);
        v1apS = new MLInfer_w0AmcI(i);
        LjzdkTaiR = new MLInfer_w0AmcI(i2);
    }

    public /* synthetic */ Graphics_yhKfRoIU(int i) {
        this.ADIKda = i;
    }

    public static ArrayList A05T2PMh(Context context) {
        List<ActivityManager.RunningAppProcessInfo> list;
        context.getClass();
        int i = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (list = activityManager.getRunningAppProcesses()) == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        ArrayList y5Wb1RRUB = BVWVeKmIb.y5Wb1RRUB(list);
        ArrayList arrayList = new ArrayList();
        int size = y5Wb1RRUB.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = y5Wb1RRUB.get(i3);
            i3++;
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            xEp0Zl xep0zl = new xEp0Zl();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                Analytics_hLre3N.HFMOOd6dn("Null processName");
                return null;
            }
            xep0zl.f6rOkeW = str2;
            xep0zl.whjgU = runningAppProcessInfo.pid;
            byte Ads_b = (byte) (xep0zl.l844Z | 1);
            xep0zl.ezDzCv6 = runningAppProcessInfo.importance;
            xep0zl.l844Z = (byte) (Ads_b | 2);
            xep0zl.ul9uLJUM = EffectDef_kpF3wsvz.efpUr(str2, str);
            xep0zl.l844Z = (byte) (xep0zl.l844Z | 4);
            arrayList2.add(xep0zl.f6rOkeW());
        }
        return arrayList2;
    }

    public static double[] ABtCvv(double[] dArr, int i, int i2, double[] dArr2, double d, double d2, double d3, double d4) {
        double d5;
        int i3 = i * 2;
        double d6 = dArr[i3];
        double d7 = dArr[i3 + 1];
        int i4 = i2 * 2;
        double d8 = dArr[i4];
        double Ads_d9 = dArr[i4 + 1];
        int length = dArr2.length;
        double Graphics_d10 = 0.0d;
        double UI_d11 = 0.0d;
        double d12 = 0.0d;
        double d13 = 0.0d;
        double d14 = 0.0d;
        for (int i5 = 0; i5 < length; i5++) {
            double d15 = dArr2[i5];
            double d16 = 1.0d - d15;
            double d17 = d16 * d16 * d16;
            double d18 = 3.0d * d16;
            double d19 = d16 * d18 * d15;
            double d20 = d18 * d15 * d15;
            double d21 = d15 * d15 * d15;
            double UI_d22 = d * d19;
            double d23 = d2 * d19;
            double d24 = d3 * d20;
            double d25 = d4 * d20;
            Graphics_d10 = (d23 * d23) + (UI_d22 * UI_d22) + Graphics_d10;
            d12 = (d23 * d25) + (UI_d22 * d24) + d12;
            UI_d11 = (d25 * d25) + (d24 * d24) + UI_d11;
            int i6 = (i + i5) * 2;
            double d26 = d17 + d19;
            double d27 = d20 + d21;
            double d28 = dArr[i6] - ((d8 * d27) + (d6 * d26));
            double d29 = dArr[i6 + 1] - ((d27 * Ads_d9) + (d26 * d7));
            d14 = (d23 * d29) + (UI_d22 * d28) + d14;
            d13 = (d25 * d29) + (d24 * d28) + d13;
        }
        double d30 = (Graphics_d10 * UI_d11) - (d12 * d12);
        double d31 = d8 - d6;
        double d32 = Ads_d9 - d7;
        double sqrt = Math.sqrt((d32 * d32) + (d31 * d31));
        if (Math.abs(d30) > 1.0E-12d) {
            double d33 = d13;
            double d34 = d12;
            d5 = H6OWkXZ5h.whjgU(d33, d34, d14 * UI_d11, d30);
            d13 = d33;
            d12 = d34;
        } else {
            d5 = 0.0d;
        }
        double whjgU = Math.abs(d30) > 1.0E-12d ? H6OWkXZ5h.whjgU(d12, d14, Graphics_d10 * d13, d30) : 0.0d;
        double d35 = 1.0E-6d * sqrt;
        if (d5 < d35 || whjgU < d35) {
            d5 = sqrt / 3.0d;
            whjgU = d5;
        }
        return new double[]{d6, d7, (d * d5) + d6, (d2 * d5) + d7, (d3 * whjgU) + d8, (whjgU * d4) + Ads_d9, d8, Ads_d9};
    }

    public static final void BeCsUfuE(LinkedHashMap linkedHashMap, QoGMi qoGMi, wrznDVW wrzndvw) {
        int i = 0;
        while (wrzndvw != null) {
            int i2 = i + 1;
            if (i >= 32 || linkedHashMap.put(wrzndvw.f6rOkeW, wrzndvw) != null) {
                return;
            }
            String str = wrzndvw.QVd7WzeM;
            wrzndvw = str != null ? (wrznDVW) qoGMi.whjgU.get(str) : null;
            i = i2;
        }
    }

    public static float[] CaRhJh1(float f, float f2, m9fuUr m9fuur, float[] fArr) {
        m9fuur.getClass();
        float f3 = m9fuur.HFMOOd6dn * f;
        float f4 = m9fuur.pCMOplmOO * f2;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        Matrix.translateM(fArr2, 0, m9fuur.f6rOkeW, m9fuur.whjgU, -m9fuur.ADIKda);
        Matrix.translateM(fArr2, 0, f3, f4, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr2, 0, m9fuur.l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        Matrix.rotateM(fArr2, 0, m9fuur.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr2, 0, m9fuur.AAWjF6fH, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        Matrix.scaleM(fArr2, 0, m9fuur.ezDzCv6, m9fuur.ul9uLJUM, 1.0f);
        Matrix.translateM(fArr2, 0, -f3, -f4, TimelineKeyframeEngine.ezDzCv6);
        float[] fArr3 = new float[16];
        Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
        return fArr3;
    }

    public static HashMap DVehOvVpO(Timeline_CIEeezFy cIEeezFy, long j, xIoW1C xiow1c, long j2) {
        cIEeezFy.getClass();
        xiow1c.getClass();
        List list = cIEeezFy.f6rOkeW;
        float f = xiow1c.f6rOkeW;
        float f2 = xiow1c.whjgU;
        int i = xiow1c.ezDzCv6;
        list.getClass();
        return psoBTDn.yzolvGg(new psoBTDn(list, (f2 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))), f, f2, i), new qf9sQXl(cIEeezFy, 1), j, ofb4fG(cIEeezFy, xiow1c, j2));
    }

    public static rENLZK DeqBrqJkz(List list, JVpAf jVpAf) {
        boolean Ads_z;
        int i;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        Object next;
        iSrlW8ZYG isrlw8zyg;
        boolean Ads_z4;
        iSrlW8ZYG isrlw8zyg2;
        int i4;
        double[] dArr;
        double d;
        double d2;
        list.getClass();
        jVpAf.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            Ads_z = true;
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            float[] fArr = (float[]) it.next();
            if (fArr.length >= 6) {
                ArrayList arrayList2 = new ArrayList(fArr.length / 2);
                ArrayList arrayList3 = new ArrayList(fArr.length / 2);
                int length = fArr.length / 2;
                while (true) {
                    if (i4 < length) {
                        int i5 = i4 * 2;
                        double d3 = fArr[i5];
                        double d4 = fArr[i5 + 1];
                        if (Math.abs(d3) > Double.MAX_VALUE || Math.abs(d4) > Double.MAX_VALUE) {
                            break;
                        }
                        if (arrayList2.isEmpty()) {
                            d = d4;
                            d2 = d3;
                        } else {
                            d2 = d3;
                            d = d4;
                            i4 = IexGxNR(((Number) BVWVeKmIb.Kw4VCW3(arrayList2)).doubleValue(), ((Number) BVWVeKmIb.Kw4VCW3(arrayList3)).doubleValue(), d2, d) <= 1.0E-4d ? i4 + 1 : 0;
                        }
                        arrayList2.add(Double.valueOf(d2));
                        arrayList3.add(Double.valueOf(d));
                    } else {
                        while (arrayList2.size() > 1 && IexGxNR(((Number) BVWVeKmIb.K54fJgGL(arrayList2)).doubleValue(), ((Number) BVWVeKmIb.K54fJgGL(arrayList3)).doubleValue(), ((Number) BVWVeKmIb.Kw4VCW3(arrayList2)).doubleValue(), ((Number) BVWVeKmIb.Kw4VCW3(arrayList3)).doubleValue()) <= 1.0E-4d) {
                            arrayList2.remove(arrayList2.size() - 1);
                            arrayList3.remove(arrayList3.size() - 1);
                        }
                        boolean z5 = true;
                        while (z5 && arrayList2.size() >= 3) {
                            z5 = false;
                            int i6 = 0;
                            while (i6 < arrayList2.size() && arrayList2.size() >= 3) {
                                int size = ((arrayList2.size() + i6) - 1) % arrayList2.size();
                                int i7 = i6 + 1;
                                int size2 = i7 % arrayList2.size();
                                double doubleValue = ((Number) arrayList2.get(i6)).doubleValue();
                                Object obj = arrayList2.get(size);
                                obj.getClass();
                                double doubleValue2 = doubleValue - ((Number) obj).doubleValue();
                                double doubleValue3 = ((Number) arrayList3.get(i6)).doubleValue();
                                Object obj2 = arrayList3.get(size);
                                obj2.getClass();
                                double doubleValue4 = doubleValue3 - ((Number) obj2).doubleValue();
                                double doubleValue5 = ((Number) arrayList2.get(size2)).doubleValue();
                                Object obj3 = arrayList2.get(i6);
                                obj3.getClass();
                                double doubleValue6 = doubleValue5 - ((Number) obj3).doubleValue();
                                double doubleValue7 = ((Number) arrayList3.get(size2)).doubleValue();
                                Object obj4 = arrayList3.get(i6);
                                obj4.getClass();
                                double doubleValue8 = doubleValue7 - ((Number) obj4).doubleValue();
                                if (Math.abs((doubleValue2 * doubleValue8) - (doubleValue4 * doubleValue6)) > Math.sqrt(((doubleValue8 * doubleValue8) + (doubleValue6 * doubleValue6)) * ((doubleValue4 * doubleValue4) + (doubleValue2 * doubleValue2))) * 1.0E-9d) {
                                    Object obj5 = arrayList2.get(size);
                                    obj5.getClass();
                                    double doubleValue9 = ((Number) obj5).doubleValue();
                                    Object obj6 = arrayList3.get(size);
                                    obj6.getClass();
                                    double doubleValue10 = ((Number) obj6).doubleValue();
                                    Object obj7 = arrayList2.get(size2);
                                    obj7.getClass();
                                    double doubleValue11 = ((Number) obj7).doubleValue();
                                    Object obj8 = arrayList3.get(size2);
                                    obj8.getClass();
                                    if (IexGxNR(doubleValue9, doubleValue10, doubleValue11, ((Number) obj8).doubleValue()) > 1.0E-4d) {
                                        i6 = i7;
                                    }
                                }
                                arrayList2.remove(i6);
                                arrayList3.remove(i6);
                                z5 = true;
                            }
                        }
                        if (arrayList2.size() >= 3) {
                            int size3 = arrayList2.size() * 2;
                            double[] dArr2 = new double[size3];
                            while (i < size3) {
                                Object obj9 = i % 2 == 0 ? arrayList2.get(i / 2) : arrayList3.get(i / 2);
                                obj9.getClass();
                                dArr2[i] = ((Number) obj9).doubleValue();
                                i++;
                            }
                            if (Math.abs(K9OlLG(dArr2)) > 1.0E-4d) {
                                dArr = dArr2;
                            }
                        }
                    }
                }
            }
            dArr = null;
            if (dArr != null) {
                arrayList.add(dArr);
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        iSrlW8ZYG isrlw8zyg3 = iSrlW8ZYG.ADIKda;
        if (isEmpty) {
            return new rENLZK(new double[0], isrlw8zyg3, new int[0]);
        }
        if (jVpAf != JVpAf.AAWjF6fH) {
            Iterator it2 = arrayList.iterator();
            if (!it2.hasNext()) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            Object next2 = it2.next();
            if (it2.hasNext()) {
                double abs = Math.abs(K9OlLG((double[]) next2));
                do {
                    Object next3 = it2.next();
                    double abs2 = Math.abs(K9OlLG((double[]) next3));
                    if (Double.compare(abs, abs2) < 0) {
                        next2 = next3;
                        abs = abs2;
                    }
                } while (it2.hasNext());
            }
            double d5 = K9OlLG((double[]) next2) > 0.0d ? 1.0d : -1.0d;
            int size4 = arrayList.size();
            int Ads_i8 = 0;
            int UI_i9 = 0;
            while (UI_i9 < size4) {
                Object obj10 = arrayList.get(UI_i9);
                UI_i9++;
                Ads_i8 += ((double[]) obj10).length;
            }
            double[] dArr3 = new double[Ads_i8];
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            int size5 = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size5) {
                Object obj11 = arrayList.get(i11);
                i11++;
                double[] dArr4 = (double[]) obj11;
                boolean z6 = K9OlLG(dArr4) * d5 > 0.0d;
                if ((K9OlLG(dArr4) > 0.0d) != z6) {
                    dArr4 = ZcicS(dArr4);
                }
                int length2 = dArr4.length / 2;
                int[] iArr = new int[length2];
                for (int i12 = 0; i12 < length2; i12++) {
                    iArr[i12] = (i10 / 2) + i12;
                }
                vgE25n5N.CaRhJh1(dArr4, dArr3, i10, 12);
                i10 += dArr4.length;
                if (z6) {
                    arrayList4.add(iArr);
                } else {
                    arrayList5.add(iArr);
                }
            }
            HashMap hashMap = new HashMap();
            ArrayList arrayList6 = new ArrayList();
            Iterator it3 = arrayList5.iterator();
            it3.getClass();
            while (it3.hasNext()) {
                Object next4 = it3.next();
                next4.getClass();
                int[] iArr2 = (int[]) next4;
                ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
                int size6 = arrayList4.size();
                int i13 = 0;
                while (i13 < size6) {
                    Object obj12 = arrayList4.get(i13);
                    i13++;
                    int[] iArr3 = (int[]) obj12;
                    int length3 = iArr2.length;
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < length3) {
                        int i16 = iArr2[i14] * 2;
                        double d6 = dArr3[i16];
                        double d7 = dArr3[i16 + 1];
                        int length4 = iArr3.length - 1;
                        Iterator it4 = it3;
                        int length5 = iArr3.length;
                        int i17 = length4;
                        int i18 = 0;
                        boolean z7 = false;
                        while (i18 < length5) {
                            int i19 = iArr3[i18] * 2;
                            double d8 = dArr3[i19];
                            double Ads_d9 = dArr3[i19 + 1];
                            int i20 = iArr3[i17] * 2;
                            double Graphics_d10 = dArr3[i20];
                            double UI_d11 = dArr3[i20 + 1];
                            if (Ads_d9 > d7) {
                                i2 = length5;
                                z2 = true;
                            } else {
                                i2 = length5;
                                z2 = false;
                            }
                            if (UI_d11 > d7) {
                                i3 = i18;
                                z3 = true;
                            } else {
                                i3 = i18;
                                z3 = false;
                            }
                            if (z2 != z3) {
                                if (d6 < (((d7 - Ads_d9) * (Graphics_d10 - d8)) / (UI_d11 - Ads_d9)) + d8) {
                                    z7 = !z7;
                                }
                            }
                            i18 = i3 + 1;
                            length5 = i2;
                            i17 = i3;
                        }
                        if (z7) {
                            i15++;
                        }
                        i14++;
                        it3 = it4;
                    }
                    arrayList7.add(new DataModel_yluye(iArr3, Integer.valueOf(i15)));
                    it3 = it3;
                }
                Iterator it5 = it3;
                ArrayList arrayList8 = new ArrayList();
                int size7 = arrayList7.size();
                int DataModel_i21 = 0;
                while (DataModel_i21 < size7) {
                    Object obj13 = arrayList7.get(DataModel_i21);
                    DataModel_i21++;
                    if (((Number) ((DataModel_yluye) obj13).AAWjF6fH).intValue() > 0) {
                        arrayList8.add(obj13);
                    }
                }
                DataModel_yluye yluyeVar = (DataModel_yluye) BVWVeKmIb.vw9q9qHLp(arrayList8, new c4uZ0(new H6eEapd(10), 3, dArr3));
                int[] iArr4 = yluyeVar != null ? (int[]) yluyeVar.ADIKda : null;
                if (iArr4 == null) {
                    if (iArr2.length != 0) {
                        int[] iArr5 = new int[iArr2.length];
                        int length6 = iArr2.length - 1;
                        if (length6 >= 0) {
                            int i22 = 0;
                            while (true) {
                                iArr5[length6 - i22] = iArr2[i22];
                                if (i22 == length6) {
                                    break;
                                }
                                i22++;
                            }
                        }
                        iArr2 = iArr5;
                    }
                    arrayList6.add(iArr2);
                } else {
                    Object obj14 = hashMap.get(iArr4);
                    if (obj14 == null) {
                        obj14 = new ArrayList();
                        hashMap.put(iArr4, obj14);
                    }
                    ((Collection) obj14).add(iArr2);
                }
                it3 = it5;
            }
            lPmhInb lpmhinb = new lPmhInb(0, (byte) 0);
            ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList6, arrayList4);
            int size8 = UwABhz.size();
            int i23 = 0;
            while (i23 < size8) {
                Object obj15 = UwABhz.get(i23);
                i23++;
                int[] iArr6 = (int[]) obj15;
                List list2 = (List) hashMap.get(iArr6);
                if (list2 == null) {
                    list2 = isrlw8zyg3;
                }
                jFnKp(dArr3, v1apS(dArr3, iArr6, list2, false), lpmhinb);
            }
            ArrayList UwABhz2 = BVWVeKmIb.UwABhz(arrayList6, arrayList4);
            Collection values = hashMap.values();
            values.getClass();
            return new rENLZK(dArr3, BVWVeKmIb.UwABhz(vughN.vm8bbaTX(values), UwABhz2), Arrays.copyOf(lpmhinb.whjgU, lpmhinb.ezDzCv6));
        }
        ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size9 = arrayList.size();
        int i24 = 0;
        while (i24 < size9) {
            Object obj16 = arrayList.get(i24);
            i24++;
            arrayList9.add(Double.valueOf(Math.abs(K9OlLG((double[]) obj16))));
        }
        yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(arrayList);
        ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
        Iterator it6 = udFZ2CUi.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it6;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            int nextInt = vga4y9fVar.nextInt();
            yLL1s udFZ2CUi2 = oq9Xze3p.udFZ2CUi(arrayList);
            ArrayList arrayList11 = new ArrayList();
            Iterator it7 = udFZ2CUi2.iterator();
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it7;
                if (vga4y9fVar2.QVd7WzeM) {
                    Object next5 = vga4y9fVar2.next();
                    int intValue = ((Number) next5).intValue();
                    if (((Number) arrayList9.get(intValue)).doubleValue() > ((Number) arrayList9.get(nextInt)).doubleValue()) {
                        double[] dArr5 = (double[]) arrayList.get(intValue);
                        double[] dArr6 = (double[]) arrayList.get(nextInt);
                        int length7 = dArr6.length / 2;
                        Ads_z4 = Ads_z;
                        int i25 = i;
                        int i26 = i25;
                        while (i25 < length7) {
                            int i27 = i25 + 1;
                            int i28 = i25 * 2;
                            int i29 = (i27 % length7) * 2;
                            double d12 = (dArr6[i28] + dArr6[i29]) / 2.0d;
                            double d13 = (dArr6[i28 + 1] + dArr6[i29 + 1]) / 2.0d;
                            int length8 = dArr5.length / 2;
                            int i30 = 0;
                            boolean z8 = false;
                            while (true) {
                                if (i30 < length8) {
                                    int i31 = i30 + 1;
                                    isrlw8zyg2 = isrlw8zyg3;
                                    int length9 = i31 % (dArr5.length / 2);
                                    int i32 = i30 * 2;
                                    double d14 = dArr5[i32];
                                    double d15 = dArr5[i32 + 1];
                                    int i33 = length9 * 2;
                                    double d16 = dArr5[i33];
                                    double d17 = dArr5[i33 + 1];
                                    if (tbvUv(d14, d15, d16, d17, d12, d13)) {
                                        break;
                                    }
                                    if ((d15 > d13 ? Ads_z4 : false) != (d17 > d13 ? Ads_z4 : false)) {
                                        if (d12 < (((d13 - d15) * (d16 - d14)) / (d17 - d15)) + d14) {
                                            z8 = !z8;
                                        }
                                    }
                                    i30 = i31;
                                    isrlw8zyg3 = isrlw8zyg2;
                                } else {
                                    isrlw8zyg2 = isrlw8zyg3;
                                    if (z8) {
                                        i++;
                                    } else {
                                        i26++;
                                    }
                                }
                            }
                            i25 = i27;
                            isrlw8zyg3 = isrlw8zyg2;
                        }
                        isrlw8zyg = isrlw8zyg3;
                        if (i > i26) {
                            arrayList11.add(next5);
                        }
                    } else {
                        isrlw8zyg = isrlw8zyg3;
                        Ads_z4 = Ads_z;
                    }
                    Ads_z = Ads_z4;
                    isrlw8zyg3 = isrlw8zyg;
                    i = 0;
                }
            }
            arrayList10.add(arrayList11);
            i = 0;
        }
        iSrlW8ZYG isrlw8zyg4 = isrlw8zyg3;
        boolean z9 = Ads_z;
        ArrayList arrayList12 = new ArrayList(vughN.nRQYckxJL(arrayList10, 10));
        int size10 = arrayList10.size();
        int i34 = 0;
        while (i34 < size10) {
            Object obj17 = arrayList10.get(i34);
            i34++;
            arrayList12.add(Integer.valueOf(((List) obj17).size()));
        }
        int size11 = arrayList.size();
        int i35 = 0;
        int i36 = 0;
        while (i36 < size11) {
            Object obj18 = arrayList.get(i36);
            i36++;
            i35 += ((double[]) obj18).length;
        }
        double[] dArr7 = new double[i35];
        ArrayList arrayList13 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size12 = arrayList.size();
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        while (i39 < size12) {
            Object obj19 = arrayList.get(i39);
            i39++;
            int i40 = i37 + 1;
            if (i37 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            double[] dArr8 = (double[]) obj19;
            if ((K9OlLG(dArr8) > 0.0d ? z9 : false) != (((Number) arrayList12.get(i37)).intValue() % 2 == 0 ? z9 : false)) {
                dArr8 = ZcicS(dArr8);
            }
            int length10 = dArr8.length / 2;
            int[] iArr7 = new int[length10];
            for (int i41 = 0; i41 < length10; i41++) {
                iArr7[i41] = (i38 / 2) + i41;
            }
            vgE25n5N.CaRhJh1(dArr8, dArr7, i38, 12);
            i38 += dArr8.length;
            arrayList13.add(iArr7);
            i37 = i40;
        }
        HashMap hashMap2 = new HashMap();
        int size13 = arrayList.size();
        for (int i42 = 0; i42 < size13; i42++) {
            if (((Number) arrayList12.get(i42)).intValue() % 2 != 0) {
                Iterable iterable = (Iterable) arrayList10.get(i42);
                ArrayList arrayList14 = new ArrayList();
                for (Object obj20 : iterable) {
                    if (((Number) arrayList12.get(((Number) obj20).intValue())).intValue() == ((Number) arrayList12.get(i42)).intValue() - 1) {
                        arrayList14.add(obj20);
                    }
                }
                Iterator it8 = arrayList14.iterator();
                if (it8.hasNext()) {
                    next = it8.next();
                    if (it8.hasNext()) {
                        double doubleValue12 = ((Number) arrayList9.get(((Number) next).intValue())).doubleValue();
                        do {
                            Object next6 = it8.next();
                            double doubleValue13 = ((Number) arrayList9.get(((Number) next6).intValue())).doubleValue();
                            if (Double.compare(doubleValue12, doubleValue13) > 0) {
                                next = next6;
                                doubleValue12 = doubleValue13;
                            }
                        } while (it8.hasNext());
                    }
                } else {
                    next = null;
                }
                Integer num = (Integer) next;
                if (num != null) {
                    Object obj21 = hashMap2.get(num);
                    if (obj21 == null) {
                        obj21 = new ArrayList();
                        hashMap2.put(num, obj21);
                    }
                    ((Collection) obj21).add(arrayList13.get(i42));
                }
            }
        }
        yLL1s udFZ2CUi3 = oq9Xze3p.udFZ2CUi(arrayList);
        ArrayList arrayList15 = new ArrayList();
        Iterator it9 = udFZ2CUi3.iterator();
        while (true) {
            vga4y9f vga4y9fVar3 = (vga4y9f) it9;
            if (!vga4y9fVar3.QVd7WzeM) {
                break;
            }
            Object next7 = vga4y9fVar3.next();
            if (((Number) arrayList12.get(((Number) next7).intValue())).intValue() % 2 == 0) {
                arrayList15.add(next7);
            }
        }
        lPmhInb lpmhinb2 = new lPmhInb(0, (byte) 0);
        int size14 = arrayList15.size();
        int i43 = 0;
        while (i43 < size14) {
            Object obj22 = arrayList15.get(i43);
            i43++;
            int intValue2 = ((Number) obj22).intValue();
            int[] iArr8 = (int[]) arrayList13.get(intValue2);
            List list3 = (List) hashMap2.get(Integer.valueOf(intValue2));
            if (list3 == null) {
                list3 = isrlw8zyg4;
            }
            jFnKp(dArr7, v1apS(dArr7, iArr8, list3, z9), lpmhinb2);
            z9 = true;
        }
        ArrayList arrayList16 = new ArrayList(vughN.nRQYckxJL(arrayList15, 10));
        int size15 = arrayList15.size();
        int i44 = 0;
        while (i44 < size15) {
            Object obj23 = arrayList15.get(i44);
            i44++;
            arrayList16.add((int[]) arrayList13.get(((Number) obj23).intValue()));
        }
        Collection values2 = hashMap2.values();
        values2.getClass();
        return new rENLZK(dArr7, BVWVeKmIb.UwABhz(vughN.vm8bbaTX(values2), arrayList16), Arrays.copyOf(lpmhinb2.whjgU, lpmhinb2.ezDzCv6));
    }

    public static final long ETXmI(Bitmap bitmap, N0EFTfx n0EFTfx) {
        Bitmap bitmap2;
        int i = n0EFTfx.whjgU;
        int i2 = n0EFTfx.ezDzCv6;
        if (i == bitmap.getWidth() && i2 == bitmap.getHeight()) {
            bitmap2 = bitmap;
        } else {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
            createScaledBitmap.getClass();
            bitmap2 = createScaledBitmap;
        }
        try {
            int[] iArr = new int[i * i2];
            bitmap2.getPixels(iArr, 0, i, 0, 0, i, i2);
            DataModel_fWKegs fwkegs = new DataModel_fWKegs();
            DataModel_fWKegs fwkegs2 = new DataModel_fWKegs();
            DataModel_fWKegs fwkegs3 = new DataModel_fWKegs();
            DataModel_fWKegs fwkegs4 = new DataModel_fWKegs();
            if (n0EFTfx.whjgU()) {
                for (int i3 = 0; i3 < i2; i3++) {
                    for (int i4 = 0; i4 < i; i4++) {
                        if (n0EFTfx.f6rOkeW(i4, i3) >= 128) {
                            if (n0EFTfx.f6rOkeW(i4 - 1, i3) >= 128 && n0EFTfx.f6rOkeW(i4 + 1, i3) >= 128 && n0EFTfx.f6rOkeW(i4, i3 - 1) >= 128 && n0EFTfx.f6rOkeW(i4, i3 + 1) >= 128) {
                            }
                            HyZdy(fwkegs, fwkegs2, fwkegs3, fwkegs4, iArr[(i3 * i) + i4]);
                        }
                    }
                }
            }
            if (fwkegs4.ADIKda == 0) {
                for (int i5 = 0; i5 < i2; i5++) {
                    for (int i6 = 0; i6 < i; i6++) {
                        if (i6 == 0 || i5 == 0 || i6 == i - 1 || i5 == i2 - 1) {
                            HyZdy(fwkegs, fwkegs2, fwkegs3, fwkegs4, iArr[(i5 * i) + i6]);
                        }
                    }
                }
            }
            long j = fwkegs4.ADIKda;
            if (j == 0) {
                if (bitmap2 != bitmap) {
                    bitmap2.recycle();
                }
                return 4286611584L;
            }
            long j2 = ((fwkegs2.ADIKda / j) << 8) | ((fwkegs.ADIKda / j) << 16) | 4278190080L | (fwkegs3.ADIKda / j);
            if (bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            return j2;
        } finally {
        }
    }

    public static final int GzHHoVv(owCtUf owctuf, To5tjQ to5tjQ, int i) {
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        linkedHashMap.put("buffer", 0);
        linkedHashMap.put("byteOffset", Integer.valueOf(i));
        linkedHashMap.put("byteLength", Integer.valueOf(to5tjQ.QVd7WzeM - i));
        owctuf.LyrUgTu(gs0LuPN);
        return owctuf.f6rOkeW.size() - 1;
    }

    public static final void HyZdy(DataModel_fWKegs fwkegs, DataModel_fWKegs fwkegs2, DataModel_fWKegs fwkegs3, DataModel_fWKegs fwkegs4, int i) {
        fwkegs.ADIKda += (i >> 16) & 255;
        fwkegs2.ADIKda += (i >> 8) & 255;
        fwkegs3.ADIKda += i & 255;
        fwkegs4.ADIKda++;
    }

    public static List ICM9sxe(p1HJVeMJ1 p1hjvemj1) {
        p1hjvemj1.getClass();
        pqQzwqi3 pqqzwqi3 = new pqQzwqi3("kind", p1hjvemj1.f6rOkeW.ordinal(), TimelineKeyframeEngine.ezDzCv6, 3.0f, true);
        pqQzwqi3 pqqzwqi32 = new pqQzwqi3("intensity", p1hjvemj1.whjgU, TimelineKeyframeEngine.ezDzCv6, 100.0f, false);
        H2ruV h2ruV = p1hjvemj1.ezDzCv6;
        return oq9Xze3p.w1oFEcp8(pqqzwqi3, pqqzwqi32, new pqQzwqi3("color.r", h2ruV.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, 1.0f, false), new pqQzwqi3("color.g", h2ruV.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f, false), new pqQzwqi3("color.Ads_b", h2ruV.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, false), new pqQzwqi3("coneAngle", p1hjvemj1.ul9uLJUM, 1.0f, 179.0f, false), new pqQzwqi3("coneSoftness", p1hjvemj1.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f, false), new pqQzwqi3("falloff", p1hjvemj1.UgSSdblux ? 1.0f : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, true), new pqQzwqi3("radius", p1hjvemj1.HFMOOd6dn, 1.0f, 1000000.0f, false), new pqQzwqi3("castShadows", p1hjvemj1.pCMOplmOO ? 1.0f : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, true), new pqQzwqi3("shadowDarkness", p1hjvemj1.ADIKda, TimelineKeyframeEngine.ezDzCv6, 1.0f, false), new pqQzwqi3("shadowSoftness", p1hjvemj1.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, 4.0f, false));
    }

    public static Gs0LuPN Iae6nVod2(String str) {
        Object qTFpCLH;
        if (str != null) {
            try {
                qTFpCLH = UwABhz(str);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            Gs0LuPN gs0LuPN = (Gs0LuPN) qTFpCLH;
            if (gs0LuPN != null) {
                return gs0LuPN;
            }
        }
        return new Gs0LuPN();
    }

    public static double IexGxNR(double d, double d2, double d3, double d4) {
        double d5 = d - d3;
        double d6 = d2 - d4;
        return (d6 * d6) + (d5 * d5);
    }

    public static float[] IlzY9q(float[] fArr, m9fuUr m9fuur, float f, float f2, float f3, float f4, float f5, float f6) {
        fArr.getClass();
        m9fuur.getClass();
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        Matrix.translateM(fArr2, 0, m9fuur.f6rOkeW, m9fuur.whjgU, TimelineKeyframeEngine.ezDzCv6);
        Matrix.translateM(fArr2, 0, f5, f6, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr2, 0, m9fuur.l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        Matrix.scaleM(fArr2, 0, m9fuur.ezDzCv6, m9fuur.ul9uLJUM, 1.0f);
        Matrix.translateM(fArr2, 0, -f5, -f6, TimelineKeyframeEngine.ezDzCv6);
        Matrix.translateM(fArr2, 0, f, f2, TimelineKeyframeEngine.ezDzCv6);
        Matrix.scaleM(fArr2, 0, f3, f4, 1.0f);
        float[] fArr3 = new float[16];
        Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
        return fArr3;
    }

    public static double JDp16(double[] dArr, ArrayList arrayList, int i) {
        int size = arrayList.size();
        int intValue = ((Number) arrayList.get(((i + size) - 1) % size)).intValue();
        int intValue2 = ((Number) arrayList.get(i)).intValue();
        int intValue3 = ((Number) arrayList.get((i + 1) % size)).intValue();
        int i2 = intValue2 * 2;
        double d = dArr[i2];
        int i3 = intValue * 2;
        double d2 = d - dArr[i3];
        int i4 = intValue3 * 2;
        double d3 = dArr[i4 + 1];
        double d4 = dArr[i2 + 1];
        return ((d3 - d4) * d2) - ((dArr[i4] - d) * (d4 - dArr[i3 + 1]));
    }

    public static Graphics_bERKTYS2P JYycKj(Timeline_CIEeezFy cIEeezFy, xIoW1C xiow1c, long j) {
        VLibvLcJ vLibvLcJ = new VLibvLcJ(63, null);
        cIEeezFy.getClass();
        xiow1c.getClass();
        return vLibvLcJ.f6rOkeW(new cABbVyey9(wG8XtF(cIEeezFy, xiow1c, j), new qf9sQXl(cIEeezFy, 1), ofb4fG(cIEeezFy, xiow1c, j), true, false), cIEeezFy.f6rOkeW, wG8XtF(cIEeezFy, xiow1c, j));
    }

    public static float[] Je7HgT(float f, float f2, m9fuUr m9fuur, float[] fArr) {
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        Matrix.translateM(fArr2, 0, m9fuur.f6rOkeW, m9fuur.whjgU, -m9fuur.ADIKda);
        Matrix.translateM(fArr2, 0, f, f2, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr2, 0, m9fuur.l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        Matrix.rotateM(fArr2, 0, m9fuur.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr2, 0, m9fuur.AAWjF6fH, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        Matrix.scaleM(fArr2, 0, m9fuur.ezDzCv6, m9fuur.ul9uLJUM, 1.0f);
        Matrix.translateM(fArr2, 0, -f, -f2, TimelineKeyframeEngine.ezDzCv6);
        float[] fArr3 = new float[16];
        Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
        return fArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p1HJVeMJ1 Jtx7w0m(hykPaUvU hykpauvu, String str, p1HJVeMJ1 p1hjvemj1, long j, Timeline_DK9QFO dk9qfo) {
        String str2;
        boolean Ads_z;
        float f;
        float f2;
        hykPaUvU hykpauvu2;
        String str3;
        long j2;
        float f3;
        boolean z2;
        float f4;
        float f5;
        float f6;
        Timeline_DK9QFO dk9qfo2 = dk9qfo;
        str.getClass();
        p1hjvemj1.getClass();
        p1HJVeMJ1 p1hjvemj12 = p1hjvemj1;
        for (pqQzwqi3 pqqzwqi3 : ICM9sxe(p1hjvemj1)) {
            if (!hykpauvu.UgSSdblux(str, pqqzwqi3.f6rOkeW()).isEmpty() || (dk9qfo2 != null && dk9qfo2.f6rOkeW(str, pqqzwqi3.f6rOkeW()))) {
                String f6rOkeW = pqqzwqi3.f6rOkeW();
                float UI_f7 = pqqzwqi3.whjgU;
                float f8 = pqqzwqi3.ezDzCv6;
                float Ads_f9 = pqqzwqi3.ul9uLJUM;
                boolean z3 = pqqzwqi3.l844Z;
                if (dk9qfo2 != null) {
                    z2 = z3;
                    Float l844Z = dk9qfo2.l844Z(hykpauvu, str, f6rOkeW, j, new li92Nyw(hykpauvu, str, f6rOkeW, z3, UI_f7, f8, Ads_f9));
                    if (l844Z != null) {
                        f6 = l844Z.floatValue();
                        f5 = f8;
                        f4 = Ads_f9;
                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f6, f5, f4);
                        if (z2) {
                            j8bBm6Bc = (int) j8bBm6Bc;
                        }
                        p1hjvemj12 = kpJ6UDC(p1hjvemj12, pqqzwqi3.f6rOkeW(), j8bBm6Bc);
                        dk9qfo2 = dk9qfo;
                    } else {
                        str2 = f6rOkeW;
                        f = UI_f7;
                        f2 = f8;
                        Ads_z = z2;
                        hykpauvu2 = hykpauvu;
                        str3 = str;
                        f3 = Ads_f9;
                        j2 = j;
                    }
                } else {
                    str2 = f6rOkeW;
                    Ads_z = z3;
                    f = UI_f7;
                    f2 = f8;
                    hykpauvu2 = hykpauvu;
                    str3 = str;
                    j2 = j;
                    f3 = Ads_f9;
                }
                float ADIKda = Timeline_t78RT.ADIKda(hykpauvu2, str3, str2, Ads_z, f, f2, f3, j2);
                z2 = Ads_z;
                f4 = f3;
                f5 = f2;
                f6 = ADIKda;
                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f6, f5, f4);
                if (z2) {
                }
                p1hjvemj12 = kpJ6UDC(p1hjvemj12, pqqzwqi3.f6rOkeW(), j8bBm6Bc2);
                dk9qfo2 = dk9qfo;
            }
        }
        return p1hjvemj12;
    }

    public static boolean K54fJgGL(long j, List list) {
        list.getClass();
        if (list.size() >= 3) {
            long j2 = 4294967295L;
            char c = ' ';
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    long j3 = ((GXIrryl0) it.next()).f6rOkeW;
                    if (Math.abs(Float.intBitsToFloat((int) (j3 >> 32))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (j3 & 4294967295L))) <= Float.MAX_VALUE) {
                    }
                }
            }
            int size = list.size();
            int i = 0;
            boolean Ads_z = false;
            boolean z2 = false;
            while (i < size) {
                long j4 = ((GXIrryl0) list.get(i)).f6rOkeW;
                i++;
                long j5 = ((GXIrryl0) list.get(i % list.size())).f6rOkeW;
                float intBitsToFloat = Float.intBitsToFloat((int) (j5 >> c));
                char c2 = c;
                int i2 = (int) (j4 >> c2);
                long j6 = j2;
                int i3 = (int) (j4 & j6);
                float intBitsToFloat2 = ((Float.intBitsToFloat((int) (j & j6)) - Float.intBitsToFloat(i3)) * (intBitsToFloat - Float.intBitsToFloat(i2))) - ((Float.intBitsToFloat((int) (j >> c2)) - Float.intBitsToFloat(i2)) * (Float.intBitsToFloat((int) (j5 & j6)) - Float.intBitsToFloat(i3)));
                if (intBitsToFloat2 > TimelineKeyframeEngine.ezDzCv6) {
                    Ads_z = true;
                }
                if (intBitsToFloat2 < TimelineKeyframeEngine.ezDzCv6) {
                    z2 = true;
                }
                if (Ads_z && z2) {
                    return false;
                }
                c = c2;
                j2 = j6;
            }
            return true;
        }
        return false;
    }

    public static double K9OlLG(double[] dArr) {
        dArr.getClass();
        int length = dArr.length / 2;
        int i = 0;
        double d = 0.0d;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i * 2;
            int i4 = (i2 % length) * 2;
            d = x81uH1X.nccOKIk2y(dArr[i4], dArr[i3 + 1], dArr[i3] * dArr[i4 + 1], d);
            i = i2;
        }
        return d / 2.0d;
    }

    public static m9fuUr KGq6Kc274(Timeline_CIEeezFy cIEeezFy, String str, long j, xIoW1C xiow1c, long j2) {
        cIEeezFy.getClass();
        str.getClass();
        xiow1c.getClass();
        List list = cIEeezFy.f6rOkeW;
        float f = xiow1c.f6rOkeW;
        float f2 = xiow1c.whjgU;
        int i = xiow1c.ezDzCv6;
        list.getClass();
        return new psoBTDn(list, (f2 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))), f, f2, i).QVd7WzeM(new qf9sQXl(cIEeezFy, 1), str, j, ofb4fG(cIEeezFy, xiow1c, j2));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ib3rYY Kw4VCW3(hykPaUvU hykpauvu, String str, ib3rYY ib3ryy, long j, Timeline_DK9QFO dk9qfo) {
        Map map;
        u6rhnCywH u6rhncywh;
        DataModel_yluye yluyeVar;
        float f;
        float VqSO4Lt2;
        float f2;
        float VqSO4Lt3;
        u6rhnCywH f6rOkeW;
        List list = ib3ryy.pCMOplmOO;
        if (!list.isEmpty()) {
            ArrayList arrayList = null;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    oq9Xze3p.Je7HgT();
                    throw null;
                }
                u6rhnCywH u6rhncywh2 = (u6rhnCywH) obj;
                String str2 = u6rhncywh2.f6rOkeW;
                Djsh1Uwy djsh1Uwy = u6rhncywh2.ezDzCv6;
                DataModel_yluye mGCpGuKJ = mGCpGuKJ(hykpauvu, str, str2, u6rhncywh2.UgSSdblux, u6rhncywh2.HFMOOd6dn, j, dk9qfo);
                boolean Ads_z = mGCpGuKJ != null || LyrUgTu(dk9qfo, hykpauvu, str, H6OWkXZ5h.VqSO4Lt("pin:", str2, ":pos.x"));
                boolean z2 = mGCpGuKJ != null || LyrUgTu(dk9qfo, hykpauvu, str, H6OWkXZ5h.VqSO4Lt("pin:", str2, ":pos.y"));
                boolean z3 = djsh1Uwy == Djsh1Uwy.FRONT && LyrUgTu(dk9qfo, hykpauvu, str, H6OWkXZ5h.VqSO4Lt("pin:", str2, ":front"));
                boolean Ads_z4 = djsh1Uwy == Djsh1Uwy.BEND || djsh1Uwy == Djsh1Uwy.FREE;
                boolean z5 = Ads_z4 && LyrUgTu(dk9qfo, hykpauvu, str, H6OWkXZ5h.VqSO4Lt("pin:", str2, ":rot"));
                boolean z6 = Ads_z4 && LyrUgTu(dk9qfo, hykpauvu, str, H6OWkXZ5h.VqSO4Lt("pin:", str2, ":scale"));
                if (Ads_z || z2 || z3 || z5 || z6) {
                    Map map2 = u6rhncywh2.ADIKda;
                    if (z3) {
                        u6rhncywh = u6rhncywh2;
                        yluyeVar = mGCpGuKJ;
                        map = H6OWkXZ5h.u7AVZt5("front", Float.valueOf(UhKhm3qDn(hykpauvu, str, u6rhncywh, j, dk9qfo)), map2);
                    } else {
                        map = map2;
                        u6rhncywh = u6rhncywh2;
                        yluyeVar = mGCpGuKJ;
                    }
                    if (z5) {
                        map = H6OWkXZ5h.u7AVZt5("rot", Float.valueOf(vw9q9qHLp(hykpauvu, str, u6rhncywh, j, dk9qfo)), map);
                    }
                    if (z6) {
                        map = H6OWkXZ5h.u7AVZt5("scale", Float.valueOf(jaf6vzc1U(hykpauvu, str, u6rhncywh, j, dk9qfo)), map);
                    }
                    Map map3 = map;
                    if (yluyeVar != null) {
                        f = ((Number) yluyeVar.ADIKda).floatValue();
                    } else if (Ads_z) {
                        VqSO4Lt2 = VqSO4Lt(hykpauvu, str, u6rhncywh, true, j, dk9qfo);
                        if (yluyeVar == null) {
                            f2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                        } else if (z2) {
                            VqSO4Lt3 = VqSO4Lt(hykpauvu, str, u6rhncywh, false, j, dk9qfo);
                            f6rOkeW = u6rhnCywH.f6rOkeW(u6rhncywh, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, VqSO4Lt2, VqSO4Lt3, false, map3, null, 671);
                            if (!f6rOkeW.equals(u6rhncywh)) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList(list);
                                }
                                arrayList.set(i, f6rOkeW);
                            }
                        } else {
                            f2 = u6rhncywh.HFMOOd6dn;
                        }
                        VqSO4Lt3 = f2;
                        f6rOkeW = u6rhnCywH.f6rOkeW(u6rhncywh, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, VqSO4Lt2, VqSO4Lt3, false, map3, null, 671);
                        if (!f6rOkeW.equals(u6rhncywh)) {
                        }
                    } else {
                        f = u6rhncywh.UgSSdblux;
                    }
                    VqSO4Lt2 = f;
                    if (yluyeVar == null) {
                    }
                    VqSO4Lt3 = f2;
                    f6rOkeW = u6rhnCywH.f6rOkeW(u6rhncywh, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, VqSO4Lt2, VqSO4Lt3, false, map3, null, 671);
                    if (!f6rOkeW.equals(u6rhncywh)) {
                    }
                }
                i = i2;
            }
            if (arrayList != null) {
                return ib3rYY.f6rOkeW(ib3ryy, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, null, 383);
            }
        }
        return ib3ryy;
    }

    public static int LjzdkTaiR(double[] dArr, ArrayList arrayList, int i, int i2) {
        int intValue = ((Number) arrayList.get(i)).intValue();
        int size = arrayList.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = intValue * 2;
            int intValue2 = ((Number) arrayList.get(i4)).intValue() * 2;
            if (dArr[i5] == dArr[intValue2] && dArr[i5 + 1] == dArr[intValue2 + 1] && tGbU5au(dArr, arrayList, i4, i2) && (i3 < 0 || (rDKpR1(dArr, ((Number) arrayList.get(((arrayList.size() + i3) - 1) % arrayList.size())).intValue(), ((Number) arrayList.get(i3)).intValue(), ((Number) arrayList.get(((arrayList.size() + i4) - 1) % arrayList.size())).intValue()) > 0.0d && rDKpR1(dArr, ((Number) arrayList.get((i4 + 1) % arrayList.size())).intValue(), ((Number) arrayList.get(i3)).intValue(), ((Number) arrayList.get((i3 + 1) % arrayList.size())).intValue()) > 0.0d))) {
                i3 = i4;
            }
        }
        return i3 >= 0 ? i3 : i;
    }

    public static boolean LyrUgTu(Timeline_DK9QFO dk9qfo, hykPaUvU hykpauvu, String str, String str2) {
        if (hykpauvu.UgSSdblux(str, str2).isEmpty()) {
            return (dk9qfo == null || dk9qfo.l844Z(hykpauvu, str, str2, 0L, new kyv9TVr(0)) == null) ? false : true;
        }
        return true;
    }

    public static float M2b6zB(float f, float f2, float f3, float f4, float f5) {
        return (f2 * f4) + H6OWkXZ5h.YjE2wtb2(f2, f3, f, f5);
    }

    public static byte[] MknLd6D(oc864eBag oc864ebag, rQxAQQ rqxaqq, Yuw8yeiD yuw8yeiD) {
        return SVzd8(oc864ebag, false, false, null, rqxaqq, yuw8yeiD);
    }

    public static ArrayList NrZbcH(Timeline_CIEeezFy cIEeezFy, String str, long j, xIoW1C xiow1c, long j2, Graphics_vIPEtc6 vipetc6) {
        cIEeezFy.getClass();
        str.getClass();
        xiow1c.getClass();
        qf9sQXl qf9sqxl = new qf9sQXl(cIEeezFy, 1);
        List list = (List) cIEeezFy.efpUr.get(str);
        if (list == null) {
            list = iSrlW8ZYG.ADIKda;
        }
        return EffectDef_r20.UhKhm3qDn(qf9sqxl, str, list, j, ofb4fG(cIEeezFy, xiow1c, j2), vipetc6, new QoGMi(cIEeezFy.f6rOkeW));
    }

    public static ngElQn NypfFTf(wrznDVW wrzndvw, List list, dLG4I dlg4i) {
        Object obj;
        wrzndvw.getClass();
        list.getClass();
        String str = wrzndvw.AAWjF6fH;
        if (str != null) {
            ArrayList arrayList = new ArrayList(2);
            HashSet hashSet = new HashSet();
            while (str != null && hashSet.add(str)) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str)) {
                        break;
                    }
                }
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                if (wrzndvw2 == null) {
                    break;
                }
                In7KqTJb in7KqTJb = (In7KqTJb) dlg4i.invoke(wrzndvw2);
                if (in7KqTJb != null) {
                    arrayList.add(in7KqTJb);
                }
                str = wrzndvw2.AAWjF6fH;
            }
            if (!arrayList.isEmpty()) {
                return new ngElQn(arrayList);
            }
        }
        return null;
    }

    public static float O6GpiiET(yNf4kkN ynf4kkn, float f, float f2) {
        lxsqNz lxsqnz = ynf4kkn.O6GpiiET;
        if (lxsqnz != null && lxsqnz != null && ynf4kkn.K9OlLG == null) {
            int i = z8uvgnw0.f6rOkeW[lxsqnz.whjgU.ordinal()];
            if (i == 1) {
                return TimelineKeyframeEngine.ezDzCv6;
            }
            if (i != 2) {
                if (i == 3) {
                    return f - f2;
                }
                Analytics_hLre3N.ADIKda();
                return TimelineKeyframeEngine.ezDzCv6;
            }
        }
        return (f - f2) / 2.0f;
    }

    public static float[] OOSfM96gc(float f, float f2, float f3, float f4, float f5, float f6) {
        double radians = Math.toRadians(f);
        double radians2 = Math.toRadians(f2);
        double radians3 = Math.toRadians(f3);
        double d = f5;
        double d2 = f6;
        double cos = (Math.cos(radians) * d) - (Math.sin(radians) * d2);
        double cos2 = (Math.cos(radians) * d2) + (Math.sin(radians) * d);
        double sin = (Math.sin(radians2) * cos2) + (Math.cos(radians2) * f4);
        return new float[]{(float) ((Math.cos(radians3) * sin) - (Math.sin(radians3) * cos)), (float) ((Math.cos(radians3) * cos) + (Math.sin(radians3) * sin)), (float) ((Math.cos(radians2) * cos2) + (Math.sin(radians2) * (-f4)))};
    }

    public static float[] OR3ZV9Ue(m9fuUr m9fuur, float f, float f2, float f3, float f4, float f5, float f6) {
        m9fuur.getClass();
        float UI_f7 = m9fuur.HFMOOd6dn * f;
        float f8 = m9fuur.pCMOplmOO * f2;
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        Matrix.translateM(fArr, 0, m9fuur.f6rOkeW, m9fuur.whjgU, -m9fuur.ADIKda);
        Matrix.translateM(fArr, 0, UI_f7, f8, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr, 0, m9fuur.l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        Matrix.rotateM(fArr, 0, m9fuur.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr, 0, m9fuur.AAWjF6fH, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        Matrix.scaleM(fArr, 0, m9fuur.ezDzCv6, m9fuur.ul9uLJUM, 1.0f);
        Matrix.translateM(fArr, 0, -UI_f7, -f8, TimelineKeyframeEngine.ezDzCv6);
        Matrix.translateM(fArr, 0, f3, f4, TimelineKeyframeEngine.ezDzCv6);
        Matrix.scaleM(fArr, 0, f5, f6, 1.0f);
        return fArr;
    }

    public static final Bitmap QVd7WzeM(File file, int i) {
        int i2;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i3 = options.outWidth;
        if (i3 <= 0 || (i2 = options.outHeight) <= 0) {
            return null;
        }
        rQxAQQ.pCMOplmOO.getClass();
        rQxAQQ.f6rOkeW(i3 * i2, 64000000L, "image pixels");
        int tGbU5au = EffectDef_vg0.tGbU5au(Math.max(options.outWidth, options.outHeight), i);
        String absolutePath = file.getAbsolutePath();
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = tGbU5au;
        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options2.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath, options2);
        if (decodeFile == null) {
            return null;
        }
        float min = Math.min(1.0f, i / Math.max(decodeFile.getWidth(), decodeFile.getHeight()));
        if (min < 1.0f) {
            int JYycKj = ModelVideoImportPipeline.JYycKj(decodeFile.getWidth() * min);
            if (JYycKj < 1) {
                JYycKj = 1;
            }
            int JYycKj2 = ModelVideoImportPipeline.JYycKj(decodeFile.getHeight() * min);
            if (JYycKj2 < 1) {
                JYycKj2 = 1;
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeFile, JYycKj, JYycKj2, true);
            createScaledBitmap.getClass();
            if (createScaledBitmap != decodeFile) {
                decodeFile.recycle();
            }
            decodeFile = createScaledBitmap;
        }
        String absolutePath2 = file.getAbsolutePath();
        absolutePath2.getClass();
        return EffectDef_vg0.wZgCypW(decodeFile, EffectDef_vg0.QsFrG(absolutePath2));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float QsFrG(m9fuUr m9fuur, float f, float f2, boolean Ads_z, float f3, float f4, ixiNe ixine) {
        boolean z2;
        int i;
        m9fuur.getClass();
        ixine.getClass();
        float max = Math.max(Math.abs(m9fuur.ezDzCv6), Math.abs(m9fuur.ul9uLJUM));
        if (m9fuur.ADIKda == TimelineKeyframeEngine.ezDzCv6 && m9fuur.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6 && m9fuur.QVd7WzeM == TimelineKeyframeEngine.ezDzCv6) {
            if (ixine.equals(ixiNe.ADIKda)) {
                z2 = false;
                if (Ads_z && z2 && f >= 1.0f && f2 >= 1.0f) {
                    float[] CaRhJh1 = CaRhJh1(f, f2, m9fuur, vMWSEP5G(f3, f4, ixine));
                    float[] fArr = new float[4];
                    float[] fArr2 = new float[4];
                    float[] fArr3 = new float[4];
                    i = 0;
                    while (i < 4) {
                        int i2 = i;
                        Matrix.multiplyMV(fArr, 0, CaRhJh1, 0, new float[]{(i == 1 || i == 3) ? f : 0.0f, i >= 2 ? f2 : 0.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, 0);
                        float f5 = fArr[3];
                        if (f5 > 1.0E-4f) {
                            fArr2[i2] = ((fArr[0] / f5) * f3) / 2.0f;
                            fArr3[i2] = (((-fArr[1]) / f5) * f4) / 2.0f;
                            i = i2 + 1;
                        }
                    }
                    return Math.max(Math.max((float) Math.hypot(fArr2[1] - fArr2[0], fArr3[1] - fArr3[0]), (float) Math.hypot(fArr2[3] - fArr2[2], fArr3[3] - fArr3[2])) / f, Math.max((float) Math.hypot(fArr2[2] - fArr2[0], fArr3[2] - fArr3[0]), (float) Math.hypot(fArr2[3] - fArr2[1], fArr3[3] - fArr3[1])) / f2);
                }
                return max;
            }
        }
        z2 = true;
        if (Ads_z) {
            float[] CaRhJh12 = CaRhJh1(f, f2, m9fuur, vMWSEP5G(f3, f4, ixine));
            float[] fArr4 = new float[4];
            float[] fArr22 = new float[4];
            float[] fArr32 = new float[4];
            i = 0;
            while (i < 4) {
            }
            return Math.max(Math.max((float) Math.hypot(fArr22[1] - fArr22[0], fArr32[1] - fArr32[0]), (float) Math.hypot(fArr22[3] - fArr22[2], fArr32[3] - fArr32[2])) / f, Math.max((float) Math.hypot(fArr22[2] - fArr22[0], fArr32[2] - fArr32[0]), (float) Math.hypot(fArr22[3] - fArr22[1], fArr32[3] - fArr32[1])) / f2);
        }
        return max;
    }

    public static Map RB9Whqf(Timeline_CIEeezFy cIEeezFy, long j, xIoW1C xiow1c, long j2, Graphics_vIPEtc6 vipetc6) {
        cIEeezFy.getClass();
        xiow1c.getClass();
        return EffectDef_r20.ABtCvv(new qf9sQXl(cIEeezFy, 1), cIEeezFy.efpUr, j, ofb4fG(cIEeezFy, xiow1c, j2), vipetc6, new QoGMi(cIEeezFy.f6rOkeW));
    }

    public static float[] RJNeFuOXC(float[] fArr, m9fuUr m9fuur, float f, float f2, float f3, float f4, float f5, float f6) {
        m9fuur.getClass();
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        Matrix.translateM(fArr2, 0, m9fuur.f6rOkeW, m9fuur.whjgU, -m9fuur.ADIKda);
        Matrix.translateM(fArr2, 0, f5, f6, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr2, 0, m9fuur.l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        Matrix.rotateM(fArr2, 0, m9fuur.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr2, 0, m9fuur.AAWjF6fH, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        Matrix.scaleM(fArr2, 0, m9fuur.ezDzCv6, m9fuur.ul9uLJUM, 1.0f);
        Matrix.translateM(fArr2, 0, -f5, -f6, TimelineKeyframeEngine.ezDzCv6);
        Matrix.translateM(fArr2, 0, f, f2, TimelineKeyframeEngine.ezDzCv6);
        Matrix.scaleM(fArr2, 0, f3, f4, 1.0f);
        float[] fArr3 = new float[16];
        Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
        return fArr3;
    }

    public static byte[] SVzd8(oc864eBag oc864ebag, boolean Ads_z, boolean z2, byte[] bArr, rQxAQQ rqxaqq, Yuw8yeiD yuw8yeiD) {
        int i = 0;
        oc864ebag.getClass();
        int[] iArr = oc864ebag.whjgU;
        rqxaqq.getClass();
        ArrayList arrayList = oc864ebag.f6rOkeW;
        int size = arrayList.size();
        String str = null;
        byte[] bArr2 = (bArr == null || !z2) ? null : bArr;
        if (bArr2 != null) {
            String l844Z = Model3D_OZONsd7K.l844Z(bArr2);
            if (l844Z == null) {
                EffectDef_mkhcLAB.Je7HgT("image encoding");
                throw null;
            }
            str = l844Z;
        }
        long length = (iArr.length * 4) + (size * ((Ads_z ? 16 : 0) + 24 + (z2 ? 8 : 0))) + (bArr2 != null ? bArr2.length + 3 : 0L);
        rQxAQQ.f6rOkeW(length, rqxaqq.l844Z, "file bytes");
        char c = 3;
        To5tjQ to5tjQ = new To5tjQ((int) length, 3);
        byte[] bArr3 = to5tjQ.AAWjF6fH;
        owCtUf owctuf = new owCtUf();
        owCtUf owctuf2 = new owCtUf();
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        int i2 = to5tjQ.QVd7WzeM;
        while (i < size) {
            char c2 = c;
            if (i % 4096 == 0) {
                yuw8yeiD.f6rOkeW();
            }
            bLo1z0 blo1z0 = (bLo1z0) arrayList.get(i);
            blo1z0.getClass();
            to5tjQ.UgSSdblux(blo1z0.f6rOkeW);
            i++;
            c = c2;
        }
        tDwmhV29(owctuf2, GzHHoVv(owctuf, to5tjQ, i2), 5126, size, "VEC3");
        int size2 = owctuf2.f6rOkeW.size() - 1;
        x2H0KUDb1 ABtCvv = EffectDef_IbZHUkiv.ABtCvv(arrayList);
        H2ruV h2ruV = ABtCvv.whjgU;
        H2ruV h2ruV2 = ABtCvv.f6rOkeW;
        Gs0LuPN ul9uLJUM = owctuf2.ul9uLJUM(size2);
        String str2 = str;
        byte[] bArr4 = bArr2;
        ul9uLJUM.v1apS(new owCtUf(oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV2.f6rOkeW), Float.valueOf(h2ruV2.whjgU), Float.valueOf(h2ruV2.ezDzCv6))), "min");
        ul9uLJUM.v1apS(new owCtUf(oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV.f6rOkeW), Float.valueOf(h2ruV.whjgU), Float.valueOf(h2ruV.ezDzCv6))), "max");
        Integer valueOf = Integer.valueOf(size2);
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        linkedHashMap.put("POSITION", valueOf);
        int i3 = to5tjQ.QVd7WzeM;
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 % 4096 == 0) {
                yuw8yeiD.f6rOkeW();
            }
            bLo1z0 blo1z02 = (bLo1z0) arrayList.get(i4);
            blo1z02.getClass();
            to5tjQ.UgSSdblux(blo1z02.whjgU);
        }
        tDwmhV29(owctuf2, GzHHoVv(owctuf, to5tjQ, i3), 5126, size, "VEC3");
        linkedHashMap.put("NORMAL", Integer.valueOf(r2.size() - 1));
        if (Ads_z) {
            int i5 = to5tjQ.QVd7WzeM;
            for (int i6 = 0; i6 < size; i6++) {
                if (i6 % 4096 == 0) {
                    yuw8yeiD.f6rOkeW();
                }
                bLo1z0 blo1z03 = (bLo1z0) arrayList.get(i6);
                blo1z03.getClass();
                to5tjQ.ezDzCv6(blo1z03.HFMOOd6dn);
                to5tjQ.ezDzCv6(blo1z03.pCMOplmOO);
                to5tjQ.ezDzCv6(blo1z03.ADIKda);
                to5tjQ.ezDzCv6(blo1z03.AAWjF6fH);
            }
            tDwmhV29(owctuf2, GzHHoVv(owctuf, to5tjQ, i5), 5126, size, "VEC4");
            linkedHashMap.put("COLOR_0", Integer.valueOf(r2.size() - 1));
        }
        if (z2) {
            int i7 = to5tjQ.QVd7WzeM;
            for (int Ads_i8 = 0; Ads_i8 < size; Ads_i8++) {
                if (Ads_i8 % 4096 == 0) {
                    yuw8yeiD.f6rOkeW();
                }
                bLo1z0 blo1z04 = (bLo1z0) arrayList.get(Ads_i8);
                blo1z04.getClass();
                to5tjQ.ezDzCv6(blo1z04.l844Z);
                to5tjQ.ezDzCv6(blo1z04.UgSSdblux);
            }
            tDwmhV29(owctuf2, GzHHoVv(owctuf, to5tjQ, i7), 5126, size, "VEC2");
            linkedHashMap.put("TEXCOORD_0", Integer.valueOf(r2.size() - 1));
        }
        owCtUf owctuf3 = new owCtUf();
        Iterator it = oc864ebag.ezDzCv6.iterator();
        while (true) {
            int UI_i9 = 4;
            if (!it.hasNext()) {
                break;
            }
            WZGFILxZ1 wZGFILxZ1 = (WZGFILxZ1) it.next();
            yuw8yeiD.f6rOkeW();
            int i10 = to5tjQ.QVd7WzeM;
            int i11 = wZGFILxZ1.f6rOkeW;
            int i12 = wZGFILxZ1.whjgU;
            int i13 = i11 + i12;
            while (i11 < i13) {
                int i14 = iArr[i11];
                int i15 = 0;
                while (i15 < UI_i9) {
                    int i16 = UI_i9;
                    int i17 = to5tjQ.QVd7WzeM;
                    to5tjQ.QVd7WzeM = i17 + 1;
                    bArr3[i17] = (byte) (i14 >>> (i15 * 8));
                    i15++;
                    UI_i9 = i16;
                    it = it;
                }
                i11++;
            }
            Iterator it2 = it;
            int i18 = UI_i9;
            tDwmhV29(owctuf2, GzHHoVv(owctuf, to5tjQ, i10), 5125, i12, "SCALAR");
            Gs0LuPN gs0LuPN2 = new Gs0LuPN();
            gs0LuPN2.v1apS(gs0LuPN, "attributes");
            Integer valueOf2 = Integer.valueOf(r2.size() - 1);
            LinkedHashMap linkedHashMap2 = gs0LuPN2.f6rOkeW;
            linkedHashMap2.put("indices", valueOf2);
            linkedHashMap2.put("material", 0);
            linkedHashMap2.put("mode", Integer.valueOf(i18));
            owctuf3.LyrUgTu(gs0LuPN2);
            it = it2;
        }
        Gs0LuPN gs0LuPN3 = new Gs0LuPN();
        gs0LuPN3.f6rOkeW.put("metallicFactor", 0);
        gs0LuPN3.LjzdkTaiR("roughnessFactor", 0.7d);
        Gs0LuPN gs0LuPN4 = new Gs0LuPN();
        gs0LuPN4.v1apS("material", "name");
        gs0LuPN4.v1apS(gs0LuPN3, "pbrMetallicRoughness");
        gs0LuPN4.f6rOkeW.put("doubleSided", Boolean.TRUE);
        Gs0LuPN gs0LuPN5 = new Gs0LuPN();
        Gs0LuPN gs0LuPN6 = new Gs0LuPN();
        gs0LuPN6.v1apS("2.0", AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION);
        gs0LuPN6.v1apS("Keyflow mesh import", "generator");
        gs0LuPN5.v1apS(gs0LuPN6, AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_ASSET);
        gs0LuPN5.f6rOkeW.put("scene", 0);
        owCtUf owctuf4 = new owCtUf();
        Gs0LuPN gs0LuPN7 = new Gs0LuPN();
        gs0LuPN7.v1apS(new owCtUf(Timeline_xc1.LjzdkTaiR(0)), "nodes");
        owctuf4.f6rOkeW.add(gs0LuPN7);
        gs0LuPN5.v1apS(owctuf4, "scenes");
        owCtUf owctuf5 = new owCtUf();
        Gs0LuPN gs0LuPN8 = new Gs0LuPN();
        gs0LuPN8.f6rOkeW.put("mesh", 0);
        owctuf5.f6rOkeW.add(gs0LuPN8);
        gs0LuPN5.v1apS(owctuf5, "nodes");
        owCtUf owctuf6 = new owCtUf();
        Gs0LuPN gs0LuPN9 = new Gs0LuPN();
        gs0LuPN9.v1apS(owctuf3, "primitives");
        owctuf6.f6rOkeW.add(gs0LuPN9);
        gs0LuPN5.v1apS(owctuf6, "meshes");
        owCtUf owctuf7 = new owCtUf();
        owctuf7.f6rOkeW.add(gs0LuPN4);
        gs0LuPN5.v1apS(owctuf7, "materials");
        if (bArr4 != null) {
            int i19 = ((to5tjQ.QVd7WzeM + 3) / 4) * 4;
            to5tjQ.QVd7WzeM = i19;
            vgE25n5N.QsFrG(bArr4, bArr3, i19, 12);
            to5tjQ.QVd7WzeM += bArr4.length;
            owCtUf owctuf8 = new owCtUf();
            Gs0LuPN gs0LuPN10 = new Gs0LuPN();
            gs0LuPN10.f6rOkeW.put("bufferView", Integer.valueOf(GzHHoVv(owctuf, to5tjQ, i19)));
            gs0LuPN10.v1apS(str2, "mimeType");
            owctuf8.f6rOkeW.add(gs0LuPN10);
            gs0LuPN5.v1apS(owctuf8, "images");
            owCtUf owctuf9 = new owCtUf();
            Gs0LuPN gs0LuPN11 = new Gs0LuPN();
            gs0LuPN11.f6rOkeW.put("source", 0);
            owctuf9.f6rOkeW.add(gs0LuPN11);
            gs0LuPN5.v1apS(owctuf9, "textures");
            Gs0LuPN gs0LuPN12 = new Gs0LuPN();
            gs0LuPN12.f6rOkeW.put("index", 0);
            gs0LuPN3.v1apS(gs0LuPN12, "baseColorTexture");
        }
        gs0LuPN5.v1apS(owctuf, "bufferViews");
        gs0LuPN5.v1apS(owctuf2, "accessors");
        owCtUf owctuf10 = new owCtUf();
        Gs0LuPN gs0LuPN13 = new Gs0LuPN();
        gs0LuPN13.f6rOkeW.put("byteLength", Integer.valueOf(to5tjQ.QVd7WzeM));
        owctuf10.f6rOkeW.add(gs0LuPN13);
        gs0LuPN5.v1apS(owctuf10, "buffers");
        List list = Model3D_OZONsd7K.f6rOkeW;
        return Model3D_OZONsd7K.whjgU(gs0LuPN5, Arrays.copyOf(bArr3, to5tjQ.QVd7WzeM), rqxaqq);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float UhKhm3qDn(hykPaUvU hykpauvu, String str, u6rhnCywH u6rhncywh, long j, Timeline_DK9QFO dk9qfo) {
        float f;
        String str2;
        boolean Ads_z;
        float f2;
        float f3;
        float ADIKda;
        float f4;
        hykpauvu.getClass();
        str.getClass();
        String VqSO4Lt2 = H6OWkXZ5h.VqSO4Lt("pin:", u6rhncywh.f6rOkeW, ":front");
        Map map = u6rhncywh.ADIKda;
        map.getClass();
        Float f5 = (Float) map.get("front");
        if (f5 != null) {
            if (Math.abs(f5.floatValue()) > Float.MAX_VALUE) {
                f5 = null;
            }
            if (f5 != null) {
                f = f5.floatValue();
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, -100.0f, 100.0f);
                float f6 = 100.0f;
                if (dk9qfo == null) {
                    Float l844Z = dk9qfo.l844Z(hykpauvu, str, VqSO4Lt2, j, new li92Nyw(hykpauvu, str, VqSO4Lt2, false, j8bBm6Bc, -100.0f, 100.0f));
                    if (l844Z != null) {
                        ADIKda = l844Z.floatValue();
                        f4 = -100.0f;
                        return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f4, f6);
                    }
                    f2 = j8bBm6Bc;
                    f3 = -100.0f;
                    str2 = VqSO4Lt2;
                    Ads_z = false;
                } else {
                    str2 = VqSO4Lt2;
                    Ads_z = false;
                    f2 = j8bBm6Bc;
                    f3 = -100.0f;
                }
                ADIKda = Timeline_t78RT.ADIKda(hykpauvu, str, str2, Ads_z, f2, f3, 100.0f, j);
                f6 = 100.0f;
                f4 = f3;
                return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f4, f6);
            }
        }
        f = 50.0f;
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f, -100.0f, 100.0f);
        float f62 = 100.0f;
        if (dk9qfo == null) {
        }
        ADIKda = Timeline_t78RT.ADIKda(hykpauvu, str, str2, Ads_z, f2, f3, 100.0f, j);
        f62 = 100.0f;
        f4 = f3;
        return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f4, f62);
    }

    public static Gs0LuPN UwABhz(String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object ul9uLJUM = new K6fzuJ(2, str, false).ul9uLJUM();
        if (!(ul9uLJUM instanceof Gs0LuPN)) {
            throw new GWv0u("Value " + ul9uLJUM + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM.getClass()).f6rOkeW() + " cannot be converted to JSONObject", 6);
        }
        linkedHashMap.putAll(((Gs0LuPN) ul9uLJUM).f6rOkeW);
        Object obj = linkedHashMap.get("presets");
        if (obj == null) {
            throw new GWv0u("No value for ".concat("presets"), 6);
        }
        Gs0LuPN gs0LuPN = obj instanceof Gs0LuPN ? (Gs0LuPN) obj : null;
        if (gs0LuPN != null) {
            return gs0LuPN;
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2("presets", obj, "JSONObject");
    }

    public static float VqSO4Lt(hykPaUvU hykpauvu, String str, u6rhnCywH u6rhncywh, boolean Ads_z, long j, Timeline_DK9QFO dk9qfo) {
        String str2;
        boolean z2;
        float f;
        float f2;
        float ADIKda;
        float f3;
        hykpauvu.getClass();
        str.getClass();
        u6rhncywh.getClass();
        String str3 = u6rhncywh.f6rOkeW;
        DataModel_yluye mGCpGuKJ = mGCpGuKJ(hykpauvu, str, str3, u6rhncywh.UgSSdblux, u6rhncywh.HFMOOd6dn, j, dk9qfo);
        if (mGCpGuKJ != null) {
            return ((Number) (Ads_z ? mGCpGuKJ.ADIKda : mGCpGuKJ.AAWjF6fH)).floatValue();
        }
        String VqSO4Lt2 = H6OWkXZ5h.VqSO4Lt("pin:", str3, Ads_z ? ":pos.x" : ":pos.y");
        float f4 = Ads_z ? u6rhncywh.UgSSdblux : u6rhncywh.HFMOOd6dn;
        float f5 = 1.0E7f;
        if (dk9qfo != null) {
            Float l844Z = dk9qfo.l844Z(hykpauvu, str, VqSO4Lt2, j, new li92Nyw(hykpauvu, str, VqSO4Lt2, false, f4, -1.0E7f, 1.0E7f));
            if (l844Z != null) {
                ADIKda = l844Z.floatValue();
                f3 = -1.0E7f;
                return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f3, f5);
            }
            f = f4;
            f2 = -1.0E7f;
            str2 = VqSO4Lt2;
            z2 = false;
        } else {
            str2 = VqSO4Lt2;
            z2 = false;
            f = f4;
            f2 = -1.0E7f;
        }
        ADIKda = Timeline_t78RT.ADIKda(hykpauvu, str, str2, z2, f, f2, 1.0E7f, j);
        f5 = 1.0E7f;
        f3 = f2;
        return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f3, f5);
    }

    public static boolean WAs82OgJ(wrznDVW wrzndvw, m9fuUr m9fuur, ixiNe ixine) {
        if (wrzndvw.ETXmI) {
            return (m9fuur.ADIKda == TimelineKeyframeEngine.ezDzCv6 && m9fuur.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6 && m9fuur.QVd7WzeM == TimelineKeyframeEngine.ezDzCv6 && ixine.equals(ixiNe.ADIKda)) ? false : true;
        }
        return false;
    }

    public static HZG6iE9 WfEYtijf(wrznDVW wrzndvw, m9fuUr m9fuur, float f, float f2, ixiNe ixine) {
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
        if (upkbnef != null) {
            PoseTrack_gUo9vfan guo9vfan = upkbnef.f6rOkeW;
            guo9vfan.getClass();
            m9fuur.getClass();
            ixine.getClass();
            return new UKQCA0Nk(f, f2, 1, DepthMeshTextureRenderer.BeCsUfuE(DepthMeshTextureRenderer.wZgCypW(f, f2, ixine, 8), EffectDef_vg0.HyZdy(m9fuur, guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO)));
        }
        float whjgU = f6rOkeW.whjgU();
        float f6rOkeW2 = f6rOkeW.f6rOkeW();
        m9fuur.getClass();
        Graphics_CemLrv cemLrv = new Graphics_CemLrv(16, new OYFP5(GLRender_Nah0nt.IexGxNR(m9fuur, whjgU, f6rOkeW2)));
        if (WAs82OgJ(wrzndvw, m9fuur, ixine)) {
            return new iAFHV(new float[4], new float[4], CaRhJh1(f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), m9fuur, vMWSEP5G(f, f2, ixine)), cemLrv, f, f2, 1);
        }
        return cemLrv;
    }

    public static PoseTrack_YF7Lw YjE2wtb2(Gs0LuPN gs0LuPN, String str, Graphics_EP5YqZ eP5YqZ) {
        owCtUf owctuf;
        String str2;
        owCtUf owctuf2;
        String str3;
        String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(gs0LuPN.rj2oTU("name", "")).toString());
        if (DVehOvVpO.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("points");
        if (LyrUgTu2 == null) {
            LyrUgTu2 = new owCtUf();
        }
        int size = LyrUgTu2.f6rOkeW.size();
        int i = 0;
        while (i < size && arrayList.size() < 16) {
            Gs0LuPN AAWjF6fH2 = LyrUgTu2.AAWjF6fH(i);
            if (AAWjF6fH2 != null) {
                float ETXmI2 = (float) AAWjF6fH2.ETXmI(ES6Iterator.VALUE_PROPERTY, Double.NaN);
                float f = Float.MAX_VALUE;
                if (Math.abs(ETXmI2) <= Float.MAX_VALUE && ETXmI2 != TimelineKeyframeEngine.ezDzCv6) {
                    if (!arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            if (((PoseTrack_Xt3f2) obj).f6rOkeW == ETXmI2) {
                                break;
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Gs0LuPN wZgCypW2 = AAWjF6fH2.wZgCypW("bones");
                    if (wZgCypW2 != null) {
                        Iterator AAWjF6fH3 = wZgCypW2.AAWjF6fH();
                        while (AAWjF6fH3.hasNext()) {
                            String str4 = (String) AAWjF6fH3.next();
                            float f2 = f;
                            if (linkedHashMap.size() >= 1024) {
                                break;
                            }
                            String str5 = (String) eP5YqZ.invoke(str4);
                            if (str5 == null || linkedHashMap.containsKey(str5)) {
                                f = f2;
                            } else {
                                owCtUf LyrUgTu3 = wZgCypW2.LyrUgTu(str4);
                                if (LyrUgTu3 != null) {
                                    if (LyrUgTu3.f6rOkeW.size() != 3) {
                                        LyrUgTu3 = null;
                                    }
                                    if (LyrUgTu3 != null) {
                                        owctuf2 = LyrUgTu2;
                                        float pCMOplmOO = (float) LyrUgTu3.pCMOplmOO(Double.NaN, 0);
                                        str3 = DVehOvVpO;
                                        float pCMOplmOO2 = (float) LyrUgTu3.pCMOplmOO(Double.NaN, 1);
                                        float pCMOplmOO3 = (float) LyrUgTu3.pCMOplmOO(Double.NaN, 2);
                                        if (Math.abs(pCMOplmOO) <= f2 && Math.abs(pCMOplmOO2) <= f2 && Math.abs(pCMOplmOO3) <= f2) {
                                            linkedHashMap.put(str5, new H2ruV(pCMOplmOO, pCMOplmOO2, pCMOplmOO3));
                                        }
                                        f = f2;
                                        LyrUgTu2 = owctuf2;
                                        DVehOvVpO = str3;
                                    }
                                }
                                owctuf2 = LyrUgTu2;
                                str3 = DVehOvVpO;
                                f = f2;
                                LyrUgTu2 = owctuf2;
                                DVehOvVpO = str3;
                            }
                        }
                        owctuf = LyrUgTu2;
                        str2 = DVehOvVpO;
                        if (!linkedHashMap.isEmpty()) {
                            arrayList.add(new PoseTrack_Xt3f2(ETXmI2, linkedHashMap));
                        }
                        i++;
                        LyrUgTu2 = owctuf;
                        DVehOvVpO = str2;
                    }
                }
            }
            owctuf = LyrUgTu2;
            str2 = DVehOvVpO;
            i++;
            LyrUgTu2 = owctuf;
            DVehOvVpO = str2;
        }
        return new PoseTrack_YF7Lw(str, DVehOvVpO, (float) gs0LuPN.ETXmI("min", 0.0d), (float) gs0LuPN.ETXmI("max", 100.0d), (float) gs0LuPN.ETXmI("base", 0.0d), arrayList);
    }

    public static double[] ZcicS(double[] dArr) {
        int length = dArr.length;
        double[] dArr2 = new double[length];
        for (int i = 0; i < length; i++) {
            dArr2[i] = dArr[(i % 2) + ((((dArr.length / 2) - 1) - (i / 2)) * 2)];
        }
        return dArr2;
    }

    public static float[] bZnQgG(float[] fArr, m9fuUr m9fuur, float f, float f2, float f3, float f4, float f5, float f6) {
        fArr.getClass();
        m9fuur.getClass();
        float[] IexGxNR = GLRender_Nah0nt.IexGxNR(m9fuur, f, f2);
        float[] fArr2 = {IexGxNR[0], IexGxNR[3], TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, IexGxNR[1], IexGxNR[4], TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, IexGxNR[2], IexGxNR[5], TimelineKeyframeEngine.ezDzCv6, 1.0f};
        Matrix.translateM(fArr2, 0, f3, f4, TimelineKeyframeEngine.ezDzCv6);
        Matrix.scaleM(fArr2, 0, f5, f6, 1.0f);
        float[] fArr3 = new float[16];
        Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
        return fArr3;
    }

    public static long efpUr(yNf4kkN ynf4kkn) {
        ynf4kkn.getClass();
        if (ynf4kkn.O6GpiiET == null || ynf4kkn.K9OlLG != null) {
            return WbezOwy.whjgU(0, 0, 0, 15);
        }
        int ceil = (int) Math.ceil(ynf4kkn.pCMOplmOO - 0.001f);
        if (ceil < 1) {
            ceil = 1;
        }
        if (ceil < 0) {
            Fdx0M1wO.f6rOkeW("width must be >= 0");
        }
        return WbezOwy.pCMOplmOO(ceil, ceil, 0, Integer.MAX_VALUE);
    }

    public static final void eqTAAq9U7(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                webView.evaluateJavascript(str, null);
            } catch (IllegalStateException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
                sb.append("javascript: ");
                sb.append(str);
                webView.loadUrl(sb.toString());
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public static final double f6rOkeW(double[] dArr, int[] iArr) {
        int length = iArr.length * 2;
        double[] dArr2 = new double[length];
        for (int i = 0; i < length; i++) {
            dArr2[i] = dArr[(i % 2) + (iArr[i / 2] * 2)];
        }
        return K9OlLG(dArr2);
    }

    public static int[] f8UnRI8(QM13DLl5f qM13DLl5f) {
        int i = qM13DLl5f.whjgU.UgSSdblux;
        if (i > 1) {
            String str = qM13DLl5f.f6rOkeW.f6rOkeW.AAWjF6fH;
            ArrayList arrayList = null;
            for (int i2 = 1; i2 < i; i2++) {
                int HFMOOd6dn = qM13DLl5f.HFMOOd6dn(i2);
                if (HFMOOd6dn > 0 && HFMOOd6dn <= str.length() && str.charAt(HFMOOd6dn - 1) != '\n') {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(Integer.valueOf(HFMOOd6dn));
                }
            }
            if (arrayList != null) {
                return BVWVeKmIb.VlVBNV4cW(arrayList);
            }
        }
        return null;
    }

    public static float hRCPsn(float f) {
        return (f / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
    }

    public static zrNQXmd hnbcH(Timeline_CIEeezFy cIEeezFy, long j) {
        cIEeezFy.getClass();
        qf9sQXl qf9sqxl = new qf9sQXl(cIEeezFy, 1);
        List list = cIEeezFy.f6rOkeW;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((wrznDVW) it.next()).f6rOkeW);
        }
        return EffectDef_r20.EdgpIq(qf9sqxl, arrayList, cIEeezFy.wZgCypW, cIEeezFy.K9OlLG, j);
    }

    public static void j8bBm6Bc(rE0U8N re0u8n, ArrayList arrayList, eCWVYlLI ecwvylli, float[] fArr, JPznM1 jPznM1, List list, boolean Ads_z, dLG4I dlg4i, Nt31MBi nt31MBi, iBO9FsVB ibo9fsvb, float f, Map map, boolean z2, float[] fArr2, dLG4I dlg4i2, float f2, OeH2scV0n oeH2scV0n) {
        re0u8n.getClass();
        fArr.getClass();
        jPznM1.getClass();
        fArr2.getClass();
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tCjCjJDw9 tcjcjjdw9 = (tCjCjJDw9) it.next();
            kwxop kwxopVar = tcjcjjdw9.ul9uLJUM;
            arrayList2.add(tCjCjJDw9.f6rOkeW(tcjcjjdw9, kwxop.f6rOkeW(kwxopVar, null, null, "unlit", null, null, EffectDef_kpF3wsvz.efpUr(kwxopVar.UgSSdblux, "BLEND") ? "MASK" : tcjcjjdw9.ul9uLJUM.UgSSdblux, false, 27)));
        }
        List list2 = Model3D_skFP3.f6rOkeW;
        Model3D_skFP3.f6rOkeW(re0u8n, arrayList, ecwvylli, fArr, JPznM1.f6rOkeW(jPznM1, null, null, null, TimelineKeyframeEngine.ezDzCv6, null, null, 15), arrayList2, Ads_z, dlg4i, new qvLrDS(25), null, nt31MBi, ibo9fsvb, f, Boolean.FALSE, null, fArr2, null, map, null, null, null, null, z2, f2, dlg4i2, oeH2scV0n, 16007168);
    }

    public static void jFnKp(double[] dArr, ArrayList arrayList, lPmhInb lpmhinb) {
        int i;
        double d;
        while (true) {
            int i2 = 0;
            while (true) {
                double d2 = 0.0d;
                if (arrayList.size() <= 3) {
                    if (arrayList.size() != 3 || JDp16(dArr, arrayList, 1) <= 0.0d) {
                        return;
                    }
                    lpmhinb.whjgU(((Number) arrayList.get(0)).intValue());
                    lpmhinb.whjgU(((Number) arrayList.get(1)).intValue());
                    lpmhinb.whjgU(((Number) arrayList.get(2)).intValue());
                    return;
                }
                int size = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        i = -1;
                        break;
                    }
                    i = (i2 + i3) % size;
                    int size2 = arrayList.size();
                    int intValue = ((Number) arrayList.get(((i + size2) - 1) % size2)).intValue();
                    int intValue2 = ((Number) arrayList.get(i)).intValue();
                    int intValue3 = ((Number) arrayList.get((i + 1) % size2)).intValue();
                    if (JDp16(dArr, arrayList, i) > d2) {
                        int i4 = intValue * 2;
                        double d3 = dArr[i4];
                        double d4 = dArr[i4 + 1];
                        int i5 = intValue2 * 2;
                        double d5 = dArr[i5];
                        double d6 = dArr[i5 + 1];
                        int i6 = intValue3 * 2;
                        double d7 = dArr[i6];
                        double d8 = dArr[i6 + 1];
                        int size3 = arrayList.size();
                        d = d2;
                        for (int i7 = 0; i7 < size3; i7++) {
                            int intValue4 = ((Number) arrayList.get(i7)).intValue();
                            if (intValue4 != intValue && intValue4 != intValue2 && intValue4 != intValue3) {
                                int Ads_i8 = intValue4 * 2;
                                double Ads_d9 = dArr[Ads_i8];
                                double Graphics_d10 = dArr[Ads_i8 + 1];
                                if ((Ads_d9 != d3 || Graphics_d10 != d4) && ((Ads_d9 != d5 || Graphics_d10 != d6) && ((Ads_d9 != d7 || Graphics_d10 != d8) && JDp16(dArr, arrayList, i7) <= d && nRQYckxJL(d3, d4, d5, d6, d7, d8, Ads_d9, Graphics_d10)))) {
                                    break;
                                }
                            }
                        }
                        break;
                    }
                    d = d2;
                    i3++;
                    d2 = d;
                }
                if (i < 0) {
                    vga4y9f vga4y9fVar = (vga4y9f) oq9Xze3p.udFZ2CUi(arrayList).iterator();
                    if (!vga4y9fVar.QVd7WzeM) {
                        Analytics_hLre3N.yzolvGg();
                        return;
                    }
                    int nextInt = vga4y9fVar.nextInt();
                    if (vga4y9fVar.QVd7WzeM) {
                        double abs = Math.abs(JDp16(dArr, arrayList, nextInt));
                        do {
                            int nextInt2 = vga4y9fVar.nextInt();
                            double abs2 = Math.abs(JDp16(dArr, arrayList, nextInt2));
                            if (Double.compare(abs, abs2) > 0) {
                                nextInt = nextInt2;
                                abs = abs2;
                            }
                        } while (vga4y9fVar.QVd7WzeM);
                    }
                    arrayList.remove(nextInt);
                    if (arrayList.isEmpty()) {
                        break;
                    } else {
                        i2 = nextInt % arrayList.size();
                    }
                } else {
                    lpmhinb.whjgU(((Number) arrayList.get(((i + size) - 1) % size)).intValue());
                    lpmhinb.whjgU(((Number) arrayList.get(i)).intValue());
                    lpmhinb.whjgU(((Number) arrayList.get((i + 1) % size)).intValue());
                    arrayList.remove(i);
                    i2 = ((arrayList.size() + i) - 1) % arrayList.size();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float jaf6vzc1U(hykPaUvU hykpauvu, String str, u6rhnCywH u6rhncywh, long j, Timeline_DK9QFO dk9qfo) {
        float f;
        String str2;
        boolean Ads_z;
        float f2;
        float f3;
        float ADIKda;
        float f4;
        hykpauvu.getClass();
        str.getClass();
        String VqSO4Lt2 = H6OWkXZ5h.VqSO4Lt("pin:", u6rhncywh.f6rOkeW, ":scale");
        Map map = u6rhncywh.ADIKda;
        map.getClass();
        Float f5 = (Float) map.get("scale");
        if (f5 != null) {
            if (Math.abs(f5.floatValue()) > Float.MAX_VALUE) {
                f5 = null;
            }
            if (f5 != null) {
                f = f5.floatValue();
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, 5.0f, 2000.0f);
                float f6 = 2000.0f;
                if (dk9qfo == null) {
                    Float l844Z = dk9qfo.l844Z(hykpauvu, str, VqSO4Lt2, j, new li92Nyw(hykpauvu, str, VqSO4Lt2, false, j8bBm6Bc, 5.0f, 2000.0f));
                    if (l844Z != null) {
                        ADIKda = l844Z.floatValue();
                        f4 = 5.0f;
                        return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f4, f6);
                    }
                    f2 = j8bBm6Bc;
                    f3 = 5.0f;
                    str2 = VqSO4Lt2;
                    Ads_z = false;
                } else {
                    str2 = VqSO4Lt2;
                    Ads_z = false;
                    f2 = j8bBm6Bc;
                    f3 = 5.0f;
                }
                ADIKda = Timeline_t78RT.ADIKda(hykpauvu, str, str2, Ads_z, f2, f3, 2000.0f, j);
                f6 = 2000.0f;
                f4 = f3;
                return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f4, f6);
            }
        }
        f = 100.0f;
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f, 5.0f, 2000.0f);
        float f62 = 2000.0f;
        if (dk9qfo == null) {
        }
        ADIKda = Timeline_t78RT.ADIKda(hykpauvu, str, str2, Ads_z, f2, f3, 2000.0f, j);
        f62 = 2000.0f;
        f4 = f3;
        return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f4, f62);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k9aSAXlAz jdqpC(yNf4kkN ynf4kkn, long j, boolean Ads_z) {
        int i;
        int i2;
        int i3;
        lCFmWy0v whjgU;
        ynf4kkn.getClass();
        float f = ynf4kkn.whjgU;
        String str = Ads_z ? "liga 0, clig 0, dlig 0" : null;
        long efpUr2 = EffectDef_swMCD5Wa.efpUr(4294967296L, f);
        ZSYDwg6 zSYDwg6 = new ZSYDwg6(ynf4kkn.UgSSdblux.whjgU());
        int i4 = 1;
        switch (z8uvgnw0.whjgU[ynf4kkn.HFMOOd6dn.ordinal()]) {
            case 1:
                i = 1;
                i3 = z8uvgnw0.ezDzCv6[ynf4kkn.yzolvGg.ordinal()];
                if (i3 != 1) {
                    i4 = 0;
                } else if (i3 != 2) {
                    Analytics_hLre3N.ADIKda();
                    break;
                }
                long efpUr3 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.QVd7WzeM * f);
                long efpUr4 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.ETXmI);
                List list = Y8dQu.f6rOkeW;
                whjgU = Y8dQu.whjgU(ynf4kkn.AAWjF6fH);
                if (whjgU == null) {
                    whjgU = lCFmWy0v.ADIKda;
                }
                break;
            case 2:
                i2 = 3;
                i = i2;
                i3 = z8uvgnw0.ezDzCv6[ynf4kkn.yzolvGg.ordinal()];
                if (i3 != 1) {
                }
                long efpUr32 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.QVd7WzeM * f);
                long efpUr42 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.ETXmI);
                List list2 = Y8dQu.f6rOkeW;
                whjgU = Y8dQu.whjgU(ynf4kkn.AAWjF6fH);
                if (whjgU == null) {
                }
                break;
            case 3:
                i = 2;
                i3 = z8uvgnw0.ezDzCv6[ynf4kkn.yzolvGg.ordinal()];
                if (i3 != 1) {
                }
                long efpUr322 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.QVd7WzeM * f);
                long efpUr422 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.ETXmI);
                List list22 = Y8dQu.f6rOkeW;
                whjgU = Y8dQu.whjgU(ynf4kkn.AAWjF6fH);
                if (whjgU == null) {
                }
                break;
            case 4:
                i2 = 5;
                i = i2;
                i3 = z8uvgnw0.ezDzCv6[ynf4kkn.yzolvGg.ordinal()];
                if (i3 != 1) {
                }
                long efpUr3222 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.QVd7WzeM * f);
                long efpUr4222 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.ETXmI);
                List list222 = Y8dQu.f6rOkeW;
                whjgU = Y8dQu.whjgU(ynf4kkn.AAWjF6fH);
                if (whjgU == null) {
                }
                break;
            case 5:
                i2 = 6;
                i = i2;
                i3 = z8uvgnw0.ezDzCv6[ynf4kkn.yzolvGg.ordinal()];
                if (i3 != 1) {
                }
                long efpUr32222 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.QVd7WzeM * f);
                long efpUr42222 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.ETXmI);
                List list2222 = Y8dQu.f6rOkeW;
                whjgU = Y8dQu.whjgU(ynf4kkn.AAWjF6fH);
                if (whjgU == null) {
                }
                break;
            case 6:
                i2 = 4;
                i = i2;
                i3 = z8uvgnw0.ezDzCv6[ynf4kkn.yzolvGg.ordinal()];
                if (i3 != 1) {
                }
                long efpUr322222 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.QVd7WzeM * f);
                long efpUr422222 = EffectDef_swMCD5Wa.efpUr(4294967296L, ynf4kkn.ETXmI);
                List list22222 = Y8dQu.f6rOkeW;
                whjgU = Y8dQu.whjgU(ynf4kkn.AAWjF6fH);
                if (whjgU == null) {
                }
                break;
            default:
                Analytics_hLre3N.ADIKda();
                break;
        }
        return null;
    }

    public static float kYyJL6z(ixiNe ixine, float f, float f2, float f3, float f4) {
        ixine.getClass();
        float f5 = ixine.UgSSdblux;
        float f6 = ixine.l844Z;
        float hRCPsn = hRCPsn(f) - ixine.ezDzCv6;
        float UI_f7 = ixine.ul9uLJUM;
        if (UI_f7 == TimelineKeyframeEngine.ezDzCv6 && f6 == TimelineKeyframeEngine.ezDzCv6 && f5 == TimelineKeyframeEngine.ezDzCv6) {
            return hRCPsn + f4;
        }
        double radians = Math.toRadians(UI_f7);
        double radians2 = Math.toRadians(f6);
        double radians3 = Math.toRadians(f5);
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double cos2 = Math.cos(radians2);
        double sin2 = Math.sin(radians2);
        double cos3 = Math.cos(radians3);
        double sin3 = Math.sin(radians3);
        double d = -cos;
        double d2 = sin2 * d;
        return v9PYFr2V.whjgU(-f4, hRCPsn, (float) (d * cos2), v9PYFr2V.whjgU(f3, ixine.whjgU, (float) ((sin * cos3) + (d2 * sin3)), (f2 - ixine.f6rOkeW) * ((float) ((d2 * cos3) - (sin * sin3)))));
    }

    public static p1HJVeMJ1 kpJ6UDC(p1HJVeMJ1 p1hjvemj1, String str, float f) {
        float f2;
        p1hjvemj1.getClass();
        H2ruV h2ruV = p1hjvemj1.ezDzCv6;
        for (pqQzwqi3 pqqzwqi3 : ICM9sxe(p1hjvemj1)) {
            if (pqqzwqi3.f6rOkeW().equals(str)) {
                if (Math.abs(f) > Float.MAX_VALUE) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, pqqzwqi3.ezDzCv6, pqqzwqi3.ul9uLJUM);
                String str2 = pqqzwqi3.f6rOkeW;
                switch (str2.hashCode()) {
                    case -1364298988:
                        f2 = j8bBm6Bc;
                        if (str2.equals("castShadows")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2 >= 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 895);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case -1294627827:
                        f2 = j8bBm6Bc;
                        if (str2.equals("shadowDarkness")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, f2, TimelineKeyframeEngine.ezDzCv6, 767);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case -1083809772:
                        f2 = j8bBm6Bc;
                        if (str2.equals("falloff")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f2 >= 0.5f, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 991);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case -938578798:
                        f2 = j8bBm6Bc;
                        if (str2.equals("radius")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, f2, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 959);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case -869804176:
                        f2 = j8bBm6Bc;
                        if (str2.equals("coneAngle")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, f2, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1015);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case 3292052:
                        f2 = j8bBm6Bc;
                        if (str2.equals("kind")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, (gfavR902F) gfavR902F.LyrUgTu.get((int) f2), TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1022);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case 499324979:
                        f2 = j8bBm6Bc;
                        if (str2.equals("intensity")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, f2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1021);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case 949545111:
                        f2 = j8bBm6Bc;
                        if (str2.equals("color.Ads_b")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, H2ruV.f6rOkeW(h2ruV, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f2, 3), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1019);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case 949545116:
                        f2 = j8bBm6Bc;
                        if (str2.equals("color.g")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, H2ruV.f6rOkeW(h2ruV, TimelineKeyframeEngine.ezDzCv6, f2, TimelineKeyframeEngine.ezDzCv6, 5), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1019);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case 949545127:
                        f2 = j8bBm6Bc;
                        if (str2.equals("color.r")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, H2ruV.f6rOkeW(h2ruV, f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1019);
                        }
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                    case 1373936068:
                        if (str2.equals("coneSoftness")) {
                            return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, j8bBm6Bc, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1007);
                        }
                    default:
                        f2 = j8bBm6Bc;
                        return p1HJVeMJ1.f6rOkeW(p1hjvemj1, null, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, f2, 511);
                }
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
        return null;
    }

    public static float[] krCyMP(float[] fArr, m9fuUr m9fuur, float f, float f2, float f3, float f4, float f5, float f6) {
        m9fuur.getClass();
        float[] OR3ZV9Ue = OR3ZV9Ue(m9fuur, f, f2, f3, f4, f5, f6);
        float[] fArr2 = new float[16];
        Matrix.multiplyMM(fArr2, 0, fArr, 0, OR3ZV9Ue, 0);
        return fArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DataModel_yluye mGCpGuKJ(hykPaUvU hykpauvu, String str, String str2, float f, float f2, long j, Timeline_DK9QFO dk9qfo) {
        List list;
        if (dk9qfo != null) {
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(EffectDef_dw.w1oFEcp8(str2), EffectDef_dw.UhKhm3qDn(str2));
            String NypfFTf = EffectDef_dw.NypfFTf(str2);
            trZQqfuuO trzqqfuuo = new trZQqfuuO(hykpauvu, str, w1oFEcp8, f, f2);
            hykpauvu.getClass();
            str.getClass();
            z55NQeg z55nqeg = (z55NQeg) dk9qfo.whjgU.invoke(str, NypfFTf);
            if (z55nqeg != null) {
                z55NQeg z55nqeg2 = z55nqeg.ezDzCv6() ? z55nqeg : null;
                if (z55nqeg2 != null) {
                    ArrayList UgSSdblux = Timeline_DK9QFO.UgSSdblux(w1oFEcp8, trzqqfuuo, j);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = w1oFEcp8.iterator();
                    while (it.hasNext()) {
                        kD6XDyk.rinpGNjq6(hykpauvu.UgSSdblux(str, (String) it.next()), arrayList);
                    }
                    list = dk9qfo.whjgU(hykpauvu, str, NypfFTf, z55nqeg2, j, UgSSdblux, BVWVeKmIb.pKfbhz1(arrayList, new hmdnWs(8)), new J1XJdw(w1oFEcp8, trzqqfuuo));
                    if (list != null) {
                        return new DataModel_yluye(Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc((float) ((Number) (list.size() > 0 ? list.get(0) : Double.valueOf(f))).doubleValue(), -1.0E7f, 1.0E7f)), Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc((float) ((Number) (1 < list.size() ? list.get(1) : Double.valueOf(f2))).doubleValue(), -1.0E7f, 1.0E7f)));
                    }
                }
            }
            list = null;
            if (list != null) {
            }
        }
        return null;
    }

    public static q4fsIgHb4 nATouEU(int i, int i2, double[] dArr, double[] dArr2, double[] dArr3) {
        int i3 = (i + i2) / 2;
        double d = 0.0d;
        for (int i4 = i + 1; i4 < i2; i4++) {
            double d2 = dArr3[i4 - i];
            int i5 = i4 * 2;
            double qLct9R1Ik2 = qLct9R1Ik(dArr2[0], dArr2[2], dArr2[4], dArr2[6], d2) - dArr[i5];
            double qLct9R1Ik3 = qLct9R1Ik(dArr2[1], dArr2[3], dArr2[5], dArr2[7], d2) - dArr[i5 + 1];
            double d3 = (qLct9R1Ik3 * qLct9R1Ik3) + (qLct9R1Ik2 * qLct9R1Ik2);
            if (d3 >= d) {
                i3 = i4;
                d = d3;
            }
        }
        return new q4fsIgHb4(d, i3);
    }

    public static boolean nRQYckxJL(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        double Ads_d9 = ((d8 - d2) * (d3 - d)) - ((d7 - d) * (d4 - d2));
        double Graphics_d10 = ((d8 - d4) * (d5 - d3)) - ((d7 - d3) * (d6 - d4));
        double UI_d11 = ((d8 - d6) * (d - d5)) - ((d7 - d5) * (d2 - d6));
        if (Ads_d9 < 0.0d || Graphics_d10 < 0.0d || UI_d11 < 0.0d) {
            return Ads_d9 <= 0.0d && Graphics_d10 <= 0.0d && UI_d11 <= 0.0d;
        }
        return true;
    }

    public static List nccOKIk2y(wrznDVW wrzndvw, m9fuUr m9fuur, float f, float f2, ixiNe ixine, List list) {
        return u7AVZt5(wrzndvw, m9fuur, f, f2, ixine, list, null);
    }

    public static List nxY6Wnl(float f, float[] fArr) {
        int i;
        int i2;
        char c;
        int i3;
        boolean[] zArr;
        int i4;
        int i5;
        ArrayList arrayList = new ArrayList(fArr.length);
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int Ads_i8 = i7 + 1;
            i = 2;
            if (Ads_i8 >= fArr.length) {
                break;
            }
            double d = fArr[i7];
            double d2 = fArr[Ads_i8];
            int size = arrayList.size();
            if (size < 2 || Math.abs(((Number) arrayList.get(size - 2)).doubleValue() - d) > 1.0E-4d || Math.abs(((Number) arrayList.get(size - 1)).doubleValue() - d2) > 1.0E-4d) {
                arrayList.add(Double.valueOf(d));
                arrayList.add(Double.valueOf(d2));
            }
            i7 += 2;
        }
        int UI_i9 = 1;
        if (arrayList.size() >= 4) {
            double doubleValue = ((Number) arrayList.get(0)).doubleValue();
            Object obj = arrayList.get(arrayList.size() - 2);
            obj.getClass();
            if (Math.abs(doubleValue - ((Number) obj).doubleValue()) <= 1.0E-4d) {
                double doubleValue2 = ((Number) arrayList.get(1)).doubleValue();
                Object obj2 = arrayList.get(arrayList.size() - 1);
                obj2.getClass();
                if (Math.abs(doubleValue2 - ((Number) obj2).doubleValue()) <= 1.0E-4d) {
                    arrayList.remove(arrayList.size() - 1);
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }
        double[] eqTAAq9U7 = BVWVeKmIb.eqTAAq9U7(arrayList);
        int length = eqTAAq9U7.length / 2;
        if (length < 2) {
            return iSrlW8ZYG.ADIKda;
        }
        char c2 = 3;
        if (length == 2) {
            float f2 = (float) eqTAAq9U7[0];
            float f3 = (float) eqTAAq9U7[1];
            float f4 = (float) eqTAAq9U7[2];
            float f5 = (float) eqTAAq9U7[3];
            return oq9Xze3p.w1oFEcp8(new SEssj(f2, f3, f2, f3, f4, f5, f4, f5), new SEssj(f4, f5, f4, f5, f2, f3, f2, f3));
        }
        boolean[] zArr2 = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            double d3 = eqTAAq9U7[i11];
            int i12 = (((i10 - 1) + length) % length) * 2;
            double d4 = d3 - eqTAAq9U7[i12];
            double d5 = eqTAAq9U7[i11 + 1];
            double d6 = d5 - eqTAAq9U7[i12 + 1];
            int i13 = ((i10 + 1) % length) * 2;
            double d7 = eqTAAq9U7[i13] - d3;
            double d8 = eqTAAq9U7[i13 + 1] - d5;
            double sqrt = Math.sqrt((d6 * d6) + (d4 * d4));
            double sqrt2 = Math.sqrt((d8 * d8) + (d7 * d7));
            if (sqrt > 0.0d && sqrt2 > 0.0d) {
                zArr2[i10] = Math.acos(EffectDef_p54LN8d.lfEweIeJ(((d6 * d8) + (d4 * d7)) / (sqrt * sqrt2), -1.0d, 1.0d)) > 0.5235987755982988d;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        double Ads_d9 = f;
        double Graphics_d10 = Ads_d9 * Ads_d9;
        int i14 = 0;
        while (true) {
            if (i14 >= length) {
                i14 = -1;
                break;
            }
            if (zArr2[i14]) {
                break;
            }
            i14++;
        }
        if (i14 < 0) {
            double[] dArr = new double[(length + 1) * 2];
            if (length >= 0) {
                int i15 = 0;
                while (true) {
                    int i16 = i15 * 2;
                    int i17 = (i15 % length) * 2;
                    dArr[i16] = eqTAAq9U7[i17];
                    dArr[i16 + 1] = eqTAAq9U7[i17 + 1];
                    if (i15 == length) {
                        break;
                    }
                    i15++;
                }
            }
            int i18 = (length - 1) * 2;
            double[] xBmcM = xBmcM(eqTAAq9U7[2] - eqTAAq9U7[i18], eqTAAq9U7[3] - eqTAAq9U7[i18 + 1]);
            double UI_d11 = xBmcM[0];
            double d12 = xBmcM[1];
            vnhhF08tq(dArr, 0, length, UI_d11, d12, -UI_d11, -d12, Graphics_d10, arrayList2, 0);
            return arrayList2;
        }
        int i19 = 0;
        while (true) {
            ArrayList arrayList3 = arrayList2;
            if (i19 >= length) {
                return arrayList3;
            }
            int i20 = UI_i9;
            while (true) {
                i2 = (i14 + i20) % length;
                if (zArr2[i2]) {
                    break;
                }
                i20++;
            }
            double[] dArr2 = new double[(i20 + 1) * i];
            if (i20 >= 0) {
                int DataModel_i21 = i6;
                while (true) {
                    int i22 = DataModel_i21 * 2;
                    int i23 = ((i14 + DataModel_i21) % length) * i;
                    dArr2[i22] = eqTAAq9U7[i23];
                    dArr2[i22 + UI_i9] = eqTAAq9U7[i23 + UI_i9];
                    if (DataModel_i21 == i20) {
                        break;
                    }
                    DataModel_i21++;
                }
            }
            if (i20 == UI_i9) {
                c = c2;
                int i24 = i6;
                float f6 = (float) dArr2[i24];
                int i25 = UI_i9;
                i3 = i24;
                float UI_f7 = (float) dArr2[i25];
                i4 = i25;
                zArr = zArr2;
                float f8 = (float) dArr2[i];
                i5 = i2;
                float Ads_f9 = (float) dArr2[c];
                arrayList3.add(new SEssj(f6, UI_f7, f6, UI_f7, f8, Ads_f9, f8, Ads_f9));
                arrayList2 = arrayList3;
            } else {
                c = c2;
                i3 = i6;
                zArr = zArr2;
                i4 = UI_i9;
                i5 = i2;
                double[] xBmcM2 = xBmcM(dArr2[i] - dArr2[i3], dArr2[c] - dArr2[i4]);
                int i26 = i20 * 2;
                double[] xBmcM3 = xBmcM(dArr2[i26 - 2] - dArr2[i26], dArr2[i26 - 1] - dArr2[i26 + i4]);
                double d13 = Graphics_d10;
                vnhhF08tq(dArr2, 0, i20, xBmcM2[i3], xBmcM2[i4], xBmcM3[i3], xBmcM3[i4], d13, arrayList3, 0);
                Graphics_d10 = d13;
                arrayList2 = arrayList3;
            }
            i19 += i20;
            i6 = i3;
            c2 = c;
            zArr2 = zArr;
            UI_i9 = i4;
            i14 = i5;
            i = 2;
        }
    }

    public static Timeline_DK9QFO ofb4fG(Timeline_CIEeezFy cIEeezFy, xIoW1C xiow1c, long j) {
        return new Timeline_DK9QFO(xiow1c.ezDzCv6, new PoseTrack_QEu4ziTZ(8, cIEeezFy), new G6YF8r(10, EffectDef_lr.qLct9R1Ik(xiow1c, j, cIEeezFy.f6rOkeW)), new M5pYyd3i(cIEeezFy, 1), null, Token.ASSIGN_MOD);
    }

    public static HZG6iE9 oi1me3gJ(wrznDVW wrzndvw, m9fuUr m9fuur, float f, float f2, ixiNe ixine, List list, ngElQn ngelqn) {
        wrzndvw.getClass();
        m9fuur.getClass();
        ixine.getClass();
        list.getClass();
        if (!pE6DD.ezDzCv6(wrzndvw, list)) {
            ixine = ixiNe.ADIKda;
        }
        HZG6iE9 WfEYtijf = WfEYtijf(wrzndvw, m9fuur, f, f2, ixine);
        return (ngelqn == null || ngelqn.whjgU) ? WfEYtijf : new PoseTrack_IBowIUW(ngelqn, 26, WfEYtijf);
    }

    public static String pKfbhz1(String str, String str2, List list, AQxJ86p36 aQxJ86p36) {
        str2.getClass();
        list.getClass();
        aQxJ86p36.getClass();
        String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(str2).toString());
        if (DVehOvVpO.length() == 0) {
            return null;
        }
        Gs0LuPN Iae6nVod2 = Iae6nVod2(str);
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        gs0LuPN.f6rOkeW.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, 1);
        owCtUf owctuf = new owCtUf();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) it.next();
            Gs0LuPN gs0LuPN2 = new Gs0LuPN();
            gs0LuPN2.v1apS(yF7Lw.whjgU, "name");
            gs0LuPN2.LjzdkTaiR("min", yF7Lw.ezDzCv6);
            gs0LuPN2.LjzdkTaiR("max", yF7Lw.ul9uLJUM);
            gs0LuPN2.LjzdkTaiR("base", yF7Lw.l844Z);
            owCtUf owctuf2 = new owCtUf();
            Iterator it2 = yF7Lw.UgSSdblux.iterator();
            while (it2.hasNext()) {
                PoseTrack_Xt3f2 xt3f2 = (PoseTrack_Xt3f2) it2.next();
                Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                gs0LuPN3.LjzdkTaiR(ES6Iterator.VALUE_PROPERTY, xt3f2.f6rOkeW);
                Gs0LuPN gs0LuPN4 = new Gs0LuPN();
                Iterator it3 = xt3f2.whjgU.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    String str3 = (String) entry.getKey();
                    H2ruV h2ruV = (H2ruV) entry.getValue();
                    Iterator it4 = it;
                    Ary37 ary37 = (Ary37) aQxJ86p36.whjgU.get(str3);
                    if (ary37 != null) {
                        String str4 = ary37.whjgU;
                        if (!gs0LuPN4.f6rOkeW.containsKey(str4)) {
                            owCtUf owctuf3 = new owCtUf();
                            Iterator it5 = it2;
                            Float valueOf = Float.valueOf(h2ruV.f6rOkeW);
                            Iterator it6 = it3;
                            ArrayList arrayList = owctuf3.f6rOkeW;
                            arrayList.add(valueOf);
                            arrayList.add(Float.valueOf(h2ruV.whjgU));
                            arrayList.add(Float.valueOf(h2ruV.ezDzCv6));
                            gs0LuPN4.v1apS(owctuf3, str4);
                            it = it4;
                            it2 = it5;
                            it3 = it6;
                        }
                    }
                    it = it4;
                }
                gs0LuPN3.v1apS(gs0LuPN4, "bones");
                owctuf2.LyrUgTu(gs0LuPN3);
                it = it;
            }
            gs0LuPN2.v1apS(owctuf2, "points");
            owctuf.LyrUgTu(gs0LuPN2);
            it = it;
        }
        gs0LuPN.v1apS(owctuf, "controls");
        Iae6nVod2.v1apS(gs0LuPN, DVehOvVpO);
        Gs0LuPN gs0LuPN5 = new Gs0LuPN();
        gs0LuPN5.f6rOkeW.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, 1);
        gs0LuPN5.v1apS(Iae6nVod2, "presets");
        return gs0LuPN5.toString();
    }

    public static final ib3rYY qKXwb9(hykPaUvU hykpauvu, String str, ib3rYY ib3ryy, Timeline_DK9QFO dk9qfo, wrznDVW wrzndvw, QoGMi qoGMi, mRYsLmT mryslmt, long j) {
        ib3rYY ib3ryy2;
        String str2;
        long j2;
        mRYsLmT mryslmt2;
        Djsh1Uwy djsh1Uwy;
        yVubfW yvubfw;
        ib3rYY Kw4VCW3 = Kw4VCW3(hykpauvu, str, ib3ryy, j, dk9qfo);
        if (wrzndvw == null || qoGMi == null) {
            ib3ryy2 = Kw4VCW3;
            str2 = str;
            j2 = j;
            mryslmt2 = mryslmt;
        } else {
            List list = Kw4VCW3.pCMOplmOO;
            if (!list.isEmpty()) {
                fHqyRIS f6rOkeW = EB0R1dRr.f6rOkeW(qoGMi, hykpauvu, wrzndvw, j, dk9qfo);
                Map map = f6rOkeW != null ? f6rOkeW.HFMOOd6dn : null;
                if (map != null && !map.isEmpty()) {
                    int i = 0;
                    ArrayList arrayList = null;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        u6rhnCywH u6rhncywh = (u6rhnCywH) obj;
                        if (u6rhncywh.pCMOplmOO && (((djsh1Uwy = u6rhncywh.ezDzCv6) == Djsh1Uwy.MOVE || djsh1Uwy == Djsh1Uwy.STIFF) && (yvubfw = (yVubfW) map.get(u6rhncywh.f6rOkeW)) != null)) {
                            float f = yvubfw.whjgU;
                            float f2 = yvubfw.f6rOkeW;
                            if (f2 != TimelineKeyframeEngine.ezDzCv6 || f != TimelineKeyframeEngine.ezDzCv6) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList(list);
                                }
                                arrayList.set(i, u6rhnCywH.f6rOkeW(u6rhncywh, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, u6rhncywh.UgSSdblux + f2, u6rhncywh.HFMOOd6dn + f, false, null, null, 927));
                            }
                        }
                        i = i2;
                    }
                    if (arrayList != null) {
                        ib3ryy2 = ib3rYY.f6rOkeW(Kw4VCW3, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, null, 383);
                        str2 = str;
                        mryslmt2 = mryslmt;
                        j2 = j;
                    }
                }
            }
            ib3ryy2 = Kw4VCW3;
            str2 = str;
            mryslmt2 = mryslmt;
            j2 = j;
        }
        return Timeline_lw0.qLct9R1Ik(ib3ryy2, str2, j2, mryslmt2);
    }

    public static double qLct9R1Ik(double d, double d2, double d3, double d4, double d5) {
        double d6 = 1.0d - d5;
        double d7 = d6 * d6 * d6 * d;
        double d8 = 3.0d * d6;
        double Ads_d9 = (d6 * d8 * d5 * d2) + d7;
        return (d5 * d5 * d5 * d4) + (d8 * d5 * d5 * d3) + Ads_d9;
    }

    public static double rDKpR1(double[] dArr, int i, int i2, int i3) {
        int i4 = i2 * 2;
        double d = dArr[i4];
        int i5 = i * 2;
        double d2 = d - dArr[i5];
        int i6 = i3 * 2;
        double d3 = dArr[i6 + 1];
        double d4 = dArr[i4 + 1];
        return ((d3 - d4) * d2) - ((dArr[i6] - d) * (d4 - dArr[i5 + 1]));
    }

    public static double rGxYDgGQl(double d, double d2, double d3, double d4, double d5) {
        return ((((d4 - (d3 * 2.0d)) + d2) * d5) + (((d3 - (d2 * 2.0d)) + d) * (1.0d - d5))) * 6.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0430 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0765 A[EDGE_INSN: B:350:0x0765->B:351:0x0765 BREAK  A[LOOP:16: B:302:0x05ae->B:345:0x0759], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x089b A[Catch: all -> 0x08a0, LOOP:22: B:385:0x0894->B:387:0x089b, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x08a0, blocks: (B:384:0x0891, B:385:0x0894, B:387:0x089b), top: B:383:0x0891 }] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0889  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ib3rYY rhcemTaC(hykPaUvU hykpauvu, String str, ib3rYY ib3ryy, long j, Timeline_DK9QFO dk9qfo, wrznDVW wrzndvw, o06gP4v o06gp4v, mRYsLmT mryslmt, QoGMi qoGMi, int i) {
        wrznDVW wrzndvw2;
        QoGMi qoGMi2;
        ib3rYY ib3ryy2;
        Object next;
        long j2;
        double[] dArr;
        long j3;
        double d;
        ArrayList arrayList;
        ArrayList arrayList2;
        double[] dArr2;
        double[] dArr3;
        ArrayList arrayList3;
        int i2;
        List list;
        int i3;
        double[] dArr4;
        int i4;
        double d2;
        int i5;
        double sqrt;
        double d3;
        double d4;
        gUgBW1mY gugbw1my;
        Iterator it;
        O07ck5m o07ck5m;
        Iterator it2;
        QoGMi qoGMi3;
        ArrayList arrayList4;
        int i6;
        boolean Ads_z;
        FibivntCh fibivntCh;
        List list2;
        boolean z2 = (i & 32) != 0;
        wrznDVW wrzndvw3 = (i & 64) != 0 ? null : wrzndvw;
        o06gP4v o06gp4v2 = (i & Token.CATCH) != 0 ? null : o06gp4v;
        mRYsLmT mryslmt2 = (i & 256) != 0 ? null : mryslmt;
        QoGMi qoGMi4 = (i & 512) != 0 ? null : qoGMi;
        hykpauvu.getClass();
        str.getClass();
        ib3ryy.getClass();
        if (!z2) {
            return Timeline_lw0.qLct9R1Ik(Kw4VCW3(hykpauvu, str, ib3ryy, j, dk9qfo), str, j, mryslmt2);
        }
        if (qoGMi4 != null && wrzndvw3 != null && (fibivntCh = wrzndvw3.qLct9R1Ik) != null && (list2 = fibivntCh.f6rOkeW) != null && !list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            loop0: while (it3.hasNext()) {
                List list3 = ((kQodHQ) it3.next()).UgSSdblux;
                if (!list3.isEmpty()) {
                    Iterator it4 = list3.iterator();
                    while (it4.hasNext()) {
                        if (!((fHqyRIS) it4.next()).HFMOOd6dn.isEmpty()) {
                            wrzndvw2 = wrzndvw3;
                            break loop0;
                        }
                    }
                }
            }
        }
        wrzndvw2 = null;
        hykPaUvU hykpauvu2 = hykpauvu;
        ib3rYY qKXwb9 = qKXwb9(hykpauvu2, str, ib3ryy, dk9qfo, wrzndvw2, qoGMi4, mryslmt2, j);
        wrznDVW wrzndvw4 = wrzndvw2;
        mRYsLmT mryslmt3 = mryslmt2;
        Timeline_DK9QFO dk9qfo2 = dk9qfo;
        QoGMi qoGMi5 = qoGMi4;
        ib3rYY whjgU = PoseTrack_fr1.whjgU(qKXwb9, j);
        if (!p8Rgwf.f6rOkeW(ib3ryy)) {
            return whjgU;
        }
        long j4 = wrzndvw3 != null ? wrzndvw3.pCMOplmOO : 0L;
        int i7 = 31;
        int hashCode = Long.hashCode(j4) + (ib3ryy.hashCode() * 31);
        List<u6rhnCywH> list4 = ib3ryy.pCMOplmOO;
        for (u6rhnCywH u6rhncywh : list4) {
            int Ads_i8 = i7;
            String str2 = u6rhncywh.f6rOkeW;
            int UI_i9 = hashCode;
            for (String str3 : oq9Xze3p.w1oFEcp8(H6OWkXZ5h.VqSO4Lt("pin:", str2, ":pos.x"), H6OWkXZ5h.VqSO4Lt("pin:", str2, ":pos.y"))) {
                UI_i9 = Boolean.hashCode(dk9qfo2 != null && dk9qfo2.f6rOkeW(str, str3)) + ((hykpauvu2.UgSSdblux(str, str3).hashCode() + (UI_i9 * 31)) * 31);
            }
            int i10 = UI_i9 * 31;
            if (dk9qfo2 != null) {
                if (dk9qfo2.f6rOkeW(str, "pin:" + u6rhncywh.f6rOkeW + ":pos")) {
                    Ads_z = true;
                    hashCode = i10 + Boolean.hashCode(Ads_z);
                    i7 = Ads_i8;
                }
            }
            Ads_z = false;
            hashCode = i10 + Boolean.hashCode(Ads_z);
            i7 = Ads_i8;
        }
        int i11 = i7;
        int i12 = hashCode;
        int ezDzCv6 = (wrzndvw3 == null || o06gp4v2 == null) ? i12 : (i12 * 31) + o06gp4v2.ezDzCv6(wrzndvw3);
        if (mryslmt3 != null && o06gp4v2 != null) {
            HashSet hashSet = new HashSet();
            Iterator it5 = list4.iterator();
            while (it5.hasNext()) {
                kyNQXH7st kynqxh7st = ((u6rhnCywH) it5.next()).AAWjF6fH;
                String str4 = kynqxh7st != null ? kynqxh7st.f6rOkeW : null;
                if (str4 != null) {
                    hashSet.add(str4);
                }
            }
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                wrznDVW UgSSdblux = mryslmt3.f6rOkeW.UgSSdblux((String) it6.next());
                if (UgSSdblux != null) {
                    ezDzCv6 = (ezDzCv6 * 31) + o06gp4v2.ezDzCv6(UgSSdblux);
                }
            }
        }
        if (qoGMi5 != null) {
            LinkedHashMap linkedHashMap = qoGMi5.whjgU;
            if (!qoGMi5.ezDzCv6 && wrzndvw3 != null) {
                int i13 = ezDzCv6 * 31;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                BeCsUfuE(linkedHashMap2, qoGMi5, wrzndvw3);
                String str5 = wrzndvw3.AAWjF6fH;
                wrznDVW wrzndvw5 = str5 != null ? (wrznDVW) linkedHashMap.get(str5) : null;
                int i14 = 0;
                while (wrzndvw5 != null) {
                    int i15 = i14 + 1;
                    if (i14 >= 32 || linkedHashMap2.containsKey(wrzndvw5.f6rOkeW)) {
                        break;
                    }
                    BeCsUfuE(linkedHashMap2, qoGMi5, wrzndvw5);
                    String str6 = wrzndvw5.AAWjF6fH;
                    wrzndvw5 = str6 != null ? (wrznDVW) linkedHashMap.get(str6) : null;
                    i14 = i15;
                }
                Collection values = linkedHashMap2.values();
                values.getClass();
                Iterator it7 = BVWVeKmIb.ChGta(values).iterator();
                int i16 = 1;
                while (it7.hasNext()) {
                    wrznDVW wrzndvw6 = (wrznDVW) it7.next();
                    FibivntCh fibivntCh2 = wrzndvw6.qLct9R1Ik;
                    List<kQodHQ> list5 = fibivntCh2 != null ? fibivntCh2.f6rOkeW : null;
                    if (list5 == null || list5.isEmpty()) {
                        hykpauvu2 = hykpauvu;
                        dk9qfo2 = dk9qfo;
                        qoGMi5 = qoGMi5;
                        it7 = it7;
                        i11 = i11;
                    } else {
                        int hashCode2 = list5.hashCode() + cJndfciT.ETXmI(i16 * 31, i11, wrzndvw6.f6rOkeW);
                        i16 = hashCode2;
                        for (kQodHQ kqodhq : list5) {
                            ArrayList krCyMP = vgE25n5N.krCyMP(new String[]{kqodhq.whjgU, kqodhq.ul9uLJUM});
                            int size = krCyMP.size();
                            int i17 = i16;
                            int i18 = 0;
                            while (i18 < size) {
                                int i19 = i18 + 1;
                                String str7 = (String) krCyMP.get(i18);
                                ArrayList arrayList5 = krCyMP;
                                DataModel_yluye kYyJL6z2 = EffectDef_sTjtLM2WD.kYyJL6z(qoGMi5, wrzndvw6, str7);
                                if (kYyJL6z2 == null) {
                                    krCyMP = arrayList5;
                                    i17 *= 31;
                                    i18 = i19;
                                } else {
                                    QoGMi qoGMi6 = qoGMi5;
                                    Object obj = kYyJL6z2.AAWjF6fH;
                                    Object obj2 = kYyJL6z2.ADIKda;
                                    String VqSO4Lt2 = H6OWkXZ5h.VqSO4Lt("param:", str7, ":value");
                                    wrznDVW wrzndvw7 = (wrznDVW) obj2;
                                    int i20 = size;
                                    String str8 = wrzndvw7.f6rOkeW;
                                    Iterator it8 = it7;
                                    fGWhN fgwhn = (fGWhN) obj;
                                    int hashCode3 = Boolean.hashCode(dk9qfo2 != null && dk9qfo2.f6rOkeW(str8, VqSO4Lt2)) + ((hykpauvu2.UgSSdblux(str8, VqSO4Lt2).hashCode() + ((fgwhn.hashCode() + cJndfciT.ETXmI(i17 * 31, 31, str8)) * 31)) * 31);
                                    wpgrIiwlt wpgriiwlt = wpgrIiwlt.f6rOkeW;
                                    if (wpgrIiwlt.whjgU(fgwhn)) {
                                        int DataModel_i21 = hashCode3 * 31;
                                        eLs9D els9d = fgwhn.pCMOplmOO;
                                        if (els9d == null) {
                                            qoGMi3 = qoGMi6;
                                            i6 = 0;
                                            arrayList4 = arrayList5;
                                        } else {
                                            if (els9d.f6rOkeW && !els9d.whjgU.isEmpty()) {
                                                try {
                                                    String str9 = wrzndvw7.f6rOkeW;
                                                    long j5 = wrzndvw7.pCMOplmOO;
                                                    eCD0vO1o ecd0vo1o = wrzndvw7.VqSO4Lt;
                                                    List list6 = ecd0vo1o != null ? ecd0vo1o.f6rOkeW : null;
                                                    if (list6 == null) {
                                                        list6 = iSrlW8ZYG.ADIKda;
                                                    }
                                                    PquFic3D pquFic3D = new PquFic3D(str9, j5, list6, fgwhn);
                                                    qoGMi3 = qoGMi6;
                                                    arrayList4 = arrayList5;
                                                    try {
                                                        i6 = wpgrIiwlt.l844Z(hykpauvu, pquFic3D, fgwhn, els9d, dk9qfo2, new ArrayList((Collection) ((ThreadLocal) wpgrIiwlt.ul9uLJUM.AAWjF6fH).get())).HFMOOd6dn;
                                                    } catch (Throwable unused) {
                                                    }
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            qoGMi3 = qoGMi6;
                                            arrayList4 = arrayList5;
                                            i6 = 0;
                                        }
                                        dk9qfo2 = dk9qfo;
                                        i17 = DataModel_i21 + i6;
                                        qoGMi5 = qoGMi3;
                                        krCyMP = arrayList4;
                                        i18 = i19;
                                        size = i20;
                                        it7 = it8;
                                        hykpauvu2 = hykpauvu;
                                    } else {
                                        hykpauvu2 = hykpauvu;
                                        dk9qfo2 = dk9qfo;
                                        krCyMP = arrayList5;
                                        i17 = hashCode3;
                                        qoGMi5 = qoGMi6;
                                        i18 = i19;
                                        size = i20;
                                        it7 = it8;
                                    }
                                }
                            }
                            hykpauvu2 = hykpauvu;
                            dk9qfo2 = dk9qfo;
                            i16 = i17;
                        }
                        i11 = 31;
                        hykpauvu2 = hykpauvu;
                        dk9qfo2 = dk9qfo;
                    }
                }
                qoGMi2 = qoGMi5;
                ezDzCv6 = i13 + i16;
                int i22 = ezDzCv6;
                ddm1RwU ddm1rwu = new ddm1RwU(hykpauvu, str, ib3ryy, dk9qfo, wrzndvw4, qoGMi2, mryslmt3, 6);
                LinkedHashMap linkedHashMap3 = p8Rgwf.whjgU;
                gUgBW1mY gugbw1my2 = p8Rgwf.f6rOkeW;
                List list7 = whjgU.pCMOplmOO;
                if (j >= j4) {
                    ib3ryy2 = whjgU;
                } else {
                    List list8 = whjgU.ADIKda;
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it9 = list8.iterator();
                    while (it9.hasNext()) {
                        q6SFg92 q6sfg92 = (q6SFg92) it9.next();
                        if (q6sfg92.ezDzCv6 && q6sfg92.ETXmI == vuVu21O4x.PHYSICS) {
                            List<String> bZnQgG = BVWVeKmIb.bZnQgG(q6sfg92.ul9uLJUM);
                            ArrayList arrayList7 = new ArrayList();
                            for (String str10 : bZnQgG) {
                                gUgBW1mY gugbw1my3 = gugbw1my2;
                                Iterator it10 = list7.iterator();
                                int i23 = 0;
                                while (true) {
                                    if (!it10.hasNext()) {
                                        it2 = it9;
                                        i23 = -1;
                                        break;
                                    }
                                    it2 = it9;
                                    if (((u6rhnCywH) it10.next()).f6rOkeW.equals(str10)) {
                                        break;
                                    }
                                    i23++;
                                    it9 = it2;
                                }
                                Integer valueOf = Integer.valueOf(i23);
                                if (i23 < 0) {
                                    valueOf = null;
                                }
                                if (valueOf != null) {
                                    arrayList7.add(valueOf);
                                }
                                gugbw1my2 = gugbw1my3;
                                it9 = it2;
                            }
                            gugbw1my = gugbw1my2;
                            it = it9;
                            if (arrayList7.size() >= 2) {
                                o07ck5m = new O07ck5m(BVWVeKmIb.VlVBNV4cW(arrayList7), q6sfg92);
                                if (o07ck5m == null) {
                                    arrayList6.add(o07ck5m);
                                }
                                gugbw1my2 = gugbw1my;
                                it9 = it;
                            }
                        } else {
                            gugbw1my = gugbw1my2;
                            it = it9;
                        }
                        o07ck5m = null;
                        if (o07ck5m == null) {
                        }
                        gugbw1my2 = gugbw1my;
                        it9 = it;
                    }
                    gUgBW1mY gugbw1my4 = gugbw1my2;
                    if (arrayList6.isEmpty()) {
                        ib3ryy2 = whjgU;
                    } else {
                        gugbw1my4.DeqBrqJkz();
                        try {
                            Ro88aaJ ro88aaJ = new Ro88aaJ(str, i22);
                            wWiEP0 wwiep0 = (wWiEP0) linkedHashMap3.remove(ro88aaJ);
                            if (wwiep0 == null) {
                                wwiep0 = new wWiEP0();
                            }
                            ArrayList arrayList8 = wwiep0.ezDzCv6;
                            linkedHashMap3.put(ro88aaJ, wwiep0);
                            while (linkedHashMap3.size() > 96) {
                                Set keySet = linkedHashMap3.keySet();
                                keySet.getClass();
                                linkedHashMap3.remove(BVWVeKmIb.vMWSEP5G(keySet));
                            }
                            gugbw1my4.A05T2PMh();
                            double d5 = (j - j4) / 16.666666666666668d;
                            long floor = (long) Math.floor(d5);
                            double d6 = d5 - floor;
                            long j6 = floor + 1;
                            yjvenPci yjvenpci = new yjvenPci(arrayList6, wrzndvw3, ddm1rwu, o06gp4v2, j4);
                            ArrayList arrayList9 = arrayList6;
                            long j7 = j4;
                            double[] dArr5 = (double[]) yjvenpci.pCMOplmOO;
                            double[] dArr6 = (double[]) yjvenpci.HFMOOd6dn;
                            gugbw1my4.DeqBrqJkz();
                            try {
                                HashMap hashMap = wwiep0.f6rOkeW;
                                ArrayList arrayList10 = new ArrayList();
                                ib3ryy2 = whjgU;
                                int size2 = arrayList8.size();
                                int i24 = 0;
                                while (i24 < size2) {
                                    Object obj3 = arrayList8.get(i24);
                                    i24++;
                                    int i25 = size2;
                                    ArrayList arrayList11 = arrayList9;
                                    List list9 = list7;
                                    if (((liCzYBP) obj3).f6rOkeW <= j6) {
                                        arrayList10.add(obj3);
                                    }
                                    size2 = i25;
                                    arrayList9 = arrayList11;
                                    list7 = list9;
                                }
                                ArrayList arrayList12 = arrayList9;
                                List list10 = list7;
                                Iterator it11 = arrayList10.iterator();
                                if (it11.hasNext()) {
                                    next = it11.next();
                                    if (it11.hasNext()) {
                                        long j8 = ((liCzYBP) next).f6rOkeW;
                                        while (true) {
                                            Object next2 = it11.next();
                                            Object obj4 = next;
                                            long j9 = ((liCzYBP) next2).f6rOkeW;
                                            if (j8 < j9) {
                                                j8 = j9;
                                                next = next2;
                                            } else {
                                                next = obj4;
                                            }
                                            if (!it11.hasNext()) {
                                                break;
                                            }
                                            list10 = list10;
                                            it11 = it11;
                                            arrayList8 = arrayList8;
                                        }
                                    }
                                } else {
                                    next = null;
                                }
                                liCzYBP liczybp = (liCzYBP) next;
                                long j10 = -1;
                                for (Object obj5 : hashMap.keySet()) {
                                    obj5.getClass();
                                    long longValue = ((Number) obj5).longValue();
                                    if (j10 + 1 <= longValue && longValue <= j6) {
                                        j10 = longValue;
                                    }
                                }
                                try {
                                    if (liczybp != null) {
                                        j2 = j10;
                                        if (liczybp.f6rOkeW >= j2) {
                                            arrayList8.remove(liczybp);
                                            if (liczybp == null) {
                                                yjvenpci.ezDzCv6(p8Rgwf.whjgU(j7, 0L));
                                                liczybp = new liCzYBP(0L, Arrays.copyOf(dArr6, dArr6.length), Arrays.copyOf(dArr6, dArr6.length));
                                                gugbw1my4.DeqBrqJkz();
                                                try {
                                                    wwiep0.f6rOkeW(liczybp);
                                                } finally {
                                                }
                                            }
                                            double[] dArr7 = liczybp.ezDzCv6;
                                            dArr = liczybp.whjgU;
                                            while (true) {
                                                j3 = liczybp.f6rOkeW;
                                                if (j3 < j6) {
                                                    break;
                                                }
                                                yjvenpci.ezDzCv6(p8Rgwf.whjgU(j7, j3 + 1));
                                                ArrayList arrayList13 = (ArrayList) yjvenpci.whjgU;
                                                int size3 = arrayList13.size();
                                                int i26 = 0;
                                                int i27 = 0;
                                                while (i27 < size3) {
                                                    Object obj6 = arrayList13.get(i27);
                                                    i27++;
                                                    double[] dArr8 = dArr;
                                                    O07ck5m o07ck5m2 = (O07ck5m) obj6;
                                                    ArrayList arrayList14 = arrayList13;
                                                    int length = o07ck5m2.f6rOkeW.length;
                                                    dArr5[i26] = dArr6[i26];
                                                    int i28 = i26 + 1;
                                                    dArr5[i28] = dArr6[i28];
                                                    int i29 = size3;
                                                    int i30 = 1;
                                                    while (i30 < length) {
                                                        int i31 = (i30 * 2) + i26;
                                                        int i32 = i31 - 2;
                                                        double d7 = dArr6[i31] - dArr6[i32];
                                                        int i33 = i31 + 1;
                                                        int i34 = i31 - 1;
                                                        double d8 = dArr6[i33] - dArr6[i34];
                                                        double sqrt2 = Math.sqrt((d8 * d8) + (d7 * d7));
                                                        if (sqrt2 < 1.0E-6d) {
                                                            dArr5[i31] = dArr5[i32];
                                                            dArr5[i33] = dArr5[i34];
                                                            i4 = length;
                                                            i5 = i30;
                                                        } else {
                                                            double Ads_d9 = d7 / sqrt2;
                                                            double Graphics_d10 = d8 / sqrt2;
                                                            i4 = length;
                                                            if (i30 >= 2) {
                                                                int i35 = i31 - 4;
                                                                double UI_d11 = dArr6[i32] - dArr6[i35];
                                                                int i36 = i31 - 3;
                                                                double d12 = dArr6[i34] - dArr6[i36];
                                                                double d13 = dArr5[i32] - dArr5[i35];
                                                                double d14 = dArr5[i34] - dArr5[i36];
                                                                double sqrt3 = Math.sqrt(((d14 * d14) + (d13 * d13)) * ((d12 * d12) + (UI_d11 * UI_d11)));
                                                                if (sqrt3 > 1.0E-6d) {
                                                                    double d15 = ((d12 * d14) + (UI_d11 * d13)) / sqrt3;
                                                                    double whjgU2 = H6OWkXZ5h.whjgU(d12, d13, UI_d11 * d14, sqrt3);
                                                                    double d16 = (Ads_d9 * d15) - (Graphics_d10 * whjgU2);
                                                                    Graphics_d10 = (Graphics_d10 * d15) + (Ads_d9 * whjgU2);
                                                                    d2 = d16;
                                                                    i5 = i30;
                                                                    double d17 = 1.0d - o07ck5m2.whjgU;
                                                                    double d18 = dArr8[i31];
                                                                    double LjzdkTaiR2 = x81uH1X.LjzdkTaiR(d18, dArr7[i31], d17, d18);
                                                                    double d19 = o07ck5m2.ezDzCv6;
                                                                    double f6rOkeW = x81uH1X.f6rOkeW(d2, d19, sqrt2, LjzdkTaiR2);
                                                                    double d20 = d2;
                                                                    double d21 = dArr8[i33];
                                                                    double UI_d22 = Graphics_d10;
                                                                    double f6rOkeW2 = (o07ck5m2.ul9uLJUM * sqrt2) + x81uH1X.f6rOkeW(UI_d22, d19, sqrt2, x81uH1X.LjzdkTaiR(d21, dArr7[i33], d17, d21));
                                                                    double d23 = f6rOkeW - dArr5[i32];
                                                                    double d24 = f6rOkeW2 - dArr5[i34];
                                                                    sqrt = Math.sqrt((d24 * d24) + (d23 * d23));
                                                                    if (sqrt > 1.0E-6d || Math.abs(sqrt) > Double.MAX_VALUE) {
                                                                        d3 = dArr6[i31];
                                                                        d4 = dArr6[i33];
                                                                    } else {
                                                                        double d25 = d23 / sqrt;
                                                                        double d26 = d24 / sqrt;
                                                                        if ((d26 * UI_d22) + (d25 * d20) < 0.5d) {
                                                                            double d27 = (d26 * d20) - (d25 * UI_d22) < 0.0d ? -1.0d : 1.0d;
                                                                            d25 = (d20 * 0.5d) - ((UI_d22 * 0.8660254037844386d) * d27);
                                                                            d26 = (0.5d * UI_d22) + (0.8660254037844386d * d20 * d27);
                                                                        }
                                                                        d3 = (d25 * sqrt2) + dArr5[i32];
                                                                        d4 = (d26 * sqrt2) + dArr5[i34];
                                                                    }
                                                                    dArr5[i31] = d3;
                                                                    dArr5[i33] = d4;
                                                                }
                                                            }
                                                            d2 = Ads_d9;
                                                            i5 = i30;
                                                            double d172 = 1.0d - o07ck5m2.whjgU;
                                                            double d182 = dArr8[i31];
                                                            double LjzdkTaiR22 = x81uH1X.LjzdkTaiR(d182, dArr7[i31], d172, d182);
                                                            double d192 = o07ck5m2.ezDzCv6;
                                                            double f6rOkeW3 = x81uH1X.f6rOkeW(d2, d192, sqrt2, LjzdkTaiR22);
                                                            double d202 = d2;
                                                            double d212 = dArr8[i33];
                                                            double d222 = Graphics_d10;
                                                            double f6rOkeW22 = (o07ck5m2.ul9uLJUM * sqrt2) + x81uH1X.f6rOkeW(d222, d192, sqrt2, x81uH1X.LjzdkTaiR(d212, dArr7[i33], d172, d212));
                                                            double d232 = f6rOkeW3 - dArr5[i32];
                                                            double d242 = f6rOkeW22 - dArr5[i34];
                                                            sqrt = Math.sqrt((d242 * d242) + (d232 * d232));
                                                            if (sqrt > 1.0E-6d) {
                                                            }
                                                            d3 = dArr6[i31];
                                                            d4 = dArr6[i33];
                                                            dArr5[i31] = d3;
                                                            dArr5[i33] = d4;
                                                        }
                                                        i30 = i5 + 1;
                                                        length = i4;
                                                    }
                                                    i26 += length * 2;
                                                    arrayList13 = arrayList14;
                                                    size3 = i29;
                                                    dArr = dArr8;
                                                }
                                                dArr4 = dArr;
                                                vgE25n5N.CaRhJh1(dArr5, dArr7, 0, 14);
                                                for (int i37 = 0; i37 < yjvenpci.f6rOkeW; i37++) {
                                                    double d28 = dArr4[i37];
                                                    dArr4[i37] = dArr7[i37];
                                                    dArr7[i37] = d28;
                                                }
                                                liczybp.f6rOkeW++;
                                                gUgBW1mY gugbw1my5 = p8Rgwf.f6rOkeW;
                                                gugbw1my4.DeqBrqJkz();
                                                try {
                                                    wwiep0.f6rOkeW(liczybp);
                                                    gugbw1my4.A05T2PMh();
                                                    dArr = dArr4;
                                                } finally {
                                                }
                                            }
                                            double[] dArr9 = dArr;
                                            double[] dArr10 = (double[]) yjvenpci.UgSSdblux;
                                            yjvenpci.whjgU(j);
                                            char c = 3;
                                            d = (dArr10[0] * dArr10[3]) - (dArr10[1] * dArr10[2]);
                                            if (Math.abs(d) <= 1.0E-12d) {
                                                int size4 = arrayList12.size();
                                                int i38 = 0;
                                                int i39 = 0;
                                                ArrayList arrayList15 = null;
                                                while (i39 < size4) {
                                                    ArrayList arrayList16 = arrayList12;
                                                    Object obj7 = arrayList16.get(i39);
                                                    i39++;
                                                    int[] iArr = ((O07ck5m) obj7).f6rOkeW;
                                                    int length2 = iArr.length;
                                                    ArrayList arrayList17 = arrayList15;
                                                    int i40 = i38;
                                                    int i41 = 0;
                                                    while (i41 < length2) {
                                                        double d29 = dArr7[i40];
                                                        double LjzdkTaiR3 = x81uH1X.LjzdkTaiR(dArr9[i40], d29, d6, d29) - dArr10[4];
                                                        int i42 = i40 + 1;
                                                        double d30 = dArr7[i42];
                                                        double LjzdkTaiR4 = x81uH1X.LjzdkTaiR(dArr9[i42], d30, d6, d30) - dArr10[5];
                                                        i40 += 2;
                                                        if (i41 != 0) {
                                                            arrayList3 = arrayList8;
                                                            double whjgU3 = H6OWkXZ5h.whjgU(dArr10[2], LjzdkTaiR4, dArr10[c] * LjzdkTaiR3, d);
                                                            double whjgU4 = H6OWkXZ5h.whjgU(dArr10[1], LjzdkTaiR3, dArr10[0] * LjzdkTaiR4, d);
                                                            dArr2 = dArr7;
                                                            list = list10;
                                                            u6rhnCywH u6rhncywh2 = (u6rhnCywH) list.get(iArr[i41]);
                                                            if (Math.abs(whjgU3) > Double.MAX_VALUE || Math.abs(whjgU4) > Double.MAX_VALUE) {
                                                                dArr3 = dArr10;
                                                                i2 = size4;
                                                            } else {
                                                                dArr3 = dArr10;
                                                                i2 = size4;
                                                                i3 = i41;
                                                                if (Math.abs(whjgU3 - u6rhncywh2.UgSSdblux) >= 0.001d || Math.abs(whjgU4 - u6rhncywh2.HFMOOd6dn) >= 0.001d) {
                                                                    if (arrayList17 == null) {
                                                                        arrayList17 = new ArrayList(list);
                                                                    }
                                                                    arrayList17.set(iArr[i3], u6rhnCywH.f6rOkeW(u6rhncywh2, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (float) whjgU3, (float) whjgU4, false, null, null, 927));
                                                                }
                                                                i41 = i3 + 1;
                                                                dArr10 = dArr3;
                                                                size4 = i2;
                                                                list10 = list;
                                                                arrayList8 = arrayList3;
                                                                dArr7 = dArr2;
                                                                c = 3;
                                                            }
                                                        } else {
                                                            dArr2 = dArr7;
                                                            dArr3 = dArr10;
                                                            arrayList3 = arrayList8;
                                                            i2 = size4;
                                                            list = list10;
                                                        }
                                                        i3 = i41;
                                                        i41 = i3 + 1;
                                                        dArr10 = dArr3;
                                                        size4 = i2;
                                                        list10 = list;
                                                        arrayList8 = arrayList3;
                                                        dArr7 = dArr2;
                                                        c = 3;
                                                    }
                                                    arrayList12 = arrayList16;
                                                    i38 = i40;
                                                    arrayList15 = arrayList17;
                                                }
                                                arrayList = arrayList15;
                                            } else {
                                                arrayList = null;
                                            }
                                            arrayList2 = arrayList8;
                                            gugbw1my4.DeqBrqJkz();
                                            arrayList2.add(liczybp);
                                            while (arrayList2.size() > 3) {
                                                arrayList2.remove(0);
                                            }
                                            if (arrayList != null) {
                                                return ib3rYY.f6rOkeW(ib3ryy2, false, null, TimelineKeyframeEngine.ezDzCv6, 0, null, 0L, 0L, arrayList, null, 383);
                                            }
                                        }
                                    } else {
                                        j2 = j10;
                                    }
                                    arrayList2.add(liczybp);
                                    while (arrayList2.size() > 3) {
                                    }
                                    if (arrayList != null) {
                                    }
                                } finally {
                                }
                                liCzYBP liczybp2 = (liCzYBP) hashMap.get(Long.valueOf(j2));
                                if (liczybp2 != null) {
                                    long j11 = liczybp2.f6rOkeW;
                                    double[] dArr11 = liczybp2.whjgU;
                                    double[] copyOf = Arrays.copyOf(dArr11, dArr11.length);
                                    double[] dArr12 = liczybp2.ezDzCv6;
                                    liczybp = new liCzYBP(j11, copyOf, Arrays.copyOf(dArr12, dArr12.length));
                                } else {
                                    liczybp = null;
                                }
                                if (liczybp == null) {
                                }
                                double[] dArr72 = liczybp.ezDzCv6;
                                dArr = liczybp.whjgU;
                                while (true) {
                                    j3 = liczybp.f6rOkeW;
                                    if (j3 < j6) {
                                    }
                                    gugbw1my4.A05T2PMh();
                                    dArr = dArr4;
                                }
                                double[] dArr92 = dArr;
                                double[] dArr102 = (double[]) yjvenpci.UgSSdblux;
                                yjvenpci.whjgU(j);
                                char c2 = 3;
                                d = (dArr102[0] * dArr102[3]) - (dArr102[1] * dArr102[2]);
                                if (Math.abs(d) <= 1.0E-12d) {
                                }
                                arrayList2 = arrayList8;
                                gugbw1my4.DeqBrqJkz();
                            } finally {
                            }
                        } finally {
                        }
                    }
                }
                return ib3ryy2;
            }
        }
        qoGMi2 = qoGMi5;
        int i222 = ezDzCv6;
        ddm1RwU ddm1rwu2 = new ddm1RwU(hykpauvu, str, ib3ryy, dk9qfo, wrzndvw4, qoGMi2, mryslmt3, 6);
        LinkedHashMap linkedHashMap32 = p8Rgwf.whjgU;
        gUgBW1mY gugbw1my22 = p8Rgwf.f6rOkeW;
        List list72 = whjgU.pCMOplmOO;
        if (j >= j4) {
        }
        return ib3ryy2;
    }

    public static QM13DLl5f rinpGNjq6(VflyhM vflyhM, yNf4kkN ynf4kkn, long j, boolean Ads_z, String str, int i) {
        if ((i & 8) != 0) {
            Ads_z = false;
        }
        if ((i & 16) != 0) {
            str = ynf4kkn.l844Z();
        }
        vflyhM.getClass();
        ynf4kkn.getClass();
        return VflyhM.f6rOkeW(vflyhM, str, jdqpC(ynf4kkn, j, Ads_z), efpUr(ynf4kkn), 988);
    }

    public static double rj2oTU(double d, double d2, double d3, double d4, double d5) {
        double d6 = 1.0d - d5;
        return (((d4 - d3) * d5 * d5) + x81uH1X.LjzdkTaiR(d3, d2, d6 * 2.0d * d5, (d2 - d) * d6 * d6)) * 3.0d;
    }

    public static kIOexsmx s58UT5AXy(Timeline_CIEeezFy cIEeezFy, xIoW1C xiow1c, long j) {
        cIEeezFy.getClass();
        xiow1c.getClass();
        return EffectDef_SzY3wFc.nccOKIk2y(cIEeezFy.f6rOkeW, xiow1c.f6rOkeW, xiow1c.whjgU, j, cIEeezFy.yzolvGg, new qf9sQXl(cIEeezFy, 1), ofb4fG(cIEeezFy, xiow1c, j));
    }

    public static final void tDwmhV29(owCtUf owctuf, int i, int i2, int i3, String str) {
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        Integer valueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        linkedHashMap.put("bufferView", valueOf);
        linkedHashMap.put("componentType", Integer.valueOf(i2));
        linkedHashMap.put("count", Integer.valueOf(i3));
        gs0LuPN.v1apS(str, "type");
        owctuf.LyrUgTu(gs0LuPN);
    }

    public static boolean tGbU5au(double[] dArr, ArrayList arrayList, int i, int i2) {
        int intValue = ((Number) arrayList.get(((arrayList.size() + i) - 1) % arrayList.size())).intValue();
        int intValue2 = ((Number) arrayList.get(i)).intValue();
        int intValue3 = ((Number) arrayList.get((i + 1) % arrayList.size())).intValue();
        double rDKpR1 = rDKpR1(dArr, intValue, intValue2, i2);
        double rDKpR12 = rDKpR1(dArr, intValue2, intValue3, i2);
        if (JDp16(dArr, arrayList, i) > 0.0d) {
            if (rDKpR1 < 0.0d || rDKpR12 < 0.0d) {
                return false;
            }
        } else if (rDKpR1 <= 0.0d && rDKpR12 <= 0.0d) {
            return false;
        }
        return true;
    }

    public static boolean tbvUv(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d3 - d;
        double d8 = d4 - d2;
        return Math.abs(((d6 - d2) * d7) - ((d5 - d) * d8)) <= Math.max(1.0d, Math.sqrt((d8 * d8) + (d7 * d7))) * 1.0E-9d && d5 >= Math.min(d, d3) - 1.0E-9d && d5 <= Math.max(d, d3) + 1.0E-9d && d6 >= Math.min(d2, d4) - 1.0E-9d && d6 <= Math.max(d2, d4) + 1.0E-9d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List u7AVZt5(wrznDVW wrzndvw, m9fuUr m9fuur, float f, float f2, ixiNe ixine, List list, ngElQn ngelqn) {
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        wrzndvw.getClass();
        m9fuur.getClass();
        ixine.getClass();
        list.getClass();
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
        if (upkbnef == null) {
            k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
            HZG6iE9 oi1me3gJ = oi1me3gJ(wrzndvw, m9fuur, f, f2, ixine, list, ngelqn);
            return oq9Xze3p.w1oFEcp8(oi1me3gJ.invoke(valueOf, valueOf), oi1me3gJ.invoke(Float.valueOf(f6rOkeW.whjgU()), valueOf), oi1me3gJ.invoke(Float.valueOf(f6rOkeW.whjgU()), Float.valueOf(f6rOkeW.f6rOkeW())), oi1me3gJ.invoke(valueOf, Float.valueOf(f6rOkeW.f6rOkeW())));
        }
        PoseTrack_gUo9vfan guo9vfan = upkbnef.f6rOkeW;
        if (!pE6DD.ezDzCv6(wrzndvw, list)) {
            ixine = ixiNe.ADIKda;
        }
        float[] ETXmI2 = EffectDef_AzTh91e.ETXmI(guo9vfan, m9fuur, f, f2, ixine);
        if (ETXmI2 != null) {
            if (ETXmI2[2] > ETXmI2[0]) {
                if (ETXmI2[3] > ETXmI2[1]) {
                    List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new GXIrryl0((Float.floatToRawIntBits(r10) << 32) | (Float.floatToRawIntBits(r11) & 4294967295L)), new GXIrryl0((Float.floatToRawIntBits(ETXmI2[1]) & 4294967295L) | (Float.floatToRawIntBits(ETXmI2[2]) << 32)), new GXIrryl0((Float.floatToRawIntBits(ETXmI2[3]) & 4294967295L) | (Float.floatToRawIntBits(ETXmI2[2]) << 32)), new GXIrryl0((Float.floatToRawIntBits(ETXmI2[0]) << 32) | (4294967295L & Float.floatToRawIntBits(ETXmI2[3]))));
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
                    Iterator it = w1oFEcp8.iterator();
                    while (it.hasNext()) {
                        long j = ((GXIrryl0) it.next()).f6rOkeW;
                        if (ngelqn != null) {
                            j = ngelqn.f6rOkeW(j);
                        }
                        arrayList.add(new GXIrryl0(j));
                    }
                    return arrayList;
                }
            }
        }
        return iSrlW8ZYG.ADIKda;
    }

    public static int[] udFZ2CUi(float f, int i, int i2) {
        int i3;
        int i4;
        if (i <= 0 || i2 <= 0) {
            return new int[]{0, 0, i, i2};
        }
        float f2 = i;
        float f3 = i2;
        if (f2 / f3 > f) {
            i4 = (int) (f3 * f);
            i3 = i2;
        } else {
            i3 = (int) (f2 / f);
            i4 = i;
        }
        return new int[]{(i - i4) / 2, (i2 - i3) / 2, i4, i3};
    }

    public static final Bitmap ul9uLJUM(Bitmap bitmap, int i) {
        int i2;
        int i3;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i4 = width * height;
        int[] iArr = new int[i4];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        if (width <= 0 || height <= 0) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        boolean[] zArr = new boolean[i4];
        int i5 = 0;
        while (true) {
            i2 = 8;
            if (i5 >= i4) {
                break;
            }
            zArr[i5] = (iArr[i5] >>> 24) >= 8;
            i5++;
        }
        int i6 = 0;
        while (true) {
            if (i6 >= i4) {
                break;
            }
            if (zArr[i6]) {
                i6++;
            } else {
                int i7 = 0;
                while (true) {
                    if (i7 >= i4) {
                        break;
                    }
                    if (zArr[i7]) {
                        int[] iArr2 = new int[i4];
                        int[] iArr3 = new int[i4];
                        int Ads_i8 = 0;
                        while (Ads_i8 < i2) {
                            int UI_i9 = 0;
                            for (int i10 = 0; i10 < height; i10++) {
                                int i11 = 0;
                                while (i11 < width) {
                                    int i12 = (i10 * width) + i11;
                                    if (zArr[i12]) {
                                        i3 = i2;
                                    } else {
                                        i3 = i2;
                                        int i13 = -1;
                                        int i14 = 0;
                                        int i15 = 0;
                                        int i16 = 0;
                                        int i17 = 0;
                                        while (true) {
                                            if (i13 >= 2) {
                                                break;
                                            }
                                            int i18 = -1;
                                            for (int i19 = 2; i18 < i19; i19 = 2) {
                                                int i20 = i11 + i18;
                                                int DataModel_i21 = i10 + i13;
                                                if ((i18 != 0 || i13 != 0) && i20 >= 0 && DataModel_i21 >= 0 && i20 < width && DataModel_i21 < height) {
                                                    int i22 = (DataModel_i21 * width) + i20;
                                                    if (zArr[i22]) {
                                                        int i23 = iArr[i22];
                                                        i15 += (i23 >> 16) & 255;
                                                        i16 += (i23 >> 8) & 255;
                                                        i17 += i23 & 255;
                                                        i14++;
                                                    }
                                                }
                                                i18++;
                                            }
                                            i13++;
                                        }
                                        if (i14 != 0) {
                                            iArr2[i12] = (iArr[i12] & (-16777216)) | ((i15 / i14) << 16) | ((i16 / i14) << 8) | (i17 / i14);
                                            iArr3[UI_i9] = i12;
                                            UI_i9++;
                                        }
                                    }
                                    i11++;
                                    i2 = i3;
                                }
                            }
                            int i24 = i2;
                            if (UI_i9 != 0) {
                                for (int i25 = 0; i25 < UI_i9; i25++) {
                                    int i26 = iArr3[i25];
                                    iArr[i26] = iArr2[i26];
                                    zArr[i26] = true;
                                }
                            }
                            Ads_i8++;
                            i2 = i24;
                        }
                        int i27 = i & 16777215;
                        for (int i28 = 0; i28 < i4; i28++) {
                            if (!zArr[i28]) {
                                iArr[i28] = (iArr[i28] & (-16777216)) | i27;
                            }
                        }
                    } else {
                        i7++;
                    }
                }
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        createBitmap.setPremultiplied(false);
        createBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return createBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList v1apS(double[] dArr, int[] iArr, List list, boolean Ads_z) {
        DataModel_yluye yluyeVar;
        int i;
        int i2;
        int LjzdkTaiR2;
        double d;
        double d2;
        double d3;
        double d4;
        int i3;
        int i4;
        int i5;
        int i6;
        DataModel_yluye yluyeVar2;
        iArr.getClass();
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i7 : iArr) {
            arrayList.add(Integer.valueOf(i7));
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (true) {
            DataModel_yluye yluyeVar3 = null;
            int Ads_i8 = 2;
            int UI_i9 = 1;
            if (!it.hasNext()) {
                for (DataModel_yluye yluyeVar4 : BVWVeKmIb.pKfbhz1(arrayList2, new c4uZ0(new t4kHMQhQ(dArr, UI_i9), Ads_i8, dArr))) {
                    int[] iArr2 = (int[]) yluyeVar4.ADIKda;
                    int intValue = ((Number) yluyeVar4.AAWjF6fH).intValue();
                    if (Ads_z) {
                        int length = iArr2.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 < length) {
                                int size = arrayList.size();
                                for (int i11 = 0; i11 < size; i11++) {
                                    int intValue2 = ((Number) arrayList.get(i11)).intValue() * Ads_i8;
                                    int i12 = iArr2[i10] * Ads_i8;
                                    if (dArr[intValue2] == dArr[i12] && dArr[intValue2 + 1] == dArr[i12 + 1]) {
                                        yluyeVar = new DataModel_yluye(Integer.valueOf(i10), Integer.valueOf(i11));
                                        break;
                                    }
                                }
                                i10++;
                            } else {
                                int length2 = iArr2.length;
                                for (int i13 = 0; i13 < length2; i13++) {
                                    int size2 = arrayList.size();
                                    int i14 = 0;
                                    while (i14 < size2) {
                                        int intValue3 = ((Number) arrayList.get(i14)).intValue();
                                        i14++;
                                        int intValue4 = ((Number) arrayList.get(i14 % arrayList.size())).intValue();
                                        int i15 = iArr2[i13];
                                        int i16 = intValue3 * Ads_i8;
                                        int i17 = intValue4 * Ads_i8;
                                        int i18 = i15 * 2;
                                        if (tbvUv(dArr[i16], dArr[i16 + UI_i9], dArr[i17], dArr[i17 + UI_i9], dArr[i18], dArr[i18 + UI_i9])) {
                                            arrayList.add(i14, Integer.valueOf(i15));
                                            yluyeVar = new DataModel_yluye(Integer.valueOf(i13), Integer.valueOf(i14));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    yluyeVar = yluyeVar3;
                    if (yluyeVar != null) {
                        intValue = ((Number) yluyeVar.ADIKda).intValue();
                    }
                    if (yluyeVar != null) {
                        i4 = ((Number) yluyeVar.AAWjF6fH).intValue();
                        yluyeVar2 = yluyeVar3;
                        i = Ads_i8;
                        i2 = UI_i9;
                    } else {
                        int i19 = iArr2[intValue];
                        int i20 = i19 * 2;
                        double d5 = dArr[i20];
                        double d6 = dArr[i20 + UI_i9];
                        int size3 = arrayList.size();
                        int DataModel_i21 = -1;
                        double d7 = d5;
                        int i22 = 0;
                        double d8 = Double.POSITIVE_INFINITY;
                        while (i22 < size3) {
                            int intValue5 = ((Number) arrayList.get(i22)).intValue();
                            int i23 = i22 + 1;
                            int intValue6 = ((Number) arrayList.get(i23 % arrayList.size())).intValue();
                            int i24 = intValue5 * 2;
                            double Ads_d9 = dArr[i24 + 1];
                            int i25 = intValue6 * Ads_i8;
                            double Graphics_d10 = dArr[i25 + 1];
                            DataModel_yluye yluyeVar5 = yluyeVar3;
                            int i26 = Ads_i8;
                            if ((Ads_d9 > d6 ? UI_i9 : 0) != (Graphics_d10 > d6 ? UI_i9 : 0)) {
                                double UI_d11 = dArr[i24];
                                double d12 = (((dArr[i25] - UI_d11) * (d6 - Ads_d9)) / (Graphics_d10 - Ads_d9)) + UI_d11;
                                if (d12 >= d7 && d12 < d8) {
                                    DataModel_i21 = i22;
                                    d8 = d12;
                                }
                            }
                            yluyeVar3 = yluyeVar5;
                            Ads_i8 = i26;
                            i22 = i23;
                        }
                        ArrayList arrayList3 = yluyeVar3;
                        i = Ads_i8;
                        if (DataModel_i21 < 0) {
                            vga4y9f vga4y9fVar = (vga4y9f) oq9Xze3p.udFZ2CUi(arrayList).iterator();
                            if (!vga4y9fVar.QVd7WzeM) {
                                Analytics_hLre3N.yzolvGg();
                                return arrayList3;
                            }
                            int nextInt = vga4y9fVar.nextInt();
                            if (vga4y9fVar.QVd7WzeM) {
                                double d13 = d7;
                                double IexGxNR = IexGxNR(dArr[((Number) arrayList.get(nextInt)).intValue() * 2], dArr[(((Number) arrayList.get(nextInt)).intValue() * 2) + UI_i9], d13, d6);
                                while (true) {
                                    int nextInt2 = vga4y9fVar.nextInt();
                                    double d14 = dArr[((Number) arrayList.get(nextInt2)).intValue() * 2];
                                    double d15 = dArr[(((Number) arrayList.get(nextInt2)).intValue() * 2) + UI_i9];
                                    i2 = UI_i9;
                                    i5 = i19;
                                    double d16 = IexGxNR;
                                    IexGxNR = IexGxNR(d14, d15, d13, d6);
                                    double d17 = d13;
                                    if (Double.compare(d16, IexGxNR) > 0) {
                                        nextInt = nextInt2;
                                    } else {
                                        IexGxNR = d16;
                                    }
                                    if (!vga4y9fVar.QVd7WzeM) {
                                        break;
                                    }
                                    UI_i9 = i2;
                                    d13 = d17;
                                    i19 = i5;
                                }
                                i6 = i5;
                            } else {
                                i2 = UI_i9;
                                i6 = i19;
                            }
                            LjzdkTaiR2 = LjzdkTaiR(dArr, arrayList, nextInt, i6);
                        } else {
                            i2 = UI_i9;
                            int size4 = (DataModel_i21 + 1) % arrayList.size();
                            if (dArr[((Number) arrayList.get(DataModel_i21)).intValue() * 2] <= dArr[((Number) arrayList.get(size4)).intValue() * 2]) {
                                DataModel_i21 = size4;
                            }
                            double d18 = dArr[((Number) arrayList.get(DataModel_i21)).intValue() * 2];
                            double d19 = dArr[(((Number) arrayList.get(DataModel_i21)).intValue() * 2) + i2];
                            if (d18 == d8 && d19 == d6) {
                                LjzdkTaiR2 = LjzdkTaiR(dArr, arrayList, DataModel_i21, i19);
                            } else {
                                int size5 = arrayList.size();
                                double d20 = Double.POSITIVE_INFINITY;
                                double d21 = Double.POSITIVE_INFINITY;
                                int i27 = DataModel_i21;
                                int i28 = 0;
                                while (i28 < size5) {
                                    int intValue7 = ((Number) arrayList.get(i28)).intValue() * 2;
                                    double UI_d22 = dArr[intValue7];
                                    double d23 = dArr[intValue7 + i2];
                                    if (UI_d22 <= d7 || ((UI_d22 == d18 && d23 == d19) || JDp16(dArr, arrayList, i28) > 0.0d)) {
                                        double d24 = d7;
                                        d = d8;
                                        d2 = d24;
                                        d3 = d19;
                                        d4 = d18;
                                        i3 = i28;
                                    } else {
                                        double d25 = d6;
                                        double d26 = d18;
                                        i3 = i28;
                                        double d27 = d7;
                                        boolean nRQYckxJL = nRQYckxJL(d27, d25, d8, d6, d26, d19, UI_d22, d23);
                                        double d28 = d8;
                                        d2 = d27;
                                        d3 = d19;
                                        d4 = d26;
                                        d = d28;
                                        d6 = d25;
                                        if (nRQYckxJL && tGbU5au(dArr, arrayList, i3, i19)) {
                                            double abs = Math.abs(d23 - d6) / (UI_d22 - d2);
                                            double IexGxNR2 = IexGxNR(UI_d22, d23, d2, d6);
                                            if (abs < d20 || (abs == d20 && IexGxNR2 < d21)) {
                                                i27 = i3;
                                                d21 = IexGxNR2;
                                                d20 = abs;
                                            }
                                        }
                                    }
                                    i28 = i3 + 1;
                                    double d29 = d;
                                    d7 = d2;
                                    d8 = d29;
                                    d18 = d4;
                                    d19 = d3;
                                }
                                LjzdkTaiR2 = LjzdkTaiR(dArr, arrayList, i27, i19);
                            }
                        }
                        i4 = LjzdkTaiR2;
                        yluyeVar2 = arrayList3;
                    }
                    ArrayList arrayList4 = new ArrayList(iArr2.length + 2);
                    if (yluyeVar != null) {
                        int length3 = iArr2.length;
                        if (i2 <= length3) {
                            int i29 = i2;
                            while (true) {
                                arrayList4.add(Integer.valueOf(iArr2[(intValue + i29) % iArr2.length]));
                                if (i29 != length3) {
                                    i29++;
                                }
                            }
                        }
                    } else {
                        int length4 = iArr2.length;
                        if (length4 >= 0) {
                            int i30 = 0;
                            while (true) {
                                arrayList4.add(Integer.valueOf(iArr2[(intValue + i30) % iArr2.length]));
                                if (i30 == length4) {
                                    break;
                                }
                                i30++;
                            }
                        }
                        arrayList4.add(arrayList.get(i4));
                    }
                    arrayList.addAll(i4 + 1, arrayList4);
                    yluyeVar3 = yluyeVar2;
                    Ads_i8 = i;
                    UI_i9 = i2;
                }
                return arrayList;
            }
            int[] iArr3 = (int[]) it.next();
            vga4y9f vga4y9fVar2 = (vga4y9f) vgE25n5N.tbvUv(iArr3).iterator();
            if (!vga4y9fVar2.QVd7WzeM) {
                Analytics_hLre3N.yzolvGg();
                return null;
            }
            Object next = vga4y9fVar2.next();
            while (vga4y9fVar2.QVd7WzeM) {
                Object next2 = vga4y9fVar2.next();
                Number number = (Number) next;
                Number number2 = (Number) next2;
                int yzolvGg2 = Timeline_vOY1MgJ.yzolvGg(Double.valueOf(-dArr[iArr3[number.intValue()] * 2]), Double.valueOf(-dArr[iArr3[number2.intValue()] * 2]));
                if (yzolvGg2 == 0) {
                    yzolvGg2 = Timeline_vOY1MgJ.yzolvGg(Double.valueOf(dArr[(iArr3[number.intValue()] * 2) + 1]), Double.valueOf(dArr[(iArr3[number2.intValue()] * 2) + 1]));
                }
                if (yzolvGg2 > 0) {
                    next = next2;
                }
            }
            arrayList2.add(new DataModel_yluye(iArr3, next));
        }
    }

    public static float[] vMWSEP5G(float f, float f2, ixiNe ixine) {
        ixine.getClass();
        float hRCPsn = hRCPsn(f2);
        float[] fArr = new float[16];
        Matrix.perspectiveM(fArr, 0, w1oFEcp8(ixine.HFMOOd6dn), f / f2, hRCPsn * 0.01f, hRCPsn * 100.0f);
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        Matrix.rotateM(fArr2, 0, -ixine.ul9uLJUM, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr2, 0, -ixine.l844Z, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6);
        Matrix.rotateM(fArr2, 0, -ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        Matrix.translateM(fArr2, 0, -ixine.f6rOkeW, -ixine.whjgU, -(hRCPsn(f2) - ixine.ezDzCv6));
        float[] fArr3 = new float[16];
        Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
        float[] fArr4 = new float[16];
        Matrix.multiplyMM(fArr4, 0, LyrUgTu, 0, fArr3, 0);
        wZgCypW(fArr4, ixine.pCMOplmOO, f, f2);
        return fArr4;
    }

    public static float vm8bbaTX(hykPaUvU hykpauvu, String str, u6rhnCywH u6rhncywh, String str2, long j, Timeline_DK9QFO dk9qfo) {
        str.getClass();
        str2.getClass();
        String str3 = u6rhncywh.f6rOkeW;
        if (str2.equals("pin:" + str3 + ":rot")) {
            return vw9q9qHLp(hykpauvu, str, u6rhncywh, j, dk9qfo);
        }
        StringBuilder sb = new StringBuilder("pin:");
        sb.append(str3);
        sb.append(":scale");
        return str2.equals(sb.toString()) ? jaf6vzc1U(hykpauvu, str, u6rhncywh, j, dk9qfo) : UhKhm3qDn(hykpauvu, str, u6rhncywh, j, dk9qfo);
    }

    public static void vnhhF08tq(double[] dArr, int i, int i2, double d, double d2, double d3, double d4, double d5, ArrayList arrayList, int i3) {
        int i4;
        int i5 = i * 2;
        double d6 = dArr[i5];
        double d7 = dArr[i5 + 1];
        int i6 = i2 * 2;
        double d8 = dArr[i6];
        double Ads_d9 = dArr[i6 + 1];
        int i7 = i2 - i;
        int Ads_i8 = i7 + 1;
        if (Ads_i8 == 2) {
            double Graphics_d10 = d8 - d6;
            double UI_d11 = Ads_d9 - d7;
            double sqrt = Math.sqrt((UI_d11 * UI_d11) + (Graphics_d10 * Graphics_d10)) / 3.0d;
            arrayList.add(new SEssj((float) d6, (float) d7, (float) ((d * sqrt) + d6), (float) ((d2 * sqrt) + d7), (float) ((d3 * sqrt) + d8), (float) ((sqrt * d4) + Ads_d9), (float) d8, (float) Ads_d9));
            return;
        }
        double[] dArr2 = new double[Ads_i8];
        int UI_i9 = i + 1;
        if (UI_i9 <= i2) {
            int i10 = UI_i9;
            while (true) {
                int i11 = i10 * 2;
                double d12 = dArr[i11] - dArr[i11 - 2];
                double d13 = dArr[i11 + 1] - dArr[i11 - 1];
                int i12 = i10 - i;
                dArr2[i12] = Math.sqrt((d13 * d13) + (d12 * d12)) + dArr2[i12 - 1];
                if (i10 == i2) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        double d14 = dArr2[i7];
        if (d14 > 0.0d) {
            for (int i13 = 0; i13 < Ads_i8; i13++) {
                dArr2[i13] = dArr2[i13] / d14;
            }
        }
        double[] ABtCvv = ABtCvv(dArr, i, i2, dArr2, d, d2, d3, d4);
        q4fsIgHb4 nATouEU = nATouEU(i, i2, dArr, ABtCvv, dArr2);
        double d15 = nATouEU.f6rOkeW;
        int i14 = 4;
        if (d15 > d5 && d15 < 16.0d * d5) {
            int i15 = 0;
            while (i15 < i14) {
                int length = dArr2.length;
                double[] dArr3 = new double[length];
                int length2 = dArr2.length;
                for (int i16 = 0; i16 < length2; i16++) {
                    double d16 = dArr2[i16];
                    int i17 = (i + i16) * 2;
                    double qLct9R1Ik2 = qLct9R1Ik(ABtCvv[0], ABtCvv[2], ABtCvv[i14], ABtCvv[6], d16) - dArr[i17];
                    double qLct9R1Ik3 = qLct9R1Ik(ABtCvv[1], ABtCvv[3], ABtCvv[5], ABtCvv[7], d16) - dArr[i17 + 1];
                    double rj2oTU2 = rj2oTU(ABtCvv[0], ABtCvv[2], ABtCvv[i14], ABtCvv[6], d16);
                    double rj2oTU3 = rj2oTU(ABtCvv[1], ABtCvv[3], ABtCvv[5], ABtCvv[7], d16);
                    double rGxYDgGQl2 = rGxYDgGQl(ABtCvv[0], ABtCvv[2], ABtCvv[i14], ABtCvv[6], d16) * qLct9R1Ik2;
                    double rGxYDgGQl3 = (rGxYDgGQl(ABtCvv[1], ABtCvv[3], ABtCvv[5], ABtCvv[7], d16) * qLct9R1Ik3) + rGxYDgGQl2 + (rj2oTU3 * rj2oTU3) + (rj2oTU2 * rj2oTU2);
                    if (Math.abs(rGxYDgGQl3) >= 1.0E-12d) {
                        d16 = EffectDef_p54LN8d.lfEweIeJ(d16 - (((qLct9R1Ik3 * rj2oTU3) + (qLct9R1Ik2 * rj2oTU2)) / rGxYDgGQl3), 0.0d, 1.0d);
                    }
                    dArr3[i16] = d16;
                }
                dArr3[0] = 0.0d;
                dArr3[length - 1] = 1.0d;
                for (int i18 = 1; i18 < length; i18++) {
                    double d17 = dArr3[i18];
                    double d18 = dArr3[i18 - 1];
                    if (d17 < d18) {
                        dArr3[i18] = d18;
                    }
                }
                int i19 = i15;
                dArr2 = dArr3;
                i4 = i14;
                double[] ABtCvv2 = ABtCvv(dArr, i, i2, dArr2, d, d2, d3, d4);
                nATouEU = nATouEU(i, i2, dArr, ABtCvv2, dArr2);
                if (nATouEU.f6rOkeW <= d5) {
                    ABtCvv = ABtCvv2;
                    break;
                } else {
                    i15 = i19 + 1;
                    ABtCvv = ABtCvv2;
                    i14 = i4;
                }
            }
        }
        i4 = i14;
        if (nATouEU.f6rOkeW <= d5 || i3 >= 12) {
            arrayList.add(new SEssj((float) ABtCvv[0], (float) ABtCvv[1], (float) ABtCvv[2], (float) ABtCvv[3], (float) ABtCvv[i4], (float) ABtCvv[5], (float) ABtCvv[6], (float) ABtCvv[7]));
            return;
        }
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(nATouEU.whjgU, UI_i9, i2 - 1);
        int i20 = (Nz1TwXGk - 1) * 2;
        int DataModel_i21 = (Nz1TwXGk + 1) * 2;
        double[] xBmcM = xBmcM(dArr[i20] - dArr[DataModel_i21], dArr[i20 + 1] - dArr[DataModel_i21 + 1]);
        int i22 = i3 + 1;
        vnhhF08tq(dArr, i, Nz1TwXGk, d, d2, xBmcM[0], xBmcM[1], d5, arrayList, i22);
        vnhhF08tq(dArr, Nz1TwXGk, i2, -xBmcM[0], -xBmcM[1], d3, d4, d5, arrayList, i22);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float vw9q9qHLp(hykPaUvU hykpauvu, String str, u6rhnCywH u6rhncywh, long j, Timeline_DK9QFO dk9qfo) {
        float f;
        String str2;
        boolean Ads_z;
        float f2;
        float f3;
        float ADIKda;
        float f4;
        hykpauvu.getClass();
        str.getClass();
        String VqSO4Lt2 = H6OWkXZ5h.VqSO4Lt("pin:", u6rhncywh.f6rOkeW, ":rot");
        Map map = u6rhncywh.ADIKda;
        map.getClass();
        Float f5 = (Float) map.get("rot");
        if (f5 != null) {
            if (Math.abs(f5.floatValue()) > Float.MAX_VALUE) {
                f5 = null;
            }
            if (f5 != null) {
                f = f5.floatValue();
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, -720.0f, 720.0f);
                float f6 = 720.0f;
                if (dk9qfo == null) {
                    Float l844Z = dk9qfo.l844Z(hykpauvu, str, VqSO4Lt2, j, new li92Nyw(hykpauvu, str, VqSO4Lt2, false, j8bBm6Bc, -720.0f, 720.0f));
                    if (l844Z != null) {
                        ADIKda = l844Z.floatValue();
                        f4 = -720.0f;
                        return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f4, f6);
                    }
                    f2 = j8bBm6Bc;
                    f3 = -720.0f;
                    str2 = VqSO4Lt2;
                    Ads_z = false;
                } else {
                    str2 = VqSO4Lt2;
                    Ads_z = false;
                    f2 = j8bBm6Bc;
                    f3 = -720.0f;
                }
                ADIKda = Timeline_t78RT.ADIKda(hykpauvu, str, str2, Ads_z, f2, f3, 720.0f, j);
                f6 = 720.0f;
                f4 = f3;
                return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f4, f6);
            }
        }
        f = TimelineKeyframeEngine.ezDzCv6;
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f, -720.0f, 720.0f);
        float f62 = 720.0f;
        if (dk9qfo == null) {
        }
        ADIKda = Timeline_t78RT.ADIKda(hykpauvu, str, str2, Ads_z, f2, f3, 720.0f, j);
        f62 = 720.0f;
        f4 = f3;
        return EffectDef_p54LN8d.j8bBm6Bc(ADIKda, f4, f62);
    }

    public static float w1oFEcp8(float f) {
        return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(20.0d)) / EffectDef_p54LN8d.j8bBm6Bc(f, 0.05f, 20.0f))) * 2.0d);
    }

    public static List wDcZsq(Gs0LuPN gs0LuPN, AQxJ86p36 aQxJ86p36) {
        Object qTFpCLH;
        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("controls");
        if (LyrUgTu2 == null) {
            return iSrlW8ZYG.ADIKda;
        }
        HashMap hashMap = new HashMap();
        for (Ary37 ary37 : aQxJ86p36.f6rOkeW) {
            if (!hashMap.containsKey(ary37.whjgU)) {
                hashMap.put(ary37.whjgU, ary37.f6rOkeW);
            }
        }
        List<Ary37> list = aQxJ86p36.f6rOkeW;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Ary37 ary372 : list) {
            DataModel_eQlr9C eqlr9c = NVHKIx9A.f6rOkeW;
            String whjgU = NVHKIx9A.whjgU(ary372.whjgU);
            Object obj = linkedHashMap.get(whjgU);
            if (obj == null) {
                obj = lwH0w.rj2oTU(whjgU, linkedHashMap);
            }
            ((List) obj).add(ary372.f6rOkeW);
        }
        Graphics_EP5YqZ eP5YqZ = new Graphics_EP5YqZ(hashMap, 11, linkedHashMap);
        ArrayList arrayList = new ArrayList();
        int size = LyrUgTu2.f6rOkeW.size();
        for (int i = 0; i < size && arrayList.size() < 64; i++) {
            Gs0LuPN AAWjF6fH2 = LyrUgTu2.AAWjF6fH(i);
            if (AAWjF6fH2 != null) {
                try {
                    qTFpCLH = YjE2wtb2(AAWjF6fH2, "p" + (arrayList.size() + 1), eP5YqZ);
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    qTFpCLH = null;
                }
                PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) qTFpCLH;
                if (yF7Lw != null) {
                    arrayList.add(yF7Lw);
                }
            }
        }
        return arrayList;
    }

    public static PoseTrack_IBowIUW wG8XtF(Timeline_CIEeezFy cIEeezFy, xIoW1C xiow1c, long j) {
        cIEeezFy.getClass();
        xiow1c.getClass();
        qf9sQXl qf9sqxl = new qf9sQXl(cIEeezFy, 1);
        List list = cIEeezFy.f6rOkeW;
        float f = xiow1c.f6rOkeW;
        float f2 = xiow1c.whjgU;
        int i = xiow1c.ezDzCv6;
        list.getClass();
        return new PoseTrack_IBowIUW(qf9sqxl, 2, new mRYsLmT(new psoBTDn(list, (f2 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d))), f, f2, i), qf9sqxl, ofb4fG(cIEeezFy, xiow1c, j)));
    }

    public static void wZgCypW(float[] fArr, rb3uIK rb3uik, float f, float f2) {
        if (rb3uik == null) {
            return;
        }
        float f3 = rb3uik.f6rOkeW;
        float f4 = ((-rb3uik.whjgU) * f2) / f;
        float f5 = (rb3uik.ezDzCv6 * 2.0f) / f;
        float f6 = ((-rb3uik.ul9uLJUM) * f) / f2;
        float UI_f7 = rb3uik.l844Z;
        float f8 = (rb3uik.UgSSdblux * (-2.0f)) / f2;
        for (int i = 0; i < 4; i++) {
            int i2 = i * 4;
            float Ads_f9 = fArr[i2];
            int i3 = i2 + 1;
            float f10 = fArr[i3];
            float f11 = fArr[i2 + 3];
            fArr[i2] = (f5 * f11) + (f4 * f10) + (f3 * Ads_f9);
            float f12 = f11 * f8;
            fArr[i3] = f12 + (f10 * UI_f7) + (Ads_f9 * f6);
        }
    }

    public static double[] xBmcM(double d, double d2) {
        double sqrt = Math.sqrt((d2 * d2) + (d * d));
        return sqrt <= 1.0E-12d ? new double[]{1.0d, 0.0d} : new double[]{d / sqrt, d2 / sqrt};
    }

    public static float[] y5Wb1RRUB(float f, float f2) {
        float[] fArr = new float[16];
        fArr[0] = 2.0f / f;
        fArr[5] = (-2.0f) / f2;
        fArr[10] = 1.0f;
        fArr[15] = 1.0f;
        return fArr;
    }

    public static final N0EFTfx yzolvGg(Bitmap bitmap) {
        Bitmap bitmap2;
        float min = Math.min(1.0f, 512.0f / Math.max(bitmap.getWidth(), bitmap.getHeight()));
        int JYycKj = ModelVideoImportPipeline.JYycKj(bitmap.getWidth() * min);
        int i = JYycKj < 1 ? 1 : JYycKj;
        int JYycKj2 = ModelVideoImportPipeline.JYycKj(bitmap.getHeight() * min);
        int i2 = JYycKj2 < 1 ? 1 : JYycKj2;
        if (i == bitmap.getWidth() && i2 == bitmap.getHeight()) {
            bitmap2 = bitmap;
        } else {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
            createScaledBitmap.getClass();
            bitmap2 = createScaledBitmap;
        }
        int i3 = i * i2;
        try {
            int[] iArr = new int[i3];
            bitmap2.getPixels(iArr, 0, i, 0, 0, i, i2);
            byte[] bArr = new byte[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                bArr[i4] = (byte) (iArr[i4] >>> 24);
            }
            N0EFTfx n0EFTfx = new N0EFTfx(bArr, i, i2);
            if (bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            return n0EFTfx;
        } catch (Throwable th) {
            if (bitmap2 != bitmap) {
                bitmap2.recycle();
            }
            throw th;
        }
    }

    @Override // defpackage.hFrXrc7c
    public int AAWjF6fH() {
        return 1280;
    }

    @Override // defpackage.hFrXrc7c
    public int ADIKda() {
        return 720;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object EdgpIq(Activity activity, ZoQjxgQI zoQjxgQI) {
        RBW2Y8 rbw2y8;
        int i;
        rs1 rs1Var;
        if (zoQjxgQI instanceof RBW2Y8) {
            rbw2y8 = (RBW2Y8) zoQjxgQI;
            int i2 = rbw2y8.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rbw2y8.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = rbw2y8.AAWjF6fH;
                i = rbw2y8.ETXmI;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    rs1 rs1Var2 = (rs1) ((l32) MLInfer_uJAF4F.wZgCypW(activity).VqSO4Lt).ul9uLJUM();
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    qjhlQy0 qjhlqy0 = K7AczM5.f6rOkeW;
                    YxwFqnhGZ yxwFqnhGZ = new YxwFqnhGZ(rs1Var2, activity, skjdi, 2);
                    rbw2y8.ADIKda = rs1Var2;
                    rbw2y8.ETXmI = 1;
                    Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(qjhlqy0, yxwFqnhGZ, rbw2y8);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (K54fJgGL == chvqd) {
                        return chvqd;
                    }
                    rs1Var = rs1Var2;
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rs1Var = rbw2y8.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return Boolean.valueOf(rs1Var.f6rOkeW());
            }
        }
        rbw2y8 = new RBW2Y8(this, zoQjxgQI);
        Object obj2 = rbw2y8.AAWjF6fH;
        i = rbw2y8.ETXmI;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        return Boolean.valueOf(rs1Var.f6rOkeW());
    }

    @Override // defpackage.RujTb
    public String[] HFMOOd6dn() {
        return wZgCypW;
    }

    @Override // defpackage.MQJI7Wx
    public boolean UgSSdblux(Object obj, Object obj2) {
        return EffectDef_kpF3wsvz.efpUr(obj, obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        UI_r6 = android.app.Application.getProcessName();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public REQBECyw VIhQS3(Context context) {
        Object obj;
        String str;
        context.getClass();
        int myPid = Process.myPid();
        ArrayList A05T2PMh = A05T2PMh(context);
        int size = A05T2PMh.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = A05T2PMh.get(i);
            i++;
            if (((gHCoHol9H) ((REQBECyw) obj)).whjgU == myPid) {
                break;
            }
        }
        REQBECyw rEQBECyw = (REQBECyw) obj;
        if (rEQBECyw != null) {
            return rEQBECyw;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 33) {
            str = Process.myProcessName();
            str.getClass();
        } else if (i2 < 28 || str == null) {
            str = "";
        }
        xEp0Zl xep0zl = new xEp0Zl();
        xep0zl.f6rOkeW = str;
        xep0zl.whjgU = myPid;
        byte Ads_b = (byte) (xep0zl.l844Z | 1);
        xep0zl.ezDzCv6 = 0;
        xep0zl.ul9uLJUM = false;
        xep0zl.l844Z = (byte) (((byte) (Ads_b | 2)) | 4);
        return xep0zl.f6rOkeW();
    }

    public void VyNX2(WebView webView, String str, Object... objArr) {
        if (webView != null) {
            StringBuilder sb = new StringBuilder(Token.CATCH);
            sb.append("if(window.omidBridge!==undefined){omidBridge.");
            sb.append(str);
            sb.append("(");
            for (Object obj : objArr) {
                if (obj == null) {
                    sb.append("null");
                } else if (obj instanceof String) {
                    String obj2 = obj.toString();
                    if (obj2.startsWith("{")) {
                        sb.append(obj2);
                    } else {
                        sb.append('\"');
                        sb.append(obj2);
                        sb.append('\"');
                    }
                } else {
                    sb.append(obj);
                }
                sb.append(",");
            }
            sb.setLength(sb.length() - 1);
            sb.append(")}");
            String sb2 = sb.toString();
            Handler handler = webView.getHandler();
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            if (Looper.myLooper() == handler.getLooper()) {
                eqTAAq9U7(webView, sb2);
            } else {
                handler.post(new UI_qs(this, webView, sb2));
            }
        }
    }

    public boolean Wfzx5PyIL(Context context, String str, List list, AQxJ86p36 aQxJ86p36) {
        Object qTFpCLH;
        context.getClass();
        str.getClass();
        list.getClass();
        aQxJ86p36.getClass();
        try {
            String pKfbhz1 = pKfbhz1(fOimT(context), str, list, aQxJ86p36);
            qTFpCLH = Boolean.valueOf(pKfbhz1 == null ? false : EffectDef_AzTh91e.tGbU5au(new File(context.getFilesDir(), "pose_control_presets.json"), pKfbhz1));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        Object obj = Boolean.FALSE;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = obj;
        }
        return ((Boolean) qTFpCLH).booleanValue();
    }

    @Override // defpackage.RujTb
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means Ads_we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method Net_is being called too early, or Net_is being called on start-Ads_up rather than lazily");
    }

    @Override // defpackage.l3RCqHWn
    public Object ezDzCv6(t1 t1Var) {
        Object ADIKda = t1Var.ADIKda(new oOwmwT(Agf6HYCC.class, Executor.class));
        ADIKda.getClass();
        return new ypHWXh((Executor) ADIKda);
    }

    public String fOimT(Context context) {
        Object qTFpCLH;
        try {
            qvLrDS qvlrds = new qvLrDS(this);
            context.getClass();
            qTFpCLH = (String) EffectDef_AzTh91e.w1oFEcp8(new File(context.getFilesDir(), "pose_control_presets.json"), qvlrds);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        return (String) qTFpCLH;
    }

    @Override // defpackage.RujTb
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means Ads_we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method Net_is being called too early, or Net_is being called on start-Ads_up rather than lazily");
    }

    @Override // defpackage.RujTb
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means Ads_we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method Net_is being called too early, or Net_is being called on start-Ads_up rather than lazily");
    }

    @Override // defpackage.hFrXrc7c
    public boolean l844Z(int i, int i2) {
        return i <= 1280 && i2 <= 720;
    }

    public void lfEweIeJ(Context context, String str) {
        Object qTFpCLH;
        String gs0LuPN;
        context.getClass();
        str.getClass();
        try {
            Gs0LuPN Iae6nVod2 = Iae6nVod2(fOimT(context));
            LinkedHashMap linkedHashMap = Iae6nVod2.f6rOkeW;
            if (linkedHashMap.containsKey(FrFCZD.KGq6Kc274(str).toString())) {
                GLRender_Nah0nt.AAWjF6fH(linkedHashMap).remove(FrFCZD.KGq6Kc274(str).toString());
                Gs0LuPN gs0LuPN2 = new Gs0LuPN();
                gs0LuPN2.f6rOkeW.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, 1);
                gs0LuPN2.v1apS(Iae6nVod2, "presets");
                gs0LuPN = gs0LuPN2.toString();
            } else {
                gs0LuPN = null;
            }
            qTFpCLH = Boolean.valueOf(gs0LuPN == null ? false : EffectDef_AzTh91e.tGbU5au(new File(context.getFilesDir(), "pose_control_presets.json"), gs0LuPN));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        Object obj = Boolean.FALSE;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = obj;
        }
    }

    @Override // defpackage.hFrXrc7c
    public int pCMOplmOO() {
        return 2;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 22:
                return "StructuralEqualityPolicy";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.hFrXrc7c
    public int whjgU() {
        return 2;
    }
}
