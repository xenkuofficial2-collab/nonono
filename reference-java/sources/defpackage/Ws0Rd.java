package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.KeyEvent;

/* loaded from: classes.dex */
public final class Ws0Rd extends VpuE4n implements OeH2scV0n {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Ws0Rd(Object obj, int i, Object obj2) {
        super(0);
        this.AAWjF6fH = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        boolean dispatchKeyEvent;
        fREUByvd freubyvd;
        MKA2OqNGg mKA2OqNGg;
        G47j96X g47j96X;
        switch (this.AAWjF6fH) {
            case 0:
                dispatchKeyEvent = super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.ETXmI);
                return Boolean.valueOf(dispatchKeyEvent);
            case 1:
                PoseTrack_iiBFhl6 iibfhl6 = (PoseTrack_iiBFhl6) this.ETXmI;
                R8tzIvSF r8tzIvSF = (R8tzIvSF) this.QVd7WzeM;
                io5tuv io5tuvVar = r8tzIvSF.yzolvGg;
                io5tuv io5tuvVar2 = r8tzIvSF.LyrUgTu;
                Float f = r8tzIvSF.QVd7WzeM;
                Float f2 = r8tzIvSF.ETXmI;
                float floatValue = (io5tuvVar == null || f == null) ? 0.0f : ((Number) io5tuvVar.f6rOkeW.f6rOkeW()).floatValue() - f.floatValue();
                float floatValue2 = (io5tuvVar2 == null || f2 == null) ? 0.0f : ((Number) io5tuvVar2.f6rOkeW.f6rOkeW()).floatValue() - f2.floatValue();
                if (floatValue != TimelineKeyframeEngine.ezDzCv6 || floatValue2 != TimelineKeyframeEngine.ezDzCv6) {
                    int v1apS = iibfhl6.v1apS(r8tzIvSF.ADIKda);
                    AygWxDl aygWxDl = (AygWxDl) iibfhl6.wZgCypW().whjgU(iibfhl6.LyrUgTu);
                    if (aygWxDl != null) {
                        try {
                            IpEYJvcJe ipEYJvcJe = iibfhl6.K9OlLG;
                            if (ipEYJvcJe != null) {
                                ipEYJvcJe.f6rOkeW.setBoundsInScreen(iibfhl6.UgSSdblux(aygWxDl));
                            }
                        } catch (IllegalStateException unused) {
                        }
                    }
                    AygWxDl aygWxDl2 = (AygWxDl) iibfhl6.wZgCypW().whjgU(iibfhl6.wZgCypW);
                    if (aygWxDl2 != null) {
                        try {
                            IpEYJvcJe ipEYJvcJe2 = iibfhl6.VqSO4Lt;
                            if (ipEYJvcJe2 != null) {
                                ipEYJvcJe2.f6rOkeW.setBoundsInScreen(iibfhl6.UgSSdblux(aygWxDl2));
                            }
                        } catch (IllegalStateException unused2) {
                        }
                    }
                    iibfhl6.ul9uLJUM.invalidate();
                    AygWxDl aygWxDl3 = (AygWxDl) iibfhl6.wZgCypW().whjgU(v1apS);
                    if (aygWxDl3 != null && (freubyvd = aygWxDl3.f6rOkeW) != null && (mKA2OqNGg = freubyvd.ezDzCv6) != null) {
                        if (io5tuvVar != null) {
                            iibfhl6.rj2oTU.pCMOplmOO(v1apS, io5tuvVar);
                        }
                        if (io5tuvVar2 != null) {
                            iibfhl6.rGxYDgGQl.pCMOplmOO(v1apS, io5tuvVar2);
                        }
                        iibfhl6.qLct9R1Ik(mKA2OqNGg);
                    }
                }
                if (io5tuvVar != null) {
                    r8tzIvSF.QVd7WzeM = (Float) io5tuvVar.f6rOkeW.f6rOkeW();
                }
                if (io5tuvVar2 != null) {
                    r8tzIvSF.ETXmI = (Float) io5tuvVar2.f6rOkeW.f6rOkeW();
                }
                return RHta768t.f6rOkeW;
            case 2:
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.QVd7WzeM;
                if (oeH2scV0n != null && (g47j96X = (G47j96X) oeH2scV0n.f6rOkeW()) != null) {
                    return g47j96X;
                }
                S5IhT s5IhT = (S5IhT) this.ETXmI;
                if (!s5IhT.VlVBNV4cW().v1apS) {
                    s5IhT = null;
                }
                if (s5IhT != null) {
                    return PoseTrack_RG1xsfDXV.ezDzCv6(0L, EffectDef_VVuLd.w1oFEcp8(s5IhT.QVd7WzeM));
                }
                return null;
            case 3:
                ((zyF6k) this.QVd7WzeM).u7AVZt5.invoke((l1ghD0sf) this.ETXmI);
                return RHta768t.f6rOkeW;
            case 4:
                zlQjrEX5 zlqjrex5 = ((IoEzyb) this.QVd7WzeM).f6rOkeW;
                v7rfFB40a v7rffb40a = (v7rfFB40a) this.ETXmI;
                zlqjrex5.getClass();
                synchronized (zlqjrex5.ezDzCv6) {
                    if (zlqjrex5.ul9uLJUM.remove(v7rffb40a) && zlqjrex5.ul9uLJUM.isEmpty()) {
                        zlqjrex5.ul9uLJUM();
                    }
                }
                return RHta768t.f6rOkeW;
            case 5:
                ((DataModel_EyVXRY) this.QVd7WzeM).ADIKda = ((WQHbpS) this.ETXmI).tDwmhV29();
                return RHta768t.f6rOkeW;
            case 6:
                ((xfhvHLAM) this.QVd7WzeM).ul9uLJUM((WPeoRG) this.ETXmI);
                return RHta768t.f6rOkeW;
            case 7:
                wCoRN wcorn = ((MKA2OqNGg) this.QVd7WzeM).HyZdy;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) this.ETXmI;
                if ((((WPeoRG) wcorn.wZgCypW).ETXmI & 8) != 0) {
                    for (WPeoRG wPeoRG = (ZIqgK) wcorn.LyrUgTu; wPeoRG != null; wPeoRG = wPeoRG.yzolvGg) {
                        if ((wPeoRG.QVd7WzeM & 8) != 0) {
                            QHaOL qHaOL = wPeoRG;
                            ?? r5 = 0;
                            while (qHaOL != 0) {
                                if (qHaOL instanceof p2qBjXAnJ) {
                                    p2qBjXAnJ p2qbjxanj = (p2qBjXAnJ) qHaOL;
                                    if (p2qbjxanj.HyZdy()) {
                                        ve0l8Zy8R ve0l8zy8r = new ve0l8Zy8R();
                                        eyVXRY.ADIKda = ve0l8zy8r;
                                        ve0l8zy8r.ETXmI = true;
                                    }
                                    if (p2qbjxanj.NrZbcH()) {
                                        ((ve0l8Zy8R) eyVXRY.ADIKda).QVd7WzeM = true;
                                    }
                                    p2qbjxanj.YjE2wtb2((ve0l8Zy8R) eyVXRY.ADIKda);
                                } else if ((qHaOL.QVd7WzeM & 8) != 0 && (qHaOL instanceof QHaOL)) {
                                    WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                                    int i = 0;
                                    qHaOL = qHaOL;
                                    r5 = r5;
                                    while (wPeoRG2 != null) {
                                        if ((wPeoRG2.QVd7WzeM & 8) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                qHaOL = wPeoRG2;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (qHaOL != 0) {
                                                    r5.ezDzCv6(qHaOL);
                                                    qHaOL = 0;
                                                }
                                                r5.ezDzCv6(wPeoRG2);
                                            }
                                        }
                                        wPeoRG2 = wPeoRG2.LyrUgTu;
                                        qHaOL = qHaOL;
                                        r5 = r5;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                qHaOL = EffectDef_ts0.j8bBm6Bc(r5);
                            }
                        }
                    }
                }
                return RHta768t.f6rOkeW;
            case 8:
                oXayg oxayg = (oXayg) this.QVd7WzeM;
                NLYXu nLYXu = oxayg.LyrUgTu;
                nLYXu.pCMOplmOO = 0;
                vu2EyTO nccOKIk2y = nLYXu.f6rOkeW.nccOKIk2y();
                Object[] objArr = nccOKIk2y.ADIKda;
                int i2 = nccOKIk2y.QVd7WzeM;
                for (int i3 = 0; i3 < i2; i3++) {
                    oXayg oxayg2 = ((MKA2OqNGg) objArr[i3]).DeqBrqJkz.VqSO4Lt;
                    oxayg2.getClass();
                    oxayg2.K9OlLG = oxayg2.VqSO4Lt;
                    oxayg2.VqSO4Lt = Integer.MAX_VALUE;
                    if (oxayg2.qLct9R1Ik == RnlZs.AAWjF6fH) {
                        oxayg2.qLct9R1Ik = RnlZs.QVd7WzeM;
                    }
                }
                MKA2OqNGg mKA2OqNGg2 = nLYXu.f6rOkeW;
                MKA2OqNGg mKA2OqNGg3 = nLYXu.f6rOkeW;
                vu2EyTO nccOKIk2y2 = mKA2OqNGg2.nccOKIk2y();
                Object[] objArr2 = nccOKIk2y2.ADIKda;
                int i4 = nccOKIk2y2.QVd7WzeM;
                for (int i5 = 0; i5 < i4; i5++) {
                    oXayg oxayg3 = ((MKA2OqNGg) objArr2[i5]).DeqBrqJkz.VqSO4Lt;
                    oxayg3.getClass();
                    oxayg3.nccOKIk2y.ul9uLJUM = false;
                }
                ZpL5Zt zpL5Zt = oxayg.UgSSdblux().VIhQS3;
                if (zpL5Zt != null) {
                    boolean Ads_z = zpL5Zt.rj2oTU;
                    NKoo5yoFF nKoo5yoFF = (NKoo5yoFF) mKA2OqNGg3.LyrUgTu();
                    int i6 = ((vu2EyTO) nKoo5yoFF.AAWjF6fH).QVd7WzeM;
                    for (int i7 = 0; i7 < i6; i7++) {
                        ECyBJ4 yAWRFT8N = ((S5IhT) ((MKA2OqNGg) nKoo5yoFF.get(i7)).HyZdy.yzolvGg).yAWRFT8N();
                        if (yAWRFT8N != null) {
                            yAWRFT8N.rj2oTU = Ads_z;
                        }
                    }
                }
                ((ECyBJ4) this.ETXmI).s58UT5AXy().f6rOkeW();
                if (oxayg.UgSSdblux().VIhQS3 != null) {
                    NKoo5yoFF nKoo5yoFF2 = (NKoo5yoFF) mKA2OqNGg3.LyrUgTu();
                    int Ads_i8 = ((vu2EyTO) nKoo5yoFF2.AAWjF6fH).QVd7WzeM;
                    for (int UI_i9 = 0; UI_i9 < Ads_i8; UI_i9++) {
                        ECyBJ4 yAWRFT8N2 = ((S5IhT) ((MKA2OqNGg) nKoo5yoFF2.get(UI_i9)).HyZdy.yzolvGg).yAWRFT8N();
                        if (yAWRFT8N2 != null) {
                            yAWRFT8N2.rj2oTU = false;
                        }
                    }
                }
                vu2EyTO nccOKIk2y3 = mKA2OqNGg3.nccOKIk2y();
                Object[] objArr3 = nccOKIk2y3.ADIKda;
                int i10 = nccOKIk2y3.QVd7WzeM;
                for (int i11 = 0; i11 < i10; i11++) {
                    oXayg oxayg4 = ((MKA2OqNGg) objArr3[i11]).DeqBrqJkz.VqSO4Lt;
                    oxayg4.getClass();
                    int i12 = oxayg4.K9OlLG;
                    int i13 = oxayg4.VqSO4Lt;
                    if (i12 != i13 && i13 == Integer.MAX_VALUE) {
                        oxayg4.vMWSEP5G(true);
                    }
                }
                vu2EyTO nccOKIk2y4 = mKA2OqNGg3.nccOKIk2y();
                Object[] objArr4 = nccOKIk2y4.ADIKda;
                int i14 = nccOKIk2y4.QVd7WzeM;
                for (int i15 = 0; i15 < i14; i15++) {
                    oXayg oxayg5 = ((MKA2OqNGg) objArr4[i15]).DeqBrqJkz.VqSO4Lt;
                    oxayg5.getClass();
                    ACVuT aCVuT = oxayg5.nccOKIk2y;
                    aCVuT.l844Z = aCVuT.ul9uLJUM;
                }
                return RHta768t.f6rOkeW;
            case 9:
                return EffectDef_lr.VqSO4Lt((Context) this.QVd7WzeM, ((JUo6Fsb) this.ETXmI).whjgU.concat(".preferences_pb"));
            default:
                SharedPreferences sharedPreferences = ((Context) this.QVd7WzeM).getSharedPreferences((String) this.ETXmI, 0);
                sharedPreferences.getClass();
                return sharedPreferences;
        }
    }
}
