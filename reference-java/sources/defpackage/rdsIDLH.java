package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class rdsIDLH extends ml5g8EE implements HZG6iE9 {
    public /* synthetic */ Object AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ String ETXmI;
    public final /* synthetic */ ljNPIuUHy K9OlLG;
    public final /* synthetic */ long LyrUgTu;
    public final /* synthetic */ Model3D_eCfmV QVd7WzeM;
    public final /* synthetic */ int wZgCypW;
    public final /* synthetic */ long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public rdsIDLH(Model3D_eCfmV ecfmv, String str, long j, long j2, int i, ljNPIuUHy ljnpiuuhy, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = ecfmv;
        this.ETXmI = str;
        this.yzolvGg = j;
        this.LyrUgTu = j2;
        this.wZgCypW = i;
        this.K9OlLG = ljnpiuuhy;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        rdsIDLH rdsidlh = new rdsIDLH(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, skjdi);
        rdsidlh.AAWjF6fH = obj;
        return rdsidlh;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((rdsIDLH) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object qTFpCLH;
        int i = this.ADIKda;
        try {
            if (i == 0) {
                UI_s6jImW7A.rGxYDgGQl(obj);
                Model3D_eCfmV ecfmv = this.QVd7WzeM;
                String str = this.ETXmI;
                long j = this.yzolvGg;
                long j2 = this.LyrUgTu;
                int i2 = this.wZgCypW;
                ljNPIuUHy ljnpiuuhy = this.K9OlLG;
                List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(str);
                JWdYp jWdYp = new JWdYp(ljnpiuuhy, 0);
                this.AAWjF6fH = null;
                this.ADIKda = 1;
                obj = ecfmv.O6GpiiET(LjzdkTaiR, j, j2, i2, Ac1xaIjt9.f6rOkeW, jWdYp, this);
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
            qTFpCLH = (Model3D_eCfmV) obj;
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            return null;
        }
        return qTFpCLH;
    }
}
