package defpackage;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class n3M2wu extends Binder implements JuxX7X {
    public final /* synthetic */ IE4Vw AAWjF6fH;
    public final Handler ADIKda;

    public n3M2wu(IE4Vw iE4Vw) {
        this.AAWjF6fH = iE4Vw;
        attachInterface(this, JuxX7X.ul9uLJUM);
        this.ADIKda = new Handler(Looper.getMainLooper());
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        String str = JuxX7X.ul9uLJUM;
        int i3 = 1;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        int i4 = 3;
        boolean Ads_z = false;
        Handler handler = this.ADIKda;
        IE4Vw iE4Vw = this.AAWjF6fH;
        switch (i) {
            case 2:
                int readInt = parcel.readInt();
                Bundle bundle = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new UI_ddjPYwV(this, readInt, bundle, i4));
                    return true;
                }
                return true;
            case 3:
                String readString = parcel.readString();
                Bundle bundle2 = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new IitBoPJ(this, readString, bundle2, 0));
                    return true;
                }
                return true;
            case 4:
                Bundle bundle3 = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new Ads_z71(this, bundle3, Ads_z, i3));
                }
                parcel2.writeNoException();
                return true;
            case 5:
                String readString2 = parcel.readString();
                Bundle bundle4 = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new IitBoPJ(this, readString2, bundle4, 1));
                }
                parcel2.writeNoException();
                return true;
            case 6:
                int readInt2 = parcel.readInt();
                Uri uri = (Uri) EffectDef_uz.ezDzCv6(parcel, Uri.CREATOR);
                boolean z2 = parcel.readInt() != 0;
                Bundle bundle5 = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new dDPK9toO(this, readInt2, uri, z2, bundle5));
                    return true;
                }
                return true;
            case 7:
                Bundle whjgU = iE4Vw == null ? null : iE4Vw.whjgU(parcel.readString(), (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                if (whjgU == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                whjgU.writeToParcel(parcel2, 1);
                return true;
            case 8:
                int readInt3 = parcel.readInt();
                int readInt4 = parcel.readInt();
                Bundle bundle6 = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new WorkMgr_FedBq(this, readInt3, readInt4, bundle6));
                    return true;
                }
                return true;
            case 9:
                Bundle bundle7 = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new D3l8iD(this, bundle7, 1));
                    return true;
                }
                return true;
            case 10:
                int readInt5 = parcel.readInt();
                int readInt6 = parcel.readInt();
                int readInt7 = parcel.readInt();
                int readInt8 = parcel.readInt();
                int readInt9 = parcel.readInt();
                Bundle bundle8 = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new D3l8iD(this, readInt5, readInt6, readInt7, readInt8, readInt9, bundle8));
                    return true;
                }
                return true;
            case 11:
                Bundle bundle9 = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new D3l8iD(this, bundle9, 3));
                    return true;
                }
                return true;
            case 12:
                Bundle bundle10 = (Bundle) EffectDef_uz.ezDzCv6(parcel, Bundle.CREATOR);
                if (iE4Vw != null) {
                    handler.post(new D3l8iD(this, bundle10, 0));
                    return true;
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
