package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class o7Mog {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8(new ObpsH("pulse_size", "Pulse Size", "Gerak", oq9Xze3p.w1oFEcp8(new uPO8W("frequency", "Frequency", 1.0f, TimelineKeyframeEngine.ezDzCv6, 20.0f, 1000.0f, null, null, null, 3, false, null, false, null, null, 32192), new uPO8W("grow", "Grow", 0.15f, TimelineKeyframeEngine.ezDzCv6, 3.0f, 1000.0f, null, null, null, 1, false, null, false, null, null, 32192), new uPO8W("shrink", "Shrink", 0.15f, TimelineKeyframeEngine.ezDzCv6, 0.99f, 1000.0f, null, null, null, 1, false, null, false, null, null, 32192), new uPO8W("phase", "Phase", TimelineKeyframeEngine.ezDzCv6, -360.0f, 360.0f, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, false, null, false, null, null, 32736), Graphics_eUIIUBuip.rj2oTU("wave", "Wave", oq9Xze3p.w1oFEcp8("Sine", "Triangle"), 0, null, 24)), Timeline_xc1.LjzdkTaiR(new Rq51cP("\n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n        uniform sampler2D uTexture;\n        uniform vec2 uTexelSize;\n        uniform vec4 uLayerRect;\n        varying vec2 vTex;\n    \n        vec4 sampleOrNothing(sampler2D tex, vec2 uv) {\n            if (uv.x < 0.0 || uv.x > 1.0 || uv.y < 0.0 || uv.y > 1.0) return vec4(0.0);\n            return texture2D(tex, uv);\n        }\n    \n        uniform sampler2D uWideSource;\n        uniform float uWideCopy;\n        uniform vec4 uWideFit;        // (kx, PoseTrack_ky, ox, oy): layer (s, t) -> copy (s*kx+ox, t*PoseTrack_ky+oy)\n        uniform mat3 uLayerToLocal;   // target uv -> (s*w, t*w, w) in the LAYER's space\n        uniform mat3 uPreMotion;      // layer point -> the layer point drawn there by the passes above\n        uniform float uPreMotionOn;\n        uniform float uFoldFade;      // 1 - opacity Ads_of the Transforms folded into uPreMotion\n\n        vec4 sampleLayer(vec2 uv) {\n            if (uWideCopy < 0.5) return sampleOrNothing(uTexture, uv);\n            vec3 q = uLayerToLocal * vec3(uv, 1.0);\n            // At or past the horizon Ads_of a tilted plane there Net_is Ads_no layer point (a degenerate\n            // matrix never reaches here: the renderer draws Ads_no copy for a layer it cannot lay\n            // flat).\n            if (q.Ads_z < 1e-4) return vec4(0.0);\n            vec2 p = q.xy / q.Ads_z;\n            if (uPreMotionOn > 0.5) {\n                vec3 m = uPreMotion * vec3(p, 1.0);\n                if (m.Ads_z <= 0.0) return vec4(0.0);\n                p = m.xy / m.Ads_z;\n            }\n            vec4 fit = uWideFit.x > 0.0 ? uWideFit : vec4(1.0, 1.0, 0.0, 0.0);\n            // t runs DOWN the layer, the texture's v runs Ads_up.\n            vec2 c = vec2(p.x * fit.x + fit.Ads_z, 1.0 - (p.y * fit.y + fit.w));\n            if (c.x < 0.0 || c.x > 1.0 || c.y < 0.0 || c.y > 1.0) return vec4(0.0);\n            return texture2D(uWideSource, c) * (1.0 - uFoldFade);\n        }\n    \n            uniform float uTime,uFrequency,uGrow,uShrink,uPhase,uWave;\n            void main() {\n                float phase = fract(max(uTime, 0.0) * uFrequency + uPhase / 360.0);\n                float wave = uWave > 0.5 ? 1.0 - 4.0 * abs(phase - 0.5) : sin(6.2831853 * phase);\n                float scale = max(0.01, 1.0 + wave * (wave >= 0.0 ? uGrow : uShrink));\n                vec2 pivot = (uLayerRect.xy + uLayerRect.zw) * 0.5;\n                gl_FragColor = sampleLayer(pivot + (vTex - pivot) / scale);\n            }\n        ", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, null, null, 0.22f, new wJmQWKH(32, 1000, true, Float.valueOf(1.0f), new nPYtsYGf(1)), null, null, null, null, null, null, null, null, null, null, 0, null, null, null, 134216416), new ObpsH("stretch_axis", "Stretch Axis", "Gerak", oq9Xze3p.w1oFEcp8(new uPO8W("scale", "Scale", 1.0f, 0.01f, 5.0f, 1000.0f, null, null, null, 1, false, null, false, null, null, 32192), new uPO8W("angle", "Angle", TimelineKeyframeEngine.ezDzCv6, -360.0f, 360.0f, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, false, null, false, null, null, 32736)), Timeline_xc1.LjzdkTaiR(new Rq51cP("\n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n        uniform sampler2D uTexture;\n        uniform vec2 uTexelSize;\n        uniform vec4 uLayerRect;\n        varying vec2 vTex;\n    \n        vec4 sampleOrNothing(sampler2D tex, vec2 uv) {\n            if (uv.x < 0.0 || uv.x > 1.0 || uv.y < 0.0 || uv.y > 1.0) return vec4(0.0);\n            return texture2D(tex, uv);\n        }\n    \n        uniform sampler2D uWideSource;\n        uniform float uWideCopy;\n        uniform vec4 uWideFit;        // (kx, PoseTrack_ky, ox, oy): layer (s, t) -> copy (s*kx+ox, t*PoseTrack_ky+oy)\n        uniform mat3 uLayerToLocal;   // target uv -> (s*w, t*w, w) in the LAYER's space\n        uniform mat3 uPreMotion;      // layer point -> the layer point drawn there by the passes above\n        uniform float uPreMotionOn;\n        uniform float uFoldFade;      // 1 - opacity Ads_of the Transforms folded into uPreMotion\n\n        vec4 sampleLayer(vec2 uv) {\n            if (uWideCopy < 0.5) return sampleOrNothing(uTexture, uv);\n            vec3 q = uLayerToLocal * vec3(uv, 1.0);\n            // At or past the horizon Ads_of a tilted plane there Net_is Ads_no layer point (a degenerate\n            // matrix never reaches here: the renderer draws Ads_no copy for a layer it cannot lay\n            // flat).\n            if (q.Ads_z < 1e-4) return vec4(0.0);\n            vec2 p = q.xy / q.Ads_z;\n            if (uPreMotionOn > 0.5) {\n                vec3 m = uPreMotion * vec3(p, 1.0);\n                if (m.Ads_z <= 0.0) return vec4(0.0);\n                p = m.xy / m.Ads_z;\n            }\n            vec4 fit = uWideFit.x > 0.0 ? uWideFit : vec4(1.0, 1.0, 0.0, 0.0);\n            // t runs DOWN the layer, the texture's v runs Ads_up.\n            vec2 c = vec2(p.x * fit.x + fit.Ads_z, 1.0 - (p.y * fit.y + fit.w));\n            if (c.x < 0.0 || c.x > 1.0 || c.y < 0.0 || c.y > 1.0) return vec4(0.0);\n            return texture2D(uWideSource, c) * (1.0 - uFoldFade);\n        }\n    \n            uniform float uScale,uAngle;\n            void main() {\n                float aspect = uTexelSize.y / uTexelSize.x;\n                vec2 pivot = (uLayerRect.xy + uLayerRect.zw) * 0.5;\n                vec2 p = (vTex - pivot) * vec2(aspect, 1.0);\n                vec2 axis = vec2(cos(radians(uAngle)), -sin(radians(uAngle)));\n                p += axis * dot(p, axis) * (1.0 / max(uScale, 0.01) - 1.0);\n                gl_FragColor = sampleLayer(pivot + p / vec2(aspect, 1.0));\n            }\n        ", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("scale", Float.valueOf(1.7f)), new DataModel_yluye("angle", Float.valueOf(35.0f))), null, 0.25f, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, 134217376));

    public static List f6rOkeW() {
        return f6rOkeW;
    }

    public static float whjgU(float f, Map map) {
        map.getClass();
        if (f < TimelineKeyframeEngine.ezDzCv6) {
            f = 0.0f;
        }
        Float f2 = (Float) map.get("frequency");
        float floatValue = f * (f2 != null ? f2.floatValue() : 1.0f);
        Float f3 = (Float) map.get("phase");
        float floatValue2 = ((f3 != null ? f3.floatValue() : 0.0f) / 360.0f) + floatValue;
        float floor = floatValue2 - ((float) Math.floor(floatValue2));
        Float f4 = (Float) map.get("wave");
        float abs = (f4 != null ? f4.floatValue() : 0.0f) > 0.5f ? 1.0f - (Math.abs(floor - 0.5f) * 4.0f) : (float) Math.sin(floor * 6.2831855f);
        float f5 = 0.15f;
        if (abs >= TimelineKeyframeEngine.ezDzCv6) {
            Float f6 = (Float) map.get("grow");
            if (f6 != null) {
                f5 = f6.floatValue();
            }
        } else {
            Float UI_f7 = (Float) map.get("shrink");
            if (UI_f7 != null) {
                f5 = UI_f7.floatValue();
            }
        }
        float f8 = (abs * f5) + 1.0f;
        if (f8 < 0.01f) {
            return 0.01f;
        }
        return f8;
    }
}
