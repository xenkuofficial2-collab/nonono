package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class WobqwqKj implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda = 2;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ long LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ WobqwqKj(String str, xIoW1C xiow1c, de0C1i de0c1i, de0C1i de0c1i2, de0C1i de0c1i3, NVU1I76T nvu1i76t, BiWD0 biWD0, long j, t5tKsKVF0 t5tkskvf0) {
        this.AAWjF6fH = str;
        this.K9OlLG = xiow1c;
        this.ETXmI = de0c1i;
        this.VqSO4Lt = de0c1i2;
        this.qLct9R1Ik = de0c1i3;
        this.QVd7WzeM = nvu1i76t;
        this.yzolvGg = biWD0;
        this.LyrUgTu = j;
        this.wZgCypW = t5tkskvf0;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0150  */
    @Override // defpackage.HZG6iE9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        m9fuUr m9fuur;
        String str;
        long j;
        Timeline_DK9QFO dk9qfo;
        de0C1i de0c1i;
        long j2;
        String str2;
        float f;
        boolean Ads_z;
        int size;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.yzolvGg;
        Object obj5 = this.QVd7WzeM;
        Object obj6 = this.qLct9R1Ik;
        Object obj7 = this.VqSO4Lt;
        Object obj8 = this.ETXmI;
        Object obj9 = this.K9OlLG;
        switch (i) {
            case 0:
                xIoW1C xiow1c = (xIoW1C) obj9;
                de0C1i de0c1i2 = (de0C1i) obj7;
                de0C1i de0c1i3 = (de0C1i) obj6;
                NVU1I76T nvu1i76t = (NVU1I76T) obj5;
                BiWD0 biWD0 = (BiWD0) obj4;
                t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) obj3;
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                Map map = (Map) ((de0C1i) obj8).getValue();
                String str3 = this.AAWjF6fH;
                wrznDVW wrzndvw = (wrznDVW) map.get(str3);
                if (wrzndvw != null && (m9fuur = (m9fuUr) ((Map) de0c1i2.getValue()).get(str3)) != null) {
                    k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
                    float whjgU = f6rOkeW.whjgU();
                    float f6rOkeW2 = f6rOkeW.f6rOkeW();
                    if (whjgU > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW2 > TimelineKeyframeEngine.ezDzCv6) {
                        float f2 = m9fuur.HFMOOd6dn;
                        float f3 = m9fuur.pCMOplmOO;
                        float f4 = m9fuur.ezDzCv6;
                        float f5 = m9fuur.ul9uLJUM;
                        float f6 = xiow1c.f6rOkeW;
                        float UI_f7 = xiow1c.whjgU;
                        float f8 = f2 * whjgU;
                        float Ads_f9 = m9fuur.f6rOkeW + f8;
                        float f10 = f3 * f6rOkeW2;
                        float f11 = m9fuur.whjgU + f10;
                        if (num != null) {
                            int intValue = num.intValue();
                            Ads_f9 = intValue < 0 ? (f4 * f8) + ((-f6) / 2.0f) : intValue > 0 ? (f6 / 2.0f) - (((1.0f - f2) * whjgU) * f4) : (f2 - 0.5f) * whjgU * f4;
                        }
                        if (num2 != null) {
                            int intValue2 = num2.intValue();
                            f11 = intValue2 < 0 ? (f5 * f10) + ((-UI_f7) / 2.0f) : intValue2 > 0 ? (UI_f7 / 2.0f) - (((1.0f - f3) * f6rOkeW2) * f5) : (f3 - 0.5f) * f6rOkeW2 * f5;
                        }
                        gxyqcTMAJ YaynioL8 = Timeline_G5BExk.YaynioL8(de0c1i3, de0c1i2, str3);
                        DataModel_yluye f6rOkeW3 = YaynioL8 != null ? YaynioL8.f6rOkeW(Ads_f9, f11) : new DataModel_yluye(Float.valueOf(Ads_f9), Float.valueOf(f11));
                        float floatValue = ((Number) f6rOkeW3.ADIKda).floatValue();
                        float floatValue2 = ((Number) f6rOkeW3.AAWjF6fH).floatValue();
                        long j3 = this.LyrUgTu;
                        if (num != null) {
                            str = str3;
                            j = j3;
                            Timeline_G5BExk.WNWt17i(nvu1i76t, biWD0, j, t5tkskvf0, str, PiPCnBQ.POSITION_X, floatValue - f8);
                        } else {
                            str = str3;
                            j = j3;
                        }
                        if (num2 != null) {
                            Timeline_G5BExk.WNWt17i(nvu1i76t, biWD0, j, t5tkskvf0, str, PiPCnBQ.POSITION_Y, floatValue2 - f10);
                        }
                    }
                }
                return rHta768t;
            case 1:
                r6tv99dhV r6tv99dhv = (r6tv99dhV) obj7;
                NVU1I76T nvu1i76t2 = (NVU1I76T) obj5;
                Timeline_DK9QFO dk9qfo2 = (Timeline_DK9QFO) obj6;
                de0C1i de0c1i4 = (de0C1i) obj8;
                BiWD0 biWD02 = (BiWD0) obj4;
                t5tKsKVF0 t5tkskvf02 = (t5tKsKVF0) obj3;
                float floatValue3 = ((Float) obj).floatValue();
                float floatValue4 = ((Float) obj2).floatValue();
                DataModel_aPtHE apthe = new DataModel_aPtHE();
                DataModel_aPtHE apthe2 = new DataModel_aPtHE();
                px9QktK px9qktk = new px9QktK(apthe, floatValue3, apthe2, floatValue4);
                String str4 = this.AAWjF6fH;
                Timeline_G5BExk.VyNX2((DataModel_ku1nCC8J) obj9, str4, px9qktk);
                float f12 = apthe.ADIKda;
                long j4 = this.LyrUgTu;
                if (f12 == TimelineKeyframeEngine.ezDzCv6) {
                    str2 = str4;
                    j2 = j4;
                    dk9qfo = dk9qfo2;
                    de0c1i = de0c1i4;
                } else {
                    float rj2oTU = Timeline_G5BExk.rj2oTU(r6tv99dhv, nvu1i76t2, dk9qfo2, de0c1i4, str4, PiPCnBQ.ANCHOR_X);
                    PiPCnBQ piPCnBQ = PiPCnBQ.POSITION_X;
                    dk9qfo = dk9qfo2;
                    de0c1i = de0c1i4;
                    Timeline_G5BExk.WNWt17i(nvu1i76t2, biWD02, j4, t5tkskvf02, str4, piPCnBQ, Timeline_G5BExk.rj2oTU(r6tv99dhv, nvu1i76t2, dk9qfo2, de0c1i4, str4, piPCnBQ) - (rj2oTU * apthe.ADIKda));
                    j2 = j4;
                    str2 = str4;
                }
                if (apthe2.ADIKda != TimelineKeyframeEngine.ezDzCv6) {
                    Timeline_DK9QFO dk9qfo3 = dk9qfo;
                    de0C1i de0c1i5 = de0c1i;
                    float rj2oTU2 = Timeline_G5BExk.rj2oTU(r6tv99dhv, nvu1i76t2, dk9qfo3, de0c1i5, str2, PiPCnBQ.ANCHOR_Y);
                    PiPCnBQ piPCnBQ2 = PiPCnBQ.POSITION_Y;
                    Timeline_G5BExk.WNWt17i(nvu1i76t2, biWD02, j2, t5tkskvf02, str2, piPCnBQ2, Timeline_G5BExk.rj2oTU(r6tv99dhv, nvu1i76t2, dk9qfo3, de0c1i5, str2, piPCnBQ2) - (rj2oTU2 * apthe2.ADIKda));
                }
                return rHta768t;
            default:
                ArrayList arrayList = (ArrayList) obj9;
                Context context = (Context) obj8;
                igZqu igzqu = (igZqu) obj7;
                dLG4I dlg4i = (dLG4I) obj6;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj5;
                dLG4I dlg4i2 = (dLG4I) obj4;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj3;
                uhcXuDzt0 uhcxudzt0 = (uhcXuDzt0) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                uhcxudzt0.getClass();
                long j5 = this.LyrUgTu;
                String str5 = this.AAWjF6fH;
                LinkedHashMap O6GpiiET = EffectDef_mkhcLAB.O6GpiiET(j5, str5, arrayList);
                Map map2 = uhcxudzt0.ezDzCv6;
                LinkedHashMap VqSO4Lt = AudioDecodeAAC_Merged.VqSO4Lt(O6GpiiET);
                if (booleanValue) {
                    f = TimelineKeyframeEngine.ezDzCv6;
                } else {
                    Iterator it = new yLL1s(1, 12, 1).iterator();
                    f = TimelineKeyframeEngine.ezDzCv6;
                    while (true) {
                        vga4y9f vga4y9fVar = (vga4y9f) it;
                        if (vga4y9fVar.QVd7WzeM) {
                            AudioDecodeAAC_Merged.K9OlLG(vga4y9fVar.nextInt(), VqSO4Lt);
                        }
                    }
                }
                LinkedHashMap VqSO4Lt2 = AudioDecodeAAC_Merged.VqSO4Lt(map2);
                yLL1s yll1s = new yLL1s(1, 12, 1);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = yll1s.iterator();
                while (true) {
                    vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                    RHta768t rHta768t2 = rHta768t;
                    if (!vga4y9fVar2.QVd7WzeM) {
                        Object obj10 = igzqu;
                        int size2 = arrayList2.size();
                        Integer num3 = null;
                        int i2 = 0;
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj11 = arrayList2.get(i3);
                            i3++;
                            int intValue3 = ((Number) obj11).intValue();
                            Integer O6GpiiET2 = AudioDecodeAAC_Merged.O6GpiiET(VqSO4Lt);
                            if (O6GpiiET2 == null) {
                                Ads_z = booleanValue;
                                size = arrayList2.size();
                                Uj7c5p uj7c5p = Uj7c5p.AAWjF6fH;
                                if (Ads_z || i2 != 0) {
                                    dlg4i.invoke(new uhcXuDzt0("flare_edit", "Flare edit", VqSO4Lt));
                                    bcoboemnl.setValue(num3);
                                    if (num3 != null) {
                                        EffectDef_mkhcLAB.rGxYDgGQl(num3.intValue(), dlg4i2, bcoboemnl, str5, arrayList);
                                    }
                                    if (Ads_z) {
                                        bcoboemnl2.setValue(uj7c5p);
                                    }
                                    if (i2 < size) {
                                        UI_exqX7Ra.whjgU(context, (String) ((dLG4I) obj10).invoke("Flare Net_is full (12 objects)"), false);
                                    }
                                } else {
                                    UI_exqX7Ra.whjgU(context, (String) ((dLG4I) obj10).invoke("Flare Net_is full (12 objects)"), false);
                                }
                                if (!Ads_z) {
                                    bcoboemnl2.setValue(uj7c5p);
                                }
                                return rHta768t2;
                            }
                            int i4 = size2;
                            int intValue4 = O6GpiiET2.intValue();
                            for (String str6 : sLWuc.whjgU) {
                                boolean z2 = booleanValue;
                                VqSO4Lt.put(sLWuc.ezDzCv6(intValue4, str6), P70L5.EdgpIq(sLWuc.ezDzCv6(intValue3, str6), VqSO4Lt2));
                                booleanValue = z2;
                                arrayList2 = arrayList2;
                            }
                            boolean z3 = booleanValue;
                            ArrayList arrayList3 = arrayList2;
                            if (num3 == null) {
                                num3 = O6GpiiET2;
                            }
                            i2++;
                            size2 = i4;
                            booleanValue = z3;
                            arrayList2 = arrayList3;
                        }
                        Ads_z = booleanValue;
                        size = arrayList2.size();
                        Uj7c5p uj7c5p2 = Uj7c5p.AAWjF6fH;
                        if (Ads_z) {
                        }
                        dlg4i.invoke(new uhcXuDzt0("flare_edit", "Flare edit", VqSO4Lt));
                        bcoboemnl.setValue(num3);
                        if (num3 != null) {
                        }
                        if (Ads_z) {
                        }
                        if (i2 < size) {
                        }
                        if (!Ads_z) {
                        }
                        return rHta768t2;
                    }
                    Object next = vga4y9fVar2.next();
                    igZqu igzqu2 = igzqu;
                    Float f13 = (Float) map2.get(sLWuc.ezDzCv6(((Number) next).intValue(), "Type"));
                    if (ModelVideoImportPipeline.JYycKj(f13 != null ? f13.floatValue() : f) != 0) {
                        arrayList2.add(next);
                    }
                    rHta768t = rHta768t2;
                    igzqu = igzqu2;
                }
        }
    }

    public /* synthetic */ WobqwqKj(String str, DataModel_ku1nCC8J ku1ncc8j, r6tv99dhV r6tv99dhv, NVU1I76T nvu1i76t, Timeline_DK9QFO dk9qfo, de0C1i de0c1i, BiWD0 biWD0, long j, t5tKsKVF0 t5tkskvf0) {
        this.AAWjF6fH = str;
        this.K9OlLG = ku1ncc8j;
        this.VqSO4Lt = r6tv99dhv;
        this.QVd7WzeM = nvu1i76t;
        this.qLct9R1Ik = dk9qfo;
        this.ETXmI = de0c1i;
        this.yzolvGg = biWD0;
        this.LyrUgTu = j;
        this.wZgCypW = t5tkskvf0;
    }

    public /* synthetic */ WobqwqKj(String str, ArrayList arrayList, long j, Context context, igZqu igzqu, dLG4I dlg4i, bcOBOeMNL bcoboemnl, dLG4I dlg4i2, bcOBOeMNL bcoboemnl2) {
        this.AAWjF6fH = str;
        this.K9OlLG = arrayList;
        this.LyrUgTu = j;
        this.ETXmI = context;
        this.VqSO4Lt = igzqu;
        this.qLct9R1Ik = dlg4i;
        this.QVd7WzeM = bcoboemnl;
        this.yzolvGg = dlg4i2;
        this.wZgCypW = bcoboemnl2;
    }
}
