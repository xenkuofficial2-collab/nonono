package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class faUi95Od {
    public final Map ezDzCv6;
    public final List f6rOkeW;
    public final List whjgU;

    public faUi95Od(keVpa kevpa, List list, Map map) {
        kevpa.getClass();
        map.getClass();
        this.f6rOkeW = kevpa;
        this.whjgU = list;
        this.ezDzCv6 = map;
    }

    public final long f6rOkeW() {
        long size = this.f6rOkeW.size() * 192;
        long j = 0;
        for (tjYvOs tjyvos : this.whjgU) {
            j = H6OWkXZ5h.HFMOOd6dn(tjyvos.HFMOOd6dn.length, 4L, tjyvos.ezDzCv6.length * 4, j);
        }
        return size + j;
    }

    public final LinkedHashMap whjgU(Float f, Map map) {
        Map map2;
        map.getClass();
        if (f == null) {
            map2 = LQieKsISC.ADIKda;
        } else {
            List<tjYvOs> list = this.whjgU;
            int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
            if (ABtCvv < 16) {
                ABtCvv = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
            for (tjYvOs tjyvos : list) {
                Integer valueOf = Integer.valueOf(tjyvos.f6rOkeW);
                float floatValue = f.floatValue();
                float[] fArr = new float[tjyvos.l844Z];
                tjyvos.f6rOkeW(floatValue, fArr, 0);
                linkedHashMap.put(valueOf, fArr);
            }
            map2 = linkedHashMap;
        }
        List<OSGXH0Fd6> list2 = this.f6rOkeW;
        int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(list2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv2 >= 16 ? ABtCvv2 : 16);
        for (OSGXH0Fd6 oSGXH0Fd6 : list2) {
            String str = oSGXH0Fd6.f6rOkeW;
            int parseInt = Integer.parseInt(FrFCZD.Jtx7w0m(str, ':', str));
            float[] fArr2 = (float[]) map2.get(Integer.valueOf(oSGXH0Fd6.ezDzCv6));
            float f2 = fArr2 != null ? fArr2[parseInt] : oSGXH0Fd6.HFMOOd6dn;
            String str2 = oSGXH0Fd6.f6rOkeW;
            Float f3 = (Float) map.get(str2);
            float f4 = TimelineKeyframeEngine.ezDzCv6;
            float floatValue2 = f2 + (f3 != null ? f3.floatValue() : 0.0f);
            if (Math.abs(floatValue2) <= Float.MAX_VALUE) {
                f4 = EffectDef_p54LN8d.j8bBm6Bc(floatValue2, -2.0f, 2.0f);
            }
            linkedHashMap2.put(str2, Float.valueOf(f4));
        }
        return linkedHashMap2;
    }
}
