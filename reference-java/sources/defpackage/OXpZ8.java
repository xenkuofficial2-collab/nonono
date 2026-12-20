package defpackage;

/* loaded from: classes.dex */
public final class OXpZ8 extends pXEiAqk {
    public final pXEiAqk UgSSdblux;
    public final dLG4I l844Z;

    public OXpZ8(long j, w4hUodR9v w4huodr9v, dLG4I dlg4i, pXEiAqk pxeiaqk) {
        super(j, w4huodr9v);
        this.l844Z = dlg4i;
        this.UgSSdblux = pxeiaqk;
        pxeiaqk.QVd7WzeM();
    }

    @Override // defpackage.pXEiAqk
    public final dLG4I ADIKda() {
        return null;
    }

    @Override // defpackage.pXEiAqk
    public final void ETXmI() {
        EffectDef_q6Jrxn.rDKpR1();
        throw null;
    }

    @Override // defpackage.pXEiAqk
    public final void LyrUgTu(SyU8I syU8I) {
        nPYtsYGf npytsygf = PoseTrack_ZdhyOTyW9.f6rOkeW;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.pXEiAqk
    public final pXEiAqk O6GpiiET(dLG4I dlg4i) {
        return new OXpZ8(this.whjgU, this.f6rOkeW, PoseTrack_ZdhyOTyW9.ETXmI(dlg4i, this.l844Z, true), this.UgSSdblux);
    }

    @Override // defpackage.pXEiAqk
    public final void QVd7WzeM() {
        EffectDef_q6Jrxn.rDKpR1();
        throw null;
    }

    @Override // defpackage.pXEiAqk
    public final boolean UgSSdblux() {
        return true;
    }

    @Override // defpackage.pXEiAqk
    public final void ezDzCv6() {
        pXEiAqk pxeiaqk = this.UgSSdblux;
        if (this.ezDzCv6) {
            return;
        }
        if (this.whjgU != pxeiaqk.HFMOOd6dn()) {
            f6rOkeW();
        }
        pxeiaqk.ETXmI();
        this.ezDzCv6 = true;
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            wZgCypW();
        }
    }

    @Override // defpackage.pXEiAqk
    public final dLG4I l844Z() {
        return this.l844Z;
    }

    @Override // defpackage.pXEiAqk
    public final void yzolvGg() {
    }
}
