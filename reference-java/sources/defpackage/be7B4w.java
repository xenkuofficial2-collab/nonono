package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class be7B4w implements YwNa7r {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ be7B4w(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f6rOkeW(rZ08VwV84 rz08vwv84, Skjdi skjdi) {
        I7cfcp2y9 i7cfcp2y9;
        int i;
        if (skjdi instanceof I7cfcp2y9) {
            i7cfcp2y9 = (I7cfcp2y9) skjdi;
            int i2 = i7cfcp2y9.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                i7cfcp2y9.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = i7cfcp2y9.AAWjF6fH;
                i = i7cfcp2y9.ETXmI;
                Skjdi skjdi2 = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    Graphics_RyQn1YFc ryQn1YFc = new Graphics_RyQn1YFc((VyuNBw) this.AAWjF6fH, rz08vwv84, skjdi2, 7);
                    i7cfcp2y9.ADIKda = rz08vwv84;
                    i7cfcp2y9.ETXmI = 1;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, ryQn1YFc, i7cfcp2y9);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rz08vwv84 = i7cfcp2y9.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                ((bcOBOeMNL) this.QVd7WzeM).setValue(new VaGqy(rz08vwv84, (Map) obj));
                return RHta768t.f6rOkeW;
            }
        }
        i7cfcp2y9 = new I7cfcp2y9(this, skjdi);
        Object obj2 = i7cfcp2y9.AAWjF6fH;
        i = i7cfcp2y9.ETXmI;
        Skjdi skjdi22 = null;
        if (i != 0) {
        }
        ((bcOBOeMNL) this.QVd7WzeM).setValue(new VaGqy(rz08vwv84, (Map) obj2));
        return RHta768t.f6rOkeW;
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0353  */
    @Override // defpackage.YwNa7r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(Object obj, Skjdi skjdi) {
        r9639ZwaS r9639zwas;
        Object obj2;
        int i;
        yGORWuGp3 ygorwugp3;
        Object obj3;
        int i2;
        String X1e9Mo2D;
        be7B4w be7b4w = this;
        Object obj4 = obj;
        int i3 = be7b4w.ADIKda;
        cHVQD chvqd = cHVQD.ADIKda;
        Object[] objArr = null;
        Skjdi skjdi2 = null;
        Object obj5 = be7b4w.QVd7WzeM;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj6 = be7b4w.AAWjF6fH;
        switch (i3) {
            case 0:
                return be7b4w.f6rOkeW((rZ08VwV84) obj4, skjdi);
            case 1:
                if (skjdi instanceof r9639ZwaS) {
                    r9639zwas = (r9639ZwaS) skjdi;
                    int i4 = r9639zwas.QVd7WzeM;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        r9639zwas.QVd7WzeM = i4 - Integer.MIN_VALUE;
                        obj2 = r9639zwas.AAWjF6fH;
                        i = r9639zwas.QVd7WzeM;
                        if (i != 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj2);
                            r9639zwas.ADIKda = be7b4w;
                            r9639zwas.yzolvGg = obj4;
                            r9639zwas.QVd7WzeM = 1;
                            obj2 = ((QNWcsaL3) obj6).invoke(obj4, r9639zwas);
                            if (obj2 == chvqd) {
                                return chvqd;
                            }
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                be7b4w = r9639zwas.ADIKda;
                                UI_s6jImW7A.rGxYDgGQl(obj2);
                                objArr = 1;
                                if (objArr != null) {
                                    return rHta768t;
                                }
                                throw new K1RHrz(be7b4w);
                            }
                            Object obj7 = r9639zwas.yzolvGg;
                            be7B4w be7b4w2 = r9639zwas.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj2);
                            obj4 = obj7;
                            be7b4w = be7b4w2;
                        }
                        if (((Boolean) obj2).booleanValue()) {
                            YwNa7r ywNa7r = (YwNa7r) be7b4w.QVd7WzeM;
                            r9639zwas.ADIKda = be7b4w;
                            r9639zwas.yzolvGg = null;
                            r9639zwas.QVd7WzeM = 2;
                            if (ywNa7r.ul9uLJUM(obj4, r9639zwas) == chvqd) {
                                return chvqd;
                            }
                            objArr = 1;
                        }
                        if (objArr != null) {
                        }
                    }
                }
                r9639zwas = new r9639ZwaS(be7b4w, skjdi);
                obj2 = r9639zwas.AAWjF6fH;
                i = r9639zwas.QVd7WzeM;
                if (i != 0) {
                }
                if (((Boolean) obj2).booleanValue()) {
                }
                if (objArr != null) {
                }
            case 2:
                if (skjdi instanceof yGORWuGp3) {
                    ygorwugp3 = (yGORWuGp3) skjdi;
                    int i5 = ygorwugp3.QVd7WzeM;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        ygorwugp3.QVd7WzeM = i5 - Integer.MIN_VALUE;
                        obj3 = ygorwugp3.AAWjF6fH;
                        i2 = ygorwugp3.QVd7WzeM;
                        if (i2 != 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj3);
                            ygorwugp3.ADIKda = be7b4w;
                            ygorwugp3.yzolvGg = obj4;
                            ygorwugp3.QVd7WzeM = 1;
                            obj3 = ((HZG6iE9) obj6).invoke(obj4, ygorwugp3);
                            if (obj3 == chvqd) {
                                return chvqd;
                            }
                        } else {
                            if (i2 != 1) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj8 = ygorwugp3.yzolvGg;
                            be7B4w be7b4w3 = ygorwugp3.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj3);
                            obj4 = obj8;
                            be7b4w = be7b4w3;
                        }
                        if (((Boolean) obj3).booleanValue()) {
                            return rHta768t;
                        }
                        ((DataModel_EyVXRY) be7b4w.QVd7WzeM).ADIKda = obj4;
                        throw new K1RHrz(be7b4w);
                    }
                }
                ygorwugp3 = new yGORWuGp3(be7b4w, skjdi);
                obj3 = ygorwugp3.AAWjF6fH;
                i2 = ygorwugp3.QVd7WzeM;
                if (i2 != 0) {
                }
                if (((Boolean) obj3).booleanValue()) {
                }
            case 3:
                iUNvx iunvx = (iUNvx) obj4;
                vit9f vit9fVar = (vit9f) obj5;
                V4v3QFHZ v4v3QFHZ = (V4v3QFHZ) obj6;
                if ((iunvx instanceof e0TR9usRJ) || (iunvx instanceof BJYb9yTA) || (iunvx instanceof Vn6PGL)) {
                    v4v3QFHZ.f6rOkeW(iunvx);
                } else if (iunvx instanceof CqWp6) {
                    v4v3QFHZ.ADIKda(((CqWp6) iunvx).f6rOkeW);
                } else if (iunvx instanceof eQB6ViE84) {
                    v4v3QFHZ.ADIKda(((eQB6ViE84) iunvx).f6rOkeW);
                } else if (iunvx instanceof RGoCLKT) {
                    v4v3QFHZ.ADIKda(((RGoCLKT) iunvx).f6rOkeW);
                } else if (iunvx instanceof PHSQKfgDR) {
                    v4v3QFHZ.ADIKda(((PHSQKfgDR) iunvx).f6rOkeW);
                }
                Object[] objArr2 = v4v3QFHZ.f6rOkeW;
                int i6 = v4v3QFHZ.whjgU;
                int i7 = 0;
                for (int Ads_i8 = 0; Ads_i8 < i6; Ads_i8++) {
                    iUNvx iunvx2 = (iUNvx) objArr2[Ads_i8];
                    if (iunvx2 instanceof e0TR9usRJ) {
                        vit9fVar.getClass();
                        i7 |= 2;
                    } else if (iunvx2 instanceof BJYb9yTA) {
                        vit9fVar.getClass();
                        i7 |= 1;
                    } else if (iunvx2 instanceof Vn6PGL) {
                        vit9fVar.getClass();
                        i7 |= 4;
                    }
                }
                vit9fVar.whjgU.ADIKda(i7);
                return rHta768t;
            case 4:
                CASQOO casqoo = (CASQOO) obj4;
                clnTCv2M clntcv2m = (clnTCv2M) obj6;
                if (EffectDef_kpF3wsvz.efpUr(casqoo, NwOykyBI.f6rOkeW)) {
                    X1e9Mo2D = clntcv2m.LnDlkKm();
                } else if (EffectDef_kpF3wsvz.efpUr(casqoo, CJIR3A.f6rOkeW)) {
                    X1e9Mo2D = clntcv2m.wJeV5k();
                } else {
                    if (!(casqoo instanceof shvNfoec)) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    X1e9Mo2D = clntcv2m.X1e9Mo2D();
                }
                Object whjgU = RbHtkTk.whjgU((RbHtkTk) obj5, X1e9Mo2D, skjdi);
                return whjgU == chvqd ? whjgU : rHta768t;
            case 5:
                DataModel_yluye yluyeVar = (DataModel_yluye) obj4;
                long j = ((vGids) obj6).l844Z;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj5;
                long longValue = ((Number) yluyeVar.ADIKda).longValue();
                if (((Boolean) yluyeVar.AAWjF6fH).booleanValue()) {
                    NVU1I76T nvu1i76t = ((WcEWMG) bcoboemnl.getValue()).UgSSdblux;
                    if (nvu1i76t.pCMOplmOO()) {
                        nvu1i76t.AAWjF6fH();
                    }
                }
                if (longValue != j) {
                    WcEWMG wcEWMG = (WcEWMG) bcoboemnl.getValue();
                    wcEWMG.UgSSdblux.ETXmI(j, ((Number) wcEWMG.QVd7WzeM.getValue()).longValue());
                }
                return rHta768t;
            case 6:
                iUNvx iunvx3 = (iUNvx) obj4;
                PoseTrack_G7Hn2 g7Hn2 = (PoseTrack_G7Hn2) obj6;
                if (!(iunvx3 instanceof Nl46VIvX)) {
                    umLoksz umloksz = (umLoksz) obj5;
                    UI_iu0 iu0Var = g7Hn2.wG8XtF;
                    float f = TimelineKeyframeEngine.ezDzCv6;
                    if (iu0Var == null) {
                        boolean Ads_z = g7Hn2.kYyJL6z;
                        SirIUQ sirIUQ = g7Hn2.efpUr;
                        iu0Var = new UI_iu0();
                        iu0Var.ADIKda = Ads_z;
                        iu0Var.AAWjF6fH = sirIUQ;
                        iu0Var.QVd7WzeM = EffectDef_P7QN3tBz.whjgU(TimelineKeyframeEngine.ezDzCv6);
                        iu0Var.ETXmI = new ArrayList();
                        EffectDef_ZbzY8.O6GpiiET(g7Hn2);
                        g7Hn2.wG8XtF = iu0Var;
                    }
                    ArrayList arrayList = (ArrayList) iu0Var.ETXmI;
                    if (iunvx3 instanceof e0TR9usRJ) {
                        arrayList.add(iunvx3);
                    } else if (iunvx3 instanceof CqWp6) {
                        arrayList.remove(((CqWp6) iunvx3).f6rOkeW);
                    } else if (iunvx3 instanceof BJYb9yTA) {
                        arrayList.add(iunvx3);
                    } else if (iunvx3 instanceof eQB6ViE84) {
                        arrayList.remove(((eQB6ViE84) iunvx3).f6rOkeW);
                    } else if (iunvx3 instanceof AbNhK6) {
                        arrayList.add(iunvx3);
                    } else if (iunvx3 instanceof n4xsH6crz) {
                        arrayList.remove(((n4xsH6crz) iunvx3).f6rOkeW);
                    } else if (iunvx3 instanceof Eg65rEP) {
                        arrayList.remove(((Eg65rEP) iunvx3).f6rOkeW);
                    }
                    iUNvx iunvx4 = (iUNvx) BVWVeKmIb.NrZbcH(arrayList);
                    if (!EffectDef_kpF3wsvz.efpUr((iUNvx) iu0Var.yzolvGg, iunvx4)) {
                        if (iunvx4 != null) {
                            ((SirIUQ) iu0Var.AAWjF6fH).f6rOkeW();
                            boolean z2 = iunvx4 instanceof e0TR9usRJ;
                            if (z2) {
                                f = 0.08f;
                            } else if (iunvx4 instanceof BJYb9yTA) {
                                f = 0.1f;
                            } else if (iunvx4 instanceof AbNhK6) {
                                f = 0.16f;
                            }
                            vMk1WY vmk1wy = Jqdj66pz.f6rOkeW;
                            if (!z2) {
                                if (iunvx4 instanceof BJYb9yTA) {
                                    vmk1wy = new vMk1WY(45, 0, LYqOGN.ezDzCv6);
                                } else if (iunvx4 instanceof AbNhK6) {
                                    vmk1wy = new vMk1WY(45, 0, LYqOGN.ezDzCv6);
                                }
                            }
                            EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new SbVl8T(iu0Var, f, vmk1wy, null), 3);
                        } else {
                            iUNvx iunvx5 = (iUNvx) iu0Var.yzolvGg;
                            vMk1WY vmk1wy2 = Jqdj66pz.f6rOkeW;
                            if (!(iunvx5 instanceof e0TR9usRJ) && !(iunvx5 instanceof BJYb9yTA) && (iunvx5 instanceof AbNhK6)) {
                                vmk1wy2 = new vMk1WY(150, 0, LYqOGN.ezDzCv6);
                            }
                            EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new Graphics_cGuGna(iu0Var, vmk1wy2, skjdi2, 19), 3);
                        }
                        iu0Var.yzolvGg = iunvx4;
                    }
                } else if (g7Hn2.JDp16) {
                    g7Hn2.SVzd8((Nl46VIvX) iunvx3);
                } else {
                    g7Hn2.rDKpR1.f6rOkeW(iunvx3);
                }
                return rHta768t;
            case 7:
                long j2 = ((GXIrryl0) obj4).f6rOkeW;
                trRDpaY trrdpay = (trRDpaY) obj6;
                if ((((GXIrryl0) trrdpay.ul9uLJUM()).f6rOkeW & 9223372034707292159L) == 9205357640488583168L || (j2 & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (((GXIrryl0) trrdpay.ul9uLJUM()).f6rOkeW & 4294967295L)) == Float.intBitsToFloat((int) (j2 & 4294967295L))) {
                    Object l844Z = trrdpay.l844Z(skjdi, new GXIrryl0(j2));
                    return l844Z == chvqd ? l844Z : rHta768t;
                }
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj5, null, null, new XV0gxQ(trrdpay, j2, (Skjdi) null, 4), 3);
                return rHta768t;
            case 8:
                iUNvx iunvx6 = (iUNvx) obj4;
                DataModel_xFIPftT xfipftt = (DataModel_xFIPftT) obj6;
                if (iunvx6 instanceof Vn6PGL) {
                    xfipftt.ADIKda++;
                } else if (iunvx6 instanceof RGoCLKT) {
                    xfipftt.ADIKda--;
                } else if (iunvx6 instanceof PHSQKfgDR) {
                    xfipftt.ADIKda--;
                }
                boolean z3 = xfipftt.ADIKda > 0;
                PoseTrack_ClAra clAra = (PoseTrack_ClAra) obj5;
                if (clAra.nccOKIk2y != z3) {
                    clAra.nccOKIk2y = z3;
                    EffectDef_q6Jrxn.kYyJL6z(clAra);
                }
                return rHta768t;
            default:
                ((Pfw1zVquz) obj6).f6rOkeW((WorkMgr_JfxwV) obj5, (BRJ3OYtB) obj4);
                return rHta768t;
        }
    }
}
