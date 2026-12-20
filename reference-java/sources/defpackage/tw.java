package defpackage;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final class tw implements pr1 {
    public final tr1 HFMOOd6dn;
    public final tr1 UgSSdblux;
    public final tr1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final tr1 l844Z;
    public final tr1 ul9uLJUM;
    public final tr1 whjgU;

    public tw(pu puVar, or1 or1Var, tr1 tr1Var, or1 or1Var2, or1 or1Var3, or1 or1Var4) {
        this.f6rOkeW = 14;
        this.ezDzCv6 = puVar;
        this.UgSSdblux = or1Var;
        this.whjgU = tr1Var;
        this.HFMOOd6dn = or1Var2;
        this.ul9uLJUM = or1Var3;
        this.l844Z = or1Var4;
    }

    public PoseTrack_d2cKHXQx f6rOkeW() {
        Context f6rOkeW = ((pu) this.whjgU).f6rOkeW();
        kp0 kp0Var = (kp0) ((or1) this.UgSSdblux).ul9uLJUM();
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new PoseTrack_d2cKHXQx(f6rOkeW, kp0Var, jqVar, (ScheduledExecutorService) this.ezDzCv6.ul9uLJUM(), (bz) ((or1) this.HFMOOd6dn).ul9uLJUM(), (ag0) ((or1) this.ul9uLJUM).ul9uLJUM(), (qq0) ((or1) this.l844Z).ul9uLJUM());
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        zk zkVar = null;
        byte Ads_b = 0;
        tr1 tr1Var = this.UgSSdblux;
        tr1 tr1Var2 = this.HFMOOd6dn;
        tr1 tr1Var3 = this.l844Z;
        tr1 tr1Var4 = this.ul9uLJUM;
        tr1 tr1Var5 = this.ezDzCv6;
        tr1 tr1Var6 = this.whjgU;
        switch (i) {
            case 0:
                Context f6rOkeW = ((pu) tr1Var6).f6rOkeW();
                ms1 ul9uLJUM = ((nu) tr1Var5).ul9uLJUM();
                me0 me0Var = (me0) ((or1) tr1Var).ul9uLJUM();
                u80 u80Var = (u80) ((or1) tr1Var2).ul9uLJUM();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new sw(f6rOkeW, ul9uLJUM, me0Var, u80Var, jqVar, (jq) tr1Var4.ul9uLJUM(), (ScheduledExecutorService) tr1Var3.ul9uLJUM());
            case 1:
                return new w00(((fz) tr1Var).whjgU(), ((fz) tr1Var2).f6rOkeW(), (W5H5um5N) tr1Var6.ul9uLJUM(), (da0) tr1Var5.ul9uLJUM(), (ScheduledExecutorService) tr1Var4.ul9uLJUM(), (rq0) tr1Var3.ul9uLJUM());
            case 2:
                jy jyVar = (jy) tr1Var3;
                kp kpVar = new kp(((pu) jyVar.whjgU).f6rOkeW(), ((b10) jyVar.ezDzCv6).f6rOkeW().HFMOOd6dn);
                Context f6rOkeW2 = ((pu) tr1Var6).f6rOkeW();
                Analytics_lp lpVar = (Analytics_lp) tr1Var5.ul9uLJUM();
                UI_zs zsVar = (UI_zs) ((m40) tr1Var).whjgU.QVd7WzeM;
                return new UI_w40(kpVar, f6rOkeW2, lpVar, zsVar != null ? zsVar.f6rOkeW() : null, (ka) tr1Var4.ul9uLJUM(), ((fz) tr1Var2).f6rOkeW());
            case 3:
                Ads_cv cvVar = (Ads_cv) tr1Var6.ul9uLJUM();
                y00 f6rOkeW3 = ((z00) tr1Var4).whjgU.f6rOkeW();
                l30 l30Var = ((m30) tr1Var3).whjgU;
                MediaCodec_y40 y40Var = (MediaCodec_y40) ((v5) tr1Var2).whjgU;
                m20 ul9uLJUM2 = ((xx) tr1Var5).ul9uLJUM();
                ag0 ag0Var = (ag0) ((or1) tr1Var).ul9uLJUM();
                Ads_cv cvVar2 = cvVar.whjgU;
                y00 y00Var = new y00(f6rOkeW3);
                Ads_rg0 rg0Var = new Ads_rg0(Ads_b, r2);
                AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(ul9uLJUM2, r2);
                zk zkVar2 = new zk(2, r2);
                int i2 = 7;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.KYBRJK)).booleanValue()) {
                    zkVar = new zk(i2);
                    zkVar.AAWjF6fH = ag0Var;
                }
                Graphics_ucfY3hUbt.BeCsUfuE(l30Var, l30.class);
                if (zkVar == null) {
                    zkVar = new zk(i2);
                }
                Graphics_ucfY3hUbt.BeCsUfuE(y40Var, MediaCodec_y40.class);
                bz bzVar = (bz) new hv(cvVar2, zkVar2, y40Var, new MLInfer_cn(17, Ads_b), l30Var, y00Var, zkVar, rg0Var, rzxh6a5, null, null).rj2oTU.ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(bzVar);
                return bzVar;
            case 4:
                Context f6rOkeW4 = ((pu) tr1Var6).f6rOkeW();
                mn0 f6rOkeW5 = ((b10) tr1Var4).f6rOkeW();
                UI_op opVar = (UI_op) tr1Var3;
                jq jqVar2 = kq.whjgU;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                jq jqVar3 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                Graphics_hp hpVar = new Graphics_hp(jqVar2, jqVar3, new qc0((Context) ((ma0) opVar.whjgU).whjgU.ul9uLJUM(), jqVar3, 0), or1.whjgU((tw) opVar.ezDzCv6), 16);
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                return new mc0(f6rOkeW4, f6rOkeW5, hpVar, jqVar3, (ScheduledExecutorService) tr1Var5.ul9uLJUM(), (td0) ((or1) tr1Var).ul9uLJUM(), (kp0) ((or1) tr1Var2).ul9uLJUM());
            case 5:
                Context f6rOkeW6 = ((pu) tr1Var6).f6rOkeW();
                jq jqVar4 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar4);
                un unVar = new un(Ads_b);
                Ads_cv cvVar3 = (Ads_cv) ((vu) tr1Var5).f6rOkeW.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(cvVar3);
                return new Ads_ld0(f6rOkeW6, jqVar4, unVar, cvVar3, new l10(6, ((yu) ((aw) tr1Var).whjgU).ul9uLJUM()), (ArrayDeque) tr1Var4.ul9uLJUM(), (lp0) tr1Var3.ul9uLJUM(), (ku) tr1Var2.ul9uLJUM());
            case 6:
                return f6rOkeW();
            case 7:
                return new vf0((Ads_cv) tr1Var6.ul9uLJUM(), (MediaCodec_y40) ((v5) tr1Var5).whjgU, ((z00) tr1Var4).whjgU.f6rOkeW(), ((m30) tr1Var3).whjgU, (ag0) ((or1) tr1Var).ul9uLJUM(), (te0) ((or1) tr1Var2).ul9uLJUM());
            case 8:
                return new vf0((Ads_cv) tr1Var6.ul9uLJUM(), ((z00) tr1Var5).whjgU.f6rOkeW(), ((sg0) tr1Var4).whjgU, ((m30) tr1Var3).whjgU, (ag0) ((or1) tr1Var).ul9uLJUM(), (te0) ((or1) tr1Var2).ul9uLJUM());
            case 9:
                return new vf0((Ads_cv) tr1Var6.ul9uLJUM(), ((z00) tr1Var5).whjgU.f6rOkeW(), ((m30) tr1Var4).whjgU, ((z00) tr1Var3).whjgU.ul9uLJUM, (ag0) ((or1) tr1Var).ul9uLJUM(), (te0) ((or1) tr1Var2).ul9uLJUM());
            case 10:
                ms1 ul9uLJUM3 = ((nu) tr1Var6).ul9uLJUM();
                Context f6rOkeW7 = ((pu) tr1Var5).f6rOkeW();
                jq jqVar5 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar5);
                return new al0(ul9uLJUM3, f6rOkeW7, jqVar5, (ScheduledExecutorService) tr1Var4.ul9uLJUM(), new t10(((pu) ((aw) tr1Var).whjgU).f6rOkeW()), ((b10) tr1Var2).f6rOkeW(), ((wu) tr1Var3).f6rOkeW());
            case 11:
                return new UI_ql0((Context) ((qr1) tr1Var3).f6rOkeW, (Executor) tr1Var6.ul9uLJUM(), (Ads_cv) tr1Var5.ul9uLJUM(), ((im0) tr1Var2).f6rOkeW(), (pl0) ((or1) tr1Var).ul9uLJUM(), new ln0(), ((wu) tr1Var4).f6rOkeW());
            case 12:
                return new um0((Context) ((qr1) tr1Var4).f6rOkeW, (Executor) tr1Var6.ul9uLJUM(), (Ads_cv) tr1Var5.ul9uLJUM(), ((im0) tr1Var3).f6rOkeW(), (pm0) ((or1) tr1Var).ul9uLJUM(), new ln0(), (jn0) ((or1) tr1Var2).ul9uLJUM());
            case 13:
                return new pn0((rq0) tr1Var6.ul9uLJUM(), (pq0) tr1Var5.ul9uLJUM(), ((fz) tr1Var3).f6rOkeW(), ((fz) tr1Var2).whjgU.O6GpiiET(), (sw) ((or1) tr1Var).ul9uLJUM(), (kp0) tr1Var4.ul9uLJUM());
            case 14:
                Context f6rOkeW8 = ((pu) tr1Var5).f6rOkeW();
                jq jqVar6 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar6);
                return new rq0(f6rOkeW8, jqVar6, (i81) ((or1) tr1Var).ul9uLJUM(), (Net_w32) tr1Var6.ul9uLJUM(), (pq0) ((or1) tr1Var2).ul9uLJUM(), (lp0) ((or1) tr1Var4).ul9uLJUM(), (ku) ((or1) tr1Var3).ul9uLJUM());
            case 15:
                return new xq0((Ads_kr0) ((or1) tr1Var).ul9uLJUM(), ((uu) tr1Var6).f6rOkeW(), ((pu) tr1Var5).f6rOkeW(), (W5H5um5N) ((or1) tr1Var2).ul9uLJUM(), (vq0) ((or1) tr1Var4).ul9uLJUM(), ((nu) tr1Var3).ul9uLJUM());
            case 16:
                return new qy0((p3) ((qr1) tr1Var4).f6rOkeW, (dy0) tr1Var6.ul9uLJUM(), (iw0) ((qr1) tr1Var3).f6rOkeW, (Context) ((qr1) tr1Var).f6rOkeW, (Map) ((qr1) tr1Var2).f6rOkeW, (f11) tr1Var5.ul9uLJUM());
            default:
                return new e01((Context) tr1Var6.ul9uLJUM(), (ExecutorService) tr1Var5.ul9uLJUM(), (zv0) tr1Var4.ul9uLJUM(), (nw0) tr1Var3.ul9uLJUM(), (f11) tr1Var2.ul9uLJUM(), (f01) ((or1) tr1Var).ul9uLJUM());
        }
    }

    public tw(pu puVar, nu nuVar, or1 or1Var, or1 or1Var2, or1 or1Var3, or1 or1Var4) {
        this.f6rOkeW = 0;
        this.whjgU = puVar;
        this.ezDzCv6 = nuVar;
        this.UgSSdblux = or1Var;
        this.HFMOOd6dn = or1Var2;
        this.ul9uLJUM = or1Var3;
        this.l844Z = or1Var4;
    }

    public tw(jy jyVar, pu puVar, or1 or1Var, m40 m40Var, pr1 pr1Var, fz fzVar) {
        this.f6rOkeW = 2;
        this.l844Z = jyVar;
        this.whjgU = puVar;
        this.ezDzCv6 = or1Var;
        this.UgSSdblux = m40Var;
        this.ul9uLJUM = pr1Var;
        this.HFMOOd6dn = fzVar;
    }

    public tw(fz fzVar, fz fzVar2, or1 or1Var, or1 or1Var2, or1 or1Var3, or1 or1Var4) {
        this.f6rOkeW = 1;
        this.UgSSdblux = fzVar;
        this.HFMOOd6dn = fzVar2;
        this.whjgU = or1Var;
        this.ezDzCv6 = or1Var2;
        this.ul9uLJUM = or1Var3;
        this.l844Z = or1Var4;
    }

    public tw(or1 or1Var, uu uuVar, pu puVar, or1 or1Var2, or1 or1Var3, nu nuVar) {
        this.f6rOkeW = 15;
        this.UgSSdblux = or1Var;
        this.whjgU = uuVar;
        this.ezDzCv6 = puVar;
        this.HFMOOd6dn = or1Var2;
        this.ul9uLJUM = or1Var3;
        this.l844Z = nuVar;
    }

    public tw(or1 or1Var, or1 or1Var2, fz fzVar, fz fzVar2, or1 or1Var3, or1 or1Var4) {
        this.f6rOkeW = 13;
        this.whjgU = or1Var;
        this.ezDzCv6 = or1Var2;
        this.l844Z = fzVar;
        this.HFMOOd6dn = fzVar2;
        this.UgSSdblux = or1Var3;
        this.ul9uLJUM = or1Var4;
    }

    public tw(qr1 qr1Var, or1 or1Var, qr1 qr1Var2, im0 im0Var, or1 or1Var2, wu wuVar) {
        this.f6rOkeW = 11;
        this.l844Z = qr1Var;
        this.whjgU = or1Var;
        this.ezDzCv6 = qr1Var2;
        this.HFMOOd6dn = im0Var;
        this.UgSSdblux = or1Var2;
        this.ul9uLJUM = wuVar;
    }

    public tw(qr1 qr1Var, or1 or1Var, qr1 qr1Var2, im0 im0Var, or1 or1Var2, or1 or1Var3) {
        this.f6rOkeW = 12;
        this.ul9uLJUM = qr1Var;
        this.whjgU = or1Var;
        this.ezDzCv6 = qr1Var2;
        this.l844Z = im0Var;
        this.UgSSdblux = or1Var2;
        this.HFMOOd6dn = or1Var3;
    }

    public tw(qr1 qr1Var, or1 or1Var, qr1 qr1Var2, qr1 qr1Var3, qr1 qr1Var4, or1 or1Var2) {
        this.f6rOkeW = 16;
        this.ul9uLJUM = qr1Var;
        this.whjgU = or1Var;
        this.l844Z = qr1Var2;
        this.UgSSdblux = qr1Var3;
        this.HFMOOd6dn = qr1Var4;
        this.ezDzCv6 = or1Var2;
    }

    public tw(qr1 qr1Var, qr1 qr1Var2, qr1 qr1Var3, or1 or1Var, or1 or1Var2, or1 or1Var3) {
        this.f6rOkeW = 17;
        this.whjgU = qr1Var;
        this.ezDzCv6 = qr1Var2;
        this.ul9uLJUM = qr1Var3;
        this.l844Z = or1Var;
        this.HFMOOd6dn = or1Var2;
        this.UgSSdblux = or1Var3;
    }

    public tw(tr1 tr1Var, z00 z00Var, m30 m30Var, v5 v5Var, tr1 tr1Var2, or1 or1Var) {
        this.f6rOkeW = 3;
        this.whjgU = tr1Var;
        this.ul9uLJUM = z00Var;
        this.l844Z = m30Var;
        this.HFMOOd6dn = v5Var;
        this.ezDzCv6 = tr1Var2;
        this.UgSSdblux = or1Var;
    }

    public tw(tr1 tr1Var, b10 b10Var, UI_op opVar, tr1 tr1Var2, or1 or1Var, or1 or1Var2) {
        this.f6rOkeW = 4;
        this.whjgU = tr1Var;
        this.ul9uLJUM = b10Var;
        this.l844Z = opVar;
        this.ezDzCv6 = tr1Var2;
        this.UgSSdblux = or1Var;
        this.HFMOOd6dn = or1Var2;
    }

    public tw(tr1 tr1Var, or1 or1Var, tr1 tr1Var2, or1 or1Var2, or1 or1Var3, or1 or1Var4) {
        this.f6rOkeW = 6;
        this.whjgU = tr1Var;
        this.UgSSdblux = or1Var;
        this.ezDzCv6 = tr1Var2;
        this.HFMOOd6dn = or1Var2;
        this.ul9uLJUM = or1Var3;
        this.l844Z = or1Var4;
    }

    public /* synthetic */ tw(tr1 tr1Var, pr1 pr1Var, pr1 pr1Var2, pr1 pr1Var3, or1 or1Var, or1 or1Var2, int i) {
        this.f6rOkeW = i;
        this.whjgU = tr1Var;
        this.ezDzCv6 = pr1Var;
        this.ul9uLJUM = pr1Var2;
        this.l844Z = pr1Var3;
        this.UgSSdblux = or1Var;
        this.HFMOOd6dn = or1Var2;
    }

    public tw(tr1 tr1Var, tr1 tr1Var2, aw awVar, tr1 tr1Var3, tr1 tr1Var4, tr1 tr1Var5) {
        this.f6rOkeW = 5;
        this.whjgU = tr1Var;
        this.ezDzCv6 = tr1Var2;
        this.UgSSdblux = awVar;
        this.ul9uLJUM = tr1Var3;
        this.l844Z = tr1Var4;
        this.HFMOOd6dn = tr1Var5;
    }

    public tw(tr1 tr1Var, tr1 tr1Var2, tr1 tr1Var3, aw awVar, b10 b10Var, tr1 tr1Var4) {
        this.f6rOkeW = 10;
        this.whjgU = tr1Var;
        this.ezDzCv6 = tr1Var2;
        this.ul9uLJUM = tr1Var3;
        this.UgSSdblux = awVar;
        this.HFMOOd6dn = b10Var;
        this.l844Z = tr1Var4;
    }
}
