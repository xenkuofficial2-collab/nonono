package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class L0kFAw implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ dLG4I ETXmI;
    public final /* synthetic */ dLG4I K9OlLG;
    public final /* synthetic */ dLG4I LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ uHflR VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public final /* synthetic */ List yzolvGg;

    public /* synthetic */ L0kFAw(long j, long j2, dLG4I dlg4i, List list, dLG4I dlg4i2, bcOBOeMNL bcoboemnl, dLG4I dlg4i3, uHflR uhflr, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
        this.ETXmI = dlg4i;
        this.yzolvGg = list;
        this.LyrUgTu = dlg4i2;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = dlg4i3;
        this.VqSO4Lt = uhflr;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        uHflR uhflr = this.VqSO4Lt;
        dLG4I dlg4i = this.K9OlLG;
        bcOBOeMNL bcoboemnl = this.wZgCypW;
        dLG4I dlg4i2 = this.LyrUgTu;
        List list = this.yzolvGg;
        dLG4I dlg4i3 = this.ETXmI;
        long j = this.QVd7WzeM;
        long j2 = this.AAWjF6fH;
        xGFpu xgfpu = (xGFpu) obj;
        switch (i) {
            case 0:
                xgfpu.getClass();
                bcoboemnl.setValue(null);
                Timeline_xsf5Ve8AE f6rOkeW = xgfpu.f6rOkeW(j2, j);
                dlg4i3.invoke(BVWVeKmIb.Iae6nVod2(list, f6rOkeW));
                PoseTrack_hIZMnwM.LjzdkTaiR(dlg4i, uhflr, f6rOkeW.f6rOkeW);
                dlg4i2.invoke(BVWVeKmIb.Jtx7w0m(f6rOkeW.HFMOOd6dn(true)));
                break;
            default:
                xgfpu.getClass();
                bcoboemnl.setValue(null);
                Timeline_xsf5Ve8AE f6rOkeW2 = xgfpu.f6rOkeW(j2, j);
                dlg4i3.invoke(BVWVeKmIb.Iae6nVod2(list, f6rOkeW2));
                EffectDef_b7.wZgCypW(dlg4i, uhflr, f6rOkeW2.f6rOkeW);
                dlg4i2.invoke(BVWVeKmIb.Jtx7w0m(f6rOkeW2.HFMOOd6dn(false)));
                break;
        }
        return rHta768t;
    }
}
