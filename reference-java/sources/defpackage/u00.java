package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class u00 implements y10, r10, q10 {
    public dn AAWjF6fH;
    public final Context ADIKda;
    public final zm0 ETXmI;
    public final String K9OlLG;
    public final W5H5um5N LyrUgTu;
    public dn QVd7WzeM;
    public final Ads_p00 VqSO4Lt;
    public final da0 wZgCypW;
    public final UI_zs yzolvGg;

    public u00(Context context, zm0 zm0Var, UI_zs zsVar, in0 in0Var, W5H5um5N w5H5um5N, da0 da0Var, Ads_p00 p00Var) {
        this.ADIKda = context;
        this.ETXmI = zm0Var;
        this.yzolvGg = zsVar;
        this.LyrUgTu = w5H5um5N;
        this.wZgCypW = da0Var;
        this.VqSO4Lt = p00Var;
        this.K9OlLG = ((bn0) in0Var.whjgU.AAWjF6fH).whjgU;
    }

    public final boolean ADIKda(int i) {
        MediaCodec_GaELp gaELp = this.ETXmI.rinpGNjq6;
        return (gaELp == null || (gaELp.ul9uLJUM & i) == 0) ? false : true;
    }

    public final void HFMOOd6dn(String str, Throwable th) {
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.QENyu4)).booleanValue();
        Context context = this.ADIKda;
        if (booleanValue) {
            if (this.QVd7WzeM == null) {
                this.QVd7WzeM = bn.ADIKda(context);
            }
            this.QVd7WzeM.AAWjF6fH("HsdpServiceUnsampled.".concat(str), th);
        } else {
            if (this.AAWjF6fH == null) {
                this.AAWjF6fH = bn.HFMOOd6dn(context);
            }
            this.AAWjF6fH.AAWjF6fH("HsdpService.".concat(str), th);
        }
    }

    @Override // defpackage.r10
    public final void JDp16(Context context) {
    }

    @Override // defpackage.r10
    public final void UgSSdblux(Context context) {
        MediaCodec_GaELp gaELp = this.ETXmI.rinpGNjq6;
        if (gaELp == null || !pCMOplmOO()) {
            return;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.q6xC4q)).booleanValue()) {
            String str = (String) gaELp.UgSSdblux;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                Ads_p00 p00Var = this.VqSO4Lt;
                Context context2 = this.ADIKda;
                tIomBPYCO f6rOkeW = p00Var.f6rOkeW(context2);
                if (f6rOkeW != null) {
                    f6rOkeW.endSession(new Pb4JcqXq(context2), str);
                }
            } catch (Throwable th) {
                HFMOOd6dn("invokeEndSession", th);
            }
        }
    }

    public final void ezDzCv6(String str, Bundle bundle) {
        try {
            this.LyrUgTu.getClass();
            Ads_r00 r00Var = new Ads_r00(this, str, SystemClock.elapsedRealtime());
            ArrayList arrayList = new ArrayList();
            if (bundle != null) {
                arrayList.add(bundle);
            }
            Ads_p00 p00Var = this.VqSO4Lt;
            Context context = this.ADIKda;
            tIomBPYCO f6rOkeW = p00Var.f6rOkeW(context);
            if (f6rOkeW != null) {
                f6rOkeW.prewarm(new Pb4JcqXq(context), arrayList, r00Var);
            }
        } catch (Throwable th) {
            HFMOOd6dn("invokeHsdpPrewarmOrPrefetch", th);
        }
    }

    public final void f6rOkeW(String str, long j, String str2, Bundle bundle) {
        String jSONObject = bundle != null ? new pj0().ETXmI(bundle, new JSONObject()).toString() : null;
        this.LyrUgTu.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        String encodeToString = jSONObject != null ? Base64.encodeToString(jSONObject.getBytes(), 1) : null;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.BzHJ2)).booleanValue()) {
            Analytics_xm f6rOkeW = this.wZgCypW.f6rOkeW();
            f6rOkeW.kYyJL6z("action", str);
            f6rOkeW.kYyJL6z("ppwpfl", String.valueOf(elapsedRealtime));
            f6rOkeW.kYyJL6z("ppwpfst", str2);
            String str3 = this.K9OlLG;
            if (str3 != null) {
                f6rOkeW.kYyJL6z("gqi", str3);
            }
            if (encodeToString != null) {
                f6rOkeW.kYyJL6z("ppwpferr", encodeToString);
            }
            f6rOkeW.rDKpR1();
        }
    }

    @Override // defpackage.y10
    public final void l844Z() {
        MediaCodec_GaELp gaELp = this.ETXmI.rinpGNjq6;
        if (gaELp == null || !gaELp.f6rOkeW) {
            return;
        }
        if (pCMOplmOO()) {
            if (ADIKda(1)) {
                whjgU(ADIKda(2), ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.dmwLG9iQp)).booleanValue());
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = (String) gaELp.l844Z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }

    @Override // defpackage.q10
    public final void mGCpGuKJ() {
        MediaCodec_GaELp gaELp = this.ETXmI.rinpGNjq6;
        if (gaELp == null || !gaELp.f6rOkeW) {
            return;
        }
        if (pCMOplmOO()) {
            if (ADIKda(4)) {
                whjgU(ADIKda(8), ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.iC97vg)).booleanValue());
                return;
            }
            return;
        }
        if (ADIKda(256)) {
            ArrayList arrayList = new ArrayList();
            if (ADIKda(512)) {
                String str = (String) gaELp.l844Z;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                arrayList.add(str);
            }
        }
    }

    public final boolean pCMOplmOO() {
        MediaCodec_GaELp gaELp;
        return ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.EvVuT9FBt)).booleanValue() && (gaELp = this.ETXmI.rinpGNjq6) != null && gaELp.ezDzCv6;
    }

    @Override // defpackage.r10
    public final void ul9uLJUM(Context context) {
    }

    public final void whjgU(boolean Ads_z, boolean z2) {
        UI_zs zsVar;
        Activity pCMOplmOO;
        MediaCodec_GaELp gaELp = this.ETXmI.rinpGNjq6;
        if (gaELp == null) {
            return;
        }
        if (Ads_z) {
            String str = (String) gaELp.UgSSdblux;
            if (!TextUtils.isEmpty(str)) {
                Bundle bundle = new Bundle();
                bundle.putString("targetPackage", str);
                bundle.putString("referrer", (String) gaELp.HFMOOd6dn);
                bundle.putBundle("extra_query_params", (Bundle) gaELp.pCMOplmOO);
                if (z2 && (zsVar = this.yzolvGg) != null && (pCMOplmOO = zsVar.pCMOplmOO()) != null && pCMOplmOO.getWindow() != null && pCMOplmOO.getWindow().getDecorView() != null) {
                    bundle.putBinder("window_token", pCMOplmOO.getWindow().getDecorView().getWindowToken());
                }
                ezDzCv6("ppfla", bundle);
                return;
            }
        }
        ezDzCv6("ppwla", null);
    }
}
