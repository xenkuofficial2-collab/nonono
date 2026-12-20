package defpackage;

import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_Onhx0 implements BrWb7v {
    public final /* synthetic */ int f6rOkeW;
    public static final PoseTrack_Onhx0 whjgU = new PoseTrack_Onhx0(0);
    public static final PoseTrack_Onhx0 ezDzCv6 = new PoseTrack_Onhx0(1);
    public static final PoseTrack_Onhx0 ul9uLJUM = new PoseTrack_Onhx0(2);
    public static final PoseTrack_Onhx0 l844Z = new PoseTrack_Onhx0(3);
    public static final PoseTrack_Onhx0 UgSSdblux = new PoseTrack_Onhx0(4);
    public static final KdoVZ HFMOOd6dn = new KdoVZ(6);
    public static final PoseTrack_Onhx0 pCMOplmOO = new PoseTrack_Onhx0(5);
    public static final PoseTrack_Onhx0 ADIKda = new PoseTrack_Onhx0(6);
    public static final PoseTrack_Onhx0 AAWjF6fH = new PoseTrack_Onhx0(7);

    public /* synthetic */ PoseTrack_Onhx0(int i) {
        this.f6rOkeW = i;
    }

    public static final void whjgU(ArrayList arrayList, DataModel_xFIPftT xfipftt, FcxfHPJn fcxfHPJn, ArrayList arrayList2, ArrayList arrayList3, DataModel_xFIPftT xfipftt2, ArrayList arrayList4, DataModel_xFIPftT xfipftt3, DataModel_xFIPftT xfipftt4) {
        if (!arrayList.isEmpty()) {
            xfipftt.ADIKda = fcxfHPJn.tbvUv(12.0f) + xfipftt.ADIKda;
        }
        arrayList.add(0, BVWVeKmIb.ChGta(arrayList2));
        arrayList3.add(Integer.valueOf(xfipftt2.ADIKda));
        arrayList4.add(Integer.valueOf(xfipftt.ADIKda));
        xfipftt.ADIKda += xfipftt2.ADIKda;
        xfipftt3.ADIKda = Math.max(xfipftt3.ADIKda, xfipftt4.ADIKda);
        arrayList2.clear();
        xfipftt4.ADIKda = 0;
        xfipftt2.ADIKda = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01fe  */
    @Override // defpackage.BrWb7v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final KxXy8CJtq ul9uLJUM(FcxfHPJn fcxfHPJn, List list, long j) {
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long j2;
        ArrayList arrayList4;
        Object obj;
        Object obj2;
        int tbvUv;
        int max;
        int i2;
        int vm8bbaTX;
        long j3 = j;
        int i3 = this.f6rOkeW;
        int i4 = 3;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        switch (i3) {
            case 0:
                ArrayList arrayList5 = new ArrayList(list.size());
                int size = list.size();
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    uOT3x3828 efpUr = ((udNi3OR) list.get(i7)).efpUr(j3);
                    i5 = Math.max(i5, efpUr.ADIKda);
                    i6 = Math.max(i6, efpUr.AAWjF6fH);
                    arrayList5.add(efpUr);
                }
                if (list.isEmpty()) {
                    i5 = uj7tU9.AAWjF6fH(j3);
                    i6 = uj7tU9.ADIKda(j3);
                }
                return fcxfHPJn.Kw4VCW3(i5, i6, lQieKsISC, new VBpg0(0, arrayList5));
            case 1:
                int size2 = list.size();
                if (size2 == 0) {
                    return fcxfHPJn.Kw4VCW3(0, 0, lQieKsISC, PoseTrack_b2K87u.rj2oTU);
                }
                if (size2 == 1) {
                    uOT3x3828 efpUr2 = ((udNi3OR) list.get(0)).efpUr(j3);
                    return fcxfHPJn.Kw4VCW3(efpUr2.ADIKda, efpUr2.AAWjF6fH, lQieKsISC, new Pun4SFwFZ(efpUr2, 0));
                }
                ArrayList arrayList6 = new ArrayList(list.size());
                int size3 = list.size();
                int Ads_i8 = 0;
                int UI_i9 = 0;
                for (int i10 = 0; i10 < size3; i10++) {
                    uOT3x3828 efpUr3 = ((udNi3OR) list.get(i10)).efpUr(j3);
                    Ads_i8 = Math.max(Ads_i8, efpUr3.ADIKda);
                    UI_i9 = Math.max(UI_i9, efpUr3.AAWjF6fH);
                    arrayList6.add(efpUr3);
                }
                return fcxfHPJn.Kw4VCW3(Ads_i8, UI_i9, lQieKsISC, new VBpg0(1, arrayList6));
            case 2:
                ArrayList arrayList7 = new ArrayList(list.size());
                int size4 = list.size();
                for (int i11 = 0; i11 < size4; i11++) {
                    arrayList7.add(((udNi3OR) list.get(i11)).efpUr(j3));
                }
                return fcxfHPJn.Kw4VCW3(uj7tU9.pCMOplmOO(j3), uj7tU9.HFMOOd6dn(j3), lQieKsISC, new Xf9BNCqkM(0, arrayList7));
            case 3:
                return fcxfHPJn.Kw4VCW3(uj7tU9.AAWjF6fH(j3), uj7tU9.ADIKda(j3), lQieKsISC, new PoseTrack_ySJ5HDW(0));
            case 4:
                return fcxfHPJn.Kw4VCW3(uj7tU9.pCMOplmOO(j3), uj7tU9.HFMOOd6dn(j3), lQieKsISC, HFMOOd6dn);
            case 5:
                return fcxfHPJn.Kw4VCW3(uj7tU9.AAWjF6fH(j3), uj7tU9.ADIKda(j3), lQieKsISC, new zwEsaTUr(3));
            case 6:
                ArrayList arrayList8 = new ArrayList(list.size());
                int size5 = list.size();
                int i12 = 0;
                int i13 = 0;
                for (int i14 = 0; i14 < size5; i14++) {
                    uOT3x3828 efpUr4 = ((udNi3OR) list.get(i14)).efpUr(j3);
                    i12 = Math.max(i12, efpUr4.ADIKda);
                    i13 = Math.max(i13, efpUr4.AAWjF6fH);
                    arrayList8.add(efpUr4);
                }
                return fcxfHPJn.Kw4VCW3(i12, i13, lQieKsISC, new Xf9BNCqkM(5, arrayList8));
            case 7:
                return fcxfHPJn.Kw4VCW3(uj7tU9.UgSSdblux(j3) ? uj7tU9.pCMOplmOO(j3) : 0, uj7tU9.l844Z(j3) ? uj7tU9.HFMOOd6dn(j3) : 0, lQieKsISC, new nPYtsYGf(i4));
            case 8:
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
                DataModel_xFIPftT xfipftt2 = new DataModel_xFIPftT();
                ArrayList arrayList12 = new ArrayList();
                DataModel_xFIPftT xfipftt3 = new DataModel_xFIPftT();
                ArrayList arrayList13 = arrayList10;
                DataModel_xFIPftT xfipftt4 = new DataModel_xFIPftT();
                int i15 = 0;
                for (int size6 = list.size(); i15 < size6; size6 = i) {
                    uOT3x3828 efpUr5 = ((udNi3OR) list.get(i15)).efpUr(j3);
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = arrayList9;
                        DataModel_xFIPftT xfipftt5 = xfipftt2;
                        if (fcxfHPJn.tbvUv(8.0f) + xfipftt3.ADIKda + efpUr5.ADIKda <= uj7tU9.pCMOplmOO(j3)) {
                            arrayList9 = arrayList14;
                            xfipftt2 = xfipftt5;
                        } else {
                            i = size6;
                            arrayList9 = arrayList14;
                            xfipftt2 = xfipftt5;
                            long j4 = j3;
                            arrayList2 = arrayList12;
                            arrayList3 = arrayList13;
                            j2 = j4;
                            whjgU(arrayList9, xfipftt2, fcxfHPJn, arrayList2, arrayList3, xfipftt4, arrayList11, xfipftt, xfipftt3);
                            if (arrayList2.isEmpty()) {
                                arrayList4 = arrayList9;
                                xfipftt3.ADIKda = fcxfHPJn.tbvUv(8.0f) + xfipftt3.ADIKda;
                            } else {
                                arrayList4 = arrayList9;
                            }
                            arrayList2.add(efpUr5);
                            xfipftt3.ADIKda += efpUr5.ADIKda;
                            xfipftt4.ADIKda = Math.max(xfipftt4.ADIKda, efpUr5.AAWjF6fH);
                            i15++;
                            arrayList12 = arrayList2;
                            arrayList9 = arrayList4;
                            long j5 = j2;
                            arrayList13 = arrayList3;
                            j3 = j5;
                        }
                    }
                    i = size6;
                    long j6 = j3;
                    arrayList2 = arrayList12;
                    arrayList3 = arrayList13;
                    j2 = j6;
                    if (arrayList2.isEmpty()) {
                    }
                    arrayList2.add(efpUr5);
                    xfipftt3.ADIKda += efpUr5.ADIKda;
                    xfipftt4.ADIKda = Math.max(xfipftt4.ADIKda, efpUr5.AAWjF6fH);
                    i15++;
                    arrayList12 = arrayList2;
                    arrayList9 = arrayList4;
                    long j52 = j2;
                    arrayList13 = arrayList3;
                    j3 = j52;
                }
                long j7 = j3;
                ArrayList arrayList15 = arrayList13;
                ArrayList arrayList16 = arrayList9;
                ArrayList arrayList17 = arrayList12;
                if (arrayList17.isEmpty()) {
                    arrayList = arrayList16;
                } else {
                    arrayList = arrayList16;
                    whjgU(arrayList, xfipftt2, fcxfHPJn, arrayList17, arrayList15, xfipftt4, arrayList11, xfipftt, xfipftt3);
                }
                int max2 = Math.max(xfipftt.ADIKda, uj7tU9.AAWjF6fH(j7));
                return fcxfHPJn.Kw4VCW3(max2, Math.max(xfipftt2.ADIKda, uj7tU9.ADIKda(j7)), lQieKsISC, new fnXdGT(arrayList, fcxfHPJn, max2, arrayList11));
            default:
                int min = Math.min(uj7tU9.pCMOplmOO(j3), fcxfHPJn.tbvUv(600.0f));
                int size7 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 < size7) {
                        obj = list.get(i16);
                        if (!EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj), "action")) {
                            i16++;
                        }
                    } else {
                        obj = null;
                    }
                }
                udNi3OR udni3or = (udNi3OR) obj;
                uOT3x3828 efpUr6 = udni3or != null ? udni3or.efpUr(j3) : null;
                int size8 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 < size8) {
                        obj2 = list.get(i17);
                        if (!EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW((udNi3OR) obj2), "dismissAction")) {
                            i17++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                udNi3OR udni3or2 = (udNi3OR) obj2;
                uOT3x3828 efpUr7 = udni3or2 != null ? udni3or2.efpUr(j3) : null;
                int i18 = efpUr6 != null ? efpUr6.ADIKda : 0;
                int i19 = efpUr6 != null ? efpUr6.AAWjF6fH : 0;
                int i20 = efpUr7 != null ? efpUr7.ADIKda : 0;
                int DataModel_i21 = efpUr7 != null ? efpUr7.AAWjF6fH : 0;
                int tbvUv2 = ((min - i18) - i20) - (i20 == 0 ? fcxfHPJn.tbvUv(8.0f) : 0);
                int AAWjF6fH2 = uj7tU9.AAWjF6fH(j3);
                if (tbvUv2 < AAWjF6fH2) {
                    tbvUv2 = AAWjF6fH2;
                }
                int size9 = list.size();
                int i22 = 0;
                while (i22 < size9) {
                    udNi3OR udni3or3 = (udNi3OR) list.get(i22);
                    if (EffectDef_kpF3wsvz.efpUr(MediaCodec_X5PRUel.f6rOkeW(udni3or3), "text")) {
                        int i23 = i19;
                        int i24 = DataModel_i21;
                        final uOT3x3828 efpUr8 = udni3or3.efpUr(uj7tU9.f6rOkeW(j, 0, tbvUv2, 0, 0, 9));
                        tJZwnV tjzwnv = VtHoK9i.f6rOkeW;
                        int vm8bbaTX2 = efpUr8.vm8bbaTX(tjzwnv);
                        int vm8bbaTX3 = efpUr8.vm8bbaTX(VtHoK9i.whjgU);
                        final int i25 = min - i20;
                        final int i26 = i25 - i18;
                        if (vm8bbaTX2 == vm8bbaTX3 || !(vm8bbaTX2 != Integer.MIN_VALUE && vm8bbaTX3 != Integer.MIN_VALUE)) {
                            max = Math.max(fcxfHPJn.tbvUv(Timeline_lEaEuxc.vnhhF08tq), Math.max(i23, i24));
                            tbvUv = (max - efpUr8.AAWjF6fH) / 2;
                            if (efpUr6 != null && (vm8bbaTX = efpUr6.vm8bbaTX(tjzwnv)) != Integer.MIN_VALUE) {
                                i2 = (vm8bbaTX2 + tbvUv) - vm8bbaTX;
                            }
                            i2 = 0;
                        } else {
                            tbvUv = fcxfHPJn.tbvUv(30.0f) - vm8bbaTX2;
                            max = Math.max(fcxfHPJn.tbvUv(Timeline_lEaEuxc.udFZ2CUi), efpUr8.AAWjF6fH + tbvUv);
                            if (efpUr6 != null) {
                                i2 = (max - efpUr6.AAWjF6fH) / 2;
                            }
                            i2 = 0;
                        }
                        final int i27 = i2;
                        final int i28 = tbvUv;
                        final int i29 = efpUr7 != null ? (max - efpUr7.AAWjF6fH) / 2 : 0;
                        final uOT3x3828 uot3x3828 = efpUr7;
                        final uOT3x3828 uot3x38282 = efpUr6;
                        return fcxfHPJn.Kw4VCW3(min, max, lQieKsISC, new dLG4I() { // from class: WCIIYLok
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj3) {
                                z8QOJ z8qoj = (z8QOJ) obj3;
                                z8QOJ.ETXmI(z8qoj, uOT3x3828.this, 0, i28);
                                uOT3x3828 uot3x38283 = uot3x3828;
                                if (uot3x38283 != null) {
                                    z8QOJ.ETXmI(z8qoj, uot3x38283, i25, i29);
                                }
                                uOT3x3828 uot3x38284 = uot3x38282;
                                if (uot3x38284 != null) {
                                    z8QOJ.ETXmI(z8qoj, uot3x38284, i26, i27);
                                }
                                return RHta768t.f6rOkeW;
                            }
                        });
                    }
                    i22++;
                    i19 = i19;
                    tbvUv2 = tbvUv2;
                    efpUr6 = efpUr6;
                }
                YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
                Analytics_xd5R7wH.AAWjF6fH();
                return null;
        }
    }
}
