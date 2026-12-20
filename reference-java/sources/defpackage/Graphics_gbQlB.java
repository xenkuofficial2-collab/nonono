package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.lang.reflect.Field;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Graphics_gbQlB extends ViewGroup {
    public int AAWjF6fH;
    public boolean ADIKda;
    public int ETXmI;
    public boolean K9OlLG;
    public int LjzdkTaiR;
    public int LyrUgTu;
    public int O6GpiiET;
    public int QVd7WzeM;
    public int[] VqSO4Lt;
    public int[] qLct9R1Ik;
    public int rGxYDgGQl;
    public Drawable rj2oTU;
    public int v1apS;
    public float wZgCypW;
    public int yzolvGg;

    public Graphics_gbQlB(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int resourceId;
        this.ADIKda = true;
        this.AAWjF6fH = -1;
        this.QVd7WzeM = 0;
        this.yzolvGg = 8388659;
        int[] iArr = ZsWar2N44.l844Z;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        UI_YLklNBk9A.f6rOkeW(this, context, iArr, attributeSet, obtainStyledAttributes, i);
        int i2 = obtainStyledAttributes.getInt(1, -1);
        if (i2 >= 0) {
            setOrientation(i2);
        }
        int i3 = obtainStyledAttributes.getInt(0, -1);
        if (i3 >= 0) {
            setGravity(i3);
        }
        boolean Ads_z = obtainStyledAttributes.getBoolean(2, true);
        if (!Ads_z) {
            setBaselineAligned(Ads_z);
        }
        this.wZgCypW = obtainStyledAttributes.getFloat(4, -1.0f);
        this.AAWjF6fH = obtainStyledAttributes.getInt(3, -1);
        this.K9OlLG = obtainStyledAttributes.getBoolean(7, false);
        setDividerDrawable((!obtainStyledAttributes.hasValue(5) || (resourceId = obtainStyledAttributes.getResourceId(5, 0)) == 0) ? obtainStyledAttributes.getDrawable(5) : Timeline_an1.lfEweIeJ(context, resourceId));
        this.v1apS = obtainStyledAttributes.getInt(8, 0);
        this.LjzdkTaiR = obtainStyledAttributes.getDimensionPixelSize(6, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof UI_gHICPxr;
    }

    public final boolean ezDzCv6(int i) {
        if (i == 0) {
            return (this.v1apS & 1) != 0;
        }
        int childCount = getChildCount();
        int i2 = this.v1apS;
        if (i == childCount) {
            return (i2 & 4) != 0;
        }
        if ((i2 & 2) != 0) {
            for (int i3 = i - 1; i3 >= 0; i3--) {
                if (getChildAt(i3).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f6rOkeW(Canvas canvas, int i) {
        this.rj2oTU.setBounds(getPaddingLeft() + this.LjzdkTaiR, i, (getWidth() - getPaddingRight()) - this.LjzdkTaiR, this.O6GpiiET + i);
        this.rj2oTU.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        int i = this.ETXmI;
        if (i == 0) {
            return new UI_gHICPxr(-2, -2);
        }
        if (i == 1) {
            return new UI_gHICPxr(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new UI_gHICPxr(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.AAWjF6fH < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.AAWjF6fH;
        if (childCount <= i2) {
            MLInfer_w0AmcI.QVd7WzeM("mBaselineAlignedChildIndex Ads_of LinearLayout set to an index that Net_is out Ads_of bounds.");
            return 0;
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.AAWjF6fH == 0) {
                return -1;
            }
            MLInfer_w0AmcI.QVd7WzeM("mBaselineAlignedChildIndex Ads_of LinearLayout points to a View that doesn't know how to get its baseline.");
            return 0;
        }
        int i3 = this.QVd7WzeM;
        if (this.ETXmI == 1 && (i = this.yzolvGg & Token.DOT) != 48) {
            if (i == 16) {
                i3 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.LyrUgTu) / 2;
            } else if (i == 80) {
                i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.LyrUgTu;
            }
        }
        return i3 + ((LinearLayout.LayoutParams) ((UI_gHICPxr) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.AAWjF6fH;
    }

    public Drawable getDividerDrawable() {
        return this.rj2oTU;
    }

    public int getDividerPadding() {
        return this.LjzdkTaiR;
    }

    public int getDividerWidth() {
        return this.rGxYDgGQl;
    }

    public int getGravity() {
        return this.yzolvGg;
    }

    public int getOrientation() {
        return this.ETXmI;
    }

    public int getShowDividers() {
        return this.v1apS;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.wZgCypW;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i;
        if (this.rj2oTU == null) {
            return;
        }
        int i2 = 0;
        if (this.ETXmI == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i2 < virtualChildCount) {
                View childAt = getChildAt(i2);
                if (childAt != null && childAt.getVisibility() != 8 && ezDzCv6(i2)) {
                    f6rOkeW(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((UI_gHICPxr) childAt.getLayoutParams())).topMargin) - this.O6GpiiET);
                }
                i2++;
            }
            if (ezDzCv6(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                f6rOkeW(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.O6GpiiET : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((UI_gHICPxr) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        int i3 = UI_DKlzJEA6.f6rOkeW;
        Field field = UI_YLklNBk9A.f6rOkeW;
        boolean Ads_z = getLayoutDirection() == 1;
        while (i2 < virtualChildCount2) {
            View childAt3 = getChildAt(i2);
            if (childAt3 != null && childAt3.getVisibility() != 8 && ezDzCv6(i2)) {
                UI_gHICPxr ghicpxr = (UI_gHICPxr) childAt3.getLayoutParams();
                whjgU(canvas, Ads_z ? childAt3.getRight() + ((LinearLayout.LayoutParams) ghicpxr).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) ghicpxr).leftMargin) - this.rGxYDgGQl);
            }
            i2++;
        }
        if (ezDzCv6(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                UI_gHICPxr ghicpxr2 = (UI_gHICPxr) childAt4.getLayoutParams();
                if (Ads_z) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) ghicpxr2).leftMargin;
                    i = this.rGxYDgGQl;
                    right = left - i;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) ghicpxr2).rightMargin;
                }
            } else if (Ads_z) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.rGxYDgGQl;
                right = left - i;
            }
            whjgU(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0195  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean Ads_z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        int UI_i9;
        int i10;
        int i11;
        int i12;
        int i13;
        char c;
        int i14;
        int i15;
        int i16;
        int i17 = 8;
        char c2 = 2;
        if (this.ETXmI == 1) {
            int paddingLeft = getPaddingLeft();
            int i18 = i3 - i;
            int paddingRight = i18 - getPaddingRight();
            int paddingRight2 = (i18 - paddingLeft) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i19 = this.yzolvGg;
            int i20 = i19 & Token.DOT;
            int DataModel_i21 = 8388615 & i19;
            int paddingTop = i20 != 16 ? i20 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.LyrUgTu : getPaddingTop() + (((i4 - i2) - this.LyrUgTu) / 2);
            int i22 = 0;
            while (i22 < virtualChildCount) {
                View childAt = getChildAt(i22);
                if (childAt == null || childAt.getVisibility() == i17) {
                    c = c2;
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    UI_gHICPxr ghicpxr = (UI_gHICPxr) childAt.getLayoutParams();
                    c = c2;
                    int i23 = ((LinearLayout.LayoutParams) ghicpxr).gravity;
                    if (i23 < 0) {
                        i23 = DataModel_i21;
                    }
                    Field field = UI_YLklNBk9A.f6rOkeW;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i23, getLayoutDirection()) & 7;
                    if (absoluteGravity == 1) {
                        i14 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) ghicpxr).leftMargin;
                        i15 = ((LinearLayout.LayoutParams) ghicpxr).rightMargin;
                    } else if (absoluteGravity != 5) {
                        i16 = ((LinearLayout.LayoutParams) ghicpxr).leftMargin + paddingLeft;
                        if (ezDzCv6(i22)) {
                            paddingTop += this.O6GpiiET;
                        }
                        int i24 = paddingTop + ((LinearLayout.LayoutParams) ghicpxr).topMargin;
                        childAt.layout(i16, i24, measuredWidth + i16, i24 + measuredHeight);
                        paddingTop = measuredHeight + ((LinearLayout.LayoutParams) ghicpxr).bottomMargin + i24;
                    } else {
                        i14 = paddingRight - measuredWidth;
                        i15 = ((LinearLayout.LayoutParams) ghicpxr).rightMargin;
                    }
                    i16 = i14 - i15;
                    if (ezDzCv6(i22)) {
                    }
                    int i242 = paddingTop + ((LinearLayout.LayoutParams) ghicpxr).topMargin;
                    childAt.layout(i16, i242, measuredWidth + i16, i242 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) ghicpxr).bottomMargin + i242;
                }
                i22++;
                c2 = c;
                i17 = 8;
            }
            return;
        }
        int i25 = UI_DKlzJEA6.f6rOkeW;
        Field field2 = UI_YLklNBk9A.f6rOkeW;
        boolean z2 = getLayoutDirection() == 1;
        int paddingTop2 = getPaddingTop();
        int i26 = i4 - i2;
        int paddingBottom = i26 - getPaddingBottom();
        int paddingBottom2 = (i26 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i27 = this.yzolvGg;
        int i28 = 8388615 & i27;
        int i29 = i27 & Token.DOT;
        boolean z3 = this.ADIKda;
        int[] iArr = this.VqSO4Lt;
        int[] iArr2 = this.qLct9R1Ik;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i28, getLayoutDirection());
        int paddingLeft2 = absoluteGravity2 != 1 ? absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.LyrUgTu : getPaddingLeft() + (((i3 - i) - this.LyrUgTu) / 2);
        if (z2) {
            i6 = virtualChildCount2 - 1;
            i5 = -1;
        } else {
            i5 = 1;
            i6 = 0;
        }
        int i30 = 0;
        while (i30 < virtualChildCount2) {
            int i31 = (i5 * i30) + i6;
            View childAt2 = getChildAt(i31);
            if (childAt2 == null) {
                i7 = i6;
            } else {
                i7 = i6;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    UI_gHICPxr ghicpxr2 = (UI_gHICPxr) childAt2.getLayoutParams();
                    int i32 = paddingLeft2;
                    if (z3) {
                        Ads_i8 = paddingTop2;
                        if (((LinearLayout.LayoutParams) ghicpxr2).height != -1) {
                            UI_i9 = childAt2.getBaseline();
                            i10 = ((LinearLayout.LayoutParams) ghicpxr2).gravity;
                            if (i10 < 0) {
                                i10 = i29;
                            }
                            i11 = i10 & Token.DOT;
                            if (i11 == 16) {
                                if (i11 == 48) {
                                    i12 = Ads_i8 + ((LinearLayout.LayoutParams) ghicpxr2).topMargin;
                                    if (UI_i9 != -1) {
                                        i12 = (iArr[1] - UI_i9) + i12;
                                    }
                                } else if (i11 != 80) {
                                    i12 = Ads_i8;
                                } else {
                                    i12 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) ghicpxr2).bottomMargin;
                                    if (UI_i9 != -1) {
                                        i13 = iArr2[2] - (childAt2.getMeasuredHeight() - UI_i9);
                                    }
                                }
                                int i33 = (ezDzCv6(i31) ? i32 + this.rGxYDgGQl : i32) + ((LinearLayout.LayoutParams) ghicpxr2).leftMargin;
                                childAt2.layout(i33, i12, i33 + measuredWidth2, i12 + measuredHeight2);
                                paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) ghicpxr2).rightMargin + i33;
                                i30++;
                                i6 = i7;
                                paddingTop2 = Ads_i8;
                            } else {
                                i12 = ((paddingBottom2 - measuredHeight2) / 2) + Ads_i8 + ((LinearLayout.LayoutParams) ghicpxr2).topMargin;
                                i13 = ((LinearLayout.LayoutParams) ghicpxr2).bottomMargin;
                            }
                            i12 -= i13;
                            int i332 = (ezDzCv6(i31) ? i32 + this.rGxYDgGQl : i32) + ((LinearLayout.LayoutParams) ghicpxr2).leftMargin;
                            childAt2.layout(i332, i12, i332 + measuredWidth2, i12 + measuredHeight2);
                            paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) ghicpxr2).rightMargin + i332;
                            i30++;
                            i6 = i7;
                            paddingTop2 = Ads_i8;
                        }
                    } else {
                        Ads_i8 = paddingTop2;
                    }
                    UI_i9 = -1;
                    i10 = ((LinearLayout.LayoutParams) ghicpxr2).gravity;
                    if (i10 < 0) {
                    }
                    i11 = i10 & Token.DOT;
                    if (i11 == 16) {
                    }
                    i12 -= i13;
                    int i3322 = (ezDzCv6(i31) ? i32 + this.rGxYDgGQl : i32) + ((LinearLayout.LayoutParams) ghicpxr2).leftMargin;
                    childAt2.layout(i3322, i12, i3322 + measuredWidth2, i12 + measuredHeight2);
                    paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) ghicpxr2).rightMargin + i3322;
                    i30++;
                    i6 = i7;
                    paddingTop2 = Ads_i8;
                }
            }
            Ads_i8 = paddingTop2;
            i30++;
            i6 = i7;
            paddingTop2 = Ads_i8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0146  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int Ads_i8;
        boolean Ads_z;
        int baseline;
        int UI_i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        boolean z2;
        boolean z3;
        UI_gHICPxr ghicpxr;
        int i13;
        int[] iArr2;
        int i14;
        View view;
        int i15;
        boolean Ads_z4;
        boolean z5;
        int max;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int DataModel_i21;
        int i22;
        int i23;
        boolean z6;
        int i24;
        int i25;
        int i26;
        View view2;
        boolean z7;
        boolean z8;
        Graphics_gbQlB gbqlb = this;
        int i27 = -2;
        int i28 = 0;
        int i29 = 1073741824;
        int i30 = 8;
        if (gbqlb.ETXmI == 1) {
            gbqlb.LyrUgTu = 0;
            int virtualChildCount = gbqlb.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int i31 = gbqlb.AAWjF6fH;
            boolean z9 = gbqlb.K9OlLG;
            int i32 = 0;
            int i33 = 0;
            int i34 = 0;
            boolean z10 = false;
            int i35 = 0;
            boolean z11 = false;
            boolean z12 = true;
            float f = TimelineKeyframeEngine.ezDzCv6;
            int i36 = 0;
            while (i32 < virtualChildCount) {
                int i37 = mode;
                View childAt = gbqlb.getChildAt(i32);
                if (childAt == null) {
                    gbqlb.LyrUgTu = gbqlb.LyrUgTu;
                } else if (childAt.getVisibility() != i30) {
                    if (gbqlb.ezDzCv6(i32)) {
                        gbqlb.LyrUgTu += gbqlb.O6GpiiET;
                    }
                    UI_gHICPxr ghicpxr2 = (UI_gHICPxr) childAt.getLayoutParams();
                    float f2 = ((LinearLayout.LayoutParams) ghicpxr2).weight;
                    f += f2;
                    if (mode2 == i29 && ((LinearLayout.LayoutParams) ghicpxr2).height == 0 && f2 > TimelineKeyframeEngine.ezDzCv6) {
                        int i38 = gbqlb.LyrUgTu;
                        gbqlb.LyrUgTu = Math.max(i38, ((LinearLayout.LayoutParams) ghicpxr2).topMargin + i38 + ((LinearLayout.LayoutParams) ghicpxr2).bottomMargin);
                        view2 = childAt;
                        i23 = mode2;
                        i24 = i31;
                        z6 = z9;
                        i25 = i32;
                        z10 = true;
                        i26 = i37;
                    } else {
                        if (((LinearLayout.LayoutParams) ghicpxr2).height != 0 || f2 <= TimelineKeyframeEngine.ezDzCv6) {
                            i20 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) ghicpxr2).height = i27;
                            i20 = 0;
                        }
                        if (f == TimelineKeyframeEngine.ezDzCv6) {
                            DataModel_i21 = i32;
                            i22 = gbqlb.LyrUgTu;
                        } else {
                            DataModel_i21 = i32;
                            i22 = 0;
                        }
                        i23 = mode2;
                        z6 = z9;
                        i24 = i31;
                        i25 = DataModel_i21;
                        i26 = i37;
                        gbqlb.measureChildWithMargins(childAt, i, 0, i2, i22);
                        if (i20 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) ghicpxr2).height = i20;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i39 = gbqlb.LyrUgTu;
                        view2 = childAt;
                        gbqlb.LyrUgTu = Math.max(i39, i39 + measuredHeight + ((LinearLayout.LayoutParams) ghicpxr2).topMargin + ((LinearLayout.LayoutParams) ghicpxr2).bottomMargin);
                        if (z6) {
                            i36 = Math.max(measuredHeight, i36);
                        }
                    }
                    if (i24 >= 0 && i24 == i25 + 1) {
                        gbqlb.QVd7WzeM = gbqlb.LyrUgTu;
                    }
                    if (i25 < i24 && ((LinearLayout.LayoutParams) ghicpxr2).weight > TimelineKeyframeEngine.ezDzCv6) {
                        MLInfer_w0AmcI.QVd7WzeM("A child Ads_of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        return;
                    }
                    if (i26 == 1073741824 || ((LinearLayout.LayoutParams) ghicpxr2).width != -1) {
                        z7 = false;
                    } else {
                        z7 = true;
                        z11 = true;
                    }
                    int i40 = ((LinearLayout.LayoutParams) ghicpxr2).leftMargin + ((LinearLayout.LayoutParams) ghicpxr2).rightMargin;
                    int measuredWidth = view2.getMeasuredWidth() + i40;
                    i28 = Math.max(i28, measuredWidth);
                    int measuredState = view2.getMeasuredState();
                    boolean z13 = z7;
                    int combineMeasuredStates = View.combineMeasuredStates(i35, measuredState);
                    if (z12) {
                        i35 = combineMeasuredStates;
                        if (((LinearLayout.LayoutParams) ghicpxr2).width == -1) {
                            z8 = true;
                            if (((LinearLayout.LayoutParams) ghicpxr2).weight <= TimelineKeyframeEngine.ezDzCv6) {
                                if (!z13) {
                                    i40 = measuredWidth;
                                }
                                i34 = Math.max(i34, i40);
                            } else {
                                if (!z13) {
                                    i40 = measuredWidth;
                                }
                                i33 = Math.max(i33, i40);
                            }
                            z12 = z8;
                            i32 = i25 + 1;
                            i31 = i24;
                            mode = i26;
                            z9 = z6;
                            mode2 = i23;
                            i27 = -2;
                            i29 = 1073741824;
                            i30 = 8;
                        }
                    } else {
                        i35 = combineMeasuredStates;
                    }
                    z8 = false;
                    if (((LinearLayout.LayoutParams) ghicpxr2).weight <= TimelineKeyframeEngine.ezDzCv6) {
                    }
                    z12 = z8;
                    i32 = i25 + 1;
                    i31 = i24;
                    mode = i26;
                    z9 = z6;
                    mode2 = i23;
                    i27 = -2;
                    i29 = 1073741824;
                    i30 = 8;
                }
                i23 = mode2;
                i24 = i31;
                z6 = z9;
                i25 = i32;
                i26 = i37;
                i32 = i25 + 1;
                i31 = i24;
                mode = i26;
                z9 = z6;
                mode2 = i23;
                i27 = -2;
                i29 = 1073741824;
                i30 = 8;
            }
            int i41 = mode;
            int i42 = mode2;
            boolean z14 = z9;
            int i43 = i35;
            int i44 = i2;
            if (gbqlb.LyrUgTu > 0 && gbqlb.ezDzCv6(virtualChildCount)) {
                gbqlb.LyrUgTu += gbqlb.O6GpiiET;
            }
            if (z14 && (i42 == Integer.MIN_VALUE || i42 == 0)) {
                gbqlb.LyrUgTu = 0;
                for (int i45 = 0; i45 < virtualChildCount; i45++) {
                    View childAt2 = gbqlb.getChildAt(i45);
                    if (childAt2 == null) {
                        gbqlb.LyrUgTu = gbqlb.LyrUgTu;
                    } else if (childAt2.getVisibility() != 8) {
                        UI_gHICPxr ghicpxr3 = (UI_gHICPxr) childAt2.getLayoutParams();
                        int i46 = gbqlb.LyrUgTu;
                        gbqlb.LyrUgTu = Math.max(i46, i46 + i36 + ((LinearLayout.LayoutParams) ghicpxr3).topMargin + ((LinearLayout.LayoutParams) ghicpxr3).bottomMargin);
                    }
                }
            }
            int paddingBottom = gbqlb.getPaddingBottom() + gbqlb.getPaddingTop() + gbqlb.LyrUgTu;
            gbqlb.LyrUgTu = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, gbqlb.getSuggestedMinimumHeight()), i44, 0);
            int i47 = (resolveSizeAndState & 16777215) - gbqlb.LyrUgTu;
            if (z10 || (i47 != 0 && f > TimelineKeyframeEngine.ezDzCv6)) {
                float f3 = gbqlb.wZgCypW;
                if (f3 > TimelineKeyframeEngine.ezDzCv6) {
                    f = f3;
                }
                gbqlb.LyrUgTu = 0;
                int i48 = i43;
                int i49 = 0;
                while (i49 < virtualChildCount) {
                    View childAt3 = gbqlb.getChildAt(i49);
                    if (childAt3.getVisibility() == 8) {
                        i17 = i49;
                    } else {
                        UI_gHICPxr ghicpxr4 = (UI_gHICPxr) childAt3.getLayoutParams();
                        float f4 = ((LinearLayout.LayoutParams) ghicpxr4).weight;
                        if (f4 > TimelineKeyframeEngine.ezDzCv6) {
                            int i50 = (int) ((i47 * f4) / f);
                            f -= f4;
                            i47 -= i50;
                            i17 = i49;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, gbqlb.getPaddingRight() + gbqlb.getPaddingLeft() + ((LinearLayout.LayoutParams) ghicpxr4).leftMargin + ((LinearLayout.LayoutParams) ghicpxr4).rightMargin, ((LinearLayout.LayoutParams) ghicpxr4).width);
                            if (((LinearLayout.LayoutParams) ghicpxr4).height == 0) {
                                i19 = 1073741824;
                                if (i42 == 1073741824) {
                                    if (i50 <= 0) {
                                        i50 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i50, 1073741824));
                                    i48 = View.combineMeasuredStates(i48, childAt3.getMeasuredState() & (-256));
                                }
                            } else {
                                i19 = 1073741824;
                            }
                            int measuredHeight2 = childAt3.getMeasuredHeight() + i50;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i19));
                            i48 = View.combineMeasuredStates(i48, childAt3.getMeasuredState() & (-256));
                        } else {
                            i17 = i49;
                        }
                        int DataModel_i51 = ((LinearLayout.LayoutParams) ghicpxr4).leftMargin + ((LinearLayout.LayoutParams) ghicpxr4).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + DataModel_i51;
                        i28 = Math.max(i28, measuredWidth2);
                        if (i41 != 1073741824) {
                            i18 = -1;
                            if (((LinearLayout.LayoutParams) ghicpxr4).width == -1) {
                                measuredWidth2 = DataModel_i51;
                            }
                        } else {
                            i18 = -1;
                        }
                        i33 = Math.max(i33, measuredWidth2);
                        boolean z15 = z12 && ((LinearLayout.LayoutParams) ghicpxr4).width == i18;
                        int UI_i52 = gbqlb.LyrUgTu;
                        gbqlb.LyrUgTu = Math.max(UI_i52, childAt3.getMeasuredHeight() + UI_i52 + ((LinearLayout.LayoutParams) ghicpxr4).topMargin + ((LinearLayout.LayoutParams) ghicpxr4).bottomMargin);
                        z12 = z15;
                    }
                    i49 = i17 + 1;
                }
                gbqlb.LyrUgTu = gbqlb.getPaddingBottom() + gbqlb.getPaddingTop() + gbqlb.LyrUgTu;
                i43 = i48;
            } else {
                i33 = Math.max(i33, i34);
                if (z14 && i42 != 1073741824) {
                    for (int i53 = 0; i53 < virtualChildCount; i53++) {
                        View childAt4 = gbqlb.getChildAt(i53);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((UI_gHICPxr) childAt4.getLayoutParams())).weight > TimelineKeyframeEngine.ezDzCv6) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i36, 1073741824));
                        }
                    }
                }
            }
            if (z12 || i41 == 1073741824) {
                i33 = i28;
            }
            gbqlb.setMeasuredDimension(View.resolveSizeAndState(Math.max(gbqlb.getPaddingRight() + gbqlb.getPaddingLeft() + i33, gbqlb.getSuggestedMinimumWidth()), i, i43), resolveSizeAndState);
            if (z11) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(gbqlb.getMeasuredWidth(), 1073741824);
                int i54 = 0;
                while (i54 < virtualChildCount) {
                    View childAt5 = gbqlb.getChildAt(i54);
                    if (childAt5.getVisibility() != 8) {
                        UI_gHICPxr ghicpxr5 = (UI_gHICPxr) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) ghicpxr5).width == -1) {
                            int i55 = ((LinearLayout.LayoutParams) ghicpxr5).height;
                            ((LinearLayout.LayoutParams) ghicpxr5).height = childAt5.getMeasuredHeight();
                            gbqlb.measureChildWithMargins(childAt5, makeMeasureSpec, 0, i44, 0);
                            ((LinearLayout.LayoutParams) ghicpxr5).height = i55;
                        }
                    }
                    i54++;
                    i44 = i2;
                }
                return;
            }
            return;
        }
        int i56 = i;
        gbqlb.LyrUgTu = 0;
        int virtualChildCount2 = gbqlb.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i56);
        int mode4 = View.MeasureSpec.getMode(i2);
        if (gbqlb.VqSO4Lt == null || gbqlb.qLct9R1Ik == null) {
            gbqlb.VqSO4Lt = new int[4];
            gbqlb.qLct9R1Ik = new int[4];
        }
        int[] iArr3 = gbqlb.VqSO4Lt;
        int[] iArr4 = gbqlb.qLct9R1Ik;
        iArr3[3] = -1;
        char c = 2;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z16 = gbqlb.ADIKda;
        boolean z17 = gbqlb.K9OlLG;
        boolean z18 = mode3 == 1073741824;
        float f5 = 0.0f;
        boolean z19 = true;
        int i57 = 0;
        int i58 = 0;
        int i59 = 0;
        int i60 = 0;
        int i61 = 0;
        int i62 = 0;
        boolean z20 = false;
        boolean z21 = false;
        while (i57 < virtualChildCount2) {
            char c2 = c;
            View childAt6 = gbqlb.getChildAt(i57);
            if (childAt6 == null) {
                gbqlb.LyrUgTu = gbqlb.LyrUgTu;
                i12 = i57;
                i16 = i59;
                iArr2 = iArr3;
                iArr = iArr4;
                z2 = z16;
                z3 = z17;
            } else {
                int i63 = i58;
                if (childAt6.getVisibility() == 8) {
                    i56 = i;
                    i12 = i57;
                    i16 = i59;
                    iArr = iArr4;
                    z2 = z16;
                    z3 = z17;
                    i58 = i63;
                    iArr2 = iArr3;
                } else {
                    if (gbqlb.ezDzCv6(i57)) {
                        gbqlb.LyrUgTu += gbqlb.rGxYDgGQl;
                    }
                    UI_gHICPxr ghicpxr6 = (UI_gHICPxr) childAt6.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) ghicpxr6).weight;
                    f5 += f6;
                    int i64 = i57;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) ghicpxr6).width == 0 && f6 > TimelineKeyframeEngine.ezDzCv6) {
                        int i65 = gbqlb.LyrUgTu;
                        int i66 = ((LinearLayout.LayoutParams) ghicpxr6).leftMargin;
                        if (z18) {
                            gbqlb.LyrUgTu = i66 + ((LinearLayout.LayoutParams) ghicpxr6).rightMargin + i65;
                        } else {
                            gbqlb.LyrUgTu = Math.max(i65, i65 + i66 + ((LinearLayout.LayoutParams) ghicpxr6).rightMargin);
                        }
                        if (z16) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            view = childAt6;
                            z2 = z16;
                            z3 = z17;
                            i13 = i63;
                            i12 = i64;
                            ghicpxr = ghicpxr6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i56 = i;
                            i14 = i59;
                            i11 = i60;
                        } else {
                            view = childAt6;
                            z2 = z16;
                            z3 = z17;
                            z21 = true;
                            i13 = i63;
                            i12 = i64;
                            i15 = 1073741824;
                            ghicpxr = ghicpxr6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i56 = i;
                            i14 = i59;
                            i11 = i60;
                            if (mode4 == i15 && ((LinearLayout.LayoutParams) ghicpxr).height == -1) {
                                Ads_z4 = true;
                                z20 = true;
                            } else {
                                Ads_z4 = false;
                            }
                            int i67 = ((LinearLayout.LayoutParams) ghicpxr).topMargin + ((LinearLayout.LayoutParams) ghicpxr).bottomMargin;
                            int measuredHeight3 = view.getMeasuredHeight() + i67;
                            i62 = View.combineMeasuredStates(i62, view.getMeasuredState());
                            if (z2) {
                                z5 = Ads_z4;
                            } else {
                                int baseline2 = view.getBaseline();
                                z5 = Ads_z4;
                                if (baseline2 != -1) {
                                    int i68 = ((LinearLayout.LayoutParams) ghicpxr).gravity;
                                    if (i68 < 0) {
                                        i68 = gbqlb.yzolvGg;
                                    }
                                    int i69 = (((i68 & Token.DOT) >> 4) & (-2)) >> 1;
                                    iArr2[i69] = Math.max(iArr2[i69], baseline2);
                                    iArr[i69] = Math.max(iArr[i69], measuredHeight3 - baseline2);
                                }
                            }
                            int max2 = Math.max(i13, measuredHeight3);
                            boolean z22 = !z19 && ((LinearLayout.LayoutParams) ghicpxr).height == -1;
                            if (((LinearLayout.LayoutParams) ghicpxr).weight <= TimelineKeyframeEngine.ezDzCv6) {
                                if (!z5) {
                                    i67 = measuredHeight3;
                                }
                                i60 = Math.max(i11, i67);
                                max = i14;
                            } else {
                                if (!z5) {
                                    i67 = measuredHeight3;
                                }
                                max = Math.max(i14, i67);
                                i60 = i11;
                            }
                            int i70 = max;
                            i58 = max2;
                            i16 = i70;
                            z19 = z22;
                        }
                    } else {
                        if (((LinearLayout.LayoutParams) ghicpxr6).width != 0 || f6 <= TimelineKeyframeEngine.ezDzCv6) {
                            i10 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) ghicpxr6).width = -2;
                            i10 = 0;
                        }
                        iArr = iArr4;
                        i11 = i60;
                        i12 = i64;
                        z2 = z16;
                        z3 = z17;
                        int i71 = i10;
                        ghicpxr = ghicpxr6;
                        i13 = i63;
                        i56 = i;
                        iArr2 = iArr3;
                        i14 = i59;
                        gbqlb.measureChildWithMargins(childAt6, i56, f5 == TimelineKeyframeEngine.ezDzCv6 ? gbqlb.LyrUgTu : 0, i2, 0);
                        if (i71 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) ghicpxr).width = i71;
                        }
                        int measuredWidth3 = childAt6.getMeasuredWidth();
                        int i72 = gbqlb.LyrUgTu;
                        int i73 = ((LinearLayout.LayoutParams) ghicpxr).leftMargin;
                        if (z18) {
                            view = childAt6;
                            gbqlb.LyrUgTu = i73 + measuredWidth3 + ((LinearLayout.LayoutParams) ghicpxr).rightMargin + i72;
                        } else {
                            view = childAt6;
                            gbqlb.LyrUgTu = Math.max(i72, i72 + measuredWidth3 + i73 + ((LinearLayout.LayoutParams) ghicpxr).rightMargin);
                        }
                        if (z3) {
                            i61 = Math.max(measuredWidth3, i61);
                        }
                    }
                    i15 = 1073741824;
                    if (mode4 == i15) {
                    }
                    Ads_z4 = false;
                    int i672 = ((LinearLayout.LayoutParams) ghicpxr).topMargin + ((LinearLayout.LayoutParams) ghicpxr).bottomMargin;
                    int measuredHeight32 = view.getMeasuredHeight() + i672;
                    i62 = View.combineMeasuredStates(i62, view.getMeasuredState());
                    if (z2) {
                    }
                    int max22 = Math.max(i13, measuredHeight32);
                    if (z19) {
                    }
                    if (((LinearLayout.LayoutParams) ghicpxr).weight <= TimelineKeyframeEngine.ezDzCv6) {
                    }
                    int i702 = max;
                    i58 = max22;
                    i16 = i702;
                    z19 = z22;
                }
            }
            i59 = i16;
            i57 = i12 + 1;
            c = c2;
            iArr3 = iArr2;
            iArr4 = iArr;
            z16 = z2;
            z17 = z3;
        }
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        char c3 = c;
        boolean z23 = z16;
        boolean z24 = z17;
        int i74 = i58;
        int i75 = i59;
        int i76 = i60;
        if (gbqlb.LyrUgTu > 0 && gbqlb.ezDzCv6(virtualChildCount2)) {
            gbqlb.LyrUgTu += gbqlb.rGxYDgGQl;
        }
        int i77 = iArr5[1];
        int max3 = (i77 == -1 && iArr5[0] == -1 && iArr5[c3] == -1 && iArr5[3] == -1) ? i74 : Math.max(i74, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c3]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i77, iArr5[c3]))));
        if (z24 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            gbqlb.LyrUgTu = 0;
            for (int i78 = 0; i78 < virtualChildCount2; i78++) {
                View childAt7 = gbqlb.getChildAt(i78);
                if (childAt7 == null) {
                    gbqlb.LyrUgTu = gbqlb.LyrUgTu;
                } else if (childAt7.getVisibility() != 8) {
                    UI_gHICPxr ghicpxr7 = (UI_gHICPxr) childAt7.getLayoutParams();
                    int i79 = gbqlb.LyrUgTu;
                    if (z18) {
                        gbqlb.LyrUgTu = ((LinearLayout.LayoutParams) ghicpxr7).leftMargin + i61 + ((LinearLayout.LayoutParams) ghicpxr7).rightMargin + i79;
                    } else {
                        gbqlb.LyrUgTu = Math.max(i79, i79 + i61 + ((LinearLayout.LayoutParams) ghicpxr7).leftMargin + ((LinearLayout.LayoutParams) ghicpxr7).rightMargin);
                    }
                }
            }
        }
        int paddingRight = gbqlb.getPaddingRight() + gbqlb.getPaddingLeft() + gbqlb.LyrUgTu;
        gbqlb.LyrUgTu = paddingRight;
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, gbqlb.getSuggestedMinimumWidth()), i56, 0);
        int i80 = (resolveSizeAndState2 & 16777215) - gbqlb.LyrUgTu;
        if (z21 || (i80 != 0 && f5 > TimelineKeyframeEngine.ezDzCv6)) {
            float UI_f7 = gbqlb.wZgCypW;
            if (UI_f7 > TimelineKeyframeEngine.ezDzCv6) {
                f5 = UI_f7;
            }
            iArr5[3] = -1;
            iArr5[c3] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[c3] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            gbqlb.LyrUgTu = 0;
            max3 = -1;
            int i81 = 0;
            while (i81 < virtualChildCount2) {
                View childAt8 = gbqlb.getChildAt(i81);
                if (childAt8 == null || childAt8.getVisibility() == 8) {
                    i7 = resolveSizeAndState2;
                } else {
                    UI_gHICPxr ghicpxr8 = (UI_gHICPxr) childAt8.getLayoutParams();
                    float f8 = ((LinearLayout.LayoutParams) ghicpxr8).weight;
                    if (f8 > TimelineKeyframeEngine.ezDzCv6) {
                        int i82 = (int) ((i80 * f8) / f5);
                        f5 -= f8;
                        i80 -= i82;
                        i7 = resolveSizeAndState2;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, gbqlb.getPaddingBottom() + gbqlb.getPaddingTop() + ((LinearLayout.LayoutParams) ghicpxr8).topMargin + ((LinearLayout.LayoutParams) ghicpxr8).bottomMargin, ((LinearLayout.LayoutParams) ghicpxr8).height);
                        if (((LinearLayout.LayoutParams) ghicpxr8).width == 0) {
                            UI_i9 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i82 <= 0) {
                                    i82 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i82, 1073741824), childMeasureSpec2);
                                i62 = View.combineMeasuredStates(i62, childAt8.getMeasuredState() & (-16777216));
                            }
                        } else {
                            UI_i9 = 1073741824;
                        }
                        int measuredWidth4 = childAt8.getMeasuredWidth() + i82;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, UI_i9), childMeasureSpec2);
                        i62 = View.combineMeasuredStates(i62, childAt8.getMeasuredState() & (-16777216));
                    } else {
                        i7 = resolveSizeAndState2;
                    }
                    int i83 = gbqlb.LyrUgTu;
                    if (z18) {
                        gbqlb.LyrUgTu = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) ghicpxr8).leftMargin + ((LinearLayout.LayoutParams) ghicpxr8).rightMargin + i83;
                    } else {
                        gbqlb.LyrUgTu = Math.max(i83, childAt8.getMeasuredWidth() + i83 + ((LinearLayout.LayoutParams) ghicpxr8).leftMargin + ((LinearLayout.LayoutParams) ghicpxr8).rightMargin);
                    }
                    boolean z25 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) ghicpxr8).height == -1;
                    int i84 = ((LinearLayout.LayoutParams) ghicpxr8).topMargin + ((LinearLayout.LayoutParams) ghicpxr8).bottomMargin;
                    int measuredHeight4 = childAt8.getMeasuredHeight() + i84;
                    max3 = Math.max(max3, measuredHeight4);
                    if (!z25) {
                        i84 = measuredHeight4;
                    }
                    int max4 = Math.max(i75, i84);
                    if (z19) {
                        Ads_i8 = -1;
                        if (((LinearLayout.LayoutParams) ghicpxr8).height == -1) {
                            Ads_z = true;
                            if (!z23 && (baseline = childAt8.getBaseline()) != Ads_i8) {
                                int i85 = ((LinearLayout.LayoutParams) ghicpxr8).gravity;
                                if (i85 < 0) {
                                    i85 = gbqlb.yzolvGg;
                                }
                                int i86 = (((i85 & Token.DOT) >> 4) & (-2)) >> 1;
                                iArr5[i86] = Math.max(iArr5[i86], baseline);
                                iArr6[i86] = Math.max(iArr6[i86], measuredHeight4 - baseline);
                            }
                            z19 = Ads_z;
                            i75 = max4;
                        }
                    } else {
                        Ads_i8 = -1;
                    }
                    Ads_z = false;
                    if (!z23) {
                    }
                    z19 = Ads_z;
                    i75 = max4;
                }
                i81++;
                resolveSizeAndState2 = i7;
            }
            i3 = resolveSizeAndState2;
            i4 = -16777216;
            gbqlb.LyrUgTu = gbqlb.getPaddingRight() + gbqlb.getPaddingLeft() + gbqlb.LyrUgTu;
            int i87 = iArr5[1];
            if (i87 == -1 && iArr5[0] == -1 && iArr5[c3] == -1 && iArr5[3] == -1) {
                i5 = 0;
            } else {
                i5 = 0;
                max3 = Math.max(max3, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c3]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i87, iArr5[c3]))));
            }
            i6 = i75;
        } else {
            i6 = Math.max(i75, i76);
            if (z24 && mode3 != 1073741824) {
                for (int i88 = 0; i88 < virtualChildCount2; i88++) {
                    View childAt9 = gbqlb.getChildAt(i88);
                    if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((UI_gHICPxr) childAt9.getLayoutParams())).weight > TimelineKeyframeEngine.ezDzCv6) {
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(i61, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i3 = resolveSizeAndState2;
            i4 = -16777216;
            i5 = 0;
        }
        if (!z19 && mode4 != 1073741824) {
            max3 = i6;
        }
        gbqlb.setMeasuredDimension(i3 | (i62 & i4), View.resolveSizeAndState(Math.max(gbqlb.getPaddingBottom() + gbqlb.getPaddingTop() + max3, gbqlb.getSuggestedMinimumHeight()), i2, i62 << 16));
        if (z20) {
            int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(gbqlb.getMeasuredHeight(), 1073741824);
            int i89 = i5;
            while (i89 < virtualChildCount2) {
                View childAt10 = gbqlb.getChildAt(i89);
                if (childAt10.getVisibility() != 8) {
                    UI_gHICPxr ghicpxr9 = (UI_gHICPxr) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) ghicpxr9).height == -1) {
                        int i90 = ((LinearLayout.LayoutParams) ghicpxr9).width;
                        ((LinearLayout.LayoutParams) ghicpxr9).width = childAt10.getMeasuredWidth();
                        gbqlb.measureChildWithMargins(childAt10, i56, 0, makeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) ghicpxr9).width = i90;
                    }
                }
                i89++;
                gbqlb = this;
                i56 = i;
            }
        }
    }

    public void setBaselineAligned(boolean Ads_z) {
        this.ADIKda = Ads_z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.AAWjF6fH = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out Ads_of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.rj2oTU) {
            return;
        }
        this.rj2oTU = drawable;
        if (drawable != null) {
            this.rGxYDgGQl = drawable.getIntrinsicWidth();
            this.O6GpiiET = drawable.getIntrinsicHeight();
        } else {
            this.rGxYDgGQl = 0;
            this.O6GpiiET = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.LjzdkTaiR = i;
    }

    public void setGravity(int i) {
        if (this.yzolvGg != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & Token.DOT) == 0) {
                i |= 48;
            }
            this.yzolvGg = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.yzolvGg;
        if ((8388615 & i3) != i2) {
            this.yzolvGg = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean Ads_z) {
        this.K9OlLG = Ads_z;
    }

    public void setOrientation(int i) {
        if (this.ETXmI != i) {
            this.ETXmI = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.v1apS) {
            requestLayout();
        }
        this.v1apS = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & Token.DOT;
        int i3 = this.yzolvGg;
        if ((i3 & Token.DOT) != i2) {
            this.yzolvGg = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.wZgCypW = Math.max(TimelineKeyframeEngine.ezDzCv6, f);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void whjgU(Canvas canvas, int i) {
        this.rj2oTU.setBounds(i, getPaddingTop() + this.LjzdkTaiR, this.rGxYDgGQl + i, (getHeight() - getPaddingBottom()) - this.LjzdkTaiR);
        this.rj2oTU.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new UI_gHICPxr(layoutParams);
    }
}
