package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class Ads_xm0 extends n8 {
    public final pm0 AAWjF6fH;
    public final um0 ADIKda;
    public h80 ETXmI;
    public final jn0 QVd7WzeM;
    public boolean yzolvGg;

    public Ads_xm0(um0 um0Var, pm0 pm0Var, jn0 jn0Var) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAd");
        this.yzolvGg = false;
        this.ADIKda = um0Var;
        this.AAWjF6fH = pm0Var;
        this.QVd7WzeM = jn0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:161:0x021f, code lost:
    
        if (java.util.regex.Pattern.matches(r2, r7) != false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0244, code lost:
    
        if (((java.lang.Boolean) defpackage.g5.l844Z.ezDzCv6.f6rOkeW(defpackage.PoseTrack_tc.of1LO)).booleanValue() == false) goto L163;
     */
    @Override // defpackage.n8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        String str;
        lj ljVar;
        Bundle bundle;
        UI_zs zsVar;
        h80 h80Var;
        Ads_xn xnVar = null;
        r0 = null;
        Ads_c10 c10Var = null;
        wn wnVar = null;
        if (i == 1) {
            zn znVar = (zn) o8.whjgU(parcel, zn.CREATOR);
            o8.UgSSdblux(parcel);
            synchronized (this) {
                GLRender_Nah0nt.wZgCypW("loadAd must be called on the main UI thread.");
                String str2 = znVar.AAWjF6fH;
                String str3 = (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.YHu5PTB);
                if (str3 != null && str2 != null) {
                    try {
                    } catch (RuntimeException e) {
                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("NonagonUtil.isPatternMatched", e);
                    }
                }
                if (kwUGX()) {
                }
                qm0 qm0Var = new qm0();
                this.ETXmI = null;
                um0 um0Var = this.ADIKda;
                um0Var.pCMOplmOO.wZgCypW.AAWjF6fH = 1;
                um0Var.f6rOkeW(znVar.ADIKda, znVar.AAWjF6fH, qm0Var, new MediaCodec_q20(7, this));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i == 2) {
            synchronized (this) {
                p18l1(null);
            }
            parcel2.writeNoException();
            return true;
        }
        if (i == 3) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
                xnVar = queryLocalInterface instanceof Ads_xn ? (Ads_xn) queryLocalInterface : new Ads_xn(readStrongBinder);
            }
            o8.UgSSdblux(parcel);
            GLRender_Nah0nt.wZgCypW("setRewardedVideoAdListener can only be called from the UI thread.");
            this.AAWjF6fH.yzolvGg.set(xnVar);
            parcel2.writeNoException();
            return true;
        }
        if (i == 34) {
            boolean f6rOkeW = o8.f6rOkeW(parcel);
            o8.UgSSdblux(parcel);
            synchronized (this) {
                GLRender_Nah0nt.wZgCypW("setImmersiveMode must be called on the main UI thread.");
                this.yzolvGg = f6rOkeW;
            }
            parcel2.writeNoException();
            return true;
        }
        int i2 = 0;
        switch (i) {
            case 5:
                GLRender_Nah0nt.wZgCypW("isLoaded must be called on the main UI thread.");
                boolean kwUGX = kwUGX();
                parcel2.writeNoException();
                ClassLoader classLoader = o8.f6rOkeW;
                parcel2.writeInt(kwUGX ? 1 : 0);
                return true;
            case 6:
                QsFrG(null);
                parcel2.writeNoException();
                return true;
            case 7:
                ywkS2(null);
                parcel2.writeNoException();
                return true;
            case 8:
                ZgcfN(null);
                parcel2.writeNoException();
                return true;
            case 9:
                PXDHu MknLd6D = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                QsFrG(MknLd6D);
                parcel2.writeNoException();
                return true;
            case 10:
                PXDHu MknLd6D2 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                ywkS2(MknLd6D2);
                parcel2.writeNoException();
                return true;
            case 11:
                PXDHu MknLd6D3 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                ZgcfN(MknLd6D3);
                parcel2.writeNoException();
                return true;
            case 12:
                synchronized (this) {
                    h80 h80Var2 = this.ETXmI;
                    str = h80Var2 != null ? h80Var2.UgSSdblux.ADIKda : null;
                }
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 13:
                String readString = parcel.readString();
                o8.UgSSdblux(parcel);
                synchronized (this) {
                    GLRender_Nah0nt.wZgCypW("setUserId must be called on the main UI thread.");
                    this.QVd7WzeM.f6rOkeW = readString;
                }
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 == null) {
                    ljVar = null;
                } else {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    ljVar = queryLocalInterface2 instanceof lj ? (lj) queryLocalInterface2 : new lj(readStrongBinder2, "com.google.android.gms.ads.internal.client.IAdMetadataListener", 4);
                }
                o8.UgSSdblux(parcel);
                GLRender_Nah0nt.wZgCypW("setAdMetadataListener can only be called from the UI thread.");
                pm0 pm0Var = this.AAWjF6fH;
                if (ljVar == null) {
                    pm0Var.AAWjF6fH.set(null);
                } else {
                    pm0Var.AAWjF6fH.set(new vm0(this, ljVar, 1));
                }
                parcel2.writeNoException();
                return true;
            case 15:
                GLRender_Nah0nt.wZgCypW("getAdMetadata can only be called from the UI thread.");
                h80 h80Var3 = this.ETXmI;
                if (h80Var3 != null) {
                    b20 b20Var = h80Var3.VqSO4Lt;
                    synchronized (b20Var) {
                        bundle = new Bundle(b20Var.AAWjF6fH);
                    }
                } else {
                    bundle = new Bundle();
                }
                parcel2.writeNoException();
                o8.ul9uLJUM(parcel2, bundle);
                return true;
            case 16:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
                    wnVar = queryLocalInterface3 instanceof wn ? (wn) queryLocalInterface3 : new wn(readStrongBinder3, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener", 4);
                }
                o8.UgSSdblux(parcel);
                GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.: setRewardedAdSkuListener");
                this.AAWjF6fH.wZgCypW.set(wnVar);
                parcel2.writeNoException();
                return true;
            case 17:
                parcel.readString();
                o8.UgSSdblux(parcel);
                parcel2.writeNoException();
                return true;
            case 18:
                PXDHu MknLd6D4 = Pb4JcqXq.MknLd6D(parcel.readStrongBinder());
                o8.UgSSdblux(parcel);
                p18l1(MknLd6D4);
                parcel2.writeNoException();
                return true;
            case 19:
                String readString2 = parcel.readString();
                o8.UgSSdblux(parcel);
                synchronized (this) {
                    GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.: setCustomData");
                    this.QVd7WzeM.whjgU = readString2;
                }
                parcel2.writeNoException();
                return true;
            case 20:
                h80 h80Var4 = this.ETXmI;
                if (h80Var4 != null && (zsVar = (UI_zs) h80Var4.yzolvGg.get()) != null && !zsVar.f8UnRI8()) {
                    i2 = 1;
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = o8.f6rOkeW;
                parcel2.writeInt(i2);
                return true;
            case 21:
                synchronized (this) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ZsjSaqg)).booleanValue() && (h80Var = this.ETXmI) != null) {
                        c10Var = h80Var.UgSSdblux;
                    }
                }
                parcel2.writeNoException();
                o8.l844Z(parcel2, c10Var);
                return true;
            default:
                return false;
        }
    }

    public final synchronized void QsFrG(PXDHu pXDHu) {
        GLRender_Nah0nt.wZgCypW("pause must be called on the main UI thread.");
        if (this.ETXmI != null) {
            Context context = pXDHu == null ? null : (Context) Pb4JcqXq.VyNX2(pXDHu);
            u10 u10Var = this.ETXmI.ezDzCv6;
            u10Var.getClass();
            u10Var.jjkMY231E(new t10(context));
        }
    }

    public final synchronized void ZgcfN(PXDHu pXDHu) {
        GLRender_Nah0nt.wZgCypW("destroy must be called on the main UI thread.");
        Context context = null;
        this.AAWjF6fH.AAWjF6fH.set(null);
        if (this.ETXmI != null) {
            if (pXDHu != null) {
                context = (Context) Pb4JcqXq.VyNX2(pXDHu);
            }
            u10 u10Var = this.ETXmI.ezDzCv6;
            u10Var.getClass();
            u10Var.jjkMY231E(new xPgZWIjS(context, 4));
        }
    }

    public final synchronized boolean kwUGX() {
        h80 h80Var = this.ETXmI;
        if (h80Var != null) {
            if (!h80Var.qLct9R1Ik.AAWjF6fH.get()) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void p18l1(PXDHu pXDHu) {
        try {
            GLRender_Nah0nt.wZgCypW("showAd must be called on the main UI thread.");
            if (this.ETXmI != null) {
                Activity activity = null;
                if (pXDHu != null) {
                    Object VyNX2 = Pb4JcqXq.VyNX2(pXDHu);
                    if (VyNX2 instanceof Activity) {
                        activity = (Activity) VyNX2;
                    }
                }
                this.ETXmI.ezDzCv6(activity, this.yzolvGg);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void ywkS2(PXDHu pXDHu) {
        GLRender_Nah0nt.wZgCypW("resume must be called on the main UI thread.");
        if (this.ETXmI != null) {
            Context context = pXDHu == null ? null : (Context) Pb4JcqXq.VyNX2(pXDHu);
            u10 u10Var = this.ETXmI.ezDzCv6;
            u10Var.getClass();
            u10Var.jjkMY231E(new js0(context));
        }
    }
}
