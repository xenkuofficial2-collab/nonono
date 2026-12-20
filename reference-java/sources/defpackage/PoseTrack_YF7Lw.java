package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class PoseTrack_YF7Lw {
    public final List UgSSdblux;
    public final float ezDzCv6;
    public final String f6rOkeW;
    public final float l844Z;
    public final float ul9uLJUM;
    public final String whjgU;

    /* JADX WARN: Removed duplicated region for block: B:96:0x017f A[EDGE_INSN: B:96:0x017f->B:114:0x017f BREAK  A[LOOP:1: B:46:0x0095->B:77:0x0095, LOOP_LABEL: LOOP:1: B:46:0x0095->B:77:0x0095], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[LOOP:3: B:81:0x00d3->B:97:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PoseTrack_YF7Lw(String str, String str2, float f, float f2, float f3, List list) {
        boolean Ads_z;
        boolean z2;
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = f;
        this.ul9uLJUM = f2;
        this.l844Z = f3;
        this.UgSSdblux = list;
        int length = str.length();
        if (1 <= length && length < 17) {
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) {
                }
            }
            Ads_z = true;
            if (Ads_z || FrFCZD.M2b6zB(str2) || str2.length() > 80) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                throw null;
            }
            if (Math.abs(f) > Float.MAX_VALUE || Math.abs(f2) > Float.MAX_VALUE || f > TimelineKeyframeEngine.ezDzCv6 || f2 < TimelineKeyframeEngine.ezDzCv6 || f2 <= f || Math.abs(f3) > Float.MAX_VALUE) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                throw null;
            }
            if (list.size() <= 16) {
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    loop1: while (it.hasNext()) {
                        PoseTrack_Xt3f2 xt3f2 = (PoseTrack_Xt3f2) it.next();
                        float f4 = xt3f2.f6rOkeW;
                        Map map = xt3f2.whjgU;
                        if (Math.abs(f4) > Float.MAX_VALUE || xt3f2.f6rOkeW == TimelineKeyframeEngine.ezDzCv6 || map.size() > 1024) {
                            break;
                        }
                        Set<String> keySet = map.keySet();
                        if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                            for (String str3 : keySet) {
                                str3.getClass();
                                if (str3.length() > 0) {
                                    for (int i2 = 0; i2 < str3.length(); i2++) {
                                        if (Character.isDigit(str3.charAt(i2))) {
                                        }
                                    }
                                    z2 = true;
                                    if (z2) {
                                        break loop1;
                                    }
                                }
                                z2 = false;
                                if (z2) {
                                }
                            }
                        }
                        Collection<H2ruV> values = map.values();
                        if (!(values instanceof Collection) || !values.isEmpty()) {
                            for (H2ruV h2ruV : values) {
                                if (Math.abs(h2ruV.f6rOkeW) > Float.MAX_VALUE || Math.abs(h2ruV.whjgU) > Float.MAX_VALUE || Math.abs(h2ruV.ezDzCv6) > Float.MAX_VALUE) {
                                    break loop1;
                                }
                            }
                        }
                    }
                }
                List list2 = this.UgSSdblux;
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Float.valueOf(((PoseTrack_Xt3f2) it2.next()).f6rOkeW));
                }
                if (BVWVeKmIb.bZnQgG(arrayList).size() == this.UgSSdblux.size()) {
                    return;
                }
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            throw null;
        }
        Ads_z = false;
        if (Ads_z) {
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        throw null;
    }

    public static PoseTrack_YF7Lw f6rOkeW(PoseTrack_YF7Lw yF7Lw, String str, String str2, float f, float f2, float f3, List list, int i) {
        if ((i & 1) != 0) {
            str = yF7Lw.f6rOkeW;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            str2 = yF7Lw.whjgU;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            f = yF7Lw.ezDzCv6;
        }
        float f4 = f;
        if ((i & 8) != 0) {
            f2 = yF7Lw.ul9uLJUM;
        }
        float f5 = f2;
        if ((i & 16) != 0) {
            f3 = yF7Lw.l844Z;
        }
        float f6 = f3;
        if ((i & 32) != 0) {
            list = yF7Lw.UgSSdblux;
        }
        List list2 = list;
        str3.getClass();
        str4.getClass();
        list2.getClass();
        return new PoseTrack_YF7Lw(str3, str4, f4, f5, f6, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoseTrack_YF7Lw)) {
            return false;
        }
        PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, yF7Lw.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, yF7Lw.whjgU) && Float.compare(this.ezDzCv6, yF7Lw.ezDzCv6) == 0 && Float.compare(this.ul9uLJUM, yF7Lw.ul9uLJUM) == 0 && Float.compare(this.l844Z, yF7Lw.l844Z) == 0 && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, yF7Lw.UgSSdblux);
    }

    public final int hashCode() {
        return this.UgSSdblux.hashCode() + lwH0w.whjgU(this.l844Z, lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ModelPoseControl(id=", this.f6rOkeW, ", name=", this.whjgU, ", min=");
        H6OWkXZ5h.wG8XtF(kYyJL6z, this.ezDzCv6, ", max=", this.ul9uLJUM, ", base=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(", points=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
