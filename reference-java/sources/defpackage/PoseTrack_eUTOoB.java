package defpackage;

import androidx.compose.foundation.layout.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_eUTOoB implements GDlMcAC {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ PoseTrack_eUTOoB(igZqu igzqu, boolean Ads_z) {
        this.ADIKda = 1;
        this.QVd7WzeM = igzqu;
        this.AAWjF6fH = Ads_z;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        switch (i) {
            case 0:
                String str = (String) obj4;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((ZVGjb) obj).getClass();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    AudioDecodeAAC_Merged.pCMOplmOO(str, MediaCodec_X5PRUel.K9OlLG(Ag92vGOx1.f6rOkeW, 6.0f, TimelineKeyframeEngine.ezDzCv6, 2), Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl, EffectDef_swMCD5Wa.kYyJL6z(13), ZSYDwg6.wZgCypW, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 27696, 992);
                    break;
                }
            case 1:
                QfjWaFuW1 qfjWaFuW1 = (igZqu) obj4;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 17) != 16)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    PoseTrack_SOH0xex.whjgU((String) ((dLG4I) qfjWaFuW1).invoke(Ads_z ? "Hide Handles" : "Show Handles"), null, 0L, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 24576, 0, 262126);
                    break;
                }
            default:
                dLG4I dlg4i = (dLG4I) obj4;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (!a9wpCYS3.EdgpIq(intValue3 & 1, (intValue3 & 17) != 16)) {
                    a9wpCYS3.VIhQS3();
                    break;
                } else {
                    boolean HFMOOd6dn = a9wpCYS3.HFMOOd6dn(dlg4i) | a9wpCYS3.pCMOplmOO(Ads_z);
                    Object NypfFTf = a9wpCYS3.NypfFTf();
                    if (HFMOOd6dn || NypfFTf == FIgRr.f6rOkeW) {
                        NypfFTf = new QVZ6rHbb6(6, dlg4i, Ads_z);
                        a9wpCYS3.IlzY9q(NypfFTf);
                    }
                    PoseTrack_uQ1bq0.HFMOOd6dn(Ads_z, (OeH2scV0n) NypfFTf, a9wpCYS3, 0);
                    break;
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ PoseTrack_eUTOoB(boolean Ads_z, Object obj, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = obj;
    }
}
