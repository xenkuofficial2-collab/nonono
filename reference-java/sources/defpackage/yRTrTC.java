package defpackage;

/* loaded from: classes2.dex */
public final class yRTrTC extends pwbvDoc {
    public final Throwable f6rOkeW;

    public yRTrTC(Throwable th) {
        this.f6rOkeW = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yRTrTC) {
            return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, ((yRTrTC) obj).f6rOkeW);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f6rOkeW;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // defpackage.pwbvDoc
    public final String toString() {
        return "Closed(" + this.f6rOkeW + ')';
    }
}
