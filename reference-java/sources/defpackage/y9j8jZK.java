package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class y9j8jZK implements GDlMcAC {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ boolean QVd7WzeM;

    public /* synthetic */ y9j8jZK(String str, boolean Ads_z, boolean z2) {
        this.ADIKda = 2;
        this.ETXmI = str;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        boolean Ads_z = this.QVd7WzeM;
        boolean z2 = this.AAWjF6fH;
        Object obj4 = this.ETXmI;
        switch (i) {
            case 0:
                dLG4I dlg4i = (dLG4I) obj4;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((j1UP3eec) obj).getClass();
                if (!a9wpCYS.EdgpIq(intValue & 1, (intValue & 17) != 16)) {
                    a9wpCYS.VIhQS3();
                    break;
                } else {
                    PoseTrack_qaKvrPKX.ezDzCv6(z2, Ads_z, dlg4i, a9wpCYS, 0);
                    break;
                }
            case 1:
                clnTCv2M clntcv2m = (clnTCv2M) obj4;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (!a9wpCYS2.EdgpIq(intValue2 & 1, (intValue2 & 17) != 16)) {
                    a9wpCYS2.VIhQS3();
                    break;
                } else {
                    PoseTrack_SOH0xex.whjgU((z2 && Ads_z) ? clntcv2m.tnbEOyvLL() : Ads_z ? clntcv2m.RTT4ocz() : clntcv2m.pw8t1d(), null, 0L, EffectDef_swMCD5Wa.kYyJL6z(16), null, ZSYDwg6.K9OlLG, null, 0L, null, 0L, 0, false, 0, 0, null, null, a9wpCYS2, 1597440, 0, 262062);
                    break;
                }
            default:
                String str = (String) obj4;
                PoseTrack_A9wpCYS a9wpCYS3 = (PoseTrack_A9wpCYS) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((deoSURiQh) obj).getClass();
                if (!a9wpCYS3.EdgpIq(intValue3 & 1, (intValue3 & 17) != 16)) {
                    a9wpCYS3.VIhQS3();
                    break;
                } else {
                    AudioDecodeAAC_Merged.pCMOplmOO(str, null, !z2 ? XcKdE5p6S.NypfFTf : Ads_z ? XcKdE5p6S.efpUr : XcKdE5p6S.LjzdkTaiR, EffectDef_swMCD5Wa.kYyJL6z(14), null, null, 0L, 0, null, TimelineKeyframeEngine.ezDzCv6, a9wpCYS3, 3072, 1010);
                    break;
                }
        }
        return rHta768t;
    }

    public /* synthetic */ y9j8jZK(int i, Object obj, boolean Ads_z, boolean z2) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
        this.ETXmI = obj;
    }
}
