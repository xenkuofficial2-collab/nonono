package defpackage;

/* loaded from: classes.dex */
public final class fWQrr9jAa extends IXGHJBu {
    public static final fWQrr9jAa ezDzCv6 = new fWQrr9jAa(0, 3, 1);

    @Override // defpackage.IXGHJBu
    public final void f6rOkeW(ZsGXTw2sM zsGXTw2sM, DyJKHc dyJKHc, yCstJF ycstjf, PoseTrack_d2cKHXQx d2ckhxqx, PvaL6uX pvaL6uX) {
        MediaCodec_khwFzL khwfzl;
        C5oBVE c5oBVE = (C5oBVE) zsGXTw2sM.UgSSdblux(1);
        mZqYa7MrZ mzqya7mrz = (mZqYa7MrZ) zsGXTw2sM.UgSSdblux(0);
        S34mh1JZj s34mh1JZj = (S34mh1JZj) zsGXTw2sM.UgSSdblux(2);
        yCstJF ETXmI = c5oBVE.ETXmI();
        if (pvaL6uX != null) {
            try {
                khwfzl = new MediaCodec_khwFzL(pvaL6uX, 8, ycstjf);
            } catch (Throwable th) {
                ETXmI.l844Z(false);
                throw th;
            }
        } else {
            khwfzl = null;
        }
        if (!s34mh1JZj.O6GpiiET.DVehOvVpO()) {
            PoseTrack_ozfQRXd.ezDzCv6("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        s34mh1JZj.rGxYDgGQl.NrZbcH(dyJKHc, ETXmI, d2ckhxqx, khwfzl);
        ETXmI.l844Z(true);
        ycstjf.ul9uLJUM();
        mzqya7mrz.getClass();
        ycstjf.nccOKIk2y(c5oBVE, c5oBVE.l844Z(mzqya7mrz));
        ycstjf.QVd7WzeM();
    }
}
