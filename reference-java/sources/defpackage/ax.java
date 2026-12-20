package defpackage;

/* loaded from: classes2.dex */
public final class ax extends EffectDef_kkE67MZZm {
    @Override // defpackage.EffectDef_kkE67MZZm
    public final boolean BeCsUfuE(s40 s40Var, nw nwVar, nw nwVar2) {
        synchronized (s40Var) {
            try {
                if (s40Var.AAWjF6fH != nwVar) {
                    return false;
                }
                s40Var.AAWjF6fH = nwVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final boolean HyZdy(fx fxVar, cx cxVar, cx cxVar2) {
        synchronized (fxVar) {
            try {
                if (fxVar.QVd7WzeM != cxVar) {
                    return false;
                }
                fxVar.QVd7WzeM = cxVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final void Nz1TwXGk(cx cxVar, Thread thread) {
        cxVar.f6rOkeW = thread;
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final void j8bBm6Bc(cx cxVar, cx cxVar2) {
        cxVar.whjgU = cxVar2;
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final boolean jFnKp(fx fxVar, Object obj, Object obj2) {
        synchronized (fxVar) {
            try {
                if (fxVar.ADIKda != obj) {
                    return false;
                }
                fxVar.ADIKda = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final cx lfEweIeJ(s40 s40Var) {
        cx cxVar;
        cx cxVar2 = cx.ezDzCv6;
        synchronized (s40Var) {
            try {
                cxVar = s40Var.QVd7WzeM;
                if (cxVar != cxVar2) {
                    s40Var.QVd7WzeM = cxVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cxVar;
    }

    @Override // defpackage.EffectDef_kkE67MZZm
    public final nw rDKpR1(s40 s40Var) {
        nw nwVar;
        nw nwVar2 = nw.ul9uLJUM;
        synchronized (s40Var) {
            try {
                nwVar = s40Var.AAWjF6fH;
                if (nwVar != nwVar2) {
                    s40Var.AAWjF6fH = nwVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nwVar;
    }
}
