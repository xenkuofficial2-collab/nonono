package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class f5wae {
    public static final uTZMx f6rOkeW = new uTZMx(EffectDef_kpF3wsvz.ezDzCv6, DepthMeshTextureRenderer.LjzdkTaiR);

    public static final uTZMx f6rOkeW(satMbpofb satmbpofb, NcUaWNd ncUaWNd, PoseTrack_A9wpCYS a9wpCYS, int i) {
        if (satmbpofb.equals(EffectDef_kpF3wsvz.ezDzCv6) && ncUaWNd.equals(DepthMeshTextureRenderer.LjzdkTaiR)) {
            a9wpCYS.rinpGNjq6(-1446569784);
            a9wpCYS.VqSO4Lt(false);
            return f6rOkeW;
        }
        a9wpCYS.rinpGNjq6(-1446515937);
        boolean Ads_z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(satmbpofb)) || (i & 6) == 4;
        if ((((i & Token.DOT) ^ 48) <= 32 || !a9wpCYS.HFMOOd6dn(ncUaWNd)) && (i & 48) != 32) {
            Ads_z = false;
        }
        boolean z3 = z2 | Ads_z;
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (z3 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new uTZMx(satmbpofb, ncUaWNd);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        uTZMx utzmx = (uTZMx) NypfFTf;
        a9wpCYS.VqSO4Lt(false);
        return utzmx;
    }
}
