package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

/* loaded from: classes2.dex */
public final class zGdh6 extends Model3D_ts1 {
    @Override // defpackage.Model3D_ts1
    public final Signature[] K9OlLG(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
