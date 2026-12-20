package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class g90 implements p20, y10, j10, q10, HgJy4y4c, e30 {
    public boolean AAWjF6fH = false;
    public final ja ADIKda;

    public g90(ja jaVar, jm0 jm0Var) {
        this.ADIKda = jaVar;
        jaVar.whjgU(2);
        if (jm0Var != null) {
            jaVar.whjgU(1101);
        }
    }

    @Override // defpackage.e30
    public final void ABtCvv(nb nbVar) {
        ja jaVar = this.ADIKda;
        synchronized (jaVar) {
            if (jaVar.ezDzCv6) {
                try {
                    jaVar.whjgU.UgSSdblux(nbVar);
                } catch (NullPointerException e) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMobClearcutLogger.modify", e);
                }
            }
        }
        jaVar.whjgU(1103);
    }

    @Override // defpackage.p20
    public final void DVehOvVpO(in0 in0Var) {
        this.ADIKda.f6rOkeW(new n20(in0Var));
    }

    @Override // defpackage.j10
    public final void Dvw0y(Ads_q90 q90Var) {
        int i = q90Var.ADIKda;
        ja jaVar = this.ADIKda;
        switch (i) {
            case 1:
                jaVar.whjgU(Token.ASSIGN_SUB);
                break;
            case 2:
                jaVar.whjgU(Token.ASSIGN_MUL);
                break;
            case 3:
                jaVar.whjgU(5);
                break;
            case 4:
                jaVar.whjgU(Token.ASSIGN_DIV);
                break;
            case 5:
                jaVar.whjgU(Token.ASSIGN_MOD);
                break;
            case 6:
                jaVar.whjgU(105);
                break;
            case 7:
                jaVar.whjgU(Token.HOOK);
                break;
            default:
                jaVar.whjgU(4);
                break;
        }
    }

    @Override // defpackage.e30
    public final void HyZdy(boolean Ads_z) {
        this.ADIKda.whjgU(true != Ads_z ? 1106 : 1105);
    }

    @Override // defpackage.e30
    public final void JDp16() {
        this.ADIKda.whjgU(1109);
    }

    @Override // defpackage.p20
    public final void fOimT(pn pnVar) {
    }

    @Override // defpackage.e30
    public final void krCyMP(nb nbVar) {
        ja jaVar = this.ADIKda;
        synchronized (jaVar) {
            if (jaVar.ezDzCv6) {
                try {
                    jaVar.whjgU.UgSSdblux(nbVar);
                } catch (NullPointerException e) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMobClearcutLogger.modify", e);
                }
            }
        }
        jaVar.whjgU(1102);
    }

    @Override // defpackage.y10
    public final void l844Z() {
        this.ADIKda.whjgU(3);
    }

    @Override // defpackage.q10
    public final synchronized void mGCpGuKJ() {
        this.ADIKda.whjgU(6);
    }

    @Override // defpackage.HgJy4y4c
    public final synchronized void qKXwb9() {
        boolean Ads_z = this.AAWjF6fH;
        ja jaVar = this.ADIKda;
        if (Ads_z) {
            jaVar.whjgU(8);
        } else {
            jaVar.whjgU(7);
            this.AAWjF6fH = true;
        }
    }

    @Override // defpackage.e30
    public final void ul9uLJUM(nb nbVar) {
        ja jaVar = this.ADIKda;
        synchronized (jaVar) {
            if (jaVar.ezDzCv6) {
                try {
                    jaVar.whjgU.UgSSdblux(nbVar);
                } catch (NullPointerException e) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMobClearcutLogger.modify", e);
                }
            }
        }
        jaVar.whjgU(1104);
    }

    @Override // defpackage.e30
    public final void vnhhF08tq(boolean Ads_z) {
        this.ADIKda.whjgU(true != Ads_z ? 1108 : 1107);
    }
}
