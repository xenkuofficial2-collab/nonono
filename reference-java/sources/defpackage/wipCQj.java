package defpackage;

import java.util.List;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class wipCQj {
    public final DataModel_V5wTnZ AAWjF6fH;
    public final DataModel_V5wTnZ ADIKda;
    public final DataModel_V5wTnZ ETXmI;
    public final DataModel_V5wTnZ HFMOOd6dn;
    public final DataModel_V5wTnZ K9OlLG;
    public List LjzdkTaiR;
    public final DataModel_V5wTnZ LyrUgTu;
    public gmEdy1 O6GpiiET;
    public final DataModel_V5wTnZ QVd7WzeM;
    public final DataModel_V5wTnZ UgSSdblux;
    public final DataModel_V5wTnZ VqSO4Lt;
    public final DataModel_V5wTnZ ezDzCv6;
    public final umLoksz f6rOkeW;
    public aUIWPV kYyJL6z;
    public final DataModel_V5wTnZ l844Z;
    public final DataModel_V5wTnZ pCMOplmOO;
    public final FNuV1kd qLct9R1Ik;
    public String rGxYDgGQl;
    public final IIKfq5vsI rj2oTU;
    public final DataModel_V5wTnZ ul9uLJUM;
    public ZygrigKW v1apS;
    public final DataModel_V5wTnZ wZgCypW;
    public final DataModel_V5wTnZ whjgU;
    public final DataModel_V5wTnZ yzolvGg;

    public wipCQj(umLoksz umloksz) {
        umloksz.getClass();
        this.f6rOkeW = umloksz;
        this.whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        Boolean bool = Boolean.FALSE;
        this.ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk(nJNxgV8z.ADIKda);
        this.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(hJA4O4PD7.ADIKda);
        this.ADIKda = EffectDef_lpDEzQ097.Nz1TwXGk(Float.valueOf(32.0f));
        this.AAWjF6fH = EffectDef_lpDEzQ097.Nz1TwXGk(Float.valueOf(0.5f));
        this.QVd7WzeM = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
        this.ETXmI = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        Float valueOf = Float.valueOf(1.0f);
        this.yzolvGg = EffectDef_lpDEzQ097.Nz1TwXGk(valueOf);
        this.LyrUgTu = EffectDef_lpDEzQ097.Nz1TwXGk(valueOf);
        this.wZgCypW = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.K9OlLG = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.VqSO4Lt = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.qLct9R1Ik = c3510L.f6rOkeW.efpUr(1);
        this.rj2oTU = new IIKfq5vsI();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0055, code lost:
    
        if (r11.l844Z(r0) == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(wipCQj wipcqj, ZWIqQ zWIqQ, ZoQjxgQI zoQjxgQI) {
        vC0sB74 vc0sb74;
        int i;
        cHVQD chvqd;
        IIKfq5vsI iIKfq5vsI;
        int i2;
        Mutex mutex;
        Object K54fJgGL;
        String str;
        try {
            if (zoQjxgQI instanceof vC0sB74) {
                vc0sb74 = (vC0sB74) zoQjxgQI;
                int i3 = vc0sb74.LyrUgTu;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    vc0sb74.LyrUgTu = i3 - Integer.MIN_VALUE;
                    Object obj = vc0sb74.ETXmI;
                    i = vc0sb74.LyrUgTu;
                    int i4 = 1;
                    Skjdi skjdi = null;
                    chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = wipcqj.rj2oTU;
                        vc0sb74.ADIKda = zWIqQ;
                        vc0sb74.AAWjF6fH = iIKfq5vsI;
                        i2 = 0;
                        vc0sb74.QVd7WzeM = 0;
                        vc0sb74.LyrUgTu = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex = vc0sb74.AAWjF6fH;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                S9n9sj s9n9sj = (S9n9sj) obj;
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                str = wipcqj.rGxYDgGQl;
                                if (str != null) {
                                    gUgBW1mY gugbw1my = I07yPI.f6rOkeW;
                                    I07yPI.ul9uLJUM(str, s9n9sj.l844Z);
                                }
                                String str2 = s9n9sj.f6rOkeW;
                                sWgXv swgxv = s9n9sj.ul9uLJUM;
                                wipcqj.ETXmI.setValue(str2);
                                wipcqj.wZgCypW.setValue(Boolean.valueOf(s9n9sj.whjgU));
                                wipcqj.K9OlLG.setValue(Boolean.valueOf(s9n9sj.ezDzCv6));
                                wipcqj.yzolvGg.setValue(Float.valueOf(swgxv.f6rOkeW));
                                wipcqj.LyrUgTu.setValue(Float.valueOf(swgxv.whjgU));
                                return RHta768t.f6rOkeW;
                            } catch (Throwable th) {
                                th = th;
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                throw th;
                            }
                        }
                        int i5 = vc0sb74.QVd7WzeM;
                        ?? r1 = vc0sb74.AAWjF6fH;
                        ZWIqQ zWIqQ2 = vc0sb74.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = r1;
                        i2 = i5;
                        zWIqQ = zWIqQ2;
                    }
                    FNuV1kd fNuV1kd = wipcqj.qLct9R1Ik;
                    MPTrHZm mPTrHZm = new MPTrHZm(zWIqQ, skjdi, i4);
                    vc0sb74.ADIKda = null;
                    vc0sb74.AAWjF6fH = iIKfq5vsI;
                    vc0sb74.QVd7WzeM = i2;
                    vc0sb74.LyrUgTu = 2;
                    K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(fNuV1kd, mPTrHZm, vc0sb74);
                    if (K54fJgGL != chvqd) {
                        IIKfq5vsI iIKfq5vsI2 = iIKfq5vsI;
                        obj = K54fJgGL;
                        mutex = iIKfq5vsI2;
                        S9n9sj s9n9sj2 = (S9n9sj) obj;
                        ((IIKfq5vsI) mutex).pCMOplmOO(null);
                        str = wipcqj.rGxYDgGQl;
                        if (str != null) {
                        }
                        String str22 = s9n9sj2.f6rOkeW;
                        sWgXv swgxv2 = s9n9sj2.ul9uLJUM;
                        wipcqj.ETXmI.setValue(str22);
                        wipcqj.wZgCypW.setValue(Boolean.valueOf(s9n9sj2.whjgU));
                        wipcqj.K9OlLG.setValue(Boolean.valueOf(s9n9sj2.ezDzCv6));
                        wipcqj.yzolvGg.setValue(Float.valueOf(swgxv2.f6rOkeW));
                        wipcqj.LyrUgTu.setValue(Float.valueOf(swgxv2.whjgU));
                        return RHta768t.f6rOkeW;
                    }
                    return chvqd;
                }
            }
            FNuV1kd fNuV1kd2 = wipcqj.qLct9R1Ik;
            MPTrHZm mPTrHZm2 = new MPTrHZm(zWIqQ, skjdi, i4);
            vc0sb74.ADIKda = null;
            vc0sb74.AAWjF6fH = iIKfq5vsI;
            vc0sb74.QVd7WzeM = i2;
            vc0sb74.LyrUgTu = 2;
            K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(fNuV1kd2, mPTrHZm2, vc0sb74);
            if (K54fJgGL != chvqd) {
            }
            return chvqd;
        } catch (Throwable th2) {
            th = th2;
            mutex = iIKfq5vsI;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        vc0sb74 = new vC0sB74(wipcqj, zoQjxgQI);
        Object obj2 = vc0sb74.ETXmI;
        i = vc0sb74.LyrUgTu;
        int i42 = 1;
        Skjdi skjdi2 = null;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    public final void AAWjF6fH(Float f) {
        this.ul9uLJUM.setValue(f);
    }

    public final void ADIKda(boolean Ads_z) {
        this.l844Z.setValue(Boolean.valueOf(Ads_z));
    }

    public final void HFMOOd6dn(boolean Ads_z, GDlMcAC gDlMcAC) {
        ZWIqQ UgSSdblux = UgSSdblux();
        if (UgSSdblux == null) {
            return;
        }
        if (Ads_z) {
            pCMOplmOO(true);
            AAWjF6fH(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
            ADIKda(false);
        }
        gmEdy1 udFZ2CUi = EffectDef_kpF3wsvz.udFZ2CUi(this.f6rOkeW, null, null, new ieLfBrfbM(this, UgSSdblux, Ads_z, gDlMcAC, null), 3);
        if (Ads_z) {
            this.O6GpiiET = udFZ2CUi;
        }
    }

    public final ZygrigKW QVd7WzeM(ZWIqQ zWIqQ, float[] fArr, int i, int i2, OeH2scV0n oeH2scV0n) {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(vgE25n5N.Wfzx5PyIL(fArr), Integer.valueOf(i), Integer.valueOf(i2));
        ZygrigKW zygrigKW = this.v1apS;
        if (zygrigKW != null) {
            if (!EffectDef_kpF3wsvz.efpUr(this.LjzdkTaiR, w1oFEcp8)) {
                zygrigKW = null;
            }
            if (zygrigKW != null) {
                return zygrigKW;
            }
        }
        ZygrigKW zygrigKW2 = new ZygrigKW(zWIqQ.ezDzCv6, fArr, i, i2, oeH2scV0n);
        this.v1apS = zygrigKW2;
        this.LjzdkTaiR = w1oFEcp8;
        return zygrigKW2;
    }

    public final ZWIqQ UgSSdblux() {
        return (ZWIqQ) this.whjgU.getValue();
    }

    public final void ezDzCv6() {
        String str = this.rGxYDgGQl;
        if (str != null) {
            I07yPI.whjgU(str);
        }
        this.rGxYDgGQl = null;
        this.whjgU.setValue(null);
        this.v1apS = null;
        this.LjzdkTaiR = null;
        this.VqSO4Lt.setValue(null);
        pCMOplmOO(false);
        AAWjF6fH(null);
    }

    public final boolean l844Z() {
        return ((Boolean) this.ezDzCv6.getValue()).booleanValue();
    }

    public final void pCMOplmOO(boolean Ads_z) {
        this.ezDzCv6.setValue(Boolean.valueOf(Ads_z));
    }

    public final boolean ul9uLJUM() {
        return UgSSdblux() != null || l844Z();
    }

    public final void whjgU() {
        gmEdy1 gmedy1 = this.O6GpiiET;
        if (gmedy1 != null) {
            gmedy1.f6rOkeW(null);
        }
        aUIWPV auiwpv = this.kYyJL6z;
        if (auiwpv != null) {
            EffectDef_sTjtLM2WD.K9OlLG(auiwpv);
        }
        this.kYyJL6z = null;
        ZWIqQ UgSSdblux = UgSSdblux();
        if (UgSSdblux != null) {
            EffectDef_kpF3wsvz.udFZ2CUi(this.f6rOkeW, null, null, new Graphics_DH2cbX(this, UgSSdblux, null), 3);
        }
        ezDzCv6();
    }
}
