package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class Ads_kg extends n8 implements yf {
    public final /* synthetic */ Net_M1A8Hm7 ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_kg(Net_M1A8Hm7 m1A8Hm7) {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
        this.ADIKda = m1A8Hm7;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        sf rfVar;
        if (i != 1) {
            return false;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            rfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
            rfVar = queryLocalInterface instanceof sf ? (sf) queryLocalInterface : new Ads_rf(readStrongBinder);
        }
        String readString = parcel.readString();
        o8.UgSSdblux(parcel);
        PnSrZ3uQZ(rfVar, readString);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.yf
    public final void PnSrZ3uQZ(sf sfVar, String str) {
        UI_uv0 uv0Var;
        Net_M1A8Hm7 m1A8Hm7 = this.ADIKda;
        if (((Ads_v90) m1A8Hm7.QVd7WzeM) == null) {
            return;
        }
        synchronized (m1A8Hm7) {
            uv0Var = (UI_uv0) m1A8Hm7.ETXmI;
            if (uv0Var == null) {
                uv0Var = new UI_uv0(sfVar);
                m1A8Hm7.ETXmI = uv0Var;
            }
        }
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) ((Ads_v90) m1A8Hm7.QVd7WzeM).AAWjF6fH;
        sfPYoFu.getClass();
        try {
            ((uj) sfPYoFu.AAWjF6fH).pyd8GKq((sf) uv0Var.AAWjF6fH, str);
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }
}
