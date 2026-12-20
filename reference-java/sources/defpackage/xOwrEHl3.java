package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class xOwrEHl3 extends L92UM8Ei {
    public final AtomicReference f6rOkeW = new AtomicReference(null);

    @Override // defpackage.L92UM8Ei
    public final boolean f6rOkeW(xAhCtUKWB xahctukwb) {
        AtomicReference atomicReference = this.f6rOkeW;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(GLRender_Nah0nt.UgSSdblux);
        return true;
    }

    @Override // defpackage.L92UM8Ei
    public final Skjdi[] whjgU(xAhCtUKWB xahctukwb) {
        this.f6rOkeW.set(null);
        return EffectDef_rFNUJbAal.f6rOkeW;
    }
}
