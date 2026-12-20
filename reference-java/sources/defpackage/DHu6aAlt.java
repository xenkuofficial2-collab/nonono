package defpackage;

/* loaded from: classes.dex */
public final class DHu6aAlt implements YwNa7r {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object ETXmI;
    public final Object QVd7WzeM;

    public DHu6aAlt(YwNa7r ywNa7r, URTwCe9Pt uRTwCe9Pt) {
        this.ADIKda = 3;
        this.AAWjF6fH = uRTwCe9Pt;
        this.QVd7WzeM = EffectDef_dw.rinpGNjq6(uRTwCe9Pt);
        this.ETXmI = new Graphics_cGuGna(ywNa7r, null, 22);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
    
        if (r0.ul9uLJUM(r1, r3) == r8) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        if (((defpackage.YwNa7r) r11).ul9uLJUM(r1, r3) == r8) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
    
        if (r2 == r8) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0101  */
    @Override // defpackage.YwNa7r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(Object obj, Skjdi skjdi) {
        ulbdyJYX8 ulbdyjyx8;
        int i;
        RD9oBhs rD9oBhs;
        int i2;
        DHu6aAlt dHu6aAlt = this;
        Object obj2 = obj;
        int i3 = dHu6aAlt.ADIKda;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = dHu6aAlt.ETXmI;
        Object obj4 = dHu6aAlt.QVd7WzeM;
        Object obj5 = dHu6aAlt.AAWjF6fH;
        switch (i3) {
            case 0:
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj5;
                if (skjdi instanceof ulbdyJYX8) {
                    ulbdyjyx8 = (ulbdyJYX8) skjdi;
                    int i4 = ulbdyjyx8.ETXmI;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        ulbdyjyx8.ETXmI = i4 - Integer.MIN_VALUE;
                        Object obj6 = ulbdyjyx8.AAWjF6fH;
                        i = ulbdyjyx8.ETXmI;
                        if (i != 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj6);
                            lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) eyVXRY.ADIKda;
                            if (lbpc7rgt0 != null) {
                                lbpc7rgt0.f6rOkeW(new ydZglyZfz());
                                ulbdyjyx8.ADIKda = obj2;
                                ulbdyjyx8.ETXmI = 1;
                                if (lbpc7rgt0.v1apS(ulbdyjyx8) == chvqd) {
                                    return chvqd;
                                }
                            }
                        } else {
                            if (i != 1) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            obj2 = ulbdyjyx8.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj6);
                        }
                        umLoksz umloksz = (umLoksz) obj4;
                        eyVXRY.ADIKda = EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, Pi26iq7t.ETXmI, new WorkMgr_AkL4EL2G4((HZG6iE9) obj3, obj2, umloksz, (Skjdi) null, 1), 1);
                        return rHta768t;
                    }
                }
                ulbdyjyx8 = new ulbdyJYX8(dHu6aAlt, skjdi);
                Object obj62 = ulbdyjyx8.AAWjF6fH;
                i = ulbdyjyx8.ETXmI;
                if (i != 0) {
                }
                umLoksz umloksz2 = (umLoksz) obj4;
                eyVXRY.ADIKda = EffectDef_kpF3wsvz.udFZ2CUi(umloksz2, null, Pi26iq7t.ETXmI, new WorkMgr_AkL4EL2G4((HZG6iE9) obj3, obj2, umloksz2, (Skjdi) null, 1), 1);
                return rHta768t;
            case 1:
                makpzB makpzb = (makpzB) obj4;
                ((zmkw5BaB) obj5).setValue(Boolean.valueOf(((Boolean) obj2).booleanValue() ? ((Boolean) ((HZG6iE9) ((bcOBOeMNL) obj3).getValue()).invoke(makpzb.ezDzCv6(), makpzb.ul9uLJUM.getValue())).booleanValue() : false));
                return rHta768t;
            case 2:
                if (skjdi instanceof RD9oBhs) {
                    rD9oBhs = (RD9oBhs) skjdi;
                    int i5 = rD9oBhs.yzolvGg;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        rD9oBhs.yzolvGg = i5 - Integer.MIN_VALUE;
                        Object obj7 = rD9oBhs.QVd7WzeM;
                        i2 = rD9oBhs.yzolvGg;
                        if (i2 != 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj7);
                            if (!((DataModel_TXEfk3) obj5).ADIKda) {
                                rD9oBhs.ADIKda = dHu6aAlt;
                                rD9oBhs.AAWjF6fH = obj2;
                                rD9oBhs.yzolvGg = 2;
                                obj7 = ((HZG6iE9) obj3).invoke(obj2, rD9oBhs);
                                break;
                            } else {
                                rD9oBhs.yzolvGg = 1;
                                break;
                            }
                        } else {
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    Object obj8 = rD9oBhs.AAWjF6fH;
                                    DHu6aAlt dHu6aAlt2 = rD9oBhs.ADIKda;
                                    UI_s6jImW7A.rGxYDgGQl(obj7);
                                    obj2 = obj8;
                                    dHu6aAlt = dHu6aAlt2;
                                    if (!((Boolean) obj7).booleanValue()) {
                                        ((DataModel_TXEfk3) dHu6aAlt.AAWjF6fH).ADIKda = true;
                                        YwNa7r ywNa7r = (YwNa7r) dHu6aAlt.QVd7WzeM;
                                        rD9oBhs.ADIKda = null;
                                        rD9oBhs.AAWjF6fH = null;
                                        rD9oBhs.yzolvGg = 3;
                                        break;
                                    }
                                    return rHta768t;
                                }
                                if (i2 != 3) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                            }
                            UI_s6jImW7A.rGxYDgGQl(obj7);
                            return rHta768t;
                        }
                        return chvqd;
                    }
                }
                rD9oBhs = new RD9oBhs(dHu6aAlt, skjdi);
                Object obj72 = rD9oBhs.QVd7WzeM;
                i2 = rD9oBhs.yzolvGg;
                if (i2 != 0) {
                }
                return chvqd;
            default:
                Object ABtCvv = EffectDef_VVuLd.ABtCvv((URTwCe9Pt) obj5, obj2, obj4, (Graphics_cGuGna) obj3, skjdi);
                return ABtCvv == chvqd ? ABtCvv : rHta768t;
        }
    }

    public /* synthetic */ DHu6aAlt(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }
}
