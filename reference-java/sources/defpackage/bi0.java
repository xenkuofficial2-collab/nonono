package defpackage;

/* loaded from: classes2.dex */
public final class bi0 implements rk0 {
    public final mn0 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final jq whjgU;

    public /* synthetic */ bi0(jq jqVar, mn0 mn0Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = jqVar;
        this.ezDzCv6 = mn0Var;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        switch (this.f6rOkeW) {
            case 0:
                return this.whjgU.whjgU(new PoseTrack_e6(10, this));
            default:
                return this.whjgU.whjgU(new PoseTrack_e6(20, this));
        }
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return 5;
            default:
                return 21;
        }
    }
}
