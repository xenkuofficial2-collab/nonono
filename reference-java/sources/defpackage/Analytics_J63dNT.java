package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_J63dNT implements LBGuNyY {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ Analytics_J63dNT(Object obj, int i, Object obj2) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
    }

    @Override // defpackage.LBGuNyY
    public final Object get() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        int i = this.f6rOkeW;
        boolean Ads_z = true;
        Object obj = this.ezDzCv6;
        Object obj2 = this.whjgU;
        switch (i) {
            case 0:
                Graphics_vIPEtc6 vipetc6 = (Graphics_vIPEtc6) obj2;
                FUSQDn fUSQDn = (FUSQDn) obj;
                l3RCqHWn l3rcqhwn = fUSQDn.UgSSdblux;
                t1 t1Var = new t1();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                Set<CWnn3LT3> set = fUSQDn.ezDzCv6;
                Set set2 = fUSQDn.HFMOOd6dn;
                for (CWnn3LT3 cWnn3LT3 : set) {
                    int i2 = cWnn3LT3.ezDzCv6;
                    int i3 = cWnn3LT3.whjgU;
                    boolean z2 = i2 == 0 ? Ads_z : false;
                    oOwmwT oowmwt = cWnn3LT3.f6rOkeW;
                    if (z2) {
                        if (i3 == 2) {
                            hashSet4.add(oowmwt);
                        } else {
                            hashSet.add(oowmwt);
                        }
                    } else if (i2 == 2) {
                        hashSet3.add(oowmwt);
                    } else if (i3 == 2) {
                        hashSet5.add(oowmwt);
                    } else {
                        hashSet2.add(oowmwt);
                    }
                    Ads_z = true;
                }
                if (!set2.isEmpty()) {
                    hashSet.add(oOwmwT.f6rOkeW(KwIWI2dbU.class));
                }
                t1Var.ADIKda = Collections.unmodifiableSet(hashSet);
                t1Var.AAWjF6fH = Collections.unmodifiableSet(hashSet2);
                t1Var.QVd7WzeM = Collections.unmodifiableSet(hashSet3);
                t1Var.ETXmI = Collections.unmodifiableSet(hashSet4);
                t1Var.yzolvGg = Collections.unmodifiableSet(hashSet5);
                t1Var.LyrUgTu = vipetc6;
                return l3rcqhwn.ezDzCv6(t1Var);
            case 1:
                return new CuTZic((Context) obj2, (String) obj);
            default:
                Analytics_xAHeaZ xaheaz = (Analytics_xAHeaZ) obj2;
                String ezDzCv6 = xaheaz.ezDzCv6();
                tiQf2Cx tiqf2cx = new tiQf2Cx();
                Context createDeviceProtectedStorageContext = ((Context) obj).createDeviceProtectedStorageContext();
                SharedPreferences sharedPreferences = createDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:".concat(ezDzCv6), 0);
                if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
                    Ads_z = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
                } else {
                    try {
                        PackageManager packageManager = createDeviceProtectedStorageContext.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(createDeviceProtectedStorageContext.getPackageName(), Token.CATCH)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                            Ads_z = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                tiqf2cx.f6rOkeW = Ads_z;
                return tiqf2cx;
        }
    }
}
