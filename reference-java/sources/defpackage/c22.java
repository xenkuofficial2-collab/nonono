package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes2.dex */
public final class c22 extends AnimatorListenerAdapter {
    public final /* synthetic */ UI_v32 f6rOkeW;

    public c22(UI_v32 v32Var) {
        this.f6rOkeW = v32Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        UI_v32 v32Var = this.f6rOkeW;
        v32Var.setEnabled(true);
        v32Var.ADIKda.setEnabled(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        UI_v32 v32Var = this.f6rOkeW;
        v32Var.setEnabled(true);
        v32Var.ADIKda.setEnabled(true);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        UI_v32 v32Var = this.f6rOkeW;
        v32Var.setEnabled(false);
        v32Var.ADIKda.setEnabled(false);
    }
}
