package defpackage;

import androidx.compose.foundation.gestures.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_cLhcjQNKX extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public /* synthetic */ long ETXmI;
    public final /* synthetic */ PoseTrack_LdR6VJ QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PoseTrack_cLhcjQNKX(PoseTrack_LdR6VJ ldR6VJ, long j, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = ldR6VJ;
        this.ETXmI = j;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new PoseTrack_cLhcjQNKX(this.QVd7WzeM, this.ETXmI, skjdi, 0);
            case 1:
                return new PoseTrack_cLhcjQNKX(this.QVd7WzeM, this.ETXmI, skjdi, 1);
            case 2:
                return new PoseTrack_cLhcjQNKX(this.QVd7WzeM, this.ETXmI, skjdi, 2);
            default:
                PoseTrack_cLhcjQNKX clhcjqnkx = new PoseTrack_cLhcjQNKX(this.QVd7WzeM, skjdi);
                clhcjqnkx.ETXmI = ((GXIrryl0) obj).f6rOkeW;
                return clhcjqnkx;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                return ((PoseTrack_cLhcjQNKX) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 1:
                return ((PoseTrack_cLhcjQNKX) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            case 2:
                return ((PoseTrack_cLhcjQNKX) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(rHta768t);
            default:
                long j = ((GXIrryl0) obj).f6rOkeW;
                PoseTrack_cLhcjQNKX clhcjqnkx = new PoseTrack_cLhcjQNKX(this.QVd7WzeM, (Skjdi) obj2);
                clhcjqnkx.ETXmI = j;
                return clhcjqnkx.invokeSuspend(rHta768t);
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        PoseTrack_LdR6VJ ldR6VJ = this.QVd7WzeM;
        cHVQD chvqd = cHVQD.ADIKda;
        switch (i) {
            case 0:
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_J2kBrMUc2 j2kBrMUc2 = ldR6VJ.HyZdy;
                    long j = this.ETXmI;
                    this.AAWjF6fH = 1;
                    if (j2kBrMUc2.whjgU(j, false, this) == chvqd) {
                        break;
                    }
                } else if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
            case 1:
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_J2kBrMUc2 j2kBrMUc22 = ldR6VJ.HyZdy;
                    QOh74MCxS qOh74MCxS = new QOh74MCxS(this.ETXmI, null);
                    this.AAWjF6fH = 1;
                    if (j2kBrMUc22.UgSSdblux(ThEksu.AAWjF6fH, qOh74MCxS, this) == chvqd) {
                        break;
                    }
                } else if (i3 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
            case 2:
                int i4 = this.AAWjF6fH;
                if (i4 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_J2kBrMUc2 j2kBrMUc23 = ldR6VJ.HyZdy;
                    long j2 = this.ETXmI;
                    this.AAWjF6fH = 1;
                    if (j2kBrMUc23.whjgU(j2, true, this) == chvqd) {
                        break;
                    }
                } else if (i4 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
            default:
                int i5 = this.AAWjF6fH;
                if (i5 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    long j3 = this.ETXmI;
                    PoseTrack_J2kBrMUc2 j2kBrMUc24 = ldR6VJ.HyZdy;
                    this.AAWjF6fH = 1;
                    Object f6rOkeW = MediaCodec_X5PRUel.f6rOkeW(j2kBrMUc24, j3, this);
                    if (f6rOkeW == chvqd) {
                        break;
                    }
                } else if (i5 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    break;
                }
                break;
        }
        return chvqd;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_cLhcjQNKX(PoseTrack_LdR6VJ ldR6VJ, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 3;
        this.QVd7WzeM = ldR6VJ;
    }
}
