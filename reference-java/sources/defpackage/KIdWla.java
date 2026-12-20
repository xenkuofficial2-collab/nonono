package defpackage;

import android.view.Choreographer;

/* loaded from: classes2.dex */
public final class KIdWla extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ KIdWla(int i, Skjdi skjdi, int i2) {
        super(i, skjdi);
        this.ADIKda = i2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new KIdWla(2, skjdi, 0);
            case 1:
                return new KIdWla(2, skjdi, 1);
            case 2:
                return new KIdWla(2, skjdi, 2);
            case 3:
                return new KIdWla(2, skjdi, 3);
            case 4:
                return new KIdWla(2, skjdi, 4);
            default:
                return new KIdWla(2, skjdi, 5);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((KIdWla) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 1:
                ((KIdWla) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return rHta768t;
            case 2:
                ((KIdWla) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return rHta768t;
            case 3:
                ((KIdWla) create((LFbKM) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return rHta768t;
            case 4:
                ((KIdWla) create((YwNa7r) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
                return rHta768t;
            default:
                return ((KIdWla) create((zu0) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        Skjdi skjdi = null;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return Choreographer.getInstance();
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                JEwy4wf6 jEwy4wf6 = JEwy4wf6.f6rOkeW;
                JEwy4wf6.UgSSdblux.ADIKda(null);
                return rHta768t;
            case 2:
                UI_s6jImW7A.rGxYDgGQl(obj);
                BillingSubscriptionManager zrEd35 = BillingSubscriptionManager.f6rOkeW;
                if (BillingSubscriptionManager.ezDzCv6 != null) {
                    int i2 = 2;
                    EffectDef_kpF3wsvz.udFZ2CUi(BillingSubscriptionManager.whjgU, null, null, new dsWbGlE(i2, skjdi, i2), 3);
                }
                return rHta768t;
            case 3:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return rHta768t;
            case 4:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return rHta768t;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                zu0 YjE2wtb2 = zu0.YjE2wtb2();
                YjE2wtb2.getClass();
                return YjE2wtb2;
        }
    }
}
