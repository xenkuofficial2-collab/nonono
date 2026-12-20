package defpackage;

/* loaded from: classes2.dex */
public final class fhDxA extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ FffiRVf QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ fhDxA(FffiRVf fffiRVf, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = fffiRVf;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        FffiRVf fffiRVf = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new fhDxA(fffiRVf, skjdi, 0);
            default:
                return new fhDxA(fffiRVf, skjdi, 1);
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
        return ((fhDxA) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        Object obj2 = RHta768t.f6rOkeW;
        Object obj3 = cHVQD.ADIKda;
        FffiRVf fffiRVf = this.QVd7WzeM;
        int i2 = 1;
        Skjdi skjdi = null;
        switch (i) {
            case 0:
                int i3 = this.AAWjF6fH;
                if (i3 != 0) {
                    if (i3 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj2;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                DZageedPZ dZageedPZ = new DZageedPZ(fffiRVf.l844Z.getData(), new NoxK2(fffiRVf, skjdi, i2), 1);
                UI_lpzfKCIx lpzfkcix = new UI_lpzfKCIx(3, fffiRVf);
                this.AAWjF6fH = 1;
                return dZageedPZ.f6rOkeW(lpzfkcix, this) == obj3 ? obj3 : obj2;
            default:
                int i4 = this.AAWjF6fH;
                try {
                    if (i4 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        GyiDYV3 gyiDYV3 = fffiRVf.l844Z;
                        EqtmUa eqtmUa = new EqtmUa(fffiRVf, skjdi, 0);
                        this.AAWjF6fH = 1;
                        if (gyiDYV3.f6rOkeW(eqtmUa, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (i4 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    e.getMessage();
                    ZRybOs zRybOs = fffiRVf.pCMOplmOO;
                    if (zRybOs == null) {
                        EffectDef_kpF3wsvz.IlzY9q("localSessionData");
                        throw null;
                    }
                    fffiRVf.ul9uLJUM.getClass();
                    fffiRVf.pCMOplmOO = ZRybOs.f6rOkeW(zRybOs, null, XtwijCz6z.f6rOkeW(), null, 5);
                    return obj2;
                }
        }
    }
}
