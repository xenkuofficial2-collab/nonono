package defpackage;

/* loaded from: classes.dex */
public final class jL8WRDF extends ml5g8EE implements GDlMcAC {
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ jL8WRDF(int i, Skjdi skjdi, int i2) {
        super(i, skjdi);
        this.ADIKda = i2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                break;
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                break;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                break;
        }
        return rHta768t;
    }

    @Override // defpackage.GDlMcAC
    public final Object whjgU(Object obj, Object obj2, Object obj3) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = 3;
        switch (i) {
            case 0:
                long j = ((GXIrryl0) obj2).f6rOkeW;
                new jL8WRDF(i2, (Skjdi) obj3, 0).invokeSuspend(rHta768t);
                break;
            case 1:
                ((Number) obj2).floatValue();
                new jL8WRDF(i2, (Skjdi) obj3, 1).invokeSuspend(rHta768t);
                break;
            default:
                long j2 = ((GXIrryl0) obj2).f6rOkeW;
                new jL8WRDF(i2, (Skjdi) obj3, 2).invokeSuspend(rHta768t);
                break;
        }
        return rHta768t;
    }
}
