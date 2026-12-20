package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class g02 implements Comparator, Parcelable {
    public static final Parcelable.Creator<g02> CREATOR = new DataModel_bu1(5);
    public int AAWjF6fH;
    public final DataModel_qz1[] ADIKda;
    public final int ETXmI;
    public final String QVd7WzeM;

    public g02(Parcel parcel) {
        this.QVd7WzeM = parcel.readString();
        DataModel_qz1[] qz1VarArr = (DataModel_qz1[]) parcel.createTypedArray(DataModel_qz1.CREATOR);
        String str = to0.f6rOkeW;
        this.ADIKda = qz1VarArr;
        this.ETXmI = qz1VarArr.length;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        DataModel_qz1 qz1Var = (DataModel_qz1) obj2;
        UUID uuid = mt0.f6rOkeW;
        UUID uuid2 = ((DataModel_qz1) obj).AAWjF6fH;
        return uuid.equals(uuid2) ? !uuid.equals(qz1Var.AAWjF6fH) ? 1 : 0 : uuid2.compareTo(qz1Var.AAWjF6fH);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g02.class == obj.getClass()) {
            g02 g02Var = (g02) obj;
            if (Objects.equals(this.QVd7WzeM, g02Var.QVd7WzeM) && Arrays.equals(this.ADIKda, g02Var.ADIKda)) {
                return true;
            }
        }
        return false;
    }

    public final g02 f6rOkeW(String str) {
        return Objects.equals(this.QVd7WzeM, str) ? this : new g02(str, false, this.ADIKda);
    }

    public final int hashCode() {
        int i = this.AAWjF6fH;
        if (i != 0) {
            return i;
        }
        String str = this.QVd7WzeM;
        int hashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.ADIKda);
        this.AAWjF6fH = hashCode;
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.QVd7WzeM);
        parcel.writeTypedArray(this.ADIKda, 0);
    }

    public g02(String str, boolean Ads_z, DataModel_qz1... qz1VarArr) {
        this.QVd7WzeM = str;
        qz1VarArr = Ads_z ? (DataModel_qz1[]) qz1VarArr.clone() : qz1VarArr;
        this.ADIKda = qz1VarArr;
        this.ETXmI = qz1VarArr.length;
        Arrays.sort(qz1VarArr, this);
    }
}
