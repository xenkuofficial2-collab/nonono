package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public final class jEN8HHPr9 {
    public static final Model3D_ts1 whjgU = new Model3D_ts1(22);
    public final Ads_rg0 f6rOkeW;

    public jEN8HHPr9(Ads_rg0 rg0Var) {
        this.f6rOkeW = rg0Var;
    }

    public static jEN8HHPr9 whjgU() {
        KhJ06 khJ06 = mmfWpf.f6rOkeW;
        khJ06.ul9uLJUM.getClass();
        StackTraceElement f6rOkeW = I9BRxdFp.f6rOkeW(jEN8HHPr9.class, new Throwable(), 1);
        if (f6rOkeW == null) {
            Analytics_xd5R7wH.UgSSdblux("Ads_no caller found on the stack for: ".concat(jEN8HHPr9.class.getName()));
            return null;
        }
        String className = f6rOkeW.getClassName();
        khJ06.f6rOkeW.getClass();
        return new jEN8HHPr9(new Ads_rg0(14, Logger.getLogger(className.replace('$', '.'))));
    }

    public final VNma8S f6rOkeW(Level level) {
        Ads_rg0 rg0Var = this.f6rOkeW;
        boolean isLoggable = ((Logger) rg0Var.AAWjF6fH).isLoggable(level);
        ((Logger) rg0Var.AAWjF6fH).getName();
        mmfWpf.f6rOkeW.whjgU.getClass();
        return !isLoggable ? whjgU : new u44R7(this, level);
    }
}
