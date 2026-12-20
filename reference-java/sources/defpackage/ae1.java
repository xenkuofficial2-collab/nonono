package defpackage;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class ae1 implements sd1 {
    public static final ae1 f6rOkeW = new ae1();

    @Override // defpackage.sd1
    public final Class f6rOkeW() {
        return le1.class;
    }

    @Override // defpackage.sd1
    public final Class ul9uLJUM() {
        return le1.class;
    }

    @Override // defpackage.sd1
    public final Object whjgU(WorkMgr_kKz4q kkz4q, v01 v01Var) {
        ol1 DeqBrqJkz;
        List list;
        if (!vd1.whjgU(kkz4q)) {
            Analytics_BvM6dqV.QVd7WzeM("keyset doesn't contain a valid primary key");
            return null;
        }
        b91 K9OlLG = kkz4q.K9OlLG();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < ((List) kkz4q.AAWjF6fH).size(); i++) {
            b91 VqSO4Lt = kkz4q.VqSO4Lt(i);
            if (VqSO4Lt.whjgU == z81.ezDzCv6) {
                le1 le1Var = (le1) v01Var.ETXmI(VqSO4Lt);
                EffectDef_L2rF0s4 l2rF0s4 = VqSO4Lt.f6rOkeW;
                if (l2rF0s4 instanceof ge1) {
                    DeqBrqJkz = ((ge1) l2rF0s4).DeqBrqJkz();
                } else {
                    if (!(l2rF0s4 instanceof vc1)) {
                        String name = l2rF0s4.getClass().getName();
                        String valueOf = String.valueOf(l2rF0s4.BeCsUfuE());
                        throw new GeneralSecurityException(x81uH1X.wZgCypW(new StringBuilder(name.length() + 59 + valueOf.length()), "Cannot get output prefix for key Ads_of class ", name, " with parameters ", valueOf));
                    }
                    DeqBrqJkz = ((vc1) l2rF0s4).DeqBrqJkz();
                }
                byte[] bArr = DeqBrqJkz.f6rOkeW;
                if (bArr.length != 0 && bArr.length != 5) {
                    Analytics_BvM6dqV.QVd7WzeM("PrefixMap only supports 0 and 5 byte prefixes");
                    return null;
                }
                if (hashMap.containsKey(DeqBrqJkz)) {
                    list = (List) hashMap.get(DeqBrqJkz);
                } else {
                    ArrayList arrayList = new ArrayList();
                    hashMap.put(DeqBrqJkz, arrayList);
                    list = arrayList;
                }
                list.add(le1Var);
            }
        }
        return new le1();
    }
}
