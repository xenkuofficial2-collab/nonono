package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class fd0 extends BroadcastReceiver {
    public final t00 ezDzCv6;
    public BemFWjc f6rOkeW;
    public boolean whjgU = false;

    public fd0(Analytics_xm xmVar) {
        this.ezDzCv6 = xmVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            int i = Billing_xl.f6rOkeW;
            Log.isLoggable("ProxyBillingReceiver", 5);
            return;
        }
        Billing_xl.HFMOOd6dn("ProxyBillingReceiver", "Received intent action: ".concat(String.valueOf(intent.getAction())));
        boolean equals = Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
        t00 t00Var = this.ezDzCv6;
        if (equals) {
            if (!intent.hasExtra("RESPONSE_CODE")) {
                Log.isLoggable("ProxyBillingReceiver", 5);
                if (t00Var != null) {
                    ((Analytics_xm) t00Var).lfEweIeJ(null, intent.getLongExtra("billingClientTransactionId", 0L));
                    return;
                }
                return;
            }
            SPynTFN f6rOkeW = BemFWjc.f6rOkeW();
            f6rOkeW.whjgU = intent.getIntExtra("RESPONSE_CODE", 0);
            String stringExtra = intent.getStringExtra("DEBUG_MESSAGE");
            if (stringExtra == null) {
                stringExtra = "";
            }
            f6rOkeW.f6rOkeW = stringExtra;
            BemFWjc f6rOkeW2 = f6rOkeW.f6rOkeW();
            this.f6rOkeW = f6rOkeW2;
            if (t00Var != null) {
                ((Analytics_xm) t00Var).lfEweIeJ(f6rOkeW2, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
            "Unexpected broadcast action: ".concat(String.valueOf(intent.getAction()));
            Log.isLoggable("ProxyBillingReceiver", 5);
            return;
        }
        this.whjgU = true;
        if (t00Var != null) {
            long longExtra = intent.getLongExtra("billingClientTransactionId", 0L);
            Analytics_xm xmVar = (Analytics_xm) t00Var;
            try {
                fu1 K9OlLG = ju1.K9OlLG();
                K9OlLG.whjgU();
                ju1.O6GpiiET((ju1) K9OlLG.AAWjF6fH, 4);
                vt1 vt1Var = vt1.PLAY_BILLING_ACTIVITY_CREATED_ACTION;
                K9OlLG.whjgU();
                ju1.VqSO4Lt((ju1) K9OlLG.AAWjF6fH, vt1Var);
                ju1 ju1Var = (ju1) K9OlLG.f6rOkeW();
                ev1 qLct9R1Ik = gv1.qLct9R1Ik();
                nu1 nu1Var = (nu1) xmVar.AAWjF6fH;
                if (longExtra != 0) {
                    mu1 mu1Var = (mu1) nu1Var.ETXmI();
                    mu1Var.l844Z(longExtra);
                    nu1Var = (nu1) mu1Var.f6rOkeW();
                }
                qLct9R1Ik.ezDzCv6(nu1Var);
                qLct9R1Ik.whjgU();
                gv1.v1apS((gv1) qLct9R1Ik.AAWjF6fH, ju1Var);
                ((GLRender_NOXDWhz) xmVar.QVd7WzeM).LjzdkTaiR((gv1) qLct9R1Ik.f6rOkeW());
            } catch (Throwable unused) {
                Billing_xl.pCMOplmOO("BillingLogger");
            }
        }
    }
}
