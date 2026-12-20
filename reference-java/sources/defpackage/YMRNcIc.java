package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class YMRNcIc implements dLG4I {
    public final /* synthetic */ dBb5moj AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ YMRNcIc(dBb5moj dbb5moj, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dbb5moj;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        dBb5moj dbb5moj = this.AAWjF6fH;
        qSOxjOR2 qsoxjor2 = (qSOxjOR2) obj;
        switch (i) {
            case 0:
                WorkMgr_xPpWBp xppwbp = dbb5moj.ul9uLJUM;
                float HFMOOd6dn = ((DataModel_j7erPF) xppwbp.AAWjF6fH).HFMOOd6dn();
                float ezDzCv6 = xppwbp.UgSSdblux().ezDzCv6();
                float f = HFMOOd6dn < ezDzCv6 ? ezDzCv6 - HFMOOd6dn : 0.0f;
                qsoxjor2.K9OlLG(f > TimelineKeyframeEngine.ezDzCv6 ? 1.0f / ((Float.intBitsToFloat((int) (qsoxjor2.u7AVZt5 & 4294967295L)) + f) / Float.intBitsToFloat((int) (4294967295L & qsoxjor2.u7AVZt5))) : 1.0f);
                qsoxjor2.LjzdkTaiR(PoseTrack_uoUWWh.ul9uLJUM(0.5f, TimelineKeyframeEngine.ezDzCv6));
                break;
            default:
                WorkMgr_xPpWBp xppwbp2 = dbb5moj.ul9uLJUM;
                float HFMOOd6dn2 = ((DataModel_j7erPF) xppwbp2.AAWjF6fH).HFMOOd6dn();
                float ezDzCv62 = xppwbp2.UgSSdblux().ezDzCv6();
                float f2 = HFMOOd6dn2 < ezDzCv62 ? ezDzCv62 - HFMOOd6dn2 : 0.0f;
                qsoxjor2.K9OlLG(f2 > TimelineKeyframeEngine.ezDzCv6 ? (Float.intBitsToFloat((int) (qsoxjor2.u7AVZt5 & 4294967295L)) + f2) / Float.intBitsToFloat((int) (4294967295L & qsoxjor2.u7AVZt5)) : 1.0f);
                qsoxjor2.LjzdkTaiR(PoseTrack_uoUWWh.ul9uLJUM(0.5f, TimelineKeyframeEngine.ezDzCv6));
                break;
        }
        return rHta768t;
    }
}
