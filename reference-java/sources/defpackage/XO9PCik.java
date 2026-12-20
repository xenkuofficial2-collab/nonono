package defpackage;

/* loaded from: classes.dex */
public final class XO9PCik extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public int ADIKda;
    public de0C1i ETXmI;
    public int K9OlLG;
    public final /* synthetic */ bcOBOeMNL LjzdkTaiR;
    public de0C1i LyrUgTu;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public qkDvyY QVd7WzeM;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ qkDvyY qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL rGxYDgGQl;
    public final /* synthetic */ bcOBOeMNL rj2oTU;
    public final /* synthetic */ bcOBOeMNL v1apS;
    public Model3D_eCfmV wZgCypW;
    public bcOBOeMNL yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public XO9PCik(int i, qkDvyY qkdvyy, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, Skjdi skjdi) {
        super(2, skjdi);
        this.VqSO4Lt = i;
        this.qLct9R1Ik = qkdvyy;
        this.rj2oTU = bcoboemnl;
        this.rGxYDgGQl = bcoboemnl2;
        this.O6GpiiET = bcoboemnl3;
        this.v1apS = bcoboemnl4;
        this.LjzdkTaiR = bcoboemnl5;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new XO9PCik(this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((XO9PCik) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a3, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b6, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b3, code lost:
    
        if (UI_r6 == ((java.lang.Number) r5.getValue()).intValue()) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0044 A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #0 {all -> 0x0028, blocks: (B:6:0x0020, B:8:0x0071, B:12:0x0080, B:14:0x0089, B:25:0x0044, B:34:0x0034), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x006e -> B:8:0x0071). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        de0C1i de0c1i;
        qkDvyY qkdvyy;
        de0C1i de0c1i2;
        int i;
        int i2;
        bcOBOeMNL bcoboemnl;
        int i3 = this.K9OlLG;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl2 = this.LjzdkTaiR;
        bcOBOeMNL bcoboemnl3 = this.v1apS;
        int i4 = this.VqSO4Lt;
        int i5 = 1;
        try {
            if (i3 == 0) {
                UI_s6jImW7A.rGxYDgGQl(obj);
                qkDvyY qkdvyy2 = this.qLct9R1Ik;
                bcOBOeMNL bcoboemnl4 = this.rj2oTU;
                bcOBOeMNL bcoboemnl5 = this.rGxYDgGQl;
                de0c1i = this.O6GpiiET;
                qkdvyy = qkdvyy2;
                de0c1i2 = bcoboemnl4;
                i = 3;
                i2 = 0;
                bcoboemnl = bcoboemnl5;
                if (i2 >= i) {
                }
            } else {
                if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.AAWjF6fH;
                i = this.ADIKda;
                Model3D_eCfmV ecfmv = this.wZgCypW;
                de0c1i = this.LyrUgTu;
                bcoboemnl = this.yzolvGg;
                de0c1i2 = this.ETXmI;
                qkdvyy = this.QVd7WzeM;
                UI_s6jImW7A.rGxYDgGQl(obj);
                int i6 = 1;
                Object K54fJgGL = obj;
                Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) K54fJgGL;
                if (((Model3D_eCfmV) de0c1i2.getValue()) != ecfmv) {
                    bcoboemnl.setValue(Boolean.valueOf(ecfmv2 == null ? i6 : 0));
                    if (ecfmv2 != null) {
                        ((dLG4I) de0c1i.getValue()).invoke(ecfmv2);
                    }
                } else {
                    i2++;
                    i5 = i6 == true ? 1 : 0;
                    if (i2 >= i) {
                        ecfmv = (Model3D_eCfmV) de0c1i2.getValue();
                        this.QVd7WzeM = qkdvyy;
                        this.ETXmI = de0c1i2;
                        this.yzolvGg = bcoboemnl;
                        this.LyrUgTu = de0c1i;
                        this.wZgCypW = ecfmv;
                        this.ADIKda = i;
                        this.AAWjF6fH = i2;
                        this.K9OlLG = i5;
                        ecfmv.getClass();
                        i6 = i5;
                        K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new WorkMgr_AkL4EL2G4(ecfmv, qkdvyy, null, 22), this);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (K54fJgGL == chvqd) {
                            return chvqd;
                        }
                        Model3D_eCfmV ecfmv22 = (Model3D_eCfmV) K54fJgGL;
                        if (((Model3D_eCfmV) de0c1i2.getValue()) != ecfmv) {
                        }
                    }
                }
            }
        } finally {
            if (i4 == ((Number) bcoboemnl3.getValue()).intValue()) {
                bcoboemnl2.setValue(Boolean.FALSE);
            }
        }
    }
}
