package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class Billing_avKq4M extends GHzvEz1v implements lrnaTp {
    public final Bundle Ia2SOCR(int i, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel VyNX2 = VyNX2();
        VyNX2.writeInt(i);
        VyNX2.writeString(str);
        VyNX2.writeString(str2);
        int i2 = r1.f6rOkeW;
        VyNX2.writeInt(1);
        bundle.writeToParcel(VyNX2, 0);
        VyNX2.writeInt(1);
        bundle2.writeToParcel(VyNX2, 0);
        Parcel i7GiwZz = i7GiwZz(VyNX2, 901);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) r1.f6rOkeW(i7GiwZz);
        i7GiwZz.recycle();
        return bundle3;
    }

    public final int LJVHr(int i, String str, String str2, Bundle bundle) {
        Parcel VyNX2 = VyNX2();
        VyNX2.writeInt(i);
        VyNX2.writeString(str);
        VyNX2.writeString(str2);
        int i2 = r1.f6rOkeW;
        VyNX2.writeInt(1);
        bundle.writeToParcel(VyNX2, 0);
        Parcel i7GiwZz = i7GiwZz(VyNX2, 10);
        int readInt = i7GiwZz.readInt();
        i7GiwZz.recycle();
        return readInt;
    }

    public final Bundle Q6NpCu(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel VyNX2 = VyNX2();
        VyNX2.writeInt(i);
        VyNX2.writeString(str);
        VyNX2.writeString(str2);
        VyNX2.writeString(str3);
        VyNX2.writeString(null);
        int i2 = r1.f6rOkeW;
        VyNX2.writeInt(1);
        bundle.writeToParcel(VyNX2, 0);
        Parcel i7GiwZz = i7GiwZz(VyNX2, 8);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) r1.f6rOkeW(i7GiwZz);
        i7GiwZz.recycle();
        return bundle2;
    }

    public final Bundle czBZ9f(String str, Bundle bundle, String str2) {
        Parcel VyNX2 = VyNX2();
        VyNX2.writeInt(9);
        VyNX2.writeString(str);
        VyNX2.writeString(str2);
        int i = r1.f6rOkeW;
        VyNX2.writeInt(1);
        bundle.writeToParcel(VyNX2, 0);
        Parcel i7GiwZz = i7GiwZz(VyNX2, 902);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) r1.f6rOkeW(i7GiwZz);
        i7GiwZz.recycle();
        return bundle2;
    }

    public final void kwUGX(String str, Bundle bundle, zp zpVar) {
        Parcel VyNX2 = VyNX2();
        VyNX2.writeInt(25);
        VyNX2.writeString(str);
        int i = r1.f6rOkeW;
        VyNX2.writeInt(1);
        bundle.writeToParcel(VyNX2, 0);
        VyNX2.writeStrongBinder(zpVar);
        try {
            this.AAWjF6fH.transact(2101, VyNX2, null, 1);
        } finally {
            VyNX2.recycle();
        }
    }

    public final Bundle nEZWLFa(String str, String str2) {
        Parcel VyNX2 = VyNX2();
        VyNX2.writeInt(3);
        VyNX2.writeString(str);
        VyNX2.writeString("subs");
        VyNX2.writeString(str2);
        Parcel i7GiwZz = i7GiwZz(VyNX2, 4);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) r1.f6rOkeW(i7GiwZz);
        i7GiwZz.recycle();
        return bundle;
    }

    public final Bundle njk9p(int i, String str, String str2, Bundle bundle) {
        Parcel VyNX2 = VyNX2();
        VyNX2.writeInt(i);
        VyNX2.writeString(str);
        VyNX2.writeString("subs");
        VyNX2.writeString(str2);
        int i2 = r1.f6rOkeW;
        VyNX2.writeInt(1);
        bundle.writeToParcel(VyNX2, 0);
        Parcel i7GiwZz = i7GiwZz(VyNX2, 11);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) r1.f6rOkeW(i7GiwZz);
        i7GiwZz.recycle();
        return bundle2;
    }

    public final Bundle owLafKR(String str, String str2, String str3) {
        Parcel VyNX2 = VyNX2();
        VyNX2.writeInt(3);
        VyNX2.writeString(str);
        VyNX2.writeString(str2);
        VyNX2.writeString(str3);
        VyNX2.writeString(null);
        Parcel i7GiwZz = i7GiwZz(VyNX2, 3);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) r1.f6rOkeW(i7GiwZz);
        i7GiwZz.recycle();
        return bundle;
    }

    public final int ubMtR(int i, String str, String str2) {
        Parcel VyNX2 = VyNX2();
        VyNX2.writeInt(i);
        VyNX2.writeString(str);
        VyNX2.writeString(str2);
        Parcel i7GiwZz = i7GiwZz(VyNX2, 1);
        int readInt = i7GiwZz.readInt();
        i7GiwZz.recycle();
        return readInt;
    }
}
