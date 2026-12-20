package defpackage;

import android.opengl.GLES20;
import android.os.Trace;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_l5NPzw implements OeH2scV0n {
    public final /* synthetic */ GLRender_sjskmuBh AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ int K9OlLG;
    public final /* synthetic */ long LyrUgTu;
    public final /* synthetic */ Uj9Bsd QVd7WzeM;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ int yzolvGg;

    public /* synthetic */ GLRender_l5NPzw(GLRender_sjskmuBh sjskmubh, Uj9Bsd uj9Bsd, int i, int i2, long j, long j2, int i3, int i4) {
        this.ADIKda = i4;
        this.AAWjF6fH = sjskmubh;
        this.QVd7WzeM = uj9Bsd;
        this.ETXmI = i;
        this.yzolvGg = i2;
        this.LyrUgTu = j;
        this.wZgCypW = j2;
        this.K9OlLG = i3;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int[] iArr;
        switch (this.ADIKda) {
            case 0:
                Uj9Bsd uj9Bsd = this.QVd7WzeM;
                int i = this.ETXmI;
                int i2 = this.yzolvGg;
                long j = this.LyrUgTu;
                long j2 = this.wZgCypW;
                int i3 = this.K9OlLG;
                int[] iArr2 = new int[1];
                GLRender_sjskmuBh sjskmubh = this.AAWjF6fH;
                GLRender_iAknp iaknp = sjskmubh.whjgU;
                iaknp.getClass();
                GLES20.glGetIntegerv(36006, iArr2, 0);
                int[] iArr3 = new int[4];
                iaknp.getClass();
                GLES20.glGetIntegerv(2978, iArr3, 0);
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
                    Trace.beginSection("kf:interpFlow");
                    iArr = iArr2;
                    try {
                        try {
                            sjskmubh.ADIKda(uj9Bsd, i, i2, j, j2, i3, true);
                            GLRender_iAknp.ul9uLJUM(iaknp, iArr[0]);
                            GLES20.glViewport(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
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
                            return uj9Bsd.yzolvGg;
                        } finally {
                        }
                    } catch (Throwable th) {
                        th = th;
                        GLRender_iAknp.ul9uLJUM(iaknp, iArr[0]);
                        GLES20.glViewport(iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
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
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iArr = iArr2;
                }
            default:
                Uj9Bsd uj9Bsd2 = this.QVd7WzeM;
                int i4 = this.ETXmI;
                int i5 = this.yzolvGg;
                long j3 = this.LyrUgTu;
                long j4 = this.wZgCypW;
                int i6 = this.K9OlLG;
                int[] iArr4 = new int[1];
                GLRender_sjskmuBh sjskmubh2 = this.AAWjF6fH;
                GLRender_iAknp iaknp2 = sjskmubh2.whjgU;
                iaknp2.getClass();
                GLES20.glGetIntegerv(36006, iArr4, 0);
                int[] iArr5 = new int[4];
                iaknp2.getClass();
                GLES20.glGetIntegerv(2978, iArr5, 0);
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
                    Trace.beginSection("kf:interpFlow");
                    try {
                        sjskmubh2.ADIKda(uj9Bsd2, i4, i5, j3, j4, i6, true);
                        GLRender_iAknp.ul9uLJUM(iaknp2, iArr4[0]);
                        GLES20.glViewport(iArr5[0], iArr5[1], iArr5[2], iArr5[3]);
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
                        return uj9Bsd2.yzolvGg;
                    } finally {
                    }
                } catch (Throwable th3) {
                    GLRender_iAknp.ul9uLJUM(iaknp2, iArr4[0]);
                    GLES20.glViewport(iArr5[0], iArr5[1], iArr5[2], iArr5[3]);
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
                    throw th3;
                }
        }
    }
}
