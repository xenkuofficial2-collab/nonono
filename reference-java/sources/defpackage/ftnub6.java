package defpackage;

/* loaded from: classes.dex */
public final class ftnub6 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ FHdArsFQ3 ETXmI;
    public final /* synthetic */ XNqlM46 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ ftnub6(XNqlM46 xNqlM46, FHdArsFQ3 fHdArsFQ3, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = xNqlM46;
        this.ETXmI = fHdArsFQ3;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new ftnub6(this.QVd7WzeM, this.ETXmI, skjdi, 0);
            case 1:
                return new ftnub6(this.QVd7WzeM, this.ETXmI, skjdi, 1);
            default:
                return new ftnub6(this.QVd7WzeM, this.ETXmI, skjdi, 2);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((ftnub6) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        XNqlM46 xNqlM46 = this.QVd7WzeM;
        final FHdArsFQ3 fHdArsFQ3 = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Skjdi skjdi = null;
        final int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new Graphics_RyQn1YFc(xNqlM46, fHdArsFQ3, skjdi, 21), this);
                    if (AAWjF6fH != chvqd) {
                        AAWjF6fH = rHta768t;
                    }
                    if (AAWjF6fH == chvqd) {
                    }
                } else if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
            case 1:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new uzSc443m(fHdArsFQ3, skjdi, i2), this);
                    if (j8bBm6Bc != chvqd) {
                        j8bBm6Bc = rHta768t;
                    }
                    if (j8bBm6Bc == chvqd) {
                    }
                } else if (i4 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
            default:
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    final int i6 = 0;
                    Object HFMOOd6dn = StY3WZPBH.HFMOOd6dn(this.QVd7WzeM, new LzxTLBKMV(fHdArsFQ3, 0), new OeH2scV0n() { // from class: KOJFtEI
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            int i7 = i6;
                            RHta768t rHta768t2 = RHta768t.f6rOkeW;
                            FHdArsFQ3 fHdArsFQ32 = fHdArsFQ3;
                            switch (i7) {
                                case 0:
                                    fHdArsFQ32.whjgU();
                                    break;
                                default:
                                    fHdArsFQ32.onCancel();
                                    break;
                            }
                            return rHta768t2;
                        }
                    }, new OeH2scV0n() { // from class: KOJFtEI
                        @Override // defpackage.OeH2scV0n
                        public final Object f6rOkeW() {
                            int i7 = i2;
                            RHta768t rHta768t2 = RHta768t.f6rOkeW;
                            FHdArsFQ3 fHdArsFQ32 = fHdArsFQ3;
                            switch (i7) {
                                case 0:
                                    fHdArsFQ32.whjgU();
                                    break;
                                default:
                                    fHdArsFQ32.onCancel();
                                    break;
                            }
                            return rHta768t2;
                        }
                    }, new Graphics_CemLrv(17, fHdArsFQ3), this);
                    if (HFMOOd6dn != chvqd) {
                        HFMOOd6dn = rHta768t;
                    }
                    if (HFMOOd6dn == chvqd) {
                    }
                } else if (i5 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
        }
        return rHta768t;
    }
}
