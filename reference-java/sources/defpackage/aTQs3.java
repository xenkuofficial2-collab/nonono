package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class aTQs3 {
    public final Object HFMOOd6dn;
    public final Object UgSSdblux;
    public int ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public int l844Z;
    public int ul9uLJUM;
    public int whjgU;

    public aTQs3(int i) {
        this.f6rOkeW = 0;
        this.whjgU = i;
        if (i <= 0) {
            Analytics_hLre3N.wZgCypW("maxSize <= 0");
            throw null;
        }
        this.UgSSdblux = new Ads_rg0(10);
        this.HFMOOd6dn = new Analytics_js1(27);
    }

    public Object ezDzCv6(Object obj) {
        Object remove;
        synchronized (((Analytics_js1) this.HFMOOd6dn)) {
            Ads_rg0 rg0Var = (Ads_rg0) this.UgSSdblux;
            rg0Var.getClass();
            remove = ((LinkedHashMap) rg0Var.AAWjF6fH).remove(obj);
            if (remove != null) {
                this.ezDzCv6--;
            }
        }
        return remove;
    }

    public Object f6rOkeW(Object obj) {
        synchronized (((Analytics_js1) this.HFMOOd6dn)) {
            Ads_rg0 rg0Var = (Ads_rg0) this.UgSSdblux;
            rg0Var.getClass();
            Object obj2 = ((LinkedHashMap) rg0Var.AAWjF6fH).get(obj);
            if (obj2 != null) {
                this.ul9uLJUM++;
                return obj2;
            }
            this.l844Z++;
            return null;
        }
    }

    public float l844Z() {
        ArrayList arrayList = (ArrayList) this.UgSSdblux;
        if (this.whjgU != 0) {
            Collections.sort(arrayList, fLotV250.O6GpiiET);
            this.whjgU = 0;
        }
        float f = this.ul9uLJUM;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            float f2 = 0.5f * f;
            CtieCJe6 ctieCJe6 = (CtieCJe6) arrayList.get(i2);
            i += ctieCJe6.whjgU;
            if (i >= f2) {
                return ctieCJe6.ezDzCv6;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((CtieCJe6) arrayList.get(arrayList.size() - 1)).ezDzCv6;
    }

    public String toString() {
        String str;
        switch (this.f6rOkeW) {
            case 0:
                synchronized (((Analytics_js1) this.HFMOOd6dn)) {
                    try {
                        int i = this.ul9uLJUM;
                        int i2 = this.l844Z + i;
                        str = "LruCache[maxSize=" + this.whjgU + ",hits=" + this.ul9uLJUM + ",misses=" + this.l844Z + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public void ul9uLJUM(float f, int i) {
        CtieCJe6 ctieCJe6;
        CtieCJe6[] ctieCJe6Arr = (CtieCJe6[]) this.HFMOOd6dn;
        ArrayList arrayList = (ArrayList) this.UgSSdblux;
        if (this.whjgU != 1) {
            Collections.sort(arrayList, fLotV250.v1apS);
            this.whjgU = 1;
        }
        int i2 = this.l844Z;
        if (i2 > 0) {
            int i3 = i2 - 1;
            this.l844Z = i3;
            ctieCJe6 = ctieCJe6Arr[i3];
        } else {
            ctieCJe6 = new CtieCJe6();
        }
        int i4 = this.ezDzCv6;
        this.ezDzCv6 = i4 + 1;
        ctieCJe6.f6rOkeW = i4;
        ctieCJe6.whjgU = i;
        ctieCJe6.ezDzCv6 = f;
        arrayList.add(ctieCJe6);
        this.ul9uLJUM += i;
        while (true) {
            int i5 = this.ul9uLJUM;
            if (i5 <= 2000) {
                return;
            }
            int i6 = i5 - 2000;
            CtieCJe6 ctieCJe62 = (CtieCJe6) arrayList.get(0);
            int i7 = ctieCJe62.whjgU;
            if (i7 <= i6) {
                this.ul9uLJUM -= i7;
                arrayList.remove(0);
                int Ads_i8 = this.l844Z;
                if (Ads_i8 < 5) {
                    this.l844Z = Ads_i8 + 1;
                    ctieCJe6Arr[Ads_i8] = ctieCJe62;
                }
            } else {
                ctieCJe62.whjgU = i7 - i6;
                this.ul9uLJUM -= i6;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a5, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() Net_is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object whjgU(Object obj, Object obj2) {
        Object put;
        obj.getClass();
        synchronized (((Analytics_js1) this.HFMOOd6dn)) {
            this.ezDzCv6++;
            Ads_rg0 rg0Var = (Ads_rg0) this.UgSSdblux;
            rg0Var.getClass();
            put = ((LinkedHashMap) rg0Var.AAWjF6fH).put(obj, obj2);
            if (put != null) {
                this.ezDzCv6--;
            }
        }
        int i = this.whjgU;
        while (true) {
            synchronized (((Analytics_js1) this.HFMOOd6dn)) {
                try {
                    if (this.ezDzCv6 < 0 || (((LinkedHashMap) ((Ads_rg0) this.UgSSdblux).AAWjF6fH).isEmpty() && this.ezDzCv6 != 0)) {
                        break;
                    }
                    if (this.ezDzCv6 <= i || ((LinkedHashMap) ((Ads_rg0) this.UgSSdblux).AAWjF6fH).isEmpty()) {
                        break;
                    }
                    Set entrySet = ((LinkedHashMap) ((Ads_rg0) this.UgSSdblux).AAWjF6fH).entrySet();
                    entrySet.getClass();
                    Map.Entry entry = (Map.Entry) BVWVeKmIb.fOimT(entrySet);
                    if (entry == null) {
                        return put;
                    }
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Ads_rg0 rg0Var2 = (Ads_rg0) this.UgSSdblux;
                    rg0Var2.getClass();
                    key.getClass();
                    ((LinkedHashMap) rg0Var2.AAWjF6fH).remove(key);
                    int i2 = this.ezDzCv6;
                    value.getClass();
                    this.ezDzCv6 = i2 - 1;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return put;
    }

    public aTQs3() {
        this.f6rOkeW = 1;
        this.HFMOOd6dn = new CtieCJe6[5];
        this.UgSSdblux = new ArrayList();
        this.whjgU = -1;
    }
}
