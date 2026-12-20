package defpackage;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* loaded from: classes.dex */
public abstract class K7AczM5 {
    public static final qjhlQy0 f6rOkeW;

    static {
        String str;
        int i = Xjz9ZC.f6rOkeW;
        Object obj = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        try {
            Iterator it = PXGrCl.NypfFTf(PXGrCl.nxY6Wnl(Arrays.asList(new dn1CUU()).iterator())).iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    ((dn1CUU) obj).getClass();
                    do {
                        ((dn1CUU) it.next()).getClass();
                    } while (it.hasNext());
                }
            }
            if (((dn1CUU) obj) == null) {
                Analytics_xd5R7wH.UgSSdblux("Module with the Main dispatcher Net_is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                f6rOkeW = new qjhlQy0(yFvHXUuxz.f6rOkeW(mainLooper));
            } else {
                Analytics_xd5R7wH.UgSSdblux("The main looper Net_is not available");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
