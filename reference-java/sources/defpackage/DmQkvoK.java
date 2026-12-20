package defpackage;

/* loaded from: classes2.dex */
public final class DmQkvoK extends zNWfinI implements VI0YGtRVO, HZG6iE9 {
    public final void ETXmI() {
        if (this.wZgCypW) {
            MLInfer_w0AmcI.qLct9R1Ik("Kotlin reflection Net_is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
            return;
        }
        QfjWaFuW1 QVd7WzeM = QVd7WzeM();
        if (QVd7WzeM == this) {
            throw new GHYEctFv("Kotlin reflection implementation Net_is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((DmQkvoK) ((VI0YGtRVO) QVd7WzeM)).ETXmI();
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        ETXmI();
        throw null;
    }

    @Override // defpackage.KEnXnDQ4
    public final QfjWaFuW1 ul9uLJUM() {
        DHsPDwe.f6rOkeW.getClass();
        return this;
    }
}
