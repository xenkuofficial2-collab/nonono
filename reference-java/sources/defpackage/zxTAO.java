package defpackage;

/* loaded from: classes.dex */
public final class zxTAO extends XKP1i implements HZG6iE9 {
    public final /* synthetic */ int AAWjF6fH = 1;
    public int ETXmI;
    public Object K9OlLG;
    public Object LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public Object wZgCypW;
    public /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zxTAO(bcOBOeMNL bcoboemnl, dLG4I dlg4i, Graphics_d1CbL d1cbl, QgeyWli qgeyWli, bcOBOeMNL bcoboemnl2, Skjdi skjdi) {
        super(2, skjdi);
        this.LyrUgTu = bcoboemnl;
        this.K9OlLG = dlg4i;
        this.VqSO4Lt = d1cbl;
        this.qLct9R1Ik = qgeyWli;
        this.wZgCypW = bcoboemnl2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.AAWjF6fH;
        Object obj2 = this.qLct9R1Ik;
        Object obj3 = this.VqSO4Lt;
        switch (i) {
            case 0:
                zxTAO zxtao = new zxTAO((bcOBOeMNL) this.LyrUgTu, (dLG4I) this.K9OlLG, (Graphics_d1CbL) obj3, (QgeyWli) obj2, (bcOBOeMNL) this.wZgCypW, skjdi);
                zxtao.yzolvGg = obj;
                return zxtao;
            default:
                zxTAO zxtao2 = new zxTAO((XnahOE) obj3, (W4jPN9) obj2, skjdi);
                zxtao2.yzolvGg = obj;
                return zxtao2;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                ((zxTAO) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return cHVQD.ADIKda;
            default:
                return ((zxTAO) create((ju7kUcQ) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d6, code lost:
    
        if (r14.ul9uLJUM == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b7, code lost:
    
        if (r14 == r5) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b7 -> B:20:0x00bb). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        int i;
        ju7kUcQ ju7kucq;
        XnahOE xnahOE;
        W4jPN9 w4jPN9;
        long[] jArr;
        int i2;
        int i3 = this.AAWjF6fH;
        Object obj2 = this.qLct9R1Ik;
        Object obj3 = this.VqSO4Lt;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i3) {
            case 0:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.LyrUgTu;
                IGCTEN igcten = (IGCTEN) this.yzolvGg;
                int i4 = this.ETXmI;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.yzolvGg = igcten;
                    this.ETXmI = 1;
                    whjgU = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
                    if (whjgU != chvqd) {
                    }
                    return chvqd;
                }
                if (i4 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bcoboemnl.setValue(new GXIrryl0(((NwW454) obj).ezDzCv6));
                    i = 0;
                    if (i == 0) {
                    }
                } else {
                    if (i4 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NwW454 nwW454 = (NwW454) BVWVeKmIb.Jtx7w0m(((X2nRp) obj).f6rOkeW);
                    if (nwW454 != null) {
                        bcoboemnl.setValue(new GXIrryl0(nwW454.ezDzCv6));
                        nwW454.f6rOkeW();
                        break;
                    }
                    i = 1;
                    if (i == 0) {
                        GXIrryl0 gXIrryl0 = (GXIrryl0) bcoboemnl.getValue();
                        if (gXIrryl0 != null) {
                            ((dLG4I) this.K9OlLG).invoke(new Long(EffectDef_dw.oi1me3gJ(EffectDef_dw.l844Z((Graphics_d1CbL) obj3, (QgeyWli) obj2, (bcOBOeMNL) this.wZgCypW, gXIrryl0.f6rOkeW))));
                        }
                        this.yzolvGg = igcten;
                        this.ETXmI = 1;
                        whjgU = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
                        if (whjgU != chvqd) {
                            bcoboemnl.setValue(new GXIrryl0(((NwW454) whjgU).ezDzCv6));
                            i = 0;
                            if (i == 0) {
                                this.yzolvGg = igcten;
                                this.QVd7WzeM = i;
                                this.ETXmI = 2;
                                obj = igcten.whjgU(gLc475y7.AAWjF6fH, this);
                                break;
                            }
                        }
                        return chvqd;
                    }
                }
            default:
                int i5 = this.ETXmI;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    ju7kucq = (ju7kUcQ) this.yzolvGg;
                    xnahOE = (XnahOE) obj3;
                    Q7qeeeH2N q7qeeeH2N = xnahOE.AAWjF6fH;
                    w4jPN9 = (W4jPN9) obj2;
                    jArr = q7qeeeH2N.ezDzCv6;
                    i2 = q7qeeeH2N.l844Z;
                } else {
                    if (i5 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = this.QVd7WzeM;
                    jArr = (long[]) this.K9OlLG;
                    xnahOE = (XnahOE) this.wZgCypW;
                    w4jPN9 = (W4jPN9) this.LyrUgTu;
                    ju7kucq = (ju7kUcQ) this.yzolvGg;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                if (i2 == Integer.MAX_VALUE) {
                    return RHta768t.f6rOkeW;
                }
                int i6 = (int) ((jArr[i2] >> 31) & 2147483647L);
                w4jPN9.AAWjF6fH = i2;
                Object obj4 = xnahOE.AAWjF6fH.whjgU[i2];
                this.yzolvGg = ju7kucq;
                this.LyrUgTu = w4jPN9;
                this.wZgCypW = xnahOE;
                this.K9OlLG = jArr;
                this.QVd7WzeM = i6;
                this.ETXmI = 1;
                ju7kucq.whjgU(this, obj4);
                return chvqd;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zxTAO(XnahOE xnahOE, W4jPN9 w4jPN9, Skjdi skjdi) {
        super(2, skjdi);
        this.VqSO4Lt = xnahOE;
        this.qLct9R1Ik = w4jPN9;
    }
}
