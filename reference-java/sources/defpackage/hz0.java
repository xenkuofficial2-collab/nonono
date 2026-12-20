package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class hz0 {
    public final long HFMOOd6dn;
    public final boolean UgSSdblux;
    public final g01 ezDzCv6;
    public final p01 f6rOkeW;
    public final ow0 l844Z;
    public final long pCMOplmOO;
    public final f11 ul9uLJUM;
    public final wz0 whjgU;

    public hz0(p01 p01Var, wz0 wz0Var, g01 g01Var, f11 f11Var, ow0 ow0Var, boolean Ads_z, long j, long j2) {
        this.f6rOkeW = p01Var;
        this.whjgU = wz0Var;
        this.ezDzCv6 = g01Var;
        this.ul9uLJUM = f11Var;
        this.l844Z = ow0Var;
        this.UgSSdblux = Ads_z;
        this.HFMOOd6dn = j;
        this.pCMOplmOO = j2;
    }

    public final v71 f6rOkeW() {
        v71 rj2oTU = v71.rj2oTU(this.ezDzCv6.ul9uLJUM());
        dz0 dz0Var = dz0.whjgU;
        t71 t71Var = t71.ADIKda;
        r61 jFnKp = PoseTrack_fr1.jFnKp(rj2oTU, Throwable.class, dz0Var, t71Var);
        p01 p01Var = this.f6rOkeW;
        Objects.requireNonNull(p01Var);
        return PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.vnhhF08tq(jFnKp, new N8jPnP9z(11, p01Var), t71Var), new MLInfer_ez0(this, 0), t71Var);
    }

    public final v71 whjgU(final int i) {
        v71 rj2oTU = v71.rj2oTU(this.whjgU.f6rOkeW());
        N8jPnP9z n8jPnP9z = new N8jPnP9z(12, this);
        t71 t71Var = t71.ADIKda;
        r61 jFnKp = PoseTrack_fr1.jFnKp(PoseTrack_fr1.jFnKp(PoseTrack_fr1.jFnKp(PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.vnhhF08tq(rj2oTU, n8jPnP9z, t71Var), new MLInfer_ez0(this, 1), t71Var), dz0.ezDzCv6, t71Var), bz0.class, dz0.ul9uLJUM, t71Var), cz0.class, dz0.l844Z, t71Var), az0.class, new h21() { // from class: fz0
            @Override // defpackage.h21
            public final /* synthetic */ Object apply(Object obj) {
                hz0 hz0Var = hz0.this;
                if (hz0Var.UgSSdblux) {
                    int i2 = i;
                    if (i2 < hz0Var.HFMOOd6dn) {
                        hz0Var.l844Z.f6rOkeW(new WorkMgr_MmKZ60O(hz0Var, i2, 7), hz0Var.pCMOplmOO * ((long) Math.pow(2.0d, i2)));
                    }
                }
                return gz0.LyrUgTu;
            }
        }, t71Var);
        this.ul9uLJUM.l844Z(1002, jFnKp);
        return jFnKp;
    }
}
