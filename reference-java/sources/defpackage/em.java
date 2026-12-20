package defpackage;

import android.content.Context;
import android.os.Process;

/* loaded from: classes2.dex */
public final class em extends Thread {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public em(hu huVar, Runnable runnable, String str, Runnable runnable2) {
        super(runnable, str);
        this.AAWjF6fH = runnable2;
        this.QVd7WzeM = huVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.ADIKda) {
            case 0:
                new Net_w32((Context) this.AAWjF6fH, null).f6rOkeW((String) this.QVd7WzeM, null);
                break;
            default:
                Process.setThreadPriority(((hu) this.QVd7WzeM).whjgU);
                ((Runnable) this.AAWjF6fH).run();
                break;
        }
    }

    public em(pj0 pj0Var, Context context, String str) {
        this.AAWjF6fH = context;
        this.QVd7WzeM = str;
    }
}
