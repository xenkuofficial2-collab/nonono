package defpackage;

import android.content.Context;
import android.os.Build;

/* loaded from: classes2.dex */
public final class zr0 {
    public static volatile zr0 ul9uLJUM;
    public final Context ezDzCv6;
    public volatile Boolean f6rOkeW;
    public volatile Boolean whjgU;

    public zr0(Context context) {
        this.ezDzCv6 = context;
        whjgU();
    }

    public static zr0 f6rOkeW(Context context) {
        if (ul9uLJUM == null) {
            synchronized (zr0.class) {
                try {
                    if (ul9uLJUM == null) {
                        ul9uLJUM = new zr0(context);
                    }
                } finally {
                }
            }
        }
        return ul9uLJUM;
    }

    public final boolean whjgU() {
        if (this.f6rOkeW != null) {
            return this.f6rOkeW.booleanValue();
        }
        synchronized (this) {
            try {
                if (this.f6rOkeW != null) {
                    return this.f6rOkeW.booleanValue();
                }
                boolean Ads_z = false;
                if (this.ezDzCv6 != null && Build.MANUFACTURER.equalsIgnoreCase("Amazon") && Build.MODEL.toLowerCase().startsWith("aft") && Build.VERSION.SDK_INT <= 30) {
                    Ads_z = true;
                }
                this.f6rOkeW = Boolean.valueOf(Ads_z);
                return Ads_z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
