package defpackage;

import android.os.SystemClock;

/* loaded from: classes2.dex */
public final class p60 {
    public boolean f6rOkeW;

    public final synchronized boolean ezDzCv6(long j) {
        if (j > 0) {
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j2 = j + elapsedRealtime;
                if (j2 < elapsedRealtime) {
                    whjgU();
                } else {
                    boolean Ads_z = false;
                    while (!this.f6rOkeW && elapsedRealtime < j2) {
                        try {
                            wait(j2 - elapsedRealtime);
                        } catch (InterruptedException unused) {
                            Ads_z = true;
                        }
                        elapsedRealtime = SystemClock.elapsedRealtime();
                    }
                    if (Ads_z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f6rOkeW;
    }

    public final synchronized boolean f6rOkeW() {
        if (this.f6rOkeW) {
            return false;
        }
        this.f6rOkeW = true;
        notifyAll();
        return true;
    }

    public final synchronized void whjgU() {
        boolean Ads_z = false;
        while (!this.f6rOkeW) {
            try {
                wait();
            } catch (InterruptedException unused) {
                Ads_z = true;
            }
        }
        if (Ads_z) {
            Thread.currentThread().interrupt();
        }
    }
}
