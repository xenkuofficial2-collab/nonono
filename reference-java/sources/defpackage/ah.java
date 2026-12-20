package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class ah {
    public boolean f6rOkeW = false;
    public boolean whjgU = false;
    public float ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
    public final AtomicBoolean ul9uLJUM = new AtomicBoolean(false);

    public final synchronized boolean f6rOkeW(boolean Ads_z) {
        if (!this.ul9uLJUM.get()) {
            return Ads_z;
        }
        return this.f6rOkeW;
    }
}
