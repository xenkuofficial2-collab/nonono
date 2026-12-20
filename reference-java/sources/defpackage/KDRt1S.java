package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class KDRt1S extends KmDc1 {
    public static Constructor HFMOOd6dn;
    public static boolean UgSSdblux;
    public static Field l844Z;
    public static boolean pCMOplmOO;
    public WindowInsets ezDzCv6;
    public SZfC1kKe ul9uLJUM;

    public KDRt1S() {
        this.ezDzCv6 = ADIKda();
    }

    private static WindowInsets ADIKda() {
        if (!UgSSdblux) {
            try {
                l844Z = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            UgSSdblux = true;
        }
        Field field = l844Z;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!pCMOplmOO) {
            try {
                HFMOOd6dn = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            pCMOplmOO = true;
        }
        Constructor constructor = HFMOOd6dn;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // defpackage.KmDc1
    public void HFMOOd6dn(SZfC1kKe sZfC1kKe) {
        WindowInsets windowInsets = this.ezDzCv6;
        if (windowInsets != null) {
            this.ezDzCv6 = windowInsets.replaceSystemWindowInsets(sZfC1kKe.f6rOkeW, sZfC1kKe.whjgU, sZfC1kKe.ezDzCv6, sZfC1kKe.ul9uLJUM);
        }
    }

    @Override // defpackage.KmDc1
    public void l844Z(SZfC1kKe sZfC1kKe) {
        this.ul9uLJUM = sZfC1kKe;
    }

    @Override // defpackage.KmDc1
    public UI_E9psu whjgU() {
        f6rOkeW();
        UI_E9psu ezDzCv6 = UI_E9psu.ezDzCv6(this.ezDzCv6, null);
        SZfC1kKe[] sZfC1kKeArr = this.whjgU;
        UI_egEfn egefn = ezDzCv6.f6rOkeW;
        egefn.qLct9R1Ik(sZfC1kKeArr);
        egefn.O6GpiiET(this.ul9uLJUM);
        return ezDzCv6;
    }

    public KDRt1S(UI_E9psu e9psu) {
        super(e9psu);
        this.ezDzCv6 = e9psu.whjgU();
    }
}
