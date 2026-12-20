package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class DataModel_s9gho implements Parcelable {
    public static final Parcelable.Creator<DataModel_s9gho> CREATOR = new DataModel_YDlohaoX(0);
    public final Intent AAWjF6fH;
    public final int ADIKda;

    public DataModel_s9gho(Parcel parcel) {
        this.ADIKda = parcel.readInt();
        this.AAWjF6fH = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i = this.ADIKda;
        sb.append(i != -1 ? i != 0 ? String.valueOf(i) : "RESULT_CANCELED" : "RESULT_OK");
        sb.append(", data=");
        sb.append(this.AAWjF6fH);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.ADIKda);
        Intent intent = this.AAWjF6fH;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }

    public DataModel_s9gho(Intent intent, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = intent;
    }
}
