package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import defpackage.Pb4JcqXq;
import defpackage.cshJSvMn;
import defpackage.k3;
import defpackage.pm;
import defpackage.s90;
import defpackage.t1;

/* loaded from: classes2.dex */
public final class AdActivity extends Activity {
    public pm ADIKda;

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.EqMcJppq(i, i2, intent);
            }
        } catch (Exception e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                if (!pmVar.ezDzCv6()) {
                    return;
                }
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        super.onBackPressed();
        try {
            pm pmVar2 = this.ADIKda;
            if (pmVar2 != null) {
                pmVar2.ETXmI();
            }
        } catch (RemoteException e2) {
            s90.ADIKda(e2, "#007 Could not call remote method.");
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.bZnQgG(new Pb4JcqXq(configuration));
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s90.ezDzCv6("AdActivity onCreate");
        t1 t1Var = k3.HFMOOd6dn.whjgU;
        t1Var.getClass();
        cshJSvMn cshjsvmn = new cshJSvMn(t1Var, this);
        Intent intent = getIntent();
        boolean z = false;
        if (intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            z = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        } else {
            s90.ul9uLJUM("useClientJar flag not found in activity intent extras.");
        }
        pm pmVar = (pm) cshjsvmn.ul9uLJUM(this, z);
        this.ADIKda = pmVar;
        if (pmVar == null) {
            s90.ADIKda(null, "#007 Could not call remote method.");
            finish();
            return;
        }
        try {
            pmVar.DVehOvVpO(bundle);
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        s90.ezDzCv6("AdActivity onDestroy");
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.CaRhJh1();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        s90.ezDzCv6("AdActivity onPause");
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.ADIKda();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.iOwM6EM(i, strArr, iArr);
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        s90.ezDzCv6("AdActivity onRestart");
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.HFMOOd6dn();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        s90.ezDzCv6("AdActivity onResume");
        super.onResume();
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.pCMOplmOO();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.XONlhL95(bundle);
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        s90.ezDzCv6("AdActivity onStart");
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.AAWjF6fH();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        s90.ezDzCv6("AdActivity onStop");
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.JDp16();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            pm pmVar = this.ADIKda;
            if (pmVar != null) {
                pmVar.whjgU();
            }
        } catch (RemoteException e) {
            s90.ADIKda(e, "#007 Could not call remote method.");
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        pm pmVar = this.ADIKda;
        if (pmVar != null) {
            try {
                pmVar.OOSfM96gc();
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view) {
        super.setContentView(view);
        pm pmVar = this.ADIKda;
        if (pmVar != null) {
            try {
                pmVar.OOSfM96gc();
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        pm pmVar = this.ADIKda;
        if (pmVar != null) {
            try {
                pmVar.OOSfM96gc();
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
    }
}
