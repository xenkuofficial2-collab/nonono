package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class sLWuc {
    public static final ObpsH ADIKda;
    public static final ArrayList HFMOOd6dn;
    public static final ArrayList UgSSdblux;
    public static final List l844Z;
    public static final ArrayList pCMOplmOO;
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("Off", "Glow", "Streak", "Ring", "Hoop", "Iris", "Multi-Iris", "Glint", "Spike Ball", "Sparkle", "Shimmer", "Stripe", "Caustic");
    public static final List whjgU = oq9Xze3p.w1oFEcp8("Type", "On", "Bright", "Scale", "Dist", "Rot", "R", "G", "B", "Aspect", "Soft", "Thick", "Count", "Sides", "Var", "Seed", "Chroma", "Trig", "TrigAmt");
    public static final Map ezDzCv6 = P70L5.VIhQS3(new DataModel_yluye("Type", "Type"), new DataModel_yluye("On", "Visible"), new DataModel_yluye("Bright", "Brightness"), new DataModel_yluye("Scale", "Scale"), new DataModel_yluye("Dist", "Distance"), new DataModel_yluye("Rot", "Rotation"), new DataModel_yluye("R", "Color R"), new DataModel_yluye("G", "Color G"), new DataModel_yluye("B", "Color B"), new DataModel_yluye("Aspect", "Aspect"), new DataModel_yluye("Soft", "Softness"), new DataModel_yluye("Thick", "Thickness"), new DataModel_yluye("Count", "Count"), new DataModel_yluye("Sides", "Sides"), new DataModel_yluye("Var", "Randomness"), new DataModel_yluye("Seed", "Seed"), new DataModel_yluye("Chroma", "Chromatic"), new DataModel_yluye("Trig", "Trigger"), new DataModel_yluye("TrigAmt", "Trigger Amount"));
    public static final List ul9uLJUM = oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(1), 1.1f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.86f, 0.66f), 0.65f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130909), yiQlMh29.f6rOkeW(f6rOkeW(2), 0.9f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.55f, 0.72f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131037), yiQlMh29.f6rOkeW(f6rOkeW(7), 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.9f, 0.78f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131037), yiQlMh29.f6rOkeW(f6rOkeW(3), 0.3f, 1.6f, 1.55f, TimelineKeyframeEngine.ezDzCv6, l844Z(0.55f, 1.0f, 0.75f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131025), yiQlMh29.f6rOkeW(f6rOkeW(6), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.7f, 0.85f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 9.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.5f, 122335), yiQlMh29.f6rOkeW(f6rOkeW(4), 0.3f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.7f, TimelineKeyframeEngine.ezDzCv6, 129021), yiQlMh29.f6rOkeW(f6rOkeW(5), 0.4f, 2.2f, 1.9f, TimelineKeyframeEngine.ezDzCv6, l844Z(0.6f, 0.8f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131025));

    static {
        String str = "Visible";
        String str2 = "On";
        int i = 1;
        uPO8W ul9uLJUM2 = ul9uLJUM("lightX", "Light X", -0.22f);
        uPO8W ul9uLJUM3 = ul9uLJUM("lightY", "Light Y", -0.2f);
        uPO8W ul9uLJUM4 = ul9uLJUM("centerX", "Center X", TimelineKeyframeEngine.ezDzCv6);
        uPO8W ul9uLJUM5 = ul9uLJUM("centerY", "Center Y", TimelineKeyframeEngine.ezDzCv6);
        uPO8W upo8w = new uPO8W("brightness", "Brightness", 1.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704);
        uPO8W upo8w2 = new uPO8W("scale", "Scale", 1.0f, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, null, null, null, 0, false, null, false, null, null, 32704);
        uPO8W upo8w3 = new uPO8W("rotationOffset", "Rotation Offset", TimelineKeyframeEngine.ezDzCv6, -720.0f, 720.0f, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, false, null, false, null, null, 32736);
        uPO8W upo8w4 = new uPO8W("colorR", "Color R", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, null, null, 0, false, null, false, null, null, 32704);
        uPO8W upo8w5 = new uPO8W("colorG", "Color G", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, null, null, 0, false, null, false, null, null, 32704);
        uPO8W upo8w6 = new uPO8W("colorB", "Color B", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, null, null, null, 0, false, null, false, null, null, 32704);
        uPO8W rj2oTU = Graphics_eUIIUBuip.rj2oTU("colorMode", "Color Mode", oq9Xze3p.w1oFEcp8("Multiply", "Tint"), 0, null, 24);
        uPO8W upo8w7 = new uPO8W("evolution", "Animation Evolution", TimelineKeyframeEngine.ezDzCv6, -3600.0f, 3600.0f, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, false, null, false, null, null, 32736);
        uPO8W upo8w8 = new uPO8W("evolutionSpeed", "Evolution Speed", TimelineKeyframeEngine.ezDzCv6, -720.0f, 720.0f, TimelineKeyframeEngine.ezDzCv6, null, null, null, 0, false, null, false, null, null, 32736);
        wecL2D87 wecl2d87 = wecL2D87.BOOL;
        List w1oFEcp8 = oq9Xze3p.w1oFEcp8(ul9uLJUM2, ul9uLJUM3, ul9uLJUM4, ul9uLJUM5, upo8w, upo8w2, upo8w3, upo8w4, upo8w5, upo8w6, rj2oTU, upo8w7, upo8w8, new uPO8W("flicker", "Flicker", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Flicker", null, 0, false, null, false, null, null, 32544), Graphics_eUIIUBuip.rj2oTU("flickerType", "Flicker Type", oq9Xze3p.w1oFEcp8("Smooth", "Twitchy"), 0, "Flicker", 8), new uPO8W("flickerSpeed", "Flicker Speed", 6.0f, TimelineKeyframeEngine.ezDzCv6, 30.0f, 10.0f, null, "Flicker", null, 1, false, null, false, null, null, 32064), new uPO8W("flickerAmount", "Flicker Amount", 0.4f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Flicker", null, 0, false, null, false, null, null, 32576), new uPO8W("flickerSeed", "Flicker Seed", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1000.0f, TimelineKeyframeEngine.ezDzCv6, null, "Flicker", null, 0, false, null, false, null, null, 32608), Graphics_eUIIUBuip.rj2oTU("occlusionMode", "Occlusion Source", oq9Xze3p.w1oFEcp8("Alpha", "Luminance"), 0, "Occlusion", 8), new uPO8W("occlusionSoftness", "Occlusion Softness", 0.2f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Occlusion", null, 0, false, null, false, null, null, 32576), new uPO8W("occlusionInvert", "Invert Occlusion", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecl2d87, "Occlusion", null, 0, false, null, false, null, null, 32544), new uPO8W("edgeFade", "Off-screen Fade", 0.25f, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Lens and Edges", null, 0, false, null, false, null, null, 32576), new uPO8W("chroma", "Chromatic Aberration", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, null, "Lens and Edges", null, 0, false, null, false, null, null, 32576), Graphics_eUIIUBuip.rj2oTU("renderMode", "Render Mode", oq9Xze3p.w1oFEcp8("Screen", "Add", "On Black", "On Transparent"), 0, "Render", 8));
        l844Z = w1oFEcp8;
        int i2 = 12;
        yLL1s yll1s = new yLL1s(1, 12, 1);
        ArrayList arrayList = new ArrayList();
        Iterator it = yll1s.iterator();
        while (true) {
            vga4y9f vga4y9fVar = (vga4y9f) it;
            if (!vga4y9fVar.QVd7WzeM) {
                break;
            }
            int nextInt = vga4y9fVar.nextInt();
            int i3 = i;
            yiQlMh29 yiqlmh29 = (yiQlMh29) BVWVeKmIb.rhcemTaC(ul9uLJUM, nextInt - 1);
            if (yiqlmh29 == null) {
                yiqlmh29 = new yiQlMh29(0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131070);
            }
            DataModel_ghIqyIBc ghiqyibc = yiqlmh29.UgSSdblux;
            String pCMOplmOO2 = lwH0w.pCMOplmOO(nextInt, "Object ");
            String str3 = str;
            kD6XDyk.rinpGNjq6(oq9Xze3p.w1oFEcp8(Graphics_eUIIUBuip.qLct9R1Ik(yiqlmh29.f6rOkeW, ezDzCv6(nextInt, "Type"), UgSSdblux(nextInt).concat("Type"), pCMOplmOO2, f6rOkeW), new uPO8W(ezDzCv6(nextInt, str2), UgSSdblux(nextInt).concat(str3), yiqlmh29.wZgCypW, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, wecL2D87.BOOL, pCMOplmOO2, null, 0, false, null, false, null, null, 32544), pCMOplmOO(nextInt, pCMOplmOO2, "Bright", yiqlmh29.whjgU, TimelineKeyframeEngine.ezDzCv6, 4.0f, 100.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "Scale", yiqlmh29.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6.0f, 100.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "Dist", yiqlmh29.ul9uLJUM, -3.0f, 3.0f, 100.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "Rot", yiqlmh29.l844Z, -720.0f, 720.0f, TimelineKeyframeEngine.ezDzCv6, 192), pCMOplmOO(nextInt, pCMOplmOO2, "R", ((Number) ghiqyibc.ADIKda).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "G", ((Number) ghiqyibc.AAWjF6fH).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "B", ((Number) ghiqyibc.QVd7WzeM).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f, 255.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "Aspect", yiqlmh29.HFMOOd6dn, 0.05f, 10.0f, 100.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "Soft", yiqlmh29.pCMOplmOO, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "Thick", yiqlmh29.ADIKda, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "Count", yiqlmh29.AAWjF6fH, 1.0f, 96.0f, TimelineKeyframeEngine.ezDzCv6, 192), pCMOplmOO(nextInt, pCMOplmOO2, "Sides", yiqlmh29.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, 12.0f, TimelineKeyframeEngine.ezDzCv6, 192), pCMOplmOO(nextInt, pCMOplmOO2, "Var", yiqlmh29.ETXmI, TimelineKeyframeEngine.ezDzCv6, 2.0f, 100.0f, Token.CATCH), pCMOplmOO(nextInt, pCMOplmOO2, "Seed", TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1000.0f, TimelineKeyframeEngine.ezDzCv6, 192), pCMOplmOO(nextInt, pCMOplmOO2, "Chroma", yiqlmh29.yzolvGg, TimelineKeyframeEngine.ezDzCv6, 1.0f, 100.0f, Token.CATCH), Graphics_eUIIUBuip.qLct9R1Ik(0, ezDzCv6(nextInt, "Trig"), UgSSdblux(nextInt).concat("Trigger"), pCMOplmOO2, oq9Xze3p.w1oFEcp8("None", "From Border", "From Center")), pCMOplmOO(nextInt, pCMOplmOO2, "TrigAmt", yiqlmh29.LyrUgTu, -1.0f, 4.0f, 100.0f, Token.CATCH)), arrayList);
            i = i3;
            i2 = i2;
            str2 = str2;
            str = str3;
        }
        int i4 = i;
        int i5 = i2;
        UgSSdblux = BVWVeKmIb.UwABhz(arrayList, w1oFEcp8);
        List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, "renderMode", 1.5f, false, null, false, 486));
        List w1oFEcp82 = oq9Xze3p.w1oFEcp8(Integer.valueOf(i4), 5, 9);
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(w1oFEcp82, 10));
        Iterator it2 = w1oFEcp82.iterator();
        while (it2.hasNext()) {
            int intValue = ((Number) it2.next()).intValue();
            yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(intValue, intValue + 4);
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
            Iterator it3 = rinpGNjq6.iterator();
            while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it3;
                if (vga4y9fVar2.QVd7WzeM) {
                    arrayList3.add(ezDzCv6(vga4y9fVar2.nextInt(), "Type"));
                }
            }
            arrayList2.add(new Rq51cP("", TimelineKeyframeEngine.ezDzCv6, null, null, 0.5f, false, arrayList3, false, 430));
        }
        HFMOOd6dn = BVWVeKmIb.UwABhz(arrayList2, LjzdkTaiR);
        List<DataModel_yluye> w1oFEcp83 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("Classic", ul9uLJUM), new DataModel_yluye("Anamorphic Blue", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 0.9f, 0.7f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.55f, 0.75f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131033), yiQlMh29.f6rOkeW(f6rOkeW(2), 1.3f, 1.8f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.35f, 0.6f, 1.0f), TimelineKeyframeEngine.ezDzCv6, 0.1f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130777), yiQlMh29.f6rOkeW(f6rOkeW(2), 0.5f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.5f, 0.7f, 1.0f), 0.8f, 0.35f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130649), yiQlMh29.f6rOkeW(f6rOkeW(11), 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.5f, 0.75f, 1.0f), TimelineKeyframeEngine.ezDzCv6, 0.08f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130781), yiQlMh29.f6rOkeW(f6rOkeW(6), 0.3f, TimelineKeyframeEngine.ezDzCv6, 1.1f, TimelineKeyframeEngine.ezDzCv6, l844Z(0.5f, 0.7f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 7.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 129493), yiQlMh29.f6rOkeW(f6rOkeW(3), 0.25f, 1.2f, 1.8f, TimelineKeyframeEngine.ezDzCv6, l844Z(0.4f, 0.6f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131025))), new DataModel_yluye("Warm Sun", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 1.3f, 1.6f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.75f, 0.45f), 0.75f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130905), yiQlMh29.f6rOkeW(f6rOkeW(i4), 0.9f, 0.4f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 1.0f, 0.9f), 0.2f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130905), yiQlMh29.f6rOkeW(f6rOkeW(8), 0.55f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.85f, 0.6f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 40.0f, TimelineKeyframeEngine.ezDzCv6, 0.7f, TimelineKeyframeEngine.ezDzCv6, 128477), yiQlMh29.f6rOkeW(f6rOkeW(4), 0.35f, 1.2f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131065), yiQlMh29.f6rOkeW(f6rOkeW(6), 0.3f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.7f, 0.4f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130525), yiQlMh29.f6rOkeW(f6rOkeW(7), 0.4f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.85f, 0.6f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 32.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130525))), new DataModel_yluye("Sci-Fi", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 0.9f, 0.6f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.4f, 0.9f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131033), yiQlMh29.f6rOkeW(f6rOkeW(2), 1.2f, 1.4f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.3f, 0.85f, 1.0f), TimelineKeyframeEngine.ezDzCv6, 0.08f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130777), yiQlMh29.f6rOkeW(f6rOkeW(11), 0.45f, 0.5f, TimelineKeyframeEngine.ezDzCv6, 90.0f, l844Z(0.4f, 0.9f, 1.0f), TimelineKeyframeEngine.ezDzCv6, 0.05f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130761), yiQlMh29.f6rOkeW(f6rOkeW(9), 0.6f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.7f, 0.95f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131037), yiQlMh29.f6rOkeW(f6rOkeW(3), 0.35f, 1.2f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.3f, 0.8f, 1.0f), TimelineKeyframeEngine.ezDzCv6, 0.05f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130769), yiQlMh29.f6rOkeW(f6rOkeW(5), 0.35f, 2.0f, 1.5f, TimelineKeyframeEngine.ezDzCv6, l844Z(0.3f, 0.7f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 8.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130001))), new DataModel_yluye("Stage Light", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 1.2f, 1.2f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.95f, 0.9f), 0.7f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130905), yiQlMh29.f6rOkeW(f6rOkeW(7), 0.7f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, 0.1f, 48.0f, TimelineKeyframeEngine.ezDzCv6, 0.9f, TimelineKeyframeEngine.ezDzCv6, 128253), yiQlMh29.f6rOkeW(f6rOkeW(10), 0.4f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 16.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130557), yiQlMh29.f6rOkeW(f6rOkeW(3), 0.2f, 2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.9f, 0.8f), 0.7f, 0.3f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130641))), new DataModel_yluye("Twinkle Star", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 0.9f, 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.85f, 0.9f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131033), yiQlMh29.f6rOkeW(f6rOkeW(9), 1.0f, 1.2f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, 0.25f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130809), yiQlMh29.f6rOkeW(f6rOkeW(9), 0.5f, 0.6f, TimelineKeyframeEngine.ezDzCv6, 45.0f, null, TimelineKeyframeEngine.ezDzCv6, 0.2f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130793), yiQlMh29.f6rOkeW(f6rOkeW(10), 0.3f, 0.6f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 10.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130553))), new DataModel_yluye("Subtle", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 0.7f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.93f, 0.85f), 0.8f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130909), yiQlMh29.f6rOkeW(f6rOkeW(6), 0.18f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.85f, 0.9f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 129501), yiQlMh29.f6rOkeW(f6rOkeW(4), 0.12f, 1.4f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131065))), new DataModel_yluye("Golden Hour", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 1.2f, 1.4f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.62f, 0.3f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131033), yiQlMh29.f6rOkeW(f6rOkeW(2), 0.6f, 1.2f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.6f, 0.3f), TimelineKeyframeEngine.ezDzCv6, 0.2f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130777), yiQlMh29.f6rOkeW(f6rOkeW(4), 0.3f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.8f, TimelineKeyframeEngine.ezDzCv6, 129021), yiQlMh29.f6rOkeW(f6rOkeW(i5), 0.35f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.75f, 0.45f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131037), yiQlMh29.f6rOkeW(f6rOkeW(6), 0.3f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.65f, 0.35f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 8.0f, 7.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 129501), yiQlMh29.f6rOkeW(f6rOkeW(7), 0.35f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.75f, 0.45f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130525))), new DataModel_yluye("Neon Pink", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 1.0f, 0.9f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.35f, 0.8f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131033), yiQlMh29.f6rOkeW(f6rOkeW(2), 1.0f, 1.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.3f, 0.75f), TimelineKeyframeEngine.ezDzCv6, 0.1f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130777), yiQlMh29.f6rOkeW(f6rOkeW(3), 0.4f, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.75f, 0.4f, 1.0f), TimelineKeyframeEngine.ezDzCv6, 0.06f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130769), yiQlMh29.f6rOkeW(f6rOkeW(7), 0.45f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.5f, 0.9f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 20.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130525), yiQlMh29.f6rOkeW(f6rOkeW(6), 0.3f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.8f, 0.45f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 7.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130525))), new DataModel_yluye("Headlight", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 1.3f, 0.9f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 1.0f, 0.97f), 0.55f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130905), yiQlMh29.f6rOkeW(f6rOkeW(2), 1.0f, 1.6f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.9f, 0.95f, 1.0f), 0.6f, 0.25f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130649), yiQlMh29.f6rOkeW(f6rOkeW(7), 0.6f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 1.0f, 0.95f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 36.0f, TimelineKeyframeEngine.ezDzCv6, 0.6f, TimelineKeyframeEngine.ezDzCv6, 128477), yiQlMh29.f6rOkeW(f6rOkeW(3), 0.2f, 1.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 1.0f, 1.0f), 0.8f, 0.4f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130641))), new DataModel_yluye("Deep Space", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(8), 0.7f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.65f, 0.8f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 48.0f, TimelineKeyframeEngine.ezDzCv6, 0.8f, TimelineKeyframeEngine.ezDzCv6, 128477), yiQlMh29.f6rOkeW(f6rOkeW(10), 0.4f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.7f, 0.85f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 20.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130525), yiQlMh29.f6rOkeW(f6rOkeW(i4), 1.0f, 0.8f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.6f, 0.75f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131033), yiQlMh29.f6rOkeW(f6rOkeW(5), 0.3f, 1.8f, 1.4f, TimelineKeyframeEngine.ezDzCv6, l844Z(0.5f, 0.7f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 5.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130001), yiQlMh29.f6rOkeW(f6rOkeW(5), 0.25f, 1.0f, 2.1f, TimelineKeyframeEngine.ezDzCv6, l844Z(0.7f, 0.6f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 5.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130001))), new DataModel_yluye("Rainbow Ghosts", oq9Xze3p.w1oFEcp8(yiQlMh29.f6rOkeW(f6rOkeW(i4), 0.9f, 0.8f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 1.0f, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131033), yiQlMh29.f6rOkeW(f6rOkeW(4), 0.55f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, 0.35f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.4f, TimelineKeyframeEngine.ezDzCv6, 128765), yiQlMh29.f6rOkeW(f6rOkeW(6), 0.45f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 12.0f, TimelineKeyframeEngine.ezDzCv6, 1.1f, 1.0f, 120317), yiQlMh29.f6rOkeW(f6rOkeW(i5), 0.3f, TimelineKeyframeEngine.ezDzCv6, 1.5f, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 6.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.4f, 122357), yiQlMh29.f6rOkeW(f6rOkeW(3), 0.3f, 1.5f, 1.7f, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0.6f, 122865))));
        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(w1oFEcp83, 10));
        for (DataModel_yluye yluyeVar : w1oFEcp83) {
            String str4 = (String) yluyeVar.ADIKda;
            List list = (List) yluyeVar.AAWjF6fH;
            String lowerCase = str4.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String replace = lowerCase.replace(' ', '_');
            replace.getClass();
            list.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i6 = i4; i6 < 13; i6++) {
                yiQlMh29 yiqlmh292 = (yiQlMh29) BVWVeKmIb.rhcemTaC(list, i6 - 1);
                if (yiqlmh292 != null) {
                    linkedHashMap.putAll(yiqlmh292.whjgU(i6));
                } else {
                    linkedHashMap.put(ezDzCv6(i6, "Type"), Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                }
            }
            arrayList4.add(new uhcXuDzt0(replace, str4, linkedHashMap));
        }
        pCMOplmOO = arrayList4;
        YngGl f6rOkeW2 = yEC81i.f6rOkeW("lens_flare");
        ArrayList arrayList5 = UgSSdblux;
        ArrayList arrayList6 = HFMOOd6dn;
        int size = arrayList4.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList4.get(i7);
            i7++;
            uhcXuDzt0 uhcxudzt0 = (uhcXuDzt0) obj;
            if (uhcxudzt0.whjgU.equals("Warm Sun")) {
                LinkedHashMap QsFrG = P70L5.QsFrG(uhcxudzt0.ezDzCv6, P70L5.VIhQS3(new DataModel_yluye("lightX", Float.valueOf(-0.2f)), new DataModel_yluye("lightY", Float.valueOf(-0.24f))));
                List LjzdkTaiR2 = Timeline_xc1.LjzdkTaiR(new ka4UsLT1M("Color", "colorR", "colorG", "colorB", null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008));
                yLL1s yll1s2 = new yLL1s(i4, i5, i4);
                ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(yll1s2, 10));
                Iterator it4 = yll1s2.iterator();
                while (true) {
                    vga4y9f vga4y9fVar3 = (vga4y9f) it4;
                    if (!vga4y9fVar3.QVd7WzeM) {
                        ADIKda = new ObpsH("lens_flare", "Lens Flare", "Generator", arrayList5, arrayList6, null, QsFrG, null, TimelineKeyframeEngine.ezDzCv6, null, BVWVeKmIb.UwABhz(arrayList7, LjzdkTaiR2), null, null, null, Timeline_xc1.LjzdkTaiR(new kGSD9xLP("occluder", "Occlusion Layer", "Occlusion", k2pIL3F2.VISUAL, 48)), null, null, null, null, null, 0, f6rOkeW2, null, null, 125794208);
                        return;
                    }
                    int nextInt2 = vga4y9fVar3.nextInt();
                    arrayList7.add(new ka4UsLT1M(lwH0w.ADIKda(nextInt2, "Object ", " Color"), ezDzCv6(nextInt2, "R"), ezDzCv6(nextInt2, "G"), ezDzCv6(nextInt2, "B"), null, TimelineKeyframeEngine.ezDzCv6, null, null, null, 1008));
                }
            }
        }
        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
    }

    public static Integer HFMOOd6dn(String str) {
        int intValue;
        str.getClass();
        if (!str.startsWith("o")) {
            return null;
        }
        String A05T2PMh = FrFCZD.A05T2PMh(1, str);
        int length = A05T2PMh.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (!Character.isDigit(A05T2PMh.charAt(i))) {
                A05T2PMh = A05T2PMh.substring(0, i);
                break;
            }
            i++;
        }
        if (A05T2PMh.length() == 0) {
            return null;
        }
        String A05T2PMh2 = FrFCZD.A05T2PMh(A05T2PMh.length() + 1, str);
        Integer wDcZsq = IfHYK.wDcZsq(10, A05T2PMh);
        if (wDcZsq == null || 1 > (intValue = wDcZsq.intValue()) || intValue >= 13 || !whjgU.contains(A05T2PMh2)) {
            return null;
        }
        return wDcZsq;
    }

    public static String UgSSdblux(int i) {
        return lwH0w.ADIKda(i, "Object ", " ");
    }

    public static String ezDzCv6(int i, String str) {
        str.getClass();
        return "o" + i + str;
    }

    public static yiQlMh29 f6rOkeW(int i) {
        switch (i) {
            case 1:
                return new yiQlMh29(1, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.92f, 0.8f), 0.6f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130908);
            case 2:
                return new yiQlMh29(2, 0.8f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.6f, 0.78f, 1.0f), TimelineKeyframeEngine.ezDzCv6, 0.12f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 130268);
            case 3:
                return new yiQlMh29(3, 0.35f, 1.4f, 1.4f, l844Z(0.7f, 1.0f, 0.85f), 0.3f, 0.1f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130640);
            case 4:
                return new yiQlMh29(4, 0.35f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, 0.25f, TimelineKeyframeEngine.ezDzCv6, 0.6f, 128764);
            case 5:
                return new yiQlMh29(5, 0.45f, 1.5f, 1.6f, l844Z(0.7f, 0.85f, 1.0f), 0.2f, 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 129616);
            case 6:
                return new yiQlMh29(6, 0.35f, TimelineKeyframeEngine.ezDzCv6, 1.0f, l844Z(0.75f, 0.9f, 1.0f), 0.35f, 0.5f, 8.0f, 0.9f, 118868);
            case 7:
                return new yiQlMh29(7, 0.55f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.92f, 0.8f), TimelineKeyframeEngine.ezDzCv6, 0.15f, 28.0f, 0.8f, 128220);
            case 8:
                return new yiQlMh29(8, 0.5f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.9f, 0.75f), TimelineKeyframeEngine.ezDzCv6, 0.5f, 24.0f, 0.5f, 128220);
            case 9:
                return new yiQlMh29(9, 0.8f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, 0.3f, 2.0f, TimelineKeyframeEngine.ezDzCv6, 130300);
            case 10:
                return new yiQlMh29(10, 0.45f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(1.0f, 0.95f, 0.85f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 12.0f, 0.5f, 128476);
            case 11:
                return new yiQlMh29(11, 0.6f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, l844Z(0.6f, 0.8f, 1.0f), TimelineKeyframeEngine.ezDzCv6, 0.15f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 130780);
            case 12:
                return new yiQlMh29(12, 0.4f, TimelineKeyframeEngine.ezDzCv6, 1.3f, l844Z(1.0f, 0.85f, 0.7f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 5.0f, 0.8f, 128468);
            default:
                return new yiQlMh29(0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 131070);
        }
    }

    public static DataModel_ghIqyIBc l844Z(float f, float f2, float f3) {
        return new DataModel_ghIqyIBc(Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
    }

    public static uPO8W pCMOplmOO(int i, String str, String str2, float f, float f2, float f3, float f4, int i2) {
        float f5 = (i2 & 64) != 0 ? 1.0f : f4;
        return new uPO8W(ezDzCv6(i, str2), UgSSdblux(i) + P70L5.EdgpIq(str2, ezDzCv6), f, f2, f3, f5, null, str, null, 0, false, null, false, null, null, 32064);
    }

    public static uPO8W ul9uLJUM(String str, String str2, float f) {
        return new uPO8W(str, str2, f, -2.0f, 2.0f, 1000.0f, null, null, null, 1, false, null, false, null, null, 32192);
    }

    public static ObpsH whjgU() {
        return ADIKda;
    }
}
