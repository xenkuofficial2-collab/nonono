package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class gi0 implements qk0 {
    public final boolean AAWjF6fH;
    public final int ADIKda;
    public final K78uV ETXmI;
    public final int HFMOOd6dn;
    public final SZfC1kKe QVd7WzeM;
    public final int UgSSdblux;
    public final boolean ezDzCv6;
    public final c12 f6rOkeW;
    public final float l844Z;
    public final String pCMOplmOO;
    public final String ul9uLJUM;
    public final String whjgU;

    public gi0(c12 c12Var, String str, boolean Ads_z, String str2, float f, int i, int i2, String str3, int i3, boolean z2, SZfC1kKe sZfC1kKe, K78uV k78uV) {
        GLRender_Nah0nt.rGxYDgGQl(c12Var, "the adSize must not be null");
        this.f6rOkeW = c12Var;
        this.whjgU = str;
        this.ezDzCv6 = Ads_z;
        this.ul9uLJUM = str2;
        this.l844Z = f;
        this.UgSSdblux = i;
        this.HFMOOd6dn = i2;
        this.pCMOplmOO = str3;
        this.ADIKda = i3;
        this.AAWjF6fH = z2;
        this.QVd7WzeM = sZfC1kKe;
        this.ETXmI = k78uV;
    }

    @Override // defpackage.qk0
    public final /* bridge */ /* synthetic */ void wZgCypW(Object obj) {
        Bundle bundle = (Bundle) obj;
        c12 c12Var = this.f6rOkeW;
        int i = c12Var.yzolvGg;
        boolean Ads_z = c12Var.LjzdkTaiR;
        Graphics_lc1.JDp16(bundle, "smart_w", "full", i == -1);
        int i2 = c12Var.AAWjF6fH;
        Graphics_lc1.JDp16(bundle, "smart_h", "auto", i2 == -2);
        Graphics_lc1.j8bBm6Bc(bundle, "ene", true, c12Var.qLct9R1Ik);
        Graphics_lc1.JDp16(bundle, "rafmt", "102", c12Var.O6GpiiET);
        Graphics_lc1.JDp16(bundle, "rafmt", "108", c12Var.kYyJL6z);
        Graphics_lc1.JDp16(bundle, "rafmt", "103", c12Var.v1apS);
        Graphics_lc1.JDp16(bundle, "rafmt", "105", Ads_z);
        Graphics_lc1.j8bBm6Bc(bundle, "inline_adaptive_slot", true, this.AAWjF6fH);
        Graphics_lc1.j8bBm6Bc(bundle, "interscroller_slot", true, Ads_z);
        Graphics_lc1.Nz1TwXGk("format", bundle, this.whjgU);
        Graphics_lc1.JDp16(bundle, "fluid", "height", this.ezDzCv6);
        Graphics_lc1.JDp16(bundle, "sz", this.ul9uLJUM, !TextUtils.isEmpty(r2));
        bundle.putFloat("u_sd", this.l844Z);
        bundle.putInt("sw", this.UgSSdblux);
        bundle.putInt("Ads_sh", this.HFMOOd6dn);
        String str = this.pCMOplmOO;
        Graphics_lc1.JDp16(bundle, "Ads_sc", str, true ^ TextUtils.isEmpty(str));
        int i3 = this.ADIKda;
        if (i3 != -1) {
            bundle.putInt("u_mso", i3);
        }
        SZfC1kKe sZfC1kKe = this.QVd7WzeM;
        if (sZfC1kKe != null) {
            bundle.putInt("sam_t", sZfC1kKe.whjgU);
            bundle.putInt("sam_b", sZfC1kKe.ul9uLJUM);
            bundle.putInt("sam_l", sZfC1kKe.f6rOkeW);
            bundle.putInt("sam_r", sZfC1kKe.ezDzCv6);
        }
        K78uV k78uV = this.ETXmI;
        if (k78uV != null) {
            bundle.putInt("rc_tl", k78uV.f6rOkeW);
            bundle.putInt("rc_tr", k78uV.whjgU);
            bundle.putInt("rc_bl", k78uV.ezDzCv6);
            bundle.putInt("rc_br", k78uV.ul9uLJUM);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        c12[] c12VarArr = c12Var.wZgCypW;
        if (c12VarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("height", i2);
            bundle2.putInt("width", i);
            bundle2.putBoolean("is_fluid_height", c12Var.VqSO4Lt);
            arrayList.add(bundle2);
        } else {
            for (c12 c12Var2 : c12VarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", c12Var2.VqSO4Lt);
                bundle3.putInt("height", c12Var2.AAWjF6fH);
                bundle3.putInt("width", c12Var2.yzolvGg);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
