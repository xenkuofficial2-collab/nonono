package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;

/* loaded from: classes.dex */
public final class SfkinLMiv extends VpuE4n implements OeH2scV0n {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ UI_k8uVWV89Z QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ SfkinLMiv(UI_k8uVWV89Z k8uvwv89z, int i) {
        super(0);
        this.AAWjF6fH = i;
        this.QVd7WzeM = k8uvwv89z;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        CqxjJ snapshotObserver;
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        UI_k8uVWV89Z k8uvwv89z = this.QVd7WzeM;
        switch (i) {
            case 0:
                k8uvwv89z.getLayoutNode().YjE2wtb2();
                break;
            case 1:
                if (k8uvwv89z.yzolvGg && k8uvwv89z.isAttachedToWindow() && k8uvwv89z.getView().getParent() == k8uvwv89z) {
                    snapshotObserver = k8uvwv89z.getSnapshotObserver();
                    snapshotObserver.f6rOkeW(k8uvwv89z, PoseTrack_b2K87u.rGxYDgGQl, k8uvwv89z.getUpdate());
                    break;
                }
                break;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                k8uvwv89z.j8bBm6Bc.saveHierarchyState(sparseArray);
                break;
            case 3:
                k8uvwv89z.getReleaseBlock().invoke(k8uvwv89z.j8bBm6Bc);
                UI_k8uVWV89Z.LyrUgTu(k8uvwv89z);
                break;
            case 4:
                k8uvwv89z.getResetBlock().invoke(k8uvwv89z.j8bBm6Bc);
                break;
            default:
                k8uvwv89z.getUpdateBlock().invoke(k8uvwv89z.j8bBm6Bc);
                break;
        }
        return rHta768t;
    }
}
