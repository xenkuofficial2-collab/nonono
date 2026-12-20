package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class hkMafU implements IInterface {
    public final IBinder ADIKda;

    public hkMafU(IBinder iBinder) {
        this.ADIKda = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.ADIKda;
    }

    public final void vnhhF08tq(iz izVar, md9Ie2lUf md9ie2luf) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(izVar);
            obtain.writeInt(1);
            DataModel_bu1.f6rOkeW(md9ie2luf, obtain, 0);
            this.ADIKda.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
