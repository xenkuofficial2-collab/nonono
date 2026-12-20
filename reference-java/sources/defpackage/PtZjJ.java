package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public class PtZjJ extends Handler {
    public final /* synthetic */ int f6rOkeW;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PtZjJ(Looper looper, int i) {
        super(looper);
        this.f6rOkeW = i;
        switch (i) {
            case 1:
                super(looper);
                break;
            case 2:
                super(looper);
                Looper.getMainLooper();
                break;
            case 3:
                super(looper);
                Looper.getMainLooper();
                break;
            default:
                Looper.getMainLooper();
                break;
        }
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        switch (this.f6rOkeW) {
            case 3:
                f6rOkeW(message);
                break;
            default:
                super.dispatchMessage(message);
                break;
        }
    }

    public void f6rOkeW(Message message) {
        super.dispatchMessage(message);
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ PtZjJ(Looper looper, Handler.Callback callback, int i) {
        super(looper, callback);
        this.f6rOkeW = i;
    }
}
