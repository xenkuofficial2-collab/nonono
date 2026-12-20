package defpackage;

import android.app.PendingIntent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class DataModel_di implements Parcelable.Creator {
    public final /* synthetic */ int f6rOkeW;

    public /* synthetic */ DataModel_di(int i) {
        this.f6rOkeW = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String str = null;
        byte[] bArr = null;
        byte[] bArr2 = null;
        String str2 = null;
        byte[] bArr3 = null;
        String str3 = null;
        String str4 = null;
        IBinder iBinder = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        sw1 sw1Var = null;
        String str12 = null;
        ArrayList arrayList = null;
        IBinder iBinder2 = null;
        switch (this.f6rOkeW) {
            case 0:
                int j8bBm6Bc = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                while (parcel.dataPosition() < j8bBm6Bc) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        i = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt);
                    } else if (c == 2) {
                        str = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt);
                    } else if (c == 3) {
                        i2 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt);
                    } else if (c != 1000) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt);
                    } else {
                        i3 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc);
                return new ci(str, i3, i, i2);
            case 1:
                int j8bBm6Bc2 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (parcel.dataPosition() < j8bBm6Bc2) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 1) {
                        i6 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt2);
                    } else if (c2 == 2) {
                        i4 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt2);
                    } else if (c2 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt2);
                    } else {
                        i5 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt2);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc2);
                return new bl(i6, i4, i5);
            case 2:
                int j8bBm6Bc3 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                IBinder iBinder3 = null;
                while (parcel.dataPosition() < j8bBm6Bc3) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 1) {
                        iBinder2 = EffectDef_naDfNLY.wG8XtF(parcel, readInt3);
                    } else if (c3 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt3);
                    } else {
                        iBinder3 = EffectDef_naDfNLY.wG8XtF(parcel, readInt3);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc3);
                return new UI_ym(iBinder2, iBinder3);
            case 3:
                int j8bBm6Bc4 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                long j = 0;
                long j2 = 0;
                Bundle bundle = null;
                sw1 sw1Var2 = null;
                c12 c12Var = null;
                String str13 = null;
                ApplicationInfo applicationInfo = null;
                PackageInfo packageInfo = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                vQk05GH vqk05gh = null;
                Bundle bundle2 = null;
                ArrayList arrayList2 = null;
                Bundle bundle3 = null;
                String str17 = null;
                String str18 = null;
                ArrayList arrayList3 = null;
                String str19 = null;
                ye yeVar = null;
                ArrayList arrayList4 = null;
                String str20 = null;
                String str21 = null;
                String str22 = null;
                Bundle bundle4 = null;
                String str23 = null;
                pb0 pb0Var = null;
                Bundle bundle5 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                ArrayList arrayList5 = null;
                String str27 = null;
                ArrayList arrayList6 = null;
                ArrayList arrayList7 = null;
                String str28 = null;
                ci ciVar = null;
                String str29 = null;
                Bundle bundle6 = null;
                int i7 = 0;
                int Ads_i8 = 0;
                boolean Ads_z = false;
                int UI_i9 = 0;
                int i10 = 0;
                boolean z2 = false;
                int i11 = 0;
                int i12 = 0;
                boolean z3 = false;
                boolean Ads_z4 = false;
                int i13 = 0;
                boolean z5 = false;
                boolean z6 = false;
                int i14 = 0;
                boolean z7 = false;
                boolean z8 = false;
                boolean z9 = false;
                while (parcel.dataPosition() < j8bBm6Bc4) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 1:
                            i7 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt4);
                            break;
                        case 2:
                            bundle = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt4);
                            break;
                        case 3:
                            sw1Var2 = (sw1) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt4, sw1.CREATOR);
                            break;
                        case 4:
                            c12Var = (c12) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt4, c12.CREATOR);
                            break;
                        case 5:
                            str13 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case 6:
                            applicationInfo = (ApplicationInfo) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt4, ApplicationInfo.CREATOR);
                            break;
                        case 7:
                            packageInfo = (PackageInfo) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt4, PackageInfo.CREATOR);
                            break;
                        case '\Ads_b':
                            str14 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case '\t':
                            str15 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case '\n':
                            str16 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case 11:
                            vqk05gh = (vQk05GH) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt4, vQk05GH.CREATOR);
                            break;
                        case '\f':
                            bundle2 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt4);
                            break;
                        case '\r':
                            Ads_i8 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt4);
                            break;
                        case 14:
                            arrayList2 = EffectDef_naDfNLY.yzolvGg(parcel, readInt4);
                            break;
                        case 15:
                            bundle3 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt4);
                            break;
                        case 16:
                            Ads_z = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case 17:
                        case 22:
                        case 23:
                        case 24:
                        case ' ':
                        case Token.CALL /* 38 */:
                        case Token.ENUM_NEXT /* 62 */:
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt4);
                            break;
                        case 18:
                            UI_i9 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt4);
                            break;
                        case 19:
                            i10 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt4);
                            break;
                        case 20:
                            EffectDef_naDfNLY.BeCsUfuE(parcel, readInt4, 4);
                            f = parcel.readFloat();
                            break;
                        case 21:
                            str17 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case 25:
                            j = EffectDef_naDfNLY.wDcZsq(parcel, readInt4);
                            break;
                        case 26:
                            str18 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case 27:
                            arrayList3 = EffectDef_naDfNLY.yzolvGg(parcel, readInt4);
                            break;
                        case 28:
                            str19 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case 29:
                            yeVar = (ye) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt4, ye.CREATOR);
                            break;
                        case Token.NEW /* 30 */:
                            arrayList4 = EffectDef_naDfNLY.yzolvGg(parcel, readInt4);
                            break;
                        case Token.DELPROP /* 31 */:
                            j2 = EffectDef_naDfNLY.wDcZsq(parcel, readInt4);
                            break;
                        case Token.GETPROP /* 33 */:
                            str20 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.GETPROPNOWARN /* 34 */:
                            EffectDef_naDfNLY.BeCsUfuE(parcel, readInt4, 4);
                            f2 = parcel.readFloat();
                            break;
                        case Token.SETPROP /* 35 */:
                            i11 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt4);
                            break;
                        case Token.GETELEM /* 36 */:
                            i12 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt4);
                            break;
                        case Token.SETELEM /* 37 */:
                            z3 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case Token.NAME /* 39 */:
                            str21 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.NUMBER /* 40 */:
                            z2 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case Token.STRING /* 41 */:
                            str22 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.NULL /* 42 */:
                            Ads_z4 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case Token.THIS /* 43 */:
                            i13 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt4);
                            break;
                        case Token.FALSE /* 44 */:
                            bundle4 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt4);
                            break;
                        case '-':
                            str23 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.SHEQ /* 46 */:
                            pb0Var = (pb0) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt4, pb0.CREATOR);
                            break;
                        case Token.SHNE /* 47 */:
                            z5 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case Token.REGEXP /* 48 */:
                            bundle5 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt4);
                            break;
                        case Token.BINDNAME /* 49 */:
                            str24 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.THROW /* 50 */:
                            str25 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.RETHROW /* 51 */:
                            str26 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.IN /* 52 */:
                            z6 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case Token.INSTANCEOF /* 53 */:
                            int JDp16 = EffectDef_naDfNLY.JDp16(parcel, readInt4);
                            int dataPosition = parcel.dataPosition();
                            if (JDp16 == 0) {
                                arrayList5 = null;
                                break;
                            } else {
                                ArrayList arrayList8 = new ArrayList();
                                int readInt5 = parcel.readInt();
                                for (int i15 = 0; i15 < readInt5; i15++) {
                                    arrayList8.add(Integer.valueOf(parcel.readInt()));
                                }
                                parcel.setDataPosition(dataPosition + JDp16);
                                arrayList5 = arrayList8;
                                break;
                            }
                        case Token.LOCAL_LOAD /* 54 */:
                            str27 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.GETVAR /* 55 */:
                            arrayList6 = EffectDef_naDfNLY.yzolvGg(parcel, readInt4);
                            break;
                        case Token.SETVAR /* 56 */:
                            i14 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt4);
                            break;
                        case Token.CATCH_SCOPE /* 57 */:
                            z7 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case Token.ENUM_INIT_KEYS /* 58 */:
                            z8 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case Token.ENUM_INIT_VALUES /* 59 */:
                            z9 = EffectDef_naDfNLY.efpUr(parcel, readInt4);
                            break;
                        case Token.ENUM_INIT_ARRAY /* 60 */:
                            arrayList7 = EffectDef_naDfNLY.yzolvGg(parcel, readInt4);
                            break;
                        case Token.ENUM_INIT_VALUES_IN_ORDER /* 61 */:
                            str28 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.ENUM_ID /* 63 */:
                            ciVar = (ci) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt4, ci.CREATOR);
                            break;
                        case Token.THISFN /* 64 */:
                            str29 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt4);
                            break;
                        case Token.RETURN_RESULT /* 65 */:
                            bundle6 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt4);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc4);
                return new fn(i7, bundle, sw1Var2, c12Var, str13, applicationInfo, packageInfo, str14, str15, str16, vqk05gh, bundle2, Ads_i8, arrayList2, bundle3, Ads_z, UI_i9, i10, f, str17, j, str18, arrayList3, str19, yeVar, arrayList4, j2, str20, f2, z2, i11, i12, z3, str21, str22, Ads_z4, i13, bundle4, str23, pb0Var, z5, bundle5, str24, str25, str26, z6, arrayList5, str27, arrayList6, i14, z7, z8, z9, arrayList7, str28, ciVar, str29, bundle6);
            case 4:
                int j8bBm6Bc5 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                boolean z10 = false;
                while (parcel.dataPosition() < j8bBm6Bc5) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        z10 = EffectDef_naDfNLY.efpUr(parcel, readInt6);
                    } else if (c4 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt6);
                    } else {
                        arrayList = EffectDef_naDfNLY.yzolvGg(parcel, readInt6);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc5);
                return new gn(arrayList, z10);
            case 5:
                int j8bBm6Bc6 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                while (parcel.dataPosition() < j8bBm6Bc6) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt7);
                    } else {
                        str12 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt7);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc6);
                return new hn(str12);
            case 6:
                int j8bBm6Bc7 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                Bundle bundle7 = null;
                vQk05GH vqk05gh2 = null;
                ApplicationInfo applicationInfo2 = null;
                String str30 = null;
                ArrayList arrayList9 = null;
                PackageInfo packageInfo2 = null;
                String str31 = null;
                String str32 = null;
                eo0 eo0Var = null;
                String str33 = null;
                Bundle bundle8 = null;
                boolean z11 = false;
                boolean z12 = false;
                while (parcel.dataPosition() < j8bBm6Bc7) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            bundle7 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt8);
                            break;
                        case 2:
                            vqk05gh2 = (vQk05GH) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt8, vQk05GH.CREATOR);
                            break;
                        case 3:
                            applicationInfo2 = (ApplicationInfo) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt8, ApplicationInfo.CREATOR);
                            break;
                        case 4:
                            str30 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt8);
                            break;
                        case 5:
                            arrayList9 = EffectDef_naDfNLY.yzolvGg(parcel, readInt8);
                            break;
                        case 6:
                            packageInfo2 = (PackageInfo) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt8, PackageInfo.CREATOR);
                            break;
                        case 7:
                            str31 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt8);
                            break;
                        case '\Ads_b':
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt8);
                            break;
                        case '\t':
                            str32 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt8);
                            break;
                        case '\n':
                            eo0Var = (eo0) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt8, eo0.CREATOR);
                            break;
                        case 11:
                            str33 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt8);
                            break;
                        case '\f':
                            z11 = EffectDef_naDfNLY.efpUr(parcel, readInt8);
                            break;
                        case '\r':
                            z12 = EffectDef_naDfNLY.efpUr(parcel, readInt8);
                            break;
                        case 14:
                            bundle8 = EffectDef_naDfNLY.pCMOplmOO(parcel, readInt8);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc7);
                return new pn(bundle7, vqk05gh2, applicationInfo2, str30, arrayList9, packageInfo2, str31, str32, eo0Var, str33, z11, z12, bundle8);
            case 7:
                int j8bBm6Bc8 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str34 = null;
                while (parcel.dataPosition() < j8bBm6Bc8) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        sw1Var = (sw1) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt9, sw1.CREATOR);
                    } else if (c5 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt9);
                    } else {
                        str34 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt9);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc8);
                return new zn(str34, sw1Var);
            case 8:
                int j8bBm6Bc9 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i16 = 0;
                while (parcel.dataPosition() < j8bBm6Bc9) {
                    int readInt10 = parcel.readInt();
                    char UI_c6 = (char) readInt10;
                    if (UI_c6 == 2) {
                        str11 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt10);
                    } else if (UI_c6 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt10);
                    } else {
                        i16 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt10);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc9);
                return new eo(str11, i16);
            case 9:
                int j8bBm6Bc10 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str35 = null;
                while (parcel.dataPosition() < j8bBm6Bc10) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        str10 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt11);
                    } else if (c7 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt11);
                    } else {
                        str35 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt11);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc10);
                return new vo(str10, str35);
            case 10:
                int j8bBm6Bc11 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str36 = null;
                String str37 = null;
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                boolean z13 = false;
                boolean z14 = false;
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < j8bBm6Bc11) {
                    int readInt12 = parcel.readInt();
                    switch ((char) readInt12) {
                        case 2:
                            str36 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt12);
                            break;
                        case 3:
                            str37 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt12);
                            break;
                        case 4:
                            z13 = EffectDef_naDfNLY.efpUr(parcel, readInt12);
                            break;
                        case 5:
                            z14 = EffectDef_naDfNLY.efpUr(parcel, readInt12);
                            break;
                        case 6:
                            arrayList10 = EffectDef_naDfNLY.yzolvGg(parcel, readInt12);
                            break;
                        case 7:
                            z15 = EffectDef_naDfNLY.efpUr(parcel, readInt12);
                            break;
                        case '\Ads_b':
                            z16 = EffectDef_naDfNLY.efpUr(parcel, readInt12);
                            break;
                        case '\t':
                            arrayList11 = EffectDef_naDfNLY.yzolvGg(parcel, readInt12);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt12);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc11);
                return new bp(str36, str37, z13, z14, arrayList10, z15, z16, arrayList11);
            case 11:
                int j8bBm6Bc12 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str38 = null;
                c12 c12Var2 = null;
                sw1 sw1Var3 = null;
                while (parcel.dataPosition() < j8bBm6Bc12) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        str9 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt13);
                    } else if (c8 == 2) {
                        str38 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt13);
                    } else if (c8 == 3) {
                        c12Var2 = (c12) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt13, c12.CREATOR);
                    } else if (c8 != 4) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt13);
                    } else {
                        sw1Var3 = (sw1) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt13, sw1.CREATOR);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc12);
                return new xp(str9, str38, c12Var2, sw1Var3);
            case 12:
                int j8bBm6Bc13 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i17 = 0;
                while (parcel.dataPosition() < j8bBm6Bc13) {
                    int readInt14 = parcel.readInt();
                    char Ads_c9 = (char) readInt14;
                    if (Ads_c9 == 1) {
                        i17 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt14);
                    } else if (Ads_c9 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt14);
                    } else {
                        str8 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt14);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc13);
                return new Scope(i17, str8);
            case 13:
                int j8bBm6Bc14 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str39 = null;
                while (parcel.dataPosition() < j8bBm6Bc14) {
                    int readInt15 = parcel.readInt();
                    char Ads_c10 = (char) readInt15;
                    if (Ads_c10 == 1) {
                        str7 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt15);
                    } else if (Ads_c10 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt15);
                    } else {
                        str39 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt15);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc14);
                return new bm(str7, str39);
            case 14:
                int j8bBm6Bc15 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i18 = 0;
                while (parcel.dataPosition() < j8bBm6Bc15) {
                    int readInt16 = parcel.readInt();
                    char UI_c11 = (char) readInt16;
                    if (UI_c11 == 1) {
                        str6 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt16);
                    } else if (UI_c11 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt16);
                    } else {
                        i18 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt16);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc15);
                return new gm(str6, i18);
            case 15:
                int j8bBm6Bc16 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                PendingIntent pendingIntent = null;
                NmSZyOoG nmSZyOoG = null;
                int i19 = 0;
                while (parcel.dataPosition() < j8bBm6Bc16) {
                    int readInt17 = parcel.readInt();
                    char c12 = (char) readInt17;
                    if (c12 == 1) {
                        i19 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt17);
                    } else if (c12 == 2) {
                        str5 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt17);
                    } else if (c12 == 3) {
                        pendingIntent = (PendingIntent) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt17, PendingIntent.CREATOR);
                    } else if (c12 != 4) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt17);
                    } else {
                        nmSZyOoG = (NmSZyOoG) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt17, NmSZyOoG.CREATOR);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc16);
                return new Status(i19, str5, pendingIntent, nmSZyOoG);
            case 16:
                int j8bBm6Bc17 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < j8bBm6Bc17) {
                    int readInt18 = parcel.readInt();
                    if (((char) readInt18) != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt18);
                    } else {
                        i20 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt18);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc17);
                return new pb0(i20);
            case 17:
                int j8bBm6Bc18 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                IBinder iBinder4 = null;
                boolean z17 = false;
                while (parcel.dataPosition() < j8bBm6Bc18) {
                    int readInt19 = parcel.readInt();
                    char c13 = (char) readInt19;
                    if (c13 == 1) {
                        z17 = EffectDef_naDfNLY.efpUr(parcel, readInt19);
                    } else if (c13 == 2) {
                        iBinder = EffectDef_naDfNLY.wG8XtF(parcel, readInt19);
                    } else if (c13 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt19);
                    } else {
                        iBinder4 = EffectDef_naDfNLY.wG8XtF(parcel, readInt19);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc18);
                return new Ads_hvVuvl2z1(z17, iBinder, iBinder4);
            case 18:
                int j8bBm6Bc19 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str40 = null;
                String str41 = null;
                Ads_q90 q90Var = null;
                IBinder iBinder5 = null;
                int DataModel_i21 = 0;
                while (parcel.dataPosition() < j8bBm6Bc19) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 1) {
                        DataModel_i21 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt20);
                    } else if (c14 == 2) {
                        str40 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt20);
                    } else if (c14 == 3) {
                        str41 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt20);
                    } else if (c14 == 4) {
                        q90Var = (Ads_q90) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt20, Ads_q90.CREATOR);
                    } else if (c14 != 5) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt20);
                    } else {
                        iBinder5 = EffectDef_naDfNLY.wG8XtF(parcel, readInt20);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc19);
                return new Ads_q90(DataModel_i21, str40, str41, q90Var, iBinder5);
            case 19:
                int j8bBm6Bc20 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i22 = 0;
                int i23 = 0;
                while (parcel.dataPosition() < j8bBm6Bc20) {
                    int readInt21 = parcel.readInt();
                    char c15 = (char) readInt21;
                    if (c15 == 1) {
                        i23 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt21);
                    } else if (c15 == 2) {
                        i22 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt21);
                    } else if (c15 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt21);
                    } else {
                        str4 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt21);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc20);
                return new hj0(i23, i22, str4);
            case 20:
                int j8bBm6Bc21 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str42 = null;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                while (parcel.dataPosition() < j8bBm6Bc21) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i24 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt22);
                            break;
                        case 2:
                            i25 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt22);
                            break;
                        case 3:
                            i26 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt22);
                            break;
                        case 4:
                            i27 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt22);
                            break;
                        case 5:
                            str42 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt22);
                            break;
                        case 6:
                            i28 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt22);
                            break;
                        case 7:
                            i29 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt22);
                            break;
                        default:
                            EffectDef_naDfNLY.lfEweIeJ(parcel, readInt22);
                            break;
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc21);
                return new eo0(i24, i25, i26, i27, str42, i28, i29);
            case 21:
                int j8bBm6Bc22 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str43 = null;
                sw1 sw1Var4 = null;
                int i30 = 0;
                int i31 = 0;
                boolean z18 = false;
                while (parcel.dataPosition() < j8bBm6Bc22) {
                    int readInt23 = parcel.readInt();
                    char c16 = (char) readInt23;
                    if (c16 == 1) {
                        str43 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt23);
                    } else if (c16 == 2) {
                        i30 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt23);
                    } else if (c16 == 3) {
                        sw1Var4 = (sw1) EffectDef_naDfNLY.AAWjF6fH(parcel, readInt23, sw1.CREATOR);
                    } else if (c16 == 4) {
                        i31 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt23);
                    } else if (c16 != 5) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt23);
                    } else {
                        z18 = EffectDef_naDfNLY.efpUr(parcel, readInt23);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc22);
                return new oo0(str43, i30, sw1Var4, i31, z18);
            case 22:
                int j8bBm6Bc23 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i32 = 0;
                int i33 = 0;
                while (parcel.dataPosition() < j8bBm6Bc23) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 1) {
                        i33 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt24);
                    } else if (c17 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt24);
                    } else {
                        i32 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt24);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc23);
                return new bp0(i33, i32);
            case 23:
                int j8bBm6Bc24 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                while (parcel.dataPosition() < j8bBm6Bc24) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 15) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt25);
                    } else {
                        str3 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt25);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc24);
                return new gq0(str3);
            case 24:
                int j8bBm6Bc25 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                boolean z19 = false;
                boolean z20 = false;
                boolean z21 = false;
                while (parcel.dataPosition() < j8bBm6Bc25) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        z21 = EffectDef_naDfNLY.efpUr(parcel, readInt26);
                    } else if (c18 == 3) {
                        z19 = EffectDef_naDfNLY.efpUr(parcel, readInt26);
                    } else if (c18 != 4) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt26);
                    } else {
                        z20 = EffectDef_naDfNLY.efpUr(parcel, readInt26);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc25);
                return new mr0(z21, z19, z20);
            case 25:
                int j8bBm6Bc26 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i34 = 0;
                while (parcel.dataPosition() < j8bBm6Bc26) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        i34 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt27);
                    } else if (c19 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt27);
                    } else {
                        bArr3 = EffectDef_naDfNLY.ADIKda(parcel, readInt27);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc26);
                return new yt0(i34, bArr3);
            case 26:
                int j8bBm6Bc27 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str44 = null;
                int i35 = 0;
                while (parcel.dataPosition() < j8bBm6Bc27) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 1) {
                        i35 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt28);
                    } else if (c20 == 2) {
                        str2 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt28);
                    } else if (c20 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt28);
                    } else {
                        str44 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt28);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc27);
                return new cu0(i35, str2, str44);
            case 27:
                int j8bBm6Bc28 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i36 = 0;
                while (parcel.dataPosition() < j8bBm6Bc28) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i36 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt29);
                    } else if (c21 != 2) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt29);
                    } else {
                        bArr2 = EffectDef_naDfNLY.ADIKda(parcel, readInt29);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc28);
                return new du0(i36, bArr2);
            case 28:
                int j8bBm6Bc29 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                String str45 = null;
                String str46 = null;
                int i37 = 0;
                int i38 = 0;
                int i39 = 0;
                while (parcel.dataPosition() < j8bBm6Bc29) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 1) {
                        i37 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt30);
                    } else if (c22 == 2) {
                        i38 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt30);
                    } else if (c22 == 3) {
                        str45 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt30);
                    } else if (c22 == 4) {
                        str46 = EffectDef_naDfNLY.QVd7WzeM(parcel, readInt30);
                    } else if (c22 != 5) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt30);
                    } else {
                        i39 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt30);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc29);
                return new gu0(i37, i38, i39, str45, str46);
            default:
                int j8bBm6Bc30 = EffectDef_naDfNLY.j8bBm6Bc(parcel);
                int i40 = 0;
                int i41 = 0;
                while (parcel.dataPosition() < j8bBm6Bc30) {
                    int readInt31 = parcel.readInt();
                    char c23 = (char) readInt31;
                    if (c23 == 1) {
                        i41 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt31);
                    } else if (c23 == 2) {
                        bArr = EffectDef_naDfNLY.ADIKda(parcel, readInt31);
                    } else if (c23 != 3) {
                        EffectDef_naDfNLY.lfEweIeJ(parcel, readInt31);
                    } else {
                        i40 = EffectDef_naDfNLY.YjE2wtb2(parcel, readInt31);
                    }
                }
                EffectDef_naDfNLY.K9OlLG(parcel, j8bBm6Bc30);
                return new hu0(bArr, i41, i40);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.f6rOkeW) {
            case 0:
                return new ci[i];
            case 1:
                return new bl[i];
            case 2:
                return new UI_ym[i];
            case 3:
                return new fn[i];
            case 4:
                return new gn[i];
            case 5:
                return new hn[i];
            case 6:
                return new pn[i];
            case 7:
                return new zn[i];
            case 8:
                return new eo[i];
            case 9:
                return new vo[i];
            case 10:
                return new bp[i];
            case 11:
                return new xp[i];
            case 12:
                return new Scope[i];
            case 13:
                return new bm[i];
            case 14:
                return new gm[i];
            case 15:
                return new Status[i];
            case 16:
                return new pb0[i];
            case 17:
                return new Ads_hvVuvl2z1[i];
            case 18:
                return new Ads_q90[i];
            case 19:
                return new hj0[i];
            case 20:
                return new eo0[i];
            case 21:
                return new oo0[i];
            case 22:
                return new bp0[i];
            case 23:
                return new gq0[i];
            case 24:
                return new mr0[i];
            case 25:
                return new yt0[i];
            case 26:
                return new cu0[i];
            case 27:
                return new du0[i];
            case 28:
                return new gu0[i];
            default:
                return new hu0[i];
        }
    }
}
