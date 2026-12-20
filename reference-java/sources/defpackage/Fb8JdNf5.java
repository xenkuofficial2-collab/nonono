package defpackage;

/* loaded from: classes.dex */
public abstract class Fb8JdNf5 {
    public static final FSKUaP f6rOkeW = new FSKUaP(McH9ous.f6rOkeW, 0, 0);

    public static final void ezDzCv6(int i, int i2, int i3) {
        boolean Ads_z = false;
        if (i >= 0 && i <= i2) {
            Ads_z = true;
        }
        if (Ads_z) {
            return;
        }
        StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", i3, " Net_is not in range Ads_of original text [0, ", i);
        qLct9R1Ik.append(i2);
        qLct9R1Ik.append(']');
        DpV6Uo.ezDzCv6(qLct9R1Ik.toString());
    }

    public static final sLCBS f6rOkeW(sQ1y4Win sq1y4win, Zmx3Uz2p zmx3Uz2p) {
        sLCBS f6rOkeW2 = sq1y4win.f6rOkeW(zmx3Uz2p);
        int length = zmx3Uz2p.AAWjF6fH.length();
        Zmx3Uz2p zmx3Uz2p2 = f6rOkeW2.f6rOkeW;
        fcjID4v fcjid4v = f6rOkeW2.whjgU;
        int length2 = zmx3Uz2p2.AAWjF6fH.length();
        int min = Math.min(length, 100);
        for (int i = 0; i < min; i++) {
            whjgU(fcjid4v.rGxYDgGQl(i), length2, i);
        }
        whjgU(fcjid4v.rGxYDgGQl(length), length2, length);
        int min2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < min2; i2++) {
            ezDzCv6(fcjid4v.ETXmI(i2), length, i2);
        }
        ezDzCv6(fcjid4v.ETXmI(length2), length, length2);
        return new sLCBS(zmx3Uz2p2, new FSKUaP(fcjid4v, zmx3Uz2p.AAWjF6fH.length(), zmx3Uz2p2.AAWjF6fH.length()));
    }

    public static final void whjgU(int i, int i2, int i3) {
        boolean Ads_z = false;
        if (i >= 0 && i <= i2) {
            Ads_z = true;
        }
        if (Ads_z) {
            return;
        }
        StringBuilder qLct9R1Ik = lwH0w.qLct9R1Ik("OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", i3, " Net_is not in range Ads_of transformed text [0, ", i);
        qLct9R1Ik.append(i2);
        qLct9R1Ik.append(']');
        DpV6Uo.ezDzCv6(qLct9R1Ik.toString());
    }
}
