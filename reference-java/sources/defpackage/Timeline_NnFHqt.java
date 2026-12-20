package defpackage;

import com.alluka.keyflawx.compat.ProjectCompatMigrator;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import com.alluka.keyflawx.style.LayerStyleManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Timeline_NnFHqt {
    public static final DataModel_eQlr9C f6rOkeW = new DataModel_eQlr9C("[A-Za-z0-9-]+");
    public static final int whjgU = Token.LETEXPR;

    public static final void A05T2PMh(HashSet hashSet, LinkedHashMap linkedHashMap, ArrayList arrayList, String str) {
        wrznDVW wrzndvw;
        if (hashSet.add(str) && (wrzndvw = (wrznDVW) linkedHashMap.get(str)) != null) {
            long j = wrzndvw.ADIKda;
            if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).AAWjF6fH, str)) {
                        arrayList2.add(obj);
                    }
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    wrznDVW wrzndvw2 = (wrznDVW) obj2;
                    if (wrzndvw2.ul9uLJUM instanceof WqvhZ9) {
                        A05T2PMh(hashSet, linkedHashMap, arrayList, wrzndvw2.f6rOkeW);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    wrznDVW wrzndvw3 = (wrznDVW) obj3;
                    wrznDVW wrzndvw4 = (wrznDVW) linkedHashMap.get(wrzndvw3.f6rOkeW);
                    if (wrzndvw4 != null) {
                        wrzndvw3 = wrzndvw4;
                    }
                    arrayList3.add(wrzndvw3);
                }
                long j2 = wrzndvw.pCMOplmOO;
                Iterator it = arrayList3.iterator();
                if (!it.hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    return;
                }
                long j3 = ((wrznDVW) it.next()).pCMOplmOO;
                while (it.hasNext()) {
                    long j4 = ((wrznDVW) it.next()).pCMOplmOO;
                    if (j3 > j4) {
                        j3 = j4;
                    }
                }
                long min = Math.min(j2, j3);
                long j5 = 0;
                if (j != 0) {
                    if (!arrayList3.isEmpty()) {
                        int size4 = arrayList3.size();
                        while (i < size4) {
                            Object obj4 = arrayList3.get(i);
                            i++;
                            if (((wrznDVW) obj4).ADIKda == 0) {
                                break;
                            }
                        }
                    }
                    Iterator it2 = arrayList3.iterator();
                    if (!it2.hasNext()) {
                        Analytics_hLre3N.yzolvGg();
                        return;
                    }
                    long j6 = ((wrznDVW) it2.next()).ADIKda;
                    while (it2.hasNext()) {
                        long j7 = ((wrznDVW) it2.next()).ADIKda;
                        if (j6 < j7) {
                            j6 = j7;
                        }
                    }
                    j5 = Math.max(j, j6);
                }
                linkedHashMap.put(str, wrznDVW.whjgU(wrzndvw, null, null, null, null, null, null, min, j5, null, null, false, false, false, null, null, null, null, null, false, null, 2096767));
            }
        }
    }

    public static double AAWjF6fH(float f) {
        if (Math.abs(f) <= Float.MAX_VALUE) {
            return f;
        }
        return 0.0d;
    }

    public static ArrayList ABtCvv(ArrayList arrayList) {
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            linkedHashMap.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            wrznDVW wrzndvw = (wrznDVW) obj2;
            if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                A05T2PMh(hashSet, linkedHashMap2, arrayList, wrzndvw.f6rOkeW);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size3 = arrayList.size();
        while (i < size3) {
            Object obj3 = arrayList.get(i);
            i++;
            wrznDVW wrzndvw2 = (wrznDVW) obj3;
            wrznDVW wrzndvw3 = (wrznDVW) linkedHashMap2.get(wrzndvw2.f6rOkeW);
            if (wrzndvw3 != null) {
                wrzndvw2 = wrzndvw3;
            }
            arrayList2.add(wrzndvw2);
        }
        return arrayList2;
    }

    public static ixQaRVkBD ADIKda(String str) {
        Object qTFpCLH;
        try {
            qTFpCLH = ixQaRVkBD.valueOf(str);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        ixQaRVkBD ixqarvkbd = (ixQaRVkBD) qTFpCLH;
        if (ixqarvkbd == null || ixqarvkbd.whjgU() == null) {
            return null;
        }
        return ixqarvkbd;
    }

    public static final double BeCsUfuE(float f) {
        if (Math.abs(f) <= Float.MAX_VALUE) {
            return f;
        }
        return 0.0d;
    }

    public static yNf4kkN DeqBrqJkz(Gs0LuPN gs0LuPN, yNf4kkN ynf4kkn, float f) {
        float f2;
        L5V0TO3 l5v0to3;
        lxsqNz lxsqnz;
        dwPVNkpZ3 dwpvnkpz3;
        Zp39t zp39t;
        JvZsrb jvZsrb;
        XIAeQ xIAeQ;
        Gs0LuPN wZgCypW = gs0LuPN.wZgCypW("background");
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        int i = 0;
        dJBiaVVI djbiavvi = null;
        if (wZgCypW != null) {
            boolean QVd7WzeM = wZgCypW.QVd7WzeM("enabled", true);
            long VqSO4Lt = wZgCypW.VqSO4Lt(4294956554L, "color");
            String rj2oTU = wZgCypW.rj2oTU("mode", "");
            XIAeQ xIAeQ2 = XIAeQ.LINE;
            XIAeQ[] values = XIAeQ.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    f2 = Float.MAX_VALUE;
                    xIAeQ = null;
                    break;
                }
                xIAeQ = values[i2];
                f2 = Float.MAX_VALUE;
                if (EffectDef_kpF3wsvz.efpUr(xIAeQ.name(), rj2oTU)) {
                    break;
                }
                i2++;
            }
            XIAeQ xIAeQ3 = xIAeQ == null ? xIAeQ2 : xIAeQ;
            float ETXmI = (float) wZgCypW.ETXmI("padding", 12.0d);
            if (Math.abs(ETXmI) > f2) {
                ETXmI = 12.0f;
            }
            float f4 = ETXmI * f;
            float f5 = f4 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f4;
            float ETXmI2 = (float) wZgCypW.ETXmI("cornerRadius", 8.0d);
            if (Math.abs(ETXmI2) > f2) {
                ETXmI2 = 8.0f;
            }
            float f6 = ETXmI2 * f;
            l5v0to3 = new L5V0TO3(QVd7WzeM, VqSO4Lt, xIAeQ3, f5, f6 < TimelineKeyframeEngine.ezDzCv6 ? 0.0f : f6);
        } else {
            f2 = Float.MAX_VALUE;
            l5v0to3 = null;
        }
        Gs0LuPN wZgCypW2 = gs0LuPN.wZgCypW("paragraph");
        if (wZgCypW2 != null) {
            float ETXmI3 = (float) wZgCypW2.ETXmI("minHeight", 0.0d);
            if (Math.abs(ETXmI3) > f2) {
                ETXmI3 = 0.0f;
            }
            if (ETXmI3 >= TimelineKeyframeEngine.ezDzCv6) {
                f3 = ETXmI3;
            }
            String rj2oTU2 = wZgCypW2.rj2oTU("verticalAlign", "");
            JvZsrb jvZsrb2 = JvZsrb.TOP;
            JvZsrb[] values2 = JvZsrb.values();
            int length2 = values2.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    jvZsrb = null;
                    break;
                }
                jvZsrb = values2[i3];
                if (EffectDef_kpF3wsvz.efpUr(jvZsrb.name(), rj2oTU2)) {
                    break;
                }
                i3++;
            }
            if (jvZsrb != null) {
                jvZsrb2 = jvZsrb;
            }
            lxsqnz = new lxsqNz(f3, jvZsrb2);
        } else {
            lxsqnz = null;
        }
        String rj2oTU3 = gs0LuPN.rj2oTU("textCase", "");
        dwPVNkpZ3 dwpvnkpz32 = dwPVNkpZ3.AS_TYPED;
        dwPVNkpZ3[] values3 = dwPVNkpZ3.values();
        int length3 = values3.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length3) {
                dwpvnkpz3 = null;
                break;
            }
            dwpvnkpz3 = values3[i4];
            if (EffectDef_kpF3wsvz.efpUr(dwpvnkpz3.name(), rj2oTU3)) {
                break;
            }
            i4++;
        }
        dwPVNkpZ3 dwpvnkpz33 = dwpvnkpz3 == null ? dwpvnkpz32 : dwpvnkpz3;
        String rj2oTU4 = gs0LuPN.rj2oTU("strokePosition", "");
        Zp39t zp39t2 = Zp39t.OUTSIDE;
        Zp39t[] values4 = Zp39t.values();
        int length4 = values4.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length4) {
                zp39t = null;
                break;
            }
            zp39t = values4[i5];
            if (EffectDef_kpF3wsvz.efpUr(zp39t.name(), rj2oTU4)) {
                break;
            }
            i5++;
        }
        Zp39t zp39t3 = zp39t == null ? zp39t2 : zp39t;
        String rj2oTU5 = gs0LuPN.rj2oTU("strokeJoin", "");
        dJBiaVVI djbiavvi2 = dJBiaVVI.ROUND;
        dJBiaVVI[] values5 = dJBiaVVI.values();
        int length5 = values5.length;
        while (true) {
            if (i >= length5) {
                break;
            }
            dJBiaVVI djbiavvi3 = values5[i];
            if (EffectDef_kpF3wsvz.efpUr(djbiavvi3.name(), rj2oTU5)) {
                djbiavvi = djbiavvi3;
                break;
            }
            i++;
        }
        return yNf4kkN.f6rOkeW(ynf4kkn, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, dwpvnkpz33, l5v0to3, zp39t3, djbiavvi == null ? djbiavvi2 : djbiavvi, lxsqnz, 65535);
    }

    public static owCtUf ETXmI(List list) {
        owCtUf owctuf = new owCtUf();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            owctuf.yzolvGg(AAWjF6fH(((Number) it.next()).floatValue()));
        }
        return owctuf;
    }

    public static Gs0LuPN EdgpIq(sV0X9q sv0x9q) {
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        boolean Ads_z = sv0x9q.f6rOkeW;
        List list = sv0x9q.ADIKda;
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        if (!Ads_z) {
            linkedHashMap.put("enabled", Boolean.FALSE);
        }
        linkedHashMap.put("cols", Integer.valueOf(sv0x9q.whjgU));
        linkedHashMap.put("rows", Integer.valueOf(sv0x9q.ezDzCv6));
        if (!sv0x9q.ul9uLJUM) {
            linkedHashMap.put("smooth", Boolean.FALSE);
        }
        gs0LuPN.LjzdkTaiR("l", AAWjF6fH(sv0x9q.l844Z));
        gs0LuPN.LjzdkTaiR("t", AAWjF6fH(sv0x9q.UgSSdblux));
        gs0LuPN.LjzdkTaiR("r", AAWjF6fH(sv0x9q.HFMOOd6dn));
        gs0LuPN.LjzdkTaiR("Ads_b", AAWjF6fH(sv0x9q.pCMOplmOO));
        if (!list.isEmpty()) {
            gs0LuPN.v1apS(ETXmI(list), "points");
        }
        return gs0LuPN;
    }

    public static void HFMOOd6dn(CG2OL92Z7 cg2ol92z7, ArrayList arrayList) {
        String substring;
        int rinpGNjq6;
        Set set;
        List list;
        Set keySet = cg2ol92z7.keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : keySet) {
            String str = (String) obj;
            str.getClass();
            if (str.startsWith("pin:")) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(arrayList, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        int size = arrayList.size();
        int i = 0;
        while (true) {
            Set set2 = null;
            if (i >= size) {
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            wrznDVW wrzndvw = (wrznDVW) obj2;
            String str2 = wrzndvw.f6rOkeW;
            ib3rYY ib3ryy = wrzndvw.K9OlLG;
            if (ib3ryy != null && (list = ib3ryy.pCMOplmOO) != null) {
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((u6rhnCywH) it.next()).f6rOkeW);
                }
                set2 = BVWVeKmIb.veVFw0SX(arrayList3);
            }
            if (set2 == null) {
                set2 = u3kuG.ADIKda;
            }
            linkedHashMap.put(str2, set2);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            String str3 = (String) obj3;
            str3.getClass();
            String substring2 = (str3.startsWith("pin:") && (rinpGNjq6 = FrFCZD.rinpGNjq6((substring = str3.substring(4)), ':', 0, false, 6)) > 0) ? substring.substring(0, rinpGNjq6) : null;
            Map map = (Map) cg2ol92z7.get(str3);
            if (map != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    String str4 = (String) entry.getKey();
                    if (substring2 != null && (set = (Set) linkedHashMap.get(str4)) != null && set.contains(substring2)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                if (linkedHashMap2.size() != map.size()) {
                    map.size();
                    linkedHashMap2.size();
                    if (linkedHashMap2.isEmpty()) {
                        cg2ol92z7.remove(str3);
                    } else {
                        cg2ol92z7.put(str3, linkedHashMap2);
                    }
                }
            }
        }
    }

    public static final List HyZdy(Gs0LuPN gs0LuPN, String str) {
        owCtUf LyrUgTu = gs0LuPN.LyrUgTu(str);
        if (LyrUgTu == null) {
            return iSrlW8ZYG.ADIKda;
        }
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return arrayList;
            }
            arrayList.add(u7AVZt5(LyrUgTu.ul9uLJUM(vga4y9fVar.nextInt()), d24Zke.BEZIER, 80.0d));
        }
    }

    public static Gs0LuPN IexGxNR(ib3rYY ib3ryy) {
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        boolean Ads_z = ib3ryy.f6rOkeW;
        List<q6SFg92> list = ib3ryy.ADIKda;
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        if (!Ads_z) {
            linkedHashMap.put("enabled", Boolean.FALSE);
        }
        Object obj = ib3ryy.whjgU;
        if (obj != null) {
            gs0LuPN.v1apS(obj, "mesh");
        }
        gs0LuPN.LjzdkTaiR("expansion", BeCsUfuE(ib3ryy.ezDzCv6));
        linkedHashMap.put("density", Integer.valueOf(ib3ryy.ul9uLJUM));
        Long l = ib3ryy.l844Z;
        if (l != null) {
            linkedHashMap.put("refUs", Long.valueOf(l.longValue()));
        }
        long j = ib3ryy.UgSSdblux;
        if (j != 0) {
            linkedHashMap.put("refMs", Long.valueOf(j));
        }
        linkedHashMap.put("sig", Long.valueOf(ib3ryy.HFMOOd6dn));
        owCtUf owctuf = new owCtUf();
        for (u6rhnCywH u6rhncywh : ib3ryy.pCMOplmOO) {
            Gs0LuPN gs0LuPN2 = new Gs0LuPN();
            String str = u6rhncywh.f6rOkeW;
            Map map = u6rhncywh.ADIKda;
            gs0LuPN2.v1apS(str, "id");
            gs0LuPN2.v1apS(u6rhncywh.whjgU, "name");
            gs0LuPN2.v1apS(u6rhncywh.ezDzCv6.name(), "kind");
            gs0LuPN2.LjzdkTaiR("rx", BeCsUfuE(u6rhncywh.ul9uLJUM));
            gs0LuPN2.LjzdkTaiR("ry", BeCsUfuE(u6rhncywh.l844Z));
            gs0LuPN2.LjzdkTaiR("x", BeCsUfuE(u6rhncywh.UgSSdblux));
            gs0LuPN2.LjzdkTaiR("y", BeCsUfuE(u6rhncywh.HFMOOd6dn));
            if (!u6rhncywh.pCMOplmOO) {
                gs0LuPN2.f6rOkeW.put("bound", Boolean.FALSE);
            }
            if (!map.isEmpty()) {
                Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                for (Map.Entry entry : map.entrySet()) {
                    gs0LuPN3.LjzdkTaiR((String) entry.getKey(), BeCsUfuE(((Number) entry.getValue()).floatValue()));
                }
                gs0LuPN2.v1apS(gs0LuPN3, "params");
            }
            kyNQXH7st kynqxh7st = u6rhncywh.AAWjF6fH;
            if (kynqxh7st != null) {
                WEjjVK wEjjVK = kynqxh7st.whjgU;
                Gs0LuPN gs0LuPN4 = new Gs0LuPN();
                gs0LuPN4.v1apS(kynqxh7st.f6rOkeW, "t");
                gs0LuPN4.LjzdkTaiR("a", BeCsUfuE(wEjjVK.f6rOkeW));
                gs0LuPN4.LjzdkTaiR("Ads_b", BeCsUfuE(wEjjVK.whjgU));
                gs0LuPN4.LjzdkTaiR("c", BeCsUfuE(wEjjVK.ezDzCv6));
                gs0LuPN4.LjzdkTaiR("d", BeCsUfuE(wEjjVK.ul9uLJUM));
                gs0LuPN4.LjzdkTaiR("x", BeCsUfuE(wEjjVK.l844Z));
                gs0LuPN4.LjzdkTaiR("y", BeCsUfuE(wEjjVK.UgSSdblux));
                gs0LuPN2.v1apS(gs0LuPN4, "lk");
            }
            owctuf.LyrUgTu(gs0LuPN2);
        }
        gs0LuPN.v1apS(owctuf, "pins");
        if (!list.isEmpty()) {
            owCtUf owctuf2 = new owCtUf();
            for (q6SFg92 q6sfg92 : list) {
                Gs0LuPN gs0LuPN5 = new Gs0LuPN();
                gs0LuPN5.v1apS(q6sfg92.f6rOkeW, "id");
                gs0LuPN5.v1apS(q6sfg92.whjgU, "name");
                boolean z2 = q6sfg92.ezDzCv6;
                LinkedHashMap linkedHashMap2 = gs0LuPN5.f6rOkeW;
                if (!z2) {
                    linkedHashMap2.put("enabled", Boolean.FALSE);
                }
                owCtUf owctuf3 = new owCtUf();
                Iterator it = q6sfg92.ul9uLJUM.iterator();
                while (it.hasNext()) {
                    owctuf3.LyrUgTu((String) it.next());
                }
                gs0LuPN5.v1apS(owctuf3, "pins");
                gs0LuPN5.LjzdkTaiR("speed", BeCsUfuE(q6sfg92.l844Z));
                gs0LuPN5.LjzdkTaiR("angle", BeCsUfuE(q6sfg92.UgSSdblux));
                gs0LuPN5.LjzdkTaiR("wave", BeCsUfuE(q6sfg92.HFMOOd6dn));
                gs0LuPN5.LjzdkTaiR("falloff", BeCsUfuE(q6sfg92.pCMOplmOO));
                float f = q6sfg92.ADIKda;
                if (f != TimelineKeyframeEngine.ezDzCv6) {
                    gs0LuPN5.LjzdkTaiR("random", BeCsUfuE(f));
                }
                int i = q6sfg92.AAWjF6fH;
                if (i != 0) {
                    linkedHashMap2.put("seed", Integer.valueOf(i));
                }
                if (!q6sfg92.QVd7WzeM) {
                    linkedHashMap2.put("lockRoot", Boolean.FALSE);
                }
                vuVu21O4x vuvu21o4x = q6sfg92.ETXmI;
                if (vuvu21o4x != vuVu21O4x.WAVE) {
                    gs0LuPN5.v1apS(vuvu21o4x.name(), "mode");
                    gs0LuPN5.LjzdkTaiR("stiffness", BeCsUfuE(q6sfg92.yzolvGg));
                    gs0LuPN5.LjzdkTaiR("drag", BeCsUfuE(q6sfg92.LyrUgTu));
                    gs0LuPN5.LjzdkTaiR("gravity", BeCsUfuE(q6sfg92.wZgCypW));
                    gs0LuPN5.LjzdkTaiR("wind", BeCsUfuE(q6sfg92.K9OlLG));
                }
                owctuf2.LyrUgTu(gs0LuPN5);
            }
            gs0LuPN.v1apS(owctuf2, "sways");
        }
        return gs0LuPN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List JDp16(owCtUf owctuf) {
        Object qTFpCLH;
        Object obj;
        iSrlW8ZYG isrlw8zyg;
        Map map;
        Map map2;
        Iterator it;
        String str;
        EXaioM eXaioM;
        l7wYZH l7wyzh;
        iSrlW8ZYG isrlw8zyg2;
        dihi0xo dihi0xoVar;
        Map map3;
        Long l;
        dihi0xo dihi0xoVar2;
        dihi0xo dihi0xoVar3;
        owCtUf owctuf2;
        Iterator it2;
        LQieKsISC lQieKsISC;
        String str2;
        uheUD uheud;
        owCtUf owctuf3 = owctuf;
        iSrlW8ZYG isrlw8zyg3 = iSrlW8ZYG.ADIKda;
        if (owctuf3 == null) {
            return isrlw8zyg3;
        }
        boolean Ads_z = false;
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, owctuf3.f6rOkeW.size());
        ArrayList arrayList = new ArrayList();
        Iterator it3 = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it3;
            if (!vga4y9fVar.QVd7WzeM) {
                return arrayList;
            }
            Gs0LuPN AAWjF6fH = owctuf3.AAWjF6fH(vga4y9fVar.nextInt());
            if (AAWjF6fH == null) {
                isrlw8zyg = isrlw8zyg3;
                it = it3;
                l7wyzh = null;
            } else {
                String rj2oTU = AAWjF6fH.rj2oTU("id", "");
                if (rj2oTU.length() == 0) {
                    rj2oTU = EffectDef_yk.UhKhm3qDn();
                }
                String str3 = rj2oTU;
                String rj2oTU2 = AAWjF6fH.rj2oTU("name", "Mask");
                List ul9uLJUM = ul9uLJUM(AAWjF6fH.LyrUgTu("contours"));
                try {
                    qTFpCLH = etFoia.valueOf(AAWjF6fH.rj2oTU("fillRule", ""));
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                Object obj2 = etFoia.NON_ZERO;
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    qTFpCLH = obj2;
                }
                etFoia etfoia = (etFoia) qTFpCLH;
                muFML4 mufml4 = jKjpnh.Companion;
                String rj2oTU3 = AAWjF6fH.rj2oTU("mode", "");
                mufml4.getClass();
                Iterator<E> it4 = jKjpnh.f6rOkeW().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it4.next();
                    if (EffectDef_kpF3wsvz.efpUr(((jKjpnh) obj).name(), rj2oTU3)) {
                        break;
                    }
                }
                jKjpnh jkjpnh = (jKjpnh) obj;
                if (jkjpnh == null) {
                    jkjpnh = jKjpnh.ADD;
                }
                boolean QVd7WzeM = AAWjF6fH.QVd7WzeM("inverted", Ads_z);
                Gs0LuPN wZgCypW = AAWjF6fH.wZgCypW("params");
                LQieKsISC lQieKsISC2 = LQieKsISC.ADIKda;
                if (wZgCypW != null) {
                    CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
                    Iterator AAWjF6fH2 = wZgCypW.AAWjF6fH();
                    while (AAWjF6fH2.hasNext()) {
                        String str4 = (String) AAWjF6fH2.next();
                        cg2ol92z7.put(str4, Float.valueOf((float) wZgCypW.ETXmI(str4, Double.NaN)));
                        isrlw8zyg3 = isrlw8zyg3;
                    }
                    isrlw8zyg = isrlw8zyg3;
                    map = cg2ol92z7.whjgU();
                } else {
                    isrlw8zyg = isrlw8zyg3;
                    map = lQieKsISC2;
                }
                Gs0LuPN wZgCypW2 = AAWjF6fH.wZgCypW("roto");
                if (wZgCypW2 != null) {
                    owCtUf LyrUgTu = wZgCypW2.LyrUgTu("strokes");
                    if (LyrUgTu != null) {
                        yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it5 = rinpGNjq62.iterator();
                        while (true) {
                            vga4y9f vga4y9fVar2 = (vga4y9f) it5;
                            map2 = map;
                            if (!vga4y9fVar2.QVd7WzeM) {
                                break;
                            }
                            Gs0LuPN AAWjF6fH3 = LyrUgTu.AAWjF6fH(vga4y9fVar2.nextInt());
                            if (AAWjF6fH3 == null) {
                                owctuf2 = LyrUgTu;
                                it2 = it5;
                                lQieKsISC = lQieKsISC2;
                                str2 = str3;
                                uheud = null;
                            } else {
                                owCtUf LyrUgTu2 = AAWjF6fH3.LyrUgTu("p");
                                owctuf2 = LyrUgTu;
                                int size = (LyrUgTu2 != null ? LyrUgTu2.f6rOkeW.size() : 0) / 2;
                                it2 = it5;
                                lQieKsISC = lQieKsISC2;
                                str2 = str3;
                                long VqSO4Lt = AAWjF6fH3.VqSO4Lt(0L, "t");
                                boolean QVd7WzeM2 = AAWjF6fH3.QVd7WzeM("fg", true);
                                float ETXmI = (float) AAWjF6fH3.ETXmI("r", 10.0d);
                                float[] fArr = new float[size];
                                int i = 0;
                                while (i < size) {
                                    LyrUgTu2.getClass();
                                    int i2 = i;
                                    fArr[i2] = (float) LyrUgTu2.whjgU(i * 2);
                                    i = i2 + 1;
                                }
                                float[] fArr2 = new float[size];
                                int i3 = 0;
                                while (i3 < size) {
                                    LyrUgTu2.getClass();
                                    fArr2[i3] = (float) LyrUgTu2.whjgU((i3 * 2) + 1);
                                    i3++;
                                    size = size;
                                    ETXmI = ETXmI;
                                    fArr = fArr;
                                }
                                uheud = new uheUD(VqSO4Lt, QVd7WzeM2, ETXmI, fArr, fArr2);
                            }
                            if (uheud != null) {
                                arrayList2.add(uheud);
                            }
                            map = map2;
                            LyrUgTu = owctuf2;
                            it5 = it2;
                            str3 = str2;
                            lQieKsISC2 = lQieKsISC;
                        }
                        isrlw8zyg2 = arrayList2;
                    } else {
                        map2 = map;
                        isrlw8zyg2 = isrlw8zyg;
                    }
                    LQieKsISC lQieKsISC3 = lQieKsISC2;
                    str = str3;
                    String rj2oTU4 = wZgCypW2.rj2oTU("mattes", "");
                    String str5 = rj2oTU4.length() == 0 ? null : rj2oTU4;
                    float ETXmI2 = (float) wZgCypW2.ETXmI("edge", 50.0d);
                    float ETXmI3 = (float) wZgCypW2.ETXmI("smoothing", 0.0d);
                    if (wZgCypW2.f6rOkeW.containsKey("base")) {
                        it = it3;
                        Long valueOf = Long.valueOf(wZgCypW2.VqSO4Lt(0L, "base"));
                        Gs0LuPN wZgCypW3 = wZgCypW2.wZgCypW("tracked");
                        if (wZgCypW3 != null) {
                            LinkedHashMap linkedHashMap = wZgCypW3.f6rOkeW;
                            dihi0xoVar = new dihi0xo(linkedHashMap.containsKey("from") ? wZgCypW3.VqSO4Lt(0L, "from") : Long.MIN_VALUE, linkedHashMap.containsKey("to") ? wZgCypW3.VqSO4Lt(0L, "to") : Long.MAX_VALUE);
                        } else {
                            dihi0xoVar = null;
                        }
                        eXaioM = new EXaioM(isrlw8zyg2, str5, ETXmI2, ETXmI3, valueOf, dihi0xoVar);
                    } else {
                        Gs0LuPN wZgCypW4 = wZgCypW2.wZgCypW("propagated");
                        if (wZgCypW4 != null) {
                            CG2OL92Z7 cg2ol92z72 = new CG2OL92Z7();
                            Iterator AAWjF6fH4 = wZgCypW4.AAWjF6fH();
                            while (AAWjF6fH4.hasNext()) {
                                String str6 = (String) AAWjF6fH4.next();
                                Long lfEweIeJ = IfHYK.lfEweIeJ(str6);
                                if (lfEweIeJ != null) {
                                    cg2ol92z72.put(Long.valueOf(lfEweIeJ.longValue()), Integer.valueOf(wZgCypW4.yzolvGg(0, str6)));
                                }
                            }
                            map3 = cg2ol92z72.whjgU();
                        } else {
                            map3 = lQieKsISC3;
                        }
                        EXaioM eXaioM2 = new EXaioM(isrlw8zyg2, str5, ETXmI2, ETXmI3, 48);
                        Iterator<E> it6 = isrlw8zyg2.iterator();
                        if (it6.hasNext()) {
                            Long valueOf2 = Long.valueOf(((uheUD) it6.next()).f6rOkeW);
                            while (it6.hasNext()) {
                                Long valueOf3 = Long.valueOf(((uheUD) it6.next()).f6rOkeW);
                                if (valueOf2.compareTo(valueOf3) > 0) {
                                    valueOf2 = valueOf3;
                                }
                            }
                            l = valueOf2;
                        } else {
                            l = null;
                        }
                        if (l != null) {
                            long longValue = l.longValue();
                            if (str5 == null) {
                                it = it3;
                                dihi0xoVar3 = null;
                            } else {
                                if (map3.isEmpty()) {
                                    dihi0xoVar2 = new dihi0xo(longValue, longValue);
                                    it = it3;
                                } else {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    Iterator it7 = eXaioM2.f6rOkeW.iterator();
                                    while (it7.hasNext()) {
                                        Object next = it7.next();
                                        Iterator it8 = it3;
                                        Iterator it9 = it7;
                                        Long valueOf4 = Long.valueOf(((uheUD) next).f6rOkeW);
                                        Object obj3 = linkedHashMap2.get(valueOf4);
                                        if (obj3 == null) {
                                            obj3 = new ArrayList();
                                            linkedHashMap2.put(valueOf4, obj3);
                                        }
                                        ((List) obj3).add(next);
                                        it7 = it9;
                                        it3 = it8;
                                    }
                                    it = it3;
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(P70L5.ABtCvv(linkedHashMap2.size()));
                                    for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                        linkedHashMap3.put(entry.getKey(), Integer.valueOf(entry.getValue().hashCode()));
                                    }
                                    LinkedHashSet AAWjF6fH5 = MediaCodec_L8WylxF6.AAWjF6fH(linkedHashMap3.keySet(), map3.keySet());
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj4 : AAWjF6fH5) {
                                        long longValue2 = ((Number) obj4).longValue();
                                        if (!EffectDef_kpF3wsvz.efpUr(linkedHashMap3.get(Long.valueOf(longValue2)), map3.get(Long.valueOf(longValue2)))) {
                                            arrayList3.add(obj4);
                                        }
                                    }
                                    Long l2 = (Long) BVWVeKmIb.OOSfM96gc(arrayList3);
                                    dihi0xoVar2 = l2 == null ? dihi0xo.ezDzCv6 : l2.longValue() <= longValue ? new dihi0xo(longValue, longValue) : new dihi0xo(Long.MIN_VALUE, l2.longValue() - 1);
                                }
                                dihi0xoVar3 = dihi0xoVar2;
                            }
                            eXaioM2 = EXaioM.whjgU(eXaioM2, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l, dihi0xoVar3, 15);
                        } else {
                            it = it3;
                        }
                        eXaioM = eXaioM2;
                    }
                } else {
                    map2 = map;
                    it = it3;
                    str = str3;
                    eXaioM = null;
                }
                l7wyzh = new l7wYZH(str, rj2oTU2, ul9uLJUM, etfoia, jkjpnh, QVd7WzeM, map2, eXaioM);
            }
            if (l7wyzh != null) {
                arrayList.add(l7wyzh);
            }
            owctuf3 = owctuf;
            isrlw8zyg3 = isrlw8zyg;
            it3 = it;
            Ads_z = false;
        }
    }

    public static owCtUf Je7HgT(List list) {
        owCtUf owctuf;
        Iterator it;
        Timeline_xsf5Ve8AE xsf5ve8ae;
        Gs0LuPN gs0LuPN;
        Map map;
        Map map2;
        String str;
        List list2;
        Gs0LuPN gs0LuPN2;
        Gs0LuPN gs0LuPN3;
        String str2;
        String str3;
        owCtUf owctuf2 = new owCtUf();
        for (Iterator it2 = list.iterator(); it2.hasNext(); it2 = it) {
            Timeline_xsf5Ve8AE xsf5ve8ae2 = (Timeline_xsf5Ve8AE) it2.next();
            Gs0LuPN gs0LuPN4 = new Gs0LuPN();
            String str4 = xsf5ve8ae2.f6rOkeW;
            Map map3 = xsf5ve8ae2.ADIKda;
            Map map4 = xsf5ve8ae2.pCMOplmOO;
            String str5 = "id";
            gs0LuPN4.v1apS(str4, "id");
            gs0LuPN4.v1apS(xsf5ve8ae2.whjgU, "name");
            gs0LuPN4.v1apS(xsf5ve8ae2.ezDzCv6.name(), "animatorType");
            Boolean valueOf = Boolean.valueOf(xsf5ve8ae2.ul9uLJUM);
            LinkedHashMap linkedHashMap = gs0LuPN4.f6rOkeW;
            linkedHashMap.put("isEnabled", valueOf);
            linkedHashMap.put("reverse", Boolean.valueOf(xsf5ve8ae2.l844Z));
            gs0LuPN4.LjzdkTaiR("strength", xsf5ve8ae2.AAWjF6fH);
            gs0LuPN4.LjzdkTaiR("delayMs", xsf5ve8ae2.QVd7WzeM);
            gs0LuPN4.v1apS(nRQYckxJL(xsf5ve8ae2.ETXmI), "strengthKfs");
            gs0LuPN4.v1apS(nRQYckxJL(xsf5ve8ae2.yzolvGg), "delayKeyframes");
            gs0LuPN4.LjzdkTaiR("fromOpacity", xsf5ve8ae2.LyrUgTu);
            gs0LuPN4.LjzdkTaiR("fromPositionX", xsf5ve8ae2.wZgCypW);
            gs0LuPN4.LjzdkTaiR("fromPositionY", xsf5ve8ae2.K9OlLG);
            gs0LuPN4.LjzdkTaiR("fromPositionZ", xsf5ve8ae2.VqSO4Lt);
            gs0LuPN4.LjzdkTaiR("fromScale", xsf5ve8ae2.qLct9R1Ik);
            gs0LuPN4.LjzdkTaiR("fromScaleY", xsf5ve8ae2.rj2oTU);
            linkedHashMap.put("scaleSeparated", Boolean.valueOf(xsf5ve8ae2.kYyJL6z));
            gs0LuPN4.LjzdkTaiR("fromRotation", xsf5ve8ae2.rGxYDgGQl);
            gs0LuPN4.LjzdkTaiR("fromRotationX", xsf5ve8ae2.O6GpiiET);
            gs0LuPN4.LjzdkTaiR("fromRotationY", xsf5ve8ae2.v1apS);
            gs0LuPN4.LjzdkTaiR("fromTracking", xsf5ve8ae2.LjzdkTaiR);
            gs0LuPN4.LjzdkTaiR("wigglePositionX", xsf5ve8ae2.u7AVZt5);
            gs0LuPN4.LjzdkTaiR("wigglePositionY", xsf5ve8ae2.nccOKIk2y);
            gs0LuPN4.LjzdkTaiR("wiggleScale", xsf5ve8ae2.efpUr);
            gs0LuPN4.LjzdkTaiR("wiggleRotation", xsf5ve8ae2.wG8XtF);
            gs0LuPN4.LjzdkTaiR("wiggleSpeed", xsf5ve8ae2.YjE2wtb2);
            gs0LuPN4.LjzdkTaiR("wiggleHold", xsf5ve8ae2.wDcZsq);
            linkedHashMap.put("wiggleSeed", Integer.valueOf(xsf5ve8ae2.JDp16));
            if (xsf5ve8ae2.l844Z()) {
                gs0LuPN4.v1apS(xsf5ve8ae2.UgSSdblux.name(), "kind");
                OfhZnUJa ofhZnUJa = xsf5ve8ae2.HFMOOd6dn;
                Gs0LuPN gs0LuPN5 = new Gs0LuPN();
                IjaeLF ijaeLF = IjaeLF.BEFORE_AND_AFTER;
                U3IbN2i u3IbN2i = U3IbN2i.PRESERVE_CASE_AND_DIGITS;
                shc8cS shc8cs = shc8cS.PERCENTAGE;
                YUcJTl yUcJTl = YUcJTl.CHARACTERS;
                uWIsa4O uwisa4o = uWIsa4O.ADD;
                QnTFb4O qnTFb4O = QnTFb4O.SQUARE;
                uWIsa4O uwisa4o2 = uWIsa4O.INTERSECT;
                ijaeLF.getClass();
                u3IbN2i.getClass();
                shc8cs.getClass();
                yUcJTl.getClass();
                uwisa4o.getClass();
                qnTFb4O.getClass();
                uwisa4o2.getClass();
                it = it2;
                owCtUf owctuf3 = new owCtUf();
                Da39ps whjgU2 = WelpCxzvB.whjgU();
                map = map3;
                ArrayList arrayList = new ArrayList();
                for (Object obj : whjgU2) {
                    Map map5 = map4;
                    owCtUf owctuf4 = owctuf2;
                    String str6 = str5;
                    if (ofhZnUJa.f6rOkeW.contains((WelpCxzvB) obj)) {
                        arrayList.add(obj);
                    }
                    map4 = map5;
                    owctuf2 = owctuf4;
                    str5 = str6;
                }
                owctuf = owctuf2;
                map2 = map4;
                str = str5;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    owctuf3.LyrUgTu(((WelpCxzvB) obj2).name());
                }
                gs0LuPN5.v1apS(owctuf3, "props");
                boolean Ads_z = ofhZnUJa.whjgU;
                List list3 = ofhZnUJa.VqSO4Lt;
                List list4 = ofhZnUJa.K9OlLG;
                String str7 = ofhZnUJa.QVd7WzeM;
                LinkedHashMap linkedHashMap2 = gs0LuPN5.f6rOkeW;
                if (Ads_z) {
                    list2 = list3;
                    linkedHashMap2.put("perChar3D", Boolean.valueOf(Ads_z));
                } else {
                    list2 = list3;
                }
                IjaeLF ijaeLF2 = ofhZnUJa.ezDzCv6;
                if (ijaeLF2 != ijaeLF) {
                    gs0LuPN5.v1apS(ijaeLF2.name(), "trackingType");
                }
                U3IbN2i u3IbN2i2 = ofhZnUJa.ul9uLJUM;
                if (u3IbN2i2 != u3IbN2i) {
                    gs0LuPN5.v1apS(u3IbN2i2.name(), "characterRange");
                }
                boolean z2 = ofhZnUJa.l844Z;
                if (!z2) {
                    linkedHashMap2.put("hasRange", Boolean.valueOf(z2));
                }
                shc8cS shc8cs2 = ofhZnUJa.UgSSdblux;
                if (shc8cs2 != shc8cs) {
                    gs0LuPN5.v1apS(shc8cs2.name(), "units");
                }
                YUcJTl yUcJTl2 = ofhZnUJa.HFMOOd6dn;
                if (yUcJTl2 != yUcJTl) {
                    gs0LuPN5.v1apS(yUcJTl2.name(), "basedOn");
                }
                uWIsa4O uwisa4o3 = ofhZnUJa.pCMOplmOO;
                if (uwisa4o3 != uwisa4o) {
                    gs0LuPN5.v1apS(uwisa4o3.name(), "mode");
                }
                QnTFb4O qnTFb4O2 = ofhZnUJa.ADIKda;
                if (qnTFb4O2 != qnTFb4O) {
                    gs0LuPN5.v1apS(qnTFb4O2.name(), "shape");
                }
                boolean z3 = ofhZnUJa.AAWjF6fH;
                if (z3) {
                    linkedHashMap2.put("randomize", Boolean.valueOf(z3));
                }
                String str8 = "amountExpr";
                if (!EffectDef_kpF3wsvz.efpUr(str7, "")) {
                    gs0LuPN5.v1apS(str7, "amountExpr");
                }
                boolean Ads_z4 = ofhZnUJa.ETXmI;
                if (Ads_z4) {
                    linkedHashMap2.put("hasWiggly", Boolean.valueOf(Ads_z4));
                }
                uWIsa4O uwisa4o4 = ofhZnUJa.yzolvGg;
                if (uwisa4o4 != uwisa4o2) {
                    gs0LuPN5.v1apS(uwisa4o4.name(), "wigMode");
                }
                YUcJTl yUcJTl3 = ofhZnUJa.LyrUgTu;
                if (yUcJTl3 != yUcJTl) {
                    gs0LuPN5.v1apS(yUcJTl3.name(), "wigBasedOn");
                }
                boolean z5 = ofhZnUJa.wZgCypW;
                String str9 = "lockDims";
                if (z5) {
                    linkedHashMap2.put("lockDims", Boolean.valueOf(z5));
                }
                if (list4.isEmpty()) {
                    xsf5ve8ae = xsf5ve8ae2;
                    gs0LuPN2 = gs0LuPN4;
                    gs0LuPN3 = gs0LuPN5;
                } else {
                    owCtUf owctuf5 = new owCtUf();
                    Iterator it3 = list4.iterator();
                    while (it3.hasNext()) {
                        QardIN qardIN = (QardIN) it3.next();
                        Gs0LuPN gs0LuPN6 = new Gs0LuPN();
                        w2wd8d w2wd8dVar = qardIN.f6rOkeW;
                        Iterator it4 = it3;
                        String str10 = qardIN.AAWjF6fH;
                        Timeline_xsf5Ve8AE xsf5ve8ae3 = xsf5ve8ae2;
                        String str11 = qardIN.pCMOplmOO;
                        Gs0LuPN gs0LuPN7 = gs0LuPN4;
                        int i2 = qardIN.whjgU;
                        uWIsa4O uwisa4o5 = w2wd8dVar == w2wd8d.RANGE ? uWIsa4O.ADD : uWIsa4O.INTERSECT;
                        YUcJTl yUcJTl4 = YUcJTl.CHARACTERS;
                        Gs0LuPN gs0LuPN8 = gs0LuPN5;
                        shc8cS shc8cs3 = shc8cS.PERCENTAGE;
                        owCtUf owctuf6 = owctuf5;
                        QnTFb4O qnTFb4O3 = QnTFb4O.SQUARE;
                        w2wd8dVar.getClass();
                        uwisa4o5.getClass();
                        yUcJTl4.getClass();
                        shc8cs3.getClass();
                        qnTFb4O3.getClass();
                        String str12 = str9;
                        gs0LuPN6.v1apS(qardIN.f6rOkeW.name(), "type");
                        Integer valueOf2 = Integer.valueOf(i2);
                        String str13 = str8;
                        LinkedHashMap linkedHashMap3 = gs0LuPN6.f6rOkeW;
                        linkedHashMap3.put("slot", valueOf2);
                        uWIsa4O uwisa4o6 = qardIN.ezDzCv6;
                        if (uwisa4o6 != uwisa4o5) {
                            gs0LuPN6.v1apS(uwisa4o6.name(), "mode");
                        }
                        YUcJTl yUcJTl5 = qardIN.ul9uLJUM;
                        if (yUcJTl5 != yUcJTl4) {
                            gs0LuPN6.v1apS(yUcJTl5.name(), "basedOn");
                        }
                        shc8cS shc8cs4 = qardIN.l844Z;
                        if (shc8cs4 != shc8cs3) {
                            gs0LuPN6.v1apS(shc8cs4.name(), "units");
                        }
                        QnTFb4O qnTFb4O4 = qardIN.UgSSdblux;
                        if (qnTFb4O4 != qnTFb4O3) {
                            gs0LuPN6.v1apS(qnTFb4O4.name(), "shape");
                        }
                        boolean z6 = qardIN.HFMOOd6dn;
                        if (z6) {
                            linkedHashMap3.put("randomize", Boolean.valueOf(z6));
                        }
                        if (EffectDef_kpF3wsvz.efpUr(str11, "")) {
                            str2 = str13;
                        } else {
                            str2 = str13;
                            gs0LuPN6.v1apS(str11, str2);
                        }
                        boolean z7 = qardIN.ADIKda;
                        if (z7) {
                            str3 = str12;
                            linkedHashMap3.put(str3, Boolean.valueOf(z7));
                        } else {
                            str3 = str12;
                        }
                        if (!EffectDef_kpF3wsvz.efpUr(str10, "selectorValue * textIndex / textTotal")) {
                            gs0LuPN6.v1apS(str10, "expression");
                        }
                        owctuf6.LyrUgTu(gs0LuPN6);
                        str8 = str2;
                        str9 = str3;
                        it3 = it4;
                        gs0LuPN4 = gs0LuPN7;
                        gs0LuPN5 = gs0LuPN8;
                        owctuf5 = owctuf6;
                        xsf5ve8ae2 = xsf5ve8ae3;
                    }
                    xsf5ve8ae = xsf5ve8ae2;
                    gs0LuPN2 = gs0LuPN4;
                    gs0LuPN3 = gs0LuPN5;
                    gs0LuPN3.v1apS(owctuf5, "selectors");
                }
                if (!list2.isEmpty()) {
                    owCtUf owctuf7 = new owCtUf();
                    Iterator it5 = list2.iterator();
                    while (it5.hasNext()) {
                        owctuf7.LyrUgTu((String) it5.next());
                    }
                    gs0LuPN3.v1apS(owctuf7, "order");
                }
                gs0LuPN = gs0LuPN2;
                gs0LuPN.v1apS(gs0LuPN3, "ae");
            } else {
                owctuf = owctuf2;
                it = it2;
                xsf5ve8ae = xsf5ve8ae2;
                gs0LuPN = gs0LuPN4;
                map = map3;
                map2 = map4;
                str = "id";
            }
            if (!map2.isEmpty()) {
                Gs0LuPN gs0LuPN9 = new Gs0LuPN();
                Iterator it6 = map2.entrySet().iterator();
                while (it6.hasNext()) {
                    gs0LuPN9.LjzdkTaiR(((ixQaRVkBD) ((Map.Entry) it6.next()).getKey()).name(), ((Number) r3.getValue()).floatValue());
                }
                gs0LuPN.v1apS(gs0LuPN9, "extraValues");
            }
            if (!map.isEmpty()) {
                Gs0LuPN gs0LuPN10 = new Gs0LuPN();
                for (Map.Entry entry : map.entrySet()) {
                    gs0LuPN10.v1apS(nRQYckxJL((List) entry.getValue()), ((ixQaRVkBD) entry.getKey()).name());
                }
                gs0LuPN.v1apS(gs0LuPN10, "extraKfs");
            }
            Timeline_xsf5Ve8AE xsf5ve8ae4 = xsf5ve8ae;
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.rDKpR1), "fromOpacityKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.lfEweIeJ), "fromPositionXKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.j8bBm6Bc), "fromPositionYKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.Nz1TwXGk), "fromPositionZKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.IexGxNR), "fromScaleKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.BeCsUfuE), "fromScaleYKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.jFnKp), "fromRotationKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.HyZdy), "fromRotationXKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.DeqBrqJkz), "fromRotationYKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.nxY6Wnl), "fromTrackingKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.vnhhF08tq), "wigglePositionXKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.udFZ2CUi), "wigglePositionYKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.NypfFTf), "wiggleScaleKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.w1oFEcp8), "wiggleRotationKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.UhKhm3qDn), "wiggleSpeedKfs");
            gs0LuPN.v1apS(nRQYckxJL(xsf5ve8ae4.EdgpIq), "wiggleHoldKfs");
            owCtUf owctuf8 = new owCtUf();
            for (All7tMVsF all7tMVsF : xsf5ve8ae4.ABtCvv) {
                Gs0LuPN gs0LuPN11 = new Gs0LuPN();
                String str14 = all7tMVsF.f6rOkeW;
                eN7m3vlA en7m3vla = all7tMVsF.l844Z;
                eN7m3vlA en7m3vla2 = all7tMVsF.ul9uLJUM;
                gs0LuPN11.v1apS(str14, str);
                gs0LuPN11.f6rOkeW.put("timeMs", Long.valueOf(all7tMVsF.whjgU));
                gs0LuPN11.LjzdkTaiR("progress", all7tMVsF.ezDzCv6);
                gs0LuPN11.LjzdkTaiR("easeOutTx", en7m3vla2.f6rOkeW);
                gs0LuPN11.LjzdkTaiR("easeOutTy", en7m3vla2.whjgU);
                gs0LuPN11.LjzdkTaiR("easeInTx", en7m3vla.f6rOkeW);
                gs0LuPN11.LjzdkTaiR("easeInTy", en7m3vla.whjgU);
                owctuf8.LyrUgTu(gs0LuPN11);
            }
            gs0LuPN.v1apS(owctuf8, "keyframes");
            owctuf2 = owctuf;
            owctuf2.LyrUgTu(gs0LuPN);
        }
        return owctuf2;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0359 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Map K9OlLG(Gs0LuPN gs0LuPN) {
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        owCtUf owctuf;
        Iterator it3;
        Gs0LuPN wZgCypW;
        String rj2oTU;
        HyAptSK hyAptSK;
        Iterator AAWjF6fH;
        Iterator it4;
        owCtUf owctuf2;
        Iterator it5;
        Iterator AAWjF6fH2;
        Gs0LuPN gs0LuPN2 = gs0LuPN;
        if (gs0LuPN2 == null) {
            return LQieKsISC.ADIKda;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator AAWjF6fH3 = gs0LuPN2.AAWjF6fH();
        while (AAWjF6fH3.hasNext()) {
            String str = (String) AAWjF6fH3.next();
            owCtUf LyrUgTu = gs0LuPN2.LyrUgTu(str);
            if (LyrUgTu == null) {
                it = AAWjF6fH3;
            } else {
                yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
                ArrayList arrayList2 = new ArrayList();
                Iterator it6 = rinpGNjq6.iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it6;
                    if (!vga4y9fVar.QVd7WzeM) {
                        break;
                    }
                    Gs0LuPN AAWjF6fH4 = LyrUgTu.AAWjF6fH(vga4y9fVar.nextInt());
                    if (AAWjF6fH4 != null) {
                        String rj2oTU2 = AAWjF6fH4.rj2oTU("specId", "");
                        String str2 = !FrFCZD.M2b6zB(rj2oTU2) ? rj2oTU2 : null;
                        if (str2 != null && (EffectDef_X5eGk7w.whjgU(str2) != null || t1WXl4G.whjgU.ezDzCv6(str2))) {
                            Gs0LuPN wZgCypW2 = AAWjF6fH4.wZgCypW("values");
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            if (wZgCypW2 != null && (AAWjF6fH2 = wZgCypW2.AAWjF6fH()) != null) {
                                while (AAWjF6fH2.hasNext()) {
                                    String str3 = (String) AAWjF6fH2.next();
                                    linkedHashMap2.put(str3, Float.valueOf((float) wZgCypW2.ETXmI(str3, 0.0d)));
                                    arrayList2 = arrayList2;
                                }
                            }
                            arrayList = arrayList2;
                            if (str2.equals(YjmEfRzE3.f6rOkeW.f6rOkeW)) {
                                zL6kD zl6kd = zL6kD.f6rOkeW;
                                Set<String> keySet = linkedHashMap2.keySet();
                                if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                                    for (String str4 : keySet) {
                                        List<String> list = zL6kD.whjgU;
                                        if (list == null || !list.isEmpty()) {
                                            for (String str5 : list) {
                                                List list2 = zL6kD.ul9uLJUM;
                                                if (list2 == null || !list2.isEmpty()) {
                                                    Iterator it7 = list2.iterator();
                                                    while (it7.hasNext()) {
                                                        if (EffectDef_kpF3wsvz.efpUr(str4, str5 + ((String) it7.next()))) {
                                                            zL6kD zl6kd2 = zL6kD.f6rOkeW;
                                                            float[] fArr = zL6kD.l844Z;
                                                            List list3 = zL6kD.ul9uLJUM;
                                                            List<String> list4 = zL6kD.whjgU;
                                                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                                            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                                                String str6 = (String) entry.getKey();
                                                                if (list4 == null || !list4.isEmpty()) {
                                                                    for (String str7 : list4) {
                                                                        it4 = AAWjF6fH3;
                                                                        if (list3 == null || !list3.isEmpty()) {
                                                                            Iterator it8 = list3.iterator();
                                                                            while (it8.hasNext()) {
                                                                                owctuf2 = LyrUgTu;
                                                                                it5 = it6;
                                                                                if (EffectDef_kpF3wsvz.efpUr(str6, str7 + ((String) it8.next()))) {
                                                                                    break;
                                                                                }
                                                                                LyrUgTu = owctuf2;
                                                                                it6 = it5;
                                                                            }
                                                                        }
                                                                        AAWjF6fH3 = it4;
                                                                        LyrUgTu = LyrUgTu;
                                                                        it6 = it6;
                                                                    }
                                                                }
                                                                it4 = AAWjF6fH3;
                                                                owctuf2 = LyrUgTu;
                                                                it5 = it6;
                                                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                                                                AAWjF6fH3 = it4;
                                                                LyrUgTu = owctuf2;
                                                                it6 = it5;
                                                            }
                                                            it2 = AAWjF6fH3;
                                                            owctuf = LyrUgTu;
                                                            it3 = it6;
                                                            LinkedHashMap linkedHashMap4 = new LinkedHashMap(linkedHashMap3);
                                                            Iterator it9 = list4.iterator();
                                                            while (it9.hasNext()) {
                                                                String str8 = (String) it9.next();
                                                                float[] fArr2 = new float[3];
                                                                for (int i = 0; i < 3; i++) {
                                                                    Float f = (Float) linkedHashMap2.get(str8 + list3.get(i));
                                                                    fArr2[i] = f != null ? f.floatValue() : 0.0f;
                                                                }
                                                                float f2 = TimelineKeyframeEngine.ezDzCv6;
                                                                int i2 = 0;
                                                                while (true) {
                                                                    if (i2 >= 3) {
                                                                        break;
                                                                    }
                                                                    if (fArr2[i2] == TimelineKeyframeEngine.ezDzCv6) {
                                                                        i2++;
                                                                    } else {
                                                                        int length = fArr.length;
                                                                        int i3 = 0;
                                                                        int i4 = 0;
                                                                        while (i3 < length) {
                                                                            float f3 = fArr[i3];
                                                                            int i5 = i4 + 1;
                                                                            int i6 = i4 + 2;
                                                                            float[] fArr3 = fArr;
                                                                            linkedHashMap4.put(zL6kD.UgSSdblux(i6, str8), Float.valueOf(f3));
                                                                            String HFMOOd6dn = zL6kD.HFMOOd6dn(i6, str8);
                                                                            Iterator it10 = it9;
                                                                            List list5 = list3;
                                                                            float f4 = f3;
                                                                            int i7 = 0;
                                                                            while (i7 < 3) {
                                                                                int Ads_i8 = i7;
                                                                                float[] fArr4 = fArr2;
                                                                                f4 = v9PYFr2V.wG8XtF(fArr4[Ads_i8], (((float) Math.cos(EffectDef_p54LN8d.j8bBm6Bc(Math.abs(f3 - fArr3[i7]) / 0.5f, f2, 1.0f) * 3.1415927f)) * 0.5f) + 0.5f, 0.25f, f4);
                                                                                i7 = Ads_i8 + 1;
                                                                                fArr2 = fArr4;
                                                                                f2 = TimelineKeyframeEngine.ezDzCv6;
                                                                            }
                                                                            linkedHashMap4.put(HFMOOd6dn, Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(f4, f2, 1.0f)));
                                                                            String ezDzCv6 = zL6kD.ezDzCv6(i6, str8);
                                                                            ezDzCv6.getClass();
                                                                            linkedHashMap4.put(ezDzCv6, Float.valueOf(1.0f));
                                                                            i3++;
                                                                            i4 = i5;
                                                                            fArr = fArr3;
                                                                            it9 = it10;
                                                                            list3 = list5;
                                                                            fArr2 = fArr2;
                                                                        }
                                                                    }
                                                                }
                                                                fArr = fArr;
                                                                it9 = it9;
                                                                list3 = list3;
                                                            }
                                                            linkedHashMap2 = linkedHashMap4;
                                                            wZgCypW = AAWjF6fH4.wZgCypW("refs");
                                                            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                                            if (wZgCypW != null && (AAWjF6fH = wZgCypW.AAWjF6fH()) != null) {
                                                                while (AAWjF6fH.hasNext()) {
                                                                    String str9 = (String) AAWjF6fH.next();
                                                                    String rj2oTU3 = wZgCypW.rj2oTU(str9, "");
                                                                    if (FrFCZD.M2b6zB(rj2oTU3)) {
                                                                        rj2oTU3 = null;
                                                                    }
                                                                    if (rj2oTU3 != null) {
                                                                        linkedHashMap5.put(str9, rj2oTU3);
                                                                    }
                                                                }
                                                            }
                                                            rj2oTU = AAWjF6fH4.rj2oTU("instanceId", "");
                                                            if (FrFCZD.M2b6zB(rj2oTU)) {
                                                                rj2oTU = null;
                                                            }
                                                            if (rj2oTU == null) {
                                                                rj2oTU = EffectDef_yk.UhKhm3qDn();
                                                            }
                                                            String str10 = rj2oTU;
                                                            boolean QVd7WzeM = AAWjF6fH4.QVd7WzeM("enabled", true);
                                                            String rj2oTU4 = AAWjF6fH4.rj2oTU("name", "");
                                                            hyAptSK = new HyAptSK(str10, str2, QVd7WzeM, linkedHashMap2, linkedHashMap5, FrFCZD.M2b6zB(rj2oTU4) ? rj2oTU4 : null);
                                                            ArrayList arrayList3 = arrayList;
                                                            if (hyAptSK != null) {
                                                                arrayList3.add(hyAptSK);
                                                            }
                                                            arrayList2 = arrayList3;
                                                            AAWjF6fH3 = it2;
                                                            LyrUgTu = owctuf;
                                                            it6 = it3;
                                                        }
                                                    }
                                                }
                                                AAWjF6fH3 = AAWjF6fH3;
                                                LyrUgTu = LyrUgTu;
                                                it6 = it6;
                                            }
                                        }
                                        AAWjF6fH3 = AAWjF6fH3;
                                        LyrUgTu = LyrUgTu;
                                        it6 = it6;
                                    }
                                }
                            }
                            it2 = AAWjF6fH3;
                            owctuf = LyrUgTu;
                            it3 = it6;
                            wZgCypW = AAWjF6fH4.wZgCypW("refs");
                            LinkedHashMap linkedHashMap52 = new LinkedHashMap();
                            if (wZgCypW != null) {
                                while (AAWjF6fH.hasNext()) {
                                }
                            }
                            rj2oTU = AAWjF6fH4.rj2oTU("instanceId", "");
                            if (FrFCZD.M2b6zB(rj2oTU)) {
                            }
                            if (rj2oTU == null) {
                            }
                            String str102 = rj2oTU;
                            boolean QVd7WzeM2 = AAWjF6fH4.QVd7WzeM("enabled", true);
                            String rj2oTU42 = AAWjF6fH4.rj2oTU("name", "");
                            hyAptSK = new HyAptSK(str102, str2, QVd7WzeM2, linkedHashMap2, linkedHashMap52, FrFCZD.M2b6zB(rj2oTU42) ? rj2oTU42 : null);
                            ArrayList arrayList32 = arrayList;
                            if (hyAptSK != null) {
                            }
                            arrayList2 = arrayList32;
                            AAWjF6fH3 = it2;
                            LyrUgTu = owctuf;
                            it6 = it3;
                        }
                    }
                    it2 = AAWjF6fH3;
                    owctuf = LyrUgTu;
                    it3 = it6;
                    arrayList = arrayList2;
                    hyAptSK = null;
                    ArrayList arrayList322 = arrayList;
                    if (hyAptSK != null) {
                    }
                    arrayList2 = arrayList322;
                    AAWjF6fH3 = it2;
                    LyrUgTu = owctuf;
                    it6 = it3;
                }
                it = AAWjF6fH3;
                ArrayList arrayList4 = arrayList2;
                if (!arrayList4.isEmpty()) {
                    linkedHashMap.put(str, arrayList4);
                }
            }
            gs0LuPN2 = gs0LuPN;
            AAWjF6fH3 = it;
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a8 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0008, B:8:0x0010, B:10:0x001a, B:11:0x0033, B:14:0x003f, B:19:0x012c, B:22:0x0134, B:24:0x0138, B:76:0x0127, B:78:0x013e, B:80:0x014c, B:81:0x015f, B:83:0x0166, B:88:0x01d2, B:92:0x0175, B:97:0x0186, B:99:0x018c, B:105:0x01a1, B:116:0x01a8, B:118:0x01c3, B:120:0x01cb, B:123:0x01d6, B:126:0x01e1, B:128:0x01e7, B:137:0x01ef, B:16:0x0046, B:29:0x004f, B:33:0x005c, B:35:0x0063, B:38:0x0070, B:41:0x0081, B:43:0x0089, B:45:0x0094, B:47:0x00a0, B:49:0x00a6, B:52:0x00ad, B:55:0x00b4, B:58:0x00bd, B:62:0x00dd, B:65:0x00e8, B:66:0x0101, B:68:0x0108, B:70:0x011b), top: B:5:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0138 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:6:0x0008, B:8:0x0010, B:10:0x001a, B:11:0x0033, B:14:0x003f, B:19:0x012c, B:22:0x0134, B:24:0x0138, B:76:0x0127, B:78:0x013e, B:80:0x014c, B:81:0x015f, B:83:0x0166, B:88:0x01d2, B:92:0x0175, B:97:0x0186, B:99:0x018c, B:105:0x01a1, B:116:0x01a8, B:118:0x01c3, B:120:0x01cb, B:123:0x01d6, B:126:0x01e1, B:128:0x01e7, B:137:0x01ef, B:16:0x0046, B:29:0x004f, B:33:0x005c, B:35:0x0063, B:38:0x0070, B:41:0x0081, B:43:0x0089, B:45:0x0094, B:47:0x00a0, B:49:0x00a6, B:52:0x00ad, B:55:0x00b4, B:58:0x00bd, B:62:0x00dd, B:65:0x00e8, B:66:0x0101, B:68:0x0108, B:70:0x011b), top: B:5:0x0008, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x013b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static FibivntCh LjzdkTaiR(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        owCtUf owctuf;
        HashSet hashSet;
        ArrayList arrayList;
        Iterator it;
        List list;
        List list2;
        WnMok wnMok;
        int i;
        Object qTFpCLH2;
        kQodHQ kqodhq;
        Gs0LuPN AAWjF6fH;
        owCtUf LyrUgTu;
        String str = null;
        if (gs0LuPN == null) {
            return null;
        }
        try {
            owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("sets");
            if (LyrUgTu2 == null) {
                LyrUgTu2 = new owCtUf();
            }
            owctuf = LyrUgTu2;
            hashSet = new HashSet();
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, owctuf.f6rOkeW.size());
            arrayList = new ArrayList();
            it = rinpGNjq6.iterator();
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        while (true) {
            boolean Ads_z = ((vga4y9f) it).QVd7WzeM;
            list = iSrlW8ZYG.ADIKda;
            if (!Ads_z) {
                break;
            }
            try {
                AAWjF6fH = owctuf.AAWjF6fH(((vga4y9f) it).nextInt());
            } catch (Throwable th2) {
                qTFpCLH2 = new DataModel_QTFpCLH(th2);
            }
            if (AAWjF6fH != null) {
                String rj2oTU = AAWjF6fH.rj2oTU("id", "");
                if (rj2oTU.length() != 0 && hashSet.add(rj2oTU)) {
                    String rj2oTU2 = AAWjF6fH.rj2oTU("a", "");
                    if (EffectDef_kkE67MZZm.YjE2wtb2(rj2oTU2)) {
                        List QVd7WzeM = QVd7WzeM(AAWjF6fH.LyrUgTu("ka"));
                        if (w1oFEcp8(QVd7WzeM, false)) {
                            String rj2oTU3 = AAWjF6fH.f6rOkeW.containsKey("Ads_b") ? AAWjF6fH.rj2oTU("Ads_b", "") : str;
                            if (rj2oTU3 != null) {
                                list = QVd7WzeM(AAWjF6fH.LyrUgTu("kb"));
                            }
                            if ((rj2oTU3 == null || (EffectDef_kkE67MZZm.YjE2wtb2(rj2oTU3) && !rj2oTU3.equals(rj2oTU2))) && w1oFEcp8(list, true) && (LyrUgTu = AAWjF6fH.LyrUgTu("forms")) != null) {
                                QVd7WzeM.getClass();
                                list.getClass();
                                if (LyrUgTu.f6rOkeW.size() != Math.max(1, list.size()) * QVd7WzeM.size()) {
                                    qTFpCLH2 = null;
                                } else {
                                    String str2 = (rj2oTU3 == null || list.isEmpty()) ? null : rj2oTU3;
                                    yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
                                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
                                    Iterator it2 = rinpGNjq62.iterator();
                                    while (((vga4y9f) it2).QVd7WzeM) {
                                        arrayList2.add(v1apS(LyrUgTu.AAWjF6fH(((vga4y9f) it2).nextInt())));
                                    }
                                    qTFpCLH2 = new kQodHQ(rj2oTU, rj2oTU2, QVd7WzeM, str2, list, arrayList2);
                                }
                                if (DataModel_YFwOZ.f6rOkeW(qTFpCLH2) == null) {
                                    qTFpCLH2 = null;
                                }
                                kqodhq = (kQodHQ) qTFpCLH2;
                                if (kqodhq == null) {
                                    arrayList.add(kqodhq);
                                }
                                str = null;
                            }
                        }
                    }
                }
            }
            qTFpCLH2 = str;
            if (DataModel_YFwOZ.f6rOkeW(qTFpCLH2) == null) {
            }
            kqodhq = (kQodHQ) qTFpCLH2;
            if (kqodhq == null) {
            }
            str = null;
            qTFpCLH = new DataModel_QTFpCLH(th);
            return (FibivntCh) (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null ? qTFpCLH : null);
        }
        List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList, 32);
        owCtUf LyrUgTu3 = gs0LuPN.LyrUgTu("shows");
        if (LyrUgTu3 != null) {
            yLL1s rinpGNjq63 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu3.f6rOkeW.size());
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = rinpGNjq63.iterator();
            while (((vga4y9f) it3).QVd7WzeM) {
                Gs0LuPN AAWjF6fH2 = LyrUgTu3.AAWjF6fH(((vga4y9f) it3).nextInt());
                if (AAWjF6fH2 != null) {
                    String rj2oTU4 = AAWjF6fH2.rj2oTU("p", "");
                    int length = rj2oTU4.length();
                    if (1 <= length && length < 17) {
                        for (0; i < rj2oTU4.length(); i + 1) {
                            char charAt = rj2oTU4.charAt(i);
                            if ('a' <= charAt) {
                                i = charAt < '{' ? i + 1 : 0;
                            }
                            if ('0' <= charAt && charAt < ':') {
                            }
                        }
                        if (rj2oTU4 == null) {
                            float ETXmI = (float) AAWjF6fH2.ETXmI("from", Double.NaN);
                            float ETXmI2 = (float) AAWjF6fH2.ETXmI("to", Double.NaN);
                            if (Math.abs(ETXmI) <= Float.MAX_VALUE && Math.abs(ETXmI2) <= Float.MAX_VALUE) {
                                wnMok = new WnMok(rj2oTU4, ETXmI, ETXmI2);
                                if (wnMok == null) {
                                    arrayList3.add(wnMok);
                                }
                            }
                        }
                    }
                    rj2oTU4 = null;
                    if (rj2oTU4 == null) {
                    }
                }
                wnMok = null;
                if (wnMok == null) {
                }
            }
            list2 = BVWVeKmIb.tDwmhV29(arrayList3, 4);
        } else {
            list2 = null;
        }
        if (list2 != null) {
            list = list2;
        }
        qTFpCLH = (tDwmhV29.isEmpty() && list.isEmpty()) ? null : new FibivntCh(tDwmhV29, list);
        return (FibivntCh) (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null ? qTFpCLH : null);
    }

    public static Gs0LuPN LyrUgTu(p6aM5 p6am5) {
        p6am5.getClass();
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        Boolean valueOf = Boolean.valueOf(p6am5.f6rOkeW);
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        linkedHashMap.put("enabled", valueOf);
        gs0LuPN.v1apS(p6am5.whjgU.name(), "type");
        linkedHashMap.put("startColor", Long.valueOf(p6am5.ezDzCv6));
        linkedHashMap.put("endColor", Long.valueOf(p6am5.ul9uLJUM));
        gs0LuPN.LjzdkTaiR("angle", p6am5.l844Z);
        gs0LuPN.LjzdkTaiR("cx", p6am5.UgSSdblux);
        gs0LuPN.LjzdkTaiR("cy", p6am5.HFMOOd6dn);
        gs0LuPN.LjzdkTaiR("start", p6am5.pCMOplmOO);
        gs0LuPN.LjzdkTaiR("end", p6am5.ADIKda);
        return gs0LuPN;
    }

    public static float NypfFTf(Gs0LuPN gs0LuPN, float f) {
        float ETXmI = ((float) gs0LuPN.ETXmI("textPxPerUnit", f)) / 2.75f;
        if (Math.abs(ETXmI) > Float.MAX_VALUE || ETXmI <= TimelineKeyframeEngine.ezDzCv6) {
            return 1.0f;
        }
        return ETXmI;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01e7 A[Catch: all -> 0x001b, TryCatch #6 {all -> 0x001b, blocks: (B:6:0x000c, B:9:0x0016, B:10:0x01fa, B:13:0x020e, B:15:0x0228, B:16:0x0233, B:25:0x001e, B:26:0x0032, B:28:0x0039, B:33:0x01db, B:36:0x01e3, B:38:0x01e7, B:96:0x01d6), top: B:5:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ib3rYY Nz1TwXGk(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        List list;
        owCtUf owctuf;
        ArrayList arrayList;
        Iterator it;
        Object qTFpCLH2;
        u6rhnCywH u6rhncywh;
        ArrayList arrayList2;
        Gs0LuPN AAWjF6fH;
        Object obj;
        owCtUf owctuf2;
        float f;
        owCtUf owctuf3;
        Map whjgU2;
        float f2;
        Map map;
        kyNQXH7st kynqxh7st;
        kyNQXH7st kynqxh7st2;
        Object obj2 = null;
        if (gs0LuPN == null) {
            return null;
        }
        try {
            owCtUf LyrUgTu = gs0LuPN.LyrUgTu("pins");
            String str = "";
            if (LyrUgTu == null) {
                list = iSrlW8ZYG.ADIKda;
            } else {
                yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = rinpGNjq6.iterator();
                while (((vga4y9f) it2).QVd7WzeM) {
                    try {
                        AAWjF6fH = LyrUgTu.AAWjF6fH(((vga4y9f) it2).nextInt());
                    } catch (Throwable th) {
                        th = th;
                        owctuf = LyrUgTu;
                        arrayList = arrayList3;
                    }
                    if (AAWjF6fH != null) {
                        String rj2oTU = AAWjF6fH.rj2oTU("id", str);
                        if (f6rOkeW.ul9uLJUM(rj2oTU)) {
                            EA0hX3 eA0hX3 = Djsh1Uwy.Companion;
                            String rj2oTU2 = AAWjF6fH.rj2oTU("kind", str);
                            eA0hX3.getClass();
                            Iterator<E> it3 = Djsh1Uwy.f6rOkeW().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it3.next();
                                if (EffectDef_kpF3wsvz.efpUr(((Djsh1Uwy) obj).name(), rj2oTU2)) {
                                    break;
                                }
                            }
                            Djsh1Uwy djsh1Uwy = (Djsh1Uwy) obj;
                            String rj2oTU3 = AAWjF6fH.rj2oTU("name", str);
                            if (rj2oTU3.length() == 0) {
                                rj2oTU3 = "Pin";
                            }
                            Djsh1Uwy djsh1Uwy2 = djsh1Uwy == null ? Djsh1Uwy.MOVE : djsh1Uwy;
                            arrayList = arrayList3;
                            try {
                                float ETXmI = (float) AAWjF6fH.ETXmI("rx", 0.0d);
                                String str2 = str;
                                try {
                                    float ETXmI2 = (float) AAWjF6fH.ETXmI("ry", 0.0d);
                                    String str3 = rj2oTU3;
                                    owCtUf owctuf4 = LyrUgTu;
                                    try {
                                        float ETXmI3 = (float) AAWjF6fH.ETXmI("x", 0.0d);
                                        float ETXmI4 = (float) AAWjF6fH.ETXmI("y", 0.0d);
                                        boolean Ads_z = djsh1Uwy != null && AAWjF6fH.QVd7WzeM("bound", true);
                                        Gs0LuPN wZgCypW = AAWjF6fH.wZgCypW("params");
                                        if (wZgCypW != null) {
                                            try {
                                                CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
                                                Iterator AAWjF6fH2 = wZgCypW.AAWjF6fH();
                                                while (AAWjF6fH2.hasNext()) {
                                                    String str4 = (String) AAWjF6fH2.next();
                                                    float f3 = ETXmI2;
                                                    owctuf2 = owctuf4;
                                                    try {
                                                        cg2ol92z7.put(str4, Float.valueOf((float) wZgCypW.ETXmI(str4, Double.NaN)));
                                                        owctuf4 = owctuf2;
                                                        ETXmI2 = f3;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        owctuf = owctuf2;
                                                        it = it2;
                                                        str = str2;
                                                        qTFpCLH2 = new DataModel_QTFpCLH(th);
                                                        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH2) != null) {
                                                        }
                                                        u6rhncywh = (u6rhnCywH) qTFpCLH2;
                                                        if (u6rhncywh != null) {
                                                        }
                                                        arrayList3 = arrayList2;
                                                        it2 = it;
                                                        LyrUgTu = owctuf;
                                                        obj2 = null;
                                                    }
                                                }
                                                f = ETXmI2;
                                                owctuf3 = owctuf4;
                                                whjgU2 = cg2ol92z7.whjgU();
                                            } catch (Throwable th3) {
                                                th = th3;
                                                owctuf2 = owctuf4;
                                            }
                                        } else {
                                            f = ETXmI2;
                                            owctuf3 = owctuf4;
                                            whjgU2 = LQieKsISC.ADIKda;
                                        }
                                        Gs0LuPN wZgCypW2 = AAWjF6fH.wZgCypW("lk");
                                        if (wZgCypW2 != null) {
                                            str = str2;
                                            try {
                                                String rj2oTU4 = wZgCypW2.rj2oTU("t", str);
                                                if (rj2oTU4.length() <= 0) {
                                                    rj2oTU4 = null;
                                                }
                                                if (rj2oTU4 != null) {
                                                    f2 = ETXmI4;
                                                    map = whjgU2;
                                                    owctuf = owctuf3;
                                                    it = it2;
                                                    try {
                                                        kynqxh7st2 = new kyNQXH7st(rj2oTU4, new WEjjVK((float) wZgCypW2.ETXmI("a", 1.0d), (float) wZgCypW2.ETXmI("Ads_b", 0.0d), (float) wZgCypW2.ETXmI("c", 0.0d), (float) wZgCypW2.ETXmI("d", 1.0d), (float) wZgCypW2.ETXmI("x", 0.0d), (float) wZgCypW2.ETXmI("y", 0.0d)));
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        qTFpCLH2 = new DataModel_QTFpCLH(th);
                                                        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH2) != null) {
                                                        }
                                                        u6rhncywh = (u6rhnCywH) qTFpCLH2;
                                                        if (u6rhncywh != null) {
                                                        }
                                                        arrayList3 = arrayList2;
                                                        it2 = it;
                                                        LyrUgTu = owctuf;
                                                        obj2 = null;
                                                    }
                                                } else {
                                                    f2 = ETXmI4;
                                                    map = whjgU2;
                                                    owctuf = owctuf3;
                                                    it = it2;
                                                    kynqxh7st2 = null;
                                                }
                                                kynqxh7st = kynqxh7st2;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                owctuf = owctuf3;
                                                it = it2;
                                                qTFpCLH2 = new DataModel_QTFpCLH(th);
                                                if (DataModel_YFwOZ.f6rOkeW(qTFpCLH2) != null) {
                                                }
                                                u6rhncywh = (u6rhnCywH) qTFpCLH2;
                                                if (u6rhncywh != null) {
                                                }
                                                arrayList3 = arrayList2;
                                                it2 = it;
                                                LyrUgTu = owctuf;
                                                obj2 = null;
                                            }
                                        } else {
                                            f2 = ETXmI4;
                                            map = whjgU2;
                                            owctuf = owctuf3;
                                            it = it2;
                                            str = str2;
                                            kynqxh7st = null;
                                        }
                                        qTFpCLH2 = new u6rhnCywH(rj2oTU, str3, djsh1Uwy2, ETXmI, f, ETXmI3, f2, Ads_z, map, kynqxh7st);
                                    } catch (Throwable th6) {
                                        th = th6;
                                        owctuf = owctuf4;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    owctuf = LyrUgTu;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                owctuf = LyrUgTu;
                            }
                            if (DataModel_YFwOZ.f6rOkeW(qTFpCLH2) != null) {
                                qTFpCLH2 = null;
                            }
                            u6rhncywh = (u6rhnCywH) qTFpCLH2;
                            if (u6rhncywh != null) {
                                arrayList2 = arrayList;
                                arrayList2.add(u6rhncywh);
                            } else {
                                arrayList2 = arrayList;
                            }
                            arrayList3 = arrayList2;
                            it2 = it;
                            LyrUgTu = owctuf;
                            obj2 = null;
                        }
                    }
                    qTFpCLH2 = obj2;
                    owctuf = LyrUgTu;
                    arrayList = arrayList3;
                    it = it2;
                    if (DataModel_YFwOZ.f6rOkeW(qTFpCLH2) != null) {
                    }
                    u6rhncywh = (u6rhnCywH) qTFpCLH2;
                    if (u6rhncywh != null) {
                    }
                    arrayList3 = arrayList2;
                    it2 = it;
                    LyrUgTu = owctuf;
                    obj2 = null;
                }
                list = arrayList3;
            }
            boolean QVd7WzeM = gs0LuPN.QVd7WzeM("enabled", true);
            String rj2oTU5 = gs0LuPN.rj2oTU("mesh", str);
            if (rj2oTU5.length() == 0) {
                rj2oTU5 = null;
            }
            qTFpCLH = new ib3rYY(QVd7WzeM, rj2oTU5, (float) gs0LuPN.ETXmI("expansion", 3.0d), gs0LuPN.yzolvGg(1, "density"), gs0LuPN.f6rOkeW.containsKey("refUs") ? Long.valueOf(gs0LuPN.VqSO4Lt(0L, "refUs")) : null, gs0LuPN.VqSO4Lt(0L, "refMs"), gs0LuPN.VqSO4Lt(0L, "sig"), list, udFZ2CUi(gs0LuPN.LyrUgTu("sways")));
        } catch (Throwable th9) {
            qTFpCLH = new DataModel_QTFpCLH(th9);
        }
        return (ib3rYY) (DataModel_YFwOZ.f6rOkeW(qTFpCLH) == null ? qTFpCLH : null);
    }

    public static Map O6GpiiET(Gs0LuPN gs0LuPN) {
        if (gs0LuPN == null) {
            return LQieKsISC.ADIKda;
        }
        A62Q2y<String> nxY6Wnl = PXGrCl.nxY6Wnl(gs0LuPN.AAWjF6fH());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : nxY6Wnl) {
            linkedHashMap.put(str, gs0LuPN.pCMOplmOO(str));
        }
        return linkedHashMap;
    }

    public static List QVd7WzeM(owCtUf owctuf) {
        if (owctuf == null) {
            return iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList = owctuf.f6rOkeW;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            float pCMOplmOO = (float) owctuf.pCMOplmOO(Double.NaN, i);
            if (Math.abs(pCMOplmOO) > Float.MAX_VALUE) {
                return null;
            }
            arrayList2.add(Float.valueOf(pCMOplmOO));
        }
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0623 A[Catch: Exception -> 0x0ea1, TryCatch #5 {Exception -> 0x0ea1, blocks: (B:3:0x0011, B:4:0x003c, B:7:0x007b, B:14:0x0617, B:16:0x0623, B:18:0x0627, B:20:0x0652, B:22:0x066f, B:24:0x067b, B:26:0x0681, B:27:0x068a, B:29:0x068e, B:31:0x0692, B:33:0x0696, B:35:0x069e, B:37:0x06a5, B:41:0x06b4, B:43:0x06c9, B:47:0x06d8, B:55:0x062c, B:56:0x062f, B:58:0x0633, B:61:0x0646, B:64:0x064f, B:67:0x0642, B:68:0x00d4, B:71:0x00dd, B:74:0x00f6, B:77:0x010e, B:88:0x012d, B:89:0x013a, B:92:0x0143, B:94:0x0171, B:95:0x017a, B:97:0x018c, B:98:0x0193, B:101:0x01a9, B:104:0x01b3, B:105:0x01e1, B:109:0x01fb, B:112:0x0204, B:114:0x0263, B:115:0x026c, B:117:0x0272, B:119:0x029d, B:121:0x02b9, B:125:0x01f7, B:126:0x02d4, B:129:0x02e0, B:130:0x02e6, B:133:0x02f1, B:134:0x030b, B:137:0x0316, B:139:0x031e, B:140:0x0336, B:142:0x033f, B:145:0x0354, B:147:0x035a, B:149:0x036a, B:151:0x0370, B:153:0x037f, B:155:0x0385, B:156:0x0392, B:159:0x03a6, B:161:0x038b, B:165:0x03c0, B:168:0x03cc, B:169:0x03f3, B:172:0x0401, B:174:0x0483, B:175:0x048c, B:177:0x04a0, B:181:0x04b3, B:184:0x04dd, B:187:0x04f1, B:188:0x04fb, B:194:0x0513, B:197:0x0526, B:200:0x055c, B:203:0x0565, B:205:0x056f, B:206:0x0578, B:208:0x057e, B:210:0x0599, B:212:0x05a3, B:216:0x0558, B:217:0x05c0, B:219:0x05d0, B:221:0x05df, B:222:0x05f7, B:224:0x0600, B:226:0x0611, B:229:0x0747, B:231:0x075f, B:233:0x090e, B:236:0x0a96, B:238:0x0aa7, B:243:0x0af4, B:244:0x0abe, B:246:0x0acc, B:250:0x0ad9, B:252:0x0ae1, B:254:0x0aeb, B:257:0x0b03, B:259:0x0b09, B:262:0x0c14, B:265:0x0c24, B:267:0x0ced, B:268:0x0cff, B:270:0x0d08, B:272:0x0d17, B:274:0x0d42, B:278:0x0d2c, B:280:0x0d32, B:283:0x0d48, B:284:0x0d52, B:286:0x0d6f, B:287:0x0d75, B:289:0x0d7e, B:291:0x0d8c, B:292:0x0d9e, B:294:0x0daa, B:295:0x0db6, B:297:0x0dbf, B:299:0x0dce, B:302:0x0ddf, B:303:0x0de3, B:305:0x0def, B:306:0x0dfc, B:307:0x0e1e, B:309:0x0e27, B:313:0x0e3e, B:314:0x0e36, B:317:0x0e42, B:319:0x0e4a, B:320:0x0e4e, B:322:0x0e54, B:324:0x0e66, B:333:0x0c1f, B:334:0x0b12, B:336:0x0b24, B:338:0x0b34, B:342:0x0c0f, B:343:0x0b3d, B:345:0x0b47, B:347:0x0b4b, B:349:0x0b4f, B:355:0x0b97, B:357:0x0b9f, B:359:0x0bab, B:362:0x0bc2, B:367:0x0bc6, B:369:0x0bca, B:371:0x0bd2, B:375:0x0917, B:377:0x0929, B:379:0x093f, B:386:0x094c, B:388:0x0954, B:392:0x095d, B:396:0x0967, B:398:0x096b, B:401:0x098e, B:402:0x09a0, B:404:0x09a6, B:406:0x09ae, B:408:0x09b4, B:410:0x0a22, B:413:0x0a2a, B:414:0x0a2d, B:416:0x0a2e, B:418:0x0972, B:419:0x0976, B:421:0x097c, B:385:0x0a8e, B:433:0x0779, B:435:0x0789, B:437:0x07a3, B:442:0x08ef, B:443:0x07cb, B:445:0x07d9, B:449:0x08b6, B:450:0x07fb, B:452:0x0806, B:456:0x083d, B:460:0x0847, B:464:0x0839, B:467:0x08cb, B:469:0x08df, B:60:0x0636, B:80:0x0115, B:82:0x0121, B:83:0x0125, B:108:0x01eb, B:199:0x054c, B:455:0x082d), top: B:2:0x0011, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x066f A[Catch: Exception -> 0x0ea1, TryCatch #5 {Exception -> 0x0ea1, blocks: (B:3:0x0011, B:4:0x003c, B:7:0x007b, B:14:0x0617, B:16:0x0623, B:18:0x0627, B:20:0x0652, B:22:0x066f, B:24:0x067b, B:26:0x0681, B:27:0x068a, B:29:0x068e, B:31:0x0692, B:33:0x0696, B:35:0x069e, B:37:0x06a5, B:41:0x06b4, B:43:0x06c9, B:47:0x06d8, B:55:0x062c, B:56:0x062f, B:58:0x0633, B:61:0x0646, B:64:0x064f, B:67:0x0642, B:68:0x00d4, B:71:0x00dd, B:74:0x00f6, B:77:0x010e, B:88:0x012d, B:89:0x013a, B:92:0x0143, B:94:0x0171, B:95:0x017a, B:97:0x018c, B:98:0x0193, B:101:0x01a9, B:104:0x01b3, B:105:0x01e1, B:109:0x01fb, B:112:0x0204, B:114:0x0263, B:115:0x026c, B:117:0x0272, B:119:0x029d, B:121:0x02b9, B:125:0x01f7, B:126:0x02d4, B:129:0x02e0, B:130:0x02e6, B:133:0x02f1, B:134:0x030b, B:137:0x0316, B:139:0x031e, B:140:0x0336, B:142:0x033f, B:145:0x0354, B:147:0x035a, B:149:0x036a, B:151:0x0370, B:153:0x037f, B:155:0x0385, B:156:0x0392, B:159:0x03a6, B:161:0x038b, B:165:0x03c0, B:168:0x03cc, B:169:0x03f3, B:172:0x0401, B:174:0x0483, B:175:0x048c, B:177:0x04a0, B:181:0x04b3, B:184:0x04dd, B:187:0x04f1, B:188:0x04fb, B:194:0x0513, B:197:0x0526, B:200:0x055c, B:203:0x0565, B:205:0x056f, B:206:0x0578, B:208:0x057e, B:210:0x0599, B:212:0x05a3, B:216:0x0558, B:217:0x05c0, B:219:0x05d0, B:221:0x05df, B:222:0x05f7, B:224:0x0600, B:226:0x0611, B:229:0x0747, B:231:0x075f, B:233:0x090e, B:236:0x0a96, B:238:0x0aa7, B:243:0x0af4, B:244:0x0abe, B:246:0x0acc, B:250:0x0ad9, B:252:0x0ae1, B:254:0x0aeb, B:257:0x0b03, B:259:0x0b09, B:262:0x0c14, B:265:0x0c24, B:267:0x0ced, B:268:0x0cff, B:270:0x0d08, B:272:0x0d17, B:274:0x0d42, B:278:0x0d2c, B:280:0x0d32, B:283:0x0d48, B:284:0x0d52, B:286:0x0d6f, B:287:0x0d75, B:289:0x0d7e, B:291:0x0d8c, B:292:0x0d9e, B:294:0x0daa, B:295:0x0db6, B:297:0x0dbf, B:299:0x0dce, B:302:0x0ddf, B:303:0x0de3, B:305:0x0def, B:306:0x0dfc, B:307:0x0e1e, B:309:0x0e27, B:313:0x0e3e, B:314:0x0e36, B:317:0x0e42, B:319:0x0e4a, B:320:0x0e4e, B:322:0x0e54, B:324:0x0e66, B:333:0x0c1f, B:334:0x0b12, B:336:0x0b24, B:338:0x0b34, B:342:0x0c0f, B:343:0x0b3d, B:345:0x0b47, B:347:0x0b4b, B:349:0x0b4f, B:355:0x0b97, B:357:0x0b9f, B:359:0x0bab, B:362:0x0bc2, B:367:0x0bc6, B:369:0x0bca, B:371:0x0bd2, B:375:0x0917, B:377:0x0929, B:379:0x093f, B:386:0x094c, B:388:0x0954, B:392:0x095d, B:396:0x0967, B:398:0x096b, B:401:0x098e, B:402:0x09a0, B:404:0x09a6, B:406:0x09ae, B:408:0x09b4, B:410:0x0a22, B:413:0x0a2a, B:414:0x0a2d, B:416:0x0a2e, B:418:0x0972, B:419:0x0976, B:421:0x097c, B:385:0x0a8e, B:433:0x0779, B:435:0x0789, B:437:0x07a3, B:442:0x08ef, B:443:0x07cb, B:445:0x07d9, B:449:0x08b6, B:450:0x07fb, B:452:0x0806, B:456:0x083d, B:460:0x0847, B:464:0x0839, B:467:0x08cb, B:469:0x08df, B:60:0x0636, B:80:0x0115, B:82:0x0121, B:83:0x0125, B:108:0x01eb, B:199:0x054c, B:455:0x082d), top: B:2:0x0011, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0681 A[Catch: Exception -> 0x0ea1, TryCatch #5 {Exception -> 0x0ea1, blocks: (B:3:0x0011, B:4:0x003c, B:7:0x007b, B:14:0x0617, B:16:0x0623, B:18:0x0627, B:20:0x0652, B:22:0x066f, B:24:0x067b, B:26:0x0681, B:27:0x068a, B:29:0x068e, B:31:0x0692, B:33:0x0696, B:35:0x069e, B:37:0x06a5, B:41:0x06b4, B:43:0x06c9, B:47:0x06d8, B:55:0x062c, B:56:0x062f, B:58:0x0633, B:61:0x0646, B:64:0x064f, B:67:0x0642, B:68:0x00d4, B:71:0x00dd, B:74:0x00f6, B:77:0x010e, B:88:0x012d, B:89:0x013a, B:92:0x0143, B:94:0x0171, B:95:0x017a, B:97:0x018c, B:98:0x0193, B:101:0x01a9, B:104:0x01b3, B:105:0x01e1, B:109:0x01fb, B:112:0x0204, B:114:0x0263, B:115:0x026c, B:117:0x0272, B:119:0x029d, B:121:0x02b9, B:125:0x01f7, B:126:0x02d4, B:129:0x02e0, B:130:0x02e6, B:133:0x02f1, B:134:0x030b, B:137:0x0316, B:139:0x031e, B:140:0x0336, B:142:0x033f, B:145:0x0354, B:147:0x035a, B:149:0x036a, B:151:0x0370, B:153:0x037f, B:155:0x0385, B:156:0x0392, B:159:0x03a6, B:161:0x038b, B:165:0x03c0, B:168:0x03cc, B:169:0x03f3, B:172:0x0401, B:174:0x0483, B:175:0x048c, B:177:0x04a0, B:181:0x04b3, B:184:0x04dd, B:187:0x04f1, B:188:0x04fb, B:194:0x0513, B:197:0x0526, B:200:0x055c, B:203:0x0565, B:205:0x056f, B:206:0x0578, B:208:0x057e, B:210:0x0599, B:212:0x05a3, B:216:0x0558, B:217:0x05c0, B:219:0x05d0, B:221:0x05df, B:222:0x05f7, B:224:0x0600, B:226:0x0611, B:229:0x0747, B:231:0x075f, B:233:0x090e, B:236:0x0a96, B:238:0x0aa7, B:243:0x0af4, B:244:0x0abe, B:246:0x0acc, B:250:0x0ad9, B:252:0x0ae1, B:254:0x0aeb, B:257:0x0b03, B:259:0x0b09, B:262:0x0c14, B:265:0x0c24, B:267:0x0ced, B:268:0x0cff, B:270:0x0d08, B:272:0x0d17, B:274:0x0d42, B:278:0x0d2c, B:280:0x0d32, B:283:0x0d48, B:284:0x0d52, B:286:0x0d6f, B:287:0x0d75, B:289:0x0d7e, B:291:0x0d8c, B:292:0x0d9e, B:294:0x0daa, B:295:0x0db6, B:297:0x0dbf, B:299:0x0dce, B:302:0x0ddf, B:303:0x0de3, B:305:0x0def, B:306:0x0dfc, B:307:0x0e1e, B:309:0x0e27, B:313:0x0e3e, B:314:0x0e36, B:317:0x0e42, B:319:0x0e4a, B:320:0x0e4e, B:322:0x0e54, B:324:0x0e66, B:333:0x0c1f, B:334:0x0b12, B:336:0x0b24, B:338:0x0b34, B:342:0x0c0f, B:343:0x0b3d, B:345:0x0b47, B:347:0x0b4b, B:349:0x0b4f, B:355:0x0b97, B:357:0x0b9f, B:359:0x0bab, B:362:0x0bc2, B:367:0x0bc6, B:369:0x0bca, B:371:0x0bd2, B:375:0x0917, B:377:0x0929, B:379:0x093f, B:386:0x094c, B:388:0x0954, B:392:0x095d, B:396:0x0967, B:398:0x096b, B:401:0x098e, B:402:0x09a0, B:404:0x09a6, B:406:0x09ae, B:408:0x09b4, B:410:0x0a22, B:413:0x0a2a, B:414:0x0a2d, B:416:0x0a2e, B:418:0x0972, B:419:0x0976, B:421:0x097c, B:385:0x0a8e, B:433:0x0779, B:435:0x0789, B:437:0x07a3, B:442:0x08ef, B:443:0x07cb, B:445:0x07d9, B:449:0x08b6, B:450:0x07fb, B:452:0x0806, B:456:0x083d, B:460:0x0847, B:464:0x0839, B:467:0x08cb, B:469:0x08df, B:60:0x0636, B:80:0x0115, B:82:0x0121, B:83:0x0125, B:108:0x01eb, B:199:0x054c, B:455:0x082d), top: B:2:0x0011, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x068e A[Catch: Exception -> 0x0ea1, TryCatch #5 {Exception -> 0x0ea1, blocks: (B:3:0x0011, B:4:0x003c, B:7:0x007b, B:14:0x0617, B:16:0x0623, B:18:0x0627, B:20:0x0652, B:22:0x066f, B:24:0x067b, B:26:0x0681, B:27:0x068a, B:29:0x068e, B:31:0x0692, B:33:0x0696, B:35:0x069e, B:37:0x06a5, B:41:0x06b4, B:43:0x06c9, B:47:0x06d8, B:55:0x062c, B:56:0x062f, B:58:0x0633, B:61:0x0646, B:64:0x064f, B:67:0x0642, B:68:0x00d4, B:71:0x00dd, B:74:0x00f6, B:77:0x010e, B:88:0x012d, B:89:0x013a, B:92:0x0143, B:94:0x0171, B:95:0x017a, B:97:0x018c, B:98:0x0193, B:101:0x01a9, B:104:0x01b3, B:105:0x01e1, B:109:0x01fb, B:112:0x0204, B:114:0x0263, B:115:0x026c, B:117:0x0272, B:119:0x029d, B:121:0x02b9, B:125:0x01f7, B:126:0x02d4, B:129:0x02e0, B:130:0x02e6, B:133:0x02f1, B:134:0x030b, B:137:0x0316, B:139:0x031e, B:140:0x0336, B:142:0x033f, B:145:0x0354, B:147:0x035a, B:149:0x036a, B:151:0x0370, B:153:0x037f, B:155:0x0385, B:156:0x0392, B:159:0x03a6, B:161:0x038b, B:165:0x03c0, B:168:0x03cc, B:169:0x03f3, B:172:0x0401, B:174:0x0483, B:175:0x048c, B:177:0x04a0, B:181:0x04b3, B:184:0x04dd, B:187:0x04f1, B:188:0x04fb, B:194:0x0513, B:197:0x0526, B:200:0x055c, B:203:0x0565, B:205:0x056f, B:206:0x0578, B:208:0x057e, B:210:0x0599, B:212:0x05a3, B:216:0x0558, B:217:0x05c0, B:219:0x05d0, B:221:0x05df, B:222:0x05f7, B:224:0x0600, B:226:0x0611, B:229:0x0747, B:231:0x075f, B:233:0x090e, B:236:0x0a96, B:238:0x0aa7, B:243:0x0af4, B:244:0x0abe, B:246:0x0acc, B:250:0x0ad9, B:252:0x0ae1, B:254:0x0aeb, B:257:0x0b03, B:259:0x0b09, B:262:0x0c14, B:265:0x0c24, B:267:0x0ced, B:268:0x0cff, B:270:0x0d08, B:272:0x0d17, B:274:0x0d42, B:278:0x0d2c, B:280:0x0d32, B:283:0x0d48, B:284:0x0d52, B:286:0x0d6f, B:287:0x0d75, B:289:0x0d7e, B:291:0x0d8c, B:292:0x0d9e, B:294:0x0daa, B:295:0x0db6, B:297:0x0dbf, B:299:0x0dce, B:302:0x0ddf, B:303:0x0de3, B:305:0x0def, B:306:0x0dfc, B:307:0x0e1e, B:309:0x0e27, B:313:0x0e3e, B:314:0x0e36, B:317:0x0e42, B:319:0x0e4a, B:320:0x0e4e, B:322:0x0e54, B:324:0x0e66, B:333:0x0c1f, B:334:0x0b12, B:336:0x0b24, B:338:0x0b34, B:342:0x0c0f, B:343:0x0b3d, B:345:0x0b47, B:347:0x0b4b, B:349:0x0b4f, B:355:0x0b97, B:357:0x0b9f, B:359:0x0bab, B:362:0x0bc2, B:367:0x0bc6, B:369:0x0bca, B:371:0x0bd2, B:375:0x0917, B:377:0x0929, B:379:0x093f, B:386:0x094c, B:388:0x0954, B:392:0x095d, B:396:0x0967, B:398:0x096b, B:401:0x098e, B:402:0x09a0, B:404:0x09a6, B:406:0x09ae, B:408:0x09b4, B:410:0x0a22, B:413:0x0a2a, B:414:0x0a2d, B:416:0x0a2e, B:418:0x0972, B:419:0x0976, B:421:0x097c, B:385:0x0a8e, B:433:0x0779, B:435:0x0789, B:437:0x07a3, B:442:0x08ef, B:443:0x07cb, B:445:0x07d9, B:449:0x08b6, B:450:0x07fb, B:452:0x0806, B:456:0x083d, B:460:0x0847, B:464:0x0839, B:467:0x08cb, B:469:0x08df, B:60:0x0636, B:80:0x0115, B:82:0x0121, B:83:0x0125, B:108:0x01eb, B:199:0x054c, B:455:0x082d), top: B:2:0x0011, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0696 A[Catch: Exception -> 0x0ea1, TryCatch #5 {Exception -> 0x0ea1, blocks: (B:3:0x0011, B:4:0x003c, B:7:0x007b, B:14:0x0617, B:16:0x0623, B:18:0x0627, B:20:0x0652, B:22:0x066f, B:24:0x067b, B:26:0x0681, B:27:0x068a, B:29:0x068e, B:31:0x0692, B:33:0x0696, B:35:0x069e, B:37:0x06a5, B:41:0x06b4, B:43:0x06c9, B:47:0x06d8, B:55:0x062c, B:56:0x062f, B:58:0x0633, B:61:0x0646, B:64:0x064f, B:67:0x0642, B:68:0x00d4, B:71:0x00dd, B:74:0x00f6, B:77:0x010e, B:88:0x012d, B:89:0x013a, B:92:0x0143, B:94:0x0171, B:95:0x017a, B:97:0x018c, B:98:0x0193, B:101:0x01a9, B:104:0x01b3, B:105:0x01e1, B:109:0x01fb, B:112:0x0204, B:114:0x0263, B:115:0x026c, B:117:0x0272, B:119:0x029d, B:121:0x02b9, B:125:0x01f7, B:126:0x02d4, B:129:0x02e0, B:130:0x02e6, B:133:0x02f1, B:134:0x030b, B:137:0x0316, B:139:0x031e, B:140:0x0336, B:142:0x033f, B:145:0x0354, B:147:0x035a, B:149:0x036a, B:151:0x0370, B:153:0x037f, B:155:0x0385, B:156:0x0392, B:159:0x03a6, B:161:0x038b, B:165:0x03c0, B:168:0x03cc, B:169:0x03f3, B:172:0x0401, B:174:0x0483, B:175:0x048c, B:177:0x04a0, B:181:0x04b3, B:184:0x04dd, B:187:0x04f1, B:188:0x04fb, B:194:0x0513, B:197:0x0526, B:200:0x055c, B:203:0x0565, B:205:0x056f, B:206:0x0578, B:208:0x057e, B:210:0x0599, B:212:0x05a3, B:216:0x0558, B:217:0x05c0, B:219:0x05d0, B:221:0x05df, B:222:0x05f7, B:224:0x0600, B:226:0x0611, B:229:0x0747, B:231:0x075f, B:233:0x090e, B:236:0x0a96, B:238:0x0aa7, B:243:0x0af4, B:244:0x0abe, B:246:0x0acc, B:250:0x0ad9, B:252:0x0ae1, B:254:0x0aeb, B:257:0x0b03, B:259:0x0b09, B:262:0x0c14, B:265:0x0c24, B:267:0x0ced, B:268:0x0cff, B:270:0x0d08, B:272:0x0d17, B:274:0x0d42, B:278:0x0d2c, B:280:0x0d32, B:283:0x0d48, B:284:0x0d52, B:286:0x0d6f, B:287:0x0d75, B:289:0x0d7e, B:291:0x0d8c, B:292:0x0d9e, B:294:0x0daa, B:295:0x0db6, B:297:0x0dbf, B:299:0x0dce, B:302:0x0ddf, B:303:0x0de3, B:305:0x0def, B:306:0x0dfc, B:307:0x0e1e, B:309:0x0e27, B:313:0x0e3e, B:314:0x0e36, B:317:0x0e42, B:319:0x0e4a, B:320:0x0e4e, B:322:0x0e54, B:324:0x0e66, B:333:0x0c1f, B:334:0x0b12, B:336:0x0b24, B:338:0x0b34, B:342:0x0c0f, B:343:0x0b3d, B:345:0x0b47, B:347:0x0b4b, B:349:0x0b4f, B:355:0x0b97, B:357:0x0b9f, B:359:0x0bab, B:362:0x0bc2, B:367:0x0bc6, B:369:0x0bca, B:371:0x0bd2, B:375:0x0917, B:377:0x0929, B:379:0x093f, B:386:0x094c, B:388:0x0954, B:392:0x095d, B:396:0x0967, B:398:0x096b, B:401:0x098e, B:402:0x09a0, B:404:0x09a6, B:406:0x09ae, B:408:0x09b4, B:410:0x0a22, B:413:0x0a2a, B:414:0x0a2d, B:416:0x0a2e, B:418:0x0972, B:419:0x0976, B:421:0x097c, B:385:0x0a8e, B:433:0x0779, B:435:0x0789, B:437:0x07a3, B:442:0x08ef, B:443:0x07cb, B:445:0x07d9, B:449:0x08b6, B:450:0x07fb, B:452:0x0806, B:456:0x083d, B:460:0x0847, B:464:0x0839, B:467:0x08cb, B:469:0x08df, B:60:0x0636, B:80:0x0115, B:82:0x0121, B:83:0x0125, B:108:0x01eb, B:199:0x054c, B:455:0x082d), top: B:2:0x0011, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x069e A[Catch: Exception -> 0x0ea1, TryCatch #5 {Exception -> 0x0ea1, blocks: (B:3:0x0011, B:4:0x003c, B:7:0x007b, B:14:0x0617, B:16:0x0623, B:18:0x0627, B:20:0x0652, B:22:0x066f, B:24:0x067b, B:26:0x0681, B:27:0x068a, B:29:0x068e, B:31:0x0692, B:33:0x0696, B:35:0x069e, B:37:0x06a5, B:41:0x06b4, B:43:0x06c9, B:47:0x06d8, B:55:0x062c, B:56:0x062f, B:58:0x0633, B:61:0x0646, B:64:0x064f, B:67:0x0642, B:68:0x00d4, B:71:0x00dd, B:74:0x00f6, B:77:0x010e, B:88:0x012d, B:89:0x013a, B:92:0x0143, B:94:0x0171, B:95:0x017a, B:97:0x018c, B:98:0x0193, B:101:0x01a9, B:104:0x01b3, B:105:0x01e1, B:109:0x01fb, B:112:0x0204, B:114:0x0263, B:115:0x026c, B:117:0x0272, B:119:0x029d, B:121:0x02b9, B:125:0x01f7, B:126:0x02d4, B:129:0x02e0, B:130:0x02e6, B:133:0x02f1, B:134:0x030b, B:137:0x0316, B:139:0x031e, B:140:0x0336, B:142:0x033f, B:145:0x0354, B:147:0x035a, B:149:0x036a, B:151:0x0370, B:153:0x037f, B:155:0x0385, B:156:0x0392, B:159:0x03a6, B:161:0x038b, B:165:0x03c0, B:168:0x03cc, B:169:0x03f3, B:172:0x0401, B:174:0x0483, B:175:0x048c, B:177:0x04a0, B:181:0x04b3, B:184:0x04dd, B:187:0x04f1, B:188:0x04fb, B:194:0x0513, B:197:0x0526, B:200:0x055c, B:203:0x0565, B:205:0x056f, B:206:0x0578, B:208:0x057e, B:210:0x0599, B:212:0x05a3, B:216:0x0558, B:217:0x05c0, B:219:0x05d0, B:221:0x05df, B:222:0x05f7, B:224:0x0600, B:226:0x0611, B:229:0x0747, B:231:0x075f, B:233:0x090e, B:236:0x0a96, B:238:0x0aa7, B:243:0x0af4, B:244:0x0abe, B:246:0x0acc, B:250:0x0ad9, B:252:0x0ae1, B:254:0x0aeb, B:257:0x0b03, B:259:0x0b09, B:262:0x0c14, B:265:0x0c24, B:267:0x0ced, B:268:0x0cff, B:270:0x0d08, B:272:0x0d17, B:274:0x0d42, B:278:0x0d2c, B:280:0x0d32, B:283:0x0d48, B:284:0x0d52, B:286:0x0d6f, B:287:0x0d75, B:289:0x0d7e, B:291:0x0d8c, B:292:0x0d9e, B:294:0x0daa, B:295:0x0db6, B:297:0x0dbf, B:299:0x0dce, B:302:0x0ddf, B:303:0x0de3, B:305:0x0def, B:306:0x0dfc, B:307:0x0e1e, B:309:0x0e27, B:313:0x0e3e, B:314:0x0e36, B:317:0x0e42, B:319:0x0e4a, B:320:0x0e4e, B:322:0x0e54, B:324:0x0e66, B:333:0x0c1f, B:334:0x0b12, B:336:0x0b24, B:338:0x0b34, B:342:0x0c0f, B:343:0x0b3d, B:345:0x0b47, B:347:0x0b4b, B:349:0x0b4f, B:355:0x0b97, B:357:0x0b9f, B:359:0x0bab, B:362:0x0bc2, B:367:0x0bc6, B:369:0x0bca, B:371:0x0bd2, B:375:0x0917, B:377:0x0929, B:379:0x093f, B:386:0x094c, B:388:0x0954, B:392:0x095d, B:396:0x0967, B:398:0x096b, B:401:0x098e, B:402:0x09a0, B:404:0x09a6, B:406:0x09ae, B:408:0x09b4, B:410:0x0a22, B:413:0x0a2a, B:414:0x0a2d, B:416:0x0a2e, B:418:0x0972, B:419:0x0976, B:421:0x097c, B:385:0x0a8e, B:433:0x0779, B:435:0x0789, B:437:0x07a3, B:442:0x08ef, B:443:0x07cb, B:445:0x07d9, B:449:0x08b6, B:450:0x07fb, B:452:0x0806, B:456:0x083d, B:460:0x0847, B:464:0x0839, B:467:0x08cb, B:469:0x08df, B:60:0x0636, B:80:0x0115, B:82:0x0121, B:83:0x0125, B:108:0x01eb, B:199:0x054c, B:455:0x082d), top: B:2:0x0011, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06c9 A[Catch: Exception -> 0x0ea1, TryCatch #5 {Exception -> 0x0ea1, blocks: (B:3:0x0011, B:4:0x003c, B:7:0x007b, B:14:0x0617, B:16:0x0623, B:18:0x0627, B:20:0x0652, B:22:0x066f, B:24:0x067b, B:26:0x0681, B:27:0x068a, B:29:0x068e, B:31:0x0692, B:33:0x0696, B:35:0x069e, B:37:0x06a5, B:41:0x06b4, B:43:0x06c9, B:47:0x06d8, B:55:0x062c, B:56:0x062f, B:58:0x0633, B:61:0x0646, B:64:0x064f, B:67:0x0642, B:68:0x00d4, B:71:0x00dd, B:74:0x00f6, B:77:0x010e, B:88:0x012d, B:89:0x013a, B:92:0x0143, B:94:0x0171, B:95:0x017a, B:97:0x018c, B:98:0x0193, B:101:0x01a9, B:104:0x01b3, B:105:0x01e1, B:109:0x01fb, B:112:0x0204, B:114:0x0263, B:115:0x026c, B:117:0x0272, B:119:0x029d, B:121:0x02b9, B:125:0x01f7, B:126:0x02d4, B:129:0x02e0, B:130:0x02e6, B:133:0x02f1, B:134:0x030b, B:137:0x0316, B:139:0x031e, B:140:0x0336, B:142:0x033f, B:145:0x0354, B:147:0x035a, B:149:0x036a, B:151:0x0370, B:153:0x037f, B:155:0x0385, B:156:0x0392, B:159:0x03a6, B:161:0x038b, B:165:0x03c0, B:168:0x03cc, B:169:0x03f3, B:172:0x0401, B:174:0x0483, B:175:0x048c, B:177:0x04a0, B:181:0x04b3, B:184:0x04dd, B:187:0x04f1, B:188:0x04fb, B:194:0x0513, B:197:0x0526, B:200:0x055c, B:203:0x0565, B:205:0x056f, B:206:0x0578, B:208:0x057e, B:210:0x0599, B:212:0x05a3, B:216:0x0558, B:217:0x05c0, B:219:0x05d0, B:221:0x05df, B:222:0x05f7, B:224:0x0600, B:226:0x0611, B:229:0x0747, B:231:0x075f, B:233:0x090e, B:236:0x0a96, B:238:0x0aa7, B:243:0x0af4, B:244:0x0abe, B:246:0x0acc, B:250:0x0ad9, B:252:0x0ae1, B:254:0x0aeb, B:257:0x0b03, B:259:0x0b09, B:262:0x0c14, B:265:0x0c24, B:267:0x0ced, B:268:0x0cff, B:270:0x0d08, B:272:0x0d17, B:274:0x0d42, B:278:0x0d2c, B:280:0x0d32, B:283:0x0d48, B:284:0x0d52, B:286:0x0d6f, B:287:0x0d75, B:289:0x0d7e, B:291:0x0d8c, B:292:0x0d9e, B:294:0x0daa, B:295:0x0db6, B:297:0x0dbf, B:299:0x0dce, B:302:0x0ddf, B:303:0x0de3, B:305:0x0def, B:306:0x0dfc, B:307:0x0e1e, B:309:0x0e27, B:313:0x0e3e, B:314:0x0e36, B:317:0x0e42, B:319:0x0e4a, B:320:0x0e4e, B:322:0x0e54, B:324:0x0e66, B:333:0x0c1f, B:334:0x0b12, B:336:0x0b24, B:338:0x0b34, B:342:0x0c0f, B:343:0x0b3d, B:345:0x0b47, B:347:0x0b4b, B:349:0x0b4f, B:355:0x0b97, B:357:0x0b9f, B:359:0x0bab, B:362:0x0bc2, B:367:0x0bc6, B:369:0x0bca, B:371:0x0bd2, B:375:0x0917, B:377:0x0929, B:379:0x093f, B:386:0x094c, B:388:0x0954, B:392:0x095d, B:396:0x0967, B:398:0x096b, B:401:0x098e, B:402:0x09a0, B:404:0x09a6, B:406:0x09ae, B:408:0x09b4, B:410:0x0a22, B:413:0x0a2a, B:414:0x0a2d, B:416:0x0a2e, B:418:0x0972, B:419:0x0976, B:421:0x097c, B:385:0x0a8e, B:433:0x0779, B:435:0x0789, B:437:0x07a3, B:442:0x08ef, B:443:0x07cb, B:445:0x07d9, B:449:0x08b6, B:450:0x07fb, B:452:0x0806, B:456:0x083d, B:460:0x0847, B:464:0x0839, B:467:0x08cb, B:469:0x08df, B:60:0x0636, B:80:0x0115, B:82:0x0121, B:83:0x0125, B:108:0x01eb, B:199:0x054c, B:455:0x082d), top: B:2:0x0011, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x062f A[Catch: Exception -> 0x0ea1, TryCatch #5 {Exception -> 0x0ea1, blocks: (B:3:0x0011, B:4:0x003c, B:7:0x007b, B:14:0x0617, B:16:0x0623, B:18:0x0627, B:20:0x0652, B:22:0x066f, B:24:0x067b, B:26:0x0681, B:27:0x068a, B:29:0x068e, B:31:0x0692, B:33:0x0696, B:35:0x069e, B:37:0x06a5, B:41:0x06b4, B:43:0x06c9, B:47:0x06d8, B:55:0x062c, B:56:0x062f, B:58:0x0633, B:61:0x0646, B:64:0x064f, B:67:0x0642, B:68:0x00d4, B:71:0x00dd, B:74:0x00f6, B:77:0x010e, B:88:0x012d, B:89:0x013a, B:92:0x0143, B:94:0x0171, B:95:0x017a, B:97:0x018c, B:98:0x0193, B:101:0x01a9, B:104:0x01b3, B:105:0x01e1, B:109:0x01fb, B:112:0x0204, B:114:0x0263, B:115:0x026c, B:117:0x0272, B:119:0x029d, B:121:0x02b9, B:125:0x01f7, B:126:0x02d4, B:129:0x02e0, B:130:0x02e6, B:133:0x02f1, B:134:0x030b, B:137:0x0316, B:139:0x031e, B:140:0x0336, B:142:0x033f, B:145:0x0354, B:147:0x035a, B:149:0x036a, B:151:0x0370, B:153:0x037f, B:155:0x0385, B:156:0x0392, B:159:0x03a6, B:161:0x038b, B:165:0x03c0, B:168:0x03cc, B:169:0x03f3, B:172:0x0401, B:174:0x0483, B:175:0x048c, B:177:0x04a0, B:181:0x04b3, B:184:0x04dd, B:187:0x04f1, B:188:0x04fb, B:194:0x0513, B:197:0x0526, B:200:0x055c, B:203:0x0565, B:205:0x056f, B:206:0x0578, B:208:0x057e, B:210:0x0599, B:212:0x05a3, B:216:0x0558, B:217:0x05c0, B:219:0x05d0, B:221:0x05df, B:222:0x05f7, B:224:0x0600, B:226:0x0611, B:229:0x0747, B:231:0x075f, B:233:0x090e, B:236:0x0a96, B:238:0x0aa7, B:243:0x0af4, B:244:0x0abe, B:246:0x0acc, B:250:0x0ad9, B:252:0x0ae1, B:254:0x0aeb, B:257:0x0b03, B:259:0x0b09, B:262:0x0c14, B:265:0x0c24, B:267:0x0ced, B:268:0x0cff, B:270:0x0d08, B:272:0x0d17, B:274:0x0d42, B:278:0x0d2c, B:280:0x0d32, B:283:0x0d48, B:284:0x0d52, B:286:0x0d6f, B:287:0x0d75, B:289:0x0d7e, B:291:0x0d8c, B:292:0x0d9e, B:294:0x0daa, B:295:0x0db6, B:297:0x0dbf, B:299:0x0dce, B:302:0x0ddf, B:303:0x0de3, B:305:0x0def, B:306:0x0dfc, B:307:0x0e1e, B:309:0x0e27, B:313:0x0e3e, B:314:0x0e36, B:317:0x0e42, B:319:0x0e4a, B:320:0x0e4e, B:322:0x0e54, B:324:0x0e66, B:333:0x0c1f, B:334:0x0b12, B:336:0x0b24, B:338:0x0b34, B:342:0x0c0f, B:343:0x0b3d, B:345:0x0b47, B:347:0x0b4b, B:349:0x0b4f, B:355:0x0b97, B:357:0x0b9f, B:359:0x0bab, B:362:0x0bc2, B:367:0x0bc6, B:369:0x0bca, B:371:0x0bd2, B:375:0x0917, B:377:0x0929, B:379:0x093f, B:386:0x094c, B:388:0x0954, B:392:0x095d, B:396:0x0967, B:398:0x096b, B:401:0x098e, B:402:0x09a0, B:404:0x09a6, B:406:0x09ae, B:408:0x09b4, B:410:0x0a22, B:413:0x0a2a, B:414:0x0a2d, B:416:0x0a2e, B:418:0x0972, B:419:0x0976, B:421:0x097c, B:385:0x0a8e, B:433:0x0779, B:435:0x0789, B:437:0x07a3, B:442:0x08ef, B:443:0x07cb, B:445:0x07d9, B:449:0x08b6, B:450:0x07fb, B:452:0x0806, B:456:0x083d, B:460:0x0847, B:464:0x0839, B:467:0x08cb, B:469:0x08df, B:60:0x0636, B:80:0x0115, B:82:0x0121, B:83:0x0125, B:108:0x01eb, B:199:0x054c, B:455:0x082d), top: B:2:0x0011, inners: #0, #1, #2, #3, #4 }] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v34, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Timeline_CIEeezFy UgSSdblux(String str, float f) {
        Gs0LuPN gs0LuPN;
        float NypfFTf;
        owCtUf l844Z;
        ArrayList arrayList;
        Iterator it;
        String str2;
        String str3;
        Map map;
        Object obj;
        String str4;
        String str5;
        Object obj2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int i;
        int i2;
        Object QVd7WzeM;
        ArrayList arrayList2;
        ArrayList arrayList3;
        wrznDVW wrzndvw;
        String str11;
        xG1gGP xg1ggp;
        String str12;
        Object obj3;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        float f2;
        ?? r4;
        BR5hKZl9 cHcog;
        Object QVd7WzeM2;
        LRzXLP lRzXLP;
        ?? r2;
        Object QVd7WzeM3;
        float f3;
        float f4;
        float f5;
        float f6;
        Object QVd7WzeM4;
        rMiNPd rminpd;
        boolean Ads_z;
        String str18;
        WqvhZ9 wqvhZ9;
        String str19 = "opacity";
        String str20 = "labelColor";
        String str21 = "parentId";
        String str22 = "groupId";
        String str23 = "fontFamily";
        String str24 = "thumbnailPath";
        str.getClass();
        try {
            gs0LuPN = new Gs0LuPN(str);
            NypfFTf = NypfFTf(gs0LuPN, f);
            l844Z = gs0LuPN.l844Z("layers");
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, l844Z.UgSSdblux());
            arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
            it = rinpGNjq6.iterator();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to decode project JSON", e);
        }
        while (true) {
            boolean hasNext = ((vga4y9f) it).hasNext();
            ArrayList arrayList4 = arrayList;
            Iterator it2 = it;
            String str25 = str19;
            Gs0LuPN gs0LuPN2 = gs0LuPN;
            String str26 = str20;
            Map map2 = LQieKsISC.ADIKda;
            String str27 = str21;
            String str28 = "interpolation";
            String str29 = str22;
            String str30 = str23;
            String str31 = "content";
            List list = iSrlW8ZYG.ADIKda;
            String str32 = "kind";
            String str33 = "id";
            if (hasNext) {
                Gs0LuPN ul9uLJUM = l844Z.ul9uLJUM(((vga4y9f) it2).nextInt());
                Gs0LuPN UgSSdblux = ul9uLJUM.UgSSdblux("content");
                boolean efpUr = EffectDef_kpF3wsvz.efpUr(UgSSdblux.qLct9R1Ik("kind"), "MODEL3D");
                String pCMOplmOO = UgSSdblux.pCMOplmOO("kind");
                int hashCode = pCMOplmOO.hashCode();
                owCtUf owctuf = l844Z;
                float UI_f7 = NypfFTf;
                BR5hKZl9 bR5hKZl9 = xnXlp.f6rOkeW;
                switch (hashCode) {
                    case -1832789651:
                        str16 = str24;
                        str17 = str30;
                        f2 = UI_f7;
                        if (pCMOplmOO.equals("ADJUSTMENT")) {
                            owCtUf LyrUgTu = UgSSdblux.LyrUgTu("targetLayerIds");
                            boolean QVd7WzeM5 = UgSSdblux.QVd7WzeM("affectsAllBelow", true);
                            if (LyrUgTu != null) {
                                yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.UgSSdblux());
                                r4 = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
                                Iterator it3 = rinpGNjq62.iterator();
                                while (((vga4y9f) it3).hasNext()) {
                                    r4.add(LyrUgTu.l844Z(((vga4y9f) it3).nextInt()));
                                }
                            } else {
                                r4 = list;
                            }
                            cHcog = new CHcog(r4, QVd7WzeM5);
                            String pCMOplmOO2 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO3 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                                rminpd = cHcog instanceof uPkbNEF ? rMiNPd.MODEL3D : rMiNPd.NULL;
                            } else if (cHcog instanceof p1HJVeMJ1) {
                                rminpd = rMiNPd.LIGHT;
                            } else {
                                try {
                                    QVd7WzeM4 = rMiNPd.valueOf(ul9uLJUM.pCMOplmOO("type"));
                                } catch (Throwable th) {
                                    QVd7WzeM4 = UI_s6jImW7A.QVd7WzeM(th);
                                }
                                rMiNPd rminpd2 = rMiNPd.NULL;
                                if (DataModel_YFwOZ.whjgU(QVd7WzeM4)) {
                                    QVd7WzeM4 = rminpd2;
                                }
                                rminpd = (rMiNPd) QVd7WzeM4;
                            }
                            rMiNPd rminpd3 = rminpd;
                            boolean QVd7WzeM6 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt2 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            String pCMOplmOO4 = !ul9uLJUM.ADIKda(str29) ? ul9uLJUM.pCMOplmOO(str29) : null;
                            String pCMOplmOO5 = !ul9uLJUM.ADIKda(str27) ? ul9uLJUM.pCMOplmOO(str27) : null;
                            if (!(cHcog instanceof uPkbNEF) && !(cHcog instanceof p1HJVeMJ1)) {
                                wqvhZ9 = !(cHcog instanceof WqvhZ9) ? (WqvhZ9) cHcog : null;
                                if ((wqvhZ9 == null ? wqvhZ9.l844Z : null) == null && !ul9uLJUM.QVd7WzeM("is3D", false)) {
                                    Ads_z = false;
                                    boolean QVd7WzeM7 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                                    boolean QVd7WzeM8 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                                    if (ul9uLJUM.ADIKda(str26)) {
                                        String qLct9R1Ik = ul9uLJUM.qLct9R1Ik(str26);
                                        if (!FrFCZD.M2b6zB(qLct9R1Ik)) {
                                            str18 = qLct9R1Ik;
                                            boolean QVd7WzeM9 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                                            List JDp16 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                                            Gs0LuPN wZgCypW = ul9uLJUM.wZgCypW("puppet");
                                            ul9uLJUM.qLct9R1Ik("id");
                                            ib3rYY Nz1TwXGk = Nz1TwXGk(wZgCypW);
                                            Gs0LuPN wZgCypW2 = ul9uLJUM.wZgCypW("rig");
                                            ul9uLJUM.qLct9R1Ik("id");
                                            eCD0vO1o nxY6Wnl = nxY6Wnl(wZgCypW2);
                                            Gs0LuPN wZgCypW3 = ul9uLJUM.wZgCypW("keyforms");
                                            ul9uLJUM.qLct9R1Ik("id");
                                            FibivntCh LjzdkTaiR = LjzdkTaiR(wZgCypW3);
                                            Gs0LuPN wZgCypW4 = ul9uLJUM.wZgCypW("warp");
                                            ul9uLJUM.qLct9R1Ik("id");
                                            arrayList4.add(new wrznDVW(pCMOplmOO2, pCMOplmOO3, rminpd3, cHcog, null, QVd7WzeM6, null, VqSO4Lt, VqSO4Lt2, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7, QVd7WzeM9, JDp16, Nz1TwXGk, nxY6Wnl, LjzdkTaiR, UhKhm3qDn(wZgCypW4), QVd7WzeM8, str18, 80));
                                            str22 = str29;
                                            str20 = str26;
                                            str23 = str17;
                                            str21 = str27;
                                            arrayList = arrayList4;
                                            NypfFTf = f2;
                                            it = it2;
                                            str19 = str25;
                                            gs0LuPN = gs0LuPN2;
                                            l844Z = owctuf;
                                            str24 = str16;
                                        }
                                    }
                                    str18 = null;
                                    boolean QVd7WzeM92 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                                    List JDp162 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                                    Gs0LuPN wZgCypW5 = ul9uLJUM.wZgCypW("puppet");
                                    ul9uLJUM.qLct9R1Ik("id");
                                    ib3rYY Nz1TwXGk2 = Nz1TwXGk(wZgCypW5);
                                    Gs0LuPN wZgCypW22 = ul9uLJUM.wZgCypW("rig");
                                    ul9uLJUM.qLct9R1Ik("id");
                                    eCD0vO1o nxY6Wnl2 = nxY6Wnl(wZgCypW22);
                                    Gs0LuPN wZgCypW32 = ul9uLJUM.wZgCypW("keyforms");
                                    ul9uLJUM.qLct9R1Ik("id");
                                    FibivntCh LjzdkTaiR2 = LjzdkTaiR(wZgCypW32);
                                    Gs0LuPN wZgCypW42 = ul9uLJUM.wZgCypW("warp");
                                    ul9uLJUM.qLct9R1Ik("id");
                                    arrayList4.add(new wrznDVW(pCMOplmOO2, pCMOplmOO3, rminpd3, cHcog, null, QVd7WzeM6, null, VqSO4Lt, VqSO4Lt2, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7, QVd7WzeM92, JDp162, Nz1TwXGk2, nxY6Wnl2, LjzdkTaiR2, UhKhm3qDn(wZgCypW42), QVd7WzeM8, str18, 80));
                                    str22 = str29;
                                    str20 = str26;
                                    str23 = str17;
                                    str21 = str27;
                                    arrayList = arrayList4;
                                    NypfFTf = f2;
                                    it = it2;
                                    str19 = str25;
                                    gs0LuPN = gs0LuPN2;
                                    l844Z = owctuf;
                                    str24 = str16;
                                }
                            }
                            Ads_z = true;
                            boolean QVd7WzeM72 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM82 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM922 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp1622 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW52 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk22 = Nz1TwXGk(wZgCypW52);
                            Gs0LuPN wZgCypW222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl22 = nxY6Wnl(wZgCypW222);
                            Gs0LuPN wZgCypW322 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR22 = LjzdkTaiR(wZgCypW322);
                            Gs0LuPN wZgCypW422 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO2, pCMOplmOO3, rminpd3, cHcog, null, QVd7WzeM6, null, VqSO4Lt, VqSO4Lt2, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM72, QVd7WzeM922, JDp1622, Nz1TwXGk22, nxY6Wnl22, LjzdkTaiR22, UhKhm3qDn(wZgCypW422), QVd7WzeM82, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        cHcog = bR5hKZl9;
                        String pCMOplmOO22 = ul9uLJUM.pCMOplmOO("id");
                        String pCMOplmOO32 = ul9uLJUM.pCMOplmOO("name");
                        if (!efpUr) {
                        }
                        rMiNPd rminpd32 = rminpd;
                        boolean QVd7WzeM62 = ul9uLJUM.QVd7WzeM("isLocked", false);
                        long VqSO4Lt3 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                        long VqSO4Lt22 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                        if (!ul9uLJUM.ADIKda(str29)) {
                        }
                        if (!ul9uLJUM.ADIKda(str27)) {
                        }
                        if (!(cHcog instanceof uPkbNEF)) {
                            if (!(cHcog instanceof WqvhZ9)) {
                            }
                            if ((wqvhZ9 == null ? wqvhZ9.l844Z : null) == null) {
                                Ads_z = false;
                                boolean QVd7WzeM722 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                                boolean QVd7WzeM822 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                                if (ul9uLJUM.ADIKda(str26)) {
                                }
                                str18 = null;
                                boolean QVd7WzeM9222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                                List JDp16222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                                Gs0LuPN wZgCypW522 = ul9uLJUM.wZgCypW("puppet");
                                ul9uLJUM.qLct9R1Ik("id");
                                ib3rYY Nz1TwXGk222 = Nz1TwXGk(wZgCypW522);
                                Gs0LuPN wZgCypW2222 = ul9uLJUM.wZgCypW("rig");
                                ul9uLJUM.qLct9R1Ik("id");
                                eCD0vO1o nxY6Wnl222 = nxY6Wnl(wZgCypW2222);
                                Gs0LuPN wZgCypW3222 = ul9uLJUM.wZgCypW("keyforms");
                                ul9uLJUM.qLct9R1Ik("id");
                                FibivntCh LjzdkTaiR222 = LjzdkTaiR(wZgCypW3222);
                                Gs0LuPN wZgCypW4222 = ul9uLJUM.wZgCypW("warp");
                                ul9uLJUM.qLct9R1Ik("id");
                                arrayList4.add(new wrznDVW(pCMOplmOO22, pCMOplmOO32, rminpd32, cHcog, null, QVd7WzeM62, null, VqSO4Lt3, VqSO4Lt22, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM722, QVd7WzeM9222, JDp16222, Nz1TwXGk222, nxY6Wnl222, LjzdkTaiR222, UhKhm3qDn(wZgCypW4222), QVd7WzeM822, str18, 80));
                                str22 = str29;
                                str20 = str26;
                                str23 = str17;
                                str21 = str27;
                                arrayList = arrayList4;
                                NypfFTf = f2;
                                it = it2;
                                str19 = str25;
                                gs0LuPN = gs0LuPN2;
                                l844Z = owctuf;
                                str24 = str16;
                            }
                        }
                        Ads_z = true;
                        boolean QVd7WzeM7222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                        boolean QVd7WzeM8222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                        if (ul9uLJUM.ADIKda(str26)) {
                        }
                        str18 = null;
                        boolean QVd7WzeM92222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                        List JDp162222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                        Gs0LuPN wZgCypW5222 = ul9uLJUM.wZgCypW("puppet");
                        ul9uLJUM.qLct9R1Ik("id");
                        ib3rYY Nz1TwXGk2222 = Nz1TwXGk(wZgCypW5222);
                        Gs0LuPN wZgCypW22222 = ul9uLJUM.wZgCypW("rig");
                        ul9uLJUM.qLct9R1Ik("id");
                        eCD0vO1o nxY6Wnl2222 = nxY6Wnl(wZgCypW22222);
                        Gs0LuPN wZgCypW32222 = ul9uLJUM.wZgCypW("keyforms");
                        ul9uLJUM.qLct9R1Ik("id");
                        FibivntCh LjzdkTaiR2222 = LjzdkTaiR(wZgCypW32222);
                        Gs0LuPN wZgCypW42222 = ul9uLJUM.wZgCypW("warp");
                        ul9uLJUM.qLct9R1Ik("id");
                        arrayList4.add(new wrznDVW(pCMOplmOO22, pCMOplmOO32, rminpd32, cHcog, null, QVd7WzeM62, null, VqSO4Lt3, VqSO4Lt22, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7222, QVd7WzeM92222, JDp162222, Nz1TwXGk2222, nxY6Wnl2222, LjzdkTaiR2222, UhKhm3qDn(wZgCypW42222), QVd7WzeM8222, str18, 80));
                        str22 = str29;
                        str20 = str26;
                        str23 = str17;
                        str21 = str27;
                        arrayList = arrayList4;
                        NypfFTf = f2;
                        it = it2;
                        str19 = str25;
                        gs0LuPN = gs0LuPN2;
                        l844Z = owctuf;
                        str24 = str16;
                    case -1767058109:
                        str16 = str24;
                        str17 = str30;
                        if (pCMOplmOO.equals("VECTOR")) {
                            List ul9uLJUM2 = ul9uLJUM(UgSSdblux.LyrUgTu("contours"));
                            float f8 = UI_f7;
                            float ETXmI = (float) UgSSdblux.ETXmI("width", 1.0d);
                            float ETXmI2 = (float) UgSSdblux.ETXmI("height", 1.0d);
                            long VqSO4Lt4 = UgSSdblux.VqSO4Lt(0L, "fillColor");
                            long VqSO4Lt5 = UgSSdblux.VqSO4Lt(4294967295L, "strokeColor");
                            try {
                                QVd7WzeM2 = etFoia.valueOf(UgSSdblux.qLct9R1Ik("fillRule"));
                            } catch (Throwable th2) {
                                QVd7WzeM2 = UI_s6jImW7A.QVd7WzeM(th2);
                            }
                            etFoia etfoia = etFoia.NON_ZERO;
                            if (DataModel_YFwOZ.whjgU(QVd7WzeM2)) {
                                QVd7WzeM2 = etfoia;
                            }
                            etFoia etfoia2 = (etFoia) QVd7WzeM2;
                            Gs0LuPN wZgCypW6 = UgSSdblux.wZgCypW("params");
                            if (wZgCypW6 != null) {
                                CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
                                for (Iterator AAWjF6fH = wZgCypW6.AAWjF6fH(); AAWjF6fH.hasNext(); AAWjF6fH = AAWjF6fH) {
                                    String str34 = (String) AAWjF6fH.next();
                                    cg2ol92z7.put(str34, Float.valueOf((float) wZgCypW6.ETXmI(str34, Double.NaN)));
                                    f8 = f8;
                                }
                                f2 = f8;
                                map2 = cg2ol92z7.whjgU();
                            } else {
                                f2 = f8;
                            }
                            cHcog = new I3SCFW(ul9uLJUM2, ETXmI, ETXmI2, VqSO4Lt4, VqSO4Lt5, etfoia2, map2, yzolvGg(UgSSdblux.wZgCypW("gradient")), UgSSdblux.QVd7WzeM("strokeOutside", false), 512);
                            String pCMOplmOO222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO322 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd322 = rminpd;
                            boolean QVd7WzeM622 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt32 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM72222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM82222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM922222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp1622222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW52222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk22222 = Nz1TwXGk(wZgCypW52222);
                            Gs0LuPN wZgCypW222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl22222 = nxY6Wnl(wZgCypW222222);
                            Gs0LuPN wZgCypW322222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR22222 = LjzdkTaiR(wZgCypW322222);
                            Gs0LuPN wZgCypW422222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO222, pCMOplmOO322, rminpd322, cHcog, null, QVd7WzeM622, null, VqSO4Lt32, VqSO4Lt222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM72222, QVd7WzeM922222, JDp1622222, Nz1TwXGk22222, nxY6Wnl22222, LjzdkTaiR22222, UhKhm3qDn(wZgCypW422222), QVd7WzeM82222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        } else {
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO2222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO3222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd3222 = rminpd;
                            boolean QVd7WzeM6222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt322 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt2222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM722222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM822222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM9222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp16222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW522222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk222222 = Nz1TwXGk(wZgCypW522222);
                            Gs0LuPN wZgCypW2222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl222222 = nxY6Wnl(wZgCypW2222222);
                            Gs0LuPN wZgCypW3222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR222222 = LjzdkTaiR(wZgCypW3222222);
                            Gs0LuPN wZgCypW4222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO2222, pCMOplmOO3222, rminpd3222, cHcog, null, QVd7WzeM6222, null, VqSO4Lt322, VqSO4Lt2222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM722222, QVd7WzeM9222222, JDp16222222, Nz1TwXGk222222, nxY6Wnl222222, LjzdkTaiR222222, UhKhm3qDn(wZgCypW4222222), QVd7WzeM822222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        break;
                    case 2571565:
                        str16 = str24;
                        if (pCMOplmOO.equals("TEXT")) {
                            String pCMOplmOO6 = UgSSdblux.pCMOplmOO("text");
                            float ETXmI3 = ((float) UgSSdblux.ETXmI("fontSize", 48.0d)) * UI_f7;
                            long VqSO4Lt6 = UgSSdblux.VqSO4Lt(4294967295L, "color");
                            long VqSO4Lt7 = UgSSdblux.VqSO4Lt(0L, "strokeColor");
                            float ETXmI4 = ((float) UgSSdblux.ETXmI("strokeWidth", 0.0d)) * UI_f7;
                            BigI2PrZs bigI2PrZs = gchGcLaB.Companion;
                            int yzolvGg = UgSSdblux.yzolvGg(400, "fontWeight");
                            bigI2PrZs.getClass();
                            gchGcLaB f6rOkeW2 = BigI2PrZs.f6rOkeW(yzolvGg);
                            FvyDl valueOf = FvyDl.valueOf(UgSSdblux.rj2oTU("textAlign", "CENTER"));
                            GaJFt2E valueOf2 = GaJFt2E.valueOf(UgSSdblux.rj2oTU("fontStyle", "NORMAL"));
                            float ETXmI5 = (float) UgSSdblux.ETXmI("width", 500.0d);
                            float ETXmI6 = (float) UgSSdblux.ETXmI("height", 100.0d);
                            float ETXmI7 = (float) UgSSdblux.ETXmI("lineHeight", 1.2d);
                            float ETXmI8 = ((float) UgSSdblux.ETXmI("letterSpacing", 0.0d)) * UI_f7;
                            str17 = str30;
                            String pCMOplmOO7 = UgSSdblux.ADIKda(str17) ? UgSSdblux.pCMOplmOO(str17) : null;
                            List jFnKp = jFnKp(UgSSdblux);
                            p6aM5 yzolvGg2 = yzolvGg(UgSSdblux.wZgCypW("gradient"));
                            Gs0LuPN wZgCypW7 = UgSSdblux.wZgCypW("pathOptions");
                            if (wZgCypW7 != null) {
                                String qLct9R1Ik2 = wZgCypW7.qLct9R1Ik("maskId");
                                String str35 = qLct9R1Ik2.length() > 0 ? qLct9R1Ik2 : null;
                                if (str35 != null) {
                                    boolean QVd7WzeM10 = wZgCypW7.QVd7WzeM("reverse", false);
                                    boolean QVd7WzeM11 = wZgCypW7.QVd7WzeM("perpendicular", true);
                                    boolean QVd7WzeM12 = wZgCypW7.QVd7WzeM("forceAlignment", false);
                                    float ETXmI9 = (float) wZgCypW7.ETXmI("firstMargin", 0.0d);
                                    float Ads_f9 = Math.abs(ETXmI9) <= Float.MAX_VALUE ? ETXmI9 : TimelineKeyframeEngine.ezDzCv6;
                                    float ETXmI10 = (float) wZgCypW7.ETXmI("lastMargin", 0.0d);
                                    lRzXLP = new LRzXLP(str35, QVd7WzeM10, QVd7WzeM11, QVd7WzeM12, Ads_f9, Math.abs(ETXmI10) <= Float.MAX_VALUE ? ETXmI10 : TimelineKeyframeEngine.ezDzCv6, 64);
                                    bR5hKZl9 = DeqBrqJkz(UgSSdblux, new yNf4kkN(pCMOplmOO6, ETXmI3, VqSO4Lt6, VqSO4Lt7, ETXmI4, f6rOkeW2, valueOf, ETXmI5, ETXmI6, pCMOplmOO7, ETXmI7, ETXmI8, valueOf2, jFnKp, yzolvGg2, lRzXLP, 2031616), UI_f7);
                                    f2 = UI_f7;
                                    cHcog = bR5hKZl9;
                                    String pCMOplmOO22222 = ul9uLJUM.pCMOplmOO("id");
                                    String pCMOplmOO32222 = ul9uLJUM.pCMOplmOO("name");
                                    if (!efpUr) {
                                    }
                                    rMiNPd rminpd32222 = rminpd;
                                    boolean QVd7WzeM62222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                                    long VqSO4Lt3222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                                    long VqSO4Lt22222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                                    if (!ul9uLJUM.ADIKda(str29)) {
                                    }
                                    if (!ul9uLJUM.ADIKda(str27)) {
                                    }
                                    if (!(cHcog instanceof uPkbNEF)) {
                                    }
                                    Ads_z = true;
                                    boolean QVd7WzeM7222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                                    boolean QVd7WzeM8222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                                    if (ul9uLJUM.ADIKda(str26)) {
                                    }
                                    str18 = null;
                                    boolean QVd7WzeM92222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                                    List JDp162222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                                    Gs0LuPN wZgCypW5222222 = ul9uLJUM.wZgCypW("puppet");
                                    ul9uLJUM.qLct9R1Ik("id");
                                    ib3rYY Nz1TwXGk2222222 = Nz1TwXGk(wZgCypW5222222);
                                    Gs0LuPN wZgCypW22222222 = ul9uLJUM.wZgCypW("rig");
                                    ul9uLJUM.qLct9R1Ik("id");
                                    eCD0vO1o nxY6Wnl2222222 = nxY6Wnl(wZgCypW22222222);
                                    Gs0LuPN wZgCypW32222222 = ul9uLJUM.wZgCypW("keyforms");
                                    ul9uLJUM.qLct9R1Ik("id");
                                    FibivntCh LjzdkTaiR2222222 = LjzdkTaiR(wZgCypW32222222);
                                    Gs0LuPN wZgCypW42222222 = ul9uLJUM.wZgCypW("warp");
                                    ul9uLJUM.qLct9R1Ik("id");
                                    arrayList4.add(new wrznDVW(pCMOplmOO22222, pCMOplmOO32222, rminpd32222, cHcog, null, QVd7WzeM62222, null, VqSO4Lt3222, VqSO4Lt22222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7222222, QVd7WzeM92222222, JDp162222222, Nz1TwXGk2222222, nxY6Wnl2222222, LjzdkTaiR2222222, UhKhm3qDn(wZgCypW42222222), QVd7WzeM8222222, str18, 80));
                                    str22 = str29;
                                    str20 = str26;
                                    str23 = str17;
                                    str21 = str27;
                                    arrayList = arrayList4;
                                    NypfFTf = f2;
                                    it = it2;
                                    str19 = str25;
                                    gs0LuPN = gs0LuPN2;
                                    l844Z = owctuf;
                                    str24 = str16;
                                }
                            }
                            lRzXLP = null;
                            bR5hKZl9 = DeqBrqJkz(UgSSdblux, new yNf4kkN(pCMOplmOO6, ETXmI3, VqSO4Lt6, VqSO4Lt7, ETXmI4, f6rOkeW2, valueOf, ETXmI5, ETXmI6, pCMOplmOO7, ETXmI7, ETXmI8, valueOf2, jFnKp, yzolvGg2, lRzXLP, 2031616), UI_f7);
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO322222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd322222 = rminpd;
                            boolean QVd7WzeM622222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt32222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM72222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM82222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM922222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp1622222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW52222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk22222222 = Nz1TwXGk(wZgCypW52222222);
                            Gs0LuPN wZgCypW222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl22222222 = nxY6Wnl(wZgCypW222222222);
                            Gs0LuPN wZgCypW322222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR22222222 = LjzdkTaiR(wZgCypW322222222);
                            Gs0LuPN wZgCypW422222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO222222, pCMOplmOO322222, rminpd322222, cHcog, null, QVd7WzeM622222, null, VqSO4Lt32222, VqSO4Lt222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM72222222, QVd7WzeM922222222, JDp1622222222, Nz1TwXGk22222222, nxY6Wnl22222222, LjzdkTaiR22222222, UhKhm3qDn(wZgCypW422222222), QVd7WzeM82222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        } else {
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO2222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO3222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd3222222 = rminpd;
                            boolean QVd7WzeM6222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt322222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt2222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM722222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM822222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM9222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp16222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW522222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk222222222 = Nz1TwXGk(wZgCypW522222222);
                            Gs0LuPN wZgCypW2222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl222222222 = nxY6Wnl(wZgCypW2222222222);
                            Gs0LuPN wZgCypW3222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR222222222 = LjzdkTaiR(wZgCypW3222222222);
                            Gs0LuPN wZgCypW4222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO2222222, pCMOplmOO3222222, rminpd3222222, cHcog, null, QVd7WzeM6222222, null, VqSO4Lt322222, VqSO4Lt2222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM722222222, QVd7WzeM9222222222, JDp16222222222, Nz1TwXGk222222222, nxY6Wnl222222222, LjzdkTaiR222222222, UhKhm3qDn(wZgCypW4222222222), QVd7WzeM822222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        break;
                    case 62628790:
                        str16 = str24;
                        if (pCMOplmOO.equals("AUDIO")) {
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = new hXQHzPE1(1, UgSSdblux.VqSO4Lt(10000L, "durationMs"), UgSSdblux.VqSO4Lt(0L, "startOffsetMs"), UgSSdblux.pCMOplmOO("assetPath"), UgSSdblux.rj2oTU("title", "Audio"));
                            String pCMOplmOO22222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO32222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd32222222 = rminpd;
                            boolean QVd7WzeM62222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt3222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt22222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM7222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM8222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM92222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp162222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW5222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk2222222222 = Nz1TwXGk(wZgCypW5222222222);
                            Gs0LuPN wZgCypW22222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl2222222222 = nxY6Wnl(wZgCypW22222222222);
                            Gs0LuPN wZgCypW32222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR2222222222 = LjzdkTaiR(wZgCypW32222222222);
                            Gs0LuPN wZgCypW42222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO22222222, pCMOplmOO32222222, rminpd32222222, cHcog, null, QVd7WzeM62222222, null, VqSO4Lt3222222, VqSO4Lt22222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7222222222, QVd7WzeM92222222222, JDp162222222222, Nz1TwXGk2222222222, nxY6Wnl2222222222, LjzdkTaiR2222222222, UhKhm3qDn(wZgCypW42222222222), QVd7WzeM8222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        } else {
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO322222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd322222222 = rminpd;
                            boolean QVd7WzeM622222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt32222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM72222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM82222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM922222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp1622222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW52222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk22222222222 = Nz1TwXGk(wZgCypW52222222222);
                            Gs0LuPN wZgCypW222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl22222222222 = nxY6Wnl(wZgCypW222222222222);
                            Gs0LuPN wZgCypW322222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR22222222222 = LjzdkTaiR(wZgCypW322222222222);
                            Gs0LuPN wZgCypW422222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO222222222, pCMOplmOO322222222, rminpd322222222, cHcog, null, QVd7WzeM622222222, null, VqSO4Lt32222222, VqSO4Lt222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM72222222222, QVd7WzeM922222222222, JDp1622222222222, Nz1TwXGk22222222222, nxY6Wnl22222222222, LjzdkTaiR22222222222, UhKhm3qDn(wZgCypW422222222222), QVd7WzeM82222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        break;
                    case 68091487:
                        str16 = str24;
                        if (pCMOplmOO.equals("GROUP")) {
                            owCtUf LyrUgTu2 = UgSSdblux.LyrUgTu("childIds");
                            if (LyrUgTu2 != null) {
                                yLL1s rinpGNjq63 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu2.UgSSdblux());
                                r2 = new ArrayList(vughN.nRQYckxJL(rinpGNjq63, 10));
                                Iterator it4 = rinpGNjq63.iterator();
                                while (((vga4y9f) it4).hasNext()) {
                                    r2.add(LyrUgTu2.l844Z(((vga4y9f) it4).nextInt()));
                                }
                            } else {
                                r2 = list;
                            }
                            Float valueOf3 = UgSSdblux.ADIKda("anchorX") ? Float.valueOf((float) UgSSdblux.ezDzCv6("anchorX")) : null;
                            Float valueOf4 = UgSSdblux.ADIKda("anchorY") ? Float.valueOf((float) UgSSdblux.ezDzCv6("anchorY")) : null;
                            boolean whjgU2 = UgSSdblux.ADIKda("collapse") ? UgSSdblux.whjgU("collapse") : UgSSdblux.QVd7WzeM("cameraPassThrough", false);
                            S3jQSesO AAWjF6fH2 = PoseTrack_qaKvrPKX.AAWjF6fH(UgSSdblux.wZgCypW("scene"));
                            WqvhZ9 wqvhZ92 = new WqvhZ9(r2, valueOf3, valueOf4, whjgU2, AAWjF6fH2);
                            bR5hKZl9 = (AAWjF6fH2 == null || whjgU2) ? wqvhZ92 : WqvhZ9.f6rOkeW(wqvhZ92, null, null, null, true, null, 23);
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO2222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO3222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd3222222222 = rminpd;
                            boolean QVd7WzeM6222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt322222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt2222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM722222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM822222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM9222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp16222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW522222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk222222222222 = Nz1TwXGk(wZgCypW522222222222);
                            Gs0LuPN wZgCypW2222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl222222222222 = nxY6Wnl(wZgCypW2222222222222);
                            Gs0LuPN wZgCypW3222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR222222222222 = LjzdkTaiR(wZgCypW3222222222222);
                            Gs0LuPN wZgCypW4222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO2222222222, pCMOplmOO3222222222, rminpd3222222222, cHcog, null, QVd7WzeM6222222222, null, VqSO4Lt322222222, VqSO4Lt2222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM722222222222, QVd7WzeM9222222222222, JDp16222222222222, Nz1TwXGk222222222222, nxY6Wnl222222222222, LjzdkTaiR222222222222, UhKhm3qDn(wZgCypW4222222222222), QVd7WzeM822222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        } else {
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO22222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO32222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd32222222222 = rminpd;
                            boolean QVd7WzeM62222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt3222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt22222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM7222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM8222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM92222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp162222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW5222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk2222222222222 = Nz1TwXGk(wZgCypW5222222222222);
                            Gs0LuPN wZgCypW22222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl2222222222222 = nxY6Wnl(wZgCypW22222222222222);
                            Gs0LuPN wZgCypW32222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR2222222222222 = LjzdkTaiR(wZgCypW32222222222222);
                            Gs0LuPN wZgCypW42222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO22222222222, pCMOplmOO32222222222, rminpd32222222222, cHcog, null, QVd7WzeM62222222222, null, VqSO4Lt3222222222, VqSO4Lt22222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7222222222222, QVd7WzeM92222222222222, JDp162222222222222, Nz1TwXGk2222222222222, nxY6Wnl2222222222222, LjzdkTaiR2222222222222, UhKhm3qDn(wZgCypW42222222222222), QVd7WzeM8222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        break;
                    case 69775675:
                        str16 = str24;
                        if (pCMOplmOO.equals("IMAGE")) {
                            cHcog = new bDB2c(UgSSdblux.pCMOplmOO("assetPath"), UgSSdblux.yzolvGg(1920, "width"), UgSSdblux.yzolvGg(1080, "height"), 17);
                            str17 = str30;
                            f2 = UI_f7;
                            String pCMOplmOO222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO322222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd322222222222 = rminpd;
                            boolean QVd7WzeM622222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt32222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM72222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM82222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM922222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp1622222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW52222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk22222222222222 = Nz1TwXGk(wZgCypW52222222222222);
                            Gs0LuPN wZgCypW222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl22222222222222 = nxY6Wnl(wZgCypW222222222222222);
                            Gs0LuPN wZgCypW322222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR22222222222222 = LjzdkTaiR(wZgCypW322222222222222);
                            Gs0LuPN wZgCypW422222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO222222222222, pCMOplmOO322222222222, rminpd322222222222, cHcog, null, QVd7WzeM622222222222, null, VqSO4Lt32222222222, VqSO4Lt222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM72222222222222, QVd7WzeM922222222222222, JDp1622222222222222, Nz1TwXGk22222222222222, nxY6Wnl22222222222222, LjzdkTaiR22222222222222, UhKhm3qDn(wZgCypW422222222222222), QVd7WzeM82222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        str17 = str30;
                        f2 = UI_f7;
                        cHcog = bR5hKZl9;
                        String pCMOplmOO2222222222222 = ul9uLJUM.pCMOplmOO("id");
                        String pCMOplmOO3222222222222 = ul9uLJUM.pCMOplmOO("name");
                        if (!efpUr) {
                        }
                        rMiNPd rminpd3222222222222 = rminpd;
                        boolean QVd7WzeM6222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                        long VqSO4Lt322222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                        long VqSO4Lt2222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                        if (!ul9uLJUM.ADIKda(str29)) {
                        }
                        if (!ul9uLJUM.ADIKda(str27)) {
                        }
                        if (!(cHcog instanceof uPkbNEF)) {
                        }
                        Ads_z = true;
                        boolean QVd7WzeM722222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                        boolean QVd7WzeM822222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                        if (ul9uLJUM.ADIKda(str26)) {
                        }
                        str18 = null;
                        boolean QVd7WzeM9222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                        List JDp16222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                        Gs0LuPN wZgCypW522222222222222 = ul9uLJUM.wZgCypW("puppet");
                        ul9uLJUM.qLct9R1Ik("id");
                        ib3rYY Nz1TwXGk222222222222222 = Nz1TwXGk(wZgCypW522222222222222);
                        Gs0LuPN wZgCypW2222222222222222 = ul9uLJUM.wZgCypW("rig");
                        ul9uLJUM.qLct9R1Ik("id");
                        eCD0vO1o nxY6Wnl222222222222222 = nxY6Wnl(wZgCypW2222222222222222);
                        Gs0LuPN wZgCypW3222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                        ul9uLJUM.qLct9R1Ik("id");
                        FibivntCh LjzdkTaiR222222222222222 = LjzdkTaiR(wZgCypW3222222222222222);
                        Gs0LuPN wZgCypW4222222222222222 = ul9uLJUM.wZgCypW("warp");
                        ul9uLJUM.qLct9R1Ik("id");
                        arrayList4.add(new wrznDVW(pCMOplmOO2222222222222, pCMOplmOO3222222222222, rminpd3222222222222, cHcog, null, QVd7WzeM6222222222222, null, VqSO4Lt322222222222, VqSO4Lt2222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM722222222222222, QVd7WzeM9222222222222222, JDp16222222222222222, Nz1TwXGk222222222222222, nxY6Wnl222222222222222, LjzdkTaiR222222222222222, UhKhm3qDn(wZgCypW4222222222222222), QVd7WzeM822222222222222, str18, 80));
                        str22 = str29;
                        str20 = str26;
                        str23 = str17;
                        str21 = str27;
                        arrayList = arrayList4;
                        NypfFTf = f2;
                        it = it2;
                        str19 = str25;
                        gs0LuPN = gs0LuPN2;
                        l844Z = owctuf;
                        str24 = str16;
                        break;
                    case 72432886:
                        str16 = str24;
                        if (pCMOplmOO.equals("LIGHT")) {
                            bR5hKZl9 = EffectDef_swMCD5Wa.O6GpiiET(UgSSdblux);
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO22222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO32222222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd32222222222222 = rminpd;
                            boolean QVd7WzeM62222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt3222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt22222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM7222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM8222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM92222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp162222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW5222222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk2222222222222222 = Nz1TwXGk(wZgCypW5222222222222222);
                            Gs0LuPN wZgCypW22222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl2222222222222222 = nxY6Wnl(wZgCypW22222222222222222);
                            Gs0LuPN wZgCypW32222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR2222222222222222 = LjzdkTaiR(wZgCypW32222222222222222);
                            Gs0LuPN wZgCypW42222222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO22222222222222, pCMOplmOO32222222222222, rminpd32222222222222, cHcog, null, QVd7WzeM62222222222222, null, VqSO4Lt3222222222222, VqSO4Lt22222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7222222222222222, QVd7WzeM92222222222222222, JDp162222222222222222, Nz1TwXGk2222222222222222, nxY6Wnl2222222222222222, LjzdkTaiR2222222222222222, UhKhm3qDn(wZgCypW42222222222222222), QVd7WzeM8222222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        str17 = str30;
                        f2 = UI_f7;
                        cHcog = bR5hKZl9;
                        String pCMOplmOO222222222222222 = ul9uLJUM.pCMOplmOO("id");
                        String pCMOplmOO322222222222222 = ul9uLJUM.pCMOplmOO("name");
                        if (!efpUr) {
                        }
                        rMiNPd rminpd322222222222222 = rminpd;
                        boolean QVd7WzeM622222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                        long VqSO4Lt32222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                        long VqSO4Lt222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                        if (!ul9uLJUM.ADIKda(str29)) {
                        }
                        if (!ul9uLJUM.ADIKda(str27)) {
                        }
                        if (!(cHcog instanceof uPkbNEF)) {
                        }
                        Ads_z = true;
                        boolean QVd7WzeM72222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                        boolean QVd7WzeM82222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                        if (ul9uLJUM.ADIKda(str26)) {
                        }
                        str18 = null;
                        boolean QVd7WzeM922222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                        List JDp1622222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                        Gs0LuPN wZgCypW52222222222222222 = ul9uLJUM.wZgCypW("puppet");
                        ul9uLJUM.qLct9R1Ik("id");
                        ib3rYY Nz1TwXGk22222222222222222 = Nz1TwXGk(wZgCypW52222222222222222);
                        Gs0LuPN wZgCypW222222222222222222 = ul9uLJUM.wZgCypW("rig");
                        ul9uLJUM.qLct9R1Ik("id");
                        eCD0vO1o nxY6Wnl22222222222222222 = nxY6Wnl(wZgCypW222222222222222222);
                        Gs0LuPN wZgCypW322222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                        ul9uLJUM.qLct9R1Ik("id");
                        FibivntCh LjzdkTaiR22222222222222222 = LjzdkTaiR(wZgCypW322222222222222222);
                        Gs0LuPN wZgCypW422222222222222222 = ul9uLJUM.wZgCypW("warp");
                        ul9uLJUM.qLct9R1Ik("id");
                        arrayList4.add(new wrznDVW(pCMOplmOO222222222222222, pCMOplmOO322222222222222, rminpd322222222222222, cHcog, null, QVd7WzeM622222222222222, null, VqSO4Lt32222222222222, VqSO4Lt222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM72222222222222222, QVd7WzeM922222222222222222, JDp1622222222222222222, Nz1TwXGk22222222222222222, nxY6Wnl22222222222222222, LjzdkTaiR22222222222222222, UhKhm3qDn(wZgCypW422222222222222222), QVd7WzeM82222222222222222, str18, 80));
                        str22 = str29;
                        str20 = str26;
                        str23 = str17;
                        str21 = str27;
                        arrayList = arrayList4;
                        NypfFTf = f2;
                        it = it2;
                        str19 = str25;
                        gs0LuPN = gs0LuPN2;
                        l844Z = owctuf;
                        str24 = str16;
                        break;
                    case 78862209:
                        if (pCMOplmOO.equals("SHAPE")) {
                            try {
                                QVd7WzeM3 = yToyNaXI.valueOf(UgSSdblux.pCMOplmOO("shapeType"));
                            } catch (Throwable th3) {
                                QVd7WzeM3 = UI_s6jImW7A.QVd7WzeM(th3);
                            }
                            yToyNaXI ytoynaxi = yToyNaXI.RECTANGLE;
                            if (DataModel_YFwOZ.whjgU(QVd7WzeM3)) {
                                QVd7WzeM3 = ytoynaxi;
                            }
                            yToyNaXI ytoynaxi2 = (yToyNaXI) QVd7WzeM3;
                            long HFMOOd6dn = UgSSdblux.HFMOOd6dn("fillColor");
                            long VqSO4Lt8 = UgSSdblux.VqSO4Lt(0L, "strokeColor");
                            float ETXmI11 = (float) UgSSdblux.ETXmI("strokeWidth", 0.0d);
                            float ETXmI12 = (float) UgSSdblux.ETXmI("width", 200.0d);
                            float ETXmI13 = (float) UgSSdblux.ETXmI("height", 200.0d);
                            float ETXmI14 = (float) UgSSdblux.ETXmI("cornerRadius", 0.0d);
                            int yzolvGg3 = UgSSdblux.yzolvGg(5, "pointCount");
                            float ETXmI15 = (float) UgSSdblux.ETXmI("innerRatio", 0.4d);
                            float ETXmI16 = (float) UgSSdblux.ETXmI("ringThickness", 0.2d);
                            float ETXmI17 = (float) UgSSdblux.ETXmI("sweepAngle", 270.0d);
                            Gs0LuPN wZgCypW8 = UgSSdblux.wZgCypW("params");
                            if (wZgCypW8 != null) {
                                CG2OL92Z7 cg2ol92z72 = new CG2OL92Z7();
                                Iterator AAWjF6fH3 = wZgCypW8.AAWjF6fH();
                                while (AAWjF6fH3.hasNext()) {
                                    float f10 = ETXmI11;
                                    String str36 = (String) AAWjF6fH3.next();
                                    cg2ol92z72.put(str36, Float.valueOf((float) wZgCypW8.ETXmI(str36, Double.NaN)));
                                    str24 = str24;
                                    ETXmI11 = f10;
                                    ETXmI13 = ETXmI13;
                                    ETXmI14 = ETXmI14;
                                    ETXmI15 = ETXmI15;
                                }
                                f3 = ETXmI11;
                                f4 = ETXmI13;
                                f5 = ETXmI14;
                                f6 = ETXmI15;
                                str16 = str24;
                                map2 = cg2ol92z72.whjgU();
                            } else {
                                f3 = ETXmI11;
                                f4 = ETXmI13;
                                f5 = ETXmI14;
                                f6 = ETXmI15;
                                str16 = str24;
                            }
                            BR5hKZl9 dqe5kkz = new dqe5KkZ(ytoynaxi2, HFMOOd6dn, VqSO4Lt8, f3, ETXmI12, f4, f5, yzolvGg3, f6, ETXmI16, ETXmI17, map2, yzolvGg(UgSSdblux.wZgCypW("gradient")));
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = dqe5kkz;
                            String pCMOplmOO2222222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO3222222222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd3222222222222222 = rminpd;
                            boolean QVd7WzeM6222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt322222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt2222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM722222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM822222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM9222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp16222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW522222222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk222222222222222222 = Nz1TwXGk(wZgCypW522222222222222222);
                            Gs0LuPN wZgCypW2222222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl222222222222222222 = nxY6Wnl(wZgCypW2222222222222222222);
                            Gs0LuPN wZgCypW3222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR222222222222222222 = LjzdkTaiR(wZgCypW3222222222222222222);
                            Gs0LuPN wZgCypW4222222222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO2222222222222222, pCMOplmOO3222222222222222, rminpd3222222222222222, cHcog, null, QVd7WzeM6222222222222222, null, VqSO4Lt322222222222222, VqSO4Lt2222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM722222222222222222, QVd7WzeM9222222222222222222, JDp16222222222222222222, Nz1TwXGk222222222222222222, nxY6Wnl222222222222222222, LjzdkTaiR222222222222222222, UhKhm3qDn(wZgCypW4222222222222222222), QVd7WzeM822222222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        str16 = str24;
                        str17 = str30;
                        f2 = UI_f7;
                        cHcog = bR5hKZl9;
                        String pCMOplmOO22222222222222222 = ul9uLJUM.pCMOplmOO("id");
                        String pCMOplmOO32222222222222222 = ul9uLJUM.pCMOplmOO("name");
                        if (!efpUr) {
                        }
                        rMiNPd rminpd32222222222222222 = rminpd;
                        boolean QVd7WzeM62222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                        long VqSO4Lt3222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                        long VqSO4Lt22222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                        if (!ul9uLJUM.ADIKda(str29)) {
                        }
                        if (!ul9uLJUM.ADIKda(str27)) {
                        }
                        if (!(cHcog instanceof uPkbNEF)) {
                        }
                        Ads_z = true;
                        boolean QVd7WzeM7222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                        boolean QVd7WzeM8222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                        if (ul9uLJUM.ADIKda(str26)) {
                        }
                        str18 = null;
                        boolean QVd7WzeM92222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                        List JDp162222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                        Gs0LuPN wZgCypW5222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                        ul9uLJUM.qLct9R1Ik("id");
                        ib3rYY Nz1TwXGk2222222222222222222 = Nz1TwXGk(wZgCypW5222222222222222222);
                        Gs0LuPN wZgCypW22222222222222222222 = ul9uLJUM.wZgCypW("rig");
                        ul9uLJUM.qLct9R1Ik("id");
                        eCD0vO1o nxY6Wnl2222222222222222222 = nxY6Wnl(wZgCypW22222222222222222222);
                        Gs0LuPN wZgCypW32222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                        ul9uLJUM.qLct9R1Ik("id");
                        FibivntCh LjzdkTaiR2222222222222222222 = LjzdkTaiR(wZgCypW32222222222222222222);
                        Gs0LuPN wZgCypW42222222222222222222 = ul9uLJUM.wZgCypW("warp");
                        ul9uLJUM.qLct9R1Ik("id");
                        arrayList4.add(new wrznDVW(pCMOplmOO22222222222222222, pCMOplmOO32222222222222222, rminpd32222222222222222, cHcog, null, QVd7WzeM62222222222222222, null, VqSO4Lt3222222222222222, VqSO4Lt22222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7222222222222222222, QVd7WzeM92222222222222222222, JDp162222222222222222222, Nz1TwXGk2222222222222222222, nxY6Wnl2222222222222222222, LjzdkTaiR2222222222222222222, UhKhm3qDn(wZgCypW42222222222222222222), QVd7WzeM8222222222222222222, str18, 80));
                        str22 = str29;
                        str20 = str26;
                        str23 = str17;
                        str21 = str27;
                        arrayList = arrayList4;
                        NypfFTf = f2;
                        it = it2;
                        str19 = str25;
                        gs0LuPN = gs0LuPN2;
                        l844Z = owctuf;
                        str24 = str16;
                        break;
                    case 79081099:
                        if (pCMOplmOO.equals("SOLID")) {
                            str16 = str24;
                            str17 = str30;
                            cHcog = new osrqzj57(UgSSdblux.HFMOOd6dn("color"), (float) UgSSdblux.ETXmI("width", 1920.0d), (float) UgSSdblux.ETXmI("height", 1080.0d), yzolvGg(UgSSdblux.wZgCypW("gradient")));
                            f2 = UI_f7;
                            String pCMOplmOO222222222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO322222222222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd322222222222222222 = rminpd;
                            boolean QVd7WzeM622222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt32222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM72222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM82222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM922222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp1622222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW52222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk22222222222222222222 = Nz1TwXGk(wZgCypW52222222222222222222);
                            Gs0LuPN wZgCypW222222222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl22222222222222222222 = nxY6Wnl(wZgCypW222222222222222222222);
                            Gs0LuPN wZgCypW322222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR22222222222222222222 = LjzdkTaiR(wZgCypW322222222222222222222);
                            Gs0LuPN wZgCypW422222222222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO222222222222222222, pCMOplmOO322222222222222222, rminpd322222222222222222, cHcog, null, QVd7WzeM622222222222222222, null, VqSO4Lt32222222222222222, VqSO4Lt222222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM72222222222222222222, QVd7WzeM922222222222222222222, JDp1622222222222222222222, Nz1TwXGk22222222222222222222, nxY6Wnl22222222222222222222, LjzdkTaiR22222222222222222222, UhKhm3qDn(wZgCypW422222222222222222222), QVd7WzeM82222222222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        } else {
                            str16 = str24;
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO2222222222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO3222222222222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd3222222222222222222 = rminpd;
                            boolean QVd7WzeM6222222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt322222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt2222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM722222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM822222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM9222222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp16222222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW522222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk222222222222222222222 = Nz1TwXGk(wZgCypW522222222222222222222);
                            Gs0LuPN wZgCypW2222222222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl222222222222222222222 = nxY6Wnl(wZgCypW2222222222222222222222);
                            Gs0LuPN wZgCypW3222222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR222222222222222222222 = LjzdkTaiR(wZgCypW3222222222222222222222);
                            Gs0LuPN wZgCypW4222222222222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO2222222222222222222, pCMOplmOO3222222222222222222, rminpd3222222222222222222, cHcog, null, QVd7WzeM6222222222222222222, null, VqSO4Lt322222222222222222, VqSO4Lt2222222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM722222222222222222222, QVd7WzeM9222222222222222222222, JDp16222222222222222222222, Nz1TwXGk222222222222222222222, nxY6Wnl222222222222222222222, LjzdkTaiR222222222222222222222, UhKhm3qDn(wZgCypW4222222222222222222222), QVd7WzeM822222222222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        break;
                    case 81665115:
                        if (pCMOplmOO.equals("VIDEO")) {
                            String pCMOplmOO8 = UgSSdblux.pCMOplmOO("assetPath");
                            int yzolvGg4 = UgSSdblux.yzolvGg(1920, "originalWidth");
                            int yzolvGg5 = UgSSdblux.yzolvGg(1080, "originalHeight");
                            long VqSO4Lt9 = UgSSdblux.VqSO4Lt(10000L, "durationMs");
                            long VqSO4Lt10 = UgSSdblux.VqSO4Lt(0L, "startOffsetMs");
                            long VqSO4Lt11 = UgSSdblux.VqSO4Lt(0L, "endOffsetMs");
                            String pCMOplmOO9 = UgSSdblux.ADIKda(str24) ? UgSSdblux.pCMOplmOO(str24) : null;
                            nyPG7 wZgCypW9 = EffectDef_SzY3wFc.wZgCypW(UgSSdblux.wZgCypW("stabilizer"));
                            n2CaYEPnS n2cayepns = pbcfT.Companion;
                            String pCMOplmOO10 = UgSSdblux.ADIKda("interpolation") ? UgSSdblux.pCMOplmOO("interpolation") : null;
                            n2cayepns.getClass();
                            str16 = str24;
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = new FLGIkr(pCMOplmOO8, yzolvGg4, yzolvGg5, VqSO4Lt9, VqSO4Lt10, VqSO4Lt11, pCMOplmOO9, wZgCypW9, n2CaYEPnS.f6rOkeW(pCMOplmOO10), 1);
                            String pCMOplmOO22222222222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO32222222222222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd32222222222222222222 = rminpd;
                            boolean QVd7WzeM62222222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt3222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt22222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM7222222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM8222222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM92222222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp162222222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW5222222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk2222222222222222222222 = Nz1TwXGk(wZgCypW5222222222222222222222);
                            Gs0LuPN wZgCypW22222222222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl2222222222222222222222 = nxY6Wnl(wZgCypW22222222222222222222222);
                            Gs0LuPN wZgCypW32222222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR2222222222222222222222 = LjzdkTaiR(wZgCypW32222222222222222222222);
                            Gs0LuPN wZgCypW42222222222222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO22222222222222222222, pCMOplmOO32222222222222222222, rminpd32222222222222222222, cHcog, null, QVd7WzeM62222222222222222222, null, VqSO4Lt3222222222222222222, VqSO4Lt22222222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7222222222222222222222, QVd7WzeM92222222222222222222222, JDp162222222222222222222222, Nz1TwXGk2222222222222222222222, nxY6Wnl2222222222222222222222, LjzdkTaiR2222222222222222222222, UhKhm3qDn(wZgCypW42222222222222222222222), QVd7WzeM8222222222222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        } else {
                            str16 = str24;
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO222222222222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO322222222222222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd322222222222222222222 = rminpd;
                            boolean QVd7WzeM622222222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt32222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM72222222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM82222222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM922222222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp1622222222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW52222222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk22222222222222222222222 = Nz1TwXGk(wZgCypW52222222222222222222222);
                            Gs0LuPN wZgCypW222222222222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl22222222222222222222222 = nxY6Wnl(wZgCypW222222222222222222222222);
                            Gs0LuPN wZgCypW322222222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR22222222222222222222222 = LjzdkTaiR(wZgCypW322222222222222222222222);
                            Gs0LuPN wZgCypW422222222222222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO222222222222222222222, pCMOplmOO322222222222222222222, rminpd322222222222222222222, cHcog, null, QVd7WzeM622222222222222222222, null, VqSO4Lt32222222222222222222, VqSO4Lt222222222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM72222222222222222222222, QVd7WzeM922222222222222222222222, JDp1622222222222222222222222, Nz1TwXGk22222222222222222222222, nxY6Wnl22222222222222222222222, LjzdkTaiR22222222222222222222222, UhKhm3qDn(wZgCypW422222222222222222222222), QVd7WzeM82222222222222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        break;
                    case 1944939322:
                        if (pCMOplmOO.equals("MODEL3D")) {
                            try {
                                PoseTrack_gUo9vfan kYyJL6z = EffectDef_r20.kYyJL6z(UgSSdblux);
                                if (kYyJL6z.ezDzCv6() != null) {
                                    list = jFnKp(UgSSdblux);
                                }
                                bR5hKZl9 = new uPkbNEF(kYyJL6z, list);
                            } catch (Exception unused) {
                                ul9uLJUM.qLct9R1Ik("id");
                            }
                            str16 = str24;
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO2222222222222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO3222222222222222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd3222222222222222222222 = rminpd;
                            boolean QVd7WzeM6222222222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt322222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt2222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM722222222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM822222222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM9222222222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp16222222222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW522222222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk222222222222222222222222 = Nz1TwXGk(wZgCypW522222222222222222222222);
                            Gs0LuPN wZgCypW2222222222222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl222222222222222222222222 = nxY6Wnl(wZgCypW2222222222222222222222222);
                            Gs0LuPN wZgCypW3222222222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR222222222222222222222222 = LjzdkTaiR(wZgCypW3222222222222222222222222);
                            Gs0LuPN wZgCypW4222222222222222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO2222222222222222222222, pCMOplmOO3222222222222222222222, rminpd3222222222222222222222, cHcog, null, QVd7WzeM6222222222222222222222, null, VqSO4Lt322222222222222222222, VqSO4Lt2222222222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM722222222222222222222222, QVd7WzeM9222222222222222222222222, JDp16222222222222222222222222, Nz1TwXGk222222222222222222222222, nxY6Wnl222222222222222222222222, LjzdkTaiR222222222222222222222222, UhKhm3qDn(wZgCypW4222222222222222222222222), QVd7WzeM822222222222222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        str16 = str24;
                        str17 = str30;
                        f2 = UI_f7;
                        cHcog = bR5hKZl9;
                        String pCMOplmOO22222222222222222222222 = ul9uLJUM.pCMOplmOO("id");
                        String pCMOplmOO32222222222222222222222 = ul9uLJUM.pCMOplmOO("name");
                        if (!efpUr) {
                        }
                        rMiNPd rminpd32222222222222222222222 = rminpd;
                        boolean QVd7WzeM62222222222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                        long VqSO4Lt3222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                        long VqSO4Lt22222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                        if (!ul9uLJUM.ADIKda(str29)) {
                        }
                        if (!ul9uLJUM.ADIKda(str27)) {
                        }
                        if (!(cHcog instanceof uPkbNEF)) {
                        }
                        Ads_z = true;
                        boolean QVd7WzeM7222222222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                        boolean QVd7WzeM8222222222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                        if (ul9uLJUM.ADIKda(str26)) {
                        }
                        str18 = null;
                        boolean QVd7WzeM92222222222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                        List JDp162222222222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                        Gs0LuPN wZgCypW5222222222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                        ul9uLJUM.qLct9R1Ik("id");
                        ib3rYY Nz1TwXGk2222222222222222222222222 = Nz1TwXGk(wZgCypW5222222222222222222222222);
                        Gs0LuPN wZgCypW22222222222222222222222222 = ul9uLJUM.wZgCypW("rig");
                        ul9uLJUM.qLct9R1Ik("id");
                        eCD0vO1o nxY6Wnl2222222222222222222222222 = nxY6Wnl(wZgCypW22222222222222222222222222);
                        Gs0LuPN wZgCypW32222222222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                        ul9uLJUM.qLct9R1Ik("id");
                        FibivntCh LjzdkTaiR2222222222222222222222222 = LjzdkTaiR(wZgCypW32222222222222222222222222);
                        Gs0LuPN wZgCypW42222222222222222222222222 = ul9uLJUM.wZgCypW("warp");
                        ul9uLJUM.qLct9R1Ik("id");
                        arrayList4.add(new wrznDVW(pCMOplmOO22222222222222222222222, pCMOplmOO32222222222222222222222, rminpd32222222222222222222222, cHcog, null, QVd7WzeM62222222222222222222222, null, VqSO4Lt3222222222222222222222, VqSO4Lt22222222222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7222222222222222222222222, QVd7WzeM92222222222222222222222222, JDp162222222222222222222222222, Nz1TwXGk2222222222222222222222222, nxY6Wnl2222222222222222222222222, LjzdkTaiR2222222222222222222222222, UhKhm3qDn(wZgCypW42222222222222222222222222), QVd7WzeM8222222222222222222222222, str18, 80));
                        str22 = str29;
                        str20 = str26;
                        str23 = str17;
                        str21 = str27;
                        arrayList = arrayList4;
                        NypfFTf = f2;
                        it = it2;
                        str19 = str25;
                        gs0LuPN = gs0LuPN2;
                        l844Z = owctuf;
                        str24 = str16;
                        break;
                    case 1980544805:
                        if (pCMOplmOO.equals("CAMERA")) {
                            float ETXmI18 = (float) UgSSdblux.ETXmI("zoom", 1.0d);
                            String rj2oTU = UgSSdblux.rj2oTU("footage", "");
                            if (rj2oTU.length() == 0) {
                                rj2oTU = null;
                            }
                            cHcog = new Qcmk62(ETXmI18, EffectDef_gFtJR2g0.lfEweIeJ(UgSSdblux.wZgCypW("dof")), rj2oTU);
                            str16 = str24;
                            str17 = str30;
                            f2 = UI_f7;
                            String pCMOplmOO222222222222222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO322222222222222222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd322222222222222222222222 = rminpd;
                            boolean QVd7WzeM622222222222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt32222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt222222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM72222222222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM82222222222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM922222222222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp1622222222222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW52222222222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk22222222222222222222222222 = Nz1TwXGk(wZgCypW52222222222222222222222222);
                            Gs0LuPN wZgCypW222222222222222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl22222222222222222222222222 = nxY6Wnl(wZgCypW222222222222222222222222222);
                            Gs0LuPN wZgCypW322222222222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR22222222222222222222222222 = LjzdkTaiR(wZgCypW322222222222222222222222222);
                            Gs0LuPN wZgCypW422222222222222222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO222222222222222222222222, pCMOplmOO322222222222222222222222, rminpd322222222222222222222222, cHcog, null, QVd7WzeM622222222222222222222222, null, VqSO4Lt32222222222222222222222, VqSO4Lt222222222222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM72222222222222222222222222, QVd7WzeM922222222222222222222222222, JDp1622222222222222222222222222, Nz1TwXGk22222222222222222222222222, nxY6Wnl22222222222222222222222222, LjzdkTaiR22222222222222222222222222, UhKhm3qDn(wZgCypW422222222222222222222222222), QVd7WzeM82222222222222222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        } else {
                            str16 = str24;
                            str17 = str30;
                            f2 = UI_f7;
                            cHcog = bR5hKZl9;
                            String pCMOplmOO2222222222222222222222222 = ul9uLJUM.pCMOplmOO("id");
                            String pCMOplmOO3222222222222222222222222 = ul9uLJUM.pCMOplmOO("name");
                            if (!efpUr) {
                            }
                            rMiNPd rminpd3222222222222222222222222 = rminpd;
                            boolean QVd7WzeM6222222222222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                            long VqSO4Lt322222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                            long VqSO4Lt2222222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                            if (!ul9uLJUM.ADIKda(str29)) {
                            }
                            if (!ul9uLJUM.ADIKda(str27)) {
                            }
                            if (!(cHcog instanceof uPkbNEF)) {
                            }
                            Ads_z = true;
                            boolean QVd7WzeM722222222222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                            boolean QVd7WzeM822222222222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                            if (ul9uLJUM.ADIKda(str26)) {
                            }
                            str18 = null;
                            boolean QVd7WzeM9222222222222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                            List JDp16222222222222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                            Gs0LuPN wZgCypW522222222222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                            ul9uLJUM.qLct9R1Ik("id");
                            ib3rYY Nz1TwXGk222222222222222222222222222 = Nz1TwXGk(wZgCypW522222222222222222222222222);
                            Gs0LuPN wZgCypW2222222222222222222222222222 = ul9uLJUM.wZgCypW("rig");
                            ul9uLJUM.qLct9R1Ik("id");
                            eCD0vO1o nxY6Wnl222222222222222222222222222 = nxY6Wnl(wZgCypW2222222222222222222222222222);
                            Gs0LuPN wZgCypW3222222222222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                            ul9uLJUM.qLct9R1Ik("id");
                            FibivntCh LjzdkTaiR222222222222222222222222222 = LjzdkTaiR(wZgCypW3222222222222222222222222222);
                            Gs0LuPN wZgCypW4222222222222222222222222222 = ul9uLJUM.wZgCypW("warp");
                            ul9uLJUM.qLct9R1Ik("id");
                            arrayList4.add(new wrznDVW(pCMOplmOO2222222222222222222222222, pCMOplmOO3222222222222222222222222, rminpd3222222222222222222222222, cHcog, null, QVd7WzeM6222222222222222222222222, null, VqSO4Lt322222222222222222222222, VqSO4Lt2222222222222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM722222222222222222222222222, QVd7WzeM9222222222222222222222222222, JDp16222222222222222222222222222, Nz1TwXGk222222222222222222222222222, nxY6Wnl222222222222222222222222222, LjzdkTaiR222222222222222222222222222, UhKhm3qDn(wZgCypW4222222222222222222222222222), QVd7WzeM822222222222222222222222222, str18, 80));
                            str22 = str29;
                            str20 = str26;
                            str23 = str17;
                            str21 = str27;
                            arrayList = arrayList4;
                            NypfFTf = f2;
                            it = it2;
                            str19 = str25;
                            gs0LuPN = gs0LuPN2;
                            l844Z = owctuf;
                            str24 = str16;
                        }
                        break;
                    default:
                        str16 = str24;
                        str17 = str30;
                        f2 = UI_f7;
                        cHcog = bR5hKZl9;
                        String pCMOplmOO22222222222222222222222222 = ul9uLJUM.pCMOplmOO("id");
                        String pCMOplmOO32222222222222222222222222 = ul9uLJUM.pCMOplmOO("name");
                        if (!efpUr) {
                        }
                        rMiNPd rminpd32222222222222222222222222 = rminpd;
                        boolean QVd7WzeM62222222222222222222222222 = ul9uLJUM.QVd7WzeM("isLocked", false);
                        long VqSO4Lt3222222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "inPointMs");
                        long VqSO4Lt22222222222222222222222222 = ul9uLJUM.VqSO4Lt(0L, "outPointMs");
                        if (!ul9uLJUM.ADIKda(str29)) {
                        }
                        if (!ul9uLJUM.ADIKda(str27)) {
                        }
                        if (!(cHcog instanceof uPkbNEF)) {
                        }
                        Ads_z = true;
                        boolean QVd7WzeM7222222222222222222222222222 = ul9uLJUM.QVd7WzeM("positionSeparated", false);
                        boolean QVd7WzeM8222222222222222222222222222 = ul9uLJUM.QVd7WzeM("clipToBelow", false);
                        if (ul9uLJUM.ADIKda(str26)) {
                        }
                        str18 = null;
                        boolean QVd7WzeM92222222222222222222222222222 = ul9uLJUM.QVd7WzeM("rotationSeparated", false);
                        List JDp162222222222222222222222222222 = JDp16(ul9uLJUM.LyrUgTu("masks"));
                        Gs0LuPN wZgCypW5222222222222222222222222222 = ul9uLJUM.wZgCypW("puppet");
                        ul9uLJUM.qLct9R1Ik("id");
                        ib3rYY Nz1TwXGk2222222222222222222222222222 = Nz1TwXGk(wZgCypW5222222222222222222222222222);
                        Gs0LuPN wZgCypW22222222222222222222222222222 = ul9uLJUM.wZgCypW("rig");
                        ul9uLJUM.qLct9R1Ik("id");
                        eCD0vO1o nxY6Wnl2222222222222222222222222222 = nxY6Wnl(wZgCypW22222222222222222222222222222);
                        Gs0LuPN wZgCypW32222222222222222222222222222 = ul9uLJUM.wZgCypW("keyforms");
                        ul9uLJUM.qLct9R1Ik("id");
                        FibivntCh LjzdkTaiR2222222222222222222222222222 = LjzdkTaiR(wZgCypW32222222222222222222222222222);
                        Gs0LuPN wZgCypW42222222222222222222222222222 = ul9uLJUM.wZgCypW("warp");
                        ul9uLJUM.qLct9R1Ik("id");
                        arrayList4.add(new wrznDVW(pCMOplmOO22222222222222222222222222, pCMOplmOO32222222222222222222222222, rminpd32222222222222222222222222, cHcog, null, QVd7WzeM62222222222222222222222222, null, VqSO4Lt3222222222222222222222222, VqSO4Lt22222222222222222222222222, pCMOplmOO4, pCMOplmOO5, Ads_z, QVd7WzeM7222222222222222222222222222, QVd7WzeM92222222222222222222222222222, JDp162222222222222222222222222222, Nz1TwXGk2222222222222222222222222222, nxY6Wnl2222222222222222222222222222, LjzdkTaiR2222222222222222222222222222, UhKhm3qDn(wZgCypW42222222222222222222222222222), QVd7WzeM8222222222222222222222222222, str18, 80));
                        str22 = str29;
                        str20 = str26;
                        str23 = str17;
                        str21 = str27;
                        arrayList = arrayList4;
                        NypfFTf = f2;
                        it = it2;
                        str19 = str25;
                        gs0LuPN = gs0LuPN2;
                        l844Z = owctuf;
                        str24 = str16;
                        break;
                }
            } else {
                Object obj4 = "TEXT";
                owCtUf owctuf2 = l844Z;
                String str37 = "inPointMs";
                String str38 = "cameraPassThrough";
                String str39 = "collapse";
                String str40 = "anchorX";
                Object obj5 = "GROUP";
                Gs0LuPN wZgCypW10 = gs0LuPN2.wZgCypW("kfStrength");
                if (wZgCypW10 != null) {
                    map = rGxYDgGQl(wZgCypW10);
                    str2 = "name";
                    str3 = "anchorY";
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    str2 = "name";
                    int UgSSdblux2 = owctuf2.UgSSdblux();
                    str3 = "anchorY";
                    int i3 = 0;
                    while (i3 < UgSSdblux2) {
                        int i4 = UgSSdblux2;
                        owCtUf owctuf3 = owctuf2;
                        Gs0LuPN ul9uLJUM3 = owctuf3.ul9uLJUM(i3);
                        int i5 = i3;
                        Gs0LuPN UgSSdblux3 = ul9uLJUM3.UgSSdblux(str31);
                        String str41 = str40;
                        if (EffectDef_kpF3wsvz.efpUr(UgSSdblux3.qLct9R1Ik(str32), obj4)) {
                            String pCMOplmOO11 = ul9uLJUM3.pCMOplmOO(str33);
                            obj2 = obj4;
                            str6 = str39;
                            long VqSO4Lt12 = ul9uLJUM3.VqSO4Lt(0L, str37);
                            owCtUf LyrUgTu3 = UgSSdblux3.LyrUgTu("textAnimators");
                            if (LyrUgTu3 == null) {
                                obj = obj5;
                                str4 = str28;
                                str5 = str31;
                            } else {
                                ArrayList arrayList5 = new ArrayList();
                                int UgSSdblux4 = LyrUgTu3.UgSSdblux();
                                str7 = str37;
                                int i6 = 0;
                                while (i6 < UgSSdblux4) {
                                    owCtUf owctuf4 = LyrUgTu3;
                                    owCtUf LyrUgTu4 = LyrUgTu3.ul9uLJUM(i6).LyrUgTu("strengthKeyframes");
                                    if (LyrUgTu4 == null) {
                                        i = UgSSdblux4;
                                        i2 = i6;
                                    } else {
                                        i = UgSSdblux4;
                                        int UgSSdblux5 = LyrUgTu4.UgSSdblux();
                                        i2 = i6;
                                        int i7 = 0;
                                        while (i7 < UgSSdblux5) {
                                            int Ads_i8 = UgSSdblux5;
                                            Gs0LuPN ul9uLJUM4 = LyrUgTu4.ul9uLJUM(i7);
                                            String rj2oTU2 = ul9uLJUM4.rj2oTU(str33, EffectDef_yk.UhKhm3qDn());
                                            String str42 = str38;
                                            int UI_i9 = i7;
                                            long VqSO4Lt13 = ul9uLJUM4.VqSO4Lt(0L, "timeMs") + VqSO4Lt12;
                                            Object obj6 = obj5;
                                            float ETXmI19 = (float) ul9uLJUM4.ETXmI(ES6Iterator.VALUE_PROPERTY, 100.0d);
                                            try {
                                                QVd7WzeM = d24Zke.valueOf(ul9uLJUM4.rj2oTU(str28, "BEZIER"));
                                            } catch (Throwable th4) {
                                                QVd7WzeM = UI_s6jImW7A.QVd7WzeM(th4);
                                            }
                                            d24Zke d24zke = d24Zke.BEZIER;
                                            if (DataModel_YFwOZ.whjgU(QVd7WzeM)) {
                                                QVd7WzeM = d24zke;
                                            }
                                            arrayList5.add(new AXn6vn2N(rj2oTU2, VqSO4Lt13, ETXmI19, (d24Zke) QVd7WzeM, new eN7m3vlA((float) ul9uLJUM4.ETXmI("easeInTx", 0.6600000262260437d), (float) ul9uLJUM4.ETXmI("easeInTy", 1.0d)), new eN7m3vlA((float) ul9uLJUM4.ETXmI("easeOutTx", 0.33000001311302185d), (float) ul9uLJUM4.ETXmI("easeOutTy", 0.0d)), 0, null, null, null, null, 1984));
                                            i7 = UI_i9 + 1;
                                            obj5 = obj6;
                                            str32 = str32;
                                            UgSSdblux5 = Ads_i8;
                                            str38 = str42;
                                            str33 = str33;
                                            str28 = str28;
                                            str31 = str31;
                                        }
                                    }
                                    i6 = i2 + 1;
                                    obj5 = obj5;
                                    str32 = str32;
                                    LyrUgTu3 = owctuf4;
                                    UgSSdblux4 = i;
                                    str38 = str38;
                                    str33 = str33;
                                    str28 = str28;
                                    str31 = str31;
                                }
                                obj = obj5;
                                str4 = str28;
                                str5 = str31;
                                str9 = str38;
                                str10 = str32;
                                str8 = str33;
                                if (!arrayList5.isEmpty()) {
                                    linkedHashMap.put(pCMOplmOO11, arrayList5);
                                }
                                i3 = i5 + 1;
                                owctuf2 = owctuf3;
                                UgSSdblux2 = i4;
                                obj5 = obj;
                                str32 = str10;
                                str38 = str9;
                                str33 = str8;
                                obj4 = obj2;
                                str37 = str7;
                                str28 = str4;
                                str39 = str6;
                                str40 = str41;
                                str31 = str5;
                            }
                        } else {
                            obj = obj5;
                            str4 = str28;
                            str5 = str31;
                            obj2 = obj4;
                            str6 = str39;
                        }
                        str9 = str38;
                        str7 = str37;
                        str10 = str32;
                        str8 = str33;
                        i3 = i5 + 1;
                        owctuf2 = owctuf3;
                        UgSSdblux2 = i4;
                        obj5 = obj;
                        str32 = str10;
                        str38 = str9;
                        str33 = str8;
                        obj4 = obj2;
                        str37 = str7;
                        str28 = str4;
                        str39 = str6;
                        str40 = str41;
                        str31 = str5;
                    }
                    map = linkedHashMap;
                }
                Object obj7 = obj5;
                String str43 = str31;
                String str44 = str40;
                String str45 = str39;
                String str46 = str38;
                String str47 = str32;
                String str48 = str33;
                owCtUf owctuf5 = owctuf2;
                if (map.isEmpty()) {
                    arrayList2 = arrayList4;
                } else {
                    ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj8 = arrayList4.get(i10);
                        i10++;
                        wrznDVW wrzndvw2 = (wrznDVW) obj8;
                        List list2 = (List) map.get(wrzndvw2.HFMOOd6dn());
                        if (list2 != null) {
                            if (list2.isEmpty()) {
                                list2 = null;
                            }
                            if (list2 != null) {
                                BR5hKZl9 l844Z2 = wrzndvw2.l844Z();
                                yNf4kkN ynf4kkn = l844Z2 instanceof yNf4kkN ? (yNf4kkN) l844Z2 : null;
                                if (ynf4kkn != null && !ynf4kkn.LyrUgTu.isEmpty()) {
                                    List list3 = ynf4kkn.LyrUgTu;
                                    if (list3 == null || !list3.isEmpty()) {
                                        Iterator it5 = list3.iterator();
                                        while (it5.hasNext()) {
                                            if (!((Timeline_xsf5Ve8AE) it5.next()).ul9uLJUM().isEmpty()) {
                                                break;
                                            }
                                        }
                                    }
                                    List list4 = ynf4kkn.LyrUgTu;
                                    ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(list4, 10));
                                    int i11 = 0;
                                    for (Object obj9 : list4) {
                                        int i12 = i11 + 1;
                                        if (i11 < 0) {
                                            oq9Xze3p.Je7HgT();
                                            throw null;
                                        }
                                        Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj9;
                                        if (i11 == 0) {
                                            xsf5ve8ae = Timeline_xsf5Ve8AE.ezDzCv6(xsf5ve8ae, null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, BVWVeKmIb.pKfbhz1(list2, new H6eEapd(29)), null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -2049, 65535);
                                        }
                                        arrayList7.add(xsf5ve8ae);
                                        i11 = i12;
                                    }
                                    wrzndvw2 = wrznDVW.whjgU(wrzndvw2, null, null, null, yNf4kkN.f6rOkeW(ynf4kkn, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, arrayList7, null, null, null, null, null, null, null, 2088959), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
                                }
                            }
                        }
                        arrayList6.add(wrzndvw2);
                    }
                    arrayList2 = arrayList6;
                }
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                int UgSSdblux6 = owctuf5.UgSSdblux();
                int i13 = 0;
                while (i13 < UgSSdblux6) {
                    Gs0LuPN ul9uLJUM5 = owctuf5.ul9uLJUM(i13);
                    String str49 = str43;
                    Gs0LuPN wZgCypW11 = ul9uLJUM5.wZgCypW(str49);
                    if (wZgCypW11 == null) {
                        obj3 = obj7;
                        str12 = str47;
                    } else {
                        str12 = str47;
                        obj3 = obj7;
                        if (EffectDef_kpF3wsvz.efpUr(wZgCypW11.qLct9R1Ik(str12), obj3)) {
                            str13 = str45;
                            if (wZgCypW11.ADIKda(str13)) {
                                str14 = str46;
                                str15 = str48;
                            } else {
                                str14 = str46;
                                if (wZgCypW11.ADIKda(str14)) {
                                    str15 = str48;
                                    hashSet2.add(ul9uLJUM5.pCMOplmOO(str15));
                                } else {
                                    str15 = str48;
                                    hashSet.add(ul9uLJUM5.pCMOplmOO(str15));
                                }
                            }
                            i13++;
                            str43 = str49;
                            str48 = str15;
                            str47 = str12;
                            str45 = str13;
                            obj7 = obj3;
                            str46 = str14;
                        }
                    }
                    str14 = str46;
                    str15 = str48;
                    str13 = str45;
                    i13++;
                    str43 = str49;
                    str48 = str15;
                    str47 = str12;
                    str45 = str13;
                    obj7 = obj3;
                    str46 = str14;
                }
                if (hashSet.isEmpty() && hashSet2.isEmpty()) {
                    arrayList3 = arrayList2;
                } else {
                    arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                    int size2 = arrayList2.size();
                    int i14 = 0;
                    while (i14 < size2) {
                        Object obj10 = arrayList2.get(i14);
                        i14++;
                        wrznDVW wrzndvw3 = (wrznDVW) obj10;
                        BR5hKZl9 l844Z3 = wrzndvw3.l844Z();
                        WqvhZ9 wqvhZ93 = l844Z3 instanceof WqvhZ9 ? (WqvhZ9) l844Z3 : null;
                        if (wqvhZ93 != null) {
                            String HFMOOd6dn2 = wrzndvw3.HFMOOd6dn();
                            if (!hashSet2.contains(HFMOOd6dn2)) {
                                wrzndvw = wrzndvw3;
                                WqvhZ9 wqvhZ94 = wqvhZ93;
                                if (hashSet.contains(HFMOOd6dn2)) {
                                    ArrayList arrayList8 = new ArrayList();
                                    int size3 = arrayList2.size();
                                    int i15 = 0;
                                    while (i15 < size3) {
                                        Object obj11 = arrayList2.get(i15);
                                        i15++;
                                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj11).UgSSdblux(), wrzndvw.HFMOOd6dn())) {
                                            arrayList8.add(obj11);
                                        }
                                    }
                                    if (!wrzndvw.ETXmI && pE6DD.LyrUgTu(arrayList2, arrayList8, u3kuG.ADIKda)) {
                                        wrzndvw3 = wrznDVW.whjgU(wrzndvw, null, null, null, WqvhZ9.f6rOkeW(wqvhZ94, null, null, null, true, null, 23), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
                                    }
                                }
                                wrzndvw3 = wrzndvw;
                            } else if (wrzndvw3.ETXmI && wqvhZ93.ul9uLJUM) {
                                wrzndvw3 = wrznDVW.whjgU(wrzndvw3, null, null, null, WqvhZ9.f6rOkeW(wqvhZ93, null, null, null, false, null, 23), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
                            } else {
                                wrzndvw = wrzndvw3;
                                wrzndvw3 = wrzndvw;
                            }
                        }
                        arrayList3.add(wrzndvw3);
                    }
                }
                if (!gs0LuPN2.ADIKda("groupSpanGates")) {
                    arrayList3 = ABtCvv(arrayList3);
                }
                ArrayList arrayList9 = arrayList3;
                Map rj2oTU3 = rj2oTU(gs0LuPN2.wZgCypW("transformX"));
                Map rj2oTU4 = rj2oTU(gs0LuPN2.wZgCypW("transformY"));
                Map rj2oTU5 = rj2oTU(gs0LuPN2.wZgCypW("scale"));
                Map rj2oTU6 = rj2oTU(gs0LuPN2.wZgCypW("transformZ"));
                Map rj2oTU7 = rj2oTU(gs0LuPN2.wZgCypW("rotateX"));
                Map rj2oTU8 = rj2oTU(gs0LuPN2.wZgCypW("rotateY"));
                Map rj2oTU9 = rj2oTU(gs0LuPN2.wZgCypW("scaleY"));
                Map rj2oTU10 = rj2oTU(gs0LuPN2.wZgCypW("rotate"));
                Map qLct9R1Ik3 = qLct9R1Ik(gs0LuPN2.wZgCypW(str44));
                Map qLct9R1Ik4 = qLct9R1Ik(gs0LuPN2.wZgCypW(str3));
                Map qLct9R1Ik5 = qLct9R1Ik(gs0LuPN2.wZgCypW(str25));
                Map wZgCypW12 = wZgCypW(gs0LuPN2.wZgCypW("visibility"));
                Map O6GpiiET = O6GpiiET(gs0LuPN2.wZgCypW("blendMode"));
                Map qLct9R1Ik6 = qLct9R1Ik(gs0LuPN2.wZgCypW("blendOpacity"));
                Map qLct9R1Ik7 = qLct9R1Ik(gs0LuPN2.wZgCypW("blendStrength"));
                Map O6GpiiET2 = O6GpiiET(gs0LuPN2.wZgCypW("maskMode"));
                Map wZgCypW13 = wZgCypW(gs0LuPN2.wZgCypW("motionBlur"));
                float ETXmI20 = (float) gs0LuPN2.ETXmI("shutterAngle", 180.0d);
                long VqSO4Lt14 = gs0LuPN2.VqSO4Lt(4279900701L, "backgroundColor");
                owCtUf LyrUgTu5 = gs0LuPN2.LyrUgTu("markers");
                if (LyrUgTu5 != null) {
                    yLL1s rinpGNjq64 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu5.UgSSdblux());
                    ArrayList arrayList10 = new ArrayList();
                    Iterator it6 = rinpGNjq64.iterator();
                    while (((vga4y9f) it6).hasNext()) {
                        Object HFMOOd6dn3 = LyrUgTu5.HFMOOd6dn(((vga4y9f) it6).nextInt());
                        if (HFMOOd6dn3 instanceof Gs0LuPN) {
                            str11 = str2;
                            xg1ggp = new xG1gGP(((Gs0LuPN) HFMOOd6dn3).K9OlLG(), ((Gs0LuPN) HFMOOd6dn3).qLct9R1Ik(str11));
                        } else {
                            str11 = str2;
                            xg1ggp = HFMOOd6dn3 instanceof Number ? new xG1gGP(((Number) HFMOOd6dn3).longValue()) : null;
                        }
                        if (xg1ggp != null) {
                            arrayList10.add(xg1ggp);
                        }
                        str2 = str11;
                    }
                    list = BVWVeKmIb.pKfbhz1(arrayList10, new sYPHYbc(0));
                }
                List list5 = list;
                Map qLct9R1Ik8 = qLct9R1Ik(gs0LuPN2.wZgCypW("volume"));
                Gs0LuPN wZgCypW14 = gs0LuPN2.wZgCypW("guides");
                boolean QVd7WzeM13 = gs0LuPN2.QVd7WzeM("gridVisible", true);
                int Nz1TwXGk3 = EffectDef_p54LN8d.Nz1TwXGk(wZgCypW14 != null ? wZgCypW14.yzolvGg(8, "divisions") : 8, 2, 24);
                boolean QVd7WzeM14 = wZgCypW14 != null ? wZgCypW14.QVd7WzeM("thirds", false) : false;
                long VqSO4Lt15 = ((wZgCypW14 != null ? wZgCypW14.VqSO4Lt(4294967295L, "gridColor") : 4294967295L) & 16777215) | 4278190080L;
                float ETXmI21 = (float) (wZgCypW14 != null ? wZgCypW14.ETXmI("gridWidth", 0.0d) : 0.0d);
                NCJVZmqK nCJVZmqK = new NCJVZmqK(QVd7WzeM13, Nz1TwXGk3, VqSO4Lt15, Math.abs(ETXmI21) <= Float.MAX_VALUE ? EffectDef_p54LN8d.j8bBm6Bc(ETXmI21, TimelineKeyframeEngine.ezDzCv6, 4.0f) : 0.0f, QVd7WzeM14, wZgCypW14 != null ? wZgCypW14.QVd7WzeM("safe", false) : false, EffectDef_p54LN8d.j8bBm6Bc((float) (wZgCypW14 != null ? wZgCypW14.ETXmI(str25, 0.5d) : 0.5d), 0.1f, 1.0f), wZgCypW14 != null ? wZgCypW14.QVd7WzeM("motionPath", true) : true);
                String rj2oTU11 = gs0LuPN2.rj2oTU("previewQuality", QUxeB8i.FULL.ezDzCv6());
                CG2OL92Z7 cg2ol92z73 = new CG2OL92Z7();
                Iterator it7 = hdYbi.wG8XtF.iterator();
                while (true) {
                    BKDHLJ bkdhlj = (BKDHLJ) it7;
                    if (!bkdhlj.hasNext()) {
                        Gs0LuPN wZgCypW15 = gs0LuPN2.wZgCypW("kfChannels");
                        if (wZgCypW15 != null) {
                            Iterator AAWjF6fH4 = wZgCypW15.AAWjF6fH();
                            while (AAWjF6fH4.hasNext()) {
                                String str50 = (String) AAWjF6fH4.next();
                                cg2ol92z73.put(str50, rGxYDgGQl(wZgCypW15.wZgCypW(str50)));
                            }
                        }
                        HFMOOd6dn(cg2ol92z73, arrayList2);
                        Timeline_CIEeezFy VIhQS3 = VIhQS3(new Timeline_CIEeezFy(arrayList9, rj2oTU3, rj2oTU4, rj2oTU5, rj2oTU6, rj2oTU7, rj2oTU8, rj2oTU9, rj2oTU10, qLct9R1Ik3, qLct9R1Ik4, qLct9R1Ik5, wZgCypW12, O6GpiiET, qLct9R1Ik6, qLct9R1Ik7, O6GpiiET2, wZgCypW13, ETXmI20, VqSO4Lt14, list5, qLct9R1Ik8, nCJVZmqK, rj2oTU11, cg2ol92z73.whjgU(), VqSO4Lt(gs0LuPN2.wZgCypW("expressions")), K9OlLG(gs0LuPN2.wZgCypW("fx")), EffectDef_uz.qLct9R1Ik(gs0LuPN2.wZgCypW("cameraTracks"))));
                        MotionBlurLayerManager.loadLayerShuttersFromProjectJson(gs0LuPN2);
                        LayerStyleManager.loadLayerStylesFromProjectJson(gs0LuPN2);
                        return ProjectCompatMigrator.migrateLoadedProject(VIhQS3);
                    }
                    hdYbi hdybi = (hdYbi) bkdhlj.next();
                    String str51 = hdybi.ADIKda;
                    cg2ol92z73.put(str51, hdybi == hdYbi.nccOKIk2y ? map2 : rGxYDgGQl(gs0LuPN2.wZgCypW(str51)));
                }
            }
            throw new IllegalStateException("Failed to decode project JSON", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sV0X9q UhKhm3qDn(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        int yzolvGg;
        int yzolvGg2;
        int Nz1TwXGk;
        int Nz1TwXGk2;
        float ETXmI;
        float ETXmI2;
        float ETXmI3;
        float ETXmI4;
        List list;
        if (gs0LuPN == null) {
            return null;
        }
        try {
            yzolvGg = gs0LuPN.yzolvGg(4, "cols");
            yzolvGg2 = gs0LuPN.yzolvGg(4, "rows");
            Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(yzolvGg, 1, 8);
            Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(yzolvGg2, 1, 8);
            ETXmI = (float) gs0LuPN.ETXmI("l", Double.NaN);
            ETXmI2 = (float) gs0LuPN.ETXmI("t", Double.NaN);
            ETXmI3 = (float) gs0LuPN.ETXmI("r", Double.NaN);
            ETXmI4 = (float) gs0LuPN.ETXmI("Ads_b", Double.NaN);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (Math.abs(ETXmI) <= Float.MAX_VALUE && Math.abs(ETXmI2) <= Float.MAX_VALUE && Math.abs(ETXmI3) <= Float.MAX_VALUE && Math.abs(ETXmI4) <= Float.MAX_VALUE && ETXmI3 > ETXmI && ETXmI4 > ETXmI2) {
            List QVd7WzeM = QVd7WzeM(gs0LuPN.LyrUgTu("points"));
            iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
            if (QVd7WzeM == null) {
                QVd7WzeM = isrlw8zyg;
            }
            if (Nz1TwXGk == yzolvGg && Nz1TwXGk2 == yzolvGg2) {
                if (QVd7WzeM.size() == (Nz1TwXGk2 + 1) * (Nz1TwXGk + 1) * 2) {
                    list = QVd7WzeM;
                    qTFpCLH = new sV0X9q(gs0LuPN.QVd7WzeM("enabled", true), Nz1TwXGk, Nz1TwXGk2, gs0LuPN.QVd7WzeM("smooth", true), ETXmI, ETXmI2, ETXmI3, ETXmI4, list);
                    return (sV0X9q) (DataModel_YFwOZ.f6rOkeW(qTFpCLH) == null ? qTFpCLH : null);
                }
            }
            list = isrlw8zyg;
            qTFpCLH = new sV0X9q(gs0LuPN.QVd7WzeM("enabled", true), Nz1TwXGk, Nz1TwXGk2, gs0LuPN.QVd7WzeM("smooth", true), ETXmI, ETXmI2, ETXmI3, ETXmI4, list);
            return (sV0X9q) (DataModel_YFwOZ.f6rOkeW(qTFpCLH) == null ? qTFpCLH : null);
        }
        qTFpCLH = null;
        return (sV0X9q) (DataModel_YFwOZ.f6rOkeW(qTFpCLH) == null ? qTFpCLH : null);
    }

    public static Timeline_CIEeezFy VIhQS3(Timeline_CIEeezFy cIEeezFy) {
        HashMap hashMap = new HashMap();
        for (U1246QOy6 u1246QOy6 : cIEeezFy.wG8XtF.values()) {
            String str = u1246QOy6.whjgU;
            if (str != null) {
                hashMap.put(str, u1246QOy6.f6rOkeW);
            }
        }
        if (!hashMap.isEmpty()) {
            List<wrznDVW> list = cIEeezFy.f6rOkeW;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            boolean Ads_z = false;
            for (wrznDVW wrzndvw : list) {
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                Qcmk62 qcmk62 = bR5hKZl9 instanceof Qcmk62 ? (Qcmk62) bR5hKZl9 : null;
                String str2 = (String) hashMap.get(wrzndvw.f6rOkeW);
                if (qcmk62 != null && qcmk62.whjgU == null && str2 != null) {
                    wrzndvw = wrznDVW.whjgU(wrzndvw, null, null, null, Qcmk62.f6rOkeW(qcmk62, TimelineKeyframeEngine.ezDzCv6, str2, null, 5), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
                    Ads_z = true;
                }
                arrayList.add(wrzndvw);
            }
            if (Ads_z) {
                return Timeline_CIEeezFy.f6rOkeW(cIEeezFy, arrayList, null, null, null, 268435454);
            }
        }
        return cIEeezFy;
    }

    public static Map VqSO4Lt(Gs0LuPN gs0LuPN) {
        Map linkedHashMap;
        Map map = LQieKsISC.ADIKda;
        if (gs0LuPN == null) {
            return map;
        }
        A62Q2y nxY6Wnl = PXGrCl.nxY6Wnl(gs0LuPN.AAWjF6fH());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj : nxY6Wnl) {
            Gs0LuPN wZgCypW = gs0LuPN.wZgCypW((String) obj);
            if (wZgCypW == null) {
                linkedHashMap = map;
            } else {
                A62Q2y nxY6Wnl2 = PXGrCl.nxY6Wnl(wZgCypW.AAWjF6fH());
                linkedHashMap = new LinkedHashMap();
                for (Object obj2 : nxY6Wnl2) {
                    Gs0LuPN UgSSdblux = wZgCypW.UgSSdblux((String) obj2);
                    linkedHashMap.put(obj2, new z55NQeg(UgSSdblux.rj2oTU("source", ""), UgSSdblux.QVd7WzeM("enabled", true)));
                }
            }
            linkedHashMap2.put(obj, linkedHashMap);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (!((Map) entry.getValue()).isEmpty()) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap3;
    }

    public static final void YjE2wtb2(CG2OL92Z7 cg2ol92z7, Gs0LuPN gs0LuPN, String str, ixQaRVkBD ixqarvkbd) {
        int yzolvGg = gs0LuPN.yzolvGg(0, str);
        if (yzolvGg != 0) {
            cg2ol92z7.put(ixqarvkbd, Float.valueOf(yzolvGg));
        }
    }

    public static Gs0LuPN efpUr(AXn6vn2N aXn6vn2N) {
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        long j = aXn6vn2N.AAWjF6fH;
        eN7m3vlA en7m3vla = aXn6vn2N.yzolvGg;
        eN7m3vlA en7m3vla2 = aXn6vn2N.LyrUgTu;
        LGma1wH lGma1wH = aXn6vn2N.K9OlLG;
        Long valueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        linkedHashMap.put("t", valueOf);
        gs0LuPN.LjzdkTaiR("v", aXn6vn2N.QVd7WzeM);
        List list = aXn6vn2N.VqSO4Lt;
        if (list != null) {
            gs0LuPN.v1apS(l844Z(list), "g");
        }
        gs0LuPN.v1apS(aXn6vn2N.ETXmI.name(), "i");
        if (!EffectDef_kpF3wsvz.efpUr(en7m3vla2, eN7m3vlA.ezDzCv6)) {
            gs0LuPN.LjzdkTaiR("eox", en7m3vla2.f6rOkeW);
            gs0LuPN.LjzdkTaiR("eoy", en7m3vla2.whjgU);
        }
        if (!EffectDef_kpF3wsvz.efpUr(en7m3vla, eN7m3vlA.ul9uLJUM)) {
            gs0LuPN.LjzdkTaiR("eix", en7m3vla.f6rOkeW);
            gs0LuPN.LjzdkTaiR("eiy", en7m3vla.whjgU);
        }
        int i = aXn6vn2N.wZgCypW;
        if (i != 1) {
            linkedHashMap.put("ep", Integer.valueOf(i));
        }
        if (!EffectDef_kpF3wsvz.efpUr(lGma1wH, LGma1wH.l844Z)) {
            gs0LuPN.LjzdkTaiR("pa", lGma1wH.f6rOkeW);
            gs0LuPN.LjzdkTaiR("pb", lGma1wH.whjgU);
            gs0LuPN.LjzdkTaiR("pc", lGma1wH.ezDzCv6);
            jveii3 jveii3Var = lGma1wH.ul9uLJUM;
            if (jveii3Var != jveii3.OUT) {
                gs0LuPN.v1apS(jveii3Var.name(), "pm");
            }
        }
        Float f = aXn6vn2N.qLct9R1Ik;
        if (f != null) {
            if (Math.abs(f.floatValue()) > Float.MAX_VALUE) {
                f = null;
            }
            if (f != null) {
                gs0LuPN.LjzdkTaiR("si", f.floatValue());
            }
        }
        Float f2 = aXn6vn2N.rj2oTU;
        if (f2 != null) {
            if ((Math.abs(f2.floatValue()) <= Float.MAX_VALUE ? f2 : null) != null) {
                gs0LuPN.LjzdkTaiR("so", r2.floatValue());
            }
        }
        return gs0LuPN;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0097 A[Catch: all -> 0x008f, TryCatch #0 {all -> 0x008f, blocks: (B:3:0x0007, B:5:0x0078, B:8:0x0091, B:10:0x0097, B:13:0x00ad), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bKEGyCLGE ezDzCv6(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        LinkedHashMap linkedHashMap;
        long BeCsUfuE;
        float j8bBm6Bc;
        long BeCsUfuE2;
        long BeCsUfuE3;
        long BeCsUfuE4;
        float j8bBm6Bc2;
        int yzolvGg;
        Float f;
        Float f2;
        try {
            long VqSO4Lt = gs0LuPN.VqSO4Lt(3500L, "interval");
            linkedHashMap = gs0LuPN.f6rOkeW;
            BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(VqSO4Lt, 100L, 600000L);
            j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(0.5f, gs0LuPN, "random"), TimelineKeyframeEngine.ezDzCv6, 1.0f);
            BeCsUfuE2 = EffectDef_p54LN8d.BeCsUfuE(gs0LuPN.VqSO4Lt(70L, "close"), 0L, 10000L);
            BeCsUfuE3 = EffectDef_p54LN8d.BeCsUfuE(gs0LuPN.VqSO4Lt(50L, "hold"), 0L, 10000L);
            BeCsUfuE4 = EffectDef_p54LN8d.BeCsUfuE(gs0LuPN.VqSO4Lt(130L, "open"), 0L, 10000L);
            j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(0.15f, gs0LuPN, "double"), TimelineKeyframeEngine.ezDzCv6, 1.0f);
            yzolvGg = gs0LuPN.yzolvGg(1, "seed");
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (linkedHashMap.containsKey("closed")) {
            float ETXmI = (float) gs0LuPN.ETXmI("closed", Double.NaN);
            Float valueOf = Float.valueOf(ETXmI);
            if (Math.abs(ETXmI) <= Float.MAX_VALUE) {
                f = valueOf;
                if (linkedHashMap.containsKey("opened")) {
                    float ETXmI2 = (float) gs0LuPN.ETXmI("opened", Double.NaN);
                    Float valueOf2 = Float.valueOf(ETXmI2);
                    if (Math.abs(ETXmI2) <= Float.MAX_VALUE) {
                        f2 = valueOf2;
                        qTFpCLH = new bKEGyCLGE(BeCsUfuE, j8bBm6Bc, BeCsUfuE2, BeCsUfuE3, BeCsUfuE4, j8bBm6Bc2, yzolvGg, f, f2);
                        return (bKEGyCLGE) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
                    }
                }
                f2 = null;
                qTFpCLH = new bKEGyCLGE(BeCsUfuE, j8bBm6Bc, BeCsUfuE2, BeCsUfuE3, BeCsUfuE4, j8bBm6Bc2, yzolvGg, f, f2);
                return (bKEGyCLGE) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
            }
        }
        f = null;
        if (linkedHashMap.containsKey("opened")) {
        }
        f2 = null;
        qTFpCLH = new bKEGyCLGE(BeCsUfuE, j8bBm6Bc, BeCsUfuE2, BeCsUfuE3, BeCsUfuE4, j8bBm6Bc2, yzolvGg, f, f2);
        return (bKEGyCLGE) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }

    public static QardIN f6rOkeW(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        Object qTFpCLH2;
        Object qTFpCLH3;
        Object qTFpCLH4;
        Object qTFpCLH5;
        try {
            qTFpCLH = w2wd8d.valueOf(gs0LuPN.rj2oTU("type", ""));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        w2wd8d w2wd8dVar = (w2wd8d) qTFpCLH;
        if (w2wd8dVar != null) {
            int yzolvGg = gs0LuPN.yzolvGg(0, "slot");
            LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
            int i = 2;
            if ((w2wd8dVar == w2wd8d.EXPRESSION ? 1 : 2) <= yzolvGg) {
                int i2 = CN6KhK5.f6rOkeW[w2wd8dVar.ordinal()];
                if (i2 == 1) {
                    i = 3;
                } else if (i2 != 2 && i2 != 3) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                if (yzolvGg <= i) {
                    Object obj = w2wd8dVar == w2wd8d.RANGE ? uWIsa4O.ADD : uWIsa4O.INTERSECT;
                    Object obj2 = YUcJTl.CHARACTERS;
                    Object obj3 = shc8cS.PERCENTAGE;
                    Object obj4 = QnTFb4O.SQUARE;
                    obj.getClass();
                    obj2.getClass();
                    obj3.getClass();
                    obj4.getClass();
                    if (linkedHashMap.containsKey("mode")) {
                        try {
                            qTFpCLH2 = uWIsa4O.valueOf(gs0LuPN.rj2oTU("mode", ""));
                        } catch (Throwable th2) {
                            qTFpCLH2 = new DataModel_QTFpCLH(th2);
                        }
                        if (!(qTFpCLH2 instanceof DataModel_QTFpCLH)) {
                            obj = qTFpCLH2;
                        }
                        obj = (Enum) obj;
                    }
                    uWIsa4O uwisa4o = (uWIsa4O) obj;
                    if (linkedHashMap.containsKey("basedOn")) {
                        try {
                            qTFpCLH3 = YUcJTl.valueOf(gs0LuPN.rj2oTU("basedOn", ""));
                        } catch (Throwable th3) {
                            qTFpCLH3 = new DataModel_QTFpCLH(th3);
                        }
                        if (!(qTFpCLH3 instanceof DataModel_QTFpCLH)) {
                            obj2 = qTFpCLH3;
                        }
                        obj2 = (Enum) obj2;
                    }
                    YUcJTl yUcJTl = (YUcJTl) obj2;
                    if (linkedHashMap.containsKey("units")) {
                        try {
                            qTFpCLH4 = shc8cS.valueOf(gs0LuPN.rj2oTU("units", ""));
                        } catch (Throwable th4) {
                            qTFpCLH4 = new DataModel_QTFpCLH(th4);
                        }
                        if (!(qTFpCLH4 instanceof DataModel_QTFpCLH)) {
                            obj3 = qTFpCLH4;
                        }
                        obj3 = (Enum) obj3;
                    }
                    shc8cS shc8cs = (shc8cS) obj3;
                    if (linkedHashMap.containsKey("shape")) {
                        try {
                            qTFpCLH5 = QnTFb4O.valueOf(gs0LuPN.rj2oTU("shape", ""));
                        } catch (Throwable th5) {
                            qTFpCLH5 = new DataModel_QTFpCLH(th5);
                        }
                        if (!(qTFpCLH5 instanceof DataModel_QTFpCLH)) {
                            obj4 = qTFpCLH5;
                        }
                        obj4 = (Enum) obj4;
                    }
                    return new QardIN(w2wd8dVar, yzolvGg, uwisa4o, yUcJTl, shc8cs, (QnTFb4O) obj4, gs0LuPN.QVd7WzeM("randomize", false), linkedHashMap.containsKey("amountExpr") ? gs0LuPN.rj2oTU("amountExpr", "") : "", gs0LuPN.QVd7WzeM("lockDims", false), linkedHashMap.containsKey("expression") ? gs0LuPN.rj2oTU("expression", "") : "selectorValue * textIndex / textTotal");
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8 A[Catch: all -> 0x009a, TryCatch #1 {all -> 0x009a, blocks: (B:3:0x0006, B:8:0x00c6, B:17:0x001a, B:18:0x002e, B:20:0x0035, B:24:0x00b8, B:30:0x0057, B:33:0x005d, B:36:0x0062, B:38:0x006a, B:43:0x0079, B:45:0x007f, B:51:0x0094, B:60:0x009c, B:64:0x00a3, B:67:0x00a9, B:72:0x0051, B:74:0x00be, B:29:0x0045), top: B:2:0x0006, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static eLs9D j8bBm6Bc(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        List tDwmhV29;
        Object qTFpCLH2;
        String str;
        a5hMyo a5hmyo;
        eNP8ABdjK enp8abdjk;
        int length;
        try {
            owCtUf LyrUgTu = gs0LuPN.LyrUgTu("inputs");
            if (LyrUgTu == null) {
                tDwmhV29 = iSrlW8ZYG.ADIKda;
            } else {
                int i = 0;
                yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
                ArrayList arrayList = new ArrayList();
                Iterator it = rinpGNjq6.iterator();
                while (((vga4y9f) it).QVd7WzeM) {
                    Gs0LuPN AAWjF6fH = LyrUgTu.AAWjF6fH(((vga4y9f) it).nextInt());
                    if (AAWjF6fH != null) {
                        try {
                            qTFpCLH2 = a5hMyo.valueOf(AAWjF6fH.rj2oTU("k", ""));
                        } catch (Throwable th) {
                            qTFpCLH2 = new DataModel_QTFpCLH(th);
                        }
                        if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                            qTFpCLH2 = null;
                        }
                        a5hMyo a5hmyo2 = (a5hMyo) qTFpCLH2;
                        if (a5hmyo2 != null) {
                            if (AAWjF6fH.f6rOkeW.containsKey("p") && 1 <= (length = (str = AAWjF6fH.rj2oTU("p", "")).length()) && length < 17) {
                                for (int i2 = i; i2 < str.length(); i2++) {
                                    char charAt = str.charAt(i2);
                                    if ('a' <= charAt) {
                                        if (charAt < '{') {
                                        }
                                    }
                                    if ('0' <= charAt && charAt < ':') {
                                    }
                                }
                                a5hmyo = a5hMyo.PARAM;
                                if (a5hmyo2 == a5hmyo || str != null) {
                                    if (a5hmyo2 == a5hmyo) {
                                        str = null;
                                    }
                                    enp8abdjk = new eNP8ABdjK(a5hmyo2, str, EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(100.0f, AAWjF6fH, "w"), -500.0f, 500.0f));
                                    if (enp8abdjk != null) {
                                        arrayList.add(enp8abdjk);
                                    }
                                    i = 0;
                                }
                            }
                            str = null;
                            a5hmyo = a5hMyo.PARAM;
                            if (a5hmyo2 == a5hmyo) {
                            }
                            if (a5hmyo2 == a5hmyo) {
                            }
                            enp8abdjk = new eNP8ABdjK(a5hmyo2, str, EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(100.0f, AAWjF6fH, "w"), -500.0f, 500.0f));
                            if (enp8abdjk != null) {
                            }
                            i = 0;
                        }
                    }
                    enp8abdjk = null;
                    if (enp8abdjk != null) {
                    }
                    i = 0;
                }
                tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList, 8);
            }
            qTFpCLH = new eLs9D(gs0LuPN.QVd7WzeM("enabled", true), tDwmhV29, EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(100.0f, gs0LuPN, "len"), 10.0f, 1000.0f), EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(0.25f, gs0LuPN, "damp"), TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(100.0f, gs0LuPN, "str"), -500.0f, 500.0f));
        } catch (Throwable th2) {
            qTFpCLH = new DataModel_QTFpCLH(th2);
        }
        return (eLs9D) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0410 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List jFnKp(Gs0LuPN gs0LuPN) {
        String str;
        String str2;
        String str3;
        owCtUf owctuf;
        ArrayList arrayList;
        Iterator it;
        boolean Ads_z;
        Timeline_xsf5Ve8AE xsf5ve8ae;
        boolean QVd7WzeM;
        float f;
        float ETXmI;
        float ETXmI2;
        float ETXmI3;
        float ETXmI4;
        float ETXmI5;
        float ETXmI6;
        float ETXmI7;
        float ETXmI8;
        float ETXmI9;
        float ETXmI10;
        int yzolvGg;
        Object qTFpCLH;
        OfhZnUJa whjgU2;
        CG2OL92Z7 cg2ol92z7;
        String str4;
        float f2;
        String str5;
        zGxO7C zgxo7c;
        owCtUf LyrUgTu;
        Gs0LuPN gs0LuPN2;
        float f3;
        Iterator it2;
        float f4;
        float f5;
        CG2OL92Z7 cg2ol92z72;
        List list;
        List list2;
        List list3;
        float f6;
        List list4;
        List list5;
        String str6 = "ae";
        String str7 = "fromScale";
        String str8 = "id";
        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("textAnimators");
        if (LyrUgTu2 == null) {
            return iSrlW8ZYG.ADIKda;
        }
        boolean z2 = false;
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu2.f6rOkeW.size());
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it3;
            if (!vga4y9fVar.QVd7WzeM) {
                return arrayList2;
            }
            try {
                Gs0LuPN ul9uLJUM = LyrUgTu2.ul9uLJUM(vga4y9fVar.nextInt());
                String rj2oTU = ul9uLJUM.rj2oTU(str8, EffectDef_yk.UhKhm3qDn());
                String rj2oTU2 = ul9uLJUM.rj2oTU("name", "Animator");
                dsyn3n valueOf = dsyn3n.valueOf(ul9uLJUM.rj2oTU("animatorType", "PER_CHARACTER"));
                boolean QVd7WzeM2 = ul9uLJUM.QVd7WzeM("isEnabled", true);
                boolean QVd7WzeM3 = ul9uLJUM.QVd7WzeM("reverse", z2);
                arrayList = arrayList2;
                try {
                    float ETXmI11 = (float) ul9uLJUM.ETXmI("strength", 100.0d);
                    float ETXmI12 = (float) ul9uLJUM.ETXmI("delayMs", 80.0d);
                    List HyZdy = HyZdy(ul9uLJUM, "strengthKfs");
                    List HyZdy2 = HyZdy(ul9uLJUM, "delayKeyframes");
                    owctuf = LyrUgTu2;
                    it = it3;
                    try {
                        float ETXmI13 = (float) ul9uLJUM.ETXmI("fromOpacity", 0.0d);
                        float ETXmI14 = (float) ul9uLJUM.ETXmI("fromPositionX", 0.0d);
                        float ETXmI15 = (float) ul9uLJUM.ETXmI("fromPositionY", 60.0d);
                        float ETXmI16 = (float) ul9uLJUM.ETXmI("fromPositionZ", 0.0d);
                        float ETXmI17 = (float) ul9uLJUM.ETXmI(str7, 100.0d);
                        float ETXmI18 = (float) ul9uLJUM.ETXmI("fromScaleY", ul9uLJUM.ETXmI(str7, 100.0d));
                        Ads_z = false;
                        try {
                            QVd7WzeM = ul9uLJUM.QVd7WzeM("scaleSeparated", false);
                            f = ETXmI11;
                            ETXmI = (float) ul9uLJUM.ETXmI("fromRotation", 0.0d);
                            ETXmI2 = (float) ul9uLJUM.ETXmI("fromRotationX", 0.0d);
                            ETXmI3 = (float) ul9uLJUM.ETXmI("fromRotationY", 0.0d);
                            ETXmI4 = (float) ul9uLJUM.ETXmI("fromTracking", 0.0d);
                            ETXmI5 = (float) ul9uLJUM.ETXmI("wigglePositionX", 0.0d);
                            ETXmI6 = (float) ul9uLJUM.ETXmI("wigglePositionY", 0.0d);
                            ETXmI7 = (float) ul9uLJUM.ETXmI("wiggleScale", 0.0d);
                            ETXmI8 = (float) ul9uLJUM.ETXmI("wiggleRotation", 0.0d);
                            ETXmI9 = (float) ul9uLJUM.ETXmI("wiggleSpeed", 2.0d);
                            ETXmI10 = (float) ul9uLJUM.ETXmI("wiggleHold", 0.0d);
                            yzolvGg = ul9uLJUM.yzolvGg(0, "wiggleSeed");
                            try {
                                qTFpCLH = zGxO7C.valueOf(ul9uLJUM.rj2oTU("kind", "EVO"));
                            } catch (Throwable th) {
                                qTFpCLH = new DataModel_QTFpCLH(th);
                            }
                            Object obj = zGxO7C.EVO;
                            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                                qTFpCLH = obj;
                            }
                            zGxO7C zgxo7c2 = (zGxO7C) qTFpCLH;
                            whjgU2 = whjgU(ul9uLJUM.wZgCypW(str6));
                            cg2ol92z7 = new CG2OL92Z7();
                            cg2ol92z7.putAll(wG8XtF(ul9uLJUM.wZgCypW(str6)));
                            Gs0LuPN wZgCypW = ul9uLJUM.wZgCypW("extraValues");
                            if (wZgCypW != null) {
                                Iterator AAWjF6fH = wZgCypW.AAWjF6fH();
                                while (AAWjF6fH.hasNext()) {
                                    String str9 = (String) AAWjF6fH.next();
                                    zGxO7C zgxo7c3 = zgxo7c2;
                                    ixQaRVkBD ADIKda = ADIKda(str9);
                                    if (ADIKda == null) {
                                        str4 = str6;
                                        str5 = str7;
                                    } else {
                                        Float whjgU3 = ADIKda.whjgU();
                                        if (whjgU3 != null) {
                                            str4 = str6;
                                            f2 = whjgU3.floatValue();
                                        } else {
                                            str4 = str6;
                                            f2 = TimelineKeyframeEngine.ezDzCv6;
                                        }
                                        str5 = str7;
                                        cg2ol92z7.put(ADIKda, Float.valueOf((float) wZgCypW.ETXmI(str9, f2)));
                                    }
                                    zgxo7c2 = zgxo7c3;
                                    str6 = str4;
                                    str7 = str5;
                                }
                            }
                            zgxo7c = zgxo7c2;
                            str = str6;
                            str2 = str7;
                        } catch (Exception unused) {
                            str = str6;
                            str2 = str7;
                        }
                        try {
                            CG2OL92Z7 whjgU4 = cg2ol92z7.whjgU();
                            CG2OL92Z7 cg2ol92z73 = new CG2OL92Z7();
                            Gs0LuPN wZgCypW2 = ul9uLJUM.wZgCypW("extraKfs");
                            if (wZgCypW2 != null) {
                                Iterator AAWjF6fH2 = wZgCypW2.AAWjF6fH();
                                while (AAWjF6fH2.hasNext()) {
                                    String str10 = (String) AAWjF6fH2.next();
                                    ixQaRVkBD ADIKda2 = ADIKda(str10);
                                    if (ADIKda2 != null && (LyrUgTu = wZgCypW2.LyrUgTu(str10)) != null) {
                                        gs0LuPN2 = wZgCypW2;
                                        try {
                                            yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
                                            f3 = ETXmI10;
                                            it2 = AAWjF6fH2;
                                            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
                                            Iterator it4 = rinpGNjq62.iterator();
                                            while (((vga4y9f) it4).QVd7WzeM) {
                                                arrayList3.add(u7AVZt5(LyrUgTu.ul9uLJUM(((vga4y9f) it4).nextInt()), d24Zke.LINEAR, 0.0d));
                                                ETXmI17 = ETXmI17;
                                                f = f;
                                            }
                                            f4 = ETXmI17;
                                            f5 = f;
                                            if (!arrayList3.isEmpty()) {
                                                cg2ol92z73.put(ADIKda2, arrayList3);
                                            }
                                            wZgCypW2 = gs0LuPN2;
                                            ETXmI10 = f3;
                                            AAWjF6fH2 = it2;
                                            ETXmI17 = f4;
                                            f = f5;
                                        } catch (Exception unused2) {
                                            Ads_z = false;
                                            str3 = str8;
                                            xsf5ve8ae = null;
                                            ArrayList arrayList4 = arrayList;
                                            if (xsf5ve8ae == null) {
                                            }
                                            z2 = Ads_z;
                                            it3 = it;
                                            LyrUgTu2 = owctuf;
                                            str7 = str2;
                                            str8 = str3;
                                            arrayList2 = arrayList4;
                                            str6 = str;
                                        }
                                    }
                                    gs0LuPN2 = wZgCypW2;
                                    f3 = ETXmI10;
                                    it2 = AAWjF6fH2;
                                    f4 = ETXmI17;
                                    f5 = f;
                                    wZgCypW2 = gs0LuPN2;
                                    ETXmI10 = f3;
                                    AAWjF6fH2 = it2;
                                    ETXmI17 = f4;
                                    f = f5;
                                }
                            }
                            float UI_f7 = ETXmI10;
                            float f8 = ETXmI17;
                            float Ads_f9 = f;
                            CG2OL92Z7 whjgU5 = cg2ol92z73.whjgU();
                            List HyZdy3 = HyZdy(ul9uLJUM, "fromOpacityKfs");
                            List HyZdy4 = HyZdy(ul9uLJUM, "fromPositionXKfs");
                            List HyZdy5 = HyZdy(ul9uLJUM, "fromPositionYKfs");
                            List HyZdy6 = HyZdy(ul9uLJUM, "fromPositionZKfs");
                            List HyZdy7 = HyZdy(ul9uLJUM, "fromScaleKfs");
                            List HyZdy8 = HyZdy(ul9uLJUM, "fromScaleYKfs");
                            List HyZdy9 = HyZdy(ul9uLJUM, "fromRotationKfs");
                            List HyZdy10 = HyZdy(ul9uLJUM, "fromRotationXKfs");
                            List HyZdy11 = HyZdy(ul9uLJUM, "fromRotationYKfs");
                            List HyZdy12 = HyZdy(ul9uLJUM, "fromTrackingKfs");
                            List HyZdy13 = HyZdy(ul9uLJUM, "wigglePositionXKfs");
                            List HyZdy14 = HyZdy(ul9uLJUM, "wigglePositionYKfs");
                            List HyZdy15 = HyZdy(ul9uLJUM, "wiggleScaleKfs");
                            List HyZdy16 = HyZdy(ul9uLJUM, "wiggleRotationKfs");
                            List HyZdy17 = HyZdy(ul9uLJUM, "wiggleSpeedKfs");
                            List HyZdy18 = HyZdy(ul9uLJUM, "wiggleHoldKfs");
                            owCtUf LyrUgTu3 = ul9uLJUM.LyrUgTu("keyframes");
                            if (LyrUgTu3 == null || LyrUgTu3.f6rOkeW.size() < 2) {
                                cg2ol92z72 = whjgU5;
                                list = HyZdy3;
                                str3 = str8;
                                list2 = HyZdy7;
                                list3 = HyZdy8;
                                f6 = UI_f7;
                                list4 = HyZdy5;
                                list5 = oq9Xze3p.w1oFEcp8(new All7tMVsF(ul9uLJUM.VqSO4Lt(0L, "startMs"), TimelineKeyframeEngine.ezDzCv6), new All7tMVsF(ul9uLJUM.VqSO4Lt(1000L, "endMs"), 1.0f));
                            } else {
                                try {
                                    yLL1s rinpGNjq63 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu3.f6rOkeW.size());
                                    ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(rinpGNjq63, 10));
                                    Iterator it5 = rinpGNjq63.iterator();
                                    while (((vga4y9f) it5).QVd7WzeM) {
                                        Gs0LuPN ul9uLJUM2 = LyrUgTu3.ul9uLJUM(((vga4y9f) it5).nextInt());
                                        CG2OL92Z7 cg2ol92z74 = whjgU5;
                                        List list6 = HyZdy3;
                                        List list7 = HyZdy5;
                                        str3 = str8;
                                        List list8 = HyZdy7;
                                        try {
                                            arrayList5.add(new All7tMVsF(ul9uLJUM2.rj2oTU(str8, EffectDef_yk.UhKhm3qDn()), ul9uLJUM2.VqSO4Lt(0L, "timeMs"), (float) ul9uLJUM2.ETXmI("progress", 0.0d), new eN7m3vlA((float) ul9uLJUM2.ETXmI("easeOutTx", 0.33000001311302185d), (float) ul9uLJUM2.ETXmI("easeOutTy", 0.0d)), new eN7m3vlA((float) ul9uLJUM2.ETXmI("easeInTx", 0.6600000262260437d), (float) ul9uLJUM2.ETXmI("easeInTy", 1.0d))));
                                            HyZdy5 = list7;
                                            LyrUgTu3 = LyrUgTu3;
                                            it5 = it5;
                                            whjgU5 = cg2ol92z74;
                                            HyZdy3 = list6;
                                            str8 = str3;
                                            HyZdy7 = list8;
                                            HyZdy8 = HyZdy8;
                                        } catch (Exception unused3) {
                                            Ads_z = false;
                                            xsf5ve8ae = null;
                                            ArrayList arrayList42 = arrayList;
                                            if (xsf5ve8ae == null) {
                                            }
                                            z2 = Ads_z;
                                            it3 = it;
                                            LyrUgTu2 = owctuf;
                                            str7 = str2;
                                            str8 = str3;
                                            arrayList2 = arrayList42;
                                            str6 = str;
                                        }
                                    }
                                    cg2ol92z72 = whjgU5;
                                    list = HyZdy3;
                                    str3 = str8;
                                    list2 = HyZdy7;
                                    list3 = HyZdy8;
                                    f6 = UI_f7;
                                    list4 = HyZdy5;
                                    list5 = arrayList5;
                                } catch (Exception unused4) {
                                    str3 = str8;
                                    Ads_z = false;
                                    xsf5ve8ae = null;
                                    ArrayList arrayList422 = arrayList;
                                    if (xsf5ve8ae == null) {
                                    }
                                    z2 = Ads_z;
                                    it3 = it;
                                    LyrUgTu2 = owctuf;
                                    str7 = str2;
                                    str8 = str3;
                                    arrayList2 = arrayList422;
                                    str6 = str;
                                }
                            }
                            Ads_z = false;
                            try {
                                xsf5ve8ae = new Timeline_xsf5Ve8AE(rj2oTU, rj2oTU2, valueOf, QVd7WzeM2, QVd7WzeM3, zgxo7c, whjgU2, whjgU4, cg2ol92z72, Ads_f9, ETXmI12, HyZdy, HyZdy2, ETXmI13, ETXmI14, ETXmI15, ETXmI16, f8, ETXmI18, ETXmI, ETXmI2, ETXmI3, ETXmI4, QVd7WzeM, ETXmI5, ETXmI6, ETXmI7, ETXmI8, ETXmI9, f6, yzolvGg, list, HyZdy4, list4, HyZdy6, list2, list3, HyZdy9, HyZdy10, HyZdy11, HyZdy12, HyZdy13, HyZdy14, HyZdy15, HyZdy16, HyZdy17, HyZdy18, list5);
                            } catch (Exception unused5) {
                                xsf5ve8ae = null;
                                ArrayList arrayList4222 = arrayList;
                                if (xsf5ve8ae == null) {
                                }
                                z2 = Ads_z;
                                it3 = it;
                                LyrUgTu2 = owctuf;
                                str7 = str2;
                                str8 = str3;
                                arrayList2 = arrayList4222;
                                str6 = str;
                            }
                        } catch (Exception unused6) {
                            str3 = str8;
                            Ads_z = false;
                            xsf5ve8ae = null;
                            ArrayList arrayList42222 = arrayList;
                            if (xsf5ve8ae == null) {
                            }
                            z2 = Ads_z;
                            it3 = it;
                            LyrUgTu2 = owctuf;
                            str7 = str2;
                            str8 = str3;
                            arrayList2 = arrayList42222;
                            str6 = str;
                        }
                    } catch (Exception unused7) {
                        str = str6;
                        str2 = str7;
                    }
                } catch (Exception unused8) {
                    str = str6;
                    str2 = str7;
                    str3 = str8;
                    owctuf = LyrUgTu2;
                    it = it3;
                }
            } catch (Exception unused9) {
                str = str6;
                str2 = str7;
                str3 = str8;
                owctuf = LyrUgTu2;
                arrayList = arrayList2;
                it = it3;
                Ads_z = z2;
            }
            ArrayList arrayList422222 = arrayList;
            if (xsf5ve8ae == null) {
                arrayList422222.add(xsf5ve8ae);
            }
            z2 = Ads_z;
            it3 = it;
            LyrUgTu2 = owctuf;
            str7 = str2;
            str8 = str3;
            arrayList2 = arrayList422222;
            str6 = str;
        }
    }

    public static Gs0LuPN kYyJL6z(FibivntCh fibivntCh) {
        List list;
        float f;
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        List<kQodHQ> list2 = fibivntCh.f6rOkeW;
        List<WnMok> list3 = fibivntCh.whjgU;
        if (!list2.isEmpty()) {
            owCtUf owctuf = new owCtUf();
            for (kQodHQ kqodhq : list2) {
                Gs0LuPN gs0LuPN2 = new Gs0LuPN();
                gs0LuPN2.v1apS(kqodhq.f6rOkeW, "id");
                gs0LuPN2.v1apS(kqodhq.whjgU, "a");
                gs0LuPN2.v1apS(ETXmI(kqodhq.ezDzCv6), "ka");
                Object obj = kqodhq.ul9uLJUM;
                if (obj != null) {
                    gs0LuPN2.v1apS(obj, "Ads_b");
                    gs0LuPN2.v1apS(ETXmI(kqodhq.l844Z), "kb");
                }
                owCtUf owctuf2 = new owCtUf();
                for (fHqyRIS fhqyris : kqodhq.UgSSdblux) {
                    Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                    float f2 = fhqyris.f6rOkeW;
                    List list4 = fhqyris.pCMOplmOO;
                    Map map = fhqyris.HFMOOd6dn;
                    float f3 = TimelineKeyframeEngine.ezDzCv6;
                    if (f2 != TimelineKeyframeEngine.ezDzCv6) {
                        gs0LuPN3.LjzdkTaiR("dx", AAWjF6fH(f2));
                    }
                    float f4 = fhqyris.whjgU;
                    if (f4 != TimelineKeyframeEngine.ezDzCv6) {
                        gs0LuPN3.LjzdkTaiR("UI_dy", AAWjF6fH(f4));
                    }
                    float f5 = fhqyris.ezDzCv6;
                    if (f5 != TimelineKeyframeEngine.ezDzCv6) {
                        gs0LuPN3.LjzdkTaiR("r", AAWjF6fH(f5));
                    }
                    float f6 = fhqyris.ul9uLJUM;
                    if (f6 != TimelineKeyframeEngine.ezDzCv6) {
                        gs0LuPN3.LjzdkTaiR("sx", AAWjF6fH(f6));
                    }
                    float UI_f7 = fhqyris.l844Z;
                    if (UI_f7 != TimelineKeyframeEngine.ezDzCv6) {
                        gs0LuPN3.LjzdkTaiR("sy", AAWjF6fH(UI_f7));
                    }
                    float f8 = fhqyris.UgSSdblux;
                    if (f8 != TimelineKeyframeEngine.ezDzCv6) {
                        gs0LuPN3.LjzdkTaiR("o", AAWjF6fH(f8));
                    }
                    if (map.isEmpty()) {
                        list = list4;
                        f = 0.0f;
                    } else {
                        Gs0LuPN gs0LuPN4 = new Gs0LuPN();
                        for (Iterator it = map.entrySet().iterator(); it.hasNext(); it = it) {
                            Map.Entry entry = (Map.Entry) it.next();
                            String str = (String) entry.getKey();
                            yVubfW yvubfw = (yVubfW) entry.getValue();
                            owCtUf owctuf3 = new owCtUf();
                            owctuf3.yzolvGg(AAWjF6fH(yvubfw.f6rOkeW));
                            owctuf3.yzolvGg(AAWjF6fH(yvubfw.whjgU));
                            gs0LuPN4.v1apS(owctuf3, str);
                            f3 = f3;
                            list4 = list4;
                        }
                        list = list4;
                        f = f3;
                        gs0LuPN3.v1apS(gs0LuPN4, "pins");
                    }
                    if (!list.isEmpty()) {
                        gs0LuPN3.v1apS(ETXmI(list), "warp");
                    }
                    Map map2 = fhqyris.ADIKda;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry2 : map2.entrySet()) {
                        float floatValue = ((Number) entry2.getValue()).floatValue();
                        if (floatValue != f && Math.abs(floatValue) <= Float.MAX_VALUE) {
                            linkedHashMap.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    if (!linkedHashMap.isEmpty()) {
                        Gs0LuPN gs0LuPN5 = new Gs0LuPN();
                        Iterator it2 = linkedHashMap.entrySet().iterator();
                        while (it2.hasNext()) {
                            gs0LuPN5.LjzdkTaiR((String) ((Map.Entry) it2.next()).getKey(), ((Number) r10.getValue()).floatValue());
                        }
                        gs0LuPN3.v1apS(gs0LuPN5, "fx");
                    }
                    owctuf2.LyrUgTu(gs0LuPN3);
                }
                gs0LuPN2.v1apS(owctuf2, "forms");
                owctuf.LyrUgTu(gs0LuPN2);
            }
            gs0LuPN.v1apS(owctuf, "sets");
        }
        if (!list3.isEmpty()) {
            owCtUf owctuf4 = new owCtUf();
            for (WnMok wnMok : list3) {
                Gs0LuPN gs0LuPN6 = new Gs0LuPN();
                gs0LuPN6.v1apS(wnMok.f6rOkeW, "p");
                gs0LuPN6.LjzdkTaiR("from", AAWjF6fH(wnMok.whjgU));
                gs0LuPN6.LjzdkTaiR("to", AAWjF6fH(wnMok.ezDzCv6));
                owctuf4.LyrUgTu(gs0LuPN6);
            }
            gs0LuPN.v1apS(owctuf4, "shows");
        }
        return gs0LuPN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f3, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static owCtUf l844Z(List list) {
        owCtUf owctuf = new owCtUf();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TIe1hOChq tIe1hOChq = (TIe1hOChq) it.next();
            Gs0LuPN gs0LuPN = new Gs0LuPN();
            boolean Ads_z = tIe1hOChq.whjgU;
            List<VlqFMIt> list2 = tIe1hOChq.f6rOkeW;
            gs0LuPN.f6rOkeW.put("closed", Boolean.valueOf(Ads_z));
            owCtUf owctuf2 = new owCtUf();
            for (VlqFMIt vlqFMIt : list2) {
                owctuf2.yzolvGg(vlqFMIt.f6rOkeW);
                owctuf2.yzolvGg(vlqFMIt.whjgU);
                owctuf2.yzolvGg(vlqFMIt.ezDzCv6);
                owctuf2.yzolvGg(vlqFMIt.ul9uLJUM);
                owctuf2.yzolvGg(vlqFMIt.l844Z);
                owctuf2.yzolvGg(vlqFMIt.UgSSdblux);
            }
            gs0LuPN.v1apS(owctuf2, "v");
            if (!list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((VlqFMIt) it2.next()).HFMOOd6dn != null) {
                        Gs0LuPN gs0LuPN2 = new Gs0LuPN();
                        int i = 0;
                        for (Object obj : list2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            kyNQXH7st kynqxh7st = ((VlqFMIt) obj).HFMOOd6dn;
                            if (kynqxh7st != null) {
                                WEjjVK wEjjVK = kynqxh7st.whjgU;
                                String valueOf = String.valueOf(i);
                                Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                                gs0LuPN3.v1apS(kynqxh7st.f6rOkeW, "t");
                                gs0LuPN3.LjzdkTaiR("a", wEjjVK.f6rOkeW);
                                gs0LuPN3.LjzdkTaiR("Ads_b", wEjjVK.whjgU);
                                gs0LuPN3.LjzdkTaiR("c", wEjjVK.ezDzCv6);
                                gs0LuPN3.LjzdkTaiR("d", wEjjVK.ul9uLJUM);
                                gs0LuPN3.LjzdkTaiR("x", wEjjVK.l844Z);
                                gs0LuPN3.LjzdkTaiR("y", wEjjVK.UgSSdblux);
                                gs0LuPN2.v1apS(gs0LuPN3, valueOf);
                            }
                            i = i2;
                        }
                        gs0LuPN.v1apS(gs0LuPN2, "lk");
                    }
                }
            }
            owctuf.LyrUgTu(gs0LuPN);
        }
        return owctuf;
    }

    public static float lfEweIeJ(float f, Gs0LuPN gs0LuPN, String str) {
        float ETXmI = (float) gs0LuPN.ETXmI(str, f);
        Float valueOf = Float.valueOf(ETXmI);
        if (Math.abs(ETXmI) > Float.MAX_VALUE) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.floatValue() : f;
    }

    public static final owCtUf nRQYckxJL(List list) {
        owCtUf owctuf = new owCtUf();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            owctuf.LyrUgTu(efpUr((AXn6vn2N) it.next()));
        }
        return owctuf;
    }

    public static Gs0LuPN nccOKIk2y(Map map) {
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (!list.isEmpty()) {
                owCtUf owctuf = new owCtUf();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    owctuf.LyrUgTu(efpUr((AXn6vn2N) it.next()));
                }
                gs0LuPN.v1apS(owctuf, str);
            }
        }
        return gs0LuPN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d4 A[Catch: all -> 0x011a, TryCatch #0 {all -> 0x011a, blocks: (B:6:0x0006, B:15:0x0011, B:16:0x002a, B:19:0x0040, B:25:0x0107, B:28:0x0110, B:30:0x0116, B:83:0x0100, B:85:0x0120, B:86:0x012f, B:88:0x0135, B:90:0x0141, B:92:0x014e, B:93:0x0161, B:95:0x0168, B:100:0x01d4, B:104:0x0178, B:108:0x0191, B:110:0x0197, B:115:0x01aa, B:124:0x01b2, B:126:0x01ba, B:128:0x01c0, B:130:0x01c6, B:133:0x01cd, B:137:0x01e3, B:138:0x01e5, B:141:0x01ed, B:21:0x0047, B:35:0x004f, B:39:0x005c, B:41:0x0062, B:46:0x006f, B:53:0x0072, B:56:0x007a, B:61:0x0097, B:62:0x009a, B:65:0x00b1, B:67:0x00c4, B:68:0x00cf, B:70:0x00d7, B:71:0x00e0, B:73:0x00e8, B:74:0x00f1), top: B:5:0x0006, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0116 A[Catch: all -> 0x011a, TryCatch #0 {all -> 0x011a, blocks: (B:6:0x0006, B:15:0x0011, B:16:0x002a, B:19:0x0040, B:25:0x0107, B:28:0x0110, B:30:0x0116, B:83:0x0100, B:85:0x0120, B:86:0x012f, B:88:0x0135, B:90:0x0141, B:92:0x014e, B:93:0x0161, B:95:0x0168, B:100:0x01d4, B:104:0x0178, B:108:0x0191, B:110:0x0197, B:115:0x01aa, B:124:0x01b2, B:126:0x01ba, B:128:0x01c0, B:130:0x01c6, B:133:0x01cd, B:137:0x01e3, B:138:0x01e5, B:141:0x01ed, B:21:0x0047, B:35:0x004f, B:39:0x005c, B:41:0x0062, B:46:0x006f, B:53:0x0072, B:56:0x007a, B:61:0x0097, B:62:0x009a, B:65:0x00b1, B:67:0x00c4, B:68:0x00cf, B:70:0x00d7, B:71:0x00e0, B:73:0x00e8, B:74:0x00f1), top: B:5:0x0006, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010e  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [iSrlW8ZYG] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static eCD0vO1o nxY6Wnl(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        owCtUf LyrUgTu;
        char c;
        char c2;
        int i;
        ?? UI_r6;
        char c3;
        Zk6Q0Gjpq zk6Q0Gjpq;
        Object obj;
        fGWhN fgwhn;
        Gs0LuPN AAWjF6fH;
        DataModel_QTFpCLH qTFpCLH2 = null;
        if (gs0LuPN == null) {
            return null;
        }
        try {
            LyrUgTu = gs0LuPN.LyrUgTu("params");
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (LyrUgTu == null) {
            qTFpCLH = null;
        } else {
            HashSet hashSet = new HashSet();
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
            ArrayList arrayList = new ArrayList();
            Iterator it = rinpGNjq6.iterator();
            while (true) {
                c = ':';
                c2 = '{';
                i = 17;
                if (!((vga4y9f) it).QVd7WzeM) {
                    break;
                }
                try {
                    AAWjF6fH = LyrUgTu.AAWjF6fH(((vga4y9f) it).nextInt());
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                if (AAWjF6fH == null) {
                    obj = qTFpCLH2;
                    if (DataModel_YFwOZ.f6rOkeW(obj) == null) {
                        obj = null;
                    }
                    fgwhn = (fGWhN) obj;
                    if (fgwhn == null) {
                        arrayList.add(fgwhn);
                    }
                    qTFpCLH2 = null;
                } else {
                    String rj2oTU = AAWjF6fH.rj2oTU("id", "");
                    int length = rj2oTU.length();
                    if (1 <= length && length < 17) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < rj2oTU.length()) {
                                char charAt = rj2oTU.charAt(i2);
                                if ('a' <= charAt) {
                                    if (charAt < '{') {
                                        i2++;
                                    }
                                }
                                if ('0' > charAt || charAt >= ':') {
                                    break;
                                }
                                i2++;
                            } else if (hashSet.add(rj2oTU)) {
                                float lfEweIeJ = lfEweIeJ(-30.0f, AAWjF6fH, "min");
                                float lfEweIeJ2 = lfEweIeJ(30.0f, AAWjF6fH, "max");
                                if (lfEweIeJ > lfEweIeJ2) {
                                    lfEweIeJ2 = lfEweIeJ;
                                    lfEweIeJ = lfEweIeJ2;
                                }
                                if (lfEweIeJ == lfEweIeJ2) {
                                    lfEweIeJ2 = 1.0f + lfEweIeJ;
                                }
                                String DVehOvVpO = FrFCZD.DVehOvVpO(80, AAWjF6fH.rj2oTU("name", ""));
                                String str = DVehOvVpO.length() == 0 ? rj2oTU : DVehOvVpO;
                                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(TimelineKeyframeEngine.ezDzCv6, AAWjF6fH, "base"), lfEweIeJ, lfEweIeJ2);
                                Gs0LuPN wZgCypW = AAWjF6fH.wZgCypW("blink");
                                bKEGyCLGE ezDzCv6 = wZgCypW != null ? ezDzCv6(wZgCypW) : null;
                                Gs0LuPN wZgCypW2 = AAWjF6fH.wZgCypW("lip");
                                d5WrvaYu wDcZsq = wZgCypW2 != null ? wDcZsq(wZgCypW2) : null;
                                Gs0LuPN wZgCypW3 = AAWjF6fH.wZgCypW("phys");
                                obj = new fGWhN(rj2oTU, str, lfEweIeJ, lfEweIeJ2, j8bBm6Bc, ezDzCv6, wDcZsq, wZgCypW3 != null ? j8bBm6Bc(wZgCypW3) : null);
                            }
                        }
                    }
                    obj = null;
                    if (DataModel_YFwOZ.f6rOkeW(obj) == null) {
                    }
                    fgwhn = (fGWhN) obj;
                    if (fgwhn == null) {
                    }
                    qTFpCLH2 = null;
                }
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList, 64);
            HashSet hashSet2 = new HashSet();
            Iterator it2 = tDwmhV29.iterator();
            while (it2.hasNext()) {
                hashSet2.add(((fGWhN) it2.next()).f6rOkeW);
            }
            HashSet hashSet3 = new HashSet();
            owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("pads");
            if (LyrUgTu2 != null) {
                yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu2.f6rOkeW.size());
                UI_r6 = new ArrayList();
                Iterator it3 = rinpGNjq62.iterator();
                while (((vga4y9f) it3).QVd7WzeM) {
                    Gs0LuPN AAWjF6fH2 = LyrUgTu2.AAWjF6fH(((vga4y9f) it3).nextInt());
                    if (AAWjF6fH2 == null) {
                        c3 = c;
                    } else {
                        String rj2oTU2 = AAWjF6fH2.rj2oTU("id", "");
                        String rj2oTU3 = AAWjF6fH2.rj2oTU("x", "");
                        String rj2oTU4 = AAWjF6fH2.rj2oTU("y", "");
                        int length2 = rj2oTU2.length();
                        if (1 <= length2 && length2 < i) {
                            int i3 = 0;
                            while (true) {
                                if (i3 < rj2oTU2.length()) {
                                    char charAt2 = rj2oTU2.charAt(i3);
                                    if ('a' > charAt2 || charAt2 >= c2) {
                                        if ('0' > charAt2) {
                                            break;
                                        }
                                        c3 = ':';
                                        if (charAt2 >= ':') {
                                            break;
                                        }
                                    }
                                    i3++;
                                    c2 = '{';
                                } else {
                                    c3 = ':';
                                    if (hashSet3.add(rj2oTU2) && !rj2oTU3.equals(rj2oTU4) && hashSet2.contains(rj2oTU3) && hashSet2.contains(rj2oTU4)) {
                                        zk6Q0Gjpq = new Zk6Q0Gjpq(rj2oTU2, rj2oTU3, rj2oTU4);
                                    }
                                }
                            }
                            if (zk6Q0Gjpq == null) {
                                UI_r6.add(zk6Q0Gjpq);
                            }
                            c = c3;
                            c2 = '{';
                            i = 17;
                        }
                        c3 = ':';
                    }
                    zk6Q0Gjpq = null;
                    if (zk6Q0Gjpq == null) {
                    }
                    c = c3;
                    c2 = '{';
                    i = 17;
                }
            } else {
                UI_r6 = 0;
            }
            if (UI_r6 == 0) {
                UI_r6 = iSrlW8ZYG.ADIKda;
            }
            qTFpCLH = tDwmhV29.isEmpty() ? null : new eCD0vO1o(tDwmhV29, UI_r6);
        }
        return (eCD0vO1o) (DataModel_YFwOZ.f6rOkeW(qTFpCLH) == null ? qTFpCLH : null);
    }

    public static String pCMOplmOO(Timeline_CIEeezFy cIEeezFy) {
        Map map;
        Iterator it;
        List list;
        String str;
        Gs0LuPN gs0LuPN;
        owCtUf owctuf;
        String str2 = "opacity";
        cIEeezFy.getClass();
        Map map2 = cIEeezFy.wG8XtF;
        try {
            Gs0LuPN gs0LuPN2 = new Gs0LuPN();
            owCtUf owctuf2 = new owCtUf();
            Iterator it2 = cIEeezFy.f6rOkeW.iterator();
            while (it2.hasNext()) {
                wrznDVW wrzndvw = (wrznDVW) it2.next();
                Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                Object HFMOOd6dn = wrzndvw.HFMOOd6dn();
                List list2 = wrzndvw.wZgCypW;
                gs0LuPN3.v1apS(HFMOOd6dn, "id");
                gs0LuPN3.v1apS(wrzndvw.whjgU, "name");
                gs0LuPN3.v1apS(wrzndvw.ezDzCv6.name(), "type");
                gs0LuPN3.kYyJL6z("isLocked", wrzndvw.VqSO4Lt());
                gs0LuPN3.O6GpiiET(wrzndvw.pCMOplmOO, "inPointMs");
                gs0LuPN3.O6GpiiET(wrzndvw.AAWjF6fH(), "outPointMs");
                Gs0LuPN gs0LuPN4 = new Gs0LuPN();
                BR5hKZl9 l844Z = wrzndvw.l844Z();
                if (l844Z instanceof uPkbNEF) {
                    Gs0LuPN u7AVZt5 = EffectDef_r20.u7AVZt5(((uPkbNEF) l844Z).whjgU());
                    Iterator AAWjF6fH = u7AVZt5.AAWjF6fH();
                    while (AAWjF6fH.hasNext()) {
                        String str3 = (String) AAWjF6fH.next();
                        gs0LuPN4.v1apS(u7AVZt5.f6rOkeW(str3), str3);
                    }
                    List rGxYDgGQl = EffectDef_kg2B870dM.rGxYDgGQl(l844Z);
                    if (rGxYDgGQl != null) {
                        gs0LuPN4.v1apS(Je7HgT(rGxYDgGQl), "textAnimators");
                    }
                    str = str2;
                    map = map2;
                    gs0LuPN = gs0LuPN2;
                    owctuf = owctuf2;
                    it = it2;
                    list = list2;
                } else {
                    map = map2;
                    it = it2;
                    list = list2;
                    str = str2;
                    gs0LuPN = gs0LuPN2;
                    if (l844Z instanceof dqe5KkZ) {
                        gs0LuPN4.v1apS("SHAPE", "kind");
                        gs0LuPN4.v1apS(((dqe5KkZ) l844Z).ADIKda().name(), "shapeType");
                        gs0LuPN4.O6GpiiET(((dqe5KkZ) l844Z).ezDzCv6(), "fillColor");
                        gs0LuPN4.O6GpiiET(((dqe5KkZ) l844Z).AAWjF6fH(), "strokeColor");
                        gs0LuPN4.v1apS(Float.valueOf(((dqe5KkZ) l844Z).QVd7WzeM()), "strokeWidth");
                        gs0LuPN4.v1apS(Float.valueOf(((dqe5KkZ) l844Z).yzolvGg()), "width");
                        gs0LuPN4.v1apS(Float.valueOf(((dqe5KkZ) l844Z).l844Z()), "height");
                        gs0LuPN4.v1apS(Float.valueOf(((dqe5KkZ) l844Z).whjgU()), "cornerRadius");
                        gs0LuPN4.rGxYDgGQl(((dqe5KkZ) l844Z).HFMOOd6dn(), "pointCount");
                        gs0LuPN4.v1apS(Float.valueOf(((dqe5KkZ) l844Z).UgSSdblux()), "innerRatio");
                        gs0LuPN4.v1apS(Float.valueOf(((dqe5KkZ) l844Z).pCMOplmOO()), "ringThickness");
                        gs0LuPN4.v1apS(Float.valueOf(((dqe5KkZ) l844Z).ETXmI()), "sweepAngle");
                        if (!((dqe5KkZ) l844Z).ETXmI.isEmpty()) {
                            Gs0LuPN gs0LuPN5 = new Gs0LuPN();
                            Iterator it3 = ((dqe5KkZ) l844Z).ETXmI.entrySet().iterator();
                            while (it3.hasNext()) {
                                gs0LuPN5.LjzdkTaiR((String) ((Map.Entry) it3.next()).getKey(), ((Number) r2.getValue()).floatValue());
                            }
                            gs0LuPN4.v1apS(gs0LuPN5, "params");
                        }
                        p6aM5 ul9uLJUM = ((dqe5KkZ) l844Z).ul9uLJUM();
                        if (ul9uLJUM != null) {
                            gs0LuPN4.v1apS(LyrUgTu(ul9uLJUM), "gradient");
                        }
                        owctuf = owctuf2;
                    } else {
                        owctuf = owctuf2;
                        if (l844Z instanceof I3SCFW) {
                            gs0LuPN4.v1apS("VECTOR", "kind");
                            gs0LuPN4.v1apS(Float.valueOf(((I3SCFW) l844Z).pCMOplmOO()), "width");
                            gs0LuPN4.v1apS(Float.valueOf(((I3SCFW) l844Z).l844Z()), "height");
                            gs0LuPN4.O6GpiiET(((I3SCFW) l844Z).whjgU(), "fillColor");
                            gs0LuPN4.O6GpiiET(((I3SCFW) l844Z).UgSSdblux(), "strokeColor");
                            gs0LuPN4.v1apS(((I3SCFW) l844Z).ezDzCv6().name(), "fillRule");
                            gs0LuPN4.v1apS(l844Z(((I3SCFW) l844Z).f6rOkeW), "contours");
                            if (!((I3SCFW) l844Z).HFMOOd6dn.isEmpty()) {
                                Gs0LuPN gs0LuPN6 = new Gs0LuPN();
                                Iterator it4 = ((I3SCFW) l844Z).HFMOOd6dn.entrySet().iterator();
                                while (it4.hasNext()) {
                                    gs0LuPN6.LjzdkTaiR((String) ((Map.Entry) it4.next()).getKey(), ((Number) r2.getValue()).floatValue());
                                }
                                gs0LuPN4.v1apS(gs0LuPN6, "params");
                            }
                            p6aM5 ul9uLJUM2 = ((I3SCFW) l844Z).ul9uLJUM();
                            if (ul9uLJUM2 != null) {
                                gs0LuPN4.v1apS(LyrUgTu(ul9uLJUM2), "gradient");
                            }
                            if (((I3SCFW) l844Z).HFMOOd6dn()) {
                                gs0LuPN4.kYyJL6z("strokeOutside", true);
                            }
                        } else if (l844Z instanceof osrqzj57) {
                            gs0LuPN4.v1apS("SOLID", "kind");
                            gs0LuPN4.O6GpiiET(((osrqzj57) l844Z).whjgU(), "color");
                            gs0LuPN4.v1apS(Float.valueOf(((osrqzj57) l844Z).l844Z()), "width");
                            gs0LuPN4.v1apS(Float.valueOf(((osrqzj57) l844Z).ul9uLJUM()), "height");
                            p6aM5 ezDzCv6 = ((osrqzj57) l844Z).ezDzCv6();
                            if (ezDzCv6 != null) {
                                gs0LuPN4.v1apS(LyrUgTu(ezDzCv6), "gradient");
                            }
                        } else if (l844Z instanceof bDB2c) {
                            gs0LuPN4.v1apS("IMAGE", "kind");
                            gs0LuPN4.v1apS(((bDB2c) l844Z).f6rOkeW(), "assetPath");
                            gs0LuPN4.rGxYDgGQl(((bDB2c) l844Z).ezDzCv6(), "width");
                            gs0LuPN4.rGxYDgGQl(((bDB2c) l844Z).whjgU(), "height");
                        } else if (l844Z instanceof yNf4kkN) {
                            gs0LuPN4.v1apS("TEXT", "kind");
                            gs0LuPN4.v1apS(((yNf4kkN) l844Z).wZgCypW(), "text");
                            gs0LuPN4.v1apS(Float.valueOf(((yNf4kkN) l844Z).UgSSdblux()), "fontSize");
                            gs0LuPN4.O6GpiiET(((yNf4kkN) l844Z).ul9uLJUM(), "color");
                            gs0LuPN4.O6GpiiET(((yNf4kkN) l844Z).yzolvGg(), "strokeColor");
                            gs0LuPN4.v1apS(Float.valueOf(((yNf4kkN) l844Z).LyrUgTu()), "strokeWidth");
                            gs0LuPN4.rGxYDgGQl(((yNf4kkN) l844Z).pCMOplmOO().whjgU(), "fontWeight");
                            gs0LuPN4.v1apS(((yNf4kkN) l844Z).HFMOOd6dn.name(), "textAlign");
                            gs0LuPN4.v1apS(((yNf4kkN) l844Z).HFMOOd6dn().name(), "fontStyle");
                            gs0LuPN4.v1apS(Float.valueOf(((yNf4kkN) l844Z).K9OlLG()), "width");
                            gs0LuPN4.v1apS(Float.valueOf(((yNf4kkN) l844Z).AAWjF6fH()), "height");
                            gs0LuPN4.v1apS(Float.valueOf(((yNf4kkN) l844Z).ETXmI()), "lineHeight");
                            gs0LuPN4.v1apS(Float.valueOf(((yNf4kkN) l844Z).QVd7WzeM()), "letterSpacing");
                            if (((yNf4kkN) l844Z).AAWjF6fH != null) {
                                gs0LuPN4.v1apS(((yNf4kkN) l844Z).AAWjF6fH, "fontFamily");
                            }
                            p6aM5 ADIKda = ((yNf4kkN) l844Z).ADIKda();
                            if (ADIKda != null) {
                                gs0LuPN4.v1apS(LyrUgTu(ADIKda), "gradient");
                            }
                            LRzXLP lRzXLP = ((yNf4kkN) l844Z).K9OlLG;
                            if (lRzXLP != null) {
                                Gs0LuPN gs0LuPN7 = new Gs0LuPN();
                                gs0LuPN7.v1apS(lRzXLP.l844Z(), "maskId");
                                gs0LuPN7.kYyJL6z("reverse", lRzXLP.HFMOOd6dn());
                                gs0LuPN7.kYyJL6z("perpendicular", lRzXLP.UgSSdblux());
                                gs0LuPN7.kYyJL6z("forceAlignment", lRzXLP.ezDzCv6());
                                gs0LuPN7.v1apS(Float.valueOf(lRzXLP.whjgU()), "firstMargin");
                                gs0LuPN7.v1apS(Float.valueOf(lRzXLP.ul9uLJUM()), "lastMargin");
                                gs0LuPN4.v1apS(gs0LuPN7, "pathOptions");
                            }
                            gs0LuPN4.v1apS(Je7HgT(((yNf4kkN) l844Z).LyrUgTu), "textAnimators");
                            vm8bbaTX(gs0LuPN4, (yNf4kkN) l844Z);
                        } else if (l844Z instanceof CHcog) {
                            gs0LuPN4.v1apS("ADJUSTMENT", "kind");
                            gs0LuPN4.kYyJL6z("affectsAllBelow", ((CHcog) l844Z).f6rOkeW);
                            owCtUf owctuf3 = new owCtUf();
                            Iterator it5 = ((CHcog) l844Z).whjgU.iterator();
                            while (it5.hasNext()) {
                                owctuf3.LyrUgTu((String) it5.next());
                            }
                            gs0LuPN4.v1apS(owctuf3, "targetLayerIds");
                        } else if (l844Z instanceof xnXlp) {
                            gs0LuPN4.v1apS("NULL", "kind");
                        } else if (l844Z instanceof p1HJVeMJ1) {
                            Gs0LuPN gs0LuPN8 = new Gs0LuPN();
                            gs0LuPN8.v1apS("LIGHT", "kind");
                            for (pqQzwqi3 pqqzwqi3 : Graphics_yhKfRoIU.ICM9sxe((p1HJVeMJ1) l844Z)) {
                                gs0LuPN8.v1apS(Float.valueOf(pqqzwqi3.whjgU), EffectDef_kpF3wsvz.efpUr(pqqzwqi3.f6rOkeW, "kind") ? "lightKind" : pqqzwqi3.f6rOkeW);
                            }
                            Iterator AAWjF6fH2 = gs0LuPN8.AAWjF6fH();
                            while (AAWjF6fH2.hasNext()) {
                                String str4 = (String) AAWjF6fH2.next();
                                gs0LuPN4.v1apS(gs0LuPN8.f6rOkeW(str4), str4);
                            }
                        } else if (l844Z instanceof Qcmk62) {
                            gs0LuPN4.v1apS("CAMERA", "kind");
                            gs0LuPN4.LjzdkTaiR("zoom", ((Qcmk62) l844Z).f6rOkeW);
                            String ezDzCv62 = ((Qcmk62) l844Z).ezDzCv6();
                            if (ezDzCv62 != null) {
                                gs0LuPN4.v1apS(ezDzCv62, "footage");
                            }
                            Gs0LuPN HyZdy = EffectDef_gFtJR2g0.HyZdy(((Qcmk62) l844Z).whjgU());
                            if (HyZdy != null) {
                                gs0LuPN4.v1apS(HyZdy, "dof");
                            }
                        } else if (l844Z instanceof FLGIkr) {
                            gs0LuPN4.v1apS("VIDEO", "kind");
                            gs0LuPN4.v1apS(((FLGIkr) l844Z).whjgU, "assetPath");
                            gs0LuPN4.rGxYDgGQl(((FLGIkr) l844Z).ezDzCv6, "originalWidth");
                            gs0LuPN4.rGxYDgGQl(((FLGIkr) l844Z).ul9uLJUM, "originalHeight");
                            gs0LuPN4.O6GpiiET(((FLGIkr) l844Z).whjgU(), "durationMs");
                            gs0LuPN4.O6GpiiET(((FLGIkr) l844Z).l844Z(), "startOffsetMs");
                            gs0LuPN4.O6GpiiET(((FLGIkr) l844Z).ezDzCv6(), "endOffsetMs");
                            if (((FLGIkr) l844Z).pCMOplmOO != null) {
                                gs0LuPN4.v1apS(((FLGIkr) l844Z).pCMOplmOO, "thumbnailPath");
                            }
                            nyPG7 ul9uLJUM3 = ((FLGIkr) l844Z).ul9uLJUM();
                            if (ul9uLJUM3 != null) {
                                gs0LuPN4.v1apS(EffectDef_SzY3wFc.rj2oTU(ul9uLJUM3), "stabilizer");
                            }
                            if (((FLGIkr) l844Z).AAWjF6fH != pbcfT.NONE) {
                                gs0LuPN4.v1apS(((FLGIkr) l844Z).AAWjF6fH.name(), "interpolation");
                            }
                        } else if (l844Z instanceof hXQHzPE1) {
                            gs0LuPN4.v1apS("AUDIO", "kind");
                            gs0LuPN4.v1apS(((hXQHzPE1) l844Z).whjgU(), "assetPath");
                            gs0LuPN4.O6GpiiET(((hXQHzPE1) l844Z).ezDzCv6(), "durationMs");
                            gs0LuPN4.v1apS(((hXQHzPE1) l844Z).l844Z(), "title");
                            gs0LuPN4.O6GpiiET(((hXQHzPE1) l844Z).ul9uLJUM(), "startOffsetMs");
                        } else {
                            if (!(l844Z instanceof WqvhZ9)) {
                                throw new FVZOGnye(3, (byte) 0);
                            }
                            gs0LuPN4.v1apS("GROUP", "kind");
                            owCtUf owctuf4 = new owCtUf();
                            Iterator it6 = ((WqvhZ9) l844Z).ul9uLJUM().iterator();
                            while (it6.hasNext()) {
                                owctuf4.LyrUgTu((String) it6.next());
                            }
                            gs0LuPN4.v1apS(owctuf4, "childIds");
                            Float whjgU2 = ((WqvhZ9) l844Z).whjgU();
                            if (whjgU2 != null) {
                                gs0LuPN4.v1apS(Float.valueOf(whjgU2.floatValue()), "anchorX");
                            }
                            Float ezDzCv63 = ((WqvhZ9) l844Z).ezDzCv6();
                            if (ezDzCv63 != null) {
                                gs0LuPN4.v1apS(Float.valueOf(ezDzCv63.floatValue()), "anchorY");
                            }
                            gs0LuPN4.kYyJL6z("collapse", ((WqvhZ9) l844Z).ul9uLJUM);
                            gs0LuPN4.kYyJL6z("cameraPassThrough", ((WqvhZ9) l844Z).ul9uLJUM);
                            S3jQSesO s3jQSesO = ((WqvhZ9) l844Z).l844Z;
                            if (s3jQSesO != null) {
                                gs0LuPN4.v1apS(PoseTrack_qaKvrPKX.QVd7WzeM(s3jQSesO), "scene");
                            }
                        }
                    }
                }
                gs0LuPN3.v1apS(gs0LuPN4, "content");
                if (wrzndvw.UgSSdblux() != null) {
                    gs0LuPN3.v1apS(wrzndvw.UgSSdblux(), "groupId");
                }
                Object obj = wrzndvw.QVd7WzeM;
                if (obj != null) {
                    gs0LuPN3.v1apS(obj, "parentId");
                }
                if (wrzndvw.ETXmI) {
                    gs0LuPN3.kYyJL6z("is3D", true);
                }
                if (wrzndvw.QVd7WzeM()) {
                    gs0LuPN3.kYyJL6z("positionSeparated", true);
                }
                if (wrzndvw.ul9uLJUM()) {
                    gs0LuPN3.kYyJL6z("clipToBelow", true);
                }
                Object ADIKda2 = wrzndvw.ADIKda();
                if (ADIKda2 != null) {
                    gs0LuPN3.v1apS(ADIKda2, "labelColor");
                }
                if (wrzndvw.yzolvGg()) {
                    gs0LuPN3.kYyJL6z("rotationSeparated", true);
                }
                if (!list.isEmpty()) {
                    gs0LuPN3.v1apS(rDKpR1(list), "masks");
                }
                ib3rYY ib3ryy = wrzndvw.K9OlLG;
                if (ib3ryy != null) {
                    gs0LuPN3.v1apS(IexGxNR(ib3ryy), "puppet");
                }
                eCD0vO1o ETXmI = wrzndvw.ETXmI();
                if (ETXmI != null) {
                    if (ETXmI.whjgU().isEmpty()) {
                        ETXmI = null;
                    }
                    if (ETXmI != null) {
                        gs0LuPN3.v1apS(vnhhF08tq(ETXmI), "rig");
                    }
                }
                FibivntCh pCMOplmOO = wrzndvw.pCMOplmOO();
                if (pCMOplmOO != null) {
                    FibivntCh fibivntCh = pCMOplmOO.whjgU() ? null : pCMOplmOO;
                    if (fibivntCh != null) {
                        gs0LuPN3.v1apS(kYyJL6z(fibivntCh), "keyforms");
                    }
                }
                sV0X9q wZgCypW = wrzndvw.wZgCypW();
                if (wZgCypW != null) {
                    gs0LuPN3.v1apS(EdgpIq(wZgCypW), "warp");
                }
                owCtUf owctuf5 = owctuf;
                owctuf5.LyrUgTu(gs0LuPN3);
                owctuf2 = owctuf5;
                map2 = map;
                it2 = it;
                str2 = str;
                gs0LuPN2 = gs0LuPN;
            }
            String str5 = str2;
            Map map3 = map2;
            Gs0LuPN gs0LuPN9 = gs0LuPN2;
            gs0LuPN9.v1apS(owctuf2, "layers");
            Map map4 = cIEeezFy.whjgU;
            Gs0LuPN gs0LuPN10 = new Gs0LuPN();
            for (Map.Entry entry : map4.entrySet()) {
                gs0LuPN10.v1apS(String.valueOf(((Integer) entry.getValue()).intValue()), (String) entry.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN10, "transformX");
            Map map5 = cIEeezFy.ezDzCv6;
            Gs0LuPN gs0LuPN11 = new Gs0LuPN();
            for (Map.Entry entry2 : map5.entrySet()) {
                gs0LuPN11.v1apS(String.valueOf(((Integer) entry2.getValue()).intValue()), (String) entry2.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN11, "transformY");
            Map map6 = cIEeezFy.ul9uLJUM;
            Gs0LuPN gs0LuPN12 = new Gs0LuPN();
            for (Map.Entry entry3 : map6.entrySet()) {
                gs0LuPN12.v1apS(String.valueOf(((Integer) entry3.getValue()).intValue()), (String) entry3.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN12, "scale");
            Map map7 = cIEeezFy.l844Z;
            Gs0LuPN gs0LuPN13 = new Gs0LuPN();
            for (Map.Entry entry4 : map7.entrySet()) {
                gs0LuPN13.v1apS(String.valueOf(((Integer) entry4.getValue()).intValue()), (String) entry4.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN13, "transformZ");
            Map map8 = cIEeezFy.UgSSdblux;
            Gs0LuPN gs0LuPN14 = new Gs0LuPN();
            for (Map.Entry entry5 : map8.entrySet()) {
                gs0LuPN14.v1apS(String.valueOf(((Integer) entry5.getValue()).intValue()), (String) entry5.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN14, "rotateX");
            Map map9 = cIEeezFy.HFMOOd6dn;
            Gs0LuPN gs0LuPN15 = new Gs0LuPN();
            for (Map.Entry entry6 : map9.entrySet()) {
                gs0LuPN15.v1apS(String.valueOf(((Integer) entry6.getValue()).intValue()), (String) entry6.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN15, "rotateY");
            Map map10 = cIEeezFy.pCMOplmOO;
            Gs0LuPN gs0LuPN16 = new Gs0LuPN();
            for (Map.Entry entry7 : map10.entrySet()) {
                gs0LuPN16.v1apS(String.valueOf(((Integer) entry7.getValue()).intValue()), (String) entry7.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN16, "scaleY");
            Map map11 = cIEeezFy.ADIKda;
            Gs0LuPN gs0LuPN17 = new Gs0LuPN();
            for (Map.Entry entry8 : map11.entrySet()) {
                gs0LuPN17.v1apS(String.valueOf(((Integer) entry8.getValue()).intValue()), (String) entry8.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN17, "rotate");
            Map map12 = cIEeezFy.AAWjF6fH;
            Gs0LuPN gs0LuPN18 = new Gs0LuPN();
            for (Map.Entry entry9 : map12.entrySet()) {
                gs0LuPN18.v1apS(String.valueOf(((Float) entry9.getValue()).floatValue()), (String) entry9.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN18, "anchorX");
            Map map13 = cIEeezFy.QVd7WzeM;
            Gs0LuPN gs0LuPN19 = new Gs0LuPN();
            for (Map.Entry entry10 : map13.entrySet()) {
                gs0LuPN19.v1apS(String.valueOf(((Float) entry10.getValue()).floatValue()), (String) entry10.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN19, "anchorY");
            Map map14 = cIEeezFy.ETXmI;
            Gs0LuPN gs0LuPN20 = new Gs0LuPN();
            for (Map.Entry entry11 : map14.entrySet()) {
                gs0LuPN20.v1apS(String.valueOf(((Float) entry11.getValue()).floatValue()), (String) entry11.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN20, str5);
            Map map15 = cIEeezFy.yzolvGg;
            Gs0LuPN gs0LuPN21 = new Gs0LuPN();
            for (Map.Entry entry12 : map15.entrySet()) {
                gs0LuPN21.v1apS(String.valueOf(((Boolean) entry12.getValue()).booleanValue()), (String) entry12.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN21, "visibility");
            Map map16 = cIEeezFy.LyrUgTu;
            Gs0LuPN gs0LuPN22 = new Gs0LuPN();
            for (Map.Entry entry13 : map16.entrySet()) {
                String str6 = (String) entry13.getKey();
                String str7 = (String) entry13.getValue();
                str7.getClass();
                gs0LuPN22.v1apS(str7, str6);
            }
            gs0LuPN9.v1apS(gs0LuPN22, "blendMode");
            Map map17 = cIEeezFy.wZgCypW;
            Gs0LuPN gs0LuPN23 = new Gs0LuPN();
            for (Map.Entry entry14 : map17.entrySet()) {
                gs0LuPN23.v1apS(String.valueOf(((Float) entry14.getValue()).floatValue()), (String) entry14.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN23, "blendOpacity");
            Map map18 = cIEeezFy.K9OlLG;
            Gs0LuPN gs0LuPN24 = new Gs0LuPN();
            for (Map.Entry entry15 : map18.entrySet()) {
                gs0LuPN24.v1apS(String.valueOf(((Float) entry15.getValue()).floatValue()), (String) entry15.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN24, "blendStrength");
            Map map19 = cIEeezFy.VqSO4Lt;
            Gs0LuPN gs0LuPN25 = new Gs0LuPN();
            for (Map.Entry entry16 : map19.entrySet()) {
                String str8 = (String) entry16.getKey();
                String str9 = (String) entry16.getValue();
                str9.getClass();
                gs0LuPN25.v1apS(str9, str8);
            }
            gs0LuPN9.v1apS(gs0LuPN25, "maskMode");
            Map map20 = cIEeezFy.qLct9R1Ik;
            Gs0LuPN gs0LuPN26 = new Gs0LuPN();
            for (Map.Entry entry17 : map20.entrySet()) {
                gs0LuPN26.v1apS(String.valueOf(((Boolean) entry17.getValue()).booleanValue()), (String) entry17.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN26, "motionBlur");
            gs0LuPN9.LjzdkTaiR("shutterAngle", cIEeezFy.rj2oTU);
            gs0LuPN9.O6GpiiET(cIEeezFy.rGxYDgGQl, "backgroundColor");
            gs0LuPN9.LjzdkTaiR("textPxPerUnit", 2.75d);
            owCtUf owctuf6 = new owCtUf();
            for (xG1gGP xg1ggp : cIEeezFy.O6GpiiET) {
                String str10 = xg1ggp.whjgU;
                long j = xg1ggp.f6rOkeW;
                if (FrFCZD.M2b6zB(str10)) {
                    owctuf6.f6rOkeW.add(Long.valueOf(j));
                } else {
                    Gs0LuPN gs0LuPN27 = new Gs0LuPN();
                    gs0LuPN27.O6GpiiET(j, "t");
                    gs0LuPN27.v1apS(xg1ggp.whjgU, "name");
                    owctuf6.LyrUgTu(gs0LuPN27);
                }
            }
            gs0LuPN9.v1apS(owctuf6, "markers");
            Map map21 = cIEeezFy.v1apS;
            Gs0LuPN gs0LuPN28 = new Gs0LuPN();
            for (Map.Entry entry18 : map21.entrySet()) {
                gs0LuPN28.v1apS(String.valueOf(((Float) entry18.getValue()).floatValue()), (String) entry18.getKey());
            }
            gs0LuPN9.v1apS(gs0LuPN28, "volume");
            gs0LuPN9.kYyJL6z("gridVisible", cIEeezFy.whjgU().f6rOkeW);
            if (!EffectDef_kpF3wsvz.efpUr(cIEeezFy.whjgU(), NCJVZmqK.f6rOkeW(NCJVZmqK.ADIKda, cIEeezFy.whjgU().f6rOkeW, 0, 0L, TimelineKeyframeEngine.ezDzCv6, false, false, TimelineKeyframeEngine.ezDzCv6, false, 254))) {
                Gs0LuPN gs0LuPN29 = new Gs0LuPN();
                gs0LuPN29.rGxYDgGQl(cIEeezFy.whjgU().ezDzCv6(), "divisions");
                gs0LuPN29.O6GpiiET(cIEeezFy.whjgU().whjgU(), "gridColor");
                gs0LuPN29.LjzdkTaiR("gridWidth", cIEeezFy.whjgU().ul9uLJUM());
                gs0LuPN29.kYyJL6z("thirds", cIEeezFy.whjgU().pCMOplmOO());
                gs0LuPN29.kYyJL6z("safe", cIEeezFy.whjgU().HFMOOd6dn());
                gs0LuPN29.LjzdkTaiR(str5, cIEeezFy.whjgU().UgSSdblux());
                if (!cIEeezFy.whjgU().l844Z()) {
                    gs0LuPN29.kYyJL6z("motionPath", false);
                }
                gs0LuPN9.v1apS(gs0LuPN29, "guides");
            }
            gs0LuPN9.v1apS(cIEeezFy.kYyJL6z, "previewQuality");
            gs0LuPN9.kYyJL6z("groupSpanGates", true);
            OymPr oymPr = hdYbi.wG8XtF;
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(oymPr, 10));
            Iterator it7 = oymPr.iterator();
            while (true) {
                BKDHLJ bkdhlj = (BKDHLJ) it7;
                if (!bkdhlj.hasNext()) {
                    break;
                }
                arrayList.add(((hdYbi) bkdhlj.next()).ADIKda);
            }
            Set<String> veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList);
            for (String str11 : veVFw0SX) {
                gs0LuPN9.v1apS(nccOKIk2y(cIEeezFy.ezDzCv6(str11)), str11);
            }
            Map map22 = cIEeezFy.u7AVZt5;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry19 : map22.entrySet()) {
                if (!veVFw0SX.contains((String) entry19.getKey())) {
                    linkedHashMap.put(entry19.getKey(), entry19.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                Gs0LuPN gs0LuPN30 = new Gs0LuPN();
                for (Map.Entry entry20 : linkedHashMap.entrySet()) {
                    gs0LuPN30.v1apS(nccOKIk2y((Map) entry20.getValue()), (String) entry20.getKey());
                }
                gs0LuPN9.v1apS(gs0LuPN30, "kfChannels");
            }
            Map map23 = cIEeezFy.nccOKIk2y;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry21 : map23.entrySet()) {
                if (!((Map) entry21.getValue()).isEmpty()) {
                    linkedHashMap2.put(entry21.getKey(), entry21.getValue());
                }
            }
            String str12 = "enabled";
            if (!linkedHashMap2.isEmpty()) {
                Gs0LuPN gs0LuPN31 = new Gs0LuPN();
                for (Map.Entry entry22 : linkedHashMap2.entrySet()) {
                    String str13 = (String) entry22.getKey();
                    Map map24 = (Map) entry22.getValue();
                    Gs0LuPN gs0LuPN32 = new Gs0LuPN();
                    for (Map.Entry entry23 : map24.entrySet()) {
                        String str14 = (String) entry23.getKey();
                        z55NQeg z55nqeg = (z55NQeg) entry23.getValue();
                        Gs0LuPN gs0LuPN33 = new Gs0LuPN();
                        gs0LuPN33.v1apS(z55nqeg.whjgU(), "source");
                        gs0LuPN33.kYyJL6z("enabled", z55nqeg.f6rOkeW());
                        gs0LuPN32.v1apS(gs0LuPN33, str14);
                    }
                    gs0LuPN31.v1apS(gs0LuPN32, str13);
                }
                gs0LuPN9.v1apS(gs0LuPN31, "expressions");
            }
            if (!map3.isEmpty()) {
                gs0LuPN9.v1apS(EffectDef_uz.rGxYDgGQl(map3), "cameraTracks");
            }
            Map map25 = cIEeezFy.efpUr;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry24 : map25.entrySet()) {
                if (!((List) entry24.getValue()).isEmpty()) {
                    linkedHashMap3.put(entry24.getKey(), entry24.getValue());
                }
            }
            if (!linkedHashMap3.isEmpty()) {
                Gs0LuPN gs0LuPN34 = new Gs0LuPN();
                for (Map.Entry entry25 : linkedHashMap3.entrySet()) {
                    String str15 = (String) entry25.getKey();
                    List list3 = (List) entry25.getValue();
                    owCtUf owctuf7 = new owCtUf();
                    Iterator it8 = list3.iterator();
                    while (it8.hasNext()) {
                        HyAptSK hyAptSK = (HyAptSK) it8.next();
                        Gs0LuPN gs0LuPN35 = new Gs0LuPN();
                        String ezDzCv64 = hyAptSK.ezDzCv6();
                        Map map26 = hyAptSK.l844Z;
                        gs0LuPN35.v1apS(ezDzCv64, "instanceId");
                        gs0LuPN35.v1apS(hyAptSK.HFMOOd6dn(), "specId");
                        String l844Z2 = hyAptSK.l844Z();
                        if (l844Z2 != null) {
                            gs0LuPN35.v1apS(l844Z2, "name");
                        }
                        gs0LuPN35.kYyJL6z(str12, hyAptSK.ezDzCv6);
                        Gs0LuPN gs0LuPN36 = new Gs0LuPN();
                        Iterator it9 = hyAptSK.ul9uLJUM.entrySet().iterator();
                        while (it9.hasNext()) {
                            gs0LuPN36.LjzdkTaiR((String) ((Map.Entry) it9.next()).getKey(), ((Number) r14.getValue()).floatValue());
                            it8 = it8;
                            str12 = str12;
                        }
                        String str16 = str12;
                        Iterator it10 = it8;
                        gs0LuPN35.v1apS(gs0LuPN36, "values");
                        if (!map26.isEmpty()) {
                            Gs0LuPN gs0LuPN37 = new Gs0LuPN();
                            for (Map.Entry entry26 : map26.entrySet()) {
                                gs0LuPN37.v1apS((String) entry26.getValue(), (String) entry26.getKey());
                            }
                            gs0LuPN35.v1apS(gs0LuPN37, "refs");
                        }
                        owctuf7.LyrUgTu(gs0LuPN35);
                        it8 = it10;
                        str12 = str16;
                    }
                    gs0LuPN34.v1apS(owctuf7, str15);
                    str12 = str12;
                }
                gs0LuPN9.v1apS(gs0LuPN34, "fx");
            }
            MotionBlurLayerManager.writeLayerShuttersToProjectJson(gs0LuPN9);
            LayerStyleManager.writeLayerStylesToProjectJson(gs0LuPN9);
            return gs0LuPN9.u7AVZt5();
        } catch (Exception e) {
            throw new IllegalStateException("Failed to encode project JSON", e);
        }
    }

    public static Map qLct9R1Ik(Gs0LuPN gs0LuPN) {
        if (gs0LuPN == null) {
            return LQieKsISC.ADIKda;
        }
        A62Q2y<String> nxY6Wnl = PXGrCl.nxY6Wnl(gs0LuPN.AAWjF6fH());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : nxY6Wnl) {
            Float YjE2wtb2 = HmzFimK.YjE2wtb2(gs0LuPN.pCMOplmOO(str));
            YjE2wtb2.getClass();
            linkedHashMap.put(str, YjE2wtb2);
        }
        return linkedHashMap;
    }

    public static owCtUf rDKpR1(List list) {
        owCtUf owctuf = new owCtUf();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l7wYZH l7wyzh = (l7wYZH) it.next();
            Gs0LuPN gs0LuPN = new Gs0LuPN();
            Object obj = l7wyzh.f6rOkeW;
            Map map = l7wyzh.HFMOOd6dn;
            gs0LuPN.v1apS(obj, "id");
            gs0LuPN.v1apS(l7wyzh.whjgU, "name");
            gs0LuPN.v1apS(l7wyzh.l844Z.name(), "mode");
            if (l7wyzh.UgSSdblux) {
                gs0LuPN.f6rOkeW.put("inverted", Boolean.TRUE);
            }
            gs0LuPN.v1apS(l7wyzh.ul9uLJUM.name(), "fillRule");
            gs0LuPN.v1apS(l844Z(l7wyzh.ezDzCv6), "contours");
            if (!map.isEmpty()) {
                Gs0LuPN gs0LuPN2 = new Gs0LuPN();
                Iterator it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    gs0LuPN2.LjzdkTaiR((String) ((Map.Entry) it2.next()).getKey(), ((Number) r5.getValue()).floatValue());
                }
                gs0LuPN.v1apS(gs0LuPN2, "params");
            }
            EXaioM eXaioM = l7wyzh.pCMOplmOO;
            if (eXaioM != null) {
                Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                Object obj2 = eXaioM.whjgU;
                if (obj2 != null) {
                    gs0LuPN3.v1apS(obj2, "mattes");
                }
                gs0LuPN3.LjzdkTaiR("edge", eXaioM.ezDzCv6);
                float f = eXaioM.ul9uLJUM;
                if (f != TimelineKeyframeEngine.ezDzCv6) {
                    gs0LuPN3.LjzdkTaiR("smoothing", f);
                }
                owCtUf owctuf2 = new owCtUf();
                for (uheUD uheud : eXaioM.f6rOkeW) {
                    Gs0LuPN gs0LuPN4 = new Gs0LuPN();
                    long j = uheud.f6rOkeW;
                    float[] fArr = uheud.l844Z;
                    float[] fArr2 = uheud.ul9uLJUM;
                    Long valueOf = Long.valueOf(j);
                    LinkedHashMap linkedHashMap = gs0LuPN4.f6rOkeW;
                    linkedHashMap.put("t", valueOf);
                    linkedHashMap.put("fg", Boolean.valueOf(uheud.whjgU));
                    gs0LuPN4.LjzdkTaiR("r", uheud.ezDzCv6);
                    owCtUf owctuf3 = new owCtUf();
                    int min = Math.min(fArr2.length, fArr.length);
                    for (int i = 0; i < min; i++) {
                        owctuf3.yzolvGg(fArr2[i]);
                        owctuf3.yzolvGg(fArr[i]);
                    }
                    gs0LuPN4.v1apS(owctuf3, "p");
                    owctuf2.LyrUgTu(gs0LuPN4);
                }
                gs0LuPN3.v1apS(owctuf2, "strokes");
                Long l = eXaioM.l844Z;
                if (l != null) {
                    gs0LuPN3.f6rOkeW.put("base", Long.valueOf(l.longValue()));
                }
                dihi0xo dihi0xoVar = eXaioM.UgSSdblux;
                if (dihi0xoVar != null) {
                    Gs0LuPN gs0LuPN5 = new Gs0LuPN();
                    long j2 = dihi0xoVar.f6rOkeW;
                    LinkedHashMap linkedHashMap2 = gs0LuPN5.f6rOkeW;
                    if (j2 != Long.MIN_VALUE) {
                        linkedHashMap2.put("from", Long.valueOf(j2));
                    }
                    long j3 = dihi0xoVar.whjgU;
                    if (j3 != Long.MAX_VALUE) {
                        linkedHashMap2.put("to", Long.valueOf(j3));
                    }
                    gs0LuPN3.v1apS(gs0LuPN5, "tracked");
                }
                gs0LuPN.v1apS(gs0LuPN3, "roto");
            }
            owctuf.LyrUgTu(gs0LuPN);
        }
        return owctuf;
    }

    public static Map rGxYDgGQl(Gs0LuPN gs0LuPN) {
        if (gs0LuPN == null) {
            return LQieKsISC.ADIKda;
        }
        A62Q2y<String> nxY6Wnl = PXGrCl.nxY6Wnl(gs0LuPN.AAWjF6fH());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : nxY6Wnl) {
            owCtUf l844Z = gs0LuPN.l844Z(str);
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, l844Z.f6rOkeW.size());
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
            Iterator it = rinpGNjq6.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (vga4y9fVar.QVd7WzeM) {
                    arrayList.add(u7AVZt5(l844Z.ul9uLJUM(vga4y9fVar.nextInt()), d24Zke.LINEAR, 0.0d));
                }
            }
            linkedHashMap.put(str, arrayList);
        }
        return linkedHashMap;
    }

    public static Map rj2oTU(Gs0LuPN gs0LuPN) {
        if (gs0LuPN == null) {
            return LQieKsISC.ADIKda;
        }
        A62Q2y<String> nxY6Wnl = PXGrCl.nxY6Wnl(gs0LuPN.AAWjF6fH());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : nxY6Wnl) {
            Integer wDcZsq = IfHYK.wDcZsq(10, gs0LuPN.pCMOplmOO(str));
            wDcZsq.getClass();
            linkedHashMap.put(str, wDcZsq);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AXn6vn2N u7AVZt5(Gs0LuPN gs0LuPN, d24Zke d24zke, double d) {
        Object qTFpCLH;
        List list;
        float f;
        Float valueOf;
        Float f2;
        Object qTFpCLH2;
        LGma1wH lGma1wH;
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        long HFMOOd6dn = linkedHashMap.containsKey("t") ? gs0LuPN.HFMOOd6dn("t") : gs0LuPN.VqSO4Lt(0L, "timeMs");
        float ezDzCv6 = (float) (linkedHashMap.containsKey("v") ? gs0LuPN.ezDzCv6("v") : gs0LuPN.ETXmI(ES6Iterator.VALUE_PROPERTY, d));
        try {
            qTFpCLH = d24Zke.valueOf(gs0LuPN.rj2oTU("i", gs0LuPN.rj2oTU("interpolation", d24zke.name())));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = d24zke;
        }
        d24Zke d24zke2 = (d24Zke) qTFpCLH;
        eN7m3vlA en7m3vla = new eN7m3vlA((float) gs0LuPN.ETXmI("eox", gs0LuPN.ETXmI("easeOutTx", 0.33000001311302185d)), (float) gs0LuPN.ETXmI("eoy", gs0LuPN.ETXmI("easeOutTy", 0.0d)));
        eN7m3vlA en7m3vla2 = new eN7m3vlA((float) gs0LuPN.ETXmI("eix", gs0LuPN.ETXmI("easeInTx", 0.6600000262260437d)), (float) gs0LuPN.ETXmI("eiy", gs0LuPN.ETXmI("easeInTy", 1.0d)));
        int yzolvGg = gs0LuPN.yzolvGg(gs0LuPN.yzolvGg(1, "easePower"), "ep");
        owCtUf LyrUgTu = gs0LuPN.LyrUgTu("g");
        List ul9uLJUM = LyrUgTu != null ? ul9uLJUM(LyrUgTu) : null;
        if (linkedHashMap.containsKey("si")) {
            list = ul9uLJUM;
            f = Float.MAX_VALUE;
            float ETXmI = (float) gs0LuPN.ETXmI("si", 0.0d);
            valueOf = Math.abs(ETXmI) <= Float.MAX_VALUE ? Float.valueOf(ETXmI) : null;
        } else {
            valueOf = null;
            list = ul9uLJUM;
            f = Float.MAX_VALUE;
        }
        if (linkedHashMap.containsKey("so")) {
            float ETXmI2 = (float) gs0LuPN.ETXmI("so", 0.0d);
            Float valueOf2 = Float.valueOf(ETXmI2);
            if (Math.abs(ETXmI2) <= f) {
                f2 = valueOf2;
                if (linkedHashMap.containsKey("pa")) {
                    lGma1wH = LGma1wH.l844Z;
                } else {
                    float ETXmI3 = (float) gs0LuPN.ETXmI("pa", 0.0d);
                    float ETXmI4 = (float) gs0LuPN.ETXmI("pb", 0.0d);
                    float ETXmI5 = (float) gs0LuPN.ETXmI("pc", 0.0d);
                    try {
                        qTFpCLH2 = jveii3.valueOf(gs0LuPN.rj2oTU("pm", "OUT"));
                    } catch (Throwable th2) {
                        qTFpCLH2 = new DataModel_QTFpCLH(th2);
                    }
                    Object obj = jveii3.OUT;
                    if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                        qTFpCLH2 = obj;
                    }
                    lGma1wH = new LGma1wH(ETXmI3, ETXmI4, ETXmI5, (jveii3) qTFpCLH2);
                }
                return new AXn6vn2N(null, HFMOOd6dn, ezDzCv6, d24zke2, en7m3vla2, en7m3vla, yzolvGg, lGma1wH, list, valueOf, f2, 1);
            }
        }
        f2 = null;
        if (linkedHashMap.containsKey("pa")) {
        }
        return new AXn6vn2N(null, HFMOOd6dn, ezDzCv6, d24zke2, en7m3vla2, en7m3vla, yzolvGg, lGma1wH, list, valueOf, f2, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x019a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List udFZ2CUi(owCtUf owctuf) {
        DataModel_eQlr9C eqlr9c;
        String str;
        iSrlW8ZYG isrlw8zyg;
        Object qTFpCLH;
        q6SFg92 q6sfg92;
        Gs0LuPN AAWjF6fH;
        iSrlW8ZYG isrlw8zyg2;
        float ETXmI;
        float ETXmI2;
        float ETXmI3;
        int yzolvGg;
        boolean QVd7WzeM;
        Object obj;
        vuVu21O4x vuvu21o4x;
        owCtUf owctuf2 = owctuf;
        DataModel_eQlr9C eqlr9c2 = f6rOkeW;
        String str2 = "";
        iSrlW8ZYG isrlw8zyg3 = iSrlW8ZYG.ADIKda;
        if (owctuf2 == null) {
            return isrlw8zyg3;
        }
        int i = 0;
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, owctuf2.f6rOkeW.size());
        ArrayList arrayList = new ArrayList();
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                return arrayList;
            }
            try {
                AAWjF6fH = owctuf2.AAWjF6fH(vga4y9fVar.nextInt());
            } catch (Throwable th) {
                th = th;
                eqlr9c = eqlr9c2;
            }
            if (AAWjF6fH != null) {
                String rj2oTU = AAWjF6fH.rj2oTU("id", str2);
                if (eqlr9c2.ul9uLJUM(rj2oTU)) {
                    owCtUf LyrUgTu = AAWjF6fH.LyrUgTu("pins");
                    String rj2oTU2 = AAWjF6fH.rj2oTU("name", str2);
                    if (rj2oTU2.length() == 0) {
                        rj2oTU2 = "Sway";
                    }
                    String str3 = rj2oTU2;
                    boolean QVd7WzeM2 = AAWjF6fH.QVd7WzeM("enabled", true);
                    if (LyrUgTu == null) {
                        isrlw8zyg2 = isrlw8zyg3;
                    } else {
                        yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(i, LyrUgTu.f6rOkeW.size());
                        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(rinpGNjq62, 10));
                        Iterator it2 = rinpGNjq62.iterator();
                        while (((vga4y9f) it2).QVd7WzeM) {
                            arrayList2.add(LyrUgTu.ETXmI(((vga4y9f) it2).nextInt(), str2));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size = arrayList2.size();
                        int i2 = i;
                        while (i2 < size) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            if (eqlr9c2.ul9uLJUM((String) obj2)) {
                                arrayList3.add(obj2);
                            }
                        }
                        isrlw8zyg2 = arrayList3;
                    }
                    float ETXmI4 = (float) AAWjF6fH.ETXmI("speed", 0.800000011920929d);
                    float ETXmI5 = (float) AAWjF6fH.ETXmI("angle", 20.0d);
                    eqlr9c = eqlr9c2;
                    try {
                        ETXmI = (float) AAWjF6fH.ETXmI("wave", 0.5d);
                        isrlw8zyg = isrlw8zyg3;
                        try {
                            ETXmI2 = (float) AAWjF6fH.ETXmI("falloff", 1.5d);
                            ETXmI3 = (float) AAWjF6fH.ETXmI("random", 0.0d);
                            yzolvGg = AAWjF6fH.yzolvGg(0, "seed");
                            QVd7WzeM = AAWjF6fH.QVd7WzeM("lockRoot", true);
                            nLPYAuHAS nlpyauhas = vuVu21O4x.Companion;
                            String rj2oTU3 = AAWjF6fH.rj2oTU("mode", str2);
                            nlpyauhas.getClass();
                            Iterator it3 = vuVu21O4x.f6rOkeW().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it3.next();
                                Iterator it4 = it3;
                                if (EffectDef_kpF3wsvz.efpUr(((vuVu21O4x) obj).name(), rj2oTU3)) {
                                    break;
                                }
                                it3 = it4;
                            }
                            vuvu21o4x = (vuVu21O4x) obj;
                            if (vuvu21o4x == null) {
                                vuvu21o4x = vuVu21O4x.WAVE;
                            }
                            str = str2;
                        } catch (Throwable th2) {
                            th = th2;
                            str = str2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str = str2;
                        isrlw8zyg = isrlw8zyg3;
                        qTFpCLH = new DataModel_QTFpCLH(th);
                        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
                        }
                        q6sfg92 = (q6SFg92) qTFpCLH;
                        if (q6sfg92 == null) {
                        }
                        owctuf2 = owctuf;
                        str2 = str;
                        isrlw8zyg3 = isrlw8zyg;
                        eqlr9c2 = eqlr9c;
                        i = 0;
                    }
                    try {
                        qTFpCLH = new q6SFg92(rj2oTU, str3, QVd7WzeM2, isrlw8zyg2, ETXmI4, ETXmI5, ETXmI, ETXmI2, ETXmI3, yzolvGg, QVd7WzeM, vuvu21o4x, (float) AAWjF6fH.ETXmI("stiffness", 45.0d), (float) AAWjF6fH.ETXmI("drag", 40.0d), (float) AAWjF6fH.ETXmI("gravity", 0.0d), (float) AAWjF6fH.ETXmI("wind", 0.0d));
                    } catch (Throwable th4) {
                        th = th4;
                        qTFpCLH = new DataModel_QTFpCLH(th);
                        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
                        }
                        q6sfg92 = (q6SFg92) qTFpCLH;
                        if (q6sfg92 == null) {
                        }
                        owctuf2 = owctuf;
                        str2 = str;
                        isrlw8zyg3 = isrlw8zyg;
                        eqlr9c2 = eqlr9c;
                        i = 0;
                    }
                    if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
                        qTFpCLH = null;
                    }
                    q6sfg92 = (q6SFg92) qTFpCLH;
                    if (q6sfg92 == null) {
                        arrayList.add(q6sfg92);
                    }
                    owctuf2 = owctuf;
                    str2 = str;
                    isrlw8zyg3 = isrlw8zyg;
                    eqlr9c2 = eqlr9c;
                    i = 0;
                }
            }
            eqlr9c = eqlr9c2;
            str = str2;
            isrlw8zyg = isrlw8zyg3;
            qTFpCLH = null;
            if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
            }
            q6sfg92 = (q6SFg92) qTFpCLH;
            if (q6sfg92 == null) {
            }
            owctuf2 = owctuf;
            str2 = str;
            isrlw8zyg3 = isrlw8zyg;
            eqlr9c2 = eqlr9c;
            i = 0;
        }
    }

    public static List ul9uLJUM(owCtUf owctuf) {
        Iterator it;
        float f;
        owCtUf owctuf2;
        int i;
        kyNQXH7st kynqxh7st;
        Gs0LuPN wZgCypW;
        owCtUf owctuf3 = owctuf;
        if (owctuf3 == null) {
            return iSrlW8ZYG.ADIKda;
        }
        int i2 = 0;
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, owctuf3.f6rOkeW.size());
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
        Iterator it2 = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it2;
            if (!vga4y9fVar.QVd7WzeM) {
                return arrayList;
            }
            Gs0LuPN ul9uLJUM = owctuf3.ul9uLJUM(vga4y9fVar.nextInt());
            owCtUf LyrUgTu = ul9uLJUM.LyrUgTu("v");
            int size = (LyrUgTu != null ? LyrUgTu.f6rOkeW.size() : i2) / 6;
            ArrayList arrayList2 = new ArrayList(size);
            int i3 = i2;
            while (i3 < size) {
                LyrUgTu.getClass();
                int i4 = i3 * 6;
                float whjgU2 = (float) LyrUgTu.whjgU(i4);
                float whjgU3 = (float) LyrUgTu.whjgU(i4 + 1);
                float whjgU4 = (float) LyrUgTu.whjgU(i4 + 2);
                float whjgU5 = (float) LyrUgTu.whjgU(i4 + 3);
                float whjgU6 = (float) LyrUgTu.whjgU(i4 + 4);
                ArrayList arrayList3 = arrayList;
                float whjgU7 = (float) LyrUgTu.whjgU(i4 + 5);
                Gs0LuPN wZgCypW2 = ul9uLJUM.wZgCypW("lk");
                if (wZgCypW2 == null || (wZgCypW = wZgCypW2.wZgCypW(String.valueOf(i3))) == null) {
                    it = it2;
                    f = whjgU7;
                    owctuf2 = LyrUgTu;
                    i = size;
                    kynqxh7st = null;
                } else {
                    it = it2;
                    f = whjgU7;
                    owctuf2 = LyrUgTu;
                    i = size;
                    kynqxh7st = new kyNQXH7st(wZgCypW.pCMOplmOO("t"), new WEjjVK((float) wZgCypW.ETXmI("a", 1.0d), (float) wZgCypW.ETXmI("Ads_b", 0.0d), (float) wZgCypW.ETXmI("c", 0.0d), (float) wZgCypW.ETXmI("d", 1.0d), (float) wZgCypW.ETXmI("x", 0.0d), (float) wZgCypW.ETXmI("y", 0.0d)));
                }
                arrayList2.add(new VlqFMIt(whjgU2, whjgU3, whjgU4, whjgU5, whjgU6, f, kynqxh7st));
                i3++;
                arrayList = arrayList3;
                it2 = it;
                LyrUgTu = owctuf2;
                size = i;
            }
            ArrayList arrayList4 = arrayList;
            arrayList4.add(new TIe1hOChq(arrayList2, ul9uLJUM.QVd7WzeM("closed", false)));
            arrayList = arrayList4;
            i2 = 0;
            it2 = it2;
            owctuf3 = owctuf;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (r0 == null) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fHqyRIS v1apS(Gs0LuPN gs0LuPN) {
        Map map;
        owCtUf LyrUgTu;
        if (gs0LuPN == null) {
            return fHqyRIS.AAWjF6fH;
        }
        Gs0LuPN wZgCypW = gs0LuPN.wZgCypW("pins");
        Map map2 = LQieKsISC.ADIKda;
        if (wZgCypW != null) {
            CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
            Iterator AAWjF6fH = wZgCypW.AAWjF6fH();
            while (AAWjF6fH.hasNext()) {
                String str = (String) AAWjF6fH.next();
                if (cg2ol92z7.VqSO4Lt < 512 && f6rOkeW.ul9uLJUM(str) && (LyrUgTu = wZgCypW.LyrUgTu(str)) != null) {
                    float pCMOplmOO = (float) LyrUgTu.pCMOplmOO(Double.NaN, 0);
                    float pCMOplmOO2 = (float) LyrUgTu.pCMOplmOO(Double.NaN, 1);
                    if (Math.abs(pCMOplmOO) <= Float.MAX_VALUE && Math.abs(pCMOplmOO2) <= Float.MAX_VALUE) {
                        cg2ol92z7.put(str, new yVubfW(pCMOplmOO, pCMOplmOO2));
                    }
                }
            }
            map = cg2ol92z7.whjgU();
        } else {
            map = map2;
        }
        List QVd7WzeM = QVd7WzeM(gs0LuPN.LyrUgTu("warp"));
        if (QVd7WzeM != null) {
            if (QVd7WzeM.size() > whjgU) {
                QVd7WzeM = null;
            }
        }
        QVd7WzeM = iSrlW8ZYG.ADIKda;
        List list = QVd7WzeM;
        Gs0LuPN wZgCypW2 = gs0LuPN.wZgCypW("fx");
        if (wZgCypW2 != null) {
            CG2OL92Z7 cg2ol92z72 = new CG2OL92Z7();
            Iterator AAWjF6fH2 = wZgCypW2.AAWjF6fH();
            while (AAWjF6fH2.hasNext()) {
                String str2 = (String) AAWjF6fH2.next();
                if (cg2ol92z72.VqSO4Lt < 256 && Timeline_t78RT.NypfFTf(str2) != null) {
                    float ETXmI = (float) wZgCypW2.ETXmI(str2, Double.NaN);
                    if (Math.abs(ETXmI) <= Float.MAX_VALUE && ETXmI != TimelineKeyframeEngine.ezDzCv6) {
                        cg2ol92z72.put(str2, Float.valueOf(ETXmI));
                    }
                }
            }
            map2 = cg2ol92z72.whjgU();
        }
        return new fHqyRIS(lfEweIeJ(TimelineKeyframeEngine.ezDzCv6, gs0LuPN, "dx"), lfEweIeJ(TimelineKeyframeEngine.ezDzCv6, gs0LuPN, "UI_dy"), lfEweIeJ(TimelineKeyframeEngine.ezDzCv6, gs0LuPN, "r"), lfEweIeJ(TimelineKeyframeEngine.ezDzCv6, gs0LuPN, "sx"), lfEweIeJ(TimelineKeyframeEngine.ezDzCv6, gs0LuPN, "sy"), lfEweIeJ(TimelineKeyframeEngine.ezDzCv6, gs0LuPN, "o"), map, list, map2);
    }

    public static void vm8bbaTX(Gs0LuPN gs0LuPN, yNf4kkN ynf4kkn) {
        dwPVNkpZ3 dwpvnkpz3 = ynf4kkn.VqSO4Lt;
        if (dwpvnkpz3 != dwPVNkpZ3.AS_TYPED) {
            gs0LuPN.v1apS(dwpvnkpz3.name(), "textCase");
        }
        L5V0TO3 l5v0to3 = ynf4kkn.qLct9R1Ik;
        if (l5v0to3 != null) {
            Gs0LuPN gs0LuPN2 = new Gs0LuPN();
            Boolean valueOf = Boolean.valueOf(l5v0to3.f6rOkeW);
            LinkedHashMap linkedHashMap = gs0LuPN2.f6rOkeW;
            linkedHashMap.put("enabled", valueOf);
            linkedHashMap.put("color", Long.valueOf(l5v0to3.whjgU));
            gs0LuPN2.v1apS(l5v0to3.ezDzCv6.name(), "mode");
            gs0LuPN2.v1apS(Float.valueOf(l5v0to3.ul9uLJUM), "padding");
            gs0LuPN2.v1apS(Float.valueOf(l5v0to3.l844Z), "cornerRadius");
            gs0LuPN.v1apS(gs0LuPN2, "background");
        }
        Zp39t zp39t = ynf4kkn.rj2oTU;
        if (zp39t != Zp39t.OUTSIDE) {
            gs0LuPN.v1apS(zp39t.name(), "strokePosition");
        }
        dJBiaVVI djbiavvi = ynf4kkn.rGxYDgGQl;
        if (djbiavvi != dJBiaVVI.ROUND) {
            gs0LuPN.v1apS(djbiavvi.name(), "strokeJoin");
        }
        lxsqNz lxsqnz = ynf4kkn.O6GpiiET;
        if (lxsqnz != null) {
            Gs0LuPN gs0LuPN3 = new Gs0LuPN();
            gs0LuPN3.v1apS(Float.valueOf(lxsqnz.f6rOkeW), "minHeight");
            gs0LuPN3.v1apS(lxsqnz.whjgU.name(), "verticalAlign");
            gs0LuPN.v1apS(gs0LuPN3, "paragraph");
        }
    }

    public static Gs0LuPN vnhhF08tq(eCD0vO1o ecd0vo1o) {
        Gs0LuPN gs0LuPN = new Gs0LuPN();
        owCtUf owctuf = new owCtUf();
        List<fGWhN> list = ecd0vo1o.f6rOkeW;
        List<Zk6Q0Gjpq> list2 = ecd0vo1o.whjgU;
        for (fGWhN fgwhn : list) {
            Gs0LuPN gs0LuPN2 = new Gs0LuPN();
            gs0LuPN2.v1apS(fgwhn.f6rOkeW, "id");
            gs0LuPN2.v1apS(fgwhn.whjgU, "name");
            gs0LuPN2.LjzdkTaiR("min", AAWjF6fH(fgwhn.ezDzCv6));
            gs0LuPN2.LjzdkTaiR("max", AAWjF6fH(fgwhn.ul9uLJUM));
            gs0LuPN2.LjzdkTaiR("base", AAWjF6fH(fgwhn.l844Z));
            bKEGyCLGE bkegyclge = fgwhn.UgSSdblux;
            if (bkegyclge != null) {
                Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                Long valueOf = Long.valueOf(bkegyclge.f6rOkeW);
                LinkedHashMap linkedHashMap = gs0LuPN3.f6rOkeW;
                linkedHashMap.put("interval", valueOf);
                gs0LuPN3.LjzdkTaiR("random", AAWjF6fH(bkegyclge.whjgU));
                linkedHashMap.put("close", Long.valueOf(bkegyclge.ezDzCv6));
                linkedHashMap.put("hold", Long.valueOf(bkegyclge.ul9uLJUM));
                linkedHashMap.put("open", Long.valueOf(bkegyclge.l844Z));
                gs0LuPN3.LjzdkTaiR("double", AAWjF6fH(bkegyclge.UgSSdblux));
                linkedHashMap.put("seed", Integer.valueOf(bkegyclge.HFMOOd6dn));
                Float f = bkegyclge.pCMOplmOO;
                if (f != null) {
                    gs0LuPN3.LjzdkTaiR("closed", AAWjF6fH(f.floatValue()));
                }
                Float f2 = bkegyclge.ADIKda;
                if (f2 != null) {
                    gs0LuPN3.LjzdkTaiR("opened", AAWjF6fH(f2.floatValue()));
                }
                gs0LuPN2.v1apS(gs0LuPN3, "blink");
            }
            d5WrvaYu d5wrvayu = fgwhn.HFMOOd6dn;
            if (d5wrvayu != null) {
                Gs0LuPN gs0LuPN4 = new Gs0LuPN();
                gs0LuPN4.v1apS(d5wrvayu.f6rOkeW, "source");
                gs0LuPN4.LjzdkTaiR("gain", AAWjF6fH(d5wrvayu.whjgU));
                gs0LuPN4.LjzdkTaiR("threshold", AAWjF6fH(d5wrvayu.ezDzCv6));
                Long valueOf2 = Long.valueOf(d5wrvayu.ul9uLJUM);
                LinkedHashMap linkedHashMap2 = gs0LuPN4.f6rOkeW;
                linkedHashMap2.put("attack", valueOf2);
                linkedHashMap2.put("release", Long.valueOf(d5wrvayu.l844Z));
                gs0LuPN4.LjzdkTaiR("detail", AAWjF6fH(d5wrvayu.UgSSdblux));
                Float f3 = d5wrvayu.HFMOOd6dn;
                if (f3 != null) {
                    gs0LuPN4.LjzdkTaiR("closed", AAWjF6fH(f3.floatValue()));
                }
                Float f4 = d5wrvayu.pCMOplmOO;
                if (f4 != null) {
                    gs0LuPN4.LjzdkTaiR("opened", AAWjF6fH(f4.floatValue()));
                }
                gs0LuPN2.v1apS(gs0LuPN4, "lip");
            }
            eLs9D els9d = fgwhn.pCMOplmOO;
            if (els9d != null) {
                Gs0LuPN gs0LuPN5 = new Gs0LuPN();
                if (!els9d.f6rOkeW) {
                    gs0LuPN5.f6rOkeW.put("enabled", Boolean.FALSE);
                }
                owCtUf owctuf2 = new owCtUf();
                for (eNP8ABdjK enp8abdjk : els9d.whjgU) {
                    Gs0LuPN gs0LuPN6 = new Gs0LuPN();
                    gs0LuPN6.v1apS(enp8abdjk.f6rOkeW.name(), "k");
                    String str = enp8abdjk.whjgU;
                    if (str != null) {
                        gs0LuPN6.v1apS(str, "p");
                    }
                    gs0LuPN6.LjzdkTaiR("w", AAWjF6fH(enp8abdjk.ezDzCv6));
                    owctuf2.LyrUgTu(gs0LuPN6);
                }
                gs0LuPN5.v1apS(owctuf2, "inputs");
                gs0LuPN5.LjzdkTaiR("len", AAWjF6fH(els9d.ezDzCv6));
                gs0LuPN5.LjzdkTaiR("damp", AAWjF6fH(els9d.ul9uLJUM));
                gs0LuPN5.LjzdkTaiR("str", AAWjF6fH(els9d.l844Z));
                gs0LuPN2.v1apS(gs0LuPN5, "phys");
            }
            owctuf.LyrUgTu(gs0LuPN2);
        }
        gs0LuPN.v1apS(owctuf, "params");
        if (!list2.isEmpty()) {
            owCtUf owctuf3 = new owCtUf();
            for (Zk6Q0Gjpq zk6Q0Gjpq : list2) {
                Gs0LuPN gs0LuPN7 = new Gs0LuPN();
                gs0LuPN7.v1apS(zk6Q0Gjpq.f6rOkeW, "id");
                gs0LuPN7.v1apS(zk6Q0Gjpq.whjgU, "x");
                gs0LuPN7.v1apS(zk6Q0Gjpq.ezDzCv6, "y");
                owctuf3.LyrUgTu(gs0LuPN7);
            }
            gs0LuPN.v1apS(owctuf3, "pads");
        }
        return gs0LuPN;
    }

    public static boolean w1oFEcp8(List list, boolean Ads_z) {
        if (list == null) {
            return false;
        }
        if (list.isEmpty()) {
            return Ads_z;
        }
        if (list.size() > 16) {
            return false;
        }
        int size = list.size();
        for (int i = 1; i < size; i++) {
            if (((Number) list.get(i)).floatValue() <= ((Number) list.get(i - 1)).floatValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0097 A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:3:0x0006, B:15:0x001e, B:17:0x0074, B:20:0x0091, B:22:0x0097, B:25:0x00ad), top: B:2:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d5WrvaYu wDcZsq(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        float f;
        Float f2;
        Float f3;
        try {
            String rj2oTU = gs0LuPN.rj2oTU("source", "");
            LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
            String str = rj2oTU.length() > 0 ? rj2oTU : null;
            if (str == null) {
                qTFpCLH = null;
            } else {
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(1.5f, gs0LuPN, "gain"), 0.1f, 5.0f);
                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(0.08f, gs0LuPN, "threshold"), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(gs0LuPN.VqSO4Lt(30L, "attack"), 0L, 10000L);
                long BeCsUfuE2 = EffectDef_p54LN8d.BeCsUfuE(gs0LuPN.VqSO4Lt(90L, "release"), 0L, 10000L);
                float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(lfEweIeJ(0.5f, gs0LuPN, "detail"), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                if (linkedHashMap.containsKey("closed")) {
                    f = Float.MAX_VALUE;
                    float ETXmI = (float) gs0LuPN.ETXmI("closed", Double.NaN);
                    f2 = Float.valueOf(ETXmI);
                    if (Math.abs(ETXmI) <= Float.MAX_VALUE) {
                        if (linkedHashMap.containsKey("opened")) {
                            float ETXmI2 = (float) gs0LuPN.ETXmI("opened", Double.NaN);
                            Float valueOf = Float.valueOf(ETXmI2);
                            if (Math.abs(ETXmI2) <= f) {
                                f3 = valueOf;
                                qTFpCLH = new d5WrvaYu(str, j8bBm6Bc, j8bBm6Bc2, BeCsUfuE, BeCsUfuE2, j8bBm6Bc3, f2, f3);
                            }
                        }
                        f3 = null;
                        qTFpCLH = new d5WrvaYu(str, j8bBm6Bc, j8bBm6Bc2, BeCsUfuE, BeCsUfuE2, j8bBm6Bc3, f2, f3);
                    }
                } else {
                    f = Float.MAX_VALUE;
                }
                f2 = null;
                if (linkedHashMap.containsKey("opened")) {
                }
                f3 = null;
                qTFpCLH = new d5WrvaYu(str, j8bBm6Bc, j8bBm6Bc2, BeCsUfuE, BeCsUfuE2, j8bBm6Bc3, f2, f3);
            }
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        return (d5WrvaYu) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }

    public static CG2OL92Z7 wG8XtF(Gs0LuPN gs0LuPN) {
        QardIN f6rOkeW2;
        CG2OL92Z7 cg2ol92z7 = new CG2OL92Z7();
        if (gs0LuPN != null) {
            YjE2wtb2(cg2ol92z7, gs0LuPN, "seed", ixQaRVkBD.SEL_RANDOM_SEED);
            YjE2wtb2(cg2ol92z7, gs0LuPN, "wigSeed", ixQaRVkBD.WIG_RANDOM_SEED);
            owCtUf LyrUgTu = gs0LuPN.LyrUgTu("selectors");
            if (LyrUgTu != null) {
                int size = LyrUgTu.f6rOkeW.size();
                for (int i = 0; i < size; i++) {
                    Gs0LuPN AAWjF6fH = LyrUgTu.AAWjF6fH(i);
                    if (AAWjF6fH != null && (f6rOkeW2 = f6rOkeW(AAWjF6fH)) != null) {
                        int i2 = f6rOkeW2.whjgU;
                        int i3 = jKA35bq4p.f6rOkeW[f6rOkeW2.f6rOkeW.ordinal()];
                        if (i3 == 1) {
                            YjE2wtb2(cg2ol92z7, AAWjF6fH, "randomSeed", (ixQaRVkBD) MediaCodec_L8WylxF6.wZgCypW(i2).K9OlLG);
                        } else if (i3 == 2) {
                            YjE2wtb2(cg2ol92z7, AAWjF6fH, "seed", (ixQaRVkBD) (i2 == 2 ? new Ads_VXsn68o(ixQaRVkBD.W2_MAX, ixQaRVkBD.W2_MIN, ixQaRVkBD.W2_RATE, ixQaRVkBD.W2_CORRELATION, ixQaRVkBD.W2_TEMPORAL_PHASE, ixQaRVkBD.W2_SPATIAL_PHASE, ixQaRVkBD.W2_RANDOM_SEED) : new Ads_VXsn68o(ixQaRVkBD.WIG_MAX, ixQaRVkBD.WIG_MIN, ixQaRVkBD.WIG_RATE, ixQaRVkBD.WIG_CORRELATION, ixQaRVkBD.WIG_TEMPORAL_PHASE, ixQaRVkBD.WIG_SPATIAL_PHASE, ixQaRVkBD.WIG_RANDOM_SEED)).wZgCypW);
                        } else if (i3 != 3) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                    }
                }
            }
        }
        return cg2ol92z7.whjgU();
    }

    public static Map wZgCypW(Gs0LuPN gs0LuPN) {
        if (gs0LuPN == null) {
            return LQieKsISC.ADIKda;
        }
        A62Q2y<String> nxY6Wnl = PXGrCl.nxY6Wnl(gs0LuPN.AAWjF6fH());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : nxY6Wnl) {
            linkedHashMap.put(str, Boolean.valueOf(gs0LuPN.pCMOplmOO(str).equals("true")));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v64, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r0v66, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static OfhZnUJa whjgU(Gs0LuPN gs0LuPN) {
        Set set;
        Object qTFpCLH;
        Object qTFpCLH2;
        Object qTFpCLH3;
        Object qTFpCLH4;
        Object qTFpCLH5;
        Object qTFpCLH6;
        Object qTFpCLH7;
        Object qTFpCLH8;
        QnTFb4O qnTFb4O;
        uWIsa4O uwisa4o;
        List list;
        List list2;
        Object qTFpCLH9;
        OfhZnUJa ofhZnUJa = new OfhZnUJa(131071, null);
        if (gs0LuPN == null) {
            return ofhZnUJa;
        }
        LinkedHashMap linkedHashMap = gs0LuPN.f6rOkeW;
        owCtUf LyrUgTu = gs0LuPN.LyrUgTu("props");
        if (LyrUgTu != null) {
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
            ArrayList arrayList = new ArrayList();
            Iterator it = rinpGNjq6.iterator();
            while (true) {
                vga4y9f vga4y9fVar = (vga4y9f) it;
                if (!vga4y9fVar.QVd7WzeM) {
                    break;
                }
                try {
                    qTFpCLH9 = WelpCxzvB.valueOf(LyrUgTu.l844Z(vga4y9fVar.nextInt()));
                } catch (Throwable th) {
                    qTFpCLH9 = new DataModel_QTFpCLH(th);
                }
                if (qTFpCLH9 instanceof DataModel_QTFpCLH) {
                    qTFpCLH9 = null;
                }
                WelpCxzvB welpCxzvB = (WelpCxzvB) qTFpCLH9;
                if (welpCxzvB != null) {
                    arrayList.add(welpCxzvB);
                }
            }
            set = BVWVeKmIb.veVFw0SX(arrayList);
        } else {
            set = ofhZnUJa.f6rOkeW;
        }
        Set set2 = set;
        boolean QVd7WzeM = gs0LuPN.QVd7WzeM("perChar3D", ofhZnUJa.whjgU);
        boolean containsKey = linkedHashMap.containsKey("trackingType");
        Object obj = ofhZnUJa.ezDzCv6;
        if (containsKey) {
            try {
                qTFpCLH = IjaeLF.valueOf(gs0LuPN.rj2oTU("trackingType", ""));
            } catch (Throwable th2) {
                qTFpCLH = new DataModel_QTFpCLH(th2);
            }
            if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
                obj = qTFpCLH;
            }
            obj = (Enum) obj;
        }
        IjaeLF ijaeLF = (IjaeLF) obj;
        boolean containsKey2 = linkedHashMap.containsKey("characterRange");
        Object obj2 = ofhZnUJa.ul9uLJUM;
        if (containsKey2) {
            try {
                qTFpCLH2 = U3IbN2i.valueOf(gs0LuPN.rj2oTU("characterRange", ""));
            } catch (Throwable th3) {
                qTFpCLH2 = new DataModel_QTFpCLH(th3);
            }
            if (!(qTFpCLH2 instanceof DataModel_QTFpCLH)) {
                obj2 = qTFpCLH2;
            }
            obj2 = (Enum) obj2;
        }
        U3IbN2i u3IbN2i = (U3IbN2i) obj2;
        boolean QVd7WzeM2 = gs0LuPN.QVd7WzeM("hasRange", ofhZnUJa.l844Z);
        boolean containsKey3 = linkedHashMap.containsKey("units");
        Object obj3 = ofhZnUJa.UgSSdblux;
        if (containsKey3) {
            try {
                qTFpCLH3 = shc8cS.valueOf(gs0LuPN.rj2oTU("units", ""));
            } catch (Throwable th4) {
                qTFpCLH3 = new DataModel_QTFpCLH(th4);
            }
            if (!(qTFpCLH3 instanceof DataModel_QTFpCLH)) {
                obj3 = qTFpCLH3;
            }
            obj3 = (Enum) obj3;
        }
        shc8cS shc8cs = (shc8cS) obj3;
        boolean containsKey4 = linkedHashMap.containsKey("basedOn");
        Object obj4 = ofhZnUJa.HFMOOd6dn;
        if (containsKey4) {
            try {
                qTFpCLH4 = YUcJTl.valueOf(gs0LuPN.rj2oTU("basedOn", ""));
            } catch (Throwable th5) {
                qTFpCLH4 = new DataModel_QTFpCLH(th5);
            }
            if (!(qTFpCLH4 instanceof DataModel_QTFpCLH)) {
                obj4 = qTFpCLH4;
            }
            obj4 = (Enum) obj4;
        }
        YUcJTl yUcJTl = (YUcJTl) obj4;
        boolean containsKey5 = linkedHashMap.containsKey("mode");
        Object obj5 = ofhZnUJa.pCMOplmOO;
        if (containsKey5) {
            try {
                qTFpCLH5 = uWIsa4O.valueOf(gs0LuPN.rj2oTU("mode", ""));
            } catch (Throwable th6) {
                qTFpCLH5 = new DataModel_QTFpCLH(th6);
            }
            if (!(qTFpCLH5 instanceof DataModel_QTFpCLH)) {
                obj5 = qTFpCLH5;
            }
            obj5 = (Enum) obj5;
        }
        uWIsa4O uwisa4o2 = (uWIsa4O) obj5;
        boolean containsKey6 = linkedHashMap.containsKey("shape");
        Object obj6 = ofhZnUJa.ADIKda;
        if (containsKey6) {
            try {
                qTFpCLH6 = QnTFb4O.valueOf(gs0LuPN.rj2oTU("shape", ""));
            } catch (Throwable th7) {
                qTFpCLH6 = new DataModel_QTFpCLH(th7);
            }
            if (!(qTFpCLH6 instanceof DataModel_QTFpCLH)) {
                obj6 = qTFpCLH6;
            }
            obj6 = (Enum) obj6;
        }
        QnTFb4O qnTFb4O2 = (QnTFb4O) obj6;
        boolean QVd7WzeM3 = gs0LuPN.QVd7WzeM("randomize", ofhZnUJa.AAWjF6fH);
        String rj2oTU = linkedHashMap.containsKey("amountExpr") ? gs0LuPN.rj2oTU("amountExpr", "") : ofhZnUJa.QVd7WzeM;
        boolean QVd7WzeM4 = gs0LuPN.QVd7WzeM("hasWiggly", ofhZnUJa.ETXmI);
        boolean containsKey7 = linkedHashMap.containsKey("wigMode");
        Object obj7 = ofhZnUJa.yzolvGg;
        if (containsKey7) {
            try {
                qTFpCLH7 = uWIsa4O.valueOf(gs0LuPN.rj2oTU("wigMode", ""));
            } catch (Throwable th8) {
                qTFpCLH7 = new DataModel_QTFpCLH(th8);
            }
            if (!(qTFpCLH7 instanceof DataModel_QTFpCLH)) {
                obj7 = qTFpCLH7;
            }
            obj7 = (Enum) obj7;
        }
        uWIsa4O uwisa4o3 = (uWIsa4O) obj7;
        boolean containsKey8 = linkedHashMap.containsKey("wigBasedOn");
        Object obj8 = ofhZnUJa.LyrUgTu;
        if (containsKey8) {
            try {
                qTFpCLH8 = YUcJTl.valueOf(gs0LuPN.rj2oTU("wigBasedOn", ""));
            } catch (Throwable th9) {
                qTFpCLH8 = new DataModel_QTFpCLH(th9);
            }
            if (!(qTFpCLH8 instanceof DataModel_QTFpCLH)) {
                obj8 = qTFpCLH8;
            }
            obj8 = (Enum) obj8;
        }
        YUcJTl yUcJTl2 = (YUcJTl) obj8;
        boolean QVd7WzeM5 = gs0LuPN.QVd7WzeM("lockDims", ofhZnUJa.wZgCypW);
        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("selectors");
        if (LyrUgTu2 != null) {
            yLL1s rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu2.f6rOkeW.size());
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = rinpGNjq62.iterator();
            qnTFb4O = qnTFb4O2;
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                Iterator it3 = it2;
                if (!vga4y9fVar2.QVd7WzeM) {
                    break;
                }
                Gs0LuPN AAWjF6fH = LyrUgTu2.AAWjF6fH(vga4y9fVar2.nextInt());
                QardIN f6rOkeW2 = AAWjF6fH != null ? f6rOkeW(AAWjF6fH) : null;
                if (f6rOkeW2 != null) {
                    arrayList2.add(f6rOkeW2);
                }
                it2 = it3;
            }
            HashSet hashSet = new HashSet();
            list = new ArrayList();
            int size = arrayList2.size();
            uwisa4o = uwisa4o3;
            int i = 0;
            while (i < size) {
                int i2 = size;
                Object obj9 = arrayList2.get(i);
                i++;
                ArrayList arrayList3 = arrayList2;
                if (hashSet.add(((QardIN) obj9).whjgU())) {
                    list.add(obj9);
                }
                size = i2;
                arrayList2 = arrayList3;
            }
        } else {
            qnTFb4O = qnTFb4O2;
            uwisa4o = uwisa4o3;
            list = ofhZnUJa.K9OlLG;
        }
        owCtUf LyrUgTu3 = gs0LuPN.LyrUgTu("order");
        if (LyrUgTu3 != null) {
            yLL1s rinpGNjq63 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu3.f6rOkeW.size());
            ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(rinpGNjq63, 10));
            Iterator it4 = rinpGNjq63.iterator();
            while (true) {
                vga4y9f vga4y9fVar3 = (vga4y9f) it4;
                if (!vga4y9fVar3.QVd7WzeM) {
                    break;
                }
                arrayList4.add(LyrUgTu3.ETXmI(vga4y9fVar3.nextInt(), ""));
            }
            list2 = new ArrayList();
            int size2 = arrayList4.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj10 = arrayList4.get(i3);
                i3++;
                if (MediaCodec_L8WylxF6.ADIKda((String) obj10) != null) {
                    list2.add(obj10);
                }
            }
        } else {
            list2 = ofhZnUJa.VqSO4Lt;
        }
        return new OfhZnUJa(set2, QVd7WzeM, ijaeLF, u3IbN2i, QVd7WzeM2, shc8cs, yUcJTl, uwisa4o2, qnTFb4O, QVd7WzeM3, rj2oTU, QVd7WzeM4, uwisa4o, yUcJTl2, QVd7WzeM5, list, list2);
    }

    public static p6aM5 yzolvGg(Gs0LuPN gs0LuPN) {
        Object qTFpCLH;
        if (gs0LuPN == null) {
            return null;
        }
        Object obj = wq66Q3m.LINEAR;
        obj.getClass();
        boolean QVd7WzeM = gs0LuPN.QVd7WzeM("enabled", true);
        try {
            qTFpCLH = wq66Q3m.valueOf(gs0LuPN.rj2oTU("type", ""));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
            obj = qTFpCLH;
        }
        return new p6aM5(QVd7WzeM, (wq66Q3m) obj, gs0LuPN.VqSO4Lt(4294967295L, "startColor"), gs0LuPN.VqSO4Lt(4278190080L, "endColor"), (float) gs0LuPN.ETXmI("angle", 0.0d), (float) gs0LuPN.ETXmI("cx", 50.0d), (float) gs0LuPN.ETXmI("cy", 50.0d), (float) gs0LuPN.ETXmI("start", 0.0d), (float) gs0LuPN.ETXmI("end", 100.0d));
    }
}
