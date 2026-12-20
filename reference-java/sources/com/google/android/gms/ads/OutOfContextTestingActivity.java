package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.LinearLayout;
import com.eureka.keytools.R;
import defpackage.DURXKHJ;
import defpackage.Pb4JcqXq;
import defpackage.k3;
import defpackage.nj;
import defpackage.o60;
import defpackage.t1;

/* loaded from: classes.dex */
public final class OutOfContextTestingActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        t1 t1Var = k3.HFMOOd6dn.whjgU;
        nj njVar = new nj();
        t1Var.getClass();
        o60 o60Var = (o60) new DURXKHJ(t1Var, this, njVar).ul9uLJUM(this, false);
        if (o60Var == null) {
            finish();
            return;
        }
        setContentView(R.layout.admob_empty_layout);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("adUnit");
        if (stringExtra == null) {
            finish();
            return;
        }
        try {
            o60Var.ElQwYHj(stringExtra, new Pb4JcqXq(this), new Pb4JcqXq(linearLayout));
        } catch (RemoteException unused) {
            finish();
        }
    }
}
