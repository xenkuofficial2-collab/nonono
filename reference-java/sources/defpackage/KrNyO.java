package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class KrNyO implements B0awcJt {
    public final PoseTrack_SJR6O0 f6rOkeW;

    public KrNyO(PoseTrack_SJR6O0 sjr6o0) {
        this.f6rOkeW = sjr6o0;
    }

    @Override // defpackage.B0awcJt
    public final int ezDzCv6() {
        int i;
        PoseTrack_SJR6O0 sjr6o0 = this.f6rOkeW;
        if (sjr6o0.HFMOOd6dn().yzolvGg.isEmpty()) {
            return 0;
        }
        FkhE9OMk HFMOOd6dn = sjr6o0.HFMOOd6dn();
        m2OfPOg7 m2ofpog7 = HFMOOd6dn.VqSO4Lt;
        m2OfPOg7 m2ofpog72 = m2OfPOg7.ADIKda;
        int l844Z = (int) (m2ofpog7 == m2ofpog72 ? HFMOOd6dn.l844Z() & 4294967295L : HFMOOd6dn.l844Z() >> 32);
        FkhE9OMk HFMOOd6dn2 = sjr6o0.HFMOOd6dn();
        m2OfPOg7 m2ofpog73 = HFMOOd6dn2.VqSO4Lt;
        List list = HFMOOd6dn2.yzolvGg;
        boolean Ads_z = m2ofpog73 == m2ofpog72;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < list.size()) {
            PoseTrack_LHyLa1wa lHyLa1wa = (PoseTrack_LHyLa1wa) list.get(i2);
            int i5 = Ads_z ? lHyLa1wa.K9OlLG : lHyLa1wa.VqSO4Lt;
            if (i5 == -1) {
                i2++;
            } else {
                int i6 = 0;
                while (i2 < list.size()) {
                    PoseTrack_LHyLa1wa lHyLa1wa2 = (PoseTrack_LHyLa1wa) list.get(i2);
                    if ((Ads_z ? lHyLa1wa2.K9OlLG : lHyLa1wa2.VqSO4Lt) != i5) {
                        break;
                    }
                    i6 = Math.max(i6, (int) (Ads_z ? ((PoseTrack_LHyLa1wa) list.get(i2)).LyrUgTu & 4294967295L : ((PoseTrack_LHyLa1wa) list.get(i2)).LyrUgTu >> 32));
                    i2++;
                }
                i3 += i6;
                i4++;
            }
        }
        int i7 = (i3 / i4) + HFMOOd6dn2.rj2oTU;
        if (i7 != 0 && (i = l844Z / i7) >= 1) {
            return i;
        }
        return 1;
    }

    @Override // defpackage.B0awcJt
    public final int f6rOkeW() {
        return this.f6rOkeW.HFMOOd6dn().K9OlLG;
    }

    @Override // defpackage.B0awcJt
    public final int l844Z() {
        return this.f6rOkeW.ul9uLJUM.whjgU.HFMOOd6dn();
    }

    @Override // defpackage.B0awcJt
    public final boolean ul9uLJUM() {
        return !this.f6rOkeW.HFMOOd6dn().yzolvGg.isEmpty();
    }

    @Override // defpackage.B0awcJt
    public final int whjgU() {
        return ((PoseTrack_LHyLa1wa) BVWVeKmIb.Kw4VCW3(this.f6rOkeW.HFMOOd6dn().yzolvGg)).f6rOkeW;
    }
}
