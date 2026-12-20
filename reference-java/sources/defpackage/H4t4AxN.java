package defpackage;

/* loaded from: classes.dex */
public final class H4t4AxN extends ml5g8EE implements GDlMcAC {
    public final /* synthetic */ jQluvKfRB AAWjF6fH;
    public /* synthetic */ long ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public H4t4AxN(jQluvKfRB jqluvkfrb, Skjdi skjdi) {
        super(3, skjdi);
        this.AAWjF6fH = jqluvkfrb;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        UI_s6jImW7A.rGxYDgGQl(obj);
        long j = this.ADIKda;
        jQluvKfRB jqluvkfrb = this.AAWjF6fH;
        jqluvkfrb.VqSO4Lt.ADIKda((jqluvkfrb.yzolvGg == m2OfPOg7.ADIKda ? Float.intBitsToFloat((int) (j & 4294967295L)) : jqluvkfrb.AAWjF6fH ? jqluvkfrb.pCMOplmOO.HFMOOd6dn() - Float.intBitsToFloat((int) (j >> 32)) : Float.intBitsToFloat((int) (j >> 32))) - jqluvkfrb.K9OlLG.HFMOOd6dn());
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        long j = ((GXIrryl0) obj2).f6rOkeW;
        H4t4AxN h4t4AxN = new H4t4AxN(this.AAWjF6fH, (Skjdi) obj3);
        h4t4AxN.ADIKda = j;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        h4t4AxN.invokeSuspend(rHta768t);
        return rHta768t;
    }
}
