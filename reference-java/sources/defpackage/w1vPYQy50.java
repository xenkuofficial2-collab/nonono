package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class w1vPYQy50 {
    public static final List HFMOOd6dn;
    public static final List UgSSdblux;
    public static final List ezDzCv6;
    public static final List l844Z;
    public static final List ul9uLJUM;
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("Layer Picture", "Material Colour", "Picture × Colour");
    public static final List whjgU = oq9Xze3p.w1oFEcp8("Per Face", "Wrap");

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Transparent", "Keep Layer Behind", "Material Colour");
        ezDzCv6 = oq9Xze3p.w1oFEcp8(new uPO8W("rotateX", "Rotate X", 20.0f, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, "Transform", null, 0, false, null, true, null, null, 28512), new uPO8W("rotateY", "Rotate Y", 30.0f, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, "Transform", null, 0, false, null, true, null, null, 28512), new uPO8W("rotateZ", "Rotate Z", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, "Transform", null, 0, false, null, true, null, null, 28512), new uPO8W("autoSpinX", "Auto Spin X", TimelineKeyframeEngine.ezDzCv6, -720.0f, 720.0f, TimelineKeyframeEngine.ezDzCv6, null, "Transform", null, 0, false, null, false, null, null, 32608), new uPO8W("autoSpinY", "Auto Spin Y", TimelineKeyframeEngine.ezDzCv6, -720.0f, 720.0f, TimelineKeyframeEngine.ezDzCv6, null, "Transform", null, 0, false, null, false, null, null, 32608), new uPO8W("positionX", "Position X", 0.5f, -1.0f, 2.0f, 100.0f, null, "Transform", null, 0, false, null, false, null, null, 32576), new uPO8W("positionY", "Position Y", 0.5f, -1.0f, 2.0f, 100.0f, null, "Transform", null, 0, false, null, false, null, null, 32576), new uPO8W("scale", "Scale", 0.6f, 0.01f, 3.0f, 100.0f, null, "Transform", null, 0, false, null, false, null, null, 32576));
        ul9uLJUM = Timeline_xc1.LjzdkTaiR(new uPO8W("perspective", "Perspective", 0.4f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Camera", null, 0, false, null, false, null, null, 32576));
        l844Z = oq9Xze3p.w1oFEcp8(new uPO8W("lightAngle", "Light Angle", 135.0f, -180.0f, 180.0f, TimelineKeyframeEngine.ezDzCv6, null, "Light", null, 0, false, null, false, null, null, 32608), new uPO8W("lightElevation", "Light Elevation", 50.0f, -90.0f, 90.0f, TimelineKeyframeEngine.ezDzCv6, null, "Light", null, 0, false, null, false, null, null, 32608), new uPO8W("ambient", "Ambient", 0.35f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("diffuse", "Diffuse", 0.75f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("specular", "Specular", 0.25f, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Light", null, 0, false, null, false, null, null, 32576), new uPO8W("shininess", "Shininess", 32.0f, 1.0f, 256.0f, TimelineKeyframeEngine.ezDzCv6, null, "Light", null, 0, false, null, false, null, null, 32608), new uPO8W("edgeHighlight", "Edge Highlight", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, null, "Light", null, 0, false, null, false, null, null, 32576));
        UgSSdblux = oq9Xze3p.w1oFEcp8(Graphics_eUIIUBuip.rj2oTU("background", "Background", w1oFEcp8, 0, "Composite", 8), new uPO8W("shadow", "Shadow", 0.35f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Composite", null, 0, false, null, false, null, null, 32576), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Composite", null, 1, false, null, false, null, null, 32064));
        DataModel_yluye yluyeVar = new DataModel_yluye("autoSpinY", Float.valueOf(40.0f));
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("spinning_photo", "Spinning Photo", P70L5.VIhQS3(yluyeVar, new DataModel_yluye("surface", valueOf), new DataModel_yluye("ambient", Float.valueOf(0.45f)), new DataModel_yluye("diffuse", Float.valueOf(0.7f))));
        Float valueOf2 = Float.valueOf(1.0f);
        HFMOOd6dn = oq9Xze3p.w1oFEcp8(uhcxudzt0, new uhcXuDzt0("gold_material", "Gold Material", P70L5.VIhQS3(new DataModel_yluye("surface", valueOf2), new DataModel_yluye("materialR", valueOf2), new DataModel_yluye("materialG", Float.valueOf(0.76f)), new DataModel_yluye("materialB", Float.valueOf(0.32f)), new DataModel_yluye("specular", Float.valueOf(0.9f)), new DataModel_yluye("shininess", Float.valueOf(64.0f)), new DataModel_yluye("ambient", Float.valueOf(0.25f)), new DataModel_yluye("diffuse", Float.valueOf(0.85f)))), new uhcXuDzt0("edge_wireframe", "Edge Wireframe", P70L5.VIhQS3(new DataModel_yluye("surface", valueOf2), new DataModel_yluye("materialR", Float.valueOf(0.06f)), new DataModel_yluye("materialG", Float.valueOf(0.08f)), new DataModel_yluye("materialB", Float.valueOf(0.12f)), new DataModel_yluye("edgeHighlight", valueOf2), new DataModel_yluye("faceOpacity", Float.valueOf(0.4f)), new DataModel_yluye("backFaces", valueOf2), new DataModel_yluye("specular", valueOf))));
    }

    public static uPO8W f6rOkeW(String str, String str2, float f, float f2, float f3) {
        return new uPO8W(str, str2, f, f2, f3, 100.0f, null, "Size", null, 0, false, null, false, null, null, 32576);
    }

    public static ObpsH whjgU(String str, String str2, List list, int i) {
        YngGl f6rOkeW2 = yEC81i.f6rOkeW(str);
        ArrayList UwABhz = BVWVeKmIb.UwABhz(UgSSdblux, BVWVeKmIb.UwABhz(l844Z, BVWVeKmIb.UwABhz(oq9Xze3p.w1oFEcp8(Graphics_eUIIUBuip.rj2oTU("surface", "Surface", f6rOkeW, 0, "Surface", 8), new uPO8W("materialR", "Material R", 0.8f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Surface", null, 0, false, null, false, null, null, 32576), new uPO8W("materialG", "Material G", 0.8f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Surface", null, 0, false, null, false, null, null, 32576), new uPO8W("materialB", "Material B", 0.82f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Surface", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.qLct9R1Ik(i, "uvMode", "Mapping", "Surface", whjgU), new uPO8W("faceOpacity", "Face Opacity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Surface", null, 0, false, null, false, null, null, 32576), new uPO8W("backFaces", "Back Faces", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, "Surface", null, 0, false, null, false, null, null, 32544)), BVWVeKmIb.UwABhz(ul9uLJUM, BVWVeKmIb.UwABhz(list, ezDzCv6)))));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Material Color", "materialR", "materialG", "materialB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008));
        return new ObpsH(str, str2, "Generator", UwABhz, oq9Xze3p.w1oFEcp8(new Rq51cP("", 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", 0.25f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, 0, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 506)), null, P70L5.VIhQS3(new DataModel_yluye("rotateY", Float.valueOf(35.0f)), new DataModel_yluye("scale", Float.valueOf(0.75f)), new DataModel_yluye("shadow", Float.valueOf(0.5f))), null, TimelineKeyframeEngine.ezDzCv6, null, LjzdkTaiR, null, null, null, null, null, null, HFMOOd6dn, null, null, 0, f6rOkeW2, null, null, 125564832);
    }
}
