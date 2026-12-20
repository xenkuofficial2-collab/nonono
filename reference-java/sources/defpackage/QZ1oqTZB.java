package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class QZ1oqTZB {
    public static final H2ruV f6rOkeW = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
    public static final Set whjgU = MediaCodec_L8WylxF6.v1apS(WewPgth.ADIKda, WewPgth.AAWjF6fH, WewPgth.yzolvGg);

    public static PoseTrack_oXtxfp9 AAWjF6fH(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        Map map = guo9vfan.rGxYDgGQl;
        List list = guo9vfan.u7AVZt5;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ziZyFV zizyfv = (ziZyFV) obj;
            if (zizyfv.yzolvGg > TimelineKeyframeEngine.ezDzCv6 && whjgU.contains(zizyfv.ezDzCv6)) {
                arrayList.add(obj);
            }
        }
        return new PoseTrack_oXtxfp9(arrayList, map);
    }

    public static PZx69Wt ADIKda(String str) {
        str.getClass();
        return str.equals("weight") ? new PZx69Wt(TimelineKeyframeEngine.ezDzCv6, 100.0f) : str.startsWith("stick.") ? new PZx69Wt(-100.0f, 100.0f) : str.startsWith("rot.") ? new PZx69Wt(-720.0f, 720.0f) : new PZx69Wt(-1000000.0f, 1000000.0f);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ziZyFV ETXmI(ziZyFV zizyfv, String str, float f) {
        ziZyFV zizyfv2;
        int hashCode;
        str.getClass();
        float floatValue = ((Number) EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf(f), ADIKda(str))).floatValue();
        switch (str.hashCode()) {
            case -1890254182:
                zizyfv2 = zizyfv;
                if (str.equals("stick.x")) {
                    return ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, null, floatValue, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 261119);
                }
                String RB9Whqf = FrFCZD.RB9Whqf(str, '.', str);
                hashCode = RB9Whqf.hashCode();
                if (hashCode == 111188) {
                    if (hashCode != 113111) {
                        if (hashCode == 3446712 && RB9Whqf.equals("pole")) {
                            return ziZyFV.f6rOkeW(zizyfv2, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, null, yzolvGg(floatValue, zizyfv2.ADIKda, FrFCZD.Jtx7w0m(str, '.', str)), null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 261887);
                        }
                    } else if (RB9Whqf.equals("rot")) {
                        return ziZyFV.f6rOkeW(zizyfv2, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, yzolvGg(floatValue, zizyfv2.AAWjF6fH, FrFCZD.Jtx7w0m(str, '.', str)), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 261631);
                    }
                } else if (RB9Whqf.equals("pos")) {
                    return ziZyFV.f6rOkeW(zizyfv2, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, yzolvGg(floatValue, zizyfv2.pCMOplmOO, FrFCZD.Jtx7w0m(str, '.', str)), null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 262015);
                }
                Analytics_hLre3N.wZgCypW(str);
                return null;
            case -1890254181:
                if (str.equals("stick.y")) {
                    return ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, null, TimelineKeyframeEngine.ezDzCv6, floatValue, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 260095);
                }
                zizyfv2 = zizyfv;
                String RB9Whqf2 = FrFCZD.RB9Whqf(str, '.', str);
                hashCode = RB9Whqf2.hashCode();
                if (hashCode == 111188) {
                }
                Analytics_hLre3N.wZgCypW(str);
                return null;
            case -791592328:
                if (str.equals("weight")) {
                    return ziZyFV.f6rOkeW(zizyfv, null, null, null, null, 0, TimelineKeyframeEngine.ezDzCv6, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, floatValue, false, null, null, null, false, 258047);
                }
                zizyfv2 = zizyfv;
                String RB9Whqf22 = FrFCZD.RB9Whqf(str, '.', str);
                hashCode = RB9Whqf22.hashCode();
                if (hashCode == 111188) {
                }
                Analytics_hLre3N.wZgCypW(str);
                return null;
            default:
                zizyfv2 = zizyfv;
                String RB9Whqf222 = FrFCZD.RB9Whqf(str, '.', str);
                hashCode = RB9Whqf222.hashCode();
                if (hashCode == 111188) {
                }
                Analytics_hLre3N.wZgCypW(str);
                return null;
        }
    }

    public static ArrayList HFMOOd6dn(WewPgth wewPgth) {
        wewPgth.getClass();
        List l844Z = l844Z(wewPgth);
        ArrayList arrayList = new ArrayList();
        Iterator it = l844Z.iterator();
        while (it.hasNext()) {
            kD6XDyk.rinpGNjq6(ul9uLJUM((String) it.next()), arrayList);
        }
        return arrayList;
    }

    public static boolean QVd7WzeM(String str) {
        int i;
        str.getClass();
        int length = str.length();
        if (1 <= length && length < 17) {
            for (0; i < str.length(); i + 1) {
                char charAt = str.charAt(i);
                i = (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) ? i + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public static final void UgSSdblux(HashSet hashSet, LinkedHashMap linkedHashMap, String str, float f) {
        if (str == null || !hashSet.contains(str)) {
            return;
        }
        Float f2 = (Float) linkedHashMap.get(str);
        linkedHashMap.put(str, Float.valueOf(((Number) EffectDef_p54LN8d.DeqBrqJkz(Float.valueOf(f), ADIKda("stick.x"))).floatValue() + (f2 != null ? f2.floatValue() : TimelineKeyframeEngine.ezDzCv6)));
    }

    public static Ixl3hV35m ezDzCv6(WewPgth wewPgth) {
        wewPgth.getClass();
        int ordinal = wewPgth.ordinal();
        if (ordinal == 0) {
            return Ixl3hV35m.ETXmI;
        }
        Ixl3hV35m ixl3hV35m = Ixl3hV35m.AAWjF6fH;
        if (ordinal == 1) {
            return ixl3hV35m;
        }
        if (ordinal == 2) {
            return Ixl3hV35m.ADIKda;
        }
        if (ordinal == 3) {
            return ixl3hV35m;
        }
        if (ordinal == 4) {
            return Ixl3hV35m.QVd7WzeM;
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float f6rOkeW(ziZyFV zizyfv, String str) {
        H2ruV h2ruV;
        zizyfv.getClass();
        switch (str.hashCode()) {
            case -1890254182:
                if (str.equals("stick.x")) {
                    return zizyfv.QVd7WzeM;
                }
                break;
            case -1890254181:
                if (str.equals("stick.y")) {
                    return zizyfv.ETXmI;
                }
                break;
            case -791592328:
                if (str.equals("weight")) {
                    return zizyfv.yzolvGg;
                }
                break;
        }
        String RB9Whqf = FrFCZD.RB9Whqf(str, '.', str);
        int hashCode = RB9Whqf.hashCode();
        if (hashCode == 111188) {
            if (RB9Whqf.equals("pos")) {
                h2ruV = zizyfv.pCMOplmOO;
                String Jtx7w0m = FrFCZD.Jtx7w0m(str, '.', str);
                if (Jtx7w0m.equals("x")) {
                }
            }
            Analytics_hLre3N.wZgCypW(str);
            return TimelineKeyframeEngine.ezDzCv6;
        }
        if (hashCode == 113111) {
            if (RB9Whqf.equals("rot")) {
                h2ruV = zizyfv.AAWjF6fH;
                String Jtx7w0m2 = FrFCZD.Jtx7w0m(str, '.', str);
                if (Jtx7w0m2.equals("x")) {
                }
            }
            Analytics_hLre3N.wZgCypW(str);
            return TimelineKeyframeEngine.ezDzCv6;
        }
        if (hashCode == 3446712 && RB9Whqf.equals("pole")) {
            h2ruV = zizyfv.ADIKda;
            String Jtx7w0m22 = FrFCZD.Jtx7w0m(str, '.', str);
            return Jtx7w0m22.equals("x") ? h2ruV.f6rOkeW : Jtx7w0m22.equals("y") ? h2ruV.whjgU : h2ruV.ezDzCv6;
        }
        Analytics_hLre3N.wZgCypW(str);
        return TimelineKeyframeEngine.ezDzCv6;
    }

    public static List l844Z(WewPgth wewPgth) {
        wewPgth.getClass();
        int ordinal = wewPgth.ordinal();
        if (ordinal == 0) {
            return oq9Xze3p.w1oFEcp8("pos", "weight");
        }
        if (ordinal == 1) {
            return oq9Xze3p.w1oFEcp8("pos", "pole", "weight");
        }
        if (ordinal == 2) {
            return oq9Xze3p.w1oFEcp8("rot", "weight");
        }
        if (ordinal == 3) {
            return Timeline_xc1.LjzdkTaiR("stick");
        }
        if (ordinal == 4) {
            return oq9Xze3p.w1oFEcp8("pos", "weight");
        }
        Analytics_hLre3N.ADIKda();
        return null;
    }

    public static DataModel_yluye pCMOplmOO(String str) {
        str.getClass();
        if (!str.startsWith("handle:")) {
            return null;
        }
        String IlzY9q = FrFCZD.IlzY9q(str, "handle:");
        String RB9Whqf = FrFCZD.RB9Whqf(IlzY9q, ':', "");
        String Jtx7w0m = FrFCZD.Jtx7w0m(IlzY9q, ':', "");
        if (!QVd7WzeM(RB9Whqf) || Jtx7w0m.length() == 0 || FrFCZD.EdgpIq(Jtx7w0m, ':')) {
            return null;
        }
        if (!Jtx7w0m.equals("weight") && !oq9Xze3p.w1oFEcp8("pos", "pole", "rot", "stick").contains(Jtx7w0m)) {
            List w1oFEcp8 = oq9Xze3p.w1oFEcp8("pos", "pole", "rot", "stick");
            if (w1oFEcp8.isEmpty()) {
                return null;
            }
            Iterator it = w1oFEcp8.iterator();
            while (it.hasNext()) {
                if (ul9uLJUM((String) it.next()).contains(Jtx7w0m)) {
                }
            }
            return null;
        }
        return new DataModel_yluye(RB9Whqf, Jtx7w0m);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        r0 = new java.util.ArrayList(3);
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (r2 >= 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0045, code lost:
    
        r0.add(UI_r6 + "." + "xyz".charAt(r2));
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (UI_r6.equals("rot") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (UI_r6.equals("pos") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (UI_r6.equals("pole") == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List ul9uLJUM(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -791592328:
                if (str.equals("weight")) {
                    return Timeline_xc1.LjzdkTaiR("weight");
                }
                return iSrlW8ZYG.ADIKda;
            case 111188:
                break;
            case 113111:
                break;
            case 3446712:
                break;
            case 109764752:
                if (str.equals("stick")) {
                    return oq9Xze3p.w1oFEcp8("stick.x", "stick.y");
                }
                return iSrlW8ZYG.ADIKda;
            default:
                return iSrlW8ZYG.ADIKda;
        }
    }

    public static String whjgU(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (QVd7WzeM(str) && !FrFCZD.EdgpIq(str2, ':') && !FrFCZD.M2b6zB(str2)) {
            return H6OWkXZ5h.rj2oTU("handle:", str, ":", str2);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static final H2ruV yzolvGg(float f, H2ruV h2ruV, String str) {
        return str.equals("x") ? H2ruV.f6rOkeW(h2ruV, f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6) : str.equals("y") ? H2ruV.f6rOkeW(h2ruV, TimelineKeyframeEngine.ezDzCv6, f, TimelineKeyframeEngine.ezDzCv6, 5) : H2ruV.f6rOkeW(h2ruV, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, 3);
    }
}
