package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class RbHtkTk {
    public final IIKfq5vsI f6rOkeW = new IIKfq5vsI();
    public final DataModel_V5wTnZ whjgU = EffectDef_lpDEzQ097.Nz1TwXGk(null);

    public static Object whjgU(RbHtkTk rbHtkTk, String str, Skjdi skjdi) {
        rbHtkTk.getClass();
        return rbHtkTk.f6rOkeW(new Zsf3m(str, rd8z8pz.ADIKda), skjdi);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (r9 != UI_r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        return UI_r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        if (r9 == UI_r6) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r7v0, types: [RbHtkTk] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(Zsf3m zsf3m, Skjdi skjdi) {
        irpyqDQ irpyqdq;
        int i;
        DataModel_V5wTnZ v5wTnZ;
        IIKfq5vsI iIKfq5vsI;
        try {
            try {
                if (skjdi instanceof irpyqDQ) {
                    irpyqdq = (irpyqDQ) skjdi;
                    int i2 = irpyqdq.yzolvGg;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        irpyqdq.yzolvGg = i2 - Integer.MIN_VALUE;
                        Object obj = irpyqdq.QVd7WzeM;
                        i = irpyqdq.yzolvGg;
                        v5wTnZ = this.whjgU;
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (i != 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            irpyqdq.ADIKda = zsf3m;
                            IIKfq5vsI iIKfq5vsI2 = this.f6rOkeW;
                            irpyqdq.AAWjF6fH = iIKfq5vsI2;
                            irpyqdq.yzolvGg = 1;
                            Object l844Z = iIKfq5vsI2.l844Z(irpyqdq);
                            iIKfq5vsI = iIKfq5vsI2;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                Mutex mutex = irpyqdq.AAWjF6fH;
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                this = mutex;
                                return obj;
                            }
                            ?? r7 = irpyqdq.AAWjF6fH;
                            zsf3m = irpyqdq.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            iIKfq5vsI = r7;
                        }
                        irpyqdq.ADIKda = zsf3m;
                        irpyqdq.AAWjF6fH = iIKfq5vsI;
                        irpyqdq.yzolvGg = 2;
                        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(irpyqdq));
                        fphcpxco.rj2oTU();
                        v5wTnZ.setValue(new xwLV3Abo9(zsf3m, fphcpxco));
                        obj = fphcpxco.VqSO4Lt();
                        this = iIKfq5vsI;
                    }
                }
                if (i != 0) {
                }
                irpyqdq.ADIKda = zsf3m;
                irpyqdq.AAWjF6fH = iIKfq5vsI;
                irpyqdq.yzolvGg = 2;
                PoseTrack_fPHcPXCO fphcpxco2 = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(irpyqdq));
                fphcpxco2.rj2oTU();
                v5wTnZ.setValue(new xwLV3Abo9(zsf3m, fphcpxco2));
                obj = fphcpxco2.VqSO4Lt();
                this = iIKfq5vsI;
            } finally {
                v5wTnZ.setValue(null);
            }
        } finally {
            ((IIKfq5vsI) this).pCMOplmOO(null);
        }
        irpyqdq = new irpyqDQ(this, skjdi);
        Object obj2 = irpyqdq.QVd7WzeM;
        i = irpyqdq.yzolvGg;
        v5wTnZ = this.whjgU;
        cHVQD chvqd2 = cHVQD.ADIKda;
    }
}
