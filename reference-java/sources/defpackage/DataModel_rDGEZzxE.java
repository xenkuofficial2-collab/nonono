package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class DataModel_rDGEZzxE extends DjU2dy5 implements Parcelable, gyFMVY, de0C1i, bcOBOeMNL {
    public static final Parcelable.Creator<DataModel_rDGEZzxE> CREATOR = new DataModel_YDlohaoX(6);
    public RJfYwdQA AAWjF6fH;

    public DataModel_rDGEZzxE(int i) {
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        RJfYwdQA rJfYwdQA = new RJfYwdQA(QVd7WzeM.HFMOOd6dn(), i);
        if (!(QVd7WzeM instanceof gAiD2uB)) {
            rJfYwdQA.whjgU = new RJfYwdQA(1L, i);
        }
        this.AAWjF6fH = rJfYwdQA;
    }

    public final void ADIKda(int i) {
        pXEiAqk QVd7WzeM;
        RJfYwdQA rJfYwdQA = (RJfYwdQA) PoseTrack_ZdhyOTyW9.ADIKda(this.AAWjF6fH);
        if (rJfYwdQA.ezDzCv6 != i) {
            RJfYwdQA rJfYwdQA2 = this.AAWjF6fH;
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                ((RJfYwdQA) PoseTrack_ZdhyOTyW9.wZgCypW(rJfYwdQA2, this, QVd7WzeM, rJfYwdQA)).ezDzCv6 = i;
            }
            PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
        }
    }

    public final int HFMOOd6dn() {
        return ((RJfYwdQA) PoseTrack_ZdhyOTyW9.rGxYDgGQl(this.AAWjF6fH, this)).ezDzCv6;
    }

    @Override // defpackage.SyU8I
    public final ImoO6 UgSSdblux(ImoO6 imoO6, ImoO6 imoO62, ImoO6 imoO63) {
        if (((RJfYwdQA) imoO62).ezDzCv6 == ((RJfYwdQA) imoO63).ezDzCv6) {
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
        return Integer.valueOf(HFMOOd6dn());
    }

    @Override // defpackage.SyU8I
    public final ImoO6 l844Z() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.SyU8I
    public final void pCMOplmOO(ImoO6 imoO6) {
        imoO6.getClass();
        this.AAWjF6fH = (RJfYwdQA) imoO6;
    }

    @Override // defpackage.bcOBOeMNL
    public final void setValue(Object obj) {
        ADIKda(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((RJfYwdQA) PoseTrack_ZdhyOTyW9.ADIKda(this.AAWjF6fH)).ezDzCv6 + ")@" + hashCode();
    }

    @Override // defpackage.gyFMVY
    public final MQJI7Wx whjgU() {
        return Graphics_yhKfRoIU.nccOKIk2y;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(HFMOOd6dn());
    }
}
