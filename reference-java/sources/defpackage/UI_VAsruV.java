package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public final class UI_VAsruV extends UI_d8JNVniWx {
    public final /* synthetic */ Graphics_x1Yof7A UgSSdblux;
    public final /* synthetic */ MKA2OqNGg l844Z;
    public final /* synthetic */ Graphics_x1Yof7A ul9uLJUM;

    public UI_VAsruV(Graphics_x1Yof7A x1yof7a, MKA2OqNGg mKA2OqNGg, Graphics_x1Yof7A x1yof7a2) {
        this.ul9uLJUM = x1yof7a;
        this.l844Z = mKA2OqNGg;
        this.UgSSdblux = x1yof7a2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r4.intValue() == r8.getSemanticsOwner().f6rOkeW().HFMOOd6dn) goto L19;
     */
    @Override // defpackage.UI_d8JNVniWx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ezDzCv6(View view, IpEYJvcJe ipEYJvcJe) {
        AccessibilityNodeInfo accessibilityNodeInfo = ipEYJvcJe.f6rOkeW;
        this.f6rOkeW.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Graphics_x1Yof7A x1yof7a = this.ul9uLJUM;
        PoseTrack_iiBFhl6 iibfhl6 = x1yof7a.efpUr;
        if (iibfhl6.VqSO4Lt()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        MKA2OqNGg mKA2OqNGg = this.l844Z;
        MKA2OqNGg O6GpiiET = mKA2OqNGg.O6GpiiET();
        while (true) {
            if (O6GpiiET == null) {
                O6GpiiET = null;
                break;
            } else if (O6GpiiET.HyZdy.pCMOplmOO(8)) {
                break;
            } else {
                O6GpiiET = O6GpiiET.O6GpiiET();
            }
        }
        Integer valueOf = O6GpiiET != null ? Integer.valueOf(O6GpiiET.AAWjF6fH) : null;
        if (valueOf != null) {
        }
        valueOf = -1;
        int intValue = valueOf.intValue();
        ipEYJvcJe.whjgU = intValue;
        Graphics_x1Yof7A x1yof7a2 = this.UgSSdblux;
        accessibilityNodeInfo.setParent(x1yof7a2, intValue);
        int i = mKA2OqNGg.AAWjF6fH;
        int ul9uLJUM = iibfhl6.JDp16.ul9uLJUM(i);
        if (ul9uLJUM != -1) {
            PoseTrack_NaYVBm qLct9R1Ik = PoseTrack_WFQv2VwP.qLct9R1Ik(x1yof7a.getAndroidViewsHandler$ui_release(), ul9uLJUM);
            if (qLct9R1Ik != null) {
                accessibilityNodeInfo.setTraversalBefore(qLct9R1Ik);
            } else {
                accessibilityNodeInfo.setTraversalBefore(x1yof7a2, ul9uLJUM);
            }
            Graphics_x1Yof7A.l844Z(x1yof7a, i, accessibilityNodeInfo, iibfhl6.lfEweIeJ);
        }
        int ul9uLJUM2 = iibfhl6.rDKpR1.ul9uLJUM(i);
        if (ul9uLJUM2 != -1) {
            PoseTrack_NaYVBm qLct9R1Ik2 = PoseTrack_WFQv2VwP.qLct9R1Ik(x1yof7a.getAndroidViewsHandler$ui_release(), ul9uLJUM2);
            if (qLct9R1Ik2 != null) {
                accessibilityNodeInfo.setTraversalAfter(qLct9R1Ik2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(x1yof7a2, ul9uLJUM2);
            }
            Graphics_x1Yof7A.l844Z(x1yof7a, i, accessibilityNodeInfo, iibfhl6.j8bBm6Bc);
        }
    }
}
