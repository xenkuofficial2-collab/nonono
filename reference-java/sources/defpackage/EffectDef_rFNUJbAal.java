package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.os.Build;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.MediaCodec_X5PRUel;
import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.ui.LandscapeIdlePanel;
import com.alluka.keyflawx.ui.ThemeColorManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class EffectDef_rFNUJbAal {
    public static Method ETXmI = null;
    public static boolean HFMOOd6dn = false;
    public static PKZt48 K9OlLG = null;
    public static PKZt48 LyrUgTu = null;
    public static Method QVd7WzeM = null;
    public static int pCMOplmOO = 0;
    public static final float ul9uLJUM = 30.0f;
    public static PKZt48 wZgCypW;
    public static boolean yzolvGg;
    public static final Skjdi[] f6rOkeW = new Skjdi[0];
    public static final PoseTrack_I5TUgJER whjgU = new PoseTrack_I5TUgJER(new EffectDef_XjXER(13), false, -1734609450);
    public static final Analytics_hLre3N ezDzCv6 = new Analytics_hLre3N(25);
    public static final J9QzZ l844Z = new J9QzZ(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -1.0f);
    public static final Object UgSSdblux = new Object();
    public static final MLInfer_p40 ADIKda = new MLInfer_p40(9);
    public static final ak0 AAWjF6fH = new ak0(16);

    public static final long AAWjF6fH(m9fuUr m9fuur, I3SCFW i3scfw, float f, float f2) {
        float f3 = i3scfw.whjgU;
        float f4 = i3scfw.ezDzCv6;
        m9fuur.getClass();
        float[] IexGxNR = GLRender_Nah0nt.IexGxNR(m9fuur, f3, f4);
        float f5 = (IexGxNR[1] * f2) + (IexGxNR[0] * f) + IexGxNR[2];
        float f6 = (IexGxNR[4] * f2) + (IexGxNR[3] * f) + IexGxNR[5];
        return (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
    }

    public static final DataModel_yluye ADIKda(List list, DiUbf diUbf, VlqFMIt vlqFMIt) {
        DataModel_V5wTnZ v5wTnZ = diUbf.HFMOOd6dn;
        boolean booleanValue = ((Boolean) v5wTnZ.getValue()).booleanValue();
        v5wTnZ.setValue(Boolean.FALSE);
        if (booleanValue) {
            list.getClass();
            return new DataModel_yluye(BVWVeKmIb.Iae6nVod2(list, new TIe1hOChq(Timeline_xc1.LjzdkTaiR(vlqFMIt))), new xDn4fNikm(list.size(), 0));
        }
        list.getClass();
        TIe1hOChq tIe1hOChq = (TIe1hOChq) BVWVeKmIb.NrZbcH(list);
        if (tIe1hOChq == null || tIe1hOChq.whjgU) {
            return new DataModel_yluye(BVWVeKmIb.Iae6nVod2(list, new TIe1hOChq(Timeline_xc1.LjzdkTaiR(vlqFMIt))), new xDn4fNikm(list.size(), 0));
        }
        TIe1hOChq f6rOkeW2 = TIe1hOChq.f6rOkeW(tIe1hOChq, BVWVeKmIb.Iae6nVod2(tIe1hOChq.f6rOkeW, vlqFMIt), false, 2);
        return new DataModel_yluye(BVWVeKmIb.Iae6nVod2(BVWVeKmIb.tbvUv(list), f6rOkeW2), new xDn4fNikm(list.size() - 1, oq9Xze3p.NypfFTf(f6rOkeW2.f6rOkeW)));
    }

    public static final m8KOINc BeCsUfuE(String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new m8KOINc();
            a9wpCYS.IlzY9q(NypfFTf);
        }
        m8KOINc m8koinc = (m8KOINc) NypfFTf;
        m8koinc.f6rOkeW(0, a9wpCYS);
        return m8koinc;
    }

    public static final long DeqBrqJkz(long j, float f) {
        float max = Math.max(TimelineKeyframeEngine.ezDzCv6, Float.intBitsToFloat((int) (j >> 32)) - f);
        float max2 = Math.max(TimelineKeyframeEngine.ezDzCv6, Float.intBitsToFloat((int) (j & 4294967295L)) - f);
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0195  */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final MLInfer_zvu5c ETXmI(I3SCFW i3scfw, DiUbf diUbf, qHB1ilMGT qhb1ilmgt, float f, boolean Ads_z) {
        MLInfer_zvu5c zvu5cVar;
        ?? EffectDef_r20;
        boolean z2;
        Object obj;
        TIe1hOChq tIe1hOChq;
        List list;
        VlqFMIt vlqFMIt;
        long j = ((GXIrryl0) diUbf.pCMOplmOO.getValue()).f6rOkeW;
        long whjgU2 = qhb1ilmgt.whjgU(j);
        List list2 = i3scfw.f6rOkeW;
        boolean booleanValue = ((Boolean) diUbf.ADIKda.getValue()).booleanValue();
        if (Ads_z) {
            xDn4fNikm whjgU3 = diUbf.whjgU();
            float f2 = (booleanValue ? 1.0f : 0.4f) * f;
            int i = 0;
            if (whjgU3 == null || (tIe1hOChq = (TIe1hOChq) BVWVeKmIb.rhcemTaC(list2, whjgU3.f6rOkeW)) == null || (list = tIe1hOChq.f6rOkeW) == null || (vlqFMIt = (VlqFMIt) BVWVeKmIb.rhcemTaC(list, whjgU3.whjgU)) == null) {
                EffectDef_r20 = 0;
            } else {
                float f3 = vlqFMIt.whjgU;
                float f4 = vlqFMIt.f6rOkeW;
                float f5 = 4.5f * f2;
                EffectDef_r20 = 0;
                zvu5cVar = null;
                EffectDef_r20 = 0;
                if (vlqFMIt.ezDzCv6() && GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(qhb1ilmgt.ul9uLJUM(vlqFMIt.l844Z + f4, vlqFMIt.UgSSdblux + f3), whjgU2)) <= f5) {
                    obj = new cqIpW5OJ(whjgU3, true);
                } else if (vlqFMIt.whjgU() && GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(qhb1ilmgt.ul9uLJUM(f4 + vlqFMIt.ezDzCv6, f3 + vlqFMIt.ul9uLJUM), whjgU2)) <= f5) {
                    obj = new cqIpW5OJ(whjgU3, false);
                }
                z2 = booleanValue;
                if (obj != null) {
                    if (z2) {
                        if (obj instanceof L1iBhssN) {
                            xDn4fNikm xdn4fnikm = ((L1iBhssN) obj).BeCsUfuE;
                            VlqFMIt vlqFMIt2 = (VlqFMIt) ((TIe1hOChq) list2.get(xdn4fnikm.f6rOkeW)).f6rOkeW.get(xdn4fnikm.whjgU);
                            j = qhb1ilmgt.ezDzCv6(vlqFMIt2.f6rOkeW, vlqFMIt2.whjgU);
                        } else if (obj instanceof cqIpW5OJ) {
                            cqIpW5OJ cqipw5oj = (cqIpW5OJ) obj;
                            xDn4fNikm xdn4fnikm2 = cqipw5oj.BeCsUfuE;
                            VlqFMIt vlqFMIt3 = (VlqFMIt) ((TIe1hOChq) list2.get(xdn4fnikm2.f6rOkeW)).f6rOkeW.get(xdn4fnikm2.whjgU);
                            j = cqipw5oj.jFnKp ? qhb1ilmgt.ezDzCv6(vlqFMIt3.f6rOkeW + vlqFMIt3.l844Z, vlqFMIt3.whjgU + vlqFMIt3.UgSSdblux) : qhb1ilmgt.ezDzCv6(vlqFMIt3.f6rOkeW + vlqFMIt3.ezDzCv6, vlqFMIt3.whjgU + vlqFMIt3.ul9uLJUM);
                        } else {
                            if (!(obj instanceof y1WH2)) {
                                Analytics_hLre3N.ADIKda();
                                return zvu5cVar;
                            }
                            izwHodxG izwhodxg = ((y1WH2) obj).BeCsUfuE;
                            j = qhb1ilmgt.ezDzCv6(izwhodxg.l844Z, izwhodxg.UgSSdblux);
                        }
                    }
                    return new MLInfer_zvu5c(j, obj);
                }
            }
            float f6 = 5.0f * f2;
            Iterator it = list2.iterator();
            xDn4fNikm xdn4fnikm3 = EffectDef_r20;
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    oq9Xze3p.Je7HgT();
                    throw EffectDef_r20;
                }
                for (Object obj2 : ((TIe1hOChq) next).f6rOkeW) {
                    int i4 = i + 1;
                    if (i < 0) {
                        oq9Xze3p.Je7HgT();
                        throw EffectDef_r20;
                    }
                    VlqFMIt vlqFMIt4 = (VlqFMIt) obj2;
                    float UI_f7 = f6;
                    boolean z3 = booleanValue;
                    Iterator it2 = it;
                    f6 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(qhb1ilmgt.ul9uLJUM(vlqFMIt4.f6rOkeW, vlqFMIt4.whjgU), whjgU2));
                    if (f6 <= UI_f7) {
                        xdn4fnikm3 = new xDn4fNikm(i2, i);
                    } else {
                        f6 = UI_f7;
                    }
                    i = i4;
                    booleanValue = z3;
                    it = it2;
                }
                i2 = i3;
                i = 0;
            }
            z2 = booleanValue;
            if (xdn4fnikm3 != null) {
                obj = new L1iBhssN(xdn4fnikm3);
                zvu5cVar = EffectDef_r20;
            } else {
                GXIrryl0 f6rOkeW2 = qhb1ilmgt.f6rOkeW(qhb1ilmgt.l844Z(whjgU2));
                if (f6rOkeW2 != null) {
                    long j2 = f6rOkeW2.f6rOkeW;
                    izwHodxG vm8bbaTX = EffectDef_mkhcLAB.vm8bbaTX(list2, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
                    if (vm8bbaTX != null) {
                        if (z2) {
                            izwHodxG A05T2PMh = EffectDef_mkhcLAB.A05T2PMh(vm8bbaTX.f6rOkeW, list2, vm8bbaTX.whjgU);
                            if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(qhb1ilmgt.ul9uLJUM(A05T2PMh.l844Z, A05T2PMh.UgSSdblux), whjgU2)) <= 4.0f * f2) {
                                obj = new y1WH2(A05T2PMh, true);
                                zvu5cVar = EffectDef_r20;
                            }
                        }
                        float f8 = vm8bbaTX.ul9uLJUM;
                        float l844Z2 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(qhb1ilmgt.ul9uLJUM(1.0f, TimelineKeyframeEngine.ezDzCv6), qhb1ilmgt.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6)));
                        if (l844Z2 < 1.0E-4f) {
                            l844Z2 = 1.0E-4f;
                        }
                        if (l844Z2 * f8 <= f2 * 3.0f) {
                            obj = new y1WH2(vm8bbaTX, false);
                            zvu5cVar = EffectDef_r20;
                        }
                    }
                }
                obj = EffectDef_r20;
                zvu5cVar = EffectDef_r20;
            }
            if (obj != null) {
            }
        } else {
            zvu5cVar = null;
        }
        return new MLInfer_zvu5c(j, zvu5cVar);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void HFMOOd6dn(defpackage.DiUbf r67, defpackage.I3SCFW r68, defpackage.m9fuUr r69, defpackage.xIoW1C r70, float r71, long r72, defpackage.dLG4I r74, defpackage.dLG4I r75, defpackage.HZG6iE9 r76, defpackage.dLG4I r77, defpackage.xxxBs8 r78, defpackage.BpwpezWGZ r79, defpackage.PoseTrack_A9wpCYS r80, int r81) {
        /*
            Method dump skipped, instructions count: 1481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EffectDef_rFNUJbAal.HFMOOd6dn(DiUbf, I3SCFW, m9fuUr, xIoW1C, float, long, dLG4I, dLG4I, HZG6iE9, dLG4I, xxxBs8, BpwpezWGZ, PoseTrack_A9wpCYS, int):void");
    }

    public static final void HyZdy(OEaAD oEaAD, SEssj sEssj, qHB1ilMGT qhb1ilmgt) {
        long ul9uLJUM2 = qhb1ilmgt.ul9uLJUM(sEssj.HFMOOd6dn, sEssj.pCMOplmOO);
        if (sEssj.ezDzCv6()) {
            oEaAD.ADIKda(Float.intBitsToFloat((int) (ul9uLJUM2 >> 32)), Float.intBitsToFloat((int) (ul9uLJUM2 & 4294967295L)));
            return;
        }
        long ul9uLJUM3 = qhb1ilmgt.ul9uLJUM(sEssj.ezDzCv6, sEssj.ul9uLJUM);
        long ul9uLJUM4 = qhb1ilmgt.ul9uLJUM(sEssj.l844Z, sEssj.UgSSdblux);
        oEaAD.HFMOOd6dn(Float.intBitsToFloat((int) (ul9uLJUM3 >> 32)), Float.intBitsToFloat((int) (ul9uLJUM3 & 4294967295L)), Float.intBitsToFloat((int) (ul9uLJUM4 >> 32)), Float.intBitsToFloat((int) (ul9uLJUM4 & 4294967295L)), Float.intBitsToFloat((int) (ul9uLJUM2 >> 32)), Float.intBitsToFloat((int) (ul9uLJUM2 & 4294967295L)));
    }

    public static final void IexGxNR(HashSet hashSet, int[] iArr, ArrayList arrayList, int i, int i2) {
        if (i2 > 64) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
        } else {
            if (i < 0 || hashSet.contains(Integer.valueOf(i))) {
                return;
            }
            IexGxNR(hashSet, iArr, arrayList, iArr[i], i2 + 1);
            hashSet.add(Integer.valueOf(i));
            arrayList.add(Integer.valueOf(i));
        }
    }

    public static DataModel_yluye JDp16(float f, float f2, float f3) {
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(EffectDef_p54LN8d.j8bBm6Bc((f - f2) / (f3 - f2), TimelineKeyframeEngine.ezDzCv6, 1.0f), TimelineKeyframeEngine.ezDzCv6, 0.99998f) * 255.0f;
        float floor = j8bBm6Bc - ((float) Math.floor(j8bBm6Bc));
        return new DataModel_yluye(Float.valueOf(EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(((r2 - ((float) Math.floor(r2))) - (floor / 255.0f)) * 255.0f), 0, 255) / 255.0f), Float.valueOf(EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(floor * 255.0f), 0, 255) / 255.0f));
    }

    public static final xxxBs8 K9OlLG(xxxBs8 xxxbs8, float f, long j, QSmcwHoKz qSmcwHoKz) {
        return xxxbs8.l844Z(new BorderModifierNodeElement(f, new T6lqm57d(ThemeColorManager.resolveDarkAccentStrokeComposeColor(j)), qSmcwHoKz));
    }

    public static final PKZt48 LjzdkTaiR() {
        PKZt48 pKZt48 = LyrUgTu;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FilterVintage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = x81uH1X.HFMOOd6dn(18.7f, 12.4f);
        HFMOOd6dn2.l844Z(-0.28f, -0.16f, -0.57f, -0.29f, -0.86f, -0.4f);
        HFMOOd6dn2.l844Z(0.29f, -0.11f, 0.58f, -0.24f, 0.86f, -0.4f);
        HFMOOd6dn2.l844Z(1.92f, -1.11f, 2.99f, -3.12f, 3.0f, -5.19f);
        HFMOOd6dn2.l844Z(-1.79f, -1.03f, -4.07f, -1.11f, -6.0f, TimelineKeyframeEngine.ezDzCv6);
        HFMOOd6dn2.l844Z(-0.28f, 0.16f, -0.54f, 0.35f, -0.78f, 0.54f);
        HFMOOd6dn2.l844Z(0.05f, -0.31f, 0.08f, -0.63f, 0.08f, -0.95f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -2.22f, -1.21f, -4.15f, -3.0f, -5.19f);
        HFMOOd6dn2.ul9uLJUM(10.21f, 1.85f, 9.0f, 3.78f, 9.0f, 6.0f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 0.32f, 0.03f, 0.64f, 0.08f, 0.95f);
        HFMOOd6dn2.l844Z(-0.24f, -0.2f, -0.5f, -0.39f, -0.78f, -0.55f);
        HFMOOd6dn2.l844Z(-1.92f, -1.11f, -4.2f, -1.03f, -6.0f, TimelineKeyframeEngine.ezDzCv6);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 2.07f, 1.07f, 4.08f, 3.0f, 5.19f);
        HFMOOd6dn2.l844Z(0.28f, 0.16f, 0.57f, 0.29f, 0.86f, 0.4f);
        HFMOOd6dn2.l844Z(-0.29f, 0.11f, -0.58f, 0.24f, -0.86f, 0.4f);
        HFMOOd6dn2.l844Z(-1.92f, 1.11f, -2.99f, 3.12f, -3.0f, 5.19f);
        HFMOOd6dn2.l844Z(1.79f, 1.03f, 4.07f, 1.11f, 6.0f, TimelineKeyframeEngine.ezDzCv6);
        HFMOOd6dn2.l844Z(0.28f, -0.16f, 0.54f, -0.35f, 0.78f, -0.54f);
        HFMOOd6dn2.l844Z(-0.05f, 0.32f, -0.08f, 0.64f, -0.08f, 0.96f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 2.22f, 1.21f, 4.15f, 3.0f, 5.19f);
        HFMOOd6dn2.l844Z(1.79f, -1.04f, 3.0f, -2.97f, 3.0f, -5.19f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, -0.32f, -0.03f, -0.64f, -0.08f, -0.95f);
        HFMOOd6dn2.l844Z(0.24f, 0.2f, 0.5f, 0.38f, 0.78f, 0.54f);
        HFMOOd6dn2.l844Z(1.92f, 1.11f, 4.2f, 1.03f, 6.0f, TimelineKeyframeEngine.ezDzCv6);
        HFMOOd6dn2.l844Z(-0.01f, -2.07f, -1.08f, -4.08f, -3.0f, -5.19f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(12.0f, 16.0f);
        HFMOOd6dn2.l844Z(-2.21f, TimelineKeyframeEngine.ezDzCv6, -4.0f, -1.79f, -4.0f, -4.0f);
        HFMOOd6dn2.ETXmI(1.79f, -4.0f, 4.0f, -4.0f);
        HFMOOd6dn2.ETXmI(4.0f, 1.79f, 4.0f, 4.0f);
        HFMOOd6dn2.ETXmI(-1.79f, 4.0f, -4.0f, 4.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        LyrUgTu = whjgU2;
        return whjgU2;
    }

    public static final void LyrUgTu(otdHhCrB otdhhcrb, MediaCodec_y40 y40Var, jS1gP9Y js1gp9y) {
        AutoCloseable autoCloseable;
        y40Var.getClass();
        js1gp9y.getClass();
        iULHaVyf iulhavyf = otdhhcrb.f6rOkeW;
        if (iulhavyf != null) {
            synchronized (iulhavyf.f6rOkeW) {
                autoCloseable = (AutoCloseable) iulhavyf.whjgU.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        kNEPs kneps = (kNEPs) autoCloseable;
        if (kneps == null || kneps.QVd7WzeM) {
            return;
        }
        kneps.UgSSdblux(js1gp9y, y40Var);
        mKzeS6D9 mkzes6d9 = js1gp9y.ul9uLJUM;
        if (mkzes6d9 == mKzeS6D9.AAWjF6fH || mkzes6d9.compareTo(mKzeS6D9.ETXmI) >= 0) {
            y40Var.qLct9R1Ik();
        } else {
            js1gp9y.f6rOkeW(new jk0YwK0(js1gp9y, y40Var));
        }
    }

    public static Float NypfFTf(float f, float f2, float f3, ixiNe ixine, float f4, float f5) {
        ixine.getClass();
        if (f4 <= TimelineKeyframeEngine.ezDzCv6 || f5 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        Xs3BfTR xs3BfTR = new Xs3BfTR(f4, f5, ixine);
        double[] dArr = new double[3];
        xs3BfTR.whjgU(f, f2, -f3, dArr, 0);
        for (int i = 0; i < 6; i++) {
            if (xs3BfTR.f6rOkeW(i, dArr[0], dArr[1], dArr[2]) < 0.0d) {
                return null;
            }
        }
        return Float.valueOf((float) (dArr[2] / xs3BfTR.f6rOkeW));
    }

    public static List Nz1TwXGk(List list, float[] fArr, float f, float f2, float f3, float f4) {
        float[] nxY6Wnl;
        float[] nxY6Wnl2;
        float[] nxY6Wnl3;
        int i;
        int i2;
        list.getClass();
        fArr.getClass();
        if (fArr.length >= 16) {
            float f5 = TimelineKeyframeEngine.ezDzCv6;
            if (f3 > TimelineKeyframeEngine.ezDzCv6 && f4 > TimelineKeyframeEngine.ezDzCv6) {
                float f6 = f + f3;
                int i3 = 4;
                int i4 = 0;
                int i5 = 1;
                int i6 = 2;
                float[] fArr2 = {f, f6, f6, f};
                float UI_f7 = f2 + f4;
                float[] fArr3 = {f2, f2, UI_f7, UI_f7};
                ArrayList arrayList = new ArrayList(list.size());
                float[] fArr4 = new float[4];
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    J9QzZ j9QzZ = (J9QzZ) it.next();
                    int i7 = -1;
                    float f8 = f5;
                    int Ads_i8 = i4;
                    int UI_i9 = Ads_i8;
                    int i10 = UI_i9;
                    while (Ads_i8 < i3) {
                        float Ads_f9 = f5;
                        float f6rOkeW2 = j9QzZ.f6rOkeW(fArr2[Ads_i8], fArr3[Ads_i8]);
                        fArr4[Ads_i8] = f6rOkeW2;
                        if (f6rOkeW2 >= Ads_f9) {
                            i10 = i5;
                        } else {
                            UI_i9 = i5;
                        }
                        if (f6rOkeW2 > f8) {
                            f8 = f6rOkeW2;
                            i7 = Ads_i8;
                        }
                        Ads_i8++;
                        f5 = Ads_f9;
                    }
                    float f10 = f5;
                    if (UI_i9 == 0) {
                        f5 = f10;
                    } else {
                        if (i10 == 0 || i7 < 0) {
                            return Timeline_xc1.LjzdkTaiR(l844Z);
                        }
                        int i11 = i4;
                        float[] fArr5 = null;
                        float[] fArr6 = null;
                        while (i11 < i3) {
                            int i12 = i11 + 1;
                            int i13 = i12 % 4;
                            float f11 = fArr4[i11];
                            int i14 = f11 >= f10 ? i5 : i4;
                            float f12 = fArr4[i13];
                            if (f12 >= f10) {
                                i = i4;
                                i4 = i5;
                            } else {
                                i = i4;
                            }
                            if (i14 != i4) {
                                float f13 = f11 / (f11 - f12);
                                float[] fArr7 = new float[i6];
                                i2 = i5;
                                float f14 = fArr2[i11];
                                float whjgU2 = v9PYFr2V.whjgU(fArr2[i13], f14, f13, f14);
                                fArr7[i] = whjgU2;
                                float f15 = fArr3[i11];
                                float whjgU3 = v9PYFr2V.whjgU(fArr3[i13], f15, f13, f15);
                                fArr7[i2] = whjgU3;
                                if (fArr5 == null) {
                                    fArr5 = fArr7;
                                } else if (fArr6 == null && (whjgU2 != fArr5[i] || whjgU3 != fArr5[i2])) {
                                    fArr6 = fArr7;
                                }
                            } else {
                                i2 = i5;
                            }
                            i11 = i12;
                            i5 = i2;
                            i4 = i;
                            i3 = 4;
                            i6 = 2;
                        }
                        int i15 = i4;
                        int i16 = i5;
                        if (fArr5 == null || fArr6 == null || (nxY6Wnl = nxY6Wnl((fArr5[i15] - f) / f3, (fArr5[i16] - f2) / f4, fArr)) == null || (nxY6Wnl2 = nxY6Wnl((fArr6[i15] - f) / f3, (fArr6[i16] - f2) / f4, fArr)) == null || (nxY6Wnl3 = nxY6Wnl((fArr2[i7] - f) / f3, (fArr3[i7] - f2) / f4, fArr)) == null) {
                            return null;
                        }
                        float f16 = nxY6Wnl2[i15];
                        float f17 = nxY6Wnl[i15];
                        float f18 = f16 - f17;
                        float f19 = nxY6Wnl2[i16];
                        float f20 = nxY6Wnl[i16];
                        float f21 = f19 - f20;
                        if ((f21 * f21) + (f18 * f18) < 1.0E-14f) {
                            return null;
                        }
                        float f22 = -f21;
                        float f23 = (f21 * f17) - (f20 * f18);
                        J9QzZ j9QzZ2 = new J9QzZ(f22, f18, f23);
                        float f6rOkeW3 = j9QzZ2.f6rOkeW(nxY6Wnl3[i15], nxY6Wnl3[i16]);
                        if (f6rOkeW3 == f10) {
                            return null;
                        }
                        if (f6rOkeW3 < f10) {
                            j9QzZ2 = new J9QzZ(-f22, -f18, -f23);
                        }
                        arrayList.add(j9QzZ2);
                        i5 = i16;
                        f5 = f10;
                        i4 = i15;
                        i3 = 4;
                        i6 = 2;
                    }
                }
                return arrayList;
            }
        }
        return null;
    }

    public static final OymPr O6GpiiET(Enum[] enumArr) {
        enumArr.getClass();
        return new OymPr(enumArr);
    }

    public static List QVd7WzeM(Context context, long j) {
        context.getClass();
        ArrayList arrayList = new ArrayList(YjE2wtb2(context));
        arrayList.remove(Long.valueOf(j));
        arrayList.add(0, Long.valueOf(j));
        List tDwmhV29 = BVWVeKmIb.tDwmhV29(arrayList, 24);
        EffectDef_merbN6e.udFZ2CUi(context, "moveit_color_palette").wZgCypW("saved_colors", BVWVeKmIb.RB9Whqf(tDwmhV29, ",", null, null, null, 62));
        return tDwmhV29;
    }

    public static final void UgSSdblux(final float f, final float f2, final m9fuUr m9fuur, final nyPG7 nypg7, final Long l, final xIoW1C xiow1c, final float f3, final long j, final LQRhjGo lQRhjGo, final dLG4I dlg4i, final HZG6iE9 hZG6iE9, final dLG4I dlg4i2, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, final int i) {
        final xxxBs8 xxxbs82;
        xxxBs8 xxxbs83;
        m9fuur.getClass();
        lQRhjGo.getClass();
        dlg4i.getClass();
        hZG6iE9.getClass();
        dlg4i2.getClass();
        a9wpCYS.tGbU5au(1448995002);
        int i2 = i | (a9wpCYS.ul9uLJUM(f) ? 4 : 2) | (a9wpCYS.ul9uLJUM(f2) ? 32 : 16) | (a9wpCYS.HFMOOd6dn(m9fuur) ? 256 : Token.CATCH) | (a9wpCYS.ADIKda(nypg7) ? 2048 : 1024) | (a9wpCYS.HFMOOd6dn(l) ? 16384 : 8192) | (a9wpCYS.HFMOOd6dn(xiow1c) ? 131072 : Parser.ARGC_LIMIT) | (a9wpCYS.ul9uLJUM(f3) ? 1048576 : 524288) | (a9wpCYS.UgSSdblux(j) ? 8388608 : 4194304) | (a9wpCYS.HFMOOd6dn(lQRhjGo) ? 67108864 : 33554432) | (a9wpCYS.ADIKda(dlg4i) ? 536870912 : 268435456);
        if (a9wpCYS.EdgpIq(i2 & 1, ((i2 & 306783379) == 306783378 && ((((a9wpCYS.ADIKda(hZG6iE9) ? (char) 4 : (char) 2) | (a9wpCYS.ADIKda(dlg4i2) ? ' ' : (char) 16)) | 384) & Token.DOTDOT) == 146) ? false : true)) {
            final RIs4oPKOG rIs4oPKOG = (RIs4oPKOG) a9wpCYS.QVd7WzeM(RyRPy.pCMOplmOO);
            bcOBOeMNL nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(new sLSxwcW9k(m9fuur, f, f2, nypg7, l, j, f3, xiow1c), a9wpCYS);
            bcOBOeMNL nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(lQRhjGo, a9wpCYS);
            bcOBOeMNL nxY6Wnl3 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i, a9wpCYS);
            bcOBOeMNL nxY6Wnl4 = EffectDef_lpDEzQ097.nxY6Wnl(Float.valueOf(f3), a9wpCYS);
            bcOBOeMNL nxY6Wnl5 = EffectDef_lpDEzQ097.nxY6Wnl(hZG6iE9, a9wpCYS);
            bcOBOeMNL nxY6Wnl6 = EffectDef_lpDEzQ097.nxY6Wnl(dlg4i2, a9wpCYS);
            float f6rOkeW2 = rIs4oPKOG.f6rOkeW() * 28.0f;
            xxxBs8 u7AVZt5 = EffectDef_dw.u7AVZt5(K1RHrz.ezDzCv6);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(nxY6Wnl) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.ul9uLJUM(f6rOkeW2) | a9wpCYS.HFMOOd6dn(nxY6Wnl3) | a9wpCYS.HFMOOd6dn(nxY6Wnl5) | a9wpCYS.HFMOOd6dn(nxY6Wnl4) | a9wpCYS.HFMOOd6dn(nxY6Wnl6);
            Object NypfFTf = a9wpCYS.NypfFTf();
            Object obj = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf == obj) {
                NypfFTf = new PoseTrack_wKC6Usl(nxY6Wnl, nxY6Wnl2, f6rOkeW2, nxY6Wnl3, nxY6Wnl5, nxY6Wnl4, nxY6Wnl6);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 f6rOkeW3 = PoseTrack_xSvDYbMr.f6rOkeW(u7AVZt5, RHta768t.f6rOkeW, (PointerInputEventHandler) NypfFTf);
            boolean ADIKda2 = ((i2 & 896) == 256) | ((i2 & 14) == 4) | ((i2 & Token.DOT) == 32) | a9wpCYS.ADIKda(nypg7) | ((57344 & i2) == 16384) | ((29360128 & i2) == 8388608) | ((3670016 & i2) == 1048576) | ((458752 & i2) == 131072) | ((234881024 & i2) == 67108864) | a9wpCYS.HFMOOd6dn(rIs4oPKOG);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda2 || NypfFTf2 == obj) {
                xxxbs83 = f6rOkeW3;
                Object obj2 = new dLG4I() { // from class: LCapc
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj3) {
                        GH189hEdB gH189hEdB = (GH189hEdB) obj3;
                        gH189hEdB.getClass();
                        DataModel_yluye yluyeVar = new DataModel_yluye(Float.valueOf(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))), Float.valueOf(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))));
                        sLSxwcW9k slsxwcw9k = new sLSxwcW9k(m9fuUr.this, f, f2, nypg7, l, j, f3, xiow1c);
                        LQRhjGo lQRhjGo2 = lQRhjGo;
                        List f6rOkeW4 = slsxwcw9k.f6rOkeW(lQRhjGo2, yluyeVar);
                        OEaAD f6rOkeW5 = Z4fwu.f6rOkeW();
                        f6rOkeW5.AAWjF6fH(Float.intBitsToFloat((int) (((GXIrryl0) f6rOkeW4.get(0)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) f6rOkeW4.get(0)).f6rOkeW & 4294967295L)));
                        for (int i3 = 1; i3 < 4; i3++) {
                            f6rOkeW5.ADIKda(Float.intBitsToFloat((int) (((GXIrryl0) f6rOkeW4.get(i3)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) f6rOkeW4.get(i3)).f6rOkeW & 4294967295L)));
                        }
                        f6rOkeW5.UgSSdblux();
                        float f6rOkeW6 = rIs4oPKOG.f6rOkeW();
                        float f4 = 0.6f;
                        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW5, FLGa5.ezDzCv6(XcKdE5p6S.ADIKda, 0.6f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f6rOkeW6 * 4.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                        float f5 = f6rOkeW6 * 2.0f;
                        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW5, XcKdE5p6S.LjzdkTaiR, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f5, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                        Iterator it = f6rOkeW4.iterator();
                        while (it.hasNext()) {
                            long j2 = ((GXIrryl0) it.next()).f6rOkeW;
                            GH189hEdB.nRQYckxJL(gH189hEdB, FLGa5.ezDzCv6(XcKdE5p6S.ADIKda, f4), 7.0f * f6rOkeW6, j2, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            GH189hEdB.nRQYckxJL(gH189hEdB, XcKdE5p6S.LjzdkTaiR, 5.0f * f6rOkeW6, j2, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            f4 = f4;
                        }
                        long whjgU2 = slsxwcw9k.whjgU(lQRhjGo2.whjgU, lQRhjGo2.ezDzCv6, yluyeVar);
                        float f6 = f6rOkeW6 * 8.0f;
                        long j3 = XcKdE5p6S.LjzdkTaiR;
                        GH189hEdB.rGxYDgGQl(gH189hEdB, j3, GXIrryl0.HFMOOd6dn(whjgU2, (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), GXIrryl0.pCMOplmOO(whjgU2, (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), f5, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        GH189hEdB.rGxYDgGQl(gH189hEdB, j3, GXIrryl0.HFMOOd6dn(whjgU2, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L)), GXIrryl0.pCMOplmOO(whjgU2, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L)), f5, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        return RHta768t.f6rOkeW;
                    }
                };
                a9wpCYS.IlzY9q(obj2);
                NypfFTf2 = obj2;
            } else {
                xxxbs83 = f6rOkeW3;
            }
            EffectDef_wUzRf.f6rOkeW(xxxbs83, (dLG4I) NypfFTf2, a9wpCYS, 0);
            xxxbs82 = Ag92vGOx1.f6rOkeW;
        } else {
            a9wpCYS.VIhQS3();
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new HZG6iE9(f, f2, m9fuur, nypg7, l, xiow1c, f3, j, lQRhjGo, dlg4i, hZG6iE9, dlg4i2, xxxbs82, i) { // from class: NEPEDNJ
                public final /* synthetic */ float AAWjF6fH;
                public final /* synthetic */ float ADIKda;
                public final /* synthetic */ nyPG7 ETXmI;
                public final /* synthetic */ long K9OlLG;
                public final /* synthetic */ xIoW1C LyrUgTu;
                public final /* synthetic */ xxxBs8 O6GpiiET;
                public final /* synthetic */ m9fuUr QVd7WzeM;
                public final /* synthetic */ LQRhjGo VqSO4Lt;
                public final /* synthetic */ dLG4I qLct9R1Ik;
                public final /* synthetic */ dLG4I rGxYDgGQl;
                public final /* synthetic */ HZG6iE9 rj2oTU;
                public final /* synthetic */ float wZgCypW;
                public final /* synthetic */ Long yzolvGg;

                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int YjE2wtb2 = PoseTrack_m6rBuRHqC.YjE2wtb2(1);
                    EffectDef_rFNUJbAal.UgSSdblux(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, (PoseTrack_A9wpCYS) obj3, YjE2wtb2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    public static final LQRhjGo VqSO4Lt(LQRhjGo lQRhjGo) {
        return LQRhjGo.f6rOkeW(lQRhjGo, 0L, EffectDef_p54LN8d.j8bBm6Bc(lQRhjGo.whjgU, TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(lQRhjGo.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(lQRhjGo.ul9uLJUM, 0.04f, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(lQRhjGo.l844Z, 0.04f, 1.0f), 1);
    }

    public static List YjE2wtb2(Context context) {
        context.getClass();
        String string = ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "moveit_color_palette").AAWjF6fH).getString("saved_colors", null);
        if (string == null) {
            string = "";
        }
        if (FrFCZD.M2b6zB(string)) {
            return iSrlW8ZYG.ADIKda;
        }
        List K54fJgGL = FrFCZD.K54fJgGL(string, new String[]{","});
        ArrayList arrayList = new ArrayList();
        Iterator it = K54fJgGL.iterator();
        while (it.hasNext()) {
            Long lfEweIeJ = IfHYK.lfEweIeJ(FrFCZD.KGq6Kc274((String) it.next()).toString());
            if (lfEweIeJ != null) {
                arrayList.add(lfEweIeJ);
            }
        }
        return arrayList;
    }

    public static final float[] efpUr(m9fuUr m9fuur, float f, float f2, float f3, float f4) {
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, m9fuur.ezDzCv6 * (f3 - f), (f4 - f2) * m9fuur.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6);
        return new float[]{m9fuur.f6rOkeW + f + OOSfM96gc[0], m9fuur.whjgU + f2 + OOSfM96gc[1], (-m9fuur.ADIKda) + OOSfM96gc[2]};
    }

    public static final void ezDzCv6(Model3D_eCfmV ecfmv, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        d1j8kzvbl v1apS;
        O0Mcg o0Mcg;
        String str;
        boolean Ads_z;
        boolean z2;
        Model3D_eCfmV ecfmv2 = ecfmv;
        dLG4I dlg4i2 = dlg4i;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-276636165);
        int i2 = 4;
        int i3 = (a9wpCYS2.ADIKda(ecfmv2) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i3 |= a9wpCYS2.ADIKda(dlg4i2) ? 32 : 16;
        }
        int i4 = 1;
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            clnTCv2M clntcv2m = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            String vm8bbaTX = EffectDef_a21.vm8bbaTX("shadow", "enabled");
            String vm8bbaTX2 = EffectDef_a21.vm8bbaTX("shadow", "catcher");
            String I5TTIx = clntcv2m.I5TTIx();
            if (ecfmv2.Wfzx5PyIL(vm8bbaTX) >= 0.5f) {
                str = "shadow";
                Ads_z = true;
            } else {
                str = "shadow";
                Ads_z = false;
            }
            boolean DeqBrqJkz = ecfmv2.DeqBrqJkz(vm8bbaTX);
            int i5 = i3 & Token.DOT;
            boolean ADIKda2 = (i5 == 32) | a9wpCYS2.ADIKda(ecfmv2) | a9wpCYS2.HFMOOd6dn(vm8bbaTX);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (ADIKda2 || NypfFTf == ss1Var) {
                NypfFTf = new PvqQYhWmM(dlg4i2, ecfmv2, vm8bbaTX, i4);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            String str2 = str;
            pCMOplmOO(I5TTIx, Ads_z, DeqBrqJkz, (dLG4I) NypfFTf, a9wpCYS2, 0);
            if (ecfmv2.Wfzx5PyIL(vm8bbaTX) < 0.5f) {
                v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    o0Mcg = new O0Mcg(ecfmv2, dlg4i2, i, i2);
                    v1apS.ul9uLJUM = o0Mcg;
                }
                return;
            }
            int i6 = i3;
            int i7 = (i6 & 14) | ((i6 << 3) & 896);
            Timeline_L4D3H2.v1apS(ecfmv2, EffectDef_a21.vm8bbaTX(str2, "strength"), dlg4i2, clntcv2m.SoinXKoW(), TimelineKeyframeEngine.ezDzCv6, a9wpCYS, i7, 16);
            Timeline_L4D3H2.v1apS(ecfmv, EffectDef_a21.vm8bbaTX(str2, "softness"), dlg4i, clntcv2m.RZJhYR7(), TimelineKeyframeEngine.ezDzCv6, a9wpCYS, i7, 16);
            String CVrfXF = clntcv2m.CVrfXF();
            boolean z3 = ecfmv.Wfzx5PyIL(vm8bbaTX2) >= 0.5f;
            boolean DeqBrqJkz2 = ecfmv.DeqBrqJkz(vm8bbaTX2);
            boolean ADIKda3 = (i5 == 32) | a9wpCYS.ADIKda(ecfmv) | a9wpCYS.HFMOOd6dn(vm8bbaTX2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda3 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new PvqQYhWmM(dlg4i, ecfmv, vm8bbaTX2, 2);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            pCMOplmOO(CVrfXF, z3, DeqBrqJkz2, (dLG4I) NypfFTf2, a9wpCYS, 0);
            a9wpCYS2 = a9wpCYS;
            if (ecfmv.Wfzx5PyIL(vm8bbaTX2) >= 0.5f) {
                a9wpCYS2.rinpGNjq6(440649056);
                dlg4i2 = dlg4i;
                ecfmv2 = ecfmv;
                Timeline_L4D3H2.v1apS(ecfmv2, EffectDef_a21.vm8bbaTX(str2, "catcherOffset"), dlg4i2, clntcv2m.fQ7oDYb(), TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, i7, 16);
                z2 = false;
            } else {
                ecfmv2 = ecfmv;
                dlg4i2 = dlg4i;
                z2 = false;
                a9wpCYS2.rinpGNjq6(773515431);
            }
            a9wpCYS2.VqSO4Lt(z2);
        } else {
            a9wpCYS2.VIhQS3();
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            o0Mcg = new O0Mcg(ecfmv2, dlg4i2, i, 5);
            v1apS.ul9uLJUM = o0Mcg;
        }
    }

    public static final void f6rOkeW(OeH2scV0n oeH2scV0n, xxxBs8 xxxbs8, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        oeH2scV0n.getClass();
        dlg4i.getClass();
        a9wpCYS.tGbU5au(-44588080);
        int i2 = i | (a9wpCYS.ADIKda(oeH2scV0n) ? 4 : 2) | (a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16);
        int i3 = 0;
        int i4 = 1;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            xxxBs8 whjgU2 = MediaCodec_X5PRUel.whjgU(K1RHrz.ezDzCv6(xxxbs8, 1.0f), XcKdE5p6S.K9OlLG, kw71SC.whjgU(4.0f));
            boolean Ads_z = (i2 & 14) == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == ss1Var) {
                NypfFTf = new TdWgjhvIa(i3, oeH2scV0n);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            xxxBs8 LyrUgTu2 = androidx.compose.foundation.layout.MediaCodec_X5PRUel.LyrUgTu(MediaCodec_X5PRUel.HFMOOd6dn(whjgU2, false, null, null, (OeH2scV0n) NypfFTf, 15), 4.0f);
            BrWb7v ul9uLJUM2 = wu3fxQOM.ul9uLJUM(DepthMeshTextureRenderer.wZgCypW, false);
            int hashCode = Long.hashCode(a9wpCYS.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS, LyrUgTu2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS.WfEYtijf();
            if (a9wpCYS.w1oFEcp8) {
                a9wpCYS.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.UgSSdblux, ul9uLJUM2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS, aeKBw8qF.ul9uLJUM, hnbcH);
            xxxBs8 K9OlLG2 = K1RHrz.K9OlLG(Ag92vGOx1.f6rOkeW, 16.0f, 12.0f);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (NypfFTf2 == ss1Var) {
                NypfFTf2 = new iQi7puyI(dlg4i, i4);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wUzRf.f6rOkeW(K9OlLG2, (dLG4I) NypfFTf2, a9wpCYS, 6);
            a9wpCYS.VqSO4Lt(true);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new PoseTrack_HJB2i4(oeH2scV0n, xxxbs8, dlg4i, i, 2);
        }
    }

    public static float[] j8bBm6Bc(float[] fArr, ixiNe ixine, float f) {
        float kYyJL6z = Graphics_yhKfRoIU.kYyJL6z(ixine, f, fArr[0], fArr[1], -fArr[2]);
        return new float[]{kYyJL6z, Graphics_yhKfRoIU.kYyJL6z(ixine, f, fArr[0] + fArr[3], fArr[1] + fArr[4], -(fArr[2] + fArr[5])) - kYyJL6z, Graphics_yhKfRoIU.kYyJL6z(ixine, f, fArr[0] + fArr[6], fArr[1] + fArr[7], -(fArr[2] + fArr[8])) - kYyJL6z};
    }

    public static ArrayList jFnKp(Context context, long j) {
        context.getClass();
        ArrayList arrayList = new ArrayList(YjE2wtb2(context));
        arrayList.remove(Long.valueOf(j));
        EffectDef_merbN6e.udFZ2CUi(context, "moveit_color_palette").wZgCypW("saved_colors", BVWVeKmIb.RB9Whqf(arrayList, ",", null, null, null, 62));
        return arrayList;
    }

    public static final PKZt48 kYyJL6z() {
        PKZt48 pKZt48 = wZgCypW;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.FormatColorFill", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc HFMOOd6dn2 = lwH0w.HFMOOd6dn(16.56f, 8.94f, 7.62f, TimelineKeyframeEngine.ezDzCv6);
        HFMOOd6dn2.pCMOplmOO(6.21f, 1.41f);
        HFMOOd6dn2.ADIKda(2.38f, 2.38f);
        HFMOOd6dn2.pCMOplmOO(3.44f, 8.94f);
        HFMOOd6dn2.l844Z(-0.59f, 0.59f, -0.59f, 1.54f, TimelineKeyframeEngine.ezDzCv6, 2.12f);
        HFMOOd6dn2.ADIKda(5.5f, 5.5f);
        HFMOOd6dn2.ul9uLJUM(9.23f, 16.85f, 9.62f, 17.0f, 10.0f, 17.0f);
        HFMOOd6dn2.ETXmI(0.77f, -0.15f, 1.06f, -0.44f);
        HFMOOd6dn2.ADIKda(5.5f, -5.5f);
        HFMOOd6dn2.ul9uLJUM(17.15f, 10.48f, 17.15f, 9.53f, 16.56f, 8.94f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(5.21f, 10.0f);
        HFMOOd6dn2.pCMOplmOO(10.0f, 5.21f);
        HFMOOd6dn2.pCMOplmOO(14.79f, 10.0f);
        HFMOOd6dn2.UgSSdblux(5.21f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(19.0f, 11.5f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, 2.17f, -2.0f, 3.5f);
        HFMOOd6dn2.l844Z(TimelineKeyframeEngine.ezDzCv6, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        HFMOOd6dn2.ETXmI(2.0f, -0.9f, 2.0f, -2.0f);
        HFMOOd6dn2.ul9uLJUM(21.0f, 13.67f, 19.0f, 11.5f, 19.0f, 11.5f);
        HFMOOd6dn2.ezDzCv6();
        HFMOOd6dn2.AAWjF6fH(2.0f, 20.0f);
        HFMOOd6dn2.HFMOOd6dn(20.0f);
        HFMOOd6dn2.LyrUgTu(4.0f);
        HFMOOd6dn2.UgSSdblux(2.0f);
        HFMOOd6dn2.yzolvGg(20.0f);
        HFMOOd6dn2.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, HFMOOd6dn2.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        wZgCypW = whjgU2;
        return whjgU2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l844Z(final PoseTrack_jmuqr jmuqrVar, final DzgBfVgY dzgBfVgY, final long j, final long j2, Object obj, String str, List list, List list2, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        Object obj2;
        String str2;
        List list3;
        int i4;
        final Object obj3;
        final String str3;
        final List list4;
        final List list5;
        d1j8kzvbl v1apS;
        String str4;
        List list6;
        int i5;
        Object obj4;
        List list7;
        String str5;
        boolean Ads_z;
        int i6;
        boolean z2;
        Object NypfFTf;
        ss1 ss1Var;
        boolean z3;
        clnTCv2M clntcv2m;
        int i7;
        int Ads_i8;
        ss1 ss1Var2;
        DzgBfVgY dzgBfVgY2;
        boolean Ads_z4;
        Object NypfFTf2;
        boolean z5;
        xxxBs8 f6rOkeW2;
        List list8;
        int UI_i9;
        int i10;
        jmuqrVar.getClass();
        a9wpCYS.tGbU5au(-1743341671);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(jmuqrVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? a9wpCYS.HFMOOd6dn(dzgBfVgY) : a9wpCYS.ADIKda(dzgBfVgY) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= a9wpCYS.UgSSdblux(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 8) == 0) {
                obj2 = obj;
                if (a9wpCYS.ADIKda(obj2)) {
                    i10 = 16384;
                    i3 |= i10;
                }
            } else {
                obj2 = obj;
            }
            i10 = 8192;
            i3 |= i10;
        } else {
            obj2 = obj;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 16) == 0) {
                str2 = str;
                if (a9wpCYS.HFMOOd6dn(str2)) {
                    UI_i9 = 131072;
                    i3 |= UI_i9;
                }
            } else {
                str2 = str;
            }
            UI_i9 = Parser.ARGC_LIMIT;
            i3 |= UI_i9;
        } else {
            str2 = str;
        }
        int i11 = i2 & 32;
        if (i11 != 0) {
            i3 |= 1572864;
        } else if ((1572864 & i) == 0) {
            list3 = list;
            i3 |= a9wpCYS.ADIKda(list3) ? 1048576 : 524288;
            i4 = i2 & 64;
            if (i4 == 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                i3 |= a9wpCYS.ADIKda(list2) ? 8388608 : 4194304;
            }
            if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 4793491) == 4793490)) {
                a9wpCYS.VIhQS3();
                obj3 = obj2;
                str3 = str2;
                list4 = list3;
                list5 = list2;
            } else {
                a9wpCYS.nRQYckxJL();
                int i12 = i & 1;
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                if (i12 == 0 || a9wpCYS.YjE2wtb2()) {
                    if ((i2 & 8) != 0) {
                        obj2 = dzgBfVgY != null ? dzgBfVgY.getKey() : null;
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        str4 = dzgBfVgY != null ? dzgBfVgY.getLabel() : null;
                        i3 &= -458753;
                    } else {
                        str4 = str2;
                    }
                    if (i11 != 0) {
                        list3 = null;
                    }
                    if (i4 != 0) {
                        i5 = i3;
                        obj4 = obj2;
                        list7 = list3;
                        list6 = isrlw8zyg;
                    } else {
                        list6 = list2;
                        i5 = i3;
                        obj4 = obj2;
                        list7 = list3;
                    }
                    str5 = str4;
                } else {
                    a9wpCYS.VIhQS3();
                    if ((i2 & 8) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -458753;
                    }
                    list6 = list2;
                    i5 = i3;
                    obj4 = obj2;
                    list7 = list3;
                    str5 = str2;
                }
                a9wpCYS.qLct9R1Ik();
                boolean z6 = dzgBfVgY != null;
                clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                if (z6) {
                    dzgBfVgY.getClass();
                    if (dzgBfVgY.VqSO4Lt(j, j2)) {
                        Ads_z = true;
                        i6 = i5 & Token.DOT;
                        z2 = ((i5 & 896) != 256) | (i6 != 32 || ((i5 & 64) != 0 && a9wpCYS.ADIKda(dzgBfVgY))) | ((i5 & 7168) != 2048);
                        NypfFTf = a9wpCYS.NypfFTf();
                        ss1Var = FIgRr.f6rOkeW;
                        if (!z2 || NypfFTf == ss1Var) {
                            z3 = true;
                            clntcv2m = clntcv2m2;
                            i7 = i6;
                            Ads_i8 = i5;
                            ss1Var2 = ss1Var;
                            yTpS6HXr ytps6hxr = new yTpS6HXr(dzgBfVgY, j, j2, 0);
                            dzgBfVgY2 = dzgBfVgY;
                            a9wpCYS.IlzY9q(ytps6hxr);
                            NypfFTf = ytps6hxr;
                        } else {
                            clntcv2m = clntcv2m2;
                            i7 = i6;
                            Ads_i8 = i5;
                            z3 = true;
                            ss1Var2 = ss1Var;
                            dzgBfVgY2 = dzgBfVgY;
                        }
                        boolean z7 = z6;
                        LandscapeIdlePanel.renderLandscapeCenterSpacer(jmuqrVar, a9wpCYS);
                        Timeline_UIHeku9.f6rOkeW(0, a9wpCYS, (OeH2scV0n) NypfFTf, null, Ads_z, z7);
                        PKZt48 pKZt48 = (PKZt48) MJlnE7.ezDzCv6.getValue();
                        Ads_z4 = (i7 != 32 || ((Ads_i8 & 64) != 0 && a9wpCYS.ADIKda(dzgBfVgY2))) ? z3 : false;
                        NypfFTf2 = a9wpCYS.NypfFTf();
                        if (!Ads_z4 || NypfFTf2 == ss1Var2) {
                            z5 = false;
                            NypfFTf2 = new qVBFfZ(dzgBfVgY2, 0 == true ? 1 : 0);
                            a9wpCYS.IlzY9q(NypfFTf2);
                        } else {
                            z5 = false;
                        }
                        DzgBfVgY dzgBfVgY3 = dzgBfVgY2;
                        int i13 = Ads_i8;
                        Timeline_UIHeku9.ezDzCv6(48, 8, 0L, a9wpCYS, (OeH2scV0n) NypfFTf2, pKZt48, "graph", (z7 || dzgBfVgY2 == null || dzgBfVgY2.LyrUgTu() != z3) ? z5 : z3);
                        f6rOkeW2 = jmuqrVar.f6rOkeW(Ag92vGOx1.f6rOkeW, 1.0f, true);
                        PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, f6rOkeW2);
                        if (list7 != null) {
                            keVpa rGxYDgGQl = dzgBfVgY3 != null ? EffectDef_sZJ9jWcP.rGxYDgGQl(dzgBfVgY3, clntcv2m) : null;
                            list8 = rGxYDgGQl == null ? isrlw8zyg : rGxYDgGQl;
                        } else {
                            list8 = list7;
                        }
                        Object obj5 = obj4;
                        String str6 = str5;
                        List list9 = list6;
                        EffectDef_sZJ9jWcP.ezDzCv6(obj5, str6, list8, list9, (dzgBfVgY3 == null && dzgBfVgY3.l844Z() == z3 && dzgBfVgY3.ADIKda()) ? XcKdE5p6S.efpUr : (dzgBfVgY3 == null && dzgBfVgY3.l844Z() == z3) ? PoseTrack_uQ1bq0.f6rOkeW : XcKdE5p6S.nxY6Wnl, a9wpCYS, (i13 >> 12) & 7294);
                        obj3 = obj5;
                        str3 = str6;
                        list5 = list9;
                        list4 = list7;
                    }
                }
                Ads_z = false;
                i6 = i5 & Token.DOT;
                z2 = ((i5 & 896) != 256) | (i6 != 32 || ((i5 & 64) != 0 && a9wpCYS.ADIKda(dzgBfVgY))) | ((i5 & 7168) != 2048);
                NypfFTf = a9wpCYS.NypfFTf();
                ss1Var = FIgRr.f6rOkeW;
                if (z2) {
                }
                z3 = true;
                clntcv2m = clntcv2m2;
                i7 = i6;
                Ads_i8 = i5;
                ss1Var2 = ss1Var;
                yTpS6HXr ytps6hxr2 = new yTpS6HXr(dzgBfVgY, j, j2, 0);
                dzgBfVgY2 = dzgBfVgY;
                a9wpCYS.IlzY9q(ytps6hxr2);
                NypfFTf = ytps6hxr2;
                boolean z72 = z6;
                LandscapeIdlePanel.renderLandscapeCenterSpacer(jmuqrVar, a9wpCYS);
                Timeline_UIHeku9.f6rOkeW(0, a9wpCYS, (OeH2scV0n) NypfFTf, null, Ads_z, z72);
                PKZt48 pKZt482 = (PKZt48) MJlnE7.ezDzCv6.getValue();
                if (i7 != 32) {
                }
                NypfFTf2 = a9wpCYS.NypfFTf();
                if (Ads_z4) {
                }
                z5 = false;
                NypfFTf2 = new qVBFfZ(dzgBfVgY2, 0 == true ? 1 : 0);
                a9wpCYS.IlzY9q(NypfFTf2);
                DzgBfVgY dzgBfVgY32 = dzgBfVgY2;
                int i132 = Ads_i8;
                Timeline_UIHeku9.ezDzCv6(48, 8, 0L, a9wpCYS, (OeH2scV0n) NypfFTf2, pKZt482, "graph", (z72 || dzgBfVgY2 == null || dzgBfVgY2.LyrUgTu() != z3) ? z5 : z3);
                f6rOkeW2 = jmuqrVar.f6rOkeW(Ag92vGOx1.f6rOkeW, 1.0f, true);
                PoseTrack_RG1xsfDXV.l844Z(a9wpCYS, f6rOkeW2);
                if (list7 != null) {
                }
                Object obj52 = obj4;
                String str62 = str5;
                List list92 = list6;
                EffectDef_sZJ9jWcP.ezDzCv6(obj52, str62, list8, list92, (dzgBfVgY32 == null && dzgBfVgY32.l844Z() == z3 && dzgBfVgY32.ADIKda()) ? XcKdE5p6S.efpUr : (dzgBfVgY32 == null && dzgBfVgY32.l844Z() == z3) ? PoseTrack_uQ1bq0.f6rOkeW : XcKdE5p6S.nxY6Wnl, a9wpCYS, (i132 >> 12) & 7294);
                obj3 = obj52;
                str3 = str62;
                list5 = list92;
                list4 = list7;
            }
            v1apS = a9wpCYS.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new HZG6iE9() { // from class: z9CxFrz2
                    @Override // defpackage.HZG6iE9
                    public final Object invoke(Object obj6, Object obj7) {
                        ((Integer) obj7).getClass();
                        EffectDef_rFNUJbAal.l844Z(PoseTrack_jmuqr.this, dzgBfVgY, j, j2, obj3, str3, list4, list5, (PoseTrack_A9wpCYS) obj6, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                        return RHta768t.f6rOkeW;
                    }
                };
                return;
            }
            return;
        }
        list3 = list;
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 4793491) == 4793490)) {
        }
        v1apS = a9wpCYS.v1apS();
        if (v1apS == null) {
        }
    }

    public static final VlqFMIt lfEweIeJ(List list, DiUbf diUbf, MLInfer_zvu5c zvu5cVar, boolean Ads_z) {
        TIe1hOChq tIe1hOChq;
        if (Ads_z || diUbf.ezDzCv6() != QWR0q2V.ADIKda || ((Boolean) diUbf.HFMOOd6dn.getValue()).booleanValue() || (tIe1hOChq = (TIe1hOChq) BVWVeKmIb.NrZbcH(list)) == null) {
            return null;
        }
        List list2 = tIe1hOChq.f6rOkeW;
        if (tIe1hOChq.whjgU || list2.isEmpty()) {
            return null;
        }
        EffectDef_s4 s4Var = (EffectDef_s4) zvu5cVar.AAWjF6fH;
        if (s4Var == null || ((s4Var instanceof L1iBhssN) && ((L1iBhssN) s4Var).BeCsUfuE.equals(qLct9R1Ik(list)))) {
            return (VlqFMIt) BVWVeKmIb.Kw4VCW3(list2);
        }
        return null;
    }

    public static float[] nccOKIk2y(m9fuUr m9fuur, float f, float f2, float f3, float f4, float f5, float f6) {
        float[] efpUr = efpUr(m9fuur, f5, f6, f, f2);
        float[] efpUr2 = efpUr(m9fuur, f5, f6, f3, f2);
        float[] efpUr3 = efpUr(m9fuur, f5, f6, f, f4);
        float UI_f7 = efpUr[0];
        float f8 = efpUr[1];
        float Ads_f9 = efpUr[2];
        return new float[]{UI_f7, f8, Ads_f9, efpUr2[0] - UI_f7, efpUr2[1] - f8, efpUr2[2] - Ads_f9, efpUr3[0] - UI_f7, efpUr3[1] - f8, efpUr3[2] - Ads_f9};
    }

    public static float[] nxY6Wnl(float f, float f2, float[] fArr) {
        float f3 = (fArr[4] * f2) + (fArr[0] * f) + fArr[12];
        float f4 = (fArr[5] * f2) + (fArr[1] * f) + fArr[13];
        float f5 = (fArr[7] * f2) + (fArr[3] * f) + fArr[15];
        if (f5 <= 1.0E-6f) {
            return null;
        }
        float ezDzCv62 = H6OWkXZ5h.ezDzCv6(f3, f5, 0.5f, 0.5f);
        float ezDzCv63 = H6OWkXZ5h.ezDzCv6(f4, f5, 0.5f, 0.5f);
        if (Math.abs(ezDzCv62) > Float.MAX_VALUE || Math.abs(ezDzCv63) > Float.MAX_VALUE) {
            return null;
        }
        return new float[]{ezDzCv62, ezDzCv63};
    }

    public static final void pCMOplmOO(String str, boolean Ads_z, boolean z2, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(-1053310743);
        int i2 = i | (a9wpCYS2.HFMOOd6dn(str) ? 4 : 2) | (a9wpCYS2.pCMOplmOO(Ads_z) ? 32 : 16) | (a9wpCYS2.pCMOplmOO(z2) ? 256 : Token.CATCH) | (a9wpCYS2.ADIKda(dlg4i) ? 2048 : 1024);
        if (a9wpCYS2.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(Ag92vGOx1.f6rOkeW, 1.0f);
            wf0ukyY f6rOkeW2 = CLSlJ9DB.f6rOkeW(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.O6GpiiET, a9wpCYS2, 48);
            int hashCode = Long.hashCode(a9wpCYS2.UhKhm3qDn);
            SLvc5Mh yzolvGg2 = a9wpCYS2.yzolvGg();
            xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS2, UgSSdblux2);
            msyZfDThs.whjgU.getClass();
            KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
            a9wpCYS2.WfEYtijf();
            if (a9wpCYS2.w1oFEcp8) {
                a9wpCYS2.ETXmI(kJ6awnFR5);
            } else {
                a9wpCYS2.tbvUv();
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.UgSSdblux, f6rOkeW2);
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.l844Z, yzolvGg2);
            PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
            if (a9wpCYS2.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS2.NypfFTf(), Integer.valueOf(hashCode))) {
                v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS2, hashCode, b4nhmkOZi);
            }
            UI_s6jImW7A.qLct9R1Ik(a9wpCYS2, aeKBw8qF.ul9uLJUM, hnbcH);
            PoseTrack_SOH0xex.whjgU(str, new LayoutWeightElement(1.0f, true), XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(12), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, (i2 & 14) | 24960, 0, 262120);
            androidx.compose.material3.MediaCodec_X5PRUel.f6rOkeW(Ads_z, dlg4i, null, z2, PoseTrack_HQZUzW.K9OlLG(XcKdE5p6S.LjzdkTaiR, XcKdE5p6S.O6GpiiET, XcKdE5p6S.nxY6Wnl, XcKdE5p6S.K9OlLG, 0L, a9wpCYS, 65484), a9wpCYS, ((i2 >> 3) & 14) | ((i2 >> 6) & Token.DOT) | (57344 & (i2 << 6)), 76);
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VqSO4Lt(true);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new VN820(str, Ads_z, z2, dlg4i, i);
        }
    }

    public static final xDn4fNikm qLct9R1Ik(List list) {
        TIe1hOChq tIe1hOChq = (TIe1hOChq) BVWVeKmIb.NrZbcH(list);
        if (tIe1hOChq == null || tIe1hOChq.whjgU || tIe1hOChq.f6rOkeW.size() < 2) {
            return null;
        }
        return new xDn4fNikm(list.size() - 1, 0);
    }

    public static DataModel_yluye rDKpR1(String str, String str2) {
        try {
            SPynTFN sPynTFN = new SPynTFN(str);
            sPynTFN.ezDzCv6();
            Object l844Z2 = sPynTFN.l844Z(0);
            sPynTFN.ezDzCv6();
            if (sPynTFN.whjgU == str.length()) {
                return new DataModel_yluye(l844Z2, null);
            }
            throw new MBGlX("unexpected trailing content", sPynTFN.ezDzCv6);
        } catch (MBGlX e) {
            return new DataModel_yluye(null, new rZajfrK("json.syntax", String.valueOf(e.getMessage()), str2, Integer.valueOf(e.ADIKda)));
        }
    }

    public static void rGxYDgGQl(Canvas canvas, boolean Ads_z) {
        Method method;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            if (Ads_z) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        if (!yzolvGg) {
            try {
                if (i == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    QVd7WzeM = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    ETXmI = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    QVd7WzeM = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    ETXmI = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = QVd7WzeM;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = ETXmI;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            yzolvGg = true;
        }
        if (Ads_z) {
            try {
                Method method4 = QVd7WzeM;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (Ads_z || (method = ETXmI) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final void rj2oTU(int i, int i2) {
        if (i <= i2) {
            return;
        }
        Analytics_xd5R7wH.pCMOplmOO(lwH0w.yzolvGg("toIndex (", ") Net_is greater than size (", i, ").", i2));
    }

    public static final PKZt48 u7AVZt5() {
        PKZt48 pKZt48 = K9OlLG;
        if (pKZt48 != null) {
            return pKZt48;
        }
        d5fsFvv1S d5fsfvv1s = new d5fsFvv1S("Filled.GraphicEq", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = eYdkT.f6rOkeW;
        T6lqm57d t6lqm57d = new T6lqm57d(FLGa5.whjgU);
        oL8HshFc ol8hshfc = new oL8HshFc();
        ol8hshfc.AAWjF6fH(7.0f, 18.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.pCMOplmOO(9.0f, 6.0f);
        v9PYFr2V.v1apS(ol8hshfc, 7.0f, 6.0f, 12.0f);
        ol8hshfc.AAWjF6fH(11.0f, 22.0f);
        H6OWkXZ5h.efpUr(ol8hshfc, 2.0f, 13.0f, 2.0f, -2.0f);
        ol8hshfc.LyrUgTu(20.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(3.0f, 14.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.pCMOplmOO(3.0f, 10.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(15.0f, 18.0f);
        H6OWkXZ5h.efpUr(ol8hshfc, 2.0f, 17.0f, 6.0f, -2.0f);
        ol8hshfc.LyrUgTu(12.0f);
        ol8hshfc.ezDzCv6();
        ol8hshfc.AAWjF6fH(19.0f, 10.0f);
        ol8hshfc.LyrUgTu(4.0f);
        ol8hshfc.HFMOOd6dn(2.0f);
        ol8hshfc.LyrUgTu(-4.0f);
        ol8hshfc.HFMOOd6dn(-2.0f);
        ol8hshfc.ezDzCv6();
        d5fsFvv1S.f6rOkeW(d5fsfvv1s, ol8hshfc.f6rOkeW, 0, t6lqm57d, 1.0f, null, 1.0f, 0, 2, 1.0f);
        PKZt48 whjgU2 = d5fsfvv1s.whjgU();
        K9OlLG = whjgU2;
        return whjgU2;
    }

    public static float[] udFZ2CUi(float[] fArr, ixiNe ixine, float f, float f2) {
        if (f <= TimelineKeyframeEngine.ezDzCv6 || f2 <= TimelineKeyframeEngine.ezDzCv6) {
            return null;
        }
        Xs3BfTR xs3BfTR = new Xs3BfTR(f, f2, ixine);
        double d = xs3BfTR.f6rOkeW;
        if (d <= 0.0d) {
            return null;
        }
        double[] dArr = new double[96];
        double[] dArr2 = new double[96];
        double d2 = fArr[0];
        double d3 = fArr[1];
        double d4 = fArr[2];
        double d5 = fArr[3];
        double d6 = fArr[4];
        double d7 = fArr[5];
        double d8 = fArr[6];
        double Ads_d9 = fArr[7];
        double Graphics_d10 = fArr[8];
        xs3BfTR.whjgU(d2, d3, d4, dArr, 0);
        double UI_d11 = d2 + d5;
        double d12 = d3 + d6;
        double d13 = d4 + d7;
        xs3BfTR.whjgU(UI_d11, d12, d13, dArr, 3);
        xs3BfTR.whjgU(UI_d11 + d8, d12 + Ads_d9, d13 + Graphics_d10, dArr, 6);
        xs3BfTR.whjgU(d2 + d8, d3 + Ads_d9, d4 + Graphics_d10, dArr, 9);
        double[] dArr3 = dArr;
        int i = 4;
        int i2 = 0;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i) {
                int i6 = i4 + 1;
                int i7 = i6 == i ? 0 : i6;
                int Ads_i8 = i4 * 3;
                double d14 = dArr3[Ads_i8];
                double d15 = dArr3[Ads_i8 + 1];
                double d16 = dArr3[Ads_i8 + 2];
                int UI_i9 = i7 * 3;
                double d17 = dArr3[UI_i9];
                double d18 = dArr3[UI_i9 + 1];
                double d19 = dArr3[UI_i9 + 2];
                double f6rOkeW2 = xs3BfTR.f6rOkeW(i2, d14, d15, d16);
                double f6rOkeW3 = xs3BfTR.f6rOkeW(i2, d17, d18, d19);
                if (f6rOkeW2 >= 0.0d) {
                    if (i5 < 32) {
                        int i10 = i5 * 3;
                        dArr2[i10] = d14;
                        dArr2[i10 + 1] = d15;
                        dArr2[i10 + 2] = d16;
                        i5++;
                    }
                    if (f6rOkeW3 < 0.0d) {
                        double d20 = f6rOkeW2 / (f6rOkeW2 - f6rOkeW3);
                        double LjzdkTaiR = x81uH1X.LjzdkTaiR(d17, d14, d20, d14);
                        double LjzdkTaiR2 = x81uH1X.LjzdkTaiR(d18, d15, d20, d15);
                        double LjzdkTaiR3 = x81uH1X.LjzdkTaiR(d19, d16, d20, d16);
                        if (i5 < 32) {
                            int i11 = i5 * 3;
                            dArr2[i11] = LjzdkTaiR;
                            dArr2[i11 + 1] = LjzdkTaiR2;
                            dArr2[i11 + 2] = LjzdkTaiR3;
                            i5++;
                        }
                    }
                    i4 = i6;
                } else {
                    if (f6rOkeW3 >= 0.0d) {
                        double d21 = f6rOkeW2 / (f6rOkeW2 - f6rOkeW3);
                        double LjzdkTaiR4 = x81uH1X.LjzdkTaiR(d17, d14, d21, d14);
                        double LjzdkTaiR5 = x81uH1X.LjzdkTaiR(d18, d15, d21, d15);
                        double LjzdkTaiR6 = x81uH1X.LjzdkTaiR(d19, d16, d21, d16);
                        if (i5 < 32) {
                            int i12 = i5 * 3;
                            dArr2[i12] = LjzdkTaiR4;
                            dArr2[i12 + 1] = LjzdkTaiR5;
                            dArr2[i12 + 2] = LjzdkTaiR6;
                            i5++;
                        }
                    }
                    i4 = i6;
                }
            }
            if (i5 == 0) {
                return null;
            }
            i2++;
            double[] dArr4 = dArr2;
            dArr2 = dArr3;
            dArr3 = dArr4;
            i = i5;
        }
        double UI_d22 = Double.MAX_VALUE;
        double d23 = -1.7976931348623157E308d;
        for (int i13 = 0; i13 < i; i13++) {
            double d24 = dArr3[(i13 * 3) + 2];
            if (d24 < UI_d22) {
                UI_d22 = d24;
            }
            if (d24 > d23) {
                d23 = d24;
            }
        }
        return new float[]{(float) (UI_d22 / d), (float) (d23 / d)};
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ul9uLJUM(List list, Object obj, dLG4I dlg4i, long j, long j2, xxxBs8 xxxbs8, int i, GDlMcAC gDlMcAC, PoseTrack_A9wpCYS a9wpCYS, int i2, int i3) {
        int i4;
        int i5;
        GDlMcAC gDlMcAC2;
        PoseTrack_A9wpCYS a9wpCYS2;
        xxxBs8 xxxbs82;
        int i6;
        GDlMcAC gDlMcAC3;
        d1j8kzvbl v1apS;
        boolean Ads_z;
        final dLG4I dlg4i2;
        int i7;
        OeH2scV0n oeH2scV0n;
        Ag92vGOx1 ag92vGOx1;
        GDlMcAC gDlMcAC4;
        clnTCv2M clntcv2m;
        int Ads_i8;
        Object katj5s;
        ss1 ss1Var;
        int UI_i9;
        String str;
        int i10;
        boolean z2;
        final dLG4I dlg4i3;
        PoseTrack_A9wpCYS a9wpCYS3;
        final int i11;
        Object obj2;
        boolean z3;
        Object obj3;
        Object obj4 = obj;
        dLG4I dlg4i4 = dlg4i;
        long j3 = j;
        PoseTrack_A9wpCYS a9wpCYS4 = a9wpCYS;
        list.getClass();
        dlg4i4.getClass();
        a9wpCYS4.tGbU5au(-1017121915);
        if ((i2 & 6) == 0) {
            i4 = (a9wpCYS4.ADIKda(list) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= a9wpCYS4.ADIKda(obj4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= a9wpCYS4.ADIKda(dlg4i4) ? 256 : Token.CATCH;
        }
        if ((i2 & 3072) == 0) {
            i4 |= a9wpCYS4.UgSSdblux(j3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= a9wpCYS4.UgSSdblux(j2) ? 16384 : 8192;
        }
        int i12 = 196608 | i4;
        int i13 = i3 & 64;
        if (i13 != 0) {
            i12 = 1769472 | i4;
        } else if ((1572864 & i2) == 0) {
            i12 |= a9wpCYS4.l844Z(i) ? 1048576 : 524288;
            i5 = i3 & Token.CATCH;
            if (i5 == 0) {
                i12 |= 12582912;
                gDlMcAC2 = gDlMcAC;
            } else {
                GDlMcAC gDlMcAC5 = gDlMcAC;
                gDlMcAC2 = gDlMcAC5;
                if ((i2 & 12582912) == 0) {
                    i12 |= a9wpCYS4.ADIKda(gDlMcAC5) ? 8388608 : 4194304;
                    gDlMcAC2 = gDlMcAC5;
                }
            }
            if (a9wpCYS4.EdgpIq(i12 & 1, (i12 & 4793491) == 4793490)) {
                a9wpCYS2 = a9wpCYS4;
                a9wpCYS2.VIhQS3();
                xxxbs82 = xxxbs8;
                i6 = i;
                gDlMcAC3 = gDlMcAC2;
            } else {
                int i14 = i13 != 0 ? 6 : i;
                GDlMcAC gDlMcAC6 = gDlMcAC2;
                if (i5 != 0) {
                    gDlMcAC6 = null;
                }
                clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS4.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
                Ag92vGOx1 ag92vGOx12 = Ag92vGOx1.f6rOkeW;
                xxxBs8 UgSSdblux2 = K1RHrz.UgSSdblux(ag92vGOx12, 1.0f);
                int i15 = i14;
                Ag92vGOx1 ag92vGOx13 = ag92vGOx12;
                uTZMx f6rOkeW2 = f5wae.f6rOkeW(new xCKivj(i14, true, new EffectDef_bnwYWoiN(3, (byte) 0)), DepthMeshTextureRenderer.LjzdkTaiR, a9wpCYS4, 0);
                int hashCode = Long.hashCode(a9wpCYS4.UhKhm3qDn);
                SLvc5Mh yzolvGg2 = a9wpCYS4.yzolvGg();
                xxxBs8 hnbcH = EffectDef_wMIEmhTEE.hnbcH(a9wpCYS4, UgSSdblux2);
                msyZfDThs.whjgU.getClass();
                KJ6awnFR5 kJ6awnFR5 = aeKBw8qF.whjgU;
                a9wpCYS4.WfEYtijf();
                if (a9wpCYS4.w1oFEcp8) {
                    a9wpCYS4.ETXmI(kJ6awnFR5);
                } else {
                    a9wpCYS4.tbvUv();
                }
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.UgSSdblux, f6rOkeW2);
                UI_s6jImW7A.qLct9R1Ik(a9wpCYS4, aeKBw8qF.l844Z, yzolvGg2);
                PoseTrack_B4nhmkOZi b4nhmkOZi = aeKBw8qF.HFMOOd6dn;
                if (a9wpCYS4.w1oFEcp8 || !EffectDef_kpF3wsvz.efpUr(a9wpCYS4.NypfFTf(), Integer.valueOf(hashCode))) {
                    v9PYFr2V.rGxYDgGQl(hashCode, a9wpCYS4, hashCode, b4nhmkOZi);
                }
                Iterator qLct9R1Ik = v9PYFr2V.qLct9R1Ik(a9wpCYS4, hnbcH, aeKBw8qF.ul9uLJUM, -1350593474, list);
                String str2 = null;
                PoseTrack_A9wpCYS a9wpCYS5 = a9wpCYS4;
                GDlMcAC gDlMcAC7 = gDlMcAC6;
                while (qLct9R1Ik.hasNext()) {
                    final DzgBfVgY dzgBfVgY = (DzgBfVgY) qLct9R1Ik.next();
                    String HFMOOd6dn2 = dzgBfVgY.HFMOOd6dn();
                    if (gDlMcAC7 == null || HFMOOd6dn2 == null || HFMOOd6dn2.equals(str2)) {
                        Ads_z = false;
                        a9wpCYS5.rinpGNjq6(291796029);
                    } else {
                        a9wpCYS5.rinpGNjq6(293862799);
                        gDlMcAC7.whjgU(HFMOOd6dn2, a9wpCYS5, Integer.valueOf((i12 >> 18) & Token.DOT));
                        Ads_z = false;
                    }
                    a9wpCYS5.VqSO4Lt(Ads_z);
                    int ETXmI2 = dzgBfVgY.ETXmI(j3);
                    boolean efpUr = EffectDef_kpF3wsvz.efpUr(obj4, dzgBfVgY.getKey());
                    boolean VqSO4Lt = dzgBfVgY.VqSO4Lt(j3, j2);
                    keVpa rGxYDgGQl = EffectDef_sZJ9jWcP.rGxYDgGQl(dzgBfVgY, clntcv2m2);
                    boolean UgSSdblux3 = dzgBfVgY.UgSSdblux();
                    ss1 ss1Var2 = FIgRr.f6rOkeW;
                    if (UgSSdblux3) {
                        a9wpCYS5.rinpGNjq6(294855760);
                        boolean ADIKda2 = ((i12 & 896) == 256) | a9wpCYS5.ADIKda(dzgBfVgY);
                        Object NypfFTf = a9wpCYS5.NypfFTf();
                        if (ADIKda2 || NypfFTf == ss1Var2) {
                            dlg4i2 = dlg4i;
                            i7 = ETXmI2;
                            z3 = false;
                            final boolean Ads_z4 = false ? 1 : 0;
                            OeH2scV0n oeH2scV0n2 = new OeH2scV0n() { // from class: OBc4hVgi7
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    int i16 = Ads_z4;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    DzgBfVgY dzgBfVgY2 = dzgBfVgY;
                                    dLG4I dlg4i5 = dlg4i2;
                                    switch (i16) {
                                        case 0:
                                            dlg4i5.invoke(dzgBfVgY2.getKey());
                                            dzgBfVgY2.ul9uLJUM();
                                            break;
                                        case 1:
                                            dlg4i5.invoke(dzgBfVgY2.getKey());
                                            break;
                                        case 2:
                                            dlg4i5.invoke(dzgBfVgY2.getKey());
                                            break;
                                        default:
                                            dlg4i5.invoke(dzgBfVgY2.getKey());
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            a9wpCYS5.IlzY9q(oeH2scV0n2);
                            obj3 = oeH2scV0n2;
                        } else {
                            dlg4i2 = dlg4i;
                            i7 = ETXmI2;
                            z3 = false;
                            obj3 = NypfFTf;
                        }
                        a9wpCYS5.VqSO4Lt(z3);
                        oeH2scV0n = (OeH2scV0n) obj3;
                    } else {
                        dlg4i2 = dlg4i;
                        i7 = ETXmI2;
                        a9wpCYS5.rinpGNjq6(294935832);
                        a9wpCYS5.VqSO4Lt(false);
                        oeH2scV0n = null;
                    }
                    int ordinal = dzgBfVgY.yzolvGg().ordinal();
                    if (ordinal == 0) {
                        ag92vGOx1 = ag92vGOx13;
                        gDlMcAC4 = gDlMcAC7;
                        clntcv2m = clntcv2m2;
                        PoseTrack_A9wpCYS a9wpCYS6 = a9wpCYS5;
                        Ads_i8 = i12;
                        int i16 = i7;
                        OeH2scV0n oeH2scV0n3 = oeH2scV0n;
                        a9wpCYS6.rinpGNjq6(2087776006);
                        String label = dzgBfVgY.getLabel();
                        int i17 = Ads_i8 & 896;
                        boolean ADIKda3 = ((Ads_i8 & 7168) == 2048) | a9wpCYS6.ADIKda(obj4) | a9wpCYS6.ADIKda(dzgBfVgY) | (i17 == 256);
                        Object NypfFTf2 = a9wpCYS6.NypfFTf();
                        if (ADIKda3 || NypfFTf2 == ss1Var2) {
                            ss1Var = ss1Var2;
                            UI_i9 = i15;
                            str = HFMOOd6dn2;
                            i10 = 256;
                            z2 = true;
                            dlg4i3 = dlg4i;
                            katj5s = new kaTj5s(obj4, dzgBfVgY, dlg4i3, j3, 2);
                            a9wpCYS6.IlzY9q(katj5s);
                        } else {
                            ss1Var = ss1Var2;
                            katj5s = NypfFTf2;
                            UI_i9 = i15;
                            str = HFMOOd6dn2;
                            i10 = 256;
                            z2 = true;
                            dlg4i3 = dlg4i;
                        }
                        dLG4I dlg4i5 = (dLG4I) katj5s;
                        yLL1s rGxYDgGQl2 = dzgBfVgY.rGxYDgGQl();
                        boolean pCMOplmOO2 = dzgBfVgY.pCMOplmOO();
                        boolean ADIKda4 = a9wpCYS6.ADIKda(dzgBfVgY) | (i17 == i10 ? z2 : false);
                        Object NypfFTf3 = a9wpCYS6.NypfFTf();
                        if (ADIKda4 || NypfFTf3 == ss1Var) {
                            final int i18 = 3;
                            NypfFTf3 = new OeH2scV0n() { // from class: OBc4hVgi7
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    int i162 = i18;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    DzgBfVgY dzgBfVgY2 = dzgBfVgY;
                                    dLG4I dlg4i52 = dlg4i3;
                                    switch (i162) {
                                        case 0:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            dzgBfVgY2.ul9uLJUM();
                                            break;
                                        case 1:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            break;
                                        case 2:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            break;
                                        default:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            a9wpCYS6.IlzY9q(NypfFTf3);
                        }
                        PoseTrack_uQ1bq0.ul9uLJUM(label, i16, dlg4i5, rGxYDgGQl2, efpUr, pCMOplmOO2, VqSO4Lt, (OeH2scV0n) NypfFTf3, dzgBfVgY.getDisplayText(), dzgBfVgY.whjgU(), dzgBfVgY.qLct9R1Ik(), dzgBfVgY.AAWjF6fH(), dzgBfVgY.l844Z(), dzgBfVgY.ADIKda(), oeH2scV0n3, rGxYDgGQl, a9wpCYS6, 0, 0, 0);
                        a9wpCYS3 = a9wpCYS6;
                        a9wpCYS3.VqSO4Lt(false);
                    } else if (ordinal == 1) {
                        ag92vGOx1 = ag92vGOx13;
                        gDlMcAC4 = gDlMcAC7;
                        clntcv2m = clntcv2m2;
                        PoseTrack_A9wpCYS a9wpCYS7 = a9wpCYS5;
                        Ads_i8 = i12;
                        int i19 = i7;
                        OeH2scV0n oeH2scV0n4 = oeH2scV0n;
                        a9wpCYS7.rinpGNjq6(2087731593);
                        String label2 = dzgBfVgY.getLabel();
                        boolean z5 = i19 != 0;
                        boolean ADIKda5 = a9wpCYS7.ADIKda(dzgBfVgY) | ((Ads_i8 & 7168) == 2048);
                        Object NypfFTf4 = a9wpCYS7.NypfFTf();
                        if (ADIKda5 || NypfFTf4 == ss1Var2) {
                            NypfFTf4 = new uujPn3(dzgBfVgY, j3, 1);
                            a9wpCYS7.IlzY9q(NypfFTf4);
                        }
                        dLG4I dlg4i6 = (dLG4I) NypfFTf4;
                        boolean pCMOplmOO3 = dzgBfVgY.pCMOplmOO();
                        boolean ADIKda6 = ((Ads_i8 & 896) == 256) | a9wpCYS7.ADIKda(dzgBfVgY);
                        Object NypfFTf5 = a9wpCYS7.NypfFTf();
                        if (ADIKda6 || NypfFTf5 == ss1Var2) {
                            final int i20 = 1;
                            NypfFTf5 = new OeH2scV0n() { // from class: OBc4hVgi7
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    int i162 = i20;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    DzgBfVgY dzgBfVgY2 = dzgBfVgY;
                                    dLG4I dlg4i52 = dlg4i2;
                                    switch (i162) {
                                        case 0:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            dzgBfVgY2.ul9uLJUM();
                                            break;
                                        case 1:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            break;
                                        case 2:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            break;
                                        default:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            a9wpCYS7.IlzY9q(NypfFTf5);
                        }
                        PoseTrack_uQ1bq0.l844Z(label2, z5, dlg4i6, efpUr, pCMOplmOO3, VqSO4Lt, (OeH2scV0n) NypfFTf5, dzgBfVgY.l844Z(), dzgBfVgY.ADIKda(), oeH2scV0n4, rGxYDgGQl, a9wpCYS7, 0, 0);
                        a9wpCYS3 = a9wpCYS7;
                        a9wpCYS3.VqSO4Lt(false);
                        UI_i9 = i15;
                        str = HFMOOd6dn2;
                    } else {
                        if (ordinal != 2) {
                            throw lwH0w.UgSSdblux(2087731504, a9wpCYS5, false);
                        }
                        a9wpCYS5.rinpGNjq6(2087753432);
                        GDlMcAC gDlMcAC8 = gDlMcAC7;
                        String label3 = dzgBfVgY.getLabel();
                        clnTCv2M clntcv2m3 = clntcv2m2;
                        List options = dzgBfVgY.getOptions();
                        boolean ADIKda7 = a9wpCYS5.ADIKda(dzgBfVgY) | ((i12 & 7168) == 2048);
                        Object NypfFTf6 = a9wpCYS5.NypfFTf();
                        Object obj5 = NypfFTf6;
                        if (ADIKda7 || NypfFTf6 == ss1Var2) {
                            uujPn3 uujpn3 = new uujPn3(dzgBfVgY, j3, 2);
                            a9wpCYS5.IlzY9q(uujpn3);
                            obj5 = uujpn3;
                        }
                        dLG4I dlg4i7 = (dLG4I) obj5;
                        boolean pCMOplmOO4 = dzgBfVgY.pCMOplmOO();
                        boolean ADIKda8 = ((i12 & 896) == 256) | a9wpCYS5.ADIKda(dzgBfVgY);
                        Object NypfFTf7 = a9wpCYS5.NypfFTf();
                        if (ADIKda8 || NypfFTf7 == ss1Var2) {
                            i11 = 2;
                            OeH2scV0n oeH2scV0n5 = new OeH2scV0n() { // from class: OBc4hVgi7
                                @Override // defpackage.OeH2scV0n
                                public final Object f6rOkeW() {
                                    int i162 = i11;
                                    RHta768t rHta768t = RHta768t.f6rOkeW;
                                    DzgBfVgY dzgBfVgY2 = dzgBfVgY;
                                    dLG4I dlg4i52 = dlg4i2;
                                    switch (i162) {
                                        case 0:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            dzgBfVgY2.ul9uLJUM();
                                            break;
                                        case 1:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            break;
                                        case 2:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            break;
                                        default:
                                            dlg4i52.invoke(dzgBfVgY2.getKey());
                                            break;
                                    }
                                    return rHta768t;
                                }
                            };
                            a9wpCYS5.IlzY9q(oeH2scV0n5);
                            obj2 = oeH2scV0n5;
                        } else {
                            i11 = 2;
                            obj2 = NypfFTf7;
                        }
                        ag92vGOx1 = ag92vGOx13;
                        clntcv2m = clntcv2m3;
                        gDlMcAC4 = gDlMcAC8;
                        PoseTrack_A9wpCYS a9wpCYS8 = a9wpCYS5;
                        Ads_i8 = i12;
                        PoseTrack_uQ1bq0.ezDzCv6(label3, i7, options, dlg4i7, efpUr, pCMOplmOO4, VqSO4Lt, (OeH2scV0n) obj2, dzgBfVgY.l844Z(), dzgBfVgY.ADIKda(), oeH2scV0n, rGxYDgGQl, a9wpCYS8, 0, 0, 0);
                        a9wpCYS8.VqSO4Lt(false);
                        a9wpCYS3 = a9wpCYS8;
                        UI_i9 = i15;
                        str = HFMOOd6dn2;
                    }
                    obj4 = obj;
                    j3 = j;
                    i12 = Ads_i8;
                    a9wpCYS5 = a9wpCYS3;
                    gDlMcAC7 = gDlMcAC4;
                    clntcv2m2 = clntcv2m;
                    ag92vGOx13 = ag92vGOx1;
                    str2 = str;
                    i15 = UI_i9;
                }
                dlg4i4 = dlg4i;
                a9wpCYS2 = a9wpCYS5;
                a9wpCYS2.VqSO4Lt(false);
                a9wpCYS2.VqSO4Lt(true);
                gDlMcAC3 = gDlMcAC7;
                xxxbs82 = ag92vGOx13;
                i6 = i15;
            }
            v1apS = a9wpCYS2.v1apS();
            if (v1apS == null) {
                v1apS.ul9uLJUM = new OF4w0o(list, obj, dlg4i4, j, j2, xxxbs82, i6, gDlMcAC3, i2, i3);
                return;
            }
            return;
        }
        i5 = i3 & Token.CATCH;
        if (i5 == 0) {
        }
        if (a9wpCYS4.EdgpIq(i12 & 1, (i12 & 4793491) == 4793490)) {
        }
        v1apS = a9wpCYS2.v1apS();
        if (v1apS == null) {
        }
    }

    public static final boolean v1apS(long j, long j2) {
        return j == j2;
    }

    public static String vnhhF08tq(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
            return "CornerRadius.circular(" + EffectDef_q6Jrxn.YjE2wtb2(Float.intBitsToFloat(i)) + ')';
        }
        return "CornerRadius.elliptical(" + EffectDef_q6Jrxn.YjE2wtb2(Float.intBitsToFloat(i)) + ", " + EffectDef_q6Jrxn.YjE2wtb2(Float.intBitsToFloat(i2)) + ')';
    }

    public static String wDcZsq(List list, dLG4I dlg4i) {
        list.getClass();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((l7wYZH) it.next()).whjgU);
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList);
        int size = list.size();
        do {
            size++;
        } while (veVFw0SX.contains(dlg4i.invoke(Integer.valueOf(size))));
        return (String) dlg4i.invoke(Integer.valueOf(size));
    }

    public static float[] wG8XtF(m9fuUr m9fuur, float f, float f2) {
        float f3 = m9fuur.HFMOOd6dn * f;
        float f4 = m9fuur.pCMOplmOO * f2;
        float f5 = m9fuur.ezDzCv6;
        float f6 = m9fuur.ul9uLJUM;
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, (-f5) * f3, (-f6) * f4, TimelineKeyframeEngine.ezDzCv6);
        float[] OOSfM96gc2 = Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, f5 * f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        float[] OOSfM96gc3 = Graphics_yhKfRoIU.OOSfM96gc(m9fuur.AAWjF6fH, m9fuur.QVd7WzeM, m9fuur.l844Z, TimelineKeyframeEngine.ezDzCv6, f6 * f2, TimelineKeyframeEngine.ezDzCv6);
        return new float[]{m9fuur.f6rOkeW + f3 + OOSfM96gc[0], m9fuur.whjgU + f4 + OOSfM96gc[1], (-m9fuur.ADIKda) + OOSfM96gc[2], OOSfM96gc2[0], OOSfM96gc2[1], OOSfM96gc2[2], OOSfM96gc3[0], OOSfM96gc3[1], OOSfM96gc3[2]};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object wZgCypW(j02jqM j02jqm, OeH2scV0n oeH2scV0n, ZoQjxgQI zoQjxgQI) {
        AyfxA ayfxA;
        int i;
        try {
            if (zoQjxgQI instanceof AyfxA) {
                ayfxA = (AyfxA) zoQjxgQI;
                int i2 = ayfxA.QVd7WzeM;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ayfxA.QVd7WzeM = i2 - Integer.MIN_VALUE;
                    Object obj = ayfxA.AAWjF6fH;
                    i = ayfxA.QVd7WzeM;
                    int i3 = 1;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        if (ayfxA.getContext().O6GpiiET(Graphics_k91.VqSO4Lt) != j02jqm) {
                            Analytics_xd5R7wH.UgSSdblux("awaitClose() can only be invoked from the producer context");
                            return null;
                        }
                        ayfxA.ADIKda = (VpuE4n) oeH2scV0n;
                        ayfxA.QVd7WzeM = 1;
                        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(ayfxA));
                        fphcpxco.rj2oTU();
                        j02jqm.LyrUgTu.u7AVZt5(new lhl4S1Q4(i3, fphcpxco));
                        Object VqSO4Lt = fphcpxco.VqSO4Lt();
                        cHVQD chvqd = cHVQD.ADIKda;
                        oeH2scV0n = oeH2scV0n;
                        if (VqSO4Lt == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        OeH2scV0n oeH2scV0n2 = (OeH2scV0n) ayfxA.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        oeH2scV0n = oeH2scV0n2;
                    }
                    oeH2scV0n.f6rOkeW();
                    return RHta768t.f6rOkeW;
                }
            }
            if (i != 0) {
            }
            oeH2scV0n.f6rOkeW();
            return RHta768t.f6rOkeW;
        } catch (Throwable th) {
            oeH2scV0n.f6rOkeW();
            throw th;
        }
        ayfxA = new AyfxA(zoQjxgQI);
        Object obj2 = ayfxA.AAWjF6fH;
        i = ayfxA.QVd7WzeM;
        int i32 = 1;
    }

    public static final void whjgU(Model3D_eCfmV ecfmv, dLG4I dlg4i, PoseTrack_A9wpCYS a9wpCYS, int i) {
        clnTCv2M clntcv2m;
        int i2;
        PoseTrack_A9wpCYS a9wpCYS2 = a9wpCYS;
        a9wpCYS2.tGbU5au(436086855);
        int i3 = (a9wpCYS2.ADIKda(ecfmv) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i3 |= a9wpCYS2.ADIKda(dlg4i) ? 32 : 16;
        }
        if (a9wpCYS2.EdgpIq(i3 & 1, (i3 & 19) != 18)) {
            clnTCv2M clntcv2m2 = (clnTCv2M) a9wpCYS2.QVd7WzeM(PoseTrack_OiS52pa.f6rOkeW);
            String vm8bbaTX = EffectDef_a21.vm8bbaTX("ao", "enabled");
            String kUOY4ghB = clntcv2m2.kUOY4ghB();
            boolean Ads_z = ecfmv.Wfzx5PyIL(vm8bbaTX) >= 0.5f;
            boolean DeqBrqJkz = ecfmv.DeqBrqJkz(vm8bbaTX);
            boolean ADIKda2 = a9wpCYS2.ADIKda(ecfmv) | ((i3 & Token.DOT) == 32) | a9wpCYS2.HFMOOd6dn(vm8bbaTX);
            Object NypfFTf = a9wpCYS2.NypfFTf();
            int i4 = 3;
            if (ADIKda2 || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new PvqQYhWmM(dlg4i, ecfmv, vm8bbaTX, i4);
                a9wpCYS2.IlzY9q(NypfFTf);
            }
            pCMOplmOO(kUOY4ghB, Ads_z, DeqBrqJkz, (dLG4I) NypfFTf, a9wpCYS, 0);
            if (ecfmv.Wfzx5PyIL(vm8bbaTX) < 0.5f) {
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new O0Mcg(ecfmv, dlg4i, i, 6);
                    return;
                }
                return;
            }
            int i5 = i3;
            int i6 = (i5 & 14) | ((i5 << 3) & 896);
            a9wpCYS2 = a9wpCYS;
            Timeline_L4D3H2.v1apS(ecfmv, EffectDef_a21.vm8bbaTX("ao", "strength"), dlg4i, clntcv2m2.zx489t(), TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, i6, 16);
            Timeline_L4D3H2.v1apS(ecfmv, EffectDef_a21.vm8bbaTX("ao", "radius"), dlg4i, clntcv2m2.YaCQAHPC(), TimelineKeyframeEngine.ezDzCv6, a9wpCYS2, i6, 16);
            gUgBW1mY gugbw1my = sSFW472l.f6rOkeW;
            String kd5IhiHe4 = clntcv2m2.kd5IhiHe4(sSFW472l.whjgU(ecfmv.ICM9sxe(), "edit3d").f6rOkeW.name());
            if (kd5IhiHe4 == null) {
                a9wpCYS2.rinpGNjq6(-811753764);
                a9wpCYS2.VqSO4Lt(false);
                i2 = 0;
                clntcv2m = clntcv2m2;
            } else {
                a9wpCYS2.rinpGNjq6(-811753763);
                clntcv2m = clntcv2m2;
                PoseTrack_SOH0xex.whjgU(kd5IhiHe4, null, XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(11), null, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS, 24960, 0, 262122);
                a9wpCYS2 = a9wpCYS;
                i2 = 0;
                a9wpCYS2.VqSO4Lt(false);
            }
            Timeline_L4D3H2.ETXmI(clntcv2m.JixDtWZg8(), null, a9wpCYS2, i2, 2);
        } else {
            a9wpCYS2.VIhQS3();
        }
        d1j8kzvbl v1apS2 = a9wpCYS2.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new O0Mcg(ecfmv, dlg4i, i, 7);
        }
    }

    public static final pgHyA2 yzolvGg(m8KOINc m8koinc, float f, float f2, gNbUC gnbuc, String str, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        Float valueOf = Float.valueOf(f);
        Float valueOf2 = Float.valueOf(f2);
        Object NypfFTf = a9wpCYS.NypfFTf();
        ss1 ss1Var = FIgRr.f6rOkeW;
        if (NypfFTf == ss1Var) {
            NypfFTf = new pgHyA2(m8koinc, valueOf, valueOf2, gnbuc);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        pgHyA2 pghya2 = (pgHyA2) NypfFTf;
        boolean ADIKda2 = a9wpCYS.ADIKda(gnbuc);
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf2 == ss1Var) {
            UI_l9NrQ9 l9nrq9 = new UI_l9NrQ9(valueOf, pghya2, valueOf2, gnbuc, 25);
            a9wpCYS.IlzY9q(l9nrq9);
            NypfFTf2 = l9nrq9;
        }
        EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) NypfFTf2, a9wpCYS);
        boolean ADIKda3 = a9wpCYS.ADIKda(m8koinc);
        Object NypfFTf3 = a9wpCYS.NypfFTf();
        if (ADIKda3 || NypfFTf3 == ss1Var) {
            NypfFTf3 = new Graphics_LOUczobE(m8koinc, 25, pghya2);
            a9wpCYS.IlzY9q(NypfFTf3);
        }
        EffectDef_wMIEmhTEE.pCMOplmOO(pghya2, (dLG4I) NypfFTf3, a9wpCYS);
        return pghya2;
    }
}
