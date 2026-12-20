package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_fuwnNdoA implements PointerInputEventHandler {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ bcOBOeMNL ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ bcOBOeMNL HFMOOd6dn;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL UgSSdblux;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 0;
    public final /* synthetic */ bcOBOeMNL l844Z;
    public final /* synthetic */ bcOBOeMNL pCMOplmOO;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ RIs4oPKOG whjgU;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    public PoseTrack_fuwnNdoA(RIs4oPKOG rIs4oPKOG, List[] listArr, i54hsDt i54hsdt, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, DataModel_j7erPF j7erpf, DataModel_j7erPF j7erpf2, DataModel_j7erPF j7erpf3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7) {
        this.whjgU = rIs4oPKOG;
        this.AAWjF6fH = listArr;
        this.QVd7WzeM = i54hsdt;
        this.ezDzCv6 = bcoboemnl;
        this.ul9uLJUM = bcoboemnl2;
        this.l844Z = bcoboemnl3;
        this.ETXmI = j7erpf;
        this.yzolvGg = j7erpf2;
        this.LyrUgTu = j7erpf3;
        this.UgSSdblux = bcoboemnl4;
        this.HFMOOd6dn = bcoboemnl5;
        this.pCMOplmOO = bcoboemnl6;
        this.ADIKda = bcoboemnl7;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj = this.ETXmI;
        Object obj2 = this.QVd7WzeM;
        Object obj3 = this.AAWjF6fH;
        switch (i) {
            case 0:
                final List[] listArr = (List[]) obj3;
                final i54hsDt i54hsdt = (i54hsDt) obj2;
                final DataModel_j7erPF j7erpf = (DataModel_j7erPF) obj;
                final DataModel_j7erPF j7erpf2 = (DataModel_j7erPF) this.yzolvGg;
                final DataModel_j7erPF j7erpf3 = (DataModel_j7erPF) this.LyrUgTu;
                final RIs4oPKOG rIs4oPKOG = this.whjgU;
                final bcOBOeMNL bcoboemnl = this.ezDzCv6;
                final bcOBOeMNL bcoboemnl2 = this.ul9uLJUM;
                final bcOBOeMNL bcoboemnl3 = this.l844Z;
                final bcOBOeMNL bcoboemnl4 = this.UgSSdblux;
                final bcOBOeMNL bcoboemnl5 = this.HFMOOd6dn;
                dLG4I dlg4i = new dLG4I() { // from class: AXsejzJ
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj4) {
                        Object obj5;
                        GXIrryl0 gXIrryl0 = (GXIrryl0) obj4;
                        float A05T2PMh = RIs4oPKOG.this.A05T2PMh(Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW & 4294967295L)));
                        float f = TimelineKeyframeEngine.f6rOkeW;
                        Iterator it = ((List) bcoboemnl.getValue()).iterator();
                        float f2 = 0.0f;
                        while (true) {
                            if (!it.hasNext()) {
                                obj5 = null;
                                break;
                            }
                            obj5 = it.next();
                            float qLct9R1Ik = TimelineKeyframeEngine.qLct9R1Ik(bcoboemnl2, ((MnRVUi) obj5).f6rOkeW);
                            boolean Ads_z = Float.compare(A05T2PMh, f2) >= 0 && Float.compare(A05T2PMh, f2 + qLct9R1Ik) < 0;
                            f2 += qLct9R1Ik;
                            if (Ads_z) {
                                break;
                            }
                        }
                        MnRVUi mnRVUi = (MnRVUi) obj5;
                        TimelineKeyframeEngine.VqSO4Lt(TimelineKeyframeEngine.ezDzCv6, bcoboemnl3);
                        listArr[0] = null;
                        float HFMOOd6dn = j7erpf.HFMOOd6dn() + (Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW & 4294967295L)) - i54hsdt.f6rOkeW.HFMOOd6dn());
                        DataModel_j7erPF j7erpf4 = j7erpf2;
                        j7erpf4.ADIKda(HFMOOd6dn);
                        j7erpf3.ADIKda(j7erpf4.HFMOOd6dn());
                        bcoboemnl4.setValue(Boolean.FALSE);
                        bcoboemnl5.setValue(mnRVUi != null ? mnRVUi.f6rOkeW : null);
                        return RHta768t.f6rOkeW;
                    }
                };
                Timeline_puc7ir8 puc7ir8Var = new Timeline_puc7ir8(bcoboemnl5, bcoboemnl3, 15);
                Timeline_puc7ir8 puc7ir8Var2 = new Timeline_puc7ir8(bcoboemnl5, bcoboemnl3, 16);
                final bcOBOeMNL bcoboemnl6 = this.pCMOplmOO;
                final bcOBOeMNL bcoboemnl7 = this.ADIKda;
                Object ADIKda = StY3WZPBH.ADIKda(xNqlM46, dlg4i, puc7ir8Var, puc7ir8Var2, new HZG6iE9() { // from class: psZkjSQt
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj4, Object obj5) {
                        NwW454 nwW454 = (NwW454) obj4;
                        GXIrryl0 gXIrryl0 = (GXIrryl0) obj5;
                        nwW454.getClass();
                        float f = TimelineKeyframeEngine.f6rOkeW;
                        String str = (String) bcoboemnl5.getValue();
                        RHta768t rHta768t2 = RHta768t.f6rOkeW;
                        if (str == null) {
                            return rHta768t2;
                        }
                        nwW454.f6rOkeW();
                        bcOBOeMNL bcoboemnl8 = bcoboemnl3;
                        bcoboemnl8.setValue(Float.valueOf(Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW & 4294967295L)) + ((Number) bcoboemnl8.getValue()).floatValue()));
                        float HFMOOd6dn = j7erpf.HFMOOd6dn() + (Float.intBitsToFloat((int) (nwW454.ezDzCv6 & 4294967295L)) - i54hsDt.this.f6rOkeW.HFMOOd6dn());
                        DataModel_j7erPF j7erpf4 = j7erpf2;
                        j7erpf4.ADIKda(HFMOOd6dn);
                        bcOBOeMNL bcoboemnl9 = bcoboemnl4;
                        if (!((Boolean) bcoboemnl9.getValue()).booleanValue() && Math.abs(j7erpf4.HFMOOd6dn() - j7erpf3.HFMOOd6dn()) > ((PoseTrack_QktTpJUK) xNqlM46).f6rOkeW() * 12.0f) {
                            bcoboemnl9.setValue(Boolean.TRUE);
                        }
                        TimelineKeyframeEngine.v1apS(listArr, rIs4oPKOG, bcoboemnl8, bcoboemnl6, bcoboemnl, bcoboemnl2, bcoboemnl7, str);
                        return rHta768t2;
                    }
                }, skjdi);
                return ADIKda == chvqd ? ADIKda : rHta768t;
            default:
                Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new eHP8o((k2Ltq) obj3, (xIoW1C) obj2, (AssetMgmt_Yu0bm) obj, this.whjgU, this.ezDzCv6, this.ul9uLJUM, this.l844Z, this.UgSSdblux, this.HFMOOd6dn, this.pCMOplmOO, this.ADIKda, this.yzolvGg, this.LyrUgTu, null), skjdi);
                return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
        }
    }

    public PoseTrack_fuwnNdoA(k2Ltq k2ltq, xIoW1C xiow1c, AssetMgmt_Yu0bm yu0bm, RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, bcOBOeMNL bcoboemnl9) {
        this.AAWjF6fH = k2ltq;
        this.QVd7WzeM = xiow1c;
        this.ETXmI = yu0bm;
        this.whjgU = rIs4oPKOG;
        this.ezDzCv6 = bcoboemnl;
        this.ul9uLJUM = bcoboemnl2;
        this.l844Z = bcoboemnl3;
        this.UgSSdblux = bcoboemnl4;
        this.HFMOOd6dn = bcoboemnl5;
        this.pCMOplmOO = bcoboemnl6;
        this.ADIKda = bcoboemnl7;
        this.yzolvGg = bcoboemnl8;
        this.LyrUgTu = bcoboemnl9;
    }
}
