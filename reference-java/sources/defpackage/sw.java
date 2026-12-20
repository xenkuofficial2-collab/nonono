package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final class sw {
    public final ScheduledExecutorService HFMOOd6dn;
    public final jq UgSSdblux;
    public final me0 ezDzCv6;
    public final Context f6rOkeW;
    public final jq l844Z;
    public final u80 ul9uLJUM;
    public final ms1 whjgU;

    public sw(Context context, ms1 ms1Var, me0 me0Var, u80 u80Var, jq jqVar, jq jqVar2, ScheduledExecutorService scheduledExecutorService) {
        this.f6rOkeW = context;
        this.whjgU = ms1Var;
        this.ezDzCv6 = me0Var;
        this.ul9uLJUM = u80Var;
        this.l844Z = jqVar;
        this.UgSSdblux = jqVar2;
        this.HFMOOd6dn = scheduledExecutorService;
    }

    public static boolean whjgU(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains((CharSequence) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.M3c5f));
    }

    public final h2YQEP ezDzCv6(String str, MotionEvent motionEvent, Random random) {
        try {
            qc qcVar = PoseTrack_tc.M3c5f;
            g5 g5Var = g5.l844Z;
            Ads_sc scVar = g5Var.ezDzCv6;
            Ads_sc scVar2 = g5Var.ezDzCv6;
            if (!str.contains((CharSequence) scVar.f6rOkeW(qcVar)) || this.whjgU.rGxYDgGQl()) {
                return PoseTrack_fr1.YjE2wtb2(str);
            }
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            buildUpon.appendQueryParameter((String) scVar2.f6rOkeW(PoseTrack_tc.qVUD4pxU), String.valueOf(random.nextInt(Integer.MAX_VALUE)));
            if (motionEvent != null) {
                return PoseTrack_fr1.HyZdy(PoseTrack_fr1.nxY6Wnl(v71.rj2oTU(this.ezDzCv6.f6rOkeW()), new UI_gj(1, this, buildUpon, motionEvent, str), this.UgSSdblux), Throwable.class, new c5(this, 3, buildUpon), this.l844Z);
            }
            buildUpon.appendQueryParameter((String) scVar2.f6rOkeW(PoseTrack_tc.UVOsn2il), "11");
            return PoseTrack_fr1.YjE2wtb2(buildUpon.toString());
        } catch (Exception e) {
            return PoseTrack_fr1.j8bBm6Bc(e);
        }
    }

    public final h2YQEP f6rOkeW(String str, Random random) {
        return TextUtils.isEmpty(str) ? PoseTrack_fr1.YjE2wtb2(str) : PoseTrack_fr1.HyZdy(ezDzCv6(str, this.ul9uLJUM.f6rOkeW, random), Throwable.class, new wg(this, str, 1), this.l844Z);
    }
}
