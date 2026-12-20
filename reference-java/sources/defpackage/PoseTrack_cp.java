package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class PoseTrack_cp implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final ms1 ezDzCv6;
    public final Context f6rOkeW;
    public final SharedPreferences whjgU;
    public String ul9uLJUM = "-1";
    public int l844Z = -1;

    public PoseTrack_cp(Context context, ms1 ms1Var) {
        this.whjgU = PreferenceManager.getDefaultSharedPreferences(context);
        this.ezDzCv6 = ms1Var;
        this.f6rOkeW = context;
    }

    public final void f6rOkeW(int i, String str) {
        Context context;
        qc qcVar = PoseTrack_tc.PnSrZ3uQZ;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        boolean booleanValue = ((Boolean) scVar.f6rOkeW(qcVar)).booleanValue();
        boolean Ads_z = true;
        boolean z2 = (booleanValue && this.whjgU.getInt("IABTCF_gdprApplies", -1) == 0) ? false : true;
        if (!((Boolean) scVar2.f6rOkeW(PoseTrack_tc.mEMVIKn1G)).booleanValue() ? !((str.isEmpty() || str.charAt(0) != '1') && z2) : !(i == 0 || ((str.isEmpty() || (str.charAt(0) != '1' && !str.equals("-1"))) && z2))) {
            Ads_z = false;
        }
        this.ezDzCv6.rj2oTU(Ads_z);
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.nCCX3NG)).booleanValue() && Ads_z && (context = this.f6rOkeW) != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        try {
            qc qcVar = PoseTrack_tc.veVFw0SX;
            g5 g5Var = g5.l844Z;
            Ads_sc scVar = g5Var.ezDzCv6;
            Ads_sc scVar2 = g5Var.ezDzCv6;
            if (!((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                String string = sharedPreferences.getString("IABTCF_PurposeConsents", "-1");
                int i = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                String valueOf = String.valueOf(str);
                int hashCode = valueOf.hashCode();
                if (hashCode == -2004976699) {
                    if (!valueOf.equals("IABTCF_PurposeConsents") || string.equals("-1") || this.ul9uLJUM.equals(string)) {
                        return;
                    }
                    this.ul9uLJUM = string;
                    f6rOkeW(i, string);
                    return;
                }
                if (hashCode == -527267622 && valueOf.equals("gad_has_consent_for_cookies") && ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.mEMVIKn1G)).booleanValue() && i != -1 && this.l844Z != i) {
                    this.l844Z = i;
                    f6rOkeW(i, string);
                    return;
                }
                return;
            }
            boolean equals = Objects.equals(str, "gad_has_consent_for_cookies");
            Context context = this.f6rOkeW;
            ms1 ms1Var = this.ezDzCv6;
            if (equals) {
                int i2 = sharedPreferences.getInt("gad_has_consent_for_cookies", -1);
                ms1Var.ADIKda();
                if (i2 != ms1Var.yzolvGg) {
                    ms1Var.rj2oTU(true);
                    EffectDef_sTjtLM2WD.HyZdy(context);
                }
                ms1Var.whjgU(i2);
                return;
            }
            if (Objects.equals(str, "IABTCF_TCString")) {
                String string2 = sharedPreferences.getString(str, "-1");
                ms1Var.ADIKda();
                String str2 = ms1Var.ETXmI;
                ms1Var.f6rOkeW(string2);
                if ((((Boolean) scVar2.f6rOkeW(PoseTrack_tc.PnSrZ3uQZ)).booleanValue() && sharedPreferences.getInt("IABTCF_gdprApplies", -1) == 0) || Objects.equals(string2, str2)) {
                    return;
                }
                ms1Var.rj2oTU(true);
                EffectDef_sTjtLM2WD.HyZdy(context);
            }
        } catch (Throwable th) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("AdMobPlusIdlessListener.onSharedPreferenceChanged", th);
            s90.whjgU();
        }
    }
}
