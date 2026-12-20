package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: classes.dex */
public final class Ads_c70 extends GHzvEz1v {
    public final o60 ubMtR(Pb4JcqXq pb4JcqXq, Ads_nj njVar) {
        o60 p50Var;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pb4JcqXq);
        o8.l844Z(ZcicS, njVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 1);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            p50Var = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            p50Var = queryLocalInterface instanceof o60 ? (o60) queryLocalInterface : new Ads_p50(readStrongBinder);
        }
        ofb4fG.recycle();
        return p50Var;
    }
}
