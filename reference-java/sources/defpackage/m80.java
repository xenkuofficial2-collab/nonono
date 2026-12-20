package defpackage;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class m80 implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final b10 whjgU;

    public /* synthetic */ m80(b10 b10Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = b10Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) == false) goto L20;
     */
    @Override // defpackage.tr1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM() {
        String valueOf;
        int i = this.f6rOkeW;
        b10 b10Var = this.whjgU;
        switch (i) {
            case 0:
                return b10Var.f6rOkeW().K9OlLG.AAWjF6fH == 3 ? ka.REWARDED_INTERSTITIAL : ka.REWARD_BASED_VIDEO_AD;
            case 1:
                return b10Var.f6rOkeW().K9OlLG.AAWjF6fH == 3 ? "rewarded_interstitial" : "rewarded";
            case 2:
                sw1 sw1Var = b10Var.f6rOkeW().ul9uLJUM;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Qt5omzVZV)).booleanValue()) {
                    String str = sw1Var.rDKpR1;
                    if (!TextUtils.isEmpty(str)) {
                        try {
                            valueOf = new JSONObject(str).getString("request_id");
                            break;
                        } catch (JSONException unused) {
                        }
                    }
                    bm bmVar = sw1Var.efpUr;
                    if (bmVar != null) {
                        try {
                            valueOf = new JSONObject(bmVar.ADIKda).getString("request_id");
                            break;
                        } catch (JSONException unused2) {
                        }
                    }
                }
                valueOf = String.valueOf(Ads_k3.HFMOOd6dn.l844Z.nextInt() & Integer.MAX_VALUE);
                Graphics_ucfY3hUbt.lfEweIeJ(valueOf);
                return valueOf;
            case 3:
                return new uh0(2, b10Var.f6rOkeW());
            default:
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new bi0(jqVar, b10Var.f6rOkeW(), 1);
        }
    }
}
