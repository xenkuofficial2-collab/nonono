package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.InputEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_gj implements o71 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object l844Z;
    public final Object ul9uLJUM;
    public final Object whjgU;

    public UI_gj(HbE13TyMD hbE13TyMD, String str, dj djVar, cj cjVar) {
        this.f6rOkeW = 0;
        this.l844Z = hbE13TyMD;
        this.whjgU = str;
        this.ul9uLJUM = djVar;
        this.ezDzCv6 = cjVar;
    }

    public h2YQEP f6rOkeW(Object obj) {
        pq pqVar = new pq();
        vi ezDzCv6 = ((HbE13TyMD) this.l844Z).ezDzCv6();
        s90.f6rOkeW("callJs > getEngine: Promise created");
        ezDzCv6.QVd7WzeM(new Graphics_hp(this, ezDzCv6, obj, pqVar, false, 13), new MediaCodec_y40(17, this, pqVar, ezDzCv6));
        return pqVar;
    }

    @Override // defpackage.o71
    public final h2YQEP wZgCypW(Object obj) {
        h2YQEP j8bBm6Bc;
        c81 YjE2wtb2;
        int i = 0;
        switch (this.f6rOkeW) {
            case 0:
                return f6rOkeW(obj);
            case 1:
                sw swVar = (sw) this.ezDzCv6;
                Uri.Builder builder = (Uri.Builder) this.ul9uLJUM;
                String str = (String) this.whjgU;
                InputEvent inputEvent = (InputEvent) this.l844Z;
                if (((Integer) obj).intValue() != 1) {
                    builder.appendQueryParameter((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UVOsn2il), "10");
                    return PoseTrack_fr1.YjE2wtb2(builder.toString());
                }
                Uri.Builder buildUpon = builder.build().buildUpon();
                qc qcVar = PoseTrack_tc.oBEEshgjQ;
                Ads_sc scVar = g5.l844Z.ezDzCv6;
                buildUpon.appendQueryParameter((String) scVar.f6rOkeW(qcVar), "1");
                buildUpon.appendQueryParameter((String) scVar.f6rOkeW(PoseTrack_tc.UVOsn2il), "12");
                if (str.contains((CharSequence) scVar.f6rOkeW(PoseTrack_tc.UZU7M0Kz))) {
                    buildUpon.authority((String) scVar.f6rOkeW(PoseTrack_tc.jcTOC));
                }
                me0 me0Var = swVar.ezDzCv6;
                Uri build = buildUpon.build();
                me0Var.getClass();
                try {
                    qx9TyZzY qx9tyzzy = me0Var.f6rOkeW;
                    Objects.requireNonNull(qx9tyzzy);
                    j8bBm6Bc = qx9tyzzy.ezDzCv6(build, inputEvent);
                } catch (Exception e) {
                    j8bBm6Bc = PoseTrack_fr1.j8bBm6Bc(e);
                }
                return PoseTrack_fr1.nxY6Wnl(v71.rj2oTU(j8bBm6Bc), new th(2, builder), swVar.UgSSdblux);
            case 2:
                Long l = (Long) this.ezDzCv6;
                da0 da0Var = (da0) this.ul9uLJUM;
                hp0 hp0Var = (hp0) this.l844Z;
                lp0 lp0Var = (lp0) this.whjgU;
                JSONObject jSONObject = (JSONObject) obj;
                boolean optBoolean = jSONObject.optBoolean("isSuccessful", false);
                if (optBoolean) {
                    String string = jSONObject.getString("appSettingsJson");
                    h32 h32Var = h32.YjE2wtb2;
                    ms1 HFMOOd6dn = h32Var.pCMOplmOO.HFMOOd6dn();
                    HFMOOd6dn.ADIKda();
                    synchronized (HFMOOd6dn.f6rOkeW) {
                        try {
                            h32Var.QVd7WzeM.getClass();
                            long currentTimeMillis = System.currentTimeMillis();
                            if (string != null && !string.equals(HFMOOd6dn.LyrUgTu.l844Z)) {
                                HFMOOd6dn.LyrUgTu = new cq(currentTimeMillis, string);
                                SharedPreferences.Editor editor = HFMOOd6dn.HFMOOd6dn;
                                if (editor != null) {
                                    editor.putString("app_settings_json", string);
                                    HFMOOd6dn.HFMOOd6dn.putLong("app_settings_last_update_ms", currentTimeMillis);
                                    HFMOOd6dn.HFMOOd6dn.apply();
                                }
                                HFMOOd6dn.AAWjF6fH();
                                ArrayList arrayList = HFMOOd6dn.ezDzCv6;
                                int size = arrayList.size();
                                while (i < size) {
                                    Object obj2 = arrayList.get(i);
                                    i++;
                                    ((Runnable) obj2).run();
                                }
                            }
                            HFMOOd6dn.LyrUgTu.UgSSdblux = currentTimeMillis;
                        } finally {
                        }
                    }
                    if (l != null) {
                        h32.YjE2wtb2.QVd7WzeM.getClass();
                        MLInfer_zvu5c.VqSO4Lt(da0Var, "cld_s", SystemClock.elapsedRealtime() - l.longValue());
                    }
                }
                String optString = jSONObject.optString("errorReason", "");
                if (!TextUtils.isEmpty(optString)) {
                    hp0Var.vnhhF08tq(optString);
                }
                hp0Var.whjgU(optBoolean);
                lp0Var.whjgU(hp0Var.yzolvGg());
                return c81.AAWjF6fH;
            case 3:
                Graphics_g70 g70Var = (Graphics_g70) this.ezDzCv6;
                String str2 = (String) this.whjgU;
                zo zoVar = (zo) this.ul9uLJUM;
                y4 y4Var = (y4) this.l844Z;
                g70Var.getClass();
                un unVar = h32.YjE2wtb2.ul9uLJUM;
                UI_zs pCMOplmOO = un.pCMOplmOO(g70Var.f6rOkeW, new C9ZOf8Kr8(0, 0, 0), "native-omid", false, false, g70Var.ezDzCv6, null, g70Var.ul9uLJUM, null, g70Var.l844Z, g70Var.UgSSdblux, null, null, g70Var.K9OlLG, g70Var.VqSO4Lt, g70Var.yzolvGg);
                fa faVar = new fa(pCMOplmOO);
                pCMOplmOO.WfEYtijf().wZgCypW = new UI_kt(4, faVar);
                pCMOplmOO.loadData(Base64.encodeToString(str2.getBytes(), 1), "text/html", "base64");
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aVT8UTdKa)).booleanValue()) {
                    if (zoVar != null) {
                        pCMOplmOO.WfEYtijf().lfEweIeJ = zoVar;
                    }
                    pCMOplmOO.WfEYtijf().JDp16 = y4Var;
                }
                return faVar;
            case 4:
                UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) this.ezDzCv6;
                return PoseTrack_fr1.nxY6Wnl(((dd0) this.ul9uLJUM).HFMOOd6dn((pn) this.l844Z), (o71) this.whjgU, (jq) sfPYoFu.AAWjF6fH);
            case 5:
                eg0 eg0Var = (eg0) this.ezDzCv6;
                zm0 zm0Var = (zm0) this.ul9uLJUM;
                in0 in0Var = (in0) this.l844Z;
                oe0 oe0Var = (oe0) this.whjgU;
                hp0 pCMOplmOO2 = hp0.pCMOplmOO(eg0Var.AAWjF6fH, 12);
                pCMOplmOO2.LyrUgTu(zm0Var.JDp16);
                pCMOplmOO2.f6rOkeW();
                h2YQEP DeqBrqJkz = PoseTrack_fr1.DeqBrqJkz(oe0Var.whjgU(in0Var, zm0Var), zm0Var.NypfFTf, TimeUnit.MILLISECONDS, eg0Var.UgSSdblux);
                eg0Var.pCMOplmOO.whjgU(in0Var, zm0Var, DeqBrqJkz, eg0Var.ezDzCv6);
                EffectDef_s4NUsDJA4.jFnKp(DeqBrqJkz, eg0Var.QVd7WzeM, pCMOplmOO2, false);
                return DeqBrqJkz;
            case 6:
                cs0 cs0Var = (cs0) this.ezDzCv6;
                yc0 yc0Var = (yc0) this.ul9uLJUM;
                UI_SfPYoFu sfPYoFu2 = (UI_SfPYoFu) this.l844Z;
                wl0 wl0Var = (wl0) this.whjgU;
                fo0 fo0Var = (fo0) obj;
                synchronized (cs0Var) {
                    try {
                        cs0Var.whjgU = true;
                        fo0Var.f6rOkeW = (x00) ((l10) yc0Var.AAWjF6fH).AAWjF6fH;
                        if (cs0Var.f6rOkeW) {
                            YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(new lo0(fo0Var, wl0Var));
                        } else {
                            sfPYoFu2.K9OlLG(wl0Var.HFMOOd6dn, fo0Var);
                            YjE2wtb2 = c81.AAWjF6fH;
                        }
                    } finally {
                    }
                }
                return YjE2wtb2;
            case 7:
                return ((UI_ix0) ((xv0) this.ezDzCv6).whjgU.UgSSdblux.get()).whjgU((Context) this.ul9uLJUM, (View) this.l844Z, (Activity) this.whjgU);
            default:
                return ((UI_ix0) ((xv0) this.ezDzCv6).whjgU.UgSSdblux.get()).HFMOOd6dn((Context) this.ul9uLJUM, (String) this.whjgU, (View) this.l844Z);
        }
    }

    public /* synthetic */ UI_gj(int i, Object obj, Object obj2, Object obj3, String str) {
        this.f6rOkeW = i;
        this.ezDzCv6 = obj;
        this.ul9uLJUM = obj2;
        this.whjgU = str;
        this.l844Z = obj3;
    }

    public /* synthetic */ UI_gj(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f6rOkeW = i;
        this.ezDzCv6 = obj;
        this.ul9uLJUM = obj2;
        this.l844Z = obj3;
        this.whjgU = obj4;
    }

    public /* synthetic */ UI_gj(Graphics_g70 g70Var, String str, zo zoVar, y4 y4Var) {
        this.f6rOkeW = 3;
        this.ezDzCv6 = g70Var;
        this.whjgU = str;
        this.ul9uLJUM = zoVar;
        this.l844Z = y4Var;
    }
}
