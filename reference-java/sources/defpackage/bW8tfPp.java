package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class bW8tfPp extends xAhCtUKWB implements nioH8zx, AFxkXTn2, w53NJuo74, Y5jj7 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater LyrUgTu = AtomicReferenceFieldUpdater.newUpdater(bW8tfPp.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long wZgCypW = eRfEIjhl.f6rOkeW.objectFieldOffset(bW8tfPp.class.getDeclaredField("_state$volatile"));
    private volatile /* synthetic */ Object _state$volatile;
    public int yzolvGg;

    public bW8tfPp(Object obj) {
        this._state$volatile = obj;
    }

    public final boolean AAWjF6fH(Object obj, Object obj2) {
        int i;
        L92UM8Ei[] l92UM8EiArr;
        ba1 ba1Var;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LyrUgTu;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !EffectDef_kpF3wsvz.efpUr(obj3, obj)) {
                return false;
            }
            if (EffectDef_kpF3wsvz.efpUr(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.yzolvGg;
            if ((i2 & 1) != 0) {
                this.yzolvGg = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.yzolvGg = i3;
            L92UM8Ei[] l92UM8EiArr2 = this.ADIKda;
            while (true) {
                xOwrEHl3[] xowrehl3Arr = (xOwrEHl3[]) l92UM8EiArr2;
                if (xowrehl3Arr != null) {
                    for (xOwrEHl3 xowrehl3 : xowrehl3Arr) {
                        if (xowrehl3 != null) {
                            AtomicReference atomicReference = xowrehl3.f6rOkeW;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (ba1Var = GLRender_Nah0nt.HFMOOd6dn)) {
                                    ba1 ba1Var2 = GLRender_Nah0nt.UgSSdblux;
                                    if (obj4 != ba1Var2) {
                                        if (lwH0w.u7AVZt5(atomicReference, obj4, ba1Var2)) {
                                            ((PoseTrack_fPHcPXCO) obj4).resumeWith(RHta768t.f6rOkeW);
                                            break;
                                        }
                                    } else {
                                        if (lwH0w.u7AVZt5(atomicReference, obj4, ba1Var)) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.yzolvGg;
                    if (i == i3) {
                        this.yzolvGg = i3 + 1;
                        return true;
                    }
                    l92UM8EiArr = this.ADIKda;
                }
                l92UM8EiArr2 = l92UM8EiArr;
                i3 = i;
            }
        }
    }

    public final void ADIKda(Object obj) {
        if (obj == null) {
            obj = EffectDef_kpF3wsvz.K9OlLG;
        }
        AAWjF6fH(null, obj);
    }

    @Override // defpackage.xAhCtUKWB
    public final L92UM8Ei[] UgSSdblux() {
        return new xOwrEHl3[2];
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0089, code lost:
    
        if (r12.equals(r14) == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e2, code lost:
    
        if (r9 == r2) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
    
        if (r14 != r2) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0080 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:13:0x0034, B:14:0x0078, B:16:0x0080, B:18:0x0085, B:20:0x00a6, B:23:0x00b6, B:25:0x00d8, B:26:0x00db, B:33:0x008b, B:36:0x0092, B:45:0x004b), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:13:0x0034, B:14:0x0078, B:16:0x0080, B:18:0x0085, B:20:0x00a6, B:23:0x00b6, B:25:0x00d8, B:26:0x00db, B:33:0x008b, B:36:0x0092, B:45:0x004b), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:13:0x0034, B:14:0x0078, B:16:0x0080, B:18:0x0085, B:20:0x00a6, B:23:0x00b6, B:25:0x00d8, B:26:0x00db, B:33:0x008b, B:36:0x0092, B:45:0x004b), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [xOwrEHl3] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [L92UM8Ei] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [xOwrEHl3] */
    /* JADX WARN: Type inference failed for: r1v7, types: [xOwrEHl3] */
    /* JADX WARN: Type inference failed for: r1v8, types: [xOwrEHl3] */
    /* JADX WARN: Type inference failed for: r8v1, types: [xAhCtUKWB] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [bW8tfPp] */
    /* JADX WARN: Type inference failed for: r8v5, types: [bW8tfPp, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [bW8tfPp] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00b5 -> B:14:0x0078). Please report as a decompilation issue!!! */
    @Override // defpackage.nioH8zx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(YwNa7r ywNa7r, Skjdi skjdi) {
        e1bfhNl e1bfhnl;
        ?? r1;
        cHVQD chvqd;
        ?? r8;
        YwNa7r ywNa7r2;
        lbPc7RGt0 lbpc7rgt0;
        Object obj;
        Object andSet;
        Object obj2;
        try {
            if (skjdi instanceof e1bfhNl) {
                e1bfhnl = (e1bfhNl) skjdi;
                int i = e1bfhnl.K9OlLG;
                if ((i & Integer.MIN_VALUE) != 0) {
                    e1bfhnl.K9OlLG = i - Integer.MIN_VALUE;
                    Object obj3 = e1bfhnl.LyrUgTu;
                    r1 = e1bfhnl.K9OlLG;
                    chvqd = cHVQD.ADIKda;
                    if (r1 != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj3);
                        r1 = (xOwrEHl3) ezDzCv6();
                    } else if (r1 == 1) {
                        r1 = e1bfhnl.QVd7WzeM;
                        ywNa7r = e1bfhnl.AAWjF6fH;
                        this = e1bfhnl.ADIKda;
                        try {
                            UI_s6jImW7A.rGxYDgGQl(obj3);
                            r1 = r1;
                        } catch (Throwable th) {
                            r8 = this;
                            th = th;
                            r8.HFMOOd6dn(r1);
                            throw th;
                        }
                    } else if (r1 == 2) {
                        obj = e1bfhnl.yzolvGg;
                        lbpc7rgt0 = e1bfhnl.ETXmI;
                        xOwrEHl3 xowrehl3 = e1bfhnl.QVd7WzeM;
                        ywNa7r2 = e1bfhnl.AAWjF6fH;
                        bW8tfPp bw8tfpp = e1bfhnl.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj3);
                        r1 = xowrehl3;
                        r8 = bw8tfpp;
                        AtomicReference atomicReference = r1.f6rOkeW;
                        ba1 ba1Var = GLRender_Nah0nt.UgSSdblux;
                        andSet = atomicReference.getAndSet(ba1Var);
                        andSet.getClass();
                        if (andSet == GLRender_Nah0nt.HFMOOd6dn) {
                        }
                        Object obj4 = LyrUgTu.get(r8);
                        if (lbpc7rgt0 != null) {
                        }
                        if (obj != null) {
                        }
                        if (obj4 == EffectDef_kpF3wsvz.K9OlLG) {
                        }
                        e1bfhnl.ADIKda = r8;
                        e1bfhnl.AAWjF6fH = ywNa7r2;
                        e1bfhnl.QVd7WzeM = r1;
                        e1bfhnl.ETXmI = lbpc7rgt0;
                        e1bfhnl.yzolvGg = obj4;
                        e1bfhnl.K9OlLG = 2;
                        if (ywNa7r2.ul9uLJUM(obj2, e1bfhnl) == chvqd) {
                        }
                    } else {
                        if (r1 != 3) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        obj = e1bfhnl.yzolvGg;
                        lbpc7rgt0 = e1bfhnl.ETXmI;
                        r1 = e1bfhnl.QVd7WzeM;
                        ywNa7r2 = e1bfhnl.AAWjF6fH;
                        r8 = e1bfhnl.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj3);
                        Object obj42 = LyrUgTu.get(r8);
                        if (lbpc7rgt0 != null) {
                            EffectDef_gFtJR2g0.nxY6Wnl(lbpc7rgt0);
                        }
                        if (obj != null) {
                            r1 = r1;
                            r8 = r8;
                        }
                        obj2 = obj42 == EffectDef_kpF3wsvz.K9OlLG ? null : obj42;
                        e1bfhnl.ADIKda = r8;
                        e1bfhnl.AAWjF6fH = ywNa7r2;
                        e1bfhnl.QVd7WzeM = r1;
                        e1bfhnl.ETXmI = lbpc7rgt0;
                        e1bfhnl.yzolvGg = obj42;
                        e1bfhnl.K9OlLG = 2;
                        if (ywNa7r2.ul9uLJUM(obj2, e1bfhnl) == chvqd) {
                            return chvqd;
                        }
                        obj = obj42;
                        r1 = r1;
                        r8 = r8;
                        AtomicReference atomicReference2 = r1.f6rOkeW;
                        ba1 ba1Var2 = GLRender_Nah0nt.UgSSdblux;
                        andSet = atomicReference2.getAndSet(ba1Var2);
                        andSet.getClass();
                        if (andSet == GLRender_Nah0nt.HFMOOd6dn) {
                            e1bfhnl.ADIKda = r8;
                            e1bfhnl.AAWjF6fH = ywNa7r2;
                            e1bfhnl.QVd7WzeM = r1;
                            e1bfhnl.ETXmI = lbpc7rgt0;
                            e1bfhnl.yzolvGg = obj;
                            e1bfhnl.K9OlLG = 3;
                            RHta768t rHta768t = RHta768t.f6rOkeW;
                            PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(e1bfhnl));
                            fphcpxco.rj2oTU();
                            if (!lwH0w.u7AVZt5(r1.f6rOkeW, ba1Var2, fphcpxco)) {
                                fphcpxco.resumeWith(rHta768t);
                            }
                            Object VqSO4Lt = fphcpxco.VqSO4Lt();
                            if (VqSO4Lt == chvqd) {
                            }
                        }
                        Object obj422 = LyrUgTu.get(r8);
                        if (lbpc7rgt0 != null) {
                        }
                        if (obj != null) {
                        }
                        if (obj422 == EffectDef_kpF3wsvz.K9OlLG) {
                        }
                        e1bfhnl.ADIKda = r8;
                        e1bfhnl.AAWjF6fH = ywNa7r2;
                        e1bfhnl.QVd7WzeM = r1;
                        e1bfhnl.ETXmI = lbpc7rgt0;
                        e1bfhnl.yzolvGg = obj422;
                        e1bfhnl.K9OlLG = 2;
                        if (ywNa7r2.ul9uLJUM(obj2, e1bfhnl) == chvqd) {
                        }
                    }
                    r8 = this;
                    ywNa7r2 = ywNa7r;
                    lbpc7rgt0 = (lbPc7RGt0) e1bfhnl.getContext().O6GpiiET(Graphics_k91.VqSO4Lt);
                    obj = null;
                    Object obj4222 = LyrUgTu.get(r8);
                    if (lbpc7rgt0 != null) {
                    }
                    if (obj != null) {
                    }
                    if (obj4222 == EffectDef_kpF3wsvz.K9OlLG) {
                    }
                    e1bfhnl.ADIKda = r8;
                    e1bfhnl.AAWjF6fH = ywNa7r2;
                    e1bfhnl.QVd7WzeM = r1;
                    e1bfhnl.ETXmI = lbpc7rgt0;
                    e1bfhnl.yzolvGg = obj4222;
                    e1bfhnl.K9OlLG = 2;
                    if (ywNa7r2.ul9uLJUM(obj2, e1bfhnl) == chvqd) {
                    }
                }
            }
            if (r1 != 0) {
            }
            r8 = this;
            ywNa7r2 = ywNa7r;
            lbpc7rgt0 = (lbPc7RGt0) e1bfhnl.getContext().O6GpiiET(Graphics_k91.VqSO4Lt);
            obj = null;
            Object obj42222 = LyrUgTu.get(r8);
            if (lbpc7rgt0 != null) {
            }
            if (obj != null) {
            }
            if (obj42222 == EffectDef_kpF3wsvz.K9OlLG) {
            }
            e1bfhnl.ADIKda = r8;
            e1bfhnl.AAWjF6fH = ywNa7r2;
            e1bfhnl.QVd7WzeM = r1;
            e1bfhnl.ETXmI = lbpc7rgt0;
            e1bfhnl.yzolvGg = obj42222;
            e1bfhnl.K9OlLG = 2;
            if (ywNa7r2.ul9uLJUM(obj2, e1bfhnl) == chvqd) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        e1bfhnl = new e1bfhNl(this, skjdi);
        Object obj32 = e1bfhnl.LyrUgTu;
        r1 = e1bfhnl.K9OlLG;
        chvqd = cHVQD.ADIKda;
    }

    @Override // defpackage.w53NJuo74
    public final Object getValue() {
        ba1 ba1Var = EffectDef_kpF3wsvz.K9OlLG;
        LyrUgTu.getClass();
        Object objectVolatile = eRfEIjhl.f6rOkeW.getObjectVolatile(this, wZgCypW);
        if (objectVolatile == ba1Var) {
            return null;
        }
        return objectVolatile;
    }

    @Override // defpackage.xAhCtUKWB
    public final L92UM8Ei l844Z() {
        return new xOwrEHl3();
    }

    @Override // defpackage.YwNa7r
    public final Object ul9uLJUM(Object obj, Skjdi skjdi) {
        ADIKda(obj);
        return RHta768t.f6rOkeW;
    }

    @Override // defpackage.AFxkXTn2
    public final nioH8zx whjgU(URTwCe9Pt uRTwCe9Pt, int i, cLucnww clucnww) {
        return (((i < 0 || i >= 2) && i != -2) || clucnww != cLucnww.AAWjF6fH) ? EffectDef_kg2B870dM.yzolvGg(this, uRTwCe9Pt, i, clucnww) : this;
    }
}
