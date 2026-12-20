package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.style.LayerStyleManager;
import com.alluka.keyflawx.ui.KeyflawUiKit;

/* loaded from: classes3.dex */
public final class UI_F1y8PiV extends LinearLayout {
    public String CGCJaHsiIM;
    public final UI_BXbbrInk DPcYq08IPM;
    public final UI_BWDDQWP G6qHT2S;
    public final LinearLayout GEi5BTC;
    public final Graphics_uZ2p6y15w GKq38MfC;
    public final DisplayMetrics GNJJJSAf;
    public final UI_swEDpL89Om IIZXRTC;
    public final LinearLayout KFWzVXZUa;
    public final UI_swEDpL89Om OoSFfuaRsz;
    public final UI_swEDpL89Om PQeTSVc;
    public final UI_BXbbrInk RgszFzzQd;
    public final LinearLayout TmbWSdE;
    public final Graphics_ky8XDadFdo UHRdfFZU;
    public final UI_swEDpL89Om UycxZ1sk;
    public boolean VjuiSz15;
    public final UI_swEDpL89Om b41aE3Xw6x;
    public final UI_swEDpL89Om be1UVu8;
    public final LinearLayout c3kDDFvK3;
    public long gF9zmS4;
    public final Graphics_ky8XDadFdo hwGIq43;
    public final UI_swEDpL89Om iAaOLnv;
    public final UI_swEDpL89Om oS1pctgTVU;
    public final UI_BWDDQWP rebHBOT7M;
    public final UI_swEDpL89Om sJLpDVHI;
    public final Graphics_uZ2p6y15w w0KhwPmH4;
    public final UI_swEDpL89Om wMfnL4Ss;

    public UI_F1y8PiV(Context context, boolean Ads_z) {
        super(context);
        this.VjuiSz15 = Ads_z;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.GNJJJSAf = displayMetrics;
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        if (!this.VjuiSz15) {
            float f = 14;
            float f2 = 2;
            setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, f), KeyflawUiKit.UHRdfFZU(displayMetrics, f2), KeyflawUiKit.UHRdfFZU(displayMetrics, f), KeyflawUiKit.UHRdfFZU(displayMetrics, 10));
            UI_BXbbrInk bXbbrInk = new UI_BXbbrInk(context, true, "Shadow", new EjG2QWvA(this, 8));
            this.DPcYq08IPM = bXbbrInk;
            VjuiSz15(this, bXbbrInk, 4);
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            float f3 = 4;
            linearLayout.setPadding(0, KeyflawUiKit.UHRdfFZU(displayMetrics, f3), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, f2));
            this.KFWzVXZUa = linearLayout;
            this.OoSFfuaRsz = new UI_swEDpL89Om(context, "Ukuran", TimelineKeyframeEngine.ezDzCv6, "", new jpn83nX(this, "shadow_size", true), 1);
            this.oS1pctgTVU = new UI_swEDpL89Om(context, "Alpha", TimelineKeyframeEngine.ezDzCv6, "%", new jpn83nX(this, "shadow_alpha", false), 1);
            this.wMfnL4Ss = new UI_swEDpL89Om(context, "Posisi X", -100.0f, "", new jpn83nX(this, "shadow_pos_x", true), 1);
            this.UycxZ1sk = new UI_swEDpL89Om(context, "Posisi Y", -100.0f, "", new jpn83nX(this, "shadow_pos_y", true), 1);
            LinearLayout linearLayout2 = this.KFWzVXZUa;
            if (linearLayout2 == null) {
                SpeIa36AK.wMfnL4Ss("textShadowBody");
                throw null;
            }
            View view = this.OoSFfuaRsz;
            if (view == null) {
                SpeIa36AK.wMfnL4Ss("textShadowSizeSlider");
                throw null;
            }
            VjuiSz15(linearLayout2, view, 4);
            LinearLayout linearLayout3 = this.KFWzVXZUa;
            if (linearLayout3 == null) {
                SpeIa36AK.wMfnL4Ss("textShadowBody");
                throw null;
            }
            View view2 = this.oS1pctgTVU;
            if (view2 == null) {
                SpeIa36AK.wMfnL4Ss("textShadowAlphaSlider");
                throw null;
            }
            VjuiSz15(linearLayout3, view2, 4);
            LinearLayout linearLayout4 = this.KFWzVXZUa;
            if (linearLayout4 == null) {
                SpeIa36AK.wMfnL4Ss("textShadowBody");
                throw null;
            }
            View view3 = this.wMfnL4Ss;
            if (view3 == null) {
                SpeIa36AK.wMfnL4Ss("textShadowPosXSlider");
                throw null;
            }
            VjuiSz15(linearLayout4, view3, 4);
            LinearLayout linearLayout5 = this.KFWzVXZUa;
            if (linearLayout5 == null) {
                SpeIa36AK.wMfnL4Ss("textShadowBody");
                throw null;
            }
            View view4 = this.UycxZ1sk;
            if (view4 == null) {
                SpeIa36AK.wMfnL4Ss("textShadowPosYSlider");
                throw null;
            }
            VjuiSz15(linearLayout5, view4, 2);
            View view5 = this.KFWzVXZUa;
            if (view5 == null) {
                SpeIa36AK.wMfnL4Ss("textShadowBody");
                throw null;
            }
            addView(view5);
            addView(Graphics_YRGtOdXc.CGCJaHsiIM(context, displayMetrics, 6, 8));
            UI_BXbbrInk bXbbrInk2 = new UI_BXbbrInk(context, false, "Border", new EjG2QWvA(this, 10));
            this.RgszFzzQd = bXbbrInk2;
            VjuiSz15(this, bXbbrInk2, 4);
            LinearLayout linearLayout6 = new LinearLayout(context);
            linearLayout6.setOrientation(1);
            linearLayout6.setPadding(0, KeyflawUiKit.UHRdfFZU(displayMetrics, f3), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, f2));
            this.GEi5BTC = linearLayout6;
            UI_BWDDQWP bwddqwp = new UI_BWDDQWP(context, new EjG2QWvA(this, 11));
            this.G6qHT2S = bwddqwp;
            LinearLayout linearLayout7 = this.GEi5BTC;
            if (linearLayout7 == null) {
                SpeIa36AK.wMfnL4Ss("textBorderBody");
                throw null;
            }
            VjuiSz15(linearLayout7, bwddqwp, 6);
            UI_swEDpL89Om swedpl89om = new UI_swEDpL89Om(context, "Ukuran", TimelineKeyframeEngine.ezDzCv6, "", new jpn83nX(this, "border_size", false), 1);
            this.b41aE3Xw6x = swedpl89om;
            LinearLayout linearLayout8 = this.GEi5BTC;
            if (linearLayout8 == null) {
                SpeIa36AK.wMfnL4Ss("textBorderBody");
                throw null;
            }
            VjuiSz15(linearLayout8, swedpl89om, 2);
            View view6 = this.GEi5BTC;
            if (view6 != null) {
                addView(view6);
                return;
            } else {
                SpeIa36AK.wMfnL4Ss("textBorderBody");
                throw null;
            }
        }
        float f4 = 12;
        float f5 = 6;
        setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, f4), 0, KeyflawUiKit.UHRdfFZU(displayMetrics, f4), KeyflawUiKit.UHRdfFZU(displayMetrics, f5));
        LinearLayout linearLayout9 = new LinearLayout(context);
        linearLayout9.setOrientation(0);
        linearLayout9.setGravity(16);
        float f6 = 48;
        linearLayout9.setLayoutParams(new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, f6)));
        TextView IIZXRTC = Graphics_YRGtOdXc.IIZXRTC(context, "Shadow", 13.0f, -855310, false);
        final int i = 0;
        IIZXRTC.setOnClickListener(new View.OnClickListener(this) { // from class: Vb2kiuz
            public final /* synthetic */ UI_F1y8PiV GNJJJSAf;

            {
                this.GNJJJSAf = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view7) {
                switch (i) {
                    case 0:
                        UI_F1y8PiV f1y8PiV = this.GNJJJSAf;
                        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(f1y8PiV.CGCJaHsiIM);
                        if (wMfnL4Ss != null) {
                            zZMjorsI hwGIq43 = LayerStyleManager.hwGIq43(wMfnL4Ss);
                            boolean z2 = hwGIq43 == null || !hwGIq43.VjuiSz15;
                            LayerStyleManager.Pklcmu2(wMfnL4Ss, z2);
                            if (z2) {
                                LayerStyleManager.sJLpDVHI("shadow_size");
                            }
                            f1y8PiV.GNJJJSAf();
                            break;
                        }
                        break;
                    default:
                        UI_F1y8PiV f1y8PiV2 = this.GNJJJSAf;
                        String wMfnL4Ss2 = LayerStyleManager.wMfnL4Ss(f1y8PiV2.CGCJaHsiIM);
                        if (wMfnL4Ss2 != null) {
                            zZMjorsI hwGIq432 = LayerStyleManager.hwGIq43(wMfnL4Ss2);
                            boolean z3 = hwGIq432 == null || !hwGIq432.c3kDDFvK3;
                            LayerStyleManager.GEi5BTC(wMfnL4Ss2, z3);
                            if (z3) {
                                LayerStyleManager.sJLpDVHI("border_size");
                            }
                            f1y8PiV2.GNJJJSAf();
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout9.addView(IIZXRTC, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.UHRdfFZU = new Graphics_ky8XDadFdo(context, new EjG2QWvA(this, 1));
        float UI_f7 = 30;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, UI_f7), KeyflawUiKit.UHRdfFZU(displayMetrics, UI_f7));
        float f8 = 10;
        layoutParams.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f8);
        Graphics_ky8XDadFdo ky8xdadfdo = this.UHRdfFZU;
        if (ky8xdadfdo == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowSwatch");
            throw null;
        }
        linearLayout9.addView(ky8xdadfdo, layoutParams);
        Graphics_uZ2p6y15w uz2p6y15w = new Graphics_uZ2p6y15w(context);
        this.GKq38MfC = uz2p6y15w;
        uz2p6y15w.c3kDDFvK3 = new EjG2QWvA(this, 2);
        linearLayout9.addView(uz2p6y15w);
        addView(linearLayout9);
        LinearLayout linearLayout10 = new LinearLayout(context);
        linearLayout10.setOrientation(1);
        float Ads_f9 = 8;
        linearLayout10.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, Ads_f9), 0, 0, KeyflawUiKit.UHRdfFZU(displayMetrics, 4));
        this.c3kDDFvK3 = linearLayout10;
        this.sJLpDVHI = new UI_swEDpL89Om(context, "Ukuran", TimelineKeyframeEngine.ezDzCv6, "", new jpn83nX(this, "shadow_size", false), 0);
        this.IIZXRTC = new UI_swEDpL89Om(context, "Alpha", TimelineKeyframeEngine.ezDzCv6, "%", new jpn83nX(this, "shadow_alpha", false), 0);
        this.be1UVu8 = new UI_swEDpL89Om(context, "Posisi X", -100.0f, "", new jpn83nX(this, "shadow_pos_x", false), 0);
        this.PQeTSVc = new UI_swEDpL89Om(context, "Posisi Y", -100.0f, "", new jpn83nX(this, "shadow_pos_y", false), 0);
        LinearLayout linearLayout11 = this.c3kDDFvK3;
        if (linearLayout11 == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowBody");
            throw null;
        }
        View view7 = this.sJLpDVHI;
        if (view7 == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowSizeRuler");
            throw null;
        }
        VjuiSz15(linearLayout11, view7, 6);
        LinearLayout linearLayout12 = this.c3kDDFvK3;
        if (linearLayout12 == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowBody");
            throw null;
        }
        View view8 = this.IIZXRTC;
        if (view8 == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowAlphaRuler");
            throw null;
        }
        VjuiSz15(linearLayout12, view8, 6);
        LinearLayout linearLayout13 = this.c3kDDFvK3;
        if (linearLayout13 == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowBody");
            throw null;
        }
        View view9 = this.be1UVu8;
        if (view9 == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowPosXRuler");
            throw null;
        }
        VjuiSz15(linearLayout13, view9, 6);
        LinearLayout linearLayout14 = this.c3kDDFvK3;
        if (linearLayout14 == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowBody");
            throw null;
        }
        View view10 = this.PQeTSVc;
        if (view10 == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowPosYRuler");
            throw null;
        }
        VjuiSz15(linearLayout14, view10, 4);
        View view11 = this.c3kDDFvK3;
        if (view11 == null) {
            SpeIa36AK.wMfnL4Ss("shapeShadowBody");
            throw null;
        }
        addView(view11);
        addView(Graphics_YRGtOdXc.CGCJaHsiIM(context, displayMetrics, 2, 2));
        LinearLayout linearLayout15 = new LinearLayout(context);
        linearLayout15.setOrientation(0);
        linearLayout15.setGravity(16);
        linearLayout15.setLayoutParams(new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, f6)));
        TextView IIZXRTC2 = Graphics_YRGtOdXc.IIZXRTC(context, "Border", 13.0f, -855310, false);
        final int i2 = 1;
        IIZXRTC2.setOnClickListener(new View.OnClickListener(this) { // from class: Vb2kiuz
            public final /* synthetic */ UI_F1y8PiV GNJJJSAf;

            {
                this.GNJJJSAf = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view72) {
                switch (i2) {
                    case 0:
                        UI_F1y8PiV f1y8PiV = this.GNJJJSAf;
                        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(f1y8PiV.CGCJaHsiIM);
                        if (wMfnL4Ss != null) {
                            zZMjorsI hwGIq43 = LayerStyleManager.hwGIq43(wMfnL4Ss);
                            boolean z2 = hwGIq43 == null || !hwGIq43.VjuiSz15;
                            LayerStyleManager.Pklcmu2(wMfnL4Ss, z2);
                            if (z2) {
                                LayerStyleManager.sJLpDVHI("shadow_size");
                            }
                            f1y8PiV.GNJJJSAf();
                            break;
                        }
                        break;
                    default:
                        UI_F1y8PiV f1y8PiV2 = this.GNJJJSAf;
                        String wMfnL4Ss2 = LayerStyleManager.wMfnL4Ss(f1y8PiV2.CGCJaHsiIM);
                        if (wMfnL4Ss2 != null) {
                            zZMjorsI hwGIq432 = LayerStyleManager.hwGIq43(wMfnL4Ss2);
                            boolean z3 = hwGIq432 == null || !hwGIq432.c3kDDFvK3;
                            LayerStyleManager.GEi5BTC(wMfnL4Ss2, z3);
                            if (z3) {
                                LayerStyleManager.sJLpDVHI("border_size");
                            }
                            f1y8PiV2.GNJJJSAf();
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout15.addView(IIZXRTC2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.hwGIq43 = new Graphics_ky8XDadFdo(context, new EjG2QWvA(this, 4));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, UI_f7), KeyflawUiKit.UHRdfFZU(displayMetrics, UI_f7));
        layoutParams2.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, f8);
        Graphics_ky8XDadFdo ky8xdadfdo2 = this.hwGIq43;
        if (ky8xdadfdo2 == null) {
            SpeIa36AK.wMfnL4Ss("shapeBorderSwatch");
            throw null;
        }
        linearLayout15.addView(ky8xdadfdo2, layoutParams2);
        Graphics_uZ2p6y15w uz2p6y15w2 = new Graphics_uZ2p6y15w(context);
        this.w0KhwPmH4 = uz2p6y15w2;
        uz2p6y15w2.c3kDDFvK3 = new EjG2QWvA(this, 5);
        linearLayout15.addView(uz2p6y15w2);
        addView(linearLayout15);
        LinearLayout linearLayout16 = new LinearLayout(context);
        linearLayout16.setOrientation(1);
        linearLayout16.setPadding(KeyflawUiKit.UHRdfFZU(displayMetrics, Ads_f9), 0, 0, KeyflawUiKit.UHRdfFZU(displayMetrics, f5));
        this.TmbWSdE = linearLayout16;
        UI_BWDDQWP bwddqwp2 = new UI_BWDDQWP(context, new EjG2QWvA(this, 6));
        this.rebHBOT7M = bwddqwp2;
        LinearLayout linearLayout17 = this.TmbWSdE;
        if (linearLayout17 == null) {
            SpeIa36AK.wMfnL4Ss("shapeBorderBody");
            throw null;
        }
        VjuiSz15(linearLayout17, bwddqwp2, 6);
        UI_swEDpL89Om swedpl89om2 = new UI_swEDpL89Om(context, "Ukuran", TimelineKeyframeEngine.ezDzCv6, "", new jpn83nX(this, "border_size", false), 0);
        this.iAaOLnv = swedpl89om2;
        LinearLayout linearLayout18 = this.TmbWSdE;
        if (linearLayout18 == null) {
            SpeIa36AK.wMfnL4Ss("shapeBorderBody");
            throw null;
        }
        VjuiSz15(linearLayout18, swedpl89om2, 4);
        View view12 = this.TmbWSdE;
        if (view12 != null) {
            addView(view12);
        } else {
            SpeIa36AK.wMfnL4Ss("shapeBorderBody");
            throw null;
        }
    }

    public final void GNJJJSAf() {
        boolean Ads_z;
        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(this.CGCJaHsiIM);
        long UycxZ1sk = LayerStyleManager.UycxZ1sk(this.gF9zmS4);
        zZMjorsI hwGIq43 = LayerStyleManager.hwGIq43(wMfnL4Ss);
        QigpcTxW CGCJaHsiIM = LayerStyleManager.CGCJaHsiIM(wMfnL4Ss, UycxZ1sk, this.VjuiSz15);
        String str = LayerStyleManager.GKq38MfC;
        if (this.VjuiSz15) {
            boolean z2 = hwGIq43 != null && hwGIq43.VjuiSz15;
            Graphics_uZ2p6y15w uz2p6y15w = this.GKq38MfC;
            if (uz2p6y15w == null) {
                SpeIa36AK.wMfnL4Ss("shapeShadowSwitch");
                throw null;
            }
            uz2p6y15w.VjuiSz15(z2);
            Graphics_ky8XDadFdo ky8xdadfdo = this.UHRdfFZU;
            if (ky8xdadfdo == null) {
                SpeIa36AK.wMfnL4Ss("shapeShadowSwatch");
                throw null;
            }
            ky8xdadfdo.VjuiSz15(z2, CGCJaHsiIM.GNJJJSAf, "shadow_color".equals(str));
            LinearLayout linearLayout = this.c3kDDFvK3;
            if (linearLayout == null) {
                SpeIa36AK.wMfnL4Ss("shapeShadowBody");
                throw null;
            }
            linearLayout.setVisibility(z2 ? 0 : 8);
            UI_swEDpL89Om swedpl89om = this.sJLpDVHI;
            if (swedpl89om == null) {
                SpeIa36AK.wMfnL4Ss("shapeShadowSizeRuler");
                throw null;
            }
            swedpl89om.VjuiSz15(CGCJaHsiIM.CGCJaHsiIM);
            UI_swEDpL89Om swedpl89om2 = this.IIZXRTC;
            if (swedpl89om2 == null) {
                SpeIa36AK.wMfnL4Ss("shapeShadowAlphaRuler");
                throw null;
            }
            swedpl89om2.VjuiSz15(CGCJaHsiIM.gF9zmS4);
            UI_swEDpL89Om swedpl89om3 = this.be1UVu8;
            if (swedpl89om3 == null) {
                SpeIa36AK.wMfnL4Ss("shapeShadowPosXRuler");
                throw null;
            }
            swedpl89om3.VjuiSz15(CGCJaHsiIM.UHRdfFZU);
            UI_swEDpL89Om swedpl89om4 = this.PQeTSVc;
            if (swedpl89om4 == null) {
                SpeIa36AK.wMfnL4Ss("shapeShadowPosYRuler");
                throw null;
            }
            swedpl89om4.VjuiSz15(CGCJaHsiIM.GKq38MfC);
            r9 = hwGIq43 != null && hwGIq43.c3kDDFvK3;
            Graphics_uZ2p6y15w uz2p6y15w2 = this.w0KhwPmH4;
            if (uz2p6y15w2 == null) {
                SpeIa36AK.wMfnL4Ss("shapeBorderSwitch");
                throw null;
            }
            uz2p6y15w2.VjuiSz15(r9);
            Graphics_ky8XDadFdo ky8xdadfdo2 = this.hwGIq43;
            if (ky8xdadfdo2 == null) {
                SpeIa36AK.wMfnL4Ss("shapeBorderSwatch");
                throw null;
            }
            ky8xdadfdo2.VjuiSz15(r9, CGCJaHsiIM.IIZXRTC, "border_color".equals(str));
            LinearLayout linearLayout2 = this.TmbWSdE;
            if (linearLayout2 == null) {
                SpeIa36AK.wMfnL4Ss("shapeBorderBody");
                throw null;
            }
            linearLayout2.setVisibility(r9 ? 0 : 8);
            UI_BWDDQWP bwddqwp = this.rebHBOT7M;
            if (bwddqwp == null) {
                SpeIa36AK.wMfnL4Ss("shapeBorderPosSegment");
                throw null;
            }
            int i = CGCJaHsiIM.sJLpDVHI;
            if (bwddqwp.UHRdfFZU != i) {
                bwddqwp.UHRdfFZU = i;
                bwddqwp.CGCJaHsiIM();
            }
            UI_swEDpL89Om swedpl89om5 = this.iAaOLnv;
            if (swedpl89om5 != null) {
                swedpl89om5.VjuiSz15(CGCJaHsiIM.be1UVu8);
                return;
            } else {
                SpeIa36AK.wMfnL4Ss("shapeBorderSizeRuler");
                throw null;
            }
        }
        if (LayerStyleManager.CGCJaHsiIM(wMfnL4Ss, UycxZ1sk, false).VjuiSz15) {
            Ads_z = true;
        } else {
            zZMjorsI hwGIq432 = LayerStyleManager.hwGIq43(wMfnL4Ss);
            if (hwGIq432 == null) {
                Ads_z = false;
            } else {
                synchronized (hwGIq432) {
                    if (!hwGIq432.VjuiSz15) {
                        if (!LayerStyleManager.w0KhwPmH4(hwGIq432, "shadow_alpha")) {
                            Ads_z = false;
                        }
                    }
                    Ads_z = true;
                }
            }
        }
        UI_BXbbrInk bXbbrInk = this.DPcYq08IPM;
        if (bXbbrInk == null) {
            SpeIa36AK.wMfnL4Ss("textShadowHeader");
            throw null;
        }
        bXbbrInk.VjuiSz15(CGCJaHsiIM.GNJJJSAf, Ads_z);
        LinearLayout linearLayout3 = this.KFWzVXZUa;
        if (linearLayout3 == null) {
            SpeIa36AK.wMfnL4Ss("textShadowBody");
            throw null;
        }
        linearLayout3.setVisibility(Ads_z ? 0 : 8);
        UI_swEDpL89Om swedpl89om6 = this.OoSFfuaRsz;
        if (swedpl89om6 == null) {
            SpeIa36AK.wMfnL4Ss("textShadowSizeSlider");
            throw null;
        }
        swedpl89om6.VjuiSz15(CGCJaHsiIM.CGCJaHsiIM);
        UI_swEDpL89Om swedpl89om7 = this.oS1pctgTVU;
        if (swedpl89om7 == null) {
            SpeIa36AK.wMfnL4Ss("textShadowAlphaSlider");
            throw null;
        }
        swedpl89om7.VjuiSz15(CGCJaHsiIM.gF9zmS4);
        UI_swEDpL89Om swedpl89om8 = this.wMfnL4Ss;
        if (swedpl89om8 == null) {
            SpeIa36AK.wMfnL4Ss("textShadowPosXSlider");
            throw null;
        }
        swedpl89om8.VjuiSz15(CGCJaHsiIM.UHRdfFZU);
        UI_swEDpL89Om swedpl89om9 = this.UycxZ1sk;
        if (swedpl89om9 == null) {
            SpeIa36AK.wMfnL4Ss("textShadowPosYSlider");
            throw null;
        }
        swedpl89om9.VjuiSz15(CGCJaHsiIM.GKq38MfC);
        if (!LayerStyleManager.CGCJaHsiIM(wMfnL4Ss, UycxZ1sk, false).c3kDDFvK3) {
            zZMjorsI hwGIq433 = LayerStyleManager.hwGIq43(wMfnL4Ss);
            if (hwGIq433 == null) {
                r9 = false;
            } else {
                synchronized (hwGIq433) {
                    if (!hwGIq433.c3kDDFvK3) {
                        if (!LayerStyleManager.w0KhwPmH4(hwGIq433, "border_size")) {
                            r9 = false;
                        }
                    }
                }
            }
        }
        UI_BXbbrInk bXbbrInk2 = this.RgszFzzQd;
        if (bXbbrInk2 == null) {
            SpeIa36AK.wMfnL4Ss("textBorderHeader");
            throw null;
        }
        bXbbrInk2.VjuiSz15(CGCJaHsiIM.IIZXRTC, r9);
        LinearLayout linearLayout4 = this.GEi5BTC;
        if (linearLayout4 == null) {
            SpeIa36AK.wMfnL4Ss("textBorderBody");
            throw null;
        }
        linearLayout4.setVisibility(r9 ? 0 : 8);
        UI_BWDDQWP bwddqwp2 = this.G6qHT2S;
        if (bwddqwp2 == null) {
            SpeIa36AK.wMfnL4Ss("textBorderPosSegment");
            throw null;
        }
        int i2 = CGCJaHsiIM.sJLpDVHI;
        if (bwddqwp2.UHRdfFZU != i2) {
            bwddqwp2.UHRdfFZU = i2;
            bwddqwp2.CGCJaHsiIM();
        }
        UI_swEDpL89Om swedpl89om10 = this.b41aE3Xw6x;
        if (swedpl89om10 != null) {
            swedpl89om10.VjuiSz15(CGCJaHsiIM.be1UVu8);
        } else {
            SpeIa36AK.wMfnL4Ss("textBorderSizeSlider");
            throw null;
        }
    }

    public final void VjuiSz15(LinearLayout linearLayout, View view, int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (i > 0) {
            layoutParams.bottomMargin = KeyflawUiKit.UHRdfFZU(this.GNJJJSAf, i);
        }
        linearLayout.addView(view, layoutParams);
    }
}
