package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class GHzvEz1v implements IInterface {
    public final IBinder AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final String QVd7WzeM;

    public /* synthetic */ GHzvEz1v(IBinder iBinder, String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = iBinder;
        this.QVd7WzeM = str;
    }

    public void MknLd6D(Parcel parcel, int i) {
        try {
            this.AAWjF6fH.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public Parcel VyNX2() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.QVd7WzeM);
        return obtain;
    }

    public void WAs82OgJ(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            this.AAWjF6fH.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public Parcel ZcicS() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.QVd7WzeM);
        return obtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i = this.ADIKda;
        return this.AAWjF6fH;
    }

    public Parcel i7GiwZz(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.AAWjF6fH.transact(i, parcel, obtain, 0);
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

    public Parcel ofb4fG(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.AAWjF6fH.transact(i, parcel, obtain, 0);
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

    public void oi1me3gJ(Parcel parcel, int i) {
        try {
            this.AAWjF6fH.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    public Parcel rinpGNjq6() {
        int i = this.ADIKda;
        String str = this.QVd7WzeM;
        switch (i) {
            case 1:
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(str);
                return obtain;
            default:
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(str);
                return obtain2;
        }
    }

    public Parcel vnhhF08tq(Parcel parcel, int i) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.AAWjF6fH.transact(i, parcel, obtain, 0);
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
