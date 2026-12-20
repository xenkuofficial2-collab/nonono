package defpackage;

import android.content.Context;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class GmKBXCKW {
    public static final ConcurrentHashMap f6rOkeW = new ConcurrentHashMap();

    public static String ezDzCv6(Context context, String str, int i, String str2) {
        str.getClass();
        str2.getClass();
        return whjgU((F0yS3cLy) PoseTrack_K8n3KsAeC.f6rOkeW.get(str), i, str2, new YE3WO(context, 5));
    }

    public static boolean f6rOkeW(Context context, String str) {
        Boolean valueOf;
        str.getClass();
        ConcurrentHashMap concurrentHashMap = f6rOkeW;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            F0yS3cLy f0yS3cLy = (F0yS3cLy) PoseTrack_K8n3KsAeC.f6rOkeW.get(str);
            if (f0yS3cLy == null) {
                valueOf = Boolean.FALSE;
            } else {
                valueOf = Boolean.valueOf(whjgU(f0yS3cLy, 0, "x", new YE3WO(context, 6)) == null);
            }
            Object putIfAbsent = concurrentHashMap.putIfAbsent(str, valueOf);
            obj = putIfAbsent == null ? valueOf : putIfAbsent;
        }
        return ((Boolean) obj).booleanValue();
    }

    public static String whjgU(F0yS3cLy f0yS3cLy, int i, String str, dLG4I dlg4i) {
        String str2;
        Object qTFpCLH;
        str.getClass();
        if (f0yS3cLy != null && (str2 = (String) BVWVeKmIb.rhcemTaC(f0yS3cLy.f6rOkeW, i)) != null) {
            try {
                byte[] bArr = VPJTV.f6rOkeW;
                byte[] decode = Base64.getDecoder().decode(str2);
                decode.getClass();
                qTFpCLH = VPJTV.f6rOkeW(decode);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            oaLkD oalkd = (oaLkD) qTFpCLH;
            if (oalkd != null) {
                return (String) dlg4i.invoke(oalkd);
            }
        }
        return str;
    }
}
