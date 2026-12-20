package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_Liogb implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ GLRender_Liogb(Model3D_eCfmV ecfmv, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        this.ADIKda = 23;
        this.AAWjF6fH = ecfmv;
        this.ETXmI = bcoboemnl;
        this.QVd7WzeM = bcoboemnl2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:248:0x05c6, code lost:
    
        if (r0.YjE2wtb2 == false) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x05c8, code lost:
    
        r1 = r0.tDwmhV29();
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x05cc, code lost:
    
        if (r1 == null) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x05d6, code lost:
    
        if (r0.MknLd6D(r1, r0.JDp16) != true) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x05d8, code lost:
    
        r0.YjE2wtb2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x05db, code lost:
    
        r12.l844Z = defpackage.PgWMtC.SVzd8(r0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x05e2, code lost:
    
        return r10;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x048f A[LOOP:10: B:172:0x0489->B:174:0x048f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x047f  */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        Object obj;
        List list;
        Map linkedHashMap;
        int size;
        int i;
        int i2 = this.ADIKda;
        int i3 = 13;
        boolean Ads_z = true;
        int i4 = 0;
        MLInfer_qojzka qojzkaVar = null;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        Object obj4 = this.AAWjF6fH;
        switch (i2) {
            case 0:
                Y1pAmPwcu y1pAmPwcu = (Y1pAmPwcu) obj4;
                umLoksz umloksz = (umLoksz) obj3;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj2;
                if (y1pAmPwcu.whjgU()) {
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new YI9iFzkso(y1pAmPwcu, null, 1), 3);
                    bcoboemnl.setValue(Boolean.FALSE);
                }
                return rHta768t;
            case 1:
                zLHhCh0Gf zlhhch0gf = (zLHhCh0Gf) obj4;
                G47j96X SVzd8 = zLHhCh0Gf.SVzd8(zlhhch0gf, (S5IhT) obj3, (Ws0Rd) obj2);
                if (SVzd8 == null) {
                    return null;
                }
                PgWMtC pgWMtC = zlhhch0gf.LjzdkTaiR;
                if (YycEtMW9G.f6rOkeW(pgWMtC.JDp16, 0L)) {
                    DpV6Uo.ezDzCv6("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return SVzd8.ADIKda(pgWMtC.VyNX2(SVzd8, pgWMtC.JDp16) ^ (-9223372034707292160L));
            case 2:
                ((dLG4I) obj4).invoke(new p0stAmVH((HZG6iE9) obj3, (zFgK768Tb) obj2, 0));
                return rHta768t;
            case 3:
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj4;
                H96bl9DI0 h96bl9DI0 = (H96bl9DI0) obj3;
                qilMAlM7 qilmalm7 = (qilMAlM7) obj2;
                GjotN gjotN = a9wpCYS.HyZdy;
                H96bl9DI0 h96bl9DI02 = gjotN.whjgU;
                try {
                    gjotN.whjgU = h96bl9DI0;
                    qilMAlM7 qilmalm72 = a9wpCYS.lfEweIeJ;
                    int[] iArr = a9wpCYS.wZgCypW;
                    Gd97N gd97N = a9wpCYS.v1apS;
                    a9wpCYS.wZgCypW = null;
                    a9wpCYS.v1apS = null;
                    try {
                        a9wpCYS.lfEweIeJ = qilmalm7;
                        boolean z2 = gjotN.l844Z;
                        try {
                            gjotN.l844Z = false;
                            throw null;
                        } catch (Throwable th) {
                            gjotN.l844Z = z2;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        a9wpCYS.lfEweIeJ = qilmalm72;
                        a9wpCYS.wZgCypW = iArr;
                        a9wpCYS.v1apS = gd97N;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    gjotN.whjgU = h96bl9DI02;
                    throw th3;
                }
            case 4:
                Integer num = (Integer) obj4;
                GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) obj3;
                GLRender_DoSOwRon doSOwRon = (GLRender_DoSOwRon) obj2;
                if (num != null) {
                    GLRender_qcMlACWN.HFMOOd6dn(qcmlacwn, doSOwRon, num.intValue(), new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, qcmlacwn.VqSO4Lt.AAWjF6fH, 1.0f, GLRender_yePm35I.ezDzCv6, 0, 384);
                }
                return rHta768t;
            case 5:
                GLRender_qcMlACWN qcmlacwn2 = (GLRender_qcMlACWN) obj4;
                GLRender_qcMlACWN.HFMOOd6dn(qcmlacwn2, (GLRender_DoSOwRon) obj3, ((LPY1tlpd) obj2).f6rOkeW, new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, qcmlacwn2.VqSO4Lt.AAWjF6fH, 1.0f, GLRender_yePm35I.whjgU, 0, 384);
                return rHta768t;
            case 6:
                GLRender_qcMlACWN qcmlacwn3 = (GLRender_qcMlACWN) obj4;
                GLRender_qcMlACWN.HFMOOd6dn(qcmlacwn3, (GLRender_DoSOwRon) obj3, ((GLRender_Ua1erJ78) obj2).yzolvGg, new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, qcmlacwn3.VqSO4Lt.AAWjF6fH, 1.0f, GLRender_yePm35I.whjgU, 0, 384);
                return rHta768t;
            case 7:
                GLRender_qcMlACWN qcmlacwn4 = (GLRender_qcMlACWN) obj4;
                List list2 = (List) obj3;
                GLRender_DoSOwRon doSOwRon2 = (GLRender_DoSOwRon) obj2;
                GLRender_iAknp iaknp = qcmlacwn4.ETXmI;
                iaknp.getClass();
                GLES20.glEnable(3042);
                iaknp.getClass();
                GLES20.glBlendEquation(32774);
                GLES20.glBlendFunc(1, 1);
                try {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        GLRender_qcMlACWN.HFMOOd6dn(qcmlacwn4, doSOwRon2, ((GLRender_Ua1erJ78) it.next()).yzolvGg, new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, qcmlacwn4.VqSO4Lt.AAWjF6fH, 1.0f, GLRender_yePm35I.ezDzCv6, 0, 384);
                    }
                    GLES20.glBlendFunc(1, 771);
                    return rHta768t;
                } catch (Throwable th4) {
                    GLES20.glBlendFunc(1, 771);
                    throw th4;
                }
            case 8:
                PgWMtC pgWMtC2 = (PgWMtC) obj4;
                Hf7UDa hf7UDa = (Hf7UDa) obj3;
                Pis48 pis48 = (Pis48) obj2;
                g6 g6Var = pgWMtC2.efpUr;
                while (true) {
                    vu2EyTO vu2eyto = (vu2EyTO) g6Var.AAWjF6fH;
                    int i5 = vu2eyto.QVd7WzeM;
                    if (i5 == 0) {
                        break;
                    } else {
                        if (i5 == 0) {
                            MLInfer_w0AmcI.rGxYDgGQl("MutableVector Net_is empty.");
                            return null;
                        }
                        G47j96X g47j96X = (G47j96X) ((uwbHlO) vu2eyto.ADIKda[i5 - 1]).f6rOkeW.f6rOkeW();
                        if (!(g47j96X == null ? true : pgWMtC2.MknLd6D(g47j96X, pgWMtC2.JDp16))) {
                            break;
                        } else {
                            ((uwbHlO) ((vu2EyTO) g6Var.AAWjF6fH).yzolvGg(r2.QVd7WzeM - 1)).whjgU.resumeWith(rHta768t);
                        }
                    }
                }
            case 9:
                FPKWETiy fPKWETiy = (FPKWETiy) obj4;
                Context context = (Context) obj3;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj2;
                jpJVk jpjvk = EffectDef_IbZHUkiv.ADIKda;
                if (jpjvk != null) {
                    fPKWETiy.whjgU.invoke(jpjvk);
                    bcoboemnl2.setValue(m6o74.ezDzCv6(context, jpjvk));
                }
                return rHta768t;
            case 10:
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                ((dLG4I) obj4).invoke((d24Zke) obj3);
                return rHta768t;
            case 11:
                ((dLG4I) obj4).invoke(((Model3D_eCfmV) obj3).Kw4VCW3(((ziZyFV) obj2).f6rOkeW, null));
                return rHta768t;
            case 12:
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                ((dLG4I) obj4).invoke((WewPgth) obj3);
                return rHta768t;
            case 13:
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                ((dLG4I) obj4).invoke(((PoseTrack_YF7Lw) obj3).f6rOkeW);
                return rHta768t;
            case 14:
                dLG4I dlg4i = (dLG4I) obj4;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj3;
                String str = ((OSGXH0Fd6) obj2).f6rOkeW;
                if (ecfmv.ul9uLJUM.LjzdkTaiR.containsKey(str)) {
                    ecfmv = ecfmv.IexGxNR(str, TimelineKeyframeEngine.ezDzCv6);
                }
                dlg4i.invoke(ecfmv);
                return rHta768t;
            case 15:
                ((dLG4I) obj4).invoke(new MediaCodec_HyCS97((PoseTrack_YF7Lw) obj3, i3, (PoseTrack_Xt3f2) obj2));
                return rHta768t;
            case 16:
                hwENHFgmw hwenhfgmw = (hwENHFgmw) obj4;
                dLG4I dlg4i2 = (dLG4I) obj3;
                Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) ((bcOBOeMNL) obj2).getValue();
                ecfmv2.getClass();
                a6JIQ8tgD whjgU = hwenhfgmw.whjgU();
                if (whjgU != null) {
                    hwenhfgmw.f6rOkeW.setValue(null);
                    String str2 = whjgU.f6rOkeW;
                    float f = whjgU.whjgU;
                    Model3D_eCfmV ecfmv3 = whjgU.ezDzCv6;
                    PoseTrack_gUo9vfan guo9vfan = ecfmv3.ul9uLJUM;
                    List list3 = guo9vfan.kYyJL6z;
                    Iterator it2 = list3.iterator();
                    int i6 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            boolean z3 = Ads_z;
                            if (!EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) it2.next()).f6rOkeW, str2)) {
                                i6++;
                                Ads_z = z3;
                            }
                        } else {
                            i6 = -1;
                        }
                    }
                    if (i6 >= 0 && f != TimelineKeyframeEngine.ezDzCv6) {
                        PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) list3.get(i6);
                        String rj2oTU = EffectDef_vg0.rj2oTU(str2);
                        LinkedHashSet AAWjF6fH = MediaCodec_L8WylxF6.AAWjF6fH(guo9vfan.rGxYDgGQl.keySet(), ecfmv2.ul9uLJUM.rGxYDgGQl.keySet());
                        ArrayList arrayList = new ArrayList();
                        for (Object obj5 : AAWjF6fH) {
                            String str3 = (String) obj5;
                            H2ruV u7AVZt5 = ecfmv3.u7AVZt5(str3);
                            H2ruV u7AVZt52 = ecfmv2.u7AVZt5(str3);
                            if (Math.abs(u7AVZt5.f6rOkeW - u7AVZt52.f6rOkeW) > 0.001f || Math.abs(u7AVZt5.whjgU - u7AVZt52.whjgU) > 0.001f || Math.abs(u7AVZt5.ezDzCv6 - u7AVZt52.ezDzCv6) > 0.001f) {
                                arrayList.add(obj5);
                            }
                        }
                        List list4 = yF7Lw.UgSSdblux;
                        Iterator it3 = list4.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                Object next = it3.next();
                                if (((PoseTrack_Xt3f2) next).f6rOkeW == f) {
                                    obj = next;
                                }
                            } else {
                                obj = null;
                            }
                        }
                        PoseTrack_Xt3f2 xt3f2 = (PoseTrack_Xt3f2) obj;
                        if (arrayList.isEmpty() || (xt3f2 == null && list4.size() >= 16)) {
                            ecfmv3 = ecfmv3.JDp16(rj2oTU, f);
                        } else {
                            Map oi1me3gJ = EffectDef_vg0.oi1me3gJ(yF7Lw, f);
                            List<PoseTrack_YF7Lw> ICM9sxe = BVWVeKmIb.ICM9sxe(list3, i6 + 1);
                            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(ICM9sxe, 10));
                            for (PoseTrack_YF7Lw yF7Lw2 : ICM9sxe) {
                                arrayList2.add(EffectDef_vg0.oi1me3gJ(yF7Lw2, ecfmv3.CaRhJh1(yF7Lw2.f6rOkeW)));
                            }
                            if (xt3f2 == null || (linkedHashMap = xt3f2.whjgU) == null) {
                                DataModel_ghIqyIBc K9OlLG = EffectDef_vg0.K9OlLG(yF7Lw, f);
                                if (K9OlLG == null) {
                                    linkedHashMap = LQieKsISC.ADIKda;
                                } else {
                                    PoseTrack_Xt3f2 xt3f22 = (PoseTrack_Xt3f2) K9OlLG.AAWjF6fH;
                                    if (((Number) K9OlLG.QVd7WzeM).doubleValue() >= 1.0d) {
                                        Map map = xt3f22.whjgU;
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                        for (Map.Entry entry : map.entrySet()) {
                                            List list5 = list4;
                                            if (!Graphics_k91.rDKpR1(0.001d, Graphics_k91.NypfFTf((H2ruV) entry.getValue()))) {
                                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                                            }
                                            list4 = list5;
                                        }
                                        list = list4;
                                        linkedHashMap = linkedHashMap2;
                                    } else {
                                        list = list4;
                                        Map oi1me3gJ2 = EffectDef_vg0.oi1me3gJ(yF7Lw, f);
                                        linkedHashMap = new LinkedHashMap(P70L5.ABtCvv(oi1me3gJ2.size()));
                                        for (Map.Entry entry2 : oi1me3gJ2.entrySet()) {
                                            linkedHashMap.put(entry2.getKey(), Graphics_k91.nccOKIk2y((double[]) entry2.getValue()));
                                        }
                                    }
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
                                    size = arrayList.size();
                                    i = 0;
                                    while (i < size) {
                                        Object obj6 = arrayList.get(i);
                                        i++;
                                        String str4 = (String) obj6;
                                        str4.getClass();
                                        double[] dArr = {0.0d, 0.0d, 0.0d, 1.0d};
                                        int size2 = arrayList2.size();
                                        int i7 = size;
                                        int Ads_i8 = 0;
                                        while (Ads_i8 < size2) {
                                            Object obj7 = arrayList2.get(Ads_i8);
                                            int UI_i9 = Ads_i8 + 1;
                                            double[] dArr2 = (double[]) ((Map) obj7).get(str4);
                                            if (dArr2 != null) {
                                                dArr = Graphics_k91.BeCsUfuE(dArr, dArr2);
                                            }
                                            Ads_i8 = UI_i9;
                                        }
                                        double[] BeCsUfuE = Graphics_k91.BeCsUfuE(Graphics_k91.NypfFTf(ecfmv2.u7AVZt5(str4)), Graphics_k91.wDcZsq(Graphics_k91.NypfFTf(ecfmv3.u7AVZt5(str4))));
                                        double[] dArr3 = (double[]) oi1me3gJ.get(str4);
                                        if (dArr3 == null) {
                                            dArr3 = Graphics_k91.YjE2wtb2();
                                        }
                                        double[] BeCsUfuE2 = Graphics_k91.BeCsUfuE(Graphics_k91.BeCsUfuE(Graphics_k91.BeCsUfuE(dArr3, dArr), BeCsUfuE), Graphics_k91.wDcZsq(dArr));
                                        if (Graphics_k91.rDKpR1(0.001d, BeCsUfuE2)) {
                                            linkedHashMap3.remove(str4);
                                        } else {
                                            linkedHashMap3.put(str4, Graphics_k91.nccOKIk2y(BeCsUfuE2));
                                        }
                                        size = i7;
                                    }
                                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                    for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                                        if (!Graphics_k91.rDKpR1(0.001d, Graphics_k91.NypfFTf((H2ruV) entry3.getValue()))) {
                                            linkedHashMap4.put(entry3.getKey(), entry3.getValue());
                                        }
                                    }
                                    List<Map.Entry> tDwmhV29 = BVWVeKmIb.tDwmhV29(linkedHashMap4.entrySet(), 1024);
                                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(tDwmhV29, 10));
                                    LinkedHashMap linkedHashMap5 = new LinkedHashMap(ABtCvv >= 16 ? 16 : ABtCvv);
                                    for (Map.Entry entry4 : tDwmhV29) {
                                        linkedHashMap5.put(entry4.getKey(), entry4.getValue());
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj8 : list) {
                                        if (((PoseTrack_Xt3f2) obj8).f6rOkeW != f) {
                                            arrayList3.add(obj8);
                                        }
                                    }
                                    ecfmv3 = ecfmv3.mGCpGuKJ(PoseTrack_YF7Lw.f6rOkeW(yF7Lw, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, BVWVeKmIb.pKfbhz1(BVWVeKmIb.Iae6nVod2(arrayList3, new PoseTrack_Xt3f2(f, linkedHashMap5)), new H6eEapd(0)), 31)).JDp16(rj2oTU, f);
                                }
                            }
                            list = list4;
                            LinkedHashMap linkedHashMap32 = new LinkedHashMap(linkedHashMap);
                            size = arrayList.size();
                            i = 0;
                            while (i < size) {
                            }
                            LinkedHashMap linkedHashMap42 = new LinkedHashMap();
                            while (r3.hasNext()) {
                            }
                            List<Map.Entry> tDwmhV292 = BVWVeKmIb.tDwmhV29(linkedHashMap42.entrySet(), 1024);
                            int ABtCvv2 = P70L5.ABtCvv(vughN.nRQYckxJL(tDwmhV292, 10));
                            LinkedHashMap linkedHashMap52 = new LinkedHashMap(ABtCvv2 >= 16 ? 16 : ABtCvv2);
                            while (r1.hasNext()) {
                            }
                            ArrayList arrayList32 = new ArrayList();
                            while (r5.hasNext()) {
                            }
                            ecfmv3 = ecfmv3.mGCpGuKJ(PoseTrack_YF7Lw.f6rOkeW(yF7Lw, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, BVWVeKmIb.pKfbhz1(BVWVeKmIb.Iae6nVod2(arrayList32, new PoseTrack_Xt3f2(f, linkedHashMap52)), new H6eEapd(0)), 31)).JDp16(rj2oTU, f);
                        }
                    }
                    dlg4i2.invoke(ecfmv3);
                }
                return rHta768t;
            case 17:
                tVNqZI tvnqzi = (tVNqZI) obj4;
                nQ7HfUn nq7hfun = (nQ7HfUn) obj3;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj2;
                MLInfer_qojzka l844Z = tvnqzi.l844Z();
                if (l844Z != null) {
                    String str5 = nq7hfun.f6rOkeW;
                    String str6 = (String) bcoboemnl3.getValue();
                    str5.getClass();
                    str6.getClass();
                    if (FrFCZD.KGq6Kc274(str6).toString().length() == 0) {
                        qojzkaVar = l844Z;
                    } else {
                        List<nQ7HfUn> list6 = l844Z.f6rOkeW;
                        ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(list6, 10));
                        for (nQ7HfUn nq7hfun2 : list6) {
                            if (EffectDef_kpF3wsvz.efpUr(nq7hfun2.f6rOkeW, str5)) {
                                nq7hfun2 = nQ7HfUn.f6rOkeW(nq7hfun2, FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(str6).toString()), null, null, 13);
                            }
                            arrayList4.add(nq7hfun2);
                        }
                        qojzkaVar = new MLInfer_qojzka(arrayList4, l844Z.whjgU);
                    }
                }
                tvnqzi.AAWjF6fH(qojzkaVar);
                bcoboemnl3.setValue("");
                return rHta768t;
            case 18:
                ((tVNqZI) obj4).whjgU((Model3D_eCfmV) obj3, (dLG4I) obj2, false);
                return rHta768t;
            case 19:
                String str7 = ((Ary37) obj2).f6rOkeW;
                str7.getClass();
                ((dLG4I) obj4).invoke(((Model3D_eCfmV) obj3).rDKpR1(str7, new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6)));
                return rHta768t;
            case 20:
                ((dLG4I) obj4).invoke(new RKsOAsnOR((a2pIG8rM) obj3, (String) obj2));
                return rHta768t;
            case 21:
                Model3D_eCfmV ecfmv4 = (Model3D_eCfmV) obj3;
                dLG4I dlg4i3 = (dLG4I) obj2;
                ArrayList arrayList5 = ((a2pIG8rM) obj4).f6rOkeW;
                if (!arrayList5.isEmpty()) {
                    int size3 = arrayList5.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size3) {
                            Object obj9 = arrayList5.get(i10);
                            i10++;
                            if (!ecfmv4.A05T2PMh((String) obj9)) {
                                Ads_z = false;
                            }
                        }
                    }
                }
                int size4 = arrayList5.size();
                while (i4 < size4) {
                    Object obj10 = arrayList5.get(i4);
                    i4++;
                    String str8 = (String) obj10;
                    if (Ads_z || !ecfmv4.A05T2PMh(str8)) {
                        ecfmv4 = ecfmv4.NrZbcH(str8);
                    }
                }
                dlg4i3.invoke(ecfmv4);
                return rHta768t;
            case 22:
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                ((dLG4I) obj4).invoke((vMUNgJOTh) obj3);
                return rHta768t;
            case 23:
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj2;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj3;
                BNCXrIt bNCXrIt = ((Model3D_eCfmV) obj4).ul9uLJUM.rj2oTU;
                String str9 = bNCXrIt != null ? bNCXrIt.f6rOkeW : null;
                bcoboemnl4.setValue(str9 != null ? str9 : "");
                bcoboemnl5.setValue(Boolean.TRUE);
                return rHta768t;
            case 24:
                wipCQj wipcqj = (wipCQj) obj4;
                Model3D_eCfmV ecfmv5 = (Model3D_eCfmV) obj3;
                dLG4I dlg4i4 = (dLG4I) obj2;
                ZWIqQ UgSSdblux = wipcqj.UgSSdblux();
                if (UgSSdblux != null) {
                    VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
                    A77b6Fzh a77b6Fzh = vyuNBw instanceof A77b6Fzh ? (A77b6Fzh) vyuNBw : null;
                    if (a77b6Fzh != null) {
                        wipcqj.pCMOplmOO(true);
                        wipcqj.AAWjF6fH(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                        wipcqj.ADIKda(false);
                        wipcqj.O6GpiiET = EffectDef_kpF3wsvz.udFZ2CUi(wipcqj.f6rOkeW, null, null, new GqOiUzYF(wipcqj, dlg4i4, ecfmv5, UgSSdblux, a77b6Fzh, null), 3);
                    }
                }
                return rHta768t;
            case 25:
                ((dLG4I) obj4).invoke((QUxeB8i) obj3);
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                return rHta768t;
            case 26:
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                ((dLG4I) obj4).invoke(((Iobgjo) obj3).f6rOkeW);
                return rHta768t;
            case 27:
                ((dLG4I) obj4).invoke((GQXct) obj3);
                ((bcOBOeMNL) obj2).setValue(Boolean.FALSE);
                return rHta768t;
            case 28:
                String str10 = (String) obj4;
                jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) obj3;
                String str11 = (String) obj2;
                if (str10 == null) {
                    jal4kp1rj.remove(str11);
                } else {
                    jal4kp1rj.put(str11, str10);
                }
                return rHta768t;
            default:
                GkvO8DQb gkvO8DQb = (GkvO8DQb) obj4;
                wrznDVW wrzndvw = (wrznDVW) obj3;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj2;
                WcEWMG wcEWMG = gkvO8DQb.f6rOkeW;
                if (wcEWMG != null) {
                    AdiWBdA adiWBdA = new AdiWBdA(wcEWMG, gkvO8DQb);
                    wrzndvw.getClass();
                    adiWBdA.ul9uLJUM(wrzndvw.f6rOkeW);
                }
                bcoboemnl6.setValue(K0ByhRNIW.wG8XtF);
                return rHta768t;
        }
    }

    public /* synthetic */ GLRender_Liogb(PoseTrack_A9wpCYS a9wpCYS, H96bl9DI0 h96bl9DI0, qilMAlM7 qilmalm7, duCqq6jce ducqq6jce) {
        this.ADIKda = 3;
        this.AAWjF6fH = a9wpCYS;
        this.QVd7WzeM = h96bl9DI0;
        this.ETXmI = qilmalm7;
    }

    public /* synthetic */ GLRender_Liogb(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }
}
