package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: classes2.dex */
public final class Ads_yi extends GHzvEz1v {
    public Ads_yi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManagerCreator", 4);
    }

    public final IBinder ubMtR(Pb4JcqXq pb4JcqXq, c12 c12Var, String str, pj pjVar, int i) {
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pb4JcqXq);
        o8.ezDzCv6(ZcicS, c12Var);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        ZcicS.writeInt(i);
        Parcel ofb4fG = ofb4fG(ZcicS, 2);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        ofb4fG.recycle();
        return readStrongBinder;
    }
}
