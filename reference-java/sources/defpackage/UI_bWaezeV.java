package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class UI_bWaezeV implements Runnable {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ UI_bWaezeV(Object obj, Object obj2, int i, Object obj3, int i2) {
        this.ADIKda = i2;
        this.yzolvGg = obj;
        this.AAWjF6fH = obj2;
        this.ETXmI = i;
        this.QVd7WzeM = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        Object obj = this.QVd7WzeM;
        int i2 = this.ETXmI;
        Object obj2 = this.AAWjF6fH;
        Object obj3 = this.yzolvGg;
        switch (i) {
            case 0:
                String str = (String) obj2;
                j3 j3Var = (j3) ((tdjJqA9) ((bwXgxUG) obj3).ETXmI).ezDzCv6.remove(str);
                if (j3Var == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("targetPackage", str);
                bundle.putInt("errorCode", i2);
                bundle.putString("errorMessage", (String) obj);
                j3Var.whjgU.BeCsUfuE(bundle);
                return;
            case 1:
                HashMap hashMap = new HashMap();
                hashMap.put("event", "precacheComplete");
                hashMap.put("src", (String) obj2);
                hashMap.put("cachedSrc", (String) obj);
                hashMap.put("totalBytes", Integer.toString(i2));
                ((cs) obj3).rj2oTU(hashMap);
                return;
            case 2:
                ((Graphics_xt) obj3).efpUr((View) obj2, (zo) obj, i2 - 1);
                return;
            case 3:
                v11 v11Var = (v11) obj3;
                q11 q11Var = (q11) obj2;
                Billing_jm jmVar = (Billing_jm) obj;
                String str2 = v11Var.whjgU;
                try {
                    Ads_zlwsdO zlwsdo = v11Var.f6rOkeW;
                    if (zlwsdo == null) {
                        throw null;
                    }
                    l11 l11Var = (l11) zlwsdo.qLct9R1Ik;
                    if (l11Var == null) {
                        return;
                    }
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("callerPackage", str2);
                    bundle2.putInt("displayMode", i2);
                    String str3 = q11Var.f6rOkeW;
                    if (!v11.whjgU(str3)) {
                        str3.getClass();
                        bundle2.putString("sessionToken", str3.trim());
                    }
                    String str4 = q11Var.whjgU;
                    if (!v11.whjgU(str4)) {
                        str4.getClass();
                        bundle2.putString("appId", str4.trim());
                    }
                    u11 u11Var = new u11(v11Var, jmVar);
                    h11 h11Var = (h11) l11Var;
                    Parcel ZcicS = h11Var.ZcicS();
                    o8.ezDzCv6(ZcicS, bundle2);
                    o8.l844Z(ZcicS, u11Var);
                    h11Var.MknLd6D(ZcicS, 3);
                    return;
                } catch (RemoteException e) {
                    v11.ezDzCv6.ul9uLJUM(e, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(i2), str2);
                    return;
                }
            default:
                Runnable runnable = (Runnable) obj;
                j3 j3Var2 = (j3) ((tdjJqA9) obj3).ezDzCv6.get((String) obj2);
                if (j3Var2 == null || !j3Var2.f6rOkeW(i2) || runnable == null) {
                    return;
                }
                runnable.run();
                return;
        }
    }

    public /* synthetic */ UI_bWaezeV(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.ADIKda = i2;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = i;
        this.yzolvGg = obj;
    }
}
