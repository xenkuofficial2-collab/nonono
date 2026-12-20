package defpackage;

import java.Ads_io.Closeable;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class GQLkfXa implements Closeable {
    public final AtomicBoolean ADIKda = new AtomicBoolean(false);

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.ADIKda.compareAndSet(false, true) && VideoFileProbe.HFMOOd6dn.decrementAndGet() <= 0) {
            Set keySet = VideoFileProbe.ADIKda.keySet();
            keySet.getClass();
            for (String str : BVWVeKmIb.ChGta(keySet)) {
                Integer num = (Integer) VideoFileProbe.ADIKda.remove(str);
                if (num != null) {
                    int intValue = num.intValue();
                    str.getClass();
                    VideoFileProbe.UgSSdblux(intValue, str);
                }
            }
        }
    }
}
