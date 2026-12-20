package com.google.android.gms.ads.internal.client;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import defpackage.hj0;
import defpackage.nj;
import defpackage.pj;
import defpackage.qw;

/* loaded from: classes.dex */
public class LiteSdkInfo extends qw {
    public LiteSdkInfo(Context context) {
        super("com.google.android.gms.ads.internal.client.ILiteSdkInfo");
    }

    @Override // defpackage.gx
    public pj getAdapterCreator() {
        return new nj();
    }

    @Override // defpackage.gx
    public hj0 getLiteSdkVersion() {
        return new hj0(ModuleDescriptor.MODULE_VERSION, ModuleDescriptor.MODULE_VERSION, "25.5.0");
    }
}
