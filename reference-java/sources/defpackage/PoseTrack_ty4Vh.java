package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.ui.WaveSharpnessHelper;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_ty4Vh implements PointerInputEventHandler {
    public final /* synthetic */ bcOBOeMNL HFMOOd6dn;
    public final /* synthetic */ bcOBOeMNL UgSSdblux;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 1;
    public final /* synthetic */ bcOBOeMNL l844Z;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ bcOBOeMNL whjgU;

    public PoseTrack_ty4Vh(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6) {
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = bcoboemnl2;
        this.ul9uLJUM = bcoboemnl3;
        this.l844Z = bcoboemnl4;
        this.UgSSdblux = bcoboemnl5;
        this.HFMOOd6dn = bcoboemnl6;
    }

    public static final long computeSharpnessOffset(float f, PoseTrack_QktTpJUK qktTpJUK, DataModel_aPtHE apthe, DataModel_aPtHE apthe2, DataModel_aPtHE apthe3, DataModel_aPtHE apthe4, IUa3s0Q0v iUa3s0Q0v) {
        List list = pZuL4W.f6rOkeW;
        float computeSharpnessScreenX = WaveSharpnessHelper.computeSharpnessScreenX(pZuL4W.l844Z(iUa3s0Q0v.whjgU, iUa3s0Q0v.ezDzCv6).ezDzCv6, f, ezDzCv6(qktTpJUK, f), qktTpJUK.f6rOkeW() * 7.5f);
        float intBitsToFloat = Float.intBitsToFloat((int) (ul9uLJUM(apthe, apthe2, f, apthe3, apthe4, qktTpJUK, TimelineKeyframeEngine.ezDzCv6, 1.18f) & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(computeSharpnessScreenX) << 32);
    }

    public static final float ezDzCv6(PoseTrack_QktTpJUK qktTpJUK, float f) {
        float f2 = ((int) (qktTpJUK.lfEweIeJ >> 32)) - (2.0f * f);
        if (f2 < 1.0f) {
            return 1.0f;
        }
        return f2;
    }

    public static final long f6rOkeW(float f, PoseTrack_QktTpJUK qktTpJUK, DataModel_aPtHE apthe, DataModel_aPtHE apthe2, DataModel_aPtHE apthe3, DataModel_aPtHE apthe4, IUa3s0Q0v iUa3s0Q0v) {
        float f6rOkeW = (qktTpJUK.f6rOkeW() * 7.5f) + f;
        float f6rOkeW2 = iWIkxkFAm.f6rOkeW(iUa3s0Q0v);
        float ezDzCv6 = ezDzCv6(qktTpJUK, f) - ((qktTpJUK.f6rOkeW() * 7.5f) * 2.0f);
        if (ezDzCv6 < 1.0f) {
            ezDzCv6 = 1.0f;
        }
        float f2 = (f6rOkeW2 * ezDzCv6) + f6rOkeW;
        List list = pZuL4W.f6rOkeW;
        return (Float.floatToRawIntBits(Float.intBitsToFloat((int) (ul9uLJUM(apthe, apthe2, f, apthe3, apthe4, qktTpJUK, TimelineKeyframeEngine.ezDzCv6, pZuL4W.l844Z(iUa3s0Q0v.whjgU, iUa3s0Q0v.ezDzCv6).ul9uLJUM == jveii3.IN ? 0.85f : 0.15f) & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final float l844Z(List list, float f, float f2, float f3) {
        Object obj;
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        float f4 = (16.0f / f2) * f3;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                float abs = Math.abs(((Number) next).floatValue() - f);
                do {
                    Object next2 = it.next();
                    float abs2 = Math.abs(((Number) next2).floatValue() - f);
                    if (Float.compare(abs, abs2) > 0) {
                        next = next2;
                        abs = abs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Float f5 = (Float) obj;
        if (f5 != null) {
            float floatValue = f5.floatValue();
            if (Math.abs(floatValue - f) < f4) {
                return floatValue;
            }
        }
        return f;
    }

    public static final int pickParametricHandle(float f, PoseTrack_QktTpJUK qktTpJUK, DataModel_aPtHE apthe, DataModel_aPtHE apthe2, DataModel_aPtHE apthe3, DataModel_aPtHE apthe4, IUa3s0Q0v iUa3s0Q0v, long j, GXIrryl0 gXIrryl0) {
        float f2;
        boolean Ads_z;
        float l844Z = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j, f6rOkeW(f, qktTpJUK, apthe, apthe2, apthe3, apthe4, iUa3s0Q0v)));
        if (gXIrryl0 != null) {
            f2 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j, gXIrryl0.f6rOkeW));
            Ads_z = true;
        } else {
            f2 = Float.MAX_VALUE;
            Ads_z = false;
        }
        return iUa3s0Q0v.whjgU == d24Zke.OSCILLATE ? WaveSharpnessHelper.pickClosestHandle(f2, l844Z, GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j, computeSharpnessOffset(f, qktTpJUK, apthe, apthe2, apthe3, apthe4, iUa3s0Q0v))), Ads_z) : (!Ads_z || l844Z < f2) ? 4 : 3;
    }

    public static final long ul9uLJUM(DataModel_aPtHE apthe, DataModel_aPtHE apthe2, float f, DataModel_aPtHE apthe3, DataModel_aPtHE apthe4, PoseTrack_QktTpJUK qktTpJUK, float f2, float f3) {
        float f4 = apthe.ADIKda - apthe2.ADIKda;
        if (f4 < 0.001f) {
            f4 = 0.001f;
        }
        float ezDzCv6 = (ezDzCv6(qktTpJUK, f) * f2) + f;
        float f5 = (((apthe.ADIKda - f3) / f4) * apthe4.ADIKda) + apthe3.ADIKda;
        return (Float.floatToRawIntBits(ezDzCv6) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L);
    }

    public static final void whjgU(DataModel_aPtHE apthe, DataModel_aPtHE apthe2, float f, DataModel_aPtHE apthe3, DataModel_aPtHE apthe4, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, PoseTrack_QktTpJUK qktTpJUK, List list, long j, int i) {
        LGma1wH HFMOOd6dn;
        float ezDzCv6 = ezDzCv6(qktTpJUK, f);
        float f2 = apthe.ADIKda - apthe2.ADIKda;
        if (f2 < 0.001f) {
            f2 = 0.001f;
        }
        int i2 = (int) (j >> 32);
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((Float.intBitsToFloat(i2) - f) / ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
        float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(apthe.ADIKda - (((Float.intBitsToFloat((int) (j & 4294967295L)) - apthe3.ADIKda) / apthe4.ADIKda) * f2), -2.0f, 3.0f);
        jpJVk jpjvk = (jpJVk) bcoboemnl.getValue();
        if (jpjvk instanceof oXd3UsLWG) {
            eN7m3vlA en7m3vla = new eN7m3vlA(l844Z(list, j8bBm6Bc, ezDzCv6, 1.0f), l844Z(list, j8bBm6Bc2, apthe4.ADIKda, f2));
            oXd3UsLWG oxd3uslwg = (oXd3UsLWG) jpjvk;
            ((dLG4I) bcoboemnl2.getValue()).invoke(i == 1 ? oXd3UsLWG.ul9uLJUM(oxd3uslwg, en7m3vla, null, 6) : oXd3UsLWG.ul9uLJUM(oxd3uslwg, null, en7m3vla, 5));
            return;
        }
        if (!(jpjvk instanceof IUa3s0Q0v)) {
            Analytics_hLre3N.ADIKda();
            return;
        }
        if (i == 5) {
            IUa3s0Q0v iUa3s0Q0v = (IUa3s0Q0v) jpjvk;
            float computeSharpnessFromTouchX = WaveSharpnessHelper.computeSharpnessFromTouchX(Float.intBitsToFloat(i2), f, ezDzCv6, qktTpJUK.f6rOkeW() * 7.5f);
            List list2 = pZuL4W.f6rOkeW;
            d24Zke d24zke = iUa3s0Q0v.whjgU;
            LGma1wH l844Z = pZuL4W.l844Z(d24zke, iUa3s0Q0v.ezDzCv6);
            HFMOOd6dn = pZuL4W.l844Z(d24zke, new LGma1wH(l844Z.f6rOkeW, l844Z.whjgU, computeSharpnessFromTouchX, l844Z.ul9uLJUM));
        } else if (i == 4) {
            List list3 = iWIkxkFAm.f6rOkeW;
            IUa3s0Q0v iUa3s0Q0v2 = (IUa3s0Q0v) jpjvk;
            float intBitsToFloat = (Float.intBitsToFloat(i2) - f) - (qktTpJUK.f6rOkeW() * 7.5f);
            float f6rOkeW = ezDzCv6 - ((qktTpJUK.f6rOkeW() * 7.5f) * 2.0f);
            if (f6rOkeW < 1.0f) {
                f6rOkeW = 1.0f;
            }
            List list4 = pZuL4W.f6rOkeW;
            d24Zke d24zke2 = iUa3s0Q0v2.whjgU;
            LGma1wH l844Z2 = pZuL4W.l844Z(d24zke2, iUa3s0Q0v2.ezDzCv6);
            float j8bBm6Bc3 = EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat / f6rOkeW, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            int i3 = r7hAOtOn.whjgU[d24zke2.ordinal()];
            HFMOOd6dn = pZuL4W.l844Z(d24zke2, i3 != 1 ? i3 != 2 ? i3 != 3 ? LGma1wH.f6rOkeW(l844Z2, (7.0f * j8bBm6Bc3) + 1.0f, TimelineKeyframeEngine.ezDzCv6, null, 14) : LGma1wH.f6rOkeW(l844Z2, (float) Math.exp(j8bBm6Bc3 * ((float) Math.log(60.0d))), TimelineKeyframeEngine.ezDzCv6, null, 14) : LGma1wH.f6rOkeW(l844Z2, TimelineKeyframeEngine.ezDzCv6, (19.5f * j8bBm6Bc3) + 0.5f, null, 13) : LGma1wH.f6rOkeW(l844Z2, TimelineKeyframeEngine.ezDzCv6, (9.5f * j8bBm6Bc3) + 0.5f, null, 13));
        } else if (iWIkxkFAm.ezDzCv6(jpjvk)) {
            IUa3s0Q0v iUa3s0Q0v3 = (IUa3s0Q0v) jpjvk;
            d24Zke d24zke3 = iUa3s0Q0v3.whjgU;
            List list5 = pZuL4W.f6rOkeW;
            LGma1wH l844Z3 = pZuL4W.l844Z(d24zke3, iUa3s0Q0v3.ezDzCv6);
            if (d24zke3 != d24Zke.STEPS) {
                int i4 = r7hAOtOn.f6rOkeW[l844Z3.ul9uLJUM.ordinal()];
                if (i4 != 1) {
                    if (i4 == 2) {
                        j8bBm6Bc2 = 1.0f - j8bBm6Bc2;
                    } else {
                        if (i4 != 3) {
                            Analytics_hLre3N.ADIKda();
                            return;
                        }
                        j8bBm6Bc2 = (j8bBm6Bc2 * 2.0f) - 1.0f;
                    }
                }
                jveii3 jveii3Var = jveii3.OUT;
                DataModel_yluye ezDzCv62 = pZuL4W.ezDzCv6(d24zke3, LGma1wH.f6rOkeW(l844Z3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, jveii3Var, 7));
                ezDzCv62.getClass();
                LGma1wH HFMOOd6dn2 = pZuL4W.HFMOOd6dn(d24zke3, LGma1wH.f6rOkeW(l844Z3, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, jveii3Var, 7), ((Number) ezDzCv62.ADIKda).floatValue(), j8bBm6Bc2);
                HFMOOd6dn = d24zke3 == d24Zke.BOUNCE ? LGma1wH.f6rOkeW(l844Z3, TimelineKeyframeEngine.ezDzCv6, HFMOOd6dn2.whjgU, null, 13) : LGma1wH.f6rOkeW(l844Z3, HFMOOd6dn2.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, null, 14);
            } else {
                HFMOOd6dn = l844Z3;
            }
        } else {
            List list6 = pZuL4W.f6rOkeW;
            IUa3s0Q0v iUa3s0Q0v4 = (IUa3s0Q0v) jpjvk;
            HFMOOd6dn = pZuL4W.HFMOOd6dn(iUa3s0Q0v4.whjgU, iUa3s0Q0v4.ezDzCv6, j8bBm6Bc, j8bBm6Bc2);
        }
        ((dLG4I) bcoboemnl2.getValue()).invoke(IUa3s0Q0v.ul9uLJUM((IUa3s0Q0v) jpjvk, HFMOOd6dn));
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new Float(TimelineKeyframeEngine.ezDzCv6), new Float(1.0f));
                PoseTrack_QktTpJUK qktTpJUK = (PoseTrack_QktTpJUK) xNqlM46;
                float f6rOkeW = qktTpJUK.f6rOkeW() * 12.0f;
                float f6rOkeW2 = qktTpJUK.f6rOkeW() * 34.0f;
                DataModel_aPtHE apthe = new DataModel_aPtHE();
                DataModel_aPtHE apthe2 = new DataModel_aPtHE();
                apthe2.ADIKda = 1.0f;
                DataModel_aPtHE apthe3 = new DataModel_aPtHE();
                apthe3.ADIKda = f6rOkeW2;
                DataModel_aPtHE apthe4 = new DataModel_aPtHE();
                apthe4.ADIKda = 1.0f;
                Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(qktTpJUK, new C01ovW(apthe, this.whjgU, apthe2, this.ezDzCv6, apthe3, f6rOkeW2, apthe4, this.ul9uLJUM, qktTpJUK, f6rOkeW, this.l844Z, (DataModel_rDGEZzxE) this.HFMOOd6dn, this.UgSSdblux, w1oFEcp8, null), skjdi);
                return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
            default:
                Object ul9uLJUM = PvRAL9.ul9uLJUM(xNqlM46, null, null, null, new Graphics_LduklpuEk(this.whjgU, this.ezDzCv6, this.ul9uLJUM, this.l844Z, this.UgSSdblux, this.HFMOOd6dn, 1), skjdi, 7);
                return ul9uLJUM == chvqd ? ul9uLJUM : rHta768t;
        }
    }

    public PoseTrack_ty4Vh(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, DataModel_rDGEZzxE rdgezzxe, bcOBOeMNL bcoboemnl5) {
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = bcoboemnl2;
        this.ul9uLJUM = bcoboemnl3;
        this.l844Z = bcoboemnl4;
        this.HFMOOd6dn = rdgezzxe;
        this.UgSSdblux = bcoboemnl5;
    }
}
