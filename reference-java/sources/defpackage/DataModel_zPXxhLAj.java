package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class DataModel_zPXxhLAj implements Parcelable {
    public static final V1u4irID AAWjF6fH = new V1u4irID();
    public static final Parcelable.Creator<DataModel_zPXxhLAj> CREATOR = new DataModel_zPJgK8Awj(1);
    public final Parcelable ADIKda;

    public DataModel_zPXxhLAj(Parcelable parcelable) {
        if (parcelable != null) {
            this.ADIKda = parcelable == AAWjF6fH ? null : parcelable;
        } else {
            Analytics_hLre3N.wZgCypW("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.ADIKda, i);
    }

    public DataModel_zPXxhLAj() {
        this.ADIKda = null;
    }

    public DataModel_zPXxhLAj(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.ADIKda = readParcelable == null ? AAWjF6fH : readParcelable;
    }
}
