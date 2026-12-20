package defpackage;

import android.os.Process;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public final class zDpElX extends Thread {
    public final ConcurrentLinkedQueue AAWjF6fH;
    public volatile List ADIKda;
    public volatile boolean ETXmI;
    public final Object QVd7WzeM;
    public final /* synthetic */ BRbRmh4 yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zDpElX(BRbRmh4 bRbRmh4) {
        super("keyflow-audio-decode");
        this.yzolvGg = bRbRmh4;
        this.ADIKda = iSrlW8ZYG.ADIKda;
        this.AAWjF6fH = new ConcurrentLinkedQueue();
        this.QVd7WzeM = new Object();
        setDaemon(true);
    }

    public final void ezDzCv6() {
        this.ETXmI = true;
        f6rOkeW();
        join(500L);
    }

    public final void f6rOkeW() {
        synchronized (this.QVd7WzeM) {
            this.QVd7WzeM.notify();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0050, code lost:
    
        r1 = r9.QVd7WzeM;
        r2 = r9.yzolvGg;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0054, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0057, code lost:
    
        if (r9.ETXmI != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r2.l844Z != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x005d, code lost:
    
        r9.QVd7WzeM.wait(20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0067, code lost:
    
        monitor-exit(r1);
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Process.setThreadPriority(-16);
        while (!this.ETXmI && !this.yzolvGg.l844Z) {
            try {
                try {
                    while (true) {
                        try {
                            MediaCodec_N3R6yINNc n3R6yINNc = (MediaCodec_N3R6yINNc) this.AAWjF6fH.poll();
                            if (n3R6yINNc == null) {
                                break;
                            } else {
                                n3R6yINNc.ul9uLJUM();
                            }
                        } catch (OutOfMemoryError unused) {
                            List list = this.ADIKda;
                            int size = list.size();
                            for (int i = 0; i < size; i++) {
                                ((MediaCodec_N3R6yINNc) list.get(i)).pCMOplmOO();
                            }
                            try {
                                u0PklcW1.f6rOkeW("out Ads_of memory: audio windows released");
                            } catch (Throwable unused2) {
                            }
                            Object obj = this.QVd7WzeM;
                            BRbRmh4 bRbRmh4 = this.yzolvGg;
                            synchronized (obj) {
                                if (!this.ETXmI && !bRbRmh4.l844Z) {
                                    this.QVd7WzeM.wait(250L);
                                }
                            }
                        }
                    }
                    List list2 = this.ADIKda;
                    int size2 = list2.size();
                    boolean Ads_z = false;
                    for (int i2 = 0; i2 < size2 && !this.ETXmI && !this.yzolvGg.l844Z; i2++) {
                        if (!((MediaCodec_N3R6yINNc) list2.get(i2)).HFMOOd6dn(SystemClock.uptimeMillis() + 10) && !Ads_z) {
                            Ads_z = false;
                        }
                        Ads_z = true;
                    }
                } catch (InterruptedException unused3) {
                    Thread.currentThread().interrupt();
                    Iterator it = this.ADIKda.iterator();
                    while (it.hasNext()) {
                        ((MediaCodec_N3R6yINNc) it.next()).ul9uLJUM();
                    }
                    this.ADIKda = iSrlW8ZYG.ADIKda;
                    while (true) {
                        MediaCodec_N3R6yINNc n3R6yINNc2 = (MediaCodec_N3R6yINNc) this.AAWjF6fH.poll();
                        if (n3R6yINNc2 == null) {
                            return;
                        } else {
                            n3R6yINNc2.ul9uLJUM();
                        }
                    }
                } catch (Exception unused4) {
                    Iterator it2 = this.ADIKda.iterator();
                    while (it2.hasNext()) {
                        ((MediaCodec_N3R6yINNc) it2.next()).ul9uLJUM();
                    }
                    this.ADIKda = iSrlW8ZYG.ADIKda;
                    while (true) {
                        MediaCodec_N3R6yINNc n3R6yINNc3 = (MediaCodec_N3R6yINNc) this.AAWjF6fH.poll();
                        if (n3R6yINNc3 == null) {
                            return;
                        } else {
                            n3R6yINNc3.ul9uLJUM();
                        }
                    }
                }
            } catch (Throwable th) {
                Iterator it3 = this.ADIKda.iterator();
                while (it3.hasNext()) {
                    ((MediaCodec_N3R6yINNc) it3.next()).ul9uLJUM();
                }
                this.ADIKda = iSrlW8ZYG.ADIKda;
                while (true) {
                    MediaCodec_N3R6yINNc n3R6yINNc4 = (MediaCodec_N3R6yINNc) this.AAWjF6fH.poll();
                    if (n3R6yINNc4 == null) {
                        throw th;
                    }
                    n3R6yINNc4.ul9uLJUM();
                }
            }
        }
        Iterator it4 = this.ADIKda.iterator();
        while (it4.hasNext()) {
            ((MediaCodec_N3R6yINNc) it4.next()).ul9uLJUM();
        }
        this.ADIKda = iSrlW8ZYG.ADIKda;
        while (true) {
            MediaCodec_N3R6yINNc n3R6yINNc5 = (MediaCodec_N3R6yINNc) this.AAWjF6fH.poll();
            if (n3R6yINNc5 == null) {
                return;
            } else {
                n3R6yINNc5.ul9uLJUM();
            }
        }
    }

    public final void whjgU(MediaCodec_N3R6yINNc n3R6yINNc) {
        n3R6yINNc.ETXmI = true;
        this.AAWjF6fH.add(n3R6yINNc);
        f6rOkeW();
    }
}
