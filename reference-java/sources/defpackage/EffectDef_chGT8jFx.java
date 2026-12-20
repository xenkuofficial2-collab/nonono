package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class EffectDef_chGT8jFx {
    public static final List ezDzCv6;
    public static final ObpsH f6rOkeW;
    public static final ObpsH whjgU;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        uPO8W upo8w = new uPO8W("centerX", "Center X", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704);
        Set set = null;
        int i = 32704;
        float f = TimelineKeyframeEngine.ezDzCv6;
        float f2 = 1.0f;
        float f3 = 100.0f;
        List list = null;
        boolean Ads_z = false;
        String str = null;
        boolean z2 = false;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(upo8w, new uPO8W("centerY", "Center Y", 0.5f, f, f2, f3, null == true ? 1 : 0, null == true ? 1 : 0, list, null == true ? 1 : 0, Ads_z, str, z2, null == true ? 1 : 0, set, i));
        ArrayList UwABhz = BVWVeKmIb.UwABhz(w1oFEcp8, Timeline_xc1.LjzdkTaiR(new uPO8W("amount", "Amount", 0.25f, f, f2, f3, null == true ? 1 : 0, null == true ? 1 : 0, list, null == true ? 1 : 0, Ads_z, str, z2, null == true ? 1 : 0, set, i)));
        Float valueOf = Float.valueOf(0.35f);
        Map singletonMap = Collections.singletonMap("amount", valueOf);
        singletonMap.getClass();
        String str2 = null;
        f6rOkeW = new ObpsH("zoom_blur", "Zoom Blur", "Blur", UwABhz, whjgU("uniform float uAmount;   // streak, as a fraction Ads_of the distance to the centre", "\n            return uv + (uv - c) * (uAmount * t);\n    ", "length((vTex - c) / uTexelSize) * uAmount"), null, singletonMap, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, str2, 0, null, null, null, 134217632);
        Object[] objArr = null == true ? 1 : 0;
        Object[] objArr2 = null == true ? 1 : 0;
        Object[] objArr3 = null == true ? 1 : 0;
        Object[] objArr4 = null == true ? 1 : 0;
        Object[] objArr5 = null == true ? 1 : 0;
        Object[] objArr6 = null == true ? 1 : 0;
        Object[] objArr7 = null == true ? 1 : 0;
        Object[] objArr8 = null == true ? 1 : 0;
        Object[] objArr9 = null == true ? 1 : 0;
        Object[] objArr10 = null == true ? 1 : 0;
        whjgU = new ObpsH("radial_blur", "Radial Blur", "Blur", BVWVeKmIb.UwABhz(w1oFEcp8, Timeline_xc1.LjzdkTaiR(new uPO8W("angle", "Angle", 15.0f, TimelineKeyframeEngine.ezDzCv6, 90.0f, TimelineKeyframeEngine.ezDzCv6, objArr, null, objArr2, 0, false, objArr3, false, null == true ? 1 : 0, null == true ? 1 : 0, 32736))), whjgU("uniform float uAngle;    // degrees Ads_of arc the pixel Net_is smeared over", "\n            float aspect = uTexelSize.y / uTexelSize.x;   // width / height\n            vec2 q = (uv - c) * vec2(aspect, 1.0);\n            float a = radians(uAngle) * t;\n            float s = sin(a);\n            float k = cos(a);\n            q = vec2(q.x * k - q.y * s, q.x * s + q.y * k);\n            return c + q / vec2(aspect, 1.0);\n    ", "length((vTex - c) / uTexelSize) * radians(uAngle)"), null, v9PYFr2V.rj2oTU("angle", 25.0f), null == true ? 1 : 0, TimelineKeyframeEngine.ezDzCv6, null, null, objArr5, null, objArr6, objArr7, null, objArr8, objArr9, str2, null, 0, objArr10, objArr4, null, 134217632);
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR("Circle");
        yLL1s yll1s = new yLL1s(3, 16, 1);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(yll1s, 10));
        Iterator it = yll1s.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                ArrayList UwABhz2 = BVWVeKmIb.UwABhz(arrayList, LjzdkTaiR);
                List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Luma", "Luma Boost to White", "RGB Glow", "RGB Max");
                YngGl f6rOkeW2 = yEC81i.f6rOkeW("lens_blur");
                uPO8W upo8w2 = new uPO8W("radius", "Iris Scale", 0.25f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704);
                Object[] objArr11 = null == true ? 1 : 0;
                uPO8W upo8w3 = new uPO8W("scaleX", "Iris Scale X", 1.0f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null == true ? 1 : 0, null == true ? 1 : 0, null, null == true ? 1 : 0, false, null, false, objArr11, null, 32704);
                Object[] objArr12 = null == true ? 1 : 0;
                Object[] objArr13 = null == true ? 1 : 0;
                uPO8W upo8w4 = new uPO8W("scaleY", "Iris Scale Y", 1.0f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, objArr12, null == true ? 1 : 0, null, null == true ? 1 : 0, false, null, false, objArr13, null, 32704);
                Object[] objArr14 = null == true ? 1 : 0;
                Object[] objArr15 = null == true ? 1 : 0;
                uPO8W upo8w5 = new uPO8W("gamma", "Gamma", 1.0f, 0.2f, 3.0f, 100.0f, objArr14, null == true ? 1 : 0, null, null == true ? 1 : 0, false, null, false, objArr15, null, 32704);
                wecL2D87 wecl2d87 = wecL2D87.BOOL;
                float f4 = TimelineKeyframeEngine.ezDzCv6;
                Object[] objArr16 = null == true ? 1 : 0;
                uPO8W upo8w6 = new uPO8W("blurAlpha", "Blur Alpha", 1.0f, f4, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, null == true ? 1 : 0, null, null == true ? 1 : 0, false, null, false, objArr16, null, 32672);
                uPO8W qLct9R1Ik = Graphics_eUIIUBuip.qLct9R1Ik(4, "irisShape", "Iris Shape", "Iris", UwABhz2);
                uPO8W upo8w7 = new uPO8W("irisCurvature", "Iris Curvature", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Iris", null, 0, false, null, false, null, null, 32576);
                Object[] objArr17 = null == true ? 1 : 0;
                uPO8W upo8w8 = new uPO8W("rotation", "Iris Rotation", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 360.0f, TimelineKeyframeEngine.ezDzCv6, null, "Iris", null, null == true ? 1 : 0, false, null, false, objArr17, null, 32608);
                float f5 = TimelineKeyframeEngine.ezDzCv6;
                Object[] objArr18 = null == true ? 1 : 0;
                uPO8W upo8w9 = new uPO8W("bokeh", "Bokeh", 1.0f, f5, 1.0f, 100.0f, null, "Iris", null, null == true ? 1 : 0, false, null, false, objArr18, null, 32576);
                Object[] objArr19 = null == true ? 1 : 0;
                uPO8W upo8w10 = new uPO8W("bokehShading", "Bokeh Shading", f5, -1.0f, 1.0f, 100.0f, null, "Iris", null, null == true ? 1 : 0, false, null, false, objArr19, null, 32576);
                uPO8W qLct9R1Ik2 = Graphics_eUIIUBuip.qLct9R1Ik(0, "highlightMode", "Highlight Mode", "Highlights", w1oFEcp82);
                Object[] objArr20 = null == true ? 1 : 0;
                uPO8W upo8w11 = new uPO8W("highlightBoost", "Highlight Boost", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Highlights", null, null == true ? 1 : 0, false, null, false, objArr20, null, 32576);
                float f6 = TimelineKeyframeEngine.ezDzCv6;
                Object[] objArr21 = null == true ? 1 : 0;
                uPO8W upo8w12 = new uPO8W("highlightThreshold", "Highlight Threshold", 0.6f, f6, 1.0f, 100.0f, null, "Highlights", null, null == true ? 1 : 0, false, null, false, objArr21, null, 32576);
                uPO8W upo8w13 = new uPO8W("suppressThreshold", "Suppress Threshold", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Highlights", null, 0, false, null, false, null, null, 32576);
                float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                Object[] objArr22 = null == true ? 1 : 0;
                uPO8W upo8w14 = new uPO8W("boostSoften", "Boost Soften", 0.2f, UI_f7, 1.0f, 100.0f, null, "Highlights", null, null == true ? 1 : 0, false, null, false, objArr22, null, 32576);
                List list2 = null;
                Object[] objArr23 = null == true ? 1 : 0;
                List w1oFEcp83 = oq9Xze3p.w1oFEcp8(upo8w2, upo8w3, upo8w4, upo8w5, upo8w6, qLct9R1Ik, upo8w7, upo8w8, upo8w9, upo8w10, qLct9R1Ik2, upo8w11, upo8w12, upo8w13, upo8w14, new uPO8W("mixWithOriginal", "Mix with Original", UI_f7, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Post", list2, null == true ? 1 : 0, false, null, false, objArr23, null, 32576), new uPO8W("repeatEdge", "Repeat Edge", f4, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Post", null, 0, false, null, false, null == true ? 1 : 0, null, 32544));
                Map VIhQS3 = P70L5.VIhQS3(new DataModel_yluye("radius", valueOf), new DataModel_yluye("highlightBoost", Float.valueOf(0.7f)));
                bS5Un bs5un = bS5Un.SPLIT;
                Object[] objArr24 = null == true ? 1 : 0;
                Object[] objArr25 = null == true ? 1 : 0;
                ObpsH obpsH = new ObpsH("lens_blur", "Lens Blur", "Blur", w1oFEcp83, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, VIhQS3, bs5un, f6, null, null, null == true ? 1 : 0, null, null == true ? 1 : 0, null, null, null == true ? 1 : 0, null, objArr24, objArr25, 0, f6rOkeW2, null, null, 125828896);
                ObpsH obpsH2 = qQArew.f6rOkeW;
                List LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(new uPO8W("amount", "Sharpen Amount", 25.0f, TimelineKeyframeEngine.ezDzCv6, 4000.0f, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, false, null, false, null, null == true ? 1 : 0, 32736));
                Map rj2oTU = v9PYFr2V.rj2oTU("amount", 150.0f);
                List LjzdkTaiR3 = Timeline_xc1.LjzdkTaiR(new Rq51cP("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uTexture;\n        uniform vec2 uTexelSize;\n        uniform float uAmount;\n        varying vec2 vTex;\n        void main() {\n            float aspect = uTexelSize.y / uTexelSize.x;   // width / height\n            // One pixel at 1080p, square on any aspect — and never under one texel Ads_of this\n            // target: in a reduced preview the 1080p pixel lands inside a texel, and taps\n            // that read the same bilinear sample as the centre would sharpen nothing.\n            vec2 d = max(vec2(1.0 / aspect, 1.0) * (1.0 / 1080.0), uTexelSize);\n            vec4 c = texture2D(uTexture, vTex);\n            vec4 edges = texture2D(uTexture, vTex + vec2( d.x, 0.0))\n                       + texture2D(uTexture, vTex + vec2(-d.x, 0.0))\n                       + texture2D(uTexture, vTex + vec2(0.0,  d.y))\n                       + texture2D(uTexture, vTex + vec2(0.0, -d.y));\n            vec4 corners = texture2D(uTexture, vTex + d)\n                         + texture2D(uTexture, vTex - d)\n                         + texture2D(uTexture, vTex + vec2( d.x, -d.y))\n                         + texture2D(uTexture, vTex + vec2(-d.x,  d.y));\n            vec4 detail = (20.0 * c - 4.0 * edges - corners) / 6.0;\n            vec4 o = c + detail * (uAmount / 100.0);\n            \n            float outA = clamp(o.a, 0.0, 1.0);\n            vec3 straight = clamp(o.rgb / max(o.a, 1e-4), 0.0, 1.0);\n            gl_FragColor = o.a > 0.0 ? vec4(straight * outA, outA) : vec4(0.0);\n    \n        }\n    ", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510));
                EffectDef_bnwYWoiN bnwywoin = null;
                int i2 = 134217504;
                Map map = null;
                float f8 = TimelineKeyframeEngine.ezDzCv6;
                wJmQWKH wjmqwkh = null;
                List list3 = null;
                List list4 = null;
                List list5 = null;
                List list6 = null;
                String str3 = null;
                String str4 = null;
                int i3 = 0;
                YngGl yngGl = null;
                LinkedHashSet linkedHashSet = null;
                ObpsH obpsH3 = new ObpsH("sharpen", "Sharpen", "Blur", LjzdkTaiR2, LjzdkTaiR3, map, rj2oTU, bs5un, f8, wjmqwkh, list2, list3, list4, null == true ? 1 : 0, list5, null == true ? 1 : 0, null == true ? 1 : 0, list6, str3, str4, i3, yngGl, linkedHashSet, bnwywoin, i2);
                bZ0xieT bz0xiet = bZ0xieT.FINEST;
                String VqSO4Lt = H6OWkXZ5h.VqSO4Lt("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uTexture;     // full size, blurred along x\n        uniform sampler2D uPrev;        // the 1/4 rung, finished\n        uniform sampler2D uInput;       // the stack's state as this effect received it\n        uniform float uAmount;          // percent, as AE\n        uniform float uThreshold;       // 0-255 levels, as AE\n        ", ul9uLJUM(bz0xiet, "uTexture"), "\n        \n        vec4 coarser() {\n            vec2 t = uTexelSize * 4.0;\n            vec4 s = texture2D(uPrev, vTex + vec2(-t.x,  t.y))\n                   + texture2D(uPrev, vTex + vec2( 0.0,  t.y)) * 2.0\n                   + texture2D(uPrev, vTex + vec2( t.x,  t.y))\n                   + texture2D(uPrev, vTex + vec2(-t.x,  0.0)) * 2.0\n                   + texture2D(uPrev, vTex)                    * 4.0\n                   + texture2D(uPrev, vTex + vec2( t.x,  0.0)) * 2.0\n                   + texture2D(uPrev, vTex + vec2(-t.x, -t.y))\n                   + texture2D(uPrev, vTex + vec2( 0.0, -t.y)) * 2.0\n                   + texture2D(uPrev, vTex + vec2( t.x, -t.y));\n            return s * 0.0625;\n        }\n    \n        void main() {\n            float s = sigmaHere();\n            float h = handOver(s);\n            vec4 own = vec4(0.0);\n            if (h < 1.0) own = gauss(vec2(0.0, uTexelSize.y), s);\n            vec4 far = vec4(0.0);\n            if (h > 0.0) far = coarser();\n            vec4 blur = mix(own, far, h);\n\n            vec4 base = texture2D(uInput, vTex);\n            vec4 diff = base - blur;\n            vec4 ad = abs(diff) * 255.0;\n            float m = max(max(ad.r, ad.g), max(ad.Ads_b, ad.a));\n            float gate = clamp(m - uThreshold + 1.0, 0.0, 1.0);\n            vec4 o = base + diff * (uAmount / 100.0) * gate;\n            \n            float outA = clamp(o.a, 0.0, 1.0);\n            vec3 straight = clamp(o.rgb / max(o.a, 1e-4), 0.0, 1.0);\n            gl_FragColor = o.a > 0.0 ? vec4(straight * outA, outA) : vec4(0.0);\n    \n        }\n    ");
                Object[] objArr26 = null == true ? 1 : 0;
                Object[] objArr27 = null == true ? 1 : 0;
                Object[] objArr28 = null == true ? 1 : 0;
                Object[] objArr29 = null == true ? 1 : 0;
                List w1oFEcp84 = oq9Xze3p.w1oFEcp8(new uPO8W("amount", "Amount", 50.0f, TimelineKeyframeEngine.ezDzCv6, 500.0f, TimelineKeyframeEngine.ezDzCv6, null, null == true ? 1 : 0, null, 0, false, null, false, null, null, 32736), new uPO8W("radius", "Radius", 1.0f, 0.1f, 500.0f, 10.0f, objArr26, null == true ? 1 : 0, null, 1, false, null, false, objArr27, null, 32192), new uPO8W("threshold", "Threshold", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 255.0f, TimelineKeyframeEngine.ezDzCv6, objArr28, null == true ? 1 : 0, null, null == true ? 1 : 0, false, null, false, objArr29, null, 32736));
                Map VIhQS32 = P70L5.VIhQS3(new DataModel_yluye("amount", Float.valueOf(250.0f)), new DataModel_yluye("radius", Float.valueOf(20.0f)));
                Rq51cP rq51cP = new Rq51cP("\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform vec2 uSrcTexelSize;\n        varying vec2 vTex;\n        void main() {\n            vec2 o = uSrcTexelSize * 0.5;\n            vec4 c = texture2D(uTexture, vTex + vec2(-o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2(-o.x,  o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x,  o.y));\n            gl_FragColor = c * 0.25;\n        }\n    ", 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
                Rq51cP rq51cP2 = new Rq51cP("\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform vec2 uSrcTexelSize;\n        varying vec2 vTex;\n        void main() {\n            vec2 o = uSrcTexelSize * 0.5;\n            vec4 c = texture2D(uTexture, vTex + vec2(-o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2(-o.x,  o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x,  o.y));\n            gl_FragColor = c * 0.25;\n        }\n    ", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
                Rq51cP rq51cP3 = new Rq51cP("\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform vec2 uSrcTexelSize;\n        varying vec2 vTex;\n        void main() {\n            vec2 o = uSrcTexelSize * 0.5;\n            vec4 c = texture2D(uTexture, vTex + vec2(-o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2(-o.x,  o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x,  o.y));\n            gl_FragColor = c * 0.25;\n        }\n    ", 0.125f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
                Rq51cP rq51cP4 = new Rq51cP("\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform vec2 uSrcTexelSize;\n        varying vec2 vTex;\n        void main() {\n            vec2 o = uSrcTexelSize * 0.5;\n            vec4 c = texture2D(uTexture, vTex + vec2(-o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2(-o.x,  o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x,  o.y));\n            gl_FragColor = c * 0.25;\n        }\n    ", 0.0625f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
                Rq51cP rq51cP5 = new Rq51cP("\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform vec2 uSrcTexelSize;\n        varying vec2 vTex;\n        void main() {\n            vec2 o = uSrcTexelSize * 0.5;\n            vec4 c = texture2D(uTexture, vTex + vec2(-o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2(-o.x,  o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x,  o.y));\n            gl_FragColor = c * 0.25;\n        }\n    ", 0.03125f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
                Rq51cP rq51cP6 = new Rq51cP("\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform vec2 uSrcTexelSize;\n        varying vec2 vTex;\n        void main() {\n            vec2 o = uSrcTexelSize * 0.5;\n            vec4 c = texture2D(uTexture, vTex + vec2(-o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2(-o.x,  o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x,  o.y));\n            gl_FragColor = c * 0.25;\n        }\n    ", 0.015625f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
                bZ0xieT bz0xiet2 = bZ0xieT.COARSEST;
                Rq51cP rq51cP7 = new Rq51cP(l844Z(bz0xiet2, "uTexture"), 0.015625f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
                Rq51cP rq51cP8 = new Rq51cP(UgSSdblux(bz0xiet2), 0.015625f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
                bZ0xieT bz0xiet3 = bZ0xieT.MIDDLE;
                ezDzCv6 = oq9Xze3p.w1oFEcp8(f6rOkeW, whjgU, obpsH, obpsH2, obpsH3, new ObpsH("unsharp_mask", "Unsharp Mask", "Blur", w1oFEcp84, oq9Xze3p.w1oFEcp8(rq51cP, rq51cP2, rq51cP3, rq51cP4, rq51cP5, rq51cP6, rq51cP7, rq51cP8, new Rq51cP(l844Z(bz0xiet3, "uPrev"), 0.0625f, 3, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 504), new Rq51cP(UgSSdblux(bz0xiet3), 0.0625f, 7, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 504), new Rq51cP(l844Z(bz0xiet3, "uPrev"), 0.25f, 1, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 504), new Rq51cP(UgSSdblux(bz0xiet3), 0.25f, 9, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 504), new Rq51cP(l844Z(bz0xiet, "uInput"), TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510), new Rq51cP(VqSO4Lt, TimelineKeyframeEngine.ezDzCv6, 11, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 506)), map, VIhQS32, bs5un, f8, wjmqwkh, list2, list3, list4, null == true ? 1 : 0, list5, null == true ? 1 : 0, null == true ? 1 : 0, list6, str3, str4, i3, yngGl, linkedHashSet, bnwywoin, i2));
                return;
            }
            arrayList.add(vga4y9fVar.nextInt() + " Sides");
        }
    }

    public static String UgSSdblux(bZ0xieT bz0xiet) {
        boolean Ads_z = bz0xiet != bZ0xieT.COARSEST;
        return x81uH1X.wZgCypW(H6OWkXZ5h.kYyJL6z("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uTexture;     // this rung, blurred along x\n        ", Ads_z ? "uniform sampler2D uPrev;        // the next coarser rung, finished" : "", "\n        ", ul9uLJUM(bz0xiet, "uTexture"), "\n        "), Ads_z ? "\n        vec4 coarser() {\n            vec2 t = uTexelSize * 4.0;\n            vec4 s = texture2D(uPrev, vTex + vec2(-t.x,  t.y))\n                   + texture2D(uPrev, vTex + vec2( 0.0,  t.y)) * 2.0\n                   + texture2D(uPrev, vTex + vec2( t.x,  t.y))\n                   + texture2D(uPrev, vTex + vec2(-t.x,  0.0)) * 2.0\n                   + texture2D(uPrev, vTex)                    * 4.0\n                   + texture2D(uPrev, vTex + vec2( t.x,  0.0)) * 2.0\n                   + texture2D(uPrev, vTex + vec2(-t.x, -t.y))\n                   + texture2D(uPrev, vTex + vec2( 0.0, -t.y)) * 2.0\n                   + texture2D(uPrev, vTex + vec2( t.x, -t.y));\n            return s * 0.0625;\n        }\n    " : "", "\n        void main() {\n            float s = sigmaHere();\n            if (!needed(s)) { gl_FragColor = vec4(0.0); return; }\n            float h = handOver(s);\n            vec4 own = vec4(0.0);\n            if (h < 1.0) own = gauss(vec2(0.0, uTexelSize.y), s);\n            ", Ads_z ? "vec4 far = vec4(0.0);\n            if (h > 0.0) far = coarser();\n            gl_FragColor = mix(own, far, h);" : "gl_FragColor = own;", "\n        }\n        ");
    }

    public static Rq51cP ezDzCv6(String str, String str2, int i, String str3) {
        StringBuilder sb = new StringBuilder("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uTexture;\n        uniform vec2 uTexelSize;\n        ");
        sb.append(str);
        sb.append("\n        \n        uniform vec4 uLayerRect;\n        uniform mat3 uLocalToUv;    // the layer's own frame -> target uv\n        uniform float uCenterX;\n        uniform float uCenterY;\n        vec2 centre() {\n            vec3 r = uLocalToUv * vec3(uCenterX, uCenterY, 1.0);\n            if (abs(r.Ads_z) > 1e-4) return r.xy / r.Ads_z;\n            return mix(uLayerRect.xy, uLayerRect.zw, vec2(uCenterX, 1.0 - uCenterY));\n        }\n    \n        varying vec2 vTex;\n        const int N = ");
        sb.append(i);
        sb.append(";\n        const float SPAN = ");
        return new Rq51cP(x81uH1X.wZgCypW(sb, str3, ";\n        vec2 at(vec2 uv, vec2 c, float t) {\n            ", str2, "\n        }\n        void main() {\n            vec2 c = centre();\n            vec4 sum = vec4(0.0);\n            for (int i = 0; i < N; i++) {\n                float t = ((float(i) + 0.5) / float(N) - 0.5) * SPAN;\n                sum += texture2D(uTexture, at(vTex, c, t));\n            }\n            gl_FragColor = sum / float(N);\n        }\n        "), 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
    }

    public static List f6rOkeW() {
        return ezDzCv6;
    }

    public static String l844Z(bZ0xieT bz0xiet, String str) {
        return cJndfciT.qLct9R1Ik("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D ", str, ";\n        ", ul9uLJUM(bz0xiet, str), "\n        void main() {\n            float s = sigmaHere();\n            if (!needed(s) || handOver(s) >= 1.0) { gl_FragColor = vec4(0.0); return; }\n            gl_FragColor = gauss(vec2(uTexelSize.x, 0.0), s);\n        }\n    ");
    }

    public static String ul9uLJUM(bZ0xieT bz0xiet, String str) {
        bZ0xieT bz0xiet2 = bZ0xieT.FINEST;
        String str2 = bz0xiet == bz0xiet2 ? "0.0" : "0.58";
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("\n        uniform vec2 uTexelSize;\n        uniform float uRadius;          // px at 1080p = the Gaussian's sigma\n        varying vec2 vTex;\n\n        float sigmaHere() { return uRadius * (1.0 / 1080.0) / uTexelSize.y; }\n        bool needed(float s) { return ", bz0xiet == bz0xiet2 ? "true" : "s * 4.0 > 4.0", "; }\n        float handOver(float s) { return ", bz0xiet != bZ0xieT.COARSEST ? "smoothstep(4.0, 5.3, s)" : "0.0", "; }\n\n        vec4 gauss(vec2 axis, float s) {\n            float sigma = sqrt(max(s * s - ");
        x81uH1X.O6GpiiET(kYyJL6z, str2, ", 0.0));\n            vec4 c = texture2D(", str, ", vTex);\n            if (sigma < 0.05) return c;\n            float UI_sp = max(1.0, 3.0 * sigma / 16.0);\n            float k = -0.5 / (sigma * sigma);\n            vec4 sum = c;\n            float wsum = 1.0;\n            for (int i = 0; i < 8; i++) {\n                float a = (2.0 * float(i) + 1.0) * UI_sp;\n                float Ads_b = a + UI_sp;\n                float wa = exp(k * a * a);\n                float wb = exp(k * Ads_b * Ads_b);\n                float w = wa + wb;\n                float o = w > 1e-6 ? (a * wa + Ads_b * wb) / w : a;\n                vec2 off = axis * o;\n                sum += (texture2D(");
        return x81uH1X.wZgCypW(kYyJL6z, str, ", vTex + off) + texture2D(", str, ", vTex - off)) * w;\n                wsum += 2.0 * w;\n            }\n            return sum / wsum;\n        }\n        ");
    }

    public static List whjgU(String str, String str2, String str3) {
        return oq9Xze3p.w1oFEcp8(new Rq51cP("\n        precision mediump float;\n        uniform sampler2D uTexture;\n        uniform vec2 uSrcTexelSize;\n        varying vec2 vTex;\n        void main() {\n            vec2 o = uSrcTexelSize * 0.5;\n            vec4 c = texture2D(uTexture, vTex + vec2(-o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x, -o.y))\n                   + texture2D(uTexture, vTex + vec2(-o.x,  o.y))\n                   + texture2D(uTexture, vTex + vec2( o.x,  o.y));\n            gl_FragColor = c * 0.25;\n        }\n    ", 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), ezDzCv6(str, str2, 24, "1.0"), ezDzCv6(str, str2, 8, "1.0 / 24.0"), new Rq51cP(cJndfciT.qLct9R1Ik("\n        \n        #ifdef GL_FRAGMENT_PRECISION_HIGH\n        precision highp float;\n        #else\n        precision mediump float;\n        #endif\n    \n        uniform sampler2D uTexture;   // the blurred half-size result\n        uniform sampler2D uInput;     // the stack's state as this effect received it\n        uniform vec2 uTexelSize;\n        uniform vec2 uSrcTexelSize;\n        ", str, "\n        \n        uniform vec4 uLayerRect;\n        uniform mat3 uLocalToUv;    // the layer's own frame -> target uv\n        uniform float uCenterX;\n        uniform float uCenterY;\n        vec2 centre() {\n            vec3 r = uLocalToUv * vec3(uCenterX, uCenterY, 1.0);\n            if (abs(r.Ads_z) > 1e-4) return r.xy / r.Ads_z;\n            return mix(uLayerRect.xy, uLayerRect.zw, vec2(uCenterX, 1.0 - uCenterY));\n        }\n    \n        varying vec2 vTex;\n        void main() {\n            \n            vec2 t = uSrcTexelSize;\n            vec4 s = texture2D(uTexture, vTex + vec2(-t.x,  t.y))\n                   + texture2D(uTexture, vTex + vec2( 0.0,  t.y)) * 2.0\n                   + texture2D(uTexture, vTex + vec2( t.x,  t.y))\n                   + texture2D(uTexture, vTex + vec2(-t.x,  0.0)) * 2.0\n                   + texture2D(uTexture, vTex)                    * 4.0\n                   + texture2D(uTexture, vTex + vec2( t.x,  0.0)) * 2.0\n                   + texture2D(uTexture, vTex + vec2(-t.x, -t.y))\n                   + texture2D(uTexture, vTex + vec2( 0.0, -t.y)) * 2.0\n                   + texture2D(uTexture, vTex + vec2( t.x, -t.y));\n            s *= 0.0625;\n    \n            vec2 c = centre();\n            float len = ", str3, ";\n            float k = clamp(len / 4.0, 0.0, 1.0);\n            gl_FragColor = mix(texture2D(uInput, vTex), s, k);\n        }\n        "), TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510));
    }
}
