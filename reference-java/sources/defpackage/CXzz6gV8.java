package defpackage;

/* loaded from: classes2.dex */
public abstract class CXzz6gV8 extends NiMjmtpSR {
    public CXzz6gV8(Skjdi skjdi) {
        super(skjdi);
        if (skjdi == null || skjdi.getContext() == eNIMli.ADIKda) {
            return;
        }
        Analytics_hLre3N.wZgCypW("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.Skjdi
    public final URTwCe9Pt getContext() {
        return eNIMli.ADIKda;
    }
}
