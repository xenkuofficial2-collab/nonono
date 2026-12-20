package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: classes2.dex */
public final class Ads_up extends GHzvEz1v implements wp {
    public final tp ubMtR(Pb4JcqXq pb4JcqXq, Ads_nj njVar) {
        tp rpVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pb4JcqXq);
        o8.l844Z(ZcicS, njVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 2);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            rpVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            rpVar = queryLocalInterface instanceof tp ? (tp) queryLocalInterface : new Ads_rp(readStrongBinder);
        }
        ofb4fG.recycle();
        return rpVar;
    }
}
