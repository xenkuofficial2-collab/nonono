package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes2.dex */
public class XVygzJb0X {
    public static final /* synthetic */ AtomicIntegerFieldUpdater whjgU = AtomicIntegerFieldUpdater.newUpdater(XVygzJb0X.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;
    public final Throwable f6rOkeW;

    public XVygzJb0X(Throwable th, boolean Ads_z) {
        this.f6rOkeW = th;
        this._handled$volatile = Ads_z ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f6rOkeW + ']';
    }
}
