package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class zh extends UI_wm1 {
    public final Net_w32 AAWjF6fH;
    public final zk ETXmI;
    public final String QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zh(Context context, String str, String str2, zk zkVar) {
        super(7);
        String wDcZsq = h32.YjE2wtb2.ezDzCv6.wDcZsq(context, str);
        this.AAWjF6fH = new Net_w32(context, wDcZsq);
        this.QVd7WzeM = str2;
        this.ETXmI = zkVar;
    }

    @Override // defpackage.UI_wm1
    public final void pyd8GKq() {
        String str = this.QVd7WzeM;
        zk zkVar = this.ETXmI;
        Net_w32 w32Var = this.AAWjF6fH;
        if (zkVar == null) {
            w32Var.f6rOkeW(str, null);
        } else {
            new Graphics_VfGLH9F((xx1) zkVar.AAWjF6fH, w32Var, kq.l844Z, null, null, 18).rj2oTU(str);
        }
    }
}
