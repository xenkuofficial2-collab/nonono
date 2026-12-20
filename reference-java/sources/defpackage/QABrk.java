package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class QABrk extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ long qLct9R1Ik;
    public final /* synthetic */ long rGxYDgGQl;
    public final /* synthetic */ double rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public QABrk(long j, double d, long j2, int i) {
        super(1, EffectDef_VVuLd.class, "snap", "Edit3DMiniTimeline$snap(JDJJ)J", 0);
        this.VqSO4Lt = i;
        switch (i) {
            case 1:
                this.qLct9R1Ik = j;
                this.rj2oTU = d;
                this.rGxYDgGQl = j2;
                super(1, EffectDef_VVuLd.class, "snap", "Edit3DPlayStrip$snap$26(JDJJ)J", 0);
                break;
            default:
                this.qLct9R1Ik = j;
                this.rj2oTU = d;
                this.rGxYDgGQl = j2;
                break;
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.VqSO4Lt;
        double d = this.rj2oTU;
        switch (i) {
            case 0:
                long longValue = ((Number) obj).longValue();
                long j = this.qLct9R1Ik;
                return Long.valueOf(EffectDef_p54LN8d.BeCsUfuE((long) ((ModelVideoImportPipeline.RJNeFuOXC((longValue - j) / d) * d) + j), j, this.rGxYDgGQl));
            default:
                long longValue2 = ((Number) obj).longValue();
                long j2 = this.qLct9R1Ik;
                return Long.valueOf(EffectDef_p54LN8d.BeCsUfuE((long) ((ModelVideoImportPipeline.RJNeFuOXC((longValue2 - j2) / d) * d) + j2), j2, this.rGxYDgGQl));
        }
    }
}
