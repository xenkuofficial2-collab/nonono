package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class m6o74 {
    public static final List f6rOkeW;

    static {
        oXd3UsLWG oxd3uslwg = new oXd3UsLWG(new eN7m3vlA(0.33f, TimelineKeyframeEngine.ezDzCv6), new eN7m3vlA(0.66f, 1.0f), 1);
        oXd3UsLWG oxd3uslwg2 = new oXd3UsLWG(new eN7m3vlA(0.42f, TimelineKeyframeEngine.ezDzCv6), new eN7m3vlA(1.0f, 1.0f), 1);
        oXd3UsLWG oxd3uslwg3 = new oXd3UsLWG(new eN7m3vlA(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6), new eN7m3vlA(0.58f, 1.0f), 1);
        oXd3UsLWG oxd3uslwg4 = new oXd3UsLWG(new eN7m3vlA(0.34f, 1.56f), new eN7m3vlA(0.64f, 1.0f), 1);
        oXd3UsLWG oxd3uslwg5 = new oXd3UsLWG(new eN7m3vlA(0.36f, TimelineKeyframeEngine.ezDzCv6), new eN7m3vlA(0.66f, -0.56f), 1);
        d24Zke d24zke = d24Zke.ELASTIC;
        IUa3s0Q0v iUa3s0Q0v = new IUa3s0Q0v(d24zke, new LGma1wH(0.25f, 2.0f, (jveii3) null, 12));
        IUa3s0Q0v iUa3s0Q0v2 = new IUa3s0Q0v(d24zke, new LGma1wH(0.4f, 3.0f, (jveii3) null, 12));
        IUa3s0Q0v iUa3s0Q0v3 = new IUa3s0Q0v(d24zke, new LGma1wH(0.6f, 5.0f, (jveii3) null, 12));
        jveii3 jveii3Var = jveii3.IN_OUT;
        IUa3s0Q0v iUa3s0Q0v4 = new IUa3s0Q0v(d24zke, new LGma1wH(0.4f, 3.0f, jveii3Var, 4));
        d24Zke d24zke2 = d24Zke.BOUNCE;
        IUa3s0Q0v iUa3s0Q0v5 = new IUa3s0Q0v(d24zke2, new LGma1wH(2.0f, 0.4f, (jveii3) null, 12));
        IUa3s0Q0v iUa3s0Q0v6 = new IUa3s0Q0v(d24zke2, new LGma1wH(3.0f, 0.5f, (jveii3) null, 12));
        IUa3s0Q0v iUa3s0Q0v7 = new IUa3s0Q0v(d24zke2, new LGma1wH(5.0f, 0.6f, (jveii3) null, 12));
        IUa3s0Q0v iUa3s0Q0v8 = new IUa3s0Q0v(d24zke2, new LGma1wH(3.0f, 1.0f, (jveii3) null, 12));
        IUa3s0Q0v iUa3s0Q0v9 = new IUa3s0Q0v(d24zke2, new LGma1wH(3.0f, 0.5f, jveii3Var, 4));
        d24Zke d24zke3 = d24Zke.OSCILLATE;
        IUa3s0Q0v iUa3s0Q0v10 = new IUa3s0Q0v(d24zke3, new LGma1wH(1.0f, 2.0f, (jveii3) null, 12));
        IUa3s0Q0v iUa3s0Q0v11 = new IUa3s0Q0v(d24zke3, new LGma1wH(1.0f, 3.0f, (jveii3) null, 12));
        IUa3s0Q0v iUa3s0Q0v12 = new IUa3s0Q0v(d24zke3, new LGma1wH(1.0f, 5.0f, (jveii3) null, 12));
        d24Zke d24zke4 = d24Zke.STEPS;
        f6rOkeW = oq9Xze3p.w1oFEcp8(oxd3uslwg, oxd3uslwg2, oxd3uslwg3, oxd3uslwg4, oxd3uslwg5, iUa3s0Q0v, iUa3s0Q0v2, iUa3s0Q0v3, iUa3s0Q0v4, iUa3s0Q0v5, iUa3s0Q0v6, iUa3s0Q0v7, iUa3s0Q0v8, iUa3s0Q0v9, iUa3s0Q0v10, iUa3s0Q0v11, iUa3s0Q0v12, new IUa3s0Q0v(d24zke4, new LGma1wH(3.0f, TimelineKeyframeEngine.ezDzCv6, (jveii3) null, 14)), new IUa3s0Q0v(d24zke4, new LGma1wH(6.0f, TimelineKeyframeEngine.ezDzCv6, (jveii3) null, 14)), new IUa3s0Q0v(d24zke4, new LGma1wH(12.0f, TimelineKeyframeEngine.ezDzCv6, (jveii3) null, 14)));
    }

    public static List ezDzCv6(Context context, jpJVk jpjvk) {
        context.getClass();
        jpjvk.getClass();
        return iSrlW8ZYG.ADIKda;
    }

    public static jpJVk f6rOkeW(Gs0LuPN gs0LuPN) {
        Object obj;
        Object qTFpCLH;
        String rj2oTU = gs0LuPN.rj2oTU("type", "");
        if (rj2oTU.equals("bezier")) {
            return new oXd3UsLWG(new eN7m3vlA((float) gs0LuPN.ETXmI("p1x", Double.NaN), (float) gs0LuPN.ETXmI("p1y", Double.NaN)), new eN7m3vlA((float) gs0LuPN.ETXmI("p2x", Double.NaN), (float) gs0LuPN.ETXmI("p2y", Double.NaN)), gs0LuPN.yzolvGg(1, "pw"));
        }
        Iterator it = pZuL4W.f6rOkeW.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String lowerCase = ((d24Zke) obj).name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase.equals(rj2oTU)) {
                break;
            }
        }
        d24Zke d24zke = (d24Zke) obj;
        if (d24zke == null) {
            return null;
        }
        try {
            qTFpCLH = jveii3.valueOf(gs0LuPN.rj2oTU("m", "OUT"));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        Object obj2 = jveii3.OUT;
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = obj2;
        }
        return new IUa3s0Q0v(d24zke, pZuL4W.l844Z(d24zke, new LGma1wH((float) gs0LuPN.ETXmI("a", 0.0d), (float) gs0LuPN.ETXmI("Ads_b", 0.0d), (float) gs0LuPN.ETXmI("c", 0.0d), (jveii3) qTFpCLH)));
    }

    public static void l844Z(Context context, String str, List list) {
        Gs0LuPN gs0LuPN;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jpJVk jpjvk = (jpJVk) it.next();
            jpjvk.getClass();
            if (jpjvk instanceof oXd3UsLWG) {
                gs0LuPN = new Gs0LuPN();
                gs0LuPN.v1apS("bezier", "type");
                oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk;
                eN7m3vlA en7m3vla = oxd3uslwg.ezDzCv6;
                eN7m3vlA en7m3vla2 = oxd3uslwg.whjgU;
                gs0LuPN.LjzdkTaiR("p1x", en7m3vla2.f6rOkeW);
                gs0LuPN.LjzdkTaiR("p1y", en7m3vla2.whjgU);
                gs0LuPN.LjzdkTaiR("p2x", en7m3vla.f6rOkeW);
                gs0LuPN.LjzdkTaiR("p2y", en7m3vla.whjgU);
                int i = oxd3uslwg.ul9uLJUM;
                if (i > 1) {
                    gs0LuPN.f6rOkeW.put("pw", Integer.valueOf(i));
                }
            } else {
                if (!(jpjvk instanceof IUa3s0Q0v)) {
                    Analytics_hLre3N.ADIKda();
                    return;
                }
                gs0LuPN = new Gs0LuPN();
                IUa3s0Q0v iUa3s0Q0v = (IUa3s0Q0v) jpjvk;
                LGma1wH lGma1wH = iUa3s0Q0v.ezDzCv6;
                String lowerCase = iUa3s0Q0v.whjgU.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                gs0LuPN.v1apS(lowerCase, "type");
                gs0LuPN.LjzdkTaiR("a", lGma1wH.f6rOkeW);
                gs0LuPN.LjzdkTaiR("Ads_b", lGma1wH.whjgU);
                gs0LuPN.LjzdkTaiR("c", lGma1wH.ezDzCv6);
                gs0LuPN.v1apS(lGma1wH.ul9uLJUM.name(), "m");
            }
            arrayList.add(gs0LuPN);
        }
        WorkMgr_ODfsaj udFZ2CUi = EffectDef_merbN6e.udFZ2CUi(context, "moveit_easing_presets");
        GLRender_lv1 lv1Var = new GLRender_lv1(0);
        taJn3pNC3 tajn3pnc3 = taJn3pNC3.ADIKda;
        lv1Var.efpUr(tajn3pnc3, "[");
        Iterator it2 = arrayList.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            lv1Var.BeCsUfuE(it2.next());
        }
        lv1Var.AAWjF6fH(tajn3pnc3, taJn3pNC3.AAWjF6fH, "]");
        udFZ2CUi.wZgCypW(str, lv1Var.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:13:0x0029, B:15:0x003d, B:16:0x0055, B:18:0x005c, B:20:0x0065, B:23:0x006c, B:24:0x0072, B:26:0x0076, B:28:0x007c, B:31:0x0086, B:44:0x008a, B:45:0x00b5), top: B:12:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:13:0x0029, B:15:0x003d, B:16:0x0055, B:18:0x005c, B:20:0x0065, B:23:0x006c, B:24:0x0072, B:26:0x0076, B:28:0x007c, B:31:0x0086, B:44:0x008a, B:45:0x00b5), top: B:12:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* JADX WARN: Type inference failed for: r0v3, types: [DataModel_QTFpCLH] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List ul9uLJUM(Context context, String str) {
        ?? qTFpCLH;
        ArrayList arrayList;
        Object ul9uLJUM;
        Object obj;
        jpJVk f6rOkeW2;
        if ("recent".equals(str)) {
            return iSrlW8ZYG.ADIKda;
        }
        String string = ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "moveit_easing_presets").AAWjF6fH).getString(str, null);
        if (string == null) {
            string = "";
        }
        boolean M2b6zB = FrFCZD.M2b6zB(string);
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        if (M2b6zB) {
            return isrlw8zyg;
        }
        try {
            arrayList = new ArrayList();
            ul9uLJUM = new K6fzuJ(2, string, false).ul9uLJUM();
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (!(ul9uLJUM instanceof owCtUf)) {
            throw new GWv0u("Value " + ul9uLJUM + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM.getClass()).f6rOkeW() + " cannot be converted to JSONArray", 6);
        }
        arrayList.addAll(((owCtUf) ul9uLJUM).f6rOkeW);
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, arrayList.size());
        qTFpCLH = new ArrayList();
        Iterator it = rinpGNjq6.iterator();
        while (((vga4y9f) it).QVd7WzeM) {
            int nextInt = ((vga4y9f) it).nextInt();
            if (nextInt >= 0 && nextInt < arrayList.size()) {
                obj = arrayList.get(nextInt);
                Gs0LuPN gs0LuPN = !(obj instanceof Gs0LuPN) ? (Gs0LuPN) obj : null;
                f6rOkeW2 = gs0LuPN == null ? f6rOkeW(gs0LuPN) : null;
                if (f6rOkeW2 == null) {
                    qTFpCLH.add(f6rOkeW2);
                }
            }
            obj = null;
            if (!(obj instanceof Gs0LuPN)) {
            }
            if (gs0LuPN == null) {
            }
            if (f6rOkeW2 == null) {
            }
        }
        if (!(qTFpCLH instanceof DataModel_QTFpCLH)) {
            isrlw8zyg = qTFpCLH;
        }
        return isrlw8zyg;
    }

    public static boolean whjgU(jpJVk jpjvk) {
        jpjvk.getClass();
        List<jpJVk> list = f6rOkeW;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (jpJVk jpjvk2 : list) {
            UWR1GYI6 uwr1gyi6 = jpJVk.f6rOkeW;
            if (jpjvk2.f6rOkeW(jpjvk)) {
                return true;
            }
        }
        return false;
    }
}
