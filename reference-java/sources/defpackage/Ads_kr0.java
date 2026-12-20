package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.ClientApi;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final class Ads_kr0 {
    public final UI_c30 ADIKda;
    public final W5H5um5N HFMOOd6dn;
    public final UI_un0 UgSSdblux;
    public final ScheduledExecutorService ezDzCv6;
    public final Context f6rOkeW;
    public final ClientApi l844Z = new ClientApi();
    public final vq0 pCMOplmOO;
    public final so0 ul9uLJUM;
    public final vQk05GH whjgU;

    public Ads_kr0(Context context, vQk05GH vqk05gh, ScheduledExecutorService scheduledExecutorService, so0 so0Var, UI_un0 un0Var, W5H5um5N w5H5um5N, vq0 vq0Var, UI_c30 c30Var) {
        this.f6rOkeW = context;
        this.whjgU = vqk05gh;
        this.ezDzCv6 = scheduledExecutorService;
        this.ul9uLJUM = so0Var;
        this.HFMOOd6dn = w5H5um5N;
        this.UgSSdblux = un0Var;
        this.pCMOplmOO = vq0Var;
        this.ADIKda = c30Var;
    }

    public final Ads_yq0 f6rOkeW(oo0 oo0Var, el elVar) {
        PIWWIs f6rOkeW = PIWWIs.f6rOkeW(oo0Var.AAWjF6fH);
        if (f6rOkeW == null) {
            return null;
        }
        int ordinal = f6rOkeW.ordinal();
        Context context = this.f6rOkeW;
        vQk05GH vqk05gh = this.whjgU;
        if (ordinal == 1) {
            return new Ads_yq0(this.l844Z, context, vqk05gh.QVd7WzeM, this.UgSSdblux, oo0Var, elVar, this.ezDzCv6, this.ul9uLJUM, whjgU(), this.HFMOOd6dn, 1);
        }
        if (ordinal == 2) {
            return new Ads_yq0(this.l844Z, context, vqk05gh.QVd7WzeM, this.UgSSdblux, oo0Var, elVar, this.ezDzCv6, this.ul9uLJUM, whjgU(), this.HFMOOd6dn, 2);
        }
        if (ordinal != 5) {
            return null;
        }
        return new Ads_yq0(this.l844Z, context, vqk05gh.QVd7WzeM, this.UgSSdblux, oo0Var, elVar, this.ezDzCv6, this.ul9uLJUM, whjgU(), this.HFMOOd6dn, 0);
    }

    public final zq0 whjgU() {
        qc qcVar = PoseTrack_tc.IexGxNR;
        g5 g5Var = g5.l844Z;
        return new zq0(((Long) g5Var.ezDzCv6.f6rOkeW(qcVar)).longValue(), ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.BeCsUfuE)).longValue(), this.HFMOOd6dn, this.ADIKda);
    }
}
