package defpackage;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class DataModel_YDlohaoX implements Parcelable.Creator {
    public final /* synthetic */ int f6rOkeW;

    public /* synthetic */ DataModel_YDlohaoX(int i) {
        this.f6rOkeW = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        boolean Ads_z = false;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        Intent intent = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        Account account = null;
        NmSZyOoG nmSZyOoG = null;
        ArrayList arrayList = null;
        switch (this.f6rOkeW) {
            case 0:
                return new DataModel_s9gho(parcel);
            case 1:
                return new DataModel_WzlDGD5(parcel.readInt());
            case 2:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new DataModel_dJDuY7((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 3:
                UI_tXSWUx txswux = new UI_tXSWUx(parcel);
                txswux.ADIKda = parcel.readInt();
                return txswux;
            case 4:
                return new ParcelImpl(parcel);
            case 5:
                return new DataModel_j7erPF(parcel.readFloat());
            case 6:
                return new DataModel_rDGEZzxE(parcel.readInt());
            case 7:
                return new DataModel_cC6426(parcel.readLong());
            case 8:
                int j8bBm6Bc = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                while (true) {
                    ArrayList arrayList2 = null;
                    while (parcel.dataPosition() < j8bBm6Bc) {
                        int readInt = parcel.readInt();
                        char c = (char) readInt;
                        if (c == 1) {
                            i = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt);
                        } else if (c != 2) {
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt);
                        } else {
                            Parcelable.Creator<FGGPMDV> creator = FGGPMDV.CREATOR;
                            int JDp16 = EffectDef_naDfNLY.JDp16(parcel, readInt);
                            int dataPosition = parcel.dataPosition();
                            if (JDp16 == 0) {
                                break;
                            }
                            arrayList2 = parcel.createTypedArrayList(creator);
                            parcel.setDataPosition(dataPosition + JDp16);
                        }
                    }
                    EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc);
                    return new jyf5W(arrayList2, i);
                    break;
                }
            case 9:
                int j8bBm6Bc2 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < j8bBm6Bc2) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 1) {
                        i5 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt2);
                    } else if (c2 == 2) {
                        i6 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt2);
                    } else if (c2 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt2);
                    } else {
                        intent = (Intent) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt2, Intent.CREATOR);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc2);
                return new qv7M7p4p4(i5, i6, intent);
            case 10:
                int j8bBm6Bc3 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                long j = 0;
                int i7 = 0;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                String str9 = null;
                Uri uri = null;
                String str10 = null;
                String str11 = null;
                ArrayList arrayList3 = null;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < j8bBm6Bc3) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            i7 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt3);
                            break;
                        case 2:
                            str6 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                        case 3:
                            str7 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                        case 4:
                            str8 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                        case 5:
                            str9 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                        case 6:
                            uri = (Uri) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt3, Uri.CREATOR);
                            break;
                        case 7:
                            str10 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                        case '\Ads_b':
                            j = EffectDef_naDfNLY.wDcZsq(parcel, readInt3);
                            break;
                        case '\t':
                            str11 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                        case '\n':
                            Parcelable.Creator<Scope> creator2 = Scope.CREATOR;
                            int JDp162 = EffectDef_naDfNLY.JDp16(parcel, readInt3);
                            int dataPosition2 = parcel.dataPosition();
                            if (JDp162 != 0) {
                                ArrayList createTypedArrayList = parcel.createTypedArrayList(creator2);
                                parcel.setDataPosition(dataPosition2 + JDp162);
                                arrayList3 = createTypedArrayList;
                                break;
                            } else {
                                arrayList3 = null;
                                break;
                            }
                        case 11:
                            str12 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                        case '\f':
                            str13 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt3);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt3);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc3);
                return new GoogleSignInAccount(i7, str6, str7, str8, str9, uri, str10, j, str11, arrayList3, str12, str13);
            case 11:
                int j8bBm6Bc4 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str14 = null;
                while (parcel.dataPosition() < j8bBm6Bc4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        arrayList = EffectDef_naDfNLY.yzolvGg(parcel, readInt4);
                    } else if (c3 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt4);
                    } else {
                        str14 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc4);
                return new oE7MQhIS(str14, arrayList);
            case 12:
                int j8bBm6Bc5 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                MpMHw1J mpMHw1J = null;
                while (parcel.dataPosition() < j8bBm6Bc5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 1) {
                        i4 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt5);
                    } else if (c4 == 2) {
                        nmSZyOoG = (NmSZyOoG) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt5, NmSZyOoG.CREATOR);
                    } else if (c4 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt5);
                    } else {
                        mpMHw1J = (MpMHw1J) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt5, MpMHw1J.CREATOR);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc5);
                return new rxQUJ6e7(i4, nmSZyOoG, mpMHw1J);
            case 13:
                int j8bBm6Bc6 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int Ads_i8 = -1;
                long j2 = 0;
                long j3 = 0;
                int UI_i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < j8bBm6Bc6) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            UI_i9 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt6);
                            break;
                        case 2:
                            i10 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt6);
                            break;
                        case 3:
                            i11 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt6);
                            break;
                        case 4:
                            j2 = EffectDef_naDfNLY.wDcZsq(parcel, readInt6);
                            break;
                        case 5:
                            j3 = EffectDef_naDfNLY.wDcZsq(parcel, readInt6);
                            break;
                        case 6:
                            str15 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt6);
                            break;
                        case 7:
                            str16 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt6);
                            break;
                        case '\Ads_b':
                            i12 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt6);
                            break;
                        case '\t':
                            Ads_i8 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt6);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt6);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc6);
                return new FGGPMDV(UI_i9, i10, i11, j2, j3, str15, str16, i12, Ads_i8);
            case 14:
                int j8bBm6Bc7 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i13 = 0;
                GoogleSignInAccount googleSignInAccount = null;
                while (parcel.dataPosition() < j8bBm6Bc7) {
                    int readInt7 = parcel.readInt();
                    char c5 = (char) readInt7;
                    if (c5 == 1) {
                        i3 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt7);
                    } else if (c5 == 2) {
                        account = (Account) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt7, Account.CREATOR);
                    } else if (c5 == 3) {
                        i13 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt7);
                    } else if (c5 != 4) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt7);
                    } else {
                        googleSignInAccount = (GoogleSignInAccount) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt7, GoogleSignInAccount.CREATOR);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc7);
                return new ovLyBZm(i3, account, i13, googleSignInAccount);
            case 15:
                int j8bBm6Bc8 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i14 = 0;
                boolean z3 = false;
                boolean Ads_z4 = false;
                IBinder iBinder = null;
                NmSZyOoG nmSZyOoG2 = null;
                while (parcel.dataPosition() < j8bBm6Bc8) {
                    int readInt8 = parcel.readInt();
                    char UI_c6 = (char) readInt8;
                    if (UI_c6 == 1) {
                        i14 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt8);
                    } else if (UI_c6 == 2) {
                        iBinder = EffectDef_naDfNLY.wG8XtF(parcel, readInt8);
                    } else if (UI_c6 == 3) {
                        nmSZyOoG2 = (NmSZyOoG) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt8, NmSZyOoG.CREATOR);
                    } else if (UI_c6 == 4) {
                        z3 = EffectDef_naDfNLY.efpUr(parcel, readInt8);
                    } else if (UI_c6 != 5) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt8);
                    } else {
                        Ads_z4 = EffectDef_naDfNLY.efpUr(parcel, readInt8);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc8);
                return new MpMHw1J(i14, iBinder, nmSZyOoG2, z3, Ads_z4);
            case 16:
                int j8bBm6Bc9 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i15 = 0;
                int i16 = 0;
                PendingIntent pendingIntent = null;
                String str17 = null;
                Integer num = null;
                while (parcel.dataPosition() < j8bBm6Bc9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        i15 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt9);
                    } else if (c7 == 2) {
                        i16 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt9);
                    } else if (c7 == 3) {
                        pendingIntent = (PendingIntent) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt9, PendingIntent.CREATOR);
                    } else if (c7 == 4) {
                        str17 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt9);
                    } else if (c7 != 5) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt9);
                    } else {
                        int JDp163 = EffectDef_naDfNLY.JDp16(parcel, readInt9);
                        if (JDp163 == 0) {
                            num = null;
                        } else {
                            if (JDp163 != 4) {
                                String hexString = Integer.toHexString(JDp163);
                                int length = String.valueOf(4).length();
                                StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(JDp163).length() + 4 + 1);
                                sb.append("Expected size 4 got ");
                                sb.append(JDp163);
                                sb.append(" (0x");
                                sb.append(hexString);
                                sb.append(")");
                                throw new FVZOGnye(sb.toString(), parcel);
                            }
                            num = Integer.valueOf(parcel.readInt());
                        }
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc9);
                return new NmSZyOoG(i15, i16, pendingIntent, str17, num);
            case 17:
                int j8bBm6Bc10 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                boolean z5 = false;
                boolean z6 = false;
                while (parcel.dataPosition() < j8bBm6Bc10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 1) {
                        i17 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt10);
                    } else if (c8 == 2) {
                        z5 = EffectDef_naDfNLY.efpUr(parcel, readInt10);
                    } else if (c8 == 3) {
                        z6 = EffectDef_naDfNLY.efpUr(parcel, readInt10);
                    } else if (c8 == 4) {
                        i18 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt10);
                    } else if (c8 != 5) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt10);
                    } else {
                        i19 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt10);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc10);
                return new HD8eqgbgE(i17, i18, i19, z5, z6);
            case 18:
                int j8bBm6Bc11 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                long j4 = -1;
                int i20 = 0;
                boolean z7 = false;
                String str18 = null;
                while (parcel.dataPosition() < j8bBm6Bc11) {
                    int readInt11 = parcel.readInt();
                    char Ads_c9 = (char) readInt11;
                    if (Ads_c9 == 1) {
                        str18 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt11);
                    } else if (Ads_c9 == 2) {
                        i20 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt11);
                    } else if (Ads_c9 == 3) {
                        j4 = EffectDef_naDfNLY.wDcZsq(parcel, readInt11);
                    } else if (Ads_c9 != 4) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt11);
                    } else {
                        z7 = EffectDef_naDfNLY.efpUr(parcel, readInt11);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc11);
                return new MLInfer_WIy18LJq(str18, i20, j4, z7);
            case 19:
                int j8bBm6Bc12 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                while (parcel.dataPosition() < j8bBm6Bc12) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt12);
                    } else {
                        z2 = EffectDef_naDfNLY.efpUr(parcel, readInt12);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc12);
                return new YRRQLZ(z2);
            case 20:
                int j8bBm6Bc13 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < j8bBm6Bc13) {
                    int readInt13 = parcel.readInt();
                    char Ads_c10 = (char) readInt13;
                    if (Ads_c10 == 1) {
                        str5 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt13);
                    } else if (Ads_c10 == 2) {
                        str19 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt13);
                    } else if (Ads_c10 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt13);
                    } else {
                        str20 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt13);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc13);
                return new yKA2A(str5, str19, str20);
            case 21:
                int j8bBm6Bc14 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                boolean z8 = false;
                String str21 = null;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                Intent intent2 = null;
                IBinder iBinder2 = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < j8bBm6Bc14) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 2:
                            str21 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt14);
                            break;
                        case 3:
                            str22 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt14);
                            break;
                        case 4:
                            str23 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt14);
                            break;
                        case 5:
                            str24 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt14);
                            break;
                        case 6:
                            str25 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt14);
                            break;
                        case 7:
                            str26 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt14);
                            break;
                        case '\Ads_b':
                            str27 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt14);
                            break;
                        case '\t':
                            intent2 = (Intent) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt14, Intent.CREATOR);
                            break;
                        case '\n':
                            iBinder2 = EffectDef_naDfNLY.wG8XtF(parcel, readInt14);
                            break;
                        case 11:
                            z8 = EffectDef_naDfNLY.efpUr(parcel, readInt14);
                            break;
                        case '\f':
                            bundle = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt14);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt14);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc14);
                return new cm(str21, str22, str23, str24, str25, str26, str27, intent2, iBinder2, z8, bundle);
            case 22:
                int j8bBm6Bc15 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                while (parcel.dataPosition() < j8bBm6Bc15) {
                    int readInt15 = parcel.readInt();
                    char UI_c11 = (char) readInt15;
                    if (UI_c11 == 1) {
                        str4 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt15);
                    } else if (UI_c11 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt15);
                    } else {
                        i2 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt15);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc15);
                return new b5(str4, i2);
            case 23:
                int j8bBm6Bc16 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                long j5 = 0;
                boolean z9 = false;
                boolean z10 = false;
                boolean z11 = false;
                ParcelFileDescriptor parcelFileDescriptor = null;
                while (parcel.dataPosition() < j8bBm6Bc16) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        parcelFileDescriptor = (ParcelFileDescriptor) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt16, ParcelFileDescriptor.CREATOR);
                    } else if (c12 == 3) {
                        z9 = EffectDef_naDfNLY.efpUr(parcel, readInt16);
                    } else if (c12 == 4) {
                        z10 = EffectDef_naDfNLY.efpUr(parcel, readInt16);
                    } else if (c12 == 5) {
                        j5 = EffectDef_naDfNLY.wDcZsq(parcel, readInt16);
                    } else if (c12 != 6) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt16);
                    } else {
                        z11 = EffectDef_naDfNLY.efpUr(parcel, readInt16);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc16);
                return new z9(parcelFileDescriptor, z9, z10, j5, z11);
            case 24:
                int j8bBm6Bc17 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                long j6 = 0;
                long j7 = 0;
                boolean z12 = false;
                int DataModel_i21 = 0;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                Bundle bundle2 = null;
                String str32 = null;
                while (parcel.dataPosition() < j8bBm6Bc17) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            str28 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt17);
                            break;
                        case 3:
                            j6 = EffectDef_naDfNLY.wDcZsq(parcel, readInt17);
                            break;
                        case 4:
                            str29 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt17);
                            break;
                        case 5:
                            str30 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt17);
                            break;
                        case 6:
                            str31 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt17);
                            break;
                        case 7:
                            bundle2 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt17);
                            break;
                        case '\Ads_b':
                            z12 = EffectDef_naDfNLY.efpUr(parcel, readInt17);
                            break;
                        case '\t':
                            j7 = EffectDef_naDfNLY.wDcZsq(parcel, readInt17);
                            break;
                        case '\n':
                            str32 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt17);
                            break;
                        case 11:
                            DataModel_i21 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt17);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt17);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc17);
                return new da(str28, j6, str29, str30, str31, bundle2, z12, j7, str32, DataModel_i21);
            case 25:
                int j8bBm6Bc18 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i22 = 0;
                boolean z13 = false;
                int i23 = 0;
                boolean z14 = false;
                int i24 = 0;
                boolean z15 = false;
                int i25 = 0;
                int i26 = 0;
                boolean z16 = false;
                int i27 = 0;
                mr0 mr0Var = null;
                while (parcel.dataPosition() < j8bBm6Bc18) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 1:
                            i22 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt18);
                            break;
                        case 2:
                            z13 = EffectDef_naDfNLY.efpUr(parcel, readInt18);
                            break;
                        case 3:
                            i23 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt18);
                            break;
                        case 4:
                            z14 = EffectDef_naDfNLY.efpUr(parcel, readInt18);
                            break;
                        case 5:
                            i24 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt18);
                            break;
                        case 6:
                            mr0Var = (mr0) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt18, mr0.CREATOR);
                            break;
                        case 7:
                            z15 = EffectDef_naDfNLY.efpUr(parcel, readInt18);
                            break;
                        case '\Ads_b':
                            i25 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt18);
                            break;
                        case '\t':
                            i26 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt18);
                            break;
                        case '\n':
                            z16 = EffectDef_naDfNLY.efpUr(parcel, readInt18);
                            break;
                        case 11:
                            i27 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt18);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt18);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc18);
                return new ye(i22, z13, i23, z14, i24, mr0Var, z15, i25, i26, z16, i27);
            case 26:
                int j8bBm6Bc19 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String[] strArr = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < j8bBm6Bc19) {
                    int readInt19 = parcel.readInt();
                    char c13 = (char) readInt19;
                    if (c13 == 1) {
                        str3 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt19);
                    } else if (c13 == 2) {
                        strArr = EffectDef_naDfNLY.ETXmI(parcel, readInt19);
                    } else if (c13 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt19);
                    } else {
                        strArr2 = EffectDef_naDfNLY.ETXmI(parcel, readInt19);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc19);
                return new ph(str3, strArr, strArr2);
            case 27:
                int j8bBm6Bc20 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                long j8 = 0;
                boolean z17 = false;
                int i28 = 0;
                boolean z18 = false;
                String str33 = null;
                byte[] bArr = null;
                String[] strArr3 = null;
                String[] strArr4 = null;
                while (parcel.dataPosition() < j8bBm6Bc20) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 1:
                            z17 = EffectDef_naDfNLY.efpUr(parcel, readInt20);
                            break;
                        case 2:
                            str33 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt20);
                            break;
                        case 3:
                            i28 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt20);
                            break;
                        case 4:
                            bArr = EffectDef_naDfNLY.ADIKda(parcel, readInt20);
                            break;
                        case 5:
                            strArr3 = EffectDef_naDfNLY.ETXmI(parcel, readInt20);
                            break;
                        case 6:
                            strArr4 = EffectDef_naDfNLY.ETXmI(parcel, readInt20);
                            break;
                        case 7:
                            z18 = EffectDef_naDfNLY.efpUr(parcel, readInt20);
                            break;
                        case '\Ads_b':
                            j8 = EffectDef_naDfNLY.wDcZsq(parcel, readInt20);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt20);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc20);
                return new qh(z17, str33, i28, bArr, strArr3, strArr4, z18, j8);
            case 28:
                int j8bBm6Bc21 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i29 = 0;
                String str34 = null;
                while (parcel.dataPosition() < j8bBm6Bc21) {
                    int readInt21 = parcel.readInt();
                    char c14 = (char) readInt21;
                    if (c14 == 1) {
                        str2 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt21);
                    } else if (c14 == 2) {
                        Ads_z = EffectDef_naDfNLY.efpUr(parcel, readInt21);
                    } else if (c14 == 3) {
                        i29 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt21);
                    } else if (c14 != 4) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt21);
                    } else {
                        str34 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt21);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc21);
                return new uh(i29, str2, str34, Ads_z);
            default:
                int j8bBm6Bc22 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                Bundle bundle3 = null;
                while (parcel.dataPosition() < j8bBm6Bc22) {
                    int readInt22 = parcel.readInt();
                    char c15 = (char) readInt22;
                    if (c15 == 1) {
                        str = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt22);
                    } else if (c15 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt22);
                    } else {
                        bundle3 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt22);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc22);
                return new bi(str, bundle3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f6rOkeW) {
            case 0:
                return new DataModel_s9gho[i];
            case 1:
                return new DataModel_WzlDGD5[i];
            case 2:
                return new DataModel_dJDuY7[i];
            case 3:
                return new UI_tXSWUx[i];
            case 4:
                return new ParcelImpl[i];
            case 5:
                return new DataModel_j7erPF[i];
            case 6:
                return new DataModel_rDGEZzxE[i];
            case 7:
                return new DataModel_cC6426[i];
            case 8:
                return new jyf5W[i];
            case 9:
                return new qv7M7p4p4[i];
            case 10:
                return new GoogleSignInAccount[i];
            case 11:
                return new oE7MQhIS[i];
            case 12:
                return new rxQUJ6e7[i];
            case 13:
                return new FGGPMDV[i];
            case 14:
                return new ovLyBZm[i];
            case 15:
                return new MpMHw1J[i];
            case 16:
                return new NmSZyOoG[i];
            case 17:
                return new HD8eqgbgE[i];
            case 18:
                return new MLInfer_WIy18LJq[i];
            case 19:
                return new YRRQLZ[i];
            case 20:
                return new yKA2A[i];
            case 21:
                return new cm[i];
            case 22:
                return new b5[i];
            case 23:
                return new z9[i];
            case 24:
                return new da[i];
            case 25:
                return new ye[i];
            case 26:
                return new ph[i];
            case 27:
                return new qh[i];
            case 28:
                return new uh[i];
            default:
                return new bi[i];
        }
    }
}
