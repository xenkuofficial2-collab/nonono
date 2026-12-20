package defpackage;

/* loaded from: classes.dex */
public final class ygEQZSW extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ LZbDahwo4 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ ygEQZSW(LZbDahwo4 lZbDahwo4, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = lZbDahwo4;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        LZbDahwo4 lZbDahwo4 = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new ygEQZSW(lZbDahwo4, skjdi, 0);
            case 1:
                return new ygEQZSW(lZbDahwo4, skjdi, 1);
            default:
                return new ygEQZSW(lZbDahwo4, skjdi, 2);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((ygEQZSW) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        r7 = r1.UgSSdblux(r1.QVd7WzeM() + 1, defpackage.EffectDef_vg0.nATouEU(defpackage.TimelineKeyframeEngine.ezDzCv6, defpackage.TimelineKeyframeEngine.ezDzCv6, 7, null), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0088, code lost:
    
        r7 = r1.UgSSdblux(r1.QVd7WzeM() - 1, defpackage.EffectDef_vg0.nATouEU(defpackage.TimelineKeyframeEngine.ezDzCv6, defpackage.TimelineKeyframeEngine.ezDzCv6, 7, null), r7);
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        int i = this.ADIKda;
        LZbDahwo4 lZbDahwo4 = this.QVd7WzeM;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    DFY8Tr9 dFY8Tr9 = iP7rfu.f6rOkeW;
                    if (lZbDahwo4.QVd7WzeM() - 1 < 0 || obj2 != chvqd) {
                        obj2 = rHta768t;
                    }
                    if (obj2 == chvqd) {
                    }
                } else if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
            case 1:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    DFY8Tr9 dFY8Tr92 = iP7rfu.f6rOkeW;
                    if (lZbDahwo4.QVd7WzeM() + 1 >= lZbDahwo4.LyrUgTu() || obj3 != chvqd) {
                        obj3 = rHta768t;
                    }
                    if (obj3 == chvqd) {
                    }
                } else if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
            default:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    Object rGxYDgGQl = FIA8Zj.rGxYDgGQl(lZbDahwo4, ThEksu.ADIKda, new KIdWla(2, skjdi, 3), this);
                    if (rGxYDgGQl != chvqd) {
                        rGxYDgGQl = rHta768t;
                    }
                    if (rGxYDgGQl == chvqd) {
                    }
                } else if (i4 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
        }
        return rHta768t;
    }
}
