package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Model3D_kWqxv {
    public static final List f6rOkeW = oq9Xze3p.w1oFEcp8("left", "center", "right");
    public static final List whjgU = oq9Xze3p.w1oFEcp8("flat", "round");
    public static final List ezDzCv6 = oq9Xze3p.w1oFEcp8("front", "side", "back");

    public static Map HFMOOd6dn(float f, float f2) {
        return P70L5.VIhQS3(new DataModel_yluye("baseColorFactor.r", Float.valueOf(f)), new DataModel_yluye("baseColorFactor.g", Float.valueOf(f)), new DataModel_yluye("baseColorFactor.Ads_b", Float.valueOf(f)), new DataModel_yluye("metallicFactor", Float.valueOf(TimelineKeyframeEngine.ezDzCv6)), new DataModel_yluye("roughnessFactor", Float.valueOf(f2)));
    }

    public static oc864eBag UgSSdblux(BNCXrIt bNCXrIt, GJCoMO1Io gJCoMO1Io, OeH2scV0n oeH2scV0n) {
        bNCXrIt.getClass();
        oeH2scV0n.getClass();
        gUgBW1mY gugbw1my = LIjGp.f6rOkeW;
        GLRender_p0i3W26S p0i3w26s = new GLRender_p0i3W26S(24, bNCXrIt, gJCoMO1Io, oeH2scV0n);
        esUJvG esujvg = new esUJvG(bNCXrIt, gJCoMO1Io);
        ArrayList arrayList = gJCoMO1Io.f6rOkeW;
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long j2 = 0;
            while (((gJkQW) obj).f6rOkeW.f6rOkeW.iterator().hasNext()) {
                j2 += ((float[]) UI_r6.next()).length * 4;
            }
            j += j2;
        }
        return LIjGp.f6rOkeW(esujvg, j, p0i3w26s);
    }

    public static DataModel_yluye ezDzCv6(BNCXrIt bNCXrIt, GJCoMO1Io gJCoMO1Io) {
        bNCXrIt.getClass();
        float f = bNCXrIt.UgSSdblux / 200.0f;
        return new DataModel_yluye(Float.valueOf((gJCoMO1Io.ul9uLJUM - gJCoMO1Io.whjgU) * f), Float.valueOf((gJCoMO1Io.l844Z - gJCoMO1Io.ezDzCv6) * f));
    }

    public static PoseTrack_gUo9vfan f6rOkeW(BNCXrIt bNCXrIt, GJCoMO1Io gJCoMO1Io) {
        String UhKhm3qDn = EffectDef_yk.UhKhm3qDn();
        DataModel_yluye ezDzCv62 = ezDzCv6(bNCXrIt, gJCoMO1Io);
        float floatValue = ((Number) ezDzCv62.ADIKda).floatValue();
        float floatValue2 = ((Number) ezDzCv62.AAWjF6fH).floatValue();
        x2H0KUDb1 whjgU2 = whjgU(floatValue, floatValue2, EffectDef_p54LN8d.j8bBm6Bc(bNCXrIt.HFMOOd6dn, bNCXrIt.pCMOplmOO * 2.0f * bNCXrIt.UgSSdblux, 4000.0f));
        H2ruV h2ruV = new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        Map HFMOOd6dn = HFMOOd6dn(1.0f, 0.45f);
        String str = null;
        int i = Token.IF;
        String str2 = null;
        Map map = null;
        return new PoseTrack_gUo9vfan(UhKhm3qDn, "text", "text", whjgU2, h2ruV, 1.0f, floatValue, floatValue2, oq9Xze3p.w1oFEcp8(new kwxop("front", "Front", str2, HFMOOd6dn, map, str, i), new kwxop("side", "Side", str2, HFMOOd6dn(0.12f, 0.55f), map, str, i), new kwxop("back", "Back", str2, HFMOOd6dn(1.0f, 0.45f), map, str, i)), null, "text", null, false, null, bNCXrIt, null, 133954048);
    }

    public static BNCXrIt l844Z(String str, float f) {
        str.getClass();
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(f / 8.0f, 4.0f, 4000.0f);
        return new BNCXrIt(str, (String) null, false, false, (String) null, j8bBm6Bc, j8bBm6Bc / 4.0f, TimelineKeyframeEngine.ezDzCv6, (String) null, 926);
    }

    public static PoseTrack_gUo9vfan pCMOplmOO(PoseTrack_gUo9vfan guo9vfan, float f) {
        guo9vfan.getClass();
        BNCXrIt bNCXrIt = guo9vfan.rj2oTU;
        if (bNCXrIt == null) {
            return guo9vfan;
        }
        BNCXrIt f6rOkeW2 = BNCXrIt.f6rOkeW(bNCXrIt, null, null, false, false, null, TimelineKeyframeEngine.ezDzCv6, EffectDef_p54LN8d.j8bBm6Bc(f, bNCXrIt.pCMOplmOO * 2.0f * bNCXrIt.UgSSdblux, 4000.0f), TimelineKeyframeEngine.ezDzCv6, null, null, 959);
        return PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, whjgU(guo9vfan.HFMOOd6dn, guo9vfan.pCMOplmOO, f6rOkeW2.HFMOOd6dn), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, f6rOkeW2, null, null, null, null, null, null, null, null, 133955575);
    }

    public static BNCXrIt ul9uLJUM(BNCXrIt bNCXrIt) {
        bNCXrIt.getClass();
        Float f = bNCXrIt.AAWjF6fH;
        float f2 = bNCXrIt.pCMOplmOO;
        if (f != null) {
            f2 = (ModelVideoImportPipeline.JYycKj((f2 * 200.0f) * 10000.0f) / 10000.0f) / 200.0f;
        }
        float f3 = f2;
        return BNCXrIt.f6rOkeW(bNCXrIt, null, null, false, false, null, TimelineKeyframeEngine.ezDzCv6, (4.0f * f3 * bNCXrIt.UgSSdblux) + 1.0f, f3, null, null, 319);
    }

    public static x2H0KUDb1 whjgU(float f, float f2, float f3) {
        return new x2H0KUDb1(new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (-f3) / 2.0f), new H2ruV(f, f2, f3 / 2.0f));
    }
}
