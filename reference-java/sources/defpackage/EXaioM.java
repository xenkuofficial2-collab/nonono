package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class EXaioM {
    public final dihi0xo UgSSdblux;
    public final float ezDzCv6;
    public final List f6rOkeW;
    public final Long l844Z;
    public final float ul9uLJUM;
    public final String whjgU;

    public /* synthetic */ EXaioM(List list, String str, float f, float f2, int i) {
        this((i & 1) != 0 ? iSrlW8ZYG.ADIKda : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? 50.0f : f, (i & 8) != 0 ? TimelineKeyframeEngine.ezDzCv6 : f2, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List] */
    public static EXaioM whjgU(EXaioM eXaioM, ArrayList arrayList, String str, float f, float f2, Long l, dihi0xo dihi0xoVar, int i) {
        ArrayList arrayList2 = arrayList;
        if ((i & 1) != 0) {
            arrayList2 = eXaioM.f6rOkeW;
        }
        ArrayList arrayList3 = arrayList2;
        if ((i & 2) != 0) {
            str = eXaioM.whjgU;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            f = eXaioM.ezDzCv6;
        }
        float f3 = f;
        if ((i & 8) != 0) {
            f2 = eXaioM.ul9uLJUM;
        }
        float f4 = f2;
        if ((i & 16) != 0) {
            l = eXaioM.l844Z;
        }
        Long l2 = l;
        if ((i & 32) != 0) {
            dihi0xoVar = eXaioM.UgSSdblux;
        }
        eXaioM.getClass();
        arrayList3.getClass();
        return new EXaioM(arrayList3, str2, f3, f4, l2, dihi0xoVar);
    }

    public final ArrayList UgSSdblux(long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f6rOkeW) {
            if (((uheUD) obj).f6rOkeW == j) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EXaioM)) {
            return false;
        }
        EXaioM eXaioM = (EXaioM) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, eXaioM.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, eXaioM.whjgU) && Float.compare(this.ezDzCv6, eXaioM.ezDzCv6) == 0 && Float.compare(this.ul9uLJUM, eXaioM.ul9uLJUM) == 0 && EffectDef_kpF3wsvz.efpUr(this.l844Z, eXaioM.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, eXaioM.UgSSdblux);
    }

    public final Long ezDzCv6() {
        List list = this.f6rOkeW;
        Long l = this.l844Z;
        if (l != null) {
            long longValue = l.longValue();
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((uheUD) it.next()).f6rOkeW == longValue) {
                        break;
                    }
                }
            }
            l = null;
            if (l != null) {
                return l;
            }
        }
        uheUD uheud = (uheUD) BVWVeKmIb.Jtx7w0m(list);
        if (uheud != null) {
            return Long.valueOf(uheud.f6rOkeW);
        }
        return null;
    }

    public final EXaioM f6rOkeW(long j, boolean Ads_z) {
        dihi0xo whjgU;
        Long ezDzCv6 = ezDzCv6();
        if (ezDzCv6 == null) {
            return this;
        }
        long longValue = ezDzCv6.longValue();
        if (j == longValue) {
            return whjgU(this, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, new dihi0xo(longValue, longValue), 31);
        }
        dihi0xo dihi0xoVar = this.UgSSdblux;
        if (dihi0xoVar != null) {
            if (!dihi0xoVar.f6rOkeW(longValue)) {
                dihi0xoVar = null;
            }
            dihi0xo dihi0xoVar2 = dihi0xoVar;
            if (dihi0xoVar2 != null) {
                if (j > longValue) {
                    if (!Ads_z) {
                        j = Math.min(dihi0xoVar2.whjgU, j - 1);
                    }
                    whjgU = dihi0xo.whjgU(dihi0xoVar2, 0L, j, 1);
                } else {
                    if (!Ads_z) {
                        j = Math.max(dihi0xoVar2.f6rOkeW, j + 1);
                    }
                    whjgU = dihi0xo.whjgU(dihi0xoVar2, j, 0L, 2);
                }
                return whjgU(this, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, whjgU, 31);
            }
        }
        return this;
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        String str = this.whjgU;
        int whjgU = lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, (hashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        Long l = this.l844Z;
        int hashCode2 = (whjgU + (l == null ? 0 : l.hashCode())) * 31;
        dihi0xo dihi0xoVar = this.UgSSdblux;
        return hashCode2 + (dihi0xoVar != null ? dihi0xoVar.hashCode() : 0);
    }

    public final TvjUpNBo l844Z(long j, long j2) {
        Long ezDzCv6 = ezDzCv6();
        if (ezDzCv6 == null) {
            return null;
        }
        long longValue = ezDzCv6.longValue();
        dihi0xo dihi0xoVar = this.UgSSdblux;
        if (dihi0xoVar != null) {
            if (!dihi0xoVar.f6rOkeW(longValue)) {
                dihi0xoVar = null;
            }
            if (dihi0xoVar != null) {
                Long valueOf = Long.valueOf(dihi0xoVar.whjgU);
                Long l = valueOf.longValue() < j2 ? valueOf : null;
                Long valueOf2 = Long.valueOf(dihi0xoVar.f6rOkeW);
                Long l2 = valueOf2.longValue() > j ? valueOf2 : null;
                if (l == null && l2 == null) {
                    return null;
                }
                return new TvjUpNBo(longValue, false, l, l2);
            }
        }
        return new TvjUpNBo(longValue, true, ezDzCv6.longValue() < j2 ? ezDzCv6 : null, ezDzCv6.longValue() > j ? ezDzCv6 : null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RotoBrush(strokes=");
        sb.append(this.f6rOkeW);
        sb.append(", mattesPath=");
        sb.append(this.whjgU);
        sb.append(", edge=");
        H6OWkXZ5h.wG8XtF(sb, this.ezDzCv6, ", smoothing=", this.ul9uLJUM, ", baseUs=");
        sb.append(this.l844Z);
        sb.append(", tracked=");
        sb.append(this.UgSSdblux);
        sb.append(")");
        return sb.toString();
    }

    public final List ul9uLJUM() {
        List list = this.f6rOkeW;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((uheUD) it.next()).f6rOkeW));
        }
        return BVWVeKmIb.kpJ6UDC(BVWVeKmIb.bZnQgG(arrayList));
    }

    public EXaioM(List list, String str, float f, float f2, Long l, dihi0xo dihi0xoVar) {
        list.getClass();
        this.f6rOkeW = list;
        this.whjgU = str;
        this.ezDzCv6 = f;
        this.ul9uLJUM = f2;
        this.l844Z = l;
        this.UgSSdblux = dihi0xoVar;
    }
}
