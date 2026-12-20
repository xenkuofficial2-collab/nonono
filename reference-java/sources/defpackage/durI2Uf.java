package defpackage;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public abstract class durI2Uf {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        durI2Uf.class.getClassLoader();
    }

    public static Parcelable f6rOkeW(Parcel parcel) {
        Parcelable.Creator creator = Bundle.CREATOR;
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    public static void whjgU(Parcel parcel) {
        int dataAvail = parcel.dataAvail();
        if (dataAvail > 0) {
            throw new BadParcelableException(lwH0w.pCMOplmOO(dataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}
