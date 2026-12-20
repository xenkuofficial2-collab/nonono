package defpackage;

/* loaded from: classes.dex */
public final class nwOd5 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ iUNvx LyrUgTu;
    public final /* synthetic */ trRDpaY QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ boolean yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public nwOd5(trRDpaY trrdpay, float f, boolean Ads_z, cpplg cpplgVar, iUNvx iunvx, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = trrdpay;
        this.ETXmI = f;
        this.yzolvGg = Ads_z;
        this.wZgCypW = cpplgVar;
        this.LyrUgTu = iunvx;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.wZgCypW;
        switch (i) {
            case 0:
                iUNvx iunvx = this.LyrUgTu;
                return new nwOd5(this.QVd7WzeM, this.ETXmI, this.yzolvGg, (cpplg) obj2, iunvx, skjdi);
            default:
                return new nwOd5(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, (bcOBOeMNL) obj2, skjdi);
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
        return ((nwOd5) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        if (r5.l844Z(r12, r13) == r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (defpackage.wWbCWKrR.f6rOkeW(r5, UI_r6, r13, r10, r12) == r4) goto L19;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        boolean Ads_z = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        trRDpaY trrdpay = this.QVd7WzeM;
        float f = this.ETXmI;
        Object obj2 = this.wZgCypW;
        iUNvx iunvx = this.LyrUgTu;
        iUNvx iunvx2 = null;
        switch (i) {
            case 0:
                cpplg cpplgVar = (cpplg) obj2;
                int i2 = this.AAWjF6fH;
                if (i2 != 0) {
                    if (i2 == 1 || i2 == 2) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (zoc2E.whjgU(((zoc2E) trrdpay.l844Z.getValue()).ADIKda, f)) {
                    return rHta768t;
                }
                if (Ads_z) {
                    float f2 = ((zoc2E) trrdpay.l844Z.getValue()).ADIKda;
                    if (zoc2E.whjgU(f2, TimelineKeyframeEngine.ezDzCv6)) {
                        iunvx2 = new Vn6PGL(0L);
                    } else if (zoc2E.whjgU(f2, cpplgVar.f6rOkeW)) {
                        iunvx2 = new e0TR9usRJ();
                    } else if (zoc2E.whjgU(f2, TimelineKeyframeEngine.ezDzCv6)) {
                        iunvx2 = new BJYb9yTA();
                    }
                    this.AAWjF6fH = 2;
                    if (wWbCWKrR.f6rOkeW(trrdpay, f, iunvx2, iunvx, this) != chvqd) {
                        return rHta768t;
                    }
                } else {
                    zoc2E zoc2e = new zoc2E(f);
                    this.AAWjF6fH = 1;
                    if (trrdpay.l844Z(this, zoc2e) != chvqd) {
                        return rHta768t;
                    }
                }
                return chvqd;
            default:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj2;
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (!zoc2E.whjgU(((zoc2E) trrdpay.l844Z.getValue()).ADIKda, f)) {
                        if (!Ads_z) {
                            zoc2E zoc2e2 = new zoc2E(f);
                            this.AAWjF6fH = 1;
                            break;
                        } else {
                            iUNvx iunvx3 = (iUNvx) bcoboemnl.getValue();
                            this.AAWjF6fH = 2;
                            break;
                        }
                    } else {
                        return rHta768t;
                    }
                } else {
                    if (i3 != 1 && i3 != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                bcoboemnl.setValue(iunvx);
                return rHta768t;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public nwOd5(trRDpaY trrdpay, float f, boolean Ads_z, iUNvx iunvx, bcOBOeMNL bcoboemnl, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = trrdpay;
        this.ETXmI = f;
        this.yzolvGg = Ads_z;
        this.LyrUgTu = iunvx;
        this.wZgCypW = bcoboemnl;
    }
}
