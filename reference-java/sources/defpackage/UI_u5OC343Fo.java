package defpackage;

import android.view.View;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class UI_u5OC343Fo implements View.OnAttachStateChangeListener {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object QVd7WzeM;

    public UI_u5OC343Fo(Graphics_xt xtVar, zo zoVar) {
        this.AAWjF6fH = zoVar;
        Objects.requireNonNull(xtVar);
        this.QVd7WzeM = xtVar;
    }

    private final void f6rOkeW(View view) {
    }

    private final void whjgU(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.ADIKda) {
            case 0:
                break;
            default:
                ((Graphics_xt) this.QVd7WzeM).efpUr(view, (zo) this.AAWjF6fH, 10);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.ADIKda) {
            case 0:
                ((View) this.AAWjF6fH).removeOnAttachStateChangeListener(this);
                ((PoseTrack_FyL4l) this.QVd7WzeM).v1apS();
                break;
        }
    }

    public UI_u5OC343Fo(View view, PoseTrack_FyL4l fyL4l) {
        this.AAWjF6fH = view;
        this.QVd7WzeM = fyL4l;
    }
}
