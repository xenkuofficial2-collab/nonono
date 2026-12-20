package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class lz implements lj0, IInterface {
    public final IBinder ADIKda;

    public lz(IBinder iBinder) {
        this.ADIKda = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.ADIKda;
    }

    public final Parcel vnhhF08tq(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.ADIKda.transact(i, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }
}
