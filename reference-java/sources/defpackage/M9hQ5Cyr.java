package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;

/* loaded from: classes.dex */
public final /* synthetic */ class M9hQ5Cyr implements dLG4I {
    public final /* synthetic */ List AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object rj2oTU;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ M9hQ5Cyr(List list, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = list;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
        this.wZgCypW = obj5;
        this.K9OlLG = obj6;
        this.VqSO4Lt = obj7;
        this.qLct9R1Ik = obj8;
        this.rj2oTU = obj9;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        VSJ3yWHEN l844Z;
        List<uPO8W> list;
        List list2;
        VSJ3yWHEN vSJ3yWHEN;
        o9bWH9am o9bwh9am;
        List list3;
        int i = this.ADIKda;
        Object obj2 = this.rj2oTU;
        Object obj3 = this.qLct9R1Ik;
        Object obj4 = this.VqSO4Lt;
        Object obj5 = this.K9OlLG;
        Object obj6 = this.wZgCypW;
        Object obj7 = this.LyrUgTu;
        Object obj8 = this.yzolvGg;
        Object obj9 = this.ETXmI;
        Object obj10 = this.QVd7WzeM;
        switch (i) {
            case 0:
                clnTCv2M clntcv2m = (clnTCv2M) obj10;
                String str = (String) obj9;
                dLG4I dlg4i = (dLG4I) obj8;
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj7;
                ArrayList arrayList = (ArrayList) obj6;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj3;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj2;
                gRf9DDm grf9ddm = (gRf9DDm) obj;
                grf9ddm.getClass();
                List list4 = this.AAWjF6fH;
                if (list4.isEmpty()) {
                    gRf9DDm.CaRhJh1(grf9ddm, null, new PoseTrack_I5TUgJER(new PoseTrack_X6DnFSA29(17, clntcv2m), true, -2109949613), 3);
                }
                int i2 = 16;
                grf9ddm.rinpGNjq6(list4.size(), new XEMW9VXbz(new zYXev9(1), i2, list4), new FywltTJoz(list4, 12), new PoseTrack_I5TUgJER(new HbUKCndAF(list4, str, dlg4i, hZG6iE9, arrayList, bcoboemnl, bcoboemnl2, bcoboemnl3), true, 2039820996));
                if (!list4.isEmpty()) {
                    gRf9DDm.CaRhJh1(grf9ddm, null, new PoseTrack_I5TUgJER(new EffectDef_yTfyK(i2, clntcv2m, list4, bcoboemnl4), true, -905560502), 3);
                }
                return RHta768t.f6rOkeW;
            default:
                HyAptSK hyAptSK = (HyAptSK) obj10;
                mahuQU2fQ mahuqu2fq = (mahuQU2fQ) obj9;
                nmrKhv7X2 nmrkhv7x2 = (nmrKhv7X2) obj8;
                Context context = (Context) obj7;
                Scriptable scriptable = (Scriptable) obj6;
                List list5 = (List) obj5;
                List list6 = (List) obj4;
                AssetMgmt_rZXh6A5 rzxh6a5 = (AssetMgmt_rZXh6A5) obj3;
                o9bWH9am o9bwh9am2 = (o9bWH9am) obj2;
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object K54fJgGL = vgE25n5N.K54fJgGL(0, objArr);
                String scriptRuntime = ScriptRuntime.toString(K54fJgGL);
                boolean Ads_z = K54fJgGL instanceof Number;
                List list7 = this.AAWjF6fH;
                if (Ads_z) {
                    l844Z = (VSJ3yWHEN) BVWVeKmIb.rhcemTaC(list7, ((Number) K54fJgGL).intValue() - 1);
                } else {
                    VSJ3yWHEN l844Z2 = nmrKhv7X2.l844Z(list7, list5, list6, scriptRuntime, false);
                    l844Z = l844Z2 == null ? nmrKhv7X2.l844Z(list7, list5, list6, scriptRuntime, true) : l844Z2;
                }
                if (l844Z == null) {
                    throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("parameter \"", scriptRuntime, "\" not found in effect \"", hyAptSK.ul9uLJUM(), "\""));
                }
                if (l844Z instanceof giMKMi) {
                    o9bWH9am f6rOkeW = mahuqu2fq.ETXmI.f6rOkeW((String) hyAptSK.l844Z.get(((giMKMi) l844Z).f6rOkeW.f6rOkeW));
                    if (f6rOkeW != null) {
                        return nmrkhv7x2.pCMOplmOO(context, scriptable, mahuqu2fq, f6rOkeW);
                    }
                    throw ScriptRuntime.constructError("ReferenceError", "Layer Control \"" + hyAptSK.ul9uLJUM() + "\" has Ads_no layer");
                }
                boolean z2 = l844Z instanceof b4M3fvef;
                List list8 = iSrlW8ZYG.ADIKda;
                if (z2) {
                    list2 = Timeline_xc1.LjzdkTaiR(((b4M3fvef) l844Z).f6rOkeW);
                } else {
                    if (!(l844Z instanceof QoT5wc)) {
                        list = list8;
                        QoT5wc qoT5wc = !(l844Z instanceof QoT5wc) ? (QoT5wc) l844Z : null;
                        List list9 = qoT5wc == null ? qoT5wc.ezDzCv6 : null;
                        QdmiphM qdmiphM = new QdmiphM(list, list9 != null ? list8 : list9, rzxh6a5, o9bwh9am2, hyAptSK, 18);
                        o9bWH9am o9bwh9am3 = o9bwh9am2;
                        ArrayList arrayList2 = new ArrayList();
                        for (uPO8W upo8w : list) {
                            if (rzxh6a5 != null) {
                                String str2 = o9bwh9am3.f6rOkeW;
                                String str3 = hyAptSK.f6rOkeW;
                                String str4 = upo8w.f6rOkeW;
                                str2.getClass();
                                str3.getClass();
                                str4.getClass();
                                vSJ3yWHEN = l844Z;
                                o9bwh9am = o9bwh9am3;
                                List UgSSdblux = ((hykPaUvU) rzxh6a5.ADIKda).UgSSdblux(str2, H6OWkXZ5h.rj2oTU("fx:", str3, ":", str4));
                                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(UgSSdblux, 10));
                                Iterator it = UgSSdblux.iterator();
                                while (it.hasNext()) {
                                    arrayList3.add(Long.valueOf(((AXn6vn2N) it.next()).AAWjF6fH));
                                }
                                list3 = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3)));
                            } else {
                                vSJ3yWHEN = l844Z;
                                o9bwh9am = o9bwh9am3;
                                list3 = null;
                            }
                            if (list3 == null) {
                                list3 = list8;
                            }
                            kD6XDyk.rinpGNjq6(list3, arrayList2);
                            l844Z = vSJ3yWHEN;
                            o9bwh9am3 = o9bwh9am;
                        }
                        return nmrkhv7x2.LyrUgTu(context, scriptable, mahuqu2fq, l844Z.getLabel(), BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList2))), qdmiphM, (List) qdmiphM.invoke(Long.valueOf(mahuqu2fq.ezDzCv6)));
                    }
                    list2 = ((QoT5wc) l844Z).whjgU;
                }
                list = list2;
                if (!(l844Z instanceof QoT5wc)) {
                }
                if (qoT5wc == null) {
                }
                QdmiphM qdmiphM2 = new QdmiphM(list, list9 != null ? list8 : list9, rzxh6a5, o9bwh9am2, hyAptSK, 18);
                o9bWH9am o9bwh9am32 = o9bwh9am2;
                ArrayList arrayList22 = new ArrayList();
                while (UI_r6.hasNext()) {
                }
                return nmrkhv7x2.LyrUgTu(context, scriptable, mahuqu2fq, l844Z.getLabel(), BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList22))), qdmiphM2, (List) qdmiphM2.invoke(Long.valueOf(mahuqu2fq.ezDzCv6)));
        }
    }
}
