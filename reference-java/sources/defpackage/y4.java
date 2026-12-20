package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class y4 {
    public final zo ezDzCv6;
    public final Context f6rOkeW;
    public final gn ul9uLJUM = new gn(Collections.EMPTY_LIST, false);
    public boolean whjgU;

    public y4(Context context, zo zoVar) {
        this.f6rOkeW = context;
        this.ezDzCv6 = zoVar;
    }

    public final boolean f6rOkeW() {
        zo zoVar = this.ezDzCv6;
        return ((zoVar == null || !zoVar.HFMOOd6dn.LyrUgTu) && !this.ul9uLJUM.ADIKda) || this.whjgU;
    }

    public final void whjgU(String str) {
        List<String> list;
        gn gnVar = this.ul9uLJUM;
        zo zoVar = this.ezDzCv6;
        if ((zoVar == null || !zoVar.HFMOOd6dn.LyrUgTu) && !gnVar.ADIKda) {
            return;
        }
        if (str == null) {
            str = "";
        }
        if (zoVar != null) {
            zoVar.whjgU(3, str, null);
            return;
        }
        if (!gnVar.ADIKda || (list = gnVar.AAWjF6fH) == null) {
            return;
        }
        for (String str2 : list) {
            if (!TextUtils.isEmpty(str2)) {
                String replace = str2.replace("{NAVIGATION_URL}", Uri.encode(str));
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                new zh(this.f6rOkeW, "", replace, null).UJwlhs();
            }
        }
    }
}
