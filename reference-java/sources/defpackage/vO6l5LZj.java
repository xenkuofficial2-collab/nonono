package defpackage;

/* loaded from: classes.dex */
public final class vO6l5LZj {
    public final YsV9M UgSSdblux;
    public final float ezDzCv6;
    public final PdULjT f6rOkeW;
    public final GDlMcAC l844Z;
    public final long ul9uLJUM;
    public final GDlMcAC whjgU;

    public vO6l5LZj(PdULjT pdULjT, GDlMcAC gDlMcAC, float f, long j, GDlMcAC gDlMcAC2, YsV9M ysV9M) {
        gDlMcAC.getClass();
        gDlMcAC2.getClass();
        ysV9M.getClass();
        this.f6rOkeW = pdULjT;
        this.whjgU = gDlMcAC;
        this.ezDzCv6 = f;
        this.ul9uLJUM = j;
        this.l844Z = gDlMcAC2;
        this.UgSSdblux = ysV9M;
    }

    public final float ezDzCv6(int i) {
        float[] fArr = this.f6rOkeW.ul9uLJUM;
        return (i < 0 || i >= fArr.length) ? TimelineKeyframeEngine.ezDzCv6 : fArr[i];
    }

    public final long f6rOkeW(float f, float f2, float f3) {
        long j = ((GXIrryl0) this.whjgU.whjgU(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3))).f6rOkeW;
        if (!EffectDef_s4.vw9q9qHLp(j)) {
            return 9205357640488583168L;
        }
        return GXIrryl0.pCMOplmOO(this.ul9uLJUM, GXIrryl0.ADIKda(j, this.ezDzCv6));
    }

    public final GXIrryl0 whjgU(float f, float f2, float f3, long j) {
        GXIrryl0 gXIrryl0 = new GXIrryl0(f6rOkeW(f, f2, f3));
        GXIrryl0 gXIrryl02 = new GXIrryl0(f6rOkeW(f + 1.0f, f2, f3));
        GXIrryl0 gXIrryl03 = new GXIrryl0(f6rOkeW(f, 1.0f + f2, f3));
        long j2 = gXIrryl0.f6rOkeW;
        if (!EffectDef_s4.vw9q9qHLp(j2)) {
            return null;
        }
        long j3 = gXIrryl02.f6rOkeW;
        if (!EffectDef_s4.vw9q9qHLp(j3)) {
            return null;
        }
        long j4 = gXIrryl03.f6rOkeW;
        if (!EffectDef_s4.vw9q9qHLp(j4) || !EffectDef_s4.vw9q9qHLp(j)) {
            return null;
        }
        int i = (int) (j2 >> 32);
        float intBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j2 & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L)) - Float.intBitsToFloat(i2);
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j4 >> 32)) - Float.intBitsToFloat(i);
        float intBitsToFloat4 = (intBitsToFloat * (Float.intBitsToFloat((int) (j4 & 4294967295L)) - Float.intBitsToFloat(i2))) - (intBitsToFloat3 * intBitsToFloat2);
        if (Math.abs(intBitsToFloat4) < 1.0E-9f || Math.abs(intBitsToFloat4) > Float.MAX_VALUE) {
            return null;
        }
        float intBitsToFloat5 = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat(i);
        float intBitsToFloat6 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat(i2);
        long floatToRawIntBits = (Float.floatToRawIntBits((((r5 * intBitsToFloat5) - (intBitsToFloat3 * intBitsToFloat6)) / intBitsToFloat4) + f) << 32) | (Float.floatToRawIntBits((((intBitsToFloat * intBitsToFloat6) - (intBitsToFloat2 * intBitsToFloat5)) / intBitsToFloat4) + f2) & 4294967295L);
        GXIrryl0 gXIrryl04 = new GXIrryl0(floatToRawIntBits);
        if (EffectDef_s4.vw9q9qHLp(floatToRawIntBits)) {
            return gXIrryl04;
        }
        return null;
    }
}
