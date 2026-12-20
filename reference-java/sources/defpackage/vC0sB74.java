package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class vC0sB74 extends ZoQjxgQI {
    public Mutex AAWjF6fH;
    public ZWIqQ ADIKda;
    public /* synthetic */ Object ETXmI;
    public int LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ wipCQj yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public vC0sB74(wipCQj wipcqj, ZoQjxgQI zoQjxgQI) {
        super(zoQjxgQI);
        this.yzolvGg = wipcqj;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        this.ETXmI = obj;
        this.LyrUgTu |= Integer.MIN_VALUE;
        return wipCQj.f6rOkeW(this.yzolvGg, null, this);
    }
}
