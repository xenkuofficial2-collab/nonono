package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public final class QWwQGN implements KOOxifL3 {
    public final int HFMOOd6dn;
    public final Lavgh UgSSdblux;
    public final Context ezDzCv6;
    public final g6 f6rOkeW;
    public final Lavgh l844Z;
    public final URL ul9uLJUM;
    public final ConnectivityManager whjgU;

    public QWwQGN(Context context, Lavgh lavgh, Lavgh lavgh2) {
        Slu6Pq35 slu6Pq35 = new Slu6Pq35();
        WEQaZ41 wEQaZ41 = WEQaZ41.f6rOkeW;
        slu6Pq35.f6rOkeW(Nezs3kiAQ.class, wEQaZ41);
        slu6Pq35.f6rOkeW(Vzlkr.class, wEQaZ41);
        wXRZTxTfs wxrztxtfs = wXRZTxTfs.f6rOkeW;
        slu6Pq35.f6rOkeW(NN2pxjFT.class, wxrztxtfs);
        slu6Pq35.f6rOkeW(H4w0zFX.class, wxrztxtfs);
        clDFfEU1 cldffeu1 = clDFfEU1.f6rOkeW;
        slu6Pq35.f6rOkeW(YlAnCn6.class, cldffeu1);
        slu6Pq35.f6rOkeW(quPEnPcJn.class, cldffeu1);
        Le3hIKSTq le3hIKSTq = Le3hIKSTq.f6rOkeW;
        slu6Pq35.f6rOkeW(dCAMuuh.class, le3hIKSTq);
        slu6Pq35.f6rOkeW(nj08KjS.class, le3hIKSTq);
        Fcz6BpU8a fcz6BpU8a = Fcz6BpU8a.f6rOkeW;
        slu6Pq35.f6rOkeW(fMzo45.class, fcz6BpU8a);
        slu6Pq35.f6rOkeW(OSqczYR.class, fcz6BpU8a);
        KjVwLKTC kjVwLKTC = KjVwLKTC.f6rOkeW;
        slu6Pq35.f6rOkeW(T0eI1c.class, kjVwLKTC);
        slu6Pq35.f6rOkeW(RKdSrAPkp.class, kjVwLKTC);
        iQOLLgM iqollgm = iQOLLgM.f6rOkeW;
        slu6Pq35.f6rOkeW(OZX9p.class, iqollgm);
        slu6Pq35.f6rOkeW(xWF2F.class, iqollgm);
        kkvQK kkvqk = kkvQK.f6rOkeW;
        slu6Pq35.f6rOkeW(zEdWcx1Ux.class, kkvqk);
        slu6Pq35.f6rOkeW(dsYFH.class, kkvqk);
        sP7xZ sp7xz = sP7xZ.f6rOkeW;
        slu6Pq35.f6rOkeW(HDunr.class, sp7xz);
        slu6Pq35.f6rOkeW(ZXbwcl2.class, sp7xz);
        ZG0BQX0B zg0bqx0b = ZG0BQX0B.f6rOkeW;
        slu6Pq35.f6rOkeW(gZ6aPMzA.class, zg0bqx0b);
        slu6Pq35.f6rOkeW(ZlDME.class, zg0bqx0b);
        slu6Pq35.ul9uLJUM = true;
        this.f6rOkeW = new g6(9, slu6Pq35);
        this.ezDzCv6 = context;
        this.whjgU = (ConnectivityManager) context.getSystemService("connectivity");
        this.ul9uLJUM = whjgU(XPtua.ezDzCv6);
        this.l844Z = lavgh2;
        this.UgSSdblux = lavgh;
        this.HFMOOd6dn = 130000;
    }

    public static URL whjgU(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(lwH0w.ETXmI("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a8, code lost:
    
        if (((defpackage.j7hEA) defpackage.j7hEA.ADIKda.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kaS2GEz f6rOkeW(kaS2GEz kas2gez) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.whjgU.getActiveNetworkInfo();
        wCoRN ezDzCv6 = kas2gez.ezDzCv6();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) ezDzCv6.VqSO4Lt;
        if (hashMap2 == null) {
            Analytics_xd5R7wH.UgSSdblux("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap2.put("sdk-version", String.valueOf(i));
        ezDzCv6.ul9uLJUM("model", Build.MODEL);
        ezDzCv6.ul9uLJUM("hardware", Build.HARDWARE);
        ezDzCv6.ul9uLJUM("device", Build.DEVICE);
        ezDzCv6.ul9uLJUM("product", Build.PRODUCT);
        ezDzCv6.ul9uLJUM("os-uild", Build.ID);
        ezDzCv6.ul9uLJUM("manufacturer", Build.MANUFACTURER);
        ezDzCv6.ul9uLJUM("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap hashMap3 = (HashMap) ezDzCv6.VqSO4Lt;
        if (hashMap3 == null) {
            Analytics_xd5R7wH.UgSSdblux("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = IbUSLwg.ADIKda;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) ezDzCv6.VqSO4Lt;
        if (hashMap4 == null) {
            Analytics_xd5R7wH.UgSSdblux("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = j7hEA.ADIKda;
                subtype = 100;
            }
            hashMap = (HashMap) ezDzCv6.VqSO4Lt;
            if (hashMap != null) {
                Analytics_xd5R7wH.UgSSdblux("Property \"autoMetadata\" has not been set");
                return null;
            }
            hashMap.put("mobile-subtype", String.valueOf(subtype));
            ezDzCv6.ul9uLJUM("country", Locale.getDefault().getCountry());
            ezDzCv6.ul9uLJUM("locale", Locale.getDefault().getLanguage());
            Context context = this.ezDzCv6;
            String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (simOperator == null) {
                simOperator = "";
            }
            ezDzCv6.ul9uLJUM("mcc_mnc", simOperator);
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            }
            ezDzCv6.ul9uLJUM("application_build", Integer.toString(i2));
            return ezDzCv6.l844Z();
        }
        SparseArray sparseArray3 = j7hEA.ADIKda;
        subtype = 0;
        hashMap = (HashMap) ezDzCv6.VqSO4Lt;
        if (hashMap != null) {
        }
    }
}
