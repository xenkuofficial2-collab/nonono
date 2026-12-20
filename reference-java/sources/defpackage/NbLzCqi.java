package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class NbLzCqi implements Xty5I {
    public static final /* synthetic */ AtomicReferenceFieldUpdater ETXmI;
    public static final /* synthetic */ long LyrUgTu;
    public static final /* synthetic */ long yzolvGg;
    public final dsxMWvDur ADIKda;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public static final /* synthetic */ AtomicIntegerFieldUpdater AAWjF6fH = AtomicIntegerFieldUpdater.newUpdater(NbLzCqi.class, "_isCompleting$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater QVd7WzeM = AtomicReferenceFieldUpdater.newUpdater(NbLzCqi.class, Object.class, "_rootCause$volatile");

    static {
        Unsafe unsafe = eRfEIjhl.f6rOkeW;
        LyrUgTu = unsafe.objectFieldOffset(NbLzCqi.class.getDeclaredField("_rootCause$volatile"));
        ETXmI = AtomicReferenceFieldUpdater.newUpdater(NbLzCqi.class, Object.class, "_exceptionsHolder$volatile");
        yzolvGg = unsafe.objectFieldOffset(NbLzCqi.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public NbLzCqi(dsxMWvDur dsxmwvdur, Throwable th) {
        this.ADIKda = dsxmwvdur;
        this._rootCause$volatile = th;
    }

    public final void ADIKda(Throwable th) {
        QVd7WzeM.getClass();
        eRfEIjhl.f6rOkeW.putObjectVolatile(this, LyrUgTu, th);
    }

    public final ArrayList HFMOOd6dn(Throwable th) {
        ArrayList arrayList;
        Object ezDzCv6 = ezDzCv6();
        if (ezDzCv6 == null) {
            arrayList = new ArrayList(4);
        } else if (ezDzCv6 instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(ezDzCv6);
            arrayList = arrayList2;
        } else {
            if (!(ezDzCv6 instanceof ArrayList)) {
                Analytics_hLre3N.QVd7WzeM(ezDzCv6, "State Net_is ");
                return null;
            }
            arrayList = (ArrayList) ezDzCv6;
        }
        Throwable l844Z = l844Z();
        if (l844Z != null) {
            arrayList.add(0, l844Z);
        }
        if (th != null && !th.equals(l844Z)) {
            arrayList.add(th);
        }
        pCMOplmOO(EffectDef_ts0.pCMOplmOO);
        return arrayList;
    }

    public final boolean UgSSdblux() {
        return l844Z() != null;
    }

    public final Object ezDzCv6() {
        ETXmI.getClass();
        return eRfEIjhl.f6rOkeW.getObjectVolatile(this, yzolvGg);
    }

    public final void f6rOkeW(Throwable th) {
        Throwable l844Z = l844Z();
        if (l844Z == null) {
            ADIKda(th);
            return;
        }
        if (th == l844Z) {
            return;
        }
        Object ezDzCv6 = ezDzCv6();
        if (ezDzCv6 == null) {
            pCMOplmOO(th);
            return;
        }
        if (!(ezDzCv6 instanceof Throwable)) {
            if (ezDzCv6 instanceof ArrayList) {
                ((ArrayList) ezDzCv6).add(th);
                return;
            } else {
                Analytics_hLre3N.QVd7WzeM(ezDzCv6, "State Net_is ");
                return;
            }
        }
        if (th == ezDzCv6) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(ezDzCv6);
        arrayList.add(th);
        pCMOplmOO(arrayList);
    }

    public final Throwable l844Z() {
        QVd7WzeM.getClass();
        return (Throwable) eRfEIjhl.f6rOkeW.getObjectVolatile(this, LyrUgTu);
    }

    public final void pCMOplmOO(Object obj) {
        ETXmI.getClass();
        eRfEIjhl.f6rOkeW.putObjectVolatile(this, yzolvGg, obj);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(UgSSdblux());
        sb.append(", completing=");
        sb.append(AAWjF6fH.get(this) != 0);
        sb.append(", rootCause=");
        sb.append(l844Z());
        sb.append(", exceptions=");
        sb.append(ezDzCv6());
        sb.append(", list=");
        sb.append(this.ADIKda);
        sb.append(']');
        return sb.toString();
    }

    @Override // defpackage.Xty5I
    public final dsxMWvDur ul9uLJUM() {
        return this.ADIKda;
    }

    @Override // defpackage.Xty5I
    public final boolean whjgU() {
        return l844Z() == null;
    }
}
