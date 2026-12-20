package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class aLwG33Q implements HZG6iE9 {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ MnRVUi ETXmI;
    public final /* synthetic */ bcOBOeMNL K9OlLG;
    public final /* synthetic */ Object LjzdkTaiR;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ Object O6GpiiET;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ Object efpUr;
    public final /* synthetic */ Object kYyJL6z;
    public final /* synthetic */ Object nccOKIk2y;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object rGxYDgGQl;
    public final /* synthetic */ Object rj2oTU;
    public final /* synthetic */ Object u7AVZt5;
    public final /* synthetic */ Object v1apS;
    public final /* synthetic */ int wZgCypW;
    public final /* synthetic */ XNqlM46 yzolvGg;

    public /* synthetic */ aLwG33Q(float f, long j, MnRVUi mnRVUi, XNqlM46 xNqlM46, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, int i, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, bcOBOeMNL bcoboemnl9, bcOBOeMNL bcoboemnl10, bcOBOeMNL bcoboemnl11, bcOBOeMNL bcoboemnl12, bcOBOeMNL bcoboemnl13) {
        this.AAWjF6fH = f;
        this.QVd7WzeM = j;
        this.ETXmI = mnRVUi;
        this.yzolvGg = xNqlM46;
        this.LyrUgTu = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
        this.VqSO4Lt = bcoboemnl3;
        this.qLct9R1Ik = bcoboemnl4;
        this.wZgCypW = i;
        this.rj2oTU = bcoboemnl5;
        this.rGxYDgGQl = bcoboemnl6;
        this.O6GpiiET = bcoboemnl7;
        this.v1apS = bcoboemnl8;
        this.LjzdkTaiR = bcoboemnl9;
        this.kYyJL6z = bcoboemnl10;
        this.u7AVZt5 = bcoboemnl11;
        this.nccOKIk2y = bcoboemnl12;
        this.efpUr = bcoboemnl13;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        float f;
        Object obj3;
        DataModel_aPtHE apthe;
        float f2;
        Object obj4;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.VqSO4Lt;
        bcOBOeMNL bcoboemnl2 = this.K9OlLG;
        int i2 = this.wZgCypW;
        bcOBOeMNL bcoboemnl3 = this.LyrUgTu;
        Object obj5 = this.efpUr;
        Object obj6 = this.nccOKIk2y;
        XNqlM46 xNqlM46 = this.yzolvGg;
        Object obj7 = this.u7AVZt5;
        Object obj8 = this.kYyJL6z;
        Object obj9 = this.LjzdkTaiR;
        MnRVUi mnRVUi = this.ETXmI;
        Object obj10 = this.v1apS;
        Object obj11 = this.O6GpiiET;
        Object obj12 = this.rGxYDgGQl;
        Object obj13 = this.rj2oTU;
        Object obj14 = this.qLct9R1Ik;
        float f3 = this.AAWjF6fH;
        switch (i) {
            case 0:
                String str = mnRVUi.f6rOkeW;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj14;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj13;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj12;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj11;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) obj10;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) obj9;
                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) obj8;
                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) obj7;
                bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) obj5;
                NwW454 nwW454 = (NwW454) obj;
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj2;
                nwW454.getClass();
                nwW454.f6rOkeW();
                float intBitsToFloat = f3 > TimelineKeyframeEngine.ezDzCv6 ? (Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)) / f3) * 1000.0f : 0.0f;
                float f4 = TimelineKeyframeEngine.f6rOkeW;
                Iterator it = ((List) bcoboemnl3.getValue()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj3 = it.next();
                        f = intBitsToFloat;
                        if (!EffectDef_kpF3wsvz.efpUr(((MnRVUi) obj3).f6rOkeW, str)) {
                            intBitsToFloat = f;
                        }
                    } else {
                        f = intBitsToFloat;
                        obj3 = null;
                    }
                }
                MnRVUi mnRVUi2 = (MnRVUi) obj3;
                if (mnRVUi2 != null) {
                    if (((Long) bcoboemnl2.getValue()) == null) {
                        bcoboemnl8.setValue(Float.valueOf(Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)) + ((Number) bcoboemnl8.getValue()).floatValue()));
                        bcoboemnl9.setValue(Float.valueOf(Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW & 4294967295L)) + ((Number) bcoboemnl9.getValue()).floatValue()));
                        if (((Number) bcoboemnl10.getValue()).intValue() == 0) {
                            float f6rOkeW = ((PoseTrack_QktTpJUK) xNqlM46).f6rOkeW() * 10.0f;
                            if (Math.abs(((Number) bcoboemnl8.getValue()).floatValue()) > f6rOkeW || Math.abs(((Number) bcoboemnl9.getValue()).floatValue()) > f6rOkeW) {
                                bcoboemnl10.setValue(Integer.valueOf(Math.abs(((Number) bcoboemnl8.getValue()).floatValue()) >= Math.abs(((Number) bcoboemnl9.getValue()).floatValue()) ? 1 : 2));
                            }
                        }
                        if (((Number) bcoboemnl10.getValue()).intValue() == 1) {
                            float floatValue = ((Number) bcoboemnl11.getValue()).floatValue() + f;
                            bcoboemnl11.setValue(Float.valueOf(floatValue < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : floatValue));
                            long nccOKIk2y = TimelineKeyframeEngine.nccOKIk2y(((Number) bcoboemnl11.getValue()).floatValue(), i2);
                            if (nccOKIk2y != ((Number) bcoboemnl12.getValue()).longValue()) {
                                ((HZG6iE9) bcoboemnl13.getValue()).invoke(str, Long.valueOf(nccOKIk2y - ((Number) bcoboemnl12.getValue()).longValue()));
                                bcoboemnl12.setValue(Long.valueOf(nccOKIk2y));
                                break;
                            }
                        }
                    } else {
                        wGMl1V JDp16 = TimelineKeyframeEngine.JDp16((String) bcoboemnl.getValue(), mnRVUi2.ul9uLJUM, mnRVUi2.l844Z, this.QVd7WzeM, true, mnRVUi2.yzolvGg != rMiNPd.MODEL3D);
                        bcoboemnl4.setValue(Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(((Number) bcoboemnl4.getValue()).floatValue() + f, JDp16.ADIKda, JDp16.AAWjF6fH)));
                        long jFnKp = EffectDef_p54LN8d.jFnKp(TimelineKeyframeEngine.nccOKIk2y(((Number) bcoboemnl4.getValue()).floatValue(), i2), JDp16);
                        if (jFnKp != ((Number) bcoboemnl5.getValue()).longValue()) {
                            bcoboemnl5.setValue(Long.valueOf(jFnKp));
                            bcoboemnl7.setValue(Long.valueOf(((Number) ((kmkB5Mu2w) bcoboemnl6.getValue()).HFMOOd6dn(mnRVUi.f6rOkeW, (String) bcoboemnl.getValue(), Long.valueOf(((Number) bcoboemnl7.getValue()).longValue()), Long.valueOf(jFnKp), JDp16)).longValue()));
                            break;
                        }
                    }
                }
                break;
            default:
                DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) obj14;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj13;
                DataModel_aPtHE apthe2 = (DataModel_aPtHE) obj12;
                DataModel_fWKegs fwkegs = (DataModel_fWKegs) obj11;
                DataModel_fWKegs fwkegs2 = (DataModel_fWKegs) obj10;
                String str2 = mnRVUi.f6rOkeW;
                DataModel_aPtHE apthe3 = (DataModel_aPtHE) obj9;
                DataModel_aPtHE apthe4 = (DataModel_aPtHE) obj8;
                DataModel_xFIPftT xfipftt = (DataModel_xFIPftT) obj7;
                DataModel_aPtHE apthe5 = (DataModel_aPtHE) obj6;
                DataModel_fWKegs fwkegs3 = (DataModel_fWKegs) obj5;
                NwW454 nwW4542 = (NwW454) obj;
                GXIrryl0 gXIrryl02 = (GXIrryl0) obj2;
                nwW4542.getClass();
                nwW4542.f6rOkeW();
                if (f3 > TimelineKeyframeEngine.ezDzCv6) {
                    apthe = apthe5;
                    f2 = (Float.intBitsToFloat((int) (gXIrryl02.f6rOkeW >> 32)) / f3) * 1000.0f;
                } else {
                    apthe = apthe5;
                    f2 = 0.0f;
                }
                if (!tXEfk3.ADIKda) {
                    apthe3.ADIKda = Float.intBitsToFloat((int) (gXIrryl02.f6rOkeW >> 32)) + apthe3.ADIKda;
                    apthe4.ADIKda = Float.intBitsToFloat((int) (gXIrryl02.f6rOkeW & 4294967295L)) + apthe4.ADIKda;
                    if (xfipftt.ADIKda == 0) {
                        PoseTrack_QktTpJUK qktTpJUK = (PoseTrack_QktTpJUK) xNqlM46;
                        if (Math.abs(apthe3.ADIKda) > qktTpJUK.f6rOkeW() * 10.0f || Math.abs(apthe4.ADIKda) > qktTpJUK.f6rOkeW() * 10.0f) {
                            xfipftt.ADIKda = Math.abs(apthe3.ADIKda) >= Math.abs(apthe4.ADIKda) ? 1 : 2;
                        }
                    }
                    if (xfipftt.ADIKda == 1) {
                        DataModel_aPtHE apthe6 = apthe;
                        float f5 = apthe6.ADIKda + f2;
                        float f6 = f5 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f5;
                        apthe6.ADIKda = f6;
                        long nccOKIk2y2 = TimelineKeyframeEngine.nccOKIk2y(f6, i2);
                        if (nccOKIk2y2 != fwkegs3.ADIKda) {
                            ((HZG6iE9) bcoboemnl.getValue()).invoke(str2, Long.valueOf(nccOKIk2y2 - fwkegs3.ADIKda));
                            fwkegs3.ADIKda = nccOKIk2y2;
                            break;
                        }
                    }
                } else {
                    float UI_f7 = TimelineKeyframeEngine.f6rOkeW;
                    Iterator it2 = ((List) bcoboemnl3.getValue()).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj4 = it2.next();
                            if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) obj4).f6rOkeW, str2)) {
                            }
                        } else {
                            obj4 = null;
                        }
                    }
                    MnRVUi mnRVUi3 = (MnRVUi) obj4;
                    if (mnRVUi3 != null) {
                        wGMl1V JDp162 = TimelineKeyframeEngine.JDp16((String) eyVXRY.ADIKda, mnRVUi3.ul9uLJUM, mnRVUi3.l844Z, this.QVd7WzeM, true, mnRVUi3.yzolvGg != rMiNPd.MODEL3D);
                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(apthe2.ADIKda + f2, JDp162.ADIKda, JDp162.AAWjF6fH);
                        apthe2.ADIKda = j8bBm6Bc;
                        long jFnKp2 = EffectDef_p54LN8d.jFnKp(TimelineKeyframeEngine.nccOKIk2y(j8bBm6Bc, i2), JDp162);
                        if (jFnKp2 != fwkegs.ADIKda) {
                            fwkegs.ADIKda = jFnKp2;
                            fwkegs2.ADIKda = ((Number) ((kmkB5Mu2w) bcoboemnl2.getValue()).HFMOOd6dn(mnRVUi.f6rOkeW, eyVXRY.ADIKda, Long.valueOf(fwkegs2.ADIKda), Long.valueOf(jFnKp2), JDp162)).longValue();
                            break;
                        }
                    }
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ aLwG33Q(float f, DataModel_TXEfk3 tXEfk3, DataModel_EyVXRY eyVXRY, long j, DataModel_aPtHE apthe, DataModel_fWKegs fwkegs, DataModel_fWKegs fwkegs2, MnRVUi mnRVUi, DataModel_aPtHE apthe2, DataModel_aPtHE apthe3, DataModel_xFIPftT xfipftt, XNqlM46 xNqlM46, DataModel_aPtHE apthe4, DataModel_fWKegs fwkegs3, bcOBOeMNL bcoboemnl, int i, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        this.AAWjF6fH = f;
        this.qLct9R1Ik = tXEfk3;
        this.rj2oTU = eyVXRY;
        this.QVd7WzeM = j;
        this.rGxYDgGQl = apthe;
        this.O6GpiiET = fwkegs;
        this.v1apS = fwkegs2;
        this.ETXmI = mnRVUi;
        this.LjzdkTaiR = apthe2;
        this.kYyJL6z = apthe3;
        this.u7AVZt5 = xfipftt;
        this.yzolvGg = xNqlM46;
        this.nccOKIk2y = apthe4;
        this.efpUr = fwkegs3;
        this.LyrUgTu = bcoboemnl;
        this.wZgCypW = i;
        this.K9OlLG = bcoboemnl2;
        this.VqSO4Lt = bcoboemnl3;
    }
}
