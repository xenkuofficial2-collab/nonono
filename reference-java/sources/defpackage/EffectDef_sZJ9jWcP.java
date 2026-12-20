package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.foundation.gestures.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.BJ6if9D7;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_sZJ9jWcP {
    public static PKZt48 ezDzCv6 = null;
    public static PKZt48 f6rOkeW = null;
    public static int l844Z = 2;
    public static PKZt48 ul9uLJUM;
    public static PKZt48 whjgU;

    public static void AAWjF6fH(double[] dArr, int i, int i2, double d, boolean[] zArr, int i3) {
        double sqrt;
        zArr[i % i3] = true;
        zArr[i2 % i3] = true;
        int[] iArr = new int[((i2 - i) + 2) * 4];
        iArr[0] = i;
        iArr[1] = i2;
        int i4 = 2;
        while (i4 > 0) {
            int i5 = i4 - 1;
            int i6 = iArr[i5];
            int i7 = i4 - 2;
            int Ads_i8 = iArr[i7];
            int UI_i9 = Ads_i8 + 1;
            if (i6 > UI_i9) {
                int i10 = (Ads_i8 % i3) * 2;
                double d2 = dArr[i10];
                double d3 = dArr[i10 + 1];
                int i11 = (i6 % i3) * 2;
                double d4 = dArr[i11] - d2;
                double d5 = dArr[i11 + 1] - d3;
                double sqrt2 = Math.sqrt((d5 * d5) + (d4 * d4));
                int i12 = -1;
                double d6 = -1.0d;
                while (UI_i9 < i6) {
                    int i13 = (UI_i9 % i3) * 2;
                    double d7 = dArr[i13] - d2;
                    double d8 = dArr[i13 + 1] - d3;
                    if (sqrt2 > 0.0d) {
                        sqrt = Math.abs((d7 * d5) - (d8 * d4)) / sqrt2;
                    } else {
                        sqrt = Math.sqrt((d8 * d8) + (d7 * d7));
                    }
                    if (sqrt > d6) {
                        i12 = UI_i9;
                        d6 = sqrt;
                    }
                    UI_i9++;
                }
                if (d6 > d && i12 >= 0) {
                    zArr[i12 % i3] = true;
                    iArr[i7] = Ads_i8;
                    iArr[i5] = i12;
                    int i14 = i4 + 1;
                    iArr[i4] = i12;
                    i4 += 2;
                    iArr[i14] = i6;
                }
            }
            i4 = i7;
        }
    }

    public static final boolean ADIKda(LinkedHashMap linkedHashMap, LinkedHashSet linkedHashSet, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, List list, Map map, LinkedHashMap linkedHashMap4, Set set, ArrayList arrayList, String str, boolean Ads_z, int i) {
        List list2;
        Map map2;
        ArrayList UwABhz;
        int i2 = i;
        wrznDVW wrzndvw = (wrznDVW) linkedHashMap.get(str);
        if (wrzndvw == null) {
            return true;
        }
        linkedHashSet.add(str);
        boolean z2 = Ads_z && O6GpiiET(wrzndvw);
        String UgSSdblux = z2 ? UgSSdblux(str) : str;
        Integer num = (Integer) linkedHashMap2.get(UgSSdblux);
        if (num == null || num.intValue() != 1) {
            Integer num2 = (Integer) linkedHashMap2.get(UgSSdblux);
            if (num2 != null && num2.intValue() == 2) {
                return EffectDef_kpF3wsvz.efpUr(linkedHashMap3.get(UgSSdblux), Boolean.TRUE);
            }
            if (i2 < 64) {
                linkedHashMap2.put(UgSSdblux, 1);
                if (z2) {
                    list2 = list;
                    List HFMOOd6dn = HFMOOd6dn(str, list2);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : HFMOOd6dn) {
                        if (yzolvGg((wrznDVW) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    UwABhz = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj2 = arrayList2.get(i3);
                        i3++;
                        UwABhz.add(new DataModel_yluye(((wrznDVW) obj2).f6rOkeW, Boolean.FALSE));
                    }
                    map2 = map;
                } else {
                    list2 = list;
                    map2 = map;
                    List list3 = (List) map2.get(str);
                    List list4 = iSrlW8ZYG.ADIKda;
                    if (list3 == null) {
                        list3 = list4;
                    }
                    List v1apS = v1apS(list3);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : v1apS) {
                        wrznDVW wrzndvw2 = (wrznDVW) linkedHashMap.get((String) obj3);
                        if (wrzndvw2 != null && yzolvGg(wrzndvw2)) {
                            arrayList3.add(obj3);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj4 = arrayList3.get(i4);
                        i4++;
                        arrayList4.add(new DataModel_yluye((String) obj4, Boolean.TRUE));
                    }
                    List list5 = (List) linkedHashMap4.get(str);
                    if (list5 != null) {
                        list4 = list5;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj5 : list4) {
                        if (yzolvGg((wrznDVW) obj5)) {
                            arrayList5.add(obj5);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList5, 10));
                    int size3 = arrayList5.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj6 = arrayList5.get(i5);
                        i5++;
                        arrayList6.add(new DataModel_yluye(((wrznDVW) obj6).f6rOkeW, Boolean.FALSE));
                    }
                    UwABhz = BVWVeKmIb.UwABhz(arrayList6, arrayList4);
                }
                ArrayList arrayList7 = UwABhz;
                int size4 = arrayList7.size();
                int i6 = 0;
                boolean z3 = true;
                while (i6 < size4) {
                    int i7 = i6 + 1;
                    DataModel_yluye yluyeVar = (DataModel_yluye) arrayList7.get(i6);
                    int Ads_i8 = i2 + 1;
                    int UI_i9 = size4;
                    String str2 = UgSSdblux;
                    if (!ADIKda(linkedHashMap, linkedHashSet, linkedHashMap2, linkedHashMap3, list2, map2, linkedHashMap4, set, arrayList, (String) yluyeVar.ADIKda, ((Boolean) yluyeVar.AAWjF6fH).booleanValue(), Ads_i8)) {
                        z3 = false;
                    }
                    list2 = list;
                    map2 = map;
                    UgSSdblux = str2;
                    i6 = i7;
                    size4 = UI_i9;
                    i2 = i;
                }
                String str3 = UgSSdblux;
                linkedHashMap2.put(str3, 2);
                linkedHashMap3.put(str3, Boolean.valueOf(z3));
                if (z3 && set.contains(str) && (z2 || !O6GpiiET(wrzndvw))) {
                    arrayList.add(str);
                }
                return z3;
            }
        }
        return false;
    }

    public static JSONObject BeCsUfuE(Context context, Rect rect) {
        JSONObject jSONObject = new JSONObject();
        int i = rect.right - rect.left;
        Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
        jSONObject.put("width", k3Var.f6rOkeW.pCMOplmOO(context, i));
        int i2 = rect.bottom - rect.top;
        pj0 pj0Var = k3Var.f6rOkeW;
        jSONObject.put("height", pj0Var.pCMOplmOO(context, i2));
        jSONObject.put("x", pj0Var.pCMOplmOO(context, rect.left));
        jSONObject.put("y", pj0Var.pCMOplmOO(context, rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    public static final void ETXmI(GH189hEdB gH189hEdB, QM13DLl5f qM13DLl5f, long j, boolean Ads_z, long j2) {
        EffectDef_lpDEzQ097.v1apS(gH189hEdB, qM13DLl5f, Ads_z ? D6AMB.f6rOkeW : D6AMB.l844Z, j, TimelineKeyframeEngine.ezDzCv6, null, 0, 248);
    }

    public static List HFMOOd6dn(String str, List list) {
        str.getClass();
        list.getClass();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) it.next()).f6rOkeW, str)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return iSrlW8ZYG.ADIKda;
        }
        String str2 = ((wrznDVW) list.get(i)).AAWjF6fH;
        List subList = list.subList(i + 1, list.size());
        ArrayList arrayList = new ArrayList();
        for (Object obj : subList) {
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, str2)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static WindowManager.LayoutParams IexGxNR() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        layoutParams.flags = ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jH8C1Y2)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static JSONObject JDp16(Context context, Map map, Map map2, View view, ImageView.ScaleType scaleType) {
        int[] iArr;
        int measuredWidth;
        JSONObject jSONObject;
        ViewGroup.LayoutParams layoutParams;
        JSONObject jSONObject2 = new JSONObject();
        if (map != null && view != null) {
            int i = 2;
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                View view2 = (View) ((WeakReference) entry.getValue()).get();
                if (view2 != null) {
                    int[] iArr3 = new int[i];
                    view2.getLocationOnScreen(iArr3);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    Iterator it2 = it;
                    try {
                        measuredWidth = view2.getMeasuredWidth();
                        iArr = iArr2;
                    } catch (JSONException unused) {
                        iArr = iArr2;
                    }
                    try {
                        Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
                        jSONObject4.put("width", k3Var.f6rOkeW.pCMOplmOO(context, measuredWidth));
                        jSONObject4.put("height", k3Var.f6rOkeW.pCMOplmOO(context, view2.getMeasuredHeight()));
                        jSONObject4.put("x", k3Var.f6rOkeW.pCMOplmOO(context, iArr3[0] - iArr[0]));
                        jSONObject4.put("y", k3Var.f6rOkeW.pCMOplmOO(context, iArr3[1] - iArr[1]));
                        jSONObject4.put("relative_to", "ad_view");
                        jSONObject3.put("frame", jSONObject4);
                        Rect rect = new Rect();
                        if (view2.getLocalVisibleRect(rect)) {
                            jSONObject = BeCsUfuE(context, rect);
                        } else {
                            jSONObject = new JSONObject();
                            jSONObject.put("width", 0);
                            jSONObject.put("height", 0);
                            jSONObject.put("x", k3Var.f6rOkeW.pCMOplmOO(context, iArr3[0] - iArr[0]));
                            jSONObject.put("y", k3Var.f6rOkeW.pCMOplmOO(context, iArr3[1] - iArr[1]));
                            jSONObject.put("relative_to", "ad_view");
                        }
                        jSONObject3.put("visible_bounds", jSONObject);
                        if (((String) entry.getKey()).equals("3010")) {
                            qc qcVar = PoseTrack_tc.ILEyUqd;
                            g5 g5Var = g5.l844Z;
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                                jSONObject3.put("mediaview_graphics_matrix", view2.getMatrix().toShortString());
                            }
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.RfzKPzFB)).booleanValue() && (layoutParams = view2.getLayoutParams()) != null) {
                                jSONObject3.put("view_width_layout_type", jFnKp(layoutParams.width) - 1);
                                jSONObject3.put("view_height_layout_type", jFnKp(layoutParams.height) - 1);
                            }
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.FmY8vzddI)).booleanValue()) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(Integer.valueOf(view2.getId()));
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    arrayList.add(Integer.valueOf(((View) parent).getId()));
                                }
                                jSONObject3.put("view_path", TextUtils.join("/", arrayList));
                            }
                            if (scaleType != null) {
                                jSONObject3.put("mediaview_scale_type", scaleType.ordinal());
                            }
                        }
                        if (view2 instanceof TextView) {
                            TextView textView = (TextView) view2;
                            jSONObject3.put("text_color", textView.getCurrentTextColor());
                            jSONObject3.put("font_size", textView.getTextSize());
                            jSONObject3.put("text", textView.getText());
                        }
                        jSONObject3.put("is_clickable", map2 != null && map2.containsKey(entry.getKey()) && view2.isClickable());
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oqY9M)).booleanValue()) {
                            jSONObject3.put("alpha", view2.getAlpha());
                        }
                        jSONObject2.put((String) entry.getKey(), jSONObject3);
                    } catch (JSONException unused2) {
                        int i2 = s90.whjgU;
                        s90.HFMOOd6dn("Unable to get asset views information");
                        it = it2;
                        iArr2 = iArr;
                        i = 2;
                    }
                    it = it2;
                    iArr2 = iArr;
                    i = 2;
                }
            }
        }
        return jSONObject2;
    }

    public static boolean K9OlLG(double d, double d2, ArrayList arrayList) {
        int size = arrayList.size();
        boolean Ads_z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (VqSO4Lt(d, d2, (double[]) obj)) {
                Ads_z = !Ads_z;
            }
        }
        return Ads_z;
    }

    public static final double LjzdkTaiR(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static final PKZt48 LyrUgTu() {
        PKZt48 pKZt48 = ezDzCv6;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.Timeline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn = x81uH1X.HFMOOd6dn(23.0f, 8.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        HFMOOd6dn.l844Z(-0.18f, TimelineKeyframeEngine.ezDzCv6, -0.35f, -0.02f, -0.51f, -0.07f);
        HFMOOd6dn.ADIKda(-3.56f, 3.55f);
        HFMOOd6dn.ul9uLJUM(16.98f, 13.64f, 17.0f, 13.82f, 17.0f, 14.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        HFMOOd6dn.ETXmI(-2.0f, -0.9f, -2.0f, -2.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.18f, 0.02f, -0.36f, 0.07f, -0.52f);
        HFMOOd6dn.ADIKda(-2.55f, -2.55f);
        HFMOOd6dn.ul9uLJUM(10.36f, 10.98f, 10.18f, 11.0f, 10.0f, 11.0f);
        HFMOOd6dn.ETXmI(-0.36f, -0.02f, -0.52f, -0.07f);
        HFMOOd6dn.ADIKda(-4.55f, 4.56f);
        HFMOOd6dn.ul9uLJUM(4.98f, 15.65f, 5.0f, 15.82f, 5.0f, 16.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        HFMOOd6dn.ETXmI(-2.0f, -0.9f, -2.0f, -2.0f);
        HFMOOd6dn.ETXmI(0.9f, -2.0f, 2.0f, -2.0f);
        HFMOOd6dn.l844Z(0.18f, TimelineKeyframeEngine.ezDzCv6, 0.35f, 0.02f, 0.51f, 0.07f);
        HFMOOd6dn.ADIKda(4.56f, -4.55f);
        HFMOOd6dn.ul9uLJUM(8.02f, 9.36f, 8.0f, 9.18f, 8.0f, 9.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        HFMOOd6dn.ETXmI(2.0f, 0.9f, 2.0f, 2.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.18f, -0.02f, 0.36f, -0.07f, 0.52f);
        HFMOOd6dn.ADIKda(2.55f, 2.55f);
        HFMOOd6dn.ul9uLJUM(14.64f, 12.02f, 14.82f, 12.0f, 15.0f, 12.0f);
        HFMOOd6dn.ETXmI(0.36f, 0.02f, 0.52f, 0.07f);
        HFMOOd6dn.ADIKda(3.55f, -3.56f);
        HFMOOd6dn.ul9uLJUM(19.02f, 8.35f, 19.0f, 8.18f, 19.0f, 8.0f);
        HFMOOd6dn.l844Z(TimelineKeyframeEngine.ezDzCv6, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        HFMOOd6dn.QVd7WzeM(23.0f, 6.9f, 23.0f, 8.0f);
        HFMOOd6dn.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ezDzCv6 = whjgU2;
        return whjgU2;
    }

    public static JSONObject Nz1TwXGk(Context context) {
        JSONObject jSONObject = new JSONObject();
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        try {
            int i = displayMetrics.widthPixels;
            Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
            jSONObject.put("width", k3Var.f6rOkeW.pCMOplmOO(context, i));
            jSONObject.put("height", k3Var.f6rOkeW.pCMOplmOO(context, displayMetrics.heightPixels));
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static boolean O6GpiiET(wrznDVW wrzndvw) {
        return (wrzndvw != null ? wrzndvw.ezDzCv6 : null) == rMiNPd.ADJUSTMENT;
    }

    public static final void QVd7WzeM(GH189hEdB gH189hEdB) {
        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
        GH189hEdB.rGxYDgGQl(gH189hEdB, ThemeColorManager.resolveSliderAccentComposeColor(D6AMB.HFMOOd6dn), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), gH189hEdB.JYycKj(2.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
    }

    public static String UgSSdblux(String str) {
        return v9PYFr2V.AAWjF6fH(str, "\u0000below");
    }

    public static boolean VqSO4Lt(double d, double d2, double[] dArr) {
        dArr.getClass();
        int length = dArr.length / 2;
        int i = length - 1;
        boolean Ads_z = false;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            double d3 = dArr[i3];
            double d4 = dArr[i3 + 1];
            int i4 = i * 2;
            double d5 = dArr[i4];
            double d6 = dArr[i4 + 1];
            if ((d4 > d2) != (d6 > d2)) {
                if (d < (((d5 - d3) * (d2 - d4)) / (d6 - d4)) + d3) {
                    Ads_z = !Ads_z;
                }
            }
            i = i2;
        }
        return Ads_z;
    }

    public static JSONObject YjE2wtb2(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                qc qcVar = PoseTrack_tc.UbQhIB;
                g5 g5Var = g5.l844Z;
                Ads_sc scVar = g5Var.ezDzCv6;
                Ads_sc scVar2 = g5Var.ezDzCv6;
                if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                    if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.kAIBts8Y)).booleanValue()) {
                        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                        jSONObject.put("contained_in_scroll_view", UI_d22.f6rOkeW(view) != 0);
                    }
                    if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.pJTAbfkQ2)).booleanValue()) {
                        UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                        jSONObject.put("scroll_view_type", UI_d22.f6rOkeW(view));
                        return jSONObject;
                    }
                } else {
                    UI_d22 d22Var3 = h32.YjE2wtb2.ezDzCv6;
                    ViewParent parent = view.getParent();
                    while (parent != null && !(parent instanceof AdapterView)) {
                        parent = parent.getParent();
                    }
                    jSONObject.put("contained_in_scroll_view", (parent == null ? -1 : ((AdapterView) parent).getPositionForView(view)) != -1);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public static long[] efpUr(long[]... jArr) {
        long j = 0;
        for (long[] jArr2 : jArr) {
            j += jArr2.length;
        }
        int i = (int) j;
        PoseTrack_ATPsxy9L.ABtCvv(j, "the total number Ads_of elements (%s) in the arrays must fit in an int", j == ((long) i));
        long[] jArr3 = new long[i];
        int i2 = 0;
        for (long[] jArr4 : jArr) {
            int length = jArr4.length;
            System.arraycopy(jArr4, 0, jArr3, i2, length);
            i2 += length;
        }
        return jArr3;
    }

    public static final void ezDzCv6(Object obj, String str, List list, List list2, long j, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        boolean Ads_z;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-844978754);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS2.ADIKda(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS2.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS2.ADIKda(list) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS2.ADIKda(list2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS2.UgSSdblux(j) ? 16384 : 8192;
        }
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z2 = (list.isEmpty() && list2.isEmpty()) ? false : true;
            a9wpCYS2.QsFrG(-275750260, a9wpCYS2.Nz1TwXGk(obj, Boolean.valueOf(z2)));
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            int tbvUv = ((RIs4oPKOG) a9wpCYS2.QVd7WzeM(RyRPy.pCMOplmOO)).tbvUv(4.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.QVd7WzeM, false);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, Ag92vGOx1.f6rOkeW);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            int i3 = i2;
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PKZt48 pKZt48 = (PKZt48) MJlnE7.UgSSdblux.getValue();
            String V05dejO = clntcv2m.V05dejO();
            if (str != null) {
                V05dejO = v9PYFr2V.ETXmI(V05dejO, ": ", str);
            }
            String str2 = V05dejO;
            Object NypfFTf2 = a9wpCYS2.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new WLwdfdEN(bcoboemnl, 23);
                a9wpCYS2.IlzY9q(NypfFTf2);
            }
            Timeline_UIHeku9.ezDzCv6(((i3 >> 3) & 7168) | 384, 0, j, a9wpCYS2, (OeH2scV0n) NypfFTf2, pKZt48, str2, z2);
            boolean z3 = z2;
            if (((Boolean) bcoboemnl.getValue()).booleanValue() && z3) {
                a9wpCYS2.rinpGNjq6(-1941925058);
                boolean l844Z2 = a9wpCYS2.l844Z(tbvUv);
                Object NypfFTf3 = a9wpCYS2.NypfFTf();
                if (l844Z2 || NypfFTf3 == ss1Var) {
                    NypfFTf3 = new W9GTs(tbvUv);
                    a9wpCYS2.IlzY9q(NypfFTf3);
                }
                W9GTs w9GTs = (W9GTs) NypfFTf3;
                Object NypfFTf4 = a9wpCYS2.NypfFTf();
                if (NypfFTf4 == ss1Var) {
                    NypfFTf4 = new WLwdfdEN(bcoboemnl, 24);
                    a9wpCYS2.IlzY9q(NypfFTf4);
                }
                Eq1ja eq1ja = new Eq1ja(14, true);
                PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(-1555336470, new PoseTrack_Ysa9P4zm(str, list, list2, clntcv2m, bcoboemnl, j, 0), a9wpCYS2);
                a9wpCYS2 = a9wpCYS2;
                PoseTrack_M5fnhTK.f6rOkeW(w9GTs, (OeH2scV0n) NypfFTf4, eq1ja, ABtCvv, a9wpCYS2, 3504, 0);
                Ads_z = false;
            } else {
                a9wpCYS2 = a9wpCYS2;
                Ads_z = false;
                a9wpCYS2.rinpGNjq6(-1944573295);
            }
            a9wpCYS2.VqSO4Lt(Ads_z);
            a9wpCYS2.VqSO4Lt(true);
            a9wpCYS2.VqSO4Lt(Ads_z);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new GvrTTi7(obj, str, list, list2, j, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x04f2, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r1.NypfFTf(), java.lang.Integer.valueOf(r7)) == false) goto L204;
     */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(final int i, final dLG4I dlg4i, final yLL1s yll1s, ZD4P9q zD4P9q, dLG4I dlg4i2, int i2, boolean Ads_z, long j, final xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i3, final int i4) {
        int i5;
        int i6;
        ZD4P9q zD4P9q2;
        dLG4I dlg4i3;
        int i7;
        int Ads_i8;
        int UI_i9;
        boolean z2;
        int i10;
        int i11;
        int i12;
        final long j2;
        final ZD4P9q zD4P9q3;
        final boolean z3;
        final int i13;
        final dLG4I dlg4i4;
        d1j8kzvbl v1apS;
        ZD4P9q zD4P9q4;
        dLG4I dlg4i5;
        dLG4I dlg4i6;
        boolean Ads_z4;
        int i14;
        int i15;
        long j3;
        float f;
        BjKJWH bjKJWH;
        int i16;
        aMpQCiiyW ampqciiyw;
        int i17;
        bcOBOeMNL bcoboemnl;
        DhbmbeV dhbmbeV;
        PoseTrack_B4nhmkOZi b4nhmkOZi;
        dJrprtRJ djrprtrj;
        KJ6awnFR5 kJ6awnFR5;
        PoseTrack_B4nhmkOZi b4nhmkOZi2;
        PoseTrack_B4nhmkOZi b4nhmkOZi3;
        FillElement fillElement;
        PoseTrack_B4nhmkOZi b4nhmkOZi4;
        PoseTrack_B4nhmkOZi b4nhmkOZi5;
        Object obj;
        bcOBOeMNL bcoboemnl2;
        bcOBOeMNL bcoboemnl3;
        ZD4P9q zD4P9q5;
        boolean z5;
        dLG4I dlg4i7;
        dLG4I dlg4i8;
        boolean z6;
        bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        boolean z7;
        int i18;
        bcOBOeMNL bcoboemnl6;
        int i19;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        dlg4i.getClass();
        yll1s.getClass();
        a9wpCYS2.tGbU5au(788188300);
        if ((i3 & 6) == 0) {
            i5 = i;
            i6 = (a9wpCYS2.l844Z(i5) ? 4 : 2) | i3;
        } else {
            i5 = i;
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= a9wpCYS2.ADIKda(dlg4i) ? 32 : 16;
        }
        int i20 = i6 | (a9wpCYS2.ADIKda(yll1s) ? 256 : Token.CATCH);
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                zD4P9q2 = zD4P9q;
                if (a9wpCYS2.HFMOOd6dn(zD4P9q2)) {
                    i19 = 2048;
                    i20 |= i19;
                }
            } else {
                zD4P9q2 = zD4P9q;
            }
            i19 = 1024;
            i20 |= i19;
        } else {
            zD4P9q2 = zD4P9q;
        }
        int DataModel_i21 = i4 & 16;
        if (DataModel_i21 != 0) {
            i20 |= 24576;
        } else if ((i3 & 24576) == 0) {
            dlg4i3 = dlg4i2;
            i20 |= a9wpCYS2.ADIKda(dlg4i3) ? 16384 : 8192;
            i7 = i4 & 32;
            if (i7 == 0) {
                i20 |= 196608;
                Ads_i8 = i2;
            } else {
                Ads_i8 = i2;
                if ((i3 & 196608) == 0) {
                    i20 |= a9wpCYS2.l844Z(Ads_i8) ? 131072 : Parser.ARGC_LIMIT;
                }
            }
            UI_i9 = i4 & 64;
            if (UI_i9 == 0) {
                i10 = i20 | 1572864;
                z2 = Ads_z;
            } else {
                z2 = Ads_z;
                i10 = i20 | (a9wpCYS2.pCMOplmOO(z2) ? 1048576 : 524288);
            }
            i11 = i4 & Token.CATCH;
            if (i11 == 0) {
                i10 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                i12 = i11;
                i10 |= a9wpCYS2.UgSSdblux(j) ? 8388608 : 4194304;
                if ((i3 & 100663296) == 0) {
                    i10 |= a9wpCYS2.HFMOOd6dn(xxxbs8) ? 67108864 : 33554432;
                }
                if (a9wpCYS2.EdgpIq(i10 & 1, (i10 & 38347923) != 38347922)) {
                    a9wpCYS2.nRQYckxJL();
                    int i22 = i3 & 1;
                    Object obj2 = FIgRr.f6rOkeW;
                    if (i22 == 0 || a9wpCYS2.YjE2wtb2()) {
                        if ((i4 & 8) != 0) {
                            zD4P9q4 = UI_s6jImW7A.ETXmI(yll1s);
                            i10 &= -7169;
                        } else {
                            zD4P9q4 = zD4P9q2;
                        }
                        if (DataModel_i21 != 0) {
                            Object NypfFTf = a9wpCYS2.NypfFTf();
                            if (NypfFTf == obj2) {
                                NypfFTf = new kyv9TVr(26);
                                a9wpCYS2.IlzY9q(NypfFTf);
                            }
                            dlg4i5 = (dLG4I) NypfFTf;
                        } else {
                            dlg4i5 = dlg4i3;
                        }
                        if (i7 != 0) {
                            Ads_i8 = 0;
                        }
                        if (UI_i9 != 0) {
                            z2 = false;
                        }
                        long j4 = i12 != 0 ? XcKdE5p6S.K9OlLG : j;
                        dlg4i6 = dlg4i5;
                        Ads_z4 = z2;
                        i14 = Ads_i8;
                        i15 = i10;
                        j3 = j4;
                    } else {
                        a9wpCYS2.VIhQS3();
                        if ((i4 & 8) != 0) {
                            i10 &= -7169;
                        }
                        zD4P9q4 = zD4P9q2;
                        Ads_z4 = z2;
                        i14 = Ads_i8;
                        dlg4i6 = dlg4i3;
                        i15 = i10;
                        j3 = j;
                    }
                    a9wpCYS2.qLct9R1Ik();
                    RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS2.QVd7WzeM(RyRPy.pCMOplmOO);
                    U9XepNgT u9XepNgT = (U9XepNgT) a9wpCYS2.QVd7WzeM(RyRPy.K9OlLG);
                    int i23 = (i15 & 7168) ^ 3072;
                    boolean HFMOOd6dn = ((i23 > 2048 && a9wpCYS2.HFMOOd6dn(zD4P9q4)) || (i15 & 3072) == 2048) | a9wpCYS2.HFMOOd6dn(rIs4oPKOG);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn || NypfFTf2 == obj2) {
                        NypfFTf2 = Float.valueOf(rIs4oPKOG.JYycKj(zD4P9q4.f6rOkeW));
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    }
                    final float floatValue = ((Number) NypfFTf2).floatValue();
                    boolean HFMOOd6dn2 = a9wpCYS2.HFMOOd6dn(rIs4oPKOG);
                    Object NypfFTf3 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn2 || NypfFTf3 == obj2) {
                        NypfFTf3 = Float.valueOf(rIs4oPKOG.JYycKj(44.0f));
                        a9wpCYS2.IlzY9q(NypfFTf3);
                    }
                    final float floatValue2 = ((Number) NypfFTf3).floatValue();
                    Object NypfFTf4 = a9wpCYS2.NypfFTf();
                    if (NypfFTf4 == obj2) {
                        NypfFTf4 = new B4gjIPEOo();
                        a9wpCYS2.IlzY9q(NypfFTf4);
                    }
                    final B4gjIPEOo b4gjIPEOo = (B4gjIPEOo) NypfFTf4;
                    final bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(Integer.valueOf(i5), a9wpCYS2);
                    final ZD4P9q zD4P9q6 = zD4P9q4;
                    final bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(yll1s, a9wpCYS2);
                    final bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS2);
                    boolean HFMOOd6dn3 = a9wpCYS2.HFMOOd6dn(nxY6Wnl) | a9wpCYS2.HFMOOd6dn(nxY6Wnl2) | a9wpCYS2.ADIKda(b4gjIPEOo) | a9wpCYS2.ul9uLJUM(floatValue2) | a9wpCYS2.ul9uLJUM(floatValue) | a9wpCYS2.HFMOOd6dn(nxY6Wnl3);
                    Object NypfFTf5 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn3 || NypfFTf5 == obj2) {
                        NypfFTf5 = new dLG4I() { // from class: bhv8Mc1A
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj3) {
                                float floatValue3 = ((Float) obj3).floatValue();
                                bcOBOeMNL bcoboemnl7 = nxY6Wnl;
                                int intValue = ((Number) bcoboemnl7.getValue()).intValue();
                                bcOBOeMNL bcoboemnl8 = nxY6Wnl2;
                                boolean z8 = intValue <= ((yLL1s) bcoboemnl8.getValue()).ADIKda;
                                int intValue2 = ((Number) bcoboemnl7.getValue()).intValue();
                                int i24 = ((yLL1s) bcoboemnl8.getValue()).AAWjF6fH;
                                B4gjIPEOo b4gjIPEOo2 = B4gjIPEOo.this;
                                float f2 = TimelineKeyframeEngine.ezDzCv6;
                                if ((intValue2 < i24 || floatValue3 >= TimelineKeyframeEngine.ezDzCv6) && (!z8 || floatValue3 <= TimelineKeyframeEngine.ezDzCv6)) {
                                    long nanoTime = System.nanoTime();
                                    long j5 = b4gjIPEOo2.whjgU;
                                    DataModel_j7erPF j7erpf = b4gjIPEOo2.f6rOkeW;
                                    float f3 = (nanoTime - j5) / 1.0E9f;
                                    b4gjIPEOo2.whjgU = nanoTime;
                                    if (1.0E-4f <= f3 && f3 <= 0.1f) {
                                        f2 = (Math.abs(floatValue3) / floatValue2) / f3;
                                    }
                                    float f4 = b4gjIPEOo2.ezDzCv6;
                                    float whjgU2 = v9PYFr2V.whjgU(f2, f4, 0.25f, f4);
                                    b4gjIPEOo2.ezDzCv6 = whjgU2;
                                    j7erpf.ADIKda((EffectDef_p54LN8d.j8bBm6Bc(v9PYFr2V.whjgU(whjgU2, 6.0f, 0.375f, 1.0f), 1.0f, 4.0f) * floatValue3) + j7erpf.HFMOOd6dn());
                                    float HFMOOd6dn4 = j7erpf.HFMOOd6dn();
                                    float f5 = floatValue;
                                    int i25 = (int) (HFMOOd6dn4 / f5);
                                    if (i25 != 0) {
                                        int intValue3 = ((Number) bcoboemnl7.getValue()).intValue();
                                        ((yLL1s) bcoboemnl8.getValue()).getClass();
                                        int BeCsUfuE = (int) EffectDef_p54LN8d.BeCsUfuE(intValue3 + (-i25), r4.ADIKda, r4.AAWjF6fH);
                                        if (BeCsUfuE != ((Number) bcoboemnl7.getValue()).intValue()) {
                                            ((dLG4I) nxY6Wnl3.getValue()).invoke(Integer.valueOf(BeCsUfuE));
                                        }
                                        j7erpf.ADIKda(j7erpf.HFMOOd6dn() - (i25 * f5));
                                    }
                                } else {
                                    b4gjIPEOo2.f6rOkeW.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                                    floatValue3 = 0.0f;
                                }
                                return Float.valueOf(floatValue3);
                            }
                        };
                        a9wpCYS2.IlzY9q(NypfFTf5);
                    }
                    BjKJWH K9OlLG = EffectDef_bapWYK.K9OlLG((dLG4I) NypfFTf5, a9wpCYS2);
                    Boolean valueOf = Boolean.valueOf(K9OlLG.f6rOkeW());
                    boolean ADIKda = a9wpCYS2.ADIKda(K9OlLG) | a9wpCYS2.ADIKda(b4gjIPEOo);
                    Object NypfFTf6 = a9wpCYS2.NypfFTf();
                    Skjdi skjdi = null;
                    if (ADIKda || NypfFTf6 == obj2) {
                        f = floatValue;
                        NypfFTf6 = new IrrSe(K9OlLG, b4gjIPEOo, skjdi, 0);
                        a9wpCYS2.IlzY9q(NypfFTf6);
                    } else {
                        f = floatValue;
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf6, valueOf);
                    boolean f6rOkeW2 = K9OlLG.f6rOkeW();
                    Boolean valueOf2 = Boolean.valueOf(f6rOkeW2);
                    boolean pCMOplmOO = a9wpCYS2.pCMOplmOO(f6rOkeW2) | a9wpCYS2.ADIKda(b4gjIPEOo);
                    Object NypfFTf7 = a9wpCYS2.NypfFTf();
                    if (pCMOplmOO || NypfFTf7 == obj2) {
                        NypfFTf7 = new LAVK9Om2(f6rOkeW2, b4gjIPEOo, (Skjdi) null);
                        a9wpCYS2.IlzY9q(NypfFTf7);
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf7, valueOf2);
                    boolean ADIKda2 = a9wpCYS2.ADIKda(b4gjIPEOo);
                    Object NypfFTf8 = a9wpCYS2.NypfFTf();
                    if (ADIKda2 || NypfFTf8 == obj2) {
                        NypfFTf8 = new PoseTrack_XWtVkYo(19, b4gjIPEOo);
                        a9wpCYS2.IlzY9q(NypfFTf8);
                    }
                    EffectDef_wMIEmhTEE.pCMOplmOO(b4gjIPEOo, (dLG4I) NypfFTf8, a9wpCYS2);
                    int i24 = i15 & 14;
                    bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(Integer.valueOf(i), a9wpCYS2);
                    bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(yll1s, a9wpCYS2);
                    bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS2);
                    bcOBOeMNL nxY6Wnl7 = EffectDef_lpDEzQ097.nxY6Wnl(Integer.valueOf(i14), a9wpCYS2);
                    bcOBOeMNL nxY6Wnl8 = EffectDef_lpDEzQ097.nxY6Wnl(Boolean.valueOf(Ads_z4), a9wpCYS2);
                    Object NypfFTf9 = a9wpCYS2.NypfFTf();
                    if (NypfFTf9 == obj2) {
                        NypfFTf9 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                        a9wpCYS2.IlzY9q(NypfFTf9);
                    }
                    bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) NypfFTf9;
                    Object NypfFTf10 = a9wpCYS2.NypfFTf();
                    if (NypfFTf10 == obj2) {
                        bjKJWH = K9OlLG;
                        i16 = i24;
                        NypfFTf10 = EffectDef_lpDEzQ097.Nz1TwXGk(new TYxuuP(6, 0L, ""));
                        a9wpCYS2.IlzY9q(NypfFTf10);
                    } else {
                        bjKJWH = K9OlLG;
                        i16 = i24;
                    }
                    bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) NypfFTf10;
                    Object NypfFTf11 = a9wpCYS2.NypfFTf();
                    if (NypfFTf11 == obj2) {
                        NypfFTf11 = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
                        a9wpCYS2.IlzY9q(NypfFTf11);
                    }
                    bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) NypfFTf11;
                    Object NypfFTf12 = a9wpCYS2.NypfFTf();
                    if (NypfFTf12 == obj2) {
                        NypfFTf12 = new DhbmbeV();
                        a9wpCYS2.IlzY9q(NypfFTf12);
                    }
                    DhbmbeV dhbmbeV2 = (DhbmbeV) NypfFTf12;
                    VflyhM kYyJL6z = PoseTrack_HQZUzW.kYyJL6z(a9wpCYS2);
                    boolean HFMOOd6dn4 = a9wpCYS2.HFMOOd6dn(kYyJL6z);
                    Object NypfFTf13 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn4 || NypfFTf13 == obj2) {
                        NypfFTf13 = new aMpQCiiyW(kYyJL6z);
                        a9wpCYS2.IlzY9q(NypfFTf13);
                    }
                    aMpQCiiyW ampqciiyw2 = (aMpQCiiyW) NypfFTf13;
                    int i25 = 29360128 & i15;
                    boolean z8 = i25 == 8388608;
                    Object NypfFTf14 = a9wpCYS2.NypfFTf();
                    if (z8 || NypfFTf14 == obj2) {
                        ampqciiyw = ampqciiyw2;
                        i17 = i23;
                        bcoboemnl = nxY6Wnl6;
                        DataModel_yluye[] yluyeVarArr = (DataModel_yluye[]) Arrays.copyOf(new DataModel_yluye[]{new DataModel_yluye(Float.valueOf(TimelineKeyframeEngine.ezDzCv6), new FLGa5(j3)), new DataModel_yluye(Float.valueOf(0.1f), new FLGa5(FLGa5.ezDzCv6(j3, TimelineKeyframeEngine.ezDzCv6))), new DataModel_yluye(Float.valueOf(0.9f), new FLGa5(FLGa5.ezDzCv6(j3, TimelineKeyframeEngine.ezDzCv6))), new DataModel_yluye(Float.valueOf(1.0f), new FLGa5(j3))}, 4);
                        long floatToRawIntBits = (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L);
                        long floatToRawIntBits2 = (Float.floatToRawIntBits(Float.POSITIVE_INFINITY) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L);
                        int length = yluyeVarArr.length;
                        ArrayList arrayList = new ArrayList(length);
                        int i26 = 0;
                        while (i26 < length) {
                            arrayList.add(new FLGa5(((FLGa5) yluyeVarArr[i26].AAWjF6fH).f6rOkeW));
                            i26++;
                            length = length;
                        }
                        ArrayList arrayList2 = new ArrayList(yluyeVarArr.length);
                        for (DataModel_yluye yluyeVar : yluyeVarArr) {
                            arrayList2.add(Float.valueOf(((Number) yluyeVar.ADIKda).floatValue()));
                        }
                        NypfFTf14 = new JBZ1R(floatToRawIntBits, floatToRawIntBits2, arrayList2, arrayList);
                        a9wpCYS2.IlzY9q(NypfFTf14);
                    } else {
                        ampqciiyw = ampqciiyw2;
                        i17 = i23;
                        bcoboemnl = nxY6Wnl6;
                    }
                    final GzURhGOF gzURhGOF = (GzURhGOF) NypfFTf14;
                    Boolean bool = (Boolean) bcoboemnl7.getValue();
                    bool.getClass();
                    boolean HFMOOd6dn5 = a9wpCYS2.HFMOOd6dn(u9XepNgT);
                    Object NypfFTf15 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn5 || NypfFTf15 == obj2) {
                        NypfFTf15 = new J4LLUf8f(dhbmbeV2, u9XepNgT, bcoboemnl7, null, 1);
                        dhbmbeV = dhbmbeV2;
                        a9wpCYS2.IlzY9q(NypfFTf15);
                    } else {
                        dhbmbeV = dhbmbeV2;
                    }
                    EffectDef_wMIEmhTEE.HyZdy(a9wpCYS2, (HZG6iE9) NypfFTf15, bool);
                    xxxBs8 kYyJL6z2 = EffectDef_dw.kYyJL6z(K1RHrz.ezDzCv6(xxxbs8, 1.0f), kw71SC.whjgU(6.0f));
                    boolean booleanValue = ((Boolean) bcoboemnl7.getValue()).booleanValue();
                    Ag92vGOx1 ag92vGOx1 = Ag92vGOx1.f6rOkeW;
                    xxxBs8 l844Z2 = kYyJL6z2.l844Z(!booleanValue ? MediaCodec_X5PRUel.whjgU(bjKJWH, m2OfPOg7.AAWjF6fH, false, false, null, 60) : ag92vGOx1);
                    dJrprtRJ djrprtrj2 = DepthMeshTextureRenderer.wZgCypW;
                    BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(djrprtrj2, false);
                    int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                    SLvc5Mh yzolvGg = a9wpCYS2.yzolvGg();
                    xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, l844Z2);
                    msyZfDThs.whjgU.getClass();
                    final long j5 = j3;
                    KJ6awnFR5 kJ6awnFR52 = aeKBw8qF.whjgU;
                    a9wpCYS2.WfEYtijf();
                    if (a9wpCYS2.w1oFEcp8) {
                        a9wpCYS2.ETXmI(kJ6awnFR52);
                    } else {
                        a9wpCYS2.tbvUv();
                    }
                    PoseTrack_B4nhmkOZi b4nhmkOZi6 = aeKBw8qF.UgSSdblux;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi6, ul9uLJUM2);
                    PoseTrack_B4nhmkOZi b4nhmkOZi7 = aeKBw8qF.l844Z;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi7, yzolvGg);
                    PoseTrack_B4nhmkOZi b4nhmkOZi8 = aeKBw8qF.HFMOOd6dn;
                    if (a9wpCYS2.w1oFEcp8) {
                        b4nhmkOZi = b4nhmkOZi6;
                    } else {
                        b4nhmkOZi = b4nhmkOZi6;
                    }
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi8);
                    PoseTrack_B4nhmkOZi b4nhmkOZi9 = aeKBw8qF.ul9uLJUM;
                    UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi9, hnbcH);
                    if (((Boolean) bcoboemnl7.getValue()).booleanValue()) {
                        a9wpCYS2.rinpGNjq6(-1097771532);
                        TYxuuP tYxuuP = (TYxuuP) bcoboemnl8.getValue();
                        xxxBs8 f6rOkeW3 = androidx.compose.ui.focus.MediaCodec_X5PRUel.f6rOkeW(androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(K1RHrz.UgSSdblux(ag92vGOx1, 1.0f), 8.0f, TimelineKeyframeEngine.ezDzCv6, 2), dhbmbeV);
                        int i27 = i15 & 3670016;
                        int i28 = i15 & 458752;
                        bcOBOeMNL bcoboemnl10 = bcoboemnl;
                        boolean HFMOOd6dn6 = (i27 == 1048576) | (i28 == 131072) | a9wpCYS2.HFMOOd6dn(bcoboemnl10) | a9wpCYS2.HFMOOd6dn(nxY6Wnl5) | a9wpCYS2.HFMOOd6dn(u9XepNgT);
                        Object NypfFTf16 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn6 || NypfFTf16 == obj2) {
                            boolean z9 = Ads_z4;
                            int i29 = i14;
                            NypfFTf16 = new T8EMvrhg(bcoboemnl9, bcoboemnl7, z9, i29, u9XepNgT, bcoboemnl8, bcoboemnl10, nxY6Wnl5);
                            bcoboemnl4 = nxY6Wnl5;
                            bcoboemnl5 = bcoboemnl9;
                            bcoboemnl7 = bcoboemnl7;
                            Ads_z4 = z9;
                            i14 = i29;
                            a9wpCYS2.IlzY9q(NypfFTf16);
                        } else {
                            bcoboemnl4 = nxY6Wnl5;
                            bcoboemnl5 = bcoboemnl9;
                        }
                        xxxBs8 whjgU2 = androidx.compose.ui.focus.MediaCodec_X5PRUel.whjgU(f6rOkeW3, (dLG4I) NypfFTf16);
                        DataModel_V5wTnZ v5wTnZ = XcKdE5p6S.f6rOkeW;
                        k9aSAXlAz k9asaxlaz = new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(11), ZSYDwg6.K9OlLG, null, null, null, 0L, 3, 0L, null, 16744440);
                        T6lqm57d t6lqm57d = new T6lqm57d(XcKdE5p6S.LjzdkTaiR);
                        Mh1YfN8t mh1YfN8t = new Mh1YfN8t(Ads_z4 ? 2 : i14 > 0 ? 9 : 3, 7, Token.IMPORT);
                        boolean HFMOOd6dn7 = (i27 == 1048576) | (i28 == 131072) | a9wpCYS2.HFMOOd6dn(bcoboemnl10) | a9wpCYS2.HFMOOd6dn(bcoboemnl4) | a9wpCYS2.HFMOOd6dn(u9XepNgT);
                        Object NypfFTf17 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn7 || NypfFTf17 == obj2) {
                            NypfFTf17 = new T8EMvrhg(Ads_z4, i14, u9XepNgT, bcoboemnl8, bcoboemnl10, bcoboemnl4, bcoboemnl7, bcoboemnl5);
                            z7 = Ads_z4;
                            i18 = i14;
                            bcoboemnl6 = bcoboemnl8;
                            a9wpCYS2.IlzY9q(NypfFTf17);
                        } else {
                            z7 = Ads_z4;
                            i18 = i14;
                            bcoboemnl6 = bcoboemnl8;
                        }
                        XpHwyHLfo xpHwyHLfo = new XpHwyHLfo((dLG4I) NypfFTf17, null, 62);
                        boolean z10 = (i27 == 1048576) | (i28 == 131072);
                        Object NypfFTf18 = a9wpCYS2.NypfFTf();
                        if (z10 || NypfFTf18 == obj2) {
                            NypfFTf18 = new GHTlo4(i18, bcoboemnl6, z7);
                            a9wpCYS2.IlzY9q(NypfFTf18);
                        }
                        z6 = true;
                        i14 = i18;
                        ZQ9rhrD.f6rOkeW(tYxuuP, (dLG4I) NypfFTf18, whjgU2, false, k9asaxlaz, mh1YfN8t, xpHwyHLfo, true, 0, 0, null, null, null, t6lqm57d, null, a9wpCYS2, 100663296, 24576, 48664);
                        a9wpCYS2.VqSO4Lt(false);
                        a9wpCYS2 = a9wpCYS2;
                        dlg4i8 = dlg4i6;
                        z5 = z7;
                        zD4P9q5 = zD4P9q6;
                    } else {
                        a9wpCYS2.rinpGNjq6(-1096098152);
                        FillElement fillElement2 = K1RHrz.ezDzCv6;
                        final float f2 = f;
                        boolean ADIKda3 = (i16 == 4) | a9wpCYS2.ADIKda(b4gjIPEOo) | ((i17 > 2048 && a9wpCYS2.HFMOOd6dn(zD4P9q6)) || (i15 & 3072) == 2048) | a9wpCYS2.ul9uLJUM(f2) | a9wpCYS2.ADIKda(yll1s) | a9wpCYS2.ADIKda(ampqciiyw) | (i25 == 8388608) | ((i15 & 3670016) == 1048576) | ((i15 & 458752) == 131072) | ((57344 & i15) == 16384) | a9wpCYS2.HFMOOd6dn(gzURhGOF);
                        Object NypfFTf19 = a9wpCYS2.NypfFTf();
                        if (ADIKda3 || NypfFTf19 == obj2) {
                            djrprtrj = djrprtrj2;
                            kJ6awnFR5 = kJ6awnFR52;
                            b4nhmkOZi2 = b4nhmkOZi;
                            b4nhmkOZi3 = b4nhmkOZi7;
                            a9wpCYS2 = a9wpCYS2;
                            fillElement = fillElement2;
                            b4nhmkOZi4 = b4nhmkOZi9;
                            b4nhmkOZi5 = b4nhmkOZi8;
                            obj = obj2;
                            bcoboemnl2 = bcoboemnl8;
                            final dLG4I dlg4i9 = dlg4i6;
                            final boolean z11 = Ads_z4;
                            final int i30 = i14;
                            bcoboemnl3 = nxY6Wnl7;
                            final aMpQCiiyW ampqciiyw3 = ampqciiyw;
                            NypfFTf19 = new dLG4I() { // from class: Adp9bgs0W
                                /* JADX WARN: Removed duplicated region for block: B:121:0x04a6 A[LOOP:3: B:102:0x03fa->B:121:0x04a6, LOOP_END] */
                                /* JADX WARN: Removed duplicated region for block: B:122:0x04ce A[EDGE_INSN: B:122:0x04ce->B:123:0x04ce BREAK  A[LOOP:3: B:102:0x03fa->B:121:0x04a6], SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:158:0x0622 A[LOOP:4: B:143:0x05b7->B:158:0x0622, LOOP_END] */
                                /* JADX WARN: Removed duplicated region for block: B:159:0x062f A[EDGE_INSN: B:159:0x062f->B:69:0x062f BREAK  A[LOOP:4: B:143:0x05b7->B:158:0x0622], SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:36:0x01fc A[LOOP:0: B:18:0x012d->B:36:0x01fc, LOOP_END] */
                                /* JADX WARN: Removed duplicated region for block: B:37:0x021a A[EDGE_INSN: B:37:0x021a->B:38:0x021a BREAK  A[LOOP:0: B:18:0x012d->B:36:0x01fc], SYNTHETIC] */
                                @Override // defpackage.dLG4I
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object invoke(Object obj3) {
                                    yLL1s yll1s2;
                                    boolean z12;
                                    float f3;
                                    int i31;
                                    yLL1s yll1s3;
                                    int i32;
                                    float f4;
                                    boolean z13;
                                    float f5;
                                    aMpQCiiyW ampqciiyw4;
                                    dLG4I dlg4i10;
                                    int i33;
                                    float f6;
                                    float UI_f7;
                                    dLG4I dlg4i11;
                                    long j6;
                                    aMpQCiiyW ampqciiyw5;
                                    int i34;
                                    int i35;
                                    long j7;
                                    float f8;
                                    float Ads_f9;
                                    float f10;
                                    yLL1s yll1s4;
                                    int i36;
                                    int i37;
                                    aMpQCiiyW ampqciiyw6;
                                    float f11;
                                    float f12;
                                    int i38;
                                    float f13;
                                    float f14;
                                    int[] iArr;
                                    float f15;
                                    int i39;
                                    GH189hEdB gH189hEdB = (GH189hEdB) obj3;
                                    gH189hEdB.getClass();
                                    float HFMOOd6dn8 = B4gjIPEOo.this.f6rOkeW.HFMOOd6dn();
                                    ZD4P9q zD4P9q7 = zD4P9q6;
                                    boolean z14 = zD4P9q7.ul9uLJUM;
                                    int i40 = zD4P9q7.whjgU;
                                    int i41 = zD4P9q7.ezDzCv6;
                                    int i42 = i;
                                    float f16 = f2;
                                    yLL1s yll1s5 = yll1s;
                                    aMpQCiiyW ampqciiyw7 = ampqciiyw3;
                                    long j8 = j5;
                                    if (z14) {
                                        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
                                        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                        float f17 = intBitsToFloat / 2.0f;
                                        float JYycKj = gH189hEdB.JYycKj(1.0f);
                                        float JYycKj2 = gH189hEdB.JYycKj(8.0f);
                                        float f18 = ((JYycKj2 * JYycKj2) + (f17 * f17)) / (JYycKj2 * 2.0f);
                                        float f19 = (intBitsToFloat2 - JYycKj) + f18;
                                        float JYycKj3 = gH189hEdB.JYycKj(8.0f);
                                        float JYycKj4 = gH189hEdB.JYycKj(6.0f);
                                        float JYycKj5 = gH189hEdB.JYycKj(3.0f);
                                        float JYycKj6 = gH189hEdB.JYycKj(1.0f);
                                        float asin = (float) Math.asin((gH189hEdB.JYycKj(12.0f) + f17) / f18 <= 1.0f ? r3 : 1.0f);
                                        float degrees = (float) Math.toDegrees(asin);
                                        float f20 = f18 * 2.0f;
                                        long j9 = j8;
                                        aMpQCiiyW ampqciiyw8 = ampqciiyw7;
                                        float f21 = f18;
                                        GH189hEdB gH189hEdB2 = gH189hEdB;
                                        gH189hEdB2.QVd7WzeM(D6AMB.UgSSdblux, (-90.0f) - degrees, degrees * 2.0f, (Float.floatToRawIntBits(f17 - f18) << 32) | (Float.floatToRawIntBits(f19 - f18) & 4294967295L), (Float.floatToRawIntBits(f20) << 32) | (Float.floatToRawIntBits(f20) & 4294967295L), new rt0wCs(JYycKj, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30));
                                        yll1s5.getClass();
                                        int i43 = yll1s5.AAWjF6fH;
                                        int i44 = yll1s5.ADIKda;
                                        long j10 = i42;
                                        long j11 = ((int) (f17 / f16)) + i41;
                                        long j12 = j10 - j11;
                                        long j13 = i44;
                                        if (j12 < j13) {
                                            j12 = j13;
                                        }
                                        long j14 = j11 + j10;
                                        long j15 = i43;
                                        if (j14 > j15) {
                                            j14 = j15;
                                        }
                                        yLL1s yll1s6 = j12 > j14 ? yLL1s.ETXmI : new yLL1s((int) j12, (int) j14, 1);
                                        int i45 = yll1s6.ADIKda;
                                        int i46 = yll1s6.AAWjF6fH;
                                        if (i45 <= i46) {
                                            while (true) {
                                                if (i45 > i43 || i44 > i45) {
                                                    i35 = i44;
                                                    j7 = j10;
                                                } else {
                                                    float f22 = f21;
                                                    float efpUr = x81uH1X.efpUr(i45 - j10, f16, HFMOOd6dn8, f22);
                                                    if (Math.abs(efpUr) <= asin) {
                                                        double d = efpUr;
                                                        int i47 = i43;
                                                        int i48 = i44;
                                                        float sin = (float) Math.sin(d);
                                                        float cos = (float) Math.cos(d);
                                                        boolean z15 = i45 % i41 == 0;
                                                        boolean z16 = !z15 && i45 % i40 == 0;
                                                        GH189hEdB gH189hEdB3 = gH189hEdB2;
                                                        float f23 = (z15 ? JYycKj3 : z16 ? JYycKj4 : JYycKj5) + f22;
                                                        Ads_f9 = HFMOOd6dn8;
                                                        i39 = i45;
                                                        f21 = f22;
                                                        float f24 = JYycKj;
                                                        i35 = i48;
                                                        f8 = f16;
                                                        j7 = j10;
                                                        yll1s4 = yll1s6;
                                                        i36 = i47;
                                                        gH189hEdB2 = gH189hEdB3;
                                                        GH189hEdB.rGxYDgGQl(gH189hEdB2, i45 % 360 == 0 ? D6AMB.f6rOkeW : z15 ? D6AMB.whjgU : z16 ? D6AMB.ezDzCv6 : D6AMB.ul9uLJUM, (Float.floatToRawIntBits((f22 * sin) + f17) << 32) | (Float.floatToRawIntBits(f19 - (f22 * cos)) & 4294967295L), (Float.floatToRawIntBits((sin * f23) + f17) << 32) | (Float.floatToRawIntBits(f19 - (f23 * cos)) & 4294967295L), f24, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                        f10 = f24;
                                                        if (i39 != i46) {
                                                            break;
                                                        }
                                                        i45 = i39 + 1;
                                                        i44 = i35;
                                                        i43 = i36;
                                                        yll1s6 = yll1s4;
                                                        j10 = j7;
                                                        HFMOOd6dn8 = Ads_f9;
                                                        JYycKj = f10;
                                                        f16 = f8;
                                                    } else {
                                                        i35 = i44;
                                                        j7 = j10;
                                                        f21 = f22;
                                                    }
                                                }
                                                f8 = f16;
                                                Ads_f9 = HFMOOd6dn8;
                                                f10 = JYycKj;
                                                i39 = i45;
                                                yll1s4 = yll1s6;
                                                i36 = i43;
                                                if (i39 != i46) {
                                                }
                                            }
                                        } else {
                                            i35 = i44;
                                            j7 = j10;
                                            f8 = f16;
                                            Ads_f9 = HFMOOd6dn8;
                                            f10 = JYycKj;
                                            yll1s4 = yll1s6;
                                            i36 = i43;
                                        }
                                        int[] iArr2 = {i35, i36};
                                        int i49 = 0;
                                        while (i49 < 2) {
                                            float f25 = Ads_f9;
                                            float f26 = f21;
                                            float f27 = f8;
                                            float efpUr2 = x81uH1X.efpUr(iArr2[i49] - j7, f27, f25, f26);
                                            if (Math.abs(efpUr2) <= asin) {
                                                double d2 = efpUr2;
                                                float sin2 = (float) Math.sin(d2);
                                                float cos2 = (float) Math.cos(d2);
                                                int i50 = i49;
                                                float f28 = 2.0f * f10;
                                                float f29 = f26 - f28;
                                                GH189hEdB gH189hEdB4 = gH189hEdB2;
                                                long floatToRawIntBits3 = (Float.floatToRawIntBits((f29 * sin2) + f17) << 32) | (Float.floatToRawIntBits(f19 - (f29 * cos2)) & 4294967295L);
                                                float f30 = (4.0f * f10) + f26 + JYycKj3;
                                                i38 = i50;
                                                f13 = f26;
                                                f14 = f27;
                                                iArr = iArr2;
                                                f15 = f25;
                                                gH189hEdB2 = gH189hEdB4;
                                                GH189hEdB.rGxYDgGQl(gH189hEdB2, D6AMB.pCMOplmOO, floatToRawIntBits3, (Float.floatToRawIntBits(f19 - (f30 * cos2)) & 4294967295L) | (Float.floatToRawIntBits((f30 * sin2) + f17) << 32), f28, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                            } else {
                                                i38 = i49;
                                                f13 = f26;
                                                f14 = f27;
                                                iArr = iArr2;
                                                f15 = f25;
                                            }
                                            i49 = i38 + 1;
                                            Ads_f9 = f15;
                                            iArr2 = iArr;
                                            f21 = f13;
                                            f8 = f14;
                                        }
                                        float f31 = Ads_f9;
                                        float f32 = f21;
                                        float f33 = f8;
                                        EffectDef_sZJ9jWcP.QVd7WzeM(gH189hEdB2);
                                        int DataModel_i51 = yll1s4.ADIKda;
                                        if (DataModel_i51 <= i46) {
                                            int UI_i52 = DataModel_i51;
                                            while (true) {
                                                if (UI_i52 > i36 || i35 > UI_i52 || UI_i52 % i41 != 0) {
                                                    i37 = i35;
                                                    ampqciiyw6 = ampqciiyw8;
                                                    f11 = f32;
                                                    f12 = f33;
                                                } else {
                                                    f11 = f32;
                                                    f12 = f33;
                                                    float efpUr3 = x81uH1X.efpUr(UI_i52 - j7, f12, f31, f11);
                                                    if (Math.abs(efpUr3) <= asin) {
                                                        int i53 = UI_i52 % 360;
                                                        ampqciiyw6 = ampqciiyw8;
                                                        QM13DLl5f f6rOkeW4 = ampqciiyw6.f6rOkeW((((((i53 ^ 360) & ((-i53) | i53)) >> 31) & 360) + i53) + "°");
                                                        long j16 = f6rOkeW4.ezDzCv6;
                                                        float f34 = f11 + JYycKj3 + JYycKj6;
                                                        i37 = i35;
                                                        double d3 = efpUr3;
                                                        long j17 = j9;
                                                        gH189hEdB2 = gH189hEdB2;
                                                        EffectDef_sZJ9jWcP.ETXmI(gH189hEdB2, f6rOkeW4, (Float.floatToRawIntBits((f19 - (f34 * ((float) Math.cos(d3)))) - ((int) (j16 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(((((float) Math.sin(d3)) * f34) + f17) - (((int) (j16 >> 32)) / 2.0f)) << 32), i53 == 0, j17);
                                                        j9 = j17;
                                                    } else {
                                                        i37 = i35;
                                                        ampqciiyw6 = ampqciiyw8;
                                                    }
                                                }
                                                if (UI_i52 == i46) {
                                                    break;
                                                }
                                                UI_i52++;
                                                f32 = f11;
                                                ampqciiyw8 = ampqciiyw6;
                                                i35 = i37;
                                                f33 = f12;
                                            }
                                        }
                                    } else {
                                        long j18 = j8;
                                        aMpQCiiyW ampqciiyw9 = ampqciiyw7;
                                        dLG4I sUeOQ7x = z11 ? new GLRender_SUeOQ7x(i30, 19) : dlg4i9;
                                        float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
                                        float intBitsToFloat4 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
                                        float f35 = intBitsToFloat3 / 2.0f;
                                        float JYycKj7 = gH189hEdB.JYycKj(1.0f);
                                        float JYycKj8 = gH189hEdB.JYycKj(8.0f);
                                        float JYycKj9 = gH189hEdB.JYycKj(6.0f);
                                        float JYycKj10 = gH189hEdB.JYycKj(3.0f);
                                        float JYycKj11 = ((intBitsToFloat4 - JYycKj7) - JYycKj8) - gH189hEdB.JYycKj(1.0f);
                                        yll1s5.getClass();
                                        int i54 = yll1s5.AAWjF6fH;
                                        long j19 = i42;
                                        long j20 = ((int) (f35 / f16)) + i41;
                                        long DataModel_j21 = j19 - j20;
                                        int i55 = yll1s5.ADIKda;
                                        long j22 = i55;
                                        long j23 = DataModel_j21 < j22 ? j22 : DataModel_j21;
                                        long j24 = j19 + j20;
                                        long j25 = i54;
                                        if (j24 <= j25) {
                                            j25 = j24;
                                        }
                                        if (j23 > j25) {
                                            yll1s2 = yLL1s.ETXmI;
                                            z12 = true;
                                        } else {
                                            int i56 = (int) j25;
                                            z12 = true;
                                            yll1s2 = new yLL1s((int) j23, i56, 1);
                                        }
                                        int i57 = yll1s2.ADIKda;
                                        int i58 = yll1s2.AAWjF6fH;
                                        if (i57 <= i58) {
                                            while (true) {
                                                if (i57 <= i54 && i55 <= i57) {
                                                    float kYyJL6z3 = x81uH1X.kYyJL6z(i57 - j19, f16, f35, HFMOOd6dn8);
                                                    if (kYyJL6z3 >= (-JYycKj7) && kYyJL6z3 <= intBitsToFloat3 + JYycKj7) {
                                                        boolean z17 = i57 % i41 == 0 ? z12 : false;
                                                        boolean z18 = (z17 || i57 % i40 != 0) ? false : z12;
                                                        float f36 = z17 ? JYycKj8 : z18 ? JYycKj9 : JYycKj10;
                                                        long j26 = i57 == 0 ? D6AMB.f6rOkeW : z17 ? D6AMB.whjgU : z18 ? D6AMB.ezDzCv6 : D6AMB.ul9uLJUM;
                                                        GH189hEdB gH189hEdB5 = gH189hEdB;
                                                        long floatToRawIntBits4 = (Float.floatToRawIntBits(r24 - f36) & 4294967295L) | (Float.floatToRawIntBits(kYyJL6z3) << 32);
                                                        dlg4i10 = sUeOQ7x;
                                                        f5 = f16;
                                                        f3 = f35;
                                                        z13 = true;
                                                        i31 = i55;
                                                        i34 = i57;
                                                        long j27 = j26;
                                                        yll1s3 = yll1s2;
                                                        ampqciiyw4 = ampqciiyw9;
                                                        i33 = i58;
                                                        gH189hEdB = gH189hEdB5;
                                                        i32 = i54;
                                                        GH189hEdB.rGxYDgGQl(gH189hEdB, j27, (Float.floatToRawIntBits(r24) & 4294967295L) | (Float.floatToRawIntBits(kYyJL6z3) << 32), floatToRawIntBits4, JYycKj7, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                                        f4 = JYycKj7;
                                                        if (i34 != i33) {
                                                            break;
                                                        }
                                                        i57 = i34 + 1;
                                                        f35 = f3;
                                                        JYycKj7 = f4;
                                                        i58 = i33;
                                                        sUeOQ7x = dlg4i10;
                                                        i55 = i31;
                                                        i54 = i32;
                                                        ampqciiyw9 = ampqciiyw4;
                                                        yll1s2 = yll1s3;
                                                        z12 = z13;
                                                        f16 = f5;
                                                    }
                                                }
                                                f3 = f35;
                                                i31 = i55;
                                                yll1s3 = yll1s2;
                                                i32 = i54;
                                                f4 = JYycKj7;
                                                z13 = z12;
                                                f5 = f16;
                                                ampqciiyw4 = ampqciiyw9;
                                                dlg4i10 = sUeOQ7x;
                                                i34 = i57;
                                                i33 = i58;
                                                if (i34 != i33) {
                                                }
                                            }
                                        } else {
                                            f3 = f35;
                                            i31 = i55;
                                            yll1s3 = yll1s2;
                                            i32 = i54;
                                            f4 = JYycKj7;
                                            z13 = z12;
                                            f5 = f16;
                                            ampqciiyw4 = ampqciiyw9;
                                            dlg4i10 = sUeOQ7x;
                                            i33 = i58;
                                        }
                                        float f37 = f5;
                                        float kYyJL6z4 = x81uH1X.kYyJL6z(j22 - j19, f37, f3, HFMOOd6dn8);
                                        float f38 = -f4;
                                        if (kYyJL6z4 > f38) {
                                            f6 = f38;
                                            GH189hEdB.IexGxNR(gH189hEdB, D6AMB.ADIKda, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(kYyJL6z4 > intBitsToFloat3 ? intBitsToFloat3 : kYyJL6z4) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                            GH189hEdB.IexGxNR(gH189hEdB, D6AMB.pCMOplmOO, (Float.floatToRawIntBits(kYyJL6z4 - f4) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(2.0f * f4) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        } else {
                                            f6 = f38;
                                        }
                                        float kYyJL6z5 = x81uH1X.kYyJL6z(j25 - j19, f37, f3, HFMOOd6dn8);
                                        float f39 = intBitsToFloat3 + f4;
                                        if (kYyJL6z5 < f39) {
                                            GH189hEdB.IexGxNR(gH189hEdB, D6AMB.ADIKda, (Float.floatToRawIntBits(kYyJL6z5 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : kYyJL6z5) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat3 - (kYyJL6z5 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : kYyJL6z5)) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                            GH189hEdB.IexGxNR(gH189hEdB, D6AMB.pCMOplmOO, (Float.floatToRawIntBits(kYyJL6z5 - f4) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(2.0f * f4) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                        }
                                        EffectDef_sZJ9jWcP.QVd7WzeM(gH189hEdB);
                                        int i59 = yll1s3.ADIKda;
                                        if (i59 <= i33) {
                                            int i60 = i59;
                                            int i61 = i32;
                                            while (true) {
                                                int i62 = i31;
                                                if (i60 <= i61 && i62 <= i60 && i60 % i41 == 0) {
                                                    float kYyJL6z6 = x81uH1X.kYyJL6z(i60 - j19, f37, f3, HFMOOd6dn8);
                                                    if (kYyJL6z6 >= f6 && kYyJL6z6 <= f39) {
                                                        dlg4i11 = dlg4i10;
                                                        ampqciiyw5 = ampqciiyw4;
                                                        QM13DLl5f f6rOkeW5 = ampqciiyw5.f6rOkeW((String) dlg4i11.invoke(Integer.valueOf(i60)));
                                                        long j28 = f6rOkeW5.ezDzCv6;
                                                        UI_f7 = f3;
                                                        j6 = j18;
                                                        gH189hEdB = gH189hEdB;
                                                        EffectDef_sZJ9jWcP.ETXmI(gH189hEdB, f6rOkeW5, (Float.floatToRawIntBits(JYycKj11 - ((int) (j28 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(kYyJL6z6 - (((int) (j28 >> 32)) / 2.0f)) << 32), i60 == 0 ? z13 : false, j6);
                                                        if (i60 != i33) {
                                                            break;
                                                        }
                                                        i60++;
                                                        j18 = j6;
                                                        i31 = i62;
                                                        dlg4i10 = dlg4i11;
                                                        ampqciiyw4 = ampqciiyw5;
                                                        f3 = UI_f7;
                                                    }
                                                }
                                                UI_f7 = f3;
                                                dlg4i11 = dlg4i10;
                                                j6 = j18;
                                                ampqciiyw5 = ampqciiyw4;
                                                if (i60 != i33) {
                                                }
                                            }
                                        }
                                    }
                                    return RHta768t.f6rOkeW;
                                }
                            };
                            zD4P9q5 = zD4P9q6;
                            z5 = z11;
                            dlg4i7 = dlg4i9;
                            a9wpCYS2.IlzY9q(NypfFTf19);
                        } else {
                            djrprtrj = djrprtrj2;
                            kJ6awnFR5 = kJ6awnFR52;
                            b4nhmkOZi2 = b4nhmkOZi;
                            b4nhmkOZi3 = b4nhmkOZi7;
                            a9wpCYS2 = a9wpCYS2;
                            fillElement = fillElement2;
                            b4nhmkOZi4 = b4nhmkOZi9;
                            b4nhmkOZi5 = b4nhmkOZi8;
                            obj = obj2;
                            bcoboemnl2 = bcoboemnl8;
                            dlg4i7 = dlg4i6;
                            z5 = Ads_z4;
                            bcoboemnl3 = nxY6Wnl7;
                            zD4P9q5 = zD4P9q6;
                        }
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS2, androidx.compose.ui.draw.MediaCodec_X5PRUel.f6rOkeW(fillElement, (dLG4I) NypfFTf19));
                        xxxBs8 pCMOplmOO2 = K1RHrz.pCMOplmOO(K1RHrz.O6GpiiET(androidx.compose.foundation.layout.MediaCodec_X5PRUel.qLct9R1Ik(BJ6if9D7.f6rOkeW.f6rOkeW(ag92vGOx1, DepthMeshTextureRenderer.ETXmI), TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 13), 38.0f, TimelineKeyframeEngine.ezDzCv6, 2), 20.0f);
                        DataModel_V5wTnZ v5wTnZ2 = XcKdE5p6S.f6rOkeW;
                        xxxBs8 whjgU3 = androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(pCMOplmOO2, XcKdE5p6S.LjzdkTaiR, kw71SC.whjgU(6.0f));
                        bcOBOeMNL bcoboemnl11 = bcoboemnl3;
                        boolean HFMOOd6dn8 = a9wpCYS2.HFMOOd6dn(nxY6Wnl8) | a9wpCYS2.HFMOOd6dn(nxY6Wnl4) | a9wpCYS2.HFMOOd6dn(bcoboemnl11);
                        Object NypfFTf20 = a9wpCYS2.NypfFTf();
                        if (HFMOOd6dn8 || NypfFTf20 == obj) {
                            NypfFTf20 = new PoseTrack_ty4Vh(nxY6Wnl8, nxY6Wnl4, bcoboemnl11, bcoboemnl2, bcoboemnl9, bcoboemnl7);
                            a9wpCYS2.IlzY9q(NypfFTf20);
                        }
                        xxxBs8 K9OlLG2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.K9OlLG(PoseTrack_xSvDYbMr.f6rOkeW(whjgU3, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf20), 6.0f, TimelineKeyframeEngine.ezDzCv6, 2);
                        BrWb7v ul9uLJUM3 = wu3fxQOM.ul9uLJUM(djrprtrj, false);
                        int hashCode2 = Long.hashCode(a9wpCYS2.UhKhm3qDn);
                        SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
                        xxxBs8 hnbcH2 = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, K9OlLG2);
                        a9wpCYS2.WfEYtijf();
                        if (a9wpCYS2.w1oFEcp8) {
                            a9wpCYS2.ETXmI(kJ6awnFR5);
                        } else {
                            a9wpCYS2.tbvUv();
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi2, ul9uLJUM3);
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi3, yzolvGg2);
                        if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode2))) {
                            v9PYFr2V.rGxYDgGQl(hashCode2, a9wpCYS2, hashCode2, b4nhmkOZi5);
                        }
                        UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, b4nhmkOZi4, hnbcH2);
                        String str = (String) dlg4i7.invoke(Integer.valueOf(i));
                        int i31 = FLGa5.LyrUgTu;
                        dlg4i8 = dlg4i7;
                        PoseTrack_SOH0xex.whjgU(str, null, ThemeColorManager.getOnAccentComposeColor(), EffectDef_swMCD5Wa.kYyJL6z(11), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 1, 0, null, null, a9wpCYS2, 1597824, 27648, 237482);
                        z6 = true;
                        a9wpCYS2.VqSO4Lt(true);
                        a9wpCYS2.VqSO4Lt(false);
                    }
                    a9wpCYS2.VqSO4Lt(z6);
                    dlg4i4 = dlg4i8;
                    zD4P9q3 = zD4P9q5;
                    i13 = i14;
                    z3 = z5;
                    j2 = j5;
                } else {
                    a9wpCYS2.VIhQS3();
                    j2 = j;
                    zD4P9q3 = zD4P9q2;
                    z3 = z2;
                    i13 = Ads_i8;
                    dlg4i4 = dlg4i3;
                }
                v1apS = a9wpCYS2.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new HZG6iE9() { // from class: bJkGafi
                        @Override // defpackage.HZG6iE9
                        public final Object invoke(Object obj3, Object obj4) {
                            ((Integer) obj4).getClass();
                            EffectDef_sZJ9jWcP.f6rOkeW(i, dlg4i, yll1s, zD4P9q3, dlg4i4, i13, z3, j2, xxxbs8, (PoseTrack_A9wpCYS) obj3, PoseTrack_m6rBuRHqC.YjE2wtb2(i3 | 1), i4);
                            return RHta768t.f6rOkeW;
                        }
                    };
                    return;
                }
                return;
            }
            i12 = i11;
            if ((i3 & 100663296) == 0) {
            }
            if (a9wpCYS2.EdgpIq(i10 & 1, (i10 & 38347923) != 38347922)) {
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS != null) {
            }
        }
        dlg4i3 = dlg4i2;
        i7 = i4 & 32;
        if (i7 == 0) {
        }
        UI_i9 = i4 & 64;
        if (UI_i9 == 0) {
        }
        i11 = i4 & Token.CATCH;
        if (i11 == 0) {
        }
        i12 = i11;
        if ((i3 & 100663296) == 0) {
        }
        if (a9wpCYS2.EdgpIq(i10 & 1, (i10 & 38347923) != 38347922)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
        }
    }

    public static boolean j8bBm6Bc(Context context, zm0 zm0Var) {
        r21 r21Var;
        if (!zm0Var.DeqBrqJkz) {
            return false;
        }
        qc qcVar = PoseTrack_tc.nAaSEL;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            return ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.aXfJve)).booleanValue();
        }
        String str = (String) scVar2.f6rOkeW(PoseTrack_tc.krPVmAa);
        if (str.isEmpty() || context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        JFQRMx l844Z2 = JFQRMx.l844Z(new d21(';'));
        Iterator QVd7WzeM = ((s21) l844Z2.ETXmI).QVd7WzeM(l844Z2, str);
        do {
            r21Var = (r21) QVd7WzeM;
            if (!r21Var.hasNext()) {
                return false;
            }
        } while (!((String) r21Var.next()).equals(packageName));
        return true;
    }

    public static int jFnKp(int i) {
        if (i != -2) {
            return i != -1 ? 2 : 3;
        }
        return 4;
    }

    public static final String kYyJL6z(int i, long j) {
        if (j >= 0) {
            EffectDef_ahYTF0COw.u7AVZt5(i);
            String l = Long.toString(j, i);
            l.getClass();
            return l;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        EffectDef_ahYTF0COw.u7AVZt5(i);
        String l2 = Long.toString(j3, i);
        l2.getClass();
        EffectDef_ahYTF0COw.u7AVZt5(i);
        String l3 = Long.toString(j4, i);
        l3.getClass();
        return l2.concat(l3);
    }

    public static double l844Z(ArrayList arrayList) {
        char c;
        int i;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        double d = 0.0d;
        while (i3 < size) {
            double[] dArr = (double[]) arrayList.get(i3);
            dArr.getClass();
            int length = dArr.length / 2;
            int i4 = i2;
            double d2 = 0.0d;
            while (true) {
                c = 1;
                if (i4 >= length) {
                    break;
                }
                int i5 = i4 + 1;
                int i6 = i4 * 2;
                int i7 = (i5 == length ? i2 : i5) * 2;
                double d3 = dArr[i6] * dArr[i7 + 1];
                double d4 = dArr[i7];
                double d5 = dArr[i6 + 1];
                i4 = i5;
                d2 = x81uH1X.nccOKIk2y(d4, d5, d3, d2);
            }
            double abs = Math.abs(d2 * 0.5d);
            int size2 = arrayList.size();
            int Ads_i8 = i2;
            int UI_i9 = Ads_i8;
            while (Ads_i8 < size2) {
                if (Ads_i8 != i3) {
                    i = i3;
                    if (VqSO4Lt(dArr[i2], dArr[c], (double[]) arrayList.get(Ads_i8))) {
                        UI_i9++;
                    }
                } else {
                    i = i3;
                }
                Ads_i8++;
                i3 = i;
                i2 = 0;
                c = 1;
            }
            int i10 = i3;
            if (UI_i9 % 2 != 0) {
                abs = -abs;
            }
            d += abs;
            i3 = i10 + 1;
            i2 = 0;
        }
        return d;
    }

    public static JSONObject lfEweIeJ(String str, Context context, Point point, Point point2) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                int i = point2.x;
                Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
                pj0 pj0Var = k3Var.f6rOkeW;
                pj0 pj0Var2 = k3Var.f6rOkeW;
                jSONObject3.put("x", pj0Var.pCMOplmOO(context, i));
                jSONObject3.put("y", pj0Var2.pCMOplmOO(context, point2.y));
                jSONObject3.put("start_x", pj0Var2.pCMOplmOO(context, point.x));
                jSONObject3.put("start_y", pj0Var2.pCMOplmOO(context, point.y));
                jSONObject2 = jSONObject3;
            } catch (JSONException unused2) {
                int i2 = s90.whjgU;
                s90.l844Z();
            }
            jSONObject.put("click_point", jSONObject2);
            jSONObject.put("asset_id", str);
            return jSONObject;
        } catch (Exception unused3) {
            jSONObject2 = jSONObject;
            int i3 = s90.whjgU;
            s90.l844Z();
            return jSONObject2;
        }
    }

    public static boolean nccOKIk2y(int i) {
        qc qcVar = PoseTrack_tc.thMT7gh;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            return ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.eipP52h)).booleanValue() || i <= 15299999;
        }
        return true;
    }

    public static pO4YGhbR1 pCMOplmOO(List list, Map map) {
        list.getClass();
        map.getClass();
        Collection values = map.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            kD6XDyk.rinpGNjq6(v1apS((List) it.next()), arrayList);
        }
        if (arrayList.isEmpty()) {
            return new pO4YGhbR1(iSrlW8ZYG.ADIKda, u3kuG.ADIKda);
        }
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj : list) {
            linkedHashMap.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((wrznDVW) obj2).AAWjF6fH != null) {
                arrayList2.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str = ((wrznDVW) obj3).AAWjF6fH;
            Object obj4 = linkedHashMap2.get(str);
            if (obj4 == null) {
                obj4 = lwH0w.rj2oTU(str, linkedHashMap2);
            }
            ((List) obj4).add(obj3);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj5 = arrayList.get(i);
            i++;
            wrznDVW wrzndvw = (wrznDVW) linkedHashMap.get((String) obj5);
            if (wrzndvw != null && yzolvGg(wrzndvw)) {
                arrayList3.add(obj5);
            }
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList3);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = veVFw0SX.iterator();
        while (it2.hasNext()) {
            ADIKda(linkedHashMap, linkedHashSet, linkedHashMap3, linkedHashMap4, list, map, linkedHashMap2, veVFw0SX, arrayList4, (String) it2.next(), true, 0);
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj6 : linkedHashSet) {
            String str2 = (String) obj6;
            Object obj7 = linkedHashMap4.get(str2);
            Boolean bool = Boolean.TRUE;
            if (EffectDef_kpF3wsvz.efpUr(obj7, bool) || EffectDef_kpF3wsvz.efpUr(linkedHashMap4.get(UgSSdblux(str2)), bool)) {
                linkedHashSet2.add(obj6);
            }
        }
        return new pO4YGhbR1(arrayList4, linkedHashSet2);
    }

    public static String qLct9R1Ik(String str, Object... objArr) {
        int indexOf;
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (indexOf = str.indexOf("%s", i2)) != -1) {
            sb.append((CharSequence) str, i2, indexOf);
            sb.append(rj2oTU(objArr[i]));
            i2 = indexOf + 2;
            i++;
        }
        sb.append((CharSequence) str, i2, str.length());
        if (i < objArr.length) {
            String str2 = " [";
            while (i < objArr.length) {
                sb.append(str2);
                sb.append(rj2oTU(objArr[i]));
                i++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static boolean rDKpR1(byte Ads_b) {
        return Ads_b > -65;
    }

    public static final keVpa rGxYDgGQl(DzgBfVgY dzgBfVgY, clnTCv2M clntcv2m) {
        dzgBfVgY.getClass();
        clntcv2m.getClass();
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        int i = 1;
        if (dzgBfVgY.ezDzCv6()) {
            yzolvGg.add(new NEY1uf(clntcv2m.EcTE43QjJ(), true, new qVBFfZ(dzgBfVgY, i)));
        }
        if (dzgBfVgY.UgSSdblux()) {
            yzolvGg.add(new NEY1uf(clntcv2m.qOF2OzAL(), true, new qVBFfZ(dzgBfVgY, 2)));
        }
        if (dzgBfVgY.UgSSdblux()) {
            yzolvGg.add(new NEY1uf(clntcv2m.aAzyXjY(), true, new qVBFfZ(dzgBfVgY, 3)));
        }
        yzolvGg.addAll(dzgBfVgY.wZgCypW());
        return Timeline_xc1.AAWjF6fH(yzolvGg);
    }

    public static String rj2oTU(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str), (Throwable) e);
            return "<" + str + " threw " + e.getClass().getName() + ">";
        }
    }

    public static String u7AVZt5(ArrayList arrayList) {
        int size = arrayList.size();
        boolean Ads_z = false;
        String str = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = ((V23Y3T) obj).f6rOkeW.HFMOOd6dn.wZgCypW;
            if (n.whjgU(str2)) {
                return "video/mp4";
            }
            if (n.f6rOkeW(str2)) {
                Ads_z = true;
            } else if (n.ezDzCv6(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        return Ads_z ? "audio/mp4" : str != null ? str : "application/mp4";
    }

    public static final boolean ul9uLJUM(int i, KeyEvent keyEvent) {
        return ((int) (EffectDef_ahYTF0COw.rDKpR1(keyEvent) >> 32)) == i;
    }

    public static List v1apS(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Xke4AdRM xke4AdRM = (Xke4AdRM) it.next();
            List list2 = EffectDef_X5eGk7w.f6rOkeW;
            ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(xke4AdRM.f6rOkeW);
            List list3 = whjgU2 != null ? whjgU2.K9OlLG : null;
            if (list3 == null) {
                list3 = iSrlW8ZYG.ADIKda;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list3) {
                if (((kGSD9xLP) obj).ul9uLJUM == k2pIL3F2.VISUAL) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                String str = (String) xke4AdRM.ul9uLJUM.get(((kGSD9xLP) obj2).f6rOkeW);
                if (str != null) {
                    arrayList3.add(str);
                }
            }
            kD6XDyk.rinpGNjq6(arrayList3, arrayList);
        }
        return BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList));
    }

    public static JSONObject wDcZsq(Context context, View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                jSONObject.put("can_show_on_lock_screen", UI_d22.IexGxNR(view));
                boolean Ads_z = false;
                if (context != null) {
                    Object systemService = context.getSystemService("keyguard");
                    KeyguardManager keyguardManager = (systemService == null || !(systemService instanceof KeyguardManager)) ? null : (KeyguardManager) systemService;
                    if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                        Ads_z = true;
                    }
                }
                jSONObject.put("is_keyguard_locked", Ads_z);
                return jSONObject;
            } catch (JSONException unused) {
                int i = s90.whjgU;
                s90.HFMOOd6dn("Unable to get lock screen information");
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:3|4|5|(5:8|9|10|11|6)|52|53|(1:55)(1:58)|56|14|(11:47|48|17|18|19|(2:21|(6:25|26|27|(3:35|36|(1:38))|29|(2:31|32)))(2:42|(6:44|45|27|(0)|29|(0)))|41|27|(0)|29|(0))|16|17|18|19|(0)(0)|41|27|(0)|29|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0140, code lost:
    
        r0 = defpackage.s90.whjgU;
        defpackage.s90.l844Z();
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject wG8XtF(Context context, View view) {
        int i;
        ViewParent parent;
        String str;
        int hashCode;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (view != null) {
            int i2 = 1;
            try {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int[] iArr2 = {view.getMeasuredWidth(), view.getMeasuredHeight()};
                ViewParent parent2 = view.getParent();
                while (parent2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent2;
                    i = i2;
                    try {
                        iArr2[0] = Math.min(viewGroup.getMeasuredWidth(), iArr2[0]);
                        iArr2[i] = Math.min(viewGroup.getMeasuredHeight(), iArr2[i]);
                        parent2 = parent2.getParent();
                        i2 = i;
                    } catch (Exception unused) {
                        int i3 = s90.whjgU;
                        s90.HFMOOd6dn("Unable to get native ad view bounding box");
                        parent = view.getParent();
                        if (parent != null) {
                        }
                        str = "";
                        hashCode = str.hashCode();
                        if (hashCode != -2066603854) {
                        }
                        jSONObject2.put("native_template_type", 0);
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.RfzKPzFB)).booleanValue()) {
                        }
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oqY9M)).booleanValue()) {
                        }
                        return jSONObject2;
                    }
                }
                i = i2;
                JSONObject jSONObject3 = new JSONObject();
                int measuredWidth = view.getMeasuredWidth();
                Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
                pj0 pj0Var = k3Var.f6rOkeW;
                pj0 pj0Var2 = k3Var.f6rOkeW;
                jSONObject3.put("width", pj0Var.pCMOplmOO(context, measuredWidth));
                jSONObject3.put("height", pj0Var2.pCMOplmOO(context, view.getMeasuredHeight()));
                jSONObject3.put("x", pj0Var2.pCMOplmOO(context, iArr[0]));
                jSONObject3.put("y", pj0Var2.pCMOplmOO(context, iArr[i]));
                jSONObject3.put("maximum_visible_width", pj0Var2.pCMOplmOO(context, iArr2[0]));
                jSONObject3.put("maximum_visible_height", pj0Var2.pCMOplmOO(context, iArr2[i]));
                jSONObject3.put("relative_to", "window");
                jSONObject2.put("frame", jSONObject3);
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    jSONObject = BeCsUfuE(context, rect);
                } else {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("width", 0);
                    jSONObject4.put("height", 0);
                    jSONObject4.put("x", pj0Var2.pCMOplmOO(context, iArr[0]));
                    jSONObject4.put("y", pj0Var2.pCMOplmOO(context, iArr[i]));
                    jSONObject4.put("relative_to", "window");
                    jSONObject = jSONObject4;
                }
                jSONObject2.put("visible_bounds", jSONObject);
            } catch (Exception unused2) {
                i = i2;
            }
            parent = view.getParent();
            if (parent != null) {
                try {
                    str = (String) parent.getClass().getMethod("getTemplateTypeName", null).invoke(parent, null);
                } catch (IllegalAccessException | SecurityException | InvocationTargetException unused3) {
                    int i4 = s90.whjgU;
                    s90.l844Z();
                } catch (NoSuchMethodException unused4) {
                }
                hashCode = str.hashCode();
                if (hashCode != -2066603854) {
                    if (hashCode == 2019754500 && str.equals("medium_template")) {
                        jSONObject2.put("native_template_type", 2);
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.RfzKPzFB)).booleanValue()) {
                            try {
                                if (view.getLayoutParams() != null) {
                                    jSONObject2.put("view_width_layout_type", jFnKp(r0.width) - 1);
                                    jSONObject2.put("view_height_layout_type", jFnKp(r0.height) - 1);
                                }
                            } catch (Exception unused5) {
                                s90.f6rOkeW("Unable to get native ad view layout types");
                            }
                        }
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oqY9M)).booleanValue()) {
                            try {
                                jSONObject2.put("alpha", view.getAlpha());
                            } catch (JSONException unused6) {
                                int i5 = s90.whjgU;
                                s90.l844Z();
                            }
                        }
                    }
                } else if (str.equals("small_template")) {
                    jSONObject2.put("native_template_type", i);
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.RfzKPzFB)).booleanValue()) {
                    }
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oqY9M)).booleanValue()) {
                    }
                }
                jSONObject2.put("native_template_type", 0);
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.RfzKPzFB)).booleanValue()) {
                }
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oqY9M)).booleanValue()) {
                }
            }
            str = "";
            hashCode = str.hashCode();
            if (hashCode != -2066603854) {
            }
            jSONObject2.put("native_template_type", 0);
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.RfzKPzFB)).booleanValue()) {
            }
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oqY9M)).booleanValue()) {
            }
        }
        return jSONObject2;
    }

    public static final PKZt48 wZgCypW() {
        PKZt48 pKZt48 = ul9uLJUM;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.ZoomOutMap", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(15.0f, 3.0f);
        ol8hshfc.ADIKda(2.3f, 2.3f);
        ol8hshfc.ADIKda(-2.89f, 2.87f);
        ol8hshfc.ADIKda(1.42f, 1.42f);
        ol8hshfc.pCMOplmOO(18.7f, 6.7f);
        ol8hshfc.pCMOplmOO(21.0f, 9.0f);
        ol8hshfc.yzolvGg(3.0f);
        ol8hshfc.UgSSdblux(15.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(3.0f, 9.0f);
        ol8hshfc.ADIKda(2.3f, -2.3f);
        ol8hshfc.ADIKda(2.87f, 2.89f);
        ol8hshfc.ADIKda(1.42f, -1.42f);
        ol8hshfc.pCMOplmOO(6.7f, 5.3f);
        ol8hshfc.pCMOplmOO(9.0f, 3.0f);
        ol8hshfc.UgSSdblux(3.0f);
        ol8hshfc.yzolvGg(9.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(9.0f, 21.0f);
        ol8hshfc.ADIKda(-2.3f, -2.3f);
        ol8hshfc.ADIKda(2.89f, -2.87f);
        ol8hshfc.ADIKda(-1.42f, -1.42f);
        ol8hshfc.pCMOplmOO(5.3f, 17.3f);
        ol8hshfc.pCMOplmOO(3.0f, 15.0f);
        ol8hshfc.LyrUgTu(6.0f);
        ol8hshfc.UgSSdblux(9.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(21.0f, 15.0f);
        ol8hshfc.ADIKda(-2.3f, 2.3f);
        ol8hshfc.ADIKda(-2.87f, -2.89f);
        ol8hshfc.ADIKda(-1.42f, 1.42f);
        ol8hshfc.ADIKda(2.89f, 2.87f);
        ol8hshfc.pCMOplmOO(15.0f, 21.0f);
        ol8hshfc.HFMOOd6dn(6.0f);
        ol8hshfc.yzolvGg(15.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        ul9uLJUM = whjgU2;
        return whjgU2;
    }

    public static final void whjgU(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, boolean Ads_z, int i, U9XepNgT u9XepNgT, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5) {
        Integer Nz1TwXGk;
        Double wG8XtF;
        if (Ads_z) {
            String str = ((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH;
            str.getClass();
            String vnhhF08tq = T2AXuk0.vnhhF08tq(FrFCZD.KGq6Kc274(FrFCZD.ICM9sxe(FrFCZD.KGq6Kc274(str).toString(), "°")).toString(), ',', '.');
            if (FrFCZD.rinpGNjq6(vnhhF08tq, 'x', 0, true, 2) >= 0) {
                Pattern compile = Pattern.compile("([+-]?\\d+)[xX]([+-]?\\d+(?:\\.\\d*)?|[+-]?\\.\\d+)");
                compile.getClass();
                Matcher matcher = compile.matcher(vnhhF08tq);
                matcher.getClass();
                Nz1TwXGk = null;
                R9L5E r9l5e = !matcher.matches() ? null : new R9L5E(matcher, vnhhF08tq);
                if (r9l5e != null && (wG8XtF = HmzFimK.wG8XtF((String) ((lfRFENUDn) r9l5e.f6rOkeW()).get(1))) != null) {
                    double doubleValue = wG8XtF.doubleValue();
                    Double wG8XtF2 = HmzFimK.wG8XtF((String) ((lfRFENUDn) r9l5e.f6rOkeW()).get(2));
                    if (wG8XtF2 != null) {
                        double doubleValue2 = ((doubleValue * 360.0d) + wG8XtF2.doubleValue()) * EffectDef_P7QN3tBz.HyZdy(i);
                        if (Math.abs(doubleValue2) <= Double.MAX_VALUE && doubleValue2 >= -2.147483648E9d && doubleValue2 <= 2.147483647E9d) {
                            Nz1TwXGk = Integer.valueOf((int) ModelVideoImportPipeline.RJNeFuOXC(doubleValue2));
                        }
                    }
                }
            } else {
                Nz1TwXGk = EffectDef_P7QN3tBz.Nz1TwXGk(i, vnhhF08tq);
            }
        } else {
            Nz1TwXGk = EffectDef_P7QN3tBz.Nz1TwXGk(i, ((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH);
        }
        if (Nz1TwXGk != null) {
            ((dLG4I) bcoboemnl2.getValue()).invoke(Integer.valueOf(EffectDef_p54LN8d.Nz1TwXGk(Nz1TwXGk.intValue(), ((yLL1s) bcoboemnl3.getValue()).ADIKda, ((yLL1s) bcoboemnl3.getValue()).AAWjF6fH)));
        }
        Boolean bool = Boolean.FALSE;
        bcoboemnl4.setValue(bool);
        bcoboemnl5.setValue(bool);
        if (u9XepNgT != null) {
            ((Lig4Y) u9XepNgT).f6rOkeW();
        }
    }

    public static boolean yzolvGg(wrznDVW wrzndvw) {
        wrzndvw.getClass();
        return !MediaCodec_L8WylxF6.v1apS(rMiNPd.AUDIO, rMiNPd.NULL, rMiNPd.CAMERA, rMiNPd.LIGHT).contains(wrzndvw.ezDzCv6);
    }
}
