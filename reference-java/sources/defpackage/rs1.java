package defpackage;

/* loaded from: classes2.dex */
public final class rs1 {
    public final Ads_nv UgSSdblux;
    public final sg ezDzCv6;
    public final ce280h f6rOkeW;
    public final MLInfer_uJAF4F whjgU;
    public final Object ul9uLJUM = new Object();
    public final Object l844Z = new Object();
    public boolean HFMOOd6dn = false;
    public boolean pCMOplmOO = false;
    public Analytics_js1 ADIKda = new Analytics_js1(16);

    public rs1(ce280h ce280hVar, MLInfer_uJAF4F ujaf4f, sg sgVar, Ads_nv nvVar) {
        this.f6rOkeW = ce280hVar;
        this.whjgU = ujaf4f;
        this.ezDzCv6 = sgVar;
        this.UgSSdblux = nvVar;
    }

    public final boolean ezDzCv6() {
        boolean Ads_z;
        synchronized (this.ul9uLJUM) {
            Ads_z = this.HFMOOd6dn;
        }
        return Ads_z;
    }

    public final boolean f6rOkeW() {
        ce280h ce280hVar = this.f6rOkeW;
        if (!ce280hVar.whjgU.getBoolean("is_pub_misconfigured", false)) {
            int i = !ezDzCv6() ? 0 : ce280hVar.whjgU.getInt("consent_status", 0);
            if (i != 1 && i != 3) {
                return false;
            }
        }
        return true;
    }

    public final int whjgU() {
        if (!ezDzCv6()) {
            return 1;
        }
        String string = this.f6rOkeW.whjgU.getString("privacy_options_requirement_status", "UNKNOWN");
        if (string == null) {
            Analytics_hLre3N.HFMOOd6dn("Name Net_is null");
        } else {
            if (string.equals("UNKNOWN")) {
                return 1;
            }
            if (string.equals("NOT_REQUIRED")) {
                return 2;
            }
            if (string.equals("REQUIRED")) {
                return 3;
            }
            Analytics_hLre3N.wZgCypW("No enum constant com.google.android.ump.ConsentInformation.PrivacyOptionsRequirementStatus.".concat(string));
        }
        return 0;
    }
}
