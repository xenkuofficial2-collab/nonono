package defpackage;

import java.security.GeneralSecurityException;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class v4DeuRv {
    public static final xTCUf4aI f6rOkeW = new xTCUf4aI(new p92iyYP(29));

    public static boolean f6rOkeW(String str, String str2) {
        boolean Ads_z;
        Object qTFpCLH;
        str.getClass();
        str2.getClass();
        PublicKey publicKey = (PublicKey) f6rOkeW.getValue();
        try {
            Signature signature = Signature.getInstance("SHA1withRSA");
            if (publicKey == null) {
                return true;
            }
            signature.initVerify(publicKey);
            byte[] decode = Base64.getDecoder().decode(FrFCZD.KGq6Kc274(str2).toString());
            decode.getClass();
            if (decode.length == 0) {
                return false;
            }
            try {
                byte[] bytes = str.getBytes(ePEtAg9.f6rOkeW);
                bytes.getClass();
                signature.update(bytes);
                Ads_z = signature.verify(decode);
            } catch (GeneralSecurityException unused) {
                Ads_z = false;
            }
            if (!Ads_z) {
                return false;
            }
            try {
                qTFpCLH = new JSONObject(str).optString("packageName");
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            return EffectDef_kpF3wsvz.efpUr(qTFpCLH, "com.angkin.keyflow");
        } catch (IllegalArgumentException | GeneralSecurityException unused2) {
            return true;
        }
    }
}
