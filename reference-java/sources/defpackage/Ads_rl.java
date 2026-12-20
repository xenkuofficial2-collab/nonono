package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: classes2.dex */
public final class Ads_rl extends GHzvEz1v implements mm {
    public final ql ubMtR(Pb4JcqXq pb4JcqXq, Ads_nj njVar) {
        ql plVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pb4JcqXq);
        o8.l844Z(ZcicS, njVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 1);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            plVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            plVar = queryLocalInterface instanceof ql ? (ql) queryLocalInterface : new Ads_pl(readStrongBinder);
        }
        ofb4fG.recycle();
        return plVar;
    }
}
