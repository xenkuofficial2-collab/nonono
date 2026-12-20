package defpackage;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class jIrlR implements dLG4I {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ jIrlR(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                ((ve0l8Zy8R) obj).ETXmI(bY4lO.nccOKIk2y, rHta768t);
                return rHta768t;
            case 1:
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                GH189hEdB.rGxYDgGQl(gH189hEdB, XcKdE5p6S.efpUr, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.25f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * 0.75f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.75f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * 0.25f) & 4294967295L), Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.1f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                return rHta768t;
            case 2:
                return rHta768t;
            case 3:
                return v9PYFr2V.HFMOOd6dn(((Integer) obj).intValue(), " px");
            case 4:
                ((ixQaRVkBD) obj).getClass();
                return rHta768t;
            case 5:
                R9L5E r9l5e = (R9L5E) obj;
                r9l5e.getClass();
                return "return " + ((lfRFENUDn) r9l5e.f6rOkeW()).get(1) + ";";
            case 6:
                dVdZJMa dvdzjma = (dVdZJMa) obj;
                dvdzjma.getClass();
                if (dvdzjma instanceof EMCXCea) {
                    return "map";
                }
                if (!(dvdzjma instanceof wZSTQrWb)) {
                    Analytics_hLre3N.ADIKda();
                    return null;
                }
                wZSTQrWb wzstqrwb = (wZSTQrWb) dvdzjma;
                String str = wzstqrwb.f6rOkeW.f6rOkeW;
                AssetMgmt_rZXh6A5 rzxh6a5 = wzstqrwb.ezDzCv6;
                return v9PYFr2V.AAWjF6fH(str, (rzxh6a5 != null ? ((float[]) rzxh6a5.ADIKda).length : 0) > 1 ? ":mb" : "");
            case 7:
                Map singletonMap = Collections.singletonMap("angle", Float.valueOf((0.5f - (((float) Math.cos(EffectDef_p54LN8d.j8bBm6Bc(((Float) obj).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 3.1415927f)) * 0.5f)) * 90.0f));
                singletonMap.getClass();
                return singletonMap;
            case 8:
                Map singletonMap2 = Collections.singletonMap("shiftX", Float.valueOf(0.5f - (((float) Math.cos(EffectDef_p54LN8d.j8bBm6Bc(((Float) obj).floatValue(), TimelineKeyframeEngine.ezDzCv6, 1.0f) * 3.1415927f)) * 0.5f)));
                singletonMap2.getClass();
                return singletonMap2;
            case 9:
                int intValue = ((Integer) obj).intValue() % 360;
                return String.valueOf(intValue + ((((intValue ^ 360) & ((-intValue) | intValue)) >> 31) & 360));
            case 10:
                int intValue2 = ((Integer) obj).intValue() % 360;
                return String.valueOf(intValue2 + ((((intValue2 ^ 360) & ((-intValue2) | intValue2)) >> 31) & 360));
            case 11:
                int intValue3 = ((Integer) obj).intValue() % 360;
                return String.valueOf(intValue3 + ((((intValue3 ^ 360) & ((-intValue3) | intValue3)) >> 31) & 360));
            case 12:
                GH189hEdB gH189hEdB2 = (GH189hEdB) obj;
                gH189hEdB2.getClass();
                float JYycKj = gH189hEdB2.JYycKj(1.5f);
                float JYycKj2 = gH189hEdB2.JYycKj(3.0f);
                float JYycKj3 = gH189hEdB2.JYycKj(4.5f);
                GH189hEdB.rGxYDgGQl(gH189hEdB2, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(JYycKj) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(JYycKj) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB2.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                long j = XcKdE5p6S.LjzdkTaiR;
                long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) / 4.0f) & 4294967295L);
                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32)) - JYycKj3;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L)) / 2.0f;
                GH189hEdB.IexGxNR(gH189hEdB2, j, floatToRawIntBits, (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                return rHta768t;
            case 13:
                GH189hEdB gH189hEdB3 = (GH189hEdB) obj;
                gH189hEdB3.getClass();
                GH189hEdB.rGxYDgGQl(gH189hEdB3, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB3.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB.IexGxNR(gH189hEdB3, XcKdE5p6S.LjzdkTaiR, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32)) / 4.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() & 4294967295L)) / 4.0f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB3.l844Z() & 4294967295L)) / 2.0f) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                return rHta768t;
            case 14:
                GH189hEdB gH189hEdB4 = (GH189hEdB) obj;
                gH189hEdB4.getClass();
                float JYycKj4 = gH189hEdB4.JYycKj(1.5f);
                float JYycKj5 = gH189hEdB4.JYycKj(4.5f);
                GH189hEdB.rGxYDgGQl(gH189hEdB4, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB4.l844Z() >> 32)) - JYycKj4) << 32) | (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB4.l844Z() >> 32)) - JYycKj4) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB4.l844Z() & 4294967295L))) & 4294967295L), gH189hEdB4.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB.IexGxNR(gH189hEdB4, XcKdE5p6S.LjzdkTaiR, (Float.floatToRawIntBits(JYycKj4) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB4.l844Z() & 4294967295L)) / 4.0f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB4.l844Z() >> 32)) - JYycKj5) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB4.l844Z() & 4294967295L)) / 2.0f) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                return rHta768t;
            case 15:
                GH189hEdB gH189hEdB5 = (GH189hEdB) obj;
                gH189hEdB5.getClass();
                float JYycKj6 = gH189hEdB5.JYycKj(1.5f);
                float JYycKj7 = gH189hEdB5.JYycKj(3.0f);
                float JYycKj8 = gH189hEdB5.JYycKj(4.5f);
                GH189hEdB.rGxYDgGQl(gH189hEdB5, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(JYycKj6) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB5.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(JYycKj6) & 4294967295L), gH189hEdB5.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB5.l844Z() >> 32)) / 2.0f;
                GH189hEdB.IexGxNR(gH189hEdB5, XcKdE5p6S.LjzdkTaiR, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB5.l844Z() >> 32)) / 4.0f) << 32) | (Float.floatToRawIntBits(JYycKj7) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB5.l844Z() & 4294967295L)) - JYycKj8) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                return rHta768t;
            case 16:
                GH189hEdB gH189hEdB6 = (GH189hEdB) obj;
                gH189hEdB6.getClass();
                GH189hEdB.rGxYDgGQl(gH189hEdB6, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB6.l844Z() & 4294967295L)) / 2.0f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB6.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB6.l844Z() & 4294967295L)) / 2.0f) & 4294967295L), gH189hEdB6.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                GH189hEdB.IexGxNR(gH189hEdB6, XcKdE5p6S.LjzdkTaiR, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB6.l844Z() >> 32)) / 4.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB6.l844Z() & 4294967295L)) / 4.0f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB6.l844Z() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB6.l844Z() & 4294967295L)) / 2.0f) & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 120);
                return rHta768t;
            case 17:
                GH189hEdB gH189hEdB7 = (GH189hEdB) obj;
                gH189hEdB7.getClass();
                float JYycKj9 = gH189hEdB7.JYycKj(1.5f);
                float JYycKj10 = gH189hEdB7.JYycKj(4.5f);
                GH189hEdB.rGxYDgGQl(gH189hEdB7, XcKdE5p6S.nxY6Wnl, (Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB7.l844Z() & 4294967295L)) - JYycKj9) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB7.l844Z() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB7.l844Z() & 4294967295L)) - JYycKj9) & 4294967295L), gH189hEdB7.JYycKj(1.5f), 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                long j2 = XcKdE5p6S.LjzdkTaiR;
                long floatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB7.l844Z() >> 32)) / 4.0f) << 32) | (Float.floatToRawIntBits(JYycKj9) & 4294967295L);
                float intBitsToFloat4 = Float.intBitsToFloat((int) (gH189hEdB7.l844Z() >> 32)) / 2.0f;
                GH189hEdB.IexGxNR(gH189hEdB7, j2, floatToRawIntBits2, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB7.l844Z() & 4294967295L)) - JYycKj10) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat4) << 32), TimelineKeyframeEngine.ezDzCv6, null, 120);
                return rHta768t;
            case 18:
                ((OeH2scV0n) obj).f6rOkeW();
                return rHta768t;
            case 19:
                Map singletonMap3 = Collections.singletonMap("travel", Float.valueOf(((Float) obj).floatValue() * 2.0f));
                singletonMap3.getClass();
                return singletonMap3;
            case 20:
                return new YWZ9qI(((Float) obj).floatValue());
            case 21:
                return new YWZ9qI(((Integer) obj).intValue());
            case 22:
                return Integer.valueOf((int) ((YWZ9qI) obj).f6rOkeW);
            case 23:
                return new YWZ9qI(((zoc2E) obj).ADIKda);
            case 24:
                return new zoc2E(((YWZ9qI) obj).f6rOkeW);
            case 25:
                sSLkG sslkg = (sSLkG) obj;
                return new nHIu5uD(Float.intBitsToFloat((int) (sslkg.f6rOkeW >> 32)), Float.intBitsToFloat((int) (sslkg.f6rOkeW & 4294967295L)));
            case 26:
                nHIu5uD nhiu5ud = (nHIu5uD) obj;
                return new sSLkG((Float.floatToRawIntBits(nhiu5ud.f6rOkeW) << 32) | (Float.floatToRawIntBits(nhiu5ud.whjgU) & 4294967295L));
            case 27:
                gGXc3OEx ggxc3oex = (gGXc3OEx) obj;
                return new nHIu5uD(Float.intBitsToFloat((int) (ggxc3oex.f6rOkeW >> 32)), Float.intBitsToFloat((int) (ggxc3oex.f6rOkeW & 4294967295L)));
            case 28:
                nHIu5uD nhiu5ud2 = (nHIu5uD) obj;
                return new gGXc3OEx((Float.floatToRawIntBits(nhiu5ud2.f6rOkeW) << 32) | (Float.floatToRawIntBits(nhiu5ud2.whjgU) & 4294967295L));
            default:
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj;
                return new nHIu5uD(Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)), Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW & 4294967295L)));
        }
    }
}
