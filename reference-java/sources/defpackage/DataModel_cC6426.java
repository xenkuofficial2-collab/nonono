package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class DataModel_cC6426 extends DjU2dy5 implements Parcelable, gyFMVY, de0C1i, bcOBOeMNL {
    public static final Parcelable.Creator<DataModel_cC6426> CREATOR = new DataModel_YDlohaoX(7);
    public mMEvkaT AAWjF6fH;

    public DataModel_cC6426(long j) {
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        mMEvkaT mmevkat = new mMEvkaT(QVd7WzeM.HFMOOd6dn(), j);
        if (!(QVd7WzeM instanceof gAiD2uB)) {
            mmevkat.whjgU = new mMEvkaT(1L, j);
        }
        this.AAWjF6fH = mmevkat;
    }

    public final void ADIKda(long j) {
        pXEiAqk QVd7WzeM;
        mMEvkaT mmevkat = (mMEvkaT) PoseTrack_ZdhyOTyW9.ADIKda(this.AAWjF6fH);
        if (mmevkat.ezDzCv6 != j) {
            mMEvkaT mmevkat2 = this.AAWjF6fH;
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                ((mMEvkaT) PoseTrack_ZdhyOTyW9.wZgCypW(mmevkat2, this, QVd7WzeM, mmevkat)).ezDzCv6 = j;
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        }
    }

    public final long HFMOOd6dn() {
        return ((mMEvkaT) PoseTrack_ZdhyOTyW9.rGxYDgGQl(this.AAWjF6fH, this)).ezDzCv6;
    }

    @Override // defpackage.SyU8I
    public final ImoO6 UgSSdblux(ImoO6 imoO6, ImoO6 imoO62, ImoO6 imoO63) {
        if (((mMEvkaT) imoO62).ezDzCv6 == ((mMEvkaT) imoO63).ezDzCv6) {
            return imoO62;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.de0C1i
    public final Object getValue() {
        return Long.valueOf(HFMOOd6dn());
    }

    @Override // defpackage.SyU8I
    public final ImoO6 l844Z() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.SyU8I
    public final void pCMOplmOO(ImoO6 imoO6) {
        imoO6.getClass();
        this.AAWjF6fH = (mMEvkaT) imoO6;
    }

    @Override // defpackage.bcOBOeMNL
    public final void setValue(Object obj) {
        ADIKda(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((mMEvkaT) PoseTrack_ZdhyOTyW9.ADIKda(this.AAWjF6fH)).ezDzCv6 + ")@" + hashCode();
    }

    @Override // defpackage.gyFMVY
    public final MQJI7Wx whjgU() {
        return Graphics_yhKfRoIU.nccOKIk2y;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(HFMOOd6dn());
    }
}
