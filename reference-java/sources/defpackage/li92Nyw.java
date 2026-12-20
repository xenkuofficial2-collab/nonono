package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class li92Nyw extends igZqu implements dLG4I {
    public final /* synthetic */ float LjzdkTaiR;
    public final /* synthetic */ float O6GpiiET;
    public final /* synthetic */ hykPaUvU VqSO4Lt;
    public final /* synthetic */ String qLct9R1Ik;
    public final /* synthetic */ boolean rGxYDgGQl;
    public final /* synthetic */ String rj2oTU;
    public final /* synthetic */ float v1apS;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public li92Nyw(hykPaUvU hykpauvu, String str, String str2, boolean Ads_z, float f, float f2, float f3) {
        super(1, EffectDef_VVuLd.class, "keyed", "channelValue$keyed(Lcom/angkin/keyflow/engine/PropertySource;Ljava/lang/String;Ljava/lang/String;ZFFFJ)F", 0);
        this.VqSO4Lt = hykpauvu;
        this.qLct9R1Ik = str;
        this.rj2oTU = str2;
        this.rGxYDgGQl = Ads_z;
        this.O6GpiiET = f;
        this.v1apS = f2;
        this.LjzdkTaiR = f3;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        long longValue = ((Number) obj).longValue();
        return Float.valueOf(Timeline_t78RT.ADIKda(this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, longValue));
    }
}
