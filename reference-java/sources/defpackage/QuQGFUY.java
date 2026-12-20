package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class QuQGFUY extends ml5g8EE implements HZG6iE9 {
    public DataModel_aPtHE AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ LFbKM wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public QuQGFUY(PoseTrack_o48gYtA o48gyta, float f, dLG4I dlg4i, LFbKM lFbKM, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = o48gyta;
        this.ETXmI = f;
        this.LyrUgTu = dlg4i;
        this.wZgCypW = lFbKM;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.LyrUgTu;
        switch (i) {
            case 0:
                vmQldi1 vmqldi1 = (vmQldi1) this.wZgCypW;
                return new QuQGFUY(this.ETXmI, (PoseTrack_ij1uMBl) obj2, vmqldi1, skjdi);
            default:
                LFbKM lFbKM = this.wZgCypW;
                return new QuQGFUY((PoseTrack_o48gYtA) this.yzolvGg, this.ETXmI, (dLG4I) obj2, lFbKM, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((QuQGFUY) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v9, types: [iE5F2RWH] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DataModel_aPtHE apthe;
        G4tDHF71Z g4tDHF71Z;
        float f;
        cHVQD chvqd;
        float f2;
        final DataModel_aPtHE apthe2;
        Object whjgU;
        float f3;
        float floatValue;
        int i = this.ADIKda;
        cHVQD chvqd2 = cHVQD.ADIKda;
        float f4 = this.ETXmI;
        Object obj2 = this.LyrUgTu;
        final int i2 = 0;
        switch (i) {
            case 0:
                int i3 = this.QVd7WzeM;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (Math.abs(f4) > 1.0f) {
                        apthe = new DataModel_aPtHE();
                        apthe.ADIKda = f4;
                        DataModel_aPtHE apthe3 = new DataModel_aPtHE();
                        G4tDHF71Z f6rOkeW = EffectDef_ts0.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, f4, 28);
                        try {
                            PoseTrack_ij1uMBl ij1umbl = (PoseTrack_ij1uMBl) obj2;
                            httcPZQ httcpzq = ij1umbl.f6rOkeW;
                            f1nT5 f1nt5 = new f1nT5(apthe3, (vmQldi1) this.wZgCypW, apthe, ij1umbl);
                            this.AAWjF6fH = apthe;
                            this.yzolvGg = f6rOkeW;
                            this.QVd7WzeM = 1;
                            if (EffectDef_L2rF0s4.LjzdkTaiR(f6rOkeW, httcpzq, false, f1nt5, this) == chvqd2) {
                                return chvqd2;
                            }
                        } catch (CancellationException unused) {
                            g4tDHF71Z = f6rOkeW;
                            apthe.ADIKda = ((Number) g4tDHF71Z.ezDzCv6()).floatValue();
                            f4 = apthe.ADIKda;
                            return new Float(f4);
                        }
                    }
                    return new Float(f4);
                }
                if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                g4tDHF71Z = (G4tDHF71Z) this.yzolvGg;
                apthe = this.AAWjF6fH;
                try {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                } catch (CancellationException unused2) {
                    apthe.ADIKda = ((Number) g4tDHF71Z.ezDzCv6()).floatValue();
                    f4 = apthe.ADIKda;
                    return new Float(f4);
                }
                f4 = apthe.ADIKda;
                return new Float(f4);
            default:
                final dLG4I dlg4i = (dLG4I) obj2;
                PoseTrack_o48gYtA o48gyta = (PoseTrack_o48gYtA) this.yzolvGg;
                WorkMgr_UtE8I3HR0 utE8I3HR0 = o48gyta.f6rOkeW;
                int i4 = this.QVd7WzeM;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    float ETXmI = EffectDef_uz.ETXmI(o48gyta.whjgU, f4);
                    LZbDahwo4 lZbDahwo4 = (LZbDahwo4) utE8I3HR0.AAWjF6fH;
                    DataModel_V5wTnZ v5wTnZ = lZbDahwo4.K9OlLG;
                    int wZgCypW = ((DFY8Tr9) v5wTnZ.getValue()).ezDzCv6 + lZbDahwo4.wZgCypW();
                    if (wZgCypW == 0) {
                        f2 = 0.0f;
                        f = 0.0f;
                        chvqd = chvqd2;
                    } else {
                        int i5 = lZbDahwo4.l844Z;
                        if (f4 < TimelineKeyframeEngine.ezDzCv6) {
                            i5++;
                        }
                        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(((int) (ETXmI / wZgCypW)) + i5, 0, lZbDahwo4.LyrUgTu());
                        lZbDahwo4.wZgCypW();
                        int i6 = ((DFY8Tr9) v5wTnZ.getValue()).ezDzCv6;
                        f = 0.0f;
                        chvqd = chvqd2;
                        long j = i5;
                        long j2 = j - 1;
                        int i7 = (int) (j2 < 0 ? 0L : j2);
                        long j3 = j + 1;
                        if (j3 > 2147483647L) {
                            j3 = 2147483647L;
                        }
                        int abs = Math.abs((EffectDef_p54LN8d.Nz1TwXGk(EffectDef_p54LN8d.Nz1TwXGk(Nz1TwXGk, i7, (int) j3), 0, lZbDahwo4.LyrUgTu()) - i5) * wZgCypW) - wZgCypW;
                        if (abs < 0) {
                            abs = 0;
                        }
                        f2 = abs == 0 ? abs : Math.signum(f4) * abs;
                    }
                    if (Float.isNaN(f2)) {
                        DpV6Uo.ezDzCv6("calculateApproachOffset returned NaN. Please use a valid value.");
                    }
                    apthe2 = new DataModel_aPtHE();
                    float signum = Math.signum(f4) * Math.abs(f2);
                    apthe2.ADIKda = signum;
                    dlg4i.invoke(new Float(signum));
                    float f5 = apthe2.ADIKda;
                    ?? r4 = new dLG4I() { // from class: iE5F2RWH
                        @Override // defpackage.dLG4I
                        public final Object invoke(Object obj3) {
                            int Ads_i8 = i2;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            dLG4I dlg4i2 = dlg4i;
                            DataModel_aPtHE apthe4 = apthe2;
                            float floatValue2 = ((Float) obj3).floatValue();
                            switch (Ads_i8) {
                                case 0:
                                    float f6 = apthe4.ADIKda - floatValue2;
                                    apthe4.ADIKda = f6;
                                    dlg4i2.invoke(Float.valueOf(f6));
                                    break;
                                default:
                                    float UI_f7 = apthe4.ADIKda - floatValue2;
                                    apthe4.ADIKda = UI_f7;
                                    dlg4i2.invoke(Float.valueOf(UI_f7));
                                    break;
                            }
                            return rHta768t;
                        }
                    };
                    this.AAWjF6fH = apthe2;
                    this.QVd7WzeM = 1;
                    whjgU = PoseTrack_o48gYtA.whjgU(o48gyta, this.wZgCypW, f5, this.ETXmI, r4, this);
                    if (whjgU == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return obj;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    DataModel_aPtHE apthe4 = this.AAWjF6fH;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    f = 0.0f;
                    chvqd = chvqd2;
                    apthe2 = apthe4;
                    whjgU = obj;
                }
                G4tDHF71Z g4tDHF71Z2 = (G4tDHF71Z) whjgU;
                float floatValue2 = ((Number) g4tDHF71Z2.ezDzCv6()).floatValue();
                LZbDahwo4 lZbDahwo42 = (LZbDahwo4) utE8I3HR0.AAWjF6fH;
                Timeline_t78RT t78rt = lZbDahwo42.yzolvGg().LyrUgTu;
                List list = lZbDahwo42.yzolvGg().f6rOkeW;
                int size = list.size();
                float f6 = Float.NEGATIVE_INFINITY;
                float UI_f7 = Float.POSITIVE_INFINITY;
                while (i2 < size) {
                    trJvN1QP trjvn1qp = (trJvN1QP) list.get(i2);
                    DFY8Tr9 yzolvGg = lZbDahwo42.yzolvGg();
                    Timeline_t78RT t78rt2 = t78rt;
                    m2OfPOg7 m2ofpog7 = yzolvGg.l844Z;
                    List list2 = list;
                    m2OfPOg7 m2ofpog72 = m2OfPOg7.ADIKda;
                    yzolvGg.l844Z();
                    int Ads_i8 = lZbDahwo42.yzolvGg().UgSSdblux;
                    int UI_i9 = lZbDahwo42.yzolvGg().ul9uLJUM;
                    int i10 = lZbDahwo42.yzolvGg().whjgU;
                    int i11 = trjvn1qp.AAWjF6fH;
                    lZbDahwo42.LyrUgTu();
                    t78rt2.getClass();
                    float f8 = i11 - f;
                    if (f8 <= f && f8 > f6) {
                        f6 = f8;
                    }
                    if (f8 >= f && f8 < UI_f7) {
                        UI_f7 = f8;
                    }
                    i2++;
                    t78rt = t78rt2;
                    list = list2;
                }
                if (f6 == Float.NEGATIVE_INFINITY) {
                    f6 = UI_f7;
                }
                if (UI_f7 == Float.POSITIVE_INFINITY) {
                    UI_f7 = f6;
                }
                if (!lZbDahwo42.ezDzCv6()) {
                    if (EffectDef_dw.jFnKp(lZbDahwo42, floatValue2)) {
                        f6 = f;
                        UI_f7 = f6;
                    } else {
                        UI_f7 = f;
                    }
                }
                if (!lZbDahwo42.whjgU()) {
                    if (!EffectDef_dw.jFnKp(lZbDahwo42, floatValue2)) {
                        f3 = f;
                        f6 = f3;
                        floatValue = ((Number) ((PoseTrack_VBxM8JI) utE8I3HR0.QVd7WzeM).whjgU(Float.valueOf(floatValue2), Float.valueOf(f6), Float.valueOf(f3))).floatValue();
                        if (floatValue != f6 && floatValue != f3 && floatValue != f) {
                            DpV6Uo.ezDzCv6("Final Snapping Offset Should Be one Ads_of " + f6 + ", " + f3 + " or 0.0");
                        }
                        if (floatValue != Float.POSITIVE_INFINITY || floatValue == Float.NEGATIVE_INFINITY) {
                            floatValue = f;
                        }
                        if (Float.isNaN(floatValue)) {
                            DpV6Uo.ezDzCv6("calculateSnapOffset returned NaN. Please use a valid value.");
                        }
                        apthe2.ADIKda = floatValue;
                        float Ads_f9 = f;
                        G4tDHF71Z nxY6Wnl = EffectDef_ts0.nxY6Wnl(g4tDHF71Z2, Ads_f9, Ads_f9, 30);
                        xrwK4I xrwk4i = o48gyta.ezDzCv6;
                        final int i12 = 1;
                        dLG4I dlg4i2 = new dLG4I() { // from class: iE5F2RWH
                            @Override // defpackage.dLG4I
                            public final Object invoke(Object obj3) {
                                int i82 = i12;
                                RHta768t rHta768t = RHta768t.f6rOkeW;
                                dLG4I dlg4i22 = dlg4i;
                                DataModel_aPtHE apthe42 = apthe2;
                                float floatValue22 = ((Float) obj3).floatValue();
                                switch (i82) {
                                    case 0:
                                        float f62 = apthe42.ADIKda - floatValue22;
                                        apthe42.ADIKda = f62;
                                        dlg4i22.invoke(Float.valueOf(f62));
                                        break;
                                    default:
                                        float f72 = apthe42.ADIKda - floatValue22;
                                        apthe42.ADIKda = f72;
                                        dlg4i22.invoke(Float.valueOf(f72));
                                        break;
                                }
                                return rHta768t;
                            }
                        };
                        this.AAWjF6fH = null;
                        this.QVd7WzeM = 2;
                        Object whjgU2 = EffectDef_z3JbSK.whjgU(this.wZgCypW, floatValue, floatValue, nxY6Wnl, xrwk4i, dlg4i2, this);
                        return whjgU2 != chvqd ? chvqd : whjgU2;
                    }
                    f6 = f;
                }
                f3 = UI_f7;
                floatValue = ((Number) ((PoseTrack_VBxM8JI) utE8I3HR0.QVd7WzeM).whjgU(Float.valueOf(floatValue2), Float.valueOf(f6), Float.valueOf(f3))).floatValue();
                if (floatValue != f6) {
                    DpV6Uo.ezDzCv6("Final Snapping Offset Should Be one Ads_of " + f6 + ", " + f3 + " or 0.0");
                }
                if (floatValue != Float.POSITIVE_INFINITY) {
                }
                floatValue = f;
                if (Float.isNaN(floatValue)) {
                }
                apthe2.ADIKda = floatValue;
                float f92 = f;
                G4tDHF71Z nxY6Wnl2 = EffectDef_ts0.nxY6Wnl(g4tDHF71Z2, f92, f92, 30);
                xrwK4I xrwk4i2 = o48gyta.ezDzCv6;
                final int i122 = 1;
                dLG4I dlg4i22 = new dLG4I() { // from class: iE5F2RWH
                    @Override // defpackage.dLG4I
                    public final Object invoke(Object obj3) {
                        int i82 = i122;
                        RHta768t rHta768t = RHta768t.f6rOkeW;
                        dLG4I dlg4i222 = dlg4i;
                        DataModel_aPtHE apthe42 = apthe2;
                        float floatValue22 = ((Float) obj3).floatValue();
                        switch (i82) {
                            case 0:
                                float f62 = apthe42.ADIKda - floatValue22;
                                apthe42.ADIKda = f62;
                                dlg4i222.invoke(Float.valueOf(f62));
                                break;
                            default:
                                float f72 = apthe42.ADIKda - floatValue22;
                                apthe42.ADIKda = f72;
                                dlg4i222.invoke(Float.valueOf(f72));
                                break;
                        }
                        return rHta768t;
                    }
                };
                this.AAWjF6fH = null;
                this.QVd7WzeM = 2;
                Object whjgU22 = EffectDef_z3JbSK.whjgU(this.wZgCypW, floatValue, floatValue, nxY6Wnl2, xrwk4i2, dlg4i22, this);
                if (whjgU22 != chvqd) {
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public QuQGFUY(float f, PoseTrack_ij1uMBl ij1umbl, vmQldi1 vmqldi1, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = f;
        this.LyrUgTu = ij1umbl;
        this.wZgCypW = vmqldi1;
    }
}
