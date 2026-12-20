package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class DataModel_WzlDGD5 implements Parcelable {
    public static final Parcelable.Creator<DataModel_WzlDGD5> CREATOR = new DataModel_YDlohaoX(1);
    public final int ADIKda;

    public DataModel_WzlDGD5(int i) {
        this.ADIKda = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DataModel_WzlDGD5) && this.ADIKda == ((DataModel_WzlDGD5) obj).ADIKda;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ADIKda);
    }

    public final String toString() {
        return v9PYFr2V.LyrUgTu(new StringBuilder("DefaultLazyKey(index="), this.ADIKda, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.ADIKda);
    }
}
