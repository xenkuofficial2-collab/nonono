package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.webkit.WebView;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.Ads_io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Ads_VXsn68o implements xN5HsWy5r, m32 {
    public Object AAWjF6fH;
    public Object ADIKda;
    public Object ETXmI;
    public Object LyrUgTu;
    public Object QVd7WzeM;
    public Object wZgCypW;
    public Object yzolvGg;

    public Ads_VXsn68o(PoseTrack_WS0kg wS0kg, F6ohoFf f6ohoFf) {
        f6ohoFf.getClass();
        this.ADIKda = wS0kg;
        this.AAWjF6fH = f6ohoFf;
        Integer num = wS0kg.LyrUgTu;
        if (num == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            throw null;
        }
        this.QVd7WzeM = new GIicG(f6ohoFf, num.intValue());
        this.wZgCypW = new xTCUf4aI(new GLRender_N2FX9(9, this));
    }

    public static JSONObject ADIKda(Context context, vQk05GH vqk05gh) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (((Boolean) ae.UgSSdblux.udFZ2CUi()).booleanValue()) {
                jSONObject.put("package_name", context.getPackageName());
            }
            jSONObject.put("js", vqk05gh.ADIKda);
            jSONObject.put("Ads_mf", ae.HFMOOd6dn.udFZ2CUi());
            jSONObject.put("cl", "982601081");
            jSONObject.put("rapid_rc", "dev");
            jSONObject.put("rapid_rollup", "HEAD");
            jSONObject.put("admob_module_version", 12451001);
            jSONObject.put("dynamite_local_version", ModuleDescriptor.MODULE_VERSION);
            jSONObject.put("dynamite_version", Ads_KmKHK.ul9uLJUM(context, false));
            jSONObject.put("container_version", 12451000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static List HFMOOd6dn(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    public static boolean UgSSdblux(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                UgSSdblux(file2);
            }
        }
        return file.delete();
    }

    public static synchronized void l844Z(File file) {
        synchronized (Ads_VXsn68o.class) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        return;
                    }
                    file.toString();
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    file.delete();
                }
                if (!file.mkdirs()) {
                    file.toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public wj1 AAWjF6fH() {
        UI_kt ktVar;
        UI_kt ktVar2;
        xj1 xj1Var = (xj1) this.ADIKda;
        if (xj1Var == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without a RSA SSA PKCS1 public key");
            return null;
        }
        UI_kt ktVar3 = (UI_kt) this.QVd7WzeM;
        if (ktVar3 == null || (ktVar = (UI_kt) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without prime factors");
            return null;
        }
        UI_kt ktVar4 = (UI_kt) this.AAWjF6fH;
        if (ktVar4 == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without private exponent");
            return null;
        }
        UI_kt ktVar5 = (UI_kt) this.yzolvGg;
        if (ktVar5 == null || (ktVar2 = (UI_kt) this.LyrUgTu) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without prime exponents");
            return null;
        }
        UI_kt ktVar6 = (UI_kt) this.wZgCypW;
        if (ktVar6 == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without CRT coefficient");
            return null;
        }
        BigInteger bigInteger = xj1Var.yzolvGg.whjgU;
        BigInteger bigInteger2 = xj1Var.LyrUgTu;
        BigInteger bigInteger3 = (BigInteger) ktVar3.AAWjF6fH;
        BigInteger bigInteger4 = (BigInteger) ktVar.AAWjF6fH;
        BigInteger bigInteger5 = (BigInteger) ktVar4.AAWjF6fH;
        BigInteger bigInteger6 = (BigInteger) ktVar5.AAWjF6fH;
        BigInteger bigInteger7 = (BigInteger) ktVar2.AAWjF6fH;
        BigInteger bigInteger8 = (BigInteger) ktVar6.AAWjF6fH;
        if (!bigInteger3.isProbablePrime(10)) {
            Analytics_BvM6dqV.QVd7WzeM("p Net_is not a prime");
            return null;
        }
        if (!bigInteger4.isProbablePrime(10)) {
            Analytics_BvM6dqV.QVd7WzeM("q Net_is not a prime");
            return null;
        }
        if (!bigInteger3.multiply(bigInteger4).equals(bigInteger2)) {
            Analytics_BvM6dqV.QVd7WzeM("Prime p times prime q Net_is not equal to the public key's modulus");
            return null;
        }
        BigInteger bigInteger9 = BigInteger.ONE;
        BigInteger subtract = bigInteger3.subtract(bigInteger9);
        BigInteger subtract2 = bigInteger4.subtract(bigInteger9);
        if (!bigInteger.multiply(bigInteger5).mod(subtract.divide(subtract.gcd(subtract2)).multiply(subtract2)).equals(bigInteger9)) {
            Analytics_BvM6dqV.QVd7WzeM("D Net_is invalid.");
            return null;
        }
        if (!bigInteger.multiply(bigInteger6).mod(subtract).equals(bigInteger9)) {
            Analytics_BvM6dqV.QVd7WzeM("dP Net_is invalid.");
            return null;
        }
        if (!bigInteger.multiply(bigInteger7).mod(subtract2).equals(bigInteger9)) {
            Analytics_BvM6dqV.QVd7WzeM("dQ Net_is invalid.");
            return null;
        }
        if (bigInteger4.multiply(bigInteger8).mod(bigInteger3).equals(bigInteger9)) {
            return new wj1((xj1) this.ADIKda, (UI_kt) this.QVd7WzeM, (UI_kt) this.ETXmI, (UI_kt) this.AAWjF6fH, (UI_kt) this.yzolvGg, (UI_kt) this.LyrUgTu, (UI_kt) this.wZgCypW);
        }
        Analytics_BvM6dqV.QVd7WzeM("qInv Net_is invalid.");
        return null;
    }

    public File ezDzCv6(String str, String str2) {
        File file = new File((File) this.ETXmI, str);
        file.mkdirs();
        return new File(file, str2);
    }

    public void f6rOkeW(String str) {
        File file = new File((File) this.AAWjF6fH, str);
        if (file.exists() && UgSSdblux(file)) {
            file.getPath();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        return new FffiRVf((stpJc1iok) ((J64n9) this.ADIKda).get(), (pTk0s0) ((J64n9) this.AAWjF6fH).get(), (NamvrZPeG) ((J64n9) this.QVd7WzeM).get(), (XtwijCz6z) ((J64n9) this.ETXmI).get(), (GyiDYV3) ((J64n9) this.yzolvGg).get(), (bxnM0L6) ((J64n9) this.LyrUgTu).get(), (URTwCe9Pt) ((J64n9) this.wZgCypW).get());
    }

    public h2YQEP pCMOplmOO() {
        synchronized (this.ADIKda) {
            try {
                if (((SharedPreferences) this.QVd7WzeM) == null) {
                    this.QVd7WzeM = ((Context) this.AAWjF6fH).getSharedPreferences("google_ads_flags_meta", 0);
                }
            } finally {
            }
        }
        SharedPreferences sharedPreferences = (SharedPreferences) this.QVd7WzeM;
        long j = sharedPreferences != null ? sharedPreferences.getLong("js_last_update", 0L) : 0L;
        h32.YjE2wtb2.QVd7WzeM.getClass();
        if (System.currentTimeMillis() - j < ((Long) ae.pCMOplmOO.udFZ2CUi()).longValue()) {
            return c81.AAWjF6fH;
        }
        return PoseTrack_fr1.vnhhF08tq(((UI_gj) this.ETXmI).f6rOkeW(ADIKda((Context) this.AAWjF6fH, (vQk05GH) this.yzolvGg)), new N8jPnP9z(1, this), ((Boolean) ae.yzolvGg.udFZ2CUi()).booleanValue() ? (Executor) this.wZgCypW : kq.pCMOplmOO);
    }

    @Override // defpackage.o32
    public Object ul9uLJUM() {
        Application application = (Application) ((o32) this.ADIKda).ul9uLJUM();
        return new p7(application, (gl) ((l32) this.QVd7WzeM).ul9uLJUM(), (ce280h) ((o32) this.ETXmI).ul9uLJUM(), (nh) ((MediaCodec_q20) this.yzolvGg).AAWjF6fH, (v01) this.LyrUgTu, (Ads_nv) ((o32) this.wZgCypW).ul9uLJUM());
    }

    public List whjgU() {
        return oq9Xze3p.w1oFEcp8((ixQaRVkBD) this.ADIKda, (ixQaRVkBD) this.AAWjF6fH, (ixQaRVkBD) this.QVd7WzeM, (ixQaRVkBD) this.ETXmI, (ixQaRVkBD) this.yzolvGg, (ixQaRVkBD) this.LyrUgTu, (ixQaRVkBD) this.wZgCypW);
    }

    public Ads_VXsn68o(Context context, UI_gj gjVar, vQk05GH vqk05gh, Executor executor) {
        this.ADIKda = new Object();
        this.LyrUgTu = new AtomicBoolean(false);
        this.AAWjF6fH = context.getApplicationContext();
        this.yzolvGg = vqk05gh;
        this.ETXmI = gjVar;
        this.wZgCypW = executor;
    }

    public /* synthetic */ Ads_VXsn68o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.ADIKda = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj4;
        this.yzolvGg = obj5;
        this.LyrUgTu = obj6;
        this.wZgCypW = obj7;
    }

    public Ads_VXsn68o(MediaCodec_y40 y40Var, WebView webView, String str, String str2, or0 or0Var) {
        this.ETXmI = new ArrayList();
        this.yzolvGg = new HashMap();
        this.AAWjF6fH = y40Var;
        this.QVd7WzeM = webView;
        this.wZgCypW = or0Var;
        this.LyrUgTu = str;
        this.ADIKda = str2;
    }

    public /* synthetic */ Ads_VXsn68o() {
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = null;
        this.ETXmI = null;
        this.yzolvGg = null;
        this.LyrUgTu = null;
        this.wZgCypW = null;
    }

    public Ads_VXsn68o(String str, Ads_VXsn68o vXsn68o, UI_un0 un0Var) {
        this.ETXmI = new dFMsijD(this, false);
        this.yzolvGg = new dFMsijD(this, true);
        this.LyrUgTu = new bz8BEpgZV(0);
        this.wZgCypW = new AtomicMarkableReference(null, false);
        this.ADIKda = str;
        this.AAWjF6fH = new o2Sz4x(vXsn68o);
        this.QVd7WzeM = un0Var;
    }

    public Ads_VXsn68o(ixQaRVkBD ixqarvkbd, ixQaRVkBD ixqarvkbd2, ixQaRVkBD ixqarvkbd3, ixQaRVkBD ixqarvkbd4, ixQaRVkBD ixqarvkbd5, ixQaRVkBD ixqarvkbd6, ixQaRVkBD ixqarvkbd7) {
        ixqarvkbd.getClass();
        ixqarvkbd2.getClass();
        ixqarvkbd3.getClass();
        ixqarvkbd4.getClass();
        ixqarvkbd5.getClass();
        ixqarvkbd6.getClass();
        ixqarvkbd7.getClass();
        this.ADIKda = ixqarvkbd;
        this.AAWjF6fH = ixqarvkbd2;
        this.QVd7WzeM = ixqarvkbd3;
        this.ETXmI = ixqarvkbd4;
        this.yzolvGg = ixqarvkbd5;
        this.LyrUgTu = ixqarvkbd6;
        this.wZgCypW = ixqarvkbd7;
    }
}
