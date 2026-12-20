package defpackage;

import androidx.compose.ui.draw.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_OVQN85 implements GDlMcAC {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object QVd7WzeM;

    public PoseTrack_OVQN85(OeH2scV0n oeH2scV0n, boolean Ads_z) {
        this.QVd7WzeM = oeH2scV0n;
        this.AAWjF6fH = Ads_z;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        Object obj4 = this.QVd7WzeM;
        switch (i) {
            case 0:
                xxxBs8 xxxbs8 = (xxxBs8) obj;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                ((Number) obj3).intValue();
                a9wpCYS.rinpGNjq6(-196777734);
                final long j = ((R9hGpsRM) a9wpCYS.QVd7WzeM(pThg53.f6rOkeW)).f6rOkeW;
                final OeH2scV0n oeH2scV0n = (OeH2scV0n) obj4;
                boolean UgSSdblux = a9wpCYS.UgSSdblux(j) | a9wpCYS.HFMOOd6dn(oeH2scV0n);
                final boolean Ads_z = this.AAWjF6fH;
                boolean pCMOplmOO = UgSSdblux | a9wpCYS.pCMOplmOO(Ads_z);
                Object NypfFTf = a9wpCYS.NypfFTf();
                if (pCMOplmOO || NypfFTf == FIgRr.f6rOkeW) {
                    NypfFTf = new dLG4I() { // from class: ycOtFwB
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj5) {
                            l1ghD0sf l1ghd0sf = (l1ghD0sf) obj5;
                            return l1ghd0sf.whjgU(new yo9YStZ(oeH2scV0n, Ads_z, EffectDef_merbN6e.u7AVZt5(l1ghd0sf, Float.intBitsToFloat((int) (l1ghd0sf.ADIKda.l844Z() >> 32)) / 2.0f), new Graphics_AWCbWhO(j, 5)));
                        }
                    };
                    a9wpCYS.IlzY9q(NypfFTf);
                }
                xxxBs8 whjgU = MediaCodec_X5PRUel.whjgU(xxxbs8, (dLG4I) NypfFTf);
                a9wpCYS.VqSO4Lt(false);
                return whjgU;
            default:
                int intValue = ((Number) obj3).intValue();
                boolean z2 = this.AAWjF6fH;
                PoseTrack_Ecl51LNZV.f6rOkeW.whjgU((jQluvKfRB) obj, null, z2, (PoseTrack_GAL5vw) obj4, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (PoseTrack_A9wpCYS) obj2, (intValue & 14) | 100663296);
                return RHta768t.f6rOkeW;
        }
    }

    public PoseTrack_OVQN85(boolean Ads_z, PoseTrack_GAL5vw gAL5vw) {
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = gAL5vw;
    }
}
