package defpackage;

/* loaded from: classes2.dex */
public final class CRrg8 implements gogGO {
    public gogGO[] f6rOkeW;

    @Override // defpackage.gogGO
    public final bjlCyw9 f6rOkeW(Class cls) {
        for (gogGO goggo : this.f6rOkeW) {
            if (goggo.whjgU(cls)) {
                return goggo.f6rOkeW(cls);
            }
        }
        MLInfer_w0AmcI.qLct9R1Ik("No factory Net_is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // defpackage.gogGO
    public final boolean whjgU(Class cls) {
        for (gogGO goggo : this.f6rOkeW) {
            if (goggo.whjgU(cls)) {
                return true;
            }
        }
        return false;
    }
}
