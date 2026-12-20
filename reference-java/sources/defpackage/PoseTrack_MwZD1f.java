package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class PoseTrack_MwZD1f implements qUliFDI, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long K9OlLG;
    public final View ADIKda;
    public boolean LyrUgTu;
    public boolean QVd7WzeM;
    public long wZgCypW;
    public final PriorityQueue AAWjF6fH = new PriorityQueue(11, new TKHsI1(0));
    public final Choreographer ETXmI = Choreographer.getInstance();
    public final BJJ4CtOA yzolvGg = new BJJ4CtOA();

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        if (r0 >= 30.0f) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PoseTrack_MwZD1f(View view) {
        float f;
        this.ADIKda = view;
        if (K9OlLG == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                f = display.getRefreshRate();
            }
            f = 60.0f;
            K9OlLG = (long) (1.0E9f / f);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.LyrUgTu = true;
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.LyrUgTu) {
            this.wZgCypW = j;
            this.ADIKda.post(this);
        }
    }

    @Override // defpackage.qUliFDI
    public final void f6rOkeW(PoseTrack_AOioOsi aOioOsi) {
        this.AAWjF6fH.add(new o73CqbAF(1, aOioOsi));
        if (this.QVd7WzeM) {
            return;
        }
        this.QVd7WzeM = true;
        this.ADIKda.post(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.LyrUgTu = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.LyrUgTu = false;
        this.ADIKda.removeCallbacks(this);
        this.ETXmI.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.AAWjF6fH;
        if (!priorityQueue.isEmpty() && this.QVd7WzeM && this.LyrUgTu) {
            View view = this.ADIKda;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean Ads_z = System.nanoTime() > (2 * K9OlLG) + nanos;
                BJJ4CtOA bJJ4CtOA = this.yzolvGg;
                bJJ4CtOA.f6rOkeW = Ads_z;
                bJJ4CtOA.whjgU = Math.max(this.wZgCypW, nanos) + K9OlLG;
                boolean z2 = false;
                while (!priorityQueue.isEmpty() && !z2) {
                    if (bJJ4CtOA.f6rOkeW) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            z2 = whjgU();
                        } finally {
                            Trace.endSection();
                        }
                    } else {
                        z2 = whjgU();
                    }
                }
                if (z2) {
                    this.ETXmI.postFrameCallback(this);
                } else {
                    this.QVd7WzeM = false;
                }
                EffectDef_lr.UhKhm3qDn(0L, "compose:lazy:prefetch:available_time_nanos");
                return;
            }
        }
        this.QVd7WzeM = false;
    }

    public final boolean whjgU() {
        BJJ4CtOA bJJ4CtOA = this.yzolvGg;
        long f6rOkeW = bJJ4CtOA.f6rOkeW();
        EffectDef_lr.UhKhm3qDn(f6rOkeW, "compose:lazy:prefetch:available_time_nanos");
        boolean Ads_z = true;
        if (f6rOkeW > 0) {
            PriorityQueue priorityQueue = this.AAWjF6fH;
            Object peek = priorityQueue.peek();
            peek.getClass();
            if (!((o73CqbAF) peek).whjgU.ezDzCv6(bJJ4CtOA)) {
                priorityQueue.poll();
                Ads_z = false;
            }
            bJJ4CtOA.f6rOkeW = false;
        }
        return Ads_z;
    }
}
