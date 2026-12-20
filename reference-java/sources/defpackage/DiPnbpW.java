package defpackage;

/* loaded from: classes.dex */
public final class DiPnbpW extends IXGHJBu {
    public static final DiPnbpW ezDzCv6 = new DiPnbpW(0, 2, 1);

    @Override // defpackage.IXGHJBu
    public final void f6rOkeW(ZsGXTw2sM zsGXTw2sM, DyJKHc dyJKHc, yCstJF ycstjf, PoseTrack_d2cKHXQx d2ckhxqx, PvaL6uX pvaL6uX) {
        int i;
        enDRTPl endrtpl = (enDRTPl) zsGXTw2sM.UgSSdblux(0);
        int ezDzCv62 = ycstjf.ezDzCv6((mZqYa7MrZ) zsGXTw2sM.UgSSdblux(1));
        if (ycstjf.rGxYDgGQl >= ezDzCv62) {
            PoseTrack_ozfQRXd.ezDzCv6("Check failed");
        }
        EffectDef_ahYTF0COw.UhKhm3qDn(ycstjf, dyJKHc, ezDzCv62);
        int i2 = ycstjf.rGxYDgGQl;
        int i3 = ycstjf.v1apS;
        while (i3 >= 0 && !ycstjf.kYyJL6z(i3)) {
            i3 = ycstjf.wDcZsq(i3, ycstjf.whjgU);
        }
        int i4 = i3 + 1;
        int i5 = 0;
        while (i4 < i2) {
            if (ycstjf.O6GpiiET(i2, i4)) {
                if (ycstjf.kYyJL6z(i4)) {
                    i5 = 0;
                }
                i4++;
            } else {
                i5 += ycstjf.kYyJL6z(i4) ? 1 : ycstjf.whjgU[(ycstjf.qLct9R1Ik(i4) * 5) + 1] & 67108863;
                i4 += ycstjf.rGxYDgGQl(i4);
            }
        }
        while (true) {
            i = ycstjf.rGxYDgGQl;
            if (i >= ezDzCv62) {
                break;
            }
            if (ycstjf.O6GpiiET(ezDzCv62, i)) {
                int i6 = ycstjf.rGxYDgGQl;
                if (i6 < ycstjf.O6GpiiET && (ycstjf.whjgU[(ycstjf.qLct9R1Ik(i6) * 5) + 1] & 1073741824) != 0) {
                    dyJKHc.l844Z(ycstjf.YjE2wtb2(ycstjf.rGxYDgGQl));
                    i5 = 0;
                }
                ycstjf.nxY6Wnl();
            } else {
                i5 += ycstjf.BeCsUfuE();
            }
        }
        if (i != ezDzCv62) {
            PoseTrack_ozfQRXd.ezDzCv6("Check failed");
        }
        endrtpl.f6rOkeW = i5;
    }
}
