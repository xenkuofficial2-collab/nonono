package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class np {
    public final Context ezDzCv6;
    public final WorkMgr_kKz4q ul9uLJUM;
    public final HashMap f6rOkeW = new HashMap();
    public final ArrayList whjgU = new ArrayList();

    public np(Context context, WorkMgr_kKz4q kkz4q) {
        this.ezDzCv6 = context;
        this.ul9uLJUM = kkz4q;
    }

    public final synchronized void f6rOkeW(String str) {
        try {
            HashMap hashMap = this.f6rOkeW;
            if (hashMap.containsKey(str)) {
                return;
            }
            boolean equals = Objects.equals(str, "__default__");
            Context context = this.ezDzCv6;
            SharedPreferences defaultSharedPreferences = equals ? PreferenceManager.getDefaultSharedPreferences(context) : context.getSharedPreferences(str, 0);
            kj kjVar = new kj(this, str);
            hashMap.put(str, kjVar);
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(kjVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
