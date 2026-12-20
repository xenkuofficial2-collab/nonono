package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class cwid2Z extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ boolean QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public cwid2Z(Context context, FwjSc fwjSc, boolean Ads_z, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = context;
        this.yzolvGg = fwjSc;
        this.QVd7WzeM = Ads_z;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.yzolvGg;
        boolean Ads_z = this.QVd7WzeM;
        Object obj3 = this.ETXmI;
        switch (i) {
            case 0:
                return new cwid2Z(Ads_z, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi);
            case 1:
                return new cwid2Z((Context) obj3, (FwjSc) obj2, Ads_z, skjdi);
            default:
                return new cwid2Z((trRDpaY) obj3, Ads_z, (xrwK4I) obj2, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((cwid2Z) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.yzolvGg;
        boolean Ads_z = this.QVd7WzeM;
        Object obj3 = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bcoboemnl.setValue(new Lq4ABli());
                    if (Ads_z) {
                        NkUGF udFZ2CUi = EffectDef_lpDEzQ097.udFZ2CUi(new br8pDS((bcOBOeMNL) obj2, 27));
                        WorkMgr_AkL4EL2G4 akL4EL2G4 = new WorkMgr_AkL4EL2G4(bcoboemnl, null, 20);
                        this.AAWjF6fH = 1;
                        if (ModelVideoImportPipeline.JDp16(udFZ2CUi, akL4EL2G4, this) == chvqd) {
                            break;
                        }
                    }
                } else if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
            case 1:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
                    ZAP5UFT zap5uft = new ZAP5UFT((Context) obj3, (FwjSc) obj2, Ads_z, null);
                    this.AAWjF6fH = 1;
                    if (EffectDef_kpF3wsvz.K54fJgGL(mw1GEbyG, zap5uft, this) == chvqd) {
                        break;
                    }
                } else if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
            default:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    trRDpaY trrdpay = (trRDpaY) obj3;
                    float f = Ads_z ? 1.0f : 0.8f;
                    this.AAWjF6fH = 1;
                    if (trRDpaY.ezDzCv6(trrdpay, new Float(f), (xrwK4I) obj2, null, this, 12) == chvqd) {
                        break;
                    }
                } else if (i4 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
        }
        return chvqd;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public cwid2Z(trRDpaY trrdpay, boolean Ads_z, xrwK4I xrwk4i, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = trrdpay;
        this.QVd7WzeM = Ads_z;
        this.yzolvGg = xrwk4i;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public cwid2Z(boolean Ads_z, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = Ads_z;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = bcoboemnl2;
    }
}
