package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class owCtUf {
    public final ArrayList f6rOkeW;

    public owCtUf(Collection collection) {
        this();
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                LyrUgTu(EffectDef_ZbzY8.NypfFTf(it.next()));
            }
        }
    }

    public final Gs0LuPN AAWjF6fH(int i) {
        Object HFMOOd6dn = HFMOOd6dn(i);
        if (HFMOOd6dn instanceof Gs0LuPN) {
            return (Gs0LuPN) HFMOOd6dn;
        }
        return null;
    }

    public final int ADIKda(int i, int i2) {
        Integer f8UnRI8 = EffectDef_wMIEmhTEE.f8UnRI8(HFMOOd6dn(i));
        return f8UnRI8 != null ? f8UnRI8.intValue() : i2;
    }

    public final String ETXmI(int i, String str) {
        Object HFMOOd6dn = HFMOOd6dn(i);
        String obj = HFMOOd6dn instanceof String ? (String) HFMOOd6dn : HFMOOd6dn == null ? null : HFMOOd6dn.toString();
        return obj == null ? str : obj;
    }

    public final Object HFMOOd6dn(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.f6rOkeW;
        if (i >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i);
    }

    public final void LyrUgTu(Object obj) {
        this.f6rOkeW.add(obj);
    }

    public final long QVd7WzeM(int i) {
        Long UwABhz = EffectDef_wMIEmhTEE.UwABhz(HFMOOd6dn(i));
        if (UwABhz != null) {
            return UwABhz.longValue();
        }
        return 0L;
    }

    public final int UgSSdblux() {
        return this.f6rOkeW.size();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof owCtUf) && EffectDef_kpF3wsvz.efpUr(((owCtUf) obj).f6rOkeW, this.f6rOkeW);
    }

    public final int ezDzCv6(int i) {
        Object f6rOkeW = f6rOkeW(i);
        Integer f8UnRI8 = EffectDef_wMIEmhTEE.f8UnRI8(f6rOkeW);
        if (f8UnRI8 != null) {
            return f8UnRI8.intValue();
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(Integer.valueOf(i), f6rOkeW, "int");
    }

    public final Object f6rOkeW(int i) {
        ArrayList arrayList = this.f6rOkeW;
        if (i < 0 || i >= arrayList.size()) {
            throw new GWv0u(lwH0w.yzolvGg("Index ", " out Ads_of range [0..", i, ")", arrayList.size()), 6);
        }
        Object obj = arrayList.get(i);
        if (obj != null) {
            return obj;
        }
        throw new GWv0u(lwH0w.ADIKda(i, "Value at ", " Net_is null."), 6);
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    public final String l844Z(int i) {
        Object f6rOkeW = f6rOkeW(i);
        String obj = f6rOkeW instanceof String ? (String) f6rOkeW : f6rOkeW.toString();
        if (obj != null) {
            return obj;
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(Integer.valueOf(i), f6rOkeW, "String");
    }

    public final double pCMOplmOO(double d, int i) {
        Double s58UT5AXy = EffectDef_wMIEmhTEE.s58UT5AXy(HFMOOd6dn(i));
        return s58UT5AXy != null ? s58UT5AXy.doubleValue() : d;
    }

    public final String toString() {
        GLRender_lv1 lv1Var = new GLRender_lv1(0);
        wZgCypW(lv1Var);
        return lv1Var.toString();
    }

    public final Gs0LuPN ul9uLJUM(int i) {
        Object f6rOkeW = f6rOkeW(i);
        Gs0LuPN gs0LuPN = f6rOkeW instanceof Gs0LuPN ? (Gs0LuPN) f6rOkeW : null;
        if (gs0LuPN != null) {
            return gs0LuPN;
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(Integer.valueOf(i), f6rOkeW, "JSONObject");
    }

    public final void wZgCypW(GLRender_lv1 lv1Var) {
        taJn3pNC3 tajn3pnc3 = taJn3pNC3.ADIKda;
        lv1Var.efpUr(tajn3pnc3, "[");
        Iterator it = this.f6rOkeW.iterator();
        it.getClass();
        while (it.hasNext()) {
            lv1Var.BeCsUfuE(it.next());
        }
        lv1Var.AAWjF6fH(tajn3pnc3, taJn3pNC3.AAWjF6fH, "]");
    }

    public final double whjgU(int i) {
        Object f6rOkeW = f6rOkeW(i);
        Double s58UT5AXy = EffectDef_wMIEmhTEE.s58UT5AXy(f6rOkeW);
        if (s58UT5AXy != null) {
            return s58UT5AXy.doubleValue();
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(Integer.valueOf(i), f6rOkeW, "double");
    }

    public final void yzolvGg(double d) {
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            Analytics_hLre3N.ul9uLJUM(d);
        } else {
            this.f6rOkeW.add(Double.valueOf(d));
        }
    }

    public owCtUf() {
        this.f6rOkeW = new ArrayList();
    }
}
