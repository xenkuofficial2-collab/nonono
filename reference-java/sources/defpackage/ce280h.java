package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public final class ce280h {
    public static final w70 ul9uLJUM = w70.O6GpiiET(4, "IABTCF_TCString", "IABGPP_HDR_GppString", "IABGPP_GppSID", "IABUSPrivacy_String");
    public final HashSet ezDzCv6;
    public final Application f6rOkeW;
    public final SharedPreferences whjgU;

    public ce280h(Application application) {
        this.f6rOkeW = application;
        SharedPreferences sharedPreferences = application.getSharedPreferences("__GOOGLE_FUNDING_CHOICE_SDK_INTERNAL__", 0);
        this.whjgU = sharedPreferences;
        this.ezDzCv6 = new HashSet(sharedPreferences.getStringSet("written_values", Collections.EMPTY_SET));
    }

    public final HashMap f6rOkeW() {
        String str;
        Set<String> stringSet = this.whjgU.getStringSet("stored_info", e90.rGxYDgGQl);
        if (stringSet.isEmpty()) {
            stringSet = ul9uLJUM;
        }
        HashMap hashMap = new HashMap();
        for (String str2 : stringSet) {
            Application application = this.f6rOkeW;
            pw rj2oTU = EffectDef_z3JbSK.rj2oTU(application, str2);
            if (rj2oTU == null) {
                "Fetching request info: failed for key: ".concat(String.valueOf(str2));
            } else {
                Object obj = application.getSharedPreferences(rj2oTU.ADIKda, 0).getAll().get(rj2oTU.AAWjF6fH);
                if (obj == null) {
                    "Stored info not exists: ".concat(String.valueOf(str2));
                } else {
                    if (obj instanceof Boolean) {
                        str = true != ((Boolean) obj).booleanValue() ? "0" : "1";
                    } else if (obj instanceof Number) {
                        str = obj.toString();
                    } else if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        "Failed to fetch stored info: ".concat(String.valueOf(str2));
                    }
                    hashMap.put(str2, str);
                }
            }
        }
        return hashMap;
    }
}
