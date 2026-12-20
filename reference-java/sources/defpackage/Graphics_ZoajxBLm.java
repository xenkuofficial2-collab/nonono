package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.animation.AnimationUtils;

/* loaded from: classes.dex */
public final class Graphics_ZoajxBLm extends View {
    public static final int[] LyrUgTu = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] wZgCypW = new int[0];
    public Boolean AAWjF6fH;
    public ZnRC1MQD7 ADIKda;
    public Graphics_lLZOWzJQI ETXmI;
    public Long QVd7WzeM;
    public GLRender_Bf9bOH yzolvGg;

    private final void setRippleState(boolean Ads_z) {
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.ETXmI;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.QVd7WzeM;
        long longValue = currentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (Ads_z || longValue >= 5) {
            int[] iArr = Ads_z ? LyrUgTu : wZgCypW;
            ZnRC1MQD7 znRC1MQD7 = this.ADIKda;
            if (znRC1MQD7 != null) {
                znRC1MQD7.setState(iArr);
            }
        } else {
            Graphics_lLZOWzJQI llzowzjqi = new Graphics_lLZOWzJQI(19, this);
            this.ETXmI = llzowzjqi;
            postDelayed(llzowzjqi, 50L);
        }
        this.QVd7WzeM = Long.valueOf(currentAnimationTimeMillis);
    }

    public static final void setRippleState$lambda$2(Graphics_ZoajxBLm zoajxBLm) {
        ZnRC1MQD7 znRC1MQD7 = zoajxBLm.ADIKda;
        if (znRC1MQD7 != null) {
            znRC1MQD7.setState(wZgCypW);
        }
        zoajxBLm.ETXmI = null;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            whjgU();
        }
    }

    public final void ezDzCv6() {
        setRippleState(false);
    }

    public final void f6rOkeW(Vn6PGL vn6PGL, boolean Ads_z, long j, int i, long j2, GLRender_Bf9bOH bf9bOH) {
        if (this.ADIKda == null || !Boolean.valueOf(Ads_z).equals(this.AAWjF6fH)) {
            ZnRC1MQD7 znRC1MQD7 = new ZnRC1MQD7(Ads_z);
            setBackground(znRC1MQD7);
            this.ADIKda = znRC1MQD7;
            this.AAWjF6fH = Boolean.valueOf(Ads_z);
        }
        ZnRC1MQD7 znRC1MQD72 = this.ADIKda;
        znRC1MQD72.getClass();
        this.yzolvGg = bf9bOH;
        ul9uLJUM(j, j2, i);
        if (Ads_z) {
            znRC1MQD72.setHotspot(Float.intBitsToFloat((int) (vn6PGL.f6rOkeW >> 32)), Float.intBitsToFloat((int) (vn6PGL.f6rOkeW & 4294967295L)));
        } else {
            znRC1MQD72.setHotspot(znRC1MQD72.getBounds().centerX(), znRC1MQD72.getBounds().centerY());
        }
        setRippleState(true);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        GLRender_Bf9bOH bf9bOH = this.yzolvGg;
        if (bf9bOH != null) {
            bf9bOH.f6rOkeW();
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean Ads_z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    public final void ul9uLJUM(long j, long j2, int i) {
        ZnRC1MQD7 znRC1MQD7 = this.ADIKda;
        if (znRC1MQD7 == null) {
            return;
        }
        Integer num = znRC1MQD7.QVd7WzeM;
        if (num == null || num.intValue() != i) {
            znRC1MQD7.QVd7WzeM = Integer.valueOf(i);
            znRC1MQD7.setRadius(i);
        }
        float f = Build.VERSION.SDK_INT < 28 ? 0.2f : 0.1f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        long ezDzCv6 = FLGa5.ezDzCv6(j2, f);
        FLGa5 fLGa5 = znRC1MQD7.AAWjF6fH;
        if (!(fLGa5 == null ? false : FLGa5.ul9uLJUM(fLGa5.f6rOkeW, ezDzCv6))) {
            znRC1MQD7.AAWjF6fH = new FLGa5(ezDzCv6);
            znRC1MQD7.setColor(ColorStateList.valueOf(Timeline_an1.nRQYckxJL(ezDzCv6)));
        }
        Rect rect = new Rect(0, 0, ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j >> 32))), ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j & 4294967295L))));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        znRC1MQD7.setBounds(rect);
    }

    public final void whjgU() {
        this.yzolvGg = null;
        Graphics_lLZOWzJQI llzowzjqi = this.ETXmI;
        if (llzowzjqi != null) {
            removeCallbacks(llzowzjqi);
            Graphics_lLZOWzJQI llzowzjqi2 = this.ETXmI;
            llzowzjqi2.getClass();
            llzowzjqi2.run();
        } else {
            ZnRC1MQD7 znRC1MQD7 = this.ADIKda;
            if (znRC1MQD7 != null) {
                znRC1MQD7.setState(wZgCypW);
            }
        }
        ZnRC1MQD7 znRC1MQD72 = this.ADIKda;
        if (znRC1MQD72 == null) {
            return;
        }
        znRC1MQD72.setVisible(false, false);
        unscheduleDrawable(znRC1MQD72);
    }
}
