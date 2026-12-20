package defpackage;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public final class GB8ig {
    public long HFMOOd6dn;
    public long UgSSdblux;
    public final long f6rOkeW;
    public final Object whjgU = new Object();
    public final LinkedHashMap ezDzCv6 = new LinkedHashMap();
    public final LinkedHashMap ul9uLJUM = new LinkedHashMap();
    public final LinkedHashMap l844Z = new LinkedHashMap();

    public GB8ig(long j) {
        this.f6rOkeW = j;
    }

    public final DataModel_yluye ezDzCv6(BybCU bybCU, int i, boolean Ads_z, Long l, OeH2scV0n oeH2scV0n) {
        lSDO98 lsdo98;
        long j;
        synchronized (this.whjgU) {
            try {
                HE9pt8RE hE9pt8RE = new HE9pt8RE(bybCU, i, Ads_z);
                lsdo98 = (lSDO98) this.ezDzCv6.remove(hE9pt8RE);
                if (lsdo98 != null) {
                    this.ezDzCv6.put(hE9pt8RE, lsdo98);
                } else {
                    WeakReference weakReference = (WeakReference) this.ul9uLJUM.get(hE9pt8RE);
                    if (weakReference != null && (lsdo98 = (lSDO98) weakReference.get()) != null) {
                        byte[] bArr = lsdo98.ezDzCv6;
                        if (bArr.length <= this.f6rOkeW) {
                            this.UgSSdblux += bArr.length;
                            this.ezDzCv6.put(hE9pt8RE, lsdo98);
                            whjgU();
                        }
                    }
                    lsdo98 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lsdo98 != null) {
            return new DataModel_yluye(lsdo98, Boolean.TRUE);
        }
        if (l != null) {
            j = l.longValue();
        } else {
            synchronized (this.whjgU) {
                j = this.HFMOOd6dn;
            }
        }
        lSDO98 lsdo982 = (lSDO98) oeH2scV0n.f6rOkeW();
        synchronized (this.whjgU) {
            try {
                if (j == this.HFMOOd6dn) {
                    HE9pt8RE hE9pt8RE2 = new HE9pt8RE(bybCU, i, Ads_z);
                    this.ul9uLJUM.remove(hE9pt8RE2);
                    this.ul9uLJUM.put(hE9pt8RE2, new WeakReference(lsdo982));
                    while (this.ul9uLJUM.size() > 128) {
                        LinkedHashMap linkedHashMap = this.ul9uLJUM;
                        Set keySet = linkedHashMap.keySet();
                        keySet.getClass();
                        linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
                    }
                    if (lsdo982.ezDzCv6.length <= this.f6rOkeW) {
                        if (((lSDO98) this.ezDzCv6.remove(hE9pt8RE2)) != null) {
                            this.UgSSdblux -= r9.ezDzCv6.length;
                        }
                        this.ezDzCv6.put(hE9pt8RE2, lsdo982);
                        this.UgSSdblux += lsdo982.ezDzCv6.length;
                        whjgU();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new DataModel_yluye(lsdo982, Boolean.FALSE);
    }

    public final void f6rOkeW() {
        synchronized (this.whjgU) {
            this.HFMOOd6dn++;
            this.ezDzCv6.clear();
            this.ul9uLJUM.clear();
            this.l844Z.clear();
            this.UgSSdblux = 0L;
        }
    }

    public final void whjgU() {
        while (true) {
            long j = this.UgSSdblux;
            if (j <= this.f6rOkeW) {
                return;
            }
            LinkedHashMap linkedHashMap = this.ezDzCv6;
            Set keySet = linkedHashMap.keySet();
            keySet.getClass();
            linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet)).getClass();
            this.UgSSdblux = j - ((lSDO98) r2).ezDzCv6.length;
        }
    }
}
