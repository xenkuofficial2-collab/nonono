package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public abstract class Pi0ov {
    public static final /* synthetic */ long ezDzCv6;
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6rOkeW = AtomicReferenceFieldUpdater.newUpdater(Pi0ov.class, Object.class, "_next$volatile");
    public static final /* synthetic */ long ul9uLJUM;
    public static final /* synthetic */ AtomicReferenceFieldUpdater whjgU;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        ezDzCv6 = unsafe.objectFieldOffset(Pi0ov.class.getDeclaredField("_next$volatile"));
        whjgU = AtomicReferenceFieldUpdater.newUpdater(Pi0ov.class, Object.class, "_prev$volatile");
        ul9uLJUM = unsafe.objectFieldOffset(Pi0ov.class.getDeclaredField("_prev$volatile"));
    }

    public Pi0ov(LVYjUYW lVYjUYW) {
        this._prev$volatile = lVYjUYW;
    }

    public abstract boolean HFMOOd6dn();

    public final Pi0ov UgSSdblux() {
        whjgU.getClass();
        return (Pi0ov) eRfEIjhl.f6rOkeW.getObjectVolatile(this, ul9uLJUM);
    }

    public final Pi0ov ezDzCv6() {
        Pi0ov UgSSdblux = UgSSdblux();
        while (UgSSdblux != null && UgSSdblux.HFMOOd6dn()) {
            whjgU.getClass();
            UgSSdblux = (Pi0ov) eRfEIjhl.f6rOkeW.getObjectVolatile(UgSSdblux, ul9uLJUM);
        }
        return UgSSdblux;
    }

    public final Object l844Z() {
        f6rOkeW.getClass();
        return eRfEIjhl.f6rOkeW.getObjectVolatile(this, ezDzCv6);
    }

    public final void pCMOplmOO() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Unsafe unsafe;
        Object objectVolatile;
        Pi0ov ul9uLJUM2;
        if (ul9uLJUM() == null) {
            return;
        }
        while (true) {
            Pi0ov ezDzCv62 = ezDzCv6();
            Pi0ov ul9uLJUM3 = ul9uLJUM();
            ul9uLJUM3.getClass();
            while (ul9uLJUM3.HFMOOd6dn() && (ul9uLJUM2 = ul9uLJUM3.ul9uLJUM()) != null) {
                ul9uLJUM3 = ul9uLJUM2;
            }
            do {
                atomicReferenceFieldUpdater = whjgU;
                atomicReferenceFieldUpdater.getClass();
                unsafe = eRfEIjhl.f6rOkeW;
                objectVolatile = unsafe.getObjectVolatile(ul9uLJUM3, ul9uLJUM);
            } while (!v9PYFr2V.u7AVZt5(atomicReferenceFieldUpdater, ul9uLJUM3, objectVolatile, ((Pi0ov) objectVolatile) == null ? null : ezDzCv62));
            if (ezDzCv62 != null) {
                f6rOkeW.getClass();
                unsafe.putObjectVolatile(ezDzCv62, ezDzCv6, ul9uLJUM3);
            }
            if (!ul9uLJUM3.HFMOOd6dn() || ul9uLJUM3.ul9uLJUM() == null) {
                if (ezDzCv62 == null || !ezDzCv62.HFMOOd6dn()) {
                    return;
                }
            }
        }
    }

    public final Pi0ov ul9uLJUM() {
        Object l844Z = l844Z();
        if (l844Z == EffectDef_kg2B870dM.whjgU) {
            return null;
        }
        return (Pi0ov) l844Z;
    }

    public final void whjgU() {
        whjgU.getClass();
        eRfEIjhl.f6rOkeW.putObjectVolatile(this, ul9uLJUM, (Object) null);
    }
}
