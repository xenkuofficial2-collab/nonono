package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.ConditionVariable;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class js0 implements t21, h30 {
    public static final js0 AAWjF6fH = new js0();
    public Context ADIKda;

    public /* synthetic */ js0(Context context) {
        this.ADIKda = context;
    }

    public PackageInfo ezDzCv6(int i, String str) {
        return this.ADIKda.getPackageManager().getPackageInfo(str, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x014c, code lost:
    
        if (new org.json.JSONObject(UI_r6.getString("app_settings_json", "{}")).optBoolean("local_flags_enabled") != false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007e A[Catch: all -> 0x005c, TryCatch #9 {all -> 0x005c, blocks: (B:22:0x004f, B:27:0x006d, B:29:0x0071, B:31:0x007e, B:32:0x0088, B:34:0x008e, B:36:0x009e, B:38:0x00b5, B:42:0x00c3, B:44:0x00c7, B:46:0x00d7, B:48:0x00ee, B:50:0x00f7, B:53:0x014e, B:56:0x015e, B:58:0x0162, B:59:0x016d, B:61:0x0173, B:63:0x0181, B:64:0x0188, B:66:0x0196, B:68:0x019a, B:69:0x019d, B:75:0x01a1, B:78:0x01c1, B:81:0x01cd, B:82:0x01d0, B:71:0x01d1, B:85:0x0169, B:86:0x0108, B:88:0x0116, B:90:0x011e, B:93:0x013e, B:95:0x0141, B:101:0x0152, B:102:0x0155, B:104:0x0078, B:107:0x0055, B:109:0x0062, B:92:0x0122), top: B:21:0x004f, outer: #4, inners: #1, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e A[Catch: all -> 0x005c, TryCatch #9 {all -> 0x005c, blocks: (B:22:0x004f, B:27:0x006d, B:29:0x0071, B:31:0x007e, B:32:0x0088, B:34:0x008e, B:36:0x009e, B:38:0x00b5, B:42:0x00c3, B:44:0x00c7, B:46:0x00d7, B:48:0x00ee, B:50:0x00f7, B:53:0x014e, B:56:0x015e, B:58:0x0162, B:59:0x016d, B:61:0x0173, B:63:0x0181, B:64:0x0188, B:66:0x0196, B:68:0x019a, B:69:0x019d, B:75:0x01a1, B:78:0x01c1, B:81:0x01cd, B:82:0x01d0, B:71:0x01d1, B:85:0x0169, B:86:0x0108, B:88:0x0116, B:90:0x011e, B:93:0x013e, B:95:0x0141, B:101:0x0152, B:102:0x0155, B:104:0x0078, B:107:0x0055, B:109:0x0062, B:92:0x0122), top: B:21:0x004f, outer: #4, inners: #1, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7 A[Catch: all -> 0x005c, TryCatch #9 {all -> 0x005c, blocks: (B:22:0x004f, B:27:0x006d, B:29:0x0071, B:31:0x007e, B:32:0x0088, B:34:0x008e, B:36:0x009e, B:38:0x00b5, B:42:0x00c3, B:44:0x00c7, B:46:0x00d7, B:48:0x00ee, B:50:0x00f7, B:53:0x014e, B:56:0x015e, B:58:0x0162, B:59:0x016d, B:61:0x0173, B:63:0x0181, B:64:0x0188, B:66:0x0196, B:68:0x019a, B:69:0x019d, B:75:0x01a1, B:78:0x01c1, B:81:0x01cd, B:82:0x01d0, B:71:0x01d1, B:85:0x0169, B:86:0x0108, B:88:0x0116, B:90:0x011e, B:93:0x013e, B:95:0x0141, B:101:0x0152, B:102:0x0155, B:104:0x0078, B:107:0x0055, B:109:0x0062, B:92:0x0122), top: B:21:0x004f, outer: #4, inners: #1, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0158 A[Catch: all -> 0x0018, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0018, blocks: (B:6:0x0012, B:8:0x0016, B:11:0x001b, B:13:0x0020, B:14:0x0022, B:16:0x0034, B:17:0x0038, B:19:0x003a, B:39:0x00b9, B:40:0x00bd, B:41:0x00c0, B:49:0x00f2, B:55:0x0158, B:72:0x01d3, B:73:0x01da, B:116:0x01dc, B:117:0x01e3, B:22:0x004f, B:27:0x006d, B:29:0x0071, B:31:0x007e, B:32:0x0088, B:34:0x008e, B:36:0x009e, B:38:0x00b5, B:42:0x00c3, B:44:0x00c7, B:46:0x00d7, B:48:0x00ee, B:50:0x00f7, B:53:0x014e, B:56:0x015e, B:58:0x0162, B:59:0x016d, B:61:0x0173, B:63:0x0181, B:64:0x0188, B:66:0x0196, B:68:0x019a, B:69:0x019d, B:75:0x01a1, B:78:0x01c1, B:81:0x01cd, B:82:0x01d0, B:71:0x01d1, B:85:0x0169, B:86:0x0108, B:88:0x0116, B:90:0x011e, B:93:0x013e, B:95:0x0141, B:101:0x0152, B:102:0x0155, B:104:0x0078, B:107:0x0055, B:109:0x0062), top: B:5:0x0012, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015e A[Catch: all -> 0x005c, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x005c, blocks: (B:22:0x004f, B:27:0x006d, B:29:0x0071, B:31:0x007e, B:32:0x0088, B:34:0x008e, B:36:0x009e, B:38:0x00b5, B:42:0x00c3, B:44:0x00c7, B:46:0x00d7, B:48:0x00ee, B:50:0x00f7, B:53:0x014e, B:56:0x015e, B:58:0x0162, B:59:0x016d, B:61:0x0173, B:63:0x0181, B:64:0x0188, B:66:0x0196, B:68:0x019a, B:69:0x019d, B:75:0x01a1, B:78:0x01c1, B:81:0x01cd, B:82:0x01d0, B:71:0x01d1, B:85:0x0169, B:86:0x0108, B:88:0x0116, B:90:0x011e, B:93:0x013e, B:95:0x0141, B:101:0x0152, B:102:0x0155, B:104:0x0078, B:107:0x0055, B:109:0x0062, B:92:0x0122), top: B:21:0x004f, outer: #4, inners: #1, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0108 A[Catch: all -> 0x005c, TryCatch #9 {all -> 0x005c, blocks: (B:22:0x004f, B:27:0x006d, B:29:0x0071, B:31:0x007e, B:32:0x0088, B:34:0x008e, B:36:0x009e, B:38:0x00b5, B:42:0x00c3, B:44:0x00c7, B:46:0x00d7, B:48:0x00ee, B:50:0x00f7, B:53:0x014e, B:56:0x015e, B:58:0x0162, B:59:0x016d, B:61:0x0173, B:63:0x0181, B:64:0x0188, B:66:0x0196, B:68:0x019a, B:69:0x019d, B:75:0x01a1, B:78:0x01c1, B:81:0x01cd, B:82:0x01d0, B:71:0x01d1, B:85:0x0169, B:86:0x0108, B:88:0x0116, B:90:0x011e, B:93:0x013e, B:95:0x0141, B:101:0x0152, B:102:0x0155, B:104:0x0078, B:107:0x0055, B:109:0x0062, B:92:0x0122), top: B:21:0x004f, outer: #4, inners: #1, #5, #7 }] */
    @Override // defpackage.t21
    /* renamed from: f6rOkeW */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo308f6rOkeW() {
        Context context;
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        SharedPreferences sharedPreferences3;
        ConditionVariable conditionVariable;
        qc qcVar = PoseTrack_tc.f6rOkeW;
        Ads_sc scVar = g5.l844Z.ezDzCv6;
        Context context2 = this.ADIKda;
        if (!scVar.ezDzCv6) {
            synchronized (scVar.f6rOkeW) {
                try {
                    if (scVar.ezDzCv6) {
                        return null;
                    }
                    if (!scVar.ul9uLJUM) {
                        scVar.ul9uLJUM = true;
                    }
                    scVar.ADIKda = TextUtils.equals(context2.getPackageName(), "com.google.android.gms");
                    if (context2.getApplicationContext() != null) {
                        context2 = context2.getApplicationContext();
                    }
                    scVar.HFMOOd6dn = context2;
                    try {
                        scVar.UgSSdblux = F2hTx.f6rOkeW(context2).whjgU(Token.CATCH, scVar.HFMOOd6dn.getPackageName()).metaData;
                    } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                    }
                    try {
                        Context context3 = scVar.HFMOOd6dn;
                        if (context3 == null) {
                            context3 = null;
                        } else {
                            try {
                                context = context3.createPackageContext("com.google.android.gms", 0);
                            } catch (PackageManager.NameNotFoundException unused2) {
                                context = null;
                            }
                            if (context != null || (context = context3.getApplicationContext()) != null) {
                                context3 = context;
                            }
                        }
                        if (context3 != null) {
                            QU1NFV qu1nfv = g5.l844Z.whjgU;
                            try {
                                sharedPreferences = context3.getSharedPreferences("google_ads_flags", 0);
                            } catch (IllegalStateException unused3) {
                                s90.AAWjF6fH(5);
                            }
                            if (sharedPreferences != null) {
                                se.f6rOkeW.set(new rc(scVar, sharedPreferences));
                            }
                            if (!scVar.ADIKda) {
                                WorkMgr_w0 w0Var = ud.ul9uLJUM;
                                if (((Long) w0Var.udFZ2CUi()).longValue() > 0 && PoseTrack_hIZMnwM.j8bBm6Bc(scVar.HFMOOd6dn, "crash_without_write") >= ((Long) w0Var.udFZ2CUi()).longValue()) {
                                    scVar.AAWjF6fH = true;
                                    scVar.ezDzCv6 = true;
                                    scVar.ul9uLJUM = false;
                                    conditionVariable = scVar.whjgU;
                                    conditionVariable.open();
                                }
                            }
                            if (!scVar.ADIKda) {
                                WorkMgr_w0 w0Var2 = ud.UgSSdblux;
                                if (((Long) w0Var2.udFZ2CUi()).longValue() > 0 && PoseTrack_hIZMnwM.j8bBm6Bc(scVar.HFMOOd6dn, "init_without_write") >= ((Long) w0Var2.udFZ2CUi()).longValue()) {
                                    scVar.AAWjF6fH = true;
                                    scVar.ezDzCv6 = true;
                                    scVar.ul9uLJUM = false;
                                    conditionVariable = scVar.whjgU;
                                    conditionVariable.open();
                                }
                            }
                            Context context4 = scVar.HFMOOd6dn;
                            if (!((Boolean) ae.QVd7WzeM.udFZ2CUi()).booleanValue()) {
                                if (((Boolean) ae.ETXmI.udFZ2CUi()).booleanValue() && (UI_r6 = context4.getSharedPreferences("admob", 0)) != null) {
                                    try {
                                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitDiskReads().permitDiskWrites().build());
                                    } finally {
                                    }
                                }
                                if (context3 == null) {
                                    scVar.ul9uLJUM = false;
                                    conditionVariable = scVar.whjgU;
                                    conditionVariable.open();
                                } else {
                                    g5 g5Var = g5.l844Z;
                                    QU1NFV qu1nfv2 = g5Var.whjgU;
                                    try {
                                        sharedPreferences2 = context3.getSharedPreferences("google_ads_flags", 0);
                                    } catch (IllegalStateException unused4) {
                                        s90.AAWjF6fH(5);
                                        sharedPreferences2 = null;
                                    }
                                    scVar.l844Z = sharedPreferences2;
                                    if (!scVar.ADIKda && ((Boolean) ae.l844Z.udFZ2CUi()).booleanValue()) {
                                        g5Var.ul9uLJUM.f6rOkeW(scVar.HFMOOd6dn);
                                    }
                                    if (!((Boolean) ae.ezDzCv6.udFZ2CUi()).booleanValue() && (sharedPreferences3 = scVar.l844Z) != null) {
                                        sharedPreferences3.registerOnSharedPreferenceChangeListener(scVar);
                                    }
                                    SharedPreferences sharedPreferences4 = scVar.l844Z;
                                    if (sharedPreferences4 != null) {
                                        try {
                                            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                                            try {
                                                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                                                String string = sharedPreferences4.getString("flag_configuration", "{}");
                                                StrictMode.setThreadPolicy(threadPolicy);
                                                scVar.pCMOplmOO = new JSONObject(string);
                                            } finally {
                                            }
                                        } catch (JSONException unused5) {
                                        }
                                    }
                                    scVar.ezDzCv6 = true;
                                }
                            }
                            context3 = scVar.HFMOOd6dn;
                            if (context3 == null) {
                            }
                        }
                        sharedPreferences = null;
                        if (sharedPreferences != null) {
                        }
                        if (!scVar.ADIKda) {
                        }
                        if (!scVar.ADIKda) {
                        }
                        Context context42 = scVar.HFMOOd6dn;
                        if (!((Boolean) ae.QVd7WzeM.udFZ2CUi()).booleanValue()) {
                        }
                        context3 = scVar.HFMOOd6dn;
                        if (context3 == null) {
                        }
                    } finally {
                        scVar.ul9uLJUM = false;
                        scVar.whjgU.open();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return null;
    }

    public boolean ul9uLJUM() {
        int callingUid = Binder.getCallingUid();
        int myUid = Process.myUid();
        Context context = this.ADIKda;
        if (callingUid == myUid) {
            return Timeline_vOY1MgJ.j8bBm6Bc(context);
        }
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid != null) {
            return context.getPackageManager().isInstantApp(nameForUid);
        }
        return false;
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        ((r10) obj).ul9uLJUM(this.ADIKda);
    }

    public ApplicationInfo whjgU(int i, String str) {
        return this.ADIKda.getPackageManager().getApplicationInfo(str, i);
    }
}
