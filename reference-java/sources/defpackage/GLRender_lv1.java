package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.util.Log;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.Surface;
import java.Ads_io.BufferedReader;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.InputStream;
import java.Ads_io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.net.ssl.HttpsURLConnection;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class GLRender_lv1 implements zrkgli9, hykPaUvU, aeJj2uU {
    public static GLRender_lv1 yzolvGg;
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;
    public static final RuaAP LyrUgTu = new RuaAP(0);
    public static final TKHsI1 wZgCypW = new TKHsI1(2);
    public static final yCftPInf K9OlLG = new yCftPInf(-1, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);

    public GLRender_lv1(int i, byte Ads_b) {
        this.ADIKda = i;
        switch (i) {
            case 4:
                break;
            case 8:
                this.AAWjF6fH = new UI_ld9AgrP2i(7);
                this.QVd7WzeM = new UI_ld9AgrP2i(7);
                this.ETXmI = new UI_ld9AgrP2i(7);
                break;
            case 18:
                this.AAWjF6fH = new LinkedHashSet();
                this.QVd7WzeM = new LinkedHashSet();
                break;
            case 24:
                this.AAWjF6fH = new AtomicReference(EffectDef_wMIEmhTEE.ul9uLJUM);
                this.QVd7WzeM = new Object();
                break;
            case 25:
                this.AAWjF6fH = new aTQs3(8);
                break;
            case 28:
                this.AAWjF6fH = new LruCache(96);
                Collections.synchronizedSet(new HashSet());
                this.QVd7WzeM = new HashMap();
                this.ETXmI = new HashMap();
                NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                Mw1GEbyG.QVd7WzeM.efpUr(1);
                break;
            default:
                this.ETXmI = new Graphics_eUIIUBuip(11);
                break;
        }
    }

    public static void ADIKda(String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return;
        }
        MLInfer_w0AmcI.QVd7WzeM(v9PYFr2V.ETXmI(str, ": EGL error 0x", Integer.toHexString(eglGetError)));
    }

    public static final void HyZdy(Context context) {
        SharedPreferences jFnKp = jFnKp(context);
        if (jFnKp.edit().putLong("app_set_id_last_used_time", System.currentTimeMillis()).commit()) {
            return;
        }
        String valueOf = String.valueOf(context.getPackageName());
        if (valueOf.length() != 0) {
            "Failed to store app set ID last used time for App ".concat(valueOf);
        }
        throw new cu1("Failed to store the app set ID last used time.");
    }

    public static void JDp16(hCqrQxGr hcqrqxgr) {
        gmEdy1 gmedy1 = hcqrqxgr.whjgU;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        hcqrqxgr.f6rOkeW.K9OlLG();
        int i = hcqrqxgr.ezDzCv6;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
        }
        hcqrqxgr.ezDzCv6 = 0;
    }

    public static String LyrUgTu(String str, HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        Iterator it = hashMap.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String sb2 = sb.toString();
        if (sb2.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return v9PYFr2V.ETXmI(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public static final SharedPreferences jFnKp(Context context) {
        return context.getSharedPreferences("app_set_id_storage", 0);
    }

    public void AAWjF6fH(taJn3pNC3 tajn3pnc3, taJn3pNC3 tajn3pnc32, String str) {
        taJn3pNC3 wG8XtF = wG8XtF();
        if (wG8XtF != tajn3pnc32 && wG8XtF != tajn3pnc3) {
            throw new GWv0u("Nesting problem", 6);
        }
        ((ArrayList) this.QVd7WzeM).remove(r3.size() - 1);
        if (wG8XtF == tajn3pnc32) {
            nccOKIk2y();
        }
        ((StringBuilder) this.AAWjF6fH).append(str);
    }

    public void BeCsUfuE(Object obj) {
        String valueOf;
        StringBuilder sb = (StringBuilder) this.AAWjF6fH;
        if (((ArrayList) this.QVd7WzeM).isEmpty()) {
            throw new GWv0u("Nesting problem", 6);
        }
        if (obj instanceof owCtUf) {
            ((owCtUf) obj).wZgCypW(this);
            return;
        }
        if (obj instanceof Gs0LuPN) {
            ((Gs0LuPN) obj).nccOKIk2y(this);
            return;
        }
        ezDzCv6();
        if (obj == null || (obj instanceof Boolean) || obj == Gs0LuPN.whjgU) {
            sb.append(String.valueOf(obj));
            return;
        }
        if (!(obj instanceof Number)) {
            IexGxNR(obj.toString());
            return;
        }
        Number number = (Number) obj;
        double doubleValue = number.doubleValue();
        if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
            Analytics_hLre3N.ul9uLJUM(doubleValue);
            return;
        }
        if ((number instanceof Double) && Double.doubleToRawLongBits(number.doubleValue()) == Long.MIN_VALUE) {
            valueOf = "-0";
        } else {
            long longValue = number.longValue();
            valueOf = doubleValue == ((double) longValue) ? String.valueOf(longValue) : number.toString();
        }
        sb.append(valueOf);
    }

    public boolean ETXmI(MKA2OqNGg mKA2OqNGg) {
        return !(mKA2OqNGg.wZgCypW == null) && (((FlDeH) ((UI_ld9AgrP2i) this.AAWjF6fH).AAWjF6fH).contains(mKA2OqNGg) || ((FlDeH) ((UI_ld9AgrP2i) this.QVd7WzeM).AAWjF6fH).contains(mKA2OqNGg));
    }

    @Override // defpackage.hykPaUvU
    public Float HFMOOd6dn(String str, PiPCnBQ piPCnBQ) {
        Timeline_CIEeezFy cIEeezFy = ((Model3D_eCfmV) this.ETXmI).f6rOkeW;
        str.getClass();
        piPCnBQ.getClass();
        switch (uHbwAgqWP.f6rOkeW[piPCnBQ.ordinal()]) {
            case 1:
                if (((Integer) cIEeezFy.whjgU.get(str)) != null) {
                    return Float.valueOf(r1.intValue());
                }
                return null;
            case 2:
                if (((Integer) cIEeezFy.ezDzCv6.get(str)) != null) {
                    return Float.valueOf(r1.intValue());
                }
                return null;
            case 3:
                if (((Integer) cIEeezFy.l844Z.get(str)) != null) {
                    return Float.valueOf(r1.intValue());
                }
                return null;
            case 4:
                if (((Integer) cIEeezFy.ul9uLJUM.get(str)) != null) {
                    return Float.valueOf(r1.intValue());
                }
                return null;
            case 5:
                if (((Integer) cIEeezFy.pCMOplmOO.get(str)) != null) {
                    return Float.valueOf(r1.intValue());
                }
                return null;
            case 6:
                if (((Integer) cIEeezFy.ADIKda.get(str)) != null) {
                    return Float.valueOf(r1.intValue());
                }
                return null;
            case 7:
                if (((Integer) cIEeezFy.UgSSdblux.get(str)) != null) {
                    return Float.valueOf(r1.intValue());
                }
                return null;
            case 8:
                if (((Integer) cIEeezFy.HFMOOd6dn.get(str)) != null) {
                    return Float.valueOf(r1.intValue());
                }
                return null;
            case 9:
                return (Float) cIEeezFy.ETXmI.get(str);
            case 10:
                return (Float) cIEeezFy.AAWjF6fH.get(str);
            case 11:
                return (Float) cIEeezFy.QVd7WzeM.get(str);
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }

    public void IexGxNR(String str) {
        StringBuilder sb = (StringBuilder) this.AAWjF6fH;
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\f') {
                sb.append("\\f");
            } else if (charAt == '\r') {
                sb.append("\\r");
            } else if (charAt != '\"' && charAt != '/' && charAt != '\\') {
                switch (charAt) {
                    case '\Ads_b':
                        sb.append("\\Ads_b");
                        break;
                    case '\t':
                        sb.append("\\t");
                        break;
                    case '\n':
                        sb.append("\\n");
                        break;
                    default:
                        if (charAt <= 31) {
                            sb.append("\\u");
                            EffectDef_ahYTF0COw.u7AVZt5(16);
                            String num = Integer.toString(charAt, 16);
                            num.getClass();
                            sb.append(FrFCZD.RJNeFuOXC(4, num));
                            break;
                        } else {
                            sb.append(charAt);
                            break;
                        }
                }
            } else {
                sb.append('\\');
                sb.append(charAt);
            }
        }
        sb.append('\"');
    }

    public void K9OlLG(TinHsmT tinHsmT, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = (HashMap) this.AAWjF6fH;
        d9qiD d9qid = new d9qiD(byteArrayOutputStream, hashMap, (HashMap) this.QVd7WzeM, (L8xKr52) this.ETXmI);
        L8xKr52 l8xKr52 = (L8xKr52) hashMap.get(TinHsmT.class);
        if (l8xKr52 != null) {
            l8xKr52.f6rOkeW(tinHsmT, d9qid);
        } else {
            throw new ATHxjl("No encoder for " + TinHsmT.class);
        }
    }

    public boolean LjzdkTaiR() {
        return !(((FlDeH) ((UI_ld9AgrP2i) this.AAWjF6fH).AAWjF6fH).isEmpty() && ((FlDeH) ((UI_ld9AgrP2i) this.ETXmI).AAWjF6fH).isEmpty() && ((FlDeH) ((UI_ld9AgrP2i) this.QVd7WzeM).AAWjF6fH).isEmpty());
    }

    public void Nz1TwXGk(String str) {
        if (str != null) {
            this.AAWjF6fH = str;
        } else {
            Analytics_hLre3N.HFMOOd6dn("Null backendName");
        }
    }

    public StackTraceElement O6GpiiET(int i, Throwable th) {
        try {
            return (StackTraceElement) ((Method) this.QVd7WzeM).invoke(this.AAWjF6fH, th, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e2.getCause());
            }
            if (e2.getCause() instanceof Error) {
                throw ((Error) e2.getCause());
            }
            MLInfer_w0AmcI.wZgCypW(e2.getCause());
            return null;
        }
    }

    @Override // defpackage.hykPaUvU
    public List QVd7WzeM(String str) {
        str.getClass();
        return ((hykPaUvU) this.AAWjF6fH).QVd7WzeM(str);
    }

    @Override // defpackage.hykPaUvU
    public List UgSSdblux(String str, String str2) {
        str.getClass();
        str2.getClass();
        Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.ETXmI;
        return str.equals(ecfmv.whjgU) ? ecfmv.DVehOvVpO(str2) : ((hykPaUvU) this.QVd7WzeM).UgSSdblux(str, str2);
    }

    public K6fzuJ VqSO4Lt() {
        HttpsURLConnection httpsURLConnection;
        UI_un0.yzolvGg();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String LyrUgTu2 = LyrUgTu((String) this.AAWjF6fH, (HashMap) this.QVd7WzeM);
            Log.isLoggable("FirebaseCrashlytics", 2);
            httpsURLConnection = (HttpsURLConnection) new URL(LyrUgTu2).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.ETXmI).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[8192];
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int read = bufferedReader.read(cArr);
                            if (read == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, read);
                        }
                        sb = sb2.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new K6fzuJ(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public void YjE2wtb2(uWFZd8 uwfzd8) {
        tGY8xWH tgy8xwh = (tGY8xWH) this.ETXmI;
        if (tgy8xwh != null) {
            tgy8xwh.run();
        }
        tGY8xWH tgy8xwh2 = new tGY8xWH((jS1gP9Y) this.AAWjF6fH, uwfzd8);
        this.ETXmI = tgy8xwh2;
        ((Handler) this.QVd7WzeM).postAtFrontOfQueue(tgy8xwh2);
    }

    public void efpUr(taJn3pNC3 tajn3pnc3, String str) {
        StringBuilder sb = (StringBuilder) this.AAWjF6fH;
        ArrayList arrayList = (ArrayList) this.QVd7WzeM;
        if (arrayList.isEmpty() && sb.length() > 0) {
            throw new GWv0u("Nesting problem: multiple top-level roots", 6);
        }
        ezDzCv6();
        arrayList.add(tajn3pnc3);
        sb.append(str);
    }

    public void ezDzCv6() {
        StringBuilder sb = (StringBuilder) this.AAWjF6fH;
        ArrayList arrayList = (ArrayList) this.QVd7WzeM;
        if (arrayList.isEmpty()) {
            return;
        }
        int ordinal = wG8XtF().ordinal();
        if (ordinal == 0) {
            arrayList.set(arrayList.size() - 1, taJn3pNC3.AAWjF6fH);
            nccOKIk2y();
        } else if (ordinal == 1) {
            sb.append(',');
            nccOKIk2y();
        } else if (ordinal != 3) {
            if (ordinal != 5) {
                throw new GWv0u("Nesting problem", 6);
            }
        } else {
            sb.append(((String) this.ETXmI) == null ? ":" : ": ");
            arrayList.set(arrayList.size() - 1, taJn3pNC3.yzolvGg);
        }
    }

    @Override // defpackage.hykPaUvU
    public Float f6rOkeW(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return ((hykPaUvU) this.AAWjF6fH).f6rOkeW(str, str2, str3);
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        switch (this.ADIKda) {
            case 22:
                return new UI_un0(13, (Context) ((fEPHY8l) this.AAWjF6fH).get(), (pcD6QGD1) ((fEPHY8l) this.QVd7WzeM).get(), (B3etKRo4Q) ((QU1NFV) this.ETXmI).get());
            default:
                long AAWjF6fH = PoseTrack_Ws70Ncn.AAWjF6fH();
                if (AAWjF6fH == gjPy5.f6rOkeW) {
                    return this.ETXmI;
                }
                ii4P44R ii4p44r = (ii4P44R) ((AtomicReference) this.AAWjF6fH).get();
                int f6rOkeW = ii4p44r.f6rOkeW(AAWjF6fH);
                if (f6rOkeW >= 0) {
                    return ii4p44r.ezDzCv6[f6rOkeW];
                }
                return null;
        }
    }

    public void j8bBm6Bc(Object obj) {
        long AAWjF6fH = PoseTrack_Ws70Ncn.AAWjF6fH();
        if (AAWjF6fH == gjPy5.f6rOkeW) {
            this.ETXmI = obj;
            return;
        }
        synchronized (this.QVd7WzeM) {
            ii4P44R ii4p44r = (ii4P44R) ((AtomicReference) this.AAWjF6fH).get();
            int f6rOkeW = ii4p44r.f6rOkeW(AAWjF6fH);
            if (f6rOkeW < 0) {
                ((AtomicReference) this.AAWjF6fH).set(ii4p44r.whjgU(AAWjF6fH, obj));
            } else {
                ii4p44r.ezDzCv6[f6rOkeW] = obj;
            }
        }
    }

    public boolean kYyJL6z() {
        if (((de0C1i) this.AAWjF6fH).getValue() != this.ETXmI) {
            return true;
        }
        GLRender_lv1 lv1Var = (GLRender_lv1) this.QVd7WzeM;
        return lv1Var != null && lv1Var.kYyJL6z();
    }

    @Override // defpackage.hykPaUvU
    public List l844Z(String str, hdYbi hdybi) {
        str.getClass();
        hdybi.getClass();
        return UgSSdblux(str, hdybi.ADIKda);
    }

    public void lfEweIeJ(Set set) {
        HashMap hashMap = (HashMap) this.ETXmI;
        Set keySet = hashMap.keySet();
        keySet.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (!set.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Object remove = hashMap.remove((String) obj2);
            remove.getClass();
            JDp16((hCqrQxGr) remove);
        }
    }

    public void nccOKIk2y() {
        StringBuilder sb = (StringBuilder) this.AAWjF6fH;
        String str = (String) this.ETXmI;
        if (str == null) {
            return;
        }
        sb.append('\n');
        int size = ((ArrayList) this.QVd7WzeM).size();
        for (int i = 0; i < size; i++) {
            sb.append(str);
        }
    }

    public nq7dCf pCMOplmOO() {
        String str = ((String) this.AAWjF6fH) == null ? " backendName" : "";
        if (((lQsc9bML5) this.ETXmI) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new nq7dCf((String) this.AAWjF6fH, (byte[]) this.QVd7WzeM, (lQsc9bML5) this.ETXmI);
        }
        Analytics_xd5R7wH.UgSSdblux("Missing required properties:".concat(str));
        return null;
    }

    public A92Mc qLct9R1Ik() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((Graphics_eUIIUBuip) this.ETXmI)) {
            try {
                A92Mc a92Mc = (A92Mc) this.QVd7WzeM;
                if (a92Mc != null && localeList == ((LocaleList) this.AAWjF6fH)) {
                    return a92Mc;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new eW4MH2i(localeList.get(i)));
                }
                A92Mc a92Mc2 = new A92Mc(arrayList);
                this.AAWjF6fH = localeList;
                this.QVd7WzeM = a92Mc2;
                return a92Mc2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void rDKpR1(boolean Ads_z) {
        if (!EffectDef_kpF3wsvz.efpUr((EGLDisplay) this.AAWjF6fH, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = (EGLDisplay) this.AAWjF6fH;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext((EGLDisplay) this.AAWjF6fH, (EGLContext) this.QVd7WzeM);
            EGL14.eglReleaseThread();
            if (Ads_z) {
                EGL14.eglTerminate((EGLDisplay) this.AAWjF6fH);
            }
        }
        EGLDisplay eGLDisplay2 = EGL14.EGL_NO_DISPLAY;
        eGLDisplay2.getClass();
        this.AAWjF6fH = eGLDisplay2;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        eGLContext.getClass();
        this.QVd7WzeM = eGLContext;
        this.ETXmI = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v5, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r14v5, types: [Graphics_gSRIzyH7, java.lang.Runnable] */
    public Typeface rGxYDgGQl(int i, int i2, UI_gvdXcGa4 gvdxcga4) {
        UI_gvdXcGa4 gvdxcga42;
        UI_gvdXcGa4 gvdxcga43;
        int resourceId = ((TypedArray) this.QVd7WzeM).getResourceId(i, 0);
        Typeface typeface = null;
        if (resourceId != 0) {
            if (((TypedValue) this.ETXmI) == null) {
                this.ETXmI = new TypedValue();
            }
            Context context = (Context) this.AAWjF6fH;
            TypedValue typedValue = (TypedValue) this.ETXmI;
            ThreadLocal threadLocal = PierVUA2.f6rOkeW;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") Net_is not a Font: " + typedValue);
                }
                String charSequence2 = charSequence.toString();
                if (!charSequence2.startsWith("res/")) {
                    gvdxcga4.f6rOkeW(-3);
                    return null;
                }
                int i3 = typedValue.assetCookie;
                aTQs3 atqs3 = cog5hp36.whjgU;
                Typeface typeface2 = (Typeface) atqs3.f6rOkeW(cog5hp36.whjgU(resources, resourceId, charSequence2, i3, i2));
                int i4 = 23;
                if (typeface2 != null) {
                    new Handler(Looper.getMainLooper()).post(new Graphics_gSRIzyH7(gvdxcga4, i4, typeface2));
                    return typeface2;
                }
                try {
                } catch (IOException | XmlPullParserException unused) {
                    gvdxcga42 = gvdxcga4;
                }
                try {
                    if (charSequence2.toLowerCase().endsWith(".xml")) {
                        PO8ff jFnKp = EffectDef_r20.jFnKp(resources.getXml(resourceId), resources);
                        if (jFnKp == null) {
                            gvdxcga4.f6rOkeW(-3);
                            gvdxcga4 = gvdxcga4;
                        } else {
                            typeface = cog5hp36.f6rOkeW(context, jFnKp, resources, resourceId, charSequence2, typedValue.assetCookie, i2, gvdxcga4, true);
                            gvdxcga4 = gvdxcga4;
                        }
                    } else {
                        int i5 = typedValue.assetCookie;
                        Typeface LyrUgTu2 = cog5hp36.f6rOkeW.LyrUgTu(context, resources, resourceId, charSequence2);
                        if (LyrUgTu2 != null) {
                            atqs3.whjgU(cog5hp36.whjgU(resources, resourceId, charSequence2, i5, i2), LyrUgTu2);
                        }
                        if (LyrUgTu2 != null) {
                            ?? handler = new Handler(Looper.getMainLooper());
                            ?? gsrizyh7 = new Graphics_gSRIzyH7(gvdxcga4, i4, LyrUgTu2);
                            handler.post(gsrizyh7);
                            gvdxcga43 = gsrizyh7;
                        } else {
                            gvdxcga4.f6rOkeW(-3);
                            gvdxcga43 = gvdxcga4;
                        }
                        typeface = LyrUgTu2;
                        gvdxcga4 = gvdxcga43;
                    }
                    return typeface;
                } catch (IOException | XmlPullParserException unused2) {
                    gvdxcga42.f6rOkeW(-3);
                    return typeface;
                }
            }
        }
        return null;
    }

    public Drawable rj2oTU(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.QVd7WzeM;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : Timeline_an1.lfEweIeJ((Context) this.AAWjF6fH, resourceId);
    }

    public String toString() {
        switch (this.ADIKda) {
            case 13:
                StringBuilder sb = (StringBuilder) this.AAWjF6fH;
                return sb.length() == 0 ? "" : sb.toString();
            default:
                return super.toString();
        }
    }

    public void u7AVZt5(EGLSurface eGLSurface) {
        eGLSurface.getClass();
        if (EGL14.eglMakeCurrent((EGLDisplay) this.AAWjF6fH, eGLSurface, eGLSurface, (EGLContext) this.QVd7WzeM)) {
            return;
        }
        MLInfer_w0AmcI.QVd7WzeM("eglMakeCurrent failed");
    }

    @Override // defpackage.zrkgli9
    public w42 ul9uLJUM() {
        pvwaZB pvwazb = new pvwaZB();
        ((ExecutorService) this.ETXmI).execute(new c51(this, 0, pvwazb));
        return pvwazb.f6rOkeW;
    }

    public void v1apS(String str, String str2) {
        ((HashMap) this.ETXmI).put(str, str2);
    }

    public void wDcZsq() {
        ((TypedArray) this.QVd7WzeM).recycle();
    }

    public taJn3pNC3 wG8XtF() {
        ArrayList arrayList = (ArrayList) this.QVd7WzeM;
        if (arrayList.isEmpty()) {
            throw new GWv0u("Nesting problem", 6);
        }
        Object obj = arrayList.get(arrayList.size() - 1);
        obj.getClass();
        return (taJn3pNC3) obj;
    }

    public EGLSurface wZgCypW(Surface surface) {
        surface.getClass();
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface((EGLDisplay) this.AAWjF6fH, (EGLConfig) this.ETXmI, surface, new int[]{12344}, 0);
        ADIKda("eglCreateWindowSurface");
        if (eglCreateWindowSurface != null) {
            return eglCreateWindowSurface;
        }
        Analytics_xd5R7wH.UgSSdblux("eglCreateWindowSurface returned null");
        return null;
    }

    public void whjgU(MKA2OqNGg mKA2OqNGg, bWIIBM bwiibm) {
        UI_ld9AgrP2i ld9agrp2i = (UI_ld9AgrP2i) this.AAWjF6fH;
        UI_ld9AgrP2i ld9agrp2i2 = (UI_ld9AgrP2i) this.QVd7WzeM;
        UI_ld9AgrP2i ld9agrp2i3 = (UI_ld9AgrP2i) this.ETXmI;
        int ordinal = bwiibm.ordinal();
        if (ordinal == 0) {
            ld9agrp2i.HFMOOd6dn(mKA2OqNGg);
            ld9agrp2i3.HFMOOd6dn(mKA2OqNGg);
            return;
        }
        if (ordinal == 1) {
            ld9agrp2i2.HFMOOd6dn(mKA2OqNGg);
            ld9agrp2i3.HFMOOd6dn(mKA2OqNGg);
            return;
        }
        if (ordinal == 2) {
            if (mKA2OqNGg.wZgCypW != null) {
                ld9agrp2i3.HFMOOd6dn(mKA2OqNGg);
                return;
            } else {
                ld9agrp2i.HFMOOd6dn(mKA2OqNGg);
                return;
            }
        }
        if (ordinal != 3) {
            Analytics_hLre3N.ADIKda();
        } else if (mKA2OqNGg.wZgCypW != null) {
            ld9agrp2i3.HFMOOd6dn(mKA2OqNGg);
        } else {
            ld9agrp2i2.HFMOOd6dn(mKA2OqNGg);
        }
    }

    public EGLSurface yzolvGg(int i, int i2) {
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface((EGLDisplay) this.AAWjF6fH, (EGLConfig) this.ETXmI, new int[]{12375, i, 12374, i2, 12344}, 0);
        ADIKda("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface != null) {
            return eglCreatePbufferSurface;
        }
        Analytics_xd5R7wH.UgSSdblux("eglCreatePbufferSurface returned null");
        return null;
    }

    public GLRender_lv1(Context context) {
        this.ADIKda = 0;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.QVd7WzeM = newSingleThreadScheduledExecutor;
        this.ETXmI = Executors.newSingleThreadExecutor();
        this.AAWjF6fH = context;
        newSingleThreadScheduledExecutor.scheduleAtFixedRate(new Net_rs0(13, this), 0L, 86400L, TimeUnit.SECONDS);
    }

    public GLRender_lv1(int i) {
        this.ADIKda = 13;
        this.AAWjF6fH = new StringBuilder();
        this.QVd7WzeM = new ArrayList();
        this.ETXmI = i > 0 ? T2AXuk0.nxY6Wnl(i, " ") : null;
    }

    public GLRender_lv1(AW1fgN aW1fgN, OeH2scV0n oeH2scV0n) {
        this.ADIKda = 2;
        this.AAWjF6fH = aW1fgN;
        this.QVd7WzeM = oeH2scV0n;
        this.ETXmI = new HashMap();
    }

    public GLRender_lv1(boolean Ads_z) {
        int[] iArr;
        this.ADIKda = 10;
        EGLDisplay eGLDisplay = EGL14.EGL_NO_DISPLAY;
        eGLDisplay.getClass();
        this.AAWjF6fH = eGLDisplay;
        EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
        eGLContext.getClass();
        this.QVd7WzeM = eGLContext;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        eglGetDisplay.getClass();
        this.AAWjF6fH = eglGetDisplay;
        if (!eglGetDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            int[] iArr2 = new int[2];
            if (EGL14.eglInitialize((EGLDisplay) this.AAWjF6fH, iArr2, 0, iArr2, 1)) {
                if (Ads_z) {
                    iArr = new int[]{12610, 1};
                } else {
                    iArr = new int[]{12339, 1};
                }
                FloatBuffer floatBuffer = GLRender_yePm35I.f6rOkeW;
                MediaCodec_khwFzL whjgU = GLRender_yePm35I.whjgU((EGLDisplay) this.AAWjF6fH, iArr);
                if (whjgU != null) {
                    this.ETXmI = (EGLConfig) whjgU.AAWjF6fH;
                    this.QVd7WzeM = (EGLContext) whjgU.QVd7WzeM;
                    ADIKda("eglCreateContext");
                    return;
                }
                MLInfer_w0AmcI.QVd7WzeM("unable to find a suitable EGL config/context");
                throw null;
            }
            EGLDisplay eGLDisplay2 = EGL14.EGL_NO_DISPLAY;
            eGLDisplay2.getClass();
            this.AAWjF6fH = eGLDisplay2;
            MLInfer_w0AmcI.QVd7WzeM("unable to initialize EGL14");
            throw null;
        }
        Analytics_xd5R7wH.UgSSdblux("unable to get EGL14 display");
        throw null;
    }

    public GLRender_lv1(zSahf zsahf) {
        this.ADIKda = 23;
        this.AAWjF6fH = new jS1gP9Y(zsahf, true);
        this.QVd7WzeM = new Handler(Looper.getMainLooper());
    }

    public GLRender_lv1(String str, HashMap hashMap) {
        this.ADIKda = 12;
        this.AAWjF6fH = str;
        this.QVd7WzeM = hashMap;
        this.ETXmI = new HashMap();
    }

    public /* synthetic */ GLRender_lv1(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    public GLRender_lv1(Ads_VXsn68o vXsn68o) {
        this.ADIKda = 1;
        this.QVd7WzeM = null;
        this.ETXmI = null;
        this.AAWjF6fH = vXsn68o;
    }

    public GLRender_lv1(Context context, TypedArray typedArray) {
        this.ADIKda = 26;
        this.AAWjF6fH = context;
        this.QVd7WzeM = typedArray;
    }

    public GLRender_lv1(float[] fArr, boolean[] zArr, HxsXtpw4 hxsXtpw4, PoseTrack_BwRocq bwRocq) {
        this.ADIKda = 21;
        this.AAWjF6fH = fArr;
        this.QVd7WzeM = zArr;
        this.ETXmI = bwRocq;
    }

    public GLRender_lv1(QgHYEH qgHYEH, GLRender_lv1 lv1Var) {
        this.ADIKda = 27;
        this.AAWjF6fH = qgHYEH;
        this.QVd7WzeM = lv1Var;
        this.ETXmI = qgHYEH.getValue();
    }

    public GLRender_lv1(hykPaUvU hykpauvu, Model3D_eCfmV ecfmv) {
        this.ADIKda = 9;
        this.QVd7WzeM = hykpauvu;
        this.ETXmI = ecfmv;
        this.AAWjF6fH = hykpauvu;
    }
}
