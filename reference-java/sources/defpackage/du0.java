package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class du0 extends vxl0oNhg {
    public static final Parcelable.Creator<du0> CREATOR = new DataModel_di(27);
    public g4 AAWjF6fH = null;
    public final int ADIKda;
    public byte[] QVd7WzeM;

    public du0(int i, byte[] bArr) {
        this.ADIKda = i;
        this.QVd7WzeM = bArr;
        f6rOkeW();
    }

    public final void f6rOkeW() {
        g4 g4Var = this.AAWjF6fH;
        if (g4Var != null || this.QVd7WzeM == null) {
            if (g4Var == null || this.QVd7WzeM != null) {
                if (g4Var != null && this.QVd7WzeM != null) {
                    Analytics_xd5R7wH.UgSSdblux("Invalid internal representation - full");
                } else if (g4Var == null && this.QVd7WzeM == null) {
                    Analytics_xd5R7wH.UgSSdblux("Invalid internal representation - empty");
                } else {
                    Analytics_xd5R7wH.UgSSdblux("Impossible");
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        byte[] bArr = this.QVd7WzeM;
        if (bArr == null) {
            bArr = this.AAWjF6fH.whjgU();
        }
        PoseTrack_fr1.qLct9R1Ik(parcel, 2, bArr);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
