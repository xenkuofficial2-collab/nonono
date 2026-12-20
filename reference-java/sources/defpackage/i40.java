package defpackage;

import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final class i40 extends TimeoutException {
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ i40(String str, int i) {
        super(str);
        this.ADIKda = i;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        int i = this.ADIKda;
        synchronized (this) {
            switch (i) {
                case 0:
                    setStackTrace(new StackTraceElement[0]);
                    return this;
                default:
                    setStackTrace(new StackTraceElement[0]);
                    return this;
            }
        }
    }
}
