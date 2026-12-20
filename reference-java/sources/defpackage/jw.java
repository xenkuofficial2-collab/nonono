package defpackage;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class jw implements bw {
    public final Context f6rOkeW;
    public final ms1 whjgU = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn();

    public jw(Context context) {
        this.f6rOkeW = context;
    }

    @Override // defpackage.bw
    public final void f6rOkeW(HashMap hashMap) {
        String str;
        if (hashMap.isEmpty() || (str = (String) hashMap.get("gad_idless")) == null) {
            return;
        }
        boolean parseBoolean = Boolean.parseBoolean(str);
        this.whjgU.rj2oTU(parseBoolean);
        if (parseBoolean) {
            EffectDef_sTjtLM2WD.HyZdy(this.f6rOkeW);
        }
    }
}
