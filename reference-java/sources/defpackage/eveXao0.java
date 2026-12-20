package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final /* synthetic */ class eveXao0 implements dLG4I {
    public final /* synthetic */ DataModel_ku1nCC8J AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ DataModel_ku1nCC8J QVd7WzeM;

    public /* synthetic */ eveXao0(DataModel_ku1nCC8J ku1ncc8j, DataModel_ku1nCC8J ku1ncc8j2, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = ku1ncc8j;
        this.QVd7WzeM = ku1ncc8j2;
        this.ETXmI = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        String str;
        int i;
        int i2 = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.ETXmI;
        DataModel_ku1nCC8J ku1ncc8j = this.QVd7WzeM;
        DataModel_ku1nCC8J ku1ncc8j2 = this.AAWjF6fH;
        switch (i2) {
            case 0:
                String str2 = (String) obj;
                Set veVFw0SX = BVWVeKmIb.veVFw0SX(Timeline_G5BExk.VqSO4Lt(bcoboemnl, ku1ncc8j));
                int size = ku1ncc8j2.size();
                int i3 = 0;
                while (i3 < size) {
                    wrznDVW wrzndvw = (wrznDVW) ku1ncc8j2.get(i3);
                    if (!veVFw0SX.contains(wrzndvw.f6rOkeW) || EffectDef_kpF3wsvz.efpUr(wrzndvw.O6GpiiET, str2)) {
                        str = str2;
                        i = i3;
                    } else {
                        str = str2;
                        i = i3;
                        ku1ncc8j2.set(i, wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, str, 1048575));
                    }
                    i3 = i + 1;
                    str2 = str;
                }
                break;
            default:
                ((Boolean) obj).getClass();
                List<String> UhKhm3qDn = !ku1ncc8j2.isEmpty() ? ModelVideoImportPipeline.w1oFEcp8(ku1ncc8j2).ezDzCv6 : oq9Xze3p.UhKhm3qDn((String) bcoboemnl.getValue());
                if (UhKhm3qDn.isEmpty()) {
                    ku1ncc8j.clear();
                    break;
                } else {
                    if (!UhKhm3qDn.isEmpty()) {
                        Iterator it = UhKhm3qDn.iterator();
                        while (it.hasNext()) {
                            if (!ku1ncc8j.contains((String) it.next())) {
                                for (String str3 : UhKhm3qDn) {
                                    if (!ku1ncc8j.contains(str3)) {
                                        ku1ncc8j.add(str3);
                                    }
                                }
                                break;
                            }
                        }
                    }
                    ku1ncc8j.removeAll(BVWVeKmIb.veVFw0SX(UhKhm3qDn));
                    break;
                }
        }
        return rHta768t;
    }
}
