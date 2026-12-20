package defpackage;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class b80 {
    public final rq0 AAWjF6fH;
    public final be0 ADIKda;
    public final UI_nn0 ETXmI;
    public final vQk05GH HFMOOd6dn;
    public h71 LyrUgTu;
    public final Graphics_he0 QVd7WzeM;
    public final UI_c6 UgSSdblux;
    public final Context ezDzCv6;
    public final Executor l844Z;
    public final da0 ul9uLJUM;
    public final MediaCodec_y40 whjgU;
    public final Ads_p00 yzolvGg;
    public final v70 f6rOkeW = new v70();
    public final PoseTrack_vg pCMOplmOO = new PoseTrack_vg();

    public b80(a80 a80Var) {
        this.ezDzCv6 = a80Var.whjgU;
        this.l844Z = a80Var.l844Z;
        this.UgSSdblux = a80Var.UgSSdblux;
        this.HFMOOd6dn = a80Var.HFMOOd6dn;
        this.whjgU = a80Var.f6rOkeW;
        this.ADIKda = a80Var.ul9uLJUM;
        this.AAWjF6fH = a80Var.pCMOplmOO;
        this.ul9uLJUM = a80Var.ezDzCv6;
        this.QVd7WzeM = a80Var.ADIKda;
        this.ETXmI = a80Var.AAWjF6fH;
        this.yzolvGg = a80Var.QVd7WzeM;
    }

    public final synchronized void ezDzCv6(String str, yg ygVar) {
        h71 h71Var = this.LyrUgTu;
        if (h71Var == null) {
            return;
        }
        WorkMgr_UtE8I3HR0 utE8I3HR0 = new WorkMgr_UtE8I3HR0(this, str, ygVar);
        h71Var.l844Z(new Ads_z71(h71Var, 0, utE8I3HR0), this.l844Z);
    }

    public final synchronized h2YQEP f6rOkeW(String str, JSONObject jSONObject) {
        h71 h71Var = this.LyrUgTu;
        if (h71Var == null) {
            return c81.AAWjF6fH;
        }
        return PoseTrack_fr1.nxY6Wnl(h71Var, new UI_xfa2X5Hye(this, str, jSONObject), this.l844Z);
    }

    public final synchronized void ul9uLJUM(Map map) {
        h71 h71Var = this.LyrUgTu;
        if (h71Var == null) {
            return;
        }
        l10 l10Var = new l10(this, map);
        h71Var.l844Z(new Ads_z71(h71Var, 0, l10Var), this.l844Z);
    }

    public final synchronized void whjgU(String str, yg ygVar) {
        h71 h71Var = this.LyrUgTu;
        if (h71Var == null) {
            return;
        }
        MediaCodec_khwFzL khwfzl = new MediaCodec_khwFzL(21, this, str, ygVar);
        h71Var.l844Z(new Ads_z71(h71Var, 0, khwfzl), this.l844Z);
    }
}
