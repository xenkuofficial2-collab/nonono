package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class s60 implements q10 {
    public final v50 AAWjF6fH;
    public final UI_u50 ADIKda;
    public final Executor ETXmI;
    public final Executor QVd7WzeM;

    public s60(UI_u50 u50Var, v50 v50Var, Executor executor, jq jqVar) {
        this.ADIKda = u50Var;
        this.AAWjF6fH = v50Var;
        this.QVd7WzeM = executor;
        this.ETXmI = jqVar;
    }

    @Override // defpackage.q10
    public final void mGCpGuKJ() {
        h2YQEP h2yqep;
        h2YQEP h2yqep2;
        pq pqVar;
        if (this.AAWjF6fH.l844Z) {
            UI_u50 u50Var = this.ADIKda;
            le0 QVd7WzeM = u50Var.QVd7WzeM();
            if (QVd7WzeM == null) {
                synchronized (u50Var) {
                    h2yqep = u50Var.yzolvGg;
                }
                if (h2yqep != null && ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.pFgXR)).booleanValue()) {
                    synchronized (u50Var) {
                        h2yqep2 = u50Var.yzolvGg;
                    }
                    synchronized (u50Var) {
                        pqVar = u50Var.LyrUgTu;
                    }
                    if (h2yqep2 == null || pqVar == null) {
                        return;
                    }
                    p71 p71Var = new p71(h41.v1apS(new h2YQEP[]{h2yqep2, pqVar}), false);
                    p71Var.l844Z(new Ads_z71(p71Var, 0, new gUgBW1mY(27, this)), this.ETXmI);
                    return;
                }
            }
            if (QVd7WzeM != null) {
                UI_zs AAWjF6fH = u50Var.AAWjF6fH();
                UI_zs pCMOplmOO = u50Var.pCMOplmOO();
                if (AAWjF6fH == null) {
                    AAWjF6fH = pCMOplmOO == null ? null : pCMOplmOO;
                }
                if (AAWjF6fH != null) {
                    this.QVd7WzeM.execute(new jt(AAWjF6fH, 5));
                }
            }
        }
    }
}
