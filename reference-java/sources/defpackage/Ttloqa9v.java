package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final /* synthetic */ class Ttloqa9v implements YwNa7r, zVqhjwE {
    public final /* synthetic */ AtomicReference ADIKda;

    public Ttloqa9v(AtomicReference atomicReference) {
        this.ADIKda = atomicReference;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof YwNa7r) && (obj instanceof zVqhjwE)) {
            return whjgU().equals(((zVqhjwE) obj).whjgU());
        }
        return false;
    }

    public final int hashCode() {
        return whjgU().hashCode();
    }

    @Override // defpackage.YwNa7r
    public final Object ul9uLJUM(Object obj, Skjdi skjdi) {
        this.ADIKda.set((vIVJbt2) obj);
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.zVqhjwE
    public final EevsR whjgU() {
        return new mEkpBQE(2, 4, AtomicReference.class, this.ADIKda, "set", "set(Ljava/lang/Object;)V");
    }
}
