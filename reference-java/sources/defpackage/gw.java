package defpackage;

import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class gw implements bw {
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public gw() {
        this.f6rOkeW = 2;
        h32.YjE2wtb2.UgSSdblux.getClass();
        this.whjgU = jz1.f6rOkeW();
    }

    @Override // defpackage.bw
    public final void f6rOkeW(HashMap hashMap) {
        int i = this.f6rOkeW;
        Object obj = this.whjgU;
        switch (i) {
            case 0:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.fA64O3)).booleanValue()) {
                    PoseTrack_fr1.HyZdy(v71.rj2oTU(((t10) obj).f6rOkeW(true)), Throwable.class, M5e2D.ezDzCv6, kq.f6rOkeW);
                    return;
                }
                return;
            case 1:
                String str = (String) hashMap.get("render_in_browser");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    ((ym0) obj).f6rOkeW(Boolean.parseBoolean(str));
                    return;
                } catch (Exception e) {
                    throw new IllegalStateException("Invalid render_in_browser state", e);
                }
            default:
                CookieManager cookieManager = (CookieManager) obj;
                if (cookieManager == null) {
                    return;
                }
                if (((String) hashMap.get("clear")) == null) {
                    String str2 = (String) hashMap.get("cookie");
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    cookieManager.setCookie((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UJwlhs), str2);
                    return;
                }
                String str3 = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.UJwlhs);
                String cookie = cookieManager.getCookie(str3);
                if (cookie != null) {
                    List VqSO4Lt = JFQRMx.l844Z(new d21(';')).VqSO4Lt(cookie);
                    for (int i2 = 0; i2 < VqSO4Lt.size(); i2++) {
                        String str4 = (String) VqSO4Lt.get(i2);
                        JFQRMx l844Z = JFQRMx.l844Z(new d21('='));
                        str4.getClass();
                        r21 r21Var = (r21) ((s21) l844Z.ETXmI).QVd7WzeM(l844Z, str4);
                        if (!r21Var.hasNext()) {
                            StringBuilder sb = new StringBuilder(String.valueOf(0).length() + 70);
                            sb.append("position (0) must be less than the number Ads_of elements that remained (0)");
                            throw new IndexOutOfBoundsException(sb.toString());
                        }
                        cookieManager.setCookie(str3, String.valueOf((String) r21Var.next()).concat(String.valueOf((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.f14kZkD))));
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ gw(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }
}
