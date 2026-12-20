package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public final class mb0 {
    public final Ads_eb0 f6rOkeW;
    public boolean l844Z;
    public final a90 whjgU;
    public final Object ezDzCv6 = new Object();
    public final ArrayList ul9uLJUM = new ArrayList();

    public mb0(Ads_eb0 eb0Var, a90 a90Var) {
        this.f6rOkeW = eb0Var;
        this.whjgU = a90Var;
    }

    public final JSONArray f6rOkeW() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.ezDzCv6) {
            try {
                int i = 0;
                if (!this.l844Z) {
                    Ads_eb0 eb0Var = this.f6rOkeW;
                    if (!eb0Var.whjgU) {
                        Ads_kb0 kb0Var = new Ads_kb0(0, this);
                        Ads_eb0 eb0Var2 = this.f6rOkeW;
                        eb0Var2.getClass();
                        eb0Var2.l844Z.ADIKda.l844Z(new UI_ut(eb0Var2, 12, kb0Var), eb0Var2.AAWjF6fH);
                        return jSONArray;
                    }
                    whjgU(eb0Var.whjgU());
                }
                ArrayList arrayList = this.ul9uLJUM;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jSONArray.put(((MLInfer_lb0) obj).f6rOkeW());
                }
                return jSONArray;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void whjgU(List list) {
        String str;
        String str2;
        bl blVar;
        z80 whjgU;
        bl blVar2;
        synchronized (this.ezDzCv6) {
            try {
                if (this.l844Z) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    uh uhVar = (uh) it.next();
                    qc qcVar = PoseTrack_tc.rNdqki;
                    g5 g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        z80 whjgU2 = this.whjgU.whjgU(uhVar.ADIKda);
                        if (whjgU2 != null && (blVar2 = whjgU2.ezDzCv6) != null) {
                            str = blVar2.toString();
                        }
                        str = "";
                    } else {
                        str = "";
                    }
                    String str3 = str;
                    boolean Ads_z = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.p6neFw)).booleanValue() && (whjgU = this.whjgU.whjgU(uhVar.ADIKda)) != null && whjgU.ul9uLJUM;
                    ArrayList arrayList = this.ul9uLJUM;
                    String str4 = uhVar.ADIKda;
                    z80 whjgU3 = this.whjgU.whjgU(str4);
                    if (whjgU3 != null && (blVar = whjgU3.whjgU) != null) {
                        str2 = blVar.toString();
                        arrayList.add(new MLInfer_lb0(str4, str3, str2, uhVar.AAWjF6fH ? 1 : 0, uhVar.ETXmI, uhVar.QVd7WzeM, Ads_z));
                    }
                    str2 = "";
                    arrayList.add(new MLInfer_lb0(str4, str3, str2, uhVar.AAWjF6fH ? 1 : 0, uhVar.ETXmI, uhVar.QVd7WzeM, Ads_z));
                }
                this.l844Z = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
