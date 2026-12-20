package defpackage;

/* loaded from: classes.dex */
public final class KP4ClAbhE extends ml5g8EE implements HZG6iE9 {
    public /* synthetic */ boolean ADIKda;

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        KP4ClAbhE kP4ClAbhE = new KP4ClAbhE(2, skjdi);
        kP4ClAbhE.ADIKda = ((Boolean) obj).booleanValue();
        return kP4ClAbhE;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((KP4ClAbhE) create(bool, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        boolean Ads_z = this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        return Boolean.valueOf(Ads_z);
    }
}
