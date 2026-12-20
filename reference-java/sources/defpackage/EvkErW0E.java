package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class EvkErW0E implements OeH2scV0n {
    public final /* synthetic */ wrznDVW AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Context ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ HZG6iE9 LyrUgTu;
    public final /* synthetic */ DataModel_ku1nCC8J QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object rj2oTU;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ long yzolvGg;

    public /* synthetic */ EvkErW0E(long j, umLoksz umloksz, NVU1I76T nvu1i76t, HZG6iE9 hZG6iE9, wrznDVW wrzndvw, l7wYZH l7wyzh, AssetMgmt_Yu0bm yu0bm, DataModel_ku1nCC8J ku1ncc8j, Context context, String str) {
        this.AAWjF6fH = wrzndvw;
        this.wZgCypW = l7wyzh;
        this.K9OlLG = nvu1i76t;
        this.yzolvGg = j;
        this.LyrUgTu = hZG6iE9;
        this.VqSO4Lt = yu0bm;
        this.qLct9R1Ik = str;
        this.ETXmI = context;
        this.rj2oTU = umloksz;
        this.QVd7WzeM = ku1ncc8j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02f4  */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.util.List] */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        B8naNB b8naNB;
        Object obj;
        String str;
        Object obj2;
        int i;
        Iterator it;
        List list;
        RjEJB rjEJB;
        int i2 = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.rj2oTU;
        Object obj4 = this.qLct9R1Ik;
        Object obj5 = this.VqSO4Lt;
        Object obj6 = this.K9OlLG;
        Object obj7 = this.wZgCypW;
        wrznDVW wrzndvw = this.AAWjF6fH;
        switch (i2) {
            case 0:
                l7wYZH l7wyzh = (l7wYZH) obj7;
                AssetMgmt_Yu0bm yu0bm = (AssetMgmt_Yu0bm) obj5;
                String str2 = (String) obj4;
                umLoksz umloksz = (umLoksz) obj3;
                long j = this.yzolvGg;
                HZG6iE9 hZG6iE9 = this.LyrUgTu;
                Long b8aw51l = Timeline_G5BExk.b8aw51l((NVU1I76T) obj6, j, hZG6iE9, wrzndvw);
                if (l7wyzh != null) {
                    l7wYZH l7wyzh2 = (!l7wyzh.ul9uLJUM() || b8aw51l == null) ? null : l7wyzh;
                    if (l7wyzh2 != null) {
                        Graphics_VfGLH9F H1QG77gck = Timeline_G5BExk.H1QG77gck(this.ETXmI, umloksz, this.QVd7WzeM, j, hZG6iE9);
                        String str3 = l7wyzh2.f6rOkeW;
                        b8aw51l.getClass();
                        long longValue = b8aw51l.longValue();
                        yu0bm.getClass();
                        str3.getClass();
                        yu0bm.ADIKda(str2, str3);
                        yu0bm.AAWjF6fH(H1QG77gck, str2, str3, new AaO1kxJQn(yu0bm, H1QG77gck, str2, str3, longValue, null));
                        break;
                    }
                }
                break;
            default:
                jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) obj7;
                xIoW1C xiow1c = (xIoW1C) obj6;
                clnTCv2M clntcv2m = (clnTCv2M) obj5;
                BiWD0 biWD0 = (BiWD0) obj4;
                t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) obj3;
                String str4 = wrzndvw.f6rOkeW;
                U1246QOy6 u1246QOy6 = (U1246QOy6) jal4kp1rj.get(str4);
                if (u1246QOy6 != null && (b8naNB = u1246QOy6.yzolvGg) != null) {
                    DataModel_ku1nCC8J ku1ncc8j = this.QVd7WzeM;
                    ListIterator listIterator = ku1ncc8j.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                        if (l3yuamda6.hasNext()) {
                            obj = l3yuamda6.next();
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, str4)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    wrznDVW wrzndvw2 = (wrznDVW) obj;
                    if (wrzndvw2 != null && (str = u1246QOy6.whjgU) != null) {
                        if (!ku1ncc8j.isEmpty()) {
                            ListIterator listIterator2 = ku1ncc8j.listIterator();
                            while (true) {
                                l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                if (l3yuamda62.hasNext()) {
                                    wrznDVW wrzndvw3 = (wrznDVW) l3yuamda62.next();
                                    if (EffectDef_kpF3wsvz.efpUr(wrzndvw3.f6rOkeW, str)) {
                                        DataModel_eQlr9C eqlr9c = pE6DD.f6rOkeW;
                                        if (wrzndvw3.ul9uLJUM instanceof Qcmk62) {
                                        }
                                    }
                                }
                            }
                        }
                        str = null;
                        if (str != null) {
                            ListIterator listIterator3 = ku1ncc8j.listIterator();
                            while (true) {
                                l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                                if (l3yuamda63.hasNext()) {
                                    obj2 = l3yuamda63.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str)) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            wrznDVW wrzndvw4 = (wrznDVW) obj2;
                            BR5hKZl9 bR5hKZl9 = wrzndvw4 != null ? wrzndvw4.ul9uLJUM : null;
                            Qcmk62 qcmk62 = bR5hKZl9 instanceof Qcmk62 ? (Qcmk62) bR5hKZl9 : null;
                            float f = qcmk62 != null ? qcmk62.f6rOkeW : 1.0f;
                            B8naNB nccOKIk2y = Timeline_G5BExk.nccOKIk2y(this.yzolvGg, xiow1c, this.LyrUgTu, wrzndvw2);
                            ArrayList owLafKR = Timeline_G5BExk.owLafKR(biWD0, t5tkskvf0, str);
                            float f2 = f;
                            ArrayList rj2oTU = EffectDef_lr.rj2oTU(b8naNB.f6rOkeW, b8naNB.whjgU, b8naNB.ezDzCv6);
                            ArrayList arrayList = b8naNB.ul9uLJUM;
                            ArrayList rj2oTU2 = EffectDef_lr.rj2oTU(nccOKIk2y.f6rOkeW, nccOKIk2y.whjgU, nccOKIk2y.ezDzCv6);
                            ArrayList arrayList2 = nccOKIk2y.ul9uLJUM;
                            float f3 = xiow1c.whjgU;
                            boolean isEmpty = owLafKR.isEmpty();
                            ArrayList arrayList3 = owLafKR;
                            if (!isEmpty) {
                                arrayList3 = owLafKR;
                                if (!rj2oTU.isEmpty()) {
                                    arrayList3 = owLafKR;
                                    if (rj2oTU.size() == arrayList.size()) {
                                        List pKfbhz1 = BVWVeKmIb.pKfbhz1(owLafKR, new Z7Ehm3(9));
                                        yLL1s udFZ2CUi = oq9Xze3p.udFZ2CUi(rj2oTU);
                                        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(udFZ2CUi, 10));
                                        Iterator it2 = udFZ2CUi.iterator();
                                        while (true) {
                                            vga4y9f vga4y9fVar = (vga4y9f) it2;
                                            if (vga4y9fVar.QVd7WzeM) {
                                                int nextInt = vga4y9fVar.nextInt();
                                                Object obj8 = arrayList.get(nextInt);
                                                long longValue2 = ((Number) rj2oTU.get(nextInt)).longValue();
                                                ArrayList arrayList5 = rj2oTU;
                                                ArrayList arrayList6 = arrayList;
                                                if (longValue2 <= ((RjEJB) BVWVeKmIb.K54fJgGL(pKfbhz1)).f6rOkeW) {
                                                    rjEJB = (RjEJB) BVWVeKmIb.K54fJgGL(pKfbhz1);
                                                } else if (longValue2 >= ((RjEJB) BVWVeKmIb.Kw4VCW3(pKfbhz1)).f6rOkeW) {
                                                    rjEJB = (RjEJB) BVWVeKmIb.Kw4VCW3(pKfbhz1);
                                                } else {
                                                    Iterator it3 = pKfbhz1.iterator();
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            Iterator it4 = it3;
                                                            int i4 = i3;
                                                            if (((RjEJB) it3.next()).f6rOkeW > longValue2) {
                                                                i = i4;
                                                            } else {
                                                                i3 = i4 + 1;
                                                                it3 = it4;
                                                            }
                                                        } else {
                                                            i = -1;
                                                        }
                                                    }
                                                    if (i <= 0) {
                                                        i = 1;
                                                    }
                                                    RjEJB rjEJB2 = (RjEJB) pKfbhz1.get(i - 1);
                                                    RjEJB rjEJB3 = (RjEJB) pKfbhz1.get(i);
                                                    it = it2;
                                                    List list2 = pKfbhz1;
                                                    float f4 = rjEJB3.f6rOkeW == rjEJB2.f6rOkeW ? TimelineKeyframeEngine.ezDzCv6 : (longValue2 - UI_r6) / (UI_r6 - UI_r6);
                                                    list = list2;
                                                    rjEJB = new RjEJB(longValue2, EffectDef_lr.DeqBrqJkz(f4, rjEJB2.whjgU, rjEJB3.whjgU), EffectDef_lr.DeqBrqJkz(f4, rjEJB2.ezDzCv6, rjEJB3.ezDzCv6), EffectDef_lr.DeqBrqJkz(f4, rjEJB2.ul9uLJUM, rjEJB3.ul9uLJUM), EffectDef_lr.DeqBrqJkz(f4, rjEJB2.l844Z, rjEJB3.l844Z), EffectDef_lr.DeqBrqJkz(f4, rjEJB2.UgSSdblux, rjEJB3.UgSSdblux), EffectDef_lr.DeqBrqJkz(f4, rjEJB2.HFMOOd6dn, rjEJB3.HFMOOd6dn));
                                                    arrayList4.add(new DataModel_yluye(obj8, rjEJB));
                                                    rj2oTU = arrayList5;
                                                    arrayList = arrayList6;
                                                    it2 = it;
                                                    pKfbhz1 = list;
                                                }
                                                it = it2;
                                                list = pKfbhz1;
                                                arrayList4.add(new DataModel_yluye(obj8, rjEJB));
                                                rj2oTU = arrayList5;
                                                arrayList = arrayList6;
                                                it2 = it;
                                                pKfbhz1 = list;
                                            } else {
                                                List pKfbhz12 = BVWVeKmIb.pKfbhz1(arrayList4, new Z7Ehm3(10));
                                                ArrayList arrayList7 = new ArrayList(rj2oTU2.size());
                                                int size = rj2oTU2.size();
                                                int i5 = 0;
                                                while (i5 < size) {
                                                    Long l = (Long) BVWVeKmIb.rhcemTaC(arrayList2, i5);
                                                    if (l != null) {
                                                        long longValue3 = l.longValue();
                                                        int size2 = pKfbhz12.size() - 1;
                                                        ArrayList arrayList8 = arrayList2;
                                                        int i6 = 0;
                                                        while (i6 < size2) {
                                                            int i7 = size;
                                                            int Ads_i8 = (i6 + size2) / 2;
                                                            if (((Number) ((DataModel_yluye) pKfbhz12.get(Ads_i8)).ADIKda).longValue() < longValue3) {
                                                                i6 = Ads_i8 + 1;
                                                                size = i7;
                                                            } else {
                                                                size = i7;
                                                                size2 = Ads_i8;
                                                            }
                                                        }
                                                        int UI_i9 = size;
                                                        DataModel_yluye yluyeVar = (DataModel_yluye) pKfbhz12.get(i6);
                                                        DataModel_yluye yluyeVar2 = i6 > 0 ? (DataModel_yluye) pKfbhz12.get(i6 - 1) : yluyeVar;
                                                        RjEJB rjEJB4 = (RjEJB) (Math.abs(((Number) yluyeVar2.ADIKda).longValue() - longValue3) < Math.abs(((Number) yluyeVar.ADIKda).longValue() - longValue3) ? yluyeVar2.AAWjF6fH : yluyeVar.AAWjF6fH);
                                                        arrayList7.add(new RjEJB(((Number) rj2oTU2.get(i5)).longValue(), rjEJB4.whjgU, rjEJB4.ezDzCv6, rjEJB4.ul9uLJUM, rjEJB4.l844Z, rjEJB4.UgSSdblux, rjEJB4.HFMOOd6dn));
                                                        i5++;
                                                        arrayList2 = arrayList8;
                                                        pKfbhz12 = pKfbhz12;
                                                        size = UI_i9;
                                                    } else {
                                                        double tan = (f3 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
                                                        double d = f2 >= 0.001f ? f2 : 0.001f;
                                                        arrayList3 = EffectDef_r20.v1apS(0.1d / d, ((0.1d / (d * tan)) * 180.0d) / 3.141592653589793d, arrayList7);
                                                    }
                                                }
                                                double tan2 = (f3 / 2.0f) / ((float) Math.tan(Math.toRadians(20.0d)));
                                                double d2 = f2 >= 0.001f ? f2 : 0.001f;
                                                arrayList3 = EffectDef_r20.v1apS(0.1d / d2, ((0.1d / (d2 * tan2)) * 180.0d) / 3.141592653589793d, arrayList7);
                                            }
                                        }
                                    }
                                }
                            }
                            if (!arrayList3.isEmpty()) {
                                Timeline_G5BExk.l8D8scy7d(biWD0, t5tkskvf0, str, arrayList3);
                                jal4kp1rj.put(str4, U1246QOy6.f6rOkeW(u1246QOy6, null, null, null, nccOKIk2y, 4095));
                                UI_exqX7Ra.whjgU(this.ETXmI, clntcv2m.ShIIXdx(), false);
                                break;
                            }
                        }
                    }
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ EvkErW0E(wrznDVW wrzndvw, jAL4kp1Rj jal4kp1rj, DataModel_ku1nCC8J ku1ncc8j, xIoW1C xiow1c, Context context, clnTCv2M clntcv2m, long j, HZG6iE9 hZG6iE9, BiWD0 biWD0, t5tKsKVF0 t5tkskvf0) {
        this.AAWjF6fH = wrzndvw;
        this.wZgCypW = jal4kp1rj;
        this.QVd7WzeM = ku1ncc8j;
        this.K9OlLG = xiow1c;
        this.ETXmI = context;
        this.VqSO4Lt = clntcv2m;
        this.yzolvGg = j;
        this.LyrUgTu = hZG6iE9;
        this.qLct9R1Ik = biWD0;
        this.rj2oTU = t5tkskvf0;
    }
}
