package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class Yd2KZ {
    public static final DataModel_eQlr9C f6rOkeW = new DataModel_eQlr9C("(\\d+)\\s*$");

    public static final float ezDzCv6(bcOBOeMNL bcoboemnl) {
        return ((Number) bcoboemnl.getValue()).floatValue();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void f6rOkeW(defpackage.bfH7b6 r38, defpackage.ib3rYY r39, defpackage.utsFAYc r40, defpackage.yuVIJjIt r41, long MediaCodec_r42, defpackage.xIoW1C r44, float r45, long r46, defpackage.HZG6iE9 r48, defpackage.dLG4I r49, defpackage.xxxBs8 r50, defpackage.PoseTrack_A9wpCYS r51, int r52) {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Yd2KZ.f6rOkeW(bfH7b6, ib3rYY, utsFAYc, yuVIJjIt, long, xIoW1C, float, long, HZG6iE9, dLG4I, xxxBs8, PoseTrack_A9wpCYS, int):void");
    }

    public static final void l844Z(GH189hEdB gH189hEdB, u6rhnCywH u6rhncywh, long j, float f) {
        float f2;
        Map map = u6rhncywh.ADIKda;
        map.getClass();
        Float f3 = (Float) map.get("rot");
        if (f3 != null) {
            if (Math.abs(f3.floatValue()) > Float.MAX_VALUE) {
                f3 = null;
            }
            if (f3 != null) {
                f2 = f3.floatValue();
                double j8bBm6Bc = (EffectDef_p54LN8d.j8bBm6Bc(f2, -720.0f, 720.0f) * 3.1415927f) / 180.0f;
                float cos = (float) Math.cos(j8bBm6Bc);
                float sin = (float) Math.sin(j8bBm6Bc);
                long floatToRawIntBits = (Float.floatToRawIntBits(cos) << 32) | (Float.floatToRawIntBits(sin) & 4294967295L);
                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.AAWjF6fH, j, GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda(floatToRawIntBits, gH189hEdB.JYycKj(9.0f) + f)), gH189hEdB.JYycKj(4.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.IexGxNR, j, GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda(floatToRawIntBits, gH189hEdB.JYycKj(8.0f) + f)), gH189hEdB.JYycKj(2.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
            }
        }
        f2 = TimelineKeyframeEngine.ezDzCv6;
        double j8bBm6Bc2 = (EffectDef_p54LN8d.j8bBm6Bc(f2, -720.0f, 720.0f) * 3.1415927f) / 180.0f;
        float cos2 = (float) Math.cos(j8bBm6Bc2);
        float sin2 = (float) Math.sin(j8bBm6Bc2);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(cos2) << 32) | (Float.floatToRawIntBits(sin2) & 4294967295L);
        GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.AAWjF6fH, j, GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda(floatToRawIntBits2, gH189hEdB.JYycKj(9.0f) + f)), gH189hEdB.JYycKj(4.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
        GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.IexGxNR, j, GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda(floatToRawIntBits2, gH189hEdB.JYycKj(8.0f) + f)), gH189hEdB.JYycKj(2.0f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0140, code lost:
    
        r5 = r4 * 0.7853981633974483d;
        r14 = r1;
        r10 = (java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat(r7) + ((float) (java.lang.Math.cos(r5) * r14))) << r24) | (java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat(r18) + ((float) (java.lang.Math.sin(r5) * r14))) & 4294967295L);
        r4 = r4 + 1;
        r15 = r24;
        r1 = r28;
        UI_r6 = r18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList ul9uLJUM(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, bcOBOeMNL bcoboemnl6, float f, float f2, bcOBOeMNL bcoboemnl7, bcOBOeMNL bcoboemnl8, long j) {
        long floatToRawIntBits;
        long floatToRawIntBits2;
        long j2;
        float[] NypfFTf;
        Iterator it;
        float f3 = f;
        float f4 = f2;
        epRcyLS eprcyls = new epRcyLS((yuVIJjIt) bcoboemnl.getValue(), ((gGXc3OEx) bcoboemnl2.getValue()).f6rOkeW, j, (xIoW1C) bcoboemnl3.getValue(), ezDzCv6(bcoboemnl4), ((GXIrryl0) bcoboemnl5.getValue()).f6rOkeW, 0);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((ib3rYY) bcoboemnl6.getValue()).pCMOplmOO.iterator();
        char c = 0;
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            u6rhnCywH u6rhncywh = (u6rhnCywH) next;
            utsFAYc utsfayc = (utsFAYc) bcoboemnl7.getValue();
            Sbd8iluR sbd8iluR = (Sbd8iluR) bcoboemnl8.getValue();
            float[] fArr = sbd8iluR != null ? sbd8iluR.f6rOkeW : null;
            Djsh1Uwy djsh1Uwy = u6rhncywh.ezDzCv6;
            float f5 = u6rhncywh.l844Z;
            float f6 = u6rhncywh.ul9uLJUM;
            char c2 = ' ';
            if (djsh1Uwy == Djsh1Uwy.FRONT || djsh1Uwy == Djsh1Uwy.BEND) {
                if (utsfayc == null || fArr == null || (NypfFTf = EffectDef_ts0.NypfFTf(utsfayc, fArr, f6, f5)) == null) {
                    floatToRawIntBits = Float.floatToRawIntBits(f6) << 32;
                    floatToRawIntBits2 = Float.floatToRawIntBits(f5) & 4294967295L;
                } else {
                    float UI_f7 = NypfFTf[c];
                    float f8 = NypfFTf[1];
                    long floatToRawIntBits3 = Float.floatToRawIntBits(UI_f7);
                    long floatToRawIntBits4 = Float.floatToRawIntBits(f8);
                    floatToRawIntBits = floatToRawIntBits3 << 32;
                    floatToRawIntBits2 = floatToRawIntBits4 & 4294967295L;
                }
                j2 = floatToRawIntBits | floatToRawIntBits2;
            } else {
                j2 = (Float.floatToRawIntBits(u6rhncywh.HFMOOd6dn) & 4294967295L) | (Float.floatToRawIntBits(u6rhncywh.UgSSdblux) << 32);
            }
            GXIrryl0 whjgU = eprcyls.whjgU(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
            if (whjgU != null) {
                long j3 = whjgU.f6rOkeW;
                int i3 = (int) (j3 >> 32);
                int i4 = (int) (j3 & 4294967295L);
                it = it2;
                long floatToRawIntBits5 = (Float.floatToRawIntBits(EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat(i4), f3, Math.max(f3, Float.intBitsToFloat((int) (j & 4294967295L)) - f3))) & 4294967295L) | (Float.floatToRawIntBits(EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat(i3), f3, Math.max(f3, Float.intBitsToFloat((int) (j >> 32)) - f3))) << 32);
                int i5 = 0;
                while (i5 < 8 && !arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        char c3 = c2;
                        YYJejRno yYJejRno = (YYJejRno) obj;
                        int i7 = size;
                        int Ads_i8 = i4;
                        if (GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(yYJejRno.ezDzCv6, floatToRawIntBits5)) < f4) {
                            break;
                        }
                        c2 = c3;
                        size = i7;
                        f4 = f2;
                        i4 = Ads_i8;
                    }
                }
                arrayList.add(new YYJejRno(u6rhncywh, j3, floatToRawIntBits5, i));
            } else {
                it = it2;
            }
            it2 = it;
            f3 = f;
            f4 = f2;
            i = i2;
            c = 0;
        }
        return arrayList;
    }

    public static final OEaAD whjgU(YYJejRno yYJejRno, float f) {
        OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
        long j = yYJejRno.ezDzCv6;
        int i = (int) (4294967295L & j);
        f6rOkeW2.AAWjF6fH(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat(i) - f);
        int i2 = (int) (j >> 32);
        f6rOkeW2.ADIKda(Float.intBitsToFloat(i2) + f, Float.intBitsToFloat(i));
        f6rOkeW2.ADIKda(Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + f);
        f6rOkeW2.ADIKda(Float.intBitsToFloat(i2) - f, Float.intBitsToFloat(i));
        f6rOkeW2.UgSSdblux();
        return f6rOkeW2;
    }
}
