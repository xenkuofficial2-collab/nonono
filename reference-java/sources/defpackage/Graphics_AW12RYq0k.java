package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import java.util.BitSet;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Graphics_AW12RYq0k extends Drawable {
    public static final Paint LjzdkTaiR;
    public final RectF AAWjF6fH;
    public final RectF ADIKda;
    public final Region ETXmI;
    public final Path HFMOOd6dn;
    public final hYcqyvGd K9OlLG;
    public final Paint LyrUgTu;
    public final RectF O6GpiiET;
    public final Region QVd7WzeM;
    public final Matrix UgSSdblux;
    public final GLRender_qv0 VqSO4Lt;
    public final Graphics_lYw1D[] ezDzCv6;
    public Graphics_Mz0A957 f6rOkeW;
    public boolean l844Z;
    public final Path pCMOplmOO;
    public final Ads_WhJm0pmzs qLct9R1Ik;
    public PorterDuffColorFilter rGxYDgGQl;
    public PorterDuffColorFilter rj2oTU;
    public final BitSet ul9uLJUM;
    public final boolean v1apS;
    public final Paint wZgCypW;
    public final Graphics_lYw1D[] whjgU;
    public zMKNSE0bB yzolvGg;

    static {
        Paint paint = new Paint(1);
        LjzdkTaiR = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public Graphics_AW12RYq0k(Graphics_Mz0A957 mz0A957) {
        this.whjgU = new Graphics_lYw1D[4];
        this.ezDzCv6 = new Graphics_lYw1D[4];
        this.ul9uLJUM = new BitSet(8);
        this.UgSSdblux = new Matrix();
        this.HFMOOd6dn = new Path();
        this.pCMOplmOO = new Path();
        this.ADIKda = new RectF();
        this.AAWjF6fH = new RectF();
        this.QVd7WzeM = new Region();
        this.ETXmI = new Region();
        Paint paint = new Paint(1);
        this.LyrUgTu = paint;
        Paint paint2 = new Paint(1);
        this.wZgCypW = paint2;
        this.K9OlLG = new hYcqyvGd(0);
        this.qLct9R1Ik = Looper.getMainLooper().getThread() == Thread.currentThread() ? KP6AYn.f6rOkeW : new Ads_WhJm0pmzs();
        this.O6GpiiET = new RectF();
        this.v1apS = true;
        this.f6rOkeW = mz0A957;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        pCMOplmOO();
        HFMOOd6dn(getState());
        this.VqSO4Lt = new GLRender_qv0(this);
    }

    public final boolean HFMOOd6dn(int[] iArr) {
        boolean Ads_z;
        Paint paint;
        int color;
        int colorForState;
        if (this.f6rOkeW.ezDzCv6 == null || color == (colorForState = this.f6rOkeW.ezDzCv6.getColorForState(iArr, (color = (paint = this.LyrUgTu).getColor())))) {
            Ads_z = false;
        } else {
            paint.setColor(colorForState);
            Ads_z = true;
        }
        this.f6rOkeW.getClass();
        return Ads_z;
    }

    public final void UgSSdblux(Context context) {
        this.f6rOkeW.whjgU = new efFvxzvb(context);
        this.f6rOkeW.getClass();
        this.f6rOkeW.AAWjF6fH = (int) Math.ceil(0.0d);
        this.f6rOkeW.QVd7WzeM = (int) Math.ceil(0.0d);
        pCMOplmOO();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Paint paint;
        Paint paint2;
        int i2;
        float f;
        Path path;
        Canvas canvas2;
        Paint paint3;
        Paint paint4;
        PorterDuffColorFilter porterDuffColorFilter = this.rj2oTU;
        Paint paint5 = this.LyrUgTu;
        paint5.setColorFilter(porterDuffColorFilter);
        int alpha = paint5.getAlpha();
        int i3 = this.f6rOkeW.ADIKda;
        paint5.setAlpha(((i3 + (i3 >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.rGxYDgGQl;
        Paint paint6 = this.wZgCypW;
        paint6.setColorFilter(porterDuffColorFilter2);
        this.f6rOkeW.getClass();
        paint6.setStrokeWidth(TimelineKeyframeEngine.ezDzCv6);
        int alpha2 = paint6.getAlpha();
        int i4 = this.f6rOkeW.ADIKda;
        paint6.setAlpha(((i4 + (i4 >>> 7)) * alpha2) >>> 8);
        boolean Ads_z = this.l844Z;
        RectF rectF = this.AAWjF6fH;
        Path path2 = this.pCMOplmOO;
        Path path3 = this.HFMOOd6dn;
        if (Ads_z) {
            float f2 = -(l844Z() ? paint6.getStrokeWidth() / 2.0f : 0.0f);
            zMKNSE0bB zmknse0bb = this.f6rOkeW.f6rOkeW;
            EffectDef_mkhcLAB mkhclab = (EffectDef_mkhcLAB) zmknse0bb.f6rOkeW;
            EffectDef_mkhcLAB mkhclab2 = (EffectDef_mkhcLAB) zmknse0bb.whjgU;
            EffectDef_mkhcLAB mkhclab3 = (EffectDef_mkhcLAB) zmknse0bb.ezDzCv6;
            EffectDef_mkhcLAB mkhclab4 = (EffectDef_mkhcLAB) zmknse0bb.ul9uLJUM;
            f = 2.0f;
            aenmv2 aenmv2Var = (aenmv2) zmknse0bb.l844Z;
            aenmv2 aenmv2Var2 = (aenmv2) zmknse0bb.UgSSdblux;
            i2 = alpha2;
            aenmv2 aenmv2Var3 = (aenmv2) zmknse0bb.HFMOOd6dn;
            i = alpha;
            aenmv2 aenmv2Var4 = (aenmv2) zmknse0bb.pCMOplmOO;
            paint2 = paint6;
            Graphics_yhKfRoIU yhkfroiu = (Graphics_yhKfRoIU) zmknse0bb.ADIKda;
            paint = paint5;
            Graphics_yhKfRoIU yhkfroiu2 = (Graphics_yhKfRoIU) zmknse0bb.AAWjF6fH;
            Graphics_yhKfRoIU yhkfroiu3 = (Graphics_yhKfRoIU) zmknse0bb.QVd7WzeM;
            Graphics_yhKfRoIU yhkfroiu4 = (Graphics_yhKfRoIU) zmknse0bb.ETXmI;
            if (!(aenmv2Var instanceof s7BVW)) {
                aenmv2Var = new HX6AHioF(f2, aenmv2Var);
            }
            if (!(aenmv2Var2 instanceof s7BVW)) {
                aenmv2Var2 = new HX6AHioF(f2, aenmv2Var2);
            }
            if (!(aenmv2Var4 instanceof s7BVW)) {
                aenmv2Var4 = new HX6AHioF(f2, aenmv2Var4);
            }
            if (!(aenmv2Var3 instanceof s7BVW)) {
                aenmv2Var3 = new HX6AHioF(f2, aenmv2Var3);
            }
            zMKNSE0bB zmknse0bb2 = new zMKNSE0bB();
            zmknse0bb2.f6rOkeW = mkhclab;
            zmknse0bb2.whjgU = mkhclab2;
            zmknse0bb2.ezDzCv6 = mkhclab3;
            zmknse0bb2.ul9uLJUM = mkhclab4;
            zmknse0bb2.l844Z = aenmv2Var;
            zmknse0bb2.UgSSdblux = aenmv2Var2;
            zmknse0bb2.HFMOOd6dn = aenmv2Var3;
            zmknse0bb2.pCMOplmOO = aenmv2Var4;
            zmknse0bb2.ADIKda = yhkfroiu;
            zmknse0bb2.AAWjF6fH = yhkfroiu2;
            zmknse0bb2.QVd7WzeM = yhkfroiu3;
            zmknse0bb2.ETXmI = yhkfroiu4;
            this.yzolvGg = zmknse0bb2;
            float f3 = this.f6rOkeW.pCMOplmOO;
            rectF.set(ul9uLJUM());
            float strokeWidth = l844Z() ? paint2.getStrokeWidth() / 2.0f : TimelineKeyframeEngine.ezDzCv6;
            rectF.inset(strokeWidth, strokeWidth);
            path2 = path2;
            this.qLct9R1Ik.f6rOkeW(zmknse0bb2, f3, rectF, null, path2);
            path = path3;
            f6rOkeW(ul9uLJUM(), path);
            this.l844Z = false;
        } else {
            i = alpha;
            paint = paint5;
            paint2 = paint6;
            i2 = alpha2;
            f = 2.0f;
            path = path3;
        }
        Graphics_Mz0A957 mz0A957 = this.f6rOkeW;
        mz0A957.getClass();
        if (mz0A957.AAWjF6fH <= 0 || this.f6rOkeW.f6rOkeW.ul9uLJUM(ul9uLJUM()) || path.isConvex() || Build.VERSION.SDK_INT >= 29) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas2 = canvas;
            canvas2.translate((int) (Math.sin(Math.toRadians(0.0d)) * this.f6rOkeW.QVd7WzeM), (int) (Math.cos(Math.toRadians(0.0d)) * this.f6rOkeW.QVd7WzeM));
            if (this.v1apS) {
                RectF rectF2 = this.O6GpiiET;
                int width = (int) (rectF2.width() - getBounds().width());
                int height = (int) (rectF2.height() - getBounds().height());
                if (width < 0 || height < 0) {
                    Analytics_xd5R7wH.UgSSdblux("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    return;
                }
                Bitmap createBitmap = Bitmap.createBitmap(H6OWkXZ5h.l844Z(this.f6rOkeW.AAWjF6fH, 2, (int) rectF2.width(), width), H6OWkXZ5h.l844Z(this.f6rOkeW.AAWjF6fH, 2, (int) rectF2.height(), height), Bitmap.Config.ARGB_8888);
                Canvas canvas3 = new Canvas(createBitmap);
                float f4 = (getBounds().left - this.f6rOkeW.AAWjF6fH) - width;
                float f5 = (getBounds().top - this.f6rOkeW.AAWjF6fH) - height;
                canvas3.translate(-f4, -f5);
                ezDzCv6(canvas3);
                canvas2.drawBitmap(createBitmap, f4, f5, (Paint) null);
                createBitmap.recycle();
                canvas2.restore();
            } else {
                ezDzCv6(canvas);
                canvas2.restore();
            }
        }
        Graphics_Mz0A957 mz0A9572 = this.f6rOkeW;
        Paint.Style style = mz0A9572.ETXmI;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            zMKNSE0bB zmknse0bb3 = mz0A9572.f6rOkeW;
            RectF ul9uLJUM = ul9uLJUM();
            if (zmknse0bb3.ul9uLJUM(ul9uLJUM)) {
                float f6rOkeW = ((aenmv2) zmknse0bb3.UgSSdblux).f6rOkeW(ul9uLJUM) * this.f6rOkeW.pCMOplmOO;
                paint3 = paint;
                canvas2.drawRoundRect(ul9uLJUM, f6rOkeW, f6rOkeW, paint3);
            } else {
                paint3 = paint;
                canvas2.drawPath(path, paint3);
            }
        } else {
            paint3 = paint;
        }
        if (l844Z()) {
            zMKNSE0bB zmknse0bb4 = this.yzolvGg;
            rectF.set(ul9uLJUM());
            float strokeWidth2 = l844Z() ? paint2.getStrokeWidth() / f : TimelineKeyframeEngine.ezDzCv6;
            rectF.inset(strokeWidth2, strokeWidth2);
            if (zmknse0bb4.ul9uLJUM(rectF)) {
                float f6rOkeW2 = ((aenmv2) zmknse0bb4.UgSSdblux).f6rOkeW(rectF) * this.f6rOkeW.pCMOplmOO;
                paint4 = paint2;
                canvas2.drawRoundRect(rectF, f6rOkeW2, f6rOkeW2, paint4);
            } else {
                paint4 = paint2;
                canvas2.drawPath(path2, paint4);
            }
        } else {
            paint4 = paint2;
        }
        paint3.setAlpha(i);
        paint4.setAlpha(i2);
    }

    public final void ezDzCv6(Canvas canvas) {
        this.ul9uLJUM.cardinality();
        int i = this.f6rOkeW.QVd7WzeM;
        Path path = this.HFMOOd6dn;
        hYcqyvGd hycqyvgd = this.K9OlLG;
        if (i != 0) {
            canvas.drawPath(path, (Paint) hycqyvgd.ul9uLJUM);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            Graphics_lYw1D lyw1d = this.whjgU[i2];
            int i3 = this.f6rOkeW.AAWjF6fH;
            Matrix matrix = Graphics_lYw1D.whjgU;
            lyw1d.f6rOkeW(matrix, hycqyvgd, i3, canvas);
            this.ezDzCv6[i2].f6rOkeW(matrix, hycqyvgd, this.f6rOkeW.AAWjF6fH, canvas);
        }
        if (this.v1apS) {
            int sin = (int) (Math.sin(Math.toRadians(0.0d)) * this.f6rOkeW.QVd7WzeM);
            int cos = (int) (Math.cos(Math.toRadians(0.0d)) * this.f6rOkeW.QVd7WzeM);
            canvas.translate(-sin, -cos);
            canvas.drawPath(path, LjzdkTaiR);
            canvas.translate(sin, cos);
        }
    }

    public final void f6rOkeW(RectF rectF, Path path) {
        Graphics_Mz0A957 mz0A957 = this.f6rOkeW;
        this.qLct9R1Ik.f6rOkeW(mz0A957.f6rOkeW, mz0A957.pCMOplmOO, rectF, this.VqSO4Lt, path);
        if (this.f6rOkeW.HFMOOd6dn != 1.0f) {
            Matrix matrix = this.UgSSdblux;
            matrix.reset();
            float f = this.f6rOkeW.HFMOOd6dn;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.O6GpiiET, true);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f6rOkeW.ADIKda;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f6rOkeW;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.f6rOkeW.getClass();
        if (this.f6rOkeW.f6rOkeW.ul9uLJUM(ul9uLJUM())) {
            outline.setRoundRect(getBounds(), ((aenmv2) this.f6rOkeW.f6rOkeW.l844Z).f6rOkeW(ul9uLJUM()) * this.f6rOkeW.pCMOplmOO);
            return;
        }
        RectF ul9uLJUM = ul9uLJUM();
        Path path = this.HFMOOd6dn;
        f6rOkeW(ul9uLJUM, path);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            outline.setPath(path);
            return;
        }
        if (i >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f6rOkeW.UgSSdblux;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.QVd7WzeM;
        region.set(bounds);
        RectF ul9uLJUM = ul9uLJUM();
        Path path = this.HFMOOd6dn;
        f6rOkeW(ul9uLJUM, path);
        Region region2 = this.ETXmI;
        region2.setPath(path, region);
        region.UI_op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.l844Z = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f6rOkeW.ul9uLJUM;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f6rOkeW.getClass();
        this.f6rOkeW.getClass();
        ColorStateList colorStateList2 = this.f6rOkeW.ezDzCv6;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public final boolean l844Z() {
        Paint.Style style = this.f6rOkeW.ETXmI;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.wZgCypW.getStrokeWidth() > TimelineKeyframeEngine.ezDzCv6;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Graphics_Mz0A957 mz0A957 = this.f6rOkeW;
        Graphics_Mz0A957 mz0A9572 = new Graphics_Mz0A957();
        mz0A9572.ezDzCv6 = null;
        mz0A9572.ul9uLJUM = null;
        mz0A9572.l844Z = PorterDuff.Mode.SRC_IN;
        mz0A9572.UgSSdblux = null;
        mz0A9572.HFMOOd6dn = 1.0f;
        mz0A9572.pCMOplmOO = 1.0f;
        mz0A9572.ADIKda = 255;
        mz0A9572.AAWjF6fH = 0;
        mz0A9572.QVd7WzeM = 0;
        mz0A9572.ETXmI = Paint.Style.FILL_AND_STROKE;
        mz0A9572.f6rOkeW = mz0A957.f6rOkeW;
        mz0A9572.whjgU = mz0A957.whjgU;
        mz0A9572.ezDzCv6 = mz0A957.ezDzCv6;
        mz0A9572.l844Z = mz0A957.l844Z;
        mz0A9572.ul9uLJUM = mz0A957.ul9uLJUM;
        mz0A9572.ADIKda = mz0A957.ADIKda;
        mz0A9572.HFMOOd6dn = mz0A957.HFMOOd6dn;
        mz0A9572.QVd7WzeM = mz0A957.QVd7WzeM;
        mz0A9572.pCMOplmOO = mz0A957.pCMOplmOO;
        mz0A9572.AAWjF6fH = mz0A957.AAWjF6fH;
        mz0A9572.ETXmI = mz0A957.ETXmI;
        Rect rect = mz0A957.UgSSdblux;
        if (rect != null) {
            mz0A9572.UgSSdblux = new Rect(rect);
        }
        this.f6rOkeW = mz0A9572;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.l844Z = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean Ads_z = HFMOOd6dn(iArr) || pCMOplmOO();
        if (Ads_z) {
            invalidateSelf();
        }
        return Ads_z;
    }

    public final boolean pCMOplmOO() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.rj2oTU;
        PorterDuffColorFilter porterDuffColorFilter3 = this.rGxYDgGQl;
        Graphics_Mz0A957 mz0A957 = this.f6rOkeW;
        ColorStateList colorStateList = mz0A957.ul9uLJUM;
        PorterDuff.Mode mode = mz0A957.l844Z;
        if (colorStateList == null || mode == null) {
            int color = this.LyrUgTu.getColor();
            int whjgU = whjgU(color);
            porterDuffColorFilter = whjgU != color ? new PorterDuffColorFilter(whjgU, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(whjgU(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.rj2oTU = porterDuffColorFilter;
        this.f6rOkeW.getClass();
        this.rGxYDgGQl = null;
        this.f6rOkeW.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.rj2oTU) && Objects.equals(porterDuffColorFilter3, this.rGxYDgGQl)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Graphics_Mz0A957 mz0A957 = this.f6rOkeW;
        if (mz0A957.ADIKda != i) {
            mz0A957.ADIKda = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f6rOkeW.getClass();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f6rOkeW.ul9uLJUM = colorStateList;
        pCMOplmOO();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Graphics_Mz0A957 mz0A957 = this.f6rOkeW;
        if (mz0A957.l844Z != mode) {
            mz0A957.l844Z = mode;
            pCMOplmOO();
            super.invalidateSelf();
        }
    }

    public final RectF ul9uLJUM() {
        Rect bounds = getBounds();
        RectF rectF = this.ADIKda;
        rectF.set(bounds);
        return rectF;
    }

    public final int whjgU(int i) {
        this.f6rOkeW.getClass();
        Graphics_Mz0A957 mz0A957 = this.f6rOkeW;
        mz0A957.getClass();
        efFvxzvb effvxzvb = mz0A957.whjgU;
        if (effvxzvb == null || !effvxzvb.f6rOkeW || BV1igo.ul9uLJUM(i, 255) != effvxzvb.ezDzCv6) {
            return i;
        }
        return BV1igo.ul9uLJUM(BV1igo.whjgU(BV1igo.ul9uLJUM(effvxzvb.whjgU, Math.round(Color.alpha(r3) * TimelineKeyframeEngine.ezDzCv6)), BV1igo.ul9uLJUM(i, 255)), Color.alpha(i));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Graphics_AW12RYq0k(zMKNSE0bB zmknse0bb) {
        this(r0);
        Graphics_Mz0A957 mz0A957 = new Graphics_Mz0A957();
        mz0A957.ezDzCv6 = null;
        mz0A957.ul9uLJUM = null;
        mz0A957.l844Z = PorterDuff.Mode.SRC_IN;
        mz0A957.UgSSdblux = null;
        mz0A957.HFMOOd6dn = 1.0f;
        mz0A957.pCMOplmOO = 1.0f;
        mz0A957.ADIKda = 255;
        mz0A957.AAWjF6fH = 0;
        mz0A957.QVd7WzeM = 0;
        mz0A957.ETXmI = Paint.Style.FILL_AND_STROKE;
        mz0A957.f6rOkeW = zmknse0bb;
        mz0A957.whjgU = null;
    }
}
