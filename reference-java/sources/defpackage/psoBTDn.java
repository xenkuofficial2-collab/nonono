package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class psoBTDn {
    public final xTCUf4aI HFMOOd6dn;
    public final LinkedHashMap UgSSdblux;
    public final float ezDzCv6;
    public final List f6rOkeW;
    public final int l844Z;
    public final float ul9uLJUM;
    public final float whjgU;

    public psoBTDn(List list, float f, float f2, float f3, int i) {
        this.f6rOkeW = list;
        this.whjgU = f;
        this.ezDzCv6 = f2;
        this.ul9uLJUM = f3;
        this.l844Z = i;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv < 16 ? 16 : ABtCvv);
        for (Object obj : list) {
            linkedHashMap.put(((wrznDVW) obj).f6rOkeW, obj);
        }
        this.UgSSdblux = linkedHashMap;
        this.HFMOOd6dn = new xTCUf4aI(new RYI1CIZ(this, 0));
    }

    public static HashMap yzolvGg(psoBTDn psobtdn, hykPaUvU hykpauvu, long j, Timeline_DK9QFO dk9qfo) {
        return psobtdn.ETXmI(hykpauvu, j, dk9qfo, BVWVeKmIb.ChGta(psobtdn.UgSSdblux.keySet()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x0101, code lost:
    
        if (r12 != null) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map AAWjF6fH(LinkedHashMap linkedHashMap, hykPaUvU hykpauvu, long j, Timeline_DK9QFO dk9qfo) {
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        hykPaUvU hykpauvu2;
        long j2;
        float f;
        FibivntCh fibivntCh;
        QoGMi qoGMi;
        m9fuUr f6rOkeW;
        char c;
        Iterator it;
        LinkedHashMap linkedHashMap4;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float UI_f7;
        float f8;
        float Ads_f9;
        float f10;
        m9fuUr m9fuur;
        m9fuUr m9fuur2;
        float f11;
        float f12;
        float f13;
        m9fuUr m9fuur3;
        float f14;
        float f15;
        nyPG7 nypg7;
        psoBTDn psobtdn = this;
        hykpauvu.getClass();
        QoGMi ul9uLJUM = psobtdn.ul9uLJUM();
        ul9uLJUM.getClass();
        boolean Ads_z = ul9uLJUM.ezDzCv6;
        float f16 = TimelineKeyframeEngine.ezDzCv6;
        if (Ads_z) {
            linkedHashMap3 = linkedHashMap;
            hykpauvu2 = hykpauvu;
            j2 = j;
            f = 100.0f;
        } else {
            linkedHashMap2 = null;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                m9fuUr m9fuur4 = (m9fuUr) entry.getValue();
                wrznDVW wrzndvw = (wrznDVW) ul9uLJUM.whjgU.get(str);
                if (wrzndvw == null || (fibivntCh = wrzndvw.qLct9R1Ik) == null || fibivntCh.whjgU()) {
                    qoGMi = ul9uLJUM;
                } else {
                    fHqyRIS f6rOkeW2 = EB0R1dRr.f6rOkeW(ul9uLJUM, hykpauvu, wrzndvw, j, dk9qfo);
                    qoGMi = ul9uLJUM;
                    if (f6rOkeW2 != null) {
                        m9fuur4.getClass();
                        float f17 = f6rOkeW2.UgSSdblux;
                        float f18 = f6rOkeW2.l844Z;
                        float f19 = f6rOkeW2.ul9uLJUM;
                        float f20 = f6rOkeW2.ezDzCv6;
                        float f21 = f6rOkeW2.whjgU;
                        float f22 = f6rOkeW2.f6rOkeW;
                        if (f22 == f16 && f21 == f16 && f20 == f16 && f19 == f16 && f18 == f16 && f17 == f16) {
                            f6rOkeW = m9fuur4;
                        } else {
                            float f23 = f16;
                            float f24 = m9fuur4.f6rOkeW + f22;
                            float f25 = m9fuur4.whjgU + f21;
                            float f26 = m9fuur4.l844Z + f20;
                            float f27 = (f19 / 100.0f) + m9fuur4.ezDzCv6;
                            float f28 = (f18 / 100.0f) + m9fuur4.ul9uLJUM;
                            float f29 = m9fuur4.UgSSdblux;
                            f6rOkeW = m9fuUr.f6rOkeW(m9fuur4, f24, f25, f27, f28, f26, f17 == f23 ? f29 : EffectDef_p54LN8d.j8bBm6Bc((f17 / 100.0f) + f29, f23, 1.0f), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1984);
                        }
                        if (f6rOkeW != m9fuur4) {
                            if (linkedHashMap2 == null) {
                                linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                            }
                            linkedHashMap2.put(str, f6rOkeW);
                        }
                    }
                }
                ul9uLJUM = qoGMi;
                f16 = TimelineKeyframeEngine.ezDzCv6;
            }
            linkedHashMap3 = linkedHashMap;
            hykpauvu2 = hykpauvu;
            j2 = j;
            f = 100.0f;
        }
        linkedHashMap2 = linkedHashMap3;
        char c2 = 6;
        float[] fArr = new float[6];
        LinkedHashMap linkedHashMap5 = null;
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            String str2 = (String) entry2.getKey();
            m9fuUr m9fuur5 = (m9fuUr) entry2.getValue();
            str2.getClass();
            wrznDVW UgSSdblux = psobtdn.UgSSdblux(str2);
            if (UgSSdblux != null) {
                BR5hKZl9 bR5hKZl9 = UgSSdblux.ul9uLJUM;
                FLGIkr fLGIkr = bR5hKZl9 instanceof FLGIkr ? (FLGIkr) bR5hKZl9 : null;
                if (fLGIkr != null && (nypg7 = fLGIkr.ADIKda) != null) {
                    if (!nypg7.whjgU() || nypg7.UgSSdblux != qcxform.MOVE_LAYER) {
                        nypg7 = null;
                    }
                    if (nypg7 != null) {
                        long j3 = fLGIkr.l844Z;
                        if (j3 <= 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        nypg7.ul9uLJUM().f6rOkeW(EffectDef_p54LN8d.BeCsUfuE(Timeline_t78RT.vm8bbaTX(hykpauvu2, UgSSdblux, j2), 0L, j3), fArr);
                        k2Ltq f6rOkeW3 = UgSSdblux.f6rOkeW();
                        double[] l844Z = MediaCodec_L8WylxF6.l844Z(f6rOkeW3.whjgU(), f6rOkeW3.f6rOkeW(), fArr);
                        if (l844Z != null) {
                            PoseTrack_k15LGXV whjgU = MediaCodec_L8WylxF6.whjgU(new PoseTrack_k15LGXV(m9fuur5.f6rOkeW, m9fuur5.whjgU, m9fuur5.ezDzCv6 * f, m9fuur5.ul9uLJUM * f, m9fuur5.l844Z), m9fuur5.HFMOOd6dn, m9fuur5.pCMOplmOO, f6rOkeW3.whjgU(), f6rOkeW3.f6rOkeW(), l844Z);
                            if (linkedHashMap5 == null) {
                                linkedHashMap5 = new LinkedHashMap(linkedHashMap2);
                            }
                            linkedHashMap5.put(str2, m9fuUr.f6rOkeW(m9fuur5, whjgU.f6rOkeW, whjgU.whjgU, whjgU.ezDzCv6 / f, whjgU.ul9uLJUM / f, whjgU.l844Z, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2016));
                        }
                    }
                }
            }
        }
        if (linkedHashMap5 != null) {
            linkedHashMap2 = linkedHashMap5;
        }
        Iterator it2 = linkedHashMap2.entrySet().iterator();
        LinkedHashMap linkedHashMap6 = null;
        while (it2.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it2.next();
            String str3 = (String) entry3.getKey();
            m9fuUr m9fuur6 = (m9fuUr) entry3.getValue();
            str3.getClass();
            wrznDVW UgSSdblux2 = psobtdn.UgSSdblux(str3);
            if (UgSSdblux2 != null && (UgSSdblux2.ul9uLJUM instanceof xnXlp)) {
                str3.getClass();
                String str4 = str3;
                ArrayList UhKhm3qDn = EffectDef_r20.UhKhm3qDn(hykpauvu2, str4, hykpauvu2.QVd7WzeM(str4), j2, dk9qfo, null, psobtdn.ul9uLJUM());
                if (!UhKhm3qDn.isEmpty()) {
                    Iterator it3 = UhKhm3qDn.iterator();
                    while (it3.hasNext()) {
                        if (Timeline_an1.jFnKp(((Xke4AdRM) it3.next()).f6rOkeW)) {
                            k2Ltq f6rOkeW4 = UgSSdblux2.f6rOkeW();
                            float whjgU2 = f6rOkeW4.whjgU();
                            float f6rOkeW5 = f6rOkeW4.f6rOkeW();
                            float f30 = (j - UgSSdblux2.pCMOplmOO) / 1000.0f;
                            float f31 = m9fuur6.HFMOOd6dn;
                            float f32 = m9fuur6.whjgU;
                            float f33 = m9fuur6.f6rOkeW;
                            float f34 = m9fuur6.ul9uLJUM;
                            float f35 = m9fuur6.ezDzCv6;
                            float f36 = m9fuur6.l844Z;
                            c = c2;
                            float f37 = m9fuur6.pCMOplmOO;
                            if (f30 < TimelineKeyframeEngine.ezDzCv6) {
                                f30 = TimelineKeyframeEngine.ezDzCv6;
                            }
                            Iterator it4 = UhKhm3qDn.iterator();
                            float f38 = 1.0f;
                            float f39 = 1.0f;
                            float f40 = 1.0f;
                            float f41 = TimelineKeyframeEngine.ezDzCv6;
                            float f42 = TimelineKeyframeEngine.ezDzCv6;
                            float f43 = TimelineKeyframeEngine.ezDzCv6;
                            while (it4.hasNext()) {
                                float f44 = f35;
                                Xke4AdRM xke4AdRM = (Xke4AdRM) it4.next();
                                Iterator it5 = it4;
                                String str5 = xke4AdRM.f6rOkeW;
                                Iterator it6 = it2;
                                Map map = xke4AdRM.whjgU;
                                int hashCode = str5.hashCode();
                                float f45 = psobtdn.ezDzCv6;
                                float f46 = f34;
                                float f47 = psobtdn.ul9uLJUM;
                                m9fuUr m9fuur7 = m9fuur6;
                                float f48 = f36;
                                String str6 = str4;
                                LinkedHashMap linkedHashMap7 = linkedHashMap2;
                                float f49 = f32;
                                float f50 = f37;
                                float f51 = f31;
                                switch (hashCode) {
                                    case -860844077:
                                        f2 = whjgU2;
                                        f3 = f44;
                                        f4 = f48;
                                        f5 = f41;
                                        f6 = f42;
                                        UI_f7 = f49;
                                        f8 = f50;
                                        Ads_f9 = f51;
                                        f10 = f6rOkeW5;
                                        m9fuur = m9fuur7;
                                        if (str5.equals("twitch")) {
                                            List list = rU4Rk7QB.f6rOkeW;
                                            boolean f6rOkeW6 = rU4Rk7QB.f6rOkeW(map);
                                            m9fuur2 = m9fuur;
                                            int i = this.l844Z;
                                            if (f6rOkeW6) {
                                                PoseTrack_j7lVMokh QVd7WzeM = rU4Rk7QB.QVd7WzeM(map, f30, i, false);
                                                f12 = (QVd7WzeM.f6rOkeW * f45) + f5;
                                                f42 = f6 - (QVd7WzeM.whjgU * f47);
                                                f38 *= QVd7WzeM.ezDzCv6;
                                            } else if (!jwkh1hh6.ezDzCv6(map)) {
                                                float exp = (float) Math.exp((-Timeline_an1.kYyJL6z(xke4AdRM, "decay", TimelineKeyframeEngine.ezDzCv6)) * f30);
                                                float kYyJL6z = Timeline_an1.kYyJL6z(xke4AdRM, "frequency", 14.0f) * f30;
                                                f11 = f10;
                                                float floor = (float) Math.floor(kYyJL6z);
                                                float f52 = kYyJL6z - floor;
                                                float kYyJL6z2 = Timeline_an1.kYyJL6z(xke4AdRM, "seed", TimelineKeyframeEngine.ezDzCv6) * 37.0f;
                                                float kYyJL6z3 = Timeline_an1.kYyJL6z(xke4AdRM, "strength", 0.015f) * exp * f47;
                                                f41 = (Timeline_an1.QsFrG(xke4AdRM, kYyJL6z2, floor, f52) * kYyJL6z3) + f5;
                                                f42 = f6 - (Timeline_an1.QsFrG(xke4AdRM, 11.0f + kYyJL6z2, floor, f52) * kYyJL6z3);
                                                f43 = (Timeline_an1.kYyJL6z(xke4AdRM, "rotation", 2.0f) * Timeline_an1.QsFrG(xke4AdRM, 23.0f + kYyJL6z2, floor, f52) * exp) + f43;
                                                f38 *= (Timeline_an1.kYyJL6z(xke4AdRM, "scale", 0.02f) * Timeline_an1.QsFrG(xke4AdRM, kYyJL6z2 + 41.0f, floor, f52) * exp) + 1.0f;
                                                break;
                                            } else {
                                                double[] dArr = new double[2];
                                                jwkh1hh6.f6rOkeW(jwkh1hh6.ul9uLJUM(i, map), f30, dArr);
                                                float f53 = (float) dArr[0];
                                                float f54 = (float) dArr[1];
                                                float min = Math.min(f45, f47);
                                                f12 = (f53 * min) + f5;
                                                f42 = f6 - (f54 * min);
                                            }
                                            f41 = f12;
                                            f11 = f10;
                                            break;
                                        }
                                        m9fuur2 = m9fuur;
                                        f11 = f10;
                                        f41 = f5;
                                        f42 = f6;
                                    case -591149716:
                                        float f55 = f33;
                                        f3 = f44;
                                        f4 = f48;
                                        float f56 = f41;
                                        float f57 = f42;
                                        if (str5.equals("camera_shake")) {
                                            PoseTrack_QMgeL5 EdgpIq = EffectDef_dw.EdgpIq(f30, map);
                                            float f58 = EdgpIq.ul9uLJUM;
                                            f33 = f55;
                                            Ads_f9 = f51;
                                            float kYyJL6z4 = x81uH1X.kYyJL6z(Ads_f9, whjgU2, f33, f56);
                                            UI_f7 = f49;
                                            f8 = f50;
                                            float kYyJL6z5 = x81uH1X.kYyJL6z(f8, f6rOkeW5, UI_f7, f57);
                                            f2 = whjgU2;
                                            double radians = Math.toRadians(f58);
                                            float f59 = f6rOkeW5;
                                            float cos = (float) Math.cos(radians);
                                            float sin = (float) Math.sin(radians);
                                            f41 = (((((cos * kYyJL6z4) - (sin * kYyJL6z5)) * EdgpIq.f6rOkeW()) + (EdgpIq.f6rOkeW * f47)) - kYyJL6z4) + f56;
                                            f42 = (((((cos * kYyJL6z5) + (sin * kYyJL6z4)) * EdgpIq.f6rOkeW()) + ((-EdgpIq.whjgU) * f47)) - kYyJL6z5) + f57;
                                            f43 += f58;
                                            f38 *= EdgpIq.f6rOkeW();
                                            m9fuur2 = m9fuur7;
                                            f11 = f59;
                                            break;
                                        } else {
                                            f33 = f55;
                                            UI_f7 = f49;
                                            f8 = f50;
                                            Ads_f9 = f51;
                                            f2 = whjgU2;
                                            f10 = f6rOkeW5;
                                            f5 = f56;
                                            m9fuur = m9fuur7;
                                            f6 = f57;
                                            m9fuur2 = m9fuur;
                                            f11 = f10;
                                            f41 = f5;
                                            f42 = f6;
                                        }
                                    case -341977881:
                                        f13 = f33;
                                        f3 = f44;
                                        m9fuur3 = m9fuur7;
                                        f4 = f48;
                                        f14 = f41;
                                        f15 = f42;
                                        if (str5.equals("pulse_size")) {
                                            float whjgU3 = o7Mog.whjgU(f30, map);
                                            f38 *= whjgU3;
                                            float f60 = whjgU3 - 1.0f;
                                            float f61 = (f51 - 0.5f) * whjgU2 * f60;
                                            float f62 = (f50 - 0.5f) * f6rOkeW5 * f60;
                                            float[] QVd7WzeM2 = PoseTrack_ATPsxy9L.QVd7WzeM(m9fuur3, f61, f62);
                                            f41 = f61 + QVd7WzeM2[0] + f14;
                                            f42 = f62 + QVd7WzeM2[1] + f15;
                                            f11 = f6rOkeW5;
                                            f2 = whjgU2;
                                            f33 = f13;
                                            UI_f7 = f49;
                                            f8 = f50;
                                            Ads_f9 = f51;
                                            m9fuur2 = m9fuur3;
                                            break;
                                        }
                                        f5 = f14;
                                        f6 = f15;
                                        f33 = f13;
                                        UI_f7 = f49;
                                        f8 = f50;
                                        Ads_f9 = f51;
                                        f2 = whjgU2;
                                        f10 = f6rOkeW5;
                                        m9fuur = m9fuur3;
                                        m9fuur2 = m9fuur;
                                        f11 = f10;
                                        f41 = f5;
                                        f42 = f6;
                                        break;
                                    case 3536962:
                                        f13 = f33;
                                        f3 = f44;
                                        m9fuur3 = m9fuur7;
                                        f4 = f48;
                                        f14 = f41;
                                        f15 = f42;
                                        if (str5.equals("spin")) {
                                            float f6rOkeW7 = qcFZR.f6rOkeW(f30, map);
                                            f43 += f6rOkeW7;
                                            float kYyJL6z6 = (f51 - Timeline_an1.kYyJL6z(xke4AdRM, "pivotX", 0.5f)) * whjgU2;
                                            float kYyJL6z7 = (f50 - Timeline_an1.kYyJL6z(xke4AdRM, "pivotY", 0.5f)) * f6rOkeW5;
                                            double radians2 = Math.toRadians(f6rOkeW7);
                                            float cos2 = (float) Math.cos(radians2);
                                            float sin2 = (float) Math.sin(radians2);
                                            f41 = (((kYyJL6z6 * cos2) - (kYyJL6z7 * sin2)) - kYyJL6z6) + f14;
                                            f42 = (((cos2 * kYyJL6z7) + (kYyJL6z6 * sin2)) - kYyJL6z7) + f15;
                                            f11 = f6rOkeW5;
                                            f2 = whjgU2;
                                            f33 = f13;
                                            UI_f7 = f49;
                                            f8 = f50;
                                            Ads_f9 = f51;
                                            m9fuur2 = m9fuur3;
                                            break;
                                        }
                                        f5 = f14;
                                        f6 = f15;
                                        f33 = f13;
                                        UI_f7 = f49;
                                        f8 = f50;
                                        Ads_f9 = f51;
                                        f2 = whjgU2;
                                        f10 = f6rOkeW5;
                                        m9fuur = m9fuur3;
                                        m9fuur2 = m9fuur;
                                        f11 = f10;
                                        f41 = f5;
                                        f42 = f6;
                                        break;
                                    case 109854462:
                                        f3 = f44;
                                        m9fuur3 = m9fuur7;
                                        f4 = f48;
                                        float f63 = f41;
                                        float f64 = f42;
                                        if (str5.equals("swing")) {
                                            float kYyJL6z8 = Timeline_an1.kYyJL6z(xke4AdRM, "angle", 12.0f);
                                            float kYyJL6z9 = (Timeline_an1.kYyJL6z(xke4AdRM, "phase", TimelineKeyframeEngine.ezDzCv6) / 360.0f) + (Timeline_an1.kYyJL6z(xke4AdRM, "speed", 0.5f) * f30);
                                            f13 = f33;
                                            float exp2 = ((float) Math.exp((-Timeline_an1.kYyJL6z(xke4AdRM, "decay", TimelineKeyframeEngine.ezDzCv6)) * f30)) * kYyJL6z8 * ((float) Math.sin((kYyJL6z9 - ((float) Math.floor(kYyJL6z9))) * 6.2831855f));
                                            f43 += exp2;
                                            float kYyJL6z10 = (f51 - Timeline_an1.kYyJL6z(xke4AdRM, "pivotX", 0.5f)) * whjgU2;
                                            float kYyJL6z11 = (f50 - Timeline_an1.kYyJL6z(xke4AdRM, "pivotY", TimelineKeyframeEngine.ezDzCv6)) * f6rOkeW5;
                                            double radians3 = Math.toRadians(exp2);
                                            float cos3 = (float) Math.cos(radians3);
                                            float sin3 = (float) Math.sin(radians3);
                                            f41 = (((kYyJL6z10 * cos3) - (kYyJL6z11 * sin3)) - kYyJL6z10) + f63;
                                            f42 = (((cos3 * kYyJL6z11) + (kYyJL6z10 * sin3)) - kYyJL6z11) + f64;
                                            f11 = f6rOkeW5;
                                            f2 = whjgU2;
                                            f33 = f13;
                                            UI_f7 = f49;
                                            f8 = f50;
                                            Ads_f9 = f51;
                                            m9fuur2 = m9fuur3;
                                            break;
                                        } else {
                                            f5 = f63;
                                            f6 = f64;
                                            UI_f7 = f49;
                                            f8 = f50;
                                            Ads_f9 = f51;
                                            f2 = whjgU2;
                                            f10 = f6rOkeW5;
                                            m9fuur = m9fuur3;
                                            m9fuur2 = m9fuur;
                                            f11 = f10;
                                            f41 = f5;
                                            f42 = f6;
                                            break;
                                        }
                                    case 573409800:
                                        f3 = f44;
                                        f4 = f48;
                                        float f65 = f41;
                                        float f66 = f42;
                                        if (!str5.equals("oscillate")) {
                                            f2 = whjgU2;
                                            f5 = f65;
                                            f6 = f66;
                                            f8 = f50;
                                            Ads_f9 = f51;
                                            f10 = f6rOkeW5;
                                            m9fuur = m9fuur7;
                                            UI_f7 = f49;
                                            m9fuur2 = m9fuur;
                                            f11 = f10;
                                            f41 = f5;
                                            f42 = f6;
                                            break;
                                        } else {
                                            float kYyJL6z12 = (Timeline_an1.kYyJL6z(xke4AdRM, "phase", TimelineKeyframeEngine.ezDzCv6) / 360.0f) + (Timeline_an1.kYyJL6z(xke4AdRM, "speed", 1.0f) * f30);
                                            float sin4 = (float) Math.sin((kYyJL6z12 - ((float) Math.floor(kYyJL6z12))) * 6.2831855f);
                                            float exp3 = ((float) Math.exp((-Timeline_an1.kYyJL6z(xke4AdRM, "decay", TimelineKeyframeEngine.ezDzCv6)) * f30)) * Timeline_an1.kYyJL6z(xke4AdRM, "strength", 0.06f) * f47;
                                            double radians4 = Math.toRadians(Timeline_an1.kYyJL6z(xke4AdRM, "angle", TimelineKeyframeEngine.ezDzCv6));
                                            f41 = v9PYFr2V.wG8XtF((float) Math.cos(radians4), sin4, exp3, f65);
                                            f42 = f66 - ((((float) Math.sin(radians4)) * sin4) * exp3);
                                            f11 = f6rOkeW5;
                                            f2 = whjgU2;
                                            m9fuur2 = m9fuur7;
                                            UI_f7 = f49;
                                            f8 = f50;
                                            Ads_f9 = f51;
                                        }
                                    case 1052666732:
                                        if (str5.equals("transform")) {
                                            if (EffectDef_lpDEzQ097.wDcZsq(map)) {
                                                Map u7AVZt5 = H6OWkXZ5h.u7AVZt5("skew", Float.valueOf(TimelineKeyframeEngine.ezDzCv6), map);
                                                float[] u7AVZt52 = EffectDef_lpDEzQ097.u7AVZt5(u7AVZt5, whjgU2, f6rOkeW5, f45, f47);
                                                float f67 = f51 * whjgU2;
                                                float f68 = f50 * f6rOkeW5;
                                                float f69 = (((u7AVZt52[3] * f68) + (u7AVZt52[0] * f67)) + u7AVZt52[c]) - f67;
                                                float f70 = (((u7AVZt52[4] * f68) + (u7AVZt52[1] * f67)) + u7AVZt52[7]) - f68;
                                                f4 = f48;
                                                f3 = f44;
                                                float[] QVd7WzeM3 = PoseTrack_ATPsxy9L.QVd7WzeM(m9fuUr.f6rOkeW(m9fuur7, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f44 * f38 * f39, f46 * f38 * f40, f48 + f43, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2019), f69, f70);
                                                float f71 = f69 + QVd7WzeM3[0] + f41;
                                                float f72 = f70 + QVd7WzeM3[1] + f42;
                                                float kYyJL6z13 = Timeline_an1.kYyJL6z(xke4AdRM, "rotation", TimelineKeyframeEngine.ezDzCv6) + f43;
                                                DataModel_yluye vnhhF08tq = EffectDef_lpDEzQ097.vnhhF08tq(u7AVZt5);
                                                f39 *= ((Number) vnhhF08tq.ADIKda).floatValue();
                                                f40 *= ((Number) vnhhF08tq.AAWjF6fH).floatValue();
                                                f43 = kYyJL6z13;
                                                f2 = whjgU2;
                                                f42 = f72;
                                                f41 = f71;
                                                m9fuur2 = m9fuur7;
                                                UI_f7 = f49;
                                                f8 = f50;
                                                Ads_f9 = f51;
                                                f11 = f6rOkeW5;
                                                break;
                                            } else {
                                                f3 = f44;
                                                f4 = f48;
                                                float f73 = f41;
                                                float f74 = f42;
                                                float kYyJL6z14 = Timeline_an1.kYyJL6z(xke4AdRM, "scale", 1.0f);
                                                float kYyJL6z15 = Timeline_an1.kYyJL6z(xke4AdRM, "rotation", TimelineKeyframeEngine.ezDzCv6);
                                                f43 += kYyJL6z15;
                                                boolean z2 = Timeline_an1.kYyJL6z(xke4AdRM, "uniformScale", 1.0f) < 0.5f;
                                                float kYyJL6z16 = z2 ? Timeline_an1.kYyJL6z(xke4AdRM, "scaleWidth", 1.0f) : kYyJL6z14;
                                                if (z2) {
                                                    f39 *= kYyJL6z16;
                                                    f40 *= kYyJL6z14;
                                                } else {
                                                    f38 *= kYyJL6z14;
                                                }
                                                float kYyJL6z17 = (Timeline_an1.kYyJL6z(xke4AdRM, "positionX", TimelineKeyframeEngine.ezDzCv6) * f45) + f73;
                                                float kYyJL6z18 = f74 - (Timeline_an1.kYyJL6z(xke4AdRM, "positionY", TimelineKeyframeEngine.ezDzCv6) * f47);
                                                float kYyJL6z19 = (f51 - Timeline_an1.kYyJL6z(xke4AdRM, "anchorX", 0.5f)) * whjgU2;
                                                float kYyJL6z20 = (f50 - (1.0f - Timeline_an1.kYyJL6z(xke4AdRM, "anchorY", 0.5f))) * f6rOkeW5;
                                                double radians5 = Math.toRadians(kYyJL6z15);
                                                float cos4 = (float) Math.cos(radians5);
                                                float sin5 = (float) Math.sin(radians5);
                                                if (z2) {
                                                    float f75 = kYyJL6z16 * kYyJL6z19;
                                                    float f76 = kYyJL6z14 * kYyJL6z20;
                                                    f41 = (((f75 * cos4) - (f76 * sin5)) - kYyJL6z19) + kYyJL6z17;
                                                    f42 = (((f76 * cos4) + (f75 * sin5)) - kYyJL6z20) + kYyJL6z18;
                                                } else {
                                                    f41 = ((((kYyJL6z19 * cos4) - (kYyJL6z20 * sin5)) * kYyJL6z14) - kYyJL6z19) + kYyJL6z17;
                                                    f42 = ((((cos4 * kYyJL6z20) + (kYyJL6z19 * sin5)) * kYyJL6z14) - kYyJL6z20) + kYyJL6z18;
                                                }
                                                f11 = f6rOkeW5;
                                                f2 = whjgU2;
                                                m9fuur2 = m9fuur7;
                                                UI_f7 = f49;
                                                f8 = f50;
                                                Ads_f9 = f51;
                                                break;
                                            }
                                        }
                                    default:
                                        f2 = whjgU2;
                                        f3 = f44;
                                        f4 = f48;
                                        f5 = f41;
                                        f6 = f42;
                                        UI_f7 = f49;
                                        f8 = f50;
                                        Ads_f9 = f51;
                                        f10 = f6rOkeW5;
                                        m9fuur = m9fuur7;
                                        m9fuur2 = m9fuur;
                                        f11 = f10;
                                        f41 = f5;
                                        f42 = f6;
                                        break;
                                }
                                psobtdn = this;
                                f6rOkeW5 = f11;
                                f31 = Ads_f9;
                                f32 = UI_f7;
                                f37 = f8;
                                whjgU2 = f2;
                                m9fuur6 = m9fuur2;
                                it4 = it5;
                                it2 = it6;
                                f34 = f46;
                                str4 = str6;
                                linkedHashMap2 = linkedHashMap7;
                                f35 = f3;
                                f36 = f4;
                            }
                            String str7 = str4;
                            it = it2;
                            float f77 = f34;
                            LinkedHashMap linkedHashMap8 = linkedHashMap2;
                            m9fuUr m9fuur8 = m9fuur6;
                            float f78 = f35;
                            float f79 = f36;
                            float f80 = f41;
                            float f81 = f42;
                            float f82 = f32;
                            float f83 = f38;
                            float f84 = f39;
                            float f85 = f40;
                            float f86 = f43;
                            Hmjr2 hmjr2 = new Hmjr2(f80, f81, f86, f83, f84, f85);
                            if (hmjr2.f6rOkeW()) {
                                linkedHashMap2 = linkedHashMap8;
                            } else {
                                if (linkedHashMap6 == null) {
                                    linkedHashMap2 = linkedHashMap8;
                                    linkedHashMap4 = new LinkedHashMap(linkedHashMap2);
                                } else {
                                    linkedHashMap2 = linkedHashMap8;
                                    linkedHashMap4 = linkedHashMap6;
                                }
                                linkedHashMap4.put(str7, hmjr2.f6rOkeW() ? m9fuur8 : m9fuUr.f6rOkeW(m9fuur8, f33 + f80, f82 + f81, f78 * f83 * f84, f77 * f83 * f85, f79 + f86, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2016));
                                linkedHashMap6 = linkedHashMap4;
                            }
                            psobtdn = this;
                            c2 = c;
                            hykpauvu2 = hykpauvu;
                            j2 = j;
                            it2 = it;
                        } else {
                            psobtdn = this;
                        }
                    }
                }
            }
            c = c2;
            it = it2;
            psobtdn = this;
            c2 = c;
            hykpauvu2 = hykpauvu;
            j2 = j;
            it2 = it;
        }
        return linkedHashMap6 == null ? linkedHashMap2 : linkedHashMap6;
    }

    public final HashMap ADIKda(Map map) {
        aCbh91Rx acbh91rx = new aCbh91Rx(1, this, psoBTDn.class, "parentOf", "parentOf(Ljava/lang/String;)Ljava/lang/String;", 0, 0, 8);
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        aCbh91Rx acbh91rx2 = new aCbh91Rx(i2, this, psoBTDn.class, "boundsOf", "boundsOf(Ljava/lang/String;)Lkotlin/Pair;", i3, i, 9);
        aCbh91Rx acbh91rx3 = new aCbh91Rx(i2, this, psoBTDn.class, "pivotOf", "pivotOf(Ljava/lang/String;)Lcom/angkin/keyflow/model/Pivot;", i3, i, 10);
        aCbh91Rx acbh91rx4 = new aCbh91Rx(i2, this, psoBTDn.class, "isFlat", "isFlat(Ljava/lang/String;)Z", i3, i, 11);
        HashMap hashMap = new HashMap(map.size());
        HashSet hashSet = new HashSet();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            PoseTrack_ATPsxy9L.wDcZsq(hashMap, map, hashSet, acbh91rx, acbh91rx2, acbh91rx4, acbh91rx3, (String) it.next(), 0);
        }
        return hashMap;
    }

    public final HashMap ETXmI(hykPaUvU hykpauvu, long j, Timeline_DK9QFO dk9qfo, List list) {
        hykpauvu.getClass();
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj : list) {
            String str = (String) obj;
            m9fuUr HyZdy = Timeline_t78RT.HyZdy(hykpauvu, str, j, dk9qfo);
            wrznDVW wrzndvw = (wrznDVW) this.UgSSdblux.get(str);
            long j2 = j;
            linkedHashMap.put(obj, EffectDef_b7.u7AVZt5(hykpauvu, str, wrzndvw != null ? wrzndvw.ul9uLJUM : null, HyZdy, j2));
            j = j2;
        }
        return ADIKda(AAWjF6fH(linkedHashMap, hykpauvu, j, dk9qfo));
    }

    public final String HFMOOd6dn(String str) {
        String str2;
        str.getClass();
        LinkedHashMap linkedHashMap = this.UgSSdblux;
        wrznDVW wrzndvw = (wrznDVW) linkedHashMap.get(str);
        if (wrzndvw != null && (str2 = wrzndvw.QVd7WzeM) != null && !str2.equals(str) && linkedHashMap.containsKey(str2)) {
            wrznDVW wrzndvw2 = (wrznDVW) linkedHashMap.get(str2);
            if (!((wrzndvw2 != null ? wrzndvw2.ul9uLJUM : null) instanceof p1HJVeMJ1)) {
                return str2;
            }
        }
        return null;
    }

    public final m9fuUr QVd7WzeM(hykPaUvU hykpauvu, String str, long j, Timeline_DK9QFO dk9qfo) {
        str.getClass();
        List whjgU = whjgU(str);
        if (whjgU.isEmpty()) {
            return null;
        }
        return (m9fuUr) ETXmI(hykpauvu, j, dk9qfo, whjgU).get(str);
    }

    public final wrznDVW UgSSdblux(String str) {
        str.getClass();
        return (wrznDVW) this.UgSSdblux.get(str);
    }

    public final gxyqcTMAJ ezDzCv6(String str, String str2, Map map) {
        boolean Ads_z;
        boolean z2;
        float f;
        b828m pCMOplmOO;
        str.getClass();
        str2.getClass();
        map.getClass();
        m9fuUr m9fuur = (m9fuUr) map.get(str);
        if (m9fuur == null) {
            return null;
        }
        DataModel_yluye f6rOkeW = f6rOkeW(str);
        float floatValue = ((Number) f6rOkeW.ADIKda).floatValue();
        float floatValue2 = ((Number) f6rOkeW.AAWjF6fH).floatValue();
        if (!l844Z(str) && !l844Z(str2)) {
            Ads_z = false;
            z2 = Ads_z;
            if (z2 || (m9fuur.ADIKda == TimelineKeyframeEngine.ezDzCv6 && m9fuur.AAWjF6fH == TimelineKeyframeEngine.ezDzCv6 && m9fuur.QVd7WzeM == TimelineKeyframeEngine.ezDzCv6)) {
                f = 0.0f;
            } else {
                f = 0.0f;
                m9fuur = m9fuUr.f6rOkeW(m9fuur, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 255);
            }
            m9fuUr m9fuur2 = m9fuur;
            pCMOplmOO = pCMOplmOO(str);
            if (z2 && pCMOplmOO != null && pCMOplmOO.ezDzCv6 != f) {
                pCMOplmOO = new b828m(pCMOplmOO.f6rOkeW, pCMOplmOO.whjgU, f);
            }
            return new gxyqcTMAJ(m9fuur2, floatValue, floatValue2, pCMOplmOO, 1.0f);
        }
        Ads_z = true;
        z2 = Ads_z;
        if (z2) {
        }
        f = 0.0f;
        m9fuUr m9fuur22 = m9fuur;
        pCMOplmOO = pCMOplmOO(str);
        if (z2) {
            pCMOplmOO = new b828m(pCMOplmOO.f6rOkeW, pCMOplmOO.whjgU, f);
        }
        return new gxyqcTMAJ(m9fuur22, floatValue, floatValue2, pCMOplmOO, 1.0f);
    }

    public final DataModel_yluye f6rOkeW(String str) {
        Float valueOf = Float.valueOf(TimelineKeyframeEngine.ezDzCv6);
        str.getClass();
        wrznDVW wrzndvw = (wrznDVW) this.UgSSdblux.get(str);
        if (wrzndvw == null) {
            return new DataModel_yluye(valueOf, valueOf);
        }
        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
        return new DataModel_yluye(Float.valueOf(f6rOkeW.whjgU()), Float.valueOf(f6rOkeW.f6rOkeW()));
    }

    public final boolean l844Z(String str) {
        str.getClass();
        wrznDVW wrzndvw = (wrznDVW) this.UgSSdblux.get(str);
        return (wrzndvw == null || wrzndvw.ETXmI) ? false : true;
    }

    public final b828m pCMOplmOO(String str) {
        str.getClass();
        wrznDVW wrzndvw = (wrznDVW) this.UgSSdblux.get(str);
        if (wrzndvw != null) {
            return pE6DD.yzolvGg(wrzndvw, this.whjgU);
        }
        return null;
    }

    public final QoGMi ul9uLJUM() {
        return (QoGMi) this.HFMOOd6dn.getValue();
    }

    public final List whjgU(String str) {
        str.getClass();
        if (!this.UgSSdblux.containsKey(str)) {
            return iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList = new ArrayList(4);
        int i = 0;
        while (str != null) {
            int i2 = i + 1;
            if (i >= 32 || arrayList.contains(str)) {
                break;
            }
            arrayList.add(str);
            str = HFMOOd6dn(str);
            i = i2;
        }
        return arrayList;
    }
}
