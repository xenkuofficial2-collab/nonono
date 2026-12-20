package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Ads_nj extends n8 implements pj {
    public Ads_nj() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static pj kwUGX(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return queryLocalInterface instanceof pj ? (pj) queryLocalInterface : new Ads_oj(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator", 4);
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            String readString = parcel.readString();
            o8.UgSSdblux(parcel);
            rj rj2oTU = rj2oTU(readString);
            parcel2.writeNoException();
            o8.l844Z(parcel2, rj2oTU);
            return true;
        }
        if (i == 2) {
            String readString2 = parcel.readString();
            o8.UgSSdblux(parcel);
            boolean efpUr = efpUr(readString2);
            parcel2.writeNoException();
            parcel2.writeInt(efpUr ? 1 : 0);
            return true;
        }
        if (i == 3) {
            String readString3 = parcel.readString();
            o8.UgSSdblux(parcel);
            vk lfEweIeJ = lfEweIeJ(readString3);
            parcel2.writeNoException();
            o8.l844Z(parcel2, lfEweIeJ);
            return true;
        }
        if (i != 4) {
            return false;
        }
        String readString4 = parcel.readString();
        o8.UgSSdblux(parcel);
        boolean RB9Whqf = RB9Whqf(readString4);
        parcel2.writeNoException();
        parcel2.writeInt(RB9Whqf ? 1 : 0);
        return true;
    }

    @Override // defpackage.pj
    public final boolean RB9Whqf(String str) {
        try {
            return Ads_Aku6H.class.isAssignableFrom(Class.forName(str, false, Ads_nj.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + Token.ASSIGN_MOD);
            sb.append("Could not load custom event implementation class as Adapter: ");
            sb.append(str);
            sb.append(", assuming old custom event implementation.");
            s90.HFMOOd6dn(sb.toString());
            return false;
        }
    }

    @Override // defpackage.pj
    public final boolean efpUr(String str) {
        try {
            return mCO9Zyg.class.isAssignableFrom(Class.forName(str, false, Ads_nj.class.getClassLoader()));
        } catch (Throwable unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 88);
            sb.append("Could not load custom event implementation class: ");
            sb.append(str);
            sb.append(", trying Adapter implementation class.");
            s90.HFMOOd6dn(sb.toString());
            return false;
        }
    }

    @Override // defpackage.pj
    public final vk lfEweIeJ(String str) {
        try {
            return new Ads_al((RtbAdapter) Class.forName(str, false, EffectDef_yk.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
        } catch (Throwable unused) {
            Analytics_BvM6dqV.whjgU();
            return null;
        }
    }

    @Override // defpackage.pj
    public final rj rj2oTU(String str) {
        try {
            try {
                Class<?> cls = Class.forName(str, false, Ads_nj.class.getClassLoader());
                if (bItHZD.class.isAssignableFrom(cls)) {
                    return new Ads_ek((bItHZD) cls.getDeclaredConstructor(null).newInstance(null));
                }
                if (Ads_Aku6H.class.isAssignableFrom(cls)) {
                    return new Ads_ek((Ads_Aku6H) cls.getDeclaredConstructor(null).newInstance(null));
                }
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 64);
                sb.append("Could not instantiate mediation adapter: ");
                sb.append(str);
                sb.append(" (not a valid adapter).");
                s90.HFMOOd6dn(sb.toString());
                throw new RemoteException();
            } catch (Throwable unused) {
                new StringBuilder(String.valueOf(str).length() + 43);
                s90.AAWjF6fH(5);
                Analytics_BvM6dqV.whjgU();
                return null;
            }
        } catch (Throwable unused2) {
            s90.ezDzCv6("Reflection failed, retrying using direct instantiation");
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                return new Ads_ek(new AdMobAdapter());
            }
            if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                return new Ads_ek(new CustomEventAdapter());
            }
            Analytics_BvM6dqV.whjgU();
            return null;
        }
    }
}
