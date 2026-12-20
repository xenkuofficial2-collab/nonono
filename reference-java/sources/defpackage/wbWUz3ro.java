package defpackage;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class wbWUz3ro {
    public static final wbWUz3ro AAWjF6fH;
    public static final wbWUz3ro ADIKda;
    public static final wbWUz3ro HFMOOd6dn;
    public static final wbWUz3ro QVd7WzeM;
    public static final wbWUz3ro UgSSdblux;
    public static final wbWUz3ro l844Z;
    public static final wbWUz3ro pCMOplmOO;
    public static final wbWUz3ro ul9uLJUM;
    public final Class ezDzCv6;
    public final Object f6rOkeW;
    public final int whjgU;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
        new wbWUz3ro(1, (String) null);
        new wbWUz3ro(2, (String) null);
        new wbWUz3ro(4, (String) null);
        new wbWUz3ro(8, (String) null);
        new wbWUz3ro(16, (String) null);
        new wbWUz3ro(32, (String) null);
        ul9uLJUM = new wbWUz3ro(64, (String) null);
        l844Z = new wbWUz3ro(Token.CATCH, (String) null);
        new wbWUz3ro(256, XUIGFi.class);
        new wbWUz3ro(512, XUIGFi.class);
        new wbWUz3ro(1024, M1spabV.class);
        new wbWUz3ro(2048, M1spabV.class);
        UgSSdblux = new wbWUz3ro(4096, (String) null);
        HFMOOd6dn = new wbWUz3ro(8192, (String) null);
        new wbWUz3ro(16384, (String) null);
        new wbWUz3ro(32768, (String) null);
        new wbWUz3ro(Parser.ARGC_LIMIT, (String) null);
        new wbWUz3ro(131072, NARha.class);
        new wbWUz3ro(262144, (String) null);
        new wbWUz3ro(524288, (String) null);
        new wbWUz3ro(1048576, (String) null);
        new wbWUz3ro(2097152, ym4fJ.class);
        new wbWUz3ro(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new wbWUz3ro(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, mCkqlpwE5.class);
        pCMOplmOO = new wbWUz3ro(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        ADIKda = new wbWUz3ro(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        AAWjF6fH = new wbWUz3ro(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        QVd7WzeM = new wbWUz3ro(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            accessibilityAction18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
            accessibilityAction = accessibilityAction18;
        } else {
            accessibilityAction = null;
        }
        new wbWUz3ro(accessibilityAction, R.id.accessibilityActionPageUp, null, null, null);
        if (i >= 29) {
            accessibilityAction17 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
            accessibilityAction2 = accessibilityAction17;
        } else {
            accessibilityAction2 = null;
        }
        new wbWUz3ro(accessibilityAction2, R.id.accessibilityActionPageDown, null, null, null);
        new wbWUz3ro(i >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        if (i >= 29) {
            accessibilityAction16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
            accessibilityAction3 = accessibilityAction16;
        } else {
            accessibilityAction3 = null;
        }
        new wbWUz3ro(accessibilityAction3, R.id.accessibilityActionPageRight, null, null, null);
        new wbWUz3ro(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new wbWUz3ro(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, D6fnzMt1P.class);
        new wbWUz3ro(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, BO3yFny9U.class);
        if (i >= 28) {
            accessibilityAction15 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
            accessibilityAction4 = accessibilityAction15;
        } else {
            accessibilityAction4 = null;
        }
        new wbWUz3ro(accessibilityAction4, R.id.accessibilityActionShowTooltip, null, null, null);
        if (i >= 28) {
            accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            accessibilityAction5 = accessibilityAction14;
        } else {
            accessibilityAction5 = null;
        }
        new wbWUz3ro(accessibilityAction5, R.id.accessibilityActionHideTooltip, null, null, null);
        new wbWUz3ro(i >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        if (i >= 30) {
            accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            accessibilityAction6 = accessibilityAction13;
        } else {
            accessibilityAction6 = null;
        }
        new wbWUz3ro(accessibilityAction6, R.id.accessibilityActionImeEnter, null, null, null);
        new wbWUz3ro(i >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        if (i >= 32) {
            accessibilityAction12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
            accessibilityAction7 = accessibilityAction12;
        } else {
            accessibilityAction7 = null;
        }
        new wbWUz3ro(accessibilityAction7, R.id.accessibilityActionDragDrop, null, null, null);
        if (i >= 32) {
            accessibilityAction11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
            accessibilityAction8 = accessibilityAction11;
        } else {
            accessibilityAction8 = null;
        }
        new wbWUz3ro(accessibilityAction8, R.id.accessibilityActionDragCancel, null, null, null);
        if (i >= 33) {
            accessibilityAction10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            accessibilityAction9 = accessibilityAction10;
        } else {
            accessibilityAction9 = null;
        }
        new wbWUz3ro(accessibilityAction9, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        new wbWUz3ro(i >= 34 ? J2RMQf.f6rOkeW() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public wbWUz3ro(Object obj, int i, CharSequence charSequence, LjKd2uY1K ljKd2uY1K, Class cls) {
        this.whjgU = i;
        if (obj == null) {
            this.f6rOkeW = new AccessibilityNodeInfo.AccessibilityAction(i, charSequence);
        } else {
            this.f6rOkeW = obj;
        }
        this.ezDzCv6 = cls;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof wbWUz3ro)) {
            return false;
        }
        Object obj2 = ((wbWUz3ro) obj).f6rOkeW;
        Object obj3 = this.f6rOkeW;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int f6rOkeW() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f6rOkeW).getId();
    }

    public final int hashCode() {
        Object obj = this.f6rOkeW;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String ezDzCv6 = IpEYJvcJe.ezDzCv6(this.whjgU);
        if (ezDzCv6.equals("ACTION_UNKNOWN")) {
            Object obj = this.f6rOkeW;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                ezDzCv6 = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(ezDzCv6);
        return sb.toString();
    }

    public wbWUz3ro(int i, Class cls) {
        this(null, i, null, null, cls);
    }

    public wbWUz3ro(int i, String str) {
        this(null, i, str, null, null);
    }
}
