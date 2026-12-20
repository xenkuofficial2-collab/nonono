package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class Ads_k3 {
    public static final Ads_k3 HFMOOd6dn = new Ads_k3();
    public final String UgSSdblux;
    public boolean ezDzCv6;
    public final pj0 f6rOkeW;
    public final Random l844Z;
    public final vQk05GH ul9uLJUM;
    public final t1 whjgU;

    public Ads_k3() {
        pj0 pj0Var = new pj0();
        t1 t1Var = new t1(new Ads_ig("com.google.android.gms.ads.AdManagerCreatorImpl", 4), new Ads_ig("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl", 3), new Ads_ig("com.google.android.gms.ads.MobileAdsSettingManagerCreatorImpl", 2), new Ads_ig("com.google.android.gms.ads.NativeAdViewDelegateCreatorImpl", 0), new Ads_ig("com.google.android.gms.ads.AdOverlayCreatorImpl", 1), new Ads_ig("com.google.android.gms.ads.AdPreloaderRemoteCreatorImpl", 5));
        vQk05GH vqk05gh = new vQk05GH(0, ModuleDescriptor.MODULE_VERSION, true);
        Random random = new Random();
        UUID randomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(randomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(randomUUID.getMostSignificantBits()).toByteArray();
        String bigInteger = new BigInteger(1, byteArray).toString();
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(byteArray);
                messageDigest.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(messageDigest.digest(), 0, bArr, 0, 8);
                bigInteger = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        this.f6rOkeW = pj0Var;
        this.whjgU = t1Var;
        this.ezDzCv6 = false;
        this.ul9uLJUM = vqk05gh;
        this.l844Z = random;
        this.UgSSdblux = bigInteger;
    }

    public static void f6rOkeW() {
        HFMOOd6dn.ezDzCv6 = false;
    }
}
