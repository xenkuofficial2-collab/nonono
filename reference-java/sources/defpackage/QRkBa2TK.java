package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class QRkBa2TK implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ QRkBa2TK(XNqlM46 xNqlM46, long j, long j2, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        this.ADIKda = 2;
        this.ETXmI = xNqlM46;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
        this.yzolvGg = bcoboemnl;
        this.LyrUgTu = bcoboemnl2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x031d  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        float f;
        long j;
        long j2;
        Object next;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        char c = ' ';
        Object obj2 = this.LyrUgTu;
        Object obj3 = this.yzolvGg;
        Object obj4 = this.ETXmI;
        switch (i) {
            case 0:
                List list = (List) obj4;
                jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) obj3;
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                boolean efpUr = EffectDef_kpF3wsvz.efpUr(wrzndvw.f6rOkeW, (String) obj2);
                long j3 = this.AAWjF6fH;
                long j4 = this.QVd7WzeM;
                return Boolean.valueOf(efpUr ? pE6DD.wZgCypW(list, wrzndvw, j3, j4, null) : pE6DD.qLct9R1Ik(list, wrzndvw, jal4kp1rj) && pE6DD.wZgCypW(list, wrzndvw, j3, j4, null));
            case 1:
                EXaioM eXaioM = (EXaioM) obj4;
                dihi0xo dihi0xoVar = (dihi0xo) obj3;
                Long l = (Long) obj2;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                float f2 = 2.0f;
                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) - 2.0f;
                if (intBitsToFloat < 1.0f) {
                    intBitsToFloat = 1.0f;
                }
                float intBitsToFloat2 = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - (gH189hEdB.f6rOkeW() * 10.0f)) / 2.0f;
                GH189hEdB.IexGxNR(gH189hEdB, XcKdE5p6S.O6GpiiET, (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(r11) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                ArrayList krCyMP = vgE25n5N.krCyMP(new dihi0xo[]{eXaioM.UgSSdblux, dihi0xoVar});
                int size = krCyMP.size();
                int i2 = 0;
                while (true) {
                    long j5 = this.AAWjF6fH;
                    RHta768t rHta768t2 = rHta768t;
                    long j6 = this.QVd7WzeM;
                    if (i2 >= size) {
                        long j7 = j6;
                        float f3 = f2;
                        char c2 = c;
                        Long l2 = l;
                        long j8 = j5;
                        float f4 = intBitsToFloat;
                        List ul9uLJUM = eXaioM.ul9uLJUM();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : ul9uLJUM) {
                            long longValue = ((Number) obj5).longValue();
                            Long ezDzCv6 = eXaioM.ezDzCv6();
                            if (ezDzCv6 == null || longValue != ezDzCv6.longValue()) {
                                if (j8 <= longValue && longValue <= j7) {
                                    arrayList.add(obj5);
                                }
                            }
                        }
                        int i3 = 0;
                        for (int size2 = arrayList.size(); i3 < size2; size2 = size2) {
                            Object obj6 = arrayList.get(i3);
                            i3++;
                            long longValue2 = ((Number) obj6).longValue();
                            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.IexGxNR, (Float.floatToRawIntBits(BitmapEffectRenderer_Merged.ezDzCv6(EffectDef_r20, j8, j7, longValue2)) << c2) | (Float.floatToRawIntBits(intBitsToFloat2 - (gH189hEdB.f6rOkeW() * f3)) & 4294967295L), (Float.floatToRawIntBits(BitmapEffectRenderer_Merged.ezDzCv6(EffectDef_r20, j8, j7, longValue2)) << c2) | (Float.floatToRawIntBits((gH189hEdB.f6rOkeW() * f3) + intBitsToFloat2 + r11) & 4294967295L), gH189hEdB.f6rOkeW() * f3, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            arrayList = arrayList;
                            f4 = f4;
                            j8 = j8;
                            j7 = j7;
                        }
                        float f5 = f4;
                        long j9 = j8;
                        long j10 = j7;
                        Long ezDzCv62 = eXaioM.ezDzCv6();
                        if (ezDzCv62 != null) {
                            long longValue3 = ezDzCv62.longValue();
                            if (j9 > longValue3 || longValue3 > j10) {
                                ezDzCv62 = null;
                            }
                            if (ezDzCv62 != null) {
                                f = f5;
                                j = j9;
                                j2 = j10;
                                float ezDzCv63 = BitmapEffectRenderer_Merged.ezDzCv6(f, j, j2, ezDzCv62.longValue());
                                float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / f3;
                                float f6rOkeW = gH189hEdB.f6rOkeW() * 6.0f;
                                OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
                                f6rOkeW2.AAWjF6fH(ezDzCv63, intBitsToFloat3 - f6rOkeW);
                                f6rOkeW2.ADIKda(ezDzCv63 + f6rOkeW, intBitsToFloat3);
                                f6rOkeW2.ADIKda(ezDzCv63, intBitsToFloat3 + f6rOkeW);
                                f6rOkeW2.ADIKda(ezDzCv63 - f6rOkeW, intBitsToFloat3);
                                f6rOkeW2.UgSSdblux();
                                GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, XcKdE5p6S.wDcZsq, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                if (l2 != null) {
                                    long longValue4 = l2.longValue() * 1000;
                                    Long valueOf = (j > longValue4 || longValue4 > j2) ? null : Long.valueOf(longValue4);
                                    if (valueOf != null) {
                                        long longValue5 = valueOf.longValue();
                                        long j11 = XcKdE5p6S.IexGxNR;
                                        float ezDzCv64 = BitmapEffectRenderer_Merged.ezDzCv6(f, j, j2, longValue5);
                                        GH189hEdB.rGxYDgGQl(gH189hEdB, j11, (Float.floatToRawIntBits(gH189hEdB.f6rOkeW() * 3.0f) & 4294967295L) | (Float.floatToRawIntBits(ezDzCv64) << c2), (Float.floatToRawIntBits(BitmapEffectRenderer_Merged.ezDzCv6(f, j, j2, longValue5)) << c2) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - (gH189hEdB.f6rOkeW() * 3.0f)) & 4294967295L), gH189hEdB.f6rOkeW(), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                    }
                                }
                                return rHta768t2;
                            }
                        }
                        f = f5;
                        j = j9;
                        j2 = j10;
                        if (l2 != null) {
                        }
                        return rHta768t2;
                    }
                    Object obj7 = krCyMP.get(i2);
                    i2++;
                    float f6 = f2;
                    dihi0xo dihi0xoVar2 = (dihi0xo) obj7;
                    char c3 = c;
                    Long l3 = l;
                    long max = Math.max(dihi0xoVar2.f6rOkeW, j5);
                    long min = Math.min(dihi0xoVar2.whjgU, j6);
                    if (max <= min) {
                        long j12 = XcKdE5p6S.LjzdkTaiR;
                        float UI_f7 = intBitsToFloat;
                        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(BitmapEffectRenderer_Merged.ezDzCv6(UI_f7, j5, j6, max)) << c3);
                        float ezDzCv65 = BitmapEffectRenderer_Merged.ezDzCv6(UI_f7, j5, j6, min) - BitmapEffectRenderer_Merged.ezDzCv6(UI_f7, j5, j6, max);
                        float f6rOkeW3 = gH189hEdB.f6rOkeW();
                        if (ezDzCv65 < f6rOkeW3) {
                            ezDzCv65 = f6rOkeW3;
                        }
                        GH189hEdB.IexGxNR(gH189hEdB, j12, floatToRawIntBits, (Float.floatToRawIntBits(ezDzCv65) << c3) | (Float.floatToRawIntBits(r11) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                        f2 = f6;
                        intBitsToFloat = UI_f7;
                    } else {
                        f2 = f6;
                    }
                    rHta768t = rHta768t2;
                    c = c3;
                    l = l3;
                }
                break;
            default:
                XNqlM46 xNqlM46 = (XNqlM46) obj4;
                dLG4I dlg4i = (dLG4I) ((bcOBOeMNL) obj3).getValue();
                float intBitsToFloat4 = Float.intBitsToFloat((int) (((GXIrryl0) obj).f6rOkeW >> 32));
                float f8 = (int) (((PoseTrack_QktTpJUK) xNqlM46).lfEweIeJ >> 32);
                List list2 = (List) ((bcOBOeMNL) obj2).getValue();
                float f6rOkeW4 = ((PoseTrack_QktTpJUK) xNqlM46).f6rOkeW() * 10.0f;
                list2.getClass();
                float Ads_f9 = f8 < 1.0f ? 1.0f : f8;
                long j13 = this.QVd7WzeM;
                long j14 = this.AAWjF6fH;
                long j15 = j13 - j14;
                double d = j15 < 1 ? 1L : j15;
                long j8bBm6Bc = j14 + ((long) (EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat4 / Ads_f9, TimelineKeyframeEngine.ezDzCv6, 1.0f) * d));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj8 : list2) {
                    long longValue6 = ((Number) obj8).longValue();
                    if (j14 <= longValue6 && longValue6 <= j13) {
                        arrayList2.add(obj8);
                    }
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        long abs = Math.abs(((Number) next).longValue() - j8bBm6Bc);
                        do {
                            Object next2 = it.next();
                            long abs2 = Math.abs(((Number) next2).longValue() - j8bBm6Bc);
                            if (abs > abs2) {
                                next = next2;
                                abs = abs2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Long l4 = (Long) next;
                if (l4 != null) {
                    Long l5 = (((double) Math.abs(l4.longValue() - j8bBm6Bc)) / d) * ((double) Ads_f9) <= ((double) f6rOkeW4) ? l4 : null;
                    if (l5 != null) {
                        j8bBm6Bc = l5.longValue();
                    }
                }
                dlg4i.invoke(Long.valueOf(j8bBm6Bc));
                return rHta768t;
        }
    }

    public /* synthetic */ QRkBa2TK(Object obj, Object obj2, long j, long j2, Object obj3, int i) {
        this.ADIKda = i;
        this.ETXmI = obj;
        this.yzolvGg = obj2;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
        this.LyrUgTu = obj3;
    }
}
