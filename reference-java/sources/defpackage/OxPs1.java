package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class OxPs1 {
    public static final Set f6rOkeW = MediaCodec_L8WylxF6.v1apS(rMiNPd.NULL, rMiNPd.ADJUSTMENT, rMiNPd.CAMERA, rMiNPd.LIGHT, rMiNPd.AUDIO);

    public static ArrayList ezDzCv6(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HyAptSK hyAptSK = (HyAptSK) it.next();
                JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
                if (JmgJQgjg.HFMOOd6dn(hyAptSK.whjgU)) {
                    return EffectShapeDefinitions.wZgCypW(list);
                }
            }
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(IVy471p.ETXmI);
        }
        return arrayList;
    }

    public static DataModel_yluye f6rOkeW(wrznDVW wrzndvw) {
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        if (wrzndvw == null) {
            return new DataModel_yluye(valueOf, valueOf);
        }
        k2Ltq f6rOkeW2 = wrzndvw.f6rOkeW();
        return new DataModel_yluye(Float.valueOf(f6rOkeW2.whjgU()), Float.valueOf(f6rOkeW2.f6rOkeW()));
    }

    public static String l844Z(String str, List list) {
        int AAWjF6fH;
        str.getClass();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it.next()).f6rOkeW, str)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return str;
        }
        JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
        return (JmgJQgjg.ADIKda(((HyAptSK) list.get(i)).whjgU) && (AAWjF6fH = EffectShapeDefinitions.AAWjF6fH(list, i)) >= 0) ? ((HyAptSK) list.get(AAWjF6fH)).f6rOkeW : str;
    }

    public static int ul9uLJUM(String str, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it.next()).f6rOkeW, str)) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            JmgJQgjg jmgJQgjg = JmgJQgjg.f6rOkeW;
            if (JmgJQgjg.pCMOplmOO(((HyAptSK) list.get(i)).whjgU) && ((HyAptSK) list.get(i)).ezDzCv6) {
                ArrayList wZgCypW = EffectShapeDefinitions.wZgCypW(list);
                int i2 = i + 1;
                int size = list.size();
                int i3 = i2;
                while (i2 < size && wZgCypW.get(i2) != IVy471p.ADIKda) {
                    if (wZgCypW.get(i2) == IVy471p.AAWjF6fH) {
                        i3 = i2 + 1;
                    }
                    i2++;
                }
                return i3;
            }
        }
        return -1;
    }

    public static boolean whjgU(String str, List list) {
        list.getClass();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) it.next()).f6rOkeW, str)) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            HyAptSK hyAptSK = (HyAptSK) list.get(i);
            if (EffectDef_kpF3wsvz.efpUr(hyAptSK.whjgU, "repeater_proximity") && hyAptSK.ezDzCv6 && EffectShapeDefinitions.wZgCypW(list).get(i) == IVy471p.AAWjF6fH) {
                return true;
            }
        }
        return false;
    }
}
