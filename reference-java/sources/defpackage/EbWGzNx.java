package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class EbWGzNx implements mRDEOdekU {
    public final IIKfq5vsI f6rOkeW = new IIKfq5vsI();
    public final g6 whjgU = new g6(2);
    public final NkUGF ezDzCv6 = new NkUGF(1, new KIdWla(2, null, 4));

    public EbWGzNx(String str) {
    }

    @Override // defpackage.mRDEOdekU
    public final Object ezDzCv6(ZaccrRF zaccrRF) {
        return new Integer(((AtomicInteger) this.whjgU.AAWjF6fH).incrementAndGet());
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r8 != r5) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        if (r8 == r5) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v0, types: [EbWGzNx] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v6, types: [IIKfq5vsI] */
    @Override // defpackage.mRDEOdekU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(dLG4I dlg4i, ZoQjxgQI zoQjxgQI) {
        H7mRqcmw2 h7mRqcmw2;
        int i;
        Object obj;
        Object obj2;
        try {
            if (zoQjxgQI instanceof H7mRqcmw2) {
                h7mRqcmw2 = (H7mRqcmw2) zoQjxgQI;
                int i2 = h7mRqcmw2.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    h7mRqcmw2.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj3 = h7mRqcmw2.QVd7WzeM;
                    i = h7mRqcmw2.yzolvGg;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj3);
                        h7mRqcmw2.ADIKda = dlg4i;
                        IIKfq5vsI iIKfq5vsI = this.f6rOkeW;
                        h7mRqcmw2.AAWjF6fH = iIKfq5vsI;
                        h7mRqcmw2.yzolvGg = 1;
                        Object l844Z = iIKfq5vsI.l844Z(h7mRqcmw2);
                        obj = iIKfq5vsI;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj4 = (Mutex) h7mRqcmw2.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj3);
                            obj2 = obj4;
                            return obj3;
                        }
                        Object obj5 = h7mRqcmw2.AAWjF6fH;
                        dlg4i = (dLG4I) h7mRqcmw2.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj3);
                        obj = obj5;
                    }
                    h7mRqcmw2.ADIKda = obj;
                    h7mRqcmw2.AAWjF6fH = null;
                    h7mRqcmw2.yzolvGg = 2;
                    obj3 = dlg4i.invoke(h7mRqcmw2);
                    obj2 = obj;
                }
            }
            if (i != 0) {
            }
            h7mRqcmw2.ADIKda = obj;
            h7mRqcmw2.AAWjF6fH = null;
            h7mRqcmw2.yzolvGg = 2;
            obj3 = dlg4i.invoke(h7mRqcmw2);
            obj2 = obj;
        } finally {
            ((IIKfq5vsI) this).pCMOplmOO(null);
        }
        h7mRqcmw2 = new H7mRqcmw2(this, zoQjxgQI);
        Object obj32 = h7mRqcmw2.QVd7WzeM;
        i = h7mRqcmw2.yzolvGg;
        cHVQD chvqd2 = cHVQD.ADIKda;
    }

    @Override // defpackage.mRDEOdekU
    public final nioH8zx l844Z() {
        return this.ezDzCv6;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // defpackage.mRDEOdekU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(HZG6iE9 hZG6iE9, ZoQjxgQI zoQjxgQI) {
        tJTy3sZtX tjty3sztx;
        int i;
        IIKfq5vsI iIKfq5vsI;
        boolean Ads_z;
        Throwable th;
        if (zoQjxgQI instanceof tJTy3sZtX) {
            tjty3sztx = (tJTy3sZtX) zoQjxgQI;
            int i2 = tjty3sztx.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tjty3sztx.yzolvGg = i2 - Integer.MIN_VALUE;
                Object obj = tjty3sztx.QVd7WzeM;
                i = tjty3sztx.yzolvGg;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    IIKfq5vsI iIKfq5vsI2 = this.f6rOkeW;
                    boolean UgSSdblux = iIKfq5vsI2.UgSSdblux();
                    try {
                        Object valueOf = Boolean.valueOf(UgSSdblux);
                        tjty3sztx.ADIKda = iIKfq5vsI2;
                        tjty3sztx.AAWjF6fH = UgSSdblux;
                        tjty3sztx.yzolvGg = 1;
                        Object invoke = hZG6iE9.invoke(valueOf, tjty3sztx);
                        Object obj2 = cHVQD.ADIKda;
                        if (invoke == obj2) {
                            return obj2;
                        }
                        iIKfq5vsI = iIKfq5vsI2;
                        Ads_z = UgSSdblux;
                        obj = invoke;
                    } catch (Throwable th2) {
                        iIKfq5vsI = iIKfq5vsI2;
                        Ads_z = UgSSdblux;
                        th = th2;
                        if (Ads_z) {
                            iIKfq5vsI.pCMOplmOO(null);
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Ads_z = tjty3sztx.AAWjF6fH;
                    iIKfq5vsI = tjty3sztx.ADIKda;
                    try {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        if (Ads_z) {
                        }
                        throw th;
                    }
                }
                if (Ads_z) {
                    iIKfq5vsI.pCMOplmOO(null);
                }
                return obj;
            }
        }
        tjty3sztx = new tJTy3sZtX(this, zoQjxgQI);
        Object obj3 = tjty3sztx.QVd7WzeM;
        i = tjty3sztx.yzolvGg;
        if (i != 0) {
        }
        if (Ads_z) {
        }
        return obj3;
    }

    @Override // defpackage.mRDEOdekU
    public final Object whjgU(ZoQjxgQI zoQjxgQI) {
        return new Integer(((AtomicInteger) this.whjgU.AAWjF6fH).get());
    }
}
