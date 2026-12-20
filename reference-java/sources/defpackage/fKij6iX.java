package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class fKij6iX extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ SYuLGLV8 AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ VyuNBw ETXmI;
    public final /* synthetic */ List K9OlLG;
    public final /* synthetic */ Float LyrUgTu;
    public final /* synthetic */ gy3SrHCd QVd7WzeM;
    public final /* synthetic */ Rm7UYhg VqSO4Lt;
    public final /* synthetic */ float qLct9R1Ik;
    public final /* synthetic */ H2ruV rj2oTU;
    public final /* synthetic */ String wZgCypW;
    public final /* synthetic */ PoseTrack_gUo9vfan yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public fKij6iX(SYuLGLV8 sYuLGLV8, gy3SrHCd gy3srhcd, VyuNBw vyuNBw, PoseTrack_gUo9vfan guo9vfan, Float f, String str, List list, Rm7UYhg rm7UYhg, float f2, H2ruV h2ruV, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = sYuLGLV8;
        this.QVd7WzeM = gy3srhcd;
        this.ETXmI = vyuNBw;
        this.yzolvGg = guo9vfan;
        this.LyrUgTu = f;
        this.wZgCypW = str;
        this.K9OlLG = list;
        this.VqSO4Lt = rm7UYhg;
        this.qLct9R1Ik = f2;
        this.rj2oTU = h2ruV;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new fKij6iX(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((fKij6iX) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        gy3SrHCd gy3srhcd = this.QVd7WzeM;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
            wnYlgBM wnylgbm = new wnYlgBM(this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, gy3srhcd, this.rj2oTU, null);
            this.ADIKda = 1;
            obj = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, wnylgbm, this);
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
        H2ruV h2ruV = (H2ruV) obj;
        SYuLGLV8 sYuLGLV8 = this.AAWjF6fH;
        gy3SrHCd gy3srhcd2 = sYuLGLV8.ETXmI;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        if (gy3srhcd2 != gy3srhcd) {
            return rHta768t;
        }
        if (h2ruV == null) {
            gy3srhcd.ADIKda = true;
            return rHta768t;
        }
        gy3srhcd.LyrUgTu = h2ruV;
        sYuLGLV8.whjgU(gy3srhcd);
        return rHta768t;
    }
}
