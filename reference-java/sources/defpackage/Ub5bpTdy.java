package defpackage;

/* loaded from: classes.dex */
public final class Ub5bpTdy extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ TVsYRbm QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Ub5bpTdy(Object obj, String str, TVsYRbm tVsYRbm, float f, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.yzolvGg = obj;
        this.AAWjF6fH = str;
        this.QVd7WzeM = tVsYRbm;
        this.ETXmI = f;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new Ub5bpTdy((crDOFXJO) this.yzolvGg, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi, 0);
            default:
                return new Ub5bpTdy((t1) this.yzolvGg, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi, 1);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                ((Ub5bpTdy) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
            default:
                ((Ub5bpTdy) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
        }
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        float f = this.ETXmI;
        TVsYRbm tVsYRbm = this.QVd7WzeM;
        String str = this.AAWjF6fH;
        Object obj2 = this.yzolvGg;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                crDOFXJO crdofxjo = (crDOFXJO) obj2;
                String whjgU = crdofxjo.whjgU();
                DataModel_V5wTnZ v5wTnZ = crdofxjo.whjgU;
                if (EffectDef_kpF3wsvz.efpUr(whjgU, str) && (((WGVkoH) v5wTnZ.getValue()) instanceof Qr78hTiLm)) {
                    v5wTnZ.setValue(new Qr78hTiLm(tVsYRbm, f));
                    break;
                }
                break;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                t1 t1Var = (t1) obj2;
                if (EffectDef_kpF3wsvz.efpUr((String) ((DataModel_V5wTnZ) t1Var.ADIKda).getValue(), str) && (t1Var.QVd7WzeM() instanceof Qr78hTiLm)) {
                    ((DataModel_V5wTnZ) t1Var.AAWjF6fH).setValue(new Qr78hTiLm(tVsYRbm, f));
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
