package defpackage;

import android.util.DisplayMetrics;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.Ads_io.BufferedReader;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class MLInfer_YEM40JkT {
    public static WeakReference CGCJaHsiIM;
    public static WeakReference GNJJJSAf;
    public static final int[] VjuiSz15 = {-1, -16777216, -18751, -13058568, -16087809, -13315175, -14829228, -278748, -27392, -298619, -5796870, -1096636};

    public static double CGCJaHsiIM(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " Net_is less than minimum " + d2 + '.');
    }

    public static final double[] DPcYq08IPM(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        double d4 = dArr[3];
        double d5 = d2 * d2;
        double d6 = d3 * d3;
        double d7 = d4 * d4;
        double d8 = d2 * d3;
        double Ads_d9 = d2 * d4;
        double Graphics_d10 = d3 * d4;
        double UI_d11 = d2 * d;
        double d12 = d3 * d;
        double d13 = d * d4;
        return new double[]{1.0d - ((d6 + d7) * 2.0d), (d8 - d13) * 2.0d, (Ads_d9 + d12) * 2.0d, (d8 + d13) * 2.0d, 1.0d - ((d5 + d7) * 2.0d), (Graphics_d10 - UI_d11) * 2.0d, (Ads_d9 - d12) * 2.0d, (Graphics_d10 + UI_d11) * 2.0d, 1.0d - ((d5 + d6) * 2.0d)};
    }

    public static long GKq38MfC(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " Net_is less than minimum " + j2 + '.');
    }

    public static float GNJJJSAf(double d) {
        return (Double.isNaN(d) || Double.isInfinite(d) || Math.abs(d) < 1.0E-6d) ? TimelineKeyframeEngine.ezDzCv6 : (float) d;
    }

    public static boolean IIZXRTC(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
    }

    public static final String KFWzVXZUa(File file) {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedReader.close();
                    return sb.toString();
                }
                sb.append(readLine);
                sb.append('\n');
            } finally {
            }
        }
    }

    public static final void OoSFfuaRsz(DataModel_dg5ilKKab dg5ilkkab, boolean Ads_z, TextView textView, DisplayMetrics displayMetrics, TextView textView2, LinearLayout linearLayout, List list, TextView textView3, boolean z2, TextView textView4, TextView textView5, TextView textView6, Graphics_gXUuvpNWDN gxuuvpnwdn, int[] iArr, TextView[] textViewArr, TextView textView7) {
        int DPcYq08IPM;
        boolean z3;
        boolean Ads_z4;
        boolean z5 = dg5ilkkab.VjuiSz15 && Ads_z;
        int i = ThemeColorManager.wMfnL4Ss() ? -1 : 0;
        float f = i != 0 ? 1.0f : TimelineKeyframeEngine.ezDzCv6;
        textView.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, z5 ? KeyflawUiKit.VjuiSz15 : 0, z5 ? i : 0, 8.0f, z5 ? f : TimelineKeyframeEngine.ezDzCv6));
        textView.setTextColor(z5 ? KeyflawUiKit.UHRdfFZU : -7303024);
        int i2 = !z5 ? KeyflawUiKit.VjuiSz15 : 0;
        if (z5) {
            i = 0;
        }
        if (z5) {
            f = TimelineKeyframeEngine.ezDzCv6;
        }
        textView2.setBackground(KeyflawUiKit.c3kDDFvK3(displayMetrics, i2, i, 8.0f, f));
        textView2.setTextColor(!z5 ? KeyflawUiKit.UHRdfFZU : -7303024);
        linearLayout.setVisibility(z5 ? 0 : 8);
        float iAaOLnv = MotionBlurLayerManager.iAaOLnv();
        if (z5) {
            String str = (String) list.get(0);
            Float f2 = (str == null || str.length() == 0) ? null : (Float) MotionBlurLayerManager.UHRdfFZU.get(str);
            z3 = f2 != null;
            DPcYq08IPM = SpeIa36AK.DPcYq08IPM(f2 != null ? f2.floatValue() : iAaOLnv);
            Ads_z4 = MotionBlurLayerManager.CGCJaHsiIM();
            textView3.setText(z2 ? "Sudut Shutter Layer" : "Per-Layer Shutter Angle");
            textView4.setText(Ads_z4 ? "MB ON" : "MB OFF");
            KeyflawUiKit.be1UVu8(textView4, displayMetrics, Ads_z4);
            KeyflawUiKit.be1UVu8(textView5, displayMetrics, !z3);
        } else {
            DPcYq08IPM = SpeIa36AK.DPcYq08IPM(iAaOLnv);
            textView3.setText(z2 ? "Sudut Shutter Default Proyek" : "Project Default Shutter Angle");
            z3 = false;
            Ads_z4 = false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(DPcYq08IPM);
        sb.append((char) 176);
        textView6.setText(sb.toString());
        gxuuvpnwdn.GNJJJSAf(DPcYq08IPM);
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            KeyflawUiKit.be1UVu8(textViewArr[i3], displayMetrics, iArr[i3] == DPcYq08IPM);
        }
        if (!z5) {
            textView7.setText(Ads_z ? c3kDDFvK3(DPcYq08IPM, z2) : (z2 ? "Pilih layer DataModel_di timeline untuk atur per layer • " : "Select a layer for per-layer shutter • ").concat(c3kDDFvK3(DPcYq08IPM, z2)));
            textView7.setTextColor(DPcYq08IPM > 0 ? KeyflawUiKit.CGCJaHsiIM : -9276814);
            return;
        }
        if (!Ads_z4) {
            textView7.setText(z2 ? "Motion Blur layer sedang OFF. Ketuk 'MB OFF' atau atur sudut untuk mengaktifkan." : "Layer Motion Blur Net_is OFF. Tap 'MB OFF' or adjust shutter to enable.");
            textView7.setTextColor(-9276814);
            return;
        }
        if (z3) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = z2 ? new StringBuilder("Kustom layer (") : new StringBuilder("Layer custom (");
            sb3.append(DPcYq08IPM);
            sb3.append("°) • ");
            sb2.append(sb3.toString());
            sb2.append(c3kDDFvK3(DPcYq08IPM, z2));
            textView7.setText(sb2.toString());
            textView7.setTextColor(DPcYq08IPM > 0 ? KeyflawUiKit.CGCJaHsiIM : -9276814);
            return;
        }
        int DPcYq08IPM2 = SpeIa36AK.DPcYq08IPM(iAaOLnv);
        StringBuilder sb4 = new StringBuilder();
        StringBuilder sb5 = z2 ? new StringBuilder("Mengikuti default proyek (") : new StringBuilder("Inheriting project default (");
        sb5.append(DPcYq08IPM2);
        sb5.append("°) • ");
        sb4.append(sb5.toString());
        sb4.append(c3kDDFvK3(DPcYq08IPM, z2));
        textView7.setText(sb4.toString());
        textView7.setTextColor(-7303024);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x001a, code lost:
    
        if (r10 > 1.0d) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float[] PQeTSVc(double[] dArr, double d, double d2, double d3) {
        double d4 = -dArr[6];
        double d5 = d4 >= -1.0d ? 1.0d : -1.0d;
        d4 = d5;
        if (Math.abs(d4) >= 0.999999999999d) {
            double degrees = Math.toDegrees(Math.atan2(-dArr[1], dArr[4]));
            return new float[]{GNJJJSAf(d), GNJJJSAf(wMfnL4Ss(d4 > 0.0d ? 90.0d : -90.0d, d2)), GNJJJSAf(d4 > 0.0d ? wMfnL4Ss(d + degrees, d3) : wMfnL4Ss(degrees - d, d3))};
        }
        double degrees2 = Math.toDegrees(Math.asin(d4));
        double degrees3 = Math.toDegrees(Math.atan2(dArr[7], dArr[8]));
        double degrees4 = Math.toDegrees(Math.atan2(dArr[3], dArr[0]));
        double wMfnL4Ss = wMfnL4Ss(degrees3, d);
        double wMfnL4Ss2 = wMfnL4Ss(degrees2, d2);
        double wMfnL4Ss3 = wMfnL4Ss(degrees4, d3);
        double wMfnL4Ss4 = wMfnL4Ss(degrees3 + 180.0d, d);
        double wMfnL4Ss5 = wMfnL4Ss(180.0d - degrees2, d2);
        double wMfnL4Ss6 = wMfnL4Ss(degrees4 + 180.0d, d3);
        double d6 = wMfnL4Ss - d;
        double d7 = wMfnL4Ss2 - d2;
        double d8 = (d7 * d7) + (d6 * d6);
        double Ads_d9 = wMfnL4Ss3 - d3;
        double Graphics_d10 = wMfnL4Ss4 - d;
        double UI_d11 = wMfnL4Ss5 - d2;
        double d12 = (UI_d11 * UI_d11) + (Graphics_d10 * Graphics_d10);
        double d13 = wMfnL4Ss6 - d3;
        return ((d13 * d13) + d12) + 1.0E-6d < (Ads_d9 * Ads_d9) + d8 ? new float[]{GNJJJSAf(wMfnL4Ss4), GNJJJSAf(wMfnL4Ss5), GNJJJSAf(wMfnL4Ss6)} : new float[]{GNJJJSAf(wMfnL4Ss), GNJJJSAf(wMfnL4Ss2), GNJJJSAf(wMfnL4Ss3)};
    }

    public static double[] TmbWSdE(double d, double d2, double d3) {
        double sqrt = Math.sqrt((d3 * d3) + (d2 * d2) + (d * d));
        if (sqrt < 1.0E-10d) {
            double sqrt2 = Math.sqrt((0.25d * sqrt * sqrt) + 1.0d);
            return new double[]{1.0d / sqrt2, (d * 0.5d) / sqrt2, (d2 * 0.5d) / sqrt2, (d3 * 0.5d) / sqrt2};
        }
        double d4 = 0.5d * sqrt;
        double sin = Math.sin(d4) / sqrt;
        return new double[]{Math.cos(d4), d * sin, d2 * sin, d3 * sin};
    }

    public static int UHRdfFZU(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " Net_is less than minimum " + i2 + '.');
    }

    public static List VjuiSz15(Object obj) {
        if (obj instanceof btPX4QfKz) {
            ClassCastException classCastException = new ClassCastException(obj.getClass().getName().concat(" cannot be cast to kotlin.collections.MutableList"));
            SpeIa36AK.OoSFfuaRsz(classCastException, MLInfer_YEM40JkT.class.getName());
            throw classCastException;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            SpeIa36AK.OoSFfuaRsz(e, MLInfer_YEM40JkT.class.getName());
            throw e;
        }
    }

    public static List be1UVu8(Object obj) {
        List singletonList = Collections.singletonList(obj);
        SpeIa36AK.UHRdfFZU(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static String c3kDDFvK3(int i, boolean Ads_z) {
        return i <= 0 ? Ads_z ? "Nonaktif (tanpa blur)" : "Off (Ads_no blur)" : i < 180 ? Ads_z ? "Blur halus & tajam" : "Crisp subtle blur" : i == 180 ? Ads_z ? "Aturan 180° standar film" : "Cinema 180° standard" : i <= 360 ? Ads_z ? "Blur gerak lebih halus" : "Smooth heavy blur" : Ads_z ? "Blur ekstra tinggi" : "Ultra long-exposure blur";
    }

    public static float gF9zmS4(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " Net_is less than minimum " + f2 + '.');
    }

    public static M4FSz2N1fE hwGIq43(File file) {
        String str;
        try {
            File file2 = new File(file, "effect.json");
            File file3 = new File(file, "shader.glsl");
            if (file2.exists() && file3.exists()) {
                JSONObject jSONObject = new JSONObject(KFWzVXZUa(file2));
                M4FSz2N1fE m4FSz2N1fE = new M4FSz2N1fE();
                m4FSz2N1fE.UHRdfFZU = new ArrayList();
                m4FSz2N1fE.GKq38MfC = new ArrayList();
                m4FSz2N1fE.CGCJaHsiIM = jSONObject.getString("id");
                m4FSz2N1fE.gF9zmS4 = jSONObject.getString("name");
                m4FSz2N1fE.VjuiSz15 = jSONObject.optString("category", "Custom");
                jSONObject.optBoolean("usesNativeMotionBlur", false);
                jSONObject.optDouble("expandBounds", 0.0d);
                m4FSz2N1fE.GNJJJSAf = KFWzVXZUa(file3);
                m4FSz2N1fE.UHRdfFZU = new ArrayList();
                File parentFile = file3.getParentFile();
                JSONArray optJSONArray = jSONObject.optJSONArray("passes");
                if (optJSONArray != null && parentFile != null) {
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String optString = optJSONArray.optString(i);
                        if (optString != null) {
                            File file4 = new File(parentFile, optString);
                            if (file4.exists()) {
                                m4FSz2N1fE.GKq38MfC.add(KFWzVXZUa(file4));
                            }
                        }
                    }
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("parameters");
                if (optJSONArray2 != null) {
                    int length2 = optJSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        JSONObject jSONObject2 = optJSONArray2.getJSONObject(i2);
                        YcwJX2lV ycwJX2lV = new YcwJX2lV();
                        ycwJX2lV.GKq38MfC = 1.0f;
                        ycwJX2lV.c3kDDFvK3 = "SCALAR";
                        String string = jSONObject2.getString("key");
                        ycwJX2lV.GNJJJSAf = string;
                        if (string == null) {
                            string = "";
                        }
                        ycwJX2lV.CGCJaHsiIM = jSONObject2.optString("label", string);
                        ycwJX2lV.VjuiSz15 = (float) jSONObject2.optDouble("default", 0.0d);
                        ycwJX2lV.UHRdfFZU = (float) jSONObject2.optDouble("min", 0.0d);
                        ycwJX2lV.gF9zmS4 = (float) jSONObject2.optDouble("max", 1.0d);
                        ycwJX2lV.GKq38MfC = (float) jSONObject2.optDouble("step", 1.0d);
                        ycwJX2lV.c3kDDFvK3 = jSONObject2.optString("type", "SCALAR");
                        JSONArray optJSONArray3 = jSONObject2.optJSONArray("options");
                        if (optJSONArray3 != null) {
                            ArrayList arrayList = new ArrayList(optJSONArray3.length());
                            int length3 = optJSONArray3.length();
                            for (int i3 = 0; i3 < length3; i3++) {
                                try {
                                    arrayList.add(optJSONArray3.optString(i3));
                                } catch (Throwable unused) {
                                    return null;
                                }
                            }
                            str = null;
                            ycwJX2lV.sJLpDVHI = arrayList;
                            if (arrayList.size() >= 2) {
                                ycwJX2lV.c3kDDFvK3 = "CHOICE";
                            }
                        } else {
                            str = null;
                        }
                        String obj = DtCPkAhvHS.YlnM712G(jSONObject2.optString("group", "")).toString();
                        if (obj.length() == 0) {
                            obj = str;
                        }
                        ycwJX2lV.IIZXRTC = obj;
                        m4FSz2N1fE.UHRdfFZU.add(ycwJX2lV);
                    }
                }
                return m4FSz2N1fE;
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    public static double[] iAaOLnv(double[] dArr, double[] dArr2) {
        double d = dArr[0];
        double d2 = dArr2[0];
        double d3 = dArr[1];
        double d4 = dArr2[1];
        double d5 = dArr[2];
        double d6 = dArr2[2];
        double d7 = dArr[3];
        double d8 = dArr2[3];
        return new double[]{(((d * d2) - (d3 * d4)) - (d5 * d6)) - (d7 * d8), ((d5 * d8) + ((d3 * d2) + (d * d4))) - (d7 * d6), (d7 * d4) + (d5 * d2) + ((d * d6) - (d3 * d8)), (d7 * d2) + (((d3 * d6) + (d * d8)) - (d5 * d4))};
    }

    public static final void oS1pctgTVU(int i, Graphics_gXUuvpNWDN gxuuvpnwdn, DataModel_dg5ilKKab dg5ilkkab, DisplayMetrics displayMetrics, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, ArrayList arrayList, boolean Ads_z, boolean z2, int[] iArr, TextView[] textViewArr) {
        ArrayList arrayList2;
        boolean z3 = false;
        int max = Math.max(0, Math.min(720, i));
        if (dg5ilkkab.VjuiSz15 && Ads_z) {
            float f = max;
            Float valueOf = Float.valueOf(f);
            boolean Ads_z4 = true;
            boolean z5 = max > 0;
            WeakReference weakReference = MotionBlurLayerManager.VjuiSz15;
            if (arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    WeakReference weakReference2 = MotionBlurLayerManager.VjuiSz15;
                    if (!hasNext) {
                        break;
                    } else if (MotionBlurLayerManager.VjuiSz15((String) it.next(), valueOf)) {
                        z3 = true;
                    }
                }
                if (!z5 || f <= TimelineKeyframeEngine.ezDzCv6) {
                    arrayList2 = arrayList;
                    Ads_z4 = z3;
                } else {
                    arrayList2 = arrayList;
                    MotionBlurLayerManager.GNJJJSAf(arrayList2, true);
                }
                if (Ads_z4) {
                    MotionBlurLayerManager.GEi5BTC();
                }
            }
        } else {
            arrayList2 = arrayList;
            MotionBlurLayerManager.Zzys6L4(max);
        }
        OoSFfuaRsz(dg5ilkkab, Ads_z, textView, displayMetrics, textView2, linearLayout, arrayList2, textView3, z2, textView4, textView5, textView6, gxuuvpnwdn, iArr, textViewArr, textView7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (r1 > 1.0d) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double[] rebHBOT7M(double[] dArr) {
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        double d4 = dArr[3];
        if (d < 0.0d) {
            d = -d;
            d2 = -d2;
            d3 = -d3;
            d4 = -d4;
        }
        double sqrt = Math.sqrt((d4 * d4) + (d3 * d3) + (d2 * d2));
        if (sqrt < 1.0E-10d) {
            return new double[]{d2 * 2.0d, d3 * 2.0d, d4 * 2.0d};
        }
        double d5 = d >= -1.0d ? 1.0d : -1.0d;
        d = d5;
        double atan2 = (Math.atan2(sqrt, d) * 2.0d) / sqrt;
        return new double[]{d2 * atan2, d3 * atan2, d4 * atan2};
    }

    public static final double[] sJLpDVHI(double d, double d2, double d3) {
        double d4;
        double d5;
        double d6;
        double d7;
        double radians = Math.toRadians(d) * 0.5d;
        double radians2 = Math.toRadians(d2) * 0.5d;
        double radians3 = Math.toRadians(d3) * 0.5d;
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double cos2 = Math.cos(radians2);
        double sin2 = Math.sin(radians2);
        double cos3 = Math.cos(radians3);
        double sin3 = Math.sin(radians3);
        double d8 = cos3 * cos2;
        double Ads_d9 = sin3 * sin2;
        double Graphics_d10 = (Ads_d9 * sin) + (d8 * cos);
        double UI_d11 = (d8 * sin) - (Ads_d9 * cos);
        double d12 = cos3 * sin2;
        double d13 = sin3 * cos2;
        double d14 = (d13 * sin) + (d12 * cos);
        double d15 = (d13 * cos) - (d12 * sin);
        double sqrt = Math.sqrt((d15 * d15) + (d14 * d14) + (UI_d11 * UI_d11) + (Graphics_d10 * Graphics_d10));
        if (sqrt > 1.0E-12d) {
            d5 = Graphics_d10 / sqrt;
            d4 = UI_d11 / sqrt;
            d7 = d14 / sqrt;
            d6 = d15 / sqrt;
        } else {
            d4 = 0.0d;
            d5 = 1.0d;
            d6 = 0.0d;
            d7 = 0.0d;
        }
        return new double[]{d5, d4, d7, d6};
    }

    public static final RVOPG4v9f w0KhwPmH4(File file) {
        M4FSz2N1fE hwGIq43;
        M4FSz2N1fE hwGIq432;
        File[] listFiles;
        if (!file.isDirectory()) {
            return null;
        }
        try {
            File file2 = new File(file, "suite.json");
            int i = 0;
            if (!file2.exists() && (listFiles = file.listFiles()) != null) {
                int i2 = 0;
                while (true) {
                    if (!(i2 < listFiles.length)) {
                        break;
                    }
                    int i3 = i2 + 1;
                    try {
                        File file3 = listFiles[i2];
                        if (file3 != null && file3.isDirectory() && new File(file3, "suite.json").exists()) {
                            file2 = new File(file3, "suite.json");
                            file = file3;
                            break;
                        }
                        i2 = i3;
                    } catch (ArrayIndexOutOfBoundsException e) {
                        throw new NoSuchElementException(e.getMessage());
                    }
                }
            }
            if (file2.exists() && file2.isFile()) {
                JSONObject jSONObject = new JSONObject(KFWzVXZUa(file2));
                RVOPG4v9f rVOPG4v9f = new RVOPG4v9f();
                rVOPG4v9f.gF9zmS4 = new ArrayList();
                rVOPG4v9f.CGCJaHsiIM = file.getAbsolutePath();
                rVOPG4v9f.UHRdfFZU = jSONObject.getString("id");
                String string = jSONObject.getString("name");
                if (SpeIa36AK.GNJJJSAf(string, "KeyflawX Ultimate 520 Pro FX Suite")) {
                    string = "520 Pro FX";
                }
                rVOPG4v9f.GKq38MfC = string;
                rVOPG4v9f.VjuiSz15 = jSONObject.optString("author", "Community Creator");
                rVOPG4v9f.c3kDDFvK3 = jSONObject.optString(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, "1.0.0");
                rVOPG4v9f.GNJJJSAf = jSONObject.optString("description", "");
                rVOPG4v9f.gF9zmS4 = new ArrayList();
                File file4 = new File(file, "effects");
                if (file4.exists() && file4.isDirectory()) {
                    JSONArray optJSONArray = jSONObject.optJSONArray("effects");
                    if (optJSONArray != null) {
                        int length = optJSONArray.length();
                        while (i < length) {
                            String optString = optJSONArray.optString(i);
                            if (optString != null) {
                                File file5 = new File(file4, optString);
                                if (file5.isDirectory() && (hwGIq432 = hwGIq43(file5)) != null) {
                                    rVOPG4v9f.gF9zmS4.add(hwGIq432);
                                }
                            }
                            i++;
                        }
                    } else {
                        File[] listFiles2 = file4.listFiles();
                        if (listFiles2 != null) {
                            int length2 = listFiles2.length;
                            while (i < length2) {
                                File file6 = listFiles2[i];
                                if (file6.isDirectory() && (hwGIq43 = hwGIq43(file6)) != null) {
                                    rVOPG4v9f.gF9zmS4.add(hwGIq43);
                                }
                                i++;
                            }
                        }
                    }
                }
                return rVOPG4v9f;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final double wMfnL4Ss(double d, double d2) {
        return (((((d - d2) % 360.0d) + 540.0d) % 360.0d) - 180.0d) + d2;
    }
}
