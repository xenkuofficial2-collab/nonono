package defpackage;

/* loaded from: classes.dex */
public final class l1XHl5bQ {
    public final float ezDzCv6;
    public final String f6rOkeW;
    public final GXIrryl0 l844Z;
    public final float ul9uLJUM;
    public final long whjgU;

    public l1XHl5bQ(float f, float f2, long j, GXIrryl0 gXIrryl0, String str) {
        str.getClass();
        this.f6rOkeW = str;
        this.whjgU = j;
        this.ezDzCv6 = f;
        this.ul9uLJUM = f2;
        this.l844Z = gXIrryl0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1XHl5bQ)) {
            return false;
        }
        l1XHl5bQ l1xhl5bq = (l1XHl5bQ) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, l1xhl5bq.f6rOkeW) && GXIrryl0.ul9uLJUM(this.whjgU, l1xhl5bq.whjgU) && Float.compare(this.ezDzCv6, l1xhl5bq.ezDzCv6) == 0 && Float.compare(this.ul9uLJUM, l1xhl5bq.ul9uLJUM) == 0 && EffectDef_kpF3wsvz.efpUr(this.l844Z, l1xhl5bq.l844Z);
    }

    public final int hashCode() {
        int whjgU = lwH0w.whjgU(this.ul9uLJUM, lwH0w.whjgU(this.ezDzCv6, x81uH1X.UgSSdblux(this.whjgU, this.f6rOkeW.hashCode() * 31, 31), 31), 31);
        GXIrryl0 gXIrryl0 = this.l844Z;
        return whjgU + (gXIrryl0 == null ? 0 : Long.hashCode(gXIrryl0.f6rOkeW));
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ColliderCircle(id=", this.f6rOkeW, ", centre=", GXIrryl0.AAWjF6fH(this.whjgU), ", radius=");
        H6OWkXZ5h.wG8XtF(kYyJL6z, this.ezDzCv6, ", depth=", this.ul9uLJUM, ", end=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
