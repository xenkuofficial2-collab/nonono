package defpackage;

import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class vm0 implements zX5Xkbz {
    public final /* synthetic */ GHzvEz1v AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ n8 QVd7WzeM;

    public /* synthetic */ vm0(n8 n8Var, GHzvEz1v gHzvEz1v, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = gHzvEz1v;
        this.QVd7WzeM = n8Var;
    }

    @Override // defpackage.zX5Xkbz
    public final void wZgCypW() {
        int i = this.ADIKda;
        GHzvEz1v gHzvEz1v = this.AAWjF6fH;
        n8 n8Var = this.QVd7WzeM;
        switch (i) {
            case 0:
                if (((wm0) n8Var).qLct9R1Ik != null) {
                    try {
                        o30 o30Var = (o30) gHzvEz1v;
                        o30Var.WAs82OgJ(o30Var.ZcicS(), 1);
                        break;
                    } catch (RemoteException e) {
                        int i2 = s90.whjgU;
                        s90.ADIKda(e, "#007 Could not call remote method.");
                        return;
                    }
                }
                break;
            default:
                if (((Ads_xm0) n8Var).ETXmI != null) {
                    try {
                        lj ljVar = (lj) gHzvEz1v;
                        ljVar.WAs82OgJ(ljVar.ZcicS(), 1);
                        break;
                    } catch (RemoteException e2) {
                        int i3 = s90.whjgU;
                        s90.ADIKda(e2, "#007 Could not call remote method.");
                    }
                }
                break;
        }
    }
}
