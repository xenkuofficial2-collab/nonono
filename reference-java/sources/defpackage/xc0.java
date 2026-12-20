package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class xc0 implements p20 {
    public final Analytics_lp AAWjF6fH;
    public final Context ADIKda;

    public xc0(Context context, Analytics_lp lpVar) {
        this.ADIKda = context;
        this.AAWjF6fH = lpVar;
    }

    @Override // defpackage.p20
    public final void DVehOvVpO(in0 in0Var) {
        String str = ((bn0) in0Var.whjgU.AAWjF6fH).l844Z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Analytics_lp lpVar = this.AAWjF6fH;
        Context context = this.ADIKda;
        lpVar.getClass();
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.eqTAAq9U7)).booleanValue() && lpVar.f6rOkeW(context) && Analytics_lp.HFMOOd6dn(context)) {
            synchronized (lpVar.AAWjF6fH) {
            }
        }
        lpVar.pCMOplmOO(context, "_aq", str, null);
    }

    @Override // defpackage.p20
    public final void fOimT(pn pnVar) {
    }
}
