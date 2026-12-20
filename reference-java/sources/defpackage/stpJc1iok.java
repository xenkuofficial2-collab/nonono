package defpackage;

/* loaded from: classes2.dex */
public final class stpJc1iok {
    public final fH2cjp3o f6rOkeW;
    public final fH2cjp3o whjgU;

    public stpJc1iok(fH2cjp3o fh2cjp3o, fH2cjp3o fh2cjp3o2) {
        fh2cjp3o.getClass();
        fh2cjp3o2.getClass();
        this.f6rOkeW = fh2cjp3o;
        this.whjgU = fh2cjp3o2;
    }

    public final double f6rOkeW() {
        Double ul9uLJUM = this.f6rOkeW.ul9uLJUM();
        if (ul9uLJUM != null) {
            double doubleValue = ul9uLJUM.doubleValue();
            if (0.0d <= doubleValue && doubleValue <= 1.0d) {
                return doubleValue;
            }
        }
        Double ul9uLJUM2 = this.whjgU.ul9uLJUM();
        if (ul9uLJUM2 != null) {
            double doubleValue2 = ul9uLJUM2.doubleValue();
            if (0.0d <= doubleValue2 && doubleValue2 <= 1.0d) {
                return doubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (r5.whjgU.whjgU(r0) != r4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r5.f6rOkeW.whjgU(r0) == r4) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(ZoQjxgQI zoQjxgQI) {
        C1l7S c1l7S;
        int i;
        if (zoQjxgQI instanceof C1l7S) {
            c1l7S = (C1l7S) zoQjxgQI;
            int i2 = c1l7S.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1l7S.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = c1l7S.ADIKda;
                i = c1l7S.QVd7WzeM;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    c1l7S.QVd7WzeM = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return RHta768t.f6rOkeW;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                c1l7S.QVd7WzeM = 2;
            }
        }
        c1l7S = new C1l7S(this, zoQjxgQI);
        Object obj2 = c1l7S.ADIKda;
        i = c1l7S.QVd7WzeM;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        c1l7S.QVd7WzeM = 2;
    }
}
