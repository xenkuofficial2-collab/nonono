package defpackage;

/* loaded from: classes.dex */
public final class JM5uakhwQ extends HjC7Qbc8R {
    public final float[] HFMOOd6dn;
    public final w6CpRf UgSSdblux;
    public final w6CpRf l844Z;

    public JM5uakhwQ(w6CpRf w6cprf, w6CpRf w6cprf2) {
        super(w6cprf2, w6cprf, w6cprf2, null);
        float[] JDp16;
        this.l844Z = w6cprf;
        this.UgSSdblux = w6cprf2;
        float[] fArr = (float[]) UI_UCRH6ME.yzolvGg.AAWjF6fH;
        uWihpkBN uwihpkbn = w6cprf.ul9uLJUM;
        float[] fArr2 = w6cprf.ADIKda;
        uWihpkBN uwihpkbn2 = w6cprf2.ul9uLJUM;
        float[] fArr3 = w6cprf2.AAWjF6fH;
        if (EffectDef_P7QN3tBz.wZgCypW(uwihpkbn, uwihpkbn2)) {
            JDp16 = EffectDef_P7QN3tBz.JDp16(fArr3, fArr2);
        } else {
            float[] f6rOkeW = uwihpkbn.f6rOkeW();
            float[] f6rOkeW2 = uwihpkbn2.f6rOkeW();
            uWihpkBN uwihpkbn3 = EffectDef_r20.ul9uLJUM;
            JDp16 = EffectDef_P7QN3tBz.JDp16(EffectDef_P7QN3tBz.wZgCypW(uwihpkbn2, uwihpkbn3) ? fArr3 : EffectDef_P7QN3tBz.wG8XtF(EffectDef_P7QN3tBz.JDp16(EffectDef_P7QN3tBz.LyrUgTu(fArr, f6rOkeW2, new float[]{0.964212f, 1.0f, 0.825188f}), w6cprf2.ADIKda)), EffectDef_P7QN3tBz.wZgCypW(uwihpkbn, uwihpkbn3) ? fArr2 : EffectDef_P7QN3tBz.JDp16(EffectDef_P7QN3tBz.LyrUgTu(fArr, f6rOkeW, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.HFMOOd6dn = JDp16;
    }

    @Override // defpackage.HjC7Qbc8R
    public final long f6rOkeW(long j) {
        float ADIKda = FLGa5.ADIKda(j);
        float pCMOplmOO = FLGa5.pCMOplmOO(j);
        float UgSSdblux = FLGa5.UgSSdblux(j);
        float l844Z = FLGa5.l844Z(j);
        ZehwG zehwG = this.l844Z.K9OlLG;
        float l844Z2 = (float) zehwG.l844Z(ADIKda);
        float l844Z3 = (float) zehwG.l844Z(pCMOplmOO);
        float l844Z4 = (float) zehwG.l844Z(UgSSdblux);
        float[] fArr = this.HFMOOd6dn;
        float f = (fArr[6] * l844Z4) + (fArr[3] * l844Z3) + (fArr[0] * l844Z2);
        float f2 = (fArr[7] * l844Z4) + (fArr[4] * l844Z3) + (fArr[1] * l844Z2);
        float f3 = (fArr[8] * l844Z4) + (fArr[5] * l844Z3) + (fArr[2] * l844Z2);
        w6CpRf w6cprf = this.UgSSdblux;
        float l844Z5 = (float) w6cprf.yzolvGg.l844Z(f);
        ZehwG zehwG2 = w6cprf.yzolvGg;
        return Timeline_an1.f6rOkeW(l844Z5, (float) zehwG2.l844Z(f2), (float) zehwG2.l844Z(f3), l844Z, w6cprf);
    }
}
