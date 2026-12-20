package defpackage;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;

/* loaded from: classes2.dex */
public final class wd0 extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {
    public final GLRender_lg0 f6rOkeW;

    public wd0(GLRender_lg0 lg0Var) {
        this.f6rOkeW = lg0Var;
    }

    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int overrideNetworkType;
        overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        this.f6rOkeW.wZgCypW(true == (overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5) ? 10 : 5);
    }
}
