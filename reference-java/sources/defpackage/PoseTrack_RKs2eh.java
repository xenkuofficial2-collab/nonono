package defpackage;

import androidx.compose.foundation.gestures.MediaCodec_X5PRUel;

/* loaded from: classes.dex */
public final class PoseTrack_RKs2eh extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ PoseTrack_LdR6VJ AAWjF6fH;
    public int ADIKda;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ float QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_RKs2eh(PoseTrack_LdR6VJ ldR6VJ, float f, float f2, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = ldR6VJ;
        this.QVd7WzeM = f;
        this.ETXmI = f2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new PoseTrack_RKs2eh(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((PoseTrack_RKs2eh) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.ADIKda = 1;
            Object f6rOkeW = MediaCodec_X5PRUel.f6rOkeW(this.AAWjF6fH.HyZdy, (Float.floatToRawIntBits(this.QVd7WzeM) << 32) | (Float.floatToRawIntBits(this.ETXmI) & 4294967295L), this);
            cHVQD chvqd = cHVQD.ADIKda;
            if (f6rOkeW == chvqd) {
                return chvqd;
            }
        } else {
            if (i != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
        }
        return RHta768t.f6rOkeW;
    }
}
