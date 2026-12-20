package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class iz extends oJAT1m {
    public kHWqQYCGQ AAWjF6fH;
    public final int QVd7WzeM;

    public iz(kHWqQYCGQ khwqqycgq, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 3);
        this.AAWjF6fH = khwqqycgq;
        this.QVd7WzeM = i;
    }

    @Override // defpackage.oJAT1m
    public final boolean ofb4fG(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) wl.f6rOkeW(parcel, Bundle.CREATOR);
            wl.ezDzCv6(parcel);
            GLRender_Nah0nt.rGxYDgGQl(this.AAWjF6fH, "onPostInitComplete can be called only once per call to getRemoteService");
            kHWqQYCGQ khwqqycgq = this.AAWjF6fH;
            int i2 = this.QVd7WzeM;
            khwqqycgq.getClass();
            rj0 rj0Var = new rj0(khwqqycgq, readInt, readStrongBinder, bundle);
            q4 q4Var = khwqqycgq.UgSSdblux;
            q4Var.sendMessage(q4Var.obtainMessage(1, i2, -1, rj0Var));
            this.AAWjF6fH = null;
        } else if (i == 2) {
            parcel.readInt();
            wl.ezDzCv6(parcel);
            new Exception();
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            ps1 ps1Var = (ps1) wl.f6rOkeW(parcel, ps1.CREATOR);
            wl.ezDzCv6(parcel);
            kHWqQYCGQ khwqqycgq2 = this.AAWjF6fH;
            GLRender_Nah0nt.rGxYDgGQl(khwqqycgq2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            GLRender_Nah0nt.rj2oTU(ps1Var);
            khwqqycgq2.v1apS = ps1Var;
            if (khwqqycgq2 instanceof mz) {
                Dfvufy dfvufy = ps1Var.ETXmI;
                UI_UCRH6ME AAWjF6fH = UI_UCRH6ME.AAWjF6fH();
                HD8eqgbgE hD8eqgbgE = dfvufy == null ? null : dfvufy.ADIKda;
                synchronized (AAWjF6fH) {
                    if (hD8eqgbgE == null) {
                        hD8eqgbgE = UI_UCRH6ME.ETXmI;
                    } else {
                        HD8eqgbgE hD8eqgbgE2 = (HD8eqgbgE) AAWjF6fH.AAWjF6fH;
                        if (hD8eqgbgE2 != null) {
                            if (hD8eqgbgE2.ADIKda < hD8eqgbgE.ADIKda) {
                            }
                        }
                    }
                    AAWjF6fH.AAWjF6fH = hD8eqgbgE;
                }
            }
            Bundle bundle2 = ps1Var.ADIKda;
            GLRender_Nah0nt.rGxYDgGQl(this.AAWjF6fH, "onPostInitComplete can be called only once per call to getRemoteService");
            kHWqQYCGQ khwqqycgq3 = this.AAWjF6fH;
            int i3 = this.QVd7WzeM;
            khwqqycgq3.getClass();
            rj0 rj0Var2 = new rj0(khwqqycgq3, readInt2, readStrongBinder2, bundle2);
            q4 q4Var2 = khwqqycgq3.UgSSdblux;
            q4Var2.sendMessage(q4Var2.obtainMessage(1, i3, -1, rj0Var2));
            this.AAWjF6fH = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
