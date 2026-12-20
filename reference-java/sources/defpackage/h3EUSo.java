package defpackage;

/* loaded from: classes.dex */
public final class h3EUSo extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ PoseTrack_NaYVBm QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public h3EUSo(boolean Ads_z, PoseTrack_NaYVBm naYVBm, long j, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = naYVBm;
        this.ETXmI = j;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new h3EUSo(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((h3EUSo) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            WHiAFgHTk wHiAFgHTk = this.QVd7WzeM.ADIKda;
            cHVQD chvqd = cHVQD.ADIKda;
            if (this.AAWjF6fH) {
                this.ADIKda = 2;
                Object f6rOkeW = wHiAFgHTk.f6rOkeW(this.ETXmI, 0L, this);
                if (f6rOkeW != chvqd) {
                    obj = f6rOkeW;
                    ((zY431XXO) obj).getClass();
                }
            } else {
                this.ADIKda = 1;
                Object f6rOkeW2 = wHiAFgHTk.f6rOkeW(0L, this.ETXmI, this);
                if (f6rOkeW2 != chvqd) {
                    obj = f6rOkeW2;
                    ((zY431XXO) obj).getClass();
                }
            }
            return chvqd;
        }
        if (i == 1) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            ((zY431XXO) obj).getClass();
        } else {
            if (i != 2) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
            ((zY431XXO) obj).getClass();
        }
        return RHta768t.f6rOkeW;
    }
}
