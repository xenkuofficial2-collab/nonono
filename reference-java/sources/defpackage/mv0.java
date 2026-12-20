package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes2.dex */
public final class mv0 extends ZoQjxgQI {
    public /* synthetic */ Object AAWjF6fH;
    public Mutex ADIKda;
    public int ETXmI;
    public final /* synthetic */ pv0 QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public mv0(pv0 pv0Var, ZoQjxgQI zoQjxgQI) {
        super(zoQjxgQI);
        this.QVd7WzeM = pv0Var;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        this.AAWjF6fH = obj;
        this.ETXmI |= Integer.MIN_VALUE;
        return pv0.ul9uLJUM(this.QVd7WzeM, this);
    }
}
