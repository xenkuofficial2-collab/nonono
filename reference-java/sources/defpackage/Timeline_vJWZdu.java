package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class Timeline_vJWZdu {
    public final String AAWjF6fH;
    public final Float ADIKda;
    public final Float ETXmI;
    public final String HFMOOd6dn;
    public final Boolean QVd7WzeM;
    public final boolean UgSSdblux;
    public final Map ezDzCv6;
    public final wrznDVW f6rOkeW;
    public final List l844Z;
    public final Float pCMOplmOO;
    public final Map ul9uLJUM;
    public final Map whjgU;

    public Timeline_vJWZdu(wrznDVW wrzndvw, Map map, Map map2, Map map3, List list, boolean Ads_z, String str, Float f, Float f2, String str2, Boolean bool, Float f3) {
        wrzndvw.getClass();
        this.f6rOkeW = wrzndvw;
        this.whjgU = map;
        this.ezDzCv6 = map2;
        this.ul9uLJUM = map3;
        this.l844Z = list;
        this.UgSSdblux = Ads_z;
        this.HFMOOd6dn = str;
        this.pCMOplmOO = f;
        this.ADIKda = f2;
        this.AAWjF6fH = str2;
        this.QVd7WzeM = bool;
        this.ETXmI = f3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.util.Map] */
    public static Timeline_vJWZdu f6rOkeW(Timeline_vJWZdu vjwzdu, wrznDVW wrzndvw, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, ArrayList arrayList, int i) {
        if ((i & 1) != 0) {
            wrzndvw = vjwzdu.f6rOkeW;
        }
        wrznDVW wrzndvw2 = wrzndvw;
        Map map = vjwzdu.whjgU;
        LinkedHashMap linkedHashMap3 = (i & 4) != 0 ? vjwzdu.ezDzCv6 : linkedHashMap;
        LinkedHashMap linkedHashMap4 = (i & 8) != 0 ? vjwzdu.ul9uLJUM : linkedHashMap2;
        ArrayList arrayList2 = (i & 16) != 0 ? vjwzdu.l844Z : arrayList;
        boolean Ads_z = vjwzdu.UgSSdblux;
        String str = vjwzdu.HFMOOd6dn;
        Float f = vjwzdu.pCMOplmOO;
        Float f2 = vjwzdu.ADIKda;
        String str2 = vjwzdu.AAWjF6fH;
        Boolean bool = vjwzdu.QVd7WzeM;
        Float f3 = vjwzdu.ETXmI;
        vjwzdu.getClass();
        wrzndvw2.getClass();
        return new Timeline_vJWZdu(wrzndvw2, map, linkedHashMap3, linkedHashMap4, arrayList2, Ads_z, str, f, f2, str2, bool, f3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Timeline_vJWZdu)) {
            return false;
        }
        Timeline_vJWZdu vjwzdu = (Timeline_vJWZdu) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, vjwzdu.f6rOkeW) && this.whjgU.equals(vjwzdu.whjgU) && this.ezDzCv6.equals(vjwzdu.ezDzCv6) && this.ul9uLJUM.equals(vjwzdu.ul9uLJUM) && this.l844Z.equals(vjwzdu.l844Z) && this.UgSSdblux == vjwzdu.UgSSdblux && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, vjwzdu.HFMOOd6dn) && EffectDef_kpF3wsvz.efpUr(this.pCMOplmOO, vjwzdu.pCMOplmOO) && EffectDef_kpF3wsvz.efpUr(this.ADIKda, vjwzdu.ADIKda) && EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, vjwzdu.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(this.QVd7WzeM, vjwzdu.QVd7WzeM) && EffectDef_kpF3wsvz.efpUr(this.ETXmI, vjwzdu.ETXmI);
    }

    public final int hashCode() {
        int yzolvGg = cJndfciT.yzolvGg(x81uH1X.l844Z(cJndfciT.LyrUgTu(this.ul9uLJUM, cJndfciT.LyrUgTu(this.ezDzCv6, cJndfciT.LyrUgTu(this.whjgU, this.f6rOkeW.hashCode() * 31, 31), 31), 31), this.l844Z, 31), 31, this.UgSSdblux);
        String str = this.HFMOOd6dn;
        int hashCode = (yzolvGg + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.pCMOplmOO;
        int hashCode2 = (hashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.ADIKda;
        int hashCode3 = (hashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.AAWjF6fH;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.QVd7WzeM;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f3 = this.ETXmI;
        return hashCode5 + (f3 != null ? f3.hashCode() : 0);
    }

    public final String toString() {
        return "CopiedLayer(layer=" + this.f6rOkeW + ", transforms=" + this.whjgU + ", keyframes=" + this.ezDzCv6 + ", expressions=" + this.ul9uLJUM + ", effects=" + this.l844Z + ", visible=" + this.UgSSdblux + ", blendMode=" + this.HFMOOd6dn + ", blendOpacity=" + this.pCMOplmOO + ", blendStrength=" + this.ADIKda + ", maskMode=" + this.AAWjF6fH + ", motionBlur=" + this.QVd7WzeM + ", volume=" + this.ETXmI + ")";
    }
}
