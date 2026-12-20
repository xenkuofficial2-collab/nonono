package defpackage;

/* loaded from: classes.dex */
public final class RiBEXc extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ Rm7UYhg ETXmI;
    public final /* synthetic */ float K9OlLG;
    public final /* synthetic */ float LyrUgTu;
    public final /* synthetic */ LwZVNYDJ8 QVd7WzeM;
    public final /* synthetic */ long VqSO4Lt;
    public final /* synthetic */ float wZgCypW;
    public final /* synthetic */ PoseTrack_gUo9vfan yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public RiBEXc(dLG4I dlg4i, LwZVNYDJ8 lwZVNYDJ8, Rm7UYhg rm7UYhg, PoseTrack_gUo9vfan guo9vfan, float f, float f2, float f3, long j, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = lwZVNYDJ8;
        this.ETXmI = rm7UYhg;
        this.yzolvGg = guo9vfan;
        this.LyrUgTu = f;
        this.wZgCypW = f2;
        this.K9OlLG = f3;
        this.VqSO4Lt = j;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new RiBEXc(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((RiBEXc) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
            IRzzHNLd iRzzHNLd = new IRzzHNLd(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, null, 1);
            this.ADIKda = 1;
            obj = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, iRzzHNLd, this);
            cHVQD chvqd = cHVQD.ADIKda;
            if (obj == chvqd) {
                return chvqd;
            }
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        zqLCQF zqlcqf = (zqLCQF) obj;
        this.AAWjF6fH.invoke(zqlcqf != null ? zqlcqf.whjgU : null);
        return RHta768t.f6rOkeW;
    }
}
