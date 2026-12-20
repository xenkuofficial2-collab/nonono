package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class ic2VA implements ServiceConnection {
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public ic2VA(Context context) {
        this.f6rOkeW = 0;
        this.whjgU = new fa1("ExtractionForegroundServiceConnection");
        new ArrayList();
    }

    private final void f6rOkeW(ComponentName componentName) {
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        e5 e5Var = null;
        switch (this.f6rOkeW) {
            case 0:
                ((fa1) this.whjgU).f6rOkeW("Starting foreground installation service.", new Object[0]);
                throw null;
            case 1:
                PH81W6B ph81w6b = (PH81W6B) this.whjgU;
                ph81w6b.whjgU.ul9uLJUM("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                ph81w6b.f6rOkeW().post(new Oa39IBMp(this, iBinder));
                return;
            case 2:
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    "onServiceConnected: ".concat(String.valueOf(componentName));
                }
                ((bn) this.whjgU).O6GpiiET(new Ads_z71(this, 23, iBinder));
                return;
            case 3:
                Billing_xl.HFMOOd6dn("BillingClientTesting", "Billing Override Service connected.");
                wz wzVar = (wz) this.whjgU;
                int i = x3.AAWjF6fH;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    e5Var = queryLocalInterface instanceof e5 ? (e5) queryLocalInterface : new i3(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", 3);
                }
                wzVar.j8bBm6Bc = e5Var;
                wzVar.lfEweIeJ = 2;
                int i2 = j00.f6rOkeW;
                lt1 ezDzCv6 = j00.ezDzCv6(26, vt1.BROADCAST_ACTION_UNSPECIFIED);
                Objects.requireNonNull(ezDzCv6, "ApiSuccess should not be null");
                Analytics_xm xmVar = wzVar.pCMOplmOO;
                xmVar.getClass();
                try {
                    xmVar.BeCsUfuE(ezDzCv6, (nu1) xmVar.AAWjF6fH);
                    return;
                } catch (Throwable unused) {
                    Billing_xl.pCMOplmOO("BillingLogger");
                    return;
                }
            default:
                Ads_zlwsdO zlwsdo = (Ads_zlwsdO) this.whjgU;
                ((x91) zlwsdo.ETXmI).f6rOkeW("LmdServiceConnectionManager.onServiceConnected(%s)", componentName);
                zlwsdo.QVd7WzeM(new UI_ut(this, 25, iBinder));
                return;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        int i = 1;
        switch (this.f6rOkeW) {
            case 0:
                break;
            case 1:
                PH81W6B ph81w6b = (PH81W6B) this.whjgU;
                ph81w6b.whjgU.ul9uLJUM("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                ph81w6b.f6rOkeW().post(new SfaNK4C(1, this));
                break;
            case 2:
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    "onServiceDisconnected: ".concat(String.valueOf(componentName));
                }
                ((bn) this.whjgU).O6GpiiET(new Net_uc(i, this));
                break;
            case 3:
                int i2 = Billing_xl.f6rOkeW;
                Log.isLoggable("BillingClientTesting", 5);
                wz wzVar = (wz) this.whjgU;
                wzVar.j8bBm6Bc = null;
                wzVar.lfEweIeJ = 0;
                break;
            default:
                Ads_zlwsdO zlwsdo = (Ads_zlwsdO) this.whjgU;
                ((x91) zlwsdo.ETXmI).f6rOkeW("LmdServiceConnectionManager.onServiceDisconnected(%s)", componentName);
                zlwsdo.QVd7WzeM(new Net_rs0(9, this));
                break;
        }
    }

    public /* synthetic */ ic2VA(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }
}
