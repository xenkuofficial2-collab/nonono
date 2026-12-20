package defpackage;

/* loaded from: classes.dex */
public final class YWKho extends wDQQLPb {
    public final GLRender_N2FX9 UgSSdblux;
    public final trRDpaY l844Z;
    public final umLoksz ul9uLJUM;

    public YWKho(boolean Ads_z, umLoksz umloksz, trRDpaY trrdpay, GLRender_N2FX9 n2fx9) {
        super(Ads_z);
        this.ul9uLJUM = umloksz;
        this.l844Z = trrdpay;
        this.UgSSdblux = n2fx9;
    }

    @Override // defpackage.wDQQLPb
    public final void ezDzCv6(eVkqRTI evkqrti) {
        EffectDef_kpF3wsvz.udFZ2CUi(this.ul9uLJUM, null, null, new uDIdQEC(this, evkqrti, null, 0), 3);
    }

    @Override // defpackage.wDQQLPb
    public final void f6rOkeW() {
        EffectDef_kpF3wsvz.udFZ2CUi(this.ul9uLJUM, null, null, new WorkMgr_EZX81a(this, (Skjdi) null, 13), 3);
    }

    @Override // defpackage.wDQQLPb
    public final void ul9uLJUM(eVkqRTI evkqrti) {
        EffectDef_kpF3wsvz.udFZ2CUi(this.ul9uLJUM, null, null, new uDIdQEC(this, evkqrti, null, 1), 3);
    }

    @Override // defpackage.wDQQLPb
    public final void whjgU() {
        this.UgSSdblux.f6rOkeW();
    }
}
