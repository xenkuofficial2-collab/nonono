package defpackage;

/* loaded from: classes.dex */
public final class uHflR {
    public long UgSSdblux;
    public final DataModel_V5wTnZ ezDzCv6;
    public final i54hsDt f6rOkeW;
    public OeH2scV0n l844Z;
    public final DataModel_V5wTnZ ul9uLJUM;
    public final OeH2scV0n whjgU;

    public uHflR(i54hsDt i54hsdt, boolean Ads_z) {
        ajrZqa8t5 ajrzqa8t5 = new ajrZqa8t5(1);
        i54hsdt.getClass();
        this.f6rOkeW = i54hsdt;
        this.whjgU = ajrzqa8t5;
        this.ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(Ads_z ? bclbDo6.QVd7WzeM : bclbDo6.ADIKda);
        this.ul9uLJUM = EffectDef_lpDEzQ097.Nz1TwXGk(new GrIF41zF(Boolean.valueOf(Ads_z)));
        this.UgSSdblux = Long.MIN_VALUE;
    }

    public final void HFMOOd6dn(boolean Ads_z) {
        GrIF41zF grIF41zF = new GrIF41zF(Boolean.valueOf(!Ads_z));
        grIF41zF.f6rOkeW(Boolean.valueOf(Ads_z));
        this.ul9uLJUM.setValue(grIF41zF);
        UgSSdblux(Ads_z ? bclbDo6.AAWjF6fH : bclbDo6.yzolvGg);
        this.UgSSdblux = ((Number) this.whjgU.f6rOkeW()).longValue();
    }

    public final void UgSSdblux(bclbDo6 bclbdo6) {
        this.ezDzCv6.setValue(bclbdo6);
    }

    public final void ezDzCv6() {
        int ordinal = f6rOkeW().ordinal();
        if (ordinal == 0) {
            HFMOOd6dn(true);
            return;
        }
        if (ordinal == 3) {
            UgSSdblux(bclbDo6.QVd7WzeM);
        } else {
            if (ordinal != 4) {
                return;
            }
            this.l844Z = null;
            ((GrIF41zF) this.ul9uLJUM.getValue()).f6rOkeW(Boolean.TRUE);
            UgSSdblux(bclbDo6.AAWjF6fH);
            this.UgSSdblux = ((Number) this.whjgU.f6rOkeW()).longValue();
        }
    }

    public final bclbDo6 f6rOkeW() {
        return (bclbDo6) this.ezDzCv6.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ba, code lost:
    
        if (defpackage.PoseTrack_O0iJc.ul9uLJUM(r3, null, r0) == r9) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        if (r12 == r9) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
    
        if (defpackage.PoseTrack_O0iJc.ul9uLJUM(r3, null, r0) == r9) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00af, code lost:
    
        if (defpackage.EffectDef_VVuLd.AAWjF6fH(r11, r0) == r9) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l844Z(UeIFbT8 ueIFbT8, ZoQjxgQI zoQjxgQI) {
        o0TSZih o0tszih;
        int i;
        if (zoQjxgQI instanceof o0TSZih) {
            o0tszih = (o0TSZih) zoQjxgQI;
            int i2 = o0tszih.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o0tszih.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = o0tszih.AAWjF6fH;
                i = o0tszih.ETXmI;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                i54hsDt i54hsdt = this.f6rOkeW;
                int i3 = 4;
                Skjdi skjdi = null;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    int ordinal = f6rOkeW().ordinal();
                    if (ordinal == 1) {
                        eC9x0 ec9x0 = new eC9x0(this, skjdi, i3);
                        o0tszih.ADIKda = null;
                        o0tszih.ETXmI = 1;
                    } else if (ordinal == 3) {
                        o0tszih.ADIKda = null;
                        o0tszih.ETXmI = 3;
                    } else if (ordinal == 4) {
                        GrIF41zF grIF41zF = (GrIF41zF) this.ul9uLJUM.getValue();
                        o0tszih.ADIKda = ueIFbT8;
                        o0tszih.ETXmI = 4;
                        Object O6GpiiET = UI_s6jImW7A.O6GpiiET(1500L, new WorkMgr_EZX81a(grIF41zF, skjdi, 15), o0tszih);
                        if (O6GpiiET != chvqd) {
                            O6GpiiET = rHta768t;
                        }
                    }
                    return chvqd;
                }
                if (i == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    o0tszih.ADIKda = null;
                    o0tszih.ETXmI = 2;
                } else if (i == 2) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    UgSSdblux(bclbDo6.QVd7WzeM);
                } else if (i == 3) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    HFMOOd6dn(false);
                } else {
                    if (i != 4) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ueIFbT8 = o0tszih.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    UgSSdblux(bclbDo6.ADIKda);
                    ueIFbT8.f6rOkeW();
                    OeH2scV0n oeH2scV0n = this.l844Z;
                    if (oeH2scV0n != null) {
                        this.l844Z = null;
                        oeH2scV0n.f6rOkeW();
                        ezDzCv6();
                    }
                }
                return rHta768t;
            }
        }
        o0tszih = new o0TSZih(this, zoQjxgQI);
        Object obj2 = o0tszih.AAWjF6fH;
        i = o0tszih.ETXmI;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        i54hsDt i54hsdt2 = this.f6rOkeW;
        int i32 = 4;
        Skjdi skjdi2 = null;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        return rHta768t2;
    }

    public final void pCMOplmOO() {
        bclbDo6 f6rOkeW = f6rOkeW();
        bclbDo6 bclbdo6 = bclbDo6.yzolvGg;
        OeH2scV0n oeH2scV0n = this.whjgU;
        bclbDo6 bclbdo62 = bclbDo6.AAWjF6fH;
        if ((f6rOkeW == bclbdo62 || f6rOkeW() == bclbdo6) && this.UgSSdblux != Long.MIN_VALUE && ((Number) oeH2scV0n.f6rOkeW()).longValue() - this.UgSSdblux < 260) {
            return;
        }
        if (f6rOkeW() != bclbDo6.QVd7WzeM && f6rOkeW() != bclbdo62) {
            ezDzCv6();
            return;
        }
        int ordinal = f6rOkeW().ordinal();
        if (ordinal == 1) {
            ((GrIF41zF) this.ul9uLJUM.getValue()).f6rOkeW(Boolean.FALSE);
            UgSSdblux(bclbdo6);
            this.UgSSdblux = ((Number) oeH2scV0n.f6rOkeW()).longValue();
        } else {
            if (ordinal != 2) {
                return;
            }
            if (this.f6rOkeW.f6rOkeW.HFMOOd6dn() == 0) {
                HFMOOd6dn(false);
            } else {
                UgSSdblux(bclbDo6.ETXmI);
            }
        }
    }

    public final void ul9uLJUM(OeH2scV0n oeH2scV0n) {
        int ordinal = f6rOkeW().ordinal();
        if (ordinal == 0) {
            oeH2scV0n.f6rOkeW();
            ezDzCv6();
        } else {
            if (ordinal != 4) {
                return;
            }
            this.l844Z = oeH2scV0n;
        }
    }

    public final boolean whjgU() {
        return f6rOkeW() == bclbDo6.QVd7WzeM || f6rOkeW() == bclbDo6.ETXmI;
    }
}
