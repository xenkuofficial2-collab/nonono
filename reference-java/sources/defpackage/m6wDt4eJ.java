package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class m6wDt4eJ implements myIlNXjX8 {
    public final LZbDahwo4 ADIKda;

    public m6wDt4eJ(LZbDahwo4 lZbDahwo4) {
        this.ADIKda = lZbDahwo4;
    }

    @Override // defpackage.myIlNXjX8
    public final long qKXwb9(long j, long j2, int i) {
        if (i != 2 || Float.intBitsToFloat((int) (j2 >> 32)) == TimelineKeyframeEngine.ezDzCv6) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // defpackage.myIlNXjX8
    public final long udFZ2CUi(int i, long j) {
        if (i != 1) {
            return 0L;
        }
        LZbDahwo4 lZbDahwo4 = this.ADIKda;
        if (Math.abs(lZbDahwo4.ETXmI()) <= 1.0E-6d) {
            return 0L;
        }
        float ETXmI = lZbDahwo4.ETXmI() * lZbDahwo4.wZgCypW();
        float f = ((lZbDahwo4.yzolvGg().whjgU + lZbDahwo4.yzolvGg().ezDzCv6) * (-Math.signum(lZbDahwo4.ETXmI()))) + ETXmI;
        if (lZbDahwo4.ETXmI() > TimelineKeyframeEngine.ezDzCv6) {
            f = ETXmI;
            ETXmI = f;
        }
        float f2 = -lZbDahwo4.QVd7WzeM.l844Z(-EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat((int) (j >> 32)), ETXmI, f));
        float intBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    @Override // defpackage.myIlNXjX8
    public final Object wDcZsq(long j, long j2, Skjdi skjdi) {
        return new zY431XXO(zY431XXO.f6rOkeW(j2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1));
    }
}
