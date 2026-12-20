package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final /* synthetic */ class Ads_hf0 implements o71 {
    public final /* synthetic */ Object UgSSdblux;
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object l844Z;
    public final /* synthetic */ Object ul9uLJUM;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ Ads_hf0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
        this.ul9uLJUM = obj3;
        this.l844Z = obj4;
        this.UgSSdblux = obj5;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    @Override // defpackage.o71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h2YQEP wZgCypW(Object obj) {
        cs0 cs0Var;
        boolean Ads_z;
        q61 q61Var;
        go0 go0Var;
        Object obj2 = null;
        switch (this.f6rOkeW) {
            case 0:
                UI_if0 if0Var = (UI_if0) this.whjgU;
                Uri uri = (Uri) this.ezDzCv6;
                in0 in0Var = (in0) this.ul9uLJUM;
                zm0 zm0Var = (zm0) this.l844Z;
                bn0 bn0Var = (bn0) this.UgSSdblux;
                try {
                    Intent intent = (Intent) new dFMsijD(1, false).whjgU().AAWjF6fH;
                    intent.setData(uri);
                    cm cmVar = new cm(intent, null);
                    pq pqVar = new pq();
                    kv kvVar = (kv) if0Var.ezDzCv6;
                    jv jvVar = new jv(kvVar.whjgU, kvVar.ezDzCv6, new Net_M1A8Hm7(in0Var, zm0Var, (String) null), new WorkMgr_UtE8I3HR0(new UI_SfPYoFu(15, if0Var, pqVar, zm0Var, false), 22, obj2));
                    pqVar.f6rOkeW(new AdOverlayInfoParcel(cmVar, null, (g20) jvVar.wG8XtF.ul9uLJUM(), null, new vQk05GH(0, 0, false), null, null, bn0Var.whjgU));
                    ((ym0) if0Var.l844Z).ezDzCv6(2, 3);
                    return PoseTrack_fr1.YjE2wtb2(jvVar.BeCsUfuE());
                } catch (Throwable th) {
                    int i = s90.whjgU;
                    s90.l844Z();
                    throw th;
                }
            default:
                GLRender_OJUnVTXYQ oJUnVTXYQ = (GLRender_OJUnVTXYQ) this.whjgU;
                MediaCodec_y40 y40Var = (MediaCodec_y40) this.ezDzCv6;
                wl0 wl0Var = (wl0) this.ul9uLJUM;
                gm0 gm0Var = (gm0) this.l844Z;
                x00 x00Var = (x00) this.UgSSdblux;
                yl0 yl0Var = (yl0) obj;
                if (yl0Var != null) {
                    gm0 gm0Var2 = wl0Var.f6rOkeW;
                    MediaCodec_y40 y40Var2 = wl0Var.whjgU;
                    sw1 sw1Var = wl0Var.ezDzCv6;
                    String str = wl0Var.ul9uLJUM;
                    Executor executor = wl0Var.l844Z;
                    k52 k52Var = wl0Var.UgSSdblux;
                    go0 go0Var2 = yl0Var.f6rOkeW;
                    wl0 wl0Var2 = new wl0(gm0Var2, y40Var2, sw1Var, str, executor, k52Var, go0Var2);
                    fo0 fo0Var = yl0Var.ezDzCv6;
                    if (fo0Var != null) {
                        oJUnVTXYQ.yzolvGg = null;
                        Graphics_o35Jb o35jb = (Graphics_o35Jb) oJUnVTXYQ.QVd7WzeM;
                        synchronized (o35jb) {
                            ((ArrayDeque) o35jb.yzolvGg).add(wl0Var2);
                        }
                        return oJUnVTXYQ.rGxYDgGQl(fo0Var, y40Var);
                    }
                    Graphics_o35Jb o35jb2 = (Graphics_o35Jb) oJUnVTXYQ.QVd7WzeM;
                    synchronized (o35jb2) {
                        o35jb2.AAWjF6fH = 2;
                        synchronized (o35jb2) {
                            try {
                                cs0Var = (cs0) o35jb2.LyrUgTu;
                                Ads_z = cs0Var == null;
                            } finally {
                            }
                        }
                        if (q61Var == null) {
                            oJUnVTXYQ.yzolvGg = null;
                            return PoseTrack_fr1.nxY6Wnl(q61Var, new th(11, oJUnVTXYQ), (Executor) oJUnVTXYQ.LyrUgTu);
                        }
                        synchronized (o35jb2) {
                            ((ArrayDeque) o35jb2.yzolvGg).add(wl0Var2);
                        }
                        y40Var = new MediaCodec_y40(y40Var.QVd7WzeM, (Object) yl0Var.whjgU, false, 24);
                    }
                    if (Ads_z) {
                        q61Var = null;
                    } else {
                        synchronized (cs0Var) {
                            try {
                                if (!cs0Var.whjgU && !cs0Var.f6rOkeW && (go0Var = ((wl0) cs0Var.ezDzCv6).HFMOOd6dn) != null && go0Var.equals(go0Var2)) {
                                    cs0Var.f6rOkeW = true;
                                    q61Var = (q61) cs0Var.ul9uLJUM;
                                }
                                q61Var = null;
                            } finally {
                            }
                        }
                    }
                    if (q61Var == null) {
                    }
                }
                h2YQEP wZgCypW = ((Analytics_xm) oJUnVTXYQ.ADIKda).wZgCypW(y40Var, gm0Var, x00Var);
                oJUnVTXYQ.yzolvGg = x00Var;
                return wZgCypW;
        }
    }
}
