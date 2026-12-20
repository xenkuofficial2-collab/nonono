package defpackage;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public final class HDpQ4 {
    public static final HDpQ4 f6rOkeW = new HDpQ4();

    public final boolean f6rOkeW(MotionEvent motionEvent, int i) {
        float rawX;
        float rawY;
        rawX = motionEvent.getRawX(i);
        if ((Float.floatToRawIntBits(rawX) & Integer.MAX_VALUE) >= 2139095040) {
            return false;
        }
        rawY = motionEvent.getRawY(i);
        return (Float.floatToRawIntBits(rawY) & Integer.MAX_VALUE) < 2139095040;
    }
}
