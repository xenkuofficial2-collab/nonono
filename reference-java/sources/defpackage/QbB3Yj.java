package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class QbB3Yj {
    public static final Model3D_ts1 ezDzCv6 = new Model3D_ts1(17);
    public final llfS79duH f6rOkeW;
    public final AtomicReference whjgU = new AtomicReference(null);

    public QbB3Yj(llfS79duH llfs79duh) {
        this.f6rOkeW = llfs79duh;
        llfs79duh.f6rOkeW(new Net_UkNN4wF(3, this));
    }

    public final boolean ezDzCv6() {
        QbB3Yj qbB3Yj = (QbB3Yj) this.whjgU.get();
        return qbB3Yj != null && qbB3Yj.ezDzCv6();
    }

    public final Model3D_ts1 f6rOkeW() {
        QbB3Yj qbB3Yj = (QbB3Yj) this.whjgU.get();
        return qbB3Yj == null ? ezDzCv6 : qbB3Yj.f6rOkeW();
    }

    public final boolean whjgU() {
        QbB3Yj qbB3Yj = (QbB3Yj) this.whjgU.get();
        return qbB3Yj != null && qbB3Yj.whjgU();
    }
}
