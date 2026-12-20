package defpackage;

/* loaded from: classes.dex */
public final class tkGRjv implements QSmcwHoKz {
    public final /* synthetic */ int f6rOkeW;
    public static final tkGRjv whjgU = new tkGRjv(0);
    public static final tkGRjv ezDzCv6 = new tkGRjv(1);

    public /* synthetic */ tkGRjv(int i) {
        this.f6rOkeW = i;
    }

    @Override // defpackage.QSmcwHoKz
    public final EffectDef_ZbzY8 f6rOkeW(long j, bf7HG bf7hg, RIs4oPKOG rIs4oPKOG) {
        switch (this.f6rOkeW) {
            case 0:
                float tbvUv = rIs4oPKOG.tbvUv(30.0f);
                return new f0T4Eu(new G47j96X(TimelineKeyframeEngine.ezDzCv6, -tbvUv, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + tbvUv));
            case 1:
                float tbvUv2 = rIs4oPKOG.tbvUv(30.0f);
                return new f0T4Eu(new G47j96X(-tbvUv2, TimelineKeyframeEngine.ezDzCv6, Float.intBitsToFloat((int) (j >> 32)) + tbvUv2, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new f0T4Eu(PoseTrack_RG1xsfDXV.ezDzCv6(0L, j));
        }
    }

    public String toString() {
        switch (this.f6rOkeW) {
            case 2:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
