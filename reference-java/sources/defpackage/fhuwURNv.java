package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Random;
import javax.crypto.Cipher;

/* loaded from: classes.dex */
public final class fhuwURNv extends ThreadLocal {
    public final /* synthetic */ int f6rOkeW;

    public /* synthetic */ fhuwURNv(int i) {
        this.f6rOkeW = i;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:3|(4:5|6|7|8)|12|13|14|(4:17|18|7|8)|16|7|8) */
    @Override // java.lang.ThreadLocal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object initialValue() {
        SecureRandom secureRandom;
        Provider provider = null;
        switch (this.f6rOkeW) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    XAZyRP xAZyRP = new XAZyRP(choreographer, GLRender_Nah0nt.kYyJL6z(myLooper));
                    return EffectDef_P7QN3tBz.IexGxNR(xAZyRP, xAZyRP.rGxYDgGQl);
                }
                Analytics_xd5R7wH.UgSSdblux("Ads_no Looper on this thread");
                return null;
            case 1:
                return new Random();
            case 2:
                return new UI_puijAQLyF();
            case 3:
                return ByteBuffer.allocate(32);
            case 4:
                return 0L;
            case 5:
                try {
                    return (Cipher) gl1.whjgU.f6rOkeW.rj2oTU("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e) {
                    Analytics_BvM6dqV.ADIKda(e);
                    return null;
                }
            case 6:
                try {
                    Cipher cipher = (Cipher) gl1.whjgU.f6rOkeW.rj2oTU("AES/GCM-SIV/NoPadding");
                    if (nb1.f6rOkeW(cipher)) {
                        return cipher;
                    }
                    return null;
                } catch (GeneralSecurityException e2) {
                    Analytics_BvM6dqV.ADIKda(e2);
                    return null;
                }
            case 7:
                Provider A05T2PMh = Timeline_lEaEuxc.A05T2PMh();
                if (A05T2PMh != null) {
                    try {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", A05T2PMh);
                    } catch (GeneralSecurityException unused) {
                    }
                    secureRandom.nextLong();
                    return secureRandom;
                }
                provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                if (provider != null) {
                    try {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                    } catch (GeneralSecurityException unused2) {
                    }
                    secureRandom.nextLong();
                    return secureRandom;
                }
                secureRandom = new SecureRandom();
                secureRandom.nextLong();
                return secureRandom;
            case 8:
                try {
                    return (Cipher) gl1.whjgU.f6rOkeW.rj2oTU("AES/ECB/NoPadding");
                } catch (GeneralSecurityException e3) {
                    Analytics_BvM6dqV.ADIKda(e3);
                    return null;
                }
            case 9:
                try {
                    return (Cipher) gl1.whjgU.f6rOkeW.rj2oTU("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e4) {
                    Analytics_BvM6dqV.ADIKda(e4);
                    return null;
                }
            default:
                try {
                    return (Cipher) gl1.whjgU.f6rOkeW.rj2oTU("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e5) {
                    Analytics_BvM6dqV.ADIKda(e5);
                    return null;
                }
        }
    }
}
