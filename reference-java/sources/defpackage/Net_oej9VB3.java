package defpackage;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Net_oej9VB3 {
    public final UI_un0 AAWjF6fH;
    public final oPISZ ADIKda;
    public final TqYTJzTK4 HFMOOd6dn;
    public final UI_ktUO5n5xH QVd7WzeM;
    public final Net_bTOPMZH UgSSdblux;
    public final Ynvd67L ezDzCv6;
    public final ao9g51FtR f6rOkeW;
    public final Ynvd67L l844Z;
    public final bCaxHSD pCMOplmOO;
    public final Ynvd67L ul9uLJUM;
    public final Executor whjgU;

    public Net_oej9VB3(oPISZ opisz, ao9g51FtR ao9g51ftr, Executor executor, Ynvd67L ynvd67L, Ynvd67L ynvd67L2, Ynvd67L ynvd67L3, Net_bTOPMZH btopmzh, TqYTJzTK4 tqYTJzTK4, bCaxHSD bcaxhsd, UI_un0 un0Var, UI_ktUO5n5xH ktuo5n5xh) {
        this.ADIKda = opisz;
        this.f6rOkeW = ao9g51ftr;
        this.whjgU = executor;
        this.ezDzCv6 = ynvd67L;
        this.ul9uLJUM = ynvd67L2;
        this.l844Z = ynvd67L3;
        this.UgSSdblux = btopmzh;
        this.HFMOOd6dn = tqYTJzTK4;
        this.pCMOplmOO = bcaxhsd;
        this.AAWjF6fH = un0Var;
        this.QVd7WzeM = ktuo5n5xh;
    }

    public static ArrayList HFMOOd6dn(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.getString(next));
            }
            arrayList.add(hashMap);
        }
        return arrayList;
    }

    public final void UgSSdblux(Map map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                hashMap.put((String) entry.getKey(), new String((byte[]) value));
            } else {
                hashMap.put((String) entry.getKey(), value.toString());
            }
        }
        try {
            MediaCodec_rgehlSVK ul9uLJUM = ilvUW61U.ul9uLJUM();
            ul9uLJUM.whjgU = new JSONObject(hashMap);
            this.l844Z.ul9uLJUM(ul9uLJUM.f6rOkeW()).QVd7WzeM(elHverp4.ADIKda, new Analytics_hLre3N(11));
        } catch (JSONException unused) {
            PoseTrack_RG1xsfDXV.wZgCypW(null);
        }
    }

    public final WmpTJLf ezDzCv6() {
        WmpTJLf wmpTJLf;
        bCaxHSD bcaxhsd = this.pCMOplmOO;
        synchronized (bcaxhsd.whjgU) {
            try {
                bcaxhsd.f6rOkeW.getLong("last_fetch_time_in_millis", -1L);
                int i = bcaxhsd.f6rOkeW.getInt("last_fetch_status", 0);
                long j = bcaxhsd.f6rOkeW.getLong("fetch_timeout_in_seconds", 60L);
                if (j < 0) {
                    throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d Net_is an invalid argument", Long.valueOf(j)));
                }
                long j2 = bcaxhsd.f6rOkeW.getLong("minimum_fetch_interval_in_seconds", 43200L);
                if (j2 < 0) {
                    throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j2 + " Net_is an invalid argument");
                }
                wmpTJLf = new WmpTJLf(i);
            } catch (Throwable th) {
                throw th;
            }
        }
        return wmpTJLf;
    }

    public final w42 f6rOkeW() {
        w42 whjgU = this.ul9uLJUM.whjgU();
        w42 whjgU2 = this.l844Z.whjgU();
        w42 whjgU3 = this.ezDzCv6.whjgU();
        WorkMgr_qeJE77ACV qeje77acv = new WorkMgr_qeJE77ACV(2, this);
        Executor executor = this.whjgU;
        w42 QVd7WzeM = PoseTrack_RG1xsfDXV.QVd7WzeM(qeje77acv, executor);
        Net_H9416mMY h9416mMY = (Net_H9416mMY) this.ADIKda;
        return PoseTrack_RG1xsfDXV.v1apS(whjgU, whjgU2, whjgU3, QVd7WzeM, h9416mMY.ezDzCv6(), h9416mMY.ul9uLJUM()).l844Z(executor, new Net_UkNN4wF(8, QVd7WzeM));
    }

    public final void l844Z(boolean Ads_z) {
        HttpURLConnection httpURLConnection;
        UI_un0 un0Var = this.AAWjF6fH;
        synchronized (un0Var) {
            Net_tKiDvJSY tkidvjsy = (Net_tKiDvJSY) un0Var.QVd7WzeM;
            synchronized (tkidvjsy.VqSO4Lt) {
                try {
                    tkidvjsy.l844Z = Ads_z;
                    if (Ads_z && (httpURLConnection = tkidvjsy.UgSSdblux) != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!Ads_z) {
                un0Var.pCMOplmOO();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final K6fzuJ ul9uLJUM(String str) {
        String string;
        TqYTJzTK4 tqYTJzTK4 = this.HFMOOd6dn;
        ilvUW61U ezDzCv6 = tqYTJzTK4.ezDzCv6.ezDzCv6();
        String str2 = null;
        if (ezDzCv6 != null) {
            try {
                string = ezDzCv6.whjgU.getString(str);
            } catch (JSONException unused) {
            }
            if (string != null) {
                ilvUW61U ezDzCv62 = tqYTJzTK4.ul9uLJUM.ezDzCv6();
                if (ezDzCv62 != null) {
                    try {
                        str2 = ezDzCv62.whjgU.getString(str);
                    } catch (JSONException unused2) {
                    }
                }
                return str2 != null ? new K6fzuJ(str2, 1) : new K6fzuJ("", 0);
            }
            ilvUW61U ezDzCv63 = tqYTJzTK4.ezDzCv6.ezDzCv6();
            if (ezDzCv63 != null) {
                synchronized (tqYTJzTK4.f6rOkeW) {
                    try {
                        Iterator it = tqYTJzTK4.f6rOkeW.iterator();
                        while (it.hasNext()) {
                            tqYTJzTK4.whjgU.execute(new Graphics_lLZOWzJQI((Dx7yLpgp) it.next(), str, ezDzCv63));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return new K6fzuJ(string, 2);
        }
        string = null;
        if (string != null) {
        }
    }

    public final w42 whjgU() {
        Net_bTOPMZH btopmzh = this.UgSSdblux;
        long j = ((bCaxHSD) btopmzh.wZgCypW).f6rOkeW.getLong("minimum_fetch_interval_in_seconds", 43200L);
        HashMap hashMap = new HashMap((Map) btopmzh.K9OlLG);
        hashMap.put("X-Firebase-RC-Fetch-Type", "BASE/1");
        return ((Ynvd67L) btopmzh.yzolvGg).whjgU().UgSSdblux((Executor) btopmzh.QVd7WzeM, new C8L3r(btopmzh, j, hashMap)).QVd7WzeM(elHverp4.ADIKda, new Analytics_hLre3N(10)).QVd7WzeM(this.whjgU, new g0gSAS22c(this, 1, false));
    }
}
