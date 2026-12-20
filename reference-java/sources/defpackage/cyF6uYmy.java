package defpackage;

/* loaded from: classes.dex */
public interface cyF6uYmy extends vjDYg7, sBrs9isV1 {
    default GLRender_Nah0nt vm8bbaTX() {
        return ShasyYA.LyrUgTu;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [cyF6uYmy, sBrs9isV1] */
    @Override // defpackage.vjDYg7
    default Object whjgU(wdpiQb wdpiqb) {
        wCoRN wcorn;
        WPeoRG wPeoRG = (WPeoRG) this;
        if (!wPeoRG.ADIKda.v1apS) {
            C7CkTP.f6rOkeW("ModifierLocal accessed from an unattached node");
        }
        if (!wPeoRG.ADIKda.v1apS) {
            C7CkTP.whjgU("visitAncestors called on an unattached node");
        }
        WPeoRG wPeoRG2 = wPeoRG.ADIKda.yzolvGg;
        MKA2OqNGg tGbU5au = EffectDef_ts0.tGbU5au(this);
        while (tGbU5au != null) {
            if ((((WPeoRG) tGbU5au.HyZdy.wZgCypW).ETXmI & 32) != 0) {
                while (wPeoRG2 != null) {
                    if ((wPeoRG2.QVd7WzeM & 32) != 0) {
                        QHaOL qHaOL = wPeoRG2;
                        ?? r3 = 0;
                        while (qHaOL != 0) {
                            if (qHaOL instanceof cyF6uYmy) {
                                cyF6uYmy cyf6uymy = (cyF6uYmy) qHaOL;
                                if (cyf6uymy.vm8bbaTX().v1apS(wdpiqb)) {
                                    return cyf6uymy.vm8bbaTX().JDp16(wdpiqb);
                                }
                            } else if ((qHaOL.QVd7WzeM & 32) != 0 && (qHaOL instanceof QHaOL)) {
                                WPeoRG wPeoRG3 = qHaOL.kYyJL6z;
                                int i = 0;
                                qHaOL = qHaOL;
                                r3 = r3;
                                while (wPeoRG3 != null) {
                                    if ((wPeoRG3.QVd7WzeM & 32) != 0) {
                                        i++;
                                        r3 = r3;
                                        if (i == 1) {
                                            qHaOL = wPeoRG3;
                                        } else {
                                            if (r3 == 0) {
                                                r3 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (qHaOL != 0) {
                                                r3.ezDzCv6(qHaOL);
                                                qHaOL = 0;
                                            }
                                            r3.ezDzCv6(wPeoRG3);
                                        }
                                    }
                                    wPeoRG3 = wPeoRG3.LyrUgTu;
                                    qHaOL = qHaOL;
                                    r3 = r3;
                                }
                                if (i == 1) {
                                }
                            }
                            qHaOL = EffectDef_ts0.j8bBm6Bc(r3);
                        }
                    }
                    wPeoRG2 = wPeoRG2.yzolvGg;
                }
            }
            tGbU5au = tGbU5au.O6GpiiET();
            wPeoRG2 = (tGbU5au == null || (wcorn = tGbU5au.HyZdy) == null) ? null : (ZIqgK) wcorn.LyrUgTu;
        }
        return wdpiqb.f6rOkeW.f6rOkeW();
    }
}
