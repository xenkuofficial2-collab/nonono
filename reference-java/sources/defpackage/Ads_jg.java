package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class Ads_jg extends n8 implements tg {
    public Ads_jg() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        ag zfVar;
        m9 m9Var = null;
        gi giVar = null;
        eg egVar = null;
        cg cgVar = null;
        Ads_su suVar = null;
        yf yfVar = null;
        wf wfVar = null;
        tf tfVar = null;
        switch (i) {
            case 1:
                ef whjgU = whjgU();
                parcel2.writeNoException();
                o8.l844Z(parcel2, whjgU);
                return true;
            case 2:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    m9Var = queryLocalInterface instanceof m9 ? (m9) queryLocalInterface : new Ads_i8(readStrongBinder);
                }
                o8.UgSSdblux(parcel);
                yNIvh7A(m9Var);
                parcel2.writeNoException();
                return true;
            case 3:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
                    tfVar = queryLocalInterface2 instanceof tf ? (tf) queryLocalInterface2 : new tf(readStrongBinder2, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener", 4);
                }
                o8.UgSSdblux(parcel);
                VDagiOUD(tfVar);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
                    wfVar = queryLocalInterface3 instanceof wf ? (wf) queryLocalInterface3 : new wf(readStrongBinder3, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener", 4);
                }
                o8.UgSSdblux(parcel);
                jiev3(wfVar);
                parcel2.writeNoException();
                return true;
            case 5:
                String readString = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 == null) {
                    zfVar = null;
                } else {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
                    zfVar = queryLocalInterface4 instanceof ag ? (ag) queryLocalInterface4 : new zf(readStrongBinder4, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener", 4);
                }
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
                    yfVar = queryLocalInterface5 instanceof yf ? (yf) queryLocalInterface5 : new xf(readStrongBinder5, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener", 4);
                }
                o8.UgSSdblux(parcel);
                OgsYTs(readString, zfVar, yfVar);
                parcel2.writeNoException();
                return true;
            case 6:
                ye yeVar = (ye) o8.whjgU(parcel, ye.CREATOR);
                o8.UgSSdblux(parcel);
                kpJ6UDC(yeVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    suVar = queryLocalInterface6 instanceof Ads_su ? (Ads_su) queryLocalInterface6 : new Ads_su(readStrongBinder6);
                }
                o8.UgSSdblux(parcel);
                Ah6rduia(suVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
                    cgVar = queryLocalInterface7 instanceof cg ? (cg) queryLocalInterface7 : new cg(readStrongBinder7, "com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener", 4);
                }
                c12 c12Var = (c12) o8.whjgU(parcel, c12.CREATOR);
                o8.UgSSdblux(parcel);
                Rp8Yo(cgVar, c12Var);
                parcel2.writeNoException();
                return true;
            case 9:
                Ads_hvVuvl2z1 hvvuvl2z1 = (Ads_hvVuvl2z1) o8.whjgU(parcel, Ads_hvVuvl2z1.CREATOR);
                o8.UgSSdblux(parcel);
                hnbcH(hvvuvl2z1);
                parcel2.writeNoException();
                return true;
            case 10:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
                    egVar = queryLocalInterface8 instanceof eg ? (eg) queryLocalInterface8 : new dg(readStrongBinder8, "com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener", 4);
                }
                o8.UgSSdblux(parcel);
                ICM9sxe(egVar);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                ci ciVar = (ci) o8.whjgU(parcel, ci.CREATOR);
                o8.UgSSdblux(parcel);
                jdqpC(ciVar);
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
                    giVar = queryLocalInterface9 instanceof gi ? (gi) queryLocalInterface9 : new gi(readStrongBinder9, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback", 4);
                }
                o8.UgSSdblux(parcel);
                yAWRFT8N(giVar);
                parcel2.writeNoException();
                return true;
            case 15:
                YRRQLZ yrrqlz = (YRRQLZ) o8.whjgU(parcel, YRRQLZ.CREATOR);
                o8.UgSSdblux(parcel);
                bIrYQZnc(yrrqlz);
                parcel2.writeNoException();
                return true;
        }
    }
}
