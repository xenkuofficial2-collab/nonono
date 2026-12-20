package defpackage;

import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class og0 implements oe0 {
    public final yo0 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object l844Z;
    public final Object ul9uLJUM;
    public final jq whjgU;

    public /* synthetic */ og0(yo0 yo0Var, jq jqVar, Object obj, Object obj2, int i) {
        this.f6rOkeW = i;
        this.ezDzCv6 = yo0Var;
        this.whjgU = jqVar;
        this.l844Z = obj2;
        this.ul9uLJUM = obj;
    }

    public static final String ezDzCv6(int i, String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(i).length());
        sb.append("Error from: ");
        sb.append(str);
        sb.append(", code: ");
        sb.append(i);
        return sb.toString();
    }

    @Override // defpackage.oe0
    public final boolean f6rOkeW(in0 in0Var, zm0 zm0Var) {
        dn0 dn0Var;
        switch (this.f6rOkeW) {
            case 0:
                return !zm0Var.rGxYDgGQl.isEmpty();
            default:
                return (((dd) this.ul9uLJUM) == null || (dn0Var = zm0Var.rj2oTU) == null || dn0Var.f6rOkeW == null) ? false : true;
        }
    }

    @Override // defpackage.oe0
    public final h2YQEP whjgU(in0 in0Var, zm0 zm0Var) {
        re0 re0Var;
        in0 in0Var2;
        int i = 2;
        int i2 = 4;
        switch (this.f6rOkeW) {
            case 0:
                Iterator it = zm0Var.rGxYDgGQl.iterator();
                while (true) {
                    if (it.hasNext()) {
                        try {
                            re0Var = ((qe0) this.ul9uLJUM).f6rOkeW((String) it.next(), zm0Var.v1apS);
                        } catch (on0 unused) {
                        }
                    } else {
                        re0Var = null;
                    }
                }
                re0 re0Var2 = re0Var;
                if (re0Var2 == null) {
                    return PoseTrack_fr1.j8bBm6Bc(new sf0(3, "Unable to instantiate mediation adapter class."));
                }
                pq pqVar = new pq();
                re0Var2.ezDzCv6.czBZ9f(new JFQRMx(this, re0Var2, pqVar));
                if (zm0Var.HyZdy) {
                    in0Var2 = in0Var;
                    Bundle bundle = ((mn0) in0Var2.f6rOkeW.AAWjF6fH).ul9uLJUM.O6GpiiET;
                    Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        bundle.putBundle(AdMobAdapter.class.getName(), bundle2);
                    }
                    bundle2.putBoolean("render_test_ad_label", true);
                } else {
                    in0Var2 = in0Var;
                }
                yo0 yo0Var = this.ezDzCv6;
                wo0 wo0Var = wo0.ADAPTER_LOAD_AD_SYN;
                Objects.requireNonNull(yo0Var);
                UI_ktUO5n5xH ktuo5n5xh = new UI_ktUO5n5xH(this, in0Var2, zm0Var, re0Var2, 18);
                t1 t1Var = new t1(yo0Var, (Object) wo0Var, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, this.whjgU.whjgU(new Ads_xk0(i2, ktuo5n5xh)));
                t1 f6rOkeW = ((yo0) t1Var.LyrUgTu).f6rOkeW(t1Var.rGxYDgGQl(), wo0.ADAPTER_LOAD_AD_ACK);
                ij ijVar = new ij(i, pqVar);
                jq jqVar = kq.pCMOplmOO;
                t1 t1Var2 = new t1((yo0) f6rOkeW.LyrUgTu, f6rOkeW.ADIKda, (String) f6rOkeW.AAWjF6fH, (h2YQEP) f6rOkeW.QVd7WzeM, (List) f6rOkeW.ETXmI, (h2YQEP) PoseTrack_fr1.nxY6Wnl((h2YQEP) f6rOkeW.yzolvGg, ijVar, jqVar));
                return ((yo0) t1Var2.LyrUgTu).f6rOkeW(t1Var2.rGxYDgGQl(), wo0.ADAPTER_WRAP_ADAPTER).VqSO4Lt(new Graphics_hp(this, in0Var, zm0Var, re0Var2, 17)).rGxYDgGQl();
            default:
                pq pqVar2 = new pq();
                MediaCodec_q20 q20Var = new MediaCodec_q20(5);
                Graphics_VfGLH9F vfGLH9F = new Graphics_VfGLH9F(this, pqVar2, in0Var, zm0Var, q20Var, 13, false);
                synchronized (q20Var) {
                    q20Var.AAWjF6fH = vfGLH9F;
                }
                dn0 dn0Var = zm0Var.rj2oTU;
                UI_cd cdVar = new UI_cd(q20Var, dn0Var.whjgU, dn0Var.f6rOkeW);
                wo0 wo0Var2 = wo0.CUSTOM_RENDER_SYN;
                yo0 yo0Var2 = this.ezDzCv6;
                Objects.requireNonNull(yo0Var2);
                AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(this, cdVar);
                t1 t1Var3 = new t1(yo0Var2, (Object) wo0Var2, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, this.whjgU.whjgU(new Ads_xk0(i2, rzxh6a5)));
                t1 f6rOkeW2 = ((yo0) t1Var3.LyrUgTu).f6rOkeW(t1Var3.rGxYDgGQl(), wo0.CUSTOM_RENDER_ACK);
                ij ijVar2 = new ij(i, pqVar2);
                jq jqVar2 = kq.pCMOplmOO;
                return new t1((yo0) f6rOkeW2.LyrUgTu, f6rOkeW2.ADIKda, (String) f6rOkeW2.AAWjF6fH, (h2YQEP) f6rOkeW2.QVd7WzeM, (List) f6rOkeW2.ETXmI, (h2YQEP) PoseTrack_fr1.nxY6Wnl((h2YQEP) f6rOkeW2.yzolvGg, ijVar2, jqVar2)).rGxYDgGQl();
        }
    }
}
