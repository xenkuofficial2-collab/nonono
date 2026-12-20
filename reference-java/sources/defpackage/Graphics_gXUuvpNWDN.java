package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Token;

/* loaded from: classes3.dex */
public final class Graphics_gXUuvpNWDN extends View {
    public int CGCJaHsiIM;
    public final Paint DPcYq08IPM;
    public final Path G6qHT2S;
    public final Path GEi5BTC;
    public final String GKq38MfC;
    public int GNJJJSAf;
    public final float IIZXRTC;
    public final Paint KFWzVXZUa;
    public final Paint OoSFfuaRsz;
    public final float PQeTSVc;
    public boolean Pklcmu2;
    public final RectF RgszFzzQd;
    public final float TmbWSdE;
    public float UHRdfFZU;
    public final Paint UycxZ1sk;
    public int VjuiSz15;
    public UI_s8TrKMW Zzys6L4;
    public float b41aE3Xw6x;
    public final float be1UVu8;
    public final float c3kDDFvK3;
    public int f7PKgqLlb0;
    public int gF9zmS4;
    public final float hwGIq43;
    public final float iAaOLnv;
    public int oNyrbkj3mb;
    public final Paint oS1pctgTVU;
    public float rGbTXx59A;
    public final float rebHBOT7M;
    public final float sJLpDVHI;
    public final float w0KhwPmH4;
    public final Paint wMfnL4Ss;

    public Graphics_gXUuvpNWDN(Activity activity) {
        super(activity);
        this.VjuiSz15 = 720;
        this.GNJJJSAf = 5;
        this.CGCJaHsiIM = 15;
        this.gF9zmS4 = 90;
        this.UHRdfFZU = 180.0f;
        this.GKq38MfC = "°";
        Paint paint = new Paint(1);
        this.DPcYq08IPM = paint;
        Paint paint2 = new Paint(1);
        this.KFWzVXZUa = paint2;
        Paint paint3 = new Paint(1);
        this.OoSFfuaRsz = paint3;
        Paint paint4 = new Paint(1);
        this.oS1pctgTVU = paint4;
        Paint paint5 = new Paint(1);
        this.wMfnL4Ss = paint5;
        Paint paint6 = new Paint(1);
        this.UycxZ1sk = paint6;
        this.RgszFzzQd = new RectF();
        this.GEi5BTC = new Path();
        this.G6qHT2S = new Path();
        this.f7PKgqLlb0 = -1;
        this.oNyrbkj3mb = Integer.MIN_VALUE;
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        this.c3kDDFvK3 = TypedValue.applyDimension(1, 10.0f, displayMetrics);
        float max = Math.max(1.0f, TypedValue.applyDimension(1, 1.0f, displayMetrics));
        this.sJLpDVHI = max;
        this.IIZXRTC = TypedValue.applyDimension(1, 1.45f, displayMetrics);
        this.be1UVu8 = TypedValue.applyDimension(1, 8.5f, displayMetrics);
        this.PQeTSVc = TypedValue.applyDimension(1, 6.0f, displayMetrics);
        this.hwGIq43 = TypedValue.applyDimension(1, 3.2f, displayMetrics);
        float max2 = Math.max(1.0f, TypedValue.applyDimension(1, 1.15f, displayMetrics));
        this.w0KhwPmH4 = max2;
        float max3 = Math.max(2.0f, TypedValue.applyDimension(1, 2.0f, displayMetrics));
        this.TmbWSdE = max3;
        this.rebHBOT7M = TypedValue.applyDimension(1, 1.5f, displayMetrics);
        this.iAaOLnv = ViewConfiguration.get(activity).getScaledTouchSlop();
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(-16250872);
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        paint2.setColor(-14013910);
        paint2.setStrokeWidth(max);
        paint3.setStyle(style2);
        paint3.setStrokeWidth(max2);
        paint4.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        paint4.setTextSize(TypedValue.applyDimension(2, 10.5f, displayMetrics));
        paint4.setTextAlign(Paint.Align.CENTER);
        paint5.setStyle(Paint.Style.FILL_AND_STROKE);
        paint5.setStrokeWidth(max3);
        paint6.setStyle(style);
        paint6.setColor(-653785080);
        setClickable(true);
        setFocusable(true);
    }

    public final void GNJJJSAf(int i) {
        float VjuiSz15 = VjuiSz15(i);
        this.UHRdfFZU = VjuiSz15;
        this.f7PKgqLlb0 = SpeIa36AK.DPcYq08IPM(VjuiSz15);
        invalidate();
    }

    public final float VjuiSz15(float f) {
        float f2 = 0;
        if (f < f2) {
            return f2;
        }
        float f3 = this.VjuiSz15;
        return f > f3 ? f3 : f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        Canvas canvas2;
        float f2;
        float f3;
        int i2;
        float f4;
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= TimelineKeyframeEngine.ezDzCv6 || height <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        int save = canvas.save();
        canvas.clipPath(this.GEi5BTC);
        canvas.drawRect(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, width, height, this.DPcYq08IPM);
        float f5 = width * 0.5f;
        float f6 = height - this.rebHBOT7M;
        int ceil = ((int) Math.ceil(f5 / this.IIZXRTC)) + this.gF9zmS4;
        int DPcYq08IPM = SpeIa36AK.DPcYq08IPM(this.UHRdfFZU);
        int i3 = this.GNJJJSAf;
        int i4 = (((DPcYq08IPM - ceil) / i3) * i3) - i3;
        int i5 = DPcYq08IPM + ceil + i3;
        if (i4 < 0) {
            i4 = 0;
        }
        int i6 = this.VjuiSz15;
        int i7 = i5 > i6 ? i6 : i5;
        float descent = ((f6 - this.be1UVu8) - (this.w0KhwPmH4 * 2.5f)) - this.oS1pctgTVU.descent();
        int Ads_i8 = i4;
        while (true) {
            int UI_i9 = -5000269;
            if (Ads_i8 > i7) {
                break;
            }
            float UI_f7 = ((Ads_i8 - this.UHRdfFZU) * this.IIZXRTC) + f5;
            if (-4.0f <= UI_f7 && UI_f7 <= 4.0f + width) {
                boolean Ads_z = Ads_i8 % this.gF9zmS4 == 0;
                boolean z2 = !Ads_z && Ads_i8 % this.CGCJaHsiIM == 0;
                int i10 = Ads_z ? 210 : z2 ? 175 : Token.GET;
                if (Ads_i8 == 0) {
                    i10 = 240;
                    f4 = this.be1UVu8;
                    UI_i9 = -1;
                } else if (Ads_z) {
                    f4 = this.be1UVu8;
                } else {
                    if (z2) {
                        f3 = this.PQeTSVc;
                        i2 = -10461088;
                    } else {
                        f3 = this.hwGIq43;
                        i2 = -11908534;
                    }
                    int i11 = i2;
                    f4 = f3;
                    UI_i9 = i11;
                }
                this.OoSFfuaRsz.setColor(UI_i9);
                this.OoSFfuaRsz.setAlpha(i10);
                canvas.drawLine(UI_f7, f6, UI_f7, f6 - f4, this.OoSFfuaRsz);
                if (Ads_z) {
                    this.oS1pctgTVU.setColor(Ads_i8 == 0 ? -1 : -7303024);
                    canvas.drawText(Ads_i8 + this.GKq38MfC, UI_f7, descent, this.oS1pctgTVU);
                }
            }
            Ads_i8 += this.GNJJJSAf;
        }
        float f8 = ((0 - this.UHRdfFZU) * this.IIZXRTC) + f5;
        if (f8 > TimelineKeyframeEngine.ezDzCv6) {
            f = height;
            i = -5000269;
            canvas.drawRect(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Math.min(width, f8), f, this.UycxZ1sk);
            this.OoSFfuaRsz.setColor(-5000269);
            this.OoSFfuaRsz.setAlpha(Context.VERSION_ES6);
            canvas.drawLine(f8, TimelineKeyframeEngine.ezDzCv6, f8, f, this.OoSFfuaRsz);
        } else {
            f = height;
            i = -5000269;
        }
        float Ads_f9 = ((this.VjuiSz15 - this.UHRdfFZU) * this.IIZXRTC) + f5;
        if (Ads_f9 < width) {
            canvas.drawRect(Math.max(TimelineKeyframeEngine.ezDzCv6, Ads_f9), TimelineKeyframeEngine.ezDzCv6, width, f, this.UycxZ1sk);
            this.OoSFfuaRsz.setColor(i);
            this.OoSFfuaRsz.setAlpha(Context.VERSION_ES6);
            canvas.drawLine(Ads_f9, TimelineKeyframeEngine.ezDzCv6, Ads_f9, f, this.OoSFfuaRsz);
        }
        float f10 = this.TmbWSdE * 2.2f;
        this.G6qHT2S.reset();
        this.G6qHT2S.moveTo(f5 - f10, TimelineKeyframeEngine.ezDzCv6);
        this.G6qHT2S.lineTo(f10 + f5, TimelineKeyframeEngine.ezDzCv6);
        this.G6qHT2S.lineTo(f5, 1.15f * f10);
        this.G6qHT2S.close();
        if (ThemeColorManager.wMfnL4Ss()) {
            float max = Math.max(2.0f, this.sJLpDVHI * 2.0f);
            this.wMfnL4Ss.setColor(-1);
            this.wMfnL4Ss.setAlpha(255);
            this.wMfnL4Ss.setStyle(Paint.Style.STROKE);
            this.wMfnL4Ss.setStrokeWidth(this.TmbWSdE + max);
            canvas2 = canvas;
            f2 = f5;
            canvas2.drawLine(f2, TimelineKeyframeEngine.ezDzCv6, f5, f, this.wMfnL4Ss);
            this.wMfnL4Ss.setStrokeWidth(max);
            canvas2.drawPath(this.G6qHT2S, this.wMfnL4Ss);
            this.wMfnL4Ss.setStyle(Paint.Style.FILL_AND_STROKE);
            this.wMfnL4Ss.setStrokeWidth(this.TmbWSdE);
        } else {
            canvas2 = canvas;
            f2 = f5;
        }
        this.wMfnL4Ss.setColor(KeyflawUiKit.VjuiSz15);
        this.wMfnL4Ss.setAlpha(215);
        canvas2.drawLine(f2, TimelineKeyframeEngine.ezDzCv6, f2, f, this.wMfnL4Ss);
        this.wMfnL4Ss.setAlpha(255);
        canvas2.drawPath(this.G6qHT2S, this.wMfnL4Ss);
        canvas2.restoreToCount(save);
        RectF rectF = this.RgszFzzQd;
        float f11 = this.c3kDDFvK3;
        canvas2.drawRoundRect(rectF, f11, f11, this.KFWzVXZUa);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = this.sJLpDVHI * 0.5f;
        RectF rectF = this.RgszFzzQd;
        rectF.set(f, f, Math.max(f, i - f), Math.max(f, i2 - f));
        Path path = this.GEi5BTC;
        path.reset();
        float f2 = this.c3kDDFvK3;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            float f = this.IIZXRTC;
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    float x = motionEvent.getX() - this.b41aE3Xw6x;
                    if (!this.Pklcmu2 && Math.abs(x) >= this.iAaOLnv * 0.35f) {
                        this.Pklcmu2 = true;
                    }
                    if (this.Pklcmu2) {
                        float VjuiSz15 = VjuiSz15(this.rGbTXx59A - (x / f));
                        this.UHRdfFZU = VjuiSz15;
                        int DPcYq08IPM = SpeIa36AK.DPcYq08IPM(VjuiSz15);
                        if (DPcYq08IPM != this.f7PKgqLlb0) {
                            this.f7PKgqLlb0 = DPcYq08IPM;
                            UI_s8TrKMW s8trkmw = this.Zzys6L4;
                            if (s8trkmw != null) {
                                s8trkmw.VjuiSz15(DPcYq08IPM);
                            }
                            int i = DPcYq08IPM / this.CGCJaHsiIM;
                            if (i != this.oNyrbkj3mb) {
                                this.oNyrbkj3mb = i;
                                performHapticFeedback(4);
                            }
                        }
                        invalidate();
                        return true;
                    }
                } else if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
            }
            if (!this.Pklcmu2 && actionMasked == 1) {
                float x2 = motionEvent.getX() - (getWidth() * 0.5f);
                if (Math.abs(x2) > 3.0f * f) {
                    int DPcYq08IPM2 = SpeIa36AK.DPcYq08IPM(VjuiSz15((x2 / f) + this.UHRdfFZU));
                    this.UHRdfFZU = DPcYq08IPM2;
                    this.f7PKgqLlb0 = DPcYq08IPM2;
                    UI_s8TrKMW s8trkmw2 = this.Zzys6L4;
                    if (s8trkmw2 != null) {
                        s8trkmw2.VjuiSz15(DPcYq08IPM2);
                    }
                    performHapticFeedback(4);
                    invalidate();
                }
            }
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            this.Pklcmu2 = false;
            return true;
        }
        this.b41aE3Xw6x = motionEvent.getX();
        float f2 = this.UHRdfFZU;
        this.rGbTXx59A = f2;
        this.Pklcmu2 = false;
        this.oNyrbkj3mb = SpeIa36AK.DPcYq08IPM(f2) / this.CGCJaHsiIM;
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }
}
