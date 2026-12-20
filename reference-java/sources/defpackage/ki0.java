package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

/* loaded from: classes2.dex */
public final class ki0 implements rk0 {
    public final Context ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final jq whjgU;

    public /* synthetic */ ki0(Context context, jq jqVar, int i) {
        this.f6rOkeW = i;
        this.ezDzCv6 = context;
        this.whjgU = jqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        int i = this.f6rOkeW;
        jq jqVar = this.whjgU;
        switch (i) {
            case 0:
                boolean Ads_z = false;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                Object obj = null;
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.n5IxHaO)).booleanValue()) {
                    return PoseTrack_fr1.YjE2wtb2(new li0(obj, Ads_z, objArr3 == true ? 1 : 0));
                }
                ContentResolver contentResolver = this.ezDzCv6.getContentResolver();
                return contentResolver == null ? PoseTrack_fr1.YjE2wtb2(new li0(obj, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0)) : jqVar.whjgU(new PoseTrack_e6(12, contentResolver));
            case 1:
                return jqVar.whjgU(new PoseTrack_e6(15, this));
            case 2:
                return jqVar.whjgU(new PoseTrack_e6(16, this));
            case 3:
                return jqVar.whjgU(new PoseTrack_e6(18, this));
            case 4:
                return jqVar.whjgU(new PoseTrack_e6(19, this));
            case 5:
                return jqVar.whjgU(new PoseTrack_e6(28, this));
            case 6:
                return ((Boolean) ud.whjgU.udFZ2CUi()).booleanValue() ? jqVar.whjgU(new PoseTrack_e6(29, this)) : PoseTrack_fr1.YjE2wtb2(new vk0(-1, -1));
            default:
                return jqVar.whjgU(new Ads_xk0(1, this));
        }
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return 61;
            case 1:
                return 13;
            case 2:
                return 14;
            case 3:
                return 18;
            case 4:
                return 57;
            case 5:
                return 37;
            case 6:
                return 59;
            default:
                return 39;
        }
    }

    public Intent whjgU() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WYmajH)).booleanValue();
        Context context = this.ezDzCv6;
        return (!booleanValue || Build.VERSION.SDK_INT < 33) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 4);
    }

    public /* synthetic */ ki0(jq jqVar, Context context, int i) {
        this.f6rOkeW = i;
        this.whjgU = jqVar;
        this.ezDzCv6 = context;
    }
}
