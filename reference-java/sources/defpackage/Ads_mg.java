package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class Ads_mg extends n8 implements eg {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_mg(int i, Object obj) {
        super("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        hg ggVar;
        if (i != 1) {
            return false;
        }
        IBinder readStrongBinder = parcel.readStrongBinder();
        if (readStrongBinder == null) {
            ggVar = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
            ggVar = queryLocalInterface instanceof hg ? (hg) queryLocalInterface : new Ads_gg(readStrongBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd", 4);
        }
        o8.UgSSdblux(parcel);
        x54gS(ggVar);
        parcel2.writeNoException();
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(42:6|(3:7|8|(2:10|(5:13|(2:15|(1:17)(1:24))(1:25)|(3:19|20|21)(1:23)|22|11)))|(3:27|28|(2:30|(5:33|(1:35)(1:42)|(3:37|38|39)(1:41)|40|31)))|(2:44|45)|(4:(40:47|49|50|(7:52|53|54|55|56|(4:58|(2:60|(1:62)(1:69))(1:70)|(3:64|65|66)(1:68)|67)|72)|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(20:135|94|95|96|97|98|99|100|101|102|(1:104)|106|107|108|(1:110)|112|(2:114|1b3)|122|123|125)|93|94|95|96|97|98|99|100|101|102|(0)|106|107|108|(0)|112|(0)|122|123|125)|122|123|125)|147|49|50|(0)|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(0)|93|94|95|96|97|98|99|100|101|102|(0)|106|107|108|(0)|112|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(48:6|7|8|(2:10|(5:13|(2:15|(1:17)(1:24))(1:25)|(3:19|20|21)(1:23)|22|11))|(3:27|28|(2:30|(5:33|(1:35)(1:42)|(3:37|38|39)(1:41)|40|31)))|44|45|(40:47|49|50|(7:52|53|54|55|56|(4:58|(2:60|(1:62)(1:69))(1:70)|(3:64|65|66)(1:68)|67)|72)|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(20:135|94|95|96|97|98|99|100|101|102|(1:104)|106|107|108|(1:110)|112|(2:114|1b3)|122|123|125)|93|94|95|96|97|98|99|100|101|102|(0)|106|107|108|(0)|112|(0)|122|123|125)|147|49|50|(0)|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(0)|93|94|95|96|97|98|99|100|101|102|(0)|106|107|108|(0)|112|(0)|122|123|125) */
    /* JADX WARN: Can't wrap try/catch for region: R(50:6|7|8|(2:10|(5:13|(2:15|(1:17)(1:24))(1:25)|(3:19|20|21)(1:23)|22|11))|27|28|(2:30|(5:33|(1:35)(1:42)|(3:37|38|39)(1:41)|40|31))|44|45|(40:47|49|50|(7:52|53|54|55|56|(4:58|(2:60|(1:62)(1:69))(1:70)|(3:64|65|66)(1:68)|67)|72)|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(20:135|94|95|96|97|98|99|100|101|102|(1:104)|106|107|108|(1:110)|112|(2:114|1b3)|122|123|125)|93|94|95|96|97|98|99|100|101|102|(0)|106|107|108|(0)|112|(0)|122|123|125)|147|49|50|(0)|77|78|79|80|81|82|83|84|85|86|87|88|89|90|91|(0)|93|94|95|96|97|98|99|100|101|102|(0)|106|107|108|(0)|112|(0)|122|123|125) */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x018a, code lost:
    
        defpackage.s90.l844Z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0172, code lost:
    
        defpackage.s90.l844Z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0161, code lost:
    
        defpackage.s90.l844Z();
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0156, code lost:
    
        defpackage.s90.l844Z();
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x014b, code lost:
    
        defpackage.s90.l844Z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0134, code lost:
    
        defpackage.s90.l844Z();
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0129, code lost:
    
        defpackage.s90.l844Z();
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x011c, code lost:
    
        defpackage.s90.l844Z();
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x010f, code lost:
    
        defpackage.s90.l844Z();
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x00f4, code lost:
    
        defpackage.s90.l844Z();
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016d A[Catch: RemoteException -> 0x0172, TRY_LEAVE, TryCatch #11 {RemoteException -> 0x0172, blocks: (B:102:0x0167, B:104:0x016d), top: B:101:0x0167 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0182 A[Catch: RemoteException -> 0x018a, TRY_LEAVE, TryCatch #8 {RemoteException -> 0x018a, blocks: (B:108:0x017c, B:110:0x0182), top: B:107:0x017c }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0146 A[Catch: RemoteException -> 0x014b, TRY_LEAVE, TryCatch #7 {RemoteException -> 0x014b, blocks: (B:91:0x013a, B:135:0x0146), top: B:90:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ac A[Catch: RemoteException -> 0x00f4, TRY_LEAVE, TryCatch #15 {RemoteException -> 0x00f4, blocks: (B:50:0x00a6, B:52:0x00ac, B:73:0x00f0, B:76:0x00b9, B:56:0x00bc, B:58:0x00c7, B:60:0x00d1, B:62:0x00db, B:65:0x00e7, B:69:0x00de, B:54:0x00b5), top: B:49:0x00a6, inners: #10, #13 }] */
    @Override // defpackage.eg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x54gS(hg hgVar) {
        kf kfVar;
        Double d;
        AbstractAdViewAdapter abstractAdViewAdapter;
        PXDHu Nz1TwXGk;
        double ADIKda;
        jf jfVar;
        jf HFMOOd6dn;
        jf jfVar2;
        switch (this.ADIKda) {
            case 0:
                ArrayList arrayList = new ArrayList();
                FvmIop fvmIop = new FvmIop();
                ArrayList arrayList2 = new ArrayList();
                Object obj = null;
                try {
                    List ezDzCv6 = hgVar.ezDzCv6();
                    if (ezDzCv6 != null) {
                        for (Object obj2 : ezDzCv6) {
                            if (obj2 instanceof IBinder) {
                                IBinder iBinder = (IBinder) obj2;
                                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                                jfVar2 = queryLocalInterface instanceof jf ? (jf) queryLocalInterface : new Ads_hf(iBinder);
                            } else {
                                jfVar2 = null;
                            }
                            if (jfVar2 != null) {
                                arrayList.add(new kf(jfVar2));
                            }
                        }
                    }
                } catch (RemoteException unused) {
                    s90.l844Z();
                }
                try {
                    List O6GpiiET = hgVar.O6GpiiET();
                    if (O6GpiiET != null) {
                        for (Object obj3 : O6GpiiET) {
                            e20 kwUGX = obj3 instanceof IBinder ? Ads_ei0.kwUGX((IBinder) obj3) : null;
                            if (kwUGX != null) {
                                arrayList2.add(new x91(kwUGX));
                            }
                        }
                    }
                } catch (RemoteException unused2) {
                    s90.l844Z();
                }
                try {
                    HFMOOd6dn = hgVar.HFMOOd6dn();
                } catch (RemoteException unused3) {
                    s90.l844Z();
                }
                try {
                    if (HFMOOd6dn != null) {
                        kfVar = new kf(HFMOOd6dn);
                        if (hgVar.LyrUgTu() != null) {
                            bf LyrUgTu = hgVar.LyrUgTu();
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                LyrUgTu.f6rOkeW();
                            } catch (RemoteException unused4) {
                                s90.l844Z();
                            }
                            try {
                                ArrayList ul9uLJUM = LyrUgTu.ul9uLJUM();
                                int size = ul9uLJUM.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj4 = ul9uLJUM.get(i);
                                    i++;
                                    if (obj4 instanceof IBinder) {
                                        IBinder iBinder2 = (IBinder) obj4;
                                        IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                                        jfVar = queryLocalInterface2 instanceof jf ? (jf) queryLocalInterface2 : new Ads_hf(iBinder2);
                                    } else {
                                        jfVar = null;
                                    }
                                    if (jfVar != null) {
                                        arrayList3.add(new kf(jfVar));
                                    }
                                }
                            } catch (RemoteException unused5) {
                                s90.l844Z();
                            }
                        }
                        Ads_v90 v90Var = (Ads_v90) this.AAWjF6fH;
                        v90Var.getClass();
                        LrnHpv lrnHpv = new LrnHpv();
                        lrnHpv.ETXmI = new Bundle();
                        String str = hgVar.whjgU();
                        lrnHpv.f6rOkeW = str;
                        lrnHpv.whjgU = arrayList;
                        String str2 = hgVar.l844Z();
                        lrnHpv.ezDzCv6 = str2;
                        lrnHpv.ul9uLJUM = kfVar;
                        String str3 = hgVar.AAWjF6fH();
                        lrnHpv.l844Z = str3;
                        String str4 = hgVar.pCMOplmOO();
                        lrnHpv.UgSSdblux = str4;
                        ADIKda = hgVar.ADIKda();
                        if (ADIKda != -1.0d) {
                            d = Double.valueOf(ADIKda);
                            lrnHpv.HFMOOd6dn = d;
                            String str5 = hgVar.QVd7WzeM();
                            lrnHpv.pCMOplmOO = str5;
                            String str6 = hgVar.yzolvGg();
                            lrnHpv.ADIKda = str6;
                            Nz1TwXGk = hgVar.Nz1TwXGk();
                            if (Nz1TwXGk != null) {
                                obj = Pb4JcqXq.VyNX2(Nz1TwXGk);
                            }
                            lrnHpv.QVd7WzeM = obj;
                            lrnHpv.yzolvGg = true;
                            lrnHpv.LyrUgTu = true;
                            if (hgVar.K9OlLG() != null) {
                                fvmIop.f6rOkeW(hgVar.K9OlLG());
                            }
                            lrnHpv.AAWjF6fH = fvmIop;
                            WwPa3Zt wwPa3Zt = v90Var.AAWjF6fH;
                            abstractAdViewAdapter = v90Var.ADIKda;
                            UI_SfPYoFu sfPYoFu = (UI_SfPYoFu) wwPa3Zt;
                            sfPYoFu.getClass();
                            GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
                            s90.ezDzCv6("Adapter called onAdLoaded.");
                            sfPYoFu.QVd7WzeM = lrnHpv;
                            if (!(abstractAdViewAdapter instanceof AdMobAdapter)) {
                                Object obj5 = new Object();
                                new ak();
                                synchronized (obj5) {
                                }
                            }
                            ((uj) sfPYoFu.AAWjF6fH).pCMOplmOO();
                            return;
                        }
                        d = null;
                        lrnHpv.HFMOOd6dn = d;
                        String str52 = hgVar.QVd7WzeM();
                        lrnHpv.pCMOplmOO = str52;
                        String str62 = hgVar.yzolvGg();
                        lrnHpv.ADIKda = str62;
                        Nz1TwXGk = hgVar.Nz1TwXGk();
                        if (Nz1TwXGk != null) {
                        }
                        lrnHpv.QVd7WzeM = obj;
                        lrnHpv.yzolvGg = true;
                        lrnHpv.LyrUgTu = true;
                        if (hgVar.K9OlLG() != null) {
                        }
                        lrnHpv.AAWjF6fH = fvmIop;
                        WwPa3Zt wwPa3Zt2 = v90Var.AAWjF6fH;
                        abstractAdViewAdapter = v90Var.ADIKda;
                        UI_SfPYoFu sfPYoFu2 = (UI_SfPYoFu) wwPa3Zt2;
                        sfPYoFu2.getClass();
                        GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
                        s90.ezDzCv6("Adapter called onAdLoaded.");
                        sfPYoFu2.QVd7WzeM = lrnHpv;
                        if (!(abstractAdViewAdapter instanceof AdMobAdapter)) {
                        }
                        ((uj) sfPYoFu2.AAWjF6fH).pCMOplmOO();
                        return;
                    }
                    ((uj) sfPYoFu2.AAWjF6fH).pCMOplmOO();
                    return;
                } catch (RemoteException e) {
                    s90.ADIKda(e, "#007 Could not call remote method.");
                    return;
                }
                kfVar = null;
                if (hgVar.LyrUgTu() != null) {
                }
                Ads_v90 v90Var2 = (Ads_v90) this.AAWjF6fH;
                v90Var2.getClass();
                LrnHpv lrnHpv2 = new LrnHpv();
                lrnHpv2.ETXmI = new Bundle();
                String str7 = hgVar.whjgU();
                lrnHpv2.f6rOkeW = str7;
                lrnHpv2.whjgU = arrayList;
                String str22 = hgVar.l844Z();
                lrnHpv2.ezDzCv6 = str22;
                lrnHpv2.ul9uLJUM = kfVar;
                String str32 = hgVar.AAWjF6fH();
                lrnHpv2.l844Z = str32;
                String str42 = hgVar.pCMOplmOO();
                lrnHpv2.UgSSdblux = str42;
                ADIKda = hgVar.ADIKda();
                if (ADIKda != -1.0d) {
                }
                d = null;
                lrnHpv2.HFMOOd6dn = d;
                String str522 = hgVar.QVd7WzeM();
                lrnHpv2.pCMOplmOO = str522;
                String str622 = hgVar.yzolvGg();
                lrnHpv2.ADIKda = str622;
                Nz1TwXGk = hgVar.Nz1TwXGk();
                if (Nz1TwXGk != null) {
                }
                lrnHpv2.QVd7WzeM = obj;
                lrnHpv2.yzolvGg = true;
                lrnHpv2.LyrUgTu = true;
                if (hgVar.K9OlLG() != null) {
                }
                lrnHpv2.AAWjF6fH = fvmIop;
                WwPa3Zt wwPa3Zt22 = v90Var2.AAWjF6fH;
                abstractAdViewAdapter = v90Var2.ADIKda;
                UI_SfPYoFu sfPYoFu22 = (UI_SfPYoFu) wwPa3Zt22;
                sfPYoFu22.getClass();
                GLRender_Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
                s90.ezDzCv6("Adapter called onAdLoaded.");
                sfPYoFu22.QVd7WzeM = lrnHpv2;
                if (!(abstractAdViewAdapter instanceof AdMobAdapter)) {
                }
            default:
                Ads_ol olVar = new Ads_ol(hgVar);
                MediaCodec_y40 y40Var = (MediaCodec_y40) this.AAWjF6fH;
                ((UI_zb0) y40Var.AAWjF6fH).kwUGX(olVar, (String) y40Var.QVd7WzeM);
                return;
        }
    }
}
