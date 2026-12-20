package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class DataModel_dJDuY7 implements Parcelable {
    public static final Parcelable.Creator<DataModel_dJDuY7> CREATOR = new DataModel_YDlohaoX(2);
    public final Intent AAWjF6fH;
    public final IntentSender ADIKda;
    public final int ETXmI;
    public final int QVd7WzeM;

    public DataModel_dJDuY7(IntentSender intentSender, Intent intent, int i, int i2) {
        intentSender.getClass();
        this.ADIKda = intentSender;
        this.AAWjF6fH = intent;
        this.QVd7WzeM = i;
        this.ETXmI = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.ADIKda, i);
        parcel.writeParcelable(this.AAWjF6fH, i);
        parcel.writeInt(this.QVd7WzeM);
        parcel.writeInt(this.ETXmI);
    }
}
