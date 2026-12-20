package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class h5epr6mxw {
    public static final List f6rOkeW;
    public static final ObpsH whjgU;

    static {
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8("All", "Layer", "Pieces");
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8("Squares", "Bricks", "Triangles", "Hexagons", "Glass");
        f6rOkeW = w1oFEcp82;
        List w1oFEcp83 = oq9Xze3p.w1oFEcp8("Free", "None", "X", "Y", "Z", "XY", "XZ", "YZ");
        List w1oFEcp84 = oq9Xze3p.w1oFEcp8("Layer", "Color", "Tinted Layer");
        rNQUL1DZ rnqul1dz = rNQUL1DZ.PARTICLES;
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Color", "colorR", "colorG", "colorB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008));
        List w1oFEcp85 = oq9Xze3p.w1oFEcp8(new X9vc8t("Origin", "originX", "originY", null), new X9vc8t("Position", "force1X", "force1Y", null), new X9vc8t("Position", "force2X", "force2Y", null));
        DataModel_yluye yluyeVar = new DataModel_yluye("pattern", Float.valueOf(4.0f));
        DataModel_yluye yluyeVar2 = new DataModel_yluye("repetitions", Float.valueOf(7.0f));
        DataModel_yluye yluyeVar3 = new DataModel_yluye("force1Depth", Float.valueOf(0.25f));
        DataModel_yluye yluyeVar4 = new DataModel_yluye("force1Radius", Float.valueOf(0.5f));
        DataModel_yluye yluyeVar5 = new DataModel_yluye("force1Strength", Float.valueOf(1.6f));
        Float valueOf = Float.valueOf(0.3f);
        whjgU = new ObpsH("shatter", "Shatter", "Simulasi", oq9Xze3p.w1oFEcp8(Graphics_eUIIUBuip.rj2oTU("render", "Render", w1oFEcp8, 0, null, 16), Graphics_eUIIUBuip.qLct9R1Ik(1, "pattern", "Pattern", "Shape", w1oFEcp82), new uPO8W("repetitions", "Repetitions", 10.0f, 1.0f, 100.0f, 100.0f, null, "Shape", null, 2, false, null, false, null, null, 32064), new uPO8W("direction", "Direction", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, 10.0f, null, "Shape", null, 1, false, null, true, null, null, 27968), new uPO8W("originX", "Origin X", 0.5f, -2.0f, 3.0f, 1000.0f, null, "Shape", null, 1, false, null, false, null, null, 32064), new uPO8W("originY", "Origin Y", 0.5f, -2.0f, 3.0f, 1000.0f, null, "Shape", null, 1, false, null, false, null, null, 32064), new uPO8W("force1X", "Position X", 0.5f, -2.0f, 3.0f, 1000.0f, null, "Force 1", null, 1, false, null, false, null, null, 32064), new uPO8W("force1Y", "Position Y", 0.5f, -2.0f, 3.0f, 1000.0f, null, "Force 1", null, 1, false, null, false, null, null, 32064), new uPO8W("force1Depth", "Depth", 0.1f, -2.0f, 2.0f, 100.0f, null, "Force 1", null, 2, false, null, false, null, null, 32064), new uPO8W("force1Radius", "Radius", 0.4f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, "Force 1", null, 2, false, null, false, null, null, 32064), new uPO8W("force1Strength", "Strength", 5.0f, -50.0f, 50.0f, 100.0f, null, "Force 1", null, 2, false, null, false, null, null, 32064), new uPO8W("force2X", "Position X", 0.5f, -2.0f, 3.0f, 1000.0f, null, "Force 2", null, 1, false, null, false, null, null, 32064), new uPO8W("force2Y", "Position Y", 0.5f, -2.0f, 3.0f, 1000.0f, null, "Force 2", null, 1, false, null, false, null, null, 32064), new uPO8W("force2Depth", "Depth", 0.1f, -2.0f, 2.0f, 100.0f, null, "Force 2", null, 2, false, null, false, null, null, 32064), new uPO8W("force2Radius", "Radius", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, "Force 2", null, 2, false, null, false, null, null, 32064), new uPO8W("force2Strength", "Strength", TimelineKeyframeEngine.ezDzCv6, -50.0f, 50.0f, 100.0f, null, "Force 2", null, 2, false, null, false, null, null, 32064), new uPO8W("rotationSpeed", "Rotation Speed", 0.2f, TimelineKeyframeEngine.ezDzCv6, 10.0f, 100.0f, null, "Physics", null, 2, false, null, false, null, null, 32064), Graphics_eUIIUBuip.qLct9R1Ik(0, "tumbleAxis", "Tumble Axis", "Physics", w1oFEcp83), new uPO8W("randomness", "Randomness", 0.1f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Physics", null, 2, false, null, false, null, null, 32064), new uPO8W("viscosity", "Viscosity", 0.1f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Physics", null, 2, false, null, false, null, null, 32064), new uPO8W("massVariance", "Mass Variance", 0.1f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Physics", null, 0, false, null, false, null, null, 32576), new uPO8W("gravity", "Gravity", 3.0f, TimelineKeyframeEngine.ezDzCv6, 100.0f, 100.0f, null, "Physics", null, 2, false, null, false, null, null, 32064), new uPO8W("gravityDirection", "Gravity Direction", 180.0f, -3600.0f, 3600.0f, 10.0f, null, "Physics", null, 1, false, null, true, null, null, 27968), new uPO8W("gravityInclination", "Gravity Inclination", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, 10.0f, null, "Physics", null, 1, false, null, true, null, null, 27968), new uPO8W("colorR", "Color R", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Textures", null, 0, false, null, false, null, null, 32576), new uPO8W("colorG", "Color G", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Textures", null, 0, false, null, false, null, null, 32576), new uPO8W("colorB", "Color B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, "Textures", null, 0, false, null, false, null, null, 32576), new uPO8W("opacity", "Opacity", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Textures", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.qLct9R1Ik(0, "frontMode", "Front Mode", "Textures", w1oFEcp84), Graphics_eUIIUBuip.qLct9R1Ik(0, "backMode", "Back Mode", "Textures", w1oFEcp84)), null, null, P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, yluyeVar5, new DataModel_yluye("rotationSpeed", valueOf), new DataModel_yluye("randomness", Float.valueOf(0.35f)), new DataModel_yluye("viscosity", valueOf), new DataModel_yluye("gravity", Float.valueOf(1.2f))), null, TimelineKeyframeEngine.ezDzCv6, null, LjzdkTaiR, null, w1oFEcp85, null, null, null, rnqul1dz, null, null, null, 0, null, null, null, 116774832);
    }

    public static ObpsH f6rOkeW() {
        return whjgU;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static oxxoZRuL whjgU(float f, float f2, float f3, float f4, float f5, float f6, int i) {
        int floor;
        int floor2;
        int floor3;
        double floor4;
        int i2;
        int i3;
        int floor5;
        int floor6;
        int floor7;
        float UI_f7 = Float.MAX_VALUE;
        float f8 = -3.4028235E38f;
        float Ads_f9 = -3.4028235E38f;
        int i4 = 0;
        float f10 = Float.MAX_VALUE;
        while (true) {
            if (i4 >= 4) {
                break;
            }
            int i5 = i4 & 1;
            float f11 = TimelineKeyframeEngine.ezDzCv6;
            float f12 = i5 == 0 ? 0.0f : f5;
            if ((i4 & 2) != 0) {
                f11 = f6;
            }
            float f13 = f5 / f;
            double d = 0.017453292f * f2;
            float cos = (float) Math.cos(d);
            float sin = (float) Math.sin(d);
            float f14 = f12 - (f3 * f5);
            float f15 = f11 - (f4 * f6);
            float[] fArr = {x81uH1X.efpUr(sin, f15, cos * f14, f13), x81uH1X.efpUr(cos, f15, (-sin) * f14, f13)};
            UI_f7 = Math.min(UI_f7, fArr[0]);
            f8 = Math.max(f8, fArr[0]);
            f10 = Math.min(f10, fArr[1]);
            Ads_f9 = Math.max(Ads_f9, fArr[1]);
            i4++;
        }
        float f16 = UI_f7 - 0.001f;
        float f17 = f10 - 0.001f;
        float f18 = f8 + 0.001f;
        float f19 = Ads_f9 + 0.001f;
        if (i == 1) {
            floor = (int) Math.floor(f17 / 0.5f);
            floor2 = (int) Math.floor(f19 / 0.5f);
            floor3 = (int) Math.floor(f16 - 0.5f);
            floor4 = Math.floor(f18);
        } else {
            if (i != 3) {
                if (i != 4) {
                    floor5 = (int) Math.floor(f16);
                    floor6 = (int) Math.floor(f18);
                    floor = (int) Math.floor(f17);
                    floor7 = (int) Math.floor(f19);
                } else {
                    floor5 = ((int) Math.floor(f16)) - 1;
                    floor6 = ((int) Math.floor(f18)) + 1;
                    floor = ((int) Math.floor(f17)) - 1;
                    floor7 = ((int) Math.floor(f19)) + 1;
                }
                int i6 = floor6;
                i2 = floor5;
                i3 = i6;
                floor2 = floor7;
                int i7 = floor;
                return new oxxoZRuL(i, f, i2, i7, (i3 - i2) + 1, (floor2 - i7) + 1, i != 2 ? 1 : 2);
            }
            floor = (int) Math.floor(f17 / 0.8660254f);
            floor2 = ((int) Math.floor(f19 / 0.8660254f)) + 1;
            floor3 = (int) Math.floor(f16 - 0.5f);
            floor4 = Math.floor(f18 + 0.5f);
        }
        int Ads_i8 = (int) floor4;
        i2 = floor3;
        i3 = Ads_i8;
        int i72 = floor;
        return new oxxoZRuL(i, f, i2, i72, (i3 - i2) + 1, (floor2 - i72) + 1, i != 2 ? 1 : 2);
    }
}
