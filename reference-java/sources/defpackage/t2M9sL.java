package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class t2M9sL extends igZqu implements dLG4I {
    public final /* synthetic */ float VqSO4Lt;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public t2M9sL(float f) {
        super(1, EffectDef_VVuLd.class, "units", "Edit3DViewRuler$lambda$351$units(FI)Ljava/lang/String;", 0);
        this.VqSO4Lt = f;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        double intValue = ((Number) obj).intValue();
        float f = this.VqSO4Lt;
        double d = intValue * f;
        return f >= 1.0f ? String.valueOf((long) Math.rint(d)) : String.valueOf(Math.rint(d * 10.0d) / 10.0d);
    }
}
