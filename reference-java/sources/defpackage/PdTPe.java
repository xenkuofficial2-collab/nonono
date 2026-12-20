package defpackage;

/* loaded from: classes2.dex */
public final class PdTPe implements YwNa7r {
    public final /* synthetic */ YwNa7r AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ DataModel_EyVXRY QVd7WzeM;

    public PdTPe(QwgkdO6 qwgkdO6, DataModel_EyVXRY eyVXRY, YwNa7r ywNa7r) {
        this.QVd7WzeM = eyVXRY;
        this.AAWjF6fH = ywNa7r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    @Override // defpackage.YwNa7r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(Object obj, Skjdi skjdi) {
        pYX43NJUw pyx43njuw;
        int i;
        M9m86H m9m86H;
        int i2;
        int i3 = this.ADIKda;
        Object obj2 = RHta768t.f6rOkeW;
        YwNa7r ywNa7r = this.AAWjF6fH;
        Object obj3 = cHVQD.ADIKda;
        switch (i3) {
            case 0:
                if (skjdi instanceof pYX43NJUw) {
                    pyx43njuw = (pYX43NJUw) skjdi;
                    int i4 = pyx43njuw.QVd7WzeM;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        pyx43njuw.QVd7WzeM = i4 - Integer.MIN_VALUE;
                        Object obj4 = pyx43njuw.ADIKda;
                        i = pyx43njuw.QVd7WzeM;
                        if (i == 0) {
                            if (i == 1) {
                                UI_s6jImW7A.rGxYDgGQl(obj4);
                                return obj2;
                            }
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj4);
                        DataModel_EyVXRY eyVXRY = this.QVd7WzeM;
                        Object obj5 = eyVXRY.ADIKda;
                        if (obj5 != EffectDef_kpF3wsvz.K9OlLG && EffectDef_kpF3wsvz.efpUr(obj5, obj)) {
                            return obj2;
                        }
                        eyVXRY.ADIKda = obj;
                        pyx43njuw.QVd7WzeM = 1;
                        return ywNa7r.ul9uLJUM(obj, pyx43njuw) == obj3 ? obj3 : obj2;
                    }
                }
                pyx43njuw = new pYX43NJUw(this, skjdi);
                Object obj42 = pyx43njuw.ADIKda;
                i = pyx43njuw.QVd7WzeM;
                if (i == 0) {
                }
                break;
            default:
                try {
                    if (skjdi instanceof M9m86H) {
                        m9m86H = (M9m86H) skjdi;
                        int i5 = m9m86H.ETXmI;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            m9m86H.ETXmI = i5 - Integer.MIN_VALUE;
                            Object obj6 = m9m86H.AAWjF6fH;
                            i2 = m9m86H.ETXmI;
                            if (i2 != 0) {
                                UI_s6jImW7A.rGxYDgGQl(obj6);
                                m9m86H.ADIKda = this;
                                m9m86H.ETXmI = 1;
                                Object ul9uLJUM = ywNa7r.ul9uLJUM(obj, m9m86H);
                                this = ul9uLJUM;
                                if (ul9uLJUM == obj3) {
                                    obj2 = obj3;
                                    this = ul9uLJUM;
                                }
                            } else {
                                if (i2 != 1) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                PdTPe pdTPe = m9m86H.ADIKda;
                                UI_s6jImW7A.rGxYDgGQl(obj6);
                                this = pdTPe;
                            }
                            return obj2;
                        }
                    }
                    if (i2 != 0) {
                    }
                    return obj2;
                } catch (Throwable th) {
                    this.QVd7WzeM.ADIKda = th;
                    throw th;
                }
                m9m86H = new M9m86H(this, skjdi);
                Object obj62 = m9m86H.AAWjF6fH;
                i2 = m9m86H.ETXmI;
        }
    }

    public PdTPe(YwNa7r ywNa7r, DataModel_EyVXRY eyVXRY) {
        this.AAWjF6fH = ywNa7r;
        this.QVd7WzeM = eyVXRY;
    }
}
