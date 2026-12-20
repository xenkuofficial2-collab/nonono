package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class te0 {
    public final String ezDzCv6;
    public bn0 ul9uLJUM = null;
    public zm0 l844Z = null;
    public k42 UgSSdblux = null;
    public final Map whjgU = Collections.synchronizedMap(new HashMap());
    public final List f6rOkeW = Collections.synchronizedList(new ArrayList());

    public te0(String str) {
        this.ezDzCv6 = str;
    }

    public static String ul9uLJUM(zm0 zm0Var) {
        return ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VE9pta3)).booleanValue() ? zm0Var.ICM9sxe : zm0Var.LjzdkTaiR;
    }

    public final void ezDzCv6(zm0 zm0Var, long j, Ads_q90 q90Var, boolean Ads_z) {
        String ul9uLJUM = ul9uLJUM(zm0Var);
        Map map = this.whjgU;
        if (map.containsKey(ul9uLJUM)) {
            if (this.l844Z == null) {
                this.l844Z = zm0Var;
            }
            k42 k42Var = (k42) map.get(ul9uLJUM);
            k42Var.AAWjF6fH = j;
            k42Var.QVd7WzeM = q90Var;
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.eR8kdLLD)).booleanValue() && Ads_z) {
                this.UgSSdblux = k42Var;
            }
        }
    }

    public final void f6rOkeW(zm0 zm0Var) {
        String ul9uLJUM = ul9uLJUM(zm0Var);
        Map map = this.whjgU;
        Object obj = map.get(ul9uLJUM);
        List list = this.f6rOkeW;
        int indexOf = list.indexOf(obj);
        if (indexOf < 0 || indexOf >= map.size()) {
            indexOf = list.indexOf(this.UgSSdblux);
        }
        if (indexOf < 0 || indexOf >= map.size()) {
            return;
        }
        this.UgSSdblux = (k42) list.get(indexOf);
        while (true) {
            indexOf++;
            if (indexOf >= list.size()) {
                return;
            }
            k42 k42Var = (k42) list.get(indexOf);
            k42Var.AAWjF6fH = 0L;
            k42Var.QVd7WzeM = null;
        }
    }

    public final synchronized void whjgU(zm0 zm0Var, int i) {
        Map map = this.whjgU;
        String ul9uLJUM = ul9uLJUM(zm0Var);
        if (map.containsKey(ul9uLJUM)) {
            return;
        }
        Bundle bundle = new Bundle();
        JSONObject jSONObject = zm0Var.v1apS;
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                bundle.putString(next, jSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
        k42 k42Var = new k42(zm0Var.JDp16, 0L, null, bundle, zm0Var.rDKpR1, zm0Var.lfEweIeJ, zm0Var.j8bBm6Bc, zm0Var.Nz1TwXGk);
        try {
            this.f6rOkeW.add(i, k42Var);
        } catch (IndexOutOfBoundsException e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdapterResponseInfoCollector.addAdapterResponseInfoEntryAtLocation", e);
        }
        this.whjgU.put(ul9uLJUM, k42Var);
    }
}
