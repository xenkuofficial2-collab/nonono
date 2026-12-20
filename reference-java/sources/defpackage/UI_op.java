package defpackage;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UI_op implements pr1 {
    public final tr1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public /* synthetic */ UI_op(Object obj, tr1 tr1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = tr1Var;
    }

    public WorkMgr_UtE8I3HR0 f6rOkeW() {
        return new WorkMgr_UtE8I3HR0(new rd0(((pu) ((aw) this.whjgU).whjgU).f6rOkeW()), 24, (jq) this.ezDzCv6.ul9uLJUM());
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        View view;
        switch (this.f6rOkeW) {
            case 0:
                Context context = (Context) ((qr1) this.whjgU).f6rOkeW;
                gp gpVar = (gp) this.ezDzCv6;
                return new np(context, new WorkMgr_kKz4q((W5H5um5N) gpVar.ezDzCv6.f6rOkeW, 20, (ep) gpVar.whjgU.ul9uLJUM()));
            case 1:
                return new v01(((rr1) this.whjgU).ul9uLJUM(), 20, ((rr1) this.ezDzCv6).ul9uLJUM());
            case 2:
                return ((UI_ktUO5n5xH) this.whjgU).wZgCypW(((ur1) this.ezDzCv6).ul9uLJUM());
            case 3:
                return new zh0(((fp) this.whjgU).ezDzCv6(), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.rhEsU5)).intValue(), (ScheduledExecutorService) this.ezDzCv6.ul9uLJUM());
            case 4:
                return new zh0(new uh0(2, ((m80) this.whjgU).whjgU.f6rOkeW()), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.u4ojcAg)).intValue(), (ScheduledExecutorService) this.ezDzCv6.ul9uLJUM());
            case 5:
                return new zh0(((fp) this.whjgU).UgSSdblux(), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wiWiPZB)).intValue(), (ScheduledExecutorService) this.ezDzCv6.ul9uLJUM());
            case 6:
                Boolean bool = (Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HIkfds);
                bool.booleanValue();
                return true == bool.booleanValue() ? ((UI_zx) this.whjgU).ezDzCv6() : ((h3) this.ezDzCv6).whjgU();
            case 7:
                return new oy((UI_zs) ((UI_dy) this.whjgU).whjgU.yzolvGg, (Executor) this.ezDzCv6.ul9uLJUM());
            case 8:
                String str = (String) ((or1) this.ezDzCv6).ul9uLJUM();
                te0 te0Var = ((y00) this.whjgU).UgSSdblux;
                return te0Var != null ? te0Var : new te0(str);
            case 9:
                ((pu) this.ezDzCv6).f6rOkeW();
                Context context2 = ((y00) this.whjgU).f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(context2);
                return context2;
            case 10:
                Set ul9uLJUM = ((ur1) this.ezDzCv6).ul9uLJUM();
                l30 l30Var = (l30) this.whjgU;
                if (((i10) l30Var.K9OlLG) == null) {
                    l30Var.K9OlLG = new i10(ul9uLJUM);
                }
                i10 i10Var = (i10) l30Var.K9OlLG;
                Graphics_ucfY3hUbt.lfEweIeJ(i10Var);
                return i10Var;
            case 11:
                return new k40((x80) ((tr1) this.whjgU).ul9uLJUM(), ((fz) this.ezDzCv6).whjgU.O6GpiiET());
            case 12:
                Set kYyJL6z = ((WorkMgr_UtE8I3HR0) this.whjgU).kYyJL6z((o00) ((or1) this.ezDzCv6).ul9uLJUM());
                Graphics_ucfY3hUbt.lfEweIeJ(kYyJL6z);
                return kYyJL6z;
            case 13:
                return new y30(new ay(1, (UI_zs) ((WorkMgr_UtE8I3HR0) this.whjgU).QVd7WzeM), (Executor) this.ezDzCv6.ul9uLJUM());
            case 14:
                zm0 f6rOkeW = ((fz) this.whjgU).f6rOkeW();
                JSONObject jSONObject = (JSONObject) ((h50) this.ezDzCv6).whjgU.ADIKda;
                Graphics_ucfY3hUbt.lfEweIeJ(jSONObject);
                return new v50(f6rOkeW, jSONObject);
            case 15:
                return new y30(new f80(((k50) this.whjgU).whjgU.f6rOkeW()), (Executor) this.ezDzCv6.ul9uLJUM());
            case 16:
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new Net_M1A8Hm7(10, jqVar, ((r50) this.whjgU).f6rOkeW(), (ba0) ((or1) this.ezDzCv6).ul9uLJUM(), false);
            case 17:
                UI_o50 o50Var = (UI_o50) ((kj0) this.whjgU).ul9uLJUM();
                UI_u50 f6rOkeW2 = ((v5) this.ezDzCv6).f6rOkeW();
                UI_p70 p70Var = new UI_p70("com.google.android.gms.ads.internal.instream.client.IInstreamAd");
                synchronized (f6rOkeW2) {
                    view = f6rOkeW2.wZgCypW;
                }
                p70Var.ADIKda = view;
                p70Var.AAWjF6fH = f6rOkeW2.qLct9R1Ik();
                p70Var.QVd7WzeM = o50Var;
                p70Var.ETXmI = false;
                p70Var.yzolvGg = false;
                if (f6rOkeW2.pCMOplmOO() != null) {
                    f6rOkeW2.pCMOplmOO().vMWSEP5G(p70Var);
                }
                return p70Var;
            case 18:
                return new g80((v10) ((or1) this.whjgU).ul9uLJUM(), ((fz) this.ezDzCv6).f6rOkeW());
            case 19:
                return new Ads_b90(UI_un0.j8bBm6Bc(((YKige) this.whjgU).whjgU.f6rOkeW()), (a90) ((or1) this.ezDzCv6).ul9uLJUM());
            case 20:
                return new i90((ja) ((or1) this.whjgU).ul9uLJUM(), ((rr1) this.ezDzCv6).ul9uLJUM());
            case 21:
                return new PoseTrack_ua0((iv) ((qr1) this.whjgU).f6rOkeW, new UI_kt(5, (mh) ((ta0) this.ezDzCv6).whjgU.f6rOkeW));
            case 22:
                jq jqVar2 = kq.whjgU;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                jq jqVar3 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                return new Graphics_hp(jqVar2, jqVar3, new qc0((Context) ((ma0) this.whjgU).whjgU.ul9uLJUM(), jqVar3, 0), or1.whjgU((tw) this.ezDzCv6), 16);
            case 23:
                Map map = ((sr1) this.whjgU).f6rOkeW;
                jq jqVar4 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar4);
                return new zc0(map, jqVar4, new o20(((g10) this.ezDzCv6).whjgU.ul9uLJUM()));
            case 24:
                jq jqVar5 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar5);
                return new UI_SfPYoFu(12, jqVar5, ((aw) this.whjgU).f6rOkeW(), or1.whjgU((tw) this.ezDzCv6));
            case 25:
                return f6rOkeW();
            case 26:
                return new sd0(((ei6MKI) this.whjgU).ezDzCv6(), ((nu) this.ezDzCv6).ul9uLJUM());
            case 27:
                return new ud0(((UI_op) this.whjgU).f6rOkeW(), 6, ((nu) this.ezDzCv6).ul9uLJUM());
            case 28:
                td0 td0Var = (td0) ((or1) this.whjgU).ul9uLJUM();
                UI_op opVar = (UI_op) this.ezDzCv6;
                return new i90(td0Var, new ud0(((UI_op) opVar.whjgU).f6rOkeW(), 6, ((nu) opVar.ezDzCv6).ul9uLJUM()));
            default:
                z50 z50Var = (z50) this.whjgU;
                jq jqVar6 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar6);
                mn0 f6rOkeW3 = z50Var.whjgU.f6rOkeW();
                return new zh0(new bi0(jqVar6, f6rOkeW3, 0), ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.bvnWFGXfW)).intValue(), (ScheduledExecutorService) this.ezDzCv6.ul9uLJUM());
        }
    }
}
