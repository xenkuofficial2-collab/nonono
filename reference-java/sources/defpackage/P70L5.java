package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class P70L5 extends EffectDef_uz {
    public static Map A05T2PMh(DataModel_yluye yluyeVar) {
        yluyeVar.getClass();
        Map singletonMap = Collections.singletonMap(yluyeVar.ADIKda, yluyeVar.AAWjF6fH);
        singletonMap.getClass();
        return singletonMap;
    }

    public static int ABtCvv(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map CaRhJh1(ArrayList arrayList, Map map) {
        map.getClass();
        if (map.isEmpty()) {
            return M2b6zB(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        oi1me3gJ(arrayList, linkedHashMap);
        return linkedHashMap;
    }

    public static Object EdgpIq(Object obj, Map map) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " Net_is missing in the map.");
    }

    public static Map Je7HgT(Object obj, Map map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(obj);
        return vm8bbaTX(linkedHashMap);
    }

    public static Map M2b6zB(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return LQieKsISC.ADIKda;
        }
        if (size == 1) {
            return A05T2PMh((DataModel_yluye) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv(arrayList.size()));
        oi1me3gJ(arrayList, linkedHashMap);
        return linkedHashMap;
    }

    public static LinkedHashMap QsFrG(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map VIhQS3(DataModel_yluye... yluyeVarArr) {
        if (yluyeVarArr.length <= 0) {
            return LQieKsISC.ADIKda;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv(yluyeVarArr.length));
        tGbU5au(linkedHashMap, yluyeVarArr);
        return linkedHashMap;
    }

    public static Map WfEYtijf(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return LQieKsISC.ADIKda;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap.getClass();
        return singletonMap;
    }

    public static Map nATouEU(DataModel_yluye[] yluyeVarArr) {
        int length = yluyeVarArr.length;
        if (length == 0) {
            return LQieKsISC.ADIKda;
        }
        if (length == 1) {
            return A05T2PMh(yluyeVarArr[0]);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv(yluyeVarArr.length));
        tGbU5au(linkedHashMap, yluyeVarArr);
        return linkedHashMap;
    }

    public static Map nRQYckxJL(Map map, Iterable iterable) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        Set keySet = linkedHashMap.keySet();
        keySet.getClass();
        keySet.removeAll(kD6XDyk.oi1me3gJ(iterable));
        return vm8bbaTX(linkedHashMap);
    }

    public static final void oi1me3gJ(ArrayList arrayList, LinkedHashMap linkedHashMap) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            DataModel_yluye yluyeVar = (DataModel_yluye) obj;
            linkedHashMap.put(yluyeVar.ADIKda, yluyeVar.AAWjF6fH);
        }
    }

    public static Map rinpGNjq6(Map map, DataModel_yluye yluyeVar) {
        map.getClass();
        if (map.isEmpty()) {
            return A05T2PMh(yluyeVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(yluyeVar.ADIKda, yluyeVar.AAWjF6fH);
        return linkedHashMap;
    }

    public static final void tGbU5au(HashMap hashMap, DataModel_yluye[] yluyeVarArr) {
        for (DataModel_yluye yluyeVar : yluyeVarArr) {
            hashMap.put(yluyeVar.ADIKda, yluyeVar.AAWjF6fH);
        }
    }

    public static final Map vm8bbaTX(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size == 0) {
            return LQieKsISC.ADIKda;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map singletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        singletonMap.getClass();
        return singletonMap;
    }
}
