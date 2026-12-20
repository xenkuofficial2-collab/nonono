package defpackage;

import androidx.compose.foundation.gestures.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_o48gYtA implements dM6j60 {
    public final xrwK4I ezDzCv6;
    public final WorkMgr_UtE8I3HR0 f6rOkeW;
    public final nLeylGa ul9uLJUM = MediaCodec_X5PRUel.ezDzCv6;
    public final httcPZQ whjgU;

    public PoseTrack_o48gYtA(WorkMgr_UtE8I3HR0 utE8I3HR0, httcPZQ httcpzq, xrwK4I xrwk4i) {
        this.f6rOkeW = utE8I3HR0;
        this.whjgU = httcpzq;
        this.ezDzCv6 = xrwk4i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object whjgU(PoseTrack_o48gYtA o48gyta, LFbKM lFbKM, float f, float f2, iE5F2RWH ie5f2rwh, ZoQjxgQI zoQjxgQI) {
        ad9KIOyx ad9kioyx;
        int i;
        oZWl5 rg0Var;
        if (zoQjxgQI instanceof ad9KIOyx) {
            ad9kioyx = (ad9KIOyx) zoQjxgQI;
            int i2 = ad9kioyx.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ad9kioyx.QVd7WzeM = i2 - Integer.MIN_VALUE;
                ad9KIOyx ad9kioyx2 = ad9kioyx;
                Object obj = ad9kioyx2.ADIKda;
                i = ad9kioyx2.QVd7WzeM;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (Math.abs(f) == TimelineKeyframeEngine.ezDzCv6 || Math.abs(f2) == TimelineKeyframeEngine.ezDzCv6) {
                        return EffectDef_ts0.f6rOkeW(f, f2, 28);
                    }
                    ad9kioyx2.QVd7WzeM = 1;
                    httcPZQ httcpzq = o48gyta.whjgU;
                    if (Math.abs(EffectDef_uz.ETXmI(httcpzq, f2)) >= Math.abs(f)) {
                        rg0Var = new g6(6, httcpzq);
                    } else {
                        rg0Var = new Ads_rg0(15, o48gyta.ezDzCv6);
                    }
                    obj = rg0Var.l844Z(lFbKM, new Float(f), new Float(f2), ie5f2rwh, ad9kioyx2);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return ((Fv4KocTe) obj).whjgU;
            }
        }
        ad9kioyx = new ad9KIOyx(o48gyta, zoQjxgQI);
        ad9KIOyx ad9kioyx22 = ad9kioyx;
        Object obj2 = ad9kioyx22.ADIKda;
        i = ad9kioyx22.QVd7WzeM;
        if (i != 0) {
        }
        return ((Fv4KocTe) obj2).whjgU;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof PoseTrack_o48gYtA) {
            PoseTrack_o48gYtA o48gyta = (PoseTrack_o48gYtA) obj;
            return o48gyta.ezDzCv6.equals(this.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(o48gyta.whjgU, this.whjgU) && o48gyta.f6rOkeW == this.f6rOkeW;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ezDzCv6(LFbKM lFbKM, float f, dLG4I dlg4i, ZoQjxgQI zoQjxgQI) {
        L7WNF3 l7wnf3;
        int i;
        dLG4I dlg4i2;
        if (zoQjxgQI instanceof L7WNF3) {
            l7wnf3 = (L7WNF3) zoQjxgQI;
            int i2 = l7wnf3.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l7wnf3.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = l7wnf3.AAWjF6fH;
                i = l7wnf3.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    QuQGFUY quQGFUY = new QuQGFUY(this, f, dlg4i, lFbKM, null);
                    l7wnf3.ADIKda = dlg4i;
                    l7wnf3.ETXmI = 1;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(this.ul9uLJUM, quQGFUY, l7wnf3);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                    dlg4i2 = dlg4i;
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dlg4i2 = l7wnf3.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Fv4KocTe fv4KocTe = (Fv4KocTe) obj;
                dlg4i2.invoke(new Float(TimelineKeyframeEngine.ezDzCv6));
                return fv4KocTe;
            }
        }
        l7wnf3 = new L7WNF3(this, zoQjxgQI);
        Object obj2 = l7wnf3.AAWjF6fH;
        i = l7wnf3.ETXmI;
        if (i != 0) {
        }
        Fv4KocTe fv4KocTe2 = (Fv4KocTe) obj2;
        dlg4i2.invoke(new Float(TimelineKeyframeEngine.ezDzCv6));
        return fv4KocTe2;
    }

    @Override // defpackage.dM6j60
    public Object f6rOkeW(vmQldi1 vmqldi1, float f, Skjdi skjdi) {
        return ul9uLJUM(vmqldi1, f, EffectDef_Vc02bE4.v1apS, (ZoQjxgQI) skjdi);
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode() + ((this.whjgU.hashCode() + (this.ezDzCv6.hashCode() * 31)) * 31);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(LFbKM lFbKM, float f, dLG4I dlg4i, ZoQjxgQI zoQjxgQI) {
        sIp9uLXi sip9ulxi;
        int i;
        float floatValue;
        if (zoQjxgQI instanceof sIp9uLXi) {
            sip9ulxi = (sIp9uLXi) zoQjxgQI;
            int i2 = sip9ulxi.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sip9ulxi.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = sip9ulxi.ADIKda;
                i = sip9ulxi.QVd7WzeM;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    sip9ulxi.QVd7WzeM = 1;
                    obj = ezDzCv6(lFbKM, f, dlg4i, sip9ulxi);
                    Object obj2 = cHVQD.ADIKda;
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Fv4KocTe fv4KocTe = (Fv4KocTe) obj;
                floatValue = fv4KocTe.f6rOkeW.floatValue();
                G4tDHF71Z g4tDHF71Z = fv4KocTe.whjgU;
                float f2 = TimelineKeyframeEngine.ezDzCv6;
                if (floatValue != TimelineKeyframeEngine.ezDzCv6) {
                    f2 = ((Number) g4tDHF71Z.ezDzCv6()).floatValue();
                }
                return new Float(f2);
            }
        }
        sip9ulxi = new sIp9uLXi(this, zoQjxgQI);
        Object obj3 = sip9ulxi.ADIKda;
        i = sip9ulxi.QVd7WzeM;
        if (i != 0) {
        }
        Fv4KocTe fv4KocTe2 = (Fv4KocTe) obj3;
        floatValue = fv4KocTe2.f6rOkeW.floatValue();
        G4tDHF71Z g4tDHF71Z2 = fv4KocTe2.whjgU;
        float f22 = TimelineKeyframeEngine.ezDzCv6;
        if (floatValue != TimelineKeyframeEngine.ezDzCv6) {
        }
        return new Float(f22);
    }
}
