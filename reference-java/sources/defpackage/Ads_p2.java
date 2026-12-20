package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public abstract class Ads_p2 {
    public static final cu f6rOkeW;

    static {
        cu cuVar = null;
        try {
            Object newInstance = t1.class.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi").getDeclaredConstructor(null).newInstance(null);
            if (newInstance instanceof IBinder) {
                IBinder iBinder = (IBinder) newInstance;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IClientApi");
                cuVar = queryLocalInterface instanceof cu ? (cu) queryLocalInterface : new Ads_ct(iBinder, "com.google.android.gms.ads.internal.client.IClientApi", 4);
            } else {
                s90.HFMOOd6dn("ClientApi class Net_is not an instance Ads_of IBinder.");
            }
        } catch (Exception unused) {
            s90.HFMOOd6dn("Failed to instantiate ClientApi class.");
        }
        f6rOkeW = cuVar;
    }

    public abstract Object ezDzCv6(cu cuVar);

    public abstract Object f6rOkeW();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(Context context, boolean Ads_z) {
        boolean z2;
        boolean z3;
        Object obj;
        Object obj2;
        if (!Ads_z) {
            pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
            if (eOtbc5OOe.whjgU.ezDzCv6(context, 12451000) != 0) {
                s90.ezDzCv6("Google Play Services Net_is not available.");
                Ads_z = true;
            }
        }
        boolean Ads_z4 = false;
        boolean z5 = !(Ads_KmKHK.f6rOkeW(context) <= Ads_KmKHK.ul9uLJUM(context, false));
        PoseTrack_tc.f6rOkeW(context);
        if (((Boolean) wd.f6rOkeW.udFZ2CUi()).booleanValue()) {
            z2 = false;
        } else {
            z2 = Ads_z | z5;
            if (!((Boolean) wd.whjgU.udFZ2CUi()).booleanValue()) {
                z3 = false;
                cu cuVar = f6rOkeW;
                Object obj3 = null;
                if (z2) {
                    try {
                        obj = whjgU();
                    } catch (RemoteException unused) {
                        s90.AAWjF6fH(5);
                        obj = null;
                    }
                    if (obj == null) {
                        int intValue = ((Long) ne.f6rOkeW.udFZ2CUi()).intValue();
                        Ads_k3 k3Var = Ads_k3.HFMOOd6dn;
                        if (k3Var.l844Z.nextInt(intValue) == 0) {
                            Bundle bundle = new Bundle();
                            bundle.putString("action", "dynamite_load");
                            bundle.putInt("is_missing", 1);
                            pj0 pj0Var2 = k3Var.f6rOkeW;
                            String str = k3Var.ul9uLJUM.ADIKda;
                            pj0Var2.getClass();
                            pj0.f6rOkeW(context, str, bundle, new v01(pj0Var2, context, Ads_z4, 21));
                        }
                    }
                    if (obj == null) {
                        if (cuVar != null) {
                            try {
                                obj3 = ezDzCv6(cuVar);
                            } catch (RemoteException unused2) {
                                s90.AAWjF6fH(5);
                            }
                        } else {
                            s90.HFMOOd6dn("ClientApi class cannot be loaded.");
                        }
                        obj2 = obj3;
                    } else {
                        obj2 = obj;
                    }
                } else {
                    if (cuVar != null) {
                        try {
                            obj2 = ezDzCv6(cuVar);
                        } catch (RemoteException unused3) {
                            s90.AAWjF6fH(5);
                        }
                        if (obj2 == null && !z3) {
                            try {
                                obj3 = whjgU();
                            } catch (RemoteException unused4) {
                                s90.AAWjF6fH(5);
                            }
                            obj2 = obj3;
                        }
                    } else {
                        s90.HFMOOd6dn("ClientApi class cannot be loaded.");
                    }
                    obj2 = null;
                    if (obj2 == null) {
                        obj3 = whjgU();
                        obj2 = obj3;
                    }
                }
                return obj2 != null ? f6rOkeW() : obj2;
            }
            z2 = true;
        }
        z3 = z2;
        cu cuVar2 = f6rOkeW;
        Object obj32 = null;
        if (z2) {
        }
        if (obj2 != null) {
        }
    }

    public abstract Object whjgU();
}
