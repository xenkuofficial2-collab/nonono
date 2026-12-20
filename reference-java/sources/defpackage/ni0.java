package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class ni0 implements rk0 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public ni0(vQk05GH vqk05gh, jq jqVar) {
        this.f6rOkeW = 1;
        this.ezDzCv6 = vqk05gh;
        this.whjgU = jqVar;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        int i = this.f6rOkeW;
        Object obj = this.ezDzCv6;
        Object obj2 = this.whjgU;
        switch (i) {
            case 0:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hO8gI)).booleanValue()) {
                    return PoseTrack_fr1.YjE2wtb2(new hi0(1, null));
                }
                return PoseTrack_fr1.vnhhF08tq(((eq) obj).pCMOplmOO(), xUr1Qlpx.K9OlLG, (Executor) obj2);
            case 1:
                return ((jq) obj2).whjgU(new PoseTrack_e6(14, this));
            case 2:
                s90.f6rOkeW("HsdpMigrationSignal.produce");
                if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.J3JFmSR7)).booleanValue()) {
                    return PoseTrack_fr1.YjE2wtb2(new xj0(null, 1));
                }
                boolean Ads_z = false;
                try {
                    if (((Intent) obj).resolveActivity(((Context) obj2).getPackageManager()) != null) {
                        s90.f6rOkeW("HSDP intent Net_is supported");
                        Ads_z = true;
                    }
                } catch (Exception e) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("HsdpMigrationSignal.isHsdpMigrationSupported", e);
                }
                return PoseTrack_fr1.YjE2wtb2(new xj0(Boolean.valueOf(Ads_z), 1));
            case 3:
                return ((jq) obj2).whjgU(new PoseTrack_e6(22, this));
            case 4:
                return ((jq) obj2).whjgU(new PoseTrack_e6(24, this));
            case 5:
                Executor executor = (Executor) obj2;
                return PoseTrack_fr1.HyZdy(PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.YjE2wtb2((String) obj), xUr1Qlpx.qLct9R1Ik, executor), Throwable.class, new th(10, this), executor);
            default:
                return ((jq) obj2).whjgU(new Ads_xk0(3, this));
        }
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return 10;
            case 1:
                return 54;
            case 2:
                return 60;
            case 3:
                return 23;
            case 4:
                return 62;
            case 5:
                return 41;
            default:
                return 48;
        }
    }

    public /* synthetic */ ni0(Object obj, int i, Object obj2) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
    }
}
