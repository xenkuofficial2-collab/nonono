package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.Ads_io.File;
import java.Ads_io.IOException;

/* loaded from: classes.dex */
public abstract class n4dzo {
    public static final rdU0H f6rOkeW = new rdU0H();
    public static final Object whjgU = new Object();
    public static PoseTrack_SidGeT8 ezDzCv6 = null;

    /* JADX WARN: Can't wrap try/catch for region: R(17:33|34|35|(2:75|76)(1:37)|38|(9:45|(1:49)|(1:56)|57|(2:65|66)|61|62|63|64)|(1:72)(1:(1:74))|(1:49)|(3:51|54|56)|57|(1:59)|65|66|61|62|63|64) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c5, code lost:
    
        r5 = 327680;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void ezDzCv6(Context context, boolean Ads_z) {
        boolean z2;
        BH2W1ik0 f6rOkeW2;
        BH2W1ik0 bH2W1ik0;
        int i;
        if (Ads_z || ezDzCv6 == null) {
            synchronized (whjgU) {
                if (!Ads_z) {
                    if (ezDzCv6 != null) {
                        return;
                    }
                }
                int i2 = 0;
                try {
                    AssetFileDescriptor openFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        z2 = openFd.getLength() > 0;
                        openFd.close();
                    } finally {
                    }
                } catch (IOException unused) {
                    z2 = false;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 28 && i3 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    boolean z3 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean Ads_z4 = file2.exists() && length2 > 0;
                    try {
                        long f6rOkeW3 = f6rOkeW(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                f6rOkeW2 = BH2W1ik0.f6rOkeW(file3);
                            } catch (IOException unused2) {
                                whjgU();
                                return;
                            }
                        } else {
                            f6rOkeW2 = null;
                        }
                        if (f6rOkeW2 != null && f6rOkeW2.ezDzCv6 == f6rOkeW3 && (i = f6rOkeW2.whjgU) != 2) {
                            i2 = i;
                            if (Ads_z && Ads_z4 && i2 != 1) {
                                i2 = 2;
                            }
                            if (f6rOkeW2 != null && f6rOkeW2.whjgU == 2 && i2 == 1 && length < f6rOkeW2.ul9uLJUM) {
                                i2 = 3;
                            }
                            bH2W1ik0 = new BH2W1ik0(1, i2, f6rOkeW3, length2);
                            if (f6rOkeW2 != null || !f6rOkeW2.equals(bH2W1ik0)) {
                                bH2W1ik0.whjgU(file3);
                            }
                            whjgU();
                            return;
                        }
                        if (z3) {
                            i2 = 1;
                        } else if (Ads_z4) {
                            i2 = 2;
                        }
                        if (Ads_z) {
                            i2 = 2;
                        }
                        if (f6rOkeW2 != null) {
                            i2 = 3;
                        }
                        bH2W1ik0 = new BH2W1ik0(1, i2, f6rOkeW3, length2);
                        if (f6rOkeW2 != null) {
                        }
                        bH2W1ik0.whjgU(file3);
                        whjgU();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        whjgU();
                        return;
                    }
                }
                whjgU();
            }
        }
    }

    public static long f6rOkeW(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? Ads_xZmG3.f6rOkeW(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static PoseTrack_SidGeT8 whjgU() {
        PoseTrack_SidGeT8 sidGeT8 = new PoseTrack_SidGeT8(5);
        ezDzCv6 = sidGeT8;
        f6rOkeW.QVd7WzeM(sidGeT8);
        return ezDzCv6;
    }
}
