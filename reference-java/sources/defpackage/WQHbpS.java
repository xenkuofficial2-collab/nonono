package defpackage;

import android.os.Trace;

/* loaded from: classes.dex */
public final class WQHbpS extends WPeoRG implements eMW3Cfj, vGZr0, cyF6uYmy, sBrs9isV1 {
    public final HZG6iE9 LjzdkTaiR;
    public boolean kYyJL6z;
    public final int nccOKIk2y;
    public boolean u7AVZt5;

    public WQHbpS(int i, int i2, HZG6iE9 hZG6iE9) {
        i = (i2 & 1) != 0 ? 1 : i;
        this.LjzdkTaiR = (i2 & 2) != 0 ? null : hZG6iE9;
        this.nccOKIk2y = i;
    }

    public final void GzHHoVv() {
        int ordinal = MknLd6D().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return;
                }
                Analytics_hLre3N.ADIKda();
                return;
            }
        }
        DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
        EffectDef_P7QN3tBz.lfEweIeJ(this, new Ws0Rd(eyVXRY, 5, this));
        Object obj = eyVXRY.ADIKda;
        if (obj == null) {
            EffectDef_kpF3wsvz.IlzY9q("focusProperties");
            throw null;
        }
        if (((yDNLzDdl0) obj).whjgU()) {
            return;
        }
        ((PoseTrack_tDRM0D) ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getFocusOwner()).ezDzCv6(8, true, true);
    }

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
        int ordinal = MknLd6D().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return;
                }
                Analytics_hLre3N.ADIKda();
                return;
            }
        }
        PoseTrack_tDRM0D tdrm0d = (PoseTrack_tDRM0D) ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getFocusOwner();
        tdrm0d.ezDzCv6(8, true, false);
        tdrm0d.ul9uLJUM.f6rOkeW();
    }

    @Override // defpackage.vGZr0
    public final void IlzY9q() {
        GzHHoVv();
    }

    public final EuNWYEeI MknLd6D() {
        WQHbpS wQHbpS;
        wCoRN wcorn;
        boolean Ads_z = this.v1apS;
        EuNWYEeI euNWYEeI = EuNWYEeI.ETXmI;
        if (!Ads_z || (wQHbpS = ((PoseTrack_tDRM0D) ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getFocusOwner()).pCMOplmOO) == null) {
            return euNWYEeI;
        }
        if (this == wQHbpS) {
            return EuNWYEeI.ADIKda;
        }
        if (wQHbpS.v1apS) {
            if (!wQHbpS.ADIKda.v1apS) {
                C7CkTP.whjgU("visitAncestors called on an unattached node");
            }
            WPeoRG wPeoRG = wQHbpS.ADIKda.yzolvGg;
            MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(wQHbpS);
            while (tGbU5au != null) {
                if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 1024) != 0) {
                    while (wPeoRG != null) {
                        if ((wPeoRG.QVd7WzeM & 1024) != 0) {
                            WPeoRG wPeoRG2 = wPeoRG;
                            vu2EyTO vu2eyto = null;
                            while (wPeoRG2 != null) {
                                if (wPeoRG2 instanceof WQHbpS) {
                                    if (this == ((WQHbpS) wPeoRG2)) {
                                        return EuNWYEeI.AAWjF6fH;
                                    }
                                } else if ((wPeoRG2.QVd7WzeM & 1024) != 0 && (wPeoRG2 instanceof QHaOL)) {
                                    int i = 0;
                                    for (WPeoRG wPeoRG3 = ((QHaOL) wPeoRG2).kYyJL6z; wPeoRG3 != null; wPeoRG3 = wPeoRG3.LyrUgTu) {
                                        if ((wPeoRG3.QVd7WzeM & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                wPeoRG2 = wPeoRG3;
                                            } else {
                                                if (vu2eyto == null) {
                                                    vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (wPeoRG2 != null) {
                                                    vu2eyto.ezDzCv6(wPeoRG2);
                                                    wPeoRG2 = null;
                                                }
                                                vu2eyto.ezDzCv6(wPeoRG3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                wPeoRG2 = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                            }
                        }
                        wPeoRG = wPeoRG.yzolvGg;
                    }
                }
                tGbU5au = tGbU5au.O6GpiiET();
                wPeoRG = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
            }
        }
        return euNWYEeI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [vu2EyTO] */
    public final void SVzd8(EuNWYEeI euNWYEeI, EuNWYEeI euNWYEeI2) {
        wCoRN wcorn;
        HZG6iE9 hZG6iE9;
        fFCP1 focusOwner = ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getFocusOwner();
        WQHbpS wQHbpS = ((PoseTrack_tDRM0D) focusOwner).pCMOplmOO;
        if (!euNWYEeI.equals(euNWYEeI2) && (hZG6iE9 = this.LjzdkTaiR) != null) {
            hZG6iE9.invoke(euNWYEeI, euNWYEeI2);
        }
        WPeoRG wPeoRG = this.ADIKda;
        if (!wPeoRG.v1apS) {
            C7CkTP.whjgU("visitAncestors called on an unattached node");
        }
        WPeoRG wPeoRG2 = this.ADIKda;
        MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(this);
        while (tGbU5au != null) {
            if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 5120) != 0) {
                while (wPeoRG2 != null) {
                    int i = wPeoRG2.QVd7WzeM;
                    if ((i & 5120) != 0) {
                        if (wPeoRG2 != wPeoRG && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            QHaOL qHaOL = wPeoRG2;
                            ?? r5 = 0;
                            while (qHaOL != 0) {
                                if (qHaOL instanceof iYghCe) {
                                    iYghCe iyghce = (iYghCe) qHaOL;
                                    if (wQHbpS == ((PoseTrack_tDRM0D) focusOwner).pCMOplmOO) {
                                        iyghce.Nz1TwXGk(euNWYEeI2);
                                    }
                                } else if ((qHaOL.QVd7WzeM & 4096) != 0 && (qHaOL instanceof QHaOL)) {
                                    WPeoRG wPeoRG3 = qHaOL.kYyJL6z;
                                    int i2 = 0;
                                    qHaOL = qHaOL;
                                    r5 = r5;
                                    while (wPeoRG3 != null) {
                                        if ((wPeoRG3.QVd7WzeM & 4096) != 0) {
                                            i2++;
                                            r5 = r5;
                                            if (i2 == 1) {
                                                qHaOL = wPeoRG3;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (qHaOL != 0) {
                                                    r5.ezDzCv6(qHaOL);
                                                    qHaOL = 0;
                                                }
                                                r5.ezDzCv6(wPeoRG3);
                                            }
                                        }
                                        wPeoRG3 = wPeoRG3.LyrUgTu;
                                        qHaOL = qHaOL;
                                        r5 = r5;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                qHaOL = EffectDef_ts0.j8bBm6Bc(r5);
                            }
                        }
                    }
                    wPeoRG2 = wPeoRG2.yzolvGg;
                }
            }
            tGbU5au = tGbU5au.O6GpiiET();
            wPeoRG2 = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
        }
    }

    public final boolean VyNX2(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            boolean Ads_z = false;
            if (!tDwmhV29().f6rOkeW) {
                return false;
            }
            int ordinal = EffectDef_s4.bZnQgG(this, i).ordinal();
            if (ordinal == 0) {
                Ads_z = EffectDef_s4.ICM9sxe(this);
            } else if (ordinal != 1) {
                if (ordinal == 2) {
                    Ads_z = true;
                } else if (ordinal != 3) {
                    throw new FVZOGnye(false);
                }
            }
            return Ads_z;
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.WPeoRG
    public final boolean jaf6vzc1U() {
        return false;
    }

    @Override // defpackage.WPeoRG
    public final void jdqpC() {
        if (MknLd6D().whjgU()) {
            ((PoseTrack_tDRM0D) ((Graphics_x1Yof7A) EffectDef_ts0.M2b6zB(this)).getFocusOwner()).ezDzCv6(8, true, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [vu2EyTO] */
    public final gVXK2 tDwmhV29() {
        boolean Ads_z;
        wCoRN wcorn;
        gVXK2 gvxk2 = new gVXK2();
        gvxk2.f6rOkeW = true;
        DhbmbeV dhbmbeV = DhbmbeV.whjgU;
        gvxk2.whjgU = dhbmbeV;
        gvxk2.ezDzCv6 = dhbmbeV;
        gvxk2.ul9uLJUM = dhbmbeV;
        gvxk2.l844Z = dhbmbeV;
        gvxk2.UgSSdblux = dhbmbeV;
        gvxk2.HFMOOd6dn = dhbmbeV;
        gvxk2.pCMOplmOO = dhbmbeV;
        gvxk2.ADIKda = dhbmbeV;
        gvxk2.AAWjF6fH = PoseTrack_b2K87u.HyZdy;
        gvxk2.QVd7WzeM = PoseTrack_b2K87u.DeqBrqJkz;
        int i = this.nccOKIk2y;
        if (i == 1) {
            Ads_z = true;
        } else if (i == 0) {
            Ads_z = !(((dA6cm) ((IgtXFk) ((C0yEls) GLRender_Nah0nt.u7AVZt5(this, RyRPy.yzolvGg))).f6rOkeW.getValue()).f6rOkeW == 1);
        } else {
            if (i != 2) {
                Analytics_xd5R7wH.UgSSdblux("Unknown Focusability");
                return null;
            }
            Ads_z = false;
        }
        gvxk2.f6rOkeW = Ads_z;
        WPeoRG wPeoRG = this.ADIKda;
        if (!wPeoRG.v1apS) {
            C7CkTP.whjgU("visitAncestors called on an unattached node");
        }
        WPeoRG wPeoRG2 = this.ADIKda;
        MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(this);
        loop0: while (tGbU5au != null) {
            if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 3072) != 0) {
                while (wPeoRG2 != null) {
                    int i2 = wPeoRG2.QVd7WzeM;
                    if ((i2 & 3072) != 0) {
                        if (wPeoRG2 != wPeoRG && (i2 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i2 & 2048) != 0) {
                            ?? r7 = 0;
                            QHaOL qHaOL = wPeoRG2;
                            while (qHaOL != 0) {
                                if (qHaOL instanceof TOVfE716) {
                                    ((TOVfE716) qHaOL).lfEweIeJ(gvxk2);
                                } else if ((qHaOL.QVd7WzeM & 2048) != 0 && (qHaOL instanceof QHaOL)) {
                                    WPeoRG wPeoRG3 = qHaOL.kYyJL6z;
                                    int i3 = 0;
                                    qHaOL = qHaOL;
                                    r7 = r7;
                                    while (wPeoRG3 != null) {
                                        if ((wPeoRG3.QVd7WzeM & 2048) != 0) {
                                            i3++;
                                            r7 = r7;
                                            if (i3 == 1) {
                                                qHaOL = wPeoRG3;
                                            } else {
                                                if (r7 == 0) {
                                                    r7 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (qHaOL != 0) {
                                                    r7.ezDzCv6(qHaOL);
                                                    qHaOL = 0;
                                                }
                                                r7.ezDzCv6(wPeoRG3);
                                            }
                                        }
                                        wPeoRG3 = wPeoRG3.LyrUgTu;
                                        qHaOL = qHaOL;
                                        r7 = r7;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                qHaOL = EffectDef_ts0.j8bBm6Bc(r7);
                            }
                        }
                    }
                    wPeoRG2 = wPeoRG2.yzolvGg;
                }
            }
            tGbU5au = tGbU5au.O6GpiiET();
            wPeoRG2 = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
        }
        return gvxk2;
    }
}
