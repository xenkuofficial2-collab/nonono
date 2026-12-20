package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class YBWyI1m extends BroadcastReceiver {
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public YBWyI1m() {
        this.f6rOkeW = 7;
        this.whjgU = ms0.ul9uLJUM;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f6rOkeW) {
            case 0:
                context.getClass();
                intent.getClass();
                spwLo spwlo = (spwLo) this.whjgU;
                switch (spwlo.HFMOOd6dn) {
                    case 0:
                        String action = intent.getAction();
                        if (action == null) {
                            return;
                        }
                        DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                        int i = zZQOW.f6rOkeW;
                        wDcZsq.getClass();
                        switch (action.hashCode()) {
                            case -1886648615:
                                if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                    spwlo.whjgU(Boolean.FALSE);
                                    return;
                                }
                                return;
                            case -54942926:
                                if (action.equals("android.os.action.DISCHARGING")) {
                                    spwlo.whjgU(Boolean.FALSE);
                                    return;
                                }
                                return;
                            case 948344062:
                                if (action.equals("android.os.action.CHARGING")) {
                                    spwlo.whjgU(Boolean.TRUE);
                                    return;
                                }
                                return;
                            case 1019184907:
                                if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                    spwlo.whjgU(Boolean.TRUE);
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    case 1:
                        if (intent.getAction() == null) {
                            return;
                        }
                        DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                        int i2 = CZpInd.f6rOkeW;
                        intent.getAction();
                        wDcZsq2.getClass();
                        String action2 = intent.getAction();
                        if (action2 != null) {
                            int hashCode = action2.hashCode();
                            if (hashCode == -1980154005) {
                                if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                    spwlo.whjgU(Boolean.TRUE);
                                    return;
                                }
                                return;
                            } else {
                                if (hashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                                    spwlo.whjgU(Boolean.FALSE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    default:
                        if (intent.getAction() == null) {
                            return;
                        }
                        DepthMeshTextureRenderer wDcZsq3 = DepthMeshTextureRenderer.wDcZsq();
                        int i3 = KGuvQrVY7.f6rOkeW;
                        intent.getAction();
                        wDcZsq3.getClass();
                        String action3 = intent.getAction();
                        if (action3 != null) {
                            int hashCode2 = action3.hashCode();
                            if (hashCode2 == -1181163412) {
                                if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                    spwlo.whjgU(Boolean.FALSE);
                                    return;
                                }
                                return;
                            } else {
                                if (hashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                                    spwlo.whjgU(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                }
            case 1:
                ((gqQv0) this.whjgU).whjgU(intent);
                return;
            case 2:
                ((UI_y6) this.whjgU).ezDzCv6();
                return;
            case 3:
                ((UI_y8) this.whjgU).ul9uLJUM(3);
                return;
            case 4:
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    ((rm0) this.whjgU).HFMOOd6dn(new UI_Xmx261(7));
                    return;
                }
                return;
            case 5:
                ss89Nh ss89nh = (ss89Nh) this.whjgU;
                synchronized (ss89nh) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry entry : ((WeakHashMap) ss89nh.yzolvGg).entrySet()) {
                            if (((IntentFilter) entry.getValue()).hasAction(intent.getAction())) {
                                arrayList.add((BroadcastReceiver) entry.getKey());
                            }
                        }
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            ((BroadcastReceiver) arrayList.get(i4)).onReceive(context, intent);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 6:
                ((Executor) ((GLRender_lg0) this.whjgU).QVd7WzeM).execute(new UI_qs(this, 18, context));
                return;
            case 7:
                ms0 ms0Var = (ms0) this.whjgU;
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                    ms0Var.f6rOkeW(true, ms0Var.ezDzCv6);
                    ms0Var.whjgU = true;
                    return;
                } else {
                    if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                        ms0Var.f6rOkeW(false, ms0Var.ezDzCv6);
                        ms0Var.whjgU = false;
                        return;
                    }
                    return;
                }
            case 8:
                if (isInitialStickyBroadcast()) {
                    return;
                }
                bn bnVar = (bn) this.whjgU;
                bnVar.qLct9R1Ik(u02.f6rOkeW(context, intent, (kz) bnVar.rj2oTU, (AudioDeviceInfo) bnVar.qLct9R1Ik, bnVar.VqSO4Lt()));
                return;
            default:
                UI_d22 d22Var = (UI_d22) this.whjgU;
                if (Objects.equals(intent.getAction(), "android.intent.action.USER_PRESENT")) {
                    d22Var.l844Z = true;
                    return;
                } else {
                    if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                        d22Var.l844Z = false;
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ YBWyI1m(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    public /* synthetic */ YBWyI1m(QU1NFV qu1nfv, rm0 rm0Var) {
        this.f6rOkeW = 4;
        this.whjgU = rm0Var;
    }
}
