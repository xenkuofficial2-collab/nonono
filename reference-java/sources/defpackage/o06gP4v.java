package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class o06gP4v {
    public final Timeline_DK9QFO ezDzCv6;
    public final OeH2scV0n f6rOkeW;
    public final hykPaUvU whjgU;

    public o06gP4v(OeH2scV0n oeH2scV0n, hykPaUvU hykpauvu, Timeline_DK9QFO dk9qfo) {
        this.f6rOkeW = oeH2scV0n;
        this.whjgU = hykpauvu;
        this.ezDzCv6 = dk9qfo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List f6rOkeW(psoBTDn psobtdn, wrznDVW wrzndvw) {
        String str = wrzndvw.AAWjF6fH;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = null;
        while (str != null && hashSet.add(str) && hashSet.size() <= 32) {
            wrznDVW UgSSdblux = psobtdn.UgSSdblux(str);
            if (UgSSdblux == null || !(UgSSdblux.ul9uLJUM instanceof WqvhZ9)) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(2);
            }
            arrayList.add(UgSSdblux);
            str = UgSSdblux.AAWjF6fH;
        }
        return iSrlW8ZYG.ADIKda;
    }

    public final int ezDzCv6(wrznDVW wrzndvw) {
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        psoBTDn psobtdn = (psoBTDn) this.f6rOkeW.f6rOkeW();
        if (psobtdn == null) {
            return 0;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(psobtdn.whjgU(wrzndvw.f6rOkeW));
        List f6rOkeW = f6rOkeW(psobtdn, wrzndvw);
        Iterator it = f6rOkeW.iterator();
        while (it.hasNext()) {
            kD6XDyk.rinpGNjq6(psobtdn.whjgU(((wrznDVW) it.next()).f6rOkeW), linkedHashSet);
        }
        Iterator it2 = linkedHashSet.iterator();
        it2.getClass();
        int i = 17;
        while (it2.hasNext()) {
            String str = (String) it2.next();
            str.getClass();
            wrznDVW UgSSdblux = psobtdn.UgSSdblux(str);
            if (UgSSdblux != null) {
                int hashCode = (psobtdn.f6rOkeW(str).hashCode() + cJndfciT.yzolvGg(cJndfciT.ETXmI(i * 31, 31, str), 31, UgSSdblux.ETXmI)) * 31;
                b828m pCMOplmOO = psobtdn.pCMOplmOO(str);
                int hashCode2 = hashCode + (pCMOplmOO != null ? pCMOplmOO.hashCode() : 0);
                aPndiDPVp apndidpvp = (aPndiDPVp) PiPCnBQ.ezDzCv6();
                apndidpvp.getClass();
                BKDHLJ bkdhlj = new BKDHLJ(apndidpvp);
                i = hashCode2;
                while (bkdhlj.hasNext()) {
                    PiPCnBQ piPCnBQ = (PiPCnBQ) bkdhlj.next();
                    int i2 = i * 31;
                    hykPaUvU hykpauvu = this.whjgU;
                    Float HFMOOd6dn = hykpauvu.HFMOOd6dn(str, piPCnBQ);
                    int hashCode3 = i2 + (HFMOOd6dn != null ? HFMOOd6dn.hashCode() : 0);
                    hdYbi.QVd7WzeM.getClass();
                    i = (hashCode3 * 31) + hykpauvu.l844Z(str, Model3D_ts1.yzolvGg(piPCnBQ)).hashCode();
                }
                Timeline_DK9QFO dk9qfo = this.ezDzCv6;
                if (dk9qfo != null) {
                    OymPr oymPr = BeBZNROm.kYyJL6z;
                    oymPr.getClass();
                    BKDHLJ bkdhlj2 = new BKDHLJ(oymPr);
                    while (bkdhlj2.hasNext()) {
                        i = (i * 31) + Boolean.hashCode(dk9qfo.f6rOkeW(str, ((BeBZNROm) bkdhlj2.next()).ADIKda));
                    }
                }
            }
        }
        boolean Ads_z = bR5hKZl9 instanceof WqvhZ9;
        if (Ads_z) {
            f6rOkeW = BVWVeKmIb.UwABhz(f6rOkeW, Timeline_xc1.LjzdkTaiR(wrzndvw));
        }
        Iterator it3 = f6rOkeW.iterator();
        while (it3.hasNext()) {
            BR5hKZl9 bR5hKZl92 = ((wrznDVW) it3.next()).ul9uLJUM;
            WqvhZ9 wqvhZ9 = bR5hKZl92 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl92 : null;
            if (wqvhZ9 != null) {
                int i3 = i * 31;
                Float f = wqvhZ9.whjgU;
                int hashCode4 = (i3 + (f != null ? f.hashCode() : 0)) * 31;
                Float f2 = wqvhZ9.ezDzCv6;
                i = hashCode4 + (f2 != null ? f2.hashCode() : 0);
            }
        }
        if (Ads_z) {
            return Float.hashCode(psobtdn.ul9uLJUM) + lwH0w.whjgU(psobtdn.ezDzCv6, i * 31, 31);
        }
        return i;
    }

    public final WorkMgr_ODfsaj whjgU(psoBTDn psobtdn, wrznDVW wrzndvw, long j) {
        Float f;
        Float f2;
        m9fuUr QVd7WzeM = psobtdn.QVd7WzeM(this.whjgU, wrzndvw.f6rOkeW, j, this.ezDzCv6);
        if (QVd7WzeM == null) {
            return null;
        }
        BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
        WqvhZ9 wqvhZ9 = bR5hKZl9 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl9 : null;
        m9fuUr O6GpiiET = PoseTrack_ATPsxy9L.O6GpiiET(QVd7WzeM);
        float f3 = TimelineKeyframeEngine.ezDzCv6;
        float floatValue = (wqvhZ9 == null || (f2 = wqvhZ9.whjgU) == null) ? 0.0f : f2.floatValue();
        if (wqvhZ9 != null && (f = wqvhZ9.ezDzCv6) != null) {
            f3 = f.floatValue();
        }
        return new WorkMgr_ODfsaj(15, new gxyqcTMAJ(PoseTrack_ATPsxy9L.u7AVZt5(O6GpiiET, floatValue, f3), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 1.0f));
    }
}
