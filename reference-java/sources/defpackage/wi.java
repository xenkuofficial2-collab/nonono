package defpackage;

/* loaded from: classes2.dex */
public final class wi extends DRR6J {
    public int UgSSdblux;
    public boolean l844Z;
    public final Object ul9uLJUM;

    public wi() {
        super(5);
        this.ul9uLJUM = new Object();
        this.l844Z = false;
        this.UgSSdblux = 0;
    }

    public final vi VqSO4Lt() {
        vi viVar = new vi(this);
        s90.f6rOkeW("createNewReference: Trying to acquire lock");
        synchronized (this.ul9uLJUM) {
            s90.f6rOkeW("createNewReference: Lock acquired");
            QVd7WzeM(new gUgBW1mY(this, viVar), new WorkMgr_ODfsaj(this, viVar));
            int i = this.UgSSdblux;
            if (i < 0) {
                throw new IllegalStateException();
            }
            this.UgSSdblux = i + 1;
        }
        s90.f6rOkeW("createNewReference: Lock released");
        return viVar;
    }

    public final void qLct9R1Ik() {
        s90.f6rOkeW("releaseOneReference: Trying to acquire lock");
        synchronized (this.ul9uLJUM) {
            s90.f6rOkeW("releaseOneReference: Lock acquired");
            if (this.UgSSdblux <= 0) {
                throw new IllegalStateException();
            }
            s90.f6rOkeW("Releasing 1 reference for JS Engine");
            this.UgSSdblux--;
            rGxYDgGQl();
        }
        s90.f6rOkeW("releaseOneReference: Lock released");
    }

    public final void rGxYDgGQl() {
        s90.f6rOkeW("maybeDestroy: Trying to acquire lock");
        synchronized (this.ul9uLJUM) {
            try {
                s90.f6rOkeW("maybeDestroy: Lock acquired");
                int i = this.UgSSdblux;
                if (i < 0) {
                    throw new IllegalStateException();
                }
                if (this.l844Z && i == 0) {
                    s90.f6rOkeW("No reference Net_is left (including root). Cleaning Ads_up engine.");
                    QVd7WzeM(new QU1NFV(27), new to(1));
                } else {
                    s90.f6rOkeW("There are still references to the engine. Not destroying.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        s90.f6rOkeW("maybeDestroy: Lock released");
    }

    public final void rj2oTU() {
        s90.f6rOkeW("markAsDestroyable: Trying to acquire lock");
        synchronized (this.ul9uLJUM) {
            s90.f6rOkeW("markAsDestroyable: Lock acquired");
            if (this.UgSSdblux < 0) {
                throw new IllegalStateException();
            }
            s90.f6rOkeW("Releasing root reference. JS Engine will be destroyed once other references are released.");
            this.l844Z = true;
            rGxYDgGQl();
        }
        s90.f6rOkeW("markAsDestroyable: Lock released");
    }
}
