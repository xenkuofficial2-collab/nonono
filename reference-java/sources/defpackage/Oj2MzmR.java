package defpackage;

/* loaded from: classes.dex */
public final class Oj2MzmR extends VpuE4n implements dLG4I {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ boolean yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Oj2MzmR(float f, float f2, int i, boolean Ads_z) {
        super(1);
        this.AAWjF6fH = f;
        this.QVd7WzeM = f2;
        this.ETXmI = i;
        this.yzolvGg = Ads_z;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        tkGRjv tkgrjv = EffectDef_vg0.l844Z;
        qSOxjOR2 qsoxjor2 = (qSOxjOR2) obj;
        float f6rOkeW = qsoxjor2.nccOKIk2y.f6rOkeW() * this.AAWjF6fH;
        float f6rOkeW2 = qsoxjor2.nccOKIk2y.f6rOkeW() * this.QVd7WzeM;
        qsoxjor2.UgSSdblux((f6rOkeW <= TimelineKeyframeEngine.ezDzCv6 || f6rOkeW2 <= TimelineKeyframeEngine.ezDzCv6) ? null : new bFhA4kuw(f6rOkeW, f6rOkeW2, this.ETXmI));
        qsoxjor2.qLct9R1Ik(tkgrjv);
        qsoxjor2.ul9uLJUM(this.yzolvGg);
        return RHta768t.f6rOkeW;
    }
}
