package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class Gs0LuPN {
    public static final as1 whjgU = new as1(26);
    public final LinkedHashMap f6rOkeW;

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public Gs0LuPN(String str) {
        this();
        str.getClass();
        Object ul9uLJUM = new K6fzuJ(2, str, false).ul9uLJUM();
        if (ul9uLJUM instanceof Gs0LuPN) {
            this.f6rOkeW.putAll(((Gs0LuPN) ul9uLJUM).f6rOkeW);
            return;
        }
        throw new GWv0u("Value " + ul9uLJUM + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM.getClass()).f6rOkeW() + " cannot be converted to JSONObject", 6);
    }

    public final Iterator AAWjF6fH() {
        return this.f6rOkeW.keySet().iterator();
    }

    public final boolean ADIKda(String str) {
        return this.f6rOkeW.containsKey(str);
    }

    public final double ETXmI(String str, double d) {
        Double s58UT5AXy = EffectDef_wMIEmhTEE.s58UT5AXy(this.f6rOkeW.get(str));
        return s58UT5AXy != null ? s58UT5AXy.doubleValue() : d;
    }

    public final long HFMOOd6dn(String str) {
        Object f6rOkeW = f6rOkeW(str);
        Long UwABhz = EffectDef_wMIEmhTEE.UwABhz(f6rOkeW);
        if (UwABhz != null) {
            return UwABhz.longValue();
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(str, f6rOkeW, "long");
    }

    public final long K9OlLG() {
        return VqSO4Lt(0L, "t");
    }

    public final void LjzdkTaiR(String str, double d) {
        str.getClass();
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            Analytics_hLre3N.ul9uLJUM(d);
        } else {
            this.f6rOkeW.put(str, Double.valueOf(d));
        }
    }

    public final owCtUf LyrUgTu(String str) {
        Object obj = this.f6rOkeW.get(str);
        if (obj instanceof owCtUf) {
            return (owCtUf) obj;
        }
        return null;
    }

    public final void O6GpiiET(long j, String str) {
        this.f6rOkeW.put(str, Long.valueOf(j));
    }

    public final boolean QVd7WzeM(String str, boolean Ads_z) {
        Boolean bool;
        Object obj = this.f6rOkeW.get(str);
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            if (obj instanceof String) {
                String str2 = (String) obj;
                if (str2.equalsIgnoreCase("true")) {
                    bool = Boolean.TRUE;
                } else if (str2.equalsIgnoreCase("false")) {
                    bool = Boolean.FALSE;
                }
            }
            bool = null;
        }
        return bool != null ? bool.booleanValue() : Ads_z;
    }

    public final Gs0LuPN UgSSdblux(String str) {
        str.getClass();
        Object f6rOkeW = f6rOkeW(str);
        Gs0LuPN gs0LuPN = f6rOkeW instanceof Gs0LuPN ? (Gs0LuPN) f6rOkeW : null;
        if (gs0LuPN != null) {
            return gs0LuPN;
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(str, f6rOkeW, "JSONObject");
    }

    public final long VqSO4Lt(long j, String str) {
        Long UwABhz = EffectDef_wMIEmhTEE.UwABhz(this.f6rOkeW.get(str));
        return UwABhz != null ? UwABhz.longValue() : j;
    }

    public final double ezDzCv6(String str) {
        str.getClass();
        Object f6rOkeW = f6rOkeW(str);
        Double s58UT5AXy = EffectDef_wMIEmhTEE.s58UT5AXy(f6rOkeW);
        if (s58UT5AXy != null) {
            return s58UT5AXy.doubleValue();
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(str, f6rOkeW, "double");
    }

    public final Object f6rOkeW(String str) {
        str.getClass();
        Object obj = this.f6rOkeW.get(str);
        if (obj != null) {
            return obj;
        }
        throw new GWv0u("No value for ".concat(str), 6);
    }

    public final void kYyJL6z(String str, boolean Ads_z) {
        this.f6rOkeW.put(str, Boolean.valueOf(Ads_z));
    }

    public final owCtUf l844Z(String str) {
        str.getClass();
        Object f6rOkeW = f6rOkeW(str);
        owCtUf owctuf = f6rOkeW instanceof owCtUf ? (owCtUf) f6rOkeW : null;
        if (owctuf != null) {
            return owctuf;
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(str, f6rOkeW, "JSONArray");
    }

    public final void nccOKIk2y(GLRender_lv1 lv1Var) {
        taJn3pNC3 tajn3pnc3 = taJn3pNC3.QVd7WzeM;
        lv1Var.efpUr(tajn3pnc3, "{");
        Iterator it = this.f6rOkeW.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            taJn3pNC3 tajn3pnc32 = taJn3pNC3.yzolvGg;
            if (!hasNext) {
                lv1Var.AAWjF6fH(tajn3pnc3, tajn3pnc32, "}");
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (str == null) {
                throw new GWv0u("Names must be non-null", 6);
            }
            taJn3pNC3 wG8XtF = lv1Var.wG8XtF();
            if (wG8XtF == tajn3pnc32) {
                ((StringBuilder) lv1Var.AAWjF6fH).append(',');
            } else if (wG8XtF != tajn3pnc3) {
                throw new GWv0u("Nesting problem", 6);
            }
            lv1Var.nccOKIk2y();
            ((ArrayList) lv1Var.QVd7WzeM).set(r2.size() - 1, taJn3pNC3.ETXmI);
            lv1Var.IexGxNR(str);
            lv1Var.BeCsUfuE(value);
        }
    }

    public final String pCMOplmOO(String str) {
        str.getClass();
        Object f6rOkeW = f6rOkeW(str);
        String obj = f6rOkeW instanceof String ? (String) f6rOkeW : f6rOkeW.toString();
        if (obj != null) {
            return obj;
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(str, f6rOkeW, "String");
    }

    public final String qLct9R1Ik(String str) {
        return rj2oTU(str, "");
    }

    public final void rGxYDgGQl(int i, String str) {
        this.f6rOkeW.put(str, Integer.valueOf(i));
    }

    public final String rj2oTU(String str, String str2) {
        str2.getClass();
        Object obj = this.f6rOkeW.get(str);
        String obj2 = obj instanceof String ? (String) obj : obj == null ? null : obj.toString();
        return obj2 == null ? str2 : obj2;
    }

    public final String toString() {
        GLRender_lv1 lv1Var = new GLRender_lv1(0);
        nccOKIk2y(lv1Var);
        return lv1Var.toString();
    }

    public final String u7AVZt5() {
        GLRender_lv1 lv1Var = new GLRender_lv1(2);
        nccOKIk2y(lv1Var);
        return lv1Var.toString();
    }

    public final int ul9uLJUM(String str) {
        Object f6rOkeW = f6rOkeW(str);
        Integer f8UnRI8 = EffectDef_wMIEmhTEE.f8UnRI8(f6rOkeW);
        if (f8UnRI8 != null) {
            return f8UnRI8.intValue();
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(str, f6rOkeW, "int");
    }

    public final void v1apS(Object obj, String str) {
        str.getClass();
        LinkedHashMap linkedHashMap = this.f6rOkeW;
        if (obj == null) {
            linkedHashMap.remove(str);
            return;
        }
        if (obj instanceof Number) {
            double doubleValue = ((Number) obj).doubleValue();
            if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
                Analytics_hLre3N.ul9uLJUM(doubleValue);
                return;
            }
        }
        linkedHashMap.put(str, obj);
    }

    public final Gs0LuPN wZgCypW(String str) {
        Object obj = this.f6rOkeW.get(str);
        if (obj instanceof Gs0LuPN) {
            return (Gs0LuPN) obj;
        }
        return null;
    }

    public final boolean whjgU(String str) {
        Boolean bool;
        Object f6rOkeW = f6rOkeW(str);
        if (f6rOkeW instanceof Boolean) {
            bool = (Boolean) f6rOkeW;
        } else {
            if (f6rOkeW instanceof String) {
                String str2 = (String) f6rOkeW;
                if (str2.equalsIgnoreCase("true")) {
                    bool = Boolean.TRUE;
                } else if (str2.equalsIgnoreCase("false")) {
                    bool = Boolean.FALSE;
                }
            }
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        throw EffectDef_wMIEmhTEE.Iae6nVod2(str, f6rOkeW, "boolean");
    }

    public final int yzolvGg(int i, String str) {
        Integer f8UnRI8 = EffectDef_wMIEmhTEE.f8UnRI8(this.f6rOkeW.get(str));
        return f8UnRI8 != null ? f8UnRI8.intValue() : i;
    }

    public Gs0LuPN() {
        this.f6rOkeW = new LinkedHashMap();
    }
}
