package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class p4 implements pr1 {
    public final wu ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final pu whjgU;

    public /* synthetic */ p4(pu puVar, wu wuVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = puVar;
        this.ezDzCv6 = wuVar;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        wu wuVar = this.ezDzCv6;
        pu puVar = this.whjgU;
        switch (i) {
            case 0:
                Context f6rOkeW = puVar.f6rOkeW();
                qc qcVar = PoseTrack_tc.f6rOkeW;
                return new NlXgJi(f6rOkeW, g5.l844Z.f6rOkeW.kYyJL6z(), wuVar.f6rOkeW());
            case 1:
                return new Ads_tb0(puVar.f6rOkeW(), wuVar.f6rOkeW());
            default:
                Context f6rOkeW2 = puVar.f6rOkeW();
                vQk05GH f6rOkeW3 = wuVar.f6rOkeW();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new fc0(f6rOkeW2, f6rOkeW3, jqVar);
        }
    }
}
