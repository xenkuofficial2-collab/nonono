package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class qcFZR {
    public static final ObpsH f6rOkeW;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new uPO8W("speed", "Speed", 90.0f, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, "Spin", null, 0, false, null, false, null, null, 32608), new uPO8W("startAngle", "Start Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, "Spin", null, 0, false, null, true, null, null, 28512), new uPO8W("easeIn", "Ease In", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10.0f, 100.0f, null, "Spin", null, 2, false, null, false, null, null, 32064), new uPO8W("steps", "Steps", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 360.0f, TimelineKeyframeEngine.ezDzCv6, null, "Ticks", null, 0, true, null, false, null, null, 31584), new uPO8W("tickSmooth", "Tick Smoothness", 0.15f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Ticks", null, 0, false, null, false, null, null, 32576), new uPO8W("pivotX", "Pivot X", 0.5f, -1.0f, 2.0f, 100.0f, null, "Pivot", null, 0, false, null, false, null, null, 32576), new uPO8W("pivotY", "Pivot Y", 0.5f, -1.0f, 2.0f, 100.0f, null, "Pivot", null, 0, false, null, false, null, null, 32576));
        Map VIhQS3 = P70L5.VIhQS3(new DataModel_yluye("speed", Float.valueOf(TimelineKeyframeEngine.ezDzCv6)), new DataModel_yluye("startAngle", Float.valueOf(25.0f)));
        wJmQWKH wjmqwkh = new wJmQWKH(24, 1600, new nPYtsYGf(4), 8);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("slow_turn", "Slow Turn", v9PYFr2V.rj2oTU("speed", 45.0f));
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("record_spin", "Record Spin", v9PYFr2V.rj2oTU("speed", 200.0f));
        uhcXuDzt0 uhcxudzt03 = new uhcXuDzt0("clock_tick", "Clock Tick", P70L5.VIhQS3(new DataModel_yluye("speed", Float.valueOf(6.0f)), new DataModel_yluye("steps", Float.valueOf(60.0f)), new DataModel_yluye("tickSmooth", Float.valueOf(0.1f))));
        DataModel_yluye yluyeVar = new DataModel_yluye("speed", Float.valueOf(720.0f));
        Float valueOf = Float.valueOf(2.0f);
        f6rOkeW = new ObpsH("spin", "Spin", "Gerak", w1oFEcp8, Timeline_xc1.LjzdkTaiR(new Rq51cP("\n                \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n                uniform sampler2D uTexture;\n                uniform vec2 uTexelSize;     // 1/w, 1/h\n                uniform vec4 uLayerRect;     // the layer's box, in 0..1 target space\n                uniform float uTime;         // seconds since the layer's in point\n                uniform float uSpeed;        // degrees per second; the sign Net_is the direction\n                uniform float uStartAngle;   // degrees at the in point\n                uniform float uEaseIn;       // seconds to reach full speed\n                uniform float uSteps;        // 0 = smooth; N = ticks per turn\n                uniform float uTickSmooth;   // fraction Ads_of each tick spent moving\n                uniform float uPivotX;       // across the layer's box\n                uniform float uPivotY;       // DOWN the layer's box (0 = its top edge)\n                varying vec2 vTex;\n\n                \n        vec2 unrotate(vec2 p, float deg, float aspect) {\n            p.x *= aspect;\n            float a = -radians(deg);\n            float c = cos(a);\n            float s = sin(a);\n            p = mat2(c, -s, s, c) * p;\n            p.x /= aspect;\n            return p;\n        }\n    \n                \n        vec4 sampleOrNothing(sampler2D tex, vec2 uv) {\n            if (uv.x < 0.0 || uv.x > 1.0 || uv.y < 0.0 || uv.y > 1.0) return vec4(0.0);\n            return texture2D(tex, uv);\n        }\n    \n                \n        uniform sampler2D uWideSource;\n        uniform float uWideCopy;\n        uniform vec4 uWideFit;        // (kx, PoseTrack_ky, ox, oy): layer (s, t) -> copy (s*kx+ox, t*PoseTrack_ky+oy)\n        uniform mat3 uLayerToLocal;   // target uv -> (s*w, t*w, w) in the LAYER's space\n        uniform mat3 uPreMotion;      // layer point -> the layer point drawn there by the passes above\n        uniform float uPreMotionOn;\n        uniform float uFoldFade;      // 1 - opacity Ads_of the Transforms folded into uPreMotion\n\n        vec4 sampleLayer(vec2 uv) {\n            if (uWideCopy < 0.5) return sampleOrNothing(uTexture, uv);\n            vec3 q = uLayerToLocal * vec3(uv, 1.0);\n            // At or past the horizon Ads_of a tilted plane there Net_is Ads_no layer point (a degenerate\n            // matrix never reaches here: the renderer draws Ads_no copy for a layer it cannot lay\n            // flat).\n            if (q.Ads_z < 1e-4) return vec4(0.0);\n            vec2 p = q.xy / q.Ads_z;\n            if (uPreMotionOn > 0.5) {\n                vec3 m = uPreMotion * vec3(p, 1.0);\n                if (m.Ads_z <= 0.0) return vec4(0.0);\n                p = m.xy / m.Ads_z;\n            }\n            vec4 fit = uWideFit.x > 0.0 ? uWideFit : vec4(1.0, 1.0, 0.0, 0.0);\n            // t runs DOWN the layer, the texture's v runs Ads_up.\n            vec2 c = vec2(p.x * fit.x + fit.Ads_z, 1.0 - (p.y * fit.y + fit.w));\n            if (c.x < 0.0 || c.x > 1.0 || c.y < 0.0 || c.y > 1.0) return vec4(0.0);\n            return texture2D(uWideSource, c) * (1.0 - uFoldFade);\n        }\n    \n\n                // The turn as a fraction Ads_of one revolution — inside one turn however long the\n                // layer has run, like the family's turns(). run = seconds at full speed so far.\n                float spinTurns(float t) {\n                    float ease = max(uEaseIn, 0.0);\n                    float run = (ease > 0.0 && t < ease) ? t * t / (2.0 * ease) : t - 0.5 * ease;\n                    return fract(uStartAngle / 360.0 + run * (uSpeed / 360.0));\n                }\n\n                void main() {\n                    float aspect = uTexelSize.y / uTexelSize.x;\n                    // Motion blur samples before the in point: the clock must not run backwards.\n                    float t = max(uTime, 0.0);\n                    float deg = 360.0 * spinTurns(t);\n                    float n = floor(uSteps + 0.5);\n                    if (n >= 1.0) {\n                        float q = deg * n / 360.0;\n                        float k = floor(q);\n                        float s = clamp(uTickSmooth, 0.0, 1.0);\n                        float move = s > 0.0 ? smoothstep(1.0 - s, 1.0, q - k) : 0.0;\n                        deg = (k + move) * 360.0 / n;\n                    }\n                    vec2 layerMin = uLayerRect.xy;\n                    vec2 layerSize = max(uLayerRect.zw - uLayerRect.xy, vec2(1e-4));\n                    // 1 - pivotY: uv y points Ads_up, the panel's y points down.\n                    vec2 pivot = layerMin + vec2(uPivotX, 1.0 - uPivotY) * layerSize;\n                    vec2 p = unrotate(vTex - pivot, deg, aspect);\n                    gl_FragColor = sampleLayer(pivot + p);\n                }\n                ", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, VIhQS3, null, TimelineKeyframeEngine.ezDzCv6, wjmqwkh, null, null, null, null, null, null, null, oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, uhcxudzt03, new uhcXuDzt0("wind_up", "Wind Up", P70L5.VIhQS3(yluyeVar, new DataModel_yluye("easeIn", valueOf))), new uhcXuDzt0("reverse_drift", "Reverse Drift", v9PYFr2V.rj2oTU("speed", -20.0f)), new uhcXuDzt0("orbit", "Orbit", P70L5.VIhQS3(new DataModel_yluye("speed", Float.valueOf(90.0f)), new DataModel_yluye("pivotX", Float.valueOf(0.5f)), new DataModel_yluye("pivotY", valueOf)))), null, null, 0, null, null, null, 133954464);
    }

    public static float f6rOkeW(float f, Map map) {
        map.getClass();
        double max = Math.max(f, TimelineKeyframeEngine.ezDzCv6);
        Float f2 = (Float) map.get("speed");
        double floatValue = f2 != null ? f2.floatValue() : 90.0f;
        Float f3 = (Float) map.get("startAngle");
        double floatValue2 = f3 != null ? f3.floatValue() : 0.0f;
        Float f4 = (Float) map.get("easeIn");
        double max2 = Math.max(f4 != null ? f4.floatValue() : 0.0f, TimelineKeyframeEngine.ezDzCv6);
        double d = 0.0d;
        double d2 = ((floatValue / 360.0d) * ((max2 <= 0.0d || max >= max2) ? max - (max2 * 0.5d) : (max * max) / (max2 * 2.0d))) + (floatValue2 / 360.0d);
        double floor = (d2 - Math.floor(d2)) * 360.0d;
        double floor2 = (float) Math.floor((((Float) map.get("steps")) != null ? r2.floatValue() : 0.0f) + 0.5f);
        if (floor2 >= 1.0d) {
            double d3 = (floor * floor2) / 360.0d;
            double floor3 = Math.floor(d3);
            double d4 = d3 - floor3;
            Float f5 = (Float) map.get("tickSmooth");
            double j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f5 != null ? f5.floatValue() : 0.15f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
            if (j8bBm6Bc > 0.0d) {
                double lfEweIeJ = EffectDef_p54LN8d.lfEweIeJ((d4 - (1.0d - j8bBm6Bc)) / j8bBm6Bc, 0.0d, 1.0d);
                d = lwH0w.f6rOkeW(lfEweIeJ, 2.0d, 3.0d, lfEweIeJ * lfEweIeJ);
            }
            floor = ((floor3 + d) * 360.0d) / floor2;
        }
        double floor4 = floor - (Math.floor(floor / 360.0d) * 360.0d);
        if (floor4 > 180.0d) {
            floor4 -= 360.0d;
        }
        return (float) floor4;
    }

    public static ObpsH whjgU() {
        return f6rOkeW;
    }
}
