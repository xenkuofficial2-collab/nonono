package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class UI_d11 extends BroadcastReceiver implements UI_u01, xw0 {
    public boolean ezDzCv6 = true;
    public final Context f6rOkeW;
    public final ExecutorService whjgU;

    public UI_d11(Context context, ExecutorService executorService) {
        this.f6rOkeW = context;
        this.whjgU = executorService;
    }

    @Override // defpackage.UI_u01
    public final void ezDzCv6(HashMap hashMap) {
        boolean Ads_z;
        synchronized (this) {
            Ads_z = this.ezDzCv6;
        }
        hashMap.put("Ads_up", Boolean.valueOf(Ads_z));
    }

    @Override // defpackage.xw0
    public final h2YQEP f6rOkeW() {
        return PoseTrack_fr1.IexGxNR(new Ads_xk0(10, this), this.whjgU);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
            synchronized (this) {
                this.ezDzCv6 = true;
            }
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            synchronized (this) {
                this.ezDzCv6 = false;
            }
        }
    }

    @Override // defpackage.UI_u01
    public final void ul9uLJUM(HashMap hashMap, Context context, View view) {
        boolean Ads_z;
        synchronized (this) {
            Ads_z = this.ezDzCv6;
        }
        hashMap.put("Ads_up", Boolean.valueOf(Ads_z));
    }

    @Override // defpackage.UI_u01
    public final void whjgU(HashMap hashMap) {
        boolean Ads_z;
        synchronized (this) {
            Ads_z = this.ezDzCv6;
        }
        hashMap.put("Ads_up", Boolean.valueOf(Ads_z));
    }
}
