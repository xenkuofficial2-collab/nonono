package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_S7kOENk implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ GLRender_S7kOENk(GLRender_qcMlACWN qcmlacwn, GLRender_DoSOwRon doSOwRon, GLRender_Ua1erJ78 ua1erJ78, List list, GLRender_Ua1erJ78 ua1erJ782) {
        this.ADIKda = 0;
        this.AAWjF6fH = qcmlacwn;
        this.QVd7WzeM = doSOwRon;
        this.ETXmI = ua1erJ78;
        this.LyrUgTu = list;
        this.yzolvGg = ua1erJ782;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        String whjgU;
        Object obj;
        BR5hKZl9 bR5hKZl9;
        List rGxYDgGQl;
        Object obj2;
        List UgSSdblux;
        Collection collection;
        Object obj3;
        Object obj4;
        String O6GpiiET;
        String str;
        int i = this.ADIKda;
        int i2 = 4;
        int i3 = 2;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object obj5 = this.LyrUgTu;
        Object obj6 = this.yzolvGg;
        Object obj7 = this.ETXmI;
        Object obj8 = this.QVd7WzeM;
        Object obj9 = this.AAWjF6fH;
        switch (i) {
            case 0:
                GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) obj9;
                GLRender_DoSOwRon doSOwRon = (GLRender_DoSOwRon) obj8;
                GLRender_Ua1erJ78 ua1erJ78 = (GLRender_Ua1erJ78) obj7;
                List list = (List) obj5;
                GLRender_Ua1erJ78 ua1erJ782 = (GLRender_Ua1erJ78) obj6;
                GLRender_iAknp iaknp = qcmlacwn.ETXmI;
                iaknp.getClass();
                GLES20.glEnable(3042);
                iaknp.getClass();
                GLES20.glBlendEquation(32774);
                GLES20.glBlendFunc(1, 1);
                try {
                    GLRender_qcMlACWN.HFMOOd6dn(qcmlacwn, doSOwRon, ua1erJ78.yzolvGg, new float[]{2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -2.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, -1.0f, 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f}, qcmlacwn.VqSO4Lt.AAWjF6fH, 1.0f / list.size(), GLRender_yePm35I.ezDzCv6, ua1erJ782.yzolvGg, Token.CATCH);
                    return rHta768t;
                } finally {
                    GLES20.glBlendFunc(1, 771);
                }
            case 1:
                dLG4I dlg4i = (dLG4I) obj9;
                ArrayList arrayList = (ArrayList) obj8;
                ziZyFV zizyfv = (ziZyFV) obj7;
                String str2 = (String) obj6;
                ((bcOBOeMNL) obj5).setValue(Boolean.FALSE);
                if (arrayList.size() == 1) {
                    whjgU = (String) BVWVeKmIb.WAs82OgJ(arrayList);
                } else {
                    H2ruV h2ruV = QZ1oqTZB.f6rOkeW;
                    whjgU = QZ1oqTZB.whjgU(zizyfv.f6rOkeW, str2);
                }
                dlg4i.invoke(whjgU);
                return rHta768t;
            case 2:
                rTBE8GKt rtbe8gkt = (rTBE8GKt) obj9;
                NVU1I76T nvu1i76t = (NVU1I76T) obj8;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj5;
                if (((Boolean) ((bcOBOeMNL) obj7).getValue()).booleanValue() || rtbe8gkt.ezDzCv6()) {
                    Long l = (Long) bcoboemnl.getValue();
                    Long l2 = (Long) bcoboemnl2.getValue();
                    long HFMOOd6dn = nvu1i76t.HFMOOd6dn();
                    if (l != null && l2 != null) {
                        return new wGMl1V(Math.min(l.longValue(), l2.longValue()), Math.max(l.longValue(), l2.longValue()));
                    }
                    if (l != null) {
                        return new wGMl1V(Math.min(l.longValue(), HFMOOd6dn), Math.max(l.longValue(), HFMOOd6dn));
                    }
                    if (l2 != null) {
                        return new wGMl1V(Math.min(l2.longValue(), HFMOOd6dn), Math.max(l2.longValue(), HFMOOd6dn));
                    }
                }
                return null;
            case 3:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj9;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj7;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj5;
                ixQaRVkBD ixqarvkbd = (ixQaRVkBD) ((bcOBOeMNL) obj8).getValue();
                if ((((K0ByhRNIW) bcoboemnl3.getValue()) == K0ByhRNIW.LyrUgTu || ((K0ByhRNIW) bcoboemnl3.getValue()) == K0ByhRNIW.wZgCypW) && ixqarvkbd != null) {
                    ListIterator listIterator = ku1ncc8j.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                        if (l3yuamda6.hasNext()) {
                            obj = l3yuamda6.next();
                            if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj).f6rOkeW, (String) bcoboemnl4.getValue())) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    wrznDVW wrzndvw = (wrznDVW) obj;
                    if (wrzndvw != null && (bR5hKZl9 = wrzndvw.ul9uLJUM) != null && (rGxYDgGQl = EffectDef_kg2B870dM.rGxYDgGQl(bR5hKZl9)) != null) {
                        Iterator it = rGxYDgGQl.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (EffectDef_kpF3wsvz.efpUr(((Timeline_xsf5Ve8AE) next).f6rOkeW, (String) bcoboemnl5.getValue())) {
                                    obj2 = next;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj2;
                        if (xsf5ve8ae != null && (UgSSdblux = xsf5ve8ae.UgSSdblux(ixqarvkbd)) != null) {
                            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(UgSSdblux, 10));
                            Iterator it2 = UgSSdblux.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(Long.valueOf(((AXn6vn2N) it2.next()).AAWjF6fH));
                            }
                            return BVWVeKmIb.veVFw0SX(arrayList2);
                        }
                    }
                }
                return u3kuG.ADIKda;
            case 4:
                jAL4kp1Rj jal4kp1rj = (jAL4kp1Rj) obj9;
                String str3 = (String) obj8;
                jAL4kp1Rj jal4kp1rj2 = (jAL4kp1Rj) obj7;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj6;
                de0C1i de0c1i = (de0C1i) obj5;
                if (jal4kp1rj.containsKey(str3) || !((collection = (Collection) jal4kp1rj2.get(str3)) == null || collection.isEmpty())) {
                    jal4kp1rj.remove(str3);
                    jal4kp1rj2.remove(str3);
                    if (((PiPCnBQ) bcoboemnl6.getValue()) == PiPCnBQ.SCALE_Y) {
                        bcoboemnl6.setValue(PiPCnBQ.SCALE_X);
                    }
                } else {
                    Float f = (Float) ((Map) de0c1i.getValue()).get(str3);
                    jal4kp1rj.put(str3, Float.valueOf(f != null ? f.floatValue() : 100.0f));
                }
                return rHta768t;
            case 5:
                crDOFXJO crdofxjo = (crDOFXJO) obj8;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj7;
                jAL4kp1Rj jal4kp1rj3 = (jAL4kp1Rj) obj6;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) obj5;
                ListIterator listIterator2 = ((DataModel_ku1nCC8J) obj9).listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (l3yuamda62.hasNext()) {
                        obj3 = l3yuamda62.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj3).f6rOkeW, (String) bcoboemnl7.getValue())) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                wrznDVW wrzndvw2 = (wrznDVW) obj3;
                BR5hKZl9 bR5hKZl92 = wrzndvw2 != null ? wrzndvw2.ul9uLJUM : null;
                FLGIkr fLGIkr = bR5hKZl92 instanceof FLGIkr ? (FLGIkr) bR5hKZl92 : null;
                String str4 = (String) bcoboemnl7.getValue();
                Object[] objArr7 = (str4 != null ? (U1246QOy6) jal4kp1rj3.get(str4) : null) != null;
                if ((fLGIkr != null ? fLGIkr.ADIKda : null) != null && objArr7 != true) {
                    crdofxjo.getClass();
                    crdofxjo.pCMOplmOO.setValue(ZrjUVK.ADIKda);
                } else if (objArr7 != false) {
                    if ((fLGIkr != null ? fLGIkr.ADIKda : null) == null) {
                        crdofxjo.getClass();
                        crdofxjo.pCMOplmOO.setValue(ZrjUVK.AAWjF6fH);
                    }
                }
                bcoboemnl8.setValue(K0ByhRNIW.v1apS);
                return rHta768t;
            case 6:
                DataModel_ku1nCC8J ku1ncc8j2 = (DataModel_ku1nCC8J) obj9;
                List<PiPCnBQ> list2 = (List) obj5;
                N1fObMQ n1fObMQ = (N1fObMQ) obj8;
                t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) obj7;
                BiWD0 biWD0 = (BiWD0) obj6;
                HashSet hashSet = new HashSet();
                ListIterator listIterator3 = ku1ncc8j2.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                    if (l3yuamda63.hasNext()) {
                        String str5 = ((wrznDVW) l3yuamda63.next()).QVd7WzeM;
                        if (str5 != null) {
                            hashSet.add(str5);
                        }
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        ListIterator listIterator4 = ku1ncc8j2.listIterator();
                        while (true) {
                            l3YuaMdA6 l3yuamda64 = (l3YuaMdA6) listIterator4;
                            if (!l3yuamda64.hasNext()) {
                                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(arrayList3, 10));
                                int size = arrayList3.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    Object obj10 = arrayList3.get(i4);
                                    i4++;
                                    arrayList4.add(((wrznDVW) obj10).f6rOkeW);
                                }
                                return arrayList4;
                            }
                            Object next2 = l3yuamda64.next();
                            wrznDVW wrzndvw3 = (wrznDVW) next2;
                            BR5hKZl9 bR5hKZl93 = wrzndvw3.ul9uLJUM;
                            String str6 = wrzndvw3.f6rOkeW;
                            WqvhZ9 wqvhZ9 = bR5hKZl93 instanceof WqvhZ9 ? (WqvhZ9) bR5hKZl93 : null;
                            if (wqvhZ9 != null && wqvhZ9.whjgU == null) {
                                if (wrzndvw3.QVd7WzeM == null && !hashSet.contains(str6)) {
                                    if (!list2.isEmpty()) {
                                        for (PiPCnBQ piPCnBQ : list2) {
                                            float f6rOkeW = t5tkskvf0.f6rOkeW(str6, piPCnBQ);
                                            int i5 = UeCjX.f6rOkeW[piPCnBQ.ordinal()];
                                            if (f6rOkeW == ((i5 == 1 || i5 == 2) ? 100.0f : i5 != 3 ? (i5 == i2 || i5 == 5) ? 0.5f : TimelineKeyframeEngine.ezDzCv6 : 1.0f)) {
                                                i2 = 4;
                                            }
                                        }
                                    }
                                    if (!list2.isEmpty()) {
                                        Iterator it3 = list2.iterator();
                                        while (it3.hasNext()) {
                                            Collection collection2 = (Collection) Timeline_G5BExk.JYycKj(biWD0, (PiPCnBQ) it3.next()).get(str6);
                                            if (collection2 == null || collection2.isEmpty()) {
                                            }
                                        }
                                    }
                                    n1fObMQ.getClass();
                                    str6.getClass();
                                    xKK5J xkk5j = n1fObMQ.f6rOkeW.ETXmI;
                                    if (xkk5j == null || !xkk5j.ADIKda.isEmpty()) {
                                        Iterator it4 = xkk5j.iterator();
                                        while (((U10BZj5mp) it4).hasNext()) {
                                            if (((jAL4kp1Rj) ((U10BZj5mp) it4).next()).containsKey(str6)) {
                                            }
                                        }
                                    }
                                }
                                arrayList3.add(next2);
                            }
                            i2 = 4;
                        }
                    }
                }
                break;
            case 7:
                DataModel_ku1nCC8J ku1ncc8j3 = (DataModel_ku1nCC8J) obj7;
                Set set = (Set) obj6;
                Set set2 = (Set) obj5;
                List<xb1SeqG> list3 = (List) ((dLG4I) obj9).invoke(((MnRVUi) obj8).f6rOkeW);
                if (!list3.isEmpty()) {
                    ku1ncc8j3.clear();
                    ArrayList arrayList5 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                    for (xb1SeqG xb1seqg : list3) {
                        String str7 = xb1seqg.f6rOkeW;
                        String str8 = xb1seqg.whjgU;
                        Iterator it5 = hdYbi.wG8XtF.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                obj4 = it5.next();
                                if (((hdYbi) obj4).ADIKda.equals(str8)) {
                                }
                            } else {
                                obj4 = null;
                            }
                        }
                        hdYbi hdybi = (hdYbi) obj4;
                        if (hdybi == null) {
                            hdYbi.QVd7WzeM.getClass();
                            O6GpiiET = Model3D_ts1.v1apS(str8);
                            if (O6GpiiET == null) {
                                arrayList5.add(new DataModel_ghIqyIBc(str7, str8, Long.valueOf(xb1seqg.ezDzCv6)));
                            }
                            str8 = O6GpiiET;
                            arrayList5.add(new DataModel_ghIqyIBc(str7, str8, Long.valueOf(xb1seqg.ezDzCv6)));
                        } else {
                            hdYbi.QVd7WzeM.getClass();
                            O6GpiiET = Model3D_ts1.O6GpiiET(hdybi);
                            if (EffectDef_kpF3wsvz.efpUr(O6GpiiET, "kfPos*")) {
                                if (!set.contains(str7)) {
                                    arrayList5.add(new DataModel_ghIqyIBc(str7, str8, Long.valueOf(xb1seqg.ezDzCv6)));
                                }
                                str8 = O6GpiiET;
                                arrayList5.add(new DataModel_ghIqyIBc(str7, str8, Long.valueOf(xb1seqg.ezDzCv6)));
                            } else {
                                if (EffectDef_kpF3wsvz.efpUr(O6GpiiET, "kfRot*")) {
                                    if (!set2.contains(str7)) {
                                    }
                                    str8 = O6GpiiET;
                                }
                                arrayList5.add(new DataModel_ghIqyIBc(str7, str8, Long.valueOf(xb1seqg.ezDzCv6)));
                            }
                        }
                    }
                    ku1ncc8j3.addAll(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList5)));
                }
                return rHta768t;
            case 8:
                PoseTrack_BwRocq bwRocq = (PoseTrack_BwRocq) obj9;
                Fqod6 fqod6 = ((a07sUSkW) obj8).f6rOkeW;
                ObpsH obpsH = (ObpsH) obj7;
                dLG4I dlg4i2 = (dLG4I) obj6;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) obj5;
                HZG6iE9 hZG6iE9 = (HZG6iE9) bwRocq.ETXmI;
                HyAptSK hyAptSK = hZG6iE9 != null ? (HyAptSK) hZG6iE9.invoke(fqod6.f6rOkeW, obpsH) : null;
                if (hyAptSK != null) {
                    PoseTrack_WRD4fCj7.ul9uLJUM(fqod6, hyAptSK, dlg4i2, bcoboemnl9, new kZP27GF(fqod6), bwRocq);
                }
                return rHta768t;
            case 9:
                sOUIo souio = (sOUIo) obj9;
                PoseTrack_WRD4fCj7.l844Z((dLG4I) obj7, (PoseTrack_BwRocq) obj6, (bcOBOeMNL) obj5, souio.f6rOkeW, souio.whjgU, (VSJ3yWHEN) obj8, souio);
                return rHta768t;
            case 10:
                float[] fArr = (float[]) obj8;
                gBIdZl gbidzl = (gBIdZl) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                GLRender_SrdR2Jx6 srdR2Jx6 = ((GLRender_q04aYW) obj9).NypfFTf;
                Iterator it6 = ((ArrayList) obj7).iterator();
                if (!it6.hasNext()) {
                    Analytics_hLre3N.yzolvGg();
                    return null;
                }
                float f2 = ((TeyuR) arrayList6.get(((Number) it6.next()).intValue())).whjgU.f6rOkeW.ETXmI.AAWjF6fH.ezDzCv6;
                while (it6.hasNext()) {
                    f2 = Math.max(f2, ((TeyuR) arrayList6.get(((Number) it6.next()).intValue())).whjgU.f6rOkeW.ETXmI.AAWjF6fH.ezDzCv6);
                }
                BC2Y2x bC2Y2x = gbidzl.l844Z;
                srdR2Jx6.HFMOOd6dn(f2, bC2Y2x.ul9uLJUM, bC2Y2x.l844Z, fArr);
                return rHta768t;
            case 11:
                rE0U8N re0u8n = (rE0U8N) obj9;
                ArrayList arrayList7 = (ArrayList) obj8;
                Nt31MBi nt31MBi = (Nt31MBi) obj7;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj5;
                boolean Ads_z = ((Map) obj6) != null;
                re0u8n.getClass();
                oeH2scV0n.getClass();
                UI_l9NrQ9 l9nrq9 = new UI_l9NrQ9(re0u8n, nt31MBi, arrayList7, oeH2scV0n, 28);
                str = "disableAttribute";
                if (!Ads_z) {
                    l9nrq9.f6rOkeW();
                    return rHta768t;
                }
                int size2 = arrayList7.size();
                Object obj11 = null;
                boolean z2 = false;
                int i6 = 0;
                while (true) {
                    if (i6 < size2) {
                        Object obj12 = arrayList7.get(i6);
                        i6++;
                        if (((tSE6O) obj12).f6rOkeW == 7) {
                            if (z2) {
                                Analytics_hLre3N.wZgCypW("Collection contains more than one matching element.");
                            } else {
                                z2 = true;
                                obj11 = obj12;
                            }
                        }
                    } else {
                        if (z2) {
                            tSE6O tse6o = (tSE6O) obj11;
                            boolean pCMOplmOO = re0u8n.pCMOplmOO(7);
                            int i7 = re0u8n.l844Z(34016, 1)[0];
                            int Ads_i8 = re0u8n.l844Z(34964, 1)[0];
                            rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{33992}, null, 4);
                            int UI_i9 = re0u8n.l844Z(32873, 1)[0];
                            rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i7}, null, 4);
                            try {
                                l9nrq9.f6rOkeW();
                                return rHta768t;
                            } finally {
                                tse6o.f6rOkeW(re0u8n);
                                rE0U8N.UgSSdblux(re0u8n, pCMOplmOO ? "enableAttribute" : "disableAttribute", new int[]{7}, null, 4);
                                rE0U8N.UgSSdblux(re0u8n, "bindBuffer", new int[]{34962, Ads_i8}, null, 4);
                                rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{33992}, null, 4);
                                rE0U8N.UgSSdblux(re0u8n, "bindTexture", new int[]{3553, UI_i9}, null, 4);
                                rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i7}, null, 4);
                            }
                        }
                        MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                    }
                }
                return null;
            case 12:
                ((bcOBOeMNL) obj8).setValue(null);
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj9, null, null, new eC9x0((Context) obj7, (vjAvwZuom) obj6, (clnTCv2M) obj5, null, 6), 3);
                return rHta768t;
            case 13:
                ((bcOBOeMNL) obj8).setValue(null);
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj9, null, null, new PoseTrack_qenqFZ4((Context) obj7, (INj0gv) obj6, (clnTCv2M) obj5, (Skjdi) null, 10), 3);
                return rHta768t;
            case 14:
                String str9 = (String) obj8;
                umLoksz umloksz = (umLoksz) obj7;
                RbHtkTk rbHtkTk = (RbHtkTk) obj6;
                clnTCv2M clntcv2m = (clnTCv2M) obj5;
                Object systemService = ((Context) obj9).getSystemService("clipboard");
                ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("Keyflow", str9));
                }
                EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new FIMN2b8H(rbHtkTk, clntcv2m, (Skjdi) (objArr == true ? 1 : 0), i3), 3);
                return rHta768t;
            case 15:
                mahuQU2fQ mahuqu2fq = (mahuQU2fQ) obj9;
                nmrKhv7X2 nmrkhv7x2 = (nmrKhv7X2) obj7;
                org.mozilla.javascript.Context context = (org.mozilla.javascript.Context) obj6;
                Scriptable scriptable = (Scriptable) obj5;
                o9bWH9am f6rOkeW2 = mahuqu2fq.ETXmI.f6rOkeW(((o9bWH9am) obj8).pCMOplmOO);
                if (f6rOkeW2 != null) {
                    return nmrkhv7x2.pCMOplmOO(context, scriptable, mahuqu2fq, f6rOkeW2);
                }
                return null;
            default:
                WcEWMG wcEWMG = (WcEWMG) obj9;
                GkvO8DQb gkvO8DQb = (GkvO8DQb) obj8;
                wrznDVW wrzndvw4 = (wrznDVW) obj7;
                fGWhN fgwhn = (fGWhN) obj6;
                ((bcOBOeMNL) obj5).setValue(Boolean.FALSE);
                wcEWMG.getClass();
                gkvO8DQb.getClass();
                vGids f6rOkeW3 = gkvO8DQb.f6rOkeW();
                if (f6rOkeW3 != null) {
                    DataModel_V5wTnZ v5wTnZ = f6rOkeW3.ETXmI;
                    if (wrzndvw4 != null && fgwhn != null) {
                        String str10 = fgwhn.f6rOkeW;
                        if (!EffectDef_kpF3wsvz.efpUr(str10, f6rOkeW3.ezDzCv6)) {
                            fHqyRIS fhqyris = EB0R1dRr.f6rOkeW;
                            f6rOkeW3.yzolvGg.ADIKda(EB0R1dRr.l844Z(wcEWMG.ul9uLJUM(), wrzndvw4, fgwhn, f6rOkeW3.l844Z, wcEWMG.ezDzCv6()));
                            v5wTnZ.setValue(new DataModel_yluye(wrzndvw4.f6rOkeW, str10));
                        }
                    }
                    v5wTnZ.setValue(null);
                }
                return rHta768t;
        }
    }

    public /* synthetic */ GLRender_S7kOENk(DataModel_ku1nCC8J ku1ncc8j, List list, N1fObMQ n1fObMQ, t5tKsKVF0 t5tkskvf0, BiWD0 biWD0) {
        this.ADIKda = 6;
        this.AAWjF6fH = ku1ncc8j;
        this.LyrUgTu = list;
        this.QVd7WzeM = n1fObMQ;
        this.ETXmI = t5tkskvf0;
        this.yzolvGg = biWD0;
    }

    public /* synthetic */ GLRender_S7kOENk(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
    }
}
