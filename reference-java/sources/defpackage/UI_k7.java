package defpackage;

import android.view.View;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class UI_k7 extends s7 {
    public final Object ADIKda;
    public final /* synthetic */ int pCMOplmOO = 0;

    public UI_k7(v6 v6Var, p3 p3Var, int i, View view) {
        super(v6Var, "VzDqK2Qhy8m7H6PB3RHMrYQm7t7BOqRME2wj8aNqSR2BjSd40n1j7ifz58mO7qiY", "hfynBEe6dOlNQP0Wi5l4Y33EmMRACcuQi8Wz4tphvls=", p3Var, i, 57);
        this.ADIKda = view;
    }

    @Override // defpackage.s7
    public final void f6rOkeW() {
        switch (this.pCMOplmOO) {
            case 0:
                Method method = this.l844Z;
                UI_L6QQSU2yD l6QQSU2yD = (UI_L6QQSU2yD) this.ADIKda;
                long[] jArr = (long[]) method.invoke(null, Long.valueOf(l6QQSU2yD.ezDzCv6), Long.valueOf(l6QQSU2yD.ul9uLJUM), Long.valueOf(l6QQSU2yD.l844Z), Long.valueOf(l6QQSU2yD.UgSSdblux));
                p3 p3Var = this.ul9uLJUM;
                synchronized (p3Var) {
                    long j = jArr[0];
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).ICM9sxe(j);
                    long j2 = jArr[1];
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).tbvUv(j2);
                }
                return;
            case 1:
                Method method2 = this.l844Z;
                Ads_rg0 rg0Var = (Ads_rg0) this.ADIKda;
                List list = (List) rg0Var.AAWjF6fH;
                rg0Var.AAWjF6fH = Collections.EMPTY_LIST;
                int intValue = ((Integer) method2.invoke(null, list)).intValue();
                p3 p3Var2 = this.ul9uLJUM;
                synchronized (p3Var2) {
                    int ezDzCv6 = cJndfciT.ezDzCv6(intValue);
                    p3Var2.whjgU();
                    ((g4) p3Var2.AAWjF6fH).fOimT(ezDzCv6);
                }
                return;
            case 2:
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) this.ADIKda;
                if (stackTraceElementArr != null) {
                    f6 f6Var = new f6((String) this.l844Z.invoke(null, stackTraceElementArr));
                    p3 p3Var3 = this.ul9uLJUM;
                    synchronized (p3Var3) {
                        try {
                            long longValue = f6Var.UgSSdblux.longValue();
                            p3Var3.whjgU();
                            ((g4) p3Var3.AAWjF6fH).nxY6Wnl(longValue);
                            if (((Boolean) f6Var.HFMOOd6dn).booleanValue()) {
                                int i = ((Boolean) f6Var.pCMOplmOO).booleanValue() ? 1 : 2;
                                p3Var3.whjgU();
                                ((g4) p3Var3.AAWjF6fH).A05T2PMh(i);
                            } else {
                                p3Var3.whjgU();
                                ((g4) p3Var3.AAWjF6fH).A05T2PMh(3);
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            default:
                View view = (View) this.ADIKda;
                if (view != null) {
                    qc qcVar = PoseTrack_tc.OmKzJapbx;
                    g5 g5Var = g5.l844Z;
                    Boolean bool = (Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar);
                    Boolean bool2 = (Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ijnPjP);
                    String str = (String) this.l844Z.invoke(null, view, this.f6rOkeW.f6rOkeW.getResources().getDisplayMetrics(), bool, bool2);
                    x6 x6Var = new x6(11);
                    HashMap v1apS = EffectDef_t4HKSl2w.v1apS(str);
                    if (v1apS != null) {
                        x6Var.l844Z = (Long) v1apS.get(0);
                        x6Var.UgSSdblux = (Long) v1apS.get(1);
                        x6Var.HFMOOd6dn = (Long) v1apS.get(2);
                        x6Var.pCMOplmOO = (Long) v1apS.get(3);
                        x6Var.ADIKda = (Long) v1apS.get(4);
                    }
                    e4 nccOKIk2y = f4.nccOKIk2y();
                    long longValue2 = x6Var.l844Z.longValue();
                    nccOKIk2y.whjgU();
                    ((f4) nccOKIk2y.AAWjF6fH).wG8XtF(longValue2);
                    long longValue3 = x6Var.UgSSdblux.longValue();
                    nccOKIk2y.whjgU();
                    ((f4) nccOKIk2y.AAWjF6fH).YjE2wtb2(longValue3);
                    long longValue4 = x6Var.HFMOOd6dn.longValue();
                    nccOKIk2y.whjgU();
                    ((f4) nccOKIk2y.AAWjF6fH).wDcZsq(longValue4);
                    if (bool2.booleanValue()) {
                        long longValue5 = x6Var.ADIKda.longValue();
                        nccOKIk2y.whjgU();
                        ((f4) nccOKIk2y.AAWjF6fH).efpUr(longValue5);
                    }
                    if (bool.booleanValue()) {
                        long longValue6 = x6Var.pCMOplmOO.longValue();
                        nccOKIk2y.whjgU();
                        ((f4) nccOKIk2y.AAWjF6fH).JDp16(longValue6);
                    }
                    p3 p3Var4 = this.ul9uLJUM;
                    f4 f4Var = (f4) nccOKIk2y.ezDzCv6();
                    p3Var4.whjgU();
                    ((g4) p3Var4.AAWjF6fH).QsFrG(f4Var);
                    return;
                }
                return;
        }
    }

    public UI_k7(v6 v6Var, p3 p3Var, int i, UI_L6QQSU2yD l6QQSU2yD) {
        super(v6Var, "E/sg0vUYFi5Bw2LDcnUx8YELJ5gJbWpKSsyXBS4wtTA0vM6aRXc8TfjEIpMXOBOU", "C6Zx/ReDfes3xuOLYM/P73Od5EVB6nq/3rtPt/P4yDY=", p3Var, i, 85);
        this.ADIKda = l6QQSU2yD;
    }

    public UI_k7(v6 v6Var, p3 p3Var, int i, Ads_rg0 rg0Var) {
        super(v6Var, "GPSX0oVi73Ib8ecKWrSO3VUHY/Mu2TTTkcz/0tATF/nBEKf0stmuRgI/3NEubSXp", "0ZzYmiv0qxgWNUCiGggnRm3zxanwNQmqihAv5i6tqkg=", p3Var, i, 94);
        this.ADIKda = rg0Var;
    }

    public UI_k7(v6 v6Var, p3 p3Var, int i, StackTraceElement[] stackTraceElementArr) {
        super(v6Var, "GZf/veAWBQM0/jbyrn8H67cJiuqpXpAd+9T53BBfmWzP5T3uqttu9ou0WokFZSq8", "O4B/kAjR/YQMOddpgzIrgUcoaK62iIn/Qlm3PN6Mw/o=", p3Var, i, 45);
        this.ADIKda = stackTraceElementArr;
    }
}
