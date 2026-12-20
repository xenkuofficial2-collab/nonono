package defpackage;

import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.SystemClock;

/* loaded from: classes2.dex */
public final /* synthetic */ class kz1 implements ga0, f5 {
    public static final /* synthetic */ kz1 AAWjF6fH = new kz1(7);
    public static final /* synthetic */ kz1 QVd7WzeM = new kz1(8);
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ kz1(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.ga0
    /* renamed from: wZgCypW */
    public void mo305wZgCypW(Object obj) {
        long j;
        l10 l10Var;
        hw1 hw1Var;
        switch (this.ADIKda) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
            default:
                s32 s32Var = (s32) obj;
                x32 x32Var = s32Var.whjgU;
                if (s32Var == x32Var.pCMOplmOO && (l10Var = x32Var.ETXmI) != null && x32Var.vnhhF08tq && (hw1Var = ((MediaCodec_z32) l10Var.AAWjF6fH).udFZ2CUi) != null) {
                    hw1Var.f6rOkeW();
                    break;
                }
                break;
            case 7:
                s32 s32Var2 = (s32) obj;
                x32 x32Var2 = s32Var2.whjgU;
                if (s32Var2 == x32Var2.pCMOplmOO && x32Var2.ETXmI != null) {
                    pt ptVar = x32Var2.LyrUgTu;
                    int i = ptVar.whjgU;
                    if (i != -1) {
                        long j2 = ((r12) ptVar.l844Z).ul9uLJUM / i;
                        n32 n32Var = x32Var2.qLct9R1Ik;
                        n32Var.getClass();
                        j = to0.v1apS(n32Var.f6rOkeW.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime() - x32Var2.ABtCvv;
                    l10 l10Var2 = x32Var2.ETXmI;
                    int i2 = ((r12) x32Var2.LyrUgTu.l844Z).ul9uLJUM;
                    c62 c62Var = ((MediaCodec_z32) l10Var2.AAWjF6fH).Wfzx5PyIL;
                    long rGxYDgGQl = to0.rGxYDgGQl(j);
                    Handler handler = (Handler) c62Var.f6rOkeW;
                    if (handler != null) {
                        handler.post(new t12(c62Var, i2, rGxYDgGQl, elapsedRealtime));
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.f5
    public Object whjgU(IBinder iBinder) {
        int i = it0.AAWjF6fH;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHsdpService");
        return queryLocalInterface instanceof z41 ? (z41) queryLocalInterface : new nj0(iBinder, "com.google.android.play.core.hsdp.protocol.IHsdpService", 2);
    }
}
