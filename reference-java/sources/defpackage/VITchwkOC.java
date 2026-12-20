package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class VITchwkOC extends DataModel_zPXxhLAj {
    public static final Parcelable.Creator<VITchwkOC> CREATOR = new DataModel_JgjKTSK(1);
    public boolean QVd7WzeM;

    public VITchwkOC(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.QVd7WzeM = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" isIconified=");
        return x81uH1X.K9OlLG(sb, this.QVd7WzeM, "}");
    }

    @Override // defpackage.DataModel_zPXxhLAj, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.QVd7WzeM));
    }
}
