package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class Timeline_Kxp6kOP implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ Timeline_Kxp6kOP(long j, BiWD0 biWD0, wrznDVW wrzndvw, DataModel_ku1nCC8J ku1ncc8j, String str, List list) {
        this.ADIKda = 3;
        this.AAWjF6fH = wrzndvw;
        this.QVd7WzeM = list;
        this.yzolvGg = biWD0;
        this.LyrUgTu = str;
        this.ETXmI = j;
        this.wZgCypW = ku1ncc8j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0143, code lost:
    
        if (java.lang.Math.abs(r4) <= Float.MAX_VALUE) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v2, types: [BiWD0] */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        RHta768t rHta768t;
        float f;
        ArrayList arrayList;
        int i = this.ADIKda;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        Object obj2 = this.wZgCypW;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.yzolvGg;
        Object obj5 = this.QVd7WzeM;
        Object obj6 = this.AAWjF6fH;
        switch (i) {
            case 0:
                Timeline_G5BExk.nEZWLFa((rTBE8GKt) obj6, (NVU1I76T) obj5, this.ETXmI, (DataModel_cC6426) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, ((Long) obj).longValue());
                return rHta768t2;
            case 1:
                Timeline_G5BExk.nEZWLFa((rTBE8GKt) obj6, (NVU1I76T) obj5, this.ETXmI, (DataModel_cC6426) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, ((Long) obj).longValue());
                return rHta768t2;
            case 2:
                Timeline_G5BExk.nEZWLFa((rTBE8GKt) obj6, (NVU1I76T) obj5, this.ETXmI, (DataModel_cC6426) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, ((Long) obj).longValue());
                return rHta768t2;
            default:
                wrznDVW wrzndvw = (wrznDVW) obj6;
                List list = (List) obj5;
                ?? r9 = (BiWD0) obj4;
                String str = (String) obj3;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj2;
                float floatValue = ((Float) obj).floatValue();
                if (wrzndvw == null) {
                    return rHta768t2;
                }
                boolean isEmpty = list.isEmpty();
                long j = this.ETXmI;
                ?? UI_r6 = list;
                if (isEmpty) {
                    UI_r6 = EffectDef_s4NUsDJA4.ADIKda(wrzndvw, j);
                }
                if (EffectDef_s4NUsDJA4.K9OlLG(wrzndvw) != null) {
                    if (UI_r6.size() >= 2) {
                        float LyrUgTu = EffectDef_s4NUsDJA4.LyrUgTu(UI_r6);
                        if (LyrUgTu > TimelineKeyframeEngine.ezDzCv6) {
                            float j8bBm6Bc = LyrUgTu / EffectDef_p54LN8d.j8bBm6Bc(floatValue, 0.1f, 10.0f);
                            long j2 = ((AXn6vn2N) BVWVeKmIb.K54fJgGL(UI_r6)).AAWjF6fH;
                            long j3 = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(UI_r6)).AAWjF6fH - j2;
                            if (j3 > 0) {
                                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(UI_r6, 10));
                                Iterator it = UI_r6.iterator();
                                while (it.hasNext()) {
                                    RHta768t rHta768t3 = rHta768t2;
                                    double d = j3;
                                    arrayList2.add(AXn6vn2N.f6rOkeW((AXn6vn2N) it.next(), null, Math.round(((r15.AAWjF6fH - j2) / d) * d * j8bBm6Bc) + j2, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, null, null, null, null, 2045));
                                    it = it;
                                    rHta768t2 = rHta768t3;
                                }
                                rHta768t = rHta768t2;
                                HashSet hashSet = new HashSet();
                                UI_r6 = new ArrayList();
                                int size = arrayList2.size();
                                int i2 = 0;
                                while (i2 < size) {
                                    Object obj7 = arrayList2.get(i2);
                                    i2++;
                                    if (hashSet.add(Long.valueOf(((AXn6vn2N) obj7).AAWjF6fH))) {
                                        UI_r6.add(obj7);
                                    }
                                }
                            }
                        }
                    }
                    rHta768t = rHta768t2;
                } else {
                    rHta768t = rHta768t2;
                    if (UI_r6.size() >= 2) {
                        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(floatValue, 0.1f, 10.0f);
                        AXn6vn2N aXn6vn2N = (AXn6vn2N) BVWVeKmIb.K54fJgGL(UI_r6);
                        if (UI_r6.size() >= 2) {
                            float f2 = ((AXn6vn2N) BVWVeKmIb.Kw4VCW3(UI_r6)).AAWjF6fH - ((AXn6vn2N) BVWVeKmIb.K54fJgGL(UI_r6)).AAWjF6fH;
                            if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                                f = (((AXn6vn2N) BVWVeKmIb.Kw4VCW3(UI_r6)).QVd7WzeM - ((AXn6vn2N) BVWVeKmIb.K54fJgGL(UI_r6)).QVd7WzeM) / f2;
                                break;
                            }
                        }
                        f = 1.0f;
                        if (Math.abs(f) < 1.0E-6f) {
                            arrayList = new ArrayList(vughN.nRQYckxJL(UI_r6, 10));
                            Iterator it2 = UI_r6.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(AXn6vn2N.f6rOkeW((AXn6vn2N) it2.next(), null, 0L, ((r13.AAWjF6fH - aXn6vn2N.AAWjF6fH) * j8bBm6Bc2) + aXn6vn2N.QVd7WzeM, null, null, null, 0, null, null, null, null, 2043));
                            }
                        } else {
                            float abs = j8bBm6Bc2 / Math.abs(f);
                            arrayList = new ArrayList(vughN.nRQYckxJL(UI_r6, 10));
                            for (AXn6vn2N aXn6vn2N2 : UI_r6) {
                                float f3 = aXn6vn2N.QVd7WzeM;
                                arrayList.add(AXn6vn2N.f6rOkeW(aXn6vn2N2, null, 0L, v9PYFr2V.whjgU(aXn6vn2N2.QVd7WzeM, f3, abs, f3), null, null, null, 0, null, null, null, null, 2043));
                            }
                        }
                        UI_r6 = arrayList;
                    }
                }
                r9.UgSSdblux(str, "time:remap", UI_r6);
                Timeline_G5BExk.IeSHm(ku1ncc8j, r9, j, str, true);
                return rHta768t;
        }
    }

    public /* synthetic */ Timeline_Kxp6kOP(int i, long j, NVU1I76T nvu1i76t, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, DataModel_cC6426 cc6426, rTBE8GKt rtbe8gkt) {
        this.ADIKda = i;
        this.AAWjF6fH = rtbe8gkt;
        this.QVd7WzeM = nvu1i76t;
        this.ETXmI = j;
        this.yzolvGg = cc6426;
        this.LyrUgTu = bcoboemnl;
        this.wZgCypW = bcoboemnl2;
    }
}
