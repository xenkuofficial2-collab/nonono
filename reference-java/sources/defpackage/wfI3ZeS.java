package defpackage;

import android.content.Context;
import java.Ads_io.File;

/* loaded from: classes.dex */
public final class wfI3ZeS extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public A9Yhkhh4I ADIKda;
    public final /* synthetic */ Context ETXmI;
    public final /* synthetic */ clnTCv2M K9OlLG;
    public final /* synthetic */ bcOBOeMNL LjzdkTaiR;
    public final /* synthetic */ String LyrUgTu;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public final /* synthetic */ A9Yhkhh4I QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL rGxYDgGQl;
    public final /* synthetic */ DataModel_j7erPF rj2oTU;
    public final /* synthetic */ bcOBOeMNL v1apS;
    public final /* synthetic */ xIoW1C wZgCypW;
    public final /* synthetic */ String yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public wfI3ZeS(A9Yhkhh4I a9Yhkhh4I, Context context, String str, String str2, xIoW1C xiow1c, clnTCv2M clntcv2m, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, DataModel_j7erPF j7erpf, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = a9Yhkhh4I;
        this.ETXmI = context;
        this.yzolvGg = str;
        this.LyrUgTu = str2;
        this.wZgCypW = xiow1c;
        this.K9OlLG = clntcv2m;
        this.VqSO4Lt = bcoboemnl;
        this.qLct9R1Ik = bcoboemnl2;
        this.rj2oTU = j7erpf;
        this.rGxYDgGQl = bcoboemnl3;
        this.O6GpiiET = bcoboemnl4;
        this.v1apS = bcoboemnl5;
        this.LjzdkTaiR = bcoboemnl6;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new wfI3ZeS(this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((wfI3ZeS) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00e7  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        A9Yhkhh4I a9Yhkhh4I;
        Object obj2;
        cHVQD chvqd;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        RHta768t rHta768t;
        Object HFMOOd6dn;
        lcNrv lcnrv;
        String str;
        int i = this.AAWjF6fH;
        DataModel_j7erPF j7erpf = this.rj2oTU;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl3 = this.VqSO4Lt;
        bcOBOeMNL bcoboemnl4 = this.rGxYDgGQl;
        Skjdi skjdi = null;
        bcOBOeMNL bcoboemnl5 = this.qLct9R1Ik;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            a9Yhkhh4I = this.QVd7WzeM;
            if (a9Yhkhh4I == null) {
                String str2 = (String) bcoboemnl3.getValue();
                if (str2 != null) {
                    try {
                        new File(str2).delete();
                    } catch (Throwable unused) {
                    }
                }
                bcoboemnl3.setValue(null);
                bcoboemnl5.setValue(PuJtk.ADIKda);
                return rHta768t2;
            }
            String str3 = (String) bcoboemnl3.getValue();
            if (str3 != null) {
                try {
                    new File(str3).delete();
                } catch (Throwable unused2) {
                }
            }
            bcoboemnl3.setValue(null);
            j7erpf.ADIKda(TimelineKeyframeEngine.ezDzCv6);
            bcoboemnl4.setValue(Boolean.FALSE);
            bcoboemnl5.setValue(PuJtk.AAWjF6fH);
            Timeline_CIEeezFy cIEeezFy = (Timeline_CIEeezFy) ((OeH2scV0n) this.O6GpiiET.getValue()).f6rOkeW();
            NYQxJsd nYQxJsd = c3510L.f6rOkeW;
            Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
            obj2 = null;
            chvqd = chvqd2;
            Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc(this.ETXmI, this.yzolvGg, cIEeezFy, skjdi, 27);
            this.ADIKda = a9Yhkhh4I;
            this.AAWjF6fH = 1;
            if (EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, ryQn1YFc, this) == chvqd) {
                return chvqd;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                HFMOOd6dn = obj;
                bcoboemnl = bcoboemnl4;
                obj2 = null;
                rHta768t = rHta768t2;
                bcoboemnl2 = bcoboemnl5;
                lcnrv = (lcNrv) HFMOOd6dn;
                if (!(lcnrv instanceof GUZr0BlB)) {
                    OtmiHZcyb otmiHZcyb = ((GUZr0BlB) lcnrv).f6rOkeW;
                    bcoboemnl3.setValue(otmiHZcyb.f6rOkeW);
                    this.v1apS.setValue(Boolean.valueOf(otmiHZcyb.HFMOOd6dn));
                    bcoboemnl2.setValue(PuJtk.QVd7WzeM);
                } else if (lcnrv instanceof OUURb) {
                    bcoboemnl2.setValue(PuJtk.yzolvGg);
                } else {
                    if (!(lcnrv instanceof Mz7uTrIs)) {
                        Analytics_hLre3N.ADIKda();
                        return obj2;
                    }
                    Mz7uTrIs mz7uTrIs = (Mz7uTrIs) lcnrv;
                    fHeMXd0 fhemxd0 = mz7uTrIs.f6rOkeW;
                    bcOBOeMNL bcoboemnl6 = bcoboemnl;
                    bcoboemnl6.setValue(Boolean.valueOf(fhemxd0 == fHeMXd0.ADIKda));
                    if (((Boolean) bcoboemnl6.getValue()).booleanValue()) {
                        str = this.K9OlLG.nV4sM42();
                    } else {
                        str = mz7uTrIs.whjgU;
                        if (str == null) {
                            str = fhemxd0.name();
                        }
                    }
                    this.LjzdkTaiR.setValue(str);
                    bcoboemnl2.setValue(PuJtk.ETXmI);
                }
                return rHta768t;
            }
            a9Yhkhh4I = this.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            chvqd = chvqd2;
            obj2 = null;
        }
        long j = a9Yhkhh4I.f6rOkeW;
        long j2 = a9Yhkhh4I.whjgU;
        xIoW1C xiow1c = this.wZgCypW;
        int i2 = xiow1c.ezDzCv6;
        RqU3d4l rqU3d4l = new RqU3d4l(j7erpf, 5);
        this.ADIKda = null;
        this.AAWjF6fH = 2;
        cHVQD chvqd3 = chvqd;
        bcoboemnl = bcoboemnl4;
        bcoboemnl2 = bcoboemnl5;
        rHta768t = rHta768t2;
        HFMOOd6dn = MediaCodec_XOotBw.f6rOkeW.HFMOOd6dn(this.ETXmI, this.yzolvGg, this.LyrUgTu, xiow1c, j, j2, i2, GrZwg.ETXmI, rqU3d4l, this);
        if (HFMOOd6dn == chvqd3) {
            return chvqd3;
        }
        lcnrv = (lcNrv) HFMOOd6dn;
        if (!(lcnrv instanceof GUZr0BlB)) {
        }
        return rHta768t;
    }
}
