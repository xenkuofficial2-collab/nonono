package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* loaded from: classes2.dex */
public final class g60 implements GestureDetector.OnGestureListener {
    public final UI_o50 f6rOkeW;
    public final Graphics_b60 whjgU;

    public g60(UI_o50 o50Var, Graphics_b60 b60Var) {
        this.f6rOkeW = o50Var;
        this.whjgU = b60Var;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        int y;
        int u7AVZt5;
        try {
            UI_o50 o50Var = this.f6rOkeW;
            if (o50Var != null) {
                int i = -1;
                if (Math.abs(f) > Math.abs(f2)) {
                    if (f > TimelineKeyframeEngine.ezDzCv6) {
                        y = (int) (((motionEvent2.getX() - motionEvent.getX()) / f) * 1000.0f);
                        i = 1;
                    } else {
                        if (f < TimelineKeyframeEngine.ezDzCv6) {
                            y = (int) (((motionEvent2.getX() - motionEvent.getX()) / f) * 1000.0f);
                            i = 2;
                        }
                        y = 0;
                    }
                    synchronized (o50Var) {
                        u7AVZt5 = o50Var.LyrUgTu.u7AVZt5();
                    }
                    if (i == u7AVZt5) {
                        o50Var.ezDzCv6(this.whjgU.ETXmI, y);
                        return false;
                    }
                } else {
                    if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                        y = (int) (((motionEvent2.getY() - motionEvent.getY()) / f2) * 1000.0f);
                        i = 8;
                    } else {
                        if (f2 < TimelineKeyframeEngine.ezDzCv6) {
                            y = (int) (((motionEvent2.getY() - motionEvent.getY()) / f2) * 1000.0f);
                            i = 4;
                        }
                        y = 0;
                    }
                    synchronized (o50Var) {
                    }
                }
            }
            return false;
        } finally {
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }
}
