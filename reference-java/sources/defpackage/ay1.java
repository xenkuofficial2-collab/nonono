package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class ay1 {
    public final boolean ezDzCv6;
    public final String f6rOkeW;
    public final String whjgU;

    public ay1(String str, boolean Ads_z) {
        GLRender_Nah0nt.K9OlLG(str);
        this.f6rOkeW = str;
        GLRender_Nah0nt.K9OlLG("com.google.android.gms");
        this.whjgU = "com.google.android.gms";
        this.ezDzCv6 = Ads_z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay1)) {
            return false;
        }
        ay1 ay1Var = (ay1) obj;
        return EffectDef_mkhcLAB.IexGxNR(this.f6rOkeW, ay1Var.f6rOkeW) && EffectDef_mkhcLAB.IexGxNR(this.whjgU, ay1Var.whjgU) && EffectDef_mkhcLAB.IexGxNR(null, null) && this.ezDzCv6 == ay1Var.ezDzCv6;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6rOkeW, this.whjgU, null, 4225, Boolean.valueOf(this.ezDzCv6)});
    }

    public final String toString() {
        String str = this.f6rOkeW;
        if (str != null) {
            return str;
        }
        GLRender_Nah0nt.rj2oTU(null);
        throw null;
    }
}
