package defpackage;

import android.content.Context;
import android.view.Window;

/* loaded from: classes.dex */
public final class s53WsjMDv extends PoseTrack_UqI6Edatb implements uIjubis {
    public final Window VqSO4Lt;
    public final DataModel_V5wTnZ qLct9R1Ik;
    public boolean rj2oTU;

    public s53WsjMDv(Context context, Window window) {
        super(context);
        this.VqSO4Lt = window;
        this.qLct9R1Ik = EffectDef_lpDEzQ097.Nz1TwXGk(mhfSSki.f6rOkeW);
    }

    @Override // defpackage.PoseTrack_UqI6Edatb
    public final void f6rOkeW(int i, PoseTrack_A9wpCYS a9wpCYS) {
        a9wpCYS.tGbU5au(576708319);
        int i2 = (a9wpCYS.ADIKda(this) ? 4 : 2) | i;
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 3) != 2)) {
            ((HZG6iE9) this.qLct9R1Ik.getValue()).invoke(a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_CemLrv(this, i, 18);
        }
    }

    @Override // defpackage.PoseTrack_UqI6Edatb
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.rj2oTU;
    }

    @Override // defpackage.uIjubis
    public final Window getWindow() {
        return this.VqSO4Lt;
    }
}
