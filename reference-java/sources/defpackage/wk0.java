package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wk0 implements qk0 {
    public final ArrayList AAWjF6fH;
    public final String ADIKda;
    public final String ETXmI;
    public final String HFMOOd6dn;
    public final String K9OlLG;
    public final long LyrUgTu;
    public final String QVd7WzeM;
    public final boolean UgSSdblux;
    public final int VqSO4Lt;
    public final String ezDzCv6;
    public final boolean f6rOkeW;
    public final boolean l844Z;
    public final String pCMOplmOO;
    public final String qLct9R1Ik;
    public final boolean ul9uLJUM;
    public final boolean wZgCypW;
    public final boolean whjgU;
    public final boolean yzolvGg;

    public wk0(boolean Ads_z, boolean z2, String str, boolean z3, boolean Ads_z4, boolean z5, String str2, ArrayList arrayList, String str3, String str4, boolean z6, long j, boolean z7, String str5, int i, String str6, String str7, String str8) {
        String str9 = Build.FINGERPRINT;
        String str10 = Build.MODEL;
        this.f6rOkeW = Ads_z;
        this.whjgU = z2;
        this.ezDzCv6 = str;
        this.ul9uLJUM = z3;
        this.l844Z = Ads_z4;
        this.UgSSdblux = z5;
        this.HFMOOd6dn = str2;
        this.pCMOplmOO = str6;
        this.AAWjF6fH = arrayList;
        this.QVd7WzeM = str3;
        this.ETXmI = str4;
        this.yzolvGg = z6;
        this.LyrUgTu = j;
        this.wZgCypW = z7;
        this.K9OlLG = str5;
        this.VqSO4Lt = i;
        this.qLct9R1Ik = str8;
        this.ADIKda = str7;
    }

    @Override // defpackage.qk0
    public final void wZgCypW(Object obj) {
        String str;
        Bundle bundle = (Bundle) obj;
        bundle.putBoolean("cog", this.f6rOkeW);
        bundle.putBoolean("coh", this.whjgU);
        bundle.putString("gl", this.ezDzCv6);
        bundle.putBoolean("simulator", this.ul9uLJUM);
        bundle.putBoolean("is_latchsky", this.l844Z);
        bundle.putInt("build_api_level", this.VqSO4Lt);
        qc qcVar = PoseTrack_tc.dXMxY;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (!((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            bundle.putBoolean("is_sidewinder", this.UgSSdblux);
        }
        bundle.putString("hl", this.HFMOOd6dn);
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.OJBakbOE)).booleanValue() || ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.V0lNCJI)).booleanValue()) {
            bundle.putString("dlc", this.pCMOplmOO);
        }
        ArrayList<String> arrayList = this.AAWjF6fH;
        if (!arrayList.isEmpty()) {
            bundle.putStringArrayList("hl_list", arrayList);
        }
        String str2 = this.ADIKda;
        if (str2 != null) {
            bundle.putString("dgl", str2);
        }
        bundle.putString("mv", this.QVd7WzeM);
        bundle.putString("submodel", Build.MODEL);
        Bundle nccOKIk2y = Graphics_lc1.nccOKIk2y("device", bundle);
        bundle.putBundle("device", nccOKIk2y);
        nccOKIk2y.putString("build", Build.FINGERPRINT);
        nccOKIk2y.putLong("remaining_data_partition_space", this.LyrUgTu);
        Bundle nccOKIk2y2 = Graphics_lc1.nccOKIk2y("browser", nccOKIk2y);
        nccOKIk2y.putBundle("browser", nccOKIk2y2);
        nccOKIk2y2.putBoolean("is_browser_custom_tabs_capable", this.yzolvGg);
        String str3 = this.ETXmI;
        if (!TextUtils.isEmpty(str3)) {
            Bundle nccOKIk2y3 = Graphics_lc1.nccOKIk2y("play_store", nccOKIk2y);
            nccOKIk2y.putBundle("play_store", nccOKIk2y3);
            nccOKIk2y3.putString("package_version", str3);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.btfjPLm)).booleanValue()) {
            bundle.putBoolean("is_bstar", this.wZgCypW);
        }
        String str4 = this.K9OlLG;
        if (!TextUtils.isEmpty(str4)) {
            bundle.putString("v_unity", str4);
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.mu5TVBP6)).booleanValue()) {
            Graphics_lc1.j8bBm6Bc(bundle, "gotmt_l", true, ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.BIjaL)).booleanValue());
            Graphics_lc1.j8bBm6Bc(bundle, "gotmt_i", true, ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.nK3JlSVix)).booleanValue());
        }
        if (!((Boolean) scVar2.f6rOkeW(PoseTrack_tc.mabtIzrE)).booleanValue() || (str = this.qLct9R1Ik) == null) {
            return;
        }
        bundle.putString("sdk_i_s", str);
    }
}
