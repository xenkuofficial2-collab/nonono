package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class SirIUQ implements OeH2scV0n {
    public final /* synthetic */ LdWOjI AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ SirIUQ(LdWOjI ldWOjI, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = ldWOjI;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        LdWOjI ldWOjI = this.AAWjF6fH;
        switch (i) {
            case 0:
                KxiFb kxiFb = (KxiFb) GLRender_Nah0nt.u7AVZt5(ldWOjI, Jw7CVvN.f6rOkeW);
                PoseTrack_G7Hn2 g7Hn2 = ldWOjI.YjE2wtb2;
                if (kxiFb == null) {
                    if (g7Hn2 != null) {
                        ldWOjI.tDwmhV29(g7Hn2);
                    }
                    ldWOjI.YjE2wtb2 = null;
                } else if (g7Hn2 == null) {
                    uTRiuyr utriuyr = new uTRiuyr(ldWOjI);
                    SirIUQ sirIUQ = new SirIUQ(ldWOjI, 1);
                    fz3a4 fz3a4Var = ldWOjI.u7AVZt5;
                    boolean Ads_z = ldWOjI.nccOKIk2y;
                    float f = ldWOjI.efpUr;
                    vMk1WY vmk1wy = Jqdj66pz.f6rOkeW;
                    PoseTrack_G7Hn2 g7Hn22 = new PoseTrack_G7Hn2(fz3a4Var, Ads_z, f, utriuyr, sirIUQ);
                    ldWOjI.SVzd8(g7Hn22);
                    ldWOjI.YjE2wtb2 = g7Hn22;
                }
                return RHta768t.f6rOkeW;
            default:
                return EffectDef_a21.ezDzCv6;
        }
    }
}
