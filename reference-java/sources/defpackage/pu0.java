package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public final class pu0 extends n8 implements ou0 {
    public pu0() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // defpackage.ou0
    public final void GzHHoVv(Pb4JcqXq pb4JcqXq, String str) {
    }

    @Override // defpackage.ou0
    public final void ISKYepzJ(byte[] bArr) {
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                parcel.readString();
                o8.UgSSdblux(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                o8.UgSSdblux(parcel);
                break;
            case 5:
                parcel.createByteArray();
                o8.UgSSdblux(parcel);
                break;
            case 6:
                parcel.readInt();
                o8.UgSSdblux(parcel);
                break;
            case 7:
                parcel.readInt();
                o8.UgSSdblux(parcel);
                break;
            case 8:
                Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                o8.UgSSdblux(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.ou0
    public final void Je7HgT(int i) {
    }

    @Override // defpackage.ou0
    public final void YjE2wtb2(int i) {
    }

    @Override // defpackage.ou0
    public final void vMWSEP5G() {
    }

    @Override // defpackage.ou0
    public final void whjgU() {
    }
}
