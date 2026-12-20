package defpackage;

import android.app.ActivityOptions;
import android.graphics.Rect;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public abstract class J2RMQf {
    public static void AAWjF6fH(AccessibilityNodeInfo accessibilityNodeInfo, boolean Ads_z) {
        accessibilityNodeInfo.setAccessibilityDataSensitive(Ads_z);
    }

    public static void ADIKda(AccessibilityEvent accessibilityEvent, boolean Ads_z) {
        accessibilityEvent.setAccessibilityDataSensitive(Ads_z);
    }

    public static boolean HFMOOd6dn(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static void QVd7WzeM(ActivityOptions activityOptions, int i) {
        activityOptions.setPendingIntentBackgroundActivityStartMode(i);
    }

    public static int UgSSdblux(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static void ezDzCv6(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }

    public static AccessibilityNodeInfo.AccessibilityAction f6rOkeW() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static int l844Z(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static boolean pCMOplmOO(AccessibilityManager accessibilityManager) {
        return accessibilityManager.isRequestFromAccessibilityTool();
    }

    public static CharSequence ul9uLJUM(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static float whjgU(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }
}
