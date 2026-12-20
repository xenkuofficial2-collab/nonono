package defpackage;

import android.content.Context;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class eh0 extends Ads_le {
    public final Net_M1A8Hm7 ADIKda;

    public eh0(Context context, Ads_cv cvVar, ln0 ln0Var, y50 y50Var, m9 m9Var) {
        UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(y50Var, (da0) cvVar.yzolvGg.ul9uLJUM());
        ((hh0) sfPYoFu.QVd7WzeM).ADIKda.set(m9Var);
        t1 t1Var = new t1();
        t1Var.AAWjF6fH = cvVar;
        t1Var.QVd7WzeM = context;
        t1Var.ETXmI = sfPYoFu;
        t1Var.ADIKda = ln0Var;
        t1Var.yzolvGg = cvVar.ezDzCv6();
        ln0Var.qLct9R1Ik = (hh0) sfPYoFu.QVd7WzeM;
        this.ADIKda = new Net_M1A8Hm7(t1Var, 16, ln0Var.ezDzCv6);
    }

    @Override // defpackage.ef
    public final synchronized void FDUUqOx(sw1 sw1Var, int i) {
        this.ADIKda.rj2oTU(sw1Var, i);
    }

    @Override // defpackage.ef
    public final synchronized String HFMOOd6dn() {
        String str;
        Net_M1A8Hm7 m1A8Hm7 = this.ADIKda;
        synchronized (m1A8Hm7) {
            try {
                Ads_c10 c10Var = (Ads_c10) m1A8Hm7.ETXmI;
                str = c10Var != null ? c10Var.ADIKda : null;
            } catch (RemoteException e) {
                int i = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
        return str;
    }

    @Override // defpackage.ef
    public final void SVzd8(sw1 sw1Var) {
        this.ADIKda.rj2oTU(sw1Var, 1);
    }

    @Override // defpackage.ef
    public final synchronized String ezDzCv6() {
        String str;
        Net_M1A8Hm7 m1A8Hm7 = this.ADIKda;
        synchronized (m1A8Hm7) {
            try {
                Ads_c10 c10Var = (Ads_c10) m1A8Hm7.ETXmI;
                str = c10Var != null ? c10Var.ADIKda : null;
            } catch (RemoteException e) {
                int i = s90.whjgU;
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
        return str;
    }

    @Override // defpackage.ef
    public final synchronized boolean l844Z() {
        boolean Ads_z;
        Net_M1A8Hm7 m1A8Hm7 = this.ADIKda;
        synchronized (m1A8Hm7) {
            try {
                ez ezVar = (ez) ((t1) m1A8Hm7.AAWjF6fH).LyrUgTu;
                if (ezVar != null) {
                    Ads_z = ezVar.ezDzCv6;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Ads_z;
    }
}
