package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class PoseTrack_si0 implements qk0 {
    public final f00 HFMOOd6dn;
    public final String UgSSdblux;
    public final String ezDzCv6;
    public final Context f6rOkeW;
    public final ms1 l844Z;
    public final String ul9uLJUM;
    public final Bundle whjgU;

    public PoseTrack_si0(Context context, Bundle bundle, String str, String str2, ms1 ms1Var, String str3, f00 f00Var) {
        this.f6rOkeW = context;
        this.whjgU = bundle;
        this.ezDzCv6 = str;
        this.ul9uLJUM = str2;
        this.l844Z = ms1Var;
        this.UgSSdblux = str3;
        this.HFMOOd6dn = f00Var;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putBundle("quality_signals", this.whjgU);
        bundle.putString("seq_num", this.ezDzCv6);
        if (!this.l844Z.rGxYDgGQl()) {
            bundle.putString("session_id", this.ul9uLJUM);
        }
        bundle.putBoolean("client_purpose_one", !r0.rGxYDgGQl());
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.sclU4jWW)).booleanValue()) {
            try {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                bundle.putString("_app_id", UI_d22.jFnKp(this.f6rOkeW));
            } catch (RemoteException | RuntimeException e) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AppStatsSignal_AppId", e);
            }
        }
        String str = this.UgSSdblux;
        if (str != null) {
            Bundle bundle2 = new Bundle();
            f00 f00Var = this.HFMOOd6dn;
            Long l = (Long) f00Var.ul9uLJUM.get(str);
            bundle2.putLong("dload", l == null ? -1L : l.longValue());
            Integer num = (Integer) f00Var.whjgU.get(str);
            bundle2.putInt("pcc", num == null ? 0 : num.intValue());
            bundle.putBundle("ad_unit_quality_signals", bundle2);
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.lV2pJ5)).booleanValue()) {
            h32 h32Var = h32.YjE2wtb2;
            if (h32Var.pCMOplmOO.ETXmI.get() > 0) {
                bundle.putInt("nrwv", h32Var.pCMOplmOO.ETXmI.get());
            }
        }
    }
}
