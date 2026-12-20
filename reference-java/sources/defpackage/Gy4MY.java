package defpackage;

import android.graphics.PathMeasure;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Gy4MY {
    public static final LinkedHashMap f6rOkeW = new LinkedHashMap();

    public static bwkIqR8KT f6rOkeW(BR5hKZl9 bR5hKZl9) {
        Object next;
        int i;
        int Nz1TwXGk;
        int i2;
        int i3 = 0;
        if (bR5hKZl9 instanceof I3SCFW) {
            List list = ((I3SCFW) bR5hKZl9).f6rOkeW;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((TIe1hOChq) obj).whjgU() > 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    float EdgpIq = EffectDef_mkhcLAB.EdgpIq((TIe1hOChq) next);
                    do {
                        Object next2 = it.next();
                        float EdgpIq2 = EffectDef_mkhcLAB.EdgpIq((TIe1hOChq) next2);
                        if (Float.compare(EdgpIq, EdgpIq2) < 0) {
                            next = next2;
                            EdgpIq = EdgpIq2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            TIe1hOChq tIe1hOChq = (TIe1hOChq) next;
            if (tIe1hOChq != null) {
                boolean Ads_z = tIe1hOChq.whjgU;
                ArrayList arrayList2 = new ArrayList();
                List list2 = l2o9aG.f6rOkeW;
                int whjgU = tIe1hOChq.whjgU();
                ArrayList arrayList3 = new ArrayList(whjgU);
                for (int i4 = 0; i4 < whjgU; i4++) {
                    arrayList3.add(EffectDef_mkhcLAB.JDp16(tIe1hOChq, i4));
                }
                if (!arrayList3.isEmpty()) {
                    arrayList2.add(Float.valueOf(((SEssj) arrayList3.get(0)).f6rOkeW));
                    arrayList2.add(Float.valueOf(((SEssj) arrayList3.get(0)).whjgU));
                    int size = arrayList3.size();
                    int i5 = 0;
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        int i7 = i5 + 1;
                        if (i5 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        SEssj sEssj = (SEssj) obj2;
                        float f = sEssj.ezDzCv6;
                        float f2 = sEssj.pCMOplmOO;
                        float f3 = sEssj.HFMOOd6dn;
                        float f4 = sEssj.whjgU;
                        float f5 = sEssj.f6rOkeW;
                        int Ads_i8 = i3;
                        float f6 = sEssj.UgSSdblux;
                        float UI_f7 = sEssj.l844Z;
                        float f8 = sEssj.ul9uLJUM;
                        int UI_i9 = size;
                        float hypot = ((float) Math.hypot(f - f5, f8 - f4)) + ((float) Math.hypot(UI_f7 - f, f6 - f8)) + ((float) Math.hypot(f3 - UI_f7, f2 - f6));
                        if (sEssj.ezDzCv6()) {
                            Nz1TwXGk = 1;
                            i = 1;
                        } else {
                            i = 1;
                            Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(hypot / 4.0f), 1, 64);
                        }
                        int i10 = (Ads_z && i5 == arrayList3.size() - i) ? Nz1TwXGk - 1 : Nz1TwXGk;
                        if (i <= i10) {
                            while (true) {
                                float Ads_f9 = i2 / Nz1TwXGk;
                                float f10 = 1.0f - Ads_f9;
                                float f11 = f10 * f10 * f10;
                                float f12 = 3.0f * f10;
                                float f13 = f10 * f12 * Ads_f9;
                                float f14 = f12 * Ads_f9 * Ads_f9;
                                float f15 = Ads_f9 * Ads_f9 * Ads_f9;
                                arrayList2.add(Float.valueOf((f15 * f3) + (f14 * UI_f7) + (f13 * f) + (f11 * f5)));
                                arrayList2.add(Float.valueOf((f15 * f2) + (f14 * f6) + (f13 * f8) + (f11 * f4)));
                                i2 = i2 != i10 ? i2 + 1 : 1;
                            }
                        }
                        size = UI_i9;
                        i5 = i7;
                        i3 = Ads_i8;
                    }
                }
                int i11 = i3;
                if (arrayList2.size() < 4) {
                    return null;
                }
                float[] yAWRFT8N = BVWVeKmIb.yAWRFT8N(arrayList2);
                int length = yAWRFT8N.length / 2;
                if (length > 2048) {
                    int ceil = (int) Math.ceil(length / 2048.0f);
                    ArrayList arrayList4 = new ArrayList();
                    for (int i12 = i11; i12 < length; i12 += ceil) {
                        int i13 = i12 * 2;
                        arrayList4.add(Float.valueOf(yAWRFT8N[i13]));
                        arrayList4.add(Float.valueOf(yAWRFT8N[i13 + 1]));
                    }
                    float f16 = yAWRFT8N[yAWRFT8N.length - 2];
                    float f17 = yAWRFT8N[yAWRFT8N.length - 1];
                    if (((Number) arrayList4.get(arrayList4.size() - 2)).floatValue() != f16 || ((Number) arrayList4.get(arrayList4.size() - 1)).floatValue() != f17) {
                        arrayList4.add(Float.valueOf(f16));
                        arrayList4.add(Float.valueOf(f17));
                    }
                    yAWRFT8N = BVWVeKmIb.yAWRFT8N(arrayList4);
                }
                return new bwkIqR8KT(yAWRFT8N, Ads_z);
            }
        } else {
            float[] fArr = null;
            if (bR5hKZl9 instanceof dqe5KkZ) {
                dqe5KkZ dqe5kkz = (dqe5KkZ) bR5hKZl9;
                float f18 = dqe5kkz.l844Z;
                float f19 = dqe5kkz.UgSSdblux;
                float f20 = TimelineKeyframeEngine.ezDzCv6;
                if (f18 <= TimelineKeyframeEngine.ezDzCv6 || f19 <= TimelineKeyframeEngine.ezDzCv6) {
                    return null;
                }
                OEaAD ul9uLJUM = EffectDef_s4NUsDJA4.ul9uLJUM(dqe5kkz, f18, f19);
                if (ul9uLJUM == null) {
                    if (dqe5kkz.f6rOkeW != yToyNaXI.LINE) {
                        return null;
                    }
                    float f21 = f19 / 2.0f;
                    return new bwkIqR8KT(new float[]{TimelineKeyframeEngine.ezDzCv6, f21, f18, f21}, false);
                }
                PathMeasure pathMeasure = new PathMeasure(ul9uLJUM.f6rOkeW, false);
                float[] fArr2 = new float[2];
                float[] fArr3 = null;
                boolean z2 = false;
                while (true) {
                    float length2 = pathMeasure.getLength();
                    if (length2 > f20) {
                        z2 = pathMeasure.isClosed();
                        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk((int) Math.ceil(length2 / 2.0f), 8, 1024);
                        int i14 = z2 ? Nz1TwXGk2 : Nz1TwXGk2 + 1;
                        float[] fArr4 = new float[i14 * 2];
                        int i15 = 0;
                        while (i15 < i14) {
                            pathMeasure.getPosTan((i15 * length2) / Nz1TwXGk2, fArr2, fArr);
                            int i16 = i15 * 2;
                            fArr4[i16] = fArr2[0];
                            fArr4[i16 + 1] = fArr2[1];
                            i15++;
                            fArr = null;
                        }
                        f20 = length2;
                        fArr3 = fArr4;
                    }
                    if (!pathMeasure.nextContour()) {
                        break;
                    }
                    fArr = null;
                }
                if (fArr3 != null && fArr3.length >= 4) {
                    return new bwkIqR8KT(fArr3, z2);
                }
            }
        }
        return null;
    }
}
