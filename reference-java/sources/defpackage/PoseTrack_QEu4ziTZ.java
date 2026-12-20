package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_QEu4ziTZ implements HZG6iE9 {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ PoseTrack_QEu4ziTZ(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        Set UwABhz;
        int i = this.ADIKda;
        int i2 = 2;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj4 = this.AAWjF6fH;
        switch (i) {
            case 0:
                PoseTrack_LdR6VJ ldR6VJ = (PoseTrack_LdR6VJ) obj4;
                EffectDef_kpF3wsvz.udFZ2CUi(ldR6VJ.Wfzx5PyIL(), null, null, new PoseTrack_RKs2eh(ldR6VJ, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case 1:
                aUIWPV auiwpv = (aUIWPV) obj4;
                Set set = (Set) obj;
                if (!(set instanceof VBnGb)) {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        for (Object obj5 : set2) {
                            if ((obj5 instanceof DjU2dy5) && !((DjU2dy5) obj5).ezDzCv6(4)) {
                            }
                            auiwpv.qLct9R1Ik(set);
                        }
                    }
                    return rHta768t;
                }
                Kbp5XgXS7 kbp5XgXS7 = ((VBnGb) set).ADIKda;
                Object[] objArr = kbp5XgXS7.whjgU;
                long[] jArr = kbp5XgXS7.f6rOkeW;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j) < 128) {
                                    Object obj6 = objArr[(i3 << 3) + i5];
                                    if ((obj6 instanceof DjU2dy5) && !((DjU2dy5) obj6).ezDzCv6(4)) {
                                    }
                                }
                                j >>= 8;
                            }
                            if (i4 != 8) {
                            }
                        }
                        if (i3 != length) {
                            i3++;
                        }
                    }
                    auiwpv.qLct9R1Ik(set);
                }
                return rHta768t;
            case 2:
                PoseTrack_wEPXO wepxo = (PoseTrack_wEPXO) obj4;
                Set set3 = (Set) obj;
                AtomicReference atomicReference = wepxo.whjgU;
                do {
                    obj3 = atomicReference.get();
                    if (obj3 == null) {
                        UwABhz = set3;
                    } else if (obj3 instanceof Set) {
                        UwABhz = oq9Xze3p.w1oFEcp8(obj3, set3);
                    } else {
                        if (!(obj3 instanceof List)) {
                            PoseTrack_ozfQRXd.ul9uLJUM("Unexpected notification");
                            Analytics_xd5R7wH.AAWjF6fH();
                            return null;
                        }
                        UwABhz = BVWVeKmIb.UwABhz(Timeline_xc1.LjzdkTaiR(set3), (Collection) obj3);
                    }
                } while (!lwH0w.u7AVZt5(atomicReference, obj3, UwABhz));
                if (wepxo.whjgU()) {
                    wepxo.f6rOkeW.invoke(new G6YF8r(i2, wepxo));
                }
                return rHta768t;
            case 3:
                CharSequence charSequence = (CharSequence) obj;
                int intValue = ((Integer) obj2).intValue();
                charSequence.getClass();
                int tGbU5au = FrFCZD.tGbU5au(charSequence, (char[]) obj4, intValue, false);
                if (tGbU5au < 0) {
                    return null;
                }
                return new DataModel_yluye(Integer.valueOf(tGbU5au), 1);
            case 4:
                OfhZnUJa ofhZnUJa = (OfhZnUJa) obj4;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (a9wpCYS.EdgpIq(intValue2 & 1, (intValue2 & 3) != 2)) {
                    EffectDef_SzY3wFc.QVd7WzeM(0, a9wpCYS, ofhZnUJa.whjgU);
                } else {
                    a9wpCYS.VIhQS3();
                }
                return rHta768t;
            case 5:
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj4;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (a9wpCYS2.EdgpIq(intValue3 & 1, (intValue3 & 3) != 2)) {
                    PoseTrack_kDhNd.f6rOkeW(xsf5ve8ae.ul9uLJUM ? EffectDef_b7.LjzdkTaiR() : EffectDef_QiFiuoIc.l844Z(), "Toggle", K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, 16.0f), xsf5ve8ae.ul9uLJUM ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.NypfFTf, a9wpCYS2, 432, 0);
                } else {
                    a9wpCYS2.VIhQS3();
                }
                return rHta768t;
            case 6:
                ((Integer) obj2).getClass();
                ((PoseTrack_Q0Ig1) obj4).f6rOkeW(PoseTrack_m6rBuRHqC.YjE2wtb2(1), (PoseTrack_A9wpCYS) obj);
                return rHta768t;
            case 7:
                ((Integer) obj2).getClass();
                EffectDef_rLzOoo.ul9uLJUM((s1O9w6Ua) obj4, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return rHta768t;
            case 8:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                Map map = (Map) ((Timeline_CIEeezFy) obj4).nccOKIk2y.get(str2);
                if (map != null) {
                    return (z55NQeg) map.get(str);
                }
                return null;
            case 9:
                ((Integer) obj2).getClass();
                EffectDef_p54LN8d.HFMOOd6dn((I3SCFW) obj4, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return rHta768t;
            case 10:
                TIe1hOChq tIe1hOChq = (TIe1hOChq) obj4;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (a9wpCYS3.EdgpIq(intValue4 & 1, (intValue4 & 3) != 2)) {
                    EffectDef_p54LN8d.ul9uLJUM(0, a9wpCYS3, tIe1hOChq != null && tIe1hOChq.whjgU);
                } else {
                    a9wpCYS3.VIhQS3();
                }
                return rHta768t;
            case 11:
                ((Integer) obj2).getClass();
                EffectDef_L2rF0s4.K9OlLG((String[]) obj4, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return rHta768t;
            case 12:
                return new Lk9JHt1hY(((NcUaWNd) obj4).f6rOkeW(0, (int) (((YycEtMW9G) obj).f6rOkeW >> 32), (bf7HG) obj2) << 32);
            case 13:
                return new Lk9JHt1hY(((Rn7KVJ) obj4).f6rOkeW(0, (int) (((YycEtMW9G) obj).f6rOkeW & 4294967295L)) & 4294967295L);
            default:
                return new Lk9JHt1hY(((dJrprtRJ) obj4).f6rOkeW(0L, ((YycEtMW9G) obj).f6rOkeW, (bf7HG) obj2));
        }
    }

    public /* synthetic */ PoseTrack_QEu4ziTZ(Object obj, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = obj;
    }
}
