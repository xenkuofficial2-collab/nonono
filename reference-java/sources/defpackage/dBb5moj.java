package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class dBb5moj {
    public PwOUBh UgSSdblux;
    public OKFRHO ezDzCv6;
    public final boolean f6rOkeW;
    public PwOUBh l844Z;
    public final WorkMgr_xPpWBp ul9uLJUM;
    public final dLG4I whjgU;

    public dBb5moj(boolean Ads_z, OeH2scV0n oeH2scV0n, OeH2scV0n oeH2scV0n2, tCoDq tcodq, dLG4I dlg4i) {
        this.f6rOkeW = Ads_z;
        this.whjgU = dlg4i;
        if (Ads_z && tcodq == tCoDq.QVd7WzeM) {
            Analytics_hLre3N.wZgCypW("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded Net_is set to true.");
            throw null;
        }
        this.ezDzCv6 = PoseTrack_lIlTb2F.f6rOkeW;
        this.ul9uLJUM = new WorkMgr_xPpWBp(tcodq, new Graphics_e2XuJ(13, oeH2scV0n), oeH2scV0n2, new GLRender_N2FX9(29, this), dlg4i);
        this.l844Z = EffectDef_vg0.WfEYtijf();
        this.UgSSdblux = EffectDef_vg0.WfEYtijf();
    }

    public static Object f6rOkeW(dBb5moj dbb5moj, tCoDq tcodq, PwOUBh pwOUBh, ml5g8EE ml5g8ee) {
        Object whjgU = dbb5moj.ul9uLJUM.whjgU(tcodq, ThEksu.ADIKda, new Bljd0Etj(dbb5moj, ((DataModel_j7erPF) dbb5moj.ul9uLJUM.QVd7WzeM).HFMOOd6dn(), pwOUBh, null), ml5g8ee);
        return whjgU == cHVQD.ADIKda ? whjgU : RHta768t.f6rOkeW;
    }

    public final Object UgSSdblux(ml5g8EE ml5g8ee) {
        Object f6rOkeW;
        Map map = this.ul9uLJUM.UgSSdblux().f6rOkeW;
        tCoDq tcodq = tCoDq.QVd7WzeM;
        if (!map.containsKey(tcodq)) {
            tcodq = tCoDq.AAWjF6fH;
        }
        return (((Boolean) this.whjgU.invoke(tcodq)).booleanValue() && (f6rOkeW = f6rOkeW(this, tcodq, this.l844Z, ml5g8ee)) == cHVQD.ADIKda) ? f6rOkeW : RHta768t.f6rOkeW;
    }

    public final Object ezDzCv6(ml5g8EE ml5g8ee) {
        Object f6rOkeW;
        dLG4I dlg4i = this.whjgU;
        tCoDq tcodq = tCoDq.ADIKda;
        return (((Boolean) dlg4i.invoke(tcodq)).booleanValue() && (f6rOkeW = f6rOkeW(this, tcodq, this.UgSSdblux, ml5g8ee)) == cHVQD.ADIKda) ? f6rOkeW : RHta768t.f6rOkeW;
    }

    public final Object l844Z(ml5g8EE ml5g8ee) {
        Object f6rOkeW;
        if (this.f6rOkeW) {
            Analytics_xd5R7wH.UgSSdblux("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
            return null;
        }
        dLG4I dlg4i = this.whjgU;
        tCoDq tcodq = tCoDq.QVd7WzeM;
        return (((Boolean) dlg4i.invoke(tcodq)).booleanValue() && (f6rOkeW = f6rOkeW(this, tcodq, this.UgSSdblux, ml5g8ee)) == cHVQD.ADIKda) ? f6rOkeW : RHta768t.f6rOkeW;
    }

    public final boolean ul9uLJUM() {
        return ((DataModel_V5wTnZ) this.ul9uLJUM.HFMOOd6dn).getValue() != tCoDq.ADIKda;
    }

    public final Object whjgU(ml5g8EE ml5g8ee) {
        Object f6rOkeW;
        dLG4I dlg4i = this.whjgU;
        tCoDq tcodq = tCoDq.AAWjF6fH;
        return (((Boolean) dlg4i.invoke(tcodq)).booleanValue() && (f6rOkeW = f6rOkeW(this, tcodq, this.l844Z, ml5g8ee)) == cHVQD.ADIKda) ? f6rOkeW : RHta768t.f6rOkeW;
    }
}
