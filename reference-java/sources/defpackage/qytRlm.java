package defpackage;

import java.Ads_io.Serializable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public final class qytRlm {
    public long UgSSdblux;
    public final Object ezDzCv6;
    public final long f6rOkeW;
    public Object l844Z;
    public final LinkedHashMap ul9uLJUM;
    public final IIKfq5vsI whjgU;

    public qytRlm(long j) {
        IybK9 iybK9 = IybK9.K9OlLG;
        this.f6rOkeW = j;
        this.whjgU = new IIKfq5vsI();
        this.ezDzCv6 = new Object();
        this.ul9uLJUM = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable f6rOkeW(xpIk6 xpik6, OeH2scV0n oeH2scV0n, IjieTpI7Y ijieTpI7Y, ZoQjxgQI zoQjxgQI) {
        N6k0QWNni n6k0QWNni;
        int i;
        IIKfq5vsI iIKfq5vsI;
        DataModel_yluye yluyeVar;
        Object obj;
        try {
            if (zoQjxgQI instanceof N6k0QWNni) {
                n6k0QWNni = (N6k0QWNni) zoQjxgQI;
                int i2 = n6k0QWNni.wZgCypW;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    n6k0QWNni.wZgCypW = i2 - Integer.MIN_VALUE;
                    Object obj2 = n6k0QWNni.yzolvGg;
                    cHVQD chvqd = cHVQD.ADIKda;
                    i = n6k0QWNni.wZgCypW;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        iIKfq5vsI = this.whjgU;
                        n6k0QWNni.ADIKda = xpik6;
                        n6k0QWNni.AAWjF6fH = oeH2scV0n;
                        n6k0QWNni.QVd7WzeM = ijieTpI7Y;
                        n6k0QWNni.ETXmI = iIKfq5vsI;
                        n6k0QWNni.wZgCypW = 1;
                        if (iIKfq5vsI.l844Z(n6k0QWNni) == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        IIKfq5vsI iIKfq5vsI2 = n6k0QWNni.ETXmI;
                        ijieTpI7Y = n6k0QWNni.QVd7WzeM;
                        oeH2scV0n = n6k0QWNni.AAWjF6fH;
                        Object obj3 = n6k0QWNni.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        iIKfq5vsI = iIKfq5vsI2;
                        xpik6 = obj3;
                    }
                    oeH2scV0n.f6rOkeW();
                    synchronized (this.ezDzCv6) {
                        WeakReference weakReference = (WeakReference) this.ul9uLJUM.remove(xpik6);
                        if (weakReference == null || (obj = weakReference.get()) == null) {
                            long j = this.UgSSdblux;
                            Object f6rOkeW = ijieTpI7Y.f6rOkeW();
                            oeH2scV0n.f6rOkeW();
                            synchronized (this.ezDzCv6) {
                                try {
                                    if (j == this.UgSSdblux) {
                                        this.ul9uLJUM.put(xpik6, new WeakReference(f6rOkeW));
                                        while (this.ul9uLJUM.size() > 4) {
                                            LinkedHashMap linkedHashMap = this.ul9uLJUM;
                                            Set keySet = linkedHashMap.keySet();
                                            keySet.getClass();
                                            linkedHashMap.remove(BVWVeKmIb.vMWSEP5G(keySet));
                                        }
                                        this.l844Z = ((Number) IybK9.K9OlLG.get(f6rOkeW)).longValue() <= this.f6rOkeW ? f6rOkeW : null;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            yluyeVar = new DataModel_yluye(f6rOkeW, Boolean.FALSE);
                        } else {
                            this.ul9uLJUM.put(xpik6, new WeakReference(obj));
                            yluyeVar = new DataModel_yluye(obj, Boolean.TRUE);
                        }
                    }
                    return yluyeVar;
                }
            }
            oeH2scV0n.f6rOkeW();
            synchronized (this.ezDzCv6) {
            }
        } finally {
            iIKfq5vsI.pCMOplmOO(null);
        }
        n6k0QWNni = new N6k0QWNni(this, zoQjxgQI);
        Object obj22 = n6k0QWNni.yzolvGg;
        cHVQD chvqd2 = cHVQD.ADIKda;
        i = n6k0QWNni.wZgCypW;
        if (i != 0) {
        }
    }
}
