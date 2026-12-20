package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import com.alluka.keyflawx.ui.PickWhipManager;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.Token;

/* loaded from: classes3.dex */
public final class Graphics_G5cJYzR extends WPeoRG implements PncqM, S75vzb {
    public boolean CGCJaHsiIM;
    public boolean DPcYq08IPM;
    public float G6qHT2S;
    public float GEi5BTC;
    public boolean KFWzVXZUa;
    public String Pklcmu2;
    public float RgszFzzQd;
    public String UycxZ1sk;
    public float b41aE3Xw6x;
    public int oNyrbkj3mb;
    public String oS1pctgTVU;
    public float rGbTXx59A;
    public float VjuiSz15 = 3.0f;
    public float GNJJJSAf = 18.0f;
    public final RectF gF9zmS4 = new RectF();
    public final Path UHRdfFZU = new Path();
    public final Path GKq38MfC = new Path();
    public final Paint c3kDDFvK3 = new Paint(1);
    public final Paint sJLpDVHI = new Paint(1);
    public final Paint IIZXRTC = new Paint(1);
    public final Paint be1UVu8 = new Paint(1);
    public final Paint PQeTSVc = new Paint(1);
    public final Paint hwGIq43 = new Paint(1);
    public final Paint w0KhwPmH4 = new Paint(1);
    public final Paint TmbWSdE = new Paint(1);
    public final Paint rebHBOT7M = new Paint(1);
    public final Paint iAaOLnv = new Paint(1);
    public long OoSFfuaRsz = -1;
    public String wMfnL4Ss = "";
    public int f7PKgqLlb0 = 5;
    public final pmp0HN2J Zzys6L4 = new pmp0HN2J(this);

    public static void gF9zmS4(int i) {
        Window window;
        Activity GKq38MfC = UI_f3UpLYpsfx.GKq38MfC();
        View decorView = (GKq38MfC == null || (window = GKq38MfC.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            decorView.performHapticFeedback(i);
        }
    }

    public final void CGCJaHsiIM() {
        if (this.v1apS) {
            try {
                EffectDef_ZbzY8.O6GpiiET(this);
            } catch (Throwable unused) {
            }
        }
    }

    public final void GNJJJSAf() {
        if (this.CGCJaHsiIM) {
            return;
        }
        Activity GKq38MfC = UI_f3UpLYpsfx.GKq38MfC();
        DisplayMetrics displayMetrics = (GKq38MfC == null || GKq38MfC.getResources() == null) ? Resources.getSystem().getDisplayMetrics() : GKq38MfC.getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            f = 3.0f;
        }
        this.VjuiSz15 = f;
        this.GNJJJSAf = f * 3.5f;
        Paint paint = this.c3kDDFvK3;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.c3kDDFvK3;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        Paint paint3 = this.c3kDDFvK3;
        Paint.Join join = Paint.Join.ROUND;
        paint3.setStrokeJoin(join);
        this.sJLpDVHI.setStyle(style);
        this.sJLpDVHI.setStrokeCap(cap);
        this.sJLpDVHI.setStrokeJoin(join);
        this.IIZXRTC.setStyle(style);
        this.IIZXRTC.setStrokeCap(cap);
        this.IIZXRTC.setStrokeJoin(join);
        Paint paint4 = this.IIZXRTC;
        float f2 = this.VjuiSz15;
        paint4.setPathEffect(new DashPathEffect(new float[]{6.0f * f2, f2 * 4.0f}, TimelineKeyframeEngine.ezDzCv6));
        Paint paint5 = this.be1UVu8;
        Paint.Style style2 = Paint.Style.FILL;
        paint5.setStyle(style2);
        this.PQeTSVc.setStyle(style2);
        this.hwGIq43.setStyle(style);
        this.hwGIq43.setStrokeWidth(this.VjuiSz15 * 1.5f);
        this.w0KhwPmH4.setStyle(style);
        this.w0KhwPmH4.setStrokeWidth(this.VjuiSz15 * 1.25f);
        this.w0KhwPmH4.setStrokeCap(cap);
        this.w0KhwPmH4.setStrokeJoin(join);
        this.TmbWSdE.setStyle(style2);
        this.TmbWSdE.setColor(-267119592);
        this.rebHBOT7M.setStyle(style);
        this.rebHBOT7M.setStrokeWidth(this.VjuiSz15 * 1.15f);
        this.iAaOLnv.setColor(-1);
        this.iAaOLnv.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        this.iAaOLnv.setTextSize(TypedValue.applyDimension(2, 11.5f, displayMetrics));
        this.CGCJaHsiIM = true;
    }

    public final void UHRdfFZU(float f) {
        float f2 = PickWhipManager.G6qHT2S;
        float UHRdfFZU = PickWhipManager.UHRdfFZU();
        String str = this.Pklcmu2;
        int i = this.f7PKgqLlb0;
        float f3 = this.b41aE3Xw6x;
        String str2 = null;
        if (TimelineKeyframeEngine.ezDzCv6 <= f3 && f3 <= f) {
            ArrayList arrayList = new ArrayList(PickWhipManager.RgszFzzQd.values());
            int size = arrayList.size();
            float f4 = Float.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                cMSkgjPJ cmskgjpj = (cMSkgjPJ) arrayList.get(i2);
                if (cmskgjpj.GKq38MfC) {
                    float f5 = cmskgjpj.CGCJaHsiIM;
                    float f6 = cmskgjpj.UHRdfFZU;
                    float UI_f7 = (f5 - (UHRdfFZU - f6)) - f2;
                    float f8 = (cmskgjpj.gF9zmS4 - (UHRdfFZU - f6)) - f2;
                    if (f8 > TimelineKeyframeEngine.ezDzCv6 && UI_f7 < f) {
                        float Ads_f9 = this.b41aE3Xw6x;
                        if (UI_f7 <= Ads_f9 && Ads_f9 <= f8) {
                            float abs = Math.abs(Ads_f9 - ((UI_f7 + f8) * 0.5f));
                            if (abs < f4) {
                                str2 = cmskgjpj.VjuiSz15;
                                f4 = abs;
                            }
                        }
                    }
                }
            }
        }
        this.Pklcmu2 = str2;
        this.f7PKgqLlb0 = str2 != null ? PickWhipManager.f7PKgqLlb0(this.oS1pctgTVU, str2) : 5;
        if ((SpeIa36AK.GNJJJSAf(str, str2) && i == this.f7PKgqLlb0) || str2 == null) {
            return;
        }
        int i3 = this.f7PKgqLlb0;
        if (i3 == 0) {
            gF9zmS4(4);
        } else if (i3 == 2 || i3 == 3 || i3 == 4) {
            gF9zmS4(0);
        }
    }

    public final void VjuiSz15() {
        UI_jKZ8nzRQhB.VjuiSz15.removeCallbacks(this.Zzys6L4);
        this.DPcYq08IPM = false;
        this.KFWzVXZUa = false;
        this.OoSFfuaRsz = -1L;
        this.oS1pctgTVU = null;
        this.Pklcmu2 = null;
        this.oNyrbkj3mb = 0;
        PickWhipManager.UycxZ1sk(null);
        CGCJaHsiIM();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03e3  */
    @Override // defpackage.PncqM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void bZnQgG(T77YT68 t77yt68) {
        Canvas canvas;
        float f;
        float f2;
        String sJLpDVHI;
        float f3;
        float f4;
        float f5;
        boolean Ads_z;
        int i;
        String str;
        int i2;
        String str2;
        int i3;
        String str3;
        float f6;
        float UI_f7;
        t77yt68.whjgU();
        if (PickWhipManager.CGCJaHsiIM && PickWhipManager.hwGIq43()) {
            aj7olK rGxYDgGQl = t77yt68.krCyMP().rGxYDgGQl();
            Graphics_YU2hfiI yU2hfiI = rGxYDgGQl instanceof Graphics_YU2hfiI ? (Graphics_YU2hfiI) rGxYDgGQl : null;
            if (yU2hfiI == null || (canvas = yU2hfiI.f6rOkeW) == null) {
                return;
            }
            GNJJJSAf();
            long l844Z = t77yt68.l844Z();
            float intBitsToFloat = Float.intBitsToFloat((int) (l844Z >>> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (l844Z & 4294967295L));
            float f8 = TimelineKeyframeEngine.ezDzCv6;
            if (intBitsToFloat <= TimelineKeyframeEngine.ezDzCv6 || intBitsToFloat2 <= TimelineKeyframeEngine.ezDzCv6) {
                return;
            }
            this.rGbTXx59A = intBitsToFloat2;
            float IIZXRTC = PickWhipManager.IIZXRTC(intBitsToFloat2);
            if (IIZXRTC <= TimelineKeyframeEngine.ezDzCv6) {
                return;
            }
            float Ads_f9 = PickWhipManager.GEi5BTC;
            float f10 = PickWhipManager.G6qHT2S;
            float UHRdfFZU = PickWhipManager.UHRdfFZU();
            int save = canvas.save();
            canvas.clipRect(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, intBitsToFloat, IIZXRTC);
            ArrayList arrayList = new ArrayList(PickWhipManager.RgszFzzQd.values());
            if (!arrayList.isEmpty()) {
                int iAaOLnv = ThemeColorManager.iAaOLnv();
                this.w0KhwPmH4.setColor(ThemeColorManager.f7PKgqLlb0(iAaOLnv, Token.LOOP));
                this.be1UVu8.setColor(ThemeColorManager.f7PKgqLlb0(iAaOLnv, 204));
                float f11 = this.VjuiSz15;
                float f12 = 4.5f * f11;
                float f13 = f11 * 9.5f;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    cMSkgjPJ cmskgjpj = (cMSkgjPJ) arrayList.get(i4);
                    if (!cmskgjpj.GKq38MfC || (sJLpDVHI = PickWhipManager.sJLpDVHI(cmskgjpj.VjuiSz15)) == null || sJLpDVHI.length() == 0) {
                        f = f8;
                    } else {
                        f = f8;
                        cMSkgjPJ cmskgjpj2 = (cMSkgjPJ) PickWhipManager.RgszFzzQd.get(sJLpDVHI);
                        if (cmskgjpj2 != null && cmskgjpj2.GKq38MfC) {
                            float f14 = cmskgjpj.CGCJaHsiIM;
                            f2 = intBitsToFloat;
                            float f15 = cmskgjpj.UHRdfFZU;
                            float f16 = (((cmskgjpj.gF9zmS4 - (UHRdfFZU - f15)) + (f14 - (UHRdfFZU - f15))) * 0.5f) - f10;
                            float f17 = cmskgjpj2.CGCJaHsiIM;
                            float f18 = cmskgjpj2.UHRdfFZU;
                            float f19 = (((cmskgjpj2.gF9zmS4 - (UHRdfFZU - f18)) + (f17 - (UHRdfFZU - f18))) * 0.5f) - f10;
                            if (Math.max(f16, f19) >= f && Math.min(f16, f19) <= IIZXRTC) {
                                this.GKq38MfC.reset();
                                this.GKq38MfC.moveTo(f13, f16);
                                this.GKq38MfC.lineTo(f12, f16);
                                this.GKq38MfC.lineTo(f12, f19);
                                this.GKq38MfC.lineTo(f13, f19);
                                canvas.drawPath(this.GKq38MfC, this.w0KhwPmH4);
                                canvas.drawCircle(f13, f19, this.VjuiSz15 * 2.0f, this.be1UVu8);
                            }
                            i4++;
                            f8 = f;
                            intBitsToFloat = f2;
                        }
                    }
                    f2 = intBitsToFloat;
                    i4++;
                    f8 = f;
                    intBitsToFloat = f2;
                }
            }
            float f20 = f8;
            float f21 = intBitsToFloat;
            String str4 = this.oS1pctgTVU;
            if (this.DPcYq08IPM && this.KFWzVXZUa && str4 != null) {
                ConcurrentHashMap concurrentHashMap = PickWhipManager.RgszFzzQd;
                cMSkgjPJ cmskgjpj3 = (cMSkgjPJ) concurrentHashMap.get(str4);
                if (cmskgjpj3 != null && cmskgjpj3.hwGIq43) {
                    float f22 = ((cmskgjpj3.c3kDDFvK3 + cmskgjpj3.IIZXRTC) * 0.5f) - Ads_f9;
                    float f23 = cmskgjpj3.sJLpDVHI;
                    float f24 = cmskgjpj3.PQeTSVc;
                    float f25 = (((cmskgjpj3.be1UVu8 - (UHRdfFZU - f24)) + (f23 - (UHRdfFZU - f24))) * 0.5f) - f10;
                    float f26 = this.VjuiSz15 * 2.0f;
                    float max = Math.max(f26, Math.min(f21 - f26, this.G6qHT2S));
                    float f27 = this.VjuiSz15 * 2.0f;
                    float max2 = Math.max(f27, Math.min(IIZXRTC - f27, this.b41aE3Xw6x));
                    boolean wMfnL4Ss = ThemeColorManager.wMfnL4Ss();
                    int iAaOLnv2 = ThemeColorManager.iAaOLnv();
                    String str5 = this.Pklcmu2;
                    if (str5 == null || this.f7PKgqLlb0 == 1) {
                        f3 = IIZXRTC;
                        f4 = 5.0f;
                        String str6 = this.UycxZ1sk;
                        if (str6 != null && str6.length() != 0) {
                            f5 = max2;
                            Ads_z = true;
                            i = -18611;
                            wMfnL4Ss = false;
                            float f28 = f5 - f25;
                            float f29 = max - f22;
                            float f30 = this.VjuiSz15;
                            float min = Math.min(42.0f * f30, Math.max(f30 * 18.0f, Math.abs(f28) * 0.25f));
                            float f31 = f22 + (f29 >= (-this.VjuiSz15) * 12.0f ? min : (-min) * 0.6f);
                            float f32 = f28 * 0.15f;
                            float f33 = f25 + f32;
                            float f34 = Math.abs(f29) < this.VjuiSz15 * 30.0f ? min * 0.7f : 0.2f * (-f29);
                            this.UHRdfFZU.reset();
                            this.UHRdfFZU.moveTo(f22, f25);
                            this.UHRdfFZU.cubicTo(f31, f33, max + f34, f5 - f32, max, f5);
                            float f35 = f5;
                            if (Ads_z) {
                                this.c3kDDFvK3.setColor(-1442840576);
                                this.c3kDDFvK3.setStrokeWidth(this.VjuiSz15 * 4.2f);
                                canvas.drawPath(this.UHRdfFZU, this.c3kDDFvK3);
                                this.IIZXRTC.setColor(i);
                                this.IIZXRTC.setStrokeWidth(this.VjuiSz15 * 2.2f);
                                canvas.drawPath(this.UHRdfFZU, this.IIZXRTC);
                            } else if (wMfnL4Ss) {
                                this.c3kDDFvK3.setColor(-1);
                                this.c3kDDFvK3.setStrokeWidth(this.VjuiSz15 * 4.6f);
                                canvas.drawPath(this.UHRdfFZU, this.c3kDDFvK3);
                                this.sJLpDVHI.setColor(-16777216);
                                this.sJLpDVHI.setStrokeWidth(this.VjuiSz15 * 2.1f);
                                canvas.drawPath(this.UHRdfFZU, this.sJLpDVHI);
                            } else {
                                this.c3kDDFvK3.setColor(-1728053248);
                                this.c3kDDFvK3.setStrokeWidth(this.VjuiSz15 * 4.4f);
                                canvas.drawPath(this.UHRdfFZU, this.c3kDDFvK3);
                                this.sJLpDVHI.setColor(i);
                                this.sJLpDVHI.setStrokeWidth(this.VjuiSz15 * 2.2f);
                                canvas.drawPath(this.UHRdfFZU, this.sJLpDVHI);
                            }
                            this.be1UVu8.setColor(wMfnL4Ss ? -1 : -872415232);
                            canvas.drawCircle(f22, f25, this.VjuiSz15 * 4.2f, this.be1UVu8);
                            canvas.drawCircle(max, f35, this.VjuiSz15 * f4, this.be1UVu8);
                            this.be1UVu8.setColor(wMfnL4Ss ? -16777216 : i);
                            canvas.drawCircle(f22, f25, this.VjuiSz15 * 2.6f, this.be1UVu8);
                            canvas.drawCircle(max, f35, this.VjuiSz15 * 3.3f, this.be1UVu8);
                            boolean GKq38MfC = KeyflawUiKit.GKq38MfC(UI_f3UpLYpsfx.GKq38MfC());
                            str = this.Pklcmu2;
                            if (str == null && this.f7PKgqLlb0 == 0) {
                                str2 = PickWhipManager.CGCJaHsiIM(this.wMfnL4Ss, 12) + "  →  " + PickWhipManager.CGCJaHsiIM(PickWhipManager.GKq38MfC(str), 16);
                            } else {
                                i2 = this.f7PKgqLlb0;
                                if (i2 == 2) {
                                    str3 = GKq38MfC ? "Tidak valid · Siklus parent" : "Invalid · Parent cycle";
                                } else if (i2 == 3) {
                                    str3 = GKq38MfC ? "Layer tujuan tidak didukung" : "Unsupported target layer";
                                } else if (i2 == 4) {
                                    str3 = GKq38MfC ? "Beda grup layer" : "Different layer group";
                                } else {
                                    String str7 = this.UycxZ1sk;
                                    if (str7 == null || str7.length() == 0) {
                                        str2 = GKq38MfC ? "Tarik ke layer tujuan" : "Drag onto target layer";
                                    } else {
                                        str2 = GKq38MfC ? "Lepas untuk memutuskan" : "Release to unlink";
                                        i3 = -18611;
                                        float measureText = this.iAaOLnv.measureText(str2);
                                        float f36 = this.VjuiSz15;
                                        float f37 = 10.0f * f36;
                                        float f38 = (f37 * 2.0f) + measureText;
                                        float f39 = 28.0f * f36;
                                        float f40 = (f38 + (12.0f * f36)) * 0.5f;
                                        float f41 = f36 * 8.0f;
                                        float f42 = f41 + f40;
                                        float f43 = (f21 - f40) - f41;
                                        float max3 = f42 <= f43 ? Math.max(f42, Math.min(f43, max)) : f21 * 0.5f;
                                        float f44 = f39 * 0.5f;
                                        float f45 = this.VjuiSz15;
                                        float f46 = 6.0f * f45;
                                        f6 = f46 + f44;
                                        float f47 = (f3 - f44) - f46;
                                        UI_f7 = f35 - (44.0f * f45);
                                        if (UI_f7 < f6) {
                                            UI_f7 = (f45 * 40.0f) + f35;
                                        }
                                        float max4 = f6 <= f47 ? Math.max(f6, Math.min(f47, UI_f7)) : f3 * 0.5f;
                                        this.gF9zmS4.set(max3 - f40, max4 - f44, max3 + f40, max4 + f44);
                                        canvas.drawRoundRect(this.gF9zmS4, f44, f44, this.TmbWSdE);
                                        this.rebHBOT7M.setColor(ThemeColorManager.f7PKgqLlb0(i3, 224));
                                        canvas.drawRoundRect(this.gF9zmS4, f44, f44, this.rebHBOT7M);
                                        float f48 = (this.VjuiSz15 * 3.0f) + this.gF9zmS4.left + f37;
                                        this.be1UVu8.setColor(i3);
                                        canvas.drawCircle(f48, max4, this.VjuiSz15 * 3.5f, this.be1UVu8);
                                        Paint.FontMetrics fontMetrics = this.iAaOLnv.getFontMetrics();
                                        canvas.drawText(str2, (this.VjuiSz15 * 8.5f) + f48, max4 - ((fontMetrics.ascent + fontMetrics.descent) * 0.5f), this.iAaOLnv);
                                    }
                                }
                                str2 = str3;
                                i3 = -47814;
                                float measureText2 = this.iAaOLnv.measureText(str2);
                                float f362 = this.VjuiSz15;
                                float f372 = 10.0f * f362;
                                float f382 = (f372 * 2.0f) + measureText2;
                                float f392 = 28.0f * f362;
                                float f402 = (f382 + (12.0f * f362)) * 0.5f;
                                float f412 = f362 * 8.0f;
                                float f422 = f412 + f402;
                                float f432 = (f21 - f402) - f412;
                                if (f422 <= f432) {
                                }
                                float f442 = f392 * 0.5f;
                                float f452 = this.VjuiSz15;
                                float f462 = 6.0f * f452;
                                f6 = f462 + f442;
                                float f472 = (f3 - f442) - f462;
                                UI_f7 = f35 - (44.0f * f452);
                                if (UI_f7 < f6) {
                                }
                                if (f6 <= f472) {
                                }
                                this.gF9zmS4.set(max3 - f402, max4 - f442, max3 + f402, max4 + f442);
                                canvas.drawRoundRect(this.gF9zmS4, f442, f442, this.TmbWSdE);
                                this.rebHBOT7M.setColor(ThemeColorManager.f7PKgqLlb0(i3, 224));
                                canvas.drawRoundRect(this.gF9zmS4, f442, f442, this.rebHBOT7M);
                                float f482 = (this.VjuiSz15 * 3.0f) + this.gF9zmS4.left + f372;
                                this.be1UVu8.setColor(i3);
                                canvas.drawCircle(f482, max4, this.VjuiSz15 * 3.5f, this.be1UVu8);
                                Paint.FontMetrics fontMetrics2 = this.iAaOLnv.getFontMetrics();
                                canvas.drawText(str2, (this.VjuiSz15 * 8.5f) + f482, max4 - ((fontMetrics2.ascent + fontMetrics2.descent) * 0.5f), this.iAaOLnv);
                            }
                            i3 = i;
                            float measureText22 = this.iAaOLnv.measureText(str2);
                            float f3622 = this.VjuiSz15;
                            float f3722 = 10.0f * f3622;
                            float f3822 = (f3722 * 2.0f) + measureText22;
                            float f3922 = 28.0f * f3622;
                            float f4022 = (f3822 + (12.0f * f3622)) * 0.5f;
                            float f4122 = f3622 * 8.0f;
                            float f4222 = f4122 + f4022;
                            float f4322 = (f21 - f4022) - f4122;
                            if (f4222 <= f4322) {
                            }
                            float f4422 = f3922 * 0.5f;
                            float f4522 = this.VjuiSz15;
                            float f4622 = 6.0f * f4522;
                            f6 = f4622 + f4422;
                            float f4722 = (f3 - f4422) - f4622;
                            UI_f7 = f35 - (44.0f * f4522);
                            if (UI_f7 < f6) {
                            }
                            if (f6 <= f4722) {
                            }
                            this.gF9zmS4.set(max3 - f4022, max4 - f4422, max3 + f4022, max4 + f4422);
                            canvas.drawRoundRect(this.gF9zmS4, f4422, f4422, this.TmbWSdE);
                            this.rebHBOT7M.setColor(ThemeColorManager.f7PKgqLlb0(i3, 224));
                            canvas.drawRoundRect(this.gF9zmS4, f4422, f4422, this.rebHBOT7M);
                            float f4822 = (this.VjuiSz15 * 3.0f) + this.gF9zmS4.left + f3722;
                            this.be1UVu8.setColor(i3);
                            canvas.drawCircle(f4822, max4, this.VjuiSz15 * 3.5f, this.be1UVu8);
                            Paint.FontMetrics fontMetrics22 = this.iAaOLnv.getFontMetrics();
                            canvas.drawText(str2, (this.VjuiSz15 * 8.5f) + f4822, max4 - ((fontMetrics22.ascent + fontMetrics22.descent) * 0.5f), this.iAaOLnv);
                        }
                    } else {
                        cMSkgjPJ cmskgjpj4 = (cMSkgjPJ) concurrentHashMap.get(str5);
                        if (cmskgjpj4 != null && cmskgjpj4.GKq38MfC) {
                            float f49 = cmskgjpj4.CGCJaHsiIM;
                            float f50 = cmskgjpj4.UHRdfFZU;
                            float f51 = f49 - (UHRdfFZU - f50);
                            float f52 = cmskgjpj4.gF9zmS4 - (UHRdfFZU - f50);
                            float max5 = Math.max(f20, f51 - f10);
                            float min2 = Math.min(IIZXRTC, f52 - f10);
                            if (min2 > max5) {
                                int i5 = this.f7PKgqLlb0 == 0 ? iAaOLnv2 : -47814;
                                f4 = 5.0f;
                                f3 = IIZXRTC;
                                this.PQeTSVc.setColor(ThemeColorManager.f7PKgqLlb0(i5, 38));
                                this.hwGIq43.setColor(ThemeColorManager.f7PKgqLlb0(i5, 230));
                                RectF rectF = this.gF9zmS4;
                                float f53 = this.VjuiSz15;
                                float f54 = f53 * 2.0f;
                                float f55 = f53 * 0.5f;
                                rectF.set(f54, max5 + f55, f21 - f54, min2 - f55);
                                float f56 = this.VjuiSz15 * 5.0f;
                                canvas.drawRoundRect(this.gF9zmS4, f56, f56, this.PQeTSVc);
                                canvas.drawRoundRect(this.gF9zmS4, f56, f56, this.hwGIq43);
                                if (this.f7PKgqLlb0 == 0) {
                                    float f57 = this.VjuiSz15 * 2.0f;
                                    max2 = Math.max(f57, Math.min(f3 - f57, ((((f51 + f52) * 0.5f) - f10) * 0.65f) + (max2 * 0.35f)));
                                } else {
                                    f5 = max2;
                                    i = -47814;
                                    wMfnL4Ss = false;
                                    Ads_z = false;
                                    float f282 = f5 - f25;
                                    float f292 = max - f22;
                                    float f302 = this.VjuiSz15;
                                    float min3 = Math.min(42.0f * f302, Math.max(f302 * 18.0f, Math.abs(f282) * 0.25f));
                                    float f312 = f22 + (f292 >= (-this.VjuiSz15) * 12.0f ? min3 : (-min3) * 0.6f);
                                    float f322 = f282 * 0.15f;
                                    float f332 = f25 + f322;
                                    if (Math.abs(f292) < this.VjuiSz15 * 30.0f) {
                                    }
                                    this.UHRdfFZU.reset();
                                    this.UHRdfFZU.moveTo(f22, f25);
                                    this.UHRdfFZU.cubicTo(f312, f332, max + f34, f5 - f322, max, f5);
                                    float f352 = f5;
                                    if (Ads_z) {
                                    }
                                    this.be1UVu8.setColor(wMfnL4Ss ? -1 : -872415232);
                                    canvas.drawCircle(f22, f25, this.VjuiSz15 * 4.2f, this.be1UVu8);
                                    canvas.drawCircle(max, f352, this.VjuiSz15 * f4, this.be1UVu8);
                                    this.be1UVu8.setColor(wMfnL4Ss ? -16777216 : i);
                                    canvas.drawCircle(f22, f25, this.VjuiSz15 * 2.6f, this.be1UVu8);
                                    canvas.drawCircle(max, f352, this.VjuiSz15 * 3.3f, this.be1UVu8);
                                    boolean GKq38MfC2 = KeyflawUiKit.GKq38MfC(UI_f3UpLYpsfx.GKq38MfC());
                                    str = this.Pklcmu2;
                                    if (str == null) {
                                    }
                                    i2 = this.f7PKgqLlb0;
                                    if (i2 == 2) {
                                    }
                                    str2 = str3;
                                    i3 = -47814;
                                    float measureText222 = this.iAaOLnv.measureText(str2);
                                    float f36222 = this.VjuiSz15;
                                    float f37222 = 10.0f * f36222;
                                    float f38222 = (f37222 * 2.0f) + measureText222;
                                    float f39222 = 28.0f * f36222;
                                    float f40222 = (f38222 + (12.0f * f36222)) * 0.5f;
                                    float f41222 = f36222 * 8.0f;
                                    float f42222 = f41222 + f40222;
                                    float f43222 = (f21 - f40222) - f41222;
                                    if (f42222 <= f43222) {
                                    }
                                    float f44222 = f39222 * 0.5f;
                                    float f45222 = this.VjuiSz15;
                                    float f46222 = 6.0f * f45222;
                                    f6 = f46222 + f44222;
                                    float f47222 = (f3 - f44222) - f46222;
                                    UI_f7 = f352 - (44.0f * f45222);
                                    if (UI_f7 < f6) {
                                    }
                                    if (f6 <= f47222) {
                                    }
                                    this.gF9zmS4.set(max3 - f40222, max4 - f44222, max3 + f40222, max4 + f44222);
                                    canvas.drawRoundRect(this.gF9zmS4, f44222, f44222, this.TmbWSdE);
                                    this.rebHBOT7M.setColor(ThemeColorManager.f7PKgqLlb0(i3, 224));
                                    canvas.drawRoundRect(this.gF9zmS4, f44222, f44222, this.rebHBOT7M);
                                    float f48222 = (this.VjuiSz15 * 3.0f) + this.gF9zmS4.left + f37222;
                                    this.be1UVu8.setColor(i3);
                                    canvas.drawCircle(f48222, max4, this.VjuiSz15 * 3.5f, this.be1UVu8);
                                    Paint.FontMetrics fontMetrics222 = this.iAaOLnv.getFontMetrics();
                                    canvas.drawText(str2, (this.VjuiSz15 * 8.5f) + f48222, max4 - ((fontMetrics222.ascent + fontMetrics222.descent) * 0.5f), this.iAaOLnv);
                                }
                            }
                        }
                        f3 = IIZXRTC;
                        f4 = 5.0f;
                    }
                    f5 = max2;
                    i = iAaOLnv2;
                    Ads_z = false;
                    float f2822 = f5 - f25;
                    float f2922 = max - f22;
                    float f3022 = this.VjuiSz15;
                    float min32 = Math.min(42.0f * f3022, Math.max(f3022 * 18.0f, Math.abs(f2822) * 0.25f));
                    float f3122 = f22 + (f2922 >= (-this.VjuiSz15) * 12.0f ? min32 : (-min32) * 0.6f);
                    float f3222 = f2822 * 0.15f;
                    float f3322 = f25 + f3222;
                    if (Math.abs(f2922) < this.VjuiSz15 * 30.0f) {
                    }
                    this.UHRdfFZU.reset();
                    this.UHRdfFZU.moveTo(f22, f25);
                    this.UHRdfFZU.cubicTo(f3122, f3322, max + f34, f5 - f3222, max, f5);
                    float f3522 = f5;
                    if (Ads_z) {
                    }
                    this.be1UVu8.setColor(wMfnL4Ss ? -1 : -872415232);
                    canvas.drawCircle(f22, f25, this.VjuiSz15 * 4.2f, this.be1UVu8);
                    canvas.drawCircle(max, f3522, this.VjuiSz15 * f4, this.be1UVu8);
                    this.be1UVu8.setColor(wMfnL4Ss ? -16777216 : i);
                    canvas.drawCircle(f22, f25, this.VjuiSz15 * 2.6f, this.be1UVu8);
                    canvas.drawCircle(max, f3522, this.VjuiSz15 * 3.3f, this.be1UVu8);
                    boolean GKq38MfC22 = KeyflawUiKit.GKq38MfC(UI_f3UpLYpsfx.GKq38MfC());
                    str = this.Pklcmu2;
                    if (str == null) {
                    }
                    i2 = this.f7PKgqLlb0;
                    if (i2 == 2) {
                    }
                    str2 = str3;
                    i3 = -47814;
                    float measureText2222 = this.iAaOLnv.measureText(str2);
                    float f362222 = this.VjuiSz15;
                    float f372222 = 10.0f * f362222;
                    float f382222 = (f372222 * 2.0f) + measureText2222;
                    float f392222 = 28.0f * f362222;
                    float f402222 = (f382222 + (12.0f * f362222)) * 0.5f;
                    float f412222 = f362222 * 8.0f;
                    float f422222 = f412222 + f402222;
                    float f432222 = (f21 - f402222) - f412222;
                    if (f422222 <= f432222) {
                    }
                    float f442222 = f392222 * 0.5f;
                    float f452222 = this.VjuiSz15;
                    float f462222 = 6.0f * f452222;
                    f6 = f462222 + f442222;
                    float f472222 = (f3 - f442222) - f462222;
                    UI_f7 = f3522 - (44.0f * f452222);
                    if (UI_f7 < f6) {
                    }
                    if (f6 <= f472222) {
                    }
                    this.gF9zmS4.set(max3 - f402222, max4 - f442222, max3 + f402222, max4 + f442222);
                    canvas.drawRoundRect(this.gF9zmS4, f442222, f442222, this.TmbWSdE);
                    this.rebHBOT7M.setColor(ThemeColorManager.f7PKgqLlb0(i3, 224));
                    canvas.drawRoundRect(this.gF9zmS4, f442222, f442222, this.rebHBOT7M);
                    float f482222 = (this.VjuiSz15 * 3.0f) + this.gF9zmS4.left + f372222;
                    this.be1UVu8.setColor(i3);
                    canvas.drawCircle(f482222, max4, this.VjuiSz15 * 3.5f, this.be1UVu8);
                    Paint.FontMetrics fontMetrics2222 = this.iAaOLnv.getFontMetrics();
                    canvas.drawText(str2, (this.VjuiSz15 * 8.5f) + f482222, max4 - ((fontMetrics2222.ascent + fontMetrics2222.descent) * 0.5f), this.iAaOLnv);
                }
            }
            canvas.restoreToCount(save);
        }
    }

    @Override // defpackage.S75vzb
    public final void efpUr(X2nRp x2nRp, gLc475y7 glc475y7, long j) {
        NwW454 nwW454;
        int i;
        char c;
        long j2;
        float f;
        if (glc475y7 != gLc475y7.ADIKda || x2nRp == null || x2nRp.f6rOkeW == null) {
            return;
        }
        if (!PickWhipManager.CGCJaHsiIM || !PickWhipManager.hwGIq43()) {
            if (this.DPcYq08IPM) {
                VjuiSz15();
                return;
            }
            return;
        }
        GNJJJSAf();
        char c2 = ' ';
        long j3 = 4294967295L;
        int i2 = (int) (j & 4294967295L);
        if (((int) (j >>> 32)) > 0 && i2 > 0) {
            this.rGbTXx59A = i2;
        }
        float IIZXRTC = PickWhipManager.IIZXRTC(this.rGbTXx59A);
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        if (IIZXRTC <= TimelineKeyframeEngine.ezDzCv6) {
            if (this.DPcYq08IPM) {
                VjuiSz15();
                return;
            }
            return;
        }
        List list = x2nRp.f6rOkeW;
        int size = list.size();
        if (size == 0) {
            return;
        }
        if (this.DPcYq08IPM) {
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    nwW454 = null;
                    break;
                }
                Object obj = list.get(i3);
                nwW454 = obj instanceof NwW454 ? (NwW454) obj : null;
                if (nwW454 != null && nwW454.f6rOkeW == this.OoSFfuaRsz) {
                    break;
                } else {
                    i3++;
                }
            }
            if (nwW454 == null) {
                VjuiSz15();
                return;
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (nwW454.ezDzCv6 >>> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (nwW454.ezDzCv6 & 4294967295L));
            nwW454.f6rOkeW();
            if (nwW454.ul9uLJUM) {
                this.G6qHT2S = intBitsToFloat;
                this.b41aE3Xw6x = intBitsToFloat2;
                if (!this.KFWzVXZUa) {
                    float f3 = intBitsToFloat - this.RgszFzzQd;
                    float f4 = intBitsToFloat2 - this.GEi5BTC;
                    float f5 = (f4 * f4) + (f3 * f3);
                    float f6 = this.GNJJJSAf;
                    if (f5 >= f6 * f6) {
                        this.KFWzVXZUa = true;
                        PickWhipManager.UycxZ1sk(this.oS1pctgTVU);
                        gF9zmS4(4);
                    }
                }
                if (this.KFWzVXZUa) {
                    UHRdfFZU(IIZXRTC);
                    float UI_f7 = this.VjuiSz15 * 34.0f;
                    float f8 = this.b41aE3Xw6x;
                    int i4 = f8 < UI_f7 ? -1 : f8 > IIZXRTC - UI_f7 ? 1 : 0;
                    if (i4 != this.oNyrbkj3mb) {
                        this.oNyrbkj3mb = i4;
                        Handler handler = UI_jKZ8nzRQhB.VjuiSz15;
                        handler.removeCallbacks(this.Zzys6L4);
                        if (i4 != 0) {
                            handler.postDelayed(this.Zzys6L4, 16L);
                        }
                    }
                }
                CGCJaHsiIM();
                return;
            }
            this.G6qHT2S = intBitsToFloat;
            this.b41aE3Xw6x = intBitsToFloat2;
            if (this.KFWzVXZUa) {
                UHRdfFZU(IIZXRTC);
            }
            Activity GKq38MfC = UI_f3UpLYpsfx.GKq38MfC();
            boolean GKq38MfC2 = KeyflawUiKit.GKq38MfC(GKq38MfC);
            String str = this.UycxZ1sk;
            if (this.KFWzVXZUa) {
                String str2 = this.Pklcmu2;
                if (str2 != null && this.f7PKgqLlb0 == 0) {
                    String GKq38MfC3 = PickWhipManager.GKq38MfC(str2);
                    if (PickWhipManager.RgszFzzQd(this.oS1pctgTVU, str2)) {
                        gF9zmS4(4);
                        PickWhipManager.b41aE3Xw6x(GKq38MfC, PickWhipManager.CGCJaHsiIM(this.wMfnL4Ss, 14) + " → " + GKq38MfC3);
                    }
                } else if (str2 == null || (i = this.f7PKgqLlb0) == 1) {
                    if (str != null && str.length() != 0) {
                        String GKq38MfC4 = PickWhipManager.GKq38MfC(str);
                        if (PickWhipManager.RgszFzzQd(this.oS1pctgTVU, null)) {
                            gF9zmS4(4);
                            StringBuilder sb = GKq38MfC2 ? new StringBuilder("Terputus dari ") : new StringBuilder("Unlinked from ");
                            sb.append(GKq38MfC4);
                            PickWhipManager.b41aE3Xw6x(GKq38MfC, sb.toString());
                        }
                    }
                } else if (i == 2) {
                    PickWhipManager.b41aE3Xw6x(GKq38MfC, GKq38MfC2 ? "Tidak bisa: siklus parent" : "Cannot link: parent cycle");
                } else if (i == 3) {
                    PickWhipManager.b41aE3Xw6x(GKq38MfC, GKq38MfC2 ? "Layer tujuan tidak mendukung parent" : "Target layer cannot be a parent");
                } else if (i == 4) {
                    PickWhipManager.b41aE3Xw6x(GKq38MfC, GKq38MfC2 ? "Layer berada DataModel_di grup berbeda" : "Layers are in different groups");
                }
            } else if (str == null || str.length() == 0) {
                PickWhipManager.b41aE3Xw6x(GKq38MfC, GKq38MfC2 ? "Tarik spiral ke layer tujuan" : "Drag spiral onto a target layer");
            } else {
                String GKq38MfC5 = PickWhipManager.GKq38MfC(str);
                if (PickWhipManager.RgszFzzQd(this.oS1pctgTVU, null)) {
                    gF9zmS4(4);
                    StringBuilder sb2 = GKq38MfC2 ? new StringBuilder("Terputus dari ") : new StringBuilder("Unlinked from ");
                    sb2.append(GKq38MfC5);
                    PickWhipManager.b41aE3Xw6x(GKq38MfC, sb2.toString());
                }
            }
            VjuiSz15();
            return;
        }
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = list.get(i5);
            NwW454 nwW4542 = obj2 instanceof NwW454 ? (NwW454) obj2 : null;
            if (nwW4542 != null && nwW4542.ul9uLJUM && !nwW4542.pCMOplmOO && !nwW4542.whjgU()) {
                float intBitsToFloat3 = Float.intBitsToFloat((int) (nwW4542.ezDzCv6 >>> c2));
                float intBitsToFloat4 = Float.intBitsToFloat((int) (nwW4542.ezDzCv6 & j3));
                if (intBitsToFloat4 >= f2 && intBitsToFloat4 <= IIZXRTC) {
                    float Ads_f9 = PickWhipManager.GEi5BTC;
                    float f10 = PickWhipManager.G6qHT2S;
                    float UHRdfFZU = PickWhipManager.UHRdfFZU();
                    c = c2;
                    j2 = j3;
                    ArrayList arrayList = new ArrayList(PickWhipManager.RgszFzzQd.values());
                    float f11 = this.VjuiSz15;
                    float f12 = 5.0f * f11;
                    float f13 = f11 * 8.0f;
                    int size2 = arrayList.size();
                    float f14 = Float.MAX_VALUE;
                    int i6 = 0;
                    cMSkgjPJ cmskgjpj = null;
                    while (i6 < size2) {
                        float f15 = f2;
                        cMSkgjPJ cmskgjpj2 = (cMSkgjPJ) arrayList.get(i6);
                        ArrayList arrayList2 = arrayList;
                        if (cmskgjpj2.hwGIq43) {
                            float f16 = cmskgjpj2.c3kDDFvK3 - Ads_f9;
                            float f17 = cmskgjpj2.sJLpDVHI;
                            float f18 = cmskgjpj2.PQeTSVc;
                            float f19 = (f17 - (UHRdfFZU - f18)) - f10;
                            float f20 = cmskgjpj2.IIZXRTC - Ads_f9;
                            float f21 = (cmskgjpj2.be1UVu8 - (UHRdfFZU - f18)) - f10;
                            float f22 = (f19 + f21) * 0.5f;
                            if (f22 >= f15 && f22 <= IIZXRTC) {
                                float f23 = f19 - f13;
                                f = f13;
                                float max = Math.max(f15, f23);
                                float min = Math.min(IIZXRTC, f21 + f);
                                if (min > max) {
                                    float f24 = this.VjuiSz15 * (PickWhipManager.sJLpDVHI(cmskgjpj2.VjuiSz15) != null ? 68.0f : 14.0f);
                                    if (intBitsToFloat3 >= f16 - f12 && intBitsToFloat3 <= f20 + f24 && intBitsToFloat4 >= max && intBitsToFloat4 <= min) {
                                        float abs = Math.abs(intBitsToFloat4 - f22);
                                        if (abs < f14) {
                                            f14 = abs;
                                            cmskgjpj = cmskgjpj2;
                                        }
                                    }
                                }
                                i6++;
                                arrayList = arrayList2;
                                f13 = f;
                                f2 = TimelineKeyframeEngine.ezDzCv6;
                            }
                        }
                        f = f13;
                        i6++;
                        arrayList = arrayList2;
                        f13 = f;
                        f2 = TimelineKeyframeEngine.ezDzCv6;
                    }
                    if (cmskgjpj != null) {
                        this.DPcYq08IPM = true;
                        this.KFWzVXZUa = false;
                        this.OoSFfuaRsz = nwW4542.f6rOkeW;
                        String str3 = cmskgjpj.VjuiSz15;
                        this.oS1pctgTVU = str3;
                        this.wMfnL4Ss = PickWhipManager.GKq38MfC(str3);
                        this.UycxZ1sk = PickWhipManager.sJLpDVHI(cmskgjpj.VjuiSz15);
                        this.RgszFzzQd = intBitsToFloat3;
                        this.GEi5BTC = intBitsToFloat4;
                        this.G6qHT2S = intBitsToFloat3;
                        this.b41aE3Xw6x = intBitsToFloat4;
                        this.Pklcmu2 = null;
                        this.f7PKgqLlb0 = 5;
                        this.oNyrbkj3mb = 0;
                        nwW4542.f6rOkeW();
                        CGCJaHsiIM();
                        return;
                    }
                    i5++;
                    c2 = c;
                    j3 = j2;
                    f2 = TimelineKeyframeEngine.ezDzCv6;
                }
            }
            c = c2;
            j2 = j3;
            i5++;
            c2 = c;
            j3 = j2;
            f2 = TimelineKeyframeEngine.ezDzCv6;
        }
    }

    @Override // defpackage.S75vzb
    public final void jFnKp() {
        VjuiSz15();
    }

    @Override // defpackage.WPeoRG
    public final void jdqpC() {
        GNJJJSAf();
        Handler handler = UI_jKZ8nzRQhB.VjuiSz15;
        UI_jKZ8nzRQhB.CGCJaHsiIM = new WeakReference(this);
    }

    @Override // defpackage.WPeoRG
    public final void xBmcM() {
        VjuiSz15();
        if (UI_jKZ8nzRQhB.CGCJaHsiIM.get() == this) {
            Handler handler = UI_jKZ8nzRQhB.VjuiSz15;
            UI_jKZ8nzRQhB.CGCJaHsiIM = new WeakReference(null);
        }
    }
}
