package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class N25g76bub {
    public static final fa1 ezDzCv6 = new fa1("SplitInstallInfoProvider");
    public final Context f6rOkeW;
    public final String whjgU;

    public N25g76bub(Context context) {
        this.f6rOkeW = context;
        this.whjgU = context.getPackageName();
    }

    public final HashSet f6rOkeW() {
        PackageInfo packageInfo;
        fa1 fa1Var = ezDzCv6;
        try {
            packageInfo = this.f6rOkeW.getPackageManager().getPackageInfo(this.whjgU, Token.CATCH);
        } catch (PackageManager.NameNotFoundException unused) {
            fa1Var.whjgU("App Net_is not found in PackageManager", new Object[0]);
            packageInfo = null;
        }
        if (packageInfo == null || packageInfo.applicationInfo == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        Bundle bundle = packageInfo.applicationInfo.metaData;
        HashSet hashSet2 = new HashSet();
        if (bundle != null) {
            String string = bundle.getString("com.android.dynamic.apk.fused.modules");
            if (string == null || string.isEmpty()) {
                fa1Var.f6rOkeW("App has Ads_no fused modules.", new Object[0]);
            } else {
                Collections.addAll(hashSet2, string.split(",", -1));
                hashSet2.remove("");
                hashSet2.remove("base");
            }
        }
        String[] strArr = packageInfo.splitNames;
        if (strArr != null) {
            fa1Var.f6rOkeW("Adding splits from package manager: %s", Arrays.toString(strArr));
            Collections.addAll(hashSet2, strArr);
        } else {
            fa1Var.f6rOkeW("No splits are found or app cannot be found in package manager.", new Object[0]);
        }
        if (EfNTs5gI6.f6rOkeW.get() != null) {
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!str.startsWith("config.") && !str.contains(".config.")) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }
}
