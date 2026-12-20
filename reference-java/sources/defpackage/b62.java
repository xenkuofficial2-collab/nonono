package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class b62 extends BroadcastReceiver {
    public final /* synthetic */ NcFkgVSma ezDzCv6;
    public boolean f6rOkeW;
    public final boolean whjgU;

    public b62(NcFkgVSma ncFkgVSma, boolean Ads_z) {
        this.ezDzCv6 = ncFkgVSma;
        this.whjgU = Ads_z;
    }

    public final synchronized void f6rOkeW(Context context, IntentFilter intentFilter) {
        try {
            if (this.f6rOkeW) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.whjgU ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f6rOkeW = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0231  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        vt1 vt1Var;
        BemFWjc l844Z;
        long j;
        ArrayList arrayList;
        BemFWjc bemFWjc;
        int intValue;
        String action = intent.getAction();
        int hashCode = action.hashCode();
        vt1 vt1Var2 = vt1.LOCAL_PURCHASES_UPDATED_ACTION;
        vt1 vt1Var3 = vt1.PURCHASES_UPDATED_ACTION;
        vt1 vt1Var4 = vt1.ALTERNATIVE_BILLING_ACTION;
        if (hashCode == -1484087650) {
            if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
                vt1Var = vt1Var3;
            }
            vt1Var = vt1.BROADCAST_ACTION_UNSPECIFIED;
        } else if (hashCode != -337612916) {
            if (hashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                vt1Var = vt1Var4;
            }
            vt1Var = vt1.BROADCAST_ACTION_UNSPECIFIED;
        } else {
            if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                vt1Var = vt1Var2;
            }
            vt1Var = vt1.BROADCAST_ACTION_UNSPECIFIED;
        }
        int i = (vt1Var.equals(vt1Var2) || vt1Var.equals(vt1Var4)) ? 2 : vt1Var.equals(vt1Var3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        NcFkgVSma ncFkgVSma = this.ezDzCv6;
        if (extras == null) {
            int i2 = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingBroadcastManager", 5);
            t00 t00Var = (t00) ncFkgVSma.f6rOkeW;
            BemFWjc bemFWjc2 = Billing_l20.pCMOplmOO;
            ((Analytics_xm) t00Var).LyrUgTu(j00.whjgU(11, i, bemFWjc2, null, vt1Var));
            if (((BillingSubscriptionManager) ncFkgVSma.ul9uLJUM) != null) {
                BillingSubscriptionManager.ul9uLJUM(bemFWjc2, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i3 = Billing_xl.f6rOkeW;
            SPynTFN f6rOkeW = BemFWjc.f6rOkeW();
            f6rOkeW.whjgU = Billing_xl.f6rOkeW("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                Log.isLoggable("BillingBroadcastManager", 5);
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    Billing_xl.HFMOOd6dn("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    intValue = ((Integer) obj).intValue();
                    f6rOkeW.ezDzCv6 = intValue;
                    f6rOkeW.f6rOkeW = Billing_xl.UgSSdblux("BillingBroadcastManager", intent.getExtras());
                    l844Z = f6rOkeW.f6rOkeW();
                } else {
                    "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName());
                    Log.isLoggable("BillingBroadcastManager", 5);
                }
            }
            intValue = 0;
            f6rOkeW.ezDzCv6 = intValue;
            f6rOkeW.f6rOkeW = Billing_xl.UgSSdblux("BillingBroadcastManager", intent.getExtras());
            l844Z = f6rOkeW.f6rOkeW();
        } else {
            l844Z = Billing_xl.l844Z(intent, "BillingBroadcastManager");
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean Ads_z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!vt1Var.equals(vt1Var3) && !vt1Var.equals(vt1Var2)) {
            if (vt1Var.equals(vt1Var4)) {
                if (l844Z.f6rOkeW != 0) {
                    whjgU(extras, l844Z, i, vt1Var, j2, Ads_z);
                    BillingSubscriptionManager zrEd35 = (BillingSubscriptionManager) ncFkgVSma.ul9uLJUM;
                    rk rkVar = km.AAWjF6fH;
                    mr mrVar = mr.yzolvGg;
                    zrEd35.getClass();
                    BillingSubscriptionManager.ul9uLJUM(l844Z, mrVar);
                    return;
                }
                ncFkgVSma.getClass();
                Log.isLoggable("BillingBroadcastManager", 5);
                t00 t00Var2 = (t00) ncFkgVSma.f6rOkeW;
                BemFWjc bemFWjc3 = Billing_l20.pCMOplmOO;
                ((Analytics_xm) t00Var2).wG8XtF(j00.whjgU(Token.TYPEOFNAME, i, bemFWjc3, null, vt1Var), j2, Ads_z);
                BillingSubscriptionManager zrEd352 = (BillingSubscriptionManager) ncFkgVSma.ul9uLJUM;
                rk rkVar2 = km.AAWjF6fH;
                mr mrVar2 = mr.yzolvGg;
                zrEd352.getClass();
                BillingSubscriptionManager.ul9uLJUM(bemFWjc3, mrVar2);
                return;
            }
            return;
        }
        ip ipVar = (ip) ncFkgVSma.HFMOOd6dn;
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            PxXg4w ADIKda = Billing_xl.ADIKda(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"), ipVar);
            if (ADIKda == null) {
                Billing_xl.HFMOOd6dn("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
                if (l844Z.f6rOkeW != 0) {
                    t00 t00Var3 = (t00) ncFkgVSma.f6rOkeW;
                    lt1 ezDzCv6 = j00.ezDzCv6(i, vt1Var);
                    Analytics_xm xmVar = (Analytics_xm) t00Var3;
                    xmVar.getClass();
                    try {
                        it1 it1Var = (it1) ezDzCv6.ETXmI();
                        wu1 wu1Var = (wu1) ezDzCv6.qLct9R1Ik().ETXmI();
                        wu1Var.whjgU();
                        dv1.VqSO4Lt((dv1) wu1Var.AAWjF6fH, Ads_z);
                        it1Var.whjgU();
                        lt1.rGxYDgGQl((lt1) it1Var.AAWjF6fH, (dv1) wu1Var.f6rOkeW());
                        lt1 lt1Var = (lt1) it1Var.f6rOkeW();
                        nu1 nu1Var = (nu1) xmVar.AAWjF6fH;
                        if (j2 != j) {
                            mu1 mu1Var = (mu1) nu1Var.ETXmI();
                            mu1Var.l844Z(j2);
                            nu1Var = (nu1) mu1Var.f6rOkeW();
                        }
                        xmVar.BeCsUfuE(lt1Var, nu1Var);
                    } catch (Throwable unused) {
                        Billing_xl.pCMOplmOO("BillingLogger");
                    }
                    bemFWjc = l844Z;
                } else {
                    bemFWjc = l844Z;
                    whjgU(extras, bemFWjc, i, vt1Var, j2, Ads_z);
                }
                ((BillingSubscriptionManager) ncFkgVSma.ul9uLJUM).getClass();
                BillingSubscriptionManager.ul9uLJUM(bemFWjc, arrayList);
            }
            arrayList2.add(ADIKda);
        } else {
            j = 0;
            Billing_xl.HFMOOd6dn("BillingHelper", "Found purchase list Ads_of " + stringArrayList.size() + " items");
            for (int i4 = 0; i4 < stringArrayList.size() && i4 < stringArrayList2.size(); i4++) {
                PxXg4w ADIKda2 = Billing_xl.ADIKda(stringArrayList.get(i4), stringArrayList2.get(i4), ipVar);
                if (ADIKda2 != null) {
                    arrayList2.add(ADIKda2);
                }
            }
        }
        arrayList = arrayList2;
        if (l844Z.f6rOkeW != 0) {
        }
        ((BillingSubscriptionManager) ncFkgVSma.ul9uLJUM).getClass();
        BillingSubscriptionManager.ul9uLJUM(bemFWjc, arrayList);
    }

    public final void whjgU(Bundle bundle, BemFWjc bemFWjc, int i, vt1 vt1Var, long j, boolean Ads_z) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            NcFkgVSma ncFkgVSma = this.ezDzCv6;
            if (byteArray != null) {
                ((Analytics_xm) ((t00) ncFkgVSma.f6rOkeW)).wG8XtF(ft1.rGxYDgGQl(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j, Ads_z);
            } else {
                ((Analytics_xm) ((t00) ncFkgVSma.f6rOkeW)).wG8XtF(j00.whjgU(23, i, bemFWjc, null, vt1Var), j, Ads_z);
            }
        } catch (Throwable unused) {
            int i2 = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingBroadcastManager", 5);
        }
    }
}
