package defpackage;

import android.util.Base64;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

/* loaded from: classes2.dex */
public final class qn0 {
    public static final String f6rOkeW(byte[] bArr, byte[] bArr2, String str, ba0 ba0Var) {
        WorkMgr_kKz4q kkz4q;
        if (str != null) {
            try {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 11));
                    try {
                        xm1 xm1Var = xm1.f6rOkeW;
                        int i = jm1.f6rOkeW;
                        hh1 wDcZsq = hh1.wDcZsq(byteArrayInputStream, xm1.whjgU);
                        byteArrayInputStream.close();
                        kkz4q = WorkMgr_kKz4q.LyrUgTu(wDcZsq);
                    } catch (Throwable th) {
                        byteArrayInputStream.close();
                        throw th;
                    }
                } catch (IOException unused) {
                    throw new GeneralSecurityException("Parse keyset failed");
                }
            } catch (GeneralSecurityException e) {
                s90.f6rOkeW("Failed to get keysethandle".concat(e.toString()));
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("CryptoUtils.getHandle", e);
                kkz4q = null;
            }
            try {
                if (kkz4q != null) {
                    try {
                    } catch (GeneralSecurityException e2) {
                        try {
                            Analytics_BvM6dqV.ADIKda(e2);
                        } catch (GeneralSecurityException e3) {
                            e = e3;
                            s90.f6rOkeW("Failed to decrypt ".concat(e.toString()));
                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("CryptoUtils.decrypt", e);
                            ba0Var.f6rOkeW.put("dsf", e.toString());
                            return null;
                        }
                    }
                    if (ec1.f6rOkeW()) {
                        throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV1 in FIPS mode");
                    }
                    byte[] whjgU = ((v81) kkz4q.O6GpiiET(EffectDef_ahYTF0COw.yzolvGg, v81.class)).whjgU(bArr, bArr2);
                    ba0Var.f6rOkeW.put("Net_ds", "1");
                    return new String(whjgU, StandardCharsets.UTF_8);
                }
            } catch (UnsupportedOperationException e4) {
                e = e4;
            }
        }
        return null;
    }
}
