package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* loaded from: classes.dex */
public final class Ads_ct extends GHzvEz1v implements cu {
    @Override // defpackage.cu
    public final ly E9Jdjt(PXDHu pXDHu, int i) {
        ly txVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 9);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            txVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            txVar = queryLocalInterface instanceof ly ? (ly) queryLocalInterface : new Ads_tx(readStrongBinder);
        }
        ofb4fG.recycle();
        return txVar;
    }

    @Override // defpackage.cu
    public final tg JYMJURE(PXDHu pXDHu, String str, pj pjVar, int i) {
        tg ufVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 3);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            ufVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            ufVar = queryLocalInterface instanceof tg ? (tg) queryLocalInterface : new Ads_uf(readStrongBinder);
        }
        ofb4fG.recycle();
        return ufVar;
    }

    @Override // defpackage.cu
    public final nf K54fJgGL(PXDHu pXDHu, PXDHu pXDHu2) {
        nf lfVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.l844Z(ZcicS, pXDHu2);
        Parcel ofb4fG = ofb4fG(ZcicS, 5);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        int i = Ads_mf.ADIKda;
        if (readStrongBinder == null) {
            lfVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
            lfVar = queryLocalInterface instanceof nf ? (nf) queryLocalInterface : new Ads_lf(readStrongBinder);
        }
        ofb4fG.recycle();
        return lfVar;
    }

    @Override // defpackage.cu
    public final oq KZQH4xdDe(PXDHu pXDHu, pj pjVar, int i) {
        oq jpVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 18);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            jpVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdPreloader");
            jpVar = queryLocalInterface instanceof oq ? (oq) queryLocalInterface : new Ads_jp(readStrongBinder);
        }
        ofb4fG.recycle();
        return jpVar;
    }

    @Override // defpackage.cu
    public final tp KjEUYn(PXDHu pXDHu, pj pjVar, int i) {
        tp rpVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 14);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        int i2 = UI_sp.ADIKda;
        if (readStrongBinder == null) {
            rpVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            rpVar = queryLocalInterface instanceof tp ? (tp) queryLocalInterface : new Ads_rp(readStrongBinder);
        }
        ofb4fG.recycle();
        return rpVar;
    }

    @Override // defpackage.cu
    public final jo OpqCGLpaz(PXDHu pXDHu, String str, pj pjVar, int i) {
        jo hoVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 12);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        int i2 = Ads_io.ADIKda;
        if (readStrongBinder == null) {
            hoVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            hoVar = queryLocalInterface instanceof jo ? (jo) queryLocalInterface : new Ads_ho(readStrongBinder);
        }
        ofb4fG.recycle();
        return hoVar;
    }

    @Override // defpackage.cu
    public final ql ZvcCxQJ(PXDHu pXDHu, pj pjVar, int i) {
        ql plVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 15);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        int i2 = Graphics_he0.K9OlLG;
        if (readStrongBinder == null) {
            plVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            plVar = queryLocalInterface instanceof ql ? (ql) queryLocalInterface : new Ads_pl(readStrongBinder);
        }
        ofb4fG.recycle();
        return plVar;
    }

    @Override // defpackage.cu
    public final mi hlInMcT9v(PXDHu pXDHu, c12 c12Var, String str, pj pjVar, int i) {
        mi ohVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, c12Var);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 2);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            ohVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            ohVar = queryLocalInterface instanceof mi ? (mi) queryLocalInterface : new Ads_oh(readStrongBinder);
        }
        ofb4fG.recycle();
        return ohVar;
    }

    @Override // defpackage.cu
    public final mi qKXwb9(PXDHu pXDHu, c12 c12Var, String str, pj pjVar, int i) {
        mi ohVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, c12Var);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 13);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            ohVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            ohVar = queryLocalInterface instanceof mi ? (mi) queryLocalInterface : new Ads_oh(readStrongBinder);
        }
        ofb4fG.recycle();
        return ohVar;
    }

    @Override // defpackage.cu
    public final mi u1FG3qB(PXDHu pXDHu, c12 c12Var, String str, pj pjVar, int i) {
        mi ohVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.ezDzCv6(ZcicS, c12Var);
        ZcicS.writeString(str);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 1);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        if (readStrongBinder == null) {
            ohVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            ohVar = queryLocalInterface instanceof mi ? (mi) queryLocalInterface : new Ads_oh(readStrongBinder);
        }
        ofb4fG.recycle();
        return ohVar;
    }

    @Override // defpackage.cu
    public final o60 xiLTFQbO(PXDHu pXDHu, pj pjVar, int i) {
        o60 p50Var;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        o8.l844Z(ZcicS, pjVar);
        ZcicS.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel ofb4fG = ofb4fG(ZcicS, 17);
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

    @Override // defpackage.cu
    public final pm zzf(PXDHu pXDHu) {
        pm nmVar;
        Parcel ZcicS = ZcicS();
        o8.l844Z(ZcicS, pXDHu);
        Parcel ofb4fG = ofb4fG(ZcicS, 8);
        IBinder readStrongBinder = ofb4fG.readStrongBinder();
        int i = Ads_om.ADIKda;
        if (readStrongBinder == null) {
            nmVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
            nmVar = queryLocalInterface instanceof pm ? (pm) queryLocalInterface : new Ads_nm(readStrongBinder);
        }
        ofb4fG.recycle();
        return nmVar;
    }
}
