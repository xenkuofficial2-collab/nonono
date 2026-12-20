package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class PoseTrack_ys0 {
    public static final PoseTrack_ys0 UgSSdblux = new PoseTrack_ys0();
    public static final Handler HFMOOd6dn = new Handler(Looper.getMainLooper());
    public static Handler pCMOplmOO = null;
    public static final UI_Xmx261 ADIKda = new UI_Xmx261(14);
    public static final UI_Xmx261 AAWjF6fH = new UI_Xmx261(15);
    public final ArrayList f6rOkeW = new ArrayList();
    public final ArrayList whjgU = new ArrayList();
    public final Ads_zlwsdO ul9uLJUM = new Ads_zlwsdO();
    public final WorkMgr_kKz4q ezDzCv6 = new WorkMgr_kKz4q(25);
    public final MediaCodec_khwFzL l844Z = new MediaCodec_khwFzL(new Net_M1A8Hm7(19));

    public static void whjgU() {
        if (pCMOplmOO == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            pCMOplmOO = handler;
            handler.post(ADIKda);
            pCMOplmOO.postDelayed(AAWjF6fH, 200L);
        }
    }

    public final void f6rOkeW(View view, UI_pgcbZE pgcbze, JSONObject jSONObject, boolean Ads_z) {
        Object obj;
        boolean z2;
        int i;
        if (UI_s6jImW7A.kYyJL6z(view) == null) {
            Ads_zlwsdO zlwsdo = this.ul9uLJUM;
            char c = ((HashSet) zlwsdo.ETXmI).contains(view) ? (char) 1 : zlwsdo.ADIKda ? (char) 2 : (char) 3;
            if (c == 3) {
                return;
            }
            JSONObject f6rOkeW = pgcbze.f6rOkeW(view);
            ExecutorService executorService = vs0.f6rOkeW;
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
                JSONArray jSONArray = optJSONArray;
                if (optJSONArray == null) {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONObject.put("childViews", jSONArray2);
                    jSONArray = jSONArray2;
                }
                jSONArray.put(f6rOkeW);
            } catch (JSONException unused) {
            }
            HashMap hashMap = (HashMap) zlwsdo.wZgCypW;
            if (hashMap.size() == 0) {
                obj = null;
            } else {
                Object obj2 = (String) hashMap.get(view);
                if (obj2 != null) {
                    hashMap.remove(view);
                }
                obj = obj2;
            }
            boolean z3 = false;
            if (obj != null) {
                try {
                    f6rOkeW.put("adSessionId", obj);
                } catch (JSONException unused2) {
                }
                WeakHashMap weakHashMap = (WeakHashMap) zlwsdo.qLct9R1Ik;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z3 = true;
                }
                try {
                    f6rOkeW.put("hasWindowFocus", Boolean.valueOf(z3));
                } catch (JSONException unused3) {
                }
                boolean contains = ((HashSet) zlwsdo.VqSO4Lt).contains(obj);
                Object valueOf = Boolean.valueOf(contains);
                if (contains) {
                    try {
                        f6rOkeW.put("isPipActive", valueOf);
                    } catch (JSONException unused4) {
                    }
                }
                zlwsdo.ADIKda = true;
                return;
            }
            HashMap hashMap2 = (HashMap) zlwsdo.AAWjF6fH;
            xs0 xs0Var = (xs0) hashMap2.get(view);
            if (xs0Var != null) {
                hashMap2.remove(view);
            }
            if (xs0Var != null) {
                UI_hs0 hs0Var = xs0Var.f6rOkeW;
                JSONArray jSONArray3 = new JSONArray();
                ArrayList arrayList = xs0Var.whjgU;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    jSONArray3.put((String) arrayList.get(i2));
                }
                try {
                    f6rOkeW.put("isFriendlyObstructionFor", jSONArray3);
                    f6rOkeW.put("friendlyObstructionClass", hs0Var.whjgU);
                    f6rOkeW.put("friendlyObstructionPurpose", hs0Var.ezDzCv6);
                    f6rOkeW.put("friendlyObstructionReason", hs0Var.ul9uLJUM);
                } catch (JSONException unused5) {
                }
                z2 = true;
            } else {
                z2 = false;
            }
            boolean Ads_z4 = Ads_z || z2;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (c != 1) {
                    for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                        f6rOkeW(viewGroup.getChildAt(i3), pgcbze, f6rOkeW, Ads_z4);
                    }
                    return;
                }
                HashMap hashMap3 = new HashMap();
                for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                    View childAt = viewGroup.getChildAt(i4);
                    ArrayList arrayList2 = (ArrayList) hashMap3.get(Float.valueOf(childAt.getZ()));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        hashMap3.put(Float.valueOf(childAt.getZ()), arrayList2);
                    }
                    arrayList2.add(childAt);
                }
                ArrayList arrayList3 = new ArrayList(hashMap3.keySet());
                Collections.sort(arrayList3);
                int size2 = arrayList3.size();
                int i5 = 0;
                while (i5 < size2) {
                    ArrayList arrayList4 = (ArrayList) hashMap3.get((Float) arrayList3.get(i5));
                    int size3 = arrayList4.size();
                    int i6 = 0;
                    while (true) {
                        i = i5 + 1;
                        if (i6 < size3) {
                            f6rOkeW((View) arrayList4.get(i6), pgcbze, f6rOkeW, Ads_z4);
                            i6++;
                        }
                    }
                    i5 = i;
                }
            }
        }
    }
}
