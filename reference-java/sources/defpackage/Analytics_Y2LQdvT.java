package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class Analytics_Y2LQdvT {
    public final String HFMOOd6dn;
    public final String UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final String l844Z;
    public final String pCMOplmOO;
    public final String ul9uLJUM;
    public final String whjgU;

    public Analytics_Y2LQdvT(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = Q9kfryb7.f6rOkeW;
        GLRender_Nah0nt.O6GpiiET("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.whjgU = str;
        this.f6rOkeW = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = str4;
        this.l844Z = str5;
        this.UgSSdblux = str6;
        this.HFMOOd6dn = str7;
        this.pCMOplmOO = str8;
    }

    public static Analytics_Y2LQdvT f6rOkeW(Context context) {
        AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(context, 12);
        String AAWjF6fH = rzxh6a5.AAWjF6fH("google_app_id");
        if (TextUtils.isEmpty(AAWjF6fH)) {
            return null;
        }
        return new Analytics_Y2LQdvT(AAWjF6fH, rzxh6a5.AAWjF6fH("google_api_key"), rzxh6a5.AAWjF6fH("firebase_database_url"), rzxh6a5.AAWjF6fH("ga_trackingId"), rzxh6a5.AAWjF6fH("gcm_defaultSenderId"), rzxh6a5.AAWjF6fH("google_storage_bucket"), rzxh6a5.AAWjF6fH("recaptcha_site_key"), rzxh6a5.AAWjF6fH("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Analytics_Y2LQdvT)) {
            return false;
        }
        Analytics_Y2LQdvT y2LQdvT = (Analytics_Y2LQdvT) obj;
        return EffectDef_mkhcLAB.IexGxNR(this.whjgU, y2LQdvT.whjgU) && EffectDef_mkhcLAB.IexGxNR(this.f6rOkeW, y2LQdvT.f6rOkeW) && EffectDef_mkhcLAB.IexGxNR(this.ezDzCv6, y2LQdvT.ezDzCv6) && EffectDef_mkhcLAB.IexGxNR(this.ul9uLJUM, y2LQdvT.ul9uLJUM) && EffectDef_mkhcLAB.IexGxNR(this.l844Z, y2LQdvT.l844Z) && EffectDef_mkhcLAB.IexGxNR(this.UgSSdblux, y2LQdvT.UgSSdblux) && EffectDef_mkhcLAB.IexGxNR(this.HFMOOd6dn, y2LQdvT.HFMOOd6dn) && EffectDef_mkhcLAB.IexGxNR(this.pCMOplmOO, y2LQdvT.pCMOplmOO);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.whjgU, this.f6rOkeW, this.ezDzCv6, this.ul9uLJUM, this.l844Z, this.UgSSdblux, this.HFMOOd6dn, this.pCMOplmOO});
    }

    public final String toString() {
        MediaCodec_y40 y40Var = new MediaCodec_y40(this);
        y40Var.l844Z(this.whjgU, "applicationId");
        y40Var.l844Z(this.f6rOkeW, "apiKey");
        y40Var.l844Z(this.ezDzCv6, "databaseUrl");
        y40Var.l844Z(this.l844Z, "gcmSenderId");
        y40Var.l844Z(this.UgSSdblux, "storageBucket");
        y40Var.l844Z(this.HFMOOd6dn, "recaptchaSiteKey");
        y40Var.l844Z(this.pCMOplmOO, "projectId");
        return y40Var.toString();
    }
}
