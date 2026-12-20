package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class gz implements d12 {
    public final v10 ADIKda;
    public final AtomicBoolean AAWjF6fH = new AtomicBoolean(false);
    public final AtomicBoolean QVd7WzeM = new AtomicBoolean(false);

    public gz(v10 v10Var) {
        this.ADIKda = v10Var;
    }

    @Override // defpackage.d12
    public final void HFMOOd6dn() {
        this.ADIKda.jjkMY231E(to.QVd7WzeM);
    }

    @Override // defpackage.d12
    public final void LJVHr() {
    }

    @Override // defpackage.d12
    public final void WAs82OgJ() {
    }

    @Override // defpackage.d12
    public final void ZcicS() {
        AtomicBoolean atomicBoolean = this.QVd7WzeM;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.ADIKda.jjkMY231E(un.ETXmI);
    }

    @Override // defpackage.d12
    public final void i7GiwZz() {
    }

    @Override // defpackage.d12
    public final void nEZWLFa(int i) {
        this.AAWjF6fH.set(true);
        AtomicBoolean atomicBoolean = this.QVd7WzeM;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.ADIKda.jjkMY231E(un.ETXmI);
    }

    @Override // defpackage.d12
    public final void njk9p() {
    }

    @Override // defpackage.d12
    public final void ofb4fG() {
    }

    @Override // defpackage.d12
    public final void oi1me3gJ() {
    }

    @Override // defpackage.d12
    public final void owLafKR() {
    }

    @Override // defpackage.d12
    public final void ubMtR() {
    }
}
