package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class wmsTVEIc {
    public static final List f6rOkeW;

    static {
        Float valueOf = Float.valueOf(1.0f);
        DataModel_yluye yluyeVar = new DataModel_yluye("layout", valueOf);
        Float valueOf2 = Float.valueOf(12.0f);
        DataModel_yluye yluyeVar2 = new DataModel_yluye("count", valueOf2);
        Float valueOf3 = Float.valueOf(120.0f);
        DataModel_yluye yluyeVar3 = new DataModel_yluye("stepX", valueOf3);
        Float valueOf4 = Float.valueOf(20.0f);
        eFZJSEJ efzjsej = new eFZJSEJ("classic", "Classic", Timeline_xc1.LjzdkTaiR(new jB7M7RyK("repeater", P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, new DataModel_yluye("stepRotation", valueOf4), new DataModel_yluye("stepScale", Float.valueOf(0.92f)), new DataModel_yluye("endOpacity", Float.valueOf(0.2f))))));
        Float valueOf5 = Float.valueOf(2.0f);
        DataModel_yluye yluyeVar4 = new DataModel_yluye("layout", valueOf5);
        Float valueOf6 = Float.valueOf(9.0f);
        eFZJSEJ efzjsej2 = new eFZJSEJ("magnet", "Magnet", oq9Xze3p.w1oFEcp8(new jB7M7RyK("repeater", P70L5.VIhQS3(yluyeVar4, new DataModel_yluye("columns", valueOf6), new DataModel_yluye("rows", valueOf6), new DataModel_yluye("stacking", valueOf5))), new jB7M7RyK("repeater_proximity", P70L5.VIhQS3(new DataModel_yluye("scale", Float.valueOf(2.8f)), new DataModel_yluye("push", Float.valueOf(36.0f)), new DataModel_yluye("radius", Float.valueOf(270.0f)), new DataModel_yluye("tintOn", valueOf)))));
        Float valueOf7 = Float.valueOf(4.0f);
        jB7M7RyK jb7m7ryk = new jB7M7RyK("repeater", P70L5.VIhQS3(new DataModel_yluye("layout", valueOf7), new DataModel_yluye("count", Float.valueOf(300.0f)), new DataModel_yluye("orient", valueOf), new DataModel_yluye("rampBy", valueOf), new DataModel_yluye("startScale", Float.valueOf(0.35f)), new DataModel_yluye("endScale", Float.valueOf(1.15f))));
        DataModel_yluye yluyeVar5 = new DataModel_yluye("ease", valueOf);
        Float valueOf8 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        jB7M7RyK jb7m7ryk2 = new jB7M7RyK("repeater_stagger", P70L5.VIhQS3(yluyeVar5, new DataModel_yluye("fromScale", valueOf8), new DataModel_yluye("fromOpacity", valueOf8), new DataModel_yluye("order", valueOf5), new DataModel_yluye("spread", Float.valueOf(1.6f)), new DataModel_yluye("duration", Float.valueOf(0.6f))));
        DataModel_yluye yluyeVar6 = new DataModel_yluye("source", valueOf5);
        DataModel_yluye yluyeVar7 = new DataModel_yluye("aR", valueOf);
        Float valueOf9 = Float.valueOf(0.8f);
        eFZJSEJ efzjsej3 = new eFZJSEJ("sunflower", "Sunflower", oq9Xze3p.w1oFEcp8(jb7m7ryk, jb7m7ryk2, new jB7M7RyK("repeater_color", P70L5.VIhQS3(yluyeVar6, yluyeVar7, new DataModel_yluye("aG", valueOf9), new DataModel_yluye("aB", valueOf8), new DataModel_yluye("bR", valueOf), new DataModel_yluye("bG", Float.valueOf(0.18f)), new DataModel_yluye("bB", Float.valueOf(0.33f))))));
        jB7M7RyK jb7m7ryk3 = new jB7M7RyK("repeater", P70L5.VIhQS3(new DataModel_yluye("layout", valueOf5), new DataModel_yluye("columns", valueOf2), new DataModel_yluye("rows", valueOf2)));
        Float valueOf10 = Float.valueOf(3.0f);
        jB7M7RyK jb7m7ryk4 = new jB7M7RyK("repeater_proximity", P70L5.VIhQS3(new DataModel_yluye("falloff", valueOf10), new DataModel_yluye("face", valueOf), new DataModel_yluye("scale", valueOf)));
        DataModel_yluye yluyeVar8 = new DataModel_yluye("play", valueOf7);
        Float valueOf11 = Float.valueOf(5.0f);
        DataModel_yluye yluyeVar9 = new DataModel_yluye("order", valueOf11);
        Float valueOf12 = Float.valueOf(0.4f);
        eFZJSEJ efzjsej4 = new eFZJSEJ("ripple", "Ripple", oq9Xze3p.w1oFEcp8(jb7m7ryk3, jb7m7ryk4, new jB7M7RyK("repeater_stagger", P70L5.VIhQS3(yluyeVar8, yluyeVar9, new DataModel_yluye("fromScale", valueOf12), new DataModel_yluye("fromOpacity", valueOf), new DataModel_yluye("period", Float.valueOf(1.5f)), new DataModel_yluye("spread", valueOf10)))));
        eFZJSEJ efzjsej5 = new eFZJSEJ("trail", "Trail", oq9Xze3p.w1oFEcp8(new jB7M7RyK("repeater", P70L5.VIhQS3(new DataModel_yluye("layout", Float.valueOf(7.0f)), new DataModel_yluye("count", valueOf4), new DataModel_yluye("endScale", Float.valueOf(0.3f)), new DataModel_yluye("endOpacity", valueOf8), new DataModel_yluye("stacking", valueOf), new DataModel_yluye("orient", valueOf))), new jB7M7RyK("repeater_color", LQieKsISC.ADIKda)));
        Float valueOf13 = Float.valueOf(8.0f);
        Map singletonMap = Collections.singletonMap("layout", valueOf13);
        singletonMap.getClass();
        f6rOkeW = oq9Xze3p.w1oFEcp8(efzjsej, efzjsej2, efzjsej3, efzjsej4, new eFZJSEJ("burst", "Burst", oq9Xze3p.w1oFEcp8(new jB7M7RyK("repeater", P70L5.VIhQS3(new DataModel_yluye("layout", valueOf), new DataModel_yluye("count", valueOf2), new DataModel_yluye("stepY", valueOf8), new DataModel_yluye("stepRotation", valueOf8), new DataModel_yluye("stepScale", valueOf), new DataModel_yluye("sourceMode", valueOf10))), new jB7M7RyK("repeater_stagger", P70L5.VIhQS3(new DataModel_yluye("ease", valueOf), new DataModel_yluye("fromScale", valueOf8), new DataModel_yluye("fromOpacity", valueOf8), new DataModel_yluye("order", valueOf8), new DataModel_yluye("spread", valueOf9), new DataModel_yluye("duration", valueOf12))), new jB7M7RyK("repeater", P70L5.VIhQS3(new DataModel_yluye("layout", valueOf10), new DataModel_yluye("count", Float.valueOf(24.0f)), new DataModel_yluye("radius", valueOf8), new DataModel_yluye("orient", valueOf))))), efzjsej5, new eFZJSEJ("fillText", "Fill Text", oq9Xze3p.w1oFEcp8(new jB7M7RyK("repeater", singletonMap), new jB7M7RyK("repeater_stagger", P70L5.VIhQS3(new DataModel_yluye("ease", valueOf), new DataModel_yluye("fromScale", valueOf8), new DataModel_yluye("fromOpacity", valueOf8), new DataModel_yluye("order", valueOf7), new DataModel_yluye("spread", Float.valueOf(1.8f)), new DataModel_yluye("duration", Float.valueOf(0.5f)))), new jB7M7RyK("repeater_color", P70L5.VIhQS3(new DataModel_yluye("mode", valueOf), new DataModel_yluye("cOn", valueOf), new DataModel_yluye("dOn", valueOf))))), new eFZJSEJ("barChart", "Bar Chart", oq9Xze3p.w1oFEcp8(new jB7M7RyK("repeater", P70L5.VIhQS3(new DataModel_yluye("layout", valueOf8), new DataModel_yluye("count", valueOf11), new DataModel_yluye("spacing", Float.valueOf(140.0f)))), new jB7M7RyK("repeater_data", P70L5.VIhQS3(new DataModel_yluye("useRows", valueOf), new DataModel_yluye("header", valueOf), new DataModel_yluye("m1Column", valueOf5), new DataModel_yluye("m1Target", valueOf5), new DataModel_yluye("m1Min", Float.valueOf(0.05f)), new DataModel_yluye("m1Max", valueOf), new DataModel_yluye("m1Auto", valueOf), new DataModel_yluye("m2Column", valueOf10), new DataModel_yluye("m2Target", valueOf6))))), new eFZJSEJ("timeWave", "Time Wave", Timeline_xc1.LjzdkTaiR(new jB7M7RyK("repeater", P70L5.VIhQS3(new DataModel_yluye("layout", valueOf8), new DataModel_yluye("count", valueOf13), new DataModel_yluye("timeOffset", Float.valueOf(0.1f)))))), new eFZJSEJ("iconPlanet", "Icon Planet", oq9Xze3p.w1oFEcp8(new jB7M7RyK("repeater", P70L5.VIhQS3(new DataModel_yluye("layout", valueOf6), new DataModel_yluye("count", valueOf3), new DataModel_yluye("radius", Float.valueOf(350.0f)))), new jB7M7RyK("repeater_randomize", P70L5.VIhQS3(new DataModel_yluye("positionX", valueOf8), new DataModel_yluye("positionY", valueOf8), new DataModel_yluye("rotation", Float.valueOf(15.0f)))))));
    }
}
