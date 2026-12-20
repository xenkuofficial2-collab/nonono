package defpackage;

import android.opengl.GLES20;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_s0O4PQGs implements OeH2scV0n {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ GLRender_s0O4PQGs(int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = i;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        int i2 = this.AAWjF6fH;
        switch (i) {
            case 0:
                return new PoseTrack_PGGFC5a1(i2, 0);
            default:
                Map map = GLRender_lIOc7qPJY.f6rOkeW;
                GLRender_lIOc7qPJY.HFMOOd6dn(i2);
                GLRender_lIOc7qPJY.rDKpR1.getClass();
                GLES20.glEnable(3042);
                return RHta768t.f6rOkeW;
        }
    }
}
