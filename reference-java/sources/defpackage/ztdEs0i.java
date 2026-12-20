package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class ztdEs0i extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ BR5hKZl9 AAWjF6fH;
    public final /* synthetic */ wrznDVW ADIKda;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ Long LyrUgTu;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ List yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ztdEs0i(wrznDVW wrzndvw, BR5hKZl9 bR5hKZl9, float f, float f2, List list, Long l, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = wrzndvw;
        this.AAWjF6fH = bR5hKZl9;
        this.QVd7WzeM = f;
        this.ETXmI = f2;
        this.yzolvGg = list;
        this.LyrUgTu = l;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new ztdEs0i(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((ztdEs0i) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        UI_s6jImW7A.rGxYDgGQl(obj);
        float f = this.QVd7WzeM;
        float f2 = this.ETXmI;
        float min = Math.min(1.0f, 1024.0f / Math.max(f, f2));
        int max = Math.max(1, (int) (f * min));
        int max2 = Math.max(1, (int) (min * f2));
        int i = max * max2;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = -1;
        }
        return Graphics_k91.jFnKp(new pWy55fb(max, max2, bArr, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f / max, f2 / max2), this.ADIKda, this.yzolvGg, this.LyrUgTu);
    }
}
