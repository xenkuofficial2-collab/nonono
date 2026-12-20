package defpackage;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.Arrays;
import java.util.Objects;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class zp extends oJAT1m {
    public final il AAWjF6fH;
    public final int ETXmI;
    public final Boolean QVd7WzeM;
    public final /* synthetic */ Billing_rcvRrKq yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zp(Billing_rcvRrKq rcvrrkq, il ilVar, Boolean bool, int i) {
        super("com.android.vending.billing.IInAppBillingInitializeCallback", 2);
        Objects.requireNonNull(rcvrrkq);
        this.yzolvGg = rcvrrkq;
        this.AAWjF6fH = ilVar;
        this.QVd7WzeM = bool;
        this.ETXmI = i;
    }

    public final void MknLd6D(il ilVar, BemFWjc bemFWjc, int i, boolean Ads_z, String str, int i2) {
        this.yzolvGg.efpUr(0);
        ilVar.whjgU(bemFWjc, i, str, Ads_z, i2);
        ilVar.ul9uLJUM(bemFWjc);
    }

    @Override // defpackage.oJAT1m
    public final boolean ZcicS(Parcel parcel, int i) {
        ip ipVar;
        if (i != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) r1.f6rOkeW(parcel);
        int dataAvail = parcel.dataAvail();
        if (dataAvail > 0) {
            throw new BadParcelableException(lwH0w.pCMOplmOO(dataAvail, "Parcel data not fully consumed, unread size: "));
        }
        if (bundle == null) {
            int i2 = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingClient", 5);
            MknLd6D(this.AAWjF6fH, Billing_l20.pCMOplmOO, Token.DO, this.QVd7WzeM.booleanValue(), null, this.ETXmI);
            return true;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            int i3 = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingClient", 5);
            MknLd6D(this.AAWjF6fH, Billing_l20.pCMOplmOO, Token.FINALLY, this.QVd7WzeM.booleanValue(), null, this.ETXmI);
            return true;
        }
        if (bundle.getInt("RESPONSE_CODE") != 0) {
            MknLd6D(this.AAWjF6fH, Billing_l20.f6rOkeW(bundle.getInt("RESPONSE_CODE"), bundle.getString("DEBUG_MESSAGE", "")), 130, this.QVd7WzeM.booleanValue(), lwH0w.pCMOplmOO(bundle.getInt("RESPONSE_CODE"), "Response code from Phonesky: "), this.ETXmI);
            return true;
        }
        if (!bundle.containsKey("BILLING_API_VERSION_KEY")) {
            int i4 = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingClient", 5);
            MknLd6D(this.AAWjF6fH, Billing_l20.pCMOplmOO, Token.CATCH, this.QVd7WzeM.booleanValue(), null, this.ETXmI);
            return true;
        }
        int i5 = bundle.getInt("BILLING_API_VERSION_KEY");
        Billing_rcvRrKq rcvrrkq = this.yzolvGg;
        Billing_rcvRrKq.wZgCypW(rcvrrkq, i5);
        rcvrrkq.QVd7WzeM = i5 >= 3;
        Bundle bundle2 = bundle.getBundle("EXPERIMENT_VALUES_KEY");
        if (bundle2 != null) {
            try {
                bundle2.getBoolean("DELEGATION_API_ENABLED_KEY");
            } catch (Throwable unused) {
                "Error reading EnableDelegationApi experiment flag: ".concat(bundle2.toString());
                Billing_xl.pCMOplmOO("BillingClient");
            }
            try {
                PoseTrack_RG1xsfDXV.whjgU = bundle2.getLong("AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable unused2) {
                "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: ".concat(bundle2.toString());
                Billing_xl.pCMOplmOO("BillingClient");
            }
            try {
                PoseTrack_RG1xsfDXV.ezDzCv6 = bundle2.getLong("AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable unused3) {
                "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: ".concat(bundle2.toString());
                Billing_xl.pCMOplmOO("BillingClient");
            }
            try {
                PoseTrack_RG1xsfDXV.ul9uLJUM = bundle2.getInt("AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY");
            } catch (Throwable unused4) {
                "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: ".concat(bundle2.toString());
                Billing_xl.pCMOplmOO("BillingClient");
            }
            try {
                PoseTrack_RG1xsfDXV.l844Z = bundle2.getBoolean("ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK");
            } catch (Throwable unused5) {
                "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: ".concat(bundle2.toString());
                Billing_xl.pCMOplmOO("BillingClient");
            }
        }
        Bundle bundle3 = bundle.getBundle("ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY");
        if (bundle3 != null) {
            Object[] objArr = new Object[4];
            int i6 = 0;
            for (qh0 qh0Var : qh0.values()) {
                if (bundle3.getBoolean(qh0Var.name(), false)) {
                    int length = objArr.length;
                    int i7 = i6 + 1;
                    int VqSO4Lt = EffectDef_GrA1D9F.VqSO4Lt(length, i7);
                    if (VqSO4Lt > length) {
                        objArr = Arrays.copyOf(objArr, VqSO4Lt);
                    }
                    objArr[i6] = qh0Var;
                    i6 = i7;
                }
            }
            Billing_rcvRrKq rcvrrkq2 = this.yzolvGg;
            if (i6 == 0) {
                ipVar = ru.qLct9R1Ik;
            } else if (i6 != 1) {
                ipVar = ip.VqSO4Lt(i6, objArr);
                ipVar.size();
            } else {
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                ipVar = new ov(obj);
            }
            rcvrrkq2.efpUr = ipVar;
            if (rcvrrkq2.UgSSdblux != null) {
                rcvrrkq2.UgSSdblux.HFMOOd6dn = rcvrrkq2.efpUr;
            }
        }
        Billing_rcvRrKq rcvrrkq3 = this.yzolvGg;
        if (rcvrrkq3.ETXmI < 3) {
            int Ads_i8 = Billing_xl.f6rOkeW;
            Log.isLoggable("BillingClient", 5);
            MknLd6D(this.AAWjF6fH, Billing_l20.whjgU, 36, this.QVd7WzeM.booleanValue(), null, this.ETXmI);
        } else {
            il ilVar = this.AAWjF6fH;
            Boolean bool = this.QVd7WzeM;
            int UI_i9 = this.ETXmI;
            boolean booleanValue = bool.booleanValue();
            Billing_rcvRrKq.K9OlLG(rcvrrkq3, 0);
            synchronized (rcvrrkq3.f6rOkeW) {
                try {
                    if (rcvrrkq3.whjgU != 3) {
                        ilVar.ezDzCv6(UI_i9, booleanValue);
                        ilVar.ul9uLJUM(Billing_l20.ADIKda);
                    }
                } finally {
                }
            }
        }
        return true;
    }
}
