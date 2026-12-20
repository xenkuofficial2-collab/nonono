package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_Vf3bI implements Callable {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object ul9uLJUM;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ UI_Vf3bI(int i, Object obj, Object obj2, Object obj3) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ul9uLJUM = obj2;
        this.ezDzCv6 = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        UI_nn0 nn0Var;
        Bundle ezDzCv6;
        lrnaTp lrnatp;
        lrnaTp lrnatp2;
        WorkMgr_w0 w0Var;
        lrnaTp lrnatp3;
        int i;
        int i2;
        Bundle bundle;
        int i3 = this.f6rOkeW;
        int i4 = Token.COLON;
        boolean Ads_z = true;
        int i5 = 0;
        Exception exc = null;
        switch (i3) {
            case 0:
                Ads_gRs0vE grs0ve = (Ads_gRs0vE) this.whjgU;
                List<Uri> list = (List) this.ul9uLJUM;
                PXDHu pXDHu = (PXDHu) this.ezDzCv6;
                UI_a6 a6Var = grs0ve.ETXmI.whjgU;
                String ADIKda = a6Var != null ? a6Var.ADIKda(grs0ve.QVd7WzeM, (View) Pb4JcqXq.VyNX2(pXDHu), null) : "";
                if (TextUtils.isEmpty(ADIKda)) {
                    throw new Exception("Failed to get view signals.");
                }
                ArrayList arrayList = new ArrayList();
                for (Uri uri : list) {
                    if (Ads_gRs0vE.kcz1d(uri, grs0ve.j8bBm6Bc, grs0ve.Nz1TwXGk)) {
                        arrayList.add(Ads_gRs0vE.mtpd5pOCx(uri, "ms", ADIKda));
                    } else {
                        String valueOf = String.valueOf(uri);
                        int i6 = s90.whjgU;
                        s90.HFMOOd6dn("Not a Google URL: ".concat(valueOf));
                        arrayList.add(uri);
                    }
                }
                if (arrayList.isEmpty()) {
                    throw new Exception("Empty impression URLs result.");
                }
                return arrayList;
            case 1:
                Ads_gRs0vE grs0ve2 = (Ads_gRs0vE) this.whjgU;
                Uri uri2 = (Uri) this.ul9uLJUM;
                PXDHu pXDHu2 = (PXDHu) this.ezDzCv6;
                try {
                    uri2 = (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.zNSx0E)).booleanValue() || (nn0Var = grs0ve2.yzolvGg) == null) ? grs0ve2.ETXmI.whjgU(uri2, grs0ve2.QVd7WzeM, (View) Pb4JcqXq.VyNX2(pXDHu2), null) : nn0Var.f6rOkeW(uri2, grs0ve2.QVd7WzeM, (View) Pb4JcqXq.VyNX2(pXDHu2), null);
                } catch (d6 unused) {
                    int i7 = s90.whjgU;
                    s90.AAWjF6fH(5);
                }
                if (uri2.getQueryParameter("ms") != null) {
                    return uri2;
                }
                throw new Exception("Failed to append spam signals to click url.");
            case 2:
                Billing_rcvRrKq rcvrrkq = (Billing_rcvRrKq) this.whjgU;
                String str = (String) this.ul9uLJUM;
                String str2 = (String) this.ezDzCv6;
                try {
                    synchronized (rcvrrkq.f6rOkeW) {
                        lrnatp = rcvrrkq.ADIKda;
                    }
                    return lrnatp == null ? Billing_xl.ezDzCv6(Billing_l20.AAWjF6fH, Token.COLON) : ((Billing_avKq4M) lrnatp).owLafKR(rcvrrkq.HFMOOd6dn.getPackageName(), str, str2);
                } catch (DeadObjectException e) {
                    BemFWjc bemFWjc = Billing_l20.AAWjF6fH;
                    String f6rOkeW = j00.f6rOkeW(e);
                    ezDzCv6 = Billing_xl.ezDzCv6(bemFWjc, 5);
                    if (f6rOkeW != null) {
                        ezDzCv6.putString("ADDITIONAL_LOG_DETAILS", f6rOkeW);
                    }
                    return ezDzCv6;
                } catch (Exception e2) {
                    BemFWjc bemFWjc2 = Billing_l20.pCMOplmOO;
                    String f6rOkeW2 = j00.f6rOkeW(e2);
                    ezDzCv6 = Billing_xl.ezDzCv6(bemFWjc2, 5);
                    if (f6rOkeW2 != null) {
                        ezDzCv6.putString("ADDITIONAL_LOG_DETAILS", f6rOkeW2);
                    }
                    return ezDzCv6;
                }
            case 3:
                Billing_rcvRrKq rcvrrkq2 = (Billing_rcvRrKq) this.whjgU;
                UI_UCRH6ME ucrh6me = (UI_UCRH6ME) this.ul9uLJUM;
                z81 z81Var = (z81) this.ezDzCv6;
                try {
                    if (!rcvrrkq2.wDcZsq(PoseTrack_RG1xsfDXV.ezDzCv6)) {
                        BemFWjc bemFWjc3 = Billing_l20.AAWjF6fH;
                        rcvrrkq2.rj2oTU(2, 3, bemFWjc3);
                        ucrh6me.LjzdkTaiR(bemFWjc3);
                    } else if (TextUtils.isEmpty(z81Var.whjgU)) {
                        int Ads_i8 = Billing_xl.f6rOkeW;
                        Log.isLoggable("BillingClient", 5);
                        BemFWjc bemFWjc4 = Billing_l20.HFMOOd6dn;
                        rcvrrkq2.rj2oTU(26, 3, bemFWjc4);
                        ucrh6me.LjzdkTaiR(bemFWjc4);
                    } else if (rcvrrkq2.LyrUgTu) {
                        synchronized (rcvrrkq2.f6rOkeW) {
                            lrnatp2 = rcvrrkq2.ADIKda;
                        }
                        if (lrnatp2 == null) {
                            rcvrrkq2.LyrUgTu(ucrh6me, Billing_l20.AAWjF6fH, Token.COLON, null);
                        } else {
                            String packageName = rcvrrkq2.HFMOOd6dn.getPackageName();
                            String str3 = z81Var.whjgU;
                            String str4 = rcvrrkq2.ul9uLJUM;
                            long longValue = rcvrrkq2.wDcZsq.longValue();
                            int UI_i9 = Billing_xl.f6rOkeW;
                            Bundle bundle2 = new Bundle();
                            Billing_xl.whjgU(bundle2, str4, longValue);
                            Bundle czBZ9f = ((Billing_avKq4M) lrnatp2).czBZ9f(packageName, bundle2, str3);
                            ucrh6me.LjzdkTaiR(Billing_l20.f6rOkeW(Billing_xl.f6rOkeW("BillingClient", czBZ9f), Billing_xl.UgSSdblux("BillingClient", czBZ9f)));
                        }
                    } else {
                        BemFWjc bemFWjc5 = Billing_l20.f6rOkeW;
                        rcvrrkq2.rj2oTU(27, 3, bemFWjc5);
                        ucrh6me.LjzdkTaiR(bemFWjc5);
                    }
                } catch (DeadObjectException e3) {
                    rcvrrkq2.LyrUgTu(ucrh6me, Billing_l20.AAWjF6fH, 28, e3);
                } catch (Exception e4) {
                    rcvrrkq2.LyrUgTu(ucrh6me, Billing_l20.pCMOplmOO, 28, e4);
                }
                return null;
            case 4:
                Ads_gRs0vE grs0ve3 = (Ads_gRs0vE) this.whjgU;
                xp xpVar = (xp) this.ul9uLJUM;
                return grs0ve3.OK3eyrL(grs0ve3.QVd7WzeM, xpVar.ADIKda, xpVar.AAWjF6fH, xpVar.QVd7WzeM, xpVar.ETXmI, (Bundle) this.ezDzCv6);
            case 5:
                return Boolean.valueOf(((nz) this.whjgU).whjgU((String) this.ul9uLJUM, (JSONObject) this.ezDzCv6));
            case 6:
                Billing_rcvRrKq rcvrrkq3 = (Billing_rcvRrKq) this.whjgU;
                UI_ld9AgrP2i ld9agrp2i = (UI_ld9AgrP2i) this.ul9uLJUM;
                Ads_rg0 rg0Var = (Ads_rg0) this.ezDzCv6;
                if (!rcvrrkq3.wDcZsq(PoseTrack_RG1xsfDXV.ezDzCv6)) {
                    BemFWjc bemFWjc6 = Billing_l20.AAWjF6fH;
                    rcvrrkq3.rj2oTU(2, 7, bemFWjc6);
                    rk rkVar = km.AAWjF6fH;
                    mr mrVar = mr.yzolvGg;
                    bemFWjc6.getClass();
                    PoseTrack_fPHcPXCO fphcpxco = (PoseTrack_fPHcPXCO) ld9agrp2i.AAWjF6fH;
                    if (fphcpxco.qLct9R1Ik() instanceof xOWCxum) {
                        fphcpxco.resumeWith(new DataModel_yluye(bemFWjc6, mrVar));
                        return null;
                    }
                    return null;
                }
                if (rcvrrkq3.qLct9R1Ik) {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ((sGrcUYlZL) ((km) rg0Var.AAWjF6fH).get(0)).getClass();
                    km kmVar = (km) rg0Var.AAWjF6fH;
                    int size = kmVar.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            w0Var = new WorkMgr_w0(0, "", arrayList2, arrayList3);
                        } else {
                            int i11 = i10 + 20;
                            ArrayList arrayList4 = new ArrayList(kmVar.subList(i10, i11 > size ? size : i11));
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            int size2 = arrayList4.size();
                            for (int i12 = i5; i12 < size2; i12++) {
                                ((sGrcUYlZL) arrayList4.get(i12)).getClass();
                                arrayList5.add("keyflow_pro");
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putStringArrayList("ITEM_ID_LIST", arrayList5);
                            bundle3.putString("playBillingLibraryVersion", rcvrrkq3.ezDzCv6);
                            try {
                                synchronized (rcvrrkq3.f6rOkeW) {
                                    lrnatp3 = rcvrrkq3.ADIKda;
                                }
                                if (lrnatp3 == null) {
                                    w0Var = rcvrrkq3.pCMOplmOO(Billing_l20.AAWjF6fH, i4, exc);
                                } else {
                                    if (rcvrrkq3.rj2oTU) {
                                        rcvrrkq3.u7AVZt5.getClass();
                                    }
                                    rcvrrkq3.ETXmI();
                                    rcvrrkq3.ETXmI();
                                    rcvrrkq3.ETXmI();
                                    rcvrrkq3.ETXmI();
                                    int i13 = i11;
                                    Bundle Ia2SOCR = ((Billing_avKq4M) lrnatp3).Ia2SOCR(Ads_z != rcvrrkq3.rGxYDgGQl ? 17 : 20, rcvrrkq3.HFMOOd6dn.getPackageName(), "subs", bundle3, Billing_xl.ul9uLJUM(rcvrrkq3.ul9uLJUM, arrayList4, new QU1NFV(19), rcvrrkq3.wDcZsq.longValue()));
                                    if (Ia2SOCR == null) {
                                        w0Var = rcvrrkq3.pCMOplmOO(Billing_l20.VqSO4Lt, 44, null);
                                    } else if (Ia2SOCR.containsKey("DETAILS_LIST")) {
                                        ArrayList<String> stringArrayList = Ia2SOCR.getStringArrayList("DETAILS_LIST");
                                        if (stringArrayList == null) {
                                            w0Var = rcvrrkq3.pCMOplmOO(Billing_l20.VqSO4Lt, 46, null);
                                        } else {
                                            ArrayList arrayList6 = new ArrayList();
                                            int size3 = stringArrayList.size();
                                            int i14 = 0;
                                            while (i14 < size3) {
                                                try {
                                                    Billing_ZC4A2b1qk zC4A2b1qk = new Billing_ZC4A2b1qk(stringArrayList.get(i14));
                                                    Billing_xl.HFMOOd6dn("BillingClient", "Got product details: ".concat(zC4A2b1qk.toString()));
                                                    arrayList6.add(zC4A2b1qk);
                                                    i14++;
                                                    kmVar = kmVar;
                                                } catch (JSONException e5) {
                                                    w0Var = rcvrrkq3.pCMOplmOO(Billing_l20.f6rOkeW(6, "Error trying to decode SkuDetails."), 47, e5);
                                                }
                                            }
                                            km kmVar2 = kmVar;
                                            ArrayList<String> stringArrayList2 = Ia2SOCR.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                            new ArrayList();
                                            try {
                                                ArrayList arrayList7 = new ArrayList();
                                                if (stringArrayList2 != null) {
                                                    int size4 = stringArrayList2.size();
                                                    int i15 = 0;
                                                    while (i15 < size4) {
                                                        String str5 = stringArrayList2.get(i15);
                                                        i15++;
                                                        Qhoe72dI4 qhoe72dI4 = new Qhoe72dI4(str5);
                                                        Billing_xl.HFMOOd6dn("BillingClient", "Got unfetchedProduct: ".concat(qhoe72dI4.toString()));
                                                        arrayList7.add(qhoe72dI4);
                                                    }
                                                } else {
                                                    int size5 = arrayList4.size();
                                                    int i16 = 0;
                                                    while (i16 < size5) {
                                                        Object obj = arrayList4.get(i16);
                                                        i16++;
                                                        sGrcUYlZL sgrcuylzl = (sGrcUYlZL) obj;
                                                        int size6 = arrayList6.size();
                                                        int i17 = 0;
                                                        while (true) {
                                                            if (i17 < size6) {
                                                                Object obj2 = arrayList6.get(i17);
                                                                i17++;
                                                                Billing_ZC4A2b1qk zC4A2b1qk2 = (Billing_ZC4A2b1qk) obj2;
                                                                sgrcuylzl.getClass();
                                                                i = size5;
                                                                i2 = i13;
                                                                if (!"keyflow_pro".equals(zC4A2b1qk2.ezDzCv6) || !"subs".equals(zC4A2b1qk2.ul9uLJUM)) {
                                                                    size5 = i;
                                                                    i13 = i2;
                                                                }
                                                            } else {
                                                                i = size5;
                                                                i2 = i13;
                                                                JSONObject jSONObject = new JSONObject();
                                                                sgrcuylzl.getClass();
                                                                arrayList7.add(new Qhoe72dI4(jSONObject.put("productId", "keyflow_pro").put("type", "subs").put("statusCode", 0).toString()));
                                                            }
                                                        }
                                                        size5 = i;
                                                        i13 = i2;
                                                    }
                                                }
                                                int i18 = i13;
                                                arrayList2.addAll(arrayList6);
                                                arrayList3.addAll(arrayList7);
                                                kmVar = kmVar2;
                                                i10 = i18;
                                                i4 = Token.COLON;
                                                Ads_z = true;
                                                i5 = 0;
                                                exc = null;
                                            } catch (JSONException PoseTrack_e6) {
                                                w0Var = rcvrrkq3.pCMOplmOO(Billing_l20.f6rOkeW(6, "Error trying to decode SkuDetails."), 47, PoseTrack_e6);
                                            }
                                        }
                                    } else {
                                        int f6rOkeW3 = Billing_xl.f6rOkeW("BillingClient", Ia2SOCR);
                                        String UgSSdblux = Billing_xl.UgSSdblux("BillingClient", Ia2SOCR);
                                        if (f6rOkeW3 != 0) {
                                            BemFWjc f6rOkeW4 = Billing_l20.f6rOkeW(f6rOkeW3, UgSSdblux);
                                            PoseTrack_WFQv2VwP.efpUr(f6rOkeW3, "getSkuDetails() failed for queryProductDetailsAsync. Response code: ");
                                            w0Var = rcvrrkq3.pCMOplmOO(f6rOkeW4, 23, null);
                                        } else {
                                            w0Var = rcvrrkq3.pCMOplmOO(Billing_l20.f6rOkeW(6, UgSSdblux), 45, null);
                                        }
                                    }
                                }
                            } catch (DeadObjectException e7) {
                                w0Var = rcvrrkq3.pCMOplmOO(Billing_l20.AAWjF6fH, 43, e7);
                            } catch (Exception e8) {
                                w0Var = rcvrrkq3.pCMOplmOO(Billing_l20.pCMOplmOO, 43, e8);
                            }
                        }
                    }
                    BemFWjc f6rOkeW5 = Billing_l20.f6rOkeW(w0Var.AAWjF6fH, (String) w0Var.ETXmI);
                    ArrayList arrayList8 = (ArrayList) w0Var.QVd7WzeM;
                    PoseTrack_fPHcPXCO fphcpxco2 = (PoseTrack_fPHcPXCO) ld9agrp2i.AAWjF6fH;
                    if (fphcpxco2.qLct9R1Ik() instanceof xOWCxum) {
                        fphcpxco2.resumeWith(new DataModel_yluye(f6rOkeW5, arrayList8));
                    }
                } else {
                    int i19 = Billing_xl.f6rOkeW;
                    Log.isLoggable("BillingClient", 5);
                    BemFWjc bemFWjc7 = Billing_l20.K9OlLG;
                    rcvrrkq3.rj2oTU(20, 7, bemFWjc7);
                    rk rkVar2 = km.AAWjF6fH;
                    mr mrVar2 = mr.yzolvGg;
                    bemFWjc7.getClass();
                    PoseTrack_fPHcPXCO fphcpxco3 = (PoseTrack_fPHcPXCO) ld9agrp2i.AAWjF6fH;
                    if (fphcpxco3.qLct9R1Ik() instanceof xOWCxum) {
                        fphcpxco3.resumeWith(new DataModel_yluye(bemFWjc7, mrVar2));
                        return null;
                    }
                }
                return null;
            case 7:
                zMKNSE0bB zmknse0bb = (zMKNSE0bB) this.whjgU;
                vo0 vo0Var = (vo0) this.ul9uLJUM;
                Bundle bundle4 = (Bundle) this.ezDzCv6;
                Bundle bundle5 = (Bundle) vo0Var.QVd7WzeM.get();
                String str6 = (String) ((h2YQEP) ((jr1) zmknse0bb.HFMOOd6dn).ul9uLJUM()).get();
                boolean z2 = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ezTY0)).booleanValue() && ((ms1) zmknse0bb.AAWjF6fH).rGxYDgGQl();
                String str7 = (String) zmknse0bb.pCMOplmOO;
                return new pn(bundle5, (vQk05GH) zmknse0bb.whjgU, (ApplicationInfo) zmknse0bb.ezDzCv6, (String) zmknse0bb.ul9uLJUM, (ArrayList) zmknse0bb.l844Z, (PackageInfo) zmknse0bb.UgSSdblux, str6, str7, null, null, z2, ((mn0) zmknse0bb.QVd7WzeM).f6rOkeW(), bundle4);
            case 8:
                qn qnVar = (qn) ((vo0) this.whjgU).QVd7WzeM.get();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue() && (bundle = ((pn) this.ul9uLJUM).O6GpiiET) != null) {
                    bundle.putLong("get-ad-dictionary-sdkcore-start", qnVar.AAWjF6fH);
                    bundle.putLong("get-ad-dictionary-sdkcore-end", qnVar.QVd7WzeM);
                }
                return new od0((JSONObject) ((vo0) this.ezDzCv6).QVd7WzeM.get(), qnVar);
            case 9:
                vj0 vj0Var = lk0.AAWjF6fH;
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList9 = (ArrayList) this.whjgU;
                int size7 = arrayList9.size();
                while (i5 < size7) {
                    Object obj3 = arrayList9.get(i5);
                    i5++;
                    h2YQEP h2yqep = (h2YQEP) obj3;
                    if (((JSONObject) h2yqep.get()) != null) {
                        jSONArray.put(h2yqep.get());
                    }
                }
                String str8 = (String) this.ezDzCv6;
                Bundle bundle6 = (Bundle) this.ul9uLJUM;
                if (jSONArray.length() != 0) {
                    return new vj0(jSONArray.toString(), bundle6, str8);
                }
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.V6BxoNN8m)).booleanValue()) {
                    return new vj0(new JSONArray().toString(), bundle6, str8);
                }
                return null;
            case 10:
                ((i01) this.whjgU).f6rOkeW.f6rOkeW((hx0) this.ul9uLJUM, null, (byte[]) this.ezDzCv6);
                return null;
            default:
                WorkMgr_ODfsaj.QVd7WzeM(((ns1) this.whjgU).ezDzCv6, (EOjDpU) this.ul9uLJUM, (zt1) this.ezDzCv6);
                return Boolean.TRUE;
        }
    }
}
