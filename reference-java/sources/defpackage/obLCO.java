package defpackage;

/* loaded from: classes.dex */
public final class obLCO extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public long ADIKda;
    public final /* synthetic */ PoseTrack_J2kBrMUc2 ETXmI;
    public /* synthetic */ long QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public obLCO(PoseTrack_J2kBrMUc2 j2kBrMUc2, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = j2kBrMUc2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        obLCO oblco = new obLCO(this.ETXmI, skjdi);
        oblco.QVd7WzeM = ((zY431XXO) obj).f6rOkeW;
        return oblco;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        long j = ((zY431XXO) obj).f6rOkeW;
        obLCO oblco = new obLCO(this.ETXmI, (Skjdi) obj2);
        oblco.QVd7WzeM = j;
        return oblco.invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
    
        if (r15 == r5) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.AAWjF6fH;
        PoseTrack_J2kBrMUc2 j2kBrMUc2 = this.ETXmI;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            j = this.QVd7WzeM;
            WHiAFgHTk wHiAFgHTk = j2kBrMUc2.UgSSdblux;
            this.QVd7WzeM = j;
            this.AAWjF6fH = 1;
            obj = wHiAFgHTk.whjgU(j, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j4 = this.ADIKda;
                    j3 = this.QVd7WzeM;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    return new zY431XXO(zY431XXO.ul9uLJUM(j3, zY431XXO.ul9uLJUM(j4, ((zY431XXO) obj).f6rOkeW)));
                }
                j2 = this.ADIKda;
                j = this.QVd7WzeM;
                UI_s6jImW7A.rGxYDgGQl(obj);
                long j5 = ((zY431XXO) obj).f6rOkeW;
                WHiAFgHTk wHiAFgHTk2 = j2kBrMUc2.UgSSdblux;
                long ul9uLJUM = zY431XXO.ul9uLJUM(j2, j5);
                this.QVd7WzeM = j;
                this.ADIKda = j5;
                this.AAWjF6fH = 3;
                obj = wHiAFgHTk2.f6rOkeW(ul9uLJUM, j5, this);
                if (obj != chvqd) {
                    j3 = j;
                    j4 = j5;
                    return new zY431XXO(zY431XXO.ul9uLJUM(j3, zY431XXO.ul9uLJUM(j4, ((zY431XXO) obj).f6rOkeW)));
                }
                return chvqd;
            }
            j = this.QVd7WzeM;
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        long ul9uLJUM2 = zY431XXO.ul9uLJUM(j, ((zY431XXO) obj).f6rOkeW);
        this.QVd7WzeM = j;
        this.ADIKda = ul9uLJUM2;
        this.AAWjF6fH = 2;
        obj = j2kBrMUc2.f6rOkeW(ul9uLJUM2, this);
        if (obj != chvqd) {
            j2 = ul9uLJUM2;
            long j52 = ((zY431XXO) obj).f6rOkeW;
            WHiAFgHTk wHiAFgHTk22 = j2kBrMUc2.UgSSdblux;
            long ul9uLJUM3 = zY431XXO.ul9uLJUM(j2, j52);
            this.QVd7WzeM = j;
            this.ADIKda = j52;
            this.AAWjF6fH = 3;
            obj = wHiAFgHTk22.f6rOkeW(ul9uLJUM3, j52, this);
            if (obj != chvqd) {
            }
        }
        return chvqd;
    }
}
