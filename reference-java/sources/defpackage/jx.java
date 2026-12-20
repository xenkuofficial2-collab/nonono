package defpackage;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes2.dex */
public final class jx implements yg {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ kx whjgU;

    public /* synthetic */ jx(kx kxVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = kxVar;
    }

    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        int i = this.f6rOkeW;
        kx kxVar = this.whjgU;
        switch (i) {
            case 0:
                kxVar.getClass();
                if (map != null) {
                    String str = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str) && str.equals(kxVar.f6rOkeW)) {
                        kxVar.ezDzCv6.execute(new Net_uc(21, this));
                        break;
                    }
                }
                break;
            default:
                kxVar.getClass();
                if (map != null) {
                    String str2 = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str2) && str2.equals(kxVar.f6rOkeW)) {
                        kxVar.ezDzCv6.execute(new Net_uc(22, this));
                        break;
                    }
                }
                break;
        }
    }
}
