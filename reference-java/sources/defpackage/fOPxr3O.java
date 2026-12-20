package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class fOPxr3O implements dLG4I {
    public final /* synthetic */ DataModel_rDGEZzxE AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ fOPxr3O(DataModel_rDGEZzxE rdgezzxe, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = rdgezzxe;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        DataModel_rDGEZzxE rdgezzxe = this.AAWjF6fH;
        switch (i) {
            case 0:
                rdgezzxe.ADIKda(((Integer) obj).intValue());
                break;
            case 1:
                rdgezzxe.ADIKda(((Integer) obj).intValue());
                break;
            case 2:
                rdgezzxe.ADIKda(((Integer) obj).intValue());
                break;
            case 3:
                rdgezzxe.ADIKda((int) (((YycEtMW9G) obj).f6rOkeW & 4294967295L));
                break;
            case 4:
                rdgezzxe.ADIKda((int) (((YycEtMW9G) obj).f6rOkeW & 4294967295L));
                break;
            case 5:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                if (rdgezzxe.HFMOOd6dn() >= 0) {
                    float JYycKj = gH189hEdB.JYycKj(12.0f) / 2.0f;
                    float HFMOOd6dn = rdgezzxe.HFMOOd6dn();
                    OEaAD f6rOkeW = Z4fwu.f6rOkeW();
                    f6rOkeW.AAWjF6fH(HFMOOd6dn - JYycKj, Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                    f6rOkeW.ADIKda(JYycKj + HFMOOd6dn, Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                    f6rOkeW.ADIKda(HFMOOd6dn, TimelineKeyframeEngine.ezDzCv6);
                    f6rOkeW.UgSSdblux();
                    GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW, XcKdE5p6S.K9OlLG, TimelineKeyframeEngine.ezDzCv6, null, 60);
                    break;
                }
                break;
            default:
                rdgezzxe.ADIKda((int) (((YycEtMW9G) obj).f6rOkeW & 4294967295L));
                break;
        }
        return rHta768t;
    }
}
