package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class Llx0RQVL extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public float ADIKda;
    public final /* synthetic */ boolean ETXmI;
    public final /* synthetic */ YvXqB7ZX LyrUgTu;
    public final /* synthetic */ Integer QVd7WzeM;
    public final /* synthetic */ DataModel_rDGEZzxE wZgCypW;
    public final /* synthetic */ RIs4oPKOG yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Llx0RQVL(Integer num, boolean Ads_z, RIs4oPKOG rIs4oPKOG, YvXqB7ZX yvXqB7ZX, DataModel_rDGEZzxE rdgezzxe, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = num;
        this.ETXmI = Ads_z;
        this.yzolvGg = rIs4oPKOG;
        this.LyrUgTu = yvXqB7ZX;
        this.wZgCypW = rdgezzxe;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new Llx0RQVL(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((Llx0RQVL) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        if (defpackage.EffectDef_vg0.nccOKIk2y(340, r11) != r10) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0056, code lost:
    
        if (defpackage.EffectDef_gFtJR2g0.A05T2PMh(getContext()).QVd7WzeM(r12, r11) == r10) goto L35;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        float f;
        int i = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        YvXqB7ZX yvXqB7ZX = this.LyrUgTu;
        RIs4oPKOG rIs4oPKOG = this.yzolvGg;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            if (this.QVd7WzeM != null && this.ETXmI) {
                kyv9TVr kyv9tvr = new kyv9TVr(6);
                this.AAWjF6fH = 1;
            }
        }
        if (i == 1) {
            UI_s6jImW7A.rGxYDgGQl(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return rHta768t;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f = this.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                List list = PoseTrack_QZskggy.f6rOkeW;
                float min = Math.min(rIs4oPKOG.JYycKj(150.0f), this.wZgCypW.HFMOOd6dn());
                if (min < f) {
                    min = f;
                }
                G47j96X g47j96X = new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, min);
                this.ADIKda = f;
                this.AAWjF6fH = 4;
                return yvXqB7ZX.f6rOkeW(g47j96X, this) == chvqd ? chvqd : rHta768t;
            }
            f = this.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.ADIKda = f;
            this.AAWjF6fH = 3;
        }
        float JYycKj = rIs4oPKOG.JYycKj(XcKdE5p6S.ul9uLJUM);
        G47j96X g47j96X2 = new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, JYycKj);
        this.ADIKda = JYycKj;
        this.AAWjF6fH = 2;
        if (yvXqB7ZX.f6rOkeW(g47j96X2, this) != chvqd) {
            f = JYycKj;
            this.ADIKda = f;
            this.AAWjF6fH = 3;
        }
    }
}
