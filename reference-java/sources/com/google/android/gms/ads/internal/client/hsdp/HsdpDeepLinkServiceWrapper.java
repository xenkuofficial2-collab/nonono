package com.google.android.gms.ads.internal.client.hsdp;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkServiceFactory;
import defpackage.FuAjQFs3g;
import defpackage.HJc7q6;
import defpackage.PXDHu;
import defpackage.Pb4JcqXq;
import defpackage.UCRH6ME;
import defpackage.b12;
import defpackage.bn;
import defpackage.dbfut;
import defpackage.dn;
import defpackage.g5;
import defpackage.ht0;
import defpackage.nHZlb84;
import defpackage.p54LN8d;
import defpackage.pz;
import defpackage.rg0;
import defpackage.s90;
import defpackage.tc;
import defpackage.tdjJqA9;
import defpackage.v22;
import defpackage.v6Dte1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class HsdpDeepLinkServiceWrapper extends v6Dte1 {
    public dn AAWjF6fH;
    public dn ADIKda;
    public HJc7q6 QVd7WzeM;

    public HsdpDeepLinkServiceWrapper() {
        super("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
    }

    @Override // defpackage.tIomBPYCO
    public void endSession(PXDHu pXDHu, String str) {
        Throwable th;
        Context context;
        try {
            context = (Context) Pb4JcqXq.VyNX2(pXDHu);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (this.QVd7WzeM == null) {
                        this.QVd7WzeM = HsdpDeepLinkServiceFactory.create(context);
                    }
                    ((FuAjQFs3g) this.QVd7WzeM).f6rOkeW(str);
                } catch (Throwable th2) {
                    th = th2;
                    kwUGX(context, th, "endSession");
                }
            }
        } catch (Throwable th3) {
            th = th3;
            context = null;
        }
    }

    public final void kwUGX(Context context, Throwable th, String str) {
        if (context == null) {
            "Context is null, unable to report exception for method: ".concat(str);
            s90.l844Z();
            return;
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(tc.QENyu4)).booleanValue()) {
            if (this.AAWjF6fH == null) {
                this.AAWjF6fH = bn.ADIKda(context);
            }
            this.AAWjF6fH.AAWjF6fH("HsdpDeepLinkServiceWrapperUnsampled.".concat(str), th);
        } else {
            if (this.ADIKda == null) {
                this.ADIKda = bn.HFMOOd6dn(context);
            }
            this.ADIKda.AAWjF6fH("HsdpDeepLinkServiceWrapper.".concat(str), th);
        }
    }

    @Override // defpackage.tIomBPYCO
    public void open(PXDHu pXDHu, String str, String str2, Bundle bundle, boolean z, dbfut dbfutVar) {
        Throwable th;
        Context context;
        try {
            context = (Context) Pb4JcqXq.VyNX2(pXDHu);
            if (context != null) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (this.QVd7WzeM == null) {
                        this.QVd7WzeM = HsdpDeepLinkServiceFactory.create(context);
                    }
                    HJc7q6 hJc7q6 = this.QVd7WzeM;
                    HashMap RJNeFuOXC = p54LN8d.RJNeFuOXC(bundle);
                    if (str2 == null) {
                        str2 = "";
                    }
                    ((FuAjQFs3g) hJc7q6).whjgU(str, str2, new rg0(this, dbfutVar), RJNeFuOXC, z);
                } catch (Throwable th2) {
                    th = th2;
                    kwUGX(context, th, "open");
                }
            }
        } catch (Throwable th3) {
            th = th3;
            context = null;
        }
    }

    @Override // defpackage.tIomBPYCO
    public void prewarm(PXDHu pXDHu, List<Bundle> list, nHZlb84 nhzlb84) {
        Throwable th;
        Context context = null;
        try {
            Context context2 = (Context) Pb4JcqXq.VyNX2(pXDHu);
            if (context2 == null) {
                return;
            }
            try {
                if (this.QVd7WzeM == null) {
                    this.QVd7WzeM = HsdpDeepLinkServiceFactory.create(context2);
                }
                HJc7q6 hJc7q6 = this.QVd7WzeM;
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (Bundle bundle : list) {
                        String string = bundle.getString("targetPackage");
                        if (!TextUtils.isEmpty(string)) {
                            IBinder binder = bundle.getBinder("window_token");
                            String string2 = bundle.getString("referrer");
                            HashMap RJNeFuOXC = p54LN8d.RJNeFuOXC(bundle.getBundle("extra_query_params"));
                            if (Collections.EMPTY_MAP == null) {
                                throw new NullPointerException("Null extraQueryParams");
                            }
                            if (string == null) {
                                throw new NullPointerException("Null targetAppPackageName");
                            }
                            if (string2 == null) {
                                string2 = null;
                            }
                            if (binder == null) {
                                binder = null;
                            }
                            if (string2 == null) {
                                StringBuilder sb = new StringBuilder();
                                if (string2 == null) {
                                    sb.append(" referrer");
                                }
                                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                            }
                            arrayList.add(new pz(string, string2, RJNeFuOXC, binder));
                        }
                    }
                }
                UCRH6ME ucrh6me = new UCRH6ME(this, 19, nhzlb84);
                tdjJqA9 tdjjqa9 = (tdjJqA9) ((b12) ((ht0) ((FuAjQFs3g) hJc7q6).UgSSdblux).f6rOkeW());
                tdjjqa9.getClass();
                tdjjqa9.whjgU.ETXmI(new v22(4, tdjjqa9, arrayList, ucrh6me));
            } catch (Throwable th2) {
                th = th2;
                context = context2;
                kwUGX(context, th, "prewarm");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
