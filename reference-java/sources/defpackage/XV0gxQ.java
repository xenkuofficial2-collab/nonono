package defpackage;

/* loaded from: classes.dex */
public final class XV0gxQ extends ml5g8EE implements HZG6iE9 {
    public long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public /* synthetic */ Object ETXmI;
    public int QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ XV0gxQ(long j, Object obj, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = j;
        this.ETXmI = obj;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new XV0gxQ((PoseTrack_NaYVBm) this.ETXmI, this.AAWjF6fH, skjdi, 0);
            case 1:
                XV0gxQ xV0gxQ = new XV0gxQ(2, skjdi);
                xV0gxQ.ETXmI = obj;
                return xV0gxQ;
            case 2:
                return new XV0gxQ(this.AAWjF6fH, (OeH2scV0n) this.ETXmI, skjdi, 2);
            case 3:
                return new XV0gxQ((bcOBOeMNL) this.ETXmI, skjdi);
            case 4:
                return new XV0gxQ((trRDpaY) this.ETXmI, this.AAWjF6fH, skjdi, 4);
            default:
                return new XV0gxQ(this.AAWjF6fH, (IGCTEN) this.ETXmI, skjdi, 5);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 1:
                ((XV0gxQ) create((zmkw5BaB) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                break;
            case 3:
                ((XV0gxQ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                break;
        }
        return ((XV0gxQ) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(8, r13) == r5) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0032, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(r7 - 8, r13) == r5) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cb, code lost:
    
        if (r2 < 30) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c0, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(r2, r13) == r5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a5, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(400, r13) == r5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x012a, code lost:
    
        if (r14 == r5) goto L72;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c0 -> B:34:0x00c4). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long longValue;
        wBMUm wbmum;
        long j;
        long j2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.QVd7WzeM;
                if (i3 != 0) {
                    if (i3 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                WHiAFgHTk wHiAFgHTk = ((PoseTrack_NaYVBm) this.ETXmI).ADIKda;
                long j3 = this.AAWjF6fH;
                this.QVd7WzeM = 1;
                return wHiAFgHTk.whjgU(j3, this) == chvqd ? chvqd : rHta768t;
            case 1:
                zmkw5BaB zmkw5bab = (zmkw5BaB) this.ETXmI;
                int i4 = this.QVd7WzeM;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    aCfaIW acfaiw = new aCfaIW(22);
                    this.ETXmI = zmkw5bab;
                    this.QVd7WzeM = 1;
                    obj = EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(acfaiw, this);
                    break;
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        longValue = this.AAWjF6fH;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        do {
                            wbmum = new wBMUm(zmkw5bab, longValue, i2);
                            this.ETXmI = zmkw5bab;
                            this.AAWjF6fH = longValue;
                            this.QVd7WzeM = 2;
                        } while (EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(wbmum, this) != chvqd);
                        return chvqd;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                longValue = ((Number) obj).longValue();
                do {
                    wbmum = new wBMUm(zmkw5bab, longValue, i2);
                    this.ETXmI = zmkw5bab;
                    this.AAWjF6fH = longValue;
                    this.QVd7WzeM = 2;
                } while (EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(wbmum, this) != chvqd);
                return chvqd;
            case 2:
                int i5 = this.QVd7WzeM;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    long j4 = this.AAWjF6fH;
                    this.QVd7WzeM = 1;
                    if (EffectDef_vg0.nccOKIk2y(j4, this) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i5 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                ((OeH2scV0n) this.ETXmI).f6rOkeW();
                return rHta768t;
            case 3:
                int i6 = this.QVd7WzeM;
                if (i6 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.QVd7WzeM = 1;
                    break;
                } else if (i6 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                } else {
                    if (i6 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j2 = this.AAWjF6fH;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    j2 -= 4;
                    j = 30;
                    break;
                }
                j = 60;
                j2 = j;
                ((OeH2scV0n) ((bcOBOeMNL) this.ETXmI).getValue()).f6rOkeW();
                this.AAWjF6fH = j2;
                this.QVd7WzeM = 2;
                break;
            case 4:
                int i7 = this.QVd7WzeM;
                if (i7 != 0) {
                    if (i7 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                trRDpaY trrdpay = (trRDpaY) this.ETXmI;
                GXIrryl0 gXIrryl0 = new GXIrryl0(this.AAWjF6fH);
                xrwK4I xrwk4i = D3ItXpw.ul9uLJUM;
                this.QVd7WzeM = 1;
                return trRDpaY.ezDzCv6(trrdpay, gXIrryl0, xrwk4i, null, this, 12) == chvqd ? chvqd : rHta768t;
            default:
                long j5 = this.AAWjF6fH;
                int Ads_i8 = this.QVd7WzeM;
                if (Ads_i8 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.QVd7WzeM = 1;
                    break;
                } else {
                    if (Ads_i8 != 1) {
                        if (Ads_i8 != 2) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        PoseTrack_fPHcPXCO fphcpxco = ((IGCTEN) this.ETXmI).QVd7WzeM;
                        if (fphcpxco == null) {
                            return rHta768t;
                        }
                        fphcpxco.resumeWith(new DataModel_QTFpCLH(new Pa94c(j5)));
                        return rHta768t;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                this.QVd7WzeM = 2;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ XV0gxQ(int i, Skjdi skjdi) {
        super(i, skjdi);
        this.ADIKda = 1;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public XV0gxQ(bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 3;
        this.ETXmI = bcoboemnl;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ XV0gxQ(Object obj, long j, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.ETXmI = obj;
        this.AAWjF6fH = j;
    }
}
