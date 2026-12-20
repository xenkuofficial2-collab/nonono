package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* loaded from: classes2.dex */
public final class RVXz5Uy extends V3ZED {
    public final sYXXFgbX nccOKIk2y;

    public RVXz5Uy(Context context, Looper looper, t1 t1Var, sYXXFgbX syxxfgbx, sm6AP4URp sm6ap4urp, sm6AP4URp sm6ap4urp2) {
        super(context, looper, 270, t1Var, sm6ap4urp, sm6ap4urp2);
        this.nccOKIk2y = syxxfgbx;
    }

    @Override // defpackage.kHWqQYCGQ
    public final boolean LjzdkTaiR() {
        return true;
    }

    @Override // defpackage.kHWqQYCGQ
    public final IInterface LyrUgTu(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof PUiVIO0 ? (PUiVIO0) queryLocalInterface : new PUiVIO0(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // defpackage.kHWqQYCGQ
    public final String O6GpiiET() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // defpackage.kHWqQYCGQ
    public final MLInfer_WIy18LJq[] VqSO4Lt() {
        return EffectDef_wUzRf.rGxYDgGQl;
    }

    @Override // defpackage.kHWqQYCGQ, defpackage.l79ozV
    public final int pCMOplmOO() {
        return 203400000;
    }

    @Override // defpackage.kHWqQYCGQ
    public final Bundle qLct9R1Ik() {
        this.nccOKIk2y.getClass();
        return new Bundle();
    }

    @Override // defpackage.kHWqQYCGQ
    public final String v1apS() {
        return "com.google.android.gms.common.telemetry.service.START";
    }
}
