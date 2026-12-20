package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: classes2.dex */
public final class spwLo extends zlQjrEX5 {
    public final /* synthetic */ int HFMOOd6dn;
    public final YBWyI1m UgSSdblux;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public spwLo(Context context, OfzvRP ofzvRP, int i) {
        super(context, ofzvRP);
        this.HFMOOd6dn = i;
        this.UgSSdblux = new YBWyI1m(0, this);
    }

    @Override // defpackage.zlQjrEX5
    public final void ezDzCv6() {
        DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
        int i = KWnOK.f6rOkeW;
        wDcZsq.getClass();
        this.whjgU.registerReceiver(this.UgSSdblux, l844Z());
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r8.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L20;
     */
    @Override // defpackage.zlQjrEX5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        int i = this.HFMOOd6dn;
        Context context = this.whjgU;
        boolean Ads_z = true;
        switch (i) {
            case 0:
                Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (registerReceiver == null) {
                    DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                    int i2 = zZQOW.f6rOkeW;
                    wDcZsq.getClass();
                    return Boolean.FALSE;
                }
                int intExtra = registerReceiver.getIntExtra("status", -1);
                if (intExtra != 2 && intExtra != 5) {
                    Ads_z = false;
                }
                return Boolean.valueOf(Ads_z);
            case 1:
                Intent registerReceiver2 = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (registerReceiver2 == null) {
                    DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                    int i3 = CZpInd.f6rOkeW;
                    wDcZsq2.getClass();
                    return Boolean.FALSE;
                }
                float intExtra2 = registerReceiver2.getIntExtra("level", -1) / registerReceiver2.getIntExtra("scale", -1);
                if (registerReceiver2.getIntExtra("status", -1) != 1 && intExtra2 <= 0.15f) {
                    Ads_z = false;
                }
                return Boolean.valueOf(Ads_z);
            default:
                Intent registerReceiver3 = context.registerReceiver(null, l844Z());
                if (registerReceiver3 != null && registerReceiver3.getAction() != null) {
                    String action = registerReceiver3.getAction();
                    if (action != null) {
                        int hashCode = action.hashCode();
                        if (hashCode == -1181163412) {
                            action.equals("android.intent.action.DEVICE_STORAGE_LOW");
                        } else if (hashCode == -730838620) {
                            break;
                        }
                    }
                    Ads_z = false;
                }
                return Boolean.valueOf(Ads_z);
        }
    }

    public final IntentFilter l844Z() {
        switch (this.HFMOOd6dn) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.CHARGING");
                intentFilter.addAction("android.os.action.DISCHARGING");
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }

    @Override // defpackage.zlQjrEX5
    public final void ul9uLJUM() {
        DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
        int i = KWnOK.f6rOkeW;
        wDcZsq.getClass();
        this.whjgU.unregisterReceiver(this.UgSSdblux);
    }
}
