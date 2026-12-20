package defpackage;

/* loaded from: classes.dex */
public final class YQgjW1oa {
    public int ezDzCv6;
    public int f6rOkeW;
    public Object l844Z;
    public float ul9uLJUM;
    public boolean whjgU;

    public static int f6rOkeW(IuXBIv8 iuXBIv8, boolean Ads_z) {
        return Ads_z ? ((PoseTrack_YlTQSAJ) BVWVeKmIb.Kw4VCW3(iuXBIv8.QVd7WzeM)).f6rOkeW + 1 : ((PoseTrack_YlTQSAJ) BVWVeKmIb.K54fJgGL(iuXBIv8.QVd7WzeM)).f6rOkeW - 1;
    }

    public static int whjgU(FkhE9OMk fkhE9OMk, boolean Ads_z) {
        m2OfPOg7 m2ofpog7 = m2OfPOg7.ADIKda;
        if (Ads_z) {
            PoseTrack_LHyLa1wa lHyLa1wa = (PoseTrack_LHyLa1wa) BVWVeKmIb.Kw4VCW3(fkhE9OMk.yzolvGg);
            return (fkhE9OMk.VqSO4Lt == m2ofpog7 ? lHyLa1wa.K9OlLG : lHyLa1wa.VqSO4Lt) + 1;
        }
        PoseTrack_LHyLa1wa lHyLa1wa2 = (PoseTrack_LHyLa1wa) BVWVeKmIb.K54fJgGL(fkhE9OMk.yzolvGg);
        return (fkhE9OMk.VqSO4Lt == m2ofpog7 ? lHyLa1wa2.K9OlLG : lHyLa1wa2.VqSO4Lt) - 1;
    }
}
