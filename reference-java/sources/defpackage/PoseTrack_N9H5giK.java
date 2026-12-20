package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class PoseTrack_N9H5giK implements PointerInputEventHandler {
    public final /* synthetic */ RIs4oPKOG AAWjF6fH;
    public final /* synthetic */ bcOBOeMNL ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ DataModel_ku1nCC8J HFMOOd6dn;
    public final /* synthetic */ bcOBOeMNL K9OlLG;
    public final /* synthetic */ int LyrUgTu;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL UgSSdblux;
    public final /* synthetic */ float ezDzCv6;
    public final /* synthetic */ List f6rOkeW;
    public final /* synthetic */ MnRVUi l844Z;
    public final /* synthetic */ String pCMOplmOO;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ bcOBOeMNL whjgU;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    public PoseTrack_N9H5giK(List list, bcOBOeMNL bcoboemnl, float f, bcOBOeMNL bcoboemnl2, MnRVUi mnRVUi, bcOBOeMNL bcoboemnl3, DataModel_ku1nCC8J ku1ncc8j, String str, bcOBOeMNL bcoboemnl4, RIs4oPKOG rIs4oPKOG, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, int i, long j, bcOBOeMNL bcoboemnl8) {
        this.f6rOkeW = list;
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = f;
        this.ul9uLJUM = bcoboemnl2;
        this.l844Z = mnRVUi;
        this.UgSSdblux = bcoboemnl3;
        this.HFMOOd6dn = ku1ncc8j;
        this.pCMOplmOO = str;
        this.ADIKda = bcoboemnl4;
        this.AAWjF6fH = rIs4oPKOG;
        this.QVd7WzeM = bcoboemnl5;
        this.ETXmI = bcoboemnl6;
        this.yzolvGg = bcoboemnl7;
        this.LyrUgTu = i;
        this.wZgCypW = j;
        this.K9OlLG = bcoboemnl8;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(final XNqlM46 xNqlM46, Skjdi skjdi) {
        Object ADIKda;
        final List list = this.f6rOkeW;
        final bcOBOeMNL bcoboemnl = this.whjgU;
        final float f = this.ezDzCv6;
        final bcOBOeMNL bcoboemnl2 = this.ul9uLJUM;
        final MnRVUi mnRVUi = this.l844Z;
        final bcOBOeMNL bcoboemnl3 = this.UgSSdblux;
        final DataModel_ku1nCC8J ku1ncc8j = this.HFMOOd6dn;
        final String str = this.pCMOplmOO;
        final bcOBOeMNL bcoboemnl4 = this.ADIKda;
        final RIs4oPKOG rIs4oPKOG = this.AAWjF6fH;
        final bcOBOeMNL bcoboemnl5 = this.QVd7WzeM;
        final bcOBOeMNL bcoboemnl6 = this.ETXmI;
        dLG4I dlg4i = new dLG4I() { // from class: grSARgI
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                float f2;
                Object obj2;
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj;
                List list2 = list;
                list2.clear();
                Iterator it = ((Iterable) bcoboemnl.getValue()).iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    f2 = f;
                    if (!hasNext) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (Math.abs(TimelineKeyframeEngine.wZgCypW(((Number) obj2).longValue(), f2) - Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32))) <= ((PoseTrack_QktTpJUK) xNqlM46).f6rOkeW() * 14.0f) {
                        break;
                    }
                }
                Long l = (Long) obj2;
                float f3 = TimelineKeyframeEngine.f6rOkeW;
                bcOBOeMNL bcoboemnl7 = bcoboemnl4;
                bcoboemnl7.setValue(l);
                MnRVUi mnRVUi2 = mnRVUi;
                DataModel_ku1nCC8J ku1ncc8j2 = ku1ncc8j;
                bcOBOeMNL bcoboemnl8 = bcoboemnl6;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (l != null) {
                    String str2 = mnRVUi2.f6rOkeW;
                    String str3 = str;
                    if (ku1ncc8j2.contains(new DataModel_ghIqyIBc(str2, str3, l)) && ku1ncc8j2.size() > 1) {
                        ListIterator listIterator = ku1ncc8j2.listIterator();
                        while (true) {
                            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                            if (!l3yuamda6.hasNext()) {
                                break;
                            }
                            DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) l3yuamda6.next();
                            String str4 = (String) ghiqyibc.ADIKda;
                            String str5 = (String) ghiqyibc.AAWjF6fH;
                            long longValue = ((Number) ghiqyibc.QVd7WzeM).longValue();
                            list2.add(new IVydXp(longValue, longValue, str4, str5));
                        }
                    } else {
                        list2.add(new IVydXp(l.longValue(), l.longValue(), mnRVUi2.f6rOkeW, str3));
                    }
                    bcoboemnl8.setValue(Float.valueOf(l.longValue()));
                    return rHta768t;
                }
                float f4 = TimelineKeyframeEngine.ezDzCv6;
                if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                    f4 = 1000.0f * (Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)) / f2);
                }
                float f5 = f4;
                bcOBOeMNL bcoboemnl9 = bcoboemnl2;
                NjgezOm njgezOm = (NjgezOm) bcoboemnl9.getValue();
                if (njgezOm != null) {
                    long j = njgezOm.f6rOkeW;
                    if (TimelineKeyframeEngine.LjzdkTaiR(bcoboemnl9, f2, rIs4oPKOG, bcoboemnl5, mnRVUi2.f6rOkeW, ((Number) bcoboemnl3.getValue()).intValue(), f5)) {
                        ListIterator listIterator2 = ku1ncc8j2.listIterator();
                        while (true) {
                            l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                            if (!l3yuamda62.hasNext()) {
                                break;
                            }
                            DataModel_ghIqyIBc ghiqyibc2 = (DataModel_ghIqyIBc) l3yuamda62.next();
                            String str6 = (String) ghiqyibc2.ADIKda;
                            String str7 = (String) ghiqyibc2.AAWjF6fH;
                            long longValue2 = ((Number) ghiqyibc2.QVd7WzeM).longValue();
                            list2.add(new IVydXp(longValue2, longValue2, str6, str7));
                        }
                        bcoboemnl7.setValue(Long.valueOf(j));
                        bcoboemnl8.setValue(Float.valueOf(j));
                    }
                }
                return rHta768t;
            }
        };
        final bcOBOeMNL bcoboemnl7 = this.yzolvGg;
        final int i = this.LyrUgTu;
        final long j = this.wZgCypW;
        final bcOBOeMNL bcoboemnl8 = this.K9OlLG;
        ADIKda = StY3WZPBH.ADIKda(xNqlM46, dlg4i, new gt9xXj4M1(1), new gt9xXj4M1(2), new HZG6iE9() { // from class: LyiaY
            @Override // defpackage.HZG6iE9
            public final Object invoke(Object obj, Object obj2) {
                Object obj3;
                NwW454 nwW454 = (NwW454) obj;
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj2;
                nwW454.getClass();
                nwW454.f6rOkeW();
                float f2 = TimelineKeyframeEngine.f6rOkeW;
                Long l = (Long) bcoboemnl4.getValue();
                if (l != null) {
                    long longValue = l.longValue();
                    bcOBOeMNL bcoboemnl9 = bcoboemnl7;
                    List list2 = (List) bcoboemnl9.getValue();
                    if (list2 == null || !list2.isEmpty()) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) it.next()).f6rOkeW, mnRVUi.f6rOkeW)) {
                                float f3 = f;
                                float f4 = TimelineKeyframeEngine.ezDzCv6;
                                if (f3 > TimelineKeyframeEngine.ezDzCv6) {
                                    f4 = (Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)) / f3) * 1000.0f;
                                }
                                bcOBOeMNL bcoboemnl10 = bcoboemnl6;
                                bcoboemnl10.setValue(Float.valueOf(((Number) bcoboemnl10.getValue()).floatValue() + f4));
                                float floatValue = ((Number) bcoboemnl10.getValue()).floatValue();
                                int i2 = i;
                                long nccOKIk2y = TimelineKeyframeEngine.nccOKIk2y(floatValue, i2) - longValue;
                                long j2 = 0;
                                if (nccOKIk2y != 0) {
                                    int i3 = 1;
                                    List list3 = list;
                                    for (IVydXp iVydXp : nccOKIk2y > 0 ? BVWVeKmIb.pKfbhz1(list3, new hmdnWs(2)) : BVWVeKmIb.pKfbhz1(list3, new hmdnWs(i3))) {
                                        Iterator it2 = ((List) bcoboemnl9.getValue()).iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                obj3 = null;
                                                break;
                                            }
                                            obj3 = it2.next();
                                            if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) obj3).f6rOkeW, iVydXp.f6rOkeW)) {
                                                break;
                                            }
                                        }
                                        MnRVUi mnRVUi2 = (MnRVUi) obj3;
                                        String str2 = iVydXp.whjgU;
                                        String str3 = iVydXp.f6rOkeW;
                                        long j3 = mnRVUi2 != null ? mnRVUi2.ul9uLJUM : j2;
                                        long j4 = j;
                                        wGMl1V JDp16 = TimelineKeyframeEngine.JDp16(str2, j3, mnRVUi2 != null ? mnRVUi2.l844Z : j4, j4, false, (mnRVUi2 != null ? mnRVUi2.yzolvGg : null) != rMiNPd.MODEL3D);
                                        long jFnKp = EffectDef_p54LN8d.jFnKp(TimelineKeyframeEngine.nccOKIk2y(iVydXp.ezDzCv6 + nccOKIk2y, i2), JDp16);
                                        if (jFnKp != iVydXp.l844Z) {
                                            iVydXp.l844Z = jFnKp;
                                            long longValue2 = ((Number) ((kmkB5Mu2w) bcoboemnl8.getValue()).HFMOOd6dn(iVydXp.f6rOkeW, iVydXp.whjgU, Long.valueOf(iVydXp.ul9uLJUM), Long.valueOf(jFnKp), JDp16)).longValue();
                                            DataModel_ghIqyIBc ghiqyibc = new DataModel_ghIqyIBc(str3, str2, Long.valueOf(iVydXp.ul9uLJUM));
                                            DataModel_ku1nCC8J ku1ncc8j2 = ku1ncc8j;
                                            int indexOf = ku1ncc8j2.indexOf(ghiqyibc);
                                            if (indexOf != -1) {
                                                ku1ncc8j2.set(indexOf, new DataModel_ghIqyIBc(str3, str2, Long.valueOf(longValue2)));
                                            }
                                            iVydXp.ul9uLJUM = longValue2;
                                        }
                                        j2 = 0;
                                    }
                                }
                            }
                        }
                    }
                }
                return RHta768t.f6rOkeW;
            }
        }, skjdi);
        return ADIKda == cHVQD.ADIKda ? ADIKda : RHta768t.f6rOkeW;
    }
}
