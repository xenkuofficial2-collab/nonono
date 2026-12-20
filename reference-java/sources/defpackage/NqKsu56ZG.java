package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes2.dex */
public final class NqKsu56ZG extends ZoQjxgQI {
    public /* synthetic */ Object AAWjF6fH;
    public Mutex ADIKda;
    public int ETXmI;
    public final /* synthetic */ Analytics_UYw0d QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public NqKsu56ZG(Analytics_UYw0d uYw0d, ZoQjxgQI zoQjxgQI) {
        super(zoQjxgQI);
        this.QVd7WzeM = uYw0d;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        this.AAWjF6fH = obj;
        this.ETXmI |= Integer.MIN_VALUE;
        return this.QVd7WzeM.whjgU(this);
    }
}
