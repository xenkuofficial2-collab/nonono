package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class RqU3d4l implements dLG4I {
    public final /* synthetic */ DataModel_j7erPF AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ RqU3d4l(DataModel_j7erPF j7erpf, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = j7erpf;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        DataModel_j7erPF j7erpf = this.AAWjF6fH;
        switch (i) {
            case 0:
                j7erpf.ADIKda(((Float) obj).floatValue());
                return rHta768t;
            case 1:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                float HFMOOd6dn = j7erpf.HFMOOd6dn();
                Float valueOf = Float.valueOf(HFMOOd6dn);
                if (Float.isNaN(HFMOOd6dn)) {
                    valueOf = null;
                }
                float floatValue = valueOf != null ? valueOf.floatValue() : Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f;
                float JYycKj = gH189hEdB.JYycKj(PoseTrack_smRyB1C.ezDzCv6);
                OEaAD f6rOkeW = Z4fwu.f6rOkeW();
                f6rOkeW.AAWjF6fH(floatValue - JYycKj, TimelineKeyframeEngine.ezDzCv6);
                f6rOkeW.ADIKda(JYycKj + floatValue, TimelineKeyframeEngine.ezDzCv6);
                f6rOkeW.ADIKda(floatValue, Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                f6rOkeW.UgSSdblux();
                GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW, XcKdE5p6S.K9OlLG, TimelineKeyframeEngine.ezDzCv6, null, 60);
                return rHta768t;
            case 2:
                j7erpf.ADIKda(((Float) obj).floatValue());
                return rHta768t;
            case 3:
                j7erpf.ADIKda(((Float) obj).floatValue());
                return rHta768t;
            case 4:
                ((RIs4oPKOG) obj).getClass();
                return new Lk9JHt1hY(((int) j7erpf.HFMOOd6dn()) & 4294967295L);
            default:
                j7erpf.ADIKda(((Float) obj).floatValue());
                return rHta768t;
        }
    }
}
