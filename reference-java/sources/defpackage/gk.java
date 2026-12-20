package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class gk implements pJrsw19 {
    public final boolean UgSSdblux;
    public final int ezDzCv6;
    public final Set f6rOkeW;
    public final ye ul9uLJUM;
    public final boolean whjgU;
    public final ArrayList l844Z = new ArrayList();
    public final HashMap HFMOOd6dn = new HashMap();

    public gk(HashSet hashSet, boolean Ads_z, int i, ye yeVar, List list, boolean z2) {
        this.f6rOkeW = hashSet;
        this.whjgU = Ads_z;
        this.ezDzCv6 = i;
        this.ul9uLJUM = yeVar;
        this.UgSSdblux = z2;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.startsWith("custom:")) {
                    String[] split = str.split(":", 3);
                    if (split.length == 3) {
                        String str2 = split[2];
                        if ("true".equals(str2)) {
                            this.HFMOOd6dn.put(split[1], Boolean.TRUE);
                        } else if ("false".equals(str2)) {
                            this.HFMOOd6dn.put(split[1], Boolean.FALSE);
                        }
                    }
                } else {
                    this.l844Z.add(str);
                }
            }
        }
    }

    @Override // defpackage.L8Hlh
    public final boolean ezDzCv6() {
        return this.whjgU;
    }

    @Override // defpackage.L8Hlh
    public final int f6rOkeW() {
        return this.ezDzCv6;
    }

    @Override // defpackage.L8Hlh
    public final Set ul9uLJUM() {
        return this.f6rOkeW;
    }

    @Override // defpackage.L8Hlh
    public final boolean whjgU() {
        return this.UgSSdblux;
    }
}
