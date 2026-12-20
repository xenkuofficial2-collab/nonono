package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public final class s1jDpzm extends EffectDef_a21 {
    public final /* synthetic */ ThreadPoolExecutor ETXmI;
    public final /* synthetic */ EffectDef_a21 QVd7WzeM;

    public s1jDpzm(EffectDef_a21 a21Var, ThreadPoolExecutor threadPoolExecutor) {
        this.QVd7WzeM = a21Var;
        this.ETXmI = threadPoolExecutor;
    }

    @Override // defpackage.EffectDef_a21
    public final void oi1me3gJ(Graphics_hp hpVar) {
        ThreadPoolExecutor threadPoolExecutor = this.ETXmI;
        try {
            this.QVd7WzeM.oi1me3gJ(hpVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.EffectDef_a21
    public final void rinpGNjq6(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.ETXmI;
        try {
            this.QVd7WzeM.rinpGNjq6(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
