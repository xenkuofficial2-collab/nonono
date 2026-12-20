package defpackage;

/* loaded from: classes.dex */
public final class x6pNU2 extends IXGHJBu {
    public static final x6pNU2 ezDzCv6 = new x6pNU2(1, 0, 2);

    @Override // defpackage.IXGHJBu
    public final void f6rOkeW(ZsGXTw2sM zsGXTw2sM, DyJKHc dyJKHc, yCstJF ycstjf, PoseTrack_d2cKHXQx d2ckhxqx, PvaL6uX pvaL6uX) {
        int l844Z = zsGXTw2sM.l844Z(0);
        int i = ycstjf.v1apS;
        int HyZdy = ycstjf.HyZdy(ycstjf.qLct9R1Ik(i), ycstjf.whjgU);
        int HFMOOd6dn = ycstjf.HFMOOd6dn(ycstjf.qLct9R1Ik(i + 1), ycstjf.whjgU);
        for (int max = Math.max(HyZdy, HFMOOd6dn - l844Z); max < HFMOOd6dn; max++) {
            Object obj = ycstjf.ezDzCv6[ycstjf.pCMOplmOO(max)];
            if (obj instanceof SAcSWdf) {
                d2ckhxqx.l844Z((SAcSWdf) obj);
            } else if (obj instanceof d1j8kzvbl) {
                ((d1j8kzvbl) obj).ezDzCv6();
            }
        }
        if (l844Z <= 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Check failed");
        }
        int i2 = ycstjf.v1apS;
        int HyZdy2 = ycstjf.HyZdy(ycstjf.qLct9R1Ik(i2), ycstjf.whjgU);
        int HFMOOd6dn2 = ycstjf.HFMOOd6dn(ycstjf.qLct9R1Ik(i2 + 1), ycstjf.whjgU) - l844Z;
        if (HFMOOd6dn2 < HyZdy2) {
            PoseTrack_ozfQRXd.ezDzCv6("Check failed");
        }
        ycstjf.Nz1TwXGk(HFMOOd6dn2, l844Z, i2);
        int i3 = ycstjf.ADIKda;
        if (i3 >= HyZdy2) {
            ycstjf.ADIKda = i3 - l844Z;
        }
    }
}
