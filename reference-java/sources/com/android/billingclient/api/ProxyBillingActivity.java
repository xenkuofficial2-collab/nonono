package com.android.billingclient.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.Log;
import defpackage.BemFWjc;
import defpackage.SPynTFN;
import defpackage.fd0;
import defpackage.j00;
import defpackage.mu1;
import defpackage.nu1;
import defpackage.qv1;
import defpackage.sv1;
import defpackage.v9PYFr2V;
import defpackage.vt1;
import defpackage.xl;
import defpackage.xm;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public class ProxyBillingActivity extends Activity {
    public boolean AAWjF6fH;
    public ResultReceiver ADIKda;
    public int ETXmI;
    public xm K9OlLG;
    public boolean LyrUgTu;
    public boolean QVd7WzeM;
    public fd0 wZgCypW;
    public long yzolvGg;

    public static int f6rOkeW(Intent intent, int i) {
        if (intent == null) {
            return i != -1 ? i != 0 ? i != 3 ? i != 4 ? Token.ELSE : Token.IF : Token.IMPORT : Token.EXPORT : Token.FUNCTION;
        }
        if (intent.getExtras() == null) {
            return 22;
        }
        if (i == 5) {
            return Token.JSR;
        }
        return 1;
    }

    public final Intent ezDzCv6() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0015, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r12 == null) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x004d, code lost:
    
        if (r12 == null) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0039  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        fd0 fd0Var;
        Intent ezDzCv6;
        int i3;
        ResultReceiver resultReceiver;
        super.onActivityResult(i, i2, intent);
        if (i != 100) {
            if (i != 110) {
                if (i == 101) {
                    int i4 = xl.f6rOkeW;
                    if (intent == null) {
                        Log.isLoggable("ProxyBillingActivity", 5);
                        intent = null;
                    } else {
                        Bundle extras = intent.getExtras();
                        if (extras == null) {
                            Log.isLoggable("ProxyBillingActivity", 5);
                        } else {
                            i3 = extras.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
                            resultReceiver = this.ADIKda;
                            if (resultReceiver != null) {
                                resultReceiver.send(i3, intent == null ? null : intent.getExtras());
                            }
                        }
                    }
                    i3 = 0;
                    resultReceiver = this.ADIKda;
                    if (resultReceiver != null) {
                    }
                } else {
                    int i5 = xl.f6rOkeW;
                    Log.isLoggable("ProxyBillingActivity", 5);
                }
                this.AAWjF6fH = false;
                fd0Var = this.wZgCypW;
                if (fd0Var != null) {
                    fd0Var.f6rOkeW = null;
                }
                finish();
            }
        }
        int i6 = xl.l844Z(intent, "ProxyBillingActivity").f6rOkeW;
        int i7 = -1;
        if (i2 == -1) {
            if (i6 != 0) {
                i2 = -1;
            }
            if (true == z) {
                Log.isLoggable("ProxyBillingActivity", 5);
            } else if (intent.getExtras() == null) {
                Log.isLoggable("ProxyBillingActivity", 5);
            }
            if (v9PYFr2V.f6rOkeW(f6rOkeW(intent, i7), 1)) {
                ezDzCv6 = whjgU(this.yzolvGg, f6rOkeW(intent, i7), intent == null);
            } else {
                String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    Intent intent2 = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intent2.setPackage(getApplicationContext().getPackageName());
                    intent2.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intent2.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    ezDzCv6 = intent2;
                } else {
                    ezDzCv6 = ezDzCv6();
                    ezDzCv6.putExtras(intent.getExtras());
                    ezDzCv6.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                ezDzCv6.putExtra("billingClientTransactionId", this.yzolvGg);
                ezDzCv6.putExtra("wasServiceAutoReconnected", this.LyrUgTu);
            }
            if (i == 110) {
                ezDzCv6.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(ezDzCv6);
            this.AAWjF6fH = false;
            fd0Var = this.wZgCypW;
            if (fd0Var != null) {
            }
            finish();
        }
        Log.isLoggable("ProxyBillingActivity", 5);
        i7 = i2;
        if (true == z) {
        }
        if (v9PYFr2V.f6rOkeW(f6rOkeW(intent, i7), 1)) {
        }
        if (i == 110) {
        }
        sendBroadcast(ezDzCv6);
        this.AAWjF6fH = false;
        fd0Var = this.wZgCypW;
        if (fd0Var != null) {
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        PendingIntent pendingIntent;
        Bundle bundle2;
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        Bundle bundle3;
        ActivityOptions pendingIntentBackgroundActivityStartMode2;
        super.onCreate(bundle);
        if (!(bundle == null ? getIntent() == null ? false : getIntent().hasExtra("IN_APP_MESSAGE_INTENT") : bundle.containsKey("in_app_message_result_receiver"))) {
            try {
                i = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                xl.pCMOplmOO("ProxyBillingActivity");
                i = -1;
            }
            if (this.K9OlLG == null) {
                Context applicationContext = getApplicationContext();
                mu1 nccOKIk2y = nu1.nccOKIk2y();
                nccOKIk2y.HFMOOd6dn(getPackageName());
                nccOKIk2y.pCMOplmOO();
                nccOKIk2y.ul9uLJUM(i);
                nccOKIk2y.ezDzCv6(Build.VERSION.SDK_INT);
                nccOKIk2y.UgSSdblux();
                this.K9OlLG = new xm(applicationContext, (nu1) nccOKIk2y.f6rOkeW());
            }
            synchronized (this) {
                try {
                    this.wZgCypW = new fd0(this.K9OlLG);
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
                    intentFilter.addAction("com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION");
                    fd0 fd0Var = this.wZgCypW;
                    if (Build.VERSION.SDK_INT >= 33) {
                        registerReceiver(fd0Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, 2);
                    } else {
                        registerReceiver(fd0Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, 0);
                    }
                } catch (NoSuchMethodError | RuntimeException e) {
                    this.wZgCypW = null;
                    boolean z = e instanceof NoSuchMethodError;
                    xm xmVar = this.K9OlLG;
                    if (z) {
                        qv1 K9OlLG = sv1.K9OlLG();
                        K9OlLG.whjgU();
                        sv1.VqSO4Lt((sv1) K9OlLG.AAWjF6fH, 2);
                        xmVar.j8bBm6Bc((sv1) K9OlLG.f6rOkeW());
                    } else {
                        qv1 K9OlLG2 = sv1.K9OlLG();
                        K9OlLG2.whjgU();
                        sv1.VqSO4Lt((sv1) K9OlLG2.AAWjF6fH, 1);
                        xmVar.j8bBm6Bc((sv1) K9OlLG2.f6rOkeW());
                    }
                    xl.pCMOplmOO("ProxyBillingActivity");
                }
            }
        }
        if (bundle != null) {
            xl.HFMOOd6dn("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.AAWjF6fH = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.ADIKda = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.QVd7WzeM = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.ETXmI = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.yzolvGg = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.LyrUgTu = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        xl.HFMOOd6dn("ProxyBillingActivity", "Launching Play Store billing flow");
        this.ETXmI = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.QVd7WzeM = true;
                this.ETXmI = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.ADIKda = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.ETXmI = Token.ASSIGN_SUB;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.yzolvGg = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.LyrUgTu = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.AAWjF6fH = true;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 36) {
                pendingIntentBackgroundActivityStartMode2 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(3);
                bundle3 = pendingIntentBackgroundActivityStartMode2.toBundle();
            } else if (i2 < 34) {
                bundle2 = null;
                startIntentSenderForResult(pendingIntent.getIntentSender(), this.ETXmI, new Intent(), 0, 0, 0, bundle2);
            } else {
                pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
                bundle3 = pendingIntentBackgroundActivityStartMode.toBundle();
            }
            bundle2 = bundle3;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.ETXmI, new Intent(), 0, 0, 0, bundle2);
        } catch (IntentSender.SendIntentException unused2) {
            xl.pCMOplmOO("ProxyBillingActivity");
            ResultReceiver resultReceiver = this.ADIKda;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent whjgU = whjgU(this.yzolvGg, Token.EXPR_VOID, false);
                if (this.QVd7WzeM) {
                    whjgU.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(whjgU);
            }
            this.AAWjF6fH = false;
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        BemFWjc bemFWjc;
        super.onDestroy();
        fd0 fd0Var = this.wZgCypW;
        if (fd0Var != null) {
            bemFWjc = fd0Var.f6rOkeW;
            try {
                unregisterReceiver(fd0Var);
            } catch (RuntimeException unused) {
                xl.pCMOplmOO("ProxyBillingActivity");
            }
        } else {
            bemFWjc = null;
        }
        if (isFinishing() && this.AAWjF6fH) {
            Intent ezDzCv6 = ezDzCv6();
            if (bemFWjc != null) {
                ezDzCv6.putExtra("RESPONSE_CODE", bemFWjc.f6rOkeW);
                ezDzCv6.putExtra("DEBUG_MESSAGE", bemFWjc.ezDzCv6);
            } else {
                ezDzCv6.putExtra("RESPONSE_CODE", 1);
                ezDzCv6.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            }
            if (this.QVd7WzeM) {
                ezDzCv6.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i = this.ETXmI;
            if (i == 110 || i == 100) {
                ezDzCv6.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                ezDzCv6.putExtra("billingClientTransactionId", this.yzolvGg);
            }
            sendBroadcast(ezDzCv6);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.ADIKda;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.AAWjF6fH);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.QVd7WzeM);
        bundle.putInt("activity_code", this.ETXmI);
        bundle.putLong("billingClientTransactionId", this.yzolvGg);
        bundle.putBoolean("wasServiceAutoReconnected", this.LyrUgTu);
    }

    public final Intent whjgU(long j, int i, boolean z) {
        BemFWjc bemFWjc;
        Intent ezDzCv6 = ezDzCv6();
        vt1 vt1Var = vt1.BROADCAST_ACTION_UNSPECIFIED;
        if (z) {
            fd0 fd0Var = this.wZgCypW;
            if (fd0Var != null && (bemFWjc = fd0Var.f6rOkeW) != null) {
                ezDzCv6.putExtra("RESPONSE_CODE", bemFWjc.f6rOkeW);
                ezDzCv6.putExtra("DEBUG_MESSAGE", bemFWjc.ezDzCv6);
            } else if (fd0Var != null && !fd0Var.whjgU) {
                ezDzCv6.putExtra("RESPONSE_CODE", 3);
                ezDzCv6.putExtra("DEBUG_MESSAGE", "Play Store is blocked.");
                SPynTFN f6rOkeW = BemFWjc.f6rOkeW();
                f6rOkeW.whjgU = 3;
                f6rOkeW.f6rOkeW = "Play Store is blocked.";
                ezDzCv6.putExtra("FAILURE_LOGGING_PAYLOAD", j00.whjgU(Token.USE_STACK, 2, f6rOkeW.f6rOkeW(), null, vt1Var).whjgU());
            }
            ezDzCv6.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
            ezDzCv6.putExtra("billingClientTransactionId", j);
            ezDzCv6.putExtra("wasServiceAutoReconnected", this.LyrUgTu);
            return ezDzCv6;
        }
        ezDzCv6.putExtra("RESPONSE_CODE", 6);
        ezDzCv6.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        SPynTFN f6rOkeW2 = BemFWjc.f6rOkeW();
        f6rOkeW2.whjgU = 6;
        f6rOkeW2.f6rOkeW = "An internal error occurred.";
        ezDzCv6.putExtra("FAILURE_LOGGING_PAYLOAD", j00.whjgU(i, 2, f6rOkeW2.f6rOkeW(), null, vt1Var).whjgU());
        ezDzCv6.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        ezDzCv6.putExtra("billingClientTransactionId", j);
        ezDzCv6.putExtra("wasServiceAutoReconnected", this.LyrUgTu);
        return ezDzCv6;
    }
}
