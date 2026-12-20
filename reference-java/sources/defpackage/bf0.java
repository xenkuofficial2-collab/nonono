package defpackage;

import android.content.Context;
import android.os.RemoteException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class bf0 implements ue0 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Context whjgU;

    public /* synthetic */ bf0(Context context, Object obj, int i) {
        this.f6rOkeW = i;
        this.whjgU = context;
        this.ezDzCv6 = obj;
    }

    @Override // defpackage.ue0
    public final void f6rOkeW(in0 in0Var, zm0 zm0Var, re0 re0Var) {
        int i = this.f6rOkeW;
        Context context = this.whjgU;
        switch (i) {
            case 0:
                try {
                    vk vkVar = (vk) re0Var.whjgU;
                    vkVar.Cv9s9ayQ(zm0Var.nRQYckxJL);
                    vkVar.KWsiwx2xp(zm0Var.EdgpIq, zm0Var.v1apS.toString(), ((mn0) in0Var.f6rOkeW.AAWjF6fH).ul9uLJUM, new Pb4JcqXq(context), new Ads_af0(re0Var), (uj) re0Var.ezDzCv6);
                    return;
                } catch (RemoteException e) {
                    s90.whjgU();
                    throw new on0(e);
                }
            case 1:
                try {
                    vk vkVar2 = (vk) re0Var.whjgU;
                    vkVar2.Cv9s9ayQ(zm0Var.nRQYckxJL);
                    vkVar2.UwABhz(zm0Var.EdgpIq, zm0Var.v1apS.toString(), ((mn0) in0Var.f6rOkeW.AAWjF6fH).ul9uLJUM, new Pb4JcqXq(context), new Ads_nf0(this, re0Var), (uj) re0Var.ezDzCv6);
                    return;
                } catch (RemoteException e2) {
                    s90.whjgU();
                    throw new on0(e2);
                }
            default:
                try {
                    Object obj = re0Var.whjgU;
                    w10 w10Var = re0Var.ezDzCv6;
                    vk vkVar3 = (vk) obj;
                    String str = zm0Var.nRQYckxJL;
                    JSONObject jSONObject = zm0Var.v1apS;
                    vkVar3.Cv9s9ayQ(str);
                    mn0 mn0Var = (mn0) in0Var.f6rOkeW.AAWjF6fH;
                    int i2 = mn0Var.K9OlLG.AAWjF6fH;
                    String str2 = zm0Var.EdgpIq;
                    if (i2 == 3) {
                        vkVar3.vzmVbI(str2, jSONObject.toString(), mn0Var.ul9uLJUM, new Pb4JcqXq(context), new Ads_hg0(this, re0Var), (uj) w10Var);
                    } else {
                        vkVar3.QcPIEQ(str2, jSONObject.toString(), mn0Var.ul9uLJUM, new Pb4JcqXq(context), new Ads_hg0(this, re0Var), (uj) w10Var);
                    }
                    return;
                } catch (RemoteException unused) {
                    s90.whjgU();
                    return;
                }
        }
    }

    @Override // defpackage.ue0
    public final Object whjgU(in0 in0Var, zm0 zm0Var, re0 re0Var) {
        int i = this.f6rOkeW;
        int i2 = 22;
        Object obj = this.ezDzCv6;
        UI_zs zsVar = null;
        switch (i) {
            case 0:
                UI_ktUO5n5xH ktuo5n5xh = new UI_ktUO5n5xH(zm0Var, (vk) re0Var.whjgU, PIWWIs.APP_OPEN_AD);
                Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(in0Var, zm0Var, re0Var.f6rOkeW);
                WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(ktuo5n5xh, i2, zsVar);
                yvIgG yvigg = new yvIgG(zm0Var.vm8bbaTX, 4);
                fv fvVar = (fv) obj;
                Ads_cv cvVar = fvVar.ezDzCv6;
                fv fvVar2 = fvVar.ul9uLJUM;
                dv dvVar = new dv(cvVar, fvVar2, m1A8Hm7, utE8I3HR0, yvigg);
                or1 or1Var = dvVar.rj2oTU;
                ktuo5n5xh.yzolvGg = (p10) or1Var.ul9uLJUM();
                ((jf0) re0Var.ezDzCv6).RWmEqU2p(new ng0((f10) dvVar.LjzdkTaiR.ul9uLJUM(), (b40) dvVar.u7AVZt5.ul9uLJUM(), (p10) or1Var.ul9uLJUM(), (v10) dvVar.v1apS.ul9uLJUM(), (x10) dvVar.nccOKIk2y.ul9uLJUM(), (a30) fvVar2.w1oFEcp8.ul9uLJUM(), (g20) dvVar.efpUr.ul9uLJUM(), (j40) dvVar.wG8XtF.ul9uLJUM(), (y20) dvVar.YjE2wtb2.ul9uLJUM(), (n10) dvVar.JDp16.ul9uLJUM()));
                return dvVar.BeCsUfuE();
            case 1:
                UI_ktUO5n5xH ktuo5n5xh2 = new UI_ktUO5n5xH(zm0Var, (vk) re0Var.whjgU, PIWWIs.INTERSTITIAL);
                Net_M1A8Hm7 m1A8Hm72 = new Net_M1A8Hm7(in0Var, zm0Var, re0Var.f6rOkeW);
                WorkMgr_UtE8I3HR0 utE8I3HR02 = new WorkMgr_UtE8I3HR0(ktuo5n5xh2, i2, zsVar);
                kv kvVar = (kv) obj;
                Ads_cv cvVar2 = kvVar.whjgU;
                kv kvVar2 = kvVar.ezDzCv6;
                jv jvVar = new jv(cvVar2, kvVar2, m1A8Hm72, utE8I3HR02);
                or1 or1Var2 = jvVar.qLct9R1Ik;
                ktuo5n5xh2.yzolvGg = (p10) or1Var2.ul9uLJUM();
                ((jf0) re0Var.ezDzCv6).RWmEqU2p(new ng0((f10) jvVar.v1apS.ul9uLJUM(), (b40) jvVar.u7AVZt5.ul9uLJUM(), (p10) or1Var2.ul9uLJUM(), (v10) jvVar.O6GpiiET.ul9uLJUM(), (x10) jvVar.nccOKIk2y.ul9uLJUM(), (a30) kvVar2.w1oFEcp8.ul9uLJUM(), (g20) jvVar.wG8XtF.ul9uLJUM(), (j40) jvVar.YjE2wtb2.ul9uLJUM(), (y20) jvVar.wDcZsq.ul9uLJUM(), (n10) jvVar.rDKpR1.ul9uLJUM()));
                return jvVar.BeCsUfuE();
            default:
                UI_ktUO5n5xH ktuo5n5xh3 = new UI_ktUO5n5xH(zm0Var, (vk) re0Var.whjgU, PIWWIs.REWARDED);
                Net_M1A8Hm7 m1A8Hm73 = new Net_M1A8Hm7(in0Var, zm0Var, re0Var.f6rOkeW);
                i80 i80Var = new i80(ktuo5n5xh3, zsVar, 0);
                rv rvVar = (rv) obj;
                Ads_cv cvVar3 = rvVar.ezDzCv6;
                rv rvVar2 = rvVar.ul9uLJUM;
                qv qvVar = new qv(cvVar3, rvVar2, m1A8Hm73, i80Var);
                or1 or1Var3 = qvVar.qLct9R1Ik;
                ktuo5n5xh3.yzolvGg = (p10) or1Var3.ul9uLJUM();
                ((jf0) re0Var.ezDzCv6).RWmEqU2p(new mg0((f10) qvVar.v1apS.ul9uLJUM(), (b40) qvVar.kYyJL6z.ul9uLJUM(), (p10) or1Var3.ul9uLJUM(), (v10) qvVar.O6GpiiET.ul9uLJUM(), (x10) qvVar.u7AVZt5.ul9uLJUM(), (n10) qvVar.JDp16.ul9uLJUM(), (a30) rvVar2.A05T2PMh.ul9uLJUM(), (j40) qvVar.wG8XtF.ul9uLJUM(), (g20) qvVar.efpUr.ul9uLJUM(), (f40) qvVar.lfEweIeJ.ul9uLJUM(), (y20) qvVar.YjE2wtb2.ul9uLJUM()));
                return qvVar.BeCsUfuE();
        }
    }
}
