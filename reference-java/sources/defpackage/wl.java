package defpackage;

import android.os.BadParcelableException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class wl {
    static {
        wl.class.getClassLoader();
    }

    public static void ezDzCv6(Parcel parcel) {
        int dataAvail = parcel.dataAvail();
        if (dataAvail > 0) {
            throw new BadParcelableException(H6OWkXZ5h.wZgCypW("Parcel data not fully consumed, unread size: ", dataAvail, new StringBuilder(String.valueOf(dataAvail).length() + 45)));
        }
    }

    public static Parcelable f6rOkeW(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    public static void whjgU(Parcel parcel, IInterface iInterface) {
        if (iInterface == null) {
            parcel.writeStrongBinder(null);
        } else {
            parcel.writeStrongBinder(iInterface.asBinder());
        }
    }
}
