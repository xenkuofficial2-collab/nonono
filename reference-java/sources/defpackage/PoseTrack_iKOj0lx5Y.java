package defpackage;

import androidx.compose.material3.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_iKOj0lx5Y extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ PoseTrack_ClAra QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_iKOj0lx5Y(PoseTrack_ClAra clAra, float f, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = clAra;
        this.ETXmI = f;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        float f = this.ETXmI;
        PoseTrack_ClAra clAra = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new PoseTrack_iKOj0lx5Y(clAra, f, skjdi, 0);
            default:
                return new PoseTrack_iKOj0lx5Y(clAra, f, skjdi, 1);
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
        return ((PoseTrack_iKOj0lx5Y) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        float f = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        PoseTrack_ClAra clAra = this.QVd7WzeM;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    trRDpaY trrdpay = clAra.wG8XtF;
                    if (trrdpay != null) {
                        Float f2 = new Float(f);
                        OKFRHO okfrho = clAra.nccOKIk2y ? MediaCodec_X5PRUel.UgSSdblux : clAra.u7AVZt5;
                        this.AAWjF6fH = 1;
                        obj = trRDpaY.ezDzCv6(trrdpay, f2, okfrho, null, this, 12);
                        if (obj == chvqd) {
                            break;
                        }
                    }
                } else if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                break;
            default:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    trRDpaY trrdpay2 = clAra.efpUr;
                    if (trrdpay2 != null) {
                        Float f3 = new Float(f);
                        OKFRHO okfrho2 = clAra.nccOKIk2y ? MediaCodec_X5PRUel.UgSSdblux : clAra.u7AVZt5;
                        this.AAWjF6fH = 1;
                        obj = trRDpaY.ezDzCv6(trrdpay2, f3, okfrho2, null, this, 12);
                        if (obj == chvqd) {
                            break;
                        }
                    }
                } else if (i3 != 1) {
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
