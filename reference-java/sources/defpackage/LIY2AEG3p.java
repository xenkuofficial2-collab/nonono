package defpackage;

/* loaded from: classes.dex */
public final class LIY2AEG3p extends ml5g8EE implements vcdmTr {
    public /* synthetic */ QG0kz0 AAWjF6fH;
    public int ADIKda;
    public /* synthetic */ Object ETXmI;
    public final /* synthetic */ float LyrUgTu;
    public /* synthetic */ jwwjB QVd7WzeM;
    public final /* synthetic */ WorkMgr_xPpWBp yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public LIY2AEG3p(WorkMgr_xPpWBp xppwbp, float f, Skjdi skjdi) {
        super(4, skjdi);
        this.yzolvGg = xppwbp;
        this.LyrUgTu = f;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            QG0kz0 qG0kz0 = this.AAWjF6fH;
            float ul9uLJUM = this.QVd7WzeM.ul9uLJUM(this.ETXmI);
            if (!Float.isNaN(ul9uLJUM)) {
                DataModel_aPtHE apthe = new DataModel_aPtHE();
                WorkMgr_xPpWBp xppwbp = this.yzolvGg;
                float HFMOOd6dn = Float.isNaN(((DataModel_j7erPF) xppwbp.AAWjF6fH).HFMOOd6dn()) ? TimelineKeyframeEngine.ezDzCv6 : ((DataModel_j7erPF) xppwbp.AAWjF6fH).HFMOOd6dn();
                apthe.ADIKda = HFMOOd6dn;
                OKFRHO okfrho = ((dBb5moj) ((GLRender_N2FX9) xppwbp.ezDzCv6).AAWjF6fH).ezDzCv6;
                zR5WOX zr5wox = new zR5WOX(qG0kz0, apthe, 0);
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ADIKda = 1;
                Object rGxYDgGQl = EffectDef_L2rF0s4.rGxYDgGQl(HFMOOd6dn, ul9uLJUM, this.LyrUgTu, okfrho, zr5wox, this);
                cHVQD chvqd = cHVQD.ADIKda;
                if (rGxYDgGQl == chvqd) {
                    return chvqd;
                }
            }
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.vcdmTr
    public final Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        LIY2AEG3p lIY2AEG3p = new LIY2AEG3p(this.yzolvGg, this.LyrUgTu, (Skjdi) obj4);
        lIY2AEG3p.AAWjF6fH = (QG0kz0) obj;
        lIY2AEG3p.QVd7WzeM = (jwwjB) obj2;
        lIY2AEG3p.ETXmI = obj3;
        return lIY2AEG3p.invokeSuspend(RHta768t.f6rOkeW);
    }
}
