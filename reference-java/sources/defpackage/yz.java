package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class yz implements pr1 {
    public final tr1 AAWjF6fH;
    public final tr1 ADIKda;
    public final tr1 ETXmI;
    public final tr1 HFMOOd6dn;
    public final tr1 QVd7WzeM;
    public final tr1 UgSSdblux;
    public final or1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 4;
    public final tr1 l844Z;
    public final tr1 pCMOplmOO;
    public final or1 ul9uLJUM;
    public final or1 whjgU;

    public yz(UI_zx zxVar, b10 b10Var, or1 or1Var, UI_op opVar, kTs7NyUru kts7nyuru, or1 or1Var2, qr1 qr1Var, UI_op opVar2, yz yzVar, UI_op opVar3, or1 or1Var3) {
        this.l844Z = zxVar;
        this.UgSSdblux = b10Var;
        this.whjgU = or1Var;
        this.HFMOOd6dn = opVar;
        this.pCMOplmOO = kts7nyuru;
        this.ezDzCv6 = or1Var2;
        this.ADIKda = qr1Var;
        this.AAWjF6fH = opVar2;
        this.QVd7WzeM = yzVar;
        this.ETXmI = opVar3;
        this.ul9uLJUM = or1Var3;
    }

    public PoseTrack_d2cKHXQx f6rOkeW() {
        return new PoseTrack_d2cKHXQx(((fz) this.l844Z).whjgU(), ((fz) this.UgSSdblux).f6rOkeW(), (u10) this.whjgU.ul9uLJUM(), (x10) this.HFMOOd6dn.ul9uLJUM(), (pl0) ((p30) this.pCMOplmOO).f6rOkeW.wZgCypW, ((ei6MKI) this.ADIKda).whjgU(), (u20) this.ezDzCv6.ul9uLJUM(), new z10(((g10) this.AAWjF6fH).whjgU.ul9uLJUM()), (w30) this.ul9uLJUM.ul9uLJUM(), (q00) ((or1) this.QVd7WzeM).ul9uLJUM(), (pa0) this.ETXmI.ul9uLJUM());
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        tr1 tr1Var = this.ETXmI;
        tr1 tr1Var2 = this.QVd7WzeM;
        tr1 tr1Var3 = this.AAWjF6fH;
        tr1 tr1Var4 = this.ADIKda;
        tr1 tr1Var5 = this.pCMOplmOO;
        tr1 tr1Var6 = this.HFMOOd6dn;
        tr1 tr1Var7 = this.UgSSdblux;
        tr1 tr1Var8 = this.l844Z;
        or1 or1Var = this.ul9uLJUM;
        or1 or1Var2 = this.ezDzCv6;
        or1 or1Var3 = this.whjgU;
        switch (i) {
            case 0:
                pc0 whjgU = ((UI_zx) tr1Var8).whjgU();
                mn0 f6rOkeW = ((b10) tr1Var7).f6rOkeW();
                yo0 yo0Var = (yo0) or1Var3.ul9uLJUM();
                UI_op opVar = (UI_op) tr1Var6;
                v01 v01Var = new v01(((rr1) opVar.whjgU).ul9uLJUM(), 20, ((rr1) opVar.ezDzCv6).ul9uLJUM());
                eg0 f6rOkeW2 = ((kTs7NyUru) tr1Var5).f6rOkeW();
                d30 d30Var = (d30) or1Var2.ul9uLJUM();
                in0 in0Var = (in0) ((qr1) tr1Var4).f6rOkeW;
                UI_op opVar2 = (UI_op) tr1Var3;
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(12, jqVar, ((aw) opVar2.whjgU).f6rOkeW(), or1.whjgU((tw) opVar2.ezDzCv6));
                zMKNSE0bB whjgU2 = ((yz) tr1Var2).whjgU();
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                UI_op opVar3 = (UI_op) tr1Var;
                Map map = ((sr1) opVar3.whjgU).f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new xz(whjgU, f6rOkeW, yo0Var, v01Var, f6rOkeW2, d30Var, in0Var, sfPYoFu, whjgU2, jqVar, new zc0(map, jqVar, new o20(((g10) opVar3.ezDzCv6).whjgU.ul9uLJUM())), (te0) or1Var.ul9uLJUM());
            case 1:
                return f6rOkeW();
            case 2:
                return whjgU();
            case 3:
                return new UI_t60((wj) ((u60) tr1Var8).whjgU.ETXmI, (xj) ((u60) tr1Var6).whjgU.QVd7WzeM, (zj) ((u60) tr1Var5).whjgU.AAWjF6fH, (p10) or1Var3.ul9uLJUM(), (j20) or1Var2.ul9uLJUM(), (f10) or1Var.ul9uLJUM(), (b40) ((or1) tr1Var4).ul9uLJUM(), (Context) tr1Var3.ul9uLJUM(), ((fz) tr1Var2).f6rOkeW(), ((wu) tr1Var).f6rOkeW(), ((b10) tr1Var7).f6rOkeW());
            case 4:
                return new Ads_n70(((b10) tr1Var7).f6rOkeW(), (Executor) tr1Var8.ul9uLJUM(), (r80) or1Var3.ul9uLJUM(), (Context) or1Var2.ul9uLJUM(), (da0) tr1Var6.ul9uLJUM(), (rq0) tr1Var5.ul9uLJUM(), (be0) tr1Var4.ul9uLJUM(), (e80) or1Var.ul9uLJUM(), (ba0) ((or1) tr1Var3).ul9uLJUM(), (pa0) tr1Var2.ul9uLJUM(), (Ads_p00) tr1Var.ul9uLJUM());
            case 5:
                Context context = (Context) or1Var3.ul9uLJUM();
                UI_c6 c6Var = (UI_c6) tr1Var8.ul9uLJUM();
                jd jdVar = (jd) or1Var2.ul9uLJUM();
                vQk05GH f6rOkeW3 = ((wu) tr1Var7).f6rOkeW();
                to toVar = ((tv) tr1Var6).f6rOkeW;
                return new r80(context, c6Var, jdVar, f6rOkeW3, tv.f6rOkeW(), (ja) or1Var.ul9uLJUM(), (m20) ((pr1) tr1Var5).ul9uLJUM(), (Graphics_he0) tr1Var4.ul9uLJUM(), (UI_nn0) tr1Var3.ul9uLJUM(), (da0) tr1Var2.ul9uLJUM(), (bu) tr1Var.ul9uLJUM());
            default:
                return new ig0((f10) or1Var3.ul9uLJUM(), (b40) or1Var2.ul9uLJUM(), (p10) or1Var.ul9uLJUM(), (v10) ((or1) tr1Var8).ul9uLJUM(), (x10) ((or1) tr1Var7).ul9uLJUM(), (n10) ((or1) tr1Var6).ul9uLJUM(), (a30) tr1Var5.ul9uLJUM(), (j40) ((or1) tr1Var4).ul9uLJUM(), (g20) ((or1) tr1Var3).ul9uLJUM(), (f40) ((or1) tr1Var2).ul9uLJUM(), (y20) ((or1) tr1Var).ul9uLJUM());
        }
    }

    public zMKNSE0bB whjgU() {
        yo0 yo0Var = (yo0) this.whjgU.ul9uLJUM();
        vQk05GH f6rOkeW = ((wu) this.l844Z).f6rOkeW();
        ApplicationInfo applicationInfo = (ApplicationInfo) this.HFMOOd6dn.ul9uLJUM();
        String packageName = ((pu) ((aw) this.pCMOplmOO).whjgU).f6rOkeW().getPackageName();
        Graphics_ucfY3hUbt.lfEweIeJ(packageName);
        qc qcVar = PoseTrack_tc.f6rOkeW;
        ArrayList kYyJL6z = g5.l844Z.f6rOkeW.kYyJL6z();
        PackageInfo packageInfo = (PackageInfo) this.ADIKda.ul9uLJUM();
        jr1 whjgU = or1.whjgU(this.ezDzCv6);
        ms1 ul9uLJUM = ((nu) this.AAWjF6fH).ul9uLJUM();
        String str = (String) this.ul9uLJUM.ul9uLJUM();
        PoseTrack_BwRocq f6rOkeW2 = ((ia0) this.QVd7WzeM).f6rOkeW();
        mn0 f6rOkeW3 = ((b10) this.UgSSdblux).f6rOkeW();
        f30 f30Var = (f30) ((or1) this.ETXmI).ul9uLJUM();
        zMKNSE0bB zmknse0bb = new zMKNSE0bB();
        zmknse0bb.f6rOkeW = yo0Var;
        zmknse0bb.whjgU = f6rOkeW;
        zmknse0bb.ezDzCv6 = applicationInfo;
        zmknse0bb.ul9uLJUM = packageName;
        zmknse0bb.l844Z = kYyJL6z;
        zmknse0bb.UgSSdblux = packageInfo;
        zmknse0bb.HFMOOd6dn = whjgU;
        zmknse0bb.pCMOplmOO = str;
        zmknse0bb.ADIKda = f6rOkeW2;
        zmknse0bb.AAWjF6fH = ul9uLJUM;
        zmknse0bb.QVd7WzeM = f6rOkeW3;
        zmknse0bb.ETXmI = f30Var;
        return zmknse0bb;
    }

    public yz(fz fzVar, fz fzVar2, or1 or1Var, tr1 tr1Var, p30 p30Var, ei6MKI ei6mki, or1 or1Var2, g10 g10Var, or1 or1Var3, or1 or1Var4, or1 or1Var5) {
        this.l844Z = fzVar;
        this.UgSSdblux = fzVar2;
        this.whjgU = or1Var;
        this.HFMOOd6dn = tr1Var;
        this.pCMOplmOO = p30Var;
        this.ADIKda = ei6mki;
        this.ezDzCv6 = or1Var2;
        this.AAWjF6fH = g10Var;
        this.ul9uLJUM = or1Var3;
        this.QVd7WzeM = or1Var4;
        this.ETXmI = or1Var5;
    }

    public yz(b10 b10Var, tr1 tr1Var, or1 or1Var, or1 or1Var2, tr1 tr1Var2, tr1 tr1Var3, tr1 tr1Var4, or1 or1Var3, or1 or1Var4, tr1 tr1Var5, tr1 tr1Var6) {
        this.UgSSdblux = b10Var;
        this.l844Z = tr1Var;
        this.whjgU = or1Var;
        this.ezDzCv6 = or1Var2;
        this.HFMOOd6dn = tr1Var2;
        this.pCMOplmOO = tr1Var3;
        this.ADIKda = tr1Var4;
        this.ul9uLJUM = or1Var3;
        this.AAWjF6fH = or1Var4;
        this.QVd7WzeM = tr1Var5;
        this.ETXmI = tr1Var6;
    }

    public yz(u60 u60Var, u60 u60Var2, u60 u60Var3, or1 or1Var, or1 or1Var2, or1 or1Var3, or1 or1Var4, or1 or1Var5, fz fzVar, wu wuVar, b10 b10Var) {
        this.l844Z = u60Var;
        this.HFMOOd6dn = u60Var2;
        this.pCMOplmOO = u60Var3;
        this.whjgU = or1Var;
        this.ezDzCv6 = or1Var2;
        this.ul9uLJUM = or1Var3;
        this.ADIKda = or1Var4;
        this.AAWjF6fH = or1Var5;
        this.QVd7WzeM = fzVar;
        this.ETXmI = wuVar;
        this.UgSSdblux = b10Var;
    }

    public yz(or1 or1Var, or1 or1Var2, or1 or1Var3, or1 or1Var4, or1 or1Var5, or1 or1Var6, or1 or1Var7, or1 or1Var8, or1 or1Var9, or1 or1Var10, or1 or1Var11) {
        this.whjgU = or1Var;
        this.ezDzCv6 = or1Var2;
        this.ul9uLJUM = or1Var3;
        this.l844Z = or1Var4;
        this.UgSSdblux = or1Var5;
        this.HFMOOd6dn = or1Var6;
        this.pCMOplmOO = or1Var7;
        this.ADIKda = or1Var8;
        this.AAWjF6fH = or1Var9;
        this.QVd7WzeM = or1Var10;
        this.ETXmI = or1Var11;
    }

    public yz(or1 or1Var, tr1 tr1Var, or1 or1Var2, tr1 tr1Var2, tr1 tr1Var3, or1 or1Var3, pr1 pr1Var, tr1 tr1Var4, tr1 tr1Var5, tr1 tr1Var6, tr1 tr1Var7) {
        this.whjgU = or1Var;
        this.l844Z = tr1Var;
        this.ezDzCv6 = or1Var2;
        this.UgSSdblux = tr1Var2;
        this.HFMOOd6dn = tr1Var3;
        this.ul9uLJUM = or1Var3;
        this.pCMOplmOO = pr1Var;
        this.ADIKda = tr1Var4;
        this.AAWjF6fH = tr1Var5;
        this.QVd7WzeM = tr1Var6;
        this.ETXmI = tr1Var7;
    }

    public yz(or1 or1Var, tr1 tr1Var, tr1 tr1Var2, aw awVar, tr1 tr1Var3, or1 or1Var2, tr1 tr1Var4, or1 or1Var3, ia0 ia0Var, b10 b10Var, or1 or1Var4) {
        this.whjgU = or1Var;
        this.l844Z = tr1Var;
        this.HFMOOd6dn = tr1Var2;
        this.pCMOplmOO = awVar;
        this.ADIKda = tr1Var3;
        this.ezDzCv6 = or1Var2;
        this.AAWjF6fH = tr1Var4;
        this.ul9uLJUM = or1Var3;
        this.QVd7WzeM = ia0Var;
        this.UgSSdblux = b10Var;
        this.ETXmI = or1Var4;
    }
}
