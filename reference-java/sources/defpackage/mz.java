package defpackage;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes2.dex */
public final class mz extends V3ZED {
    @Override // defpackage.kHWqQYCGQ
    public final boolean LjzdkTaiR() {
        return true;
    }

    @Override // defpackage.kHWqQYCGQ
    public final /* synthetic */ IInterface LyrUgTu(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.appset.internal.IAppSetService");
        return queryLocalInterface instanceof et0 ? (et0) queryLocalInterface : new et0(iBinder);
    }

    @Override // defpackage.kHWqQYCGQ
    public final String O6GpiiET() {
        return "com.google.android.gms.appset.internal.IAppSetService";
    }

    @Override // defpackage.kHWqQYCGQ
    public final MLInfer_WIy18LJq[] VqSO4Lt() {
        return EffectDef_kpF3wsvz.LjzdkTaiR;
    }

    @Override // defpackage.kHWqQYCGQ, defpackage.l79ozV
    public final int pCMOplmOO() {
        return 212800000;
    }

    @Override // defpackage.kHWqQYCGQ
    public final String v1apS() {
        return "com.google.android.gms.appset.service.START";
    }
}
