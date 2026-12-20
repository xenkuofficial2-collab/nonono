package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class rw implements r10 {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ rw(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.r10
    public final void JDp16(Context context) {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 0:
                try {
                    try {
                        ((vn0) obj).f6rOkeW.QVd7WzeM();
                        break;
                    } catch (Throwable th) {
                        throw new on0(th);
                    }
                } catch (on0 unused) {
                    int i2 = s90.whjgU;
                    s90.AAWjF6fH(5);
                    return;
                }
            default:
                UI_zs zsVar = (UI_zs) obj;
                if (zsVar != null) {
                    zsVar.onPause();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.r10
    public final void UgSSdblux(Context context) {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 0:
                try {
                    try {
                        ((vn0) obj).f6rOkeW.AAWjF6fH();
                        break;
                    } catch (Throwable th) {
                        throw new on0(th);
                    }
                } catch (on0 unused) {
                    int i2 = s90.whjgU;
                    s90.AAWjF6fH(5);
                    return;
                }
            default:
                UI_zs zsVar = (UI_zs) obj;
                if (zsVar != null) {
                    zsVar.destroy();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.r10
    public final void ul9uLJUM(Context context) {
        on0 on0Var;
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 0:
                try {
                    try {
                        rj rjVar = ((vn0) obj).f6rOkeW;
                        rjVar.q1hLB4();
                        if (context != null) {
                            try {
                                rjVar.OR3ZV9Ue(new Pb4JcqXq(context));
                                return;
                            } finally {
                            }
                        }
                        return;
                    } finally {
                    }
                } catch (on0 unused) {
                    int i2 = s90.whjgU;
                    s90.AAWjF6fH(5);
                    return;
                }
            default:
                UI_zs zsVar = (UI_zs) obj;
                if (zsVar != null) {
                    zsVar.onResume();
                    return;
                }
                return;
        }
    }
}
