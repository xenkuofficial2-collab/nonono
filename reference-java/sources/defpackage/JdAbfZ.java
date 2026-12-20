package defpackage;

import android.view.MotionEvent;

/* loaded from: classes.dex */
public final class JdAbfZ extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ UI_k8uVWV89Z QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ JdAbfZ(UI_k8uVWV89Z k8uvwv89z, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = k8uvwv89z;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        boolean dispatchTouchEvent;
        int i = this.AAWjF6fH;
        UI_k8uVWV89Z k8uvwv89z = this.QVd7WzeM;
        switch (i) {
            case 0:
                G03L4g g03L4g = (G03L4g) obj;
                Graphics_x1Yof7A x1yof7a = g03L4g instanceof Graphics_x1Yof7A ? (Graphics_x1Yof7A) g03L4g : null;
                if (x1yof7a != null) {
                    x1yof7a.getAndroidViewsHandler$ui_release().removeViewInLayout(k8uvwv89z);
                    GLRender_Nah0nt.AAWjF6fH(x1yof7a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(x1yof7a.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(k8uvwv89z));
                    k8uvwv89z.setImportantForAccessibility(0);
                }
                k8uvwv89z.removeAllViewsInLayout();
                return RHta768t.f6rOkeW;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (motionEvent.getActionMasked()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        dispatchTouchEvent = k8uvwv89z.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        dispatchTouchEvent = k8uvwv89z.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(dispatchTouchEvent);
        }
    }
}
