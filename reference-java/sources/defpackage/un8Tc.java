package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* loaded from: classes.dex */
public final class un8Tc extends V3ZED {
    public final Integer YjE2wtb2;
    public final t1 efpUr;
    public final boolean nccOKIk2y;
    public final Bundle wG8XtF;

    public un8Tc(Context context, Looper looper, t1 t1Var, Bundle bundle, wYr1dHXGM wyr1dhxgm, nnNc7duRq nnnc7durq) {
        super(context, looper, 44, t1Var, wyr1dhxgm, nnnc7durq);
        this.nccOKIk2y = true;
        this.efpUr = t1Var;
        this.wG8XtF = bundle;
        this.YjE2wtb2 = (Integer) t1Var.LyrUgTu;
    }

    @Override // defpackage.kHWqQYCGQ
    public final IInterface LyrUgTu(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof R4De8tRC ? (R4De8tRC) queryLocalInterface : new R4De8tRC(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // defpackage.kHWqQYCGQ
    public final String O6GpiiET() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // defpackage.kHWqQYCGQ, defpackage.l79ozV
    public final boolean QVd7WzeM() {
        return this.nccOKIk2y;
    }

    @Override // defpackage.kHWqQYCGQ, defpackage.l79ozV
    public final int pCMOplmOO() {
        return 12451000;
    }

    @Override // defpackage.kHWqQYCGQ
    public final Bundle qLct9R1Ik() {
        t1 t1Var = this.efpUr;
        boolean equals = this.ezDzCv6.getPackageName().equals((String) t1Var.QVd7WzeM);
        Bundle bundle = this.wG8XtF;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) t1Var.QVd7WzeM);
        }
        return bundle;
    }

    @Override // defpackage.kHWqQYCGQ
    public final String v1apS() {
        return "com.google.android.gms.signin.service.START";
    }
}
