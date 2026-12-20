package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes.dex */
public final class UI_wSQhcSuWV extends ViewOutlineProvider {
    public final /* synthetic */ int f6rOkeW;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Outline outline2;
        switch (this.f6rOkeW) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(TimelineKeyframeEngine.ezDzCv6);
                return;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(TimelineKeyframeEngine.ezDzCv6);
                return;
            case 2:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(TimelineKeyframeEngine.ezDzCv6);
                return;
            case 3:
                if (!(view instanceof Graphics_mMuyMf9U) || (outline2 = ((Graphics_mMuyMf9U) view).yzolvGg) == null) {
                    return;
                }
                outline.set(outline2);
                return;
            default:
                view.getClass();
                throw new ClassCastException();
        }
    }
}
