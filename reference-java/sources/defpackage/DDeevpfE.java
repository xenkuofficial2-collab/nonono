package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final /* synthetic */ class DDeevpfE implements HZG6iE9 {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ clnTCv2M ETXmI;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    public /* synthetic */ DDeevpfE(Context context, bcOBOeMNL bcoboemnl, clnTCv2M clntcv2m, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = context;
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = clntcv2m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ss1 ss1Var = FIgRr.f6rOkeW;
        clnTCv2M clntcv2m = this.ETXmI;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        Object[] objArr = 0;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    boolean ADIKda = a9wpCYS.ADIKda(context);
                    Object NypfFTf = a9wpCYS.NypfFTf();
                    if (ADIKda || NypfFTf == ss1Var) {
                        NypfFTf = new GI96cs(context, bcoboemnl, 0);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-235030345, new VCIQp(objArr == true ? 1 : 0, clntcv2m), a9wpCYS), a9wpCYS, 805306368, 510);
                    break;
                }
            default:
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!a9wpCYS2.EdgpIq(1 & intValue2, (intValue2 & 3) != 2)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    boolean ADIKda2 = a9wpCYS2.ADIKda(context);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (ADIKda2 || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new GI96cs(context, bcoboemnl, 2);
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    }
                    EffectDef_q6Jrxn.yzolvGg((OeH2scV0n) NypfFTf2, null, false, null, null, null, EffectDef_ahYTF0COw.ABtCvv(-811968685, new PoseTrack_X6DnFSA29(14, clntcv2m), a9wpCYS2), a9wpCYS2, 805306368, 510);
                    break;
                }
        }
        return rHta768t;
    }
}
