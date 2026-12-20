package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class GzlyJNwML implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ float QVd7WzeM;

    public /* synthetic */ GzlyJNwML(float f, long j, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = f;
        this.AAWjF6fH = j;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        long j = this.AAWjF6fH;
        float f = this.QVd7WzeM;
        switch (i) {
            case 0:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                float JYycKj = gH189hEdB.JYycKj(f);
                float JYycKj2 = gH189hEdB.JYycKj(f) / 2.0f;
                long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj2) & 4294967295L) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32);
                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
                float JYycKj3 = gH189hEdB.JYycKj(f) / 2.0f;
                GH189hEdB.rGxYDgGQl(gH189hEdB, this.AAWjF6fH, floatToRawIntBits, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(JYycKj3) & 4294967295L), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                return rHta768t;
            case 1:
                ((RIs4oPKOG) obj).getClass();
                float f2 = f / 2.0f;
                return new Lk9JHt1hY((ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j & 4294967295L)) - f2) & 4294967295L) | (ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j >> 32)) - f2) << 32));
            case 2:
                ((RIs4oPKOG) obj).getClass();
                float f3 = f / 2.0f;
                return new Lk9JHt1hY((ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j & 4294967295L)) - f3) & 4294967295L) | (ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j >> 32)) - f3) << 32));
            case 3:
                GH189hEdB gH189hEdB2 = (GH189hEdB) obj;
                gH189hEdB2.getClass();
                float JYycKj4 = gH189hEdB2.JYycKj(13.0f);
                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - JYycKj4;
                if (intBitsToFloat2 > JYycKj4) {
                    float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) / 2.0f;
                    float JYycKj5 = gH189hEdB2.JYycKj(3.0f) / 2.0f;
                    float JYycKj6 = gH189hEdB2.JYycKj(16.0f) / 2.0f;
                    GH189hEdB.vw9q9qHLp(gH189hEdB2, PoseTrack_Ws70Ncn.QVd7WzeM(JYycKj4, intBitsToFloat2, JYycKj5, JYycKj6, intBitsToFloat3, 1.0f), XcKdE5p6S.O6GpiiET, TimelineKeyframeEngine.ezDzCv6, null, 60);
                    float f4 = this.QVd7WzeM;
                    OEaAD QVd7WzeM = PoseTrack_Ws70Ncn.QVd7WzeM(JYycKj4, intBitsToFloat2, JYycKj5, JYycKj6, intBitsToFloat3, f4);
                    long j2 = this.AAWjF6fH;
                    GH189hEdB.vw9q9qHLp(gH189hEdB2, QVd7WzeM, j2, TimelineKeyframeEngine.ezDzCv6, null, 60);
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(((intBitsToFloat2 - JYycKj4) * f4) + JYycKj4) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
                    float JYycKj7 = gH189hEdB2.JYycKj((7.0f * f4) + 6.0f);
                    long ezDzCv6 = FLGa5.ezDzCv6(FLGa5.whjgU, 0.45f);
                    float JYycKj8 = gH189hEdB2.JYycKj(1.5f) + JYycKj7;
                    float JYycKj9 = gH189hEdB2.JYycKj(1.0f);
                    GH189hEdB.nRQYckxJL(gH189hEdB2, ezDzCv6, JYycKj8, GXIrryl0.pCMOplmOO(floatToRawIntBits2, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(JYycKj9) & 4294967295L)), TimelineKeyframeEngine.ezDzCv6, null, 120);
                    GH189hEdB.nRQYckxJL(gH189hEdB2, FLGa5.l844Z, JYycKj7, floatToRawIntBits2, TimelineKeyframeEngine.ezDzCv6, null, 120);
                    GH189hEdB.nRQYckxJL(gH189hEdB2, j2, JYycKj7 - gH189hEdB2.JYycKj(1.0f), floatToRawIntBits2, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB2.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                }
                return rHta768t;
            case 4:
                ((RIs4oPKOG) obj).getClass();
                float f5 = f / 2.0f;
                return new Lk9JHt1hY((ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j & 4294967295L)) - f5) & 4294967295L) | (ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j >> 32)) - f5) << 32));
            default:
                ((RIs4oPKOG) obj).getClass();
                float f6 = f / 2.0f;
                return new Lk9JHt1hY((ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j & 4294967295L)) - f6) & 4294967295L) | (ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (j >> 32)) - f6) << 32));
        }
    }

    public /* synthetic */ GzlyJNwML(long j, float f, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = j;
        this.QVd7WzeM = f;
    }
}
