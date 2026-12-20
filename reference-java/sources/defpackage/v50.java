package defpackage;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class v50 extends w50 {
    public final String HFMOOd6dn;
    public final boolean UgSSdblux;
    public final boolean ezDzCv6;
    public final boolean l844Z;
    public final JSONObject pCMOplmOO;
    public final boolean ul9uLJUM;
    public final JSONObject whjgU;

    public v50(zm0 zm0Var, JSONObject jSONObject) {
        super(zm0Var);
        String[] strArr = {"tracking_urls_and_actions", "active_view"};
        JSONObject lfEweIeJ = EffectShapeDefinitions.lfEweIeJ(jSONObject, strArr);
        this.whjgU = lfEweIeJ == null ? null : lfEweIeJ.optJSONObject(strArr[1]);
        String[] strArr2 = {"allow_pub_owned_ad_view"};
        JSONObject lfEweIeJ2 = EffectShapeDefinitions.lfEweIeJ(jSONObject, strArr2);
        this.ezDzCv6 = lfEweIeJ2 == null ? false : lfEweIeJ2.optBoolean(strArr2[0], false);
        String[] strArr3 = {"attribution", "allow_pub_rendering"};
        JSONObject lfEweIeJ3 = EffectShapeDefinitions.lfEweIeJ(jSONObject, strArr3);
        this.ul9uLJUM = lfEweIeJ3 == null ? false : lfEweIeJ3.optBoolean(strArr3[1], false);
        String[] strArr4 = {"enable_omid"};
        JSONObject lfEweIeJ4 = EffectShapeDefinitions.lfEweIeJ(jSONObject, strArr4);
        this.l844Z = lfEweIeJ4 == null ? false : lfEweIeJ4.optBoolean(strArr4[0], false);
        String[] strArr5 = {"watermark_overlay_png_base64"};
        JSONObject lfEweIeJ5 = EffectShapeDefinitions.lfEweIeJ(jSONObject, strArr5);
        this.HFMOOd6dn = lfEweIeJ5 != null ? lfEweIeJ5.optString(strArr5[0], "") : "";
        this.UgSSdblux = jSONObject.optJSONObject("overlay") != null;
        this.pCMOplmOO = jSONObject.optJSONObject("omid_settings");
    }

    @Override // defpackage.w50
    public final l10 UgSSdblux() {
        JSONObject jSONObject = this.pCMOplmOO;
        return jSONObject != null ? new l10(10, jSONObject) : this.f6rOkeW.ABtCvv;
    }

    @Override // defpackage.w50
    public final boolean ezDzCv6() {
        return this.l844Z;
    }

    @Override // defpackage.w50
    public final boolean f6rOkeW() {
        return this.UgSSdblux;
    }

    @Override // defpackage.w50
    public final String l844Z() {
        return this.HFMOOd6dn;
    }

    @Override // defpackage.w50
    public final boolean ul9uLJUM() {
        return this.ul9uLJUM;
    }

    @Override // defpackage.w50
    public final boolean whjgU() {
        return this.ezDzCv6;
    }
}
