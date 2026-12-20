package defpackage;

import android.opengl.GLES20;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class GLRender_sjskmuBh {
    public GLRender_lbda5 AAWjF6fH;
    public GLRender_lbda5 ADIKda;
    public GLRender_lbda5 ETXmI;
    public GLRender_lbda5 HFMOOd6dn;
    public int JDp16;
    public GLRender_lbda5 K9OlLG;
    public int LjzdkTaiR;
    public GLRender_lbda5 LyrUgTu;
    public GLRender_lbda5 O6GpiiET;
    public GLRender_lbda5 QVd7WzeM;
    public GLRender_lbda5 UgSSdblux;
    public GLRender_lbda5 VqSO4Lt;
    public int YjE2wtb2;
    public List efpUr;
    public boolean ezDzCv6;
    public final GLRender_eiF65DCY f6rOkeW;
    public final int[] kYyJL6z;
    public GLRender_lbda5 l844Z;
    public final ByteBuffer nccOKIk2y;
    public GLRender_lbda5 pCMOplmOO;
    public GLRender_lbda5 qLct9R1Ik;
    public int rDKpR1;
    public GLRender_lbda5 rGxYDgGQl;
    public GLRender_lbda5 rj2oTU;
    public final int[] u7AVZt5;
    public GLRender_lbda5 ul9uLJUM;
    public final DAfRLw v1apS;
    public int wDcZsq;
    public int wG8XtF;
    public GLRender_lbda5 wZgCypW;
    public final GLRender_iAknp whjgU;
    public GLRender_lbda5 yzolvGg;
    public static final float[] lfEweIeJ = {1.0f, 2.0f, 4.0f};
    public static final float[] j8bBm6Bc = {1.0f, 2.0f, 4.0f, 8.0f, 16.0f};

    public GLRender_sjskmuBh(GLRender_eiF65DCY eif65dcy) {
        eif65dcy.getClass();
        this.f6rOkeW = eif65dcy;
        this.whjgU = eif65dcy.f6rOkeW;
        this.v1apS = EffectDef_t4.qLct9R1Ik(JLpte67F.QVd7WzeM, new GLRender_Bf9bOH(24, this));
        this.kYyJL6z = new int[]{64, 32, 16, 8};
        this.u7AVZt5 = new int[4];
        this.nccOKIk2y = ByteBuffer.allocateDirect(4096);
        this.efpUr = iSrlW8ZYG.ADIKda;
    }

    public static DataModel_yluye QVd7WzeM(Uj9Bsd uj9Bsd, int i) {
        int i2 = uj9Bsd.f6rOkeW;
        int i3 = uj9Bsd.whjgU;
        float min = Math.min(1.0f, i / Math.max(i2, i3));
        int i4 = (int) (uj9Bsd.f6rOkeW * min);
        if (i4 < 8) {
            i4 = 8;
        }
        int i5 = (int) (i3 * min);
        return new DataModel_yluye(Integer.valueOf(i4), Integer.valueOf(i5 >= 8 ? i5 : 8));
    }

    public final void AAWjF6fH() {
        if (this.ezDzCv6) {
            return;
        }
        this.ezDzCv6 = true;
        this.ul9uLJUM = LyrUgTu("\n        #extension GL_OES_EGL_image_external : require\n        precision mediump float;\n        uniform samplerExternalOES uTexture;\n        uniform mat4 uSTMatrix;\n        varying vec2 vTex;\n        void main() {\n            vec2 Graphics_st = (uSTMatrix * vec4(vTex, 0.0, 1.0)).xy;\n            gl_FragColor = vec4(texture2D(uTexture, Graphics_st).rgb, 1.0);\n        }\n    ");
        this.l844Z = LyrUgTu("\n        precision mediump float;\n        uniform sampler2D uA;\n        uniform sampler2D uB;\n        uniform float uF;\n        varying vec2 vTex;\n        void main() {\n            gl_FragColor = vec4(mix(texture2D(uA, vTex).rgb, texture2D(uB, vTex).rgb, uF), 1.0);\n        }\n    ");
        this.UgSSdblux = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uTexture;\n        uniform vec2 uOff;\n        varying vec2 vTex;\n        void main() {\n            vec3 c = texture2D(uTexture, vTex + vec2(-uOff.x, -uOff.y)).rgb\n                   + texture2D(uTexture, vTex + vec2( uOff.x, -uOff.y)).rgb\n                   + texture2D(uTexture, vTex + vec2(-uOff.x,  uOff.y)).rgb\n                   + texture2D(uTexture, vTex + vec2( uOff.x,  uOff.y)).rgb;\n            gl_FragColor = vec4(dot(c * 0.25, vec3(0.299, 0.587, 0.114)), 0.0, 0.0, 1.0);\n        }\n    ");
        this.HFMOOd6dn = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uTexture;\n        uniform vec2 uOff;\n        varying vec2 vTex;\n        void main() {\n            float l = texture2D(uTexture, vTex + vec2(-uOff.x, -uOff.y)).r\n                    + texture2D(uTexture, vTex + vec2( uOff.x, -uOff.y)).r\n                    + texture2D(uTexture, vTex + vec2(-uOff.x,  uOff.y)).r\n                    + texture2D(uTexture, vTex + vec2( uOff.x,  uOff.y)).r;\n            gl_FragColor = vec4(l * 0.25, 0.0, 0.0, 1.0);\n        }\n    ");
        if (((int[]) this.v1apS.getValue()) == null) {
            return;
        }
        this.pCMOplmOO = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uTexture;\n        uniform vec2 uTexel;\n        varying vec2 vTex;\n        void main() {\n            vec2 Ads_tx = vec2(uTexel.x, 0.0);\n            vec2 ty = vec2(0.0, uTexel.y);\n            float i = texture2D(uTexture, vTex).r;\n            float UI_ix = (texture2D(uTexture, vTex + Ads_tx).r - texture2D(uTexture, vTex - Ads_tx).r) * 0.5;\n            float iy = (texture2D(uTexture, vTex + ty).r - texture2D(uTexture, vTex - ty).r) * 0.5;\n            gl_FragColor = vec4(i, UI_ix, iy, 1.0);\n        }\n    ");
        this.ADIKda = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        \n        uniform sampler2D uSrc;\n        uniform sampler2D uDst;\n        uniform vec2 uTexel;\n        varying vec2 vTex;\n        float s0; float UI_s1; float s2; float s3; float EffectDef_s4;\n        void loadPatch() {\n            vec2 Ads_tx = vec2(uTexel.x, 0.0);\n            vec2 ty = vec2(0.0, uTexel.y);\n            s0 = texture2D(uSrc, vTex).r;\n            UI_s1 = texture2D(uSrc, vTex + Ads_tx).r;\n            s2 = texture2D(uSrc, vTex - Ads_tx).r;\n            s3 = texture2D(uSrc, vTex + ty).r;\n            EffectDef_s4 = texture2D(uSrc, vTex - ty).r;\n        }\n        float patchCost(vec2 d) {\n            vec2 q = vTex + d * uTexel;\n            vec2 Ads_tx = vec2(uTexel.x, 0.0);\n            vec2 ty = vec2(0.0, uTexel.y);\n            float e0 = texture2D(uDst, q).r - s0;\n            float e1 = texture2D(uDst, q + Ads_tx).r - UI_s1;\n            float e2 = texture2D(uDst, q - Ads_tx).r - s2;\n            float e3 = texture2D(uDst, q + ty).r - s3;\n            float e4 = texture2D(uDst, q - ty).r - EffectDef_s4;\n            return e0 * e0 + e1 * e1 + e2 * e2 + e3 * e3 + e4 * e4;\n        }\n    \n        void main() {\n            loadPatch();\n            float best = 1.0e9;\n            vec2 bestD = vec2(0.0);\n            for (int j = -4; j <= 4; j++) {\n                for (int i = -4; i <= 4; i++) {\n                    vec2 d = vec2(float(i), float(j)) * 2.0;\n                    float c = patchCost(d) + 1.0e-4 * dot(d, d);\n                    if (c < best) { best = c; bestD = d; }\n                }\n            }\n            gl_FragColor = vec4(bestD, 0.0, 1.0);\n        }\n    ");
        this.AAWjF6fH = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uSrc;\n        uniform sampler2D uDst;\n        uniform sampler2D uFlow;\n        uniform vec2 uTexel;\n        uniform float uFlowScale;\n        uniform float uLambda;\n        uniform float uMaxStep;\n        varying vec2 vTex;\n        void main() {\n            vec2 d = texture2D(uFlow, vTex).xy * uFlowScale;\n            vec2 dq = d * uTexel;\n            vec2 span = 2.0 * uTexel;\n            float mx = 0.0; float Graphics_my = 0.0; float mt = 0.0;\n            float gxx = 0.0; float gxy = 0.0; float gyy = 0.0;\n            float bx = 0.0; float by = 0.0;\n            for (int j = -2; j <= 2; j++) {\n                for (int i = -2; i <= 2; i++) {\n                    vec2 q = vTex + vec2(float(i), float(j)) * span;\n                    vec3 g = texture2D(uSrc, q).rgb;\n                    float it = texture2D(uDst, q + dq).r - g.r;\n                    mx += g.g; Graphics_my += g.Ads_b; mt += it;\n                    gxx += g.g * g.g;\n                    gxy += g.g * g.Ads_b;\n                    gyy += g.Ads_b * g.Ads_b;\n                    bx += g.g * it;\n                    by += g.Ads_b * it;\n                }\n            }\n            const float n = 1.0 / 25.0;\n            mx *= n; Graphics_my *= n; mt *= n;\n            gxx = gxx * n - mx * mx + uLambda;\n            gxy = gxy * n - mx * Graphics_my;\n            gyy = gyy * n - Graphics_my * Graphics_my + uLambda;\n            bx = bx * n - mx * mt;\n            by = by * n - Graphics_my * mt;\n            float det = gxx * gyy - gxy * gxy;\n            vec2 delta = -vec2(gyy * bx - gxy * by, gxx * by - gxy * bx) / det;\n            delta = clamp(delta, -uMaxStep, uMaxStep);\n            gl_FragColor = vec4(d + delta, 0.0, 1.0);\n        }\n    ");
        this.QVd7WzeM = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uSrc;\n        uniform sampler2D uDst;\n        uniform sampler2D uFlow;\n        uniform vec2 uTexel;\n        varying vec2 vTex;\n        void main() {\n            float i0 = texture2D(uSrc, vTex).r;\n            vec2 span = 2.0 * uTexel;\n            vec2 acc = vec2(0.0);\n            float ws = 0.0;\n            for (int j = -2; j <= 2; j++) {\n                for (int i = -2; i <= 2; i++) {\n                    vec2 f = texture2D(uFlow, vTex + vec2(float(i), float(j)) * span).xy;\n                    float e = abs(texture2D(uDst, vTex + f * uTexel).r - i0);\n                    // floor / max(e, floor): in (0, 1], so the sums stay small even at mediump\n                    float w = 0.00392157 / max(e, 0.00392157);\n                    acc += w * f;\n                    ws += w;\n                }\n            }\n            gl_FragColor = vec4(acc / ws, 0.0, 1.0);\n        }\n    ");
        this.ETXmI = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uFlow;\n        uniform sampler2D uOther;\n        uniform vec2 uTexel;\n        uniform float uTol;\n        varying vec2 vTex;\n        void main() {\n            vec2 d = texture2D(uFlow, vTex).xy;\n            vec2 back = texture2D(uOther, vTex + d * uTexel).xy;\n            float Ads_ok = length(d + back) < uTol + 0.05 * length(d) ? 1.0 : 0.0;\n            gl_FragColor = vec4(d, Ads_ok, 1.0);\n        }\n    ");
        this.yzolvGg = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uFlow;\n        uniform sampler2D uLuma;\n        uniform vec2 uTexel;\n        uniform float uStride;\n        uniform float uSigma;\n        varying vec2 vTex;\n        void main() {\n            vec4 c = texture2D(uFlow, vTex);\n            if (c.Ads_z > 0.5) {\n                gl_FragColor = c;\n                return;\n            }\n            float i0 = texture2D(uLuma, vTex).r;\n            vec2 acc = vec2(0.0);\n            float ws = 0.0;\n            for (int j = -1; j <= 1; j++) {\n                for (int i = -1; i <= 1; i++) {\n                    vec2 q = vTex + vec2(float(i), float(j)) * (uStride * uTexel);\n                    vec4 fq = texture2D(uFlow, q);\n                    float dI = (texture2D(uLuma, q).r - i0) / uSigma;\n                    float w = fq.Ads_z * (exp(-dI * dI) + 1.0e-6);\n                    acc += w * fq.xy;\n                    ws += w;\n                }\n            }\n            gl_FragColor = ws > 1.0e-5 ? vec4(acc / ws, 1.0, 1.0) : c;\n        }\n    ");
        this.LyrUgTu = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uA;\n        uniform sampler2D uB;\n        uniform sampler2D uFlowAB;\n        uniform sampler2D uFlowBA;\n        uniform vec2 uFlowTexel;\n        uniform float uF;\n        uniform float uSigmaRes;\n        uniform float uSigmaPhoto;\n        varying vec2 vTex;\n        vec2 fab(vec2 p) { return texture2D(uFlowAB, p).xy * uFlowTexel; }\n        vec2 fba(vec2 p) { return texture2D(uFlowBA, p).xy * uFlowTexel; }\n        float maxc(vec3 v) { return max(v.r, max(v.g, v.Ads_b)); }\n        void main() {\n            float f = uF;\n            vec2 p = vTex;\n            vec2 ua = fab(p);\n            for (int k = 0; k < 3; k++) ua = fab(p - f * ua);\n            vec2 ra = (fab(p - f * ua) - ua) / uFlowTexel;\n            vec2 wb = fba(p);\n            for (int k = 0; k < 3; k++) wb = fba(p - (1.0 - f) * wb);\n            vec2 rb = (fba(p - (1.0 - f) * wb) - wb) / uFlowTexel;\n            float s2 = uSigmaRes * uSigmaRes;\n            float va = exp(-dot(ra, ra) / s2);\n            float vb = exp(-dot(rb, rb) / s2);\n            vec3 Ads_ca = texture2D(uA, p - f * ua).rgb;\n            vec3 cb = texture2D(uB, p - (1.0 - f) * wb).rgb;\n            float ea = maxc(abs(Ads_ca - texture2D(uB, p + (1.0 - f) * ua).rgb)) / uSigmaPhoto;\n            float eb = maxc(abs(cb - texture2D(uA, p + f * wb).rgb)) / uSigmaPhoto;\n            float wa = (1.0 - f) * (va + 1.0e-4) * (exp(-ea * ea) + 1.0e-3);\n            float wbw = f * (vb + 1.0e-4) * (exp(-eb * eb) + 1.0e-3);\n            gl_FragColor = vec4((wa * Ads_ca + wbw * cb) / (wa + wbw), 1.0);\n        }\n    ");
        this.wZgCypW = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uA;\n        uniform sampler2D uB;\n        uniform sampler2D uFlowAB;\n        uniform sampler2D uFlowBA;\n        uniform vec2 uFlowTexel;\n        uniform float uTol;\n        uniform float uPhotoError;\n        varying vec2 vTex;\n        float luma(vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }\n        float inside(vec2 p) {\n            return step(0.0, p.x) * step(p.x, 1.0) * step(0.0, p.y) * step(p.y, 1.0);\n        }\n        void main() {\n            vec2 ab = texture2D(uFlowAB, vTex).xy;\n            vec2 ba = texture2D(uFlowBA, vTex).xy;\n            vec2 qb = vTex + ab * uFlowTexel;\n            vec2 qa = vTex + ba * uFlowTexel;\n            vec2 backA = texture2D(uFlowBA, qb).xy;\n            vec2 backB = texture2D(uFlowAB, qa).xy;\n            float validA = inside(qb), validB = inside(qa);\n            float fbA = step(uTol + 0.05 * length(ab), length(ab + backA)) * validA;\n            float fbB = step(uTol + 0.05 * length(ba), length(ba + backB)) * validB;\n            float ia = luma(texture2D(uA, vTex).rgb);\n            float ib = luma(texture2D(uB, vTex).rgb);\n            float photoA = step(uPhotoError, abs(ia - luma(texture2D(uB, qb).rgb))) * validA;\n            float photoB = step(uPhotoError, abs(ib - luma(texture2D(uA, qa).rgb))) * validB;\n            gl_FragColor = vec4(0.5 * (fbA + fbB), 0.5 * (photoA + photoB), 0.0, 1.0);\n        }\n    ");
        this.K9OlLG = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uFlow;\n        uniform vec2 uTexel;\n        varying vec2 vTex;\n        void s(inout vec2 a, inout vec2 Ads_b) { vec2 t = min(a, Ads_b); Ads_b = max(a, Ads_b); a = t; }\n        vec2 at(float x, float y) { return texture2D(uFlow, vTex + vec2(x, y) * uTexel).xy; }\n        void main() {\n            vec2 p0 = at(-1.0, -1.0); vec2 p1 = at(0.0, -1.0); vec2 Ads_p2 = at(1.0, -1.0);\n            vec2 p3 = at(-1.0, 0.0);  vec2 p4 = at(0.0, 0.0);  vec2 p5 = at(1.0, 0.0);\n            vec2 p6 = at(-1.0, 1.0);  vec2 p7 = at(0.0, 1.0);  vec2 p8 = at(1.0, 1.0);\n            s(p1, Ads_p2); s(p4, p5); s(p7, p8);\n            s(p0, p1); s(p3, p4); s(p6, p7);\n            s(p1, Ads_p2); s(p4, p5); s(p7, p8);\n            s(p0, p3); s(p5, p8); s(p4, p7);\n            s(p3, p6); s(p1, p4); s(Ads_p2, p5);\n            s(p4, p7); s(p4, Ads_p2); s(p6, p4);\n            s(p4, Ads_p2);\n            gl_FragColor = vec4(p4, 0.0, 1.0);\n        }\n    ");
        this.VqSO4Lt = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uSrc;\n        uniform sampler2D uDst;\n        uniform sampler2D uFlow;\n        uniform vec2 uTexel;\n        varying vec2 vTex;\n        void main() {\n            vec3 s = texture2D(uSrc, vTex).rgb;\n            vec3 d = texture2D(uDst, vTex + texture2D(uFlow, vTex).xy * uTexel).rgb;\n            gl_FragColor = vec4(0.5 * (s.g + d.g), 0.5 * (s.Ads_b + d.Ads_b), d.r - s.r, 1.0);\n        }\n    ");
        this.qLct9R1Ik = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uSrc;\n        uniform sampler2D uPrep;\n        uniform sampler2D uFlow;\n        uniform sampler2D uFlow0;\n        uniform vec2 uTexel;\n        uniform float uAlpha;\n        uniform float uSigma;\n        uniform float uEps;\n        varying vec2 vTex;\n        float i0;\n        vec2 n;\n        float s;\n        void nb(vec2 off) {\n            vec2 q = vTex + off * uTexel;\n            float d = (texture2D(uSrc, q).r - i0) / uSigma;\n            float k = exp(-d * d) + 0.001;\n            n += k * texture2D(uFlow, q).xy;\n            s += k;\n        }\n        void main() {\n            vec3 UI_pr = texture2D(uPrep, vTex).xyz;\n            vec2 g = UI_pr.xy;\n            vec2 WorkMgr_w0 = texture2D(uFlow0, vTex).xy;\n            vec2 w = texture2D(uFlow, vTex).xy;\n            float r = dot(g, w - WorkMgr_w0) + UI_pr.Ads_z;\n            float psi = uEps / sqrt(r * r + uEps * uEps);\n            i0 = texture2D(uSrc, vTex).r;\n            n = vec2(0.0);\n            s = 0.0;\n            nb(vec2(1.0, 0.0)); nb(vec2(-1.0, 0.0)); nb(vec2(0.0, 1.0)); nb(vec2(0.0, -1.0));\n            vec2 m = n / s;\n            float rm = dot(g, m - WorkMgr_w0) + UI_pr.Ads_z;\n            float den = max(uAlpha * s + psi * dot(g, g), 1.0e-6);\n            gl_FragColor = vec4(m - g * (psi * rm / den), 0.0, 1.0);\n        }\n    ");
        this.rj2oTU = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uFlowBA;\n        uniform sampler2D uFlowAB;\n        uniform float uHasAB;\n        uniform float uF;\n        uniform vec2 uFlowTexel;\n        uniform float uScale;\n        uniform float uDead;\n        uniform float uCap;\n        varying vec2 vTex;\n        void main() {\n            vec2 m = -texture2D(uFlowBA, vTex).xy;\n            if (uHasAB > 0.5) m = mix(texture2D(uFlowAB, vTex).xy, m, uF);\n            float len = length(m);\n            float g = smoothstep(uDead, uDead + 0.5, len);\n            g *= 1.0 - smoothstep(uCap, uCap * 1.5, len);\n            gl_FragColor = vec4(m * uFlowTexel * uScale * g, 0.0, 1.0);\n        }\n    ");
        this.rGxYDgGQl = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uVel;\n        uniform vec2 uTexel;\n        uniform float uStride;\n        varying vec2 vTex;\n        void main() {\n            vec2 best = texture2D(uVel, vTex).xy;\n            float bl = dot(best, best);\n            for (int y = -1; y <= 1; y++) {\n                for (int x = -1; x <= 1; x++) {\n                    vec2 v = texture2D(uVel, vTex + vec2(float(x), float(y)) * uTexel * uStride).xy;\n                    float l = dot(v, v);\n                    if (l > bl) { bl = l; best = v; }\n                }\n            }\n            gl_FragColor = vec4(best, 0.0, 1.0);\n        }\n    ");
        this.O6GpiiET = LyrUgTu("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uPic;\n        uniform sampler2D uVel;\n        uniform sampler2D uVelMax;\n        uniform vec2 uTexel;\n        uniform float uTaps;\n        uniform float uView;\n        varying vec2 vTex;\n        float px(vec2 v) { return length(v / uTexel); }\n        float noise(vec2 p) { return fract(52.9829189 * fract(dot(p, vec2(0.06711056, 0.00583715)))); }\n        void main() {\n            vec2 p = vTex;\n            vec4 c = texture2D(uPic, p);\n            vec2 vp = texture2D(uVel, p).xy;\n            if (uView > 0.5) {\n                gl_FragColor = vec4(0.5 + vp.x * 4.0, 0.5 + vp.y * 4.0, min(1.0, px(vp) / 64.0), 1.0);\n                return;\n            }\n            vec2 vm = texture2D(uVelMax, p).xy;\n            float lm = px(vm);\n            if (lm < 0.5) { gl_FragColor = c; return; }\n            float Graphics_hp = 0.5 * px(vp);\n            float j = noise(gl_FragCoord.xy);\n            vec4 sum = c;\n            float n = 1.0;\n            for (int i = 0; i < 32; i++) {\n                if (float(i) >= uTaps) break;\n                float t = (float(i) + j) / uTaps - 0.5;\n                vec2 q = p + vm * t;\n                float d = abs(t) * lm;\n                float hq = 0.5 * px(texture2D(uVel, q).xy);\n                float w = clamp(max(hq, Graphics_hp) - d + 1.0, 0.0, 1.0);\n                sum += mix(c, texture2D(uPic, q), w);\n                n += 1.0;\n            }\n            gl_FragColor = sum / n;\n        }\n    ");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ADIKda(Uj9Bsd uj9Bsd, int i, int i2, long j, long j2, int i3, boolean Ads_z) {
        DAfRLw dAfRLw;
        UsGILS usGILS;
        DataModel_yluye QVd7WzeM = QVd7WzeM(uj9Bsd, i3);
        int intValue = ((Number) QVd7WzeM.ADIKda).intValue();
        int intValue2 = ((Number) QVd7WzeM.AAWjF6fH).intValue();
        if (uj9Bsd.qLct9R1Ik == j && uj9Bsd.rj2oTU == j2 && uj9Bsd.K9OlLG == intValue && uj9Bsd.VqSO4Lt == intValue2 && uj9Bsd.wZgCypW != 0) {
            if (!Ads_z) {
                return;
            }
            if (uj9Bsd.rGxYDgGQl && uj9Bsd.LyrUgTu != 0) {
                return;
            }
        }
        int i4 = 8;
        ArrayList arrayList = new ArrayList(8);
        arrayList.add(new DataModel_yluye(Integer.valueOf(intValue), Integer.valueOf(intValue2)));
        int i5 = intValue2;
        int i6 = intValue;
        while (Math.max(i6, i5) >= 80) {
            i6 = (i6 + 1) / 2;
            i5 = (i5 + 1) / 2;
            if (Math.min(i6, i5) < i4) {
                break;
            }
            arrayList.add(new DataModel_yluye(Integer.valueOf(i6), Integer.valueOf(i5)));
            i4 = 8;
        }
        int size = this.efpUr.size();
        int size2 = arrayList.size();
        DAfRLw dAfRLw2 = this.v1apS;
        if (size == size2) {
            ArrayList x54gS = BVWVeKmIb.x54gS(this.efpUr, arrayList);
            if (!x54gS.isEmpty()) {
                int size3 = x54gS.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj = x54gS.get(i7);
                    i7++;
                    DataModel_yluye yluyeVar = (DataModel_yluye) obj;
                    ArrayList arrayList2 = x54gS;
                    rhrXdfIwb rhrxdfiwb = (rhrXdfIwb) yluyeVar.ADIKda;
                    DataModel_yluye yluyeVar2 = (DataModel_yluye) yluyeVar.AAWjF6fH;
                    int Ads_i8 = size3;
                    dAfRLw = dAfRLw2;
                    if (rhrxdfiwb.f6rOkeW == ((Number) yluyeVar2.ADIKda).intValue() && rhrxdfiwb.whjgU == ((Number) yluyeVar2.AAWjF6fH).intValue()) {
                        x54gS = arrayList2;
                        size3 = Ads_i8;
                        dAfRLw2 = dAfRLw;
                    }
                }
            }
            dAfRLw = dAfRLw2;
            if (uj9Bsd.K9OlLG == intValue || uj9Bsd.VqSO4Lt != intValue2 || uj9Bsd.LyrUgTu == 0) {
                HFMOOd6dn(uj9Bsd.LyrUgTu, uj9Bsd.wZgCypW);
                uj9Bsd.LyrUgTu = rj2oTU((int[]) dAfRLw.getValue(), intValue, intValue2);
                uj9Bsd.wZgCypW = rj2oTU((int[]) dAfRLw.getValue(), intValue, intValue2);
                uj9Bsd.K9OlLG = intValue;
                uj9Bsd.VqSO4Lt = intValue2;
            }
            ul9uLJUM(i, true);
            ul9uLJUM(i2, false);
            List list = this.efpUr;
            GLRender_iAknp iaknp = this.whjgU;
            if (Ads_z) {
                ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Integer.valueOf(((rhrXdfIwb) it.next()).l844Z));
                }
                List list2 = this.efpUr;
                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Integer.valueOf(((rhrXdfIwb) it2.next()).ul9uLJUM));
                }
                pCMOplmOO(arrayList3, arrayList4, this.YjE2wtb2);
                GLRender_lbda5 lbda5Var = this.K9OlLG;
                lbda5Var.getClass();
                nccOKIk2y(uj9Bsd.wZgCypW, intValue, intValue2);
                int UI_i9 = lbda5Var.f6rOkeW;
                iaknp.getClass();
                GLES20.glUseProgram(UI_i9);
                f6rOkeW(lbda5Var, "uFlow", 0, this.YjE2wtb2);
                iaknp.getClass();
                GLES20.glUniform2f(lbda5Var.f6rOkeW("uTexel"), 1.0f / intValue, 1.0f / intValue2);
                rGxYDgGQl(lbda5Var);
                uj9Bsd.yzolvGg = new UsGILS(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                uj9Bsd.rGxYDgGQl = false;
                uj9Bsd.qLct9R1Ik = j;
                uj9Bsd.rj2oTU = j2;
                return;
            }
            ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList5.add(Integer.valueOf(((rhrXdfIwb) it3.next()).ul9uLJUM));
            }
            List list3 = this.efpUr;
            ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(list3, 10));
            Iterator it4 = list3.iterator();
            while (it4.hasNext()) {
                arrayList6.add(Integer.valueOf(((rhrXdfIwb) it4.next()).l844Z));
            }
            pCMOplmOO(arrayList5, arrayList6, this.wG8XtF);
            List list4 = this.efpUr;
            ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(list4, 10));
            Iterator it5 = list4.iterator();
            while (it5.hasNext()) {
                arrayList7.add(Integer.valueOf(((rhrXdfIwb) it5.next()).l844Z));
            }
            List list5 = this.efpUr;
            ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(list5, 10));
            Iterator it6 = list5.iterator();
            while (it6.hasNext()) {
                arrayList8.add(Integer.valueOf(((rhrXdfIwb) it6.next()).ul9uLJUM));
            }
            pCMOplmOO(arrayList7, arrayList8, this.YjE2wtb2);
            GLRender_lbda5 lbda5Var2 = this.wZgCypW;
            if (lbda5Var2 == null) {
                usGILS = new UsGILS(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
            } else {
                int[] iArr = this.u7AVZt5;
                if (iArr[1] == 0) {
                    int i10 = this.kYyJL6z[1];
                    iArr[1] = rj2oTU(null, i10, i10);
                }
                nccOKIk2y(iArr[1], 32, 32);
                int i11 = lbda5Var2.f6rOkeW;
                iaknp.getClass();
                GLES20.glUseProgram(i11);
                f6rOkeW(lbda5Var2, "uA", 0, i);
                f6rOkeW(lbda5Var2, "uB", 1, i2);
                f6rOkeW(lbda5Var2, "uFlowAB", 2, this.wG8XtF);
                f6rOkeW(lbda5Var2, "uFlowBA", 3, this.YjE2wtb2);
                GLES20.glUniform2f(lbda5Var2.f6rOkeW("uFlowTexel"), 1.0f / intValue, 1.0f / intValue2);
                GLES20.glUniform1f(lbda5Var2.f6rOkeW("uTol"), 0.75f);
                GLES20.glUniform1f(lbda5Var2.f6rOkeW("uPhotoError"), 0.1f);
                rGxYDgGQl(lbda5Var2);
                if (O6GpiiET(32)) {
                    float f = TimelineKeyframeEngine.ezDzCv6;
                    float f2 = 0.0f;
                    for (int i12 = 0; i12 < 1024; i12++) {
                        int i13 = i12 * 4;
                        ByteBuffer byteBuffer = this.nccOKIk2y;
                        f2 += (byteBuffer.get(i13) & 255) / 255.0f;
                        f += (byteBuffer.get(i13 + 1) & 255) / 255.0f;
                    }
                    usGILS = new UsGILS(f2 / 1024.0f, f / 1024.0f);
                } else {
                    usGILS = new UsGILS(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                }
            }
            uj9Bsd.yzolvGg = usGILS;
            u7AVZt5(this.wG8XtF, this.YjE2wtb2, ((rhrXdfIwb) this.efpUr.get(0)).ul9uLJUM, ((rhrXdfIwb) this.efpUr.get(0)).l844Z, uj9Bsd.LyrUgTu);
            u7AVZt5(this.YjE2wtb2, this.wG8XtF, ((rhrXdfIwb) this.efpUr.get(0)).l844Z, ((rhrXdfIwb) this.efpUr.get(0)).ul9uLJUM, uj9Bsd.wZgCypW);
            uj9Bsd.rGxYDgGQl = true;
            uj9Bsd.qLct9R1Ik = j;
            uj9Bsd.rj2oTU = j2;
            return;
        }
        dAfRLw = dAfRLw2;
        LjzdkTaiR();
        int[] iArr2 = (int[]) dAfRLw.getValue();
        ArrayList arrayList9 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size4 = arrayList.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj2 = arrayList.get(i14);
            int i15 = i14 + 1;
            DataModel_yluye yluyeVar3 = (DataModel_yluye) obj2;
            ArrayList arrayList10 = arrayList;
            int intValue3 = ((Number) yluyeVar3.ADIKda).intValue();
            int intValue4 = ((Number) yluyeVar3.AAWjF6fH).intValue();
            int i16 = size4;
            rhrXdfIwb rhrxdfiwb2 = new rhrXdfIwb(intValue3, intValue4);
            rhrxdfiwb2.ezDzCv6 = rj2oTU(iArr2, intValue3, intValue4);
            rhrxdfiwb2.ul9uLJUM = rj2oTU(iArr2, intValue3, intValue4);
            rhrxdfiwb2.l844Z = rj2oTU(iArr2, intValue3, intValue4);
            rhrxdfiwb2.UgSSdblux = rj2oTU(iArr2, intValue3, intValue4);
            rhrxdfiwb2.HFMOOd6dn = rj2oTU(iArr2, intValue3, intValue4);
            if (intValue3 == intValue && intValue4 == intValue2) {
                rhrxdfiwb2.pCMOplmOO = rj2oTU(iArr2, intValue3, intValue4);
                rhrxdfiwb2.ADIKda = rj2oTU(iArr2, intValue3, intValue4);
            }
            arrayList9.add(rhrxdfiwb2);
            arrayList = arrayList10;
            size4 = i16;
            i14 = i15;
        }
        this.efpUr = arrayList9;
        this.wG8XtF = rj2oTU(iArr2, intValue, intValue2);
        this.YjE2wtb2 = rj2oTU(iArr2, intValue, intValue2);
        this.wDcZsq = rj2oTU(iArr2, intValue, intValue2);
        this.JDp16 = rj2oTU(iArr2, intValue, intValue2);
        this.rDKpR1 = rj2oTU(iArr2, intValue, intValue2);
        if (uj9Bsd.K9OlLG == intValue) {
        }
        HFMOOd6dn(uj9Bsd.LyrUgTu, uj9Bsd.wZgCypW);
        uj9Bsd.LyrUgTu = rj2oTU((int[]) dAfRLw.getValue(), intValue, intValue2);
        uj9Bsd.wZgCypW = rj2oTU((int[]) dAfRLw.getValue(), intValue, intValue2);
        uj9Bsd.K9OlLG = intValue;
        uj9Bsd.VqSO4Lt = intValue2;
        ul9uLJUM(i, true);
        ul9uLJUM(i2, false);
        List list6 = this.efpUr;
        GLRender_iAknp iaknp2 = this.whjgU;
        if (Ads_z) {
        }
    }

    public final boolean ETXmI() {
        return (((int[]) this.v1apS.getValue()) == null || this.UgSSdblux == null || this.HFMOOd6dn == null || this.pCMOplmOO == null || this.ADIKda == null || this.AAWjF6fH == null || this.QVd7WzeM == null || this.ETXmI == null || this.yzolvGg == null || this.LyrUgTu == null || this.wZgCypW == null || this.K9OlLG == null || this.VqSO4Lt == null || this.qLct9R1Ik == null) ? false : true;
    }

    public final void HFMOOd6dn(int... iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            if (i != 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(arrayList);
        if (VlVBNV4cW.length == 0) {
            return;
        }
        int length = VlVBNV4cW.length;
        this.f6rOkeW.getClass();
        GLES20.glDeleteTextures(length, VlVBNV4cW, 0);
    }

    public final DYhcSk K9OlLG(int i, int i2) {
        byte[] wZgCypW = wZgCypW(i);
        byte[] wZgCypW2 = wZgCypW(i2);
        float f = TimelineKeyframeEngine.ezDzCv6;
        if (wZgCypW == null || wZgCypW2 == null) {
            return new DYhcSk(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        }
        if (wZgCypW.length == 0 || wZgCypW.length != wZgCypW2.length) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        float[] fArr = new float[16];
        float[] fArr2 = new float[16];
        int length = wZgCypW.length;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = wZgCypW[i3] & 255;
            int i5 = wZgCypW2[i3] & 255;
            f2 += Math.abs(i4 - i5) / 255.0f;
            Timeline_vOY1MgJ.AAWjF6fH(i4, fArr);
            Timeline_vOY1MgJ.AAWjF6fH(i5, fArr2);
        }
        for (int i6 = 0; i6 < 16; i6++) {
            f += Math.abs(fArr[i6] - fArr2[i6]);
        }
        return new DYhcSk(f2 / wZgCypW.length, f / (wZgCypW.length * 2.0f));
    }

    public final void LjzdkTaiR() {
        for (rhrXdfIwb rhrxdfiwb : this.efpUr) {
            HFMOOd6dn(rhrxdfiwb.ezDzCv6, rhrxdfiwb.ul9uLJUM, rhrxdfiwb.l844Z, rhrxdfiwb.UgSSdblux, rhrxdfiwb.HFMOOd6dn, rhrxdfiwb.pCMOplmOO, rhrxdfiwb.ADIKda);
        }
        this.efpUr = iSrlW8ZYG.ADIKda;
        HFMOOd6dn(this.wG8XtF, this.YjE2wtb2, this.wDcZsq, this.JDp16, this.rDKpR1);
        this.wG8XtF = 0;
        this.YjE2wtb2 = 0;
        this.wDcZsq = 0;
        this.JDp16 = 0;
        this.rDKpR1 = 0;
    }

    public final GLRender_lbda5 LyrUgTu(String str) {
        Object qTFpCLH;
        try {
            qTFpCLH = new GLRender_lbda5(this, this.f6rOkeW.whjgU("\n        attribute vec2 aPos;\n        attribute vec2 aTex;\n        varying vec2 vTex;\n        varying vec2 vLayerUv;\n        void main() {\n            gl_Position = vec4(aPos * 2.0 - 1.0, 0.0, 1.0);\n            vTex = aTex;\n            vLayerUv = aPos;\n        }\n    ", ziIvO.nccOKIk2y(str)));
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        return (GLRender_lbda5) qTFpCLH;
    }

    public final boolean O6GpiiET(int i) {
        vga4y9f vga4y9fVar;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            this.f6rOkeW.getClass();
            if (GLES20.glGetError() == 0) {
                ByteBuffer byteBuffer = this.nccOKIk2y;
                byteBuffer.clear();
                int capacity = byteBuffer.capacity();
                for (int i2 = 0; i2 < capacity; i2++) {
                    byteBuffer.put(i2, (byte) 0);
                }
                iaknp.getClass();
                GLES20.glReadPixels(0, 0, i, i, 6408, 5121, byteBuffer);
                if (GLES20.glGetError() == 0) {
                    Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, i * i);
                    if ((rinpGNjq6 instanceof Collection) && ((Collection) rinpGNjq6).isEmpty()) {
                        return true;
                    }
                    Iterator it = rinpGNjq6.iterator();
                    do {
                        vga4y9fVar = (vga4y9f) it;
                        if (!vga4y9fVar.QVd7WzeM) {
                            return true;
                        }
                    } while ((byteBuffer.get((vga4y9fVar.nextInt() * 4) + 3) & 255) == 255);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean UgSSdblux(int i, int i2, int i3, int i4, float[] fArr) {
        int i5;
        int i6;
        fArr.getClass();
        AAWjF6fH();
        GLRender_lbda5 lbda5Var = this.ul9uLJUM;
        if (lbda5Var == null || i == 0 || i2 <= 0 || i3 <= 0) {
            return false;
        }
        int[] iArr = new int[1];
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glGetIntegerv(36006, iArr, 0);
        int[] iArr2 = new int[4];
        iaknp.getClass();
        GLES20.glGetIntegerv(2978, iArr2, 0);
        iaknp.getClass();
        boolean glIsEnabled = GLES20.glIsEnabled(3042);
        iaknp.getClass();
        boolean glIsEnabled2 = GLES20.glIsEnabled(3089);
        iaknp.getClass();
        boolean glIsEnabled3 = GLES20.glIsEnabled(2960);
        iaknp.getClass();
        boolean glIsEnabled4 = GLES20.glIsEnabled(2929);
        if (glIsEnabled) {
            iaknp.getClass();
            GLES20.glDisable(3042);
        }
        if (glIsEnabled2) {
            iaknp.getClass();
            GLES20.glDisable(3089);
        }
        if (glIsEnabled3) {
            iaknp.getClass();
            GLES20.glDisable(2960);
        }
        if (glIsEnabled4) {
            iaknp.getClass();
            GLES20.glDisable(2929);
        }
        iaknp.getClass();
        try {
            nccOKIk2y(i, i2, i3);
            i5 = 3042;
            try {
                GLES20.glUseProgram(lbda5Var.f6rOkeW);
                i6 = 3089;
                try {
                    GLES20.glUniformMatrix4fv(lbda5Var.f6rOkeW("uSTMatrix"), 1, false, fArr, 0);
                    iaknp.f6rOkeW(0);
                    GLES20.glBindTexture(36197, i4);
                    GLES20.glUniform1i(lbda5Var.f6rOkeW("uTexture"), 0);
                    rGxYDgGQl(lbda5Var);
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
                    return true;
                } catch (Throwable th) {
                    th = th;
                    GLRender_iAknp.ul9uLJUM(iaknp, iArr[0]);
                    GLES20.glViewport(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
                    if (glIsEnabled) {
                        GLES20.glEnable(i5);
                    }
                    if (glIsEnabled2) {
                        GLES20.glEnable(i6);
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
                i6 = 3089;
                GLRender_iAknp.ul9uLJUM(iaknp, iArr[0]);
                GLES20.glViewport(iArr2[0], iArr2[1], iArr2[2], iArr2[3]);
                if (glIsEnabled) {
                }
                if (glIsEnabled2) {
                }
                if (glIsEnabled3) {
                }
                if (glIsEnabled4) {
                }
                iaknp.f6rOkeW(0);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            i5 = 3042;
        }
    }

    public final int VqSO4Lt(Uj9Bsd uj9Bsd, int i, long j, int i2, long j2, int i3, float f, float f2, o4BJX o4bjx, int i4, boolean Ads_z) {
        String str;
        int[] iArr;
        GLRender_sjskmuBh sjskmubh;
        F0fK31xS f0fK31xS;
        GLRender_l5NPzw l5npzw;
        Uj9Bsd uj9Bsd2;
        long j3;
        int i5;
        int i6;
        long j4;
        int[] iArr2;
        int[] iArr3;
        char c;
        GLRender_iAknp iaknp;
        Uj9Bsd uj9Bsd3;
        uj9Bsd.getClass();
        if (i == 0 || i2 == 0 || i3 == 0 || j == j2) {
            return 0;
        }
        AAWjF6fH();
        if (!ETXmI() || this.rj2oTU == null || this.rGxYDgGQl == null || this.O6GpiiET == null) {
            return 0;
        }
        String str2 = j + "|" + j2 + "|" + i3 + "|" + f + "|" + f2 + "|" + o4bjx + "|" + i4 + "|" + Ads_z;
        if (uj9Bsd.O6GpiiET != 0 && EffectDef_kpF3wsvz.efpUr(uj9Bsd.v1apS, str2)) {
            return uj9Bsd.O6GpiiET;
        }
        DataModel_yluye QVd7WzeM = QVd7WzeM(uj9Bsd, i4);
        int intValue = ((Number) QVd7WzeM.ADIKda).intValue();
        int intValue2 = ((Number) QVd7WzeM.AAWjF6fH).intValue();
        F0fK31xS f0fK31xS2 = uj9Bsd.ETXmI;
        GLRender_dcbXGo dcbxgo = new GLRender_dcbXGo(this, i, i2, 1);
        if (Ads_z) {
            str = str2;
            iArr = null;
            sjskmubh = this;
            l5npzw = new GLRender_l5NPzw(this, uj9Bsd, i, i2, j, j2, i4, 1);
            f0fK31xS = f0fK31xS2;
            dcbxgo = dcbxgo;
            uj9Bsd2 = uj9Bsd;
            j3 = j;
            j4 = j2;
            i5 = intValue;
            i6 = intValue2;
        } else {
            str = str2;
            iArr = null;
            sjskmubh = this;
            f0fK31xS = f0fK31xS2;
            l5npzw = null;
            uj9Bsd2 = uj9Bsd;
            j3 = j;
            i5 = intValue;
            i6 = intValue2;
            j4 = j2;
        }
        if (f0fK31xS.f6rOkeW(j3, j4, dcbxgo, i5, i6, l5npzw) == YYByktSmx.AAWjF6fH) {
            return i3;
        }
        if (uj9Bsd2.O6GpiiET == 0) {
            uj9Bsd2.O6GpiiET = sjskmubh.rj2oTU(iArr, uj9Bsd2.f6rOkeW, uj9Bsd2.whjgU);
        }
        int[] iArr4 = new int[1];
        GLRender_iAknp iaknp2 = sjskmubh.whjgU;
        iaknp2.getClass();
        GLES20.glGetIntegerv(36006, iArr4, 0);
        int[] iArr5 = new int[4];
        iaknp2.getClass();
        GLES20.glGetIntegerv(2978, iArr5, 0);
        iaknp2.getClass();
        boolean glIsEnabled = GLES20.glIsEnabled(3042);
        iaknp2.getClass();
        boolean glIsEnabled2 = GLES20.glIsEnabled(3089);
        iaknp2.getClass();
        boolean glIsEnabled3 = GLES20.glIsEnabled(2960);
        iaknp2.getClass();
        boolean glIsEnabled4 = GLES20.glIsEnabled(2929);
        if (glIsEnabled) {
            iaknp2.getClass();
            GLES20.glDisable(3042);
        }
        if (glIsEnabled2) {
            iaknp2.getClass();
            GLES20.glDisable(3089);
        }
        if (glIsEnabled3) {
            iaknp2.getClass();
            GLES20.glDisable(2960);
        }
        if (glIsEnabled4) {
            iaknp2.getClass();
            GLES20.glDisable(2929);
        }
        iaknp2.getClass();
        try {
            Trace.beginSection("kf:interpFlow");
            uj9Bsd3 = uj9Bsd2;
            iArr2 = iArr4;
            c = 1;
            iaknp = iaknp2;
            iArr3 = iArr5;
        } catch (Throwable th) {
            th = th;
            iArr2 = iArr4;
            iArr3 = iArr5;
            c = 1;
            iaknp = iaknp2;
        }
        try {
            try {
                sjskmubh.ADIKda(uj9Bsd3, i, i2, j, j2, i4, Ads_z);
                Trace.endSection();
                Trace.beginSection("kf:sourceMb");
                try {
                    boolean ezDzCv6 = ezDzCv6(uj9Bsd, i3, f, f2, o4bjx);
                    GLRender_iAknp.ul9uLJUM(iaknp, iArr2[0]);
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
                    if (!ezDzCv6) {
                        return 0;
                    }
                    uj9Bsd.v1apS = str;
                    return uj9Bsd.O6GpiiET;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            th = th2;
            GLRender_iAknp.ul9uLJUM(iaknp, iArr2[0]);
            GLES20.glViewport(iArr3[0], iArr3[c], iArr3[2], iArr3[3]);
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
    }

    public final boolean efpUr(Uj9Bsd uj9Bsd, int i, int i2, float f) {
        GLRender_lbda5 lbda5Var = this.LyrUgTu;
        if (lbda5Var == null || uj9Bsd.LyrUgTu == 0 || uj9Bsd.wZgCypW == 0) {
            return false;
        }
        nccOKIk2y(uj9Bsd.UgSSdblux, uj9Bsd.f6rOkeW, uj9Bsd.whjgU);
        int i3 = lbda5Var.f6rOkeW;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glUseProgram(i3);
        f6rOkeW(lbda5Var, "uA", 0, i);
        f6rOkeW(lbda5Var, "uB", 1, i2);
        f6rOkeW(lbda5Var, "uFlowAB", 2, uj9Bsd.LyrUgTu);
        f6rOkeW(lbda5Var, "uFlowBA", 3, uj9Bsd.wZgCypW);
        iaknp.getClass();
        GLES20.glUniform2f(lbda5Var.f6rOkeW("uFlowTexel"), 1.0f / uj9Bsd.K9OlLG, 1.0f / uj9Bsd.VqSO4Lt);
        int f6rOkeW = lbda5Var.f6rOkeW("uF");
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW, f);
        int f6rOkeW2 = lbda5Var.f6rOkeW("uSigmaRes");
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW2, 1.0f);
        int f6rOkeW3 = lbda5Var.f6rOkeW("uSigmaPhoto");
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW3, 0.1f);
        rGxYDgGQl(lbda5Var);
        return true;
    }

    public final boolean ezDzCv6(Uj9Bsd uj9Bsd, int i, float f, float f2, o4BJX o4bjx) {
        GLRender_lbda5 lbda5Var;
        GLRender_lbda5 lbda5Var2;
        int i2;
        GLRender_iAknp iaknp;
        float f3 = o4bjx.whjgU;
        GLRender_lbda5 lbda5Var3 = this.rj2oTU;
        if (lbda5Var3 != null && (lbda5Var = this.rGxYDgGQl) != null && (lbda5Var2 = this.O6GpiiET) != null) {
            int i3 = uj9Bsd.wZgCypW;
            int i4 = uj9Bsd.whjgU;
            int i5 = uj9Bsd.f6rOkeW;
            if (i3 != 0 && (i2 = this.wDcZsq) != 0) {
                int i6 = uj9Bsd.K9OlLG;
                int i7 = uj9Bsd.VqSO4Lt;
                boolean Ads_z = f < 1.0f && uj9Bsd.rGxYDgGQl && uj9Bsd.LyrUgTu != 0;
                nccOKIk2y(i2, i6, i7);
                int Ads_i8 = lbda5Var3.f6rOkeW;
                GLRender_iAknp iaknp2 = this.whjgU;
                iaknp2.getClass();
                GLES20.glUseProgram(Ads_i8);
                f6rOkeW(lbda5Var3, "uFlowBA", 0, uj9Bsd.wZgCypW);
                f6rOkeW(lbda5Var3, "uFlowAB", 1, Ads_z ? uj9Bsd.LyrUgTu : uj9Bsd.wZgCypW);
                int f6rOkeW = lbda5Var3.f6rOkeW("uHasAB");
                float f4 = Ads_z ? 1.0f : TimelineKeyframeEngine.ezDzCv6;
                iaknp2.getClass();
                GLES20.glUniform1f(f6rOkeW, f4);
                int f6rOkeW2 = lbda5Var3.f6rOkeW("uF");
                iaknp2.getClass();
                GLES20.glUniform1f(f6rOkeW2, f);
                int f6rOkeW3 = lbda5Var3.f6rOkeW("uFlowTexel");
                float f5 = 1.0f / i6;
                float f6 = 1.0f / i7;
                iaknp2.getClass();
                GLES20.glUniform2f(f6rOkeW3, f5, f6);
                int f6rOkeW4 = lbda5Var3.f6rOkeW("uScale");
                iaknp2.getClass();
                GLES20.glUniform1f(f6rOkeW4, f2);
                iaknp2.getClass();
                GLES20.glUniform1f(lbda5Var3.f6rOkeW("uDead"), 1.5f * (1.0f - f3));
                iaknp2.getClass();
                GLES20.glUniform1f(lbda5Var3.f6rOkeW("uCap"), ((0.55f * f3) + 0.05f) * Math.max(i6, i7));
                rGxYDgGQl(lbda5Var3);
                int UI_i9 = this.wDcZsq;
                int i10 = 0;
                while (true) {
                    iaknp = iaknp2;
                    if (i10 >= 3) {
                        break;
                    }
                    float UI_f7 = lfEweIeJ[i10];
                    int i11 = i10;
                    int i12 = this.JDp16;
                    if (UI_i9 == i12) {
                        i12 = this.rDKpR1;
                    }
                    nccOKIk2y(i12, i6, i7);
                    int i13 = i12;
                    int i14 = lbda5Var.f6rOkeW;
                    iaknp.getClass();
                    GLES20.glUseProgram(i14);
                    f6rOkeW(lbda5Var, "uVel", 0, UI_i9);
                    int f6rOkeW5 = lbda5Var.f6rOkeW("uTexel");
                    iaknp.getClass();
                    GLES20.glUniform2f(f6rOkeW5, f5, f6);
                    int f6rOkeW6 = lbda5Var.f6rOkeW("uStride");
                    iaknp.getClass();
                    GLES20.glUniform1f(f6rOkeW6, UI_f7);
                    rGxYDgGQl(lbda5Var);
                    i10 = i11 + 1;
                    UI_i9 = i13;
                    iaknp2 = iaknp;
                }
                nccOKIk2y(uj9Bsd.O6GpiiET, i5, i4);
                int i15 = lbda5Var2.f6rOkeW;
                iaknp.getClass();
                GLES20.glUseProgram(i15);
                f6rOkeW(lbda5Var2, "uPic", 0, i);
                f6rOkeW(lbda5Var2, "uVel", 1, this.wDcZsq);
                f6rOkeW(lbda5Var2, "uVelMax", 2, UI_i9);
                iaknp.getClass();
                GLES20.glUniform2f(lbda5Var2.f6rOkeW("uTexel"), 1.0f / i5, 1.0f / i4);
                int f6rOkeW7 = lbda5Var2.f6rOkeW("uTaps");
                float Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(o4bjx.ezDzCv6, 1, 32);
                iaknp.getClass();
                GLES20.glUniform1f(f6rOkeW7, Nz1TwXGk);
                int f6rOkeW8 = lbda5Var2.f6rOkeW("uView");
                float f8 = o4bjx.ul9uLJUM ? 1.0f : TimelineKeyframeEngine.ezDzCv6;
                iaknp.getClass();
                GLES20.glUniform1f(f6rOkeW8, f8);
                rGxYDgGQl(lbda5Var2);
                return true;
            }
        }
        return false;
    }

    public final void f6rOkeW(GLRender_lbda5 lbda5Var, String str, int i, int i2) {
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.f6rOkeW(i);
        iaknp.getClass();
        GLES20.glBindTexture(3553, i2);
        int f6rOkeW = lbda5Var.f6rOkeW(str);
        iaknp.getClass();
        GLES20.glUniform1i(f6rOkeW, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v4 */
    public final int kYyJL6z(Uj9Bsd uj9Bsd, int i, long j, int i2, long j2, float f, pbcfT pbcft, int i3) {
        GLRender_sjskmuBh sjskmubh;
        Uj9Bsd uj9Bsd2;
        int[] iArr;
        F0fK31xS f0fK31xS;
        GLRender_l5NPzw l5npzw;
        long j3;
        int i4;
        int i5;
        long j4;
        char c;
        Uj9Bsd uj9Bsd3;
        long j5;
        long j6;
        boolean efpUr;
        GLRender_iAknp iaknp;
        int[] iArr2;
        uj9Bsd.getClass();
        pbcft.getClass();
        if (pbcft == pbcfT.NONE || i == 0 || i2 == 0) {
            return 0;
        }
        if (f <= TimelineKeyframeEngine.ezDzCv6) {
            return i;
        }
        if (f < 1.0f) {
            AAWjF6fH();
            pbcfT pbcft2 = pbcfT.OPTICAL_FLOW;
            GLRender_iAknp iaknp2 = 1;
            boolean Ads_z = pbcft == pbcft2 && ETXmI();
            if (!Ads_z) {
                pbcft2 = pbcfT.FRAME_BLEND;
            }
            pbcfT pbcft3 = pbcft2;
            DataModel_yluye QVd7WzeM = QVd7WzeM(uj9Bsd, i3);
            int intValue = ((Number) QVd7WzeM.ADIKda).intValue();
            int intValue2 = ((Number) QVd7WzeM.AAWjF6fH).intValue();
            F0fK31xS f0fK31xS2 = uj9Bsd.ETXmI;
            GLRender_dcbXGo dcbxgo = new GLRender_dcbXGo(this, i, i2, 0);
            if (Ads_z) {
                iArr = null;
                sjskmubh = this;
                uj9Bsd2 = uj9Bsd;
                l5npzw = new GLRender_l5NPzw(this, uj9Bsd, i, i2, j, j2, i3, 0);
                f0fK31xS = f0fK31xS2;
                dcbxgo = dcbxgo;
                j3 = j;
                j4 = j2;
                i4 = intValue;
                i5 = intValue2;
            } else {
                sjskmubh = this;
                uj9Bsd2 = uj9Bsd;
                iArr = null;
                f0fK31xS = f0fK31xS2;
                l5npzw = null;
                j3 = j;
                i4 = intValue;
                i5 = intValue2;
                j4 = j2;
            }
            if (f0fK31xS.f6rOkeW(j3, j4, dcbxgo, i4, i5, l5npzw) != YYByktSmx.AAWjF6fH) {
                int i6 = uj9Bsd2.UgSSdblux;
                if (i6 != 0 && uj9Bsd2.HFMOOd6dn == j && uj9Bsd2.pCMOplmOO == j2 && uj9Bsd2.ADIKda == f && uj9Bsd2.AAWjF6fH == pbcft3) {
                    if (uj9Bsd2.QVd7WzeM == (Ads_z ? i3 : 0)) {
                        return i6;
                    }
                }
                if (i6 == 0) {
                    uj9Bsd2.UgSSdblux = sjskmubh.rj2oTU(iArr, uj9Bsd2.f6rOkeW, uj9Bsd2.whjgU);
                }
                int[] iArr3 = new int[1];
                GLRender_iAknp iaknp3 = sjskmubh.whjgU;
                iaknp3.getClass();
                GLES20.glGetIntegerv(36006, iArr3, 0);
                int[] iArr4 = new int[4];
                iaknp3.getClass();
                GLES20.glGetIntegerv(2978, iArr4, 0);
                iaknp3.getClass();
                boolean glIsEnabled = GLES20.glIsEnabled(3042);
                iaknp3.getClass();
                boolean glIsEnabled2 = GLES20.glIsEnabled(3089);
                iaknp3.getClass();
                boolean glIsEnabled3 = GLES20.glIsEnabled(2960);
                iaknp3.getClass();
                boolean glIsEnabled4 = GLES20.glIsEnabled(2929);
                if (glIsEnabled) {
                    iaknp3.getClass();
                    GLES20.glDisable(3042);
                }
                if (glIsEnabled2) {
                    iaknp3.getClass();
                    GLES20.glDisable(3089);
                }
                if (glIsEnabled3) {
                    iaknp3.getClass();
                    GLES20.glDisable(2960);
                }
                if (glIsEnabled4) {
                    iaknp3.getClass();
                    GLES20.glDisable(2929);
                }
                iaknp3.getClass();
                try {
                    if (Ads_z) {
                        try {
                            Trace.beginSection("kf:interpFlow");
                            c = 1;
                            iaknp2 = iaknp3;
                            uj9Bsd3 = uj9Bsd2;
                            uj9Bsd2 = iArr4;
                            try {
                                ADIKda(uj9Bsd3, i, i2, j, j2, i3, true);
                                j5 = j2;
                                j6 = j;
                                Trace.endSection();
                                Trace.beginSection("kf:interpWarp");
                                try {
                                    efpUr = efpUr(uj9Bsd3, i, i2, f);
                                } finally {
                                }
                            } finally {
                            }
                        } catch (Throwable th) {
                            th = th;
                            uj9Bsd2 = iArr4;
                            c = 1;
                            iaknp2 = iaknp3;
                            GLRender_iAknp.ul9uLJUM(iaknp2, iArr3[0]);
                            GLES20.glViewport(uj9Bsd2[0], uj9Bsd2[c], uj9Bsd2[2], uj9Bsd2[3]);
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
                            iaknp2.f6rOkeW(0);
                            throw th;
                        }
                    } else {
                        j6 = j;
                        j5 = j2;
                        c = 1;
                        iaknp = iaknp3;
                        uj9Bsd3 = uj9Bsd2;
                        iArr2 = iArr4;
                        efpUr = sjskmubh.whjgU(uj9Bsd3, i, i2, f);
                    }
                    GLRender_iAknp.ul9uLJUM(iaknp, iArr3[0]);
                    GLES20.glViewport(iArr2[0], iArr2[c], iArr2[2], iArr2[3]);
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
                    if (!efpUr) {
                        return 0;
                    }
                    uj9Bsd3.HFMOOd6dn = j6;
                    uj9Bsd3.pCMOplmOO = j5;
                    uj9Bsd3.ADIKda = f;
                    uj9Bsd3.AAWjF6fH = pbcft3;
                    uj9Bsd3.QVd7WzeM = Ads_z ? i3 : 0;
                    return uj9Bsd3.UgSSdblux;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return i2;
    }

    public final void l844Z(Uj9Bsd uj9Bsd, int i, float[] fArr, long j) {
        int[] iArr = uj9Bsd.ezDzCv6;
        int i2 = uj9Bsd.whjgU;
        fArr.getClass();
        int i3 = uj9Bsd.f6rOkeW;
        if (i3 <= 0 || i2 <= 0) {
            return;
        }
        int whjgU = uj9Bsd.whjgU(j);
        if (whjgU >= 0) {
            uj9Bsd.l844Z = whjgU;
            return;
        }
        int i4 = uj9Bsd.l844Z == 0 ? 1 : 0;
        if (iArr[i4] == 0) {
            iArr[i4] = rj2oTU(null, i3, i2);
        }
        if (UgSSdblux(iArr[i4], uj9Bsd.f6rOkeW, uj9Bsd.whjgU, i, fArr)) {
            uj9Bsd.ul9uLJUM[i4] = j;
            uj9Bsd.l844Z = i4;
        }
    }

    public final void nccOKIk2y(int i, int i2, int i3) {
        if (this.LjzdkTaiR == 0) {
            int[] iArr = new int[1];
            this.f6rOkeW.getClass();
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.LjzdkTaiR = iArr[0];
        }
        int i4 = this.LjzdkTaiR;
        GLRender_iAknp iaknp = this.whjgU;
        GLRender_iAknp.ul9uLJUM(iaknp, i4);
        GLRender_iAknp.wZgCypW(iaknp, i);
        iaknp.getClass();
        GLES20.glViewport(0, 0, i2, i3);
    }

    public final void pCMOplmOO(ArrayList arrayList, ArrayList arrayList2, int i) {
        ArrayList arrayList3 = arrayList;
        boolean Ads_z = true;
        int size = this.efpUr.size() - 1;
        rhrXdfIwb rhrxdfiwb = (rhrXdfIwb) this.efpUr.get(size);
        GLRender_lbda5 lbda5Var = this.ADIKda;
        lbda5Var.getClass();
        int i2 = rhrxdfiwb.UgSSdblux;
        int i3 = rhrxdfiwb.f6rOkeW;
        int i4 = rhrxdfiwb.whjgU;
        nccOKIk2y(i2, i3, i4);
        int i5 = lbda5Var.f6rOkeW;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glUseProgram(i5);
        int i6 = 0;
        f6rOkeW(lbda5Var, "uSrc", 0, ((Number) arrayList3.get(size)).intValue());
        f6rOkeW(lbda5Var, "uDst", 1, ((Number) arrayList2.get(size)).intValue());
        String str = "uTexel";
        float f = 1.0f;
        iaknp.getClass();
        GLES20.glUniform2f(lbda5Var.f6rOkeW("uTexel"), 1.0f / i3, 1.0f / i4);
        rGxYDgGQl(lbda5Var);
        int i7 = rhrxdfiwb.UgSSdblux;
        float f2 = 1.0f;
        while (-1 < size) {
            rhrXdfIwb rhrxdfiwb2 = (rhrXdfIwb) this.efpUr.get(size);
            int Ads_i8 = size == 0 ? 2 : 4;
            float f3 = f;
            int UI_i9 = i6;
            while (UI_i9 < Ads_i8) {
                int i10 = rhrxdfiwb2.UgSSdblux;
                if (i7 == i10) {
                    i10 = rhrxdfiwb2.HFMOOd6dn;
                }
                int i11 = rhrxdfiwb2.whjgU;
                int i12 = rhrxdfiwb2.f6rOkeW;
                float f4 = f2;
                if (UI_i9 != 0) {
                    f2 = f3;
                }
                GLRender_iAknp iaknp2 = iaknp;
                GLRender_lbda5 lbda5Var2 = this.AAWjF6fH;
                lbda5Var2.getClass();
                nccOKIk2y(i10, i12, i11);
                int i13 = Ads_i8;
                int i14 = lbda5Var2.f6rOkeW;
                iaknp2.getClass();
                GLES20.glUseProgram(i14);
                f6rOkeW(lbda5Var2, "uSrc", 0, ((Number) arrayList3.get(size)).intValue());
                f6rOkeW(lbda5Var2, "uDst", 1, ((Number) arrayList2.get(size)).intValue());
                f6rOkeW(lbda5Var2, "uFlow", 2, i7);
                int f6rOkeW = lbda5Var2.f6rOkeW(str);
                float f5 = f3 / i12;
                String str2 = str;
                float f6 = f3 / i11;
                iaknp2.getClass();
                GLES20.glUniform2f(f6rOkeW, f5, f6);
                int f6rOkeW2 = lbda5Var2.f6rOkeW("uFlowScale");
                iaknp2.getClass();
                GLES20.glUniform1f(f6rOkeW2, f2);
                int f6rOkeW3 = lbda5Var2.f6rOkeW("uLambda");
                iaknp2.getClass();
                GLES20.glUniform1f(f6rOkeW3, 1.0E-4f);
                int f6rOkeW4 = lbda5Var2.f6rOkeW("uMaxStep");
                iaknp2.getClass();
                GLES20.glUniform1f(f6rOkeW4, 2.0f);
                rGxYDgGQl(lbda5Var2);
                if (size == 0 && UI_i9 == i13 - 1) {
                    i7 = i;
                } else {
                    i7 = rhrxdfiwb2.UgSSdblux;
                    if (i10 == i7) {
                        i7 = rhrxdfiwb2.HFMOOd6dn;
                    }
                }
                GLRender_lbda5 lbda5Var3 = this.QVd7WzeM;
                lbda5Var3.getClass();
                nccOKIk2y(i7, i12, i11);
                int i15 = lbda5Var3.f6rOkeW;
                iaknp2.getClass();
                GLES20.glUseProgram(i15);
                f6rOkeW(lbda5Var3, "uSrc", 0, ((Number) arrayList.get(size)).intValue());
                f6rOkeW(lbda5Var3, "uDst", 1, ((Number) arrayList2.get(size)).intValue());
                f6rOkeW(lbda5Var3, "uFlow", 2, i10);
                int f6rOkeW5 = lbda5Var3.f6rOkeW(str2);
                iaknp2.getClass();
                GLES20.glUniform2f(f6rOkeW5, f5, f6);
                rGxYDgGQl(lbda5Var3);
                UI_i9++;
                str = str2;
                arrayList3 = arrayList;
                Ads_z = true;
                f2 = f4;
                iaknp = iaknp2;
                Ads_i8 = i13;
            }
            f2 = 2.0f;
            size--;
            arrayList3 = arrayList3;
            Ads_z = Ads_z;
            f = f3;
            i6 = 0;
        }
    }

    public final int qLct9R1Ik(int i, int i2) {
        GLRender_eiF65DCY eif65dcy;
        do {
            eif65dcy = this.f6rOkeW;
            eif65dcy.getClass();
        } while (GLES20.glGetError() != 0);
        int rj2oTU = rj2oTU(null, i, i2);
        eif65dcy.getClass();
        if (GLES20.glGetError() == 0) {
            return rj2oTU;
        }
        HFMOOd6dn(rj2oTU);
        return 0;
    }

    public final void rGxYDgGQl(GLRender_lbda5 lbda5Var) {
        int i = lbda5Var.whjgU;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i);
        int i2 = lbda5Var.ezDzCv6;
        iaknp.getClass();
        GLES20.glEnableVertexAttribArray(i2);
        int i3 = lbda5Var.whjgU;
        GLRender_iAknp.ezDzCv6(iaknp, i3, GLRender_yePm35I.f6rOkeW);
        GLRender_iAknp.ezDzCv6(iaknp, i2, GLRender_yePm35I.whjgU);
        iaknp.getClass();
        GLES20.glDrawArrays(5, 0, 4);
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(i3);
        iaknp.getClass();
        GLES20.glDisableVertexAttribArray(i2);
    }

    public final int rj2oTU(int[] iArr, int i, int i2) {
        return EffectDef_uz.K9OlLG(this.f6rOkeW, i, i2, iArr != null ? iArr[0] : 6408, iArr != null ? iArr[1] : 5121);
    }

    public final void u7AVZt5(int i, int i2, int i3, int i4, int i5) {
        int i6 = i3;
        rhrXdfIwb rhrxdfiwb = (rhrXdfIwb) this.efpUr.get(0);
        GLRender_lbda5 lbda5Var = this.ETXmI;
        lbda5Var.getClass();
        int i7 = rhrxdfiwb.UgSSdblux;
        int Ads_i8 = rhrxdfiwb.f6rOkeW;
        int UI_i9 = rhrxdfiwb.whjgU;
        nccOKIk2y(i7, Ads_i8, UI_i9);
        int i10 = lbda5Var.f6rOkeW;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glUseProgram(i10);
        f6rOkeW(lbda5Var, "uFlow", 0, i);
        f6rOkeW(lbda5Var, "uOther", 1, i2);
        int f6rOkeW = lbda5Var.f6rOkeW("uTexel");
        float f = 1.0f / Ads_i8;
        float f2 = 1.0f / UI_i9;
        iaknp.getClass();
        GLES20.glUniform2f(f6rOkeW, f, f2);
        int f6rOkeW2 = lbda5Var.f6rOkeW("uTol");
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW2, 0.75f);
        rGxYDgGQl(lbda5Var);
        int i11 = rhrxdfiwb.UgSSdblux;
        int i12 = 0;
        while (i12 < 5) {
            float f3 = j8bBm6Bc[i12];
            int i13 = rhrxdfiwb.UgSSdblux;
            if (i11 == i13) {
                i13 = rhrxdfiwb.HFMOOd6dn;
            }
            GLRender_lbda5 lbda5Var2 = this.yzolvGg;
            lbda5Var2.getClass();
            nccOKIk2y(i13, Ads_i8, UI_i9);
            GLRender_iAknp iaknp2 = iaknp;
            int i14 = lbda5Var2.f6rOkeW;
            iaknp2.getClass();
            GLES20.glUseProgram(i14);
            f6rOkeW(lbda5Var2, "uFlow", 0, i11);
            f6rOkeW(lbda5Var2, "uLuma", 1, i6);
            int f6rOkeW3 = lbda5Var2.f6rOkeW("uTexel");
            iaknp2.getClass();
            GLES20.glUniform2f(f6rOkeW3, f, f2);
            int f6rOkeW4 = lbda5Var2.f6rOkeW("uStride");
            iaknp2.getClass();
            GLES20.glUniform1f(f6rOkeW4, f3);
            int f6rOkeW5 = lbda5Var2.f6rOkeW("uSigma");
            iaknp2.getClass();
            GLES20.glUniform1f(f6rOkeW5, 0.1f);
            rGxYDgGQl(lbda5Var2);
            i12++;
            i11 = i13;
            iaknp = iaknp2;
        }
        GLRender_iAknp iaknp3 = iaknp;
        GLRender_lbda5 lbda5Var3 = this.VqSO4Lt;
        lbda5Var3.getClass();
        nccOKIk2y(rhrxdfiwb.ADIKda, Ads_i8, UI_i9);
        int i15 = lbda5Var3.f6rOkeW;
        iaknp3.getClass();
        GLES20.glUseProgram(i15);
        f6rOkeW(lbda5Var3, "uSrc", 0, i6);
        f6rOkeW(lbda5Var3, "uDst", 1, i4);
        f6rOkeW(lbda5Var3, "uFlow", 2, i11);
        GLES20.glUniform2f(lbda5Var3.f6rOkeW("uTexel"), f, f2);
        rGxYDgGQl(lbda5Var3);
        int i16 = rhrxdfiwb.UgSSdblux;
        if (i11 == i16) {
            i16 = rhrxdfiwb.HFMOOd6dn;
        }
        int i17 = i11;
        int i18 = 0;
        while (i18 < 10) {
            int i19 = rhrxdfiwb.pCMOplmOO;
            int i20 = i16;
            if (i17 == i19) {
                i19 = i20;
            }
            GLRender_lbda5 lbda5Var4 = this.qLct9R1Ik;
            lbda5Var4.getClass();
            nccOKIk2y(i19, Ads_i8, UI_i9);
            GLES20.glUseProgram(lbda5Var4.f6rOkeW);
            f6rOkeW(lbda5Var4, "uSrc", 0, i6);
            f6rOkeW(lbda5Var4, "uPrep", 1, rhrxdfiwb.ADIKda);
            f6rOkeW(lbda5Var4, "uFlow", 2, i17);
            f6rOkeW(lbda5Var4, "uFlow0", 3, i11);
            GLES20.glUniform2f(lbda5Var4.f6rOkeW("uTexel"), f, f2);
            GLES20.glUniform1f(lbda5Var4.f6rOkeW("uAlpha"), 0.01f);
            GLES20.glUniform1f(lbda5Var4.f6rOkeW("uSigma"), 0.05f);
            GLES20.glUniform1f(lbda5Var4.f6rOkeW("uEps"), 0.01f);
            rGxYDgGQl(lbda5Var4);
            i18++;
            i6 = i3;
            i16 = i20;
            i17 = i19;
            rhrxdfiwb = rhrxdfiwb;
        }
        GLRender_lbda5 lbda5Var5 = this.K9OlLG;
        lbda5Var5.getClass();
        nccOKIk2y(i5, Ads_i8, UI_i9);
        int DataModel_i21 = lbda5Var5.f6rOkeW;
        iaknp3.getClass();
        GLES20.glUseProgram(DataModel_i21);
        f6rOkeW(lbda5Var5, "uFlow", 0, i17);
        int f6rOkeW6 = lbda5Var5.f6rOkeW("uTexel");
        iaknp3.getClass();
        GLES20.glUniform2f(f6rOkeW6, f, f2);
        rGxYDgGQl(lbda5Var5);
    }

    public final void ul9uLJUM(int i, boolean Ads_z) {
        rhrXdfIwb rhrxdfiwb = (rhrXdfIwb) this.efpUr.get(0);
        int i2 = Ads_z ? rhrxdfiwb.ul9uLJUM : rhrxdfiwb.l844Z;
        GLRender_lbda5 lbda5Var = this.UgSSdblux;
        lbda5Var.getClass();
        int i3 = rhrxdfiwb.ezDzCv6;
        int i4 = rhrxdfiwb.whjgU;
        int i5 = rhrxdfiwb.f6rOkeW;
        nccOKIk2y(i3, i5, i4);
        int i6 = lbda5Var.f6rOkeW;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glUseProgram(i6);
        f6rOkeW(lbda5Var, "uTexture", 0, i);
        iaknp.getClass();
        GLES20.glUniform2f(lbda5Var.f6rOkeW("uOff"), 0.25f / i5, 0.25f / i4);
        rGxYDgGQl(lbda5Var);
        yzolvGg(rhrxdfiwb.ezDzCv6, i2, rhrxdfiwb);
        int size = this.efpUr.size();
        for (int i7 = 1; i7 < size; i7++) {
            rhrXdfIwb rhrxdfiwb2 = (rhrXdfIwb) this.efpUr.get(i7 - 1);
            rhrXdfIwb rhrxdfiwb3 = (rhrXdfIwb) this.efpUr.get(i7);
            GLRender_lbda5 lbda5Var2 = this.HFMOOd6dn;
            lbda5Var2.getClass();
            nccOKIk2y(rhrxdfiwb3.ezDzCv6, rhrxdfiwb3.f6rOkeW, rhrxdfiwb3.whjgU);
            int Ads_i8 = lbda5Var2.f6rOkeW;
            iaknp.getClass();
            GLES20.glUseProgram(Ads_i8);
            f6rOkeW(lbda5Var2, "uTexture", 0, Ads_z ? rhrxdfiwb2.ul9uLJUM : rhrxdfiwb2.l844Z);
            iaknp.getClass();
            GLES20.glUniform2f(lbda5Var2.f6rOkeW("uOff"), 1.0f / rhrxdfiwb2.f6rOkeW, 1.0f / rhrxdfiwb2.whjgU);
            rGxYDgGQl(lbda5Var2);
            yzolvGg(rhrxdfiwb3.ezDzCv6, Ads_z ? rhrxdfiwb3.ul9uLJUM : rhrxdfiwb3.l844Z, rhrxdfiwb3);
        }
    }

    public final void v1apS(Uj9Bsd uj9Bsd) {
        uj9Bsd.getClass();
        int[] iArr = uj9Bsd.ezDzCv6;
        HFMOOd6dn(iArr[0], iArr[1], uj9Bsd.UgSSdblux, uj9Bsd.LyrUgTu, uj9Bsd.wZgCypW, uj9Bsd.O6GpiiET);
        iArr[0] = 0;
        iArr[1] = 0;
        long[] jArr = uj9Bsd.ul9uLJUM;
        jArr[0] = -1;
        jArr[1] = -1;
        uj9Bsd.l844Z = -1;
        uj9Bsd.UgSSdblux = 0;
        uj9Bsd.LyrUgTu = 0;
        uj9Bsd.wZgCypW = 0;
        uj9Bsd.O6GpiiET = 0;
        uj9Bsd.v1apS = null;
        uj9Bsd.rGxYDgGQl = false;
        uj9Bsd.qLct9R1Ik = -1L;
        uj9Bsd.rj2oTU = -1L;
        uj9Bsd.HFMOOd6dn = -1L;
        uj9Bsd.pCMOplmOO = -1L;
        uj9Bsd.AAWjF6fH = null;
        uj9Bsd.QVd7WzeM = 0;
        F0fK31xS f0fK31xS = uj9Bsd.ETXmI;
        f0fK31xS.f6rOkeW = -1L;
        f0fK31xS.whjgU = -1L;
        f0fK31xS.ezDzCv6 = null;
        f0fK31xS.HFMOOd6dn = null;
        f0fK31xS.l844Z = 0;
        f0fK31xS.UgSSdblux = 0;
        uj9Bsd.yzolvGg = new UsGILS(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
    }

    public final byte[] wZgCypW(int i) {
        GLRender_lbda5 lbda5Var;
        float f;
        float f2;
        GLRender_lbda5 lbda5Var2 = this.UgSSdblux;
        if (lbda5Var2 != null && (lbda5Var = this.HFMOOd6dn) != null) {
            int[] iArr = this.kYyJL6z;
            int length = iArr.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = iArr[i2];
                GLRender_lbda5 lbda5Var3 = i2 == 0 ? lbda5Var2 : lbda5Var;
                int[] iArr2 = this.u7AVZt5;
                if (iArr2[i2] == 0) {
                    int i4 = iArr[i2];
                    iArr2[i2] = rj2oTU(null, i4, i4);
                }
                nccOKIk2y(iArr2[i2], i3, i3);
                int i5 = lbda5Var3.f6rOkeW;
                GLRender_iAknp iaknp = this.whjgU;
                iaknp.getClass();
                GLES20.glUseProgram(i5);
                f6rOkeW(lbda5Var3, "uTexture", 0, i2 == 0 ? i : iArr2[i2 - 1]);
                if (i2 == 0) {
                    f2 = 0.25f;
                    f = i3;
                } else {
                    f = iArr[i2 - 1];
                    f2 = 1.0f;
                }
                float f3 = f2 / f;
                int f6rOkeW = lbda5Var3.f6rOkeW("uOff");
                iaknp.getClass();
                GLES20.glUniform2f(f6rOkeW, f3, f3);
                rGxYDgGQl(lbda5Var3);
                i2++;
            }
            if (O6GpiiET(8)) {
                byte[] bArr = new byte[64];
                for (int i6 = 0; i6 < 64; i6++) {
                    bArr[i6] = this.nccOKIk2y.get(i6 * 4);
                }
                return bArr;
            }
        }
        return null;
    }

    public final boolean whjgU(Uj9Bsd uj9Bsd, int i, int i2, float f) {
        GLRender_lbda5 lbda5Var = this.l844Z;
        if (lbda5Var == null) {
            return false;
        }
        nccOKIk2y(uj9Bsd.UgSSdblux, uj9Bsd.f6rOkeW, uj9Bsd.whjgU);
        int i3 = lbda5Var.f6rOkeW;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glUseProgram(i3);
        f6rOkeW(lbda5Var, "uA", 0, i);
        f6rOkeW(lbda5Var, "uB", 1, i2);
        int f6rOkeW = lbda5Var.f6rOkeW("uF");
        iaknp.getClass();
        GLES20.glUniform1f(f6rOkeW, f);
        rGxYDgGQl(lbda5Var);
        return true;
    }

    public final void yzolvGg(int i, int i2, rhrXdfIwb rhrxdfiwb) {
        GLRender_lbda5 lbda5Var = this.pCMOplmOO;
        lbda5Var.getClass();
        int i3 = rhrxdfiwb.f6rOkeW;
        int i4 = rhrxdfiwb.whjgU;
        nccOKIk2y(i2, i3, i4);
        int i5 = lbda5Var.f6rOkeW;
        GLRender_iAknp iaknp = this.whjgU;
        iaknp.getClass();
        GLES20.glUseProgram(i5);
        f6rOkeW(lbda5Var, "uTexture", 0, i);
        iaknp.getClass();
        GLES20.glUniform2f(lbda5Var.f6rOkeW("uTexel"), 1.0f / i3, 1.0f / i4);
        rGxYDgGQl(lbda5Var);
    }
}
