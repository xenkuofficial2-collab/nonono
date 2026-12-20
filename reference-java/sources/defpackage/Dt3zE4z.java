package defpackage;

/* loaded from: classes2.dex */
public abstract class Dt3zE4z extends qJUVbflLJ implements rdD7DNZX7, Xty5I {
    public GrnGlHY1B wZgCypW;

    public final GrnGlHY1B K9OlLG() {
        GrnGlHY1B grnGlHY1B = this.wZgCypW;
        if (grnGlHY1B != null) {
            return grnGlHY1B;
        }
        EffectDef_kpF3wsvz.IlzY9q("job");
        throw null;
    }

    public abstract boolean VqSO4Lt();

    @Override // defpackage.rdD7DNZX7
    public final void f6rOkeW() {
        Object DeqBrqJkz;
        Object QVd7WzeM;
        qJUVbflLJ qjuvbfllj;
        GrnGlHY1B K9OlLG = K9OlLG();
        do {
            DeqBrqJkz = K9OlLG.DeqBrqJkz();
            if (!(DeqBrqJkz instanceof Dt3zE4z)) {
                if (!(DeqBrqJkz instanceof Xty5I) || ((Xty5I) DeqBrqJkz).ul9uLJUM() == null) {
                    return;
                }
                do {
                    QVd7WzeM = QVd7WzeM();
                    if (QVd7WzeM instanceof ra0JEbn) {
                        return;
                    }
                    if (QVd7WzeM == this) {
                        return;
                    } else {
                        QVd7WzeM.getClass();
                        qjuvbfllj = (qJUVbflLJ) QVd7WzeM;
                    }
                } while (!v9PYFr2V.u7AVZt5(qJUVbflLJ.ADIKda, this, QVd7WzeM, qjuvbfllj.wZgCypW()));
                qjuvbfllj.pCMOplmOO();
                return;
            }
            if (DeqBrqJkz != this) {
                return;
            }
        } while (!v9PYFr2V.u7AVZt5(GrnGlHY1B.ADIKda, K9OlLG, DeqBrqJkz, EffectDef_ts0.AAWjF6fH));
    }

    public lbPc7RGt0 getParent() {
        return K9OlLG();
    }

    public abstract void qLct9R1Ik(Throwable th);

    @Override // defpackage.qJUVbflLJ
    public final String toString() {
        return getClass().getSimpleName() + '@' + EffectDef_AzTh91e.JDp16(this) + "[job@" + EffectDef_AzTh91e.JDp16(K9OlLG()) + ']';
    }

    @Override // defpackage.Xty5I
    public final dsxMWvDur ul9uLJUM() {
        return null;
    }

    @Override // defpackage.Xty5I
    public final boolean whjgU() {
        return true;
    }
}
