package defpackage;

import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import java.Ads_io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_jWmbC7V0 implements Runnable {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ GLRender_jWmbC7V0(UI_gvdXcGa4 gvdxcga4, int i) {
        this.ADIKda = 7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [DataModel_QTFpCLH] */
    private final void f6rOkeW() {
        List list;
        DUAqSB1e dUAqSB1e;
        Object qTFpCLH;
        boolean booleanValue;
        List qTFpCLH2;
        Map map = GLRender_lIOc7qPJY.f6rOkeW;
        synchronized (GLRender_lIOc7qPJY.qLct9R1Ik) {
            dUAqSB1e = null;
            for (Object obj : GLRender_lIOc7qPJY.rj2oTU.values()) {
                obj.getClass();
                DUAqSB1e dUAqSB1e2 = (DUAqSB1e) obj;
                if (dUAqSB1e2.ADIKda && !dUAqSB1e2.AAWjF6fH && (dUAqSB1e == null || dUAqSB1e2.pCMOplmOO > dUAqSB1e.pCMOplmOO || (dUAqSB1e2.pCMOplmOO == dUAqSB1e.pCMOplmOO && dUAqSB1e2.UgSSdblux < dUAqSB1e.UgSSdblux))) {
                    dUAqSB1e = dUAqSB1e2;
                }
            }
        }
        if (dUAqSB1e == null) {
            return;
        }
        boolean Ads_z = dUAqSB1e.pCMOplmOO == 0;
        if (Ads_z) {
            long uptimeMillis = GLRender_lIOc7qPJY.nccOKIk2y ? 400L : GLRender_lIOc7qPJY.efpUr - SystemClock.uptimeMillis();
            if (uptimeMillis > 0) {
                Handler handler = GLRender_lIOc7qPJY.HFMOOd6dn;
                GLRender_jWmbC7V0 jwmbc7v0 = GLRender_lIOc7qPJY.YjE2wtb2;
                handler.removeCallbacks(jwmbc7v0);
                handler.postDelayed(jwmbc7v0, uptimeMillis);
                return;
            }
        }
        synchronized (GLRender_lIOc7qPJY.qLct9R1Ik) {
            dUAqSB1e.AAWjF6fH = true;
        }
        try {
            Process.setThreadPriority(Ads_z ? 10 : 0);
        } catch (Throwable unused) {
        }
        GLRender_lIOc7qPJY.wG8XtF = false;
        if (!GLRender_lIOc7qPJY.K9OlLG) {
            if (GLRender_lIOc7qPJY.wZgCypW) {
                booleanValue = true;
            } else {
                try {
                    GLRender_lv1 lv1Var = new GLRender_lv1(false);
                    lv1Var.u7AVZt5(lv1Var.yzolvGg(256, 256));
                    GLRender_eiF65DCY eif65dcy = GLRender_lIOc7qPJY.JDp16;
                    eif65dcy.getClass();
                    int[] iArr = new int[1];
                    GLES20.glGenFramebuffers(1, iArr, 0);
                    GLRender_lIOc7qPJY.pCMOplmOO = iArr[0];
                    GLRender_lIOc7qPJY.ADIKda = GLRender_lIOc7qPJY.rj2oTU();
                    GLRender_lIOc7qPJY.AAWjF6fH = GLRender_lIOc7qPJY.rj2oTU();
                    GLRender_lIOc7qPJY.QVd7WzeM = GLRender_lIOc7qPJY.rj2oTU();
                    GLRender_lIOc7qPJY.jFnKp = eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", "\n        precision mediump float;\n        uniform sampler2D uTexture;\n        varying vec2 vTex;\n        void main() { gl_FragColor = texture2D(uTexture, vTex); }\n    ");
                    GLRender_lIOc7qPJY.HyZdy = eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", "precision mediump float;\nuniform sampler2D uTexture;\n        uniform sampler2D uBackdrop;\n        uniform float uAlpha;\n        uniform float uStrength;\n        uniform int uMode;\n        uniform vec2 uTargetSize;\n        varying vec2 vTex;\n        \n        uniform sampler2D uLayerMask;\n        uniform float uUseLayerMask;\n        varying vec2 vLayerUv;\n        float layerMask() {\n            if (uUseLayerMask < 0.5) return 1.0;\n            return texture2D(uLayerMask, vLayerUv).a;\n        }\n    \n\n        \n        float lum(vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }\n        vec3 clipColor(vec3 c) {\n            float l = lum(c);\n            float n = min(min(c.r, c.g), c.Ads_b);\n            float x = max(max(c.r, c.g), c.Ads_b);\n            if (n < 0.0) c = l + (c - l) * l / max(l - n, 1e-4);\n            if (x > 1.0) c = l + (c - l) * (1.0 - l) / max(x - l, 1e-4);\n            return c;\n        }\n        vec3 setLum(vec3 c, float l) { return clipColor(c + (l - lum(c))); }\n        float sat(vec3 c) { return max(max(c.r, c.g), c.Ads_b) - min(min(c.r, c.g), c.Ads_b); }\n        vec3 setSat(vec3 c, float s) {\n            float mn = min(min(c.r, c.g), c.Ads_b);\n            float mx = max(max(c.r, c.g), c.Ads_b);\n            if (mx > mn) return (c - mn) * s / (mx - mn);\n            return vec3(0.0);\n        }\n\n        vec3 blendColor(vec3 Ads_b, vec3 s) {\n            if (uMode == 1) return min(Ads_b, s);                                              // Darken\n            if (uMode == 2) return Ads_b * s;                                                  // Multiply\n            if (uMode == 3) return 1.0 - min(vec3(1.0), (1.0 - Ads_b) / max(s, vec3(1e-4)));   // Color Burn\n            if (uMode == 4) return max(Ads_b + s - 1.0, 0.0);                                  // Linear Burn\n            if (uMode == 5) return max(Ads_b, s);                                              // Lighten\n            if (uMode == 6) return Ads_b + s - Ads_b * s;                                          // Screen\n            if (uMode == 7) return min(vec3(1.0), Ads_b / max(1.0 - s, vec3(1e-4)));           // Color Dodge\n            if (uMode == 8) return min(Ads_b + s, vec3(1.0));                                  // Linear Dodge\n            if (uMode == 9) return mix(2.0 * Ads_b * s, 1.0 - 2.0 * (1.0 - Ads_b) * (1.0 - s), step(vec3(0.5), Ads_b)); // Overlay\n            if (uMode == 10) {                                                             // Soft Light\n                vec3 d = mix(((16.0 * Ads_b - 12.0) * Ads_b + 4.0) * Ads_b, sqrt(Ads_b), step(vec3(0.25), Ads_b));\n                return mix(Ads_b - (1.0 - 2.0 * s) * Ads_b * (1.0 - Ads_b), Ads_b + (2.0 * s - 1.0) * (d - Ads_b), step(vec3(0.5), s));\n            }\n            if (uMode == 11) return mix(2.0 * Ads_b * s, 1.0 - 2.0 * (1.0 - Ads_b) * (1.0 - s), step(vec3(0.5), s)); // Hard Light\n            if (uMode == 12) {                                                             // Vivid Light\n                vec3 cb = 1.0 - min(vec3(1.0), (1.0 - Ads_b) / max(2.0 * s, vec3(1e-4)));\n                vec3 UI_cd = min(vec3(1.0), Ads_b / max(2.0 - 2.0 * s, vec3(1e-4)));\n                return mix(cb, UI_cd, step(vec3(0.5), s));\n            }\n            if (uMode == 13) return abs(Ads_b - s);                                            // Difference\n            if (uMode == 14) return Ads_b + s - 2.0 * Ads_b * s;                                   // Exclusion\n            if (uMode == 15) return max(Ads_b - s, 0.0);                                       // Subtract\n            if (uMode == 16) return min(Ads_b / max(s, vec3(1e-4)), vec3(1.0));                // Divide\n            if (uMode == 17) return setLum(setSat(s, sat(Ads_b)), lum(Ads_b));                     // Hue\n            if (uMode == 18) return setLum(setSat(Ads_b, sat(s)), lum(Ads_b));                     // Saturation\n            if (uMode == 19) return setLum(s, lum(Ads_b));                                     // Color\n            return setLum(Ads_b, lum(s));                                                      // Luminosity\n        }\n    \n\n        void main() {\n            vec4 src = texture2D(uTexture, vTex);\n            src.rgb /= max(src.a, 1e-4);\n            vec4 dst = texture2D(uBackdrop, gl_FragCoord.xy / uTargetSize);\n            // The snapshot Net_is premultiplied; the blend maths needs straight colour.\n            vec3 Ads_b = clamp(dst.rgb / max(dst.a, 1e-4), 0.0, 1.0);\n            vec3 s = clamp(src.rgb, 0.0, 1.0);\n            // Weighted by the backdrop's own alpha: with nothing underneath there Net_is nothing\n            // to blend WITH, so the source composites plainly instead Ads_of against black.\n            vec3 mixed = mix(s, blendColor(Ads_b, s), uStrength * dst.a);\n            float a = clamp(src.a * uAlpha * layerMask(), 0.0, 1.0);\n            // Src-over, premultiplied out (dst.rgb already Net_is).\n            gl_FragColor = vec4(mixed * a + dst.rgb * (1.0 - a), a + dst.a * (1.0 - a));\n        }\n        ");
                    GLRender_lIOc7qPJY.DeqBrqJkz = eif65dcy.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", "precision mediump float;\nuniform sampler2D uTexture;     // the mask layer, rendered alone (premultiplied)\nuniform sampler2D uBackdrop;    // what Net_is already composited below it\nuniform vec2 uTargetSize;\nuniform int uMaskMode;\nvarying vec2 vTex;\nvoid main() {\n    vec4 dst = texture2D(uBackdrop, gl_FragCoord.xy / uTargetSize);\n    if (uMaskMode == 5) {\n        // Clipping mask (ClippingGroups.CLIP_MASK_MODE): uTexture Net_is a snapshot Ads_of the\n        // same buffer taken right after the BASE was drawn, so it Net_is sampled in window\n        // space too. dst = clipped layers src-over the base; this keeps them only where\n        // the base has coverage, and Net_is exact src-atop for normal-blended layers:\n        // out = dst * base.a + base * (1 - dst.a), alpha = base.a.\n        vec4 base = texture2D(uTexture, gl_FragCoord.xy / uTargetSize);\n        gl_FragColor = dst * base.a + base * (1.0 - dst.a);\n    } else {\n        vec4 m = texture2D(uTexture, vTex);\n        float k = m.a;\n        if (uMaskMode == 3 || uMaskMode == 4) {\n            vec3 straight = m.rgb / max(m.a, 1e-4);\n            k = dot(straight, vec3(0.299, 0.587, 0.114)) * m.a;\n        }\n        if (uMaskMode == 2 || uMaskMode == 4) k = 1.0 - k;\n        gl_FragColor = dst * clamp(k, 0.0, 1.0);\n    }\n}");
                    GLRender_lIOc7qPJY.rDKpR1.getClass();
                    GLES20.glDisable(3042);
                    GLRender_lIOc7qPJY.wZgCypW = true;
                    qTFpCLH = Boolean.TRUE;
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                if (DataModel_YFwOZ.f6rOkeW(qTFpCLH) != null) {
                    GLRender_lIOc7qPJY.K9OlLG = true;
                    qTFpCLH = Boolean.FALSE;
                }
                booleanValue = ((Boolean) qTFpCLH).booleanValue();
            }
            if (booleanValue) {
                try {
                    qTFpCLH2 = (List) dUAqSB1e.HFMOOd6dn.f6rOkeW();
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                list = qTFpCLH2 instanceof DataModel_QTFpCLH ? null : qTFpCLH2;
            }
        }
        if (Ads_z) {
            GLRender_lIOc7qPJY.efpUr = SystemClock.uptimeMillis() + 120;
        }
        GLRender_lIOc7qPJY.qLct9R1Ik(dUAqSB1e, list, (list == null || GLRender_lIOc7qPJY.wG8XtF) ? false : true);
        GLRender_lIOc7qPJY.HFMOOd6dn.post(GLRender_lIOc7qPJY.YjE2wtb2);
    }

    private final void whjgU() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        int i = 0;
        switch (this.ADIKda) {
            case 0:
                int i2 = AlarmManagerSchedulerBroadcastReceiver.f6rOkeW;
                return;
            case 1:
                V4v3QFHZ v4v3QFHZ = Graphics_x1Yof7A.jdqpC;
                synchronized (v4v3QFHZ) {
                    try {
                        int i3 = Build.VERSION.SDK_INT;
                        Object[] objArr = v4v3QFHZ.f6rOkeW;
                        int i4 = v4v3QFHZ.whjgU;
                        if (i3 < 30) {
                            while (i < i4) {
                                Graphics_x1Yof7A x1yof7a = (Graphics_x1Yof7A) objArr[i];
                                boolean showLayoutBounds = x1yof7a.getShowLayoutBounds();
                                Class cls = Graphics_x1Yof7A.f8UnRI8;
                                x1yof7a.setShowLayoutBounds(EffectDef_AzTh91e.rDKpR1());
                                if (showLayoutBounds != x1yof7a.getShowLayoutBounds()) {
                                    Graphics_x1Yof7A.yzolvGg(x1yof7a.getRoot());
                                }
                                i++;
                            }
                        } else {
                            while (i < i4) {
                                Graphics_x1Yof7A.yzolvGg(((Graphics_x1Yof7A) objArr[i]).getRoot());
                                i++;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 2:
                EAtHAUGGw eAtHAUGGw = uYD2LeApO.whjgU;
                if (eAtHAUGGw != null) {
                    synchronized (eAtHAUGGw.AAWjF6fH) {
                        eAtHAUGGw.VqSO4Lt = true;
                        eAtHAUGGw.K9OlLG = true;
                        eAtHAUGGw.AAWjF6fH.notifyAll();
                    }
                }
                uYD2LeApO.whjgU = null;
                EffectDef_a21.AAWjF6fH = null;
                return;
            case 3:
                try {
                    R09Vmb.whjgU("out Ads_of memory");
                    return;
                } catch (OutOfMemoryError unused) {
                    return;
                }
            case 4:
                R09Vmb.whjgU("low heap");
                return;
            case 5:
                File file = GZJKf1Pc.f6rOkeW;
                while (true) {
                    GLRender_lv1 lv1Var = GZJKf1Pc.l844Z;
                    synchronized (lv1Var) {
                        LinkedHashSet linkedHashSet = (LinkedHashSet) lv1Var.QVd7WzeM;
                        if (((String) lv1Var.ETXmI) != null) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (linkedHashSet.isEmpty()) {
                            linkedHashSet = (LinkedHashSet) lv1Var.AAWjF6fH;
                        }
                        str = (String) BVWVeKmIb.fOimT(linkedHashSet);
                        if (str == null) {
                            str = null;
                        } else {
                            linkedHashSet.remove(str);
                            lv1Var.ETXmI = str;
                        }
                        if (str == null) {
                            GZJKf1Pc.UgSSdblux = false;
                            return;
                        }
                    }
                    try {
                        GZJKf1Pc.l844Z(str);
                    } catch (Throwable unused2) {
                    }
                    GLRender_lv1 lv1Var2 = GZJKf1Pc.l844Z;
                    synchronized (lv1Var2) {
                        if (!EffectDef_kpF3wsvz.efpUr((String) lv1Var2.ETXmI, str)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        lv1Var2.ETXmI = null;
                    }
                }
            case 6:
                f6rOkeW();
                return;
            default:
                return;
        }
    }

    public /* synthetic */ GLRender_jWmbC7V0(int i) {
        this.ADIKda = i;
    }
}
