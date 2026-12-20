package defpackage;

/* loaded from: classes.dex */
public final class NH5NK implements dM6j60 {
    public final PoseTrack_o48gYtA f6rOkeW;
    public final LZbDahwo4 whjgU;

    public NH5NK(PoseTrack_o48gYtA o48gyta, LZbDahwo4 lZbDahwo4) {
        this.f6rOkeW = o48gyta;
        this.whjgU = lZbDahwo4;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.dM6j60
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(vmQldi1 vmqldi1, float f, Skjdi skjdi) {
        QjQKtczf qjQKtczf;
        int i;
        LZbDahwo4 lZbDahwo4;
        if (skjdi instanceof QjQKtczf) {
            qjQKtczf = (QjQKtczf) skjdi;
            int i2 = qjQKtczf.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qjQKtczf.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = qjQKtczf.ADIKda;
                i = qjQKtczf.QVd7WzeM;
                Skjdi skjdi2 = null;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    knpFlr2 knpflr2 = new knpFlr2(this, 26, vmqldi1);
                    qjQKtczf.QVd7WzeM = 1;
                    obj = this.f6rOkeW.ul9uLJUM(vmqldi1, f, knpflr2, qjQKtczf);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                float floatValue = ((Number) obj).floatValue();
                lZbDahwo4 = this.whjgU;
                if (lZbDahwo4.ETXmI() != TimelineKeyframeEngine.ezDzCv6 && Math.abs(lZbDahwo4.ETXmI()) < 0.001d) {
                    int QVd7WzeM = lZbDahwo4.QVd7WzeM();
                    if (lZbDahwo4.QVd7WzeM.f6rOkeW()) {
                        EffectDef_kpF3wsvz.udFZ2CUi(((DFY8Tr9) lZbDahwo4.K9OlLG.getValue()).rj2oTU, null, null, new ygEQZSW(lZbDahwo4, skjdi2, 2), 3);
                    }
                    lZbDahwo4.O6GpiiET(TimelineKeyframeEngine.ezDzCv6, QVd7WzeM, false);
                } else {
                    new Float(lZbDahwo4.ETXmI());
                }
                return new Float(floatValue);
            }
        }
        qjQKtczf = new QjQKtczf(this, (ZoQjxgQI) skjdi);
        Object obj2 = qjQKtczf.ADIKda;
        i = qjQKtczf.QVd7WzeM;
        Skjdi skjdi22 = null;
        if (i != 0) {
        }
        float floatValue2 = ((Number) obj2).floatValue();
        lZbDahwo4 = this.whjgU;
        if (lZbDahwo4.ETXmI() != TimelineKeyframeEngine.ezDzCv6) {
            int QVd7WzeM2 = lZbDahwo4.QVd7WzeM();
            if (lZbDahwo4.QVd7WzeM.f6rOkeW()) {
            }
            lZbDahwo4.O6GpiiET(TimelineKeyframeEngine.ezDzCv6, QVd7WzeM2, false);
            return new Float(floatValue2);
        }
        new Float(lZbDahwo4.ETXmI());
        return new Float(floatValue2);
    }
}
