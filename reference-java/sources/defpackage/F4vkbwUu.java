package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class F4vkbwUu implements dLG4I {
    public final /* synthetic */ de0C1i AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ F4vkbwUu(long j, de0C1i de0c1i) {
        this.QVd7WzeM = j;
        this.AAWjF6fH = de0c1i;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        de0C1i de0c1i = this.AAWjF6fH;
        switch (i) {
            case 0:
                GH189hEdB.IexGxNR((GH189hEdB) obj, this.QVd7WzeM, 0L, 0L, EffectDef_p54LN8d.j8bBm6Bc(((Number) de0c1i.getValue()).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f), null, Token.SWITCH);
                break;
            default:
                T77YT68 t77yt68 = (T77YT68) obj;
                t77yt68.getClass();
                t77yt68.whjgU();
                float JYycKj = t77yt68.JYycKj(2.0f);
                float JYycKj2 = t77yt68.JYycKj(5.0f);
                float qLct9R1Ik = EffectDef_SzY3wFc.qLct9R1Ik(((Number) de0c1i.getValue()).floatValue()) / 100.0f;
                IPZeZUvD1 iPZeZUvD1 = t77yt68.ADIKda;
                float intBitsToFloat = Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32)) * qLct9R1Ik;
                long j = this.QVd7WzeM;
                EffectDef_SzY3wFc.l844Z(t77yt68, j, JYycKj, JYycKj2, intBitsToFloat, 1.0f);
                EffectDef_SzY3wFc.l844Z(t77yt68, j, JYycKj, JYycKj2, Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32)), 0.55f);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ F4vkbwUu(de0C1i de0c1i, long j) {
        this.AAWjF6fH = de0c1i;
        this.QVd7WzeM = j;
    }
}
