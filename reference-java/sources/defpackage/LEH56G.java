package defpackage;

/* loaded from: classes.dex */
public final class LEH56G extends ml5g8EE implements GDlMcAC {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public /* synthetic */ Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public LEH56G(gJtZui6 gjtzui6, Skjdi skjdi) {
        super(3, skjdi);
        this.QVd7WzeM = gjtzui6;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    gJtZui6 gjtzui6 = (gJtZui6) this.QVd7WzeM;
                    this.AAWjF6fH = 1;
                    if (gJtZui6.whjgU(gjtzui6, this) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                return RHta768t.f6rOkeW;
            default:
                int i3 = this.AAWjF6fH;
                if (i3 != 0) {
                    if (i3 == 1) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        return obj;
                    }
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                BWP59mVuu bWP59mVuu = (BWP59mVuu) this.QVd7WzeM;
                this.AAWjF6fH = 1;
                bWP59mVuu.getClass();
                Object f6rOkeW = BWP59mVuu.f6rOkeW(bWP59mVuu, this);
                return f6rOkeW == chvqd ? chvqd : f6rOkeW;
        }
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return new LEH56G((gJtZui6) this.QVd7WzeM, (Skjdi) obj3).invokeSuspend(rHta768t);
            default:
                ((Boolean) obj2).getClass();
                LEH56G leh56g = new LEH56G(3, (Skjdi) obj3);
                leh56g.QVd7WzeM = (BWP59mVuu) obj;
                return leh56g.invokeSuspend(rHta768t);
        }
    }

    public /* synthetic */ LEH56G(int i, Skjdi skjdi) {
        super(i, skjdi);
    }
}
