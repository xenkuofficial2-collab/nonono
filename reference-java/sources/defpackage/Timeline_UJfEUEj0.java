package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class Timeline_UJfEUEj0 implements PointerInputEventHandler {
    public final /* synthetic */ bcOBOeMNL ADIKda;
    public final /* synthetic */ float HFMOOd6dn;
    public final /* synthetic */ bcOBOeMNL UgSSdblux;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ bcOBOeMNL l844Z;
    public final /* synthetic */ int pCMOplmOO;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ MnRVUi whjgU;

    public /* synthetic */ Timeline_UJfEUEj0(MnRVUi mnRVUi, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, float f, int i, bcOBOeMNL bcoboemnl5, int i2) {
        this.f6rOkeW = i2;
        this.whjgU = mnRVUi;
        this.ezDzCv6 = bcoboemnl;
        this.ul9uLJUM = bcoboemnl2;
        this.l844Z = bcoboemnl3;
        this.UgSSdblux = bcoboemnl4;
        this.HFMOOd6dn = f;
        this.pCMOplmOO = i;
        this.ADIKda = bcoboemnl5;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                final int i2 = 0;
                final MnRVUi mnRVUi = this.whjgU;
                final bcOBOeMNL bcoboemnl = this.ezDzCv6;
                final bcOBOeMNL bcoboemnl2 = this.ul9uLJUM;
                final bcOBOeMNL bcoboemnl3 = this.l844Z;
                final bcOBOeMNL bcoboemnl4 = this.UgSSdblux;
                dLG4I dlg4i = new dLG4I() { // from class: UrdGbj
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj) {
                        List list;
                        List list2;
                        int i3 = i2;
                        RHta768t rHta768t2 = RHta768t.f6rOkeW;
                        Object obj2 = null;
                        bcOBOeMNL bcoboemnl5 = bcoboemnl4;
                        bcOBOeMNL bcoboemnl6 = bcoboemnl3;
                        bcOBOeMNL bcoboemnl7 = bcoboemnl2;
                        bcOBOeMNL bcoboemnl8 = bcoboemnl;
                        MnRVUi mnRVUi2 = mnRVUi;
                        switch (i3) {
                            case 0:
                                String str = mnRVUi2.f6rOkeW;
                                float f = TimelineKeyframeEngine.f6rOkeW;
                                Map map = (Map) ((Map) bcoboemnl8.getValue()).get("time:remap");
                                bcoboemnl7.setValue((map == null || (list = (List) map.get(str)) == null) ? null : BVWVeKmIb.ChGta(list));
                                Iterator it = ((List) bcoboemnl6.getValue()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) next).f6rOkeW, str)) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                MnRVUi mnRVUi3 = (MnRVUi) obj2;
                                if (mnRVUi3 != null) {
                                    mnRVUi2 = mnRVUi3;
                                }
                                bcoboemnl5.setValue(Float.valueOf(mnRVUi2.ul9uLJUM));
                                break;
                            default:
                                String str2 = mnRVUi2.f6rOkeW;
                                float f2 = TimelineKeyframeEngine.f6rOkeW;
                                Map map2 = (Map) ((Map) bcoboemnl8.getValue()).get("time:remap");
                                bcoboemnl7.setValue((map2 == null || (list2 = (List) map2.get(str2)) == null) ? null : BVWVeKmIb.ChGta(list2));
                                Iterator it2 = ((List) bcoboemnl6.getValue()).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Object next2 = it2.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) next2).f6rOkeW, str2)) {
                                            obj2 = next2;
                                        }
                                    }
                                }
                                MnRVUi mnRVUi4 = (MnRVUi) obj2;
                                if (mnRVUi4 != null) {
                                    mnRVUi2 = mnRVUi4;
                                }
                                bcoboemnl5.setValue(Float.valueOf(mnRVUi2.l844Z));
                                break;
                        }
                        return rHta768t2;
                    }
                };
                final int i3 = 0;
                final float f = this.HFMOOd6dn;
                final int i4 = this.pCMOplmOO;
                final bcOBOeMNL bcoboemnl5 = this.ADIKda;
                Object pCMOplmOO = StY3WZPBH.pCMOplmOO(xNqlM46, dlg4i, null, null, new HZG6iE9() { // from class: URiQ6wb
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        long j;
                        int i5 = i3;
                        Object obj3 = null;
                        RHta768t rHta768t2 = RHta768t.f6rOkeW;
                        bcOBOeMNL bcoboemnl6 = bcoboemnl2;
                        bcOBOeMNL bcoboemnl7 = bcoboemnl5;
                        int i6 = i4;
                        bcOBOeMNL bcoboemnl8 = bcoboemnl4;
                        bcOBOeMNL bcoboemnl9 = bcoboemnl3;
                        MnRVUi mnRVUi2 = mnRVUi;
                        float f2 = f;
                        switch (i5) {
                            case 0:
                                String str = mnRVUi2.f6rOkeW;
                                NwW454 nwW454 = (NwW454) obj;
                                GXIrryl0 gXIrryl0 = (GXIrryl0) obj2;
                                nwW454.getClass();
                                nwW454.f6rOkeW();
                                float f3 = TimelineKeyframeEngine.f6rOkeW;
                                Iterator it = ((List) bcoboemnl9.getValue()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) next).f6rOkeW, str)) {
                                            obj3 = next;
                                        }
                                    }
                                }
                                MnRVUi mnRVUi3 = (MnRVUi) obj3;
                                if (mnRVUi3 != null) {
                                    long j2 = mnRVUi3.l844Z;
                                    if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                                        bcoboemnl8.setValue(Float.valueOf(((Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)) / f2) * 1000.0f) + ((Number) bcoboemnl8.getValue()).floatValue()));
                                    }
                                    float floatValue = ((Number) bcoboemnl8.getValue()).floatValue();
                                    long j3 = j2 - 100;
                                    if (j3 < 0) {
                                        j3 = 0;
                                    }
                                    bcoboemnl8.setValue(Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(floatValue, TimelineKeyframeEngine.ezDzCv6, j3)));
                                    long nccOKIk2y = TimelineKeyframeEngine.nccOKIk2y(((Number) bcoboemnl8.getValue()).floatValue(), i6);
                                    if (nccOKIk2y != mnRVUi3.ul9uLJUM) {
                                        ((vcdmTr) bcoboemnl7.getValue()).l844Z(str, Long.valueOf(nccOKIk2y), Long.valueOf(j2), (List) bcoboemnl6.getValue());
                                        break;
                                    }
                                }
                                break;
                            default:
                                String str2 = mnRVUi2.f6rOkeW;
                                NwW454 nwW4542 = (NwW454) obj;
                                GXIrryl0 gXIrryl02 = (GXIrryl0) obj2;
                                nwW4542.getClass();
                                nwW4542.f6rOkeW();
                                float f4 = TimelineKeyframeEngine.f6rOkeW;
                                Iterator it2 = ((List) bcoboemnl9.getValue()).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Object next2 = it2.next();
                                        j = 100;
                                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) next2).f6rOkeW, str2)) {
                                            obj3 = next2;
                                        }
                                    } else {
                                        j = 100;
                                    }
                                }
                                MnRVUi mnRVUi4 = (MnRVUi) obj3;
                                if (mnRVUi4 != null) {
                                    long j4 = mnRVUi4.ul9uLJUM;
                                    if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                                        bcoboemnl8.setValue(Float.valueOf(((Float.intBitsToFloat((int) (gXIrryl02.f6rOkeW >> 32)) / f2) * 1000.0f) + ((Number) bcoboemnl8.getValue()).floatValue()));
                                    }
                                    float floatValue2 = ((Number) bcoboemnl8.getValue()).floatValue();
                                    float f5 = j4 + j;
                                    if (floatValue2 < f5) {
                                        floatValue2 = f5;
                                    }
                                    bcoboemnl8.setValue(Float.valueOf(floatValue2));
                                    long nccOKIk2y2 = TimelineKeyframeEngine.nccOKIk2y(((Number) bcoboemnl8.getValue()).floatValue(), i6);
                                    if (nccOKIk2y2 != mnRVUi4.l844Z) {
                                        ((vcdmTr) bcoboemnl7.getValue()).l844Z(str2, Long.valueOf(j4), Long.valueOf(nccOKIk2y2), (List) bcoboemnl6.getValue());
                                        break;
                                    }
                                }
                                break;
                        }
                        return rHta768t2;
                    }
                }, skjdi, 6);
                return pCMOplmOO == chvqd ? pCMOplmOO : rHta768t;
            default:
                final int i5 = 1;
                final MnRVUi mnRVUi2 = this.whjgU;
                final bcOBOeMNL bcoboemnl6 = this.ezDzCv6;
                final bcOBOeMNL bcoboemnl7 = this.ul9uLJUM;
                final bcOBOeMNL bcoboemnl8 = this.l844Z;
                final bcOBOeMNL bcoboemnl9 = this.UgSSdblux;
                dLG4I dlg4i2 = new dLG4I() { // from class: UrdGbj
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj) {
                        List list;
                        List list2;
                        int i32 = i5;
                        RHta768t rHta768t2 = RHta768t.f6rOkeW;
                        Object obj2 = null;
                        bcOBOeMNL bcoboemnl52 = bcoboemnl9;
                        bcOBOeMNL bcoboemnl62 = bcoboemnl8;
                        bcOBOeMNL bcoboemnl72 = bcoboemnl7;
                        bcOBOeMNL bcoboemnl82 = bcoboemnl6;
                        MnRVUi mnRVUi22 = mnRVUi2;
                        switch (i32) {
                            case 0:
                                String str = mnRVUi22.f6rOkeW;
                                float f2 = TimelineKeyframeEngine.f6rOkeW;
                                Map map = (Map) ((Map) bcoboemnl82.getValue()).get("time:remap");
                                bcoboemnl72.setValue((map == null || (list = (List) map.get(str)) == null) ? null : BVWVeKmIb.ChGta(list));
                                Iterator it = ((List) bcoboemnl62.getValue()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) next).f6rOkeW, str)) {
                                            obj2 = next;
                                        }
                                    }
                                }
                                MnRVUi mnRVUi3 = (MnRVUi) obj2;
                                if (mnRVUi3 != null) {
                                    mnRVUi22 = mnRVUi3;
                                }
                                bcoboemnl52.setValue(Float.valueOf(mnRVUi22.ul9uLJUM));
                                break;
                            default:
                                String str2 = mnRVUi22.f6rOkeW;
                                float f22 = TimelineKeyframeEngine.f6rOkeW;
                                Map map2 = (Map) ((Map) bcoboemnl82.getValue()).get("time:remap");
                                bcoboemnl72.setValue((map2 == null || (list2 = (List) map2.get(str2)) == null) ? null : BVWVeKmIb.ChGta(list2));
                                Iterator it2 = ((List) bcoboemnl62.getValue()).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Object next2 = it2.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) next2).f6rOkeW, str2)) {
                                            obj2 = next2;
                                        }
                                    }
                                }
                                MnRVUi mnRVUi4 = (MnRVUi) obj2;
                                if (mnRVUi4 != null) {
                                    mnRVUi22 = mnRVUi4;
                                }
                                bcoboemnl52.setValue(Float.valueOf(mnRVUi22.l844Z));
                                break;
                        }
                        return rHta768t2;
                    }
                };
                final int i6 = 1;
                final float f2 = this.HFMOOd6dn;
                final int i7 = this.pCMOplmOO;
                final bcOBOeMNL bcoboemnl10 = this.ADIKda;
                Object pCMOplmOO2 = StY3WZPBH.pCMOplmOO(xNqlM46, dlg4i2, null, null, new HZG6iE9() { // from class: URiQ6wb
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj, Object obj2) {
                        long j;
                        int UI_i52 = i6;
                        Object obj3 = null;
                        RHta768t rHta768t2 = RHta768t.f6rOkeW;
                        bcOBOeMNL bcoboemnl62 = bcoboemnl7;
                        bcOBOeMNL bcoboemnl72 = bcoboemnl10;
                        int i62 = i7;
                        bcOBOeMNL bcoboemnl82 = bcoboemnl9;
                        bcOBOeMNL bcoboemnl92 = bcoboemnl8;
                        MnRVUi mnRVUi22 = mnRVUi2;
                        float f22 = f2;
                        switch (UI_i52) {
                            case 0:
                                String str = mnRVUi22.f6rOkeW;
                                NwW454 nwW454 = (NwW454) obj;
                                GXIrryl0 gXIrryl0 = (GXIrryl0) obj2;
                                nwW454.getClass();
                                nwW454.f6rOkeW();
                                float f3 = TimelineKeyframeEngine.f6rOkeW;
                                Iterator it = ((List) bcoboemnl92.getValue()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) next).f6rOkeW, str)) {
                                            obj3 = next;
                                        }
                                    }
                                }
                                MnRVUi mnRVUi3 = (MnRVUi) obj3;
                                if (mnRVUi3 != null) {
                                    long j2 = mnRVUi3.l844Z;
                                    if (f22 > TimelineKeyframeEngine.ezDzCv6) {
                                        bcoboemnl82.setValue(Float.valueOf(((Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)) / f22) * 1000.0f) + ((Number) bcoboemnl82.getValue()).floatValue()));
                                    }
                                    float floatValue = ((Number) bcoboemnl82.getValue()).floatValue();
                                    long j3 = j2 - 100;
                                    if (j3 < 0) {
                                        j3 = 0;
                                    }
                                    bcoboemnl82.setValue(Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(floatValue, TimelineKeyframeEngine.ezDzCv6, j3)));
                                    long nccOKIk2y = TimelineKeyframeEngine.nccOKIk2y(((Number) bcoboemnl82.getValue()).floatValue(), i62);
                                    if (nccOKIk2y != mnRVUi3.ul9uLJUM) {
                                        ((vcdmTr) bcoboemnl72.getValue()).l844Z(str, Long.valueOf(nccOKIk2y), Long.valueOf(j2), (List) bcoboemnl62.getValue());
                                        break;
                                    }
                                }
                                break;
                            default:
                                String str2 = mnRVUi22.f6rOkeW;
                                NwW454 nwW4542 = (NwW454) obj;
                                GXIrryl0 gXIrryl02 = (GXIrryl0) obj2;
                                nwW4542.getClass();
                                nwW4542.f6rOkeW();
                                float f4 = TimelineKeyframeEngine.f6rOkeW;
                                Iterator it2 = ((List) bcoboemnl92.getValue()).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        Object next2 = it2.next();
                                        j = 100;
                                        if (EffectDef_kpF3wsvz.efpUr(((MnRVUi) next2).f6rOkeW, str2)) {
                                            obj3 = next2;
                                        }
                                    } else {
                                        j = 100;
                                    }
                                }
                                MnRVUi mnRVUi4 = (MnRVUi) obj3;
                                if (mnRVUi4 != null) {
                                    long j4 = mnRVUi4.ul9uLJUM;
                                    if (f22 > TimelineKeyframeEngine.ezDzCv6) {
                                        bcoboemnl82.setValue(Float.valueOf(((Float.intBitsToFloat((int) (gXIrryl02.f6rOkeW >> 32)) / f22) * 1000.0f) + ((Number) bcoboemnl82.getValue()).floatValue()));
                                    }
                                    float floatValue2 = ((Number) bcoboemnl82.getValue()).floatValue();
                                    float f5 = j4 + j;
                                    if (floatValue2 < f5) {
                                        floatValue2 = f5;
                                    }
                                    bcoboemnl82.setValue(Float.valueOf(floatValue2));
                                    long nccOKIk2y2 = TimelineKeyframeEngine.nccOKIk2y(((Number) bcoboemnl82.getValue()).floatValue(), i62);
                                    if (nccOKIk2y2 != mnRVUi4.l844Z) {
                                        ((vcdmTr) bcoboemnl72.getValue()).l844Z(str2, Long.valueOf(j4), Long.valueOf(nccOKIk2y2), (List) bcoboemnl62.getValue());
                                        break;
                                    }
                                }
                                break;
                        }
                        return rHta768t2;
                    }
                }, skjdi, 6);
                return pCMOplmOO2 == chvqd ? pCMOplmOO2 : rHta768t;
        }
    }
}
