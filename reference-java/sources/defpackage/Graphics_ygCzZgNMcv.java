package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Vibrator;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class Graphics_ygCzZgNMcv extends View {
    public static Object G6qHT2S;
    public final Paint CGCJaHsiIM;
    public final Object DPcYq08IPM;
    public int GEi5BTC;
    public final Paint GKq38MfC;
    public final float GNJJJSAf;
    public final Paint IIZXRTC;
    public final Method KFWzVXZUa;
    public final Method OoSFfuaRsz;
    public final Paint PQeTSVc;
    public long RgszFzzQd;
    public final RectF TmbWSdE;
    public final Paint UHRdfFZU;
    public boolean UycxZ1sk;
    public final Object VjuiSz15;
    public final Paint be1UVu8;
    public final Paint c3kDDFvK3;
    public final Paint gF9zmS4;
    public final RectF hwGIq43;
    public final Path iAaOLnv;
    public float oS1pctgTVU;
    public final RectF rebHBOT7M;
    public final Paint sJLpDVHI;
    public final RectF w0KhwPmH4;
    public float wMfnL4Ss;
    public static final int b41aE3Xw6x = Color.parseColor("#121316");
    public static final int rGbTXx59A = Color.parseColor("#1A1C20");
    public static final int Pklcmu2 = Color.parseColor("#687082");
    public static final int f7PKgqLlb0 = Color.parseColor("#F3F4F6");
    public static final int oNyrbkj3mb = Color.parseColor("#A1A7B3");

    public Graphics_ygCzZgNMcv(Context context, Object obj) {
        super(context);
        Object obj2;
        Method method;
        Method method2;
        this.VjuiSz15 = obj;
        float f = context.getResources().getDisplayMetrics().density;
        this.GNJJJSAf = f;
        this.CGCJaHsiIM = new Paint(1);
        this.gF9zmS4 = new Paint(1);
        this.UHRdfFZU = new Paint(1);
        this.GKq38MfC = new Paint(1);
        this.c3kDDFvK3 = new Paint(1);
        this.sJLpDVHI = new Paint(1);
        this.IIZXRTC = new Paint(1);
        this.be1UVu8 = new Paint(1);
        this.PQeTSVc = new Paint(1);
        this.hwGIq43 = new RectF();
        this.w0KhwPmH4 = new RectF();
        this.TmbWSdE = new RectF();
        this.rebHBOT7M = new RectF();
        this.iAaOLnv = new Path();
        this.oS1pctgTVU = 100.0f;
        this.wMfnL4Ss = 100.0f;
        this.GEi5BTC = 100;
        setFocusable(true);
        setClickable(true);
        setMinimumWidth(SpeIa36AK.DPcYq08IPM(f * 44.0f));
        if (obj != null) {
            Method method3 = null;
            try {
                try {
                    try {
                        try {
                            obj2 = obj.getClass().getField("ul9uLJUM").get(obj);
                        } catch (Throwable unused) {
                            Field[] fields = obj.getClass().getFields();
                            SpeIa36AK.GKq38MfC(fields, "array");
                            int i = 0;
                            while (true) {
                                if (!(i < fields.length)) {
                                    obj2 = null;
                                    break;
                                }
                                int i2 = i + 1;
                                try {
                                    Field field = fields[i];
                                    if (DataModel_j7erPF.class.isAssignableFrom(field.getType())) {
                                        obj2 = field.get(obj);
                                        break;
                                    }
                                    i = i2;
                                } catch (ArrayIndexOutOfBoundsException e) {
                                    throw new NoSuchElementException(e.getMessage());
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                        obj2 = obj.getClass().getField("m").get(obj);
                    }
                } catch (Throwable unused3) {
                    obj2 = obj.getClass().getField("JRlVn4f").get(obj);
                }
                this.DPcYq08IPM = obj2;
                G6qHT2S = obj2;
                if (obj2 != null) {
                    Class<?> cls = obj2.getClass();
                    List asList = Arrays.asList("HFMOOd6dn", "URJ8dKDdJ", "g", "iNjVD7Jf");
                    SpeIa36AK.UHRdfFZU(asList, "asList(...)");
                    Iterator it = asList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            method = null;
                            break;
                        }
                        try {
                            method = cls.getMethod((String) it.next(), null);
                        } catch (Throwable unused4) {
                            method = null;
                        }
                        if (method != null) {
                            break;
                        }
                    }
                    this.KFWzVXZUa = method;
                    List asList2 = Arrays.asList("ADIKda", "KUafst", "yA5vDQ", "i");
                    SpeIa36AK.UHRdfFZU(asList2, "asList(...)");
                    Iterator it2 = asList2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        try {
                            method2 = cls.getMethod((String) it2.next(), Float.TYPE);
                        } catch (Throwable unused5) {
                            method2 = null;
                        }
                        if (method2 != null) {
                            method3 = method2;
                            break;
                        }
                    }
                    this.OoSFfuaRsz = method3;
                }
            } catch (Throwable unused6) {
            }
        }
        Paint paint = this.CGCJaHsiIM;
        int i3 = b41aE3Xw6x;
        paint.setColor(i3);
        Paint paint2 = this.CGCJaHsiIM;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.gF9zmS4.setColor(rGbTXx59A);
        this.gF9zmS4.setStyle(style);
        this.UHRdfFZU.setColor(Pklcmu2);
        Paint paint3 = this.UHRdfFZU;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        this.UHRdfFZU.setStrokeWidth(this.GNJJJSAf * 1.5f);
        this.GKq38MfC.setColor(ThemeColorManager.iAaOLnv());
        this.GKq38MfC.setStyle(style);
        this.c3kDDFvK3.setColor(oNyrbkj3mb);
        this.c3kDDFvK3.setStyle(style2);
        this.c3kDDFvK3.setStrokeWidth(this.GNJJJSAf * 1.0f);
        Paint paint4 = this.sJLpDVHI;
        int i4 = f7PKgqLlb0;
        paint4.setColor(i4);
        this.sJLpDVHI.setStyle(style);
        this.IIZXRTC.setColor(i3);
        this.IIZXRTC.setStyle(style2);
        this.IIZXRTC.setStrokeWidth(this.GNJJJSAf * 1.5f);
        this.be1UVu8.setColor(KeyflawUiKit.CGCJaHsiIM);
        this.be1UVu8.setStyle(style2);
        this.be1UVu8.setStrokeWidth(this.GNJJJSAf * 2.0f);
        this.PQeTSVc.setColor(i4);
        this.PQeTSVc.setTextSize(this.GNJJJSAf * 11.5f);
        this.PQeTSVc.setTypeface(Typeface.create(Typeface.MONOSPACE, 1));
        this.PQeTSVc.setTextAlign(Paint.Align.CENTER);
        VjuiSz15();
        CGCJaHsiIM();
    }

    public final void CGCJaHsiIM() {
        setContentDescription("Roto mask opacity " + SpeIa36AK.DPcYq08IPM(this.oS1pctgTVU) + " percent. Double tap to toggle peek 0 or 100 percent.");
    }

    public final void GKq38MfC(float f) {
        float gF9zmS4 = MLInfer_YEM40JkT.gF9zmS4(f, TimelineKeyframeEngine.ezDzCv6, 100.0f);
        int DPcYq08IPM = SpeIa36AK.DPcYq08IPM(gF9zmS4);
        if (DPcYq08IPM != this.GEi5BTC && (DPcYq08IPM == 0 || DPcYq08IPM == 50 || DPcYq08IPM == 100)) {
            this.GEi5BTC = DPcYq08IPM;
            UHRdfFZU(12L);
        } else if (DPcYq08IPM != 0 && DPcYq08IPM != 50 && DPcYq08IPM != 100) {
            this.GEi5BTC = -1;
        }
        this.oS1pctgTVU = gF9zmS4;
        if (gF9zmS4 > 5.0f) {
            this.wMfnL4Ss = gF9zmS4;
        }
        Object obj = this.DPcYq08IPM;
        Method method = this.OoSFfuaRsz;
        if (obj != null && method != null) {
            try {
                method.invoke(obj, Float.valueOf(gF9zmS4));
            } catch (Throwable unused) {
            }
        }
        CGCJaHsiIM();
    }

    public final void GNJJJSAf() {
        UHRdfFZU(20L);
        float f = this.oS1pctgTVU;
        if (f > TimelineKeyframeEngine.ezDzCv6) {
            this.wMfnL4Ss = f;
            GKq38MfC(TimelineKeyframeEngine.ezDzCv6);
        } else {
            float f2 = this.wMfnL4Ss;
            if (f2 <= 5.0f) {
                f2 = 100.0f;
            }
            GKq38MfC(f2);
        }
        invalidate();
    }

    public final void UHRdfFZU(long j) {
        try {
            Object systemService = getContext().getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator != null) {
                vibrator.vibrate(j);
            }
        } catch (Throwable unused) {
        }
    }

    public final void VjuiSz15() {
        Method method;
        Object obj = this.DPcYq08IPM;
        if (obj == null || (method = this.KFWzVXZUa) == null) {
            return;
        }
        try {
            Object invoke = method.invoke(obj, null);
            if (invoke instanceof Float) {
                float floatValue = ((Number) invoke).floatValue();
                this.oS1pctgTVU = floatValue;
                if (floatValue > 5.0f) {
                    this.wMfnL4Ss = floatValue;
                }
                CGCJaHsiIM();
                invalidate();
            }
        } catch (Throwable unused) {
        }
    }

    public final void gF9zmS4(float f) {
        float f2 = this.GNJJJSAf;
        if ((getHeight() - (f2 * 12.0f)) - ((8.0f * f2) + (24.0f * f2)) <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        GKq38MfC(SpeIa36AK.DPcYq08IPM(MLInfer_YEM40JkT.gF9zmS4((r0 - f) / r1, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 100.0f));
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (G6qHT2S == this.DPcYq08IPM) {
            G6qHT2S = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String sb;
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float f = width;
        float f2 = f * 0.5f;
        int DPcYq08IPM = SpeIa36AK.DPcYq08IPM(this.oS1pctgTVU);
        if (DPcYq08IPM == 0) {
            sb = "PEEK";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(DPcYq08IPM);
            sb2.append('%');
            sb = sb2.toString();
        }
        float f3 = this.GNJJJSAf;
        float f4 = f3 * 4.0f;
        float f5 = 24.0f * f3;
        float min = Math.min(f * 0.46f, 22.0f * f3);
        RectF rectF = this.hwGIq43;
        rectF.set(f2 - min, f4, min + f2, f5);
        float f6 = f3 * 5.0f;
        canvas2.drawRoundRect(rectF, f6, f6, this.CGCJaHsiIM);
        Paint paint = this.UHRdfFZU;
        canvas2.drawRoundRect(rectF, f6, f6, paint);
        int iAaOLnv = ThemeColorManager.iAaOLnv();
        Paint paint2 = this.GKq38MfC;
        paint2.setColor(iAaOLnv);
        Paint paint3 = this.be1UVu8;
        paint3.setColor(iAaOLnv);
        float UI_f7 = f3 * 2.0f;
        paint3.setStrokeWidth(UI_f7);
        Paint paint4 = this.PQeTSVc;
        if (DPcYq08IPM != 0) {
            iAaOLnv = f7PKgqLlb0;
        }
        paint4.setColor(iAaOLnv);
        canvas2.drawText(sb, f2, (14.0f * f3) + f4, paint4);
        float f8 = 26.0f * f3;
        float Ads_f9 = (8.0f * f3) + f5;
        float f10 = height - (12.0f * f3);
        if (f10 <= Ads_f9 + f8) {
            return;
        }
        float f11 = f8 * 0.5f;
        float f12 = f2 - f11;
        float f13 = f2 + f11;
        float f14 = 6.0f * f3;
        RectF rectF2 = this.w0KhwPmH4;
        rectF2.set(f12, Ads_f9, f13, f10);
        canvas2.drawRoundRect(rectF2, f14, f14, this.gF9zmS4);
        float f15 = f10 - Ads_f9;
        float f16 = f10 - ((this.oS1pctgTVU / 100.0f) * f15);
        RectF rectF3 = this.TmbWSdE;
        rectF3.set(f12, f16, f13, f10);
        canvas2.save();
        Path path = this.iAaOLnv;
        path.reset();
        path.addRoundRect(rectF2, f14, f14, Path.Direction.CW);
        canvas2.clipPath(path);
        canvas2.drawRect(rectF3, paint2);
        float[] fArr = {0.25f, 0.5f, 0.75f};
        int i = 0;
        for (int i2 = 3; i < i2; i2 = 3) {
            float f17 = f10 - (fArr[i] * f15);
            float f18 = (i == 1 ? 0.55f : 0.35f) * f11;
            int i3 = i;
            float f19 = UI_f7 + f12;
            float f20 = f14;
            float f21 = f16;
            Paint paint5 = this.c3kDDFvK3;
            canvas2.drawLine(f19, f17, f19 + f18, f17, paint5);
            float f22 = f13 - UI_f7;
            canvas2 = canvas;
            canvas2.drawLine(f22 - f18, f17, f22, f17, paint5);
            i = i3 + 1;
            f14 = f20;
            rectF2 = rectF2;
            f16 = f21;
            Ads_f9 = Ads_f9;
            paint = paint;
        }
        RectF rectF4 = rectF2;
        float f23 = Ads_f9;
        Paint paint6 = paint;
        float f24 = f14;
        float f25 = f16;
        canvas2.restore();
        canvas2.drawRoundRect(rectF4, f24, f24, (isFocused() || this.UycxZ1sk) ? paint3 : paint6);
        boolean Ads_z = this.UycxZ1sk;
        float f26 = (Ads_z ? 13.0f : 11.0f) * f3;
        float f27 = (Ads_z ? 5.0f : 4.0f) * f3;
        float gF9zmS4 = MLInfer_YEM40JkT.gF9zmS4(f25, f23 + f27, f10 - f27);
        RectF rectF5 = this.rebHBOT7M;
        rectF5.set(f2 - f26, gF9zmS4 - f27, f2 + f26, gF9zmS4 + f27);
        float f28 = f3 * 3.0f;
        canvas2.drawRoundRect(rectF5, f28, f28, this.sJLpDVHI);
        if (this.UycxZ1sk || isFocused()) {
            canvas2.drawRoundRect(rectF5, f28, f28, paint3);
        }
        float f29 = f26 * 0.5f;
        canvas2.drawLine(f2 - f29, gF9zmS4, f29 + f2, gF9zmS4, this.IIZXRTC);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 19) {
            GKq38MfC(this.oS1pctgTVU + 5.0f);
            invalidate();
            return true;
        }
        if (i == 20) {
            GKq38MfC(this.oS1pctgTVU - 5.0f);
            invalidate();
            return true;
        }
        if (i != 62 && i != 66) {
            return super.onKeyDown(i, keyEvent);
        }
        GNJJJSAf();
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.RgszFzzQd < 280) {
                this.RgszFzzQd = 0L;
                this.UycxZ1sk = false;
                GNJJJSAf();
                return true;
            }
            this.RgszFzzQd = currentTimeMillis;
            this.UycxZ1sk = true;
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            gF9zmS4(motionEvent.getY());
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                this.UycxZ1sk = true;
                ViewParent parent2 = getParent();
                if (parent2 != null) {
                    parent2.requestDisallowInterceptTouchEvent(true);
                }
                gF9zmS4(motionEvent.getY());
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        this.UycxZ1sk = false;
        ViewParent parent3 = getParent();
        if (parent3 != null) {
            parent3.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        return true;
    }
}
