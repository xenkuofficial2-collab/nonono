package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class irpyqDQ extends ZoQjxgQI {
    public Mutex AAWjF6fH;
    public Zsf3m ADIKda;
    public final /* synthetic */ RbHtkTk ETXmI;
    public /* synthetic */ Object QVd7WzeM;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public irpyqDQ(RbHtkTk rbHtkTk, Skjdi skjdi) {
        super(skjdi);
        this.ETXmI = rbHtkTk;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        this.QVd7WzeM = obj;
        this.yzolvGg |= Integer.MIN_VALUE;
        return this.ETXmI.f6rOkeW(null, this);
    }
}
