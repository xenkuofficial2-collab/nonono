package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public class N1Z5V {
    public final boolean ezDzCv6;
    public final String f6rOkeW;
    public final long ul9uLJUM;
    public final Class whjgU;

    public N1Z5V(String str, Class cls, boolean Ads_z) {
        if (str.isEmpty()) {
            Analytics_hLre3N.wZgCypW("identifier must not be empty");
            throw null;
        }
        char charAt = str.charAt(0);
        if (('a' > charAt || charAt > 'Ads_z') && ('A' > charAt || charAt > 'Z')) {
            Analytics_hLre3N.wZgCypW("identifier must start with an ASCII letter: ".concat(str));
            throw null;
        }
        for (int i = 1; i < str.length(); i++) {
            char charAt2 = str.charAt(i);
            if (('a' > charAt2 || charAt2 > 'Ads_z') && (('A' > charAt2 || charAt2 > 'Z') && ((charAt2 < '0' || charAt2 > '9') && charAt2 != '_'))) {
                Analytics_hLre3N.wZgCypW("identifier must contain only ASCII letters, digits or underscore: ".concat(str));
                throw null;
            }
        }
        this.f6rOkeW = str;
        this.whjgU = cls;
        this.ezDzCv6 = Ads_z;
        int identityHashCode = System.identityHashCode(this);
        long j = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            j |= 1 << (identityHashCode & 63);
            identityHashCode >>>= 6;
        }
        this.ul9uLJUM = j;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public void f6rOkeW(Object obj, pEvXpIS1 pevxpis1) {
        pevxpis1.f6rOkeW(obj, this.f6rOkeW);
    }

    public final String toString() {
        return getClass().getName() + "/" + this.f6rOkeW + "[" + this.whjgU.getName() + "]";
    }

    public void whjgU(Iterator it, pEvXpIS1 pevxpis1) {
        if (!this.ezDzCv6) {
            Analytics_xd5R7wH.UgSSdblux("non repeating key");
        } else {
            while (it.hasNext()) {
                f6rOkeW(it.next(), pevxpis1);
            }
        }
    }
}
