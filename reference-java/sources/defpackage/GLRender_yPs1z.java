package defpackage;

import android.opengl.GLES20;
import java.Ads_io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_yPs1z implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Serializable K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object rGxYDgGQl;
    public final /* synthetic */ Object rj2oTU;
    public final /* synthetic */ Serializable wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ GLRender_yPs1z(SNWLJ2D snwlj2d, wrznDVW wrzndvw, BiWD0 biWD0, N1fObMQ n1fObMQ, R33OqMyX r33OqMyX, String str, NVU1I76T nvu1i76t, Timeline_DK9QFO dk9qfo, AQxJ86p36 aQxJ86p36, String str2, DataModel_ku1nCC8J ku1ncc8j) {
        this.AAWjF6fH = snwlj2d;
        this.QVd7WzeM = wrzndvw;
        this.ETXmI = biWD0;
        this.yzolvGg = n1fObMQ;
        this.LyrUgTu = r33OqMyX;
        this.wZgCypW = str;
        this.VqSO4Lt = nvu1i76t;
        this.qLct9R1Ik = dk9qfo;
        this.rj2oTU = aQxJ86p36;
        this.K9OlLG = str2;
        this.rGxYDgGQl = ku1ncc8j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        PoseTrack_gUo9vfan guo9vfan;
        List list;
        AQxJ86p36 aQxJ86p36;
        PoseTrack_gUo9vfan guo9vfan2;
        List list2;
        AQxJ86p36 aQxJ86p362;
        int i;
        int i2 = this.ADIKda;
        Object obj = this.rGxYDgGQl;
        Object obj2 = this.rj2oTU;
        Object obj3 = this.qLct9R1Ik;
        Object obj4 = this.VqSO4Lt;
        Serializable serializable = this.K9OlLG;
        Serializable serializable2 = this.wZgCypW;
        Object obj5 = this.LyrUgTu;
        Object obj6 = this.yzolvGg;
        Object obj7 = this.ETXmI;
        Object obj8 = this.QVd7WzeM;
        Object obj9 = this.AAWjF6fH;
        DataModel_yluye yluyeVar = null;
        int i3 = 0;
        switch (i2) {
            case 0:
                wrznDVW wrzndvw = (wrznDVW) obj8;
                String str = wrzndvw.f6rOkeW;
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                BiWD0 biWD0 = (BiWD0) obj7;
                N1fObMQ n1fObMQ = (N1fObMQ) obj6;
                R33OqMyX r33OqMyX = (R33OqMyX) obj5;
                String str2 = (String) serializable2;
                NVU1I76T nvu1i76t = (NVU1I76T) obj4;
                Timeline_DK9QFO dk9qfo = (Timeline_DK9QFO) obj3;
                AQxJ86p36 aQxJ86p363 = (AQxJ86p36) obj2;
                String str3 = (String) serializable;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj;
                boolean Ads_z = ((SNWLJ2D) obj9).ADIKda;
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                if (Ads_z) {
                    long HFMOOd6dn = nvu1i76t.HFMOOd6dn();
                    n1fObMQ.getClass();
                    r33OqMyX.getClass();
                    str2.getClass();
                    DataModel_yluye pCMOplmOO = QZ1oqTZB.pCMOplmOO(str2);
                    if (pCMOplmOO != null) {
                        String str4 = (String) pCMOplmOO.ADIKda;
                        String str5 = (String) pCMOplmOO.AAWjF6fH;
                        uPkbNEF upkbnef = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
                        if (upkbnef != null && (guo9vfan2 = upkbnef.f6rOkeW) != null && ((list2 = guo9vfan2.u7AVZt5) == null || !list2.isEmpty())) {
                            Iterator it = list2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (EffectDef_kpF3wsvz.efpUr(((ziZyFV) it.next()).f6rOkeW, str4)) {
                                        AQxJ86p36 aQxJ86p364 = (AQxJ86p36) r33OqMyX.pCMOplmOO.get(str);
                                        if (aQxJ86p364 == null) {
                                            if (aQxJ86p363 == null) {
                                                aQxJ86p363 = new AQxJ86p36(isrlw8zyg, null);
                                            }
                                            aQxJ86p362 = aQxJ86p363;
                                        } else {
                                            aQxJ86p362 = aQxJ86p364;
                                        }
                                        PoseTrack_Wceabcfl ezDzCv6 = Timeline_t78RT.pCMOplmOO(ModelVideoImportPipeline.WfEYtijf(wrzndvw, biWD0, n1fObMQ), wrzndvw.f6rOkeW, aQxJ86p362, HFMOOd6dn, false, dk9qfo).l844Z(new HA1PEw(str5, str4, i3, str2)).ezDzCv6();
                                        if (ezDzCv6.f6rOkeW()) {
                                            yluyeVar = new DataModel_yluye(ezDzCv6.f6rOkeW, ezDzCv6.whjgU);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    long HFMOOd6dn2 = nvu1i76t.HFMOOd6dn();
                    n1fObMQ.getClass();
                    r33OqMyX.getClass();
                    str2.getClass();
                    String A05T2PMh = EffectDef_vg0.A05T2PMh(str2);
                    if (A05T2PMh != null) {
                        uPkbNEF upkbnef2 = bR5hKZl9 instanceof uPkbNEF ? (uPkbNEF) bR5hKZl9 : null;
                        if (upkbnef2 != null && (guo9vfan = upkbnef2.f6rOkeW) != null && ((list = guo9vfan.kYyJL6z) == null || !list.isEmpty())) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) it2.next()).f6rOkeW, A05T2PMh)) {
                                        AQxJ86p36 aQxJ86p365 = (AQxJ86p36) r33OqMyX.pCMOplmOO.get(str);
                                        if (aQxJ86p365 == null) {
                                            if (aQxJ86p363 == null) {
                                                aQxJ86p363 = new AQxJ86p36(isrlw8zyg, null);
                                            }
                                            aQxJ86p36 = aQxJ86p363;
                                        } else {
                                            aQxJ86p36 = aQxJ86p365;
                                        }
                                        YgQpSj pCMOplmOO2 = Timeline_t78RT.pCMOplmOO(ModelVideoImportPipeline.WfEYtijf(wrzndvw, biWD0, n1fObMQ), wrzndvw.f6rOkeW, aQxJ86p36, HFMOOd6dn2, false, dk9qfo);
                                        Model3D_eCfmV ecfmv = pCMOplmOO2.f6rOkeW;
                                        ecfmv.getClass();
                                        if (ecfmv.DeqBrqJkz(str2)) {
                                            ecfmv = ecfmv.NrZbcH(str2);
                                        }
                                        PoseTrack_Wceabcfl ezDzCv62 = pCMOplmOO2.UgSSdblux(ecfmv).ezDzCv6();
                                        if (ezDzCv62.f6rOkeW()) {
                                            yluyeVar = new DataModel_yluye(ezDzCv62.f6rOkeW, ezDzCv62.whjgU);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (yluyeVar != null) {
                    Timeline_G5BExk.tGbU5au(ku1ncc8j, biWD0, n1fObMQ, str3, (Timeline_CIEeezFy) yluyeVar.ADIKda, (Timeline_CIEeezFy) yluyeVar.AAWjF6fH);
                }
                return RHta768t.f6rOkeW;
            default:
                ArrayList arrayList = (ArrayList) obj9;
                GLRender_q04aYW q04ayw = (GLRender_q04aYW) obj8;
                float[] fArr = (float[]) obj7;
                ArrayList arrayList2 = (ArrayList) obj6;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj5;
                A9fVfH659[] a9fVfH659Arr = (A9fVfH659[]) serializable2;
                ArrayList arrayList3 = (ArrayList) serializable;
                DataModel_EyVXRY eyVXRY2 = (DataModel_EyVXRY) obj4;
                gSV5U gsv5u = (gSV5U) obj3;
                gBIdZl gbidzl = (gBIdZl) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj10 = arrayList.get(i4);
                        i4++;
                        if (((bRV89UL) obj10).ezDzCv6.ADIKda != null) {
                            i = 9;
                            boolean z2 = true;
                            int[] iArr = new int[1];
                            GLES20.glGetIntegerv(35661, iArr, 0);
                            int i5 = iArr[0];
                            if (((Boolean) q04ayw.A05T2PMh.getValue()).booleanValue() || i5 <= i) {
                                MLInfer_w0AmcI.UgSSdblux(lwH0w.pCMOplmOO(i, "AO requires fragment highp and texture unit "));
                                return null;
                            }
                            float[] Nz1TwXGk = BitmapEffectRenderer_Merged.Nz1TwXGk(fArr);
                            if (Nz1TwXGk == null) {
                                Analytics_xd5R7wH.UgSSdblux("Singular projection");
                                return null;
                            }
                            int size2 = arrayList2.size();
                            int i6 = 0;
                            while (i6 < size2) {
                                Object obj11 = arrayList2.get(i6);
                                i6++;
                                int intValue = ((Number) obj11).intValue();
                                boolean z3 = z2;
                                bRV89UL brv89ul = (bRV89UL) arrayList.get(intValue);
                                int i7 = i3;
                                List list3 = brv89ul.f6rOkeW().ADIKda;
                                ArrayList arrayList5 = arrayList;
                                ArrayList arrayList6 = new ArrayList();
                                for (Object obj12 : list3) {
                                    float[] fArr2 = Nz1TwXGk;
                                    gBIdZl gbidzl2 = gbidzl;
                                    gSV5U gsv5u2 = gsv5u;
                                    DataModel_EyVXRY eyVXRY3 = eyVXRY2;
                                    if (oq9Xze3p.w1oFEcp8("standard", "toon").contains(((kwxop) obj12).ezDzCv6)) {
                                        arrayList6.add(obj12);
                                    }
                                    Nz1TwXGk = fArr2;
                                    gbidzl = gbidzl2;
                                    gsv5u = gsv5u2;
                                    eyVXRY2 = eyVXRY3;
                                }
                                float[] fArr3 = Nz1TwXGk;
                                gBIdZl gbidzl3 = gbidzl;
                                gSV5U gsv5u3 = gsv5u;
                                DataModel_EyVXRY eyVXRY4 = eyVXRY2;
                                int size3 = arrayList6.size();
                                int Ads_i8 = i7;
                                while (Ads_i8 < size3) {
                                    Object obj13 = arrayList6.get(Ads_i8);
                                    Ads_i8++;
                                    kwxop kwxopVar = (kwxop) obj13;
                                    PXmJg pXmJg = brv89ul.ezDzCv6;
                                    GLRender_q04aYW q04ayw2 = q04ayw;
                                    GLRender_q04aYW.AAWjF6fH(q04ayw2, kwxopVar, pXmJg.ADIKda != null ? z3 : i7, a9fVfH659Arr[intValue] != null ? z3 : i7, pXmJg.whjgU != null ? z3 : i7, true, false, false, 96);
                                    q04ayw = q04ayw2;
                                    intValue = intValue;
                                }
                                z2 = z3;
                                arrayList = arrayList5;
                                i3 = i7;
                                Nz1TwXGk = fArr3;
                                gbidzl = gbidzl3;
                                gsv5u = gsv5u3;
                                eyVXRY2 = eyVXRY4;
                            }
                            EffectDef_dw.WfEYtijf(q04ayw.rj2oTU, Boolean.FALSE, new GLRender_jjUPB9(q04ayw, arrayList3, arrayList, eyVXRY2, gsv5u, gbidzl, Nz1TwXGk, arrayList2, arrayList4, 1));
                            float f = fArr[10];
                            float f2 = fArr[14];
                            float f3 = fArr[11];
                            float f4 = fArr[15];
                            float[] fArr4 = new float[4];
                            fArr4[i3] = f;
                            fArr4[z2 ? 1 : 0] = f2;
                            fArr4[2] = f3;
                            fArr4[3] = f4;
                            eyVXRY.ADIKda = fArr4;
                            int size4 = arrayList2.size();
                            while (i3 < size4) {
                                Object obj14 = arrayList2.get(i3);
                                i3++;
                                int intValue2 = ((Number) obj14).intValue();
                                gUgBW1mY gugbw1my = sSFW472l.f6rOkeW;
                                sSFW472l.f6rOkeW(((TeyuR) arrayList4.get(intValue2)).whjgU.f6rOkeW, q04ayw.yzolvGg, new zeXYztq(IYQy8QpL.AAWjF6fH));
                            }
                            return Boolean.TRUE;
                        }
                    }
                }
                i = 6;
                boolean z22 = true;
                int[] iArr2 = new int[1];
                GLES20.glGetIntegerv(35661, iArr2, 0);
                int UI_i52 = iArr2[0];
                if (((Boolean) q04ayw.A05T2PMh.getValue()).booleanValue()) {
                }
                MLInfer_w0AmcI.UgSSdblux(lwH0w.pCMOplmOO(i, "AO requires fragment highp and texture unit "));
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ GLRender_yPs1z(ArrayList arrayList, GLRender_q04aYW q04ayw, float[] fArr, ArrayList arrayList2, DataModel_EyVXRY eyVXRY, A9fVfH659[] a9fVfH659Arr, ArrayList arrayList3, DataModel_EyVXRY eyVXRY2, gSV5U gsv5u, gBIdZl gbidzl, ArrayList arrayList4) {
        this.AAWjF6fH = arrayList;
        this.QVd7WzeM = q04ayw;
        this.ETXmI = fArr;
        this.yzolvGg = arrayList2;
        this.LyrUgTu = eyVXRY;
        this.wZgCypW = a9fVfH659Arr;
        this.K9OlLG = arrayList3;
        this.VqSO4Lt = eyVXRY2;
        this.qLct9R1Ik = gsv5u;
        this.rj2oTU = gbidzl;
        this.rGxYDgGQl = arrayList4;
    }
}
