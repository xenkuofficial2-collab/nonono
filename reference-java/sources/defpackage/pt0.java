package defpackage;

import android.content.Context;
import android.os.Looper;

/* loaded from: classes2.dex */
public final class pt0 {
    public final Context f6rOkeW;
    public final Looper whjgU;

    public pt0(Context context, Looper looper) {
        this.f6rOkeW = context;
        this.whjgU = looper;
    }

    public final void f6rOkeW(String str) {
        tt0 nccOKIk2y = ut0.nccOKIk2y();
        Context context = this.f6rOkeW;
        String packageName = context.getPackageName();
        nccOKIk2y.whjgU();
        ((ut0) nccOKIk2y.AAWjF6fH).efpUr(packageName);
        nccOKIk2y.whjgU();
        ((ut0) nccOKIk2y.AAWjF6fH).YjE2wtb2(2);
        rt0 nccOKIk2y2 = st0.nccOKIk2y();
        nccOKIk2y2.whjgU();
        ((st0) nccOKIk2y2.AAWjF6fH).wG8XtF(str);
        nccOKIk2y2.whjgU();
        ((st0) nccOKIk2y2.AAWjF6fH).efpUr();
        nccOKIk2y.whjgU();
        ((ut0) nccOKIk2y.AAWjF6fH).wG8XtF((st0) nccOKIk2y2.ezDzCv6());
        ss89Nh ss89nh = new ss89Nh(context, this.whjgU, (ut0) nccOKIk2y.ezDzCv6());
        synchronized (ss89nh.LyrUgTu) {
            try {
                if (!ss89nh.QVd7WzeM) {
                    ss89nh.QVd7WzeM = true;
                    ((bu0) ss89nh.AAWjF6fH).yzolvGg();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
