package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class y7TgmE {
    public Object ezDzCv6;
    public long f6rOkeW;
    public Object whjgU;

    public y7TgmE(int i) {
        switch (i) {
            case 3:
                this.f6rOkeW = 0L;
                this.whjgU = g8.f6rOkeW;
                this.ezDzCv6 = null;
                break;
            default:
                this.whjgU = new yhE6U();
                this.ezDzCv6 = new yhE6U();
                break;
        }
    }

    public void ezDzCv6() {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.ezDzCv6;
        Collection values = linkedHashMap.values();
        values.getClass();
        Iterator it = values.iterator();
        while (it.hasNext()) {
            ((s2M3Pjp) it.next()).f6rOkeW.whjgU();
        }
        linkedHashMap.clear();
    }

    public void f6rOkeW(long j, long j2) {
        ((yhE6U) this.whjgU).f6rOkeW(j, Float.intBitsToFloat((int) (j2 >> 32)));
        ((yhE6U) this.ezDzCv6).f6rOkeW(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public ot l844Z() {
        Object obj;
        if (!((g8) this.whjgU).HFMOOd6dn() && (obj = this.ezDzCv6) != null) {
            PoseTrack_ATPsxy9L.IexGxNR(((g8) this.whjgU).l844Z(obj) != -1);
        }
        return new ot(this);
    }

    public void ul9uLJUM() {
        yhE6U yhe6u = (yhE6U) this.whjgU;
        vgE25n5N.WfEYtijf(0, r1.length, null, yhe6u.ul9uLJUM);
        yhe6u.l844Z = 0;
        yhE6U yhe6u2 = (yhE6U) this.ezDzCv6;
        vgE25n5N.WfEYtijf(0, r3.length, null, yhe6u2.ul9uLJUM);
        yhe6u2.l844Z = 0;
        this.f6rOkeW = 0L;
    }

    public long whjgU(long j) {
        if (zY431XXO.whjgU(j) <= TimelineKeyframeEngine.ezDzCv6 || zY431XXO.ezDzCv6(j) <= TimelineKeyframeEngine.ezDzCv6) {
            C7CkTP.whjgU("maximumVelocity should be a positive value. You specified=" + ((Object) zY431XXO.HFMOOd6dn(j)));
        }
        return PoseTrack_m6rBuRHqC.ADIKda(((yhE6U) this.whjgU).whjgU(zY431XXO.whjgU(j)), ((yhE6U) this.ezDzCv6).whjgU(zY431XXO.ezDzCv6(j)));
    }

    public y7TgmE(long j, List list, List list2) {
        this.f6rOkeW = j;
        this.whjgU = list;
        this.ezDzCv6 = list2;
    }
}
