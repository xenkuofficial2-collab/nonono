package defpackage;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.View;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class UI_fy0 extends sy0 {
    public final Object HFMOOd6dn;
    public final /* synthetic */ int UgSSdblux = 2;
    public final Object pCMOplmOO;

    public UI_fy0(p3 p3Var, dy0 dy0Var, DisplayMetrics displayMetrics, View view, f11 f11Var) {
        super("v/A8hKoqflb8uQc/N8/cZr4I3bjbR2AHVOWoGsz3PlSJp85s+ljQhf9E1tYq+mhV", "HSv9AQAKi+xC3Vva/4/bEBGdao0CIwcQtGQZuJDap9c=", p3Var, dy0Var, f11Var.f6rOkeW(Token.BREAK));
        this.HFMOOd6dn = displayMetrics;
        this.pCMOplmOO = view;
    }

    @Override // defpackage.sy0
    public final void f6rOkeW(Method method, p3 p3Var) {
        switch (this.UgSSdblux) {
            case 0:
                Object[] objArr = (Object[]) method.invoke("", (View) this.pCMOplmOO, (Activity) this.HFMOOd6dn);
                objArr.getClass();
                synchronized (p3Var) {
                    long longValue = ((Long) objArr[0]).longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).WfEYtijf(longValue);
                    long longValue2 = ((Long) objArr[1]).longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).nATouEU(longValue2);
                    String str = (String) objArr[2];
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).OR3ZV9Ue(str);
                }
                return;
            case 1:
                Long[] lArr = new Long[9];
                Arrays.fill((Object[]) lArr, (Object) (-1L));
                Map map = (Map) this.HFMOOd6dn;
                Long l = (Long) map.get("tcq");
                if (l == null) {
                    l = -1L;
                }
                lArr[0] = l;
                Long l2 = (Long) map.get("tpq");
                if (l2 == null) {
                    l2 = -1L;
                }
                lArr[1] = l2;
                Long l3 = (Long) map.get("tcv");
                if (l3 == null) {
                    l3 = -1L;
                }
                lArr[2] = l3;
                Long l4 = (Long) map.get("tpv");
                if (l4 == null) {
                    l4 = -1L;
                }
                lArr[3] = l4;
                Long l5 = (Long) map.get("tchv");
                if (l5 == null) {
                    l5 = -1L;
                }
                lArr[4] = l5;
                Long l6 = (Long) map.get("tphv");
                if (l6 == null) {
                    l6 = -1L;
                }
                lArr[5] = l6;
                Long l7 = (Long) map.get("tcc");
                if (l7 == null) {
                    l7 = -1L;
                }
                lArr[6] = l7;
                Long l8 = (Long) map.get("tpc");
                if (l8 == null) {
                    l8 = -1L;
                }
                lArr[7] = l8;
                Long l9 = (Long) map.get("tst");
                if (l9 == null) {
                    l9 = -1L;
                }
                lArr[8] = l9;
                for (int i = 0; i < 9; i++) {
                    if (lArr[i] == null) {
                        lArr[i] = -1L;
                    }
                }
                Long[] lArr2 = (Long[]) method.invoke("", lArr, Integer.valueOf(((iw0) this.pCMOplmOO).ordinal()));
                lArr2.getClass();
                synchronized (p3Var) {
                    long longValue3 = lArr2[0].longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).Jtx7w0m(longValue3);
                    long longValue4 = lArr2[1].longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).JDp16(longValue4);
                    long longValue5 = lArr2[2].longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).nccOKIk2y(longValue5);
                    long longValue6 = lArr2[3].longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).kpJ6UDC(longValue6);
                    long longValue7 = lArr2[4].longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).ICM9sxe(longValue7);
                    long longValue8 = lArr2[5].longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).tbvUv(longValue8);
                    long longValue9 = lArr2[6].longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).UhKhm3qDn(longValue9);
                    long longValue10 = lArr2[7].longValue();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).EdgpIq(longValue10);
                }
                return;
            default:
                View view = (View) this.pCMOplmOO;
                if (view == null) {
                    return;
                }
                Object invoke = method.invoke("", (DisplayMetrics) this.HFMOOd6dn, view);
                invoke.getClass();
                Long[] lArr3 = (Long[]) invoke;
                e4 nccOKIk2y = f4.nccOKIk2y();
                long longValue11 = lArr3[2].longValue();
                nccOKIk2y.whjgU();
                ((f4) nccOKIk2y.AAWjF6fH).wG8XtF(longValue11);
                long longValue12 = lArr3[1].longValue();
                nccOKIk2y.whjgU();
                ((f4) nccOKIk2y.AAWjF6fH).YjE2wtb2(longValue12);
                long longValue13 = lArr3[0].longValue();
                nccOKIk2y.whjgU();
                ((f4) nccOKIk2y.AAWjF6fH).wDcZsq(longValue13);
                long longValue14 = lArr3[3].longValue();
                nccOKIk2y.whjgU();
                ((f4) nccOKIk2y.AAWjF6fH).efpUr(longValue14);
                long longValue15 = lArr3[4].longValue();
                nccOKIk2y.whjgU();
                ((f4) nccOKIk2y.AAWjF6fH).JDp16(longValue15);
                synchronized (p3Var) {
                    f4 f4Var = (f4) nccOKIk2y.ezDzCv6();
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).QsFrG(f4Var);
                }
                return;
        }
    }

    public UI_fy0(p3 p3Var, dy0 dy0Var, View view, Activity activity, f11 f11Var) {
        super("+SmdN/T+SJ12/2R6bMUr7VI7s72fTI6GlxddYMnYcTah9HUb6c8xGwTAeRr3Svpr", "4ulfbTBLXezZNDG60Q+yn+SWSNT5N/XNQ2Lpr21+nZ8=", p3Var, dy0Var, f11Var.f6rOkeW(Token.DEC));
        this.pCMOplmOO = view;
        this.HFMOOd6dn = activity;
    }

    public UI_fy0(p3 p3Var, dy0 dy0Var, iw0 iw0Var, Map map, f11 f11Var) {
        super("0HpQ0gpbJST4ZNYwXPhTXeMjfSkRocBP5HfYRD8d4QYBJUIV4KBwbcsOrHSK7j7P", "LecovlaXlBWjYI3Nn3ZnbdZIgTmw6ukRhkZgN4vrXK0=", p3Var, dy0Var, f11Var.f6rOkeW(Token.DO));
        this.HFMOOd6dn = map;
        this.pCMOplmOO = iw0Var;
    }
}
