package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class DataModel_swFn9C7my implements Parcelable {
    public static final Parcelable.Creator<DataModel_swFn9C7my> CREATOR = new DataModel_bu1(2);
    public final String AAWjF6fH;
    public final String ADIKda;
    public final Bundle ETXmI;
    public final IBinder QVd7WzeM;

    public /* synthetic */ DataModel_swFn9C7my(Parcel parcel) {
        String readString = parcel.readString();
        Objects.requireNonNull(readString);
        this.ADIKda = readString;
        String readString2 = parcel.readString();
        Objects.requireNonNull(readString2);
        this.AAWjF6fH = readString2;
        if (parcel.readByte() != 0) {
            this.QVd7WzeM = parcel.readStrongBinder();
        } else {
            this.QVd7WzeM = null;
        }
        Bundle readBundle = parcel.readBundle(DataModel_swFn9C7my.class.getClassLoader());
        this.ETXmI = readBundle == null ? Bundle.EMPTY : readBundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.ADIKda);
        parcel.writeString(this.AAWjF6fH);
        IBinder iBinder = this.QVd7WzeM;
        if (iBinder != null) {
            parcel.writeByte((byte) 1);
            parcel.writeStrongBinder(iBinder);
        } else {
            parcel.writeByte((byte) 0);
        }
        parcel.writeBundle(this.ETXmI);
    }

    public DataModel_swFn9C7my(String str, String str2, IBinder iBinder) {
        this.ADIKda = str;
        Objects.requireNonNull(str2, "url cannot be null");
        this.AAWjF6fH = str2;
        this.QVd7WzeM = iBinder;
        this.ETXmI = Bundle.EMPTY;
    }
}
