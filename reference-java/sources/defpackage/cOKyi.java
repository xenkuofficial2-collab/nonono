package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class cOKyi implements dLG4I {
    public final /* synthetic */ GLRender_q04aYW AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Map ETXmI;
    public final /* synthetic */ Nt31MBi QVd7WzeM;

    public /* synthetic */ cOKyi(GLRender_q04aYW q04ayw, Nt31MBi nt31MBi, Map map) {
        this.AAWjF6fH = q04ayw;
        this.QVd7WzeM = nt31MBi;
        this.ETXmI = map;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        Map map = this.ETXmI;
        Nt31MBi nt31MBi = this.QVd7WzeM;
        GLRender_q04aYW q04ayw = this.AAWjF6fH;
        kwxop kwxopVar = (kwxop) obj;
        switch (i) {
            case 0:
                kwxopVar.getClass();
                if (map != null) {
                    return q04ayw.udFZ2CUi.yzolvGg(q04ayw.nxY6Wnl.whjgU);
                }
                return q04ayw.nxY6Wnl.ezDzCv6(nt31MBi != null);
            default:
                kwxopVar.getClass();
                return q04ayw.NypfFTf.ul9uLJUM(nt31MBi != null, map != null);
        }
    }

    public /* synthetic */ cOKyi(Map map, GLRender_q04aYW q04ayw, Nt31MBi nt31MBi) {
        this.ETXmI = map;
        this.AAWjF6fH = q04ayw;
        this.QVd7WzeM = nt31MBi;
    }
}
