package defpackage;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class yh0 implements qk0 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object ul9uLJUM;
    public final Object whjgU;

    public /* synthetic */ yh0(int i, Object obj, Object obj2, Object obj3) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
        this.ul9uLJUM = obj3;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        ComponentName componentName2;
        int i;
        JSONObject jSONObject;
        String str;
        JSONArray optJSONArray;
        String str2 = null;
        switch (this.f6rOkeW) {
            case 0:
                Bundle bundle = (Bundle) obj;
                if (((Boolean) de.f6rOkeW.udFZ2CUi()).booleanValue()) {
                    Bundle bundle2 = new Bundle();
                    UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                    try {
                        ActivityManager activityManager = (ActivityManager) ((Context) this.whjgU).getSystemService("activity");
                        if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (runningTaskInfo = runningTasks.get(0)) != null) {
                            componentName = runningTaskInfo.topActivity;
                            if (componentName != null) {
                                componentName2 = runningTaskInfo.topActivity;
                                str2 = componentName2.getClassName();
                            }
                        }
                    } catch (Exception unused) {
                    }
                    bundle2.putString("activity", str2);
                    Bundle bundle3 = new Bundle();
                    c12 c12Var = (c12) this.ezDzCv6;
                    bundle3.putInt("width", c12Var.yzolvGg);
                    bundle3.putInt("height", c12Var.AAWjF6fH);
                    bundle2.putBundle("size", bundle3);
                    ArrayList arrayList = (ArrayList) this.ul9uLJUM;
                    if (!arrayList.isEmpty()) {
                        bundle2.putParcelableArray("parents", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
                    }
                    bundle.putBundle("view_hierarchy", bundle2);
                    return;
                }
                return;
            case 1:
                mn0 mn0Var = (mn0) this.whjgU;
                ArrayList<String> arrayList2 = mn0Var.pCMOplmOO;
                Bundle bundle4 = (Bundle) obj;
                if (arrayList2 == null) {
                    return;
                }
                if (arrayList2.isEmpty()) {
                    bundle4.putInt("native_version", 0);
                    return;
                }
                bundle4.putInt("native_version", 3);
                bundle4.putStringArrayList("native_templates", arrayList2);
                bundle4.putStringArrayList("native_custom_templates", mn0Var.ADIKda);
                ye yeVar = mn0Var.AAWjF6fH;
                if (yeVar != null) {
                    if (yeVar.ADIKda > 3) {
                        bundle4.putBoolean("enable_native_media_orientation", true);
                        int i2 = yeVar.K9OlLG;
                        String str3 = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "unknown" : "square" : "portrait" : "landscape" : "any";
                        if (!"unknown".equals(str3)) {
                            bundle4.putString("native_media_orientation", str3);
                        }
                    }
                    int i3 = yeVar.QVd7WzeM;
                    String str4 = i3 != 0 ? i3 != 1 ? i3 != 2 ? "unknown" : "landscape" : "portrait" : "any";
                    if (!"unknown".equals(str4)) {
                        bundle4.putString("native_image_orientation", str4);
                    }
                    bundle4.putBoolean("native_multiple_images", yeVar.ETXmI);
                    bundle4.putBoolean("use_custom_mute", yeVar.wZgCypW);
                    int i4 = yeVar.VqSO4Lt;
                    if (i4 != 0) {
                        bundle4.putBoolean("sccg_tap", yeVar.qLct9R1Ik);
                        bundle4.putInt("sccg_dir", i4);
                    }
                }
                PackageInfo packageInfo = (PackageInfo) this.ezDzCv6;
                r2 = packageInfo != null ? packageInfo.versionCode : 0;
                ms1 ms1Var = (ms1) this.ul9uLJUM;
                ms1Var.ADIKda();
                synchronized (ms1Var.f6rOkeW) {
                    i = ms1Var.qLct9R1Ik;
                }
                if (r2 > i) {
                    ms1Var.ADIKda();
                    synchronized (ms1Var.f6rOkeW) {
                        try {
                            ms1Var.rGxYDgGQl = new JSONObject();
                            SharedPreferences.Editor editor = ms1Var.HFMOOd6dn;
                            if (editor != null) {
                                editor.remove("native_advanced_settings");
                                ms1Var.HFMOOd6dn.apply();
                            }
                            ms1Var.AAWjF6fH();
                        } finally {
                        }
                    }
                    ms1Var.ADIKda();
                    synchronized (ms1Var.f6rOkeW) {
                        try {
                            if (ms1Var.qLct9R1Ik != r2) {
                                ms1Var.qLct9R1Ik = r2;
                                SharedPreferences.Editor editor2 = ms1Var.HFMOOd6dn;
                                if (editor2 != null) {
                                    editor2.putInt("version_code", r2);
                                    ms1Var.HFMOOd6dn.apply();
                                }
                                ms1Var.AAWjF6fH();
                            }
                        } finally {
                        }
                    }
                }
                ms1Var.ADIKda();
                synchronized (ms1Var.f6rOkeW) {
                    jSONObject = ms1Var.rGxYDgGQl;
                }
                if (jSONObject != null && (optJSONArray = jSONObject.optJSONArray(mn0Var.HFMOOd6dn)) != null) {
                    str2 = optJSONArray.toString();
                }
                if (!TextUtils.isEmpty(str2)) {
                    bundle4.putString("native_advanced_settings", str2);
                }
                int i5 = mn0Var.ETXmI;
                if (i5 > 1) {
                    bundle4.putInt("max_num_ads", i5);
                }
                ci ciVar = mn0Var.whjgU;
                if (ciVar != null) {
                    String str5 = ciVar.QVd7WzeM;
                    if (TextUtils.isEmpty(str5)) {
                        if (ciVar.ADIKda >= 2) {
                            int i6 = ciVar.ETXmI;
                            str = i6 != 2 ? i6 != 3 ? "l" : "p" : "l";
                        } else {
                            int i7 = ciVar.AAWjF6fH;
                            if (i7 != 1) {
                                if (i7 != 2) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 41);
                                    sb.append("Instream ad video aspect ratio ");
                                    sb.append(i7);
                                    sb.append(" Net_is wrong.");
                                    s90.ul9uLJUM(sb.toString());
                                } else {
                                    str = "p";
                                }
                            }
                            str = "l";
                        }
                        bundle4.putString("ia_var", str);
                    } else {
                        bundle4.putString("ad_tag", str5);
                    }
                    bundle4.putBoolean("instr", true);
                }
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Qu9x6R)).booleanValue() || yeVar == null) {
                    return;
                }
                mr0 mr0Var = yeVar.LyrUgTu;
                if (mr0Var != null) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putBoolean("startMuted", mr0Var.ADIKda);
                    bundle5.putBoolean("clickToExpandRequested", mr0Var.QVd7WzeM);
                    bundle5.putBoolean("customControlsRequested", mr0Var.AAWjF6fH);
                    bundle4.putBundle("video", bundle5);
                }
                bundle4.putBoolean("disable_image_loading", yeVar.AAWjF6fH);
                bundle4.putInt("preferred_ad_choices_position", yeVar.yzolvGg);
                return;
            default:
                try {
                    JSONObject YjE2wtb2 = EffectShapeDefinitions.YjE2wtb2("pii", (JSONObject) obj);
                    oRTbmo1 ortbmo1 = (oRTbmo1) this.whjgU;
                    if (ortbmo1 != null) {
                        String str6 = ortbmo1.f6rOkeW;
                        if (!TextUtils.isEmpty(str6)) {
                            YjE2wtb2.put("rdid", str6);
                            YjE2wtb2.put("is_lat", ortbmo1.whjgU);
                            YjE2wtb2.put("idtype", "adid");
                            MLInfer_zvu5c zvu5cVar = (MLInfer_zvu5c) this.ul9uLJUM;
                            long j = zvu5cVar.ADIKda;
                            String str7 = (String) zvu5cVar.AAWjF6fH;
                            if (str7 != null && j > 0) {
                                r2 = 1;
                            }
                            if (r2 != 0) {
                                YjE2wtb2.put("paidv1_id_android_3p", str7);
                                YjE2wtb2.put("paidv1_creation_time_android_3p", j);
                            }
                            return;
                        }
                    }
                    String str8 = (String) this.ezDzCv6;
                    if (str8 != null) {
                        YjE2wtb2.put("pdid", str8);
                        YjE2wtb2.put("pdidtype", "ssaid");
                    }
                    return;
                } catch (JSONException unused2) {
                    s90.whjgU();
                    return;
                }
        }
    }
}
