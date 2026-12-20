package defpackage;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import com.alluka.keyflawx.ui.WaveSharpnessHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_Ug6F1ApM implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ Graphics_Ug6F1ApM(jpJVk jpjvk, XxiMe7 xxiMe7, Float f, VflyhM vflyhM, clnTCv2M clntcv2m, de0C1i de0c1i, de0C1i de0c1i2, DataModel_rDGEZzxE rdgezzxe) {
        this.ADIKda = 1;
        this.ETXmI = jpjvk;
        this.yzolvGg = xxiMe7;
        this.LyrUgTu = f;
        this.wZgCypW = vflyhM;
        this.K9OlLG = clntcv2m;
        this.AAWjF6fH = de0c1i;
        this.QVd7WzeM = de0c1i2;
        this.VqSO4Lt = rdgezzxe;
    }

    public static void drawWaveSharpnessHandle(GH189hEdB gH189hEdB, IUa3s0Q0v iUa3s0Q0v, float f, float f2, float f3, float f4, float f5, de0C1i de0c1i, DataModel_rDGEZzxE rdgezzxe, VflyhM vflyhM) {
        d24Zke d24zke = iUa3s0Q0v.whjgU;
        if (d24zke != d24Zke.OSCILLATE) {
            return;
        }
        List list = pZuL4W.f6rOkeW;
        float f6 = pZuL4W.l844Z(d24zke, iUa3s0Q0v.ezDzCv6).ezDzCv6;
        float computeSharpnessScreenX = WaveSharpnessHelper.computeSharpnessScreenX(f6, f, f2, gH189hEdB.JYycKj(7.5f));
        float pCMOplmOO = EffectDef_gFtJR2g0.pCMOplmOO(f3, f4, f5, de0c1i, 1.18f);
        long ezDzCv6 = FLGa5.ezDzCv6(FLGa5.l844Z, 0.24f);
        float JYycKj = gH189hEdB.JYycKj(1.2f);
        GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv6, (Float.floatToRawIntBits(f + r1) << 32) | (Float.floatToRawIntBits(pCMOplmOO) & 4294967295L), (Float.floatToRawIntBits((f + f2) - r1) << 32) | (Float.floatToRawIntBits(pCMOplmOO) & 4294967295L), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        float JYycKj2 = gH189hEdB.JYycKj(3.5f);
        GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.ezDzCv6(FLGa5.l844Z, 0.4f), (Float.floatToRawIntBits((f2 * 0.5f) + f) << 32) | (Float.floatToRawIntBits(pCMOplmOO - JYycKj2) & 4294967295L), (Float.floatToRawIntBits(UI_r6) << 32) | (Float.floatToRawIntBits(pCMOplmOO + JYycKj2) & 4294967295L), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        long floatToRawIntBits = (Float.floatToRawIntBits(computeSharpnessScreenX) << 32) | (Float.floatToRawIntBits(pCMOplmOO) & 4294967295L);
        EffectDef_gFtJR2g0.Nz1TwXGk(gH189hEdB, floatToRawIntBits, XcKdE5p6S.LjzdkTaiR, rdgezzxe.HFMOOd6dn() == 5);
        EffectDef_gFtJR2g0.IexGxNR(gH189hEdB, VflyhM.f6rOkeW(vflyhM, WaveSharpnessHelper.formatSharpnessLabel(f6), new k9aSAXlAz(XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(9), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020), floatToRawIntBits);
    }

    public static int resolveSamples(jpJVk jpjvk, int i) {
        if (jpjvk instanceof IUa3s0Q0v) {
            IUa3s0Q0v iUa3s0Q0v = (IUa3s0Q0v) jpjvk;
            if (iUa3s0Q0v.whjgU == d24Zke.OSCILLATE) {
                return WaveSharpnessHelper.resolveSampleCount(true, iUa3s0Q0v.ezDzCv6.ezDzCv6, i);
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object ul9uLJUM(Object obj) {
        char c;
        WorkMgr_UtE8I3HR0 utE8I3HR0;
        Float f;
        char c2;
        bcOBOeMNL bcoboemnl;
        KOgPpo kOgPpo;
        GH189hEdB gH189hEdB;
        VflyhM vflyhM;
        float f2;
        long j;
        long j2;
        KOgPpo kOgPpo2 = (KOgPpo) this.AAWjF6fH;
        VflyhM vflyhM2 = (VflyhM) this.QVd7WzeM;
        bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.ETXmI;
        bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.yzolvGg;
        bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.LyrUgTu;
        bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) this.wZgCypW;
        bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) this.K9OlLG;
        bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) this.VqSO4Lt;
        GH189hEdB gH189hEdB2 = (GH189hEdB) obj;
        gH189hEdB2.getClass();
        long l844Z = EffectDef_kg2B870dM.l844Z(bcoboemnl2, bcoboemnl3, bcoboemnl4, bcoboemnl5, bcoboemnl6, gH189hEdB2.l844Z());
        long HFMOOd6dn = EffectDef_kg2B870dM.HFMOOd6dn(bcoboemnl2, bcoboemnl3, bcoboemnl4, bcoboemnl5, bcoboemnl6, gH189hEdB2.l844Z(), gH189hEdB2.JYycKj(24.0f));
        if (EffectDef_kpF3wsvz.efpUr(kOgPpo2.ezDzCv6, "repeater_proximity")) {
            Float LyrUgTu = kOgPpo2.LyrUgTu("shape");
            boolean Ads_z = ModelVideoImportPipeline.JYycKj(LyrUgTu != null ? LyrUgTu.floatValue() : 0.0f) == 1;
            Float LyrUgTu2 = kOgPpo2.LyrUgTu("falloff");
            c = 0;
            Float LyrUgTu3 = ModelVideoImportPipeline.JYycKj(LyrUgTu2 != null ? LyrUgTu2.floatValue() : 0.0f) == 3 ? null : kOgPpo2.LyrUgTu("radius");
            if (Ads_z) {
                Float LyrUgTu4 = kOgPpo2.LyrUgTu("bandAngle");
                f = Float.valueOf(LyrUgTu4 != null ? LyrUgTu4.floatValue() : 0.0f);
            } else {
                f = null;
            }
            c2 = 1;
            utE8I3HR0 = new WorkMgr_UtE8I3HR0(LyrUgTu3, 4, f);
        } else {
            c2 = 1;
            c = 0;
            utE8I3HR0 = null;
        }
        if (utE8I3HR0 != null) {
            float UgSSdblux = EffectDef_kg2B870dM.UgSSdblux(gH189hEdB2.l844Z(), bcoboemnl4, bcoboemnl5);
            float JYycKj = gH189hEdB2.JYycKj(6.0f);
            float JYycKj2 = gH189hEdB2.JYycKj(5.0f);
            float[] fArr = new float[2];
            fArr[c] = JYycKj;
            fArr[c2] = JYycKj2;
            Graphics_mwICN mwicn = new Graphics_mwICN(new DashPathEffect(fArr, TimelineKeyframeEngine.ezDzCv6));
            float JYycKj3 = gH189hEdB2.JYycKj(1.5f);
            Float f3 = (Float) utE8I3HR0.QVd7WzeM;
            Float f4 = (Float) utE8I3HR0.AAWjF6fH;
            Float valueOf = f4 != null ? Float.valueOf(f4.floatValue() * UgSSdblux) : null;
            if (f3 != null) {
                f2 = 0.0f;
                long j3 = l844Z;
                float cos = (float) Math.cos(f3.floatValue() * 0.017453292f);
                float f5 = 2.0f;
                vflyhM = vflyhM2;
                long floatToRawIntBits = (Float.floatToRawIntBits((float) Math.sin(r14)) & 4294967295L) | (Float.floatToRawIntBits(cos) << 32);
                float f6 = -Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
                float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
                long floatToRawIntBits2 = Float.floatToRawIntBits(f6);
                int floatToRawIntBits3 = Float.floatToRawIntBits(intBitsToFloat);
                GH189hEdB gH189hEdB3 = gH189hEdB2;
                long j4 = (floatToRawIntBits3 & 4294967295L) | (floatToRawIntBits2 << 32);
                float intBitsToFloat2 = (Float.intBitsToFloat((int) (gH189hEdB3.l844Z() & 4294967295L)) + Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32))) * 2.0f;
                float floatValue = valueOf != null ? valueOf.floatValue() : 0.0f;
                Iterator it = (floatValue > 0.5f ? oq9Xze3p.w1oFEcp8(Float.valueOf(floatValue), Float.valueOf(-floatValue)) : Timeline_xc1.LjzdkTaiR(Float.valueOf(TimelineKeyframeEngine.ezDzCv6))).iterator();
                while (it.hasNext()) {
                    long pCMOplmOO = GXIrryl0.pCMOplmOO(j3, GXIrryl0.ADIKda(j4, ((Number) it.next()).floatValue()));
                    float UI_f7 = intBitsToFloat2;
                    GH189hEdB gH189hEdB4 = gH189hEdB3;
                    GH189hEdB.rGxYDgGQl(gH189hEdB4, XcKdE5p6S.AAWjF6fH, GXIrryl0.HFMOOd6dn(pCMOplmOO, GXIrryl0.ADIKda(floatToRawIntBits, intBitsToFloat2)), GXIrryl0.pCMOplmOO(pCMOplmOO, GXIrryl0.ADIKda(floatToRawIntBits, intBitsToFloat2)), gH189hEdB3.JYycKj(f5) + JYycKj3, 0, null, 0.6f, 432);
                    GH189hEdB.rGxYDgGQl(gH189hEdB4, XcKdE5p6S.lfEweIeJ, GXIrryl0.HFMOOd6dn(pCMOplmOO, GXIrryl0.ADIKda(floatToRawIntBits, UI_f7)), GXIrryl0.pCMOplmOO(pCMOplmOO, GXIrryl0.ADIKda(floatToRawIntBits, UI_f7)), JYycKj3, 0, mwicn, TimelineKeyframeEngine.ezDzCv6, 464);
                    j3 = j3;
                    gH189hEdB3 = gH189hEdB4;
                    kOgPpo2 = kOgPpo2;
                    bcoboemnl7 = bcoboemnl7;
                    f5 = 2.0f;
                    it = it;
                    intBitsToFloat2 = UI_f7;
                    j4 = j4;
                }
                bcoboemnl = bcoboemnl7;
                kOgPpo = kOgPpo2;
                j = j3;
                gH189hEdB = gH189hEdB3;
            } else if (valueOf == null || valueOf.floatValue() <= 0.5f) {
                gH189hEdB = gH189hEdB2;
                f2 = 0.0f;
                bcoboemnl = bcoboemnl7;
                kOgPpo = kOgPpo2;
                vflyhM = vflyhM2;
                j = l844Z;
            } else {
                l844Z = l844Z;
                gH189hEdB = gH189hEdB2;
                f2 = 0.0f;
                GH189hEdB.nRQYckxJL(gH189hEdB, XcKdE5p6S.AAWjF6fH, valueOf.floatValue(), l844Z, 0.6f, new rt0wCs(gH189hEdB2.JYycKj(2.0f) + JYycKj3, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 96);
                GH189hEdB.nRQYckxJL(gH189hEdB, XcKdE5p6S.lfEweIeJ, valueOf.floatValue(), l844Z, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(JYycKj3, TimelineKeyframeEngine.ezDzCv6, 0, 0, mwicn, 14), Token.ASSIGN_MOD);
                bcoboemnl = bcoboemnl7;
                kOgPpo = kOgPpo2;
                vflyhM = vflyhM2;
            }
            if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(HFMOOd6dn, j)) <= 1.0f) {
                long HFMOOd6dn2 = GXIrryl0.HFMOOd6dn(j, HFMOOd6dn);
                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.lfEweIeJ, HFMOOd6dn, GXIrryl0.pCMOplmOO(HFMOOd6dn, GXIrryl0.ADIKda(GXIrryl0.ezDzCv6(HFMOOd6dn2, GXIrryl0.l844Z(HFMOOd6dn2)), gH189hEdB.JYycKj(22.0f))), gH189hEdB.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                j2 = HFMOOd6dn;
            } else {
                j2 = HFMOOd6dn;
            }
            float JYycKj4 = gH189hEdB.JYycKj(!((Boolean) bcoboemnl.getValue()).booleanValue() ? 12 : 9);
            float JYycKj5 = gH189hEdB.JYycKj(16.0f);
            long j5 = XcKdE5p6S.AAWjF6fH;
            GH189hEdB.rGxYDgGQl(gH189hEdB, j5, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(JYycKj5) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(JYycKj5) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)), gH189hEdB.JYycKj(3.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            GH189hEdB.rGxYDgGQl(gH189hEdB, j5, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(JYycKj5) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(JYycKj5) & 4294967295L)), gH189hEdB.JYycKj(3.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            long j6 = XcKdE5p6S.lfEweIeJ;
            GH189hEdB.rGxYDgGQl(gH189hEdB, j6, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(JYycKj5) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(JYycKj5) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            GH189hEdB.rGxYDgGQl(gH189hEdB, j6, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(JYycKj5) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(JYycKj5) & 4294967295L)), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            long j7 = j2;
            GH189hEdB.nRQYckxJL(gH189hEdB, j5, gH189hEdB.JYycKj(2.0f) + JYycKj4, j7, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
            GH189hEdB.nRQYckxJL(gH189hEdB, j6, JYycKj4, j7, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
            QM13DLl5f f6rOkeW = VflyhM.f6rOkeW(vflyhM, kOgPpo.UgSSdblux, new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020);
            float JYycKj6 = gH189hEdB.JYycKj(6.0f) + JYycKj4;
            EffectDef_lpDEzQ097.v1apS(gH189hEdB, f6rOkeW, 0L, GXIrryl0.pCMOplmOO(j7, (Float.floatToRawIntBits((-((int) (f6rOkeW.ezDzCv6 & 4294967295L))) - gH189hEdB.JYycKj(2.0f)) & 4294967295L) | (Float.floatToRawIntBits(JYycKj6) << 32)), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
            return RHta768t.f6rOkeW;
        }
        bcoboemnl = bcoboemnl7;
        kOgPpo = kOgPpo2;
        gH189hEdB = gH189hEdB2;
        vflyhM = vflyhM2;
        f2 = 0.0f;
        j = l844Z;
        if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(HFMOOd6dn, j)) <= 1.0f) {
        }
        float JYycKj42 = gH189hEdB.JYycKj(!((Boolean) bcoboemnl.getValue()).booleanValue() ? 12 : 9);
        float JYycKj52 = gH189hEdB.JYycKj(16.0f);
        long j52 = XcKdE5p6S.AAWjF6fH;
        GH189hEdB.rGxYDgGQl(gH189hEdB, j52, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(JYycKj52) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(JYycKj52) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)), gH189hEdB.JYycKj(3.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        GH189hEdB.rGxYDgGQl(gH189hEdB, j52, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(JYycKj52) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(JYycKj52) & 4294967295L)), gH189hEdB.JYycKj(3.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        long j62 = XcKdE5p6S.lfEweIeJ;
        GH189hEdB.rGxYDgGQl(gH189hEdB, j62, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(JYycKj52) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(JYycKj52) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L)), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        GH189hEdB.rGxYDgGQl(gH189hEdB, j62, GXIrryl0.HFMOOd6dn(j2, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(JYycKj52) & 4294967295L)), GXIrryl0.pCMOplmOO(j2, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(JYycKj52) & 4294967295L)), gH189hEdB.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        long j72 = j2;
        GH189hEdB.nRQYckxJL(gH189hEdB, j52, gH189hEdB.JYycKj(2.0f) + JYycKj42, j72, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
        GH189hEdB.nRQYckxJL(gH189hEdB, j62, JYycKj42, j72, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
        QM13DLl5f f6rOkeW2 = VflyhM.f6rOkeW(vflyhM, kOgPpo.UgSSdblux, new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020);
        float JYycKj62 = gH189hEdB.JYycKj(6.0f) + JYycKj42;
        EffectDef_lpDEzQ097.v1apS(gH189hEdB, f6rOkeW2, 0L, GXIrryl0.pCMOplmOO(j72, (Float.floatToRawIntBits((-((int) (f6rOkeW2.ezDzCv6 & 4294967295L))) - gH189hEdB.JYycKj(2.0f)) & 4294967295L) | (Float.floatToRawIntBits(JYycKj62) << 32)), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
        return RHta768t.f6rOkeW;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a0c  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0a11  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        GH189hEdB gH189hEdB;
        float f;
        DataModel_yluye yluyeVar;
        long j;
        clnTCv2M clntcv2m;
        GH189hEdB gH189hEdB2;
        int i;
        String zp1t5;
        String v1apS;
        String ETXmI;
        String ZBeCWe1ka;
        int JYycKj;
        long j2;
        String ADIKda;
        float f2;
        int i2;
        float f3;
        float f4;
        long floatToRawIntBits;
        int floatToRawIntBits2;
        int i3;
        boolean Ads_z;
        boolean z2;
        boolean z3;
        int i4;
        int i5 = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.VqSO4Lt;
        Object obj3 = this.K9OlLG;
        Object obj4 = this.wZgCypW;
        Object obj5 = this.LyrUgTu;
        int i6 = 0;
        Object obj6 = this.yzolvGg;
        Object obj7 = this.ETXmI;
        Object obj8 = this.QVd7WzeM;
        Object obj9 = this.AAWjF6fH;
        switch (i5) {
            case 0:
                rt0wCs rt0wcs = (rt0wCs) obj4;
                de0C1i de0c1i = (de0C1i) obj7;
                de0C1i de0c1i2 = (de0C1i) obj6;
                de0C1i de0c1i3 = (de0C1i) obj5;
                rt0wCs rt0wcs2 = (rt0wCs) obj3;
                Hj9E6EAU hj9E6EAU = (Hj9E6EAU) obj2;
                GH189hEdB gH189hEdB3 = (GH189hEdB) obj;
                long j3 = ((FLGa5) ((de0C1i) obj9).getValue()).f6rOkeW;
                long j4 = ((FLGa5) ((de0C1i) obj8).getValue()).f6rOkeW;
                float JYycKj2 = gH189hEdB3.JYycKj(2.0f);
                float f5 = rt0wcs.f6rOkeW;
                float f6 = f5 / 2.0f;
                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32));
                boolean ul9uLJUM = FLGa5.ul9uLJUM(j3, j4);
                ytMFren3v ytmfren3v = ytMFren3v.f6rOkeW;
                if (ul9uLJUM) {
                    gH189hEdB = gH189hEdB3;
                    GH189hEdB.u7AVZt5(gH189hEdB, j3, 0L, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(JYycKj2) << 32) | (Float.floatToRawIntBits(JYycKj2) & 4294967295L), ytmfren3v, TimelineKeyframeEngine.ezDzCv6, 226);
                } else {
                    gH189hEdB = gH189hEdB3;
                    float UI_f7 = intBitsToFloat - (f5 * 2.0f);
                    long floatToRawIntBits3 = (Float.floatToRawIntBits(UI_f7) << 32) | (Float.floatToRawIntBits(UI_f7) & 4294967295L);
                    float max = Math.max(TimelineKeyframeEngine.ezDzCv6, JYycKj2 - f5);
                    GH189hEdB.u7AVZt5(gH189hEdB, j3, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), floatToRawIntBits3, (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max) & 4294967295L), ytmfren3v, TimelineKeyframeEngine.ezDzCv6, 224);
                    float f8 = intBitsToFloat - f5;
                    float Ads_f9 = JYycKj2 - f6;
                    GH189hEdB.u7AVZt5(gH189hEdB, j4, (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), (Float.floatToRawIntBits(f8) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), (Float.floatToRawIntBits(Ads_f9) << 32) | (Float.floatToRawIntBits(Ads_f9) & 4294967295L), rt0wcs, TimelineKeyframeEngine.ezDzCv6, 224);
                }
                long j5 = ((FLGa5) de0c1i.getValue()).f6rOkeW;
                float floatValue = ((Number) de0c1i2.getValue()).floatValue();
                float floatValue2 = ((Number) de0c1i3.getValue()).floatValue();
                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
                float Nz1TwXGk = AudioDecodeAAC_Merged.Nz1TwXGk(0.4f, 0.5f, floatValue2);
                float Nz1TwXGk2 = AudioDecodeAAC_Merged.Nz1TwXGk(0.7f, 0.5f, floatValue2);
                float Nz1TwXGk3 = AudioDecodeAAC_Merged.Nz1TwXGk(0.5f, 0.5f, floatValue2);
                float Nz1TwXGk4 = AudioDecodeAAC_Merged.Nz1TwXGk(0.3f, 0.5f, floatValue2);
                hj9E6EAU.f6rOkeW.yzolvGg();
                OEaAD oEaAD = hj9E6EAU.f6rOkeW;
                oEaAD.AAWjF6fH(0.2f * intBitsToFloat2, Nz1TwXGk3 * intBitsToFloat2);
                oEaAD.ADIKda(Nz1TwXGk * intBitsToFloat2, Nz1TwXGk2 * intBitsToFloat2);
                oEaAD.ADIKda(0.8f * intBitsToFloat2, intBitsToFloat2 * Nz1TwXGk4);
                IY7S3Bi7D iY7S3Bi7D = hj9E6EAU.whjgU;
                iY7S3Bi7D.f6rOkeW.setPath(oEaAD != null ? oEaAD.f6rOkeW : null, false);
                OEaAD oEaAD2 = hj9E6EAU.ezDzCv6;
                oEaAD2.yzolvGg();
                iY7S3Bi7D.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, iY7S3Bi7D.f6rOkeW.getLength() * floatValue, oEaAD2);
                GH189hEdB.vw9q9qHLp(gH189hEdB, hj9E6EAU.ezDzCv6, j5, TimelineKeyframeEngine.ezDzCv6, rt0wcs2, 52);
                return rHta768t;
            case 1:
                jpJVk jpjvk = (jpJVk) obj7;
                XxiMe7 xxiMe7 = (XxiMe7) obj6;
                Float f10 = (Float) obj5;
                VflyhM vflyhM = (VflyhM) obj4;
                clnTCv2M clntcv2m2 = (clnTCv2M) obj3;
                de0C1i de0c1i4 = (de0C1i) obj9;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj2;
                GH189hEdB gH189hEdB4 = (GH189hEdB) obj;
                gH189hEdB4.getClass();
                float JYycKj3 = gH189hEdB4.JYycKj(12.0f);
                float JYycKj4 = gH189hEdB4.JYycKj(34.0f);
                float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB4.l844Z() >> 32)) - (2.0f * JYycKj3);
                boolean ezDzCv6 = iWIkxkFAm.ezDzCv6(jpjvk);
                float intBitsToFloat4 = (Float.intBitsToFloat((int) (gH189hEdB4.l844Z() & 4294967295L)) - JYycKj4) - gH189hEdB4.JYycKj(10.0f);
                float floatValue3 = ((Number) de0c1i4.getValue()).floatValue() - ((Number) ((de0C1i) obj8).getValue()).floatValue();
                if (floatValue3 < 0.001f) {
                    floatValue3 = 0.001f;
                }
                long floatToRawIntBits4 = (Float.floatToRawIntBits((TimelineKeyframeEngine.ezDzCv6 * intBitsToFloat3) + JYycKj3) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, TimelineKeyframeEngine.ezDzCv6)) & 4294967295L);
                long floatToRawIntBits5 = (Float.floatToRawIntBits((1.0f * intBitsToFloat3) + JYycKj3) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, 1.0f)) & 4294967295L);
                long ezDzCv62 = FLGa5.ezDzCv6(FLGa5.l844Z, 0.035f);
                long floatToRawIntBits6 = (Float.floatToRawIntBits(JYycKj3) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, 1.0f)) & 4294967295L);
                float pCMOplmOO = EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, TimelineKeyframeEngine.ezDzCv6) - EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, 1.0f);
                if (pCMOplmOO < TimelineKeyframeEngine.ezDzCv6) {
                    pCMOplmOO = TimelineKeyframeEngine.ezDzCv6;
                }
                GH189hEdB.IexGxNR(gH189hEdB4, ezDzCv62, floatToRawIntBits6, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(pCMOplmOO) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                oXd3UsLWG oxd3uslwg = jpjvk instanceof oXd3UsLWG ? (oXd3UsLWG) jpjvk : null;
                float f11 = 16.0f / (intBitsToFloat3 < 1.0f ? 1.0f : intBitsToFloat3);
                float f12 = (16.0f / (intBitsToFloat4 < 1.0f ? 1.0f : intBitsToFloat4)) * floatValue3;
                int i7 = 0;
                while (true) {
                    Float f13 = f10;
                    if (i7 >= 5) {
                        jpJVk jpjvk2 = jpjvk;
                        RHta768t rHta768t2 = rHta768t;
                        DataModel_rDGEZzxE rdgezzxe2 = rdgezzxe;
                        GH189hEdB gH189hEdB5 = gH189hEdB4;
                        float JYycKj5 = gH189hEdB5.JYycKj(3.0f);
                        float JYycKj6 = gH189hEdB5.JYycKj(3.0f) + EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, 1.0f);
                        k9aSAXlAz k9asaxlaz = UI_exqX7Ra.f6rOkeW;
                        xxiMe7.getClass();
                        Paint paint = xxiMe7.f6rOkeW;
                        Graphics_Huh3c.f6rOkeW(gH189hEdB5.krCyMP().rGxYDgGQl()).drawText("1", JYycKj5, JYycKj6, paint);
                        Graphics_Huh3c.f6rOkeW(gH189hEdB5.krCyMP().rGxYDgGQl()).drawText("0", gH189hEdB5.JYycKj(3.0f), gH189hEdB5.JYycKj(3.0f) + EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, TimelineKeyframeEngine.ezDzCv6), paint);
                        long j6 = FLGa5.l844Z;
                        GH189hEdB.rGxYDgGQl(gH189hEdB4, FLGa5.ezDzCv6(j6, 0.12f), floatToRawIntBits4, floatToRawIntBits5, TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                        if (f13 != null) {
                            float j8bBm6Bc = (EffectDef_p54LN8d.j8bBm6Bc(f13.floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) * intBitsToFloat3) + JYycKj3;
                            f = JYycKj3;
                            GH189hEdB.rGxYDgGQl(gH189hEdB5, FLGa5.ezDzCv6(XcKdE5p6S.LjzdkTaiR, 0.9f), (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(JYycKj4 - gH189hEdB5.JYycKj(4.0f)) & 4294967295L), (Float.floatToRawIntBits(j8bBm6Bc) << 32) | (Float.floatToRawIntBits(gH189hEdB5.JYycKj(4.0f) + JYycKj4 + intBitsToFloat4) & 4294967295L), gH189hEdB5.JYycKj(1.0f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB5.JYycKj(3.0f), gH189hEdB5.JYycKj(3.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                        } else {
                            f = JYycKj3;
                        }
                        if (oxd3uslwg != null) {
                            long ezDzCv63 = FLGa5.ezDzCv6(XcKdE5p6S.LjzdkTaiR, 0.7f);
                            eN7m3vlA en7m3vla = oxd3uslwg.whjgU;
                            GH189hEdB.rGxYDgGQl(gH189hEdB5, ezDzCv63, floatToRawIntBits4, (Float.floatToRawIntBits((en7m3vla.f6rOkeW * intBitsToFloat3) + f) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, en7m3vla.whjgU)) & 4294967295L), gH189hEdB5.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            long ezDzCv64 = FLGa5.ezDzCv6(tIm1TTabZ.nxY6Wnl, 0.7f);
                            eN7m3vlA en7m3vla2 = oxd3uslwg.ezDzCv6;
                            GH189hEdB.rGxYDgGQl(gH189hEdB5, ezDzCv64, floatToRawIntBits5, (Float.floatToRawIntBits((en7m3vla2.f6rOkeW * intBitsToFloat3) + f) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, en7m3vla2.whjgU)) & 4294967295L), gH189hEdB5.JYycKj(1.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                        }
                        IUa3s0Q0v iUa3s0Q0v = jpjvk2 instanceof IUa3s0Q0v ? (IUa3s0Q0v) jpjvk2 : null;
                        if (iUa3s0Q0v == null) {
                            yluyeVar = null;
                        } else if (ezDzCv6) {
                            yluyeVar = iWIkxkFAm.whjgU(iUa3s0Q0v);
                        } else {
                            List list = pZuL4W.f6rOkeW;
                            yluyeVar = pZuL4W.ezDzCv6(iUa3s0Q0v.whjgU, iUa3s0Q0v.ezDzCv6);
                        }
                        if (iUa3s0Q0v != null) {
                            d24Zke d24zke = iUa3s0Q0v.whjgU;
                            if (yluyeVar != null) {
                                float floatValue4 = ((Number) yluyeVar.ADIKda).floatValue();
                                float floatValue5 = ((Number) yluyeVar.AAWjF6fH).floatValue();
                                j = j6;
                                int Ads_i8 = hBhnBnd.f6rOkeW[d24zke.ordinal()];
                                if (Ads_i8 != 1) {
                                    if (Ads_i8 != 2) {
                                        f3 = floatValue5;
                                        if (Ads_i8 != 4) {
                                            if (Ads_i8 == 5) {
                                                float pCMOplmOO2 = EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, floatValue4);
                                                f4 = floatValue4;
                                                floatToRawIntBits = Float.floatToRawIntBits((floatValue4 * intBitsToFloat3) + f);
                                                floatToRawIntBits2 = Float.floatToRawIntBits(pCMOplmOO2);
                                            }
                                            OEaAD f6rOkeW = Z4fwu.f6rOkeW();
                                            float f14 = f;
                                            s8sQG1.UgSSdblux(f6rOkeW, jpjvk2, new uQxpU7YuU(f14, intBitsToFloat3), new PoseTrack_pkzFf(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4), resolveSamples(jpjvk2, 120));
                                            GH189hEdB.vw9q9qHLp(gH189hEdB5, f6rOkeW, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB5.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                                            if (f13 != null) {
                                                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(f13.floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                                GH189hEdB.nRQYckxJL(gH189hEdB5, XcKdE5p6S.LjzdkTaiR, gH189hEdB5.JYycKj(3.0f), (Float.floatToRawIntBits((j8bBm6Bc2 * intBitsToFloat3) + f14) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, jpjvk2.whjgU(j8bBm6Bc2))) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                                                gH189hEdB5 = gH189hEdB5;
                                            }
                                            long j7 = XcKdE5p6S.vnhhF08tq;
                                            GH189hEdB gH189hEdB6 = gH189hEdB5;
                                            GH189hEdB.nRQYckxJL(gH189hEdB6, j7, gH189hEdB5.JYycKj(2.0f), floatToRawIntBits4, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                            GH189hEdB.nRQYckxJL(gH189hEdB6, j7, gH189hEdB5.JYycKj(2.0f), floatToRawIntBits5, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                            if (oxd3uslwg != null) {
                                                eN7m3vlA en7m3vla3 = oxd3uslwg.whjgU;
                                                EffectDef_gFtJR2g0.Nz1TwXGk(gH189hEdB6, (Float.floatToRawIntBits((en7m3vla3.f6rOkeW * intBitsToFloat3) + f14) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, en7m3vla3.whjgU)) & 4294967295L), XcKdE5p6S.LjzdkTaiR, rdgezzxe2.HFMOOd6dn() == 1);
                                                eN7m3vlA en7m3vla4 = oxd3uslwg.ezDzCv6;
                                                EffectDef_gFtJR2g0.Nz1TwXGk(gH189hEdB6, (Float.floatToRawIntBits((en7m3vla4.f6rOkeW * intBitsToFloat3) + f14) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, en7m3vla4.whjgU)) & 4294967295L), tIm1TTabZ.nxY6Wnl, rdgezzxe2.HFMOOd6dn() == 2);
                                            }
                                            if (iUa3s0Q0v != null) {
                                                d24Zke d24zke2 = iUa3s0Q0v.whjgU;
                                                if (yluyeVar != null) {
                                                    long floatToRawIntBits7 = (Float.floatToRawIntBits((((Number) yluyeVar.ADIKda).floatValue() * intBitsToFloat3) + f14) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, ((Number) yluyeVar.AAWjF6fH).floatValue())) & 4294967295L);
                                                    long j8 = XcKdE5p6S.LjzdkTaiR;
                                                    EffectDef_gFtJR2g0.Nz1TwXGk(gH189hEdB6, floatToRawIntBits7, j8, rdgezzxe2.HFMOOd6dn() == 3);
                                                    gH189hEdB2 = gH189hEdB6;
                                                    List list2 = pZuL4W.f6rOkeW;
                                                    LGma1wH l844Z = pZuL4W.l844Z(d24zke2, iUa3s0Q0v.ezDzCv6);
                                                    int UI_i9 = hBhnBnd.f6rOkeW[d24zke2.ordinal()];
                                                    if (UI_i9 != 1) {
                                                        i = 9;
                                                        clntcv2m = clntcv2m2;
                                                        j2 = floatToRawIntBits7;
                                                        if (UI_i9 != 2) {
                                                            f2 = 100.0f;
                                                            if (UI_i9 == 3) {
                                                                ADIKda = lwH0w.pCMOplmOO(ModelVideoImportPipeline.JYycKj(l844Z.f6rOkeW), "×");
                                                            } else if (UI_i9 == 4) {
                                                                i2 = ModelVideoImportPipeline.JYycKj(l844Z.whjgU * 100.0f);
                                                                ADIKda = v9PYFr2V.HFMOOd6dn(i2, "%");
                                                            } else if (UI_i9 != 5) {
                                                                ADIKda = "";
                                                            }
                                                        } else {
                                                            f2 = 100.0f;
                                                        }
                                                        i2 = ModelVideoImportPipeline.JYycKj(l844Z.f6rOkeW * f2);
                                                        ADIKda = v9PYFr2V.HFMOOd6dn(i2, "%");
                                                    } else {
                                                        i = 9;
                                                        clntcv2m = clntcv2m2;
                                                        j2 = floatToRawIntBits7;
                                                        ADIKda = lwH0w.ADIKda(ModelVideoImportPipeline.JYycKj(l844Z.f6rOkeW * 100.0f), "+", "%");
                                                    }
                                                    EffectDef_gFtJR2g0.IexGxNR(gH189hEdB2, VflyhM.f6rOkeW(vflyhM, ADIKda, new k9aSAXlAz(j8, EffectDef_swMCD5Wa.kYyJL6z(i), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020), j2);
                                                    if (iUa3s0Q0v != null) {
                                                        LGma1wH lGma1wH = iUa3s0Q0v.ezDzCv6;
                                                        d24Zke d24zke3 = iUa3s0Q0v.whjgU;
                                                        if (ezDzCv6) {
                                                            drawWaveSharpnessHandle(gH189hEdB2, iUa3s0Q0v, f14, intBitsToFloat3, JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, rdgezzxe2, vflyhM);
                                                            float JYycKj7 = gH189hEdB2.JYycKj(7.5f) + f14;
                                                            float f6rOkeW2 = iWIkxkFAm.f6rOkeW(iUa3s0Q0v);
                                                            float JYycKj8 = intBitsToFloat3 - (gH189hEdB2.JYycKj(7.5f) * 2.0f);
                                                            float f15 = (f6rOkeW2 * (JYycKj8 < 1.0f ? 1.0f : JYycKj8)) + JYycKj7;
                                                            List list3 = pZuL4W.f6rOkeW;
                                                            long floatToRawIntBits8 = (Float.floatToRawIntBits(f15) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, pZuL4W.l844Z(d24zke3, lGma1wH).ul9uLJUM == jveii3.IN ? 0.85f : 0.15f)) & 4294967295L);
                                                            LGma1wH l844Z2 = pZuL4W.l844Z(d24zke3, lGma1wH);
                                                            int i10 = hBhnBnd.f6rOkeW[d24zke3.ordinal()];
                                                            if (i10 == 1) {
                                                                zp1t5 = clntcv2m.zp1t5();
                                                                v1apS = AudioDecodeAAC_Merged.v1apS("%.2f", Float.valueOf(l844Z2.whjgU));
                                                            } else if (i10 != 2) {
                                                                if (i10 != 3) {
                                                                    ZBeCWe1ka = clntcv2m.CEZkj();
                                                                    JYycKj = ModelVideoImportPipeline.JYycKj(l844Z2.f6rOkeW);
                                                                } else {
                                                                    ZBeCWe1ka = clntcv2m.ZBeCWe1ka();
                                                                    JYycKj = ModelVideoImportPipeline.JYycKj(l844Z2.f6rOkeW);
                                                                }
                                                                ETXmI = H6OWkXZ5h.K9OlLG(ZBeCWe1ka, "  ", JYycKj);
                                                                long j9 = tIm1TTabZ.nxY6Wnl;
                                                                GH189hEdB gH189hEdB7 = gH189hEdB2;
                                                                EffectDef_gFtJR2g0.Nz1TwXGk(gH189hEdB7, floatToRawIntBits8, j9, rdgezzxe2.HFMOOd6dn() != 4);
                                                                EffectDef_gFtJR2g0.IexGxNR(gH189hEdB7, VflyhM.f6rOkeW(vflyhM, ETXmI, new k9aSAXlAz(j9, EffectDef_swMCD5Wa.kYyJL6z(i), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020), floatToRawIntBits8);
                                                            } else {
                                                                zp1t5 = clntcv2m.wrzFm();
                                                                v1apS = AudioDecodeAAC_Merged.v1apS("%.2f", Float.valueOf(l844Z2.whjgU));
                                                            }
                                                            ETXmI = v9PYFr2V.ETXmI(zp1t5, "  ", v1apS);
                                                            long j92 = tIm1TTabZ.nxY6Wnl;
                                                            GH189hEdB gH189hEdB72 = gH189hEdB2;
                                                            EffectDef_gFtJR2g0.Nz1TwXGk(gH189hEdB72, floatToRawIntBits8, j92, rdgezzxe2.HFMOOd6dn() != 4);
                                                            EffectDef_gFtJR2g0.IexGxNR(gH189hEdB72, VflyhM.f6rOkeW(vflyhM, ETXmI, new k9aSAXlAz(j92, EffectDef_swMCD5Wa.kYyJL6z(i), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020), floatToRawIntBits8);
                                                        }
                                                    }
                                                    return rHta768t2;
                                                }
                                            }
                                            clntcv2m = clntcv2m2;
                                            gH189hEdB2 = gH189hEdB6;
                                            i = 9;
                                            if (iUa3s0Q0v != null) {
                                            }
                                            return rHta768t2;
                                        }
                                    } else {
                                        f4 = floatValue4;
                                        f3 = floatValue5;
                                        float f16 = (f4 * intBitsToFloat3) + f;
                                        List list4 = pZuL4W.f6rOkeW;
                                        float pCMOplmOO3 = EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, pZuL4W.l844Z(d24zke, iUa3s0Q0v.ezDzCv6).ul9uLJUM == jveii3.IN ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                                        floatToRawIntBits = Float.floatToRawIntBits(f16);
                                        floatToRawIntBits2 = Float.floatToRawIntBits(pCMOplmOO3);
                                    }
                                    GH189hEdB.rGxYDgGQl(gH189hEdB5, FLGa5.ezDzCv6(XcKdE5p6S.LjzdkTaiR, 0.7f), (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L), (Float.floatToRawIntBits((f4 * intBitsToFloat3) + f) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, f3)) & 4294967295L), gH189hEdB5.JYycKj(1.0f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB5.JYycKj(2.0f), gH189hEdB5.JYycKj(2.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                                    OEaAD f6rOkeW3 = Z4fwu.f6rOkeW();
                                    float f142 = f;
                                    s8sQG1.UgSSdblux(f6rOkeW3, jpjvk2, new uQxpU7YuU(f142, intBitsToFloat3), new PoseTrack_pkzFf(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4), resolveSamples(jpjvk2, 120));
                                    GH189hEdB.vw9q9qHLp(gH189hEdB5, f6rOkeW3, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB5.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                                    if (f13 != null) {
                                    }
                                    long j72 = XcKdE5p6S.vnhhF08tq;
                                    GH189hEdB gH189hEdB62 = gH189hEdB5;
                                    GH189hEdB.nRQYckxJL(gH189hEdB62, j72, gH189hEdB5.JYycKj(2.0f), floatToRawIntBits4, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                    GH189hEdB.nRQYckxJL(gH189hEdB62, j72, gH189hEdB5.JYycKj(2.0f), floatToRawIntBits5, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                    if (oxd3uslwg != null) {
                                    }
                                    if (iUa3s0Q0v != null) {
                                    }
                                    clntcv2m = clntcv2m2;
                                    gH189hEdB2 = gH189hEdB62;
                                    i = 9;
                                    if (iUa3s0Q0v != null) {
                                    }
                                    return rHta768t2;
                                }
                                f3 = floatValue5;
                                f4 = floatValue4;
                                float f17 = (f4 * intBitsToFloat3) + f;
                                float pCMOplmOO4 = EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, f3 >= 0.5f ? 1.0f : TimelineKeyframeEngine.ezDzCv6);
                                floatToRawIntBits = Float.floatToRawIntBits(f17);
                                floatToRawIntBits2 = Float.floatToRawIntBits(pCMOplmOO4);
                                GH189hEdB.rGxYDgGQl(gH189hEdB5, FLGa5.ezDzCv6(XcKdE5p6S.LjzdkTaiR, 0.7f), (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L), (Float.floatToRawIntBits((f4 * intBitsToFloat3) + f) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, f3)) & 4294967295L), gH189hEdB5.JYycKj(1.0f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB5.JYycKj(2.0f), gH189hEdB5.JYycKj(2.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                                OEaAD f6rOkeW32 = Z4fwu.f6rOkeW();
                                float f1422 = f;
                                s8sQG1.UgSSdblux(f6rOkeW32, jpjvk2, new uQxpU7YuU(f1422, intBitsToFloat3), new PoseTrack_pkzFf(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4), resolveSamples(jpjvk2, 120));
                                GH189hEdB.vw9q9qHLp(gH189hEdB5, f6rOkeW32, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB5.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                                if (f13 != null) {
                                }
                                long j722 = XcKdE5p6S.vnhhF08tq;
                                GH189hEdB gH189hEdB622 = gH189hEdB5;
                                GH189hEdB.nRQYckxJL(gH189hEdB622, j722, gH189hEdB5.JYycKj(2.0f), floatToRawIntBits4, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                GH189hEdB.nRQYckxJL(gH189hEdB622, j722, gH189hEdB5.JYycKj(2.0f), floatToRawIntBits5, TimelineKeyframeEngine.ezDzCv6, null, 120);
                                if (oxd3uslwg != null) {
                                }
                                if (iUa3s0Q0v != null) {
                                }
                                clntcv2m = clntcv2m2;
                                gH189hEdB2 = gH189hEdB622;
                                i = 9;
                                if (iUa3s0Q0v != null) {
                                }
                                return rHta768t2;
                            }
                        }
                        j = j6;
                        OEaAD f6rOkeW322 = Z4fwu.f6rOkeW();
                        float f14222 = f;
                        s8sQG1.UgSSdblux(f6rOkeW322, jpjvk2, new uQxpU7YuU(f14222, intBitsToFloat3), new PoseTrack_pkzFf(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4), resolveSamples(jpjvk2, 120));
                        GH189hEdB.vw9q9qHLp(gH189hEdB5, f6rOkeW322, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB5.JYycKj(1.5f), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22), 52);
                        if (f13 != null) {
                        }
                        long j7222 = XcKdE5p6S.vnhhF08tq;
                        GH189hEdB gH189hEdB6222 = gH189hEdB5;
                        GH189hEdB.nRQYckxJL(gH189hEdB6222, j7222, gH189hEdB5.JYycKj(2.0f), floatToRawIntBits4, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        GH189hEdB.nRQYckxJL(gH189hEdB6222, j7222, gH189hEdB5.JYycKj(2.0f), floatToRawIntBits5, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        if (oxd3uslwg != null) {
                        }
                        if (iUa3s0Q0v != null) {
                        }
                        clntcv2m = clntcv2m2;
                        gH189hEdB2 = gH189hEdB6222;
                        i = 9;
                        if (iUa3s0Q0v != null) {
                        }
                        return rHta768t2;
                    }
                    float f18 = i7 / 4.0f;
                    boolean Ads_z4 = i7 == 0 || i7 == 4;
                    if (!Ads_z4 || oxd3uslwg == null) {
                        i3 = i7;
                    } else {
                        i3 = i7;
                        if (Math.abs(oxd3uslwg.whjgU.f6rOkeW - f18) < f11 || Math.abs(oxd3uslwg.ezDzCv6.f6rOkeW - f18) < f11) {
                            Ads_z = true;
                            if (Ads_z4 || oxd3uslwg == null) {
                                z2 = Ads_z;
                            } else {
                                z2 = Ads_z;
                                if (Math.abs(oxd3uslwg.whjgU.whjgU - f18) < f12 || Math.abs(oxd3uslwg.ezDzCv6.whjgU - f18) < f12) {
                                    z3 = true;
                                    RHta768t rHta768t3 = rHta768t;
                                    DataModel_rDGEZzxE rdgezzxe3 = rdgezzxe;
                                    long j10 = FLGa5.l844Z;
                                    boolean z5 = z3;
                                    float f19 = (f18 * intBitsToFloat3) + JYycKj3;
                                    jpJVk jpjvk3 = jpjvk;
                                    GH189hEdB.rGxYDgGQl(gH189hEdB4, FLGa5.ezDzCv6(j10, z2 ? 0.18f : 0.07f), (Float.floatToRawIntBits(f19) << 32) | (Float.floatToRawIntBits(JYycKj4) & 4294967295L), (Float.floatToRawIntBits(f19) << 32) | (Float.floatToRawIntBits(JYycKj4 + intBitsToFloat4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                    GH189hEdB.rGxYDgGQl(gH189hEdB4, FLGa5.ezDzCv6(j10, z5 ? 0.18f : Ads_z4 ? 0.14f : 0.07f), (Float.floatToRawIntBits(JYycKj3) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, f18)) & 4294967295L), (Float.floatToRawIntBits(JYycKj3 + intBitsToFloat3) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, f18)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                                    i7 = i3 + 1;
                                    f10 = f13;
                                    rHta768t = rHta768t3;
                                    rdgezzxe = rdgezzxe3;
                                    jpjvk = jpjvk3;
                                }
                            }
                            z3 = false;
                            RHta768t rHta768t32 = rHta768t;
                            DataModel_rDGEZzxE rdgezzxe32 = rdgezzxe;
                            long j102 = FLGa5.l844Z;
                            boolean z52 = z3;
                            float f192 = (f18 * intBitsToFloat3) + JYycKj3;
                            jpJVk jpjvk32 = jpjvk;
                            GH189hEdB.rGxYDgGQl(gH189hEdB4, FLGa5.ezDzCv6(j102, z2 ? 0.18f : 0.07f), (Float.floatToRawIntBits(f192) << 32) | (Float.floatToRawIntBits(JYycKj4) & 4294967295L), (Float.floatToRawIntBits(f192) << 32) | (Float.floatToRawIntBits(JYycKj4 + intBitsToFloat4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                            if (z52) {
                            }
                            GH189hEdB.rGxYDgGQl(gH189hEdB4, FLGa5.ezDzCv6(j102, z52 ? 0.18f : Ads_z4 ? 0.14f : 0.07f), (Float.floatToRawIntBits(JYycKj3) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, f18)) & 4294967295L), (Float.floatToRawIntBits(JYycKj3 + intBitsToFloat3) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, f18)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                            i7 = i3 + 1;
                            f10 = f13;
                            rHta768t = rHta768t32;
                            rdgezzxe = rdgezzxe32;
                            jpjvk = jpjvk32;
                        }
                    }
                    Ads_z = false;
                    if (Ads_z4) {
                    }
                    z2 = Ads_z;
                    z3 = false;
                    RHta768t rHta768t322 = rHta768t;
                    DataModel_rDGEZzxE rdgezzxe322 = rdgezzxe;
                    long j1022 = FLGa5.l844Z;
                    boolean z522 = z3;
                    float f1922 = (f18 * intBitsToFloat3) + JYycKj3;
                    jpJVk jpjvk322 = jpjvk;
                    GH189hEdB.rGxYDgGQl(gH189hEdB4, FLGa5.ezDzCv6(j1022, z2 ? 0.18f : 0.07f), (Float.floatToRawIntBits(f1922) << 32) | (Float.floatToRawIntBits(JYycKj4) & 4294967295L), (Float.floatToRawIntBits(f1922) << 32) | (Float.floatToRawIntBits(JYycKj4 + intBitsToFloat4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                    if (z522) {
                    }
                    GH189hEdB.rGxYDgGQl(gH189hEdB4, FLGa5.ezDzCv6(j1022, z522 ? 0.18f : Ads_z4 ? 0.14f : 0.07f), (Float.floatToRawIntBits(JYycKj3) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, f18)) & 4294967295L), (Float.floatToRawIntBits(JYycKj3 + intBitsToFloat3) << 32) | (Float.floatToRawIntBits(EffectDef_gFtJR2g0.pCMOplmOO(JYycKj4, floatValue3, intBitsToFloat4, de0c1i4, f18)) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, 504);
                    i7 = i3 + 1;
                    f10 = f13;
                    rHta768t = rHta768t322;
                    rdgezzxe = rdgezzxe322;
                    jpjvk = jpjvk322;
                }
                break;
            case 2:
                wipCQj wipcqj = (wipCQj) obj8;
                hwENHFgmw hwenhfgmw = (hwENHFgmw) obj7;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj3;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj2;
                BxF2jE bxF2jE = (BxF2jE) obj;
                bxF2jE.getClass();
                if (!((tVNqZI) obj9).ezDzCv6() && !wipcqj.ul9uLJUM() && !hwenhfgmw.f6rOkeW()) {
                    bcoboemnl.setValue(bxF2jE);
                    Boolean bool = Boolean.FALSE;
                    bcoboemnl2.setValue(bool);
                    bcoboemnl3.setValue(bool);
                    bcoboemnl4.setValue(null);
                    bcoboemnl5.setValue(bool);
                }
                return rHta768t;
            case 3:
                clnTCv2M clntcv2m3 = (clnTCv2M) obj8;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj7;
                String str = (String) obj6;
                BiWD0 biWD0 = (BiWD0) obj5;
                QWR0q2V qWR0q2V = (QWR0q2V) obj4;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj3;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj2;
                String str2 = (String) obj;
                str2.getClass();
                List list5 = ((wrznDVW) obj9).wZgCypW;
                Iterator it = list5.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i4 = -1;
                    } else if (EffectDef_kpF3wsvz.efpUr(((l7wYZH) it.next()).f6rOkeW, str2)) {
                        i4 = i6;
                    } else {
                        i6++;
                    }
                }
                l7wYZH l7wyzh = (l7wYZH) BVWVeKmIb.rhcemTaC(list5, i4);
                if (l7wyzh != null) {
                    l7wYZH f6rOkeW4 = l7wYZH.f6rOkeW(l7wyzh, EffectDef_yk.UhKhm3qDn(), EffectDef_rFNUJbAal.wDcZsq(list5, new SLua6ZE(1, clntcv2m3, clnTCv2M.class, "maskName", "maskName(I)Ljava/lang/String;", 0, 0, 6)), null, null, null, false, null, null, 252);
                    String str3 = f6rOkeW4.f6rOkeW;
                    ArrayList arrayList = new ArrayList(list5);
                    arrayList.add(i4 + 1, f6rOkeW4);
                    Timeline_G5BExk.jaf6vzc1U(ku1ncc8j, str, arrayList);
                    for (VYOb3qYYf vYOb3qYYf : VYOb3qYYf.whjgU()) {
                        String str4 = l7wyzh.f6rOkeW;
                        str4.getClass();
                        vYOb3qYYf.getClass();
                        List ADIKda2 = biWD0.ADIKda(str, H6OWkXZ5h.rj2oTU("mask:", str4, ":", vYOb3qYYf.getId()));
                        if (!ADIKda2.isEmpty()) {
                            str3.getClass();
                            biWD0.UgSSdblux(str, H6OWkXZ5h.rj2oTU("mask:", str3, ":", vYOb3qYYf.getId()), ADIKda2);
                        }
                    }
                    bcoboemnl6.setValue(new DiUbf(str, qWR0q2V, str3));
                    bcoboemnl7.setValue(null);
                }
                return rHta768t;
            case 4:
                AssetMgmt_Yu0bm yu0bm = (AssetMgmt_Yu0bm) obj9;
                List list6 = ((wrznDVW) obj8).wZgCypW;
                DataModel_ku1nCC8J ku1ncc8j2 = (DataModel_ku1nCC8J) obj7;
                String str5 = (String) obj6;
                BiWD0 biWD02 = (BiWD0) obj5;
                QWR0q2V qWR0q2V2 = (QWR0q2V) obj4;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) obj3;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) obj2;
                String str6 = (String) obj;
                str6.getClass();
                if (EffectDef_kpF3wsvz.efpUr((String) yu0bm.HFMOOd6dn.getValue(), str6)) {
                    yu0bm.l844Z();
                }
                Iterator it2 = list6.iterator();
                int i11 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i11 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((l7wYZH) it2.next()).f6rOkeW, str6)) {
                        i11++;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj10 : list6) {
                    if (!EffectDef_kpF3wsvz.efpUr(((l7wYZH) obj10).f6rOkeW, str6)) {
                        arrayList2.add(obj10);
                    }
                }
                Timeline_G5BExk.jaf6vzc1U(ku1ncc8j2, str5, arrayList2);
                Da39ps<VYOb3qYYf> whjgU = VYOb3qYYf.whjgU();
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(whjgU, 10));
                for (VYOb3qYYf vYOb3qYYf2 : whjgU) {
                    vYOb3qYYf2.getClass();
                    arrayList3.add("mask:" + str6 + ":" + vYOb3qYYf2.getId());
                }
                int size = arrayList3.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj11 = arrayList3.get(i12);
                    i12++;
                    biWD02.UgSSdblux(str5, (String) obj11, iSrlW8ZYG.ADIKda);
                }
                int size2 = arrayList2.size() - 1;
                if (i11 > size2) {
                    i11 = size2;
                }
                l7wYZH l7wyzh2 = (l7wYZH) BVWVeKmIb.rhcemTaC(arrayList2, i11);
                bcoboemnl8.setValue(new DiUbf(str5, qWR0q2V2, l7wyzh2 != null ? l7wyzh2.f6rOkeW : null));
                bcoboemnl9.setValue(null);
                return rHta768t;
            case 5:
                return ul9uLJUM(obj);
            default:
                AssetMgmt_Yu0bm yu0bm2 = (AssetMgmt_Yu0bm) obj9;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj8;
                DataModel_EyVXRY eyVXRY2 = (DataModel_EyVXRY) obj7;
                Graphics_VfGLH9F vfGLH9F = (Graphics_VfGLH9F) obj6;
                AssetMgmt_rZXh6A5 rzxh6a5 = (AssetMgmt_rZXh6A5) obj5;
                EXaioM eXaioM = (EXaioM) obj4;
                String str7 = (String) obj3;
                String str8 = (String) obj2;
                List list7 = (List) obj;
                list7.getClass();
                if (!list7.isEmpty()) {
                    ePIJk3pl epijk3pl = (ePIJk3pl) eyVXRY.ADIKda;
                    yu0bm2.getClass();
                    ePIJk3pl QVd7WzeM = AssetMgmt_Yu0bm.QVd7WzeM(epijk3pl, list7);
                    eyVXRY.ADIKda = QVd7WzeM;
                    dihi0xo dihi0xoVar = (dihi0xo) eyVXRY2.ADIKda;
                    ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list7, 10));
                    Iterator it3 = list7.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(Long.valueOf(((TLjlLQ) it3.next()).f6rOkeW));
                    }
                    if (!arrayList4.isEmpty()) {
                        dihi0xoVar = new dihi0xo(Math.min(dihi0xoVar != null ? dihi0xoVar.f6rOkeW : Long.MAX_VALUE, ((Number) BVWVeKmIb.jaf6vzc1U(arrayList4)).longValue()), Math.max(dihi0xoVar != null ? dihi0xoVar.whjgU : Long.MIN_VALUE, ((Number) BVWVeKmIb.ZcicS(arrayList4)).longValue()));
                    }
                    eyVXRY2.ADIKda = dihi0xoVar;
                    EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) vfGLH9F.QVd7WzeM, null, null, new VdQjB(yu0bm2, rzxh6a5, eXaioM, vfGLH9F, str7, str8, dihi0xoVar, QVd7WzeM, null, 2), 3);
                }
                return rHta768t;
        }
    }

    public /* synthetic */ Graphics_Ug6F1ApM(de0C1i de0c1i, de0C1i de0c1i2, rt0wCs rt0wcs, de0C1i de0c1i3, lmSQ2x lmsq2x, lmSQ2x lmsq2x2, rt0wCs rt0wcs2, Hj9E6EAU hj9E6EAU) {
        this.ADIKda = 0;
        this.AAWjF6fH = de0c1i;
        this.QVd7WzeM = de0c1i2;
        this.wZgCypW = rt0wcs;
        this.ETXmI = de0c1i3;
        this.yzolvGg = lmsq2x;
        this.LyrUgTu = lmsq2x2;
        this.K9OlLG = rt0wcs2;
        this.VqSO4Lt = hj9E6EAU;
    }

    public /* synthetic */ Graphics_Ug6F1ApM(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
        this.wZgCypW = obj6;
        this.K9OlLG = obj7;
        this.VqSO4Lt = obj8;
    }
}
