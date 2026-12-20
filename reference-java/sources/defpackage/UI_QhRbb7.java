package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public class UI_QhRbb7 extends UI_egEfn {
    public static Class AAWjF6fH;
    public static Method ADIKda;
    public static Field ETXmI;
    public static Field QVd7WzeM;
    public static boolean pCMOplmOO;
    public SZfC1kKe HFMOOd6dn;
    public UI_E9psu UgSSdblux;
    public final WindowInsets ezDzCv6;
    public SZfC1kKe l844Z;
    public SZfC1kKe[] ul9uLJUM;

    public UI_QhRbb7(UI_E9psu e9psu, UI_QhRbb7 qhRbb7) {
        this(e9psu, new WindowInsets(qhRbb7.ezDzCv6));
    }

    private static void efpUr() {
        try {
            ADIKda = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            AAWjF6fH = cls;
            QVd7WzeM = cls.getDeclaredField("mVisibleInsets");
            ETXmI = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            QVd7WzeM.setAccessible(true);
            ETXmI.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            e.getMessage();
        }
        pCMOplmOO = true;
    }

    private SZfC1kKe kYyJL6z() {
        UI_E9psu e9psu = this.UgSSdblux;
        return e9psu != null ? e9psu.f6rOkeW.AAWjF6fH() : SZfC1kKe.l844Z;
    }

    private SZfC1kKe u7AVZt5(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            MLInfer_w0AmcI.qLct9R1Ik("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!pCMOplmOO) {
            efpUr();
        }
        Method method = ADIKda;
        if (method != null && AAWjF6fH != null && QVd7WzeM != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    return null;
                }
                Rect rect = (Rect) QVd7WzeM.get(ETXmI.get(invoke));
                if (rect != null) {
                    return SZfC1kKe.whjgU(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                e.getMessage();
            }
        }
        return null;
    }

    private SZfC1kKe v1apS(int i, boolean Ads_z) {
        SZfC1kKe sZfC1kKe = SZfC1kKe.l844Z;
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                sZfC1kKe = SZfC1kKe.f6rOkeW(sZfC1kKe, LjzdkTaiR(i2, Ads_z));
            }
        }
        return sZfC1kKe;
    }

    @Override // defpackage.UI_egEfn
    public final SZfC1kKe ETXmI() {
        if (this.l844Z == null) {
            WindowInsets windowInsets = this.ezDzCv6;
            this.l844Z = SZfC1kKe.whjgU(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.l844Z;
    }

    @Override // defpackage.UI_egEfn
    public SZfC1kKe HFMOOd6dn(int i) {
        return v1apS(i, false);
    }

    @Override // defpackage.UI_egEfn
    public boolean K9OlLG() {
        return this.ezDzCv6.isRound();
    }

    public SZfC1kKe LjzdkTaiR(int i, boolean Ads_z) {
        SZfC1kKe AAWjF6fH2;
        int i2;
        if (i == 1) {
            return Ads_z ? SZfC1kKe.whjgU(0, Math.max(kYyJL6z().whjgU, ETXmI().whjgU), 0, 0) : SZfC1kKe.whjgU(0, ETXmI().whjgU, 0, 0);
        }
        if (i == 2) {
            if (Ads_z) {
                SZfC1kKe kYyJL6z = kYyJL6z();
                SZfC1kKe AAWjF6fH3 = AAWjF6fH();
                return SZfC1kKe.whjgU(Math.max(kYyJL6z.f6rOkeW, AAWjF6fH3.f6rOkeW), 0, Math.max(kYyJL6z.ezDzCv6, AAWjF6fH3.ezDzCv6), Math.max(kYyJL6z.ul9uLJUM, AAWjF6fH3.ul9uLJUM));
            }
            SZfC1kKe ETXmI2 = ETXmI();
            UI_E9psu e9psu = this.UgSSdblux;
            AAWjF6fH2 = e9psu != null ? e9psu.f6rOkeW.AAWjF6fH() : null;
            int i3 = ETXmI2.ul9uLJUM;
            if (AAWjF6fH2 != null) {
                i3 = Math.min(i3, AAWjF6fH2.ul9uLJUM);
            }
            return SZfC1kKe.whjgU(ETXmI2.f6rOkeW, 0, ETXmI2.ezDzCv6, i3);
        }
        SZfC1kKe sZfC1kKe = SZfC1kKe.l844Z;
        if (i == 8) {
            SZfC1kKe[] sZfC1kKeArr = this.ul9uLJUM;
            AAWjF6fH2 = sZfC1kKeArr != null ? sZfC1kKeArr[PoseTrack_WFQv2VwP.yzolvGg(8)] : null;
            if (AAWjF6fH2 != null) {
                return AAWjF6fH2;
            }
            SZfC1kKe ETXmI3 = ETXmI();
            SZfC1kKe kYyJL6z2 = kYyJL6z();
            int i4 = ETXmI3.ul9uLJUM;
            if (i4 > kYyJL6z2.ul9uLJUM) {
                return SZfC1kKe.whjgU(0, 0, 0, i4);
            }
            SZfC1kKe sZfC1kKe2 = this.HFMOOd6dn;
            if (sZfC1kKe2 != null && !sZfC1kKe2.equals(sZfC1kKe) && (i2 = this.HFMOOd6dn.ul9uLJUM) > kYyJL6z2.ul9uLJUM) {
                return SZfC1kKe.whjgU(0, 0, 0, i2);
            }
        } else {
            if (i == 16) {
                return QVd7WzeM();
            }
            if (i == 32) {
                return ADIKda();
            }
            if (i == 64) {
                return yzolvGg();
            }
            if (i == 128) {
                UI_E9psu e9psu2 = this.UgSSdblux;
                uTDg3VOkA UgSSdblux = e9psu2 != null ? e9psu2.f6rOkeW.UgSSdblux() : UgSSdblux();
                if (UgSSdblux != null) {
                    int i5 = Build.VERSION.SDK_INT;
                    return SZfC1kKe.whjgU(i5 >= 28 ? UI_oPCxjDsMs.ADIKda(UgSSdblux.f6rOkeW) : 0, i5 >= 28 ? UI_oPCxjDsMs.QVd7WzeM(UgSSdblux.f6rOkeW) : 0, i5 >= 28 ? UI_oPCxjDsMs.AAWjF6fH(UgSSdblux.f6rOkeW) : 0, i5 >= 28 ? UI_oPCxjDsMs.pCMOplmOO(UgSSdblux.f6rOkeW) : 0);
                }
            }
        }
        return sZfC1kKe;
    }

    @Override // defpackage.UI_egEfn
    public UI_E9psu LyrUgTu(int i, int i2, int i3, int i4) {
        UI_E9psu ezDzCv6 = UI_E9psu.ezDzCv6(this.ezDzCv6, null);
        int i5 = Build.VERSION.SDK_INT;
        KmDc1 s6yrazx = i5 >= 30 ? new s6YRazx(ezDzCv6) : i5 >= 29 ? new URTN6(ezDzCv6) : new KDRt1S(ezDzCv6);
        s6yrazx.HFMOOd6dn(UI_E9psu.f6rOkeW(ETXmI(), i, i2, i3, i4));
        s6yrazx.l844Z(UI_E9psu.f6rOkeW(AAWjF6fH(), i, i2, i3, i4));
        return s6yrazx.whjgU();
    }

    @Override // defpackage.UI_egEfn
    public boolean VqSO4Lt(int i) {
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0 && !nccOKIk2y(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.UI_egEfn
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.HFMOOd6dn, ((UI_QhRbb7) obj).HFMOOd6dn);
        }
        return false;
    }

    @Override // defpackage.UI_egEfn
    public void l844Z(UI_E9psu e9psu) {
        e9psu.f6rOkeW.rGxYDgGQl(this.UgSSdblux);
        e9psu.f6rOkeW.rj2oTU(this.HFMOOd6dn);
    }

    public boolean nccOKIk2y(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !LjzdkTaiR(i, false).equals(SZfC1kKe.l844Z);
    }

    @Override // defpackage.UI_egEfn
    public SZfC1kKe pCMOplmOO(int i) {
        return v1apS(i, true);
    }

    @Override // defpackage.UI_egEfn
    public void qLct9R1Ik(SZfC1kKe[] sZfC1kKeArr) {
        this.ul9uLJUM = sZfC1kKeArr;
    }

    @Override // defpackage.UI_egEfn
    public void rGxYDgGQl(UI_E9psu e9psu) {
        this.UgSSdblux = e9psu;
    }

    @Override // defpackage.UI_egEfn
    public void rj2oTU(SZfC1kKe sZfC1kKe) {
        this.HFMOOd6dn = sZfC1kKe;
    }

    @Override // defpackage.UI_egEfn
    public void ul9uLJUM(View view) {
        SZfC1kKe u7AVZt5 = u7AVZt5(view);
        if (u7AVZt5 == null) {
            u7AVZt5 = SZfC1kKe.l844Z;
        }
        rj2oTU(u7AVZt5);
    }

    public UI_QhRbb7(UI_E9psu e9psu, WindowInsets windowInsets) {
        super(e9psu);
        this.l844Z = null;
        this.ezDzCv6 = windowInsets;
    }
}
