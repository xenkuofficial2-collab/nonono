package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class v5 implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public /* synthetic */ v5(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    public UI_u50 f6rOkeW() {
        UI_u50 u50Var = (UI_u50) ((l10) this.whjgU).AAWjF6fH;
        Graphics_ucfY3hUbt.lfEweIeJ(u50Var);
        return u50Var;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        Object obj;
        int i = this.f6rOkeW;
        Skjdi skjdi = null;
        int i2 = 7;
        int i3 = 5;
        int i4 = 15;
        int i5 = 13;
        int i6 = 0;
        int i7 = 6;
        Object obj2 = this.whjgU;
        switch (i) {
            case 0:
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new c5(jqVar, i6, ((fp) obj2).f6rOkeW());
            case 1:
                return new gw(i6, new t10(((pu) ((aw) obj2).whjgU).f6rOkeW()));
            case 2:
                return (ViewGroup) ((zk) obj2).AAWjF6fH;
            case 3:
                return ((UI_zx) obj2).f6rOkeW();
            case 4:
                fp fpVar = (fp) obj2;
                return new y30(new PoseTrack_ky((UI_zs) ((UI_dy) fpVar.whjgU).whjgU.yzolvGg, (da0) fpVar.ezDzCv6.ul9uLJUM(), ((fz) fpVar.ul9uLJUM).f6rOkeW()), kq.f6rOkeW);
            case 5:
                UI_op opVar = (UI_op) obj2;
                oy oyVar = new oy((UI_zs) ((UI_dy) opVar.whjgU).whjgU.yzolvGg, (Executor) opVar.ezDzCv6.ul9uLJUM());
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UU8WC0B)).booleanValue()) {
                    y30 y30Var = new y30(oyVar, kq.f6rOkeW);
                    int Ads_i8 = n41.QVd7WzeM;
                    obj = new o41(y30Var);
                } else {
                    int UI_i9 = n41.QVd7WzeM;
                    obj = s51.qLct9R1Ik;
                }
                Graphics_ucfY3hUbt.lfEweIeJ(obj);
                return obj;
            case 6:
                return ((UI_l00) obj2).f6rOkeW();
            case 7:
                jy jyVar = (jy) obj2;
                return new vy(new kp(((pu) jyVar.whjgU).f6rOkeW(), ((b10) jyVar.ezDzCv6).f6rOkeW().HFMOOd6dn));
            case 8:
                return new az(((rr1) obj2).ul9uLJUM());
            case 9:
                return new q00(((fz) obj2).whjgU());
            case 10:
                return (MediaCodec_y40) obj2;
            case 11:
                y50 y50Var = (y50) ((a50) obj2).f6rOkeW.AAWjF6fH;
                Graphics_ucfY3hUbt.lfEweIeJ(y50Var);
                Set singleton = y50Var.ul9uLJUM != null ? Collections.singleton("banner") : Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(singleton);
                return singleton;
            case 12:
                v50 v50Var = (v50) ((v40) obj2).whjgU.ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(v50Var);
                JSONObject jSONObject = v50Var.whjgU;
                if (jSONObject == null) {
                    try {
                        jSONObject = new JSONObject(v50Var.f6rOkeW.nccOKIk2y);
                    } catch (JSONException unused) {
                        return null;
                    }
                }
                return jSONObject;
            case 13:
                Ads_j50 j50Var = new Ads_j50(((k50) obj2).whjgU.f6rOkeW());
                s50 s50Var = new s50();
                s50Var.f6rOkeW = j50Var;
                return s50Var;
            case 14:
                UI_u50 u50Var = (UI_u50) ((l10) obj2).AAWjF6fH;
                Graphics_ucfY3hUbt.lfEweIeJ(u50Var);
                return u50Var;
            case 15:
                return new rw(1, (UI_zs) ((pr1) obj2).ul9uLJUM());
            case 16:
                return new y30(new rw(1, (UI_zs) ((pr1) ((v5) obj2).whjgU).ul9uLJUM()), kq.UgSSdblux);
            case 17:
                ju juVar = (ju) obj2;
                GyiDYV3 gyiDYV3 = (GyiDYV3) juVar.whjgU.ul9uLJUM();
                ExecutorService executorService = kq.HFMOOd6dn;
                Graphics_ucfY3hUbt.lfEweIeJ(executorService);
                return new x80(new pv0(gyiDYV3, new yc0(7, executorService), (y80) juVar.ezDzCv6.ul9uLJUM(), new to(24)));
            case 18:
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                UI_op opVar2 = (UI_op) obj2;
                Set singleton2 = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.JobcrRZ)).booleanValue() ? Collections.singleton(new y30(new i90((ja) ((or1) opVar2.whjgU).ul9uLJUM(), ((rr1) opVar2.ezDzCv6).ul9uLJUM()), jqVar2)) : Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(singleton2);
                return singleton2;
            case 19:
                jy jyVar2 = (jy) obj2;
                xc0 xc0Var = new xc0(((pu) jyVar2.whjgU).f6rOkeW(), (Analytics_lp) jyVar2.ezDzCv6.ul9uLJUM());
                jq jqVar3 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                return new y30(xc0Var, jqVar3);
            case 20:
                UI_op opVar3 = (UI_op) obj2;
                td0 td0Var = (td0) ((or1) opVar3.whjgU).ul9uLJUM();
                UI_op opVar4 = (UI_op) opVar3.ezDzCv6;
                i90 i90Var = new i90(td0Var, new ud0(((UI_op) opVar4.whjgU).f6rOkeW(), 6, ((nu) opVar4.ezDzCv6).ul9uLJUM()));
                jq jqVar4 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar4);
                return new y30(i90Var, jqVar4);
            case 21:
                return new uh0(5, ((z00) obj2).whjgU.ezDzCv6);
            case 22:
                Graphics_ucfY3hUbt.lfEweIeJ(kq.f6rOkeW);
                Graphics_ucfY3hUbt.lfEweIeJ(((pn) ((kl0) obj2).whjgU.QVd7WzeM).ETXmI);
                return new il0();
            case 23:
                Context context = ((ou) obj2).whjgU.whjgU;
                Graphics_ucfY3hUbt.lfEweIeJ(context);
                ExecutorService executorService2 = kq.HFMOOd6dn;
                Graphics_ucfY3hUbt.lfEweIeJ(executorService2);
                av0 av0Var = av0.ADIKda;
                return new gJtZui6(new UixmBi(av0Var, PoseTrack_b2K87u.jFnKp, new GEPD1syw(2, context)), Timeline_xc1.LjzdkTaiR(new YxwFqnhGZ(iSrlW8ZYG.ADIKda, skjdi, i4)), new Graphics_eUIIUBuip(1), EffectDef_VVuLd.whjgU(new ypHWXh(executorService2)));
            case 24:
                UI_ix0 ix0Var = (UI_ix0) ((or1) new UI_ktUO5n5xH((k30) ((UI_kt) ((cw0) obj2).ul9uLJUM()).AAWjF6fH).yzolvGg).ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(ix0Var);
                return ix0Var;
            case 25:
                k30 k30Var = (k30) ((z30) ((cw0) obj2).ul9uLJUM()).AAWjF6fH;
                qr1 qr1Var = (qr1) k30Var.whjgU;
                qr1 qr1Var2 = (qr1) k30Var.ul9uLJUM;
                or1 f6rOkeW = or1.f6rOkeW(new cg0(qr1Var, qr1Var2, (or1) k30Var.pCMOplmOO, i2));
                or1 f6rOkeW2 = or1.f6rOkeW(new mx(qr1Var, f6rOkeW, i5));
                or1 or1Var = (or1) k30Var.ADIKda;
                or1 or1Var2 = (or1) k30Var.ezDzCv6;
                qr1 qr1Var3 = (qr1) k30Var.l844Z;
                or1 f6rOkeW3 = or1.f6rOkeW(new i50(f6rOkeW2, or1Var, or1Var2, qr1Var3, 1));
                or1 f6rOkeW4 = or1.f6rOkeW(new kd(or1.f6rOkeW(new kd(f6rOkeW2, or1Var, qr1Var)), qr1Var2, or1Var, 3));
                or1 f6rOkeW5 = or1.f6rOkeW(new kj0((or1) k30Var.LyrUgTu, 14));
                or1 f6rOkeW6 = or1.f6rOkeW(AudioDecodeAAC_Merged.AAWjF6fH);
                UI_ix0 ix0Var2 = (UI_ix0) or1.f6rOkeW(new h3(or1.f6rOkeW(new zy0(f6rOkeW3, or1.f6rOkeW(new UI_l00(qr1Var, f6rOkeW2, f6rOkeW4, or1Var, qr1Var2, or1.f6rOkeW(new kz0(f6rOkeW5, f6rOkeW6, or1Var, 0)), f6rOkeW)), f6rOkeW4, or1Var, (or1) k30Var.UgSSdblux, qr1Var3, 0)), or1.f6rOkeW(new zy0(or1.f6rOkeW(new px(qr1Var, or1.f6rOkeW(new cg0(qr1Var, qr1Var3, (or1) k30Var.QVd7WzeM, i7)), f6rOkeW, qr1Var3, f6rOkeW6)), f6rOkeW4, f6rOkeW3, or1Var, qr1Var2, qr1Var3, 1)), f6rOkeW4, qr1Var3, 19)).ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(ix0Var2);
                return ix0Var2;
            case 26:
                k30 k30Var2 = (k30) ((MediaCodec_q20) ((cw0) obj2).ul9uLJUM()).AAWjF6fH;
                or1 or1Var3 = (or1) k30Var2.ezDzCv6;
                or1 or1Var4 = (or1) k30Var2.ADIKda;
                qr1 qr1Var4 = (qr1) k30Var2.l844Z;
                or1 f6rOkeW7 = or1.f6rOkeW(new cg0(or1Var3, or1Var4, qr1Var4, 8));
                or1 f6rOkeW8 = or1.f6rOkeW(EffectDef_kg2B870dM.HFMOOd6dn);
                qr1 qr1Var5 = (qr1) k30Var2.whjgU;
                qr1 qr1Var6 = (qr1) k30Var2.ul9uLJUM;
                or1 f6rOkeW9 = or1.f6rOkeW(new tw(qr1Var5, qr1Var6, qr1Var4, (or1) k30Var2.HFMOOd6dn, or1Var4, f6rOkeW8));
                or1 or1Var5 = (or1) k30Var2.LyrUgTu;
                or1 f6rOkeW10 = or1.f6rOkeW(new kj0(or1Var5, i4));
                or1 or1Var6 = (or1) k30Var2.wZgCypW;
                or1 f6rOkeW11 = or1.f6rOkeW(new px(or1.f6rOkeW(new kd(f6rOkeW10, or1Var6, or1Var4, 4)), or1.f6rOkeW(new kd(or1.f6rOkeW(new kj0(or1Var5, 16)), or1Var6, or1Var4, i3)), or1.f6rOkeW(new kd(or1.f6rOkeW(new kj0(or1Var5, 17)), or1Var6, or1Var4, i7)), qr1Var6, or1Var4));
                UI_ix0 ix0Var3 = (UI_ix0) or1.f6rOkeW(new h3(or1.f6rOkeW(new zy0(f6rOkeW7, f6rOkeW9, f6rOkeW11, or1Var4, (or1) k30Var2.UgSSdblux, qr1Var4, 0)), or1.f6rOkeW(new UI_l00((or1) k30Var2.pCMOplmOO, f6rOkeW7, f6rOkeW11, (or1) k30Var2.QVd7WzeM, or1Var4, qr1Var4, qr1Var6)), f6rOkeW11, qr1Var4, 19)).ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(ix0Var3);
                return ix0Var3;
            default:
                k30 k30Var3 = (k30) ((Billing_jm) ((cw0) obj2).ul9uLJUM()).AAWjF6fH;
                or1 or1Var7 = (or1) k30Var3.ADIKda;
                or1 f6rOkeW12 = or1.f6rOkeW(new kj0(or1Var7, 18));
                or1 f6rOkeW13 = or1.f6rOkeW(EffectDef_P7QN3tBz.rGxYDgGQl);
                qr1 qr1Var7 = (qr1) k30Var3.ul9uLJUM;
                or1 f6rOkeW14 = or1.f6rOkeW(new jy(qr1Var7, or1Var7, i5));
                or1 or1Var8 = (or1) k30Var3.UgSSdblux;
                qr1 qr1Var8 = (qr1) k30Var3.l844Z;
                UI_ix0 ix0Var4 = (UI_ix0) or1.f6rOkeW(new h3(or1.f6rOkeW(new zy0(f6rOkeW12, f6rOkeW13, f6rOkeW14, or1Var7, or1Var8, qr1Var8, 0)), or1.f6rOkeW(new UI_l00((or1) k30Var3.pCMOplmOO, f6rOkeW12, f6rOkeW14, (or1) k30Var3.QVd7WzeM, or1Var7, qr1Var8, qr1Var7)), f6rOkeW14, qr1Var8, 19)).ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(ix0Var4);
                return ix0Var4;
        }
    }
}
