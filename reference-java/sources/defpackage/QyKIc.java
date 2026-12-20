package defpackage;

/* loaded from: classes.dex */
public final class QyKIc extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ gJtZui6 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ QyKIc(gJtZui6 gjtzui6, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = gjtzui6;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        gJtZui6 gjtzui6 = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new QyKIc(gjtzui6, skjdi, 0);
            case 1:
                return new QyKIc(gjtzui6, skjdi, 1);
            default:
                return new QyKIc(gjtzui6, skjdi, 2);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
        }
        return ((QyKIc) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r10 == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003f, code lost:
    
        if (UI_r6.pCMOplmOO(r9) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007f, code lost:
    
        if (r10 == r5) goto L41;
     */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        gJtZui6 gjtzui6 = this.QVd7WzeM;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    return gJtZui6.ul9uLJUM(gjtzui6, this) == chvqd ? chvqd : rHta768t;
                }
                if (i2 == 1) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return rHta768t;
                }
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Graphics_hp hpVar = gjtzui6.ADIKda;
                    this.AAWjF6fH = 1;
                    Object M2b6zB = ((HCQru4) hpVar.QVd7WzeM).M2b6zB(this);
                    if (M2b6zB != chvqd) {
                        M2b6zB = rHta768t;
                        break;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return rHta768t;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                nioH8zx efpUr = ModelVideoImportPipeline.efpUr(gjtzui6.HFMOOd6dn().l844Z(), -1);
                UI_lpzfKCIx lpzfkcix = new UI_lpzfKCIx(2, gjtzui6);
                this.AAWjF6fH = 2;
                if (efpUr.f6rOkeW(lpzfkcix, this) != chvqd) {
                    return rHta768t;
                }
                return chvqd;
            default:
                WorkMgr_ODfsaj oDfsaj = gjtzui6.pCMOplmOO;
                int i4 = this.AAWjF6fH;
                try {
                    if (i4 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        if (!(oDfsaj.ETXmI() instanceof Ykf7z)) {
                            this.AAWjF6fH = 1;
                            break;
                        } else {
                            return oDfsaj.ETXmI();
                        }
                    } else {
                        if (i4 != 1) {
                            if (i4 == 2) {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                return (D7zN8) obj;
                            }
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    this.AAWjF6fH = 2;
                    obj = gJtZui6.l844Z(gjtzui6, false, this);
                    break;
                } catch (Throwable th) {
                    return new a0bKh(-1, th);
                }
        }
    }
}
