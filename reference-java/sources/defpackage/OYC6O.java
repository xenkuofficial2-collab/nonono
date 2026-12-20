package defpackage;

import android.content.Context;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes.dex */
public final class OYC6O extends ZoQjxgQI {
    public INj0gv AAWjF6fH;
    public Context ADIKda;
    public int ETXmI;
    public final /* synthetic */ oEHRlpc LyrUgTu;
    public Mutex QVd7WzeM;
    public int wZgCypW;
    public /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public OYC6O(oEHRlpc oehrlpc, ZoQjxgQI zoQjxgQI) {
        super(zoQjxgQI);
        this.LyrUgTu = oehrlpc;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        this.yzolvGg = obj;
        this.wZgCypW |= Integer.MIN_VALUE;
        return this.LyrUgTu.f6rOkeW(null, null, this);
    }
}
