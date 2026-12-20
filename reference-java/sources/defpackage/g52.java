package defpackage;

import java.Ads_io.IOException;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class g52 implements d62, g42 {
    public WorkMgr_kKz4q ezDzCv6;
    public final Object f6rOkeW;
    public final /* synthetic */ l52 ul9uLJUM;
    public c62 whjgU;

    public g52(l52 l52Var, Object obj) {
        this.ul9uLJUM = l52Var;
        this.whjgU = new c62((CopyOnWriteArrayList) l52Var.ezDzCv6.whjgU, (w52) null);
        this.ezDzCv6 = new WorkMgr_kKz4q(l52Var.ul9uLJUM.QVd7WzeM, (Object) null, false, 29);
        this.f6rOkeW = obj;
    }

    @Override // defpackage.d62
    public final void AAWjF6fH(int i, w52 w52Var, p52 p52Var, mhYgwG mhygwg, int i2) {
        if (f6rOkeW(w52Var)) {
            c62 c62Var = this.whjgU;
            whjgU(mhygwg, w52Var);
            c62Var.getClass();
            c62Var.f6rOkeW(new kYvkGUN(c62Var, p52Var, mhygwg, i2));
        }
    }

    @Override // defpackage.d62
    public final void K9OlLG(int i, w52 w52Var, p52 p52Var, mhYgwG mhygwg) {
        if (f6rOkeW(w52Var)) {
            c62 c62Var = this.whjgU;
            whjgU(mhygwg, w52Var);
            c62Var.getClass();
            c62Var.f6rOkeW(new z52(c62Var, p52Var, mhygwg));
        }
    }

    public final boolean f6rOkeW(w52 w52Var) {
        w52 w52Var2;
        Object obj = this.f6rOkeW;
        l52 l52Var = this.ul9uLJUM;
        boolean Ads_z = false;
        if (w52Var != null) {
            w52Var2 = l52Var.v1apS(obj, w52Var);
            if (w52Var2 == null) {
                return false;
            }
        } else {
            w52Var2 = null;
        }
        l52Var.O6GpiiET(obj);
        c62 c62Var = this.whjgU;
        c62Var.getClass();
        if (!Objects.equals((w52) c62Var.f6rOkeW, w52Var2)) {
            this.whjgU = new c62((CopyOnWriteArrayList) l52Var.ezDzCv6.whjgU, w52Var2);
        }
        WorkMgr_kKz4q kkz4q = this.ezDzCv6;
        kkz4q.getClass();
        if (Objects.equals((w52) kkz4q.AAWjF6fH, w52Var2)) {
            return true;
        }
        this.ezDzCv6 = new WorkMgr_kKz4q((CopyOnWriteArrayList) l52Var.ul9uLJUM.QVd7WzeM, w52Var2, Ads_z, 29);
        return true;
    }

    @Override // defpackage.d62
    public final void qLct9R1Ik(int i, w52 w52Var, mhYgwG mhygwg) {
        if (f6rOkeW(w52Var)) {
            c62 c62Var = this.whjgU;
            whjgU(mhygwg, w52Var);
            c62Var.getClass();
            c62Var.f6rOkeW(new uy1(c62Var, mhygwg));
        }
    }

    @Override // defpackage.d62
    public final void wZgCypW(int i, w52 w52Var, p52 p52Var, mhYgwG mhygwg) {
        if (f6rOkeW(w52Var)) {
            c62 c62Var = this.whjgU;
            whjgU(mhygwg, w52Var);
            c62Var.getClass();
            c62Var.f6rOkeW(new Net_M1A8Hm7(29, c62Var, p52Var, mhygwg, false));
        }
    }

    public final void whjgU(mhYgwG mhygwg, w52 w52Var) {
        long j = mhygwg.whjgU;
        l52 l52Var = this.ul9uLJUM;
        Object obj = this.f6rOkeW;
        l52Var.LjzdkTaiR(j, obj);
        l52Var.LjzdkTaiR(mhygwg.ezDzCv6, obj);
    }

    @Override // defpackage.d62
    public final void yzolvGg(int i, w52 w52Var, p52 p52Var, mhYgwG mhygwg, IOException iOException, boolean Ads_z) {
        if (f6rOkeW(w52Var)) {
            c62 c62Var = this.whjgU;
            whjgU(mhygwg, w52Var);
            c62Var.getClass();
            c62Var.f6rOkeW(new UI_iu0(c62Var, p52Var, mhygwg, iOException, Ads_z));
        }
    }
}
