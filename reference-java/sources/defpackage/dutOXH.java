package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class dutOXH extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ Context ADIKda;
    public final /* synthetic */ long ETXmI;
    public final /* synthetic */ long QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public dutOXH(Context context, String str, long j, long j2, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = context;
        this.AAWjF6fH = str;
        this.QVd7WzeM = j;
        this.ETXmI = j2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new dutOXH(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((dutOXH) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        UI_s6jImW7A.rGxYDgGQl(obj);
        byte[] wZgCypW = EffectDef_FnJjO.wZgCypW(this.ADIKda, PoseTrack_HQZUzW.rGxYDgGQl(this.QVd7WzeM, this.ETXmI, this.AAWjF6fH));
        if (wZgCypW != null) {
            return PoseTrack_HQZUzW.qLct9R1Ik(wZgCypW);
        }
        return null;
    }
}
