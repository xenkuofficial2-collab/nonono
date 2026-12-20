package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class DataModel_JgjKTSK implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int f6rOkeW;

    public static DataModel_ku1nCC8J f6rOkeW(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = DataModel_JgjKTSK.class.getClassLoader();
        }
        int readInt = parcel.readInt();
        if (readInt == 0) {
            return new DataModel_ku1nCC8J();
        }
        eO5ub549 yzolvGg = E7FbU.AAWjF6fH.yzolvGg();
        for (int i = 0; i < readInt; i++) {
            yzolvGg.add(parcel.readValue(classLoader));
        }
        return new DataModel_ku1nCC8J(yzolvGg.pCMOplmOO());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f6rOkeW) {
            case 0:
                return f6rOkeW(parcel, null);
            default:
                return new VITchwkOC(parcel, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f6rOkeW) {
            case 0:
                return new DataModel_ku1nCC8J[i];
            default:
                return new VITchwkOC[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f6rOkeW) {
            case 0:
                return f6rOkeW(parcel, classLoader);
            default:
                return new VITchwkOC(parcel, classLoader);
        }
    }
}
