package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import java.Ads_io.IOException;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class Ads_Pa5mfgl5 {
    public final long HFMOOd6dn;
    public final Context UgSSdblux;
    public boolean ezDzCv6;
    public yenJKQ f6rOkeW;
    public x4 l844Z;
    public final Object ul9uLJUM = new Object();
    public lj0 whjgU;

    public Ads_Pa5mfgl5(Context context, long j, boolean Ads_z) {
        Context applicationContext;
        GLRender_Nah0nt.rj2oTU(context);
        if (Ads_z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.UgSSdblux = context;
        this.ezDzCv6 = false;
        this.HFMOOd6dn = j;
    }

    public static oRTbmo1 f6rOkeW(Context context) {
        Ads_Pa5mfgl5 pa5mfgl5 = new Ads_Pa5mfgl5(context, -1L, true);
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            pa5mfgl5.ul9uLJUM(false);
            oRTbmo1 UgSSdblux = pa5mfgl5.UgSSdblux();
            l844Z(UgSSdblux, SystemClock.elapsedRealtime() - elapsedRealtime, null);
            return UgSSdblux;
        } finally {
        }
    }

    public static void l844Z(oRTbmo1 ortbmo1, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap hashMap = new HashMap();
            hashMap.put("app_context", "1");
            if (ortbmo1 != null) {
                hashMap.put("limit_ad_tracking", true != ortbmo1.whjgU ? "0" : "1");
                String str = ortbmo1.f6rOkeW;
                if (str != null) {
                    hashMap.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                hashMap.put("error", th.getClass().getName());
            }
            hashMap.put("tag", "AdvertisingIdClient");
            hashMap.put("time_spent", Long.toString(j));
            new Net_zvSaa2(hashMap).start();
        }
    }

    public static boolean whjgU(Context context) {
        boolean Ads_z;
        Ads_Pa5mfgl5 pa5mfgl5 = new Ads_Pa5mfgl5(context, -1L, false);
        try {
            pa5mfgl5.ul9uLJUM(false);
            GLRender_Nah0nt.qLct9R1Ik("Calling this from your main thread can lead to deadlock");
            synchronized (pa5mfgl5) {
                try {
                    if (!pa5mfgl5.ezDzCv6) {
                        synchronized (pa5mfgl5.ul9uLJUM) {
                            x4 x4Var = pa5mfgl5.l844Z;
                            if (x4Var == null || !x4Var.ETXmI) {
                                throw new IOException("AdvertisingIdClient Net_is not connected.");
                            }
                        }
                        try {
                            pa5mfgl5.ul9uLJUM(false);
                            if (!pa5mfgl5.ezDzCv6) {
                                throw new IOException("AdvertisingIdClient cannot reconnect.");
                            }
                        } catch (Exception e) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                        }
                    }
                    GLRender_Nah0nt.rj2oTU(pa5mfgl5.f6rOkeW);
                    GLRender_Nah0nt.rj2oTU(pa5mfgl5.whjgU);
                    try {
                        lz lzVar = (lz) pa5mfgl5.whjgU;
                        lzVar.getClass();
                        Parcel obtain = Parcel.obtain();
                        obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                        Parcel vnhhF08tq = lzVar.vnhhF08tq(obtain, 6);
                        int i = ul.f6rOkeW;
                        Ads_z = vnhhF08tq.readInt() != 0;
                        vnhhF08tq.recycle();
                    } catch (RemoteException unused) {
                        throw new IOException("Remote exception");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            pa5mfgl5.HFMOOd6dn();
            return Ads_z;
        } finally {
            pa5mfgl5.ezDzCv6();
        }
    }

    public final void HFMOOd6dn() {
        synchronized (this.ul9uLJUM) {
            x4 x4Var = this.l844Z;
            if (x4Var != null) {
                x4Var.QVd7WzeM.countDown();
                try {
                    this.l844Z.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.HFMOOd6dn;
            if (j > 0) {
                this.l844Z = new x4(this, j);
            }
        }
    }

    public final oRTbmo1 UgSSdblux() {
        oRTbmo1 ortbmo1;
        GLRender_Nah0nt.qLct9R1Ik("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.ezDzCv6) {
                    synchronized (this.ul9uLJUM) {
                        x4 x4Var = this.l844Z;
                        if (x4Var == null || !x4Var.ETXmI) {
                            throw new IOException("AdvertisingIdClient Net_is not connected.");
                        }
                    }
                    try {
                        ul9uLJUM(false);
                        if (!this.ezDzCv6) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                    }
                }
                GLRender_Nah0nt.rj2oTU(this.f6rOkeW);
                GLRender_Nah0nt.rj2oTU(this.whjgU);
                try {
                    lz lzVar = (lz) this.whjgU;
                    lzVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    Parcel vnhhF08tq = lzVar.vnhhF08tq(obtain, 1);
                    String readString = vnhhF08tq.readString();
                    vnhhF08tq.recycle();
                    lz lzVar2 = (lz) this.whjgU;
                    lzVar2.getClass();
                    Parcel obtain2 = Parcel.obtain();
                    obtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i = ul.f6rOkeW;
                    obtain2.writeInt(1);
                    Parcel vnhhF08tq2 = lzVar2.vnhhF08tq(obtain2, 2);
                    boolean Ads_z = vnhhF08tq2.readInt() != 0;
                    vnhhF08tq2.recycle();
                    ortbmo1 = new oRTbmo1(readString, Ads_z);
                } catch (RemoteException unused) {
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        HFMOOd6dn();
        return ortbmo1;
    }

    public final void ezDzCv6() {
        GLRender_Nah0nt.qLct9R1Ik("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.UgSSdblux == null || this.f6rOkeW == null) {
                    return;
                }
                try {
                    if (this.ezDzCv6) {
                        UI_ld9AgrP2i.ADIKda().wZgCypW(this.UgSSdblux, this.f6rOkeW);
                    }
                } catch (Throwable unused) {
                }
                this.ezDzCv6 = false;
                this.whjgU = null;
                this.f6rOkeW = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void finalize() {
        ezDzCv6();
        super.finalize();
    }

    public final void ul9uLJUM(boolean Ads_z) {
        GLRender_Nah0nt.qLct9R1Ik("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.ezDzCv6) {
                    ezDzCv6();
                }
                Context context = this.UgSSdblux;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int ezDzCv6 = eOtbc5OOe.whjgU.ezDzCv6(context, 12451000);
                    if (ezDzCv6 != 0 && ezDzCv6 != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    yenJKQ yenjkq = new yenJKQ();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!UI_ld9AgrP2i.ADIKda().v1apS(context, context.getClass().getName(), intent, yenjkq, 1, null)) {
                            throw new IOException("Connection failure");
                        }
                        this.f6rOkeW = yenjkq;
                        try {
                            IBinder f6rOkeW = yenjkq.f6rOkeW();
                            int i = l90.ADIKda;
                            IInterface queryLocalInterface = f6rOkeW.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.whjgU = queryLocalInterface instanceof lj0 ? (lj0) queryLocalInterface : new lz(f6rOkeW);
                            this.ezDzCv6 = true;
                            if (Ads_z) {
                                HFMOOd6dn();
                            }
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } finally {
                        IOException iOException = new IOException(th);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new IklB8t();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
