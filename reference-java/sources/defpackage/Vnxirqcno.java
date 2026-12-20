package defpackage;

import android.os.Bundle;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class Vnxirqcno implements XKOUBzeFB {
    public final /* synthetic */ Rkbbp AAWjF6fH;
    public final /* synthetic */ String ADIKda;
    public final /* synthetic */ rDW3mB ETXmI;
    public final /* synthetic */ JnfqfOBx QVd7WzeM;

    public Vnxirqcno(rDW3mB rdw3mb, String str, Rkbbp rkbbp, JnfqfOBx jnfqfOBx) {
        this.ETXmI = rdw3mb;
        this.ADIKda = str;
        this.AAWjF6fH = rkbbp;
        this.QVd7WzeM = jnfqfOBx;
    }

    @Override // defpackage.XKOUBzeFB
    public final void ezDzCv6(fQrfCTWK fqrfctwk, uWFZd8 uwfzd8) {
        boolean equals = uWFZd8.ON_START.equals(uwfzd8);
        String str = this.ADIKda;
        rDW3mB rdw3mb = this.ETXmI;
        if (!equals) {
            if (uWFZd8.ON_STOP.equals(uwfzd8)) {
                rdw3mb.l844Z.remove(str);
                return;
            } else {
                if (uWFZd8.ON_DESTROY.equals(uwfzd8)) {
                    rdw3mb.ul9uLJUM(str);
                    return;
                }
                return;
            }
        }
        HashMap hashMap = rdw3mb.l844Z;
        Bundle bundle = rdw3mb.HFMOOd6dn;
        HashMap hashMap2 = rdw3mb.UgSSdblux;
        Rkbbp rkbbp = this.AAWjF6fH;
        hashMap.put(str, new I4gUKVwnF(rkbbp, this.QVd7WzeM));
        if (hashMap2.containsKey(str)) {
            Object obj = hashMap2.get(str);
            hashMap2.remove(str);
            rkbbp.whjgU(obj);
        }
        DataModel_s9gho s9ghoVar = (DataModel_s9gho) bundle.getParcelable(str);
        if (s9ghoVar != null) {
            bundle.remove(str);
            rkbbp.whjgU(new DataModel_s9gho(s9ghoVar.AAWjF6fH, s9ghoVar.ADIKda));
        }
    }
}
