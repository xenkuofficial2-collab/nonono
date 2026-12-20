package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class cwnmlr {
    public static final ObpsH f6rOkeW;

    static {
        Rq51cP rq51cP;
        Rq51cP rq51cP2;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("Angle", "Vanishing Point");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Draft (64 steps)", "Normal (256 steps)", "High (1024 steps)");
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8("Layer", "Flat Colour", "Hidden (sides only)");
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("raster_extrude");
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8(new uPO8W("depth", "Depth", 0.08f, TimelineKeyframeEngine.ezDzCv6, 0.6f, 1000.0f, null, "Extrude", null, 1, false, null, false, null, null, 32064), Graphics_eUIIUBuip.rj2oTU("direction", "Direction", w1oFEcp8, 0, "Extrude", 8), new uPO8W("angle", "Angle", -45.0f, -180.0f, 180.0f, TimelineKeyframeEngine.ezDzCv6, null, "Extrude", null, 0, false, null, false, "direction", MediaCodec_L8WylxF6.O6GpiiET(0), 8032), new uPO8W("vanishX", "Vanishing Point X", 0.5f, -2.0f, 3.0f, 100.0f, null, "Extrude", null, 0, false, null, false, "direction", MediaCodec_L8WylxF6.O6GpiiET(1), 8000), new uPO8W("vanishY", "Vanishing Point Y", 1.5f, -2.0f, 3.0f, 100.0f, null, "Extrude", null, 0, false, null, false, "direction", MediaCodec_L8WylxF6.O6GpiiET(1), 8000), new uPO8W("perspective", "Perspective", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.95f, 100.0f, null, "Extrude", null, 0, false, null, false, "direction", MediaCodec_L8WylxF6.O6GpiiET(0), 8000), Graphics_eUIIUBuip.qLct9R1Ik(1, "quality", "Quality", "Extrude", w1oFEcp82), new uPO8W("sideR", "Side R", 0.22f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Shading", null, 0, false, null, false, null, null, 32576), new uPO8W("sideG", "Side G", 0.24f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Shading", null, 0, false, null, false, null, null, 32576), new uPO8W("sideB", "Side B", 0.3f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Shading", null, 0, false, null, false, null, null, 32576), new uPO8W("sideFromLayer", "Side From Layer", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, "Shading", null, 0, false, null, false, null, null, 32544), new uPO8W("lightAngle", "Light Angle", 120.0f, -180.0f, 180.0f, TimelineKeyframeEngine.ezDzCv6, null, "Shading", null, 0, false, null, false, null, null, 32608), new uPO8W("sideShading", "Side Shading", 0.6f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Shading", null, 0, false, null, false, null, null, 32576), new uPO8W("depthFade", "Depth Fade", 0.3f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Shading", null, 0, false, null, false, null, null, 32576), new uPO8W("bevel", "Bevel", 2.0f, TimelineKeyframeEngine.ezDzCv6, 20.0f, 10.0f, null, "Shading", null, 1, false, null, false, null, null, 32064), Graphics_eUIIUBuip.rj2oTU("frontFace", "Front Face", w1oFEcp83, 0, "Composite", 8), new uPO8W("frontR", "Front R", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Composite", null, 0, false, null, false, null, null, 32576), new uPO8W("frontG", "Front G", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Composite", null, 0, false, null, false, null, null, 32576), new uPO8W("frontB", "Front B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Composite", null, 0, false, null, false, null, null, 32576), new uPO8W("blendWithOriginal", "Blend With Original", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1000.0f, null, "Composite", null, 1, false, null, false, null, null, 32064));
        List w1oFEcp85 = oq9Xze3p.w1oFEcp8(new ka4UsLT1M("Side Color", "sideR", "sideG", "sideB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008), new ka4UsLT1M("Front Color", "frontR", "frontG", "frontB", null, TimelineKeyframeEngine.ezDzCv6, null, "frontFace", MediaCodec_L8WylxF6.O6GpiiET(1), 240));
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new X9vc8t("Vanishing Point", "vanishX", "vanishY", null));
        DataModel_yluye yluyeVar = new DataModel_yluye("depth", Float.valueOf(0.08f));
        DataModel_yluye yluyeVar2 = new DataModel_yluye("angle", Float.valueOf(-45.0f));
        Float valueOf = Float.valueOf(0.6f);
        uhcXuDzt0 uhcxudzt0 = new uhcXuDzt0("solid_3d", "Solid 3D", P70L5.VIhQS3(yluyeVar, yluyeVar2, new DataModel_yluye("sideShading", valueOf), new DataModel_yluye("bevel", Float.valueOf(2.0f))));
        DataModel_yluye yluyeVar3 = new DataModel_yluye("depth", Float.valueOf(0.15f));
        DataModel_yluye yluyeVar4 = new DataModel_yluye("angle", Float.valueOf(-60.0f));
        DataModel_yluye yluyeVar5 = new DataModel_yluye("sideR", Float.valueOf(0.85f));
        DataModel_yluye yluyeVar6 = new DataModel_yluye("sideG", Float.valueOf(0.25f));
        DataModel_yluye yluyeVar7 = new DataModel_yluye("sideB", Float.valueOf(0.1f));
        DataModel_yluye yluyeVar8 = new DataModel_yluye("depthFade", Float.valueOf(0.2f));
        DataModel_yluye yluyeVar9 = new DataModel_yluye("bevel", Float.valueOf(3.0f));
        Float valueOf2 = Float.valueOf(0.5f);
        uhcXuDzt0 uhcxudzt02 = new uhcXuDzt0("retro_title", "Retro Title", P70L5.VIhQS3(yluyeVar3, yluyeVar4, yluyeVar5, yluyeVar6, yluyeVar7, yluyeVar8, yluyeVar9, new DataModel_yluye("sideShading", valueOf2)));
        Float valueOf3 = Float.valueOf(1.0f);
        uhcXuDzt0 uhcxudzt03 = new uhcXuDzt0("vanishing_title", "Vanishing Title", P70L5.VIhQS3(new DataModel_yluye("direction", valueOf3), new DataModel_yluye("vanishX", valueOf2), new DataModel_yluye("vanishY", Float.valueOf(-0.8f)), new DataModel_yluye("depth", Float.valueOf(0.3f)), new DataModel_yluye("depthFade", valueOf2)));
        DataModel_yluye yluyeVar10 = new DataModel_yluye("depth", Float.valueOf(0.35f));
        DataModel_yluye yluyeVar11 = new DataModel_yluye("perspective", Float.valueOf(0.4f));
        DataModel_yluye yluyeVar12 = new DataModel_yluye("sideFromLayer", valueOf3);
        DataModel_yluye yluyeVar13 = new DataModel_yluye("depthFade", valueOf);
        Float valueOf4 = Float.valueOf(0.7f);
        List w1oFEcp86 = oq9Xze3p.w1oFEcp8(uhcxudzt0, uhcxudzt02, uhcxudzt03, new uhcXuDzt0("deep_block", "Deep Block", P70L5.VIhQS3(yluyeVar10, yluyeVar11, yluyeVar12, yluyeVar13, new DataModel_yluye("sideShading", valueOf4))));
        Map VIhQS3 = P70L5.VIhQS3(new DataModel_yluye("depth", Float.valueOf(0.12f)), new DataModel_yluye("sideShading", valueOf4));
        List LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(new Rq51cP("", 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508));
        yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, 10);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
        Iterator it = rinpGNjq6.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                f6rOkeW = new ObpsH("raster_extrude", "Raster Extrude", "Stilisasi", w1oFEcp84, BVWVeKmIb.Iae6nVod2(BVWVeKmIb.UwABhz(arrayList, LjzdkTaiR2), new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 510)), null, VIhQS3, null, TimelineKeyframeEngine.ezDzCv6, null, w1oFEcp85, null, LjzdkTaiR, null, null, null, null, w1oFEcp86, null, null, 0, f6rOkeW2, null, null, 125556128);
                return;
            }
            int nextInt = vga4y9fVar.nextInt();
            if (nextInt < 2) {
                rq51cP2 = new Rq51cP("", 0.5f, null, "quality", 1.5f, false, null, false, 484);
            } else if (nextInt < 4) {
                rq51cP2 = new Rq51cP("", 0.5f, null, "quality", 0.5f, false, null, false, 484);
            } else {
                rq51cP = new Rq51cP("", 0.5f, null, null, TimelineKeyframeEngine.ezDzCv6, false, null, false, 508);
                arrayList.add(rq51cP);
            }
            rq51cP = rq51cP2;
            arrayList.add(rq51cP);
        }
    }
}
