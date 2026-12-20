package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class DataModel_zPJgK8Awj implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int f6rOkeW;

    public /* synthetic */ DataModel_zPJgK8Awj(int i) {
        this.f6rOkeW = i;
    }

    public static DataModel_V5wTnZ f6rOkeW(Parcel parcel, ClassLoader classLoader) {
        MQJI7Wx mQJI7Wx;
        if (classLoader == null) {
            classLoader = DataModel_zPJgK8Awj.class.getClassLoader();
        }
        Object readValue = parcel.readValue(classLoader);
        int readInt = parcel.readInt();
        if (readInt == 0) {
            mQJI7Wx = DepthMeshTextureRenderer.lfEweIeJ;
        } else if (readInt == 1) {
            mQJI7Wx = Graphics_yhKfRoIU.nccOKIk2y;
        } else {
            if (readInt != 2) {
                Analytics_xd5R7wH.UgSSdblux(lwH0w.ADIKda(readInt, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            mQJI7Wx = Timeline_t78RT.rj2oTU;
        }
        return new DataModel_V5wTnZ(readValue, mQJI7Wx);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f6rOkeW) {
            case 0:
                return f6rOkeW(parcel, null);
            default:
                if (parcel.readParcelable(null) == null) {
                    return DataModel_zPXxhLAj.AAWjF6fH;
                }
                Analytics_xd5R7wH.UgSSdblux("superState must be null");
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f6rOkeW) {
            case 0:
                return new DataModel_V5wTnZ[i];
            default:
                return new DataModel_zPXxhLAj[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f6rOkeW) {
            case 0:
                return f6rOkeW(parcel, classLoader);
            default:
                if (parcel.readParcelable(classLoader) == null) {
                    return DataModel_zPXxhLAj.AAWjF6fH;
                }
                Analytics_xd5R7wH.UgSSdblux("superState must be null");
                return null;
        }
    }
}
