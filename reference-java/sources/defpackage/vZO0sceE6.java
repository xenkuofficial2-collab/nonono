package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class vZO0sceE6 implements X7RnyGYl5, IInterface {
    public final String AAWjF6fH;
    public final IBinder ADIKda;

    public vZO0sceE6(IBinder iBinder, String str) {
        this.ADIKda = iBinder;
        this.AAWjF6fH = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.ADIKda;
    }

    public final void rinpGNjq6(Parcel parcel, int i) {
        try {
            this.ADIKda.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public final Parcel vnhhF08tq() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.AAWjF6fH);
        return obtain;
    }
}
