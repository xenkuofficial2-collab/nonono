package defpackage;

import android.text.TextUtils;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class fw implements bw {
    public final /* synthetic */ int f6rOkeW;
    public final sb0 whjgU;

    public /* synthetic */ fw(sb0 sb0Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = sb0Var;
    }

    @Override // defpackage.bw
    public final void f6rOkeW(HashMap hashMap) {
        int i = this.f6rOkeW;
        sb0 sb0Var = this.whjgU;
        switch (i) {
            case 0:
                String str = (String) hashMap.get("gesture");
                if (!TextUtils.isEmpty(str)) {
                    int hashCode = str.hashCode();
                    if (hashCode == 97520651) {
                        if (str.equals("flick")) {
                            sb0Var.pCMOplmOO(nb0.QVd7WzeM, true);
                            break;
                        }
                    } else if (hashCode == 109399814 && str.equals("shake")) {
                        sb0Var.pCMOplmOO(nb0.AAWjF6fH, true);
                        break;
                    }
                    sb0Var.pCMOplmOO(nb0.ADIKda, true);
                    break;
                }
                break;
            default:
                String str2 = (String) hashMap.get("test_mode_enabled");
                if (!TextUtils.isEmpty(str2)) {
                    sb0Var.whjgU(str2.equals("true"));
                    break;
                }
                break;
        }
    }
}
