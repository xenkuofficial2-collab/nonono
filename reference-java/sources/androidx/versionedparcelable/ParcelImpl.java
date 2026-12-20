package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.YDlohaoX;
import defpackage.fDOicnaZ;
import defpackage.wMyfQ;

/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new YDlohaoX(4);
    public final fDOicnaZ ADIKda;

    public ParcelImpl(Parcel parcel) {
        this.ADIKda = new wMyfQ(parcel).HFMOOd6dn();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new wMyfQ(parcel).ADIKda(this.ADIKda);
    }
}
