package defpackage;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final /* synthetic */ class m50 implements Runnable {
    public final /* synthetic */ UI_o50 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ m50(UI_o50 o50Var, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = o50Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        ag agVar = null;
        UI_o50 o50Var = this.AAWjF6fH;
        switch (i) {
            case 0:
                o50Var.LyrUgTu.jFnKp();
                UI_u50 u50Var = o50Var.yzolvGg;
                synchronized (u50Var) {
                    try {
                        UI_zs zsVar = u50Var.ADIKda;
                        if (zsVar != null) {
                            zsVar.destroy();
                            u50Var.ADIKda = null;
                        }
                        UI_zs zsVar2 = u50Var.AAWjF6fH;
                        if (zsVar2 != null) {
                            zsVar2.destroy();
                            u50Var.AAWjF6fH = null;
                        }
                        UI_zs zsVar3 = u50Var.QVd7WzeM;
                        if (zsVar3 != null) {
                            zsVar3.destroy();
                            u50Var.QVd7WzeM = null;
                        }
                        h2YQEP h2yqep = u50Var.yzolvGg;
                        if (h2yqep != null) {
                            h2yqep.cancel(false);
                            u50Var.yzolvGg = null;
                        }
                        pq pqVar = u50Var.LyrUgTu;
                        if (pqVar != null) {
                            pqVar.cancel(false);
                            u50Var.LyrUgTu = null;
                        }
                        u50Var.ETXmI = null;
                        u50Var.v1apS.clear();
                        u50Var.LjzdkTaiR.clear();
                        u50Var.whjgU = null;
                        u50Var.ezDzCv6 = null;
                        u50Var.ul9uLJUM = null;
                        u50Var.l844Z = null;
                        u50Var.pCMOplmOO = null;
                        u50Var.wZgCypW = null;
                        u50Var.K9OlLG = null;
                        u50Var.VqSO4Lt = null;
                        u50Var.rj2oTU = null;
                        u50Var.rGxYDgGQl = null;
                        u50Var.O6GpiiET = null;
                    } finally {
                    }
                }
                return;
            default:
                y50 y50Var = o50Var.VqSO4Lt;
                try {
                    UI_u50 u50Var2 = o50Var.yzolvGg;
                    int VqSO4Lt = u50Var2.VqSO4Lt();
                    if (VqSO4Lt == 1) {
                        wf wfVar = y50Var.f6rOkeW;
                        if (wfVar != null) {
                            o50Var.ETXmI();
                            Ads_s70 s70Var = (Ads_s70) o50Var.qLct9R1Ik.ul9uLJUM();
                            Parcel ZcicS = wfVar.ZcicS();
                            o8.l844Z(ZcicS, s70Var);
                            wfVar.WAs82OgJ(ZcicS, 1);
                            return;
                        }
                        return;
                    }
                    if (VqSO4Lt == 2) {
                        tf tfVar = y50Var.whjgU;
                        if (tfVar != null) {
                            o50Var.ETXmI();
                            Ads_q70 q70Var = (Ads_q70) o50Var.rj2oTU.ul9uLJUM();
                            Parcel ZcicS2 = tfVar.ZcicS();
                            o8.l844Z(ZcicS2, q70Var);
                            tfVar.WAs82OgJ(ZcicS2, 1);
                            return;
                        }
                        return;
                    }
                    if (VqSO4Lt == 3) {
                        String HFMOOd6dn = u50Var2.HFMOOd6dn();
                        if (HFMOOd6dn != null) {
                            agVar = (ag) y50Var.UgSSdblux.get(HFMOOd6dn);
                        }
                        if (agVar != null) {
                            if (u50Var2.pCMOplmOO() != null) {
                                o50Var.l844Z("Google", true);
                            }
                            agVar.ntIBe((sf) o50Var.v1apS.ul9uLJUM());
                            return;
                        }
                        return;
                    }
                    if (VqSO4Lt == 6) {
                        eg egVar = y50Var.ezDzCv6;
                        if (egVar != null) {
                            o50Var.ETXmI();
                            egVar.x54gS((hg) o50Var.rGxYDgGQl.ul9uLJUM());
                            return;
                        }
                        return;
                    }
                    if (VqSO4Lt != 7) {
                        int i2 = s90.whjgU;
                        s90.ul9uLJUM("Wrong native template id!");
                        return;
                    }
                    gi giVar = y50Var.l844Z;
                    if (giVar != null) {
                        UI_p70 p70Var = (UI_p70) o50Var.O6GpiiET.ul9uLJUM();
                        Parcel ZcicS3 = giVar.ZcicS();
                        o8.l844Z(ZcicS3, p70Var);
                        giVar.WAs82OgJ(ZcicS3, 1);
                        return;
                    }
                    return;
                } catch (RemoteException unused) {
                    int i3 = s90.whjgU;
                    s90.l844Z();
                    return;
                }
        }
    }
}
