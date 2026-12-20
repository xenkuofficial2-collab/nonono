package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class xKqNcnslk implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ de0C1i QVd7WzeM;

    public /* synthetic */ xKqNcnslk(int i, de0C1i de0c1i, float f) {
        this.AAWjF6fH = i;
        this.QVd7WzeM = de0c1i;
        this.ETXmI = f;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        float f = this.ETXmI;
        de0C1i de0c1i = this.QVd7WzeM;
        int i2 = this.AAWjF6fH;
        qSOxjOR2 qsoxjor2 = (qSOxjOR2) obj;
        qsoxjor2.getClass();
        switch (i) {
            case 0:
                float pow = 1.0f - (1.0f - ((float) Math.pow(1.0f - EffectDef_p54LN8d.j8bBm6Bc(H6OWkXZ5h.YjE2wtb2(i2, 60.0f, (((Number) de0c1i.getValue()).floatValue() * 3200.0f) - 250.0f, 600.0f), TimelineKeyframeEngine.ezDzCv6, 1.0f), 3.0d)));
                qsoxjor2.YjE2wtb2(f * pow);
                qsoxjor2.whjgU(1.0f - pow);
                break;
            default:
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((((((i2 + 0.5f) / 4.0f) * 100.0f) - EffectDef_SzY3wFc.qLct9R1Ik(((Number) de0c1i.getValue()).floatValue())) / 25.0f) + 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                qsoxjor2.YjE2wtb2(f * j8bBm6Bc);
                qsoxjor2.whjgU(1.0f - j8bBm6Bc);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ xKqNcnslk(de0C1i de0c1i, int i, float f) {
        this.QVd7WzeM = de0c1i;
        this.AAWjF6fH = i;
        this.ETXmI = f;
    }
}
