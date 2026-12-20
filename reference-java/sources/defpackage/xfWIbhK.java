package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class xfWIbhK {
    public final float HFMOOd6dn;
    public final float UgSSdblux;
    public final long ezDzCv6;
    public final yuVIJjIt f6rOkeW;
    public final float l844Z;
    public final float pCMOplmOO;
    public final ArrayList ul9uLJUM;
    public final long whjgU;

    public xfWIbhK(yuVIJjIt yuvijjit, long j, long j2) {
        yuvijjit.getClass();
        this.f6rOkeW = yuvijjit;
        this.whjgU = j;
        this.ezDzCv6 = j2;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new GXIrryl0(0L), new GXIrryl0((Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), new GXIrryl0((Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L)), new GXIrryl0((Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L)));
        ArrayList arrayList = new ArrayList();
        Iterator it = w1oFEcp8.iterator();
        while (it.hasNext()) {
            GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX(((GXIrryl0) it.next()).f6rOkeW, yuvijjit.f6rOkeW);
            if (vm8bbaTX != null) {
                arrayList.add(vm8bbaTX);
            }
        }
        this.ul9uLJUM = arrayList;
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            throw null;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (((GXIrryl0) it2.next()).f6rOkeW >> 32));
        while (it2.hasNext()) {
            intBitsToFloat = Math.min(intBitsToFloat, Float.intBitsToFloat((int) (((GXIrryl0) it2.next()).f6rOkeW >> 32)));
        }
        this.l844Z = intBitsToFloat;
        Iterator it3 = this.ul9uLJUM.iterator();
        if (!it3.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            throw null;
        }
        float intBitsToFloat2 = Float.intBitsToFloat((int) (((GXIrryl0) it3.next()).f6rOkeW & 4294967295L));
        while (it3.hasNext()) {
            intBitsToFloat2 = Math.min(intBitsToFloat2, Float.intBitsToFloat((int) (((GXIrryl0) it3.next()).f6rOkeW & 4294967295L)));
        }
        this.UgSSdblux = intBitsToFloat2;
        Iterator it4 = this.ul9uLJUM.iterator();
        if (!it4.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            throw null;
        }
        float intBitsToFloat3 = Float.intBitsToFloat((int) (((GXIrryl0) it4.next()).f6rOkeW >> 32));
        while (it4.hasNext()) {
            intBitsToFloat3 = Math.max(intBitsToFloat3, Float.intBitsToFloat((int) (((GXIrryl0) it4.next()).f6rOkeW >> 32)));
        }
        this.HFMOOd6dn = intBitsToFloat3;
        Iterator it5 = this.ul9uLJUM.iterator();
        if (!it5.hasNext()) {
            Analytics_hLre3N.yzolvGg();
            throw null;
        }
        float intBitsToFloat4 = Float.intBitsToFloat((int) (((GXIrryl0) it5.next()).f6rOkeW & 4294967295L));
        while (it5.hasNext()) {
            intBitsToFloat4 = Math.max(intBitsToFloat4, Float.intBitsToFloat((int) (((GXIrryl0) it5.next()).f6rOkeW & 4294967295L)));
        }
        this.pCMOplmOO = intBitsToFloat4;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map f6rOkeW(String str, long j, LinkedHashMap linkedHashMap) {
        float intBitsToFloat;
        float intBitsToFloat2;
        float f;
        long j2;
        str.getClass();
        if (str.equals("anchor") || str.equals("position")) {
            boolean equals = str.equals("anchor");
            boolean wDcZsq = EffectDef_lpDEzQ097.wDcZsq(linkedHashMap);
            long j3 = this.ezDzCv6;
            if (wDcZsq) {
                GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX(j, this.f6rOkeW.whjgU);
                if (vm8bbaTX != null) {
                    long j4 = vm8bbaTX.f6rOkeW;
                    intBitsToFloat2 = 0.5f;
                    long j5 = this.whjgU;
                    if (equals) {
                        int i = (int) (j5 >> 32);
                        float intBitsToFloat3 = Float.intBitsToFloat(i) * Float.intBitsToFloat((int) (j4 >> 32));
                        float intBitsToFloat4 = Float.intBitsToFloat(i);
                        intBitsToFloat = intBitsToFloat4 > TimelineKeyframeEngine.ezDzCv6 ? intBitsToFloat3 / intBitsToFloat4 : 0.5f;
                        f = 0.0f;
                        j2 = j3;
                    } else {
                        int i2 = (int) (j5 >> 32);
                        float intBitsToFloat5 = Float.intBitsToFloat(i2) * Float.intBitsToFloat((int) (j4 >> 32));
                        float intBitsToFloat6 = Float.intBitsToFloat(i2);
                        f = 0.0f;
                        j2 = j3;
                        float intBitsToFloat7 = Float.intBitsToFloat((int) (j2 >> 32));
                        intBitsToFloat = intBitsToFloat7 > TimelineKeyframeEngine.ezDzCv6 ? H6OWkXZ5h.YjE2wtb2(intBitsToFloat6, 0.5f, intBitsToFloat5, intBitsToFloat7) : 0.0f;
                    }
                    if (equals) {
                        float intBitsToFloat8 = Float.intBitsToFloat((int) (j4 & 4294967295L));
                        int i3 = (int) (j5 & 4294967295L);
                        float intBitsToFloat9 = Float.intBitsToFloat(i3) * intBitsToFloat8;
                        float intBitsToFloat10 = Float.intBitsToFloat(i3);
                        if (intBitsToFloat10 > f) {
                            intBitsToFloat2 = intBitsToFloat9 / intBitsToFloat10;
                        }
                    } else {
                        float intBitsToFloat11 = Float.intBitsToFloat((int) (j4 & 4294967295L));
                        int i4 = (int) (j5 & 4294967295L);
                        float intBitsToFloat12 = Float.intBitsToFloat(i4) * intBitsToFloat11;
                        float intBitsToFloat13 = Float.intBitsToFloat(i4);
                        float intBitsToFloat14 = Float.intBitsToFloat((int) (j2 & 4294967295L));
                        intBitsToFloat2 = intBitsToFloat14 > f ? H6OWkXZ5h.YjE2wtb2(intBitsToFloat13, 0.5f, intBitsToFloat12, intBitsToFloat14) : f;
                    }
                    return !equals ? P70L5.VIhQS3(new DataModel_yluye("anchorX", Float.valueOf(intBitsToFloat)), new DataModel_yluye("anchorY", Float.valueOf(intBitsToFloat2))) : P70L5.VIhQS3(new DataModel_yluye("positionX", Float.valueOf(intBitsToFloat)), new DataModel_yluye("positionY", Float.valueOf(intBitsToFloat2)));
                }
            } else {
                if (equals) {
                    float f2 = this.HFMOOd6dn;
                    float f3 = this.l844Z;
                    float f4 = f2 - f3;
                    if (f4 >= 0.001f) {
                        float f5 = this.pCMOplmOO;
                        float f6 = f5 - this.UgSSdblux;
                        if (f6 >= 0.001f) {
                            intBitsToFloat = (Float.intBitsToFloat((int) (j >> 32)) - f3) / f4;
                            intBitsToFloat2 = (f5 - Float.intBitsToFloat((int) (j & 4294967295L))) / f6;
                        }
                    }
                } else {
                    long j6 = ((GXIrryl0) P70L5.EdgpIq("anchor", whjgU(linkedHashMap))).f6rOkeW;
                    intBitsToFloat = (Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j6 >> 32))) / Float.intBitsToFloat((int) (j3 >> 32));
                    intBitsToFloat2 = (Float.intBitsToFloat((int) (j6 & 4294967295L)) - Float.intBitsToFloat((int) (j & 4294967295L))) / Float.intBitsToFloat((int) (j3 & 4294967295L));
                }
                if (!equals) {
                }
            }
        }
        return LQieKsISC.ADIKda;
    }

    public final Map whjgU(LinkedHashMap linkedHashMap) {
        boolean wDcZsq = EffectDef_lpDEzQ097.wDcZsq(linkedHashMap);
        long j = this.ezDzCv6;
        if (wDcZsq) {
            long j2 = this.whjgU;
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            List<DataModel_yluye> w1oFEcp8 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("anchor", EffectDef_lpDEzQ097.QVd7WzeM(linkedHashMap, Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), new DataModel_yluye("position", EffectDef_lpDEzQ097.IexGxNR(linkedHashMap, Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)))));
            ArrayList arrayList = new ArrayList();
            for (DataModel_yluye yluyeVar : w1oFEcp8) {
                String str = (String) yluyeVar.ADIKda;
                DataModel_yluye yluyeVar2 = (DataModel_yluye) yluyeVar.AAWjF6fH;
                GXIrryl0 vm8bbaTX = EffectDef_gFtJR2g0.vm8bbaTX((Float.floatToRawIntBits(((Number) yluyeVar2.ADIKda).floatValue() / Float.intBitsToFloat(i)) << 32) | (Float.floatToRawIntBits(((Number) yluyeVar2.AAWjF6fH).floatValue() / Float.intBitsToFloat(i2)) & 4294967295L), this.f6rOkeW.f6rOkeW);
                DataModel_yluye yluyeVar3 = vm8bbaTX != null ? new DataModel_yluye(str, new GXIrryl0(vm8bbaTX.f6rOkeW)) : null;
                if (yluyeVar3 != null) {
                    arrayList.add(yluyeVar3);
                }
            }
            return P70L5.M2b6zB(arrayList);
        }
        Float f = (Float) linkedHashMap.get("anchorX");
        float floatValue = f != null ? f.floatValue() : 0.5f;
        float f2 = this.HFMOOd6dn;
        float f3 = this.l844Z;
        float whjgU = v9PYFr2V.whjgU(f2, f3, floatValue, f3);
        Float f4 = (Float) linkedHashMap.get("anchorY");
        float floatValue2 = f4 != null ? f4.floatValue() : 0.5f;
        float f5 = this.UgSSdblux;
        float f6 = this.pCMOplmOO;
        long floatToRawIntBits = (Float.floatToRawIntBits(whjgU) << 32) | (Float.floatToRawIntBits(f6 - ((f6 - f5) * floatValue2)) & 4294967295L);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("anchor", new GXIrryl0(floatToRawIntBits));
        Float UI_f7 = (Float) linkedHashMap.get("positionX");
        float f8 = TimelineKeyframeEngine.ezDzCv6;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) * (UI_f7 != null ? UI_f7.floatValue() : 0.0f);
        Float Ads_f9 = (Float) linkedHashMap.get("positionY");
        if (Ads_f9 != null) {
            f8 = Ads_f9.floatValue();
        }
        return P70L5.VIhQS3(yluyeVar4, new DataModel_yluye("position", new GXIrryl0(GXIrryl0.pCMOplmOO(floatToRawIntBits, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * (-f8)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32)))));
    }
}
