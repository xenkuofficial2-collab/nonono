package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import defpackage.L8Hlh;
import defpackage.MCtRct;
import defpackage.Nah0nt;
import defpackage.SfPYoFu;
import defpackage.UtE8I3HR0;
import defpackage.cl;
import defpackage.cm;
import defpackage.d22;
import defpackage.dFMsijD;
import defpackage.dq;
import defpackage.g5;
import defpackage.gd;
import defpackage.h32;
import defpackage.s90;
import defpackage.tc;
import defpackage.uj;
import defpackage.vQk05GH;
import defpackage.z71;

/* loaded from: classes2.dex */
public final class zzbyy implements MediationInterstitialAdapter {
    public Uri ezDzCv6;
    public Activity f6rOkeW;
    public MCtRct whjgU;

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onDestroy() {
        s90.ezDzCv6("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onPause() {
        s90.ezDzCv6("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onResume() {
        s90.ezDzCv6("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context context, MCtRct mCtRct, Bundle bundle, L8Hlh l8Hlh, Bundle bundle2) {
        this.whjgU = mCtRct;
        if (mCtRct == null) {
            s90.HFMOOd6dn("Listener not set for mediation. Returning.");
            return;
        }
        if (!(context instanceof Activity)) {
            s90.HFMOOd6dn("AdMobCustomTabs can only work with Activity context. Bailing out.");
            ((SfPYoFu) this.whjgU).whjgU();
            return;
        }
        if (!gd.f6rOkeW(context)) {
            s90.HFMOOd6dn("Default browser does not support custom tabs. Bailing out.");
            ((SfPYoFu) this.whjgU).whjgU();
            return;
        }
        String string = bundle.getString("tab_url");
        if (TextUtils.isEmpty(string)) {
            s90.HFMOOd6dn("The tab_url retrieved from mediation metadata is empty. Bailing out.");
            ((SfPYoFu) this.whjgU).whjgU();
            return;
        }
        this.f6rOkeW = (Activity) context;
        this.ezDzCv6 = Uri.parse(string);
        SfPYoFu sfPYoFu = (SfPYoFu) this.whjgU;
        sfPYoFu.getClass();
        Nah0nt.wZgCypW("#008 Must be called on the main UI thread.");
        s90.ezDzCv6("Adapter called onAdLoaded.");
        try {
            ((uj) sfPYoFu.AAWjF6fH).pCMOplmOO();
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        UtE8I3HR0 whjgU = new dFMsijD(1, false).whjgU();
        ((Intent) whjgU.AAWjF6fH).setData(this.ezDzCv6);
        d22.ETXmI.post(new z71(this, new AdOverlayInfoParcel(new cm((Intent) whjgU.AAWjF6fH, null), null, new cl(this), null, new vQk05GH(0, 0, false), null, null, ""), false, 24));
        h32 h32Var = h32.YjE2wtb2;
        dq dqVar = h32Var.pCMOplmOO.yzolvGg;
        dqVar.getClass();
        h32Var.QVd7WzeM.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (dqVar.f6rOkeW) {
            try {
                if (dqVar.ezDzCv6 == 3) {
                    if (dqVar.whjgU + ((Long) g5.l844Z.ezDzCv6.f6rOkeW(tc.qbqfZ)).longValue() <= currentTimeMillis) {
                        dqVar.ezDzCv6 = 1;
                    }
                }
            } finally {
            }
        }
        h32Var.QVd7WzeM.getClass();
        long currentTimeMillis2 = System.currentTimeMillis();
        synchronized (dqVar.f6rOkeW) {
            try {
                if (dqVar.ezDzCv6 != 2) {
                    return;
                }
                dqVar.ezDzCv6 = 3;
                if (dqVar.ezDzCv6 == 3) {
                    dqVar.whjgU = currentTimeMillis2;
                }
            } finally {
            }
        }
    }
}
