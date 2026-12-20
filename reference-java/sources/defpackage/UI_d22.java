package defpackage;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.app.LocaleManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.LocaleList;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class UI_d22 {
    public static final oj0 ETXmI = new oj0(Looper.getMainLooper(), 3);
    public String HFMOOd6dn;
    public volatile String pCMOplmOO;
    public final AtomicReference f6rOkeW = new AtomicReference(null);
    public final AtomicReference whjgU = new AtomicReference(null);
    public final AtomicReference ezDzCv6 = new AtomicReference(new Bundle());
    public final AtomicBoolean ul9uLJUM = new AtomicBoolean();
    public boolean l844Z = true;
    public final Object UgSSdblux = new Object();
    public boolean ADIKda = false;
    public boolean AAWjF6fH = false;
    public final ExecutorService QVd7WzeM = Executors.newSingleThreadExecutor();

    public static final void AAWjF6fH(View view, int i) {
        String str;
        int i2;
        int i3;
        int i4;
        String str2;
        String str3;
        String str4;
        zm0 IexGxNR;
        bn0 QsFrG;
        View view2 = view;
        int[] iArr = new int[2];
        Rect rect = new Rect();
        try {
            String packageName = view2.getContext().getPackageName();
            if (view2 instanceof UI_t80) {
                view2 = ((UI_t80) view2).getChildAt(0);
            }
            if (view2 instanceof UI_I1Xq7qpV) {
                str = "NATIVE";
                i2 = 1;
            } else {
                str = "UNKNOWN";
                i2 = 0;
            }
            if (view2.getLocalVisibleRect(rect)) {
                i4 = rect.width();
                i3 = rect.height();
            } else {
                i3 = 0;
                i4 = 0;
            }
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            long vnhhF08tq = vnhhF08tq(view2);
            view2.getLocationOnScreen(iArr);
            int i5 = iArr[0];
            int i6 = iArr[1];
            String str5 = "none";
            if (!(view2 instanceof UI_zs) || (QsFrG = ((UI_zs) view2).QsFrG()) == null) {
                str2 = str;
                str3 = "none";
            } else {
                str3 = QsFrG.whjgU;
                int hashCode = view2.hashCode();
                str2 = str;
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(hashCode).length());
                sb.append(str3);
                sb.append(":");
                sb.append(hashCode);
                view2.setContentDescription(sb.toString());
            }
            if (!(view2 instanceof UI_zs) || (IexGxNR = ((UI_zs) view2).IexGxNR()) == null) {
                str4 = str2;
            } else {
                str4 = zm0.f6rOkeW(IexGxNR.whjgU);
                i2 = IexGxNR.l844Z;
                str5 = IexGxNR.JDp16;
            }
            Locale locale = Locale.US;
            String str6 = "<Ad hashCode=" + view2.hashCode() + ", package=" + packageName + ", adNetCls=" + str5 + ", gwsQueryId=" + str3 + ", format=" + str4 + ", impType=" + i2 + ", class=" + view2.getClass().getName() + ", x=" + i5 + ", y=" + i6 + ", width=" + view2.getWidth() + ", height=" + view2.getHeight() + ", vWidth=" + i4 + ", vHeight=" + i3 + ", alpha=" + vnhhF08tq + ", state=" + Integer.toString(i, 2) + ">";
            int i7 = s90.whjgU;
            s90.UgSSdblux(str6);
        } catch (Exception unused) {
            int Ads_i8 = s90.whjgU;
            s90.l844Z();
        }
    }

    public static final boolean ADIKda(Context context) {
        Window window;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && window.getDecorView() != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            window.getDecorView().getGlobalVisibleRect(rect, null);
            window.getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (rect.bottom != 0 && rect2.bottom != 0 && rect.top == rect2.top) {
                return true;
            }
        }
        return false;
    }

    public static final void BeCsUfuE(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Bundle extras = intent.getExtras() != null ? intent.getExtras() : new Bundle();
        extras.putBinder("android.support.customtabs.extra.SESSION", null);
        extras.putString("com.android.browser.application_id", context.getPackageName());
        intent.putExtras(extras);
    }

    public static final String DeqBrqJkz() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        return str2.startsWith(str) ? str2 : lwH0w.LyrUgTu(str, " ", str2, new StringBuilder(String.valueOf(str).length() + 1 + str2.length()));
    }

    public static final void ETXmI(Context context, zm0 zm0Var, da0 da0Var) {
        Analytics_xm f6rOkeW = da0Var.f6rOkeW();
        f6rOkeW.kYyJL6z("action", "can_show");
        h32 h32Var = h32.YjE2wtb2;
        UI_d22 d22Var = h32Var.ezDzCv6;
        f6rOkeW.kYyJL6z("foreground", true != HFMOOd6dn(context) ? "1" : "0");
        f6rOkeW.kYyJL6z("fg_al", true == h32Var.HFMOOd6dn.K9OlLG() ? "1" : "0");
        if (zm0Var != null) {
            List list = zm0Var.rGxYDgGQl;
            if (!list.isEmpty()) {
                f6rOkeW.kYyJL6z("ancn", (String) list.get(0));
            }
            f6rOkeW.kYyJL6z("ad_format", zm0.f6rOkeW(zm0Var.whjgU));
        }
        f6rOkeW.nccOKIk2y();
    }

    public static final boolean HFMOOd6dn(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    if (runningAppProcessInfo.importance == 100 && !keyguardManager.inKeyguardRestrictedInputMode() && (powerManager = (PowerManager) context.getSystemService("power")) != null) {
                        return !powerManager.isScreenOn();
                    }
                    return true;
                }
            }
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    public static final String HyZdy() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("Mozilla/5.0 (Linux; U; Android");
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            sb.append(" ");
            sb.append(str);
        }
        sb.append("; ");
        sb.append(Locale.getDefault());
        String str2 = Build.DEVICE;
        if (str2 != null) {
            sb.append("; ");
            sb.append(str2);
            String str3 = Build.DISPLAY;
            if (str3 != null) {
                sb.append(" Build/");
                sb.append(str3);
            }
        }
        sb.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean IexGxNR(View view) {
        Activity activity;
        View rootView = view.getRootView();
        if (rootView != null) {
            Context context = rootView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
                if (activity != null) {
                    return false;
                }
                Window window = activity.getWindow();
                WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
                return (attributes == null || (attributes.flags & 524288) == 0) ? false : true;
            }
        }
        activity = null;
        if (activity != null) {
        }
    }

    public static final int[] K9OlLG(Activity activity) {
        View findViewById;
        Window window = activity.getWindow();
        return (window == null || (findViewById = window.findViewById(R.id.content)) == null) ? new int[]{0, 0} : new int[]{findViewById.getWidth(), findViewById.getHeight()};
    }

    public static boolean LjzdkTaiR(String str, AtomicReference atomicReference, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Pattern pattern = (Pattern) atomicReference.get();
            if (pattern == null || !str2.equals(pattern.pattern())) {
                pattern = Pattern.compile(str2);
                atomicReference.set(pattern);
            }
            return pattern.matcher(str).matches();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }

    public static final int LyrUgTu(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            String concat = "Could not parse value:".concat(e.toString());
            int i = s90.whjgU;
            s90.HFMOOd6dn(concat);
            return 0;
        }
    }

    public static int O6GpiiET(int i) {
        if (i >= 5000) {
            return i;
        }
        if (i <= 0) {
            return 60000;
        }
        String LyrUgTu = x81uH1X.LyrUgTu(new StringBuilder(String.valueOf(i).length() + 86), "HTTP timeout too low: ", i, " milliseconds. Reverting to default timeout: 60000 milliseconds.");
        int i2 = s90.whjgU;
        s90.HFMOOd6dn(LyrUgTu);
        return 60000;
    }

    public static final AlertDialog.Builder QVd7WzeM(Context context) {
        jz1 jz1Var = h32.YjE2wtb2.UgSSdblux;
        return new AlertDialog.Builder(context, R.style.Theme.Material.Dialog.Alert);
    }

    public static final boolean UgSSdblux(Context context) {
        try {
            context.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        } catch (Throwable th) {
            int i = s90.whjgU;
            s90.l844Z();
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.isLiteSdk", th);
            return false;
        }
    }

    public static final int[] VqSO4Lt(Activity activity) {
        View findViewById;
        Window window = activity.getWindow();
        int[] iArr = (window == null || (findViewById = window.findViewById(R.id.content)) == null) ? new int[]{0, 0} : new int[]{findViewById.getTop(), findViewById.getBottom()};
        Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
        return new int[]{k3Var.f6rOkeW.pCMOplmOO(activity, iArr[0]), k3Var.f6rOkeW.pCMOplmOO(activity, iArr[1])};
    }

    public static final boolean ezDzCv6(Context context) {
        Object obj = vsGKLV7.f6rOkeW;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return F2hTx.f6rOkeW(context).ADIKda.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0;
    }

    public static final int f6rOkeW(View view) {
        ViewParent parent = view.getParent();
        while (true) {
            if (parent == null) {
                return 0;
            }
            if (parent instanceof ScrollView) {
                return 1;
            }
            if (parent instanceof AbsListView) {
                return 2;
            }
            if (parent instanceof HorizontalScrollView) {
                return 3;
            }
            if (parent instanceof NestedScrollView) {
                return 4;
            }
            qc qcVar = PoseTrack_tc.BmrIJMWdv;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                String str = (String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.F4epI96U);
                if (TextUtils.isEmpty(str)) {
                    continue;
                } else {
                    for (String str2 : str.split(",")) {
                        if (parent.getClass().getName().toLowerCase(Locale.ROOT).contains(str2)) {
                            return 5;
                        }
                    }
                }
            }
            parent = parent.getParent();
        }
    }

    public static pw j8bBm6Bc(Context context) {
        LocaleList systemLocales;
        LocaleList systemLocales2;
        if (Build.VERSION.SDK_INT < 33) {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            return new pw(locale.getLanguage(), locale.getCountry());
        }
        pw pwVar = new pw(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
        try {
            LocaleManager l844Z = UBymM.l844Z(context.getSystemService(UBymM.qLct9R1Ik()));
            if (l844Z != null) {
                systemLocales = l844Z.getSystemLocales();
                if (!systemLocales.isEmpty()) {
                    systemLocales2 = l844Z.getSystemLocales();
                    Locale locale2 = systemLocales2.get(0);
                    return new pw(locale2.getLanguage(), locale2.getCountry());
                }
            }
            return pwVar;
        } catch (Throwable th) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.getSystemDefaultLocale", th);
            return pwVar;
        }
    }

    public static final String jFnKp(Context context) {
        Bundle bundle;
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        try {
            bundle = F2hTx.f6rOkeW(context).whjgU(Token.CATCH, context.getPackageName()).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            s90.whjgU();
            bundle = null;
        }
        return kYyJL6z(bundle);
    }

    public static String kYyJL6z(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        String string = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
        return !TextUtils.isEmpty(string) ? (string.matches("^Ads_ca-app-pub-[0-9]{16}~[0-9]{10}$") || string.matches("^/\\d+~.+$")) ? string : "" : "";
    }

    public static final boolean l844Z(String str) {
        if (Net_jv1.ezDzCv6()) {
            qc qcVar = PoseTrack_tc.BIbGIy7Wf;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                String str2 = (String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.EAapf);
                if (!str2.isEmpty()) {
                    for (String str3 : str2.split(";")) {
                        if (str3.equals(str)) {
                            break;
                        }
                    }
                }
                String str4 = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.cW5EbA);
                if (str4.isEmpty()) {
                    return true;
                }
                for (String str5 : str4.split(";")) {
                    if (str5.equals(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static ArrayList lfEweIeJ() {
        qc qcVar = PoseTrack_tc.f6rOkeW;
        ArrayList efpUr = g5.l844Z.f6rOkeW.efpUr();
        ArrayList arrayList = new ArrayList();
        int size = efpUr.size();
        int i = 0;
        while (i < size) {
            Object obj = efpUr.get(i);
            i++;
            String str = (String) obj;
            JFQRMx l844Z = JFQRMx.l844Z(new d21(','));
            str.getClass();
            Iterator QVd7WzeM = ((s21) l844Z.ETXmI).QVd7WzeM(l844Z, str);
            while (true) {
                r21 r21Var = (r21) QVd7WzeM;
                if (r21Var.hasNext()) {
                    try {
                        arrayList.add(Long.valueOf((String) r21Var.next()));
                    } catch (NumberFormatException unused) {
                        s90.f6rOkeW("Experiment ID Net_is not a number");
                    }
                }
            }
        }
        return arrayList;
    }

    public static final String nccOKIk2y(Context context, String str) {
        Context context2;
        if (str == null) {
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pCMOplmOO)).booleanValue()) {
                return HyZdy();
            }
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.getUserAgent", new Exception("null afmaVersion"));
            str = vQk05GH.f6rOkeW().ADIKda;
        }
        String str2 = null;
        try {
            if (w91.v1apS == null) {
                w91.v1apS = new w91(6);
            }
            w91 w91Var = w91.v1apS;
            if (TextUtils.isEmpty(w91Var.AAWjF6fH)) {
                int i = mIuZtFwRG.ezDzCv6;
                try {
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } catch (PackageManager.NameNotFoundException unused) {
                    context2 = null;
                }
                w91Var.AAWjF6fH = (String) PoseTrack_fr1.nccOKIk2y(context, new Billing_n5(context2, context));
            }
            str2 = w91Var.AAWjF6fH;
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = WebSettings.getDefaultUserAgent(context);
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = HyZdy();
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xHNU6P)).booleanValue()) {
            String str3 = Build.VERSION.RELEASE;
            String str4 = Build.MODEL;
            String str5 = Build.ID;
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 10 + String.valueOf(str4).length() + 7 + String.valueOf(str5).length());
            x81uH1X.O6GpiiET(sb, "Android ", str3, "; ", str4);
            sb.append(" Build/");
            sb.append(str5);
            str2 = str2.replace("Android 10; K", sb.toString());
        }
        String LyrUgTu = lwH0w.LyrUgTu(str2, " (Mobile; ", str, new StringBuilder(String.valueOf(str2).length() + 10 + String.valueOf(str).length()));
        try {
            if (F2hTx.f6rOkeW(context).ul9uLJUM()) {
                StringBuilder sb2 = new StringBuilder(LyrUgTu.length() + 4);
                sb2.append(LyrUgTu);
                sb2.append(";aia");
                LyrUgTu = sb2.toString();
            }
        } catch (Exception e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.getUserAgent", e);
        }
        return LyrUgTu.concat(")");
    }

    public static final HashMap nxY6Wnl(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                HashSet hashSet = new HashSet();
                JSONArray optJSONArray = jSONObject.optJSONArray(next);
                if (optJSONArray != null) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        String optString = optJSONArray.optString(i);
                        if (optString != null) {
                            hashSet.add(optString);
                        }
                    }
                    hashMap.put(next, hashSet);
                }
            }
            return hashMap;
        } catch (JSONException e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.getMapOfFileNamesToKeysFromJsonString", e);
            return hashMap;
        }
    }

    public static final boolean pCMOplmOO(Context context) {
        Bundle bundle;
        try {
            try {
                bundle = F2hTx.f6rOkeW(context).whjgU(Token.CATCH, context.getPackageName()).metaData;
            } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                s90.whjgU();
                bundle = null;
            }
            String string = bundle.getString("com.google.android.gms.ads.INTEGRATION_MANAGER");
            if (TextUtils.isEmpty(kYyJL6z(bundle))) {
                return !TextUtils.isEmpty(string);
            }
            return false;
        } catch (RemoteException unused2) {
            return false;
        }
    }

    public static final boolean qLct9R1Ik(View view, PowerManager powerManager, KeyguardManager keyguardManager) {
        boolean Ads_z = h32.YjE2wtb2.ezDzCv6.l844Z || keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode() || IexGxNR(view);
        long vnhhF08tq = vnhhF08tq(view);
        if (view.getVisibility() == 0 && view.isShown() && ((powerManager == null || powerManager.isScreenOn()) && Ads_z)) {
            qc qcVar = PoseTrack_tc.owLafKR;
            g5 g5Var = g5.l844Z;
            Ads_sc scVar = g5Var.ezDzCv6;
            Ads_sc scVar2 = g5Var.ezDzCv6;
            if ((!((Boolean) scVar.f6rOkeW(qcVar)).booleanValue() || view.getLocalVisibleRect(new Rect()) || view.getGlobalVisibleRect(new Rect())) && (!((Boolean) scVar2.f6rOkeW(PoseTrack_tc.QhCrI)).booleanValue() || vnhhF08tq >= ((Integer) scVar2.f6rOkeW(PoseTrack_tc.mYDcoeFTo)).intValue())) {
                return true;
            }
        }
        return false;
    }

    public static final void rGxYDgGQl(Context context, Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Bundle bundle = new Bundle();
            intent.putExtras(bundle);
            BeCsUfuE(context, intent);
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(intent);
            String uri2 = uri.toString();
            StringBuilder sb = new StringBuilder(String.valueOf(uri2).length() + 26);
            sb.append("Opening ");
            sb.append(uri2);
            sb.append(" in a new browser.");
            String sb2 = sb.toString();
            int i = s90.whjgU;
            s90.ezDzCv6(sb2);
        } catch (ActivityNotFoundException unused) {
            int i2 = s90.whjgU;
            s90.l844Z();
        }
    }

    public static final void rj2oTU(Context context, Intent intent) {
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.V7phbl)).booleanValue()) {
            try {
                context.startActivity(intent);
                return;
            } catch (Throwable unused) {
                intent.addFlags(268435456);
                context.startActivity(intent);
                return;
            }
        }
        try {
            try {
                context.startActivity(intent);
            } catch (Throwable unused2) {
                intent.addFlags(268435456);
                context.startActivity(intent);
            }
        } catch (SecurityException e) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.startActivityWithUnknownContext", e);
        }
    }

    public static final void u7AVZt5(dFMsijD dfmsijd, Bundle bundle) {
        Intent intent = (Intent) dfmsijd.AAWjF6fH;
        if (bundle.isEmpty()) {
            return;
        }
        int i = bundle.getInt("h", -1);
        if (i >= 0) {
            if (i <= 0) {
                Analytics_hLre3N.wZgCypW("Invalid value for the initialHeightPx argument");
                return;
            } else {
                intent.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i);
                intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", 0);
            }
        }
        int i2 = bundle.getInt("cbp", -1);
        if (i2 < 0 || i2 > 2) {
            return;
        }
        if (i2 < 0 || i2 > 2) {
            Analytics_hLre3N.wZgCypW("Invalid value for the position argument");
        } else {
            intent.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", i2);
        }
    }

    public static final boolean ul9uLJUM(Context context) {
        try {
            if (EffectDef_mkhcLAB.VqSO4Lt == null) {
                EffectDef_mkhcLAB.VqSO4Lt = Boolean.valueOf(EffectDef_t4.K9OlLG() && context.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE"));
            }
            return EffectDef_mkhcLAB.VqSO4Lt.booleanValue();
        } catch (NoSuchMethodError unused) {
            return false;
        }
    }

    public static final void v1apS(Context context, Intent intent, da0 da0Var, String str) {
        qc qcVar = PoseTrack_tc.v2bbm;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (!((Boolean) scVar.f6rOkeW(qcVar)).booleanValue() || !(context instanceof gu)) {
            rj2oTU(context, intent);
            return;
        }
        try {
            Uri data = intent.getData();
            if (data == null || data.toString() == null || !data.toString().matches((String) scVar2.f6rOkeW(PoseTrack_tc.f96LEpA))) {
                rj2oTU(context, intent);
                return;
            }
            ((gu) context).f6rOkeW(intent);
            if (!((Boolean) scVar2.f6rOkeW(PoseTrack_tc.eK9rF7)).booleanValue() || da0Var == null) {
                return;
            }
            Analytics_xm f6rOkeW = da0Var.f6rOkeW();
            f6rOkeW.kYyJL6z("action", "hila");
            if (str == null) {
                str = "";
            }
            f6rOkeW.kYyJL6z("gqi", str);
            f6rOkeW.rDKpR1();
        } catch (ActivityNotFoundException e) {
            e = e;
            int i = s90.whjgU;
            s90.l844Z();
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.startActivityForResult", e);
            rj2oTU(context, intent);
        } catch (SecurityException e2) {
            e = e2;
            int i2 = s90.whjgU;
            s90.l844Z();
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.startActivityForResult", e);
            rj2oTU(context, intent);
        } catch (Exception e3) {
            int i3 = s90.whjgU;
            s90.l844Z();
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.startActivityForResult", e3);
            rj2oTU(context, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.ViewParent] */
    public static final long vnhhF08tq(View view) {
        float f;
        float f2 = Float.MAX_VALUE;
        do {
            boolean Ads_z = view instanceof View;
            f = TimelineKeyframeEngine.ezDzCv6;
            if (!Ads_z) {
                break;
            }
            View view2 = (View) view;
            f2 = Math.min(f2, view2.getAlpha());
            view = view2.getParent();
        } while (f2 > TimelineKeyframeEngine.ezDzCv6);
        if (f2 >= TimelineKeyframeEngine.ezDzCv6) {
            f = f2;
        }
        return Math.round(f * 100.0f);
    }

    public static final HashMap wZgCypW(Uri uri) {
        String encodedQuery;
        if (uri == null) {
            return null;
        }
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.kYyJL6z)).booleanValue()) {
            HashMap hashMap = new HashMap();
            for (String str : uri.getQueryParameterNames()) {
                if (!TextUtils.isEmpty(str)) {
                    hashMap.put(str, uri.getQueryParameter(str));
                }
            }
            return hashMap;
        }
        HashMap hashMap2 = new HashMap();
        if (!uri.isOpaque() && (encodedQuery = uri.getEncodedQuery()) != null) {
            int i = 0;
            while (true) {
                int indexOf = encodedQuery.indexOf(38, i);
                int length = encodedQuery.length();
                if (indexOf != -1) {
                    length = indexOf;
                }
                int indexOf2 = encodedQuery.indexOf(61, i);
                if (indexOf2 > length || indexOf2 == -1) {
                    indexOf2 = length;
                }
                hashMap2.put(Uri.decode(encodedQuery.substring(i, indexOf2)), indexOf2 == length ? "" : Uri.decode(encodedQuery.substring(indexOf2 + 1, length)));
                if (indexOf == -1) {
                    break;
                }
                i = indexOf + 1;
            }
        }
        return hashMap2;
    }

    public static final vf whjgU(Context context) {
        try {
            Object newInstance = context.getClassLoader().loadClass("com.google.android.gms.ads.internal.util.WorkManagerUtil").getDeclaredConstructor(null).newInstance(null);
            if (newInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) newInstance;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
                return queryLocalInterface instanceof vf ? (vf) queryLocalInterface : new ie(iBinder, "com.google.android.gms.ads.internal.util.IWorkManagerUtil", 4);
            }
            int i = s90.whjgU;
            s90.ul9uLJUM("Instantiated WorkManagerUtil not instance Ads_of IBinder.");
            return null;
        } catch (Exception e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("Failed to instantiate WorkManagerUtil", e);
            return null;
        }
    }

    public static final boolean yzolvGg(zm0 zm0Var) {
        return ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KZnCc)).booleanValue() && zm0Var != null && zm0Var.l844Z == 4;
    }

    public final boolean JDp16(String str) {
        return LjzdkTaiR(str, this.f6rOkeW, (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Iae6nVod2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0070, code lost:
    
        if (defpackage.pj0.VqSO4Lt() != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int Nz1TwXGk(Context context, Uri uri, Bundle bundle) {
        String Nz1TwXGk;
        if (context == null) {
            s90.f6rOkeW("Trying to open chrome custom tab on a null context");
            return 3;
        }
        int i = 2;
        if (!(context instanceof Activity)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return 2;
        }
        qc qcVar = PoseTrack_tc.TLRZkAio;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            fd fdVar = h32.YjE2wtb2.LyrUgTu;
            if (fdVar.l844Z == null) {
                kq.f6rOkeW.execute(new Net_uc(i, fdVar));
            }
            dFMsijD dfmsijd = new dFMsijD(fdVar.l844Z);
            u7AVZt5(dfmsijd, bundle);
            WorkMgr_UtE8I3HR0 whjgU = dfmsijd.whjgU();
            Intent intent2 = (Intent) whjgU.AAWjF6fH;
            if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.vBlBvCZc)).booleanValue()) {
                pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
            }
            intent2.setPackage(EffectDef_L2rF0s4.Nz1TwXGk(context));
            intent2.setData(uri);
            context.startActivity(intent2, (Bundle) whjgU.QVd7WzeM);
            return 5;
        }
        if (!((Boolean) scVar2.f6rOkeW(PoseTrack_tc.dPEvpmp)).booleanValue()) {
            Intent intent3 = new Intent("android.intent.action.VIEW");
            intent3.setData(uri);
            intent3.addFlags(268435456);
            context.startActivity(intent3);
            return 9;
        }
        gd gdVar = new gd();
        gdVar.ul9uLJUM = new UI_ktUO5n5xH(this, gdVar, bundle, context, uri);
        Activity activity = (Activity) context;
        if (gdVar.whjgU == null && (Nz1TwXGk = EffectDef_L2rF0s4.Nz1TwXGk(activity)) != null) {
            wr1 wr1Var = new wr1(gdVar);
            gdVar.ezDzCv6 = wr1Var;
            wr1Var.f6rOkeW = activity.getApplicationContext();
            Intent intent4 = new Intent("android.support.customtabs.action.CustomTabsService");
            if (!TextUtils.isEmpty(Nz1TwXGk)) {
                intent4.setPackage(Nz1TwXGk);
            }
            activity.bindService(intent4, wr1Var, 33);
        }
        return 5;
    }

    public final void YjE2wtb2(Context context) {
        if (this.AAWjF6fH) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED");
        PoseTrack_tc.f6rOkeW(context);
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WYmajH)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new ws0(1), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new ws0(1), intentFilter, 4);
        }
        this.AAWjF6fH = true;
    }

    public final void efpUr(Context context, String str, HttpURLConnection httpURLConnection, int i) {
        int O6GpiiET = O6GpiiET(i);
        String LyrUgTu = x81uH1X.LyrUgTu(new StringBuilder(String.valueOf(O6GpiiET).length() + 28), "HTTP timeout: ", O6GpiiET, " milliseconds.");
        int i2 = s90.whjgU;
        s90.UgSSdblux(LyrUgTu);
        httpURLConnection.setConnectTimeout(O6GpiiET);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout(O6GpiiET);
        if (TextUtils.isEmpty(httpURLConnection.getRequestProperty("User-Agent"))) {
            httpURLConnection.setRequestProperty("User-Agent", wDcZsq(context, str));
        }
        httpURLConnection.setUseCaches(false);
    }

    public final boolean rDKpR1(String str) {
        return LjzdkTaiR(str, this.whjgU, (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jdqpC));
    }

    public final String wDcZsq(Context context, String str) {
        qc qcVar = PoseTrack_tc.H0meak;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            if (this.pCMOplmOO != null) {
                return this.pCMOplmOO;
            }
            String nccOKIk2y = nccOKIk2y(context, str);
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.pCMOplmOO)).booleanValue() && str == null) {
                return nccOKIk2y;
            }
            this.pCMOplmOO = nccOKIk2y;
            return nccOKIk2y;
        }
        synchronized (this.UgSSdblux) {
            try {
                String str2 = this.HFMOOd6dn;
                if (str2 != null) {
                    return str2;
                }
                String nccOKIk2y2 = nccOKIk2y(context, str);
                if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.pCMOplmOO)).booleanValue() || str != null) {
                    this.HFMOOd6dn = nccOKIk2y2;
                }
                return nccOKIk2y2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void wG8XtF(Context context) {
        if (this.ADIKda) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        PoseTrack_tc.f6rOkeW(context);
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WYmajH)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.getApplicationContext().registerReceiver(new YBWyI1m(9, this), intentFilter);
        } else {
            context.getApplicationContext().registerReceiver(new YBWyI1m(9, this), intentFilter, 4);
        }
        this.ADIKda = true;
    }
}
