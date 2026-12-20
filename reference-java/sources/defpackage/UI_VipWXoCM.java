package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* loaded from: classes.dex */
public final class UI_VipWXoCM {
    public final QHaOL ADIKda;
    public long HFMOOd6dn;
    public boolean UgSSdblux;
    public final UI_Ys8XISa ezDzCv6;
    public final RIs4oPKOG f6rOkeW;
    public final boolean l844Z;
    public long pCMOplmOO;
    public final DataModel_V5wTnZ ul9uLJUM;
    public long whjgU = 9205357640488583168L;

    public UI_VipWXoCM(Context context, RIs4oPKOG rIs4oPKOG, long j, zFzmRRpJ zfzmrrpj) {
        this.f6rOkeW = rIs4oPKOG;
        UI_Ys8XISa ys8XISa = new UI_Ys8XISa(context, Timeline_an1.nRQYckxJL(j));
        this.ezDzCv6 = ys8XISa;
        this.ul9uLJUM = new DataModel_V5wTnZ(RHta768t.f6rOkeW, DepthMeshTextureRenderer.lfEweIeJ);
        this.l844Z = true;
        this.HFMOOd6dn = 0L;
        this.pCMOplmOO = -1L;
        PoseTrack_ZCUPcB58w zCUPcB58w = new PoseTrack_ZCUPcB58w(0, this);
        X2nRp x2nRp = PoseTrack_xSvDYbMr.f6rOkeW;
        PoseTrack_QktTpJUK qktTpJUK = new PoseTrack_QktTpJUK(null, null, null, zCUPcB58w);
        this.ADIKda = Build.VERSION.SDK_INT >= 31 ? new Graphics_DoLrVU(qktTpJUK, this, ys8XISa) : new Graphics_DoLrVU(qktTpJUK, this, ys8XISa, zfzmrrpj);
    }

    public final void ADIKda(long j) {
        boolean f6rOkeW = gGXc3OEx.f6rOkeW(this.HFMOOd6dn, 0L);
        boolean f6rOkeW2 = gGXc3OEx.f6rOkeW(j, this.HFMOOd6dn);
        this.HFMOOd6dn = j;
        if (!f6rOkeW2) {
            long JYycKj = (ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j >> 32))) << 32);
            UI_Ys8XISa ys8XISa = this.ezDzCv6;
            ys8XISa.ezDzCv6 = JYycKj;
            EdgeEffect edgeEffect = ys8XISa.ul9uLJUM;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (JYycKj >> 32), (int) (JYycKj & 4294967295L));
            }
            EdgeEffect edgeEffect2 = ys8XISa.l844Z;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (JYycKj >> 32), (int) (JYycKj & 4294967295L));
            }
            EdgeEffect edgeEffect3 = ys8XISa.UgSSdblux;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (JYycKj & 4294967295L), (int) (JYycKj >> 32));
            }
            EdgeEffect edgeEffect4 = ys8XISa.HFMOOd6dn;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (JYycKj & 4294967295L), (int) (JYycKj >> 32));
            }
            EdgeEffect edgeEffect5 = ys8XISa.pCMOplmOO;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (JYycKj >> 32), (int) (JYycKj & 4294967295L));
            }
            EdgeEffect edgeEffect6 = ys8XISa.ADIKda;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (JYycKj >> 32), (int) (JYycKj & 4294967295L));
            }
            EdgeEffect edgeEffect7 = ys8XISa.AAWjF6fH;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (JYycKj & 4294967295L), (int) (JYycKj >> 32));
            }
            EdgeEffect edgeEffect8 = ys8XISa.QVd7WzeM;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & JYycKj), (int) (JYycKj >> 32));
            }
        }
        if (f6rOkeW || f6rOkeW2) {
            return;
        }
        f6rOkeW();
    }

    public final float HFMOOd6dn(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (ezDzCv6() & 4294967295L));
        int i = (int) (j >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.HFMOOd6dn >> 32));
        EdgeEffect ul9uLJUM = this.ezDzCv6.ul9uLJUM();
        float f = -intBitsToFloat2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            f = UI_tHwGk9.hRCPsn(ul9uLJUM, f, intBitsToFloat);
        } else {
            ul9uLJUM.onPull(f, intBitsToFloat);
        }
        return (i2 >= 31 ? UI_tHwGk9.whjgU(ul9uLJUM) : 0.0f) == TimelineKeyframeEngine.ezDzCv6 ? Float.intBitsToFloat((int) (this.HFMOOd6dn >> 32)) * (-f) : Float.intBitsToFloat(i);
    }

    public final float UgSSdblux(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (ezDzCv6() & 4294967295L));
        int i = (int) (j >> 32);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.HFMOOd6dn >> 32));
        EdgeEffect ezDzCv6 = this.ezDzCv6.ezDzCv6();
        float f = 1.0f - intBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            intBitsToFloat2 = UI_tHwGk9.hRCPsn(ezDzCv6, intBitsToFloat2, f);
        } else {
            ezDzCv6.onPull(intBitsToFloat2, f);
        }
        return (i2 >= 31 ? UI_tHwGk9.whjgU(ezDzCv6) : 0.0f) == TimelineKeyframeEngine.ezDzCv6 ? Float.intBitsToFloat((int) (this.HFMOOd6dn >> 32)) * intBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final long ezDzCv6() {
        long j = this.whjgU;
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            j = EffectDef_naDfNLY.VqSO4Lt(this.HFMOOd6dn);
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / Float.intBitsToFloat((int) (this.HFMOOd6dn >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) / Float.intBitsToFloat((int) (this.HFMOOd6dn & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public final void f6rOkeW() {
        boolean Ads_z;
        UI_Ys8XISa ys8XISa = this.ezDzCv6;
        EdgeEffect edgeEffect = ys8XISa.ul9uLJUM;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            Ads_z = !edgeEffect.isFinished();
        } else {
            Ads_z = false;
        }
        EdgeEffect edgeEffect2 = ys8XISa.l844Z;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            Ads_z = !edgeEffect2.isFinished() || Ads_z;
        }
        EdgeEffect edgeEffect3 = ys8XISa.UgSSdblux;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            Ads_z = !edgeEffect3.isFinished() || Ads_z;
        }
        EdgeEffect edgeEffect4 = ys8XISa.HFMOOd6dn;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !Ads_z) {
                z2 = false;
            }
            Ads_z = z2;
        }
        if (Ads_z) {
            ul9uLJUM();
        }
    }

    public final float l844Z(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (ezDzCv6() >> 32));
        int i = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.HFMOOd6dn & 4294967295L));
        EdgeEffect whjgU = this.ezDzCv6.whjgU();
        float f = -intBitsToFloat2;
        float f2 = 1.0f - intBitsToFloat;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            f = UI_tHwGk9.hRCPsn(whjgU, f, f2);
        } else {
            whjgU.onPull(f, f2);
        }
        return (i2 >= 31 ? UI_tHwGk9.whjgU(whjgU) : 0.0f) == TimelineKeyframeEngine.ezDzCv6 ? Float.intBitsToFloat((int) (4294967295L & this.HFMOOd6dn)) * (-f) : Float.intBitsToFloat(i);
    }

    public final float pCMOplmOO(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (ezDzCv6() >> 32));
        int i = (int) (j & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.HFMOOd6dn & 4294967295L));
        EdgeEffect l844Z = this.ezDzCv6.l844Z();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            intBitsToFloat2 = UI_tHwGk9.hRCPsn(l844Z, intBitsToFloat2, intBitsToFloat);
        } else {
            l844Z.onPull(intBitsToFloat2, intBitsToFloat);
        }
        return (i2 >= 31 ? UI_tHwGk9.whjgU(l844Z) : 0.0f) == TimelineKeyframeEngine.ezDzCv6 ? Float.intBitsToFloat((int) (this.HFMOOd6dn & 4294967295L)) * intBitsToFloat2 : Float.intBitsToFloat(i);
    }

    public final void ul9uLJUM() {
        if (this.l844Z) {
            this.ul9uLJUM.setValue(RHta768t.f6rOkeW);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0137, code lost:
    
        if (r4 == UI_r6) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(long j, obLCO oblco, ZoQjxgQI zoQjxgQI) {
        GGEsC3muE gGEsC3muE;
        int i;
        long ul9uLJUM;
        long ul9uLJUM2;
        if (zoQjxgQI instanceof GGEsC3muE) {
            gGEsC3muE = (GGEsC3muE) zoQjxgQI;
            int i2 = gGEsC3muE.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gGEsC3muE.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = gGEsC3muE.AAWjF6fH;
                i = gGEsC3muE.ETXmI;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                UI_Ys8XISa ys8XISa = this.ezDzCv6;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    boolean ezDzCv6 = gGXc3OEx.ezDzCv6(this.HFMOOd6dn);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (ezDzCv6) {
                        gGEsC3muE.ETXmI = 1;
                        oblco.getClass();
                        obLCO oblco2 = new obLCO(oblco.ETXmI, gGEsC3muE);
                        oblco2.QVd7WzeM = j;
                        if (oblco2.invokeSuspend(rHta768t) != chvqd) {
                            return rHta768t;
                        }
                    } else {
                        boolean HFMOOd6dn = UI_Ys8XISa.HFMOOd6dn(ys8XISa.UgSSdblux);
                        RIs4oPKOG rIs4oPKOG = this.f6rOkeW;
                        long ADIKda = PoseTrack_m6rBuRHqC.ADIKda((!HFMOOd6dn || zY431XXO.whjgU(j) >= TimelineKeyframeEngine.ezDzCv6) ? (!UI_Ys8XISa.HFMOOd6dn(ys8XISa.HFMOOd6dn) || zY431XXO.whjgU(j) <= TimelineKeyframeEngine.ezDzCv6) ? 0.0f : -EffectDef_Vc02bE4.ezDzCv6(ys8XISa.ul9uLJUM(), -zY431XXO.whjgU(j), Float.intBitsToFloat((int) (this.HFMOOd6dn >> 32)), rIs4oPKOG) : EffectDef_Vc02bE4.ezDzCv6(ys8XISa.ezDzCv6(), zY431XXO.whjgU(j), Float.intBitsToFloat((int) (this.HFMOOd6dn >> 32)), rIs4oPKOG), (!UI_Ys8XISa.HFMOOd6dn(ys8XISa.ul9uLJUM) || zY431XXO.ezDzCv6(j) >= TimelineKeyframeEngine.ezDzCv6) ? (!UI_Ys8XISa.HFMOOd6dn(ys8XISa.l844Z) || zY431XXO.ezDzCv6(j) <= TimelineKeyframeEngine.ezDzCv6) ? 0.0f : -EffectDef_Vc02bE4.ezDzCv6(ys8XISa.whjgU(), -zY431XXO.ezDzCv6(j), Float.intBitsToFloat((int) (this.HFMOOd6dn & 4294967295L)), rIs4oPKOG) : EffectDef_Vc02bE4.ezDzCv6(ys8XISa.l844Z(), zY431XXO.ezDzCv6(j), Float.intBitsToFloat((int) (this.HFMOOd6dn & 4294967295L)), rIs4oPKOG));
                        if (ADIKda != 0) {
                            ul9uLJUM();
                        }
                        ul9uLJUM = zY431XXO.ul9uLJUM(j, ADIKda);
                        gGEsC3muE.ADIKda = ul9uLJUM;
                        gGEsC3muE.ETXmI = 2;
                        oblco.getClass();
                        obLCO oblco3 = new obLCO(oblco.ETXmI, gGEsC3muE);
                        oblco3.QVd7WzeM = ul9uLJUM;
                        obj = oblco3.invokeSuspend(rHta768t);
                    }
                    return chvqd;
                }
                if (i == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return rHta768t;
                }
                if (i != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ul9uLJUM = gGEsC3muE.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                ul9uLJUM2 = zY431XXO.ul9uLJUM(ul9uLJUM, ((zY431XXO) obj).f6rOkeW);
                this.UgSSdblux = false;
                if (zY431XXO.whjgU(ul9uLJUM2) <= TimelineKeyframeEngine.ezDzCv6) {
                    EdgeEffect ezDzCv62 = ys8XISa.ezDzCv6();
                    int JYycKj = ModelVideoImportPipeline.JYycKj(zY431XXO.whjgU(ul9uLJUM2));
                    if (Build.VERSION.SDK_INT >= 31) {
                        ezDzCv62.onAbsorb(JYycKj);
                    } else if (ezDzCv62.isFinished()) {
                        ezDzCv62.onAbsorb(JYycKj);
                    }
                } else if (zY431XXO.whjgU(ul9uLJUM2) < TimelineKeyframeEngine.ezDzCv6) {
                    EdgeEffect ul9uLJUM3 = ys8XISa.ul9uLJUM();
                    int i3 = -ModelVideoImportPipeline.JYycKj(zY431XXO.whjgU(ul9uLJUM2));
                    if (Build.VERSION.SDK_INT >= 31) {
                        ul9uLJUM3.onAbsorb(i3);
                    } else if (ul9uLJUM3.isFinished()) {
                        ul9uLJUM3.onAbsorb(i3);
                    }
                }
                if (zY431XXO.ezDzCv6(ul9uLJUM2) <= TimelineKeyframeEngine.ezDzCv6) {
                    EdgeEffect l844Z = ys8XISa.l844Z();
                    int JYycKj2 = ModelVideoImportPipeline.JYycKj(zY431XXO.ezDzCv6(ul9uLJUM2));
                    if (Build.VERSION.SDK_INT >= 31) {
                        l844Z.onAbsorb(JYycKj2);
                    } else if (l844Z.isFinished()) {
                        l844Z.onAbsorb(JYycKj2);
                    }
                } else if (zY431XXO.ezDzCv6(ul9uLJUM2) < TimelineKeyframeEngine.ezDzCv6) {
                    EdgeEffect whjgU = ys8XISa.whjgU();
                    int i4 = -ModelVideoImportPipeline.JYycKj(zY431XXO.ezDzCv6(ul9uLJUM2));
                    if (Build.VERSION.SDK_INT >= 31) {
                        whjgU.onAbsorb(i4);
                    } else if (whjgU.isFinished()) {
                        whjgU.onAbsorb(i4);
                    }
                }
                f6rOkeW();
                return rHta768t;
            }
        }
        gGEsC3muE = new GGEsC3muE(this, zoQjxgQI);
        Object obj2 = gGEsC3muE.AAWjF6fH;
        i = gGEsC3muE.ETXmI;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        UI_Ys8XISa ys8XISa2 = this.ezDzCv6;
        if (i != 0) {
        }
        ul9uLJUM2 = zY431XXO.ul9uLJUM(ul9uLJUM, ((zY431XXO) obj2).f6rOkeW);
        this.UgSSdblux = false;
        if (zY431XXO.whjgU(ul9uLJUM2) <= TimelineKeyframeEngine.ezDzCv6) {
        }
        if (zY431XXO.ezDzCv6(ul9uLJUM2) <= TimelineKeyframeEngine.ezDzCv6) {
        }
        f6rOkeW();
        return rHta768t2;
    }
}
