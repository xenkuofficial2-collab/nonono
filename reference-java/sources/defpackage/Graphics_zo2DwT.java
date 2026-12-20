package defpackage;

import android.graphics.DashPathEffect;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public abstract class Graphics_zo2DwT {
    public static long f6rOkeW = XcKdE5p6S.LjzdkTaiR;
    public static final /* synthetic */ int whjgU = 0;

    public static final long ezDzCv6(long j, long j2) {
        float intBitsToFloat = (Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat((int) (j >> 32))) / 2.0f;
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat((int) (j & 4294967295L))) / 2.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static void f6rOkeW(GH189hEdB gH189hEdB, long j, RIs4oPKOG rIs4oPKOG, float f, boolean Ads_z) {
        gH189hEdB.getClass();
        rIs4oPKOG.getClass();
        float f2 = f >= 1.0E-4f ? f : 1.0E-4f;
        float JYycKj = rIs4oPKOG.JYycKj(1.5f) / f2;
        float JYycKj2 = rIs4oPKOG.JYycKj(1.0f) / f2;
        float JYycKj3 = rIs4oPKOG.JYycKj(5.0f) / f2;
        float JYycKj4 = rIs4oPKOG.JYycKj(8.0f) / f2;
        if (Ads_z) {
            float f3 = JYycKj * 2.0f;
            GH189hEdB.nRQYckxJL(gH189hEdB, FLGa5.ezDzCv6(FLGa5.whjgU, 0.35f), JYycKj3 + f3, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f3, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
        }
        rt0wCs rt0wcs = new rt0wCs(JYycKj, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30);
        long j2 = f6rOkeW;
        GH189hEdB.nRQYckxJL(gH189hEdB, j2, JYycKj3, j, TimelineKeyframeEngine.ezDzCv6, rt0wcs, Token.ASSIGN_MOD);
        GH189hEdB.nRQYckxJL(gH189hEdB, FLGa5.l844Z, rIs4oPKOG.JYycKj(2.0f) / f2, j, TimelineKeyframeEngine.ezDzCv6, null, 120);
        int i = (int) (j >> 32);
        float intBitsToFloat = (Float.intBitsToFloat(i) - JYycKj3) - JYycKj2;
        GH189hEdB.rGxYDgGQl(gH189hEdB, j2, (Float.floatToRawIntBits(Float.intBitsToFloat(i) - JYycKj4) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(r5)) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat(r5)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        long floatToRawIntBits = (Float.floatToRawIntBits((Float.intBitsToFloat(i) + JYycKj3) + JYycKj2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(r5)) & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat(i) + JYycKj4;
        GH189hEdB.rGxYDgGQl(gH189hEdB, j2, floatToRawIntBits, (Float.floatToRawIntBits(Float.intBitsToFloat(r5)) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat2) << 32), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat(i)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(r5) - JYycKj4) & 4294967295L);
        float intBitsToFloat3 = Float.intBitsToFloat(i);
        GH189hEdB.rGxYDgGQl(gH189hEdB, j2, floatToRawIntBits2, (Float.floatToRawIntBits((Float.intBitsToFloat(r5) - JYycKj3) - JYycKj2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        float intBitsToFloat4 = Float.intBitsToFloat(i);
        float intBitsToFloat5 = Float.intBitsToFloat((int) (j & 4294967295L)) + JYycKj3 + JYycKj2;
        GH189hEdB.rGxYDgGQl(gH189hEdB, j2, (Float.floatToRawIntBits(intBitsToFloat4) << 32) | (Float.floatToRawIntBits(intBitsToFloat5) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat(i)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(r5) + JYycKj4) & 4294967295L), JYycKj2, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
    }

    public static boolean l844Z(List list, float f, RIs4oPKOG rIs4oPKOG) {
        rIs4oPKOG.getClass();
        if (list.size() == 4) {
            float JYycKj = rIs4oPKOG.JYycKj(48.0f);
            float l844Z = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(((GXIrryl0) list.get(1)).f6rOkeW, ((GXIrryl0) list.get(0)).f6rOkeW)) * f;
            float l844Z2 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(((GXIrryl0) list.get(3)).f6rOkeW, ((GXIrryl0) list.get(0)).f6rOkeW)) * f;
            if (l844Z >= JYycKj && l844Z2 >= JYycKj) {
                return true;
            }
        }
        return false;
    }

    public static long ul9uLJUM(float f, List list) {
        float intBitsToFloat = (Float.intBitsToFloat((int) (((GXIrryl0) list.get(1)).f6rOkeW >> 32)) + Float.intBitsToFloat((int) (((GXIrryl0) list.get(0)).f6rOkeW >> 32))) / 2.0f;
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (((GXIrryl0) list.get(1)).f6rOkeW & 4294967295L)) + Float.intBitsToFloat((int) (((GXIrryl0) list.get(0)).f6rOkeW & 4294967295L))) / 2.0f;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        float intBitsToFloat3 = Float.intBitsToFloat((int) (((GXIrryl0) list.get(1)).f6rOkeW >> 32)) - Float.intBitsToFloat((int) (((GXIrryl0) list.get(0)).f6rOkeW >> 32));
        float intBitsToFloat4 = Float.intBitsToFloat((int) (((GXIrryl0) list.get(1)).f6rOkeW & 4294967295L)) - Float.intBitsToFloat((int) (((GXIrryl0) list.get(0)).f6rOkeW & 4294967295L));
        float sqrt = (float) Math.sqrt((intBitsToFloat4 * intBitsToFloat4) + (intBitsToFloat3 * intBitsToFloat3));
        if (sqrt < 0.001f) {
            float intBitsToFloat5 = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
            float intBitsToFloat6 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) - f;
            return (Float.floatToRawIntBits(intBitsToFloat6) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat5) << 32);
        }
        float f2 = intBitsToFloat4 / sqrt;
        float f3 = (-intBitsToFloat3) / sqrt;
        double d = 0.0d;
        double d2 = 0.0d;
        while (list.iterator().hasNext()) {
            d2 += Float.intBitsToFloat((int) (((GXIrryl0) r1.next()).f6rOkeW >> 32));
        }
        float f4 = ((float) d2) / 4.0f;
        while (list.iterator().hasNext()) {
            d += Float.intBitsToFloat((int) (((GXIrryl0) r0.next()).f6rOkeW & 4294967295L));
        }
        float f5 = ((float) d) / 4.0f;
        int i = (int) (floatToRawIntBits >> 32);
        float intBitsToFloat7 = (Float.intBitsToFloat(i) - f4) * f2;
        int i2 = (int) (floatToRawIntBits & 4294967295L);
        if (((Float.intBitsToFloat(i2) - f5) * f3) + intBitsToFloat7 < TimelineKeyframeEngine.ezDzCv6) {
            f2 = -f2;
            f3 = -f3;
        }
        float intBitsToFloat8 = (f2 * f) + Float.intBitsToFloat(i);
        float intBitsToFloat9 = (f3 * f) + Float.intBitsToFloat(i2);
        return (Float.floatToRawIntBits(intBitsToFloat8) << 32) | (Float.floatToRawIntBits(intBitsToFloat9) & 4294967295L);
    }

    public static void whjgU(GH189hEdB gH189hEdB, List list, long j, float f, float f2) {
        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
        f6rOkeW2.AAWjF6fH(Float.intBitsToFloat((int) (((GXIrryl0) list.get(0)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) list.get(0)).f6rOkeW & 4294967295L)));
        int size = list.size();
        for (int i = 1; i < size; i++) {
            f6rOkeW2.ADIKda(Float.intBitsToFloat((int) (((GXIrryl0) list.get(i)).f6rOkeW >> 32)), Float.intBitsToFloat((int) (((GXIrryl0) list.get(i)).f6rOkeW & 4294967295L)));
        }
        f6rOkeW2.UgSSdblux();
        GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW2, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f, TimelineKeyframeEngine.ezDzCv6, 0, 0, new Graphics_mwICN(new DashPathEffect(new float[]{f2, f2}, TimelineKeyframeEngine.ezDzCv6)), 14), 52);
    }
}
