package defpackage;

import android.accounts.Account;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class DataModel_bu1 implements Parcelable.Creator {
    public final /* synthetic */ int f6rOkeW;

    public /* synthetic */ DataModel_bu1(int i) {
        this.f6rOkeW = i;
    }

    public static void f6rOkeW(md9Ie2lUf md9ie2luf, Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        int i2 = md9ie2luf.ADIKda;
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = md9ie2luf.AAWjF6fH;
        PoseTrack_fr1.wDcZsq(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = md9ie2luf.QVd7WzeM;
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(i4);
        PoseTrack_fr1.O6GpiiET(parcel, 4, md9ie2luf.ETXmI);
        PoseTrack_fr1.rj2oTU(parcel, 5, md9ie2luf.yzolvGg);
        PoseTrack_fr1.kYyJL6z(parcel, 6, md9ie2luf.LyrUgTu, i);
        PoseTrack_fr1.VqSO4Lt(parcel, 7, md9ie2luf.wZgCypW);
        PoseTrack_fr1.rGxYDgGQl(parcel, 8, md9ie2luf.K9OlLG, i);
        PoseTrack_fr1.kYyJL6z(parcel, 10, md9ie2luf.VqSO4Lt, i);
        PoseTrack_fr1.kYyJL6z(parcel, 11, md9ie2luf.qLct9R1Ik, i);
        boolean Ads_z = md9ie2luf.rj2oTU;
        PoseTrack_fr1.wDcZsq(parcel, 12, 4);
        parcel.writeInt(Ads_z ? 1 : 0);
        int i5 = md9ie2luf.rGxYDgGQl;
        PoseTrack_fr1.wDcZsq(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = md9ie2luf.O6GpiiET;
        PoseTrack_fr1.wDcZsq(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        PoseTrack_fr1.O6GpiiET(parcel, 15, md9ie2luf.v1apS);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Bundle bundle = null;
        int i = 0;
        switch (this.f6rOkeW) {
            case 0:
                int j8bBm6Bc = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                MLInfer_WIy18LJq[] wIy18LJqArr = null;
                Dfvufy dfvufy = null;
                while (parcel.dataPosition() < j8bBm6Bc) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        bundle = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt);
                    } else if (c == 2) {
                        wIy18LJqArr = (MLInfer_WIy18LJq[]) EffectDef_naDfNLY.LyrUgTu(parcel, readInt, MLInfer_WIy18LJq.CREATOR);
                    } else if (c == 3) {
                        i = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt);
                    } else if (c != 4) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt);
                    } else {
                        dfvufy = (Dfvufy) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt, Dfvufy.CREATOR);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc);
                ps1 ps1Var = new ps1();
                ps1Var.ADIKda = bundle;
                ps1Var.AAWjF6fH = wIy18LJqArr;
                ps1Var.QVd7WzeM = i;
                ps1Var.ETXmI = dfvufy;
                return ps1Var;
            case 1:
                int j8bBm6Bc2 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                HD8eqgbgE hD8eqgbgE = null;
                int[] iArr = null;
                int[] iArr2 = null;
                boolean Ads_z = false;
                boolean z2 = false;
                int i2 = 0;
                while (parcel.dataPosition() < j8bBm6Bc2) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 1:
                            hD8eqgbgE = (HD8eqgbgE) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt2, HD8eqgbgE.CREATOR);
                            break;
                        case 2:
                            Ads_z = EffectDef_naDfNLY.efpUr(parcel, readInt2);
                            break;
                        case 3:
                            z2 = EffectDef_naDfNLY.efpUr(parcel, readInt2);
                            break;
                        case 4:
                            int JDp16 = EffectDef_naDfNLY.JDp16(parcel, readInt2);
                            int dataPosition = parcel.dataPosition();
                            if (JDp16 != 0) {
                                int[] createIntArray = parcel.createIntArray();
                                parcel.setDataPosition(dataPosition + JDp16);
                                iArr = createIntArray;
                                break;
                            } else {
                                iArr = null;
                                break;
                            }
                        case 5:
                            i2 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt2);
                            break;
                        case 6:
                            int JDp162 = EffectDef_naDfNLY.JDp16(parcel, readInt2);
                            int dataPosition2 = parcel.dataPosition();
                            if (JDp162 != 0) {
                                int[] createIntArray2 = parcel.createIntArray();
                                parcel.setDataPosition(dataPosition2 + JDp162);
                                iArr2 = createIntArray2;
                                break;
                            } else {
                                iArr2 = null;
                                break;
                            }
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt2);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc2);
                return new Dfvufy(hD8eqgbgE, Ads_z, z2, iArr, i2, iArr2);
            case 2:
                return new DataModel_swFn9C7my(parcel);
            case 3:
                int j8bBm6Bc3 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = md9Ie2lUf.LjzdkTaiR;
                MLInfer_WIy18LJq[] wIy18LJqArr2 = md9Ie2lUf.kYyJL6z;
                MLInfer_WIy18LJq[] wIy18LJqArr3 = wIy18LJqArr2;
                String str = null;
                IBinder iBinder = null;
                Account account = null;
                String str2 = null;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                boolean z3 = false;
                int i6 = 0;
                boolean Ads_z4 = false;
                while (parcel.dataPosition() < j8bBm6Bc3) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            i3 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt3);
                            break;
                        case 2:
                            i4 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt3);
                            break;
                        case 3:
                            i5 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt3);
                            break;
                        case 4:
                            str = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                        case 5:
                            iBinder = EffectDef_naDfNLY.wG8XtF(parcel, readInt3);
                            break;
                        case 6:
                            scopeArr = (Scope[]) EffectDef_naDfNLY.LyrUgTu(parcel, readInt3, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt3);
                            break;
                        case '\Ads_b':
                            account = (Account) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt3, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt3);
                            break;
                        case '\n':
                            wIy18LJqArr2 = (MLInfer_WIy18LJq[]) EffectDef_naDfNLY.LyrUgTu(parcel, readInt3, MLInfer_WIy18LJq.CREATOR);
                            break;
                        case 11:
                            wIy18LJqArr3 = (MLInfer_WIy18LJq[]) EffectDef_naDfNLY.LyrUgTu(parcel, readInt3, MLInfer_WIy18LJq.CREATOR);
                            break;
                        case '\f':
                            z3 = EffectDef_naDfNLY.efpUr(parcel, readInt3);
                            break;
                        case '\r':
                            i6 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt3);
                            break;
                        case 14:
                            Ads_z4 = EffectDef_naDfNLY.efpUr(parcel, readInt3);
                            break;
                        case 15:
                            str2 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc3);
                return new md9Ie2lUf(i3, i4, i5, str, iBinder, scopeArr, bundle2, account, wIy18LJqArr2, wIy18LJqArr3, z3, i6, Ads_z4, str2);
            case 4:
                int j8bBm6Bc4 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                float f = 0.0f;
                String str3 = null;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                int i7 = 0;
                boolean z8 = false;
                boolean z9 = false;
                boolean z10 = false;
                while (parcel.dataPosition() < j8bBm6Bc4) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            z5 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case 3:
                            z6 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case 4:
                            str3 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case 5:
                            z7 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case 6:
                            EffectDef_naDfNLY.BeCsUfuE(parcel, readInt4, 4);
                            f = parcel.readFloat();
                            break;
                        case 7:
                            i7 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt4);
                            break;
                        case '\Ads_b':
                            z8 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case '\t':
                            z9 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case '\n':
                            z10 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt4);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc4);
                return new ov1(z5, z6, str3, z7, f, i7, z8, z9, z10);
            case 5:
                return new g02(parcel);
            case 6:
                int j8bBm6Bc5 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                long j = 0;
                long j2 = 0;
                long j3 = 0;
                Bundle bundle3 = null;
                ArrayList arrayList = null;
                String str4 = null;
                gq0 gq0Var = null;
                Location location = null;
                String str5 = null;
                Bundle bundle4 = null;
                Bundle bundle5 = null;
                ArrayList arrayList2 = null;
                String str6 = null;
                String str7 = null;
                bm bmVar = null;
                String str8 = null;
                ArrayList arrayList3 = null;
                String str9 = null;
                int Ads_i8 = 0;
                int UI_i9 = 0;
                boolean z11 = false;
                int i10 = 0;
                boolean z12 = false;
                boolean z13 = false;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (parcel.dataPosition() < j8bBm6Bc5) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            Ads_i8 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt5);
                            break;
                        case 2:
                            j = EffectDef_naDfNLY.wDcZsq(parcel, readInt5);
                            break;
                        case 3:
                            bundle3 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt5);
                            break;
                        case 4:
                            UI_i9 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt5);
                            break;
                        case 5:
                            arrayList = EffectDef_naDfNLY.yzolvGg(parcel, readInt5);
                            break;
                        case 6:
                            z11 = EffectDef_naDfNLY.efpUr(parcel, readInt5);
                            break;
                        case 7:
                            i10 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt5);
                            break;
                        case '\Ads_b':
                            z12 = EffectDef_naDfNLY.efpUr(parcel, readInt5);
                            break;
                        case '\t':
                            str4 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt5);
                            break;
                        case '\n':
                            gq0Var = (gq0) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt5, gq0.CREATOR);
                            break;
                        case 11:
                            location = (Location) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt5, Location.CREATOR);
                            break;
                        case '\f':
                            str5 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt5);
                            break;
                        case '\r':
                            bundle4 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt5);
                            break;
                        case 14:
                            bundle5 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt5);
                            break;
                        case 15:
                            arrayList2 = EffectDef_naDfNLY.yzolvGg(parcel, readInt5);
                            break;
                        case 16:
                            str6 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt5);
                            break;
                        case 17:
                            str7 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt5);
                            break;
                        case 18:
                            z13 = EffectDef_naDfNLY.efpUr(parcel, readInt5);
                            break;
                        case 19:
                            bmVar = (bm) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt5, bm.CREATOR);
                            break;
                        case 20:
                            i11 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt5);
                            break;
                        case 21:
                            str8 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt5);
                            break;
                        case 22:
                            arrayList3 = EffectDef_naDfNLY.yzolvGg(parcel, readInt5);
                            break;
                        case 23:
                            i12 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt5);
                            break;
                        case 24:
                            str9 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt5);
                            break;
                        case 25:
                            i13 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt5);
                            break;
                        case 26:
                            j2 = EffectDef_naDfNLY.wDcZsq(parcel, readInt5);
                            break;
                        case 27:
                            j3 = EffectDef_naDfNLY.wDcZsq(parcel, readInt5);
                            break;
                        case 28:
                            i14 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt5);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt5);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc5);
                return new sw1(Ads_i8, j, bundle3, UI_i9, arrayList, z11, i10, z12, str4, gq0Var, location, str5, bundle4, bundle5, arrayList2, str6, str7, z13, bmVar, i11, str8, arrayList3, i12, str9, i13, j2, j3, i14);
            case 7:
                int j8bBm6Bc6 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                long j4 = 0;
                cm cmVar = null;
                IBinder iBinder2 = null;
                IBinder iBinder3 = null;
                IBinder iBinder4 = null;
                IBinder iBinder5 = null;
                String str10 = null;
                String str11 = null;
                IBinder iBinder6 = null;
                String str12 = null;
                vQk05GH vqk05gh = null;
                String str13 = null;
                ov1 ov1Var = null;
                IBinder iBinder7 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                IBinder iBinder8 = null;
                IBinder iBinder9 = null;
                IBinder iBinder10 = null;
                boolean z14 = false;
                int i15 = 0;
                int i16 = 0;
                boolean z15 = false;
                while (parcel.dataPosition() < j8bBm6Bc6) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 2:
                            cmVar = (cm) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt6, cm.CREATOR);
                            break;
                        case 3:
                            iBinder2 = EffectDef_naDfNLY.wG8XtF(parcel, readInt6);
                            break;
                        case 4:
                            iBinder3 = EffectDef_naDfNLY.wG8XtF(parcel, readInt6);
                            break;
                        case 5:
                            iBinder4 = EffectDef_naDfNLY.wG8XtF(parcel, readInt6);
                            break;
                        case 6:
                            iBinder5 = EffectDef_naDfNLY.wG8XtF(parcel, readInt6);
                            break;
                        case 7:
                            str10 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt6);
                            break;
                        case '\Ads_b':
                            z14 = EffectDef_naDfNLY.efpUr(parcel, readInt6);
                            break;
                        case '\t':
                            str11 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt6);
                            break;
                        case '\n':
                            iBinder6 = EffectDef_naDfNLY.wG8XtF(parcel, readInt6);
                            break;
                        case 11:
                            i15 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt6);
                            break;
                        case '\r':
                            str12 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt6);
                            break;
                        case 14:
                            vqk05gh = (vQk05GH) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt6, vQk05GH.CREATOR);
                            break;
                        case 15:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt6);
                            break;
                        case 16:
                            str13 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt6);
                            break;
                        case 17:
                            ov1Var = (ov1) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt6, ov1.CREATOR);
                            break;
                        case 18:
                            iBinder7 = EffectDef_naDfNLY.wG8XtF(parcel, readInt6);
                            break;
                        case 19:
                            str14 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt6);
                            break;
                        case 24:
                            str15 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt6);
                            break;
                        case 25:
                            str16 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt6);
                            break;
                        case 26:
                            iBinder8 = EffectDef_naDfNLY.wG8XtF(parcel, readInt6);
                            break;
                        case 27:
                            iBinder9 = EffectDef_naDfNLY.wG8XtF(parcel, readInt6);
                            break;
                        case 28:
                            iBinder10 = EffectDef_naDfNLY.wG8XtF(parcel, readInt6);
                            break;
                        case 29:
                            z15 = EffectDef_naDfNLY.efpUr(parcel, readInt6);
                            break;
                        case Token.NEW /* 30 */:
                            j4 = EffectDef_naDfNLY.wDcZsq(parcel, readInt6);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc6);
                return new AdOverlayInfoParcel(cmVar, iBinder2, iBinder3, iBinder4, iBinder5, str10, z14, str11, iBinder6, i15, i16, str12, vqk05gh, str13, ov1Var, iBinder7, str14, str15, str16, iBinder8, iBinder9, iBinder10, z15, j4);
            case 8:
                return new DataModel_qz1(parcel);
            case 9:
                int j8bBm6Bc7 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str17 = null;
                c12[] c12VarArr = null;
                int i17 = 0;
                int i18 = 0;
                boolean z16 = false;
                int i19 = 0;
                int i20 = 0;
                boolean z17 = false;
                boolean z18 = false;
                boolean z19 = false;
                boolean z20 = false;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                while (parcel.dataPosition() < j8bBm6Bc7) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 2:
                            str17 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt7);
                            break;
                        case 3:
                            i17 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt7);
                            break;
                        case 4:
                            i18 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt7);
                            break;
                        case 5:
                            z16 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        case 6:
                            i19 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt7);
                            break;
                        case 7:
                            i20 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt7);
                            break;
                        case '\Ads_b':
                            c12VarArr = (c12[]) EffectDef_naDfNLY.LyrUgTu(parcel, readInt7, c12.CREATOR);
                            break;
                        case '\t':
                            z17 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        case '\n':
                            z18 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        case 11:
                            z19 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        case '\f':
                            z20 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        case '\r':
                            z21 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        case 14:
                            z22 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        case 15:
                            z23 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        case 16:
                            z24 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        case 17:
                            z25 = EffectDef_naDfNLY.efpUr(parcel, readInt7);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt7);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc7);
                return new c12(str17, i17, i18, z16, i19, i20, c12VarArr, z17, z18, z19, z20, z21, z22, z23, z24, z25);
            case 10:
                int j8bBm6Bc8 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                long j5 = 0;
                String str18 = null;
                int DataModel_i21 = 0;
                int i22 = 0;
                while (parcel.dataPosition() < j8bBm6Bc8) {
                    int readInt8 = parcel.readInt();
                    char c2 = (char) readInt8;
                    if (c2 == 1) {
                        DataModel_i21 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt8);
                    } else if (c2 == 2) {
                        i22 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt8);
                    } else if (c2 == 3) {
                        str18 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt8);
                    } else if (c2 != 4) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt8);
                    } else {
                        j5 = EffectDef_naDfNLY.wDcZsq(parcel, readInt8);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc8);
                return new c32(DataModel_i21, i22, j5, str18);
            case 11:
                int j8bBm6Bc9 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                long j6 = 0;
                String str19 = null;
                Ads_q90 q90Var = null;
                Bundle bundle6 = null;
                String str20 = null;
                String str21 = null;
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < j8bBm6Bc9) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            str19 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt9);
                            break;
                        case 2:
                            j6 = EffectDef_naDfNLY.wDcZsq(parcel, readInt9);
                            break;
                        case 3:
                            q90Var = (Ads_q90) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt9, Ads_q90.CREATOR);
                            break;
                        case 4:
                            bundle6 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt9);
                            break;
                        case 5:
                            str20 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt9);
                            break;
                        case 6:
                            str21 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt9);
                            break;
                        case 7:
                            str22 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt9);
                            break;
                        case '\Ads_b':
                            str23 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt9);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt9);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc9);
                return new k42(str19, j6, q90Var, bundle6, str20, str21, str22, str23);
            case 12:
                int j8bBm6Bc10 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                while (parcel.dataPosition() < j8bBm6Bc10) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt10);
                    } else {
                        i = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt10);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc10);
                return new k52(i);
            default:
                int j8bBm6Bc11 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str24 = null;
                int i23 = 0;
                int i24 = 0;
                boolean z26 = false;
                boolean z27 = false;
                while (parcel.dataPosition() < j8bBm6Bc11) {
                    int readInt11 = parcel.readInt();
                    char c3 = (char) readInt11;
                    if (c3 == 2) {
                        str24 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt11);
                    } else if (c3 == 3) {
                        i23 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt11);
                    } else if (c3 == 4) {
                        i24 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt11);
                    } else if (c3 == 5) {
                        z26 = EffectDef_naDfNLY.efpUr(parcel, readInt11);
                    } else if (c3 != 6) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt11);
                    } else {
                        z27 = EffectDef_naDfNLY.efpUr(parcel, readInt11);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc11);
                return new vQk05GH(str24, i23, i24, z26, z27);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f6rOkeW) {
            case 0:
                return new ps1[i];
            case 1:
                return new Dfvufy[i];
            case 2:
                return new DataModel_swFn9C7my[i];
            case 3:
                return new md9Ie2lUf[i];
            case 4:
                return new ov1[i];
            case 5:
                return new g02[i];
            case 6:
                return new sw1[i];
            case 7:
                return new AdOverlayInfoParcel[i];
            case 8:
                return new DataModel_qz1[i];
            case 9:
                return new c12[i];
            case 10:
                return new c32[i];
            case 11:
                return new k42[i];
            case 12:
                return new k52[i];
            default:
                return new vQk05GH[i];
        }
    }
}
