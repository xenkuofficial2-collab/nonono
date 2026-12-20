package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class zoMsT implements dLG4I {
    public final /* synthetic */ de0C1i AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ zoMsT(de0C1i de0c1i, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = de0c1i;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        de0C1i de0c1i = this.AAWjF6fH;
        switch (i) {
            case 0:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                long j = ((FLGa5) de0c1i.getValue()).f6rOkeW;
                if (!FLGa5.ul9uLJUM(j, FLGa5.yzolvGg)) {
                    GH189hEdB.IexGxNR(gH189hEdB, j, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, Token.VAR);
                    break;
                }
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                break;
            case 2:
                ((qSOxjOR2) obj).whjgU(((Number) de0c1i.getValue()).floatValue());
                break;
            default:
                GH189hEdB gH189hEdB2 = (GH189hEdB) obj;
                gH189hEdB2.getClass();
                float JYycKj = gH189hEdB2.JYycKj(1.6f);
                long j2 = ((FLGa5) de0c1i.getValue()).f6rOkeW;
                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.22f;
                long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj / 2.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L);
                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - JYycKj;
                float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) * 0.56f;
                long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
                float intBitsToFloat4 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) * 0.16f;
                GH189hEdB.u7AVZt5(gH189hEdB2, j2, floatToRawIntBits, floatToRawIntBits2, (Float.floatToRawIntBits(intBitsToFloat4) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), new rt0wCs(JYycKj, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), TimelineKeyframeEngine.ezDzCv6, 224);
                long j3 = ((FLGa5) de0c1i.getValue()).f6rOkeW;
                float intBitsToFloat5 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) * 0.3f;
                float intBitsToFloat6 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) / 2.0f;
                long floatToRawIntBits3 = (Float.floatToRawIntBits(intBitsToFloat5) << 32) | (Float.floatToRawIntBits(intBitsToFloat6) & 4294967295L);
                float intBitsToFloat7 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) * 0.7f;
                float intBitsToFloat8 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) / 2.0f;
                GH189hEdB.rGxYDgGQl(gH189hEdB2, j3, floatToRawIntBits3, (Float.floatToRawIntBits(intBitsToFloat8) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat7) << 32), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                break;
        }
        return rHta768t;
    }
}
