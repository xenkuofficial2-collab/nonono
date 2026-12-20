package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ZZLxom2HT extends IXGHJBu {
    public static final ZZLxom2HT ezDzCv6 = new ZZLxom2HT(1, 0, 2);

    @Override // defpackage.IXGHJBu
    public final void f6rOkeW(ZsGXTw2sM zsGXTw2sM, DyJKHc dyJKHc, yCstJF ycstjf, PoseTrack_d2cKHXQx d2ckhxqx, PvaL6uX pvaL6uX) {
        int[] iArr;
        mZqYa7MrZ mzqya7mrz;
        int ezDzCv62;
        int l844Z = zsGXTw2sM.l844Z(0);
        if (ycstjf.LyrUgTu != 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Cannot move a group while inserting");
        }
        if (l844Z < 0) {
            PoseTrack_ozfQRXd.ezDzCv6("Parameter offset Net_is out Ads_of bounds");
        }
        if (l844Z == 0) {
            return;
        }
        int i = ycstjf.rGxYDgGQl;
        int i2 = ycstjf.v1apS;
        int i3 = ycstjf.O6GpiiET;
        int i4 = i;
        while (true) {
            iArr = ycstjf.whjgU;
            if (l844Z <= 0) {
                break;
            }
            i4 += iArr[(ycstjf.qLct9R1Ik(i4) * 5) + 3];
            if (i4 > i3) {
                PoseTrack_ozfQRXd.ezDzCv6("Parameter offset Net_is out Ads_of bounds");
            }
            l844Z--;
        }
        int i5 = iArr[(ycstjf.qLct9R1Ik(i4) * 5) + 3];
        int HFMOOd6dn = ycstjf.HFMOOd6dn(ycstjf.qLct9R1Ik(ycstjf.rGxYDgGQl), ycstjf.whjgU);
        int HFMOOd6dn2 = ycstjf.HFMOOd6dn(ycstjf.qLct9R1Ik(i4), ycstjf.whjgU);
        int i6 = i4 + i5;
        int HFMOOd6dn3 = ycstjf.HFMOOd6dn(ycstjf.qLct9R1Ik(i6), ycstjf.whjgU);
        int i7 = HFMOOd6dn3 - HFMOOd6dn2;
        ycstjf.LjzdkTaiR(i7, Math.max(ycstjf.rGxYDgGQl - 1, 0));
        ycstjf.v1apS(i5);
        int[] iArr2 = ycstjf.whjgU;
        int qLct9R1Ik = ycstjf.qLct9R1Ik(i6) * 5;
        vgE25n5N.EdgpIq(ycstjf.qLct9R1Ik(i) * 5, qLct9R1Ik, (i5 * 5) + qLct9R1Ik, iArr2, iArr2);
        if (i7 > 0) {
            Object[] objArr = ycstjf.ezDzCv6;
            int pCMOplmOO = ycstjf.pCMOplmOO(HFMOOd6dn2 + i7);
            System.arraycopy(objArr, pCMOplmOO, objArr, HFMOOd6dn, ycstjf.pCMOplmOO(HFMOOd6dn3 + i7) - pCMOplmOO);
        }
        int Ads_i8 = HFMOOd6dn2 + i7;
        int UI_i9 = Ads_i8 - HFMOOd6dn;
        int i10 = ycstjf.QVd7WzeM;
        int i11 = ycstjf.ETXmI;
        int length = ycstjf.ezDzCv6.length;
        int i12 = ycstjf.yzolvGg;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int qLct9R1Ik2 = ycstjf.qLct9R1Ik(i14);
            int i15 = UI_i9;
            int[] iArr3 = iArr2;
            iArr3[(qLct9R1Ik2 * 5) + 4] = yCstJF.ADIKda(yCstJF.ADIKda(ycstjf.HFMOOd6dn(qLct9R1Ik2, iArr2) - i15, i12 < qLct9R1Ik2 ? 0 : i10, i11, length), ycstjf.QVd7WzeM, ycstjf.ETXmI, ycstjf.ezDzCv6.length);
            i14++;
            UI_i9 = i15;
            iArr2 = iArr3;
            i10 = i10;
        }
        int i16 = i6 + i5;
        int K9OlLG = ycstjf.K9OlLG();
        int f6rOkeW = KP7JerG8.f6rOkeW(ycstjf.ul9uLJUM, i6, K9OlLG);
        ArrayList arrayList = new ArrayList();
        if (f6rOkeW >= 0) {
            while (f6rOkeW < ycstjf.ul9uLJUM.size() && (ezDzCv62 = ycstjf.ezDzCv6((mzqya7mrz = (mZqYa7MrZ) ycstjf.ul9uLJUM.get(f6rOkeW)))) >= i6 && ezDzCv62 < i16) {
                arrayList.add(mzqya7mrz);
            }
        }
        int i17 = i - i6;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            mZqYa7MrZ mzqya7mrz2 = (mZqYa7MrZ) arrayList.get(i18);
            int ezDzCv63 = ycstjf.ezDzCv6(mzqya7mrz2) + i17;
            if (ezDzCv63 >= ycstjf.HFMOOd6dn) {
                mzqya7mrz2.f6rOkeW = -(K9OlLG - ezDzCv63);
            } else {
                mzqya7mrz2.f6rOkeW = ezDzCv63;
            }
            ycstjf.ul9uLJUM.add(KP7JerG8.f6rOkeW(ycstjf.ul9uLJUM, ezDzCv63, K9OlLG), mzqya7mrz2);
        }
        if (ycstjf.j8bBm6Bc(i6, i5)) {
            PoseTrack_ozfQRXd.ezDzCv6("Unexpectedly removed anchors");
        }
        ycstjf.yzolvGg(i2, ycstjf.O6GpiiET, i);
        if (i7 > 0) {
            ycstjf.Nz1TwXGk(Ads_i8, i7, i6 - 1);
        }
    }
}
