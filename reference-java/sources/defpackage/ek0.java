package defpackage;

import android.os.Bundle;
import android.util.Base64;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ek0 implements qk0 {
    public final /* synthetic */ int f6rOkeW;
    public final HashMap whjgU;

    public /* synthetic */ ek0(HashMap hashMap, int i) {
        this.f6rOkeW = i;
        this.whjgU = hashMap;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        int i = this.f6rOkeW;
        HashMap hashMap = this.whjgU;
        switch (i) {
            case 0:
                Bundle bundle = (Bundle) obj;
                if (!hashMap.isEmpty()) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.jHOMB)).booleanValue()) {
                        r81 efpUr = u81.efpUr();
                        for (Map.Entry entry : hashMap.entrySet()) {
                            ArrayDeque arrayDeque = (ArrayDeque) entry.getValue();
                            if (!arrayDeque.isEmpty()) {
                                oa0 oa0Var = (oa0) entry.getKey();
                                int i2 = oa0Var.whjgU;
                                int i3 = 1;
                                if (i2 != 0) {
                                    if (i2 != 1) {
                                        i3 = 3;
                                        if (i2 != 2) {
                                            i3 = i2 != 3 ? 0 : 4;
                                        }
                                    } else {
                                        i3 = 2;
                                    }
                                }
                                if (i3 != 0) {
                                    p81 nccOKIk2y = q81.nccOKIk2y();
                                    long j = oa0Var.f6rOkeW;
                                    nccOKIk2y.whjgU();
                                    ((q81) nccOKIk2y.AAWjF6fH).efpUr(j);
                                    nccOKIk2y.whjgU();
                                    ((q81) nccOKIk2y.AAWjF6fH).wG8XtF(i3);
                                    q81 q81Var = (q81) nccOKIk2y.ezDzCv6();
                                    s81 nccOKIk2y2 = t81.nccOKIk2y();
                                    nccOKIk2y2.whjgU();
                                    ((t81) nccOKIk2y2.AAWjF6fH).efpUr(q81Var);
                                    nccOKIk2y2.whjgU();
                                    ((t81) nccOKIk2y2.AAWjF6fH).wG8XtF(arrayDeque);
                                    efpUr.whjgU();
                                    ((u81) efpUr.AAWjF6fH).wG8XtF((t81) nccOKIk2y2.ezDzCv6());
                                }
                            }
                        }
                        u81 u81Var = (u81) efpUr.ezDzCv6();
                        if (u81Var.nccOKIk2y() > 0) {
                            bundle.putString("ods", Base64.encodeToString(u81Var.whjgU(), 11));
                            break;
                        }
                    } else {
                        JSONArray jSONArray = new JSONArray();
                        for (Map.Entry entry2 : hashMap.entrySet()) {
                            ArrayDeque arrayDeque2 = (ArrayDeque) entry2.getValue();
                            if (!arrayDeque2.isEmpty()) {
                                oa0 oa0Var2 = (oa0) entry2.getKey();
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("id", oa0Var2.f6rOkeW);
                                    jSONObject.put("event_type", oa0Var2.whjgU);
                                    JSONArray jSONArray2 = new JSONArray();
                                    Iterator it = arrayDeque2.iterator();
                                    while (it.hasNext()) {
                                        jSONArray2.put((Long) it.next());
                                    }
                                    jSONObject.put("timestamps", jSONArray2);
                                    jSONArray.put(jSONObject);
                                } catch (JSONException unused) {
                                    s90.whjgU();
                                }
                            }
                        }
                        if (jSONArray.length() > 0) {
                            bundle.putString("on_device_storage_records", jSONArray.toString());
                            break;
                        }
                    }
                }
                break;
            default:
                try {
                    ((JSONObject) obj).put("video_decoders", Ads_k3.HFMOOd6dn.f6rOkeW.QVd7WzeM(hashMap));
                    break;
                } catch (JSONException e) {
                    s90.f6rOkeW("Could not encode video decoder properties: ".concat(String.valueOf(e.getMessage())));
                }
        }
    }
}
