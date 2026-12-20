package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class wu9T8MQ implements DzgBfVgY {
    public final boolean AAWjF6fH;
    public final int ADIKda;
    public final d24Zke ETXmI;
    public final ArrayList HFMOOd6dn;
    public final /* synthetic */ HyAptSK K9OlLG;
    public final /* synthetic */ LeA3oG LjzdkTaiR;
    public final List LyrUgTu;
    public final /* synthetic */ dLG4I O6GpiiET;
    public final dLG4I QVd7WzeM;
    public final xvIt4wS4 UgSSdblux;
    public final /* synthetic */ uPO8W VqSO4Lt;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final /* synthetic */ long kYyJL6z;
    public final yLL1s l844Z;
    public final /* synthetic */ HZG6iE9 nccOKIk2y;
    public final boolean pCMOplmOO;
    public final /* synthetic */ BiWD0 qLct9R1Ik;
    public final /* synthetic */ N1fObMQ rGxYDgGQl;
    public final /* synthetic */ String rj2oTU;
    public final /* synthetic */ HZG6iE9 u7AVZt5;
    public final String ul9uLJUM;
    public final /* synthetic */ r6tv99dhV v1apS;
    public final boolean wZgCypW;
    public final String whjgU;
    public final boolean yzolvGg;

    public wu9T8MQ(HyAptSK hyAptSK, final uPO8W upo8w, dLG4I dlg4i, UI_un0 un0Var, BiWD0 biWD0, String str, N1fObMQ n1fObMQ, dLG4I dlg4i2, r6tv99dhV r6tv99dhv, LeA3oG leA3oG, long j, HZG6iE9 hZG6iE9, HZG6iE9 hZG6iE92) {
        xvIt4wS4 xvit4ws4;
        Object obj;
        Object obj2;
        this.K9OlLG = hyAptSK;
        this.VqSO4Lt = upo8w;
        this.qLct9R1Ik = biWD0;
        this.rj2oTU = str;
        this.rGxYDgGQl = n1fObMQ;
        this.O6GpiiET = dlg4i2;
        this.v1apS = r6tv99dhv;
        this.LjzdkTaiR = leA3oG;
        this.kYyJL6z = j;
        this.u7AVZt5 = hZG6iE9;
        this.nccOKIk2y = hZG6iE92;
        String str2 = hyAptSK.f6rOkeW;
        String str3 = upo8w.f6rOkeW;
        boolean Ads_z = upo8w.QVd7WzeM;
        StringBuilder VqSO4Lt = v9PYFr2V.VqSO4Lt(str2, str3, "fx:", str2, ":");
        VqSO4Lt.append(str3);
        String sb = VqSO4Lt.toString();
        this.f6rOkeW = sb;
        String ul9uLJUM = hyAptSK.ul9uLJUM();
        String str4 = upo8w.whjgU;
        String str5 = (String) dlg4i.invoke(str4);
        this.whjgU = v9PYFr2V.ETXmI(ul9uLJUM, " · ", str5);
        this.ezDzCv6 = sb;
        this.ul9uLJUM = str5;
        float f = upo8w.ul9uLJUM;
        float f2 = upo8w.UgSSdblux;
        final int i = 1;
        this.l844Z = new yLL1s(Math.round(f * f2), Math.round(upo8w.l844Z * f2), 1);
        wecL2D87 wecl2d87 = upo8w.HFMOOd6dn;
        int i2 = AWr5ZmX.f6rOkeW[wecl2d87.ordinal()];
        List list = null;
        if (i2 == 1) {
            xvit4ws4 = xvIt4wS4.AAWjF6fH;
        } else if (i2 == 2) {
            xvit4ws4 = xvIt4wS4.QVd7WzeM;
        } else {
            if (i2 != 3) {
                Analytics_hLre3N.ADIKda();
                throw null;
            }
            xvit4ws4 = xvIt4wS4.ADIKda;
        }
        this.UgSSdblux = xvit4ws4;
        List list2 = upo8w.ADIKda;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(dlg4i.invoke(it.next()));
        }
        this.HFMOOd6dn = arrayList;
        wecL2D87 wecl2d872 = wecL2D87.CHOICE;
        final int i3 = 0;
        this.pCMOplmOO = (wecl2d87 == wecl2d872 || Ads_z) ? false : true;
        this.ADIKda = upo8w.AAWjF6fH;
        boolean z2 = upo8w.yzolvGg;
        this.AAWjF6fH = z2;
        this.QVd7WzeM = wecl2d87 == wecl2d872 ? new Graphics_EvuP78JL3(28, this) : z2 ? new dLG4I() { // from class: Ho3kY
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj3) {
                int i4 = i3;
                uPO8W upo8w2 = upo8w;
                int intValue = ((Integer) obj3).intValue();
                switch (i4) {
                    case 0:
                        return EffectDef_P7QN3tBz.O6GpiiET(intValue, upo8w2.AAWjF6fH);
                    default:
                        return EffectDef_P7QN3tBz.rGxYDgGQl(intValue, upo8w2.AAWjF6fH);
                }
            }
        } : new dLG4I() { // from class: Ho3kY
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj3) {
                int i4 = i;
                uPO8W upo8w2 = upo8w;
                int intValue = ((Integer) obj3).intValue();
                switch (i4) {
                    case 0:
                        return EffectDef_P7QN3tBz.O6GpiiET(intValue, upo8w2.AAWjF6fH);
                    default:
                        return EffectDef_P7QN3tBz.rGxYDgGQl(intValue, upo8w2.AAWjF6fH);
                }
            }
        };
        this.ETXmI = (wecl2d87 == wecl2d872 || Ads_z) ? d24Zke.HOLD : d24Zke.LINEAR;
        this.yzolvGg = true;
        if (un0Var != null) {
            List list3 = EffectDef_X5eGk7w.f6rOkeW;
            ObpsH whjgU = EffectDef_X5eGk7w.whjgU(hyAptSK.whjgU);
            if (whjgU != null) {
                String str6 = upo8w.f6rOkeW;
                str6.getClass();
                Iterator it2 = whjgU.ETXmI.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    ka4UsLT1M ka4uslt1m = (ka4UsLT1M) obj;
                    if (oq9Xze3p.w1oFEcp8(ka4uslt1m.whjgU, ka4uslt1m.ezDzCv6, ka4uslt1m.ul9uLJUM).contains(str6)) {
                        break;
                    }
                }
                ka4UsLT1M ka4uslt1m2 = (ka4UsLT1M) obj;
                if (ka4uslt1m2 != null) {
                    str6 = ka4uslt1m2.f6rOkeW;
                } else {
                    Iterator it3 = whjgU.LyrUgTu.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = it3.next();
                            if (((X9vc8t) obj2).f6rOkeW().contains(str6)) {
                                break;
                            }
                        }
                    }
                    X9vc8t x9vc8t = (X9vc8t) obj2;
                    if (x9vc8t != null) {
                        str6 = x9vc8t.f6rOkeW;
                    } else {
                        uPO8W l844Z = whjgU.l844Z(str6);
                        String str7 = l844Z != null ? l844Z.whjgU : null;
                        if (str7 != null) {
                            str6 = str7;
                        }
                    }
                }
                if (str6 != null) {
                    str4 = str6;
                }
            }
            list = Timeline_xc1.LjzdkTaiR(new NEY1uf((String) un0Var.AAWjF6fH, true, new GLRender_p0i3W26S(6, un0Var, hyAptSK, str4)));
        }
        this.LyrUgTu = list == null ? iSrlW8ZYG.ADIKda : list;
        this.wZgCypW = true;
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        return ((Boolean) this.O6GpiiET.invoke(this.f6rOkeW)).booleanValue();
    }

    @Override // defpackage.DzgBfVgY
    public final int ETXmI(long j) {
        String str = this.K9OlLG.f6rOkeW;
        r6tv99dhV r6tv99dhv = this.v1apS;
        String str2 = this.rj2oTU;
        uPO8W upo8w = this.VqSO4Lt;
        int round = Math.round(Timeline_t78RT.rGxYDgGQl(r6tv99dhv, str2, str, upo8w, j, null) * upo8w.UgSSdblux);
        yLL1s yll1s = this.l844Z;
        return EffectDef_p54LN8d.Nz1TwXGk(round, yll1s.ADIKda, yll1s.AAWjF6fH);
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        HyAptSK hyAptSK;
        List QVd7WzeM;
        BiWD0 biWD0 = this.qLct9R1Ik;
        String str = this.rj2oTU;
        String str2 = this.f6rOkeW;
        List ADIKda = biWD0.ADIKda(str, str2);
        HyAptSK hyAptSK2 = this.K9OlLG;
        float rGxYDgGQl = Timeline_t78RT.rGxYDgGQl(this.v1apS, str, hyAptSK2.f6rOkeW, this.VqSO4Lt, j, null);
        AXn6vn2N jFnKp = DepthMeshTextureRenderer.jFnKp(j, j2, ADIKda);
        if (jFnKp != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : ADIKda) {
                if (!EffectDef_kpF3wsvz.efpUr(((AXn6vn2N) obj).ADIKda, jFnKp.ADIKda)) {
                    arrayList.add(obj);
                }
            }
            QVd7WzeM = arrayList;
            hyAptSK = hyAptSK2;
        } else {
            hyAptSK = hyAptSK2;
            QVd7WzeM = DepthMeshTextureRenderer.QVd7WzeM(ADIKda, j, rGxYDgGQl, this.ETXmI, j2);
        }
        biWD0.UgSSdblux(str, str2, QVd7WzeM);
        if (QVd7WzeM.isEmpty()) {
            this.LjzdkTaiR.ADIKda(rGxYDgGQl, str, hyAptSK.f6rOkeW, this.VqSO4Lt.f6rOkeW);
        }
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return this.pCMOplmOO;
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        this.u7AVZt5.invoke(this.f6rOkeW, this.whjgU);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return this.yzolvGg;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        return DepthMeshTextureRenderer.jFnKp(j, j2, this.qLct9R1Ik.ADIKda(this.rj2oTU, this.f6rOkeW)) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return this.wZgCypW;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        uPO8W upo8w = this.VqSO4Lt;
        float whjgU = upo8w.whjgU(i);
        BiWD0 biWD0 = this.qLct9R1Ik;
        String str = this.rj2oTU;
        String str2 = this.f6rOkeW;
        List ADIKda = biWD0.ADIKda(str, str2);
        if (!ADIKda.isEmpty()) {
            biWD0.UgSSdblux(str, str2, DepthMeshTextureRenderer.QVd7WzeM(ADIKda, j, whjgU, this.ETXmI, this.kYyJL6z));
            return;
        }
        this.LjzdkTaiR.ADIKda(whjgU, str, this.K9OlLG.f6rOkeW, upo8w.f6rOkeW);
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return this.ezDzCv6;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.ul9uLJUM;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        return this.HFMOOd6dn;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        return this.rGxYDgGQl.whjgU(this.rj2oTU, this.f6rOkeW) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        return !this.qLct9R1Ik.ADIKda(this.rj2oTU, this.f6rOkeW).isEmpty();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.l844Z;
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
        PoseTrack_aFXv5A YjE2wtb2;
        BiWD0 biWD0 = this.qLct9R1Ik;
        String str = this.rj2oTU;
        HyAptSK hyAptSK = this.K9OlLG;
        LeA3oG leA3oG = this.LjzdkTaiR;
        uPO8W upo8w = this.VqSO4Lt;
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
        if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
            Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
            return;
        }
        try {
            pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
            try {
                biWD0.UgSSdblux(str, this.f6rOkeW, iSrlW8ZYG.ADIKda);
                List list = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(hyAptSK.whjgU);
                if (whjgU == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                leA3oG.ADIKda(whjgU.UgSSdblux(upo8w), str, hyAptSK.f6rOkeW, upo8w.f6rOkeW);
                YjE2wtb2.LjzdkTaiR().wZgCypW();
            } finally {
                pXEiAqk.VqSO4Lt(AAWjF6fH);
            }
        } finally {
        }
    }

    @Override // defpackage.DzgBfVgY
    public final void ul9uLJUM() {
        this.nccOKIk2y.invoke(this.f6rOkeW, this.whjgU);
    }

    @Override // defpackage.DzgBfVgY
    public final List wZgCypW() {
        return this.LyrUgTu;
    }

    @Override // defpackage.DzgBfVgY
    public final int whjgU() {
        return this.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final xvIt4wS4 yzolvGg() {
        return this.UgSSdblux;
    }
}
