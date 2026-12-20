package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class ik0 implements n71, gx1 {
    public boolean AAWjF6fH;
    public boolean ADIKda;
    public final Object ETXmI;
    public Object LyrUgTu;
    public final Object QVd7WzeM;
    public Object yzolvGg;

    public ik0(MediaCodec_yw1 yw1Var) {
        this.ETXmI = yw1Var;
        df dfVar = new df();
        dfVar.yzolvGg = b1.ul9uLJUM;
        this.QVd7WzeM = dfVar;
        this.ADIKda = true;
    }

    @Override // defpackage.gx1
    public boolean HFMOOd6dn() {
        if (this.ADIKda) {
            return false;
        }
        gx1 gx1Var = (gx1) this.LyrUgTu;
        gx1Var.getClass();
        return gx1Var.HFMOOd6dn();
    }

    public void ezDzCv6(MediaCodec_z42 z42Var) {
        gx1 gx1Var;
        gx1 K54fJgGL = z42Var.K54fJgGL();
        if (K54fJgGL == null || K54fJgGL == (gx1Var = (gx1) this.LyrUgTu)) {
            return;
        }
        if (gx1Var != null) {
            throw ot1.f6rOkeW(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.LyrUgTu = K54fJgGL;
        this.yzolvGg = z42Var;
        ((MediaCodec_z32) K54fJgGL).whjgU((b1) ((df) this.QVd7WzeM).yzolvGg);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(8:5|6|7|8|(1:10)(1:68)|11|12|(2:14|(4:16|7a|26|27)(1:35))(4:36|(1:38)|39|(2:41|(2:43|44)(2:45|46))(2:47|132))))|71|72|11|12|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x005d, code lost:
    
        defpackage.s90.whjgU();
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00af  */
    @Override // defpackage.n71
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h2YQEP f6rOkeW() {
        vk vkVar;
        vk whjgU;
        final lk0 lk0Var = (lk0) this.QVd7WzeM;
        String str = (String) this.ETXmI;
        final List list = (List) this.yzolvGg;
        final Bundle bundle = (Bundle) this.LyrUgTu;
        boolean Ads_z = this.ADIKda;
        boolean z2 = this.AAWjF6fH;
        final pq pqVar = new pq();
        if (z2) {
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.b8aw51l)).booleanValue()) {
                wg0 wg0Var = lk0Var.UgSSdblux;
                wg0Var.getClass();
                try {
                    wg0Var.f6rOkeW.put(str, wg0Var.whjgU.whjgU(str));
                } catch (RemoteException unused) {
                    s90.whjgU();
                }
                ConcurrentHashMap concurrentHashMap = wg0Var.f6rOkeW;
                whjgU = concurrentHashMap.containsKey(str) ? (vk) concurrentHashMap.get(str) : null;
                vkVar = whjgU;
                if (vkVar != null) {
                    qc qcVar = PoseTrack_tc.A18VK;
                    g5 g5Var = g5.l844Z;
                    if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        throw null;
                    }
                    int i = Ads_ah0.yzolvGg;
                    synchronized (Ads_ah0.class) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("name", str);
                                jSONObject.put("signal_error", "Adapter failed to instantiate");
                                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.cj4w5rcop)).booleanValue()) {
                                    jSONObject.put("signal_error_code", 1);
                                }
                                pqVar.f6rOkeW(jSONObject);
                            } catch (JSONException unused2) {
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return pqVar;
                }
                h32.YjE2wtb2.QVd7WzeM.getClass();
                final Ads_ah0 ah0Var = new Ads_ah0(str, vkVar, pqVar, SystemClock.elapsedRealtime());
                qc qcVar2 = PoseTrack_tc.qoO48dx;
                g5 g5Var2 = g5.l844Z;
                if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue()) {
                    lk0Var.whjgU.schedule(new UI_n50(15, ah0Var), ((Long) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.KZQH4xdDe)).longValue(), TimeUnit.MILLISECONDS);
                }
                if (Ads_z) {
                    if (!((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.Q6NpCu)).booleanValue()) {
                        vkVar.UJwlhs(new Pb4JcqXq(lk0Var.ul9uLJUM), lk0Var.ADIKda, bundle, (Bundle) list.get(0), lk0Var.l844Z.UgSSdblux, ah0Var);
                        return pqVar;
                    }
                    final vk vkVar2 = vkVar;
                    lk0Var.f6rOkeW.f6rOkeW(new Runnable() { // from class: jk0
                        @Override // java.lang.Runnable
                        public final void run() {
                            lk0 lk0Var2 = lk0.this;
                            vk vkVar3 = vkVar2;
                            Bundle bundle2 = bundle;
                            List list2 = list;
                            Ads_ah0 ah0Var2 = ah0Var;
                            try {
                                vkVar3.UJwlhs(new Pb4JcqXq(lk0Var2.ul9uLJUM), lk0Var2.ADIKda, bundle2, (Bundle) list2.get(0), lk0Var2.l844Z.UgSSdblux, ah0Var2);
                            } catch (RemoteException e) {
                                pqVar.whjgU(e);
                            }
                        }
                    });
                    return pqVar;
                }
                synchronized (ah0Var) {
                    if (ah0Var.ETXmI) {
                        return pqVar;
                    }
                    try {
                        if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.cj4w5rcop)).booleanValue()) {
                            ah0Var.AAWjF6fH.put("signal_error_code", 0);
                        }
                    } catch (JSONException unused3) {
                    }
                    ah0Var.ADIKda.f6rOkeW(ah0Var.AAWjF6fH);
                    ah0Var.ETXmI = true;
                    return pqVar;
                }
            }
        }
        whjgU = lk0Var.HFMOOd6dn.whjgU(str);
        vkVar = whjgU;
        if (vkVar != null) {
        }
    }

    @Override // defpackage.gx1
    public long l844Z() {
        if (this.ADIKda) {
            return ((df) this.QVd7WzeM).l844Z();
        }
        gx1 gx1Var = (gx1) this.LyrUgTu;
        gx1Var.getClass();
        return gx1Var.l844Z();
    }

    @Override // defpackage.gx1
    public b1 pCMOplmOO() {
        gx1 gx1Var = (gx1) this.LyrUgTu;
        return gx1Var != null ? gx1Var.pCMOplmOO() : (b1) ((df) this.QVd7WzeM).yzolvGg;
    }

    @Override // defpackage.gx1
    public void whjgU(b1 b1Var) {
        gx1 gx1Var = (gx1) this.LyrUgTu;
        if (gx1Var != null) {
            gx1Var.whjgU(b1Var);
            b1Var = ((gx1) this.LyrUgTu).pCMOplmOO();
        }
        ((df) this.QVd7WzeM).whjgU(b1Var);
    }

    public /* synthetic */ ik0(lk0 lk0Var, String str, List list, Bundle bundle, boolean Ads_z, boolean z2) {
        this.QVd7WzeM = lk0Var;
        this.ETXmI = str;
        this.yzolvGg = list;
        this.LyrUgTu = bundle;
        this.ADIKda = Ads_z;
        this.AAWjF6fH = z2;
    }
}
