package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Billing_ZC4A2b1qk {
    public final ArrayList ADIKda;
    public final String HFMOOd6dn;
    public final String UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final String l844Z;
    public final ArrayList pCMOplmOO;
    public final String ul9uLJUM;
    public final JSONObject whjgU;

    public Billing_ZC4A2b1qk(String str) {
        this.f6rOkeW = str;
        JSONObject jSONObject = new JSONObject(str);
        this.whjgU = jSONObject;
        String optString = jSONObject.optString("productId");
        this.ezDzCv6 = optString;
        String optString2 = jSONObject.optString("type");
        this.ul9uLJUM = optString2;
        if (TextUtils.isEmpty(optString)) {
            Analytics_hLre3N.wZgCypW("Product id cannot be empty.");
            throw null;
        }
        if (TextUtils.isEmpty(optString2)) {
            Analytics_hLre3N.wZgCypW("Product type cannot be empty.");
            throw null;
        }
        this.l844Z = jSONObject.optString("title");
        jSONObject.optString("name");
        jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.UgSSdblux = jSONObject.optString("skuDetailsToken");
        this.HFMOOd6dn = jSONObject.optString("serializedDocid");
        JSONArray optJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(new EcJip5(optJSONArray.getJSONObject(i)));
            }
            this.pCMOplmOO = arrayList;
        } else {
            this.pCMOplmOO = (optString2.equals("subs") || optString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject optJSONObject = this.whjgU.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray optJSONArray2 = this.whjgU.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                arrayList2.add(new VuecU(optJSONArray2.getJSONObject(i2)));
            }
            this.ADIKda = arrayList2;
            return;
        }
        if (optJSONObject == null) {
            this.ADIKda = null;
        } else {
            arrayList2.add(new VuecU(optJSONObject));
            this.ADIKda = arrayList2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Billing_ZC4A2b1qk) {
            return TextUtils.equals(this.f6rOkeW, ((Billing_ZC4A2b1qk) obj).f6rOkeW);
        }
        return false;
    }

    public final VuecU f6rOkeW() {
        ArrayList arrayList = this.ADIKda;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (VuecU) arrayList.get(0);
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    public final String toString() {
        String obj = this.whjgU.toString();
        String valueOf = String.valueOf(this.pCMOplmOO);
        StringBuilder sb = new StringBuilder("ProductDetails{jsonString='");
        x81uH1X.O6GpiiET(sb, this.f6rOkeW, "', parsedJson=", obj, ", productId='");
        sb.append(this.ezDzCv6);
        sb.append("', productType='");
        sb.append(this.ul9uLJUM);
        sb.append("', title='");
        sb.append(this.l844Z);
        sb.append("', productDetailsToken='");
        return x81uH1X.wZgCypW(sb, this.UgSSdblux, "', subscriptionOfferDetails=", valueOf, "}");
    }
}
