package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Build;

/* loaded from: classes.dex */
public final class lxCMWw implements MIeAzqgv {
    public final PoseTrack_K6gFHH5XA f6rOkeW;

    public lxCMWw(PoseTrack_K6gFHH5XA k6gFHH5XA) {
        this.f6rOkeW = k6gFHH5XA;
    }

    public final void f6rOkeW(hLW7qcz hlw7qcz) {
        ClipboardManager clipboardManager = this.f6rOkeW.f6rOkeW;
        if (hlw7qcz != null) {
            clipboardManager.setPrimaryClip(hlw7qcz.f6rOkeW);
        } else if (Build.VERSION.SDK_INT >= 28) {
            clipboardManager.clearPrimaryClip();
        } else {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("", ""));
        }
    }
}
