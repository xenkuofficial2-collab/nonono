package defpackage;

/* loaded from: classes.dex */
public final class m8KOINc {
    public final vu2EyTO f6rOkeW = new vu2EyTO(new pgHyA2[16]);
    public final DataModel_V5wTnZ whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
    public long ezDzCv6 = Long.MIN_VALUE;
    public final DataModel_V5wTnZ ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);

    public final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(-318043801);
        int i2 = (a9wpCYS.ADIKda(this) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            Object NypfFTf = a9wpCYS.NypfFTf();
            Skjdi skjdi = null;
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
            if (((Boolean) this.ul9uLJUM.getValue()).booleanValue() || ((Boolean) this.whjgU.getValue()).booleanValue()) {
                a9wpCYS.rinpGNjq6(-144783432);
                boolean ADIKda = a9wpCYS.ADIKda(this);
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (ADIKda || NypfFTf2 == ss1Var) {
                    NypfFTf2 = new S0zrp61M(bcoboemnl, this, skjdi, 12);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf2, this);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(-143396709);
                a9wpCYS.VqSO4Lt(false);
            }
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_CemLrv(this, i, 14);
        }
    }
}
