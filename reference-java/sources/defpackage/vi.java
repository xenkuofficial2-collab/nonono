package defpackage;

/* loaded from: classes2.dex */
public final class vi extends DRR6J {
    public boolean UgSSdblux;
    public final wi l844Z;
    public final Object ul9uLJUM;

    public vi(wi wiVar) {
        super(5);
        this.ul9uLJUM = new Object();
        this.l844Z = wiVar;
    }

    public final void VqSO4Lt() {
        s90.f6rOkeW("release: Trying to acquire lock");
        synchronized (this.ul9uLJUM) {
            try {
                s90.f6rOkeW("release: Lock acquired");
                if (this.UgSSdblux) {
                    s90.f6rOkeW("release: Lock already released");
                    return;
                }
                this.UgSSdblux = true;
                QVd7WzeM(new PoseTrack_SidGeT8(27), new to(1));
                QVd7WzeM(new UI_UCRH6ME(this), new UI_ld9AgrP2i(this));
                s90.f6rOkeW("release: Lock released");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
