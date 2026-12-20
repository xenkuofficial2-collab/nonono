package defpackage;

/* loaded from: classes.dex */
public final class b7eZw150 implements nciSFQb {
    public final /* synthetic */ PoseTrack_SJR6O0 f6rOkeW;

    public b7eZw150(PoseTrack_SJR6O0 sjr6o0) {
        this.f6rOkeW = sjr6o0;
    }

    @Override // defpackage.nciSFQb
    public final Object UgSSdblux(int i, JKtBH jKtBH) {
        Object ADIKda = PoseTrack_SJR6O0.ADIKda(this.f6rOkeW, i, jKtBH);
        return ADIKda == cHVQD.ADIKda ? ADIKda : RHta768t.f6rOkeW;
    }

    @Override // defpackage.nciSFQb
    public final int ezDzCv6() {
        PoseTrack_SJR6O0 sjr6o0 = this.f6rOkeW;
        return (-sjr6o0.HFMOOd6dn().LyrUgTu) + sjr6o0.HFMOOd6dn().qLct9R1Ik;
    }

    @Override // defpackage.nciSFQb
    public final int f6rOkeW() {
        PoseTrack_SJR6O0 sjr6o0 = this.f6rOkeW;
        return (int) (sjr6o0.HFMOOd6dn().VqSO4Lt == m2OfPOg7.ADIKda ? sjr6o0.HFMOOd6dn().l844Z() & 4294967295L : sjr6o0.HFMOOd6dn().l844Z() >> 32);
    }

    @Override // defpackage.nciSFQb
    public final K2q3qMlVs l844Z() {
        return new K2q3qMlVs(-1, -1);
    }

    @Override // defpackage.nciSFQb
    public final float ul9uLJUM() {
        PoseTrack_SJR6O0 sjr6o0 = this.f6rOkeW;
        int HFMOOd6dn = sjr6o0.ul9uLJUM.whjgU.HFMOOd6dn();
        int HFMOOd6dn2 = sjr6o0.ul9uLJUM.ezDzCv6.HFMOOd6dn();
        return sjr6o0.ezDzCv6() ? (HFMOOd6dn * 500) + HFMOOd6dn2 + 100.0f : (HFMOOd6dn * 500) + HFMOOd6dn2;
    }

    @Override // defpackage.nciSFQb
    public final float whjgU() {
        PoseTrack_SJR6O0 sjr6o0 = this.f6rOkeW;
        return (sjr6o0.ul9uLJUM.whjgU.HFMOOd6dn() * 500) + sjr6o0.ul9uLJUM.ezDzCv6.HFMOOd6dn();
    }
}
