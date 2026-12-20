package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class GIicG {
    public static final List rGxYDgGQl = oq9Xze3p.w1oFEcp8(WewPgth.ADIKda, WewPgth.AAWjF6fH, WewPgth.yzolvGg);
    public final float[] AAWjF6fH;
    public final float[] ADIKda;
    public final float[] ETXmI;
    public final boolean[] HFMOOd6dn;
    public float K9OlLG;
    public List LyrUgTu;
    public final boolean[] QVd7WzeM;
    public final float[] UgSSdblux;
    public float[] VqSO4Lt;
    public final tjYvOs[] ezDzCv6;
    public final F6ohoFf f6rOkeW;
    public final float[] l844Z;
    public final boolean[] pCMOplmOO;
    public Ads_zlwsdO qLct9R1Ik;
    public final xTCUf4aI rj2oTU;
    public final float[] ul9uLJUM;
    public boolean wZgCypW;
    public final wCoRN whjgU;
    public Map yzolvGg;

    public GIicG(F6ohoFf f6ohoFf, int i) {
        int i2;
        f6ohoFf.getClass();
        this.f6rOkeW = f6ohoFf;
        wCoRN wcorn = f6ohoFf.f6rOkeW;
        this.whjgU = wcorn;
        tjYvOs[] tjyvosArr = (tjYvOs[]) ((Collection) P70L5.EdgpIq(Integer.valueOf(i), (Map) wcorn.QVd7WzeM)).toArray(new tjYvOs[0]);
        this.ezDzCv6 = tjyvosArr;
        float[] fArr = (float[]) wcorn.yzolvGg;
        this.ul9uLJUM = Arrays.copyOf(fArr, fArr.length);
        float[] fArr2 = (float[]) wcorn.LyrUgTu;
        this.l844Z = Arrays.copyOf(fArr2, fArr2.length);
        float[] fArr3 = (float[]) wcorn.wZgCypW;
        float[] copyOf = Arrays.copyOf(fArr3, fArr3.length);
        this.UgSSdblux = copyOf;
        int[] iArr = (int[]) wcorn.AAWjF6fH;
        this.HFMOOd6dn = new boolean[iArr.length];
        this.pCMOplmOO = new boolean[iArr.length];
        this.ADIKda = new float[32];
        this.AAWjF6fH = new float[((int[]) wcorn.K9OlLG).length * 16];
        this.QVd7WzeM = new boolean[iArr.length];
        this.ETXmI = new float[iArr.length * 16];
        this.yzolvGg = LQieKsISC.ADIKda;
        this.LyrUgTu = iSrlW8ZYG.ADIKda;
        this.VqSO4Lt = copyOf;
        for (tjYvOs tjyvos : tjyvosArr) {
            this.HFMOOd6dn[tjyvos.f6rOkeW] = true;
        }
        for (int i3 : (int[]) this.whjgU.ETXmI) {
            boolean[] zArr = this.pCMOplmOO;
            zArr[i3] = this.HFMOOd6dn[i3] || ((i2 = ((int[]) this.whjgU.AAWjF6fH)[i3]) >= 0 && zArr[i2]);
        }
        int length = ((int[]) this.whjgU.K9OlLG).length;
        for (int i4 = 0; i4 < length; i4++) {
            if (!this.pCMOplmOO[((int[]) this.whjgU.K9OlLG)[i4]]) {
                ezDzCv6(i4);
            }
        }
        this.rj2oTU = new xTCUf4aI(new GLRender_N2FX9(12, this));
    }

    public static final H2ruV f6rOkeW(GIicG gIicG, int i, float[] fArr, int i2) {
        float[] fArr2 = gIicG.VqSO4Lt;
        int i3 = (i2 * 4) + i;
        float f = fArr2[i3];
        float f2 = fArr2[i3 + 1];
        float f3 = fArr2[i3 + 2];
        return new H2ruV((fArr[8] * f3) + (fArr[4] * f2) + (fArr[0] * f), (fArr[9] * f3) + (fArr[5] * f2) + (fArr[1] * f), (fArr[10] * f3) + (fArr[6] * f2) + (fArr[2] * f));
    }

    public final void ezDzCv6(int i) {
        float[] fArr = this.VqSO4Lt;
        wCoRN wcorn = this.whjgU;
        int i2 = i * 16;
        AudioDecodeAAC_Merged.HyZdy(fArr, ((int[]) wcorn.K9OlLG)[i] * 16, (float[]) wcorn.VqSO4Lt, i2, this.ADIKda, 0);
        F6ohoFf f6ohoFf = this.f6rOkeW;
        float[] fArr2 = f6ohoFf.whjgU;
        float[] fArr3 = this.ADIKda;
        AudioDecodeAAC_Merged.HyZdy(fArr2, 0, fArr3, 0, fArr3, 16);
        AudioDecodeAAC_Merged.HyZdy(this.ADIKda, 16, f6ohoFf.ezDzCv6, 0, this.AAWjF6fH, i2);
        int i3 = i2;
        int i4 = i3 + 16;
        while (i3 < i4) {
            if (Math.abs(this.AAWjF6fH[i3]) > Float.MAX_VALUE) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return;
            }
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:195:0x03ef, code lost:
    
        if (r3.f6rOkeW(r15[1], r15[0]) == false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0414, code lost:
    
        if (r3.f6rOkeW(r15[1], r15[2]) != false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0419, code lost:
    
        if (r15.length == 1) goto L192;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x030b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x08ea  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0128  */
    /* JADX WARN: Type inference failed for: r10v32, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v33, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v34, types: [iSrlW8ZYG] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float[] ul9uLJUM(float f, Map map, List list) {
        boolean Ads_z;
        Ads_zlwsdO zlwsdo;
        float[] fArr;
        wCoRN wcorn;
        int i;
        float[] fArr2;
        int length;
        int i2;
        boolean z2;
        float[] fArr3;
        ArrayList arrayList;
        int i3;
        float[] fArr4;
        wCoRN wcorn2;
        boolean z3;
        GIicG gIicG;
        float f2;
        H2ruV UgSSdblux;
        int i4;
        DataModel_yluye yluyeVar;
        H2ruV h2ruV;
        Object qTFpCLH;
        int i5;
        ?? arrayList2;
        GIicG gIicG2;
        Iterator it;
        boolean[] zArr;
        Ads_zlwsdO zlwsdo2;
        float[] fArr5;
        int[] iArr;
        int i6;
        float[] fArr6;
        boolean Ads_z4;
        int i7;
        boolean[] zArr2;
        float[] fArr7;
        boolean[] zArr3;
        boolean[] zArr4;
        int Ads_i8;
        int UI_i9;
        Map map2 = map;
        if (Math.abs(f) > Float.MAX_VALUE) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        boolean efpUr = EffectDef_kpF3wsvz.efpUr(this.yzolvGg, map2);
        int i10 = 0;
        boolean z5 = this.wZgCypW && f == this.K9OlLG && efpUr;
        float[] fArr8 = this.AAWjF6fH;
        if (z5 && list.equals(this.LyrUgTu)) {
            return fArr8;
        }
        float[] fArr9 = this.UgSSdblux;
        boolean[] zArr5 = this.pCMOplmOO;
        float f3 = 1.0f;
        float f4 = TimelineKeyframeEngine.ezDzCv6;
        wCoRN wcorn3 = this.whjgU;
        H2ruV h2ruV2 = null;
        if (z5) {
            Ads_z = efpUr;
        } else {
            boolean[] zArr6 = this.HFMOOd6dn;
            int i11 = 16;
            float[] fArr10 = this.ETXmI;
            boolean[] zArr7 = this.QVd7WzeM;
            float[] fArr11 = this.l844Z;
            if (efpUr) {
                Ads_z = efpUr;
            } else {
                this.yzolvGg = map2;
                Ads_z = efpUr;
                vgE25n5N.vm8bbaTX(0, 14, (float[]) wcorn3.LyrUgTu, fArr11);
                vgE25n5N.vm8bbaTX(0, 14, (float[]) wcorn3.wZgCypW, fArr9);
                int[] iArr2 = (int[]) wcorn3.ETXmI;
                int length2 = iArr2.length;
                while (i10 < length2) {
                    int i12 = iArr2[i10];
                    int[] iArr3 = iArr2;
                    String str = ((String[]) wcorn3.qLct9R1Ik)[i12];
                    H2ruV h2ruV3 = str != null ? (H2ruV) map2.get(str) : null;
                    boolean z6 = (h2ruV3 == null || (h2ruV3.f6rOkeW == TimelineKeyframeEngine.ezDzCv6 && h2ruV3.whjgU == TimelineKeyframeEngine.ezDzCv6 && h2ruV3.ezDzCv6 == TimelineKeyframeEngine.ezDzCv6)) ? false : true;
                    zArr7[i12] = z6;
                    if (z6) {
                        if (h2ruV3 == null) {
                            Analytics_hLre3N.wZgCypW("Required value was null.");
                            return null;
                        }
                        Timeline_t78RT.nRQYckxJL(h2ruV3, fArr10, i12 * 16);
                    }
                    zArr5[i12] = zArr6[i12] || zArr7[i12] || ((UI_i9 = ((int[]) wcorn3.AAWjF6fH)[i12]) >= 0 && zArr5[UI_i9]);
                    i10++;
                    map2 = map;
                    iArr2 = iArr3;
                }
            }
            tjYvOs[] tjyvosArr = this.ezDzCv6;
            int length3 = tjyvosArr.length;
            int i13 = 0;
            while (true) {
                fArr5 = this.ul9uLJUM;
                tjYvOs[] tjyvosArr2 = tjyvosArr;
                if (i13 >= length3) {
                    break;
                }
                tjYvOs tjyvos = tjyvosArr2[i13];
                tjyvos.f6rOkeW(f, fArr5, (tjyvos.f6rOkeW * 10) + tjyvos.pCMOplmOO);
                i13++;
                tjyvosArr = tjyvosArr2;
                length3 = length3;
            }
            int i14 = 10;
            int[] iArr4 = (int[]) wcorn3.ETXmI;
            int length4 = iArr4.length;
            int i15 = 0;
            while (i15 < length4) {
                int i16 = iArr4[i15];
                if (zArr6[i16]) {
                    iArr = iArr4;
                    i6 = length4;
                    AudioDecodeAAC_Merged.NypfFTf(i16 * 10, i16 * 16, fArr5, fArr11);
                } else {
                    iArr = iArr4;
                    i6 = length4;
                    if (zArr7[i16]) {
                        int i17 = i16 * 16;
                        fArr6 = fArr10;
                        vgE25n5N.A05T2PMh((float[]) wcorn3.LyrUgTu, fArr11, i17, i17, i17 + 16);
                        if (zArr7[i16]) {
                            Ads_z4 = z5;
                            i7 = i15;
                            zArr2 = zArr6;
                        } else {
                            boolean z7 = ((boolean[]) wcorn3.rj2oTU)[i16];
                            float[] fArr12 = this.ADIKda;
                            if (z7) {
                                int i18 = i16 * 16;
                                fArr11.getClass();
                                fArr6.getClass();
                                fArr12.getClass();
                                Ads_z4 = z5;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= 3) {
                                        break;
                                    }
                                    int i20 = i15;
                                    boolean[] zArr8 = zArr6;
                                    float f5 = 0.0f;
                                    int DataModel_i21 = 0;
                                    for (int i22 = 3; DataModel_i21 < i22; i22 = 3) {
                                        float f6 = fArr11[H6OWkXZ5h.l844Z(i19, 4, i18, DataModel_i21)];
                                        f5 += f6 * f6;
                                        DataModel_i21++;
                                    }
                                    fArr12[i19 + 16] = (float) Math.sqrt(f5);
                                    i19++;
                                    i15 = i20;
                                    zArr6 = zArr8;
                                }
                                i7 = i15;
                                zArr2 = zArr6;
                                float UI_f7 = fArr11[i18];
                                float f8 = fArr11[i18 + 5];
                                float Ads_f9 = fArr11[i18 + 10];
                                float f10 = f8 * Ads_f9;
                                float f11 = fArr11[i18 + 9];
                                float f12 = fArr11[i18 + 6];
                                float whjgU = x81uH1X.whjgU(f11, f12, f10, UI_f7);
                                float f13 = fArr11[i18 + 4];
                                float f14 = fArr11[i18 + 1];
                                float f15 = fArr11[i18 + 2];
                                if ((((f14 * f12) - (f8 * f15)) * fArr11[i18 + 8]) + (whjgU - (((Ads_f9 * f14) - (f11 * f15)) * f13)) < TimelineKeyframeEngine.ezDzCv6) {
                                    fArr12[i11] = -fArr12[i11];
                                }
                                int i23 = 0;
                                while (true) {
                                    Ads_i8 = 3;
                                    if (i23 >= 3) {
                                        break;
                                    }
                                    int i24 = 0;
                                    while (i24 < Ads_i8) {
                                        float f16 = fArr12[i23 + 16];
                                        int i25 = i23 * 4;
                                        fArr12[i25 + i24] = Math.abs(f16) > 1.0E-12f ? fArr11[(i25 + i18) + i24] / f16 : i24 == i23 ? 1.0f : 0.0f;
                                        i24++;
                                        Ads_i8 = 3;
                                    }
                                    i23++;
                                }
                                int i26 = 0;
                                while (i26 < Ads_i8) {
                                    int i27 = 0;
                                    while (i27 < Ads_i8) {
                                        boolean[] zArr9 = zArr5;
                                        boolean[] zArr10 = zArr7;
                                        int i28 = 0;
                                        double d = 0.0d;
                                        while (i28 < Ads_i8) {
                                            d += fArr12[(i28 * 4) + i27] * fArr6[H6OWkXZ5h.l844Z(i26, 4, i18, i28)];
                                            i28++;
                                            fArr8 = fArr8;
                                            Ads_i8 = 3;
                                        }
                                        fArr11[H6OWkXZ5h.l844Z(i26, 4, i18, i27)] = ((float) d) * fArr12[i26 + 16];
                                        i27++;
                                        zArr5 = zArr9;
                                        zArr7 = zArr10;
                                        fArr8 = fArr8;
                                        Ads_i8 = 3;
                                    }
                                    i26++;
                                    Ads_i8 = 3;
                                }
                            } else {
                                Ads_z4 = z5;
                                i7 = i15;
                                zArr2 = zArr6;
                                fArr7 = fArr8;
                                zArr4 = zArr5;
                                zArr3 = zArr7;
                                int i29 = i16 * 10;
                                int i30 = i16 * 16;
                                fArr5.getClass();
                                fArr11.getClass();
                                fArr6.getClass();
                                fArr12.getClass();
                                vgE25n5N.A05T2PMh(fArr5, fArr12, 0, i29, i29 + 10);
                                int i31 = i14;
                                for (int i32 = 7; i32 < i31; i32++) {
                                    fArr12[i32] = 1.0f;
                                }
                                int i33 = i11;
                                AudioDecodeAAC_Merged.NypfFTf(0, i33, fArr12, fArr12);
                                int i34 = 0;
                                while (true) {
                                    int i35 = 3;
                                    if (i34 >= 3) {
                                        break;
                                    }
                                    int i36 = 0;
                                    while (true) {
                                        float[] fArr13 = fArr12;
                                        if (i36 < i35) {
                                            double d2 = 0.0d;
                                            int i37 = 0;
                                            while (i37 < i35) {
                                                d2 += fArr13[H6OWkXZ5h.l844Z(i37, 4, i33, i36)] * fArr6[H6OWkXZ5h.l844Z(i34, 4, i30, i37)];
                                                i37++;
                                                i33 = 16;
                                                i35 = 3;
                                            }
                                            fArr11[H6OWkXZ5h.l844Z(i34, 4, i30, i36)] = ((float) d2) * fArr5[i29 + 7 + i34];
                                            i36++;
                                            fArr12 = fArr13;
                                            i33 = 16;
                                            i35 = 3;
                                        }
                                    }
                                    i34++;
                                    i33 = 16;
                                }
                                if (zArr4[i16]) {
                                    int i38 = ((int[]) wcorn3.AAWjF6fH)[i16];
                                    if (i38 < 0) {
                                        int i39 = i16 * 16;
                                        vgE25n5N.A05T2PMh(fArr11, fArr9, i39, i39, i39 + 16);
                                    } else {
                                        int i40 = i38 * 16;
                                        int i41 = i16 * 16;
                                        fArr9.getClass();
                                        fArr11.getClass();
                                        int i42 = 0;
                                        while (true) {
                                            if (i42 < 4) {
                                                int i43 = 0;
                                                for (int i44 = 4; i43 < i44; i44 = 4) {
                                                    double d3 = 0.0d;
                                                    for (int i45 = 0; i45 < i44; i45++) {
                                                        d3 += fArr9[H6OWkXZ5h.l844Z(i45, i44, i40, i43)] * fArr11[H6OWkXZ5h.l844Z(i42, i44, i41, i45)];
                                                    }
                                                    fArr9[H6OWkXZ5h.l844Z(i42, i44, i41, i43)] = (float) d3;
                                                    i43++;
                                                }
                                                i42++;
                                            }
                                        }
                                    }
                                }
                                i15 = i7 + 1;
                                iArr4 = iArr;
                                length4 = i6;
                                fArr10 = fArr6;
                                z5 = Ads_z4;
                                zArr6 = zArr2;
                                zArr5 = zArr4;
                                zArr7 = zArr3;
                                fArr8 = fArr7;
                                i14 = 10;
                                i11 = 16;
                            }
                        }
                        fArr7 = fArr8;
                        zArr4 = zArr5;
                        zArr3 = zArr7;
                        if (zArr4[i16]) {
                        }
                        i15 = i7 + 1;
                        iArr4 = iArr;
                        length4 = i6;
                        fArr10 = fArr6;
                        z5 = Ads_z4;
                        zArr6 = zArr2;
                        zArr5 = zArr4;
                        zArr7 = zArr3;
                        fArr8 = fArr7;
                        i14 = 10;
                        i11 = 16;
                    }
                }
                fArr6 = fArr10;
                if (zArr7[i16]) {
                }
                fArr7 = fArr8;
                zArr4 = zArr5;
                zArr3 = zArr7;
                if (zArr4[i16]) {
                }
                i15 = i7 + 1;
                iArr4 = iArr;
                length4 = i6;
                fArr10 = fArr6;
                z5 = Ads_z4;
                zArr6 = zArr2;
                zArr5 = zArr4;
                zArr7 = zArr3;
                fArr8 = fArr7;
                i14 = 10;
                i11 = 16;
            }
        }
        boolean z8 = z5;
        float[] fArr14 = fArr8;
        boolean[] zArr11 = zArr5;
        if (!list.isEmpty() || ((zlwsdo2 = this.qLct9R1Ik) != null && zlwsdo2.ADIKda)) {
            Ads_zlwsdO zlwsdo3 = this.qLct9R1Ik;
            if (zlwsdo3 == null) {
                zlwsdo3 = new Ads_zlwsdO(this);
                this.qLct9R1Ik = zlwsdo3;
            }
            zlwsdo = zlwsdo3;
        } else {
            zlwsdo = null;
        }
        if (zlwsdo != null) {
            boolean[] zArr12 = (boolean[]) zlwsdo.ETXmI;
            float[] fArr15 = (float[]) zlwsdo.AAWjF6fH;
            GIicG gIicG3 = (GIicG) zlwsdo.qLct9R1Ik;
            boolean[] zArr13 = gIicG3.QVd7WzeM;
            float[] fArr16 = gIicG3.UgSSdblux;
            System.arraycopy(zArr12, 0, (boolean[]) zlwsdo.yzolvGg, 0, zArr12.length);
            Arrays.fill(zArr12, 0, zArr12.length, false);
            zlwsdo.ADIKda = false;
            ArrayList arrayList3 = new ArrayList(list.size());
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ziZyFV zizyfv = (ziZyFV) it2.next();
                WewPgth wewPgth = zizyfv.ezDzCv6;
                List list2 = zizyfv.ul9uLJUM;
                if (rGxYDgGQl.contains(wewPgth) && zizyfv.yzolvGg > TimelineKeyframeEngine.ezDzCv6) {
                    int size = list2.size();
                    int[] iArr5 = new int[size];
                    int i46 = 0;
                    while (true) {
                        if (i46 >= size) {
                            it = it2;
                            zArr = zArr13;
                            break;
                        }
                        it = it2;
                        zArr = zArr13;
                        Integer num = (Integer) ((HashMap) zlwsdo.wZgCypW).get(list2.get(i46));
                        if (num == null) {
                            iArr5 = null;
                            break;
                        }
                        iArr5[i46] = num.intValue();
                        i46++;
                        it2 = it;
                        zArr13 = zArr;
                    }
                    if (iArr5 != null) {
                        int ordinal = zizyfv.ezDzCv6.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                if (iArr5.length != 1) {
                                    if (iArr5.length == 2) {
                                    }
                                }
                                arrayList3.add(new bsvVvvMf(zizyfv, iArr5));
                            } else if (iArr5.length == 3) {
                                if (zlwsdo.f6rOkeW(iArr5[0], iArr5[1])) {
                                }
                            }
                        }
                    }
                    it2 = it;
                    zArr13 = zArr;
                }
            }
            boolean[] zArr14 = zArr13;
            if (arrayList3.size() > 1) {
                ZX2rm3VDs.CaRhJh1(arrayList3, new pLeqNID(17, new pLeqNID(16, zlwsdo)));
            }
            int size2 = arrayList3.size();
            boolean z9 = false;
            int i47 = 0;
            while (i47 < size2) {
                Object obj = arrayList3.get(i47);
                int i48 = i47 + 1;
                bsvVvvMf bsvvvvmf = (bsvVvvMf) obj;
                if (z9) {
                    z2 = z9;
                } else {
                    vgE25n5N.vm8bbaTX(0, 14, fArr16, fArr15);
                    z2 = true;
                }
                int[] iArr6 = bsvvvvmf.whjgU;
                ziZyFV zizyfv2 = bsvvvvmf.f6rOkeW;
                WewPgth wewPgth2 = zizyfv2.ezDzCv6;
                float f17 = zizyfv2.yzolvGg;
                int i49 = size2;
                H2ruV h2ruV4 = zizyfv2.pCMOplmOO;
                int ordinal2 = wewPgth2.ordinal();
                if (ordinal2 != 0) {
                    fArr3 = fArr16;
                    arrayList = arrayList3;
                    if (ordinal2 != 1) {
                        int i50 = iArr6[0];
                        int DataModel_i51 = 1 < iArr6.length ? iArr6[1] : -1;
                        try {
                            qTFpCLH = zizyfv2.VqSO4Lt.UgSSdblux();
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                            qTFpCLH = h2ruV2;
                        }
                        H2ruV h2ruV5 = (H2ruV) qTFpCLH;
                        if (h2ruV5 == null) {
                            gIicG2 = gIicG3;
                            i3 = i48;
                            fArr4 = fArr9;
                            z3 = z2;
                        } else {
                            if (zArr14[i50]) {
                                int UI_i52 = i50 * 16;
                                i3 = i48;
                                fArr4 = fArr9;
                                z3 = z2;
                                i5 = 2;
                                h2ruV5 = new H2ruV(Ads_zlwsdO.ADIKda(gIicG3, UI_i52, h2ruV5, 0), Ads_zlwsdO.ADIKda(gIicG3, UI_i52, h2ruV5, 1), Ads_zlwsdO.ADIKda(gIicG3, UI_i52, h2ruV5, 2));
                            } else {
                                i3 = i48;
                                fArr4 = fArr9;
                                z3 = z2;
                                i5 = 2;
                            }
                            if (DataModel_i51 >= 0) {
                                arrayList2 = new ArrayList(i5);
                                wCoRN wcorn4 = gIicG3.whjgU;
                                int[] iArr7 = (int[]) wcorn4.AAWjF6fH;
                                int[] iArr8 = (int[]) wcorn4.AAWjF6fH;
                                int i53 = iArr7[i50];
                                int i54 = 0;
                                while (i53 >= 0) {
                                    int i55 = i54 + 1;
                                    if (i54 >= iArr8.length) {
                                        break;
                                    }
                                    if (zArr14[i53]) {
                                        arrayList2.add(Integer.valueOf(i53));
                                    }
                                    if (i53 == DataModel_i51) {
                                        break;
                                    }
                                    i53 = iArr8[i53];
                                    i54 = i55;
                                }
                            } else {
                                arrayList2 = iSrlW8ZYG.ADIKda;
                            }
                            H2ruV whjgU2 = zlwsdo.whjgU(i50, h2ruV5);
                            if (whjgU2 != null) {
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    whjgU2 = zlwsdo.l844Z(((Number) it3.next()).intValue(), whjgU2, true);
                                }
                                H2ruV ezDzCv6 = zlwsdo.ezDzCv6(i50);
                                for (Iterator it4 = arrayList2.iterator(); it4.hasNext(); it4 = it4) {
                                    int intValue = ((Number) it4.next()).intValue();
                                    ezDzCv6 = zlwsdo.ezDzCv6(intValue).ul9uLJUM(zlwsdo.l844Z(intValue, ezDzCv6.ezDzCv6(zlwsdo.ezDzCv6(intValue)), true));
                                }
                                H2ruV ezDzCv62 = Timeline_t78RT.UhKhm3qDn(gIicG3.f6rOkeW.ezDzCv6, h2ruV4).ezDzCv6(ezDzCv6);
                                double[] kYyJL6z = Timeline_t78RT.kYyJL6z(whjgU2, ezDzCv62, h2ruV2);
                                double wZgCypW = Timeline_t78RT.wZgCypW(kYyJL6z);
                                if (wZgCypW > 1.0E-6d) {
                                    double d4 = 90.0d / wZgCypW;
                                    gIicG2 = gIicG3;
                                    double[] w1oFEcp8 = Timeline_t78RT.w1oFEcp8(Math.min(1.0d, d4) * (f17 / 100.0d), kYyJL6z);
                                    float f18 = ezDzCv62.f6rOkeW;
                                    float f19 = ezDzCv62.whjgU;
                                    float f20 = ezDzCv62.ezDzCv6;
                                    H2ruV ul9uLJUM = ezDzCv6.ul9uLJUM(Timeline_t78RT.Je7HgT(w1oFEcp8, whjgU2).l844Z((float) Math.sqrt((f20 * f20) + (f19 * f19) + (f18 * f18))));
                                    if (DataModel_i51 >= 0) {
                                        Timeline_t78RT.rinpGNjq6(fArr15, DataModel_i51 * 16, Timeline_t78RT.w1oFEcp8(0.4d, w1oFEcp8));
                                        zlwsdo.pCMOplmOO(DataModel_i51);
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
                                        while (listIterator.hasPrevious()) {
                                            int intValue2 = ((Number) listIterator.previous()).intValue();
                                            ul9uLJUM = zlwsdo.ezDzCv6(intValue2).ul9uLJUM(zlwsdo.l844Z(intValue2, ul9uLJUM.ezDzCv6(zlwsdo.ezDzCv6(intValue2)), false));
                                        }
                                    }
                                    H2ruV whjgU3 = zlwsdo.whjgU(i50, h2ruV5);
                                    if (whjgU3 != null) {
                                        int i56 = i50 * 16;
                                        double[] kYyJL6z2 = Timeline_t78RT.kYyJL6z(whjgU3, ul9uLJUM.ezDzCv6(zlwsdo.ezDzCv6(i50)), null);
                                        double wZgCypW2 = Timeline_t78RT.wZgCypW(kYyJL6z2);
                                        if (wZgCypW2 > 90.0d) {
                                            kYyJL6z2 = Timeline_t78RT.w1oFEcp8(90.0d / wZgCypW2, kYyJL6z2);
                                        }
                                        Timeline_t78RT.rinpGNjq6(fArr15, i56, kYyJL6z2);
                                        zlwsdo.pCMOplmOO(i50);
                                    }
                                }
                            }
                            gIicG2 = gIicG3;
                        }
                        wcorn2 = wcorn3;
                        gIicG = gIicG2;
                    } else {
                        GIicG gIicG4 = gIicG3;
                        i3 = i48;
                        fArr4 = fArr9;
                        z3 = z2;
                        int i57 = iArr6[0];
                        int i58 = iArr6[1];
                        int i59 = iArr6[2];
                        float[] fArr17 = (float[]) zlwsdo.QVd7WzeM;
                        H2ruV ezDzCv63 = zlwsdo.ezDzCv6(i57);
                        H2ruV ezDzCv64 = zlwsdo.ezDzCv6(i58);
                        H2ruV ezDzCv65 = zlwsdo.ezDzCv6(i59);
                        H2ruV UhKhm3qDn = Timeline_t78RT.UhKhm3qDn(gIicG4.f6rOkeW.ezDzCv6, h2ruV4);
                        H2ruV UhKhm3qDn2 = Timeline_t78RT.UhKhm3qDn(gIicG4.f6rOkeW.ezDzCv6, zizyfv2.ADIKda);
                        H2ruV ezDzCv66 = ezDzCv64.ezDzCv6(ezDzCv63);
                        H2ruV ezDzCv67 = ezDzCv65.ezDzCv6(ezDzCv64);
                        wcorn2 = wcorn3;
                        float sqrt = (float) Math.sqrt(Timeline_t78RT.wDcZsq(ezDzCv66, ezDzCv66));
                        float sqrt2 = (float) Math.sqrt(Timeline_t78RT.wDcZsq(ezDzCv67, ezDzCv67));
                        float f21 = sqrt + sqrt2;
                        float f22 = f21 * 1.0E-4f;
                        if (Math.min(sqrt, sqrt2) <= Math.max(2.0f * f22, 1.0E-9f)) {
                            i4 = i59;
                            yluyeVar = null;
                        } else {
                            H2ruV ezDzCv68 = UhKhm3qDn.ezDzCv6(ezDzCv63);
                            float sqrt3 = (float) Math.sqrt(Timeline_t78RT.wDcZsq(ezDzCv68, ezDzCv68));
                            if (sqrt3 > f22) {
                                UgSSdblux = ezDzCv68.l844Z(f3 / sqrt3);
                                f2 = f22;
                            } else {
                                H2ruV ezDzCv69 = ezDzCv65.ezDzCv6(ezDzCv63);
                                f2 = f22;
                                UgSSdblux = ((float) Math.sqrt((double) Timeline_t78RT.wDcZsq(ezDzCv69, ezDzCv69))) > Math.max(f2, 1.0E-9f) ? ezDzCv65.ezDzCv6(ezDzCv63).UgSSdblux() : ezDzCv66.UgSSdblux();
                            }
                            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(sqrt3, Math.abs(sqrt - sqrt2) + f2, f21 - f2);
                            H2ruV YjE2wtb2 = Timeline_t78RT.YjE2wtb2(f2, UgSSdblux, UhKhm3qDn2.ezDzCv6(ezDzCv63));
                            if (YjE2wtb2 == null && (YjE2wtb2 = Timeline_t78RT.YjE2wtb2(f2, UgSSdblux, ezDzCv66)) == null) {
                                if (Math.abs(UgSSdblux.f6rOkeW) < 0.9f) {
                                    float f23 = f4;
                                    h2ruV = new H2ruV(f3, f23, f23);
                                } else {
                                    float f24 = f4;
                                    h2ruV = new H2ruV(f24, f3, f24);
                                }
                                YjE2wtb2 = UgSSdblux.whjgU(h2ruV).UgSSdblux();
                            }
                            i4 = i59;
                            H2ruV ul9uLJUM2 = ezDzCv63.ul9uLJUM(UgSSdblux.l844Z(sqrt * EffectDef_p54LN8d.j8bBm6Bc((((j8bBm6Bc * j8bBm6Bc) + (sqrt * sqrt)) - (sqrt2 * sqrt2)) / ((2.0f * sqrt) * j8bBm6Bc), -1.0f, 1.0f))).ul9uLJUM(YjE2wtb2.l844Z(((float) Math.sqrt(Math.max(TimelineKeyframeEngine.ezDzCv6, 1.0f - (r11 * r11)))) * sqrt));
                            H2ruV ul9uLJUM3 = ezDzCv63.ul9uLJUM(UgSSdblux.l844Z(j8bBm6Bc));
                            H2ruV whjgU4 = UgSSdblux.whjgU(YjE2wtb2);
                            double[] kYyJL6z3 = Timeline_t78RT.kYyJL6z(ezDzCv66, ul9uLJUM2.ezDzCv6(ezDzCv63), whjgU4);
                            double[] dArr = {-kYyJL6z3[0], -kYyJL6z3[1], -kYyJL6z3[2], kYyJL6z3[3]};
                            yluyeVar = new DataModel_yluye(kYyJL6z3, Timeline_t78RT.kYyJL6z(ezDzCv67, Timeline_t78RT.Je7HgT(dArr, ul9uLJUM3.ezDzCv6(ul9uLJUM2)), Timeline_t78RT.Je7HgT(dArr, whjgU4)));
                        }
                        if (yluyeVar != null) {
                            double[] dArr2 = (double[]) yluyeVar.ADIKda;
                            double[] dArr3 = (double[]) yluyeVar.AAWjF6fH;
                            double d5 = f17 / 100.0d;
                            double[] w1oFEcp82 = Timeline_t78RT.w1oFEcp8(d5, dArr2);
                            double[] BeCsUfuE = Graphics_k91.BeCsUfuE(Graphics_k91.BeCsUfuE(w1oFEcp82, Timeline_t78RT.w1oFEcp8(d5, dArr3)), Graphics_k91.wDcZsq(w1oFEcp82));
                            int i60 = 0;
                            while (true) {
                                if (i60 >= 3) {
                                    break;
                                }
                                int i61 = 0;
                                for (int i62 = 3; i61 < i62; i62 = 3) {
                                    fArr17[(i60 * 3) + i61] = fArr15[H6OWkXZ5h.l844Z(i60, 4, i4 * 16, i61)];
                                    i61++;
                                }
                                i60++;
                            }
                            Timeline_t78RT.rinpGNjq6(fArr15, i57 * 16, w1oFEcp82);
                            zlwsdo.pCMOplmOO(i57);
                            Timeline_t78RT.rinpGNjq6(fArr15, i58 * 16, BeCsUfuE);
                            zlwsdo.pCMOplmOO(i58);
                            for (int i63 = 0; i63 < 3; i63++) {
                                for (int i64 = 0; i64 < 3; i64++) {
                                    fArr15[H6OWkXZ5h.l844Z(i63, 4, i4 * 16, i64)] = fArr17[(i63 * 3) + i64];
                                }
                            }
                            if (d5 < 1.0d) {
                                Timeline_t78RT.rinpGNjq6(fArr15, i4 * 16, Timeline_t78RT.w1oFEcp8(1.0d - d5, Graphics_k91.BeCsUfuE(BeCsUfuE, w1oFEcp82)));
                            }
                            zlwsdo.pCMOplmOO(i4);
                        }
                        gIicG = gIicG4;
                        f4 = TimelineKeyframeEngine.ezDzCv6;
                    }
                } else {
                    fArr3 = fArr16;
                    arrayList = arrayList3;
                    i3 = i48;
                    fArr4 = fArr9;
                    wcorn2 = wcorn3;
                    z3 = z2;
                    int i65 = iArr6[0];
                    gIicG = gIicG3;
                    H2ruV qLct9R1Ik = Timeline_t78RT.qLct9R1Ik(gIicG.f6rOkeW.ezDzCv6, h2ruV4.l844Z(f17 / 100.0f));
                    float f25 = qLct9R1Ik.ezDzCv6;
                    float f26 = qLct9R1Ik.whjgU;
                    float f27 = qLct9R1Ik.f6rOkeW;
                    f4 = TimelineKeyframeEngine.ezDzCv6;
                    if (f27 != TimelineKeyframeEngine.ezDzCv6 || f26 != TimelineKeyframeEngine.ezDzCv6 || f25 != TimelineKeyframeEngine.ezDzCv6) {
                        int i66 = i65 * 16;
                        int i67 = i66 + 12;
                        fArr15[i67] = fArr15[i67] + f27;
                        int i68 = i66 + 13;
                        fArr15[i68] = fArr15[i68] + f26;
                        int i69 = i66 + 14;
                        fArr15[i69] = fArr15[i69] + f25;
                        zlwsdo.pCMOplmOO(i65);
                    }
                }
                gIicG3 = gIicG;
                size2 = i49;
                fArr16 = fArr3;
                arrayList3 = arrayList;
                i47 = i3;
                fArr9 = fArr4;
                z9 = z3;
                wcorn3 = wcorn2;
                f3 = 1.0f;
                h2ruV2 = null;
            }
            float[] fArr18 = fArr16;
            fArr = fArr9;
            wcorn = wcorn3;
            i = 0;
            if (!z9) {
                fArr15 = fArr18;
            }
            if (fArr15 != null) {
                fArr2 = fArr15;
                this.VqSO4Lt = fArr2;
                wCoRN wcorn5 = wcorn;
                length = ((int[]) wcorn5.K9OlLG).length;
                for (i2 = i; i2 < length; i2++) {
                    int i70 = ((int[]) wcorn5.K9OlLG)[i2];
                    if ((!z8 && (!Ads_z || zArr11[i70])) || (zlwsdo != null && (((boolean[]) zlwsdo.ETXmI)[i70] || ((boolean[]) zlwsdo.yzolvGg)[i70]))) {
                        ezDzCv6(i2);
                    }
                }
                this.wZgCypW = true;
                this.K9OlLG = f;
                this.LyrUgTu = list;
                return fArr14;
            }
        } else {
            fArr = fArr9;
            wcorn = wcorn3;
            i = 0;
        }
        fArr2 = fArr;
        this.VqSO4Lt = fArr2;
        wCoRN wcorn52 = wcorn;
        length = ((int[]) wcorn52.K9OlLG).length;
        while (i2 < length) {
        }
        this.wZgCypW = true;
        this.K9OlLG = f;
        this.LyrUgTu = list;
        return fArr14;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HashMap whjgU(Collection collection, HashMap hashMap) {
        Iterator it;
        Object qTFpCLH;
        tCN3uD tcn3ud;
        float[] fArr = this.f6rOkeW.whjgU;
        int i = 2;
        HashMap hashMap2 = new HashMap(collection.size() * 2);
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Integer num = (Integer) ((Map) this.rj2oTU.getValue()).get(str);
            if (num != null) {
                int intValue = num.intValue();
                int i2 = intValue * 16;
                H2ruV f6rOkeW = f6rOkeW(this, i2, fArr, 0);
                H2ruV f6rOkeW2 = f6rOkeW(this, i2, fArr, 1);
                float f = f6rOkeW2.ezDzCv6;
                float f2 = f6rOkeW2.whjgU;
                float f3 = f6rOkeW2.f6rOkeW;
                H2ruV f6rOkeW3 = f6rOkeW(this, i2, fArr, i);
                try {
                    H2ruV UgSSdblux = f6rOkeW.UgSSdblux();
                    H2ruV UgSSdblux2 = f6rOkeW2.ezDzCv6(UgSSdblux.l844Z((UgSSdblux.ezDzCv6 * f) + (UgSSdblux.whjgU * f2) + (UgSSdblux.f6rOkeW * f3))).UgSSdblux();
                    H2ruV whjgU = UgSSdblux.whjgU(UgSSdblux2);
                    float f4 = f6rOkeW.f6rOkeW;
                    float f5 = f6rOkeW3.ezDzCv6;
                    float f6 = f2 * f5;
                    it = it2;
                    try {
                        float UI_f7 = f6rOkeW3.whjgU;
                        float whjgU2 = x81uH1X.whjgU(f, UI_f7, f6, f4);
                        float f8 = f6rOkeW.whjgU;
                        float Ads_f9 = f6rOkeW3.f6rOkeW;
                        float f10 = (((f3 * UI_f7) - (f2 * Ads_f9)) * f6rOkeW.ezDzCv6) + (whjgU2 - (((f5 * f3) - (f * Ads_f9)) * f8));
                        float[] fArr2 = this.VqSO4Lt;
                        H2ruV UhKhm3qDn = Timeline_t78RT.UhKhm3qDn(fArr, new H2ruV(fArr2[i2 + 12], fArr2[i2 + 13], fArr2[i2 + 14]));
                        if (f10 < TimelineKeyframeEngine.ezDzCv6) {
                            whjgU = whjgU.l844Z(-1.0f);
                        }
                        qTFpCLH = new tCN3uD(UhKhm3qDn, UgSSdblux, UgSSdblux2, whjgU);
                    } catch (Throwable th) {
                        th = th;
                        qTFpCLH = new DataModel_QTFpCLH(th);
                        if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        }
                        tcn3ud = (tCN3uD) qTFpCLH;
                        if (tcn3ud != null) {
                        }
                        it2 = it;
                        i = 2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    it = it2;
                }
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                    qTFpCLH = null;
                }
                tcn3ud = (tCN3uD) qTFpCLH;
                if (tcn3ud != null) {
                    hashMap2.put(str, tcn3ud);
                    wCoRN wcorn = this.whjgU;
                    int[] iArr = (int[]) wcorn.AAWjF6fH;
                    String[] strArr = (String[]) wcorn.qLct9R1Ik;
                    int i3 = iArr[intValue];
                    int i4 = 0;
                    while (i3 >= 0 && strArr[i3] == null) {
                        int i5 = i4 + 1;
                        int[] iArr2 = (int[]) wcorn.AAWjF6fH;
                        if (i4 >= iArr2.length) {
                            break;
                        }
                        i3 = iArr2[i3];
                        i4 = i5;
                    }
                    if (i3 >= 0 && strArr[i3] != null) {
                        float[] fArr3 = this.VqSO4Lt;
                        int i6 = i3 * 16;
                        hashMap.put(str, Timeline_t78RT.UhKhm3qDn(fArr, new H2ruV(fArr3[i6 + 12], fArr3[i6 + 13], fArr3[i6 + 14])));
                    }
                }
                it2 = it;
            }
            i = 2;
        }
        return hashMap2;
    }
}
