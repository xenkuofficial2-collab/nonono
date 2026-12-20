package defpackage;

/* loaded from: classes.dex */
public final class sWfQCqE extends pXEiAqk {
    public int UgSSdblux;
    public final dLG4I l844Z;

    public sWfQCqE(long j, w4hUodR9v w4huodr9v, dLG4I dlg4i) {
        super(j, w4huodr9v);
        this.l844Z = dlg4i;
        this.UgSSdblux = 1;
    }

    @Override // defpackage.pXEiAqk
    public final dLG4I ADIKda() {
        return null;
    }

    @Override // defpackage.pXEiAqk
    public final void ETXmI() {
        int i = this.UgSSdblux - 1;
        this.UgSSdblux = i;
        if (i == 0) {
            f6rOkeW();
        }
    }

    @Override // defpackage.pXEiAqk
    public final void LyrUgTu(SyU8I syU8I) {
        nPYtsYGf npytsygf = PoseTrack_ZdhyOTyW9.f6rOkeW;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.pXEiAqk
    public final pXEiAqk O6GpiiET(dLG4I dlg4i) {
        PoseTrack_ZdhyOTyW9.ul9uLJUM(this);
        return new OXpZ8(this.whjgU, this.f6rOkeW, PoseTrack_ZdhyOTyW9.ETXmI(dlg4i, this.l844Z, true), this);
    }

    @Override // defpackage.pXEiAqk
    public final void QVd7WzeM() {
        this.UgSSdblux++;
    }

    @Override // defpackage.pXEiAqk
    public final boolean UgSSdblux() {
        return true;
    }

    @Override // defpackage.pXEiAqk
    public final void ezDzCv6() {
        if (this.ezDzCv6) {
            return;
        }
        ETXmI();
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
