package defpackage;

import android.app.ActivityOptions;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import org.mozilla.javascript.Parser;

/* loaded from: classes.dex */
public final class rDW3mB {
    public final /* synthetic */ UI_tFO73nW pCMOplmOO;
    public final HashMap f6rOkeW = new HashMap();
    public final HashMap whjgU = new HashMap();
    public final HashMap ezDzCv6 = new HashMap();
    public ArrayList ul9uLJUM = new ArrayList();
    public final transient HashMap l844Z = new HashMap();
    public final HashMap UgSSdblux = new HashMap();
    public final Bundle HFMOOd6dn = new Bundle();

    public rDW3mB(UI_tFO73nW tfo73nw) {
        this.pCMOplmOO = tfo73nw;
    }

    public final void ezDzCv6(String str) {
        HashMap hashMap = this.whjgU;
        if (((Integer) hashMap.get(str)) != null) {
            return;
        }
        int l844Z = JBbjfPGY0.ADIKda.l844Z(2147418112);
        while (true) {
            int i = l844Z + Parser.ARGC_LIMIT;
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap2 = this.f6rOkeW;
            if (!hashMap2.containsKey(valueOf)) {
                hashMap2.put(Integer.valueOf(i), str);
                hashMap.put(str, Integer.valueOf(i));
                return;
            }
            l844Z = JBbjfPGY0.ADIKda.l844Z(2147418112);
        }
    }

    public final boolean f6rOkeW(int i, int i2, Intent intent) {
        String str = (String) this.f6rOkeW.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        I4gUKVwnF i4gUKVwnF = (I4gUKVwnF) this.l844Z.get(str);
        if (i4gUKVwnF != null) {
            Rkbbp rkbbp = i4gUKVwnF.f6rOkeW;
            if (this.ul9uLJUM.contains(str)) {
                rkbbp.whjgU(i4gUKVwnF.whjgU.jFnKp(intent, i2));
                this.ul9uLJUM.remove(str);
                return true;
            }
        }
        this.UgSSdblux.remove(str);
        this.HFMOOd6dn.putParcelable(str, new DataModel_s9gho(intent, i2));
        return true;
    }

    public final void ul9uLJUM(String str) {
        Integer num;
        if (!this.ul9uLJUM.contains(str) && (num = (Integer) this.whjgU.remove(str)) != null) {
            this.f6rOkeW.remove(num);
        }
        this.l844Z.remove(str);
        HashMap hashMap = this.UgSSdblux;
        if (hashMap.containsKey(str)) {
            Objects.toString(hashMap.get(str));
            hashMap.remove(str);
        }
        Bundle bundle = this.HFMOOd6dn;
        if (bundle.containsKey(str)) {
            Objects.toString(bundle.getParcelable(str));
            bundle.remove(str);
        }
        HashMap hashMap2 = this.ezDzCv6;
        zWUok zwuok = (zWUok) hashMap2.get(str);
        if (zwuok != null) {
            ArrayList arrayList = zwuok.whjgU;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                zwuok.f6rOkeW.UgSSdblux((XKOUBzeFB) obj);
            }
            arrayList.clear();
            hashMap2.remove(str);
        }
    }

    public final void whjgU(int i, EffectDef_uz uzVar, Object obj, UI_UCRH6ME ucrh6me) {
        Bundle bundle;
        int i2;
        UI_tFO73nW tfo73nw = this.pCMOplmOO;
        UI_ld9AgrP2i wDcZsq = uzVar.wDcZsq(tfo73nw, obj);
        if (wDcZsq != null) {
            new Handler(Looper.getMainLooper()).post(new UI_ddjPYwV(this, i, wDcZsq, 1));
            return;
        }
        Intent wZgCypW = uzVar.wZgCypW(tfo73nw, obj);
        if (wZgCypW.getExtras() != null && wZgCypW.getExtras().getClassLoader() == null) {
            wZgCypW.setExtrasClassLoader(tfo73nw.getClassLoader());
        }
        if (wZgCypW.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = wZgCypW.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            wZgCypW.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = ucrh6me != null ? ((ActivityOptions) ucrh6me.AAWjF6fH).toBundle() : null;
        }
        Bundle bundle2 = bundle;
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(wZgCypW.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(wZgCypW.getAction())) {
                tfo73nw.startActivityForResult(wZgCypW, i, bundle2);
                return;
            }
            DataModel_dJDuY7 djduy7 = (DataModel_dJDuY7) wZgCypW.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i2 = i;
            } catch (IntentSender.SendIntentException e) {
                e = e;
                i2 = i;
            }
            try {
                tfo73nw.startIntentSenderForResult(djduy7.ADIKda, i2, djduy7.AAWjF6fH, djduy7.QVd7WzeM, djduy7.ETXmI, 0, bundle2);
                return;
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                new Handler(Looper.getMainLooper()).post(new UI_ddjPYwV(this, i2, e, 2));
                return;
            }
        }
        String[] stringArrayExtra = wZgCypW.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < stringArrayExtra.length; i3++) {
            if (TextUtils.isEmpty(stringArrayExtra[i3])) {
                Analytics_hLre3N.wZgCypW(H6OWkXZ5h.rGxYDgGQl(Arrays.toString(stringArrayExtra), " must not contain null or empty values", new StringBuilder("Permission request for permissions ")));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr[i4] = stringArrayExtra[i5];
                    i4++;
                }
            }
        }
        tfo73nw.requestPermissions(stringArrayExtra, i);
    }
}
