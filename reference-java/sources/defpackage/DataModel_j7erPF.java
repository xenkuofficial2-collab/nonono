package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class DataModel_j7erPF extends DjU2dy5 implements Parcelable, gyFMVY, de0C1i, bcOBOeMNL {
    public static final Parcelable.Creator<DataModel_j7erPF> CREATOR = new DataModel_YDlohaoX(5);
    public ONujdR1M AAWjF6fH;

    public DataModel_j7erPF(float f) {
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        ONujdR1M oNujdR1M = new ONujdR1M(QVd7WzeM.HFMOOd6dn(), f);
        if (!(QVd7WzeM instanceof gAiD2uB)) {
            oNujdR1M.whjgU = new ONujdR1M(1L, f);
        }
        this.AAWjF6fH = oNujdR1M;
    }

    public final void ADIKda(float f) {
        pXEiAqk QVd7WzeM;
        ONujdR1M oNujdR1M = (ONujdR1M) PoseTrack_ZdhyOTyW9.ADIKda(this.AAWjF6fH);
        if (oNujdR1M.ezDzCv6 == f) {
            return;
        }
        ONujdR1M oNujdR1M2 = this.AAWjF6fH;
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
            ((ONujdR1M) PoseTrack_ZdhyOTyW9.wZgCypW(oNujdR1M2, this, QVd7WzeM, oNujdR1M)).ezDzCv6 = f;
        }
        PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
    }

    public final float HFMOOd6dn() {
        return ((ONujdR1M) PoseTrack_ZdhyOTyW9.rGxYDgGQl(this.AAWjF6fH, this)).ezDzCv6;
    }

    @Override // defpackage.SyU8I
    public final ImoO6 UgSSdblux(ImoO6 imoO6, ImoO6 imoO62, ImoO6 imoO63) {
        if (((ONujdR1M) imoO62).ezDzCv6 == ((ONujdR1M) imoO63).ezDzCv6) {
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
        return Float.valueOf(HFMOOd6dn());
    }

    @Override // defpackage.SyU8I
    public final ImoO6 l844Z() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.SyU8I
    public final void pCMOplmOO(ImoO6 imoO6) {
        imoO6.getClass();
        this.AAWjF6fH = (ONujdR1M) imoO6;
    }

    @Override // defpackage.bcOBOeMNL
    public final void setValue(Object obj) {
        ADIKda(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((ONujdR1M) PoseTrack_ZdhyOTyW9.ADIKda(this.AAWjF6fH)).ezDzCv6 + ")@" + hashCode();
    }

    @Override // defpackage.gyFMVY
    public final MQJI7Wx whjgU() {
        return Graphics_yhKfRoIU.nccOKIk2y;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(HFMOOd6dn());
    }
}
