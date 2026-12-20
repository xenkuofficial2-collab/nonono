package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.RelativeLayout;

/* loaded from: classes2.dex */
public final class UI_zj1 extends RelativeLayout {
    public boolean AAWjF6fH;
    public final x ADIKda;

    public UI_zj1(Context context, String str, String str2, String str3) {
        super(context);
        x xVar = new x(context);
        xVar.ezDzCv6 = str;
        this.ADIKda = xVar;
        xVar.l844Z = str2;
        xVar.ul9uLJUM = str3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.AAWjF6fH) {
            return false;
        }
        this.ADIKda.f6rOkeW(motionEvent);
        return false;
    }
}
