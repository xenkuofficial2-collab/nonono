package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes2.dex */
public final class IV7CAx extends XVygzJb0X {
    public static final /* synthetic */ AtomicIntegerFieldUpdater ezDzCv6 = AtomicIntegerFieldUpdater.newUpdater(IV7CAx.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IV7CAx(PoseTrack_fPHcPXCO fphcpxco, Throwable th, boolean Ads_z) {
        super(th, Ads_z);
        if (th == null) {
            th = new CancellationException("Continuation " + fphcpxco + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}
