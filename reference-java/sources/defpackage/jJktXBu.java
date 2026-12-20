package defpackage;

/* loaded from: classes3.dex */
public final class jJktXBu implements Runnable {
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;

    public /* synthetic */ jJktXBu(int i, Object obj) {
        this.VjuiSz15 = i;
        this.GNJJJSAf = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.VjuiSz15) {
            case 0:
                Graphics_EwMUiDf ewMUiDf = (Graphics_EwMUiDf) this.GNJJJSAf;
                if (ewMUiDf.iAaOLnv && !ewMUiDf.sJLpDVHI && ewMUiDf.getParent() != null) {
                    int i = ewMUiDf.DPcYq08IPM;
                    long nanoTime = System.nanoTime();
                    float max = Math.max(0.004f, Math.min(0.032f, (nanoTime - ewMUiDf.rebHBOT7M) / 1.0E9f));
                    ewMUiDf.rebHBOT7M = nanoTime;
                    float f = (ewMUiDf.TmbWSdE * max) + ewMUiDf.GKq38MfC;
                    float f2 = ewMUiDf.GNJJJSAf;
                    float min = Math.min(f2, f);
                    float f3 = ewMUiDf.VjuiSz15;
                    float max2 = Math.max(f3, min);
                    ewMUiDf.GKq38MfC = max2;
                    ewMUiDf.invalidate();
                    ewMUiDf.CGCJaHsiIM(false);
                    float exp = ewMUiDf.TmbWSdE * ((float) Math.exp(max * (-7.0d)));
                    ewMUiDf.TmbWSdE = exp;
                    if ((max2 <= f3 + 0.001f && exp < TimelineKeyframeEngine.ezDzCv6) || ((max2 >= f2 - 0.001f && exp > TimelineKeyframeEngine.ezDzCv6) || Math.abs(exp) < 2.5f)) {
                        ewMUiDf.iAaOLnv = false;
                        ewMUiDf.TmbWSdE = TimelineKeyframeEngine.ezDzCv6;
                        float max3 = Math.max(f3, Math.min(f2, SpeIa36AK.DPcYq08IPM(ewMUiDf.GKq38MfC)));
                        if (Math.abs(max3 - ewMUiDf.GKq38MfC) > 0.001f) {
                            ewMUiDf.GKq38MfC = max3;
                            ewMUiDf.invalidate();
                        }
                        ewMUiDf.CGCJaHsiIM(true);
                        break;
                    } else if (ewMUiDf.DPcYq08IPM == i) {
                        ewMUiDf.postDelayed(this, 12L);
                        break;
                    }
                } else {
                    ewMUiDf.iAaOLnv = false;
                    break;
                }
                break;
            default:
                if (((nxVuPiezEV) this.GNJJJSAf).CGCJaHsiIM) {
                    nxVuPiezEV nxvupiezev = (nxVuPiezEV) this.GNJJJSAf;
                    nxvupiezev.getClass();
                    nxvupiezev.UHRdfFZU.execute(new Net_hVmNpvfJju(5, nxvupiezev, null));
                    ((nxVuPiezEV) this.GNJJJSAf).GKq38MfC.postDelayed(this, 300000L);
                    break;
                }
                break;
        }
    }
}
