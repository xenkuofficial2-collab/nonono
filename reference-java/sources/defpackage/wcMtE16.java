package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class wcMtE16 {
    public final LinkedHashMap f6rOkeW;
    public final yIlOmt whjgU;

    public wcMtE16(LinkedHashMap linkedHashMap, boolean Ads_z) {
        this.f6rOkeW = linkedHashMap;
        this.whjgU = new yIlOmt(Ads_z);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x002a->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean Ads_z;
        if (obj instanceof wcMtE16) {
            LinkedHashMap linkedHashMap = ((wcMtE16) obj).f6rOkeW;
            LinkedHashMap linkedHashMap2 = this.f6rOkeW;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    Ads_z = EffectDef_kpF3wsvz.efpUr(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    Ads_z = true;
                                }
                                if (Ads_z) {
                                }
                            }
                            Ads_z = false;
                            if (Ads_z) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void ezDzCv6(ippwg ippwgVar, Object obj) {
        ippwgVar.getClass();
        ul9uLJUM(ippwgVar, obj);
    }

    public final Map f6rOkeW() {
        DataModel_yluye yluyeVar;
        Set<Map.Entry> entrySet = this.f6rOkeW.entrySet();
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(entrySet, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                yluyeVar = new DataModel_yluye(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                yluyeVar = new DataModel_yluye(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(yluyeVar.ADIKda, yluyeVar.AAWjF6fH);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final int hashCode() {
        Iterator it = this.f6rOkeW.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i;
    }

    public final String toString() {
        return BVWVeKmIb.RB9Whqf(this.f6rOkeW.entrySet(), ",\n", "{\n", "\n}", UI_dYqxin.wZgCypW, 24);
    }

    public final void ul9uLJUM(ippwg ippwgVar, Object obj) {
        ippwgVar.getClass();
        whjgU();
        LinkedHashMap linkedHashMap = this.f6rOkeW;
        if (obj == null) {
            whjgU();
            linkedHashMap.remove(ippwgVar);
        } else if (obj instanceof Set) {
            Set unmodifiableSet = Collections.unmodifiableSet(BVWVeKmIb.veVFw0SX((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(ippwgVar, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(ippwgVar, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(ippwgVar, Arrays.copyOf(bArr, bArr.length));
        }
    }

    public final void whjgU() {
        if (this.whjgU.f6rOkeW.get()) {
            Analytics_xd5R7wH.UgSSdblux("Do mutate preferences once returned to DataStore.");
        }
    }

    public /* synthetic */ wcMtE16(boolean Ads_z) {
        this(new LinkedHashMap(), Ads_z);
    }
}
