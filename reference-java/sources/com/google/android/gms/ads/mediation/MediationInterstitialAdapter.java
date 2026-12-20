package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import defpackage.L8Hlh;
import defpackage.MCtRct;
import defpackage.bItHZD;

@Deprecated
/* loaded from: classes2.dex */
public interface MediationInterstitialAdapter extends bItHZD {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, MCtRct mCtRct, Bundle bundle, L8Hlh l8Hlh, Bundle bundle2);

    void showInterstitial();
}
