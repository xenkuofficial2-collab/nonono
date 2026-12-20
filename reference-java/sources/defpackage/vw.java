package defpackage;

import android.content.Context;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class vw implements pr1 {
    public final tr1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final fz whjgU;

    public vw(or1 or1Var, fz fzVar) {
        this.f6rOkeW = 2;
        this.ezDzCv6 = or1Var;
        this.whjgU = fzVar;
    }

    @Override // defpackage.tr1
    public final /* bridge */ /* synthetic */ Object ul9uLJUM() {
        int i = this.f6rOkeW;
        fz fzVar = this.whjgU;
        tr1 tr1Var = this.ezDzCv6;
        switch (i) {
            case 0:
                return new uw(fzVar.f6rOkeW(), ((xu) tr1Var).ul9uLJUM());
            case 1:
                return new e40(fzVar.f6rOkeW(), (rq0) tr1Var.ul9uLJUM());
            default:
                return new UI_a40((Context) tr1Var.ul9uLJUM(), new HashSet(), fzVar.f6rOkeW());
        }
    }

    public /* synthetic */ vw(fz fzVar, tr1 tr1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = fzVar;
        this.ezDzCv6 = tr1Var;
    }
}
