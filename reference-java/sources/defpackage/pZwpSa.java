package defpackage;

/* loaded from: classes.dex */
public final class pZwpSa implements YwNa7r {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ pZwpSa(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e9  */
    @Override // defpackage.YwNa7r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(Object obj, Skjdi skjdi) {
        NczuheEcu nczuheEcu;
        int i;
        int i2 = this.ADIKda;
        Object obj2 = this.yzolvGg;
        boolean Ads_z = true;
        Object obj3 = this.QVd7WzeM;
        Object obj4 = this.ETXmI;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj5 = this.AAWjF6fH;
        switch (i2) {
            case 0:
                if (skjdi instanceof NczuheEcu) {
                    nczuheEcu = (NczuheEcu) skjdi;
                    int i3 = nczuheEcu.yzolvGg;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        nczuheEcu.yzolvGg = i3 - Integer.MIN_VALUE;
                        Object obj6 = nczuheEcu.QVd7WzeM;
                        i = nczuheEcu.yzolvGg;
                        if (i != 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj6);
                            lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) ((DataModel_EyVXRY) obj5).ADIKda;
                            if (lbpc7rgt0 != null) {
                                lbpc7rgt0.f6rOkeW(new pW7r4hRCY("Child Ads_of the scoped flow was cancelled"));
                                nczuheEcu.ADIKda = this;
                                nczuheEcu.AAWjF6fH = obj;
                                nczuheEcu.yzolvGg = 1;
                                Object v1apS = lbpc7rgt0.v1apS(nczuheEcu);
                                cHVQD chvqd = cHVQD.ADIKda;
                                if (v1apS == chvqd) {
                                    break;
                                }
                            }
                        } else if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            break;
                        } else {
                            obj = nczuheEcu.AAWjF6fH;
                            this = nczuheEcu.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj6);
                        }
                        ((DataModel_EyVXRY) this.AAWjF6fH).ADIKda = EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) this.QVd7WzeM, null, Pi26iq7t.ETXmI, new gYV4pv((VYxHGpMK) this.ETXmI, (YwNa7r) this.yzolvGg, obj, null), 1);
                        break;
                    }
                }
                nczuheEcu = new NczuheEcu(this, skjdi);
                Object obj62 = nczuheEcu.QVd7WzeM;
                i = nczuheEcu.yzolvGg;
                if (i != 0) {
                }
                ((DataModel_EyVXRY) this.AAWjF6fH).ADIKda = EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) this.QVd7WzeM, null, Pi26iq7t.ETXmI, new gYV4pv((VYxHGpMK) this.ETXmI, (YwNa7r) this.yzolvGg, obj, null), 1);
            case 1:
                FfwSpBk ffwSpBk = (FfwSpBk) obj4;
                JA4Hu jA4Hu = (JA4Hu) obj5;
                if (!((Boolean) obj).booleanValue() || !jA4Hu.whjgU()) {
                    EffectDef_wUzRf.kYyJL6z(jA4Hu);
                    break;
                } else {
                    EffectDef_wUzRf.CaRhJh1((cpHdmv) obj3, jA4Hu, ffwSpBk.yzolvGg(), (VgWOo3NpF) obj2, ffwSpBk.whjgU);
                    break;
                }
            default:
                iUNvx iunvx = (iUNvx) obj;
                DataModel_xFIPftT xfipftt = (DataModel_xFIPftT) obj4;
                DataModel_xFIPftT xfipftt2 = (DataModel_xFIPftT) obj3;
                DataModel_xFIPftT xfipftt3 = (DataModel_xFIPftT) obj5;
                if (iunvx instanceof Vn6PGL) {
                    xfipftt3.ADIKda++;
                } else if (iunvx instanceof RGoCLKT) {
                    xfipftt3.ADIKda--;
                } else if (iunvx instanceof PHSQKfgDR) {
                    xfipftt3.ADIKda--;
                } else if (iunvx instanceof e0TR9usRJ) {
                    xfipftt2.ADIKda++;
                } else if (iunvx instanceof CqWp6) {
                    xfipftt2.ADIKda--;
                } else if (iunvx instanceof BJYb9yTA) {
                    xfipftt.ADIKda++;
                } else if (iunvx instanceof eQB6ViE84) {
                    xfipftt.ADIKda--;
                }
                boolean z2 = false;
                boolean z3 = xfipftt3.ADIKda > 0;
                boolean Ads_z4 = xfipftt2.ADIKda > 0;
                boolean z5 = xfipftt.ADIKda > 0;
                hxZtdR5l hxztdr5l = (hxZtdR5l) obj2;
                if (hxztdr5l.kYyJL6z != z3) {
                    hxztdr5l.kYyJL6z = z3;
                    z2 = true;
                }
                if (hxztdr5l.u7AVZt5 != Ads_z4) {
                    hxztdr5l.u7AVZt5 = Ads_z4;
                    z2 = true;
                }
                if (hxztdr5l.nccOKIk2y != z5) {
                    hxztdr5l.nccOKIk2y = z5;
                } else {
                    Ads_z = z2;
                }
                if (Ads_z) {
                    EffectDef_ZbzY8.O6GpiiET(hxztdr5l);
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
