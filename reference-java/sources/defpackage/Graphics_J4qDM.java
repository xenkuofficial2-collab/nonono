package defpackage;

import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class Graphics_J4qDM {
    public static final long f6rOkeW;
    public static final long whjgU;

    static {
        long j = FLGa5.l844Z;
        f6rOkeW = j;
        whjgU = FLGa5.ezDzCv6(j, 0.32f);
    }

    public static final float AAWjF6fH(GH189hEdB gH189hEdB) {
        return gGXc3OEx.whjgU(gH189hEdB.l844Z()) * 0.018f;
    }

    public static final void ADIKda(GH189hEdB gH189hEdB, Graphics_k9dQ8 k9dq8, long j, float f, float f2, dLG4I dlg4i) {
        UI_un0 krCyMP = gH189hEdB.krCyMP();
        long kYyJL6z = krCyMP.kYyJL6z();
        krCyMP.rGxYDgGQl().HFMOOd6dn();
        try {
            UI_UCRH6ME ucrh6me = (UI_UCRH6ME) krCyMP.AAWjF6fH;
            float f3 = f / 2.0f;
            ucrh6me.wG8XtF(Float.intBitsToFloat((int) (j >> 32)) - f3, Float.intBitsToFloat((int) (j & 4294967295L)) - f3);
            ucrh6me.kYyJL6z((Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), f2);
            ucrh6me.u7AVZt5(f / k9dq8.whjgU, f / k9dq8.ezDzCv6, 0L);
            dlg4i.invoke(gH189hEdB);
        } finally {
            v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
        }
    }

    public static final void HFMOOd6dn(GH189hEdB gH189hEdB, Graphics_kjxMy4j kjxmy4j, long j, float f) {
        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
        float f2 = kjxmy4j.f6rOkeW;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
        float f3 = kjxmy4j.whjgU;
        float max = Math.max(intBitsToFloat / f2, intBitsToFloat2 / f3);
        UI_un0 krCyMP = gH189hEdB.krCyMP();
        long kYyJL6z = krCyMP.kYyJL6z();
        krCyMP.rGxYDgGQl().HFMOOd6dn();
        try {
            UI_UCRH6ME ucrh6me = (UI_UCRH6ME) krCyMP.AAWjF6fH;
            UI_un0 un0Var = (UI_un0) ucrh6me.AAWjF6fH;
            ucrh6me.wG8XtF(((Float.intBitsToFloat((int) (un0Var.kYyJL6z() >> 32)) - (f2 * max)) / 2.0f) + Float.intBitsToFloat((int) (j >> 32)), ((Float.intBitsToFloat((int) (un0Var.kYyJL6z() & 4294967295L)) - (f3 * max)) / 2.0f) + Float.intBitsToFloat((int) (j & 4294967295L)));
            ucrh6me.u7AVZt5(max, max, 0L);
            GH189hEdB.KGq6Kc274(gH189hEdB, kjxmy4j.ezDzCv6, (Float.floatToRawIntBits(f2 * (-2.0f)) << 32) | (Float.floatToRawIntBits((-2.0f) * f3) & 4294967295L), (Float.floatToRawIntBits(f2 * 5.0f) << 32) | (Float.floatToRawIntBits(f3 * 5.0f) & 4294967295L), f, null, Token.DOT);
        } finally {
            v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
        }
    }

    public static final long QVd7WzeM(GH189hEdB gH189hEdB, float f) {
        float intBitsToFloat = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * ((float) Math.sin(f * 6.2831855f)) * 0.22f) + Float.intBitsToFloat((int) (gH189hEdB.K54fJgGL() >> 32));
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * ((float) Math.sin(r9 * 2.0f)) * 0.14f) + Float.intBitsToFloat((int) (gH189hEdB.K54fJgGL() & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static void UgSSdblux(GH189hEdB gH189hEdB, Graphics_k9dQ8 k9dq8, long j, float f, float f2, float f3, int i) {
        if ((i & 8) != 0) {
            f2 = TimelineKeyframeEngine.ezDzCv6;
        }
        float f4 = f2;
        if ((i & 16) != 0) {
            f3 = 1.0f;
        }
        ADIKda(gH189hEdB, k9dq8, j, f, f4, new PIA2h9l(k9dq8, f3, 0));
    }

    public static final void ezDzCv6(HUv7hD6 hUv7hD6, Bitmap bitmap, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        xxxBs8 xxxbs82;
        HUv7hD6 hUv7hD62;
        a9wpCYS.tGbU5au(-1664090291);
        int i2 = 2;
        int i3 = (i & 6) == 0 ? (a9wpCYS.l844Z(hUv7hD6.ordinal()) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.ADIKda(bitmap) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            xxxbs82 = xxxbs8;
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs82) ? 256 : Token.CATCH;
        } else {
            xxxbs82 = xxxbs8;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & Token.DOTDOT) != 146)) {
            int i4 = i3 & 14;
            boolean Ads_z = i4 == 4;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == ss1Var) {
                hUv7hD62 = hUv7hD6;
                ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(hUv7hD62 == HUv7hD6.AAWjF6fH ? "twitch" : "camera_shake");
                if (whjgU2 == null) {
                    NypfFTf = LQieKsISC.ADIKda;
                } else {
                    List<uPO8W> list = whjgU2.ul9uLJUM;
                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv >= 16 ? ABtCvv : 16);
                    for (uPO8W upo8w : list) {
                        linkedHashMap.put(upo8w.f6rOkeW, Float.valueOf(whjgU2.UgSSdblux(upo8w)));
                    }
                    NypfFTf = linkedHashMap;
                }
                a9wpCYS.IlzY9q(NypfFTf);
            } else {
                hUv7hD62 = hUv7hD6;
            }
            Map map = (Map) NypfFTf;
            boolean HFMOOd6dn = a9wpCYS.HFMOOd6dn(bitmap);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn || NypfFTf2 == ss1Var) {
                NypfFTf2 = new Graphics_kjxMy4j(bitmap);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            Graphics_kjxMy4j kjxmy4j = (Graphics_kjxMy4j) NypfFTf2;
            Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
            Object NypfFTf3 = a9wpCYS.NypfFTf();
            if (NypfFTf3 == ss1Var) {
                NypfFTf3 = new XV0gxQ(i2, (Skjdi) null);
                a9wpCYS.IlzY9q(NypfFTf3);
            }
            bcOBOeMNL BeCsUfuE = EffectDef_lpDEzQ097.BeCsUfuE(a9wpCYS, (HZG6iE9) NypfFTf3, valueOf);
            xxxBs8 u7AVZt5 = EffectDef_dw.u7AVZt5(xxxbs82);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(BeCsUfuE) | (i4 == 4) | a9wpCYS.HFMOOd6dn(kjxmy4j) | a9wpCYS.ADIKda(map);
            Object NypfFTf4 = a9wpCYS.NypfFTf();
            if (HFMOOd6dn2 || NypfFTf4 == ss1Var) {
                UI_vCrHxP vcrhxp = new UI_vCrHxP(hUv7hD62, kjxmy4j, map, BeCsUfuE, 1);
                a9wpCYS.IlzY9q(vcrhxp);
                NypfFTf4 = vcrhxp;
            }
            EffectDef_wUzRf.f6rOkeW(u7AVZt5, (dLG4I) NypfFTf4, a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(hUv7hD6, bitmap, xxxbs82, i, 2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(HUv7hD6 hUv7hD6, Bitmap bitmap, boolean Ads_z, long j, xxxBs8 xxxbs8, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        boolean HFMOOd6dn;
        Object NypfFTf;
        a9wpCYS.tGbU5au(853914745);
        int i3 = i | (a9wpCYS.l844Z(hUv7hD6.ordinal()) ? 4 : 2) | (a9wpCYS.ADIKda(bitmap) ? 32 : 16) | (a9wpCYS.pCMOplmOO(Ads_z) ? 256 : Token.CATCH) | (a9wpCYS.UgSSdblux(j) ? 2048 : 1024);
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 9363) != 9362)) {
            if (hUv7hD6 == HUv7hD6.AAWjF6fH || hUv7hD6 == HUv7hD6.QVd7WzeM) {
                a9wpCYS.rinpGNjq6(-116880763);
                ezDzCv6(hUv7hD6, bitmap, xxxbs8, a9wpCYS, (i3 & Token.VAR) | 384);
                a9wpCYS.VqSO4Lt(false);
                d1j8kzvbl v1apS = a9wpCYS.v1apS();
                if (v1apS != null) {
                    v1apS.ul9uLJUM = new Graphics_coblha(hUv7hD6, bitmap, Ads_z, j, xxxbs8, i, 0);
                    return;
                }
                return;
            }
            a9wpCYS.rinpGNjq6(-126156087);
            a9wpCYS.VqSO4Lt(false);
            boolean HFMOOd6dn2 = a9wpCYS.HFMOOd6dn(bitmap) | ((i3 & 896) == 256);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (HFMOOd6dn2 || NypfFTf2 == ss1Var) {
                NypfFTf2 = new Graphics_k9dQ8(bitmap, Ads_z);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            Graphics_k9dQ8 k9dq8 = (Graphics_k9dQ8) NypfFTf2;
            m8KOINc BeCsUfuE = EffectDef_rFNUJbAal.BeCsUfuE("fx-thumb", a9wpCYS, 0);
            int i4 = 2400;
            switch (hUv7hD6.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 10:
                case 11:
                    i2 = i4;
                    pgHyA2 yzolvGg = EffectDef_rFNUJbAal.yzolvGg(BeCsUfuE, TimelineKeyframeEngine.ezDzCv6, 1.0f, EffectDef_vg0.BeCsUfuE(EffectDef_vg0.JYycKj(i2, 2, LYqOGN.ezDzCv6), 0L, 4), "phase", a9wpCYS, 29112, 0);
                    HFMOOd6dn = a9wpCYS.HFMOOd6dn(yzolvGg) | ((i3 & 14) == 4) | a9wpCYS.HFMOOd6dn(k9dq8) | ((i3 & 7168) == 2048);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (!HFMOOd6dn || NypfFTf == ss1Var) {
                        Graphics_GAs1bXeO gAs1bXeO = new Graphics_GAs1bXeO(0, j, hUv7hD6, k9dq8, yzolvGg);
                        a9wpCYS.IlzY9q(gAs1bXeO);
                        NypfFTf = gAs1bXeO;
                    }
                    EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf, a9wpCYS, 6);
                    break;
                case 4:
                    i4 = 4200;
                    i2 = i4;
                    pgHyA2 yzolvGg2 = EffectDef_rFNUJbAal.yzolvGg(BeCsUfuE, TimelineKeyframeEngine.ezDzCv6, 1.0f, EffectDef_vg0.BeCsUfuE(EffectDef_vg0.JYycKj(i2, 2, LYqOGN.ezDzCv6), 0L, 4), "phase", a9wpCYS, 29112, 0);
                    HFMOOd6dn = a9wpCYS.HFMOOd6dn(yzolvGg2) | ((i3 & 14) == 4) | a9wpCYS.HFMOOd6dn(k9dq8) | ((i3 & 7168) == 2048);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (!HFMOOd6dn) {
                    }
                    Graphics_GAs1bXeO gAs1bXeO2 = new Graphics_GAs1bXeO(0, j, hUv7hD6, k9dq8, yzolvGg2);
                    a9wpCYS.IlzY9q(gAs1bXeO2);
                    NypfFTf = gAs1bXeO2;
                    EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf, a9wpCYS, 6);
                    break;
                case 5:
                    i4 = 6000;
                    i2 = i4;
                    pgHyA2 yzolvGg22 = EffectDef_rFNUJbAal.yzolvGg(BeCsUfuE, TimelineKeyframeEngine.ezDzCv6, 1.0f, EffectDef_vg0.BeCsUfuE(EffectDef_vg0.JYycKj(i2, 2, LYqOGN.ezDzCv6), 0L, 4), "phase", a9wpCYS, 29112, 0);
                    HFMOOd6dn = a9wpCYS.HFMOOd6dn(yzolvGg22) | ((i3 & 14) == 4) | a9wpCYS.HFMOOd6dn(k9dq8) | ((i3 & 7168) == 2048);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (!HFMOOd6dn) {
                    }
                    Graphics_GAs1bXeO gAs1bXeO22 = new Graphics_GAs1bXeO(0, j, hUv7hD6, k9dq8, yzolvGg22);
                    a9wpCYS.IlzY9q(gAs1bXeO22);
                    NypfFTf = gAs1bXeO22;
                    EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf, a9wpCYS, 6);
                    break;
                case 6:
                case 7:
                case 8:
                case 13:
                case 14:
                case 15:
                    i2 = 4800;
                    pgHyA2 yzolvGg222 = EffectDef_rFNUJbAal.yzolvGg(BeCsUfuE, TimelineKeyframeEngine.ezDzCv6, 1.0f, EffectDef_vg0.BeCsUfuE(EffectDef_vg0.JYycKj(i2, 2, LYqOGN.ezDzCv6), 0L, 4), "phase", a9wpCYS, 29112, 0);
                    HFMOOd6dn = a9wpCYS.HFMOOd6dn(yzolvGg222) | ((i3 & 14) == 4) | a9wpCYS.HFMOOd6dn(k9dq8) | ((i3 & 7168) == 2048);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (!HFMOOd6dn) {
                    }
                    Graphics_GAs1bXeO gAs1bXeO222 = new Graphics_GAs1bXeO(0, j, hUv7hD6, k9dq8, yzolvGg222);
                    a9wpCYS.IlzY9q(gAs1bXeO222);
                    NypfFTf = gAs1bXeO222;
                    EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf, a9wpCYS, 6);
                    break;
                case 9:
                case 12:
                case 16:
                    i4 = 3200;
                    i2 = i4;
                    pgHyA2 yzolvGg2222 = EffectDef_rFNUJbAal.yzolvGg(BeCsUfuE, TimelineKeyframeEngine.ezDzCv6, 1.0f, EffectDef_vg0.BeCsUfuE(EffectDef_vg0.JYycKj(i2, 2, LYqOGN.ezDzCv6), 0L, 4), "phase", a9wpCYS, 29112, 0);
                    HFMOOd6dn = a9wpCYS.HFMOOd6dn(yzolvGg2222) | ((i3 & 14) == 4) | a9wpCYS.HFMOOd6dn(k9dq8) | ((i3 & 7168) == 2048);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (!HFMOOd6dn) {
                    }
                    Graphics_GAs1bXeO gAs1bXeO2222 = new Graphics_GAs1bXeO(0, j, hUv7hD6, k9dq8, yzolvGg2222);
                    a9wpCYS.IlzY9q(gAs1bXeO2222);
                    NypfFTf = gAs1bXeO2222;
                    EffectDef_wUzRf.f6rOkeW(xxxbs8, (dLG4I) NypfFTf, a9wpCYS, 6);
                    break;
                default:
                    Analytics_hLre3N.ADIKda();
                    break;
            }
            return;
        }
        a9wpCYS.VIhQS3();
        d1j8kzvbl v1apS2 = a9wpCYS.v1apS();
        if (v1apS2 != null) {
            v1apS2.ul9uLJUM = new Graphics_coblha(hUv7hD6, bitmap, Ads_z, j, xxxbs8, i, 1);
        }
    }

    public static final void l844Z(GH189hEdB gH189hEdB, long j, float f, boolean Ads_z) {
        float AAWjF6fH = AAWjF6fH(gH189hEdB);
        long HFMOOd6dn = GXIrryl0.HFMOOd6dn(j, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L));
        long pCMOplmOO = GXIrryl0.pCMOplmOO(j, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L));
        long j2 = f6rOkeW;
        GH189hEdB.rGxYDgGQl(gH189hEdB, j2, HFMOOd6dn, pCMOplmOO, AAWjF6fH, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
        GH189hEdB.rGxYDgGQl(gH189hEdB, j2, GXIrryl0.HFMOOd6dn(j, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(f) & 4294967295L)), GXIrryl0.pCMOplmOO(j, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(f) & 4294967295L)), AAWjF6fH, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
        if (Ads_z) {
            float f2 = -f;
            GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.ezDzCv6(whjgU, 0.8f), GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), 0.6f)), GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), 0.6f)), AAWjF6fH, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
        }
        GH189hEdB.nRQYckxJL(gH189hEdB, j2, 0.45f * f, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(AAWjF6fH, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
    }

    public static final void pCMOplmOO(GH189hEdB gH189hEdB, float f, Graphics_k9dQ8 k9dq8, float f2, float f3) {
        float f4 = 6.2831855f * f;
        double d = f4;
        float intBitsToFloat = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * ((float) Math.sin(d)) * 0.16f) + Float.intBitsToFloat((int) (gH189hEdB.K54fJgGL() >> 32));
        double d2 = f4 * 2.0f;
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * ((float) Math.sin(d2)) * 0.12f) + Float.intBitsToFloat((int) (gH189hEdB.K54fJgGL() & 4294967295L));
        ADIKda(gH189hEdB, k9dq8, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), v9PYFr2V.efpUr((float) Math.sin(d2), 0.08f, 1.0f, gGXc3OEx.whjgU(gH189hEdB.l844Z()) * f2 * 0.92f), ((float) Math.sin(d)) * 15.0f, new PIA2h9l(k9dq8, f3, 0));
    }

    public static final HUv7hD6 ul9uLJUM(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1814752257:
                if (str.equals("slider_control")) {
                    return HUv7hD6.rj2oTU;
                }
                return null;
            case -1392586322:
                if (str.equals("point_control")) {
                    return HUv7hD6.LjzdkTaiR;
                }
                return null;
            case -860844077:
                if (str.equals("twitch")) {
                    return HUv7hD6.AAWjF6fH;
                }
                return null;
            case -591149716:
                if (str.equals("camera_shake")) {
                    return HUv7hD6.QVd7WzeM;
                }
                return null;
            case -381615631:
                if (str.equals("angle_control")) {
                    return HUv7hD6.rGxYDgGQl;
                }
                return null;
            case 3062416:
                if (str.equals("crop")) {
                    return HUv7hD6.LyrUgTu;
                }
                return null;
            case 3107365:
                if (str.equals("echo")) {
                    return HUv7hD6.K9OlLG;
                }
                return null;
            case 3143043:
                if (str.equals("fill")) {
                    return HUv7hD6.yzolvGg;
                }
                return null;
            case 109854462:
                if (str.equals("swing")) {
                    return HUv7hD6.ETXmI;
                }
                return null;
            case 311920421:
                if (str.equals("posterize_time")) {
                    return HUv7hD6.VqSO4Lt;
                }
                return null;
            case 375980143:
                if (str.equals("layer_control")) {
                    return HUv7hD6.u7AVZt5;
                }
                return null;
            case 449194113:
                if (str.equals("color_control")) {
                    return HUv7hD6.v1apS;
                }
                return null;
            case 573409800:
                if (str.equals("oscillate")) {
                    return HUv7hD6.ADIKda;
                }
                return null;
            case 610071639:
                if (str.equals("fade_in_out")) {
                    return HUv7hD6.qLct9R1Ik;
                }
                return null;
            case 864064319:
                if (str.equals("point3d_control")) {
                    return HUv7hD6.kYyJL6z;
                }
                return null;
            case 1052666732:
                if (str.equals("transform")) {
                    return HUv7hD6.wZgCypW;
                }
                return null;
            case 2109191393:
                if (str.equals("checkbox_control")) {
                    return HUv7hD6.O6GpiiET;
                }
                return null;
            default:
                return null;
        }
    }

    public static final float whjgU(de0C1i de0c1i) {
        return ((Number) de0c1i.getValue()).floatValue();
    }
}
