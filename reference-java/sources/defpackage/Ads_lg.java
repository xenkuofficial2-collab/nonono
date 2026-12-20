package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class Ads_lg extends n8 implements ag {
    public final /* synthetic */ Net_M1A8Hm7 ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_lg(Net_M1A8Hm7 m1A8Hm7) {
        super("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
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
        o8.UgSSdblux(parcel);
        ntIBe(rfVar);
        parcel2.writeNoException();
        return true;
    }

    @Override // defpackage.ag
    public final void ntIBe(sf sfVar) {
        UI_uv0 uv0Var;
        String str;
        Net_M1A8Hm7 m1A8Hm7 = this.ADIKda;
        Ads_v90 v90Var = (Ads_v90) m1A8Hm7.AAWjF6fH;
        synchronized (m1A8Hm7) {
            uv0Var = (UI_uv0) m1A8Hm7.ETXmI;
            if (uv0Var == null) {
                uv0Var = new UI_uv0(sfVar);
                m1A8Hm7.ETXmI = uv0Var;
            }
        }
        UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) v90Var.AAWjF6fH;
        sfPYoFu.getClass();
        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        try {
            str = ((sf) uv0Var.AAWjF6fH).HFMOOd6dn();
        } catch (RemoteException unused) {
            s90.l844Z();
            str = null;
        }
        s90.ezDzCv6("Adapter called onAdLoaded with template id ".concat(String.valueOf(str)));
        sfPYoFu.ETXmI = uv0Var;
        try {
            ((uj) sfPYoFu.AAWjF6fH).pCMOplmOO();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }
}
