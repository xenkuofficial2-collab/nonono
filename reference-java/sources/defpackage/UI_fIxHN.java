package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class UI_fIxHN extends PoseTrack_UqI6Edatb implements uIjubis, UI_IvJGt {
    public boolean O6GpiiET;
    public final Window VqSO4Lt;
    public final DataModel_V5wTnZ qLct9R1Ik;
    public boolean rGxYDgGQl;
    public boolean rj2oTU;
    public boolean v1apS;

    public UI_fIxHN(Context context, Window window) {
        super(context);
        this.VqSO4Lt = window;
        this.qLct9R1Ik = EffectDef_lpDEzQ097.Nz1TwXGk(AphiB3LF.f6rOkeW);
        Field field = UI_YLklNBk9A.f6rOkeW;
        Graphics_fW5TN4.UgSSdblux(this, this);
        UI_YLklNBk9A.ezDzCv6(this, new UI_GQcdfcXv(this, 1));
    }

    @Override // defpackage.PoseTrack_UqI6Edatb
    public final void HFMOOd6dn(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.HFMOOd6dn(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        Window window = this.VqSO4Lt;
        int i3 = (mode != Integer.MIN_VALUE || this.rj2oTU || this.rGxYDgGQl || window.getAttributes().height != -2) ? size2 : size2 + 1;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i4 = size - paddingRight;
        if (i4 < 0) {
            i4 = 0;
        }
        int i5 = i3 - paddingBottom;
        int i6 = i5 >= 0 ? i5 : 0;
        int mode2 = View.MeasureSpec.getMode(i);
        if (mode2 != 0) {
            i = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
        }
        if (mode != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE);
        }
        childAt.measure(i, i2);
        if (mode2 == Integer.MIN_VALUE) {
            size = Math.min(size, childAt.getMeasuredWidth() + paddingRight);
        } else if (mode2 != 1073741824) {
            size = childAt.getMeasuredWidth() + paddingRight;
        }
        setMeasuredDimension(size, mode != Integer.MIN_VALUE ? mode != 1073741824 ? childAt.getMeasuredHeight() + paddingBottom : size2 : Math.min(size2, childAt.getMeasuredHeight() + paddingBottom));
        if (this.rGxYDgGQl || childAt.getMeasuredHeight() + paddingBottom <= size2 || window.getAttributes().height != -2) {
            return;
        }
        window.addFlags(Integer.MIN_VALUE);
        if (this.rj2oTU) {
            return;
        }
        window.setLayout(-1, -1);
    }

    @Override // defpackage.PoseTrack_UqI6Edatb
    public final void UgSSdblux(boolean Ads_z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int paddingLeft = (((i5 - measuredWidth) - paddingRight) / 2) + getPaddingLeft();
        int paddingTop = (((i6 - measuredHeight) - paddingBottom) / 2) + getPaddingTop();
        childAt.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, measuredHeight + paddingTop);
    }

    @Override // defpackage.PoseTrack_UqI6Edatb
    public final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(1735448596);
        int i2 = 4;
        int i3 = (a9wpCYS.ADIKda(this) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 3) != 2)) {
            ((HZG6iE9) this.qLct9R1Ik.getValue()).invoke(a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new ek919ugx(this, i, i2);
        }
    }

    @Override // defpackage.PoseTrack_UqI6Edatb
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.v1apS;
    }

    @Override // defpackage.uIjubis
    public final Window getWindow() {
        return this.VqSO4Lt;
    }

    @Override // defpackage.UI_IvJGt
    public final UI_E9psu pCMOplmOO(View view, UI_E9psu e9psu) {
        if (!this.rGxYDgGQl) {
            View childAt = getChildAt(0);
            int max = Math.max(0, childAt.getLeft());
            int max2 = Math.max(0, childAt.getTop());
            int max3 = Math.max(0, getWidth() - childAt.getRight());
            int max4 = Math.max(0, getHeight() - childAt.getBottom());
            if (max != 0 || max2 != 0 || max3 != 0 || max4 != 0) {
                return e9psu.f6rOkeW.LyrUgTu(max, max2, max3, max4);
            }
        }
        return e9psu;
    }
}
