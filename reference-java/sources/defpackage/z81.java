package defpackage;

import android.text.TextUtils;
import com.alluka.keyflawx.auth.AuthConfig;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class z81 {
    public static final z81 AAWjF6fH;
    public static final z81 ADIKda;
    public static final z81 HFMOOd6dn;
    public static final z81 QVd7WzeM;
    public static final z81 UgSSdblux;
    public static final z81 ezDzCv6;
    public static final z81 l844Z;
    public static final z81 pCMOplmOO;
    public static final z81 ul9uLJUM;
    public final /* synthetic */ int f6rOkeW;
    public String whjgU;

    static {
        int i = 0;
        ezDzCv6 = new z81("ENABLED", i);
        ul9uLJUM = new z81("DISABLED", i);
        l844Z = new z81("DESTROYED", i);
        int i2 = 1;
        UgSSdblux = new z81("TINK", i2);
        HFMOOd6dn = new z81("CRUNCHY", i2);
        pCMOplmOO = new z81("NO_PREFIX", i2);
        int i3 = 2;
        ADIKda = new z81("SHA256", i3);
        AAWjF6fH = new z81("SHA384", i3);
        QVd7WzeM = new z81("SHA512", i3);
    }

    public z81(String str, as1 as1Var) {
        this.f6rOkeW = 4;
        this.whjgU = str;
    }

    public static void f6rOkeW(GLRender_lv1 lv1Var, zMijNvmXN zmijnvmxn) {
        String str = zmijnvmxn.f6rOkeW;
        if (str != null) {
            lv1Var.v1apS("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        lv1Var.v1apS("X-CRASHLYTICS-API-CLIENT-TYPE", AuthConfig.PLATFORM);
        lv1Var.v1apS("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.0");
        lv1Var.v1apS("Accept", "application/json");
        lv1Var.v1apS("X-CRASHLYTICS-DEVICE-MODEL", zmijnvmxn.whjgU);
        String str2 = zmijnvmxn.ezDzCv6;
        if (str2 != null) {
            lv1Var.v1apS("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = zmijnvmxn.ul9uLJUM;
        if (str3 != null) {
            lv1Var.v1apS("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = zmijnvmxn.l844Z.ezDzCv6().f6rOkeW;
        if (str4 != null) {
            lv1Var.v1apS("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap whjgU(zMijNvmXN zmijnvmxn) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", zmijnvmxn.pCMOplmOO);
        hashMap.put("display_version", zmijnvmxn.HFMOOd6dn);
        hashMap.put("source", Integer.toString(zmijnvmxn.ADIKda));
        String str = zmijnvmxn.UgSSdblux;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public String toString() {
        switch (this.f6rOkeW) {
            case 0:
                return this.whjgU;
            case 1:
                return this.whjgU;
            case 2:
                return this.whjgU;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ z81(String str, int i) {
        this.f6rOkeW = i;
        this.whjgU = str;
    }
}
