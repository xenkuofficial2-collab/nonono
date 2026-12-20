package defpackage;

import android.app.AlertDialog;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public final class ce0 extends TimerTask {
    public final /* synthetic */ Timer AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public ce0(UI_ur0 ur0Var, UI_kt ktVar, Timer timer) {
        this.QVd7WzeM = ktVar;
        this.AAWjF6fH = timer;
        Objects.requireNonNull(ur0Var);
        this.ETXmI = ur0Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        Timer timer = this.AAWjF6fH;
        Object obj = this.QVd7WzeM;
        Object obj2 = this.ETXmI;
        switch (i) {
            case 0:
                ((AlertDialog) obj).dismiss();
                timer.cancel();
                UI_qPOQV9uC qpoqv9uc = (UI_qPOQV9uC) obj2;
                if (qpoqv9uc != null) {
                    qpoqv9uc.wZgCypW();
                    break;
                }
                break;
            default:
                ((UI_ur0) obj2).LyrUgTu.K9OlLG();
                Graphics_st stVar = ((UI_lt) ((UI_kt) obj).AAWjF6fH).ADIKda;
                oj0 oj0Var = UI_d22.ETXmI;
                Objects.requireNonNull(stVar);
                oj0Var.post(new jt(stVar, 0));
                timer.cancel();
                break;
        }
    }

    public ce0(Graphics_he0 he0Var, AlertDialog alertDialog, Timer timer, UI_qPOQV9uC qpoqv9uc) {
        this.QVd7WzeM = alertDialog;
        this.AAWjF6fH = timer;
        this.ETXmI = qpoqv9uc;
    }
}
