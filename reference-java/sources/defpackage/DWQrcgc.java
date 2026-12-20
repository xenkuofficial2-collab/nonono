package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class DWQrcgc extends igZqu implements dLG4I {
    public final /* synthetic */ float O6GpiiET;
    public final /* synthetic */ float VqSO4Lt;
    public final /* synthetic */ long qLct9R1Ik;
    public final /* synthetic */ float rGxYDgGQl;
    public final /* synthetic */ float rj2oTU;
    public final /* synthetic */ float v1apS;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public DWQrcgc(float f, long j, float f2, float f3, float f4, float f5) {
        super(1, EffectDef_VVuLd.class, "toComp", "SceneLightGizmo_pidDk9o$lambda$27$toComp(FJFFFFJ)Lcom/angkin/keyflow/model3d/SceneLightProjection$Point;", 0);
        this.VqSO4Lt = f;
        this.qLct9R1Ik = j;
        this.rj2oTU = f2;
        this.rGxYDgGQl = f3;
        this.O6GpiiET = f4;
        this.v1apS = f5;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        long j = ((GXIrryl0) obj).f6rOkeW;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - (this.VqSO4Lt / 2.0f);
        long j2 = this.qLct9R1Ik;
        float intBitsToFloat2 = intBitsToFloat - Float.intBitsToFloat((int) (j2 >> 32));
        float f = this.rj2oTU;
        return new VjcHj((this.rGxYDgGQl / 2.0f) + (intBitsToFloat2 / f), (this.v1apS / 2.0f) + (((Float.intBitsToFloat((int) (j & 4294967295L)) - (this.O6GpiiET / 2.0f)) - Float.intBitsToFloat((int) (j2 & 4294967295L))) / f));
    }
}
