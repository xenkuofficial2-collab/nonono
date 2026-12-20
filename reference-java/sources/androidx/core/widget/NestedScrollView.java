package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.alluka.keyflawx.auth.AuthConfig;
import defpackage.BSqCq;
import defpackage.J2RMQf;
import defpackage.MMGBgqS;
import defpackage.MPkTA3x;
import defpackage.NOfoQRe8C;
import defpackage.NX6Zba8;
import defpackage.ODfsaj;
import defpackage.VQfF0JGw;
import defpackage.YLklNBk9A;
import defpackage.fW5TN4;
import defpackage.iu0;
import defpackage.merbN6e;
import defpackage.tXSWUx;
import defpackage.tmR69jjw0;
import defpackage.wa7e14;
import defpackage.xd5R7wH;
import defpackage.xiqAWK;
import defpackage.y7UJWYK6;
import defpackage.zgeDO;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements BSqCq {
    public long AAWjF6fH;
    public final float ADIKda;
    public final OverScroller ETXmI;
    public tXSWUx JDp16;
    public boolean K9OlLG;
    public final int LjzdkTaiR;
    public final EdgeEffect LyrUgTu;
    public final zgeDO Nz1TwXGk;
    public boolean O6GpiiET;
    public final Rect QVd7WzeM;
    public boolean VqSO4Lt;
    public int YjE2wtb2;
    public final int[] efpUr;
    public float j8bBm6Bc;
    public final int kYyJL6z;
    public final iu0 lfEweIeJ;
    public int nccOKIk2y;
    public View qLct9R1Ik;
    public final tmR69jjw0 rDKpR1;
    public VelocityTracker rGxYDgGQl;
    public boolean rj2oTU;
    public final int u7AVZt5;
    public boolean v1apS;
    public int wDcZsq;
    public final int[] wG8XtF;
    public int wZgCypW;
    public final EdgeEffect yzolvGg;
    public static final float IexGxNR = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final xiqAWK BeCsUfuE = new xiqAWK();
    public static final int[] jFnKp = {R.attr.fillViewport};

    public NestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.QVd7WzeM = new Rect();
        this.K9OlLG = true;
        this.VqSO4Lt = false;
        this.qLct9R1Ik = null;
        this.rj2oTU = false;
        this.v1apS = true;
        this.nccOKIk2y = -1;
        int i2 = 2;
        this.efpUr = new int[2];
        this.wG8XtF = new int[2];
        this.Nz1TwXGk = new zgeDO(getContext(), new ODfsaj(12, this));
        int i3 = Build.VERSION.SDK_INT;
        this.yzolvGg = i3 >= 31 ? NX6Zba8.f6rOkeW(context, attributeSet) : new EdgeEffect(context);
        this.LyrUgTu = i3 >= 31 ? NX6Zba8.f6rOkeW(context, attributeSet) : new EdgeEffect(context);
        this.ADIKda = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.ETXmI = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.LjzdkTaiR = viewConfiguration.getScaledTouchSlop();
        this.kYyJL6z = viewConfiguration.getScaledMinimumFlingVelocity();
        this.u7AVZt5 = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jFnKp, i, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.rDKpR1 = new tmR69jjw0(i2);
        iu0 iu0Var = new iu0();
        iu0Var.ETXmI = this;
        this.lfEweIeJ = iu0Var;
        setNestedScrollingEnabled(true);
        YLklNBk9A.whjgU(this, BeCsUfuE);
    }

    public static boolean QVd7WzeM(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && QVd7WzeM((View) parent, nestedScrollView);
    }

    public final boolean AAWjF6fH(int i) {
        int childCount;
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.QVd7WzeM;
        rect.top = 0;
        rect.bottom = height;
        if (z && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return VqSO4Lt(i, rect.top, rect.bottom);
    }

    @Override // defpackage.BSqCq
    public final boolean ADIKda(int i) {
        return (i & 2) != 0;
    }

    public final boolean ETXmI(View view, int i, int i2) {
        Rect rect = this.QVd7WzeM;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i >= getScrollY() && rect.top - i <= getScrollY() + i2;
    }

    @Override // defpackage.BSqCq
    public final void HFMOOd6dn(View view, int i) {
        tmR69jjw0 tmr69jjw0 = this.rDKpR1;
        if (i == 1) {
            tmr69jjw0.ezDzCv6 = 0;
        } else {
            tmr69jjw0.whjgU = 0;
        }
        LjzdkTaiR(i);
    }

    public final void K9OlLG(int i) {
        boolean z = i == 130;
        int height = getHeight();
        Rect rect = this.QVd7WzeM;
        if (z) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            int scrollY = getScrollY() - height;
            rect.top = scrollY;
            if (scrollY < 0) {
                rect.top = 0;
            }
        }
        int i2 = rect.top;
        int i3 = height + i2;
        rect.bottom = i3;
        VqSO4Lt(i, i2, i3);
    }

    public final void LjzdkTaiR(int i) {
        iu0 iu0Var = this.lfEweIeJ;
        ViewParent ezDzCv6 = iu0Var.ezDzCv6(i);
        if (ezDzCv6 != null) {
            NestedScrollView nestedScrollView = (NestedScrollView) iu0Var.ETXmI;
            if (ezDzCv6 instanceof BSqCq) {
                ((BSqCq) ezDzCv6).HFMOOd6dn(nestedScrollView, i);
            } else if (i == 0) {
                try {
                    ezDzCv6.onStopNestedScroll(nestedScrollView);
                } catch (AbstractMethodError unused) {
                    Objects.toString(ezDzCv6);
                }
            }
            if (i == 0) {
                iu0Var.AAWjF6fH = null;
            } else {
                if (i != 1) {
                    return;
                }
                iu0Var.QVd7WzeM = null;
            }
        }
    }

    public final void LyrUgTu(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.nccOKIk2y) {
            int i = actionIndex == 0 ? 1 : 0;
            this.wZgCypW = (int) motionEvent.getY(i);
            this.nccOKIk2y = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.rGxYDgGQl;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean O6GpiiET(int i, int i2) {
        boolean onStartNestedScroll;
        iu0 iu0Var = this.lfEweIeJ;
        View view = (NestedScrollView) iu0Var.ETXmI;
        if (iu0Var.ezDzCv6(i2) != null) {
            return true;
        }
        if (iu0Var.ADIKda) {
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z = parent instanceof BSqCq;
                if (z) {
                    onStartNestedScroll = ((BSqCq) parent).ADIKda(i);
                } else {
                    if (i2 == 0) {
                        try {
                            onStartNestedScroll = parent.onStartNestedScroll(view2, view, i);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(parent);
                        }
                    }
                    onStartNestedScroll = false;
                }
                if (onStartNestedScroll) {
                    if (i2 == 0) {
                        iu0Var.AAWjF6fH = parent;
                    } else if (i2 == 1) {
                        iu0Var.QVd7WzeM = parent;
                    }
                    if (z) {
                        ((BSqCq) parent).UgSSdblux(view2, view, i, i2);
                        return true;
                    }
                    if (i2 != 0) {
                        return true;
                    }
                    try {
                        parent.onNestedScrollAccepted(view2, view, i);
                        return true;
                    } catch (AbstractMethodError unused2) {
                        Objects.toString(parent);
                        return true;
                    }
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
        }
        return false;
    }

    @Override // defpackage.BSqCq
    public final void UgSSdblux(View view, View view2, int i, int i2) {
        tmR69jjw0 tmr69jjw0 = this.rDKpR1;
        if (i2 == 1) {
            tmr69jjw0.ezDzCv6 = i;
        } else {
            tmr69jjw0.whjgU = i;
        }
        O6GpiiET(2, i2);
    }

    public final boolean VqSO4Lt(int i, int i2, int i3) {
        boolean z;
        int height = getHeight();
        int scrollY = getScrollY();
        int i4 = height + scrollY;
        boolean z2 = i == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = focusables.get(i5);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i2 < bottom && top < i3) {
                boolean z4 = i2 < top && bottom < i3;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = (z2 && top < view.getTop()) || (!z2 && bottom > view.getBottom());
                    if (z3) {
                        if (z4) {
                            if (!z5) {
                            }
                            view = view2;
                        }
                    } else if (z4) {
                        view = view2;
                        z3 = true;
                    } else {
                        if (!z5) {
                        }
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i2 < scrollY || i3 > i4) {
            qLct9R1Ik(z2 ? i2 - scrollY : i3 - i4, 0, 1, true);
            z = true;
        } else {
            z = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i);
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
        } else {
            xd5R7wH.UgSSdblux("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        int round;
        int i;
        OverScroller overScroller = this.ETXmI;
        if (overScroller.isFinished()) {
            return;
        }
        overScroller.computeScrollOffset();
        int currY = overScroller.getCurrY();
        int i2 = currY - this.wDcZsq;
        int height = getHeight();
        EdgeEffect edgeEffect = this.yzolvGg;
        EdgeEffect edgeEffect2 = this.LyrUgTu;
        if (i2 <= 0 || merbN6e.wDcZsq(edgeEffect) == MPkTA3x.ezDzCv6) {
            if (i2 < 0 && merbN6e.wDcZsq(edgeEffect2) != MPkTA3x.ezDzCv6) {
                float f = height;
                round = Math.round(merbN6e.nxY6Wnl(edgeEffect2, (i2 * 4.0f) / f, 0.5f) * (f / 4.0f));
                if (round != i2) {
                    edgeEffect2.finish();
                }
            }
            int i3 = i2;
            this.wDcZsq = currY;
            int[] iArr = this.wG8XtF;
            iArr[1] = 0;
            this.lfEweIeJ.f6rOkeW(0, i3, 1, iArr, null);
            i = i3 - iArr[1];
            int scrollRange = getScrollRange();
            if (MMGBgqS.whjgU()) {
                wa7e14.f6rOkeW(this, Math.abs(overScroller.getCurrVelocity()));
            }
            if (i != 0) {
                int scrollY = getScrollY();
                wZgCypW(i, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i4 = i - scrollY2;
                iArr[1] = 0;
                this.lfEweIeJ.whjgU(0, scrollY2, 0, i4, this.efpUr, 1, iArr);
                i = i4 - iArr[1];
            }
            if (i != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    if (i < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) overScroller.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) overScroller.getCurrVelocity());
                    }
                }
                overScroller.abortAnimation();
                LjzdkTaiR(1);
            }
            if (overScroller.isFinished()) {
                postInvalidateOnAnimation();
                return;
            } else {
                LjzdkTaiR(1);
                return;
            }
        }
        round = Math.round(merbN6e.nxY6Wnl(edgeEffect, ((-i2) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (round != i2) {
            edgeEffect.finish();
        }
        i2 -= round;
        int i32 = i2;
        this.wDcZsq = currY;
        int[] iArr2 = this.wG8XtF;
        iArr2[1] = 0;
        this.lfEweIeJ.f6rOkeW(0, i32, 1, iArr2, null);
        i = i32 - iArr2[1];
        int scrollRange2 = getScrollRange();
        if (MMGBgqS.whjgU()) {
        }
        if (i != 0) {
        }
        if (i != 0) {
        }
        if (overScroller.isFinished()) {
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? (scrollY - max) + bottom : bottom;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z;
        if (!super.dispatchKeyEvent(keyEvent)) {
            this.QVd7WzeM.setEmpty();
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                    if (keyEvent.getAction() == 0) {
                        int keyCode = keyEvent.getKeyCode();
                        if (keyCode == 19) {
                            z = keyEvent.isAltPressed() ? AAWjF6fH(33) : f6rOkeW(33);
                        } else if (keyCode == 20) {
                            z = keyEvent.isAltPressed() ? AAWjF6fH(130) : f6rOkeW(130);
                        } else if (keyCode == 62) {
                            K9OlLG(keyEvent.isShiftPressed() ? 33 : 130);
                        } else if (keyCode == 92) {
                            z = AAWjF6fH(33);
                        } else if (keyCode == 93) {
                            z = AAWjF6fH(130);
                        } else if (keyCode == 122) {
                            K9OlLG(33);
                        } else if (keyCode == 123) {
                            K9OlLG(130);
                        }
                        if (z) {
                            return false;
                        }
                    }
                    z = false;
                    if (z) {
                    }
                }
            }
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View findFocus = findFocus();
                if (findFocus == this) {
                    findFocus = null;
                }
                View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
                if (findNextFocus != null && findNextFocus != this && findNextFocus.requestFocus(130)) {
                    z = true;
                    if (z) {
                    }
                }
            }
            z = false;
            if (z) {
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        ViewParent ezDzCv6;
        iu0 iu0Var = this.lfEweIeJ;
        if (iu0Var.ADIKda && (ezDzCv6 = iu0Var.ezDzCv6(0)) != null) {
            try {
                return ezDzCv6.onNestedFling((NestedScrollView) iu0Var.ETXmI, f, f2, z);
            } catch (AbstractMethodError unused) {
                Objects.toString(ezDzCv6);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        ViewParent ezDzCv6;
        iu0 iu0Var = this.lfEweIeJ;
        if (iu0Var.ADIKda && (ezDzCv6 = iu0Var.ezDzCv6(0)) != null) {
            try {
                return ezDzCv6.onNestedPreFling((NestedScrollView) iu0Var.ETXmI, f, f2);
            } catch (AbstractMethodError unused) {
                Objects.toString(ezDzCv6);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.lfEweIeJ.f6rOkeW(i, i2, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.lfEweIeJ.whjgU(i, i2, i3, i4, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.yzolvGg;
        int i2 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                i = getPaddingLeft();
            } else {
                i = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate(i, min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.LyrUgTu;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int save2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int max = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            i2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            max -= getPaddingBottom();
        }
        canvas.translate(i2 - width2, max);
        canvas.rotate(180.0f, width2, MPkTA3x.ezDzCv6);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(save2);
    }

    public final int ezDzCv6(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i2 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i - verticalFadingEdgeLength : i;
        int i3 = rect.bottom;
        if (i3 > i2 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i2, (childAt.getBottom() + layoutParams.bottomMargin) - i);
        }
        if (rect.top >= scrollY || i3 >= i2) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i2 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    public final boolean f6rOkeW(int i) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !ETXmI(findNextFocus, maxScrollAmount, getHeight())) {
            if (i == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            qLct9R1Ik(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.QVd7WzeM;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            qLct9R1Ik(ezDzCv6(rect), 0, 1, true);
            findNextFocus.requestFocus(i);
        }
        if (findFocus != null && findFocus.isFocused() && !ETXmI(findFocus, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return MPkTA3x.ezDzCv6;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        tmR69jjw0 tmr69jjw0 = this.rDKpR1;
        return tmr69jjw0.ezDzCv6 | tmr69jjw0.whjgU;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return MPkTA3x.ezDzCv6;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.j8bBm6Bc == MPkTA3x.ezDzCv6) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                xd5R7wH.UgSSdblux("Expected theme to define listPreferredItemHeight.");
                return MPkTA3x.ezDzCv6;
            }
            this.j8bBm6Bc = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.j8bBm6Bc;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.lfEweIeJ.ezDzCv6(0) != null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.lfEweIeJ.ADIKda;
    }

    @Override // defpackage.BSqCq
    public final void l844Z(int i, int i2, int i3, int[] iArr) {
        this.lfEweIeJ.f6rOkeW(i, i2, i3, iArr, null);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.VqSO4Lt = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x011a, code lost:
    
        if (r3 >= 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x00cf, code lost:
    
        if (r3 >= 0) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        float f2;
        float f3;
        long j;
        float f4;
        int i6;
        float sqrt;
        boolean z4;
        float f5;
        if (motionEvent.getAction() != 8 || this.rj2oTU) {
            return false;
        }
        if ((motionEvent.getSource() & 2) == 2) {
            i = 9;
            f = motionEvent.getAxisValue(9);
            i2 = (int) motionEvent.getX();
        } else if ((motionEvent.getSource() & 4194304) == 4194304) {
            f = motionEvent.getAxisValue(26);
            i2 = getWidth() / 2;
            i = 26;
        } else {
            f = 0.0f;
            i = 0;
            i2 = 0;
        }
        if (f == MPkTA3x.ezDzCv6) {
            return false;
        }
        qLct9R1Ik(-((int) (getVerticalScrollFactorCompat() * f)), i2, 1, (motionEvent.getSource() & 8194) == 8194);
        if (i == 0) {
            return true;
        }
        zgeDO zgedo = this.Nz1TwXGk;
        NestedScrollView nestedScrollView = (NestedScrollView) zgedo.whjgU.AAWjF6fH;
        int[] iArr = zgedo.pCMOplmOO;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (zgedo.UgSSdblux == source && zgedo.HFMOOd6dn == deviceId && zgedo.l844Z == i) {
            z = true;
            z2 = false;
            i3 = 0;
        } else {
            Context context = zgedo.f6rOkeW;
            z = true;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            int deviceId2 = motionEvent.getDeviceId();
            int source2 = motionEvent.getSource();
            i3 = 0;
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 34) {
                i4 = J2RMQf.UgSSdblux(viewConfiguration, deviceId2, i, source2);
            } else {
                InputDevice device = InputDevice.getDevice(deviceId2);
                if (device != null && device.getMotionRange(i, source2) != null) {
                    Resources resources = context.getResources();
                    int identifier = (source2 == 4194304 && i == 26) ? resources.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", AuthConfig.PLATFORM) : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier == -1) {
                        i4 = viewConfiguration.getScaledMinimumFlingVelocity();
                    } else if (identifier != 0) {
                        i4 = resources.getDimensionPixelSize(identifier);
                    }
                }
                i4 = Integer.MAX_VALUE;
            }
            iArr[0] = i4;
            int deviceId3 = motionEvent.getDeviceId();
            int source3 = motionEvent.getSource();
            if (i7 >= 34) {
                i5 = J2RMQf.l844Z(viewConfiguration, deviceId3, i, source3);
            } else {
                InputDevice device2 = InputDevice.getDevice(deviceId3);
                if (device2 != null && device2.getMotionRange(i, source3) != null) {
                    Resources resources2 = context.getResources();
                    int identifier2 = (source3 == 4194304 && i == 26) ? resources2.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", AuthConfig.PLATFORM) : -1;
                    Objects.requireNonNull(viewConfiguration);
                    if (identifier2 == -1) {
                        i5 = viewConfiguration.getScaledMaximumFlingVelocity();
                    } else if (identifier2 != 0) {
                        i5 = resources2.getDimensionPixelSize(identifier2);
                    }
                }
                i5 = Integer.MIN_VALUE;
            }
            iArr[1] = i5;
            zgedo.UgSSdblux = source;
            zgedo.HFMOOd6dn = deviceId;
            zgedo.l844Z = i;
            z2 = true;
        }
        int i8 = iArr[i3];
        VelocityTracker velocityTracker = zgedo.ezDzCv6;
        if (i8 == Integer.MAX_VALUE) {
            if (velocityTracker == null) {
                return z;
            }
            velocityTracker.recycle();
            zgedo.ezDzCv6 = null;
            return z;
        }
        if (velocityTracker == null) {
            zgedo.ezDzCv6 = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = zgedo.ezDzCv6;
        Map map = NOfoQRe8C.f6rOkeW;
        velocityTracker2.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            Map map2 = NOfoQRe8C.f6rOkeW;
            if (!map2.containsKey(velocityTracker2)) {
                map2.put(velocityTracker2, new VQfF0JGw());
            }
            VQfF0JGw vQfF0JGw = (VQfF0JGw) map2.get(velocityTracker2);
            long[] jArr = vQfF0JGw.whjgU;
            long eventTime = motionEvent.getEventTime();
            if (vQfF0JGw.ul9uLJUM != 0 && eventTime - jArr[vQfF0JGw.l844Z] > 40) {
                vQfF0JGw.ul9uLJUM = i3;
                vQfF0JGw.ezDzCv6 = MPkTA3x.ezDzCv6;
            }
            int i9 = (vQfF0JGw.l844Z + 1) % 20;
            vQfF0JGw.l844Z = i9;
            int i10 = vQfF0JGw.ul9uLJUM;
            if (i10 != 20) {
                vQfF0JGw.ul9uLJUM = i10 + 1;
            }
            vQfF0JGw.f6rOkeW[i9] = motionEvent.getAxisValue(26);
            jArr[vQfF0JGw.l844Z] = eventTime;
        }
        float f6 = Float.MAX_VALUE;
        velocityTracker2.computeCurrentVelocity(1000, Float.MAX_VALUE);
        VQfF0JGw vQfF0JGw2 = (VQfF0JGw) NOfoQRe8C.f6rOkeW.get(velocityTracker2);
        if (vQfF0JGw2 != null) {
            float[] fArr = vQfF0JGw2.f6rOkeW;
            long[] jArr2 = vQfF0JGw2.whjgU;
            int i11 = vQfF0JGw2.ul9uLJUM;
            if (i11 < 2) {
                z3 = z2;
                f4 = Float.MAX_VALUE;
            } else {
                int i12 = vQfF0JGw2.l844Z;
                int i13 = ((i12 + 20) - (i11 - 1)) % 20;
                long j2 = jArr2[i12];
                while (true) {
                    j = jArr2[i13];
                    long j3 = j2 - j;
                    f4 = f6;
                    i6 = vQfF0JGw2.ul9uLJUM;
                    if (j3 <= 100) {
                        break;
                    }
                    vQfF0JGw2.ul9uLJUM = i6 - 1;
                    i13 = (i13 + 1) % 20;
                    f6 = f4;
                }
                if (i6 >= 2) {
                    if (i6 == 2) {
                        int i14 = (i13 + 1) % 20;
                        if (j != jArr2[i14]) {
                            z3 = z2;
                            sqrt = fArr[i14] / (r5 - j);
                        }
                    } else {
                        float f7 = MPkTA3x.ezDzCv6;
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            if (i15 >= vQfF0JGw2.ul9uLJUM - 1) {
                                break;
                            }
                            int i17 = i15 + i13;
                            long j4 = jArr2[i17 % 20];
                            int i18 = (i17 + 1) % 20;
                            if (jArr2[i18] == j4) {
                                z4 = z2;
                            } else {
                                i16++;
                                z4 = z2;
                                float sqrt2 = (f7 < MPkTA3x.ezDzCv6 ? -1.0f : 1.0f) * ((float) Math.sqrt(2.0f * Math.abs(f7)));
                                float f8 = fArr[i18] / (jArr2[i18] - j4);
                                float abs = (Math.abs(f8) * (f8 - sqrt2)) + f7;
                                if (i16 == z) {
                                    abs *= 0.5f;
                                }
                                f7 = abs;
                            }
                            i15++;
                            z2 = z4;
                            z = true;
                        }
                        z3 = z2;
                        sqrt = ((float) Math.sqrt(Math.abs(r27) * 2.0f)) * (f7 < MPkTA3x.ezDzCv6 ? -1.0f : 1.0f);
                    }
                    f5 = sqrt * 1000.0f;
                    vQfF0JGw2.ezDzCv6 = f5;
                    if (f5 >= (-Math.abs(f4))) {
                        vQfF0JGw2.ezDzCv6 = -Math.abs(f4);
                    } else if (vQfF0JGw2.ezDzCv6 > Math.abs(f4)) {
                        vQfF0JGw2.ezDzCv6 = Math.abs(f4);
                    }
                }
                z3 = z2;
            }
            sqrt = MPkTA3x.ezDzCv6;
            f5 = sqrt * 1000.0f;
            vQfF0JGw2.ezDzCv6 = f5;
            if (f5 >= (-Math.abs(f4))) {
            }
        } else {
            z3 = z2;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            f2 = J2RMQf.whjgU(velocityTracker2, i);
        } else if (i == 0) {
            f2 = velocityTracker2.getXVelocity();
        } else if (i == 1) {
            f2 = velocityTracker2.getYVelocity();
        } else {
            VQfF0JGw vQfF0JGw3 = (VQfF0JGw) NOfoQRe8C.f6rOkeW.get(velocityTracker2);
            f2 = (vQfF0JGw3 == null || i != 26) ? MPkTA3x.ezDzCv6 : vQfF0JGw3.ezDzCv6;
        }
        float f9 = f2 * (-nestedScrollView.getVerticalScrollFactorCompat());
        float signum = Math.signum(f9);
        if (z3 || (signum != Math.signum(zgedo.ul9uLJUM) && signum != MPkTA3x.ezDzCv6)) {
            nestedScrollView.ETXmI.abortAnimation();
        }
        if (Math.abs(f9) < iArr[0]) {
            return true;
        }
        float max = Math.max(-r2, Math.min(f9, iArr[1]));
        if (max == MPkTA3x.ezDzCv6) {
            f3 = 0.0f;
        } else {
            nestedScrollView.ETXmI.abortAnimation();
            nestedScrollView.pCMOplmOO((int) max);
            f3 = max;
        }
        zgedo.ul9uLJUM = f3;
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        int action = motionEvent.getAction();
        boolean z = true;
        if (action == 2 && this.rj2oTU) {
            return true;
        }
        int i = action & 255;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    int i2 = this.nccOKIk2y;
                    if (i2 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i2)) != -1) {
                        int y = (int) motionEvent.getY(findPointerIndex);
                        if (Math.abs(y - this.wZgCypW) > this.LjzdkTaiR && (2 & getNestedScrollAxes()) == 0) {
                            this.rj2oTU = true;
                            this.wZgCypW = y;
                            if (this.rGxYDgGQl == null) {
                                this.rGxYDgGQl = VelocityTracker.obtain();
                            }
                            this.rGxYDgGQl.addMovement(motionEvent);
                            this.YjE2wtb2 = 0;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                } else if (i != 3) {
                    if (i == 6) {
                        LyrUgTu(motionEvent);
                    }
                }
            }
            this.rj2oTU = false;
            this.nccOKIk2y = -1;
            VelocityTracker velocityTracker = this.rGxYDgGQl;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.rGxYDgGQl = null;
            }
            if (this.ETXmI.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            LjzdkTaiR(0);
        } else {
            int y2 = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            int childCount = getChildCount();
            OverScroller overScroller = this.ETXmI;
            if (childCount > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y2 >= childAt.getTop() - scrollY && y2 < childAt.getBottom() - scrollY && x >= childAt.getLeft() && x < childAt.getRight()) {
                    this.wZgCypW = y2;
                    this.nccOKIk2y = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.rGxYDgGQl;
                    if (velocityTracker2 == null) {
                        this.rGxYDgGQl = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.rGxYDgGQl.addMovement(motionEvent);
                    overScroller.computeScrollOffset();
                    if (!v1apS(motionEvent) && overScroller.isFinished()) {
                        z = false;
                    }
                    this.rj2oTU = z;
                    O6GpiiET(2, 0);
                }
            }
            if (!v1apS(motionEvent) && overScroller.isFinished()) {
                z = false;
            }
            this.rj2oTU = z;
            VelocityTracker velocityTracker3 = this.rGxYDgGQl;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.rGxYDgGQl = null;
            }
        }
        return this.rj2oTU;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int i6 = 0;
        this.K9OlLG = false;
        View view = this.qLct9R1Ik;
        if (view != null && QVd7WzeM(view, this)) {
            View view2 = this.qLct9R1Ik;
            Rect rect = this.QVd7WzeM;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int ezDzCv6 = ezDzCv6(rect);
            if (ezDzCv6 != 0) {
                scrollBy(0, ezDzCv6);
            }
        }
        this.qLct9R1Ik = null;
        if (!this.VqSO4Lt) {
            if (this.JDp16 != null) {
                scrollTo(getScrollX(), this.JDp16.ADIKda);
                this.JDp16 = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i5 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i5 = 0;
            }
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i5 && scrollY >= 0) {
                i6 = paddingTop + scrollY > i5 ? i5 - paddingTop : scrollY;
            }
            if (i6 != scrollY) {
                scrollTo(getScrollX(), i6);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.VqSO4Lt = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.O6GpiiET && View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (z) {
            return false;
        }
        dispatchNestedFling(MPkTA3x.ezDzCv6, f2, true);
        pCMOplmOO((int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        this.lfEweIeJ.f6rOkeW(i, i2, 0, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        yzolvGg(null, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        UgSSdblux(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.scrollTo(i, i2);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (i == 2) {
            i = 130;
        } else if (i == 1) {
            i = 33;
        }
        View findNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i);
        if (findNextFocus != null && ETXmI(findNextFocus, 0, getHeight())) {
            return findNextFocus.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof tXSWUx)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        tXSWUx txswux = (tXSWUx) parcelable;
        super.onRestoreInstanceState(txswux.getSuperState());
        this.JDp16 = txswux;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        tXSWUx txswux = new tXSWUx(super.onSaveInstanceState());
        txswux.ADIKda = getScrollY();
        return txswux;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        View findFocus = findFocus();
        if (findFocus == null || this == findFocus || !ETXmI(findFocus, 0, i4)) {
            return;
        }
        Rect rect = this.QVd7WzeM;
        findFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(findFocus, rect);
        int ezDzCv6 = ezDzCv6(rect);
        if (ezDzCv6 != 0) {
            if (this.v1apS) {
                rGxYDgGQl(0, ezDzCv6, false);
            } else {
                scrollBy(0, ezDzCv6);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return ADIKda(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        HFMOOd6dn(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0127  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float nxY6Wnl;
        int round;
        if (this.rGxYDgGQl == null) {
            this.rGxYDgGQl = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.YjE2wtb2 = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f = this.YjE2wtb2;
        float f2 = MPkTA3x.ezDzCv6;
        obtain.offsetLocation(MPkTA3x.ezDzCv6, f);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.yzolvGg;
            EdgeEffect edgeEffect2 = this.LyrUgTu;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.rGxYDgGQl;
                velocityTracker.computeCurrentVelocity(1000, this.u7AVZt5);
                int yVelocity = (int) velocityTracker.getYVelocity(this.nccOKIk2y);
                if (Math.abs(yVelocity) >= this.kYyJL6z) {
                    if (merbN6e.wDcZsq(edgeEffect) != MPkTA3x.ezDzCv6) {
                        if (rj2oTU(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        } else {
                            pCMOplmOO(-yVelocity);
                        }
                    } else if (merbN6e.wDcZsq(edgeEffect2) != MPkTA3x.ezDzCv6) {
                        int i = -yVelocity;
                        if (rj2oTU(edgeEffect2, i)) {
                            edgeEffect2.onAbsorb(i);
                        } else {
                            pCMOplmOO(i);
                        }
                    } else {
                        int i2 = -yVelocity;
                        float f3 = i2;
                        if (!dispatchNestedPreFling(MPkTA3x.ezDzCv6, f3)) {
                            dispatchNestedFling(MPkTA3x.ezDzCv6, f3, true);
                            pCMOplmOO(i2);
                        }
                    }
                } else if (this.ETXmI.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.nccOKIk2y = -1;
                this.rj2oTU = false;
                VelocityTracker velocityTracker2 = this.rGxYDgGQl;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.rGxYDgGQl = null;
                }
                LjzdkTaiR(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.nccOKIk2y);
                if (findPointerIndex != -1) {
                    int y = (int) motionEvent.getY(findPointerIndex);
                    int i3 = this.wZgCypW - y;
                    float x = motionEvent.getX(findPointerIndex) / getWidth();
                    float height = i3 / getHeight();
                    if (merbN6e.wDcZsq(edgeEffect) != MPkTA3x.ezDzCv6) {
                        nxY6Wnl = -merbN6e.nxY6Wnl(edgeEffect, -height, x);
                        if (merbN6e.wDcZsq(edgeEffect) == MPkTA3x.ezDzCv6) {
                            edgeEffect.onRelease();
                        }
                    } else {
                        if (merbN6e.wDcZsq(edgeEffect2) != MPkTA3x.ezDzCv6) {
                            nxY6Wnl = merbN6e.nxY6Wnl(edgeEffect2, height, 1.0f - x);
                            if (merbN6e.wDcZsq(edgeEffect2) == MPkTA3x.ezDzCv6) {
                                edgeEffect2.onRelease();
                            }
                        }
                        round = Math.round(f2 * getHeight());
                        if (round != 0) {
                            invalidate();
                        }
                        int i4 = i3 - round;
                        if (!this.rj2oTU) {
                            int abs = Math.abs(i4);
                            int i5 = this.LjzdkTaiR;
                            if (abs > i5) {
                                ViewParent parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.rj2oTU = true;
                                i4 = i4 > 0 ? i4 - i5 : i4 + i5;
                            }
                        }
                        if (this.rj2oTU) {
                            int qLct9R1Ik = qLct9R1Ik(i4, (int) motionEvent.getX(findPointerIndex), 0, false);
                            this.wZgCypW = y - qLct9R1Ik;
                            this.YjE2wtb2 += qLct9R1Ik;
                        }
                    }
                    f2 = nxY6Wnl;
                    round = Math.round(f2 * getHeight());
                    if (round != 0) {
                    }
                    int i42 = i3 - round;
                    if (!this.rj2oTU) {
                    }
                    if (this.rj2oTU) {
                    }
                }
            } else if (actionMasked == 3) {
                if (this.rj2oTU && getChildCount() > 0) {
                    if (this.ETXmI.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.nccOKIk2y = -1;
                this.rj2oTU = false;
                VelocityTracker velocityTracker3 = this.rGxYDgGQl;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.rGxYDgGQl = null;
                }
                LjzdkTaiR(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.wZgCypW = (int) motionEvent.getY(actionIndex);
                this.nccOKIk2y = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                LyrUgTu(motionEvent);
                this.wZgCypW = (int) motionEvent.getY(motionEvent.findPointerIndex(this.nccOKIk2y));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.rj2oTU && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            OverScroller overScroller = this.ETXmI;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                LjzdkTaiR(1);
            }
            int y2 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.wZgCypW = y2;
            this.nccOKIk2y = pointerId;
            O6GpiiET(2, 0);
        }
        VelocityTracker velocityTracker4 = this.rGxYDgGQl;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final void pCMOplmOO(int i) {
        if (getChildCount() > 0) {
            this.ETXmI.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            O6GpiiET(2, 1);
            this.wDcZsq = getScrollY();
            postInvalidateOnAnimation();
            if (MMGBgqS.whjgU()) {
                wa7e14.f6rOkeW(this, Math.abs(this.ETXmI.getCurrVelocity()));
            }
        }
    }

    public final int qLct9R1Ik(int i, int i2, int i3, boolean z) {
        int i4;
        int i5;
        boolean z2;
        VelocityTracker velocityTracker;
        if (i3 == 1) {
            O6GpiiET(2, i3);
        }
        boolean f6rOkeW = this.lfEweIeJ.f6rOkeW(0, i, i3, this.wG8XtF, this.efpUr);
        int[] iArr = this.efpUr;
        int[] iArr2 = this.wG8XtF;
        if (f6rOkeW) {
            i4 = i - iArr2[1];
            i5 = iArr[1];
        } else {
            i4 = i;
            i5 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z3 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z;
        boolean z4 = wZgCypW(i4, 0, scrollY, scrollRange) && this.lfEweIeJ.ezDzCv6(i3) == null;
        int scrollY2 = getScrollY() - scrollY;
        iArr2[1] = 0;
        this.lfEweIeJ.whjgU(0, scrollY2, 0, i4 - scrollY2, this.efpUr, i3, iArr2);
        int i6 = i5 + iArr[1];
        int i7 = i4 - iArr2[1];
        int i8 = scrollY + i7;
        EdgeEffect edgeEffect = this.LyrUgTu;
        EdgeEffect edgeEffect2 = this.yzolvGg;
        if (i8 < 0) {
            if (z3) {
                merbN6e.nxY6Wnl(edgeEffect2, (-i7) / getHeight(), i2 / getWidth());
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i8 > scrollRange && z3) {
            merbN6e.nxY6Wnl(edgeEffect, i7 / getHeight(), 1.0f - (i2 / getWidth()));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (edgeEffect2.isFinished() && edgeEffect.isFinished()) {
            z2 = z4;
        } else {
            postInvalidateOnAnimation();
            z2 = false;
        }
        if (z2 && i3 == 0 && (velocityTracker = this.rGxYDgGQl) != null) {
            velocityTracker.clear();
        }
        if (i3 == 1) {
            LjzdkTaiR(i3);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i6;
    }

    public final void rGxYDgGQl(int i, int i2, boolean z) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.AAWjF6fH > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int max = Math.max(0, Math.min(i2 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.ETXmI.startScroll(getScrollX(), scrollY, 0, max, 250);
            if (z) {
                O6GpiiET(2, 1);
            } else {
                LjzdkTaiR(1);
            }
            this.wDcZsq = getScrollY();
            postInvalidateOnAnimation();
        } else {
            OverScroller overScroller = this.ETXmI;
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
                LjzdkTaiR(1);
            }
            scrollBy(i, i2);
        }
        this.AAWjF6fH = AnimationUtils.currentAnimationTimeMillis();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.K9OlLG) {
            this.qLct9R1Ik = view2;
        } else {
            Rect rect = this.QVd7WzeM;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int ezDzCv6 = ezDzCv6(rect);
            if (ezDzCv6 != 0) {
                scrollBy(0, ezDzCv6);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int ezDzCv6 = ezDzCv6(rect);
        boolean z2 = ezDzCv6 != 0;
        if (z2) {
            if (z) {
                scrollBy(0, ezDzCv6);
                return z2;
            }
            rGxYDgGQl(0, ezDzCv6, false);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        VelocityTracker velocityTracker;
        if (z && (velocityTracker = this.rGxYDgGQl) != null) {
            velocityTracker.recycle();
            this.rGxYDgGQl = null;
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.K9OlLG = true;
        super.requestLayout();
    }

    public final boolean rj2oTU(EdgeEffect edgeEffect, int i) {
        if (i > 0) {
            return true;
        }
        float wDcZsq = merbN6e.wDcZsq(edgeEffect) * getHeight();
        float abs = Math.abs(-i) * 0.35f;
        float f = this.ADIKda * 0.015f;
        double log = Math.log(abs / f);
        double d = IexGxNR;
        return ((float) (Math.exp((d / (d - 1.0d)) * log) * ((double) f))) < wDcZsq;
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i < 0) {
                i = 0;
            } else if (width + i > width2) {
                i = width2 - width;
            }
            if (height >= height2 || i2 < 0) {
                i2 = 0;
            } else if (height + i2 > height2) {
                i2 = height2 - height;
            }
            if (i == getScrollX() && i2 == getScrollY()) {
                return;
            }
            super.scrollTo(i, i2);
        }
    }

    public void setFillViewport(boolean z) {
        if (z != this.O6GpiiET) {
            this.O6GpiiET = z;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        iu0 iu0Var = this.lfEweIeJ;
        if (iu0Var.ADIKda) {
            NestedScrollView nestedScrollView = (NestedScrollView) iu0Var.ETXmI;
            Field field = YLklNBk9A.f6rOkeW;
            fW5TN4.HFMOOd6dn(nestedScrollView);
        }
        iu0Var.ADIKda = z;
    }

    public void setOnScrollChangeListener(y7UJWYK6 y7ujwyk6) {
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.v1apS = z;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return O6GpiiET(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        LjzdkTaiR(0);
    }

    @Override // defpackage.BSqCq
    public final void ul9uLJUM(int i, int i2, int i3, int i4, int i5, int[] iArr) {
        yzolvGg(iArr, i4, i5);
    }

    public final boolean v1apS(MotionEvent motionEvent) {
        boolean z;
        EdgeEffect edgeEffect = this.yzolvGg;
        if (merbN6e.wDcZsq(edgeEffect) != MPkTA3x.ezDzCv6) {
            merbN6e.nxY6Wnl(edgeEffect, MPkTA3x.ezDzCv6, motionEvent.getX() / getWidth());
            z = true;
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.LyrUgTu;
        if (merbN6e.wDcZsq(edgeEffect2) == MPkTA3x.ezDzCv6) {
            return z;
        }
        merbN6e.nxY6Wnl(edgeEffect2, MPkTA3x.ezDzCv6, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    public final boolean wZgCypW(int i, int i2, int i3, int i4) {
        int i5;
        boolean z;
        int i6;
        boolean z2;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i7 = i3 + i;
        if (i2 <= 0 && i2 >= 0) {
            i5 = i2;
            z = false;
        } else {
            i5 = 0;
            z = true;
        }
        if (i7 > i4) {
            i6 = i4;
        } else {
            if (i7 >= 0) {
                i6 = i7;
                z2 = false;
                if (z2 && this.lfEweIeJ.ezDzCv6(1) == null) {
                    this.ETXmI.springBack(i5, i6, 0, 0, 0, getScrollRange());
                }
                super.scrollTo(i5, i6);
                return !z || z2;
            }
            i6 = 0;
        }
        z2 = true;
        if (z2) {
            this.ETXmI.springBack(i5, i6, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i5, i6);
        if (z) {
        }
    }

    @Override // defpackage.BSqCq
    public final void whjgU(int i, int i2, int i3, int i4, int i5) {
        yzolvGg(null, i4, i5);
    }

    public final void yzolvGg(int[] iArr, int i, int i2) {
        int scrollY = getScrollY();
        scrollBy(0, i);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.lfEweIeJ.whjgU(0, scrollY2, 0, i - scrollY2, null, i2, iArr);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
        } else {
            xd5R7wH.UgSSdblux("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
        } else {
            xd5R7wH.UgSSdblux("ScrollView can host only one direct child");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
        } else {
            xd5R7wH.UgSSdblux("ScrollView can host only one direct child");
        }
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.eureka.keytools.R.attr.nestedScrollViewStyle);
    }

    public NestedScrollView(Context context) {
        this(context, null);
    }
}
