package defpackage;

/* loaded from: classes.dex */
public final class eL6AJ6oMO extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public boolean ADIKda;
    public final /* synthetic */ X6v89H4g ETXmI;
    public final /* synthetic */ fz3a4 LyrUgTu;
    public /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ PoseTrack_uuDgVx wZgCypW;
    public final /* synthetic */ long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public eL6AJ6oMO(X6v89H4g x6v89H4g, long j, fz3a4 fz3a4Var, PoseTrack_uuDgVx uudgvx, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = x6v89H4g;
        this.yzolvGg = j;
        this.LyrUgTu = fz3a4Var;
        this.wZgCypW = uudgvx;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        eL6AJ6oMO el6aj6omo = new eL6AJ6oMO(this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, skjdi);
        el6aj6omo.QVd7WzeM = obj;
        return el6aj6omo;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((eL6AJ6oMO) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a9, code lost:
    
        if (r14.f6rOkeW(r1, r17) != r9) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00c6, code lost:
    
        if (r14.f6rOkeW(r2, r17) == r9) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006a, code lost:
    
        if (r2 == r9) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        cHVQD chvqd;
        lbPc7RGt0 udFZ2CUi;
        Object UgSSdblux;
        boolean Ads_z;
        RGoCLKT rGoCLKT;
        int i = this.AAWjF6fH;
        PoseTrack_uuDgVx uudgvx = this.wZgCypW;
        fz3a4 fz3a4Var = this.LyrUgTu;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            chvqd = chvqd2;
            udFZ2CUi = EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) this.QVd7WzeM, null, null, new g2uLu(uudgvx, this.yzolvGg, this.LyrUgTu, (Skjdi) null, 0), 3);
            this.QVd7WzeM = udFZ2CUi;
            this.AAWjF6fH = 1;
            UgSSdblux = this.ETXmI.UgSSdblux(this);
        } else if (i == 1) {
            udFZ2CUi = (lbPc7RGt0) this.QVd7WzeM;
            UI_s6jImW7A.rGxYDgGQl(obj);
            chvqd = chvqd2;
            UgSSdblux = obj;
        } else {
            if (i == 2) {
                Ads_z = this.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                chvqd = chvqd2;
                if (Ads_z) {
                    Vn6PGL vn6PGL = new Vn6PGL(this.yzolvGg);
                    RGoCLKT rGoCLKT2 = new RGoCLKT(vn6PGL);
                    this.QVd7WzeM = rGoCLKT2;
                    this.AAWjF6fH = 3;
                    if (fz3a4Var.f6rOkeW(vn6PGL, this) != chvqd) {
                        rGoCLKT = rGoCLKT2;
                        this.QVd7WzeM = null;
                        this.AAWjF6fH = 4;
                    }
                    return chvqd;
                }
                uudgvx.IexGxNR = null;
                return RHta768t.f6rOkeW;
            }
            if (i != 3) {
                if (i != 4 && i != 5) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                uudgvx.IexGxNR = null;
                return RHta768t.f6rOkeW;
            }
            rGoCLKT = (RGoCLKT) this.QVd7WzeM;
            UI_s6jImW7A.rGxYDgGQl(obj);
            chvqd = chvqd2;
            this.QVd7WzeM = null;
            this.AAWjF6fH = 4;
        }
        boolean booleanValue = ((Boolean) UgSSdblux).booleanValue();
        if (!udFZ2CUi.whjgU()) {
            Vn6PGL vn6PGL2 = uudgvx.IexGxNR;
            if (vn6PGL2 != null) {
                iUNvx rGoCLKT3 = booleanValue ? new RGoCLKT(vn6PGL2) : new PHSQKfgDR(vn6PGL2);
                this.QVd7WzeM = null;
                this.AAWjF6fH = 5;
            }
            uudgvx.IexGxNR = null;
            return RHta768t.f6rOkeW;
        }
        this.QVd7WzeM = null;
        this.ADIKda = booleanValue;
        this.AAWjF6fH = 2;
        if (EffectDef_gFtJR2g0.LjzdkTaiR(udFZ2CUi, this) != chvqd) {
            Ads_z = booleanValue;
            if (Ads_z) {
            }
            uudgvx.IexGxNR = null;
            return RHta768t.f6rOkeW;
        }
        return chvqd;
    }
}
