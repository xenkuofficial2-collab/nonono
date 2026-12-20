package defpackage;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.ui.ThemeColorManager;
import com.alluka.keyflawx.ui.TransformMovePanelCompose;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes3.dex */
public final class Graphics_S0GkZ5fDX extends View {
    public float CGCJaHsiIM;
    public final ArrayList DPcYq08IPM;
    public float G6qHT2S;
    public float GEi5BTC;
    public int GKq38MfC;
    public float GNJJJSAf;
    public HZG6iE9 IIZXRTC;
    public boolean KFWzVXZUa;
    public float OoSFfuaRsz;
    public Set PQeTSVc;
    public final Paint Pklcmu2;
    public float RgszFzzQd;
    public final RectF TmbWSdE;
    public int UHRdfFZU;
    public float UycxZ1sk;
    public final float VjuiSz15;
    public final Paint Zzys6L4;
    public float b41aE3Xw6x;
    public dLG4I be1UVu8;
    public dLG4I c3kDDFvK3;
    public final Paint f7PKgqLlb0;
    public int gF9zmS4;
    public Set hwGIq43;
    public final RectF iAaOLnv;
    public final Paint oNyrbkj3mb;
    public float oS1pctgTVU;
    public final Paint rGbTXx59A;
    public final RectF rebHBOT7M;
    public dLG4I sJLpDVHI;
    public final Path w0KhwPmH4;
    public float wMfnL4Ss;

    public Graphics_S0GkZ5fDX(Context context) {
        super(context);
        this.VjuiSz15 = getResources().getDisplayMetrics().density;
        this.GNJJJSAf = 50.0f;
        this.CGCJaHsiIM = 50.0f;
        this.UHRdfFZU = 100;
        this.GKq38MfC = 100;
        My7Calf my7Calf = My7Calf.VjuiSz15;
        this.PQeTSVc = my7Calf;
        this.hwGIq43 = my7Calf;
        this.w0KhwPmH4 = new Path();
        this.TmbWSdE = new RectF();
        this.rebHBOT7M = new RectF();
        this.iAaOLnv = new RectF();
        this.DPcYq08IPM = new ArrayList(4);
        this.RgszFzzQd = 50.0f;
        this.GEi5BTC = 50.0f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.rGbTXx59A = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.Pklcmu2 = paint2;
        Paint paint3 = new Paint(1);
        Paint.Align align = Paint.Align.CENTER;
        paint3.setTextAlign(align);
        Typeface typeface = Typeface.DEFAULT;
        paint3.setTypeface(Typeface.create(typeface, 1));
        this.f7PKgqLlb0 = paint3;
        Paint paint4 = new Paint(1);
        paint4.setTextAlign(Paint.Align.LEFT);
        paint4.setTypeface(Typeface.create(typeface, 1));
        this.oNyrbkj3mb = paint4;
        Paint paint5 = new Paint(1);
        paint5.setTextAlign(align);
        paint5.setTypeface(Typeface.create(typeface, 0));
        this.Zzys6L4 = paint5;
    }

    public static void GNJJJSAf(Graphics_S0GkZ5fDX s0GkZ5fDX, int i) {
        float f = i;
        s0GkZ5fDX.CGCJaHsiIM = f;
        HZG6iE9 hZG6iE9 = s0GkZ5fDX.IIZXRTC;
        if (hZG6iE9 != null) {
            hZG6iE9.invoke(Float.valueOf(s0GkZ5fDX.GNJJJSAf / 100.0f), Float.valueOf(f / 100.0f));
        } else {
            dLG4I dlg4i = s0GkZ5fDX.sJLpDVHI;
            if (dlg4i != null) {
                dlg4i.invoke(Float.valueOf(f / 100.0f));
            }
        }
        s0GkZ5fDX.invalidate();
    }

    public static void VjuiSz15(Graphics_S0GkZ5fDX s0GkZ5fDX, int i) {
        float f = i;
        s0GkZ5fDX.GNJJJSAf = f;
        HZG6iE9 hZG6iE9 = s0GkZ5fDX.IIZXRTC;
        if (hZG6iE9 != null) {
            hZG6iE9.invoke(Float.valueOf(f / 100.0f), Float.valueOf(s0GkZ5fDX.CGCJaHsiIM / 100.0f));
        } else {
            dLG4I dlg4i = s0GkZ5fDX.c3kDDFvK3;
            if (dlg4i != null) {
                dlg4i.invoke(Float.valueOf(f / 100.0f));
            }
        }
        s0GkZ5fDX.invalidate();
    }

    public final void CGCJaHsiIM(Canvas canvas, RectF rectF, String str, String str2, int i, String str3, boolean Ads_z, boolean z2) {
        this.DPcYq08IPM.add(new HZD3m9G8(str3, new RectF(rectF)));
        float f = this.VjuiSz15;
        float f2 = 6.0f * f;
        Paint paint = this.rGbTXx59A;
        paint.setColor(-14935012);
        canvas.drawRoundRect(rectF, f2, f2, paint);
        Paint paint2 = this.Pklcmu2;
        paint2.setColor(i);
        paint2.setStrokeWidth(1.05f * f);
        canvas.drawRoundRect(rectF, f2, f2, paint2);
        Paint paint3 = this.f7PKgqLlb0;
        paint3.setTextSize(10.5f * f);
        paint3.setColor(i);
        canvas.drawText(str, rectF.centerX(), (13.5f * f) + rectF.top, paint3);
        Paint paint4 = this.Zzys6L4;
        paint4.setTextSize(7.8f * f);
        paint4.setColor(-8355712);
        canvas.drawText(str2, rectF.centerX(), rectF.bottom - (3.5f * f), paint4);
        if (Ads_z) {
            float f3 = 5.0f * f;
            TransformMovePanelCompose.VjuiSz15(canvas, this.w0KhwPmH4, paint, paint2, rectF.right - f3, f3 + rectF.top, 2.1f * f, z2, i, 0.95f * f);
        }
    }

    public final void gF9zmS4(String str, String str2, final Dvt01usk dvt01usk) {
        int i;
        try {
            Context context = getContext();
            try {
                i = ThemeColorManager.iAaOLnv() | (-16777216);
            } catch (Throwable unused) {
                i = -1;
            }
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            float f = this.VjuiSz15;
            int i2 = (int) (18 * f);
            linearLayout.setPadding(i2, (int) (14 * f), i2, (int) (6 * f));
            TextView textView = new TextView(context);
            textView.setText(str);
            textView.setTextColor(-1);
            textView.setTextSize(15.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            int i3 = (int) (10 * f);
            textView.setPadding(0, 0, 0, i3);
            final EditText editText = new EditText(context);
            editText.setText(str2);
            editText.setSelection(str2.length());
            editText.setTextColor(-1);
            editText.setHintTextColor(-9408400);
            editText.setInputType(4098);
            editText.setTextSize(15.0f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-15198184);
            gradientDrawable.setCornerRadius(8.0f * f);
            int i4 = (int) (1.0f * f);
            gradientDrawable.setStroke(i4, i);
            editText.setBackground(gradientDrawable);
            int i5 = (int) (12 * f);
            editText.setPadding(i5, i3, i5, i3);
            linearLayout.addView(textView);
            linearLayout.addView(editText);
            AlertDialog create = new AlertDialog.Builder(context, R.style.Theme.DeviceDefault.Dialog.Alert).setView(linearLayout).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: IX1R0gN
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i6) {
                    String obj;
                    String obj2;
                    Editable text = editText.getText();
                    Integer bt1LRXd93 = (text == null || (obj = text.toString()) == null || (obj2 = DtCPkAhvHS.YlnM712G(obj).toString()) == null) ? null : DtCPkAhvHS.bt1LRXd93(obj2);
                    if (bt1LRXd93 != null) {
                        dvt01usk.VjuiSz15(Integer.valueOf(MLInfer_YEM40JkT.UHRdfFZU(bt1LRXd93.intValue(), -20000, 20000)));
                    }
                }
            }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).create();
            Window window = create.getWindow();
            if (window != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(-15658735);
                gradientDrawable2.setCornerRadius(f * 12.0f);
                gradientDrawable2.setStroke(i4, -13948117);
                window.setBackgroundDrawable(gradientDrawable2);
            }
            create.show();
            Button button = create.getButton(-1);
            if (button != null) {
                button.setTextColor(i);
            }
            Button button2 = create.getButton(-2);
            if (button2 != null) {
                button2.setTextColor(-6645094);
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x03ab  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        boolean Ads_z;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        ArrayList arrayList;
        Paint paint;
        Paint paint2;
        boolean z2;
        String sb;
        float width = getWidth();
        float height = getHeight();
        if (width <= 4.0f || height <= 4.0f) {
            return;
        }
        RectF rectF = this.TmbWSdE;
        rectF.set(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, width, height);
        float f6 = this.VjuiSz15;
        RectF rectF2 = this.rebHBOT7M;
        float UI_f7 = f6 * 10.0f;
        float f8 = rectF.left + UI_f7;
        float Ads_f9 = f6 * 6.0f;
        float f10 = rectF.top + Ads_f9;
        rectF2.set(f8, f10, rectF.right - UI_f7, (34.0f * f6) + f10);
        RectF rectF3 = this.iAaOLnv;
        float f11 = f6 * 4.0f;
        float f12 = 8.0f * f6;
        rectF3.set(rectF.left + UI_f7, f11 + rectF2.bottom, rectF.right - UI_f7, rectF.bottom - f12);
        ArrayList arrayList2 = this.DPcYq08IPM;
        arrayList2.clear();
        try {
            i = ThemeColorManager.iAaOLnv() | (-16777216);
        } catch (Throwable unused) {
            i = -1;
        }
        int i2 = i;
        Paint paint3 = this.rGbTXx59A;
        paint3.setColor(-15658735);
        canvas.drawRoundRect(rectF, UI_f7, UI_f7, paint3);
        Paint paint4 = this.Pklcmu2;
        paint4.setColor(-13882324);
        float f13 = 1.0f * f6;
        paint4.setStrokeWidth(f13);
        canvas.drawRoundRect(rectF, UI_f7, UI_f7, paint4);
        Paint paint5 = this.oNyrbkj3mb;
        float f14 = 12.0f * f6;
        paint5.setTextSize(f14);
        paint5.setColor(-1513240);
        Paint.FontMetrics fontMetrics = paint5.getFontMetrics();
        canvas.drawText("Anchor (%)", rectF2.left, rectF2.centerY() - ((fontMetrics.ascent + fontMetrics.descent) * 0.5f), paint5);
        if (!this.PQeTSVc.contains(PiPCnBQ.ANCHOR_X)) {
            if (!this.PQeTSVc.contains(PiPCnBQ.ANCHOR_Y)) {
                f2 = f13;
                paint2 = paint4;
                f = f14;
                f3 = f6;
                paint = paint3;
                f4 = f12;
                f5 = UI_f7;
                arrayList = arrayList2;
                float f15 = 26.0f * f3;
                float centerY = rectF2.centerY() - (f15 * 0.5f);
                float f16 = rectF2.right;
                float f17 = centerY + f15;
                RectF rectF4 = new RectF(f16 - f15, centerY, f16, f17);
                arrayList.add(new HZD3m9G8("reset_anchor", new RectF(rectF4)));
                paint.setColor(-15329770);
                canvas.drawRoundRect(rectF4, Ads_f9, Ads_f9, paint);
                paint2.setColor(-13816531);
                paint2.setStrokeWidth(0.85f * f3);
                canvas.drawRoundRect(rectF4, Ads_f9, Ads_f9, paint2);
                float centerX = rectF4.centerX();
                float centerY2 = rectF4.centerY();
                float f18 = f3 * 4.8f;
                paint2.setColor(-5197648);
                paint2.setStrokeWidth(1.3f * f3);
                Paint paint6 = paint2;
                canvas.drawArc(new RectF(centerX - f18, centerY2 - f18, centerX + f18, centerY2 + f18), -45.0f, 270.0f, false, paint6);
                float cos = (((float) Math.cos(Math.toRadians(-45.0d))) * f18) + centerX;
                float sin = (f18 * ((float) Math.sin(Math.toRadians(-45.0d)))) + centerY2;
                float f19 = f3 * 3.0f;
                canvas.drawLine(cos, sin, cos - f19, sin - (f3 * 0.5f), paint6);
                canvas.drawLine(cos, sin, cos - (0.3f * f3), sin - f19, paint6);
                float f20 = rectF4.left - (5.0f * f3);
                float f21 = f3 * 44.0f;
                CGCJaHsiIM(canvas, new RectF(f20 - f21, centerY, f20, f17), String.valueOf(SpeIa36AK.DPcYq08IPM(this.CGCJaHsiIM)), "Y", i2, "anchor_y", this.PQeTSVc.contains(PiPCnBQ.ANCHOR_Y), this.hwGIq43.contains(PiPCnBQ.ANCHOR_Y));
                float f22 = f20 - (f21 + f11);
                CGCJaHsiIM(canvas, new RectF(f22 - f21, centerY, f22, f17), String.valueOf(SpeIa36AK.DPcYq08IPM(this.GNJJJSAf)), "X", i2, "anchor_x", this.PQeTSVc.contains(PiPCnBQ.ANCHOR_X), this.hwGIq43.contains(PiPCnBQ.ANCHOR_X));
                paint.setColor(-16250872);
                canvas.drawRoundRect(rectF3, f4, f4, paint);
                paint6.setColor(-14540254);
                paint6.setStrokeWidth(0.9f * f3);
                canvas.drawRoundRect(rectF3, f4, f4, paint6);
                paint6.setColor(-12961222);
                paint6.setStrokeWidth(1.2f * f3);
                float f23 = f3 * 6.5f;
                float f24 = f3 * 5.5f;
                float f25 = rectF3.left + f24;
                float f26 = rectF3.top + f24;
                canvas.drawLine(f25, f26 + f23, f25, f26, paint6);
                float f27 = rectF3.left + f24;
                float f28 = rectF3.top + f24;
                canvas.drawLine(f27, f28, f27 + f23, f28, paint6);
                float f29 = rectF3.right - f24;
                float f30 = rectF3.top + f24;
                canvas.drawLine(f29 - f23, f30, f29, f30, paint6);
                float f31 = rectF3.right - f24;
                float f32 = rectF3.top + f24;
                canvas.drawLine(f31, f32, f31, f32 + f23, paint6);
                float f33 = rectF3.left + f24;
                float f34 = rectF3.bottom - f24;
                canvas.drawLine(f33, f34 - f23, f33, f34, paint6);
                float f35 = rectF3.left + f24;
                float f36 = rectF3.bottom - f24;
                canvas.drawLine(f35, f36, f35 + f23, f36, paint6);
                float f37 = rectF3.right - f24;
                float f38 = rectF3.bottom - f24;
                canvas.drawLine(f37 - f23, f38, f37, f38, paint6);
                float f39 = rectF3.right - f24;
                float f40 = rectF3.bottom - f24;
                canvas.drawLine(f39, f40, f39, f40 - f23, paint6);
                z2 = this.KFWzVXZUa;
                Paint paint7 = this.Zzys6L4;
                if (!z2) {
                    float centerX2 = rectF3.centerX();
                    float centerY3 = rectF3.centerY();
                    paint6.setColor(-13421773);
                    paint6.setStrokeWidth(f2);
                    float f41 = f3 * 7.0f;
                    canvas.drawLine(centerX2 - f41, centerY3, f41 + centerX2, centerY3, paint6);
                    canvas.drawLine(centerX2, centerY3 - f41, centerX2, f41 + centerY3, paint6);
                    paint7.setTextSize(f3 * 10.5f);
                    paint7.setColor(-10066330);
                    canvas.drawText("Drag to move anchor", centerX2, (f3 * 20.0f) + centerY3, paint7);
                    return;
                }
                float gF9zmS4 = MLInfer_YEM40JkT.gF9zmS4(this.G6qHT2S, rectF3.left + f24, rectF3.right - f24);
                float gF9zmS42 = MLInfer_YEM40JkT.gF9zmS4(this.b41aE3Xw6x, rectF3.top + f24, rectF3.bottom - f24);
                int i3 = 16777215 & i2;
                paint.setColor((MLInfer_YEM40JkT.UHRdfFZU(36, 0, 255) << 24) | i3);
                canvas.drawCircle(gF9zmS4, gF9zmS42, f, paint);
                paint.setColor(i2);
                canvas.drawCircle(gF9zmS4, gF9zmS42, 3.8f * f3, paint);
                int DPcYq08IPM = SpeIa36AK.DPcYq08IPM(this.GNJJJSAf - this.RgszFzzQd);
                int DPcYq08IPM2 = SpeIa36AK.DPcYq08IPM(this.CGCJaHsiIM - this.GEi5BTC);
                StringBuilder sb2 = DPcYq08IPM >= 0 ? new StringBuilder("+") : new StringBuilder();
                sb2.append(DPcYq08IPM);
                sb2.append('%');
                String sb3 = sb2.toString();
                if (DPcYq08IPM2 >= 0) {
                    sb = "+" + DPcYq08IPM2 + '%';
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(DPcYq08IPM2);
                    sb4.append('%');
                    sb = sb4.toString();
                }
                paint7.setTextSize(f5);
                paint7.setColor(i3 | (MLInfer_YEM40JkT.UHRdfFZU(210, 0, 255) << 24));
                canvas.drawText(sb3 + ", " + sb, rectF3.centerX(), rectF3.bottom - f4, paint7);
                return;
            }
        }
        if (!this.hwGIq43.contains(PiPCnBQ.ANCHOR_X)) {
            if (!this.hwGIq43.contains(PiPCnBQ.ANCHOR_Y)) {
                Ads_z = false;
                float f42 = 3.7f * f6;
                float f43 = 1.25f * f6;
                f = f14;
                f2 = f13;
                f3 = f6;
                f4 = f12;
                f5 = UI_f7;
                arrayList = arrayList2;
                TransformMovePanelCompose.VjuiSz15(canvas, this.w0KhwPmH4, paint3, paint4, (9.0f * f6) + rectF2.left + paint5.measureText("Anchor (%)"), rectF2.centerY(), f42, Ads_z, i2, f43);
                paint = paint3;
                paint2 = paint4;
                float f152 = 26.0f * f3;
                float centerY4 = rectF2.centerY() - (f152 * 0.5f);
                float f162 = rectF2.right;
                float f172 = centerY4 + f152;
                RectF rectF42 = new RectF(f162 - f152, centerY4, f162, f172);
                arrayList.add(new HZD3m9G8("reset_anchor", new RectF(rectF42)));
                paint.setColor(-15329770);
                canvas.drawRoundRect(rectF42, Ads_f9, Ads_f9, paint);
                paint2.setColor(-13816531);
                paint2.setStrokeWidth(0.85f * f3);
                canvas.drawRoundRect(rectF42, Ads_f9, Ads_f9, paint2);
                float centerX3 = rectF42.centerX();
                float centerY22 = rectF42.centerY();
                float f182 = f3 * 4.8f;
                paint2.setColor(-5197648);
                paint2.setStrokeWidth(1.3f * f3);
                Paint paint62 = paint2;
                canvas.drawArc(new RectF(centerX3 - f182, centerY22 - f182, centerX3 + f182, centerY22 + f182), -45.0f, 270.0f, false, paint62);
                float cos2 = (((float) Math.cos(Math.toRadians(-45.0d))) * f182) + centerX3;
                float sin2 = (f182 * ((float) Math.sin(Math.toRadians(-45.0d)))) + centerY22;
                float f192 = f3 * 3.0f;
                canvas.drawLine(cos2, sin2, cos2 - f192, sin2 - (f3 * 0.5f), paint62);
                canvas.drawLine(cos2, sin2, cos2 - (0.3f * f3), sin2 - f192, paint62);
                float f202 = rectF42.left - (5.0f * f3);
                float f212 = f3 * 44.0f;
                CGCJaHsiIM(canvas, new RectF(f202 - f212, centerY4, f202, f172), String.valueOf(SpeIa36AK.DPcYq08IPM(this.CGCJaHsiIM)), "Y", i2, "anchor_y", this.PQeTSVc.contains(PiPCnBQ.ANCHOR_Y), this.hwGIq43.contains(PiPCnBQ.ANCHOR_Y));
                float f222 = f202 - (f212 + f11);
                CGCJaHsiIM(canvas, new RectF(f222 - f212, centerY4, f222, f172), String.valueOf(SpeIa36AK.DPcYq08IPM(this.GNJJJSAf)), "X", i2, "anchor_x", this.PQeTSVc.contains(PiPCnBQ.ANCHOR_X), this.hwGIq43.contains(PiPCnBQ.ANCHOR_X));
                paint.setColor(-16250872);
                canvas.drawRoundRect(rectF3, f4, f4, paint);
                paint62.setColor(-14540254);
                paint62.setStrokeWidth(0.9f * f3);
                canvas.drawRoundRect(rectF3, f4, f4, paint62);
                paint62.setColor(-12961222);
                paint62.setStrokeWidth(1.2f * f3);
                float f232 = f3 * 6.5f;
                float f242 = f3 * 5.5f;
                float f252 = rectF3.left + f242;
                float f262 = rectF3.top + f242;
                canvas.drawLine(f252, f262 + f232, f252, f262, paint62);
                float f272 = rectF3.left + f242;
                float f282 = rectF3.top + f242;
                canvas.drawLine(f272, f282, f272 + f232, f282, paint62);
                float f292 = rectF3.right - f242;
                float f302 = rectF3.top + f242;
                canvas.drawLine(f292 - f232, f302, f292, f302, paint62);
                float f312 = rectF3.right - f242;
                float f322 = rectF3.top + f242;
                canvas.drawLine(f312, f322, f312, f322 + f232, paint62);
                float f332 = rectF3.left + f242;
                float f342 = rectF3.bottom - f242;
                canvas.drawLine(f332, f342 - f232, f332, f342, paint62);
                float f352 = rectF3.left + f242;
                float f362 = rectF3.bottom - f242;
                canvas.drawLine(f352, f362, f352 + f232, f362, paint62);
                float f372 = rectF3.right - f242;
                float f382 = rectF3.bottom - f242;
                canvas.drawLine(f372 - f232, f382, f372, f382, paint62);
                float f392 = rectF3.right - f242;
                float f402 = rectF3.bottom - f242;
                canvas.drawLine(f392, f402, f392, f402 - f232, paint62);
                z2 = this.KFWzVXZUa;
                Paint paint72 = this.Zzys6L4;
                if (!z2) {
                }
            }
        }
        Ads_z = true;
        float f422 = 3.7f * f6;
        float f432 = 1.25f * f6;
        f = f14;
        f2 = f13;
        f3 = f6;
        f4 = f12;
        f5 = UI_f7;
        arrayList = arrayList2;
        TransformMovePanelCompose.VjuiSz15(canvas, this.w0KhwPmH4, paint3, paint4, (9.0f * f6) + rectF2.left + paint5.measureText("Anchor (%)"), rectF2.centerY(), f422, Ads_z, i2, f432);
        paint = paint3;
        paint2 = paint4;
        float f1522 = 26.0f * f3;
        float centerY42 = rectF2.centerY() - (f1522 * 0.5f);
        float f1622 = rectF2.right;
        float f1722 = centerY42 + f1522;
        RectF rectF422 = new RectF(f1622 - f1522, centerY42, f1622, f1722);
        arrayList.add(new HZD3m9G8("reset_anchor", new RectF(rectF422)));
        paint.setColor(-15329770);
        canvas.drawRoundRect(rectF422, Ads_f9, Ads_f9, paint);
        paint2.setColor(-13816531);
        paint2.setStrokeWidth(0.85f * f3);
        canvas.drawRoundRect(rectF422, Ads_f9, Ads_f9, paint2);
        float centerX32 = rectF422.centerX();
        float centerY222 = rectF422.centerY();
        float f1822 = f3 * 4.8f;
        paint2.setColor(-5197648);
        paint2.setStrokeWidth(1.3f * f3);
        Paint paint622 = paint2;
        canvas.drawArc(new RectF(centerX32 - f1822, centerY222 - f1822, centerX32 + f1822, centerY222 + f1822), -45.0f, 270.0f, false, paint622);
        float cos22 = (((float) Math.cos(Math.toRadians(-45.0d))) * f1822) + centerX32;
        float sin22 = (f1822 * ((float) Math.sin(Math.toRadians(-45.0d)))) + centerY222;
        float f1922 = f3 * 3.0f;
        canvas.drawLine(cos22, sin22, cos22 - f1922, sin22 - (f3 * 0.5f), paint622);
        canvas.drawLine(cos22, sin22, cos22 - (0.3f * f3), sin22 - f1922, paint622);
        float f2022 = rectF422.left - (5.0f * f3);
        float f2122 = f3 * 44.0f;
        CGCJaHsiIM(canvas, new RectF(f2022 - f2122, centerY42, f2022, f1722), String.valueOf(SpeIa36AK.DPcYq08IPM(this.CGCJaHsiIM)), "Y", i2, "anchor_y", this.PQeTSVc.contains(PiPCnBQ.ANCHOR_Y), this.hwGIq43.contains(PiPCnBQ.ANCHOR_Y));
        float f2222 = f2022 - (f2122 + f11);
        CGCJaHsiIM(canvas, new RectF(f2222 - f2122, centerY42, f2222, f1722), String.valueOf(SpeIa36AK.DPcYq08IPM(this.GNJJJSAf)), "X", i2, "anchor_x", this.PQeTSVc.contains(PiPCnBQ.ANCHOR_X), this.hwGIq43.contains(PiPCnBQ.ANCHOR_X));
        paint.setColor(-16250872);
        canvas.drawRoundRect(rectF3, f4, f4, paint);
        paint622.setColor(-14540254);
        paint622.setStrokeWidth(0.9f * f3);
        canvas.drawRoundRect(rectF3, f4, f4, paint622);
        paint622.setColor(-12961222);
        paint622.setStrokeWidth(1.2f * f3);
        float f2322 = f3 * 6.5f;
        float f2422 = f3 * 5.5f;
        float f2522 = rectF3.left + f2422;
        float f2622 = rectF3.top + f2422;
        canvas.drawLine(f2522, f2622 + f2322, f2522, f2622, paint622);
        float f2722 = rectF3.left + f2422;
        float f2822 = rectF3.top + f2422;
        canvas.drawLine(f2722, f2822, f2722 + f2322, f2822, paint622);
        float f2922 = rectF3.right - f2422;
        float f3022 = rectF3.top + f2422;
        canvas.drawLine(f2922 - f2322, f3022, f2922, f3022, paint622);
        float f3122 = rectF3.right - f2422;
        float f3222 = rectF3.top + f2422;
        canvas.drawLine(f3122, f3222, f3122, f3222 + f2322, paint622);
        float f3322 = rectF3.left + f2422;
        float f3422 = rectF3.bottom - f2422;
        canvas.drawLine(f3322, f3422 - f2322, f3322, f3422, paint622);
        float f3522 = rectF3.left + f2422;
        float f3622 = rectF3.bottom - f2422;
        canvas.drawLine(f3522, f3622, f3522 + f2322, f3622, paint622);
        float f3722 = rectF3.right - f2422;
        float f3822 = rectF3.bottom - f2422;
        canvas.drawLine(f3722 - f2322, f3822, f3722, f3822, paint622);
        float f3922 = rectF3.right - f2422;
        float f4022 = rectF3.bottom - f2422;
        canvas.drawLine(f3922, f4022, f3922, f4022 - f2322, paint622);
        z2 = this.KFWzVXZUa;
        Paint paint722 = this.Zzys6L4;
        if (!z2) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dLG4I dlg4i;
        dLG4I dlg4i2;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return super.onTouchEvent(motionEvent);
                    }
                } else if (this.KFWzVXZUa) {
                    for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    float f = x - this.OoSFfuaRsz;
                    float f2 = y - this.oS1pctgTVU;
                    this.OoSFfuaRsz = x;
                    this.oS1pctgTVU = y;
                    this.G6qHT2S = x;
                    this.b41aE3Xw6x = y;
                    double radians = Math.toRadians(this.gF9zmS4);
                    float cos = (float) Math.cos(radians);
                    float sin = (float) Math.sin(radians);
                    float f3 = (f2 * sin) + (f * cos);
                    float f4 = (f2 * cos) + ((-f) * sin);
                    if (this.UHRdfFZU < 0) {
                        f3 = -f3;
                    }
                    if (this.GKq38MfC < 0) {
                        f4 = -f4;
                    }
                    float f5 = 0.5f / this.VjuiSz15;
                    float f6 = (f3 * f5) + this.wMfnL4Ss;
                    this.wMfnL4Ss = f6;
                    this.UycxZ1sk = (f4 * f5) + this.UycxZ1sk;
                    float gF9zmS4 = MLInfer_YEM40JkT.gF9zmS4(this.RgszFzzQd + f6, -20000.0f, 20000.0f);
                    float gF9zmS42 = MLInfer_YEM40JkT.gF9zmS4(this.GEi5BTC + this.UycxZ1sk, -20000.0f, 20000.0f);
                    boolean Ads_z = Math.abs(gF9zmS4 - this.GNJJJSAf) >= 0.1f;
                    r5 = Math.abs(gF9zmS42 - this.CGCJaHsiIM) >= 0.1f ? 1 : 0;
                    if (Ads_z || r5 != 0) {
                        this.GNJJJSAf = gF9zmS4;
                        this.CGCJaHsiIM = gF9zmS42;
                        HZG6iE9 hZG6iE9 = this.IIZXRTC;
                        if (hZG6iE9 != null) {
                            hZG6iE9.invoke(Float.valueOf(gF9zmS4 / 100.0f), Float.valueOf(gF9zmS42 / 100.0f));
                        } else {
                            if (Ads_z && (dlg4i2 = this.c3kDDFvK3) != null) {
                                dlg4i2.invoke(Float.valueOf(gF9zmS4 / 100.0f));
                            }
                            if (r5 != 0 && (dlg4i = this.sJLpDVHI) != null) {
                                dlg4i.invoke(Float.valueOf(gF9zmS42 / 100.0f));
                            }
                        }
                    }
                    invalidate();
                    return true;
                }
            }
            for (ViewParent parent2 = getParent(); parent2 != null; parent2 = parent2.getParent()) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            this.KFWzVXZUa = false;
            invalidate();
            return true;
        }
        for (ViewParent parent3 = getParent(); parent3 != null; parent3 = parent3.getParent()) {
            parent3.requestDisallowInterceptTouchEvent(true);
        }
        this.OoSFfuaRsz = x;
        this.oS1pctgTVU = y;
        this.wMfnL4Ss = TimelineKeyframeEngine.ezDzCv6;
        this.UycxZ1sk = TimelineKeyframeEngine.ezDzCv6;
        this.G6qHT2S = x;
        this.b41aE3Xw6x = y;
        this.KFWzVXZUa = false;
        ArrayList arrayList = this.DPcYq08IPM;
        int size = arrayList.size();
        while (true) {
            if (r5 < size) {
                Object obj = arrayList.get(r5);
                r5++;
                HZD3m9G8 hZD3m9G8 = (HZD3m9G8) obj;
                if (hZD3m9G8.GNJJJSAf.contains(x, y)) {
                    performHapticFeedback(4);
                    String str = hZD3m9G8.VjuiSz15;
                    switch (str.hashCode()) {
                        case -971180690:
                            if (str.equals("anchor_x")) {
                                PiPCnBQ piPCnBQ = PiPCnBQ.ANCHOR_X;
                                try {
                                    dLG4I dlg4i3 = this.be1UVu8;
                                    if (dlg4i3 != null) {
                                        dlg4i3.invoke(piPCnBQ);
                                    }
                                } catch (Throwable unused) {
                                }
                                gF9zmS4("Anchor X (%)", String.valueOf(SpeIa36AK.DPcYq08IPM(this.GNJJJSAf)), new lcgGOGoPf(0, this));
                                break;
                            }
                            break;
                        case -971180689:
                            if (str.equals("anchor_y")) {
                                PiPCnBQ piPCnBQ2 = PiPCnBQ.ANCHOR_Y;
                                try {
                                    dLG4I dlg4i4 = this.be1UVu8;
                                    if (dlg4i4 != null) {
                                        dlg4i4.invoke(piPCnBQ2);
                                    }
                                } catch (Throwable unused2) {
                                }
                                gF9zmS4("Anchor Y (%)", String.valueOf(SpeIa36AK.DPcYq08IPM(this.CGCJaHsiIM)), new lcgGOGoPf(1, this));
                                break;
                            }
                            break;
                        case -963716187:
                            if (str.equals("reset_anchor")) {
                                this.GNJJJSAf = 50.0f;
                                this.CGCJaHsiIM = 50.0f;
                                PiPCnBQ piPCnBQ3 = PiPCnBQ.ANCHOR_X;
                                try {
                                    dLG4I dlg4i5 = this.be1UVu8;
                                    if (dlg4i5 != null) {
                                        dlg4i5.invoke(piPCnBQ3);
                                    }
                                } catch (Throwable unused3) {
                                }
                                HZG6iE9 hZG6iE92 = this.IIZXRTC;
                                if (hZG6iE92 != null) {
                                    hZG6iE92.invoke(Float.valueOf(0.5f), Float.valueOf(0.5f));
                                } else {
                                    dLG4I dlg4i6 = this.c3kDDFvK3;
                                    if (dlg4i6 != null) {
                                        dlg4i6.invoke(Float.valueOf(0.5f));
                                    }
                                    dLG4I dlg4i7 = this.sJLpDVHI;
                                    if (dlg4i7 != null) {
                                        dlg4i7.invoke(Float.valueOf(0.5f));
                                    }
                                }
                                invalidate();
                                break;
                            }
                            break;
                    }
                }
            } else if (y >= this.rebHBOT7M.bottom) {
                RectF rectF = this.TmbWSdE;
                if (y <= rectF.bottom && x >= rectF.left && x <= rectF.right) {
                    this.KFWzVXZUa = true;
                    this.RgszFzzQd = this.GNJJJSAf;
                    this.GEi5BTC = this.CGCJaHsiIM;
                    PiPCnBQ piPCnBQ4 = PiPCnBQ.ANCHOR_X;
                    try {
                        dLG4I dlg4i8 = this.be1UVu8;
                        if (dlg4i8 != null) {
                            dlg4i8.invoke(piPCnBQ4);
                        }
                    } catch (Throwable unused4) {
                    }
                    invalidate();
                }
            }
        }
        return true;
    }
}
