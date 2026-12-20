package defpackage;

import android.content.Context;
import java.Ads_io.File;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class g3 extends WorkMgr_UtE8I3HR0 {
    public final Context yzolvGg;

    public g3(Context context, PoseTrack_SidGeT8 sidGeT8) {
        super(sidGeT8);
        this.yzolvGg = context;
    }

    public static PoseTrack_d2cKHXQx wG8XtF(Context context) {
        PoseTrack_d2cKHXQx d2ckhxqx = new PoseTrack_d2cKHXQx(new HRz2F9a(new File(new File(context.getCacheDir(), "admob_volley").getPath())), new g3(context, new PoseTrack_SidGeT8(23)));
        d2ckhxqx.pCMOplmOO();
        return d2ckhxqx;
    }

    @Override // defpackage.WorkMgr_UtE8I3HR0, defpackage.j0
    public final m0 ul9uLJUM(q0 q0Var) {
        int i = q0Var.AAWjF6fH;
        String str = q0Var.QVd7WzeM;
        if (i == 0) {
            if (Pattern.matches((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Xd8uE), str)) {
                pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
                eOtbc5OOe eotbc5ooe = eOtbc5OOe.whjgU;
                Context context = this.yzolvGg;
                if (eotbc5ooe.ezDzCv6(context, 13400000) == 0) {
                    m0 ul9uLJUM = new JCr8p(context).ul9uLJUM(q0Var);
                    if (ul9uLJUM != null) {
                        s90.f6rOkeW("Got gmscore asset response: ".concat(String.valueOf(str)));
                        return ul9uLJUM;
                    }
                    s90.f6rOkeW("Failed to get gmscore asset response: ".concat(String.valueOf(str)));
                }
            }
        }
        return super.ul9uLJUM(q0Var);
    }
}
