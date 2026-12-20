package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class DsgP5lr {
    public final Ads_VXsn68o f6rOkeW;

    public DsgP5lr(Ads_VXsn68o vXsn68o) {
        this.f6rOkeW = vXsn68o;
    }

    public final void f6rOkeW(gKPYI gkpyi) {
        Ads_VXsn68o vXsn68o = this.f6rOkeW;
        HashSet<c8rb4gT> hashSet = gkpyi.f6rOkeW;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(hashSet, 10));
        for (c8rb4gT c8rb4gt : hashSet) {
            String str = ((WcVjs) c8rb4gt).whjgU;
            WcVjs wcVjs = (WcVjs) c8rb4gt;
            String str2 = wcVjs.ul9uLJUM;
            String str3 = wcVjs.l844Z;
            String str4 = wcVjs.ezDzCv6;
            long j = wcVjs.UgSSdblux;
            g6 g6Var = Lzzkzwr.f6rOkeW;
            if (str3.length() > 256) {
                str3 = str3.substring(0, 256);
            }
            arrayList.add(new c42eB63W8(str, str2, str3, str4, j));
        }
        synchronized (((bz8BEpgZV) vXsn68o.LyrUgTu)) {
            try {
                if (((bz8BEpgZV) vXsn68o.LyrUgTu).whjgU(arrayList)) {
                    ((oTeQW) ((UI_un0) vXsn68o.QVd7WzeM).QVd7WzeM).f6rOkeW(new Graphics_gSRIzyH7(vXsn68o, 25, ((bz8BEpgZV) vXsn68o.LyrUgTu).f6rOkeW()));
                }
            } finally {
            }
        }
        Log.isLoggable("FirebaseCrashlytics", 3);
    }
}
