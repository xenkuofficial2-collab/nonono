package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class mu0 {
    public final ou0 f6rOkeW;
    public final boolean whjgU = true;

    public mu0(ou0 ou0Var) {
        this.f6rOkeW = ou0Var;
    }

    public static mu0 f6rOkeW(Context context, String str) {
        ou0 nu0Var;
        try {
            try {
                try {
                    IBinder whjgU = Ads_KmKHK.ezDzCv6(context, Ads_KmKHK.whjgU).whjgU("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (whjgU == null) {
                        nu0Var = null;
                    } else {
                        IInterface queryLocalInterface = whjgU.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        nu0Var = queryLocalInterface instanceof ou0 ? (ou0) queryLocalInterface : new nu0(whjgU, "com.google.android.gms.gass.internal.clearcut.IGassClearcut", 4);
                    }
                    nu0Var.GzHHoVv(new Pb4JcqXq(context), str);
                    return new mu0(nu0Var);
                } catch (Exception e) {
                    throw new xt0(e);
                }
            } catch (RemoteException | NullPointerException | SecurityException | xt0 unused) {
                return new mu0(new pu0());
            }
        } catch (Exception e2) {
            throw new xt0(e2);
        }
    }
}
