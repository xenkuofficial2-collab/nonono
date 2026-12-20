package defpackage;

import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class UI_PxYfQ extends igZqu implements OeH2scV0n {
    public final /* synthetic */ int VqSO4Lt;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_PxYfQ(int i, Object obj, Class cls, String str, String str2, int i2, int i3, int i4) {
        super(i, obj, cls, str, str2, i2, i3);
        this.VqSO4Lt = i4;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i;
        wCoRN wcorn;
        boolean VyNX2;
        int i2 = this.VqSO4Lt;
        int i3 = 13;
        int i4 = 2;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj = this.AAWjF6fH;
        switch (i2) {
            case 0:
                View view = (View) obj;
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 30) {
                    UI_uVWYXEyMv.HFMOOd6dn(view);
                }
                if (i5 >= 29 && (r1 = UI_AbvFo.f6rOkeW(view)) != null) {
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                ((EAtHAUGGw) obj).whjgU();
                break;
            case 3:
                ((tVNqZI) obj).f6rOkeW();
                break;
            case 4:
                ((tVNqZI) obj).f6rOkeW();
                break;
            case 5:
                ((wipCQj) obj).HFMOOd6dn(true, new Graphics_Gae5Nh5(i3));
                break;
            case 6:
                ((wipCQj) obj).HFMOOd6dn(true, new Graphics_Gae5Nh5(15));
                break;
            case 7:
                ((wipCQj) obj).HFMOOd6dn(false, new Graphics_Gae5Nh5(16));
                break;
            case 8:
                ((wipCQj) obj).HFMOOd6dn(false, new Graphics_Gae5Nh5(14));
                break;
            case 9:
                ((wipCQj) obj).whjgU();
                break;
            case 10:
                ((wipCQj) obj).HFMOOd6dn(true, new Graphics_Gae5Nh5(i3));
                break;
            case 11:
                OCoEC5iW oCoEC5iW = (OCoEC5iW) obj;
                Kbp5XgXS7 kbp5XgXS7 = oCoEC5iW.ezDzCv6;
                Kbp5XgXS7 kbp5XgXS72 = oCoEC5iW.ul9uLJUM;
                PoseTrack_tDRM0D tdrm0d = oCoEC5iW.f6rOkeW;
                WQHbpS wQHbpS = tdrm0d.pCMOplmOO;
                EuNWYEeI euNWYEeI = EuNWYEeI.ETXmI;
                int i6 = 8;
                if (wQHbpS == null) {
                    Object[] objArr = kbp5XgXS72.whjgU;
                    long[] jArr = kbp5XgXS72.f6rOkeW;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j = jArr[i7];
                            Object[] objArr2 = objArr;
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int Ads_i8 = 8 - ((~(i7 - length)) >>> 31);
                                for (int UI_i9 = 0; UI_i9 < Ads_i8; UI_i9++) {
                                    if ((j & 255) < 128) {
                                        ((iYghCe) objArr2[(i7 << 3) + UI_i9]).Nz1TwXGk(euNWYEeI);
                                    }
                                    j >>= 8;
                                }
                                if (Ads_i8 != 8) {
                                }
                            }
                            if (i7 != length) {
                                i7++;
                                objArr = objArr2;
                            }
                        }
                    }
                } else if (wQHbpS.v1apS) {
                    if (kbp5XgXS7.ezDzCv6(wQHbpS)) {
                        wQHbpS.GzHHoVv();
                    }
                    EuNWYEeI MknLd6D = wQHbpS.MknLd6D();
                    if (!wQHbpS.ADIKda.v1apS) {
                        C7CkTP.whjgU("visitAncestors called on an unattached node");
                    }
                    WPeoRG wPeoRG = wQHbpS.ADIKda;
                    MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(wQHbpS);
                    int i10 = 0;
                    while (tGbU5au != null) {
                        if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 5120) != 0) {
                            while (wPeoRG != null) {
                                int i11 = wPeoRG.QVd7WzeM;
                                if ((i11 & 5120) != 0) {
                                    if ((i11 & 1024) != 0) {
                                        i10++;
                                    }
                                    if ((wPeoRG instanceof iYghCe) && kbp5XgXS72.ezDzCv6(wPeoRG)) {
                                        if (i10 <= 1) {
                                            ((iYghCe) wPeoRG).Nz1TwXGk(MknLd6D);
                                        } else {
                                            ((iYghCe) wPeoRG).Nz1TwXGk(EuNWYEeI.AAWjF6fH);
                                        }
                                        kbp5XgXS72.ETXmI(wPeoRG);
                                    }
                                }
                                wPeoRG = wPeoRG.yzolvGg;
                            }
                        }
                        tGbU5au = tGbU5au.O6GpiiET();
                        wPeoRG = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
                    }
                    Object[] objArr3 = kbp5XgXS72.whjgU;
                    long[] jArr2 = kbp5XgXS72.f6rOkeW;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i12 = 0;
                        while (true) {
                            long j2 = jArr2[i12];
                            int i13 = i6;
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i14 = 8 - ((~(i12 - length2)) >>> 31);
                                int i15 = 0;
                                while (i15 < i14) {
                                    if ((j2 & 255) < 128) {
                                        i = i13;
                                        ((iYghCe) objArr3[(i12 << 3) + i15]).Nz1TwXGk(euNWYEeI);
                                    } else {
                                        i = i13;
                                    }
                                    j2 >>= i;
                                    i15++;
                                    i13 = i;
                                }
                                if (i14 != i13) {
                                }
                            }
                            if (i12 != length2) {
                                i12++;
                                i6 = i13;
                            }
                        }
                    }
                }
                if (tdrm0d.pCMOplmOO == null || tdrm0d.ezDzCv6.MknLd6D() == euNWYEeI) {
                    tdrm0d.ul9uLJUM();
                }
                kbp5XgXS7.whjgU();
                kbp5XgXS72.whjgU();
                oCoEC5iW.l844Z = false;
                break;
            case 12:
                VyNX2 = ((PoseTrack_kuJfbbBj) obj).wDcZsq.VyNX2(7);
                break;
            case 13:
                V7NJtcpjE v7NJtcpjE = (V7NJtcpjE) obj;
                v7NJtcpjE.f6rOkeW.ADIKda(1.0f);
                v7NJtcpjE.l844Z(0L);
                break;
            case 14:
                ((HSF4q) obj).getClass();
                break;
            case 15:
                ((z76AP) obj).ul9uLJUM();
                break;
            default:
                ((z76AP) obj).ul9uLJUM();
                break;
        }
        return rHta768t;
    }
}
