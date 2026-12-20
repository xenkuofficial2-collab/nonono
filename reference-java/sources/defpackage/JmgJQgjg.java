package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class JmgJQgjg {
    public static final String AAWjF6fH;
    public static final ObpsH ADIKda;
    public static final String ETXmI;
    public static final List HFMOOd6dn;
    public static final List LyrUgTu;
    public static final String QVd7WzeM;
    public static final List UgSSdblux;
    public static final LinkedHashSet ezDzCv6;
    public static final JmgJQgjg f6rOkeW;
    public static final List l844Z;
    public static final ObpsH pCMOplmOO;
    public static final List ul9uLJUM;
    public static final Set whjgU;
    public static final String yzolvGg;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Float valueOf = Float.valueOf(0.33f);
        JmgJQgjg jmgJQgjg = new JmgJQgjg();
        f6rOkeW = jmgJQgjg;
        Set v1apS = MediaCodec_L8WylxF6.v1apS("repeater_randomize", "repeater_proximity", "repeater_stagger", "repeater_color", "repeater_morph", "repeater_data", "repeater_path");
        whjgU = v1apS;
        ezDzCv6 = MediaCodec_L8WylxF6.QVd7WzeM(v1apS, "repeater");
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Line", "Step", "Grid", "Circle", "Sunflower", "Scatter", "Along Shape", "Trail", "Fill Shape", "Sphere", "Helix", "Grid 3D");
        MediaCodec_L8WylxF6.v1apS(9, 10, 11);
        ul9uLJUM = oq9Xze3p.w1oFEcp8("Scale", "Scale X", "Scale Y", "Position X", "Position Y", "Position Z", "Rotation", "Opacity", "Time Offset (s)", "Color (from column)", "Hide (0 / 1)");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("First to Last", "Last to First", "From Centre", "From Edges", "Random", "From Point", "Direction", "Around");
        l844Z = w1oFEcp82;
        UgSSdblux = oq9Xze3p.w1oFEcp8("Line", "Grid", "Circle", "Sunflower", "Scatter", "Along Shape", "Fill Shape");
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8("source2", "source3", "source4");
        HFMOOd6dn = w1oFEcp83;
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8("Cycle", "Random", "By Order", "Last Copy");
        rNQUL1DZ rnqul1dz = rNQUL1DZ.REPEATER;
        kGSD9xLP kgsd9xlp = new kGSD9xLP("pathLayer", "Path Layer", "Layout", k2pIL3F2.PATH, "layout", MediaCodec_L8WylxF6.O6GpiiET(6));
        k2pIL3F2 k2pil3f2 = k2pIL3F2.VISUAL;
        int i = 48;
        List w1oFEcp85 = oq9Xze3p.w1oFEcp8(kgsd9xlp, new kGSD9xLP("fillLayer", "Shape Layer", "Layout", k2pil3f2, "layout", MediaCodec_L8WylxF6.O6GpiiET(8)), new kGSD9xLP((String) w1oFEcp83.get(0), "Source 2", "Sources", k2pil3f2, i), new kGSD9xLP((String) w1oFEcp83.get(1), "Source 3", "Sources", k2pil3f2, i), new kGSD9xLP((String) w1oFEcp83.get(2), "Source 4", "Sources", k2pil3f2, i));
        List w1oFEcp86 = oq9Xze3p.w1oFEcp8(ul9uLJUM(jmgJQgjg, "layout", "Layout", w1oFEcp8, 2, "Layout", null, 32), AAWjF6fH(jmgJQgjg, "count", "Copies", 8.0f, 1.0f, 1024.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", Arrays.copyOf(new int[]{0, 1, 3, 4, 5, 6, 7, 9, 10}, 9)), null, 2720), AAWjF6fH(jmgJQgjg, "spacing", "Spacing", 150.0f, TimelineKeyframeEngine.ezDzCv6, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 0, 8), null, 2976), AAWjF6fH(jmgJQgjg, "angle", "Angle", TimelineKeyframeEngine.ezDzCv6, -360.0f, 360.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 0), null, 2464), AAWjF6fH(jmgJQgjg, "stepX", "Move Each Copy X", 120.0f, -4000.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 1), null, 2976), AAWjF6fH(jmgJQgjg, "stepY", "Move Each Copy Y", TimelineKeyframeEngine.ezDzCv6, -4000.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 1), null, 2976), AAWjF6fH(jmgJQgjg, "stepRotation", "Rotate Each Copy", 15.0f, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 1), null, 2464), AAWjF6fH(jmgJQgjg, "stepScale", "Scale Each Copy", 0.9f, 0.1f, 2.0f, 100.0f, "Layout", 0, ETXmI("layout", 1), null, 2944), AAWjF6fH(jmgJQgjg, "anchorX", "Step Anchor X", TimelineKeyframeEngine.ezDzCv6, -4000.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 1), null, 2976), AAWjF6fH(jmgJQgjg, "anchorY", "Step Anchor Y", TimelineKeyframeEngine.ezDzCv6, -4000.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 1), null, 2976), AAWjF6fH(jmgJQgjg, "stepOffset", "Step Offset", TimelineKeyframeEngine.ezDzCv6, -100.0f, 100.0f, 10.0f, "Layout", 1, ETXmI("layout", 1), null, 2816), AAWjF6fH(jmgJQgjg, "columns", "Columns", 5.0f, 1.0f, 100.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 2, 11), null, 2720), AAWjF6fH(jmgJQgjg, "rows", "Rows", 5.0f, 1.0f, 100.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 2, 11), null, 2720), AAWjF6fH(jmgJQgjg, "cellX", "Cell Width", 150.0f, 1.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 2, 11), null, 2976), AAWjF6fH(jmgJQgjg, "cellY", "Cell Height", 150.0f, 1.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 2, 11), null, 2976), jmgJQgjg.f6rOkeW("brick", "Offset Rows", false, "Layout", ETXmI("layout", 2)), AAWjF6fH(jmgJQgjg, "radius", "Radius", 300.0f, TimelineKeyframeEngine.ezDzCv6, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 3, 9, 10), null, 2976), AAWjF6fH(jmgJQgjg, "rings", "Rings", 1.0f, 1.0f, 20.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 3), null, 2720), AAWjF6fH(jmgJQgjg, "sweep", "Sweep", 360.0f, 1.0f, 360.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 3), null, 2976), AAWjF6fH(jmgJQgjg, "spread", "Spread", 30.0f, 1.0f, 400.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 4), null, 2976), AAWjF6fH(jmgJQgjg, "spiralAngle", "Spiral Angle", 137.5f, 120.0f, 150.0f, 10.0f, "Layout", 1, ETXmI("layout", 4), null, 2816), AAWjF6fH(jmgJQgjg, "seed", "Seed", 1.0f, TimelineKeyframeEngine.ezDzCv6, 9999.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 5), null, 2720), AAWjF6fH(jmgJQgjg, "areaX", "Area Width", 800.0f, TimelineKeyframeEngine.ezDzCv6, 8000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 5), null, 2976), AAWjF6fH(jmgJQgjg, "areaY", "Area Height", 800.0f, TimelineKeyframeEngine.ezDzCv6, 8000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 5), null, 2976), AAWjF6fH(jmgJQgjg, "pathOffset", "Path Offset", TimelineKeyframeEngine.ezDzCv6, -10.0f, 10.0f, 100.0f, "Layout", 0, ETXmI("layout", 6), null, 2944), AAWjF6fH(jmgJQgjg, "pathSpeed", "Path Speed (laps/s)", TimelineKeyframeEngine.ezDzCv6, -10.0f, 10.0f, 100.0f, "Layout", 2, ETXmI("layout", 6), null, 2816), AAWjF6fH(jmgJQgjg, "trailDelay", "Delay (frames)", 3.0f, 1.0f, 60.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 7), null, 2720), AAWjF6fH(jmgJQgjg, "fillThreshold", "Alpha Threshold", 0.5f, 0.01f, 1.0f, 100.0f, "Layout", 0, ETXmI("layout", 8), null, 2944), jmgJQgjg.f6rOkeW("orient", "Orient Copies", false, "Layout", ETXmI("layout", 3, 4, 6, 7, 9, 10)), AAWjF6fH(jmgJQgjg, "startScale", "Start Scale", 1.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, "Copies", 0, null, null, 3968), AAWjF6fH(jmgJQgjg, "endScale", "End Scale", 1.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, "Copies", 0, null, null, 3968), AAWjF6fH(jmgJQgjg, "startOpacity", "Start Opacity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, "Copies", 0, null, null, 3968), AAWjF6fH(jmgJQgjg, "endOpacity", "End Opacity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, "Copies", 0, null, null, 3968), AAWjF6fH(jmgJQgjg, "twist", "Twist", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "Copies", 0, null, null, 3488), ul9uLJUM(jmgJQgjg, "rampBy", "Ramp By", oq9Xze3p.w1oFEcp8("Copy Order", "Distance from Centre"), 0, "Copies", null, 32), ul9uLJUM(jmgJQgjg, "stacking", "Stacking", oq9Xze3p.w1oFEcp8("Last on Top", "First on Top", "Biggest on Top"), 0, "Copies", null, 32), ul9uLJUM(jmgJQgjg, "sourceMode", "Source Mode", w1oFEcp84, 0, "Sources", null, 32), ezDzCv6("sourceOrder", "Source Order", w1oFEcp82, 0, "Sources", ETXmI("sourceMode", 2)), AAWjF6fH(jmgJQgjg, "sourceOrderAngle", "Source Order Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "Sources", 0, ETXmI("sourceOrder", 6, 7), null, 2464), AAWjF6fH(jmgJQgjg, "sourceSeed", "Source Seed", 1.0f, TimelineKeyframeEngine.ezDzCv6, 9999.0f, TimelineKeyframeEngine.ezDzCv6, "Sources", 0, ETXmI("sourceMode", 1), null, 2720), AAWjF6fH(jmgJQgjg, "timeOffset", "Time Offset (s)", TimelineKeyframeEngine.ezDzCv6, -10.0f, 10.0f, 100.0f, "Time", 2, null, null, 3840), ul9uLJUM(jmgJQgjg, "timeOrder", "Time Order", w1oFEcp82, 0, "Time", null, 32), AAWjF6fH(jmgJQgjg, "timeOrderAngle", "Time Order Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "Time", 0, ETXmI("timeOrder", 6, 7), null, 2464), AAWjF6fH(jmgJQgjg, "timeSeed", "Time Seed", 1.0f, TimelineKeyframeEngine.ezDzCv6, 9999.0f, TimelineKeyframeEngine.ezDzCv6, "Time", 0, ETXmI("timeOrder", 4), null, 2720), ul9uLJUM(jmgJQgjg, "timeEdge", "Outside Layer Time", oq9Xze3p.w1oFEcp8("Hold", "Loop", "Hide"), 0, "Time", null, 32), whjgU(jmgJQgjg, "sharp", "Sharp Copies", false, "Copies", 16), AAWjF6fH(jmgJQgjg, "helixTurns", "Turns", 3.0f, 0.1f, 50.0f, 10.0f, "Layout", 1, ETXmI("layout", 10), null, 2816), AAWjF6fH(jmgJQgjg, "helixHeight", "Height", 600.0f, -8000.0f, 8000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 10), null, 2976), AAWjF6fH(jmgJQgjg, "layers", "Layers", 3.0f, 1.0f, 100.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 11), null, 2720), AAWjF6fH(jmgJQgjg, "cellZ", "Cell Depth", 150.0f, 1.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Layout", 0, ETXmI("layout", 11), null, 2976), AAWjF6fH(jmgJQgjg, "turnX", "Turn X", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "3D", 0, null, null, 3488), AAWjF6fH(jmgJQgjg, "turnY", "Turn Y", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "3D", 0, null, null, 3488), AAWjF6fH(jmgJQgjg, "depthScale", "Depth Scale (2D layer)", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, "3D", 0, null, null, 3968));
        List w1oFEcp87 = oq9Xze3p.w1oFEcp8(new X9vc8t("Move Each Copy", "stepX", "stepY"), new X9vc8t("Step Anchor", "anchorX", "anchorY"), new X9vc8t("Cell Size", "cellX", "cellY"), new X9vc8t("Area", "areaX", "areaY"));
        Float valueOf2 = Float.valueOf(1.0f);
        Map VIhQS3 = P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("sharp", valueOf2));
        DataModel_yluye LjzdkTaiR = MediaCodec_L8WylxF6.LjzdkTaiR("layout", valueOf2);
        DataModel_yluye LjzdkTaiR2 = MediaCodec_L8WylxF6.LjzdkTaiR("count", Float.valueOf(12.0f));
        DataModel_yluye LjzdkTaiR3 = MediaCodec_L8WylxF6.LjzdkTaiR("stepX", Float.valueOf(120.0f));
        Float valueOf3 = Float.valueOf(20.0f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("classic", "Classic Step", P70L5.VIhQS3(LjzdkTaiR, LjzdkTaiR2, LjzdkTaiR3, MediaCodec_L8WylxF6.LjzdkTaiR("stepRotation", valueOf3), MediaCodec_L8WylxF6.LjzdkTaiR("stepScale", Float.valueOf(0.92f)), MediaCodec_L8WylxF6.LjzdkTaiR("startOpacity", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("endOpacity", Float.valueOf(0.2f))));
        Float valueOf4 = Float.valueOf(2.0f);
        DataModel_yluye LjzdkTaiR4 = MediaCodec_L8WylxF6.LjzdkTaiR("layout", valueOf4);
        Float valueOf5 = Float.valueOf(7.0f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("grid", "Grid", P70L5.VIhQS3(LjzdkTaiR4, MediaCodec_L8WylxF6.LjzdkTaiR("columns", valueOf5), MediaCodec_L8WylxF6.LjzdkTaiR("rows", valueOf5)));
        Float valueOf6 = Float.valueOf(3.0f);
        uhcXuDzt0 uhcxudzt03 = new uhcXuDzt0("ring", "Ring", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("layout", valueOf6), MediaCodec_L8WylxF6.LjzdkTaiR("count", Float.valueOf(24.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf2)));
        Float valueOf7 = Float.valueOf(4.0f);
        uhcXuDzt0 uhcxudzt04 = new uhcXuDzt0("sunflower", "Sunflower", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("layout", valueOf7), MediaCodec_L8WylxF6.LjzdkTaiR("count", Float.valueOf(300.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("rampBy", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("startScale", Float.valueOf(0.35f)), MediaCodec_L8WylxF6.LjzdkTaiR("endScale", Float.valueOf(1.15f))));
        Float valueOf8 = Float.valueOf(5.0f);
        DataModel_yluye LjzdkTaiR5 = MediaCodec_L8WylxF6.LjzdkTaiR("layout", valueOf8);
        Float valueOf9 = Float.valueOf(60.0f);
        uhcXuDzt0 uhcxudzt05 = new uhcXuDzt0("scatter", "Scatter", P70L5.VIhQS3(LjzdkTaiR5, MediaCodec_L8WylxF6.LjzdkTaiR("count", valueOf9)));
        DataModel_yluye LjzdkTaiR6 = MediaCodec_L8WylxF6.LjzdkTaiR("layout", valueOf5);
        DataModel_yluye LjzdkTaiR7 = MediaCodec_L8WylxF6.LjzdkTaiR("count", valueOf3);
        DataModel_yluye LjzdkTaiR8 = MediaCodec_L8WylxF6.LjzdkTaiR("endScale", Float.valueOf(0.3f));
        Float valueOf10 = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        uhcXuDzt0 uhcxudzt06 = new uhcXuDzt0("trail", "Fading Trail", P70L5.VIhQS3(LjzdkTaiR6, LjzdkTaiR7, LjzdkTaiR8, MediaCodec_L8WylxF6.LjzdkTaiR("endOpacity", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("stacking", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf2)));
        Float valueOf11 = Float.valueOf(6.0f);
        pCMOplmOO = new ObpsH("repeater", "Repeater", "Repeater", w1oFEcp86, null, VIhQS3, null, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, w1oFEcp87, null, w1oFEcp85, null, rnqul1dz, oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, uhcxudzt03, uhcxudzt04, uhcxudzt05, uhcxudzt06, new uhcXuDzt0("along", "Along Shape", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("layout", valueOf11), MediaCodec_L8WylxF6.LjzdkTaiR("count", Float.valueOf(30.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf2))), new uhcXuDzt0("sphere", "Sphere", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("layout", Float.valueOf(9.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("count", Float.valueOf(80.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("radius", Float.valueOf(350.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf10))), new uhcXuDzt0("helix", "Helix", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("layout", Float.valueOf(10.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("count", valueOf9), MediaCodec_L8WylxF6.LjzdkTaiR("radius", Float.valueOf(250.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("helixTurns", valueOf6), MediaCodec_L8WylxF6.LjzdkTaiR("helixHeight", Float.valueOf(700.0f)))), new uhcXuDzt0("wave", "Time Wave", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("layout", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("count", Float.valueOf(8.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("timeOffset", Float.valueOf(0.1f))))), null, null, 0, null, null, null, 117006288);
        rNQUL1DZ rnqul1dz2 = rNQUL1DZ.REPEATER_MODIFIER;
        List w1oFEcp88 = oq9Xze3p.w1oFEcp8(ul9uLJUM(jmgJQgjg, "pattern", "Pattern", oq9Xze3p.w1oFEcp8("Each Copy", "Smooth Waves", "Along Order"), 0, null, null, 48), AAWjF6fH(jmgJQgjg, "positionX", "Position X", 40.0f, TimelineKeyframeEngine.ezDzCv6, 4000.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 4064), AAWjF6fH(jmgJQgjg, "positionY", "Position Y", 40.0f, TimelineKeyframeEngine.ezDzCv6, 4000.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 4064), AAWjF6fH(jmgJQgjg, "rotation", "Rotation", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 360.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 4064), AAWjF6fH(jmgJQgjg, "scale", "Scale", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, 0, null, null, 4032), AAWjF6fH(jmgJQgjg, "opacity", "Opacity", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, 0, null, null, 4032), AAWjF6fH(jmgJQgjg, "waveSize", "Wave Size", 400.0f, 10.0f, 5000.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("pattern", 1), null, 3040), AAWjF6fH(jmgJQgjg, "waveLength", "Wave Length (copies)", 10.0f, 1.0f, 500.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("pattern", 2), null, 3040), AAWjF6fH(jmgJQgjg, "speed", "Speed", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10.0f, 100.0f, "Timing", 2, null, null, 3840), AAWjF6fH(jmgJQgjg, "evolution", "Evolution", TimelineKeyframeEngine.ezDzCv6, -1000.0f, 1000.0f, 100.0f, "Timing", 2, null, null, 3840), AAWjF6fH(jmgJQgjg, "loop", "Loop (s)", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 60.0f, 10.0f, "Timing", 1, null, null, 3840), AAWjF6fH(jmgJQgjg, "seed", "Seed", 1.0f, TimelineKeyframeEngine.ezDzCv6, 9999.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 3808), AAWjF6fH(jmgJQgjg, "positionZ", "Position Z", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4000.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 4064), AAWjF6fH(jmgJQgjg, "rotationX", "Rotation X", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 360.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 4064), AAWjF6fH(jmgJQgjg, "rotationY", "Rotation Y", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 360.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 4064));
        uhcXuDzt0 uhcxudzt07 = new uhcXuDzt0("scatter", "Scatter", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("positionX", Float.valueOf(40.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("positionY", Float.valueOf(40.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("rotation", Float.valueOf(30.0f))));
        uhcXuDzt0 uhcxudzt08 = new uhcXuDzt0("wiggle", "Wiggle", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("positionX", valueOf3), MediaCodec_L8WylxF6.LjzdkTaiR("positionY", valueOf3), MediaCodec_L8WylxF6.LjzdkTaiR("rotation", Float.valueOf(15.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("speed", valueOf4)));
        uhcXuDzt0 uhcxudzt09 = new uhcXuDzt0("flow", "Flow", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("pattern", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("positionX", valueOf9), MediaCodec_L8WylxF6.LjzdkTaiR("positionY", valueOf9), MediaCodec_L8WylxF6.LjzdkTaiR("rotation", Float.valueOf(25.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("speed", Float.valueOf(0.4f))));
        DataModel_yluye LjzdkTaiR9 = MediaCodec_L8WylxF6.LjzdkTaiR("positionX", valueOf10);
        DataModel_yluye LjzdkTaiR10 = MediaCodec_L8WylxF6.LjzdkTaiR("positionY", valueOf10);
        DataModel_yluye LjzdkTaiR11 = MediaCodec_L8WylxF6.LjzdkTaiR("opacity", Float.valueOf(0.8f));
        Float valueOf12 = Float.valueOf(1.5f);
        ADIKda = new ObpsH("repeater_randomize", "Randomize", "Repeater", w1oFEcp88, null, null, null, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, rnqul1dz2, oq9Xze3p.w1oFEcp8(uhcxudzt07, uhcxudzt08, uhcxudzt09, new uhcXuDzt0("twinkle", "Twinkle", P70L5.VIhQS3(LjzdkTaiR9, LjzdkTaiR10, LjzdkTaiR11, MediaCodec_L8WylxF6.LjzdkTaiR("speed", valueOf12)))), null, null, 0, null, null, null, 117047280);
        AAWjF6fH = "shape";
        QVd7WzeM = "falloff";
        ETXmI = "combine";
        yzolvGg = "Response";
        List LjzdkTaiR12 = Timeline_xc1.LjzdkTaiR(new kGSD9xLP("followLayer", "Follow Layer", null, k2pIL3F2.TRANSFORM, 48));
        List w1oFEcp89 = oq9Xze3p.w1oFEcp8(AAWjF6fH(jmgJQgjg, "pointX", "Point X", TimelineKeyframeEngine.ezDzCv6, -20000.0f, 20000.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 4064), AAWjF6fH(jmgJQgjg, "pointY", "Point Y", TimelineKeyframeEngine.ezDzCv6, -20000.0f, 20000.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 4064), ul9uLJUM(jmgJQgjg, "shape", "Shape", oq9Xze3p.w1oFEcp8("Circle", "Band"), 0, null, null, 48), AAWjF6fH(jmgJQgjg, "bandAngle", "Band Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("shape", 1), null, 2528), ul9uLJUM(jmgJQgjg, "falloff", "Falloff", oq9Xze3p.w1oFEcp8("Smooth", "Linear", "Hard", "Everywhere"), 0, null, null, 48), AAWjF6fH(jmgJQgjg, "radius", "Radius", 300.0f, TimelineKeyframeEngine.ezDzCv6, 10000.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("falloff", 0, 1, 2), null, 3040), whjgU(jmgJQgjg, "invert", "Affect Far Copies", false, null, 24), AAWjF6fH(jmgJQgjg, "scale", "Scale", 2.0f, TimelineKeyframeEngine.ezDzCv6, 10.0f, 100.0f, "Response", 0, ETXmI("combine", 0), null, 2944), AAWjF6fH(jmgJQgjg, "push", "Push", TimelineKeyframeEngine.ezDzCv6, -4000.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Response", 0, ETXmI("combine", 0), null, 2976), AAWjF6fH(jmgJQgjg, "rotate", "Rotate", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "Response", 0, ETXmI("combine", 0), null, 2464), AAWjF6fH(jmgJQgjg, "opacity", "Opacity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, "Response", 0, ETXmI("combine", 0), null, 2944), AAWjF6fH(jmgJQgjg, "face", "Turn to Face Point", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, "Response", 0, ETXmI("combine", 0), null, 2944), AAWjF6fH(jmgJQgjg, "faceAngle", "Face Angle", TimelineKeyframeEngine.ezDzCv6, -180.0f, 180.0f, TimelineKeyframeEngine.ezDzCv6, "Response", 0, ETXmI("combine", 0), null, 2976));
        List QVd7WzeM2 = jmgJQgjg.QVd7WzeM("tint", "Tint", 0.11f, 0.73f, 0.33f, "Response");
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(QVd7WzeM2, 10));
        Iterator it = QVd7WzeM2.iterator();
        while (it.hasNext()) {
            arrayList.add(uPO8W.f6rOkeW((uPO8W) it.next(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, ETXmI, MediaCodec_L8WylxF6.O6GpiiET(0), 8191));
        }
        ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList, w1oFEcp89);
        JmgJQgjg jmgJQgjg2 = f6rOkeW;
        String str = yzolvGg;
        String str2 = ETXmI;
        List list = null;
        Map map = null;
        Map map2 = null;
        bS5Un bs5un = null;
        float f = TimelineKeyframeEngine.ezDzCv6;
        wJmQWKH wjmqwkh = null;
        List list2 = null;
        UI_uv0 uv0Var = null;
        MediaCodec_y40 y40Var = null;
        String str3 = null;
        String str4 = null;
        int i2 = 0;
        YngGl yngGl = null;
        LinkedHashSet linkedHashSet = null;
        String str5 = "repeater_proximity";
        String str6 = "Proximity";
        String str7 = "Repeater";
        ObpsH obpsH = new ObpsH(str5, str6, str7, BVWVeKmIb.UwABhz(oq9Xze3p.w1oFEcp8(jmgJQgjg2.f6rOkeW("tintOn", "Tint On", false, str, ETXmI(str2, 0)), ul9uLJUM(jmgJQgjg2, str2, "Combine", oq9Xze3p.w1oFEcp8("Stack", "Merge With Above"), 0, null, null, 48)), UwABhz), list, map, map2, bs5un, f, wjmqwkh, Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Tint", "tintR", "tintG", "tintB", "tintOn", TimelineKeyframeEngine.ezDzCv6, null, str2, MediaCodec_L8WylxF6.O6GpiiET(0), 224)), list2, Timeline_xc1.LjzdkTaiR(new X9vc8t("Point", "pointX", "pointY")), uv0Var, LjzdkTaiR12, y40Var, rnqul1dz2, oq9Xze3p.w1oFEcp8(new uhcXuDzt0("magnet", "Magnet", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("scale", Float.valueOf(2.8f)), MediaCodec_L8WylxF6.LjzdkTaiR("push", Float.valueOf(36.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("radius", Float.valueOf(270.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("tintOn", valueOf2))), new uhcXuDzt0("repel", "Repel", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("scale", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("push", Float.valueOf(160.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("radius", Float.valueOf(300.0f)))), new uhcXuDzt0("spotlight", "Spotlight", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("scale", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("opacity", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("invert", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("radius", Float.valueOf(350.0f)))), new uhcXuDzt0("face", "Face Point", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("scale", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR(QVd7WzeM, valueOf6), MediaCodec_L8WylxF6.LjzdkTaiR("face", valueOf2))), new uhcXuDzt0("wipe", "Wipe", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR(AAWjF6fH, valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("scale", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("radius", Float.valueOf(200.0f))))), str3, str4, i2, yngGl, linkedHashSet, null, 133781488);
        int[] iArr = {0, 1, 2};
        rNQUL1DZ rnqul1dz3 = rNQUL1DZ.REPEATER_MODIFIER;
        uPO8W ul9uLJUM2 = ul9uLJUM(jmgJQgjg2, "play", "Play", oq9Xze3p.w1oFEcp8("In", "Out", "In then Out", "By Progress", "Loop"), 0, null, null, 48);
        List list3 = l844Z;
        EffectDef_bnwYWoiN bnwywoin = null;
        List list4 = null;
        Map map3 = null;
        Map map4 = null;
        bS5Un bs5un2 = null;
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        wJmQWKH wjmqwkh2 = null;
        List list5 = null;
        UI_uv0 uv0Var2 = null;
        List list6 = null;
        MediaCodec_y40 y40Var2 = null;
        String str8 = null;
        int i3 = 0;
        String str9 = "repeater_stagger";
        String str10 = "Stagger";
        String str11 = "Repeater";
        Object[] objArr = null == true ? 1 : 0;
        ObpsH obpsH2 = new ObpsH(str9, str10, str11, oq9Xze3p.w1oFEcp8(ul9uLJUM2, ul9uLJUM(jmgJQgjg2, "order", "Order", list3, 0, null, null, 48), AAWjF6fH(jmgJQgjg2, "orderAngle", "Order Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("order", 6, 7), null, 2528), AAWjF6fH(jmgJQgjg2, "seed", "Seed", 1.0f, TimelineKeyframeEngine.ezDzCv6, 9999.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("order", 4), null, 2784), AAWjF6fH(jmgJQgjg2, "delay", "Delay (s)", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 600.0f, 100.0f, null, 2, ETXmI("play", Arrays.copyOf(iArr, 3)), null, 2880), AAWjF6fH(jmgJQgjg2, "duration", "Duration (s)", 0.5f, 0.01f, 60.0f, 100.0f, null, 2, ETXmI("play", Arrays.copyOf(iArr, 3)), null, 2880), AAWjF6fH(jmgJQgjg2, "spread", "Spread (s)", 1.0f, TimelineKeyframeEngine.ezDzCv6, 600.0f, 100.0f, null, 2, ETXmI("play", 0, 1, 2, 4), null, 2880), AAWjF6fH(jmgJQgjg2, "progress", "Progress", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, 0, ETXmI("play", 3), null, 3008), AAWjF6fH(jmgJQgjg2, "window", "Window", 0.3f, 0.01f, 1.0f, 100.0f, null, 0, ETXmI("play", 3), null, 3008), AAWjF6fH(jmgJQgjg2, "period", "Period (s)", 1.0f, 0.05f, 60.0f, 100.0f, null, 2, ETXmI("play", 4), null, 2880), AAWjF6fH(jmgJQgjg2, "fromX", "From X", TimelineKeyframeEngine.ezDzCv6, -4000.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Animate From", 0, null, null, 4000), AAWjF6fH(jmgJQgjg2, "fromY", "From Y", TimelineKeyframeEngine.ezDzCv6, -4000.0f, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Animate From", 0, null, null, 4000), AAWjF6fH(jmgJQgjg2, "fromRotation", "From Rotation", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "Animate From", 0, null, null, 3488), AAWjF6fH(jmgJQgjg2, "fromScale", "From Scale", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10.0f, 100.0f, "Animate From", 0, null, null, 3968), AAWjF6fH(jmgJQgjg2, "fromOpacity", "From Opacity", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, "Animate From", 0, null, null, 3968), ul9uLJUM(jmgJQgjg2, "ease", "Ease", oq9Xze3p.w1oFEcp8("Smooth", "Overshoot", "Bounce", "Linear"), 0, null, ETXmI("play", 0, 1, 2, 3), 16), AAWjF6fH(jmgJQgjg2, "fromZ", "From Z", TimelineKeyframeEngine.ezDzCv6, -8000.0f, 8000.0f, TimelineKeyframeEngine.ezDzCv6, "Animate From", 0, null, null, 4000)), list4, map3, map4, bs5un2, f2, wjmqwkh2, null, list5, Timeline_xc1.LjzdkTaiR(new X9vc8t("From Offset", "fromX", "fromY")), uv0Var2, list6, y40Var2, rnqul1dz3, oq9Xze3p.w1oFEcp8(new uhcXuDzt0("pop", "Pop", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("ease", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("fromScale", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("fromOpacity", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("order", valueOf4))), new uhcXuDzt0("spin", "Spin", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("fromRotation", Float.valueOf(-180.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("fromScale", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("fromOpacity", valueOf2))), new uhcXuDzt0("drop", "Drop", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("ease", valueOf4), MediaCodec_L8WylxF6.LjzdkTaiR("fromY", Float.valueOf(-160.0f)), MediaCodec_L8WylxF6.LjzdkTaiR("fromScale", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("fromOpacity", valueOf10))), new uhcXuDzt0("fadeUp", "Fade Up", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("fromY", valueOf9), MediaCodec_L8WylxF6.LjzdkTaiR("fromScale", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("fromOpacity", valueOf10))), new uhcXuDzt0("pulse", "Pulse", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("play", valueOf7), MediaCodec_L8WylxF6.LjzdkTaiR("fromScale", Float.valueOf(1.4f)), MediaCodec_L8WylxF6.LjzdkTaiR("fromOpacity", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("period", Float.valueOf(1.2f)))), new uhcXuDzt0("ripple", "Ripple", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("play", valueOf7), MediaCodec_L8WylxF6.LjzdkTaiR("order", valueOf8), MediaCodec_L8WylxF6.LjzdkTaiR("fromScale", Float.valueOf(0.4f)), MediaCodec_L8WylxF6.LjzdkTaiR("fromOpacity", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("period", valueOf12), MediaCodec_L8WylxF6.LjzdkTaiR("spread", valueOf6)))), str4, str8, i3, null == true ? 1 : 0, objArr, bnwywoin, 117039088);
        ArrayList UwABhz2 = BVWVeKmIb.UwABhz(jmgJQgjg2.QVd7WzeM("d", "Color D", 1.0f, 0.18f, 0.33f, null), BVWVeKmIb.UwABhz(Timeline_xc1.LjzdkTaiR(whjgU(jmgJQgjg2, "cOn", "Color C On", false, null, 24)), BVWVeKmIb.UwABhz(jmgJQgjg2.QVd7WzeM("c", "Color C", 0.37f, 0.36f, 0.9f, null), BVWVeKmIb.UwABhz(jmgJQgjg2.QVd7WzeM("Ads_b", "Color B", 0.39f, 0.82f, 1.0f, null), BVWVeKmIb.UwABhz(jmgJQgjg2.QVd7WzeM("a", "Color A", 0.11f, 0.73f, 0.33f, null), oq9Xze3p.w1oFEcp8(ul9uLJUM(jmgJQgjg2, "mode", "Mode", oq9Xze3p.w1oFEcp8("Gradient", "Random Pick", "Cycle"), 0, null, null, 48), ul9uLJUM(jmgJQgjg2, "source", "Source", list3, 0, null, ETXmI("mode", 0), 16), AAWjF6fH(jmgJQgjg2, "orderAngle", "Order Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("source", 6, 7), null, 2528)))))));
        List list7 = null;
        Object[] objArr2 = null == true ? 1 : 0;
        ObpsH obpsH3 = new ObpsH("repeater_color", "Color Copies", "Repeater", BVWVeKmIb.UwABhz(oq9Xze3p.w1oFEcp8(whjgU(jmgJQgjg2, "dOn", "Color D On", false, null, 24), AAWjF6fH(jmgJQgjg2, "shift", "Shift", TimelineKeyframeEngine.ezDzCv6, -10.0f, 10.0f, 100.0f, null, 0, ETXmI("mode", 0, 2), null, 3008), AAWjF6fH(jmgJQgjg2, "seed", "Seed", 1.0f, TimelineKeyframeEngine.ezDzCv6, 9999.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 3808), ul9uLJUM(jmgJQgjg2, "blend", "Blend", oq9Xze3p.w1oFEcp8("Multiply", "Replace"), 0, null, null, 48), AAWjF6fH(jmgJQgjg2, "amount", "Amount", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, 0, null, null, 4032)), UwABhz2), list4, map3, map4, bs5un2, f2, wjmqwkh2, oq9Xze3p.w1oFEcp8(new ka4UsLT1M("Color A", "aR", "aG", "aB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008), new ka4UsLT1M("Color B", "bR", "bG", "bB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008), new ka4UsLT1M("Color C", "cR", "cG", "cB", "cOn", TimelineKeyframeEngine.ezDzCv6, null, null, null, 992), new ka4UsLT1M("Color D", "dR", "dG", "dB", "dOn", TimelineKeyframeEngine.ezDzCv6, null, null, null, 992)), list5, list7, uv0Var2, list6, y40Var2, rnqul1dz3, oq9Xze3p.w1oFEcp8(new uhcXuDzt0("twoTone", "Two-Tone", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("aR", Float.valueOf(0.11f)), MediaCodec_L8WylxF6.LjzdkTaiR("aG", Float.valueOf(0.73f)), MediaCodec_L8WylxF6.LjzdkTaiR("aB", valueOf), MediaCodec_L8WylxF6.LjzdkTaiR("bR", Float.valueOf(0.39f)), MediaCodec_L8WylxF6.LjzdkTaiR("bG", Float.valueOf(0.82f)), MediaCodec_L8WylxF6.LjzdkTaiR("bB", valueOf2))), new uhcXuDzt0("rainbow", "Rainbow", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("mode", valueOf4), MediaCodec_L8WylxF6.LjzdkTaiR("aR", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("aG", Float.valueOf(0.18f)), MediaCodec_L8WylxF6.LjzdkTaiR("aB", valueOf), MediaCodec_L8WylxF6.LjzdkTaiR("bR", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("bG", Float.valueOf(0.8f)), MediaCodec_L8WylxF6.LjzdkTaiR("bB", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("cR", Float.valueOf(0.11f)), MediaCodec_L8WylxF6.LjzdkTaiR("cG", Float.valueOf(0.73f)), MediaCodec_L8WylxF6.LjzdkTaiR("cB", valueOf), MediaCodec_L8WylxF6.LjzdkTaiR("cOn", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("dR", Float.valueOf(0.37f)), MediaCodec_L8WylxF6.LjzdkTaiR("dG", Float.valueOf(0.36f)), MediaCodec_L8WylxF6.LjzdkTaiR("dB", Float.valueOf(0.9f)), MediaCodec_L8WylxF6.LjzdkTaiR("dOn", valueOf2))), new uhcXuDzt0("palette", "Random Palette", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("mode", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("cOn", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("dOn", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("blend", valueOf2)))), str4, str8, i3, null == true ? 1 : 0, objArr2, bnwywoin, 133822448);
        k2pIL3F2 k2pil3f22 = k2pIL3F2.PATH;
        List w1oFEcp810 = oq9Xze3p.w1oFEcp8(new kGSD9xLP("pathLayer", "Path Layer", null, k2pil3f22, "target", MediaCodec_L8WylxF6.O6GpiiET(5)), new kGSD9xLP("fillLayer", "Shape Layer", null, k2pIL3F2.VISUAL, "target", MediaCodec_L8WylxF6.O6GpiiET(6)));
        List list8 = null;
        Object[] objArr3 = null == true ? 1 : 0;
        ObpsH obpsH4 = new ObpsH("repeater_morph", "Morph Layout", "Repeater", oq9Xze3p.w1oFEcp8(ul9uLJUM(jmgJQgjg2, "target", "Target", UgSSdblux, 2, null, null, 48), AAWjF6fH(jmgJQgjg2, "amount", "Amount", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, 0, null, null, 4032), AAWjF6fH(jmgJQgjg2, "wave", "Wave", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, 0, null, null, 4032), ul9uLJUM(jmgJQgjg2, "order", "Order", list3, 0, null, null, 48), AAWjF6fH(jmgJQgjg2, "orderAngle", "Order Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("order", 6, 7), null, 2528), AAWjF6fH(jmgJQgjg2, "size", "Size", 600.0f, 1.0f, 8000.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("target", 0, 1, 2, 3, 4), null, 3040), AAWjF6fH(jmgJQgjg2, "angle", "Angle", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("target", 0), null, 2528), AAWjF6fH(jmgJQgjg2, "rings", "Rings", 1.0f, 1.0f, 20.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, ETXmI("target", 2), null, 2784), AAWjF6fH(jmgJQgjg2, "seed", "Seed", 1.0f, TimelineKeyframeEngine.ezDzCv6, 9999.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 3808)), list4, map3, map4, bs5un2, f2, wjmqwkh2, list8, list5, list7, uv0Var2, w1oFEcp810, y40Var2, rnqul1dz3, oq9Xze3p.w1oFEcp8(new uhcXuDzt0("toCircle", "To Circle", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("target", valueOf4), MediaCodec_L8WylxF6.LjzdkTaiR("wave", Float.valueOf(0.7f)))), new uhcXuDzt0("toLine", "To Line", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("target", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("wave", Float.valueOf(0.5f)))), new uhcXuDzt0("toSunflower", "To Sunflower", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("target", valueOf6), MediaCodec_L8WylxF6.LjzdkTaiR("wave", Float.valueOf(0.6f))))), str4, str8, i3, null == true ? 1 : 0, objArr3, bnwywoin, 133791728);
        ArrayList UwABhz3 = BVWVeKmIb.UwABhz(jmgJQgjg2.l844Z(3, 0, 7, TimelineKeyframeEngine.ezDzCv6, 1.0f), BVWVeKmIb.UwABhz(jmgJQgjg2.l844Z(2, 0, 9, TimelineKeyframeEngine.ezDzCv6, 1.0f), BVWVeKmIb.UwABhz(jmgJQgjg2.l844Z(1, 2, 2, 0.05f, 1.0f), oq9Xze3p.w1oFEcp8(whjgU(jmgJQgjg2, "useRows", "Copies = Rows", true, null, 24), whjgU(jmgJQgjg2, "header", "First Row = Names", true, null, 24), AAWjF6fH(jmgJQgjg2, "rowOffset", "Start Row", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 100000.0f, TimelineKeyframeEngine.ezDzCv6, null, 0, null, null, 3808)))));
        String str12 = "repeater_data";
        String str13 = "Data";
        String str14 = "Repeater";
        Object[] objArr4 = null == true ? 1 : 0;
        ObpsH obpsH5 = new ObpsH(str12, str13, str14, BVWVeKmIb.UwABhz(jmgJQgjg2.l844Z(4, 0, 6, TimelineKeyframeEngine.ezDzCv6, 360.0f), UwABhz3), list4, map3, map4, bs5un2, f2, wjmqwkh2, list8, list5, list7, uv0Var2, null, y40Var2, rnqul1dz3, oq9Xze3p.w1oFEcp8(new uhcXuDzt0("bars", "Bar Chart", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("m1Column", valueOf4), MediaCodec_L8WylxF6.LjzdkTaiR("m1Target", valueOf4), MediaCodec_L8WylxF6.LjzdkTaiR("m1Min", Float.valueOf(0.05f)), MediaCodec_L8WylxF6.LjzdkTaiR("m1Max", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("m1Auto", valueOf2), MediaCodec_L8WylxF6.LjzdkTaiR("m2Column", valueOf6), MediaCodec_L8WylxF6.LjzdkTaiR("m2Target", Float.valueOf(9.0f)))), new uhcXuDzt0("sizes", "Sizes", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("m1Column", valueOf4), MediaCodec_L8WylxF6.LjzdkTaiR("m1Target", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("m1Min", Float.valueOf(0.2f)), MediaCodec_L8WylxF6.LjzdkTaiR("m1Max", valueOf12), MediaCodec_L8WylxF6.LjzdkTaiR("m1Auto", valueOf2)))), str4, str8, i3, null == true ? 1 : 0, objArr4, bnwywoin, 133824496);
        List w1oFEcp811 = oq9Xze3p.w1oFEcp8("Circle", "Ellipse", "Spiral", "Wave", "Figure 8", "Polygon", "Heart", "Line", "Shape Layer");
        List w1oFEcp812 = oq9Xze3p.w1oFEcp8("Along Path", "Keep Upright", "Face Centre", "Keep Rotation");
        List w1oFEcp813 = oq9Xze3p.w1oFEcp8("Even", "By Index Ease");
        int[] VlVBNV4cW = BVWVeKmIb.VlVBNV4cW(BVWVeKmIb.ChGta(new yLL1s(0, 7)));
        List LjzdkTaiR13 = Timeline_xc1.LjzdkTaiR(new kGSD9xLP("pathLayer", "Path Layer", null, k2pil3f22, "pathShape", MediaCodec_L8WylxF6.O6GpiiET(8)));
        Object[] objArr5 = null == true ? 1 : 0;
        LyrUgTu = oq9Xze3p.w1oFEcp8(pCMOplmOO, ADIKda, obpsH, obpsH2, obpsH3, obpsH4, new ObpsH("repeater_path", "Repeat Along Path", "Repeater", oq9Xze3p.w1oFEcp8(ul9uLJUM(jmgJQgjg2, "pathShape", "Path", w1oFEcp811, 0, "Path", null, 32), AAWjF6fH(jmgJQgjg2, "amount", "Amount", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, "Path", 0, null, null, 3968), AAWjF6fH(jmgJQgjg2, "sizeX", "Width", 600.0f, 1.0f, 8000.0f, TimelineKeyframeEngine.ezDzCv6, "Path", 0, ETXmI("pathShape", Arrays.copyOf(VlVBNV4cW, VlVBNV4cW.length)), null, 2976), AAWjF6fH(jmgJQgjg2, "sizeY", "Height", 400.0f, 1.0f, 8000.0f, TimelineKeyframeEngine.ezDzCv6, "Path", 0, ETXmI("pathShape", 1, 2, 4, 5, 6), null, 2976), AAWjF6fH(jmgJQgjg2, "turns", "Turns", 3.0f, 0.25f, 50.0f, 100.0f, "Path", 2, ETXmI("pathShape", 2), null, 2816), AAWjF6fH(jmgJQgjg2, "sides", "Sides", 5.0f, 3.0f, 64.0f, TimelineKeyframeEngine.ezDzCv6, "Path", 0, ETXmI("pathShape", 5), null, 2720), AAWjF6fH(jmgJQgjg2, "waveAmplitude", "Wave Height", 80.0f, TimelineKeyframeEngine.ezDzCv6, 4000.0f, TimelineKeyframeEngine.ezDzCv6, "Path", 0, ETXmI("pathShape", 3), null, 2976), AAWjF6fH(jmgJQgjg2, "waveLength", "Wave Length", 300.0f, 1.0f, 8000.0f, TimelineKeyframeEngine.ezDzCv6, "Path", 0, ETXmI("pathShape", 3), null, 2976), AAWjF6fH(jmgJQgjg2, "pathRotation", "Path Rotation", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "Path", 0, ETXmI("pathShape", Arrays.copyOf(VlVBNV4cW, VlVBNV4cW.length)), null, 2464), AAWjF6fH(jmgJQgjg2, "centerX", "Centre X", TimelineKeyframeEngine.ezDzCv6, -100000.0f, 100000.0f, TimelineKeyframeEngine.ezDzCv6, "Path", 0, ETXmI("pathShape", Arrays.copyOf(VlVBNV4cW, VlVBNV4cW.length)), null, 2976), AAWjF6fH(jmgJQgjg2, "centerY", "Centre Y", TimelineKeyframeEngine.ezDzCv6, -100000.0f, 100000.0f, TimelineKeyframeEngine.ezDzCv6, "Path", 0, ETXmI("pathShape", Arrays.copyOf(VlVBNV4cW, VlVBNV4cW.length)), null, 2976), AAWjF6fH(jmgJQgjg2, "start", "Start", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, "Placement", 1, null, null, 3840), AAWjF6fH(jmgJQgjg2, "end", "End", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, "Placement", 1, null, null, 3840), AAWjF6fH(jmgJQgjg2, "offset", "Offset", TimelineKeyframeEngine.ezDzCv6, -100.0f, 100.0f, 1000.0f, "Placement", 1, null, null, 3840), ul9uLJUM(jmgJQgjg2, "spacing", "Spacing", w1oFEcp813, 0, "Placement", null, 32), ul9uLJUM(jmgJQgjg2, "orient", "Orient", w1oFEcp812, 0, "Orientation", null, 32), AAWjF6fH(jmgJQgjg2, "rotationOffset", "Rotation Offset", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, "Orientation", 0, null, null, 3488)), list4, map3, map4, bs5un2, f2, wjmqwkh2, list8, list5, list7, uv0Var2, LjzdkTaiR13, y40Var2, rnqul1dz3, oq9Xze3p.w1oFEcp8(new uhcXuDzt0("ring", "Ring", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("pathShape", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf10))), new uhcXuDzt0("halfRing", "Half Ring", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("pathShape", valueOf10), MediaCodec_L8WylxF6.LjzdkTaiR("start", Float.valueOf(0.5f)), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf4))), new uhcXuDzt0("spiral", "Spiral", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("pathShape", valueOf4), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf2))), new uhcXuDzt0("wave", "Wave", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("pathShape", valueOf6), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf10))), new uhcXuDzt0("heart", "Heart", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("pathShape", valueOf11), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf2))), new uhcXuDzt0("figure8", "Figure 8", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("pathShape", valueOf7), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf10))), new uhcXuDzt0("hexagon", "Hexagon", P70L5.VIhQS3(MediaCodec_L8WylxF6.LjzdkTaiR("pathShape", valueOf8), MediaCodec_L8WylxF6.LjzdkTaiR("sides", valueOf11), MediaCodec_L8WylxF6.LjzdkTaiR("orient", valueOf10)))), str4, str8, i3, null == true ? 1 : 0, objArr5, bnwywoin, 133791728), obpsH5);
    }

    public static uPO8W AAWjF6fH(JmgJQgjg jmgJQgjg, String str, String str2, float f, float f2, float f3, float f4, String str3, int i, DataModel_yluye yluyeVar, wecL2D87 wecl2d87, int i2) {
        Set set;
        float f5 = (i2 & 32) != 0 ? 1.0f : f4;
        String str4 = (i2 & 64) != 0 ? null : str3;
        int i3 = (i2 & Token.CATCH) != 0 ? 0 : i;
        boolean Ads_z = (i2 & 256) == 0;
        boolean z2 = (i2 & 512) == 0;
        DataModel_yluye yluyeVar2 = (i2 & 1024) != 0 ? null : yluyeVar;
        wecL2D87 wecl2d872 = (i2 & 2048) != 0 ? wecL2D87.SCALAR : wecl2d87;
        jmgJQgjg.getClass();
        String str5 = null;
        if (yluyeVar2 != null) {
            str5 = (String) yluyeVar2.ADIKda;
        }
        String str6 = str5;
        if (yluyeVar2 == null || (set = (Set) yluyeVar2.AAWjF6fH) == null) {
            set = u3kuG.ADIKda;
        }
        return new uPO8W(str, str2, f, f2, f3, f5, wecl2d872, str4, null, i3, Ads_z, null, z2, str6, set, 2304);
    }

    public static boolean ADIKda(String str) {
        str.getClass();
        return whjgU.contains(str);
    }

    public static DataModel_yluye ETXmI(String str, int... iArr) {
        Collection collection;
        int length = iArr.length;
        if (length != 0) {
            if (length != 1) {
                collection = new LinkedHashSet(P70L5.ABtCvv(iArr.length));
                for (int i : iArr) {
                    collection.add(Integer.valueOf(i));
                }
            } else {
                collection = MediaCodec_L8WylxF6.O6GpiiET(Integer.valueOf(iArr[0]));
            }
        } else {
            collection = u3kuG.ADIKda;
        }
        return new DataModel_yluye(str, collection);
    }

    public static boolean HFMOOd6dn(String str) {
        str.getClass();
        return ezDzCv6.contains(str);
    }

    public static List UgSSdblux() {
        return LyrUgTu;
    }

    public static uPO8W ezDzCv6(String str, String str2, List list, int i, String str3, DataModel_yluye yluyeVar) {
        Set set;
        uPO8W qLct9R1Ik = Graphics_eUIIUBuip.qLct9R1Ik(i, str, str2, str3, list);
        String str4 = yluyeVar != null ? (String) yluyeVar.ADIKda : null;
        if (yluyeVar == null || (set = (Set) yluyeVar.AAWjF6fH) == null) {
            set = u3kuG.ADIKda;
        }
        return uPO8W.f6rOkeW(qLct9R1Ik, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 0, false, str4, set, 8191);
    }

    public static boolean pCMOplmOO(String str) {
        str.getClass();
        return str.equals("repeater");
    }

    public static /* synthetic */ uPO8W ul9uLJUM(JmgJQgjg jmgJQgjg, String str, String str2, List list, int i, String str3, DataModel_yluye yluyeVar, int i2) {
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        if ((i2 & 32) != 0) {
            yluyeVar = null;
        }
        jmgJQgjg.getClass();
        return ezDzCv6(str, str2, list, i, str3, yluyeVar);
    }

    public static /* synthetic */ uPO8W whjgU(JmgJQgjg jmgJQgjg, String str, String str2, boolean Ads_z, String str3, int i) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return jmgJQgjg.f6rOkeW(str, str2, Ads_z, str3, null);
    }

    public final List QVd7WzeM(String str, String str2, float f, float f2, float f3, String str3) {
        return oq9Xze3p.w1oFEcp8(AAWjF6fH(this, str.concat("R"), str2.concat(" R"), f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, str3, 0, null, null, 3968), AAWjF6fH(this, str.concat("G"), str2.concat(" G"), f2, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, str3, 0, null, null, 3968), AAWjF6fH(this, str.concat("B"), str2.concat(" B"), f3, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, str3, 0, null, null, 3968));
    }

    public final uPO8W f6rOkeW(String str, String str2, boolean Ads_z, String str3, DataModel_yluye yluyeVar) {
        return AAWjF6fH(this, str, str2, Ads_z ? 1.0f : TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, str3, 0, yluyeVar, wecL2D87.BOOL, 928);
    }

    public final List l844Z(int i, int i2, int i3, float f, float f2) {
        String pCMOplmOO2 = lwH0w.pCMOplmOO(i, "Mapping ");
        String ADIKda2 = lwH0w.ADIKda(i, "m", "Auto");
        return oq9Xze3p.w1oFEcp8(AAWjF6fH(this, lwH0w.ADIKda(i, "m", "Column"), "Column", i2, TimelineKeyframeEngine.ezDzCv6, 64.0f, TimelineKeyframeEngine.ezDzCv6, pCMOplmOO2, 0, null, null, 3744), ul9uLJUM(this, lwH0w.ADIKda(i, "m", "Target"), "Drives", ul9uLJUM, i3, pCMOplmOO2, null, 32), AAWjF6fH(this, lwH0w.ADIKda(i, "m", "Min"), "To Min", f, -100000.0f, 100000.0f, 100.0f, pCMOplmOO2, 2, null, null, 3840), AAWjF6fH(this, lwH0w.ADIKda(i, "m", "Max"), "To Max", f2, -100000.0f, 100000.0f, 100.0f, pCMOplmOO2, 2, null, null, 3840), whjgU(this, ADIKda2, "Auto Range", true, pCMOplmOO2, 16), AAWjF6fH(this, lwH0w.ADIKda(i, "m", "InMin"), "From Min", TimelineKeyframeEngine.ezDzCv6, -1000000.0f, 1000000.0f, 100.0f, pCMOplmOO2, 2, ETXmI(ADIKda2, 0), null, 2816), AAWjF6fH(this, lwH0w.ADIKda(i, "m", "InMax"), "From Max", 100.0f, -1000000.0f, 1000000.0f, 100.0f, pCMOplmOO2, 2, ETXmI(ADIKda2, 0), null, 2816));
    }
}
