package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_guuN48EaH implements OeH2scV0n {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ String QVd7WzeM;

    public /* synthetic */ GLRender_guuN48EaH(int i, Context context, String str) {
        this.ADIKda = i;
        this.AAWjF6fH = context;
        this.QVd7WzeM = str;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object qTFpCLH;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        switch (i) {
            case 0:
                Map map = GLRender_lIOc7qPJY.f6rOkeW;
                int wDcZsq = EffectDef_lr.wDcZsq(str);
                int VqSO4Lt = GLRender_lIOc7qPJY.VqSO4Lt(context, "thumbnails/sample.jpg");
                GLRender_iAknp iaknp = GLRender_lIOc7qPJY.rDKpR1;
                iaknp.getClass();
                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                GLES20.glClear(16384);
                GLES20.glUseProgram(GLRender_lIOc7qPJY.jFnKp);
                GLRender_lIOc7qPJY.l844Z(GLRender_lIOc7qPJY.jFnKp, VqSO4Lt);
                GLRender_lIOc7qPJY.yzolvGg(GLRender_lIOc7qPJY.jFnKp);
                GLES20.glBindTexture(3553, GLRender_lIOc7qPJY.f6rOkeW());
                iaknp.HFMOOd6dn(0, 0, 256, 256);
                GLES20.glUseProgram(GLRender_lIOc7qPJY.HyZdy);
                GLRender_lIOc7qPJY.l844Z(GLRender_lIOc7qPJY.HyZdy, VqSO4Lt);
                iaknp.f6rOkeW(1);
                GLES20.glBindTexture(3553, GLRender_lIOc7qPJY.f6rOkeW());
                GLRender_eiF65DCY eif65dcy = GLRender_lIOc7qPJY.JDp16;
                int i2 = GLRender_lIOc7qPJY.HyZdy;
                eif65dcy.getClass();
                GLES20.glUniform1i(GLES20.glGetUniformLocation(i2, "uBackdrop"), 1);
                GLES20.glUniform1i(GLES20.glGetUniformLocation(GLRender_lIOc7qPJY.HyZdy, "uMode"), wDcZsq);
                GLES20.glUniform1f(GLES20.glGetUniformLocation(GLRender_lIOc7qPJY.HyZdy, "uStrength"), 1.0f);
                GLES20.glUniform1f(GLES20.glGetUniformLocation(GLRender_lIOc7qPJY.HyZdy, "uAlpha"), 1.0f);
                GLRender_lIOc7qPJY.lfEweIeJ(GLRender_lIOc7qPJY.HyZdy, "uTargetSize", 256.0f, 256.0f);
                GLRender_lIOc7qPJY.ETXmI(GLRender_lIOc7qPJY.HyZdy, GLRender_yePm35I.ezDzCv6);
                return rHta768t;
            case 1:
                Map map2 = GLRender_lIOc7qPJY.f6rOkeW;
                int f6rOkeW = T8sVV.f6rOkeW(str);
                GLRender_eiF65DCY eif65dcy2 = GLRender_lIOc7qPJY.JDp16;
                int VqSO4Lt2 = GLRender_lIOc7qPJY.VqSO4Lt(context, "thumbnails/sample.jpg");
                GLRender_iAknp iaknp2 = GLRender_lIOc7qPJY.rDKpR1;
                iaknp2.getClass();
                GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                GLES20.glClear(16384);
                GLES20.glUseProgram(GLRender_lIOc7qPJY.jFnKp);
                GLRender_lIOc7qPJY.l844Z(GLRender_lIOc7qPJY.jFnKp, VqSO4Lt2);
                GLRender_lIOc7qPJY.yzolvGg(GLRender_lIOc7qPJY.jFnKp);
                if (f6rOkeW != 0) {
                    GLES20.glBindTexture(3553, GLRender_lIOc7qPJY.f6rOkeW());
                    iaknp2.HFMOOd6dn(0, 0, 256, 256);
                    if (GLRender_lIOc7qPJY.nxY6Wnl == 0) {
                        try {
                            qTFpCLH = Integer.valueOf(eif65dcy2.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", "\n        precision mediump float;\n        varying vec2 vTex;\n        void main() {\n            float d = distance(vTex, vec2(0.5));\n            float a = 1.0 - smoothstep(0.30, 0.44, d);\n            float v = 0.15 + 0.85 * vTex.x;\n            gl_FragColor = vec4(vec3(v) * a, a);\n        }\n    "));
                        } catch (Throwable th) {
                            qTFpCLH = new DataModel_QTFpCLH(th);
                        }
                        if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
                            qTFpCLH = 0;
                        }
                        GLRender_lIOc7qPJY.nxY6Wnl = ((Number) qTFpCLH).intValue();
                    }
                    if (GLRender_lIOc7qPJY.nxY6Wnl != 0 && GLRender_lIOc7qPJY.DeqBrqJkz != 0) {
                        GLRender_iAknp iaknp3 = GLRender_lIOc7qPJY.rDKpR1;
                        GLRender_iAknp.wZgCypW(iaknp3, GLRender_lIOc7qPJY.AAWjF6fH);
                        iaknp3.getClass();
                        GLES20.glClearColor(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                        GLES20.glClear(16384);
                        GLES20.glUseProgram(GLRender_lIOc7qPJY.nxY6Wnl);
                        GLRender_lIOc7qPJY.yzolvGg(GLRender_lIOc7qPJY.nxY6Wnl);
                        GLRender_iAknp.wZgCypW(iaknp3, GLRender_lIOc7qPJY.ADIKda);
                        GLES20.glUseProgram(GLRender_lIOc7qPJY.DeqBrqJkz);
                        GLRender_lIOc7qPJY.l844Z(GLRender_lIOc7qPJY.DeqBrqJkz, GLRender_lIOc7qPJY.AAWjF6fH);
                        iaknp3.f6rOkeW(1);
                        GLES20.glBindTexture(3553, GLRender_lIOc7qPJY.f6rOkeW());
                        int i3 = GLRender_lIOc7qPJY.DeqBrqJkz;
                        eif65dcy2.getClass();
                        GLES20.glUniform1i(GLES20.glGetUniformLocation(i3, "uBackdrop"), 1);
                        GLES20.glUniform1i(GLES20.glGetUniformLocation(GLRender_lIOc7qPJY.DeqBrqJkz, "uMaskMode"), f6rOkeW);
                        GLRender_lIOc7qPJY.lfEweIeJ(GLRender_lIOc7qPJY.DeqBrqJkz, "uTargetSize", 256.0f, 256.0f);
                        GLRender_lIOc7qPJY.yzolvGg(GLRender_lIOc7qPJY.DeqBrqJkz);
                        iaknp3.f6rOkeW(0);
                    }
                }
                return rHta768t;
            default:
                Map map3 = GLRender_lIOc7qPJY.f6rOkeW;
                Bitmap ADIKda = GLRender_lIOc7qPJY.ADIKda(context, str);
                if (ADIKda == null) {
                    ADIKda = !str.equals("thumbnails/sample.jpg") ? GLRender_lIOc7qPJY.ADIKda(context, "thumbnails/sample.jpg") : null;
                    if (ADIKda == null) {
                        ADIKda = GLRender_lIOc7qPJY.nccOKIk2y();
                    }
                }
                int min = Math.min(ADIKda.getWidth(), ADIKda.getHeight());
                Bitmap createBitmap = str.equals("thumbnails/sample_night_market.png") ? Bitmap.createBitmap(ADIKda, (ADIKda.getWidth() - min) / 2, (ADIKda.getHeight() - min) / 2, min, min) : ADIKda;
                createBitmap.getClass();
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 256, 256, true);
                createScaledBitmap.getClass();
                if (createBitmap != ADIKda && createBitmap != createScaledBitmap) {
                    createBitmap.recycle();
                }
                if (ADIKda != createScaledBitmap) {
                    ADIKda.recycle();
                }
                return Timeline_xc1.LjzdkTaiR(createScaledBitmap);
        }
    }
}
