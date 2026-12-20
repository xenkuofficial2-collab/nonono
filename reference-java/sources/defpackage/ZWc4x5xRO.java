package defpackage;

import android.app.Activity;
import android.content.Context;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class ZWc4x5xRO extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ Activity AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ bcOBOeMNL JDp16;
    public final /* synthetic */ bcOBOeMNL K9OlLG;
    public final /* synthetic */ String LjzdkTaiR;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public final /* synthetic */ clnTCv2M QVd7WzeM;
    public final /* synthetic */ DataModel_cC6426 VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL YjE2wtb2;
    public final /* synthetic */ bcOBOeMNL efpUr;
    public final /* synthetic */ String kYyJL6z;
    public final /* synthetic */ bcOBOeMNL nccOKIk2y;
    public final /* synthetic */ bcOBOeMNL qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL rDKpR1;
    public final /* synthetic */ bcOBOeMNL rGxYDgGQl;
    public final /* synthetic */ bcOBOeMNL rj2oTU;
    public final /* synthetic */ xIoW1C u7AVZt5;
    public final /* synthetic */ Context v1apS;
    public final /* synthetic */ bcOBOeMNL wDcZsq;
    public final /* synthetic */ bcOBOeMNL wG8XtF;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public final /* synthetic */ umLoksz yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ZWc4x5xRO(Activity activity, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl, umLoksz umloksz, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, DataModel_cC6426 cc6426, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, Context context, String str, String str2, xIoW1C xiow1c, bcOBOeMNL bcoboemnl9, bcOBOeMNL bcoboemnl10, bcOBOeMNL bcoboemnl11, bcOBOeMNL bcoboemnl12, bcOBOeMNL bcoboemnl13, bcOBOeMNL bcoboemnl14, bcOBOeMNL bcoboemnl15, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = activity;
        this.QVd7WzeM = clntcv2m;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = umloksz;
        this.LyrUgTu = bcoboemnl2;
        this.wZgCypW = bcoboemnl3;
        this.K9OlLG = bcoboemnl4;
        this.VqSO4Lt = cc6426;
        this.qLct9R1Ik = bcoboemnl5;
        this.rj2oTU = bcoboemnl6;
        this.rGxYDgGQl = bcoboemnl7;
        this.O6GpiiET = bcoboemnl8;
        this.v1apS = context;
        this.LjzdkTaiR = str;
        this.kYyJL6z = str2;
        this.u7AVZt5 = xiow1c;
        this.nccOKIk2y = bcoboemnl9;
        this.efpUr = bcoboemnl10;
        this.wG8XtF = bcoboemnl11;
        this.YjE2wtb2 = bcoboemnl12;
        this.wDcZsq = bcoboemnl13;
        this.JDp16 = bcoboemnl14;
        this.rDKpR1 = bcoboemnl15;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new ZWc4x5xRO(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((ZWc4x5xRO) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        P6ztgKCP p6ztgKCP;
        Object QsFrG;
        int i = this.ADIKda;
        bcOBOeMNL bcoboemnl = this.ETXmI;
        try {
            try {
                try {
                    if (i == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.IexGxNR;
                        Activity activity = this.AAWjF6fH;
                        this.ADIKda = 1;
                        QsFrG = mxOrvpb7.QsFrG(activity, this);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (QsFrG == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        QsFrG = obj;
                    }
                    p6ztgKCP = (P6ztgKCP) QsFrG;
                } catch (Exception unused) {
                    p6ztgKCP = P6ztgKCP.QVd7WzeM;
                }
                int ordinal = p6ztgKCP.ordinal();
                if (ordinal != 0) {
                    clnTCv2M clntcv2m = this.QVd7WzeM;
                    bcOBOeMNL bcoboemnl2 = this.rDKpR1;
                    if (ordinal == 1) {
                        bcoboemnl2.setValue(clntcv2m.A13FfAlK());
                    } else if (ordinal == 2) {
                        bcoboemnl2.setValue(clntcv2m.ywkS2());
                    } else if (ordinal != 3) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    return RHta768t.f6rOkeW;
                }
                String str = (String) this.LyrUgTu.getValue();
                GrZwg.QVd7WzeM.getClass();
                EffectDef_wMIEmhTEE.wDcZsq(this.yzolvGg, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, this.u7AVZt5, this.QVd7WzeM, this.nccOKIk2y, this.efpUr, this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, Model3D_ts1.LyrUgTu(str));
                return RHta768t.f6rOkeW;
            } catch (CancellationException e) {
                throw e;
            }
        } finally {
            bcoboemnl.setValue(Boolean.FALSE);
        }
    }
}
