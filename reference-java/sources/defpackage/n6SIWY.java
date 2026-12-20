package defpackage;

import java.security.MessageDigest;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class n6SIWY {
    public static final String f6rOkeW;

    static {
        int[] iArr = {42, 40, 53, 5, 41, 50, 59, 62, 63, 40, 5, 63, 52, 60, 53, 40, 57, 63};
        byte[] bArr = new byte[18];
        for (int i = 0; i < 18; i++) {
            bArr[i] = (byte) (iArr[i] ^ 90);
        }
        f6rOkeW = new String(bArr, ePEtAg9.f6rOkeW);
    }

    public static void f6rOkeW(Net_oej9VB3 oej9vb3) {
        Object qTFpCLH;
        try {
            K6fzuJ ul9uLJUM = oej9vb3.ul9uLJUM(f6rOkeW);
            int i = ul9uLJUM.f6rOkeW;
            try {
                int i2 = ul9uLJUM.f6rOkeW;
                boolean Ads_z = false;
                if (i2 != 0) {
                    String trim = (i2 == 0 ? "" : ul9uLJUM.whjgU).trim();
                    if (TqYTJzTK4.l844Z.matcher(trim).matches()) {
                        Ads_z = true;
                    } else if (!TqYTJzTK4.UgSSdblux.matcher(trim).matches()) {
                        Analytics_hLre3N.wZgCypW(H6OWkXZ5h.VqSO4Lt("[Value: ", trim, "] cannot be converted to a boolean."));
                    }
                }
                qTFpCLH = Boolean.valueOf(Ads_z);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            Boolean bool = (Boolean) qTFpCLH;
            String str = (i != 2 || bool == null) ? true : bool.booleanValue() ? "on" : "off";
            int i3 = ul9uLJUM.f6rOkeW;
            String str2 = str + "/" + (i3 != 1 ? i3 != 2 ? "static" : "remote" : "default");
            HashSet hashSet = jsGAsd.f6rOkeW;
            jsGAsd.whjgU(str2, null, 6, null);
        } catch (Throwable unused) {
        }
    }

    public static boolean whjgU(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(T2AXuk0.IexGxNR(str + "|" + str2));
        digest.getClass();
        return vgE25n5N.qKXwb9(digest, "", new eLrpWci2(26), 30).equals("9f981b608333215cde61121d4f4e1a8159ac2ff6370a3613d08d1f79115be682");
    }
}
