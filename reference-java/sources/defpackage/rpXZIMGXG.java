package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class rpXZIMGXG {
    public static final ObpsH f6rOkeW;

    static {
        uPO8W qLct9R1Ik = Graphics_eUIIUBuip.qLct9R1Ik(1, "source", "Source", "Range", oq9Xze3p.w1oFEcp8("3D Layers", "From Picture"));
        uPO8W f6rOkeW2 = uPO8W.f6rOkeW(Graphics_eUIIUBuip.rj2oTU("quality", "Quality", oq9Xze3p.w1oFEcp8("Realtime", "Detailed"), 0, "Range", 8), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, "source", MediaCodec_L8WylxF6.O6GpiiET(1), 8191);
        uPO8W upo8w = new uPO8W("near", "Near", 50.0f, TimelineKeyframeEngine.ezDzCv6, 800.0f, TimelineKeyframeEngine.ezDzCv6, null, "Range", null, 0, false, null, false, null, null, 32608);
        uPO8W upo8w2 = new uPO8W("far", "Far", 200.0f, TimelineKeyframeEngine.ezDzCv6, 800.0f, TimelineKeyframeEngine.ezDzCv6, null, "Range", null, 0, false, null, false, null, null, 32608);
        uPO8W qLct9R1Ik2 = Graphics_eUIIUBuip.qLct9R1Ik(1, "autoRange", "Auto Range", "Range", oq9Xze3p.w1oFEcp8("Off", "On"));
        uPO8W upo8w3 = new uPO8W("invert", "Invert", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, "Range", null, 0, false, null, false, null, null, 32544);
        uPO8W upo8w4 = new uPO8W("gamma", "Gamma", 1.0f, 0.1f, 5.0f, 100.0f, null, "Range", null, 2, false, null, false, null, null, 32064);
        uPO8W upo8w5 = new uPO8W("contrast", "Contrast", 1.0f, TimelineKeyframeEngine.ezDzCv6, 5.0f, 100.0f, null, "Range", null, 2, false, null, false, null, null, 32064);
        uPO8W upo8w6 = new uPO8W("offset", "Offset", TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, 100.0f, null, "Range", null, 0, false, null, false, null, null, 32576);
        uPO8W rj2oTU = Graphics_eUIIUBuip.rj2oTU("outputMode", "Output Mode", oq9Xze3p.w1oFEcp8("Grayscale", "Gradient", "Alpha", "Fog", "Multiply"), 0, "Output", 8);
        Float valueOf = Float.valueOf(1.0f);
        uPO8W f6rOkeW3 = f6rOkeW(1.0f, 1, "nearR", "Near Color R");
        Float valueOf2 = Float.valueOf(0.85f);
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(qLct9R1Ik, f6rOkeW2, upo8w, upo8w2, qLct9R1Ik2, upo8w3, upo8w4, upo8w5, upo8w6, rj2oTU, f6rOkeW3, f6rOkeW(0.85f, 1, "nearG", "Near Color G"), f6rOkeW(0.4f, 1, "nearB", "Near Color B"), f6rOkeW(0.05f, 1, "farR", "Far Color R"), f6rOkeW(0.1f, 1, "farG", "Far Color G"), f6rOkeW(0.35f, 1, "farB", "Far Color B"), f6rOkeW(0.82f, 3, "fogR", "Fog Color R"), f6rOkeW(0.86f, 3, "fogG", "Fog Color G"), f6rOkeW(0.92f, 3, "fogB", "Fog Color B"), new uPO8W("fogDensity", "Fog Density", 1.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, "Output", null, 0, false, null, false, "outputMode", MediaCodec_L8WylxF6.O6GpiiET(3), 8000), new uPO8W("blendSource", "Blend with Source", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Render", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.qLct9R1Ik(1, "keepAlpha", "Keep Source Alpha", "Render", oq9Xze3p.w1oFEcp8("Off", "On")), new uPO8W("opacity", "Opacity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Render", null, 0, false, null, false, null, null, 32576));
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(new ka4UsLT1M("Near Color", "nearR", "nearG", "nearB", null, TimelineKeyframeEngine.ezDzCv6, null, "outputMode", MediaCodec_L8WylxF6.O6GpiiET(1), 240), new ka4UsLT1M("Far Color", "farR", "farG", "farB", null, TimelineKeyframeEngine.ezDzCv6, null, "outputMode", MediaCodec_L8WylxF6.O6GpiiET(1), 240), new ka4UsLT1M("Fog Color", "fogR", "fogG", "fogB", null, TimelineKeyframeEngine.ezDzCv6, null, "outputMode", MediaCodec_L8WylxF6.O6GpiiET(3), 240));
        DataModel_yluye yluyeVar = new DataModel_yluye("source", valueOf);
        Float valueOf3 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("picture_depth", "Picture Depth", P70L5.VIhQS3(yluyeVar, new DataModel_yluye("outputMode", valueOf3), new DataModel_yluye("keepAlpha", valueOf3), new DataModel_yluye("invert", valueOf3), new DataModel_yluye("blendSource", valueOf3), new DataModel_yluye("autoRange", valueOf), new DataModel_yluye("gamma", valueOf), new DataModel_yluye("contrast", valueOf), new DataModel_yluye("offset", valueOf3)));
        DataModel_yluye yluyeVar2 = new DataModel_yluye("source", valueOf);
        Float valueOf4 = Float.valueOf(3.0f);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("outputMode", valueOf4);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("fogR", valueOf2);
        Float valueOf5 = Float.valueOf(0.88f);
        DataModel_yluye yluyeVar5 = new DataModel_yluye("fogG", valueOf5);
        Float valueOf6 = Float.valueOf(0.93f);
        DataModel_yluye yluyeVar6 = new DataModel_yluye("fogB", valueOf6);
        Float valueOf7 = Float.valueOf(0.9f);
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8(uhcxudzt0, new uhcXuDzt0("fog_light", "Fog Light", P70L5.VIhQS3(yluyeVar2, yluyeVar3, yluyeVar4, yluyeVar5, yluyeVar6, new DataModel_yluye("fogDensity", valueOf7), new DataModel_yluye("autoRange", valueOf))), new uhcXuDzt0("fog_dark", "Fog Dark", P70L5.VIhQS3(new DataModel_yluye("source", valueOf), new DataModel_yluye("outputMode", valueOf4), new DataModel_yluye("fogR", Float.valueOf(0.03f)), new DataModel_yluye("fogG", Float.valueOf(0.04f)), new DataModel_yluye("fogB", Float.valueOf(0.07f)), new DataModel_yluye("fogDensity", valueOf7), new DataModel_yluye("autoRange", valueOf))), new uhcXuDzt0("mask_near", "Mask Near", P70L5.VIhQS3(new DataModel_yluye("source", valueOf), new DataModel_yluye("outputMode", Float.valueOf(2.0f)), new DataModel_yluye("autoRange", valueOf), new DataModel_yluye("invert", valueOf3))), new uhcXuDzt0("z_depth", "Z-Depth", P70L5.VIhQS3(new DataModel_yluye("source", valueOf3), new DataModel_yluye("outputMode", valueOf3), new DataModel_yluye("keepAlpha", valueOf3), new DataModel_yluye("invert", valueOf3), new DataModel_yluye("blendSource", valueOf3), new DataModel_yluye("autoRange", valueOf))), new uhcXuDzt0("fog_3d", "3D Fog", P70L5.VIhQS3(new DataModel_yluye("source", valueOf3), new DataModel_yluye("outputMode", valueOf4), new DataModel_yluye("fogR", valueOf2), new DataModel_yluye("fogG", valueOf5), new DataModel_yluye("fogB", valueOf6), new DataModel_yluye("fogDensity", valueOf), new DataModel_yluye("autoRange", valueOf3), new DataModel_yluye("near", Float.valueOf(90.0f)), new DataModel_yluye("far", Float.valueOf(160.0f)))));
        f6rOkeW = new ObpsH("depth_map", "Depth Map", "Simulasi", w1oFEcp8, Timeline_xc1.LjzdkTaiR(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, P70L5.VIhQS3(new DataModel_yluye("source", valueOf), new DataModel_yluye("outputMode", valueOf3), new DataModel_yluye("keepAlpha", valueOf3), new DataModel_yluye("autoRange", valueOf), new DataModel_yluye("blendSource", valueOf3)), bS5Un.SPLIT, TimelineKeyframeEngine.ezDzCv6, null, w1oFEcp82, null, null, null, null, null, null, w1oFEcp83, null, null, 0, yEC81i.f6rOkeW("depth_map"), null, null, 125564704);
    }

    public static ObpsH ezDzCv6() {
        return f6rOkeW;
    }

    public static uPO8W f6rOkeW(float f, int i, String str, String str2) {
        return new uPO8W(str, str2, f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Output", null, 0, false, null, false, "outputMode", MediaCodec_L8WylxF6.O6GpiiET(Integer.valueOf(i)), 8000);
    }

    public static boolean whjgU(Map map) {
        map.getClass();
        Float f = (Float) map.get("source");
        return (f != null ? f.floatValue() : 1.0f) >= 0.5f;
    }
}
