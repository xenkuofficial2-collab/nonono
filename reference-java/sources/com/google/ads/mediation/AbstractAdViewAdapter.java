package com.google.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import defpackage.B85RScQ1;
import defpackage.EOjDpU;
import defpackage.FvmIop;
import defpackage.L8Hlh;
import defpackage.M1A8Hm7;
import defpackage.MCtRct;
import defpackage.Ss7vX8B;
import defpackage.WwPa3Zt;
import defpackage.a5;
import defpackage.bbMhSW;
import defpackage.bqy5N;
import defpackage.dzCorlQ5;
import defpackage.e0gonnJC;
import defpackage.eSe10M;
import defpackage.g5;
import defpackage.gk;
import defpackage.hchbQ;
import defpackage.hi;
import defpackage.k3;
import defpackage.kg;
import defpackage.kt0;
import defpackage.kvO9QgP;
import defpackage.lg;
import defpackage.mg;
import defpackage.mi;
import defpackage.mr0;
import defpackage.o4;
import defpackage.p90;
import defpackage.pJrsw19;
import defpackage.pj0;
import defpackage.s90;
import defpackage.tc;
import defpackage.tg;
import defpackage.u0UCnMtVZ;
import defpackage.v81PWyPYL;
import defpackage.v90;
import defpackage.x90;
import defpackage.yI89mjw;
import defpackage.yd;
import defpackage.ye;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private dzCorlQ5 adLoader;
    protected v81PWyPYL mAdView;
    protected u0UCnMtVZ mInterstitialAd;

    public EOjDpU buildAdRequest(Context context, L8Hlh l8Hlh, Bundle bundle, Bundle bundle2) {
        kvO9QgP kvo9qgp = new kvO9QgP(1);
        Ss7vX8B ss7vX8B = (Ss7vX8B) kvo9qgp.ADIKda;
        Set ul9uLJUM = l8Hlh.ul9uLJUM();
        if (ul9uLJUM != null) {
            Iterator it = ul9uLJUM.iterator();
            while (it.hasNext()) {
                ((HashSet) ss7vX8B.ul9uLJUM).add((String) it.next());
            }
        }
        if (l8Hlh.ezDzCv6()) {
            pj0 pj0Var = k3.HFMOOd6dn.f6rOkeW;
            ((HashSet) ss7vX8B.HFMOOd6dn).add(pj0.ezDzCv6(context));
        }
        if (l8Hlh.f6rOkeW() != -1) {
            ss7vX8B.f6rOkeW = l8Hlh.f6rOkeW() != 1 ? 0 : 1;
        }
        ss7vX8B.whjgU = l8Hlh.whjgU();
        kvo9qgp.x54gS(buildExtrasBundle(bundle, bundle2));
        return new EOjDpU(kvo9qgp);
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mAdView;
    }

    public u0UCnMtVZ getInterstitialAd() {
        return this.mInterstitialAd;
    }

    public x90 getVideoController() {
        x90 x90Var;
        v81PWyPYL v81pwypyl = this.mAdView;
        if (v81pwypyl == null) {
            return null;
        }
        FvmIop fvmIop = (FvmIop) v81pwypyl.ADIKda.ul9uLJUM;
        synchronized (fvmIop.f6rOkeW) {
            x90Var = fvmIop.whjgU;
        }
        return x90Var;
    }

    public hchbQ newAdLoader(Context context, String str) {
        return new hchbQ(context, str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:3|(2:5|(2:7|8))|9|10|11|(1:13)|8) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        defpackage.s90.ADIKda(r0, "#007 Could not call remote method.");
     */
    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, defpackage.bItHZD, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroy() {
        v81PWyPYL v81pwypyl = this.mAdView;
        if (v81pwypyl != null) {
            tc.f6rOkeW(v81pwypyl.getContext());
            if (((Boolean) yd.l844Z.udFZ2CUi()).booleanValue()) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(tc.ShT7yzZT5)).booleanValue()) {
                    o4.whjgU.execute(new p90(v81pwypyl, 2));
                    this.mAdView = null;
                }
            }
            B85RScQ1 b85RScQ1 = v81pwypyl.ADIKda;
            b85RScQ1.getClass();
            mi miVar = (mi) b85RScQ1.AAWjF6fH;
            if (miVar != null) {
                miVar.wG8XtF();
            }
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    public void onImmersiveModeUpdated(boolean z) {
        u0UCnMtVZ u0ucnmtvz = this.mInterstitialAd;
        if (u0ucnmtvz != null) {
            try {
                mi miVar = ((hi) u0ucnmtvz).ezDzCv6;
                if (miVar != null) {
                    miVar.IlzY9q(z);
                }
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, defpackage.bItHZD, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onPause() {
        v81PWyPYL v81pwypyl = this.mAdView;
        if (v81pwypyl != null) {
            tc.f6rOkeW(v81pwypyl.getContext());
            if (((Boolean) yd.HFMOOd6dn.udFZ2CUi()).booleanValue()) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(tc.ZlL054B)).booleanValue()) {
                    o4.whjgU.execute(new p90(v81pwypyl, 0));
                    return;
                }
            }
            B85RScQ1 b85RScQ1 = v81pwypyl.ADIKda;
            b85RScQ1.getClass();
            try {
                mi miVar = (mi) b85RScQ1.AAWjF6fH;
                if (miVar != null) {
                    miVar.whjgU();
                }
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, defpackage.bItHZD, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onResume() {
        v81PWyPYL v81pwypyl = this.mAdView;
        if (v81pwypyl != null) {
            tc.f6rOkeW(v81pwypyl.getContext());
            if (((Boolean) yd.pCMOplmOO.udFZ2CUi()).booleanValue()) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(tc.IALHzKX)).booleanValue()) {
                    o4.whjgU.execute(new p90(v81pwypyl, 1));
                    return;
                }
            }
            B85RScQ1 b85RScQ1 = v81pwypyl.ADIKda;
            b85RScQ1.getClass();
            try {
                mi miVar = (mi) b85RScQ1.AAWjF6fH;
                if (miVar != null) {
                    miVar.ezDzCv6();
                }
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, e0gonnJC e0gonnjc, Bundle bundle, bbMhSW bbmhsw, L8Hlh l8Hlh, Bundle bundle2) {
        v81PWyPYL v81pwypyl = new v81PWyPYL(context);
        this.mAdView = v81pwypyl;
        v81pwypyl.setAdSize(new bbMhSW(bbmhsw.f6rOkeW, bbmhsw.whjgU));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new a5(this, e0gonnjc));
        this.mAdView.f6rOkeW(buildAdRequest(context, l8Hlh, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, MCtRct mCtRct, Bundle bundle, L8Hlh l8Hlh, Bundle bundle2) {
        u0UCnMtVZ.f6rOkeW(context, getAdUnitId(bundle), buildAdRequest(context, l8Hlh, bundle2, bundle), new X5PRUel(this, mCtRct));
    }

    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void requestNativeAd(Context context, WwPa3Zt wwPa3Zt, Bundle bundle, pJrsw19 pjrsw19, Bundle bundle2) {
        bqy5N bqy5n;
        int i;
        yI89mjw yi89mjw;
        int i2;
        v90 v90Var = new v90(this, wwPa3Zt);
        hchbQ newAdLoader = newAdLoader(context, bundle.getString(AD_UNIT_ID_PARAMETER));
        newAdLoader.getClass();
        tg tgVar = newAdLoader.whjgU;
        try {
            tgVar.yNIvh7A(new kt0(v90Var));
        } catch (RemoteException unused) {
            s90.AAWjF6fH(5);
        }
        gk gkVar = (gk) pjrsw19;
        gkVar.getClass();
        bqy5N bqy5n2 = new bqy5N();
        ye yeVar = gkVar.ul9uLJUM;
        int i3 = 3;
        if (yeVar == null) {
            bqy5n = new bqy5N(bqy5n2);
        } else {
            int i4 = yeVar.ADIKda;
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 == 4) {
                        bqy5n2.HFMOOd6dn = yeVar.wZgCypW;
                        bqy5n2.ezDzCv6 = yeVar.K9OlLG;
                    }
                    bqy5n2.f6rOkeW = yeVar.AAWjF6fH;
                    bqy5n2.whjgU = yeVar.QVd7WzeM;
                    bqy5n2.ul9uLJUM = yeVar.ETXmI;
                    bqy5n = new bqy5N(bqy5n2);
                }
                mr0 mr0Var = yeVar.LyrUgTu;
                if (mr0Var != null) {
                    bqy5n2.UgSSdblux = new eSe10M(mr0Var);
                }
            }
            bqy5n2.l844Z = yeVar.yzolvGg;
            bqy5n2.f6rOkeW = yeVar.AAWjF6fH;
            bqy5n2.whjgU = yeVar.QVd7WzeM;
            bqy5n2.ul9uLJUM = yeVar.ETXmI;
            bqy5n = new bqy5N(bqy5n2);
        }
        try {
            tgVar.kpJ6UDC(new ye(bqy5n));
        } catch (RemoteException unused2) {
            s90.AAWjF6fH(5);
        }
        gk gkVar2 = (gk) pjrsw19;
        HashMap hashMap = gkVar2.HFMOOd6dn;
        ArrayList arrayList = gkVar2.l844Z;
        ye yeVar2 = gkVar2.ul9uLJUM;
        yI89mjw yi89mjw2 = new yI89mjw();
        if (yeVar2 == null) {
            yi89mjw = new yI89mjw(yi89mjw2);
            i = 5;
        } else {
            i = 5;
            int i5 = yeVar2.ADIKda;
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 == 4) {
                        yi89mjw2.UgSSdblux = yeVar2.wZgCypW;
                        yi89mjw2.whjgU = yeVar2.K9OlLG;
                        int i6 = yeVar2.VqSO4Lt;
                        yi89mjw2.HFMOOd6dn = yeVar2.qLct9R1Ik;
                        yi89mjw2.pCMOplmOO = i6;
                        int i7 = yeVar2.rj2oTU;
                        if (i7 != 0) {
                            if (i7 != 2) {
                                if (i7 == 1) {
                                    i3 = 2;
                                }
                            }
                            yi89mjw2.ADIKda = i3;
                        }
                        i3 = 1;
                        yi89mjw2.ADIKda = i3;
                    }
                    yi89mjw2.f6rOkeW = yeVar2.AAWjF6fH;
                    yi89mjw2.ezDzCv6 = yeVar2.ETXmI;
                    yi89mjw = new yI89mjw(yi89mjw2);
                }
                mr0 mr0Var2 = yeVar2.LyrUgTu;
                if (mr0Var2 != null) {
                    yi89mjw2.l844Z = new eSe10M(mr0Var2);
                }
            }
            yi89mjw2.ul9uLJUM = yeVar2.yzolvGg;
            yi89mjw2.f6rOkeW = yeVar2.AAWjF6fH;
            yi89mjw2.ezDzCv6 = yeVar2.ETXmI;
            yi89mjw = new yI89mjw(yi89mjw2);
        }
        newAdLoader.whjgU(yi89mjw);
        if (arrayList.contains("6")) {
            try {
                tgVar.ICM9sxe(new mg(0, v90Var));
            } catch (RemoteException unused3) {
                s90.AAWjF6fH(i);
            }
        }
        if (arrayList.contains("3")) {
            for (String str : hashMap.keySet()) {
                kg kgVar = null;
                v90 v90Var2 = true != ((Boolean) hashMap.get(str)).booleanValue() ? null : v90Var;
                M1A8Hm7 m1A8Hm7 = new M1A8Hm7(v90Var, i, v90Var2);
                try {
                    lg lgVar = new lg(m1A8Hm7);
                    if (v90Var2 != null) {
                        kgVar = new kg(m1A8Hm7);
                    }
                    tgVar.OgsYTs(str, lgVar, kgVar);
                    i2 = 5;
                } catch (RemoteException unused4) {
                    i2 = 5;
                    s90.AAWjF6fH(5);
                }
                i = i2;
            }
        }
        dzCorlQ5 f6rOkeW = newAdLoader.f6rOkeW();
        this.adLoader = f6rOkeW;
        f6rOkeW.f6rOkeW(buildAdRequest(context, pjrsw19, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        u0UCnMtVZ u0ucnmtvz = this.mInterstitialAd;
        if (u0ucnmtvz != null) {
            u0ucnmtvz.whjgU(null);
        }
    }
}
