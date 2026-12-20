package defpackage;

/* loaded from: classes2.dex */
public final class clTOxrN implements nioH8zx {
    public final /* synthetic */ LEH56G AAWjF6fH;
    public final /* synthetic */ NkUGF ADIKda;

    public clTOxrN(NkUGF nkUGF, LEH56G leh56g) {
        this.ADIKda = nkUGF;
        this.AAWjF6fH = leh56g;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|29|30|(3:32|15|16)|33))|46|6|7|(0)(0)|28|29|30|(0)|33|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0060, code lost:
    
        if (r10.f6rOkeW(r9, r0) == UI_r6) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x004c, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x004d, code lost:
    
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0088, code lost:
    
        r10 = new defpackage.OxXHWrK(r9);
        r9 = r9.AAWjF6fH;
        r0.ETXmI = r9;
        r0.yzolvGg = null;
        r0.AAWjF6fH = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0099, code lost:
    
        if (defpackage.EffectDef_wMIEmhTEE.QsFrG(r10, r9, r9, r0) == UI_r6) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // defpackage.nioH8zx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(YwNa7r ywNa7r, Skjdi skjdi) {
        ObiRQN obiRQN;
        int i;
        cHVQD chvqd;
        X7onz x7onz;
        X7onz x7onz2;
        LEH56G leh56g;
        try {
            if (skjdi instanceof ObiRQN) {
                obiRQN = (ObiRQN) skjdi;
                int i2 = obiRQN.AAWjF6fH;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    obiRQN.AAWjF6fH = i2 - Integer.MIN_VALUE;
                    Object obj = obiRQN.ADIKda;
                    i = obiRQN.AAWjF6fH;
                    chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        NkUGF nkUGF = this.ADIKda;
                        obiRQN.ETXmI = this;
                        obiRQN.yzolvGg = ywNa7r;
                        obiRQN.AAWjF6fH = 1;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                Throwable th = (Throwable) obiRQN.ETXmI;
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                throw th;
                            }
                            if (i != 3) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x7onz2 = (X7onz) obiRQN.ETXmI;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                x7onz2.releaseIntercepted();
                                return RHta768t.f6rOkeW;
                            } catch (Throwable th2) {
                                th = th2;
                                x7onz2.releaseIntercepted();
                                throw th;
                            }
                        }
                        ywNa7r = obiRQN.yzolvGg;
                        this = (clTOxrN) obiRQN.ETXmI;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    x7onz = new X7onz(ywNa7r, obiRQN.getContext());
                    leh56g = this.AAWjF6fH;
                    obiRQN.ETXmI = x7onz;
                    obiRQN.yzolvGg = null;
                    obiRQN.AAWjF6fH = 3;
                    if (leh56g.whjgU(x7onz, null, obiRQN) != chvqd) {
                        x7onz2 = x7onz;
                        x7onz2.releaseIntercepted();
                        return RHta768t.f6rOkeW;
                    }
                    return chvqd;
                }
            }
            leh56g = this.AAWjF6fH;
            obiRQN.ETXmI = x7onz;
            obiRQN.yzolvGg = null;
            obiRQN.AAWjF6fH = 3;
            if (leh56g.whjgU(x7onz, null, obiRQN) != chvqd) {
            }
            return chvqd;
        } catch (Throwable th3) {
            th = th3;
            x7onz2 = x7onz;
            x7onz2.releaseIntercepted();
            throw th;
        }
        obiRQN = new ObiRQN(this, skjdi);
        Object obj2 = obiRQN.ADIKda;
        i = obiRQN.AAWjF6fH;
        chvqd = cHVQD.ADIKda;
        if (i != 0) {
        }
        x7onz = new X7onz(ywNa7r, obiRQN.getContext());
    }
}
