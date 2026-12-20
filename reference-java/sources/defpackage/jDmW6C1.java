package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public abstract class jDmW6C1 implements h2YQEP {
    public static final boolean LyrUgTu;
    public static final EffectDef_IbZHUkiv wZgCypW;
    public volatile gcgsiH AAWjF6fH;
    public volatile Object ADIKda;
    public volatile it9ld1Tm QVd7WzeM;
    public static final Object ETXmI = new Object();
    public static final JUo6Fsb yzolvGg = new JUo6Fsb();

    static {
        boolean Ads_z;
        EffectDef_IbZHUkiv nilcyea;
        Throwable th;
        EffectDef_IbZHUkiv ibZHUkiv;
        try {
            Ads_z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            Ads_z = false;
        }
        LyrUgTu = Ads_z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable e = null;
        if (property == null || property.contains("Android")) {
            try {
                ibZHUkiv = new BOyV7Lcoj();
            } catch (Error | Exception e2) {
                try {
                    nilcyea = new IUsCPqomQ();
                } catch (Error | Exception e3) {
                    e = e3;
                    nilcyea = new nilCYEA();
                }
                EffectDef_IbZHUkiv ibZHUkiv2 = nilcyea;
                th = e2;
                ibZHUkiv = ibZHUkiv2;
            }
        } else {
            try {
                ibZHUkiv = new IUsCPqomQ();
            } catch (NoClassDefFoundError unused2) {
                ibZHUkiv = new nilCYEA();
            }
        }
        th = null;
        wZgCypW = ibZHUkiv;
        if (e != null) {
            JUo6Fsb jUo6Fsb = yzolvGg;
            Logger f6rOkeW = jUo6Fsb.f6rOkeW();
            Level level = Level.SEVERE;
            f6rOkeW.log(level, "UnsafeAtomicHelper Net_is broken!", th);
            jUo6Fsb.f6rOkeW().log(level, "AtomicReferenceFieldUpdaterAtomicHelper Net_is broken!", e);
        }
    }

    public final void f6rOkeW(it9ld1Tm it9ld1tm) {
        it9ld1tm.f6rOkeW = null;
        while (true) {
            it9ld1Tm it9ld1tm2 = this.QVd7WzeM;
            if (it9ld1tm2 == it9ld1Tm.ezDzCv6) {
                return;
            }
            it9ld1Tm it9ld1tm3 = null;
            while (it9ld1tm2 != null) {
                it9ld1Tm it9ld1tm4 = it9ld1tm2.whjgU;
                if (it9ld1tm2.f6rOkeW != null) {
                    it9ld1tm3 = it9ld1tm2;
                } else if (it9ld1tm3 != null) {
                    it9ld1tm3.whjgU = it9ld1tm4;
                    if (it9ld1tm3.f6rOkeW == null) {
                        break;
                    }
                } else if (!wZgCypW.wDcZsq(this, it9ld1tm2, it9ld1tm4)) {
                    break;
                }
                it9ld1tm2 = it9ld1tm4;
            }
            return;
        }
    }
}
