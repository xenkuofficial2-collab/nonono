package defpackage;

import android.content.Context;
import android.media.MediaPlayer;
import android.widget.VideoView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class UI_vCrHxP implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ UI_vCrHxP(GLRender_JSgGb7 jSgGb7, Analytics_xm xmVar, Map map, Map map2, xTCUf4aI xtcuf4ai) {
        this.ADIKda = 29;
        this.AAWjF6fH = xmVar;
        this.QVd7WzeM = map;
        this.ETXmI = map2;
        this.yzolvGg = xtcuf4ai;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0321, code lost:
    
        if (r5 == null) goto L118;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [bcOBOeMNL] */
    /* JADX WARN: Type inference failed for: r0v19, types: [dLG4I] */
    /* JADX WARN: Type inference failed for: r10v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v78, types: [dLG4I] */
    /* JADX WARN: Type inference failed for: r2v16, types: [bcOBOeMNL] */
    /* JADX WARN: Type inference failed for: r2v84, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v6, types: [bcOBOeMNL] */
    /* JADX WARN: Type inference failed for: r3v76, types: [java.util.Map] */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        Integer num;
        m9fuUr EdgpIq;
        awtYwvbE JDp16;
        awtYwvbE JDp162;
        awtYwvbE JDp163;
        awtYwvbE UhKhm3qDn;
        awtYwvbE UhKhm3qDn2;
        String obj2;
        String str = null;
        int i = 0;
        UI_r6 = false;
        UI_r6 = false;
        UI_r6 = false;
        UI_r6 = false;
        UI_r6 = false;
        UI_r6 = false;
        UI_r6 = false;
        UI_r6 = false;
        UI_r6 = false;
        boolean Ads_z = false;
        int i2 = 0;
        int i3 = 0;
        switch (this.ADIKda) {
            case 0:
                trRDpaY trrdpay = (trRDpaY) this.AAWjF6fH;
                G4tDHF71Z g4tDHF71Z = (G4tDHF71Z) this.QVd7WzeM;
                dLG4I dlg4i = (dLG4I) this.ETXmI;
                DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) this.yzolvGg;
                C7xUxTg c7xUxTg = (C7xUxTg) obj;
                EffectDef_L2rF0s4.j8bBm6Bc(c7xUxTg, trrdpay.ezDzCv6);
                DataModel_V5wTnZ v5wTnZ = c7xUxTg.l844Z;
                Object f6rOkeW = trRDpaY.f6rOkeW(trrdpay, v5wTnZ.getValue());
                if (!EffectDef_kpF3wsvz.efpUr(f6rOkeW, v5wTnZ.getValue())) {
                    trrdpay.ezDzCv6.AAWjF6fH.setValue(f6rOkeW);
                    g4tDHF71Z.AAWjF6fH.setValue(f6rOkeW);
                    if (dlg4i != null) {
                        dlg4i.invoke(trrdpay);
                    }
                    c7xUxTg.f6rOkeW();
                    tXEfk3.ADIKda = true;
                } else if (dlg4i != null) {
                    dlg4i.invoke(trrdpay);
                }
                return RHta768t.f6rOkeW;
            case 1:
                HUv7hD6 hUv7hD6 = (HUv7hD6) this.AAWjF6fH;
                Graphics_kjxMy4j kjxmy4j = (Graphics_kjxMy4j) this.QVd7WzeM;
                Map map = (Map) this.ETXmI;
                de0C1i de0c1i = (de0C1i) this.yzolvGg;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                if (hUv7hD6 == HUv7hD6.AAWjF6fH) {
                    float floatValue = ((Number) de0c1i.getValue()).floatValue();
                    int i4 = jwkh1hh6.f6rOkeW;
                    axyRfDbMm l844Z = jwkh1hh6.l844Z(map, floatValue, 30, ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))), ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L))));
                    float[] fArr = (float[]) l844Z.ezDzCv6;
                    int i5 = l844Z.f6rOkeW;
                    while (i < i5) {
                        int i6 = i * 2;
                        i++;
                        Graphics_J4qDM.HFMOOd6dn(gH189hEdB, kjxmy4j, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * fArr[i6]) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * (-fArr[i6 + 1])) & 4294967295L), 1.0f / i);
                    }
                } else {
                    PoseTrack_QMgeL5 EdgpIq2 = EffectDef_dw.EdgpIq(((Number) de0c1i.getValue()).floatValue(), map);
                    UI_un0 krCyMP = gH189hEdB.krCyMP();
                    long kYyJL6z = krCyMP.kYyJL6z();
                    krCyMP.rGxYDgGQl().HFMOOd6dn();
                    try {
                        UI_UCRH6ME ucrh6me = (UI_UCRH6ME) krCyMP.AAWjF6fH;
                        UI_un0 un0Var = (UI_un0) ucrh6me.AAWjF6fH;
                        ucrh6me.wG8XtF(EdgpIq2.f6rOkeW * Float.intBitsToFloat((int) (un0Var.kYyJL6z() & 4294967295L)), (-EdgpIq2.whjgU) * Float.intBitsToFloat((int) (4294967295L & un0Var.kYyJL6z())));
                        ucrh6me.kYyJL6z(EffectDef_naDfNLY.VqSO4Lt(un0Var.kYyJL6z()), EdgpIq2.ul9uLJUM);
                        ucrh6me.u7AVZt5(EdgpIq2.f6rOkeW(), EdgpIq2.f6rOkeW(), EffectDef_naDfNLY.VqSO4Lt(un0Var.kYyJL6z()));
                        Graphics_J4qDM.HFMOOd6dn(gH189hEdB, kjxmy4j, 0L, 1.0f);
                    } finally {
                        v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z);
                    }
                }
                return RHta768t.f6rOkeW;
            case 2:
                dLG4I dlg4i2 = (dLG4I) this.ETXmI;
                Qcmk62 qcmk62 = (Qcmk62) this.AAWjF6fH;
                bGT0H10G bgt0h10g = (bGT0H10G) this.QVd7WzeM;
                ?? r0 = (dLG4I) this.yzolvGg;
                Boolean bool = (Boolean) obj;
                dlg4i2.invoke(Qcmk62.f6rOkeW(qcmk62, TimelineKeyframeEngine.ezDzCv6, null, bGT0H10G.f6rOkeW(bgt0h10g, bool.booleanValue(), null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 254), 3));
                r0.invoke(bool);
                return RHta768t.f6rOkeW;
            case 3:
                NcFkgVSma ncFkgVSma = (NcFkgVSma) this.AAWjF6fH;
                List list = (ArrayList) this.QVd7WzeM;
                ?? r3 = (bcOBOeMNL) this.yzolvGg;
                dLG4I dlg4i3 = (dLG4I) this.ETXmI;
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue = bool2.booleanValue();
                r3.setValue(bool2);
                if (booleanValue) {
                    list = (List) ncFkgVSma.HFMOOd6dn;
                }
                DzgBfVgY dzgBfVgY = (DzgBfVgY) BVWVeKmIb.Jtx7w0m(list);
                if (dzgBfVgY != null) {
                    dlg4i3.invoke(dzgBfVgY.getKey());
                }
                return RHta768t.f6rOkeW;
            case 4:
                JA4Hu jA4Hu = (JA4Hu) this.AAWjF6fH;
                cpHdmv cphdmv = (cpHdmv) this.QVd7WzeM;
                TYxuuP tYxuuP = (TYxuuP) this.ETXmI;
                VgWOo3NpF vgWOo3NpF = (VgWOo3NpF) this.yzolvGg;
                if (jA4Hu.whjgU()) {
                    MediaCodec_y40 y40Var = jA4Hu.ul9uLJUM;
                    Net9bky9 net9bky9 = jA4Hu.v1apS;
                    Net9bky9 net9bky92 = jA4Hu.LjzdkTaiR;
                    DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                    XtY40Oh6S xtY40Oh6S = new XtY40Oh6S(7, y40Var, net9bky9, eyVXRY);
                    vA1EI7 va1ei7 = cphdmv.f6rOkeW;
                    va1ei7.l844Z(tYxuuP, vgWOo3NpF, xtY40Oh6S, net9bky92);
                    IgWn7pu igWn7pu = new IgWn7pu(cphdmv, va1ei7);
                    cphdmv.whjgU.set(igWn7pu);
                    eyVXRY.ADIKda = igWn7pu;
                    jA4Hu.l844Z = igWn7pu;
                }
                return new w1NvmIpT(r7);
            case 5:
                Context context = (Context) this.AAWjF6fH;
                ?? r2 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.ETXmI;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.yzolvGg;
                jpJVk jpjvk = (jpJVk) obj;
                jpjvk.getClass();
                List list2 = m6o74.f6rOkeW;
                context.getClass();
                List ul9uLJUM = m6o74.ul9uLJUM(context, "presets");
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : ul9uLJUM) {
                    UWR1GYI6 uwr1gyi6 = jpJVk.f6rOkeW;
                    if (!((jpJVk) obj3).f6rOkeW(jpjvk)) {
                        arrayList.add(obj3);
                    }
                }
                m6o74.l844Z(context, "presets", arrayList);
                r2.setValue(arrayList);
                List ul9uLJUM2 = m6o74.ul9uLJUM(context, "pinned");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : ul9uLJUM2) {
                    UWR1GYI6 uwr1gyi62 = jpJVk.f6rOkeW;
                    if (!((jpJVk) obj4).f6rOkeW(jpjvk)) {
                        arrayList2.add(obj4);
                    }
                }
                m6o74.l844Z(context, "pinned", arrayList2);
                List ul9uLJUM3 = m6o74.ul9uLJUM(context, "recent");
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : ul9uLJUM3) {
                    UWR1GYI6 uwr1gyi63 = jpJVk.f6rOkeW;
                    if (!((jpJVk) obj5).f6rOkeW(jpjvk)) {
                        arrayList3.add(obj5);
                    }
                }
                m6o74.l844Z(context, "recent", arrayList3);
                bcoboemnl.setValue(m6o74.ul9uLJUM(context, "pinned"));
                bcoboemnl2.setValue(m6o74.ul9uLJUM(context, "recent"));
                return RHta768t.f6rOkeW;
            case 6:
                EffectDef_ts0.nccOKIk2y((dLG4I) this.ETXmI, (bcOBOeMNL) this.QVd7WzeM, (Z0ijdx5D) this.yzolvGg, new SQn3bu((Da39ps) this.AAWjF6fH, ((Integer) obj).intValue(), i));
                return RHta768t.f6rOkeW;
            case 7:
                ((dLG4I) this.ETXmI).invoke(((Model3D_eCfmV) this.AAWjF6fH).QsFrG((String) this.QVd7WzeM).JDp16((String) this.yzolvGg, ((Integer) obj).intValue()));
                return RHta768t.f6rOkeW;
            case 8:
                ((dLG4I) this.ETXmI).invoke(((Model3D_eCfmV) this.AAWjF6fH).UgSSdblux(HsZSY.f6rOkeW((HsZSY) this.QVd7WzeM, null, ((Number) ((List) this.yzolvGg).get(((Integer) obj).intValue())).floatValue(), false, TimelineKeyframeEngine.ezDzCv6, null, 29)));
                return RHta768t.f6rOkeW;
            case 9:
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) this.ETXmI;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) this.yzolvGg;
                String str2 = (String) obj;
                if (str2 != null || ((num = (Integer) bcoboemnl3.getValue()) != null && num.intValue() == 0)) {
                    bcoboemnl4.setValue(str2);
                    bcoboemnl5.setValue(str2);
                    rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                    bcoboemnl3.setValue(0);
                }
                return RHta768t.f6rOkeW;
            case 10:
                dLG4I dlg4i4 = (dLG4I) this.ETXmI;
                List list3 = (List) this.AAWjF6fH;
                Map map2 = (Map) this.QVd7WzeM;
                Map map3 = (Map) this.yzolvGg;
                Long l = (Long) obj;
                l.getClass();
                zrNQXmd zrnqxmd = (zrNQXmd) dlg4i4.invoke(l);
                return EffectDef_kpF3wsvz.UgSSdblux(list3, map2, map3, zrnqxmd.f6rOkeW, zrnqxmd.whjgU);
            case 11:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) this.AAWjF6fH;
                String str3 = (String) this.QVd7WzeM;
                String str4 = (String) this.ETXmI;
                ixQaRVkBD ixqarvkbd = (ixQaRVkBD) this.yzolvGg;
                jpJVk jpjvk2 = (jpJVk) obj;
                jpjvk2.getClass();
                Timeline_lEaEuxc.yzolvGg(ku1ncc8j, str3, str4, ixqarvkbd, new Graphics_EvuP78JL3(19, jpjvk2));
                return RHta768t.f6rOkeW;
            case 12:
                return Timeline_G5BExk.JYMJURE((r6tv99dhV) this.AAWjF6fH, (DataModel_ku1nCC8J) this.QVd7WzeM, (jAL4kp1Rj) this.ETXmI, (jAL4kp1Rj) this.yzolvGg, ((Long) obj).longValue());
            case 13:
                QWR0q2V qWR0q2V = (QWR0q2V) this.AAWjF6fH;
                String str5 = (String) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) this.ETXmI;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) this.yzolvGg;
                String str6 = (String) obj;
                str6.getClass();
                bcoboemnl6.setValue(new DiUbf(str5, qWR0q2V, str6));
                bcoboemnl7.setValue(null);
                return RHta768t.f6rOkeW;
            case 14:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.AAWjF6fH;
                String str7 = (String) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) this.ETXmI;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) this.yzolvGg;
                dLG4I dlg4i5 = (dLG4I) obj;
                dlg4i5.getClass();
                bcoboemnl9.setValue(new w8obxClLy(i, dlg4i5, bcoboemnl8, str7));
                oeH2scV0n.f6rOkeW();
                return RHta768t.f6rOkeW;
            case 15:
                String str8 = (String) this.AAWjF6fH;
                LeA3oG leA3oG = (LeA3oG) this.QVd7WzeM;
                BiWD0 biWD0 = (BiWD0) this.ETXmI;
                N1fObMQ n1fObMQ = (N1fObMQ) this.yzolvGg;
                HyAptSK hyAptSK = (HyAptSK) obj;
                hyAptSK.getClass();
                oDr12 odr12 = new oDr12(27);
                leA3oG.getClass();
                n1fObMQ.getClass();
                Iterator it = leA3oG.ul9uLJUM(str8).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((HyAptSK) it.next()).f6rOkeW, hyAptSK.f6rOkeW)) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    EffectDef_Vc02bE4.NypfFTf(str8, EffectDef_Vc02bE4.CaRhJh1(str8, (HyAptSK) leA3oG.ul9uLJUM(str8).get(i3), biWD0, n1fObMQ, 0L), i3 + 1, leA3oG, biWD0, n1fObMQ, 0L, odr12);
                }
                return RHta768t.f6rOkeW;
            case 16:
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.AAWjF6fH;
                clnTCv2M clntcv2m = (clnTCv2M) this.QVd7WzeM;
                String str9 = (String) this.ETXmI;
                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) this.yzolvGg;
                HyAptSK hyAptSK2 = (HyAptSK) obj;
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                Map map4 = LQieKsISC.ADIKda;
                hyAptSK2.getClass();
                List list4 = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU = EffectDef_X5eGk7w.whjgU(hyAptSK2.whjgU);
                JOblZ5v8 jOblZ5v8 = (JOblZ5v8) linkedHashMap.get(hyAptSK2.f6rOkeW);
                Map map5 = jOblZ5v8 != null ? jOblZ5v8.whjgU : null;
                Map map6 = map5 == null ? map4 : map5;
                Map map7 = jOblZ5v8 != null ? jOblZ5v8.ul9uLJUM : null;
                if (map7 != null) {
                    map4 = map7;
                }
                if (whjgU == null) {
                    return isrlw8zyg;
                }
                List list5 = whjgU.ETXmI;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj6 : list5) {
                    ka4UsLT1M ka4uslt1m = (ka4UsLT1M) obj6;
                    ka4uslt1m.getClass();
                    if (EffectDef_dw.wG8XtF(whjgU, hyAptSK2, ka4uslt1m.ADIKda, ka4uslt1m.AAWjF6fH, 0)) {
                        arrayList4.add(obj6);
                    }
                }
                ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(arrayList4, 10));
                int size = arrayList4.size();
                while (i2 < size) {
                    Object obj7 = arrayList4.get(i2);
                    i2++;
                    ka4UsLT1M ka4uslt1m2 = (ka4UsLT1M) obj7;
                    String str10 = ka4uslt1m2.f6rOkeW;
                    String hI510bb = clntcv2m.hI510bb(str10);
                    long w1oFEcp8 = Timeline_G5BExk.w1oFEcp8(hyAptSK2, ka4uslt1m2);
                    UI_l9NrQ9 l9nrq9 = new UI_l9NrQ9(str9, hyAptSK2, ka4uslt1m2, bcoboemnl10, 15);
                    ?? r10 = (List) map6.get(str10);
                    arrayList5.add(new xVEesW2p7(hI510bb, w1oFEcp8, l9nrq9, r10 == 0 ? isrlw8zyg : r10, (DzgBfVgY) map4.get(str10)));
                }
                return arrayList5;
            case 17:
                String str11 = (String) this.AAWjF6fH;
                NVU1I76T nvu1i76t = (NVU1I76T) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) this.ETXmI;
                BiWD0 biWD02 = (BiWD0) this.yzolvGg;
                jpJVk jpjvk3 = (jpJVk) obj;
                jpjvk3.getClass();
                String str12 = (String) bcoboemnl11.getValue();
                long HFMOOd6dn = nvu1i76t.HFMOOd6dn();
                for (String str13 : Timeline_G5BExk.vnhhF08tq(biWD02, str11, str12)) {
                    List ADIKda = biWD02.ADIKda(str11, str13);
                    if (ADIKda.size() < 2) {
                        ADIKda = null;
                    }
                    if (ADIKda != null) {
                        biWD02.UgSSdblux(str11, str13, DepthMeshTextureRenderer.ETXmI(ADIKda, DepthMeshTextureRenderer.w1oFEcp8(HFMOOd6dn, ADIKda), jpjvk3));
                    }
                }
                return RHta768t.f6rOkeW;
            case 18:
                LeA3oG leA3oG2 = (LeA3oG) this.AAWjF6fH;
                String str14 = (String) this.QVd7WzeM;
                HyAptSK hyAptSK3 = (HyAptSK) this.ETXmI;
                kGSD9xLP kgsd9xlp = (kGSD9xLP) this.yzolvGg;
                String str15 = hyAptSK3.f6rOkeW;
                String str16 = kgsd9xlp.f6rOkeW;
                leA3oG2.getClass();
                str15.getClass();
                str16.getClass();
                leA3oG2.ETXmI(str14, str15, new QWMqfsBp(str16, (String) obj, 0));
                return RHta768t.f6rOkeW;
            case 19:
                List list6 = (List) this.AAWjF6fH;
                String str17 = (String) this.QVd7WzeM;
                dLG4I dlg4i6 = (dLG4I) this.ETXmI;
                dLG4I dlg4i7 = (dLG4I) this.yzolvGg;
                gRf9DDm grf9ddm = (gRf9DDm) obj;
                grf9ddm.getClass();
                grf9ddm.rinpGNjq6(list6.size(), new FywltTJoz(new KdoVZ(3), list6), new FywltTJoz(list6, 3), new PoseTrack_I5TUgJER(new PoseTrack_l2rR7(list6, str17, dlg4i6, dlg4i7, 0), true, 802480018));
                return RHta768t.f6rOkeW;
            case 20:
                bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl14 = (bcOBOeMNL) this.ETXmI;
                bcOBOeMNL bcoboemnl15 = (bcOBOeMNL) this.yzolvGg;
                String str18 = (String) obj;
                str18.getClass();
                EffectDef_lr.ul9uLJUM(bcoboemnl12, bcoboemnl13, bcoboemnl14, bcoboemnl15, str18);
                return RHta768t.f6rOkeW;
            case 21:
                GLRender_lntaN lntan = (GLRender_lntaN) this.AAWjF6fH;
                V0kqJS v0kqJS = (V0kqJS) this.QVd7WzeM;
                float[] fArr2 = (float[]) this.ETXmI;
                NAQmzX nAQmzX = (NAQmzX) this.yzolvGg;
                float floatValue2 = ((Float) obj).floatValue();
                if (floatValue2 <= TimelineKeyframeEngine.ezDzCv6) {
                    List list7 = l2o9aG.f6rOkeW;
                    awtYwvbE UhKhm3qDn3 = GLRender_lntaN.UhKhm3qDn(fArr2, nAQmzX, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                    if (UhKhm3qDn3 == null || (UhKhm3qDn = GLRender_lntaN.UhKhm3qDn(fArr2, nAQmzX, 1.0f, TimelineKeyframeEngine.ezDzCv6)) == null || (UhKhm3qDn2 = GLRender_lntaN.UhKhm3qDn(fArr2, nAQmzX, TimelineKeyframeEngine.ezDzCv6, 1.0f)) == null) {
                        return null;
                    }
                    return l2o9aG.whjgU(UhKhm3qDn3, UhKhm3qDn, UhKhm3qDn2, v0kqJS.whjgU, v0kqJS.ezDzCv6);
                }
                if (!v0kqJS.QVd7WzeM) {
                    return null;
                }
                int i7 = lntan.ezDzCv6.f6rOkeW.ezDzCv6;
                r7 = i7 >= 1 ? i7 : 1;
                List list8 = l2o9aG.f6rOkeW;
                long RJNeFuOXC = ModelVideoImportPipeline.RJNeFuOXC(((v0kqJS.AAWjF6fH - (floatValue2 * 1000.0d)) * r7) / 1000.0d);
                long UgSSdblux = l2o9aG.UgSSdblux(r7, RJNeFuOXC);
                wrznDVW wrzndvw = v0kqJS.f6rOkeW;
                if (UgSSdblux < wrzndvw.pCMOplmOO || (EdgpIq = lntan.EdgpIq(r7, RJNeFuOXC, wrzndvw.f6rOkeW)) == null || (JDp16 = lntan.JDp16(v0kqJS.f6rOkeW, EdgpIq, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, v0kqJS.HFMOOd6dn, nAQmzX)) == null || (JDp162 = lntan.JDp16(v0kqJS.f6rOkeW, EdgpIq, v0kqJS.whjgU, TimelineKeyframeEngine.ezDzCv6, v0kqJS.HFMOOd6dn, nAQmzX)) == null || (JDp163 = lntan.JDp16(v0kqJS.f6rOkeW, EdgpIq, TimelineKeyframeEngine.ezDzCv6, v0kqJS.ezDzCv6, v0kqJS.HFMOOd6dn, nAQmzX)) == null) {
                    return null;
                }
                return l2o9aG.whjgU(JDp16, JDp162, JDp163, v0kqJS.whjgU, v0kqJS.ezDzCv6);
            case 22:
                String str19 = (String) this.AAWjF6fH;
                LeA3oG leA3oG3 = (LeA3oG) this.QVd7WzeM;
                String str20 = (String) this.ETXmI;
                String str21 = (String) this.yzolvGg;
                HyAptSK hyAptSK4 = (HyAptSK) obj;
                hyAptSK4.getClass();
                if (str19 != null && (obj2 = FrFCZD.KGq6Kc274(str19).toString()) != null) {
                    if (obj2.length() > 0) {
                        str = obj2;
                        break;
                    }
                }
                ObpsH UgSSdblux2 = hyAptSK4.UgSSdblux();
                str = UgSSdblux2 != null ? UgSSdblux2.whjgU : hyAptSK4.whjgU;
                return HyAptSK.whjgU(hyAptSK4, null, false, null, null, leA3oG3.QVd7WzeM(str20, str, str21), 31);
            case 23:
                String str22 = (String) this.AAWjF6fH;
                final DataModel_rDGEZzxE rdgezzxe2 = (DataModel_rDGEZzxE) this.QVd7WzeM;
                final bcOBOeMNL bcoboemnl16 = (bcOBOeMNL) this.ETXmI;
                ?? r02 = (bcOBOeMNL) this.yzolvGg;
                Context context2 = (Context) obj;
                context2.getClass();
                final VideoView videoView = new VideoView(context2);
                videoView.setTag(str22);
                videoView.setVideoPath(str22);
                videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: zT0eS
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer) {
                        mediaPlayer.setLooping(true);
                        VideoView videoView2 = videoView;
                        int duration = videoView2.getDuration();
                        if (duration < 0) {
                            duration = 0;
                        }
                        rdgezzxe2.ADIKda(duration);
                        videoView2.start();
                        bcoboemnl16.setValue(Boolean.TRUE);
                    }
                });
                r02.setValue(videoView);
                return videoView;
            case 24:
                ?? r1 = (dLG4I) this.ETXmI;
                bcOBOeMNL bcoboemnl17 = (bcOBOeMNL) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl18 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl19 = (bcOBOeMNL) this.yzolvGg;
                String str23 = (String) obj;
                str23.getClass();
                DataModel_eQlr9C eqlr9c = xKWtec.f6rOkeW;
                String str24 = ((TYxuuP) bcoboemnl17.getValue()).f6rOkeW.AAWjF6fH;
                int UgSSdblux3 = daAp3zg.UgSSdblux(((TYxuuP) bcoboemnl17.getValue()).whjgU);
                int l844Z2 = daAp3zg.l844Z(((TYxuuP) bcoboemnl17.getValue()).whjgU);
                str24.getClass();
                int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(Math.min(UgSSdblux3, l844Z2), 0, str24.length());
                int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(Math.max(UgSSdblux3, l844Z2), 0, str24.length());
                JODv1dJpL f6rOkeW2 = xKWtec.f6rOkeW(Nz1TwXGk, Nz1TwXGk2, str24);
                if (f6rOkeW2 == null) {
                    f6rOkeW2 = new JODv1dJpL(Nz1TwXGk, Nz1TwXGk2);
                }
                int Ads_i8 = f6rOkeW2.f6rOkeW;
                String ETXmI = v9PYFr2V.ETXmI(str24.substring(0, Ads_i8), str23, str24.substring(f6rOkeW2.whjgU));
                int length = str23.length() + Ads_i8;
                bcoboemnl17.setValue(new TYxuuP(4, PoseTrack_ATPsxy9L.HFMOOd6dn(length, length), ETXmI));
                r1.invoke(ETXmI);
                bcoboemnl18.setValue(Boolean.FALSE);
                bcoboemnl19.setValue(Boolean.TRUE);
                return RHta768t.f6rOkeW;
            case 25:
                return Timeline_xc1.LjzdkTaiR(Double.valueOf(Timeline_t78RT.rGxYDgGQl((hykPaUvU) this.AAWjF6fH, (String) this.QVd7WzeM, (String) this.ETXmI, (uPO8W) this.yzolvGg, ((Long) obj).longValue(), null)));
            case 26:
                umLoksz umloksz = (umLoksz) this.AAWjF6fH;
                Context context3 = (Context) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl20 = (bcOBOeMNL) this.ETXmI;
                bcOBOeMNL bcoboemnl21 = (bcOBOeMNL) this.yzolvGg;
                List list9 = (List) obj;
                list9.getClass();
                if (!list9.isEmpty()) {
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new S0zrp61M(context3, list9, bcoboemnl20, bcoboemnl21, null, 11), 3);
                }
                return RHta768t.f6rOkeW;
            case 27:
                Context context4 = (Context) this.AAWjF6fH;
                List list10 = (List) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl22 = (bcOBOeMNL) this.ETXmI;
                bcOBOeMNL bcoboemnl23 = (bcOBOeMNL) this.yzolvGg;
                ((Map) obj).getClass();
                boolean K9OlLG = PoseTrack_NsY7FF5b.K9OlLG(context4, list10);
                bcoboemnl22.setValue(Boolean.valueOf(K9OlLG));
                bcoboemnl23.setValue(Boolean.valueOf(!K9OlLG));
                return RHta768t.f6rOkeW;
            case 28:
                bcOBOeMNL bcoboemnl24 = (bcOBOeMNL) this.AAWjF6fH;
                m8KOINc m8koinc = (m8KOINc) this.QVd7WzeM;
                DataModel_aPtHE apthe = (DataModel_aPtHE) this.ETXmI;
                umLoksz umloksz2 = (umLoksz) this.yzolvGg;
                long longValue = ((Long) obj).longValue();
                de0C1i de0c1i2 = (de0C1i) bcoboemnl24.getValue();
                long longValue2 = de0c1i2 != null ? ((Number) de0c1i2.getValue()).longValue() : longValue;
                long j = m8koinc.ezDzCv6;
                vu2EyTO vu2eyto = m8koinc.f6rOkeW;
                if (j == Long.MIN_VALUE || apthe.ADIKda != EffectDef_L2rF0s4.wDcZsq(umloksz2.wZgCypW())) {
                    m8koinc.ezDzCv6 = longValue;
                    Object[] objArr = vu2eyto.ADIKda;
                    int UI_i9 = vu2eyto.QVd7WzeM;
                    for (int i10 = 0; i10 < UI_i9; i10++) {
                        ((pgHyA2) objArr[i10]).LyrUgTu = true;
                    }
                    apthe.ADIKda = EffectDef_L2rF0s4.wDcZsq(umloksz2.wZgCypW());
                }
                float f = apthe.ADIKda;
                if (f == TimelineKeyframeEngine.ezDzCv6) {
                    Object[] objArr2 = vu2eyto.ADIKda;
                    int i11 = vu2eyto.QVd7WzeM;
                    for (int i12 = 0; i12 < i11; i12++) {
                        pgHyA2 pghya2 = (pgHyA2) objArr2[i12];
                        pghya2.QVd7WzeM.setValue(pghya2.ETXmI.QVd7WzeM);
                        pghya2.LyrUgTu = true;
                    }
                } else {
                    long j2 = (long) ((longValue2 - m8koinc.ezDzCv6) / f);
                    Object[] objArr3 = vu2eyto.ADIKda;
                    int i13 = vu2eyto.QVd7WzeM;
                    boolean z2 = true;
                    for (int i14 = 0; i14 < i13; i14++) {
                        pgHyA2 pghya22 = (pgHyA2) objArr3[i14];
                        if (!pghya22.yzolvGg) {
                            pghya22.K9OlLG.whjgU.setValue(Boolean.FALSE);
                            if (pghya22.LyrUgTu) {
                                pghya22.LyrUgTu = false;
                                pghya22.wZgCypW = j2;
                            }
                            long j3 = j2 - pghya22.wZgCypW;
                            pghya22.QVd7WzeM.setValue(pghya22.ETXmI.HFMOOd6dn(j3));
                            pghya22.yzolvGg = pghya22.ETXmI.UgSSdblux(j3);
                        }
                        if (!pghya22.yzolvGg) {
                            z2 = false;
                        }
                    }
                    m8koinc.ul9uLJUM.setValue(Boolean.valueOf(!z2));
                }
                return RHta768t.f6rOkeW;
            default:
                Analytics_xm xmVar = (Analytics_xm) this.AAWjF6fH;
                ?? r22 = (Map) this.QVd7WzeM;
                ?? r32 = (Map) this.ETXmI;
                xTCUf4aI xtcuf4ai = (xTCUf4aI) this.yzolvGg;
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                List<wrznDVW> list11 = (List) xmVar.AAWjF6fH;
                boolean ETXmI2 = EffectDef_s4NUsDJA4.ETXmI(wrzndvw2);
                String str25 = wrzndvw2.f6rOkeW;
                if (!ETXmI2) {
                    str25.getClass();
                    if (!str25.startsWith("⧉clip:") && !EffectDef_VVuLd.wDcZsq(wrzndvw2)) {
                        Collection collection = (List) r32.get(str25);
                        if (collection == null) {
                            collection = iSrlW8ZYG.ADIKda;
                        }
                        if (collection.isEmpty()) {
                            List list12 = wrzndvw2.wZgCypW;
                            if (list12 == null || !list12.isEmpty()) {
                                Iterator it2 = list12.iterator();
                                while (it2.hasNext()) {
                                    if (((l7wYZH) it2.next()).ezDzCv6()) {
                                    }
                                }
                            }
                            DSuqhX dSuqhX = (DSuqhX) r22.get(str25);
                            if (dSuqhX == null || (dSuqhX.ul9uLJUM == 0 && (dSuqhX.f6rOkeW == 0 || dSuqhX.ezDzCv6 <= TimelineKeyframeEngine.ezDzCv6))) {
                                if (list11 == null || !list11.isEmpty()) {
                                    for (wrznDVW wrzndvw3 : list11) {
                                        if (EffectDef_kpF3wsvz.efpUr(wrzndvw3.AAWjF6fH, str25)) {
                                            if (!pE6DD.VqSO4Lt(wrzndvw3)) {
                                                DSuqhX dSuqhX2 = (DSuqhX) r22.get(wrzndvw3.f6rOkeW);
                                                if ((dSuqhX2 != null ? dSuqhX2.ul9uLJUM : 0) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (!((HashSet) xtcuf4ai.getValue()).contains(str25)) {
                                    Ads_z = true;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(Ads_z);
        }
    }

    public /* synthetic */ UI_vCrHxP(Da39ps da39ps, dLG4I dlg4i, bcOBOeMNL bcoboemnl, Z0ijdx5D z0ijdx5D) {
        this.ADIKda = 6;
        this.AAWjF6fH = da39ps;
        this.ETXmI = dlg4i;
        this.QVd7WzeM = bcoboemnl;
        this.yzolvGg = z0ijdx5D;
    }

    public /* synthetic */ UI_vCrHxP(dLG4I dlg4i, Object obj, Object obj2, Object obj3, int i) {
        this.ADIKda = i;
        this.ETXmI = dlg4i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.yzolvGg = obj3;
    }

    public /* synthetic */ UI_vCrHxP(NcFkgVSma ncFkgVSma, ArrayList arrayList, bcOBOeMNL bcoboemnl, dLG4I dlg4i) {
        this.ADIKda = 3;
        this.AAWjF6fH = ncFkgVSma;
        this.QVd7WzeM = arrayList;
        this.yzolvGg = bcoboemnl;
        this.ETXmI = dlg4i;
    }

    public /* synthetic */ UI_vCrHxP(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }
}
