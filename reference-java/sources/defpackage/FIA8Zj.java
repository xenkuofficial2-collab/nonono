package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class FIA8Zj implements BjKJWH {
    public float AAWjF6fH;
    public float ADIKda;
    public final boolean ETXmI;
    public long HFMOOd6dn;
    public final DataModel_V5wTnZ JDp16;
    public final DataModel_V5wTnZ K9OlLG;
    public final jibbSHc83 LjzdkTaiR;
    public WF91rOL2 LyrUgTu;
    public final PoseTrack_mLnolHr O6GpiiET;
    public final R7rNW QVd7WzeM;
    public int UgSSdblux;
    public RIs4oPKOG VqSO4Lt;
    public final bcOBOeMNL YjE2wtb2;
    public final YUeN5ejVD efpUr;
    public final DataModel_V5wTnZ ezDzCv6;
    public boolean f6rOkeW;
    public final DataModel_V5wTnZ kYyJL6z;
    public int l844Z;
    public final DataModel_V5wTnZ lfEweIeJ;
    public long nccOKIk2y;
    public long pCMOplmOO;
    public final fz3a4 qLct9R1Ik;
    public final DataModel_V5wTnZ rDKpR1;
    public final DataModel_rDGEZzxE rGxYDgGQl;
    public final DataModel_rDGEZzxE rj2oTU;
    public final aDOqF u7AVZt5;
    public final CoGiQC ul9uLJUM;
    public final UI_UCRH6ME v1apS;
    public final DataModel_V5wTnZ wDcZsq;
    public final bcOBOeMNL wG8XtF;
    public boolean wZgCypW;
    public DFY8Tr9 whjgU;
    public int yzolvGg;

    public FIA8Zj(int i, float f) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            DpV6Uo.f6rOkeW("currentPageOffsetFraction " + f + " Net_is not within the range -0.5 to 0.5");
        }
        this.ezDzCv6 = EffectDef_lpDEzQ097.Nz1TwXGk(new GXIrryl0(0L));
        CoGiQC coGiQC = new CoGiQC();
        coGiQC.AAWjF6fH = this;
        coGiQC.QVd7WzeM = new DataModel_rDGEZzxE(i);
        coGiQC.ETXmI = new DataModel_j7erPF(f);
        coGiQC.LyrUgTu = new MML1nYge6(i, 30, 100);
        this.ul9uLJUM = coGiQC;
        this.l844Z = i;
        this.HFMOOd6dn = Long.MAX_VALUE;
        final int i2 = 0;
        this.QVd7WzeM = new R7rNW(new dLG4I(this) { // from class: dWDtq1Mu
            public final /* synthetic */ FIA8Zj AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00b6  */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
            @Override // defpackage.dLG4I
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                DFY8Tr9 dFY8Tr9;
                int i3 = i2;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                DFY8Tr9 dFY8Tr92 = null;
                FIA8Zj fIA8Zj = this.AAWjF6fH;
                switch (i3) {
                    case 0:
                        ?? r15 = (Float) obj;
                        float floatValue = r15.floatValue();
                        long K9OlLG = EffectDef_lr.K9OlLG(fIA8Zj);
                        float f2 = fIA8Zj.ADIKda + floatValue;
                        long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC(f2);
                        fIA8Zj.ADIKda = f2 - RJNeFuOXC;
                        if (Math.abs(floatValue) >= 1.0E-4f) {
                            long j = K9OlLG + RJNeFuOXC;
                            long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(j, fIA8Zj.pCMOplmOO, fIA8Zj.HFMOOd6dn);
                            ?? r0 = j != BeCsUfuE;
                            long j2 = BeCsUfuE - K9OlLG;
                            float f3 = j2;
                            fIA8Zj.AAWjF6fH = f3;
                            long abs = Math.abs(j2);
                            float f4 = TimelineKeyframeEngine.ezDzCv6;
                            if (abs != 0) {
                                fIA8Zj.rDKpR1.setValue(Boolean.valueOf(f3 > TimelineKeyframeEngine.ezDzCv6));
                                fIA8Zj.lfEweIeJ.setValue(Boolean.valueOf(f3 < TimelineKeyframeEngine.ezDzCv6));
                            }
                            int i4 = (int) j2;
                            int i5 = -i4;
                            DFY8Tr9 ul9uLJUM = ((DFY8Tr9) fIA8Zj.K9OlLG.getValue()).ul9uLJUM(i5);
                            if (ul9uLJUM != null && (dFY8Tr9 = fIA8Zj.whjgU) != null) {
                                DFY8Tr9 ul9uLJUM2 = dFY8Tr9.ul9uLJUM(i5);
                                if (ul9uLJUM2 != null) {
                                    fIA8Zj.whjgU = ul9uLJUM2;
                                }
                                if (dFY8Tr92 == null) {
                                    fIA8Zj.pCMOplmOO(dFY8Tr92, fIA8Zj.f6rOkeW, true);
                                    fIA8Zj.wG8XtF.setValue(rHta768t);
                                } else {
                                    CoGiQC coGiQC2 = fIA8Zj.ul9uLJUM;
                                    FIA8Zj fIA8Zj2 = (FIA8Zj) coGiQC2.AAWjF6fH;
                                    DataModel_j7erPF j7erpf = (DataModel_j7erPF) coGiQC2.ETXmI;
                                    if (fIA8Zj2.K9OlLG() != 0) {
                                        f4 = i4 / fIA8Zj2.K9OlLG();
                                    }
                                    j7erpf.ADIKda(j7erpf.HFMOOd6dn() + f4);
                                    MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) fIA8Zj.kYyJL6z.getValue();
                                    if (mKA2OqNGg != null) {
                                        mKA2OqNGg.QVd7WzeM();
                                    }
                                }
                                if (r0 != false) {
                                    r15 = Long.valueOf(j2);
                                }
                                floatValue = r15.floatValue();
                            }
                            dFY8Tr92 = ul9uLJUM;
                            if (dFY8Tr92 == null) {
                            }
                            if (r0 != false) {
                            }
                            floatValue = r15.floatValue();
                        }
                        return Float.valueOf(floatValue);
                    default:
                        YwQUeZ ywQUeZ = (YwQUeZ) obj;
                        pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
                        dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
                        pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
                        try {
                            ywQUeZ.f6rOkeW(fIA8Zj.l844Z);
                            return rHta768t;
                        } finally {
                            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
                        }
                }
            }
        });
        final int i3 = 1;
        this.ETXmI = true;
        this.yzolvGg = -1;
        this.K9OlLG = new DataModel_V5wTnZ(iP7rfu.f6rOkeW, DepthMeshTextureRenderer.lfEweIeJ);
        this.VqSO4Lt = iP7rfu.whjgU;
        this.qLct9R1Ik = new fz3a4();
        this.rj2oTU = new DataModel_rDGEZzxE(-1);
        this.rGxYDgGQl = new DataModel_rDGEZzxE(i);
        Graphics_yhKfRoIU yhkfroiu = Graphics_yhKfRoIU.nccOKIk2y;
        EffectDef_lpDEzQ097.rGxYDgGQl(new OeH2scV0n(this) { // from class: fiG0s1Il
            public final /* synthetic */ FIA8Zj AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int QVd7WzeM;
                int i4 = i2;
                FIA8Zj fIA8Zj = this.AAWjF6fH;
                switch (i4) {
                    case 0:
                        return Integer.valueOf(fIA8Zj.QVd7WzeM.f6rOkeW() ? fIA8Zj.rGxYDgGQl.HFMOOd6dn() : fIA8Zj.QVd7WzeM());
                    default:
                        boolean f6rOkeW = fIA8Zj.QVd7WzeM.f6rOkeW();
                        DataModel_rDGEZzxE rdgezzxe = fIA8Zj.rj2oTU;
                        if (!f6rOkeW) {
                            QVd7WzeM = fIA8Zj.QVd7WzeM();
                        } else if (rdgezzxe.HFMOOd6dn() != -1) {
                            QVd7WzeM = rdgezzxe.HFMOOd6dn();
                        } else {
                            float abs = Math.abs(fIA8Zj.ETXmI());
                            RIs4oPKOG rIs4oPKOG = fIA8Zj.VqSO4Lt;
                            DFY8Tr9 dFY8Tr9 = iP7rfu.f6rOkeW;
                            if (abs >= Math.abs(Math.min(rIs4oPKOG.JYycKj(56.0f), fIA8Zj.wZgCypW() / 2.0f) / fIA8Zj.wZgCypW())) {
                                boolean booleanValue = ((Boolean) fIA8Zj.rDKpR1.getValue()).booleanValue();
                                int i5 = fIA8Zj.l844Z;
                                QVd7WzeM = booleanValue ? i5 + 1 : i5;
                            } else {
                                QVd7WzeM = fIA8Zj.QVd7WzeM();
                            }
                        }
                        return Integer.valueOf(fIA8Zj.AAWjF6fH(QVd7WzeM));
                }
            }
        }, yhkfroiu);
        EffectDef_lpDEzQ097.rGxYDgGQl(new OeH2scV0n(this) { // from class: fiG0s1Il
            public final /* synthetic */ FIA8Zj AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int QVd7WzeM;
                int i4 = i3;
                FIA8Zj fIA8Zj = this.AAWjF6fH;
                switch (i4) {
                    case 0:
                        return Integer.valueOf(fIA8Zj.QVd7WzeM.f6rOkeW() ? fIA8Zj.rGxYDgGQl.HFMOOd6dn() : fIA8Zj.QVd7WzeM());
                    default:
                        boolean f6rOkeW = fIA8Zj.QVd7WzeM.f6rOkeW();
                        DataModel_rDGEZzxE rdgezzxe = fIA8Zj.rj2oTU;
                        if (!f6rOkeW) {
                            QVd7WzeM = fIA8Zj.QVd7WzeM();
                        } else if (rdgezzxe.HFMOOd6dn() != -1) {
                            QVd7WzeM = rdgezzxe.HFMOOd6dn();
                        } else {
                            float abs = Math.abs(fIA8Zj.ETXmI());
                            RIs4oPKOG rIs4oPKOG = fIA8Zj.VqSO4Lt;
                            DFY8Tr9 dFY8Tr9 = iP7rfu.f6rOkeW;
                            if (abs >= Math.abs(Math.min(rIs4oPKOG.JYycKj(56.0f), fIA8Zj.wZgCypW() / 2.0f) / fIA8Zj.wZgCypW())) {
                                boolean booleanValue = ((Boolean) fIA8Zj.rDKpR1.getValue()).booleanValue();
                                int i5 = fIA8Zj.l844Z;
                                QVd7WzeM = booleanValue ? i5 + 1 : i5;
                            } else {
                                QVd7WzeM = fIA8Zj.QVd7WzeM();
                            }
                        }
                        return Integer.valueOf(fIA8Zj.AAWjF6fH(QVd7WzeM));
                }
            }
        }, yhkfroiu);
        this.O6GpiiET = new PoseTrack_mLnolHr(new dLG4I(this) { // from class: dWDtq1Mu
            public final /* synthetic */ FIA8Zj AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00b6  */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
            @Override // defpackage.dLG4I
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                DFY8Tr9 dFY8Tr9;
                int i32 = i3;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                DFY8Tr9 dFY8Tr92 = null;
                FIA8Zj fIA8Zj = this.AAWjF6fH;
                switch (i32) {
                    case 0:
                        ?? r15 = (Float) obj;
                        float floatValue = r15.floatValue();
                        long K9OlLG = EffectDef_lr.K9OlLG(fIA8Zj);
                        float f2 = fIA8Zj.ADIKda + floatValue;
                        long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC(f2);
                        fIA8Zj.ADIKda = f2 - RJNeFuOXC;
                        if (Math.abs(floatValue) >= 1.0E-4f) {
                            long j = K9OlLG + RJNeFuOXC;
                            long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(j, fIA8Zj.pCMOplmOO, fIA8Zj.HFMOOd6dn);
                            ?? r0 = j != BeCsUfuE;
                            long j2 = BeCsUfuE - K9OlLG;
                            float f3 = j2;
                            fIA8Zj.AAWjF6fH = f3;
                            long abs = Math.abs(j2);
                            float f4 = TimelineKeyframeEngine.ezDzCv6;
                            if (abs != 0) {
                                fIA8Zj.rDKpR1.setValue(Boolean.valueOf(f3 > TimelineKeyframeEngine.ezDzCv6));
                                fIA8Zj.lfEweIeJ.setValue(Boolean.valueOf(f3 < TimelineKeyframeEngine.ezDzCv6));
                            }
                            int i4 = (int) j2;
                            int i5 = -i4;
                            DFY8Tr9 ul9uLJUM = ((DFY8Tr9) fIA8Zj.K9OlLG.getValue()).ul9uLJUM(i5);
                            if (ul9uLJUM != null && (dFY8Tr9 = fIA8Zj.whjgU) != null) {
                                DFY8Tr9 ul9uLJUM2 = dFY8Tr9.ul9uLJUM(i5);
                                if (ul9uLJUM2 != null) {
                                    fIA8Zj.whjgU = ul9uLJUM2;
                                }
                                if (dFY8Tr92 == null) {
                                    fIA8Zj.pCMOplmOO(dFY8Tr92, fIA8Zj.f6rOkeW, true);
                                    fIA8Zj.wG8XtF.setValue(rHta768t);
                                } else {
                                    CoGiQC coGiQC2 = fIA8Zj.ul9uLJUM;
                                    FIA8Zj fIA8Zj2 = (FIA8Zj) coGiQC2.AAWjF6fH;
                                    DataModel_j7erPF j7erpf = (DataModel_j7erPF) coGiQC2.ETXmI;
                                    if (fIA8Zj2.K9OlLG() != 0) {
                                        f4 = i4 / fIA8Zj2.K9OlLG();
                                    }
                                    j7erpf.ADIKda(j7erpf.HFMOOd6dn() + f4);
                                    MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) fIA8Zj.kYyJL6z.getValue();
                                    if (mKA2OqNGg != null) {
                                        mKA2OqNGg.QVd7WzeM();
                                    }
                                }
                                if (r0 != false) {
                                    r15 = Long.valueOf(j2);
                                }
                                floatValue = r15.floatValue();
                            }
                            dFY8Tr92 = ul9uLJUM;
                            if (dFY8Tr92 == null) {
                            }
                            if (r0 != false) {
                            }
                            floatValue = r15.floatValue();
                        }
                        return Float.valueOf(floatValue);
                    default:
                        YwQUeZ ywQUeZ = (YwQUeZ) obj;
                        pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
                        dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
                        pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
                        try {
                            ywQUeZ.f6rOkeW(fIA8Zj.l844Z);
                            return rHta768t;
                        } finally {
                            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
                        }
                }
            }
        });
        this.v1apS = new UI_UCRH6ME(9);
        this.LjzdkTaiR = new jibbSHc83();
        this.kYyJL6z = EffectDef_lpDEzQ097.Nz1TwXGk(null);
        this.u7AVZt5 = new aDOqF(this, 2);
        this.nccOKIk2y = WbezOwy.whjgU(0, 0, 0, 15);
        this.efpUr = new YUeN5ejVD();
        this.wG8XtF = AudioDecodeAAC_Merged.qLct9R1Ik();
        this.YjE2wtb2 = AudioDecodeAAC_Merged.qLct9R1Ik();
        Boolean bool = Boolean.FALSE;
        this.wDcZsq = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.JDp16 = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.rDKpR1 = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.lfEweIeJ = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
    }

    public static int ADIKda(boolean Ads_z, DFY8Tr9 dFY8Tr9) {
        List list = dFY8Tr9.f6rOkeW;
        int i = dFY8Tr9.pCMOplmOO;
        if (!Ads_z) {
            return (((trJvN1QP) BVWVeKmIb.K54fJgGL(list)).f6rOkeW - i) - 1;
        }
        int i2 = i + 1;
        if (i2 < 0) {
            return Integer.MAX_VALUE;
        }
        return ((trJvN1QP) BVWVeKmIb.Kw4VCW3(list)).f6rOkeW + i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r10.ul9uLJUM(r8, r9, r0) != UI_r6) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        return UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        if (r10 == UI_r6) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object rGxYDgGQl(FIA8Zj fIA8Zj, ThEksu thEksu, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        FCWe5co fCWe5co;
        int i;
        if (zoQjxgQI instanceof FCWe5co) {
            fCWe5co = (FCWe5co) zoQjxgQI;
            int i2 = fCWe5co.LyrUgTu;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fCWe5co.LyrUgTu = i2 - Integer.MIN_VALUE;
                Object obj = fCWe5co.ETXmI;
                i = fCWe5co.LyrUgTu;
                Object obj2 = RHta768t.f6rOkeW;
                Object obj3 = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    fCWe5co.ADIKda = fIA8Zj;
                    fCWe5co.AAWjF6fH = thEksu;
                    fCWe5co.QVd7WzeM = (ml5g8EE) hZG6iE9;
                    fCWe5co.LyrUgTu = 1;
                    Object pCMOplmOO = fIA8Zj.LjzdkTaiR.pCMOplmOO(fCWe5co);
                    if (pCMOplmOO != obj3) {
                        pCMOplmOO = obj2;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fIA8Zj = fCWe5co.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        fIA8Zj.rj2oTU.ADIKda(-1);
                        return obj2;
                    }
                    hZG6iE9 = (HZG6iE9) fCWe5co.QVd7WzeM;
                    thEksu = fCWe5co.AAWjF6fH;
                    fIA8Zj = fCWe5co.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                if (!fIA8Zj.QVd7WzeM.f6rOkeW()) {
                    fIA8Zj.rGxYDgGQl.ADIKda(fIA8Zj.QVd7WzeM());
                }
                R7rNW r7rNW = fIA8Zj.QVd7WzeM;
                fCWe5co.ADIKda = fIA8Zj;
                fCWe5co.AAWjF6fH = null;
                fCWe5co.QVd7WzeM = null;
                fCWe5co.LyrUgTu = 2;
            }
        }
        fCWe5co = new FCWe5co(fIA8Zj, zoQjxgQI);
        Object obj4 = fCWe5co.ETXmI;
        i = fCWe5co.LyrUgTu;
        Object obj22 = RHta768t.f6rOkeW;
        Object obj32 = cHVQD.ADIKda;
        if (i != 0) {
        }
        if (!fIA8Zj.QVd7WzeM.f6rOkeW()) {
        }
        R7rNW r7rNW2 = fIA8Zj.QVd7WzeM;
        fCWe5co.ADIKda = fIA8Zj;
        fCWe5co.AAWjF6fH = null;
        fCWe5co.QVd7WzeM = null;
        fCWe5co.LyrUgTu = 2;
    }

    public final int AAWjF6fH(int i) {
        if (LyrUgTu() > 0) {
            return EffectDef_p54LN8d.Nz1TwXGk(i, 0, LyrUgTu() - 1);
        }
        return 0;
    }

    public final float ETXmI() {
        return ((DataModel_j7erPF) this.ul9uLJUM.ETXmI).HFMOOd6dn();
    }

    public final int K9OlLG() {
        return ((DFY8Tr9) this.K9OlLG.getValue()).ezDzCv6 + wZgCypW();
    }

    public abstract int LyrUgTu();

    public final void O6GpiiET(float f, int i, boolean Ads_z) {
        CoGiQC coGiQC = this.ul9uLJUM;
        ((DataModel_rDGEZzxE) coGiQC.QVd7WzeM).ADIKda(i);
        ((MML1nYge6) coGiQC.LyrUgTu).ezDzCv6(i);
        ((DataModel_j7erPF) coGiQC.ETXmI).ADIKda(f);
        coGiQC.yzolvGg = null;
        if (!Ads_z) {
            this.YjE2wtb2.setValue(RHta768t.f6rOkeW);
            return;
        }
        MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) this.kYyJL6z.getValue();
        if (mKA2OqNGg != null) {
            mKA2OqNGg.QVd7WzeM();
        }
    }

    public final int QVd7WzeM() {
        return ((DataModel_rDGEZzxE) this.ul9uLJUM.QVd7WzeM).HFMOOd6dn();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object UgSSdblux(int i, xrwK4I xrwk4i, ZoQjxgQI zoQjxgQI) {
        JtwGLvRC jtwGLvRC;
        int i2;
        int i3;
        float f;
        xrwK4I xrwk4i2;
        if (zoQjxgQI instanceof JtwGLvRC) {
            jtwGLvRC = (JtwGLvRC) zoQjxgQI;
            int i4 = jtwGLvRC.yzolvGg;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jtwGLvRC.yzolvGg = i4 - Integer.MIN_VALUE;
                JtwGLvRC jtwGLvRC2 = jtwGLvRC;
                Object obj = jtwGLvRC2.QVd7WzeM;
                i2 = jtwGLvRC2.yzolvGg;
                Object obj2 = RHta768t.f6rOkeW;
                Object obj3 = cHVQD.ADIKda;
                if (i2 != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if ((i != QVd7WzeM() || ETXmI() != TimelineKeyframeEngine.ezDzCv6) && LyrUgTu() != 0) {
                        jtwGLvRC2.AAWjF6fH = xrwk4i;
                        jtwGLvRC2.ADIKda = i;
                        jtwGLvRC2.yzolvGg = 1;
                        Object pCMOplmOO = this.LjzdkTaiR.pCMOplmOO(jtwGLvRC2);
                        if (pCMOplmOO != obj3) {
                            pCMOplmOO = obj2;
                        }
                        if (pCMOplmOO != obj3) {
                            i3 = i;
                            f = 0.0f;
                            xrwk4i2 = xrwk4i;
                        }
                    }
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj2;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = jtwGLvRC2.ADIKda;
                xrwK4I xrwk4i3 = jtwGLvRC2.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                f = 0.0f;
                xrwk4i2 = xrwk4i3;
                HZG6iE9 qo6qjijp = new qO6QjiJP(this, AAWjF6fH(i3), K9OlLG() * f, xrwk4i2, null);
                jtwGLvRC2.AAWjF6fH = null;
                jtwGLvRC2.yzolvGg = 2;
                return ul9uLJUM(ThEksu.ADIKda, qo6qjijp, jtwGLvRC2) != obj3 ? obj3 : obj2;
            }
        }
        jtwGLvRC = new JtwGLvRC(this, zoQjxgQI);
        JtwGLvRC jtwGLvRC22 = jtwGLvRC;
        Object obj4 = jtwGLvRC22.QVd7WzeM;
        i2 = jtwGLvRC22.yzolvGg;
        Object obj22 = RHta768t.f6rOkeW;
        Object obj32 = cHVQD.ADIKda;
        if (i2 != 0) {
        }
        HZG6iE9 qo6qjijp2 = new qO6QjiJP(this, AAWjF6fH(i3), K9OlLG() * f, xrwk4i2, null);
        jtwGLvRC22.AAWjF6fH = null;
        jtwGLvRC22.yzolvGg = 2;
        if (ul9uLJUM(ThEksu.ADIKda, qo6qjijp2, jtwGLvRC22) != obj32) {
        }
    }

    public final long VqSO4Lt() {
        return ((GXIrryl0) this.ezDzCv6.getValue()).f6rOkeW;
    }

    @Override // defpackage.BjKJWH
    public final boolean ezDzCv6() {
        return ((Boolean) this.wDcZsq.getValue()).booleanValue();
    }

    @Override // defpackage.BjKJWH
    public final boolean f6rOkeW() {
        return this.QVd7WzeM.f6rOkeW();
    }

    @Override // defpackage.BjKJWH
    public final float l844Z(float f) {
        return this.QVd7WzeM.l844Z(f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0120, code lost:
    
        if (qLct9R1Ik() == false) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pCMOplmOO(DFY8Tr9 dFY8Tr9, boolean Ads_z, boolean z2) {
        List list = dFY8Tr9.f6rOkeW;
        int i = dFY8Tr9.ETXmI;
        trJvN1QP trjvn1qp = dFY8Tr9.ADIKda;
        trJvN1QP trjvn1qp2 = dFY8Tr9.AAWjF6fH;
        float f = dFY8Tr9.QVd7WzeM;
        this.O6GpiiET.l844Z = list.size();
        if (!Ads_z && this.f6rOkeW) {
            this.whjgU = dFY8Tr9;
            return;
        }
        boolean z3 = true;
        if (Ads_z) {
            this.f6rOkeW = true;
        }
        CoGiQC coGiQC = this.ul9uLJUM;
        if (z2) {
            ((DataModel_j7erPF) coGiQC.ETXmI).ADIKda(f);
        } else {
            coGiQC.getClass();
            coGiQC.yzolvGg = trjvn1qp2 != null ? trjvn1qp2.ul9uLJUM : null;
            if (coGiQC.ADIKda || !list.isEmpty()) {
                coGiQC.ADIKda = true;
                int i2 = trjvn1qp2 != null ? trjvn1qp2.f6rOkeW : 0;
                ((DataModel_rDGEZzxE) coGiQC.QVd7WzeM).ADIKda(i2);
                ((MML1nYge6) coGiQC.LyrUgTu).ezDzCv6(i2);
                ((DataModel_j7erPF) coGiQC.ETXmI).ADIKda(f);
            }
            if (this.yzolvGg != -1 && !list.isEmpty()) {
                if (this.yzolvGg != ADIKda(this.wZgCypW, dFY8Tr9)) {
                    this.yzolvGg = -1;
                    WF91rOL2 wF91rOL2 = this.LyrUgTu;
                    if (wF91rOL2 != null) {
                        wF91rOL2.cancel();
                    }
                    this.LyrUgTu = null;
                }
            }
        }
        this.K9OlLG.setValue(dFY8Tr9);
        this.wDcZsq.setValue(Boolean.valueOf(dFY8Tr9.yzolvGg));
        if ((trjvn1qp != null ? trjvn1qp.f6rOkeW : 0) == 0 && i == 0) {
            z3 = false;
        }
        this.JDp16.setValue(Boolean.valueOf(z3));
        if (trjvn1qp != null) {
            this.l844Z = trjvn1qp.f6rOkeW;
        }
        this.UgSSdblux = i;
        pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
        dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
        pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
        try {
            if (this.ETXmI && dFY8Tr9.pCMOplmOO < LyrUgTu() && Math.abs(this.AAWjF6fH) > 0.5f) {
                float f2 = this.AAWjF6fH;
                if (yzolvGg().l844Z == m2OfPOg7.ADIKda) {
                    if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (VqSO4Lt() & 4294967295L)))) {
                        rj2oTU(this.AAWjF6fH, dFY8Tr9);
                    }
                } else if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (VqSO4Lt() >> 32)))) {
                    rj2oTU(this.AAWjF6fH, dFY8Tr9);
                }
            }
            this.HFMOOd6dn = iP7rfu.f6rOkeW(dFY8Tr9, LyrUgTu());
            LyrUgTu();
            int l844Z2 = (int) (dFY8Tr9.l844Z == m2OfPOg7.AAWjF6fH ? dFY8Tr9.l844Z() >> 32 : dFY8Tr9.l844Z() & 4294967295L);
            dFY8Tr9.LyrUgTu.getClass();
            this.pCMOplmOO = EffectDef_p54LN8d.Nz1TwXGk(0, 0, l844Z2);
        } finally {
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
        }
    }

    public final boolean qLct9R1Ik() {
        return ((int) Float.intBitsToFloat((int) (VqSO4Lt() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (VqSO4Lt() & 4294967295L))) == 0;
    }

    public final void rj2oTU(float f, DFY8Tr9 dFY8Tr9) {
        WF91rOL2 wF91rOL2;
        WF91rOL2 wF91rOL22;
        WF91rOL2 wF91rOL23;
        List list = dFY8Tr9.f6rOkeW;
        if (this.ETXmI && !list.isEmpty()) {
            boolean Ads_z = f > TimelineKeyframeEngine.ezDzCv6;
            int ADIKda = ADIKda(Ads_z, dFY8Tr9);
            if (ADIKda < 0 || ADIKda >= LyrUgTu()) {
                return;
            }
            if (ADIKda != this.yzolvGg) {
                if (this.wZgCypW != Ads_z && (wF91rOL23 = this.LyrUgTu) != null) {
                    wF91rOL23.cancel();
                }
                this.wZgCypW = Ads_z;
                this.yzolvGg = ADIKda;
                this.LyrUgTu = this.O6GpiiET.f6rOkeW(ADIKda, this.nccOKIk2y, true, null);
            }
            if (Ads_z) {
                if ((((trJvN1QP) BVWVeKmIb.Kw4VCW3(list)).AAWjF6fH + (dFY8Tr9.whjgU + dFY8Tr9.ezDzCv6)) - dFY8Tr9.HFMOOd6dn >= f || (wF91rOL22 = this.LyrUgTu) == null) {
                    return;
                }
                wF91rOL22.f6rOkeW();
                return;
            }
            if (dFY8Tr9.UgSSdblux - ((trJvN1QP) BVWVeKmIb.K54fJgGL(list)).AAWjF6fH >= (-f) || (wF91rOL2 = this.LyrUgTu) == null) {
                return;
            }
            wF91rOL2.f6rOkeW();
        }
    }

    @Override // defpackage.BjKJWH
    public final Object ul9uLJUM(ThEksu thEksu, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        return rGxYDgGQl(this, thEksu, hZG6iE9, zoQjxgQI);
    }

    public final int wZgCypW() {
        return ((DFY8Tr9) this.K9OlLG.getValue()).whjgU;
    }

    @Override // defpackage.BjKJWH
    public final boolean whjgU() {
        return ((Boolean) this.JDp16.getValue()).booleanValue();
    }

    public final DFY8Tr9 yzolvGg() {
        return (DFY8Tr9) this.K9OlLG.getValue();
    }
}
