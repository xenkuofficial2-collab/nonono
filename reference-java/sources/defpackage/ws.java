package defpackage;

import android.content.DialogInterface;
import android.webkit.JsResult;

/* loaded from: classes2.dex */
public final class ws implements DialogInterface.OnClickListener {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ JsResult whjgU;

    public /* synthetic */ ws(JsResult jsResult, int i) {
        this.f6rOkeW = i;
        this.whjgU = jsResult;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f6rOkeW) {
            case 0:
                this.whjgU.cancel();
                break;
            default:
                this.whjgU.confirm();
                break;
        }
    }
}
