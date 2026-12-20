package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class tr implements yg {
    public boolean f6rOkeW;

    public static void ezDzCv6(Graphics_cr crVar, Map map) {
        xq xqVar = crVar.wZgCypW;
        String str = (String) map.get("minBufferMs");
        String str2 = (String) map.get("maxBufferMs");
        String str3 = (String) map.get("bufferForPlaybackMs");
        String str4 = (String) map.get("bufferForPlaybackAfterRebufferMs");
        String str5 = (String) map.get("socketReceiveBufferSize");
        if (str != null) {
            try {
                int parseInt = Integer.parseInt(str);
                if (xqVar != null) {
                    xqVar.wG8XtF(parseInt);
                }
            } catch (NumberFormatException unused) {
                String qLct9R1Ik = cJndfciT.qLct9R1Ik("Could not parse buffer parameters in loadControl video GMSG: (", str, ", ", str2, ")");
                int i = s90.whjgU;
                s90.HFMOOd6dn(qLct9R1Ik);
                return;
            }
        }
        if (str2 != null) {
            int parseInt2 = Integer.parseInt(str2);
            if (xqVar != null) {
                xqVar.YjE2wtb2(parseInt2);
            }
        }
        if (str3 != null) {
            int parseInt3 = Integer.parseInt(str3);
            if (xqVar != null) {
                xqVar.ul9uLJUM(parseInt3);
            }
        }
        if (str4 != null) {
            int parseInt4 = Integer.parseInt(str4);
            if (xqVar != null) {
                xqVar.HFMOOd6dn(parseInt4);
            }
        }
        if (str5 != null) {
            int parseInt5 = Integer.parseInt(str5);
            if (xqVar == null) {
                return;
            }
            xqVar.pCMOplmOO(parseInt5);
        }
    }

    public static int whjgU(Context context, Map map, String str, int i) {
        String str2 = (String) map.get(str);
        if (str2 != null) {
            try {
                pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
                i = pj0.whjgU(context, Integer.parseInt(str2));
            } catch (NumberFormatException unused) {
                String wZgCypW = x81uH1X.wZgCypW(new StringBuilder(str.length() + 34 + str2.length()), "Could not parse ", str, " in a video GMSG: ", str2);
                int i2 = s90.whjgU;
                s90.HFMOOd6dn(wZgCypW);
            }
        }
        if (s90.whjgU()) {
            int length = str.length();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + length + 30 + String.valueOf(str2).length() + 6 + 1);
            x81uH1X.O6GpiiET(sb, "Parse pixels for ", str, ", got string ", str2);
            sb.append(", int ");
            sb.append(i);
            sb.append(".");
            s90.f6rOkeW(sb.toString());
        }
        return i;
    }

    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        int min;
        int min2;
        int i;
        boolean Ads_z;
        int i2;
        Graphics_cr crVar;
        xq xqVar;
        UI_zs zsVar = (UI_zs) obj;
        String str = (String) map.get("action");
        if (str == null) {
            int i3 = s90.whjgU;
            s90.HFMOOd6dn("Action missing from video GMSG.");
            return;
        }
        Integer num = null;
        Integer valueOf = map.containsKey("playerId") ? Integer.valueOf(Integer.parseInt((String) map.get("playerId"))) : null;
        Integer nccOKIk2y = (zsVar.vw9q9qHLp() == null || (crVar = (Graphics_cr) zsVar.vw9q9qHLp().LyrUgTu) == null || (xqVar = crVar.wZgCypW) == null) ? null : xqVar.nccOKIk2y();
        if (valueOf != null && nccOKIk2y != null && !valueOf.equals(nccOKIk2y) && !str.equals("load")) {
            Locale locale = Locale.US;
            int i4 = s90.whjgU;
            s90.UgSSdblux("Event intended for player " + valueOf + ", but sent to player " + nccOKIk2y + " - event ignored");
            return;
        }
        Integer num2 = valueOf;
        if (s90.AAWjF6fH(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            String jSONObject2 = jSONObject.toString();
            StringBuilder sb = new StringBuilder(str.length() + 13 + String.valueOf(jSONObject2).length());
            sb.append("Video GMSG: ");
            sb.append(str);
            sb.append(" ");
            sb.append(jSONObject2);
            s90.ezDzCv6(sb.toString());
        }
        if (str.equals("background")) {
            String str2 = (String) map.get("color");
            if (TextUtils.isEmpty(str2)) {
                s90.HFMOOd6dn("Color parameter missing from background video GMSG.");
                return;
            }
            try {
                zsVar.setBackgroundColor(Color.parseColor(str2));
                return;
            } catch (IllegalArgumentException unused) {
                s90.HFMOOd6dn("Invalid color parameter in background video GMSG.");
                return;
            }
        }
        if (str.equals("playerBackground")) {
            String str3 = (String) map.get("color");
            if (TextUtils.isEmpty(str3)) {
                s90.HFMOOd6dn("Color parameter missing from playerBackground video GMSG.");
                return;
            }
            try {
                zsVar.nxY6Wnl(Color.parseColor(str3));
                return;
            } catch (IllegalArgumentException unused2) {
                s90.HFMOOd6dn("Invalid color parameter in playerBackground video GMSG.");
                return;
            }
        }
        if (str.equals("decoderProps")) {
            String str4 = (String) map.get("mimeTypes");
            if (str4 == null) {
                s90.HFMOOd6dn("No MIME types specified for decoder properties inspection.");
                HashMap hashMap = new HashMap();
                hashMap.put("event", "decoderProps");
                hashMap.put("error", "missingMimeTypes");
                zsVar.ezDzCv6("onVideoEvent", hashMap);
                return;
            }
            HashMap hashMap2 = new HashMap();
            for (String str5 : str4.split(",")) {
                hashMap2.put(str5, MediaCodec_lq.f6rOkeW(str5.trim()));
            }
            HashMap hashMap3 = new HashMap();
            hashMap3.put("event", "decoderProps");
            hashMap3.put("mimeTypes", hashMap2);
            zsVar.ezDzCv6("onVideoEvent", hashMap3);
            return;
        }
        Graphics_VfGLH9F vw9q9qHLp = zsVar.vw9q9qHLp();
        if (vw9q9qHLp == null) {
            s90.HFMOOd6dn("Could not get underlay container for a video GMSG.");
            return;
        }
        boolean equals = str.equals("new");
        boolean equals2 = str.equals("position");
        if (equals || equals2) {
            Context context = zsVar.getContext();
            int whjgU = whjgU(context, map, "x", 0);
            int whjgU2 = whjgU(context, map, "y", 0);
            int whjgU3 = whjgU(context, map, "w", -1);
            qc qcVar = PoseTrack_tc.fL5ZEZ8;
            g5 g5Var = g5.l844Z;
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                min = whjgU3 == -1 ? zsVar.wG8XtF() : Math.min(whjgU3, zsVar.wG8XtF());
            } else {
                if (s90.whjgU()) {
                    int wG8XtF = zsVar.wG8XtF();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(whjgU).length() + cJndfciT.efpUr(String.valueOf(whjgU3).length() + 72, 4, String.valueOf(wG8XtF)) + 1);
                    sb2.append("Calculate width with original width ");
                    sb2.append(whjgU3);
                    sb2.append(", videoHost.getVideoBoundingWidth() ");
                    sb2.append(wG8XtF);
                    sb2.append(", x ");
                    sb2.append(whjgU);
                    sb2.append(".");
                    s90.f6rOkeW(sb2.toString());
                }
                min = Math.min(whjgU3, zsVar.wG8XtF() - whjgU);
            }
            int whjgU4 = whjgU(context, map, "h", -1);
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                min2 = whjgU4 == -1 ? zsVar.j8bBm6Bc() : Math.min(whjgU4, zsVar.j8bBm6Bc());
            } else {
                if (s90.whjgU()) {
                    int j8bBm6Bc = zsVar.j8bBm6Bc();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(whjgU2).length() + cJndfciT.efpUr(String.valueOf(whjgU4).length() + 75, 4, String.valueOf(j8bBm6Bc)) + 1);
                    sb3.append("Calculate height with original height ");
                    sb3.append(whjgU4);
                    sb3.append(", videoHost.getVideoBoundingHeight() ");
                    sb3.append(j8bBm6Bc);
                    sb3.append(", y ");
                    sb3.append(whjgU2);
                    sb3.append(".");
                    s90.f6rOkeW(sb3.toString());
                }
                min2 = Math.min(whjgU4, zsVar.j8bBm6Bc() - whjgU2);
            }
            try {
                i = Integer.parseInt((String) map.get("player"));
            } catch (NumberFormatException unused3) {
                i = 0;
            }
            boolean parseBoolean = Boolean.parseBoolean((String) map.get("spherical"));
            if (!equals || ((Graphics_cr) vw9q9qHLp.LyrUgTu) != null) {
                GLRender_Nah0nt.wZgCypW("The underlay may only be modified from the UI thread.");
                Graphics_cr crVar2 = (Graphics_cr) vw9q9qHLp.LyrUgTu;
                if (crVar2 != null) {
                    crVar2.ETXmI(whjgU, whjgU2, min, min2);
                    return;
                }
                return;
            }
            hr hrVar = new hr((String) map.get("flags"));
            if (((Graphics_cr) vw9q9qHLp.LyrUgTu) == null) {
                UI_lt ltVar = (UI_lt) vw9q9qHLp.QVd7WzeM;
                Graphics_st stVar = ltVar.ADIKda;
                BitmapEffectRenderer_Merged.ABtCvv((bd) stVar.UhKhm3qDn.QVd7WzeM, stVar.NypfFTf, "vpr2");
                Graphics_cr crVar3 = new Graphics_cr((Context) vw9q9qHLp.AAWjF6fH, ltVar, i, parseBoolean, (bd) ltVar.ADIKda.UhKhm3qDn.QVd7WzeM, hrVar, (da0) vw9q9qHLp.yzolvGg);
                vw9q9qHLp.LyrUgTu = crVar3;
                ((UI_lt) vw9q9qHLp.ETXmI).addView(crVar3, 0, new ViewGroup.LayoutParams(-1, -1));
                ((Graphics_cr) vw9q9qHLp.LyrUgTu).ETXmI(whjgU, whjgU2, min, min2);
                ltVar.ADIKda.v1apS.rGxYDgGQl = false;
            }
            Graphics_cr crVar4 = (Graphics_cr) vw9q9qHLp.LyrUgTu;
            if (crVar4 != null) {
                ezDzCv6(crVar4, map);
                return;
            }
            return;
        }
        vt HFMOOd6dn = zsVar.HFMOOd6dn();
        if (HFMOOd6dn != null) {
            if (str.equals("timeupdate")) {
                String str6 = (String) map.get("currentTime");
                if (str6 == null) {
                    s90.HFMOOd6dn("currentTime parameter missing from timeupdate video GMSG.");
                    return;
                }
                try {
                    float parseFloat = Float.parseFloat(str6);
                    synchronized (HFMOOd6dn.AAWjF6fH) {
                        HFMOOd6dn.qLct9R1Ik = parseFloat;
                    }
                    return;
                } catch (NumberFormatException unused4) {
                    s90.HFMOOd6dn("Could not parse currentTime parameter from timeupdate video GMSG: ".concat(str6));
                    return;
                }
            }
            if (str.equals("skip")) {
                synchronized (HFMOOd6dn.AAWjF6fH) {
                    Ads_z = HFMOOd6dn.K9OlLG;
                    i2 = HFMOOd6dn.yzolvGg;
                    HFMOOd6dn.yzolvGg = 3;
                }
                kq.UgSSdblux.execute(new tt(HFMOOd6dn, i2, 3, Ads_z, Ads_z));
                return;
            }
        }
        Graphics_cr crVar5 = (Graphics_cr) vw9q9qHLp.LyrUgTu;
        if (crVar5 == null) {
            HashMap hashMap4 = new HashMap();
            hashMap4.put("event", "no_video_view");
            zsVar.ezDzCv6("onVideoEvent", hashMap4);
            return;
        }
        if (str.equals("click")) {
            Context context2 = zsVar.getContext();
            int whjgU5 = whjgU(context2, map, "x", 0);
            float whjgU6 = whjgU(context2, map, "y", 0);
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, whjgU5, whjgU6, 0);
            xq xqVar2 = crVar5.wZgCypW;
            if (xqVar2 != null) {
                xqVar2.dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            return;
        }
        if (str.equals("currentTime")) {
            String str7 = (String) map.get("time");
            if (str7 == null) {
                s90.HFMOOd6dn("Time parameter missing from currentTime video GMSG.");
                return;
            }
            try {
                int parseFloat2 = (int) (Float.parseFloat(str7) * 1000.0f);
                xq xqVar3 = crVar5.wZgCypW;
                if (xqVar3 == null) {
                    return;
                }
                xqVar3.VqSO4Lt(parseFloat2);
                return;
            } catch (NumberFormatException unused5) {
                s90.HFMOOd6dn("Could not parse time parameter from currentTime video GMSG: ".concat(str7));
                return;
            }
        }
        if (str.equals("hide")) {
            crVar5.setVisibility(4);
            return;
        }
        if (str.equals("remove")) {
            crVar5.setVisibility(8);
            return;
        }
        if (str.equals("load")) {
            xq xqVar4 = crVar5.wZgCypW;
            if (xqVar4 == null) {
                return;
            }
            if (TextUtils.isEmpty(crVar5.v1apS)) {
                crVar5.ezDzCv6("no_src", new String[0]);
                return;
            } else {
                xqVar4.efpUr(crVar5.v1apS, crVar5.LjzdkTaiR, num2);
                return;
            }
        }
        if (str.equals("loadControl")) {
            ezDzCv6(crVar5, map);
            return;
        }
        if (str.equals("muted")) {
            boolean parseBoolean2 = Boolean.parseBoolean((String) map.get("muted"));
            xq xqVar5 = crVar5.wZgCypW;
            if (parseBoolean2) {
                if (xqVar5 == null) {
                    return;
                }
                jr jrVar = xqVar5.AAWjF6fH;
                jrVar.l844Z = true;
                jrVar.f6rOkeW();
                xqVar5.u7AVZt5();
                return;
            }
            if (xqVar5 == null) {
                return;
            }
            jr jrVar2 = xqVar5.AAWjF6fH;
            jrVar2.l844Z = false;
            jrVar2.f6rOkeW();
            xqVar5.u7AVZt5();
            return;
        }
        if (str.equals("pause")) {
            xq xqVar6 = crVar5.wZgCypW;
            if (xqVar6 == null) {
                return;
            }
            xqVar6.LyrUgTu();
            return;
        }
        if (str.equals("play")) {
            xq xqVar7 = crVar5.wZgCypW;
            if (xqVar7 == null) {
                return;
            }
            xqVar7.yzolvGg();
            return;
        }
        if (str.equals("show")) {
            crVar5.setVisibility(0);
            return;
        }
        if (str.equals("src")) {
            String str8 = (String) map.get("src");
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.N2oP35c)).booleanValue() && TextUtils.isEmpty(str8)) {
                s90.HFMOOd6dn("Src parameter missing from src video GMSG.");
                return;
            }
            if (map.containsKey("periodicReportIntervalMs")) {
                try {
                    num = Integer.valueOf(Integer.parseInt((String) map.get("periodicReportIntervalMs")));
                } catch (NumberFormatException unused6) {
                    s90.HFMOOd6dn("Video gmsg invalid numeric parameter 'periodicReportIntervalMs': ".concat(String.valueOf((String) map.get("periodicReportIntervalMs"))));
                }
            }
            String[] strArr = {str8};
            String str9 = (String) map.get("demuxed");
            if (str9 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str9);
                    ArrayList arrayList = new ArrayList();
                    for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                        String string = jSONArray.getString(i5);
                        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.N2oP35c)).booleanValue() || !TextUtils.isEmpty(string)) {
                            arrayList.add(string);
                        }
                    }
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.N2oP35c)).booleanValue() && arrayList.isEmpty()) {
                        StringBuilder sb4 = new StringBuilder(str9.length() + 41);
                        sb4.append("All demuxed URLs are empty for playback: ");
                        sb4.append(str9);
                        s90.HFMOOd6dn(sb4.toString());
                        return;
                    }
                    strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                } catch (JSONException unused7) {
                    s90.HFMOOd6dn("Malformed demuxed URL list for playback: ".concat(str9));
                    strArr = new String[]{str8};
                }
            }
            if (num != null) {
                zsVar.y5Wb1RRUB(num.intValue());
            }
            crVar5.v1apS = str8;
            crVar5.LjzdkTaiR = strArr;
            return;
        }
        if (str.equals("touchMove")) {
            Context context3 = zsVar.getContext();
            int whjgU7 = whjgU(context3, map, "dx", 0);
            int whjgU8 = whjgU(context3, map, "UI_dy", 0);
            float f = whjgU7;
            float f2 = whjgU8;
            xq xqVar8 = crVar5.wZgCypW;
            if (xqVar8 != null) {
                xqVar8.qLct9R1Ik(f, f2);
            }
            if (this.f6rOkeW) {
                return;
            }
            zsVar.QVd7WzeM();
            this.f6rOkeW = true;
            return;
        }
        if (!str.equals("volume")) {
            if (str.equals("watermark")) {
                crVar5.f6rOkeW();
                return;
            } else {
                s90.HFMOOd6dn("Unknown video action: ".concat(str));
                return;
            }
        }
        String str10 = (String) map.get("volume");
        if (str10 == null) {
            s90.HFMOOd6dn("Level parameter missing from volume video GMSG.");
            return;
        }
        try {
            float parseFloat3 = Float.parseFloat(str10);
            xq xqVar9 = crVar5.wZgCypW;
            if (xqVar9 == null) {
                return;
            }
            jr jrVar3 = xqVar9.AAWjF6fH;
            jrVar3.UgSSdblux = parseFloat3;
            jrVar3.f6rOkeW();
            xqVar9.u7AVZt5();
        } catch (NumberFormatException unused8) {
            s90.HFMOOd6dn("Could not parse volume parameter from volume video GMSG: ".concat(str10));
        }
    }
}
