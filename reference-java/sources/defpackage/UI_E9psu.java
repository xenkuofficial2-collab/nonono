package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* loaded from: classes.dex */
public final class UI_E9psu {
    public static final UI_E9psu whjgU;
    public final UI_egEfn f6rOkeW;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            whjgU = UI_bu7hoKp0E.VqSO4Lt;
        } else {
            whjgU = UI_egEfn.whjgU;
        }
    }

    public UI_E9psu(UI_E9psu e9psu) {
        if (e9psu == null) {
            this.f6rOkeW = new UI_egEfn(this);
            return;
        }
        UI_egEfn egefn = e9psu.f6rOkeW;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && (egefn instanceof UI_bu7hoKp0E)) {
            this.f6rOkeW = new UI_bu7hoKp0E(this, (UI_bu7hoKp0E) egefn);
        } else if (i >= 29 && (egefn instanceof YDBFha4f)) {
            this.f6rOkeW = new YDBFha4f(this, (YDBFha4f) egefn);
        } else if (i >= 28 && (egefn instanceof bJVJC)) {
            this.f6rOkeW = new bJVJC(this, (bJVJC) egefn);
        } else if (egefn instanceof k2Zk9MS) {
            this.f6rOkeW = new k2Zk9MS(this, (k2Zk9MS) egefn);
        } else if (egefn instanceof UI_QhRbb7) {
            this.f6rOkeW = new UI_QhRbb7(this, (UI_QhRbb7) egefn);
        } else {
            this.f6rOkeW = new UI_egEfn(this);
        }
        egefn.l844Z(this);
    }

    public static UI_E9psu ezDzCv6(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        UI_E9psu e9psu = new UI_E9psu(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = UI_YLklNBk9A.f6rOkeW;
            UI_E9psu f6rOkeW = UI_jj90yEyE.f6rOkeW(view);
            UI_egEfn egefn = e9psu.f6rOkeW;
            egefn.rGxYDgGQl(f6rOkeW);
            egefn.ul9uLJUM(view.getRootView());
        }
        return e9psu;
    }

    public static SZfC1kKe f6rOkeW(SZfC1kKe sZfC1kKe, int i, int i2, int i3, int i4) {
        int max = Math.max(0, sZfC1kKe.f6rOkeW - i);
        int max2 = Math.max(0, sZfC1kKe.whjgU - i2);
        int max3 = Math.max(0, sZfC1kKe.ezDzCv6 - i3);
        int max4 = Math.max(0, sZfC1kKe.ul9uLJUM - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? sZfC1kKe : SZfC1kKe.whjgU(max, max2, max3, max4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UI_E9psu) {
            return Objects.equals(this.f6rOkeW, ((UI_E9psu) obj).f6rOkeW);
        }
        return false;
    }

    public final int hashCode() {
        UI_egEfn egefn = this.f6rOkeW;
        if (egefn == null) {
            return 0;
        }
        return egefn.hashCode();
    }

    public final WindowInsets whjgU() {
        UI_egEfn egefn = this.f6rOkeW;
        if (egefn instanceof UI_QhRbb7) {
            return ((UI_QhRbb7) egefn).ezDzCv6;
        }
        return null;
    }

    public UI_E9psu(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.f6rOkeW = new UI_bu7hoKp0E(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.f6rOkeW = new YDBFha4f(this, windowInsets);
        } else if (i >= 28) {
            this.f6rOkeW = new bJVJC(this, windowInsets);
        } else {
            this.f6rOkeW = new k2Zk9MS(this, windowInsets);
        }
    }
}
