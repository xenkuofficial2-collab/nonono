package defpackage;

/* loaded from: classes.dex */
public final class Jyu4kvl implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ boolean ADIKda;

    public Jyu4kvl(boolean Ads_z, boolean z2) {
        this.ADIKda = Ads_z;
        this.AAWjF6fH = z2;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        GH189hEdB gH189hEdB = (GH189hEdB) obj;
        long j = ((FLGa5) obj2).f6rOkeW;
        gH189hEdB.getClass();
        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L));
        float JYycKj = gH189hEdB.JYycKj(1.5f);
        if (!this.ADIKda) {
            float f = 0.3f * intBitsToFloat;
            float f2 = intBitsToFloat2 * 0.2f;
            float f3 = intBitsToFloat2 * 0.8f;
            GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            float f4 = 0.7f * intBitsToFloat;
            GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            float f5 = intBitsToFloat * 0.5f;
            GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.LjzdkTaiR, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(0.1f * intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(intBitsToFloat2 * 0.9f) & 4294967295L), gH189hEdB.JYycKj(1.2f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        } else if (this.AAWjF6fH) {
            GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(0.15f * intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(0.18f * intBitsToFloat) << 32), (Float.floatToRawIntBits(r25) << 32) | (Float.floatToRawIntBits(0.85f * intBitsToFloat2) & 4294967295L), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(r24) << 32) | (Float.floatToRawIntBits(0.28f * intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(r24) << 32) | (Float.floatToRawIntBits(0.72f * intBitsToFloat2) & 4294967295L), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            OEaAD f6rOkeW = Z4fwu.f6rOkeW();
            float f6 = intBitsToFloat2 * 0.5f;
            f6rOkeW.AAWjF6fH(0.82f * intBitsToFloat, f6);
            float UI_f7 = intBitsToFloat * 0.3f;
            f6rOkeW.ADIKda(UI_f7, f6);
            float f8 = intBitsToFloat * 0.44f;
            f6rOkeW.AAWjF6fH(f8, intBitsToFloat2 * 0.32f);
            f6rOkeW.ADIKda(UI_f7, f6);
            f6rOkeW.ADIKda(f8, intBitsToFloat2 * 0.68f);
            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(JYycKj, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
        } else {
            float Ads_f9 = 0.82f * intBitsToFloat;
            GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(0.15f * intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(Ads_f9) << 32), (Float.floatToRawIntBits(0.85f * intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(Ads_f9) << 32), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            GH189hEdB.rGxYDgGQl(gH189hEdB, j, (Float.floatToRawIntBits(r25) << 32) | (Float.floatToRawIntBits(0.28f * intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(r25) << 32) | (Float.floatToRawIntBits(0.72f * intBitsToFloat2) & 4294967295L), JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
            float f10 = intBitsToFloat2 * 0.5f;
            f6rOkeW2.AAWjF6fH(0.18f * intBitsToFloat, f10);
            float f11 = intBitsToFloat * 0.7f;
            f6rOkeW2.ADIKda(f11, f10);
            float f12 = intBitsToFloat * 0.56f;
            f6rOkeW2.AAWjF6fH(f12, intBitsToFloat2 * 0.32f);
            f6rOkeW2.ADIKda(f11, f10);
            f6rOkeW2.ADIKda(f12, intBitsToFloat2 * 0.68f);
            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(JYycKj, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
        }
        return RHta768t.f6rOkeW;
    }
}
