package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class DataModel_V5wTnZ extends DjU2dy5 implements Parcelable, gyFMVY {
    public static final Parcelable.Creator<DataModel_V5wTnZ> CREATOR = new DataModel_zPJgK8Awj(0);
    public final MQJI7Wx AAWjF6fH;
    public gcUwYo QVd7WzeM;

    public DataModel_V5wTnZ(Object obj, MQJI7Wx mQJI7Wx) {
        this.AAWjF6fH = mQJI7Wx;
        pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
        gcUwYo gcuwyo = new gcUwYo(QVd7WzeM.HFMOOd6dn(), obj);
        if (!(QVd7WzeM instanceof gAiD2uB)) {
            gcuwyo.whjgU = new gcUwYo(1L, obj);
        }
        this.QVd7WzeM = gcuwyo;
    }

    @Override // defpackage.SyU8I
    public final ImoO6 UgSSdblux(ImoO6 imoO6, ImoO6 imoO62, ImoO6 imoO63) {
        if (this.AAWjF6fH.UgSSdblux(((gcUwYo) imoO62).ezDzCv6, ((gcUwYo) imoO63).ezDzCv6)) {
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
        return ((gcUwYo) PoseTrack_ZdhyOTyW9.rGxYDgGQl(this.QVd7WzeM, this)).ezDzCv6;
    }

    @Override // defpackage.SyU8I
    public final ImoO6 l844Z() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.SyU8I
    public final void pCMOplmOO(ImoO6 imoO6) {
        imoO6.getClass();
        this.QVd7WzeM = (gcUwYo) imoO6;
    }

    @Override // defpackage.bcOBOeMNL
    public final void setValue(Object obj) {
        pXEiAqk QVd7WzeM;
        gcUwYo gcuwyo = (gcUwYo) PoseTrack_ZdhyOTyW9.ADIKda(this.QVd7WzeM);
        if (this.AAWjF6fH.UgSSdblux(gcuwyo.ezDzCv6, obj)) {
            return;
        }
        gcUwYo gcuwyo2 = this.QVd7WzeM;
        synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
            QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
            ((gcUwYo) PoseTrack_ZdhyOTyW9.wZgCypW(gcuwyo2, this, QVd7WzeM, gcuwyo)).ezDzCv6 = obj;
        }
        PoseTrack_ZdhyOTyW9.LyrUgTu(QVd7WzeM, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((gcUwYo) PoseTrack_ZdhyOTyW9.ADIKda(this.QVd7WzeM)).ezDzCv6 + ")@" + hashCode();
    }

    @Override // defpackage.gyFMVY
    public final MQJI7Wx whjgU() {
        return this.AAWjF6fH;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        DepthMeshTextureRenderer mxOrvpb7 = DepthMeshTextureRenderer.lfEweIeJ;
        MQJI7Wx mQJI7Wx = this.AAWjF6fH;
        if (EffectDef_kpF3wsvz.efpUr(mQJI7Wx, mxOrvpb7)) {
            i2 = 0;
        } else if (EffectDef_kpF3wsvz.efpUr(mQJI7Wx, Graphics_yhKfRoIU.nccOKIk2y)) {
            i2 = 1;
        } else {
            if (!EffectDef_kpF3wsvz.efpUr(mQJI7Wx, Timeline_t78RT.rj2oTU)) {
                Analytics_xd5R7wH.UgSSdblux("Only known types Ads_of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
