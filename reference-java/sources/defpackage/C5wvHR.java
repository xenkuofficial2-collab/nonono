package defpackage;

import org.mozilla.javascript.Context;

/* loaded from: classes.dex */
public final class C5wvHR implements HZG6iE9 {
    public final /* synthetic */ fz3a4 AAWjF6fH;
    public final /* synthetic */ boolean ADIKda;
    public final /* synthetic */ QSmcwHoKz ETXmI;
    public final /* synthetic */ g1HAniyh QVd7WzeM;

    public C5wvHR(boolean Ads_z, fz3a4 fz3a4Var, g1HAniyh g1haniyh, QSmcwHoKz qSmcwHoKz) {
        this.ADIKda = Ads_z;
        this.AAWjF6fH = fz3a4Var;
        this.QVd7WzeM = g1haniyh;
        this.ETXmI = qSmcwHoKz;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
        int intValue = ((Number) obj2).intValue();
        if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
            DepthMeshTextureRenderer.j8bBm6Bc.ul9uLJUM(this.ADIKda, false, this.AAWjF6fH, null, this.QVd7WzeM, this.ETXmI, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, a9wpCYS, 100663296, Context.VERSION_ES6);
        } else {
            a9wpCYS.VIhQS3();
        }
        return RHta768t.f6rOkeW;
    }
}
