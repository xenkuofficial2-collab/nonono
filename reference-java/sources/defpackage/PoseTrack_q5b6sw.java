package defpackage;

import androidx.compose.ui.layout.MediaCodec_X5PRUel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_q5b6sw implements BrWb7v {
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public /* synthetic */ PoseTrack_q5b6sw(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    @Override // defpackage.BrWb7v
    public final KxXy8CJtq ul9uLJUM(FcxfHPJn fcxfHPJn, List list, long j) {
        final int HFMOOd6dn;
        int i;
        int i2;
        int max;
        int i3;
        int i4;
        int JYycKj;
        int i5 = this.f6rOkeW;
        Object obj = this.whjgU;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
        switch (i5) {
            case 0:
                fcxfHPJn.getClass();
                list.getClass();
                long f6rOkeW = uj7tU9.f6rOkeW(j, 0, 0, 0, 0, 11);
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((udNi3OR) it.next()).efpUr(f6rOkeW));
                }
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    int i6 = ((uOT3x3828) it2.next()).ADIKda;
                    while (it2.hasNext()) {
                        int i7 = ((uOT3x3828) it2.next()).ADIKda;
                        if (i6 < i7) {
                            i6 = i7;
                        }
                    }
                    int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i6, uj7tU9.AAWjF6fH(j), uj7tU9.pCMOplmOO(j));
                    Iterator it3 = arrayList.iterator();
                    if (it3.hasNext()) {
                        int Ads_i8 = ((uOT3x3828) it3.next()).AAWjF6fH;
                        while (it3.hasNext()) {
                            int UI_i9 = ((uOT3x3828) it3.next()).AAWjF6fH;
                            if (Ads_i8 < UI_i9) {
                                Ads_i8 = UI_i9;
                            }
                        }
                        return fcxfHPJn.Kw4VCW3(Nz1TwXGk, Ads_i8, lQieKsISC, new MediaCodec_HyCS97(arrayList, 0, (rEyZdt6) obj));
                    }
                    Analytics_hLre3N.yzolvGg();
                } else {
                    Analytics_hLre3N.yzolvGg();
                }
                return null;
            case 1:
                zoc2E zoc2e = (zoc2E) obj;
                fcxfHPJn.getClass();
                list.getClass();
                final int pCMOplmOO = uj7tU9.pCMOplmOO(j);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (((udNi3OR) obj2).ABtCvv(pCMOplmOO) > 0) {
                        arrayList2.add(obj2);
                    }
                }
                int size = arrayList2.size();
                if (size < 1) {
                    size = 1;
                }
                if (zoc2e != null) {
                    HFMOOd6dn = fcxfHPJn.tbvUv(zoc2e.ADIKda);
                } else {
                    HFMOOd6dn = uj7tU9.HFMOOd6dn(j) / size;
                    int tbvUv = fcxfHPJn.tbvUv(104.0f);
                    if (HFMOOd6dn > tbvUv) {
                        HFMOOd6dn = tbvUv;
                    }
                }
                if (!((HFMOOd6dn >= 0) & (pCMOplmOO >= 0))) {
                    Fdx0M1wO.f6rOkeW("width and height must be >= 0");
                }
                long pCMOplmOO2 = WbezOwy.pCMOplmOO(pCMOplmOO, pCMOplmOO, HFMOOd6dn, HFMOOd6dn);
                final ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(arrayList2, 10));
                int size2 = arrayList2.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj3 = arrayList2.get(i10);
                    i10++;
                    arrayList3.add(((udNi3OR) obj3).efpUr(pCMOplmOO2));
                }
                int max2 = zoc2e != null ? Math.max(size * HFMOOd6dn, uj7tU9.ADIKda(j)) : uj7tU9.HFMOOd6dn(j);
                final int i11 = (zoc2e == null && (i = (max2 - (size * HFMOOd6dn)) / 2) >= 0) ? i : 0;
                return fcxfHPJn.Kw4VCW3(pCMOplmOO, max2, lQieKsISC, new dLG4I() { // from class: fTy6Ja9UR
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj4) {
                        z8QOJ z8qoj = (z8QOJ) obj4;
                        z8qoj.getClass();
                        ArrayList arrayList4 = arrayList3;
                        int size3 = arrayList4.size();
                        int i12 = 0;
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj5 = arrayList4.get(i13);
                            i13++;
                            int i14 = i12 + 1;
                            if (i12 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            z8QOJ.pCMOplmOO(z8qoj, (uOT3x3828) obj5, (i12 % 1) * pCMOplmOO, (i12 * HFMOOd6dn) + i11);
                            i12 = i14;
                        }
                        return RHta768t.f6rOkeW;
                    }
                });
            case 2:
                return fcxfHPJn.Kw4VCW3(uj7tU9.pCMOplmOO(j), uj7tU9.HFMOOd6dn(j), lQieKsISC, new Graphics_EP5YqZ(list, 5, this));
            default:
                jQluvKfRB jqluvkfrb = (jQluvKfRB) obj;
                int i12 = jqluvkfrb.f6rOkeW;
                float[] fArr = jqluvkfrb.HFMOOd6dn;
                m2OfPOg7 m2ofpog7 = jqluvkfrb.yzolvGg;
                int size3 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        udNi3OR udni3or = (udNi3OR) list.get(i13);
                        if (MediaCodec_X5PRUel.f6rOkeW(udni3or) == TV5CW1MrM.ADIKda) {
                            uOT3x3828 efpUr = udni3or.efpUr(j);
                            int size4 = list.size();
                            for (int i14 = 0; i14 < size4; i14++) {
                                udNi3OR udni3or2 = (udNi3OR) list.get(i14);
                                if (MediaCodec_X5PRUel.f6rOkeW(udni3or2) == TV5CW1MrM.AAWjF6fH) {
                                    m2OfPOg7 m2ofpog72 = m2OfPOg7.ADIKda;
                                    uOT3x3828 efpUr2 = m2ofpog7 == m2ofpog72 ? udni3or2.efpUr(uj7tU9.f6rOkeW(WbezOwy.AAWjF6fH(0, -efpUr.AAWjF6fH, 1, j), 0, 0, 0, 0, 14)) : udni3or2.efpUr(uj7tU9.f6rOkeW(WbezOwy.AAWjF6fH(-efpUr.ADIKda, 0, 2, j), 0, 0, 0, 0, 11));
                                    DataModel_xFIPftT xfipftt = new DataModel_xFIPftT();
                                    float ezDzCv6 = jqluvkfrb.ezDzCv6();
                                    boolean Ads_z = EffectDef_kpF3wsvz.kYyJL6z(ezDzCv6, vgE25n5N.bZnQgG(fArr)) || EffectDef_kpF3wsvz.kYyJL6z(ezDzCv6, vgE25n5N.Kw4VCW3(fArr));
                                    int vm8bbaTX = efpUr2.vm8bbaTX(PoseTrack_jBGSIfX.UgSSdblux);
                                    int i15 = vm8bbaTX != Integer.MIN_VALUE ? vm8bbaTX : 0;
                                    if (m2ofpog7 == m2ofpog72) {
                                        i2 = Math.max(efpUr2.ADIKda, efpUr.ADIKda);
                                        int i16 = efpUr.AAWjF6fH;
                                        int i17 = efpUr2.AAWjF6fH;
                                        max = i16 + i17;
                                        i3 = (i2 - efpUr2.ADIKda) / 2;
                                        i4 = i16 / 2;
                                        JYycKj = (i2 - efpUr.ADIKda) / 2;
                                        xfipftt.ADIKda = (i12 <= 0 || Ads_z) ? ModelVideoImportPipeline.JYycKj(i17 * ezDzCv6) : ModelVideoImportPipeline.JYycKj((i17 - (i15 * 2)) * ezDzCv6) + i15;
                                    } else {
                                        i2 = efpUr.ADIKda + efpUr2.ADIKda;
                                        max = Math.max(efpUr2.AAWjF6fH, efpUr.AAWjF6fH);
                                        i3 = efpUr.ADIKda / 2;
                                        i4 = (max - efpUr2.AAWjF6fH) / 2;
                                        JYycKj = (i12 <= 0 || Ads_z) ? ModelVideoImportPipeline.JYycKj(efpUr2.ADIKda * ezDzCv6) : ModelVideoImportPipeline.JYycKj((efpUr2.ADIKda - (i15 * 2)) * ezDzCv6) + i15;
                                        xfipftt.ADIKda = (max - efpUr.AAWjF6fH) / 2;
                                    }
                                    int i18 = i4;
                                    int i19 = i3;
                                    int i20 = JYycKj;
                                    jqluvkfrb.pCMOplmOO.ADIKda(i2);
                                    jqluvkfrb.ADIKda.ADIKda(max);
                                    return fcxfHPJn.Kw4VCW3(i2, max, lQieKsISC, new RKVTklf(efpUr2, i19, i18, efpUr, i20, xfipftt));
                                }
                            }
                            YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
                            Analytics_xd5R7wH.AAWjF6fH();
                        } else {
                            i13++;
                        }
                    } else {
                        YoWW48r.whjgU("Collection contains Ads_no element matching the predicate.");
                        Analytics_xd5R7wH.AAWjF6fH();
                    }
                }
                return null;
        }
    }
}
