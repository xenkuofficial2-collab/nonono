package defpackage;

import android.graphics.DashPathEffect;
import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final /* synthetic */ class Graphics_ybbTND0Z8 implements dLG4I {
    public final /* synthetic */ xIoW1C AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ Graphics_ybbTND0Z8(KOgPpo kOgPpo, yuVIJjIt yuvijjit, xIoW1C xiow1c, float f, long j, VflyhM vflyhM, bcOBOeMNL bcoboemnl) {
        this.yzolvGg = kOgPpo;
        this.LyrUgTu = yuvijjit;
        this.AAWjF6fH = xiow1c;
        this.QVd7WzeM = f;
        this.ETXmI = j;
        this.wZgCypW = vflyhM;
        this.K9OlLG = bcoboemnl;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x04b9  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        float f;
        bcOBOeMNL bcoboemnl;
        char c;
        float f2;
        k2Ltq f6rOkeW;
        Graphics_mwICN mwicn;
        GH189hEdB gH189hEdB;
        OYFP5 oyfp5;
        float f3;
        float f4;
        float f5;
        OEaAD oEaAD;
        OYFP5 oyfp52;
        float f6;
        float UI_f7;
        float f8;
        GH189hEdB gH189hEdB2;
        OEaAD oEaAD2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        float Ads_f9 = 4.0f;
        Object obj2 = this.K9OlLG;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.LyrUgTu;
        Object obj5 = this.yzolvGg;
        switch (i) {
            case 0:
                KOgPpo kOgPpo = (KOgPpo) obj5;
                yuVIJjIt yuvijjit = (yuVIJjIt) obj4;
                VflyhM vflyhM = (VflyhM) obj3;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj2;
                GH189hEdB gH189hEdB3 = (GH189hEdB) obj;
                gH189hEdB3.getClass();
                long l844Z = gH189hEdB3.l844Z();
                float JYycKj = gH189hEdB3.JYycKj(48.0f);
                xIoW1C xiow1c = this.AAWjF6fH;
                float f10 = this.QVd7WzeM;
                long j = this.ETXmI;
                List<Q0spTb> Nz1TwXGk = EffectDef_merbN6e.Nz1TwXGk(kOgPpo, yuvijjit, l844Z, xiow1c, f10, j, JYycKj);
                rt0wCs rt0wcs = new rt0wCs(gH189hEdB3.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30);
                if (kOgPpo.l844Z() && Nz1TwXGk.size() == 2) {
                    OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
                    f6rOkeW2.AAWjF6fH(Float.intBitsToFloat((int) (((Q0spTb) Nz1TwXGk.get(0)).ezDzCv6 >> 32)), Float.intBitsToFloat((int) (((Q0spTb) Nz1TwXGk.get(0)).ezDzCv6 & 4294967295L)));
                    long HFMOOd6dn = GXIrryl0.HFMOOd6dn(GXIrryl0.ADIKda(((Q0spTb) Nz1TwXGk.get(1)).ezDzCv6, 2.0f), ((Q0spTb) Nz1TwXGk.get(0)).ezDzCv6);
                    f6rOkeW2.ADIKda(Float.intBitsToFloat((int) (HFMOOd6dn >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn & 4294967295L)));
                    GH189hEdB.vw9q9qHLp(gH189hEdB3, f6rOkeW2, XcKdE5p6S.AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB3.JYycKj(4.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                    GH189hEdB.vw9q9qHLp(gH189hEdB3, f6rOkeW2, XcKdE5p6S.lfEweIeJ, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB3.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB3.JYycKj(6.0f), gH189hEdB3.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), 14), 52);
                } else if (!kOgPpo.UgSSdblux()) {
                    gH189hEdB3 = gH189hEdB3;
                    if (Nz1TwXGk.size() == 2) {
                        GH189hEdB.rGxYDgGQl(gH189hEdB3, XcKdE5p6S.AAWjF6fH, ((Q0spTb) Nz1TwXGk.get(0)).ezDzCv6, ((Q0spTb) Nz1TwXGk.get(1)).ezDzCv6, gH189hEdB3.JYycKj(4.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        GH189hEdB.rGxYDgGQl(gH189hEdB3, XcKdE5p6S.lfEweIeJ, ((Q0spTb) Nz1TwXGk.get(0)).ezDzCv6, ((Q0spTb) Nz1TwXGk.get(1)).ezDzCv6, gH189hEdB3.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        for (Q0spTb q0spTb : Nz1TwXGk) {
                            long j2 = q0spTb.ul9uLJUM;
                            String str = q0spTb.f6rOkeW;
                            if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j2, q0spTb.ezDzCv6)) > 1.0f) {
                                bcoboemnl = bcoboemnl2;
                                f = Ads_f9;
                                GH189hEdB.rGxYDgGQl(gH189hEdB3, XcKdE5p6S.lfEweIeJ, q0spTb.ezDzCv6, q0spTb.ul9uLJUM, gH189hEdB3.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            } else {
                                f = Ads_f9;
                                bcoboemnl = bcoboemnl2;
                            }
                            float JYycKj2 = gH189hEdB3.JYycKj(EffectDef_kpF3wsvz.efpUr(str, (String) bcoboemnl.getValue()) ? 12.0f : 9.0f);
                            GH189hEdB gH189hEdB4 = gH189hEdB3;
                            GH189hEdB.nRQYckxJL(gH189hEdB4, XcKdE5p6S.AAWjF6fH, gH189hEdB3.JYycKj(2.0f) + JYycKj2, q0spTb.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            long j3 = XcKdE5p6S.lfEweIeJ;
                            GH189hEdB.nRQYckxJL(gH189hEdB4, j3, JYycKj2, q0spTb.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB3.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                            if (kOgPpo.l844Z() && EffectDef_kpF3wsvz.efpUr(str, "light")) {
                                c = 0;
                                GH189hEdB.nRQYckxJL(gH189hEdB3, j3, gH189hEdB3.JYycKj(3.0f), q0spTb.ul9uLJUM, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                for (int i2 = 0; i2 < 8; i2++) {
                                    double d = (i2 * 3.1415927f) / f;
                                    long floatToRawIntBits = (Float.floatToRawIntBits((float) Math.sin(d)) & 4294967295L) | (Float.floatToRawIntBits((float) Math.cos(d)) << 32);
                                    GH189hEdB.rGxYDgGQl(gH189hEdB3, XcKdE5p6S.lfEweIeJ, GXIrryl0.pCMOplmOO(j2, GXIrryl0.ADIKda(floatToRawIntBits, gH189hEdB3.JYycKj(5.0f))), GXIrryl0.pCMOplmOO(j2, GXIrryl0.ADIKda(floatToRawIntBits, gH189hEdB3.JYycKj(7.0f))), gH189hEdB3.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                }
                            } else {
                                GH189hEdB gH189hEdB5 = gH189hEdB3;
                                c = 0;
                                if (kOgPpo.UgSSdblux() || kOgPpo.l844Z()) {
                                    gH189hEdB3 = gH189hEdB5;
                                    if (EffectDef_kpF3wsvz.efpUr(str, "center")) {
                                        GH189hEdB.rGxYDgGQl(gH189hEdB3, j3, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(gH189hEdB3.JYycKj(f)) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(gH189hEdB3.JYycKj(f)) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L)), gH189hEdB3.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                        f = 4.0f;
                                        GH189hEdB.rGxYDgGQl(gH189hEdB3, j3, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(gH189hEdB3.JYycKj(4.0f)) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(gH189hEdB3.JYycKj(4.0f)) & 4294967295L)), gH189hEdB3.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                        bcoboemnl2 = bcoboemnl;
                                        Ads_f9 = f;
                                    }
                                } else {
                                    QM13DLl5f f6rOkeW3 = VflyhM.f6rOkeW(vflyhM, q0spTb.f6rOkeW, new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020);
                                    long j4 = f6rOkeW3.ezDzCv6;
                                    EffectDef_lpDEzQ097.v1apS(gH189hEdB5, f6rOkeW3, 0L, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(((int) (j4 >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(((int) (j4 & 4294967295L)) / 2.0f) & 4294967295L)), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                                    gH189hEdB3 = gH189hEdB5;
                                }
                            }
                            bcoboemnl2 = bcoboemnl;
                            Ads_f9 = f;
                        }
                        break;
                    }
                } else {
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(kOgPpo.yzolvGg("centerY") + 0.5f) & 4294967295L) | (Float.floatToRawIntBits(kOgPpo.yzolvGg("centerX") + 0.5f) << 32);
                    float yzolvGg = kOgPpo.yzolvGg("radius");
                    float yzolvGg2 = (kOgPpo.yzolvGg("aspect") * yzolvGg) / yuvijjit.ezDzCv6;
                    OEaAD ul9uLJUM = EffectDef_merbN6e.ul9uLJUM(yuvijjit, floatToRawIntBits2, yzolvGg2, yzolvGg, gH189hEdB3, xiow1c, f10, j, 1.0f);
                    long j5 = XcKdE5p6S.lfEweIeJ;
                    GH189hEdB.vw9q9qHLp(gH189hEdB3, ul9uLJUM, j5, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 52);
                    if (kOgPpo.yzolvGg("spread") > 0.01f) {
                        OEaAD ul9uLJUM2 = EffectDef_merbN6e.ul9uLJUM(yuvijjit, floatToRawIntBits2, yzolvGg2, yzolvGg, gH189hEdB3, xiow1c, f10, j, kOgPpo.yzolvGg("spread"));
                        gH189hEdB3 = gH189hEdB3;
                        GH189hEdB.vw9q9qHLp(gH189hEdB3, ul9uLJUM2, j5, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB3.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB3.JYycKj(6.0f), gH189hEdB3.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), 14), 52);
                    } else {
                        gH189hEdB3 = gH189hEdB3;
                    }
                }
                while (r0.hasNext()) {
                }
                break;
            default:
                wrznDVW wrzndvw = (wrznDVW) obj5;
                m9fuUr m9fuur = (m9fuUr) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                BpwpezWGZ bpwpezWGZ = (BpwpezWGZ) obj2;
                GH189hEdB gH189hEdB6 = (GH189hEdB) obj;
                gH189hEdB6.getClass();
                boolean Ads_z = wrzndvw.ul9uLJUM instanceof uPkbNEF;
                xIoW1C xiow1c2 = this.AAWjF6fH;
                if (Ads_z) {
                    f2 = 2.0f;
                    f6rOkeW = new k2Ltq(xiow1c2.f6rOkeW, xiow1c2.whjgU);
                } else {
                    f2 = 2.0f;
                    f6rOkeW = wrzndvw.f6rOkeW();
                }
                float whjgU = f6rOkeW.whjgU();
                float f6rOkeW4 = f6rOkeW.f6rOkeW();
                m9fuur.getClass();
                OYFP5 oyfp53 = new OYFP5(GLRender_Nah0nt.IexGxNR(m9fuur, whjgU, f6rOkeW4));
                int i3 = 1;
                float vnhhF08tq = EffectDef_a21.vnhhF08tq((int) Float.intBitsToFloat((int) (gH189hEdB6.l844Z() >> 32)), (int) Float.intBitsToFloat((int) (gH189hEdB6.l844Z() & 4294967295L)), xiow1c2) * this.QVd7WzeM;
                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB6.l844Z() >> 32)) / f2;
                long j6 = this.ETXmI;
                int i4 = 0;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (j6 >> 32)) + intBitsToFloat;
                float intBitsToFloat3 = Float.intBitsToFloat((int) (j6 & 4294967295L)) + (Float.intBitsToFloat((int) (gH189hEdB6.l844Z() & 4294967295L)) / f2);
                float JYycKj3 = gH189hEdB6.JYycKj(1.0f);
                Graphics_mwICN mwicn2 = new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB6.JYycKj(4.0f), gH189hEdB6.JYycKj(3.0f)}, TimelineKeyframeEngine.ezDzCv6));
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    int i6 = i5 + 1;
                    l7wYZH l7wyzh = (l7wYZH) arrayList.get(i5);
                    OEaAD f6rOkeW5 = Z4fwu.f6rOkeW();
                    for (TIe1hOChq tIe1hOChq : l7wyzh.ezDzCv6) {
                        List list = tIe1hOChq.f6rOkeW;
                        if (list.isEmpty()) {
                            mwicn = mwicn2;
                            gH189hEdB = gH189hEdB6;
                            oyfp5 = oyfp53;
                            f3 = intBitsToFloat2;
                            f4 = vnhhF08tq;
                            f5 = intBitsToFloat3;
                            oEaAD = f6rOkeW5;
                        } else {
                            int i7 = i4;
                            OYFP5 oyfp54 = oyfp53;
                            long HFMOOd6dn2 = Timeline_lw0.HFMOOd6dn(bpwpezWGZ, oyfp54, intBitsToFloat2, vnhhF08tq, intBitsToFloat3, ((VlqFMIt) list.get(i7)).f6rOkeW, ((VlqFMIt) list.get(i7)).whjgU);
                            f6rOkeW5.AAWjF6fH(Float.intBitsToFloat((int) (HFMOOd6dn2 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn2 & 4294967295L)));
                            int whjgU2 = tIe1hOChq.whjgU();
                            int Ads_i8 = 0;
                            while (Ads_i8 < whjgU2) {
                                List list2 = tIe1hOChq.f6rOkeW;
                                VlqFMIt vlqFMIt = (VlqFMIt) list2.get(Ads_i8);
                                Ads_i8++;
                                VlqFMIt vlqFMIt2 = (VlqFMIt) list2.get(Ads_i8 % list2.size());
                                float f11 = vlqFMIt.f6rOkeW;
                                Graphics_mwICN mwicn3 = mwicn2;
                                float f12 = vlqFMIt.whjgU;
                                float f13 = vlqFMIt.l844Z + f11;
                                float f14 = f12 + vlqFMIt.UgSSdblux;
                                float f15 = vlqFMIt2.f6rOkeW;
                                float f16 = f15 + vlqFMIt2.ezDzCv6;
                                float f17 = vlqFMIt2.whjgU;
                                float f18 = vlqFMIt2.ul9uLJUM + f17;
                                long HFMOOd6dn3 = Timeline_lw0.HFMOOd6dn(bpwpezWGZ, oyfp54, intBitsToFloat2, vnhhF08tq, intBitsToFloat3, f15, f17);
                                if (f13 == f11 && f14 == f12 && f16 == f15 && f18 == f17) {
                                    f6rOkeW5.ADIKda(Float.intBitsToFloat((int) (HFMOOd6dn3 >> 32)), Float.intBitsToFloat((int) (HFMOOd6dn3 & 4294967295L)));
                                    oyfp52 = oyfp54;
                                    f6 = intBitsToFloat2;
                                    UI_f7 = vnhhF08tq;
                                    f8 = intBitsToFloat3;
                                    gH189hEdB2 = gH189hEdB6;
                                    oEaAD2 = f6rOkeW5;
                                } else {
                                    long HFMOOd6dn4 = Timeline_lw0.HFMOOd6dn(bpwpezWGZ, oyfp54, intBitsToFloat2, vnhhF08tq, intBitsToFloat3, f13, f14);
                                    long HFMOOd6dn5 = Timeline_lw0.HFMOOd6dn(bpwpezWGZ, oyfp54, intBitsToFloat2, vnhhF08tq, intBitsToFloat3, f16, f18);
                                    oyfp52 = oyfp54;
                                    f6 = intBitsToFloat2;
                                    UI_f7 = vnhhF08tq;
                                    f8 = intBitsToFloat3;
                                    gH189hEdB2 = gH189hEdB6;
                                    float intBitsToFloat4 = Float.intBitsToFloat((int) (HFMOOd6dn4 >> 32));
                                    float intBitsToFloat5 = Float.intBitsToFloat((int) (HFMOOd6dn4 & 4294967295L));
                                    float intBitsToFloat6 = Float.intBitsToFloat((int) (HFMOOd6dn5 >> 32));
                                    float intBitsToFloat7 = Float.intBitsToFloat((int) (HFMOOd6dn5 & 4294967295L));
                                    float intBitsToFloat8 = Float.intBitsToFloat((int) (HFMOOd6dn3 >> 32));
                                    float intBitsToFloat9 = Float.intBitsToFloat((int) (HFMOOd6dn3 & 4294967295L));
                                    OEaAD oEaAD3 = f6rOkeW5;
                                    oEaAD3.HFMOOd6dn(intBitsToFloat4, intBitsToFloat5, intBitsToFloat6, intBitsToFloat7, intBitsToFloat8, intBitsToFloat9);
                                    oEaAD2 = oEaAD3;
                                }
                                mwicn2 = mwicn3;
                                vnhhF08tq = UI_f7;
                                gH189hEdB6 = gH189hEdB2;
                                f6rOkeW5 = oEaAD2;
                                intBitsToFloat2 = f6;
                                intBitsToFloat3 = f8;
                                oyfp54 = oyfp52;
                            }
                            mwicn = mwicn2;
                            oyfp5 = oyfp54;
                            f3 = intBitsToFloat2;
                            f4 = vnhhF08tq;
                            f5 = intBitsToFloat3;
                            gH189hEdB = gH189hEdB6;
                            oEaAD = f6rOkeW5;
                            if (tIe1hOChq.whjgU && list.size() > i3) {
                                oEaAD.UgSSdblux();
                            }
                        }
                        mwicn2 = mwicn;
                        oyfp53 = oyfp5;
                        vnhhF08tq = f4;
                        gH189hEdB6 = gH189hEdB;
                        f6rOkeW5 = oEaAD;
                        intBitsToFloat2 = f3;
                        intBitsToFloat3 = f5;
                        i4 = 0;
                        i3 = 1;
                    }
                    Graphics_mwICN mwicn4 = mwicn2;
                    GH189hEdB gH189hEdB7 = gH189hEdB6;
                    OYFP5 oyfp55 = oyfp53;
                    float f19 = intBitsToFloat2;
                    float f20 = vnhhF08tq;
                    float f21 = intBitsToFloat3;
                    OEaAD oEaAD4 = f6rOkeW5;
                    GH189hEdB.vw9q9qHLp(gH189hEdB7, oEaAD4, FLGa5.ezDzCv6(FLGa5.whjgU, 0.35f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(JYycKj3 * f2, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                    GH189hEdB.vw9q9qHLp(gH189hEdB7, oEaAD4, FLGa5.ezDzCv6(XcKdE5p6S.lfEweIeJ, 0.7f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(JYycKj3, TimelineKeyframeEngine.ezDzCv6, 0, 0, l7wyzh.l844Z == jKjpnh.NONE ? mwicn4 : null, 14), 52);
                    mwicn2 = mwicn4;
                    oyfp53 = oyfp55;
                    i5 = i6;
                    vnhhF08tq = f20;
                    gH189hEdB6 = gH189hEdB7;
                    intBitsToFloat2 = f19;
                    intBitsToFloat3 = f21;
                    i4 = 0;
                    i3 = 1;
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ Graphics_ybbTND0Z8(wrznDVW wrzndvw, xIoW1C xiow1c, m9fuUr m9fuur, float f, long j, ArrayList arrayList, BpwpezWGZ bpwpezWGZ) {
        this.yzolvGg = wrzndvw;
        this.AAWjF6fH = xiow1c;
        this.LyrUgTu = m9fuur;
        this.QVd7WzeM = f;
        this.ETXmI = j;
        this.wZgCypW = arrayList;
        this.K9OlLG = bpwpezWGZ;
    }
}
