package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes2.dex */
public final class C0n40W {
    public static final /* synthetic */ AtomicIntegerFieldUpdater whjgU = AtomicIntegerFieldUpdater.newUpdater(C0n40W.class, "notCompletedCount$volatile");
    public final vRBA7n[] f6rOkeW;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C0n40W(vRBA7n[] vrba7nArr) {
        this.f6rOkeW = vrba7nArr;
        this.notCompletedCount$volatile = vrba7nArr.length;
    }
}
