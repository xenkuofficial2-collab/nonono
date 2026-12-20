package defpackage;

import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class VJizRZz implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ VJizRZz(XNqlM46 xNqlM46, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, dLG4I dlg4i, long j, long j2) {
        this.ADIKda = 2;
        this.ETXmI = xNqlM46;
        this.yzolvGg = bcoboemnl;
        this.LyrUgTu = bcoboemnl2;
        this.wZgCypW = dlg4i;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        float f;
        long j;
        long j2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.wZgCypW;
        Object obj3 = this.LyrUgTu;
        Object obj4 = this.yzolvGg;
        Object obj5 = this.ETXmI;
        switch (i) {
            case 0:
                Timeline_CIEeezFy cIEeezFy = (Timeline_CIEeezFy) obj5;
                Graphics_R7s6l r7s6l = (Graphics_R7s6l) obj4;
                HashMap hashMap = (HashMap) obj3;
                PoseTrack_IBowIUW iBowIUW = (PoseTrack_IBowIUW) obj2;
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                boolean Ads_z = wrzndvw.ul9uLJUM instanceof WqvhZ9;
                long j3 = this.AAWjF6fH;
                if (!Ads_z) {
                    wrznDVW kYyJL6z = PoseTrack_hIZMnwM.kYyJL6z(wrzndvw, j3, iBowIUW);
                    m9fuUr m9fuur = kYyJL6z.l844Z;
                    String str = kYyJL6z.f6rOkeW;
                    BR5hKZl9 bR5hKZl9 = kYyJL6z.ul9uLJUM;
                    if (!(bR5hKZl9 instanceof uPkbNEF)) {
                        k2Ltq f6rOkeW = kYyJL6z.f6rOkeW();
                        float whjgU = f6rOkeW.whjgU();
                        float f6rOkeW2 = f6rOkeW.f6rOkeW();
                        if (whjgU > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW2 > TimelineKeyframeEngine.ezDzCv6) {
                            m9fuUr m9fuur2 = (m9fuUr) hashMap.get(str);
                            if (m9fuur2 != null) {
                                m9fuur = m9fuur2;
                            }
                            float[] fArr = {TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, whjgU, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f6rOkeW2, whjgU, f6rOkeW2};
                            m9fuur.getClass();
                            Matrix matrix = new Matrix();
                            float f2 = m9fuur.f6rOkeW;
                            float f3 = m9fuur.whjgU;
                            float f4 = m9fuur.HFMOOd6dn * whjgU;
                            float f5 = m9fuur.pCMOplmOO * f6rOkeW2;
                            matrix.preTranslate(f2 + f4, f3 + f5);
                            float f6 = m9fuur.l844Z;
                            if (f6 != TimelineKeyframeEngine.ezDzCv6) {
                                matrix.preRotate(f6);
                            }
                            matrix.preScale(m9fuur.ezDzCv6, m9fuur.ul9uLJUM);
                            matrix.preTranslate(-f4, -f5);
                            matrix.mapPoints(fArr);
                            int efpUr = EffectDef_P7QN3tBz.efpUr(0, 7, 2);
                            float UI_f7 = -3.4028235E38f;
                            float f8 = Float.MAX_VALUE;
                            float Ads_f9 = Float.MAX_VALUE;
                            if (efpUr >= 0) {
                                int i2 = 0;
                                f = -3.4028235E38f;
                                while (true) {
                                    float f10 = fArr[i2];
                                    if (f10 < f8) {
                                        f8 = f10;
                                    }
                                    if (f10 > UI_f7) {
                                        UI_f7 = f10;
                                    }
                                    float f11 = fArr[i2 + 1];
                                    if (f11 < Ads_f9) {
                                        Ads_f9 = f11;
                                    }
                                    if (f11 > f) {
                                        f = f11;
                                    }
                                    if (i2 != efpUr) {
                                        i2 += 2;
                                    }
                                }
                            } else {
                                f = -3.4028235E38f;
                            }
                            break;
                        }
                    } else {
                        PoseTrack_gUo9vfan guo9vfan = ((uPkbNEF) bR5hKZl9).f6rOkeW;
                        m9fuUr m9fuur3 = (m9fuUr) hashMap.get(str);
                        if (m9fuur3 != null) {
                            m9fuur = m9fuur3;
                        }
                        xIoW1C xiow1c = r7s6l.ezDzCv6;
                        break;
                    }
                } else {
                    lfRFENUDn JYycKj = BVWVeKmIb.JYycKj(cIEeezFy.f6rOkeW);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = JYycKj.iterator();
                    while (true) {
                        ListIterator listIterator = (ListIterator) ((rjm8YnxOG) it).AAWjF6fH;
                        if (!listIterator.hasPrevious()) {
                            long j4 = this.QVd7WzeM;
                            break;
                        } else {
                            Object previous = listIterator.previous();
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) previous).AAWjF6fH, wrzndvw.f6rOkeW)) {
                                arrayList.add(previous);
                            }
                        }
                    }
                }
                break;
            case 1:
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj4;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj2;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f;
                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.O6GpiiET, (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), gH189hEdB.JYycKj(3.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB gH189hEdB2 = gH189hEdB;
                float JYycKj2 = gH189hEdB2.JYycKj(5.0f);
                Iterator it2 = ((List) obj5).iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    long j5 = this.AAWjF6fH;
                    long j6 = this.QVd7WzeM;
                    if (!hasNext) {
                        Long l = (Long) bcoboemnl2.getValue();
                        if (l != null) {
                            j = j5;
                            j2 = j6;
                            GH189hEdB gH189hEdB3 = gH189hEdB2;
                            EffectDef_r20.ADIKda(intBitsToFloat, JYycKj2, EffectDef_r20.AAWjF6fH(j5, j6, gH189hEdB2, l.longValue()), XcKdE5p6S.IexGxNR, gH189hEdB3);
                            gH189hEdB2 = gH189hEdB3;
                        } else {
                            j = j5;
                            j2 = j6;
                        }
                        float AAWjF6fH = EffectDef_r20.AAWjF6fH(j, j2, gH189hEdB2, ecfmv.ezDzCv6);
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, XcKdE5p6S.efpUr, (Float.floatToRawIntBits(AAWjF6fH) << 32) | (Float.floatToRawIntBits(gH189hEdB2.JYycKj(4.0f)) & 4294967295L), (Float.floatToRawIntBits(AAWjF6fH) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) - gH189hEdB2.JYycKj(4.0f)) & 4294967295L), gH189hEdB2.JYycKj(2.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        break;
                    } else {
                        long longValue = ((Number) it2.next()).longValue();
                        Long l2 = (Long) bcoboemnl.getValue();
                        if (l2 == null || longValue != l2.longValue()) {
                            GH189hEdB gH189hEdB4 = gH189hEdB2;
                            EffectDef_r20.ADIKda(intBitsToFloat, JYycKj2, EffectDef_r20.AAWjF6fH(j5, j6, gH189hEdB2, longValue), XcKdE5p6S.LjzdkTaiR, gH189hEdB4);
                            gH189hEdB2 = gH189hEdB4;
                        }
                    }
                }
                break;
            default:
                ((dLG4I) ((bcOBOeMNL) obj4).getValue()).invoke(((Model3D_eCfmV) ((bcOBOeMNL) obj3).getValue()).Jtx7w0m(EffectDef_r20.yzolvGg((dLG4I) obj2, this.AAWjF6fH, this.QVd7WzeM, Float.intBitsToFloat((int) (((GXIrryl0) obj).f6rOkeW >> 32)), (int) (((PoseTrack_QktTpJUK) ((XNqlM46) obj5)).lfEweIeJ >> 32))));
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ VJizRZz(Object obj, Object obj2, Object obj3, long j, long j2, Object obj4, int i) {
        this.ADIKda = i;
        this.ETXmI = obj;
        this.yzolvGg = obj2;
        this.LyrUgTu = obj3;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
        this.wZgCypW = obj4;
    }
}
