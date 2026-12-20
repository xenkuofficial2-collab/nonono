package defpackage;

/* loaded from: classes.dex */
public final class wMmfDL extends IXGHJBu {
    public static final wMmfDL ezDzCv6 = new wMmfDL(0, 2, 1);

    @Override // defpackage.IXGHJBu
    public final void f6rOkeW(ZsGXTw2sM zsGXTw2sM, DyJKHc dyJKHc, yCstJF ycstjf, PoseTrack_d2cKHXQx d2ckhxqx, PvaL6uX pvaL6uX) {
        mZqYa7MrZ mzqya7mrz = (mZqYa7MrZ) zsGXTw2sM.UgSSdblux(0);
        Object UgSSdblux = zsGXTw2sM.UgSSdblux(1);
        if (UgSSdblux instanceof SAcSWdf) {
            SAcSWdf sAcSWdf = (SAcSWdf) UgSSdblux;
            ((vu2EyTO) d2ckhxqx.l844Z).ezDzCv6(sAcSWdf);
            ((Kbp5XgXS7) d2ckhxqx.pCMOplmOO).f6rOkeW(sAcSWdf);
        }
        if (ycstjf.LyrUgTu != 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Can only append a slot if not current inserting");
        }
        int i = ycstjf.ADIKda;
        int i2 = ycstjf.AAWjF6fH;
        int ezDzCv62 = ycstjf.ezDzCv6(mzqya7mrz);
        int HFMOOd6dn = ycstjf.HFMOOd6dn(ycstjf.qLct9R1Ik(ezDzCv62 + 1), ycstjf.whjgU);
        ycstjf.ADIKda = HFMOOd6dn;
        ycstjf.AAWjF6fH = HFMOOd6dn;
        ycstjf.LjzdkTaiR(1, ezDzCv62);
        if (i >= HFMOOd6dn) {
            i++;
            i2++;
        }
        ycstjf.ezDzCv6[HFMOOd6dn] = UgSSdblux;
        ycstjf.ADIKda = i;
        ycstjf.AAWjF6fH = i2;
    }
}
