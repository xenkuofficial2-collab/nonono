package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public abstract class fx implements i30 {
    public static final boolean LyrUgTu;
    public static final EffectDef_kkE67MZZm wZgCypW;
    public volatile nw AAWjF6fH;
    public volatile Object ADIKda;
    public volatile cx QVd7WzeM;
    public static final Object ETXmI = new Object();
    public static final JUo6Fsb yzolvGg = new JUo6Fsb(2, s40.class);

    static {
        boolean Ads_z;
        EffectDef_kkE67MZZm axVar;
        Throwable th;
        Throwable th2;
        try {
            Ads_z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            Ads_z = false;
        }
        LyrUgTu = Ads_z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                axVar = new bx();
            } catch (Error | Exception e) {
                try {
                    axVar = new zw();
                } catch (Error | Exception e2) {
                    th3 = e2;
                    axVar = new ax();
                }
                th = th3;
                th2 = e;
            }
        } else {
            try {
                axVar = new zw();
            } catch (NoClassDefFoundError unused2) {
                axVar = new ax();
            }
        }
        th = null;
        th2 = null;
        wZgCypW = axVar;
        if (th != null) {
            JUo6Fsb jUo6Fsb = yzolvGg;
            Logger whjgU = jUo6Fsb.whjgU();
            Level level = Level.SEVERE;
            whjgU.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper Net_is broken!", th2);
            jUo6Fsb.whjgU().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper Net_is broken!", th);
        }
    }

    public final void f6rOkeW(cx cxVar) {
        cxVar.f6rOkeW = null;
        while (true) {
            cx cxVar2 = this.QVd7WzeM;
            if (cxVar2 != cx.ezDzCv6) {
                cx cxVar3 = null;
                while (cxVar2 != null) {
                    cx cxVar4 = cxVar2.whjgU;
                    if (cxVar2.f6rOkeW != null) {
                        cxVar3 = cxVar2;
                    } else if (cxVar3 != null) {
                        cxVar3.whjgU = cxVar4;
                        if (cxVar3.f6rOkeW == null) {
                            break;
                        }
                    } else if (!wZgCypW.HyZdy(this, cxVar2, cxVar4)) {
                        break;
                    }
                    cxVar2 = cxVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable whjgU();
}
