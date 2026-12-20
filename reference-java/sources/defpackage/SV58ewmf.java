package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class SV58ewmf implements dLG4I {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Object VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ SV58ewmf(wrznDVW wrzndvw, long j, HZG6iE9 hZG6iE9, rTBE8GKt rtbe8gkt, NVU1I76T nvu1i76t, long j2, DataModel_cC6426 cc6426, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        this.ADIKda = 1;
        this.LyrUgTu = wrzndvw;
        this.AAWjF6fH = j;
        this.wZgCypW = hZG6iE9;
        this.K9OlLG = rtbe8gkt;
        this.VqSO4Lt = nvu1i76t;
        this.QVd7WzeM = j2;
        this.qLct9R1Ik = cc6426;
        this.ETXmI = bcoboemnl;
        this.yzolvGg = bcoboemnl2;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0224  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        Object next;
        char c;
        GXIrryl0 gXIrryl0;
        float f;
        Long l;
        rTBE8GKt rtbe8gkt;
        NVU1I76T nvu1i76t;
        long j;
        boolean wG8XtF;
        HZG6iE9 hZG6iE9;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.qLct9R1Ik;
        Object obj3 = this.VqSO4Lt;
        Object obj4 = this.K9OlLG;
        Object obj5 = this.wZgCypW;
        Object obj6 = this.yzolvGg;
        Object obj7 = this.ETXmI;
        Object obj8 = this.LyrUgTu;
        switch (i) {
            case 0:
                XNqlM46 xNqlM46 = (XNqlM46) obj8;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj3;
                dLG4I dlg4i = (dLG4I) obj2;
                GXIrryl0 gXIrryl02 = (GXIrryl0) obj;
                float f2 = (int) (((PoseTrack_QktTpJUK) xNqlM46).lfEweIeJ >> 32);
                Iterator it = ((List) ((bcOBOeMNL) obj7).getValue()).iterator();
                boolean hasNext = it.hasNext();
                long j2 = this.AAWjF6fH;
                long j3 = this.QVd7WzeM;
                if (hasNext) {
                    next = it.next();
                    if (it.hasNext()) {
                        float f3 = j3;
                        c = ' ';
                        gXIrryl0 = gXIrryl02;
                        float abs = Math.abs((((((Number) next).longValue() - j2) / f3) * f2) - Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)));
                        while (true) {
                            Object next2 = it.next();
                            f = f2;
                            float abs2 = Math.abs((((((Number) next2).longValue() - j2) / f3) * f) - Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> 32)));
                            if (Float.compare(abs, abs2) > 0) {
                                next = next2;
                                abs = abs2;
                            }
                            if (!it.hasNext()) {
                                Long l2 = (Long) next;
                                l = (l2 != null || Math.abs(((((float) (l2.longValue() - j2)) / ((float) j3)) * f) - Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> c))) >= ((PoseTrack_QktTpJUK) xNqlM46).f6rOkeW() * 12.0f) ? null : l2;
                                bcoboemnl.setValue(l);
                                bcoboemnl2.setValue(l);
                                if (l == null) {
                                    ((dLG4I) bcoboemnl3.getValue()).invoke(((Model3D_eCfmV) bcoboemnl4.getValue()).Jtx7w0m(EffectDef_r20.yzolvGg(dlg4i, j2, j3, Float.intBitsToFloat((int) (gXIrryl0.f6rOkeW >> c)), f)));
                                    break;
                                }
                            } else {
                                f2 = f;
                            }
                        }
                    } else {
                        f = f2;
                        c = ' ';
                    }
                } else {
                    f = f2;
                    c = ' ';
                    next = null;
                }
                gXIrryl0 = gXIrryl02;
                Long l22 = (Long) next;
                if (l22 != null) {
                }
                bcoboemnl.setValue(l);
                bcoboemnl2.setValue(l);
                if (l == null) {
                }
                break;
            case 1:
                wrznDVW wrzndvw = (wrznDVW) obj8;
                HZG6iE9 hZG6iE92 = (HZG6iE9) obj5;
                rTBE8GKt rtbe8gkt2 = (rTBE8GKt) obj4;
                NVU1I76T nvu1i76t2 = (NVU1I76T) obj3;
                DataModel_cC6426 cc6426 = (DataModel_cC6426) obj2;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj7;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj6;
                long longValue = ((Long) obj).longValue();
                long j4 = wrzndvw.pCMOplmOO;
                long max = Math.max(j4, wrzndvw.ezDzCv6(this.AAWjF6fH) - 1);
                long j5 = -longValue;
                long j6 = j5 / 1000;
                if (j5 % 1000 != 0 && (j5 ^ 1000) < 0) {
                    j6--;
                }
                long j7 = -j6;
                long longValue2 = ((Number) hZG6iE92.invoke(wrzndvw, Long.valueOf(j4))).longValue();
                long abs3 = Math.abs(longValue2 - j7);
                if (longValue2 == j7) {
                    j = j4;
                    rtbe8gkt = rtbe8gkt2;
                    nvu1i76t = nvu1i76t2;
                } else {
                    long j8 = abs3;
                    long j9 = longValue2;
                    long j10 = j4;
                    while (true) {
                        if (j4 < max) {
                            long j11 = j4;
                            long min = Math.min(j11 + 20, max);
                            long longValue3 = ((Number) hZG6iE92.invoke(wrzndvw, Long.valueOf(min))).longValue();
                            if (j9 < j7) {
                                rtbe8gkt = rtbe8gkt2;
                                nvu1i76t = nvu1i76t2;
                                wG8XtF = EffectDef_swMCD5Wa.wG8XtF(longValue3 * 1000, j7);
                            } else {
                                rtbe8gkt = rtbe8gkt2;
                                nvu1i76t = nvu1i76t2;
                                wG8XtF = EffectDef_swMCD5Wa.wG8XtF(longValue, longValue3);
                            }
                            if (wG8XtF) {
                                long j12 = j11 + 1;
                                if (j12 <= min) {
                                    while (true) {
                                        hZG6iE9 = hZG6iE92;
                                        long longValue4 = ((Number) hZG6iE92.invoke(wrzndvw, Long.valueOf(j12))).longValue();
                                        if (j9 < j7 ? EffectDef_swMCD5Wa.wG8XtF(longValue4 * 1000, j7) : EffectDef_swMCD5Wa.wG8XtF(longValue, longValue4)) {
                                            j = j12;
                                        } else if (j12 != min) {
                                            j12++;
                                            hZG6iE92 = hZG6iE9;
                                        }
                                    }
                                }
                            }
                            hZG6iE9 = hZG6iE92;
                            long abs4 = Math.abs(longValue3 - j7);
                            if (abs4 < j8) {
                                j8 = abs4;
                                j10 = min;
                            }
                            rtbe8gkt2 = rtbe8gkt;
                            nvu1i76t2 = nvu1i76t;
                            hZG6iE92 = hZG6iE9;
                            j9 = longValue3;
                            j4 = min;
                        } else {
                            rtbe8gkt = rtbe8gkt2;
                            nvu1i76t = nvu1i76t2;
                            j = j10;
                        }
                    }
                }
                Timeline_G5BExk.nEZWLFa(rtbe8gkt, nvu1i76t, this.QVd7WzeM, cc6426, bcoboemnl5, bcoboemnl6, j);
                break;
            default:
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                ((GLRender_lntaN) obj8).yzolvGg(wrzndvw2, (float[]) obj7, this.AAWjF6fH, this.QVd7WzeM, (List) obj6, (Map) obj5, (Map) obj4, (Map) obj3, (Map) obj2, -1L, -1);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ SV58ewmf(Object obj, Object obj2, long j, long j2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i) {
        this.ADIKda = i;
        this.LyrUgTu = obj;
        this.ETXmI = obj2;
        this.AAWjF6fH = j;
        this.QVd7WzeM = j2;
        this.yzolvGg = obj3;
        this.wZgCypW = obj4;
        this.K9OlLG = obj5;
        this.VqSO4Lt = obj6;
        this.qLct9R1Ik = obj7;
    }
}
