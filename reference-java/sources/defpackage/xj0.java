package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final class xj0 implements qk0 {
    public final /* synthetic */ int f6rOkeW;
    public final Boolean whjgU;

    public /* synthetic */ xj0(Boolean bool, int i) {
        this.f6rOkeW = i;
        this.whjgU = bool;
    }

    @Override // defpackage.qk0
    public final /* bridge */ /* synthetic */ void wZgCypW(Object obj) {
        int i = this.f6rOkeW;
        Boolean bool = this.whjgU;
        switch (i) {
            case 0:
                Bundle bundle = (Bundle) obj;
                if (bool != null) {
                    bundle.putBoolean("hw_accel", bool.booleanValue());
                    break;
                }
                break;
            default:
                Bundle bundle2 = (Bundle) obj;
                if (bool != null) {
                    if (!bool.booleanValue()) {
                        bundle2.putInt("lft", 0);
                        break;
                    } else {
                        bundle2.putInt("lft", 1);
                        break;
                    }
                } else {
                    bundle2.putInt("lft", -1);
                    break;
                }
        }
    }
}
