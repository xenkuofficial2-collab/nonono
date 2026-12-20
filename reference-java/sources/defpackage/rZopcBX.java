package defpackage;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class rZopcBX {
    public final izN0v2Dnr ezDzCv6;
    public final l80 f6rOkeW;
    public final ArrayList whjgU = new ArrayList();

    public rZopcBX(l80 l80Var) {
        this.f6rOkeW = l80Var;
        if (l80Var != null) {
            try {
                List<k42> l844Z = l80Var.l844Z();
                if (l844Z != null) {
                    for (k42 k42Var : l844Z) {
                        izN0v2Dnr izn0v2dnr = k42Var != null ? new izN0v2Dnr(k42Var) : null;
                        if (izn0v2dnr != null) {
                            this.whjgU.add(izn0v2dnr);
                        }
                    }
                }
            } catch (RemoteException unused) {
                s90.l844Z();
            }
        }
        l80 l80Var2 = this.f6rOkeW;
        if (l80Var2 == null) {
            return;
        }
        try {
            k42 HFMOOd6dn = l80Var2.HFMOOd6dn();
            if (HFMOOd6dn != null) {
                this.ezDzCv6 = new izN0v2Dnr(HFMOOd6dn);
            }
        } catch (RemoteException unused2) {
            s90.l844Z();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[LOOP:0: B:12:0x0041->B:13:0x0043, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject f6rOkeW() {
        String ezDzCv6;
        int size;
        int i;
        izN0v2Dnr izn0v2dnr;
        Bundle AAWjF6fH;
        JSONObject jSONObject = new JSONObject();
        String str = null;
        l80 l80Var = this.f6rOkeW;
        if (l80Var != null) {
            try {
                ezDzCv6 = l80Var.ezDzCv6();
            } catch (RemoteException unused) {
                s90.l844Z();
            }
            if (ezDzCv6 != null) {
                jSONObject.put("Response ID", "null");
            } else {
                jSONObject.put("Response ID", ezDzCv6);
            }
            if (l80Var != null) {
                try {
                    str = l80Var.whjgU();
                } catch (RemoteException unused2) {
                    s90.l844Z();
                }
            }
            if (str != null) {
                jSONObject.put("Mediation Adapter Class Name", "null");
            } else {
                jSONObject.put("Mediation Adapter Class Name", str);
            }
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = this.whjgU;
            size = arrayList.size();
            i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                jSONArray.put(((izN0v2Dnr) obj).f6rOkeW());
            }
            jSONObject.put("Adapter Responses", jSONArray);
            izn0v2dnr = this.ezDzCv6;
            if (izn0v2dnr != null) {
                jSONObject.put("Loaded Adapter Response", izn0v2dnr.f6rOkeW());
            }
            if (l80Var != null) {
                try {
                    AAWjF6fH = l80Var.AAWjF6fH();
                    if (AAWjF6fH != null) {
                        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.v1apS)).booleanValue()) {
                            AAWjF6fH.keySet();
                        }
                    }
                } catch (BadParcelableException | RemoteException | IllegalArgumentException unused3) {
                    s90.l844Z();
                }
                if (AAWjF6fH != null) {
                    jSONObject.put("Response Extras", Ads_k3.HFMOOd6dn.f6rOkeW.yzolvGg(AAWjF6fH));
                }
                return jSONObject;
            }
            AAWjF6fH = new Bundle();
            if (AAWjF6fH != null) {
            }
            return jSONObject;
        }
        ezDzCv6 = null;
        if (ezDzCv6 != null) {
        }
        if (l80Var != null) {
        }
        if (str != null) {
        }
        JSONArray jSONArray2 = new JSONArray();
        ArrayList arrayList2 = this.whjgU;
        size = arrayList2.size();
        i = 0;
        while (i < size) {
        }
        jSONObject.put("Adapter Responses", jSONArray2);
        izn0v2dnr = this.ezDzCv6;
        if (izn0v2dnr != null) {
        }
        if (l80Var != null) {
        }
        AAWjF6fH = new Bundle();
        if (AAWjF6fH != null) {
        }
        return jSONObject;
    }

    public final String toString() {
        try {
            return f6rOkeW().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
