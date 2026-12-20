package defpackage;

import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Model3D_VosXimm {
    public static final Model3D_VosXimm f6rOkeW = new Model3D_VosXimm();
    public static final List whjgU = oq9Xze3p.w1oFEcp8("KHR_materials_unlit", "KHR_materials_emissive_strength", "KHR_materials_pbrSpecularGlossiness", "KHR_texture_transform", "EXT_texture_webp");
    public static final List ezDzCv6 = oq9Xze3p.w1oFEcp8("image/png", "image/jpeg", "image/webp");
    public static final DataModel_eQlr9C ul9uLJUM = new DataModel_eQlr9C("TEXCOORD_([2-9]|[1-9][0-9]+)");

    public static H2ruV AAWjF6fH(float[] fArr) {
        return new H2ruV(fArr[0], fArr[1], fArr[2]);
    }

    public static LinkedHashMap ADIKda(Gs0LuPN gs0LuPN, Graphics_YAHK1u yAHK1u) {
        byte[] rinpGNjq6;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        owCtUf LyrUgTu = gs0LuPN.LyrUgTu("images");
        rQxAQQ rqxaqq = rQxAQQ.pCMOplmOO;
        int size = LyrUgTu != null ? LyrUgTu.f6rOkeW.size() : 0;
        rqxaqq.getClass();
        rQxAQQ.f6rOkeW(size, 48L, "images");
        int size2 = LyrUgTu != null ? LyrUgTu.f6rOkeW.size() : 0;
        for (int i = 0; i < size2; i++) {
            LyrUgTu.getClass();
            Gs0LuPN ul9uLJUM2 = LyrUgTu.ul9uLJUM(i);
            LinkedHashMap linkedHashMap2 = ul9uLJUM2.f6rOkeW;
            if (linkedHashMap2.containsKey("uri") == linkedHashMap2.containsKey("bufferView")) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            String pCMOplmOO = lwH0w.pCMOplmOO(i, "image_");
            boolean containsKey = linkedHashMap2.containsKey("uri");
            List list = ezDzCv6;
            if (containsKey) {
                String pCMOplmOO2 = ul9uLJUM2.pCMOplmOO("uri");
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add("data:" + ((String) it.next()) + ";base64");
                }
                if (!arrayList.contains(FrFCZD.RB9Whqf(pCMOplmOO2, ',', pCMOplmOO2))) {
                    throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, new VF0DVqz("external buffer or image", null, null), 2);
                }
                rinpGNjq6 = aIIaXcdE.f6rOkeW(aIIaXcdE.ezDzCv6, FrFCZD.Jtx7w0m(pCMOplmOO2, ',', pCMOplmOO2), 0, 6);
            } else {
                if (!list.contains(ul9uLJUM2.pCMOplmOO("mimeType"))) {
                    EffectDef_mkhcLAB.Je7HgT("image encoding (PNG/JPEG/WebP required)");
                    throw null;
                }
                Gs0LuPN YjE2wtb2 = yAHK1u.YjE2wtb2(EffectDef_Vc02bE4.efpUr(ul9uLJUM2, "bufferView", null));
                if (YjE2wtb2.f6rOkeW.containsKey("byteStride")) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                int efpUr = EffectDef_Vc02bE4.efpUr(YjE2wtb2, "byteOffset", 0);
                rinpGNjq6 = vgE25n5N.rinpGNjq6((byte[]) yAHK1u.whjgU, efpUr, EffectDef_Vc02bE4.efpUr(YjE2wtb2, "byteLength", null) + efpUr);
            }
            linkedHashMap.put(pCMOplmOO, rinpGNjq6);
        }
        return linkedHashMap;
    }

    public static final int HFMOOd6dn(int[] iArr, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, float f, ArrayList arrayList6, Ca20GQFeq ca20GQFeq, ArrayList arrayList7, ArrayList arrayList8, H2ruV h2ruV, DataModel_EyVXRY eyVXRY, rQxAQQ rqxaqq, float[] fArr, ArrayList arrayList9, ArrayList arrayList10, YzFyT yzFyT, YzFyT yzFyT2, Lkzhp[] lkzhpArr, int[] iArr2, Gs0LuPN gs0LuPN, int i) {
        float[] fArr2;
        float[] fArr3;
        int i2;
        H2ruV UhKhm3qDn;
        char c;
        float f2;
        H2ruV h2ruV2;
        H2ruV h2ruV3;
        float f3;
        float f4;
        float f5;
        float[] fArr4;
        H2ruV UgSSdblux;
        int i3;
        if (iArr != null && (i3 = iArr[i]) >= 0) {
            return i3;
        }
        float[] fArr5 = arrayList != null ? (float[]) arrayList.get(i) : null;
        float[] fArr6 = arrayList2 != null ? (float[]) arrayList2.get(i) : null;
        float[] fArr7 = arrayList3 != null ? (float[]) arrayList3.get(i) : null;
        float[] fArr8 = arrayList4 != null ? (float[]) arrayList4.get(i) : null;
        float[] ul9uLJUM2 = ul9uLJUM(arrayList5, fArr, arrayList9, arrayList10, i);
        float VqSO4Lt = arrayList5 == null ? f : Timeline_t78RT.VqSO4Lt(ul9uLJUM2);
        if (Math.abs(VqSO4Lt) <= 1.0E-10f) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return 0;
        }
        if (ca20GQFeq != null) {
            float[] fArr9 = (float[]) arrayList7.get(i);
            fArr9.getClass();
            i2 = 0;
            fArr2 = fArr7;
            H2ruV pCMOplmOO = Ca20GQFeq.pCMOplmOO((H2ruV) ca20GQFeq.ezDzCv6, (H2ruV) ca20GQFeq.ul9uLJUM, (H2ruV) ca20GQFeq.l844Z, fArr9);
            float f6 = pCMOplmOO.f6rOkeW;
            float[] fArr10 = ca20GQFeq.f6rOkeW;
            fArr3 = fArr8;
            UhKhm3qDn = new H2ruV(f6 + fArr10[12], pCMOplmOO.whjgU + fArr10[13], pCMOplmOO.ezDzCv6 + fArr10[14]);
        } else {
            fArr2 = fArr7;
            fArr3 = fArr8;
            i2 = 0;
            UhKhm3qDn = Timeline_t78RT.UhKhm3qDn(ul9uLJUM2, AAWjF6fH((float[]) arrayList7.get(i)));
        }
        H2ruV h2ruV4 = UhKhm3qDn;
        if (arrayList8 == null || (fArr4 = (float[]) arrayList8.get(i)) == null) {
            c = 2;
            f2 = 1.0f;
            if (h2ruV == null) {
                Analytics_hLre3N.wZgCypW("Required value was null.");
                return 0;
            }
            h2ruV2 = h2ruV;
        } else {
            if (ca20GQFeq != null) {
                H2ruV[] h2ruVArr = (H2ruV[]) ((xTCUf4aI) ca20GQFeq.UgSSdblux).getValue();
                f2 = 1.0f;
                c = 2;
                UgSSdblux = Ca20GQFeq.pCMOplmOO(h2ruVArr[i2], h2ruVArr[1], h2ruVArr[2], fArr4).l844Z(ca20GQFeq.whjgU).UgSSdblux();
            } else {
                f2 = 1.0f;
                H2ruV AAWjF6fH = AAWjF6fH(fArr4);
                ul9uLJUM2.getClass();
                int i4 = i2;
                c = 2;
                UgSSdblux = Timeline_t78RT.QVd7WzeM(1, ul9uLJUM2).whjgU(Timeline_t78RT.QVd7WzeM(2, ul9uLJUM2)).l844Z(AAWjF6fH.f6rOkeW).ul9uLJUM(Timeline_t78RT.QVd7WzeM(2, ul9uLJUM2).whjgU(Timeline_t78RT.QVd7WzeM(i4, ul9uLJUM2)).l844Z(AAWjF6fH.whjgU)).ul9uLJUM(Timeline_t78RT.QVd7WzeM(i4, ul9uLJUM2).whjgU(Timeline_t78RT.QVd7WzeM(1, ul9uLJUM2)).l844Z(AAWjF6fH.ezDzCv6)).l844Z(1.0f / Timeline_t78RT.VqSO4Lt(ul9uLJUM2)).UgSSdblux();
            }
            h2ruV2 = UgSSdblux;
        }
        if (fArr6 != null) {
            h2ruV3 = (ca20GQFeq != null ? Ca20GQFeq.pCMOplmOO((H2ruV) ca20GQFeq.ezDzCv6, (H2ruV) ca20GQFeq.ul9uLJUM, (H2ruV) ca20GQFeq.l844Z, fArr6) : Timeline_t78RT.qLct9R1Ik(ul9uLJUM2, AAWjF6fH(fArr6))).UgSSdblux();
        } else {
            h2ruV3 = null;
        }
        float UI_f7 = fArr6 != null ? fArr6[3] : f2;
        float f8 = TimelineKeyframeEngine.ezDzCv6;
        float Ads_f9 = UI_f7 * (VqSO4Lt < TimelineKeyframeEngine.ezDzCv6 ? -1.0f : f2);
        if (fArr2 != null) {
            f3 = yzFyT != null ? yzFyT.f6rOkeW(fArr2[0], fArr2[1]) : fArr2[0];
        } else {
            f3 = 0.0f;
        }
        if (fArr2 != null) {
            f4 = yzFyT != null ? yzFyT.whjgU(fArr2[0], fArr2[1]) : fArr2[1];
        } else {
            f4 = 0.0f;
        }
        float f10 = fArr5 != null ? fArr5[0] : f2;
        float f11 = fArr5 != null ? fArr5[1] : f2;
        float f12 = fArr5 != null ? fArr5[c] : f2;
        float f13 = (fArr5 == null || fArr5.length <= 3) ? f2 : fArr5[3];
        if (fArr3 != null) {
            f5 = yzFyT2 != null ? yzFyT2.f6rOkeW(fArr3[0], fArr3[1]) : fArr3[0];
        } else {
            f5 = 0.0f;
        }
        if (fArr3 != null) {
            f8 = yzFyT2 != null ? yzFyT2.whjgU(fArr3[0], fArr3[1]) : fArr3[1];
        }
        float f14 = f8;
        Lkzhp UgSSdblux2 = UgSSdblux(lkzhpArr, iArr2, gs0LuPN, arrayList9, arrayList10, i);
        QzRysbhjI qzRysbhjI = (QzRysbhjI) eyVXRY.ADIKda;
        arrayList6.add(new bLo1z0(h2ruV4, h2ruV2, h2ruV3, Ads_f9, f3, f4, f10, f11, f12, f13, f5, f14, UgSSdblux2, qzRysbhjI != null ? new wwyyjYs(qzRysbhjI, i) : null));
        rQxAQQ.f6rOkeW(arrayList6.size(), rqxaqq.ezDzCv6, "vertices");
        if (iArr != null) {
            iArr[i] = arrayList6.size() - 1;
        }
        return arrayList6.size() - 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW("Truncated binary");
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02b4 A[LOOP:4: B:50:0x02ab->B:52:0x02b4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02c6 A[EDGE_INSN: B:53:0x02c6->B:54:0x02c6 BREAK  A[LOOP:4: B:50:0x02ab->B:52:0x02b4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0397 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void QVd7WzeM(byte[] bArr, PoseTrack_pMMw90wy pmmw90wy, rQxAQQ rqxaqq, dLG4I dlg4i, OeH2scV0n oeH2scV0n) {
        int i;
        DataModel_xFIPftT xfipftt;
        ArrayList arrayList;
        String str;
        int i2;
        int i3;
        bLo1z0 blo1z0;
        Gs0LuPN gs0LuPN;
        int i4;
        owCtUf owctuf;
        ArrayList arrayList2;
        Iterator it;
        vga4y9f vga4y9fVar;
        PoseTrack_pMMw90wy pmmw90wy2 = pmmw90wy;
        oeH2scV0n.getClass();
        int i5 = 1;
        Iterator it2 = new yLL1s(0, 3, 1).iterator();
        long j = 0;
        while (true) {
            vga4y9f vga4y9fVar2 = (vga4y9f) it2;
            if (!vga4y9fVar2.QVd7WzeM) {
                int i6 = (int) j;
                rQxAQQ.f6rOkeW(i6, 8388608L, "JSON bytes");
                String j8bBm6Bc = T2AXuk0.j8bBm6Bc(bArr, 20, i6 + 20, true);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Object ul9uLJUM2 = new K6fzuJ(2, j8bBm6Bc, false).ul9uLJUM();
                if (!(ul9uLJUM2 instanceof Gs0LuPN)) {
                    throw new GWv0u("Value " + ul9uLJUM2 + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM2.getClass()).f6rOkeW() + " cannot be converted to JSONObject", 6);
                }
                linkedHashMap.putAll(((Gs0LuPN) ul9uLJUM2).f6rOkeW);
                Map map = pmmw90wy2.ezDzCv6;
                owCtUf owctuf2 = new owCtUf();
                owCtUf owctuf3 = new owCtUf();
                owCtUf owctuf4 = new owCtUf();
                ArrayList arrayList3 = new ArrayList();
                DataModel_xFIPftT xfipftt2 = new DataModel_xFIPftT();
                oc864eBag oc864ebag = pmmw90wy2.f6rOkeW;
                List list = oc864ebag.ezDzCv6;
                int[] iArr = oc864ebag.whjgU;
                ArrayList arrayList4 = oc864ebag.f6rOkeW;
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    WZGFILxZ1 wZGFILxZ1 = (WZGFILxZ1) it3.next();
                    oeH2scV0n.f6rOkeW();
                    int i7 = wZGFILxZ1.f6rOkeW;
                    String str2 = wZGFILxZ1.ezDzCv6;
                    int Ads_i8 = i5;
                    int UI_i9 = wZGFILxZ1.whjgU + i7;
                    oc864eBag oc864ebag2 = oc864ebag;
                    Iterator it4 = it3;
                    int i10 = Integer.MAX_VALUE;
                    int i11 = -1;
                    while (i7 < UI_i9) {
                        int i12 = i7;
                        i10 = Math.min(i10, iArr[i12]);
                        i11 = Math.max(i11, iArr[i12]);
                        i7 = i12 + 1;
                    }
                    int i13 = (i11 - i10) + 1;
                    Gs0LuPN gs0LuPN2 = new Gs0LuPN();
                    int i14 = i10;
                    int i15 = i11;
                    Timeline_vOY1MgJ.CaRhJh1(gs0LuPN2, i13, i14, i15, oeH2scV0n, oc864ebag2, owctuf3, xfipftt2, arrayList3, owctuf2, rqxaqq, "POSITION", 3, new kqX6QuKU(15));
                    Timeline_vOY1MgJ.CaRhJh1(gs0LuPN2, i13, i14, i15, oeH2scV0n, oc864ebag2, owctuf3, xfipftt2, arrayList3, owctuf2, rqxaqq, "NORMAL", 3, new kqX6QuKU(16));
                    Iterable yll1s = new yLL1s(i14, i11, Ads_i8);
                    if (!(yll1s instanceof Collection) || !((Collection) yll1s).isEmpty()) {
                        Iterator it5 = yll1s.iterator();
                        while (true) {
                            vga4y9f vga4y9fVar3 = (vga4y9f) it5;
                            Iterator it6 = it5;
                            if (!vga4y9fVar3.QVd7WzeM) {
                                break;
                            }
                            if (((bLo1z0) arrayList4.get(vga4y9fVar3.nextInt())).ezDzCv6 != null) {
                                Iterable yll1s2 = new yLL1s(i14, i11, 1);
                                if (!(yll1s2 instanceof Collection) || !((Collection) yll1s2).isEmpty()) {
                                    Iterator it7 = yll1s2.iterator();
                                    while (true) {
                                        vga4y9f vga4y9fVar4 = (vga4y9f) it7;
                                        Iterator it8 = it7;
                                        if (!vga4y9fVar4.QVd7WzeM) {
                                            break;
                                        }
                                        if (((bLo1z0) arrayList4.get(vga4y9fVar4.nextInt())).ezDzCv6 == null) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            return;
                                        }
                                        it7 = it8;
                                    }
                                }
                                i2 = i11;
                                Timeline_vOY1MgJ.CaRhJh1(gs0LuPN2, i13, i14, i2, oeH2scV0n, oc864ebag2, owctuf3, xfipftt2, arrayList3, owctuf2, rqxaqq, "TANGENT", 4, new kqX6QuKU(17));
                            } else {
                                it5 = it6;
                            }
                        }
                    }
                    i2 = i11;
                    ArrayList arrayList5 = pmmw90wy2.whjgU;
                    int size = arrayList5.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj = arrayList5.get(i16);
                        i16++;
                        kwxop kwxopVar = (kwxop) obj;
                        ArrayList arrayList6 = arrayList5;
                        String str3 = kwxopVar.f6rOkeW;
                        Map map2 = kwxopVar.l844Z;
                        if (EffectDef_kpF3wsvz.efpUr(str3, str2)) {
                            Collection values = map2.values();
                            if (!(values instanceof Collection) || !values.isEmpty()) {
                                Iterator it9 = values.iterator();
                                while (it9.hasNext()) {
                                    if (((tvAmOQAiJ) it9.next()).whjgU == 0) {
                                        i3 = i14;
                                        Timeline_vOY1MgJ.CaRhJh1(gs0LuPN2, i13, i3, i2, oeH2scV0n, oc864ebag2, owctuf3, xfipftt2, arrayList3, owctuf2, rqxaqq, "TEXCOORD_0", 2, new kqX6QuKU(18));
                                        break;
                                    }
                                }
                            }
                            i3 = i14;
                            Collection values2 = map2.values();
                            if (!(values2 instanceof Collection) || !values2.isEmpty()) {
                                Iterator it10 = values2.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        if (((tvAmOQAiJ) it10.next()).whjgU == 1) {
                                            Timeline_vOY1MgJ.CaRhJh1(gs0LuPN2, i13, i3, i2, oeH2scV0n, oc864ebag2, owctuf3, xfipftt2, arrayList3, owctuf2, rqxaqq, "TEXCOORD_1", 2, new kqX6QuKU(19));
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            int i17 = i3;
                            int i18 = i2;
                            Iterable yll1s3 = new yLL1s(i17, i18, 1);
                            if (!(yll1s3 instanceof Collection) || !((Collection) yll1s3).isEmpty()) {
                                Iterator it11 = yll1s3.iterator();
                                do {
                                    vga4y9f vga4y9fVar5 = (vga4y9f) it11;
                                    if (vga4y9fVar5.QVd7WzeM) {
                                        blo1z0 = (bLo1z0) arrayList4.get(vga4y9fVar5.nextInt());
                                        if (blo1z0.HFMOOd6dn != 1.0f || blo1z0.pCMOplmOO != 1.0f || blo1z0.ADIKda != 1.0f) {
                                            break;
                                        }
                                    }
                                } while (blo1z0.AAWjF6fH == 1.0f);
                                Timeline_vOY1MgJ.CaRhJh1(gs0LuPN2, i13, i17, i18, oeH2scV0n, oc864ebag2, owctuf3, xfipftt2, arrayList3, owctuf2, rqxaqq, "COLOR_0", 4, new kqX6QuKU(20));
                                gs0LuPN = gs0LuPN2;
                                i4 = i18;
                                owctuf = owctuf3;
                                int[] iArr2 = iArr;
                                yLL1s yll1s4 = new yLL1s(i17, i4, 1);
                                arrayList2 = new ArrayList(vughN.nRQYckxJL(yll1s4, 10));
                                it = yll1s4.iterator();
                                while (true) {
                                    vga4y9fVar = (vga4y9f) it;
                                    Iterator it12 = it;
                                    if (vga4y9fVar.QVd7WzeM) {
                                        break;
                                    }
                                    arrayList2.add(((bLo1z0) arrayList4.get(vga4y9fVar.nextInt())).f6rOkeW);
                                    it = it12;
                                }
                                x2H0KUDb1 EdgpIq = EffectDef_IbZHUkiv.EdgpIq(arrayList2);
                                Gs0LuPN ul9uLJUM3 = owctuf.ul9uLJUM(EffectDef_Vc02bE4.efpUr(gs0LuPN, "POSITION", null));
                                H2ruV h2ruV = EdgpIq.f6rOkeW;
                                owCtUf owctuf5 = owctuf;
                                ArrayList arrayList7 = arrayList4;
                                ul9uLJUM3.v1apS(new owCtUf(oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV.f6rOkeW), Float.valueOf(h2ruV.whjgU), Float.valueOf(h2ruV.ezDzCv6))), "min");
                                H2ruV h2ruV2 = EdgpIq.whjgU;
                                ul9uLJUM3.v1apS(new owCtUf(oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV2.f6rOkeW), Float.valueOf(h2ruV2.whjgU), Float.valueOf(h2ruV2.ezDzCv6))), "max");
                                owCtUf owctuf6 = owctuf2;
                                ArrayList arrayList8 = arrayList3;
                                DataModel_xFIPftT xfipftt3 = xfipftt2;
                                int QsFrG = Timeline_vOY1MgJ.QsFrG(owctuf5, xfipftt3, arrayList8, owctuf6, rqxaqq, "SCALAR", 5125, wZGFILxZ1.whjgU, 1, new fbbKrY6v(wZGFILxZ1, UI_i9, oeH2scV0n, oc864ebag2, i17));
                                xfipftt2 = xfipftt3;
                                arrayList3 = arrayList8;
                                Gs0LuPN gs0LuPN3 = new Gs0LuPN();
                                gs0LuPN3.v1apS(gs0LuPN, "attributes");
                                Integer valueOf = Integer.valueOf(QsFrG);
                                LinkedHashMap linkedHashMap2 = gs0LuPN3.f6rOkeW;
                                linkedHashMap2.put("indices", valueOf);
                                linkedHashMap2.put("mode", 4);
                                if (EffectDef_kpF3wsvz.efpUr(str2, "default")) {
                                    linkedHashMap2.put("material", Integer.valueOf(Integer.parseInt(FrFCZD.IlzY9q(str2, "g"))));
                                }
                                owctuf4.LyrUgTu(gs0LuPN3);
                                pmmw90wy2 = pmmw90wy;
                                owctuf2 = owctuf6;
                                owctuf3 = owctuf5;
                                iArr = iArr2;
                                arrayList4 = arrayList7;
                                it3 = it4;
                                i5 = 1;
                                oc864ebag = oc864ebag2;
                            }
                            i4 = i18;
                            gs0LuPN = gs0LuPN2;
                            owctuf = owctuf3;
                            int[] iArr22 = iArr;
                            yLL1s yll1s42 = new yLL1s(i17, i4, 1);
                            arrayList2 = new ArrayList(vughN.nRQYckxJL(yll1s42, 10));
                            it = yll1s42.iterator();
                            while (true) {
                                vga4y9fVar = (vga4y9f) it;
                                Iterator it122 = it;
                                if (vga4y9fVar.QVd7WzeM) {
                                }
                                arrayList2.add(((bLo1z0) arrayList4.get(vga4y9fVar.nextInt())).f6rOkeW);
                                it = it122;
                            }
                            x2H0KUDb1 EdgpIq2 = EffectDef_IbZHUkiv.EdgpIq(arrayList2);
                            Gs0LuPN ul9uLJUM32 = owctuf.ul9uLJUM(EffectDef_Vc02bE4.efpUr(gs0LuPN, "POSITION", null));
                            H2ruV h2ruV3 = EdgpIq2.f6rOkeW;
                            owCtUf owctuf52 = owctuf;
                            ArrayList arrayList72 = arrayList4;
                            ul9uLJUM32.v1apS(new owCtUf(oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV3.f6rOkeW), Float.valueOf(h2ruV3.whjgU), Float.valueOf(h2ruV3.ezDzCv6))), "min");
                            H2ruV h2ruV22 = EdgpIq2.whjgU;
                            ul9uLJUM32.v1apS(new owCtUf(oq9Xze3p.w1oFEcp8(Float.valueOf(h2ruV22.f6rOkeW), Float.valueOf(h2ruV22.whjgU), Float.valueOf(h2ruV22.ezDzCv6))), "max");
                            owCtUf owctuf62 = owctuf2;
                            ArrayList arrayList82 = arrayList3;
                            DataModel_xFIPftT xfipftt32 = xfipftt2;
                            int QsFrG2 = Timeline_vOY1MgJ.QsFrG(owctuf52, xfipftt32, arrayList82, owctuf62, rqxaqq, "SCALAR", 5125, wZGFILxZ1.whjgU, 1, new fbbKrY6v(wZGFILxZ1, UI_i9, oeH2scV0n, oc864ebag2, i17));
                            xfipftt2 = xfipftt32;
                            arrayList3 = arrayList82;
                            Gs0LuPN gs0LuPN32 = new Gs0LuPN();
                            gs0LuPN32.v1apS(gs0LuPN, "attributes");
                            Integer valueOf2 = Integer.valueOf(QsFrG2);
                            LinkedHashMap linkedHashMap22 = gs0LuPN32.f6rOkeW;
                            linkedHashMap22.put("indices", valueOf2);
                            linkedHashMap22.put("mode", 4);
                            if (EffectDef_kpF3wsvz.efpUr(str2, "default")) {
                            }
                            owctuf4.LyrUgTu(gs0LuPN32);
                            pmmw90wy2 = pmmw90wy;
                            owctuf2 = owctuf62;
                            owctuf3 = owctuf52;
                            iArr = iArr22;
                            arrayList4 = arrayList72;
                            it3 = it4;
                            i5 = 1;
                            oc864ebag = oc864ebag2;
                        } else {
                            arrayList5 = arrayList6;
                        }
                    }
                    MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                    return;
                }
                owCtUf owctuf7 = owctuf2;
                Gs0LuPN gs0LuPN4 = new Gs0LuPN();
                Gs0LuPN gs0LuPN5 = new Gs0LuPN();
                gs0LuPN5.v1apS("2.0", AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION);
                gs0LuPN5.v1apS("Keyflow static pose", "generator");
                gs0LuPN4.v1apS(gs0LuPN5, AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_ASSET);
                gs0LuPN4.f6rOkeW.put("scene", 0);
                owCtUf owctuf8 = new owCtUf();
                Gs0LuPN gs0LuPN6 = new Gs0LuPN();
                gs0LuPN6.v1apS(new owCtUf(Timeline_xc1.LjzdkTaiR(0)), "nodes");
                owctuf8.f6rOkeW.add(gs0LuPN6);
                gs0LuPN4.v1apS(owctuf8, "scenes");
                owCtUf owctuf9 = new owCtUf();
                Gs0LuPN gs0LuPN7 = new Gs0LuPN();
                gs0LuPN7.f6rOkeW.put("mesh", 0);
                owctuf9.f6rOkeW.add(gs0LuPN7);
                gs0LuPN4.v1apS(owctuf9, "nodes");
                owCtUf owctuf10 = new owCtUf();
                Gs0LuPN gs0LuPN8 = new Gs0LuPN();
                gs0LuPN8.v1apS(owctuf4, "primitives");
                owctuf10.f6rOkeW.add(gs0LuPN8);
                gs0LuPN4.v1apS(owctuf10, "meshes");
                gs0LuPN4.v1apS(owctuf7, "bufferViews");
                gs0LuPN4.v1apS(owctuf3, "accessors");
                for (String str4 : oq9Xze3p.w1oFEcp8("textures", "samplers", "extensionsUsed", "extensionsRequired")) {
                    Object obj2 = linkedHashMap.get(str4);
                    Object obj3 = obj2 instanceof owCtUf ? (owCtUf) obj2 : null;
                    if (obj3 != null) {
                        gs0LuPN4.v1apS(obj3, str4);
                    }
                }
                Object obj4 = linkedHashMap.get("materials");
                owCtUf owctuf11 = obj4 instanceof owCtUf ? (owCtUf) obj4 : null;
                if (owctuf11 != null) {
                    String owctuf12 = owctuf11.toString();
                    owCtUf owctuf13 = new owCtUf();
                    i = 0;
                    Object ul9uLJUM4 = new K6fzuJ(2, owctuf12, false).ul9uLJUM();
                    if (!(ul9uLJUM4 instanceof owCtUf)) {
                        throw new GWv0u("Value " + ul9uLJUM4 + " Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM4.getClass()).f6rOkeW() + " cannot be converted to JSONArray", 6);
                    }
                    ArrayList arrayList9 = ((owCtUf) ul9uLJUM4).f6rOkeW;
                    ArrayList arrayList10 = owctuf13.f6rOkeW;
                    arrayList10.addAll(arrayList9);
                    int size2 = arrayList10.size();
                    for (int i19 = 0; i19 < size2; i19++) {
                        Gs0LuPN AAWjF6fH = owctuf13.AAWjF6fH(i19);
                        if (AAWjF6fH != null) {
                            Timeline_vOY1MgJ.vm8bbaTX(AAWjF6fH);
                        }
                    }
                    gs0LuPN4.v1apS(owctuf13, "materials");
                } else {
                    i = 0;
                }
                if (map.isEmpty()) {
                    xfipftt = xfipftt2;
                    arrayList = arrayList3;
                } else {
                    owCtUf owctuf14 = new owCtUf();
                    int size3 = map.size();
                    int i20 = i;
                    while (i20 < size3) {
                        oeH2scV0n.f6rOkeW();
                        byte[] bArr2 = (byte[]) P70L5.EdgpIq("image_" + i20, map);
                        owCtUf owctuf15 = owctuf7;
                        DataModel_xFIPftT xfipftt4 = xfipftt2;
                        ArrayList arrayList11 = arrayList3;
                        int rinpGNjq6 = Timeline_vOY1MgJ.rinpGNjq6(xfipftt4, arrayList11, owctuf15, rqxaqq, bArr2.length, new knpFlr2(23, bArr2));
                        Gs0LuPN gs0LuPN9 = new Gs0LuPN();
                        gs0LuPN9.f6rOkeW.put("bufferView", Integer.valueOf(rinpGNjq6));
                        String BeCsUfuE = EffectDef_VVuLd.BeCsUfuE(bArr2);
                        int hashCode = BeCsUfuE.hashCode();
                        if (hashCode != 105441) {
                            if (hashCode != 111145) {
                                if (hashCode == 3645340 && BeCsUfuE.equals("webp")) {
                                    str = "image/webp";
                                    gs0LuPN9.v1apS(str, "mimeType");
                                    owctuf14.LyrUgTu(gs0LuPN9);
                                    i20++;
                                    arrayList3 = arrayList11;
                                    xfipftt2 = xfipftt4;
                                    owctuf7 = owctuf15;
                                }
                                EffectDef_mkhcLAB.Je7HgT("image encoding");
                                throw null;
                            }
                            if (!BeCsUfuE.equals("png")) {
                                EffectDef_mkhcLAB.Je7HgT("image encoding");
                                throw null;
                            }
                            str = "image/png";
                            gs0LuPN9.v1apS(str, "mimeType");
                            owctuf14.LyrUgTu(gs0LuPN9);
                            i20++;
                            arrayList3 = arrayList11;
                            xfipftt2 = xfipftt4;
                            owctuf7 = owctuf15;
                        } else {
                            if (!BeCsUfuE.equals("jpg")) {
                                EffectDef_mkhcLAB.Je7HgT("image encoding");
                                throw null;
                            }
                            str = "image/jpeg";
                            gs0LuPN9.v1apS(str, "mimeType");
                            owctuf14.LyrUgTu(gs0LuPN9);
                            i20++;
                            arrayList3 = arrayList11;
                            xfipftt2 = xfipftt4;
                            owctuf7 = owctuf15;
                        }
                    }
                    xfipftt = xfipftt2;
                    arrayList = arrayList3;
                    gs0LuPN4.v1apS(owctuf14, "images");
                }
                owCtUf owctuf16 = new owCtUf();
                Gs0LuPN gs0LuPN10 = new Gs0LuPN();
                gs0LuPN10.f6rOkeW.put("byteLength", Integer.valueOf(xfipftt.ADIKda));
                owctuf16.f6rOkeW.add(gs0LuPN10);
                gs0LuPN4.v1apS(owctuf16, "buffers");
                int DataModel_i21 = ((xfipftt.ADIKda + 3) / 4) * 4;
                byte[] IexGxNR = T2AXuk0.IexGxNR(gs0LuPN4.toString());
                rQxAQQ.f6rOkeW(IexGxNR.length, 8388608L, "JSON bytes");
                int length = ((IexGxNR.length + 3) / 4) * 4;
                long j2 = length + 28 + DataModel_i21;
                rQxAQQ.f6rOkeW(j2, rqxaqq.l844Z, "baked GLB bytes");
                eKLJJt ekljjt = new eKLJJt(dlg4i);
                ekljjt.ul9uLJUM(1179937895);
                ekljjt.ul9uLJUM(2);
                ekljjt.ul9uLJUM((int) j2);
                ekljjt.ul9uLJUM(length);
                ekljjt.ul9uLJUM(1313821514);
                ekljjt.f6rOkeW(IexGxNR);
                int length2 = length - IexGxNR.length;
                byte[] bArr3 = new byte[length2];
                for (int i22 = i; i22 < length2; i22++) {
                    bArr3[i22] = 32;
                }
                ekljjt.f6rOkeW(bArr3);
                ekljjt.ul9uLJUM(DataModel_i21);
                ekljjt.ul9uLJUM(5130562);
                int size4 = arrayList.size();
                while (i < size4) {
                    Object obj5 = arrayList.get(i);
                    i++;
                    oeH2scV0n.f6rOkeW();
                    ((dLG4I) obj5).invoke(ekljjt);
                }
                ekljjt.f6rOkeW(new byte[DataModel_i21 - xfipftt.ADIKda]);
                ekljjt.ezDzCv6();
                return;
            }
            int nextInt = vga4y9fVar2.nextInt();
            int i23 = 12 + nextInt;
            if (i23 < 0 || i23 >= bArr.length) {
                break;
            } else {
                j |= (bArr[i23] & 255) << (nextInt * 8);
            }
        }
    }

    public static final Lkzhp UgSSdblux(Lkzhp[] lkzhpArr, int[] iArr, Gs0LuPN gs0LuPN, ArrayList arrayList, ArrayList arrayList2, int i) {
        Lkzhp lkzhp;
        Lkzhp lkzhp2;
        float f;
        Object obj;
        int i2;
        Lkzhp lkzhp3;
        if (lkzhpArr != null && (lkzhp3 = lkzhpArr[i]) != null) {
            return lkzhp3;
        }
        Lkzhp lkzhp4 = null;
        if (iArr == null) {
            lkzhp2 = null;
            lkzhp = null;
        } else {
            boolean containsKey = gs0LuPN.f6rOkeW.containsKey("skin");
            int i3 = 0;
            float f2 = TimelineKeyframeEngine.ezDzCv6;
            if (containsKey) {
                float f3 = 1.0E-12f;
                float f4 = Float.MAX_VALUE;
                if (arrayList.size() == 1) {
                    float[] fArr = (float[]) ((List) arrayList.get(0)).get(i);
                    float[] fArr2 = (float[]) ((List) arrayList2.get(0)).get(i);
                    float f5 = 0.0f;
                    for (int i4 = 0; i4 < 4; i4++) {
                        int length = iArr.length;
                        int i5 = (int) fArr[i4];
                        if (i5 < 0 || i5 >= length) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return null;
                        }
                        if (Math.abs(fArr2[i4]) <= Float.MAX_VALUE) {
                            float f6 = fArr2[i4];
                            if (f6 >= TimelineKeyframeEngine.ezDzCv6) {
                                f5 += f6;
                            }
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    if (f5 <= 1.0E-12f || Math.abs(f5) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    float[] fArr3 = new float[4];
                    for (int i6 = 0; i6 < 4; i6++) {
                        fArr3[i6] = iArr[(int) fArr[i6]];
                    }
                    float[] fArr4 = new float[4];
                    while (i3 < 4) {
                        fArr4[i3] = fArr2[i3] / f5;
                        i3++;
                    }
                    lkzhp2 = new Lkzhp(fArr3, fArr4);
                } else {
                    int[] iArr2 = new int[8];
                    for (int i7 = 0; i7 < 8; i7++) {
                        iArr2[i7] = -1;
                    }
                    float[] fArr5 = new float[8];
                    int size = arrayList.size();
                    int Ads_i8 = 0;
                    int UI_i9 = 0;
                    while (Ads_i8 < size) {
                        Lkzhp lkzhp5 = lkzhp4;
                        int i10 = i3;
                        while (i10 < 4) {
                            float UI_f7 = f2;
                            int i11 = (int) ((float[]) ((List) arrayList.get(Ads_i8)).get(i))[i10];
                            if (i11 >= 0) {
                                float f8 = f3;
                                if (i11 < iArr.length) {
                                    float Ads_f9 = ((float[]) ((List) arrayList2.get(Ads_i8)).get(i))[i10];
                                    if (Math.abs(Ads_f9) > f4 || Ads_f9 < UI_f7) {
                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                        return lkzhp5;
                                    }
                                    if (Ads_f9 == UI_f7) {
                                        f = f4;
                                    } else {
                                        Iterator it = EffectDef_p54LN8d.rinpGNjq6(i3, UI_i9).iterator();
                                        f = f4;
                                        while (true) {
                                            vga4y9f vga4y9fVar = (vga4y9f) it;
                                            if (!vga4y9fVar.QVd7WzeM) {
                                                obj = lkzhp5;
                                                break;
                                            }
                                            obj = vga4y9fVar.next();
                                            if (iArr2[((Number) obj).intValue()] == i11) {
                                                break;
                                            }
                                        }
                                        Integer num = (Integer) obj;
                                        if (num != null) {
                                            int i12 = UI_i9;
                                            UI_i9 = num.intValue();
                                            i2 = i12;
                                        } else {
                                            i2 = UI_i9 + 1;
                                        }
                                        iArr2[UI_i9] = i11;
                                        fArr5[UI_i9] = fArr5[UI_i9] + Ads_f9;
                                        UI_i9 = i2;
                                    }
                                    i10++;
                                    f2 = UI_f7;
                                    f3 = f8;
                                    f4 = f;
                                    i3 = 0;
                                }
                            }
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return lkzhp5;
                        }
                        Ads_i8++;
                        lkzhp4 = lkzhp5;
                        i3 = 0;
                    }
                    lkzhp = lkzhp4;
                    float f10 = f2;
                    float f11 = f3;
                    float f12 = f4;
                    int i13 = 0;
                    while (i13 < UI_i9) {
                        int i14 = i13 + 1;
                        for (int i15 = i14; i15 < UI_i9; i15++) {
                            float f13 = fArr5[i15];
                            float f14 = fArr5[i13];
                            if (f13 > f14) {
                                fArr5[i13] = f13;
                                fArr5[i15] = f14;
                                int i16 = iArr2[i13];
                                iArr2[i13] = iArr2[i15];
                                iArr2[i15] = i16;
                            }
                        }
                        i13 = i14;
                    }
                    Iterator it2 = EffectDef_p54LN8d.rinpGNjq6(0, Math.min(UI_i9, 4)).iterator();
                    double d = 0.0d;
                    while (true) {
                        if (!((vga4y9f) it2).QVd7WzeM) {
                            break;
                        }
                        d += fArr5[r4.nextInt()];
                    }
                    float f15 = (float) d;
                    if (f15 <= f11 || Math.abs(f15) > f12) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return lkzhp;
                    }
                    float[] fArr6 = new float[4];
                    int i17 = 0;
                    while (i17 < 4) {
                        fArr6[i17] = i17 < UI_i9 ? iArr[iArr2[i17]] : f10;
                        i17++;
                    }
                    float[] fArr7 = new float[4];
                    int i18 = 0;
                    while (i18 < 4) {
                        fArr7[i18] = i18 < UI_i9 ? fArr5[i18] / f15 : f10;
                        i18++;
                    }
                    lkzhp2 = new Lkzhp(fArr6, fArr7);
                }
            } else {
                lkzhp2 = new Lkzhp(new float[]{iArr[0], TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6}, new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6});
            }
            lkzhp = null;
        }
        if (lkzhp2 == null) {
            return lkzhp;
        }
        lkzhpArr.getClass();
        lkzhpArr[i] = lkzhp2;
        return lkzhp2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:390:0x0e20, code lost:
    
        if (defpackage.Timeline_t78RT.VqSO4Lt(ul9uLJUM(r5, r8, r14, r1, r3)) < defpackage.TimelineKeyframeEngine.ezDzCv6) goto L573;
     */
    /* JADX WARN: Code restructure failed: missing block: B:645:0x030d, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x090f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x09cf  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x09f0  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x09fd  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0a2e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0c4a A[LOOP:13: B:282:0x0c1b->B:292:0x0c4a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0c51 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x1024 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0a41  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0a00  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x09f3  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x09ec  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0755  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ezDzCv6(OeH2scV0n oeH2scV0n, owCtUf owctuf, DataModel_yluye yluyeVar, Net_bTOPMZH btopmzh, owCtUf owctuf2, Graphics_YAHK1u yAHK1u, boolean Ads_z, DataModel_fWKegs fwkegs, rQxAQQ rqxaqq, Set set, boolean z2, boolean z3, ArrayList arrayList, Map map, lPmhInb lpmhinb, ArrayList arrayList2, float[] fArr, ArrayList arrayList3, int i) {
        Object obj;
        ArrayList arrayList4;
        Gs0LuPN gs0LuPN;
        ArrayList arrayList5;
        Gs0LuPN gs0LuPN2;
        ArrayList arrayList6;
        ArrayList arrayList7;
        owCtUf owctuf3;
        Gs0LuPN gs0LuPN3;
        ArrayList arrayList8;
        QzRysbhjI qzRysbhjI;
        ArrayList arrayList9;
        ArrayList arrayList10;
        Net_bTOPMZH btopmzh2;
        Gs0LuPN gs0LuPN4;
        owCtUf owctuf4;
        ArrayList arrayList11;
        float[] fArr2;
        byte Ads_b;
        Gs0LuPN gs0LuPN5;
        int i2;
        Gs0LuPN gs0LuPN6;
        LinkedHashMap linkedHashMap;
        Object obj2;
        String pCMOplmOO;
        DataModel_EyVXRY eyVXRY;
        ArrayList arrayList12;
        kwxop kwxopVar;
        ArrayList arrayList13;
        ArrayList arrayList14;
        kwxop kwxopVar2;
        ArrayList arrayList15;
        YzFyT yzFyT;
        YzFyT yzFyT2;
        ArrayList arrayList16;
        ArrayList arrayList17;
        ArrayList arrayList18;
        char c;
        boolean Ads_z4;
        int[] iArr;
        int i3;
        int[] iArr2;
        owCtUf owctuf5;
        int i4;
        lPmhInb lpmhinb2;
        String str;
        Gs0LuPN gs0LuPN7;
        Integer num;
        Object obj3;
        int i5;
        int i6;
        Ca20GQFeq ca20GQFeq;
        Lkzhp[] lkzhpArr;
        ArrayList arrayList19;
        int i7;
        H2ruV h2ruV;
        char c2;
        float f;
        ArrayList arrayList20;
        int[] iArr3;
        ArrayList arrayList21;
        boolean z5;
        int Ads_i8;
        boolean z6;
        rQxAQQ rqxaqq2;
        ArrayList arrayList22;
        int[] iArr4;
        H2ruV h2ruV2;
        int UI_i9;
        ArrayList arrayList23;
        ArrayList arrayList24;
        Gs0LuPN gs0LuPN8;
        ArrayList arrayList25;
        int i10;
        int i11;
        float f2;
        ArrayList arrayList26;
        ArrayList arrayList27;
        DataModel_EyVXRY eyVXRY2;
        ArrayList arrayList28;
        YzFyT yzFyT3;
        YzFyT yzFyT4;
        boolean z7;
        ArrayList arrayList29;
        Ca20GQFeq ca20GQFeq2;
        ArrayList arrayList30;
        boolean z8;
        int l844Z;
        long j;
        YzFyT yzFyT5;
        Object obj4;
        Gs0LuPN gs0LuPN9;
        QzRysbhjI qzRysbhjI2;
        ArrayList arrayList31;
        float[] fArr3;
        Gs0LuPN gs0LuPN10;
        float f3;
        float f4;
        float f5;
        int i12;
        Gs0LuPN gs0LuPN11;
        int i13;
        Gs0LuPN wZgCypW;
        Map map2;
        ArrayList arrayList32;
        ArrayList arrayList33;
        Graphics_YAHK1u yAHK1u2 = yAHK1u;
        DataModel_fWKegs fwkegs2 = fwkegs;
        Set set2 = set;
        int i14 = i;
        HashMap hashMap = (HashMap) btopmzh.wZgCypW;
        Integer num2 = 4;
        oeH2scV0n.f6rOkeW();
        Gs0LuPN ul9uLJUM2 = owctuf.ul9uLJUM(i14);
        float[] fArr4 = yluyeVar == null ? (float[]) P70L5.EdgpIq(Integer.valueOf(i14), hashMap) : new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f};
        String str2 = "componentType";
        int i15 = 3;
        if (yluyeVar == null) {
            Gs0LuPN ul9uLJUM3 = ((owCtUf) btopmzh.yzolvGg).ul9uLJUM(i14);
            if (ul9uLJUM3.f6rOkeW.containsKey("skin")) {
                owCtUf l844Z2 = ((Gs0LuPN) btopmzh.ADIKda).l844Z("skins");
                int efpUr = EffectDef_Vc02bE4.efpUr(ul9uLJUM3, "skin", null);
                if (efpUr < 0 || efpUr >= l844Z2.f6rOkeW.size()) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return;
                }
                Gs0LuPN ul9uLJUM4 = l844Z2.ul9uLJUM(efpUr);
                owCtUf l844Z3 = ul9uLJUM4.l844Z("joints");
                ArrayList arrayList34 = l844Z3.f6rOkeW;
                obj = "skin";
                int size = arrayList34.size();
                if (1 > size || size >= 4097) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return;
                }
                if (ul9uLJUM4.f6rOkeW.containsKey("inverseBindMatrices")) {
                    int efpUr2 = EffectDef_Vc02bE4.efpUr(ul9uLJUM4, "inverseBindMatrices", null);
                    if (EffectDef_Vc02bE4.efpUr(((Graphics_YAHK1u) btopmzh.AAWjF6fH).VqSO4Lt(efpUr2), "componentType", null) != 5126) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return;
                    }
                    arrayList32 = Graphics_YAHK1u.LjzdkTaiR((Graphics_YAHK1u) btopmzh.AAWjF6fH, efpUr2, "MAT4", 16, 24);
                    if (arrayList32.size() < arrayList34.size()) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return;
                    }
                } else {
                    int size2 = arrayList34.size();
                    arrayList32 = new ArrayList(size2);
                    for (int i16 = 0; i16 < size2; i16++) {
                        arrayList32.add(new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f});
                    }
                }
                yLL1s rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, arrayList34.size());
                arrayList33 = new ArrayList(vughN.nRQYckxJL(rinpGNjq6, 10));
                Iterator it = rinpGNjq6.iterator();
                while (true) {
                    vga4y9f vga4y9fVar = (vga4y9f) it;
                    if (!vga4y9fVar.QVd7WzeM) {
                        break;
                    }
                    int nextInt = vga4y9fVar.nextInt();
                    float[] fArr5 = (float[]) hashMap.get(Integer.valueOf(l844Z3.ezDzCv6(nextInt)));
                    if (fArr5 == null) {
                        Analytics_xd5R7wH.UgSSdblux("Joint outside selected scene");
                        return;
                    }
                    float[] fArr6 = (float[]) arrayList32.get(nextInt);
                    if (fArr6[3] != TimelineKeyframeEngine.ezDzCv6 || fArr6[7] != TimelineKeyframeEngine.ezDzCv6 || fArr6[11] != TimelineKeyframeEngine.ezDzCv6 || fArr6[15] != 1.0f) {
                        break;
                    } else {
                        arrayList33.add(DepthMeshTextureRenderer.BeCsUfuE(fArr5, fArr6));
                    }
                }
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return;
            }
            obj = "skin";
            arrayList33 = null;
            arrayList4 = arrayList33;
        } else {
            obj = "skin";
            arrayList4 = null;
        }
        int[] iArr5 = (yluyeVar == null || (map2 = (Map) yluyeVar.AAWjF6fH) == null) ? null : (int[]) map2.get(Integer.valueOf(i14));
        if (ul9uLJUM2.f6rOkeW.containsKey("mesh")) {
            int efpUr3 = EffectDef_Vc02bE4.efpUr(ul9uLJUM2, "mesh", null);
            if (efpUr3 < 0 || efpUr3 >= owctuf2.f6rOkeW.size()) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return;
            }
            Gs0LuPN ul9uLJUM5 = owctuf2.ul9uLJUM(efpUr3);
            owCtUf l844Z4 = ul9uLJUM5.l844Z("primitives");
            int size3 = l844Z4.f6rOkeW.size();
            int i17 = 0;
            loop0: while (i17 < size3) {
                Gs0LuPN ul9uLJUM6 = l844Z4.ul9uLJUM(i17);
                if (EffectDef_Vc02bE4.efpUr(ul9uLJUM6, "mode", num2) != 4) {
                    EffectDef_mkhcLAB.Je7HgT("primitive mode " + EffectDef_Vc02bE4.efpUr(ul9uLJUM6, "mode", num2) + " (TRIANGLES required)");
                    throw null;
                }
                Gs0LuPN UgSSdblux = ul9uLJUM6.UgSSdblux("attributes");
                LinkedHashMap linkedHashMap2 = UgSSdblux.f6rOkeW;
                owCtUf owctuf6 = l844Z4;
                if (linkedHashMap2.containsKey("POSITION") || (wZgCypW = ul9uLJUM6.wZgCypW("extensions")) == null) {
                    gs0LuPN = ul9uLJUM6;
                } else {
                    gs0LuPN = ul9uLJUM6;
                    if (wZgCypW.f6rOkeW.containsKey("KHR_draco_mesh_compression")) {
                        throw new ryLm9ErVE(ODAl9zR2E.ETXmI, null, new VF0DVqz("KHR_draco_mesh_compression without uncompressed fallback", null, null), 2);
                    }
                }
                Iterator AAWjF6fH = UgSSdblux.AAWjF6fH();
                while (AAWjF6fH.hasNext()) {
                    String str3 = (String) AAWjF6fH.next();
                    Iterator it2 = AAWjF6fH;
                    if (!T2AXuk0.w1oFEcp8(str3, "_") && !ul9uLJUM.ul9uLJUM(str3) && !oq9Xze3p.w1oFEcp8("POSITION", "NORMAL", "TANGENT", "TEXCOORD_0", "TEXCOORD_1", "COLOR_0", "JOINTS_0", "WEIGHTS_0", "JOINTS_1", "WEIGHTS_1").contains(str3)) {
                        EffectDef_mkhcLAB.Je7HgT("attribute ".concat(EffectDef_mkhcLAB.VIhQS3(str3)));
                        throw null;
                    }
                    AAWjF6fH = it2;
                }
                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                if (EffectDef_Vc02bE4.efpUr(yAHK1u2.VqSO4Lt(EffectDef_Vc02bE4.efpUr(UgSSdblux, "POSITION", null)), str2, null) != 5126) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return;
                }
                Gs0LuPN gs0LuPN12 = UgSSdblux;
                ArrayList LjzdkTaiR = Graphics_YAHK1u.LjzdkTaiR(yAHK1u2, EffectDef_Vc02bE4.efpUr(UgSSdblux, "POSITION", null), "VEC3", i15, 24);
                Gs0LuPN gs0LuPN13 = ul9uLJUM2;
                ArrayList arrayList35 = arrayList4;
                Integer num3 = num2;
                Object obj5 = obj;
                String str4 = str2;
                int i18 = size3;
                Gs0LuPN gs0LuPN14 = gs0LuPN;
                int i19 = i17;
                ArrayList l844Z5 = l844Z(gs0LuPN12, yAHK1u2, LjzdkTaiR, "NORMAL", "VEC3", 3);
                ArrayList l844Z6 = l844Z(gs0LuPN12, yAHK1u, LjzdkTaiR, "TANGENT", "VEC4", 4);
                owCtUf LyrUgTu = gs0LuPN14.LyrUgTu("targets");
                if (!Ads_z || LyrUgTu == null) {
                    arrayList5 = l844Z5;
                    gs0LuPN2 = ul9uLJUM5;
                    arrayList6 = LjzdkTaiR;
                    arrayList7 = l844Z6;
                } else {
                    arrayList6 = LjzdkTaiR;
                    Iterable rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu.f6rOkeW.size());
                    if ((rinpGNjq62 instanceof Collection) && ((Collection) rinpGNjq62).isEmpty()) {
                        i13 = 0;
                    } else {
                        Iterator it3 = rinpGNjq62.iterator();
                        int i20 = 0;
                        while (true) {
                            vga4y9f vga4y9fVar2 = (vga4y9f) it3;
                            int DataModel_i21 = i20;
                            if (!vga4y9fVar2.QVd7WzeM) {
                                i13 = DataModel_i21;
                                break;
                            }
                            int nextInt2 = vga4y9fVar2.nextInt();
                            if (i14 < 0 || i14 >= 4096 || nextInt2 < 0 || nextInt2 >= 64) {
                                break loop0;
                            }
                            if (set2.contains(i14 + ":" + nextInt2)) {
                                i20 = DataModel_i21 + 1;
                                if (i20 < 0) {
                                    oq9Xze3p.VIhQS3();
                                    throw null;
                                }
                            } else {
                                i20 = DataModel_i21;
                            }
                        }
                    }
                    arrayList5 = l844Z5;
                    gs0LuPN2 = ul9uLJUM5;
                    fwkegs2.ADIKda = (i13 * arrayList6.size() * 36) + fwkegs2.ADIKda;
                    arrayList7 = l844Z6;
                    long min = Math.min(rqxaqq.HFMOOd6dn / 4, 67108864L);
                    long j2 = fwkegs2.ADIKda;
                    if (j2 > min) {
                        throw new Uq4yXV(new VJErO4(e1tzrtY.AAWjF6fH, "morph CPU bytes", j2, min));
                    }
                }
                DataModel_EyVXRY eyVXRY3 = new DataModel_EyVXRY();
                String str5 = "NORMAL";
                String str6 = "TANGENT";
                if (Ads_z) {
                    int size4 = arrayList6.size();
                    owCtUf LyrUgTu2 = gs0LuPN14.LyrUgTu("targets");
                    if (LyrUgTu2 != null) {
                        ArrayList arrayList36 = LyrUgTu2.f6rOkeW;
                        int size5 = arrayList36.size();
                        arrayList8 = arrayList5;
                        if (1 > size5 || size5 >= 65) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return;
                        }
                        yLL1s rinpGNjq63 = EffectDef_p54LN8d.rinpGNjq6(0, arrayList36.size());
                        ArrayList arrayList37 = new ArrayList();
                        Iterator it4 = rinpGNjq63.iterator();
                        while (true) {
                            vga4y9f vga4y9fVar3 = (vga4y9f) it4;
                            gs0LuPN3 = gs0LuPN14;
                            if (vga4y9fVar3.QVd7WzeM) {
                                Object next = vga4y9fVar3.next();
                                int intValue = ((Number) next).intValue();
                                if (i14 < 0) {
                                    break loop0;
                                }
                                owCtUf owctuf7 = LyrUgTu;
                                if (i14 >= 4096 || intValue < 0 || intValue >= 64) {
                                    break loop0;
                                }
                                if (set2.contains(i14 + ":" + intValue)) {
                                    arrayList37.add(next);
                                }
                                gs0LuPN14 = gs0LuPN3;
                                LyrUgTu = owctuf7;
                            } else {
                                owctuf3 = LyrUgTu;
                                if (!arrayList37.isEmpty()) {
                                    ArrayList arrayList38 = new ArrayList(vughN.nRQYckxJL(arrayList37, 10));
                                    int size6 = arrayList37.size();
                                    int i22 = 0;
                                    while (i22 < size6) {
                                        Object obj6 = arrayList37.get(i22);
                                        i22++;
                                        int i23 = size6;
                                        int intValue2 = ((Number) obj6).intValue();
                                        if (i14 < 0 || i14 >= 4096 || intValue2 < 0 || intValue2 >= 64) {
                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            return;
                                        }
                                        arrayList38.add(i14 + ":" + intValue2);
                                        size6 = i23;
                                    }
                                    ArrayList arrayList39 = new ArrayList(vughN.nRQYckxJL(arrayList37, 10));
                                    int size7 = arrayList37.size();
                                    int i24 = 0;
                                    while (i24 < size7) {
                                        Object obj7 = arrayList37.get(i24);
                                        i24++;
                                        int intValue3 = ((Number) obj7).intValue();
                                        oeH2scV0n.f6rOkeW();
                                        Gs0LuPN ul9uLJUM7 = LyrUgTu2.ul9uLJUM(intValue3);
                                        Iterator it5 = PXGrCl.nxY6Wnl(ul9uLJUM7.AAWjF6fH()).iterator();
                                        while (it5.hasNext()) {
                                            owCtUf owctuf8 = LyrUgTu2;
                                            int i25 = size7;
                                            if (!oq9Xze3p.w1oFEcp8("POSITION", "NORMAL", "TANGENT").contains((String) it5.next())) {
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                return;
                                            } else {
                                                LyrUgTu2 = owctuf8;
                                                size7 = i25;
                                            }
                                        }
                                        owCtUf owctuf9 = LyrUgTu2;
                                        int i26 = size7;
                                        float[] fArr7 = new float[size4 * 9];
                                        Iterator it6 = oq9Xze3p.w1oFEcp8("POSITION", "NORMAL", "TANGENT").iterator();
                                        int i27 = 0;
                                        while (it6.hasNext()) {
                                            int i28 = i27 + 1;
                                            Iterator it7 = it6;
                                            String str7 = (String) it6.next();
                                            int i29 = i24;
                                            if (ul9uLJUM7.f6rOkeW.containsKey(str7)) {
                                                int efpUr4 = EffectDef_Vc02bE4.efpUr(ul9uLJUM7, str7, null);
                                                gs0LuPN11 = ul9uLJUM7;
                                                if (EffectDef_Vc02bE4.efpUr(yAHK1u.VqSO4Lt(efpUr4), str4, null) != 5126) {
                                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                    return;
                                                }
                                                ArrayList LjzdkTaiR2 = Graphics_YAHK1u.LjzdkTaiR(yAHK1u, efpUr4, "VEC3", 3, 24);
                                                if (LjzdkTaiR2.size() != size4) {
                                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                    return;
                                                }
                                                int size8 = LjzdkTaiR2.size();
                                                i12 = size4;
                                                int i30 = 0;
                                                int i31 = 0;
                                                while (i30 < size8) {
                                                    Object obj8 = LjzdkTaiR2.get(i30);
                                                    int i32 = i30 + 1;
                                                    int i33 = i31 + 1;
                                                    if (i31 < 0) {
                                                        oq9Xze3p.Je7HgT();
                                                        throw null;
                                                    }
                                                    float[] fArr8 = (float[]) obj8;
                                                    ArrayList arrayList40 = LjzdkTaiR2;
                                                    if (i31 % 1024 == 0) {
                                                        oeH2scV0n.f6rOkeW();
                                                    }
                                                    vgE25n5N.vm8bbaTX((i27 * 3) + (i31 * 9), 12, fArr8, fArr7);
                                                    LjzdkTaiR2 = arrayList40;
                                                    i31 = i33;
                                                    i30 = i32;
                                                }
                                            } else {
                                                i12 = size4;
                                                gs0LuPN11 = ul9uLJUM7;
                                            }
                                            i27 = i28;
                                            i24 = i29;
                                            it6 = it7;
                                            ul9uLJUM7 = gs0LuPN11;
                                            size4 = i12;
                                        }
                                        arrayList39.add(fArr7);
                                        LyrUgTu2 = owctuf9;
                                        size7 = i26;
                                    }
                                    qzRysbhjI = new QzRysbhjI(arrayList38, arrayList39, new float[arrayList38.size()]);
                                }
                            }
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return;
                    }
                    owctuf3 = LyrUgTu;
                    gs0LuPN3 = gs0LuPN14;
                    arrayList8 = arrayList5;
                } else {
                    owctuf3 = LyrUgTu;
                    gs0LuPN3 = gs0LuPN14;
                    arrayList8 = arrayList5;
                }
                qzRysbhjI = null;
                eyVXRY3.ADIKda = qzRysbhjI;
                if (qzRysbhjI != null) {
                    if (z2) {
                        qzRysbhjI = null;
                    }
                    if (qzRysbhjI != null) {
                        arrayList10 = arrayList8;
                        arrayList9 = arrayList7;
                        Iterator it8 = oq9Xze3p.w1oFEcp8(new DataModel_yluye(3, arrayList10), new DataModel_yluye(6, arrayList9)).iterator();
                        while (it8.hasNext()) {
                            DataModel_yluye yluyeVar2 = (DataModel_yluye) it8.next();
                            int intValue4 = ((Number) yluyeVar2.ADIKda).intValue();
                            List list = (List) yluyeVar2.AAWjF6fH;
                            if (list != null) {
                                int size9 = arrayList6.size();
                                int i34 = 0;
                                while (i34 < size9) {
                                    int i35 = size9;
                                    if (i34 % 1024 == 0) {
                                        oeH2scV0n.f6rOkeW();
                                    }
                                    float[] fArr9 = (float[]) list.get(i34);
                                    float f6 = fArr9[0];
                                    float UI_f7 = fArr9[1];
                                    float f8 = fArr9[2];
                                    float Ads_f9 = (f8 * f8) + (UI_f7 * UI_f7) + (f6 * f6);
                                    Iterator it9 = it8;
                                    List list2 = list;
                                    float sqrt = (float) Math.sqrt(Ads_f9);
                                    if (sqrt <= 1.0E-12f) {
                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                        return;
                                    }
                                    ArrayList arrayList41 = qzRysbhjI.whjgU;
                                    int size10 = arrayList41.size();
                                    QzRysbhjI qzRysbhjI3 = qzRysbhjI;
                                    int i36 = 0;
                                    while (i36 < size10) {
                                        Object obj9 = arrayList41.get(i36);
                                        int i37 = i36 + 1;
                                        float[] fArr10 = (float[]) obj9;
                                        float f10 = sqrt;
                                        for (int i38 = 0; i38 < 3; i38++) {
                                            int l844Z7 = H6OWkXZ5h.l844Z(i34, 9, intValue4, i38);
                                            fArr10[l844Z7] = fArr10[l844Z7] / f10;
                                        }
                                        i36 = i37;
                                        sqrt = f10;
                                    }
                                    i34++;
                                    size9 = i35;
                                    it8 = it9;
                                    list = list2;
                                    qzRysbhjI = qzRysbhjI3;
                                }
                            }
                        }
                        if (owctuf3 == null) {
                            owctuf4 = owctuf3;
                            ArrayList arrayList42 = owctuf4.f6rOkeW;
                            if ((!Ads_z || z2) && (yluyeVar == null || z3)) {
                                int size11 = arrayList42.size();
                                if (1 > size11 || size11 >= 65) {
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    return;
                                }
                                btopmzh2 = btopmzh;
                                gs0LuPN4 = gs0LuPN2;
                                float[] qLct9R1Ik = btopmzh2.qLct9R1Ik(i14, gs0LuPN4, arrayList42.size());
                                int size12 = arrayList42.size();
                                int i39 = 0;
                                while (i39 < size12) {
                                    oeH2scV0n.f6rOkeW();
                                    int i40 = size12;
                                    Gs0LuPN ul9uLJUM8 = owctuf4.ul9uLJUM(i39);
                                    Iterator AAWjF6fH2 = ul9uLJUM8.AAWjF6fH();
                                    while (AAWjF6fH2.hasNext()) {
                                        float[] fArr11 = qLct9R1Ik;
                                        String str8 = (String) AAWjF6fH2.next();
                                        int i41 = i39;
                                        if (!oq9Xze3p.w1oFEcp8("POSITION", str5, str6).contains(str8)) {
                                            EffectDef_mkhcLAB.Je7HgT("morph attribute ".concat(EffectDef_mkhcLAB.VIhQS3(str8)));
                                            throw null;
                                        }
                                        qLct9R1Ik = fArr11;
                                        i39 = i41;
                                    }
                                    float[] fArr12 = qLct9R1Ik;
                                    int i42 = i39;
                                    String str9 = str5;
                                    Iterator it10 = oq9Xze3p.w1oFEcp8(new DataModel_yluye("POSITION", arrayList6), new DataModel_yluye(str5, arrayList10), new DataModel_yluye(str6, arrayList9)).iterator();
                                    while (it10.hasNext()) {
                                        DataModel_yluye yluyeVar3 = (DataModel_yluye) it10.next();
                                        String str10 = (String) yluyeVar3.ADIKda;
                                        List list3 = (List) yluyeVar3.AAWjF6fH;
                                        Iterator it11 = it10;
                                        if (!ul9uLJUM8.f6rOkeW.containsKey(str10)) {
                                            it10 = it11;
                                        } else {
                                            if (list3 == null) {
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                return;
                                            }
                                            Gs0LuPN gs0LuPN15 = ul9uLJUM8;
                                            ArrayList LjzdkTaiR3 = Graphics_YAHK1u.LjzdkTaiR(yAHK1u, EffectDef_Vc02bE4.efpUr(ul9uLJUM8, str10, null), "VEC3", 3, 24);
                                            if (LjzdkTaiR3.size() != arrayList6.size()) {
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                return;
                                            }
                                            int size13 = list3.size();
                                            int i43 = 0;
                                            while (i43 < size13) {
                                                int i44 = size13;
                                                if (i43 % 1024 == 0) {
                                                    oeH2scV0n.f6rOkeW();
                                                }
                                                String str11 = str6;
                                                for (int i45 = 0; i45 < 3; i45++) {
                                                    float[] fArr13 = (float[]) list3.get(i43);
                                                    fArr13[i45] = (((float[]) LjzdkTaiR3.get(i43))[i45] * fArr12[i42]) + fArr13[i45];
                                                }
                                                i43++;
                                                size13 = i44;
                                                str6 = str11;
                                            }
                                            it10 = it11;
                                            ul9uLJUM8 = gs0LuPN15;
                                        }
                                    }
                                    i39 = i42 + 1;
                                    size12 = i40;
                                    str5 = str9;
                                    qLct9R1Ik = fArr12;
                                }
                            } else {
                                btopmzh2 = btopmzh;
                                gs0LuPN4 = gs0LuPN2;
                            }
                        } else {
                            btopmzh2 = btopmzh;
                            gs0LuPN4 = gs0LuPN2;
                            owctuf4 = owctuf3;
                        }
                        if (z2) {
                            arrayList11 = arrayList10;
                            fArr2 = fArr4;
                            Ads_b = -1;
                            gs0LuPN5 = gs0LuPN4;
                        } else {
                            QzRysbhjI qzRysbhjI4 = (QzRysbhjI) eyVXRY3.ADIKda;
                            if (qzRysbhjI4 == null) {
                                arrayList11 = arrayList10;
                                fArr2 = fArr4;
                                Ads_b = -1;
                                gs0LuPN5 = gs0LuPN4;
                                qzRysbhjI2 = null;
                            } else {
                                if (owctuf4 == null) {
                                    Analytics_hLre3N.wZgCypW("Required value was null.");
                                    return;
                                }
                                float[] qLct9R1Ik2 = btopmzh2.qLct9R1Ik(i14, gs0LuPN4, owctuf4.f6rOkeW.size());
                                ArrayList arrayList43 = qzRysbhjI4.f6rOkeW;
                                fArr4.getClass();
                                ArrayList arrayList44 = qzRysbhjI4.whjgU;
                                ArrayList arrayList45 = new ArrayList(vughN.nRQYckxJL(arrayList44, 10));
                                int size14 = arrayList44.size();
                                int i46 = 0;
                                while (i46 < size14) {
                                    Object obj10 = arrayList44.get(i46);
                                    int i47 = i46 + 1;
                                    float[] fArr14 = (float[]) obj10;
                                    float[] fArr15 = qLct9R1Ik2;
                                    float[] fArr16 = new float[fArr14.length];
                                    ArrayList arrayList46 = arrayList44;
                                    int i48 = size14;
                                    int efpUr5 = EffectDef_P7QN3tBz.efpUr(0, fArr14.length - 1, 9);
                                    if (efpUr5 >= 0) {
                                        int i49 = 0;
                                        while (true) {
                                            if (i49 % 9216 == 0) {
                                                oeH2scV0n.f6rOkeW();
                                            }
                                            fArr3 = fArr4;
                                            H2ruV qLct9R1Ik3 = Timeline_t78RT.qLct9R1Ik(fArr3, EffectDef_yk.u7AVZt5(i49, fArr14));
                                            if (arrayList10 != null) {
                                                gs0LuPN10 = gs0LuPN4;
                                                arrayList31 = arrayList10;
                                                H2ruV kYyJL6z = EffectDef_yk.kYyJL6z(fArr3, EffectDef_yk.u7AVZt5(0, (float[]) arrayList10.get(i49 / 9)));
                                                float f11 = kYyJL6z.f6rOkeW;
                                                float f12 = f11 * f11;
                                                float f13 = kYyJL6z.whjgU;
                                                float f14 = kYyJL6z.ezDzCv6;
                                                f3 = (float) Math.sqrt((f14 * f14) + (f13 * f13) + f12);
                                            } else {
                                                gs0LuPN10 = gs0LuPN4;
                                                arrayList31 = arrayList10;
                                                f3 = 1.0f;
                                            }
                                            if (arrayList9 != null) {
                                                H2ruV qLct9R1Ik4 = Timeline_t78RT.qLct9R1Ik(fArr3, EffectDef_yk.u7AVZt5(0, (float[]) arrayList9.get(i49 / 9)));
                                                float f15 = qLct9R1Ik4.f6rOkeW;
                                                f4 = f3;
                                                float f16 = qLct9R1Ik4.whjgU;
                                                float f17 = qLct9R1Ik4.ezDzCv6;
                                                f5 = (float) Math.sqrt((f17 * f17) + (f16 * f16) + (f15 * f15));
                                            } else {
                                                f4 = f3;
                                                f5 = 1.0f;
                                            }
                                            H2ruV kYyJL6z2 = EffectDef_yk.kYyJL6z(fArr3, EffectDef_yk.u7AVZt5(i49 + 3, fArr14));
                                            if (f4 < 1.0E-12f) {
                                                f4 = 1.0E-12f;
                                            }
                                            H2ruV l844Z8 = kYyJL6z2.l844Z(1.0f / f4);
                                            H2ruV qLct9R1Ik5 = Timeline_t78RT.qLct9R1Ik(fArr3, EffectDef_yk.u7AVZt5(i49 + 6, fArr14));
                                            if (f5 < 1.0E-12f) {
                                                f5 = 1.0E-12f;
                                            }
                                            int i50 = 0;
                                            for (Iterator it12 = oq9Xze3p.w1oFEcp8(qLct9R1Ik3, l844Z8, qLct9R1Ik5.l844Z(1.0f / f5)).iterator(); it12.hasNext(); it12 = it12) {
                                                Object next2 = it12.next();
                                                int DataModel_i51 = i50 + 1;
                                                if (i50 < 0) {
                                                    oq9Xze3p.Je7HgT();
                                                    throw null;
                                                }
                                                H2ruV h2ruV3 = (H2ruV) next2;
                                                int UI_i52 = (i50 * 3) + i49;
                                                fArr16[UI_i52] = h2ruV3.f6rOkeW;
                                                fArr16[UI_i52 + 1] = h2ruV3.whjgU;
                                                fArr16[UI_i52 + 2] = h2ruV3.ezDzCv6;
                                                i50 = DataModel_i51;
                                            }
                                            if (i49 != efpUr5) {
                                                i49 += 9;
                                                gs0LuPN4 = gs0LuPN10;
                                                arrayList10 = arrayList31;
                                                fArr4 = fArr3;
                                            }
                                        }
                                    } else {
                                        arrayList31 = arrayList10;
                                        fArr3 = fArr4;
                                        gs0LuPN10 = gs0LuPN4;
                                    }
                                    arrayList45.add(fArr16);
                                    i46 = i47;
                                    gs0LuPN4 = gs0LuPN10;
                                    qLct9R1Ik2 = fArr15;
                                    arrayList44 = arrayList46;
                                    size14 = i48;
                                    arrayList10 = arrayList31;
                                    fArr4 = fArr3;
                                }
                                float[] fArr17 = qLct9R1Ik2;
                                arrayList11 = arrayList10;
                                fArr2 = fArr4;
                                Ads_b = -1;
                                gs0LuPN5 = gs0LuPN4;
                                int size15 = arrayList43.size();
                                float[] fArr18 = new float[size15];
                                for (int i53 = 0; i53 < size15; i53++) {
                                    String str12 = (String) arrayList43.get(i53);
                                    fArr18[i53] = fArr17[Integer.parseInt(FrFCZD.Jtx7w0m(str12, ':', str12))];
                                }
                                qzRysbhjI2 = new QzRysbhjI(arrayList43, arrayList45, fArr18);
                            }
                            eyVXRY3.ADIKda = qzRysbhjI2;
                        }
                        ArrayList arrayList47 = new ArrayList();
                        ArrayList arrayList48 = new ArrayList();
                        i2 = 0;
                        while (i2 < 2) {
                            LinkedHashMap linkedHashMap4 = linkedHashMap3;
                            if (linkedHashMap4.containsKey("JOINTS_" + i2) != linkedHashMap4.containsKey("WEIGHTS_" + i2)) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return;
                            }
                            if (linkedHashMap4.containsKey("JOINTS_" + i2)) {
                                gs0LuPN9 = gs0LuPN12;
                                ArrayList LjzdkTaiR4 = Graphics_YAHK1u.LjzdkTaiR(yAHK1u, EffectDef_Vc02bE4.efpUr(gs0LuPN9, "JOINTS_" + i2, null), "VEC4", 4, 8);
                                if (LjzdkTaiR4.size() != arrayList6.size()) {
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    return;
                                }
                                arrayList47.add(LjzdkTaiR4);
                                ArrayList LjzdkTaiR5 = Graphics_YAHK1u.LjzdkTaiR(yAHK1u, EffectDef_Vc02bE4.efpUr(gs0LuPN9, "WEIGHTS_" + i2, null), "VEC4", 4, 24);
                                if (LjzdkTaiR5.size() != arrayList6.size()) {
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    return;
                                }
                                arrayList48.add(LjzdkTaiR5);
                            } else {
                                gs0LuPN9 = gs0LuPN12;
                            }
                            i2++;
                            gs0LuPN12 = gs0LuPN9;
                            linkedHashMap3 = linkedHashMap4;
                        }
                        gs0LuPN6 = gs0LuPN12;
                        linkedHashMap = linkedHashMap3;
                        if (arrayList35 == null && (!linkedHashMap.containsKey("JOINTS_0") || !linkedHashMap.containsKey("WEIGHTS_0"))) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return;
                        }
                        if (yluyeVar == null) {
                            obj2 = obj5;
                            if (gs0LuPN13.f6rOkeW.containsKey(obj2) && (!linkedHashMap.containsKey("JOINTS_0") || !linkedHashMap.containsKey("WEIGHTS_0"))) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return;
                            }
                        } else {
                            obj2 = obj5;
                        }
                        Lkzhp[] lkzhpArr2 = iArr5 != null ? null : new Lkzhp[arrayList6.size()];
                        byte[] bArr = iArr5 != null ? null : new byte[arrayList6.size()];
                        ArrayList arrayList49 = arrayList9;
                        Object obj11 = obj2;
                        Gs0LuPN gs0LuPN16 = gs0LuPN13;
                        ArrayList arrayList50 = arrayList6;
                        ArrayList l844Z9 = l844Z(gs0LuPN6, yAHK1u, arrayList50, "TEXCOORD_0", "VEC2", 2);
                        Graphics_YAHK1u yAHK1u3 = yAHK1u;
                        ArrayList l844Z10 = l844Z(gs0LuPN6, yAHK1u3, arrayList50, "TEXCOORD_1", "VEC2", 2);
                        pCMOplmOO = !linkedHashMap.containsKey("COLOR_0") ? yAHK1u3.VqSO4Lt(EffectDef_Vc02bE4.efpUr(gs0LuPN6, "COLOR_0", null)).pCMOplmOO("type") : "VEC4";
                        if (oq9Xze3p.w1oFEcp8("VEC3", "VEC4").contains(pCMOplmOO)) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return;
                        }
                        ArrayList l844Z11 = l844Z(gs0LuPN6, yAHK1u3, arrayList50, "COLOR_0", pCMOplmOO, pCMOplmOO.equals("VEC3") ? 3 : 4);
                        Gs0LuPN gs0LuPN17 = gs0LuPN3;
                        if (!gs0LuPN17.f6rOkeW.containsKey("material")) {
                            ArrayList arrayList51 = arrayList;
                            eyVXRY = eyVXRY3;
                            arrayList12 = arrayList47;
                            int size16 = arrayList51.size();
                            int i54 = 0;
                            while (i54 < size16) {
                                Object obj12 = arrayList51.get(i54);
                                int i55 = i54 + 1;
                                kwxopVar = (kwxop) obj12;
                                if (!EffectDef_kpF3wsvz.efpUr(kwxopVar.f6rOkeW, "default")) {
                                    Ads_b = Ads_b;
                                    str4 = str4;
                                    yAHK1u3 = yAHK1u;
                                    i54 = i55;
                                    l844Z11 = l844Z11;
                                    l844Z9 = l844Z9;
                                    arrayList51 = arrayList;
                                    gs0LuPN5 = gs0LuPN5;
                                    arrayList50 = arrayList50;
                                    arrayList48 = arrayList48;
                                }
                            }
                            MLInfer_w0AmcI.rGxYDgGQl("Collection contains Ads_no element matching the predicate.");
                            return;
                        }
                        int efpUr6 = EffectDef_Vc02bE4.efpUr(gs0LuPN17, "material", null);
                        int size17 = arrayList.size();
                        int i56 = 0;
                        while (true) {
                            if (i56 >= size17) {
                                eyVXRY = eyVXRY3;
                                arrayList12 = arrayList47;
                                obj4 = null;
                                break;
                            }
                            obj4 = arrayList.get(i56);
                            i56++;
                            eyVXRY = eyVXRY3;
                            arrayList12 = arrayList47;
                            if (EffectDef_kpF3wsvz.efpUr(((kwxop) obj4).f6rOkeW, "g" + efpUr6)) {
                                break;
                            }
                            arrayList47 = arrayList12;
                            eyVXRY3 = eyVXRY;
                        }
                        kwxopVar = (kwxop) obj4;
                        if (kwxopVar == null) {
                            Analytics_xd5R7wH.UgSSdblux("Invalid material");
                            return;
                        }
                        kwxop kwxopVar3 = kwxopVar;
                        Iterator it13 = kwxopVar3.l844Z.values().iterator();
                        while (it13.hasNext()) {
                            if (((tvAmOQAiJ) it13.next()).whjgU == 0) {
                                if (l844Z9 == null) {
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    return;
                                }
                            } else if (l844Z10 == null) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return;
                            }
                        }
                        Map map3 = (Map) map.get(kwxopVar3.f6rOkeW);
                        YzFyT lfEweIeJ = EffectDef_t4.lfEweIeJ(kwxopVar3, map3, 0);
                        YzFyT lfEweIeJ2 = EffectDef_t4.lfEweIeJ(kwxopVar3, map3, 1);
                        if (map3 == null || (yzFyT5 = (YzFyT) map3.get("normalTexture")) == null || (yzFyT5.ezDzCv6 == TimelineKeyframeEngine.ezDzCv6 && yzFyT5.ul9uLJUM * yzFyT5.l844Z > TimelineKeyframeEngine.ezDzCv6)) {
                            arrayList13 = l844Z9;
                            arrayList14 = arrayList49;
                        } else {
                            arrayList13 = l844Z9;
                            arrayList14 = null;
                        }
                        if (gs0LuPN17.f6rOkeW.containsKey("indices")) {
                            int efpUr7 = EffectDef_Vc02bE4.efpUr(gs0LuPN17, "indices", null);
                            rQxAQQ rqxaqq3 = (rQxAQQ) yAHK1u3.ul9uLJUM;
                            Gs0LuPN VqSO4Lt = yAHK1u3.VqSO4Lt(efpUr7);
                            arrayList15 = l844Z11;
                            LinkedHashMap linkedHashMap5 = VqSO4Lt.f6rOkeW;
                            yzFyT = lfEweIeJ;
                            if (VqSO4Lt.pCMOplmOO("type").equals("SCALAR")) {
                                yzFyT2 = lfEweIeJ2;
                                if (!VqSO4Lt.QVd7WzeM("normalized", false)) {
                                    int efpUr8 = EffectDef_Vc02bE4.efpUr(VqSO4Lt, "count", null);
                                    if (efpUr8 <= 0 || efpUr8 % 3 != 0) {
                                        kwxopVar2 = kwxopVar3;
                                        arrayList16 = arrayList48;
                                        arrayList17 = arrayList14;
                                        arrayList18 = arrayList13;
                                        c = '\n';
                                        Ads_z4 = true;
                                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                                        iArr = null;
                                    } else {
                                        arrayList16 = arrayList48;
                                        long j3 = efpUr8;
                                        arrayList17 = arrayList14;
                                        arrayList18 = arrayList13;
                                        kwxopVar2 = kwxopVar3;
                                        rQxAQQ.f6rOkeW(j3 / 3, rqxaqq3.whjgU, "triangles");
                                        if (linkedHashMap5.containsKey("sparse") || !linkedHashMap5.containsKey("bufferView")) {
                                            Ads_z4 = true;
                                            ArrayList LjzdkTaiR6 = Graphics_YAHK1u.LjzdkTaiR(yAHK1u3, efpUr7, "SCALAR", 1, 16);
                                            c = '\n';
                                            ArrayList arrayList52 = new ArrayList(vughN.nRQYckxJL(LjzdkTaiR6, 10));
                                            int size18 = LjzdkTaiR6.size();
                                            int i57 = 0;
                                            while (i57 < size18) {
                                                Object obj13 = LjzdkTaiR6.get(i57);
                                                i57++;
                                                arrayList52.add(Integer.valueOf((int) ((float[]) obj13)[0]));
                                            }
                                            iArr = BVWVeKmIb.VlVBNV4cW(arrayList52);
                                        } else {
                                            int efpUr9 = EffectDef_Vc02bE4.efpUr(VqSO4Lt, str4, null);
                                            if (oq9Xze3p.w1oFEcp8(5121, 5123, 5125).contains(Integer.valueOf(efpUr9))) {
                                                int i58 = efpUr9 != 5121 ? efpUr9 != 5123 ? 4 : 2 : 1;
                                                Gs0LuPN YjE2wtb2 = yAHK1u3.YjE2wtb2(EffectDef_Vc02bE4.efpUr(VqSO4Lt, "bufferView", null));
                                                if (YjE2wtb2.f6rOkeW.containsKey("byteStride")) {
                                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                } else {
                                                    int efpUr10 = EffectDef_Vc02bE4.efpUr(VqSO4Lt, "byteOffset", 0);
                                                    int efpUr11 = EffectDef_Vc02bE4.efpUr(YjE2wtb2, "byteOffset", 0);
                                                    if (efpUr10 >= 0) {
                                                        long j4 = efpUr10;
                                                        long j5 = i58;
                                                        if ((efpUr11 + j4) % j5 == 0) {
                                                            if ((j3 * j5) + j4 <= EffectDef_Vc02bE4.efpUr(YjE2wtb2, "byteLength", null)) {
                                                                iArr = new int[efpUr8];
                                                                for (int i59 = 0; i59 < efpUr8; i59++) {
                                                                    if (i59 % 1024 == 0) {
                                                                        ((OeH2scV0n) yAHK1u3.ezDzCv6).f6rOkeW();
                                                                    }
                                                                    int i60 = (i59 * i58) + efpUr11 + efpUr10;
                                                                    if (i58 == 1) {
                                                                        l844Z = yAHK1u3.l844Z(i60);
                                                                    } else if (i58 != 2) {
                                                                        j = yAHK1u3.efpUr(i60);
                                                                        if (j >= rqxaqq3.ezDzCv6) {
                                                                            iArr[i59] = (int) j;
                                                                        } else {
                                                                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                                        }
                                                                    } else {
                                                                        l844Z = yAHK1u3.wG8XtF(i60);
                                                                    }
                                                                    j = l844Z;
                                                                    if (j >= rqxaqq3.ezDzCv6) {
                                                                    }
                                                                }
                                                                c = '\n';
                                                                Ads_z4 = true;
                                                            } else {
                                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                            }
                                                        }
                                                    }
                                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                }
                                            } else {
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                            }
                                            c = '\n';
                                            iArr = null;
                                            Ads_z4 = true;
                                        }
                                    }
                                }
                            } else {
                                yzFyT2 = lfEweIeJ2;
                            }
                            kwxopVar2 = kwxopVar3;
                            arrayList16 = arrayList48;
                            arrayList17 = arrayList14;
                            arrayList18 = arrayList13;
                            c = '\n';
                            Ads_z4 = true;
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            iArr = null;
                        } else {
                            kwxopVar2 = kwxopVar3;
                            arrayList15 = l844Z11;
                            yzFyT = lfEweIeJ;
                            yzFyT2 = lfEweIeJ2;
                            arrayList16 = arrayList48;
                            arrayList17 = arrayList14;
                            arrayList18 = arrayList13;
                            c = '\n';
                            Ads_z4 = true;
                            int size19 = arrayList50.size();
                            iArr = new int[size19];
                            for (int i61 = 0; i61 < size19; i61++) {
                                iArr[i61] = i61;
                            }
                        }
                        int[] iArr6 = iArr;
                        if (iArr6.length != 0 && iArr6.length % 3 == 0) {
                            int length = iArr6.length;
                            while (i3 < length) {
                                int i62 = iArr6[i3];
                                i3 = (i62 >= 0 && i62 < arrayList50.size()) ? i3 + 1 : 0;
                            }
                            lPmhInb lpmhinb3 = lpmhinb;
                            rQxAQQ rqxaqq4 = rqxaqq;
                            rQxAQQ.f6rOkeW((lpmhinb3.ezDzCv6 + iArr6.length) / 3, rqxaqq4.whjgU, "triangles");
                            float VqSO4Lt2 = arrayList35 == null ? Timeline_t78RT.VqSO4Lt(fArr2) : 1.0f;
                            if (Math.abs(VqSO4Lt2) <= 1.0E-10f) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return;
                            }
                            int i63 = lpmhinb3.ezDzCv6;
                            if (arrayList11 == null) {
                                iArr2 = null;
                            } else {
                                int size20 = arrayList50.size();
                                iArr2 = new int[size20];
                                for (int i64 = 0; i64 < size20; i64++) {
                                    iArr2[i64] = Ads_b;
                                }
                            }
                            Ca20GQFeq ca20GQFeq3 = arrayList35 == null ? new Ca20GQFeq(VqSO4Lt2, fArr2) : null;
                            boolean z9 = false;
                            int efpUr12 = EffectDef_P7QN3tBz.efpUr(0, iArr6.length - 1, 3);
                            if (efpUr12 >= 0) {
                                int i65 = 0;
                                while (true) {
                                    if (i65 % 1023 == 0) {
                                        oeH2scV0n.f6rOkeW();
                                    }
                                    int i66 = iArr6[i65];
                                    int i67 = iArr6[i65 + 1];
                                    int[] iArr7 = iArr6;
                                    int i68 = iArr7[i65 + 2];
                                    if (iArr5 != null) {
                                        bArr.getClass();
                                        byte b2 = bArr[i66];
                                        if (b2 != 0) {
                                            if (b2 < 0) {
                                                ca20GQFeq = ca20GQFeq3;
                                                z9 = Ads_z4;
                                            } else {
                                                ca20GQFeq = ca20GQFeq3;
                                            }
                                            lkzhpArr = lkzhpArr2;
                                            arrayList19 = arrayList12;
                                            i7 = i66;
                                            h2ruV = null;
                                            c2 = 16;
                                            f = VqSO4Lt2;
                                            arrayList20 = arrayList16;
                                            iArr3 = iArr2;
                                        } else {
                                            ArrayList arrayList53 = arrayList12;
                                            Lkzhp UgSSdblux2 = UgSSdblux(lkzhpArr2, iArr5, gs0LuPN16, arrayList53, arrayList16, i66);
                                            lkzhpArr = lkzhpArr2;
                                            arrayList19 = arrayList53;
                                            i7 = i66;
                                            h2ruV = null;
                                            f = VqSO4Lt2;
                                            arrayList20 = arrayList16;
                                            if (UgSSdblux2 == null) {
                                                Analytics_hLre3N.wZgCypW("Required value was null.");
                                                return;
                                            }
                                            ca20GQFeq = ca20GQFeq3;
                                            iArr3 = iArr2;
                                            float[] fArr19 = new float[16];
                                            int i69 = 0;
                                            while (i69 < 4) {
                                                int i70 = i69;
                                                int i71 = 0;
                                                for (int i72 = 16; i71 < i72; i72 = i72) {
                                                    float f18 = fArr19[i71];
                                                    fArr.getClass();
                                                    fArr19[i71] = (UgSSdblux2.whjgU[i70] * fArr[(((int) UgSSdblux2.f6rOkeW[i70]) * 16) + i71]) + f18;
                                                    i71++;
                                                }
                                                i69 = i70 + 1;
                                            }
                                            c2 = 16;
                                            boolean z10 = Timeline_t78RT.VqSO4Lt(fArr19) < TimelineKeyframeEngine.ezDzCv6;
                                            bArr[i7] = z10 ? Ads_b : (byte) 1;
                                            z9 = z10;
                                        }
                                        z5 = z9;
                                        arrayList21 = arrayList35;
                                    } else {
                                        ca20GQFeq = ca20GQFeq3;
                                        lkzhpArr = lkzhpArr2;
                                        arrayList19 = arrayList12;
                                        i7 = i66;
                                        h2ruV = null;
                                        c2 = 16;
                                        f = VqSO4Lt2;
                                        arrayList20 = arrayList16;
                                        iArr3 = iArr2;
                                        if (arrayList35 != null) {
                                            arrayList21 = arrayList35;
                                        } else if (f < TimelineKeyframeEngine.ezDzCv6) {
                                            arrayList21 = arrayList35;
                                            z5 = true;
                                        } else {
                                            arrayList21 = arrayList35;
                                            z5 = false;
                                        }
                                    }
                                    if (arrayList11 == null) {
                                        int i73 = i7;
                                        H2ruV UhKhm3qDn = Timeline_t78RT.UhKhm3qDn(ul9uLJUM(arrayList21, fArr2, arrayList19, arrayList20, i7), AAWjF6fH((float[]) arrayList50.get(i7)));
                                        z6 = z5;
                                        Ads_i8 = i68;
                                        H2ruV l844Z12 = Timeline_t78RT.UhKhm3qDn(ul9uLJUM(arrayList21, fArr2, arrayList19, arrayList20, i67), AAWjF6fH((float[]) arrayList50.get(i67))).ezDzCv6(UhKhm3qDn).whjgU(Timeline_t78RT.UhKhm3qDn(ul9uLJUM(arrayList21, fArr2, arrayList19, arrayList20, i68), AAWjF6fH((float[]) arrayList50.get(i68))).ezDzCv6(UhKhm3qDn)).UgSSdblux().l844Z(z6 ? -1.0f : 1.0f);
                                        rqxaqq2 = rqxaqq4;
                                        lpmhinb2 = lpmhinb3;
                                        arrayList22 = arrayList19;
                                        iArr4 = iArr3;
                                        arrayList23 = arrayList18;
                                        h2ruV2 = l844Z12;
                                        arrayList4 = arrayList21;
                                        num = num3;
                                        i6 = i19;
                                        UI_i9 = i73;
                                        Gs0LuPN gs0LuPN18 = gs0LuPN16;
                                        arrayList24 = arrayList50;
                                        gs0LuPN7 = gs0LuPN5;
                                        fArr4 = fArr2;
                                        i5 = i18;
                                        gs0LuPN8 = gs0LuPN18;
                                        owctuf5 = owctuf6;
                                        arrayList25 = arrayList20;
                                        i11 = i67;
                                        str = str4;
                                        f2 = f;
                                        arrayList26 = l844Z10;
                                        arrayList27 = arrayList17;
                                        eyVXRY2 = eyVXRY;
                                        yzFyT3 = yzFyT;
                                        yzFyT4 = yzFyT2;
                                        i4 = 3;
                                        z7 = false;
                                        arrayList29 = arrayList3;
                                        i10 = efpUr12;
                                        ca20GQFeq2 = ca20GQFeq;
                                        obj3 = obj11;
                                        arrayList28 = arrayList15;
                                        arrayList30 = arrayList11;
                                        z8 = true;
                                    } else {
                                        Ads_i8 = i68;
                                        z6 = z5;
                                        rqxaqq2 = rqxaqq4;
                                        arrayList22 = arrayList19;
                                        iArr4 = iArr3;
                                        arrayList4 = arrayList21;
                                        h2ruV2 = h2ruV;
                                        num = num3;
                                        i6 = i19;
                                        UI_i9 = i7;
                                        lpmhinb2 = lpmhinb3;
                                        arrayList23 = arrayList18;
                                        Gs0LuPN gs0LuPN19 = gs0LuPN16;
                                        arrayList24 = arrayList50;
                                        gs0LuPN7 = gs0LuPN5;
                                        fArr4 = fArr2;
                                        i5 = i18;
                                        gs0LuPN8 = gs0LuPN19;
                                        owctuf5 = owctuf6;
                                        arrayList25 = arrayList20;
                                        i10 = efpUr12;
                                        i11 = i67;
                                        str = str4;
                                        f2 = f;
                                        arrayList26 = l844Z10;
                                        arrayList27 = arrayList17;
                                        eyVXRY2 = eyVXRY;
                                        arrayList28 = arrayList15;
                                        yzFyT3 = yzFyT;
                                        yzFyT4 = yzFyT2;
                                        i4 = 3;
                                        z7 = false;
                                        arrayList29 = arrayList3;
                                        obj3 = obj11;
                                        ca20GQFeq2 = ca20GQFeq;
                                        arrayList30 = arrayList11;
                                        z8 = true;
                                    }
                                    int HFMOOd6dn = HFMOOd6dn(iArr4, arrayList28, arrayList27, arrayList23, arrayList26, arrayList4, f2, arrayList29, ca20GQFeq2, arrayList24, arrayList30, h2ruV2, eyVXRY2, rqxaqq2, fArr4, arrayList22, arrayList25, yzFyT3, yzFyT4, lkzhpArr, iArr5, gs0LuPN8, UI_i9);
                                    int HFMOOd6dn2 = HFMOOd6dn(iArr4, arrayList28, arrayList27, arrayList23, arrayList26, arrayList4, f2, arrayList29, ca20GQFeq2, arrayList24, arrayList30, h2ruV2, eyVXRY2, rqxaqq2, fArr4, arrayList22, arrayList25, yzFyT3, yzFyT4, lkzhpArr, iArr5, gs0LuPN8, i11);
                                    int HFMOOd6dn3 = HFMOOd6dn(iArr4, arrayList28, arrayList27, arrayList23, arrayList26, arrayList4, f2, arrayList29, ca20GQFeq2, arrayList24, arrayList30, h2ruV2, eyVXRY2, rqxaqq2, fArr4, arrayList22, arrayList25, yzFyT3, yzFyT4, lkzhpArr, iArr5, gs0LuPN8, Ads_i8);
                                    int[] iArr8 = iArr4;
                                    ArrayList arrayList54 = arrayList27;
                                    ArrayList arrayList55 = arrayList28;
                                    ArrayList arrayList56 = arrayList24;
                                    gs0LuPN16 = gs0LuPN8;
                                    lpmhinb2.whjgU(HFMOOd6dn);
                                    lpmhinb2.whjgU(z6 ? HFMOOd6dn3 : HFMOOd6dn2);
                                    lpmhinb2.whjgU(z6 ? HFMOOd6dn2 : HFMOOd6dn3);
                                    if (i65 != i10) {
                                        i65 += 3;
                                        owctuf6 = owctuf5;
                                        i18 = i5;
                                        arrayList17 = arrayList54;
                                        arrayList15 = arrayList55;
                                        arrayList18 = arrayList23;
                                        l844Z10 = arrayList26;
                                        arrayList35 = arrayList4;
                                        VqSO4Lt2 = f2;
                                        iArr2 = iArr8;
                                        fArr2 = fArr4;
                                        arrayList16 = arrayList25;
                                        lkzhpArr2 = lkzhpArr;
                                        i19 = i6;
                                        str4 = str;
                                        obj11 = obj3;
                                        Ads_z4 = z8;
                                        z9 = z7;
                                        Ads_b = -1;
                                        rqxaqq4 = rqxaqq;
                                        lpmhinb3 = lpmhinb2;
                                        gs0LuPN5 = gs0LuPN7;
                                        num3 = num;
                                        arrayList50 = arrayList56;
                                        ca20GQFeq3 = ca20GQFeq2;
                                        arrayList11 = arrayList30;
                                        eyVXRY = eyVXRY2;
                                        arrayList12 = arrayList22;
                                        yzFyT = yzFyT3;
                                        yzFyT2 = yzFyT4;
                                        efpUr12 = i10;
                                        iArr6 = iArr7;
                                    }
                                }
                            } else {
                                owctuf5 = owctuf6;
                                i4 = 3;
                                lpmhinb2 = lpmhinb3;
                                str = str4;
                                gs0LuPN7 = gs0LuPN5;
                                num = num3;
                                arrayList4 = arrayList35;
                                obj3 = obj11;
                                fArr4 = fArr2;
                                i5 = i18;
                                i6 = i19;
                            }
                            arrayList2.add(new WZGFILxZ1(kwxopVar2.f6rOkeW, i63, lpmhinb2.ezDzCv6 - i63, -1));
                            i17 = i6 + 1;
                            yAHK1u2 = yAHK1u;
                            set2 = set;
                            i14 = i;
                            ul9uLJUM5 = gs0LuPN7;
                            num2 = num;
                            l844Z4 = owctuf5;
                            size3 = i5;
                            ul9uLJUM2 = gs0LuPN16;
                            str2 = str;
                            obj = obj3;
                            i15 = i4;
                            fwkegs2 = fwkegs;
                        }
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return;
                    }
                }
                arrayList9 = arrayList7;
                arrayList10 = arrayList8;
                if (owctuf3 == null) {
                }
                if (z2) {
                }
                ArrayList arrayList472 = new ArrayList();
                ArrayList arrayList482 = new ArrayList();
                i2 = 0;
                while (i2 < 2) {
                }
                gs0LuPN6 = gs0LuPN12;
                linkedHashMap = linkedHashMap3;
                if (arrayList35 == null) {
                }
                if (yluyeVar == null) {
                }
                if (iArr5 != null) {
                }
                if (iArr5 != null) {
                }
                ArrayList arrayList492 = arrayList9;
                Object obj112 = obj2;
                Gs0LuPN gs0LuPN162 = gs0LuPN13;
                ArrayList arrayList502 = arrayList6;
                ArrayList l844Z92 = l844Z(gs0LuPN6, yAHK1u, arrayList502, "TEXCOORD_0", "VEC2", 2);
                Graphics_YAHK1u yAHK1u32 = yAHK1u;
                ArrayList l844Z102 = l844Z(gs0LuPN6, yAHK1u32, arrayList502, "TEXCOORD_1", "VEC2", 2);
                if (!linkedHashMap.containsKey("COLOR_0")) {
                }
                if (oq9Xze3p.w1oFEcp8("VEC3", "VEC4").contains(pCMOplmOO)) {
                }
            }
        }
    }

    public static PoseTrack_pMMw90wy f6rOkeW(byte[] bArr, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq) {
        oeH2scV0n.getClass();
        rqxaqq.getClass();
        return whjgU(f6rOkeW, bArr, oeH2scV0n, rqxaqq, null, null, false, false, null, false, null, null, 4080);
    }

    public static final ArrayList l844Z(Gs0LuPN gs0LuPN, Graphics_YAHK1u yAHK1u, ArrayList arrayList, String str, String str2, int i) {
        if (gs0LuPN.f6rOkeW.containsKey(str)) {
            ArrayList LjzdkTaiR = Graphics_YAHK1u.LjzdkTaiR(yAHK1u, EffectDef_Vc02bE4.efpUr(gs0LuPN, str, null), str2, i, 24);
            if (LjzdkTaiR.size() == arrayList.size()) {
                return LjzdkTaiR;
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
        }
        return null;
    }

    public static B3OKbdNxs pCMOplmOO(byte[] bArr, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq) {
        B3OKbdNxs b3OKbdNxs;
        if (bArr.length < 20) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        rQxAQQ.f6rOkeW(bArr.length, rqxaqq.l844Z, "file bytes");
        cvqnHJ1Vw cvqnhj1vw = new cvqnHJ1Vw(0, bArr);
        if (cvqnhj1vw.f6rOkeW(0) != 1179937895 || cvqnhj1vw.f6rOkeW(4) != 2) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        if (cvqnhj1vw.f6rOkeW(8) != bArr.length) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        int i = 12;
        int i2 = 0;
        String str = null;
        byte[] bArr2 = null;
        while (i < bArr.length) {
            oeH2scV0n.f6rOkeW();
            long f6rOkeW2 = cvqnhj1vw.f6rOkeW(i);
            long f6rOkeW3 = cvqnhj1vw.f6rOkeW(i + 4);
            if (f6rOkeW2 % 4 == 0) {
                b3OKbdNxs = null;
                if (f6rOkeW2 <= (bArr.length - i) - 8) {
                    int i3 = i + 8;
                    int i4 = ((int) f6rOkeW2) + i3;
                    if (f6rOkeW3 == 1313821514) {
                        if (i2 != 0 || str != null) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return null;
                        }
                        rQxAQQ.f6rOkeW(f6rOkeW2, 8388608L, "JSON bytes");
                        str = T2AXuk0.j8bBm6Bc(bArr, i3, i4, true);
                    } else if (f6rOkeW3 == 5130562) {
                        if (i2 != 1 || bArr2 != null) {
                            Analytics_hLre3N.wZgCypW("Failed requirement.");
                            return null;
                        }
                        bArr2 = vgE25n5N.rinpGNjq6(bArr, i3, i4);
                    } else if (i2 <= 0) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    i2++;
                    i = i4;
                }
            } else {
                b3OKbdNxs = null;
            }
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return b3OKbdNxs;
        }
        if (str == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return null;
        }
        Gs0LuPN gs0LuPN = new Gs0LuPN(str);
        if (!gs0LuPN.UgSSdblux(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_ASSET).pCMOplmOO(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION).equals("2.0")) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        if (!gs0LuPN.UgSSdblux(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_ASSET).rj2oTU("minVersion", "2.0").equals("2.0")) {
            EffectDef_mkhcLAB.Je7HgT("glTF minVersion");
            throw null;
        }
        owCtUf LyrUgTu = gs0LuPN.LyrUgTu("extensionsRequired");
        int size = LyrUgTu != null ? LyrUgTu.f6rOkeW.size() : 0;
        for (int i5 = 0; i5 < size; i5++) {
            LyrUgTu.getClass();
            String l844Z = LyrUgTu.l844Z(i5);
            if (l844Z.equals("KHR_draco_mesh_compression")) {
                throw new ryLm9ErVE(ODAl9zR2E.ETXmI, null, new VF0DVqz("required extension KHR_draco_mesh_compression", null, null), 2);
            }
            if (!whjgU.contains(l844Z)) {
                EffectDef_mkhcLAB.Je7HgT("required extension ".concat(EffectDef_mkhcLAB.VIhQS3(l844Z)));
                throw null;
            }
        }
        owCtUf LyrUgTu2 = gs0LuPN.LyrUgTu("skins");
        if (LyrUgTu2 != null) {
            ArrayList arrayList = LyrUgTu2.f6rOkeW;
            if (arrayList.size() > 4096) {
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            }
            int size2 = arrayList.size();
            for (int i6 = 0; i6 < size2; i6++) {
                Gs0LuPN ul9uLJUM2 = LyrUgTu2.ul9uLJUM(i6);
                if (!ul9uLJUM2.f6rOkeW.containsKey("joints")) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                int size3 = ul9uLJUM2.l844Z("joints").f6rOkeW.size();
                if (1 > size3 || size3 >= 4097) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
            }
        }
        owCtUf l844Z2 = gs0LuPN.l844Z("buffers");
        if (l844Z2.f6rOkeW.size() != 1 || l844Z2.ul9uLJUM(0).f6rOkeW.containsKey("uri")) {
            throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, new VF0DVqz("external buffer or image", null, null), 2);
        }
        if (bArr2 == null) {
            Analytics_hLre3N.wZgCypW("Required value was null.");
            return null;
        }
        int efpUr = EffectDef_Vc02bE4.efpUr(l844Z2.ul9uLJUM(0), "byteLength", null);
        if (efpUr > 0 && efpUr <= bArr2.length && bArr2.length - efpUr <= 3) {
            return new B3OKbdNxs(gs0LuPN, bArr2, efpUr);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    public static final float[] ul9uLJUM(List list, float[] fArr, ArrayList arrayList, ArrayList arrayList2, int i) {
        if (list == null) {
            return fArr;
        }
        float[] fArr2 = new float[16];
        int size = arrayList.size();
        float f = TimelineKeyframeEngine.ezDzCv6;
        float f2 = 0.0f;
        int i2 = 0;
        while (i2 < size) {
            int i3 = 0;
            while (i3 < 4) {
                int i4 = (int) ((float[]) ((List) arrayList.get(i2)).get(i))[i3];
                if (i4 < 0 || i4 >= list.size()) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                float f3 = ((float[]) ((List) arrayList2.get(i2)).get(i))[i3];
                if (Math.abs(f3) > Float.MAX_VALUE || f3 < f) {
                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                    return null;
                }
                f2 += f3;
                for (int i5 = 0; i5 < 16; i5++) {
                    fArr2[i5] = (((float[]) list.get(i4))[i5] * f3) + fArr2[i5];
                }
                i3++;
                f = TimelineKeyframeEngine.ezDzCv6;
            }
            i2++;
            f = TimelineKeyframeEngine.ezDzCv6;
        }
        if (f2 <= 1.0E-12f) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        for (int i6 = 0; i6 < 16; i6++) {
            fArr2[i6] = fArr2[i6] / f2;
        }
        return fArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x038c, code lost:
    
        defpackage.EffectDef_mkhcLAB.Je7HgT("compressed texture without PNG/JPEG/WebP fallback");
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0393, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0399, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x039c, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x042a, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x0da7, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:597:0x0113, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x032d, code lost:
    
        defpackage.Analytics_hLre3N.wZgCypW("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0330, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0372, code lost:
    
        defpackage.EffectDef_mkhcLAB.Je7HgT("texture UV set " + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0385, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x042b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0125  */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v45 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PoseTrack_pMMw90wy whjgU(Model3D_VosXimm vosXimm, byte[] bArr, OeH2scV0n oeH2scV0n, rQxAQQ rqxaqq, PoseTrack_p9iBoa4Xc p9iboa4xc, Integer num, boolean Ads_z, boolean z2, dLG4I dlg4i, boolean z3, Set set, vrjPa5r vrjpa5r, int i) {
        boolean Ads_z4;
        boolean z5;
        ArrayList arrayList;
        Iterator it;
        boolean z6;
        boolean z7;
        Map map;
        Gs0LuPN gs0LuPN;
        Iterable iterable;
        ?? arrayList2;
        boolean z8;
        ArrayList arrayList3;
        Map map2;
        owCtUf owctuf;
        String str;
        String str2;
        Map M2b6zB;
        faUi95Od faui95od;
        Map map3;
        String str3;
        Set set2;
        Set set3;
        String str4;
        String str5;
        Gs0LuPN gs0LuPN2;
        int i2;
        DataModel_yluye yluyeVar;
        float[] fArr;
        vga4y9f vga4y9fVar;
        Integer num2;
        int efpUr;
        F6ohoFf f6ohoFf;
        HashSet hashSet;
        String str6;
        String str7;
        Gs0LuPN gs0LuPN3;
        int[] iArr;
        ArrayList arrayList4;
        List list;
        String str8;
        dLG4I dlg4i2;
        Gs0LuPN gs0LuPN4;
        Gs0LuPN gs0LuPN5;
        LinkedHashMap linkedHashMap;
        String str9;
        String str10;
        PoseTrack_pMMw90wy pmmw90wy;
        Graphics_YAHK1u yAHK1u;
        Float f;
        int efpUr2;
        Gs0LuPN gs0LuPN6;
        Gs0LuPN wZgCypW;
        Integer num3 = (i & 16) != 0 ? null : num;
        boolean z9 = (i & 32) != 0 ? false : Ads_z;
        boolean z10 = (i & 64) != 0 ? false : z2;
        dLG4I kdoVZ = (i & Token.CATCH) != 0 ? new KdoVZ(27) : dlg4i;
        boolean z11 = (i & 256) != 0 ? false : z3;
        boolean z12 = (i & 512) == 0;
        int i3 = i & 1024;
        Set set4 = u3kuG.ADIKda;
        Set set5 = i3 != 0 ? set4 : set;
        dLG4I kdoVZ2 = (i & 2048) != 0 ? new KdoVZ(28) : vrjpa5r;
        Integer num4 = 4;
        B3OKbdNxs pCMOplmOO = pCMOplmOO(bArr, oeH2scV0n, rqxaqq);
        Gs0LuPN gs0LuPN7 = pCMOplmOO.f6rOkeW;
        Graphics_YAHK1u yAHK1u2 = new Graphics_YAHK1u(gs0LuPN7, pCMOplmOO.whjgU, pCMOplmOO.ezDzCv6, oeH2scV0n, rqxaqq);
        LinkedHashMap ADIKda = ADIKda(gs0LuPN7, yAHK1u2);
        Set keySet = ADIKda.keySet();
        Float valueOf = Float.valueOf(1.0f);
        keySet.getClass();
        String str11 = "materials";
        owCtUf LyrUgTu = gs0LuPN7.LyrUgTu("materials");
        Integer num5 = num3;
        String str12 = "meshes";
        boolean z13 = z10;
        owCtUf l844Z = gs0LuPN7.l844Z("meshes");
        boolean z14 = z11;
        boolean z15 = z12;
        Iterable rinpGNjq6 = EffectDef_p54LN8d.rinpGNjq6(0, l844Z.f6rOkeW.size());
        if ((rinpGNjq6 instanceof Collection) && ((Collection) rinpGNjq6).isEmpty()) {
            Ads_z4 = z9;
        } else {
            Iterator it2 = rinpGNjq6.iterator();
            loop32: while (true) {
                vga4y9f vga4y9fVar2 = (vga4y9f) it2;
                Ads_z4 = z9;
                if (!vga4y9fVar2.QVd7WzeM) {
                    break;
                }
                owCtUf l844Z2 = l844Z.ul9uLJUM(vga4y9fVar2.nextInt()).l844Z("primitives");
                owCtUf owctuf2 = l844Z;
                Iterable rinpGNjq62 = EffectDef_p54LN8d.rinpGNjq6(0, l844Z2.f6rOkeW.size());
                if (!(rinpGNjq62 instanceof Collection) || !((Collection) rinpGNjq62).isEmpty()) {
                    Iterator it3 = rinpGNjq62.iterator();
                    while (true) {
                        vga4y9f vga4y9fVar3 = (vga4y9f) it3;
                        Iterator it4 = it3;
                        if (vga4y9fVar3.QVd7WzeM) {
                            if (!l844Z2.ul9uLJUM(vga4y9fVar3.nextInt()).f6rOkeW.containsKey("material")) {
                                z5 = true;
                                break loop32;
                            }
                            it3 = it4;
                        }
                    }
                }
                l844Z = owctuf2;
                z9 = Ads_z4;
            }
            rQxAQQ rqxaqq2 = rQxAQQ.pCMOplmOO;
            long size = (LyrUgTu == null ? LyrUgTu.f6rOkeW.size() : 0) + (!z5 ? 1L : 0L);
            rqxaqq2.getClass();
            String str13 = "primitives";
            Set set6 = set5;
            rQxAQQ.f6rOkeW(size, 64L, "materials");
            yLL1s rinpGNjq63 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu == null ? LyrUgTu.f6rOkeW.size() : 0);
            arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq63, 10));
            it = rinpGNjq63.iterator();
            loop0: while (true) {
                vga4y9f vga4y9fVar4 = (vga4y9f) it;
                z6 = vga4y9fVar4.QVd7WzeM;
                z7 = z5;
                Iterator it5 = it;
                String str14 = "extensions";
                if (z6) {
                    dLG4I dlg4i3 = kdoVZ2;
                    String str15 = str12;
                    String str16 = str11;
                    dLG4I dlg4i4 = kdoVZ;
                    Float f2 = valueOf;
                    Integer num6 = num4;
                    Graphics_YAHK1u yAHK1u3 = yAHK1u2;
                    ArrayList arrayList5 = new ArrayList(arrayList);
                    if (z7 || arrayList5.isEmpty()) {
                        arrayList5.add(new kwxop("default", (String) null, (String) null, P70L5.VIhQS3(new DataModel_yluye("metallicFactor", f2), new DataModel_yluye("roughnessFactor", f2)), (Map) null, (String) null, Token.SWITCH));
                    }
                    owCtUf LyrUgTu2 = gs0LuPN7.LyrUgTu(str16);
                    Map map4 = LQieKsISC.ADIKda;
                    if (LyrUgTu2 == null) {
                        map = map4;
                    } else {
                        Map linkedHashMap2 = new LinkedHashMap();
                        int size2 = LyrUgTu2.f6rOkeW.size();
                        for (int i4 = 0; i4 < size2; i4++) {
                            ArrayList wDcZsq = EffectDef_t4.wDcZsq(LyrUgTu2.ul9uLJUM(i4));
                            ArrayList arrayList6 = new ArrayList();
                            int size3 = wDcZsq.size();
                            int i5 = 0;
                            while (i5 < size3) {
                                Object obj = wDcZsq.get(i5);
                                i5++;
                                RZbEWM rZbEWM = (RZbEWM) obj;
                                Gs0LuPN j8bBm6Bc = EffectDef_t4.j8bBm6Bc(rZbEWM.whjgU);
                                DataModel_yluye yluyeVar2 = j8bBm6Bc != null ? new DataModel_yluye(rZbEWM.f6rOkeW, EffectDef_t4.Nz1TwXGk(j8bBm6Bc)) : null;
                                if (yluyeVar2 != null) {
                                    arrayList6.add(yluyeVar2);
                                }
                            }
                            if (!arrayList6.isEmpty()) {
                                linkedHashMap2.put(lwH0w.pCMOplmOO(i4, "g"), P70L5.M2b6zB(arrayList6));
                            }
                        }
                        map = linkedHashMap2;
                    }
                    owCtUf l844Z3 = gs0LuPN7.l844Z("nodes");
                    int size4 = l844Z3.f6rOkeW.size();
                    if (1 > size4 || size4 >= 4097) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    Graphics_YAHK1u yAHK1u4 = yAHK1u3;
                    Net_bTOPMZH btopmzh = new Net_bTOPMZH(gs0LuPN7, yAHK1u4, oeH2scV0n, p9iboa4xc);
                    ArrayList arrayList7 = (ArrayList) btopmzh.K9OlLG;
                    iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                    if (num5 == null || num5.intValue() < 0) {
                        gs0LuPN = gs0LuPN7;
                        iterable = isrlw8zyg;
                    } else {
                        iterable = Timeline_xc1.JDp16(gs0LuPN7, yAHK1u4, num5.intValue(), oeH2scV0n, rqxaqq, z14 || z13);
                        gs0LuPN = gs0LuPN7;
                        yAHK1u4 = yAHK1u4;
                    }
                    if (Ads_z4) {
                        arrayList2 = isrlw8zyg;
                    } else {
                        arrayList2 = new ArrayList();
                        for (Object obj2 : iterable) {
                            Iterable iterable2 = iterable;
                            if (((tjYvOs) obj2).whjgU.equals("weights")) {
                                arrayList2.add(obj2);
                            }
                            iterable = iterable2;
                        }
                    }
                    Iterable iterable3 = iterable;
                    boolean z16 = z15 || (num5 != null && (z13 || (z14 && !arrayList2.isEmpty())));
                    if (z16) {
                        keVpa wDcZsq2 = EffectDef_yk.wDcZsq(gs0LuPN, arrayList7);
                        if (z15) {
                            z8 = z16;
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            arrayList3 = arrayList5;
                            ListIterator listIterator = wDcZsq2.listIterator(0);
                            while (true) {
                                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                                if (!l3yuamda6.hasNext()) {
                                    break;
                                }
                                Object next = l3yuamda6.next();
                                Map map5 = map;
                                Integer valueOf2 = Integer.valueOf(((OSGXH0Fd6) next).ezDzCv6);
                                Object obj3 = linkedHashMap3.get(valueOf2);
                                if (obj3 == null) {
                                    ArrayList arrayList8 = new ArrayList();
                                    linkedHashMap3.put(valueOf2, arrayList8);
                                    obj3 = arrayList8;
                                }
                                ((List) obj3).add(next);
                                map = map5;
                            }
                            map2 = map;
                            ArrayList arrayList9 = new ArrayList();
                            Iterator it6 = linkedHashMap3.entrySet().iterator();
                            while (it6.hasNext()) {
                                Map.Entry entry = (Map.Entry) it6.next();
                                int intValue = ((Number) entry.getKey()).intValue();
                                List list2 = (List) entry.getValue();
                                Iterator it7 = it6;
                                String str17 = str14;
                                String str18 = str15;
                                owCtUf owctuf3 = l844Z3;
                                float[] qLct9R1Ik = btopmzh.qLct9R1Ik(intValue, gs0LuPN.l844Z(str18).ul9uLJUM(((OSGXH0Fd6) BVWVeKmIb.K54fJgGL(list2)).ul9uLJUM), list2.size());
                                ArrayList arrayList10 = new ArrayList(vughN.nRQYckxJL(list2, 10));
                                int i6 = 0;
                                for (Iterator it8 = list2.iterator(); it8.hasNext(); it8 = it8) {
                                    Object next2 = it8.next();
                                    int i7 = i6 + 1;
                                    if (i6 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    arrayList10.add(new DataModel_yluye(((OSGXH0Fd6) next2).f6rOkeW, Float.valueOf(qLct9R1Ik[i6])));
                                    i6 = i7;
                                }
                                kD6XDyk.rinpGNjq6(arrayList10, arrayList9);
                                str15 = str18;
                                str14 = str17;
                                l844Z3 = owctuf3;
                                it6 = it7;
                            }
                            owctuf = l844Z3;
                            str = str14;
                            str2 = str15;
                            M2b6zB = P70L5.M2b6zB(arrayList9);
                        } else {
                            owctuf = l844Z3;
                            z8 = z16;
                            str = "extensions";
                            arrayList3 = arrayList5;
                            map2 = map;
                            str2 = str15;
                            M2b6zB = map4;
                        }
                        faui95od = new faUi95Od(wDcZsq2, arrayList2, M2b6zB);
                        dlg4i4.invoke(faui95od);
                    } else {
                        owctuf = l844Z3;
                        z8 = z16;
                        str = "extensions";
                        arrayList3 = arrayList5;
                        map2 = map;
                        str2 = str15;
                        faui95od = null;
                    }
                    if (faui95od != null) {
                        List list3 = faui95od.whjgU;
                        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list3, 10));
                        if (ABtCvv < 16) {
                            ABtCvv = 16;
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap(ABtCvv);
                        Iterator it9 = list3.iterator();
                        while (it9.hasNext()) {
                            tjYvOs tjyvos = (tjYvOs) it9.next();
                            Integer valueOf3 = Integer.valueOf(tjyvos.f6rOkeW);
                            float[] fArr2 = tjyvos.HFMOOd6dn;
                            int Ads_i8 = tjyvos.l844Z;
                            yLL1s rinpGNjq64 = EffectDef_p54LN8d.rinpGNjq6(0, Ads_i8);
                            HashSet hashSet2 = new HashSet();
                            Iterator it10 = rinpGNjq64.iterator();
                            Iterator it11 = it9;
                            while (true) {
                                vga4y9f vga4y9fVar5 = (vga4y9f) it10;
                                str8 = str2;
                                if (vga4y9fVar5.QVd7WzeM) {
                                    Object next3 = vga4y9fVar5.next();
                                    Map map6 = map4;
                                    Iterable QsFrG = EffectDef_p54LN8d.QsFrG(EffectDef_p54LN8d.rinpGNjq6(((Number) next3).intValue(), fArr2.length), Ads_i8);
                                    if (!(QsFrG instanceof Collection) || !((Collection) QsFrG).isEmpty()) {
                                        Iterator it12 = QsFrG.iterator();
                                        while (true) {
                                            vga4y9f vga4y9fVar6 = (vga4y9f) it12;
                                            Iterator it13 = it12;
                                            if (!vga4y9fVar6.QVd7WzeM) {
                                                break;
                                            }
                                            if (fArr2[vga4y9fVar6.nextInt()] != TimelineKeyframeEngine.ezDzCv6) {
                                                hashSet2.add(next3);
                                                break;
                                            }
                                            it12 = it13;
                                        }
                                    }
                                    map4 = map6;
                                    str2 = str8;
                                }
                            }
                            linkedHashMap4.put(valueOf3, hashSet2);
                            it9 = it11;
                            str2 = str8;
                        }
                        map3 = map4;
                        str3 = str2;
                        List list4 = faui95od.f6rOkeW;
                        ArrayList arrayList11 = new ArrayList();
                        for (Object obj4 : list4) {
                            OSGXH0Fd6 oSGXH0Fd6 = (OSGXH0Fd6) obj4;
                            String str19 = oSGXH0Fd6.f6rOkeW;
                            Set set7 = set6;
                            if (!set7.contains(str19) && oSGXH0Fd6.HFMOOd6dn == TimelineKeyframeEngine.ezDzCv6) {
                                Float f3 = (Float) faui95od.ezDzCv6.get(str19);
                                if ((f3 != null ? f3.floatValue() : 0.0f) == TimelineKeyframeEngine.ezDzCv6) {
                                    Set set8 = (Set) linkedHashMap4.get(Integer.valueOf(oSGXH0Fd6.ezDzCv6));
                                    if (set8 == null) {
                                        set8 = set4;
                                    }
                                    if (!set8.contains(Integer.valueOf(Integer.parseInt(FrFCZD.Jtx7w0m(str19, ':', str19))))) {
                                        set6 = set7;
                                    }
                                }
                            }
                            arrayList11.add(obj4);
                            set6 = set7;
                        }
                        set2 = new LinkedHashSet();
                        int size5 = arrayList11.size();
                        int UI_i9 = 0;
                        while (UI_i9 < size5) {
                            Object obj5 = arrayList11.get(UI_i9);
                            UI_i9++;
                            set2.add(((OSGXH0Fd6) obj5).f6rOkeW);
                        }
                    } else {
                        map3 = map4;
                        str3 = str2;
                        set2 = null;
                    }
                    if (set2 == null) {
                        set2 = set4;
                    }
                    String str20 = "skins";
                    String str21 = "mesh";
                    if (num5 != null) {
                        int intValue2 = num5.intValue();
                        owCtUf l844Z4 = gs0LuPN.l844Z("nodes");
                        int size6 = l844Z4.f6rOkeW.size();
                        ArrayList arrayList12 = new ArrayList(size6);
                        for (int i10 = 0; i10 < size6; i10++) {
                            arrayList12.add(l844Z4.ul9uLJUM(i10));
                        }
                        int size7 = arrayList12.size();
                        int[] iArr2 = new int[size7];
                        for (int i11 = 0; i11 < size7; i11++) {
                            iArr2[i11] = -1;
                        }
                        int size8 = arrayList12.size();
                        int i12 = 0;
                        while (i12 < size8) {
                            owCtUf LyrUgTu3 = ((Gs0LuPN) arrayList12.get(i12)).LyrUgTu("children");
                            int size9 = LyrUgTu3 != null ? LyrUgTu3.f6rOkeW.size() : 0;
                            int i13 = size8;
                            for (int i14 = 0; i14 < size9; i14++) {
                                LyrUgTu3.getClass();
                                iArr2[LyrUgTu3.ezDzCv6(i14)] = i12;
                            }
                            i12++;
                            size8 = i13;
                        }
                        i2 = 3;
                        AQxJ86p36 O6GpiiET = EffectDef_lr.O6GpiiET(gs0LuPN);
                        if (O6GpiiET == null || (list = O6GpiiET.f6rOkeW) == null) {
                            hashSet = null;
                        } else {
                            hashSet = new HashSet();
                            Iterator it14 = list.iterator();
                            while (it14.hasNext()) {
                                hashSet.add(Integer.valueOf(Integer.parseInt(((Ary37) it14.next()).f6rOkeW)));
                            }
                        }
                        Set set9 = hashSet == null ? set4 : hashSet;
                        ArrayList arrayList13 = new ArrayList();
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        Iterator it15 = arrayList7.iterator();
                        it15.getClass();
                        while (it15.hasNext()) {
                            Object next4 = it15.next();
                            next4.getClass();
                            Set set10 = set2;
                            int intValue3 = ((Number) next4).intValue();
                            oeH2scV0n.f6rOkeW();
                            Gs0LuPN gs0LuPN8 = (Gs0LuPN) arrayList12.get(intValue3);
                            int i15 = intValue2;
                            if (gs0LuPN8.f6rOkeW.containsKey(str21)) {
                                Integer valueOf4 = Integer.valueOf(intValue3);
                                ArrayList arrayList14 = arrayList12;
                                Iterator it16 = it15;
                                if (gs0LuPN8.f6rOkeW.containsKey("skin")) {
                                    Integer valueOf5 = Integer.valueOf(EffectDef_Vc02bE4.efpUr(gs0LuPN8, "skin", null));
                                    Object obj6 = hashMap.get(valueOf5);
                                    if (obj6 == null) {
                                        str7 = str21;
                                        str6 = str20;
                                        Gs0LuPN ul9uLJUM2 = gs0LuPN.l844Z(str20).ul9uLJUM(EffectDef_Vc02bE4.efpUr(gs0LuPN8, "skin", null));
                                        owCtUf l844Z5 = ul9uLJUM2.l844Z("joints");
                                        ArrayList arrayList15 = l844Z5.f6rOkeW;
                                        if (ul9uLJUM2.f6rOkeW.containsKey("inverseBindMatrices")) {
                                            int efpUr3 = EffectDef_Vc02bE4.efpUr(ul9uLJUM2, "inverseBindMatrices", null);
                                            gs0LuPN3 = gs0LuPN;
                                            if (EffectDef_Vc02bE4.efpUr(yAHK1u4.VqSO4Lt(efpUr3), "componentType", null) != 5126) {
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                return null;
                                            }
                                            arrayList4 = Graphics_YAHK1u.LjzdkTaiR(yAHK1u4, efpUr3, "MAT4", 16, 24);
                                            if (arrayList4.size() != arrayList15.size()) {
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                return null;
                                            }
                                        } else {
                                            gs0LuPN3 = gs0LuPN;
                                            int size10 = arrayList15.size();
                                            ArrayList arrayList16 = new ArrayList(size10);
                                            int i16 = 0;
                                            while (i16 < size10) {
                                                arrayList16.add(new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f});
                                                i16++;
                                                size10 = size10;
                                            }
                                            arrayList4 = arrayList16;
                                        }
                                        int size11 = arrayList15.size();
                                        int[] iArr3 = new int[size11];
                                        int i17 = 0;
                                        while (i17 < size11) {
                                            int ezDzCv62 = l844Z5.ezDzCv6(i17);
                                            int i18 = size11;
                                            owCtUf owctuf4 = l844Z5;
                                            if (!((HashMap) btopmzh.wZgCypW).containsKey(Integer.valueOf(ezDzCv62))) {
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                return null;
                                            }
                                            float[] fArr3 = (float[]) arrayList4.get(i17);
                                            if (fArr3[3] != TimelineKeyframeEngine.ezDzCv6 || fArr3[7] != TimelineKeyframeEngine.ezDzCv6 || fArr3[11] != TimelineKeyframeEngine.ezDzCv6 || fArr3[15] != 1.0f) {
                                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                                return null;
                                            }
                                            int size12 = arrayList13.size();
                                            arrayList13.add(new DataModel_yluye(Integer.valueOf(ezDzCv62), fArr3));
                                            iArr3[i17] = size12;
                                            i17++;
                                            size11 = i18;
                                            l844Z5 = owctuf4;
                                            arrayList4 = arrayList4;
                                        }
                                        hashMap.put(valueOf5, iArr3);
                                        obj6 = iArr3;
                                    } else {
                                        str6 = str20;
                                        str7 = str21;
                                        gs0LuPN3 = gs0LuPN;
                                    }
                                    iArr = (int[]) obj6;
                                } else {
                                    int[] iArr4 = {arrayList13.size()};
                                    arrayList13.add(new DataModel_yluye(Integer.valueOf(intValue3), new float[]{1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f}));
                                    str6 = str20;
                                    str7 = str21;
                                    gs0LuPN3 = gs0LuPN;
                                    iArr = iArr4;
                                }
                                hashMap2.put(valueOf4, iArr);
                                intValue2 = i15;
                                set2 = set10;
                                it15 = it16;
                                arrayList12 = arrayList14;
                                str21 = str7;
                                str20 = str6;
                                gs0LuPN = gs0LuPN3;
                            } else {
                                intValue2 = i15;
                                set2 = set10;
                            }
                        }
                        set3 = set2;
                        str4 = str20;
                        str5 = str21;
                        int i19 = intValue2;
                        gs0LuPN2 = gs0LuPN;
                        ArrayList arrayList17 = arrayList12;
                        int size13 = arrayList13.size();
                        if (1 > size13 || size13 >= 4097) {
                            Analytics_hLre3N.wZgCypW("GPU joint palette exceeds 4096 joints");
                            return null;
                        }
                        HashSet hashSet3 = new HashSet();
                        ArrayList arrayList18 = new ArrayList(vughN.nRQYckxJL(arrayList13, 10));
                        int size14 = arrayList13.size();
                        int i20 = 0;
                        while (i20 < size14) {
                            Object obj7 = arrayList13.get(i20);
                            i20++;
                            arrayList18.add(Integer.valueOf(((Number) ((DataModel_yluye) obj7).ADIKda).intValue()));
                        }
                        ArrayList UwABhz = BVWVeKmIb.UwABhz(set9, arrayList18);
                        int size15 = UwABhz.size();
                        int DataModel_i21 = 0;
                        while (DataModel_i21 < size15) {
                            Object obj8 = UwABhz.get(DataModel_i21);
                            DataModel_i21++;
                            for (int intValue4 = ((Number) obj8).intValue(); intValue4 >= 0 && hashSet3.add(Integer.valueOf(intValue4)); intValue4 = iArr2[intValue4]) {
                            }
                        }
                        ArrayList arrayList19 = new ArrayList();
                        int size16 = arrayList7.size();
                        int i22 = 0;
                        while (i22 < size16) {
                            Object obj9 = arrayList7.get(i22);
                            i22++;
                            if (hashSet3.contains(Integer.valueOf(((Number) obj9).intValue()))) {
                                arrayList19.add(obj9);
                            }
                        }
                        HashSet i7GiwZz = BVWVeKmIb.i7GiwZz(arrayList19);
                        Iterator it17 = hashSet3.iterator();
                        it17.getClass();
                        while (it17.hasNext()) {
                            Object next5 = it17.next();
                            next5.getClass();
                            EffectDef_rFNUJbAal.IexGxNR(i7GiwZz, iArr2, arrayList19, ((Number) next5).intValue(), 0);
                        }
                        Integer valueOf6 = Integer.valueOf(i19);
                        ArrayList arrayList20 = new ArrayList();
                        for (Object obj10 : iterable3) {
                            tjYvOs tjyvos2 = (tjYvOs) obj10;
                            if (!tjyvos2.whjgU.equals("weights") && hashSet3.contains(Integer.valueOf(tjyvos2.f6rOkeW))) {
                                arrayList20.add(obj10);
                            }
                        }
                        Map singletonMap = Collections.singletonMap(valueOf6, arrayList20);
                        singletonMap.getClass();
                        yluyeVar = new DataModel_yluye(new F6ohoFf(arrayList17, arrayList19, iArr2, singletonMap, arrayList13, set9, 96), hashMap2);
                    } else {
                        set3 = set2;
                        str4 = "skins";
                        str5 = "mesh";
                        gs0LuPN2 = gs0LuPN;
                        i2 = 3;
                        yluyeVar = null;
                    }
                    if (yluyeVar != null) {
                        dlg4i3.invoke(yluyeVar.ADIKda);
                    }
                    Object obj11 = btopmzh.ETXmI;
                    if (yluyeVar == null || (f6ohoFf = (F6ohoFf) yluyeVar.ADIKda) == null) {
                        fArr = null;
                    } else {
                        if (num5 == null) {
                            Analytics_hLre3N.wZgCypW("Required value was null.");
                            return null;
                        }
                        fArr = new GIicG(f6ohoFf, num5.intValue()).ul9uLJUM(Ads_z4 ? ((PoseTrack_p9iBoa4Xc) obj11).whjgU : 0.0f, map3, isrlw8zyg);
                    }
                    Gs0LuPN gs0LuPN9 = gs0LuPN2;
                    owCtUf l844Z6 = gs0LuPN9.l844Z(str3);
                    ArrayList arrayList21 = l844Z6.f6rOkeW;
                    Iterator it18 = arrayList7.iterator();
                    it18.getClass();
                    long j = 0;
                    while (it18.hasNext()) {
                        Object next6 = it18.next();
                        next6.getClass();
                        int intValue5 = ((Number) next6).intValue();
                        oeH2scV0n.f6rOkeW();
                        owCtUf owctuf5 = owctuf;
                        Gs0LuPN ul9uLJUM3 = owctuf5.ul9uLJUM(intValue5);
                        String str22 = str5;
                        if (ul9uLJUM3.f6rOkeW.containsKey(str22)) {
                            int efpUr4 = EffectDef_Vc02bE4.efpUr(ul9uLJUM3, str22, null);
                            if (efpUr4 < 0 || efpUr4 >= arrayList21.size()) {
                                Analytics_hLre3N.wZgCypW("Failed requirement.");
                                return null;
                            }
                            String str23 = str13;
                            owCtUf l844Z7 = l844Z6.ul9uLJUM(efpUr4).l844Z(str23);
                            int size17 = l844Z7.f6rOkeW.size();
                            Object obj12 = obj11;
                            int i23 = 0;
                            while (i23 < size17) {
                                ArrayList arrayList22 = arrayList21;
                                Gs0LuPN ul9uLJUM4 = l844Z7.ul9uLJUM(i23);
                                int i24 = i23;
                                DataModel_yluye yluyeVar3 = yluyeVar;
                                Net_bTOPMZH btopmzh2 = btopmzh;
                                Integer num7 = num6;
                                owCtUf owctuf6 = l844Z6;
                                if (EffectDef_Vc02bE4.efpUr(ul9uLJUM4, "mode", num7) != 4) {
                                    EffectDef_mkhcLAB.Je7HgT("primitive mode " + EffectDef_Vc02bE4.efpUr(ul9uLJUM4, "mode", num7) + " (TRIANGLES required)");
                                    throw null;
                                }
                                Gs0LuPN UgSSdblux = ul9uLJUM4.UgSSdblux("attributes");
                                Iterator it19 = it18;
                                if (!UgSSdblux.f6rOkeW.containsKey("POSITION")) {
                                    Gs0LuPN wZgCypW2 = ul9uLJUM4.wZgCypW(str);
                                    if (wZgCypW2 != null && wZgCypW2.f6rOkeW.containsKey("KHR_draco_mesh_compression")) {
                                        throw new ryLm9ErVE(ODAl9zR2E.ETXmI, null, new VF0DVqz("KHR_draco_mesh_compression without uncompressed fallback", null, null), 2);
                                    }
                                }
                                if (ul9uLJUM4.f6rOkeW.containsKey("indices")) {
                                    num2 = null;
                                    efpUr = EffectDef_Vc02bE4.efpUr(ul9uLJUM4, "indices", null);
                                } else {
                                    num2 = null;
                                    efpUr = EffectDef_Vc02bE4.efpUr(UgSSdblux, "POSITION", null);
                                }
                                int efpUr5 = EffectDef_Vc02bE4.efpUr(yAHK1u4.VqSO4Lt(efpUr), "count", num2);
                                if (efpUr5 <= 0 || efpUr5 % 3 != 0) {
                                    Analytics_hLre3N.wZgCypW("Failed requirement.");
                                    return null;
                                }
                                j += efpUr5 / 3;
                                i23 = i24 + 1;
                                l844Z6 = owctuf6;
                                btopmzh = btopmzh2;
                                it18 = it19;
                                num6 = num7;
                                arrayList21 = arrayList22;
                                yluyeVar = yluyeVar3;
                            }
                            owctuf = owctuf5;
                            str13 = str23;
                            str5 = str22;
                            obj11 = obj12;
                        } else {
                            owctuf = owctuf5;
                            str13 = str13;
                            str5 = str22;
                        }
                    }
                    String str24 = str13;
                    Object obj13 = obj11;
                    ArrayList arrayList23 = arrayList21;
                    DataModel_yluye yluyeVar4 = yluyeVar;
                    Net_bTOPMZH btopmzh3 = btopmzh;
                    owCtUf owctuf7 = l844Z6;
                    owCtUf owctuf8 = owctuf;
                    rQxAQQ rqxaqq3 = rqxaqq;
                    rQxAQQ.f6rOkeW(j, rqxaqq3.whjgU, "triangles");
                    DataModel_fWKegs fwkegs = new DataModel_fWKegs();
                    ArrayList arrayList24 = new ArrayList();
                    lPmhInb lpmhinb = new lPmhInb(i2, (byte) 0);
                    lpmhinb.whjgU = new int[1024];
                    Graphics_YAHK1u yAHK1u5 = yAHK1u4;
                    ArrayList arrayList25 = new ArrayList();
                    int size18 = arrayList7.size();
                    int i25 = 0;
                    while (i25 < size18) {
                        rQxAQQ rqxaqq4 = rqxaqq3;
                        int i26 = size18;
                        owCtUf owctuf9 = owctuf8;
                        ezDzCv6(oeH2scV0n, owctuf9, yluyeVar4, btopmzh3, owctuf7, yAHK1u5, z8, fwkegs, rqxaqq4, set3, z15, Ads_z4, arrayList3, map2, lpmhinb, arrayList25, fArr, arrayList24, ((Number) arrayList7.get(i25)).intValue());
                        owctuf8 = owctuf9;
                        rqxaqq3 = rqxaqq4;
                        yAHK1u5 = yAHK1u5;
                        i25++;
                        arrayList7 = arrayList7;
                        obj13 = obj13;
                        gs0LuPN9 = gs0LuPN9;
                        str24 = str24;
                        arrayList25 = arrayList25;
                        size18 = i26;
                    }
                    String str25 = str24;
                    Object obj14 = obj13;
                    String str26 = str4;
                    ArrayList arrayList26 = arrayList3;
                    oc864eBag u7AVZt5 = EffectDef_VVuLd.u7AVZt5(new oc864eBag(arrayList24, Arrays.copyOf(lpmhinb.whjgU, lpmhinb.ezDzCv6), arrayList25), arrayList26, oeH2scV0n, rqxaqq3);
                    owCtUf LyrUgTu4 = gs0LuPN9.LyrUgTu("animations");
                    if ((LyrUgTu4 != null ? LyrUgTu4.f6rOkeW.size() : 0) <= 0) {
                        owCtUf LyrUgTu5 = gs0LuPN9.LyrUgTu(str26);
                        if ((LyrUgTu5 != null ? LyrUgTu5.f6rOkeW.size() : 0) <= 0) {
                            Iterable rinpGNjq65 = EffectDef_p54LN8d.rinpGNjq6(0, arrayList23.size());
                            if (!(rinpGNjq65 instanceof Collection) || !((Collection) rinpGNjq65).isEmpty()) {
                                Iterator it20 = rinpGNjq65.iterator();
                                loop24: while (true) {
                                    vga4y9f vga4y9fVar7 = (vga4y9f) it20;
                                    if (!vga4y9fVar7.QVd7WzeM) {
                                        break;
                                    }
                                    String str27 = str25;
                                    owCtUf l844Z8 = owctuf7.ul9uLJUM(vga4y9fVar7.nextInt()).l844Z(str27);
                                    Iterable rinpGNjq66 = EffectDef_p54LN8d.rinpGNjq6(0, l844Z8.f6rOkeW.size());
                                    if (!(rinpGNjq66 instanceof Collection) || !((Collection) rinpGNjq66).isEmpty()) {
                                        Iterator it21 = rinpGNjq66.iterator();
                                        do {
                                            vga4y9fVar = (vga4y9f) it21;
                                            if (vga4y9fVar.QVd7WzeM) {
                                            }
                                        } while (!l844Z8.ul9uLJUM(vga4y9fVar.nextInt()).f6rOkeW.containsKey("targets"));
                                    }
                                    str25 = str27;
                                }
                            }
                            return new PoseTrack_pMMw90wy(u7AVZt5, arrayList26, ADIKda, null, set4, (PoseTrack_p9iBoa4Xc) obj14, 8);
                        }
                    }
                    set4 = MediaCodec_L8WylxF6.O6GpiiET(lEOFs2qQn.ADIKda);
                    return new PoseTrack_pMMw90wy(u7AVZt5, arrayList26, ADIKda, null, set4, (PoseTrack_p9iBoa4Xc) obj14, 8);
                }
                Integer num8 = num4;
                int nextInt = vga4y9fVar4.nextInt();
                LyrUgTu.getClass();
                dLG4I dlg4i5 = kdoVZ2;
                Gs0LuPN ul9uLJUM5 = LyrUgTu.ul9uLJUM(nextInt);
                owCtUf owctuf10 = LyrUgTu;
                Gs0LuPN wZgCypW3 = ul9uLJUM5.wZgCypW("pbrMetallicRoughness");
                if (wZgCypW3 == null) {
                    wZgCypW3 = new Gs0LuPN();
                }
                Gs0LuPN gs0LuPN10 = wZgCypW3;
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                Gs0LuPN JDp16 = EffectDef_t4.JDp16(ul9uLJUM5);
                if (JDp16 == null) {
                    EffectDef_t4.u7AVZt5(linkedHashMap5, gs0LuPN10, "metallicFactor", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    EffectDef_t4.u7AVZt5(linkedHashMap5, gs0LuPN10, "roughnessFactor", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                    gs0LuPN4 = gs0LuPN10;
                    gs0LuPN5 = ul9uLJUM5;
                    str9 = str12;
                    str10 = str11;
                    dlg4i2 = kdoVZ;
                    linkedHashMap = linkedHashMap5;
                } else {
                    dlg4i2 = kdoVZ;
                    gs0LuPN4 = gs0LuPN10;
                    gs0LuPN5 = ul9uLJUM5;
                    linkedHashMap = linkedHashMap5;
                    str9 = str12;
                    str10 = str11;
                    float ETXmI = (float) JDp16.ETXmI("glossinessFactor", 1.0d);
                    if (Math.abs(ETXmI) > Float.MAX_VALUE || TimelineKeyframeEngine.ezDzCv6 > ETXmI || ETXmI > 1.0f) {
                        break;
                    }
                    linkedHashMap.put("metallicFactor", Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
                    linkedHashMap.put("roughnessFactor", Float.valueOf(JDp16.f6rOkeW.containsKey("specularGlossinessTexture") ? 0.5f : 1.0f - ETXmI));
                }
                LinkedHashMap linkedHashMap6 = linkedHashMap;
                EffectDef_t4.u7AVZt5(linkedHashMap6, gs0LuPN5, "alphaCutoff", 0.5f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                Gs0LuPN gs0LuPN11 = gs0LuPN5;
                if (JDp16 == null) {
                    EffectDef_t4.kYyJL6z(linkedHashMap6, gs0LuPN4, "baseColorFactor", 4, 1.0f, "baseColorFactor");
                } else {
                    EffectDef_t4.kYyJL6z(linkedHashMap6, JDp16, "diffuseFactor", 4, 1.0f, "baseColorFactor");
                }
                EffectDef_t4.kYyJL6z(linkedHashMap6, gs0LuPN11, "emissiveFactor", 3, TimelineKeyframeEngine.ezDzCv6, "emissiveFactor");
                Gs0LuPN wZgCypW4 = gs0LuPN11.wZgCypW("extensions");
                if (wZgCypW4 != null && (wZgCypW = wZgCypW4.wZgCypW("KHR_materials_emissive_strength")) != null) {
                    EffectDef_t4.u7AVZt5(linkedHashMap6, wZgCypW, "emissiveStrength", 1.0f, TimelineKeyframeEngine.ezDzCv6, Float.MAX_VALUE);
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                ArrayList wDcZsq3 = EffectDef_t4.wDcZsq(gs0LuPN11);
                int size19 = wDcZsq3.size();
                int i27 = 0;
                while (i27 < size19) {
                    Object obj15 = wDcZsq3.get(i27);
                    int i28 = i27 + 1;
                    RZbEWM rZbEWM2 = (RZbEWM) obj15;
                    String str28 = rZbEWM2.f6rOkeW;
                    ArrayList arrayList27 = wDcZsq3;
                    Gs0LuPN gs0LuPN12 = rZbEWM2.whjgU;
                    String str29 = rZbEWM2.ezDzCv6;
                    int i29 = size19;
                    owCtUf l844Z9 = gs0LuPN7.l844Z("textures");
                    int efpUr6 = EffectDef_Vc02bE4.efpUr(gs0LuPN12, "index", null);
                    if (efpUr6 < 0) {
                        pmmw90wy = null;
                        break loop0;
                    }
                    if (efpUr6 >= l844Z9.f6rOkeW.size()) {
                        pmmw90wy = null;
                        break loop0;
                    }
                    Gs0LuPN ul9uLJUM6 = l844Z9.ul9uLJUM(efpUr6);
                    LinkedHashMap linkedHashMap8 = ul9uLJUM6.f6rOkeW;
                    if (!linkedHashMap8.containsKey("source")) {
                        yAHK1u = yAHK1u2;
                        Gs0LuPN wZgCypW5 = ul9uLJUM6.wZgCypW("extensions");
                        if (wZgCypW5 == null) {
                            break loop0;
                        }
                        f = valueOf;
                        Gs0LuPN wZgCypW6 = wZgCypW5.wZgCypW("EXT_texture_webp");
                        if (wZgCypW6 == null) {
                            break loop0;
                        }
                        efpUr2 = EffectDef_Vc02bE4.efpUr(wZgCypW6, "source", null);
                    } else {
                        yAHK1u = yAHK1u2;
                        efpUr2 = EffectDef_Vc02bE4.efpUr(ul9uLJUM6, "source", null);
                        f = valueOf;
                    }
                    String pCMOplmOO2 = lwH0w.pCMOplmOO(efpUr2, "image_");
                    if (!keySet.contains(pCMOplmOO2)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        return null;
                    }
                    Gs0LuPN j8bBm6Bc2 = EffectDef_t4.j8bBm6Bc(gs0LuPN12);
                    if (j8bBm6Bc2 != null) {
                        EffectDef_t4.Nz1TwXGk(j8bBm6Bc2);
                    }
                    Gs0LuPN j8bBm6Bc3 = EffectDef_t4.j8bBm6Bc(gs0LuPN12);
                    int efpUr7 = (j8bBm6Bc3 == null || !j8bBm6Bc3.f6rOkeW.containsKey("texCoord")) ? EffectDef_Vc02bE4.efpUr(gs0LuPN12, "texCoord", 0) : EffectDef_Vc02bE4.efpUr(j8bBm6Bc3, "texCoord", null);
                    if (efpUr7 < 0 || efpUr7 >= 2) {
                        break loop0;
                    }
                    if (linkedHashMap8.containsKey("sampler")) {
                        owCtUf l844Z10 = gs0LuPN7.l844Z("samplers");
                        int efpUr8 = EffectDef_Vc02bE4.efpUr(ul9uLJUM6, "sampler", null);
                        if (efpUr8 < 0 || efpUr8 >= l844Z10.f6rOkeW.size()) {
                            break loop0;
                        }
                        gs0LuPN6 = l844Z10.ul9uLJUM(efpUr8);
                    } else {
                        gs0LuPN6 = new Gs0LuPN();
                    }
                    linkedHashMap7.put(str28, new tvAmOQAiJ(pCMOplmOO2, efpUr7, str29, EffectDef_Vc02bE4.efpUr(gs0LuPN6, "wrapS", 10497), EffectDef_Vc02bE4.efpUr(gs0LuPN6, "wrapT", 10497), EffectDef_Vc02bE4.efpUr(gs0LuPN6, "minFilter", 9987), EffectDef_Vc02bE4.efpUr(gs0LuPN6, "magFilter", 9729)));
                    wDcZsq3 = arrayList27;
                    i27 = i28;
                    size19 = i29;
                    yAHK1u2 = yAHK1u;
                    valueOf = f;
                }
                Float f4 = valueOf;
                Graphics_YAHK1u yAHK1u6 = yAHK1u2;
                Gs0LuPN wZgCypW7 = gs0LuPN11.wZgCypW("normalTexture");
                if (wZgCypW7 != null) {
                    EffectDef_t4.u7AVZt5(linkedHashMap6, wZgCypW7, "scale", 1.0f, -1000.0f, 1000.0f);
                }
                Gs0LuPN wZgCypW8 = gs0LuPN11.wZgCypW("occlusionTexture");
                if (wZgCypW8 != null) {
                    EffectDef_t4.u7AVZt5(linkedHashMap6, wZgCypW8, "strength", 1.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                }
                String pCMOplmOO3 = lwH0w.pCMOplmOO(nextInt, "g");
                String rj2oTU = gs0LuPN11.rj2oTU("name", "");
                Gs0LuPN wZgCypW9 = gs0LuPN11.wZgCypW("extensions");
                arrayList.add(new kwxop(pCMOplmOO3, rj2oTU, (wZgCypW9 == null || !wZgCypW9.f6rOkeW.containsKey("KHR_materials_unlit")) ? "standard" : "unlit", linkedHashMap6, linkedHashMap7, gs0LuPN11.rj2oTU("alphaMode", "OPAQUE"), gs0LuPN11.QVd7WzeM("doubleSided", false)));
                z5 = z7;
                it = it5;
                LyrUgTu = owctuf10;
                str11 = str10;
                num4 = num8;
                yAHK1u2 = yAHK1u6;
                valueOf = f4;
                kdoVZ2 = dlg4i5;
                kdoVZ = dlg4i2;
                str12 = str9;
            }
        }
        z5 = false;
        rQxAQQ rqxaqq22 = rQxAQQ.pCMOplmOO;
        long size20 = (LyrUgTu == null ? LyrUgTu.f6rOkeW.size() : 0) + (!z5 ? 1L : 0L);
        rqxaqq22.getClass();
        String str132 = "primitives";
        Set set62 = set5;
        rQxAQQ.f6rOkeW(size20, 64L, "materials");
        yLL1s rinpGNjq632 = EffectDef_p54LN8d.rinpGNjq6(0, LyrUgTu == null ? LyrUgTu.f6rOkeW.size() : 0);
        arrayList = new ArrayList(vughN.nRQYckxJL(rinpGNjq632, 10));
        it = rinpGNjq632.iterator();
        loop0: while (true) {
            vga4y9f vga4y9fVar42 = (vga4y9f) it;
            z6 = vga4y9fVar42.QVd7WzeM;
            z7 = z5;
            Iterator it52 = it;
            String str142 = "extensions";
            if (z6) {
            }
            arrayList.add(new kwxop(pCMOplmOO3, rj2oTU, (wZgCypW9 == null || !wZgCypW9.f6rOkeW.containsKey("KHR_materials_unlit")) ? "standard" : "unlit", linkedHashMap6, linkedHashMap7, gs0LuPN11.rj2oTU("alphaMode", "OPAQUE"), gs0LuPN11.QVd7WzeM("doubleSided", false)));
            z5 = z7;
            it = it52;
            LyrUgTu = owctuf10;
            str11 = str10;
            num4 = num8;
            yAHK1u2 = yAHK1u6;
            valueOf = f4;
            kdoVZ2 = dlg4i5;
            kdoVZ = dlg4i2;
            str12 = str9;
        }
    }
}
