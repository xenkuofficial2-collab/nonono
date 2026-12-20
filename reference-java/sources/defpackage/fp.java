package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class fp implements pr1 {
    public final tr1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final tr1 ul9uLJUM;
    public final tr1 whjgU;

    public /* synthetic */ fp(tr1 tr1Var, tr1 tr1Var2, tr1 tr1Var3, int i) {
        this.f6rOkeW = i;
        this.whjgU = tr1Var;
        this.ezDzCv6 = tr1Var2;
        this.ul9uLJUM = tr1Var3;
    }

    public xh0 HFMOOd6dn() {
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new xh0(jqVar, ((pu) this.whjgU).f6rOkeW(), (fc0) ((or1) this.ezDzCv6).ul9uLJUM(), (String) ((or1) this.ul9uLJUM).ul9uLJUM(), 8);
    }

    public xh0 UgSSdblux() {
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new xh0(jqVar, (ViewGroup) ((zk) ((v5) this.whjgU).whjgU).AAWjF6fH, (Context) ((or1) this.ezDzCv6).ul9uLJUM(), ((ur1) this.ul9uLJUM).ul9uLJUM());
    }

    public xh0 ezDzCv6() {
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new xh0(jqVar, ((pu) this.whjgU).f6rOkeW(), ((b10) this.ezDzCv6).f6rOkeW(), (ViewGroup) ((zk) ((v5) this.ul9uLJUM).whjgU).AAWjF6fH, 0);
    }

    public Graphics_VfGLH9F f6rOkeW() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.whjgU.ul9uLJUM();
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        jq jqVar2 = kq.whjgU;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
        Context f6rOkeW = ((pu) ((aw) this.ezDzCv6).whjgU).f6rOkeW();
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new Graphics_VfGLH9F(scheduledExecutorService, jqVar, jqVar2, new qc0(f6rOkeW, jqVar, 1), or1.whjgU((tw) this.ul9uLJUM), 12);
    }

    public fi0 l844Z() {
        Graphics_ucfY3hUbt.lfEweIeJ(((pn) ((kl0) this.whjgU).whjgU.QVd7WzeM).ETXmI);
        eq eqVar = (eq) this.ezDzCv6.ul9uLJUM();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.ul9uLJUM.ul9uLJUM();
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new fi0(eqVar, scheduledExecutorService, jqVar);
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        Set set;
        switch (this.f6rOkeW) {
            case 0:
                ms1 ms1Var = (ms1) ((qr1) this.ezDzCv6).f6rOkeW;
                return new ep(ms1Var);
            case 1:
                vQk05GH f6rOkeW = ((wu) this.whjgU).f6rOkeW();
                JSONObject jSONObject = (JSONObject) ((or1) this.ezDzCv6).ul9uLJUM();
                String str = (String) ((pr1) this.ul9uLJUM).ul9uLJUM();
                boolean equals = "native".equals(str);
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                return new v8(UUID.randomUUID().toString(), f6rOkeW, str, jSONObject, equals);
            case 2:
                return new PoseTrack_ky((UI_zs) ((UI_dy) this.whjgU).whjgU.yzolvGg, (da0) this.ezDzCv6.ul9uLJUM(), ((fz) this.ul9uLJUM).f6rOkeW());
            case 3:
                Context context = (Context) this.whjgU.ul9uLJUM();
                vQk05GH f6rOkeW2 = ((wu) this.ezDzCv6).f6rOkeW();
                zm0 f6rOkeW3 = ((fz) this.ul9uLJUM).f6rOkeW();
                bp bpVar = f6rOkeW3.efpUr;
                if (bpVar == null) {
                    return null;
                }
                dn0 dn0Var = f6rOkeW3.rj2oTU;
                return new zo(context, f6rOkeW2, bpVar, dn0Var != null ? dn0Var.whjgU : null);
            case 4:
                m10 m10Var = new m10(((g10) this.whjgU).whjgU.ul9uLJUM());
                Set ul9uLJUM = ((ur1) this.ezDzCv6).ul9uLJUM();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new n10(m10Var, ul9uLJUM, jqVar, (ScheduledExecutorService) this.ul9uLJUM.ul9uLJUM());
            case 5:
                return new h20(((ur1) this.whjgU).ul9uLJUM(), ((fz) this.ezDzCv6).f6rOkeW(), ((fz) this.ul9uLJUM).whjgU());
            case 6:
                return new UI_a40((Context) this.whjgU.ul9uLJUM(), ((ur1) this.ezDzCv6).ul9uLJUM(), ((fz) this.ul9uLJUM).f6rOkeW());
            case 7:
                UI_u50 f6rOkeW4 = ((v5) this.whjgU).f6rOkeW();
                v50 v50Var = (v50) ((v40) this.ezDzCv6).whjgU.ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(v50Var);
                Executor executor = (Executor) this.ul9uLJUM.ul9uLJUM();
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                return new s60(f6rOkeW4, v50Var, executor, jqVar2);
            case 8:
                return whjgU();
            case 9:
                int i = ((b10) this.ul9uLJUM).f6rOkeW().K9OlLG.AAWjF6fH;
                if (i != 0) {
                    return i + (-1) != 0 ? ((h3) this.ezDzCv6).whjgU() : ((h3) this.whjgU).whjgU();
                }
                throw null;
            case 10:
                String str2 = ((pn) ((kl0) this.whjgU).whjgU.QVd7WzeM).K9OlLG;
                Graphics_ucfY3hUbt.lfEweIeJ(str2);
                Context f6rOkeW5 = ((pu) this.ezDzCv6).f6rOkeW();
                jq jqVar3 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                Map ul9uLJUM2 = ((rr1) this.ul9uLJUM).ul9uLJUM();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.JobcrRZ)).booleanValue()) {
                    ja jaVar = new ja(new JFQRMx(f6rOkeW5, 9));
                    synchronized (jaVar) {
                        if (jaVar.ezDzCv6) {
                            try {
                                fc fcVar = jaVar.whjgU;
                                fcVar.whjgU();
                                ((gc) fcVar.AAWjF6fH).efpUr(str2);
                            } catch (NullPointerException e) {
                                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMobClearcutLogger.modify", e);
                            }
                        }
                    }
                    set = Collections.singleton(new y30(new i90(jaVar, ul9uLJUM2), jqVar3));
                } else {
                    set = Collections.EMPTY_SET;
                }
                Graphics_ucfY3hUbt.lfEweIeJ(set);
                return set;
            case 11:
                jq jqVar4 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar4);
                return new ja0(jqVar4, (Net_w32) this.whjgU.ul9uLJUM(), ((ei6MKI) this.ezDzCv6).f6rOkeW(), new f91(), ((pu) this.ul9uLJUM).f6rOkeW());
            case 12:
                Context f6rOkeW6 = ((pu) this.whjgU).f6rOkeW();
                WeakReference weakReference = ((ou) this.ezDzCv6).whjgU.ul9uLJUM;
                Graphics_ucfY3hUbt.lfEweIeJ(weakReference);
                Ads_tb0 tb0Var = (Ads_tb0) ((or1) this.ul9uLJUM).ul9uLJUM();
                jq jqVar5 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar5);
                return new UI_zb0(f6rOkeW6, weakReference, tb0Var, jqVar5);
            case 13:
                return f6rOkeW();
            case 14:
                return ezDzCv6();
            case 15:
                YKige yKige = (YKige) this.whjgU;
                jq jqVar6 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar6);
                ki0 ki0Var = new ki0(jqVar6, yKige.whjgU.f6rOkeW(), 2);
                W5H5um5N w5H5um5N = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar6);
                return new cj0(ki0Var, ((Long) sd.ezDzCv6.udFZ2CUi()).longValue(), w5H5um5N, jqVar6, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 16:
                Context f6rOkeW7 = ((YKige) this.whjgU).whjgU.f6rOkeW();
                jq jqVar7 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar7);
                ki0 ki0Var2 = new ki0(f6rOkeW7, jqVar7, 6);
                W5H5um5N w5H5um5N2 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar7);
                return new cj0(ki0Var2, 2147483647L, w5H5um5N2, jqVar7, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 17:
                xh0 HFMOOd6dn = ((fp) this.whjgU).HFMOOd6dn();
                W5H5um5N w5H5um5N3 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                jq jqVar8 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar8);
                return new cj0(HFMOOd6dn, ((Long) sd.ul9uLJUM.udFZ2CUi()).longValue(), w5H5um5N3, jqVar8, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 18:
                uh0 uh0Var = new uh0(0, ((pu) ((wh0) this.whjgU).f6rOkeW).f6rOkeW());
                W5H5um5N w5H5um5N4 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                jq jqVar9 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar9);
                return new cj0(uh0Var, 2147483647L, w5H5um5N4, jqVar9, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 19:
                ni0 ul9uLJUM3 = ((oi0) this.whjgU).ul9uLJUM();
                W5H5um5N w5H5um5N5 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                jq jqVar10 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar10);
                return new cj0(ul9uLJUM3, ((Long) sd.f6rOkeW.udFZ2CUi()).longValue(), w5H5um5N5, jqVar10, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 20:
                ni0 ul9uLJUM4 = ((ui0) this.whjgU).ul9uLJUM();
                W5H5um5N w5H5um5N6 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                jq jqVar11 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar11);
                return new cj0(ul9uLJUM4, 2147483647L, w5H5um5N6, jqVar11, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 21:
                ki0 ul9uLJUM5 = ((wi0) this.whjgU).ul9uLJUM();
                W5H5um5N w5H5um5N7 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                jq jqVar12 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar12);
                return new cj0(ul9uLJUM5, ((Long) sd.whjgU.udFZ2CUi()).longValue(), w5H5um5N7, jqVar12, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 22:
                ni0 ul9uLJUM6 = ((yj0) this.whjgU).ul9uLJUM();
                W5H5um5N w5H5um5N8 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                jq jqVar13 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar13);
                return new cj0(ul9uLJUM6, ((Long) sd.l844Z.udFZ2CUi()).longValue(), w5H5um5N8, jqVar13, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 23:
                fi0 ul9uLJUM7 = ((gk0) this.whjgU).ul9uLJUM();
                W5H5um5N w5H5um5N9 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                jq jqVar14 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar14);
                return new cj0(ul9uLJUM7, 2147483647L, w5H5um5N9, jqVar14, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 24:
                xh0 ul9uLJUM8 = ((ok0) this.whjgU).ul9uLJUM();
                W5H5um5N w5H5um5N10 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                jq jqVar15 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar15);
                return new cj0(ul9uLJUM8, ((Long) sd.HFMOOd6dn.udFZ2CUi()).longValue(), w5H5um5N10, jqVar15, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 25:
                ki0 ul9uLJUM9 = ((zk0) this.whjgU).ul9uLJUM();
                W5H5um5N w5H5um5N11 = (W5H5um5N) ((or1) this.ezDzCv6).ul9uLJUM();
                jq jqVar16 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar16);
                return new cj0(ul9uLJUM9, ((Long) sd.pCMOplmOO.udFZ2CUi()).longValue(), w5H5um5N11, jqVar16, (da0) ((or1) this.ul9uLJUM).ul9uLJUM());
            case 26:
                return UgSSdblux();
            case 27:
                return HFMOOd6dn();
            case 28:
                return l844Z();
            default:
                return new Ads_xm0((um0) ((or1) this.whjgU).ul9uLJUM(), (pm0) ((or1) this.ezDzCv6).ul9uLJUM(), (jn0) ((or1) this.ul9uLJUM).ul9uLJUM());
        }
    }

    public Graphics_hp whjgU() {
        jq jqVar = kq.f6rOkeW;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        Graphics_g70 f6rOkeW = ((r50) this.whjgU).f6rOkeW();
        UI_op opVar = (UI_op) this.ezDzCv6;
        Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
        return new Graphics_hp(jqVar, f6rOkeW, new Net_M1A8Hm7(10, jqVar, ((r50) opVar.whjgU).f6rOkeW(), (ba0) ((or1) opVar.ezDzCv6).ul9uLJUM(), false), (ba0) ((or1) this.ul9uLJUM).ul9uLJUM(), 15);
    }
}
