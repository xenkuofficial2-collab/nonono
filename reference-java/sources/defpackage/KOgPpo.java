package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class KOgPpo {
    public final String HFMOOd6dn;
    public final String UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final long l844Z;
    public final XhCyHgS5Z pCMOplmOO;
    public final List ul9uLJUM;
    public final String whjgU;

    public KOgPpo(String str, String str2, String str3, List list, long j, String str4, String str5, XhCyHgS5Z xhCyHgS5Z) {
        str2.getClass();
        str3.getClass();
        list.getClass();
        str4.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = list;
        this.l844Z = j;
        this.UgSSdblux = str4;
        this.HFMOOd6dn = str5;
        this.pCMOplmOO = xhCyHgS5Z;
    }

    public final void AAWjF6fH(String str) {
        this.pCMOplmOO.invoke(ADIKda(str).getKey());
    }

    public final DzgBfVgY ADIKda(String str) {
        for (DzgBfVgY dzgBfVgY : this.ul9uLJUM) {
            Object key = dzgBfVgY.getKey();
            String str2 = this.whjgU;
            StringBuilder VqSO4Lt = v9PYFr2V.VqSO4Lt(str2, str, "fx:", str2, ":");
            VqSO4Lt.append(str);
            if (EffectDef_kpF3wsvz.efpUr(key, VqSO4Lt.toString())) {
                return dzgBfVgY;
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
        return null;
    }

    public final LinkedHashMap ETXmI() {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("mode", "anchorX", "anchorY", "positionX", "positionY");
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(w1oFEcp8, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj : w1oFEcp8) {
            linkedHashMap.put(obj, Float.valueOf(yzolvGg((String) obj)));
        }
        return linkedHashMap;
    }

    public final void HFMOOd6dn(long j, String str) {
        DataModel_yluye yluyeVar;
        str.getClass();
        int hashCode = str.hashCode();
        if (hashCode != -1364013995) {
            if (hashCode != 102970646) {
                if (hashCode != 49) {
                    if (hashCode != 50 || !str.equals("2")) {
                        return;
                    } else {
                        yluyeVar = new DataModel_yluye("x2", "y2");
                    }
                } else if (!str.equals("1")) {
                    return;
                } else {
                    yluyeVar = new DataModel_yluye("x1", "y1");
                }
            } else if (!str.equals("light")) {
                return;
            } else {
                yluyeVar = new DataModel_yluye("lightX", "lightY");
            }
        } else if (!str.equals("center")) {
            return;
        } else {
            yluyeVar = new DataModel_yluye("centerX", "centerY");
        }
        String str2 = (String) yluyeVar.ADIKda;
        String str3 = (String) yluyeVar.AAWjF6fH;
        QVd7WzeM(str2, Float.intBitsToFloat((int) (j >> 32)) - 0.5f);
        QVd7WzeM(str3, Float.intBitsToFloat((int) (j & 4294967295L)) - 0.5f);
    }

    public final Float LyrUgTu(String str) {
        Object obj;
        uPO8W l844Z;
        Iterator it = this.ul9uLJUM.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Object key = ((DzgBfVgY) obj).getKey();
            String str2 = this.whjgU;
            if (EffectDef_kpF3wsvz.efpUr(key, x81uH1X.yzolvGg(str2, "fx:", str2, ":", str))) {
                break;
            }
        }
        DzgBfVgY dzgBfVgY = (DzgBfVgY) obj;
        if (dzgBfVgY == null || (l844Z = ul9uLJUM().l844Z(str)) == null) {
            return null;
        }
        return Float.valueOf(l844Z.whjgU(dzgBfVgY.ETXmI(this.l844Z)));
    }

    public final void QVd7WzeM(String str, float f) {
        str.getClass();
        uPO8W l844Z = ul9uLJUM().l844Z(str);
        l844Z.getClass();
        DzgBfVgY ADIKda = ADIKda(str);
        int round = Math.round(EffectDef_p54LN8d.j8bBm6Bc(f, l844Z.ul9uLJUM, l844Z.l844Z) * l844Z.UgSSdblux);
        long j = this.l844Z;
        if (round != ADIKda.ETXmI(j)) {
            ADIKda.f6rOkeW(round, j);
        }
    }

    public final boolean UgSSdblux() {
        return EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, "spot_exposure");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KOgPpo) {
            KOgPpo kOgPpo = (KOgPpo) obj;
            return this.f6rOkeW.equals(kOgPpo.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, kOgPpo.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, kOgPpo.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, kOgPpo.ul9uLJUM) && this.l844Z == kOgPpo.l844Z && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, kOgPpo.UgSSdblux) && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, kOgPpo.HFMOOd6dn) && this.pCMOplmOO == kOgPpo.pCMOplmOO;
        }
        return false;
    }

    public final String ezDzCv6() {
        return this.f6rOkeW;
    }

    public final boolean f6rOkeW() {
        String str = this.ezDzCv6;
        return EffectDef_kpF3wsvz.efpUr(str, "transform") || EffectDef_kpF3wsvz.efpUr(str, "point_control") || EffectDef_kpF3wsvz.efpUr(str, "repeater_proximity") || EffectDef_kpF3wsvz.efpUr(str, "wave_warp");
    }

    public final int hashCode() {
        int ETXmI = cJndfciT.ETXmI(x81uH1X.UgSSdblux(this.l844Z, x81uH1X.l844Z(cJndfciT.ETXmI(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31, this.ezDzCv6), this.ul9uLJUM, 31), 31), 31, this.UgSSdblux);
        String str = this.HFMOOd6dn;
        return this.pCMOplmOO.hashCode() + ((ETXmI + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final boolean l844Z() {
        return EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, "lens_flare");
    }

    public final long pCMOplmOO() {
        float yzolvGg = yzolvGg("pointX");
        float yzolvGg2 = yzolvGg("pointY");
        return (Float.floatToRawIntBits(yzolvGg) << 32) | (Float.floatToRawIntBits(yzolvGg2) & 4294967295L);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ExposureEditSession(layerId=", this.f6rOkeW, ", instanceId=", this.whjgU, ", specId=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", props=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", timeMs=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", label=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(", followLayerId=");
        kYyJL6z.append(this.HFMOOd6dn);
        kYyJL6z.append(", onSelect=");
        kYyJL6z.append(this.pCMOplmOO);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }

    public final ObpsH ul9uLJUM() {
        if (l844Z()) {
            return sLWuc.ADIKda;
        }
        List list = EffectDef_X5eGk7w.f6rOkeW;
        ObpsH whjgU = EffectDef_X5eGk7w.whjgU(this.ezDzCv6);
        if (whjgU != null) {
            return whjgU;
        }
        Analytics_hLre3N.wZgCypW("Required value was null.");
        return null;
    }

    public final String whjgU() {
        return this.HFMOOd6dn;
    }

    public final float yzolvGg(String str) {
        str.getClass();
        uPO8W l844Z = ul9uLJUM().l844Z(str);
        l844Z.getClass();
        return l844Z.whjgU(ADIKda(str).ETXmI(this.l844Z));
    }
}
