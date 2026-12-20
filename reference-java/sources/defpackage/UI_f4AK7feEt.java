package defpackage;

import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_f4AK7feEt implements View.OnClickListener {
    public final /* synthetic */ boolean CGCJaHsiIM;
    public final /* synthetic */ TextView DPcYq08IPM;
    public final /* synthetic */ TextView GKq38MfC;
    public final /* synthetic */ DataModel_dg5ilKKab GNJJJSAf;
    public final /* synthetic */ TextView IIZXRTC;
    public final /* synthetic */ TextView PQeTSVc;
    public final /* synthetic */ Graphics_gXUuvpNWDN TmbWSdE;
    public final /* synthetic */ DisplayMetrics UHRdfFZU;
    public final /* synthetic */ int VjuiSz15;
    public final /* synthetic */ boolean be1UVu8;
    public final /* synthetic */ LinearLayout c3kDDFvK3;
    public final /* synthetic */ TextView gF9zmS4;
    public final /* synthetic */ TextView hwGIq43;
    public final /* synthetic */ TextView[] iAaOLnv;
    public final /* synthetic */ int[] rebHBOT7M;
    public final /* synthetic */ ArrayList sJLpDVHI;
    public final /* synthetic */ TextView w0KhwPmH4;

    public /* synthetic */ UI_f4AK7feEt(int i, Graphics_gXUuvpNWDN gxuuvpnwdn, DataModel_dg5ilKKab dg5ilkkab, DisplayMetrics displayMetrics, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, ArrayList arrayList, boolean Ads_z, boolean z2, int[] iArr, TextView[] textViewArr) {
        this.VjuiSz15 = i;
        this.sJLpDVHI = arrayList;
        this.GNJJJSAf = dg5ilkkab;
        this.CGCJaHsiIM = Ads_z;
        this.gF9zmS4 = textView;
        this.UHRdfFZU = displayMetrics;
        this.GKq38MfC = textView2;
        this.c3kDDFvK3 = linearLayout;
        this.IIZXRTC = textView3;
        this.be1UVu8 = z2;
        this.PQeTSVc = textView4;
        this.hwGIq43 = textView5;
        this.w0KhwPmH4 = textView6;
        this.TmbWSdE = gxuuvpnwdn;
        this.rebHBOT7M = iArr;
        this.iAaOLnv = textViewArr;
        this.DPcYq08IPM = textView7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean Ads_z = false;
        switch (this.VjuiSz15) {
            case 0:
                boolean z2 = this.CGCJaHsiIM;
                if (z2) {
                    DataModel_dg5ilKKab dg5ilkkab = this.GNJJJSAf;
                    dg5ilkkab.VjuiSz15 = true;
                    MLInfer_YEM40JkT.OoSFfuaRsz(dg5ilkkab, z2, this.gF9zmS4, this.UHRdfFZU, this.GKq38MfC, this.c3kDDFvK3, this.sJLpDVHI, this.IIZXRTC, this.be1UVu8, this.PQeTSVc, this.hwGIq43, this.w0KhwPmH4, this.TmbWSdE, this.rebHBOT7M, this.iAaOLnv, this.DPcYq08IPM);
                    break;
                }
                break;
            case 1:
                DataModel_dg5ilKKab dg5ilkkab2 = this.GNJJJSAf;
                dg5ilkkab2.VjuiSz15 = false;
                MLInfer_YEM40JkT.OoSFfuaRsz(dg5ilkkab2, this.CGCJaHsiIM, this.gF9zmS4, this.UHRdfFZU, this.GKq38MfC, this.c3kDDFvK3, this.sJLpDVHI, this.IIZXRTC, this.be1UVu8, this.PQeTSVc, this.hwGIq43, this.w0KhwPmH4, this.TmbWSdE, this.rebHBOT7M, this.iAaOLnv, this.DPcYq08IPM);
                break;
            case 2:
                boolean z3 = !MotionBlurLayerManager.CGCJaHsiIM();
                ArrayList arrayList = this.sJLpDVHI;
                if (!arrayList.isEmpty()) {
                    MotionBlurLayerManager.GNJJJSAf(arrayList, z3);
                    MotionBlurLayerManager.GEi5BTC();
                }
                MLInfer_YEM40JkT.OoSFfuaRsz(this.GNJJJSAf, this.CGCJaHsiIM, this.gF9zmS4, this.UHRdfFZU, this.GKq38MfC, this.c3kDDFvK3, arrayList, this.IIZXRTC, this.be1UVu8, this.PQeTSVc, this.hwGIq43, this.w0KhwPmH4, this.TmbWSdE, this.rebHBOT7M, this.iAaOLnv, this.DPcYq08IPM);
                break;
            default:
                WeakReference weakReference = MotionBlurLayerManager.VjuiSz15;
                ArrayList arrayList2 = this.sJLpDVHI;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    if (MotionBlurLayerManager.VjuiSz15((String) obj, null)) {
                        Ads_z = true;
                    }
                }
                if (Ads_z) {
                    MotionBlurLayerManager.GEi5BTC();
                }
                MLInfer_YEM40JkT.OoSFfuaRsz(this.GNJJJSAf, this.CGCJaHsiIM, this.gF9zmS4, this.UHRdfFZU, this.GKq38MfC, this.c3kDDFvK3, arrayList2, this.IIZXRTC, this.be1UVu8, this.PQeTSVc, this.hwGIq43, this.w0KhwPmH4, this.TmbWSdE, this.rebHBOT7M, this.iAaOLnv, this.DPcYq08IPM);
                break;
        }
    }

    public /* synthetic */ UI_f4AK7feEt(DataModel_dg5ilKKab dg5ilkkab, boolean Ads_z, TextView textView, DisplayMetrics displayMetrics, TextView textView2, LinearLayout linearLayout, ArrayList arrayList, TextView textView3, boolean z2, TextView textView4, TextView textView5, TextView textView6, Graphics_gXUuvpNWDN gxuuvpnwdn, int[] iArr, TextView[] textViewArr, TextView textView7) {
        this.VjuiSz15 = 1;
        this.GNJJJSAf = dg5ilkkab;
        this.CGCJaHsiIM = Ads_z;
        this.gF9zmS4 = textView;
        this.UHRdfFZU = displayMetrics;
        this.GKq38MfC = textView2;
        this.c3kDDFvK3 = linearLayout;
        this.sJLpDVHI = arrayList;
        this.IIZXRTC = textView3;
        this.be1UVu8 = z2;
        this.PQeTSVc = textView4;
        this.hwGIq43 = textView5;
        this.w0KhwPmH4 = textView6;
        this.TmbWSdE = gxuuvpnwdn;
        this.rebHBOT7M = iArr;
        this.iAaOLnv = textViewArr;
        this.DPcYq08IPM = textView7;
    }

    public /* synthetic */ UI_f4AK7feEt(boolean Ads_z, DataModel_dg5ilKKab dg5ilkkab, TextView textView, DisplayMetrics displayMetrics, TextView textView2, LinearLayout linearLayout, ArrayList arrayList, TextView textView3, boolean z2, TextView textView4, TextView textView5, TextView textView6, Graphics_gXUuvpNWDN gxuuvpnwdn, int[] iArr, TextView[] textViewArr, TextView textView7) {
        this.VjuiSz15 = 0;
        this.CGCJaHsiIM = Ads_z;
        this.GNJJJSAf = dg5ilkkab;
        this.gF9zmS4 = textView;
        this.UHRdfFZU = displayMetrics;
        this.GKq38MfC = textView2;
        this.c3kDDFvK3 = linearLayout;
        this.sJLpDVHI = arrayList;
        this.IIZXRTC = textView3;
        this.be1UVu8 = z2;
        this.PQeTSVc = textView4;
        this.hwGIq43 = textView5;
        this.w0KhwPmH4 = textView6;
        this.TmbWSdE = gxuuvpnwdn;
        this.rebHBOT7M = iArr;
        this.iAaOLnv = textViewArr;
        this.DPcYq08IPM = textView7;
    }
}
