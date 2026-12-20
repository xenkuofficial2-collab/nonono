package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.JsonReader;
import java.Ads_io.IOException;
import java.Ads_io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class PoseTrack_ua0 extends n8 {
    public final UI_kt AAWjF6fH;
    public final iv ADIKda;
    public final HashMap QVd7WzeM;

    public PoseTrack_ua0(iv ivVar, UI_kt ktVar) {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
        this.QVd7WzeM = new HashMap();
        this.ADIKda = ivVar;
        this.AAWjF6fH = ktVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static sw1 kwUGX(HashMap hashMap) {
        int i;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = new Bundle();
        ArrayList arrayList = new ArrayList();
        Bundle bundle4 = new Bundle();
        Bundle bundle5 = new Bundle();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str = (String) hashMap.get("ad_request");
        boolean Ads_z = false;
        int i2 = -1;
        String str2 = null;
        int i3 = 60000;
        if (str == null) {
            return new sw1(8, -1L, bundle3, -1, arrayList, false, -1, false, null, null, null, null, bundle4, bundle5, arrayList2, null, null, false, null, -1, null, arrayList3, 60000, null, 0, 0L, 0L, -1);
        }
        JsonReader jsonReader = new JsonReader(new StringReader(Uri.decode(str)));
        try {
            jsonReader.beginObject();
            i = -1;
            while (jsonReader.hasNext()) {
                try {
                    String nextName = jsonReader.nextName();
                    switch (nextName.hashCode()) {
                        case -1289032093:
                            if (!nextName.equals("extras")) {
                                jsonReader.skipValue();
                                break;
                            } else {
                                jsonReader.beginObject();
                                Bundle bundle6 = new Bundle();
                                while (jsonReader.hasNext()) {
                                    bundle6.putString(jsonReader.nextName(), jsonReader.nextString());
                                }
                                jsonReader.endObject();
                                bundle3 = bundle6;
                                break;
                            }
                        case -839117230:
                            if (!nextName.equals("isTestDevice")) {
                                jsonReader.skipValue();
                                break;
                            } else {
                                Ads_z = jsonReader.nextBoolean();
                                break;
                            }
                        case -733436947:
                            if (!nextName.equals("tagForUnderAgeOfConsent")) {
                                jsonReader.skipValue();
                                break;
                            } else if (!jsonReader.nextBoolean()) {
                                i = 0;
                                break;
                            } else {
                                i = 1;
                                break;
                            }
                        case -99890337:
                            if (!nextName.equals("httpTimeoutMillis")) {
                                jsonReader.skipValue();
                                break;
                            } else {
                                i3 = jsonReader.nextInt();
                                break;
                            }
                        case 523149226:
                            if (!nextName.equals("keywords")) {
                                jsonReader.skipValue();
                                break;
                            } else {
                                jsonReader.beginArray();
                                ArrayList arrayList4 = new ArrayList();
                                while (jsonReader.hasNext()) {
                                    arrayList4.add(jsonReader.nextString());
                                }
                                jsonReader.endArray();
                                arrayList = arrayList4;
                                break;
                            }
                        case 597632527:
                            if (!nextName.equals("maxAdContentRating")) {
                                jsonReader.skipValue();
                                break;
                            } else {
                                String nextString = jsonReader.nextString();
                                if (!vyN3r6.whjgU.contains(nextString)) {
                                    break;
                                } else {
                                    str2 = nextString;
                                    break;
                                }
                            }
                        case 1411582723:
                            if (!nextName.equals("tagForChildDirectedTreatment")) {
                                jsonReader.skipValue();
                                break;
                            } else if (!jsonReader.nextBoolean()) {
                                i2 = 0;
                                break;
                            } else {
                                i2 = 1;
                                break;
                            }
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                } catch (IOException unused) {
                    int i4 = s90.whjgU;
                    s90.ezDzCv6("Ad Request json was malformed, parsing ended early.");
                    int i5 = i;
                    ArrayList arrayList5 = arrayList;
                    String str3 = str2;
                    int i6 = i3;
                    new Bundle();
                    bundle = bundle4.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
                    if (bundle != null) {
                    }
                    return new sw1(8, -1L, bundle2, -1, arrayList5, Ads_z, i2, false, null, null, null, null, bundle4, bundle5, arrayList2, null, null, false, null, i5, str3, arrayList3, i6, null, 0, 0L, 0L, -1);
                }
            }
            jsonReader.endObject();
        } catch (IOException unused2) {
            i = -1;
        }
        int UI_i52 = i;
        ArrayList arrayList52 = arrayList;
        String str32 = str2;
        int i62 = i3;
        new Bundle();
        bundle = bundle4.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle != null) {
            bundle4.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle3);
            bundle2 = bundle3;
        } else {
            bundle2 = bundle;
        }
        return new sw1(8, -1L, bundle2, -1, arrayList52, Ads_z, i2, false, null, null, null, null, bundle4, bundle5, arrayList2, null, null, false, null, UI_i52, str32, arrayList3, i62, null, 0, 0L, 0L, -1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0321  */
    @Override // defpackage.n8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        String str;
        boolean Ads_z;
        int hashCode;
        HashMap hashMap = this.QVd7WzeM;
        if (i == 1) {
            String readString = parcel.readString();
            o8.UgSSdblux(parcel);
            qc qcVar = PoseTrack_tc.PXcH4bbo;
            Ads_sc scVar = g5.l844Z.ezDzCv6;
            if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                s90.f6rOkeW("Received H5 gmsg: ".concat(String.valueOf(readString)));
                Uri parse = Uri.parse(readString);
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                HashMap wZgCypW = UI_d22.wZgCypW(parse);
                String str2 = (String) wZgCypW.get("action");
                if (!TextUtils.isEmpty(str2)) {
                    int hashCode2 = str2.hashCode();
                    UI_kt ktVar = this.AAWjF6fH;
                    if (hashCode2 == 579053441) {
                        if (str2.equals("dispose_all")) {
                            Iterator it = hashMap.values().iterator();
                            while (it.hasNext()) {
                                ((sa0) it.next()).UgSSdblux();
                            }
                            hashMap.clear();
                        }
                        str = (String) wZgCypW.get("obj_id");
                        Objects.requireNonNull(str);
                        long parseLong = Long.parseLong(str);
                        hashCode = str2.hashCode();
                        Ads_z = true;
                        iv ivVar = this.ADIKda;
                        switch (hashCode) {
                            case -1790951212:
                                break;
                            case -1266374734:
                                break;
                            case -257098725:
                                break;
                            case 393881811:
                                break;
                            case 585513149:
                                break;
                            case 1671767583:
                                break;
                            case 2109237041:
                                break;
                        }
                        parcel2.writeNoException();
                        return Ads_z;
                    }
                    if (hashCode2 == 871091088 && str2.equals("initialize")) {
                        hashMap.clear();
                        ktVar.getClass();
                        ktVar.UgSSdblux(new t1("initialize"));
                    }
                    str = (String) wZgCypW.get("obj_id");
                    try {
                        Objects.requireNonNull(str);
                        long parseLong2 = Long.parseLong(str);
                        hashCode = str2.hashCode();
                        Ads_z = true;
                        iv ivVar2 = this.ADIKda;
                        switch (hashCode) {
                            case -1790951212:
                                if (str2.equals("show_interstitial_ad")) {
                                    sa0 sa0Var = (sa0) hashMap.get(Long.valueOf(parseLong2));
                                    if (sa0Var != null) {
                                        sa0Var.ul9uLJUM();
                                        break;
                                    } else {
                                        s90.ezDzCv6("Could not show H5 ad, object ID does not exist");
                                        ktVar.getClass();
                                        t1 t1Var = new t1("interstitial");
                                        t1Var.ADIKda = Long.valueOf(parseLong2);
                                        t1Var.QVd7WzeM = "onNativeAdObjectNotAvailable";
                                        ktVar.UgSSdblux(t1Var);
                                        break;
                                    }
                                }
                                s90.ezDzCv6("H5 gmsg contained invalid action: ".concat(str2));
                                break;
                            case -1266374734:
                                if (str2.equals("show_rewarded_ad")) {
                                    sa0 sa0Var2 = (sa0) hashMap.get(Long.valueOf(parseLong2));
                                    if (sa0Var2 != null) {
                                        sa0Var2.ul9uLJUM();
                                        break;
                                    } else {
                                        s90.ezDzCv6("Could not show H5 ad, object ID does not exist");
                                        ktVar.getClass();
                                        t1 t1Var2 = new t1("rewarded");
                                        t1Var2.ADIKda = Long.valueOf(parseLong2);
                                        t1Var2.QVd7WzeM = "onNativeAdObjectNotAvailable";
                                        ktVar.UgSSdblux(t1Var2);
                                        break;
                                    }
                                }
                                s90.ezDzCv6("H5 gmsg contained invalid action: ".concat(str2));
                                break;
                            case -257098725:
                                if (str2.equals("load_rewarded_ad")) {
                                    sa0 sa0Var3 = (sa0) hashMap.get(Long.valueOf(parseLong2));
                                    if (sa0Var3 != null) {
                                        sa0Var3.f6rOkeW(kwUGX(wZgCypW));
                                        break;
                                    } else {
                                        s90.ezDzCv6("Could not load H5 ad, object ID does not exist");
                                        ktVar.getClass();
                                        t1 t1Var3 = new t1("rewarded");
                                        t1Var3.ADIKda = Long.valueOf(parseLong2);
                                        t1Var3.QVd7WzeM = "onNativeAdObjectNotAvailable";
                                        ktVar.UgSSdblux(t1Var3);
                                        break;
                                    }
                                }
                                s90.ezDzCv6("H5 gmsg contained invalid action: ".concat(str2));
                                break;
                            case 393881811:
                                if (str2.equals("create_interstitial_ad")) {
                                    if (hashMap.size() < ((Integer) scVar.f6rOkeW(PoseTrack_tc.b043z)).intValue()) {
                                        Long valueOf = Long.valueOf(parseLong2);
                                        if (!hashMap.containsKey(valueOf)) {
                                            String str3 = (String) wZgCypW.get("ad_unit");
                                            if (!TextUtils.isEmpty(str3)) {
                                                Ads_cv cvVar = ivVar2.ezDzCv6;
                                                iv ivVar3 = ivVar2.ul9uLJUM;
                                                str3.getClass();
                                                hashMap.put(valueOf, new wa0(parseLong2, ivVar3.f6rOkeW, new UI_kt(5, ivVar3.whjgU), cvVar, str3));
                                                ktVar.getClass();
                                                t1 t1Var4 = new t1("creation");
                                                t1Var4.ADIKda = Long.valueOf(parseLong2);
                                                t1Var4.QVd7WzeM = "nativeObjectCreated";
                                                ktVar.UgSSdblux(t1Var4);
                                                StringBuilder sb = new StringBuilder(String.valueOf(parseLong2).length() + 39 + str3.length());
                                                x81uH1X.rGxYDgGQl(sb, "Created H5 interstitial #", parseLong2, " with ad unit ");
                                                sb.append(str3);
                                                s90.f6rOkeW(sb.toString());
                                                break;
                                            } else {
                                                s90.HFMOOd6dn("Could not create H5 ad, missing ad unit id");
                                                ktVar.l844Z(parseLong2);
                                                break;
                                            }
                                        } else {
                                            s90.ezDzCv6("Could not create H5 ad, object ID already exists");
                                            ktVar.l844Z(parseLong2);
                                            break;
                                        }
                                    } else {
                                        s90.HFMOOd6dn("Could not create H5 ad, too many existing objects");
                                        ktVar.l844Z(parseLong2);
                                        break;
                                    }
                                }
                                s90.ezDzCv6("H5 gmsg contained invalid action: ".concat(str2));
                                break;
                            case 585513149:
                                if (str2.equals("load_interstitial_ad")) {
                                    sa0 sa0Var4 = (sa0) hashMap.get(Long.valueOf(parseLong2));
                                    if (sa0Var4 != null) {
                                        sa0Var4.f6rOkeW(kwUGX(wZgCypW));
                                        break;
                                    } else {
                                        s90.ezDzCv6("Could not load H5 ad, object ID does not exist");
                                        ktVar.getClass();
                                        t1 t1Var5 = new t1("interstitial");
                                        t1Var5.ADIKda = Long.valueOf(parseLong2);
                                        t1Var5.QVd7WzeM = "onNativeAdObjectNotAvailable";
                                        ktVar.UgSSdblux(t1Var5);
                                        break;
                                    }
                                }
                                s90.ezDzCv6("H5 gmsg contained invalid action: ".concat(str2));
                                break;
                            case 1671767583:
                                if (str2.equals("dispose")) {
                                    Long valueOf2 = Long.valueOf(parseLong2);
                                    sa0 sa0Var5 = (sa0) hashMap.get(valueOf2);
                                    if (sa0Var5 != null) {
                                        sa0Var5.UgSSdblux();
                                        hashMap.remove(valueOf2);
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(parseLong2).length() + 16);
                                        sb2.append("Disposed H5 ad #");
                                        sb2.append(parseLong2);
                                        s90.f6rOkeW(sb2.toString());
                                        break;
                                    } else {
                                        s90.ezDzCv6("Could not dispose H5 ad, object ID does not exist");
                                        break;
                                    }
                                }
                                s90.ezDzCv6("H5 gmsg contained invalid action: ".concat(str2));
                                break;
                            case 2109237041:
                                if (str2.equals("create_rewarded_ad")) {
                                    if (hashMap.size() < ((Integer) scVar.f6rOkeW(PoseTrack_tc.b043z)).intValue()) {
                                        Long valueOf3 = Long.valueOf(parseLong2);
                                        if (!hashMap.containsKey(valueOf3)) {
                                            String str4 = (String) wZgCypW.get("ad_unit");
                                            if (!TextUtils.isEmpty(str4)) {
                                                Ads_cv cvVar2 = ivVar2.ezDzCv6;
                                                iv ivVar4 = ivVar2.ul9uLJUM;
                                                str4.getClass();
                                                hashMap.put(valueOf3, new za0(parseLong2, ivVar4.f6rOkeW, new UI_kt(5, ivVar4.whjgU), cvVar2, str4));
                                                ktVar.getClass();
                                                t1 t1Var6 = new t1("creation");
                                                t1Var6.ADIKda = Long.valueOf(parseLong2);
                                                t1Var6.QVd7WzeM = "nativeObjectCreated";
                                                ktVar.UgSSdblux(t1Var6);
                                                StringBuilder sb3 = new StringBuilder(String.valueOf(parseLong2).length() + 35 + str4.length());
                                                x81uH1X.rGxYDgGQl(sb3, "Created H5 rewarded #", parseLong2, " with ad unit ");
                                                sb3.append(str4);
                                                s90.f6rOkeW(sb3.toString());
                                                break;
                                            } else {
                                                s90.HFMOOd6dn("Could not create H5 ad, missing ad unit id");
                                                ktVar.l844Z(parseLong2);
                                                break;
                                            }
                                        } else {
                                            s90.ezDzCv6("Could not create H5 ad, object ID already exists");
                                            ktVar.l844Z(parseLong2);
                                            break;
                                        }
                                    } else {
                                        s90.HFMOOd6dn("Could not create H5 ad, too many existing objects");
                                        ktVar.l844Z(parseLong2);
                                        break;
                                    }
                                }
                                s90.ezDzCv6("H5 gmsg contained invalid action: ".concat(str2));
                                break;
                            default:
                                s90.ezDzCv6("H5 gmsg contained invalid action: ".concat(str2));
                                break;
                        }
                    } catch (NullPointerException | NumberFormatException unused) {
                        Ads_z = true;
                        s90.ezDzCv6("H5 gmsg did not contain a valid object id: ".concat(String.valueOf(str)));
                    }
                    parcel2.writeNoException();
                    return Ads_z;
                }
                s90.ezDzCv6("H5 gmsg did not contain an action");
            }
        } else {
            if (i != 2) {
                return false;
            }
            hashMap.clear();
        }
        Ads_z = true;
        parcel2.writeNoException();
        return Ads_z;
    }
}
