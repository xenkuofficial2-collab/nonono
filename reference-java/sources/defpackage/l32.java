package defpackage;

/* loaded from: classes2.dex */
public final class l32 implements o32 {
    public static final Object QVd7WzeM = new Object();
    public volatile Object AAWjF6fH;
    public volatile m32 ADIKda;

    /* JADX WARN: Multi-variable type inference failed */
    public static l32 f6rOkeW(m32 m32Var) {
        if (m32Var instanceof l32) {
            return (l32) m32Var;
        }
        l32 l32Var = new l32();
        l32Var.AAWjF6fH = QVd7WzeM;
        l32Var.ADIKda = m32Var;
        return l32Var;
    }

    @Override // defpackage.o32
    public final Object ul9uLJUM() {
        Object obj = this.AAWjF6fH;
        Object obj2 = QVd7WzeM;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.AAWjF6fH;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object ul9uLJUM = this.ADIKda.ul9uLJUM();
                Object obj4 = this.AAWjF6fH;
                if (obj4 != obj2 && obj4 != ul9uLJUM) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + ul9uLJUM + ". This Net_is likely due to a circular dependency.");
                }
                this.AAWjF6fH = ul9uLJUM;
                this.ADIKda = null;
                return ul9uLJUM;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
