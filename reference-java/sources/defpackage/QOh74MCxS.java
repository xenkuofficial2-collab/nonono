package defpackage;

/* loaded from: classes.dex */
public final class QOh74MCxS extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ long AAWjF6fH;
    public /* synthetic */ Object ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public QOh74MCxS(long j, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = j;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        QOh74MCxS qOh74MCxS = new QOh74MCxS(this.AAWjF6fH, skjdi);
        qOh74MCxS.ADIKda = obj;
        return qOh74MCxS;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        QOh74MCxS qOh74MCxS = (QOh74MCxS) create((UI_bo0vakW6) obj, (Skjdi) obj2);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        qOh74MCxS.invokeSuspend(rHta768t);
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        UI_s6jImW7A.rGxYDgGQl(obj);
        PoseTrack_J2kBrMUc2 j2kBrMUc2 = ((UI_bo0vakW6) this.ADIKda).f6rOkeW;
        j2kBrMUc2.ezDzCv6(j2kBrMUc2.QVd7WzeM, this.AAWjF6fH, 1);
        return RHta768t.f6rOkeW;
    }
}
