package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes.dex */
public final class UI_JkMHun39O implements BrWb7v {
    public final /* synthetic */ UI_k8uVWV89Z f6rOkeW;
    public final /* synthetic */ MKA2OqNGg whjgU;

    public UI_JkMHun39O(UI_k8uVWV89Z k8uvwv89z, MKA2OqNGg mKA2OqNGg) {
        this.f6rOkeW = k8uvwv89z;
        this.whjgU = mKA2OqNGg;
    }

    @Override // defpackage.BrWb7v
    public final int ADIKda(g31EN g31en, List list, int i) {
        UI_k8uVWV89Z k8uvwv89z = this.f6rOkeW;
        ViewGroup.LayoutParams layoutParams = k8uvwv89z.getLayoutParams();
        layoutParams.getClass();
        k8uvwv89z.measure(PoseTrack_NaYVBm.QVd7WzeM(k8uvwv89z, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return k8uvwv89z.getMeasuredHeight();
    }

    @Override // defpackage.BrWb7v
    public final int HFMOOd6dn(g31EN g31en, List list, int i) {
        UI_k8uVWV89Z k8uvwv89z = this.f6rOkeW;
        ViewGroup.LayoutParams layoutParams = k8uvwv89z.getLayoutParams();
        layoutParams.getClass();
        k8uvwv89z.measure(PoseTrack_NaYVBm.QVd7WzeM(k8uvwv89z, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return k8uvwv89z.getMeasuredHeight();
    }

    @Override // defpackage.BrWb7v
    public final int f6rOkeW(g31EN g31en, List list, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        UI_k8uVWV89Z k8uvwv89z = this.f6rOkeW;
        ViewGroup.LayoutParams layoutParams = k8uvwv89z.getLayoutParams();
        layoutParams.getClass();
        k8uvwv89z.measure(makeMeasureSpec, PoseTrack_NaYVBm.QVd7WzeM(k8uvwv89z, 0, i, layoutParams.height));
        return k8uvwv89z.getMeasuredWidth();
    }

    @Override // defpackage.BrWb7v
    public final int l844Z(g31EN g31en, List list, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        UI_k8uVWV89Z k8uvwv89z = this.f6rOkeW;
        ViewGroup.LayoutParams layoutParams = k8uvwv89z.getLayoutParams();
        layoutParams.getClass();
        k8uvwv89z.measure(makeMeasureSpec, PoseTrack_NaYVBm.QVd7WzeM(k8uvwv89z, 0, i, layoutParams.height));
        return k8uvwv89z.getMeasuredWidth();
    }

    @Override // defpackage.BrWb7v
    public final KxXy8CJtq ul9uLJUM(FcxfHPJn fcxfHPJn, List list, long j) {
        UI_k8uVWV89Z k8uvwv89z = this.f6rOkeW;
        int childCount = k8uvwv89z.getChildCount();
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        if (childCount == 0) {
            return fcxfHPJn.Kw4VCW3(uj7tU9.AAWjF6fH(j), uj7tU9.ADIKda(j), lQieKsISC, PoseTrack_b2K87u.O6GpiiET);
        }
        if (uj7tU9.AAWjF6fH(j) != 0) {
            k8uvwv89z.getChildAt(0).setMinimumWidth(uj7tU9.AAWjF6fH(j));
        }
        if (uj7tU9.ADIKda(j) != 0) {
            k8uvwv89z.getChildAt(0).setMinimumHeight(uj7tU9.ADIKda(j));
        }
        int AAWjF6fH = uj7tU9.AAWjF6fH(j);
        int pCMOplmOO = uj7tU9.pCMOplmOO(j);
        ViewGroup.LayoutParams layoutParams = k8uvwv89z.getLayoutParams();
        layoutParams.getClass();
        int QVd7WzeM = PoseTrack_NaYVBm.QVd7WzeM(k8uvwv89z, AAWjF6fH, pCMOplmOO, layoutParams.width);
        int ADIKda = uj7tU9.ADIKda(j);
        int HFMOOd6dn = uj7tU9.HFMOOd6dn(j);
        ViewGroup.LayoutParams layoutParams2 = k8uvwv89z.getLayoutParams();
        layoutParams2.getClass();
        k8uvwv89z.measure(QVd7WzeM, PoseTrack_NaYVBm.QVd7WzeM(k8uvwv89z, ADIKda, HFMOOd6dn, layoutParams2.height));
        return fcxfHPJn.Kw4VCW3(k8uvwv89z.getMeasuredWidth(), k8uvwv89z.getMeasuredHeight(), lQieKsISC, new YSxJIfPoK(k8uvwv89z, this.whjgU, 1));
    }
}
