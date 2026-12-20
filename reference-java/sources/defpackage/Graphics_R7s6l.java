package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.media.MediaMetadataRetriever;
import android.util.LruCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class Graphics_R7s6l {
    public static final float[] wZgCypW = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.299f, 0.587f, 0.114f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6};
    public final Graphics_NMJWMwF AAWjF6fH;
    public final IPZeZUvD1 ADIKda;
    public final DCw78 ETXmI;
    public final Bitmap HFMOOd6dn;
    public final HashMap LyrUgTu;
    public final GLRender_lv1 QVd7WzeM;
    public final float UgSSdblux;
    public final xIoW1C ezDzCv6;
    public final int f6rOkeW;
    public final long l844Z;
    public final Graphics_YU2hfiI pCMOplmOO;
    public final AW1fgN ul9uLJUM;
    public final int whjgU;
    public final VflyhM yzolvGg;

    public Graphics_R7s6l(Context context, int i, int i2, xIoW1C xiow1c, AW1fgN aW1fgN, long j) {
        context.getClass();
        xiow1c.getClass();
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = xiow1c;
        this.ul9uLJUM = aW1fgN;
        this.l844Z = Timeline_an1.ezDzCv6(j);
        this.UgSSdblux = Math.min(i / xiow1c.f6rOkeW, i2 / xiow1c.whjgU);
        List list = Y8dQu.f6rOkeW;
        if (aXXR203aB.f6rOkeW == null) {
            aXXR203aB.f6rOkeW = context.getApplicationContext();
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        this.HFMOOd6dn = createBitmap;
        this.pCMOplmOO = EffectDef_b22.ezDzCv6(new Graphics_d1CbL(createBitmap));
        this.ADIKda = new IPZeZUvD1();
        this.AAWjF6fH = new Graphics_NMJWMwF();
        this.QVd7WzeM = new GLRender_lv1(28, (byte) 0);
        DCw78 dCw78 = EffectDef_lr.HFMOOd6dn;
        this.ETXmI = dCw78;
        this.yzolvGg = new VflyhM(EffectDef_uz.LyrUgTu(context), dCw78, bf7HG.ADIKda);
        this.LyrUgTu = new HashMap();
    }

    public static final void HFMOOd6dn(aj7olK aj7olk, G47j96X g47j96X, Graphics_d1CbL d1cbl, GH189hEdB gH189hEdB, wrznDVW wrzndvw, Graphics_R7s6l r7s6l, long j, kmRn2Q kmrn2q, float f, int i) {
        boolean Ads_z = f < 0.99f || i != 3;
        if (Ads_z) {
            Graphics_o35Jb LyrUgTu = EffectDef_IbZHUkiv.LyrUgTu();
            LyrUgTu.rj2oTU(f);
            LyrUgTu.rGxYDgGQl(i);
            aj7olk.ETXmI(g47j96X, LyrUgTu);
        }
        UgSSdblux(d1cbl, g47j96X, gH189hEdB, wrzndvw, r7s6l, j, kmrn2q, aj7olk);
        if (Ads_z) {
            aj7olk.VqSO4Lt();
        }
    }

    public static final void UgSSdblux(Graphics_d1CbL d1cbl, G47j96X g47j96X, GH189hEdB gH189hEdB, wrznDVW wrzndvw, Graphics_R7s6l r7s6l, long j, kmRn2Q kmrn2q, aj7olK aj7olk) {
        float f = g47j96X.f6rOkeW;
        if (d1cbl != null) {
            aj7olk.ETXmI(g47j96X, EffectDef_IbZHUkiv.LyrUgTu());
        }
        Timeline_t78RT.rj2oTU(gH189hEdB, wrzndvw, r7s6l.AAWjF6fH, r7s6l.ul9uLJUM, H7oSE.QVd7WzeM, new ADtrlR9(19), r7s6l.yzolvGg, j, new Graphics_CemLrv(2, r7s6l), kmrn2q, r7s6l.ezDzCv6.ezDzCv6);
        if (d1cbl != null) {
            aj7olk.HFMOOd6dn();
            float f2 = g47j96X.whjgU;
            aj7olk.K9OlLG(f, f2);
            float f3 = g47j96X.ezDzCv6 - f;
            Bitmap bitmap = d1cbl.f6rOkeW;
            aj7olk.whjgU(f3 / bitmap.getWidth(), (g47j96X.ul9uLJUM - f2) / bitmap.getHeight());
            Graphics_o35Jb LyrUgTu = EffectDef_IbZHUkiv.LyrUgTu();
            LyrUgTu.rGxYDgGQl(6);
            aj7olk.UgSSdblux(d1cbl, LyrUgTu);
            aj7olk.VqSO4Lt();
            aj7olk.VqSO4Lt();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01f5, code lost:
    
        if (r7 == r5) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l844Z(float f, float f2, long j, long j2, zrNQXmd zrnqxmd, PoseTrack_IBowIUW iBowIUW, Graphics_R7s6l r7s6l, GH189hEdB gH189hEdB, GH189hEdB gH189hEdB2, wrznDVW wrzndvw, kmRn2Q kmrn2q, kmRn2Q kmrn2q2, Timeline_CIEeezFy cIEeezFy, HashMap hashMap) {
        kmRn2Q kmrn2q3;
        Long l;
        wrznDVW wrzndvw2;
        float f3;
        Graphics_d1CbL d1cbl;
        Iterator it;
        Long l2;
        float f4;
        int f6rOkeW;
        Graphics_R7s6l r7s6l2 = r7s6l;
        if ((wrzndvw.ul9uLJUM instanceof uPkbNEF) || EffectDef_kpF3wsvz.efpUr(cIEeezFy.yzolvGg.get(wrzndvw.f6rOkeW), Boolean.FALSE) || !wrzndvw.K9OlLG(j, j2)) {
            return;
        }
        wrznDVW kYyJL6z = PoseTrack_hIZMnwM.kYyJL6z(wrzndvw, j, iBowIUW);
        String str = kYyJL6z.f6rOkeW;
        m9fuUr m9fuur = (m9fuUr) hashMap.get(str);
        if (m9fuur == null) {
            m9fuur = kYyJL6z.l844Z;
        }
        k2Ltq f6rOkeW2 = kYyJL6z.f6rOkeW();
        if (f6rOkeW2.whjgU() <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW2.f6rOkeW() <= TimelineKeyframeEngine.ezDzCv6) {
            return;
        }
        float[] f6rOkeW3 = NpRM5k.f6rOkeW();
        float whjgU = f6rOkeW2.whjgU();
        float f6rOkeW4 = f6rOkeW2.f6rOkeW();
        m9fuur.getClass();
        float f5 = m9fuur.ul9uLJUM;
        float f6 = m9fuur.ezDzCv6;
        Matrix matrix = new Matrix();
        float UI_f7 = m9fuur.f6rOkeW;
        float f8 = m9fuur.whjgU;
        float Ads_f9 = m9fuur.HFMOOd6dn * whjgU;
        float f10 = m9fuur.pCMOplmOO * f6rOkeW4;
        matrix.preTranslate(UI_f7 + Ads_f9, f8 + f10);
        float f11 = m9fuur.l844Z;
        if (f11 != TimelineKeyframeEngine.ezDzCv6) {
            matrix.preRotate(f11);
        }
        matrix.preScale(f6, f5);
        matrix.preTranslate(-Ads_f9, -f10);
        EffectDef_ZbzY8.lfEweIeJ(matrix, f6rOkeW3);
        String str2 = (String) cIEeezFy.LyrUgTu.get(str);
        if (str2 == null) {
            str2 = "Normal";
        }
        int yzolvGg = EffectDef_lr.yzolvGg(str2);
        Float f12 = (Float) zrnqxmd.whjgU.get(str);
        float floatValue = f12 != null ? f12.floatValue() : 1.0f;
        float f13 = m9fuur.UgSSdblux;
        Float f14 = (Float) zrnqxmd.f6rOkeW.get(str);
        float floatValue2 = f13 * (f14 != null ? f14.floatValue() : 1.0f);
        G47j96X j8bBm6Bc = Timeline_t78RT.j8bBm6Bc(kYyJL6z, gH189hEdB.RB9Whqf(EffectDef_swMCD5Wa.kYyJL6z(1)));
        float f15 = j8bBm6Bc.ezDzCv6;
        Graphics_d1CbL d1cbl2 = null;
        if (kYyJL6z.wZgCypW.isEmpty()) {
            kmrn2q3 = kmrn2q2;
        } else {
            List list = (List) kmrn2q.invoke(kYyJL6z, Long.valueOf(j));
            float max = Math.max(Math.abs(f6), Math.abs(f5));
            if (kYyJL6z.ul9uLJUM instanceof FLGIkr) {
                kmrn2q3 = kmrn2q2;
                l = (Long) kmrn2q3.invoke(kYyJL6z, Long.valueOf(j));
            } else {
                kmrn2q3 = kmrn2q2;
                l = null;
            }
            HashMap hashMap2 = r7s6l2.LyrUgTu;
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((l7wYZH) it2.next()).ezDzCv6()) {
                        wrzndvw2 = kYyJL6z;
                        float f16 = r7s6l2.UgSSdblux;
                        float f17 = j8bBm6Bc.ul9uLJUM;
                        float NypfFTf = EffectDef_b22.NypfFTf(f16, max, f15 - j8bBm6Bc.f6rOkeW, f17 - j8bBm6Bc.whjgU);
                        HashMap hashMap3 = new HashMap();
                        int hashCode = list.hashCode();
                        if (l != null) {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                l7wYZH l7wyzh = (l7wYZH) it3.next();
                                int i = hashCode;
                                EXaioM eXaioM = l7wyzh.pCMOplmOO;
                                String str3 = l7wyzh.f6rOkeW;
                                if (eXaioM == null) {
                                    it = it3;
                                } else {
                                    it = it3;
                                    ePIJk3pl ul9uLJUM = S2zNE.ul9uLJUM(S2zNE.whjgU(str, str3), eXaioM.whjgU);
                                    if (ul9uLJUM != null) {
                                        l2 = l;
                                        f4 = floatValue;
                                        int whjgU2 = ul9uLJUM.whjgU(l2.longValue());
                                        Integer valueOf = Integer.valueOf(whjgU2);
                                        if (whjgU2 < 0) {
                                            valueOf = null;
                                        }
                                        if (valueOf != null) {
                                            int intValue = valueOf.intValue();
                                            hashMap3.put(str3, new DataModel_yluye(ul9uLJUM, valueOf));
                                            hashCode = (System.identityHashCode(ul9uLJUM) * 31) + (i * 31) + intValue;
                                            it3 = it;
                                            l = l2;
                                            floatValue = f4;
                                        }
                                        hashCode = i;
                                        it3 = it;
                                        l = l2;
                                        floatValue = f4;
                                    }
                                }
                                l2 = l;
                                f4 = floatValue;
                                hashCode = i;
                                it3 = it;
                                l = l2;
                                floatValue = f4;
                            }
                        }
                        f3 = floatValue;
                        int hashCode2 = ((j8bBm6Bc.hashCode() + (hashCode * 31)) * 31) + ((int) (1000.0f * NypfFTf));
                        DataModel_yluye yluyeVar = (DataModel_yluye) hashMap2.get(str);
                        if (yluyeVar != null) {
                            int intValue2 = ((Number) yluyeVar.ADIKda).intValue();
                            d1cbl = (Graphics_d1CbL) yluyeVar.AAWjF6fH;
                        }
                        k2Ltq f6rOkeW5 = wrzndvw2.f6rOkeW();
                        float f18 = j8bBm6Bc.f6rOkeW;
                        float f19 = j8bBm6Bc.whjgU;
                        int i2 = 0;
                        b8uCqkl BeCsUfuE = EffectDef_b22.BeCsUfuE(list, f18, f19, f15 - f18, f17 - f19, NypfFTf, new GLRender_D8woYK(hashMap3, 0), f6rOkeW5.whjgU(), f6rOkeW5.f6rOkeW());
                        if (BeCsUfuE != null) {
                            byte[] bArr = BeCsUfuE.ezDzCv6;
                            int length = bArr.length;
                            int[] iArr = new int[length];
                            while (i2 < length) {
                                int i3 = i2;
                                iArr[i3] = (bArr[i3] & 255) << 24;
                                i2 = i3 + 1;
                            }
                            Bitmap createBitmap = Bitmap.createBitmap(iArr, BeCsUfuE.f6rOkeW, BeCsUfuE.whjgU, Bitmap.Config.ARGB_8888);
                            createBitmap.getClass();
                            d1cbl = new Graphics_d1CbL(createBitmap);
                            hashMap2.put(str, new DataModel_yluye(Integer.valueOf(hashCode2), d1cbl));
                            d1cbl2 = d1cbl;
                        }
                        Graphics_d1CbL d1cbl3 = d1cbl2;
                        List list2 = T8sVV.f6rOkeW;
                        f6rOkeW = T8sVV.f6rOkeW((String) cIEeezFy.VqSO4Lt.get(str));
                        if (f6rOkeW != 0) {
                            wrznDVW wrzndvw3 = wrzndvw2;
                            aj7olK rGxYDgGQl = gH189hEdB.krCyMP().rGxYDgGQl();
                            rGxYDgGQl.HFMOOd6dn();
                            rGxYDgGQl.AAWjF6fH(f6rOkeW3);
                            if (yzolvGg != 3 && f3 > TimelineKeyframeEngine.ezDzCv6) {
                                HFMOOd6dn(rGxYDgGQl, j8bBm6Bc, d1cbl3, gH189hEdB2, wrzndvw3, r7s6l, j, kmrn2q2, floatValue2 * f3, yzolvGg);
                                if (f3 < 1.0f) {
                                    HFMOOd6dn(rGxYDgGQl, j8bBm6Bc, d1cbl3, gH189hEdB2, wrzndvw3, r7s6l, j, kmrn2q2, (1.0f - f3) * floatValue2, 3);
                                }
                            } else {
                                HFMOOd6dn(rGxYDgGQl, j8bBm6Bc, d1cbl3, gH189hEdB2, wrzndvw3, r7s6l, j, kmrn2q2, floatValue2, 3);
                            }
                            rGxYDgGQl.VqSO4Lt();
                            return;
                        }
                        aj7olK rGxYDgGQl2 = gH189hEdB.krCyMP().rGxYDgGQl();
                        Graphics_o35Jb LyrUgTu = EffectDef_IbZHUkiv.LyrUgTu();
                        LyrUgTu.rj2oTU(floatValue2);
                        LyrUgTu.rGxYDgGQl((f6rOkeW == 2 || f6rOkeW == 4) ? 8 : 6);
                        if (f6rOkeW == 3 || f6rOkeW == 4) {
                            float[] fArr = wZgCypW;
                            Graphics_fikC9fZ fikc9fz = new Graphics_fikC9fZ(new ColorMatrixColorFilter(fArr));
                            fikc9fz.whjgU = fArr;
                            LyrUgTu.v1apS(fikc9fz);
                        }
                        rGxYDgGQl2.ETXmI(new G47j96X((-f) / 2.0f, (-f2) / 2.0f, f / 2.0f, f2 / 2.0f), LyrUgTu);
                        rGxYDgGQl2.HFMOOd6dn();
                        rGxYDgGQl2.AAWjF6fH(f6rOkeW3);
                        UgSSdblux(d1cbl3, j8bBm6Bc, gH189hEdB2, wrzndvw2, r7s6l, j, kmrn2q3, rGxYDgGQl2);
                        rGxYDgGQl2.VqSO4Lt();
                        rGxYDgGQl2.VqSO4Lt();
                        return;
                    }
                    r7s6l2 = r7s6l;
                }
            }
        }
        wrzndvw2 = kYyJL6z;
        f3 = floatValue;
        Graphics_d1CbL d1cbl32 = d1cbl2;
        List list22 = T8sVV.f6rOkeW;
        f6rOkeW = T8sVV.f6rOkeW((String) cIEeezFy.VqSO4Lt.get(str));
        if (f6rOkeW != 0) {
        }
    }

    public static final void ul9uLJUM(float f, float f2, long j, long j2, zrNQXmd zrnqxmd, PoseTrack_IBowIUW iBowIUW, Graphics_R7s6l r7s6l, GH189hEdB gH189hEdB, GH189hEdB gH189hEdB2, wrznDVW wrzndvw, kmRn2Q kmrn2q, kmRn2Q kmrn2q2, Timeline_CIEeezFy cIEeezFy, HashMap hashMap) {
        int i;
        int i2;
        aj7olK aj7olk;
        ArrayList arrayList;
        zrNQXmd zrnqxmd2 = zrnqxmd;
        Map map = cIEeezFy.yzolvGg;
        String str = wrzndvw.f6rOkeW;
        if (EffectDef_kpF3wsvz.efpUr(map.get(str), Boolean.FALSE) || !pE6DD.pCMOplmOO(cIEeezFy.f6rOkeW, wrzndvw.f6rOkeW, j, j2, u3kuG.ADIKda)) {
            return;
        }
        lfRFENUDn JYycKj = BVWVeKmIb.JYycKj(cIEeezFy.f6rOkeW);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = JYycKj.iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((rjm8YnxOG) it).AAWjF6fH;
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object previous = listIterator.previous();
            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) previous).AAWjF6fH, str)) {
                arrayList2.add(previous);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        m9fuUr m9fuur = (m9fuUr) hashMap.get(str);
        if (m9fuur == null) {
            m9fuur = wrzndvw.l844Z;
        }
        Float f3 = (Float) zrnqxmd2.whjgU.get(str);
        if ((f3 != null ? f3.floatValue() : 1.0f) > TimelineKeyframeEngine.ezDzCv6) {
            String str2 = (String) cIEeezFy.LyrUgTu.get(str);
            if (str2 == null) {
                str2 = "Normal";
            }
            i = EffectDef_lr.yzolvGg(str2);
        } else {
            i = 3;
        }
        Float f4 = (Float) zrnqxmd2.f6rOkeW.get(str);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(m9fuur.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, 1.0f) * (f4 != null ? f4.floatValue() : 1.0f);
        aj7olK rGxYDgGQl = gH189hEdB.krCyMP().rGxYDgGQl();
        Graphics_o35Jb LyrUgTu = EffectDef_IbZHUkiv.LyrUgTu();
        LyrUgTu.rj2oTU(j8bBm6Bc);
        LyrUgTu.rGxYDgGQl(i);
        rGxYDgGQl.ETXmI(new G47j96X((-f) / 2.0f, (-f2) / 2.0f, f / 2.0f, f2 / 2.0f), LyrUgTu);
        float[] wG8XtF = EffectDef_q6Jrxn.wG8XtF(arrayList2, new z5lAflaR(cIEeezFy, j, j2, 0), new VJizRZz(cIEeezFy, r7s6l, hashMap, j, j2, iBowIUW, 0));
        float AAWjF6fH = pE6DD.AAWjF6fH(wrzndvw, wG8XtF, TimelineKeyframeEngine.ezDzCv6);
        float QVd7WzeM = pE6DD.QVd7WzeM(wrzndvw, wG8XtF, TimelineKeyframeEngine.ezDzCv6);
        rGxYDgGQl.HFMOOd6dn();
        float[] f6rOkeW = NpRM5k.f6rOkeW();
        NpRM5k.pCMOplmOO(m9fuur.f6rOkeW, m9fuur.whjgU, f6rOkeW);
        NpRM5k.pCMOplmOO(AAWjF6fH, QVd7WzeM, f6rOkeW);
        NpRM5k.l844Z(m9fuur.l844Z, f6rOkeW);
        NpRM5k.UgSSdblux(m9fuur.ezDzCv6, m9fuur.ul9uLJUM, f6rOkeW);
        NpRM5k.pCMOplmOO(-AAWjF6fH, -QVd7WzeM, f6rOkeW);
        rGxYDgGQl.AAWjF6fH(f6rOkeW);
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            wrznDVW wrzndvw2 = (wrznDVW) arrayList2.get(i3);
            if (wrzndvw2.ul9uLJUM instanceof WqvhZ9) {
                i2 = size;
                aj7olk = rGxYDgGQl;
                arrayList = arrayList2;
                ul9uLJUM(f, f2, j, j2, zrnqxmd2, iBowIUW, r7s6l, gH189hEdB, gH189hEdB2, wrzndvw2, kmrn2q, kmrn2q2, cIEeezFy, hashMap);
            } else {
                i2 = size;
                aj7olk = rGxYDgGQl;
                arrayList = arrayList2;
                l844Z(f, f2, j, j2, zrnqxmd2, iBowIUW, r7s6l, gH189hEdB, gH189hEdB2, wrzndvw2, kmrn2q, kmrn2q2, cIEeezFy, hashMap);
            }
            zrnqxmd2 = zrnqxmd;
            i3 = i4;
            arrayList2 = arrayList;
            rGxYDgGQl = aj7olk;
            size = i2;
        }
        aj7olK aj7olk2 = rGxYDgGQl;
        aj7olk2.VqSO4Lt();
        aj7olk2.VqSO4Lt();
    }

    public final Bitmap ezDzCv6(Timeline_CIEeezFy cIEeezFy, long j, long j2) {
        boolean Ads_z;
        long j3;
        long j4;
        long j5;
        long j6;
        UI_un0 un0Var;
        zrNQXmd zrnqxmd;
        bf7HG bf7hg;
        RIs4oPKOG rIs4oPKOG;
        float f;
        IPZeZUvD1 iPZeZUvD1;
        long j7;
        float f2;
        aj7olK aj7olk;
        PoseTrack_IBowIUW iBowIUW;
        HashMap hashMap;
        Graphics_R7s6l r7s6l = this;
        float f3 = r7s6l.f6rOkeW;
        float f4 = r7s6l.whjgU;
        IPZeZUvD1 iPZeZUvD12 = r7s6l.ADIKda;
        pUn1Sv9b pun1sv9b = iPZeZUvD12.ADIKda;
        UI_un0 un0Var2 = iPZeZUvD12.AAWjF6fH;
        RIs4oPKOG rIs4oPKOG2 = pun1sv9b.f6rOkeW;
        bf7HG bf7hg2 = pun1sv9b.whjgU;
        aj7olK aj7olk2 = pun1sv9b.ezDzCv6;
        long j8 = pun1sv9b.ul9uLJUM;
        pun1sv9b.f6rOkeW = r7s6l.ETXmI;
        pun1sv9b.whjgU = bf7HG.ADIKda;
        Graphics_YU2hfiI yU2hfiI = r7s6l.pCMOplmOO;
        pun1sv9b.ezDzCv6 = yU2hfiI;
        pun1sv9b.ul9uLJUM = (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L);
        yU2hfiI.HFMOOd6dn();
        GH189hEdB.IexGxNR(iPZeZUvD12, r7s6l.l844Z, 0L, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
        xIoW1C xiow1c = r7s6l.ezDzCv6;
        float f5 = xiow1c.f6rOkeW;
        float f6 = xiow1c.whjgU;
        List list = cIEeezFy.f6rOkeW;
        long j9 = j8;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) cIEeezFy.VqSO4Lt.get(((wrznDVW) it.next()).f6rOkeW);
                if (str == null) {
                    str = "None";
                }
                if (!str.equals("None")) {
                    Ads_z = true;
                    break;
                }
            }
        }
        Ads_z = false;
        if (Ads_z) {
            un0Var2.rGxYDgGQl().ETXmI(new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f3, f4), EffectDef_IbZHUkiv.LyrUgTu());
        }
        long kYyJL6z = un0Var2.kYyJL6z();
        un0Var2.rGxYDgGQl().HFMOOd6dn();
        UI_un0 un0Var3 = un0Var2;
        try {
            UI_UCRH6ME ucrh6me = (UI_UCRH6ME) un0Var3.AAWjF6fH;
            ucrh6me.wG8XtF(f3 / 2.0f, f4 / 2.0f);
            float UI_f7 = r7s6l.UgSSdblux;
            long j10 = kYyJL6z;
            try {
                ucrh6me.u7AVZt5(UI_f7, UI_f7, 0L);
                float f8 = (-f5) / 2.0f;
                float Ads_f9 = (-f6) / 2.0f;
                float f10 = f5 / 2.0f;
                float f11 = f6 / 2.0f;
                long kYyJL6z2 = un0Var3.kYyJL6z();
                un0Var3.rGxYDgGQl().HFMOOd6dn();
                try {
                    ((UI_UCRH6ME) un0Var3.AAWjF6fH).pCMOplmOO(f8, Ads_f9, f10, f11, 1);
                    UI_un0 un0Var4 = un0Var3;
                    float f12 = f5;
                    float f13 = f6;
                    try {
                        HashMap DVehOvVpO = Graphics_yhKfRoIU.DVehOvVpO(cIEeezFy, j, r7s6l.ezDzCv6, j2);
                        zrNQXmd hnbcH = Graphics_yhKfRoIU.hnbcH(cIEeezFy, j);
                        long j11 = j2;
                        PoseTrack_IBowIUW wG8XtF = Graphics_yhKfRoIU.wG8XtF(cIEeezFy, xiow1c, j11);
                        aj7olK aj7olk3 = aj7olk2;
                        kmRn2Q kmrn2q = new kmRn2Q(new qf9sQXl(cIEeezFy, 1), 1);
                        bf7HG bf7hg3 = bf7hg2;
                        kmRn2Q kmrn2q2 = new kmRn2Q(new qf9sQXl(cIEeezFy, 1), 0);
                        Iterator it2 = BVWVeKmIb.JYycKj(list).iterator();
                        while (((ListIterator) ((rjm8YnxOG) it2).AAWjF6fH).hasPrevious()) {
                            try {
                                wrznDVW wrzndvw = (wrznDVW) ((ListIterator) ((rjm8YnxOG) it2).AAWjF6fH).previous();
                                if (wrzndvw.AAWjF6fH != null) {
                                    zrnqxmd = hnbcH;
                                    bf7hg = bf7hg3;
                                    j5 = kYyJL6z2;
                                    rIs4oPKOG = rIs4oPKOG2;
                                    f = f13;
                                    iPZeZUvD1 = iPZeZUvD12;
                                    j7 = j9;
                                    f2 = f12;
                                    j6 = j10;
                                    un0Var = un0Var4;
                                    aj7olk = aj7olk3;
                                    iBowIUW = wG8XtF;
                                    hashMap = DVehOvVpO;
                                } else if (wrzndvw.ul9uLJUM instanceof WqvhZ9) {
                                    long j12 = kYyJL6z2;
                                    IPZeZUvD1 iPZeZUvD13 = iPZeZUvD12;
                                    zrnqxmd = hnbcH;
                                    bf7hg = bf7hg3;
                                    rIs4oPKOG = rIs4oPKOG2;
                                    f = f13;
                                    iPZeZUvD1 = iPZeZUvD12;
                                    j7 = j9;
                                    j6 = j10;
                                    un0Var = un0Var4;
                                    aj7olk = aj7olk3;
                                    j5 = j12;
                                    iBowIUW = wG8XtF;
                                    hashMap = DVehOvVpO;
                                    f2 = f12;
                                    try {
                                        ul9uLJUM(f2, f, j, j11, zrnqxmd, iBowIUW, r7s6l, iPZeZUvD1, iPZeZUvD13, wrzndvw, kmrn2q2, kmrn2q, cIEeezFy, hashMap);
                                        r7s6l = this;
                                    } catch (Throwable th) {
                                        th = th;
                                        un0Var3 = un0Var;
                                        j3 = j6;
                                        j4 = j5;
                                        try {
                                            un0Var3.rGxYDgGQl().VqSO4Lt();
                                            un0Var3.rDKpR1(j4);
                                            throw th;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            v9PYFr2V.kYyJL6z(un0Var3, j3);
                                            throw th;
                                        }
                                    }
                                } else {
                                    zrnqxmd = hnbcH;
                                    bf7hg = bf7hg3;
                                    j5 = kYyJL6z2;
                                    rIs4oPKOG = rIs4oPKOG2;
                                    f = f13;
                                    iPZeZUvD1 = iPZeZUvD12;
                                    j7 = j9;
                                    j6 = j10;
                                    un0Var = un0Var4;
                                    aj7olk = aj7olk3;
                                    iBowIUW = wG8XtF;
                                    hashMap = DVehOvVpO;
                                    f2 = f12;
                                    r7s6l = this;
                                    l844Z(f2, f, j, j2, zrnqxmd, iBowIUW, r7s6l, iPZeZUvD1, iPZeZUvD1, wrzndvw, kmrn2q2, kmrn2q, cIEeezFy, hashMap);
                                }
                                j11 = j2;
                                f12 = f2;
                                f13 = f;
                                hnbcH = zrnqxmd;
                                wG8XtF = iBowIUW;
                                DVehOvVpO = hashMap;
                                un0Var4 = un0Var;
                                rIs4oPKOG2 = rIs4oPKOG;
                                bf7hg3 = bf7hg;
                                aj7olk3 = aj7olk;
                                j9 = j7;
                                j10 = j6;
                                iPZeZUvD12 = iPZeZUvD1;
                                kYyJL6z2 = j5;
                            } catch (Throwable th3) {
                                th = th3;
                                j5 = kYyJL6z2;
                                j6 = j10;
                                un0Var = un0Var4;
                            }
                        }
                        bf7HG bf7hg4 = bf7hg3;
                        long j13 = kYyJL6z2;
                        RIs4oPKOG rIs4oPKOG3 = rIs4oPKOG2;
                        IPZeZUvD1 iPZeZUvD14 = iPZeZUvD12;
                        long j14 = j9;
                        long j15 = j10;
                        UI_un0 un0Var5 = un0Var4;
                        aj7olK aj7olk4 = aj7olk3;
                        try {
                            un0Var5.rGxYDgGQl().VqSO4Lt();
                            un0Var3 = un0Var5;
                            try {
                                un0Var3.rDKpR1(j13);
                                v9PYFr2V.kYyJL6z(un0Var3, j15);
                                if (Ads_z) {
                                    un0Var3.rGxYDgGQl().VqSO4Lt();
                                }
                                yU2hfiI.VqSO4Lt();
                                pUn1Sv9b pun1sv9b2 = iPZeZUvD14.ADIKda;
                                pun1sv9b2.f6rOkeW = rIs4oPKOG3;
                                pun1sv9b2.whjgU = bf7hg4;
                                pun1sv9b2.ezDzCv6 = aj7olk4;
                                pun1sv9b2.ul9uLJUM = j14;
                                return r7s6l.HFMOOd6dn;
                            } catch (Throwable th4) {
                                th = th4;
                                j3 = j15;
                                v9PYFr2V.kYyJL6z(un0Var3, j3);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            un0Var3 = un0Var5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        j4 = kYyJL6z2;
                        j3 = j10;
                        un0Var3 = un0Var4;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    j4 = kYyJL6z2;
                    j3 = j10;
                }
            } catch (Throwable th8) {
                th = th8;
                j3 = j10;
            }
        } catch (Throwable th9) {
            th = th9;
            j3 = kYyJL6z;
        }
    }

    public final void f6rOkeW(Timeline_CIEeezFy cIEeezFy) {
        String str;
        int max = Math.max(this.f6rOkeW, this.whjgU);
        Iterator it = cIEeezFy.f6rOkeW.iterator();
        while (it.hasNext()) {
            BR5hKZl9 bR5hKZl9 = ((wrznDVW) it.next()).ul9uLJUM;
            boolean Ads_z = bR5hKZl9 instanceof bDB2c;
            Graphics_NMJWMwF nMJWMwF = this.AAWjF6fH;
            if (Ads_z) {
                nMJWMwF.f6rOkeW(max, ((bDB2c) bR5hKZl9).whjgU);
            } else if ((bR5hKZl9 instanceof FLGIkr) && (str = ((FLGIkr) bR5hKZl9).pCMOplmOO) != null) {
                nMJWMwF.f6rOkeW(max, str);
            }
        }
    }

    public final void whjgU() {
        this.AAWjF6fH.f6rOkeW.evictAll();
        GLRender_lv1 lv1Var = this.QVd7WzeM;
        synchronized (((HashMap) lv1Var.QVd7WzeM)) {
            Collection values = ((HashMap) lv1Var.QVd7WzeM).values();
            values.getClass();
            Iterator it = values.iterator();
            while (it.hasNext()) {
                try {
                    ((MediaMetadataRetriever) it.next()).release();
                } catch (Exception unused) {
                }
            }
            ((HashMap) lv1Var.QVd7WzeM).clear();
        }
        ((LruCache) lv1Var.AAWjF6fH).evictAll();
        synchronized (((HashMap) lv1Var.ETXmI)) {
            ((HashMap) lv1Var.ETXmI).clear();
        }
        if (this.HFMOOd6dn.isRecycled()) {
            return;
        }
        this.HFMOOd6dn.recycle();
    }
}
