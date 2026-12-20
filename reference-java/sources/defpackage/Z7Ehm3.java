package defpackage;

import java.Ads_io.File;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class Z7Ehm3 implements Comparator {
    public final /* synthetic */ int ADIKda;
    public static final Z7Ehm3 AAWjF6fH = new Z7Ehm3(0);
    public static final Z7Ehm3 QVd7WzeM = new Z7Ehm3(1);
    public static final Z7Ehm3 ETXmI = new Z7Ehm3(2);
    public static final Z7Ehm3 yzolvGg = new Z7Ehm3(3);
    public static final Z7Ehm3 LyrUgTu = new Z7Ehm3(4);

    public /* synthetic */ Z7Ehm3(int i) {
        this.ADIKda = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object, java.lang.Object[]] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.ADIKda) {
            case 0:
                WQHbpS wQHbpS = (WQHbpS) obj;
                WQHbpS wQHbpS2 = (WQHbpS) obj2;
                if (EffectDef_t4.VqSO4Lt(wQHbpS) && EffectDef_t4.VqSO4Lt(wQHbpS2)) {
                    MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(wQHbpS);
                    MKA2OqNGg tGbU5au2 = EffectDef_ts0.tGbU5au(wQHbpS2);
                    if (!EffectDef_kpF3wsvz.efpUr(tGbU5au, tGbU5au2)) {
                        MKA2OqNGg[] mKA2OqNGgArr = new MKA2OqNGg[16];
                        int i = 0;
                        while (tGbU5au != null) {
                            int i2 = i + 1;
                            if (mKA2OqNGgArr.length < i2) {
                                int length = mKA2OqNGgArr.length;
                                ?? r4 = new Object[Math.max(i2, length * 2)];
                                System.arraycopy(mKA2OqNGgArr, 0, r4, 0, length);
                                mKA2OqNGgArr = r4;
                            }
                            if (i != 0) {
                                System.arraycopy(mKA2OqNGgArr, 0, mKA2OqNGgArr, 0 + 1, i + 0);
                            }
                            mKA2OqNGgArr[0] = tGbU5au;
                            i++;
                            tGbU5au = tGbU5au.O6GpiiET();
                        }
                        MKA2OqNGg[] mKA2OqNGgArr2 = new MKA2OqNGg[16];
                        int i3 = 0;
                        while (tGbU5au2 != null) {
                            int i4 = i3 + 1;
                            if (mKA2OqNGgArr2.length < i4) {
                                int length2 = mKA2OqNGgArr2.length;
                                ?? MediaCodec_r42 = new Object[Math.max(i4, length2 * 2)];
                                System.arraycopy(mKA2OqNGgArr2, 0, MediaCodec_r42, 0, length2);
                                mKA2OqNGgArr2 = MediaCodec_r42;
                            }
                            if (i3 != 0) {
                                System.arraycopy(mKA2OqNGgArr2, 0, mKA2OqNGgArr2, 0 + 1, i3 + 0);
                            }
                            mKA2OqNGgArr2[0] = tGbU5au2;
                            i3++;
                            tGbU5au2 = tGbU5au2.O6GpiiET();
                        }
                        int min = Math.min(i - 1, i3 - 1);
                        if (min >= 0) {
                            int i5 = 0;
                            while (EffectDef_kpF3wsvz.efpUr(mKA2OqNGgArr[i5], mKA2OqNGgArr2[i5])) {
                                if (i5 != min) {
                                    i5++;
                                }
                            }
                            return EffectDef_kpF3wsvz.rDKpR1(mKA2OqNGgArr[i5].v1apS(), mKA2OqNGgArr2[i5].v1apS());
                        }
                        Analytics_xd5R7wH.UgSSdblux("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (EffectDef_t4.VqSO4Lt(wQHbpS)) {
                        return -1;
                    }
                    if (EffectDef_t4.VqSO4Lt(wQHbpS2)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                G47j96X pCMOplmOO = ((fREUByvd) obj).pCMOplmOO();
                G47j96X pCMOplmOO2 = ((fREUByvd) obj2).pCMOplmOO();
                int compare = Float.compare(pCMOplmOO.f6rOkeW, pCMOplmOO2.f6rOkeW);
                if (compare != 0) {
                    return compare;
                }
                int compare2 = Float.compare(pCMOplmOO.whjgU, pCMOplmOO2.whjgU);
                if (compare2 != 0) {
                    return compare2;
                }
                int compare3 = Float.compare(pCMOplmOO.ul9uLJUM, pCMOplmOO2.ul9uLJUM);
                return compare3 != 0 ? compare3 : Float.compare(pCMOplmOO.ezDzCv6, pCMOplmOO2.ezDzCv6);
            case 2:
                MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) obj;
                MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) obj2;
                int rDKpR1 = EffectDef_kpF3wsvz.rDKpR1(mKA2OqNGg2.LjzdkTaiR, mKA2OqNGg.LjzdkTaiR);
                return rDKpR1 != 0 ? rDKpR1 : EffectDef_kpF3wsvz.rDKpR1(mKA2OqNGg.hashCode(), mKA2OqNGg2.hashCode());
            case 3:
                G47j96X pCMOplmOO3 = ((fREUByvd) obj).pCMOplmOO();
                G47j96X pCMOplmOO4 = ((fREUByvd) obj2).pCMOplmOO();
                int compare4 = Float.compare(pCMOplmOO4.ezDzCv6, pCMOplmOO3.ezDzCv6);
                if (compare4 != 0) {
                    return compare4;
                }
                int compare5 = Float.compare(pCMOplmOO3.whjgU, pCMOplmOO4.whjgU);
                if (compare5 != 0) {
                    return compare5;
                }
                int compare6 = Float.compare(pCMOplmOO3.ul9uLJUM, pCMOplmOO4.ul9uLJUM);
                return compare6 != 0 ? compare6 : Float.compare(pCMOplmOO4.f6rOkeW, pCMOplmOO3.f6rOkeW);
            case 4:
                DataModel_yluye yluyeVar = (DataModel_yluye) obj;
                DataModel_yluye yluyeVar2 = (DataModel_yluye) obj2;
                int compare7 = Float.compare(((G47j96X) yluyeVar.ADIKda).whjgU, ((G47j96X) yluyeVar2.ADIKda).whjgU);
                return compare7 != 0 ? compare7 : Float.compare(((G47j96X) yluyeVar.ADIKda).ul9uLJUM, ((G47j96X) yluyeVar2.ADIKda).ul9uLJUM);
            case 5:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 6:
                return Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(((EMVySC3) obj).whjgU), Integer.valueOf(((EMVySC3) obj2).whjgU));
            case 7:
                return Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(((EMVySC3) obj).whjgU), Integer.valueOf(((EMVySC3) obj2).whjgU));
            case 8:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
            case 9:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((RjEJB) obj).f6rOkeW), Long.valueOf(((RjEJB) obj2).f6rOkeW));
            case 10:
                return Timeline_vOY1MgJ.yzolvGg((Long) ((DataModel_yluye) obj).ADIKda, (Long) ((DataModel_yluye) obj2).ADIKda);
            case 11:
                return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(((IT7vTij4) obj).UgSSdblux), Float.valueOf(((IT7vTij4) obj2).UgSSdblux));
            case 12:
                return Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(!((h47n5q) obj).ezDzCv6 ? 1 : 0), Integer.valueOf(!((h47n5q) obj2).ezDzCv6 ? 1 : 0));
            case 13:
                return Timeline_vOY1MgJ.yzolvGg((Long) ((Map.Entry) obj2).getValue(), (Long) ((Map.Entry) obj).getValue());
            case 14:
                return Timeline_vOY1MgJ.yzolvGg((Long) ((DataModel_yluye) obj).ADIKda, (Long) ((DataModel_yluye) obj2).ADIKda);
            case 15:
                return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(((nF7oh) obj).whjgU), Float.valueOf(((nF7oh) obj2).whjgU));
            case 16:
                return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(((YQP01l5q) obj).f6rOkeW), Float.valueOf(((YQP01l5q) obj2).f6rOkeW));
            case 17:
                return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(((YQP01l5q) obj).f6rOkeW), Float.valueOf(((YQP01l5q) obj2).f6rOkeW));
            case 18:
                MKA2OqNGg mKA2OqNGg3 = (MKA2OqNGg) obj;
                MKA2OqNGg mKA2OqNGg4 = (MKA2OqNGg) obj2;
                int rDKpR12 = EffectDef_kpF3wsvz.rDKpR1(mKA2OqNGg3.LjzdkTaiR, mKA2OqNGg4.LjzdkTaiR);
                return rDKpR12 != 0 ? rDKpR12 : EffectDef_kpF3wsvz.rDKpR1(mKA2OqNGg3.hashCode(), mKA2OqNGg4.hashCode());
            case 19:
                WewPgth wewPgth = ((PYCEQX6) obj).f6rOkeW.ezDzCv6;
                WewPgth wewPgth2 = WewPgth.ETXmI;
                return Timeline_vOY1MgJ.yzolvGg(Boolean.valueOf(wewPgth != wewPgth2), Boolean.valueOf(((PYCEQX6) obj2).f6rOkeW.ezDzCv6 != wewPgth2));
            case 20:
                return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(((vJ6fcA8) obj2).l844Z), Float.valueOf(((vJ6fcA8) obj).l844Z));
            case 21:
                return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(((VpoRol) obj2).l844Z), Float.valueOf(((VpoRol) obj).l844Z));
            case 22:
                return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(((VpoRol) obj).l844Z), Float.valueOf(((VpoRol) obj2).l844Z));
            case 23:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH), Long.valueOf(((AXn6vn2N) obj2).AAWjF6fH));
            case 24:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH), Long.valueOf(((AXn6vn2N) obj2).AAWjF6fH));
            case 25:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH), Long.valueOf(((AXn6vn2N) obj2).AAWjF6fH));
            case 26:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH), Long.valueOf(((AXn6vn2N) obj2).AAWjF6fH));
            case 27:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH), Long.valueOf(((AXn6vn2N) obj2).AAWjF6fH));
            case 28:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH), Long.valueOf(((AXn6vn2N) obj2).AAWjF6fH));
            default:
                return Timeline_vOY1MgJ.yzolvGg(Long.valueOf(((xG1gGP) obj).f6rOkeW), Long.valueOf(((xG1gGP) obj2).f6rOkeW));
        }
    }
}
