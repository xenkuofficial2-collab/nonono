package defpackage;

import android.opengl.GLES20;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_o3c3D implements OeH2scV0n {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ GLRender_o3c3D(int i, OeH2scV0n oeH2scV0n) {
        this.ADIKda = 0;
        this.AAWjF6fH = i;
        this.QVd7WzeM = oeH2scV0n;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = this.AAWjF6fH;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj;
                if (i2 > 0) {
                    oeH2scV0n.f6rOkeW();
                }
                return rHta768t;
            case 1:
                GLRender_lntaN lntan = (GLRender_lntaN) obj;
                GLRender_iAknp iaknp = lntan.whjgU;
                iaknp.getClass();
                GLES20.glDisable(3042);
                GLRender_DoSOwRon doSOwRon = lntan.ul9uLJUM.UgSSdblux;
                if (doSOwRon != null) {
                    GLRender_lntaN.ETXmI(lntan, doSOwRon, this.AAWjF6fH, lntan.ezDzCv6.nccOKIk2y, lntan.l844Z.AAWjF6fH, yd76zTXPk.whjgU);
                }
                iaknp.getClass();
                GLES20.glEnable(3042);
                GLES20.glBlendFunc(1, 771);
                return rHta768t;
            default:
                return Integer.valueOf(((QM13DLl5f) ((ZsGXTw2sM) obj).yzolvGg).whjgU.ul9uLJUM(i2));
        }
    }

    public /* synthetic */ GLRender_o3c3D(Object obj, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = i;
    }
}
