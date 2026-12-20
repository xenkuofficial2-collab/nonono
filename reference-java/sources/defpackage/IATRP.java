package defpackage;

/* loaded from: classes.dex */
public abstract class IATRP {
    public static final ObpsH f6rOkeW = new ObpsH("invert", "Invert", "Warna", Timeline_xc1.LjzdkTaiR(new uPO8W("amount", "Amount", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704)), Timeline_xc1.LjzdkTaiR(new Rq51cP("precision mediump float;\nvarying vec2 vTex;\nuniform sampler2D uTexture;\nuniform float uAmount;\nvoid main() {\n    vec4 c = texture2D(uTexture, vTex);\n    float amount = clamp(uAmount, 0.0, 1.0);\n    // (1 - straightRGB) * alpha = alpha - premultipliedRGB.\n    // No division by tiny alpha: even the faintest edge stays well behaved.\n    vec3 negative = clamp(vec3(c.a) - c.rgb, 0.0, c.a);\n    gl_FragColor = vec4(mix(c.rgb, negative, amount), c.a);\n}", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, null, bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, 134217568);
}
