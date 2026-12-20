package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes2.dex */
public final class kbPid extends ZoQjxgQI {
    public Mutex AAWjF6fH;
    public Graphics_hp ADIKda;
    public final /* synthetic */ Graphics_hp ETXmI;
    public /* synthetic */ Object QVd7WzeM;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public kbPid(Graphics_hp hpVar, ZoQjxgQI zoQjxgQI) {
        super(zoQjxgQI);
        this.ETXmI = hpVar;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        this.QVd7WzeM = obj;
        this.yzolvGg |= Integer.MIN_VALUE;
        return this.ETXmI.ezDzCv6(this);
    }
}
