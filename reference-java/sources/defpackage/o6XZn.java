package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class o6XZn {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("textIndex", "selectorValue");
    public static volatile FSKUaP whjgU;

    public static float UgSSdblux(WXAb5 wXAb5, int i, int i2) {
        int i3 = i2 + 20;
        pv pvVar = ccO9W.f6rOkeW;
        int i4 = wXAb5.ADIKda;
        float f = wXAb5.l844Z;
        float ezDzCv6 = ccO9W.ezDzCv6(i4, i, i3, (i * wXAb5.UgSSdblux) + f, TimelineKeyframeEngine.ezDzCv6);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(((((ccO9W.ezDzCv6(i4, -1, i3, f, TimelineKeyframeEngine.ezDzCv6) - ezDzCv6) * wXAb5.HFMOOd6dn) + ezDzCv6) + 1.0f) / 2.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        float f2 = wXAb5.ezDzCv6;
        return v9PYFr2V.whjgU(wXAb5.ul9uLJUM, f2, j8bBm6Bc, f2);
    }

    public static int ezDzCv6(bVWC7MU bvwc7mu, YUcJTl yUcJTl) {
        bvwc7mu.getClass();
        yUcJTl.getClass();
        int i = IfiWPf.f6rOkeW[yUcJTl.ordinal()];
        if (i == 1) {
            return bvwc7mu.pCMOplmOO;
        }
        if (i == 2) {
            return bvwc7mu.AAWjF6fH;
        }
        if (i == 3) {
            return bvwc7mu.QVd7WzeM;
        }
        if (i == 4) {
            return bvwc7mu.UgSSdblux;
        }
        Analytics_hLre3N.ADIKda();
        return 0;
    }

    public static float f6rOkeW(float f, float f2, uWIsa4O uwisa4o) {
        float f3;
        uwisa4o.getClass();
        switch (IfiWPf.ul9uLJUM[uwisa4o.ordinal()]) {
            case 1:
                f3 = f + f2;
                break;
            case 2:
                f3 = f - f2;
                break;
            case 3:
                f3 = f * f2;
                break;
            case 4:
                f3 = Math.min(f, f2);
                break;
            case 5:
                f3 = Math.max(f, f2);
                break;
            case 6:
                f3 = Math.abs(f - f2);
                break;
            default:
                Analytics_hLre3N.ADIKda();
                return TimelineKeyframeEngine.ezDzCv6;
        }
        return EffectDef_p54LN8d.j8bBm6Bc(f3, -1.0f, 1.0f);
    }

    public static float l844Z(Timeline_xsf5Ve8AE xsf5ve8ae, ixQaRVkBD ixqarvkbd, long j) {
        xsf5ve8ae.getClass();
        ixqarvkbd.getClass();
        return DepthMeshTextureRenderer.lfEweIeJ(xsf5ve8ae.UgSSdblux(ixqarvkbd), j, xsf5ve8ae.whjgU(ixqarvkbd));
    }

    public static int ul9uLJUM(bVWC7MU bvwc7mu, YUcJTl yUcJTl, int i) {
        bvwc7mu.getClass();
        int[] iArr = bvwc7mu.ADIKda;
        yUcJTl.getClass();
        int i2 = IfiWPf.f6rOkeW[yUcJTl.ordinal()];
        if (i2 == 1) {
            return bvwc7mu.HFMOOd6dn[i];
        }
        if (i2 == 2) {
            return iArr[i];
        }
        if (i2 == 3) {
            if (iArr[i] < 0) {
                return -1;
            }
            return bvwc7mu.ezDzCv6[i];
        }
        if (i2 == 4) {
            return bvwc7mu.ul9uLJUM[i];
        }
        Analytics_hLre3N.ADIKda();
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0076, code lost:
    
        if (r12 >= r3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0079, code lost:
    
        r4 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0088, code lost:
    
        if (r12 >= r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009f, code lost:
    
        if (r12 < r2) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float whjgU(qPtVj qptvj, int i) {
        float min;
        float j8bBm6Bc;
        float f = qptvj.UgSSdblux;
        QnTFb4O qnTFb4O = qptvj.ezDzCv6;
        float f2 = qptvj.l844Z;
        float f3 = qptvj.ul9uLJUM;
        int[] iArr = qptvj.AAWjF6fH;
        if (iArr != null) {
            i = iArr[i];
        }
        float f4 = i + 0.5f;
        float f5 = f2 - f3;
        int[] iArr2 = IfiWPf.l844Z;
        int i2 = iArr2[qnTFb4O.ordinal()];
        if (i2 != 3) {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (f5 >= 1.0E-4f && f4 >= f3 && f4 <= f2) {
                        float f6 = (2.0f * ((f4 - f3) / f5)) - 1.0f;
                        int i3 = iArr2[qnTFb4O.ordinal()];
                        if (i3 == 1) {
                            j8bBm6Bc = Math.abs(f6);
                            min = 1.0f - j8bBm6Bc;
                        } else if (i3 != 2) {
                            min = 0.5f - (((float) Math.cos(r12 * 6.2831855f)) * 0.5f);
                        } else {
                            float UI_f7 = 1.0f - (f6 * f6);
                            if (UI_f7 < TimelineKeyframeEngine.ezDzCv6) {
                                UI_f7 = 0.0f;
                            }
                            min = (float) Math.sqrt(UI_f7);
                        }
                    }
                    min = 0.0f;
                } else if (f5 >= 1.0E-4f) {
                    j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((f4 - f3) / f5, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    min = 1.0f - j8bBm6Bc;
                }
            } else if (f5 >= 1.0E-4f) {
                min = EffectDef_p54LN8d.j8bBm6Bc((f4 - f3) / f5, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            }
        } else if (f < 0.001f) {
            if (f4 >= f3) {
            }
            min = 0.0f;
        } else {
            min = Math.min(EffectDef_p54LN8d.j8bBm6Bc(v9PYFr2V.nccOKIk2y(f4, f3, f, 0.5f), TimelineKeyframeEngine.ezDzCv6, 1.0f), EffectDef_p54LN8d.j8bBm6Bc(v9PYFr2V.nccOKIk2y(f2, f4, f, 0.5f), TimelineKeyframeEngine.ezDzCv6, 1.0f));
        }
        float f8 = qptvj.HFMOOd6dn;
        float Ads_f9 = qptvj.pCMOplmOO;
        if (f8 == TimelineKeyframeEngine.ezDzCv6 && Ads_f9 == TimelineKeyframeEngine.ezDzCv6) {
            return min;
        }
        return DepthMeshTextureRenderer.v1apS(Ads_f9 > TimelineKeyframeEngine.ezDzCv6 ? Ads_f9 : 0.0f, Ads_f9 > TimelineKeyframeEngine.ezDzCv6 ? 0.0f : -Ads_f9, f8 > TimelineKeyframeEngine.ezDzCv6 ? 1.0f - f8 : 1.0f, f8 > TimelineKeyframeEngine.ezDzCv6 ? 1.0f : f8 + 1.0f, EffectDef_p54LN8d.j8bBm6Bc(min, TimelineKeyframeEngine.ezDzCv6, 1.0f));
    }
}
