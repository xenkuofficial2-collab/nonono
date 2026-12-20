package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class kj implements SharedPreferences.OnSharedPreferenceChangeListener {
    public Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public kj() {
        this.f6rOkeW = 3;
        this.whjgU = new JSONObject();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        int i = 0;
        switch (this.f6rOkeW) {
            case 0:
                fl flVar = (fl) this.ezDzCv6;
                synchronized (flVar) {
                    try {
                        ArrayList arrayList = flVar.whjgU;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            String str2 = (String) this.whjgU;
                            HashMap hashMap = ((qk) obj).f6rOkeW;
                            if (hashMap.containsKey(str2) && ((Set) hashMap.get(str2)).contains(str)) {
                                h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().O6GpiiET(false);
                            }
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                np npVar = (np) this.ezDzCv6;
                synchronized (npVar) {
                    try {
                        ArrayList arrayList2 = npVar.whjgU;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            Object obj2 = arrayList2.get(i);
                            i++;
                            mp mpVar = (mp) obj2;
                            String str3 = (String) this.whjgU;
                            np npVar2 = mpVar.f6rOkeW;
                            HashMap hashMap2 = mpVar.whjgU;
                            npVar2.getClass();
                            if (hashMap2.containsKey(str3) && ((Set) hashMap2.get(str3)).contains(str)) {
                                WorkMgr_kKz4q kkz4q = npVar2.ul9uLJUM;
                                ((W5H5um5N) kkz4q.AAWjF6fH).getClass();
                                ((ep) kkz4q.QVd7WzeM).f6rOkeW(-1, System.currentTimeMillis());
                            }
                        }
                    } finally {
                    }
                }
                return;
            case 2:
                ja0 ja0Var = (ja0) this.ezDzCv6;
                ja0Var.ADIKda.set(EffectDef_sTjtLM2WD.NypfFTf(ja0Var.whjgU, (String) this.whjgU));
                return;
            default:
                if (str != null && ((List) this.ezDzCv6).contains(str)) {
                    try {
                        Object obj3 = sharedPreferences.getAll().get(str);
                        JSONObject jSONObject = (JSONObject) this.whjgU;
                        if (obj3 == null) {
                            jSONObject.remove(str);
                        } else {
                            jSONObject.put(str, obj3);
                        }
                        return;
                    } catch (JSONException e) {
                        h32.YjE2wtb2.pCMOplmOO.l844Z("InspectorSharedPreferenceCollector.onSharedPreferenceChanged", e);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ kj(String str, ja0 ja0Var) {
        this.f6rOkeW = 2;
        this.ezDzCv6 = ja0Var;
        this.whjgU = str;
    }

    public kj(fl flVar, String str) {
        this.f6rOkeW = 0;
        Objects.requireNonNull(flVar);
        this.ezDzCv6 = flVar;
        this.whjgU = str;
    }

    public kj(np npVar, String str) {
        this.f6rOkeW = 1;
        Objects.requireNonNull(npVar);
        this.ezDzCv6 = npVar;
        this.whjgU = str;
    }
}
