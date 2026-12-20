package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class z76AP {
    public boolean HFMOOd6dn;
    public boolean UgSSdblux;
    public wDQQLPb ezDzCv6;
    public final Runnable f6rOkeW;
    public OnBackInvokedDispatcher l844Z;
    public final OnBackInvokedCallback ul9uLJUM;
    public final JAvXTOIr7 whjgU = new JAvXTOIr7();

    public z76AP(Runnable runnable) {
        OnBackInvokedCallback f6rOkeW;
        this.f6rOkeW = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                int i2 = 0;
                int i3 = 1;
                f6rOkeW = FymcuV.f6rOkeW.f6rOkeW(new FUeLGtWk(this, i2), new FUeLGtWk(this, i3), new yb2j2(this, i2), new yb2j2(this, i3));
            } else {
                f6rOkeW = Uc4hKcnF.f6rOkeW.f6rOkeW(new yb2j2(this, 2));
            }
            this.ul9uLJUM = f6rOkeW;
        }
    }

    public final void ezDzCv6(boolean Ads_z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.l844Z;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.ul9uLJUM) == null) {
            return;
        }
        Uc4hKcnF uc4hKcnF = Uc4hKcnF.f6rOkeW;
        if (Ads_z && !this.UgSSdblux) {
            uc4hKcnF.whjgU(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.UgSSdblux = true;
        } else {
            if (Ads_z || !this.UgSSdblux) {
                return;
            }
            uc4hKcnF.ezDzCv6(onBackInvokedDispatcher, onBackInvokedCallback);
            this.UgSSdblux = false;
        }
    }

    public final void f6rOkeW(fQrfCTWK fqrfctwk, wDQQLPb wdqqlpb) {
        fqrfctwk.getClass();
        wdqqlpb.getClass();
        jS1gP9Y HFMOOd6dn = fqrfctwk.HFMOOd6dn();
        if (HFMOOd6dn.ul9uLJUM == mKzeS6D9.ADIKda) {
            return;
        }
        wdqqlpb.whjgU.add(new gcitJQ(this, HFMOOd6dn, wdqqlpb));
        ul9uLJUM();
        wdqqlpb.ezDzCv6 = new UI_PxYfQ(0, this, z76AP.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0, 15);
    }

    public final void ul9uLJUM() {
        boolean Ads_z = this.HFMOOd6dn;
        boolean z2 = false;
        JAvXTOIr7 jAvXTOIr7 = this.whjgU;
        if (jAvXTOIr7 == null || !jAvXTOIr7.isEmpty()) {
            Iterator it = jAvXTOIr7.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((wDQQLPb) it.next()).f6rOkeW) {
                    z2 = true;
                    break;
                }
            }
        }
        this.HFMOOd6dn = z2;
        if (z2 == Ads_z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        ezDzCv6(z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void whjgU() {
        wDQQLPb wdqqlpb;
        wDQQLPb wdqqlpb2 = this.ezDzCv6;
        if (wdqqlpb2 == null) {
            JAvXTOIr7 jAvXTOIr7 = this.whjgU;
            ListIterator listIterator = jAvXTOIr7.listIterator(jAvXTOIr7.l844Z());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    wdqqlpb = 0;
                    break;
                } else {
                    wdqqlpb = listIterator.previous();
                    if (((wDQQLPb) wdqqlpb).f6rOkeW) {
                        break;
                    }
                }
            }
            wdqqlpb2 = wdqqlpb;
        }
        this.ezDzCv6 = null;
        if (wdqqlpb2 != null) {
            wdqqlpb2.whjgU();
        } else {
            this.f6rOkeW.run();
        }
    }
}
