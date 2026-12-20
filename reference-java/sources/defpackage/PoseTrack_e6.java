package defpackage;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.os.ext.SdkExtensions;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.CookieManager;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final /* synthetic */ class PoseTrack_e6 implements Callable {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ PoseTrack_e6(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    private final Object ezDzCv6() {
        g5 g5Var;
        String str;
        boolean Ads_z;
        g5 g5Var2;
        boolean z2;
        boolean z3;
        sb0 sb0Var = (sb0) ((ni0) this.whjgU).ezDzCv6;
        synchronized (sb0Var) {
            qc qcVar = PoseTrack_tc.ETDAQXR;
            g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && sb0Var.UgSSdblux()) {
                long j = sb0Var.VqSO4Lt;
                h32.YjE2wtb2.QVd7WzeM.getClass();
                if (j < System.currentTimeMillis() / 1000) {
                    sb0Var.wZgCypW = "{}";
                    sb0Var.VqSO4Lt = Long.MAX_VALUE;
                    str = "";
                } else if (!sb0Var.wZgCypW.equals("{}")) {
                    str = sb0Var.wZgCypW;
                }
            }
            str = "";
        }
        synchronized (sb0Var) {
            Ads_z = sb0Var.rj2oTU;
        }
        boolean HFMOOd6dn = h32.YjE2wtb2.wZgCypW.HFMOOd6dn();
        if (sb0Var.K9OlLG != null) {
            g5Var2 = g5Var;
            z2 = HFMOOd6dn;
            z3 = true;
        } else {
            g5Var2 = g5Var;
            z2 = HFMOOd6dn;
            z3 = false;
        }
        return new zj0(str, Ads_z, z2, z3, sb0Var.LjzdkTaiR < ((Long) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.qLCGT)).longValue());
    }

    private final Object f6rOkeW() {
        List asList;
        byte[] bArr;
        e91 e91Var;
        WorkMgr_kKz4q qLct9R1Ik;
        bi0 bi0Var = (bi0) this.whjgU;
        qc qcVar = PoseTrack_tc.X3skV1y;
        g5 g5Var = g5.l844Z;
        int i = 0;
        String str = null;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            String IexGxNR = EffectDef_swMCD5Wa.IexGxNR(bi0Var.ezDzCv6.ul9uLJUM);
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.eLrjA)).booleanValue()) {
                asList = Arrays.asList(((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Br5F9bqv)).split(","));
            } else {
                asList = Arrays.asList(((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.XjrT0j)).split(","));
            }
            if (asList.contains(EffectDef_swMCD5Wa.Nz1TwXGk(IexGxNR))) {
                int i2 = 11;
                try {
                    bd1 bd1Var = bd1.whjgU;
                    synchronized (bd1Var) {
                        HashMap hashMap = bd1Var.f6rOkeW;
                        if (!hashMap.containsKey("AES128_GCM")) {
                            throw new GeneralSecurityException("Name AES128_GCM does not exist");
                        }
                        e91Var = (e91) hashMap.get("AES128_GCM");
                    }
                    qLct9R1Ik = WorkMgr_kKz4q.qLct9R1Ik(new z30(i2, e91Var));
                } catch (GeneralSecurityException e) {
                    s90.f6rOkeW("Failed to generate key".concat(e.toString()));
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("CryptoUtils.generateKey", e);
                    bArr = new byte[0];
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        qLct9R1Ik.wZgCypW().ezDzCv6(byteArrayOutputStream);
                        byteArrayOutputStream.close();
                        bArr = byteArrayOutputStream.toByteArray();
                        str = Base64.encodeToString(bArr, 11);
                    } catch (Throwable th) {
                        byteArrayOutputStream.close();
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    throw new GeneralSecurityException("Serialize keyset failed", e);
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    throw new GeneralSecurityException("Serialize keyset failed", e);
                }
            }
        }
        return new ci0(str, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.F0d4p)).booleanValue() == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
    
        r8 = defpackage.sv0.UgSSdblux(r0);
        r11 = ((java.lang.Long) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.TsMot6ozX)).longValue();
        r13 = defpackage.h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().rGxYDgGQl();
        r8.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0087, code lost:
    
        monitor-enter(defpackage.sv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008a, code lost:
    
        r5 = r8.f6rOkeW(null, null, r11, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008e, code lost:
    
        monitor-exit(defpackage.sv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008f, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d3, code lost:
    
        if (((java.lang.Boolean) UI_r6.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.lkzyql3)).booleanValue() == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e7, code lost:
    
        r8 = defpackage.tv0.UgSSdblux(r0);
        r0 = defpackage.GLRender_qv0.O6GpiiET(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0103, code lost:
    
        if (((defpackage.vQk05GH) r14.l844Z).QVd7WzeM < ((java.lang.Integer) UI_r6.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.cVbEQKrjg)).intValue()) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0105, code lost:
    
        r11 = ((java.lang.Long) UI_r6.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.NAGe8g)).longValue();
        r13 = defpackage.h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().rGxYDgGQl();
        r8.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0124, code lost:
    
        monitor-enter(defpackage.tv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0125, code lost:
    
        r5 = r8.HFMOOd6dn;
        r5.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x012c, code lost:
    
        monitor-enter(defpackage.GLRender_qv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x012d, code lost:
    
        r5 = ((android.content.SharedPreferences) ((defpackage.WorkMgr_UtE8I3HR0) r5.ADIKda).QVd7WzeM).getBoolean("paidv2_publisher_option", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x013b, code lost:
    
        monitor-exit(defpackage.GLRender_qv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x013c, code lost:
    
        if (r5 != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x013e, code lost:
    
        r5 = new defpackage.MLInfer_zvu5c(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0143, code lost:
    
        monitor-exit(defpackage.tv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0144, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0150, code lost:
    
        r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0155, code lost:
    
        monitor-enter(defpackage.GLRender_qv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0156, code lost:
    
        r5 = ((android.content.SharedPreferences) ((defpackage.WorkMgr_UtE8I3HR0) r0.ADIKda).QVd7WzeM).getBoolean("paidv2_publisher_option", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0164, code lost:
    
        monitor-exit(defpackage.GLRender_qv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x016f, code lost:
    
        r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0174, code lost:
    
        monitor-enter(defpackage.GLRender_qv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0175, code lost:
    
        r4 = ((android.content.SharedPreferences) ((defpackage.WorkMgr_UtE8I3HR0) r0.ADIKda).QVd7WzeM).getBoolean("paidv2_user_option", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0183, code lost:
    
        monitor-exit(defpackage.GLRender_qv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0184, code lost:
    
        UI_r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0148, code lost:
    
        r2 = r8.f6rOkeW(null, null, r11, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x014e, code lost:
    
        monitor-exit(defpackage.tv0.class);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x014f, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0146, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x016e, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00e5, code lost:
    
        if (((java.lang.Boolean) UI_r6.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.HlWaGV)).booleanValue() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0060, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.E9aJG)).booleanValue() != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object l844Z() {
        xh0 xh0Var = (xh0) this.whjgU;
        try {
            Context context = (Context) xh0Var.ezDzCv6;
            boolean f6rOkeW = ((mn0) xh0Var.whjgU).f6rOkeW();
            MLInfer_zvu5c zvu5cVar = new MLInfer_zvu5c(10);
            MLInfer_zvu5c zvu5cVar2 = new MLInfer_zvu5c(10);
            if (f6rOkeW) {
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.gmLuOJAJ)).booleanValue()) {
                    return new hk0(true);
                }
            }
            if (!f6rOkeW) {
            }
            if (f6rOkeW) {
            }
            qc qcVar = PoseTrack_tc.gbG8eZdA;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                if (((vQk05GH) xh0Var.l844Z).QVd7WzeM < ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.cVbEQKrjg)).intValue()) {
                    tv0.UgSSdblux(context).HFMOOd6dn();
                }
            }
            if (!f6rOkeW) {
            }
            if (f6rOkeW) {
            }
            boolean Ads_z = true;
            boolean z2 = true;
            return new hk0(zvu5cVar, zvu5cVar2, Ads_z, z2, f6rOkeW);
        } catch (IOException e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("PerAppIdSignal", e);
            return new hk0(((mn0) xh0Var.whjgU).f6rOkeW());
        }
    }

    private final Object ul9uLJUM() {
        HashMap hashMap;
        pa0 pa0Var = (pa0) ((ni0) this.whjgU).ezDzCv6;
        synchronized (pa0Var) {
            hashMap = new HashMap();
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.PHYknYa)).booleanValue()) {
                pa0Var.whjgU();
                for (Map.Entry entry : pa0Var.f6rOkeW.entrySet()) {
                    hashMap.put((oa0) entry.getKey(), new ArrayDeque((Collection) entry.getValue()));
                }
            }
        }
        return new ek0(hashMap, 0);
    }

    private final Object whjgU() {
        boolean Ads_z;
        int i;
        int i2;
        AudioManager audioManager = (AudioManager) ((ki0) this.whjgU).ezDzCv6.getSystemService("audio");
        h32 h32Var = h32.YjE2wtb2;
        float f6rOkeW = h32Var.ADIKda.f6rOkeW();
        ojGSIEdkY ojgsiedky = h32Var.ADIKda;
        synchronized (ojgsiedky) {
            Ads_z = ojgsiedky.f6rOkeW;
        }
        if (audioManager == null) {
            return new vi0(-1, false, false, -1, -1, -1, -1, -1, f6rOkeW, Ads_z, true);
        }
        int mode = audioManager.getMode();
        boolean isMusicActive = audioManager.isMusicActive();
        boolean isSpeakerphoneOn = audioManager.isSpeakerphoneOn();
        int streamVolume = audioManager.getStreamVolume(3);
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ckTbiE)).booleanValue()) {
            i = h32Var.UgSSdblux.ezDzCv6(audioManager);
            i2 = audioManager.getStreamMaxVolume(3);
        } else {
            i = -1;
            i2 = -1;
        }
        return new vi0(mode, isMusicActive, isSpeakerphoneOn, streamVolume, i, i2, audioManager.getRingerMode(), audioManager.getStreamVolume(2), f6rOkeW, Ads_z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x030b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x03e8 -> B:172:0x03f4). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        Bundle bundle;
        lrnaTp lrnatp;
        long j;
        vn0 f6rOkeW;
        Bundle bundle2;
        int i;
        int i2;
        int extensionVersion;
        int extensionVersion2;
        int intExtra;
        boolean Ads_z;
        int intExtra2;
        JSONObject jSONObject;
        ViewGroup viewGroup;
        int i3 = 9;
        int i4 = 2;
        Boolean valueOf = null;
        Bundle bundle3 = null;
        boolean z2 = true;
        r9 = true;
        r9 = true;
        r9 = true;
        boolean z3 = true;
        int i5 = 0;
        switch (this.f6rOkeW) {
            case 0:
                Context context = (Context) this.whjgU;
                try {
                    return PoseTrack_fr1.wG8XtF(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
                } catch (Throwable unused) {
                    return null;
                }
            case 1:
                return ((EAVuhBs) this.whjgU).getViewSignals();
            case 2:
                il ilVar = (il) this.whjgU;
                Billing_rcvRrKq rcvrrkq = ilVar.l844Z;
                synchronized (rcvrrkq.f6rOkeW) {
                    try {
                        if (rcvrrkq.whjgU != 3) {
                            boolean Ads_z4 = rcvrrkq.whjgU == 1;
                            if (TextUtils.isEmpty(null)) {
                                bundle = null;
                            } else {
                                bundle = new Bundle();
                                bundle.putString("accountName", null);
                                Billing_xl.whjgU(bundle, rcvrrkq.ul9uLJUM, rcvrrkq.wDcZsq.longValue());
                            }
                            synchronized (rcvrrkq.f6rOkeW) {
                                lrnatp = rcvrrkq.ADIKda;
                            }
                            Billing_rcvRrKq rcvrrkq2 = ilVar.l844Z;
                            if (lrnatp == null) {
                                rcvrrkq2.efpUr(0);
                                int i6 = ilVar.ul9uLJUM;
                                BemFWjc bemFWjc = Billing_l20.AAWjF6fH;
                                rcvrrkq2.nccOKIk2y(Token.COLON, i6, bemFWjc);
                                ilVar.ul9uLJUM(bemFWjc);
                            } else {
                                String packageName = rcvrrkq2.HFMOOd6dn.getPackageName();
                                try {
                                    Billing_avKq4M avkq4m = (Billing_avKq4M) lrnatp;
                                    if (avkq4m.ubMtR(25, packageName, "inapp") == 0) {
                                        Billing_rcvRrKq rcvrrkq3 = ilVar.l844Z;
                                        Context context2 = rcvrrkq3.HFMOOd6dn;
                                        synchronized (EffectDef_vg0.class) {
                                        }
                                        synchronized (EffectDef_vg0.class) {
                                        }
                                        synchronized (EffectDef_vg0.class) {
                                        }
                                        synchronized (EffectDef_vg0.class) {
                                        }
                                        long j2 = 100;
                                        Exception e = null;
                                        while (true) {
                                            long j3 = i5;
                                            if (j3 <= 3) {
                                                try {
                                                    Boolean valueOf2 = Boolean.valueOf(Ads_z4);
                                                    Bundle bundle4 = new Bundle();
                                                    bundle4.putString("callingPackage", rcvrrkq3.HFMOOd6dn.getPackageName());
                                                    Billing_xl.whjgU(bundle4, rcvrrkq3.ul9uLJUM, rcvrrkq3.wDcZsq.longValue());
                                                    if (rcvrrkq3.u7AVZt5 != null) {
                                                        bundle4.putBoolean("enablePendingPurchases", true);
                                                    }
                                                    avkq4m.kwUGX(rcvrrkq3.HFMOOd6dn.getPackageName(), bundle4, new zp(rcvrrkq3, ilVar, valueOf2, i5));
                                                } catch (SecurityException e2) {
                                                    ilVar.l844Z(e2, Ads_z4, i5);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    if (j3 != 3) {
                                                        Billing_xl.pCMOplmOO("BillingClient");
                                                        try {
                                                            Thread.sleep(j2);
                                                            j2 = (long) Math.min(j2 * 2.0d, 60000.0d);
                                                            i5++;
                                                        } catch (InterruptedException e4) {
                                                            Thread.currentThread().interrupt();
                                                            ilVar.l844Z(e4, Ads_z4, i5);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        ilVar.l844Z(e, Ads_z4, i5);
                                    } else {
                                        int i7 = 29;
                                        int Ads_i8 = 29;
                                        int UI_i9 = 3;
                                        while (true) {
                                            if (Ads_i8 >= 3) {
                                                try {
                                                    Billing_xl.HFMOOd6dn("BillingClient", PoseTrack_WFQv2VwP.efpUr(Ads_i8, "trying subs apiVersion: "));
                                                    UI_i9 = bundle == null ? avkq4m.ubMtR(Ads_i8, packageName, "subs") : avkq4m.LJVHr(Ads_i8, packageName, "subs", bundle);
                                                    if (UI_i9 == 0) {
                                                        Billing_xl.HFMOOd6dn("BillingClient", PoseTrack_WFQv2VwP.efpUr(Ads_i8, "highestLevelSupportedForSubs: "));
                                                    } else {
                                                        Ads_i8--;
                                                    }
                                                } catch (Exception e5) {
                                                    ilVar.UgSSdblux(e5, Ads_z4);
                                                }
                                            } else {
                                                Ads_i8 = 0;
                                            }
                                        }
                                        Billing_rcvRrKq rcvrrkq4 = ilVar.l844Z;
                                        rcvrrkq4.getClass();
                                        rcvrrkq4.QVd7WzeM = Ads_i8 >= 3;
                                        if (Ads_i8 < 3) {
                                            Billing_xl.HFMOOd6dn("BillingClient", "In-app billing API does not support subscription on this device.");
                                        } else {
                                            i3 = 1;
                                        }
                                        while (true) {
                                            if (i7 >= 3) {
                                                Billing_xl.HFMOOd6dn("BillingClient", PoseTrack_WFQv2VwP.efpUr(i7, "trying inapp apiVersion: "));
                                                UI_i9 = bundle == null ? avkq4m.ubMtR(i7, packageName, "inapp") : avkq4m.LJVHr(i7, packageName, "inapp", bundle);
                                                if (UI_i9 == 0) {
                                                    rcvrrkq4.ETXmI = i7;
                                                    Billing_xl.HFMOOd6dn("BillingClient", "mHighestLevelSupportedForInApp: " + i7);
                                                } else {
                                                    i7--;
                                                }
                                            }
                                        }
                                        Billing_rcvRrKq.wZgCypW(rcvrrkq4, rcvrrkq4.ETXmI);
                                        if (rcvrrkq4.ETXmI < 3) {
                                            int i10 = Billing_xl.f6rOkeW;
                                            Log.isLoggable("BillingClient", 5);
                                            i3 = 36;
                                        }
                                        Billing_rcvRrKq.K9OlLG(rcvrrkq4, UI_i9);
                                        if (UI_i9 == 0) {
                                            ilVar.ezDzCv6(0, Ads_z4);
                                            ilVar.ul9uLJUM(Billing_l20.ADIKda);
                                        } else {
                                            BemFWjc bemFWjc2 = Billing_l20.whjgU;
                                            ilVar.whjgU(bemFWjc2, i3, null, Ads_z4, 0);
                                            ilVar.ul9uLJUM(bemFWjc2);
                                        }
                                    }
                                } catch (Exception PoseTrack_e6) {
                                    ilVar.UgSSdblux(PoseTrack_e6, Ads_z4);
                                }
                            }
                        }
                    } finally {
                    }
                }
                return null;
            case 3:
                Context context3 = ((eq) this.whjgU).l844Z;
                Object obj = vsGKLV7.f6rOkeW;
                Context applicationContext = context3.getApplicationContext();
                if (applicationContext != null) {
                    context3 = applicationContext;
                }
                ArrayList arrayList = new ArrayList();
                try {
                    PackageInfo ezDzCv6 = F2hTx.f6rOkeW(context3).ezDzCv6(4096, context3.getApplicationInfo().packageName);
                    if (ezDzCv6.requestedPermissions != null && ezDzCv6.requestedPermissionsFlags != null) {
                        while (true) {
                            String[] strArr = ezDzCv6.requestedPermissions;
                            if (i5 < strArr.length) {
                                if ((ezDzCv6.requestedPermissionsFlags[i5] & 2) != 0) {
                                    arrayList.add(strArr[i5]);
                                }
                                i5++;
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                return arrayList;
            case 4:
                ur urVar = (ur) this.whjgU;
                return Boolean.valueOf(urVar.QVd7WzeM.QVd7WzeM(urVar.ETXmI, urVar.yzolvGg, urVar));
            case 5:
                ks ksVar = (ks) this.whjgU;
                ksVar.getClass();
                GLRender_OJUnVTXYQ oJUnVTXYQ = h32.YjE2wtb2.AAWjF6fH;
                da daVar = ksVar.v1apS;
                synchronized (oJUnVTXYQ.QVd7WzeM) {
                    try {
                        j = -2;
                        if (((ea) oJUnVTXYQ.LyrUgTu) != null) {
                            if (((Ads_ca) oJUnVTXYQ.ETXmI).nccOKIk2y()) {
                                try {
                                    ea eaVar = (ea) oJUnVTXYQ.LyrUgTu;
                                    Parcel ZcicS = eaVar.ZcicS();
                                    o8.ezDzCv6(ZcicS, daVar);
                                    Parcel ofb4fG = eaVar.ofb4fG(ZcicS, 3);
                                    long readLong = ofb4fG.readLong();
                                    ofb4fG.recycle();
                                    j = readLong;
                                } catch (RemoteException unused3) {
                                    int i11 = s90.whjgU;
                                    s90.l844Z();
                                }
                            }
                        }
                    } finally {
                    }
                }
                return Long.valueOf(j);
            case 6:
                CookieManager cookieManager = (CookieManager) this.whjgU;
                return cookieManager == null ? "" : cookieManager.getCookie((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UJwlhs));
            case 7:
                return ((rd0) this.whjgU).getWritableDatabase();
            case 8:
                return ((be0) this.whjgU).getWritableDatabase();
            case 9:
                xh0 xh0Var = (xh0) this.whjgU;
                ArrayList arrayList2 = new ArrayList();
                View view = (ViewGroup) xh0Var.l844Z;
                while (view != null) {
                    ViewParent parent = view.getParent();
                    if (parent != null) {
                        int indexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
                        Bundle bundle5 = new Bundle();
                        bundle5.putString("type", parent.getClass().getName());
                        bundle5.putInt("index_of_child", indexOfChild);
                        arrayList2.add(bundle5);
                        if (parent instanceof View) {
                            view = (View) parent;
                        }
                    }
                    return new yh0(i5, (Context) xh0Var.ezDzCv6, ((mn0) xh0Var.whjgU).UgSSdblux, arrayList2);
                }
                return new yh0(i5, (Context) xh0Var.ezDzCv6, ((mn0) xh0Var.whjgU).UgSSdblux, arrayList2);
            case 10:
                return f6rOkeW();
            case 11:
                xh0 xh0Var2 = (xh0) this.whjgU;
                List<String> asList = Arrays.asList(((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Zy8sLeM)).split(";"));
                Bundle bundle6 = new Bundle();
                for (String str : asList) {
                    try {
                        f6rOkeW = ((Ads_b90) xh0Var2.ezDzCv6).f6rOkeW(str, new JSONObject());
                        f6rOkeW.f6rOkeW();
                        boolean z5 = ((Ads_eb0) xh0Var2.whjgU).whjgU;
                        bundle2 = new Bundle();
                        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oMuHQPV4C)).booleanValue() || z5) {
                            try {
                                bl aiTr9M = f6rOkeW.f6rOkeW.aiTr9M();
                                if (aiTr9M != null) {
                                    try {
                                        bundle2.putString("sdk_version", aiTr9M.toString());
                                    } catch (on0 unused4) {
                                    }
                                }
                            } catch (Throwable th) {
                                throw new on0(th);
                                break;
                            }
                        }
                    } catch (on0 unused5) {
                    }
                    try {
                        bl nATouEU = f6rOkeW.f6rOkeW.nATouEU();
                        if (nATouEU != null) {
                            try {
                                bundle2.putString("adapter_version", nATouEU.toString());
                            } catch (on0 unused6) {
                            }
                        }
                        bundle6.putBundle(str, bundle2);
                    } catch (Throwable th2) {
                        throw new on0(th2);
                        break;
                    }
                }
                ii0 ii0Var = new ii0(0, bundle6);
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oMuHQPV4C)).booleanValue()) {
                    ((ji0) xh0Var2.l844Z).whjgU = ii0Var;
                }
                return ii0Var;
            case 12:
                ContentResolver contentResolver = (ContentResolver) this.whjgU;
                return new li0(Settings.Secure.getString(contentResolver, "advertising_id"), Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 0) == 1, i5);
            case 13:
                fi0 fi0Var = (fi0) this.whjgU;
                return new li0(((mn0) fi0Var.ezDzCv6).QVd7WzeM, ((gq) fi0Var.ul9uLJUM).wZgCypW, i4);
            case 14:
                vQk05GH vqk05gh = (vQk05GH) ((ni0) this.whjgU).ezDzCv6;
                qc qcVar = PoseTrack_tc.HWwJL;
                Ads_sc scVar = g5.l844Z.ezDzCv6;
                if (!((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                    return new ti0(0, null);
                }
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                try {
                    i2 = Build.VERSION.SDK_INT;
                } catch (Exception e7) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdUtil.getAdServicesExtensionVersion", e7);
                }
                if (i2 >= 30) {
                    extensionVersion2 = SdkExtensions.getExtensionVersion(30);
                    if (extensionVersion2 > 3) {
                        i = SdkExtensions.getExtensionVersion(1000000);
                        return new ti0(0, Integer.valueOf(i));
                    }
                }
                if (((Boolean) scVar.f6rOkeW(PoseTrack_tc.fUZep)).booleanValue() && vqk05gh.QVd7WzeM >= ((Integer) scVar.f6rOkeW(PoseTrack_tc.Li6kv4)).intValue() && i2 >= 31) {
                    extensionVersion = SdkExtensions.getExtensionVersion(31);
                    if (extensionVersion >= 9) {
                        i = SdkExtensions.getExtensionVersion(31);
                        return new ti0(0, Integer.valueOf(i));
                    }
                }
                i = 0;
                return new ti0(0, Integer.valueOf(i));
            case 15:
                return whjgU();
            case 16:
                ki0 ki0Var = (ki0) this.whjgU;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xsHoDzb)).booleanValue()) {
                    BatteryManager batteryManager = (BatteryManager) ki0Var.ezDzCv6.getSystemService("batterymanager");
                    r7 = batteryManager != null ? batteryManager.getIntProperty(4) / 100.0d : -1.0d;
                    if (batteryManager != null) {
                        Ads_z = batteryManager.isCharging();
                        return new zi0(r7, Ads_z);
                    }
                    Intent whjgU = ki0Var.whjgU();
                    if (whjgU == null || ((intExtra2 = whjgU.getIntExtra("status", -1)) != 2 && intExtra2 != 5)) {
                        z3 = false;
                    }
                } else {
                    Intent whjgU2 = ki0Var.whjgU();
                    if (whjgU2 == null || ((intExtra = whjgU2.getIntExtra("status", -1)) != 2 && intExtra != 5)) {
                        z3 = false;
                    }
                    if (whjgU2 != null) {
                        r7 = whjgU2.getIntExtra("level", -1) / whjgU2.getIntExtra("scale", -1);
                    }
                }
                Ads_z = z3;
                return new zi0(r7, Ads_z);
            case 17:
                xh0 xh0Var3 = (xh0) this.whjgU;
                mn0 mn0Var = (mn0) xh0Var3.whjgU;
                d90 d90Var = (d90) xh0Var3.ezDzCv6;
                String str2 = mn0Var.HFMOOd6dn;
                String str3 = (String) xh0Var3.l844Z;
                d90Var.getClass();
                qc qcVar2 = PoseTrack_tc.MgROj4h;
                Ads_sc scVar2 = g5.l844Z.ezDzCv6;
                if (((Boolean) scVar2.f6rOkeW(qcVar2)).booleanValue() && str2 != null && str3 != null) {
                    if (!d90Var.ul9uLJUM) {
                        d90Var.f6rOkeW();
                        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.jjXrY)).booleanValue() && !d90Var.UgSSdblux.getAndSet(true)) {
                            h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().ezDzCv6.add(new c90(d90Var, 0));
                        }
                    }
                    Map map = (Map) d90Var.f6rOkeW.get(str3);
                    if (map != null) {
                        jSONObject = (JSONObject) map.get(str2);
                        if (jSONObject == null) {
                            String BeCsUfuE = EffectDef_sTjtLM2WD.BeCsUfuE(d90Var.l844Z, str2, str3);
                            if (BeCsUfuE != null) {
                                jSONObject = (JSONObject) map.get(BeCsUfuE);
                            }
                        }
                        return new fj0(jSONObject, i5, ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.XIhlB)).booleanValue() ? d90Var.whjgU : null);
                    }
                }
                jSONObject = null;
                return new fj0(jSONObject, i5, ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.XIhlB)).booleanValue() ? d90Var.whjgU : null);
            case 18:
                Context context4 = ((ki0) this.whjgU).ezDzCv6;
                UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                qc qcVar3 = PoseTrack_tc.zPZfl;
                Ads_sc scVar3 = g5.l844Z.ezDzCv6;
                String string = !((Boolean) scVar3.f6rOkeW(qcVar3)).booleanValue() ? "" : context4.getSharedPreferences("mobileads_consent", 0).getString("consent_string", "");
                String string2 = ((Boolean) scVar3.f6rOkeW(PoseTrack_tc.ySbnrOhB)).booleanValue() ? context4.getSharedPreferences("mobileads_consent", 0).getString("fc_consent", "") : "";
                if (((Boolean) scVar3.f6rOkeW(PoseTrack_tc.PykKwCrNJ)).booleanValue()) {
                    SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context4);
                    Bundle bundle7 = new Bundle();
                    if (defaultSharedPreferences.contains("IABConsent_CMPPresent")) {
                        bundle7.putBoolean("IABConsent_CMPPresent", defaultSharedPreferences.getBoolean("IABConsent_CMPPresent", false));
                    }
                    String[] strArr2 = {"IABConsent_SubjectToGDPR", "IABConsent_ConsentString", "IABConsent_ParsedPurposeConsents", "IABConsent_ParsedVendorConsents"};
                    while (i5 < 4) {
                        String str4 = strArr2[i5];
                        if (defaultSharedPreferences.contains(str4)) {
                            bundle7.putString(str4, defaultSharedPreferences.getString(str4, null));
                        }
                        i5++;
                    }
                    bundle3 = bundle7;
                }
                return new vj0(string, string2, bundle3);
            case 19:
                ki0 ki0Var2 = (ki0) this.whjgU;
                UI_d22 d22Var3 = h32.YjE2wtb2.ezDzCv6;
                Object systemService = ki0Var2.ezDzCv6.getSystemService("display");
                return new ti0(1, systemService instanceof DisplayManager ? Integer.valueOf(((DisplayManager) systemService).getDisplays().length) : null);
            case 20:
                return new vh0(2, "requester_type_2".equals(EffectDef_swMCD5Wa.IexGxNR(((bi0) this.whjgU).ezDzCv6.ul9uLJUM)));
            case 21:
                xh0 xh0Var4 = (xh0) this.whjgU;
                Set set = (Set) xh0Var4.whjgU;
                qc qcVar4 = PoseTrack_tc.YDJXxHx;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar4)).booleanValue() && (viewGroup = (ViewGroup) xh0Var4.l844Z) != null && set.contains("banner")) {
                    return new xj0(Boolean.valueOf(viewGroup.isHardwareAccelerated()), 0);
                }
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ulhttGfCu)).booleanValue() && set.contains("native")) {
                    Context context5 = (Context) xh0Var4.ezDzCv6;
                    if (context5 instanceof Activity) {
                        Activity activity = (Activity) context5;
                        Window window = activity.getWindow();
                        if (window == null || (window.getAttributes().flags & 16777216) == 0) {
                            try {
                                if ((activity.getPackageManager().getActivityInfo(activity.getComponentName(), 0).flags & 512) == 0) {
                                    z2 = false;
                                }
                                valueOf = Boolean.valueOf(z2);
                            } catch (PackageManager.NameNotFoundException unused7) {
                            }
                        } else {
                            valueOf = Boolean.TRUE;
                        }
                        return new xj0(valueOf, 0);
                    }
                }
                return new xj0(null, 0);
            case 22:
                return ezDzCv6();
            case 23:
                xh0 xh0Var5 = (xh0) this.whjgU;
                return new yh0(r9 ? 1 : 0, (mn0) xh0Var5.whjgU, (PackageInfo) xh0Var5.ezDzCv6, (ms1) xh0Var5.l844Z);
            case 24:
                return ul9uLJUM();
            case 25:
                return l844Z();
            case 26:
                fi0 fi0Var2 = (fi0) this.whjgU;
                Analytics_lp lpVar = (Analytics_lp) fi0Var2.whjgU;
                Context context6 = (Context) fi0Var2.ul9uLJUM;
                if (!lpVar.f6rOkeW(context6)) {
                    return new mk0(null, null, null, null, null);
                }
                String whjgU3 = lpVar.whjgU(context6);
                String str5 = whjgU3 == null ? "" : whjgU3;
                String ezDzCv62 = lpVar.ezDzCv6(context6);
                String str6 = ezDzCv62 == null ? "" : ezDzCv62;
                String ul9uLJUM = lpVar.ul9uLJUM(context6);
                String str7 = ul9uLJUM == null ? "" : ul9uLJUM;
                String str8 = true != lpVar.f6rOkeW(context6) ? null : "fa";
                return new mk0(str5, str6, str7, str8 == null ? "" : str8, "TIME_OUT".equals(str6) ? (Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.kpJ6UDC) : null);
            case 27:
                xh0 xh0Var6 = (xh0) this.whjgU;
                Context context7 = (Context) xh0Var6.ezDzCv6;
                boolean ul9uLJUM2 = F2hTx.f6rOkeW(context7).ul9uLJUM();
                UI_d22 d22Var4 = h32.YjE2wtb2.ezDzCv6;
                boolean UgSSdblux = UI_d22.UgSSdblux(context7);
                String str9 = ((vQk05GH) xh0Var6.whjgU).ADIKda;
                int myUid = Process.myUid();
                boolean z6 = myUid == 0 || myUid == 1000;
                ApplicationInfo applicationInfo = context7.getApplicationInfo();
                return new nk0(applicationInfo == null ? 0 : applicationInfo.targetSdkVersion, Ads_KmKHK.ul9uLJUM(context7, false), Ads_KmKHK.f6rOkeW(context7), str9, (String) xh0Var6.l844Z, ul9uLJUM2, UgSSdblux, z6);
            case 28:
                return new ii0(3, EffectDef_sTjtLM2WD.NypfFTf(((ki0) this.whjgU).ezDzCv6, (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.OysJFfwE9)));
            default:
                Context context8 = ((ki0) this.whjgU).ezDzCv6;
                return new vk0(PoseTrack_hIZMnwM.j8bBm6Bc(context8, "init_without_write"), PoseTrack_hIZMnwM.j8bBm6Bc(context8, "crash_without_write"));
        }
    }
}
