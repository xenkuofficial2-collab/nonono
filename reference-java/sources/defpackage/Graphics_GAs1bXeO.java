package defpackage;

import android.graphics.DashPathEffect;
import android.text.Layout;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_GAs1bXeO implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ Graphics_GAs1bXeO(long j, float[] fArr, DataModel_xFIPftT xfipftt, DataModel_aPtHE apthe) {
        this.ADIKda = 2;
        this.AAWjF6fH = j;
        this.QVd7WzeM = fArr;
        this.ETXmI = xfipftt;
        this.yzolvGg = apthe;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        long j;
        boolean Ads_z;
        int i;
        float f6rOkeW;
        float f6rOkeW2;
        float f;
        GH189hEdB gH189hEdB;
        float f2;
        float f3;
        long j2;
        int i2 = this.ADIKda;
        final long j3 = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.yzolvGg;
        Object obj3 = this.ETXmI;
        boolean z2 = false;
        Object obj4 = this.QVd7WzeM;
        switch (i2) {
            case 0:
                final Graphics_k9dQ8 k9dq8 = (Graphics_k9dQ8) obj3;
                de0C1i de0c1i = (de0C1i) obj2;
                GH189hEdB gH189hEdB2 = (GH189hEdB) obj;
                gH189hEdB2.getClass();
                switch (((HUv7hD6) obj4).ordinal()) {
                    case 0:
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, (Float.floatToRawIntBits(((Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) * ((float) Math.sin(Graphics_J4qDM.whjgU(de0c1i) * 6.2831855f))) * 0.2f) + Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() & 4294967295L))) & 4294967295L), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24);
                        return rHta768t;
                    case 1:
                    case 2:
                        return rHta768t;
                    case 3:
                        float whjgU = Graphics_J4qDM.whjgU(de0c1i);
                        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.1f) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32))) << 32);
                        long floatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.58f) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32))) << 32);
                        float sin = ((float) Math.sin(whjgU * 6.2831855f)) * 18.0f;
                        UI_un0 krCyMP = gH189hEdB2.krCyMP();
                        long kYyJL6z = krCyMP.kYyJL6z();
                        krCyMP.rGxYDgGQl().HFMOOd6dn();
                        try {
                            ((UI_UCRH6ME) krCyMP.AAWjF6fH).kYyJL6z(floatToRawIntBits, sin);
                            Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, floatToRawIntBits2, gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.5f * 0.92f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24);
                            return rHta768t;
                        } finally {
                            v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
                        }
                    case 4:
                        final float yzolvGg = EffectDef_GrA1D9F.yzolvGg(Graphics_J4qDM.whjgU(de0c1i));
                        Graphics_J4qDM.ADIKda(gH189hEdB2, k9dq8, gH189hEdB2.K54fJgGL(), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * (k9dq8.f6rOkeW ? 1.0f : 0.56f), TimelineKeyframeEngine.ezDzCv6, new dLG4I() { // from class: lwMQ9
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj5) {
                                GH189hEdB gH189hEdB3 = (GH189hEdB) obj5;
                                gH189hEdB3.getClass();
                                Graphics_k9dQ8 k9dq82 = Graphics_k9dQ8.this;
                                float f4 = k9dq82.whjgU;
                                float f5 = k9dq82.ezDzCv6;
                                gH189hEdB3.krCyMP().rGxYDgGQl().ETXmI(new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f4, f5), EffectDef_IbZHUkiv.LyrUgTu());
                                GH189hEdB.DeqBrqJkz(gH189hEdB3, k9dq82.ul9uLJUM, 0L, (Float.floatToRawIntBits(f5) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32), k9dq82.l844Z, TimelineKeyframeEngine.ezDzCv6, null, 242);
                                float f6 = yzolvGg;
                                if (f6 > TimelineKeyframeEngine.ezDzCv6) {
                                    float UI_f7 = 0.2f * f4;
                                    float f8 = (((2.0f * UI_f7) + f4) * f6) + (-UI_f7);
                                    OEaAD f6rOkeW3 = Z4fwu.f6rOkeW();
                                    float Ads_f9 = -f4;
                                    f6rOkeW3.AAWjF6fH(Ads_f9, TimelineKeyframeEngine.ezDzCv6);
                                    f6rOkeW3.ADIKda(f8 + UI_f7, TimelineKeyframeEngine.ezDzCv6);
                                    f6rOkeW3.ADIKda(f8 - UI_f7, f5);
                                    f6rOkeW3.ADIKda(Ads_f9, f5);
                                    f6rOkeW3.UgSSdblux();
                                    GH189hEdB.vw9q9qHLp(gH189hEdB3, f6rOkeW3, j3, TimelineKeyframeEngine.ezDzCv6, null, 28);
                                }
                                gH189hEdB3.krCyMP().rGxYDgGQl().VqSO4Lt();
                                return RHta768t.f6rOkeW;
                            }
                        });
                        return rHta768t;
                    case 5:
                        float whjgU2 = Graphics_J4qDM.whjgU(de0c1i) * 4.0f;
                        Graphics_J4qDM.ADIKda(gH189hEdB2, k9dq8, gH189hEdB2.K54fJgGL(), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.56f, TimelineKeyframeEngine.ezDzCv6, new d4vKZKxX(k9dq8, ((float) Math.sin((whjgU2 - r3) * 3.1415927f)) * 0.5f, EffectDef_p54LN8d.Nz1TwXGk((int) Math.floor(whjgU2), 0, 3)));
                        return rHta768t;
                    case 6:
                        Graphics_J4qDM.pCMOplmOO(gH189hEdB2, Graphics_J4qDM.whjgU(de0c1i), k9dq8, 0.5f, 1.0f);
                        return rHta768t;
                    case 7:
                        float whjgU3 = Graphics_J4qDM.whjgU(de0c1i);
                        int i3 = 5;
                        while (-1 < i3) {
                            float f4 = i3;
                            Graphics_J4qDM.pCMOplmOO(gH189hEdB2, whjgU3 - (0.03333333f * f4), k9dq8, 0.32f, i3 == 0 ? 1.0f : 0.5f / f4);
                            i3--;
                        }
                        return rHta768t;
                    case 8:
                        Graphics_J4qDM.pCMOplmOO(gH189hEdB2, Graphics_J4qDM.whjgU(de0c1i), k9dq8, 0.3f, 0.16f);
                        Graphics_J4qDM.pCMOplmOO(gH189hEdB2, OGAqC.l844Z(4.0f, (long) (r2 * 4800.0f), 0L) / 4800.0f, k9dq8, 0.3f, 1.0f);
                        return rHta768t;
                    case 9:
                        float whjgU4 = Graphics_J4qDM.whjgU(de0c1i);
                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Math.min(whjgU4 / 0.25f, (1.0f - whjgU4) / 0.25f), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, gH189hEdB2.K54fJgGL(), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.56f, TimelineKeyframeEngine.ezDzCv6, x81uH1X.whjgU(j8bBm6Bc, 2.0f, 3.0f, j8bBm6Bc * j8bBm6Bc), 8);
                        return rHta768t;
                    case 10:
                        float sin2 = (((float) Math.sin(Graphics_J4qDM.whjgU(de0c1i) * 6.2831855f)) * 0.5f) + 0.5f;
                        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.84f;
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) * 0.2f;
                        float whjgU5 = v9PYFr2V.whjgU(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) * 0.8f, intBitsToFloat2, sin2, intBitsToFloat2);
                        float AAWjF6fH = Graphics_J4qDM.AAWjF6fH(gH189hEdB2);
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, Graphics_J4qDM.whjgU, (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(r3) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), AAWjF6fH, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                        long j4 = Graphics_J4qDM.f6rOkeW;
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, j4, (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(whjgU5) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), AAWjF6fH, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                        GH189hEdB.nRQYckxJL(gH189hEdB2, j4, gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.045f, (Float.floatToRawIntBits(whjgU5) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, (Float.floatToRawIntBits(((Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) * (sin2 - 0.5f)) * 0.36f) + Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.4f) & 4294967295L), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.42f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24);
                        return rHta768t;
                    case 11:
                        float sin3 = ((float) Math.sin(Graphics_J4qDM.whjgU(de0c1i) * 6.2831855f)) * 60.0f;
                        long floatToRawIntBits3 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.84f) & 4294967295L);
                        float whjgU6 = gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.075f;
                        float AAWjF6fH2 = Graphics_J4qDM.AAWjF6fH(gH189hEdB2);
                        GH189hEdB.nRQYckxJL(gH189hEdB2, Graphics_J4qDM.whjgU, whjgU6, floatToRawIntBits3, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(AAWjF6fH2, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                        long j5 = Graphics_J4qDM.f6rOkeW;
                        double d = (sin3 - 90.0f) * 0.017453292f;
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, j5, floatToRawIntBits3, (Float.floatToRawIntBits((((float) Math.cos(d)) * whjgU6) + Float.intBitsToFloat((int) (floatToRawIntBits3 >> 32))) << 32) | (Float.floatToRawIntBits((((float) Math.sin(d)) * whjgU6) + Float.intBitsToFloat((int) (floatToRawIntBits3 & 4294967295L))) & 4294967295L), AAWjF6fH2, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                        GH189hEdB.nRQYckxJL(gH189hEdB2, j5, AAWjF6fH2 * 1.2f, floatToRawIntBits3, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.4f) & 4294967295L), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.42f, sin3, TimelineKeyframeEngine.ezDzCv6, 16);
                        return rHta768t;
                    case 12:
                        float whjgU7 = Graphics_J4qDM.whjgU(de0c1i);
                        boolean z3 = whjgU7 < 0.5f;
                        if (!z3) {
                            whjgU7 -= 0.5f;
                        }
                        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(whjgU7 / 0.08f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                        float whjgU8 = x81uH1X.whjgU(j8bBm6Bc2, 2.0f, 3.0f, j8bBm6Bc2 * j8bBm6Bc2) * 0.8f;
                        float f5 = z3 ? whjgU8 + 0.2f : 1.0f - whjgU8;
                        float whjgU9 = gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.12f;
                        float f6 = whjgU9 / 2.0f;
                        long floatToRawIntBits4 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32)) - f6) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.84f) - f6) & 4294967295L);
                        float UI_f7 = 0.2f * whjgU9;
                        long floatToRawIntBits5 = (Float.floatToRawIntBits(UI_f7) << 32) | (Float.floatToRawIntBits(UI_f7) & 4294967295L);
                        float AAWjF6fH3 = Graphics_J4qDM.AAWjF6fH(gH189hEdB2);
                        if (z3) {
                            GH189hEdB.u7AVZt5(gH189hEdB2, Graphics_J4qDM.f6rOkeW, floatToRawIntBits4, (Float.floatToRawIntBits(whjgU9) << 32) | (Float.floatToRawIntBits(whjgU9) & 4294967295L), floatToRawIntBits5, null, TimelineKeyframeEngine.ezDzCv6, 240);
                            OEaAD f6rOkeW3 = Z4fwu.f6rOkeW();
                            int i4 = (int) (floatToRawIntBits4 >> 32);
                            int i5 = (int) (floatToRawIntBits4 & 4294967295L);
                            f6rOkeW3.AAWjF6fH((0.24f * whjgU9) + Float.intBitsToFloat(i4), (0.52f * whjgU9) + Float.intBitsToFloat(i5));
                            f6rOkeW3.ADIKda((0.43f * whjgU9) + Float.intBitsToFloat(i4), (whjgU9 * 0.7f) + Float.intBitsToFloat(i5));
                            f6rOkeW3.ADIKda((0.77f * whjgU9) + Float.intBitsToFloat(i4), (whjgU9 * 0.32f) + Float.intBitsToFloat(i5));
                            GH189hEdB.vw9q9qHLp(gH189hEdB2, f6rOkeW3, FLGa5.ezDzCv6(FLGa5.whjgU, 0.7f), TimelineKeyframeEngine.ezDzCv6, new rt0wCs(AAWjF6fH3 * 1.2f, TimelineKeyframeEngine.ezDzCv6, 1, 1, null, 18), 52);
                        } else {
                            GH189hEdB.u7AVZt5(gH189hEdB2, FLGa5.ezDzCv6(Graphics_J4qDM.f6rOkeW, 0.6f), floatToRawIntBits4, (Float.floatToRawIntBits(whjgU9) << 32) | (Float.floatToRawIntBits(whjgU9) & 4294967295L), floatToRawIntBits5, new rt0wCs(AAWjF6fH3, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), TimelineKeyframeEngine.ezDzCv6, 224);
                        }
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.4f) & 4294967295L), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.42f, TimelineKeyframeEngine.ezDzCv6, f5, 8);
                        return rHta768t;
                    case 13:
                        float whjgU10 = Graphics_J4qDM.whjgU(de0c1i);
                        int i6 = FLGa5.LyrUgTu;
                        long u7AVZt5 = Model3D_ts1.u7AVZt5((whjgU10 * 360.0f) % 360.0f, 0.8f);
                        long floatToRawIntBits6 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.4f) & 4294967295L);
                        float whjgU11 = gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.42f;
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, floatToRawIntBits6, whjgU11, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24);
                        Graphics_J4qDM.ADIKda(gH189hEdB2, k9dq8, floatToRawIntBits6, whjgU11, TimelineKeyframeEngine.ezDzCv6, new wBMUm(u7AVZt5, k9dq8, 0));
                        float whjgU12 = gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.12f;
                        float f8 = whjgU12 / 2.0f;
                        long floatToRawIntBits7 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.K54fJgGL() >> 32)) - f8) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.84f) - f8) & 4294967295L);
                        float Ads_f9 = 0.2f * whjgU12;
                        GH189hEdB.u7AVZt5(gH189hEdB2, u7AVZt5, floatToRawIntBits7, (Float.floatToRawIntBits(whjgU12) << 32) | (Float.floatToRawIntBits(whjgU12) & 4294967295L), (Float.floatToRawIntBits(Ads_f9) << 32) | (Float.floatToRawIntBits(Ads_f9) & 4294967295L), null, TimelineKeyframeEngine.ezDzCv6, 240);
                        GH189hEdB.u7AVZt5(gH189hEdB2, Graphics_J4qDM.f6rOkeW, floatToRawIntBits7, (Float.floatToRawIntBits(whjgU12) << 32) | (Float.floatToRawIntBits(whjgU12) & 4294967295L), (Float.floatToRawIntBits(Ads_f9) << 32) | (Float.floatToRawIntBits(Ads_f9) & 4294967295L), new rt0wCs(Graphics_J4qDM.AAWjF6fH(gH189hEdB2), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), TimelineKeyframeEngine.ezDzCv6, 224);
                        return rHta768t;
                    case 14:
                        float whjgU13 = Graphics_J4qDM.whjgU(de0c1i);
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, Graphics_J4qDM.QVd7WzeM(gH189hEdB2, whjgU13 - 0.05f), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.34f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24);
                        Graphics_J4qDM.l844Z(gH189hEdB2, Graphics_J4qDM.QVd7WzeM(gH189hEdB2, whjgU13), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.07f, false);
                        return rHta768t;
                    case 15:
                        float whjgU14 = Graphics_J4qDM.whjgU(de0c1i);
                        float sin4 = (((float) Math.sin(whjgU14 * 6.2831855f)) * 0.22f) + 1.0f;
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, Graphics_J4qDM.QVd7WzeM(gH189hEdB2, whjgU14 - 0.05f), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.3f * sin4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24);
                        Graphics_J4qDM.l844Z(gH189hEdB2, Graphics_J4qDM.QVd7WzeM(gH189hEdB2, whjgU14), gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.07f * sin4, true);
                        return rHta768t;
                    case 16:
                        float whjgU15 = Graphics_J4qDM.whjgU(de0c1i);
                        boolean Ads_z4 = whjgU15 >= 0.5f;
                        if (Ads_z4) {
                            whjgU15 -= 0.5f;
                        }
                        float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(whjgU15 / 0.1f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                        float whjgU16 = x81uH1X.whjgU(j8bBm6Bc3, 2.0f, 3.0f, j8bBm6Bc3 * j8bBm6Bc3);
                        if (!Ads_z4) {
                            whjgU16 = 1.0f - whjgU16;
                        }
                        float whjgU17 = gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.32f;
                        float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.4f;
                        long floatToRawIntBits8 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) * 0.3f) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
                        long floatToRawIntBits9 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) * 0.7f) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
                        float f10 = whjgU16 * 0.7f;
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, floatToRawIntBits8, whjgU17, TimelineKeyframeEngine.ezDzCv6, 1.0f - f10, 8);
                        Graphics_J4qDM.UgSSdblux(gH189hEdB2, k9dq8, floatToRawIntBits9, whjgU17, TimelineKeyframeEngine.ezDzCv6, f10 + 0.3f, 8);
                        long pCMOplmOO = GXIrryl0.pCMOplmOO(floatToRawIntBits8, GXIrryl0.ADIKda(GXIrryl0.HFMOOd6dn(floatToRawIntBits9, floatToRawIntBits8), whjgU16));
                        float AAWjF6fH4 = (Graphics_J4qDM.AAWjF6fH(gH189hEdB2) * 2.5f) + (whjgU17 / 2.0f);
                        long j6 = Graphics_J4qDM.f6rOkeW;
                        float f11 = 2.0f * AAWjF6fH4;
                        float f12 = AAWjF6fH4 * 0.25f;
                        GH189hEdB.u7AVZt5(gH189hEdB2, j6, GXIrryl0.HFMOOd6dn(pCMOplmOO, (Float.floatToRawIntBits(AAWjF6fH4) << 32) | (Float.floatToRawIntBits(AAWjF6fH4) & 4294967295L)), (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L), (Float.floatToRawIntBits(f12) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L), new rt0wCs(Graphics_J4qDM.AAWjF6fH(gH189hEdB2), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), TimelineKeyframeEngine.ezDzCv6, 224);
                        float intBitsToFloat4 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.84f;
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, Graphics_J4qDM.whjgU, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (floatToRawIntBits8 >> 32))) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (floatToRawIntBits9 >> 32))) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), Graphics_J4qDM.AAWjF6fH(gH189hEdB2), 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                        GH189hEdB.nRQYckxJL(gH189hEdB2, j6, gGXc3OEx.whjgU(gH189hEdB2.l844Z()) * 0.04f, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (pCMOplmOO >> 32))) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                        return rHta768t;
                    default:
                        Analytics_hLre3N.ADIKda();
                        return null;
                }
            case 1:
                G47j96X g47j96X = (G47j96X) obj4;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj3;
                long j7 = this.AAWjF6fH;
                pI9VjHN pi9vjhn = (pI9VjHN) obj2;
                T77YT68 t77yt68 = (T77YT68) obj;
                t77yt68.whjgU();
                float f13 = g47j96X.f6rOkeW;
                float f14 = g47j96X.whjgU;
                IPZeZUvD1 iPZeZUvD1 = t77yt68.ADIKda;
                ((UI_UCRH6ME) iPZeZUvD1.AAWjF6fH.AAWjF6fH).wG8XtF(f13, f14);
                try {
                    GH189hEdB.rinpGNjq6(t77yt68, (Graphics_d1CbL) eyVXRY.ADIKda, 0L, j7, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, pi9vjhn, 0, 890);
                    return rHta768t;
                } finally {
                    ((UI_UCRH6ME) iPZeZUvD1.AAWjF6fH.AAWjF6fH).wG8XtF(-f13, -f14);
                }
            case 2:
                boolean z5 = true;
                float[] fArr = (float[]) obj4;
                DataModel_xFIPftT xfipftt = (DataModel_xFIPftT) obj3;
                DataModel_aPtHE apthe = (DataModel_aPtHE) obj2;
                dHZPTyi dhzptyi = (dHZPTyi) obj;
                int i7 = dhzptyi.whjgU;
                Graphics_V1iwRXBMq v1iwRXBMq = dhzptyi.f6rOkeW;
                int Ads_i8 = dhzptyi.ezDzCv6;
                int UgSSdblux = i7 > daAp3zg.UgSSdblux(j3) ? dhzptyi.whjgU : daAp3zg.UgSSdblux(j3);
                if (Ads_i8 >= daAp3zg.l844Z(j3)) {
                    Ads_i8 = daAp3zg.l844Z(j3);
                }
                long HFMOOd6dn = PoseTrack_ATPsxy9L.HFMOOd6dn(dhzptyi.ul9uLJUM(UgSSdblux), dhzptyi.ul9uLJUM(Ads_i8));
                int UI_i9 = xfipftt.ADIKda;
                R6KShBp3 r6KShBp3 = v1iwRXBMq.ul9uLJUM;
                int UgSSdblux2 = daAp3zg.UgSSdblux(HFMOOd6dn);
                int l844Z = daAp3zg.l844Z(HFMOOd6dn);
                Layout layout = r6KShBp3.UgSSdblux;
                int length = layout.getText().length();
                if (UgSSdblux2 < 0) {
                    ZI9iNdU.f6rOkeW("startOffset must be > 0");
                }
                if (UgSSdblux2 >= length) {
                    ZI9iNdU.f6rOkeW("startOffset must be less than text length");
                }
                if (l844Z <= UgSSdblux2) {
                    ZI9iNdU.f6rOkeW("endOffset must be greater than startOffset");
                }
                if (l844Z > length) {
                    ZI9iNdU.f6rOkeW("endOffset must be smaller or equal to text length");
                }
                if (fArr.length - UI_i9 < (l844Z - UgSSdblux2) * 4) {
                    ZI9iNdU.f6rOkeW("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(UgSSdblux2);
                int lineForOffset2 = layout.getLineForOffset(l844Z - 1);
                DCBStKz dCBStKz = new DCBStKz(r6KShBp3);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int UgSSdblux3 = r6KShBp3.UgSSdblux(lineForOffset);
                        int max = Math.max(UgSSdblux2, lineStart);
                        int min = Math.min(l844Z, UgSSdblux3);
                        float HFMOOd6dn2 = r6KShBp3.HFMOOd6dn(lineForOffset);
                        float l844Z2 = r6KShBp3.l844Z(lineForOffset);
                        j = HFMOOd6dn;
                        boolean z6 = z5;
                        boolean z7 = layout.getParagraphDirection(lineForOffset) == z6 ? z6 : z2;
                        while (max < min) {
                            boolean isRtlCharAt = layout.isRtlCharAt(max);
                            if (!z7 || isRtlCharAt) {
                                Ads_z = z7;
                                if (Ads_z && isRtlCharAt) {
                                    i = UI_i9;
                                    f = dCBStKz.f6rOkeW(max, false, false, false);
                                    f6rOkeW = dCBStKz.f6rOkeW(max + 1, z6, z6, false);
                                } else {
                                    i = UI_i9;
                                    if (Ads_z || !isRtlCharAt) {
                                        f6rOkeW = dCBStKz.f6rOkeW(max, false, false, false);
                                        f6rOkeW2 = dCBStKz.f6rOkeW(max + 1, z6, z6, false);
                                    } else {
                                        f6rOkeW2 = dCBStKz.f6rOkeW(max, false, false, z6);
                                        f6rOkeW = dCBStKz.f6rOkeW(max + 1, z6, z6, z6);
                                    }
                                    f = f6rOkeW2;
                                }
                            } else {
                                Ads_z = z7;
                                boolean z8 = z2;
                                f6rOkeW = dCBStKz.f6rOkeW(max, z8, z8, z6);
                                f = dCBStKz.f6rOkeW(max + 1, z6, z6, z6);
                                i = UI_i9;
                            }
                            fArr[i] = f6rOkeW;
                            fArr[i + 1] = HFMOOd6dn2;
                            fArr[i + 2] = f;
                            fArr[i + 3] = l844Z2;
                            UI_i9 = i + 4;
                            max++;
                            z7 = Ads_z;
                            z6 = true;
                            z2 = false;
                        }
                        int i10 = UI_i9;
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            UI_i9 = i10;
                            z2 = false;
                            z5 = true;
                            HFMOOd6dn = j;
                        }
                    }
                } else {
                    j = HFMOOd6dn;
                }
                int ul9uLJUM = (daAp3zg.ul9uLJUM(j) * 4) + xfipftt.ADIKda;
                for (int i11 = xfipftt.ADIKda; i11 < ul9uLJUM; i11 += 4) {
                    int i12 = i11 + 1;
                    float f15 = fArr[i12];
                    float f16 = apthe.ADIKda;
                    fArr[i12] = f15 + f16;
                    int i13 = i11 + 3;
                    fArr[i13] = fArr[i13] + f16;
                }
                xfipftt.ADIKda = ul9uLJUM;
                apthe.ADIKda = v1iwRXBMq.whjgU() + apthe.ADIKda;
                return rHta768t;
            case 3:
                Timeline_DK9QFO dk9qfo = (Timeline_DK9QFO) obj2;
                PiPCnBQ piPCnBQ = (PiPCnBQ) obj;
                piPCnBQ.getClass();
                return Float.valueOf(Timeline_t78RT.tGbU5au((hykPaUvU) obj4, (String) obj3, piPCnBQ, this.AAWjF6fH, dk9qfo));
            default:
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj4;
                GXIrryl0 gXIrryl02 = (GXIrryl0) obj3;
                gfavR902F gfavr902f = (gfavR902F) obj2;
                GH189hEdB gH189hEdB3 = (GH189hEdB) obj;
                gH189hEdB3.getClass();
                float JYycKj = gH189hEdB3.JYycKj(9.0f);
                long j8 = this.AAWjF6fH;
                if (gXIrryl0 == null || gXIrryl02 == null) {
                    gH189hEdB = gH189hEdB3;
                    f2 = 4.0f;
                    f3 = 0.8f;
                } else {
                    f3 = 0.8f;
                    f2 = 4.0f;
                    GH189hEdB.rGxYDgGQl(gH189hEdB3, FLGa5.ezDzCv6(j8, 0.8f), gXIrryl0.f6rOkeW, gXIrryl02.f6rOkeW, gH189hEdB3.JYycKj(1.5f), 0, new Graphics_mwICN(new DashPathEffect(new float[]{gH189hEdB3.JYycKj(6.0f), gH189hEdB3.JYycKj(4.0f)}, TimelineKeyframeEngine.ezDzCv6)), TimelineKeyframeEngine.ezDzCv6, 464);
                    gH189hEdB = gH189hEdB3;
                }
                if (gXIrryl02 != null) {
                    long j9 = gXIrryl02.f6rOkeW;
                    GH189hEdB gH189hEdB4 = gH189hEdB;
                    GH189hEdB.nRQYckxJL(gH189hEdB4, FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.7f), gH189hEdB.JYycKj(7.0f), j9, TimelineKeyframeEngine.ezDzCv6, null, 120);
                    GH189hEdB.nRQYckxJL(gH189hEdB4, j8, gH189hEdB.JYycKj(7.0f), j9, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                    GH189hEdB.nRQYckxJL(gH189hEdB4, j8, gH189hEdB.JYycKj(2.0f), j9, TimelineKeyframeEngine.ezDzCv6, null, 120);
                    j2 = j8;
                } else {
                    j2 = j8;
                }
                if (gXIrryl0 != null) {
                    long j10 = gXIrryl0.f6rOkeW;
                    GH189hEdB gH189hEdB5 = gH189hEdB;
                    GH189hEdB.nRQYckxJL(gH189hEdB5, FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.7f), gH189hEdB.JYycKj(6.0f) + JYycKj, j10, TimelineKeyframeEngine.ezDzCv6, null, 120);
                    long j11 = j2;
                    GH189hEdB.nRQYckxJL(gH189hEdB5, j11, JYycKj * 0.55f, j10, TimelineKeyframeEngine.ezDzCv6, null, 120);
                    for (int i14 = 0; i14 < 8; i14++) {
                        double d2 = (i14 * 3.1415927f) / f2;
                        long floatToRawIntBits10 = (Float.floatToRawIntBits((float) Math.cos(d2)) << 32) | (Float.floatToRawIntBits((float) Math.sin(d2)) & 4294967295L);
                        GH189hEdB.rGxYDgGQl(gH189hEdB5, j11, GXIrryl0.pCMOplmOO(j10, GXIrryl0.ADIKda(floatToRawIntBits10, JYycKj * f3)), GXIrryl0.pCMOplmOO(j10, GXIrryl0.ADIKda(floatToRawIntBits10, gH189hEdB5.JYycKj(3.0f) + JYycKj)), gH189hEdB5.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                    }
                    if (gfavr902f == gfavR902F.AAWjF6fH) {
                        GH189hEdB.nRQYckxJL(gH189hEdB5, FLGa5.ezDzCv6(j11, 0.5f), gH189hEdB5.JYycKj(6.0f) + JYycKj, j10, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB5.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                    }
                }
                return rHta768t;
        }
    }

    public /* synthetic */ Graphics_GAs1bXeO(int i, long j, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.AAWjF6fH = j;
        this.yzolvGg = obj3;
    }
}
