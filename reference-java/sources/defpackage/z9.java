package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class z9 extends vxl0oNhg {
    public static final Parcelable.Creator<z9> CREATOR = new DataModel_YDlohaoX(23);
    public final boolean AAWjF6fH;
    public ParcelFileDescriptor ADIKda;
    public final long ETXmI;
    public final boolean QVd7WzeM;
    public final boolean yzolvGg;

    public z9(ParcelFileDescriptor parcelFileDescriptor, boolean Ads_z, boolean z2, long j, boolean z3) {
        this.ADIKda = parcelFileDescriptor;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
        this.ETXmI = j;
        this.yzolvGg = z3;
    }

    public final synchronized boolean ezDzCv6() {
        return this.QVd7WzeM;
    }

    public final synchronized boolean f6rOkeW() {
        return this.ADIKda != null;
    }

    public final synchronized boolean ul9uLJUM() {
        return this.yzolvGg;
    }

    public final synchronized ParcelFileDescriptor.AutoCloseInputStream whjgU() {
        if (this.ADIKda == null) {
            return null;
        }
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this.ADIKda);
        this.ADIKda = null;
        return autoCloseInputStream;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ParcelFileDescriptor parcelFileDescriptor;
        boolean Ads_z;
        long j;
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        synchronized (this) {
            parcelFileDescriptor = this.ADIKda;
        }
        PoseTrack_fr1.rGxYDgGQl(parcel, 2, parcelFileDescriptor, i);
        synchronized (this) {
            Ads_z = this.AAWjF6fH;
        }
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(Ads_z ? 1 : 0);
        boolean ezDzCv6 = ezDzCv6();
        PoseTrack_fr1.wDcZsq(parcel, 4, 4);
        parcel.writeInt(ezDzCv6 ? 1 : 0);
        synchronized (this) {
            j = this.ETXmI;
        }
        PoseTrack_fr1.wDcZsq(parcel, 5, 8);
        parcel.writeLong(j);
        boolean ul9uLJUM = ul9uLJUM();
        PoseTrack_fr1.wDcZsq(parcel, 6, 4);
        parcel.writeInt(ul9uLJUM ? 1 : 0);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
