package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class sb0 {
    public final Context AAWjF6fH;
    public final String ADIKda;
    public final kj HFMOOd6dn;
    public JSONObject K9OlLG;
    public boolean O6GpiiET;
    public final String QVd7WzeM;
    public final UI_zb0 UgSSdblux;
    public final hb0 ezDzCv6;
    public final Ads_tb0 f6rOkeW;
    public final Graphics_Hew5naon l844Z;
    public final kj pCMOplmOO;
    public int rGxYDgGQl;
    public boolean rj2oTU;
    public final mb0 ul9uLJUM;
    public final cc0 whjgU;
    public final HashMap ETXmI = new HashMap();
    public final HashMap yzolvGg = new HashMap();
    public final HashMap LyrUgTu = new HashMap();
    public String wZgCypW = "{}";
    public long VqSO4Lt = Long.MAX_VALUE;
    public nb0 qLct9R1Ik = nb0.ADIKda;
    public rb0 v1apS = rb0.ADIKda;
    public long LjzdkTaiR = 0;
    public String kYyJL6z = "";

    public sb0(Ads_tb0 tb0Var, cc0 cc0Var, hb0 hb0Var, Context context, vQk05GH vqk05gh, mb0 mb0Var, UI_zb0 zb0Var, kj kjVar, kj kjVar2, String str) {
        this.f6rOkeW = tb0Var;
        this.whjgU = cc0Var;
        this.ezDzCv6 = hb0Var;
        Graphics_Hew5naon hew5naon = new Graphics_Hew5naon();
        hew5naon.yzolvGg = "";
        hew5naon.QVd7WzeM = context;
        hew5naon.ETXmI = context.getApplicationInfo();
        qc qcVar = PoseTrack_tc.eWAvqcxt8;
        g5 g5Var = g5.l844Z;
        hew5naon.ADIKda = ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue();
        hew5naon.AAWjF6fH = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.Gq03adhQz)).intValue();
        this.l844Z = hew5naon;
        this.ADIKda = vqk05gh.ADIKda;
        this.QVd7WzeM = str;
        this.ul9uLJUM = mb0Var;
        this.UgSSdblux = zb0Var;
        this.HFMOOd6dn = kjVar;
        this.pCMOplmOO = kjVar2;
        this.AAWjF6fH = context;
        h32.YjE2wtb2.wZgCypW.HFMOOd6dn = this;
    }

    public final void AAWjF6fH() {
        String str;
        String str2;
        this.O6GpiiET = true;
        mb0 mb0Var = this.ul9uLJUM;
        mb0Var.getClass();
        Ads_kb0 kb0Var = new Ads_kb0(0, mb0Var);
        Ads_eb0 eb0Var = mb0Var.f6rOkeW;
        eb0Var.getClass();
        eb0Var.l844Z.ADIKda.l844Z(new UI_ut(eb0Var, 12, kb0Var), eb0Var.AAWjF6fH);
        this.f6rOkeW.QVd7WzeM = this;
        this.whjgU.UgSSdblux = this;
        this.ezDzCv6.ADIKda = this;
        this.UgSSdblux.LyrUgTu = this;
        qc qcVar = PoseTrack_tc.Oy4LmH;
        g5 g5Var = g5.l844Z;
        if (!TextUtils.isEmpty((CharSequence) g5Var.ezDzCv6.f6rOkeW(qcVar))) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.AAWjF6fH);
            List asList = Arrays.asList(((String) g5Var.ezDzCv6.f6rOkeW(qcVar)).split(","));
            kj kjVar = this.HFMOOd6dn;
            kjVar.ezDzCv6 = asList;
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(kjVar);
            Iterator it = asList.iterator();
            while (it.hasNext()) {
                kjVar.onSharedPreferenceChanged(defaultSharedPreferences, (String) it.next());
            }
        }
        qc qcVar2 = PoseTrack_tc.gtauzr;
        if (!TextUtils.isEmpty((CharSequence) g5Var.ezDzCv6.f6rOkeW(qcVar2))) {
            SharedPreferences sharedPreferences = this.AAWjF6fH.getSharedPreferences("admob", 0);
            List asList2 = Arrays.asList(((String) g5Var.ezDzCv6.f6rOkeW(qcVar2)).split(","));
            kj kjVar2 = this.pCMOplmOO;
            kjVar2.ezDzCv6 = asList2;
            sharedPreferences.registerOnSharedPreferenceChangeListener(kjVar2);
            Iterator it2 = asList2.iterator();
            while (it2.hasNext()) {
                kjVar2.onSharedPreferenceChanged(sharedPreferences, (String) it2.next());
            }
        }
        ms1 HFMOOd6dn = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn();
        HFMOOd6dn.ADIKda();
        synchronized (HFMOOd6dn.f6rOkeW) {
            str = HFMOOd6dn.kYyJL6z;
        }
        synchronized (this) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HFMOOd6dn(jSONObject.optBoolean("isTestMode", false), false);
                    pCMOplmOO((nb0) Enum.valueOf(nb0.class, jSONObject.optString("gesture", "NONE")), false);
                    this.wZgCypW = jSONObject.optString("networkExtras", "{}");
                    this.VqSO4Lt = jSONObject.optLong("networkExtrasExpirationSecs", Long.MAX_VALUE);
                } catch (JSONException unused) {
                }
            }
        }
        ms1 HFMOOd6dn2 = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn();
        HFMOOd6dn2.ADIKda();
        synchronized (HFMOOd6dn2.f6rOkeW) {
            str2 = HFMOOd6dn2.efpUr;
        }
        this.kYyJL6z = str2;
    }

    public final synchronized JSONObject ADIKda() {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject();
            for (Map.Entry entry : this.ETXmI.entrySet()) {
                JSONArray jSONArray = new JSONArray();
                for (jb0 jb0Var : (List) entry.getValue()) {
                    if (jb0Var.yzolvGg != ib0.ADIKda) {
                        jSONArray.put(jb0Var.f6rOkeW());
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject.put((String) entry.getKey(), jSONArray);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public final synchronized void ETXmI() {
        SensorManager sensorManager;
        Sensor sensor;
        try {
            int ordinal = this.qLct9R1Ik.ordinal();
            if (ordinal == 1) {
                cc0 cc0Var = this.whjgU;
                synchronized (cc0Var) {
                    try {
                        if (cc0Var.HFMOOd6dn) {
                            SensorManager sensorManager2 = cc0Var.whjgU;
                            if (sensorManager2 != null) {
                                sensorManager2.unregisterListener(cc0Var, cc0Var.ezDzCv6);
                                s90.f6rOkeW("Stopped listening for shake gestures.");
                            }
                            cc0Var.HFMOOd6dn = false;
                        }
                    } finally {
                    }
                }
                return;
            }
            if (ordinal != 2) {
                return;
            }
            hb0 hb0Var = this.ezDzCv6;
            synchronized (hb0Var) {
                try {
                    if (hb0Var.AAWjF6fH && (sensorManager = hb0Var.f6rOkeW) != null && (sensor = hb0Var.whjgU) != null) {
                        sensorManager.unregisterListener(hb0Var, sensor);
                        hb0Var.AAWjF6fH = false;
                        s90.f6rOkeW("Stopped listening for flick gestures.");
                    }
                } finally {
                }
            }
            return;
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:3:0x0001, B:9:0x0006, B:11:0x000a, B:13:0x001c, B:16:0x0029, B:18:0x0038, B:22:0x002d, B:24:0x0033), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void HFMOOd6dn(boolean Ads_z, boolean z2) {
        try {
            if (this.rj2oTU != Ads_z) {
                this.rj2oTU = Ads_z;
                if (Ads_z) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue()) {
                        if (!h32.YjE2wtb2.wZgCypW.HFMOOd6dn()) {
                        }
                    }
                    QVd7WzeM();
                    if (z2) {
                        yzolvGg();
                        return;
                    }
                }
                if (!UgSSdblux()) {
                    ETXmI();
                }
                if (z2) {
                }
            }
        } finally {
        }
    }

    public final synchronized void QVd7WzeM() {
        int ordinal = this.qLct9R1Ik.ordinal();
        if (ordinal == 1) {
            this.whjgU.whjgU();
        } else {
            if (ordinal != 2) {
                return;
            }
            this.ezDzCv6.whjgU();
        }
    }

    public final synchronized boolean UgSSdblux() {
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue();
        boolean Ads_z = this.rj2oTU;
        if (!booleanValue) {
            return Ads_z;
        }
        if (!Ads_z) {
            if (!h32.YjE2wtb2.wZgCypW.HFMOOd6dn()) {
                return false;
            }
        }
        return true;
    }

    public final synchronized void ezDzCv6(String str, jb0 jb0Var) {
        qc qcVar = PoseTrack_tc.ETDAQXR;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() && UgSSdblux()) {
            if (this.rGxYDgGQl >= ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.T7yOJhhY)).intValue()) {
                int i = s90.whjgU;
                s90.HFMOOd6dn("Maximum number Ads_of ad requests stored reached. Dropping the current request.");
                return;
            }
            HashMap hashMap = this.ETXmI;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, new ArrayList());
            }
            this.rGxYDgGQl++;
            ((List) hashMap.get(str)).add(jb0Var);
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.MJccBRGxk)).booleanValue()) {
                String str2 = jb0Var.QVd7WzeM;
                this.yzolvGg.put(str2, jb0Var);
                HashMap hashMap2 = this.LyrUgTu;
                if (hashMap2.containsKey(str2)) {
                    List list = (List) hashMap2.get(str2);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((pq) it.next()).f6rOkeW(jb0Var);
                    }
                    list.clear();
                }
            }
        }
    }

    public final void f6rOkeW() {
        String str;
        boolean Ads_z;
        qc qcVar = PoseTrack_tc.ETDAQXR;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue()) {
                ms1 HFMOOd6dn = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn();
                HFMOOd6dn.ADIKda();
                synchronized (HFMOOd6dn.f6rOkeW) {
                    Ads_z = HFMOOd6dn.u7AVZt5;
                }
                if (Ads_z) {
                    AAWjF6fH();
                    return;
                }
            }
            ms1 HFMOOd6dn2 = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn();
            HFMOOd6dn2.ADIKda();
            synchronized (HFMOOd6dn2.f6rOkeW) {
                str = HFMOOd6dn2.kYyJL6z;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                if (new JSONObject(str).optBoolean("isTestMode", false)) {
                    AAWjF6fH();
                }
            } catch (JSONException unused) {
            }
        }
    }

    public final synchronized void l844Z(j30 j30Var, rb0 rb0Var) {
        if (!UgSSdblux()) {
            try {
                j30Var.tPiw8(PoseTrack_qaKvrPKX.BeCsUfuE(18, null, null));
                return;
            } catch (RemoteException unused) {
                int i = s90.whjgU;
                s90.HFMOOd6dn("Ad inspector cannot be opened because the device Net_is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
                return;
            }
        }
        int i2 = 1;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ETDAQXR)).booleanValue()) {
            this.v1apS = rb0Var;
            this.f6rOkeW.f6rOkeW(j30Var, new zg(this, i2), new Ads_ng(4, this.UgSSdblux), new zg(this, 0));
            return;
        } else {
            try {
                j30Var.tPiw8(PoseTrack_qaKvrPKX.BeCsUfuE(1, null, null));
                return;
            } catch (RemoteException unused2) {
                int i3 = s90.whjgU;
                s90.HFMOOd6dn("Ad inspector had an internal error.");
                return;
            }
        }
    }

    public final synchronized void pCMOplmOO(nb0 nb0Var, boolean Ads_z) {
        try {
            if (this.qLct9R1Ik != nb0Var) {
                if (UgSSdblux()) {
                    ETXmI();
                }
                this.qLct9R1Ik = nb0Var;
                if (UgSSdblux()) {
                    QVd7WzeM();
                }
                if (Ads_z) {
                    yzolvGg();
                }
            }
        } finally {
        }
    }

    public final synchronized pq ul9uLJUM(String str) {
        pq pqVar;
        try {
            pqVar = new pq();
            HashMap hashMap = this.yzolvGg;
            if (hashMap.containsKey(str)) {
                pqVar.f6rOkeW((jb0) hashMap.get(str));
            } else {
                HashMap hashMap2 = this.LyrUgTu;
                if (!hashMap2.containsKey(str)) {
                    hashMap2.put(str, new ArrayList());
                }
                ((List) hashMap2.get(str)).add(pqVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return pqVar;
    }

    public final void whjgU(boolean Ads_z) {
        if (!this.O6GpiiET && Ads_z) {
            AAWjF6fH();
        }
        HFMOOd6dn(Ads_z, true);
    }

    public final void yzolvGg() {
        String jSONObject;
        h32 h32Var = h32.YjE2wtb2;
        ms1 HFMOOd6dn = h32Var.pCMOplmOO.HFMOOd6dn();
        synchronized (this) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("isTestMode", this.rj2oTU);
                jSONObject2.put("gesture", this.qLct9R1Ik);
                long j = this.VqSO4Lt;
                h32Var.QVd7WzeM.getClass();
                if (j > System.currentTimeMillis() / 1000) {
                    jSONObject2.put("networkExtras", this.wZgCypW);
                    jSONObject2.put("networkExtrasExpirationSecs", this.VqSO4Lt);
                }
            } catch (JSONException unused) {
            }
            jSONObject = jSONObject2.toString();
        }
        HFMOOd6dn.getClass();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ETDAQXR)).booleanValue()) {
            HFMOOd6dn.ADIKda();
            synchronized (HFMOOd6dn.f6rOkeW) {
                try {
                    if (HFMOOd6dn.kYyJL6z.equals(jSONObject)) {
                        return;
                    }
                    HFMOOd6dn.kYyJL6z = jSONObject;
                    SharedPreferences.Editor editor = HFMOOd6dn.HFMOOd6dn;
                    if (editor != null) {
                        editor.putString("inspector_info", jSONObject);
                        HFMOOd6dn.HFMOOd6dn.apply();
                    }
                    HFMOOd6dn.AAWjF6fH();
                } finally {
                }
            }
        }
    }
}
