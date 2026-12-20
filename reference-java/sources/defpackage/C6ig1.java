package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;

/* loaded from: classes2.dex */
public final class C6ig1 {
    public static final C6ig1 f6rOkeW = new C6ig1();
    public static final g6 whjgU;

    static {
        Slu6Pq35 slu6Pq35 = new Slu6Pq35();
        slu6Pq35.f6rOkeW(FSbaYjBC.class, DLwtHCS.f6rOkeW);
        slu6Pq35.f6rOkeW(Analytics_dI5k8dv.class, Analytics_SgM6KiC.f6rOkeW);
        slu6Pq35.f6rOkeW(uPplZR.class, CNJyOZZ.f6rOkeW);
        slu6Pq35.f6rOkeW(hCgRkHszV.class, ZqUfvsF.f6rOkeW);
        slu6Pq35.f6rOkeW(wQM2Kl6.class, w5cl6Yk3I.f6rOkeW);
        slu6Pq35.f6rOkeW(xhH7UL1.class, yIy3nAY.f6rOkeW);
        slu6Pq35.ul9uLJUM = true;
        whjgU = new g6(9, slu6Pq35);
    }

    public static hCgRkHszV f6rOkeW(Analytics_xAHeaZ xaheaz) {
        String valueOf;
        long longVersionCode;
        xaheaz.f6rOkeW();
        Context context = xaheaz.f6rOkeW;
        context.getClass();
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfo.getLongVersionCode();
            valueOf = String.valueOf(longVersionCode);
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        String str = valueOf;
        xaheaz.f6rOkeW();
        String str2 = xaheaz.ezDzCv6.whjgU;
        str2.getClass();
        Build.MODEL.getClass();
        Build.VERSION.RELEASE.getClass();
        packageName.getClass();
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = str;
        }
        Build.MANUFACTURER.getClass();
        xaheaz.f6rOkeW();
        xhH7UL1 BeCsUfuE = Timeline_an1.BeCsUfuE(context);
        xaheaz.f6rOkeW();
        return new hCgRkHszV(str2, new wQM2Kl6(packageName, str3, str, BeCsUfuE, Timeline_an1.wDcZsq(context)));
    }
}
