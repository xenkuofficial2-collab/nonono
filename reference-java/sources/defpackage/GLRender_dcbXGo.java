package defpackage;

import android.opengl.GLES20;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_dcbXGo implements OeH2scV0n {
    public final /* synthetic */ GLRender_sjskmuBh AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    public /* synthetic */ GLRender_dcbXGo(GLRender_sjskmuBh sjskmubh, int i, int i2, int i3) {
        this.ADIKda = i3;
        this.AAWjF6fH = sjskmubh;
        this.QVd7WzeM = i;
        this.ETXmI = i2;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        int i2 = this.ETXmI;
        int i3 = this.QVd7WzeM;
        GLRender_sjskmuBh sjskmubh = this.AAWjF6fH;
        switch (i) {
            case 0:
                int[] iArr = new int[1];
                GLRender_iAknp iaknp = sjskmubh.whjgU;
                iaknp.getClass();
                GLES20.glGetIntegerv(36006, iArr, 0);
                int[] iArr2 = new int[4];
                iaknp.getClass();
                GLES20.glGetIntegerv(2978, iArr2, 0);
                boolean glIsEnabled = GLES20.glIsEnabled(3042);
                boolean glIsEnabled2 = GLES20.glIsEnabled(3089);
                boolean glIsEnabled3 = GLES20.glIsEnabled(2960);
                boolean glIsEnabled4 = GLES20.glIsEnabled(2929);
                if (glIsEnabled) {
                    GLES20.glDisable(3042);
                }
                if (glIsEnabled2) {
                    GLES20.glDisable(3089);
                }
                if (glIsEnabled3) {
                    GLES20.glDisable(2960);
                }
                if (glIsEnabled4) {
                    GLES20.glDisable(2929);
                }
                iaknp.getClass();
                try {
                    return sjskmubh.K9OlLG(i3, i2);
                } finally {
                    GLRender_iAknp.ul9uLJUM(iaknp, iArr[0]);
                    GLES20.glViewport(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
                    if (glIsEnabled) {
                        GLES20.glEnable(3042);
                    }
                    if (glIsEnabled2) {
                        GLES20.glEnable(3089);
                    }
                    if (glIsEnabled3) {
                        GLES20.glEnable(2960);
                    }
                    if (glIsEnabled4) {
                        GLES20.glEnable(2929);
                    }
                    iaknp.f6rOkeW(0);
                }
            default:
                int[] iArr3 = new int[1];
                GLRender_iAknp iaknp2 = sjskmubh.whjgU;
                iaknp2.getClass();
                GLES20.glGetIntegerv(36006, iArr3, 0);
                int[] iArr4 = new int[4];
                iaknp2.getClass();
                GLES20.glGetIntegerv(2978, iArr4, 0);
                boolean glIsEnabled5 = GLES20.glIsEnabled(3042);
                boolean glIsEnabled6 = GLES20.glIsEnabled(3089);
                boolean glIsEnabled7 = GLES20.glIsEnabled(2960);
                boolean glIsEnabled8 = GLES20.glIsEnabled(2929);
                if (glIsEnabled5) {
                    GLES20.glDisable(3042);
                }
                if (glIsEnabled6) {
                    GLES20.glDisable(3089);
                }
                if (glIsEnabled7) {
                    GLES20.glDisable(2960);
                }
                if (glIsEnabled8) {
                    GLES20.glDisable(2929);
                }
                iaknp2.getClass();
                try {
                    return sjskmubh.K9OlLG(i3, i2);
                } finally {
                    GLRender_iAknp.ul9uLJUM(iaknp2, iArr3[0]);
                    GLES20.glViewport(iArr4[0], iArr4[1], iArr4[2], iArr4[3]);
                    if (glIsEnabled5) {
                        GLES20.glEnable(3042);
                    }
                    if (glIsEnabled6) {
                        GLES20.glEnable(3089);
                    }
                    if (glIsEnabled7) {
                        GLES20.glEnable(2960);
                    }
                    if (glIsEnabled8) {
                        GLES20.glEnable(2929);
                    }
                    iaknp2.f6rOkeW(0);
                }
        }
    }
}
