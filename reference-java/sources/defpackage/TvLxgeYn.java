package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class TvLxgeYn {
    public final AtomicReference ezDzCv6;
    public final XtwijCz6z f6rOkeW;
    public final GyiDYV3 whjgU;

    public TvLxgeYn(URTwCe9Pt uRTwCe9Pt, XtwijCz6z xtwijCz6z, GyiDYV3 gyiDYV3) {
        uRTwCe9Pt.getClass();
        xtwijCz6z.getClass();
        gyiDYV3.getClass();
        this.f6rOkeW = xtwijCz6z;
        this.whjgU = gyiDYV3;
        this.ezDzCv6 = new AtomicReference();
        EffectDef_kpF3wsvz.udFZ2CUi(EffectDef_VVuLd.whjgU(uRTwCe9Pt), null, null, new T3Ybxn(this, null, 0), 3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(4:18|19|20|(1:22))|11|12|13))|25|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        r4.toString();
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ezDzCv6(vIVJbt2 vivjbt2, ZoQjxgQI zoQjxgQI) {
        U6QVTZ u6qvtz;
        int i;
        if (zoQjxgQI instanceof U6QVTZ) {
            u6qvtz = (U6QVTZ) zoQjxgQI;
            int i2 = u6qvtz.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u6qvtz.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = u6qvtz.ADIKda;
                i = u6qvtz.QVd7WzeM;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    GyiDYV3 gyiDYV3 = this.whjgU;
                    YI9iFzkso yI9iFzkso = new YI9iFzkso(vivjbt2, skjdi, 9);
                    u6qvtz.QVd7WzeM = 1;
                    Object f6rOkeW = gyiDYV3.f6rOkeW(yI9iFzkso, u6qvtz);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (f6rOkeW == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            }
        }
        u6qvtz = new U6QVTZ(this, zoQjxgQI);
        Object obj2 = u6qvtz.ADIKda;
        i = u6qvtz.QVd7WzeM;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
        return RHta768t.f6rOkeW;
    }

    public final vIVJbt2 f6rOkeW() {
        AtomicReference atomicReference = this.ezDzCv6;
        if (atomicReference.get() == null) {
            lwH0w.u7AVZt5(atomicReference, null, EffectDef_kpF3wsvz.M2b6zB(eNIMli.ADIKda, new T3Ybxn(this, null, 1)));
        }
        Object obj = atomicReference.get();
        obj.getClass();
        return (vIVJbt2) obj;
    }

    public final boolean whjgU() {
        Long l = f6rOkeW().l844Z;
        Integer num = f6rOkeW().ul9uLJUM;
        if (l == null || num == null) {
            return true;
        }
        this.f6rOkeW.getClass();
        return XtwijCz6z.f6rOkeW().ezDzCv6 - l.longValue() >= ((long) num.intValue());
    }
}
