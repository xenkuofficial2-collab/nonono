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
public final class Graphics_xTQz4LZi extends View {
    public int BOGDUI4;
    public int C2fDXoB;
    public boolean CGCJaHsiIM;
    public final Paint CRPwd23C;
    public final Paint D2Mw5zmM3w;
    public dLG4I DPcYq08IPM;
    public int Eifnlv2n9;
    public dLG4I G6qHT2S;
    public dLG4I GEi5BTC;
    public int GKq38MfC;
    public boolean GNJJJSAf;
    public final Paint HZICy9vz;
    public int IIZXRTC;
    public final ArrayList J0iYPhGf3;
    public dLG4I KFWzVXZUa;
    public float O8Gs9kc;
    public dLG4I OoSFfuaRsz;
    public int PQeTSVc;
    public final Path Pklcmu2;
    public float QPThTOw6sp;
    public final Paint RFChZNFOz;
    public dLG4I RgszFzzQd;
    public final RectF RsPcH7B;
    public float TmbWSdE;
    public PiPCnBQ UHRdfFZU;
    public dLG4I UycxZ1sk;
    public final float VjuiSz15;
    public final RectF YlnM712G;
    public final RectF ZpsnwqfzIQ;
    public int Zzys6L4;
    public Set b41aE3Xw6x;
    public int be1UVu8;
    public int bt1LRXd93;
    public int c3kDDFvK3;
    public float eOEaPtZyqZ;
    public float emFvAWc;
    public int f7PKgqLlb0;
    public float fm68OOAe1o;
    public boolean gF9zmS4;
    public int hwGIq43;
    public dLG4I iAaOLnv;
    public int jqjrZGi;
    public int miqxwOzS0;
    public boolean oNyrbkj3mb;
    public dLG4I oS1pctgTVU;
    public float ppBVQ9981p;
    public final RectF pxhsHnMlN;
    public float qjRIv9HEUI;
    public Set rGbTXx59A;
    public dLG4I rebHBOT7M;
    public int sJLpDVHI;
    public float u9pA8XbcEc;
    public final Paint ukVmpxg;
    public int w0KhwPmH4;
    public OeH2scV0n wMfnL4Ss;
    public final RectF[] wZxlcMa;
    public float zGL562u6Vu;

    public Graphics_xTQz4LZi(Context context) {
        super(context);
        this.VjuiSz15 = getResources().getDisplayMetrics().density;
        this.gF9zmS4 = true;
        this.IIZXRTC = 100;
        this.be1UVu8 = 100;
        this.TmbWSdE = 1.0f;
        My7Calf my7Calf = My7Calf.VjuiSz15;
        this.b41aE3Xw6x = my7Calf;
        this.rGbTXx59A = my7Calf;
        this.Pklcmu2 = new Path();
        this.YlnM712G = new RectF();
        RectF[] rectFArr = new RectF[4];
        for (int i = 0; i < 4; i++) {
            rectFArr[i] = new RectF();
        }
        this.wZxlcMa = rectFArr;
        this.RsPcH7B = new RectF();
        this.ZpsnwqfzIQ = new RectF();
        this.pxhsHnMlN = new RectF();
        this.J0iYPhGf3 = new ArrayList(10);
        this.miqxwOzS0 = Integer.MIN_VALUE;
        this.BOGDUI4 = Integer.MIN_VALUE;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.ukVmpxg = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        this.CRPwd23C = paint2;
        Paint paint3 = new Paint(1);
        Paint.Align align = Paint.Align.CENTER;
        paint3.setTextAlign(align);
        Typeface typeface = Typeface.DEFAULT;
        paint3.setTypeface(Typeface.create(typeface, 1));
        this.RFChZNFOz = paint3;
        Paint paint4 = new Paint(1);
        paint4.setTextAlign(Paint.Align.LEFT);
        paint4.setTypeface(Typeface.create(typeface, 1));
        this.HZICy9vz = paint4;
        Paint paint5 = new Paint(1);
        paint5.setTextAlign(align);
        paint5.setTypeface(Typeface.create(typeface, 0));
        this.D2Mw5zmM3w = paint5;
    }

    public static void CGCJaHsiIM(Graphics_xTQz4LZi xtqz4lzi, int i) {
        xtqz4lzi.be1UVu8 = i;
        dLG4I dlg4i = xtqz4lzi.oS1pctgTVU;
        if (dlg4i != null) {
            dlg4i.invoke(Integer.valueOf(i));
        }
        xtqz4lzi.invalidate();
    }

    public static void GKq38MfC(Graphics_xTQz4LZi xtqz4lzi, int i) {
        xtqz4lzi.GKq38MfC = i;
        dLG4I dlg4i = xtqz4lzi.iAaOLnv;
        if (dlg4i != null) {
            dlg4i.invoke(Integer.valueOf(i));
        }
        xtqz4lzi.invalidate();
    }

    public static void GNJJJSAf(Graphics_xTQz4LZi xtqz4lzi, int i) {
        xtqz4lzi.IIZXRTC = i;
        dLG4I dlg4i = xtqz4lzi.OoSFfuaRsz;
        if (dlg4i != null) {
            dlg4i.invoke(Integer.valueOf(i));
        }
        xtqz4lzi.invalidate();
    }

    public static int KFWzVXZUa(int i, int i2) {
        return (i & 16777215) | (MLInfer_YEM40JkT.UHRdfFZU(i2, 0, 255) << 24);
    }

    public static void UHRdfFZU(Graphics_xTQz4LZi xtqz4lzi, int i) {
        float UHRdfFZU = MLInfer_YEM40JkT.UHRdfFZU(i, 0, 100) / 100.0f;
        xtqz4lzi.TmbWSdE = UHRdfFZU;
        dLG4I dlg4i = xtqz4lzi.G6qHT2S;
        if (dlg4i != null) {
            dlg4i.invoke(Float.valueOf(UHRdfFZU));
        }
        xtqz4lzi.invalidate();
    }

    public static void VjuiSz15(Graphics_xTQz4LZi xtqz4lzi, int i) {
        xtqz4lzi.sJLpDVHI = i;
        dLG4I dlg4i = xtqz4lzi.KFWzVXZUa;
        if (dlg4i != null) {
            dlg4i.invoke(Integer.valueOf(i));
        }
        xtqz4lzi.invalidate();
    }

    public static void gF9zmS4(Graphics_xTQz4LZi xtqz4lzi, int i) {
        xtqz4lzi.c3kDDFvK3 = i;
        dLG4I dlg4i = xtqz4lzi.DPcYq08IPM;
        if (dlg4i != null) {
            dlg4i.invoke(Integer.valueOf(i));
        }
        xtqz4lzi.invalidate();
    }

    public final boolean DPcYq08IPM(int i) {
        if (i == 0) {
            if (!this.b41aE3Xw6x.contains(PiPCnBQ.POSITION_X)) {
                if (!this.b41aE3Xw6x.contains(PiPCnBQ.POSITION_Y)) {
                    if (this.GNJJJSAf) {
                        if (this.b41aE3Xw6x.contains(PiPCnBQ.POSITION_Z)) {
                        }
                    }
                    return false;
                }
            }
            return true;
        }
        if (i == 1) {
            if (!this.b41aE3Xw6x.contains(PiPCnBQ.ROTATION)) {
                if (this.GNJJJSAf) {
                    if (!this.b41aE3Xw6x.contains(PiPCnBQ.ROTATION_X)) {
                        if (this.b41aE3Xw6x.contains(PiPCnBQ.ROTATION_Y)) {
                        }
                    }
                }
                return false;
            }
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            return this.b41aE3Xw6x.contains(PiPCnBQ.OPACITY);
        }
        if (!this.b41aE3Xw6x.contains(PiPCnBQ.SCALE_X)) {
            if (!this.b41aE3Xw6x.contains(PiPCnBQ.SCALE_Y)) {
                return false;
            }
        }
        return true;
    }

    public final void IIZXRTC(Canvas canvas, RectF rectF, String str, String str2, boolean Ads_z, int i, String str3, boolean z2, boolean z3) {
        this.J0iYPhGf3.add(new HZD3m9G8(str3, new RectF(rectF)));
        float f = this.VjuiSz15;
        float f2 = 6.0f * f;
        Paint paint = this.ukVmpxg;
        paint.setColor(Ads_z ? -14935012 : -15461356);
        canvas.drawRoundRect(rectF, f2, f2, paint);
        Paint paint2 = this.CRPwd23C;
        paint2.setColor(Ads_z ? i : -13487566);
        paint2.setStrokeWidth((Ads_z ? 1.05f : 0.85f) * f);
        canvas.drawRoundRect(rectF, f2, f2, paint2);
        Paint paint3 = this.RFChZNFOz;
        paint3.setTextSize(10.5f * f);
        paint3.setColor(Ads_z ? i : -2565928);
        canvas.drawText(str, rectF.centerX(), (13.5f * f) + rectF.top, paint3);
        Paint paint4 = this.D2Mw5zmM3w;
        paint4.setTextSize(7.8f * f);
        paint4.setColor(-8355712);
        canvas.drawText(str2, rectF.centerX(), rectF.bottom - (3.5f * f), paint4);
        if (z2) {
            float f3 = 5.0f * f;
            TransformMovePanelCompose.VjuiSz15(canvas, this.Pklcmu2, paint, paint2, rectF.right - f3, f3 + rectF.top, 2.1f * f, z3, i, f * 0.95f);
        }
    }

    public final float PQeTSVc(Canvas canvas, float f, float f2, float f3, String str) {
        float f4 = this.VjuiSz15;
        RectF rectF = new RectF(f - (26.0f * f4), f2, f, f3 + f2);
        this.J0iYPhGf3.add(new HZD3m9G8(str, new RectF(rectF)));
        Paint paint = this.ukVmpxg;
        paint.setColor(-15329770);
        float f5 = 6.0f * f4;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        Paint paint2 = this.CRPwd23C;
        paint2.setColor(-13816531);
        paint2.setStrokeWidth(0.85f * f4);
        canvas.drawRoundRect(rectF, f5, f5, paint2);
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        float f6 = 4.8f * f4;
        paint2.setColor(-5197648);
        paint2.setStrokeWidth(1.3f * f4);
        canvas.drawArc(new RectF(centerX - f6, centerY - f6, centerX + f6, centerY + f6), -45.0f, 270.0f, false, paint2);
        float cos = (((float) Math.cos(Math.toRadians(-45.0d))) * f6) + centerX;
        float sin = (f6 * ((float) Math.sin(Math.toRadians(-45.0d)))) + centerY;
        float UI_f7 = 3.0f * f4;
        canvas.drawLine(cos, sin, cos - UI_f7, sin - (0.5f * f4), paint2);
        canvas.drawLine(cos, sin, cos - (f4 * 0.3f), sin - UI_f7, paint2);
        return rectF.left;
    }

    public final void TmbWSdE(String str, String str2, final int i, final int i2, final Dvt01usk dvt01usk) {
        int i3;
        try {
            Context context = getContext();
            try {
                i3 = ThemeColorManager.iAaOLnv() | (-16777216);
            } catch (Throwable unused) {
                i3 = -1;
            }
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            float f = this.VjuiSz15;
            int i4 = (int) (18 * f);
            linearLayout.setPadding(i4, (int) (14 * f), i4, (int) (6 * f));
            TextView textView = new TextView(context);
            textView.setText(str);
            textView.setTextColor(-1);
            textView.setTextSize(15.0f);
            textView.setTypeface(Typeface.DEFAULT_BOLD);
            int i5 = (int) (10 * f);
            textView.setPadding(0, 0, 0, i5);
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
            int i6 = (int) (1.0f * f);
            gradientDrawable.setStroke(i6, i3);
            editText.setBackground(gradientDrawable);
            int i7 = (int) (12 * f);
            editText.setPadding(i7, i5, i7, i5);
            linearLayout.addView(textView);
            linearLayout.addView(editText);
            AlertDialog create = new AlertDialog.Builder(context, R.style.Theme.DeviceDefault.Dialog.Alert).setView(linearLayout).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: gDDOYWMLvC
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int Ads_i8) {
                    String obj;
                    String obj2;
                    Editable text = editText.getText();
                    Integer bt1LRXd93 = (text == null || (obj = text.toString()) == null || (obj2 = DtCPkAhvHS.YlnM712G(obj).toString()) == null) ? null : DtCPkAhvHS.bt1LRXd93(obj2);
                    if (bt1LRXd93 != null) {
                        dvt01usk.VjuiSz15(Integer.valueOf(MLInfer_YEM40JkT.UHRdfFZU(bt1LRXd93.intValue(), i, i2)));
                    }
                }
            }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).create();
            Window window = create.getWindow();
            if (window != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(-15658735);
                gradientDrawable2.setCornerRadius(f * 12.0f);
                gradientDrawable2.setStroke(i6, -13948117);
                window.setBackgroundDrawable(gradientDrawable2);
            }
            create.show();
            Button button = create.getButton(-1);
            if (button != null) {
                button.setTextColor(i3);
            }
            Button button2 = create.getButton(-2);
            if (button2 != null) {
                button2.setTextColor(-6645094);
            }
        } catch (Throwable unused2) {
        }
    }

    public final void be1UVu8(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, int i2, float f4, String str, String str2, int i3, int i4, boolean Ads_z, String str3, boolean z2, boolean z3) {
        float f5;
        float f6;
        float UI_f7;
        int i5;
        Paint paint;
        Paint paint2;
        Paint paint3;
        Paint paint4;
        float f8 = this.VjuiSz15;
        float Ads_f9 = 8.0f * f8;
        Paint paint5 = this.ukVmpxg;
        paint5.setColor(-16119286);
        canvas.drawRoundRect(rectF, Ads_f9, Ads_f9, paint5);
        Paint paint6 = this.CRPwd23C;
        paint6.setColor(-14540254);
        paint6.setStrokeWidth(f8 * 0.85f);
        canvas.drawRoundRect(rectF, Ads_f9, Ads_f9, paint6);
        boolean Ads_z4 = rectF.height() < 68.0f * f8;
        float centerX = rectF.centerX();
        float f10 = Ads_f9 + rectF.left;
        float f11 = rectF.right - Ads_f9;
        float f12 = (f11 - f10) * 0.5f;
        float f13 = (Ads_z4 ? 18.0f : 22.0f) * f8;
        float f14 = (Ads_z4 ? 42.0f : 48.0f) * f8;
        float f15 = ((Ads_z4 ? 5.0f : 10.0f) * f8) + rectF.top;
        float f16 = f14 * 0.5f;
        RectF rectF2 = new RectF(centerX - f16, f15, f16 + centerX, f13 + f15);
        this.J0iYPhGf3.add(new HZD3m9G8(str3, new RectF(rectF2)));
        paint5.setColor(Ads_z ? i3 : -2302756);
        float f17 = f8 * 6.0f;
        canvas.drawRoundRect(rectF2, f17, f17, paint5);
        Paint paint7 = this.RFChZNFOz;
        paint7.setTextSize((Ads_z4 ? 10.5f : 12.0f) * f8);
        paint7.setColor(i4);
        Paint.FontMetrics fontMetrics = paint7.getFontMetrics();
        canvas.drawText(str, centerX, rectF2.centerY() - ((fontMetrics.ascent + fontMetrics.descent) * 0.5f), paint7);
        float f18 = rectF.bottom - ((Ads_z4 ? 5.0f : 10.0f) * f8);
        float f19 = (Ads_z4 ? 11.0f : 18.0f) * f8;
        float f20 = (Ads_z4 ? 6.0f : 10.0f) * f8;
        float f21 = (f18 - f19) - ((Ads_z4 ? 3.0f : 5.0f) * f8);
        float f22 = f12 / f4;
        float f23 = f - f22;
        float f24 = f + f22;
        if (Math.abs(f2) <= Float.MAX_VALUE) {
            f23 = Math.max(f23, f2);
        }
        if (Math.abs(f3) <= Float.MAX_VALUE) {
            f5 = f8;
            f6 = f3;
            f24 = Math.min(f24, f6);
        } else {
            f5 = f8;
            f6 = f3;
        }
        float f25 = i;
        float f26 = f21;
        int ceil = ((int) Math.ceil(f23 / f25)) * i;
        int floor = ((int) Math.floor(f24 / f25)) * i;
        Paint paint8 = this.D2Mw5zmM3w;
        paint8.setTextSize((Ads_z4 ? 8.5f : 9.5f) * f5);
        int i6 = ceil;
        while (i6 <= floor) {
            float f27 = ((i6 - f) * f4) + centerX;
            if (f10 > f27 || f27 > f11) {
                UI_f7 = f26;
                i5 = i6;
                paint = paint7;
                paint2 = paint6;
                paint3 = paint5;
                paint4 = paint8;
            } else {
                float abs = Math.abs(f27 - centerX) / f12;
                Paint paint9 = paint8;
                float f28 = 1.0f - ((abs * abs) * 0.85f);
                Paint paint10 = paint7;
                float f29 = f18;
                float gF9zmS4 = MLInfer_YEM40JkT.gF9zmS4(f28, 0.15f, 1.0f);
                boolean z5 = i6 % i2 == 0;
                boolean z6 = (Math.abs(f2) <= Float.MAX_VALUE && i6 == SpeIa36AK.DPcYq08IPM(f2)) || (Math.abs(f6) <= Float.MAX_VALUE && i6 == SpeIa36AK.DPcYq08IPM(f6));
                float f30 = (z5 || z6) ? f19 : f20;
                boolean z7 = z6;
                paint6.setColor(KFWzVXZUa(-1, (int) ((z6 ? 230 : z5 ? 170 : 85) * gF9zmS4)));
                paint6.setStrokeWidth((z7 ? 1.5f : z5 ? 1.15f : 0.85f) * f5);
                float f31 = f29 - f30;
                paint2 = paint6;
                UI_f7 = f26;
                paint = paint10;
                f18 = f29;
                i5 = i6;
                paint3 = paint5;
                paint4 = paint9;
                canvas.drawLine(f27, f31, f27, f18, paint2);
                if (z5 && (!Ads_z4 || i5 % (i2 * 2) == 0)) {
                    paint4.setColor(KFWzVXZUa(-4868683, (int) (215 * gF9zmS4)));
                    if (UI_f7 > (7.0f * f5) + rectF2.bottom) {
                        canvas.drawText(String.valueOf(i5), f27, UI_f7, paint4);
                    }
                }
            }
            i6 = i5 + i;
            paint6 = paint2;
            paint7 = paint;
            f26 = UI_f7;
            paint8 = paint4;
            paint5 = paint3;
            f6 = f3;
        }
        Paint paint11 = paint7;
        Paint paint12 = paint6;
        Paint paint13 = paint5;
        paint12.setColor(Ads_z ? i3 : -5197648);
        float f32 = f5 * 2.0f;
        paint12.setStrokeWidth(f32);
        canvas.drawLine(centerX, f32 + rectF2.bottom, centerX, (1.0f * f5) + f18, paint12);
        if (str2.length() > 0) {
            paint11.setTextSize(f5 * 9.5f);
            paint11.setColor(Ads_z ? i3 : -8750470);
            canvas.drawText(str2, (f5 * 13.0f) + rectF.left, (f5 * 3.0f) + rectF2.centerY(), paint11);
            if (z2) {
                TransformMovePanelCompose.VjuiSz15(canvas, this.Pklcmu2, paint13, paint12, (f5 * 24.0f) + rectF.left, rectF2.centerY(), f5 * 2.8f, z3, i3, f5 * 1.05f);
            }
        }
    }

    public final void c3kDDFvK3(boolean Ads_z, boolean z2, boolean z3, PiPCnBQ piPCnBQ, dLG4I dlg4i, int i, dLG4I dlg4i2, int i2, dLG4I dlg4i3, int i3, dLG4I dlg4i4, int i4, dLG4I dlg4i5, int i5, dLG4I dlg4i6, OeH2scV0n oeH2scV0n, int i6, dLG4I dlg4i7, int i7, dLG4I dlg4i8, int Ads_i8, dLG4I dlg4i9, float f, dLG4I dlg4i10, Set set, Set set2) {
        int UI_i9;
        this.GNJJJSAf = Ads_z;
        this.CGCJaHsiIM = z2;
        this.gF9zmS4 = z3;
        this.rebHBOT7M = dlg4i;
        this.GKq38MfC = i;
        this.iAaOLnv = dlg4i2;
        this.c3kDDFvK3 = i2;
        this.DPcYq08IPM = dlg4i3;
        this.sJLpDVHI = i3;
        this.KFWzVXZUa = dlg4i4;
        this.IIZXRTC = i4;
        this.OoSFfuaRsz = dlg4i5;
        this.be1UVu8 = i5;
        this.oS1pctgTVU = dlg4i6;
        this.wMfnL4Ss = oeH2scV0n;
        this.PQeTSVc = i6;
        this.UycxZ1sk = dlg4i7;
        this.hwGIq43 = i7;
        this.RgszFzzQd = dlg4i8;
        this.w0KhwPmH4 = Ads_i8;
        this.GEi5BTC = dlg4i9;
        this.TmbWSdE = f;
        this.G6qHT2S = dlg4i10;
        Set set3 = My7Calf.VjuiSz15;
        this.b41aE3Xw6x = set == null ? set3 : set;
        if (set2 != null) {
            set3 = set2;
        }
        this.rGbTXx59A = set3;
        if (!Ads_z) {
            this.oNyrbkj3mb = false;
            this.Zzys6L4 = 0;
        }
        if (z2 && ((UI_i9 = this.f7PKgqLlb0) == 2 || UI_i9 == 3)) {
            this.f7PKgqLlb0 = 0;
        }
        if (piPCnBQ != null && piPCnBQ != this.UHRdfFZU && this.C2fDXoB == 0) {
            this.UHRdfFZU = piPCnBQ;
            if (piPCnBQ == PiPCnBQ.POSITION_X || piPCnBQ == PiPCnBQ.POSITION_Y) {
                this.f7PKgqLlb0 = 0;
                this.oNyrbkj3mb = false;
            } else if (piPCnBQ == PiPCnBQ.POSITION_Z) {
                this.f7PKgqLlb0 = 0;
                if (Ads_z) {
                    this.oNyrbkj3mb = true;
                }
            } else if (piPCnBQ == PiPCnBQ.ROTATION) {
                this.f7PKgqLlb0 = 1;
                this.Zzys6L4 = 0;
            } else if (piPCnBQ == PiPCnBQ.ROTATION_X) {
                this.f7PKgqLlb0 = 1;
                if (Ads_z) {
                    this.Zzys6L4 = 1;
                }
            } else if (piPCnBQ == PiPCnBQ.ROTATION_Y) {
                this.f7PKgqLlb0 = 1;
                if (Ads_z) {
                    this.Zzys6L4 = 2;
                }
            } else if (piPCnBQ == PiPCnBQ.SCALE_X) {
                if (!z2) {
                    this.f7PKgqLlb0 = 2;
                    this.bt1LRXd93 = 0;
                }
            } else if (piPCnBQ == PiPCnBQ.SCALE_Y) {
                if (!z2) {
                    this.f7PKgqLlb0 = 2;
                    this.bt1LRXd93 = 1;
                }
            } else if (piPCnBQ == PiPCnBQ.OPACITY) {
                if (!z2) {
                    this.f7PKgqLlb0 = 3;
                }
            } else if (piPCnBQ != PiPCnBQ.ANCHOR_X && piPCnBQ != PiPCnBQ.ANCHOR_Y) {
                throw new bCGxr6C();
            }
        }
        invalidate();
    }

    public final void hwGIq43(Canvas canvas, String str, boolean Ads_z, boolean z2, int i) {
        Paint paint = this.HZICy9vz;
        float f = this.VjuiSz15;
        paint.setTextSize(12.0f * f);
        paint.setColor(-1513240);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        RectF rectF = this.ZpsnwqfzIQ;
        canvas.drawText(str, rectF.left, rectF.centerY() - ((fontMetrics.ascent + fontMetrics.descent) * 0.5f), paint);
        if (Ads_z) {
            float measureText = paint.measureText(str);
            TransformMovePanelCompose.VjuiSz15(canvas, this.Pklcmu2, this.ukVmpxg, this.CRPwd23C, (9.0f * f) + rectF.left + measureText, rectF.centerY(), f * 3.7f, z2, i, f * 1.25f);
        }
    }

    public final boolean iAaOLnv(int i) {
        if (i == 0) {
            if (!this.rGbTXx59A.contains(PiPCnBQ.POSITION_X)) {
                if (!this.rGbTXx59A.contains(PiPCnBQ.POSITION_Y)) {
                    if (this.GNJJJSAf) {
                        if (this.rGbTXx59A.contains(PiPCnBQ.POSITION_Z)) {
                        }
                    }
                    return false;
                }
            }
            return true;
        }
        if (i == 1) {
            if (!this.rGbTXx59A.contains(PiPCnBQ.ROTATION)) {
                if (this.GNJJJSAf) {
                    if (!this.rGbTXx59A.contains(PiPCnBQ.ROTATION_X)) {
                        if (this.rGbTXx59A.contains(PiPCnBQ.ROTATION_Y)) {
                        }
                    }
                }
                return false;
            }
            return true;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            return this.rGbTXx59A.contains(PiPCnBQ.OPACITY);
        }
        if (!this.rGbTXx59A.contains(PiPCnBQ.SCALE_X)) {
            if (!this.rGbTXx59A.contains(PiPCnBQ.SCALE_Y)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        boolean Ads_z;
        boolean z2;
        float f;
        Paint paint;
        boolean z3;
        int i4;
        float f2;
        RectF rectF;
        String str;
        boolean Ads_z4;
        int i5;
        float f3;
        int i6;
        int i7;
        Paint paint2;
        Paint paint3;
        int Ads_i8;
        RectF rectF2;
        float f4;
        float f5;
        int UI_i9;
        float f6;
        float UI_f7;
        Graphics_xTQz4LZi xtqz4lzi = this;
        Canvas canvas2 = canvas;
        float width = xtqz4lzi.getWidth();
        float height = xtqz4lzi.getHeight();
        if (width > 4.0f && height > 4.0f) {
            float f8 = xtqz4lzi.VjuiSz15;
            float Ads_f9 = 6.0f;
            float f10 = f8 * 6.0f;
            RectF rectF3 = xtqz4lzi.YlnM712G;
            rectF3.set(width - (f8 * 40.0f), TimelineKeyframeEngine.ezDzCv6, width, height);
            int i10 = xtqz4lzi.CGCJaHsiIM ? 2 : 4;
            float f11 = f8 * 5.0f;
            float f12 = (i10 - 1) * f11;
            float f13 = i10;
            float min = Math.min(f8 * 46.0f, (height - f12) / f13);
            float f14 = 0.5f;
            float f15 = (height - ((f13 * min) + f12)) * 0.5f;
            int i11 = 0;
            for (int i12 = 4; i11 < i12; i12 = 4) {
                RectF[] rectFArr = xtqz4lzi.wZxlcMa;
                if (i11 < i10) {
                    f6 = f14;
                    UI_f7 = Ads_f9;
                    rectFArr[i11].set(rectF3.left, f15, rectF3.right, f15 + min);
                    f15 = min + f11 + f15;
                } else {
                    f6 = f14;
                    UI_f7 = Ads_f9;
                    rectFArr[i11].setEmpty();
                }
                i11++;
                f14 = f6;
                Ads_f9 = UI_f7;
            }
            float f16 = f14;
            float f17 = Ads_f9;
            RectF rectF4 = xtqz4lzi.RsPcH7B;
            rectF4.set(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, rectF3.left - f10, height);
            float f18 = 34.0f;
            RectF rectF5 = xtqz4lzi.ZpsnwqfzIQ;
            float f19 = 10.0f;
            float f20 = f8 * 10.0f;
            float f21 = rectF4.left + f20;
            float f22 = f10 + rectF4.top;
            rectF5.set(f21, f22, rectF4.right - f20, (f8 * 34.0f) + f22);
            float f23 = 8.0f;
            xtqz4lzi.pxhsHnMlN.set(rectF4.left + f20, (f8 * 4.0f) + rectF5.bottom, rectF4.right - f20, rectF4.bottom - (f8 * 8.0f));
            xtqz4lzi.J0iYPhGf3.clear();
            try {
                i = ThemeColorManager.iAaOLnv() | (-16777216);
            } catch (Throwable unused) {
                i = -1;
            }
            int i13 = i;
            try {
                ThemeColorManager.VjuiSz15.hwGIq43();
                i2 = (-16777216) | ThemeColorManager.hwGIq43;
            } catch (Throwable unused2) {
                i2 = -16119286;
            }
            int i14 = i2;
            int i15 = xtqz4lzi.CGCJaHsiIM ? 2 : 4;
            float f24 = xtqz4lzi.VjuiSz15;
            float f25 = f24 * 8.0f;
            int i16 = 0;
            while (true) {
                if (i16 >= i15) {
                    break;
                }
                RectF rectF6 = xtqz4lzi.wZxlcMa[i16];
                boolean z5 = i16 == xtqz4lzi.f7PKgqLlb0;
                float f26 = f18;
                Paint paint4 = xtqz4lzi.ukVmpxg;
                float f27 = f19;
                paint4.setColor(z5 ? -15066598 : -15724528);
                canvas2.drawRoundRect(rectF6, f25, f25, paint4);
                Paint paint5 = xtqz4lzi.CRPwd23C;
                if (z5) {
                    f3 = f23;
                    i6 = i13;
                } else {
                    f3 = f23;
                    i6 = -14277082;
                }
                paint5.setColor(i6);
                paint5.setStrokeWidth((z5 ? 1.15f : 0.9f) * f24);
                canvas2.drawRoundRect(rectF6, f25, f25, paint5);
                int i17 = z5 ? i13 : -7697782;
                float centerX = rectF6.centerX();
                float centerY = rectF6.centerY();
                float f28 = 7.8f * f24;
                paint5.setColor(i17);
                paint5.setStrokeWidth(f24 * 1.35f);
                paint4.setColor(i17);
                if (i16 == 0) {
                    i7 = i15;
                    paint2 = paint4;
                    paint3 = paint5;
                    Ads_i8 = i16;
                    rectF2 = rectF6;
                    canvas2.drawLine(centerX - f28, centerY, centerX + f28, centerY, paint3);
                    float f29 = centerY - f28;
                    float f30 = centerY + f28;
                    canvas.drawLine(centerX, f29, centerX, f30, paint3);
                    float f31 = f28 * 0.36f;
                    float f32 = centerX - f31;
                    float f33 = f29 + f31;
                    canvas.drawLine(f32, f33, centerX, f29, paint3);
                    float f34 = centerX + f31;
                    canvas.drawLine(f34, f33, centerX, f29, paint3);
                    float f35 = f30 - f31;
                    canvas.drawLine(f32, f35, centerX, f30, paint3);
                    canvas.drawLine(f34, f35, centerX, f30, paint3);
                } else if (i16 == 1) {
                    paint3 = paint5;
                    Ads_i8 = i16;
                    rectF2 = rectF6;
                    float f36 = f28 * 0.85f;
                    i7 = i15;
                    paint2 = paint4;
                    canvas.drawArc(new RectF(centerX - f36, centerY - f36, centerX + f36, centerY + f36), -55.0f, 275.0f, false, paint3);
                    canvas.drawCircle(centerX, centerY, f24 * 1.4f, paint2);
                } else if (i16 == 2) {
                    Ads_i8 = i16;
                    float f37 = 0.82f * f28;
                    float f38 = 1.8f * f24;
                    canvas2.drawRoundRect(new RectF(centerX - f37, centerY - f37, centerX + f37, centerY + f37), f38, f38, paint5);
                    float f39 = f28 * 0.42f;
                    paint3 = paint5;
                    rectF2 = rectF6;
                    canvas2.drawLine(centerX - f39, centerY + f39, centerX + f39, centerY - f39, paint3);
                    i7 = i15;
                    paint2 = paint4;
                } else if (i16 != 3) {
                    i7 = i15;
                    paint2 = paint4;
                    paint3 = paint5;
                    Ads_i8 = i16;
                    rectF2 = rectF6;
                } else {
                    float f40 = 0.82f * f28;
                    canvas2.drawCircle(centerX, centerY, f40, paint5);
                    Ads_i8 = i16;
                    canvas.drawArc(new RectF(centerX - f40, centerY - f40, centerX + f40, centerY + f40), -90.0f, 180.0f, true, paint4);
                    i7 = i15;
                    paint2 = paint4;
                    paint3 = paint5;
                    rectF2 = rectF6;
                }
                if (xtqz4lzi.DPcYq08IPM(Ads_i8)) {
                    float f41 = 6.5f * f24;
                    float f42 = f24;
                    f4 = f42;
                    f5 = f25;
                    UI_i9 = i7;
                    canvas2 = canvas;
                    TransformMovePanelCompose.VjuiSz15(canvas2, xtqz4lzi.Pklcmu2, paint2, paint3, rectF2.right - f41, f41 + rectF2.top, 2.9f * f24, xtqz4lzi.iAaOLnv(Ads_i8), i13, 1.1f * f42);
                } else {
                    canvas2 = canvas;
                    f4 = f24;
                    f5 = f25;
                    UI_i9 = i7;
                }
                i16 = Ads_i8 + 1;
                i13 = i13;
                i15 = UI_i9;
                f24 = f4;
                f25 = f5;
                f18 = f26;
                f19 = f27;
                f23 = f3;
            }
            int i18 = i13;
            float f43 = f18;
            float f44 = f19;
            float f45 = f23;
            float f46 = xtqz4lzi.VjuiSz15 * f44;
            xtqz4lzi.ukVmpxg.setColor(-15658735);
            canvas2.drawRoundRect(xtqz4lzi.RsPcH7B, f46, f46, xtqz4lzi.ukVmpxg);
            xtqz4lzi.CRPwd23C.setColor(-13882324);
            xtqz4lzi.CRPwd23C.setStrokeWidth(xtqz4lzi.VjuiSz15 * 1.0f);
            canvas2.drawRoundRect(xtqz4lzi.RsPcH7B, f46, f46, xtqz4lzi.CRPwd23C);
            int i19 = xtqz4lzi.f7PKgqLlb0;
            if (i19 == 0) {
                if (xtqz4lzi.oNyrbkj3mb && xtqz4lzi.GNJJJSAf) {
                    boolean contains = xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.POSITION_Z);
                    boolean contains2 = xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.POSITION_Z);
                    xtqz4lzi = xtqz4lzi;
                    xtqz4lzi.hwGIq43(canvas2, "Position Z", contains, contains2, i18);
                    i3 = i18;
                } else {
                    xtqz4lzi = xtqz4lzi;
                    i3 = i18;
                    PiPCnBQ[] piPCnBQArr = {PiPCnBQ.POSITION_X, PiPCnBQ.POSITION_Y};
                    int i20 = 0;
                    while (true) {
                        if (i20 >= 2) {
                            Ads_z = false;
                            break;
                        } else {
                            if (xtqz4lzi.b41aE3Xw6x.contains(piPCnBQArr[i20])) {
                                Ads_z = true;
                                break;
                            }
                            i20++;
                        }
                    }
                    PiPCnBQ[] piPCnBQArr2 = {PiPCnBQ.POSITION_X, PiPCnBQ.POSITION_Y};
                    int DataModel_i21 = 0;
                    while (true) {
                        if (DataModel_i21 >= 2) {
                            z2 = false;
                            break;
                        } else {
                            if (xtqz4lzi.rGbTXx59A.contains(piPCnBQArr2[DataModel_i21])) {
                                z2 = true;
                                break;
                            }
                            DataModel_i21++;
                        }
                    }
                    xtqz4lzi.hwGIq43(canvas, "Position", Ads_z, z2, i3);
                }
                float f47 = xtqz4lzi.VjuiSz15;
                float f48 = f47 * 26.0f;
                RectF rectF7 = xtqz4lzi.ZpsnwqfzIQ;
                float centerY2 = rectF7.centerY() - (f48 * f16);
                float PQeTSVc = xtqz4lzi.PQeTSVc(canvas, rectF7.right, centerY2, f48, "reset_pos") - (5.0f * f47);
                float f49 = f47 * 42.0f;
                float f50 = f47 * 4.0f;
                if (xtqz4lzi.GNJJJSAf) {
                    xtqz4lzi.IIZXRTC(canvas, new RectF(PQeTSVc - f49, centerY2, PQeTSVc, centerY2 + f48), String.valueOf(xtqz4lzi.sJLpDVHI), "Z", xtqz4lzi.oNyrbkj3mb, i3, "pos_z", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.POSITION_Z), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.POSITION_Z));
                    PQeTSVc -= f49 + f50;
                }
                float f51 = f48 + centerY2;
                xtqz4lzi.IIZXRTC(canvas, new RectF(PQeTSVc - f49, centerY2, PQeTSVc, f51), String.valueOf(xtqz4lzi.c3kDDFvK3), "Y", !xtqz4lzi.oNyrbkj3mb, i3, "pos_y", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.POSITION_Y), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.POSITION_Y));
                float f52 = PQeTSVc - (f49 + f50);
                xtqz4lzi.IIZXRTC(canvas, new RectF(f52 - f49, centerY2, f52, f51), String.valueOf(xtqz4lzi.GKq38MfC), "X", !xtqz4lzi.oNyrbkj3mb, i3, "pos_x", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.POSITION_X), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.POSITION_X));
                if (!xtqz4lzi.oNyrbkj3mb || !xtqz4lzi.GNJJJSAf) {
                    int i22 = i3;
                    Graphics_xTQz4LZi xtqz4lzi2 = xtqz4lzi;
                    RectF rectF8 = xtqz4lzi2.pxhsHnMlN;
                    float f53 = xtqz4lzi2.VjuiSz15;
                    float f54 = f53 * f45;
                    Paint paint6 = xtqz4lzi2.ukVmpxg;
                    paint6.setColor(-16250872);
                    canvas.drawRoundRect(rectF8, f54, f54, paint6);
                    Paint paint7 = xtqz4lzi2.CRPwd23C;
                    paint7.setColor(-14540254);
                    paint7.setStrokeWidth(f53 * 0.9f);
                    canvas.drawRoundRect(rectF8, f54, f54, paint7);
                    paint7.setColor(-12961222);
                    paint7.setStrokeWidth(f53 * 1.2f);
                    float f55 = 6.5f * f53;
                    float f56 = f53 * 5.5f;
                    float f57 = rectF8.left + f56;
                    float f58 = rectF8.top + f56;
                    canvas.drawLine(f57, f58 + f55, f57, f58, paint7);
                    float f59 = rectF8.left + f56;
                    float f60 = rectF8.top + f56;
                    canvas.drawLine(f59, f60, f59 + f55, f60, paint7);
                    float f61 = rectF8.right - f56;
                    float f62 = rectF8.top + f56;
                    canvas.drawLine(f61 - f55, f62, f61, f62, paint7);
                    float f63 = rectF8.right - f56;
                    float f64 = rectF8.top + f56;
                    canvas.drawLine(f63, f64, f63, f64 + f55, paint7);
                    float f65 = rectF8.left + f56;
                    float f66 = rectF8.bottom - f56;
                    canvas.drawLine(f65, f66 - f55, f65, f66, paint7);
                    float f67 = rectF8.left + f56;
                    float f68 = rectF8.bottom - f56;
                    canvas.drawLine(f67, f68, f67 + f55, f68, paint7);
                    float f69 = rectF8.right - f56;
                    float f70 = rectF8.bottom - f56;
                    canvas.drawLine(f69 - f55, f70, f69, f70, paint7);
                    float f71 = rectF8.right - f56;
                    float f72 = rectF8.bottom - f56;
                    canvas.drawLine(f71, f72, f71, f72 - f55, paint7);
                    int i23 = xtqz4lzi2.C2fDXoB;
                    Paint paint8 = xtqz4lzi2.D2Mw5zmM3w;
                    if (i23 != 1) {
                        float centerX2 = rectF8.centerX();
                        float centerY3 = rectF8.centerY();
                        paint7.setColor(-13421773);
                        paint7.setStrokeWidth(f53 * 1.0f);
                        float f73 = f53 * 7.0f;
                        canvas.drawLine(centerX2 - f73, centerY3, f73 + centerX2, centerY3, paint7);
                        canvas.drawLine(centerX2, centerY3 - f73, centerX2, f73 + centerY3, paint7);
                        paint8.setTextSize(10.5f * f53);
                        paint8.setColor(-10066330);
                        canvas.drawText("Drag to move", centerX2, (f53 * 20.0f) + centerY3, paint8);
                        return;
                    }
                    float gF9zmS4 = MLInfer_YEM40JkT.gF9zmS4(xtqz4lzi2.O8Gs9kc, rectF8.left + f56, rectF8.right - f56);
                    float gF9zmS42 = MLInfer_YEM40JkT.gF9zmS4(xtqz4lzi2.emFvAWc, rectF8.top + f56, rectF8.bottom - f56);
                    paint6.setColor(KFWzVXZUa(i22, 36));
                    canvas.drawCircle(gF9zmS4, gF9zmS42, 12.0f * f53, paint6);
                    paint6.setColor(i22);
                    canvas.drawCircle(gF9zmS4, gF9zmS42, 3.8f * f53, paint6);
                    int i24 = xtqz4lzi2.GKq38MfC - xtqz4lzi2.jqjrZGi;
                    int i25 = xtqz4lzi2.c3kDDFvK3 - xtqz4lzi2.Eifnlv2n9;
                    String valueOf = i24 >= 0 ? "+" + i24 : String.valueOf(i24);
                    String valueOf2 = i25 >= 0 ? "+" + i25 : String.valueOf(i25);
                    paint8.setTextSize(f53 * f44);
                    paint8.setColor(KFWzVXZUa(i22, 210));
                    canvas.drawText(valueOf + ", " + valueOf2, rectF8.centerX(), rectF8.bottom - f54, paint8);
                    return;
                }
                RectF rectF9 = xtqz4lzi.pxhsHnMlN;
                int i26 = xtqz4lzi.sJLpDVHI;
                xtqz4lzi.be1UVu8(canvas, rectF9, i26, Float.NEGATIVE_INFINITY, Float.POSITIVE_INFINITY, 10, 50, xtqz4lzi.VjuiSz15 * 0.85f, String.valueOf(i26), "", i3, i14, true, "pos_z", false, false);
            } else {
                if (i19 == 1) {
                    boolean z6 = true;
                    xtqz4lzi.hwGIq43(canvas, "Rotation", xtqz4lzi.DPcYq08IPM(1), xtqz4lzi.iAaOLnv(1), i18);
                    float f74 = xtqz4lzi.VjuiSz15;
                    float f75 = f74 * 26.0f;
                    RectF rectF10 = xtqz4lzi.ZpsnwqfzIQ;
                    float centerY4 = rectF10.centerY() - (f75 * f16);
                    float PQeTSVc2 = xtqz4lzi.PQeTSVc(canvas, rectF10.right, centerY4, f75, "reset_rot") - (5.0f * f74);
                    if (xtqz4lzi.GNJJJSAf) {
                        float f76 = f74 * 40.0f;
                        float f77 = f74 * 4.0f;
                        float f78 = f75 + centerY4;
                        RectF rectF11 = new RectF(PQeTSVc2 - f76, centerY4, PQeTSVc2, f78);
                        String valueOf3 = String.valueOf(xtqz4lzi.PQeTSVc);
                        if (xtqz4lzi.Zzys6L4 == 0) {
                            f2 = PQeTSVc2;
                            rectF = rectF11;
                            str = valueOf3;
                            Ads_z4 = true;
                        } else {
                            f2 = PQeTSVc2;
                            rectF = rectF11;
                            str = valueOf3;
                            Ads_z4 = false;
                        }
                        f = 7.0f;
                        xtqz4lzi.IIZXRTC(canvas, rectF, str, "Z", Ads_z4, i18, "rot_z", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.ROTATION), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.ROTATION));
                        float f79 = f76 + f77;
                        float f80 = f2 - f79;
                        xtqz4lzi.IIZXRTC(canvas, new RectF(f80 - f76, centerY4, f80, f78), String.valueOf(xtqz4lzi.w0KhwPmH4), "Y", xtqz4lzi.Zzys6L4 == 2, i18, "rot_y", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.ROTATION_Y), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.ROTATION_Y));
                        float f81 = f80 - f79;
                        xtqz4lzi.IIZXRTC(canvas, new RectF(f81 - f76, centerY4, f81, f78), String.valueOf(xtqz4lzi.hwGIq43), "X", xtqz4lzi.Zzys6L4 == 1, i18, "rot_x", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.ROTATION_X), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.ROTATION_X));
                    } else {
                        f = 7.0f;
                    }
                    RectF rectF12 = xtqz4lzi.pxhsHnMlN;
                    float centerX3 = rectF12.centerX();
                    float centerY5 = rectF12.centerY();
                    float min2 = Math.min(rectF12.width(), rectF12.height()) * 0.43f;
                    float f82 = xtqz4lzi.VjuiSz15;
                    float f83 = f82 * f43;
                    float f84 = min2 < f83 ? f83 : min2;
                    int i27 = 0;
                    while (true) {
                        paint = xtqz4lzi.CRPwd23C;
                        if (i27 >= 72) {
                            break;
                        }
                        double radians = Math.toRadians(i27 * 5);
                        boolean z7 = i27 % 18 == 0 ? z6 : false;
                        float f85 = f84 - ((z7 ? f : i27 % 6 == 0 ? z6 : false ? 4.5f : 2.5f) * f82);
                        if (z7) {
                            z3 = z6;
                            i4 = -10066330;
                        } else {
                            z3 = z6;
                            i4 = -14145496;
                        }
                        paint.setColor(i4);
                        paint.setStrokeWidth((z7 ? 1.3f : 0.8f) * f82);
                        float cos = (float) Math.cos(radians);
                        float sin = (float) Math.sin(radians);
                        canvas.drawLine((f85 * cos) + centerX3, (f85 * sin) + centerY5, (cos * f84) + centerX3, (sin * f84) + centerY5, paint);
                        i27++;
                        z6 = z3;
                    }
                    Canvas canvas3 = canvas;
                    paint.setColor(-13421773);
                    paint.setStrokeWidth(f82 * 1.4f);
                    canvas3.drawCircle(centerX3, centerY5, f84, paint);
                    int sJLpDVHI = xtqz4lzi.sJLpDVHI();
                    float f86 = sJLpDVHI % 360;
                    if (sJLpDVHI != 0) {
                        RectF rectF13 = new RectF(centerX3 - f84, centerY5 - f84, centerX3 + f84, centerY5 + f84);
                        paint.setColor(i18);
                        paint.setStrokeWidth(2.0f * f82);
                        canvas.drawArc(rectF13, TimelineKeyframeEngine.ezDzCv6, f86, false, paint);
                        canvas3 = canvas;
                    }
                    float f87 = 54.0f * f82 * f16;
                    float f88 = 24.0f * f82 * f16;
                    RectF rectF14 = new RectF(centerX3 - f87, centerY5 - f88, f87 + centerX3, f88 + centerY5);
                    xtqz4lzi.J0iYPhGf3.add(new HZD3m9G8("rot_dial_center", new RectF(rectF14)));
                    Paint paint9 = xtqz4lzi.ukVmpxg;
                    paint9.setColor(i18);
                    float f89 = f82 * f17;
                    canvas3.drawRoundRect(rectF14, f89, f89, paint9);
                    Paint paint10 = xtqz4lzi.RFChZNFOz;
                    paint10.setTextSize(13.0f * f82);
                    paint10.setColor(i14);
                    Paint.FontMetrics fontMetrics = paint10.getFontMetrics();
                    float centerY6 = rectF14.centerY() - ((fontMetrics.ascent + fontMetrics.descent) * f16);
                    StringBuilder sb = new StringBuilder();
                    sb.append(sJLpDVHI);
                    sb.append((char) 176);
                    canvas3.drawText(sb.toString(), centerX3, centerY6, paint10);
                    double radians2 = Math.toRadians(sJLpDVHI);
                    float cos2 = (((float) Math.cos(radians2)) * f84) + centerX3;
                    float sin2 = (f84 * ((float) Math.sin(radians2))) + centerY5;
                    paint9.setColor(-15658735);
                    canvas3.drawCircle(cos2, sin2, 9.5f * f82, paint9);
                    paint9.setColor(i18);
                    canvas3.drawCircle(cos2, sin2, f82 * 7.5f, paint9);
                    return;
                }
                if (i19 == 2) {
                    xtqz4lzi.hwGIq43(canvas, "Scale (%)", xtqz4lzi.DPcYq08IPM(2), xtqz4lzi.iAaOLnv(2), i18);
                    float Ads_f90 = xtqz4lzi.VjuiSz15;
                    float f91 = Ads_f90 * 26.0f;
                    RectF rectF15 = xtqz4lzi.ZpsnwqfzIQ;
                    float centerY7 = rectF15.centerY() - (f91 * f16);
                    float f92 = 5.0f * Ads_f90;
                    float PQeTSVc3 = xtqz4lzi.PQeTSVc(canvas, rectF15.right, centerY7, f91, "reset_scale") - f92;
                    float f93 = centerY7 + f91;
                    RectF rectF16 = new RectF(PQeTSVc3 - (28.0f * Ads_f90), centerY7, PQeTSVc3, f93);
                    xtqz4lzi.J0iYPhGf3.add(new HZD3m9G8("scale_link", new RectF(rectF16)));
                    Paint paint11 = xtqz4lzi.ukVmpxg;
                    paint11.setColor(xtqz4lzi.gF9zmS4 ? -14935012 : -15461356);
                    float f94 = Ads_f90 * f17;
                    canvas.drawRoundRect(rectF16, f94, f94, paint11);
                    Paint paint12 = xtqz4lzi.CRPwd23C;
                    paint12.setColor(xtqz4lzi.gF9zmS4 ? i18 : -13487566);
                    paint12.setStrokeWidth(0.95f * Ads_f90);
                    canvas.drawRoundRect(rectF16, f94, f94, paint12);
                    float centerX4 = rectF16.centerX();
                    float centerY8 = rectF16.centerY();
                    paint12.setColor(xtqz4lzi.gF9zmS4 ? i18 : -8750470);
                    paint12.setStrokeWidth(Ads_f90 * 1.3f);
                    float f95 = 4.3f * Ads_f90;
                    float f96 = Ads_f90 * 2.4f;
                    float f97 = Ads_f90 * 1.0f;
                    float f98 = centerY8 - f96;
                    float f99 = centerY8 + f96;
                    canvas.drawRoundRect(new RectF((centerX4 - f95) - f97, f98, f97 + centerX4, f99), f96, f96, paint12);
                    canvas.drawRoundRect(new RectF(centerX4 - f97, f98, centerX4 + f95 + f97, f99), f96, f96, paint12);
                    if (!xtqz4lzi.gF9zmS4) {
                        paint12.setColor(-15461356);
                        paint12.setStrokeWidth(2.6f * Ads_f90);
                        float f100 = Ads_f90 * 4.0f;
                        float f101 = centerX4 - f100;
                        float f102 = f100 + centerY8;
                        float f103 = f100 + centerX4;
                        float f104 = centerY8 - f100;
                        canvas.drawLine(f101, f102, f103, f104, paint12);
                        paint12.setColor(-7829368);
                        paint12.setStrokeWidth(Ads_f90 * 1.2f);
                        canvas.drawLine(f101, f102, f103, f104, paint12);
                    }
                    float f105 = rectF16.left - f92;
                    if (xtqz4lzi.gF9zmS4) {
                        xtqz4lzi = xtqz4lzi;
                        i5 = i18;
                    } else {
                        float f106 = Ads_f90 * 42.0f;
                        float f107 = Ads_f90 * 4.0f;
                        RectF rectF17 = new RectF(f105 - f106, centerY7, f105, f93);
                        String valueOf4 = String.valueOf(xtqz4lzi.be1UVu8);
                        boolean z8 = xtqz4lzi.bt1LRXd93 == 1;
                        boolean contains3 = xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.SCALE_Y);
                        boolean contains4 = xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.SCALE_Y);
                        i5 = i18;
                        xtqz4lzi = xtqz4lzi;
                        xtqz4lzi.IIZXRTC(canvas, rectF17, valueOf4, "Y", z8, i5, "scale_y", contains3, contains4);
                        float f108 = f105 - (f107 + f106);
                        xtqz4lzi.IIZXRTC(canvas, new RectF(f108 - f106, centerY7, f108, f93), String.valueOf(xtqz4lzi.IIZXRTC), "X", xtqz4lzi.bt1LRXd93 == 0, i5, "scale_x", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.SCALE_X), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.SCALE_X));
                    }
                    boolean z9 = xtqz4lzi.gF9zmS4;
                    float f109 = xtqz4lzi.VjuiSz15;
                    RectF rectF18 = xtqz4lzi.pxhsHnMlN;
                    if (z9) {
                        int i28 = xtqz4lzi.IIZXRTC;
                        xtqz4lzi.be1UVu8(canvas, rectF18, i28, TimelineKeyframeEngine.ezDzCv6, 2000.0f, 2, 10, f109 * 3.2f, String.valueOf(i28), "", i5, i14, true, "scale_x", false, false);
                    } else {
                        float f110 = f109 * f17;
                        float height2 = (rectF18.height() - f110) * f16;
                        float f111 = rectF18.left;
                        float f112 = rectF18.top;
                        RectF rectF19 = new RectF(f111, f112, rectF18.right, height2 + f112);
                        RectF rectF20 = new RectF(rectF18.left, rectF19.bottom + f110, rectF18.right, rectF18.bottom);
                        int i29 = xtqz4lzi.IIZXRTC;
                        float f113 = f109 * 3.2f;
                        int i30 = i5;
                        xtqz4lzi.be1UVu8(canvas, rectF19, i29, TimelineKeyframeEngine.ezDzCv6, 2000.0f, 2, 10, f113, String.valueOf(i29), "X", i30, i14, xtqz4lzi.bt1LRXd93 == 0, "scale_x", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.SCALE_X), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.SCALE_X));
                        int i31 = xtqz4lzi.be1UVu8;
                        xtqz4lzi.be1UVu8(canvas, rectF20, i31, TimelineKeyframeEngine.ezDzCv6, 2000.0f, 2, 10, f113, String.valueOf(i31), "Y", i30, i14, xtqz4lzi.bt1LRXd93 == 1, "scale_y", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.SCALE_Y), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.SCALE_Y));
                    }
                } else if (i19 == 3) {
                    xtqz4lzi.hwGIq43(canvas2, "Opacity (%)", xtqz4lzi.b41aE3Xw6x.contains(PiPCnBQ.OPACITY), xtqz4lzi.rGbTXx59A.contains(PiPCnBQ.OPACITY), i18);
                    float f114 = xtqz4lzi.VjuiSz15 * 26.0f;
                    RectF rectF21 = xtqz4lzi.ZpsnwqfzIQ;
                    xtqz4lzi.PQeTSVc(canvas, rectF21.right, rectF21.centerY() - (f114 * f16), f114, "reset_opacity");
                    float gF9zmS43 = MLInfer_YEM40JkT.gF9zmS4(xtqz4lzi.TmbWSdE * 100.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f);
                    xtqz4lzi.be1UVu8(canvas, xtqz4lzi.pxhsHnMlN, gF9zmS43, TimelineKeyframeEngine.ezDzCv6, 100.0f, 2, 10, xtqz4lzi.VjuiSz15 * 4.2f, String.valueOf(SpeIa36AK.DPcYq08IPM(gF9zmS43)), "", i18, i14, true, "opacity_val", false, false);
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        RectF rectF = this.pxhsHnMlN;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i = this.C2fDXoB;
                    if (i != 0) {
                        float f = x - this.fm68OOAe1o;
                        float f2 = y - this.qjRIv9HEUI;
                        this.fm68OOAe1o = x;
                        this.qjRIv9HEUI = y;
                        this.O8Gs9kc = x;
                        this.emFvAWc = y;
                        float f3 = this.VjuiSz15;
                        switch (i) {
                            case 1:
                                float f4 = 2.0f / f3;
                                float f5 = (f * f4) + this.zGL562u6Vu;
                                this.zGL562u6Vu = f5;
                                this.u9pA8XbcEc = (f2 * f4) + this.u9pA8XbcEc;
                                int UHRdfFZU = MLInfer_YEM40JkT.UHRdfFZU(SpeIa36AK.DPcYq08IPM(f5) + this.jqjrZGi, -20000, 20000);
                                int UHRdfFZU2 = MLInfer_YEM40JkT.UHRdfFZU(SpeIa36AK.DPcYq08IPM(this.u9pA8XbcEc) + this.Eifnlv2n9, -20000, 20000);
                                if (UHRdfFZU != this.GKq38MfC) {
                                    this.GKq38MfC = UHRdfFZU;
                                    dLG4I dlg4i = this.iAaOLnv;
                                    if (dlg4i != null) {
                                        dlg4i.invoke(Integer.valueOf(UHRdfFZU));
                                    }
                                }
                                if (UHRdfFZU2 != this.c3kDDFvK3) {
                                    this.c3kDDFvK3 = UHRdfFZU2;
                                    dLG4I dlg4i2 = this.DPcYq08IPM;
                                    if (dlg4i2 != null) {
                                        dlg4i2.invoke(Integer.valueOf(UHRdfFZU2));
                                        break;
                                    }
                                }
                                break;
                            case 2:
                                float f6 = this.QPThTOw6sp - ((f * 1.45f) / (f3 * 0.85f));
                                this.QPThTOw6sp = f6;
                                int UHRdfFZU3 = MLInfer_YEM40JkT.UHRdfFZU(SpeIa36AK.DPcYq08IPM(f6), -20000, 20000);
                                if (UHRdfFZU3 != this.sJLpDVHI) {
                                    this.sJLpDVHI = UHRdfFZU3;
                                    dLG4I dlg4i3 = this.KFWzVXZUa;
                                    if (dlg4i3 != null) {
                                        dlg4i3.invoke(Integer.valueOf(UHRdfFZU3));
                                        break;
                                    }
                                }
                                break;
                            case 3:
                                float degrees = (float) Math.toDegrees(Math.atan2(y - rectF.centerY(), x - rectF.centerX()));
                                float UI_f7 = degrees - this.ppBVQ9981p;
                                while (UI_f7 > 180.0f) {
                                    UI_f7 -= 360.0f;
                                }
                                while (UI_f7 < -180.0f) {
                                    UI_f7 += 360.0f;
                                }
                                this.ppBVQ9981p = degrees;
                                float gF9zmS4 = MLInfer_YEM40JkT.gF9zmS4(this.eOEaPtZyqZ + UI_f7, -3600.0f, 3600.0f);
                                this.eOEaPtZyqZ = gF9zmS4;
                                int DPcYq08IPM = SpeIa36AK.DPcYq08IPM(gF9zmS4);
                                int round = Math.round(DPcYq08IPM / 90.0f);
                                if (round != this.miqxwOzS0 && Math.abs(DPcYq08IPM - (round * 90)) <= 2) {
                                    this.miqxwOzS0 = round;
                                    performHapticFeedback(4);
                                }
                                if (DPcYq08IPM != sJLpDVHI()) {
                                    w0KhwPmH4(DPcYq08IPM);
                                    break;
                                }
                                break;
                            case 4:
                                float gF9zmS42 = MLInfer_YEM40JkT.gF9zmS4(this.QPThTOw6sp - ((f * 1.55f) / (f3 * 3.2f)), TimelineKeyframeEngine.ezDzCv6, 2000.0f);
                                this.QPThTOw6sp = gF9zmS42;
                                int DPcYq08IPM2 = SpeIa36AK.DPcYq08IPM(gF9zmS42);
                                if ((DPcYq08IPM2 == 0 || DPcYq08IPM2 == 100) && this.BOGDUI4 != DPcYq08IPM2) {
                                    this.BOGDUI4 = DPcYq08IPM2;
                                    performHapticFeedback(4);
                                } else if (DPcYq08IPM2 != 0 && DPcYq08IPM2 != 100) {
                                    this.BOGDUI4 = Integer.MIN_VALUE;
                                }
                                if (DPcYq08IPM2 != this.IIZXRTC) {
                                    this.IIZXRTC = DPcYq08IPM2;
                                    dLG4I dlg4i4 = this.OoSFfuaRsz;
                                    if (dlg4i4 != null) {
                                        dlg4i4.invoke(Integer.valueOf(DPcYq08IPM2));
                                        break;
                                    }
                                }
                                break;
                            case 5:
                                float gF9zmS43 = MLInfer_YEM40JkT.gF9zmS4(this.QPThTOw6sp - ((f * 1.55f) / (f3 * 3.2f)), TimelineKeyframeEngine.ezDzCv6, 2000.0f);
                                this.QPThTOw6sp = gF9zmS43;
                                int DPcYq08IPM3 = SpeIa36AK.DPcYq08IPM(gF9zmS43);
                                if ((DPcYq08IPM3 == 0 || DPcYq08IPM3 == 100) && this.BOGDUI4 != DPcYq08IPM3) {
                                    this.BOGDUI4 = DPcYq08IPM3;
                                    performHapticFeedback(4);
                                } else if (DPcYq08IPM3 != 0 && DPcYq08IPM3 != 100) {
                                    this.BOGDUI4 = Integer.MIN_VALUE;
                                }
                                if (DPcYq08IPM3 != this.be1UVu8) {
                                    this.be1UVu8 = DPcYq08IPM3;
                                    dLG4I dlg4i5 = this.oS1pctgTVU;
                                    if (dlg4i5 != null) {
                                        dlg4i5.invoke(Integer.valueOf(DPcYq08IPM3));
                                        break;
                                    }
                                }
                                break;
                            case 6:
                                float gF9zmS44 = MLInfer_YEM40JkT.gF9zmS4(this.QPThTOw6sp - ((f * 1.5f) / (f3 * 4.2f)), TimelineKeyframeEngine.ezDzCv6, 100.0f);
                                this.QPThTOw6sp = gF9zmS44;
                                int UHRdfFZU4 = MLInfer_YEM40JkT.UHRdfFZU(SpeIa36AK.DPcYq08IPM(gF9zmS44), 0, 100);
                                if ((UHRdfFZU4 == 0 || UHRdfFZU4 == 100) && this.BOGDUI4 != UHRdfFZU4) {
                                    this.BOGDUI4 = UHRdfFZU4;
                                    performHapticFeedback(4);
                                } else if (1 <= UHRdfFZU4 && UHRdfFZU4 < 100) {
                                    this.BOGDUI4 = Integer.MIN_VALUE;
                                }
                                float f8 = UHRdfFZU4 / 100.0f;
                                if (Math.abs(f8 - this.TmbWSdE) >= 0.005f) {
                                    this.TmbWSdE = f8;
                                    dLG4I dlg4i6 = this.G6qHT2S;
                                    if (dlg4i6 != null) {
                                        dlg4i6.invoke(Float.valueOf(f8));
                                        break;
                                    }
                                }
                                break;
                        }
                        invalidate();
                        return true;
                    }
                } else if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
            }
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            this.C2fDXoB = 0;
            invalidate();
            return true;
        }
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(true);
        }
        this.fm68OOAe1o = x;
        this.qjRIv9HEUI = y;
        this.zGL562u6Vu = TimelineKeyframeEngine.ezDzCv6;
        this.u9pA8XbcEc = TimelineKeyframeEngine.ezDzCv6;
        this.O8Gs9kc = x;
        this.emFvAWc = y;
        this.C2fDXoB = 0;
        this.BOGDUI4 = Integer.MIN_VALUE;
        int i2 = this.CGCJaHsiIM ? 2 : 4;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                ArrayList arrayList = this.J0iYPhGf3;
                int size = arrayList.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        HZD3m9G8 hZD3m9G8 = (HZD3m9G8) obj;
                        if (hZD3m9G8.GNJJJSAf.contains(x, y)) {
                            performHapticFeedback(4);
                            String str = hZD3m9G8.VjuiSz15;
                            switch (str.hashCode()) {
                                case -1917842020:
                                    if (str.equals("rot_dial_center")) {
                                        int i5 = this.Zzys6L4;
                                        final int i6 = 6;
                                        TmbWSdE(i5 != 1 ? i5 != 2 ? "Rotation (°)" : "Rotation Y (°)" : "Rotation X (°)", String.valueOf(sJLpDVHI()), -3600, 3600, new Dvt01usk(this) { // from class: zcYJVBFk
                                            public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                            {
                                                this.GNJJJSAf = this;
                                            }

                                            @Override // defpackage.Dvt01usk
                                            public final void VjuiSz15(Integer num) {
                                                int i7 = i6;
                                                int intValue = num.intValue();
                                                switch (i7) {
                                                    case 0:
                                                        Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 1:
                                                        Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 2:
                                                        Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 3:
                                                        Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                        xtqz4lzi.w0KhwPmH4(intValue);
                                                        xtqz4lzi.invalidate();
                                                        break;
                                                    case 4:
                                                        Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                        xtqz4lzi2.w0KhwPmH4(intValue);
                                                        xtqz4lzi2.invalidate();
                                                        break;
                                                    case 5:
                                                        Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                        xtqz4lzi3.w0KhwPmH4(intValue);
                                                        xtqz4lzi3.invalidate();
                                                        break;
                                                    case 6:
                                                        Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                        xtqz4lzi4.w0KhwPmH4(intValue);
                                                        xtqz4lzi4.invalidate();
                                                        break;
                                                    case 7:
                                                        Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 8:
                                                        Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                        break;
                                                    default:
                                                        Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                        break;
                                                }
                                            }
                                        });
                                        return true;
                                    }
                                    break;
                                case -430435750:
                                    if (str.equals("reset_scale")) {
                                        this.IIZXRTC = 100;
                                        dLG4I dlg4i7 = this.OoSFfuaRsz;
                                        if (dlg4i7 != null) {
                                            dlg4i7.invoke(100);
                                        }
                                        if (!this.gF9zmS4) {
                                            this.be1UVu8 = 100;
                                            dLG4I dlg4i8 = this.oS1pctgTVU;
                                            if (dlg4i8 != null) {
                                                dlg4i8.invoke(100);
                                            }
                                        }
                                        invalidate();
                                        return true;
                                    }
                                    break;
                                case -215024357:
                                    if (str.equals("reset_opacity")) {
                                        this.TmbWSdE = 1.0f;
                                        dLG4I dlg4i9 = this.G6qHT2S;
                                        if (dlg4i9 != null) {
                                            dlg4i9.invoke(Float.valueOf(1.0f));
                                        }
                                        invalidate();
                                        return true;
                                    }
                                    break;
                                case 106854733:
                                    if (str.equals("pos_x")) {
                                        if (this.oNyrbkj3mb) {
                                            this.oNyrbkj3mb = false;
                                            rebHBOT7M(PiPCnBQ.POSITION_X);
                                            invalidate();
                                            return true;
                                        }
                                        rebHBOT7M(PiPCnBQ.POSITION_X);
                                        final int i7 = 0;
                                        TmbWSdE("Position X", String.valueOf(this.GKq38MfC), -20000, 20000, new Dvt01usk(this) { // from class: zcYJVBFk
                                            public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                            {
                                                this.GNJJJSAf = this;
                                            }

                                            @Override // defpackage.Dvt01usk
                                            public final void VjuiSz15(Integer num) {
                                                int i72 = i7;
                                                int intValue = num.intValue();
                                                switch (i72) {
                                                    case 0:
                                                        Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 1:
                                                        Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 2:
                                                        Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 3:
                                                        Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                        xtqz4lzi.w0KhwPmH4(intValue);
                                                        xtqz4lzi.invalidate();
                                                        break;
                                                    case 4:
                                                        Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                        xtqz4lzi2.w0KhwPmH4(intValue);
                                                        xtqz4lzi2.invalidate();
                                                        break;
                                                    case 5:
                                                        Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                        xtqz4lzi3.w0KhwPmH4(intValue);
                                                        xtqz4lzi3.invalidate();
                                                        break;
                                                    case 6:
                                                        Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                        xtqz4lzi4.w0KhwPmH4(intValue);
                                                        xtqz4lzi4.invalidate();
                                                        break;
                                                    case 7:
                                                        Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 8:
                                                        Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                        break;
                                                    default:
                                                        Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                        break;
                                                }
                                            }
                                        });
                                        return true;
                                    }
                                    break;
                                case 106854734:
                                    if (str.equals("pos_y")) {
                                        if (this.oNyrbkj3mb) {
                                            this.oNyrbkj3mb = false;
                                            rebHBOT7M(PiPCnBQ.POSITION_Y);
                                            invalidate();
                                            return true;
                                        }
                                        rebHBOT7M(PiPCnBQ.POSITION_Y);
                                        final int Ads_i8 = 1;
                                        TmbWSdE("Position Y", String.valueOf(this.c3kDDFvK3), -20000, 20000, new Dvt01usk(this) { // from class: zcYJVBFk
                                            public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                            {
                                                this.GNJJJSAf = this;
                                            }

                                            @Override // defpackage.Dvt01usk
                                            public final void VjuiSz15(Integer num) {
                                                int i72 = Ads_i8;
                                                int intValue = num.intValue();
                                                switch (i72) {
                                                    case 0:
                                                        Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 1:
                                                        Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 2:
                                                        Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 3:
                                                        Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                        xtqz4lzi.w0KhwPmH4(intValue);
                                                        xtqz4lzi.invalidate();
                                                        break;
                                                    case 4:
                                                        Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                        xtqz4lzi2.w0KhwPmH4(intValue);
                                                        xtqz4lzi2.invalidate();
                                                        break;
                                                    case 5:
                                                        Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                        xtqz4lzi3.w0KhwPmH4(intValue);
                                                        xtqz4lzi3.invalidate();
                                                        break;
                                                    case 6:
                                                        Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                        xtqz4lzi4.w0KhwPmH4(intValue);
                                                        xtqz4lzi4.invalidate();
                                                        break;
                                                    case 7:
                                                        Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 8:
                                                        Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                        break;
                                                    default:
                                                        Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                        break;
                                                }
                                            }
                                        });
                                        return true;
                                    }
                                    break;
                                case 106854735:
                                    if (str.equals("pos_z")) {
                                        if (this.oNyrbkj3mb) {
                                            final int UI_i9 = 2;
                                            TmbWSdE("Position Z", String.valueOf(this.sJLpDVHI), -20000, 20000, new Dvt01usk(this) { // from class: zcYJVBFk
                                                public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                                {
                                                    this.GNJJJSAf = this;
                                                }

                                                @Override // defpackage.Dvt01usk
                                                public final void VjuiSz15(Integer num) {
                                                    int i72 = UI_i9;
                                                    int intValue = num.intValue();
                                                    switch (i72) {
                                                        case 0:
                                                            Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 1:
                                                            Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 2:
                                                            Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 3:
                                                            Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                            xtqz4lzi.w0KhwPmH4(intValue);
                                                            xtqz4lzi.invalidate();
                                                            break;
                                                        case 4:
                                                            Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                            xtqz4lzi2.w0KhwPmH4(intValue);
                                                            xtqz4lzi2.invalidate();
                                                            break;
                                                        case 5:
                                                            Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                            xtqz4lzi3.w0KhwPmH4(intValue);
                                                            xtqz4lzi3.invalidate();
                                                            break;
                                                        case 6:
                                                            Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                            xtqz4lzi4.w0KhwPmH4(intValue);
                                                            xtqz4lzi4.invalidate();
                                                            break;
                                                        case 7:
                                                            Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 8:
                                                            Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                            break;
                                                        default:
                                                            Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                            break;
                                                    }
                                                }
                                            });
                                            return true;
                                        }
                                        this.oNyrbkj3mb = true;
                                        rebHBOT7M(PiPCnBQ.POSITION_Z);
                                        invalidate();
                                        return true;
                                    }
                                    break;
                                case 108702736:
                                    if (str.equals("rot_x")) {
                                        if (this.Zzys6L4 == 1) {
                                            final int i10 = 4;
                                            TmbWSdE("Rotation X (°)", String.valueOf(this.hwGIq43), -3600, 3600, new Dvt01usk(this) { // from class: zcYJVBFk
                                                public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                                {
                                                    this.GNJJJSAf = this;
                                                }

                                                @Override // defpackage.Dvt01usk
                                                public final void VjuiSz15(Integer num) {
                                                    int i72 = i10;
                                                    int intValue = num.intValue();
                                                    switch (i72) {
                                                        case 0:
                                                            Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 1:
                                                            Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 2:
                                                            Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 3:
                                                            Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                            xtqz4lzi.w0KhwPmH4(intValue);
                                                            xtqz4lzi.invalidate();
                                                            break;
                                                        case 4:
                                                            Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                            xtqz4lzi2.w0KhwPmH4(intValue);
                                                            xtqz4lzi2.invalidate();
                                                            break;
                                                        case 5:
                                                            Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                            xtqz4lzi3.w0KhwPmH4(intValue);
                                                            xtqz4lzi3.invalidate();
                                                            break;
                                                        case 6:
                                                            Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                            xtqz4lzi4.w0KhwPmH4(intValue);
                                                            xtqz4lzi4.invalidate();
                                                            break;
                                                        case 7:
                                                            Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 8:
                                                            Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                            break;
                                                        default:
                                                            Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                            break;
                                                    }
                                                }
                                            });
                                            return true;
                                        }
                                        this.Zzys6L4 = 1;
                                        rebHBOT7M(PiPCnBQ.ROTATION_X);
                                        invalidate();
                                        return true;
                                    }
                                    break;
                                case 108702737:
                                    if (str.equals("rot_y")) {
                                        if (this.Zzys6L4 == 2) {
                                            final int i11 = 5;
                                            TmbWSdE("Rotation Y (°)", String.valueOf(this.w0KhwPmH4), -3600, 3600, new Dvt01usk(this) { // from class: zcYJVBFk
                                                public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                                {
                                                    this.GNJJJSAf = this;
                                                }

                                                @Override // defpackage.Dvt01usk
                                                public final void VjuiSz15(Integer num) {
                                                    int i72 = i11;
                                                    int intValue = num.intValue();
                                                    switch (i72) {
                                                        case 0:
                                                            Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 1:
                                                            Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 2:
                                                            Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 3:
                                                            Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                            xtqz4lzi.w0KhwPmH4(intValue);
                                                            xtqz4lzi.invalidate();
                                                            break;
                                                        case 4:
                                                            Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                            xtqz4lzi2.w0KhwPmH4(intValue);
                                                            xtqz4lzi2.invalidate();
                                                            break;
                                                        case 5:
                                                            Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                            xtqz4lzi3.w0KhwPmH4(intValue);
                                                            xtqz4lzi3.invalidate();
                                                            break;
                                                        case 6:
                                                            Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                            xtqz4lzi4.w0KhwPmH4(intValue);
                                                            xtqz4lzi4.invalidate();
                                                            break;
                                                        case 7:
                                                            Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 8:
                                                            Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                            break;
                                                        default:
                                                            Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                            break;
                                                    }
                                                }
                                            });
                                            return true;
                                        }
                                        this.Zzys6L4 = 2;
                                        rebHBOT7M(PiPCnBQ.ROTATION_Y);
                                        invalidate();
                                        return true;
                                    }
                                    break;
                                case 108702738:
                                    if (str.equals("rot_z")) {
                                        if (this.Zzys6L4 == 0) {
                                            final int i12 = 3;
                                            TmbWSdE("Rotation Z (°)", String.valueOf(this.PQeTSVc), -3600, 3600, new Dvt01usk(this) { // from class: zcYJVBFk
                                                public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                                {
                                                    this.GNJJJSAf = this;
                                                }

                                                @Override // defpackage.Dvt01usk
                                                public final void VjuiSz15(Integer num) {
                                                    int i72 = i12;
                                                    int intValue = num.intValue();
                                                    switch (i72) {
                                                        case 0:
                                                            Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 1:
                                                            Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 2:
                                                            Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 3:
                                                            Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                            xtqz4lzi.w0KhwPmH4(intValue);
                                                            xtqz4lzi.invalidate();
                                                            break;
                                                        case 4:
                                                            Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                            xtqz4lzi2.w0KhwPmH4(intValue);
                                                            xtqz4lzi2.invalidate();
                                                            break;
                                                        case 5:
                                                            Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                            xtqz4lzi3.w0KhwPmH4(intValue);
                                                            xtqz4lzi3.invalidate();
                                                            break;
                                                        case 6:
                                                            Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                            xtqz4lzi4.w0KhwPmH4(intValue);
                                                            xtqz4lzi4.invalidate();
                                                            break;
                                                        case 7:
                                                            Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 8:
                                                            Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                            break;
                                                        default:
                                                            Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                            break;
                                                    }
                                                }
                                            });
                                            return true;
                                        }
                                        this.Zzys6L4 = 0;
                                        rebHBOT7M(PiPCnBQ.ROTATION);
                                        invalidate();
                                        return true;
                                    }
                                    break;
                                case 1216606445:
                                    if (str.equals("opacity_val")) {
                                        final int i13 = 9;
                                        TmbWSdE("Opacity (%)", String.valueOf(MLInfer_YEM40JkT.UHRdfFZU(SpeIa36AK.DPcYq08IPM(this.TmbWSdE * 100.0f), 0, 100)), 0, 100, new Dvt01usk(this) { // from class: zcYJVBFk
                                            public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                            {
                                                this.GNJJJSAf = this;
                                            }

                                            @Override // defpackage.Dvt01usk
                                            public final void VjuiSz15(Integer num) {
                                                int i72 = i13;
                                                int intValue = num.intValue();
                                                switch (i72) {
                                                    case 0:
                                                        Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 1:
                                                        Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 2:
                                                        Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 3:
                                                        Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                        xtqz4lzi.w0KhwPmH4(intValue);
                                                        xtqz4lzi.invalidate();
                                                        break;
                                                    case 4:
                                                        Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                        xtqz4lzi2.w0KhwPmH4(intValue);
                                                        xtqz4lzi2.invalidate();
                                                        break;
                                                    case 5:
                                                        Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                        xtqz4lzi3.w0KhwPmH4(intValue);
                                                        xtqz4lzi3.invalidate();
                                                        break;
                                                    case 6:
                                                        Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                        xtqz4lzi4.w0KhwPmH4(intValue);
                                                        xtqz4lzi4.invalidate();
                                                        break;
                                                    case 7:
                                                        Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 8:
                                                        Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                        break;
                                                    default:
                                                        Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                        break;
                                                }
                                            }
                                        });
                                        return true;
                                    }
                                    break;
                                case 1910893251:
                                    if (str.equals("scale_x")) {
                                        if (this.gF9zmS4 || this.bt1LRXd93 == 0) {
                                            rebHBOT7M(PiPCnBQ.SCALE_X);
                                            final int i14 = 7;
                                            TmbWSdE(this.gF9zmS4 ? "Scale (%)" : "Scale X (%)", String.valueOf(this.IIZXRTC), 0, 2000, new Dvt01usk(this) { // from class: zcYJVBFk
                                                public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                                {
                                                    this.GNJJJSAf = this;
                                                }

                                                @Override // defpackage.Dvt01usk
                                                public final void VjuiSz15(Integer num) {
                                                    int i72 = i14;
                                                    int intValue = num.intValue();
                                                    switch (i72) {
                                                        case 0:
                                                            Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 1:
                                                            Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 2:
                                                            Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 3:
                                                            Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                            xtqz4lzi.w0KhwPmH4(intValue);
                                                            xtqz4lzi.invalidate();
                                                            break;
                                                        case 4:
                                                            Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                            xtqz4lzi2.w0KhwPmH4(intValue);
                                                            xtqz4lzi2.invalidate();
                                                            break;
                                                        case 5:
                                                            Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                            xtqz4lzi3.w0KhwPmH4(intValue);
                                                            xtqz4lzi3.invalidate();
                                                            break;
                                                        case 6:
                                                            Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                            xtqz4lzi4.w0KhwPmH4(intValue);
                                                            xtqz4lzi4.invalidate();
                                                            break;
                                                        case 7:
                                                            Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                            break;
                                                        case 8:
                                                            Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                            break;
                                                        default:
                                                            Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                            break;
                                                    }
                                                }
                                            });
                                            return true;
                                        }
                                        this.bt1LRXd93 = 0;
                                        rebHBOT7M(PiPCnBQ.SCALE_X);
                                        invalidate();
                                        return true;
                                    }
                                    break;
                                case 1910893252:
                                    if (str.equals("scale_y")) {
                                        if (this.bt1LRXd93 != 1) {
                                            this.bt1LRXd93 = 1;
                                            rebHBOT7M(PiPCnBQ.SCALE_Y);
                                            invalidate();
                                            return true;
                                        }
                                        rebHBOT7M(PiPCnBQ.SCALE_Y);
                                        final int i15 = 8;
                                        TmbWSdE("Scale Y (%)", String.valueOf(this.be1UVu8), 0, 2000, new Dvt01usk(this) { // from class: zcYJVBFk
                                            public final /* synthetic */ Graphics_xTQz4LZi GNJJJSAf;

                                            {
                                                this.GNJJJSAf = this;
                                            }

                                            @Override // defpackage.Dvt01usk
                                            public final void VjuiSz15(Integer num) {
                                                int i72 = i15;
                                                int intValue = num.intValue();
                                                switch (i72) {
                                                    case 0:
                                                        Graphics_xTQz4LZi.GKq38MfC(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 1:
                                                        Graphics_xTQz4LZi.gF9zmS4(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 2:
                                                        Graphics_xTQz4LZi.VjuiSz15(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 3:
                                                        Graphics_xTQz4LZi xtqz4lzi = this.GNJJJSAf;
                                                        xtqz4lzi.w0KhwPmH4(intValue);
                                                        xtqz4lzi.invalidate();
                                                        break;
                                                    case 4:
                                                        Graphics_xTQz4LZi xtqz4lzi2 = this.GNJJJSAf;
                                                        xtqz4lzi2.w0KhwPmH4(intValue);
                                                        xtqz4lzi2.invalidate();
                                                        break;
                                                    case 5:
                                                        Graphics_xTQz4LZi xtqz4lzi3 = this.GNJJJSAf;
                                                        xtqz4lzi3.w0KhwPmH4(intValue);
                                                        xtqz4lzi3.invalidate();
                                                        break;
                                                    case 6:
                                                        Graphics_xTQz4LZi xtqz4lzi4 = this.GNJJJSAf;
                                                        xtqz4lzi4.w0KhwPmH4(intValue);
                                                        xtqz4lzi4.invalidate();
                                                        break;
                                                    case 7:
                                                        Graphics_xTQz4LZi.GNJJJSAf(this.GNJJJSAf, intValue);
                                                        break;
                                                    case 8:
                                                        Graphics_xTQz4LZi.CGCJaHsiIM(this.GNJJJSAf, intValue);
                                                        break;
                                                    default:
                                                        Graphics_xTQz4LZi.UHRdfFZU(this.GNJJJSAf, intValue);
                                                        break;
                                                }
                                            }
                                        });
                                        return true;
                                    }
                                    break;
                                case 1924046287:
                                    if (str.equals("scale_link")) {
                                        try {
                                            OeH2scV0n oeH2scV0n = this.wMfnL4Ss;
                                            if (oeH2scV0n != null) {
                                                oeH2scV0n.f6rOkeW();
                                            }
                                        } catch (Throwable unused) {
                                        }
                                        invalidate();
                                        break;
                                    }
                                    break;
                                case 2024128356:
                                    if (str.equals("reset_pos")) {
                                        if (this.oNyrbkj3mb && this.GNJJJSAf) {
                                            this.sJLpDVHI = 0;
                                            dLG4I dlg4i10 = this.KFWzVXZUa;
                                            if (dlg4i10 != null) {
                                                dlg4i10.invoke(0);
                                            }
                                        } else {
                                            this.GKq38MfC = 0;
                                            this.c3kDDFvK3 = 0;
                                            dLG4I dlg4i11 = this.iAaOLnv;
                                            if (dlg4i11 != null) {
                                                dlg4i11.invoke(0);
                                            }
                                            dLG4I dlg4i12 = this.DPcYq08IPM;
                                            if (dlg4i12 != null) {
                                                dlg4i12.invoke(0);
                                            }
                                        }
                                        invalidate();
                                        return true;
                                    }
                                    break;
                                case 2024130279:
                                    if (str.equals("reset_rot")) {
                                        w0KhwPmH4(0);
                                        invalidate();
                                        return true;
                                    }
                                    break;
                            }
                        }
                    } else if (rectF.contains(x, y)) {
                        int i16 = this.f7PKgqLlb0;
                        if (i16 != 0) {
                            if (i16 == 1) {
                                this.C2fDXoB = 3;
                                this.ppBVQ9981p = (float) Math.toDegrees(Math.atan2(y - rectF.centerY(), x - rectF.centerX()));
                                float sJLpDVHI = sJLpDVHI();
                                this.eOEaPtZyqZ = sJLpDVHI;
                                this.miqxwOzS0 = Math.round(sJLpDVHI / 90.0f);
                            } else if (i16 != 2) {
                                if (i16 == 3) {
                                    this.C2fDXoB = 6;
                                    this.QPThTOw6sp = this.TmbWSdE * 100.0f;
                                    rebHBOT7M(PiPCnBQ.OPACITY);
                                }
                            } else if (this.gF9zmS4) {
                                this.C2fDXoB = 4;
                                this.bt1LRXd93 = 0;
                                this.QPThTOw6sp = this.IIZXRTC;
                                rebHBOT7M(PiPCnBQ.SCALE_X);
                            } else if (y <= rectF.centerY()) {
                                this.C2fDXoB = 4;
                                this.bt1LRXd93 = 0;
                                this.QPThTOw6sp = this.IIZXRTC;
                                rebHBOT7M(PiPCnBQ.SCALE_X);
                            } else {
                                this.C2fDXoB = 5;
                                this.bt1LRXd93 = 1;
                                this.QPThTOw6sp = this.be1UVu8;
                                rebHBOT7M(PiPCnBQ.SCALE_Y);
                            }
                        } else if (this.oNyrbkj3mb && this.GNJJJSAf) {
                            this.C2fDXoB = 2;
                            this.QPThTOw6sp = this.sJLpDVHI;
                            rebHBOT7M(PiPCnBQ.POSITION_Z);
                        } else {
                            this.C2fDXoB = 1;
                            this.jqjrZGi = this.GKq38MfC;
                            this.Eifnlv2n9 = this.c3kDDFvK3;
                            rebHBOT7M(PiPCnBQ.POSITION_X);
                        }
                        invalidate();
                    }
                }
            } else if (!this.wZxlcMa[i3].contains(x, y)) {
                i3++;
            } else if (!this.CGCJaHsiIM || (i3 != 2 && i3 != 3)) {
                this.f7PKgqLlb0 = i3;
                performHapticFeedback(4);
                if (i3 == 0) {
                    rebHBOT7M((this.oNyrbkj3mb && this.GNJJJSAf) ? PiPCnBQ.POSITION_Z : PiPCnBQ.POSITION_X);
                } else if (i3 == 1) {
                    int i17 = this.Zzys6L4;
                    rebHBOT7M(i17 != 1 ? i17 != 2 ? PiPCnBQ.ROTATION : PiPCnBQ.ROTATION_Y : PiPCnBQ.ROTATION_X);
                } else if (i3 == 2) {
                    rebHBOT7M((this.gF9zmS4 || this.bt1LRXd93 != 1) ? PiPCnBQ.SCALE_X : PiPCnBQ.SCALE_Y);
                } else if (i3 == 3) {
                    rebHBOT7M(PiPCnBQ.OPACITY);
                }
                invalidate();
                return true;
            }
        }
        return true;
    }

    public final void rebHBOT7M(PiPCnBQ piPCnBQ) {
        this.UHRdfFZU = piPCnBQ;
        try {
            dLG4I dlg4i = this.rebHBOT7M;
            if (dlg4i != null) {
                dlg4i.invoke(piPCnBQ);
            }
        } catch (Throwable unused) {
        }
    }

    public final int sJLpDVHI() {
        int i = this.Zzys6L4;
        return i != 1 ? i != 2 ? this.PQeTSVc : this.w0KhwPmH4 : this.hwGIq43;
    }

    public final void w0KhwPmH4(int i) {
        int UHRdfFZU = MLInfer_YEM40JkT.UHRdfFZU(i, -3600, 3600);
        int i2 = this.Zzys6L4;
        if (i2 == 1) {
            this.hwGIq43 = UHRdfFZU;
            rebHBOT7M(PiPCnBQ.ROTATION_X);
            dLG4I dlg4i = this.RgszFzzQd;
            if (dlg4i != null) {
                dlg4i.invoke(Integer.valueOf(UHRdfFZU));
                return;
            }
            return;
        }
        if (i2 != 2) {
            this.PQeTSVc = UHRdfFZU;
            rebHBOT7M(PiPCnBQ.ROTATION);
            dLG4I dlg4i2 = this.UycxZ1sk;
            if (dlg4i2 != null) {
                dlg4i2.invoke(Integer.valueOf(UHRdfFZU));
                return;
            }
            return;
        }
        this.w0KhwPmH4 = UHRdfFZU;
        rebHBOT7M(PiPCnBQ.ROTATION_Y);
        dLG4I dlg4i3 = this.GEi5BTC;
        if (dlg4i3 != null) {
            dlg4i3.invoke(Integer.valueOf(UHRdfFZU));
        }
    }
}
