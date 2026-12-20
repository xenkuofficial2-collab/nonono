package defpackage;

import com.alluka.keyflawx.ui.WaveSharpnessHelper;
import java.util.List;

/* loaded from: classes.dex */
public abstract class pZuL4W {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(d24Zke.ELASTIC, d24Zke.BOUNCE, d24Zke.WAVE, d24Zke.OSCILLATE, d24Zke.STEPS);

    public static LGma1wH HFMOOd6dn(d24Zke d24zke, LGma1wH lGma1wH, float f, float f2) {
        DataModel_yluye yluyeVar;
        d24zke.getClass();
        lGma1wH.getClass();
        LGma1wH l844Z = l844Z(d24zke, lGma1wH);
        int i = pN1vcs.whjgU[l844Z.ul9uLJUM.ordinal()];
        if (i == 1) {
            yluyeVar = new DataModel_yluye(Float.valueOf(f), Float.valueOf(f2));
        } else {
            if (i != 2) {
                if (i == 3) {
                    return l844Z;
                }
                Analytics_hLre3N.ADIKda();
                return null;
            }
            yluyeVar = new DataModel_yluye(Float.valueOf(1.0f - f), Float.valueOf(1.0f - f2));
        }
        float floatValue = ((Number) yluyeVar.ADIKda).floatValue();
        float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
        float f3 = floatValue >= 0.01f ? floatValue : 0.01f;
        int i2 = pN1vcs.f6rOkeW[d24zke.ordinal()];
        if (i2 == 1) {
            l844Z = LGma1wH.f6rOkeW(l844Z, floatValue2 - 1.0f, EffectDef_p54LN8d.j8bBm6Bc(1.0f / (f3 * 2.0f), 0.5f, 10.0f), null, 12);
        } else if (i2 == 2) {
            float f4 = 1.0f - floatValue2;
            if (f4 < TimelineKeyframeEngine.ezDzCv6) {
                f4 = 0.0f;
            }
            l844Z = LGma1wH.f6rOkeW(l844Z, TimelineKeyframeEngine.ezDzCv6, (float) Math.sqrt(f4), null, 13);
        } else if (i2 == 3) {
            l844Z = LGma1wH.f6rOkeW(l844Z, floatValue2 - floatValue, EffectDef_p54LN8d.j8bBm6Bc(1.0f / (f3 * 4.0f), 0.5f, 10.0f), null, 12);
        } else if (i2 == 4) {
            l844Z = LGma1wH.f6rOkeW(l844Z, floatValue2, EffectDef_p54LN8d.j8bBm6Bc(1.0f / f3, 0.5f, 20.0f), null, 12);
        } else if (i2 == 5) {
            l844Z = LGma1wH.f6rOkeW(l844Z, ModelVideoImportPipeline.JYycKj(1.0f / f3), TimelineKeyframeEngine.ezDzCv6, null, 14);
        }
        return l844Z(d24zke, l844Z);
    }

    public static final float UgSSdblux(float f, float f2) {
        return Math.abs(f) <= Float.MAX_VALUE ? f : f2;
    }

    public static DataModel_yluye ezDzCv6(d24Zke d24zke, LGma1wH lGma1wH) {
        DataModel_yluye yluyeVar;
        d24zke.getClass();
        lGma1wH.getClass();
        LGma1wH l844Z = l844Z(d24zke, lGma1wH);
        int i = pN1vcs.f6rOkeW[d24zke.ordinal()];
        if (i == 1) {
            float f = 1.0f / (l844Z.whjgU * 2.0f);
            if (f > 1.0f) {
                f = 1.0f;
            }
            yluyeVar = new DataModel_yluye(Float.valueOf(f), Float.valueOf(l844Z.f6rOkeW + 1.0f));
        } else if (i == 2) {
            float f2 = l844Z.whjgU;
            int JYycKj = ModelVideoImportPipeline.JYycKj(l844Z.f6rOkeW);
            float f3 = TimelineKeyframeEngine.ezDzCv6;
            float f4 = 1.0f;
            for (int i2 = 0; i2 < JYycKj; i2++) {
                f4 *= f2;
                f3 += f4;
            }
            float f5 = 1.0f / ((f3 * 2.0f) + 1.0f);
            yluyeVar = new DataModel_yluye(Float.valueOf((f5 * f2) + f5), Float.valueOf(1.0f - (f2 * f2)));
        } else if (i == 3) {
            float f6 = 1.0f / (l844Z.whjgU * 4.0f);
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            yluyeVar = new DataModel_yluye(Float.valueOf(f6), Float.valueOf(f6 + l844Z.f6rOkeW));
        } else if (i == 4) {
            float UI_f7 = 1.0f / l844Z.whjgU;
            if (UI_f7 > 1.0f) {
                UI_f7 = 1.0f;
            }
            yluyeVar = new DataModel_yluye(Float.valueOf(UI_f7), Float.valueOf(l844Z.f6rOkeW));
        } else if (i != 5) {
            yluyeVar = null;
        } else {
            float JYycKj2 = 1.0f / ModelVideoImportPipeline.JYycKj(l844Z.f6rOkeW);
            yluyeVar = new DataModel_yluye(Float.valueOf(JYycKj2), Float.valueOf(JYycKj2));
        }
        if (yluyeVar != null) {
            float floatValue = ((Number) yluyeVar.ADIKda).floatValue();
            float floatValue2 = ((Number) yluyeVar.AAWjF6fH).floatValue();
            int i3 = pN1vcs.whjgU[l844Z.ul9uLJUM.ordinal()];
            if (i3 == 1) {
                return new DataModel_yluye(Float.valueOf(floatValue), Float.valueOf(floatValue2));
            }
            if (i3 == 2) {
                return new DataModel_yluye(Float.valueOf(1.0f - floatValue), Float.valueOf(1.0f - floatValue2));
            }
            if (i3 != 3) {
                Analytics_hLre3N.ADIKda();
                return null;
            }
        }
        return null;
    }

    public static LGma1wH f6rOkeW(d24Zke d24zke) {
        d24zke.getClass();
        int i = pN1vcs.f6rOkeW[d24zke.ordinal()];
        int i2 = 12;
        float f = 3.0f;
        jveii3 jveii3Var = null;
        if (i == 1) {
            return new LGma1wH(0.4f, f, jveii3Var, i2);
        }
        if (i == 2) {
            return new LGma1wH(f, 0.5f, jveii3Var, i2);
        }
        if (i == 3) {
            return new LGma1wH(0.2f, f, jveii3Var, 8);
        }
        if (i == 4) {
            return new LGma1wH(1.0f, f, jveii3Var, i2);
        }
        if (i != 5) {
            return LGma1wH.l844Z;
        }
        return new LGma1wH(6.0f, TimelineKeyframeEngine.ezDzCv6, jveii3Var, 14);
    }

    public static LGma1wH l844Z(d24Zke d24zke, LGma1wH lGma1wH) {
        d24zke.getClass();
        lGma1wH.getClass();
        jveii3 jveii3Var = lGma1wH.ul9uLJUM;
        float f = lGma1wH.whjgU;
        float f2 = lGma1wH.f6rOkeW;
        if (f6rOkeW.contains(d24zke)) {
            LGma1wH f6rOkeW2 = f6rOkeW(d24zke);
            if (lGma1wH.equals(LGma1wH.l844Z)) {
                return f6rOkeW2;
            }
            int[] iArr = pN1vcs.f6rOkeW;
            int i = iArr[d24zke.ordinal()];
            int i2 = 4;
            if (!((i == 1 || i == 2) ? oq9Xze3p.w1oFEcp8(jveii3.OUT, jveii3.IN, jveii3.IN_OUT) : (i == 3 || i == 4 || i == 5) ? oq9Xze3p.w1oFEcp8(jveii3.OUT, jveii3.IN) : Timeline_xc1.LjzdkTaiR(jveii3.OUT)).contains(jveii3Var)) {
                jveii3Var = jveii3.OUT;
            }
            int i3 = iArr[d24zke.ordinal()];
            if (i3 == 1) {
                return new LGma1wH(EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux(f2, f6rOkeW2.f6rOkeW), 0.02f, 0.95f), EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux(f, f6rOkeW2.whjgU), 0.5f, 10.0f), jveii3Var, i2);
            }
            if (i3 == 2) {
                return new LGma1wH(EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(UgSSdblux(f2, f6rOkeW2.f6rOkeW)), 1, 8), EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux(f, f6rOkeW2.whjgU), 0.1f, 1.0f), jveii3Var, i2);
            }
            float f3 = TimelineKeyframeEngine.ezDzCv6;
            if (i3 == 3) {
                return new LGma1wH(EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux(f2, f6rOkeW2.f6rOkeW), TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux(f, f6rOkeW2.whjgU), 0.5f, 10.0f), EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux(lGma1wH.ezDzCv6, f6rOkeW2.ezDzCv6), TimelineKeyframeEngine.ezDzCv6, 4.0f), jveii3Var);
            }
            if (i3 == 4) {
                return new LGma1wH(EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux(f2, f6rOkeW2.f6rOkeW), TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(UgSSdblux(f, f6rOkeW2.whjgU), 0.5f, 20.0f), WaveSharpnessHelper.clampSharpness(lGma1wH.ezDzCv6), jveii3Var);
            }
            if (i3 == 5) {
                return new LGma1wH(EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(UgSSdblux(f2, f6rOkeW2.f6rOkeW)), 1, 60), f3, jveii3Var, 6);
            }
        }
        return lGma1wH;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x009b, code lost:
    
        r10 = defpackage.EffectDef_p54LN8d.j8bBm6Bc((r12 - UI_r6) / r7, defpackage.TimelineKeyframeEngine.ezDzCv6, 1.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00aa, code lost:
    
        return 1.0f - ((1.0f - r10) * (((r5 * r5) * 4.0f) * r10));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float ul9uLJUM(d24Zke d24zke, LGma1wH lGma1wH, float f) {
        float f2 = lGma1wH.whjgU;
        float f3 = lGma1wH.f6rOkeW;
        int i = pN1vcs.f6rOkeW[d24zke.ordinal()];
        int i2 = 1;
        if (i == 1) {
            float f4 = -((-2.0f) * f2 * ((float) Math.log(f3)));
            float f5 = f2 * 6.2831855f;
            return ((1.0f - (1.0f - (((float) Math.exp(f4 * 1.0f)) * ((float) Math.cos(f5 * 1.0f))))) * f) + (1.0f - (((float) Math.exp(f4 * f)) * ((float) Math.cos(f5 * f))));
        }
        if (i != 2) {
            if (i == 3) {
                float f6 = f2 * 6.2831855f;
                double d = lGma1wH.ezDzCv6;
                return ((1.0f - (((f3 * ((float) Math.sin(f6 * 1.0f))) * ((float) Math.pow(0.0d, d))) + 1.0f)) * f) + (((float) Math.sin(f6 * f)) * f3 * ((float) Math.pow(1.0f - f, d))) + f;
            }
            if (i == 4) {
                return WaveSharpnessHelper.evalOscillate(f3, f2, lGma1wH.ezDzCv6, f);
            }
            if (i != 5) {
                return f;
            }
            int JYycKj = ModelVideoImportPipeline.JYycKj(f3);
            if (f >= 1.0f) {
                return 1.0f;
            }
            return ((float) Math.floor(f * r10)) / JYycKj;
        }
        int JYycKj2 = ModelVideoImportPipeline.JYycKj(f3);
        float UI_f7 = 0.0f;
        float f8 = 1.0f;
        for (int i3 = 0; i3 < JYycKj2; i3++) {
            f8 *= f2;
            UI_f7 += f8;
        }
        float Ads_f9 = 1.0f / ((UI_f7 * 2.0f) + 1.0f);
        if (f <= Ads_f9) {
            float f10 = f / Ads_f9;
            return f10 * f10;
        }
        if (1 > JYycKj2) {
            return 1.0f;
        }
        float f11 = Ads_f9;
        float f12 = 1.0f;
        while (true) {
            f12 *= f2;
            float f13 = Ads_f9 * 2.0f * f12;
            float f14 = f11 + f13;
            if (f <= f14 || i2 == JYycKj2) {
                break;
            }
            if (i2 == JYycKj2) {
                return 1.0f;
            }
            i2++;
            f11 = f14;
        }
    }

    public static float whjgU(d24Zke d24zke, LGma1wH lGma1wH, float f) {
        d24zke.getClass();
        lGma1wH.getClass();
        if (!f6rOkeW.contains(d24zke)) {
            return f;
        }
        LGma1wH l844Z = l844Z(d24zke, lGma1wH);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        int i = pN1vcs.whjgU[l844Z.ul9uLJUM.ordinal()];
        if (i == 1) {
            return ul9uLJUM(d24zke, l844Z, j8bBm6Bc);
        }
        if (i == 2) {
            return 1.0f - ul9uLJUM(d24zke, l844Z, 1.0f - j8bBm6Bc);
        }
        if (i == 3) {
            return j8bBm6Bc < 0.5f ? (1.0f - ul9uLJUM(d24zke, l844Z, 1.0f - (j8bBm6Bc * 2.0f))) * 0.5f : (ul9uLJUM(d24zke, l844Z, (j8bBm6Bc * 2.0f) - 1.0f) * 0.5f) + 0.5f;
        }
        Analytics_hLre3N.ADIKda();
        return TimelineKeyframeEngine.ezDzCv6;
    }
}
