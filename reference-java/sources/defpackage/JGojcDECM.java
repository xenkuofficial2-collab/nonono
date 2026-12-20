package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class JGojcDECM implements de0C1i {
    public final nyClwh3E AAWjF6fH;
    public final List ADIKda;
    public final DataModel_V5wTnZ ETXmI;
    public final dLG4I QVd7WzeM;
    public boolean yzolvGg = true;

    public JGojcDECM(List list, Object obj, nyClwh3E nyclwh3e, UI_un0 un0Var, dLG4I dlg4i, MediaCodec_ir6TacJiO ir6tacjio) {
        this.ADIKda = list;
        this.AAWjF6fH = nyclwh3e;
        this.QVd7WzeM = dlg4i;
        this.ETXmI = EffectDef_lpDEzQ097.Nz1TwXGk(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0095 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0032, B:16:0x0095, B:24:0x0047, B:26:0x004c, B:28:0x0072, B:34:0x008b), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0095 -> B:14:0x009e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ezDzCv6(ZoQjxgQI zoQjxgQI) {
        PwAyuJg pwAyuJg;
        int i;
        dLG4I dlg4i;
        DataModel_V5wTnZ v5wTnZ;
        int size;
        List list;
        int i2;
        dJL20v djl20v;
        try {
            if (zoQjxgQI instanceof PwAyuJg) {
                pwAyuJg = (PwAyuJg) zoQjxgQI;
                int i3 = pwAyuJg.wZgCypW;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    pwAyuJg.wZgCypW = i3 - Integer.MIN_VALUE;
                    Object obj = pwAyuJg.yzolvGg;
                    i = pwAyuJg.wZgCypW;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    dlg4i = this.QVd7WzeM;
                    v5wTnZ = this.ETXmI;
                    if (i == 0) {
                        if (i == 1) {
                            size = pwAyuJg.ETXmI;
                            int i4 = pwAyuJg.QVd7WzeM;
                            VbBTmg vbBTmg = pwAyuJg.AAWjF6fH;
                            List list2 = pwAyuJg.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            if (obj != null) {
                                nyClwh3E nyclwh3e = this.AAWjF6fH;
                                v5wTnZ.setValue(EffectDef_vg0.OR3ZV9Ue(nyclwh3e.ul9uLJUM, obj, vbBTmg, nyclwh3e.whjgU, nyclwh3e.ezDzCv6));
                                boolean nRQYckxJL = EffectDef_gFtJR2g0.nRQYckxJL(pwAyuJg.getContext());
                                this.yzolvGg = false;
                                djl20v = new dJL20v(v5wTnZ.getValue(), nRQYckxJL);
                                dlg4i.invoke(djl20v);
                                return rHta768t;
                            }
                            pwAyuJg.ADIKda = list2;
                            pwAyuJg.AAWjF6fH = null;
                            pwAyuJg.QVd7WzeM = i4;
                            pwAyuJg.ETXmI = size;
                            pwAyuJg.wZgCypW = 2;
                            Object rj2oTU = EffectDef_s4NUsDJA4.rj2oTU(pwAyuJg);
                            cHVQD chvqd = cHVQD.ADIKda;
                            if (rj2oTU == chvqd) {
                                return chvqd;
                            }
                            i2 = i4;
                            list = list2;
                        } else {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            size = pwAyuJg.ETXmI;
                            i2 = pwAyuJg.QVd7WzeM;
                            list = pwAyuJg.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                        }
                        i2++;
                        if (i2 < size) {
                            ((VbBTmg) list.get(i2)).getClass();
                            i2++;
                            if (i2 < size) {
                                boolean nRQYckxJL2 = EffectDef_gFtJR2g0.nRQYckxJL(pwAyuJg.getContext());
                                this.yzolvGg = false;
                                djl20v = new dJL20v(v5wTnZ.getValue(), nRQYckxJL2);
                                dlg4i.invoke(djl20v);
                                return rHta768t;
                            }
                        }
                    } else {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        List list3 = this.ADIKda;
                        size = list3.size();
                        list = list3;
                        i2 = 0;
                        if (i2 < size) {
                        }
                    }
                }
            }
            if (i == 0) {
            }
        } catch (Throwable th) {
            boolean nRQYckxJL3 = EffectDef_gFtJR2g0.nRQYckxJL(pwAyuJg.getContext());
            this.yzolvGg = false;
            dlg4i.invoke(new dJL20v(v5wTnZ.getValue(), nRQYckxJL3));
            throw th;
        }
        pwAyuJg = new PwAyuJg(this, zoQjxgQI);
        Object obj2 = pwAyuJg.yzolvGg;
        i = pwAyuJg.wZgCypW;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        dlg4i = this.QVd7WzeM;
        v5wTnZ = this.ETXmI;
    }

    @Override // defpackage.de0C1i
    public final Object getValue() {
        return this.ETXmI.getValue();
    }
}
