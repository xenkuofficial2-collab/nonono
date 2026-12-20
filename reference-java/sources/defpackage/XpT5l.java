package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class XpT5l {
    public static final XpT5l f6rOkeW = new XpT5l();
    public static final Map whjgU = Collections.synchronizedMap(new LinkedHashMap());

    public static nlSvfQ9z f6rOkeW(pM7cIXOB pm7cixob) {
        Map map = whjgU;
        map.getClass();
        Object obj = map.get(pm7cixob);
        if (obj != null) {
            return (nlSvfQ9z) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + pm7cixob + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0098 -> B:10:0x0099). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(ZoQjxgQI zoQjxgQI) {
        WJKp6S6 wJKp6S6;
        int i;
        Iterator it;
        Map map;
        if (zoQjxgQI instanceof WJKp6S6) {
            wJKp6S6 = (WJKp6S6) zoQjxgQI;
            int i2 = wJKp6S6.K9OlLG;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wJKp6S6.K9OlLG = i2 - Integer.MIN_VALUE;
                Object obj = wJKp6S6.LyrUgTu;
                i = wJKp6S6.K9OlLG;
                Skjdi skjdi = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Map map2 = whjgU;
                    map2.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(P70L5.ABtCvv(map2.size()));
                    it = map2.entrySet().iterator();
                    map = linkedHashMap;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object key = wJKp6S6.yzolvGg;
                    map = wJKp6S6.ETXmI;
                    pM7cIXOB pm7cixob = wJKp6S6.QVd7WzeM;
                    it = wJKp6S6.AAWjF6fH;
                    Map map3 = wJKp6S6.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    pm7cixob.getClass();
                    fcNDybMR fcndybmr = f6rOkeW(pm7cixob).whjgU;
                    if (fcndybmr == null) {
                        map.put(key, fcndybmr);
                        map = map3;
                        if (it.hasNext()) {
                            return map;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        key = entry.getKey();
                        pm7cixob = (pM7cIXOB) entry.getKey();
                        GLRender_Bf9bOH bf9bOH = new GLRender_Bf9bOH(23, (nlSvfQ9z) entry.getValue());
                        wJKp6S6.ADIKda = map;
                        wJKp6S6.AAWjF6fH = it;
                        wJKp6S6.QVd7WzeM = pm7cixob;
                        wJKp6S6.ETXmI = map;
                        wJKp6S6.yzolvGg = key;
                        wJKp6S6.K9OlLG = 1;
                        Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(eNIMli.ADIKda, new Graphics_Xh2PCzxk(bf9bOH, skjdi, 13), wJKp6S6);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (K54fJgGL == chvqd) {
                            return chvqd;
                        }
                        map3 = map;
                        pm7cixob.getClass();
                        fcNDybMR fcndybmr2 = f6rOkeW(pm7cixob).whjgU;
                        if (fcndybmr2 == null) {
                            throw new IllegalStateException("Subscriber " + pm7cixob + " has not been registered.");
                        }
                    }
                }
            }
        }
        wJKp6S6 = new WJKp6S6(this, zoQjxgQI);
        Object obj2 = wJKp6S6.LyrUgTu;
        i = wJKp6S6.K9OlLG;
        Skjdi skjdi2 = null;
        if (i != 0) {
        }
    }
}
