package defpackage;

/* loaded from: classes.dex */
public final class hj4jAKiC6 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public /* synthetic */ float QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public hj4jAKiC6(dBb5moj dbb5moj, float f, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = dbb5moj;
        this.QVd7WzeM = f;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.ETXmI;
        switch (i) {
            case 0:
                hj4jAKiC6 hj4jakic6 = new hj4jAKiC6((Graphics_YhKCKO03) obj2, skjdi);
                hj4jakic6.QVd7WzeM = ((Number) obj).floatValue();
                return hj4jakic6;
            default:
                return new hj4jAKiC6((dBb5moj) obj2, this.QVd7WzeM, skjdi);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((hj4jAKiC6) create(Float.valueOf(((Number) obj).floatValue()), (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                return ((hj4jAKiC6) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r10 == r3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
    
        r10 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (r10 != r3) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        r10 = UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        if (r10 != r3) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r10 == r3) goto L24;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        int i = this.ADIKda;
        Object obj2 = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                Graphics_YhKCKO03 yhKCKO03 = (Graphics_YhKCKO03) obj2;
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    float f = this.QVd7WzeM;
                    Object HFMOOd6dn = yhKCKO03.f6rOkeW.ul9uLJUM.ADIKda.HFMOOd6dn(cSlMYE7u.l844Z);
                    HZG6iE9 hZG6iE9 = (HZG6iE9) (HFMOOd6dn != null ? HFMOOd6dn : null);
                    if (hZG6iE9 == null) {
                        throw v9PYFr2V.l844Z("Required value was null.");
                    }
                    GXIrryl0 gXIrryl0 = new GXIrryl0((Float.floatToRawIntBits(TimelineKeyframeEngine.ezDzCv6) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
                    this.AAWjF6fH = 1;
                    obj = hZG6iE9.invoke(gXIrryl0, this);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return new Float(Float.intBitsToFloat((int) (((GXIrryl0) obj).f6rOkeW & 4294967295L)));
            default:
                int i3 = this.AAWjF6fH;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    float f2 = this.QVd7WzeM;
                    this.AAWjF6fH = 1;
                    WorkMgr_xPpWBp xppwbp = ((dBb5moj) obj2).ul9uLJUM;
                    Object value = ((DataModel_V5wTnZ) xppwbp.HFMOOd6dn).getValue();
                    Object ezDzCv6 = xppwbp.ezDzCv6(xppwbp.VqSO4Lt(), f2, value);
                    boolean booleanValue = ((Boolean) ((dLG4I) xppwbp.ul9uLJUM).invoke(ezDzCv6)).booleanValue();
                    ThEksu thEksu = ThEksu.ADIKda;
                    if (!booleanValue) {
                        whjgU = xppwbp.whjgU(value, thEksu, new LIY2AEG3p(xppwbp, f2, null), this);
                        if (whjgU != chvqd) {
                            whjgU = rHta768t;
                            break;
                        }
                    } else {
                        whjgU = xppwbp.whjgU(ezDzCv6, thEksu, new LIY2AEG3p(xppwbp, f2, null), this);
                        if (whjgU != chvqd) {
                            whjgU = rHta768t;
                            break;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return rHta768t;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public hj4jAKiC6(Graphics_YhKCKO03 yhKCKO03, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = yhKCKO03;
    }
}
