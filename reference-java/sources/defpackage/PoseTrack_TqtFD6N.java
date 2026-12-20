package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class PoseTrack_TqtFD6N implements PointerInputEventHandler {
    public final /* synthetic */ bcOBOeMNL HFMOOd6dn;
    public final /* synthetic */ long UgSSdblux;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ DataModel_ku1nCC8J f6rOkeW;
    public final /* synthetic */ int l844Z;
    public final /* synthetic */ bcOBOeMNL pCMOplmOO;
    public final /* synthetic */ float ul9uLJUM;
    public final /* synthetic */ int whjgU;

    public PoseTrack_TqtFD6N(DataModel_ku1nCC8J ku1ncc8j, int i, bcOBOeMNL bcoboemnl, float f, int i2, long j, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        this.f6rOkeW = ku1ncc8j;
        this.whjgU = i;
        this.ezDzCv6 = bcoboemnl;
        this.ul9uLJUM = f;
        this.l844Z = i2;
        this.UgSSdblux = j;
        this.HFMOOd6dn = bcoboemnl2;
        this.pCMOplmOO = bcoboemnl3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        final DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        eyVXRY.ADIKda = iSrlW8ZYG.ADIKda;
        final DataModel_fWKegs fwkegs = new DataModel_fWKegs();
        final DataModel_fWKegs fwkegs2 = new DataModel_fWKegs();
        final DataModel_aPtHE apthe = new DataModel_aPtHE();
        final DataModel_fWKegs fwkegs3 = new DataModel_fWKegs();
        final DataModel_ku1nCC8J ku1ncc8j = this.f6rOkeW;
        final int i = this.whjgU;
        final bcOBOeMNL bcoboemnl = this.ezDzCv6;
        dLG4I dlg4i = new dLG4I() { // from class: o6uc7cSMk
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                DataModel_ku1nCC8J ku1ncc8j2 = ku1ncc8j;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(ku1ncc8j2, 10));
                ListIterator listIterator = ku1ncc8j2.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        break;
                    }
                    DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) l3yuamda6.next();
                    String str = (String) ghiqyibc.ADIKda;
                    String str2 = (String) ghiqyibc.AAWjF6fH;
                    long longValue = ((Number) ghiqyibc.QVd7WzeM).longValue();
                    arrayList.add(new IVydXp(longValue, longValue, str, str2));
                }
                DataModel_EyVXRY eyVXRY2 = DataModel_EyVXRY.this;
                eyVXRY2.ADIKda = arrayList;
                int size = arrayList.size();
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (size < 2) {
                    eyVXRY2.ADIKda = iSrlW8ZYG.ADIKda;
                    return rHta768t;
                }
                Iterator it = ((Iterable) eyVXRY2.ADIKda).iterator();
                if (!it.hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                long j = ((IVydXp) it.next()).ezDzCv6;
                while (it.hasNext()) {
                    long j2 = ((IVydXp) it.next()).ezDzCv6;
                    if (j > j2) {
                        j = j2;
                    }
                }
                Iterator it2 = ((Iterable) eyVXRY2.ADIKda).iterator();
                if (!it2.hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                long j3 = ((IVydXp) it2.next()).ezDzCv6;
                while (it2.hasNext()) {
                    long j4 = ((IVydXp) it2.next()).ezDzCv6;
                    if (j3 < j4) {
                        j3 = j4;
                    }
                }
                int i2 = i;
                fwkegs.ADIKda = i2 > 0 ? j : j3;
                if (i2 > 0) {
                    j = j3;
                }
                fwkegs2.ADIKda = j;
                apthe.ADIKda = j;
                fwkegs3.ADIKda = j;
                float f = TimelineKeyframeEngine.f6rOkeW;
                bcoboemnl.setValue(Integer.valueOf(i2));
                return rHta768t;
            }
        };
        final int i2 = 0;
        OeH2scV0n oeH2scV0n = new OeH2scV0n() { // from class: h0qFLSVtg
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i3 = i2;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                bcOBOeMNL bcoboemnl2 = bcoboemnl;
                DataModel_EyVXRY eyVXRY2 = eyVXRY;
                switch (i3) {
                    case 0:
                        float f = TimelineKeyframeEngine.f6rOkeW;
                        bcoboemnl2.setValue(0);
                        eyVXRY2.ADIKda = isrlw8zyg;
                        break;
                    default:
                        float f2 = TimelineKeyframeEngine.f6rOkeW;
                        bcoboemnl2.setValue(0);
                        eyVXRY2.ADIKda = isrlw8zyg;
                        break;
                }
                return rHta768t;
            }
        };
        final int i3 = 1;
        OeH2scV0n oeH2scV0n2 = new OeH2scV0n() { // from class: h0qFLSVtg
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i32 = i3;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                bcOBOeMNL bcoboemnl2 = bcoboemnl;
                DataModel_EyVXRY eyVXRY2 = eyVXRY;
                switch (i32) {
                    case 0:
                        float f = TimelineKeyframeEngine.f6rOkeW;
                        bcoboemnl2.setValue(0);
                        eyVXRY2.ADIKda = isrlw8zyg;
                        break;
                    default:
                        float f2 = TimelineKeyframeEngine.f6rOkeW;
                        bcoboemnl2.setValue(0);
                        eyVXRY2.ADIKda = isrlw8zyg;
                        break;
                }
                return rHta768t;
            }
        };
        final float f = this.ul9uLJUM;
        final int i4 = this.l844Z;
        final long j = this.UgSSdblux;
        final bcOBOeMNL bcoboemnl2 = this.HFMOOd6dn;
        final bcOBOeMNL bcoboemnl3 = this.pCMOplmOO;
        Object QVd7WzeM = StY3WZPBH.QVd7WzeM(xNqlM46, dlg4i, oeH2scV0n, oeH2scV0n2, new HZG6iE9() { // from class: UCxtb
            @Override // defpackage.HZG6iE9
            public final Object invoke(Object obj, Object obj2) {
                Object obj3;
                NwW454 nwW454 = (NwW454) obj;
                float floatValue = ((Float) obj2).floatValue();
                nwW454.getClass();
                nwW454.f6rOkeW();
                DataModel_EyVXRY eyVXRY2 = DataModel_EyVXRY.this;
                boolean isEmpty = ((List) eyVXRY2.ADIKda).isEmpty();
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (!isEmpty) {
                    float f2 = f;
                    if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                        DataModel_aPtHE apthe2 = apthe;
                        float ezDzCv6 = H6OWkXZ5h.ezDzCv6(floatValue, f2, 1000.0f, apthe2.ADIKda);
                        apthe2.ADIKda = ezDzCv6;
                        int i5 = i4;
                        long nccOKIk2y = TimelineKeyframeEngine.nccOKIk2y(ezDzCv6, i5);
                        DataModel_fWKegs fwkegs4 = fwkegs3;
                        if (nccOKIk2y != fwkegs4.ADIKda) {
                            fwkegs4.ADIKda = nccOKIk2y;
                            long j2 = fwkegs2.ADIKda;
                            DataModel_fWKegs fwkegs5 = fwkegs;
                            long j3 = fwkegs5.ADIKda;
                            double d = j2 - j3;
                            double d2 = nccOKIk2y - j3;
                            if (d2 != 0.0d) {
                                if ((d2 > 0.0d) == (d > 0.0d)) {
                                    double d3 = d2 / d;
                                    ArrayList arrayList = new ArrayList();
                                    long[] jArr = new long[((List) eyVXRY2.ADIKda).size()];
                                    int i6 = 0;
                                    for (Object obj4 : (Iterable) eyVXRY2.ADIKda) {
                                        int i7 = i6 + 1;
                                        if (i6 < 0) {
                                            oq9Xze3p.Je7HgT();
                                            throw null;
                                        }
                                        IVydXp iVydXp = (IVydXp) obj4;
                                        long j4 = fwkegs5.ADIKda;
                                        RHta768t rHta768t2 = rHta768t;
                                        double d4 = d3;
                                        long j5 = iVydXp.ezDzCv6;
                                        String str = iVydXp.f6rOkeW;
                                        long nccOKIk2y2 = TimelineKeyframeEngine.nccOKIk2y((float) (((j5 - j4) * d4) + j4), i5);
                                        Iterator it = ((List) bcoboemnl2.getValue()).iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                obj3 = null;
                                                break;
                                            }
                                            obj3 = it.next();
                                            if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) obj3).f6rOkeW, str)) {
                                                break;
                                            }
                                        }
                                        MnRVUi mnRVUi = (MnRVUi) obj3;
                                        String str2 = iVydXp.whjgU;
                                        long j6 = mnRVUi != null ? mnRVUi.ul9uLJUM : 0L;
                                        long j7 = j;
                                        DataModel_fWKegs fwkegs6 = fwkegs5;
                                        int Ads_i8 = i5;
                                        wGMl1V JDp16 = TimelineKeyframeEngine.JDp16(str2, j6, mnRVUi != null ? mnRVUi.l844Z : j7, j7, false, (mnRVUi != null ? mnRVUi.yzolvGg : null) != rMiNPd.MODEL3D);
                                        long j8 = JDp16.ADIKda;
                                        if (nccOKIk2y2 > JDp16.AAWjF6fH || j8 > nccOKIk2y2) {
                                            return rHta768t2;
                                        }
                                        jArr[i6] = nccOKIk2y2;
                                        long j9 = iVydXp.ul9uLJUM;
                                        if (nccOKIk2y2 != j9) {
                                            arrayList.add(new DataModel_yluye(new xb1SeqG(j9, str, iVydXp.whjgU), Long.valueOf(nccOKIk2y2)));
                                        }
                                        i6 = i7;
                                        rHta768t = rHta768t2;
                                        d3 = d4;
                                        i5 = Ads_i8;
                                        fwkegs5 = fwkegs6;
                                    }
                                    RHta768t rHta768t3 = rHta768t;
                                    if (!arrayList.isEmpty() && !((Boolean) ((dLG4I) bcoboemnl3.getValue()).invoke(arrayList)).booleanValue()) {
                                        return rHta768t3;
                                    }
                                    int UI_i9 = 0;
                                    for (Object obj5 : (Iterable) eyVXRY2.ADIKda) {
                                        int i10 = UI_i9 + 1;
                                        if (UI_i9 < 0) {
                                            oq9Xze3p.Je7HgT();
                                            throw null;
                                        }
                                        ((IVydXp) obj5).ul9uLJUM = jArr[UI_i9];
                                        UI_i9 = i10;
                                    }
                                    DataModel_ku1nCC8J ku1ncc8j2 = ku1ncc8j;
                                    ku1ncc8j2.clear();
                                    Iterable<IVydXp> iterable = (Iterable) eyVXRY2.ADIKda;
                                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(iterable, 10));
                                    for (IVydXp iVydXp2 : iterable) {
                                        arrayList2.add(new DataModel_ghIqyIBc(iVydXp2.f6rOkeW, iVydXp2.whjgU, Long.valueOf(iVydXp2.ul9uLJUM)));
                                    }
                                    ku1ncc8j2.addAll(arrayList2);
                                    return rHta768t3;
                                }
                            }
                        }
                    }
                }
                return rHta768t;
            }
        }, skjdi);
        return QVd7WzeM == cHVQD.ADIKda ? QVd7WzeM : RHta768t.f6rOkeW;
    }
}
