package defpackage;

import android.view.ViewTreeObserver;
import androidx.compose.foundation.gestures.MediaCodec_X5PRUel;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class PoseTrack_J2kBrMUc2 {
    public boolean ADIKda;
    public final PoseTrack_LdR6VJ HFMOOd6dn;
    public WHiAFgHTk UgSSdblux;
    public dM6j60 ezDzCv6;
    public BjKJWH f6rOkeW;
    public boolean l844Z;
    public final GLRender_N2FX9 pCMOplmOO;
    public m2OfPOg7 ul9uLJUM;
    public UI_VipWXoCM whjgU;
    public int AAWjF6fH = 1;
    public LFbKM QVd7WzeM = MediaCodec_X5PRUel.whjgU;
    public final UI_bo0vakW6 ETXmI = new UI_bo0vakW6(this);
    public final PoseTrack_XWtVkYo yzolvGg = new PoseTrack_XWtVkYo(23, this);

    public PoseTrack_J2kBrMUc2(BjKJWH bjKJWH, UI_VipWXoCM vipWXoCM, dM6j60 dm6j60, m2OfPOg7 m2ofpog7, boolean Ads_z, WHiAFgHTk wHiAFgHTk, PoseTrack_LdR6VJ ldR6VJ, GLRender_N2FX9 n2fx9) {
        this.f6rOkeW = bjKJWH;
        this.whjgU = vipWXoCM;
        this.ezDzCv6 = dm6j60;
        this.ul9uLJUM = m2ofpog7;
        this.l844Z = Ads_z;
        this.UgSSdblux = wHiAFgHTk;
        this.HFMOOd6dn = ldR6VJ;
        this.pCMOplmOO = n2fx9;
    }

    public final float HFMOOd6dn(long j) {
        return Float.intBitsToFloat((int) (this.ul9uLJUM == m2OfPOg7.AAWjF6fH ? j >> 32 : j & 4294967295L));
    }

    public final Object UgSSdblux(ThEksu thEksu, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        Object ul9uLJUM = this.f6rOkeW.ul9uLJUM(thEksu, new eC9x0(this, hZG6iE9, null, 10), zoQjxgQI);
        return ul9uLJUM == cHVQD.ADIKda ? ul9uLJUM : RHta768t.f6rOkeW;
    }

    public final long ezDzCv6(LFbKM lFbKM, long j, int i) {
        PoseTrack_a3EWJHoo a3ewjhoo = this.UgSSdblux.f6rOkeW;
        PoseTrack_a3EWJHoo a3ewjhoo2 = null;
        PoseTrack_a3EWJHoo a3ewjhoo3 = (a3ewjhoo == null || !a3ewjhoo.v1apS) ? null : (PoseTrack_a3EWJHoo) EffectDef_sTjtLM2WD.VqSO4Lt(a3ewjhoo);
        long udFZ2CUi = a3ewjhoo3 != null ? a3ewjhoo3.udFZ2CUi(i, j) : 0L;
        long HFMOOd6dn = GXIrryl0.HFMOOd6dn(j, udFZ2CUi);
        long l844Z = l844Z(pCMOplmOO(lFbKM.f6rOkeW(HFMOOd6dn(l844Z(this.ul9uLJUM == m2OfPOg7.AAWjF6fH ? GXIrryl0.whjgU(TimelineKeyframeEngine.ezDzCv6, HFMOOd6dn, 1) : GXIrryl0.whjgU(TimelineKeyframeEngine.ezDzCv6, HFMOOd6dn, 2))))));
        PoseTrack_LdR6VJ ldR6VJ = this.HFMOOd6dn;
        if (ldR6VJ.v1apS) {
            ViewTreeObserver viewTreeObserver = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(ldR6VJ)).getViewTreeObserver();
            try {
                if (Graphics_x1Yof7A.WAs82OgJ == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    Graphics_x1Yof7A.WAs82OgJ = declaredMethod;
                }
                Method method = Graphics_x1Yof7A.WAs82OgJ;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }
        long HFMOOd6dn2 = GXIrryl0.HFMOOd6dn(HFMOOd6dn, l844Z);
        PoseTrack_a3EWJHoo a3ewjhoo4 = this.UgSSdblux.f6rOkeW;
        if (a3ewjhoo4 != null && a3ewjhoo4.v1apS) {
            a3ewjhoo2 = (PoseTrack_a3EWJHoo) EffectDef_sTjtLM2WD.VqSO4Lt(a3ewjhoo4);
        }
        PoseTrack_a3EWJHoo a3ewjhoo5 = a3ewjhoo2;
        return GXIrryl0.pCMOplmOO(GXIrryl0.pCMOplmOO(udFZ2CUi, l844Z), a3ewjhoo5 != null ? a3ewjhoo5.qKXwb9(l844Z, HFMOOd6dn2, i) : 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(long j, ZoQjxgQI zoQjxgQI) {
        D2E4ckNZt d2E4ckNZt;
        int i;
        PoseTrack_J2kBrMUc2 j2kBrMUc2;
        Throwable th;
        DataModel_fWKegs fwkegs;
        if (zoQjxgQI instanceof D2E4ckNZt) {
            d2E4ckNZt = (D2E4ckNZt) zoQjxgQI;
            int i2 = d2E4ckNZt.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d2E4ckNZt.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = d2E4ckNZt.AAWjF6fH;
                i = d2E4ckNZt.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    DataModel_fWKegs fwkegs2 = new DataModel_fWKegs();
                    fwkegs2.ADIKda = j;
                    this.ADIKda = true;
                    try {
                        ThEksu thEksu = ThEksu.ADIKda;
                        j2kBrMUc2 = this;
                        try {
                            EPRwcE ePRwcE = new EPRwcE(j2kBrMUc2, fwkegs2, j, null);
                            d2E4ckNZt.ADIKda = fwkegs2;
                            d2E4ckNZt.ETXmI = 1;
                            Object UgSSdblux = j2kBrMUc2.UgSSdblux(thEksu, ePRwcE, d2E4ckNZt);
                            cHVQD chvqd = cHVQD.ADIKda;
                            if (UgSSdblux == chvqd) {
                                return chvqd;
                            }
                            fwkegs = fwkegs2;
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            j2kBrMUc2.ADIKda = false;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j2kBrMUc2 = this;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fwkegs = d2E4ckNZt.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        j2kBrMUc2 = this;
                    } catch (Throwable th4) {
                        th = th4;
                        j2kBrMUc2 = this;
                        j2kBrMUc2.ADIKda = false;
                        throw th;
                    }
                }
                j2kBrMUc2.ADIKda = false;
                return new zY431XXO(fwkegs.ADIKda);
            }
        }
        d2E4ckNZt = new D2E4ckNZt(this, zoQjxgQI);
        Object obj2 = d2E4ckNZt.AAWjF6fH;
        i = d2E4ckNZt.ETXmI;
        if (i != 0) {
        }
        j2kBrMUc2.ADIKda = false;
        return new zY431XXO(fwkegs.ADIKda);
    }

    public final long l844Z(long j) {
        return this.l844Z ? GXIrryl0.ADIKda(j, -1.0f) : j;
    }

    public final long pCMOplmOO(float f) {
        if (f == TimelineKeyframeEngine.ezDzCv6) {
            return 0L;
        }
        if (this.ul9uLJUM == m2OfPOg7.AAWjF6fH) {
            return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L);
        }
        return (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32);
    }

    public final float ul9uLJUM(float f) {
        return this.l844Z ? f * (-1.0f) : f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if ((r7 instanceof defpackage.PoseTrack_ij1uMBl) != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(long j, boolean Ads_z, ml5g8EE ml5g8ee) {
        RHta768t rHta768t = RHta768t.f6rOkeW;
        if (Ads_z) {
            dM6j60 dm6j60 = this.ezDzCv6;
            zlCKpv zlckpv = MediaCodec_X5PRUel.f6rOkeW;
        }
        long f6rOkeW = zY431XXO.f6rOkeW(j, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, this.ul9uLJUM == m2OfPOg7.AAWjF6fH ? 1 : 2);
        obLCO oblco = new obLCO(this, null);
        UI_VipWXoCM vipWXoCM = this.whjgU;
        cHVQD chvqd = cHVQD.ADIKda;
        if (vipWXoCM == null || !(this.f6rOkeW.ezDzCv6() || this.f6rOkeW.whjgU())) {
            obLCO oblco2 = new obLCO(oblco.ETXmI, ml5g8ee);
            oblco2.QVd7WzeM = f6rOkeW;
            Object invokeSuspend = oblco2.invokeSuspend(rHta768t);
            if (invokeSuspend == chvqd) {
                return invokeSuspend;
            }
        } else {
            Object whjgU = vipWXoCM.whjgU(f6rOkeW, oblco, ml5g8ee);
            if (whjgU == chvqd) {
                return whjgU;
            }
        }
        return rHta768t;
    }
}
