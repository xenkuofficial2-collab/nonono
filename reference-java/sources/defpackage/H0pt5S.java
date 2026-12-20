package defpackage;

import android.os.Looper;

/* loaded from: classes.dex */
public final class H0pt5S {
    public static final IEjdB ezDzCv6 = new IEjdB();
    public static final iVRGKVMU ul9uLJUM = new iVRGKVMU();
    public final mmc3gh f6rOkeW = new mmc3gh();
    public final takxJWGp5 whjgU = new takxJWGp5();

    public H0pt5S() {
        f6rOkeW(ul9uLJUM);
    }

    public final void f6rOkeW(EffectDef_kpF3wsvz kpf3wsvz) {
        boolean Ads_z;
        mmc3gh mmc3ghVar = this.f6rOkeW;
        synchronized (mmc3ghVar.f6rOkeW) {
            Ads_z = mmc3ghVar.ul9uLJUM == mmc3gh.ADIKda;
            mmc3ghVar.ul9uLJUM = kpf3wsvz;
        }
        if (Ads_z) {
            UTI8g2KyD efpUr = UTI8g2KyD.efpUr();
            UI_Q0IZm q0IZm = mmc3ghVar.pCMOplmOO;
            itbmQBa0 itbmqba0 = efpUr.ezDzCv6;
            if (itbmqba0.l844Z == null) {
                synchronized (itbmqba0.ezDzCv6) {
                    try {
                        if (itbmqba0.l844Z == null) {
                            itbmqba0.l844Z = itbmQBa0.efpUr(Looper.getMainLooper());
                        }
                    } finally {
                    }
                }
            }
            itbmqba0.l844Z.post(q0IZm);
        }
        if (kpf3wsvz instanceof IEjdB) {
            this.whjgU.AAWjF6fH((IEjdB) kpf3wsvz);
        } else if (kpf3wsvz instanceof TKLeNi) {
            this.whjgU.QVd7WzeM(((TKLeNi) kpf3wsvz).JDp16);
        }
    }
}
