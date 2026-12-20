package defpackage;

/* loaded from: classes.dex */
public abstract class wWbCWKrR {
    public static final vMk1WY ezDzCv6;
    public static final vMk1WY f6rOkeW;
    public static final vMk1WY whjgU;

    static {
        o6297 o6297Var = new o6297(0.4f, TimelineKeyframeEngine.ezDzCv6, 0.6f, 1.0f);
        f6rOkeW = new vMk1WY(120, 0, LYqOGN.f6rOkeW);
        whjgU = new vMk1WY(150, 0, o6297Var);
        ezDzCv6 = new vMk1WY(120, 0, o6297Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0017, code lost:
    
        if ((r10 instanceof defpackage.BJYb9yTA) != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0033, code lost:
    
        if ((r9 instanceof defpackage.BJYb9yTA) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(trRDpaY trrdpay, float f, iUNvx iunvx, iUNvx iunvx2, ml5g8EE ml5g8ee) {
        vMk1WY vmk1wy;
        vMk1WY vmk1wy2 = null;
        if (iunvx2 != null) {
            boolean Ads_z = iunvx2 instanceof Vn6PGL;
            vmk1wy = f6rOkeW;
            if (!Ads_z) {
                if (!(iunvx2 instanceof AbNhK6)) {
                    if (!(iunvx2 instanceof e0TR9usRJ)) {
                    }
                }
            }
            vmk1wy2 = vmk1wy;
        } else if (iunvx != null) {
            boolean z2 = iunvx instanceof Vn6PGL;
            vmk1wy = whjgU;
            if (!z2 && !(iunvx instanceof AbNhK6)) {
                if (iunvx instanceof e0TR9usRJ) {
                    vmk1wy2 = ezDzCv6;
                }
            }
            vmk1wy2 = vmk1wy;
        }
        vMk1WY vmk1wy3 = vmk1wy2;
        cHVQD chvqd = cHVQD.ADIKda;
        if (vmk1wy3 != null) {
            Object ezDzCv62 = trRDpaY.ezDzCv6(trrdpay, new zoc2E(f), vmk1wy3, null, ml5g8ee, 12);
            if (ezDzCv62 == chvqd) {
                return ezDzCv62;
            }
        } else {
            Object l844Z = trrdpay.l844Z(ml5g8ee, new zoc2E(f));
            if (l844Z == chvqd) {
                return l844Z;
            }
        }
        return RHta768t.f6rOkeW;
    }
}
