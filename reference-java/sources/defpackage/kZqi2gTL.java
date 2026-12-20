package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class kZqi2gTL implements chSjDiT {
    public IBinder ADIKda;

    public final boolean ZcicS(n3M2wu n3m2wu, Uri uri, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(chSjDiT.l844Z);
            obtain.writeStrongInterface(n3m2wu);
            EffectDef_r20.ETXmI(obtain, uri);
            EffectDef_r20.ETXmI(obtain, bundle);
            this.ADIKda.transact(11, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.ADIKda;
    }

    public final boolean ofb4fG() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(chSjDiT.l844Z);
            obtain.writeLong(0L);
            this.ADIKda.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean oi1me3gJ(n3M2wu n3m2wu, Uri uri) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(chSjDiT.l844Z);
            obtain.writeStrongInterface(n3m2wu);
            EffectDef_r20.ETXmI(obtain, uri);
            this.ADIKda.transact(7, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final int rinpGNjq6(n3M2wu n3m2wu, String str, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(chSjDiT.l844Z);
            obtain.writeStrongInterface(n3m2wu);
            obtain.writeString(str);
            EffectDef_r20.ETXmI(obtain, bundle);
            this.ADIKda.transact(8, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public final boolean vnhhF08tq(n3M2wu n3m2wu) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(chSjDiT.l844Z);
            obtain.writeStrongInterface(n3m2wu);
            this.ADIKda.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
