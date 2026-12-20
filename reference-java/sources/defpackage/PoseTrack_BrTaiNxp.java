package defpackage;

import androidx.compose.foundation.gestures.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_BrTaiNxp implements GDlMcAC {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ fz3a4 QVd7WzeM;

    public PoseTrack_BrTaiNxp(fz3a4 fz3a4Var, PoseTrack_GAL5vw gAL5vw, boolean Ads_z) {
        this.QVd7WzeM = fz3a4Var;
        this.ETXmI = gAL5vw;
        this.AAWjF6fH = Ads_z;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        Object obj4 = this.ETXmI;
        switch (i) {
            case 0:
                ((Number) obj3).intValue();
                PoseTrack_Ecl51LNZV.f6rOkeW.f6rOkeW(this.QVd7WzeM, null, (PoseTrack_GAL5vw) obj4, this.AAWjF6fH, 0L, (PoseTrack_A9wpCYS) obj2, 196608);
                return RHta768t.f6rOkeW;
            default:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                xPzoRE xpzore = (xPzoRE) obj4;
                DataModel_V5wTnZ v5wTnZ = xpzore.UgSSdblux;
                a9wpCYS.rinpGNjq6(805428266);
                boolean Ads_z = ((m2OfPOg7) v5wTnZ.getValue()) == m2OfPOg7.ADIKda || !(a9wpCYS.QVd7WzeM(RyRPy.LyrUgTu) == bf7HG.AAWjF6fH);
                boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(xpzore);
                Object NypfFTf = a9wpCYS.NypfFTf();
                ss1 ss1Var = FIgRr.f6rOkeW;
                if (HFMOOd6dn || NypfFTf == ss1Var) {
                    NypfFTf = new SCODRa(8, xpzore);
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                BjKJWH K9OlLG = EffectDef_bapWYK.K9OlLG((dLG4I) NypfFTf, a9wpCYS);
                boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(K9OlLG) | a9wpCYS.HFMOOd6dn(xpzore);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                    NypfFTf2 = new UiFqJuE(K9OlLG, xpzore);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU((UiFqJuE) NypfFTf2, (m2OfPOg7) v5wTnZ.getValue(), this.AAWjF6fH && xpzore.whjgU.HFMOOd6dn() != TimelineKeyframeEngine.ezDzCv6, Ads_z, this.QVd7WzeM, 16);
                a9wpCYS.VqSO4Lt(false);
                return whjgU;
        }
    }

    public PoseTrack_BrTaiNxp(xPzoRE xpzore, boolean Ads_z, fz3a4 fz3a4Var) {
        this.ETXmI = xpzore;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = fz3a4Var;
    }
}
