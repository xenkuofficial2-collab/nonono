package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class NamvrZPeG {
    public static final /* synthetic */ int HFMOOd6dn = 0;
    public static final double UgSSdblux = Math.random();
    public final stpJc1iok ezDzCv6;
    public final Analytics_xAHeaZ f6rOkeW;
    public final URTwCe9Pt l844Z;
    public final qMsgg ul9uLJUM;
    public final oPISZ whjgU;

    public NamvrZPeG(Analytics_xAHeaZ xaheaz, oPISZ opisz, stpJc1iok stpjc1iok, qMsgg qmsgg, URTwCe9Pt uRTwCe9Pt) {
        xaheaz.getClass();
        opisz.getClass();
        stpjc1iok.getClass();
        qmsgg.getClass();
        uRTwCe9Pt.getClass();
        this.f6rOkeW = xaheaz;
        this.whjgU = opisz;
        this.ezDzCv6 = stpjc1iok;
        this.ul9uLJUM = qmsgg;
        this.l844Z = uRTwCe9Pt;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0079, code lost:
    
        if (r0.whjgU(r1) == r4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0042, code lost:
    
        if (r5 == r4) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(NamvrZPeG namvrZPeG, ZoQjxgQI zoQjxgQI) {
        KJhrZatdx kJhrZatdx;
        int i;
        Collection values;
        Iterator it;
        stpJc1iok stpjc1iok = namvrZPeG.ezDzCv6;
        if (zoQjxgQI instanceof KJhrZatdx) {
            kJhrZatdx = (KJhrZatdx) zoQjxgQI;
            int i2 = kJhrZatdx.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kJhrZatdx.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = kJhrZatdx.ADIKda;
                i = kJhrZatdx.QVd7WzeM;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    XpT5l xpT5l = XpT5l.f6rOkeW;
                    kJhrZatdx.QVd7WzeM = 1;
                    obj = xpT5l.whjgU(kJhrZatdx);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Boolean f6rOkeW = stpjc1iok.f6rOkeW.f6rOkeW();
                        if (((f6rOkeW == null && (f6rOkeW = stpjc1iok.whjgU.f6rOkeW()) == null) ? true : f6rOkeW.booleanValue()) && UgSSdblux <= stpjc1iok.f6rOkeW()) {
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                values = ((Map) obj).values();
                if ((values instanceof Collection) || !values.isEmpty()) {
                    it = values.iterator();
                    while (it.hasNext()) {
                        if (((fcNDybMR) it.next()).f6rOkeW.LyrUgTu()) {
                            kJhrZatdx.QVd7WzeM = 2;
                        }
                    }
                }
                return Boolean.FALSE;
            }
        }
        kJhrZatdx = new KJhrZatdx(namvrZPeG, zoQjxgQI);
        Object obj2 = kJhrZatdx.ADIKda;
        i = kJhrZatdx.QVd7WzeM;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        values = ((Map) obj2).values();
        if (values instanceof Collection) {
        }
        it = values.iterator();
        while (it.hasNext()) {
        }
        return Boolean.FALSE;
    }
}
