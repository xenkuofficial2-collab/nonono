package defpackage;

/* loaded from: classes.dex */
public final class ZZjV3Z9cm extends VpuE4n implements OeH2scV0n {
    public final /* synthetic */ oXayg AAWjF6fH;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ G03L4g QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ZZjV3Z9cm(oXayg oxayg, G03L4g g03L4g, long j) {
        super(0);
        this.AAWjF6fH = oxayg;
        this.QVd7WzeM = g03L4g;
        this.ETXmI = j;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        ECyBJ4 yAWRFT8N;
        NLYXu nLYXu = this.AAWjF6fH.LyrUgTu;
        z8QOJ z8qoj = null;
        if (EffectDef_wMIEmhTEE.rhcemTaC(nLYXu.f6rOkeW) || nLYXu.ezDzCv6) {
            S5IhT s5IhT = nLYXu.f6rOkeW().u7AVZt5;
            if (s5IhT != null) {
                z8qoj = s5IhT.rGxYDgGQl;
            }
        } else {
            S5IhT s5IhT2 = nLYXu.f6rOkeW().u7AVZt5;
            if (s5IhT2 != null && (yAWRFT8N = s5IhT2.yAWRFT8N()) != null) {
                z8qoj = yAWRFT8N.rGxYDgGQl;
            }
        }
        if (z8qoj == null) {
            z8qoj = ((Graphics_x1Yof7A) this.QVd7WzeM).getPlacementScope();
        }
        ECyBJ4 yAWRFT8N2 = nLYXu.f6rOkeW().yAWRFT8N();
        yAWRFT8N2.getClass();
        z8QOJ.ADIKda(z8qoj, yAWRFT8N2, this.ETXmI);
        return RHta768t.f6rOkeW;
    }
}
