package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_eVlSB implements PointerInputEventHandler {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ bcOBOeMNL ADIKda;
    public final /* synthetic */ bcOBOeMNL HFMOOd6dn;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;
    public final /* synthetic */ DataModel_rDGEZzxE UgSSdblux;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ DataModel_ku1nCC8J f6rOkeW;
    public final /* synthetic */ DataModel_rDGEZzxE l844Z;
    public final /* synthetic */ float pCMOplmOO;
    public final /* synthetic */ DataModel_rDGEZzxE ul9uLJUM;
    public final /* synthetic */ bcOBOeMNL whjgU;

    public PoseTrack_eVlSB(DataModel_ku1nCC8J ku1ncc8j, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, DataModel_rDGEZzxE rdgezzxe, DataModel_rDGEZzxE rdgezzxe2, DataModel_rDGEZzxE rdgezzxe3, bcOBOeMNL bcoboemnl3, float f, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6) {
        this.f6rOkeW = ku1ncc8j;
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = bcoboemnl2;
        this.ul9uLJUM = rdgezzxe;
        this.l844Z = rdgezzxe2;
        this.UgSSdblux = rdgezzxe3;
        this.HFMOOd6dn = bcoboemnl3;
        this.pCMOplmOO = f;
        this.ADIKda = bcoboemnl4;
        this.AAWjF6fH = bcoboemnl5;
        this.QVd7WzeM = bcoboemnl6;
    }

    public static final void f6rOkeW(DataModel_aPtHE apthe, DataModel_aPtHE apthe2, bcOBOeMNL bcoboemnl, DataModel_rDGEZzxE rdgezzxe, bcOBOeMNL bcoboemnl2, DataModel_rDGEZzxE rdgezzxe2, float f, float f2) {
        apthe.ADIKda += f;
        float f3 = apthe2.ADIKda + f2;
        apthe2.ADIKda = f3;
        float f4 = apthe.ADIKda;
        int i = (int) f4;
        int i2 = (int) f3;
        apthe.ADIKda = f4 - i;
        apthe2.ADIKda -= i2;
        EffectDef_dw.LyrUgTu(bcoboemnl, rdgezzxe, bcoboemnl2, rdgezzxe2, i, i2);
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        DataModel_aPtHE apthe = new DataModel_aPtHE();
        DataModel_aPtHE apthe2 = new DataModel_aPtHE();
        DataModel_aPtHE apthe3 = new DataModel_aPtHE();
        DataModel_aPtHE apthe4 = new DataModel_aPtHE();
        DataModel_aPtHE apthe5 = new DataModel_aPtHE();
        DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
        xfipftt.ADIKda = -1;
        final DataModel_ku1nCC8J ku1ncc8j = this.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.whjgU;
        bcOBOeMNL bcoboemnl2 = this.ezDzCv6;
        DataModel_rDGEZzxE rdgezzxe = this.ul9uLJUM;
        DataModel_rDGEZzxE rdgezzxe2 = this.l844Z;
        final DataModel_rDGEZzxE rdgezzxe3 = this.UgSSdblux;
        final bcOBOeMNL bcoboemnl3 = this.HFMOOd6dn;
        OWiAIZ oWiAIZ = new OWiAIZ(apthe, apthe2, apthe3, apthe4, apthe5, xfipftt, ku1ncc8j, bcoboemnl, bcoboemnl2, rdgezzxe, rdgezzxe2, rdgezzxe3, bcoboemnl3);
        final int i = 0;
        final int i2 = 1;
        Object HFMOOd6dn = StY3WZPBH.HFMOOd6dn(xNqlM46, oWiAIZ, new OeH2scV0n() { // from class: gyqj3kp
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i3 = i;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                DataModel_rDGEZzxE rdgezzxe4 = rdgezzxe3;
                bcOBOeMNL bcoboemnl4 = bcoboemnl3;
                DataModel_ku1nCC8J ku1ncc8j2 = ku1ncc8j;
                switch (i3) {
                    case 0:
                        bcoboemnl4.setValue(Boolean.FALSE);
                        rdgezzxe4.ADIKda(-1);
                        ku1ncc8j2.clear();
                        break;
                    default:
                        bcoboemnl4.setValue(Boolean.FALSE);
                        rdgezzxe4.ADIKda(-1);
                        ku1ncc8j2.clear();
                        break;
                }
                return rHta768t;
            }
        }, new OeH2scV0n() { // from class: gyqj3kp
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i3 = i2;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                DataModel_rDGEZzxE rdgezzxe4 = rdgezzxe3;
                bcOBOeMNL bcoboemnl4 = bcoboemnl3;
                DataModel_ku1nCC8J ku1ncc8j2 = ku1ncc8j;
                switch (i3) {
                    case 0:
                        bcoboemnl4.setValue(Boolean.FALSE);
                        rdgezzxe4.ADIKda(-1);
                        ku1ncc8j2.clear();
                        break;
                    default:
                        bcoboemnl4.setValue(Boolean.FALSE);
                        rdgezzxe4.ADIKda(-1);
                        ku1ncc8j2.clear();
                        break;
                }
                return rHta768t;
            }
        }, new Oorr4ui2(ku1ncc8j, this.pCMOplmOO, apthe5, xfipftt, apthe3, apthe4, this.ADIKda, rdgezzxe3, this.AAWjF6fH, apthe, apthe2, bcoboemnl2, rdgezzxe, this.QVd7WzeM, rdgezzxe2), skjdi);
        return HFMOOd6dn == cHVQD.ADIKda ? HFMOOd6dn : RHta768t.f6rOkeW;
    }
}
