package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class MLaHk {
    public final /* synthetic */ DataModel_EyVXRY ezDzCv6;
    public final /* synthetic */ Mutex f6rOkeW;
    public final /* synthetic */ gJtZui6 ul9uLJUM;
    public final /* synthetic */ DataModel_TXEfk3 whjgU;

    public MLaHk(Mutex mutex, DataModel_TXEfk3 tXEfk3, DataModel_EyVXRY eyVXRY, gJtZui6 gjtzui6) {
        this.f6rOkeW = mutex;
        this.whjgU = tXEfk3;
        this.ezDzCv6 = eyVXRY;
        this.ul9uLJUM = gjtzui6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x008b, code lost:
    
        if (r10.l844Z(r0) == UI_r6) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #1 {all -> 0x0052, blocks: (B:27:0x004e, B:28:0x00aa, B:30:0x00b2), top: B:26:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0092 A[Catch: all -> 0x00d0, TRY_LEAVE, TryCatch #0 {all -> 0x00d0, blocks: (B:40:0x008e, B:42:0x0092, B:45:0x00d3, B:46:0x00da), top: B:39:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3 A[Catch: all -> 0x00d0, TRY_ENTER, TryCatch #0 {all -> 0x00d0, blocks: (B:40:0x008e, B:42:0x0092, B:45:0x00d3, B:46:0x00da), top: B:39:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r4v3, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(UI_ruZAPGb ruzapgb, ZoQjxgQI zoQjxgQI) {
        WvwlLzHJ wvwlLzHJ;
        int i;
        DataModel_TXEfk3 tXEfk3;
        DataModel_EyVXRY eyVXRY;
        gJtZui6 gjtzui6;
        IIKfq5vsI iIKfq5vsI;
        HZG6iE9 hZG6iE9;
        Mutex mutex;
        Mutex mutex2;
        DataModel_EyVXRY eyVXRY2;
        Object obj;
        try {
            if (zoQjxgQI instanceof WvwlLzHJ) {
                wvwlLzHJ = (WvwlLzHJ) zoQjxgQI;
                int i2 = wvwlLzHJ.K9OlLG;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    wvwlLzHJ.K9OlLG = i2 - Integer.MIN_VALUE;
                    Object obj2 = wvwlLzHJ.LyrUgTu;
                    i = wvwlLzHJ.K9OlLG;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        wvwlLzHJ.ADIKda = ruzapgb;
                        Mutex mutex3 = this.f6rOkeW;
                        wvwlLzHJ.AAWjF6fH = mutex3;
                        tXEfk3 = this.whjgU;
                        wvwlLzHJ.QVd7WzeM = tXEfk3;
                        eyVXRY = this.ezDzCv6;
                        wvwlLzHJ.ETXmI = eyVXRY;
                        gjtzui6 = this.ul9uLJUM;
                        wvwlLzHJ.yzolvGg = gjtzui6;
                        wvwlLzHJ.K9OlLG = 1;
                        iIKfq5vsI = (IIKfq5vsI) mutex3;
                        hZG6iE9 = ruzapgb;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                obj = wvwlLzHJ.QVd7WzeM;
                                eyVXRY2 = (DataModel_EyVXRY) wvwlLzHJ.AAWjF6fH;
                                mutex = (Mutex) wvwlLzHJ.ADIKda;
                                try {
                                    UI_s6jImW7A.rGxYDgGQl(obj2);
                                    eyVXRY2.ADIKda = obj;
                                    Object obj3 = eyVXRY2.ADIKda;
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    throw th;
                                }
                            }
                            gjtzui6 = (gJtZui6) wvwlLzHJ.QVd7WzeM;
                            eyVXRY2 = (DataModel_EyVXRY) wvwlLzHJ.AAWjF6fH;
                            mutex2 = (Mutex) wvwlLzHJ.ADIKda;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj2);
                                if (!EffectDef_kpF3wsvz.efpUr(obj2, eyVXRY2.ADIKda)) {
                                    mutex = mutex2;
                                    Object obj32 = eyVXRY2.ADIKda;
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    return obj32;
                                }
                                wvwlLzHJ.ADIKda = mutex2;
                                wvwlLzHJ.AAWjF6fH = eyVXRY2;
                                wvwlLzHJ.QVd7WzeM = obj2;
                                wvwlLzHJ.K9OlLG = 3;
                                if (gjtzui6.AAWjF6fH(obj2, false, wvwlLzHJ) != chvqd) {
                                    obj = obj2;
                                    mutex = mutex2;
                                    eyVXRY2.ADIKda = obj;
                                    Object obj322 = eyVXRY2.ADIKda;
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    return obj322;
                                }
                                return chvqd;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex = mutex2;
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                throw th;
                            }
                        }
                        gjtzui6 = wvwlLzHJ.yzolvGg;
                        DataModel_EyVXRY eyVXRY3 = wvwlLzHJ.ETXmI;
                        tXEfk3 = (DataModel_TXEfk3) wvwlLzHJ.QVd7WzeM;
                        ?? r4 = (Mutex) wvwlLzHJ.AAWjF6fH;
                        HZG6iE9 hZG6iE92 = (HZG6iE9) wvwlLzHJ.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj2);
                        eyVXRY = eyVXRY3;
                        hZG6iE9 = hZG6iE92;
                        iIKfq5vsI = r4;
                    }
                    if (!tXEfk3.ADIKda) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization Net_is complete.");
                    }
                    Object obj4 = eyVXRY.ADIKda;
                    wvwlLzHJ.ADIKda = iIKfq5vsI;
                    wvwlLzHJ.AAWjF6fH = eyVXRY;
                    wvwlLzHJ.QVd7WzeM = gjtzui6;
                    wvwlLzHJ.ETXmI = null;
                    wvwlLzHJ.yzolvGg = null;
                    wvwlLzHJ.K9OlLG = 2;
                    Object invoke = hZG6iE9.invoke(obj4, wvwlLzHJ);
                    if (invoke != chvqd) {
                        mutex2 = iIKfq5vsI;
                        obj2 = invoke;
                        eyVXRY2 = eyVXRY;
                        if (!EffectDef_kpF3wsvz.efpUr(obj2, eyVXRY2.ADIKda)) {
                        }
                    }
                    return chvqd;
                }
            }
            if (!tXEfk3.ADIKda) {
            }
        } catch (Throwable th3) {
            th = th3;
            mutex = iIKfq5vsI;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        wvwlLzHJ = new WvwlLzHJ(this, zoQjxgQI);
        Object obj22 = wvwlLzHJ.LyrUgTu;
        i = wvwlLzHJ.K9OlLG;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
    }
}
