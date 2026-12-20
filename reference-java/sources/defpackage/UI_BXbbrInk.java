package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import com.alluka.keyflawx.style.LayerStyleManager;
import com.alluka.keyflawx.ui.KeyflawUiKit;
import java.util.List;

/* loaded from: classes3.dex */
public final class UI_BXbbrInk extends LinearLayout {
    public final Graphics_ky8XDadFdo[] CGCJaHsiIM;
    public int GKq38MfC;
    public final UI_GkfilAq GNJJJSAf;
    public boolean UHRdfFZU;
    public final DisplayMetrics VjuiSz15;
    public final Graphics_s9UpyvNYv gF9zmS4;

    /* JADX WARN: Type inference failed for: r11v11, types: [gTKrYiORc] */
    /* JADX WARN: Type inference failed for: r4v3, types: [gTKrYiORc] */
    /* JADX WARN: Type inference failed for: r6v0, types: [cDUMntD6] */
    public UI_BXbbrInk(Context context, boolean Ads_z, String str, final EjG2QWvA ejG2QWvA) {
        super(context);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.VjuiSz15 = displayMetrics;
        this.GKq38MfC = -16777216;
        setOrientation(0);
        setGravity(16);
        setLayoutParams(new LinearLayout.LayoutParams(-1, KeyflawUiKit.UHRdfFZU(displayMetrics, 40)));
        final int i = 0;
        UI_GkfilAq gkfilAq = new UI_GkfilAq(context, Ads_z, str, new View.OnClickListener() { // from class: gTKrYiORc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i) {
                    case 0:
                        EjG2QWvA ejG2QWvA2 = ejG2QWvA;
                        boolean z2 = this.UHRdfFZU;
                        switch (ejG2QWvA2.VjuiSz15) {
                            case 8:
                                String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(ejG2QWvA2.GNJJJSAf.CGCJaHsiIM);
                                if (wMfnL4Ss == null) {
                                    return;
                                }
                                long UycxZ1sk = LayerStyleManager.UycxZ1sk(ejG2QWvA2.GNJJJSAf.gF9zmS4);
                                if (wMfnL4Ss.length() != 0) {
                                    if (z2) {
                                        if (wMfnL4Ss.length() != 0) {
                                            zZMjorsI PQeTSVc = LayerStyleManager.PQeTSVc(wMfnL4Ss);
                                            synchronized (PQeTSVc) {
                                                PQeTSVc.VjuiSz15 = false;
                                                PQeTSVc.gF9zmS4 = TimelineKeyframeEngine.ezDzCv6;
                                            }
                                            LayerStyleManager.iAaOLnv();
                                        }
                                        String str2 = LayerStyleManager.GKq38MfC;
                                        if (str2 != null && DtCPkAhvHS.Zzys6L4(str2, "shadow_")) {
                                            LayerStyleManager.GNJJJSAf();
                                        }
                                    } else {
                                        zZMjorsI PQeTSVc2 = LayerStyleManager.PQeTSVc(wMfnL4Ss);
                                        synchronized (PQeTSVc2) {
                                            PQeTSVc2.VjuiSz15 = true;
                                            if (LayerStyleManager.GKq38MfC(PQeTSVc2, "shadow_alpha", UycxZ1sk) <= 0.01f) {
                                                PQeTSVc2.gF9zmS4 = 75.0f;
                                                List list = (List) PQeTSVc2.PQeTSVc.get("shadow_alpha");
                                                if (list != null && !list.isEmpty()) {
                                                    LayerStyleManager.f7PKgqLlb0(list, UycxZ1sk, 75.0f);
                                                }
                                            }
                                        }
                                        LayerStyleManager.iAaOLnv();
                                    }
                                }
                                if (!z2) {
                                    LayerStyleManager.sJLpDVHI("shadow_alpha");
                                }
                                ejG2QWvA2.GNJJJSAf.GNJJJSAf();
                                return;
                            default:
                                String wMfnL4Ss2 = LayerStyleManager.wMfnL4Ss(ejG2QWvA2.GNJJJSAf.CGCJaHsiIM);
                                if (wMfnL4Ss2 == null) {
                                    return;
                                }
                                long UycxZ1sk2 = LayerStyleManager.UycxZ1sk(ejG2QWvA2.GNJJJSAf.gF9zmS4);
                                if (wMfnL4Ss2.length() != 0) {
                                    if (z2) {
                                        if (wMfnL4Ss2.length() != 0) {
                                            zZMjorsI PQeTSVc3 = LayerStyleManager.PQeTSVc(wMfnL4Ss2);
                                            synchronized (PQeTSVc3) {
                                                PQeTSVc3.c3kDDFvK3 = false;
                                                PQeTSVc3.be1UVu8 = TimelineKeyframeEngine.ezDzCv6;
                                            }
                                            LayerStyleManager.iAaOLnv();
                                        }
                                        String str3 = LayerStyleManager.GKq38MfC;
                                        if (str3 != null && DtCPkAhvHS.Zzys6L4(str3, "border_")) {
                                            LayerStyleManager.GNJJJSAf();
                                        }
                                    } else {
                                        zZMjorsI PQeTSVc4 = LayerStyleManager.PQeTSVc(wMfnL4Ss2);
                                        synchronized (PQeTSVc4) {
                                            PQeTSVc4.c3kDDFvK3 = true;
                                            if (LayerStyleManager.GKq38MfC(PQeTSVc4, "border_size", UycxZ1sk2) <= 0.01f) {
                                                PQeTSVc4.be1UVu8 = 18.0f;
                                                List list2 = (List) PQeTSVc4.PQeTSVc.get("border_size");
                                                if (list2 != null && !list2.isEmpty()) {
                                                    LayerStyleManager.f7PKgqLlb0(list2, UycxZ1sk2, 18.0f);
                                                }
                                            }
                                        }
                                        LayerStyleManager.iAaOLnv();
                                    }
                                }
                                if (!z2) {
                                    LayerStyleManager.sJLpDVHI("border_size");
                                }
                                ejG2QWvA2.GNJJJSAf.GNJJJSAf();
                                return;
                        }
                    default:
                        EjG2QWvA ejG2QWvA3 = ejG2QWvA;
                        int i2 = this.GKq38MfC;
                        switch (ejG2QWvA3.VjuiSz15) {
                            case 8:
                                UI_F1y8PiV f1y8PiV = ejG2QWvA3.GNJJJSAf;
                                if (LayerStyleManager.wMfnL4Ss(f1y8PiV.CGCJaHsiIM) == null) {
                                    return;
                                }
                                LayerStyleManager.sJLpDVHI("shadow_color");
                                Graphics_YRGtOdXc.gF9zmS4(f1y8PiV.getContext(), "Shadow", i2, new EjG2QWvA(f1y8PiV, 7));
                                return;
                            default:
                                UI_F1y8PiV f1y8PiV2 = ejG2QWvA3.GNJJJSAf;
                                if (LayerStyleManager.wMfnL4Ss(f1y8PiV2.CGCJaHsiIM) == null) {
                                    return;
                                }
                                LayerStyleManager.sJLpDVHI("border_color");
                                Graphics_YRGtOdXc.gF9zmS4(f1y8PiV2.getContext(), "Border", i2, new EjG2QWvA(f1y8PiV2, 9));
                                return;
                        }
                }
            }
        });
        this.GNJJJSAf = gkfilAq;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(KeyflawUiKit.UHRdfFZU(displayMetrics, 92), KeyflawUiKit.UHRdfFZU(displayMetrics, 34));
        layoutParams.rightMargin = KeyflawUiKit.UHRdfFZU(displayMetrics, 10);
        addView(gkfilAq, layoutParams);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        int UHRdfFZU = KeyflawUiKit.UHRdfFZU(displayMetrics, 24);
        Graphics_ky8XDadFdo[] ky8xdadfdoArr = new Graphics_ky8XDadFdo[6];
        for (int i2 = 0; i2 < 6; i2++) {
            final int i3 = Graphics_YRGtOdXc.IIZXRTC[i2];
            Graphics_ky8XDadFdo ky8xdadfdo = new Graphics_ky8XDadFdo(context, i3, new View.OnClickListener() { // from class: cDUMntD6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EjG2QWvA ejG2QWvA2 = EjG2QWvA.this;
                    int i4 = i3;
                    switch (ejG2QWvA2.VjuiSz15) {
                        case 8:
                            UI_F1y8PiV f1y8PiV = ejG2QWvA2.GNJJJSAf;
                            String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(f1y8PiV.CGCJaHsiIM);
                            if (wMfnL4Ss != null) {
                                LayerStyleManager.b41aE3Xw6x(wMfnL4Ss, "shadow_color", i4, LayerStyleManager.UycxZ1sk(f1y8PiV.gF9zmS4));
                                LayerStyleManager.sJLpDVHI("shadow_color");
                                f1y8PiV.GNJJJSAf();
                                break;
                            }
                            break;
                        default:
                            UI_F1y8PiV f1y8PiV2 = ejG2QWvA2.GNJJJSAf;
                            String wMfnL4Ss2 = LayerStyleManager.wMfnL4Ss(f1y8PiV2.CGCJaHsiIM);
                            if (wMfnL4Ss2 != null) {
                                LayerStyleManager.b41aE3Xw6x(wMfnL4Ss2, "border_color", i4, LayerStyleManager.UycxZ1sk(f1y8PiV2.gF9zmS4));
                                LayerStyleManager.sJLpDVHI("border_color");
                                f1y8PiV2.GNJJJSAf();
                                break;
                            }
                            break;
                    }
                }
            });
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(UHRdfFZU, UHRdfFZU);
            if (i2 < 5) {
                layoutParams2.rightMargin = KeyflawUiKit.UHRdfFZU(this.VjuiSz15, 8);
            }
            linearLayout.addView(ky8xdadfdo, layoutParams2);
            ky8xdadfdoArr[i2] = ky8xdadfdo;
        }
        this.CGCJaHsiIM = ky8xdadfdoArr;
        addView(linearLayout, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final int i4 = 1;
        Graphics_s9UpyvNYv s9upyvnyv = new Graphics_s9UpyvNYv(context, new View.OnClickListener() { // from class: gTKrYiORc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i4) {
                    case 0:
                        EjG2QWvA ejG2QWvA2 = ejG2QWvA;
                        boolean z2 = this.UHRdfFZU;
                        switch (ejG2QWvA2.VjuiSz15) {
                            case 8:
                                String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(ejG2QWvA2.GNJJJSAf.CGCJaHsiIM);
                                if (wMfnL4Ss == null) {
                                    return;
                                }
                                long UycxZ1sk = LayerStyleManager.UycxZ1sk(ejG2QWvA2.GNJJJSAf.gF9zmS4);
                                if (wMfnL4Ss.length() != 0) {
                                    if (z2) {
                                        if (wMfnL4Ss.length() != 0) {
                                            zZMjorsI PQeTSVc = LayerStyleManager.PQeTSVc(wMfnL4Ss);
                                            synchronized (PQeTSVc) {
                                                PQeTSVc.VjuiSz15 = false;
                                                PQeTSVc.gF9zmS4 = TimelineKeyframeEngine.ezDzCv6;
                                            }
                                            LayerStyleManager.iAaOLnv();
                                        }
                                        String str2 = LayerStyleManager.GKq38MfC;
                                        if (str2 != null && DtCPkAhvHS.Zzys6L4(str2, "shadow_")) {
                                            LayerStyleManager.GNJJJSAf();
                                        }
                                    } else {
                                        zZMjorsI PQeTSVc2 = LayerStyleManager.PQeTSVc(wMfnL4Ss);
                                        synchronized (PQeTSVc2) {
                                            PQeTSVc2.VjuiSz15 = true;
                                            if (LayerStyleManager.GKq38MfC(PQeTSVc2, "shadow_alpha", UycxZ1sk) <= 0.01f) {
                                                PQeTSVc2.gF9zmS4 = 75.0f;
                                                List list = (List) PQeTSVc2.PQeTSVc.get("shadow_alpha");
                                                if (list != null && !list.isEmpty()) {
                                                    LayerStyleManager.f7PKgqLlb0(list, UycxZ1sk, 75.0f);
                                                }
                                            }
                                        }
                                        LayerStyleManager.iAaOLnv();
                                    }
                                }
                                if (!z2) {
                                    LayerStyleManager.sJLpDVHI("shadow_alpha");
                                }
                                ejG2QWvA2.GNJJJSAf.GNJJJSAf();
                                return;
                            default:
                                String wMfnL4Ss2 = LayerStyleManager.wMfnL4Ss(ejG2QWvA2.GNJJJSAf.CGCJaHsiIM);
                                if (wMfnL4Ss2 == null) {
                                    return;
                                }
                                long UycxZ1sk2 = LayerStyleManager.UycxZ1sk(ejG2QWvA2.GNJJJSAf.gF9zmS4);
                                if (wMfnL4Ss2.length() != 0) {
                                    if (z2) {
                                        if (wMfnL4Ss2.length() != 0) {
                                            zZMjorsI PQeTSVc3 = LayerStyleManager.PQeTSVc(wMfnL4Ss2);
                                            synchronized (PQeTSVc3) {
                                                PQeTSVc3.c3kDDFvK3 = false;
                                                PQeTSVc3.be1UVu8 = TimelineKeyframeEngine.ezDzCv6;
                                            }
                                            LayerStyleManager.iAaOLnv();
                                        }
                                        String str3 = LayerStyleManager.GKq38MfC;
                                        if (str3 != null && DtCPkAhvHS.Zzys6L4(str3, "border_")) {
                                            LayerStyleManager.GNJJJSAf();
                                        }
                                    } else {
                                        zZMjorsI PQeTSVc4 = LayerStyleManager.PQeTSVc(wMfnL4Ss2);
                                        synchronized (PQeTSVc4) {
                                            PQeTSVc4.c3kDDFvK3 = true;
                                            if (LayerStyleManager.GKq38MfC(PQeTSVc4, "border_size", UycxZ1sk2) <= 0.01f) {
                                                PQeTSVc4.be1UVu8 = 18.0f;
                                                List list2 = (List) PQeTSVc4.PQeTSVc.get("border_size");
                                                if (list2 != null && !list2.isEmpty()) {
                                                    LayerStyleManager.f7PKgqLlb0(list2, UycxZ1sk2, 18.0f);
                                                }
                                            }
                                        }
                                        LayerStyleManager.iAaOLnv();
                                    }
                                }
                                if (!z2) {
                                    LayerStyleManager.sJLpDVHI("border_size");
                                }
                                ejG2QWvA2.GNJJJSAf.GNJJJSAf();
                                return;
                        }
                    default:
                        EjG2QWvA ejG2QWvA3 = ejG2QWvA;
                        int i22 = this.GKq38MfC;
                        switch (ejG2QWvA3.VjuiSz15) {
                            case 8:
                                UI_F1y8PiV f1y8PiV = ejG2QWvA3.GNJJJSAf;
                                if (LayerStyleManager.wMfnL4Ss(f1y8PiV.CGCJaHsiIM) == null) {
                                    return;
                                }
                                LayerStyleManager.sJLpDVHI("shadow_color");
                                Graphics_YRGtOdXc.gF9zmS4(f1y8PiV.getContext(), "Shadow", i22, new EjG2QWvA(f1y8PiV, 7));
                                return;
                            default:
                                UI_F1y8PiV f1y8PiV2 = ejG2QWvA3.GNJJJSAf;
                                if (LayerStyleManager.wMfnL4Ss(f1y8PiV2.CGCJaHsiIM) == null) {
                                    return;
                                }
                                LayerStyleManager.sJLpDVHI("border_color");
                                Graphics_YRGtOdXc.gF9zmS4(f1y8PiV2.getContext(), "Border", i22, new EjG2QWvA(f1y8PiV2, 9));
                                return;
                        }
                }
            }
        });
        this.gF9zmS4 = s9upyvnyv;
        int UHRdfFZU2 = KeyflawUiKit.UHRdfFZU(this.VjuiSz15, 26);
        addView(s9upyvnyv, new LinearLayout.LayoutParams(UHRdfFZU2, UHRdfFZU2));
    }

    public final void VjuiSz15(int i, boolean Ads_z) {
        this.UHRdfFZU = Ads_z;
        this.GKq38MfC = i | (-16777216);
        UI_GkfilAq gkfilAq = this.GNJJJSAf;
        if (gkfilAq.gF9zmS4 != Ads_z) {
            gkfilAq.gF9zmS4 = Ads_z;
            gkfilAq.VjuiSz15();
        }
        Graphics_ky8XDadFdo[] ky8xdadfdoArr = this.CGCJaHsiIM;
        int length = ky8xdadfdoArr.length;
        boolean z2 = false;
        boolean z3 = false;
        for (int i2 = 0; i2 < length; i2++) {
            boolean Ads_z4 = Ads_z && (Graphics_YRGtOdXc.IIZXRTC[i2] & 16777215) == (16777215 & this.GKq38MfC);
            if (Ads_z4) {
                z3 = true;
            }
            Graphics_ky8XDadFdo ky8xdadfdo = ky8xdadfdoArr[i2];
            if (ky8xdadfdo.UHRdfFZU != Ads_z || ky8xdadfdo.GKq38MfC != Ads_z4) {
                ky8xdadfdo.UHRdfFZU = Ads_z;
                ky8xdadfdo.GKq38MfC = Ads_z4;
                ky8xdadfdo.invalidate();
            }
        }
        int i3 = this.GKq38MfC;
        if (Ads_z && !z3) {
            z2 = true;
        }
        int i4 = i3 | (-16777216);
        Graphics_s9UpyvNYv s9upyvnyv = this.gF9zmS4;
        if (s9upyvnyv.gF9zmS4 == Ads_z && s9upyvnyv.UHRdfFZU == i4 && s9upyvnyv.GKq38MfC == z2) {
            return;
        }
        s9upyvnyv.gF9zmS4 = Ads_z;
        s9upyvnyv.UHRdfFZU = i4;
        s9upyvnyv.GKq38MfC = z2;
        s9upyvnyv.invalidate();
    }
}
