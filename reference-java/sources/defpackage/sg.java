package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class sg {
    public final UI_UCRH6ME f6rOkeW;
    public final Executor whjgU;
    public final AtomicReference ezDzCv6 = new AtomicReference();
    public final AtomicReference ul9uLJUM = new AtomicReference();

    public sg(UI_UCRH6ME ucrh6me, Executor executor) {
        this.f6rOkeW = ucrh6me;
        this.whjgU = executor;
    }

    public final void f6rOkeW() {
        nh nhVar = (nh) this.ezDzCv6.get();
        if (nhVar == null) {
            return;
        }
        MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) ((Ads_rg0) this.f6rOkeW.ul9uLJUM()).AAWjF6fH;
        l32 f6rOkeW = l32.f6rOkeW(new Billing_jm(0, (MediaCodec_q20) ujaf4f.QVd7WzeM));
        MediaCodec_q20 q20Var = new MediaCodec_q20(17, nhVar);
        UI_kt ktVar = new UI_kt();
        MediaCodec_q20 q20Var2 = (MediaCodec_q20) ujaf4f.QVd7WzeM;
        l32 l32Var = (l32) ujaf4f.wZgCypW;
        QMPlca qMPlca = (QMPlca) ujaf4f.qLct9R1Ik;
        l32 l32Var2 = (l32) ujaf4f.ETXmI;
        l32 f6rOkeW2 = l32.f6rOkeW(new Ads_VXsn68o(q20Var2, (l32) ujaf4f.yzolvGg, f6rOkeW, l32Var2, q20Var, new v01(f6rOkeW, 19, new t1(q20Var2, f6rOkeW, l32Var, qMPlca, ktVar, l32Var2)), (l32) ujaf4f.K9OlLG));
        if (((l32) ktVar.AAWjF6fH) != null) {
            Analytics_xd5R7wH.ADIKda();
            return;
        }
        ktVar.AAWjF6fH = f6rOkeW2;
        p7 p7Var = (p7) ktVar.ul9uLJUM();
        p7Var.yzolvGg = true;
        yy.f6rOkeW.post(new Ads_z71(this, 20, p7Var));
    }
}
