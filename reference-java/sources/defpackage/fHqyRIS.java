package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class fHqyRIS {
    public static final fHqyRIS AAWjF6fH = new fHqyRIS(511);
    public final Map ADIKda;
    public final Map HFMOOd6dn;
    public final float UgSSdblux;
    public final float ezDzCv6;
    public final float f6rOkeW;
    public final float l844Z;
    public final List pCMOplmOO;
    public final float ul9uLJUM;
    public final float whjgU;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ fHqyRIS(int i) {
        this(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, UI_r6, r7, r8, r7);
        float f = (i & 32) != 0 ? TimelineKeyframeEngine.ezDzCv6 : -100000.0f;
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
    }

    public static fHqyRIS f6rOkeW(fHqyRIS fhqyris, float f, float f2, float f3, Map map, List list, Map map2, int i) {
        if ((i & 1) != 0) {
            f = fhqyris.f6rOkeW;
        }
        float f4 = f;
        int i2 = i & 2;
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        float f6 = i2 != 0 ? fhqyris.whjgU : 0.0f;
        if ((i & 4) != 0) {
            f2 = fhqyris.ezDzCv6;
        }
        float UI_f7 = f2;
        float f8 = (i & 8) != 0 ? fhqyris.ul9uLJUM : 0.0f;
        if ((i & 16) != 0) {
            f5 = fhqyris.l844Z;
        }
        float Ads_f9 = f5;
        if ((i & 32) != 0) {
            f3 = fhqyris.UgSSdblux;
        }
        float f10 = f3;
        Map map3 = (i & 64) != 0 ? fhqyris.HFMOOd6dn : map;
        List list2 = (i & Token.CATCH) != 0 ? fhqyris.pCMOplmOO : list;
        Map map4 = (i & 256) != 0 ? fhqyris.ADIKda : map2;
        fhqyris.getClass();
        map3.getClass();
        list2.getClass();
        map4.getClass();
        return new fHqyRIS(f4, f6, UI_f7, f8, Ads_f9, f10, map3, list2, map4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fHqyRIS)) {
            return false;
        }
        fHqyRIS fhqyris = (fHqyRIS) obj;
        return Float.compare(this.f6rOkeW, fhqyris.f6rOkeW) == 0 && Float.compare(this.whjgU, fhqyris.whjgU) == 0 && Float.compare(this.ezDzCv6, fhqyris.ezDzCv6) == 0 && Float.compare(this.ul9uLJUM, fhqyris.ul9uLJUM) == 0 && Float.compare(this.l844Z, fhqyris.l844Z) == 0 && Float.compare(this.UgSSdblux, fhqyris.UgSSdblux) == 0 && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, fhqyris.HFMOOd6dn) && EffectDef_kpF3wsvz.efpUr(this.pCMOplmOO, fhqyris.pCMOplmOO) && EffectDef_kpF3wsvz.efpUr(this.ADIKda, fhqyris.ADIKda);
    }

    public final int hashCode() {
        return this.ADIKda.hashCode() + x81uH1X.l844Z(cJndfciT.LyrUgTu(this.HFMOOd6dn, lwH0w.whjgU(this.UgSSdblux, lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, lwH0w.whjgU(this.whjgU, Float.hashCode(this.f6rOkeW) * 31, 31), 31), 31), 31), 31), 31), this.pCMOplmOO, 31);
    }

    public final String toString() {
        StringBuilder LjzdkTaiR = H6OWkXZ5h.LjzdkTaiR(this.f6rOkeW, this.whjgU, "Keyform(dx=", ", UI_dy=", ", rotation=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.ezDzCv6, ", scaleX=", this.ul9uLJUM, ", scaleY=");
        H6OWkXZ5h.wG8XtF(LjzdkTaiR, this.l844Z, ", opacity=", this.UgSSdblux, ", pins=");
        LjzdkTaiR.append(this.HFMOOd6dn);
        LjzdkTaiR.append(", warp=");
        LjzdkTaiR.append(this.pCMOplmOO);
        LjzdkTaiR.append(", fx=");
        LjzdkTaiR.append(this.ADIKda);
        LjzdkTaiR.append(")");
        return LjzdkTaiR.toString();
    }

    public final boolean whjgU() {
        if (this.f6rOkeW != TimelineKeyframeEngine.ezDzCv6 || this.whjgU != TimelineKeyframeEngine.ezDzCv6 || this.ezDzCv6 != TimelineKeyframeEngine.ezDzCv6 || this.ul9uLJUM != TimelineKeyframeEngine.ezDzCv6 || this.l844Z != TimelineKeyframeEngine.ezDzCv6 || this.UgSSdblux != TimelineKeyframeEngine.ezDzCv6) {
            return false;
        }
        Collection<yVubfW> values = this.HFMOOd6dn.values();
        if (!(values instanceof Collection) || !values.isEmpty()) {
            for (yVubfW yvubfw : values) {
                if (yvubfw.f6rOkeW != TimelineKeyframeEngine.ezDzCv6 || yvubfw.whjgU != TimelineKeyframeEngine.ezDzCv6) {
                    return false;
                }
            }
        }
        List list = this.pCMOplmOO;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).floatValue() != TimelineKeyframeEngine.ezDzCv6) {
                    return false;
                }
            }
        }
        Collection values2 = this.ADIKda.values();
        if ((values2 instanceof Collection) && values2.isEmpty()) {
            return true;
        }
        Iterator it2 = values2.iterator();
        while (it2.hasNext()) {
            if (((Number) it2.next()).floatValue() != TimelineKeyframeEngine.ezDzCv6) {
                return false;
            }
        }
        return true;
    }

    public fHqyRIS(float f, float f2, float f3, float f4, float f5, float f6, Map map, List list, Map map2) {
        this.f6rOkeW = f;
        this.whjgU = f2;
        this.ezDzCv6 = f3;
        this.ul9uLJUM = f4;
        this.l844Z = f5;
        this.UgSSdblux = f6;
        this.HFMOOd6dn = map;
        this.pCMOplmOO = list;
        this.ADIKda = map2;
    }
}
