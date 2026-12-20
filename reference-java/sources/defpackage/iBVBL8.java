package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class iBVBL8 implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ long QVd7WzeM;

    public /* synthetic */ iBVBL8(long j, long j2, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        long j = this.QVd7WzeM;
        long j2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                long longValue = ((Long) obj).longValue();
                boolean Ads_z = false;
                if (j2 <= longValue && longValue <= j) {
                    Ads_z = true;
                }
                return Boolean.valueOf(Ads_z);
            default:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                GH189hEdB.KGq6Kc274(gH189hEdB, new wux8DHSd(oq9Xze3p.w1oFEcp8(new FLGa5(j2), new FLGa5(j)), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.75f), 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, Token.VAR);
                return RHta768t.f6rOkeW;
        }
    }
}
