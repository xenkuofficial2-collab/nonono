package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.webkit.JsPromptResult;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final /* synthetic */ class s5v6GhhX implements DialogInterface.OnClickListener {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public s5v6GhhX(p1 p1Var, Context context) {
        this.f6rOkeW = 2;
        this.whjgU = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f6rOkeW;
        Object obj = this.whjgU;
        switch (i2) {
            case 0:
                ((AtomicInteger) obj).set(i);
                break;
            case 1:
                ((x) obj).whjgU();
                break;
            case 2:
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                UI_d22.rGxYDgGQl((Context) obj, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
                break;
            case 3:
                ((ml) obj).yzolvGg("User canceled the download.");
                break;
            default:
                ((JsPromptResult) obj).cancel();
                break;
        }
    }

    public /* synthetic */ s5v6GhhX(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }
}
