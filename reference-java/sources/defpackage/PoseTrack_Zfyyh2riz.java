package defpackage;

/* loaded from: classes2.dex */
public final class PoseTrack_Zfyyh2riz {
    public boolean UgSSdblux;
    public final Object f6rOkeW;
    public PoseTrack_Zfyyh2riz l844Z;
    public int ul9uLJUM;
    public final YUeN5ejVD whjgU;
    public int ezDzCv6 = -1;
    public final DataModel_V5wTnZ HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(null);

    public PoseTrack_Zfyyh2riz(Object obj, YUeN5ejVD yUeN5ejVD) {
        this.f6rOkeW = obj;
        this.whjgU = yUeN5ejVD;
    }

    public final PoseTrack_Zfyyh2riz f6rOkeW() {
        if (this.UgSSdblux) {
            DpV6Uo.ezDzCv6("Pin should not be called on an already disposed item ");
        }
        if (this.ul9uLJUM == 0) {
            this.whjgU.ADIKda.add(this);
            PoseTrack_Zfyyh2riz zfyyh2riz = (PoseTrack_Zfyyh2riz) this.HFMOOd6dn.getValue();
            if (zfyyh2riz != null) {
                zfyyh2riz.f6rOkeW();
            } else {
                zfyyh2riz = null;
            }
            this.l844Z = zfyyh2riz;
        }
        this.ul9uLJUM++;
        return this;
    }

    public final void whjgU() {
        if (this.UgSSdblux) {
            return;
        }
        if (this.ul9uLJUM <= 0) {
            DpV6Uo.ezDzCv6("Release should only be called once");
        }
        int i = this.ul9uLJUM - 1;
        this.ul9uLJUM = i;
        if (i == 0) {
            this.whjgU.ADIKda.remove(this);
            PoseTrack_Zfyyh2riz zfyyh2riz = this.l844Z;
            if (zfyyh2riz != null) {
                zfyyh2riz.whjgU();
            }
            this.l844Z = null;
        }
    }
}
