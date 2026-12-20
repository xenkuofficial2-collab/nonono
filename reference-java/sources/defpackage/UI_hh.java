package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_hh implements yg {
    public final w00 HFMOOd6dn;
    public final sw UgSSdblux;
    public final y4 f6rOkeW;
    public final be0 l844Z;
    public final Ads_p00 pCMOplmOO;
    public final UI_ll ul9uLJUM;
    public final da0 whjgU;
    public Net_w32 ezDzCv6 = null;
    public yJuho ADIKda = null;
    public final jq AAWjF6fH = kq.pCMOplmOO;

    public UI_hh(y4 y4Var, UI_ll llVar, be0 be0Var, da0 da0Var, sw swVar, w00 w00Var, Ads_p00 p00Var) {
        this.f6rOkeW = y4Var;
        this.ul9uLJUM = llVar;
        this.l844Z = be0Var;
        this.whjgU = da0Var;
        this.UgSSdblux = swVar;
        this.HFMOOd6dn = w00Var;
        this.pCMOplmOO = p00Var;
    }

    public static Uri ezDzCv6(Context context, UI_c6 c6Var, Uri uri, View view, Activity activity, UI_nn0 nn0Var) {
        if (c6Var != null) {
            try {
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.zNSx0E)).booleanValue() || nn0Var == null) {
                    if (c6Var.ezDzCv6(uri)) {
                        return c6Var.whjgU(uri, context, view, activity);
                    }
                } else if (c6Var.ezDzCv6(uri)) {
                    return nn0Var.f6rOkeW(uri, context, view, activity);
                }
            } catch (d6 unused) {
            } catch (Exception e) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OpenGmsgHandler.maybeAddClickSignalsToUri", e);
            }
        }
        return uri;
    }

    public static Uri ul9uLJUM(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") == null) {
                return uri;
            }
            return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
        } catch (UnsupportedOperationException unused) {
            String valueOf = String.valueOf(uri.toString());
            int i = s90.whjgU;
            "Error adding click uptime parameter to url: ".concat(valueOf);
            s90.l844Z();
            return uri;
        }
    }

    public static int whjgU(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return "c".equalsIgnoreCase(str) ? 14 : -1;
    }

    public final void AAWjF6fH(int i) {
        da0 da0Var;
        String str;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Zka3SmW15)).booleanValue() || (da0Var = this.whjgU) == null) {
            return;
        }
        Analytics_xm f6rOkeW = da0Var.f6rOkeW();
        f6rOkeW.kYyJL6z("action", "cct_action");
        switch (i) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case 6:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case 7:
                str = "EMPTY_URL";
                break;
            case 8:
                str = "UNKNOWN";
                break;
            case 9:
                str = "WRONG_EXP_SETUP";
                break;
            default:
                str = "OPT_OUT";
                break;
        }
        f6rOkeW.kYyJL6z("cct_open_status", str);
        f6rOkeW.nccOKIk2y();
    }

    public final void ADIKda(boolean Ads_z) {
        UI_ll llVar = this.ul9uLJUM;
        if (llVar != null) {
            llVar.VqSO4Lt(Ads_z);
        }
    }

    public final void HFMOOd6dn(Context context, String str, String str2) {
        be0 be0Var = this.l844Z;
        be0Var.whjgU(str);
        da0 da0Var = this.whjgU;
        if (da0Var != null) {
            PoseTrack_WFQv2VwP.YjE2wtb2("dialog_not_shown_reason", str2);
            Graphics_he0.RWmEqU2p(context, da0Var, be0Var, str, "dialog_not_shown", r51.ezDzCv6(1, new Object[]{"dialog_not_shown_reason", str2}, null));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.wL8I2CKnm)).booleanValue() != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0100, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT < 33 ? ((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.oLK0r)).booleanValue() : ((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.oX71EPP1j)).booleanValue()) != false) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean UgSSdblux(HgJy4y4c hgJy4y4c, Context context, String str, String str2) {
        Context context2;
        String str3;
        ql qlVar;
        MediaCodec_GaELp gaELp;
        uw1 uw1Var;
        be0 be0Var = this.l844Z;
        da0 da0Var = this.whjgU;
        if (da0Var != null) {
            int i = Graphics_he0.K9OlLG;
            context2 = context;
            str3 = str2;
            Graphics_he0.RWmEqU2p(context2, da0Var, be0Var, str3, "offline_open", new HashMap());
        } else {
            context2 = context;
            str3 = str2;
        }
        h32 h32Var = h32.YjE2wtb2;
        if (h32Var.pCMOplmOO.ADIKda(context2)) {
            if (this.ezDzCv6 == null) {
                this.ezDzCv6 = new Net_w32(context2.getApplicationContext(), null);
            }
            Net_w32 w32Var = this.ezDzCv6;
            be0Var.getClass();
            be0Var.f6rOkeW(new Net_M1A8Hm7(14, be0Var, w32Var, str3, false));
            return false;
        }
        UI_zs zsVar = (UI_zs) hgJy4y4c;
        zm0 IexGxNR = zsVar.IexGxNR();
        boolean Ads_z = (IexGxNR == null || (uw1Var = IexGxNR.hnbcH) == null || uw1Var.ezDzCv6) ? false : true;
        boolean z2 = (IexGxNR == null || (gaELp = IexGxNR.rinpGNjq6) == null || !gaELp.f6rOkeW || ((String) gaELp.l844Z) == null || !gaELp.whjgU) ? false : true;
        if (!Ads_z) {
            if (z2) {
            }
            vf whjgU = UI_d22.whjgU(context2);
            boolean areNotificationsEnabled = new UBMYtm9M(context2).f6rOkeW.areNotificationsEnabled();
            h32Var.UgSSdblux.getClass();
            NotificationChannel notificationChannel = ((NotificationManager) context2.getSystemService(NotificationManager.class)).getNotificationChannel("offline_notification_channel");
            boolean z3 = notificationChannel != null && notificationChannel.getImportance() == 0;
            boolean Ads_z4 = zsVar.qLct9R1Ik().whjgU() && zsVar.pCMOplmOO() == null;
            if (!areNotificationsEnabled) {
                if (!new UBMYtm9M(context2).f6rOkeW.areNotificationsEnabled()) {
                }
                HFMOOd6dn(context2, str3, "notifications_disabled");
                return false;
            }
            if (z3) {
                HFMOOd6dn(context2, str3, "notification_channel_disabled");
                return false;
            }
            if (whjgU == null) {
                HFMOOd6dn(context2, str3, "work_manager_unavailable");
                return false;
            }
            if (Ads_z4) {
                HFMOOd6dn(context2, str3, "ad_no_activity");
                return false;
            }
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QXwVLq)).booleanValue()) {
                HFMOOd6dn(context2, str3, "notification_flow_disabled");
                return false;
            }
            if (zsVar.nRQYckxJL() == null || zsVar.pCMOplmOO() == null) {
                zsVar.LjzdkTaiR(str3, str);
            } else {
                Activity pCMOplmOO = zsVar.pCMOplmOO();
                if (pCMOplmOO == null) {
                    Analytics_hLre3N.HFMOOd6dn("Null activity");
                    return false;
                }
                ae0 ae0Var = new ae0(pCMOplmOO, null, str3, str);
                try {
                    AdOverlayInfoParcel adOverlayInfoParcel = zsVar.nRQYckxJL().QVd7WzeM;
                    if (adOverlayInfoParcel == null || (qlVar = adOverlayInfoParcel.wDcZsq) == null) {
                        throw new b51("noioou");
                    }
                    qlVar.QsFrG(new Pb4JcqXq(ae0Var));
                } catch (Exception e) {
                    HFMOOd6dn(context2, str3, e.getMessage());
                    return false;
                }
            }
            hgJy4y4c.qKXwb9();
            return true;
        }
        if (da0Var != null) {
            int i2 = Graphics_he0.K9OlLG;
            Graphics_he0.RWmEqU2p(context2, da0Var, be0Var, str3, "onfs", new HashMap());
        }
        return false;
    }

    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        sw swVar;
        HgJy4y4c hgJy4y4c = (HgJy4y4c) obj;
        String str = (String) map.get("u");
        HashMap hashMap = new HashMap();
        UI_zs zsVar = (UI_zs) hgJy4y4c;
        if (zsVar.IexGxNR() != null) {
            hashMap = zsVar.IexGxNR().rhcemTaC;
        }
        String rDKpR1 = Graphics_ucfY3hUbt.rDKpR1(str, zsVar.getContext(), true, hashMap);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Action missing from an open GMSG.");
            return;
        }
        y4 y4Var = this.f6rOkeW;
        if (y4Var != null && !y4Var.f6rOkeW()) {
            y4Var.whjgU(rDKpR1);
        } else {
            h2YQEP f6rOkeW = (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HWwJL)).booleanValue() && (swVar = this.UgSSdblux) != null && sw.whjgU(rDKpR1)) ? swVar.f6rOkeW(rDKpR1, Ads_k3.HFMOOd6dn.l844Z) : PoseTrack_fr1.YjE2wtb2(rDKpR1);
            f6rOkeW.l844Z(new Ads_z71(f6rOkeW, 0, new UI_ktUO5n5xH(this, map, hgJy4y4c, str2, false, 13)), this.AAWjF6fH);
        }
    }

    public final void l844Z(String str, Bundle bundle, String str2) {
        da0 da0Var = this.whjgU;
        if (da0Var == null) {
            return;
        }
        String encodeToString = bundle != null ? Base64.encodeToString(Ads_k3.HFMOOd6dn.f6rOkeW.ETXmI(bundle, new JSONObject()).toString().getBytes(), 1) : null;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BzHJ2)).booleanValue()) {
            Analytics_xm f6rOkeW = da0Var.f6rOkeW();
            f6rOkeW.kYyJL6z("action", str);
            if (str2 != null) {
                f6rOkeW.kYyJL6z("gqi", str2);
            }
            if (encodeToString != null) {
                f6rOkeW.kYyJL6z("hsoe", encodeToString);
            }
            f6rOkeW.rDKpR1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0110, code lost:
    
        if (defpackage.EffectDef_QiFiuoIc.wZgCypW(r13, new java.util.ArrayList(), UI_r6) == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0153, code lost:
    
        UI_r6 = r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pCMOplmOO(HgJy4y4c hgJy4y4c, Map map, boolean Ads_z, String str, boolean z2, boolean z3) {
        Intent intent;
        Intent intent2;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo wZgCypW;
        boolean Ads_z4 = true;
        ADIKda(true);
        UI_zs zsVar = (UI_zs) hgJy4y4c;
        Context context = zsVar.getContext();
        UI_c6 hRCPsn = zsVar.hRCPsn();
        View EdgpIq = zsVar.EdgpIq();
        UI_nn0 M2b6zB = zsVar.M2b6zB();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get("u");
        if (TextUtils.isEmpty(str2)) {
            intent2 = null;
        } else {
            Uri ul9uLJUM = ul9uLJUM(ezDzCv6(context, hRCPsn, Uri.parse(str2), EdgpIq, null, M2b6zB));
            boolean parseBoolean = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean parseBoolean2 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (!Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xfPz6xtJ)).booleanValue()) {
                    Ads_z4 = false;
                }
            }
            Uri build = "http".equalsIgnoreCase(ul9uLJUM.getScheme()) ? ul9uLJUM.buildUpon().scheme("https").build() : "https".equalsIgnoreCase(ul9uLJUM.getScheme()) ? ul9uLJUM.buildUpon().scheme("http").build() : null;
            ArrayList arrayList = new ArrayList();
            Intent intent3 = new Intent("android.intent.action.VIEW");
            intent3.addFlags(268435456);
            intent3.setData(ul9uLJUM);
            intent3.setAction("android.intent.action.VIEW");
            if (build == null) {
                intent = null;
            } else {
                Intent intent4 = new Intent("android.intent.action.VIEW");
                intent4.addFlags(268435456);
                intent4.setData(build);
                intent4.setAction("android.intent.action.VIEW");
                intent = intent4;
            }
            if (Ads_z4) {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                UI_d22.BeCsUfuE(context, intent3);
                UI_d22.BeCsUfuE(context, intent);
            }
            ResolveInfo wZgCypW2 = EffectDef_QiFiuoIc.wZgCypW(intent3, arrayList, context);
            if (wZgCypW2 != null) {
                intent2 = EffectDef_QiFiuoIc.VqSO4Lt(intent3, wZgCypW2);
            } else {
                if (intent != null && (wZgCypW = EffectDef_QiFiuoIc.wZgCypW(intent, new ArrayList(), context)) != null) {
                    intent2 = EffectDef_QiFiuoIc.VqSO4Lt(intent3, wZgCypW);
                }
                if (!arrayList.isEmpty()) {
                    if (parseBoolean2 && activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                        int size = arrayList.size();
                        int i = 0;
                        loop0: while (i < size) {
                            ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i);
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            do {
                                int i2 = i + 1;
                                if (it.hasNext()) {
                                }
                            } while (!it.next().processName.equals(resolveInfo.activityInfo.packageName));
                            intent2 = EffectDef_QiFiuoIc.VqSO4Lt(intent3, resolveInfo);
                            break loop0;
                        }
                    }
                    if (parseBoolean) {
                        intent2 = EffectDef_QiFiuoIc.VqSO4Lt(intent3, (ResolveInfo) arrayList.get(0));
                    }
                }
                intent2 = intent3;
            }
        }
        if (!Ads_z || this.l844Z == null || intent2 == null || !UgSSdblux(hgJy4y4c, zsVar.getContext(), intent2.getData().toString(), str)) {
            try {
                ((UI_zs) hgJy4y4c).YjE2wtb2(new cm(intent2, this.ADIKda), z2, z3, str);
            } catch (ActivityNotFoundException e) {
                String message = e.getMessage();
                int i3 = s90.whjgU;
                s90.HFMOOd6dn(message);
            }
        }
    }
}
