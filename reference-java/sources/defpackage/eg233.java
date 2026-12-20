package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public abstract class eg233 {
    public static final xrwK4I f6rOkeW = EffectDef_vg0.nATouEU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 7, null);
    public static final xrwK4I whjgU;

    static {
        Map map = hao1Yv.f6rOkeW;
        whjgU = EffectDef_vg0.nATouEU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 3, new zoc2E(0.1f));
        Float.floatToRawIntBits(0.5f);
        Float.floatToRawIntBits(0.5f);
        Float.floatToRawIntBits(0.5f);
        Float.floatToRawIntBits(0.5f);
    }

    public static final de0C1i ezDzCv6(Object obj, UXKMcjV uXKMcjV, OKFRHO okfrho, Float f, String str, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        if ((i2 & 8) != 0) {
            f = null;
        }
        Object NypfFTf = a9wpCYS.NypfFTf();
        Object obj2 = FIgRr.f6rOkeW;
        if (NypfFTf == obj2) {
            NypfFTf = EffectDef_lpDEzQ097.Nz1TwXGk(null);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        bcOBOeMNL bcoboemnl = (bcOBOeMNL) NypfFTf;
        Object NypfFTf2 = a9wpCYS.NypfFTf();
        if (NypfFTf2 == obj2) {
            NypfFTf2 = new trRDpaY(obj, uXKMcjV, f);
            a9wpCYS.IlzY9q(NypfFTf2);
        }
        trRDpaY trrdpay = (trRDpaY) NypfFTf2;
        Object nxY6Wnl = EffectDef_lpDEzQ097.nxY6Wnl(null, a9wpCYS);
        if (f != null && (okfrho instanceof xrwK4I)) {
            xrwK4I xrwk4i = (xrwK4I) okfrho;
            if (!EffectDef_kpF3wsvz.efpUr(xrwk4i.ezDzCv6, f)) {
                okfrho = new xrwK4I(xrwk4i.f6rOkeW, xrwk4i.whjgU, f);
            }
        }
        Object nxY6Wnl2 = EffectDef_lpDEzQ097.nxY6Wnl(okfrho, a9wpCYS);
        Object NypfFTf3 = a9wpCYS.NypfFTf();
        if (NypfFTf3 == obj2) {
            NypfFTf3 = EffectDef_kpF3wsvz.whjgU(-1, 6, null);
            a9wpCYS.IlzY9q(NypfFTf3);
        }
        Object obj3 = (A9rhusi3U) NypfFTf3;
        boolean ADIKda = a9wpCYS.ADIKda(obj3) | a9wpCYS.ADIKda(obj);
        Object NypfFTf4 = a9wpCYS.NypfFTf();
        if (ADIKda || NypfFTf4 == obj2) {
            NypfFTf4 = new b70gUx(obj3, 3, obj);
            a9wpCYS.IlzY9q(NypfFTf4);
        }
        EffectDef_wMIEmhTEE.VIhQS3((OeH2scV0n) NypfFTf4, a9wpCYS);
        boolean ADIKda2 = a9wpCYS.ADIKda(obj3) | a9wpCYS.ADIKda(trrdpay) | a9wpCYS.HFMOOd6dn(nxY6Wnl2) | a9wpCYS.HFMOOd6dn(nxY6Wnl);
        Object NypfFTf5 = a9wpCYS.NypfFTf();
        if (ADIKda2 || NypfFTf5 == obj2) {
            Object ruzapgb = new UI_ruZAPGb(obj3, trrdpay, nxY6Wnl2, nxY6Wnl, (Skjdi) null, 0);
            a9wpCYS.IlzY9q(ruzapgb);
            NypfFTf5 = ruzapgb;
        }
        EffectDef_wMIEmhTEE.HyZdy(a9wpCYS, (HZG6iE9) NypfFTf5, obj3);
        de0C1i de0c1i = (de0C1i) bcoboemnl.getValue();
        return de0c1i == null ? trrdpay.ezDzCv6 : de0c1i;
    }

    public static final de0C1i f6rOkeW(float f, xrwK4I xrwk4i, String str, PoseTrack_A9wpCYS a9wpCYS, int i) {
        if ((i & 2) != 0) {
            xrwk4i = whjgU;
        }
        xrwK4I xrwk4i2 = xrwk4i;
        if ((i & 4) != 0) {
            str = "DpAnimation";
        }
        return ezDzCv6(new zoc2E(f), EffectDef_uz.ADIKda, xrwk4i2, null, str, a9wpCYS, 0, 8);
    }

    public static final de0C1i whjgU(float f, PwOUBh pwOUBh, String str, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        int i3 = i2 & 2;
        xrwK4I xrwk4i = f6rOkeW;
        if (i3 != 0) {
            pwOUBh = xrwk4i;
        }
        if ((i2 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (pwOUBh == xrwk4i) {
            a9wpCYS.rinpGNjq6(1144108831);
            boolean ul9uLJUM = a9wpCYS.ul9uLJUM(0.01f);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ul9uLJUM || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = EffectDef_vg0.nATouEU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 3, Float.valueOf(0.01f));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            pwOUBh = (xrwK4I) NypfFTf;
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.rinpGNjq6(1144218757);
            a9wpCYS.VqSO4Lt(false);
        }
        return ezDzCv6(Float.valueOf(f), EffectDef_uz.HFMOOd6dn, pwOUBh, Float.valueOf(0.01f), str2, a9wpCYS, (i << 3) & 57344, 0);
    }
}
