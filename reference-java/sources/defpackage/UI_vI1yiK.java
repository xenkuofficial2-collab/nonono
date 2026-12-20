package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* loaded from: classes.dex */
public final class UI_vI1yiK extends VpuE4n implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ PoseTrack_iiBFhl6 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_vI1yiK(PoseTrack_iiBFhl6 iibfhl6, int i) {
        super(1);
        this.AAWjF6fH = i;
        this.QVd7WzeM = iibfhl6;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.AAWjF6fH;
        PoseTrack_iiBFhl6 iibfhl6 = this.QVd7WzeM;
        switch (i) {
            case 0:
                View view = iibfhl6.ul9uLJUM;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                R8tzIvSF r8tzIvSF = (R8tzIvSF) obj;
                if (r8tzIvSF.AAWjF6fH.contains(r8tzIvSF)) {
                    iibfhl6.ul9uLJUM.getSnapshotObserver().f6rOkeW(r8tzIvSF, iibfhl6.vnhhF08tq, new Ws0Rd(r8tzIvSF, 1, iibfhl6));
                }
                return RHta768t.f6rOkeW;
        }
    }
}
