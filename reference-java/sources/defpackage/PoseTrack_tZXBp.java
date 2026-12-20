package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class PoseTrack_tZXBp implements HZG6iE9 {
    public final /* synthetic */ List AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ PoseTrack_tZXBp(List list, int i) {
        this.ADIKda = 1;
        this.AAWjF6fH = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c3  */
    @Override // defpackage.HZG6iE9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        DataModel_yluye yluyeVar;
        Object obj4;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        List list = this.AAWjF6fH;
        switch (i) {
            case 0:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    PoseTrack_kDhNd.f6rOkeW(EffectDef_kpF3wsvz.nxY6Wnl(), null, K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, 16.0f), list.isEmpty() ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.udFZ2CUi, a9wpCYS, 432, 0);
                } else {
                    a9wpCYS.VIhQS3();
                }
                return rHta768t;
            case 1:
                ((Integer) obj2).getClass();
                EffectDef_yk.wZgCypW(list, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(1));
                return rHta768t;
            default:
                CharSequence charSequence = (CharSequence) obj;
                int intValue2 = ((Integer) obj2).intValue();
                charSequence.getClass();
                if (list.size() == 1) {
                    String str = (String) BVWVeKmIb.WAs82OgJ(list);
                    int oi1me3gJ = FrFCZD.oi1me3gJ(charSequence, str, intValue2, false, 4);
                    if (oi1me3gJ >= 0) {
                        yluyeVar = new DataModel_yluye(Integer.valueOf(oi1me3gJ), str);
                        if (yluyeVar != null) {
                            return new DataModel_yluye(yluyeVar.ADIKda, Integer.valueOf(((String) yluyeVar.AAWjF6fH).length()));
                        }
                        return null;
                    }
                    yluyeVar = null;
                    if (yluyeVar != null) {
                    }
                } else {
                    if (intValue2 < 0) {
                        intValue2 = 0;
                    }
                    yLL1s yll1s = new yLL1s(intValue2, charSequence.length(), 1);
                    boolean Ads_z = charSequence instanceof String;
                    int i2 = yll1s.QVd7WzeM;
                    int i3 = yll1s.AAWjF6fH;
                    if (Ads_z) {
                        if ((i2 > 0 && intValue2 <= i3) || (i2 < 0 && i3 <= intValue2)) {
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj4 = it.next();
                                        String str2 = (String) obj4;
                                        if (str2.regionMatches(0, (String) charSequence, intValue2, str2.length())) {
                                        }
                                    } else {
                                        obj4 = null;
                                    }
                                }
                                String str3 = (String) obj4;
                                if (str3 != null) {
                                    yluyeVar = new DataModel_yluye(Integer.valueOf(intValue2), str3);
                                } else if (intValue2 != i3) {
                                    intValue2 += i2;
                                }
                            }
                            if (yluyeVar != null) {
                            }
                        }
                        yluyeVar = null;
                        if (yluyeVar != null) {
                        }
                    } else {
                        if ((i2 > 0 && intValue2 <= i3) || (i2 < 0 && i3 <= intValue2)) {
                            int i4 = intValue2;
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj3 = it2.next();
                                        String str4 = (String) obj3;
                                        if (FrFCZD.krCyMP(str4, 0, charSequence, i4, str4.length(), false)) {
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                String str5 = (String) obj3;
                                if (str5 != null) {
                                    yluyeVar = new DataModel_yluye(Integer.valueOf(i4), str5);
                                } else if (i4 != i3) {
                                    i4 += i2;
                                }
                            }
                        }
                        yluyeVar = null;
                        if (yluyeVar != null) {
                        }
                    }
                }
        }
    }

    public /* synthetic */ PoseTrack_tZXBp(List list, int i, byte Ads_b) {
        this.ADIKda = i;
        this.AAWjF6fH = list;
    }
}
