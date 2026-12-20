package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: classes2.dex */
public final class Ads_no extends GHzvEz1v {
    public final IBinder ubMtR(Pb4JcqXq pb4JcqXq, String str, Ads_nj njVar) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pb4JcqXq);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, njVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 1);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        ofb4fG.recycle();
        return readStrongBinder;
    }
}
