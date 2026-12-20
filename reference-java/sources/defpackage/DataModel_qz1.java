package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class DataModel_qz1 implements Parcelable {
    public static final Parcelable.Creator<DataModel_qz1> CREATOR = new DataModel_bu1(8);
    public final UUID AAWjF6fH;
    public int ADIKda;
    public final String ETXmI;
    public final String QVd7WzeM;
    public final byte[] yzolvGg;

    public DataModel_qz1(Parcel parcel) {
        this.AAWjF6fH = new UUID(parcel.readLong(), parcel.readLong());
        this.QVd7WzeM = parcel.readString();
        String readString = parcel.readString();
        String str = to0.f6rOkeW;
        this.ETXmI = readString;
        this.yzolvGg = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DataModel_qz1)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        DataModel_qz1 qz1Var = (DataModel_qz1) obj;
        return Objects.equals(this.QVd7WzeM, qz1Var.QVd7WzeM) && Objects.equals(this.ETXmI, qz1Var.ETXmI) && Objects.equals(this.AAWjF6fH, qz1Var.AAWjF6fH) && Arrays.equals(this.yzolvGg, qz1Var.yzolvGg);
    }

    public final int hashCode() {
        int i = this.ADIKda;
        if (i != 0) {
            return i;
        }
        int hashCode = this.AAWjF6fH.hashCode() * 31;
        String str = this.QVd7WzeM;
        int hashCode2 = Arrays.hashCode(this.yzolvGg) + cJndfciT.ETXmI((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.ETXmI);
        this.ADIKda = hashCode2;
        return hashCode2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        UUID uuid = this.AAWjF6fH;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.QVd7WzeM);
        parcel.writeString(this.ETXmI);
        parcel.writeByteArray(this.yzolvGg);
    }

    public DataModel_qz1(UUID uuid, String str, byte[] bArr) {
        uuid.getClass();
        this.AAWjF6fH = uuid;
        this.QVd7WzeM = null;
        this.ETXmI = n.pCMOplmOO(str);
        this.yzolvGg = bArr;
    }
}
