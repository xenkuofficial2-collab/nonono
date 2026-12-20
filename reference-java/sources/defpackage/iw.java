package defpackage;

import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class iw implements bw {
    @Override // defpackage.bw
    public final void f6rOkeW(HashMap hashMap) {
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.fA64O3)).booleanValue() || hashMap.isEmpty()) {
            return;
        }
        String str = (String) hashMap.get("is_topics_ad_personalization_allowed");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().O6GpiiET(Boolean.parseBoolean(str));
    }
}
