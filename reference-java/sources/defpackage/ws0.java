package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class ws0 extends BroadcastReceiver {
    public final /* synthetic */ int f6rOkeW;

    public /* synthetic */ ws0(int i) {
        this.f6rOkeW = i;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f6rOkeW) {
            case 0:
                if (intent.getAction() == "android.media.action.HDMI_AUDIO_PLUG") {
                    int intExtra = intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
                    if (intExtra == 0) {
                        EffectDef_sZJ9jWcP.l844Z = 1;
                        return;
                    } else {
                        if (intExtra == 1) {
                            EffectDef_sZJ9jWcP.l844Z = 2;
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                synchronized (Net_jv1.whjgU) {
                    Net_jv1.ezDzCv6 = false;
                    Net_jv1.ul9uLJUM = false;
                    s90.HFMOOd6dn("Ad debug logging enablement Net_is out Ads_of date.");
                }
                EffectDef_FnJjO.kYyJL6z(context);
                return;
        }
    }
}
