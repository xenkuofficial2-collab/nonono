package defpackage;

/* loaded from: classes.dex */
public abstract class q6Arnp {
    public static final ObpsH f6rOkeW = new ObpsH("copy_background", "Copy Background", "Warna", Timeline_xc1.LjzdkTaiR(new uPO8W("fill", "Fill", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704)), Timeline_xc1.LjzdkTaiR(new Rq51cP("\n            precision highp float;\n            uniform sampler2D uTexture;\n            uniform sampler2D uEffectBackdrop;\n            uniform vec4 uEffectBackground;\n            uniform float uBackdropAvailable;\n            uniform float uFill;\n            varying vec2 vTex;\n            void main() {\n                vec4 src = texture2D(uTexture, vTex);\n                if (uBackdropAvailable < 0.5 || uFill >= 1.0 || src.a <= 0.0) { gl_FragColor = src; return; }\n                vec4 behind = texture2D(uEffectBackdrop, vTex);\n                // At the root, include the visible composition background. Inside an isolated\n                // group it Net_is transparent, like that group's adjustment-layer input.\n                behind += uEffectBackground * (1.0 - behind.a);\n                gl_FragColor = mix(behind * src.a, src, clamp(uFill, 0.0, 1.0));\n            }\n        ", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, null, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, 134217696);

    public static ObpsH f6rOkeW() {
        return f6rOkeW;
    }
}
