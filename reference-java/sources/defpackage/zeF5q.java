package defpackage;

import android.view.Choreographer;

/* loaded from: classes.dex */
public final /* synthetic */ class zeF5q implements dLG4I {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ long ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ NVU1I76T QVd7WzeM;

    public /* synthetic */ zeF5q(long j, boolean Ads_z, NVU1I76T nvu1i76t, long j2) {
        this.ADIKda = j;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = nvu1i76t;
        this.ETXmI = j2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        long j = this.ADIKda;
        boolean Ads_z = this.AAWjF6fH;
        NVU1I76T nvu1i76t = this.QVd7WzeM;
        long j2 = this.ETXmI;
        long longValue = ((Long) obj).longValue();
        wGMl1V wgml1v = new wGMl1V(j, longValue);
        GLRender_qcMlACWN qcmlacwn = YsU7tp.f6rOkeW;
        YsU7tp.UgSSdblux = wgml1v;
        YsU7tp.HFMOOd6dn = Ads_z;
        GLRender_qcMlACWN qcmlacwn2 = YsU7tp.f6rOkeW;
        if (qcmlacwn2 != null) {
            qcmlacwn2.wZgCypW.kYyJL6z = wgml1v;
            qcmlacwn2.wZgCypW.u7AVZt5 = Ads_z;
        }
        WorkMgr_kKz4q kkz4q = nvu1i76t.LyrUgTu;
        int ADIKda = nvu1i76t.ADIKda(j2);
        if (ADIKda < 1) {
            ADIKda = 1;
        }
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(nvu1i76t.ADIKda(j), 0, ADIKda);
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(nvu1i76t.ADIKda(longValue), 0, ADIKda);
        if (Nz1TwXGk2 - Nz1TwXGk >= 1) {
            nvu1i76t.ul9uLJUM(true);
            if (nvu1i76t.UgSSdblux() < Nz1TwXGk || nvu1i76t.UgSSdblux() >= Nz1TwXGk2) {
                nvu1i76t.yzolvGg(Nz1TwXGk);
            }
            nvu1i76t.LyrUgTu(true);
            nvu1i76t.UgSSdblux = true;
            nvu1i76t.l844Z.setValue(Integer.valueOf(nvu1i76t.UgSSdblux()));
            if (!Ads_z) {
                Nz1TwXGk = -1;
            }
            nvu1i76t.yzolvGg = Nz1TwXGk;
            nvu1i76t.ETXmI = Nz1TwXGk2;
            nvu1i76t.QVd7WzeM = nvu1i76t.UgSSdblux();
            nvu1i76t.AAWjF6fH = 0L;
            kkz4q.getClass();
            Choreographer.getInstance().removeFrameCallback((JgN65q) kkz4q.QVd7WzeM);
            Choreographer.getInstance().postFrameCallback((JgN65q) kkz4q.QVd7WzeM);
        }
        return RHta768t.f6rOkeW;
    }
}
