package defpackage;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class UI_jbPmA extends wyF7IHVMV implements Runnable {
    public final WeakReference ADIKda;

    public UI_jbPmA(Graphics_hsVucIx hsvucix) {
        this.ADIKda = new WeakReference(hsvucix);
    }

    @Override // java.lang.Runnable
    public final void run() {
        UI_AcNHaVO.f6rOkeW((EditText) this.ADIKda.get(), 1);
    }

    @Override // defpackage.wyF7IHVMV
    public final void whjgU() {
        Handler handler;
        EditText editText = (EditText) this.ADIKda.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }
}
