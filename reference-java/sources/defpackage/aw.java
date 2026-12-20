package defpackage;

import android.content.Context;
import java.util.Set;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class aw implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final tr1 whjgU;

    public /* synthetic */ aw(tr1 tr1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = tr1Var;
    }

    public wc0 f6rOkeW() {
        Context f6rOkeW = ((pu) this.whjgU).f6rOkeW();
        wc0 wc0Var = new wc0();
        wc0Var.K9OlLG = 1;
        wc0Var.LyrUgTu = new Ads_ca(f6rOkeW, h32.YjE2wtb2.rGxYDgGQl.l844Z(), wc0Var, wc0Var, 2);
        return wc0Var;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        int i2 = 0;
        int i3 = 1;
        tr1 tr1Var = this.whjgU;
        switch (i) {
            case 0:
                return new ld(((pu) tr1Var).f6rOkeW());
            case 1:
                return new ew(((nu) tr1Var).ul9uLJUM(), 0);
            case 2:
                return new ew(((nu) tr1Var).ul9uLJUM(), 1);
            case 3:
                return new fw((sb0) tr1Var.ul9uLJUM(), 0);
            case 4:
                return new hw(0, (sb0) tr1Var.ul9uLJUM());
            case 5:
                return new jw(((pu) tr1Var).f6rOkeW());
            case 6:
                return new ew(((nu) tr1Var).ul9uLJUM(), 2);
            case 7:
                return new hw(1, (vbdRqQ9rg) tr1Var.ul9uLJUM());
            case 8:
                return new gw(i3, (ym0) tr1Var.ul9uLJUM());
            case 9:
                Graphics_hp AAWjF6fH = Graphics_hp.AAWjF6fH(((xv) tr1Var).f6rOkeW.f6rOkeW());
                return new hw(2, new WorkMgr_kKz4q((W5H5um5N) AAWjF6fH.AAWjF6fH, 20, (ep) ((or1) AAWjF6fH.ETXmI).ul9uLJUM()));
            case 10:
                return new ew(((nu) tr1Var).ul9uLJUM(), 3);
            case 11:
                return new fw((sb0) tr1Var.ul9uLJUM(), 1);
            case 12:
                return new hj(((ej) tr1Var.ul9uLJUM()).f6rOkeW);
            case 13:
                return new y30(new ay(i2, (m20) ((uy) tr1Var).f6rOkeW.ADIKda), kq.pCMOplmOO);
            case 14:
                return new y30((hc0) tr1Var.ul9uLJUM(), kq.pCMOplmOO);
            case 15:
                return new y30((g00) tr1Var.ul9uLJUM(), kq.pCMOplmOO);
            case 16:
                return new y30((g00) tr1Var.ul9uLJUM(), kq.pCMOplmOO);
            case 17:
                return ((xx) tr1Var).ul9uLJUM();
            case 18:
                vQk05GH f6rOkeW = ((wu) tr1Var).f6rOkeW();
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                return new v8(UUID.randomUUID().toString(), f6rOkeW, "native", new JSONObject(), true);
            case 19:
                String packageName = ((pu) tr1Var).f6rOkeW().getPackageName();
                Graphics_ucfY3hUbt.lfEweIeJ(packageName);
                return packageName;
            case 20:
                Context f6rOkeW2 = ((pu) tr1Var).f6rOkeW();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new qc0(f6rOkeW2, jqVar, 1);
            case 21:
                return f6rOkeW();
            case 22:
                return new l10(6, ((yu) tr1Var).ul9uLJUM());
            case 23:
                return new rd0(((pu) tr1Var).f6rOkeW());
            case 24:
                return new me0(((pu) tr1Var).f6rOkeW());
            case 25:
                return new t10(((pu) tr1Var).f6rOkeW());
            case 26:
                return new wg0((Ads_b90) tr1Var.ul9uLJUM());
            case 27:
                return new hh0((da0) tr1Var.ul9uLJUM());
            case 28:
                return new uh0(1, (Set) tr1Var.ul9uLJUM());
            default:
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                return new ki0(jqVar2, ((pu) tr1Var).f6rOkeW(), i2);
        }
    }
}
