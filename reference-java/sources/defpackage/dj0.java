package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class dj0 implements rk0 {
    public static String ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final jq whjgU;

    public dj0(Context context, jq jqVar) {
        this.f6rOkeW = 3;
        this.whjgU = jqVar;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        int i = this.f6rOkeW;
        jq jqVar = this.whjgU;
        switch (i) {
            case 0:
                return jqVar.whjgU(new kc(1));
            case 1:
                return jqVar.whjgU(kc.ezDzCv6);
            case 2:
                return jqVar.whjgU(kc.ul9uLJUM);
            case 3:
                return jqVar.whjgU(new kc(this));
            case 4:
                return jqVar.whjgU(new kc(5));
            default:
                return jqVar.whjgU(kc.l844Z);
        }
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return 55;
            case 1:
                return 20;
            case 2:
                return 24;
            case 3:
                return 27;
            case 4:
                return 45;
            default:
                return 51;
        }
    }

    public /* synthetic */ dj0(jq jqVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = jqVar;
    }
}
