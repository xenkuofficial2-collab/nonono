package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_EP5YqZ implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ Graphics_EP5YqZ(h3kLAdYFg h3kladyfg, PoseTrack_Wq7yZGdm wq7yZGdm) {
        this.ADIKda = 1;
        this.AAWjF6fH = h3kladyfg;
        this.QVd7WzeM = wq7yZGdm;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        String str;
        GXIrryl0 whjgU;
        int i = 10;
        int i2 = 2;
        int i3 = 7;
        Object obj2 = null;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1;
        switch (this.ADIKda) {
            case 0:
                TPc1B tPc1B = (TPc1B) this.QVd7WzeM;
                h3kLAdYFg h3kladyfg = (h3kLAdYFg) this.AAWjF6fH;
                Q87EWmj whjgU2 = tPc1B.whjgU(((Integer) obj).intValue());
                int i7 = whjgU2.f6rOkeW;
                List list = whjgU2.whjgU;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int Ads_i8 = 0;
                while (i4 < size) {
                    int UI_i9 = (int) ((ry6iyxaGG) list.get(i4)).f6rOkeW;
                    arrayList.add(new DataModel_yluye(Integer.valueOf(i7), new uj7tU9(h3kladyfg.whjgU(Ads_i8, UI_i9))));
                    i7++;
                    Ads_i8 += UI_i9;
                    i4++;
                }
                break;
            case 1:
                h3kLAdYFg h3kladyfg2 = (h3kLAdYFg) this.AAWjF6fH;
                PoseTrack_Wq7yZGdm wq7yZGdm = (PoseTrack_Wq7yZGdm) this.QVd7WzeM;
                int intValue = ((Integer) obj).intValue();
                TPc1B tPc1B2 = (TPc1B) h3kladyfg2.LyrUgTu;
                int i10 = tPc1B2.ADIKda;
                int l844Z = tPc1B2.l844Z(intValue);
                break;
            case 2:
                nyTRVt nytrvt = (nyTRVt) this.QVd7WzeM;
                Object obj3 = this.AAWjF6fH;
                nytrvt.QVd7WzeM.ADIKda(obj3);
                break;
            case 3:
                break;
            case 4:
                Uj7c5p uj7c5p = (Uj7c5p) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.AAWjF6fH;
                ve0l8Zy8R ve0l8zy8r = (ve0l8Zy8R) obj;
                ve0l8zy8r.getClass();
                PoseTrack_OftZSR.UgSSdblux(ve0l8zy8r, ((Uj7c5p) bcoboemnl.getValue()) == uj7c5p);
                break;
            case 5:
                z8QOJ z8qoj = (z8QOJ) obj;
                ArrayList LjzdkTaiR = EffectDef_IbZHUkiv.LjzdkTaiR((List) this.QVd7WzeM, (OeH2scV0n) ((PoseTrack_q5b6sw) this.AAWjF6fH).whjgU);
                if (LjzdkTaiR != null) {
                    int size2 = LjzdkTaiR.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        DataModel_yluye yluyeVar = (DataModel_yluye) LjzdkTaiR.get(i11);
                        uOT3x3828 uot3x3828 = (uOT3x3828) yluyeVar.ADIKda;
                        OeH2scV0n oeH2scV0n = (OeH2scV0n) yluyeVar.AAWjF6fH;
                        z8QOJ.ADIKda(z8qoj, uot3x3828, oeH2scV0n != null ? ((Lk9JHt1hY) oeH2scV0n.f6rOkeW()).f6rOkeW : 0L);
                    }
                }
                break;
            case 6:
                uOT3x3828 uot3x38282 = (uOT3x3828) this.QVd7WzeM;
                k4hyHiqu k4hyhiqu = (k4hyHiqu) this.AAWjF6fH;
                z8QOJ.VqSO4Lt((z8QOJ) obj, uot3x38282, ModelVideoImportPipeline.JYycKj(k4hyhiqu.SVzd8() * (-((Number) k4hyhiqu.rDKpR1.ul9uLJUM()).floatValue())), 0, null, 12);
                break;
            case 7:
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) this.QVd7WzeM;
                BRbRmh4 bRbRmh4 = (BRbRmh4) this.AAWjF6fH;
                DataModel_yluye yluyeVar2 = (DataModel_yluye) obj;
                yluyeVar2.getClass();
                String str2 = (String) yluyeVar2.ADIKda;
                long longValue = ((Number) yluyeVar2.AAWjF6fH).longValue();
                Iterator it = ((YeGQBPlQ) eyVXRY.ADIKda).f6rOkeW.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((J86R1) next).f6rOkeW, str2)) {
                            obj2 = next;
                        }
                    }
                }
                J86R1 j86r1 = (J86R1) obj2;
                if (j86r1 != null && (str = j86r1.whjgU) != null) {
                    str2 = str;
                }
                break;
            case 8:
                dBb5moj dbb5moj = (dBb5moj) this.QVd7WzeM;
                trRDpaY trrdpay = (trRDpaY) this.AAWjF6fH;
                qSOxjOR2 qsoxjor2 = (qSOxjOR2) obj;
                float HFMOOd6dn = ((DataModel_j7erPF) dbb5moj.ul9uLJUM.AAWjF6fH).HFMOOd6dn();
                float intBitsToFloat = Float.intBitsToFloat((int) (qsoxjor2.u7AVZt5 & 4294967295L));
                if (!Float.isNaN(HFMOOd6dn) && !Float.isNaN(intBitsToFloat) && intBitsToFloat != TimelineKeyframeEngine.ezDzCv6) {
                    float floatValue = ((Number) trrdpay.ul9uLJUM()).floatValue();
                    qsoxjor2.wZgCypW(PoseTrack_rfFmAGly.ul9uLJUM(qsoxjor2, floatValue));
                    qsoxjor2.K9OlLG(PoseTrack_rfFmAGly.l844Z(qsoxjor2, floatValue));
                    qsoxjor2.LjzdkTaiR(PoseTrack_uoUWWh.ul9uLJUM(0.5f, (HFMOOd6dn + intBitsToFloat) / intBitsToFloat));
                }
                break;
            case 9:
                String str3 = (String) this.QVd7WzeM;
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) this.AAWjF6fH;
                ve0l8Zy8R ve0l8zy8r2 = (ve0l8Zy8R) obj;
                VI0YGtRVO[] vI0YGtRVOArr = PoseTrack_OftZSR.f6rOkeW;
                y2rNGlqb y2rnglqb = bY4lO.rj2oTU;
                VI0YGtRVO vI0YGtRVO = PoseTrack_OftZSR.f6rOkeW[10];
                ve0l8zy8r2.ETXmI(y2rnglqb, Float.valueOf(1.0f));
                PoseTrack_OftZSR.whjgU(ve0l8zy8r2, str3);
                ve0l8zy8r2.ETXmI(cSlMYE7u.whjgU, new mVN6m5(null, new GLRender_yfKa3Cq9(i3, oeH2scV0n2)));
                break;
            case 10:
                OeH2scV0n oeH2scV0n3 = (OeH2scV0n) this.QVd7WzeM;
                rQxAQQ rqxaqq = (rQxAQQ) this.AAWjF6fH;
                File file = (File) obj;
                file.getClass();
                oeH2scV0n3.f6rOkeW();
                Object obj4 = PoseTrack_jBxdh5dqn.f6rOkeW;
                rQxAQQ f6rOkeW = PoseTrack_jBxdh5dqn.f6rOkeW(rqxaqq);
                rQxAQQ.f6rOkeW(file.length(), f6rOkeW.l844Z, "pose cache bytes");
                Model3D_VosXimm vosXimm = Model3D_VosXimm.f6rOkeW;
                break;
            case 11:
                HashMap hashMap = (HashMap) this.QVd7WzeM;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.AAWjF6fH;
                String str4 = (String) obj;
                str4.getClass();
                String str5 = (String) hashMap.get(str4);
                if (str5 == null) {
                    List list2 = (List) linkedHashMap.get(NVHKIx9A.whjgU(str4));
                    if (list2 != null) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 12:
                DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.AAWjF6fH;
                Bitmap bitmap = (Bitmap) obj;
                if (tXEfk3.ADIKda) {
                    bcoboemnl2.setValue(bitmap);
                }
                break;
            case 13:
                GLRender_q04aYW q04ayw = (GLRender_q04aYW) this.QVd7WzeM;
                PXmJg pXmJg = (PXmJg) this.AAWjF6fH;
                ((kwxop) obj).getClass();
                break;
            case 14:
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.QVd7WzeM;
                long j = ((kZy9MHOj) this.AAWjF6fH).f6rOkeW;
                GXIrryl0 gXIrryl0 = (GXIrryl0) obj;
                vO6l5LZj vo6l5lzj = (vO6l5LZj) bcoboemnl3.getValue();
                ArrayList arrayList2 = vo6l5lzj.f6rOkeW.ezDzCv6;
                int size3 = arrayList2.size();
                int i12 = 0;
                while (true) {
                    if (i12 < size3) {
                        Object obj5 = arrayList2.get(i12);
                        i12++;
                        if (((kZy9MHOj) obj5).f6rOkeW != j) {
                            i5++;
                        }
                    } else {
                        i5 = -1;
                    }
                }
                kZy9MHOj kzy9mhoj = (kZy9MHOj) BVWVeKmIb.rhcemTaC(vo6l5lzj.f6rOkeW.ezDzCv6, i5);
                if (kzy9mhoj != null && (whjgU = vo6l5lzj.whjgU(kzy9mhoj.whjgU, kzy9mhoj.ezDzCv6, vo6l5lzj.ezDzCv6(i5), gXIrryl0.f6rOkeW)) != null) {
                    long j2 = whjgU.f6rOkeW;
                    vo6l5lzj.l844Z.whjgU(Long.valueOf(j), Float.valueOf(Float.intBitsToFloat((int) (j2 >> 32))), Float.valueOf(Float.intBitsToFloat((int) (j2 & 4294967295L))));
                }
                break;
            case 15:
                hFnkbt2 hfnkbt2 = (hFnkbt2) this.QVd7WzeM;
                uOT3x3828 uot3x38283 = (uOT3x3828) this.AAWjF6fH;
                z8QOJ z8qoj2 = (z8QOJ) obj;
                boolean Ads_z = hfnkbt2.u7AVZt5;
                float f = hfnkbt2.LjzdkTaiR;
                if (Ads_z) {
                    z8QOJ.ETXmI(z8qoj2, uot3x38283, z8qoj2.tbvUv(f), z8qoj2.tbvUv(hfnkbt2.kYyJL6z));
                } else {
                    z8QOJ.pCMOplmOO(z8qoj2, uot3x38283, z8qoj2.tbvUv(f), z8qoj2.tbvUv(hfnkbt2.kYyJL6z));
                }
                break;
            case 16:
                zXTvrB4xO zxtvrb4xo = (zXTvrB4xO) this.QVd7WzeM;
                uOT3x3828 uot3x38284 = (uOT3x3828) this.AAWjF6fH;
                z8QOJ z8qoj3 = (z8QOJ) obj;
                long j3 = ((Lk9JHt1hY) zxtvrb4xo.LjzdkTaiR.invoke(z8qoj3)).f6rOkeW;
                if (zxtvrb4xo.kYyJL6z) {
                    z8QOJ.wZgCypW(z8qoj3, uot3x38284, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                } else {
                    z8QOJ.VqSO4Lt(z8qoj3, uot3x38284, (int) (j3 >> 32), (int) (j3 & 4294967295L), null, 12);
                }
                break;
            case 17:
                qlmEYWn qlmeywn = (qlmEYWn) this.QVd7WzeM;
                uOT3x3828 uot3x38285 = (uOT3x3828) this.AAWjF6fH;
                z8QOJ z8qoj4 = (z8QOJ) obj;
                boolean z2 = qlmeywn.efpUr;
                float f2 = qlmeywn.LjzdkTaiR;
                if (z2) {
                    z8QOJ.ETXmI(z8qoj4, uot3x38285, z8qoj4.tbvUv(f2), z8qoj4.tbvUv(qlmeywn.kYyJL6z));
                } else {
                    z8QOJ.pCMOplmOO(z8qoj4, uot3x38285, z8qoj4.tbvUv(f2), z8qoj4.tbvUv(qlmeywn.kYyJL6z));
                }
                break;
            case 18:
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.QVd7WzeM;
                z8QOJ z8qoj5 = (z8QOJ) obj;
                Xf9BNCqkM xf9BNCqkM = new Xf9BNCqkM(3, (ArrayList) this.AAWjF6fH);
                z8qoj5.ADIKda = true;
                xf9BNCqkM.invoke(z8qoj5);
                z8qoj5.ADIKda = false;
                bcoboemnl4.getValue();
                break;
            case 19:
                DiUbf diUbf = (DiUbf) this.QVd7WzeM;
                QdQ93 qdQ93 = (QdQ93) this.AAWjF6fH;
                ((HSWWpyqj) obj).getClass();
                diUbf.ETXmI.setValue(qdQ93);
                break;
            case 20:
                List list3 = (List) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) this.AAWjF6fH;
                gRf9DDm grf9ddm = (gRf9DDm) obj;
                grf9ddm.getClass();
                gRf9DDm.CaRhJh1(grf9ddm, "language", new PoseTrack_I5TUgJER(new bA9T4NubU(bcoboemnl5, i4), true, -1716414246), 2);
                grf9ddm.rinpGNjq6(list3.size(), new XEMW9VXbz(new PoseTrack_xiegq(bcoboemnl5, 5), i, list3), new FywltTJoz(list3, i3), new PoseTrack_I5TUgJER(new PoseTrack_JfKRQcd(list3, list3, i6), true, 2039820996));
                break;
            case 21:
                AXn6vn2N aXn6vn2N = (AXn6vn2N) this.QVd7WzeM;
                UrnQF9PpA urnQF9PpA = (UrnQF9PpA) this.AAWjF6fH;
                DataModel_yluye yluyeVar3 = urnQF9PpA.UgSSdblux;
                String str6 = urnQF9PpA.f6rOkeW;
                YgQpSj ygQpSj = (YgQpSj) obj;
                ygQpSj.getClass();
                Model3D_eCfmV ecfmv = ygQpSj.f6rOkeW;
                if (aXn6vn2N != null && yluyeVar3 != null) {
                    long j4 = aXn6vn2N.AAWjF6fH;
                    str6.getClass();
                    if (ygQpSj.whjgU(str6)) {
                        break;
                    }
                } else if (aXn6vn2N != null) {
                    ecfmv.getClass();
                    break;
                } else if (yluyeVar3 == null) {
                    ecfmv.getClass();
                    break;
                } else {
                    str6.getClass();
                    if (ygQpSj.whjgU(str6)) {
                        DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str6);
                        vm8bbaTX.getClass();
                        String str7 = (String) vm8bbaTX.ADIKda;
                        Model3D_eCfmV QsFrG = ecfmv.QsFrG(str7);
                        if (QsFrG.ul9uLJUM.rGxYDgGQl.containsKey(str7)) {
                            break;
                        }
                    }
                }
                break;
            case 22:
                ArrayList arrayList3 = (ArrayList) this.QVd7WzeM;
                clnTCv2M clntcv2m = (clnTCv2M) this.AAWjF6fH;
                gRf9DDm grf9ddm2 = (gRf9DDm) obj;
                grf9ddm2.getClass();
                grf9ddm2.rinpGNjq6(arrayList3.size(), new XEMW9VXbz(new eLrpWci2(15), 13, arrayList3), new Ka1yS(1, arrayList3), new PoseTrack_I5TUgJER(new PoseTrack_JfKRQcd(arrayList3, clntcv2m, i2), true, 802480018));
                break;
            case 23:
                DataModel_EyVXRY eyVXRY2 = (DataModel_EyVXRY) this.QVd7WzeM;
                CeyymnWu ceyymnWu = (CeyymnWu) this.AAWjF6fH;
                U8xC5s u8xC5s = (U8xC5s) obj;
                u8xC5s.getClass();
                if (u8xC5s.l844Z != Pd4ELsId.ADIKda && YsU7tp.ul9uLJUM == eyVXRY2.ADIKda) {
                    YsU7tp.ul9uLJUM = null;
                }
                YsU7tp.ezDzCv6.post(new Graphics_gSRIzyH7(ceyymnWu, 17, u8xC5s));
                break;
            case 24:
                ((Handler) this.QVd7WzeM).post(new Graphics_gSRIzyH7((Graphics_yhNhGH) this.AAWjF6fH, 19, (List) obj));
                break;
            case 25:
                ((Handler) this.QVd7WzeM).post(new Graphics_gSRIzyH7((dLG4I) this.AAWjF6fH, 20, (List) obj));
                break;
            case 26:
                dLG4I dlg4i = (dLG4I) this.QVd7WzeM;
                hXHJaQOv hxhjaqov = (hXHJaQOv) this.AAWjF6fH;
                String str8 = (String) obj;
                str8.getClass();
                if (str8.length() > 1) {
                    if ((str8.charAt(0) == '/' || new File(str8).isAbsolute()) && ((Boolean) dlg4i.invoke(str8)).booleanValue() && (r0 = (String) hxhjaqov.invoke(str8)) != null) {
                        break;
                    }
                }
                break;
            case 27:
                GLRender_wD1oe4 wd1oe4 = (GLRender_wD1oe4) this.QVd7WzeM;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.AAWjF6fH;
                String str9 = (String) obj;
                str9.getClass();
                if (str9.startsWith("keyflow:/asset/")) {
                    String IlzY9q = FrFCZD.IlzY9q(str9, "keyflow:/asset/");
                    String str10 = (String) wd1oe4.invoke(IlzY9q);
                    if (str10 == null) {
                        linkedHashSet.add(IlzY9q);
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 28:
                dLG4I dlg4i2 = (dLG4I) this.QVd7WzeM;
                LinkedHashSet linkedHashSet2 = (LinkedHashSet) this.AAWjF6fH;
                String str11 = (String) obj;
                str11.getClass();
                if (str11.length() > 1 && ((str11.charAt(0) == '/' || new File(str11).isAbsolute()) && ((Boolean) dlg4i2.invoke(str11)).booleanValue())) {
                    linkedHashSet2.add(str11);
                }
                break;
            default:
                dLG4I dlg4i3 = (dLG4I) this.QVd7WzeM;
                xIoW1C xiow1c = (xIoW1C) this.AAWjF6fH;
                dlg4i3.invoke(new xIoW1C(xiow1c.f6rOkeW, xiow1c.whjgU, ((Integer) obj).intValue()));
                break;
        }
        return RHta768t.f6rOkeW;
    }

    public /* synthetic */ Graphics_EP5YqZ(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
    }
}
