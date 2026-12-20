package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import com.alluka.keyflawx.auth.AuthConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class Ads_xn0 implements j10 {
    public final Context AAWjF6fH;
    public final HashSet ADIKda = new HashSet();
    public final gq QVd7WzeM;

    public Ads_xn0(Context context, gq gqVar) {
        this.AAWjF6fH = context;
        this.QVd7WzeM = gqVar;
    }

    @Override // defpackage.j10
    public final synchronized void Dvw0y(Ads_q90 q90Var) {
        if (q90Var.ADIKda != 3) {
            gq gqVar = this.QVd7WzeM;
            HashSet hashSet = this.ADIKda;
            synchronized (gqVar.ADIKda) {
                gqVar.yzolvGg.addAll(hashSet);
            }
        }
    }

    public final synchronized void f6rOkeW(HashSet hashSet) {
        HashSet hashSet2 = this.ADIKda;
        hashSet2.clear();
        hashSet2.addAll(hashSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle whjgU() {
        String str;
        Bundle bundle;
        int identifier;
        boolean Ads_z;
        int i;
        Bundle bundle2;
        gq gqVar = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        gqVar.getClass();
        HashSet hashSet = new HashSet();
        synchronized (gqVar.ADIKda) {
            HashSet hashSet2 = gqVar.yzolvGg;
            hashSet.addAll(hashSet2);
            hashSet2.clear();
        }
        Bundle bundle3 = new Bundle();
        fq fqVar = gqVar.ETXmI;
        MediaCodec_khwFzL khwfzl = gqVar.QVd7WzeM;
        synchronized (khwfzl) {
            str = (String) khwfzl.QVd7WzeM;
        }
        synchronized (fqVar.UgSSdblux) {
            try {
                bundle = new Bundle();
                if (!fqVar.ADIKda.rGxYDgGQl()) {
                    bundle.putString("session_id", fqVar.pCMOplmOO);
                }
                bundle.putLong("basets", fqVar.whjgU);
                bundle.putLong("currts", fqVar.f6rOkeW);
                bundle.putString("seq_num", str);
                bundle.putInt("preqs", fqVar.ezDzCv6);
                bundle.putInt("preqs_in_session", fqVar.ul9uLJUM);
                bundle.putLong("time_in_session", fqVar.l844Z);
                bundle.putInt("pclick", fqVar.AAWjF6fH);
                bundle.putInt("pimp", fqVar.QVd7WzeM);
                Object obj = vsGKLV7.f6rOkeW;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                identifier = context.getResources().getIdentifier("Theme.Translucent", "style", AuthConfig.PLATFORM);
            } catch (PackageManager.NameNotFoundException unused) {
                int i2 = s90.whjgU;
                s90.HFMOOd6dn("Fail to fetch AdActivity theme");
                s90.UgSSdblux("Please set theme Ads_of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
            } finally {
            }
            if (identifier == 0) {
                int i3 = s90.whjgU;
                s90.UgSSdblux("Please set theme Ads_of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
            } else {
                if (identifier == context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.google.android.gms.ads.AdActivity"), 0).theme) {
                    Ads_z = true;
                    bundle.putBoolean("support_transparent_background", Ads_z);
                    synchronized (fqVar.UgSSdblux) {
                        i = fqVar.ETXmI;
                    }
                    bundle.putInt("consent_form_action_identifier", i);
                } else {
                    int i4 = s90.whjgU;
                    s90.UgSSdblux("Please set theme Ads_of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                }
            }
            Ads_z = false;
            bundle.putBoolean("support_transparent_background", Ads_z);
            synchronized (fqVar.UgSSdblux) {
            }
        }
        bundle3.putBundle("app", bundle);
        Bundle bundle4 = new Bundle();
        Iterator it = gqVar.LyrUgTu.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            Analytics_hLre3N.K9OlLG();
            return null;
        }
        bundle3.putBundle("slots", bundle4);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            bq bqVar = (bq) it2.next();
            synchronized (bqVar.ul9uLJUM) {
                try {
                    bundle2 = new Bundle();
                    bundle2.putString("seq_num", bqVar.l844Z);
                    bundle2.putString("slotid", bqVar.UgSSdblux);
                    bundle2.putBoolean("ismediation", false);
                    bundle2.putLong("treq", bqVar.AAWjF6fH);
                    bundle2.putLong("tresponse", bqVar.QVd7WzeM);
                    bundle2.putLong("timp", bqVar.HFMOOd6dn);
                    bundle2.putLong("tload", bqVar.pCMOplmOO);
                    bundle2.putLong("pcc", bqVar.ADIKda);
                    bundle2.putLong("tfetch", -1L);
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    Iterator it3 = bqVar.ezDzCv6.iterator();
                    while (it3.hasNext()) {
                        aq aqVar = (aq) it3.next();
                        aqVar.getClass();
                        Bundle bundle5 = new Bundle();
                        bundle5.putLong("topen", aqVar.f6rOkeW);
                        bundle5.putLong("tclose", aqVar.whjgU);
                        arrayList2.add(bundle5);
                    }
                    bundle2.putParcelableArrayList("tclick", arrayList2);
                } finally {
                }
            }
            arrayList.add(bundle2);
        }
        bundle3.putParcelableArrayList("ads", arrayList);
        f6rOkeW(hashSet);
        return bundle3;
    }
}
