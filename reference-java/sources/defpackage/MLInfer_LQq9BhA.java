package defpackage;

import com.google.mediapipe.tasks.core.ErrorListener;
import com.google.mediapipe.tasks.core.OutputHandler;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class MLInfer_LQq9BhA implements Consumer {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ OutputHandler whjgU;

    public /* synthetic */ MLInfer_LQq9BhA(OutputHandler outputHandler, int i) {
        this.f6rOkeW = i;
        this.whjgU = outputHandler;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f6rOkeW;
        OutputHandler outputHandler = this.whjgU;
        switch (i) {
            case 0:
                outputHandler.setResultListener((OutputHandler.ResultListener) obj);
                break;
            default:
                outputHandler.setErrorListener((ErrorListener) obj);
                break;
        }
    }
}
