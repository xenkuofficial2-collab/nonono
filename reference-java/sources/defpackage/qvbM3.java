package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class qvbM3 extends igZqu implements dLG4I {
    public final /* synthetic */ Model3D_eCfmV O6GpiiET;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ boolean qLct9R1Ik;
    public final /* synthetic */ dLG4I rGxYDgGQl;
    public final /* synthetic */ OSGXH0Fd6 rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public qvbM3(boolean Ads_z, OSGXH0Fd6 oSGXH0Fd6, dLG4I dlg4i, Model3D_eCfmV ecfmv, int i) {
        super(1, EffectDef_VVuLd.class, "edit", "Edit3DMorphPanel$edit(ZLcom/angkin/keyflow/model3d/ModelMorphTarget;Lkotlin/jvm/functions/Function1;Lcom/angkin/keyflow/model3d/Edit3DSession;F)V", 0);
        this.VqSO4Lt = i;
        switch (i) {
            case 1:
                this.qLct9R1Ik = Ads_z;
                this.rj2oTU = oSGXH0Fd6;
                this.rGxYDgGQl = dlg4i;
                this.O6GpiiET = ecfmv;
                super(1, EffectDef_VVuLd.class, "edit", "Edit3DMorphPanel$edit(ZLcom/angkin/keyflow/model3d/ModelMorphTarget;Lkotlin/jvm/functions/Function1;Lcom/angkin/keyflow/model3d/Edit3DSession;F)V", 0);
                break;
            default:
                this.qLct9R1Ik = Ads_z;
                this.rj2oTU = oSGXH0Fd6;
                this.rGxYDgGQl = dlg4i;
                this.O6GpiiET = ecfmv;
                break;
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.VqSO4Lt;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Model3D_eCfmV ecfmv = this.O6GpiiET;
        dLG4I dlg4i = this.rGxYDgGQl;
        OSGXH0Fd6 oSGXH0Fd6 = this.rj2oTU;
        boolean Ads_z = this.qLct9R1Ik;
        switch (i) {
            case 0:
                EffectDef_vg0.LyrUgTu(Ads_z, oSGXH0Fd6, dlg4i, ecfmv, ((Number) obj).floatValue());
                break;
            default:
                EffectDef_vg0.LyrUgTu(Ads_z, oSGXH0Fd6, dlg4i, ecfmv, ((Number) obj).floatValue());
                break;
        }
        return rHta768t;
    }
}
