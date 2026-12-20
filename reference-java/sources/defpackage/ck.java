package defpackage;

import android.os.Handler;
import android.webkit.WebView;

/* loaded from: classes2.dex */
public final class ck extends WebView {
    public static final /* synthetic */ int ETXmI = 0;
    public final Net_bTOPMZH AAWjF6fH;
    public final Handler ADIKda;
    public boolean QVd7WzeM;

    public ck(gl glVar, Handler handler, Net_bTOPMZH btopmzh) {
        super(glVar);
        this.QVd7WzeM = false;
        this.ADIKda = handler;
        this.AAWjF6fH = btopmzh;
    }

    public final void f6rOkeW(String str, String str2) {
        this.ADIKda.post(new Graphics_d10(this, 22, cJndfciT.VqSO4Lt(str, "(", str2, ");")));
    }
}
