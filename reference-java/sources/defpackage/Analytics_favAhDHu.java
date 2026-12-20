package defpackage;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_favAhDHu implements l3RCqHWn {
    public final /* synthetic */ oOwmwT AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Analytics_favAhDHu(oOwmwT oowmwt, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = oowmwt;
    }

    @Override // defpackage.l3RCqHWn
    public final Object ezDzCv6(t1 t1Var) {
        int i = this.ADIKda;
        oOwmwT oowmwt = this.AAWjF6fH;
        switch (i) {
            case 0:
                return new zbBakjMk((Context) t1Var.f6rOkeW(Context.class), ((Analytics_xAHeaZ) t1Var.f6rOkeW(Analytics_xAHeaZ.class)).ezDzCv6(), t1Var.whjgU(oOwmwT.f6rOkeW(Timeline_t78RT.class)), t1Var.l844Z(VSC5IsCPU.class), (Executor) t1Var.ADIKda(oowmwt));
            default:
                return RemoteConfigRegistrar.lambda$getComponents$0(oowmwt, t1Var);
        }
    }
}
