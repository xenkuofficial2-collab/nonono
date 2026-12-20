package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class PoseTrack_pMMw90wy {
    public final PoseTrack_p9iBoa4Xc UgSSdblux;
    public final Map ezDzCv6;
    public final oc864eBag f6rOkeW;
    public final Set l844Z;
    public final Set ul9uLJUM;
    public final ArrayList whjgU;

    public PoseTrack_pMMw90wy(oc864eBag oc864ebag, ArrayList arrayList, LinkedHashMap linkedHashMap, LinkedHashSet linkedHashSet, Set set, PoseTrack_p9iBoa4Xc p9iboa4xc, int i) {
        Map map = (i & 4) != 0 ? LQieKsISC.ADIKda : linkedHashMap;
        Set set2 = (i & 8) != 0 ? u3kuG.ADIKda : linkedHashSet;
        p9iboa4xc = (i & 32) != 0 ? new PoseTrack_p9iBoa4Xc() : p9iboa4xc;
        p9iboa4xc.getClass();
        this.f6rOkeW = oc864ebag;
        this.whjgU = arrayList;
        this.ezDzCv6 = map;
        this.ul9uLJUM = set2;
        this.l844Z = set;
        this.UgSSdblux = p9iboa4xc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseTrack_pMMw90wy)) {
            return false;
        }
        PoseTrack_pMMw90wy pmmw90wy = (PoseTrack_pMMw90wy) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, pmmw90wy.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, pmmw90wy.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, pmmw90wy.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, pmmw90wy.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, pmmw90wy.l844Z) && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, pmmw90wy.UgSSdblux);
    }

    public final Set f6rOkeW() {
        return this.ul9uLJUM;
    }

    public final int hashCode() {
        return this.UgSSdblux.hashCode() + ((this.l844Z.hashCode() + ((this.ul9uLJUM.hashCode() + cJndfciT.LyrUgTu(this.ezDzCv6, (this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31)) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ParsedModel(mesh=" + this.f6rOkeW + ", materials=" + this.whjgU + ", images=" + this.ezDzCv6 + ", dependencies=" + this.ul9uLJUM + ", warnings=" + this.l844Z + ", pose=" + this.UgSSdblux + ")";
    }

    public final oc864eBag whjgU() {
        return this.f6rOkeW;
    }
}
