package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class MLInfer_zvu5c implements wxsYeFdA7, eDfWaj, qo0 {
    public Object AAWjF6fH;
    public long ADIKda;

    public MLInfer_zvu5c(int i) {
        switch (i) {
            case 2:
                this.AAWjF6fH = new gUgBW1mY(7);
                break;
            case 7:
                this.AAWjF6fH = new ArrayList();
                break;
            case 10:
                this.AAWjF6fH = null;
                this.ADIKda = -1L;
                break;
            default:
                this.ADIKda = Long.MIN_VALUE;
                this.AAWjF6fH = new LinkedHashMap();
                break;
        }
    }

    public static final void VqSO4Lt(da0 da0Var, String str, long j) {
        if (da0Var != null) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.NmW8EW)).booleanValue()) {
                Analytics_xm f6rOkeW = da0Var.f6rOkeW();
                f6rOkeW.kYyJL6z("action", "lat_init");
                f6rOkeW.kYyJL6z(str, Long.toString(j));
                f6rOkeW.nccOKIk2y();
            }
        }
    }

    public void AAWjF6fH(Context context, vQk05GH vqk05gh, boolean Ads_z, cq cqVar, String str, String str2, Runnable runnable, lp0 lp0Var, da0 da0Var, Long l, boolean z2) {
        hp0 hp0Var;
        Exception exc;
        PackageInfo ezDzCv6;
        lp0 lp0Var2 = lp0Var;
        h32 h32Var = h32.YjE2wtb2;
        W5H5um5N w5H5um5N = h32Var.QVd7WzeM;
        W5H5um5N w5H5um5N2 = h32Var.QVd7WzeM;
        w5H5um5N.getClass();
        if (SystemClock.elapsedRealtime() - this.ADIKda < 5000) {
            int i = s90.whjgU;
            s90.HFMOOd6dn("Not retrying to fetch app settings");
            return;
        }
        w5H5um5N2.getClass();
        this.ADIKda = SystemClock.elapsedRealtime();
        if (cqVar != null && !TextUtils.isEmpty(cqVar.l844Z)) {
            long j = cqVar.UgSSdblux;
            w5H5um5N2.getClass();
            if (System.currentTimeMillis() - j <= ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.y3LUwV2)).longValue() && cqVar.pCMOplmOO) {
                return;
            }
        }
        if (context == null) {
            int i2 = s90.whjgU;
            s90.HFMOOd6dn("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            int i3 = s90.whjgU;
            s90.HFMOOd6dn("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.AAWjF6fH = applicationContext;
        hp0 pCMOplmOO = hp0.pCMOplmOO(context, 4);
        pCMOplmOO.f6rOkeW();
        ej VqSO4Lt = h32Var.qLct9R1Ik.VqSO4Lt((Context) this.AAWjF6fH, vqk05gh, lp0Var2);
        Graphics_eUIIUBuip euiiubuip = EffectDef_gFtJR2g0.l844Z;
        UI_gj f6rOkeW = VqSO4Lt.f6rOkeW("google.afma.config.fetchAppSettings", euiiubuip, euiiubuip);
        int i4 = 0;
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("app_id", str);
                } else if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("ad_unit_id", str2);
                }
                jSONObject.put("is_init", Ads_z);
                jSONObject.put("pn", context.getPackageName());
                qc qcVar = PoseTrack_tc.f6rOkeW;
                g5 g5Var = g5.l844Z;
                jSONObject.put("experiment_ids", TextUtils.join(",", g5Var.f6rOkeW.kYyJL6z()));
                jSONObject.put("js", vqk05gh.ADIKda);
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.l4Hvmml8)).booleanValue()) {
                    jSONObject.put("inspector_enabled", z2);
                }
                try {
                    ApplicationInfo applicationInfo = ((Context) this.AAWjF6fH).getApplicationInfo();
                    if (applicationInfo != null && (ezDzCv6 = F2hTx.f6rOkeW(context).ezDzCv6(0, applicationInfo.packageName)) != null) {
                        jSONObject.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, ezDzCv6.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    s90.f6rOkeW("Error fetching PackageInfo.");
                }
                h2YQEP f6rOkeW2 = f6rOkeW.f6rOkeW(jSONObject);
                try {
                    UI_gj gjVar = new UI_gj(l, da0Var, pCMOplmOO, lp0Var2, 2);
                    hp0Var = pCMOplmOO;
                    try {
                        jq jqVar = kq.pCMOplmOO;
                        g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(f6rOkeW2, gjVar, jqVar);
                        if (runnable != null) {
                            ((pq) f6rOkeW2).ADIKda.l844Z(runnable, jqVar);
                        }
                        if (l != null) {
                            ((pq) f6rOkeW2).ADIKda.l844Z(new UI_qs(da0Var, 11, l), jqVar);
                        }
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.y0xDAxG)).booleanValue()) {
                            nxY6Wnl.l844Z(new Ads_z71(nxY6Wnl, i4, new fa1("ConfigLoader.maybeFetchNewAppSettings", 3)), jqVar);
                        } else {
                            EffectDef_L2rF0s4.jFnKp(nxY6Wnl, "ConfigLoader.maybeFetchNewAppSettings", jqVar);
                        }
                    } catch (Exception e) {
                        e = e;
                        exc = e;
                        int i5 = s90.whjgU;
                        s90.l844Z();
                        hp0Var.l844Z(exc);
                        hp0Var.whjgU(false);
                        lp0Var2.whjgU(hp0Var.yzolvGg());
                    }
                } catch (Exception e2) {
                    e = e2;
                    hp0Var = pCMOplmOO;
                    lp0Var2 = lp0Var2;
                }
            } catch (Exception e3) {
                exc = e3;
                hp0Var = pCMOplmOO;
                int UI_i52 = s90.whjgU;
                s90.l844Z();
                hp0Var.l844Z(exc);
                hp0Var.whjgU(false);
                lp0Var2.whjgU(hp0Var.yzolvGg());
            }
        } catch (Exception e4) {
            e = e4;
            hp0Var = pCMOplmOO;
        }
    }

    @Override // defpackage.qs1
    public int ADIKda(byte[] bArr, int i, int i2) {
        return ((wxsYeFdA7) this.AAWjF6fH).ADIKda(bArr, i, i2);
    }

    @Override // defpackage.wxsYeFdA7
    public int ETXmI() {
        return ((wxsYeFdA7) this.AAWjF6fH).ETXmI();
    }

    @Override // defpackage.eDfWaj
    public void EdgpIq(q9tsaq q9tsaqVar) {
        ((eDfWaj) this.AAWjF6fH).EdgpIq(new Z4gNe257(this, q9tsaqVar, q9tsaqVar));
    }

    public float HFMOOd6dn(long j) {
        return Float.intBitsToFloat((int) (((m2OfPOg7) this.AAWjF6fH) == m2OfPOg7.AAWjF6fH ? j >> 32 : j & 4294967295L));
    }

    @Override // defpackage.wxsYeFdA7
    public long K9OlLG() {
        return ((wxsYeFdA7) this.AAWjF6fH).K9OlLG() - this.ADIKda;
    }

    @Override // defpackage.wxsYeFdA7
    public boolean LjzdkTaiR(int i, boolean Ads_z) {
        return ((wxsYeFdA7) this.AAWjF6fH).LjzdkTaiR(i, true);
    }

    @Override // defpackage.wxsYeFdA7
    public void O6GpiiET(byte[] bArr, int i, int i2) {
        ((wxsYeFdA7) this.AAWjF6fH).O6GpiiET(bArr, i, i2);
    }

    @Override // defpackage.wxsYeFdA7
    public void QVd7WzeM() {
        ((wxsYeFdA7) this.AAWjF6fH).QVd7WzeM();
    }

    @Override // defpackage.eDfWaj
    public void UhKhm3qDn() {
        ((eDfWaj) this.AAWjF6fH).UhKhm3qDn();
    }

    public void ezDzCv6() {
        gUgBW1mY gugbw1my = (gUgBW1mY) this.AAWjF6fH;
        gugbw1my.DeqBrqJkz();
        try {
            this.ADIKda++;
        } finally {
            gugbw1my.A05T2PMh();
        }
    }

    public long f6rOkeW(NwW454 nwW454, float f) {
        long pCMOplmOO = GXIrryl0.pCMOplmOO(this.ADIKda, GXIrryl0.HFMOOd6dn(nwW454.ezDzCv6, nwW454.HFMOOd6dn));
        this.ADIKda = pCMOplmOO;
        m2OfPOg7 m2ofpog7 = (m2OfPOg7) this.AAWjF6fH;
        if ((m2ofpog7 == null ? GXIrryl0.l844Z(pCMOplmOO) : Math.abs(HFMOOd6dn(pCMOplmOO))) < f) {
            return 9205357640488583168L;
        }
        long j = this.ADIKda;
        if (m2ofpog7 == null) {
            return GXIrryl0.HFMOOd6dn(this.ADIKda, GXIrryl0.ADIKda(GXIrryl0.ezDzCv6(j, GXIrryl0.l844Z(j)), f));
        }
        float HFMOOd6dn = HFMOOd6dn(j) - (Math.signum(HFMOOd6dn(this.ADIKda)) * f);
        long j2 = this.ADIKda;
        m2OfPOg7 m2ofpog72 = m2OfPOg7.AAWjF6fH;
        float intBitsToFloat = Float.intBitsToFloat((int) (m2ofpog7 == m2ofpog72 ? j2 & 4294967295L : j2 >> 32));
        if (m2ofpog7 == m2ofpog72) {
            return (Float.floatToRawIntBits(HFMOOd6dn) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L);
        }
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(HFMOOd6dn) & 4294967295L);
    }

    @Override // defpackage.wxsYeFdA7
    public void kYyJL6z(byte[] bArr, int i, int i2) {
        ((wxsYeFdA7) this.AAWjF6fH).kYyJL6z(bArr, i, i2);
    }

    @Override // defpackage.eDfWaj
    public Y9v3dfF5 l844Z(int i, int i2) {
        return ((eDfWaj) this.AAWjF6fH).l844Z(i, i2);
    }

    @Override // defpackage.wxsYeFdA7
    public int nccOKIk2y(byte[] bArr, int i, int i2) {
        return ((wxsYeFdA7) this.AAWjF6fH).nccOKIk2y(bArr, i, i2);
    }

    @Override // defpackage.wxsYeFdA7
    public long qLct9R1Ik() {
        return ((wxsYeFdA7) this.AAWjF6fH).qLct9R1Ik() - this.ADIKda;
    }

    @Override // defpackage.wxsYeFdA7
    public void rj2oTU(int i) {
        ((wxsYeFdA7) this.AAWjF6fH).rj2oTU(i);
    }

    @Override // defpackage.wxsYeFdA7
    public boolean u7AVZt5(byte[] bArr, int i, int i2, boolean Ads_z) {
        return ((wxsYeFdA7) this.AAWjF6fH).u7AVZt5(bArr, 0, i2, Ads_z);
    }

    @Override // defpackage.wxsYeFdA7
    public void v1apS(int i) {
        ((wxsYeFdA7) this.AAWjF6fH).v1apS(i);
    }

    @Override // defpackage.wxsYeFdA7
    public boolean wG8XtF(byte[] bArr, int i, int i2, boolean Ads_z) {
        return ((wxsYeFdA7) this.AAWjF6fH).wG8XtF(bArr, i, i2, Ads_z);
    }

    @Override // defpackage.qo0
    public Object wZgCypW(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (((ms1) ((ud0) this.AAWjF6fH).whjgU).rGxYDgGQl()) {
            return null;
        }
        long j = this.ADIKda;
        qa vnhhF08tq = ra.vnhhF08tq();
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).jFnKp(j);
        byte[] whjgU = ((ra) vnhhF08tq.ezDzCv6()).whjgU();
        sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'total_requests'");
        EffectDef_SzY3wFc.vnhhF08tq(sQLiteDatabase, j, whjgU);
        return null;
    }

    public long whjgU() {
        gUgBW1mY gugbw1my = (gUgBW1mY) this.AAWjF6fH;
        gugbw1my.DeqBrqJkz();
        try {
            long j = this.ADIKda;
            this.ADIKda = 0L;
            return j;
        } finally {
            gugbw1my.A05T2PMh();
        }
    }

    @Override // defpackage.wxsYeFdA7
    public long yzolvGg() {
        return ((wxsYeFdA7) this.AAWjF6fH).yzolvGg() - this.ADIKda;
    }

    public /* synthetic */ MLInfer_zvu5c(Object obj, long j) {
        this.AAWjF6fH = obj;
        this.ADIKda = j;
    }

    public MLInfer_zvu5c(wxsYeFdA7 wxsyefda7, long j) {
        this.AAWjF6fH = wxsyefda7;
        PoseTrack_ATPsxy9L.IexGxNR(wxsyefda7.K9OlLG() >= j);
        this.ADIKda = j;
    }

    public /* synthetic */ MLInfer_zvu5c(long j, Object obj) {
        this.ADIKda = j;
        this.AAWjF6fH = obj;
    }
}
