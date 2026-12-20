package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.alluka.keyflawx.style.LayerStyleManager;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_qouyht6jQG implements View.OnClickListener {
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ UI_qouyht6jQG(int i, Object obj) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.VjuiSz15) {
            case 0:
                EjG2QWvA ejG2QWvA = (EjG2QWvA) this.GNJJJSAf;
                switch (ejG2QWvA.VjuiSz15) {
                    case 1:
                        UI_F1y8PiV f1y8PiV = ejG2QWvA.GNJJJSAf;
                        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(f1y8PiV.CGCJaHsiIM);
                        if (wMfnL4Ss != null) {
                            LayerStyleManager.sJLpDVHI("shadow_color");
                            Graphics_YRGtOdXc.gF9zmS4(f1y8PiV.getContext(), "Shadow", LayerStyleManager.CGCJaHsiIM(wMfnL4Ss, LayerStyleManager.UycxZ1sk(f1y8PiV.gF9zmS4), true).GNJJJSAf, new EjG2QWvA(f1y8PiV, 0));
                            break;
                        }
                        break;
                    default:
                        UI_F1y8PiV f1y8PiV2 = ejG2QWvA.GNJJJSAf;
                        String wMfnL4Ss2 = LayerStyleManager.wMfnL4Ss(f1y8PiV2.CGCJaHsiIM);
                        if (wMfnL4Ss2 != null) {
                            LayerStyleManager.sJLpDVHI("border_color");
                            Graphics_YRGtOdXc.gF9zmS4(f1y8PiV2.getContext(), "Border", LayerStyleManager.CGCJaHsiIM(wMfnL4Ss2, LayerStyleManager.UycxZ1sk(f1y8PiV2.gF9zmS4), true).IIZXRTC, new EjG2QWvA(f1y8PiV2, 3));
                            break;
                        }
                        break;
                }
            case 1:
                Graphics_uZ2p6y15w uz2p6y15w = (Graphics_uZ2p6y15w) this.GNJJJSAf;
                uz2p6y15w.CGCJaHsiIM = !uz2p6y15w.CGCJaHsiIM;
                uz2p6y15w.UHRdfFZU = uz2p6y15w.gF9zmS4;
                uz2p6y15w.GKq38MfC = System.nanoTime();
                uz2p6y15w.invalidate();
                EjG2QWvA ejG2QWvA2 = uz2p6y15w.c3kDDFvK3;
                if (ejG2QWvA2 != null) {
                    boolean Ads_z = uz2p6y15w.CGCJaHsiIM;
                    switch (ejG2QWvA2.VjuiSz15) {
                        case 2:
                            String wMfnL4Ss3 = LayerStyleManager.wMfnL4Ss(ejG2QWvA2.GNJJJSAf.CGCJaHsiIM);
                            if (wMfnL4Ss3 != null) {
                                LayerStyleManager.Pklcmu2(wMfnL4Ss3, Ads_z);
                                String str = LayerStyleManager.GKq38MfC;
                                if (Ads_z) {
                                    LayerStyleManager.sJLpDVHI("shadow_size");
                                } else if (str != null && DtCPkAhvHS.Zzys6L4(str, "shadow_")) {
                                    LayerStyleManager.GNJJJSAf();
                                }
                                ejG2QWvA2.GNJJJSAf.GNJJJSAf();
                                break;
                            }
                            break;
                        default:
                            String wMfnL4Ss4 = LayerStyleManager.wMfnL4Ss(ejG2QWvA2.GNJJJSAf.CGCJaHsiIM);
                            if (wMfnL4Ss4 != null) {
                                LayerStyleManager.GEi5BTC(wMfnL4Ss4, Ads_z);
                                String str2 = LayerStyleManager.GKq38MfC;
                                if (Ads_z) {
                                    LayerStyleManager.sJLpDVHI("border_size");
                                } else if (str2 != null && DtCPkAhvHS.Zzys6L4(str2, "border_")) {
                                    LayerStyleManager.GNJJJSAf();
                                }
                                ejG2QWvA2.GNJJJSAf.GNJJJSAf();
                                break;
                            }
                            break;
                    }
                }
                break;
            default:
                Activity activity = (Activity) this.GNJJJSAf;
                try {
                    Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.addCategory("android.intent.category.OPENABLE");
                    intent.setType("*/*");
                    intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/zip", "application/octet-stream", "*/*"});
                    activity.startActivityForResult(intent, 24446);
                    break;
                } catch (Throwable th) {
                    String str3 = "Cannot open file picker: " + th.getMessage();
                    UI_jTFKwsnk9.CGCJaHsiIM(str3, true);
                    UI_mkTB6dO.be1UVu8(str3);
                }
        }
    }
}
