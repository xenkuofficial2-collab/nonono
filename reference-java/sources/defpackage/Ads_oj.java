package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_oj extends GHzvEz1v implements pj {
    @Override // defpackage.pj
    public final boolean RB9Whqf(String str) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        Parcel ofb4fG = ofb4fG(ZcicS, 4);
        ClassLoader classLoader = o8.f6rOkeW;
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    @Override // defpackage.pj
    public final boolean efpUr(String str) {
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        Parcel ofb4fG = ofb4fG(ZcicS, 2);
        ClassLoader classLoader = o8.f6rOkeW;
        boolean Ads_z = ofb4fG.readInt() != 0;
        ofb4fG.recycle();
        return Ads_z;
    }

    @Override // defpackage.pj
    public final vk lfEweIeJ(String str) {
        vk ukVar;
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        Parcel ofb4fG = ofb4fG(ZcicS, 3);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        int i = Ads_al.AAWjF6fH;
        if (readStrongBinder == null) {
            ukVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
            ukVar = queryLocalInterface instanceof vk ? (vk) queryLocalInterface : new uk(readStrongBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter", 4);
        }
        ofb4fG.recycle();
        return ukVar;
    }

    @Override // defpackage.pj
    public final rj rj2oTU(String str) {
        rj qjVar;
        Parcel ZcicS = ZcicS();
        ZcicS.writeString(str);
        Parcel ofb4fG = ofb4fG(ZcicS, 1);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            qjVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            qjVar = queryLocalInterface instanceof rj ? (rj) queryLocalInterface : new Ads_qj(readStrongBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter", 4);
        }
        ofb4fG.recycle();
        return qjVar;
    }
}
