package defpackage;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class J38UB {
    public boolean UgSSdblux;
    public final Graphics_x1Yof7A f6rOkeW;
    public final vu2EyTO whjgU = new vu2EyTO(new Kz49Qj5EW[16]);
    public final vu2EyTO ezDzCv6 = new vu2EyTO(new wdpiQb[16]);
    public final vu2EyTO ul9uLJUM = new vu2EyTO(new MKA2OqNGg[16]);
    public final vu2EyTO l844Z = new vu2EyTO(new wdpiQb[16]);

    public J38UB(Graphics_x1Yof7A x1yof7a) {
        this.f6rOkeW = x1yof7a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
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
    public static void whjgU(WPeoRG wPeoRG, wdpiQb wdpiqb, HashSet hashSet) {
        if (!wPeoRG.ADIKda.v1apS) {
            C7CkTP.whjgU("visitSubtreeIf called on an unattached node");
        }
        vu2EyTO vu2eyto = new vu2EyTO(new WPeoRG[16]);
        WPeoRG wPeoRG2 = wPeoRG.ADIKda;
        WPeoRG wPeoRG3 = wPeoRG2.LyrUgTu;
        if (wPeoRG3 == null) {
            EffectDef_ts0.JDp16(vu2eyto, wPeoRG2);
        } else {
            vu2eyto.ezDzCv6(wPeoRG3);
        }
        while (true) {
            int i = vu2eyto.QVd7WzeM;
            if (i == 0) {
                return;
            }
            WPeoRG wPeoRG4 = (WPeoRG) vu2eyto.yzolvGg(i - 1);
            if ((wPeoRG4.ETXmI & 32) != 0) {
                for (WPeoRG wPeoRG5 = wPeoRG4; wPeoRG5 != null; wPeoRG5 = wPeoRG5.LyrUgTu) {
                    if ((wPeoRG5.QVd7WzeM & 32) != 0) {
                        QHaOL qHaOL = wPeoRG5;
                        ?? r5 = 0;
                        while (qHaOL != 0) {
                            if (qHaOL instanceof cyF6uYmy) {
                                cyF6uYmy cyf6uymy = (cyF6uYmy) qHaOL;
                                if (cyf6uymy instanceof Kz49Qj5EW) {
                                    Kz49Qj5EW kz49Qj5EW = (Kz49Qj5EW) cyf6uymy;
                                    if ((kz49Qj5EW.LjzdkTaiR instanceof fMBjbmk) && kz49Qj5EW.u7AVZt5.contains(wdpiqb)) {
                                        hashSet.add(cyf6uymy);
                                    }
                                }
                                if (cyf6uymy.vm8bbaTX().v1apS(wdpiqb)) {
                                    break;
                                }
                            } else if ((qHaOL.QVd7WzeM & 32) != 0 && (qHaOL instanceof QHaOL)) {
                                WPeoRG wPeoRG6 = qHaOL.kYyJL6z;
                                int i2 = 0;
                                qHaOL = qHaOL;
                                r5 = r5;
                                while (wPeoRG6 != null) {
                                    if ((wPeoRG6.QVd7WzeM & 32) != 0) {
                                        i2++;
                                        r5 = r5;
                                        if (i2 == 1) {
                                            qHaOL = wPeoRG6;
                                        } else {
                                            if (r5 == 0) {
                                                r5 = new vu2EyTO(new WPeoRG[16]);
                                            }
                                            if (qHaOL != 0) {
                                                r5.ezDzCv6(qHaOL);
                                                qHaOL = 0;
                                            }
                                            r5.ezDzCv6(wPeoRG6);
                                        }
                                    }
                                    wPeoRG6 = wPeoRG6.LyrUgTu;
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
            }
            EffectDef_ts0.JDp16(vu2eyto, wPeoRG4);
        }
    }

    public final void f6rOkeW() {
        if (this.UgSSdblux) {
            return;
        }
        this.UgSSdblux = true;
        UI_XLz1l xLz1l = new UI_XLz1l(9, this);
        V4v3QFHZ v4v3QFHZ = this.f6rOkeW.Kw4VCW3;
        if (v4v3QFHZ.UgSSdblux(xLz1l) >= 0) {
            return;
        }
        v4v3QFHZ.f6rOkeW(xLz1l);
    }
}
