package defpackage;

/* loaded from: classes.dex */
public final class ux5tMjV extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ ljNPIuUHy AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ Model3D_eCfmV ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ String LyrUgTu;
    public final /* synthetic */ String QVd7WzeM;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ String yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ux5tMjV(ljNPIuUHy ljnpiuuhy, String str, Model3D_eCfmV ecfmv, String str2, String str3, long j, long j2, int i, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = ljnpiuuhy;
        this.QVd7WzeM = str;
        this.ETXmI = ecfmv;
        this.yzolvGg = str2;
        this.LyrUgTu = str3;
        this.wZgCypW = j;
        this.K9OlLG = j2;
        this.VqSO4Lt = i;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new ux5tMjV(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((ux5tMjV) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object K54fJgGL;
        Model3D_eCfmV ecfmv = this.ETXmI;
        int i = this.ADIKda;
        ljNPIuUHy ljnpiuuhy = this.AAWjF6fH;
        try {
            if (i == 0) {
                UI_s6jImW7A.rGxYDgGQl(obj);
                NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                rdsIDLH rdsidlh = new rdsIDLH(this.ETXmI, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.AAWjF6fH, null);
                this.ADIKda = 1;
                K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, rdsidlh, this);
                cHVQD chvqd = cHVQD.ADIKda;
                if (K54fJgGL == chvqd) {
                    return chvqd;
                }
            } else {
                if (i != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                K54fJgGL = obj;
            }
            Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) K54fJgGL;
            Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) ljnpiuuhy.whjgU.f6rOkeW();
            if (ecfmv2 == null) {
                ljnpiuuhy.ul9uLJUM(this.QVd7WzeM);
            } else if (ecfmv3.VqSO4Lt.equals(ecfmv.VqSO4Lt)) {
                if (ecfmv3.fOimT(ecfmv) && !((Boolean) ljnpiuuhy.ul9uLJUM.f6rOkeW()).booleanValue()) {
                    ljnpiuuhy.ezDzCv6.invoke(ecfmv2.Jtx7w0m(ecfmv3.ezDzCv6).s58UT5AXy(ecfmv3.LyrUgTu));
                }
                ljnpiuuhy.ul9uLJUM(this.yzolvGg);
            }
            ljnpiuuhy.whjgU(null);
            return RHta768t.f6rOkeW;
        } catch (Throwable th) {
            ljnpiuuhy.whjgU(null);
            throw th;
        }
    }
}
