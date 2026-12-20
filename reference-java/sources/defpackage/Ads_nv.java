package defpackage;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Ads_nv {
    public final eu ezDzCv6;
    public final boolean l844Z;
    public final Executor ul9uLJUM;
    public final Application whjgU;
    public final AtomicReference UgSSdblux = new AtomicReference(new ArrayDeque());
    public final AtomicReference HFMOOd6dn = new AtomicReference(new ArrayDeque());
    public final AtomicReference pCMOplmOO = new AtomicReference(new ArrayDeque());
    public final AtomicReference ADIKda = new AtomicReference(new ArrayDeque());
    public final AtomicReference AAWjF6fH = new AtomicReference(new ArrayDeque());
    public final AtomicReference QVd7WzeM = new AtomicReference(new ArrayDeque());
    public final AtomicReference ETXmI = new AtomicReference(new ArrayDeque());
    public final AtomicReference f6rOkeW = new AtomicReference(null);

    public Ads_nv(Application application, Executor executor, eu euVar, boolean Ads_z) {
        this.l844Z = Ads_z;
        this.whjgU = application;
        this.ezDzCv6 = euVar;
        this.ul9uLJUM = executor;
    }

    public final void f6rOkeW(Queue queue, int i, int i2, String str) {
        Bundle bundle;
        Long l = (Long) queue.poll();
        if (l != null) {
            long currentTimeMillis = System.currentTimeMillis() - l.longValue();
            if (str != null) {
                i = i2;
            }
            AtomicReference atomicReference = this.QVd7WzeM;
            Queue queue2 = (Queue) atomicReference.get();
            eu euVar = this.ezDzCv6;
            Application application = euVar.f6rOkeW;
            hl1 ETXmI = em1.ETXmI();
            r11 ETXmI2 = e61.ETXmI();
            y21 ETXmI3 = p31.ETXmI();
            ETXmI3.whjgU();
            p31.wZgCypW((p31) ETXmI3.AAWjF6fH, i);
            if (str != null) {
                ETXmI3.whjgU();
                p31.yzolvGg((p31) ETXmI3.AAWjF6fH, str);
            }
            if (currentTimeMillis > 0) {
                ETXmI3.whjgU();
                p31.LyrUgTu((p31) ETXmI3.AAWjF6fH, currentTimeMillis);
            }
            p31 p31Var = (p31) ETXmI3.f6rOkeW();
            ETXmI2.whjgU();
            e61.VqSO4Lt((e61) ETXmI2.AAWjF6fH, p31Var);
            String str2 = euVar.l844Z;
            PackageInfo packageInfo = null;
            if (str2 == null) {
                try {
                    bundle = application.getPackageManager().getApplicationInfo(application.getPackageName(), Token.CATCH).metaData;
                } catch (PackageManager.NameNotFoundException unused) {
                    bundle = null;
                }
                if (bundle != null) {
                    euVar.l844Z = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
                }
                TextUtils.isEmpty(euVar.l844Z);
                str2 = euVar.l844Z;
            }
            if (str2 != null) {
                ETXmI2.whjgU();
                e61.LyrUgTu((e61) ETXmI2.AAWjF6fH, str2);
            }
            d51 d51Var = euVar.whjgU;
            if (d51Var == null) {
                e41 ETXmI4 = d51.ETXmI();
                ETXmI4.whjgU();
                d51.yzolvGg((d51) ETXmI4.AAWjF6fH);
                d51Var = (d51) ETXmI4.f6rOkeW();
                euVar.whjgU = d51Var;
            }
            ETXmI2.whjgU();
            e61.qLct9R1Ik((e61) ETXmI2.AAWjF6fH, d51Var);
            k21 k21Var = euVar.ul9uLJUM;
            if (k21Var == null) {
                w11 ETXmI5 = k21.ETXmI();
                int i3 = Build.VERSION.SDK_INT;
                ETXmI5.whjgU();
                k21.yzolvGg((k21) ETXmI5.AAWjF6fH, i3);
                String str3 = Build.MODEL;
                ETXmI5.whjgU();
                k21.LyrUgTu((k21) ETXmI5.AAWjF6fH);
                ETXmI5.whjgU();
                k21.K9OlLG((k21) ETXmI5.AAWjF6fH);
                String str4 = Build.VERSION.RELEASE;
                ETXmI5.whjgU();
                k21.wZgCypW((k21) ETXmI5.AAWjF6fH);
                k21Var = (k21) ETXmI5.f6rOkeW();
                euVar.ul9uLJUM = k21Var;
            }
            ETXmI2.whjgU();
            e61.K9OlLG((e61) ETXmI2.AAWjF6fH, k21Var);
            i11 i11Var = euVar.ezDzCv6;
            if (i11Var == null) {
                String packageName = application.getPackageName();
                try {
                    packageInfo = application.getPackageManager().getPackageInfo(packageName, 0);
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                if (packageInfo != null) {
                    y01 ETXmI6 = i11.ETXmI();
                    String l2 = Long.toString(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
                    ETXmI6.whjgU();
                    i11.LyrUgTu((i11) ETXmI6.AAWjF6fH, l2);
                    ETXmI6.whjgU();
                    i11.yzolvGg((i11) ETXmI6.AAWjF6fH, packageName);
                    euVar.ezDzCv6 = (i11) ETXmI6.f6rOkeW();
                }
                i11Var = euVar.ezDzCv6;
            }
            if (i11Var != null) {
                ETXmI2.whjgU();
                e61.wZgCypW((e61) ETXmI2.AAWjF6fH, i11Var);
            }
            String string = PreferenceManager.getDefaultSharedPreferences(application).getString("UMP_eids", "");
            if (string != null && !string.isEmpty()) {
                n30 n30Var = new n30(string);
                while (n30Var.hasNext()) {
                    String str5 = (String) n30Var.next();
                    ETXmI2.whjgU();
                    e61.yzolvGg((e61) ETXmI2.AAWjF6fH, str5);
                }
            }
            e61 e61Var = (e61) ETXmI2.f6rOkeW();
            ETXmI.whjgU();
            em1.yzolvGg((em1) ETXmI.AAWjF6fH, e61Var);
            long currentTimeMillis2 = System.currentTimeMillis();
            ETXmI.whjgU();
            em1.LyrUgTu((em1) ETXmI.AAWjF6fH, currentTimeMillis2);
            queue2.add((em1) ETXmI.f6rOkeW());
            if (this.l844Z) {
                ((ArrayDeque) this.ETXmI.get()).addAll((Collection) atomicReference.get());
            }
            this.ul9uLJUM.execute(new Net_uc(19, this));
        }
    }
}
