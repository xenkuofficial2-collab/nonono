package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class b70gUx implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ b70gUx(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0270 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r4v0, types: [Skjdi] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [kLxXXB] */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        String str;
        kLxXXB klxxxb;
        Object obj;
        int i = this.ADIKda;
        int i2 = 0;
        ?? r4 = 0;
        MLInfer_qojzka qojzkaVar = null;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.QVd7WzeM;
        Object obj3 = this.AAWjF6fH;
        switch (i) {
            case 0:
                rEyZdt6 reyzdt6 = (rEyZdt6) obj3;
                vcdmTr vcdmtr = (vcdmTr) obj2;
                if (!((Boolean) reyzdt6.ul9uLJUM.getValue()).booleanValue() || reyzdt6.f6rOkeW() != null) {
                    String str2 = (String) reyzdt6.f6rOkeW.getValue();
                    Integer valueOf = Integer.valueOf(reyzdt6.whjgU());
                    DataModel_V5wTnZ v5wTnZ = reyzdt6.ezDzCv6;
                    if (!((Boolean) reyzdt6.ul9uLJUM.getValue()).booleanValue() || (str = reyzdt6.f6rOkeW()) == null) {
                        str = (String) v5wTnZ.getValue();
                    }
                    vcdmtr.l844Z(str2, valueOf, str, (String) reyzdt6.HFMOOd6dn.getValue());
                }
                return rHta768t;
            case 1:
                rEyZdt6 reyzdt62 = (rEyZdt6) obj3;
                String str3 = (String) obj2;
                reyzdt62.getClass();
                str3.getClass();
                reyzdt62.ezDzCv6.setValue(str3);
                reyzdt62.ul9uLJUM.setValue(Boolean.FALSE);
                return rHta768t;
            case 2:
                ((DataModel_EyVXRY) obj3).ADIKda = ((OeH2scV0n) obj2).f6rOkeW();
                return rHta768t;
            case 3:
                ((A9rhusi3U) obj3).qLct9R1Ik(obj2);
                return rHta768t;
            case 4:
                vgsq4 vgsq4Var = (vgsq4) obj3;
                T77YT68 t77yt68 = (T77YT68) obj2;
                vgsq4Var.JDp16 = vgsq4Var.nccOKIk2y.f6rOkeW(t77yt68.ADIKda.l844Z(), t77yt68.getLayoutDirection(), t77yt68);
                return rHta768t;
            case 5:
                TYxuuP tYxuuP = (TYxuuP) obj3;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj2;
                if (!daAp3zg.whjgU(tYxuuP.whjgU, ((TYxuuP) bcoboemnl.getValue()).whjgU) || !EffectDef_kpF3wsvz.efpUr(tYxuuP.ezDzCv6, ((TYxuuP) bcoboemnl.getValue()).ezDzCv6)) {
                    bcoboemnl.setValue(tYxuuP);
                }
                return rHta768t;
            case 6:
                PoseTrack_Q0Ig1 q0Ig1 = (PoseTrack_Q0Ig1) obj3;
                Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) obj2;
                if (q0Ig1 == null) {
                    return zmx3Uz2p;
                }
                DataModel_ku1nCC8J ku1ncc8j = q0Ig1.ezDzCv6;
                boolean isEmpty = ku1ncc8j.isEmpty();
                Zmx3Uz2p zmx3Uz2p2 = q0Ig1.whjgU;
                if (!isEmpty) {
                    LyXbhUk lyXbhUk = new LyXbhUk(zmx3Uz2p2);
                    int size = ku1ncc8j.size();
                    while (i2 < size) {
                        ((dLG4I) ku1ncc8j.get(i2)).invoke(lyXbhUk);
                        i2++;
                    }
                    zmx3Uz2p2 = lyXbhUk.whjgU;
                }
                q0Ig1.whjgU = zmx3Uz2p2;
                return zmx3Uz2p2 == null ? zmx3Uz2p : zmx3Uz2p2;
            case 7:
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj3, null, null, new zwumbVBFQ((Y1pAmPwcu) obj2, r4, i2), 3);
                return Boolean.TRUE;
            case 8:
                ((dLG4I) obj3).invoke((ZrjUVK) obj2);
                return rHta768t;
            case 9:
                ((bcOBOeMNL) obj2).setValue(((zFgK768Tb) obj3).f6rOkeW);
                return rHta768t;
            case 10:
                PoseTrack_A9wpCYS a9wpCYS = ((WIsvMq74b) obj3).ADIKda;
                C5oBVE c5oBVE = a9wpCYS.ezDzCv6;
                boolean Ads_z = a9wpCYS.YjE2wtb2;
                List list = iSrlW8ZYG.ADIKda;
                if (!Ads_z) {
                    return list;
                }
                qilMAlM7 pCMOplmOO = c5oBVE.pCMOplmOO();
                int i3 = 0;
                while (i3 < c5oBVE.AAWjF6fH) {
                    try {
                        if (pCMOplmOO.ETXmI(i3)) {
                            Object LyrUgTu = pCMOplmOO.LyrUgTu(i3);
                            if (LyrUgTu != obj2) {
                                SAcSWdf sAcSWdf = LyrUgTu instanceof SAcSWdf ? (SAcSWdf) LyrUgTu : null;
                                if ((sAcSWdf != null ? sAcSWdf.f6rOkeW : null) == obj2) {
                                }
                            }
                            kLxXXB klxxxb2 = new kLxXXB(i3, null);
                            pCMOplmOO.ezDzCv6();
                            klxxxb = klxxxb2;
                            if (klxxxb == null) {
                                return list;
                            }
                            int i4 = klxxxb.f6rOkeW;
                            Integer num = klxxxb.whjgU;
                            if (a9wpCYS.YjE2wtb2) {
                                qilMAlM7 pCMOplmOO2 = c5oBVE.pCMOplmOO();
                                try {
                                    List bZnQgG = ModelVideoImportPipeline.bZnQgG(pCMOplmOO2, i4, num);
                                    pCMOplmOO2.ezDzCv6();
                                    list = bZnQgG;
                                } finally {
                                }
                            }
                            return BVWVeKmIb.UwABhz(a9wpCYS.BeCsUfuE(), list);
                        }
                        int[] iArr = pCMOplmOO.whjgU;
                        int i5 = i3 + 1;
                        int whjgU = (i5 < pCMOplmOO.ezDzCv6 ? iArr[(i5 * 5) + 4] : pCMOplmOO.l844Z) - KP7JerG8.whjgU(i3, iArr);
                        for (int i6 = 0; i6 < whjgU; i6++) {
                            Object pCMOplmOO3 = pCMOplmOO.pCMOplmOO(i3, i6);
                            if (pCMOplmOO3 != obj2) {
                                SAcSWdf sAcSWdf2 = pCMOplmOO3 instanceof SAcSWdf ? (SAcSWdf) pCMOplmOO3 : null;
                                if ((sAcSWdf2 != null ? sAcSWdf2.f6rOkeW : null) != obj2) {
                                }
                            }
                            r4 = new kLxXXB(i3, Integer.valueOf(i6));
                            if (klxxxb == null) {
                            }
                        }
                        i3 = i5;
                    } finally {
                    }
                }
                if (klxxxb == null) {
                }
            case 11:
                ((GLRender_qcMlACWN) obj3).y5Wb1RRUB(((wrznDVW) obj2).f6rOkeW, "piece/plane budget; remaining planes use PointUnit order");
                return rHta768t;
            case 12:
                GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) obj3;
                qcmlacwn.rhcemTaC.add((wd8jH) obj2);
                qcmlacwn.whjgU.f6rOkeW();
                return rHta768t;
            case 13:
                ((IBgmF) obj3).ul9uLJUM.invoke((NBD6W1) obj2);
                return rHta768t;
            case 14:
                return new Lk9JHt1hY(EffectDef_AzTh91e.EdgpIq(((HwvrvC6) obj3).pCMOplmOO((HCC68jVF) ((OeH2scV0n) obj2).f6rOkeW())));
            case 15:
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj2;
                EffectDef_IbZHUkiv.ADIKda = (jpJVk) obj3;
                rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                return rHta768t;
            case 16:
                ((dLG4I) obj3).invoke((F8Zhz) obj2);
                return rHta768t;
            case 17:
                ((FPKWETiy) obj3).whjgU.invoke(((jpJVk) obj2).ezDzCv6());
                return rHta768t;
            case 18:
                puAd90CU puad90cu = (puAd90CU) obj3;
                if (!((Boolean) ((bcOBOeMNL) obj2).getValue()).booleanValue()) {
                    puad90cu.f6rOkeW(new String[]{"image/*"});
                }
                return rHta768t;
            case 19:
                ((lxAbHO9) obj3).f6rOkeW.setValue(((ziZyFV) obj2).f6rOkeW);
                return rHta768t;
            case 20:
                ((bcOBOeMNL) obj2).setValue(((ziZyFV) obj3).f6rOkeW);
                return rHta768t;
            case 21:
                ((bcOBOeMNL) obj2).setValue((Ixl3hV35m) obj3);
                return rHta768t;
            case 22:
                ((ljNPIuUHy) obj3).l844Z.setValue(((Z0ijdx5D) obj2).f6rOkeW);
                return rHta768t;
            case 23:
                ((bcOBOeMNL) obj2).setValue(((Z0ijdx5D) obj3).f6rOkeW);
                return rHta768t;
            case 24:
                ((ljNPIuUHy) obj3).UgSSdblux.setValue(((WTz79Z) obj2).f6rOkeW);
                return rHta768t;
            case 25:
                ((bcOBOeMNL) obj2).setValue(new OutvTNiR((PoseTrack_YF7Lw) obj3));
                return rHta768t;
            case 26:
                ((bcOBOeMNL) obj2).setValue(((clnTCv2M) obj3).rYUmK0mzt());
                return rHta768t;
            case 27:
                hwENHFgmw hwenhfgmw = (hwENHFgmw) obj3;
                dLG4I dlg4i = (dLG4I) obj2;
                a6JIQ8tgD whjgU2 = hwenhfgmw.whjgU();
                if (whjgU2 != null) {
                    hwenhfgmw.f6rOkeW.setValue(null);
                    dlg4i.invoke(whjgU2.ezDzCv6);
                }
                return rHta768t;
            case 28:
                tVNqZI tvnqzi = (tVNqZI) obj3;
                nQ7HfUn nq7hfun = (nQ7HfUn) obj2;
                MLInfer_qojzka l844Z = tvnqzi.l844Z();
                if (l844Z != null) {
                    String str4 = nq7hfun.f6rOkeW;
                    str4.getClass();
                    List list2 = l844Z.f6rOkeW;
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (EffectDef_kpF3wsvz.efpUr(((nQ7HfUn) obj).f6rOkeW, str4)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    nQ7HfUn nq7hfun2 = (nQ7HfUn) obj;
                    if (nq7hfun2 == null) {
                        qojzkaVar = l844Z;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : list2) {
                            if (!EffectDef_kpF3wsvz.efpUr(((nQ7HfUn) obj4).f6rOkeW, str4)) {
                                arrayList.add(obj4);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                        int size2 = arrayList.size();
                        while (i2 < size2) {
                            Object obj5 = arrayList.get(i2);
                            i2++;
                            nQ7HfUn nq7hfun3 = (nQ7HfUn) obj5;
                            if (EffectDef_kpF3wsvz.efpUr(nq7hfun3.ezDzCv6, str4)) {
                                nq7hfun3 = nQ7HfUn.f6rOkeW(nq7hfun3, null, nq7hfun2.ezDzCv6, null, 11);
                            }
                            arrayList2.add(nq7hfun3);
                        }
                        qojzkaVar = new MLInfer_qojzka(arrayList2, l844Z.whjgU);
                    }
                }
                tvnqzi.AAWjF6fH(qojzkaVar);
                tvnqzi.QVd7WzeM(nq7hfun.ezDzCv6);
                return rHta768t;
            default:
                tVNqZI tvnqzi2 = (tVNqZI) obj3;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj2;
                VyuNBw vyuNBw = Ac1xaIjt9.f6rOkeW;
                A77b6Fzh a77b6Fzh = vyuNBw instanceof A77b6Fzh ? (A77b6Fzh) vyuNBw : null;
                if (a77b6Fzh != null && !tvnqzi2.ezDzCv6()) {
                    int i7 = tvnqzi2.ETXmI + 1;
                    tvnqzi2.ETXmI = i7;
                    tvnqzi2.HFMOOd6dn(true);
                    tvnqzi2.HFMOOd6dn.setValue(Boolean.FALSE);
                    tvnqzi2.QVd7WzeM = EffectDef_kpF3wsvz.udFZ2CUi(tvnqzi2.f6rOkeW, null, null, new YVRktTv(tvnqzi2, i7, a77b6Fzh, ecfmv, (Skjdi) null, 1), 3);
                }
                return rHta768t;
        }
    }
}
