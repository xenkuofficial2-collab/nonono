package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class ub0 extends Timeline_lw0 {
    public final /* synthetic */ String ETXmI;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ UI_zb0 yzolvGg;

    public ub0(UI_zb0 zb0Var, String str, int i) {
        this.QVd7WzeM = i;
        switch (i) {
            case 1:
                this.ETXmI = str;
                Objects.requireNonNull(zb0Var);
                this.yzolvGg = zb0Var;
                break;
            default:
                this.ETXmI = str;
                Objects.requireNonNull(zb0Var);
                this.yzolvGg = zb0Var;
                break;
        }
    }

    @Override // defpackage.Timeline_lw0
    public final /* bridge */ /* synthetic */ void Je7HgT(Object obj) {
        switch (this.QVd7WzeM) {
            case 0:
                String str = this.ETXmI;
                this.yzolvGg.kwUGX((Ads_q9) obj, str);
                break;
            default:
                String str2 = this.ETXmI;
                this.yzolvGg.kwUGX((yo) obj, str2);
                break;
        }
    }

    @Override // defpackage.Timeline_lw0
    public final void VIhQS3(O2U4fKawy o2U4fKawy) {
        int i = this.QVd7WzeM;
        UI_zb0 zb0Var = this.yzolvGg;
        switch (i) {
            case 0:
                zb0Var.RWmEqU2p(UI_zb0.kcz1d(o2U4fKawy));
                break;
            default:
                zb0Var.RWmEqU2p(UI_zb0.kcz1d(o2U4fKawy));
                break;
        }
    }
}
