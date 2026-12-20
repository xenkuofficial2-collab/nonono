package defpackage;

/* loaded from: classes2.dex */
public final class NkUGF implements nioH8zx {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ NkUGF(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    @Override // defpackage.nioH8zx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(YwNa7r ywNa7r, Skjdi skjdi) {
        o59bkEFA o59bkefa;
        int i;
        X7onz x7onz;
        Throwable th;
        int i2 = this.ADIKda;
        int i3 = 1;
        Skjdi skjdi2 = null;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj = this.AAWjF6fH;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i2) {
            case 0:
                Object f6rOkeW = ((DZageedPZ) obj).f6rOkeW(new UI_lpzfKCIx(i3, ywNa7r), skjdi);
                return f6rOkeW == chvqd ? f6rOkeW : rHta768t;
            case 1:
                if (skjdi instanceof o59bkEFA) {
                    o59bkefa = (o59bkEFA) skjdi;
                    int i4 = o59bkefa.ETXmI;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        o59bkefa.ETXmI = i4 - Integer.MIN_VALUE;
                        Object obj2 = o59bkefa.AAWjF6fH;
                        i = o59bkefa.ETXmI;
                        if (i != 0) {
                            UI_s6jImW7A.rGxYDgGQl(obj2);
                            X7onz x7onz2 = new X7onz(ywNa7r, o59bkefa.getContext());
                            try {
                                o59bkefa.ADIKda = x7onz2;
                                o59bkefa.ETXmI = 1;
                                Object invoke = ((HZG6iE9) obj).invoke(x7onz2, o59bkefa);
                                if (invoke != chvqd) {
                                    invoke = rHta768t;
                                }
                                if (invoke == chvqd) {
                                    return chvqd;
                                }
                                x7onz = x7onz2;
                            } catch (Throwable th2) {
                                x7onz = x7onz2;
                                th = th2;
                                x7onz.releaseIntercepted();
                                throw th;
                            }
                        } else {
                            if (i != 1) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x7onz = o59bkefa.ADIKda;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj2);
                            } catch (Throwable th3) {
                                th = th3;
                                x7onz.releaseIntercepted();
                                throw th;
                            }
                        }
                        x7onz.releaseIntercepted();
                        return rHta768t;
                    }
                }
                o59bkefa = new o59bkEFA(this, skjdi);
                Object obj22 = o59bkefa.AAWjF6fH;
                i = o59bkefa.ETXmI;
                if (i != 0) {
                }
                x7onz.releaseIntercepted();
                return rHta768t;
            default:
                nioH8zx[] nioh8zxArr = (nioH8zx[]) obj;
                m1sdIict m1sdiict = new m1sdIict(nioh8zxArr, new UI_XLz1l(21, nioh8zxArr), new GFJAX3(3, skjdi2), ywNa7r, null);
                iSAUig8 isauig8 = new iSAUig8(skjdi, skjdi.getContext());
                Object YjE2wtb2 = EffectDef_b7.YjE2wtb2(isauig8, isauig8, m1sdiict);
                if (YjE2wtb2 != chvqd) {
                    YjE2wtb2 = rHta768t;
                }
                return YjE2wtb2 == chvqd ? YjE2wtb2 : rHta768t;
        }
    }
}
