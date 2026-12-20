package defpackage;

/* loaded from: classes2.dex */
public final class KJLfC1e implements YwNa7r {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ aUIWPV ADIKda;

    public KJLfC1e(aUIWPV auiwpv, int i) {
        this.ADIKda = auiwpv;
        this.AAWjF6fH = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (defpackage.EffectDef_s4NUsDJA4.rj2oTU(r0) != r4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r5.ADIKda.ul9uLJUM(r0, r7) == r4) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.YwNa7r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(Object obj, Skjdi skjdi) {
        J5wxJDpxl j5wxJDpxl;
        int i;
        if (skjdi instanceof J5wxJDpxl) {
            j5wxJDpxl = (J5wxJDpxl) skjdi;
            int i2 = j5wxJDpxl.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j5wxJDpxl.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj2 = j5wxJDpxl.ADIKda;
                i = j5wxJDpxl.QVd7WzeM;
                cHVQD chvqd = cHVQD.ADIKda;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    K0nzAmpx k0nzAmpx = new K0nzAmpx(this.AAWjF6fH, obj);
                    j5wxJDpxl.QVd7WzeM = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj2);
                            return RHta768t.f6rOkeW;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                }
                j5wxJDpxl.QVd7WzeM = 2;
            }
        }
        j5wxJDpxl = new J5wxJDpxl(this, skjdi);
        Object obj22 = j5wxJDpxl.ADIKda;
        i = j5wxJDpxl.QVd7WzeM;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
        j5wxJDpxl.QVd7WzeM = 2;
    }
}
