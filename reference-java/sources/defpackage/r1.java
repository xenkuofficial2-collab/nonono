package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public abstract class r1 {
    public static final /* synthetic */ int f6rOkeW = 0;

    static {
        r1.class.getClassLoader();
    }

    public static Parcelable f6rOkeW(Parcel parcel) {
        Parcelable.Creator creator = Bundle.CREATOR;
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
