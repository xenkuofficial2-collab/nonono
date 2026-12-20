package defpackage;

/* loaded from: classes.dex */
public final class EUrJB extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ EUrJB(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = bcoboemnl;
        this.ETXmI = bcoboemnl2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        bcOBOeMNL bcoboemnl = this.ETXmI;
        bcOBOeMNL bcoboemnl2 = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new EUrJB(bcoboemnl2, bcoboemnl, skjdi, 0);
            default:
                return new EUrJB(bcoboemnl2, bcoboemnl, skjdi, 1);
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
        return ((EUrJB) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        bcOBOeMNL bcoboemnl2 = this.ETXmI;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 != 0 && i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                do {
                    bcoboemnl2.setValue(((Model3D_eCfmV) bcoboemnl.getValue()).vm8bbaTX());
                    if (((a9JyKR) bcoboemnl2.getValue()).f6rOkeW != BkXrj8.AAWjF6fH) {
                        return rHta768t;
                    }
                    this.AAWjF6fH = 1;
                } while (EffectDef_vg0.nccOKIk2y(400L, this) != chvqd);
                return chvqd;
            default:
                int i3 = this.AAWjF6fH;
                try {
                    if (i3 == 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        BillingSubscriptionManager zrEd35 = BillingSubscriptionManager.f6rOkeW;
                        this.AAWjF6fH = 1;
                        obj = zrEd35.l844Z(this);
                        if (obj == chvqd) {
                            return chvqd;
                        }
                    } else {
                        if (i3 != 1) {
                            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        UI_s6jImW7A.rGxYDgGQl(obj);
                    }
                    return rHta768t;
                } finally {
                    bcoboemnl.setValue(null);
                    bcoboemnl2.setValue(Boolean.FALSE);
                }
        }
    }
}
