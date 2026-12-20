package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class uQxpU7YuU extends igZqu implements dLG4I {
    public final /* synthetic */ float VqSO4Lt;
    public final /* synthetic */ float qLct9R1Ik;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public uQxpU7YuU(float f, float f2) {
        super(1, EffectDef_VVuLd.class, "sx", "EaseCurveBox$lambda$16$lambda$15$lambda$14$sx(FFF)F", 0);
        this.VqSO4Lt = f;
        this.qLct9R1Ik = f2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        return Float.valueOf((((Number) obj).floatValue() * this.qLct9R1Ik) + this.VqSO4Lt);
    }
}
