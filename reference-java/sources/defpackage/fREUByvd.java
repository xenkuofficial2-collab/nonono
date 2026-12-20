package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class fREUByvd {
    public final int HFMOOd6dn;
    public fREUByvd UgSSdblux;
    public final MKA2OqNGg ezDzCv6;
    public final WPeoRG f6rOkeW;
    public boolean l844Z;
    public final ve0l8Zy8R ul9uLJUM;
    public final boolean whjgU;

    public fREUByvd(WPeoRG wPeoRG, boolean Ads_z, MKA2OqNGg mKA2OqNGg, ve0l8Zy8R ve0l8zy8r) {
        this.f6rOkeW = wPeoRG;
        this.whjgU = Ads_z;
        this.ezDzCv6 = mKA2OqNGg;
        this.ul9uLJUM = ve0l8zy8r;
        this.HFMOOd6dn = mKA2OqNGg.AAWjF6fH;
    }

    public static /* synthetic */ List AAWjF6fH(int i, fREUByvd freubyvd) {
        return freubyvd.ADIKda((i & 1) != 0 ? !freubyvd.whjgU : false, (i & 2) == 0);
    }

    public final List ADIKda(boolean Ads_z, boolean z2) {
        if (!Ads_z && this.ul9uLJUM.ETXmI) {
            return iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList = new ArrayList();
        if (!yzolvGg()) {
            return K9OlLG(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        l844Z(arrayList, arrayList2);
        return arrayList2;
    }

    public final fREUByvd ETXmI() {
        MKA2OqNGg mKA2OqNGg;
        fREUByvd freubyvd = this.UgSSdblux;
        if (freubyvd != null) {
            return freubyvd;
        }
        MKA2OqNGg mKA2OqNGg2 = this.ezDzCv6;
        boolean Ads_z = this.whjgU;
        if (Ads_z) {
            mKA2OqNGg = mKA2OqNGg2.O6GpiiET();
            while (mKA2OqNGg != null) {
                ve0l8Zy8R kYyJL6z = mKA2OqNGg.kYyJL6z();
                if (kYyJL6z != null && kYyJL6z.QVd7WzeM) {
                    break;
                }
                mKA2OqNGg = mKA2OqNGg.O6GpiiET();
            }
        }
        mKA2OqNGg = null;
        if (mKA2OqNGg == null) {
            MKA2OqNGg O6GpiiET = mKA2OqNGg2.O6GpiiET();
            while (true) {
                if (O6GpiiET == null) {
                    mKA2OqNGg = null;
                    break;
                }
                if (O6GpiiET.HyZdy.pCMOplmOO(8)) {
                    mKA2OqNGg = O6GpiiET;
                    break;
                }
                O6GpiiET = O6GpiiET.O6GpiiET();
            }
        }
        if (mKA2OqNGg == null) {
            return null;
        }
        return PoseTrack_RG1xsfDXV.ul9uLJUM(mKA2OqNGg, Ads_z);
    }

    public final G47j96X HFMOOd6dn() {
        S5IhT ul9uLJUM = ul9uLJUM();
        if (ul9uLJUM != null) {
            if (!ul9uLJUM.VlVBNV4cW().v1apS) {
                ul9uLJUM = null;
            }
            if (ul9uLJUM != null) {
                return Timeline_lEaEuxc.v1apS(ul9uLJUM).NypfFTf(ul9uLJUM, true);
            }
        }
        return G47j96X.l844Z;
    }

    public final List K9OlLG(ArrayList arrayList, boolean Ads_z) {
        if (this.l844Z) {
            return iSrlW8ZYG.ADIKda;
        }
        ezDzCv6(this.ezDzCv6, arrayList);
        if (Ads_z) {
            ve0l8Zy8R ve0l8zy8r = this.ul9uLJUM;
            J0ipPBO j0ipPBO = ve0l8zy8r.ADIKda;
            Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(bY4lO.kYyJL6z);
            if (HFMOOd6dn == null) {
                HFMOOd6dn = null;
            }
            wiscaxPx wiscaxpx = (wiscaxPx) HFMOOd6dn;
            if (wiscaxpx != null && ve0l8zy8r.QVd7WzeM && !arrayList.isEmpty()) {
                arrayList.add(whjgU(wiscaxpx, new PoseTrack_mJxlXbh(20, wiscaxpx)));
            }
            y2rNGlqb y2rnglqb = bY4lO.f6rOkeW;
            if (j0ipPBO.ezDzCv6(y2rnglqb) && !arrayList.isEmpty() && ve0l8zy8r.QVd7WzeM) {
                Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(y2rnglqb);
                if (HFMOOd6dn2 == null) {
                    HFMOOd6dn2 = null;
                }
                List list = (List) HFMOOd6dn2;
                String str = list != null ? (String) BVWVeKmIb.Jtx7w0m(list) : null;
                if (str != null) {
                    arrayList.add(0, whjgU(null, new PoseTrack_mJxlXbh(21, str)));
                }
            }
        }
        return arrayList;
    }

    public final boolean LyrUgTu() {
        if (this.l844Z || !AAWjF6fH(4, this).isEmpty()) {
            return false;
        }
        MKA2OqNGg O6GpiiET = this.ezDzCv6.O6GpiiET();
        while (true) {
            if (O6GpiiET == null) {
                O6GpiiET = null;
                break;
            }
            ve0l8Zy8R kYyJL6z = O6GpiiET.kYyJL6z();
            if (kYyJL6z != null && kYyJL6z.QVd7WzeM) {
                break;
            }
            O6GpiiET = O6GpiiET.O6GpiiET();
        }
        return O6GpiiET == null;
    }

    public final ve0l8Zy8R QVd7WzeM() {
        boolean yzolvGg = yzolvGg();
        ve0l8Zy8R ve0l8zy8r = this.ul9uLJUM;
        if (!yzolvGg) {
            return ve0l8zy8r;
        }
        ve0l8Zy8R l844Z = ve0l8zy8r.l844Z();
        wZgCypW(new ArrayList(), l844Z);
        return l844Z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r5v14, types: [p2qBjXAnJ] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    public final p2qBjXAnJ UgSSdblux() {
        WPeoRG wPeoRG;
        boolean Ads_z = this.ul9uLJUM.QVd7WzeM;
        Object obj = null;
        MKA2OqNGg mKA2OqNGg = this.ezDzCv6;
        if (!Ads_z) {
            WPeoRG wPeoRG2 = (WPeoRG) mKA2OqNGg.HyZdy.wZgCypW;
            if ((wPeoRG2.ETXmI & 8) != 0) {
                loop3: while (wPeoRG2 != null) {
                    if ((wPeoRG2.QVd7WzeM & 8) != 0) {
                        wPeoRG = wPeoRG2;
                        vu2EyTO vu2eyto = null;
                        while (wPeoRG != null) {
                            if (wPeoRG instanceof p2qBjXAnJ) {
                                if (((p2qBjXAnJ) wPeoRG).ADIKda()) {
                                    obj = wPeoRG;
                                }
                            } else if ((wPeoRG.QVd7WzeM & 8) != 0 && (wPeoRG instanceof QHaOL)) {
                                int i = 0;
                                for (WPeoRG wPeoRG3 = ((QHaOL) wPeoRG).kYyJL6z; wPeoRG3 != null; wPeoRG3 = wPeoRG3.LyrUgTu) {
                                    if ((wPeoRG3.QVd7WzeM & 8) != 0) {
                                        i++;
                                        if (i == 1) {
                                            wPeoRG = wPeoRG3;
                                        } else {
                                            if (vu2eyto == null) {
                                                vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (wPeoRG != null) {
                                                vu2eyto.ezDzCv6(wPeoRG);
                                                wPeoRG = null;
                                            }
                                            vu2eyto.ezDzCv6(wPeoRG3);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            wPeoRG = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                        }
                    }
                    if ((wPeoRG2.ETXmI & 8) == 0) {
                        break;
                    }
                    wPeoRG2 = wPeoRG2.LyrUgTu;
                }
            }
            return (p2qBjXAnJ) obj;
        }
        WPeoRG wPeoRG4 = (WPeoRG) mKA2OqNGg.HyZdy.wZgCypW;
        if ((wPeoRG4.ETXmI & 8) != 0) {
            wPeoRG = null;
            while (wPeoRG4 != null) {
                if ((wPeoRG4.QVd7WzeM & 8) != 0) {
                    QHaOL qHaOL = wPeoRG4;
                    ?? UI_r6 = 0;
                    while (qHaOL != 0) {
                        if (qHaOL instanceof p2qBjXAnJ) {
                            ?? r5 = (p2qBjXAnJ) qHaOL;
                            if (r5.ADIKda()) {
                                if (r5.NrZbcH()) {
                                    return r5;
                                }
                                if (wPeoRG == null) {
                                    wPeoRG = r5;
                                }
                            }
                        } else if ((qHaOL.QVd7WzeM & 8) != 0 && (qHaOL instanceof QHaOL)) {
                            WPeoRG wPeoRG5 = qHaOL.kYyJL6z;
                            int i2 = 0;
                            qHaOL = qHaOL;
                            UI_r6 = UI_r6;
                            while (wPeoRG5 != null) {
                                if ((wPeoRG5.QVd7WzeM & 8) != 0) {
                                    i2++;
                                    UI_r6 = UI_r6;
                                    if (i2 == 1) {
                                        qHaOL = wPeoRG5;
                                    } else {
                                        if (UI_r6 == 0) {
                                            UI_r6 = new vu2EyTO(new WPeoRG[16]);
                                        }
                                        if (qHaOL != 0) {
                                            UI_r6.ezDzCv6(qHaOL);
                                            qHaOL = 0;
                                        }
                                        UI_r6.ezDzCv6(wPeoRG5);
                                    }
                                }
                                wPeoRG5 = wPeoRG5.LyrUgTu;
                                qHaOL = qHaOL;
                                UI_r6 = UI_r6;
                            }
                            if (i2 == 1) {
                            }
                        }
                        qHaOL = EffectDef_ts0.j8bBm6Bc(UI_r6);
                    }
                }
                if ((wPeoRG4.ETXmI & 8) == 0) {
                    break;
                }
                wPeoRG4 = wPeoRG4.LyrUgTu;
            }
            obj = wPeoRG;
        }
        return (p2qBjXAnJ) obj;
    }

    public final void ezDzCv6(MKA2OqNGg mKA2OqNGg, ArrayList arrayList) {
        vu2EyTO u7AVZt5 = mKA2OqNGg.u7AVZt5();
        Object[] objArr = u7AVZt5.ADIKda;
        int i = u7AVZt5.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) objArr[i2];
            if (mKA2OqNGg2.Nz1TwXGk() && !mKA2OqNGg2.VIhQS3) {
                if (mKA2OqNGg2.HyZdy.pCMOplmOO(8)) {
                    arrayList.add(PoseTrack_RG1xsfDXV.ul9uLJUM(mKA2OqNGg2, this.whjgU));
                } else {
                    ezDzCv6(mKA2OqNGg2, arrayList);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final G47j96X f6rOkeW(S5IhT s5IhT) {
        QHaOL qHaOL;
        fREUByvd ETXmI = ETXmI();
        if (ETXmI == null) {
            return G47j96X.l844Z;
        }
        WPeoRG wPeoRG = (WPeoRG) ETXmI.ezDzCv6.HyZdy.wZgCypW;
        if ((wPeoRG.ETXmI & 8) != 0) {
            loop0: while (wPeoRG != null) {
                if ((wPeoRG.QVd7WzeM & 8) != 0) {
                    qHaOL = wPeoRG;
                    ?? r5 = 0;
                    while (qHaOL != 0) {
                        if (qHaOL instanceof p2qBjXAnJ) {
                            if (qHaOL.ADIKda()) {
                                break loop0;
                            }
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
                if ((wPeoRG.ETXmI & 8) == 0) {
                    break;
                }
                wPeoRG = wPeoRG.LyrUgTu;
            }
        }
        qHaOL = 0;
        p2qBjXAnJ p2qbjxanj = (p2qBjXAnJ) qHaOL;
        S5IhT rinpGNjq6 = p2qbjxanj != null ? EffectDef_ts0.rinpGNjq6(p2qbjxanj, 8) : null;
        return rinpGNjq6 == null ? ETXmI.f6rOkeW(s5IhT) : rinpGNjq6.NypfFTf(s5IhT, true);
    }

    public final void l844Z(ArrayList arrayList, ArrayList arrayList2) {
        K9OlLG(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            fREUByvd freubyvd = (fREUByvd) arrayList.get(size2);
            if (freubyvd.yzolvGg()) {
                arrayList2.add(freubyvd);
            } else if (!freubyvd.ul9uLJUM.ETXmI) {
                freubyvd.l844Z(arrayList, arrayList2);
            }
        }
    }

    public final G47j96X pCMOplmOO() {
        S5IhT ul9uLJUM = ul9uLJUM();
        if (ul9uLJUM != null) {
            if (!ul9uLJUM.VlVBNV4cW().v1apS) {
                ul9uLJUM = null;
            }
            if (ul9uLJUM != null) {
                return Timeline_lEaEuxc.qLct9R1Ik(ul9uLJUM);
            }
        }
        return G47j96X.l844Z;
    }

    public final S5IhT ul9uLJUM() {
        if (!this.l844Z) {
            p2qBjXAnJ UgSSdblux = UgSSdblux();
            return UgSSdblux != null ? EffectDef_ts0.rinpGNjq6(UgSSdblux, 8) : (EK2o2) this.ezDzCv6.HyZdy.ETXmI;
        }
        fREUByvd ETXmI = ETXmI();
        if (ETXmI != null) {
            return ETXmI.ul9uLJUM();
        }
        return null;
    }

    public final void wZgCypW(ArrayList arrayList, ve0l8Zy8R ve0l8zy8r) {
        if (this.ul9uLJUM.ETXmI) {
            return;
        }
        K9OlLG(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            fREUByvd freubyvd = (fREUByvd) arrayList.get(size2);
            if (!freubyvd.yzolvGg()) {
                ve0l8zy8r.pCMOplmOO(freubyvd.ul9uLJUM);
                freubyvd.wZgCypW(arrayList, ve0l8zy8r);
            }
        }
    }

    public final fREUByvd whjgU(wiscaxPx wiscaxpx, dLG4I dlg4i) {
        ve0l8Zy8R ve0l8zy8r = new ve0l8Zy8R();
        ve0l8zy8r.QVd7WzeM = false;
        ve0l8zy8r.ETXmI = false;
        dlg4i.invoke(ve0l8zy8r);
        fREUByvd freubyvd = new fREUByvd(new lwS4e01PF(dlg4i), false, new MKA2OqNGg(this.HFMOOd6dn + (wiscaxpx != null ? 1000000000 : 2000000000), true), ve0l8zy8r);
        freubyvd.l844Z = true;
        freubyvd.UgSSdblux = this;
        return freubyvd;
    }

    public final boolean yzolvGg() {
        return this.whjgU && this.ul9uLJUM.QVd7WzeM;
    }
}
