package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class id {
    public long AAWjF6fH;
    public long ADIKda = 0;
    public Context ETXmI;
    public PoseTrack_BwRocq HFMOOd6dn;
    public JSONArray QVd7WzeM;
    public hd UgSSdblux;
    public final NlXgJi ezDzCv6;
    public final ScheduledExecutorService f6rOkeW;
    public Net_uc l844Z;
    public String pCMOplmOO;
    public final ja0 ul9uLJUM;
    public final ns1 whjgU;

    public id(ScheduledExecutorService scheduledExecutorService, ns1 ns1Var, NlXgJi nlXgJi, ja0 ja0Var) {
        this.f6rOkeW = scheduledExecutorService;
        this.whjgU = ns1Var;
        this.ezDzCv6 = nlXgJi;
        this.ul9uLJUM = ja0Var;
    }

    public final JSONObject ezDzCv6(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("signal", str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) fe.l844Z.udFZ2CUi()).booleanValue() ? ((Long) fe.pCMOplmOO.udFZ2CUi()).longValue() : 0L);
        l844Z(jSONObject);
        if (((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue()) {
            jSONObject.put("as", this.ezDzCv6.whjgU());
        }
        return jSONObject;
    }

    public final void f6rOkeW(String str) {
        try {
            PoseTrack_BwRocq bwRocq = this.HFMOOd6dn;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gsppack", true);
            jSONObject.put("fpt", new Date(this.AAWjF6fH).toString());
            l844Z(jSONObject);
            if (((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue()) {
                jSONObject.put("as", this.ezDzCv6.whjgU());
            }
            bwRocq.AAWjF6fH(jSONObject.toString());
            f8 f8Var = new f8(this, str);
            if (((Boolean) fe.l844Z.udFZ2CUi()).booleanValue()) {
                this.whjgU.f6rOkeW(this.HFMOOd6dn, f8Var);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("query_info_type", "requester_type_6");
            WorkMgr_ODfsaj.QVd7WzeM(this.ETXmI, new EOjDpU((kvO9QgP) new kvO9QgP(1).x54gS(bundle)), f8Var);
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
    }

    public final void l844Z(JSONObject jSONObject) {
        try {
            if (this.QVd7WzeM == null) {
                this.QVd7WzeM = new JSONArray((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.TFGZk));
            }
            jSONObject.put("eids", this.QVd7WzeM);
        } catch (JSONException unused) {
            int i = s90.whjgU;
            s90.l844Z();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (android.os.SystemClock.elapsedRealtime() <= r7.ADIKda) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        r1 = r7.HFMOOd6dn;
        r2 = android.net.Uri.parse(r7.pCMOplmOO);
        r1.getClass();
        r3 = new android.os.Bundle();
        r4 = (defpackage.n3M2wu) r1.QVd7WzeM;
        r1 = (defpackage.chSjDiT) r1.AAWjF6fH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        r5 = new android.os.Bundle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (r5.isEmpty() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (r5 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        r3.putAll(r5);
        ((defpackage.kZqi2gTL) r1).ZcicS(r4, r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        ((defpackage.kZqi2gTL) r1).oi1me3gJ(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.Kl9Om7Ysr)).booleanValue() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM() {
        ScheduledExecutorService scheduledExecutorService;
        hd hdVar = this.UgSSdblux;
        if (hdVar == null) {
            int i = s90.whjgU;
            s90.ul9uLJUM("PACT callback Net_is not present, please initialize the PawCustomTabsImpl.");
            return;
        } else {
            if (hdVar.f6rOkeW.get()) {
                return;
            }
            if (this.pCMOplmOO != null && this.HFMOOd6dn != null && (scheduledExecutorService = this.f6rOkeW) != null) {
                if (this.ADIKda != 0) {
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                }
            }
            s90.f6rOkeW("PACT max retry connection duration timed out");
            return;
        }
        scheduledExecutorService.schedule(this.l844Z, ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Yr06rg)).longValue(), TimeUnit.MILLISECONDS);
    }

    public final JSONObject whjgU(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("error", str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) fe.l844Z.udFZ2CUi()).booleanValue() ? ((Long) fe.pCMOplmOO.udFZ2CUi()).longValue() : 0L);
        l844Z(jSONObject);
        if (((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue()) {
            jSONObject.put("as", this.ezDzCv6.whjgU());
        }
        return jSONObject;
    }
}
