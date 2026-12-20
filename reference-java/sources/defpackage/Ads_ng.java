package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Ads_ng implements yg {
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public /* synthetic */ Ads_ng(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    public static final ArrayList ezDzCv6(String str, String str2) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (JSONException e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OutOfContextTestingGmsgHandler.stringArrayToList.".concat(str2), e);
            return new ArrayList();
        }
    }

    public static final Bundle whjgU(Map map) {
        Bundle bundle = new Bundle();
        bundle.putString("request_origin", "inspector_ooct");
        if (map.containsKey("networkExtras")) {
            try {
                JSONObject jSONObject = new JSONObject((String) map.get("networkExtras"));
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object obj = jSONObject.get(next);
                    if (obj instanceof String) {
                        bundle.putString(next, (String) obj);
                    } else if (obj instanceof Integer) {
                        bundle.putInt(next, ((Integer) obj).intValue());
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(next, ((Float) obj).floatValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(next, ((Double) obj).doubleValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(next, ((Long) obj).longValue());
                    }
                }
            } catch (JSONException e) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OutOfContextTestingGmsgHandler.generateNetworkExtras", e);
            }
        }
        return bundle;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:263:0x06e9 A[Catch: all -> 0x06d7, TRY_LEAVE, TryCatch #10 {all -> 0x06d7, blocks: (B:238:0x0695, B:240:0x069b, B:243:0x06a2, B:248:0x06ac, B:250:0x06b4, B:252:0x06c6, B:254:0x06ca, B:256:0x06ce, B:258:0x06d2, B:261:0x06de, B:263:0x06e9, B:265:0x06eb, B:271:0x06fa, B:272:0x0702, B:274:0x0706, B:277:0x070d, B:279:0x0711, B:282:0x071a, B:284:0x071e, B:286:0x0726, B:288:0x072a, B:294:0x0738, B:295:0x073f, B:297:0x074d, B:299:0x0751, B:301:0x0755, B:304:0x06db), top: B:237:0x0695, inners: #13, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0702 A[Catch: all -> 0x06d7, TRY_ENTER, TryCatch #10 {all -> 0x06d7, blocks: (B:238:0x0695, B:240:0x069b, B:243:0x06a2, B:248:0x06ac, B:250:0x06b4, B:252:0x06c6, B:254:0x06ca, B:256:0x06ce, B:258:0x06d2, B:261:0x06de, B:263:0x06e9, B:265:0x06eb, B:271:0x06fa, B:272:0x0702, B:274:0x0706, B:277:0x070d, B:279:0x0711, B:282:0x071a, B:284:0x071e, B:286:0x0726, B:288:0x072a, B:294:0x0738, B:295:0x073f, B:297:0x074d, B:299:0x0751, B:301:0x0755, B:304:0x06db), top: B:237:0x0695, inners: #13, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0447  */
    @Override // defpackage.yg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(Object obj, Map map) {
        bbMhSW bbmhsw;
        yI89mjw yi89mjw;
        eSe10M ese10m;
        boolean Ads_z;
        HashMap hashMap;
        Object obj2;
        UI_KnTaQbWEN v81pwypyl;
        EOjDpU eOjDpU;
        bbMhSW bbmhsw2;
        Bundle bundle = null;
        bundle = null;
        r1 = null;
        eo eoVar = null;
        r1 = null;
        Activity activity = null;
        switch (this.f6rOkeW) {
            case 0:
                og ogVar = (og) this.whjgU;
                if (ogVar == null) {
                    return;
                }
                String str = (String) map.get("name");
                if (str == null) {
                    int i = s90.whjgU;
                    s90.UgSSdblux("Ad metadata with Ads_no name parameter.");
                    str = "";
                }
                if (map.containsKey("info")) {
                    try {
                        bundle = EffectShapeDefinitions.wDcZsq(new JSONObject((String) map.get("info")));
                    } catch (JSONException unused) {
                        int i2 = s90.whjgU;
                        s90.l844Z();
                    }
                }
                if (bundle != null) {
                    ogVar.UgSSdblux(str, bundle);
                    return;
                } else {
                    int i3 = s90.whjgU;
                    s90.ul9uLJUM("Failed to convert ad metadata to Bundle.");
                    return;
                }
            case 1:
                String str2 = (String) map.get("name");
                if (str2 != null) {
                    ((pg) this.whjgU).yAWRFT8N(str2, (String) map.get("info"));
                    return;
                } else {
                    int i4 = s90.whjgU;
                    s90.HFMOOd6dn("App event with Ads_no name parameter.");
                    return;
                }
            case 2:
                UI_zs zsVar = (UI_zs) obj;
                boolean equals = "1".equals(map.get("transparentBackground"));
                boolean equals2 = "1".equals(map.get("blur"));
                float f = TimelineKeyframeEngine.ezDzCv6;
                try {
                    if (map.get("blurRadius") != null) {
                        f = Float.parseFloat((String) map.get("blurRadius"));
                    }
                } catch (NumberFormatException unused2) {
                    int i5 = s90.whjgU;
                    s90.l844Z();
                }
                ah ahVar = (ah) this.whjgU;
                synchronized (ahVar) {
                    ahVar.f6rOkeW = equals;
                    ahVar.ul9uLJUM.set(true);
                }
                synchronized (ahVar) {
                    ahVar.whjgU = equals2;
                    ahVar.ezDzCv6 = f;
                }
                zsVar.Je7HgT((int) f, equals);
                return;
            case 3:
                if (map == null || !map.containsKey("id") || TextUtils.isEmpty((CharSequence) map.get("id")) || !map.containsKey("event_type") || TextUtils.isEmpty((CharSequence) map.get("event_type"))) {
                    s90.f6rOkeW("Ignoring onDeviceStorageEvent GMSG: missing required parameters.");
                    return;
                }
                try {
                    long parseLong = Long.parseLong((String) map.get("id"));
                    int parseInt = Integer.parseInt((String) map.get("event_type"));
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    ((pa0) this.whjgU).f6rOkeW(parseLong, System.currentTimeMillis(), parseInt);
                    return;
                } catch (NumberFormatException unused3) {
                    s90.whjgU();
                    return;
                }
            case 4:
                qc qcVar = PoseTrack_tc.MJccBRGxk;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    bbMhSW bbmhsw3 = bbMhSW.pCMOplmOO;
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("request_origin", "inspector_ooct");
                    EOjDpU eOjDpU2 = new EOjDpU((kvO9QgP) new kvO9QgP(1).x54gS(bundle2));
                    String str3 = (String) map.get("adUnitId");
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "";
                    }
                    String str4 = (String) map.get("format");
                    String str5 = TextUtils.isEmpty(str4) ? "" : str4;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.xi6mp)).booleanValue()) {
                        boolean z2 = map.containsKey("isGamRequest") && ((String) map.get("isGamRequest")).equals("1");
                        if (z2) {
                            ZIdNUo zIdNUo = new ZIdNUo(1);
                            if (map.containsKey("keywords")) {
                                ArrayList ezDzCv6 = ezDzCv6((String) map.get("keywords"), "keywords");
                                int size = ezDzCv6.size();
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj3 = ezDzCv6.get(i6);
                                    i6++;
                                    ((HashSet) ((Graphics_Ss7vX8B) zIdNUo.ADIKda).ul9uLJUM).add((String) obj3);
                                }
                            }
                            zIdNUo.x54gS(whjgU(map));
                            if (map.containsKey("customTargeting")) {
                                try {
                                    JSONObject jSONObject = new JSONObject((String) map.get("customTargeting"));
                                    Iterator<String> keys = jSONObject.keys();
                                    while (keys.hasNext()) {
                                        String next = keys.next();
                                        zIdNUo.PnSrZ3uQZ(next, jSONObject.getString(next));
                                    }
                                } catch (JSONException e) {
                                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OutOfContextTestingGmsgHandler.generateAdManagerAdRequest", e);
                                }
                            }
                            if (map.containsKey("contentUrl") && !TextUtils.isEmpty((CharSequence) map.get("contentUrl"))) {
                                zIdNUo.iOwM6EM((String) map.get("contentUrl"));
                            }
                            if (map.containsKey("neighboringContentUrlStrings")) {
                                zIdNUo.uvZhFkX(ezDzCv6((String) map.get("neighboringContentUrlStrings"), "neighboringContentUrlStrings"));
                            }
                            if (map.containsKey("requestAgent")) {
                                ((Graphics_Ss7vX8B) zIdNUo.ADIKda).yzolvGg = (String) map.get("requestAgent");
                            }
                            if (map.containsKey("publisherProvidedId")) {
                                ((Graphics_Ss7vX8B) zIdNUo.ADIKda).ETXmI = (String) map.get("publisherProvidedId");
                            }
                            if (map.containsKey("categoryExclusions")) {
                                ArrayList ezDzCv62 = ezDzCv6((String) map.get("categoryExclusions"), "categoryExclusions");
                                int size2 = ezDzCv62.size();
                                int i7 = 0;
                                while (i7 < size2) {
                                    Object obj4 = ezDzCv62.get(i7);
                                    i7++;
                                    ((HashSet) ((Graphics_Ss7vX8B) zIdNUo.ADIKda).ADIKda).add((String) obj4);
                                }
                            }
                            eOjDpU = new SDTsEJ(zIdNUo);
                        } else {
                            kvO9QgP kvo9qgp = new kvO9QgP(1);
                            if (map.containsKey("keywords")) {
                                ArrayList ezDzCv63 = ezDzCv6((String) map.get("keywords"), "keywords");
                                int size3 = ezDzCv63.size();
                                int Ads_i8 = 0;
                                while (Ads_i8 < size3) {
                                    Object obj5 = ezDzCv63.get(Ads_i8);
                                    Ads_i8++;
                                    ((HashSet) ((Graphics_Ss7vX8B) kvo9qgp.ADIKda).ul9uLJUM).add((String) obj5);
                                }
                            }
                            kvo9qgp.x54gS(whjgU(map));
                            if (map.containsKey("customTargeting")) {
                                try {
                                    JSONObject jSONObject2 = new JSONObject((String) map.get("customTargeting"));
                                    Iterator<String> keys2 = jSONObject2.keys();
                                    while (keys2.hasNext()) {
                                        String next2 = keys2.next();
                                        kvo9qgp.PnSrZ3uQZ(next2, jSONObject2.getString(next2));
                                    }
                                } catch (JSONException e2) {
                                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OutOfContextTestingGmsgHandler.generateAdMobAdRequest", e2);
                                }
                            }
                            if (map.containsKey("contentUrl") && !TextUtils.isEmpty((CharSequence) map.get("contentUrl"))) {
                                kvo9qgp.iOwM6EM((String) map.get("contentUrl"));
                            }
                            if (map.containsKey("neighboringContentUrlStrings")) {
                                kvo9qgp.uvZhFkX(ezDzCv6((String) map.get("neighboringContentUrlStrings"), "neighboringContentUrlStrings"));
                            }
                            if (map.containsKey("requestAgent")) {
                                ((Graphics_Ss7vX8B) kvo9qgp.ADIKda).yzolvGg = (String) map.get("requestAgent");
                            }
                            eOjDpU = new EOjDpU(kvo9qgp);
                        }
                        eOjDpU2 = eOjDpU;
                        String str6 = (String) map.get("width");
                        String str7 = (String) map.get("height");
                        if (TextUtils.isEmpty(str6) || TextUtils.isEmpty(str7)) {
                            bbmhsw2 = bbMhSW.pCMOplmOO;
                        } else {
                            try {
                                bbmhsw = new bbMhSW(Integer.parseInt(str6), Integer.parseInt(str7));
                            } catch (NumberFormatException e3) {
                                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OutOfContextTestingGmsgHandler.generateAdSize", e3);
                                bbmhsw2 = bbMhSW.pCMOplmOO;
                            }
                            if (!map.containsKey("clickToExpandRequested") || map.containsKey("customControlsRequested") || map.containsKey("startMuted")) {
                                cl5Ig7uSJ cl5ig7usj = new cl5Ig7uSJ();
                                cl5ig7usj.f6rOkeW = true;
                                cl5ig7usj.whjgU = false;
                                cl5ig7usj.ezDzCv6 = false;
                                if (map.containsKey("startMuted")) {
                                    cl5ig7usj.f6rOkeW = ((String) map.get("startMuted")).equals("1");
                                }
                                if (map.containsKey("customControlsRequested")) {
                                    cl5ig7usj.whjgU = ((String) map.get("customControlsRequested")).equals("1");
                                }
                                if (map.containsKey("clickToExpandRequested")) {
                                    cl5ig7usj.ezDzCv6 = ((String) map.get("clickToExpandRequested")).equals("1");
                                }
                                ese10m = new eSe10M(cl5ig7usj);
                            } else {
                                ese10m = null;
                            }
                            if (!map.containsKey("customMuteThisAdRequested") || map.containsKey("disableImageLoading") || map.containsKey("mediaAspectRatio") || map.containsKey("preferredAdChoicesPosition") || map.containsKey("shouldRequestMultipleImages") || (ese10m != null && str5.equals("NATIVE"))) {
                                yI89mjw yi89mjw2 = new yI89mjw();
                                if (map.containsKey("disableImageLoading")) {
                                    yi89mjw2.f6rOkeW = ((String) map.get("disableImageLoading")).equals("1");
                                }
                                if (map.containsKey("mediaAspectRatio")) {
                                    String str8 = (String) map.get("mediaAspectRatio");
                                    if (!TextUtils.isEmpty(str8)) {
                                        try {
                                            yi89mjw2.whjgU = Integer.parseInt(str8);
                                        } catch (NumberFormatException e4) {
                                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OutOfContextTestingGmsgHandler.generateNativeAdOptionsBuilder.mediaAspectRatio", e4);
                                        }
                                    }
                                }
                                if (map.containsKey("shouldRequestMultipleImages")) {
                                    yi89mjw2.ezDzCv6 = ((String) map.get("shouldRequestMultipleImages")).equals("1");
                                }
                                if (map.containsKey("preferredAdChoicesPosition")) {
                                    String str9 = (String) map.get("preferredAdChoicesPosition");
                                    if (!TextUtils.isEmpty(str9)) {
                                        try {
                                            yi89mjw2.ul9uLJUM = Integer.parseInt(str9);
                                        } catch (NumberFormatException e5) {
                                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("OutOfContextTestingGmsgHandler.generateNativeAdOptionsBuilder.preferredAdChoicesPosition", e5);
                                        }
                                    }
                                }
                                if (map.containsKey("customMuteThisAdRequested")) {
                                    yi89mjw2.UgSSdblux = ((String) map.get("customMuteThisAdRequested")).equals("1");
                                }
                                if (ese10m != null) {
                                    yi89mjw2.l844Z = ese10m;
                                }
                                yi89mjw = new yI89mjw(yi89mjw2);
                                Ads_z = z2;
                            } else {
                                yi89mjw = null;
                                Ads_z = z2;
                            }
                        }
                        bbmhsw = bbmhsw2;
                        if (map.containsKey("clickToExpandRequested")) {
                        }
                        cl5Ig7uSJ cl5ig7usj2 = new cl5Ig7uSJ();
                        cl5ig7usj2.f6rOkeW = true;
                        cl5ig7usj2.whjgU = false;
                        cl5ig7usj2.ezDzCv6 = false;
                        if (map.containsKey("startMuted")) {
                        }
                        if (map.containsKey("customControlsRequested")) {
                        }
                        if (map.containsKey("clickToExpandRequested")) {
                        }
                        ese10m = new eSe10M(cl5ig7usj2);
                        if (map.containsKey("customMuteThisAdRequested")) {
                        }
                        yI89mjw yi89mjw22 = new yI89mjw();
                        if (map.containsKey("disableImageLoading")) {
                        }
                        if (map.containsKey("mediaAspectRatio")) {
                        }
                        if (map.containsKey("shouldRequestMultipleImages")) {
                        }
                        if (map.containsKey("preferredAdChoicesPosition")) {
                        }
                        if (map.containsKey("customMuteThisAdRequested")) {
                        }
                        if (ese10m != null) {
                        }
                        yi89mjw = new yI89mjw(yi89mjw22);
                        Ads_z = z2;
                    } else {
                        bbmhsw = bbmhsw3;
                        yi89mjw = null;
                        ese10m = null;
                        Ads_z = false;
                    }
                    String str10 = (String) map.get("action");
                    if (TextUtils.isEmpty(str10) || TextUtils.isEmpty(str3)) {
                        return;
                    }
                    if (str10.equals("load") && !TextUtils.isEmpty(str5)) {
                        UI_zb0 zb0Var = (UI_zb0) this.whjgU;
                        synchronized (zb0Var) {
                            try {
                                switch (str5.hashCode()) {
                                    case -1999289321:
                                        if (str5.equals("NATIVE")) {
                                            hchbQ hchbq = new hchbQ(zb0Var.HEa3aGKs(), str3);
                                            try {
                                                hchbq.whjgU.ICM9sxe(new Ads_mg(1, new MediaCodec_y40(zb0Var, 22, str3)));
                                            } catch (RemoteException unused4) {
                                                s90.AAWjF6fH(5);
                                            }
                                            try {
                                                hchbq.whjgU.yNIvh7A(new kt0(new yb0(zb0Var)));
                                            } catch (RemoteException unused5) {
                                                s90.AAWjF6fH(5);
                                            }
                                            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.xi6mp)).booleanValue() && yi89mjw != null) {
                                                hchbq.whjgU(yi89mjw);
                                            }
                                            hchbq.f6rOkeW().f6rOkeW(eOjDpU2);
                                            return;
                                        }
                                        return;
                                    case -1372958932:
                                        if (str5.equals("INTERSTITIAL")) {
                                            u0UCnMtVZ.f6rOkeW(zb0Var.HEa3aGKs(), str3, eOjDpU2, new wb0(zb0Var, str3));
                                        }
                                        return;
                                    case -428325382:
                                        if (str5.equals("APP_OPEN_AD")) {
                                            Ads_q9.f6rOkeW(zb0Var.HEa3aGKs(), str3, eOjDpU2, new ub0(zb0Var, str3, 0));
                                            return;
                                        }
                                        return;
                                    case 543046670:
                                        if (str5.equals("REWARDED")) {
                                            so.f6rOkeW(zb0Var.HEa3aGKs(), str3, eOjDpU2, new xb0(zb0Var, str3));
                                            return;
                                        }
                                        return;
                                    case 1854800829:
                                        if (str5.equals("REWARDED_INTERSTITIAL")) {
                                            yo.f6rOkeW(zb0Var.HEa3aGKs(), str3, eOjDpU2, new ub0(zb0Var, str3, 1));
                                            return;
                                        }
                                        return;
                                    case 1951953708:
                                        if (str5.equals("BANNER")) {
                                            qc qcVar2 = PoseTrack_tc.xi6mp;
                                            g5 g5Var2 = g5.l844Z;
                                            if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue() && Ads_z) {
                                                Context HEa3aGKs = zb0Var.HEa3aGKs();
                                                v81pwypyl = new aS5QdZz(HEa3aGKs);
                                                GLRender_Nah0nt.rGxYDgGQl(HEa3aGKs, "Context cannot be null");
                                            } else {
                                                v81pwypyl = new v81PWyPYL(zb0Var.HEa3aGKs());
                                            }
                                            v81pwypyl.setAdSize(bbmhsw);
                                            v81pwypyl.setAdUnitId(str3);
                                            v81pwypyl.setAdListener(new vb0(zb0Var, str3, v81pwypyl));
                                            if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue() && Ads_z && ese10m != null) {
                                                ((aS5QdZz) v81pwypyl).setVideoOptions(ese10m);
                                            }
                                            v81pwypyl.f6rOkeW(eOjDpU2);
                                            return;
                                        }
                                        return;
                                    default:
                                        return;
                                }
                            } finally {
                            }
                        }
                    }
                    if (str10.equals("show")) {
                        UI_zb0 zb0Var2 = (UI_zb0) this.whjgU;
                        synchronized (zb0Var2) {
                            try {
                                Ads_tb0 tb0Var = zb0Var2.ETXmI;
                                UI_zs zsVar2 = tb0Var.ETXmI;
                                if (zsVar2 != null && !zsVar2.kYyJL6z()) {
                                    activity = tb0Var.ETXmI.pCMOplmOO();
                                    break;
                                }
                                hashMap = zb0Var2.ADIKda;
                                obj2 = hashMap.get(str3);
                            } finally {
                            }
                            if (obj2 != null) {
                                qc qcVar3 = PoseTrack_tc.IFTc1ZGJ;
                                g5 g5Var3 = g5.l844Z;
                                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                                    if (!(obj2 instanceof Ads_q9)) {
                                        if (!(obj2 instanceof u0UCnMtVZ)) {
                                            if (!(obj2 instanceof so)) {
                                                if (obj2 instanceof yo) {
                                                }
                                                zb0Var2.hO8gI(UI_zb0.kcz1d(obj2));
                                                if (!(obj2 instanceof Ads_q9)) {
                                                    Ads_q9 q9Var = (Ads_q9) obj2;
                                                    try {
                                                        q9Var.f6rOkeW.R1vdR7EM7(new Pb4JcqXq(activity), q9Var.whjgU);
                                                    } catch (RemoteException PoseTrack_e6) {
                                                        s90.ADIKda(PoseTrack_e6, "#007 Could not call remote method.");
                                                    }
                                                    return;
                                                }
                                                if (obj2 instanceof u0UCnMtVZ) {
                                                    ((u0UCnMtVZ) obj2).whjgU(activity);
                                                    return;
                                                }
                                                if (obj2 instanceof so) {
                                                    ((so) obj2).whjgU(activity, UI_ap.v1apS);
                                                    return;
                                                }
                                                if (obj2 instanceof yo) {
                                                    yo yoVar = (yo) obj2;
                                                    to toVar = to.v1apS;
                                                    xo xoVar = yoVar.ezDzCv6;
                                                    xoVar.AAWjF6fH = toVar;
                                                    try {
                                                        jo joVar = yoVar.f6rOkeW;
                                                        if (joVar != null) {
                                                            joVar.WEXH8(xoVar);
                                                            joVar.P4R6v(new Pb4JcqXq(activity));
                                                        }
                                                    } catch (RemoteException e7) {
                                                        s90.ADIKda(e7, "#007 Could not call remote method.");
                                                    }
                                                    return;
                                                }
                                                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue() && ((obj2 instanceof v81PWyPYL) || (obj2 instanceof NativeAd))) {
                                                    Intent intent = new Intent();
                                                    Context HEa3aGKs2 = zb0Var2.HEa3aGKs();
                                                    intent.setClassName(HEa3aGKs2, "com.google.android.gms.ads.OutOfContextTestingActivity");
                                                    intent.putExtra("adUnit", str3);
                                                    UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                                                    UI_d22.rj2oTU(HEa3aGKs2, intent);
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                }
                                hashMap.remove(str3);
                                zb0Var2.hO8gI(UI_zb0.kcz1d(obj2));
                                if (!(obj2 instanceof Ads_q9)) {
                                }
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                lh lhVar = (lh) this.whjgU;
                String str11 = (String) map.get("action");
                if (!"grant".equals(str11)) {
                    if ("video_start".equals(str11)) {
                        lhVar.wZgCypW();
                        return;
                    } else {
                        if ("video_complete".equals(str11)) {
                            lhVar.rDKpR1();
                            return;
                        }
                        return;
                    }
                }
                try {
                    int parseInt2 = Integer.parseInt((String) map.get("amount"));
                    String str12 = (String) map.get("type");
                    if (!TextUtils.isEmpty(str12)) {
                        eoVar = new eo(str12, parseInt2);
                    }
                } catch (NumberFormatException unused6) {
                    int UI_i9 = s90.whjgU;
                    s90.AAWjF6fH(5);
                }
                lhVar.veVFw0SX(eoVar);
                return;
            case 6:
                if (!map.containsKey("text") || TextUtils.isEmpty((CharSequence) map.get("text"))) {
                    return;
                }
                s90.f6rOkeW("Opening Share Sheet with text: ".concat(String.valueOf((String) map.get("text"))));
                Intent intent2 = new Intent();
                intent2.setAction("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", (String) map.get("text"));
                if (map.containsKey("title")) {
                    intent2.putExtra("android.intent.extra.TITLE", (String) map.get("title"));
                }
                try {
                    UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                    UI_d22.rj2oTU((Context) this.whjgU, intent2);
                    return;
                } catch (RuntimeException e8) {
                    s90.AAWjF6fH(5);
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("ShareSheetGmsgHandler.onGmsg", e8);
                    return;
                }
            case 7:
                String str13 = (String) map.get("action");
                if (str13 == null) {
                    int i10 = s90.whjgU;
                    s90.HFMOOd6dn("Action missing from video GMSG.");
                    return;
                }
                if (str13.equals("src")) {
                    String str14 = (String) map.get("src");
                    if (str14 == null) {
                        int i11 = s90.whjgU;
                        s90.HFMOOd6dn("src missing from video GMSG.");
                        return;
                    } else {
                        zk zkVar = (zk) this.whjgU;
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("mediaUrl", str14);
                        ((pq) zkVar.AAWjF6fH).f6rOkeW(bundle3);
                        return;
                    }
                }
                return;
            case 8:
                if (map != null) {
                    String str15 = (String) map.get("height");
                    if (TextUtils.isEmpty(str15)) {
                        return;
                    }
                    try {
                        int parseInt3 = Integer.parseInt(str15);
                        Graphics_st stVar = (Graphics_st) this.whjgU;
                        synchronized (stVar) {
                            try {
                                if (stVar.vnhhF08tq != parseInt3) {
                                    stVar.vnhhF08tq = parseInt3;
                                    stVar.requestLayout();
                                }
                            } finally {
                            }
                        }
                        return;
                    } catch (Exception unused7) {
                        int i12 = s90.whjgU;
                        s90.AAWjF6fH(5);
                        return;
                    }
                }
                return;
            default:
                ((UI_n60) this.whjgU).whjgU.ul9uLJUM(map);
                return;
        }
    }
}
