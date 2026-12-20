package defpackage;

/* loaded from: classes.dex */
public abstract class fAc3BN0 {
    public static final jKCVpB2J f6rOkeW = new jKCVpB2J(KJ6awnFR5.efpUr);

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(RNXFoiq01 rNXFoiq01, S0zrp61M s0zrp61M, ZoQjxgQI zoQjxgQI) {
        Dc0Gd81v dc0Gd81v;
        int i;
        if (zoQjxgQI instanceof Dc0Gd81v) {
            dc0Gd81v = (Dc0Gd81v) zoQjxgQI;
            int i2 = dc0Gd81v.AAWjF6fH;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dc0Gd81v.AAWjF6fH = i2 - Integer.MIN_VALUE;
                Object obj = dc0Gd81v.ADIKda;
                i = dc0Gd81v.AAWjF6fH;
                if (i == 0) {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return;
                    } else {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        Analytics_xd5R7wH.AAWjF6fH();
                        return;
                    }
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (!rNXFoiq01.ADIKda.v1apS) {
                    Analytics_hLre3N.wZgCypW("establishTextInputSession called from an unattached node");
                    return;
                }
                G03L4g M2b6zB = EffectDef_ts0.M2b6zB(rNXFoiq01);
                SLvc5Mh sLvc5Mh = (SLvc5Mh) EffectDef_ts0.tGbU5au(rNXFoiq01).Nz1TwXGk;
                sLvc5Mh.getClass();
                if (EffectDef_IbZHUkiv.WfEYtijf(sLvc5Mh, f6rOkeW) != null) {
                    Analytics_hLre3N.K9OlLG();
                    return;
                } else {
                    dc0Gd81v.AAWjF6fH = 1;
                    whjgU(M2b6zB, s0zrp61M, dc0Gd81v);
                    return;
                }
            }
        }
        dc0Gd81v = new Dc0Gd81v(zoQjxgQI);
        Object obj2 = dc0Gd81v.ADIKda;
        i = dc0Gd81v.AAWjF6fH;
        if (i == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(G03L4g g03L4g, HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        OV9mo0R oV9mo0R;
        int i;
        if (zoQjxgQI instanceof OV9mo0R) {
            oV9mo0R = (OV9mo0R) zoQjxgQI;
            int i2 = oV9mo0R.AAWjF6fH;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oV9mo0R.AAWjF6fH = i2 - Integer.MIN_VALUE;
                Object obj = oV9mo0R.ADIKda;
                i = oV9mo0R.AAWjF6fH;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    oV9mo0R.AAWjF6fH = 1;
                    ((Graphics_x1Yof7A) g03L4g).j8bBm6Bc(hZG6iE9, oV9mo0R);
                    return;
                } else if (i == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Analytics_xd5R7wH.AAWjF6fH();
                    return;
                } else if (i != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Analytics_xd5R7wH.AAWjF6fH();
                    return;
                }
            }
        }
        oV9mo0R = new OV9mo0R(zoQjxgQI);
        Object obj2 = oV9mo0R.ADIKda;
        i = oV9mo0R.AAWjF6fH;
        if (i != 0) {
        }
    }
}
