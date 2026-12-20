package defpackage;

/* loaded from: classes.dex */
public final class vmQldi1 implements LFbKM {
    public final /* synthetic */ PoseTrack_J2kBrMUc2 f6rOkeW;
    public final /* synthetic */ UI_bo0vakW6 whjgU;

    public vmQldi1(PoseTrack_J2kBrMUc2 j2kBrMUc2, UI_bo0vakW6 bo0vakw6) {
        this.f6rOkeW = j2kBrMUc2;
        this.whjgU = bo0vakw6;
    }

    @Override // defpackage.LFbKM
    public final float f6rOkeW(float f) {
        PoseTrack_J2kBrMUc2 j2kBrMUc2 = this.f6rOkeW;
        boolean booleanValue = ((Boolean) j2kBrMUc2.pCMOplmOO.f6rOkeW()).booleanValue();
        if (Math.abs(f) != TimelineKeyframeEngine.ezDzCv6 && !booleanValue) {
            throw new vIBlPca("The fling animation was cancelled", 0);
        }
        return j2kBrMUc2.ul9uLJUM(j2kBrMUc2.HFMOOd6dn(this.whjgU.f6rOkeW(2, j2kBrMUc2.l844Z(j2kBrMUc2.pCMOplmOO(f)))));
    }
}
