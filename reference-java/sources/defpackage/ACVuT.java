package defpackage;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class ACVuT {
    public final /* synthetic */ int AAWjF6fH;
    public boolean HFMOOd6dn;
    public boolean UgSSdblux;
    public boolean ezDzCv6;
    public final cRnG5dI f6rOkeW;
    public boolean l844Z;
    public cRnG5dI pCMOplmOO;
    public boolean ul9uLJUM;
    public boolean whjgU = true;
    public final HashMap ADIKda = new HashMap();

    public ACVuT(cRnG5dI crng5di, int i) {
        this.AAWjF6fH = i;
        this.f6rOkeW = crng5di;
    }

    public static final void f6rOkeW(ACVuT aCVuT, qwnl8a qwnl8aVar, int i, S5IhT s5IhT) {
        HashMap hashMap = aCVuT.ADIKda;
        float f = i;
        long floatToRawIntBits = Float.floatToRawIntBits(f) << 32;
        long floatToRawIntBits2 = Float.floatToRawIntBits(f) & 4294967295L;
        while (true) {
            long j = floatToRawIntBits | floatToRawIntBits2;
            do {
                switch (aCVuT.AAWjF6fH) {
                    case 0:
                        qSOxjOR2 qsoxjor2 = S5IhT.NypfFTf;
                        j = s5IhT.UJwlhs(j);
                        break;
                    default:
                        ECyBJ4 yAWRFT8N = s5IhT.yAWRFT8N();
                        yAWRFT8N.getClass();
                        long j2 = yAWRFT8N.kYyJL6z;
                        j = GXIrryl0.pCMOplmOO((Float.floatToRawIntBits((int) (j2 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32), j);
                        break;
                }
                s5IhT = s5IhT.u7AVZt5;
                s5IhT.getClass();
                if (s5IhT.equals(aCVuT.f6rOkeW.UgSSdblux())) {
                    int round = Math.round(qwnl8aVar instanceof tJZwnV ? Float.intBitsToFloat((int) (j & 4294967295L)) : Float.intBitsToFloat((int) (j >> 32)));
                    if (hashMap.containsKey(qwnl8aVar)) {
                        int intValue = ((Number) P70L5.EdgpIq(qwnl8aVar, hashMap)).intValue();
                        tJZwnV tjzwnv = VtHoK9i.f6rOkeW;
                        round = ((Number) qwnl8aVar.f6rOkeW.invoke(Integer.valueOf(intValue), Integer.valueOf(round))).intValue();
                    }
                    hashMap.put(qwnl8aVar, Integer.valueOf(round));
                    return;
                }
            } while (!aCVuT.whjgU(s5IhT).containsKey(qwnl8aVar));
            float ezDzCv6 = aCVuT.ezDzCv6(s5IhT, qwnl8aVar);
            long floatToRawIntBits3 = Float.floatToRawIntBits(ezDzCv6);
            long floatToRawIntBits4 = Float.floatToRawIntBits(ezDzCv6);
            floatToRawIntBits = floatToRawIntBits3 << 32;
            floatToRawIntBits2 = floatToRawIntBits4 & 4294967295L;
        }
    }

    public final void HFMOOd6dn() {
        HashMap hashMap = this.ADIKda;
        hashMap.clear();
        PoseTrack_mJxlXbh mjxlxbh = new PoseTrack_mJxlXbh(0, this);
        cRnG5dI crng5di = this.f6rOkeW;
        crng5di.j8bBm6Bc(mjxlxbh);
        hashMap.putAll(whjgU(crng5di.UgSSdblux()));
        this.whjgU = false;
    }

    public final void UgSSdblux() {
        this.whjgU = true;
        cRnG5dI crng5di = this.f6rOkeW;
        cRnG5dI pCMOplmOO = crng5di.pCMOplmOO();
        if (pCMOplmOO == null) {
            return;
        }
        if (this.ezDzCv6) {
            pCMOplmOO.EdgpIq();
        } else if (this.l844Z || this.ul9uLJUM) {
            pCMOplmOO.requestLayout();
        }
        if (this.UgSSdblux) {
            crng5di.EdgpIq();
        }
        if (this.HFMOOd6dn) {
            crng5di.requestLayout();
        }
        pCMOplmOO.whjgU().UgSSdblux();
    }

    public final int ezDzCv6(S5IhT s5IhT, qwnl8a qwnl8aVar) {
        switch (this.AAWjF6fH) {
            case 0:
                return s5IhT.vm8bbaTX(qwnl8aVar);
            default:
                ECyBJ4 yAWRFT8N = s5IhT.yAWRFT8N();
                yAWRFT8N.getClass();
                return yAWRFT8N.vm8bbaTX(qwnl8aVar);
        }
    }

    public final boolean l844Z() {
        pCMOplmOO();
        return this.pCMOplmOO != null;
    }

    public final void pCMOplmOO() {
        ACVuT whjgU;
        ACVuT whjgU2;
        boolean ul9uLJUM = ul9uLJUM();
        cRnG5dI crng5di = this.f6rOkeW;
        if (!ul9uLJUM) {
            cRnG5dI pCMOplmOO = crng5di.pCMOplmOO();
            if (pCMOplmOO == null) {
                return;
            }
            crng5di = pCMOplmOO.whjgU().pCMOplmOO;
            if (crng5di == null || !crng5di.whjgU().ul9uLJUM()) {
                cRnG5dI crng5di2 = this.pCMOplmOO;
                if (crng5di2 == null || crng5di2.whjgU().ul9uLJUM()) {
                    return;
                }
                cRnG5dI pCMOplmOO2 = crng5di2.pCMOplmOO();
                if (pCMOplmOO2 != null && (whjgU2 = pCMOplmOO2.whjgU()) != null) {
                    whjgU2.pCMOplmOO();
                }
                cRnG5dI pCMOplmOO3 = crng5di2.pCMOplmOO();
                crng5di = (pCMOplmOO3 == null || (whjgU = pCMOplmOO3.whjgU()) == null) ? null : whjgU.pCMOplmOO;
            }
        }
        this.pCMOplmOO = crng5di;
    }

    public final boolean ul9uLJUM() {
        return this.ezDzCv6 || this.l844Z || this.UgSSdblux || this.HFMOOd6dn;
    }

    public final Map whjgU(S5IhT s5IhT) {
        switch (this.AAWjF6fH) {
            case 0:
                return s5IhT.s58UT5AXy().whjgU();
            default:
                ECyBJ4 yAWRFT8N = s5IhT.yAWRFT8N();
                yAWRFT8N.getClass();
                return yAWRFT8N.s58UT5AXy().whjgU();
        }
    }
}
